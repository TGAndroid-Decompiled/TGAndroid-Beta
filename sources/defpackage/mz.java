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
public final class mz extends s5b {
    public final sz n0;

    public mz(sz szVar, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.n0 = szVar;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        sz szVar = this.n0;
        Context context = szVar.getContext();
        Activity X = ol.X(context);
        e Q = LaunchActivity.Q();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, szVar.H0, context);
        String M0 = of6.M0(2131750296, null);
        pd pdVar = alertDialog$Builder.a;
        pdVar.S = M0;
        pdVar.U = of6.a0(null, null, 2131750295, Integer.valueOf(szVar.c2.d.gifts_per_round));
        oz ozVar = new oz(context, szVar.H0, z00.e(context, 2131232779));
        ozVar.setTextSize(1, 18.0f);
        uub.X(ozVar, wtb.j5, szVar.H0);
        uub.l(ozVar, 34, wtb.Oi, szVar.H0);
        ozVar.setHintText(of6.M0(2131750294, null));
        ozVar.setFocusable(true);
        ozVar.setInputType(2);
        ozVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        uub.F(ozVar, wtb.k6, wtb.l6, wtb.p7, szVar.H0);
        ozVar.setImeOptions(268435462);
        ozVar.setBackgroundDrawable(null);
        ozVar.l1 = ol.M(24.0f);
        ozVar.setPadding(ol.M(24.0f), ol.M(6.0f), 0, ol.M(6.0f));
        ozVar.addTextChangedListener(new pz(szVar, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(ozVar, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        pdVar.a = ol.M(300.0f);
        alertDialog$Builder.j(of6.M0(2131750298, null), new o(szVar, ozVar, (byte) 15));
        alertDialog$Builder.g(of6.M0(2131752562, null), new ig((byte) 29));
        pd[] pdVarArr = {pdVar};
        if (Q != null) {
            ol.V2(X, Q.getClassGuid());
        }
        pdVarArr[0].setOnDismissListener(new kf(ozVar, Q, X, (byte) 2));
        pdVarArr[0].setOnShowListener(new pg(ozVar, (byte) 1));
        pdVarArr[0].show();
        View c = pdVarArr[0].c(-1);
        viewArr[0] = c;
        c.setAlpha(0.6f);
        pdVarArr[0].k0 = false;
        ozVar.setSelection(ozVar.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - ol.M(48.0f)) {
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
