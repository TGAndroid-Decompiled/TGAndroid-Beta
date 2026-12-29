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
public final class vg2 extends FrameLayout implements rle {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final ule d;
    public int e;

    public vg2(Context context, ule uleVar) {
        super(context);
        int i;
        this.d = uleVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232459);
        Drawable background = frameLayout.getBackground();
        int i2 = yle.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ane.x(frameLayout, background, i2, uleVar, mode);
        addView(frameLayout, euh.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231252);
        imageView.setColorFilter(new PorterDuffColorFilter(a(yle.pf), mode));
        imageView.setPadding(0, nm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, euh.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, nm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (yle.h1(uleVar)) {
            i = yle.Bi;
        } else {
            i = yle.qf;
        }
        ane.X(textView, i, uleVar);
        textView.setTypeface(nm.o());
        addView(textView, euh.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (yle.h1(uleVar)) {
            int i3 = yle.xi;
            ane.B(frameLayout, yle.Z(0, a(i3)), ane.M(i3), uleVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        ule uleVar = this.d;
        if (uleVar != null) {
            num = Integer.valueOf(uleVar.h(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return yle.v0(null, i, false);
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
            int a = a(yle.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
