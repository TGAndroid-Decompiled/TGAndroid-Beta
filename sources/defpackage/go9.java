package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class go9 {
    public final bp9 a;
    public final cyb b;
    public final fo9 c;
    public boolean d;

    public go9(Context context, cyb cybVar, fo9 fo9Var) {
        this.b = cybVar;
        this.c = fo9Var;
        bp9 bp9Var = new bp9(context, cybVar);
        this.a = bp9Var;
        bp9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), bm.M(2.0f));
        bp9Var.setAllowNewlines(false);
        bp9Var.setInputType(147457);
        bp9Var.setGravity(8388659);
        bp9Var.setTextSize(1, Math.max(8, joa.S0 - 2));
        bp9Var.setHint(ki6.M0(2131754447, null));
        bp9Var.setListener(new rq4(this, fo9Var, false, (byte) 22));
        bp9Var.setDelegate(new se8(this, fo9Var, (byte) 23));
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
        bp9 bp9Var = this.a;
        bp9Var.updateColors();
        int i = gyb.A6;
        cyb cybVar = this.b;
        gyb.u0(i, cybVar);
        izb.Y(bp9Var, izb.K(0.5f, i), cybVar);
        ezb K = izb.K(0.35f, i);
        izb.n(bp9Var, 1, K.a, -1, 2, K.d, cybVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        wl0 V0 = this.c.V0();
        if (V0 != null && (pageBlock = V0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = V0.b.caption.text;
            String l = lv9.l(richText);
            bp9 bp9Var = this.a;
            if (!String.valueOf(bp9Var.getText()).equals(l)) {
                bp9Var.setTextSilently(lv9.r(richText, null, true));
                bp9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        fo9 fo9Var = this.c;
        jwb E0 = fo9Var.E0();
        if (E0 != null) {
            bp9 bp9Var = this.a;
            if (bp9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(bp9Var.getPaddingLeft() + bp9Var.getLeft(), bp9Var.getPaddingTop() + bp9Var.getTop());
                E0.Y(canvas, fo9Var.P0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        bp9 bp9Var = this.a;
        Layout layout = bp9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new eo9(this, layout, bp9Var.getPaddingLeft() + bp9Var.getLeft(), bp9Var.getPaddingTop() + bp9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        bp9 bp9Var = this.a;
        Layout layout = bp9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (bp9Var.getPaddingLeft() + bp9Var.getLeft());
        int paddingTop = i2 - (bp9Var.getPaddingTop() + bp9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = bm.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - bm.M(16.0f));
        bp9 bp9Var = this.a;
        bp9Var.layout(M, i4, max, bp9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (bm.M(16.0f) << 1)), 1073741824);
        bp9 bp9Var = this.a;
        bp9Var.measure(makeMeasureSpec, 0);
        return bp9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        wl0 V0 = this.c.V0();
        if (V0 != null && (pageBlock = V0.b) != null) {
            d(pageBlock);
            V0.b.caption.text = lv9.f(this.a.getText());
        }
    }
}
