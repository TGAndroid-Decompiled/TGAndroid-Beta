package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class do9 {
    public final yo9 a;
    public final yxb b;
    public final co9 c;
    public boolean d;

    public do9(Context context, yxb yxbVar, co9 co9Var) {
        this.b = yxbVar;
        this.c = co9Var;
        yo9 yo9Var = new yo9(context, yxbVar);
        this.a = yo9Var;
        yo9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), bm.M(2.0f));
        yo9Var.setAllowNewlines(false);
        yo9Var.setInputType(147457);
        yo9Var.setGravity(8388659);
        yo9Var.setTextSize(1, Math.max(8, goa.S0 - 2));
        yo9Var.setHint(hi6.M0(2131754447, null));
        yo9Var.setListener(new qq4(this, co9Var, false, (byte) 22));
        yo9Var.setDelegate(new pe8(this, co9Var, (byte) 23));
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
        yo9 yo9Var = this.a;
        yo9Var.updateColors();
        int i = cyb.A6;
        yxb yxbVar = this.b;
        cyb.u0(i, yxbVar);
        ezb.Y(yo9Var, ezb.K(0.5f, i), yxbVar);
        azb K = ezb.K(0.35f, i);
        ezb.n(yo9Var, 1, K.a, -1, 2, K.d, yxbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        wl0 V0 = this.c.V0();
        if (V0 != null && (pageBlock = V0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = V0.b.caption.text;
            String l = hv9.l(richText);
            yo9 yo9Var = this.a;
            if (!String.valueOf(yo9Var.getText()).equals(l)) {
                yo9Var.setTextSilently(hv9.r(richText, null, true));
                yo9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        co9 co9Var = this.c;
        fwb E0 = co9Var.E0();
        if (E0 != null) {
            yo9 yo9Var = this.a;
            if (yo9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(yo9Var.getPaddingLeft() + yo9Var.getLeft(), yo9Var.getPaddingTop() + yo9Var.getTop());
                E0.Y(canvas, co9Var.P0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        yo9 yo9Var = this.a;
        Layout layout = yo9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new bo9(this, layout, yo9Var.getPaddingLeft() + yo9Var.getLeft(), yo9Var.getPaddingTop() + yo9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        yo9 yo9Var = this.a;
        Layout layout = yo9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (yo9Var.getPaddingLeft() + yo9Var.getLeft());
        int paddingTop = i2 - (yo9Var.getPaddingTop() + yo9Var.getTop());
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
        yo9 yo9Var = this.a;
        yo9Var.layout(M, i4, max, yo9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (bm.M(16.0f) << 1)), 1073741824);
        yo9 yo9Var = this.a;
        yo9Var.measure(makeMeasureSpec, 0);
        return yo9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        wl0 V0 = this.c.V0();
        if (V0 != null && (pageBlock = V0.b) != null) {
            d(pageBlock);
            V0.b.caption.text = hv9.f(this.a.getText());
        }
    }
}
