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
public final class mi2 extends FrameLayout implements c6c {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final f6c d;
    public int e;

    public mi2(Context context, f6c f6cVar) {
        super(context);
        int i;
        this.d = f6cVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232458);
        Drawable background = frameLayout.getBackground();
        int i2 = j6c.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.x(frameLayout, background, i2, f6cVar, mode);
        addView(frameLayout, zdf.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231251);
        imageView.setColorFilter(new PorterDuffColorFilter(a(j6c.pf), mode));
        imageView.setPadding(0, cm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, zdf.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, cm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (j6c.g1(f6cVar)) {
            i = j6c.za;
        } else {
            i = j6c.qf;
        }
        m7c.X(textView, i, f6cVar);
        textView.setTypeface(cm.o());
        addView(textView, zdf.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (j6c.g1(f6cVar)) {
            int i3 = j6c.ya;
            m7c.B(frameLayout, j6c.Y(0, a(i3)), m7c.M(i3), f6cVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        f6c f6cVar = this.d;
        if (f6cVar != null) {
            num = Integer.valueOf(f6cVar.i(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return j6c.v0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(40.0f), 1073741824));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override
    public final void updateColors() {
        try {
            int a = a(j6c.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
