package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class sh9 {
    public final mi9 a;
    public final kqb b;
    public final rh9 c;
    public boolean d;

    public sh9(Context context, kqb kqbVar, rh9 rh9Var) {
        this.b = kqbVar;
        this.c = rh9Var;
        mi9 mi9Var = new mi9(context, kqbVar);
        this.a = mi9Var;
        mi9Var.setPadding(gl.M(2.0f), gl.M(4.0f), gl.M(2.0f), gl.M(2.0f));
        mi9Var.setAllowNewlines(false);
        mi9Var.setInputType(147457);
        mi9Var.setGravity(8388659);
        mi9Var.setTextSize(1, Math.max(8, kha.S0 - 2));
        mi9Var.setHint(sc6.M0(2131754447, null));
        mi9Var.setListener(new rn4(this, rh9Var, false, (byte) 25));
        mi9Var.setDelegate(new ka8(this, rh9Var, (byte) 22));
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
        mi9 mi9Var = this.a;
        mi9Var.updateColors();
        int i = pqb.G6;
        kqb kqbVar = this.b;
        pqb.v0(i, kqbVar);
        nrb.Y(mi9Var, nrb.K(0.5f, i), kqbVar);
        jrb K = nrb.K(0.35f, i);
        nrb.n(mi9Var, 1, K.a, -1, 2, K.d, kqbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        mk0 X0 = this.c.X0();
        if (X0 != null && (pageBlock = X0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = X0.b.caption.text;
            String l = uo9.l(richText);
            mi9 mi9Var = this.a;
            if (!String.valueOf(mi9Var.getText()).equals(l)) {
                mi9Var.setTextSilently(uo9.r(richText, null, true));
                mi9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        rh9 rh9Var = this.c;
        qob E0 = rh9Var.E0();
        if (E0 != null) {
            mi9 mi9Var = this.a;
            if (mi9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(mi9Var.getPaddingLeft() + mi9Var.getLeft(), mi9Var.getPaddingTop() + mi9Var.getTop());
                E0.Y(canvas, rh9Var.S0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        mi9 mi9Var = this.a;
        Layout layout = mi9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new qh9(this, layout, mi9Var.getPaddingLeft() + mi9Var.getLeft(), mi9Var.getPaddingTop() + mi9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        mi9 mi9Var = this.a;
        Layout layout = mi9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (mi9Var.getPaddingLeft() + mi9Var.getLeft());
        int paddingTop = i2 - (mi9Var.getPaddingTop() + mi9Var.getTop());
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
        mi9 mi9Var = this.a;
        mi9Var.layout(M, i4, max, mi9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (gl.M(16.0f) << 1)), 1073741824);
        mi9 mi9Var = this.a;
        mi9Var.measure(makeMeasureSpec, 0);
        return mi9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        mk0 X0 = this.c.X0();
        if (X0 != null && (pageBlock = X0.b) != null) {
            d(pageBlock);
            X0.b.caption.text = uo9.f(this.a.getText());
        }
    }
}
