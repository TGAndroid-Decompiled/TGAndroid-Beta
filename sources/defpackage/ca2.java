package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class ca2 extends hse {
    public final ga2 H;
    public ValueAnimator x;
    public int y;

    public ca2(ga2 ga2Var, Context context, wue wueVar) {
        super(12, wueVar, context);
        this.H = ga2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ga2 ga2Var = this.H;
            if (ga2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ga2Var.n.getChildCount(); i5++) {
                    View childAt = ga2Var.n.getChildAt(i5);
                    if (z2) {
                        arrayList.add(childAt);
                    } else if (childAt == this) {
                        z2 = true;
                    }
                }
                float height = this.y - getHeight();
                ValueAnimator valueAnimator = this.x;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.x = ofFloat;
                ofFloat.addUpdateListener(new gn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(t43.h);
                this.x.setDuration(350L);
                this.x.start();
            }
        }
        this.y = getHeight();
    }

    @Override
    public final void setText(CharSequence charSequence) {
        String str;
        if (charSequence != 0) {
            charSequence = pm.X2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ga2 ga2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new nq4(ave.j7, ga2.e0(ga2Var)), 0, indexOf, 33);
            }
            xef[] xefVarArr = (xef[]) charSequence.getSpans(0, charSequence.length(), xef.class);
            n7 n7Var = ga2Var.b;
            if (n7Var != null && n7Var.getText() != null) {
                str = ga2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < xefVarArr.length; i++) {
                charSequence.setSpan(new q1((Object) this, str, (byte) 4), charSequence.getSpanStart(xefVarArr[i]), charSequence.getSpanEnd(xefVarArr[i]), 33);
                charSequence.removeSpan(xefVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
