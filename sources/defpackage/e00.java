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
public final class e00 extends thb {
    public final k00 q0;

    public e00(k00 k00Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.q0 = k00Var;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        k00 k00Var = this.q0;
        Context context = k00Var.getContext();
        Activity X = cm.X(context);
        e Q = LaunchActivity.Q();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k00Var.K0, context);
        String M0 = on6.M0(2131750270, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.a0(null, null, 2131750269, Integer.valueOf(k00Var.f2.d.gifts_per_round));
        g00 g00Var = new g00(context, k00Var.K0, y40.e(context, 2131232790));
        g00Var.setTextSize(1, 18.0f);
        m7c.X(g00Var, j6c.d5, k00Var.K0);
        m7c.l(g00Var, 34, j6c.Gi, k00Var.K0);
        g00Var.setHintText(on6.M0(2131750268, null));
        g00Var.setFocusable(true);
        g00Var.setInputType(2);
        g00Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        m7c.F(g00Var, j6c.e6, j6c.f6, j6c.j7, k00Var.K0);
        g00Var.setImeOptions(268435462);
        g00Var.setBackgroundDrawable(null);
        g00Var.o1 = cm.M(24.0f);
        g00Var.setPadding(cm.M(24.0f), cm.M(6.0f), 0, cm.M(6.0f));
        g00Var.addTextChangedListener(new h00(k00Var, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(g00Var, zdf.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        eeVar.a = cm.M(300.0f);
        alertDialog$Builder.j(on6.M0(2131750272, null), new n(k00Var, g00Var, (byte) 15));
        alertDialog$Builder.g(on6.M0(2131752564, null), new xz((byte) 0));
        ee[] eeVarArr = {eeVar};
        if (Q != null) {
            cm.X2(X, Q.getClassGuid());
        }
        eeVarArr[0].setOnDismissListener(new yf(g00Var, Q, X, (byte) 2));
        eeVarArr[0].setOnShowListener(new dh(g00Var, (byte) 1));
        eeVarArr[0].show();
        View d = eeVarArr[0].d(-1);
        viewArr[0] = d;
        d.setAlpha(0.6f);
        eeVarArr[0].n0 = false;
        g00Var.setSelection(g00Var.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - cm.M(48.0f)) {
            return false;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void e(int i) {
        this.q0.V0(i);
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        this.q0.V0(i);
    }
}
