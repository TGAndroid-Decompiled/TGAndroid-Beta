package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public class sda extends FrameLayout implements h0c {
    public int a;
    public final k0c b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final pe0 f;
    public final Paint h;

    public sda(Context context, k0c k0cVar) {
        super(context);
        int i;
        float f;
        float f2;
        this.h = new Paint(1);
        this.b = k0cVar;
        TextView textView = new TextView(context);
        this.d = textView;
        vu8.w(textView, 1, 20.0f);
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        int i2 = p0c.d5;
        r1c.X(textView, i2, k0cVar);
        boolean z = wi6.a0;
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
        addView(textView, o6f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        pe0 pe0Var = new pe0(false);
        this.f = pe0Var;
        imageView.setImageDrawable(pe0Var);
        int u0 = p0c.u0(i2, k0cVar);
        this.a = u0;
        pe0Var.a(u0);
        pe0Var.b(p0c.u0(i2, k0cVar));
        pe0Var.k = 220.0f;
        addView(imageView, o6f.d(24, 24.0f, (wi6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new aw8(this, (byte) 26));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = p0c.u0(p0c.X6, this.b);
        Paint paint = this.h;
        paint.setColor(u0);
        canvas.drawRect(0.0f, getHeight() - bm.i1(), getWidth(), getHeight(), paint);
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
        boolean z2 = wi6.a0;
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
        this.d.setLayoutParams(o6f.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        pe0 pe0Var = this.f;
        if (pe0Var != null) {
            try {
                int u0 = p0c.u0(p0c.d5, this.b);
                if (u0 != this.a) {
                    this.a = u0;
                    pe0Var.a(u0);
                    pe0Var.b(u0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
