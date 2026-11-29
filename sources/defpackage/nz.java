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
public final class nz extends v2b {
    public final tz n0;

    public nz(tz tzVar, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.n0 = tzVar;
    }

    @Override
    public final boolean d(float f) {
        if (getProgress() <= 0.99d && f <= getMeasuredWidth() * 0.9f) {
            return false;
        }
        tz tzVar = this.n0;
        Context context = tzVar.getContext();
        Activity W = hm.W(context);
        e Q = LaunchActivity.Q();
        if (W != null) {
            W.getCurrentFocus();
        }
        View[] viewArr = new View[1];
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, tzVar.J0, context);
        String M0 = nd6.M0(2131750272, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.a0(null, null, 2131750271, Integer.valueOf(tzVar.g2.d.gifts_per_round));
        pz pzVar = new pz(context, tzVar.J0, b10.e(context, 2131232776));
        pzVar.setTextSize(1, 18.0f);
        asb.X(pzVar, brb.j5, tzVar.J0);
        asb.l(pzVar, 34, brb.Oi, tzVar.J0);
        pzVar.setHintText(nd6.M0(2131750270, null));
        pzVar.setFocusable(true);
        pzVar.setInputType(2);
        pzVar.setFilters(new InputFilter[]{new InputFilter.LengthFilter(9)});
        asb.F(pzVar, brb.k6, brb.l6, brb.p7, tzVar.J0);
        pzVar.setImeOptions(268435462);
        pzVar.setBackgroundDrawable(null);
        pzVar.l1 = hm.L(24.0f);
        pzVar.setPadding(hm.L(24.0f), hm.L(6.0f), 0, hm.L(6.0f));
        pzVar.addTextChangedListener(new qz(tzVar, viewArr, (byte) 0));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.addView(pzVar, dve.k(24.0f, 0.0f, 24.0f, 10.0f, -1, -2));
        alertDialog$Builder.b();
        alertDialog$Builder.n(linearLayout);
        ieVar.a = hm.L(300.0f);
        alertDialog$Builder.j(nd6.M0(2131750274, null), new o(tzVar, pzVar, (byte) 15));
        alertDialog$Builder.g(nd6.M0(2131752538, null), new bh((byte) 29));
        ie[] ieVarArr = {ieVar};
        if (Q != null) {
            hm.U2(W, Q.getClassGuid());
        }
        ieVarArr[0].setOnDismissListener(new dg(pzVar, Q, W, (byte) 2));
        ieVarArr[0].setOnShowListener(new ih(pzVar, (byte) 1));
        ieVarArr[0].show();
        View c = ieVarArr[0].c(-1);
        viewArr[0] = c;
        c.setAlpha(0.6f);
        ieVarArr[0].k0 = false;
        pzVar.setSelection(pzVar.getText().length());
        return true;
    }

    @Override
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0 && motionEvent.getY() > getMeasuredHeight() - hm.L(48.0f)) {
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
