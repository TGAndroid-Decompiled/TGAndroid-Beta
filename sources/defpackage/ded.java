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
public final class ded extends FrameLayout implements e8c {
    public final h8c a;
    public final w0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final io f;
    public final Paint h;

    public ded(Context context, CharSequence[] charSequenceArr, x8d x8dVar, h8c h8cVar) {
        super(context);
        int i;
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = h8cVar;
        w0 w0Var = new w0(this, context, h8cVar);
        this.b = w0Var;
        this.f = new io(new ced(this, (byte) 0), 420L, m93.h);
        w0Var.setOrientation(0);
        w0Var.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        for (int i2 = 0; i2 < charSequenceArr.length; i2++) {
            TextView textView = new TextView(context);
            textView.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(6.0f));
            textView.setTypeface(cn.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i2]);
            textView.setOnClickListener(new wf(this, x8dVar, i2, (byte) 21));
            anf.a(textView);
            w0 w0Var2 = this.b;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 3;
            }
            w0Var2.addView(textView, mgf.q(-2, -2, 0.0f, 19, i, 0, 0, 0));
            this.c[i2] = textView;
        }
        addView(this.b, mgf.e(-2, -2, 17));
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
                int i2 = l8c.t6;
                h8c h8cVar = this.a;
                textView.setTextColor(or2.f(l, l8c.u0(i2, h8cVar), l8c.u0(l8c.xi, h8cVar)));
                i++;
            } else {
                this.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.xi));
        hashSet.add(Integer.valueOf(l8c.X5));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w0 w0Var;
        if (this.e && view == (w0Var = this.b)) {
            float O = cn.O(1.67f);
            float O2 = cn.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(l8c.u0(l8c.X5, this.a));
            RectF rectF = cn.P;
            rectF.set(w0Var.getX(), w0Var.getY(), w0Var.getX() + w0Var.getWidth(), w0Var.getY() + w0Var.getHeight());
            canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), paint);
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
            Z = l8c.Z(cn.M(18.0f), l8c.u0(l8c.X5, this.a));
        }
        this.b.setBackground(Z);
    }
}
