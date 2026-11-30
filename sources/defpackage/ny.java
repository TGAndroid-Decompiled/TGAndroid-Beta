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
public final class ny extends v3b {
    public final ty n0;

    public ny(ty tyVar, Context context, trb trbVar) {
        super(context, trbVar);
        this.n0 = tyVar;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        ty tyVar = this.n0;
        Context context = tyVar.getContext();
        Activity X = hl.X(context);
        e Q = LaunchActivity.Q();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tyVar.J0, context);
        String M0 = xd6.M0(2131750296, null);
        id idVar = alertDialog$Builder.a;
        idVar.S = M0;
        idVar.U = xd6.a0(null, null, 2131750295, Integer.valueOf(tyVar.g2.d.gifts_per_round));
        py pyVar = new py(context, tyVar.J0, b00.e(context, 2131232778));
        pyVar.setTextSize(1, 18.0f);
        vsb.X(pyVar, xrb.j5, tyVar.J0);
        vsb.l(pyVar, 34, xrb.Oi, tyVar.J0);
        pyVar.setHintText(xd6.M0(2131750294, null));
        pyVar.setFocusable(true);
        pyVar.setInputType(2);
        pyVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        vsb.F(pyVar, xrb.k6, xrb.l6, xrb.p7, tyVar.J0);
        pyVar.setImeOptions(268435462);
        pyVar.setBackgroundDrawable(null);
        pyVar.l1 = hl.M(24.0f);
        pyVar.setPadding(hl.M(24.0f), hl.M(6.0f), 0, hl.M(6.0f));
        pyVar.addTextChangedListener(new qy(tyVar, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(pyVar, rwe.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        idVar.a = hl.M(300.0f);
        alertDialog$Builder.j(xd6.M0(2131750298, null), new o(tyVar, pyVar, (byte) 15));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new bg((byte) 29));
        id[] idVarArr = {idVar};
        if (Q != null) {
            hl.V2(X, Q.getClassGuid());
        }
        idVarArr[0].setOnDismissListener(new cf(pyVar, Q, X, (byte) 2));
        idVarArr[0].setOnShowListener(new ig(pyVar, (byte) 1));
        idVarArr[0].show();
        View c = idVarArr[0].c(-1);
        viewArr[0] = c;
        c.setAlpha(0.6f);
        idVarArr[0].k0 = false;
        pyVar.setSelection(pyVar.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - hl.M(48.0f)) {
            return false;
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override
    public final void e(int i) {
        this.n0.b1(i);
    }

    @Override
    public final void setValue(int i) {
        super.setValue(i);
        this.n0.b1(i);
    }
}
