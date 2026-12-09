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
public final class aa5 implements glc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public aa5(l61 l61Var, l61 l61Var2, uq7 uq7Var, iwb iwbVar, ii4 ii4Var, ia5 ia5Var) {
        this.a = (byte) 1;
        this.b = l61Var;
        this.c = l61Var2;
        this.e = uq7Var;
        this.d = iwbVar;
        this.f = ii4Var;
        this.g = ia5Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        tk3 tk3Var;
        boolean z2;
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
        switch (b2) {
            case 0:
                lr7 lr7Var = (lr7) obj4;
                iwb iwbVar = (iwb) obj3;
                hw6 hw6Var = (hw6) obj2;
                String str = (String) obj;
                ((l61) obj7).setLoading(false);
                ((l61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    lr7Var.dismiss();
                    return;
                }
                m41.d0(str, lr7Var.E, iwbVar);
                hw6Var.run();
                return;
            case 1:
                l61 l61Var = (l61) obj6;
                uq7 uq7Var = (uq7) obj5;
                iwb iwbVar2 = (iwb) obj3;
                ii4 ii4Var = (ii4) obj4;
                ia5 ia5Var = (ia5) obj2;
                String str2 = (String) obj;
                ((l61) obj7).setLoading(false);
                l61Var.setLoading(false);
                if (str2 == null) {
                    uq7Var.dismiss();
                    return;
                }
                m41.d0(str2, uq7Var.E, iwbVar2);
                ii4Var.run();
                if (!ia5Var.n && !ia5Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                l61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                u11 u11Var = (u11) obj6;
                g76 g76Var = (g76) obj5;
                ii1 ii1Var = (ii1) obj4;
                Long l = (Long) obj3;
                vd2 vd2Var = (vd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus == null) {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (g76Var != null) {
                        g76Var.run();
                        return;
                    }
                    return;
                }
                ii1Var.b(l.longValue(), tL_premium_boostsStatus, new aa5(launchActivity, u11Var, l, tL_premium_boostsStatus, vd2Var, g76Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                u11 u11Var2 = (u11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                vd2 vd2Var2 = (vd2) obj3;
                g76 g76Var2 = (g76) obj2;
                hi1 hi1Var = (hi1) obj;
                String str4 = LaunchActivity.C1;
                if (u11Var2 != null) {
                    u11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof cp6) {
                    Q = ((cp6) Q).c0();
                }
                e eVar = Q;
                if (eVar != null) {
                    iwb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    fa6 fa6Var = new fa6(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    fa6Var.m1(hi1Var);
                    if (!(eVar instanceof kw1) ? !(!(eVar instanceof bm3) || (tk3Var = ((bm3) eVar).H3) == null || tk3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((kw1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    fa6Var.l1(tL_premium_boostsStatus2, z2);
                    fa6Var.n1(l2.longValue());
                    fa6Var.X1 = vd2Var2;
                    eVar.showDialog(fa6Var);
                    if (g76Var2 != null) {
                        try {
                            g76Var2.run();
                            return;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final nt7 nt7Var = (nt7) obj7;
                ic6 ic6Var = (ic6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                sx2 sx2Var = (sx2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                zs7 zs7Var = nt7Var.a;
                if (zs7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = nt7Var.a().Y1(user.id);
                    } else {
                        userFull = null;
                    }
                    wz5 L = wz5.L(zs7Var, ic6Var);
                    j2a j2aVar = new j2a(zs7Var.getParentActivity(), nt7Var.b);
                    L.p = new pn1(j2aVar, (byte) 1);
                    cg7 cg7Var = new cg7(nt7Var, user, str5, (byte) 1);
                    wz5 M = L.M();
                    M.b(2131231246, kh6.M0(2131753741, null), new zo1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232054, kh6.M0(2131751675, null), new sj7(nt7Var, L, str5, (byte) 13), false);
                    M.b(2131231788, kh6.M0(2131754368, null), new o97(cg7Var, (byte) 19), false);
                    if (tL_contact == null && (user == null || !sx2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232109, kh6.M0(2131754370, null), new k20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231844, kh6.M0(2131748845, null), new sj7(nt7Var, str5, sx2Var, (byte) 14), false);
                        L.b(2131232095, kh6.M0(2131743107, null), new jt7(nt7Var, str5, (byte) 2), false);
                        L.b(2131232113, kh6.M0(2131751718, null), new jt7(nt7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, kh6.M0(2131747499, null));
                    } else {
                        spannableString = null;
                        L.b(2131232123, kh6.M0(2131745265, null), new sk7(nt7Var, user, (byte) 13), false);
                        if (!bkc.D(user)) {
                            L.b(2131232093, kh6.M0(2131743106, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    nt7 nt7Var2 = nt7Var;
                                    switch (b3) {
                                        case 0:
                                            zs7 zs7Var2 = nt7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            ptc.m(user, false, z3, zs7Var2.getParentActivity(), userFull2, zs7Var2.getAccountInstance());
                                            return;
                                        default:
                                            zs7 zs7Var3 = nt7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            ptc.m(user, true, z4, zs7Var3.getParentActivity(), userFull3, zs7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232429, kh6.M0(2131743196, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    nt7 nt7Var2 = nt7Var;
                                    switch (b3) {
                                        case 0:
                                            zs7 zs7Var2 = nt7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            ptc.m(user, false, z3, zs7Var2.getParentActivity(), userFull2, zs7Var2.getAccountInstance());
                                            return;
                                        default:
                                            zs7 zs7Var3 = nt7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            ptc.m(user, true, z4, zs7Var3.getParentActivity(), userFull3, zs7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232095, kh6.M0(2131743107, null), new jt7(nt7Var, str5, (byte) 0), false);
                        L.b(2131232113, kh6.M0(2131751718, null), new jt7(nt7Var, str5, b), false);
                        L.k();
                        L.n(user, kh6.M0(2131743131, null), new sj7(nt7Var, j2aVar, user, (byte) 12));
                    }
                    if (characterStyle instanceof ygc) {
                        String url = ((ygc) characterStyle).getURL();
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
                    nt7Var.h(j2aVar, L, ic6Var, characterStyle, spannableString2);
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
                ny7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    ofVar.run();
                    return;
                }
                ny7.a = vy0Var;
                vy0Var.show();
                return;
        }
    }

    public aa5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
