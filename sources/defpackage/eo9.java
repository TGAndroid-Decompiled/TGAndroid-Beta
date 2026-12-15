package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
public final class eo9 {
    public final zo9 a;
    public final ayb b;
    public final do9 c;
    public boolean d;

    public eo9(Context context, ayb aybVar, do9 do9Var) {
        this.b = aybVar;
        this.c = do9Var;
        zo9 zo9Var = new zo9(context, aybVar);
        this.a = zo9Var;
        zo9Var.setPadding(bm.M(2.0f), bm.M(4.0f), bm.M(2.0f), bm.M(2.0f));
        zo9Var.setAllowNewlines(false);
        zo9Var.setInputType(147457);
        zo9Var.setGravity(8388659);
        zo9Var.setTextSize(1, Math.max(8, hoa.S0 - 2));
        zo9Var.setHint(ii6.M0(2131754447, null));
        zo9Var.setListener(new rq4(this, do9Var, false, (byte) 22));
        zo9Var.setDelegate(new qe8(this, do9Var, (byte) 23));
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
        zo9 zo9Var = this.a;
        zo9Var.updateColors();
        int i = eyb.A6;
        ayb aybVar = this.b;
        eyb.u0(i, aybVar);
        gzb.Y(zo9Var, gzb.K(0.5f, i), aybVar);
        czb K = gzb.K(0.35f, i);
        gzb.n(zo9Var, 1, K.a, -1, 2, K.d, aybVar);
    }

    public final void b() {
        TL_iv.PageBlock pageBlock;
        wl0 V0 = this.c.V0();
        if (V0 != null && (pageBlock = V0.b) != null) {
            d(pageBlock);
            TL_iv.RichText richText = V0.b.caption.text;
            String l = iv9.l(richText);
            zo9 zo9Var = this.a;
            if (!String.valueOf(zo9Var.getText()).equals(l)) {
                zo9Var.setTextSilently(iv9.r(richText, null, true));
                zo9Var.f();
            }
        }
    }

    public final void c(Canvas canvas) {
        do9 do9Var = this.c;
        hwb E0 = do9Var.E0();
        if (E0 != null) {
            zo9 zo9Var = this.a;
            if (zo9Var.getLayout() != null) {
                canvas.save();
                canvas.translate(zo9Var.getPaddingLeft() + zo9Var.getLeft(), zo9Var.getPaddingTop() + zo9Var.getTop());
                E0.Y(canvas, do9Var.P0(), 0);
                canvas.restore();
            }
        }
    }

    public final void e(ArrayList arrayList) {
        zo9 zo9Var = this.a;
        Layout layout = zo9Var.getLayout();
        if (layout == null) {
            return;
        }
        arrayList.add(new co9(this, layout, zo9Var.getPaddingLeft() + zo9Var.getLeft(), zo9Var.getPaddingTop() + zo9Var.getTop()));
    }

    public final boolean f(int i, int i2) {
        int lineForVertical;
        zo9 zo9Var = this.a;
        Layout layout = zo9Var.getLayout();
        if (layout == null) {
            return false;
        }
        int paddingLeft = i - (zo9Var.getPaddingLeft() + zo9Var.getLeft());
        int paddingTop = i2 - (zo9Var.getPaddingTop() + zo9Var.getTop());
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
        zo9 zo9Var = this.a;
        zo9Var.layout(M, i4, max, zo9Var.getMeasuredHeight() + i4);
    }

    public final int h(int i, int i2, int i3) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, ((i3 - i) - i2) - (bm.M(16.0f) << 1)), 1073741824);
        zo9 zo9Var = this.a;
        zo9Var.measure(makeMeasureSpec, 0);
        return zo9Var.getMeasuredHeight();
    }

    public final void i() {
        TL_iv.PageBlock pageBlock;
        wl0 V0 = this.c.V0();
        if (V0 != null && (pageBlock = V0.b) != null) {
            d(pageBlock);
            V0.b.caption.text = iv9.f(this.a.getText());
        }
    }
}
