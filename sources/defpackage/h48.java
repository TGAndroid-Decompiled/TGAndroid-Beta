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
public final class h48 implements View.OnClickListener {
    public final byte a;
    public final p b;

    public h48(p pVar, byte b) {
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
                pVar.w0 = false;
                pVar.i0();
                return;
            case 1:
                pVar.f[0].requestFocus();
                hm.E3(pVar.f[0]);
                return;
            case 2:
                if (pVar.getParentActivity() != null) {
                    pVar.M0(null);
                    return;
                }
                return;
            case 3:
                p pVar2 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar2.d1 = pVar.d1;
                pVar2.e1 = pVar.e1;
                pVar2.U = new p48(pVar);
                pVar.presentFragment(pVar2);
                return;
            case 4:
                p pVar3 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar3.d1 = pVar.d1;
                pVar3.e1 = pVar.e1;
                pVar3.U = new q48(pVar);
                pVar.presentFragment(pVar3);
                return;
            case 5:
                p pVar4 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar4.d1 = pVar.d1;
                pVar4.e1 = pVar.e1;
                pVar4.U = new r48(pVar);
                pVar.presentFragment(pVar4);
                return;
            case 6:
                p pVar5 = new p(pVar.c1, pVar.D0, pVar.O0, pVar.P0, 0, pVar.F0, pVar.H0, pVar.I0, null, pVar.y0, pVar.J0, pVar.V0, null, pVar.s0, pVar.X0);
                pVar5.d1 = pVar.d1;
                pVar5.e1 = pVar.e1;
                pVar5.U = new s48(pVar);
                pVar.presentFragment(pVar5);
                return;
            case 7:
                if (!pVar.Q0) {
                    boolean z2 = !pVar.G;
                    pVar.G = z2;
                    pVar.W.setChecked(z2);
                    pVar.X.a(pVar.G, true);
                    return;
                }
                return;
            case 8:
                pVar.p0();
                return;
            case 9:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(pVar.getParentActivity());
                String M0 = nd6.M0(2131743563, null);
                if (pVar.b0.has_secure_values) {
                    StringBuilder l = b10.l(M0, "\n\n");
                    l.append(nd6.M0(2131743564, null));
                    M0 = l.toString();
                }
                ie ieVar = alertDialog$Builder.a;
                ieVar.U = M0;
                ieVar.S = nd6.M0(2131743562, null);
                alertDialog$Builder.j(nd6.M0(2131751368, null), new j48(pVar, (byte) 3));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                pVar.showDialog(ieVar);
                TextView textView = (TextView) ieVar.c(-1);
                if (textView != null) {
                    asb.X(textView, brb.q7, pVar.Z0);
                    return;
                }
                return;
            case 10:
                boolean z3 = !pVar.U0;
                pVar.U0 = z3;
                pVar.M.setChecked(z3);
                return;
            case 11:
                boolean z4 = !pVar.V0;
                pVar.V0 = z4;
                pVar.M.setChecked(z4);
                return;
            case 12:
                boolean z5 = !pVar.V0;
                pVar.V0 = z5;
                pVar.M.setChecked(z5);
                return;
            case 13:
                int intValue = ((Integer) view.getTag()).intValue();
                int i = 0;
                while (true) {
                    x49[] x49VarArr = pVar.h;
                    if (i < x49VarArr.length) {
                        x49 x49Var = x49VarArr[i];
                        if (intValue == i) {
                            z = true;
                        } else {
                            z = false;
                        }
                        x49Var.a(z, true);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                pVar.Q.setClickable(false);
                try {
                    JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                    JSONObject d0 = p.d0();
                    if (pVar.L0 != null && pVar.N0 == null) {
                        d0.put("tokenizationSpecification", new th7(pVar, (byte) 2));
                    } else {
                        d0.put("tokenizationSpecification", new th7(pVar, (byte) 4));
                    }
                    put.put("allowedPaymentMethods", new JSONArray().put(d0));
                    JSONObject jSONObject = new JSONObject();
                    ArrayList arrayList = new ArrayList(pVar.D0.invoice.prices);
                    TLRPC.TL_shippingOption tL_shippingOption = pVar.H0;
                    if (tL_shippingOption != null) {
                        arrayList.addAll(tL_shippingOption.prices);
                    }
                    jSONObject.put("totalPrice", pVar.g0(arrayList));
                    jSONObject.put("totalPriceStatus", "FINAL");
                    if (!TextUtils.isEmpty(pVar.M0)) {
                        jSONObject.put("countryCode", pVar.M0);
                    }
                    jSONObject.put("currencyCode", pVar.D0.invoice.currency);
                    jSONObject.put("checkoutOption", "COMPLETE_IMMEDIATE_PURCHASE");
                    put.put("transactionInfo", jSONObject);
                    put.put("merchantInfo", new JSONObject().put("merchantName", pVar.q0));
                    String jSONObject2 = put.toString();
                    ?? obj = new Object();
                    obj.r = true;
                    hze.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    obj.s = jSONObject2;
                    tb4 tb4Var = pVar.e;
                    tb4Var.getClass();
                    xmb b2 = ymb.b();
                    b2.a = new e29(obj, (byte) 26);
                    b2.c = new da4[]{fsd.a};
                    b2.b = true;
                    b2.d = (char) 23707;
                    n80.a(tb4Var.e(1, b2.a()), pVar.getParentActivity());
                    return;
                } catch (JSONException e) {
                    fd4.g(e, true);
                    return;
                }
        }
    }
}
