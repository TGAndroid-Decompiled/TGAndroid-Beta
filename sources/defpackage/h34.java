package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class h34 extends i34 implements a38 {
    public final cw b;
    public final f34 c;
    public final r34 d;
    public final g34 e;
    public final d34 f;
    public final ArrayList h;
    public final ArrayList n;
    public final y34 r;

    public h34(y34 y34Var, Context context) {
        super(context);
        this.r = y34Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        cw cwVar = new cw((byte) 15, context, this);
        this.b = cwVar;
        f34 f34Var = new f34(this);
        this.c = f34Var;
        cwVar.setAdapter(f34Var);
        g34 g34Var = new g34(this);
        this.e = g34Var;
        cwVar.setLayoutManager(g34Var);
        cwVar.i(new kt(this, (byte) 5));
        cwVar.setClipToPadding(true);
        cwVar.setVerticalScrollBarEnabled(false);
        t tVar = new t(this, (byte) 23);
        cwVar.setOnTouchListener(new h8(this, tVar, (byte) 3));
        cwVar.setOnItemClickListener(tVar);
        cwVar.setOnScrollListener(new ts2(this, (byte) 8));
        addView(cwVar, tzg.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = y34.B1;
        r34 r34Var = new r34(context, y34Var.K0);
        this.d = r34Var;
        r34Var.x = new hc2(this, (byte) 22);
        r34Var.a(2, false);
        addView(r34Var, tzg.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        f34 f34Var = this.c;
        f34Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.k1)) {
            f34Var.F();
        }
        f34Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            cw cwVar = this.b;
            if (i < cwVar.getChildCount()) {
                Object tag = cwVar.getChildAt(i).getTag();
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
        this.d.setTranslationY(an.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = y34.B1;
        e38.f(this.r.a).b(this, e38.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = y34.B1;
        e38.f(this.r.a).n(this, e38.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = y34.B1;
        int i4 = this.r.v0;
        setPadding(i4, 0, i4, an.n);
        super.onMeasure(i, i2);
    }
}
