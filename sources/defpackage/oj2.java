package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public final class oj2 extends FrameLayout implements w6c {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final z6c d;
    public int e;

    public oj2(Context context, z6c z6cVar) {
        super(context);
        int i;
        this.d = z6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232459);
        Drawable background = frameLayout.getBackground();
        int i2 = d7c.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.x(frameLayout, background, i2, z6cVar, mode);
        addView(frameLayout, eff.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231252);
        imageView.setColorFilter(new PorterDuffColorFilter(a(d7c.pf), mode));
        imageView.setPadding(0, cn.M(2.0f), 0, 0);
        frameLayout.addView(imageView, eff.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, cn.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (d7c.h1(z6cVar)) {
            i = d7c.Bi;
        } else {
            i = d7c.qf;
        }
        f8c.X(textView, i, z6cVar);
        textView.setTypeface(cn.o());
        addView(textView, eff.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (d7c.h1(z6cVar)) {
            int i3 = d7c.xi;
            f8c.B(frameLayout, d7c.Z(0, a(i3)), f8c.M(i3), z6cVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        z6c z6cVar = this.d;
        if (z6cVar != null) {
            num = Integer.valueOf(z6cVar.h(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return d7c.v0(null, i, false);
    }

    public FrameLayout getBackgroundLayout() {
        return this.c;
    }

    public ImageView getImageView() {
        return this.b;
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(40.0f), 1073741824));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override
    public final void updateColors() {
        try {
            int a = a(d7c.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
