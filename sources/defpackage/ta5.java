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
public final class ta5 implements zmc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public ta5(o61 o61Var, o61 o61Var2, hr7 hr7Var, ayb aybVar, pj4 pj4Var, bb5 bb5Var) {
        this.a = (byte) 1;
        this.b = o61Var;
        this.c = o61Var2;
        this.e = hr7Var;
        this.d = aybVar;
        this.f = pj4Var;
        this.g = bb5Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        gl3 gl3Var;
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
                yr7 yr7Var = (yr7) obj4;
                ayb aybVar = (ayb) obj3;
                uw6 uw6Var = (uw6) obj2;
                String str = (String) obj;
                ((o61) obj7).setLoading(false);
                ((o61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    yr7Var.dismiss();
                    return;
                }
                m41.d0(str, yr7Var.E, aybVar);
                uw6Var.run();
                return;
            case 1:
                o61 o61Var = (o61) obj6;
                hr7 hr7Var = (hr7) obj5;
                ayb aybVar2 = (ayb) obj3;
                pj4 pj4Var = (pj4) obj4;
                bb5 bb5Var = (bb5) obj2;
                String str2 = (String) obj;
                ((o61) obj7).setLoading(false);
                o61Var.setLoading(false);
                if (str2 == null) {
                    hr7Var.dismiss();
                    return;
                }
                m41.d0(str2, hr7Var.E, aybVar2);
                pj4Var.run();
                if (!bb5Var.n && !bb5Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                o61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                u11 u11Var = (u11) obj6;
                a86 a86Var = (a86) obj5;
                ji1 ji1Var = (ji1) obj4;
                Long l = (Long) obj3;
                yd2 yd2Var = (yd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.D1;
                if (tL_premium_boostsStatus == null) {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (a86Var != null) {
                        a86Var.run();
                        return;
                    }
                    return;
                }
                ji1Var.b(l.longValue(), tL_premium_boostsStatus, new ta5(launchActivity, u11Var, l, tL_premium_boostsStatus, yd2Var, a86Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                u11 u11Var2 = (u11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                yd2 yd2Var2 = (yd2) obj3;
                a86 a86Var2 = (a86) obj2;
                ii1 ii1Var = (ii1) obj;
                String str4 = LaunchActivity.D1;
                if (u11Var2 != null) {
                    u11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof zp6) {
                    Q = ((zp6) Q).d0();
                }
                e eVar = Q;
                if (eVar != null) {
                    ayb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    cb6 cb6Var = new cb6(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    cb6Var.m1(ii1Var);
                    if (!(eVar instanceof gw1) ? !(!(eVar instanceof om3) || (gl3Var = ((om3) eVar).H3) == null || gl3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((gw1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    cb6Var.l1(tL_premium_boostsStatus2, z2);
                    cb6Var.n1(l2.longValue());
                    cb6Var.X1 = yd2Var2;
                    eVar.showDialog(cb6Var);
                    if (a86Var2 != null) {
                        try {
                            a86Var2.run();
                            return;
                        } catch (Exception e) {
                            cg4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final cu7 cu7Var = (cu7) obj7;
                gd6 gd6Var = (gd6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                by2 by2Var = (by2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                nt7 nt7Var = cu7Var.a;
                if (nt7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = cu7Var.a().Y1(user.id);
                    } else {
                        userFull = null;
                    }
                    t06 L = t06.L(nt7Var, gd6Var);
                    k3a k3aVar = new k3a(nt7Var.getParentActivity(), cu7Var.b);
                    L.p = new ln1(k3aVar, (byte) 1);
                    yt7 yt7Var = new yt7(cu7Var, user, str5, (byte) 0);
                    t06 M = L.M();
                    M.b(2131231246, ii6.M0(2131753742, null), new uo1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232054, ii6.M0(2131751676, null), new gj7(cu7Var, L, str5, (byte) 15), false);
                    M.b(2131231788, ii6.M0(2131754368, null), new da7(yt7Var, (byte) 18), false);
                    if (tL_contact == null && (user == null || !by2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232109, ii6.M0(2131754370, null), new j20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231844, ii6.M0(2131748828, null), new gj7(cu7Var, str5, by2Var, (byte) 16), false);
                        L.b(2131232095, ii6.M0(2131743077, null), new xt7(cu7Var, str5, (byte) 2), false);
                        L.b(2131232113, ii6.M0(2131751719, null), new xt7(cu7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, ii6.M0(2131747475, null));
                    } else {
                        spannableString = null;
                        L.b(2131232123, ii6.M0(2131745235, null), new gl7(cu7Var, user, (byte) 13), false);
                        if (!tlc.D(user)) {
                            L.b(2131232093, ii6.M0(2131743076, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    cu7 cu7Var2 = cu7Var;
                                    switch (b3) {
                                        case 0:
                                            nt7 nt7Var2 = cu7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            jvc.m(user, false, z3, nt7Var2.getParentActivity(), userFull2, nt7Var2.getAccountInstance());
                                            return;
                                        default:
                                            nt7 nt7Var3 = cu7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            jvc.m(user, true, z4, nt7Var3.getParentActivity(), userFull3, nt7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232429, ii6.M0(2131743166, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    cu7 cu7Var2 = cu7Var;
                                    switch (b3) {
                                        case 0:
                                            nt7 nt7Var2 = cu7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            jvc.m(user, false, z3, nt7Var2.getParentActivity(), userFull2, nt7Var2.getAccountInstance());
                                            return;
                                        default:
                                            nt7 nt7Var3 = cu7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            jvc.m(user, true, z4, nt7Var3.getParentActivity(), userFull3, nt7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232095, ii6.M0(2131743077, null), new xt7(cu7Var, str5, (byte) 0), false);
                        L.b(2131232113, ii6.M0(2131751719, null), new xt7(cu7Var, str5, b), false);
                        L.k();
                        L.n(user, ii6.M0(2131743101, null), new gj7(cu7Var, k3aVar, user, (byte) 14));
                    }
                    if (characterStyle instanceof oic) {
                        String url = ((oic) characterStyle).getURL();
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
                    cu7Var.h(k3aVar, L, gd6Var, characterStyle, spannableString2);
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
                bz7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    ofVar.run();
                    return;
                }
                bz7.a = vy0Var;
                vy0Var.show();
                return;
        }
    }

    public ta5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
