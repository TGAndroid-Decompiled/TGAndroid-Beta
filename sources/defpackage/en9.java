package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class en9 {
    public final yn9 a;
    public final iwb b;
    public final dn9 c;
    public boolean d;

    public en9(Context context, iwb iwbVar, dn9 dn9Var) {
        this.b = iwbVar;
        this.c = dn9Var;
        yn9 yn9Var = new yn9(context, iwbVar);
        this.a = yn9Var;
        yn9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), bm.M(2.0f));
        yn9Var.setAllowNewlines(false);
        yn9Var.setInputType(147457);
        yn9Var.setGravity(8388659);
        yn9Var.setTextSize(1, Math.max(8, bna.R0 - 2));
        yn9Var.setHint(kh6.M0(2131754447, null));
        yn9Var.setListener(new dq4(this, dn9Var, false, (byte) 22));
        yn9Var.setDelegate(new gg8(this, dn9Var, (byte) 21));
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
        yn9 yn9Var = this.a;
        yn9Var.updateColors();
        int i = nwb.G6;
        iwb iwbVar = this.b;
        nwb.w0(i, iwbVar);
        lxb.Y(yn9Var, lxb.K(0.5f, i), iwbVar);
        hxb K = lxb.K(0.35f, i);
        lxb.n(yn9Var, 1, K.a, -1, 2, K.d, iwbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        vl0 Y0 = this.c.Y0();
        if (Y0 != null && (pageBlock = Y0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = Y0.b.caption.text;
            String l = hu9.l(richText);
            yn9 yn9Var = this.a;
            if (!String.valueOf(yn9Var.getText()).equals(l)) {
                yn9Var.setTextSilently(hu9.r(richText, null, true));
                yn9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        dn9 dn9Var = this.c;
        pub F0 = dn9Var.F0();
        if (F0 != null) {
            yn9 yn9Var = this.a;
            if (yn9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(yn9Var.getPaddingLeft() + yn9Var.getLeft(), yn9Var.getPaddingTop() + yn9Var.getTop());
                F0.Y(canvas, dn9Var.T0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        yn9 yn9Var = this.a;
        Layout layout = yn9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new cn9(this, layout, yn9Var.getPaddingLeft() + yn9Var.getLeft(), yn9Var.getPaddingTop() + yn9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        yn9 yn9Var = this.a;
        Layout layout = yn9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (yn9Var.getPaddingLeft() + yn9Var.getLeft());
        int paddingTop = i2 - (yn9Var.getPaddingTop() + yn9Var.getTop());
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
        yn9 yn9Var = this.a;
        yn9Var.layout(M, i4, max, yn9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (bm.M(16.0f) << 1)), 1073741824);
        yn9 yn9Var = this.a;
        yn9Var.measure(makeMeasureSpec, 0);
        return yn9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        vl0 Y0 = this.c.Y0();
        if (Y0 != null && (pageBlock = Y0.b) != null) {
            d(pageBlock);
            Y0.b.caption.text = hu9.f(this.a.getText());
        }
    }
}
