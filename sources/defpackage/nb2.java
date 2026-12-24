package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class nb2 extends wxb {
    public final tb2 E;
    public ValueAnimator x;
    public int y;

    public nb2(tb2 tb2Var, Context context, k0c k0cVar) {
        super(12, k0cVar, context);
        this.E = tb2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            tb2 tb2Var = this.E;
            if (tb2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < tb2Var.n.getChildCount(); i5++) {
                    View childAt = tb2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new un1(arrayList, height, (byte) 4));
                this.x.setInterpolator(a73.h);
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
            charSequence = bm.W2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            tb2 tb2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new fs4(p0c.j7, tb2.Z(tb2Var)), 0, indexOf, 33);
            }
            vkc[] vkcVarArr = (vkc[]) charSequence.getSpans(0, charSequence.length(), vkc.class);
            n7 n7Var = tb2Var.b;
            if (n7Var != null && n7Var.getText() != null) {
                str = tb2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < vkcVarArr.length; i++) {
                charSequence.setSpan(new r1((Object) this, str, (byte) 4), charSequence.getSpanStart(vkcVarArr[i]), charSequence.getSpanEnd(vkcVarArr[i]), 33);
                charSequence.removeSpan(vkcVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
