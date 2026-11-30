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
public final class l55 implements gfc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public l55(d51 d51Var, d51 d51Var2, dm7 dm7Var, kqb kqbVar, of4 of4Var, t55 t55Var) {
        this.a = (byte) 1;
        this.b = d51Var;
        this.c = d51Var2;
        this.e = dm7Var;
        this.d = kqbVar;
        this.f = of4Var;
        this.g = t55Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        ui3 ui3Var;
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
                um7 um7Var = (um7) obj4;
                kqb kqbVar = (kqb) obj3;
                rr6 rr6Var = (rr6) obj2;
                String str = (String) obj;
                ((d51) obj7).setLoading(false);
                ((d51) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    um7Var.dismiss();
                    return;
                }
                e31.d0(str, um7Var.F, kqbVar);
                rr6Var.run();
                return;
            case 1:
                d51 d51Var = (d51) obj6;
                dm7 dm7Var = (dm7) obj5;
                kqb kqbVar2 = (kqb) obj3;
                of4 of4Var = (of4) obj4;
                t55 t55Var = (t55) obj2;
                String str2 = (String) obj;
                ((d51) obj7).setLoading(false);
                d51Var.setLoading(false);
                if (str2 == null) {
                    dm7Var.dismiss();
                    return;
                }
                e31.d0(str2, dm7Var.F, kqbVar2);
                of4Var.run();
                if (!t55Var.n && !t55Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                d51Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                m01 m01Var = (m01) obj6;
                sh5 sh5Var = (sh5) obj5;
                zg1 zg1Var = (zg1) obj4;
                Long l = (Long) obj3;
                ec2 ec2Var = (ec2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus == null) {
                    if (m01Var != null) {
                        m01Var.b();
                    }
                    if (sh5Var != null) {
                        sh5Var.run();
                        return;
                    }
                    return;
                }
                zg1Var.b(l.longValue(), tL_premium_boostsStatus, new l55(launchActivity, m01Var, l, tL_premium_boostsStatus, ec2Var, sh5Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                m01 m01Var2 = (m01) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                ec2 ec2Var2 = (ec2) obj3;
                sh5 sh5Var2 = (sh5) obj2;
                yg1 yg1Var = (yg1) obj;
                String str4 = LaunchActivity.C1;
                if (m01Var2 != null) {
                    m01Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof kk6) {
                    Q = ((kk6) Q).a0();
                }
                e eVar = Q;
                if (eVar != null) {
                    kqb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    o56 o56Var = new o56(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    o56Var.s1(yg1Var);
                    if (!(eVar instanceof cv1) ? !(!(eVar instanceof dk3) || (ui3Var = ((dk3) eVar).H3) == null || ui3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((cv1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    o56Var.r1(tL_premium_boostsStatus2, z2);
                    o56Var.t1(l2.longValue());
                    o56Var.b2 = ec2Var2;
                    eVar.showDialog(o56Var);
                    if (sh5Var2 != null) {
                        try {
                            sh5Var2.run();
                            return;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final go7 go7Var = (go7) obj7;
                s76 s76Var = (s76) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                uv2 uv2Var = (uv2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                zn7 zn7Var = go7Var.a;
                if (zn7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = go7Var.a().Y1(user.id);
                    } else {
                        userFull = null;
                    }
                    gv5 L = gv5.L(zn7Var, s76Var);
                    ww9 ww9Var = new ww9(zn7Var.getParentActivity(), go7Var.b);
                    L.p = new fm1(ww9Var, (byte) 1);
                    ft ftVar = new ft(go7Var, user, str5, (byte) 29);
                    gv5 M = L.M();
                    M.b(2131231246, sc6.M0(2131753741, null), new xn1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232052, sc6.M0(2131751674, null), new oe7(go7Var, L, str5, (byte) 13), false);
                    M.b(2131231787, sc6.M0(2131754368, null), new vi7(ftVar, (byte) 8), false);
                    if (tL_contact == null && (user == null || !uv2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232107, sc6.M0(2131754370, null), new b10(L, M, (byte) 6), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231843, sc6.M0(2131748853, null), new oe7(go7Var, str5, uv2Var, (byte) 14), false);
                        L.b(2131232093, sc6.M0(2131743166, null), new co7(go7Var, str5, (byte) 2), false);
                        L.b(2131232111, sc6.M0(2131751717, null), new co7(go7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, sc6.M0(2131747552, null));
                    } else {
                        spannableString = null;
                        L.b(2131232121, sc6.M0(2131745321, null), new an7(go7Var, user, (byte) 3), false);
                        if (!cec.D(user)) {
                            L.b(2131232091, sc6.M0(2131743165, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    go7 go7Var2 = go7Var;
                                    switch (b3) {
                                        case 0:
                                            zn7 zn7Var2 = go7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            pnc.m(user, false, z3, zn7Var2.getParentActivity(), userFull2, zn7Var2.getAccountInstance());
                                            return;
                                        default:
                                            zn7 zn7Var3 = go7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            pnc.m(user, true, z4, zn7Var3.getParentActivity(), userFull3, zn7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232427, sc6.M0(2131743255, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    go7 go7Var2 = go7Var;
                                    switch (b3) {
                                        case 0:
                                            zn7 zn7Var2 = go7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            pnc.m(user, false, z3, zn7Var2.getParentActivity(), userFull2, zn7Var2.getAccountInstance());
                                            return;
                                        default:
                                            zn7 zn7Var3 = go7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            pnc.m(user, true, z4, zn7Var3.getParentActivity(), userFull3, zn7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232093, sc6.M0(2131743166, null), new co7(go7Var, str5, (byte) 0), false);
                        L.b(2131232111, sc6.M0(2131751717, null), new co7(go7Var, str5, b), false);
                        L.k();
                        L.n(user, sc6.M0(2131743190, null), new oe7(go7Var, ww9Var, user, (byte) 12));
                    }
                    if (characterStyle instanceof zac) {
                        String url = ((zac) characterStyle).getURL();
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
                    go7Var.h(ww9Var, L, s76Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                nx0 nx0Var = (nx0) obj3;
                se seVar = (se) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((nx0[]) obj7)[0] = null;
                ps7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    seVar.run();
                    return;
                }
                ps7.a = nx0Var;
                nx0Var.show();
                return;
        }
    }

    public l55(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
