package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class ib2 extends jge {
    public final nb2 H;
    public ValueAnimator x;
    public int y;

    public ib2(nb2 nb2Var, Context context, wie wieVar) {
        super(12, wieVar, context);
        this.H = nb2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            nb2 nb2Var = this.H;
            if (nb2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < nb2Var.n.getChildCount(); i5++) {
                    View childAt = nb2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new ao1(arrayList, height, (byte) 4));
                this.x.setInterpolator(h63.h);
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
            charSequence = nm.X2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            nb2 nb2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new at4(aje.j7, nb2.h0(nb2Var)), 0, indexOf, 33);
            }
            a3f[] a3fVarArr = (a3f[]) charSequence.getSpans(0, charSequence.length(), a3f.class);
            l7 l7Var = nb2Var.b;
            if (l7Var != null && l7Var.getText() != null) {
                str = nb2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < a3fVarArr.length; i++) {
                charSequence.setSpan(new q1((Object) this, str, (byte) 4), charSequence.getSpanStart(a3fVarArr[i]), charSequence.getSpanEnd(a3fVarArr[i]), 33);
                charSequence.removeSpan(a3fVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
