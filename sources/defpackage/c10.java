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
public final class c10 extends kjb {
    public final i10 q0;

    public c10(i10 i10Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.q0 = i10Var;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        i10 i10Var = this.q0;
        Context context = i10Var.getContext();
        Activity X = an.X(context);
        e R = LaunchActivity.R();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, i10Var.K0, context);
        String M0 = qo6.M0(2131750223, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = qo6.a0(null, null, 2131750222, Integer.valueOf(i10Var.f2.d.gifts_per_round));
        e10 e10Var = new e10(context, i10Var.K0, w50.e(context, 2131232791));
        e10Var.setTextSize(1, 18.0f);
        qsd.X(e10Var, ord.d5, i10Var.K0);
        qsd.l(e10Var, 34, ord.Gi, i10Var.K0);
        e10Var.setHintText(qo6.M0(2131750221, null));
        e10Var.setFocusable(true);
        e10Var.setInputType(2);
        e10Var.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        qsd.F(e10Var, ord.e6, ord.f6, ord.j7, i10Var.K0);
        e10Var.setImeOptions(268435462);
        e10Var.setBackgroundDrawable(null);
        e10Var.o1 = an.M(24.0f);
        e10Var.setPadding(an.M(24.0f), an.M(6.0f), 0, an.M(6.0f));
        e10Var.addTextChangedListener(new f10(i10Var, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(e10Var, tzg.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        dfVar.a = an.M(300.0f);
        alertDialog$Builder.j(qo6.M0(2131750225, null), new n(i10Var, e10Var, (byte) 15));
        alertDialog$Builder.g(qo6.M0(2131752532, null), new yz((byte) 1));
        df[] dfVarArr = {dfVar};
        if (R != null) {
            an.Z2(X, R.getClassGuid());
        }
        dfVarArr[0].setOnDismissListener(new xg(e10Var, R, X, (byte) 2));
        dfVarArr[0].setOnShowListener(new ci(e10Var, (byte) 1));
        dfVarArr[0].show();
        View d = dfVarArr[0].d(-1);
        viewArr[0] = d;
        d.setAlpha(0.6f);
        dfVarArr[0].n0 = false;
        e10Var.setSelection(e10Var.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - an.M(48.0f)) {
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
