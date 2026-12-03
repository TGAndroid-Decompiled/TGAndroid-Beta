package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class md8 extends FrameLayout {
    public TextView a;
    public TextView b;
    public od8 c;
    public AnimatorSet d;
    public y87 e;

    public final void a(String str, int i, float f) {
        TextView textView = this.a;
        TextView textView2 = this.b;
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d = null;
        }
        ol.r(this.e);
        textView2.setTag(null);
        textView.setText(str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase());
        if (f > 0.0f) {
            textView2.setText("+" + ((int) f));
        } else {
            textView2.setText(String.valueOf((int) f));
        }
        textView2.setAlpha(0.0f);
        textView.setAlpha(1.0f);
        od8 od8Var = this.c;
        od8Var.h = i;
        od8Var.n = (byte) 100;
        od8Var.a((int) f, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(40.0f), 1073741824));
    }

    public void setSeekBarDelegate(nd8 nd8Var) {
        this.c.setDelegate(new ld8(this, nd8Var, (byte) 0));
    }

    @Override
    public void setTag(Object obj) {
        super.setTag(obj);
        this.c.setTag(obj);
    }
}
