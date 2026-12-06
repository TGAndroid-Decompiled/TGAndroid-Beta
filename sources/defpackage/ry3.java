package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class ry3 extends sy3 implements ut7 {
    public final xu b;
    public final py3 c;
    public final bz3 d;
    public final qy3 e;
    public final oy3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final iz3 r;

    public ry3(iz3 iz3Var, Context context) {
        super(context);
        this.r = iz3Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        xu xuVar = new xu((byte) 15, context, this);
        this.b = xuVar;
        py3 py3Var = new py3(this);
        this.c = py3Var;
        xuVar.setAdapter(py3Var);
        qy3 qy3Var = new qy3(this);
        this.e = qy3Var;
        xuVar.setLayoutManager(qy3Var);
        xuVar.i(new cs(this, (byte) 3));
        xuVar.setClipToPadding(true);
        xuVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        xuVar.setOnTouchListener(new h8(this, uVar, (byte) 3));
        xuVar.setOnItemClickListener(uVar);
        xuVar.setOnScrollListener(new lq2(this, (byte) 7));
        addView(xuVar, n0f.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = iz3.y1;
        bz3 bz3Var = new bz3(context, iz3Var.H0);
        this.d = bz3Var;
        bz3Var.x = new ga2(this, (byte) 22);
        bz3Var.a(2, false);
        addView(bz3Var, n0f.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        py3 py3Var = this.c;
        py3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            py3Var.F();
        }
        py3Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            xu xuVar = this.b;
            if (i < xuVar.getChildCount()) {
                Object tag = xuVar.getChildAt(i).getTag();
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
        this.d.setTranslationY(ul.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = iz3.y1;
        yt7.f(this.r.a).b(this, yt7.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = iz3.y1;
        yt7.f(this.r.a).n(this, yt7.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = iz3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, ul.n);
        super.onMeasure(i, i2);
    }
}
