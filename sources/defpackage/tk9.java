package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class tk9 {
    public final nl9 a;
    public final stb b;
    public final sk9 c;
    public boolean d;

    public tk9(Context context, stb stbVar, sk9 sk9Var) {
        this.b = stbVar;
        this.c = sk9Var;
        nl9 nl9Var = new nl9(context, stbVar);
        this.a = nl9Var;
        nl9Var.setPadding(ol.M(2.0f), ol.M(4.0f), ol.M(2.0f), ol.M(2.0f));
        nl9Var.setAllowNewlines(false);
        nl9Var.setInputType(147457);
        nl9Var.setGravity(8388659);
        nl9Var.setTextSize(1, Math.max(8, mka.R0 - 2));
        nl9Var.setHint(pf6.M0(2131754447, null));
        nl9Var.setListener(new tp4(this, sk9Var, false, (byte) 24));
        nl9Var.setDelegate(new md8(this, sk9Var, (byte) 22));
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
        nl9 nl9Var = this.a;
        nl9Var.updateColors();
        int i = xtb.G6;
        stb stbVar = this.b;
        xtb.v0(i, stbVar);
        vub.Y(nl9Var, vub.K(0.5f, i), stbVar);
        rub K = vub.K(0.35f, i);
        vub.n(nl9Var, 1, K.a, -1, 2, K.d, stbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        jl0 Y0 = this.c.Y0();
        if (Y0 != null && (pageBlock = Y0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = Y0.b.caption.text;
            String l = wr9.l(richText);
            nl9 nl9Var = this.a;
            if (!String.valueOf(nl9Var.getText()).equals(l)) {
                nl9Var.setTextSilently(wr9.r(richText, null, true));
                nl9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        sk9 sk9Var = this.c;
        zrb E0 = sk9Var.E0();
        if (E0 != null) {
            nl9 nl9Var = this.a;
            if (nl9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(nl9Var.getPaddingLeft() + nl9Var.getLeft(), nl9Var.getPaddingTop() + nl9Var.getTop());
                E0.Y(canvas, sk9Var.S0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        nl9 nl9Var = this.a;
        Layout layout = nl9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new rk9(this, layout, nl9Var.getPaddingLeft() + nl9Var.getLeft(), nl9Var.getPaddingTop() + nl9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        nl9 nl9Var = this.a;
        Layout layout = nl9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (nl9Var.getPaddingLeft() + nl9Var.getLeft());
        int paddingTop = i2 - (nl9Var.getPaddingTop() + nl9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = ol.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - ol.M(16.0f));
        nl9 nl9Var = this.a;
        nl9Var.layout(M, i4, max, nl9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (ol.M(16.0f) << 1)), 1073741824);
        nl9 nl9Var = this.a;
        nl9Var.measure(makeMeasureSpec, 0);
        return nl9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        jl0 Y0 = this.c.Y0();
        if (Y0 != null && (pageBlock = Y0.b) != null) {
            d(pageBlock);
            Y0.b.caption.text = wr9.f(this.a.getText());
        }
    }
}
