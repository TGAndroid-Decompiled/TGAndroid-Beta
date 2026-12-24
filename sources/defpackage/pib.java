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
public final class pib extends FrameLayout {
    public final h8c a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final kp e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final io r;

    public pib(Context context, h8c h8cVar) {
        super(context);
        int i;
        this.r = new io(this, 0L, 500L, m93.h);
        this.a = h8cVar;
        Drawable e = y50.e(context, 2131232792);
        this.b = e;
        n9c.x(this, e, l8c.b5, h8cVar, PorterDuff.Mode.SRC_IN);
        this.c = y50.e(context, 2131232791);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        j19.w(textView, 1, 15.0f);
        n9c.X(textView, l8c.A6, h8cVar);
        addView(textView, mgf.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        kp kpVar = new kp(context, false, false, false);
        this.e = kpVar;
        kpVar.setTextSize(cn.M(15.0f));
        n9c.U(kpVar, l8c.t6, h8cVar);
        if (xo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        kpVar.setGravity(i);
        addView(kpVar, mgf.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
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
        if (xo6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        float M2 = cn.M(24.0f);
        float M3 = cn.M(24.0f);
        float M4 = cn.M(2.5f);
        if (xo6.a0) {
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
            h8c h8cVar = this.a;
            if (h8cVar != null) {
                paint = h8cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = l8c.h0;
            }
            Paint paint2 = paint;
            if (!xo6.a0) {
                f2 = cn.M(22.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xo6.a0) {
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
