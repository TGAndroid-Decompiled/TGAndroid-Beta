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
public final class k7b extends FrameLayout {
    public final iwb a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final io e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final gn r;

    public k7b(Context context, iwb iwbVar) {
        super(context);
        int i;
        this.r = new gn(this, 0L, 500L, t63.h);
        this.a = iwbVar;
        Drawable e = k10.e(context, 2131232787);
        this.b = e;
        lxb.x(this, e, nwb.h5, iwbVar, PorterDuff.Mode.SRC_IN);
        this.c = k10.e(context, 2131232786);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        js8.v(textView, 1, 15.0f);
        lxb.X(textView, nwb.G6, iwbVar);
        addView(textView, k1f.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        io ioVar = new io(context, false, false, false);
        this.e = ioVar;
        ioVar.setTextSize(bm.M(15.0f));
        lxb.U(ioVar, nwb.z6, iwbVar);
        if (kh6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        ioVar.setGravity(i);
        addView(ioVar, k1f.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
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
        if (kh6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        float M2 = bm.M(24.0f);
        float M3 = bm.M(24.0f);
        float M4 = bm.M(2.5f);
        if (kh6.a0) {
            M = (getWidth() - bm.M(19.0f)) - M2;
        } else {
            M = bm.M(19.0f);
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
            iwb iwbVar = this.a;
            if (iwbVar != null) {
                paint = iwbVar.e("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = nwb.j0;
            }
            Paint paint2 = paint;
            if (!kh6.a0) {
                f2 = bm.M(22.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (kh6.a0) {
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
