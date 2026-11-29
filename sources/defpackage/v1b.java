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
public final class v1b extends FrameLayout {
    public final wqb a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final jo e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final mn r;

    public v1b(Context context, wqb wqbVar) {
        super(context);
        int i;
        this.r = new mn(this, 0L, 500L, r53.h);
        this.a = wqbVar;
        Drawable e = b10.e(context, 2131232777);
        this.b = e;
        asb.x(this, e, brb.h5, wqbVar, PorterDuff.Mode.SRC_IN);
        this.c = b10.e(context, 2131232776);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        um8.v(textView, 1, 15.0f);
        asb.X(textView, brb.G6, wqbVar);
        addView(textView, dve.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.e = joVar;
        joVar.setTextSize(hm.L(15.0f));
        asb.U(joVar, brb.z6, wqbVar);
        if (nd6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        joVar.setGravity(i);
        addView(joVar, dve.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float f;
        float L;
        float f2;
        Paint paint;
        int i;
        super.onDraw(canvas);
        float e = this.r.e(false, this.n);
        if (nd6.a0) {
            f = -1.0f;
        } else {
            f = 1.0f;
        }
        float L2 = hm.L(24.0f);
        float L3 = hm.L(24.0f);
        float L4 = hm.L(2.5f);
        if (nd6.a0) {
            L = (getWidth() - hm.L(19.0f)) - L2;
        } else {
            L = hm.L(19.0f);
        }
        int ceil = (int) Math.ceil(e);
        while (true) {
            ceil--;
            f2 = 0.0f;
            if (ceil < 0) {
                break;
            }
            float i2 = Utilities.i(e - ceil, 1.0f, 0.0f);
            float f3 = (((ceil - 1) - (1.0f - i2)) * L4 * f) + L;
            float measuredHeight = (getMeasuredHeight() - L3) / 2.0f;
            int i3 = (int) f3;
            int i4 = (int) measuredHeight;
            int i5 = (int) (f3 + L2);
            int i6 = (int) (measuredHeight + L3);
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
            wqb wqbVar = this.a;
            if (wqbVar != null) {
                paint = wqbVar.d("paintDivider");
            } else {
                paint = null;
            }
            if (paint == null) {
                paint = brb.j0;
            }
            Paint paint2 = paint;
            if (!nd6.a0) {
                f2 = hm.L(22.0f);
            }
            float measuredHeight2 = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (nd6.a0) {
                i = hm.L(22.0f);
            } else {
                i = 0;
            }
            canvas.drawRect(f2, measuredHeight2, measuredWidth - i, getMeasuredHeight(), paint2);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(48.0f), 1073741824));
    }
}
