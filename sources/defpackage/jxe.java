package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
public final class jxe extends FrameLayout implements hrd {
    public final krd a;
    public final w0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final go f;
    public final Paint h;

    public jxe(Context context, CharSequence[] charSequenceArr, gue gueVar, krd krdVar) {
        super(context);
        int i;
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = krdVar;
        w0 w0Var = new w0(this, context, krdVar);
        this.b = w0Var;
        this.f = new go(new ixe(this, (byte) 0), 420L, d93.h);
        w0Var.setOrientation(0);
        w0Var.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        for (int i2 = 0; i2 < charSequenceArr.length; i2++) {
            TextView textView = new TextView(context);
            textView.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(6.0f));
            textView.setTypeface(an.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i2]);
            textView.setOnClickListener(new vf(this, gueVar, i2, (byte) 21));
            m6h.a(textView);
            w0 w0Var2 = this.b;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 3;
            }
            w0Var2.addView(textView, tzg.q(-2, -2, 0.0f, 19, i, 0, 0, 0));
            this.c[i2] = textView;
        }
        addView(this.b, tzg.e(-2, -2, 17));
        updateColors();
    }

    public final void a() {
        int i = 0;
        float f = this.f.f(false, this.d);
        while (true) {
            TextView[] textViewArr = this.c;
            if (i < textViewArr.length) {
                float l = Utilities.l(1.0f - Math.abs(f - i));
                TextView textView = textViewArr[i];
                int i2 = ord.t6;
                krd krdVar = this.a;
                textView.setTextColor(gr2.f(l, ord.u0(i2, krdVar), ord.u0(ord.xi, krdVar)));
                i++;
            } else {
                this.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ord.t6));
        hashSet.add(Integer.valueOf(ord.xi));
        hashSet.add(Integer.valueOf(ord.X5));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w0 w0Var;
        if (this.e && view == (w0Var = this.b)) {
            float O = an.O(1.67f);
            float O2 = an.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(ord.u0(ord.X5, this.a));
            RectF rectF = an.P;
            rectF.set(w0Var.getX(), w0Var.getY(), w0Var.getX() + w0Var.getWidth(), w0Var.getY() + w0Var.getHeight());
            canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), paint);
        }
        return super.drawChild(canvas, view, j);
    }

    public void setSelected(int i) {
        if (this.d == i) {
            return;
        }
        this.d = i;
        a();
    }

    @Override
    public final void updateColors() {
        ShapeDrawable Z;
        a();
        if (this.e) {
            Z = null;
        } else {
            Z = ord.Z(an.M(18.0f), ord.u0(ord.X5, this.a));
        }
        this.b.setBackground(Z);
    }
}
