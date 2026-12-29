package defpackage;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.m;
public final class kc8 implements View.OnClickListener {
    public final byte a;
    public final m b;

    public kc8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        byte b = this.a;
        m mVar = this.b;
        switch (b) {
            case 0:
                mVar.z0 = false;
                mVar.q0();
                return;
            case 1:
                mVar.f[0].requestFocus();
                nm.J3(mVar.f[0]);
                return;
            case 2:
                if (mVar.getParentActivity() != null) {
                    mVar.U0(null);
                    return;
                }
                return;
            case 3:
                m mVar2 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 0, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                mVar2.g1 = mVar.g1;
                mVar2.h1 = mVar.h1;
                mVar2.X = new uc8(mVar, (byte) 0);
                mVar.presentFragment(mVar2);
                return;
            case 4:
                m mVar3 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 0, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                mVar3.g1 = mVar.g1;
                mVar3.h1 = mVar.h1;
                mVar3.X = new vc8(mVar);
                mVar.presentFragment(mVar3);
                return;
            case 5:
                m mVar4 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 0, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                mVar4.g1 = mVar.g1;
                mVar4.h1 = mVar.h1;
                mVar4.X = new v87(mVar, (byte) 6);
                mVar.presentFragment(mVar4);
                return;
            case 6:
                m mVar5 = new m(mVar.f1, mVar.G0, mVar.R0, mVar.S0, 0, mVar.I0, mVar.K0, mVar.L0, null, mVar.B0, mVar.M0, mVar.Y0, null, mVar.v0, mVar.a1);
                mVar5.g1 = mVar.g1;
                mVar5.h1 = mVar.h1;
                mVar5.X = new xa8(mVar, (byte) 1);
                mVar.presentFragment(mVar5);
                return;
            case 7:
                if (!mVar.T0) {
                    boolean z2 = !mVar.J;
                    mVar.J = z2;
                    mVar.Z.setChecked(z2);
                    mVar.a0.a(mVar.J, true);
                    return;
                }
                return;
            case 8:
                mVar.x0();
                return;
            case 9:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mVar.getParentActivity());
                String M0 = fj6.M0(2131743355, null);
                if (mVar.e0.has_secure_values) {
                    StringBuilder l = h50.l(M0, "\n\n");
                    l.append(fj6.M0(2131743356, null));
                    M0 = l.toString();
                }
                ze zeVar = alertDialog$Builder.a;
                zeVar.X = M0;
                zeVar.V = fj6.M0(2131743354, null);
                alertDialog$Builder.j(fj6.M0(2131751358, null), new mc8(mVar, (byte) 3));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                mVar.showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    ane.X(textView, yle.k7, mVar.c1);
                    return;
                }
                return;
            case 10:
                boolean z3 = !mVar.X0;
                mVar.X0 = z3;
                mVar.P.setChecked(z3);
                return;
            case 11:
                boolean z4 = !mVar.Y0;
                mVar.Y0 = z4;
                mVar.P.setChecked(z4);
                return;
            case 12:
                boolean z5 = !mVar.Y0;
                mVar.Y0 = z5;
                mVar.P.setChecked(z5);
                return;
            case 13:
                int intValue = ((Integer) view.getTag()).intValue();
                int i = 0;
                while (true) {
                    pc9[] pc9VarArr = mVar.h;
                    if (i < pc9VarArr.length) {
                        pc9 pc9Var = pc9VarArr[i];
                        if (intValue == i) {
                            z = true;
                        } else {
                            z = false;
                        }
                        pc9Var.a(z, true);
                        i++;
                    } else {
                        return;
                    }
                }
            default:
                mVar.T.setClickable(false);
                try {
                    JSONObject put = new JSONObject().put("apiVersion", 2).put("apiVersionMinor", 0);
                    JSONObject l0 = m.l0();
                    if (mVar.O0 != null && mVar.Q0 == null) {
                        l0.put("tokenizationSpecification", new jn7(mVar, (byte) 2));
                    } else {
                        l0.put("tokenizationSpecification", new jn7(mVar, (byte) 4));
                    }
                    put.put("allowedPaymentMethods", new JSONArray().put(l0));
                    JSONObject jSONObject = new JSONObject();
                    ArrayList arrayList = new ArrayList(mVar.G0.invoice.prices);
                    qrc qrcVar = mVar.K0;
                    if (qrcVar != null) {
                        arrayList.addAll(qrcVar.prices);
                    }
                    jSONObject.put("totalPrice", mVar.o0(arrayList));
                    jSONObject.put("totalPriceStatus", "FINAL");
                    if (!TextUtils.isEmpty(mVar.P0)) {
                        jSONObject.put("countryCode", mVar.P0);
                    }
                    jSONObject.put("currencyCode", mVar.G0.invoice.currency);
                    jSONObject.put("checkoutOption", "COMPLETE_IMMEDIATE_PURCHASE");
                    put.put("transactionInfo", jSONObject);
                    put.put("merchantInfo", new JSONObject().put("merchantName", mVar.t0));
                    String jSONObject2 = put.toString();
                    ?? obj = new Object();
                    obj.r = true;
                    ryh.i(jSONObject2, "paymentDataRequestJson cannot be null!");
                    obj.s = jSONObject2;
                    if4 if4Var = mVar.e;
                    if4Var.getClass();
                    the b2 = uhe.b();
                    b2.a = new q8b((Object) obj, (byte) 15);
                    b2.c = new tc4[]{uqg.a};
                    b2.b = true;
                    b2.d = (char) 23707;
                    p90.a(if4Var.e(1, b2.a()), mVar.getParentActivity());
                    return;
                } catch (JSONException e) {
                    ug4.g(e, true);
                    return;
                }
        }
    }
}
