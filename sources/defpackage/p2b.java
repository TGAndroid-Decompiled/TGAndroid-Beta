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
public final class p2b extends d01 implements a38 {
    public final tda k1;
    public final ma2 l1;
    public final Drawable m1;
    public TextView n1;
    public int o1;
    public boolean p1;
    public final o2b q1;
    public int r1;

    public p2b(Context context, o2b o2bVar, krd krdVar) {
        super(1, krdVar, context, false);
        e38.e().b(this, e38.M4);
        this.q1 = o2bVar;
        D();
        Drawable mutate = context.getResources().getDrawable(2131232760).mutate();
        this.m1 = mutate;
        int i = ord.b5;
        mutate.setColorFilter(new PorterDuffColorFilter(ord.u0(i, this.K0), PorterDuff.Mode.MULTIPLY));
        af6 af6Var = new af6((byte) 24, context, this);
        this.b = af6Var;
        af6Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.v0;
        viewGroup.setPadding(i2, 0, i2, 0);
        tda tdaVar = new tda((byte) 4, context, this);
        this.k1 = tdaVar;
        getContext();
        tdaVar.setLayoutManager(new xh6(1, false));
        ma2 ma2Var = new ma2(this, context, (byte) 14);
        this.l1 = ma2Var;
        tdaVar.setAdapter(ma2Var);
        tdaVar.setVerticalScrollBarEnabled(false);
        tdaVar.setClipToPadding(false);
        tdaVar.setEnabled(true);
        qsd.l(tdaVar, 21, ord.u5, krdVar);
        tdaVar.setOnScrollListener(new bk7(this, (byte) 26));
        tdaVar.setOnItemClickListener(new ig9(this, (byte) 11));
        this.b.addView(tdaVar, tzg.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231247);
        this.b.addView(view, tzg.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 27);
        qsd.h(ord.X5, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = ord.Ri;
        qsd.X(textView, i3, null);
        textView.setGravity(17);
        e4a d0 = ord.d0(ord.v0(null, i3, false) & 268435455, 0, -1);
        msd g = qsd.g(i3, 15);
        textView.setBackground(d0);
        qsd.j(textView, d0, null, g, null);
        textView.setPadding(an.M(33.0f), 0, an.M(33.0f), 0);
        textView.setText(qo6.M0(2131752532, null).toUpperCase());
        textView.setTypeface(an.o());
        b6Var.addView(textView, tzg.e(-2, -1, 51));
        LinearLayout j = de9.j(context, 0);
        e4a d02 = ord.d0(ord.v0(null, i3, false) & 268435455, 0, -1);
        msd g2 = qsd.g(i3, 15);
        j.setBackground(d02);
        qsd.j(j, d02, null, g2, null);
        j.setPadding(an.M(33.0f), 0, an.M(33.0f), 0);
        b6Var.addView(j, tzg.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        g19.w(textView2, 1, 13.0f);
        qsd.X(textView2, ord.Ui, null);
        textView2.setGravity(17);
        int M = an.M(11.0f);
        int i4 = ord.Ti;
        ShapeDrawable Z = ord.Z(M, ord.v0(null, i4, false));
        msd M2 = qsd.M(i4);
        textView2.setBackground(Z);
        qsd.j(textView2, Z, M2, null, null);
        textView2.setMinWidth(an.M(23.0f));
        textView2.setPadding(an.M(8.0f), 0, an.M(8.0f), an.M(1.0f));
        TextView l = de9.l(j, textView2, tzg.t(-2, 23, 16, 0, 0, 10, 0), context);
        l.setTextSize(1, 14.0f);
        qsd.X(l, i3, null);
        l.setGravity(17);
        l.setCompoundDrawablePadding(an.M(8.0f));
        l.setText(qo6.M0(2131745196, null).toUpperCase());
        l.setTypeface(an.o());
        j.addView(l, tzg.r(-2, -2, 16));
        qsd.h(i, krdVar, b6Var);
        this.b.addView(b6Var, tzg.e(-1, 48, 83));
        textView.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        qsd.X(textView, ord.k7, krdVar);
        textView.setText(qo6.M0(2131744293, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final p2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                p2b p2bVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new cq6(lq6.f(i5), (byte) 5));
                        }
                        p2bVar.dismiss();
                        return;
                    default:
                        p2bVar.dismiss();
                        return;
                }
            }
        });
        qsd.X(l, ord.h5, krdVar);
        l.setText(qo6.M0(2131751964, null).toUpperCase());
        j.setPadding(an.M(18.0f), 0, an.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) {
            public final p2b b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                p2b p2bVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new cq6(lq6.f(i5), (byte) 5));
                        }
                        p2bVar.dismiss();
                        return;
                    default:
                        p2bVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        ma2Var.f();
    }

    public static kq6 z0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = lq6.f(i2).M;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (kq6) arrayList.get(i);
            }
        }
        return null;
    }

    public final void A0() {
        tda tdaVar = this.k1;
        if (tdaVar.getChildCount() <= 0) {
            int paddingTop = tdaVar.getPaddingTop();
            this.o1 = paddingTop;
            tdaVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = tdaVar.getChildAt(0);
        yn9 yn9Var = (yn9) tdaVar.J(childAt);
        int top = childAt.getTop() - an.M(8.0f);
        if (top > 0 && yn9Var != null && yn9Var.b() == 0) {
            i = top;
        }
        if (this.o1 != i) {
            this.o1 = i;
            tdaVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.M4) {
            if (lq6.g() == 0) {
                dismiss();
            } else {
                this.l1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        e38.e().n(this, e38.M4);
    }

    @Override
    public final void m0() {
        try {
            super.m0();
            int u0 = ord.u0(ord.b5, this.K0);
            Drawable drawable = this.m1;
            if (drawable != null && u0 != this.r1) {
                this.r1 = u0;
                drawable.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final boolean z() {
        return false;
    }
}
