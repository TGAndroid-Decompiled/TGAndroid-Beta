package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class sx3 extends tx3 implements jr7 {
    public final eu b;
    public final qx3 c;
    public final cy3 d;
    public final rx3 e;
    public final ox3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final jy3 r;

    public sx3(jy3 jy3Var, Context context) {
        super(context);
        this.r = jy3Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        eu euVar = new eu((byte) 15, context, this);
        this.b = euVar;
        qx3 qx3Var = new qx3(this);
        this.c = qx3Var;
        euVar.setAdapter(qx3Var);
        rx3 rx3Var = new rx3(this);
        this.e = rx3Var;
        euVar.setLayoutManager(rx3Var);
        euVar.i(new jr(this, (byte) 3));
        euVar.setClipToPadding(true);
        euVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        euVar.setOnTouchListener(new f8(this, uVar, (byte) 3));
        euVar.setOnItemClickListener(uVar);
        euVar.setOnScrollListener(new tp2(this, (byte) 7));
        addView(euVar, uxe.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = jy3.y1;
        cy3 cy3Var = new cy3(context, jy3Var.H0);
        this.d = cy3Var;
        cy3Var.x = new o92(this, (byte) 22);
        cy3Var.a(2, false);
        addView(cy3Var, uxe.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        qx3 qx3Var = this.c;
        qx3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            qx3Var.F();
        }
        qx3Var.G(null);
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
        if (i == nr7.X0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = jy3.y1;
        nr7.f(this.r.a).b(this, nr7.X0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = jy3.y1;
        nr7.f(this.r.a).n(this, nr7.X0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = jy3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, gl.n);
        super.onMeasure(i, i2);
    }
}
