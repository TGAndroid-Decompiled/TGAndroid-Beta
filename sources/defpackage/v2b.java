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
public final class v2b extends FrameLayout {
    public final trb a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final in e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final mm r;

    public v2b(Context context, trb trbVar) {
        super(context);
        int i;
        this.r = new mm(this, 0L, 500L, v43.h);
        this.a = trbVar;
        Drawable e = b00.e(context, 2131232779);
        this.b = e;
        vsb.x(this, e, xrb.h5, trbVar, PorterDuff.Mode.SRC_IN);
        this.c = b00.e(context, 2131232778);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        tn8.v(textView, 1, 15.0f);
        vsb.X(textView, xrb.G6, trbVar);
        addView(textView, rwe.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        in inVar = new in(context, false, false, false);
        this.e = inVar;
        inVar.setTextSize(hl.M(15.0f));
        vsb.U(inVar, xrb.z6, trbVar);
        if (xd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        inVar.setGravity(i);
        addView(inVar, rwe.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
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
        if (xd6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        float M2 = hl.M(24.0f);
        float M3 = hl.M(24.0f);
        float M4 = hl.M(2.5f);
        if (xd6.a0) {
            M = (getWidth() - hl.M(19.0f)) - M2;
        } else {
            M = hl.M(19.0f);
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
            trb trbVar = this.a;
            if (trbVar != null) {
                paint = trbVar.d("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = xrb.j0;
            }
            Paint paint2 = paint;
            if (!xd6.a0) {
                f2 = hl.M(22.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (xd6.a0) {
                i = hl.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight(), paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hl.M(48.0f), 1073741824));
    }
}
