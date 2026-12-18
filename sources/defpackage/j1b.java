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
public final class j1b extends jz0 implements r18 {
    public final mca k1;
    public final w92 l1;
    public final Drawable m1;
    public TextView n1;
    public int o1;
    public boolean p1;
    public final i1b q1;
    public int r1;

    public j1b(Context context, i1b i1bVar, f6c f6cVar) {
        super(1, f6cVar, context, false);
        v18.e().b(this, v18.I4);
        this.q1 = i1bVar;
        D();
        Drawable mutate = context.getResources().getDrawable(2131232759).mutate();
        this.m1 = mutate;
        int i = j6c.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(j6c.u0(i, this.K0), PorterDuff.Mode.MULTIPLY));
        la6 la6Var = new la6((byte) 25, context, this);
        this.b = la6Var;
        la6Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        mca mcaVar = new mca((byte) 4, context, this);
        this.k1 = mcaVar;
        getContext();
        mcaVar.setLayoutManager(new ug6(1, false));
        w92 w92Var = new w92(this, context, (byte) 14);
        this.l1 = w92Var;
        mcaVar.setAdapter(w92Var);
        mcaVar.setVerticalScrollBarEnabled(false);
        mcaVar.setClipToPadding(false);
        mcaVar.setEnabled(true);
        m7c.l(mcaVar, 21, j6c.u5, f6cVar);
        mcaVar.setOnScrollListener(new xu7(this, (byte) 25));
        mcaVar.setOnItemClickListener(new fj9(this, (byte) 10));
        this.b.addView(mcaVar, zdf.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231246);
        this.b.addView(view, zdf.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        m7c.h(j6c.X5, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = j6c.Ri;
        m7c.X(textView, i3, null);
        textView.setGravity(17);
        w2a c0 = j6c.c0(j6c.v0(null, i3, false) & 268435455, 0, -1);
        i7c g = m7c.g(i3, 15);
        textView.setBackground(c0);
        m7c.j(textView, c0, null, g, null);
        textView.setPadding(cm.M(33.0f), 0, cm.M(33.0f), 0);
        textView.setText(on6.M0(2131752564, null).toUpperCase());
        textView.setTypeface(cm.o());
        b6Var.addView(textView, zdf.e(-2, -1, 51));
        LinearLayout k = le9.k(context, 0);
        w2a c02 = j6c.c0(j6c.v0(null, i3, false) & 268435455, 0, -1);
        i7c g2 = m7c.g(i3, 15);
        k.setBackground(c02);
        m7c.j(k, c02, null, g2, null);
        k.setPadding(cm.M(33.0f), 0, cm.M(33.0f), 0);
        b6Var.addView(k, zdf.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        wz8.w(textView2, 1, 13.0f);
        m7c.X(textView2, j6c.Ui, null);
        textView2.setGravity(17);
        int M = cm.M(11.0f);
        int i4 = j6c.Ti;
        ShapeDrawable Y = j6c.Y(M, j6c.v0(null, i4, false));
        i7c M2 = m7c.M(i4);
        textView2.setBackground(Y);
        m7c.j(textView2, Y, M2, null, null);
        textView2.setMinWidth(cm.M(23.0f));
        textView2.setPadding(cm.M(8.0f), 0, cm.M(8.0f), cm.M(1.0f));
        TextView m = wz8.m(k, textView2, zdf.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        m7c.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(cm.M(8.0f));
        m.setText(on6.M0(2131745238, null).toUpperCase());
        m.setTypeface(cm.o());
        k.addView(m, zdf.r(-2, -2, 16));
        m7c.h(i, f6cVar, b6Var);
        this.b.addView(b6Var, zdf.e(-1, 48, 83));
        textView.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
        m7c.X(textView, j6c.k7, f6cVar);
        textView.setText(on6.M0(2131744364, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final j1b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                j1b j1bVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new ap6(jp6.f(i5), (byte) 5));
                        }
                        j1bVar.dismiss();
                        return;
                    default:
                        j1bVar.dismiss();
                        return;
                }
            }
        });
        m7c.X(m, j6c.h5, f6cVar);
        m.setText(on6.M0(2131752000, null).toUpperCase());
        k.setPadding(cm.M(18.0f), 0, cm.M(18.0f), 0);
        k.setOnClickListener(new View.OnClickListener(this) {
            public final j1b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                j1b j1bVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new ap6(jp6.f(i5), (byte) 5));
                        }
                        j1bVar.dismiss();
                        return;
                    default:
                        j1bVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        w92Var.f();
    }

    public static ip6 x0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = jp6.f(i2).M;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (ip6) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.I4) {
            if (jp6.g() == 0) {
                dismiss();
            } else {
                this.l1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        v18.e().n(this, v18.I4);
    }

    @Override
    public final void k0() {
        try {
            super.k0();
            int u0 = j6c.u0(j6c.b5, this.K0);
            Drawable drawable = this.m1;
            if (drawable != null && u0 != this.r1) {
                this.r1 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public final void y0() {
        mca mcaVar = this.k1;
        if (mcaVar.getChildCount() <= 0) {
            int paddingTop = mcaVar.getPaddingTop();
            this.o1 = paddingTop;
            mcaVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = mcaVar.getChildAt(0);
        lm9 lm9Var = (lm9) mcaVar.J(childAt);
        int top = childAt.getTop() - cm.M(8.0f);
        if (top > 0 && lm9Var != null && lm9Var.b() == 0) {
            i = top;
        }
        if (this.o1 != i) {
            this.o1 = i;
            mcaVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
