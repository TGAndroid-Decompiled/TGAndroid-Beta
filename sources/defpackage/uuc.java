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
public final class uuc extends FrameLayout implements qrb {
    public final trb a;
    public final x0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final mm f;
    public final Paint h;

    public uuc(Context context, CharSequence[] charSequenceArr, hl9 hl9Var, trb trbVar) {
        super(context);
        int i;
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = trbVar;
        x0 x0Var = new x0(this, context, trbVar);
        this.b = x0Var;
        this.f = new mm(new tuc(this, (byte) 0), 420L, v43.h);
        x0Var.setOrientation(0);
        x0Var.setPadding(hl.M(3.0f), hl.M(3.0f), hl.M(3.0f), hl.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        for (int i2 = 0; i2 < charSequenceArr.length; i2++) {
            TextView textView = new TextView(context);
            textView.setPadding(hl.M(12.0f), hl.M(6.0f), hl.M(12.0f), hl.M(6.0f));
            textView.setTypeface(hl.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i2]);
            textView.setOnClickListener(new ae(this, hl9Var, i2, (byte) 20));
            c3f.a(textView);
            x0 x0Var2 = this.b;
            if (i2 == 0) {
                i = 0;
            } else {
                i = 3;
            }
            x0Var2.addView(textView, rwe.q(-2, -2, 0.0f, 19, i, 0, 0, 0));
            this.c[i2] = textView;
        }
        addView(this.b, rwe.e(-2, -2, 17));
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
                int i2 = xrb.z6;
                trb trbVar = this.a;
                textView.setTextColor(fn2.f(l, xrb.v0(i2, trbVar), xrb.v0(xrb.Fi, trbVar)));
                i++;
            } else {
                this.b.invalidate();
                return;
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.Fi));
        hashSet.add(Integer.valueOf(xrb.d6));
    }

    @Override
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x0 x0Var;
        if (this.e && view == (x0Var = this.b)) {
            float O = hl.O(1.67f);
            float O2 = hl.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(xrb.v0(xrb.d6, this.a));
            RectF rectF = hl.P;
            rectF.set(x0Var.getX(), x0Var.getY(), x0Var.getX() + x0Var.getWidth(), x0Var.getY() + x0Var.getHeight());
            canvas.drawRoundRect(rectF, hl.M(18.0f), hl.M(18.0f), paint);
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
        ShapeDrawable b0;
        a();
        if (this.e) {
            b0 = null;
        } else {
            b0 = xrb.b0(hl.M(18.0f), xrb.v0(xrb.d6, this.a));
        }
        this.b.setBackground(b0);
    }
}
