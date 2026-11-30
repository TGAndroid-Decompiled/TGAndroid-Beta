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

    public us0(z9b z9bVar, TLRPC.TL_error tL_error, boolean z, long j, ngc ngcVar, trb trbVar) {
        this.a = (byte) 9;
        this.d = z9bVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = ngcVar;
        this.h = trbVar;
    }

    @Override
    public final void run() {
        hm hmVar;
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
                    TwoStepVerificationActivity.e0(password);
                    at0Var.o0(z, j2, twoStepVerificationActivity.d0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                lu3 lu3Var = (lu3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((ty1) this.d).a;
                if (lu3Var != null) {
                    int selectionEnd = lu3Var.getSelectionEnd();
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
                                hmVar = new hm(document, lu3Var.getPaint().getFontMetricsInt());
                            } else {
                                hmVar = new hm(j3, lu3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                hmVar.fromEmojiKeyboard = true;
                            }
                            hmVar.cacheType = wl.f();
                            spannableString.setSpan(hmVar, 0, spannableString.length(), 33);
                            lu3Var.setText(lu3Var.getText().insert(selectionEnd, spannableString));
                            lu3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                lb5 lb5Var = (lb5) this.d;
                id[] idVarArr = (id[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    idVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                idVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    lb5Var.s1(null, j4, 3);
                    return;
                } else {
                    jj.c0(lb5Var.a, tL_error2, (e) lb5Var.b2.N().getFragmentStack().get(lb5Var.b2.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                k86 k86Var = (k86) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = k86Var.b;
                k86Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    ef7.s1(i2).j4(tL_contacts_resolvedPeer.users, false);
                    ef7.s1(i2).c4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User X1 = ef7.s1(i2).X1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (X1 != null) {
                        kyc kycVar = new kyc(X1);
                        kycVar.s = j5;
                        kycVar.h0 = str2;
                        kycVar.i0 = z4;
                        kycVar.g0 = true;
                        k86Var.u(kycVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    k86.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                ef7 ef7Var = (ef7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                ik6 ik6Var = (ik6) this.f;
                long j6 = this.b;
                af7 af7Var = (af7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    ik6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                af7Var.a = tL_channels_sendAsPeers;
                ef7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                t98 t98Var = (t98) this.d;
                final ef7 ef7Var2 = (ef7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                ef7Var2.O1().l0(j7, z6, false);
                vz6 vz6Var = new vz6((byte) 10, false);
                vz6Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        ef7 ef7Var3 = ef7Var2;
                        switch (b2) {
                            case 0:
                                ef7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                ef7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                vz6Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        ef7 ef7Var3 = ef7Var2;
                        switch (b2) {
                            case 0:
                                ef7Var3.O1().l0(j8, !z7, false);
                                return;
                            default:
                                ef7Var3.O1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    T2 = hl.T2(xd6.a0(null, null, 2131744407, wv2.m(10, str3, null)));
                } else {
                    T2 = hl.T2(xd6.a0(null, null, 2131744408, wv2.m(10, str3, null)));
                }
                w21 V = new e31(t98Var.T0, t98Var.r0).V(Arrays.asList(tLObject3), T2, null, vz6Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                ru8 ru8Var = (ru8) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = ru8Var.b;
                zd2 zd2Var = new zd2(profileActivity.e1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                zd2Var.Y0 = new qu8(ru8Var, (gk3) this.h);
                profileActivity.presentFragment(zd2Var);
                return;
            case 7:
                sya syaVar = (sya) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                zx4 zx4Var = (zx4) this.h;
                w0b w0bVar = syaVar.B2;
                if (zx4Var != null) {
                    j = new e31(zx4Var.c, syaVar.J0);
                } else {
                    j = syaVar.j();
                }
                lw7.e(syaVar.getContext(), syaVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, syaVar.J0, new pva(syaVar, zx4Var, (byte) 1), j, new qva(syaVar, zx4Var, (byte) 1), new rva(w0bVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                e1b e1bVar = (e1b) this.d;
                ngc ngcVar = (ngc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!e1bVar.e) {
                    e1b.c("NO_BALANCE");
                    ngcVar.a(null);
                    return;
                }
                e1bVar.E(starGift, j10, tL_textWithEntities2, z9, ngcVar);
                return;
            case 9:
                z9b z9bVar = (z9b) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                ngc ngcVar2 = (ngc) this.f;
                trb trbVar = (trb) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            ef7 s1 = ef7.s1(z9bVar.a);
                            s1.G0().a(j11, new p8c(z9bVar, ngcVar2, s1, j11, (byte) 9));
                            return;
                        }
                        ngcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e Q = LaunchActivity.Q();
                        if (z10 && Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, trbVar, Q.getContext());
                            alertDialog$Builder.a.S = xd6.M0(2131748572, null);
                            alertDialog$Builder.a.U = xd6.M0(2131748573, null);
                            b00.u(null, 2131747550, alertDialog$Builder, null);
                        }
                        ngcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e Q2 = LaunchActivity.Q();
                        if (z10 && Q2 != null) {
                            Q2.showDialog(new io8(Q2, 14, true));
                        }
                        ngcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        e31 Y = e31.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        ngcVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                ngcVar2.a(Boolean.TRUE);
                return;
            case 10:
                p2c p2cVar = (p2c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                n30 n30Var = (n30) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        ik6 ik6Var2 = new ik6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList m = up4.m(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            ik6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        hl.d3(new zr6(p2cVar, tL_messages_savedDialogs, j12, m, ik6Var2, hashSet, n30Var));
                        return;
                    }
                    ik6 ik6Var3 = new ik6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        ik6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    hl.d3(new pm1(p2cVar, tLObject4, j12, tL_messages_forumTopics, ik6Var3, n30Var, (byte) 7));
                    return;
                }
                return;
            default:
                y8c y8cVar = (y8c) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                u8c u8cVar = (u8c) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (y8cVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(u8cVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = y8cVar.getMessagesController().l4.T2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                    int i4 = tL_messages_translateText.flags;
                    if (z12) {
                        tL_messages_translateText.flags = i4 | 2;
                        tL_messages_translateText.text.addAll(u8cVar.c);
                    } else {
                        tL_messages_translateText.flags = i4 | 1;
                        tL_messages_translateText.peer = y8cVar.getMessagesController().j1(j13);
                        tL_messages_translateText.id = u8cVar.b;
                    }
                    tL_messages_translateText.to_lang = y8c.D(u8cVar.e);
                    int sendRequest = y8cVar.getConnectionsManager().sendRequest(tL_messages_translateText, new rs0(y8cVar, u8cVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (y8cVar) {
                        u8cVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = u8cVar.e;
                while (i < u8cVar.b.size()) {
                    String str7 = str6;
                    p7c.E0(((TLRPC.TL_textWithEntities) u8cVar.c.get(i)).text, null, str7, new l8c(y8cVar, (kgc) u8cVar.d.get(i), z12, ((Integer) u8cVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public us0(ty1 ty1Var, lu3 lu3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = ty1Var;
        this.e = lu3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public us0(lb5 lb5Var, id[] idVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = lb5Var;
        this.f = idVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public us0(k86 k86Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = k86Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public us0(t98 t98Var, ef7 ef7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = t98Var;
        this.e = ef7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public us0(ru8 ru8Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, gk3 gk3Var) {
        this.a = (byte) 6;
        this.d = ru8Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = gk3Var;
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

    public us0(p2c p2cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, n30 n30Var) {
        this.a = (byte) 10;
        this.d = p2cVar;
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
