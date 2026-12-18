package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class dv9 {
    public final yv9 a;
    public final f6c b;
    public final cv9 c;
    public boolean d;

    public dv9(Context context, f6c f6cVar, cv9 cv9Var) {
        this.b = f6cVar;
        this.c = cv9Var;
        yv9 yv9Var = new yv9(context, f6cVar);
        this.a = yv9Var;
        yv9Var.setPadding(cm.M(2.0f), cm.M(4.0f), cm.M(2.0f), cm.M(2.0f));
        yv9Var.setAllowNewlines(false);
        yv9Var.setInputType(147457);
        yv9Var.setGravity(8388659);
        yv9Var.setTextSize(1, Math.max(8, hwa.S0 - 2));
        yv9Var.setHint(on6.M0(2131754447, null));
        yv9Var.setListener(new bb4(this, cv9Var, false, (byte) 27));
        yv9Var.setDelegate(new kk8(this, cv9Var, (byte) 24));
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
        yv9 yv9Var = this.a;
        yv9Var.updateColors();
        int i = j6c.A6;
        f6c f6cVar = this.b;
        j6c.u0(i, f6cVar);
        m7c.Y(yv9Var, m7c.K(0.5f, i), f6cVar);
        i7c K = m7c.K(0.35f, i);
        m7c.n(yv9Var, 1, K.a, -1, 2, K.d, f6cVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        mm0 b1 = this.c.b1();
        if (b1 != null && (pageBlock = b1.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = b1.b.caption.text;
            String l = i2a.l(richText);
            yv9 yv9Var = this.a;
            if (!String.valueOf(yv9Var.getText()).equals(l)) {
                yv9Var.setTextSilently(i2a.r(richText, null, true));
                yv9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        cv9 cv9Var = this.c;
        k4c F0 = cv9Var.F0();
        if (F0 != null) {
            yv9 yv9Var = this.a;
            if (yv9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(yv9Var.getPaddingLeft() + yv9Var.getLeft(), yv9Var.getPaddingTop() + yv9Var.getTop());
                F0.Y(canvas, cv9Var.X0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        yv9 yv9Var = this.a;
        Layout layout = yv9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new bv9(this, layout, yv9Var.getPaddingLeft() + yv9Var.getLeft(), yv9Var.getPaddingTop() + yv9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        yv9 yv9Var = this.a;
        Layout layout = yv9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (yv9Var.getPaddingLeft() + yv9Var.getLeft());
        int paddingTop = i2 - (yv9Var.getPaddingTop() + yv9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = cm.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - cm.M(16.0f));
        yv9 yv9Var = this.a;
        yv9Var.layout(M, i4, max, yv9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (cm.M(16.0f) << 1)), 1073741824);
        yv9 yv9Var = this.a;
        yv9Var.measure(makeMeasureSpec, 0);
        return yv9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        mm0 b1 = this.c.b1();
        if (b1 != null && (pageBlock = b1.b) != null) {
            d(pageBlock);
            b1.b.caption.text = i2a.f(this.a.getText());
        }
    }
}
