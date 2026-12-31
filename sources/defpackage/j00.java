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
public final class j00 extends b3b {
    public final p00 q0;

    public j00(p00 p00Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.q0 = p00Var;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        p00 p00Var = this.q0;
        Context context = p00Var.getContext();
        Activity X = pm.X(context);
        e R = LaunchActivity.R();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, p00Var.K0, context);
        String M0 = rf6.M0(2131750223, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.a0(null, null, 2131750222, Integer.valueOf(p00Var.f2.d.gifts_per_round));
        l00 l00Var = new l00(context, p00Var.K0, c50.e(context, 2131232791));
        l00Var.setTextSize(1, 18.0f);
        bwe.X(l00Var, ave.d5, p00Var.K0);
        bwe.l(l00Var, 34, ave.Gi, p00Var.K0);
        l00Var.setHintText(rf6.M0(2131750221, null));
        l00Var.setFocusable(true);
        l00Var.setInputType(2);
        l00Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        bwe.F(l00Var, ave.e6, ave.f6, ave.j7, p00Var.K0);
        l00Var.setImeOptions(268435462);
        l00Var.setBackgroundDrawable(null);
        l00Var.o1 = pm.M(24.0f);
        l00Var.setPadding(pm.M(24.0f), pm.M(6.0f), 0, pm.M(6.0f));
        l00Var.addTextChangedListener(new m00(p00Var, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(l00Var, g2i.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        bfVar.a = pm.M(300.0f);
        alertDialog$Builder.j(rf6.M0(2131750225, null), new n(p00Var, l00Var, (byte) 15));
        alertDialog$Builder.g(rf6.M0(2131752532, null), new fz((byte) 1));
        bf[] bfVarArr = {bfVar};
        if (R != null) {
            pm.Z2(X, R.getClassGuid());
        }
        bfVarArr[0].setOnDismissListener(new vg(l00Var, R, X, (byte) 2));
        bfVarArr[0].setOnShowListener(new fi(l00Var, (byte) 1));
        bfVarArr[0].show();
        View d = bfVarArr[0].d(-1);
        viewArr[0] = d;
        d.setAlpha(0.6f);
        bfVarArr[0].n0 = false;
        l00Var.setSelection(l00Var.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - pm.M(48.0f)) {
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
