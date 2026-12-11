package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class vm9 {
    public final pn9 a;
    public final ewb b;
    public final um9 c;
    public boolean d;

    public vm9(Context context, ewb ewbVar, um9 um9Var) {
        this.b = ewbVar;
        this.c = um9Var;
        pn9 pn9Var = new pn9(context, ewbVar);
        this.a = pn9Var;
        pn9Var.setPadding(am.M(2.0f), am.M(4.0f), am.M(2.0f), am.M(2.0f));
        pn9Var.setAllowNewlines(false);
        pn9Var.setInputType(147457);
        pn9Var.setGravity(8388659);
        pn9Var.setTextSize(1, Math.max(8, uma.R0 - 2));
        pn9Var.setHint(jh6.M0(2131754447, null));
        pn9Var.setListener(new bq4(this, um9Var, false, (byte) 22));
        pn9Var.setDelegate(new ld8(this, um9Var, (byte) 22));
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
        pn9 pn9Var = this.a;
        pn9Var.updateColors();
        int i = jwb.G6;
        ewb ewbVar = this.b;
        jwb.w0(i, ewbVar);
        hxb.Y(pn9Var, hxb.K(0.5f, i), ewbVar);
        dxb K = hxb.K(0.35f, i);
        hxb.n(pn9Var, 1, K.a, -1, 2, K.d, ewbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        wl0 V0 = this.c.V0();
        if (V0 != null && (pageBlock = V0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = V0.b.caption.text;
            String l = zt9.l(richText);
            pn9 pn9Var = this.a;
            if (!String.valueOf(pn9Var.getText()).equals(l)) {
                pn9Var.setTextSilently(zt9.r(richText, null, true));
                pn9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        um9 um9Var = this.c;
        lub E0 = um9Var.E0();
        if (E0 != null) {
            pn9 pn9Var = this.a;
            if (pn9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(pn9Var.getPaddingLeft() + pn9Var.getLeft(), pn9Var.getPaddingTop() + pn9Var.getTop());
                E0.Y(canvas, um9Var.M0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        pn9 pn9Var = this.a;
        Layout layout = pn9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new tm9(this, layout, pn9Var.getPaddingLeft() + pn9Var.getLeft(), pn9Var.getPaddingTop() + pn9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        pn9 pn9Var = this.a;
        Layout layout = pn9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (pn9Var.getPaddingLeft() + pn9Var.getLeft());
        int paddingTop = i2 - (pn9Var.getPaddingTop() + pn9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = am.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - am.M(16.0f));
        pn9 pn9Var = this.a;
        pn9Var.layout(M, i4, max, pn9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (am.M(16.0f) << 1)), 1073741824);
        pn9 pn9Var = this.a;
        pn9Var.measure(makeMeasureSpec, 0);
        return pn9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        wl0 V0 = this.c.V0();
        if (V0 != null && (pageBlock = V0.b) != null) {
            d(pageBlock);
            V0.b.caption.text = zt9.f(this.a.getText());
        }
    }
}
