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
public final class hj2 extends FrameLayout implements hrd {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final krd d;
    public int e;

    public hj2(Context context, krd krdVar) {
        super(context);
        int i;
        this.d = krdVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232459);
        Drawable background = frameLayout.getBackground();
        int i2 = ord.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        qsd.x(frameLayout, background, i2, krdVar, mode);
        addView(frameLayout, tzg.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231252);
        imageView.setColorFilter(new PorterDuffColorFilter(a(ord.pf), mode));
        imageView.setPadding(0, an.M(2.0f), 0, 0);
        frameLayout.addView(imageView, tzg.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, an.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (ord.h1(krdVar)) {
            i = ord.Bi;
        } else {
            i = ord.qf;
        }
        qsd.X(textView, i, krdVar);
        textView.setTypeface(an.o());
        addView(textView, tzg.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (ord.h1(krdVar)) {
            int i3 = ord.xi;
            qsd.B(frameLayout, ord.Z(0, a(i3)), qsd.M(i3), krdVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        krd krdVar = this.d;
        if (krdVar != null) {
            num = Integer.valueOf(krdVar.h(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return ord.v0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(40.0f), 1073741824));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override
    public final void updateColors() {
        try {
            int a = a(ord.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
