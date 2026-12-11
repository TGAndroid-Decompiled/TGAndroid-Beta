package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class ty3 extends uy3 implements nu7 {
    public final bv b;
    public final ry3 c;
    public final dz3 d;
    public final sy3 e;
    public final qy3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final kz3 r;

    public ty3(kz3 kz3Var, Context context) {
        super(context);
        this.r = kz3Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        bv bvVar = new bv((byte) 15, context, this);
        this.b = bvVar;
        ry3 ry3Var = new ry3(this);
        this.c = ry3Var;
        bvVar.setAdapter(ry3Var);
        sy3 sy3Var = new sy3(this);
        this.e = sy3Var;
        bvVar.setLayoutManager(sy3Var);
        bvVar.i(new js(this, (byte) 3));
        bvVar.setClipToPadding(true);
        bvVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        bvVar.setOnTouchListener(new h8(this, uVar, (byte) 3));
        bvVar.setOnItemClickListener(uVar);
        bvVar.setOnScrollListener(new pq2(this, (byte) 7));
        addView(bvVar, b1f.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = kz3.y1;
        dz3 dz3Var = new dz3(context, kz3Var.H0);
        this.d = dz3Var;
        dz3Var.x = new ia2(this, (byte) 22);
        dz3Var.a(2, false);
        addView(dz3Var, b1f.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        ry3 ry3Var = this.c;
        ry3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            ry3Var.F();
        }
        ry3Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            bv bvVar = this.b;
            if (i < bvVar.getChildCount()) {
                Object tag = bvVar.getChildAt(i).getTag();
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
        this.d.setTranslationY(am.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ru7.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = kz3.y1;
        ru7.f(this.r.a).b(this, ru7.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = kz3.y1;
        ru7.f(this.r.a).n(this, ru7.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = kz3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, am.n);
        super.onMeasure(i, i2);
    }
}
