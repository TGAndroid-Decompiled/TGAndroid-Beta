package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class jb2 extends fje {
    public final ob2 H;
    public ValueAnimator x;
    public int y;

    public jb2(ob2 ob2Var, Context context, ule uleVar) {
        super(12, uleVar, context);
        this.H = ob2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ob2 ob2Var = this.H;
            if (ob2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ob2Var.n.getChildCount(); i5++) {
                    View childAt = ob2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new bo1(arrayList, height, (byte) 4));
                this.x.setInterpolator(i63.h);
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
            ob2 ob2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new bt4(yle.j7, ob2.h0(ob2Var)), 0, indexOf, 33);
            }
            s6f[] s6fVarArr = (s6f[]) charSequence.getSpans(0, charSequence.length(), s6f.class);
            l7 l7Var = ob2Var.b;
            if (l7Var != null && l7Var.getText() != null) {
                str = ob2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < s6fVarArr.length; i++) {
                charSequence.setSpan(new q1((Object) this, str, (byte) 4), charSequence.getSpanStart(s6fVarArr[i]), charSequence.getSpanEnd(s6fVarArr[i]), 33);
                charSequence.removeSpan(s6fVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
