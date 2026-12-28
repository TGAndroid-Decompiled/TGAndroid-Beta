package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class e04 extends f04 implements uv7 {
    public final ov b;
    public final c04 c;
    public final o04 d;
    public final d04 e;
    public final kl2 f;
    public final ArrayList h;
    public final ArrayList n;
    public final v04 r;

    public e04(v04 v04Var, Context context) {
        super(context);
        this.r = v04Var;
        this.f = new kl2((byte) 20);
        this.h = new ArrayList();
        this.n = new ArrayList();
        ov ovVar = new ov((byte) 15, context, this);
        this.b = ovVar;
        c04 c04Var = new c04(this);
        this.c = c04Var;
        ovVar.setAdapter(c04Var);
        d04 d04Var = new d04(this);
        this.e = d04Var;
        ovVar.setLayoutManager(d04Var);
        ovVar.i(new ws(this, (byte) 5));
        ovVar.setClipToPadding(true);
        ovVar.setVerticalScrollBarEnabled(false);
        t tVar = new t(this, (byte) 23);
        ovVar.setOnTouchListener(new f8(this, tVar, (byte) 3));
        ovVar.setOnItemClickListener(tVar);
        ovVar.setOnScrollListener(new eq2(this, (byte) 8));
        addView(ovVar, nqh.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = v04.B1;
        o04 o04Var = new o04(context, v04Var.K0);
        this.d = o04Var;
        o04Var.x = new fa2(this, (byte) 22);
        o04Var.a(2, false);
        addView(o04Var, nqh.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        c04 c04Var = this.c;
        c04Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.k1)) {
            c04Var.F();
        }
        c04Var.G(null);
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
        if (i == yv7.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = v04.B1;
        yv7.f(this.r.a).b(this, yv7.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = v04.B1;
        yv7.f(this.r.a).n(this, yv7.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = v04.B1;
        int i4 = this.r.v0;
        setPadding(i4, 0, i4, nm.n);
        super.onMeasure(i, i2);
    }
}
