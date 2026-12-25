package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class k34 extends l34 implements r28 {
    public final ew b;
    public final i34 c;
    public final u34 d;
    public final j34 e;
    public final g34 f;
    public final ArrayList h;
    public final ArrayList n;
    public final b44 r;

    public k34(b44 b44Var, Context context) {
        super(context);
        this.r = b44Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        ew ewVar = new ew((byte) 15, context, this);
        this.b = ewVar;
        i34 i34Var = new i34(this);
        this.c = i34Var;
        ewVar.setAdapter(i34Var);
        j34 j34Var = new j34(this);
        this.e = j34Var;
        ewVar.setLayoutManager(j34Var);
        ewVar.i(new mt(this, (byte) 4));
        ewVar.setClipToPadding(true);
        ewVar.setVerticalScrollBarEnabled(false);
        t tVar = new t(this, (byte) 23);
        ewVar.setOnTouchListener(new h8(this, tVar, (byte) 3));
        ewVar.setOnItemClickListener(tVar);
        ewVar.setOnScrollListener(new zs2(this, (byte) 8));
        addView(ewVar, eff.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = b44.B1;
        u34 u34Var = new u34(context, b44Var.K0);
        this.d = u34Var;
        u34Var.x = new nc2(this, (byte) 22);
        u34Var.a(2, false);
        addView(u34Var, eff.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        i34 i34Var = this.c;
        i34Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.k1)) {
            i34Var.F();
        }
        i34Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            ew ewVar = this.b;
            if (i < ewVar.getChildCount()) {
                Object tag = ewVar.getChildAt(i).getTag();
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
        this.d.setTranslationY(cn.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v28.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = b44.B1;
        v28.f(this.r.a).b(this, v28.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = b44.B1;
        v28.f(this.r.a).n(this, v28.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = b44.B1;
        int i4 = this.r.v0;
        setPadding(i4, 0, i4, cn.n);
        super.onMeasure(i, i2);
    }
}
