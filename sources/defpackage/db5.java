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
public final class db5 implements cqc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public db5(l61 l61Var, l61 l61Var2, ls7 ls7Var, k0c k0cVar, ui4 ui4Var, lb5 lb5Var) {
        this.a = (byte) 1;
        this.b = l61Var;
        this.c = l61Var2;
        this.e = ls7Var;
        this.d = k0cVar;
        this.f = ui4Var;
        this.g = lb5Var;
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
                ct7 ct7Var = (ct7) obj4;
                k0c k0cVar = (k0c) obj3;
                vx6 vx6Var = (vx6) obj2;
                String str = (String) obj;
                ((l61) obj7).setLoading(false);
                ((l61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    ct7Var.dismiss();
                    return;
                }
                j41.d0(str, ct7Var.E, k0cVar);
                vx6Var.run();
                return;
            case 1:
                l61 l61Var = (l61) obj6;
                ls7 ls7Var = (ls7) obj5;
                k0c k0cVar2 = (k0c) obj3;
                ui4 ui4Var = (ui4) obj4;
                lb5 lb5Var = (lb5) obj2;
                String str2 = (String) obj;
                ((l61) obj7).setLoading(false);
                l61Var.setLoading(false);
                if (str2 == null) {
                    ls7Var.dismiss();
                    return;
                }
                j41.d0(str2, ls7Var.E, k0cVar2);
                ui4Var.run();
                if (!lb5Var.n && !lb5Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                l61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                r11 r11Var = (r11) obj6;
                n86 n86Var = (n86) obj5;
                gi1 gi1Var = (gi1) obj4;
                Long l = (Long) obj3;
                yd2 yd2Var = (yd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.G1;
                if (tL_premium_boostsStatus == null) {
                    if (r11Var != null) {
                        r11Var.b();
                    }
                    if (n86Var != null) {
                        n86Var.run();
                        return;
                    }
                    return;
                }
                gi1Var.b(l.longValue(), tL_premium_boostsStatus, new db5(launchActivity, r11Var, l, tL_premium_boostsStatus, yd2Var, n86Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                r11 r11Var2 = (r11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                yd2 yd2Var2 = (yd2) obj3;
                n86 n86Var2 = (n86) obj2;
                fi1 fi1Var = (fi1) obj;
                String str4 = LaunchActivity.G1;
                if (r11Var2 != null) {
                    r11Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof qq6) {
                    R = ((qq6) R).c0();
                }
                e eVar = R;
                if (eVar != null) {
                    k0c resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    qb6 qb6Var = new qb6(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    qb6Var.n1(fi1Var);
                    if (!(eVar instanceof zv1) ? !(!(eVar instanceof om3) || (fl3Var = ((om3) eVar).H3) == null || fl3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((zv1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    qb6Var.m1(tL_premium_boostsStatus2, z2);
                    qb6Var.o1(l2.longValue());
                    qb6Var.X1 = yd2Var2;
                    eVar.showDialog(qb6Var);
                    if (n86Var2 != null) {
                        try {
                            n86Var2.run();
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
                final hv7 hv7Var = (hv7) obj7;
                ud6 ud6Var = (ud6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                yx2 yx2Var = (yx2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                su7 su7Var = hv7Var.a;
                if (su7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = hv7Var.a().a2(user.id);
                    } else {
                        userFull = null;
                    }
                    g16 L = g16.L(su7Var, ud6Var);
                    g5a g5aVar = new g5a(su7Var.getParentActivity(), hv7Var.b);
                    L.p = new in1(g5aVar, (byte) 1);
                    dv7 dv7Var = new dv7(hv7Var, user, str5, (byte) 0);
                    g16 M = L.M();
                    M.b(2131231248, wi6.M0(2131753742, null), new mo1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232058, wi6.M0(2131751673, null), new ki7(hv7Var, L, str5, (byte) 19), false);
                    M.b(2131231792, wi6.M0(2131754368, null), new hb7(dv7Var, (byte) 18), false);
                    if (tL_contact == null && (user == null || !yx2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232113, wi6.M0(2131754370, null), new j20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231848, wi6.M0(2131748779, null), new ki7(hv7Var, str5, yx2Var, (byte) 20), false);
                        L.b(2131232099, wi6.M0(2131742996, null), new cv7(hv7Var, str5, (byte) 2), false);
                        L.b(2131232117, wi6.M0(2131751716, null), new cv7(hv7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, wi6.M0(2131747426, null));
                    } else {
                        spannableString = null;
                        L.b(2131232127, wi6.M0(2131745185, null), new im7(hv7Var, user, (byte) 16), false);
                        if (!moc.D(user)) {
                            L.b(2131232097, wi6.M0(2131742995, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    hv7 hv7Var2 = hv7Var;
                                    switch (b3) {
                                        case 0:
                                            su7 su7Var2 = hv7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            syc.m(user, false, z3, su7Var2.getParentActivity(), userFull2, su7Var2.getAccountInstance());
                                            return;
                                        default:
                                            su7 su7Var3 = hv7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            syc.m(user, true, z4, su7Var3.getParentActivity(), userFull3, su7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232433, wi6.M0(2131743085, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    hv7 hv7Var2 = hv7Var;
                                    switch (b3) {
                                        case 0:
                                            su7 su7Var2 = hv7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            syc.m(user, false, z3, su7Var2.getParentActivity(), userFull2, su7Var2.getAccountInstance());
                                            return;
                                        default:
                                            su7 su7Var3 = hv7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            syc.m(user, true, z4, su7Var3.getParentActivity(), userFull3, su7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232099, wi6.M0(2131742996, null), new cv7(hv7Var, str5, (byte) 0), false);
                        L.b(2131232117, wi6.M0(2131751716, null), new cv7(hv7Var, str5, b), false);
                        L.k();
                        L.n(user, wi6.M0(2131743020, null), new ki7(hv7Var, g5aVar, user, (byte) 18));
                    }
                    if (characterStyle instanceof elc) {
                        String url = ((elc) characterStyle).getURL();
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
                    hv7Var.h(g5aVar, L, ud6Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                ry0 ry0Var = (ry0) obj3;
                of ofVar = (of) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((ry0[]) obj7)[0] = null;
                h08.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    ofVar.run();
                    return;
                }
                h08.a = ry0Var;
                ry0Var.show();
                return;
        }
    }

    public db5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
