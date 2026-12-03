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
public final class f85 implements pic {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public f85(a61 a61Var, a61 a61Var2, uo7 uo7Var, rtb rtbVar, oh4 oh4Var, n85 n85Var) {
        this.a = (byte) 1;
        this.b = a61Var;
        this.c = a61Var2;
        this.e = uo7Var;
        this.d = rtbVar;
        this.f = oh4Var;
        this.g = n85Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        jk3 jk3Var;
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
                lp7 lp7Var = (lp7) obj4;
                rtb rtbVar = (rtb) obj3;
                ku6 ku6Var = (ku6) obj2;
                String str = (String) obj;
                ((a61) obj7).setLoading(false);
                ((a61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    lp7Var.dismiss();
                    return;
                }
                b41.d0(str, lp7Var.E, rtbVar);
                ku6Var.run();
                return;
            case 1:
                a61 a61Var = (a61) obj6;
                uo7 uo7Var = (uo7) obj5;
                rtb rtbVar2 = (rtb) obj3;
                oh4 oh4Var = (oh4) obj4;
                n85 n85Var = (n85) obj2;
                String str2 = (String) obj;
                ((a61) obj7).setLoading(false);
                a61Var.setLoading(false);
                if (str2 == null) {
                    uo7Var.dismiss();
                    return;
                }
                b41.d0(str2, uo7Var.E, rtbVar2);
                oh4Var.run();
                if (!n85Var.n && !n85Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                a61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                j11 j11Var = (j11) obj6;
                nk5 nk5Var = (nk5) obj5;
                yh1 yh1Var = (yh1) obj4;
                Long l = (Long) obj3;
                ld2 ld2Var = (ld2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus == null) {
                    if (j11Var != null) {
                        j11Var.b();
                    }
                    if (nk5Var != null) {
                        nk5Var.run();
                        return;
                    }
                    return;
                }
                yh1Var.b(l.longValue(), tL_premium_boostsStatus, new f85(launchActivity, j11Var, l, tL_premium_boostsStatus, ld2Var, nk5Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                j11 j11Var2 = (j11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                ld2 ld2Var2 = (ld2) obj3;
                nk5 nk5Var2 = (nk5) obj2;
                xh1 xh1Var = (xh1) obj;
                String str4 = LaunchActivity.C1;
                if (j11Var2 != null) {
                    j11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof en6) {
                    Q = ((en6) Q).c0();
                }
                e eVar = Q;
                if (eVar != null) {
                    rtb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    i86 i86Var = new i86(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    i86Var.m1(xh1Var);
                    if (!(eVar instanceof bw1) ? !(!(eVar instanceof rl3) || (jk3Var = ((rl3) eVar).H3) == null || jk3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((bw1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    i86Var.l1(tL_premium_boostsStatus2, z2);
                    i86Var.n1(l2.longValue());
                    i86Var.X1 = ld2Var2;
                    eVar.showDialog(i86Var);
                    if (nk5Var2 != null) {
                        try {
                            nk5Var2.run();
                            return;
                        } catch (Exception e) {
                            ue4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final fr7 fr7Var = (fr7) obj7;
                ma6 ma6Var = (ma6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                ix2 ix2Var = (ix2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                wq7 wq7Var = fr7Var.a;
                if (wq7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = fr7Var.a().Y1(user.id);
                    } else {
                        userFull = null;
                    }
                    by5 L = by5.L(wq7Var, ma6Var);
                    vz9 vz9Var = new vz9(wq7Var.getParentActivity(), fr7Var.b);
                    L.p = new en1(vz9Var, (byte) 1);
                    br7 br7Var = new br7(fr7Var, user, str5, (byte) 0);
                    by5 M = L.M();
                    M.b(2131231246, of6.M0(2131753741, null), new wo1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232052, of6.M0(2131751674, null), new th7(fr7Var, L, str5, (byte) 13), false);
                    M.b(2131231787, of6.M0(2131754368, null), new nf7(br7Var, (byte) 12), false);
                    if (tL_contact == null && (user == null || !ix2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232107, of6.M0(2131754370, null), new z10(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        L.b(2131231843, of6.M0(2131748853, null), new th7(fr7Var, str5, ix2Var, (byte) 14), false);
                        L.b(2131232093, of6.M0(2131743160, null), new ar7(fr7Var, str5, (byte) 2), false);
                        L.b(2131232111, of6.M0(2131751717, null), new ar7(fr7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, of6.M0(2131747547, null));
                        spannableString = null;
                    } else {
                        spannableString = null;
                        L.b(2131232121, of6.M0(2131745316, null), new rp7(fr7Var, user, (byte) 4), false);
                        if (!lhc.D(user)) {
                            L.b(2131232091, of6.M0(2131743159, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    fr7 fr7Var2 = fr7Var;
                                    switch (b3) {
                                        case 0:
                                            wq7 wq7Var2 = fr7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            arc.m(user, false, z3, wq7Var2.getParentActivity(), userFull2, wq7Var2.getAccountInstance());
                                            return;
                                        default:
                                            wq7 wq7Var3 = fr7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            arc.m(user, true, z4, wq7Var3.getParentActivity(), userFull3, wq7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232427, of6.M0(2131743249, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    fr7 fr7Var2 = fr7Var;
                                    switch (b3) {
                                        case 0:
                                            wq7 wq7Var2 = fr7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            arc.m(user, false, z3, wq7Var2.getParentActivity(), userFull2, wq7Var2.getAccountInstance());
                                            return;
                                        default:
                                            wq7 wq7Var3 = fr7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            arc.m(user, true, z4, wq7Var3.getParentActivity(), userFull3, wq7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232093, of6.M0(2131743160, null), new ar7(fr7Var, str5, (byte) 0), false);
                        L.b(2131232111, of6.M0(2131751717, null), new ar7(fr7Var, str5, b), false);
                        L.k();
                        L.n(user, of6.M0(2131743184, null), new th7(fr7Var, vz9Var, user, (byte) 12));
                    }
                    if (characterStyle instanceof hec) {
                        String url = ((hec) characterStyle).getURL();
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
                    fr7Var.h(vz9Var, L, ma6Var, characterStyle, spannableString);
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                ky0 ky0Var = (ky0) obj3;
                af afVar = (af) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((ky0[]) obj7)[0] = null;
                rv7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    afVar.run();
                    return;
                }
                rv7.a = ky0Var;
                ky0Var.show();
                return;
        }
    }

    public f85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
