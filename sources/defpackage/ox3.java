package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class ox3 extends px3 implements kp7 {
    public final fv b;
    public final mx3 c;
    public final yx3 d;
    public final nx3 e;
    public final kx3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final fy3 r;

    public ox3(fy3 fy3Var, Context context) {
        super(context);
        this.r = fy3Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        fv fvVar = new fv((byte) 15, context, this);
        this.b = fvVar;
        mx3 mx3Var = new mx3(this);
        this.c = mx3Var;
        fvVar.setAdapter(mx3Var);
        nx3 nx3Var = new nx3(this);
        this.e = nx3Var;
        fvVar.setLayoutManager(nx3Var);
        fvVar.i(new ks(this, (byte) 3));
        fvVar.setClipToPadding(true);
        fvVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 23);
        fvVar.setOnTouchListener(new f8(this, uVar, (byte) 3));
        fvVar.setOnItemClickListener(uVar);
        fvVar.setOnScrollListener(new wp2(this, (byte) 7));
        addView(fvVar, dve.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = fy3.C1;
        yx3 yx3Var = new yx3(context, fy3Var.J0);
        this.d = yx3Var;
        yx3Var.x = new q92(this, (byte) 22);
        yx3Var.a(2, false);
        addView(yx3Var, dve.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        mx3 mx3Var = this.c;
        mx3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.l1)) {
            mx3Var.F();
        }
        mx3Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            fv fvVar = this.b;
            if (i < fvVar.getChildCount()) {
                Object tag = fvVar.getChildAt(i).getTag();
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
        this.d.setTranslationY(hm.L(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.X0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = fy3.C1;
        op7.f(this.r.a).b(this, op7.X0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = fy3.C1;
        op7.f(this.r.a).n(this, op7.X0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = fy3.C1;
        int i4 = this.r.u0;
        setPadding(i4, 0, i4, hm.n);
        super.onMeasure(i, i2);
    }
}
