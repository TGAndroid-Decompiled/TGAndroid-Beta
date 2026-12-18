package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class e24 extends f24 implements r18 {
    public final ev b;
    public final c24 c;
    public final o24 d;
    public final d24 e;
    public final a24 f;
    public final ArrayList h;
    public final ArrayList n;
    public final v24 r;

    public e24(v24 v24Var, Context context) {
        super(context);
        this.r = v24Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        ev evVar = new ev((byte) 15, context, this);
        this.b = evVar;
        c24 c24Var = new c24(this);
        this.c = c24Var;
        evVar.setAdapter(c24Var);
        d24 d24Var = new d24(this);
        this.e = d24Var;
        evVar.setLayoutManager(d24Var);
        evVar.i(new ls(this, (byte) 4));
        evVar.setClipToPadding(true);
        evVar.setVerticalScrollBarEnabled(false);
        t tVar = new t(this, (byte) 22);
        evVar.setOnTouchListener(new h8(this, tVar, (byte) 3));
        evVar.setOnItemClickListener(tVar);
        evVar.setOnScrollListener(new gs2(this, (byte) 7));
        addView(evVar, zdf.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = v24.B1;
        o24 o24Var = new o24(context, v24Var.K0);
        this.d = o24Var;
        o24Var.x = new ob2(this, (byte) 22);
        o24Var.a(2, false);
        addView(o24Var, zdf.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        c24 c24Var = this.c;
        c24Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.k1)) {
            c24Var.F();
        }
        c24Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            ev evVar = this.b;
            if (i < evVar.getChildCount()) {
                Object tag = evVar.getChildAt(i).getTag();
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
        this.d.setTranslationY(cm.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = v24.B1;
        v18.f(this.r.a).b(this, v18.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = v24.B1;
        v18.f(this.r.a).n(this, v18.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = v24.B1;
        int i4 = this.r.v0;
        setPadding(i4, 0, i4, cm.n);
        super.onMeasure(i, i2);
    }
}
