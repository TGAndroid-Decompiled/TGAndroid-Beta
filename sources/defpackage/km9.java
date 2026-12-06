package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class km9 {
    public final en9 a;
    public final nvb b;
    public final jm9 c;
    public boolean d;

    public km9(Context context, nvb nvbVar, jm9 jm9Var) {
        this.b = nvbVar;
        this.c = jm9Var;
        en9 en9Var = new en9(context, nvbVar);
        this.a = en9Var;
        en9Var.setPadding(ul.M(2.0f), ul.M(4.0f), ul.M(2.0f), ul.M(2.0f));
        en9Var.setAllowNewlines(false);
        en9Var.setInputType(147457);
        en9Var.setGravity(8388659);
        en9Var.setTextSize(1, Math.max(8, fma.R0 - 2));
        en9Var.setHint(fg6.M0(2131754447, null));
        en9Var.setListener(new xp4(this, jm9Var, false, (byte) 22));
        en9Var.setDelegate(new bf8(this, jm9Var, (byte) 21));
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
        en9 en9Var = this.a;
        en9Var.updateColors();
        int i = svb.G6;
        nvb nvbVar = this.b;
        svb.w0(i, nvbVar);
        qwb.Y(en9Var, qwb.K(0.5f, i), nvbVar);
        mwb K = qwb.K(0.35f, i);
        qwb.n(en9Var, 1, K.a, -1, 2, K.d, nvbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        ql0 U0 = this.c.U0();
        if (U0 != null && (pageBlock = U0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = U0.b.caption.text;
            String l = mt9.l(richText);
            en9 en9Var = this.a;
            if (!String.valueOf(en9Var.getText()).equals(l)) {
                en9Var.setTextSilently(mt9.r(richText, null, true));
                en9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        jm9 jm9Var = this.c;
        ttb D0 = jm9Var.D0();
        if (D0 != null) {
            en9 en9Var = this.a;
            if (en9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(en9Var.getPaddingLeft() + en9Var.getLeft(), en9Var.getPaddingTop() + en9Var.getTop());
                D0.Y(canvas, jm9Var.L0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        en9 en9Var = this.a;
        Layout layout = en9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new im9(this, layout, en9Var.getPaddingLeft() + en9Var.getLeft(), en9Var.getPaddingTop() + en9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        en9 en9Var = this.a;
        Layout layout = en9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (en9Var.getPaddingLeft() + en9Var.getLeft());
        int paddingTop = i2 - (en9Var.getPaddingTop() + en9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = ul.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - ul.M(16.0f));
        en9 en9Var = this.a;
        en9Var.layout(M, i4, max, en9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (ul.M(16.0f) << 1)), 1073741824);
        en9 en9Var = this.a;
        en9Var.measure(makeMeasureSpec, 0);
        return en9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        ql0 U0 = this.c.U0();
        if (U0 != null && (pageBlock = U0.b) != null) {
            d(pageBlock);
            U0.b.caption.text = mt9.f(this.a.getText());
        }
    }
}
