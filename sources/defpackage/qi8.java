package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.p;
public final class qi8 implements View.OnClickListener {
    public final byte a;
    public final p b;

    public qi8(p pVar, byte b) {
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
                pVar.q0();
                return;
            case 1:
                pVar.f[0].requestFocus();
                an.J3(pVar.f[0]);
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
                pVar2.X = new aj8(pVar);
                pVar.presentFragment(pVar2);
                return;
            case 4:
                p pVar3 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar3.g1 = pVar.g1;
                pVar3.h1 = pVar.h1;
                pVar3.X = new bj8(pVar);
                pVar.presentFragment(pVar3);
                return;
            case 5:
                p pVar4 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar4.g1 = pVar.g1;
                pVar4.h1 = pVar.h1;
                pVar4.X = new cj8(pVar);
                pVar.presentFragment(pVar4);
                return;
            case 6:
                p pVar5 = new p(pVar.f1, pVar.G0, pVar.R0, pVar.S0, 0, pVar.I0, pVar.K0, pVar.L0, null, pVar.B0, pVar.M0, pVar.Y0, null, pVar.v0, pVar.a1);
                pVar5.g1 = pVar.g1;
                pVar5.h1 = pVar.h1;
                pVar5.X = new dj8(pVar);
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
                String M0 = qo6.M0(2131743389, null);
                if (pVar.e0.has_secure_values) {
                    StringBuilder l = w50.l(M0, "\n\n");
                    l.append(qo6.M0(2131743390, null));
                    M0 = l.toString();
                }
                df dfVar = alertDialog$Builder.a;
                dfVar.X = M0;
                dfVar.V = qo6.M0(2131743388, null);
                alertDialog$Builder.j(qo6.M0(2131751358, null), new si8(pVar, (byte) 3));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                pVar.showDialog(dfVar);
                TextView textView = (TextView) dfVar.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, pVar.c1);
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
                    xj9[] xj9VarArr = pVar.h;
                    if (i < xj9VarArr.length) {
                        xj9 xj9Var = xj9VarArr[i];
                        if (intValue == i) {
                            z = true;
                        } else {
                            z = false;
                        }
                        xj9Var.a(z, true);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                pVar.T.setClickable(false);
                try {
                    JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                    JSONObject l0 = p.l0();
                    if (pVar.O0 != null && pVar.Q0 == null) {
                        l0.put("tokenizationSpecification", new ht7(pVar, (byte) 2));
                    } else {
                        l0.put("tokenizationSpecification", new ht7(pVar, (byte) 4));
                    }
                    put.put("allowedPaymentMethods", new JSONArray().put(l0));
                    JSONObject jSONObject = new JSONObject();
                    ArrayList arrayList = new ArrayList(pVar.G0.invoice.prices);
                    u8c u8cVar = pVar.K0;
                    if (u8cVar != null) {
                        arrayList.addAll(u8cVar.prices);
                    }
                    jSONObject.put("totalPrice", pVar.o0(arrayList));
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
                    g4h.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    obj.s = jSONObject2;
                    aj4 aj4Var = pVar.e;
                    aj4Var.getClass();
                    knd b2 = lnd.b();
                    b2.a = new tee((Object) obj, (byte) 7);
                    b2.c = new ig4[]{twf.a};
                    b2.b = true;
                    b2.d = (char) 23707;
                    fa0.a(aj4Var.e(1, b2.a()), pVar.getParentActivity());
                    return;
                } catch (JSONException e) {
                    mk4.g(e, true);
                    return;
                }
        }
    }
}
