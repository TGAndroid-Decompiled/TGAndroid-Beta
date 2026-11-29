package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class sa2 extends job {
    public final ya2 E;
    public ValueAnimator x;
    public int y;

    public sa2(ya2 ya2Var, Context context, wqb wqbVar) {
        super(12, wqbVar, context);
        this.E = ya2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            ya2 ya2Var = this.E;
            if (ya2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < ya2Var.n.getChildCount(); i5++) {
                    View childAt = ya2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new qn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(r53.h);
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
            charSequence = hm.S2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            ya2 ya2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new kp4(brb.p7, ya2.Z(ya2Var)), 0, indexOf, 33);
            }
            bbc[] bbcVarArr = (bbc[]) charSequence.getSpans(0, charSequence.length(), bbc.class);
            l7 l7Var = ya2Var.b;
            if (l7Var != null && l7Var.getText() != null) {
                str = ya2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < bbcVarArr.length; i++) {
                charSequence.setSpan(new r1((Object) this, str, (byte) 4), charSequence.getSpanStart(bbcVarArr[i]), charSequence.getSpanEnd(bbcVarArr[i]), 33);
                charSequence.removeSpan(bbcVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
