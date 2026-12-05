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
public final class p85 implements fkc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public p85(b61 b61Var, b61 b61Var2, gp7 gp7Var, hvb hvbVar, ai4 ai4Var, x85 x85Var) {
        this.a = (byte) 1;
        this.b = b61Var;
        this.c = b61Var2;
        this.e = gp7Var;
        this.d = hvbVar;
        this.f = ai4Var;
        this.g = x85Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        jk3 jk3Var;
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
                xp7 xp7Var = (xp7) obj4;
                hvb hvbVar = (hvb) obj3;
                wu6 wu6Var = (wu6) obj2;
                String str = (String) obj;
                ((b61) obj7).setLoading(false);
                ((b61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    xp7Var.dismiss();
                    return;
                }
                c41.d0(str, xp7Var.E, hvbVar);
                wu6Var.run();
                return;
            case 1:
                b61 b61Var = (b61) obj6;
                gp7 gp7Var = (gp7) obj5;
                hvb hvbVar2 = (hvb) obj3;
                ai4 ai4Var = (ai4) obj4;
                x85 x85Var = (x85) obj2;
                String str2 = (String) obj;
                ((b61) obj7).setLoading(false);
                b61Var.setLoading(false);
                if (str2 == null) {
                    gp7Var.dismiss();
                    return;
                }
                c41.d0(str2, gp7Var.E, hvbVar2);
                ai4Var.run();
                if (!x85Var.n && !x85Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                b61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                k11 k11Var = (k11) obj6;
                oh5 oh5Var = (oh5) obj5;
                yh1 yh1Var = (yh1) obj4;
                Long l = (Long) obj3;
                ld2 ld2Var = (ld2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus == null) {
                    if (k11Var != null) {
                        k11Var.b();
                    }
                    if (oh5Var != null) {
                        oh5Var.run();
                        return;
                    }
                    return;
                }
                yh1Var.b(l.longValue(), tL_premium_boostsStatus, new p85(launchActivity, k11Var, l, tL_premium_boostsStatus, ld2Var, oh5Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                k11 k11Var2 = (k11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                ld2 ld2Var2 = (ld2) obj3;
                oh5 oh5Var2 = (oh5) obj2;
                xh1 xh1Var = (xh1) obj;
                String str4 = LaunchActivity.C1;
                if (k11Var2 != null) {
                    k11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof qn6) {
                    Q = ((qn6) Q).c0();
                }
                e eVar = Q;
                if (eVar != null) {
                    hvb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    u86 u86Var = new u86(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    u86Var.m1(xh1Var);
                    if (!(eVar instanceof bw1) ? !(!(eVar instanceof rl3) || (jk3Var = ((rl3) eVar).H3) == null || jk3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((bw1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    u86Var.l1(tL_premium_boostsStatus2, z2);
                    u86Var.n1(l2.longValue());
                    u86Var.X1 = ld2Var2;
                    eVar.showDialog(u86Var);
                    if (oh5Var2 != null) {
                        try {
                            oh5Var2.run();
                            return;
                        } catch (Exception e) {
                            ef4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final bs7 bs7Var = (bs7) obj7;
                ya6 ya6Var = (ya6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                ix2 ix2Var = (ix2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                lr7 lr7Var = bs7Var.a;
                if (lr7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = bs7Var.a().Y1(user.id);
                    } else {
                        userFull = null;
                    }
                    ny5 L = ny5.L(lr7Var, ya6Var);
                    d1a d1aVar = new d1a(lr7Var.getParentActivity(), bs7Var.b);
                    L.p = new en1(d1aVar, (byte) 1);
                    xr7 xr7Var = new xr7(bs7Var, user, str5, (byte) 0);
                    ny5 M = L.M();
                    M.b(2131231246, ag6.M0(2131753741, null), new oo1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232052, ag6.M0(2131751674, null), new wh7(bs7Var, L, str5, (byte) 14), false);
                    M.b(2131231787, ag6.M0(2131754368, null), new ob7(xr7Var, (byte) 14), false);
                    if (tL_contact == null && (user == null || !ix2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232107, ag6.M0(2131754370, null), new a20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231843, ag6.M0(2131748853, null), new wh7(bs7Var, str5, ix2Var, (byte) 15), false);
                        L.b(2131232093, ag6.M0(2131743115, null), new wr7(bs7Var, str5, (byte) 2), false);
                        L.b(2131232111, ag6.M0(2131751717, null), new wr7(bs7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, ag6.M0(2131747507, null));
                    } else {
                        spannableString = null;
                        L.b(2131232121, ag6.M0(2131745273, null), new mj7(bs7Var, user, (byte) 10), false);
                        if (!bjc.D(user)) {
                            L.b(2131232091, ag6.M0(2131743114, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    bs7 bs7Var2 = bs7Var;
                                    switch (b3) {
                                        case 0:
                                            lr7 lr7Var2 = bs7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            psc.m(user, false, z3, lr7Var2.getParentActivity(), userFull2, lr7Var2.getAccountInstance());
                                            return;
                                        default:
                                            lr7 lr7Var3 = bs7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            psc.m(user, true, z4, lr7Var3.getParentActivity(), userFull3, lr7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232427, ag6.M0(2131743204, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    bs7 bs7Var2 = bs7Var;
                                    switch (b3) {
                                        case 0:
                                            lr7 lr7Var2 = bs7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            psc.m(user, false, z3, lr7Var2.getParentActivity(), userFull2, lr7Var2.getAccountInstance());
                                            return;
                                        default:
                                            lr7 lr7Var3 = bs7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            psc.m(user, true, z4, lr7Var3.getParentActivity(), userFull3, lr7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232093, ag6.M0(2131743115, null), new wr7(bs7Var, str5, (byte) 0), false);
                        L.b(2131232111, ag6.M0(2131751717, null), new wr7(bs7Var, str5, b), false);
                        L.k();
                        L.n(user, ag6.M0(2131743139, null), new wh7(bs7Var, d1aVar, user, (byte) 13));
                    }
                    if (characterStyle instanceof xfc) {
                        String url = ((xfc) characterStyle).getURL();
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
                    bs7Var.h(d1aVar, L, ya6Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                ly0 ly0Var = (ly0) obj3;
                bf bfVar = (bf) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((ly0[]) obj7)[0] = null;
                bx7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    bfVar.run();
                    return;
                }
                bx7.a = ly0Var;
                ly0Var.show();
                return;
        }
    }

    public p85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
