package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class ld2 extends xod {
    public final qd2 H;
    public ValueAnimator x;
    public int y;

    public ld2(qd2 qd2Var, Context context, krd krdVar) {
        super(12, krdVar, context);
        this.H = qd2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            qd2 qd2Var = this.H;
            if (qd2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < qd2Var.n.getChildCount(); i5++) {
                    View childAt = qd2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new lp1(arrayList, height, (byte) 4));
                this.x.setInterpolator(d93.h);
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
            charSequence = an.X2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            qd2 qd2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new zw4(ord.j7, qd2.h0(qd2Var)), 0, indexOf, 33);
            }
            ice[] iceVarArr = (ice[]) charSequence.getSpans(0, charSequence.length(), ice.class);
            n7 n7Var = qd2Var.b;
            if (n7Var != null && n7Var.getText() != null) {
                str = qd2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < iceVarArr.length; i++) {
                charSequence.setSpan(new q1((Object) this, str, (byte) 4), charSequence.getSpanStart(iceVarArr[i]), charSequence.getSpanEnd(iceVarArr[i]), 33);
                charSequence.removeSpan(iceVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
