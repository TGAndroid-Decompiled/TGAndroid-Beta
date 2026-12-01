package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ck9 {
    public final wk9 a;
    public final ysb b;
    public final bk9 c;
    public boolean d;

    public ck9(Context context, ysb ysbVar, bk9 bk9Var) {
        this.b = ysbVar;
        this.c = bk9Var;
        wk9 wk9Var = new wk9(context, ysbVar);
        this.a = wk9Var;
        wk9Var.setPadding(gl.M(2.0f), gl.M(4.0f), gl.M(2.0f), gl.M(2.0f));
        wk9Var.setAllowNewlines(false);
        wk9Var.setInputType(147457);
        wk9Var.setGravity(8388659);
        wk9Var.setTextSize(1, Math.max(8, vja.S0 - 2));
        wk9Var.setHint(ve6.M0(2131754447, null));
        wk9Var.setListener(new ap4(this, bk9Var, false, (byte) 24));
        wk9Var.setDelegate(new vc8(this, bk9Var, (byte) 22));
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
        wk9 wk9Var = this.a;
        wk9Var.updateColors();
        int i = ctb.G6;
        ysb ysbVar = this.b;
        ctb.v0(i, ysbVar);
        aub.Y(wk9Var, aub.K(0.5f, i), ysbVar);
        wtb K = aub.K(0.35f, i);
        aub.n(wk9Var, 1, K.a, -1, 2, K.d, ysbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        xk0 d1 = this.c.d1();
        if (d1 != null && (pageBlock = d1.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = d1.b.caption.text;
            String l = fr9.l(richText);
            wk9 wk9Var = this.a;
            if (!String.valueOf(wk9Var.getText()).equals(l)) {
                wk9Var.setTextSilently(fr9.r(richText, null, true));
                wk9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        bk9 bk9Var = this.c;
        erb H0 = bk9Var.H0();
        if (H0 != null) {
            wk9 wk9Var = this.a;
            if (wk9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(wk9Var.getPaddingLeft() + wk9Var.getLeft(), wk9Var.getPaddingTop() + wk9Var.getTop());
                H0.Y(canvas, bk9Var.Y0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        wk9 wk9Var = this.a;
        Layout layout = wk9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new ak9(this, layout, wk9Var.getPaddingLeft() + wk9Var.getLeft(), wk9Var.getPaddingTop() + wk9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        wk9 wk9Var = this.a;
        Layout layout = wk9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (wk9Var.getPaddingLeft() + wk9Var.getLeft());
        int paddingTop = i2 - (wk9Var.getPaddingTop() + wk9Var.getTop());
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
        wk9 wk9Var = this.a;
        wk9Var.layout(M, i4, max, wk9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (gl.M(16.0f) << 1)), 1073741824);
        wk9 wk9Var = this.a;
        wk9Var.measure(makeMeasureSpec, 0);
        return wk9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        xk0 d1 = this.c.d1();
        if (d1 != null && (pageBlock = d1.b) != null) {
            d(pageBlock);
            d1.b.caption.text = fr9.f(this.a.getText());
        }
    }
}
