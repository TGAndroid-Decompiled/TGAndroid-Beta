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
import org.telegram.ui.l;
public final class gx implements kte, em7, ype {
    public SpannableStringBuilder H;
    public int I = -1;
    public int J = -1;
    public int K = -1;
    public ln L;
    public ArrayList M;
    public Stack N;
    public AtomicReference O;
    public View P;
    public final gm5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public q96 e;
    public q96 f;
    public q96 h;
    public wjc n;
    public urc r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public gx(gm5 gm5Var) {
        this.a = gm5Var;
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
        urc urcVar;
        this.c = true;
        this.b = view;
        gm5 gm5Var = this.a;
        float f = 0.0f;
        if (!gm5Var.I.isEmpty()) {
            sx sxVar = (sx) gm5Var.I.get(gm5Var.K);
            if (sxVar.c == this.n && ((obj = sxVar.b) == (urcVar = this.r) || ((obj instanceof String) && urcVar == null))) {
                if (-1 != sxVar.a) {
                    q96 q96Var = new q96(true);
                    this.h = q96Var;
                    q96Var.n = false;
                    q96Var.d(this.d, sxVar.a, 0.0f);
                    this.h.o = 0;
                    StaticLayout staticLayout = this.d;
                    int i = sxVar.a;
                    staticLayout.getSelectionPath(i, gm5Var.J.length() + i, this.h);
                    this.h.n = true;
                }
            } else {
                this.h = null;
            }
        } else {
            this.h = null;
        }
        q96 q96Var2 = this.h;
        if (q96Var2 != null) {
            canvas.drawPath(q96Var2, l.D1);
        }
        q96 q96Var3 = this.e;
        if (q96Var3 != null) {
            canvas.drawPath(q96Var3, l.C1);
        }
        q96 q96Var4 = this.f;
        if (q96Var4 != null) {
            canvas.drawPath(q96Var4, l.E1);
        }
        if (gm5Var.c.h(canvas, this)) {
            view.invalidate();
        }
        if (gm5Var.d == this && gm5Var.b == null && gm5Var.h) {
            int lineCount = this.d.getLineCount();
            StaticLayout staticLayout2 = this.d;
            if (lineCount == 1) {
                width = staticLayout2.getLineWidth(0);
                f = this.d.getLineLeft(0);
            } else {
                width = staticLayout2.getWidth();
            }
            canvas.drawRect((-pm.M(2.0f)) + f, 0.0f, f + width + pm.M(2.0f), this.d.getHeight(), l.B1);
        }
        ArrayList arrayList = this.M;
        if (arrayList != null && !arrayList.isEmpty()) {
            ssa.g(view, false, this.d.getPaint().getColor(), 0, this.O, 0, this.d, this.M, canvas, false);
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
        pn.release(view, this.L);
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
            this.L = pn.update(0, view, false, this.L, staticLayout);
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
