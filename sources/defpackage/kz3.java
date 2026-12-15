package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class kz3 extends lz3 implements ov7 {
    public final cv b;
    public final iz3 c;
    public final uz3 d;
    public final jz3 e;
    public final hz3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final b04 r;

    public kz3(b04 b04Var, Context context) {
        super(context);
        this.r = b04Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        cv cvVar = new cv((byte) 16, context, this);
        this.b = cvVar;
        iz3 iz3Var = new iz3(this);
        this.c = iz3Var;
        cvVar.setAdapter(iz3Var);
        jz3 jz3Var = new jz3(this);
        this.e = jz3Var;
        cvVar.setLayoutManager(jz3Var);
        cvVar.i(new ks(this, (byte) 3));
        cvVar.setClipToPadding(true);
        cvVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        cvVar.setOnTouchListener(new h8(this, uVar, (byte) 3));
        cvVar.setOnItemClickListener(uVar);
        cvVar.setOnScrollListener(new br2(this, (byte) 7));
        addView(cvVar, j3f.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = b04.y1;
        uz3 uz3Var = new uz3(context, b04Var.H0);
        this.d = uz3Var;
        uz3Var.x = new la2(this, (byte) 22);
        uz3Var.a(2, false);
        addView(uz3Var, j3f.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        iz3 iz3Var = this.c;
        iz3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            iz3Var.F();
        }
        iz3Var.G(null);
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
        if (i == sv7.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = b04.y1;
        sv7.f(this.r.a).b(this, sv7.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = b04.y1;
        sv7.f(this.r.a).n(this, sv7.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = b04.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, bm.n);
        super.onMeasure(i, i2);
    }
}
