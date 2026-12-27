package defpackage;

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lg5 implements qhe {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public lg5(z71 z71Var, z71 z71Var2, uy7 uy7Var, krd krdVar, jn4 jn4Var, tg5 tg5Var) {
        this.a = (byte) 1;
        this.b = z71Var;
        this.c = z71Var2;
        this.e = uy7Var;
        this.d = krdVar;
        this.f = jn4Var;
        this.g = tg5Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        ro3 ro3Var;
        boolean z2;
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
        switch (b2) {
            case 0:
                lz7 lz7Var = (lz7) obj4;
                krd krdVar = (krd) obj3;
                q37 q37Var = (q37) obj2;
                String str = (String) obj;
                ((z71) obj7).setLoading(false);
                ((z71) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    lz7Var.dismiss();
                    return;
                }
                x51.d0(str, lz7Var.H, krdVar);
                q37Var.run();
                return;
            case 1:
                z71 z71Var = (z71) obj6;
                uy7 uy7Var = (uy7) obj5;
                krd krdVar2 = (krd) obj3;
                jn4 jn4Var = (jn4) obj4;
                tg5 tg5Var = (tg5) obj2;
                String str2 = (String) obj;
                ((z71) obj7).setLoading(false);
                z71Var.setLoading(false);
                if (str2 == null) {
                    uy7Var.dismiss();
                    return;
                }
                x51.d0(str2, uy7Var.H, krdVar2);
                jn4Var.run();
                if (!tg5Var.n && !tg5Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                z71Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                f31 f31Var = (f31) obj6;
                hc6 hc6Var = (hc6) obj5;
                vj1 vj1Var = (vj1) obj4;
                Long l = (Long) obj3;
                wf2 wf2Var = (wf2) obj2;
                opc opcVar = (opc) obj;
                String str3 = LaunchActivity.I1;
                if (opcVar == null) {
                    if (f31Var != null) {
                        f31Var.b();
                    }
                    if (hc6Var != null) {
                        hc6Var.run();
                        return;
                    }
                    return;
                }
                vj1Var.b(l.longValue(), opcVar, new lg5(launchActivity, f31Var, l, opcVar, wf2Var, hc6Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                f31 f31Var2 = (f31) obj6;
                Long l2 = (Long) obj5;
                opc opcVar2 = (opc) obj4;
                wf2 wf2Var2 = (wf2) obj3;
                hc6 hc6Var2 = (hc6) obj2;
                uj1 uj1Var = (uj1) obj;
                String str4 = LaunchActivity.I1;
                if (f31Var2 != null) {
                    f31Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof lw6) {
                    R = ((lw6) R).k0();
                }
                e eVar = R;
                if (eVar != null) {
                    krd resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    kh6 kh6Var = new kh6(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    kh6Var.n1(uj1Var);
                    if (!(eVar instanceof rx1) ? !(!(eVar instanceof zp3) || (ro3Var = ((zp3) eVar).K3) == null || ro3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((rx1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    kh6Var.m1(opcVar2, z2);
                    kh6Var.o1(l2.longValue());
                    kh6Var.a2 = wf2Var2;
                    eVar.showDialog(kh6Var);
                    if (hc6Var2 != null) {
                        try {
                            hc6Var2.run();
                            return;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final m18 m18Var = (m18) obj7;
                pj6 pj6Var = (pj6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                b03 b03Var = (b03) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                y08 y08Var = m18Var.a;
                if (y08Var.getParentActivity() != null) {
                    if (user != null) {
                        userFull = m18Var.a().c2(user.id);
                    } else {
                        userFull = null;
                    }
                    y66 L = y66.L(y08Var, pj6Var);
                    ica icaVar = new ica(y08Var.getParentActivity(), m18Var.b);
                    L.p = new zo1(icaVar, (byte) 1);
                    mn7 mn7Var = new mn7(m18Var, user, str5, (byte) 1);
                    y66 M = L.M();
                    M.b(2131231249, qo6.M0(2131753710, null), new sq1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232059, qo6.M0(2131751640, null), new rn7(m18Var, L, str5, (byte) 20), false);
                    M.b(2131231793, qo6.M0(2131754368, null), new c57(mn7Var, (byte) 26), false);
                    if (tL_contact == null && (user == null || !b03Var.j0.containsKey(Long.valueOf(user.id)))) {
                        L.b(2131232114, qo6.M0(2131754370, null), new s30(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(2131231849, qo6.M0(2131748749, null), new rn7(m18Var, str5, b03Var, (byte) 21), false);
                        L.b(2131232100, qo6.M0(2131742968, null), new i18(m18Var, str5, (byte) 2), false);
                        L.b(2131232118, qo6.M0(2131751683, null), new i18(m18Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, qo6.M0(2131747398, null));
                    } else {
                        spannableString = null;
                        L.b(2131232128, qo6.M0(2131745157, null), new vq7(m18Var, user, (byte) 26), false);
                        if (!zfe.D(user)) {
                            L.b(2131232098, qo6.M0(2131742967, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    m18 m18Var2 = m18Var;
                                    switch (b3) {
                                        case 0:
                                            y08 y08Var2 = m18Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            lre.m(user, false, z3, y08Var2.getParentActivity(), userFull2, y08Var2.getAccountInstance());
                                            return;
                                        default:
                                            y08 y08Var3 = m18Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            lre.m(user, true, z4, y08Var3.getParentActivity(), userFull3, y08Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(2131232434, qo6.M0(2131743057, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b3 = r4;
                                    m18 m18Var2 = m18Var;
                                    switch (b3) {
                                        case 0:
                                            y08 y08Var2 = m18Var2.a;
                                            TLRPC.UserFull userFull2 = userFull;
                                            if (userFull2 != null && userFull2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            lre.m(user, false, z3, y08Var2.getParentActivity(), userFull2, y08Var2.getAccountInstance());
                                            return;
                                        default:
                                            y08 y08Var3 = m18Var2.a;
                                            TLRPC.UserFull userFull3 = userFull;
                                            if (userFull3 != null && userFull3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            lre.m(user, true, z4, y08Var3.getParentActivity(), userFull3, y08Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        } else {
                            b = 1;
                        }
                        L.b(2131232100, qo6.M0(2131742968, null), new i18(m18Var, str5, (byte) 0), false);
                        L.b(2131232118, qo6.M0(2131751683, null), new i18(m18Var, str5, b), false);
                        L.k();
                        L.n(user, qo6.M0(2131742992, null), new rn7(m18Var, icaVar, user, (byte) 19));
                    }
                    if (characterStyle instanceof rce) {
                        String url = ((rce) characterStyle).getURL();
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
                    m18Var.h(icaVar, L, pj6Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                k5c[] k5cVarArr = (k5c[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                d01 d01Var = (d01) obj3;
                og ogVar = (og) obj2;
                k5c k5cVar = (k5c) obj;
                ((d01[]) obj7)[0] = null;
                o68.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(k5cVar.challenge_answer, (byte) 0);
                    return;
                }
                k5cVarArr[0] = k5cVar;
                if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                    ogVar.run();
                    return;
                }
                o68.a = d01Var;
                d01Var.show();
                return;
        }
    }

    public lg5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
