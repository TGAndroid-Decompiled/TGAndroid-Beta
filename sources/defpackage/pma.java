package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
public final class pma extends nx0 implements ap7 {
    public final ry9 l1;
    public final s20 m1;
    public final Drawable n1;
    public TextView o1;
    public int p1;
    public boolean q1;
    public final oma r1;
    public int s1;

    public pma(Context context, oma omaVar, kqb kqbVar) {
        super(1, kqbVar, context, false);
        ep7.e().b(this, ep7.G4);
        this.r1 = omaVar;
        J();
        Drawable mutate = context.getResources().getDrawable(2131232747).mutate();
        this.n1 = mutate;
        int i = pqb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(pqb.v0(i, this.J0), PorterDuff.Mode.MULTIPLY));
        f36 f36Var = new f36((byte) 24, context, this);
        this.b = f36Var;
        f36Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.u0;
        viewGroup.setPadding(i2, 0, i2, 0);
        ry9 ry9Var = new ry9((byte) 3, context, this);
        this.l1 = ry9Var;
        getContext();
        ry9Var.setLayoutManager(new a66(1, false));
        s20 s20Var = new s20(this, context, (byte) 15);
        this.m1 = s20Var;
        ry9Var.setAdapter(s20Var);
        ry9Var.setVerticalScrollBarEnabled(false);
        ry9Var.setClipToPadding(false);
        ry9Var.setEnabled(true);
        nrb.l(ry9Var, 21, pqb.A5, kqbVar);
        ry9Var.setOnScrollListener(new cb8(this, (byte) 22));
        ry9Var.setOnItemClickListener(new b69(this, (byte) 9));
        this.b.addView(ry9Var, que.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, que.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        nrb.h(pqb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = pqb.Zi;
        nrb.X(textView, i3, null);
        textView.setGravity(17);
        hf0 f0 = pqb.f0(pqb.w0(null, i3, false) & 268435455, 0, -1);
        jrb g = nrb.g(i3, 15);
        textView.setBackground(f0);
        nrb.j(textView, f0, null, g, null);
        textView.setPadding(gl.M(33.0f), 0, gl.M(33.0f), 0);
        textView.setText(sc6.M0(2131752562, null).toUpperCase());
        textView.setTypeface(gl.o());
        b6Var.addView(textView, que.e(-2, -1, 51));
        LinearLayout j = ck9.j(context, 0);
        hf0 f02 = pqb.f0(pqb.w0(null, i3, false) & 268435455, 0, -1);
        jrb g2 = nrb.g(i3, 15);
        j.setBackground(f02);
        nrb.j(j, f02, null, g2, null);
        j.setPadding(gl.M(33.0f), 0, gl.M(33.0f), 0);
        b6Var.addView(j, que.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        km8.v(textView2, 1, 13.0f);
        nrb.X(textView2, pqb.cj, null);
        textView2.setGravity(17);
        int M = gl.M(11.0f);
        int i4 = pqb.bj;
        ShapeDrawable b0 = pqb.b0(M, pqb.w0(null, i4, false));
        jrb M2 = nrb.M(i4);
        textView2.setBackground(b0);
        nrb.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(gl.M(23.0f));
        textView2.setPadding(gl.M(8.0f), 0, gl.M(8.0f), gl.M(1.0f));
        TextView m = km8.m(j, textView2, que.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        nrb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(gl.M(8.0f));
        m.setText(sc6.M0(2131745360, null).toUpperCase());
        m.setTypeface(gl.o());
        j.addView(m, que.r(-2, -2, 16));
        nrb.h(i, kqbVar, b6Var);
        this.b.addView(b6Var, que.e(-1, 48, 83));
        textView.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        nrb.X(textView, pqb.q7, kqbVar);
        textView.setText(sc6.M0(2131744489, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final pma b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pma pmaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.c(new de6(me6.f(i5), (byte) 5));
                        }
                        pmaVar.dismiss();
                        return;
                    default:
                        pmaVar.dismiss();
                        return;
                }
            }
        });
        nrb.X(m, pqb.n5, kqbVar);
        m.setText(sc6.M0(2131751998, null).toUpperCase());
        j.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) {
            public final pma b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                pma pmaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.c(new de6(me6.f(i5), (byte) 5));
                        }
                        pmaVar.dismiss();
                        return;
                    default:
                        pmaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        s20Var.f();
    }

    public static le6 E0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = me6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (le6) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final boolean D() {
        return false;
    }

    public final void F0() {
        ry9 ry9Var = this.l1;
        if (ry9Var.getChildCount() <= 0) {
            int paddingTop = ry9Var.getPaddingTop();
            this.p1 = paddingTop;
            ry9Var.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = ry9Var.getChildAt(0);
        v89 v89Var = (v89) ry9Var.H(childAt);
        int top = childAt.getTop() - gl.M(8.0f);
        if (top > 0 && v89Var != null && v89Var.b() == 0) {
            i = top;
        }
        if (this.p1 != i) {
            this.p1 = i;
            ry9Var.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ep7.G4) {
            if (me6.g() == 0) {
                dismiss();
            } else {
                this.m1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        ep7.e().n(this, ep7.G4);
    }

    @Override
    public final void p0() {
        try {
            super.p0();
            int v0 = pqb.v0(pqb.h5, this.J0);
            Drawable drawable = this.n1;
            if (drawable != null && v0 != this.s1) {
                this.s1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
