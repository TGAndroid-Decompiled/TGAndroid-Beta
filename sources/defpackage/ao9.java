package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class ao9 {
    public final vo9 a;
    public final rxb b;
    public final zn9 c;
    public boolean d;

    public ao9(Context context, rxb rxbVar, zn9 zn9Var) {
        this.b = rxbVar;
        this.c = zn9Var;
        vo9 vo9Var = new vo9(context, rxbVar);
        this.a = vo9Var;
        vo9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), bm.M(2.0f));
        vo9Var.setAllowNewlines(false);
        vo9Var.setInputType(147457);
        vo9Var.setGravity(8388659);
        vo9Var.setTextSize(1, Math.max(8, doa.S0 - 2));
        vo9Var.setHint(fi6.M0(2131754447, null));
        vo9Var.setListener(new oq4(this, zn9Var, false, (byte) 22));
        vo9Var.setDelegate(new me8(this, zn9Var, (byte) 23));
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
        vo9 vo9Var = this.a;
        vo9Var.updateColors();
        int i = vxb.A6;
        rxb rxbVar = this.b;
        vxb.u0(i, rxbVar);
        xyb.Y(vo9Var, xyb.K(0.5f, i), rxbVar);
        tyb K = xyb.K(0.35f, i);
        xyb.n(vo9Var, 1, K.a, -1, 2, K.d, rxbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        wl0 V0 = this.c.V0();
        if (V0 != null && (pageBlock = V0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = V0.b.caption.text;
            String l = ev9.l(richText);
            vo9 vo9Var = this.a;
            if (!String.valueOf(vo9Var.getText()).equals(l)) {
                vo9Var.setTextSilently(ev9.r(richText, null, true));
                vo9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        zn9 zn9Var = this.c;
        yvb E0 = zn9Var.E0();
        if (E0 != null) {
            vo9 vo9Var = this.a;
            if (vo9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(vo9Var.getPaddingLeft() + vo9Var.getLeft(), vo9Var.getPaddingTop() + vo9Var.getTop());
                E0.Y(canvas, zn9Var.P0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        vo9 vo9Var = this.a;
        Layout layout = vo9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new yn9(this, layout, vo9Var.getPaddingLeft() + vo9Var.getLeft(), vo9Var.getPaddingTop() + vo9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        vo9 vo9Var = this.a;
        Layout layout = vo9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (vo9Var.getPaddingLeft() + vo9Var.getLeft());
        int paddingTop = i2 - (vo9Var.getPaddingTop() + vo9Var.getTop());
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
        vo9 vo9Var = this.a;
        vo9Var.layout(M, i4, max, vo9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (bm.M(16.0f) << 1)), 1073741824);
        vo9 vo9Var = this.a;
        vo9Var.measure(makeMeasureSpec, 0);
        return vo9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        wl0 V0 = this.c.V0();
        if (V0 != null && (pageBlock = V0.b) != null) {
            d(pageBlock);
            V0.b.caption.text = ev9.f(this.a.getText());
        }
    }
}
