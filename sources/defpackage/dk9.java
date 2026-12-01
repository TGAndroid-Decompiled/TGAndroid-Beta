package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class dk9 {
    public final xk9 a;
    public final atb b;
    public final ck9 c;
    public boolean d;

    public dk9(Context context, atb atbVar, ck9 ck9Var) {
        this.b = atbVar;
        this.c = ck9Var;
        xk9 xk9Var = new xk9(context, atbVar);
        this.a = xk9Var;
        xk9Var.setPadding(gl.M(2.0f), gl.M(4.0f), gl.M(2.0f), gl.M(2.0f));
        xk9Var.setAllowNewlines(false);
        xk9Var.setInputType(147457);
        xk9Var.setGravity(8388659);
        xk9Var.setTextSize(1, Math.max(8, wja.S0 - 2));
        xk9Var.setHint(ue6.M0(2131754447, null));
        xk9Var.setListener(new zo4(this, ck9Var, false, (byte) 24));
        xk9Var.setDelegate(new wc8(this, ck9Var, (byte) 22));
        a();
    }

    public static void d(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            TL_iv.PageCaption pageCaption = pageBlock.caption;
            if (pageCaption == null) {
                pageCaption = new TL_iv.PageCaption();
                pageBlock.caption = pageCaption;
            }
            if (pageCaption.text == null) {
                pageCaption.text = new TL_iv.textEmpty();
            }
            TL_iv.PageCaption pageCaption2 = pageBlock.caption;
            if (pageCaption2.credit == null) {
                pageCaption2.credit = new TL_iv.textEmpty();
            }
        }
    }

    public final void a() {
        xk9 xk9Var = this.a;
        xk9Var.updateColors();
        int i = etb.G6;
        atb atbVar = this.b;
        etb.v0(i, atbVar);
        cub.Y(xk9Var, cub.K(0.5f, i), atbVar);
        ytb K = cub.K(0.35f, i);
        cub.n(xk9Var, 1, K.a, -1, 2, K.d, atbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        xk0 d1 = this.c.d1();
        if (d1 != null && (pageBlock = d1.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = d1.b.caption.text;
            String l = gr9.l(richText);
            xk9 xk9Var = this.a;
            if (!String.valueOf(xk9Var.getText()).equals(l)) {
                xk9Var.setTextSilently(gr9.r(richText, null, true));
                xk9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        ck9 ck9Var = this.c;
        grb H0 = ck9Var.H0();
        if (H0 != null) {
            xk9 xk9Var = this.a;
            if (xk9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(xk9Var.getPaddingLeft() + xk9Var.getLeft(), xk9Var.getPaddingTop() + xk9Var.getTop());
                H0.Y(canvas, ck9Var.Y0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        xk9 xk9Var = this.a;
        Layout layout = xk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new bk9(this, layout, xk9Var.getPaddingLeft() + xk9Var.getLeft(), xk9Var.getPaddingTop() + xk9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        xk9 xk9Var = this.a;
        Layout layout = xk9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (xk9Var.getPaddingLeft() + xk9Var.getLeft());
        int paddingTop = i2 - (xk9Var.getPaddingTop() + xk9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = gl.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - gl.M(16.0f));
        xk9 xk9Var = this.a;
        xk9Var.layout(M, i4, max, xk9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (gl.M(16.0f) << 1)), 1073741824);
        xk9 xk9Var = this.a;
        xk9Var.measure(makeMeasureSpec, 0);
        return xk9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        xk0 d1 = this.c.d1();
        if (d1 != null && (pageBlock = d1.b) != null) {
            d(pageBlock);
            d1.b.caption.text = gr9.f(this.a.getText());
        }
    }
}
