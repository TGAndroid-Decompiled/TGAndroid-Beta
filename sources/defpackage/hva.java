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
public final class hva extends ry0 implements tw7 {
    public final r6a h1;
    public final o82 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final gva n1;
    public int o1;

    public hva(Context context, gva gvaVar, k0c k0cVar) {
        super(1, k0cVar, context, false);
        xw7.e().b(this, xw7.L4);
        this.n1 = gvaVar;
        F();
        Drawable mutate = context.getResources().getDrawable(2131232759).mutate();
        this.j1 = mutate;
        int i = p0c.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(p0c.u0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        bm6 bm6Var = new bm6((byte) 23, context, this);
        this.b = bm6Var;
        bm6Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        r6a r6aVar = new r6a((byte) 4, context, this);
        this.h1 = r6aVar;
        getContext();
        r6aVar.setLayoutManager(new cc6(1, false));
        o82 o82Var = new o82(this, context, (byte) 14);
        this.i1 = o82Var;
        r6aVar.setAdapter(o82Var);
        r6aVar.setVerticalScrollBarEnabled(false);
        r6aVar.setClipToPadding(false);
        r6aVar.setEnabled(true);
        r1c.l(r6aVar, 21, p0c.u5, k0cVar);
        r6aVar.setOnScrollListener(new eq7(this, (byte) 25));
        r6aVar.setOnItemClickListener(new fe9(this, (byte) 10));
        this.b.addView(r6aVar, n6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231246);
        this.b.addView(view, n6f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        r1c.h(p0c.X5, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = p0c.Ri;
        r1c.X(textView, i3, null);
        textView.setGravity(17);
        tx9 d0 = p0c.d0(p0c.v0(null, i3, false) & 268435455, 0, -1);
        n1c g = r1c.g(i3, 15);
        textView.setBackground(d0);
        r1c.j(textView, d0, null, g, null);
        textView.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        textView.setText(wi6.M0(2131752564, null).toUpperCase());
        textView.setTypeface(bm.o());
        b6Var.addView(textView, n6f.e(-2, -1, 51));
        LinearLayout i4 = nu9.i(context, 0);
        tx9 d02 = p0c.d0(p0c.v0(null, i3, false) & 268435455, 0, -1);
        n1c g2 = r1c.g(i3, 15);
        i4.setBackground(d02);
        r1c.j(i4, d02, null, g2, null);
        i4.setPadding(bm.M(33.0f), 0, bm.M(33.0f), 0);
        b6Var.addView(i4, n6f.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        vu8.w(textView2, 1, 13.0f);
        r1c.X(textView2, p0c.Ui, null);
        textView2.setGravity(17);
        int M = bm.M(11.0f);
        int i5 = p0c.Ti;
        ShapeDrawable Z = p0c.Z(M, p0c.v0(null, i5, false));
        n1c M2 = r1c.M(i5);
        textView2.setBackground(Z);
        r1c.j(textView2, Z, M2, null, null);
        textView2.setMinWidth(bm.M(23.0f));
        textView2.setPadding(bm.M(8.0f), 0, bm.M(8.0f), bm.M(1.0f));
        TextView j = nu9.j(i4, textView2, n6f.t(-2, 23, 16, 0, 0, 10, 0), context);
        j.setTextSize(1, 14.0f);
        r1c.X(j, i3, null);
        j.setGravity(17);
        j.setCompoundDrawablePadding(bm.M(8.0f));
        j.setText(wi6.M0(2131745224, null).toUpperCase());
        j.setTypeface(bm.o());
        i4.addView(j, n6f.r(-2, -2, 16));
        r1c.h(i, k0cVar, b6Var);
        this.b.addView(b6Var, n6f.e(-1, 48, 83));
        textView.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        r1c.X(textView, p0c.k7, k0cVar);
        textView.setText(wi6.M0(2131744321, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final hva b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hva hvaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new hk6(qk6.f(i6), (byte) 5));
                        }
                        hvaVar.dismiss();
                        return;
                    default:
                        hvaVar.dismiss();
                        return;
                }
            }
        });
        r1c.X(j, p0c.h5, k0cVar);
        j.setText(wi6.M0(2131751997, null).toUpperCase());
        i4.setPadding(bm.M(18.0f), 0, bm.M(18.0f), 0);
        i4.setOnClickListener(new View.OnClickListener(this) {
            public final hva b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                hva hvaVar = this.b;
                switch (b) {
                    case 0:
                        for (int i6 = 0; i6 < 4; i6++) {
                            Utilities.d.b(new hk6(qk6.f(i6), (byte) 5));
                        }
                        hvaVar.dismiss();
                        return;
                    default:
                        hvaVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        o82Var.f();
    }

    public static pk6 z0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = qk6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (pk6) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final boolean A() {
        return false;
    }

    public final void A0() {
        r6a r6aVar = this.h1;
        if (r6aVar.getChildCount() <= 0) {
            int paddingTop = r6aVar.getPaddingTop();
            this.l1 = paddingTop;
            r6aVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = r6aVar.getChildAt(0);
        lh9 lh9Var = (lh9) r6aVar.J(childAt);
        int top = childAt.getTop() - bm.M(8.0f);
        if (top > 0 && lh9Var != null && lh9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            r6aVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.L4) {
            if (qk6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        xw7.e().n(this, xw7.L4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int u0 = p0c.u0(p0c.b5, this.H0);
            Drawable drawable = this.j1;
            if (drawable != null && u0 != this.o1) {
                this.o1 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
