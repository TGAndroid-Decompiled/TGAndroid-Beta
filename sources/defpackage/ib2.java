package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class ib2 extends atb {
    public final ob2 E;
    public ValueAnimator x;
    public int y;

    public ib2(ob2 ob2Var, Context context, nvb nvbVar) {
        super(12, nvbVar, context);
        this.E = ob2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ob2 ob2Var = this.E;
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
                ofFloat.addUpdateListener(new xn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(n63.h);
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
            charSequence = ul.U2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ob2 ob2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new lr4(svb.p7, ob2.Z(ob2Var)), 0, indexOf, 33);
            }
            vfc[] vfcVarArr = (vfc[]) charSequence.getSpans(0, charSequence.length(), vfc.class);
            n7 n7Var = ob2Var.b;
            if (n7Var != null && n7Var.getText() != null) {
                str = ob2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < vfcVarArr.length; i++) {
                charSequence.setSpan(new r1((Object) this, str, (byte) 4), charSequence.getSpanStart(vfcVarArr[i]), charSequence.getSpanEnd(vfcVarArr[i]), 33);
                charSequence.removeSpan(vfcVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
