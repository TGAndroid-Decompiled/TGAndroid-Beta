package defpackage;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ag9 extends FrameLayout implements tue {
    public int a;
    public nhd b;
    public lrc c;
    public krc d;
    public final FrameLayout e;
    public final pgf f;
    public final xp0 h;
    public kf1 n;
    public FrameLayout r;
    public k61 s;
    public final bg9 w;

    public ag9(bg9 bg9Var, Context context) {
        super(context);
        this.w = bg9Var;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        frameLayout.setPadding(0, pm.m, 0, 0);
        frameLayout.setClipToPadding(true);
        addView(frameLayout, g2i.e(-1, -1, 119));
        int i = bg9.u1;
        xp0 xp0Var = new xp0(context, bg9Var.K0);
        TextView textView = (TextView) xp0Var.b;
        this.h = xp0Var;
        xp0Var.e = new zf9(this, (byte) 0);
        if (bg9Var.n1) {
            textView.setText(rf6.M0(2131745763, null));
        } else if (bg9Var.o1) {
            textView.setText(rf6.M0(2131745724, null));
        } else {
            textView.setText(rf6.M0(2131745772, null));
        }
        ((ze0) xp0Var.d).a(ave.u0(ave.A6, bg9Var.K0));
        bwe.h(ave.b5, bg9Var.K0, xp0Var);
        addView(xp0Var, g2i.e(-1, -2, 55));
        pgf pgfVar = new pgf(context, bg9Var.a, 0, true, new un8(this, (byte) 9), new s09(this, (byte) 9), null, bg9Var.K0);
        this.f = pgfVar;
        pgfVar.setClipToPadding(false);
        pgfVar.i3.j1(true);
        pgfVar.setOnScrollListener(new q87(this, (byte) 16));
        frameLayout.addView(pgfVar, g2i.c(-1.0f, -1));
    }

    public final void a(int i) {
        boolean z;
        this.a = i;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.h.a(z);
        pgf pgfVar = this.f;
        if (pgfVar != null) {
            pgfVar.j3.O(true);
        }
    }

    public final void b(krc krcVar) {
        this.b = null;
        this.c = null;
        this.d = krcVar;
        this.f.j3.O(false);
        if (this.n != null) {
            pm.i3(new zf9(this, (byte) 1), 120L);
        }
    }

    @Override
    public final void updateColors() {
        ze0 ze0Var;
        try {
            xp0 xp0Var = this.h;
            if (xp0Var != null && (ze0Var = (ze0) xp0Var.d) != null) {
                int i = ave.A6;
                bg9 bg9Var = this.w;
                int i2 = bg9.u1;
                ze0Var.a(ave.u0(i, bg9Var.K0));
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
