package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class rx3 extends sx3 implements gr7 {
    public final eu b;
    public final px3 c;
    public final by3 d;
    public final qx3 e;
    public final ox3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final iy3 r;

    public rx3(iy3 iy3Var, Context context) {
        super(context);
        this.r = iy3Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        eu euVar = new eu((byte) 15, context, this);
        this.b = euVar;
        px3 px3Var = new px3(this);
        this.c = px3Var;
        euVar.setAdapter(px3Var);
        qx3 qx3Var = new qx3(this);
        this.e = qx3Var;
        euVar.setLayoutManager(qx3Var);
        euVar.i(new jr(this, (byte) 3));
        euVar.setClipToPadding(true);
        euVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        euVar.setOnTouchListener(new f8(this, uVar, (byte) 3));
        euVar.setOnItemClickListener(uVar);
        euVar.setOnScrollListener(new tp2(this, (byte) 7));
        addView(euVar, rxe.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = iy3.y1;
        by3 by3Var = new by3(context, iy3Var.H0);
        this.d = by3Var;
        by3Var.x = new o92(this, (byte) 22);
        by3Var.a(2, false);
        addView(by3Var, rxe.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        px3 px3Var = this.c;
        px3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            px3Var.F();
        }
        px3Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            eu euVar = this.b;
            if (i < euVar.getChildCount()) {
                Object tag = euVar.getChildAt(i).getTag();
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
        if (i == kr7.X0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = iy3.y1;
        kr7.f(this.r.a).b(this, kr7.X0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = iy3.y1;
        kr7.f(this.r.a).n(this, kr7.X0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = iy3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, gl.n);
        super.onMeasure(i, i2);
    }
}
