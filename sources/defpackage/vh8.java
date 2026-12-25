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
public final class vh8 implements View.OnClickListener {
    public final byte a;
    public final p b;

    public vh8(p pVar, byte b) {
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
                cn.I3(pVar.f[0]);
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
                pVar2.X = new di8(pVar);
                pVar.presentFragment(pVar2);
                return;
            case 4:
                p pVar3 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar3.g1 = pVar.g1;
                pVar3.h1 = pVar.h1;
                pVar3.X = new ei8(pVar);
                pVar.presentFragment(pVar3);
                return;
            case 5:
                p pVar4 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar4.g1 = pVar.g1;
                pVar4.h1 = pVar.h1;
                pVar4.X = new fi8(pVar);
                pVar.presentFragment(pVar4);
                return;
            case 6:
                p pVar5 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar5.g1 = pVar.g1;
                pVar5.h1 = pVar.h1;
                pVar5.X = new gi8(pVar);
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
                pVar.x0();
                return;
            case 9:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pVar.getParentActivity());
                String M0 = uo6.M0(2131743389, null);
                if (pVar.e0.has_secure_values) {
                    StringBuilder l = y50.l(M0, "\n\n");
                    l.append(uo6.M0(2131743390, null));
                    M0 = l.toString();
                }
                ef efVar = alertDialog$Builder.a;
                efVar.X = M0;
                efVar.V = uo6.M0(2131743388, null);
                alertDialog$Builder.j(uo6.M0(2131751358, null), new xh8(pVar, (byte) 3));
                alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                pVar.showDialog(efVar);
                TextView textView = (TextView) efVar.d(-1);
                if (textView != null) {
                    f8c.X(textView, d7c.k7, pVar.c1);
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
                    cj9[] cj9VarArr = pVar.h;
                    if (i < cj9VarArr.length) {
                        cj9 cj9Var = cj9VarArr[i];
                        if (intValue == i) {
                            z = true;
                        } else {
                            z = false;
                        }
                        cj9Var.a(z, true);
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
                        k0.put("tokenizationSpecification", new xs7(pVar, (byte) 2));
                    } else {
                        k0.put("tokenizationSpecification", new xs7(pVar, (byte) 4));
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
                    rjf.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    obj.s = jSONObject2;
                    fj4 fj4Var = pVar.e;
                    fj4Var.getClass();
                    z2c b2 = a3c.b();
                    b2.a = new awd((Object) obj, (byte) 1);
                    b2.c = new ng4[]{dce.a};
                    b2.b = true;
                    b2.d = (char) 23707;
                    ha0.a(fj4Var.e(1, b2.a()), pVar.getParentActivity());
                    return;
                } catch (JSONException e) {
                    rk4.g(e, true);
                    return;
                }
        }
    }
}
