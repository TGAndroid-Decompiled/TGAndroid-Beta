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
public final class kf2 extends FrameLayout implements hqb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final kqb d;
    public int e;

    public kf2(Context context, kqb kqbVar) {
        super(context);
        int i;
        this.d = kqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232452);
        Drawable background = frameLayout.getBackground();
        int i2 = pqb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.x(frameLayout, background, i2, kqbVar, mode);
        addView(frameLayout, que.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231249);
        imageView.setColorFilter(new PorterDuffColorFilter(a(pqb.vf), mode));
        imageView.setPadding(0, gl.M(2.0f), 0, 0);
        frameLayout.addView(imageView, que.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, gl.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (pqb.g1(kqbVar)) {
            i = pqb.Fa;
        } else {
            i = pqb.wf;
        }
        nrb.X(textView, i, kqbVar);
        textView.setTypeface(gl.o());
        addView(textView, que.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (pqb.g1(kqbVar)) {
            int i3 = pqb.Ea;
            nrb.B(frameLayout, pqb.b0(0, a(i3)), nrb.M(i3), kqbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        kqb kqbVar = this.d;
        if (kqbVar != null) {
            num = Integer.valueOf(kqbVar.h(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return pqb.w0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(40.0f), 1073741824));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override
    public final void updateColors() {
        try {
            int a = a(pqb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
