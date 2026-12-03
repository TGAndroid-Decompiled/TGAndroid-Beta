package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class sk9 {
    public final ml9 a;
    public final rtb b;
    public final rk9 c;
    public boolean d;

    public sk9(Context context, rtb rtbVar, rk9 rk9Var) {
        this.b = rtbVar;
        this.c = rk9Var;
        ml9 ml9Var = new ml9(context, rtbVar);
        this.a = ml9Var;
        ml9Var.setPadding(ol.M(2.0f), ol.M(4.0f), ol.M(2.0f), ol.M(2.0f));
        ml9Var.setAllowNewlines(false);
        ml9Var.setInputType(147457);
        ml9Var.setGravity(8388659);
        ml9Var.setTextSize(1, Math.max(8, lka.R0 - 2));
        ml9Var.setHint(of6.M0(2131754447, null));
        ml9Var.setListener(new sp4(this, rk9Var, false, (byte) 24));
        ml9Var.setDelegate(new ld8(this, rk9Var, (byte) 22));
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
        ml9 ml9Var = this.a;
        ml9Var.updateColors();
        int i = wtb.G6;
        rtb rtbVar = this.b;
        wtb.v0(i, rtbVar);
        uub.Y(ml9Var, uub.K(0.5f, i), rtbVar);
        qub K = uub.K(0.35f, i);
        uub.n(ml9Var, 1, K.a, -1, 2, K.d, rtbVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        jl0 Y0 = this.c.Y0();
        if (Y0 != null && (pageBlock = Y0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = Y0.b.caption.text;
            String l = vr9.l(richText);
            ml9 ml9Var = this.a;
            if (!String.valueOf(ml9Var.getText()).equals(l)) {
                ml9Var.setTextSilently(vr9.r(richText, null, true));
                ml9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        rk9 rk9Var = this.c;
        yrb E0 = rk9Var.E0();
        if (E0 != null) {
            ml9 ml9Var = this.a;
            if (ml9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(ml9Var.getPaddingLeft() + ml9Var.getLeft(), ml9Var.getPaddingTop() + ml9Var.getTop());
                E0.Y(canvas, rk9Var.S0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        ml9 ml9Var = this.a;
        Layout layout = ml9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new qk9(this, layout, ml9Var.getPaddingLeft() + ml9Var.getLeft(), ml9Var.getPaddingTop() + ml9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        ml9 ml9Var = this.a;
        Layout layout = ml9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (ml9Var.getPaddingLeft() + ml9Var.getLeft());
        int paddingTop = i2 - (ml9Var.getPaddingTop() + ml9Var.getTop());
        if (paddingTop >= 0 && paddingTop < layout.getHeight() && (lineForVertical = layout.getLineForVertical(paddingTop)) >= 0 && lineForVertical < layout.getLineCount()) {
            float f = paddingLeft;
            if (f >= layout.getLineLeft(lineForVertical) && f <= layout.getLineRight(lineForVertical)) {
                return true;
            }
        }
        return false;
    }

    public final void g(int i, int i2, int i3, int i4) {
        int M = ol.M(16.0f) + i;
        int max = Math.max(M, (i3 - i2) - ol.M(16.0f));
        ml9 ml9Var = this.a;
        ml9Var.layout(M, i4, max, ml9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (ol.M(16.0f) << 1)), 1073741824);
        ml9 ml9Var = this.a;
        ml9Var.measure(makeMeasureSpec, 0);
        return ml9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        jl0 Y0 = this.c.Y0();
        if (Y0 != null && (pageBlock = Y0.b) != null) {
            d(pageBlock);
            Y0.b.caption.text = vr9.f(this.a.getText());
        }
    }
}
