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
public final class ny extends p2b {
    public final ty n0;

    public ny(ty tyVar, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.n0 = tyVar;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        ty tyVar = this.n0;
        Context context = tyVar.getContext();
        Activity X = gl.X(context);
        e Q = LaunchActivity.Q();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tyVar.J0, context);
        String M0 = sc6.M0(2131750296, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = sc6.a0(null, null, 2131750295, Integer.valueOf(tyVar.g2.d.gifts_per_round));
        py pyVar = new py(context, tyVar.J0, b00.e(context, 2131232778));
        pyVar.setTextSize(1, 18.0f);
        nrb.X(pyVar, pqb.j5, tyVar.J0);
        nrb.l(pyVar, 34, pqb.Oi, tyVar.J0);
        pyVar.setHintText(sc6.M0(2131750294, null));
        pyVar.setFocusable(true);
        pyVar.setInputType(2);
        pyVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        nrb.F(pyVar, pqb.k6, pqb.l6, pqb.p7, tyVar.J0);
        pyVar.setImeOptions(268435462);
        pyVar.setBackgroundDrawable(null);
        pyVar.l1 = gl.M(24.0f);
        pyVar.setPadding(gl.M(24.0f), gl.M(6.0f), 0, gl.M(6.0f));
        pyVar.addTextChangedListener(new qy(tyVar, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(pyVar, que.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        hdVar.a = gl.M(300.0f);
        alertDialog$Builder.j(sc6.M0(2131750298, null), new o(tyVar, pyVar, (byte) 15));
        alertDialog$Builder.g(sc6.M0(2131752562, null), new ag((byte) 29));
        hd[] hdVarArr = {hdVar};
        if (Q != null) {
            gl.V2(X, Q.getClassGuid());
        }
        hdVarArr[0].setOnDismissListener(new bf(pyVar, Q, X, (byte) 2));
        hdVarArr[0].setOnShowListener(new hg(pyVar, (byte) 1));
        hdVarArr[0].show();
        View c = hdVarArr[0].c(-1);
        viewArr[0] = c;
        c.setAlpha(0.6f);
        hdVarArr[0].k0 = false;
        pyVar.setSelection(pyVar.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - gl.M(48.0f)) {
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
