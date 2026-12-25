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
public final class qv0 implements Runnable {
    public final byte a;
    public final long b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object h;

    public qv0(uob uobVar, TLRPC.TL_error tL_error, boolean z, long j, cxc cxcVar, z6c z6cVar) {
        this.a = (byte) 9;
        this.d = uobVar;
        this.e = tL_error;
        this.c = z;
        this.b = j;
        this.f = cxcVar;
        this.h = z6cVar;
    }

    @Override
    public final void run() {
        co coVar;
        SpannableStringBuilder W2;
        b61 j;
        byte b = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                vv0 vv0Var = (vv0) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                TLObject tLObject = (TLObject) this.f;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.h;
                boolean z = this.c;
                long j2 = this.b;
                vv0Var.getClass();
                if (tL_error == null) {
                    TL_account.Password password = (TL_account.Password) tLObject;
                    twoStepVerificationActivity.H = password;
                    TwoStepVerificationActivity.m0(password);
                    vv0Var.x0(z, j2, twoStepVerificationActivity.l0(), twoStepVerificationActivity);
                    return;
                }
                return;
            case 1:
                r04 r04Var = (r04) this.e;
                String str = (String) this.f;
                TLRPC.Document document = (TLRPC.Document) this.h;
                long j3 = this.b;
                boolean z2 = this.c;
                ChatActivityEnterView chatActivityEnterView = ((s12) this.d).a;
                if (r04Var != null) {
                    int selectionEnd = r04Var.getSelectionEnd();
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
                                coVar = new co(document, r04Var.getPaint().getFontMetricsInt());
                            } else {
                                coVar = new co(j3, r04Var.getPaint().getFontMetricsInt());
                            }
                            if (!z2) {
                                coVar.fromEmojiKeyboard = true;
                            }
                            coVar.cacheType = rn.f();
                            spannableString.setSpan(coVar, 0, spannableString.length(), 33);
                            r04Var.setText(r04Var.getText().insert(selectionEnd, spannableString));
                            r04Var.setSelection(spannableString.length() + selectionEnd, selectionEnd + spannableString.length());
                        } catch (Exception e) {
                            rk4.g(e, true);
                        }
                        return;
                    } finally {
                        chatActivityEnterView.K3 = (byte) 0;
                    }
                }
                return;
            case 2:
                ul5 ul5Var = (ul5) this.d;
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
                    ul5Var.n1(null, j4, 3);
                    return;
                } else {
                    el.c0(ul5Var.a, tL_error2, (e) ul5Var.a2.O().getFragmentStack().get(ul5Var.a2.O().getFragmentStack().size() - 1), tLMethod_phone_inviteToGroupCall, new Object[0]);
                    return;
                }
            case 3:
                ij6 ij6Var = (ij6) this.d;
                TLObject tLObject2 = (TLObject) this.f;
                long j5 = this.b;
                String str2 = (String) this.h;
                boolean z4 = this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                int i2 = ij6Var.b;
                ij6Var.c();
                if (tLObject2 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject2;
                    cq7.w1(i2).p4(tL_contacts_resolvedPeer.users, false);
                    cq7.w1(i2).i4(tL_contacts_resolvedPeer.chats, false);
                    TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(tL_contacts_resolvedPeer.peer.user_id));
                    if (b2 != null) {
                        kgd kgdVar = new kgd(b2);
                        kgdVar.s = j5;
                        kgdVar.k0 = str2;
                        kgdVar.l0 = z4;
                        kgdVar.j0 = true;
                        ij6Var.v(kgdVar, false);
                        return;
                    }
                    return;
                } else if (tL_error3 != null) {
                    ij6.d().g0(tL_error3, false);
                    return;
                } else {
                    return;
                }
            case 4:
                cq7 cq7Var = (cq7) this.d;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.e;
                jv6 jv6Var = (jv6) this.f;
                long j6 = this.b;
                yp7 yp7Var = (yp7) this.h;
                boolean z5 = this.c;
                if (tL_channels_sendAsPeers == null) {
                    jv6Var.l(j6);
                    return;
                }
                SystemClock.elapsedRealtime();
                yp7Var.a = tL_channels_sendAsPeers;
                cq7Var.getNotificationCenter().k(16, Long.valueOf(j6), tL_channels_sendAsPeers, Boolean.valueOf(z5));
                return;
            case 5:
                jm8 jm8Var = (jm8) this.d;
                final cq7 cq7Var2 = (cq7) this.e;
                final long j7 = this.b;
                final boolean z6 = this.c;
                String str3 = (String) this.h;
                TLObject tLObject3 = (TLObject) this.f;
                cq7Var2.S1().l0(j7, z6, false);
                la7 la7Var = new la7((byte) 10);
                la7Var.b = new Runnable() {
                    @Override
                    public final void run() {
                        byte b3 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        cq7 cq7Var3 = cq7Var2;
                        switch (b3) {
                            case 0:
                                cq7Var3.S1().l0(j8, !z7, false);
                                return;
                            default:
                                cq7Var3.S1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                la7Var.c = new Runnable() {
                    @Override
                    public final void run() {
                        byte b3 = r5;
                        boolean z7 = z6;
                        long j8 = j7;
                        cq7 cq7Var3 = cq7Var2;
                        switch (b3) {
                            case 0:
                                cq7Var3.S1().l0(j8, !z7, false);
                                return;
                            default:
                                cq7Var3.S1().l0(j8, z7, true);
                                return;
                        }
                    }
                };
                if (!z6) {
                    W2 = cn.W2(uo6.a0(null, null, 2131744211, h03.m(10, str3, null)));
                } else {
                    W2 = cn.W2(uo6.a0(null, null, 2131744212, h03.m(10, str3, null)));
                }
                u51 V = new b61(jm8Var.H0, jm8Var.f0).V(Arrays.asList(tLObject3), W2, null, la7Var);
                V.a = 2;
                V.k(true);
                return;
            case 6:
                n79 n79Var = (n79) this.d;
                long j8 = this.b;
                TLRPC.TL_chatAdminRights tL_chatAdminRights = (TLRPC.TL_chatAdminRights) this.e;
                String str4 = (String) this.f;
                boolean z7 = this.c;
                ProfileActivity profileActivity = n79Var.b;
                bi2 bi2Var = new bi2(profileActivity.h1, -j8, tL_chatAdminRights, null, null, str4, 2, true, !z7, null);
                bi2Var.b1 = new m79(n79Var, (eq3) this.h);
                profileActivity.presentFragment(bi2Var);
                return;
            case 7:
                ndb ndbVar = (ndb) this.d;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.e;
                long j9 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.f;
                boolean z8 = this.c;
                j75 j75Var = (j75) this.h;
                rfb rfbVar = ndbVar.D2;
                if (j75Var != null) {
                    j = new b61(j75Var.c, ndbVar.K0);
                } else {
                    j = ndbVar.j();
                }
                b98.e(ndbVar.getContext(), ndbVar.a, tL_starGiftUnique, j9, tL_textWithEntities, !z8, ndbVar.K0, new jab(ndbVar, j75Var, (byte) 1), j, new kab(ndbVar, j75Var, (byte) 1), new lab(rfbVar, tL_starGiftUnique, (byte) 1));
                return;
            case 8:
                zfb zfbVar = (zfb) this.d;
                cxc cxcVar = (cxc) this.e;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.f;
                long j10 = this.b;
                TLRPC.TL_textWithEntities tL_textWithEntities2 = (TLRPC.TL_textWithEntities) this.h;
                boolean z9 = this.c;
                if (!zfbVar.e) {
                    zfb.c("NO_BALANCE");
                    cxcVar.a(null);
                    return;
                }
                zfbVar.E(starGift, j10, tL_textWithEntities2, z9, cxcVar);
                return;
            case 9:
                uob uobVar = (uob) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                boolean z10 = this.c;
                long j11 = this.b;
                cxc cxcVar2 = (cxc) this.f;
                z6c z6cVar = (z6c) this.h;
                if (tL_error4 != null) {
                    if (tL_error4.text.contains("BOOSTS_REQUIRED")) {
                        if (z10) {
                            cq7 w1 = cq7.w1(uobVar.a);
                            w1.I0().a(j11, new ooc(uobVar, cxcVar2, w1, j11, (byte) 9));
                            return;
                        }
                        cxcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.startsWith("STORY_LIVE_ALREADY_")) {
                        e R = LaunchActivity.R();
                        if (z10 && R != null) {
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, R.getContext());
                            alertDialog$Builder.a.V = uo6.M0(2131748465, null);
                            alertDialog$Builder.a.X = uo6.M0(2131748466, null);
                            y50.v(null, 2131747396, alertDialog$Builder, null);
                        }
                        cxcVar2.a(Boolean.FALSE);
                        return;
                    } else if (tL_error4.text.equalsIgnoreCase("PREMIUM_ACCOUNT_REQUIRED")) {
                        e R2 = LaunchActivity.R();
                        if (z10 && R2 != null) {
                            R2.showDialog(new a19(R2, 14, true));
                        }
                        cxcVar2.a(Boolean.FALSE);
                        return;
                    } else {
                        b61 Y = b61.Y();
                        if (Y != null) {
                            Y.g0(tL_error4, false);
                        }
                        cxcVar2.a(Boolean.FALSE);
                        return;
                    }
                }
                cxcVar2.a(Boolean.TRUE);
                return;
            case 10:
                gic gicVar = (gic) this.d;
                TLObject tLObject4 = (TLObject) this.f;
                boolean z11 = this.c;
                long j12 = this.b;
                HashSet hashSet = (HashSet) this.e;
                g60 g60Var = (g60) this.h;
                if (tLObject4 != null) {
                    if (z11) {
                        jv6 jv6Var2 = new jv6();
                        TLRPC.TL_messages_savedDialogs tL_messages_savedDialogs = (TLRPC.TL_messages_savedDialogs) tLObject4;
                        ArrayList l = nx4.l(tL_messages_savedDialogs.dialogs);
                        for (int i3 = 0; i3 < tL_messages_savedDialogs.messages.size(); i3++) {
                            jv6Var2.k(tL_messages_savedDialogs.messages.get(i3).id, tL_messages_savedDialogs.messages.get(i3));
                        }
                        cn.g3(new p27(gicVar, tL_messages_savedDialogs, j12, l, jv6Var2, hashSet, g60Var));
                        return;
                    }
                    jv6 jv6Var3 = new jv6();
                    TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject4;
                    while (b < tL_messages_forumTopics.messages.size()) {
                        jv6Var3.k(tL_messages_forumTopics.messages.get(b).id, tL_messages_forumTopics.messages.get(b));
                        b++;
                    }
                    cn.g3(new mp1(gicVar, tLObject4, j12, tL_messages_forumTopics, jv6Var3, g60Var, (byte) 7));
                    return;
                }
                return;
            default:
                yoc yocVar = (yoc) this.d;
                HashMap hashMap = (HashMap) this.e;
                long j13 = this.b;
                uoc uocVar = (uoc) this.f;
                boolean z12 = this.c;
                HashSet hashSet2 = (HashSet) this.h;
                synchronized (yocVar) {
                    ArrayList arrayList = (ArrayList) hashMap.get(Long.valueOf(j13));
                    if (arrayList != null) {
                        arrayList.remove(uocVar);
                        if (arrayList.isEmpty()) {
                            hashMap.remove(Long.valueOf(j13));
                        }
                    }
                }
                String str5 = yocVar.getMessagesController().r4.Z2.f;
                if (!"alternative".equals(str5) && !"system".equals(str5)) {
                    TLMethod_messages_translateText tLMethod_messages_translateText = new TLMethod_messages_translateText();
                    int i4 = tLMethod_messages_translateText.flags;
                    if (z12) {
                        tLMethod_messages_translateText.flags = i4 | 2;
                        tLMethod_messages_translateText.text.addAll(uocVar.c);
                    } else {
                        tLMethod_messages_translateText.flags = i4 | 1;
                        tLMethod_messages_translateText.peer = yocVar.getMessagesController().n1(j13);
                        tLMethod_messages_translateText.id = uocVar.b;
                    }
                    tLMethod_messages_translateText.to_lang = yoc.E(uocVar.e);
                    int sendRequest = yocVar.getConnectionsManager().sendRequest(tLMethod_messages_translateText, new nv0(yocVar, uocVar, z12, j13, hashSet2, (byte) 6));
                    synchronized (yocVar) {
                        uocVar.h = sendRequest;
                    }
                    return;
                }
                String str6 = uocVar.e;
                while (i < uocVar.b.size()) {
                    String str7 = str6;
                    onc.z0(((TLRPC.TL_textWithEntities) uocVar.c.get(i)).text, null, str7, new koc(yocVar, (zwc) uocVar.d.get(i), z12, ((Integer) uocVar.b.get(i)).intValue(), str6, j13, (byte) 0));
                    i++;
                    str6 = str7;
                }
                return;
        }
    }

    public qv0(s12 s12Var, r04 r04Var, String str, TLRPC.Document document, long j, boolean z) {
        this.a = (byte) 1;
        this.d = s12Var;
        this.e = r04Var;
        this.f = str;
        this.h = document;
        this.b = j;
        this.c = z;
    }

    public qv0(ul5 ul5Var, ef[] efVarArr, boolean z, TLRPC.TL_error tL_error, long j, TLMethod_phone_inviteToGroupCall tLMethod_phone_inviteToGroupCall) {
        this.a = (byte) 2;
        this.d = ul5Var;
        this.f = efVarArr;
        this.c = z;
        this.e = tL_error;
        this.b = j;
        this.h = tLMethod_phone_inviteToGroupCall;
    }

    public qv0(ij6 ij6Var, TLObject tLObject, long j, String str, boolean z, TLRPC.TL_error tL_error) {
        this.a = (byte) 3;
        this.d = ij6Var;
        this.f = tLObject;
        this.b = j;
        this.h = str;
        this.c = z;
        this.e = tL_error;
    }

    public qv0(jm8 jm8Var, cq7 cq7Var, long j, boolean z, String str, TLObject tLObject) {
        this.a = (byte) 5;
        this.d = jm8Var;
        this.e = cq7Var;
        this.b = j;
        this.c = z;
        this.h = str;
        this.f = tLObject;
    }

    public qv0(n79 n79Var, long j, TLRPC.TL_chatAdminRights tL_chatAdminRights, String str, boolean z, eq3 eq3Var) {
        this.a = (byte) 6;
        this.d = n79Var;
        this.b = j;
        this.e = tL_chatAdminRights;
        this.f = str;
        this.c = z;
        this.h = eq3Var;
    }

    public qv0(vv0 vv0Var, TLRPC.TL_error tL_error, TLObject tLObject, TwoStepVerificationActivity twoStepVerificationActivity, boolean z, long j) {
        this.a = (byte) 0;
        this.d = vv0Var;
        this.e = tL_error;
        this.f = tLObject;
        this.h = twoStepVerificationActivity;
        this.c = z;
        this.b = j;
    }

    public qv0(gic gicVar, TLObject tLObject, boolean z, long j, HashSet hashSet, g60 g60Var) {
        this.a = (byte) 10;
        this.d = gicVar;
        this.f = tLObject;
        this.c = z;
        this.b = j;
        this.e = hashSet;
        this.h = g60Var;
    }

    public qv0(Object obj, Object obj2, long j, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = j;
        this.f = obj3;
        this.c = z;
        this.h = obj4;
    }

    public qv0(Object obj, Object obj2, Object obj3, long j, Object obj4, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.f = obj3;
        this.b = j;
        this.h = obj4;
        this.c = z;
    }
}
