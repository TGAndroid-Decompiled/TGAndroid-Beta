package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ai9 {
    public final vi9 a;
    public final wqb b;
    public final zh9 c;
    public boolean d;

    public ai9(Context context, wqb wqbVar, zh9 zh9Var) {
        this.b = wqbVar;
        this.c = zh9Var;
        vi9 vi9Var = new vi9(context, wqbVar);
        this.a = vi9Var;
        vi9Var.setPadding(hm.L(2.0f), hm.L(4.0f), hm.L(2.0f), hm.L(2.0f));
        vi9Var.setAllowNewlines(false);
        vi9Var.setInputType(147457);
        vi9Var.setGravity(8388659);
        vi9Var.setTextSize(1, Math.max(8, rha.S0 - 2));
        vi9Var.setHint(nd6.M0(2131754447, null));
        vi9Var.setListener(new do4(this, zh9Var, false, (byte) 24));
        vi9Var.setDelegate(new va8(this, zh9Var, (byte) 22));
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
        vi9 vi9Var = this.a;
        vi9Var.updateColors();
        int i = brb.G6;
        wqb wqbVar = this.b;
        brb.v0(i, wqbVar);
        asb.Y(vi9Var, asb.K(0.5f, i), wqbVar);
        wrb K = asb.K(0.35f, i);
        asb.n(vi9Var, 1, K.a, -1, 2, K.d, wqbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        ml0 Y0 = this.c.Y0();
        if (Y0 != null && (pageBlock = Y0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = Y0.b.caption.text;
            String l = ep9.l(richText);
            vi9 vi9Var = this.a;
            if (!String.valueOf(vi9Var.getText()).equals(l)) {
                vi9Var.setTextSilently(ep9.r(richText, null, true));
                vi9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        zh9 zh9Var = this.c;
        cpb E0 = zh9Var.E0();
        if (E0 != null) {
            vi9 vi9Var = this.a;
            if (vi9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(vi9Var.getPaddingLeft() + vi9Var.getLeft(), vi9Var.getPaddingTop() + vi9Var.getTop());
                E0.Y(canvas, zh9Var.S0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        vi9 vi9Var = this.a;
        Layout layout = vi9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new yh9(this, layout, vi9Var.getPaddingLeft() + vi9Var.getLeft(), vi9Var.getPaddingTop() + vi9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        vi9 vi9Var = this.a;
        Layout layout = vi9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (vi9Var.getPaddingLeft() + vi9Var.getLeft());
        int paddingTop = i2 - (vi9Var.getPaddingTop() + vi9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int L = hm.L(16.0f) + i;
        int max = Math.max(L, (i3 - i2) - hm.L(16.0f));
        vi9 vi9Var = this.a;
        vi9Var.layout(L, i4, max, vi9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (hm.L(16.0f) << 1)), 1073741824);
        vi9 vi9Var = this.a;
        vi9Var.measure(makeMeasureSpec, 0);
        return vi9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        ml0 Y0 = this.c.Y0();
        if (Y0 != null && (pageBlock = Y0.b) != null) {
            d(pageBlock);
            Y0.b.caption.text = ep9.f(this.a.getText());
        }
    }
}
