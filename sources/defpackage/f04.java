package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class f04 extends g04 implements ax7 {
    public final ov b;
    public final d04 c;
    public final p04 d;
    public final e04 e;
    public final ll2 f;
    public final ArrayList h;
    public final ArrayList n;
    public final w04 r;

    public f04(w04 w04Var, Context context) {
        super(context);
        this.r = w04Var;
        this.f = new ll2((byte) 20);
        this.h = new ArrayList();
        this.n = new ArrayList();
        ov ovVar = new ov((byte) 15, context, this);
        this.b = ovVar;
        d04 d04Var = new d04(this);
        this.c = d04Var;
        ovVar.setAdapter(d04Var);
        e04 e04Var = new e04(this);
        this.e = e04Var;
        ovVar.setLayoutManager(e04Var);
        ovVar.i(new ws(this, (byte) 5));
        ovVar.setClipToPadding(true);
        ovVar.setVerticalScrollBarEnabled(false);
        t tVar = new t(this, (byte) 23);
        ovVar.setOnTouchListener(new f8(this, tVar, (byte) 3));
        ovVar.setOnItemClickListener(tVar);
        ovVar.setOnScrollListener(new fq2(this, (byte) 8));
        addView(ovVar, euh.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = w04.B1;
        p04 p04Var = new p04(context, w04Var.K0);
        this.d = p04Var;
        p04Var.x = new ga2(this, (byte) 22);
        p04Var.a(2, false);
        addView(p04Var, euh.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        d04 d04Var = this.c;
        d04Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.k1)) {
            d04Var.F();
        }
        d04Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            ov ovVar = this.b;
            if (i < ovVar.getChildCount()) {
                Object tag = ovVar.getChildAt(i).getTag();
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
        this.d.setTranslationY(nm.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = w04.B1;
        ex7.f(this.r.a).b(this, ex7.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = w04.B1;
        ex7.f(this.r.a).n(this, ex7.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = w04.B1;
        int i4 = this.r.v0;
        setPadding(i4, 0, i4, nm.n);
        super.onMeasure(i, i2);
    }
}
