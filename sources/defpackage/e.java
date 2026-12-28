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
public final class e implements w7f {
    public final byte a;
    public final Object b;
    public final Object c;
    public final int d;
    public final Object e;

    public e(int i, org.telegram.ui.ActionBar.e eVar, d21 d21Var, ze zeVar) {
        this.a = (byte) 6;
        this.d = i;
        this.b = eVar;
        this.c = d21Var;
        this.e = zeVar;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        j2d j2dVar = null;
        int i = this.d;
        boolean z2 = false;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.b;
        switch (b) {
            case 0:
                a1 a1Var = (a1) obj5;
                hua huaVar = (hua) obj4;
                xvd xvdVar = (xvd) obj3;
                yad yadVar = (yad) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout = a1Var.C2;
                a1Var.V2 = -1;
                a1Var.W2 = false;
                if (tL_error != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error.text)) {
                        vs8.v(frameLayout, a1Var.K0, tL_error, false);
                        huaVar.i(null);
                        a1Var.F2 = true;
                        a1Var.G2 = false;
                        a1Var.p1(true);
                        return;
                    }
                    new u41(frameLayout, a1Var.K0).I(2131624228, ki6.M0(2131754986, null), nm.X2(ki6.M0(2131754987, null))).j();
                    a1Var.G2 = true;
                    a1Var.p1(true);
                    return;
                } else if (yadVar == null) {
                    huaVar.i(null);
                    a1Var.F2 = true;
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    return;
                } else {
                    huaVar.i(null);
                    a1Var.G2 = false;
                    a1Var.p1(true);
                    a1Var.X2[i] = xvdVar;
                    if (i == 0) {
                        a1Var.T1 = false;
                        a1Var.U1 = xa7.i0(yadVar.result_text, false);
                    } else if (i == 1) {
                        a1Var.W1 = false;
                        a1Var.X1 = xa7.i0(yadVar.result_text, false);
                    } else if (i == 2) {
                        a1Var.Z1 = false;
                        TLRPC.TL_textWithEntities tL_textWithEntities = yadVar.diff_text;
                        if (tL_textWithEntities != null) {
                            a1Var.a2 = xa7.i0(tL_textWithEntities, false);
                            a1Var.c2 = xa7.i0(yadVar.result_text, false);
                        } else {
                            CharSequence i0 = xa7.i0(yadVar.result_text, false);
                            a1Var.c2 = i0;
                            a1Var.a2 = i0;
                        }
                    }
                    a1Var.P2.O(true);
                    return;
                }
            case 1:
                a1 a1Var2 = (a1) obj5;
                hua huaVar2 = (hua) obj4;
                yvd yvdVar = (yvd) obj3;
                zad zadVar = (zad) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                FrameLayout frameLayout2 = a1Var2.C2;
                a1Var2.V2 = -1;
                a1Var2.W2 = false;
                if (tL_error2 != null) {
                    if (!"SUMMARY_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text) && !"AICOMPOSE_FLOOD_PREMIUM".equalsIgnoreCase(tL_error2.text)) {
                        vs8.v(frameLayout2, a1Var2.K0, tL_error2, false);
                        huaVar2.i(null);
                        a1Var2.F2 = true;
                        a1Var2.G2 = false;
                        a1Var2.p1(true);
                        return;
                    }
                    new u41(frameLayout2, a1Var2.K0).I(2131624228, ki6.M0(2131754986, null), nm.X2(ki6.M0(2131754987, null))).j();
                    a1Var2.G2 = true;
                    a1Var2.p1(true);
                    return;
                } else if (zadVar == null) {
                    huaVar2.i(null);
                    a1Var2.F2 = true;
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    return;
                } else {
                    huaVar2.i(null);
                    a1Var2.G2 = false;
                    a1Var2.p1(true);
                    a1Var2.Y2[i] = yvdVar;
                    if (i == 0) {
                        a1Var2.T1 = false;
                        a1Var2.V1 = zadVar.result;
                    } else if (i == 1) {
                        a1Var2.W1 = false;
                        a1Var2.Y1 = zadVar.result;
                    } else if (i == 2) {
                        a1Var2.Z1 = false;
                        a1Var2.b2 = zadVar.result;
                    }
                    a1Var2.P2.O(true);
                    return;
                }
            case 2:
                nv nvVar = (nv) obj5;
                crd crdVar = (crd) obj4;
                tub tubVar = (tub) obj3;
                rad radVar = (rad) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                int i2 = this.d;
                if (tL_error3 != null) {
                    nm.h3(new qv6(nvVar, i2, tL_error3, crdVar, (byte) 3));
                    return;
                }
                if (radVar instanceof sad) {
                    ezc ezcVar = ((sad) radVar).updates;
                    int i3 = 0;
                    while (true) {
                        if (i3 < ezcVar.updates.size()) {
                            zsc zscVar = ezcVar.updates.get(i3);
                            if ((zscVar instanceof dwc) && (((dwc) zscVar).message.action instanceof rbc)) {
                                z = true;
                            } else {
                                i3++;
                            }
                        } else {
                            z = false;
                        }
                    }
                    gj7.w1(i2).f4(ezcVar, false);
                    z2 = z;
                } else if (radVar instanceof tad) {
                    nm.h3(new ll7(i2, (tad) radVar, tubVar, (byte) 4));
                    z2 = true;
                }
                if (!z2) {
                    gj7.w1(i2).C0(tubVar.id, true);
                }
                nm.h3(new b1(nvVar, (byte) 22));
                nm.i3(new xe(i2, tubVar, (byte) 3), 1000L);
                xl7 b0 = xl7.b0(i2);
                long j = tubVar.id;
                b0.X1(-j, j, new ArrayList(), null);
                return;
            case 3:
                ut0 ut0Var = (ut0) obj4;
                uv7[] uv7VarArr = (uv7[]) obj3;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                ((int[]) obj5)[0] = -1;
                TLRPC.MessageMedia messageMedia = ((led) obj).media;
                if (!(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
                    j2d j2dVar2 = messageMedia.webpage;
                    if (!(j2dVar2 instanceof l2d)) {
                        if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                            if (j2dVar2 instanceof p2d) {
                                long j2 = j2dVar2.id;
                                int i4 = this.d;
                                yt0 yt0Var = new yt0(j2, uv7VarArr, i4, ut0Var);
                                uv7VarArr[0] = yt0Var;
                                yv7.f(i4).a(yt0Var, 62);
                                return;
                            }
                            if (j2dVar2 instanceof k2d) {
                                j2dVar = j2dVar2;
                            }
                            ut0Var.a(j2dVar);
                            return;
                        }
                        ut0Var.a(null);
                        return;
                    }
                }
                ut0Var.a(null);
                return;
            case 4:
                u81 u81Var = (u81) obj5;
                Pair pair = (Pair) obj4;
                Long l = (Long) obj;
                if (u81Var.i(pair)) {
                    Object obj6 = this.e;
                    if (obj2 != null && u81Var.b(obj6)) {
                        u81Var.a(pair, obj2);
                        di diVar = new di((Object) u81Var, (Object) pair, obj2, false, (byte) 2);
                        u81Var = u81Var;
                        pair = pair;
                        nm.h3(diVar);
                    }
                    long longValue = l.longValue();
                    int i5 = this.d;
                    u81Var.f(i5, obj6, longValue, new t81(u81Var, pair, obj2, i5, obj6));
                    return;
                }
                u81Var.a(pair, obj2);
                nm.h3(new di((Object) u81Var, (Object) pair, obj2, true, (byte) 2));
                return;
            case 5:
                ze[] zeVarArr = (ze[]) obj5;
                org.telegram.ui.ActionBar.e eVar = (org.telegram.ui.ActionBar.e) obj4;
                tub tubVar2 = (tub) obj3;
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) obj2;
                ze zeVar = zeVarArr[0];
                if (zeVar != null) {
                    zeVar.dismiss();
                    zeVarArr[0] = null;
                }
                if (tL_error5 != null) {
                    u41.b0(eVar).g0(tL_error5, false);
                    return;
                } else if (arrayList != null) {
                    if (arrayList.isEmpty()) {
                        du2.v(null, 2131751828, u41.b0(eVar), 2131624084, 36);
                        return;
                    } else if (!arrayList.isEmpty()) {
                        eVar.showDialog(new tq2(eVar, 0L, arrayList, new a81(eVar, tubVar2, i, (byte) 1)));
                        return;
                    } else {
                        u41.b0(eVar).Q(2131624084, 36, "").j();
                        return;
                    }
                } else {
                    return;
                }
            case 6:
                org.telegram.ui.ActionBar.e eVar2 = (org.telegram.ui.ActionBar.e) obj5;
                d21 d21Var = (d21) obj4;
                ze zeVar2 = (ze) obj3;
                ezc ezcVar2 = (ezc) obj;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) obj2;
                if (ezcVar2 != null && tL_error6 == null) {
                    gj7.w1(i).f4(ezcVar2, false);
                }
                nm.h3(new mp1(eVar2, tL_error6, d21Var, zeVar2));
                return;
            case 7:
                o4f o4fVar = (o4f) obj2;
                ((st7) obj5).h1(i, (ot7) obj4, (Context) obj3, (ArrayList) obj);
                return;
            case 8:
                Context context = (Context) obj4;
                dz0 dz0Var = (dz0) obj3;
                uhc uhcVar = (uhc) obj;
                String str = (String) obj2;
                ((v61) obj5).setLoading(false);
                if (!"CANCELLED".equalsIgnoreCase(str)) {
                    if ("EMPTY".equalsIgnoreCase(str)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(context);
                        String M0 = ki6.M0(2131747197, null);
                        ze zeVar3 = alertDialog$Builder.a;
                        zeVar3.V = M0;
                        zeVar3.X = ki6.M0(2131747198, null);
                        alertDialog$Builder.j(ki6.M0(2131747396, null), null);
                        zeVar3.setOnDismissListener(new n1(dz0Var, (byte) 28));
                        alertDialog$Builder.o();
                        return;
                    }
                    org.telegram.ui.ActionBar.e T = LaunchActivity.T();
                    if (T != null) {
                        if (str != null) {
                            new u41(dz0Var.H, dz0Var.K0).f0(str, false);
                            return;
                        } else if (uhcVar != null) {
                            gj7.w1(i).C4(0L, "SETUP_PASSKEY");
                            if (T instanceof PasskeysActivity) {
                                dz0Var.dismiss();
                                ((PasskeysActivity) T).h0(uhcVar);
                                return;
                            } else if (T instanceof PrivacySettingsActivity) {
                                dz0Var.dismiss();
                                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) T;
                                ArrayList arrayList2 = privacySettingsActivity.e;
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(uhcVar);
                                privacySettingsActivity.N0(true);
                                T.presentFragment(new PasskeysActivity(arrayList2));
                                return;
                            } else {
                                ConnectionsManager.getInstance(i).sendRequestTyped(new hkd((byte) 8), new lc((byte) 0), new p(dz0Var, uhcVar, str, (byte) 26));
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
                wie wieVar = (wie) obj3;
                Long l2 = (Long) obj;
                String str2 = (String) obj2;
                if (l2 != null && l2.longValue() != 0) {
                    int i6 = this.d;
                    g15.c(i6).j(l2.longValue(), new i86((byte) 1, i6, zArr, context2, wieVar, str2));
                    return;
                }
                zArr[0] = false;
                return;
            case 10:
                boolean[] zArr2 = (boolean[]) obj5;
                ArrayList arrayList3 = (ArrayList) obj4;
                w7f w7fVar = (w7f) obj3;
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
                        w7fVar.a(TextUtils.join("", arrayList3), Boolean.FALSE);
                        return;
                    }
                    zArr2[0] = true;
                    w7fVar.a(null, bool);
                    return;
                }
                return;
            default:
                wie wieVar2 = (wie) obj3;
                TL_wallet.walletTransaction wallettransaction = (TL_wallet.walletTransaction) obj;
                String str4 = (String) obj2;
                ((Runnable[]) obj5)[0] = null;
                TextView textView = ((TextView[]) obj4)[0];
                if (textView != null && wallettransaction != null) {
                    long j3 = wallettransaction.fee;
                    if (j3 > 0) {
                        textView.setText(cof.x0(i, j3, wieVar2));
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
