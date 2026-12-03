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
public final class h85 implements qic {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public h85(b61 b61Var, b61 b61Var2, vo7 vo7Var, stb stbVar, ph4 ph4Var, p85 p85Var) {
        this.a = (byte) 1;
        this.b = b61Var;
        this.c = b61Var2;
        this.e = vo7Var;
        this.d = stbVar;
        this.f = ph4Var;
        this.g = p85Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        kk3 kk3Var;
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
                mp7 mp7Var = (mp7) obj4;
                stb stbVar = (stb) obj3;
                mu6 mu6Var = (mu6) obj2;
                String str = (String) obj;
                ((b61) obj7).setLoading(false);
                ((b61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    mp7Var.dismiss();
                    return;
                }
                c41.d0(str, mp7Var.E, stbVar);
                mu6Var.run();
                return;
            case 1:
                b61 b61Var = (b61) obj6;
                vo7 vo7Var = (vo7) obj5;
                stb stbVar2 = (stb) obj3;
                ph4 ph4Var = (ph4) obj4;
                p85 p85Var = (p85) obj2;
                String str2 = (String) obj;
                ((b61) obj7).setLoading(false);
                b61Var.setLoading(false);
                if (str2 == null) {
                    vo7Var.dismiss();
                    return;
                }
                c41.d0(str2, vo7Var.E, stbVar2);
                ph4Var.run();
                if (!p85Var.n && !p85Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                b61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                k11 k11Var = (k11) obj6;
                pk5 pk5Var = (pk5) obj5;
                zh1 zh1Var = (zh1) obj4;
                Long l = (Long) obj3;
                md2 md2Var = (md2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus == null) {
                    if (k11Var != null) {
                        k11Var.b();
                    }
                    if (pk5Var != null) {
                        pk5Var.run();
                        return;
                    }
                    return;
                }
                zh1Var.b(l.longValue(), tL_premium_boostsStatus, new h85(launchActivity, k11Var, l, tL_premium_boostsStatus, md2Var, pk5Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                k11 k11Var2 = (k11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                md2 md2Var2 = (md2) obj3;
                pk5 pk5Var2 = (pk5) obj2;
                yh1 yh1Var = (yh1) obj;
                String str4 = LaunchActivity.C1;
                if (k11Var2 != null) {
                    k11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof gn6) {
                    Q = ((gn6) Q).c0();
                }
                e eVar = Q;
                if (eVar != null) {
                    stb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    k86 k86Var = new k86(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    k86Var.m1(yh1Var);
                    if (!(eVar instanceof cw1) ? !(!(eVar instanceof sl3) || (kk3Var = ((sl3) eVar).H3) == null || kk3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((cw1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    k86Var.l1(tL_premium_boostsStatus2, z2);
                    k86Var.n1(l2.longValue());
                    k86Var.X1 = md2Var2;
                    eVar.showDialog(k86Var);
                    if (pk5Var2 != null) {
                        try {
                            pk5Var2.run();
                            return;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final gr7 gr7Var = (gr7) obj7;
                oa6 oa6Var = (oa6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                jx2 jx2Var = (jx2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                xq7 xq7Var = gr7Var.a;
                if (xq7Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = gr7Var.a().Y1(user.id);
                    } else {
                        userFull = null;
                    }
                    dy5 L = dy5.L(xq7Var, oa6Var);
                    wz9 wz9Var = new wz9(xq7Var.getParentActivity(), gr7Var.b);
                    L.p = new fn1(wz9Var, (byte) 1);
                    cr7 cr7Var = new cr7(gr7Var, user, str5, (byte) 0);
                    dy5 M = L.M();
                    M.b(2131231246, qf6.M0(2131753741, null), new jo1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232052, qf6.M0(2131751674, null), new vh7(gr7Var, L, str5, (byte) 13), false);
                    M.b(2131231787, qf6.M0(2131754368, null), new pf7(cr7Var, (byte) 12), false);
                    if (tL_contact == null && (user == null || !jx2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232107, qf6.M0(2131754370, null), new a20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        L.b(2131231843, qf6.M0(2131748853, null), new vh7(gr7Var, str5, jx2Var, (byte) 14), false);
                        L.b(2131232093, qf6.M0(2131743157, null), new br7(gr7Var, str5, (byte) 2), false);
                        L.b(2131232111, qf6.M0(2131751717, null), new br7(gr7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, qf6.M0(2131747547, null));
                        spannableString = null;
                    } else {
                        spannableString = null;
                        L.b(2131232121, qf6.M0(2131745313, null), new sp7(gr7Var, user, (byte) 4), false);
                        if (!mhc.D(user)) {
                            L.b(2131232091, qf6.M0(2131743156, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    gr7 gr7Var2 = gr7Var;
                                    switch (b3) {
                                        case 0:
                                            xq7 xq7Var2 = gr7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            brc.m(user, false, z3, xq7Var2.getParentActivity(), userFull2, xq7Var2.getAccountInstance());
                                            return;
                                        default:
                                            xq7 xq7Var3 = gr7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            brc.m(user, true, z4, xq7Var3.getParentActivity(), userFull3, xq7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232427, qf6.M0(2131743246, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    gr7 gr7Var2 = gr7Var;
                                    switch (b3) {
                                        case 0:
                                            xq7 xq7Var2 = gr7Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            brc.m(user, false, z3, xq7Var2.getParentActivity(), userFull2, xq7Var2.getAccountInstance());
                                            return;
                                        default:
                                            xq7 xq7Var3 = gr7Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            brc.m(user, true, z4, xq7Var3.getParentActivity(), userFull3, xq7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232093, qf6.M0(2131743157, null), new br7(gr7Var, str5, (byte) 0), false);
                        L.b(2131232111, qf6.M0(2131751717, null), new br7(gr7Var, str5, b), false);
                        L.k();
                        L.n(user, qf6.M0(2131743181, null), new vh7(gr7Var, wz9Var, user, (byte) 12));
                    }
                    if (characterStyle instanceof iec) {
                        String url = ((iec) characterStyle).getURL();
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
                    gr7Var.h(wz9Var, L, oa6Var, characterStyle, spannableString);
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
                sv7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    bfVar.run();
                    return;
                }
                sv7.a = ly0Var;
                ly0Var.show();
                return;
        }
    }

    public h85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
