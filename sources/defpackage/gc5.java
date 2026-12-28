package defpackage;

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gc5 implements d8f {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public gc5(v61 v61Var, v61 v61Var2, or7 or7Var, wie wieVar, rj4 rj4Var, pc5 pc5Var) {
        this.a = (byte) 1;
        this.b = v61Var;
        this.c = v61Var2;
        this.e = or7Var;
        this.d = wieVar;
        this.f = rj4Var;
        this.g = pc5Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        tl3 tl3Var;
        final rzc rzcVar;
        SpannableString spannableString;
        SpannableString spannableString2;
        byte b = this.a;
        Object obj2 = this.g;
        Object obj3 = this.d;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.c;
        Object obj7 = this.b;
        boolean z2 = false;
        switch (b) {
            case 0:
                fs7 fs7Var = (fs7) obj4;
                wie wieVar = (wie) obj3;
                uw6 uw6Var = (uw6) obj2;
                String str = (String) obj;
                ((v61) obj7).setLoading(false);
                ((v61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    fs7Var.dismiss();
                    return;
                }
                u41.d0(str, fs7Var.H, wieVar);
                uw6Var.run();
                return;
            case 1:
                v61 v61Var = (v61) obj6;
                or7 or7Var = (or7) obj5;
                wie wieVar2 = (wie) obj3;
                rj4 rj4Var = (rj4) obj4;
                pc5 pc5Var = (pc5) obj2;
                String str2 = (String) obj;
                ((v61) obj7).setLoading(false);
                v61Var.setLoading(false);
                if (str2 == null) {
                    or7Var.dismiss();
                    return;
                }
                u41.d0(str2, or7Var.H, wieVar2);
                rj4Var.run();
                if (!pc5Var.n && !pc5Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                v61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                d21 d21Var = (d21) obj6;
                j66 j66Var = (j66) obj5;
                ki1 ki1Var = (ki1) obj4;
                Long l = (Long) obj3;
                od2 od2Var = (od2) obj2;
                ahd ahdVar = (ahd) obj;
                String str3 = LaunchActivity.I1;
                if (ahdVar == null) {
                    if (d21Var != null) {
                        d21Var.b();
                    }
                    if (j66Var != null) {
                        j66Var.run();
                        return;
                    }
                    return;
                }
                ki1Var.b(l.longValue(), ahdVar, new gc5(launchActivity, d21Var, l, ahdVar, od2Var, j66Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                d21 d21Var2 = (d21) obj6;
                Long l2 = (Long) obj5;
                ahd ahdVar2 = (ahd) obj4;
                od2 od2Var2 = (od2) obj3;
                j66 j66Var2 = (j66) obj2;
                ji1 ji1Var = (ji1) obj;
                String str4 = LaunchActivity.I1;
                if (d21Var2 != null) {
                    d21Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof dq6) {
                    R = ((dq6) R).k0();
                }
                e eVar = R;
                if (eVar != null) {
                    wie resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    gb6 gb6Var = new gb6(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    gb6Var.n1(ji1Var);
                    if (!(eVar instanceof yv1) ? !(!(eVar instanceof zm3) || (tl3Var = ((zm3) eVar).K3) == null || tl3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((yv1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    gb6Var.m1(ahdVar2, z2);
                    gb6Var.o1(l2.longValue());
                    gb6Var.a2 = od2Var2;
                    eVar.showDialog(gb6Var);
                    if (j66Var2 != null) {
                        try {
                            j66Var2.run();
                            return;
                        } catch (Exception e) {
                            tg4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final gu7 gu7Var = (gu7) obj7;
                kd6 kd6Var = (kd6) obj6;
                String str5 = (String) obj5;
                rxb rxbVar = (rxb) obj4;
                hx2 hx2Var = (hx2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final qzc qzcVar = (qzc) obj;
                st7 st7Var = gu7Var.a;
                if (st7Var.getParentActivity() != null) {
                    if (qzcVar != null) {
                        rzcVar = gu7Var.a().c2(qzcVar.id);
                    } else {
                        rzcVar = null;
                    }
                    g16 L = g16.L(st7Var, kd6Var);
                    q2a q2aVar = new q2a(st7Var.getParentActivity(), gu7Var.b);
                    L.p = new on1(q2aVar, (byte) 1);
                    bg7 bg7Var = new bg7(gu7Var, qzcVar, str5, (byte) 1);
                    g16 M = L.M();
                    M.b(2131231249, ki6.M0(2131753710, null), new dp1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232059, ki6.M0(2131751640, null), new jg7(gu7Var, L, str5, (byte) 20), false);
                    M.b(2131231793, ki6.M0(2131754368, null), new av6(bg7Var, (byte) 28), false);
                    if (rxbVar == null && (qzcVar == null || !hx2Var.j0.containsKey(Long.valueOf(qzcVar.id)))) {
                        L.b(2131232114, ki6.M0(2131754370, null), new d30(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (qzcVar == null) {
                        spannableString = null;
                        L.b(2131231849, ki6.M0(2131748749, null), new jg7(gu7Var, str5, hx2Var, (byte) 21), false);
                        L.b(2131232100, ki6.M0(2131742968, null), new bu7(gu7Var, str5, (byte) 4), false);
                        L.b(2131232118, ki6.M0(2131751683, null), new bu7(gu7Var, str5, (byte) 5), false);
                        L.k();
                        L.p(13, -1, ki6.M0(2131747398, null));
                    } else {
                        spannableString = null;
                        L.b(2131232128, ki6.M0(2131745157, null), new yj7(gu7Var, qzcVar, (byte) 25), false);
                        if (!n6f.D(qzcVar)) {
                            L.b(2131232098, ki6.M0(2131742967, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b2 = r4;
                                    gu7 gu7Var2 = gu7Var;
                                    switch (b2) {
                                        case 0:
                                            st7 st7Var2 = gu7Var2.a;
                                            rzc rzcVar2 = rzcVar;
                                            if (rzcVar2 != null && rzcVar2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            yhf.m(qzcVar, false, z3, st7Var2.getParentActivity(), rzcVar2, st7Var2.getAccountInstance());
                                            return;
                                        default:
                                            st7 st7Var3 = gu7Var2.a;
                                            rzc rzcVar3 = rzcVar;
                                            if (rzcVar3 != null && rzcVar3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            yhf.m(qzcVar, true, z4, st7Var3.getParentActivity(), rzcVar3, st7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            L.b(2131232434, ki6.M0(2131743057, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b2 = r4;
                                    gu7 gu7Var2 = gu7Var;
                                    switch (b2) {
                                        case 0:
                                            st7 st7Var2 = gu7Var2.a;
                                            rzc rzcVar2 = rzcVar;
                                            if (rzcVar2 != null && rzcVar2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            yhf.m(qzcVar, false, z3, st7Var2.getParentActivity(), rzcVar2, st7Var2.getAccountInstance());
                                            return;
                                        default:
                                            st7 st7Var3 = gu7Var2.a;
                                            rzc rzcVar3 = rzcVar;
                                            if (rzcVar3 != null && rzcVar3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            yhf.m(qzcVar, true, z4, st7Var3.getParentActivity(), rzcVar3, st7Var3.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232100, ki6.M0(2131742968, null), new bu7(gu7Var, str5, (byte) 2), false);
                        L.b(2131232118, ki6.M0(2131751683, null), new bu7(gu7Var, str5, (byte) 3), false);
                        L.k();
                        L.n(qzcVar, ki6.M0(2131742992, null), new jg7(gu7Var, q2aVar, qzcVar, (byte) 19));
                    }
                    if (characterStyle instanceof j3f) {
                        String url = ((j3f) characterStyle).getURL();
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
                    gu7Var.h(q2aVar, L, kd6Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                a9c[] a9cVarArr = (a9c[]) obj5;
                pzc pzcVar = (pzc) obj4;
                dz0 dz0Var = (dz0) obj3;
                pg pgVar = (pg) obj2;
                a9c a9cVar = (a9c) obj;
                ((dz0[]) obj7)[0] = null;
                hz7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(a9cVar.challenge_answer, (byte) 0);
                    return;
                }
                a9cVarArr[0] = a9cVar;
                if (!pzcVar.request_write_access && !pzcVar.request_phone_number) {
                    pgVar.run();
                    return;
                }
                hz7.a = dz0Var;
                dz0Var.show();
                return;
        }
    }

    public gc5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
