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
public final class a4b extends FrameLayout {
    public final atb a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final hn e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final lm r;

    public a4b(Context context, atb atbVar) {
        super(context);
        int i;
        this.r = new lm(this, 0L, 500L, q53.h);
        this.a = atbVar;
        Drawable e = m00.e(context, 2131232780);
        this.b = e;
        cub.x(this, e, etb.h5, atbVar, PorterDuff.Mode.SRC_IN);
        this.c = m00.e(context, 2131232779);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        zo8.v(textView, 1, 15.0f);
        cub.X(textView, etb.G6, atbVar);
        addView(textView, vxe.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        hn hnVar = new hn(context, false, false, false);
        this.e = hnVar;
        hnVar.setTextSize(gl.M(15.0f));
        cub.U(hnVar, etb.z6, atbVar);
        if (ue6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        hnVar.setGravity(i);
        addView(hnVar, vxe.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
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
        if (ue6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        float M2 = gl.M(24.0f);
        float M3 = gl.M(24.0f);
        float M4 = gl.M(2.5f);
        if (ue6.a0) {
            M = (getWidth() - gl.M(19.0f)) - M2;
        } else {
            M = gl.M(19.0f);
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
            atb atbVar = this.a;
            if (atbVar != null) {
                paint = atbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = etb.j0;
            }
            Paint paint2 = paint;
            if (!ue6.a0) {
                f2 = gl.M(22.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ue6.a0) {
                i = gl.M(22.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight(), paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }
}
