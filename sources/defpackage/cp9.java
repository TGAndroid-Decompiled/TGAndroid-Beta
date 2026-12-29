package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public final class cp9 {
    public final wp9 a;
    public final ule b;
    public final bp9 c;
    public boolean d;

    public cp9(Context context, ule uleVar, bp9 bp9Var) {
        this.b = uleVar;
        this.c = bp9Var;
        wp9 wp9Var = new wp9(context, uleVar);
        this.a = wp9Var;
        wp9Var.setPadding(nm.M(2.0f), nm.M(4.0f), nm.M(2.0f), nm.M(2.0f));
        wp9Var.setAllowNewlines(false);
        wp9Var.setInputType(147457);
        wp9Var.setGravity(8388659);
        wp9Var.setTextSize(1, Math.max(8, apa.S0 - 2));
        wp9Var.setHint(fj6.M0(2131754447, null));
        wp9Var.setListener(new uk9(this, bp9Var, (byte) 1));
        wp9Var.setDelegate(new ve8(this, bp9Var, (byte) 27));
        a();
    }

    public static void d(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            yjc yjcVar = pageBlock.caption;
            yjc yjcVar2 = yjcVar;
            if (yjcVar == null) {
                ?? tLObject = new TLObject();
                pageBlock.caption = tLObject;
                yjcVar2 = tLObject;
            }
            if (yjcVar2.text == null) {
                yjcVar2.text = new TL_iv.textEmpty();
            }
            yjc yjcVar3 = pageBlock.caption;
            if (yjcVar3.credit == null) {
                yjcVar3.credit = new TL_iv.textEmpty();
            }
        }
    }

    public final void a() {
        wp9 wp9Var = this.a;
        wp9Var.updateColors();
        int i = yle.A6;
        ule uleVar = this.b;
        yle.u0(i, uleVar);
        ane.Y(wp9Var, ane.K(0.5f, i), uleVar);
        wme K = ane.K(0.35f, i);
        ane.n(wp9Var, 1, K.a, -1, 2, K.d, uleVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        nm0 L0 = this.c.L0();
        if (L0 != null && (pageBlock = L0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = L0.b.caption.text;
            String l = dw9.l(richText);
            wp9 wp9Var = this.a;
            if (!String.valueOf(wp9Var.getText()).equals(l)) {
                wp9Var.setTextSilently(dw9.r(richText, null, true));
                wp9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        bp9 bp9Var = this.c;
        yje z0 = bp9Var.z0();
        if (z0 != null) {
            wp9 wp9Var = this.a;
            if (wp9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(wp9Var.getPaddingLeft() + wp9Var.getLeft(), wp9Var.getPaddingTop() + wp9Var.getTop());
                z0.Y(canvas, bp9Var.E0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        wp9 wp9Var = this.a;
        Layout layout = wp9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new ap9(this, layout, wp9Var.getPaddingLeft() + wp9Var.getLeft(), wp9Var.getPaddingTop() + wp9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        wp9 wp9Var = this.a;
        Layout layout = wp9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (wp9Var.getPaddingLeft() + wp9Var.getLeft());
        int paddingTop = i2 - (wp9Var.getPaddingTop() + wp9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = nm.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - nm.M(16.0f));
        wp9 wp9Var = this.a;
        wp9Var.layout(M, i4, max, wp9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (nm.M(16.0f) << 1)), 1073741824);
        wp9 wp9Var = this.a;
        wp9Var.measure(makeMeasureSpec, 0);
        return wp9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        nm0 L0 = this.c.L0();
        if (L0 != null && (pageBlock = L0.b) != null) {
            d(pageBlock);
            L0.b.caption.text = dw9.f(this.a.getText());
        }
    }
}
