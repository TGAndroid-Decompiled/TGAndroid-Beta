package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class tw3 extends uw3 implements hq7 {
    public final fu b;
    public final rw3 c;
    public final ex3 d;
    public final sw3 e;
    public final qw3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final lx3 r;

    public tw3(lx3 lx3Var, Context context) {
        super(context);
        this.r = lx3Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        fu fuVar = new fu((byte) 15, context, this);
        this.b = fuVar;
        rw3 rw3Var = new rw3(this);
        this.c = rw3Var;
        fuVar.setAdapter(rw3Var);
        sw3 sw3Var = new sw3(this);
        this.e = sw3Var;
        fuVar.setLayoutManager(sw3Var);
        fuVar.i(new kr(this, (byte) 3));
        fuVar.setClipToPadding(true);
        fuVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        fuVar.setOnTouchListener(new f8(this, uVar, (byte) 3));
        fuVar.setOnItemClickListener(uVar);
        fuVar.setOnScrollListener(new dp2(this, (byte) 6));
        addView(fuVar, rwe.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = lx3.C1;
        ex3 ex3Var = new ex3(context, lx3Var.J0);
        this.d = ex3Var;
        ex3Var.x = new u82(this, (byte) 22);
        ex3Var.a(2, false);
        addView(ex3Var, rwe.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        rw3 rw3Var = this.c;
        rw3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.l1)) {
            rw3Var.F();
        }
        rw3Var.G(null);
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
        this.d.setTranslationY(hl.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == lq7.X0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = lx3.C1;
        lq7.f(this.r.a).b(this, lq7.X0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = lx3.C1;
        lq7.f(this.r.a).n(this, lq7.X0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = lx3.C1;
        int i4 = this.r.u0;
        setPadding(i4, 0, i4, hl.n);
        super.onMeasure(i, i2);
    }
}
