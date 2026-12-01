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
public final class eg2 extends FrameLayout implements xsb {
    public final TextView a;
    public final ImageView b;
    public final FrameLayout c;
    public final atb d;
    public int e;

    public eg2(Context context, atb atbVar) {
        super(context);
        int i;
        this.d = atbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.setBackgroundResource(2131232452);
        Drawable background = frameLayout.getBackground();
        int i2 = etb.xf;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.x(frameLayout, background, i2, atbVar, mode);
        addView(frameLayout, vxe.d(-1, 27.0f, 51, 0.0f, 7.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.b = imageView;
        imageView.setImageResource(2131231249);
        imageView.setColorFilter(new PorterDuffColorFilter(a(etb.vf), mode));
        imageView.setPadding(0, gl.M(2.0f), 0, 0);
        frameLayout.addView(imageView, vxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 10.0f, 0.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setPadding(0, 0, 0, gl.M(1.0f));
        textView.setTextSize(1, 14.0f);
        if (etb.g1(atbVar)) {
            i = etb.Fa;
        } else {
            i = etb.wf;
        }
        cub.X(textView, i, atbVar);
        textView.setTypeface(gl.o());
        addView(textView, vxe.d(-2, -2.0f, 17, 32.0f, 0.0f, 32.0f, 0.0f));
        if (etb.g1(atbVar)) {
            int i3 = etb.Ea;
            cub.B(frameLayout, etb.b0(0, a(i3)), cub.M(i3), atbVar);
            imageView.setVisibility(8);
        }
    }

    public final int a(int i) {
        Integer num;
        atb atbVar = this.d;
        if (atbVar != null) {
            num = Integer.valueOf(atbVar.i(i));
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return etb.w0(null, i, false);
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
            int a = a(etb.vf);
            ImageView imageView = this.b;
            if (imageView != null && a != this.e) {
                this.e = a;
                imageView.setColorFilter(new PorterDuffColorFilter(a, PorterDuff.Mode.MULTIPLY));
            }
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
