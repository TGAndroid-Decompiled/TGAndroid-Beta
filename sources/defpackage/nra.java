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
public final class nra extends qy0 implements ut7 {
    public final j3a h1;
    public final v30 i1;
    public final Drawable j1;
    public TextView k1;
    public int l1;
    public boolean m1;
    public final mra n1;
    public int o1;

    public nra(Context context, mra mraVar, nvb nvbVar) {
        super(1, nvbVar, context, false);
        yt7.e().b(this, yt7.I4);
        this.n1 = mraVar;
        F();
        Drawable mutate = context.getResources().getDrawable(2131232752).mutate();
        this.j1 = mutate;
        int i = svb.h5;
        mutate.setColorFilter(new PorterDuffColorFilter(svb.w0(i, this.H0), PorterDuff.Mode.MULTIPLY));
        p66 p66Var = new p66((byte) 24, context, this);
        this.b = p66Var;
        p66Var.setWillNotDraw(false);
        ViewGroup viewGroup = this.b;
        int i2 = this.s0;
        viewGroup.setPadding(i2, 0, i2, 0);
        j3a j3aVar = new j3a((byte) 3, context, this);
        this.h1 = j3aVar;
        getContext();
        j3aVar.setLayoutManager(new l96(1, false));
        v30 v30Var = new v30(this, context, (byte) 15);
        this.i1 = v30Var;
        j3aVar.setAdapter(v30Var);
        j3aVar.setVerticalScrollBarEnabled(false);
        j3aVar.setClipToPadding(false);
        j3aVar.setEnabled(true);
        qwb.l(j3aVar, 21, svb.A5, nvbVar);
        j3aVar.setOnScrollListener(new wr7(this, (byte) 24));
        j3aVar.setOnItemClickListener(new ua9(this, (byte) 9));
        this.b.addView(j3aVar, n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
        View view = new View(context);
        view.setBackgroundResource(2131231244);
        this.b.addView(view, n0f.d(-1, 3.0f, 83, 0.0f, 0.0f, 0.0f, 48.0f));
        b6 b6Var = new b6(context, (byte) 26);
        qwb.h(svb.d6, null, b6Var);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 14.0f);
        int i3 = svb.Xi;
        qwb.X(textView, i3, null);
        textView.setGravity(17);
        kg0 f0 = svb.f0(svb.x0(null, i3, false) & 268435455, 0, -1);
        mwb g = qwb.g(i3, 15);
        textView.setBackground(f0);
        qwb.j(textView, f0, null, g, null);
        textView.setPadding(ul.M(33.0f), 0, ul.M(33.0f), 0);
        textView.setText(fg6.M0(2131752563, null).toUpperCase());
        textView.setTypeface(ul.o());
        b6Var.addView(textView, n0f.e(-2, -1, 51));
        LinearLayout j = to9.j(context, 0);
        kg0 f02 = svb.f0(svb.x0(null, i3, false) & 268435455, 0, -1);
        mwb g2 = qwb.g(i3, 15);
        j.setBackground(f02);
        qwb.j(j, f02, null, g2, null);
        j.setPadding(ul.M(33.0f), 0, ul.M(33.0f), 0);
        b6Var.addView(j, n0f.e(-2, -1, 53));
        TextView textView2 = new TextView(context);
        er8.v(textView2, 1, 13.0f);
        qwb.X(textView2, svb.aj, null);
        textView2.setGravity(17);
        int M = ul.M(11.0f);
        int i4 = svb.Zi;
        ShapeDrawable b0 = svb.b0(M, svb.x0(null, i4, false));
        mwb M2 = qwb.M(i4);
        textView2.setBackground(b0);
        qwb.j(textView2, b0, M2, null, null);
        textView2.setMinWidth(ul.M(23.0f));
        textView2.setPadding(ul.M(8.0f), 0, ul.M(8.0f), ul.M(1.0f));
        TextView m = er8.m(j, textView2, n0f.t(-2, 23, 16, 0, 0, 10, 0), context);
        m.setTextSize(1, 14.0f);
        qwb.X(m, i3, null);
        m.setGravity(17);
        m.setCompoundDrawablePadding(ul.M(8.0f));
        m.setText(fg6.M0(2131745313, null).toUpperCase());
        m.setTypeface(ul.o());
        j.addView(m, n0f.r(-2, -2, 16));
        qwb.h(i, nvbVar, b6Var);
        this.b.addView(b6Var, n0f.e(-1, 48, 83));
        textView.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        qwb.X(textView, svb.q7, nvbVar);
        textView.setText(fg6.M0(2131744439, null));
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final nra b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                nra nraVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new qh6(zh6.f(i5), (byte) 5));
                        }
                        nraVar.dismiss();
                        return;
                    default:
                        nraVar.dismiss();
                        return;
                }
            }
        });
        qwb.X(m, svb.n5, nvbVar);
        m.setText(fg6.M0(2131751999, null).toUpperCase());
        j.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
        j.setOnClickListener(new View.OnClickListener(this) {
            public final nra b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                byte b = r2;
                nra nraVar = this.b;
                switch (b) {
                    case 0:
                        for (int i5 = 0; i5 < 4; i5++) {
                            Utilities.d.b(new qh6(zh6.f(i5), (byte) 5));
                        }
                        nraVar.dismiss();
                        return;
                    default:
                        nraVar.dismiss();
                        return;
                }
            }
        });
        textView2.setVisibility(8);
        v30Var.f();
    }

    public static yh6 y0(int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            ArrayList arrayList = zh6.f(i2).J;
            if (i >= arrayList.size()) {
                i -= arrayList.size();
            } else {
                return (yh6) arrayList.get(i);
            }
        }
        return null;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.I4) {
            if (zh6.g() == 0) {
                dismiss();
            } else {
                this.i1.f();
            }
        }
    }

    @Override
    public final void dismiss() {
        super.dismiss();
        yt7.e().n(this, yt7.I4);
    }

    @Override
    public final void l0() {
        try {
            super.l0();
            int w0 = svb.w0(svb.h5, this.H0);
            Drawable drawable = this.j1;
            if (drawable != null && w0 != this.o1) {
                this.o1 = w0;
                drawable.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY));
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public final void z0() {
        j3a j3aVar = this.h1;
        if (j3aVar.getChildCount() <= 0) {
            int paddingTop = j3aVar.getPaddingTop();
            this.l1 = paddingTop;
            j3aVar.setTopGlowOffset(paddingTop);
            this.b.invalidate();
            return;
        }
        int i = 0;
        View childAt = j3aVar.getChildAt(0);
        md9 md9Var = (md9) j3aVar.H(childAt);
        int top = childAt.getTop() - ul.M(8.0f);
        if (top > 0 && md9Var != null && md9Var.b() == 0) {
            i = top;
        }
        if (this.l1 != i) {
            this.l1 = i;
            j3aVar.setTopGlowOffset(i);
            this.b.invalidate();
        }
    }
}
