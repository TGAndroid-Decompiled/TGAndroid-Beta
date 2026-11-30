package defpackage;

import android.animation.AnimatorSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
public final class tb8 extends FrameLayout {
    public TextView a;
    public TextView b;
    public vb8 c;
    public AnimatorSet d;
    public wk7 e;

    public final void a(String str, int i, float f) {
        TextView textView = this.a;
        TextView textView2 = this.b;
        AnimatorSet animatorSet = this.d;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.d = null;
        }
        hl.r(this.e);
        textView2.setTag(null);
        textView.setText(str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase());
        if (f > 0.0f) {
            textView2.setText("+" + ((int) f));
        } else {
            textView2.setText(String.valueOf((int) f));
        }
        textView2.setAlpha(0.0f);
        textView.setAlpha(1.0f);
        vb8 vb8Var = this.c;
        vb8Var.h = i;
        vb8Var.n = (byte) 100;
        vb8Var.a((int) f, false);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(40.0f), 1073741824));
    }

    public void setSeekBarDelegate(ub8 ub8Var) {
        this.c.setDelegate(new rb8(this, ub8Var, (byte) 0));
    }

    @Override
    public void setTag(Object obj) {
        super.setTag(obj);
        this.c.setTag(obj);
    }
}
