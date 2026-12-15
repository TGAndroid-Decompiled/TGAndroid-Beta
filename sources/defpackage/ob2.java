package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class ob2 extends fvb {
    public final ub2 E;
    public ValueAnimator x;
    public int y;

    public ob2(ub2 ub2Var, Context context, rxb rxbVar) {
        super(12, rxbVar, context);
        this.E = ub2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ub2 ub2Var = this.E;
            if (ub2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ub2Var.n.getChildCount(); i5++) {
                    View childAt = ub2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new yn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(f73.h);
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
            charSequence = bm.V2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ub2 ub2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new cs4(vxb.j7, ub2.a0(ub2Var)), 0, indexOf, 33);
            }
            whc[] whcVarArr = (whc[]) charSequence.getSpans(0, charSequence.length(), whc.class);
            n7 n7Var = ub2Var.b;
            if (n7Var != null && n7Var.getText() != null) {
                str = ub2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < whcVarArr.length; i++) {
                charSequence.setSpan(new r1((Object) this, str, (byte) 4), charSequence.getSpanStart(whcVarArr[i]), charSequence.getSpanEnd(whcVarArr[i]), 33);
                charSequence.removeSpan(whcVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
