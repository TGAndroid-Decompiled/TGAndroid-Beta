package defpackage;

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.view.View;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class nw implements isb, tm7, nob {
    public SpannableStringBuilder E;
    public int F = -1;
    public int G = -1;
    public int H = -1;
    public km I;
    public ArrayList J;
    public Stack K;
    public AtomicReference L;
    public View M;
    public final rm5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public ca6 e;
    public ca6 f;
    public ca6 h;
    public TL_iv.PageBlock n;
    public TL_iv.RichText r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public nw(rm5 rm5Var) {
        this.a = rm5Var;
    }

    @Override
    public final Layout a() {
        return this.d;
    }

    @Override
    public final int b() {
        return 0;
    }

    @Override
    public final Rect c() {
        return null;
    }

    @Override
    public final void d(Canvas canvas, View view) {
        float width;
        Object obj;
        TL_iv.RichText richText;
        this.c = true;
        this.b = view;
        rm5 rm5Var = this.a;
        float f = 0.0f;
        if (!rm5Var.F.isEmpty()) {
            ax axVar = (ax) rm5Var.F.get(rm5Var.H);
            if (axVar.c == this.n && ((obj = axVar.b) == (richText = this.r) || ((obj instanceof String) && richText == null))) {
                if (-1 != axVar.a) {
                    ca6 ca6Var = new ca6(true);
                    this.h = ca6Var;
                    ca6Var.n = false;
                    ca6Var.d(this.d, axVar.a, 0.0f);
                    this.h.o = 0;
                    StaticLayout staticLayout = this.d;
                    int i = axVar.a;
                    staticLayout.getSelectionPath(i, rm5Var.G.length() + i, this.h);
                    this.h.n = true;
                }
            } else {
                this.h = null;
            }
        } else {
            this.h = null;
        }
        ca6 ca6Var2 = this.h;
        if (ca6Var2 != null) {
            canvas.drawPath(ca6Var2, o.A1);
        }
        ca6 ca6Var3 = this.e;
        if (ca6Var3 != null) {
            canvas.drawPath(ca6Var3, o.z1);
        }
        ca6 ca6Var4 = this.f;
        if (ca6Var4 != null) {
            canvas.drawPath(ca6Var4, o.B1);
        }
        if (rm5Var.c.h(canvas, this)) {
            view.invalidate();
        }
        if (rm5Var.d == this && rm5Var.b == null && rm5Var.h) {
            int lineCount = this.d.getLineCount();
            StaticLayout staticLayout2 = this.d;
            if (lineCount == 1) {
                width = staticLayout2.getLineWidth(0);
                f = this.d.getLineLeft(0);
            } else {
                width = staticLayout2.getWidth();
            }
            canvas.drawRect((-ol.M(2.0f)) + f, 0.0f, f + width + ol.M(2.0f), this.d.getHeight(), o.y1);
        }
        ArrayList arrayList = this.J;
        if (arrayList != null && !arrayList.isEmpty()) {
            eva.h(view, false, this.d.getPaint().getColor(), 0, this.L, 0, this.d, this.J, canvas, false);
        } else {
            this.d.draw(canvas);
        }
        this.c = false;
    }

    @Override
    public final boolean e() {
        return false;
    }

    @Override
    public final View f() {
        View view = this.M;
        if (view != null) {
            return view;
        }
        return this.b;
    }

    @Override
    public final String g() {
        return null;
    }

    @Override
    public final CharSequence getPrefix() {
        return this.y;
    }

    @Override
    public final int getRow() {
        return this.x;
    }

    @Override
    public final CharSequence getText() {
        return this.d.getText();
    }

    @Override
    public final int getX() {
        return this.s;
    }

    @Override
    public final int getY() {
        return this.w;
    }

    @Override
    public final void h(View view) {
        if (view == null) {
            view = this.M;
        }
        om.release(view, this.I);
        this.M = null;
    }

    @Override
    public final void i(int i) {
        this.x = i;
    }

    @Override
    public final void j(int i) {
        this.w = i;
    }

    @Override
    public final void k(View view) {
        this.M = view;
        StaticLayout staticLayout = this.d;
        if (staticLayout != null) {
            this.I = om.update(0, view, false, this.I, staticLayout);
        }
    }

    @Override
    public final void l(int i) {
        this.s = i;
    }

    public final int m() {
        int i = this.F;
        if (i != -1) {
            return i;
        }
        this.F = this.d.getWidth();
        int i2 = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.F;
            if (i2 < lineCount) {
                this.F = Math.min(i3, (int) this.d.getLineLeft(i2));
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int n() {
        int i = this.G;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        this.G = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.G;
            if (i2 < lineCount) {
                this.G = Math.max(i3, (int) this.d.getLineRight(i2));
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int o() {
        int i = this.H;
        if (i != -1) {
            return i;
        }
        this.H = 0;
        if (this.d.getLineCount() > 0) {
            int i2 = this.H;
            StaticLayout staticLayout = this.d;
            this.H = Math.max(i2, (int) staticLayout.getLineRight(staticLayout.getLineCount() - 1));
        }
        return this.H;
    }
}
