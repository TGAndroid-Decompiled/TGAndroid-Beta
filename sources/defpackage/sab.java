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
public final class sab extends FrameLayout {
    public final k0c a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final jo e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final gn r;

    public sab(Context context, k0c k0cVar) {
        super(context);
        int i;
        this.r = new gn(this, 0L, 500L, a73.h);
        this.a = k0cVar;
        Drawable e = o40.e(context, 2131232791);
        this.b = e;
        r1c.x(this, e, p0c.b5, k0cVar, PorterDuff.Mode.SRC_IN);
        this.c = o40.e(context, 2131232790);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        vu8.w(textView, 1, 15.0f);
        r1c.X(textView, p0c.A6, k0cVar);
        addView(textView, o6f.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.e = joVar;
        joVar.setTextSize(bm.M(15.0f));
        r1c.U(joVar, p0c.t6, k0cVar);
        if (wi6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        joVar.setGravity(i);
        addView(joVar, o6f.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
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
        if (wi6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        float M2 = bm.M(24.0f);
        float M3 = bm.M(24.0f);
        float M4 = bm.M(2.5f);
        if (wi6.a0) {
            M = (getWidth() - bm.M(19.0f)) - M2;
        } else {
            M = bm.M(19.0f);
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
            k0c k0cVar = this.a;
            if (k0cVar != null) {
                paint = k0cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = p0c.h0;
            }
            Paint paint2 = paint;
            if (!wi6.a0) {
                f2 = bm.M(22.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (wi6.a0) {
                i = bm.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight(), paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }
}
