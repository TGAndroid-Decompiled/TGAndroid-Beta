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
public final class t4b extends FrameLayout {
    public final stb a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final vn e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final um r;

    public t4b(Context context, stb stbVar) {
        super(context);
        int i;
        this.r = new um(this, 0L, 500L, k63.h);
        this.a = stbVar;
        Drawable e = a10.e(context, 2131232780);
        this.b = e;
        uub.x(this, e, wtb.h5, stbVar, PorterDuff.Mode.SRC_IN);
        this.c = a10.e(context, 2131232779);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        op8.v(textView, 1, 15.0f);
        uub.X(textView, wtb.G6, stbVar);
        addView(textView, sye.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        vn vnVar = new vn(context, false, false, false);
        this.e = vnVar;
        vnVar.setTextSize(pl.M(15.0f));
        uub.U(vnVar, wtb.z6, stbVar);
        if (qf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        vnVar.setGravity(i);
        addView(vnVar, sye.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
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
        if (qf6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        float M2 = pl.M(24.0f);
        float M3 = pl.M(24.0f);
        float M4 = pl.M(2.5f);
        if (qf6.a0) {
            M = (getWidth() - pl.M(19.0f)) - M2;
        } else {
            M = pl.M(19.0f);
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
            stb stbVar = this.a;
            if (stbVar != null) {
                paint = stbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = wtb.j0;
            }
            Paint paint2 = paint;
            if (!qf6.a0) {
                f2 = pl.M(22.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qf6.a0) {
                i = pl.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight(), paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
    }
}
