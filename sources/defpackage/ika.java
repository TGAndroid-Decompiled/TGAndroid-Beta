package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public class ika extends FrameLayout implements w6c {
    public int a;
    public final z6c b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final ag0 f;
    public final Paint h;

    public ika(Context context, z6c z6cVar) {
        super(context);
        int i;
        float f;
        float f2;
        this.h = new Paint(1);
        this.b = z6cVar;
        TextView textView = new TextView(context);
        this.d = textView;
        k09.w(textView, 1, 20.0f);
        if (uo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        int i2 = d7c.d5;
        f8c.X(textView, i2, z6cVar);
        boolean z = uo6.a0;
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
        addView(textView, eff.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ag0 ag0Var = new ag0(false);
        this.f = ag0Var;
        imageView.setImageDrawable(ag0Var);
        int u0 = d7c.u0(i2, z6cVar);
        this.a = u0;
        ag0Var.a(u0);
        ag0Var.b(d7c.u0(i2, z6cVar));
        ag0Var.k = 220.0f;
        addView(imageView, eff.d(24, 24.0f, (uo6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new uy8(this, (byte) 28));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = d7c.u0(d7c.X6, this.b);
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
        boolean z2 = uo6.a0;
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
        this.d.setLayoutParams(eff.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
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
                int u0 = d7c.u0(d7c.d5, this.b);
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
                rk4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
