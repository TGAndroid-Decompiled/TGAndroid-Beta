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
public final class sz extends q7b {
    public final yz n0;

    public sz(yz yzVar, Context context, nvb nvbVar) {
        super(context, nvbVar);
        this.n0 = yzVar;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        yz yzVar = this.n0;
        Context context = yzVar.getContext();
        Activity X = ul.X(context);
        e Q = LaunchActivity.Q();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yzVar.H0, context);
        String M0 = fg6.M0(2131750297, null);
        wd wdVar = alertDialog$Builder.a;
        wdVar.S = M0;
        wdVar.U = fg6.a0(null, null, 2131750296, Integer.valueOf(yzVar.c2.d.gifts_per_round));
        uz uzVar = new uz(context, yzVar.H0, f10.e(context, 2131232783));
        uzVar.setTextSize(1, 18.0f);
        qwb.X(uzVar, svb.j5, yzVar.H0);
        qwb.l(uzVar, 34, svb.Mi, yzVar.H0);
        uzVar.setHintText(fg6.M0(2131750295, null));
        uzVar.setFocusable(true);
        uzVar.setInputType(2);
        uzVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        qwb.F(uzVar, svb.k6, svb.l6, svb.p7, yzVar.H0);
        uzVar.setImeOptions(268435462);
        uzVar.setBackgroundDrawable(null);
        uzVar.l1 = ul.M(24.0f);
        uzVar.setPadding(ul.M(24.0f), ul.M(6.0f), 0, ul.M(6.0f));
        uzVar.addTextChangedListener(new vz(yzVar, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(uzVar, n0f.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        wdVar.a = ul.M(300.0f);
        alertDialog$Builder.j(fg6.M0(2131750299, null), new o(yzVar, uzVar, (byte) 15));
        alertDialog$Builder.g(fg6.M0(2131752563, null), new pg((byte) 29));
        wd[] wdVarArr = {wdVar};
        if (Q != null) {
            ul.W2(X, Q.getClassGuid());
        }
        wdVarArr[0].setOnDismissListener(new rf(uzVar, Q, X, (byte) 2));
        wdVarArr[0].setOnShowListener(new wg(uzVar, (byte) 1));
        wdVarArr[0].show();
        View f2 = wdVarArr[0].f(-1);
        viewArr[0] = f2;
        f2.setAlpha(0.6f);
        wdVarArr[0].k0 = false;
        uzVar.setSelection(uzVar.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - ul.M(48.0f)) {
            return false;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void e(int i) {
        this.n0.V0(i);
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        this.n0.V0(i);
    }
}
