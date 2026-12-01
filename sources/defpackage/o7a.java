package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
public class o7a extends FrameLayout implements ssb {
    public int a;
    public final vsb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final qd0 f;
    public final Paint h;

    public o7a(Context context, vsb vsbVar) {
        super(context);
        int i;
        float f;
        float f2;
        this.h = new Paint(1);
        this.b = vsbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        vo8.v(textView, 1, 20.0f);
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i);
        int i2 = zsb.j5;
        xtb.X(textView, i2, vsbVar);
        boolean z = ue6.a0;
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
        addView(textView, rxe.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        qd0 qd0Var = new qd0(false);
        this.f = qd0Var;
        imageView.setImageDrawable(qd0Var);
        int v0 = zsb.v0(i2, vsbVar);
        this.a = v0;
        qd0Var.a(v0);
        qd0Var.b(zsb.v0(i2, vsbVar));
        qd0Var.k = 220.0f;
        addView(imageView, rxe.d(24, 24.0f, (ue6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new ds8(this, (byte) 21));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int v0 = zsb.v0(zsb.d7, this.b);
        Paint paint = this.h;
        paint.setColor(v0);
        canvas.drawRect(0.0f, getHeight() - gl.f1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return gl.M(56.0f);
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
        boolean z2 = ue6.a0;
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
        this.d.setLayoutParams(rxe.d(-1, -2.0f, 23, f, 0.0f, f2, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override
    public final void updateColors() {
        qd0 qd0Var = this.f;
        if (qd0Var != null) {
            try {
                int v0 = zsb.v0(zsb.j5, this.b);
                if (v0 != this.a) {
                    this.a = v0;
                    qd0Var.a(v0);
                    qd0Var.b(v0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
