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
public final class f7b extends FrameLayout {
    public final wie a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final vo e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final sn r;

    public f7b(Context context, wie wieVar) {
        super(context);
        int i;
        this.r = new sn(this, 0L, 500L, h63.h);
        this.a = wieVar;
        Drawable e = h50.e(context, 2131232792);
        this.b = e;
        cke.x(this, e, aje.b5, wieVar, PorterDuff.Mode.SRC_IN);
        this.c = h50.e(context, 2131232791);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        vs8.w(textView, 1, 15.0f);
        cke.X(textView, aje.A6, wieVar);
        addView(textView, nqh.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        vo voVar = new vo(context, false, false, false);
        this.e = voVar;
        voVar.setTextSize(nm.M(15.0f));
        cke.U(voVar, aje.t6, wieVar);
        if (ki6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        voVar.setGravity(i);
        addView(voVar, nqh.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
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
        if (ki6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        float M2 = nm.M(24.0f);
        float M3 = nm.M(24.0f);
        float M4 = nm.M(2.5f);
        if (ki6.a0) {
            M = (getWidth() - nm.M(19.0f)) - M2;
        } else {
            M = nm.M(19.0f);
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
            wie wieVar = this.a;
            if (wieVar != null) {
                paint = wieVar.c("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = aje.h0;
            }
            Paint paint2 = paint;
            if (!ki6.a0) {
                f2 = nm.M(22.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ki6.a0) {
                i = nm.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight(), paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }
}
