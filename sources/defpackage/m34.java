package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class m34 extends n34 implements f38 {
    public final ew b;
    public final k34 c;
    public final w34 d;
    public final l34 e;
    public final i34 f;
    public final ArrayList h;
    public final ArrayList n;
    public final d44 r;

    public m34(d44 d44Var, Context context) {
        super(context);
        this.r = d44Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        ew ewVar = new ew((byte) 15, context, this);
        this.b = ewVar;
        k34 k34Var = new k34(this);
        this.c = k34Var;
        ewVar.setAdapter(k34Var);
        l34 l34Var = new l34(this);
        this.e = l34Var;
        ewVar.setLayoutManager(l34Var);
        ewVar.i(new mt(this, (byte) 4));
        ewVar.setClipToPadding(true);
        ewVar.setVerticalScrollBarEnabled(false);
        t tVar = new t(this, (byte) 23);
        ewVar.setOnTouchListener(new h8(this, tVar, (byte) 3));
        ewVar.setOnItemClickListener(tVar);
        ewVar.setOnScrollListener(new bt2(this, (byte) 8));
        addView(ewVar, mgf.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = d44.B1;
        w34 w34Var = new w34(context, d44Var.K0);
        this.d = w34Var;
        w34Var.x = new pc2(this, (byte) 22);
        w34Var.a(2, false);
        addView(w34Var, mgf.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        k34 k34Var = this.c;
        k34Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.k1)) {
            k34Var.F();
        }
        k34Var.G(null);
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
        if (i == j38.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = d44.B1;
        j38.f(this.r.a).b(this, j38.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = d44.B1;
        j38.f(this.r.a).n(this, j38.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = d44.B1;
        int i4 = this.r.v0;
        setPadding(i4, 0, i4, cn.n);
        super.onMeasure(i, i2);
    }
}
