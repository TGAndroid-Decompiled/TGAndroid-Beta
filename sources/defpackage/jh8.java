package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;
public final class jh8 implements View.OnClickListener {
    public final byte a;
    public final p b;

    public jh8(p pVar, byte b) {
        this.a = b;
        this.b = pVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        p pVar = this.b;
        switch (b) {
            case 0:
                pVar.z0 = false;
                pVar.p0();
                return;
            case 1:
                pVar.f[0].requestFocus();
                cm.H3(pVar.f[0]);
                return;
            case 2:
                if (pVar.getParentActivity() != null) {
                    pVar.U0(null);
                    return;
                }
                return;
            case 3:
                p pVar2 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar2.g1 = pVar.g1;
                pVar2.h1 = pVar.h1;
                pVar2.X = new sh8(pVar);
                pVar.presentFragment(pVar2);
                return;
            case 4:
                p pVar3 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar3.g1 = pVar.g1;
                pVar3.h1 = pVar.h1;
                pVar3.X = new th8(pVar);
                pVar.presentFragment(pVar3);
                return;
            case 5:
                p pVar4 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar4.g1 = pVar.g1;
                pVar4.h1 = pVar.h1;
                pVar4.X = new uh8(pVar);
                pVar.presentFragment(pVar4);
                return;
            case 6:
                p pVar5 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar5.g1 = pVar.g1;
                pVar5.h1 = pVar.h1;
                pVar5.X = new vh8(pVar);
                pVar.presentFragment(pVar5);
                return;
            case 7:
                if (!pVar.T0) {
                    boolean z2 = !pVar.J;
                    pVar.J = z2;
                    pVar.Z.setChecked(z2);
                    pVar.a0.a(pVar.J, true);
                    return;
                }
                return;
            case 8:
                pVar.w0();
                return;
            case 9:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pVar.getParentActivity());
                String M0 = on6.M0(2131743462, null);
                if (pVar.e0.has_secure_values) {
                    StringBuilder l = y40.l(M0, "\n\n");
                    l.append(on6.M0(2131743463, null));
                    M0 = l.toString();
                }
                ee eeVar = alertDialog$Builder.a;
                eeVar.X = M0;
                eeVar.V = on6.M0(2131743461, null);
                alertDialog$Builder.j(on6.M0(2131751394, null), new lh8(pVar, (byte) 3));
                alertDialog$Builder.g(on6.M0(2131752564, null), null);
                pVar.showDialog(eeVar);
                TextView textView = (TextView) eeVar.d(-1);
                if (textView != null) {
                    m7c.X(textView, j6c.k7, pVar.c1);
                    return;
                }
                return;
            case 10:
                boolean z3 = !pVar.X0;
                pVar.X0 = z3;
                pVar.P.setChecked(z3);
                return;
            case 11:
                boolean z4 = !pVar.Y0;
                pVar.Y0 = z4;
                pVar.P.setChecked(z4);
                return;
            case 12:
                boolean z5 = !pVar.Y0;
                pVar.Y0 = z5;
                pVar.P.setChecked(z5);
                return;
            case 13:
                int intValue = ((Integer) view.getTag()).intValue();
                int i = 0;
                while (true) {
                    ii9[] ii9VarArr = pVar.h;
                    if (i < ii9VarArr.length) {
                        ii9 ii9Var = ii9VarArr[i];
                        if (intValue == i) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ii9Var.a(z, true);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                pVar.T.setClickable(false);
                try {
                    JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                    JSONObject k0 = p.k0();
                    if (pVar.O0 != null && pVar.Q0 == null) {
                        k0.put("tokenizationSpecification", new zr7(pVar, (byte) 2));
                    } else {
                        k0.put("tokenizationSpecification", new zr7(pVar, (byte) 4));
                    }
                    put.put("allowedPaymentMethods", new JSONArray().put(k0));
                    JSONObject jSONObject = new JSONObject();
                    ArrayList arrayList = new ArrayList(pVar.G0.invoice.prices);
                    TLRPC.TL_shippingOption tL_shippingOption = pVar.K0;
                    if (tL_shippingOption != null) {
                        arrayList.addAll(tL_shippingOption.prices);
                    }
                    jSONObject.put("totalPrice", pVar.n0(arrayList));
                    jSONObject.put("totalPriceStatus", "FINAL");
                    if (!TextUtils.isEmpty(pVar.P0)) {
                        jSONObject.put("countryCode", pVar.P0);
                    }
                    jSONObject.put("currencyCode", pVar.G0.invoice.currency);
                    jSONObject.put("checkoutOption", "COMPLETE_IMMEDIATE_PURCHASE");
                    put.put("transactionInfo", jSONObject);
                    put.put("merchantInfo", new JSONObject().put("merchantName", pVar.t0));
                    String jSONObject2 = put.toString();
                    ?? obj = new Object();
                    obj.r = true;
                    mif.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    obj.s = jSONObject2;
                    di4 di4Var = pVar.e;
                    di4Var.getClass();
                    e2c b2 = f2c.b();
                    b2.a = new zzb((Object) obj, (byte) 11);
                    b2.c = new lf4[]{sae.a};
                    b2.b = true;
                    b2.d = (char) 23707;
                    h90.a(di4Var.e(1, b2.a()), pVar.getParentActivity());
                    return;
                } catch (JSONException e) {
                    pj4.g(e, true);
                    return;
                }
        }
    }
}
