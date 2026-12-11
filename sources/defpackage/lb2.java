package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;
public final class lb2 extends rtb {
    public final rb2 E;
    public ValueAnimator x;
    public int y;

    public lb2(rb2 rb2Var, Context context, ewb ewbVar) {
        super(12, ewbVar, context);
        this.E = rb2Var;
        this.y = -1;
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.y != -1) {
            rb2 rb2Var = this.E;
            if (rb2Var.n != null) {
                ArrayList arrayList = new ArrayList();
                boolean z2 = false;
                for (int i5 = 0; i5 < rb2Var.n.getChildCount(); i5++) {
                    View childAt = rb2Var.n.getChildAt(i5);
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
                ofFloat.addUpdateListener(new zn1(arrayList, height, (byte) 4));
                this.x.setInterpolator(r63.h);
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
            charSequence = am.V2(charSequence.toString());
            int indexOf = charSequence.toString().indexOf(10);
            rb2 rb2Var = this.E;
            if (indexOf >= 0) {
                charSequence.replace(indexOf, indexOf + 1, " ");
                charSequence.setSpan(new pr4(jwb.p7, rb2.a0(rb2Var)), 0, indexOf, 33);
            }
            dgc[] dgcVarArr = (dgc[]) charSequence.getSpans(0, charSequence.length(), dgc.class);
            n7 n7Var = rb2Var.b;
            if (n7Var != null && n7Var.getText() != null) {
                str = rb2Var.b.getText().toString();
            } else {
                str = "";
            }
            for (int i = 0; i < dgcVarArr.length; i++) {
                charSequence.setSpan(new r1((Object) this, str, (byte) 4), charSequence.getSpanStart(dgcVarArr[i]), charSequence.getSpanEnd(dgcVarArr[i]), 33);
                charSequence.removeSpan(dgcVarArr[i]);
            }
        }
        super.setText(charSequence);
    }
}
