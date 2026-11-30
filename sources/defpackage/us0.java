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
public final class us0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public us0(s8b s8bVar, TLRPC.TL_error tL_error, boolean z, long j, gfc gfcVar, kqb kqbVar) {
        this.a = (byte) 9;
        this.d = s8bVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = gfcVar;
        this.h = kqbVar;
    }

    @Override
    public final void run() {
        gm gmVar;
        SpannableStringBuilder T2;
        e31 j;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                at0 at0Var = (at0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j2 = this.b;
                at0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.d0(password);
                    at0Var.n0(z, j2, twoStepVerificationActivity.c0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                hu3 hu3Var = (hu3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((ty1) this.d).a;
                if (hu3Var != null) {
                    int selectionEnd = hu3Var.getSelectionEnd();
                    if (selectionEnd < 0) {
                        selectionEnd = 0;
                    }
                    try {
                        try {
                            chatActivityEnterView.H3 = (byte) 2;
                            if (str == null) {
                                str = "😀";
                            }
                            SpannableString spannableString = new SpannableString(str);
                            if (document != null) {
                                gmVar = new gm(document, hu3Var.getPaint().getFontMetricsInt());
                            } else {
                                gmVar = new gm(j3, hu3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                gmVar.fromEmojiKeyboard = true;
                            }
                            gmVar.cacheType = vl.f();
                            spannableString.setSpan(gmVar, 0, spannableString.length(), 33);
                            hu3Var.setText(hu3Var.getText().insert(selectionEnd, spannableString));
                            hu3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            yc4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                ha5 ha5Var = (ha5) this.d;
                hd[] hdVarArr = (hd[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                hdVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    ha5Var.s1(null, j4, 3);
                    return;
                } else {
                    ij.c0(ha5Var.a, tL_error2, (e) ha5Var.b2.N().getFragmentStack().get(ha5Var.b2.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                h76 h76Var = (h76) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = h76Var.b;
                h76Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    ce7.s1(i2).j4(tL_contacts_resolvedPeer.users, false);
                    ce7.s1(i2).c4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (X1 != null) {
                        zwc zwcVar = new zwc(X1);
                        zwcVar.s = j5;
                        zwcVar.h0 = str2;
                        zwcVar.i0 = z4;
                        zwcVar.g0 = true;
                        h76Var.u(zwcVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    h76.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                ce7 ce7Var = (ce7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                ej6 ej6Var = (ej6) this.f;
                long j6 = this.b;
                yd7 yd7Var = (yd7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    ej6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                yd7Var.a = tL_channels_sendAsPeers;
                ce7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                m88 m88Var = (m88) this.d;
                final ce7 ce7Var2 = (ce7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                ce7Var2.O1().l0(j7, z6, false);
                uy6 uy6Var = new uy6((byte) 10, false);
                uy6Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        ce7 ce7Var3 = ce7Var2;
                        switch (b2) {
                            case 0:
                                ce7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                ce7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                uy6Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        ce7 ce7Var3 = ce7Var2;
                        switch (b2) {
                            case 0:
                                ce7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                ce7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    T2 = gl.T2(sc6.a0(null, null, 2131744407, uv2.m(10, str3, null)));
                } else {
                    T2 = gl.T2(sc6.a0(null, null, 2131744408, uv2.m(10, str3, null)));
                }
                w21 V = new e31(m88Var.N0, m88Var.l0).V(Arrays.asList(tLObject3), T2, null, uy6Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                it8 it8Var = (it8) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = it8Var.b;
                yd2 yd2Var = new yd2(profileActivity.e1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                yd2Var.Y0 = new ht8(it8Var, (dk3) this.h);
                profileActivity.presentFragment(yd2Var);
                return;
            case 7:
                kxa kxaVar = (kxa) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                ex4 ex4Var = (ex4) this.h;
                oza ozaVar = kxaVar.B2;
                if (ex4Var != null) {
                    j = new e31(ex4Var.c, kxaVar.J0);
                } else {
                    j = kxaVar.j();
                }
                ev7.e(kxaVar.getContext(), kxaVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, kxaVar.J0, new hua(kxaVar, ex4Var, (byte) 1), j, new iua(kxaVar, ex4Var, (byte) 1), new jua(ozaVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                wza wzaVar = (wza) this.d;
                gfc gfcVar = (gfc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!wzaVar.e) {
                    wza.c("NO_BALANCE");
                    gfcVar.a(null);
                    return;
                }
                wzaVar.E(starGift, j10, tL_textWithEntities2, z9, gfcVar);
                return;
            case 9:
                s8b s8bVar = (s8b) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                gfc gfcVar2 = (gfc) this.f;
                kqb kqbVar = (kqb) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            ce7 s1 = ce7.s1(s8bVar.a);
                            s1.G0().a(j11, new i7c(s8bVar, gfcVar2, s1, j11, (byte) 9));
                            return;
                        }
                        gfcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e Q = LaunchActivity.Q();
                        if (z10 && Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, Q.getContext());
                            alertDialog$Builder.a.S = sc6.M0(2131748572, null);
                            alertDialog$Builder.a.U = sc6.M0(2131748573, null);
                            b00.u(null, 2131747550, alertDialog$Builder, null);
                        }
                        gfcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e Q2 = LaunchActivity.Q();
                        if (z10 && Q2 != null) {
                            Q2.showDialog(new an8(Q2, 14, true));
                        }
                        gfcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        e31 Y = e31.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        gfcVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                gfcVar2.a(Boolean.TRUE);
                return;
            case 10:
                h1c h1cVar = (h1c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                n30 n30Var = (n30) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        ej6 ej6Var2 = new ej6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList m = pp4.m(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            ej6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        gl.d3(new wq6(h1cVar, tL_messages_savedDialogs, j12, m, ej6Var2, hashSet, n30Var));
                        return;
                    }
                    ej6 ej6Var3 = new ej6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        ej6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    gl.d3(new pm1(h1cVar, tLObject4, j12, tL_messages_forumTopics, ej6Var3, n30Var, (byte) 7));
                    return;
                }
                return;
            default:
                r7c r7cVar = (r7c) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                n7c n7cVar = (n7c) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (r7cVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(n7cVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = r7cVar.getMessagesController().l4.S2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                    int i4 = tL_messages_translateText.flags;
                    if (z12) {
                        tL_messages_translateText.flags = i4 | 2;
                        tL_messages_translateText.text.addAll(n7cVar.c);
                    } else {
                        tL_messages_translateText.flags = i4 | 1;
                        tL_messages_translateText.peer = r7cVar.getMessagesController().j1(j13);
                        tL_messages_translateText.id = n7cVar.b;
                    }
                    tL_messages_translateText.to_lang = r7c.D(n7cVar.e);
                    int sendRequest = r7cVar.getConnectionsManager().sendRequest(tL_messages_translateText, new rs0(r7cVar, n7cVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (r7cVar) {
                        n7cVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = n7cVar.e;
                while (i < n7cVar.b.size()) {
                    String str7 = str6;
                    i6c.E0(((TLRPC.TL_textWithEntities) n7cVar.c.get(i)).text, null, str7, new e7c(r7cVar, (dfc) n7cVar.d.get(i), z12, ((Integer) n7cVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public us0(ty1 ty1Var, hu3 hu3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = ty1Var;
        this.e = hu3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public us0(ha5 ha5Var, hd[] hdVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = ha5Var;
        this.f = hdVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public us0(h76 h76Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = h76Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public us0(m88 m88Var, ce7 ce7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = m88Var;
        this.e = ce7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public us0(it8 it8Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, dk3 dk3Var) {
        this.a = (byte) 6;
        this.d = it8Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = dk3Var;
    }

    public us0(at0 at0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = at0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public us0(h1c h1cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, n30 n30Var) {
        this.a = (byte) 10;
        this.d = h1cVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = n30Var;
    }

    public us0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public us0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
