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
public final class jh2 extends FrameLayout implements vxb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final yxb d;
    public int e;

    public jh2(Context context, yxb yxbVar) {
        super(context);
        int i;
        this.d = yxbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232454);
        Drawable background = frameLayout.getBackground();
        int i2 = cyb.rf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ezb.x(frameLayout, background, i2, yxbVar, mode);
        addView(frameLayout, h3f.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231249);
        imageView.setColorFilter(new PorterDuffColorFilter(a(cyb.pf), mode));
        imageView.setPadding(0, bm.M(2.0f), 0, 0);
        frameLayout.addView(imageView, h3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, bm.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (cyb.g1(yxbVar)) {
            i = cyb.za;
        } else {
            i = cyb.qf;
        }
        ezb.X(textView, i, yxbVar);
        textView.setTypeface(bm.o());
        addView(textView, h3f.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (cyb.g1(yxbVar)) {
            int i3 = cyb.ya;
            ezb.B(frameLayout, cyb.Y(0, a(i3)), ezb.M(i3), yxbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        yxb yxbVar = this.d;
        if (yxbVar != null) {
            num = Integer.valueOf(yxbVar.i(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return cyb.v0(null, i, false);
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
            int a = a(cyb.pf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
