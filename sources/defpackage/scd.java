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
public final class scd extends FrameLayout implements w6c {
    public final z6c a;
    public final w0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final io f;
    public final Paint h;

    public scd(Context context, CharSequence[] charSequenceArr, p9d p9dVar, z6c z6cVar) {
        super(context);
        int i;
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = z6cVar;
        w0 w0Var = new w0(this, context, z6cVar);
        this.b = w0Var;
        this.f = new io(new rcd(this, (byte) 0), 420L, k93.h);
        w0Var.setOrientation(0);
        w0Var.setPadding(cn.M(3.0f), cn.M(3.0f), cn.M(3.0f), cn.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        for (int i2 = 0; i2 < charSequenceArr.length; i2++) {
            TextView textView = new TextView(context);
            textView.setPadding(cn.M(12.0f), cn.M(6.0f), cn.M(12.0f), cn.M(6.0f));
            textView.setTypeface(cn.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i2]);
            textView.setOnClickListener(new wf(this, p9dVar, i2, (byte) 21));
            slf.a(textView);
            w0 w0Var2 = this.b;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 3;
            }
            w0Var2.addView(textView, eff.q(-2, -2, 0.0f, 19, i, 0, 0, 0));
            this.c[i2] = textView;
        }
        addView(this.b, eff.e(-2, -2, 17));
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
                int i2 = d7c.t6;
                z6c z6cVar = this.a;
                textView.setTextColor(mr2.f(l, d7c.u0(i2, z6cVar), d7c.u0(d7c.xi, z6cVar)));
                i++;
            } else {
                this.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.t6));
        hashSet.add(Integer.valueOf(d7c.xi));
        hashSet.add(Integer.valueOf(d7c.X5));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w0 w0Var;
        if (this.e && view == (w0Var = this.b)) {
            float O = cn.O(1.67f);
            float O2 = cn.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(d7c.u0(d7c.X5, this.a));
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
            Z = d7c.Z(cn.M(18.0f), d7c.u0(d7c.X5, this.a));
        }
        this.b.setBackground(Z);
    }
}
