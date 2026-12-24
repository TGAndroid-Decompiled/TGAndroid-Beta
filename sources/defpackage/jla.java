package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public class jla extends FrameLayout implements e8c {
    public int a;
    public final h8c b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final ag0 f;
    public final Paint h;

    public jla(Context context, h8c h8cVar) {
        super(context);
        int i;
        float f;
        float f2;
        this.h = new Paint(1);
        this.b = h8cVar;
        TextView textView = new TextView(context);
        this.d = textView;
        j19.w(textView, 1, 20.0f);
        if (xo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        int i2 = l8c.d5;
        n9c.X(textView, i2, h8cVar);
        boolean z = xo6.a0;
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
        addView(textView, mgf.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ag0 ag0Var = new ag0(false);
        this.f = ag0Var;
        imageView.setImageDrawable(ag0Var);
        int u0 = l8c.u0(i2, h8cVar);
        this.a = u0;
        ag0Var.a(u0);
        ag0Var.b(l8c.u0(i2, h8cVar));
        ag0Var.k = 220.0f;
        addView(imageView, mgf.d(24, 24.0f, (xo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new h29(this, (byte) 27));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = l8c.u0(l8c.X6, this.b);
        Paint paint = this.h;
        paint.setColor(u0);
        canvas.drawRect(0.0f, getHeight() - cn.i1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return cn.M(56.0f);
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
        boolean z2 = xo6.a0;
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
        this.d.setLayoutParams(mgf.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        ag0 ag0Var = this.f;
        if (ag0Var != null) {
            try {
                int u0 = l8c.u0(l8c.d5, this.b);
                if (u0 != this.a) {
                    this.a = u0;
                    ag0Var.a(u0);
                    ag0Var.b(u0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
