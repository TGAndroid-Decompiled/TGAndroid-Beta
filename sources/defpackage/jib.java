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
public final class jib extends FrameLayout {
    public final krd a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final ip e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final go r;

    public jib(Context context, krd krdVar) {
        super(context);
        int i;
        this.r = new go(this, 0L, 500L, d93.h);
        this.a = krdVar;
        Drawable e = w50.e(context, 2131232792);
        this.b = e;
        qsd.x(this, e, ord.b5, krdVar, PorterDuff.Mode.SRC_IN);
        this.c = w50.e(context, 2131232791);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        g19.w(textView, 1, 15.0f);
        qsd.X(textView, ord.A6, krdVar);
        addView(textView, tzg.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        ip ipVar = new ip(context, false, false, false);
        this.e = ipVar;
        ipVar.setTextSize(an.M(15.0f));
        qsd.U(ipVar, ord.t6, krdVar);
        if (qo6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ipVar.setGravity(i);
        addView(ipVar, tzg.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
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
        if (qo6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        float M2 = an.M(24.0f);
        float M3 = an.M(24.0f);
        float M4 = an.M(2.5f);
        if (qo6.a0) {
            M = (getWidth() - an.M(19.0f)) - M2;
        } else {
            M = an.M(19.0f);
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
            krd krdVar = this.a;
            if (krdVar != null) {
                paint = krdVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = ord.h0;
            }
            Paint paint2 = paint;
            if (!qo6.a0) {
                f2 = an.M(22.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight(), paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(48.0f), 1073741824));
    }
}
