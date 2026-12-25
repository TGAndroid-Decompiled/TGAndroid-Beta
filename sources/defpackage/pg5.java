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
public final class pg5 implements cxc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public pg5(d81 d81Var, d81 d81Var2, jy7 jy7Var, z6c z6cVar, on4 on4Var, xg5 xg5Var) {
        this.a = (byte) 1;
        this.b = d81Var;
        this.c = d81Var2;
        this.e = jy7Var;
        this.d = z6cVar;
        this.f = on4Var;
        this.g = xg5Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        wo3 wo3Var;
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
                az7 az7Var = (az7) obj4;
                z6c z6cVar = (z6c) obj3;
                j37 j37Var = (j37) obj2;
                String str = (String) obj;
                ((d81) obj7).setLoading(false);
                ((d81) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    az7Var.dismiss();
                    return;
                }
                b61.d0(str, az7Var.H, z6cVar);
                j37Var.run();
                return;
            case 1:
                d81 d81Var = (d81) obj6;
                jy7 jy7Var = (jy7) obj5;
                z6c z6cVar2 = (z6c) obj3;
                on4 on4Var = (on4) obj4;
                xg5 xg5Var = (xg5) obj2;
                String str2 = (String) obj;
                ((d81) obj7).setLoading(false);
                d81Var.setLoading(false);
                if (str2 == null) {
                    jy7Var.dismiss();
                    return;
                }
                b61.d0(str2, jy7Var.H, z6cVar2);
                on4Var.run();
                if (!xg5Var.n && !xg5Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                d81Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                j31 j31Var = (j31) obj6;
                mc6 mc6Var = (mc6) obj5;
                zj1 zj1Var = (zj1) obj4;
                Long l = (Long) obj3;
                dg2 dg2Var = (dg2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.I1;
                if (tL_premium_boostsStatus == null) {
                    if (j31Var != null) {
                        j31Var.b();
                    }
                    if (mc6Var != null) {
                        mc6Var.run();
                        return;
                    }
                    return;
                }
                zj1Var.b(l.longValue(), tL_premium_boostsStatus, new pg5(launchActivity, j31Var, l, tL_premium_boostsStatus, dg2Var, mc6Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                j31 j31Var2 = (j31) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                dg2 dg2Var2 = (dg2) obj3;
                mc6 mc6Var2 = (mc6) obj2;
                yj1 yj1Var = (yj1) obj;
                String str4 = LaunchActivity.I1;
                if (j31Var2 != null) {
                    j31Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof pw6) {
                    R = ((pw6) R).j0();
                }
                e eVar = R;
                if (eVar != null) {
                    z6c resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    ph6 ph6Var = new ph6(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    ph6Var.n1(yj1Var);
                    if (!(eVar instanceof wx1) ? !(!(eVar instanceof eq3) || (wo3Var = ((eq3) eVar).K3) == null || wo3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((wx1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    ph6Var.m1(tL_premium_boostsStatus2, z2);
                    ph6Var.o1(l2.longValue());
                    ph6Var.a2 = dg2Var2;
                    eVar.showDialog(ph6Var);
                    if (mc6Var2 != null) {
                        try {
                            mc6Var2.run();
                            return;
                        } catch (Exception e) {
                            rk4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final d18 d18Var = (d18) obj7;
                tj6 tj6Var = (tj6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                h03 h03Var = (h03) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                o08 o08Var = d18Var.a;
                if (o08Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = d18Var.a().c2(user.id);
                    } else {
                        userFull = null;
                    }
                    d76 L = d76.L(o08Var, tj6Var);
                    qba qbaVar = new qba(o08Var.getParentActivity(), d18Var.b);
                    L.p = new dp1(qbaVar, (byte) 1);
                    z08 z08Var = new z08(d18Var, user, str5, (byte) 0);
                    d76 M = L.M();
                    M.b(2131231249, uo6.M0(2131753710, null), new wq1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232059, uo6.M0(2131751640, null), new gn7(d18Var, L, str5, (byte) 20), false);
                    M.b(2131231793, uo6.M0(2131754368, null), new r17(z08Var, (byte) 28), false);
                    if (tL_contact == null && (user == null || !h03Var.j0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232114, uo6.M0(2131754370, null), new u30(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231849, uo6.M0(2131748749, null), new gn7(d18Var, str5, h03Var, (byte) 21), false);
                        L.b(2131232100, uo6.M0(2131742968, null), new y08(d18Var, str5, (byte) 2), false);
                        L.b(2131232118, uo6.M0(2131751683, null), new y08(d18Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, uo6.M0(2131747398, null));
                    } else {
                        spannableString = null;
                        L.b(2131232128, uo6.M0(2131745157, null), new wq7(d18Var, user, (byte) 25), false);
                        if (!lvc.D(user)) {
                            L.b(2131232098, uo6.M0(2131742967, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    d18 d18Var2 = d18Var;
                                    switch (b3) {
                                        case 0:
                                            o08 o08Var2 = d18Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            t6d.m(user, false, z3, o08Var2.getParentActivity(), userFull2, o08Var2.getAccountInstance());
                                            return;
                                        default:
                                            o08 o08Var3 = d18Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            t6d.m(user, true, z4, o08Var3.getParentActivity(), userFull3, o08Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232434, uo6.M0(2131743057, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    d18 d18Var2 = d18Var;
                                    switch (b3) {
                                        case 0:
                                            o08 o08Var2 = d18Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            t6d.m(user, false, z3, o08Var2.getParentActivity(), userFull2, o08Var2.getAccountInstance());
                                            return;
                                        default:
                                            o08 o08Var3 = d18Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            t6d.m(user, true, z4, o08Var3.getParentActivity(), userFull3, o08Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232100, uo6.M0(2131742968, null), new y08(d18Var, str5, (byte) 0), false);
                        L.b(2131232118, uo6.M0(2131751683, null), new y08(d18Var, str5, b), false);
                        L.k();
                        L.n(user, uo6.M0(2131742992, null), new gn7(d18Var, qbaVar, user, (byte) 19));
                    }
                    if (characterStyle instanceof esc) {
                        String url = ((esc) characterStyle).getURL();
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
                    d18Var.h(qbaVar, L, tj6Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                h01 h01Var = (h01) obj3;
                pg pgVar = (pg) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((h01[]) obj7)[0] = null;
                f68.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    pgVar.run();
                    return;
                }
                f68.a = h01Var;
                h01Var.show();
                return;
        }
    }

    public pg5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
