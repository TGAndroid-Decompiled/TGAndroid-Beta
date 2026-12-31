package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PrivacySettingsActivity;
public final class e implements rjf {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;

    public e(int i, org.telegram.ui.ActionBar.e eVar, t11 t11Var, bf bfVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = t11Var;
        this.e = bfVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        tcd tcdVar = null;
        int i = this.d;
        boolean z2 = false;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj5;
                kpa kpaVar = (kpa) obj4;
                t7e t7eVar = (t7e) obj3;
                zld zldVar = (zld) obj;
                jxb jxbVar = (jxb) obj2;
                FrameLayout frameLayout = a1Var.C2;
                a1Var.V2 = -1;
                a1Var.W2 = false;
                if (jxbVar != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(jxbVar.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(jxbVar.text)) {
                        qp8.v(frameLayout, a1Var.K0, jxbVar, false);
                        kpaVar.i(null);
                        a1Var.F2 = true;
                        a1Var.G2 = false;
                        a1Var.p1(true);
                        return;
                    }
                    new j41(frameLayout, a1Var.K0).I(2131624228, rf6.M0(2131754986, null), pm.X2(rf6.M0(2131754987, null))).j();
                    a1Var.G2 = true;
                    a1Var.p1(true);
                    return;
                } else if (zldVar == null) {
                    kpaVar.i(null);
                    a1Var.F2 = true;
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    return;
                } else {
                    kpaVar.i(null);
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    a1Var.X2[i] = t7eVar;
                    if (i == 0) {
                        a1Var.T1 = false;
                        a1Var.U1 = z77.i0(zldVar.result_text, false);
                    } else if (i == 1) {
                        a1Var.W1 = false;
                        a1Var.X1 = z77.i0(zldVar.result_text, false);
                    } else if (i == 2) {
                        a1Var.Z1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = zldVar.diff_text;
                        if (tL_textWithEntities != null) {
                            a1Var.a2 = z77.i0(tL_textWithEntities, false);
                            a1Var.c2 = z77.i0(zldVar.result_text, false);
                        } else {
                            CharSequence i0 = z77.i0(zldVar.result_text, false);
                            a1Var.c2 = i0;
                            a1Var.a2 = i0;
                        }
                    }
                    a1Var.P2.O(true);
                    return;
                }
            case 1:
                a1 a1Var2 = (a1) obj5;
                kpa kpaVar2 = (kpa) obj4;
                u7e u7eVar = (u7e) obj3;
                amd amdVar = (amd) obj;
                jxb jxbVar2 = (jxb) obj2;
                FrameLayout frameLayout2 = a1Var2.C2;
                a1Var2.V2 = -1;
                a1Var2.W2 = false;
                if (jxbVar2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(jxbVar2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(jxbVar2.text)) {
                        qp8.v(frameLayout2, a1Var2.K0, jxbVar2, false);
                        kpaVar2.i(null);
                        a1Var2.F2 = true;
                        a1Var2.G2 = false;
                        a1Var2.p1(true);
                        return;
                    }
                    new j41(frameLayout2, a1Var2.K0).I(2131624228, rf6.M0(2131754986, null), pm.X2(rf6.M0(2131754987, null))).j();
                    a1Var2.G2 = true;
                    a1Var2.p1(true);
                    return;
                } else if (amdVar == null) {
                    kpaVar2.i(null);
                    a1Var2.F2 = true;
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    return;
                } else {
                    kpaVar2.i(null);
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    a1Var2.Y2[i] = u7eVar;
                    if (i == 0) {
                        a1Var2.T1 = false;
                        a1Var2.V1 = amdVar.result;
                    } else if (i == 1) {
                        a1Var2.W1 = false;
                        a1Var2.Y1 = amdVar.result;
                    } else if (i == 2) {
                        a1Var2.Z1 = false;
                        a1Var2.b2 = amdVar.result;
                    }
                    a1Var2.P2.O(true);
                    return;
                }
            case 2:
                ov ovVar = (ov) obj5;
                z2e z2eVar = (z2e) obj4;
                iqb iqbVar = (iqb) obj3;
                sld sldVar = (sld) obj;
                jxb jxbVar3 = (jxb) obj2;
                int i2 = this.d;
                if (jxbVar3 != null) {
                    pm.h3(new jt6(ovVar, i2, jxbVar3, z2eVar, (byte) 3));
                    return;
                }
                if (sldVar instanceof tld) {
                    g8d g8dVar = ((tld) sldVar).updates;
                    int i3 = 0;
                    while (true) {
                        if (i3 < g8dVar.updates.size()) {
                            a2d a2dVar = g8dVar.updates.get(i3);
                            if ((a2dVar instanceof e5d) && (((e5d) a2dVar).message.action instanceof rac)) {
                                z = true;
                            } else {
                                i3++;
                            }
                        } else {
                            z = false;
                        }
                    }
                    gg7.w1(i2).d4(g8dVar, false);
                    z2 = z;
                } else if (sldVar instanceof uld) {
                    pm.h3(new rg7(i2, (uld) sldVar, iqbVar, (byte) 4));
                    z2 = true;
                }
                if (!z2) {
                    gg7.w1(i2).C0(iqbVar.id, true);
                }
                pm.h3(new b1(ovVar, (byte) 22));
                pm.i3(new ze(i2, iqbVar, (byte) 3), 1000L);
                wi7 c0 = wi7.c0(i2);
                long j = iqbVar.id;
                c0.Y1(-j, j, new ArrayList(), null);
                return;
            case 3:
                jt0 jt0Var = (jt0) obj4;
                ss7[] ss7VarArr = (ss7[]) obj3;
                jxb jxbVar4 = (jxb) obj2;
                ((int[]) obj5)[0] = -1;
                mfc mfcVar = ((tpd) obj).media;
                if (!(mfcVar instanceof vfc)) {
                    tcd tcdVar2 = mfcVar.webpage;
                    if (!(tcdVar2 instanceof fdd)) {
                        if (mfcVar instanceof ogc) {
                            if (tcdVar2 instanceof jdd) {
                                long j2 = tcdVar2.id;
                                int i4 = this.d;
                                nt0 nt0Var = new nt0(j2, ss7VarArr, i4, jt0Var);
                                ss7VarArr[0] = nt0Var;
                                ws7.f(i4).a(nt0Var, 62);
                                return;
                            }
                            if (tcdVar2 instanceof edd) {
                                tcdVar = tcdVar2;
                            }
                            jt0Var.a(tcdVar);
                            return;
                        }
                        jt0Var.a(null);
                        return;
                    }
                }
                jt0Var.a(null);
                return;
            case 4:
                j81 j81Var = (j81) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (j81Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && j81Var.b(obj6)) {
                        j81Var.a(pair, obj2);
                        gi giVar = new gi((Object) j81Var, (Object) pair, obj2, false, (byte) 2);
                        j81Var = j81Var;
                        pair = pair;
                        pm.h3(giVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    j81Var.f(i5, obj6, longValue, new i81(j81Var, pair, obj2, i5, obj6));
                    return;
                }
                j81Var.a(pair, obj2);
                pm.h3(new gi((Object) j81Var, (Object) pair, obj2, true, (byte) 2));
                return;
            case 5:
                bf[] bfVarArr = (bf[]) obj5;
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj4;
                iqb iqbVar2 = (iqb) obj3;
                ArrayList arrayList = (ArrayList) obj;
                jxb jxbVar5 = (jxb) obj2;
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    bfVar.dismiss();
                    bfVarArr[0] = null;
                }
                if (jxbVar5 != null) {
                    j41.b0(eVar).f0(jxbVar5, false);
                    return;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        os2.v(null, 2131751828, j41.b0(eVar), 2131624084, 36);
                        return;
                    } else if (!arrayList.isEmpty()) {
                        eVar.showDialog(new fp2(eVar, 0L, arrayList, new p71(eVar, iqbVar2, i, (byte) 1)));
                        return;
                    } else {
                        j41.b0(eVar).Q(2131624084, 36, "").j();
                        return;
                    }
                } else {
                    return;
                }
            case 6:
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj5;
                t11 t11Var = (t11) obj4;
                bf bfVar2 = (bf) obj3;
                g8d g8dVar2 = (g8d) obj;
                jxb jxbVar6 = (jxb) obj2;
                if (g8dVar2 != null && jxbVar6 == null) {
                    gg7.w1(i).d4(g8dVar2, false);
                }
                pm.h3(new wo1(eVar2, jxbVar6, t11Var, bfVar2));
                return;
            case 7:
                kgf kgfVar = (kgf) obj2;
                ((rq7) obj5).h1(i, (nq7) obj4, (Context) obj3, (ArrayList) obj);
                return;
            case 8:
                Context context = (Context) obj4;
                sy0 sy0Var = (sy0) obj3;
                tmc tmcVar = (tmc) obj;
                String str = (String) obj2;
                ((k61) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = rf6.M0(2131747164, null);
                        bf bfVar3 = alertDialog$Builder.a;
                        bfVar3.V = M0;
                        bfVar3.X = rf6.M0(2131747165, null);
                        alertDialog$Builder.j(rf6.M0(2131747363, null), null);
                        bfVar3.setOnDismissListener(new n1(sy0Var, (byte) 28));
                        alertDialog$Builder.o();
                        return;
                    }
                    org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                    if (T != null) {
                        if (str != null) {
                            new j41(sy0Var.H, sy0Var.K0).g0(str, false);
                            return;
                        } else if (tmcVar != null) {
                            gg7.w1(i).A4(0L, "SETUP_PASSKEY");
                            if (T instanceof PasskeysActivity) {
                                sy0Var.dismiss();
                                ((PasskeysActivity) T).e0(tmcVar);
                                return;
                            } else if (T instanceof PrivacySettingsActivity) {
                                sy0Var.dismiss();
                                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) T;
                                ArrayList arrayList2 = privacySettingsActivity.e;
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(tmcVar);
                                privacySettingsActivity.N0(true);
                                T.presentFragment(new PasskeysActivity(arrayList2));
                                return;
                            } else {
                                ConnectionsManager.getInstance(i).sendRequestTyped(new ewd((byte) 8), new mc((byte) 0), new p(sy0Var, tmcVar, str, (byte) 26));
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 9:
                boolean[] zArr = (boolean[]) obj5;
                Context context2 = (Context) obj4;
                wue wueVar = (wue) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    ry4.c(i6).j(l2.longValue(), new b56((byte) 1, i6, zArr, context2, wueVar, str2));
                    return;
                }
                zArr[0] = false;
                return;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                rjf rjfVar = (rjf) obj3;
                String str3 = (String) obj;
                Boolean bool = (Boolean) obj2;
                if (!zArr2[0]) {
                    if (str3 != null) {
                        arrayList3.set(i, str3);
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            if (arrayList3.get(i7) == null) {
                                return;
                            }
                        }
                        zArr2[0] = true;
                        rjfVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        return;
                    }
                    zArr2[0] = true;
                    rjfVar.a(null, bool);
                    return;
                }
                return;
            default:
                wue wueVar2 = (wue) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(wzf.w0(i, j3, wueVar2));
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public e(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = i;
        this.c = obj2;
        this.e = obj3;
    }

    public e(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = i;
        this.e = obj3;
    }

    public e(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.d = i;
    }
}
