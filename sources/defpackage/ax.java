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
public final class ax implements u4c, cv7, b1c {
    public SpannableStringBuilder H;
    public int I = -1;
    public int J = -1;
    public int K = -1;
    public ym L;
    public ArrayList M;
    public Stack N;
    public AtomicReference O;
    public View P;
    public final bu5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public ci6 e;
    public ci6 f;
    public ci6 h;
    public TL_iv.PageBlock n;
    public TL_iv.RichText r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public ax(bu5 bu5Var) {
        this.a = bu5Var;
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
        bu5 bu5Var = this.a;
        float f = 0.0f;
        if (!bu5Var.I.isEmpty()) {
            nx nxVar = (nx) bu5Var.I.get(bu5Var.K);
            if (nxVar.c == this.n && ((obj = nxVar.b) == (richText = this.r) || ((obj instanceof String) && richText == null))) {
                if (-1 != nxVar.a) {
                    ci6 ci6Var = new ci6(true);
                    this.h = ci6Var;
                    ci6Var.n = false;
                    ci6Var.d(this.d, nxVar.a, 0.0f);
                    this.h.o = 0;
                    StaticLayout staticLayout = this.d;
                    int i = nxVar.a;
                    staticLayout.getSelectionPath(i, bu5Var.J.length() + i, this.h);
                    this.h.n = true;
                }
            } else {
                this.h = null;
            }
        } else {
            this.h = null;
        }
        ci6 ci6Var2 = this.h;
        if (ci6Var2 != null) {
            canvas.drawPath(ci6Var2, o.D1);
        }
        ci6 ci6Var3 = this.e;
        if (ci6Var3 != null) {
            canvas.drawPath(ci6Var3, o.C1);
        }
        ci6 ci6Var4 = this.f;
        if (ci6Var4 != null) {
            canvas.drawPath(ci6Var4, o.E1);
        }
        if (bu5Var.c.h(canvas, this)) {
            view.invalidate();
        }
        if (bu5Var.d == this && bu5Var.b == null && bu5Var.h) {
            int lineCount = this.d.getLineCount();
            StaticLayout staticLayout2 = this.d;
            if (lineCount == 1) {
                width = staticLayout2.getLineWidth(0);
                f = this.d.getLineLeft(0);
            } else {
                width = staticLayout2.getWidth();
            }
            canvas.drawRect((-cm.M(2.0f)) + f, 0.0f, f + width + cm.M(2.0f), this.d.getHeight(), o.B1);
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            b7b.g(view, false, this.d.getPaint().getColor(), 0, this.O, 0, this.d, this.M, canvas, false);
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
        View view = this.P;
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
            view = this.P;
        }
        cn.release(view, this.L);
        this.P = null;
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
        this.P = view;
        StaticLayout staticLayout = this.d;
        if (staticLayout != null) {
            this.L = cn.update(0, view, false, this.L, staticLayout);
        }
    }

    @Override
    public final void l(int i) {
        this.s = i;
    }

    public final int m() {
        int i = this.I;
        if (i != -1) {
            return i;
        }
        this.I = this.d.getWidth();
        int i2 = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.I;
            if (i2 < lineCount) {
                this.I = Math.min(i3, (int) this.d.getLineLeft(i2));
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int n() {
        int i = this.J;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        this.J = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.J;
            if (i2 < lineCount) {
                this.J = Math.max(i3, (int) this.d.getLineRight(i2));
                i2++;
            } else {
                return i3;
            }
        }
    }

    public final int o() {
        int i = this.K;
        if (i != -1) {
            return i;
        }
        this.K = 0;
        if (this.d.getLineCount() > 0) {
            int i2 = this.K;
            StaticLayout staticLayout = this.d;
            this.K = Math.max(i2, (int) staticLayout.getLineRight(staticLayout.getLineCount() - 1));
        }
        return this.K;
    }
}
