package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class ly3 extends my3 implements as7 {
    public final ru b;
    public final jy3 c;
    public final vy3 d;
    public final ky3 e;
    public final iy3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final cz3 r;

    public ly3(cz3 cz3Var, Context context) {
        super(context);
        this.r = cz3Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        ru ruVar = new ru((byte) 15, context, this);
        this.b = ruVar;
        jy3 jy3Var = new jy3(this);
        this.c = jy3Var;
        ruVar.setAdapter(jy3Var);
        ky3 ky3Var = new ky3(this);
        this.e = ky3Var;
        ruVar.setLayoutManager(ky3Var);
        ruVar.i(new wr(this, (byte) 3));
        ruVar.setClipToPadding(true);
        ruVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        ruVar.setOnTouchListener(new f8(this, uVar, (byte) 3));
        ruVar.setOnItemClickListener(uVar);
        ruVar.setOnScrollListener(new gq2(this, (byte) 7));
        addView(ruVar, tye.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = cz3.y1;
        vy3 vy3Var = new vy3(context, cz3Var.H0);
        this.d = vy3Var;
        vy3Var.x = new ba2(this, (byte) 22);
        vy3Var.a(2, false);
        addView(vy3Var, tye.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        jy3 jy3Var = this.c;
        jy3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            jy3Var.F();
        }
        jy3Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            ru ruVar = this.b;
            if (i < ruVar.getChildCount()) {
                Object tag = ruVar.getChildAt(i).getTag();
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
        this.d.setTranslationY(ol.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.X0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = cz3.y1;
        es7.f(this.r.a).b(this, es7.X0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = cz3.y1;
        es7.f(this.r.a).n(this, es7.X0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = cz3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, ol.n);
        super.onMeasure(i, i2);
    }
}
