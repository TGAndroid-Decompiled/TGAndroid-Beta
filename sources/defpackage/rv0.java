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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_messages_translateText;
import org.telegram.tlgen.TLMethod_phone_inviteToGroupCall;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
public final class rv0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public rv0(upb upbVar, TLRPC.TL_error tL_error, boolean z, long j, kyc kycVar, h8c h8cVar) {
        this.a = (byte) 9;
        this.d = upbVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = kycVar;
        this.h = h8cVar;
    }

    @Override
    public final void run() {
        co coVar;
        SpannableStringBuilder W2;
        d61 j;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                wv0 wv0Var = (wv0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j2 = this.b;
                wv0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    wv0Var.x0(z, j2, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                t04 t04Var = (t04) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((u12) this.d).a;
                if (t04Var != null) {
                    int selectionEnd = t04Var.getSelectionEnd();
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
                                coVar = new co(document, t04Var.getPaint().getFontMetricsInt());
                            } else {
                                coVar = new co(j3, t04Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                coVar.fromEmojiKeyboard = true;
                            }
                            coVar.cacheType = rn.f();
                            spannableString.setSpan(coVar, 0, spannableString.length(), 33);
                            t04Var.setText(t04Var.getText().insert(selectionEnd, spannableString));
                            t04Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            tk4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.K3 = (byte) 0;
                    }
                }
                return;
            case 2:
                yl5 yl5Var = (yl5) this.d;
                ef[] efVarArr = (ef[]) this.f;
                boolean z3 = this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                long j4 = this.b;
                TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall = (TLMethod_phone_inviteToGroupCall) this.h;
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                efVarArr[0] = null;
                if (z3 && "USER_NOT_PARTICIPANT".equals(tL_error2.text)) {
                    yl5Var.n1(null, j4, 3);
                    return;
                } else {
                    el.c0(yl5Var.a, tL_error2, (e) yl5Var.a2.O().getFragmentStack().get(yl5Var.a2.O().getFragmentStack().size() - 1), tLMethod_phone_inviteToGroupCall, new Object[0]);
                    return;
                }
            case 3:
                kj6 kj6Var = (kj6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = kj6Var.b;
                kj6Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    pq7.v1(i2).o4(tL_contacts_resolvedPeer.users, false);
                    pq7.v1(i2).h4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (a2 != null) {
                        thd thdVar = new thd(a2);
                        thdVar.s = j5;
                        thdVar.k0 = str2;
                        thdVar.l0 = z4;
                        thdVar.j0 = true;
                        kj6Var.v(thdVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    kj6.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                pq7 pq7Var = (pq7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                mv6 mv6Var = (mv6) this.f;
                long j6 = this.b;
                lq7 lq7Var = (lq7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    mv6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                lq7Var.a = tL_channels_sendAsPeers;
                pq7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                jn8 jn8Var = (jn8) this.d;
                final pq7 pq7Var2 = (pq7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                pq7Var2.R1().l0(j7, z6, false);
                ab7 ab7Var = new ab7((byte) 10);
                ab7Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        pq7 pq7Var3 = pq7Var2;
                        switch (b2) {
                            case 0:
                                pq7Var3.R1().l0(j8, !z7, false);
                                return;
                            default:
                                pq7Var3.R1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                ab7Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b2 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        pq7 pq7Var3 = pq7Var2;
                        switch (b2) {
                            case 0:
                                pq7Var3.R1().l0(j8, !z7, false);
                                return;
                            default:
                                pq7Var3.R1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    W2 = cn.W2(xo6.a0(null, null, 2131744208, j03.m(10, str3, null)));
                } else {
                    W2 = cn.W2(xo6.a0(null, null, 2131744209, j03.m(10, str3, null)));
                }
                w51 V = new d61(jn8Var.H0, jn8Var.f0).V(Arrays.asList(tLObject3), W2, null, ab7Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                k89 k89Var = (k89) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = k89Var.b;
                di2 di2Var = new di2(profileActivity.h1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                di2Var.b1 = new j89(k89Var, (gq3) this.h);
                profileActivity.presentFragment(di2Var);
                return;
            case 7:
                meb mebVar = (meb) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                m75 m75Var = (m75) this.h;
                qgb qgbVar = mebVar.D2;
                if (m75Var != null) {
                    j = new d61(m75Var.c, mebVar.K0);
                } else {
                    j = mebVar.j();
                }
                z98.e(mebVar.getContext(), mebVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, mebVar.K0, new ibb(mebVar, m75Var, (byte) 1), j, new jbb(mebVar, m75Var, (byte) 1), new kbb(qgbVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                ygb ygbVar = (ygb) this.d;
                kyc kycVar = (kyc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!ygbVar.e) {
                    ygb.c("NO_BALANCE");
                    kycVar.a(null);
                    return;
                }
                ygbVar.E(starGift, j10, tL_textWithEntities2, z9, kycVar);
                return;
            case 9:
                upb upbVar = (upb) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                kyc kycVar2 = (kyc) this.f;
                h8c h8cVar = (h8c) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            pq7 v1 = pq7.v1(upbVar.a);
                            v1.H0().a(j11, new xpc(upbVar, kycVar2, v1, j11, (byte) 9));
                            return;
                        }
                        kycVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e R = LaunchActivity.R();
                        if (z10 && R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, R.getContext());
                            alertDialog$Builder.a.V = xo6.M0(2131748462, null);
                            alertDialog$Builder.a.X = xo6.M0(2131748463, null);
                            y50.v(null, 2131747393, alertDialog$Builder, null);
                        }
                        kycVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e R2 = LaunchActivity.R();
                        if (z10 && R2 != null) {
                            R2.showDialog(new z19(R2, 14, true));
                        }
                        kycVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        d61 Y = d61.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        kycVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                kycVar2.a(Boolean.TRUE);
                return;
            case 10:
                qjc qjcVar = (qjc) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                g60 g60Var = (g60) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        mv6 mv6Var2 = new mv6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList l = px4.l(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            mv6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        cn.g3(new d37(qjcVar, tL_messages_savedDialogs, j12, l, mv6Var2, hashSet, g60Var));
                        return;
                    }
                    mv6 mv6Var3 = new mv6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        mv6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    cn.g3(new op1(qjcVar, tLObject4, j12, tL_messages_forumTopics, mv6Var3, g60Var, (byte) 7));
                    return;
                }
                return;
            default:
                hqc hqcVar = (hqc) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                dqc dqcVar = (dqc) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (hqcVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(dqcVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = hqcVar.getMessagesController().r4.Z2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
                    int i4 = tLMethod_messages_translateText.flags;
                    if (z12) {
                        tLMethod_messages_translateText.flags = i4 | 2;
                        tLMethod_messages_translateText.text.addAll(dqcVar.c);
                    } else {
                        tLMethod_messages_translateText.flags = i4 | 1;
                        tLMethod_messages_translateText.peer = hqcVar.getMessagesController().m1(j13);
                        tLMethod_messages_translateText.id = dqcVar.b;
                    }
                    tLMethod_messages_translateText.to_lang = hqc.E(dqcVar.e);
                    int sendRequest = hqcVar.getConnectionsManager().sendRequest(tLMethod_messages_translateText, new ov0(hqcVar, dqcVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (hqcVar) {
                        dqcVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = dqcVar.e;
                while (i < dqcVar.b.size()) {
                    String str7 = str6;
                    voc.z0(((TLRPC.TL_textWithEntities) dqcVar.c.get(i)).text, null, str7, new tpc(hqcVar, (hyc) dqcVar.d.get(i), z12, ((Integer) dqcVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public rv0(u12 u12Var, t04 t04Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = u12Var;
        this.e = t04Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public rv0(yl5 yl5Var, ef[] efVarArr, boolean z, TLRPC.TL_error tL_error, long j, TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall) {
        this.a = (byte) 2;
        this.d = yl5Var;
        this.f = efVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = tLMethod_phone_inviteToGroupCall;
    }

    public rv0(kj6 kj6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = kj6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public rv0(jn8 jn8Var, pq7 pq7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = jn8Var;
        this.e = pq7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public rv0(k89 k89Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, gq3 gq3Var) {
        this.a = (byte) 6;
        this.d = k89Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = gq3Var;
    }

    public rv0(wv0 wv0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = wv0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public rv0(qjc qjcVar, TLObject tLObject, boolean z, long j, HashSet hashSet, g60 g60Var) {
        this.a = (byte) 10;
        this.d = qjcVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = g60Var;
    }

    public rv0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public rv0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
