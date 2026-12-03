package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class eb2 extends grb {
    public final kb2 E;
    public ValueAnimator x;
    public int y;

    public eb2(kb2 kb2Var, Context context, stb stbVar) {
        super(12, stbVar, context);
        this.E = kb2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            kb2 kb2Var = this.E;
            if (kb2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < kb2Var.n.getChildCount(); i5++) {
                    View childAt = kb2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new sn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(k63.h);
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
            charSequence = pl.U2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            kb2 kb2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new br4(wtb.p7, kb2.Z(kb2Var)), 0, indexOf, 33);
            }
            zdc[] zdcVarArr = (zdc[]) charSequence.getSpans(0, charSequence.length(), zdc.class);
            l7 l7Var = kb2Var.b;
            if (l7Var != null && l7Var.getText() != null) {
                str = kb2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < zdcVarArr.length; i++) {
                charSequence.setSpan(new r1((Object) this, str, (byte) 4), charSequence.getSpanStart(zdcVarArr[i]), charSequence.getSpanEnd(zdcVarArr[i]), 33);
                charSequence.removeSpan(zdcVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
