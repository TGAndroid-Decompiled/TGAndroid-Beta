package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public class uaa extends FrameLayout implements fwb {
    public int a;
    public final iwb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final oe0 f;
    public final Paint h;

    public uaa(Context context, iwb iwbVar) {
        super(context);
        int i;
        float f;
        float f2;
        this.h = new Paint(1);
        this.b = iwbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        js8.v(textView, 1, 20.0f);
        if (kh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        int i2 = nwb.j5;
        lxb.X(textView, i2, iwbVar);
        boolean z = kh6.a0;
        if (z) {
            f = 16.0f;
        } else {
            f = 53.0f;
        }
        if (z) {
            f2 = 53.0f;
        } else {
            f2 = 16.0f;
        }
        addView(textView, k1f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        oe0 oe0Var = new oe0(false);
        this.f = oe0Var;
        imageView.setImageDrawable(oe0Var);
        int w0 = nwb.w0(i2, iwbVar);
        this.a = w0;
        oe0Var.a(w0);
        oe0Var.b(nwb.w0(i2, iwbVar));
        oe0Var.k = 220.0f;
        addView(imageView, k1f.d(24, 24.0f, (kh6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new zt8(this, (byte) 24));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int w0 = nwb.w0(nwb.d7, this.b);
        Paint paint = this.h;
        paint.setColor(w0);
        canvas.drawRect(0.0f, getHeight() - bm.h1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return bm.M(56.0f);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(getHeaderHeight(), 1073741824));
    }

    public void setBackImage(int i) {
        this.c.setImageResource(i);
    }

    public void setCloseImageVisible(boolean z) {
        int i;
        float f;
        float f2;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        this.c.setVisibility(i);
        boolean z2 = kh6.a0;
        if (!z2 && z) {
            f = 53.0f;
        } else {
            f = 22.0f;
        }
        if (z2 && z) {
            f2 = 53.0f;
        } else {
            f2 = 22.0f;
        }
        this.d.setLayoutParams(k1f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        oe0 oe0Var = this.f;
        if (oe0Var != null) {
            try {
                int w0 = nwb.w0(nwb.j5, this.b);
                if (w0 != this.a) {
                    this.a = w0;
                    oe0Var.a(w0);
                    oe0Var.b(w0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                mf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
