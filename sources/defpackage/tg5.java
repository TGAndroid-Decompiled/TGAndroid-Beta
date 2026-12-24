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
public final class tg5 implements kyc {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public tg5(f81 f81Var, f81 f81Var2, xy7 xy7Var, h8c h8cVar, qn4 qn4Var, bh5 bh5Var) {
        this.a = (byte) 1;
        this.b = f81Var;
        this.c = f81Var2;
        this.e = xy7Var;
        this.d = h8cVar;
        this.f = qn4Var;
        this.g = bh5Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        yo3 yo3Var;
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
                oz7 oz7Var = (oz7) obj4;
                h8c h8cVar = (h8c) obj3;
                x37 x37Var = (x37) obj2;
                String str = (String) obj;
                ((f81) obj7).setLoading(false);
                ((f81) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    oz7Var.dismiss();
                    return;
                }
                d61.d0(str, oz7Var.H, h8cVar);
                x37Var.run();
                return;
            case 1:
                f81 f81Var = (f81) obj6;
                xy7 xy7Var = (xy7) obj5;
                h8c h8cVar2 = (h8c) obj3;
                qn4 qn4Var = (qn4) obj4;
                bh5 bh5Var = (bh5) obj2;
                String str2 = (String) obj;
                ((f81) obj7).setLoading(false);
                f81Var.setLoading(false);
                if (str2 == null) {
                    xy7Var.dismiss();
                    return;
                }
                d61.d0(str2, xy7Var.H, h8cVar2);
                qn4Var.run();
                if (!bh5Var.n && !bh5Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                f81Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                l31 l31Var = (l31) obj6;
                pc6 pc6Var = (pc6) obj5;
                bk1 bk1Var = (bk1) obj4;
                Long l = (Long) obj3;
                eg2 eg2Var = (eg2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.J1;
                if (tL_premium_boostsStatus == null) {
                    if (l31Var != null) {
                        l31Var.b();
                    }
                    if (pc6Var != null) {
                        pc6Var.run();
                        return;
                    }
                    return;
                }
                bk1Var.b(l.longValue(), tL_premium_boostsStatus, new tg5(launchActivity, l31Var, l, tL_premium_boostsStatus, eg2Var, pc6Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                l31 l31Var2 = (l31) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                eg2 eg2Var2 = (eg2) obj3;
                pc6 pc6Var2 = (pc6) obj2;
                ak1 ak1Var = (ak1) obj;
                String str4 = LaunchActivity.J1;
                if (l31Var2 != null) {
                    l31Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof sw6) {
                    R = ((sw6) R).j0();
                }
                e eVar = R;
                if (eVar != null) {
                    h8c resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    rh6 rh6Var = new rh6(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    rh6Var.n1(ak1Var);
                    if (!(eVar instanceof yx1) ? !(!(eVar instanceof gq3) || (yo3Var = ((gq3) eVar).K3) == null || yo3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((yx1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    rh6Var.m1(tL_premium_boostsStatus2, z2);
                    rh6Var.o1(l2.longValue());
                    rh6Var.a2 = eg2Var2;
                    eVar.showDialog(rh6Var);
                    if (pc6Var2 != null) {
                        try {
                            pc6Var2.run();
                            return;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final r18 r18Var = (r18) obj7;
                vj6 vj6Var = (vj6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                j03 j03Var = (j03) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                c18 c18Var = r18Var.a;
                if (c18Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = r18Var.a().b2(user.id);
                    } else {
                        userFull = null;
                    }
                    g76 L = g76.L(c18Var, vj6Var);
                    qca qcaVar = new qca(c18Var.getParentActivity(), r18Var.b);
                    L.p = new fp1(qcaVar, (byte) 1);
                    n18 n18Var = new n18(r18Var, user, str5, (byte) 0);
                    g76 M = L.M();
                    M.b(2131231249, xo6.M0(2131753710, null), new yq1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232059, xo6.M0(2131751640, null), new vn7(r18Var, L, str5, (byte) 20), false);
                    M.b(2131231793, xo6.M0(2131754368, null), new j57(n18Var, (byte) 26), false);
                    if (tL_contact == null && (user == null || !j03Var.j0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232114, xo6.M0(2131754370, null), new u30(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231849, xo6.M0(2131748746, null), new vn7(r18Var, str5, j03Var, (byte) 21), false);
                        L.b(2131232100, xo6.M0(2131742965, null), new m18(r18Var, str5, (byte) 2), false);
                        L.b(2131232118, xo6.M0(2131751683, null), new m18(r18Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, xo6.M0(2131747395, null));
                    } else {
                        spannableString = null;
                        L.b(2131232128, xo6.M0(2131745154, null), new ar7(r18Var, user, (byte) 26), false);
                        if (!uwc.D(user)) {
                            L.b(2131232098, xo6.M0(2131742964, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    r18 r18Var2 = r18Var;
                                    switch (b3) {
                                        case 0:
                                            c18 c18Var2 = r18Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            d8d.m(user, false, z3, c18Var2.getParentActivity(), userFull2, c18Var2.getAccountInstance());
                                            return;
                                        default:
                                            c18 c18Var3 = r18Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            d8d.m(user, true, z4, c18Var3.getParentActivity(), userFull3, c18Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232434, xo6.M0(2131743054, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    r18 r18Var2 = r18Var;
                                    switch (b3) {
                                        case 0:
                                            c18 c18Var2 = r18Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            d8d.m(user, false, z3, c18Var2.getParentActivity(), userFull2, c18Var2.getAccountInstance());
                                            return;
                                        default:
                                            c18 c18Var3 = r18Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            d8d.m(user, true, z4, c18Var3.getParentActivity(), userFull3, c18Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232100, xo6.M0(2131742965, null), new m18(r18Var, str5, (byte) 0), false);
                        L.b(2131232118, xo6.M0(2131751683, null), new m18(r18Var, str5, b), false);
                        L.k();
                        L.n(user, xo6.M0(2131742989, null), new vn7(r18Var, qcaVar, user, (byte) 19));
                    }
                    if (characterStyle instanceof ntc) {
                        String url = ((ntc) characterStyle).getURL();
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
                    r18Var.h(qcaVar, L, vj6Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                i01 i01Var = (i01) obj3;
                pg pgVar = (pg) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((i01[]) obj7)[0] = null;
                t68.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    return;
                }
                inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    pgVar.run();
                    return;
                }
                t68.a = i01Var;
                i01Var.show();
                return;
        }
    }

    public tg5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
