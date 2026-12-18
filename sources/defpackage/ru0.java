package defpackage;

import android.os.SystemClock;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ru0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public ru0(vnb vnbVar, TLRPC.TL_error tL_error, boolean z, long j, yvc yvcVar, f6c f6cVar) {
        this.a = (byte) 9;
        this.d = vnbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = yvcVar;
        this.h = f6cVar;
    }

    @Override
    public final void run() {
        cn cnVar;
        SpannableStringBuilder V2;
        d51 j;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                xu0 xu0Var = (xu0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j2 = this.b;
                xu0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    xu0Var.w0(z, j2, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                lz3 lz3Var = (lz3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((w02) this.d).a;
                if (lz3Var != null) {
                    int selectionEnd = lz3Var.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        try {
                            chatActivityEnterView.K3 = (byte) 2;
                            if (str == null) {
                                str = "😀";
                            }
                            SpannableString spannableString = new SpannableString(str);
                            if (document != null) {
                                cnVar = new cn(document, lz3Var.getPaint().getFontMetricsInt());
                            } else {
                                cnVar = new cn(j3, lz3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                cnVar.fromEmojiKeyboard = true;
                            }
                            cnVar.cacheType = rm.f();
                            spannableString.setSpan(cnVar, 0, spannableString.length(), 33);
                            lz3Var.setText(lz3Var.getText().insert(selectionEnd, spannableString));
                            lz3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            pj4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.K3 = (byte) 0;
                    }
                }
                return;
            case 2:
                rk5 rk5Var = (rk5) this.d;
                ee[] eeVarArr = (ee[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                eeVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    rk5Var.m1(null, j4, 3);
                    return;
                } else {
                    ek.c0(rk5Var.a, tL_error2, (e) rk5Var.a2.N().getFragmentStack().get(rk5Var.a2.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                bi6 bi6Var = (bi6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = bi6Var.b;
                bi6Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    ep7.s1(i2).k4(tL_contacts_resolvedPeer.users, false);
                    ep7.s1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (X1 != null) {
                        ffd ffdVar = new ffd(X1);
                        ffdVar.s = j5;
                        ffdVar.k0 = str2;
                        ffdVar.l0 = z4;
                        ffdVar.j0 = true;
                        bi6Var.v(ffdVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    bi6.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                ep7 ep7Var = (ep7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                cu6 cu6Var = (cu6) this.f;
                long j6 = this.b;
                ap7 ap7Var = (ap7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    cu6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                ap7Var.a = tL_channels_sendAsPeers;
                ep7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                xl8 xl8Var = (xl8) this.d;
                final ep7 ep7Var2 = (ep7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                ep7Var2.O1().l0(j7, z6, false);
                yk2 yk2Var = new yk2((byte) 11);
                yk2Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        ep7 ep7Var3 = ep7Var2;
                        switch (b2) {
                            case 0:
                                ep7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                ep7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                yk2Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        ep7 ep7Var3 = ep7Var2;
                        switch (b2) {
                            case 0:
                                ep7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                ep7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    V2 = cm.V2(on6.a0(null, null, 2131744282, gz2.m(10, str3, null)));
                } else {
                    V2 = cm.V2(on6.a0(null, null, 2131744283, gz2.m(10, str3, null)));
                }
                w41 V = new d51(xl8Var.H0, xl8Var.f0).V(Arrays.asList(tLObject3), V2, null, yk2Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                z69 z69Var = (z69) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = z69Var.b;
                ah2 ah2Var = new ah2(profileActivity.h1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                ah2Var.b1 = new y69(z69Var, (bp3) this.h);
                profileActivity.presentFragment(ah2Var);
                return;
            case 7:
                pcb pcbVar = (pcb) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                e65 e65Var = (e65) this.h;
                seb sebVar = pcbVar.D2;
                if (e65Var != null) {
                    j = new d51(e65Var.c, pcbVar.K0);
                } else {
                    j = pcbVar.j();
                }
                j88.e(pcbVar.getContext(), pcbVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, pcbVar.K0, new i9b(pcbVar, e65Var, (byte) 1), j, new j9b(pcbVar, e65Var, (byte) 1), new k9b(sebVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                afb afbVar = (afb) this.d;
                yvc yvcVar = (yvc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!afbVar.e) {
                    afb.c("NO_BALANCE");
                    yvcVar.a(null);
                    return;
                }
                afbVar.E(starGift, j10, tL_textWithEntities2, z9, yvcVar);
                return;
            case 9:
                vnb vnbVar = (vnb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                yvc yvcVar2 = (yvc) this.f;
                f6c f6cVar = (f6c) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            ep7 s1 = ep7.s1(vnbVar.a);
                            s1.G0().a(j11, new rnc(vnbVar, yvcVar2, s1, j11, (byte) 9));
                            return;
                        }
                        yvcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e Q = LaunchActivity.Q();
                        if (z10 && Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, Q.getContext());
                            alertDialog$Builder.a.V = on6.M0(2131748508, null);
                            alertDialog$Builder.a.X = on6.M0(2131748509, null);
                            y40.v(null, 2131747437, alertDialog$Builder, null);
                        }
                        yvcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e Q2 = LaunchActivity.Q();
                        if (z10 && Q2 != null) {
                            Q2.showDialog(new m09(Q2, 14, true));
                        }
                        yvcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        d51 Y = d51.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        yvcVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                yvcVar2.a(Boolean.TRUE);
                return;
            case 10:
                khc khcVar = (khc) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                g50 g50Var = (g50) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        cu6 cu6Var2 = new cu6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList l = lw4.l(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            cu6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        cm.f3(new u17(khcVar, tL_messages_savedDialogs, j12, l, cu6Var2, hashSet, g50Var));
                        return;
                    }
                    cu6 cu6Var3 = new cu6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        cu6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    cm.f3(new qo1(khcVar, tLObject4, j12, tL_messages_forumTopics, cu6Var3, g50Var, (byte) 7));
                    return;
                }
                return;
            default:
                boc bocVar = (boc) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                xnc xncVar = (xnc) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (bocVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(xncVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = bocVar.getMessagesController().q4.U2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                    int i4 = tL_messages_translateText.flags;
                    if (z12) {
                        tL_messages_translateText.flags = i4 | 2;
                        tL_messages_translateText.text.addAll(xncVar.c);
                    } else {
                        tL_messages_translateText.flags = i4 | 1;
                        tL_messages_translateText.peer = bocVar.getMessagesController().j1(j13);
                        tL_messages_translateText.id = xncVar.b;
                    }
                    tL_messages_translateText.to_lang = boc.E(xncVar.e);
                    int sendRequest = bocVar.getConnectionsManager().sendRequest(tL_messages_translateText, new ou0(bocVar, xncVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (bocVar) {
                        xncVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = xncVar.e;
                while (i < xncVar.b.size()) {
                    String str7 = str6;
                    rmc.x0(((TLRPC.TL_textWithEntities) xncVar.c.get(i)).text, null, str7, new nnc(bocVar, (vvc) xncVar.d.get(i), z12, ((Integer) xncVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public ru0(w02 w02Var, lz3 lz3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = w02Var;
        this.e = lz3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public ru0(rk5 rk5Var, ee[] eeVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = rk5Var;
        this.f = eeVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public ru0(bi6 bi6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = bi6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public ru0(xl8 xl8Var, ep7 ep7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = xl8Var;
        this.e = ep7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public ru0(z69 z69Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, bp3 bp3Var) {
        this.a = (byte) 6;
        this.d = z69Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = bp3Var;
    }

    public ru0(xu0 xu0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = xu0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public ru0(khc khcVar, TLObject tLObject, boolean z, long j, HashSet hashSet, g50 g50Var) {
        this.a = (byte) 10;
        this.d = khcVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = g50Var;
    }

    public ru0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public ru0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
