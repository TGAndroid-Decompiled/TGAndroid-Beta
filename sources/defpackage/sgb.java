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
public final class sgb extends FrameLayout {
    public final f6c a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final ko e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final hn r;

    public sgb(Context context, f6c f6cVar) {
        super(context);
        int i;
        this.r = new hn(this, 0L, 500L, i83.h);
        this.a = f6cVar;
        Drawable e = y40.e(context, 2131232791);
        this.b = e;
        m7c.x(this, e, j6c.b5, f6cVar, PorterDuff.Mode.SRC_IN);
        this.c = y40.e(context, 2131232790);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        wz8.w(textView, 1, 15.0f);
        m7c.X(textView, j6c.A6, f6cVar);
        addView(textView, zdf.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        ko koVar = new ko(context, false, false, false);
        this.e = koVar;
        koVar.setTextSize(cm.M(15.0f));
        m7c.U(koVar, j6c.t6, f6cVar);
        if (on6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        koVar.setGravity(i);
        addView(koVar, zdf.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float M;
        float f2;
        Paint paint;
        int i;
        super.onDraw(canvas);
        float e = this.r.e(false, this.n);
        if (on6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        float M2 = cm.M(24.0f);
        float M3 = cm.M(24.0f);
        float M4 = cm.M(2.5f);
        if (on6.a0) {
            M = (getWidth() - cm.M(19.0f)) - M2;
        } else {
            M = cm.M(19.0f);
        }
        int ceil = (int) Math.ceil(e);
        while (true) {
            ceil--;
            f2 = 0.0f;
            if (ceil < 0) {
                break;
            }
            float i2 = Utilities.i(e - ceil, 1.0f, 0.0f);
            float f3 = (((ceil - 1) - (1.0f - i2)) * M4 * f) + M;
            float measuredHeight = (getMeasuredHeight() - M3) / 2.0f;
            int i3 = (int) f3;
            int i4 = (int) measuredHeight;
            int i5 = (int) (f3 + M2);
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
            f6c f6cVar = this.a;
            if (f6cVar != null) {
                paint = f6cVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = j6c.h0;
            }
            Paint paint2 = paint;
            if (!on6.a0) {
                f2 = cm.M(22.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight(), paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(48.0f), 1073741824));
    }
}
