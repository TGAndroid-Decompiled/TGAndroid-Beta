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
public final class v85 implements mkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public v85(g61 g61Var, g61 g61Var2, mp7 mp7Var, nvb nvbVar, ei4 ei4Var, d95 d95Var) {
        this.a = (byte) 1;
        this.b = g61Var;
        this.c = g61Var2;
        this.e = mp7Var;
        this.d = nvbVar;
        this.f = ei4Var;
        this.g = d95Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        pk3 pk3Var;
        final TLRPC.UserFull userFull;
        SpannableString spannableString;
        byte b;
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
                dq7 dq7Var = (dq7) obj4;
                nvb nvbVar = (nvb) obj3;
                cv6 cv6Var = (cv6) obj2;
                String str = (String) obj;
                ((g61) obj7).setLoading(false);
                ((g61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    dq7Var.dismiss();
                    return;
                }
                h41.d0(str, dq7Var.E, nvbVar);
                cv6Var.run();
                return;
            case 1:
                g61 g61Var = (g61) obj6;
                mp7 mp7Var = (mp7) obj5;
                nvb nvbVar2 = (nvb) obj3;
                ei4 ei4Var = (ei4) obj4;
                d95 d95Var = (d95) obj2;
                String str2 = (String) obj;
                ((g61) obj7).setLoading(false);
                g61Var.setLoading(false);
                if (str2 == null) {
                    mp7Var.dismiss();
                    return;
                }
                h41.d0(str2, mp7Var.E, nvbVar2);
                ei4Var.run();
                if (!d95Var.n && !d95Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                g61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                p11 p11Var = (p11) obj6;
                uh5 uh5Var = (uh5) obj5;
                ei1 ei1Var = (ei1) obj4;
                Long l = (Long) obj3;
                qd2 qd2Var = (qd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus == null) {
                    if (p11Var != null) {
                        p11Var.b();
                    }
                    if (uh5Var != null) {
                        uh5Var.run();
                        return;
                    }
                    return;
                }
                ei1Var.b(l.longValue(), tL_premium_boostsStatus, new v85(launchActivity, p11Var, l, tL_premium_boostsStatus, qd2Var, uh5Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                p11 p11Var2 = (p11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                qd2 qd2Var2 = (qd2) obj3;
                uh5 uh5Var2 = (uh5) obj2;
                di1 di1Var = (di1) obj;
                String str4 = LaunchActivity.C1;
                if (p11Var2 != null) {
                    p11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof wn6) {
                    Q = ((wn6) Q).c0();
                }
                e eVar = Q;
                if (eVar != null) {
                    nvb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    z86 z86Var = new z86(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    z86Var.m1(di1Var);
                    if (!(eVar instanceof gw1) ? !(!(eVar instanceof xl3) || (pk3Var = ((xl3) eVar).H3) == null || pk3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((gw1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    z86Var.l1(tL_premium_boostsStatus2, z2);
                    z86Var.n1(l2.longValue());
                    z86Var.X1 = qd2Var2;
                    eVar.showDialog(z86Var);
                    if (uh5Var2 != null) {
                        try {
                            uh5Var2.run();
                            return;
                        } catch (Exception e) {
                            if4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final hs7 hs7Var = (hs7) obj7;
                db6 db6Var = (db6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                nx2 nx2Var = (nx2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                rr7 rr7Var = hs7Var.a;
                if (rr7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = hs7Var.a().Y1(user.id);
                    } else {
                        userFull = null;
                    }
                    sy5 L = sy5.L(rr7Var, db6Var);
                    o1a o1aVar = new o1a(rr7Var.getParentActivity(), hs7Var.b);
                    L.p = new kn1(o1aVar, (byte) 1);
                    ds7 ds7Var = new ds7(hs7Var, user, str5, (byte) 0);
                    sy5 M = L.M();
                    M.b(2131231246, fg6.M0(2131753741, null), new uo1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232052, fg6.M0(2131751675, null), new ci7(hs7Var, L, str5, (byte) 14), false);
                    M.b(2131231787, fg6.M0(2131754368, null), new ub7(ds7Var, (byte) 15), false);
                    if (tL_contact == null && (user == null || !nx2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232107, fg6.M0(2131754370, null), new f20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        L.b(2131231843, fg6.M0(2131748854, null), new ci7(hs7Var, str5, nx2Var, (byte) 15), false);
                        L.b(2131232093, fg6.M0(2131743116, null), new cs7(hs7Var, str5, (byte) 2), false);
                        L.b(2131232111, fg6.M0(2131751718, null), new cs7(hs7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, fg6.M0(2131747508, null));
                        spannableString = null;
                    } else {
                        spannableString = null;
                        L.b(2131232121, fg6.M0(2131745274, null), new sj7(hs7Var, user, (byte) 10), false);
                        if (!ijc.D(user)) {
                            L.b(2131232091, fg6.M0(2131743115, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    hs7 hs7Var2 = hs7Var;
                                    switch (b3) {
                                        case 0:
                                            rr7 rr7Var2 = hs7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            xsc.m(user, false, z3, rr7Var2.getParentActivity(), userFull2, rr7Var2.getAccountInstance());
                                            return;
                                        default:
                                            rr7 rr7Var3 = hs7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            xsc.m(user, true, z4, rr7Var3.getParentActivity(), userFull3, rr7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232427, fg6.M0(2131743205, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    hs7 hs7Var2 = hs7Var;
                                    switch (b3) {
                                        case 0:
                                            rr7 rr7Var2 = hs7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            xsc.m(user, false, z3, rr7Var2.getParentActivity(), userFull2, rr7Var2.getAccountInstance());
                                            return;
                                        default:
                                            rr7 rr7Var3 = hs7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            xsc.m(user, true, z4, rr7Var3.getParentActivity(), userFull3, rr7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232093, fg6.M0(2131743116, null), new cs7(hs7Var, str5, (byte) 0), false);
                        L.b(2131232111, fg6.M0(2131751718, null), new cs7(hs7Var, str5, b), false);
                        L.k();
                        L.n(user, fg6.M0(2131743140, null), new ci7(hs7Var, o1aVar, user, (byte) 13));
                    }
                    if (characterStyle instanceof egc) {
                        String url = ((egc) characterStyle).getURL();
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
                        spannableString = new SpannableString(trim);
                        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    }
                    hs7Var.h(o1aVar, L, db6Var, characterStyle, spannableString);
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                qy0 qy0Var = (qy0) obj3;
                hf hfVar = (hf) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((qy0[]) obj7)[0] = null;
                ix7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    hfVar.run();
                    return;
                }
                ix7.a = qy0Var;
                qy0Var.show();
                return;
        }
    }

    public v85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
