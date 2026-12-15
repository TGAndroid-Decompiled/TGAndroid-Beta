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
public final class u0d extends FrameLayout implements oxb {
    public final rxb a;
    public final x0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final gn f;
    public final Paint h;

    public u0d(Context context, CharSequence[] charSequenceArr, kq9 kq9Var, rxb rxbVar) {
        super(context);
        int i;
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = rxbVar;
        x0 x0Var = new x0(this, context, rxbVar);
        this.b = x0Var;
        this.f = new gn(new t0d(this, (byte) 0), 420L, f73.h);
        x0Var.setOrientation(0);
        x0Var.setPadding(bm.M(3.0f), bm.M(3.0f), bm.M(3.0f), bm.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        for (int i2 = 0; i2 < charSequenceArr.length; i2++) {
            TextView textView = new TextView(context);
            textView.setPadding(bm.M(12.0f), bm.M(6.0f), bm.M(12.0f), bm.M(6.0f));
            textView.setTypeface(bm.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i2]);
            textView.setOnClickListener(new ue(this, kq9Var, i2, (byte) 21));
            h9f.a(textView);
            x0 x0Var2 = this.b;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 3;
            }
            x0Var2.addView(textView, x2f.q(-2, -2, 0.0f, 19, i, 0, 0, 0));
            this.c[i2] = textView;
        }
        addView(this.b, x2f.e(-2, -2, 17));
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
                int i2 = vxb.t6;
                rxb rxbVar = this.a;
                textView.setTextColor(hp2.f(l, vxb.u0(i2, rxbVar), vxb.u0(vxb.xi, rxbVar)));
                i++;
            } else {
                this.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.t6));
        hashSet.add(Integer.valueOf(vxb.xi));
        hashSet.add(Integer.valueOf(vxb.X5));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x0 x0Var;
        if (this.e && view == (x0Var = this.b)) {
            float O = bm.O(1.67f);
            float O2 = bm.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(vxb.u0(vxb.X5, this.a));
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
        ShapeDrawable Y;
        a();
        if (this.e) {
            Y = null;
        } else {
            Y = vxb.Y(bm.M(18.0f), vxb.u0(vxb.X5, this.a));
        }
        this.b.setBackground(Y);
    }
}
