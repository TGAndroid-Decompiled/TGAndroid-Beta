package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class db2 extends frb {
    public final jb2 E;
    public ValueAnimator x;
    public int y;

    public db2(jb2 jb2Var, Context context, rtb rtbVar) {
        super(12, rtbVar, context);
        this.E = jb2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            jb2 jb2Var = this.E;
            if (jb2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < jb2Var.n.getChildCount(); i5++) {
                    View childAt = jb2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new rn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(j63.h);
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
            charSequence = ol.T2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            jb2 jb2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new zq4(wtb.p7, jb2.Z(jb2Var)), 0, indexOf, 33);
            }
            ydc[] ydcVarArr = (ydc[]) charSequence.getSpans(0, charSequence.length(), ydc.class);
            l7 l7Var = jb2Var.b;
            if (l7Var != null && l7Var.getText() != null) {
                str = jb2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < ydcVarArr.length; i++) {
                charSequence.setSpan(new r1((Object) this, str, (byte) 4), charSequence.getSpanStart(ydcVarArr[i]), charSequence.getSpanEnd(ydcVarArr[i]), 33);
                charSequence.removeSpan(ydcVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
