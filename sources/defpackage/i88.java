package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
public final class i88 extends FrameLayout implements vsb {
    public final TextView a;
    public spb b;
    public final tl c;
    public final j88 d;

    public i88(j88 j88Var, Context context) {
        super(context);
        int i;
        int i2;
        this.d = j88Var;
        int i3 = ctb.d6;
        q88 q88Var = j88Var.q0;
        aub.h(i3, q88Var.getResourceProvider(), this);
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 16.0f);
        aub.X(textView, ctb.G6, q88Var.getResourceProvider());
        boolean z = j88Var.n0;
        boolean z2 = q88Var.a;
        if (z) {
            if (z2) {
                i2 = 2131752270;
            } else {
                i2 = 2131743377;
            }
            textView.setText(ve6.M0(i2, null));
        } else {
            if (z2) {
                i = 2131752283;
            } else {
                i = 2131743380;
            }
            textView.setText(ve6.M0(i, null));
        }
        addView(textView, uxe.d(-1, -2.0f, 23, 20.0f, 0.0f, 20.0f, 0.0f));
        this.c = new tl(gl.M(24.0f), 13, this, false);
    }

    public final int a() {
        int i;
        wf7 wf7Var;
        vf7 d;
        int i2;
        ysb ysbVar;
        ysb ysbVar2;
        ysb ysbVar3;
        ysb ysbVar4;
        j88 j88Var = this.d;
        q88 q88Var = j88Var.q0;
        int i3 = j88Var.h;
        if (i3 < 0) {
            int i4 = ctb.s8;
            if (gl.B(q88Var.getThemedColor(i4)) > 0.8f) {
                int i5 = ctb.n6;
                ysbVar4 = ((e) q88Var).resourceProvider;
                return ctb.v0(i5, ysbVar4);
            } else if (gl.B(q88Var.getThemedColor(i4)) < 0.2f) {
                int i6 = ctb.A8;
                ysbVar3 = ((e) q88Var).resourceProvider;
                return ctb.p1(0.5f, ctb.v0(i6, ysbVar3));
            } else {
                int i7 = ctb.d6;
                ysbVar = ((e) q88Var).resourceProvider;
                int v0 = ctb.v0(i7, ysbVar);
                ysbVar2 = ((e) q88Var).resourceProvider;
                return ctb.v(v0, ctb.p1(0.7f, q88.y0(ctb.v0(i4, ysbVar2))));
            }
        } else if (i3 < 7) {
            return q88Var.getThemedColor(ctb.r8[i3]);
        } else {
            if (j88Var.n0) {
                i2 = ((e) q88Var).currentAccount;
                wf7Var = fg7.s1(i2).F3;
            } else {
                i = ((e) q88Var).currentAccount;
                wf7Var = fg7.s1(i).G3;
            }
            if (wf7Var != null && (d = wf7Var.d(j88Var.h)) != null) {
                return d.f();
            }
            return q88Var.getThemedColor(ctb.r8[0]);
        }
    }

    public final void b(boolean z) {
        int i;
        j88 j88Var = this.d;
        long j = j88Var.n;
        int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        tl tlVar = this.c;
        if (i2 != 0) {
            tlVar.j(j, z);
            this.b = null;
            return;
        }
        tlVar.g(null, z);
        if (this.b == null) {
            if (j88Var.q0.a) {
                i = 2131752269;
            } else {
                i = 2131743376;
            }
            this.b = new spb(ve6.M0(i, null), 16.0f, null);
        }
    }

    public final void c() {
        int width;
        int width2;
        boolean z = ve6.a0;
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
        if (ve6.a0) {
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
        spb spbVar = this.b;
        if (spbVar != null) {
            spbVar.c((getMeasuredWidth() - this.b.j()) - gl.M(19.0f), getMeasuredHeight() / 2.0f, 1.0f, this.d.q0.getThemedColor(ctb.q6), canvas);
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
        q88 q88Var = this.d.q0;
        setBackgroundColor(q88Var.getThemedColor(ctb.d6));
        this.a.setTextColor(q88Var.getThemedColor(ctb.G6));
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
