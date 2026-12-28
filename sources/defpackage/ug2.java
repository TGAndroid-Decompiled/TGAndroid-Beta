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
public final class ug2 extends FrameLayout implements tie {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final wie d;
    public int e;

    public ug2(Context context, wie wieVar) {
        super(context);
        int i;
        this.d = wieVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232459);
        Drawable background = frameLayout.getBackground();
        int i2 = aje.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cke.x(frameLayout, background, i2, wieVar, mode);
        addView(frameLayout, nqh.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231252);
        imageView.setColorFilter(new PorterDuffColorFilter(a(aje.pf), mode));
        imageView.setPadding(0, nm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, nm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (aje.h1(wieVar)) {
            i = aje.Bi;
        } else {
            i = aje.qf;
        }
        cke.X(textView, i, wieVar);
        textView.setTypeface(nm.o());
        addView(textView, nqh.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (aje.h1(wieVar)) {
            int i3 = aje.xi;
            cke.B(frameLayout, aje.Z(0, a(i3)), cke.M(i3), wieVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        wie wieVar = this.d;
        if (wieVar != null) {
            num = Integer.valueOf(wieVar.h(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return aje.v0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(40.0f), 1073741824));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override
    public final void updateColors() {
        try {
            int a = a(aje.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
