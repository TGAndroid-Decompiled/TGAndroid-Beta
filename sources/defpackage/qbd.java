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
public final class qbd extends FrameLayout implements c6c {
    public final f6c a;
    public final w0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final hn f;
    public final Paint h;

    public qbd(Context context, CharSequence[] charSequenceArr, pdd pddVar, f6c f6cVar) {
        super(context);
        int i;
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = f6cVar;
        w0 w0Var = new w0(this, context, f6cVar);
        this.b = w0Var;
        this.f = new hn(new pbd(this, (byte) 0), 420L, i83.h);
        w0Var.setOrientation(0);
        w0Var.setPadding(cm.M(3.0f), cm.M(3.0f), cm.M(3.0f), cm.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        for (int i2 = 0; i2 < charSequenceArr.length; i2++) {
            TextView textView = new TextView(context);
            textView.setPadding(cm.M(12.0f), cm.M(6.0f), cm.M(12.0f), cm.M(6.0f));
            textView.setTypeface(cm.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i2]);
            textView.setOnClickListener(new ve(this, pddVar, i2, (byte) 21));
            nkf.a(textView);
            w0 w0Var2 = this.b;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 3;
            }
            w0Var2.addView(textView, zdf.q(-2, -2, 0.0f, 19, i, 0, 0, 0));
            this.c[i2] = textView;
        }
        addView(this.b, zdf.e(-2, -2, 17));
        updateColors();
    }

    public final void a() {
        int i = 0;
        float e = this.f.e(false, this.d);
        while (true) {
            TextView[] textViewArr = this.c;
            if (i < textViewArr.length) {
                float l = Utilities.l(1.0f - Math.abs(e - i));
                TextView textView = textViewArr[i];
                int i2 = j6c.t6;
                f6c f6cVar = this.a;
                textView.setTextColor(lq2.f(l, j6c.u0(i2, f6cVar), j6c.u0(j6c.xi, f6cVar)));
                i++;
            } else {
                this.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.xi));
        hashSet.add(Integer.valueOf(j6c.X5));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w0 w0Var;
        if (this.e && view == (w0Var = this.b)) {
            float O = cm.O(1.67f);
            float O2 = cm.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(j6c.u0(j6c.X5, this.a));
            RectF rectF = cm.P;
            rectF.set(w0Var.getX(), w0Var.getY(), w0Var.getX() + w0Var.getWidth(), w0Var.getY() + w0Var.getHeight());
            canvas.drawRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), paint);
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
        ShapeDrawable Y;
        a();
        if (this.e) {
            Y = null;
        } else {
            Y = j6c.Y(cm.M(18.0f), j6c.u0(j6c.X5, this.a));
        }
        this.b.setBackground(Y);
    }
}
