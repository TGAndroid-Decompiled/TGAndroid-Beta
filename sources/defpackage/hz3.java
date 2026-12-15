package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class hz3 extends iz3 implements kv7 {
    public final cv b;
    public final fz3 c;
    public final rz3 d;
    public final gz3 e;
    public final ez3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final yz3 r;

    public hz3(yz3 yz3Var, Context context) {
        super(context);
        this.r = yz3Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        cv cvVar = new cv((byte) 16, context, this);
        this.b = cvVar;
        fz3 fz3Var = new fz3(this);
        this.c = fz3Var;
        cvVar.setAdapter(fz3Var);
        gz3 gz3Var = new gz3(this);
        this.e = gz3Var;
        cvVar.setLayoutManager(gz3Var);
        cvVar.i(new ks(this, (byte) 3));
        cvVar.setClipToPadding(true);
        cvVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        cvVar.setOnTouchListener(new h8(this, uVar, (byte) 3));
        cvVar.setOnItemClickListener(uVar);
        cvVar.setOnScrollListener(new br2(this, (byte) 7));
        addView(cvVar, x2f.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = yz3.y1;
        rz3 rz3Var = new rz3(context, yz3Var.H0);
        this.d = rz3Var;
        rz3Var.x = new la2(this, (byte) 22);
        rz3Var.a(2, false);
        addView(rz3Var, x2f.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        fz3 fz3Var = this.c;
        fz3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            fz3Var.F();
        }
        fz3Var.G(null);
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
        if (i == ov7.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = yz3.y1;
        ov7.f(this.r.a).b(this, ov7.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = yz3.y1;
        ov7.f(this.r.a).n(this, ov7.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = yz3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, bm.n);
        super.onMeasure(i, i2);
    }
}
