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
public final class n4d extends FrameLayout implements h0c {
    public final k0c a;
    public final x0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final gn f;
    public final Paint h;

    public n4d(Context context, CharSequence[] charSequenceArr, wxc wxcVar, k0c k0cVar) {
        super(context);
        int i;
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = k0cVar;
        x0 x0Var = new x0(this, context, k0cVar);
        this.b = x0Var;
        this.f = new gn(new m4d(this, (byte) 0), 420L, a73.h);
        x0Var.setOrientation(0);
        x0Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        for (int i2 = 0; i2 < charSequenceArr.length; i2++) {
            TextView textView = new TextView(context);
            textView.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(6.0f));
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i2]);
            textView.setOnClickListener(new ue(this, wxcVar, i2, (byte) 21));
            bdf.a(textView);
            x0 x0Var2 = this.b;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 3;
            }
            x0Var2.addView(textView, n6f.q(-2, -2, 0.0f, 19, i, 0, 0, 0));
            this.c[i2] = textView;
        }
        addView(this.b, n6f.e(-2, -2, 17));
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
                int i2 = p0c.t6;
                k0c k0cVar = this.a;
                textView.setTextColor(fp2.f(l, p0c.u0(i2, k0cVar), p0c.u0(p0c.xi, k0cVar)));
                i++;
            } else {
                this.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.xi));
        hashSet.add(Integer.valueOf(p0c.X5));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x0 x0Var;
        if (this.e && view == (x0Var = this.b)) {
            float O = bm.O(1.67f);
            float O2 = bm.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(p0c.u0(p0c.X5, this.a));
            RectF rectF = bm.P;
            rectF.set(x0Var.getX(), x0Var.getY(), x0Var.getX() + x0Var.getWidth(), x0Var.getY() + x0Var.getHeight());
            canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), paint);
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
            Z = p0c.Z(bm.M(18.0f), p0c.u0(p0c.X5, this.a));
        }
        this.b.setBackground(Z);
    }
}
