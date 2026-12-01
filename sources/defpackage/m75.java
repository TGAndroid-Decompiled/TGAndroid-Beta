package defpackage;

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class m75 implements shc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public m75(o51 o51Var, o51 o51Var2, fo7 fo7Var, ysb ysbVar, ug4 ug4Var, u75 u75Var) {
        this.a = (byte) 1;
        this.b = o51Var;
        this.c = o51Var2;
        this.e = fo7Var;
        this.d = ysbVar;
        this.f = ug4Var;
        this.g = u75Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        qj3 qj3Var;
        final TLRPC.UserFull userFull;
        SpannableString spannableString;
        byte b;
        SpannableString spannableString2;
        byte b2 = this.a;
        Object obj2 = this.g;
        Object obj3 = this.d;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.c;
        Object obj7 = this.b;
        boolean z2 = false;
        switch (b2) {
            case 0:
                wo7 wo7Var = (wo7) obj4;
                ysb ysbVar = (ysb) obj3;
                st6 st6Var = (st6) obj2;
                String str = (String) obj;
                ((o51) obj7).setLoading(false);
                ((o51) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    wo7Var.dismiss();
                    return;
                }
                p31.d0(str, wo7Var.E, ysbVar);
                st6Var.run();
                return;
            case 1:
                o51 o51Var = (o51) obj6;
                fo7 fo7Var = (fo7) obj5;
                ysb ysbVar2 = (ysb) obj3;
                ug4 ug4Var = (ug4) obj4;
                u75 u75Var = (u75) obj2;
                String str2 = (String) obj;
                ((o51) obj7).setLoading(false);
                o51Var.setLoading(false);
                if (str2 == null) {
                    fo7Var.dismiss();
                    return;
                }
                p31.d0(str2, fo7Var.E, ysbVar2);
                ug4Var.run();
                if (!u75Var.n && !u75Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                o51Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                x01 x01Var = (x01) obj6;
                uj5 uj5Var = (uj5) obj5;
                lh1 lh1Var = (lh1) obj4;
                Long l = (Long) obj3;
                yc2 yc2Var = (yc2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus == null) {
                    if (x01Var != null) {
                        x01Var.b();
                    }
                    if (uj5Var != null) {
                        uj5Var.run();
                        return;
                    }
                    return;
                }
                lh1Var.b(l.longValue(), tL_premium_boostsStatus, new m75(launchActivity, x01Var, l, tL_premium_boostsStatus, yc2Var, uj5Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                x01 x01Var2 = (x01) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                yc2 yc2Var2 = (yc2) obj3;
                uj5 uj5Var2 = (uj5) obj2;
                kh1 kh1Var = (kh1) obj;
                String str4 = LaunchActivity.C1;
                if (x01Var2 != null) {
                    x01Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof mm6) {
                    Q = ((mm6) Q).b0();
                }
                e eVar = Q;
                if (eVar != null) {
                    ysb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    p76 p76Var = new p76(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    p76Var.m1(kh1Var);
                    if (!(eVar instanceof ov1) ? !(!(eVar instanceof yk3) || (qj3Var = ((yk3) eVar).H3) == null || qj3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((ov1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    p76Var.l1(tL_premium_boostsStatus2, z2);
                    p76Var.n1(l2.longValue());
                    p76Var.X1 = yc2Var2;
                    eVar.showDialog(p76Var);
                    if (uj5Var2 != null) {
                        try {
                            uj5Var2.run();
                            return;
                        } catch (Exception e) {
                            ae4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final pq7 pq7Var = (pq7) obj7;
                t96 t96Var = (t96) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                pw2 pw2Var = (pw2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                gq7 gq7Var = pq7Var.a;
                if (gq7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = pq7Var.a().Y1(user.id);
                    } else {
                        userFull = null;
                    }
                    ix5 L = ix5.L(gq7Var, t96Var);
                    fz9 fz9Var = new fz9(gq7Var.getParentActivity(), pq7Var.b);
                    L.p = new rm1(fz9Var, (byte) 1);
                    lq7 lq7Var = new lq7(pq7Var, user, str5, (byte) 0);
                    ix5 M = L.M();
                    M.b(2131231246, ve6.M0(2131753741, null), new jo1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232052, ve6.M0(2131751674, null), new zg7(pq7Var, L, str5, (byte) 12), false);
                    M.b(2131231787, ve6.M0(2131754368, null), new gg7(lq7Var, (byte) 10), false);
                    if (tL_contact == null && (user == null || !pw2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232107, ve6.M0(2131754370, null), new m10(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231843, ve6.M0(2131748853, null), new zg7(pq7Var, str5, pw2Var, (byte) 13), false);
                        L.b(2131232093, ve6.M0(2131743166, null), new kq7(pq7Var, str5, (byte) 2), false);
                        L.b(2131232111, ve6.M0(2131751717, null), new kq7(pq7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, ve6.M0(2131747552, null));
                    } else {
                        spannableString = null;
                        L.b(2131232121, ve6.M0(2131745321, null), new cp7(pq7Var, user, (byte) 3), false);
                        if (!ogc.D(user)) {
                            L.b(2131232091, ve6.M0(2131743165, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    pq7 pq7Var2 = pq7Var;
                                    switch (b3) {
                                        case 0:
                                            gq7 gq7Var2 = pq7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            dqc.m(user, false, z3, gq7Var2.getParentActivity(), userFull2, gq7Var2.getAccountInstance());
                                            return;
                                        default:
                                            gq7 gq7Var3 = pq7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            dqc.m(user, true, z4, gq7Var3.getParentActivity(), userFull3, gq7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232427, ve6.M0(2131743255, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    pq7 pq7Var2 = pq7Var;
                                    switch (b3) {
                                        case 0:
                                            gq7 gq7Var2 = pq7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            dqc.m(user, false, z3, gq7Var2.getParentActivity(), userFull2, gq7Var2.getAccountInstance());
                                            return;
                                        default:
                                            gq7 gq7Var3 = pq7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            dqc.m(user, true, z4, gq7Var3.getParentActivity(), userFull3, gq7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232093, ve6.M0(2131743166, null), new kq7(pq7Var, str5, (byte) 0), false);
                        L.b(2131232111, ve6.M0(2131751717, null), new kq7(pq7Var, str5, b), false);
                        L.k();
                        L.n(user, ve6.M0(2131743190, null), new zg7(pq7Var, fz9Var, user, (byte) 11));
                    }
                    if (characterStyle instanceof ldc) {
                        String url = ((ldc) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, 204).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    pq7Var.h(fz9Var, L, t96Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                yx0 yx0Var = (yx0) obj3;
                se seVar = (se) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((yx0[]) obj7)[0] = null;
                bv7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    seVar.run();
                    return;
                }
                bv7.a = yx0Var;
                yx0Var.show();
                return;
        }
    }

    public m75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
