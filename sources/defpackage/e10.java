package defpackage;

import android.app.Activity;
import android.content.Context;
import android.text.InputFilter;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class e10 extends rjb {
    public final k10 q0;

    public e10(k10 k10Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.q0 = k10Var;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        k10 k10Var = this.q0;
        Context context = k10Var.getContext();
        Activity X = cn.X(context);
        e R = LaunchActivity.R();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k10Var.K0, context);
        String M0 = xo6.M0(2131750224, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.a0(null, null, 2131750223, Integer.valueOf(k10Var.f2.d.gifts_per_round));
        g10 g10Var = new g10(context, k10Var.K0, y50.e(context, 2131232791));
        g10Var.setTextSize(1, 18.0f);
        n9c.X(g10Var, l8c.d5, k10Var.K0);
        n9c.l(g10Var, 34, l8c.Gi, k10Var.K0);
        g10Var.setHintText(xo6.M0(2131750222, null));
        g10Var.setFocusable(true);
        g10Var.setInputType(2);
        g10Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        n9c.F(g10Var, l8c.e6, l8c.f6, l8c.j7, k10Var.K0);
        g10Var.setImeOptions(268435462);
        g10Var.setBackgroundDrawable(null);
        g10Var.o1 = cn.M(24.0f);
        g10Var.setPadding(cn.M(24.0f), cn.M(6.0f), 0, cn.M(6.0f));
        g10Var.addTextChangedListener(new h10(k10Var, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(g10Var, mgf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        efVar.a = cn.M(300.0f);
        alertDialog$Builder.j(xo6.M0(2131750226, null), new n(k10Var, g10Var, (byte) 15));
        alertDialog$Builder.g(xo6.M0(2131752532, null), new a00((byte) 1));
        ef[] efVarArr = {efVar};
        if (R != null) {
            cn.Y2(X, R.getClassGuid());
        }
        efVarArr[0].setOnDismissListener(new yg(g10Var, R, X, (byte) 2));
        efVarArr[0].setOnShowListener(new di(g10Var, (byte) 1));
        efVarArr[0].show();
        View d = efVarArr[0].d(-1);
        viewArr[0] = d;
        d.setAlpha(0.6f);
        efVarArr[0].n0 = false;
        g10Var.setSelection(g10Var.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - cn.M(48.0f)) {
            return false;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void e(int i) {
        this.q0.W0(i);
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        this.q0.W0(i);
    }
}
