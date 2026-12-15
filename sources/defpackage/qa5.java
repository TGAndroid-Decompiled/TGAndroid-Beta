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
public final class qa5 implements qmc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public qa5(o61 o61Var, o61 o61Var2, dr7 dr7Var, rxb rxbVar, mj4 mj4Var, ya5 ya5Var) {
        this.a = (byte) 1;
        this.b = o61Var;
        this.c = o61Var2;
        this.e = dr7Var;
        this.d = rxbVar;
        this.f = mj4Var;
        this.g = ya5Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        fl3 fl3Var;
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
                ur7 ur7Var = (ur7) obj4;
                rxb rxbVar = (rxb) obj3;
                qw6 qw6Var = (qw6) obj2;
                String str = (String) obj;
                ((o61) obj7).setLoading(false);
                ((o61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    ur7Var.dismiss();
                    return;
                }
                m41.d0(str, ur7Var.E, rxbVar);
                qw6Var.run();
                return;
            case 1:
                o61 o61Var = (o61) obj6;
                dr7 dr7Var = (dr7) obj5;
                rxb rxbVar2 = (rxb) obj3;
                mj4 mj4Var = (mj4) obj4;
                ya5 ya5Var = (ya5) obj2;
                String str2 = (String) obj;
                ((o61) obj7).setLoading(false);
                o61Var.setLoading(false);
                if (str2 == null) {
                    dr7Var.dismiss();
                    return;
                }
                m41.d0(str2, dr7Var.E, rxbVar2);
                mj4Var.run();
                if (!ya5Var.n && !ya5Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                o61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                u11 u11Var = (u11) obj6;
                x76 x76Var = (x76) obj5;
                ji1 ji1Var = (ji1) obj4;
                Long l = (Long) obj3;
                yd2 yd2Var = (yd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.D1;
                if (tL_premium_boostsStatus == null) {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (x76Var != null) {
                        x76Var.run();
                        return;
                    }
                    return;
                }
                ji1Var.b(l.longValue(), tL_premium_boostsStatus, new qa5(launchActivity, u11Var, l, tL_premium_boostsStatus, yd2Var, x76Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                u11 u11Var2 = (u11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                yd2 yd2Var2 = (yd2) obj3;
                x76 x76Var2 = (x76) obj2;
                ii1 ii1Var = (ii1) obj;
                String str4 = LaunchActivity.D1;
                if (u11Var2 != null) {
                    u11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof wp6) {
                    Q = ((wp6) Q).d0();
                }
                e eVar = Q;
                if (eVar != null) {
                    rxb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    za6 za6Var = new za6(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    za6Var.m1(ii1Var);
                    if (!(eVar instanceof gw1) ? !(!(eVar instanceof nm3) || (fl3Var = ((nm3) eVar).H3) == null || fl3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((gw1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    za6Var.l1(tL_premium_boostsStatus2, z2);
                    za6Var.n1(l2.longValue());
                    za6Var.X1 = yd2Var2;
                    eVar.showDialog(za6Var);
                    if (x76Var2 != null) {
                        try {
                            x76Var2.run();
                            return;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final yt7 yt7Var = (yt7) obj7;
                dd6 dd6Var = (dd6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                by2 by2Var = (by2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                jt7 jt7Var = yt7Var.a;
                if (jt7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = yt7Var.a().Y1(user.id);
                    } else {
                        userFull = null;
                    }
                    q06 L = q06.L(jt7Var, dd6Var);
                    g3a g3aVar = new g3a(jt7Var.getParentActivity(), yt7Var.b);
                    L.p = new ln1(g3aVar, (byte) 1);
                    ut7 ut7Var = new ut7(yt7Var, user, str5, (byte) 0);
                    q06 M = L.M();
                    M.b(2131231246, fi6.M0(2131753742, null), new uo1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232054, fi6.M0(2131751676, null), new cj7(yt7Var, L, str5, (byte) 15), false);
                    M.b(2131231788, fi6.M0(2131754368, null), new z97(ut7Var, (byte) 18), false);
                    if (tL_contact == null && (user == null || !by2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232109, fi6.M0(2131754370, null), new j20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231844, fi6.M0(2131748828, null), new cj7(yt7Var, str5, by2Var, (byte) 16), false);
                        L.b(2131232095, fi6.M0(2131743077, null), new tt7(yt7Var, str5, (byte) 2), false);
                        L.b(2131232113, fi6.M0(2131751719, null), new tt7(yt7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, fi6.M0(2131747475, null));
                    } else {
                        spannableString = null;
                        L.b(2131232123, fi6.M0(2131745235, null), new cl7(yt7Var, user, (byte) 12), false);
                        if (!klc.D(user)) {
                            L.b(2131232093, fi6.M0(2131743076, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    yt7 yt7Var2 = yt7Var;
                                    switch (b3) {
                                        case 0:
                                            jt7 jt7Var2 = yt7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            zuc.m(user, false, z3, jt7Var2.getParentActivity(), userFull2, jt7Var2.getAccountInstance());
                                            return;
                                        default:
                                            jt7 jt7Var3 = yt7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            zuc.m(user, true, z4, jt7Var3.getParentActivity(), userFull3, jt7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232429, fi6.M0(2131743166, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    yt7 yt7Var2 = yt7Var;
                                    switch (b3) {
                                        case 0:
                                            jt7 jt7Var2 = yt7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            zuc.m(user, false, z3, jt7Var2.getParentActivity(), userFull2, jt7Var2.getAccountInstance());
                                            return;
                                        default:
                                            jt7 jt7Var3 = yt7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            zuc.m(user, true, z4, jt7Var3.getParentActivity(), userFull3, jt7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232095, fi6.M0(2131743077, null), new tt7(yt7Var, str5, (byte) 0), false);
                        L.b(2131232113, fi6.M0(2131751719, null), new tt7(yt7Var, str5, b), false);
                        L.k();
                        L.n(user, fi6.M0(2131743101, null), new cj7(yt7Var, g3aVar, user, (byte) 14));
                    }
                    if (characterStyle instanceof fic) {
                        String url = ((fic) characterStyle).getURL();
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
                    yt7Var.h(g3aVar, L, dd6Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                vy0 vy0Var = (vy0) obj3;
                of ofVar = (of) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((vy0[]) obj7)[0] = null;
                xy7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    ofVar.run();
                    return;
                }
                xy7.a = vy0Var;
                vy0Var.show();
                return;
        }
    }

    public qa5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
