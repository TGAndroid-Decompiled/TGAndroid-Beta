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
public final class eg2 extends FrameLayout implements vsb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final ysb d;
    public int e;

    public eg2(Context context, ysb ysbVar) {
        super(context);
        int i;
        this.d = ysbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232452);
        Drawable background = frameLayout.getBackground();
        int i2 = ctb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        aub.x(frameLayout, background, i2, ysbVar, mode);
        addView(frameLayout, uxe.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231249);
        imageView.setColorFilter(new PorterDuffColorFilter(a(ctb.vf), mode));
        imageView.setPadding(0, gl.M(2.0f), 0, 0);
        frameLayout.addView(imageView, uxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, gl.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (ctb.g1(ysbVar)) {
            i = ctb.Fa;
        } else {
            i = ctb.wf;
        }
        aub.X(textView, i, ysbVar);
        textView.setTypeface(gl.o());
        addView(textView, uxe.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (ctb.g1(ysbVar)) {
            int i3 = ctb.Ea;
            aub.B(frameLayout, ctb.b0(0, a(i3)), aub.M(i3), ysbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        ysb ysbVar = this.d;
        if (ysbVar != null) {
            num = Integer.valueOf(ysbVar.i(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return ctb.w0(null, i, false);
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
            int a = a(ctb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
