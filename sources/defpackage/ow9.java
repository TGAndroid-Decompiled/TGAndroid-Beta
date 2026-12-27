package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
public final class ow9 {
    public final ix9 a;
    public final krd b;
    public final nw9 c;
    public boolean d;

    public ow9(Context context, krd krdVar, nw9 nw9Var) {
        this.b = krdVar;
        this.c = nw9Var;
        ix9 ix9Var = new ix9(context, krdVar);
        this.a = ix9Var;
        ix9Var.setPadding(an.M(2.0f), an.M(4.0f), an.M(2.0f), an.M(2.0f));
        ix9Var.setAllowNewlines(false);
        ix9Var.setInputType(147457);
        ix9Var.setGravity(8388659);
        ix9Var.setTextSize(1, Math.max(8, pxa.S0 - 2));
        ix9Var.setHint(qo6.M0(2131754447, null));
        ix9Var.setListener(new us4(this, nw9Var, false, (byte) 26));
        ix9Var.setDelegate(new il8(this, nw9Var, (byte) 26));
        a();
    }

    public static void d(TL_iv.PageBlock pageBlock) {
        if (pageBlock != null) {
            k6c k6cVar = pageBlock.caption;
            k6c k6cVar2 = k6cVar;
            if (k6cVar == null) {
                ?? tLObject = new TLObject();
                pageBlock.caption = tLObject;
                k6cVar2 = tLObject;
            }
            if (k6cVar2.text == null) {
                k6cVar2.text = new TL_iv.textEmpty();
            }
            k6c k6cVar3 = pageBlock.caption;
            if (k6cVar3.credit == null) {
                k6cVar3.credit = new TL_iv.textEmpty();
            }
        }
    }

    public final void a() {
        ix9 ix9Var = this.a;
        ix9Var.updateColors();
        int i = ord.A6;
        krd krdVar = this.b;
        ord.u0(i, krdVar);
        qsd.Y(ix9Var, qsd.K(0.5f, i), krdVar);
        msd K = qsd.K(0.35f, i);
        qsd.n(ix9Var, 1, K.a, -1, 2, K.d, krdVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        jn0 c1 = this.c.c1();
        if (c1 != null && (pageBlock = c1.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = c1.b.caption.text;
            String l = r3a.l(richText);
            ix9 ix9Var = this.a;
            if (!String.valueOf(ix9Var.getText()).equals(l)) {
                ix9Var.setTextSilently(r3a.r(richText, null, true));
                ix9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        nw9 nw9Var = this.c;
        qpd F0 = nw9Var.F0();
        if (F0 != null) {
            ix9 ix9Var = this.a;
            if (ix9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(ix9Var.getPaddingLeft() + ix9Var.getLeft(), ix9Var.getPaddingTop() + ix9Var.getTop());
                F0.Y(canvas, nw9Var.Y0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        ix9 ix9Var = this.a;
        Layout layout = ix9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new mw9(this, layout, ix9Var.getPaddingLeft() + ix9Var.getLeft(), ix9Var.getPaddingTop() + ix9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        ix9 ix9Var = this.a;
        Layout layout = ix9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (ix9Var.getPaddingLeft() + ix9Var.getLeft());
        int paddingTop = i2 - (ix9Var.getPaddingTop() + ix9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = an.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - an.M(16.0f));
        ix9 ix9Var = this.a;
        ix9Var.layout(M, i4, max, ix9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (an.M(16.0f) << 1)), 1073741824);
        ix9 ix9Var = this.a;
        ix9Var.measure(makeMeasureSpec, 0);
        return ix9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        jn0 c1 = this.c.c1();
        if (c1 != null && (pageBlock = c1.b) != null) {
            d(pageBlock);
            c1.b.caption.text = r3a.f(this.a.getText());
        }
    }
}
