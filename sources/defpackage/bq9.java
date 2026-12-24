package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class bq9 {
    public final wq9 a;
    public final k0c b;
    public final aq9 c;
    public boolean d;

    public bq9(Context context, k0c k0cVar, aq9 aq9Var) {
        this.b = k0cVar;
        this.c = aq9Var;
        wq9 wq9Var = new wq9(context, k0cVar);
        this.a = wq9Var;
        wq9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), bm.M(2.0f));
        wq9Var.setAllowNewlines(false);
        wq9Var.setInputType(147457);
        wq9Var.setGravity(8388659);
        wq9Var.setTextSize(1, Math.max(8, hqa.T0 - 2));
        wq9Var.setHint(wi6.M0(2131754447, null));
        wq9Var.setListener(new xq4(this, aq9Var, false, (byte) 24));
        wq9Var.setDelegate(new if8(this, aq9Var, (byte) 24));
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
        wq9 wq9Var = this.a;
        wq9Var.updateColors();
        int i = p0c.A6;
        k0c k0cVar = this.b;
        p0c.u0(i, k0cVar);
        r1c.Y(wq9Var, r1c.K(0.5f, i), k0cVar);
        n1c K = r1c.K(0.35f, i);
        r1c.n(wq9Var, 1, K.a, -1, 2, K.d, k0cVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        vl0 l1 = this.c.l1();
        if (l1 != null && (pageBlock = l1.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = l1.b.caption.text;
            String l = fx9.l(richText);
            wq9 wq9Var = this.a;
            if (!String.valueOf(wq9Var.getText()).equals(l)) {
                wq9Var.setTextSilently(fx9.r(richText, null, true));
                wq9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        aq9 aq9Var = this.c;
        qyb O0 = aq9Var.O0();
        if (O0 != null) {
            wq9 wq9Var = this.a;
            if (wq9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(wq9Var.getPaddingLeft() + wq9Var.getLeft(), wq9Var.getPaddingTop() + wq9Var.getTop());
                O0.Y(canvas, aq9Var.f1(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        wq9 wq9Var = this.a;
        Layout layout = wq9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new zp9(this, layout, wq9Var.getPaddingLeft() + wq9Var.getLeft(), wq9Var.getPaddingTop() + wq9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        wq9 wq9Var = this.a;
        Layout layout = wq9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (wq9Var.getPaddingLeft() + wq9Var.getLeft());
        int paddingTop = i2 - (wq9Var.getPaddingTop() + wq9Var.getTop());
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
        wq9 wq9Var = this.a;
        wq9Var.layout(M, i4, max, wq9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (bm.M(16.0f) << 1)), 1073741824);
        wq9 wq9Var = this.a;
        wq9Var.measure(makeMeasureSpec, 0);
        return wq9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        vl0 l1 = this.c.l1();
        if (l1 != null && (pageBlock = l1.b) != null) {
            d(pageBlock);
            l1.b.caption.text = fx9.f(this.a.getText());
        }
    }
}
