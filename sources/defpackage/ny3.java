package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
public final class ny3 extends oy3 implements nt7 {
    public final su b;
    public final ly3 c;
    public final xy3 d;
    public final my3 e;
    public final ky3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final ez3 r;

    public ny3(ez3 ez3Var, Context context) {
        super(context);
        this.r = ez3Var;
        this.f = new Object();
        this.h = new ArrayList();
        this.n = new ArrayList();
        su suVar = new su((byte) 15, context, this);
        this.b = suVar;
        ly3 ly3Var = new ly3(this);
        this.c = ly3Var;
        suVar.setAdapter(ly3Var);
        my3 my3Var = new my3(this);
        this.e = my3Var;
        suVar.setLayoutManager(my3Var);
        suVar.i(new xr(this, (byte) 3));
        suVar.setClipToPadding(true);
        suVar.setVerticalScrollBarEnabled(false);
        u uVar = new u(this, (byte) 22);
        suVar.setOnTouchListener(new g8(this, uVar, (byte) 3));
        suVar.setOnItemClickListener(uVar);
        suVar.setOnScrollListener(new hq2(this, (byte) 7));
        addView(suVar, j0f.d(-1, -1.0f, 119, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = ez3.y1;
        xy3 xy3Var = new xy3(context, ez3Var.H0);
        this.d = xy3Var;
        xy3Var.x = new ba2(this, (byte) 22);
        xy3Var.a(2, false);
        addView(xy3Var, j0f.e(-1, -2, 48));
    }

    @Override
    public final void a(int i) {
        ly3 ly3Var = this.c;
        ly3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            ly3Var.F();
        }
        ly3Var.G(null);
    }

    @Override
    public final float b() {
        View childAt;
        int i = 0;
        while (true) {
            su suVar = this.b;
            if (i < suVar.getChildCount()) {
                Object tag = suVar.getChildAt(i).getTag();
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
        this.d.setTranslationY(pl.M(10.0f) + max);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.Z0) {
            this.c.H(true);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = ez3.y1;
        rt7.f(this.r.a).b(this, rt7.Z0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = ez3.y1;
        rt7.f(this.r.a).n(this, rt7.Z0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        int i3 = ez3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, pl.n);
        super.onMeasure(i, i2);
    }
}
