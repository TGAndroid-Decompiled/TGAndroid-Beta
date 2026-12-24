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
public final class jh2 extends FrameLayout implements h0c {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final k0c d;
    public int e;

    public jh2(Context context, k0c k0cVar) {
        super(context);
        int i;
        this.d = k0cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232458);
        Drawable background = frameLayout.getBackground();
        int i2 = p0c.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.x(frameLayout, background, i2, k0cVar, mode);
        addView(frameLayout, n6f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231251);
        imageView.setColorFilter(new PorterDuffColorFilter(a(p0c.pf), mode));
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, n6f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, bm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (p0c.g1(k0cVar)) {
            i = p0c.Bi;
        } else {
            i = p0c.qf;
        }
        r1c.X(textView, i, k0cVar);
        textView.setTypeface(bm.o());
        addView(textView, n6f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (p0c.g1(k0cVar)) {
            int i3 = p0c.xi;
            r1c.B(frameLayout, p0c.Z(0, a(i3)), r1c.M(i3), k0cVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        k0c k0cVar = this.d;
        if (k0cVar != null) {
            num = Integer.valueOf(k0cVar.h(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return p0c.v0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(40.0f), 1073741824));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override
    public final void updateColors() {
        try {
            int a = a(p0c.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
