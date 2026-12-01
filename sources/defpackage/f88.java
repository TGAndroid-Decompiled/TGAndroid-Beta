package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class f88 extends FrameLayout implements ssb {
    public final TextView a;
    public ppb b;
    public final tl c;
    public final g88 d;

    public f88(g88 g88Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = g88Var;
        int i3 = zsb.d6;
        n88 n88Var = g88Var.q0;
        xtb.h(i3, n88Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        xtb.X(textView, zsb.G6, n88Var.getResourceProvider());
        boolean z = g88Var.n0;
        boolean z2 = n88Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752270;
            } else {
                i2 = 2131743377;
            }
            textView.setText(ue6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752283;
            } else {
                i = 2131743380;
            }
            textView.setText(ue6.M0(i, null));
        }
        addView(textView, rxe.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new tl(gl.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        wf7 wf7Var;
        vf7 d;
        int i2;
        vsb vsbVar;
        vsb vsbVar2;
        vsb vsbVar3;
        vsb vsbVar4;
        g88 g88Var = this.d;
        n88 n88Var = g88Var.q0;
        int i3 = g88Var.h;
        if (i3 < 0) {
            int i4 = zsb.s8;
            if (gl.B(n88Var.getThemedColor(i4)) > 0.8f) {
                int i5 = zsb.n6;
                vsbVar4 = ((e) n88Var).resourceProvider;
                return zsb.v0(i5, vsbVar4);
            } else if (gl.B(n88Var.getThemedColor(i4)) < 0.2f) {
                int i6 = zsb.A8;
                vsbVar3 = ((e) n88Var).resourceProvider;
                return zsb.p1(0.5f, zsb.v0(i6, vsbVar3));
            } else {
                int i7 = zsb.d6;
                vsbVar = ((e) n88Var).resourceProvider;
                int v0 = zsb.v0(i7, vsbVar);
                vsbVar2 = ((e) n88Var).resourceProvider;
                return zsb.v(v0, zsb.p1(0.7f, n88.y0(zsb.v0(i4, vsbVar2))));
            }
        } else if (i3 < 7) {
            return n88Var.getThemedColor(zsb.r8[i3]);
        } else {
            if (g88Var.n0) {
                i2 = ((e) n88Var).currentAccount;
                wf7Var = fg7.s1(i2).F3;
            } else {
                i = ((e) n88Var).currentAccount;
                wf7Var = fg7.s1(i).G3;
            }
            if (wf7Var != null && (d = wf7Var.d(g88Var.h)) != null) {
                return d.f();
            }
            return n88Var.getThemedColor(zsb.r8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        g88 g88Var = this.d;
        long j = g88Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tl tlVar = this.c;
        if (i2 != 0) {
            tlVar.j(j, z);
            this.b = null;
            return;
        }
        tlVar.g(null, z);
        if (this.b == null) {
            if (g88Var.q0.a) {
                i = 2131752269;
            } else {
                i = 2131743376;
            }
            this.b = new ppb(ue6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = ue6.a0;
        tl tlVar = this.c;
        if (z) {
            width = gl.M(21.0f);
        } else {
            width = (getWidth() - tlVar.s) - gl.M(21.0f);
        }
        int height = getHeight();
        int i = tlVar.s;
        int i2 = tlVar.s;
        int i3 = (height - i) / 2;
        if (ue6.a0) {
            width2 = gl.M(21.0f) + i2;
        } else {
            width2 = getWidth() - gl.M(21.0f);
        }
        tlVar.setBounds(width, i3, width2, (getHeight() + i2) / 2);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        c();
        Integer valueOf = Integer.valueOf(a());
        tl tlVar = this.c;
        tlVar.k(valueOf);
        ppb ppbVar = this.b;
        if (ppbVar != null) {
            ppbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(zsb.q6), canvas);
        } else {
            tlVar.draw(canvas);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c.a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.c.b();
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        n88 n88Var = this.d.q0;
        setBackgroundColor(n88Var.getThemedColor(zsb.d6));
        this.a.setTextColor(n88Var.getThemedColor(zsb.G6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
