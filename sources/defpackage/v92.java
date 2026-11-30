package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class v92 extends xnb {
    public final ba2 E;
    public ValueAnimator x;
    public int y;

    public v92(ba2 ba2Var, Context context, kqb kqbVar) {
        super(12, kqbVar, context);
        this.E = ba2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ba2 ba2Var = this.E;
            if (ba2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ba2Var.n.getChildCount(); i5++) {
                    View childAt = ba2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new sm1(arrayList, height, (byte) 4));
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
            charSequence = gl.T2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ba2 ba2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new fp4(pqb.p7, ba2.X(ba2Var)), 0, indexOf, 33);
            }
            qac[] qacVarArr = (qac[]) charSequence.getSpans(0, charSequence.length(), qac.class);
            l7 l7Var = ba2Var.b;
            if (l7Var != null && l7Var.getText() != null) {
                str = ba2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < qacVarArr.length; i++) {
                charSequence.setSpan(new r1((Object) this, str, (byte) 4), charSequence.getSpanStart(qacVarArr[i]), charSequence.getSpanEnd(qacVarArr[i]), 33);
                charSequence.removeSpan(qacVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
