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
public final class vt0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public vt0(z8b z8bVar, TLRPC.TL_error tL_error, boolean z, long j, rfc rfcVar, wqb wqbVar) {
        this.a = (byte) 9;
        this.d = z8bVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = rfcVar;
        this.h = wqbVar;
    }

    @Override
    public final void run() {
        hn hnVar;
        SpannableStringBuilder S2;
        d41 j;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                au0 au0Var = (au0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j2 = this.b;
                au0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    au0Var.p0(z, j2, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                gv3 gv3Var = (gv3) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((qz1) this.d).a;
                if (gv3Var != null) {
                    int selectionEnd = gv3Var.getSelectionEnd();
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
                                hnVar = new hn(document, gv3Var.getPaint().getFontMetricsInt());
                            } else {
                                hnVar = new hn(j3, gv3Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                hnVar.fromEmojiKeyboard = true;
                            }
                            hnVar.cacheType = wm.f();
                            spannableString.setSpan(hnVar, 0, spannableString.length(), 33);
                            gv3Var.setText(gv3Var.getText().insert(selectionEnd, spannableString));
                            gv3Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            fd4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.H3 = (byte) 0;
                    }
                }
                return;
            case 2:
                db5 db5Var = (db5) this.d;
                ie[] ieVarArr = (ie[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.b;
                TL_phone.inviteToGroupCall invitetogroupcall = (TL_phone.inviteToGroupCall) this.h;
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ieVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    db5Var.s1(null, j4, 3);
                    return;
                } else {
                    jk.c0(db5Var.a, tL_error2, (e) db5Var.b2.N().getFragmentStack().get(db5Var.b2.N().getFragmentStack().size() - 1), invitetogroupcall, new Object[0]);
                    return;
                }
            case 3:
                c86 c86Var = (c86) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = c86Var.b;
                c86Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    ye7.t1(i2).k4(tL_contacts_resolvedPeer.users, false);
                    ye7.t1(i2).d4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (Y1 != null) {
                        jxc jxcVar = new jxc(Y1);
                        jxcVar.s = j5;
                        jxcVar.h0 = str2;
                        jxcVar.i0 = z4;
                        jxcVar.g0 = true;
                        c86Var.u(jxcVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    c86.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                ye7 ye7Var = (ye7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                zj6 zj6Var = (zj6) this.f;
                long j6 = this.b;
                ue7 ue7Var = (ue7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    zj6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                ue7Var.a = tL_channels_sendAsPeers;
                ye7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                x88 x88Var = (x88) this.d;
                final ye7 ye7Var2 = (ye7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                ye7Var2.P1().l0(j7, z6, false);
                si2 si2Var = new si2((byte) 12, false);
                si2Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        ye7 ye7Var3 = ye7Var2;
                        switch (b2) {
                            case 0:
                                ye7Var3.P1().l0(j8, !z7, false);
                                return;
                            default:
                                ye7Var3.P1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                si2Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        ye7 ye7Var3 = ye7Var2;
                        switch (b2) {
                            case 0:
                                ye7Var3.P1().l0(j8, !z7, false);
                                return;
                            default:
                                ye7Var3.P1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    S2 = hm.S2(nd6.a0(null, null, 2131744383, rw2.m(10, str3, null)));
                } else {
                    S2 = hm.S2(nd6.a0(null, null, 2131744384, rw2.m(10, str3, null)));
                }
                v31 V = new d41(x88Var.T0, x88Var.r0).V(Arrays.asList(tLObject3), S2, null, si2Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                rt8 rt8Var = (rt8) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = rt8Var.b;
                we2 we2Var = new we2(profileActivity.e1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                we2Var.Y0 = new qt8(rt8Var, (bl3) this.h);
                profileActivity.presentFragment(we2Var);
                return;
            case 7:
                sxa sxaVar = (sxa) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                ay4 ay4Var = (ay4) this.h;
                wza wzaVar = sxaVar.B2;
                if (ay4Var != null) {
                    j = new d41(ay4Var.c, sxaVar.J0);
                } else {
                    j = sxaVar.j();
                }
                nv7.e(sxaVar.getContext(), sxaVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, sxaVar.J0, new qua(sxaVar, ay4Var, (byte) 1), j, new rua(sxaVar, ay4Var, (byte) 1), new sua(wzaVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                e0b e0bVar = (e0b) this.d;
                rfc rfcVar = (rfc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!e0bVar.e) {
                    e0b.c("NO_BALANCE");
                    rfcVar.a(null);
                    return;
                }
                e0bVar.E(starGift, j10, tL_textWithEntities2, z9, rfcVar);
                return;
            case 9:
                z8b z8bVar = (z8b) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                rfc rfcVar2 = (rfc) this.f;
                wqb wqbVar = (wqb) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            ye7 t1 = ye7.t1(z8bVar.a);
                            t1.H0().a(j11, new s7c(z8bVar, rfcVar2, t1, j11, (byte) 9));
                            return;
                        }
                        rfcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e Q = LaunchActivity.Q();
                        if (z10 && Q != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wqbVar, Q.getContext());
                            alertDialog$Builder.a.S = nd6.M0(2131748548, null);
                            alertDialog$Builder.a.U = nd6.M0(2131748549, null);
                            b10.u(null, 2131747526, alertDialog$Builder, null);
                        }
                        rfcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e Q2 = LaunchActivity.Q();
                        if (z10 && Q2 != null) {
                            Q2.showDialog(new jn8(Q2, 14, true));
                        }
                        rfcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        d41 Y = d41.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        rfcVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                rfcVar2.a(Boolean.TRUE);
                return;
            case 10:
                s1c s1cVar = (s1c) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                n40 n40Var = (n40) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        zj6 zj6Var2 = new zj6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList m = up4.m(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            zj6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        hm.c3(new qr6(s1cVar, tL_messages_savedDialogs, j12, m, zj6Var2, hashSet, n40Var));
                        return;
                    }
                    zj6 zj6Var3 = new zj6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        zj6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    hm.c3(new nn1(s1cVar, tLObject4, j12, tL_messages_forumTopics, zj6Var3, n40Var, (byte) 6));
                    return;
                }
                return;
            default:
                b8c b8cVar = (b8c) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                x7c x7cVar = (x7c) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (b8cVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(x7cVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = b8cVar.getMessagesController().m4.S2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
                    int i4 = tL_messages_translateText.flags;
                    if (z12) {
                        tL_messages_translateText.flags = i4 | 2;
                        tL_messages_translateText.text.addAll(x7cVar.c);
                    } else {
                        tL_messages_translateText.flags = i4 | 1;
                        tL_messages_translateText.peer = b8cVar.getMessagesController().k1(j13);
                        tL_messages_translateText.id = x7cVar.b;
                    }
                    tL_messages_translateText.to_lang = b8c.D(x7cVar.e);
                    int sendRequest = b8cVar.getConnectionsManager().sendRequest(tL_messages_translateText, new st0(b8cVar, x7cVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (b8cVar) {
                        x7cVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = x7cVar.e;
                while (i < x7cVar.b.size()) {
                    String str7 = str6;
                    s6c.E0(((TLRPC.TL_textWithEntities) x7cVar.c.get(i)).text, null, str7, new o7c(b8cVar, (ofc) x7cVar.d.get(i), z12, ((Integer) x7cVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public vt0(qz1 qz1Var, gv3 gv3Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = qz1Var;
        this.e = gv3Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public vt0(db5 db5Var, ie[] ieVarArr, boolean z, TLRPC.TL_error tL_error, long j, TL_phone.inviteToGroupCall invitetogroupcall) {
        this.a = (byte) 2;
        this.d = db5Var;
        this.f = ieVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = invitetogroupcall;
    }

    public vt0(c86 c86Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = c86Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public vt0(x88 x88Var, ye7 ye7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = x88Var;
        this.e = ye7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public vt0(rt8 rt8Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, bl3 bl3Var) {
        this.a = (byte) 6;
        this.d = rt8Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = bl3Var;
    }

    public vt0(au0 au0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = au0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public vt0(s1c s1cVar, TLObject tLObject, boolean z, long j, HashSet hashSet, n40 n40Var) {
        this.a = (byte) 10;
        this.d = s1cVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = n40Var;
    }

    public vt0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public vt0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
