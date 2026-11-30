package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class qw3 extends rw3 implements ap7 {
    public final fu b;
    public final ow3 c;
    public final bx3 d;
    public final pw3 e;
    public final nw3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final ix3 r;

    public qw3(ix3 ix3Var, Context context) {
        super(context);
        this.r = ix3Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        fu fuVar = new fu((byte) 15, context, this);
        this.b = fuVar;
        ow3 ow3Var = new ow3(this);
        this.c = ow3Var;
        fuVar.setAdapter(ow3Var);
        pw3 pw3Var = new pw3(this);
        this.e = pw3Var;
        fuVar.setLayoutManager(pw3Var);
        fuVar.i(new kr(this, (byte) 3));
        fuVar.setClipToPadding(true);
        fuVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        fuVar.setOnTouchListener(new f8(this, uVar, (byte) 3));
        fuVar.setOnItemClickListener(uVar);
        fuVar.setOnScrollListener(new cp2(this, (byte) 6));
        addView(fuVar, que.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = ix3.C1;
        bx3 bx3Var = new bx3(context, ix3Var.J0);
        this.d = bx3Var;
        bx3Var.x = new t82(this, (byte) 22);
        bx3Var.a(2, false);
        addView(bx3Var, que.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        ow3 ow3Var = this.c;
        ow3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.l1)) {
            ow3Var.F();
        }
        ow3Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            fu fuVar = this.b;
            if (i < fuVar.getChildCount()) {
                Object tag = fuVar.getChildAt(i).getTag();
                if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                    return Math.max(0, childAt.getBottom());
                }
                i++;
            } else {
                return 0.0f;
            }
        }
    }

    @Override
    public final void c() {
        float max = Math.max(0.0f, b());
        this.d.setTranslationY(gl.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.X0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ix3.C1;
        ep7.f(this.r.a).b(this, ep7.X0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = ix3.C1;
        ep7.f(this.r.a).n(this, ep7.X0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = ix3.C1;
        int i4 = this.r.u0;
        setPadding(i4, 0, i4, gl.n);
        super.onMeasure(i, i2);
    }
}
