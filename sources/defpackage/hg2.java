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
public final class hg2 extends FrameLayout implements tqb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final wqb d;
    public int e;

    public hg2(Context context, wqb wqbVar) {
        super(context);
        int i;
        this.d = wqbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232450);
        Drawable background = frameLayout.getBackground();
        int i2 = brb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.x(frameLayout, background, i2, wqbVar, mode);
        addView(frameLayout, dve.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231247);
        imageView.setColorFilter(new PorterDuffColorFilter(a(brb.vf), mode));
        imageView.setPadding(0, hm.L(2.0f), 0, 0);
        frameLayout.addView(imageView, dve.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, hm.L(1.0f));
        textView.setTextSize(1, 14.0f);
        if (brb.g1(wqbVar)) {
            i = brb.Fa;
        } else {
            i = brb.wf;
        }
        asb.X(textView, i, wqbVar);
        textView.setTypeface(hm.o());
        addView(textView, dve.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (brb.g1(wqbVar)) {
            int i3 = brb.Ea;
            asb.B(frameLayout, brb.b0(0, a(i3)), asb.M(i3), wqbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        wqb wqbVar = this.d;
        if (wqbVar != null) {
            num = Integer.valueOf(wqbVar.h(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return brb.w0(null, i, false);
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
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(40.0f), 1073741824));
    }

    public void setText(String str) {
        this.a.setText(str);
    }

    @Override
    public final void updateColors() {
        try {
            int a = a(brb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
