package defpackage;

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class o95 implements yjf {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public final Object g;

    public o95(k61 k61Var, k61 k61Var2, no7 no7Var, wue wueVar, ih4 ih4Var, x95 x95Var) {
        this.a = (byte) 1;
        this.b = k61Var;
        this.c = k61Var2;
        this.e = no7Var;
        this.d = wueVar;
        this.f = ih4Var;
        this.g = x95Var;
    }

    @Override
    public final void a(Object obj) {
        boolean z;
        ek3 ek3Var;
        final t8d t8dVar;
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
                ep7 ep7Var = (ep7) obj4;
                wue wueVar = (wue) obj3;
                eu6 eu6Var = (eu6) obj2;
                String str = (String) obj;
                ((k61) obj7).setLoading(false);
                ((k61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str == null) {
                    ep7Var.dismiss();
                    return;
                }
                j41.e0(str, ep7Var.H, wueVar);
                eu6Var.run();
                return;
            case 1:
                k61 k61Var = (k61) obj6;
                no7 no7Var = (no7) obj5;
                wue wueVar2 = (wue) obj3;
                ih4 ih4Var = (ih4) obj4;
                x95 x95Var = (x95) obj2;
                String str2 = (String) obj;
                ((k61) obj7).setLoading(false);
                k61Var.setLoading(false);
                if (str2 == null) {
                    no7Var.dismiss();
                    return;
                }
                j41.e0(str2, no7Var.H, wueVar2);
                ih4Var.run();
                if (!x95Var.n && !x95Var.o) {
                    z = true;
                } else {
                    z = false;
                }
                k61Var.setEnabled(z);
                return;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                t11 t11Var = (t11) obj6;
                b36 b36Var = (b36) obj5;
                e17 e17Var = (e17) obj4;
                Long l = (Long) obj3;
                hc2 hc2Var = (hc2) obj2;
                osd osdVar = (osd) obj;
                String str3 = LaunchActivity.I1;
                if (osdVar == null) {
                    if (t11Var != null) {
                        t11Var.b();
                    }
                    if (b36Var != null) {
                        b36Var.run();
                        return;
                    }
                    return;
                }
                e17Var.G(l.longValue(), osdVar, new o95(launchActivity, t11Var, l, osdVar, hc2Var, b36Var, (byte) 3));
                return;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                t11 t11Var2 = (t11) obj6;
                Long l2 = (Long) obj5;
                osd osdVar2 = (osd) obj4;
                hc2 hc2Var2 = (hc2) obj3;
                b36 b36Var2 = (b36) obj2;
                vh1 vh1Var = (vh1) obj;
                String str4 = LaunchActivity.I1;
                if (t11Var2 != null) {
                    t11Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof hn6) {
                    R = ((hn6) R).j0();
                }
                e eVar = R;
                if (eVar != null) {
                    wue resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    z76 z76Var = new z76(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    z76Var.n1(vh1Var);
                    if (!(eVar instanceof wu1) ? !(!(eVar instanceof jl3) || (ek3Var = ((jl3) eVar).K3) == null || ek3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((wu1) eVar).a() == l2.longValue()) {
                        z2 = true;
                    }
                    z76Var.m1(osdVar2, z2);
                    z76Var.o1(l2.longValue());
                    z76Var.a2 = hc2Var2;
                    eVar.showDialog(z76Var);
                    if (b36Var2 != null) {
                        try {
                            b36Var2.run();
                            return;
                        } catch (Exception e) {
                            qe4.g(e, true);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                final sca scaVar = (sca) obj7;
                aa6 aa6Var = (aa6) obj6;
                String str5 = (String) obj5;
                jub jubVar = (jub) obj4;
                uv2 uv2Var = (uv2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final s8d s8dVar = (s8d) obj;
                e eVar2 = (e) scaVar.b;
                if (eVar2.getParentActivity() != null) {
                    if (s8dVar != null) {
                        t8dVar = scaVar.j().c2(s8dVar.id);
                    } else {
                        t8dVar = null;
                    }
                    wx5 L = wx5.L(eVar2, aa6Var);
                    ny9 ny9Var = new ny9(eVar2.getContext(), (wue) scaVar.c);
                    L.p = new wm1(ny9Var, (byte) 1);
                    av6 av6Var = new av6(scaVar, s8dVar, str5, (byte) 3);
                    wx5 M = L.M();
                    M.b(2131231249, rf6.M0(2131753710, null), new po1(L, (byte) 0), false);
                    M.k();
                    M.b(2131232059, rf6.M0(2131751640, null), new xc7(scaVar, L, str5, (byte) 23), false);
                    M.b(2131231793, rf6.M0(2131754368, null), new pt6(av6Var, (byte) 27), false);
                    if (jubVar == null && (s8dVar == null || !uv2Var.j0.containsKey(Long.valueOf(s8dVar.id)))) {
                        L.b(2131232114, rf6.M0(2131754370, null), new y20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (s8dVar == null) {
                        spannableString = null;
                        L.b(2131231849, rf6.M0(2131748749, null), new xc7(scaVar, str5, uv2Var, (byte) 24), false);
                        L.b(2131232100, rf6.M0(2131742931, null), new ar7(scaVar, str5, (byte) 5), false);
                        L.b(2131232118, rf6.M0(2131751683, null), new ar7(scaVar, str5, (byte) 6), false);
                        L.k();
                        L.p(13, -1, rf6.M0(2131747365, null));
                    } else {
                        spannableString = null;
                        L.b(2131232128, rf6.M0(2131745124, null), new dr7(scaVar, s8dVar, (byte) 0), false);
                        if (!iif.D(s8dVar)) {
                            L.b(2131232098, rf6.M0(2131742930, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b2 = r4;
                                    sca scaVar2 = scaVar;
                                    switch (b2) {
                                        case 0:
                                            e eVar3 = (e) scaVar2.b;
                                            scaVar2.d();
                                            t8d t8dVar2 = t8dVar;
                                            if (t8dVar2 != null && t8dVar2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            pei.m(s8dVar, false, z3, eVar3.getParentActivity(), t8dVar2, eVar3.getAccountInstance());
                                            return;
                                        default:
                                            e eVar4 = (e) scaVar2.b;
                                            scaVar2.d();
                                            t8d t8dVar3 = t8dVar;
                                            if (t8dVar3 != null && t8dVar3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            pei.m(s8dVar, true, z4, eVar4.getParentActivity(), t8dVar3, eVar4.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                            L.b(2131232434, rf6.M0(2131743021, null), new Runnable() {
                                @Override
                                public final void run() {
                                    boolean z3;
                                    boolean z4;
                                    byte b2 = r4;
                                    sca scaVar2 = scaVar;
                                    switch (b2) {
                                        case 0:
                                            e eVar3 = (e) scaVar2.b;
                                            scaVar2.d();
                                            t8d t8dVar2 = t8dVar;
                                            if (t8dVar2 != null && t8dVar2.video_calls_available) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            pei.m(s8dVar, false, z3, eVar3.getParentActivity(), t8dVar2, eVar3.getAccountInstance());
                                            return;
                                        default:
                                            e eVar4 = (e) scaVar2.b;
                                            scaVar2.d();
                                            t8d t8dVar3 = t8dVar;
                                            if (t8dVar3 != null && t8dVar3.video_calls_available) {
                                                z4 = true;
                                            } else {
                                                z4 = false;
                                            }
                                            pei.m(s8dVar, true, z4, eVar4.getParentActivity(), t8dVar3, eVar4.getAccountInstance());
                                            return;
                                    }
                                }
                            }, false);
                        }
                        L.b(2131232100, rf6.M0(2131742931, null), new ar7(scaVar, str5, (byte) 3), false);
                        L.b(2131232118, rf6.M0(2131751683, null), new ar7(scaVar, str5, (byte) 4), false);
                        L.k();
                        L.n(s8dVar, rf6.M0(2131742955, null), new xc7(scaVar, ny9Var, s8dVar, (byte) 22));
                    }
                    if (characterStyle instanceof gff) {
                        String url = ((gff) characterStyle).getURL();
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
                    scaVar.K(ny9Var, L, aa6Var, characterStyle, spannableString2);
                    return;
                }
                return;
            default:
                v7c[] v7cVarArr = (v7c[]) obj5;
                r8d r8dVar = (r8d) obj4;
                sy0 sy0Var = (sy0) obj3;
                rg rgVar = (rg) obj2;
                v7c v7cVar = (v7c) obj;
                ((sy0[]) obj7)[0] = null;
                gw7.a = null;
                if (((boolean[]) obj6)[0]) {
                    Arrays.fill(v7cVar.challenge_answer, (byte) 0);
                    return;
                }
                v7cVarArr[0] = v7cVar;
                if (!r8dVar.request_write_access && !r8dVar.request_phone_number) {
                    rgVar.run();
                    return;
                }
                gw7.a = sy0Var;
                sy0Var.show();
                return;
        }
    }

    public o95(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
