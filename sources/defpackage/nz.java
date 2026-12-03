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
public final class nz extends t5b {
    public final tz n0;

    public nz(tz tzVar, Context context, stb stbVar) {
        super(context, stbVar);
        this.n0 = tzVar;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        tz tzVar = this.n0;
        Context context = tzVar.getContext();
        Activity X = pl.X(context);
        e Q = LaunchActivity.Q();
        if (X != null) {
            X.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tzVar.H0, context);
        String M0 = qf6.M0(2131750296, null);
        qd qdVar = alertDialog$Builder.a;
        qdVar.S = M0;
        qdVar.U = qf6.a0(null, null, 2131750295, Integer.valueOf(tzVar.c2.d.gifts_per_round));
        pz pzVar = new pz(context, tzVar.H0, a10.e(context, 2131232779));
        pzVar.setTextSize(1, 18.0f);
        uub.X(pzVar, wtb.j5, tzVar.H0);
        uub.l(pzVar, 34, wtb.Oi, tzVar.H0);
        pzVar.setHintText(qf6.M0(2131750294, null));
        pzVar.setFocusable(true);
        pzVar.setInputType(2);
        pzVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        uub.F(pzVar, wtb.k6, wtb.l6, wtb.p7, tzVar.H0);
        pzVar.setImeOptions(268435462);
        pzVar.setBackgroundDrawable(null);
        pzVar.l1 = pl.M(24.0f);
        pzVar.setPadding(pl.M(24.0f), pl.M(6.0f), 0, pl.M(6.0f));
        pzVar.addTextChangedListener(new qz(tzVar, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(pzVar, sye.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        qdVar.a = pl.M(300.0f);
        alertDialog$Builder.j(qf6.M0(2131750298, null), new o(tzVar, pzVar, (byte) 15));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new jg((byte) 29));
        qd[] qdVarArr = {qdVar};
        if (Q != null) {
            pl.W2(X, Q.getClassGuid());
        }
        qdVarArr[0].setOnDismissListener(new lf(pzVar, Q, X, (byte) 2));
        qdVarArr[0].setOnShowListener(new qg(pzVar, (byte) 1));
        qdVarArr[0].show();
        View c = qdVarArr[0].c(-1);
        viewArr[0] = c;
        c.setAlpha(0.6f);
        qdVarArr[0].k0 = false;
        pzVar.setSelection(pzVar.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - pl.M(48.0f)) {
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
