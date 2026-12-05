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
public final class ara extends ly0 implements nt7 {
    public final y2a h1;
    public final q30 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final zqa n1;
    public int o1;

    public ara(Context context, zqa zqaVar, hvb hvbVar) {
        super(1, hvbVar, context, false);
        rt7.e().b(this, rt7.I4);
        this.n1 = zqaVar;
        F();
        Drawable mutate = context.getResources().getDrawable(2131232752).mutate();
        this.j1 = mutate;
        int i = lvb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(lvb.v0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        k66 k66Var = new k66((byte) 24, context, this);
        this.b = k66Var;
        k66Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        y2a y2aVar = new y2a((byte) 3, context, this);
        this.h1 = y2aVar;
        getContext();
        y2aVar.setLayoutManager(new g96(1, false));
        q30 q30Var = new q30(this, context, (byte) 15);
        this.i1 = q30Var;
        y2aVar.setAdapter(q30Var);
        y2aVar.setVerticalScrollBarEnabled(false);
        y2aVar.setClipToPadding(false);
        y2aVar.setEnabled(true);
        jwb.l(y2aVar, 21, lvb.A5, hvbVar);
        y2aVar.setOnScrollListener(new qr7(this, (byte) 24));
        y2aVar.setOnItemClickListener(new la9(this, (byte) 9));
        this.b.addView(y2aVar, j0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, j0f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        jwb.h(lvb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = lvb.Zi;
        jwb.X(textView, i3, null);
        textView.setGravity(17);
        fg0 f0 = lvb.f0(lvb.w0(null, i3, false) & 268435455, 0, -1);
        fwb g = jwb.g(i3, 15);
        textView.setBackground(f0);
        jwb.j(textView, f0, null, g, null);
        textView.setPadding(pl.M(33.0f), 0, pl.M(33.0f), 0);
        textView.setText(ag6.M0(2131752562, null).toUpperCase());
        textView.setTypeface(pl.o());
        b6Var.addView(textView, j0f.e(-2, -1, 51));
        LinearLayout i4 = io9.i(context, 0);
        fg0 f02 = lvb.f0(lvb.w0(null, i3, false) & 268435455, 0, -1);
        fwb g2 = jwb.g(i3, 15);
        i4.setBackground(f02);
        jwb.j(i4, f02, null, g2, null);
        i4.setPadding(pl.M(33.0f), 0, pl.M(33.0f), 0);
        b6Var.addView(i4, j0f.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        xq8.v(textView2, 1, 13.0f);
        jwb.X(textView2, lvb.cj, null);
        textView2.setGravity(17);
        int M = pl.M(11.0f);
        int i5 = lvb.bj;
        ShapeDrawable b0 = lvb.b0(M, lvb.w0(null, i5, false));
        fwb M2 = jwb.M(i5);
        textView2.setBackground(b0);
        jwb.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(pl.M(23.0f));
        textView2.setPadding(pl.M(8.0f), 0, pl.M(8.0f), pl.M(1.0f));
        TextView m = xq8.m(i4, textView2, j0f.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        jwb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(pl.M(8.0f));
        m.setText(ag6.M0(2131745312, null).toUpperCase());
        m.setTypeface(pl.o());
        i4.addView(m, j0f.r(-2, -2, 16));
        jwb.h(i, hvbVar, b6Var);
        this.b.addView(b6Var, j0f.e(-1, 48, 83));
        textView.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        jwb.X(textView, lvb.q7, hvbVar);
        textView.setText(ag6.M0(2131744438, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final ara b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ara araVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new lh6(uh6.f(i6), (byte) 5));
                        }
                        araVar.dismiss();
                        return;
                    default:
                        araVar.dismiss();
                        return;
                }
            }
        });
        jwb.X(m, lvb.n5, hvbVar);
        m.setText(ag6.M0(2131751998, null).toUpperCase());
        i4.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
        i4.setOnClickListener(new View.OnClickListener(this) {
            public final ara b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                ara araVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new lh6(uh6.f(i6), (byte) 5));
                        }
                        araVar.dismiss();
                        return;
                    default:
                        araVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        q30Var.f();
    }

    public static th6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = uh6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (th6) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.I4) {
            if (uh6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        rt7.e().n(this, rt7.I4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int v0 = lvb.v0(lvb.h5, this.H0);
            Drawable drawable = this.j1;
            if (drawable != null && v0 != this.o1) {
                this.o1 = v0;
                drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }

    public final void z0() {
        y2a y2aVar = this.h1;
        if (y2aVar.getChildCount() <= 0) {
            int paddingTop = y2aVar.getPaddingTop();
            this.l1 = paddingTop;
            y2aVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = y2aVar.getChildAt(0);
        dd9 dd9Var = (dd9) y2aVar.H(childAt);
        int top = childAt.getTop() - pl.M(8.0f);
        if (top > 0 && dd9Var != null && dd9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            y2aVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
