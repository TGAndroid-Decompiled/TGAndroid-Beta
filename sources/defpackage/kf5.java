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
public final class kf5 implements yvc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public kf5(f71 f71Var, f71 f71Var2, mx7 mx7Var, f6c f6cVar, dn4 dn4Var, sf5 sf5Var) {
        this.a = (byte) 1;
        this.b = f71Var;
        this.c = f71Var2;
        this.e = mx7Var;
        this.d = f6cVar;
        this.f = dn4Var;
        this.g = sf5Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        tn3 tn3Var;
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
                dy7 dy7Var = (dy7) obj4;
                f6c f6cVar = (f6c) obj3;
                o27 o27Var = (o27) obj2;
                String str = (String) obj;
                ((f71) obj7).setLoading(false);
                ((f71) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    dy7Var.dismiss();
                    return;
                }
                d51.d0(str, dy7Var.H, f6cVar);
                o27Var.run();
                return;
            case 1:
                f71 f71Var = (f71) obj6;
                mx7 mx7Var = (mx7) obj5;
                f6c f6cVar2 = (f6c) obj3;
                dn4 dn4Var = (dn4) obj4;
                sf5 sf5Var = (sf5) obj2;
                String str2 = (String) obj;
                ((f71) obj7).setLoading(false);
                f71Var.setLoading(false);
                if (str2 == null) {
                    mx7Var.dismiss();
                    return;
                }
                d51.d0(str2, mx7Var.H, f6cVar2);
                dn4Var.run();
                if (!sf5Var.n && !sf5Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                f71Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                k21 k21Var = (k21) obj6;
                xb6 xb6Var = (xb6) obj5;
                dj1 dj1Var = (dj1) obj4;
                Long l = (Long) obj3;
                bf2 bf2Var = (bf2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.G1;
                if (tL_premium_boostsStatus == null) {
                    if (k21Var != null) {
                        k21Var.b();
                    }
                    if (xb6Var != null) {
                        xb6Var.run();
                        return;
                    }
                    return;
                }
                dj1Var.b(l.longValue(), tL_premium_boostsStatus, new kf5(launchActivity, k21Var, l, tL_premium_boostsStatus, bf2Var, xb6Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                k21 k21Var2 = (k21) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                bf2 bf2Var2 = (bf2) obj3;
                xb6 xb6Var2 = (xb6) obj2;
                cj1 cj1Var = (cj1) obj;
                String str4 = LaunchActivity.G1;
                if (k21Var2 != null) {
                    k21Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof iv6) {
                    Q = ((iv6) Q).j0();
                }
                e eVar = Q;
                if (eVar != null) {
                    f6c resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    ig6 ig6Var = new ig6(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    ig6Var.m1(cj1Var);
                    if (!(eVar instanceof zw1) ? !(!(eVar instanceof bp3) || (tn3Var = ((bp3) eVar).K3) == null || tn3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((zw1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    ig6Var.l1(tL_premium_boostsStatus2, z2);
                    ig6Var.n1(l2.longValue());
                    ig6Var.a2 = bf2Var2;
                    eVar.showDialog(ig6Var);
                    if (xb6Var2 != null) {
                        try {
                            xb6Var2.run();
                            return;
                        } catch (Exception e) {
                            pj4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final e08 e08Var = (e08) obj7;
                mi6 mi6Var = (mi6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                gz2 gz2Var = (gz2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                pz7 pz7Var = e08Var.a;
                if (pz7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = e08Var.a().Y1(user.id);
                    } else {
                        userFull = null;
                    }
                    y56 L = y56.L(pz7Var, mi6Var);
                    cba cbaVar = new cba(pz7Var.getParentActivity(), e08Var.b);
                    L.p = new go1(cbaVar, (byte) 1);
                    a08 a08Var = new a08(e08Var, user, str5, (byte) 0);
                    y56 M = L.M();
                    M.b(2131231248, on6.M0(2131753742, null), new aq1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232058, on6.M0(2131751676, null), new ln7(e08Var, L, str5, (byte) 16), false);
                    M.b(2131231792, on6.M0(2131754368, null), new vf7(a08Var, (byte) 20), false);
                    if (tL_contact == null && (user == null || !gz2Var.j0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232113, on6.M0(2131754370, null), new t20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231848, on6.M0(2131748792, null), new ln7((Object) e08Var, str5, (Object) gz2Var, (byte) 17), false);
                        L.b(2131232099, on6.M0(2131743041, null), new zz7(e08Var, str5, (byte) 2), false);
                        L.b(2131232117, on6.M0(2131751719, null), new zz7(e08Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, on6.M0(2131747439, null));
                    } else {
                        spannableString = null;
                        L.b(2131232127, on6.M0(2131745199, null), new dq7(e08Var, user, (byte) 23), false);
                        if (!muc.D(user)) {
                            L.b(2131232097, on6.M0(2131743040, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    e08 e08Var2 = e08Var;
                                    switch (b3) {
                                        case 0:
                                            pz7 pz7Var2 = e08Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            u5d.m(user, false, z3, pz7Var2.getParentActivity(), userFull2, pz7Var2.getAccountInstance());
                                            return;
                                        default:
                                            pz7 pz7Var3 = e08Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            u5d.m(user, true, z4, pz7Var3.getParentActivity(), userFull3, pz7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232433, on6.M0(2131743130, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    e08 e08Var2 = e08Var;
                                    switch (b3) {
                                        case 0:
                                            pz7 pz7Var2 = e08Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            u5d.m(user, false, z3, pz7Var2.getParentActivity(), userFull2, pz7Var2.getAccountInstance());
                                            return;
                                        default:
                                            pz7 pz7Var3 = e08Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            u5d.m(user, true, z4, pz7Var3.getParentActivity(), userFull3, pz7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232099, on6.M0(2131743041, null), new zz7(e08Var, str5, (byte) 0), false);
                        L.b(2131232117, on6.M0(2131751719, null), new zz7(e08Var, str5, b), false);
                        L.k();
                        L.n(user, on6.M0(2131743065, null), new ln7(e08Var, cbaVar, user, (byte) 15));
                    }
                    if (characterStyle instanceof frc) {
                        String url = ((frc) characterStyle).getURL();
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
                    e08Var.h(cbaVar, L, mi6Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                jz0 jz0Var = (jz0) obj3;
                pf pfVar = (pf) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((jz0[]) obj7)[0] = null;
                e58.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    pfVar.run();
                    return;
                }
                e58.a = jz0Var;
                jz0Var.show();
                return;
        }
    }

    public kf5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
