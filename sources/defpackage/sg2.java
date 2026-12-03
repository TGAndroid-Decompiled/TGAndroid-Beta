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
public final class sg2 extends FrameLayout implements ptb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final stb d;
    public int e;

    public sg2(Context context, stb stbVar) {
        super(context);
        int i;
        this.d = stbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232452);
        Drawable background = frameLayout.getBackground();
        int i2 = wtb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.x(frameLayout, background, i2, stbVar, mode);
        addView(frameLayout, sye.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231249);
        imageView.setColorFilter(new PorterDuffColorFilter(a(wtb.vf), mode));
        imageView.setPadding(0, pl.M(2.0f), 0, 0);
        frameLayout.addView(imageView, sye.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, pl.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (wtb.g1(stbVar)) {
            i = wtb.Fa;
        } else {
            i = wtb.wf;
        }
        uub.X(textView, i, stbVar);
        textView.setTypeface(pl.o());
        addView(textView, sye.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (wtb.g1(stbVar)) {
            int i3 = wtb.Ea;
            uub.B(frameLayout, wtb.b0(0, a(i3)), uub.M(i3), stbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        stb stbVar = this.d;
        if (stbVar != null) {
            num = Integer.valueOf(stbVar.i(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return wtb.w0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(40.0f), 1073741824));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override
    public final void updateColors() {
        try {
            int a = a(wtb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
