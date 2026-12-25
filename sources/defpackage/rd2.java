package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class rd2 extends m4c {
    public final xd2 H;
    public ValueAnimator x;
    public int y;

    public rd2(xd2 xd2Var, Context context, z6c z6cVar) {
        super(12, z6cVar, context);
        this.H = xd2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            xd2 xd2Var = this.H;
            if (xd2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < xd2Var.n.getChildCount(); i5++) {
                    View childAt = xd2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new pp1(arrayList, height, (byte) 4));
                this.x.setInterpolator(k93.h);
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
            charSequence = cn.W2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            xd2 xd2Var = this.H;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new dx4(d7c.j7, xd2.g0(xd2Var)), 0, indexOf, 33);
            }
            vrc[] vrcVarArr = (vrc[]) charSequence.getSpans(0, charSequence.length(), vrc.class);
            n7 n7Var = xd2Var.b;
            if (n7Var != null && n7Var.getText() != null) {
                str = xd2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < vrcVarArr.length; i++) {
                charSequence.setSpan(new q1((Object) this, str, (byte) 4), charSequence.getSpanStart(vrcVarArr[i]), charSequence.getSpanEnd(vrcVarArr[i]), 33);
                charSequence.removeSpan(vrcVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
