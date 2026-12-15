package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class jz3 extends kz3 implements nv7 {
    public final cv b;
    public final hz3 c;
    public final tz3 d;
    public final iz3 e;
    public final gz3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final a04 r;

    public jz3(a04 a04Var, Context context) {
        super(context);
        this.r = a04Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        cv cvVar = new cv((byte) 16, context, this);
        this.b = cvVar;
        hz3 hz3Var = new hz3(this);
        this.c = hz3Var;
        cvVar.setAdapter(hz3Var);
        iz3 iz3Var = new iz3(this);
        this.e = iz3Var;
        cvVar.setLayoutManager(iz3Var);
        cvVar.i(new ks(this, (byte) 3));
        cvVar.setClipToPadding(true);
        cvVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        cvVar.setOnTouchListener(new h8(this, uVar, (byte) 3));
        cvVar.setOnItemClickListener(uVar);
        cvVar.setOnScrollListener(new br2(this, (byte) 7));
        addView(cvVar, h3f.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = a04.y1;
        tz3 tz3Var = new tz3(context, a04Var.H0);
        this.d = tz3Var;
        tz3Var.x = new la2(this, (byte) 22);
        tz3Var.a(2, false);
        addView(tz3Var, h3f.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        hz3 hz3Var = this.c;
        hz3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            hz3Var.F();
        }
        hz3Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            cv cvVar = this.b;
            if (i < cvVar.getChildCount()) {
                Object tag = cvVar.getChildAt(i).getTag();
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
        this.d.setTranslationY(bm.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rv7.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = a04.y1;
        rv7.f(this.r.a).b(this, rv7.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = a04.y1;
        rv7.f(this.r.a).n(this, rv7.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = a04.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, bm.n);
        super.onMeasure(i, i2);
    }
}
