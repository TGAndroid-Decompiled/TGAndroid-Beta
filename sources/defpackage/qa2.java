package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class qa2 extends nqb {
    public final wa2 E;
    public ValueAnimator x;
    public int y;

    public qa2(wa2 wa2Var, Context context, atb atbVar) {
        super(12, atbVar, context);
        this.E = wa2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            wa2 wa2Var = this.E;
            if (wa2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < wa2Var.n.getChildCount(); i5++) {
                    View childAt = wa2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new en1(arrayList, height, (byte) 4));
                this.x.setInterpolator(q53.h);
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
            charSequence = gl.T2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            wa2 wa2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new gq4(etb.p7, wa2.Z(wa2Var)), 0, indexOf, 33);
            }
            edc[] edcVarArr = (edc[]) charSequence.getSpans(0, charSequence.length(), edc.class);
            l7 l7Var = wa2Var.b;
            if (l7Var != null && l7Var.getText() != null) {
                str = wa2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < edcVarArr.length; i++) {
                charSequence.setSpan(new r1((Object) this, str, (byte) 4), charSequence.getSpanStart(edcVarArr[i]), charSequence.getSpanEnd(edcVarArr[i]), 33);
                charSequence.removeSpan(edcVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
