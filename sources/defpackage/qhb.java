package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
public final class qhb extends FrameLayout {
    public final z6c a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final kp e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final io r;

    public qhb(Context context, z6c z6cVar) {
        super(context);
        int i;
        this.r = new io(this, 0L, 500L, k93.h);
        this.a = z6cVar;
        Drawable e = y50.e(context, 2131232792);
        this.b = e;
        f8c.x(this, e, d7c.b5, z6cVar, PorterDuff.Mode.SRC_IN);
        this.c = y50.e(context, 2131232791);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        k09.w(textView, 1, 15.0f);
        f8c.X(textView, d7c.A6, z6cVar);
        addView(textView, eff.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        kp kpVar = new kp(context, false, false, false);
        this.e = kpVar;
        kpVar.setTextSize(cn.M(15.0f));
        f8c.U(kpVar, d7c.t6, z6cVar);
        if (uo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        kpVar.setGravity(i);
        addView(kpVar, eff.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        float f2;
        Paint paint;
        int i;
        super.onDraw(canvas);
        float f3 = this.r.f(false, this.n);
        if (uo6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        float M2 = cn.M(24.0f);
        float M3 = cn.M(24.0f);
        float M4 = cn.M(2.5f);
        if (uo6.a0) {
            M = (getWidth() - cn.M(19.0f)) - M2;
        } else {
            M = cn.M(19.0f);
        }
        int ceil = (int) Math.ceil(f3);
        while (true) {
            ceil--;
            f2 = 0.0f;
            if (ceil < 0) {
                break;
            }
            float i2 = Utilities.i(f3 - ceil, 1.0f, 0.0f);
            float f4 = (((ceil - 1) - (1.0f - i2)) * M4 * f) + M;
            float measuredHeight = (getMeasuredHeight() - M3) / 2.0f;
            int i3 = (int) f4;
            int i4 = (int) measuredHeight;
            int i5 = (int) (f4 + M2);
            int i6 = (int) (measuredHeight + M3);
            Drawable drawable = this.b;
            drawable.setBounds(i3, i4, i5, i6);
            int i7 = (int) (i2 * 255.0f);
            drawable.setAlpha(i7);
            drawable.draw(canvas);
            Drawable drawable2 = this.c;
            drawable2.setBounds(i3, i4, i5, i6);
            drawable2.setAlpha(i7);
            drawable2.draw(canvas);
        }
        if (this.h) {
            z6c z6cVar = this.a;
            if (z6cVar != null) {
                paint = z6cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = d7c.h0;
            }
            Paint paint2 = paint;
            if (!uo6.a0) {
                f2 = cn.M(22.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (uo6.a0) {
                i = cn.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight(), paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
    }
}
