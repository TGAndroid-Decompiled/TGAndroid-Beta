package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class bt0 extends FrameLayout {
    public static final int K = 0;
    public boolean H;
    public final ys0 I;
    public final dqa J;
    public jfb a;
    public int b;
    public final us0 c;
    public final j8f d;
    public final re3 e;
    public final s22 f;
    public final vd5 h;
    public final vs0 n;
    public final ws0 r;
    public final scb s;
    public final u8 w;
    public final w61 x;
    public boolean y;

    public bt0(dqa dqaVar, Context context) {
        super(context);
        this.J = dqaVar;
        this.b = Utilities.j(apa.q1, 6, 2);
        this.f = new s22();
        this.y = false;
        this.H = false;
        j8f j8fVar = new j8f();
        this.d = j8fVar;
        j8fVar.O = new ts0(this, (byte) 0);
        j8fVar.x1(this.b);
        re3 re3Var = new re3();
        this.e = re3Var;
        re3Var.n(280L);
        re3Var.o(i63.h);
        re3Var.m = false;
        us0 us0Var = new us0(this, context);
        this.c = us0Var;
        us0Var.setScrollingTouchSlop(1);
        us0Var.setPinnedSectionOffsetY(-nm.M(2.0f));
        us0Var.setPadding(0, nm.M(2.0f), 0, 0);
        us0Var.setItemAnimator(null);
        us0Var.setClipToPadding(false);
        us0Var.setSectionsType(2);
        us0Var.setLayoutManager(j8fVar);
        addView(us0Var, euh.c(-1.0f, -1));
        us0Var.i(new ws(this, (byte) 1));
        us0Var.setOnItemClickListener(new t(this, (byte) 8));
        us0Var.setOnItemLongClickListener(new ag0(this, (byte) 13));
        vs0 vs0Var = new vs0(this, context);
        this.n = vs0Var;
        us0Var.setAdapter(vs0Var);
        ws0 ws0Var = new ws0(this, context);
        this.r = ws0Var;
        ws0Var.x = false;
        scb scbVar = new scb(context, ws0Var, 1, null);
        this.s = scbVar;
        scbVar.setVisibility(8);
        scbVar.setAnimateLayoutChange(true);
        addView(scbVar, euh.c(-1.0f, -1));
        scbVar.setOnTouchListener(new q8((byte) 17));
        scbVar.e(true, false);
        scbVar.b.setVisibility(8);
        scbVar.d.setText(fj6.M0(2131746229, null));
        scbVar.e.setText(fj6.G(mk7.w1(dqaVar.b).r4.K2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = fj6.M0(2131746233, null);
        w61 w61Var = scbVar.f;
        w61Var.i(M0, false, true);
        w61Var.setVisibility(0);
        w61Var.setOnClickListener(new ss0(this, (byte) 0));
        u8 u8Var = new u8(this, context);
        this.w = u8Var;
        int i = yle.s6;
        ule uleVar = dqaVar.c;
        ane.X(u8Var, i, uleVar);
        u8Var.setText(fj6.M0(2131746234, null));
        u8Var.setTextSize(1, 14.0f);
        u8Var.setTextAlignment(4);
        u8Var.setGravity(17);
        u8Var.setTypeface(nm.o());
        LinearLayout.LayoutParams t = euh.t(165, -2, 17, 0, 17, 0, 12);
        mme mmeVar = scbVar.a;
        mmeVar.addView(u8Var, t);
        w61 w61Var2 = new w61(uleVar, context, false);
        this.x = w61Var2;
        w61Var2.setMinWidth(nm.M(200.0f));
        mmeVar.addView(w61Var2, euh.r(-2, 44, 17));
        scbVar.addView(ws0Var, 0, euh.c(-1.0f, -1));
        us0Var.setEmptyView(scbVar);
        us0Var.a2 = true;
        us0Var.b2 = false;
        new n16(new t30(this, (byte) 1)).h(us0Var);
        gj2 gj2Var = new gj2(this);
        vd5 vd5Var = new vd5(us0Var, gj2Var, ft0.K);
        this.h = vd5Var;
        zd5 zd5Var = new zd5(us0Var, vd5Var, gj2Var);
        us0Var.s3 = vd5Var;
        us0Var.t3 = zd5Var;
        us0Var.k(vd5Var.d);
        ys0 ys0Var = new ys0(context, uleVar);
        this.I = ys0Var;
        addView(ys0Var, euh.e(-1, -2, 48));
    }

    public final void a(qsa qsaVar) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        vd5 vd5Var = this.h;
        if (vd5Var != null && vd5Var.g()) {
            qsaVar.d0 = false;
            qsaVar.c0 = false;
            qsaVar.e0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(qsaVar);
        int i = this.d.J;
        if (U >= 0 && U < i) {
            z = true;
        } else {
            z = false;
        }
        qsaVar.e0 = z;
        int i2 = U % i;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        qsaVar.c0 = z2;
        if (i2 == i - 1) {
            z3 = true;
        }
        qsaVar.d0 = z3;
    }

    public final void b() {
        us0 us0Var = this.c;
        int childCount = us0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = us0Var.getChildAt(i);
            if (childAt instanceof qsa) {
                a((qsa) childAt);
                childAt.invalidate();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bt0.c():void");
    }

    public final void d(int i) {
        if (i > 0) {
            int M = nm.M(2.0f);
            int i2 = this.d.J;
            int M2 = nm.M(2.0f);
            s22 s22Var = this.f;
            s22Var.b(i, M, i2, M2);
            int i3 = s22Var.d;
            int i4 = s22Var.e;
            us0 us0Var = this.c;
            if (us0Var.getPaddingLeft() == i3 && us0Var.getPaddingRight() == i4) {
                return;
            }
            us0Var.setPadding(i3, us0Var.getPaddingTop(), i4, us0Var.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        us0 us0Var = this.c;
        us0Var.setPadding(us0Var.getPaddingLeft(), us0Var.i3, us0Var.getPaddingRight(), this.I.getMeasuredHeight() + nm.M(42.0f));
    }

    public void setList(jfb jfbVar) {
        if (this.a != jfbVar) {
            this.h.c();
            this.y = false;
            this.H = false;
            this.b = this.J.H;
        }
        this.a = jfbVar;
        vs0 vs0Var = this.n;
        vs0Var.e = jfbVar;
        vs0Var.M();
        vs0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, nm.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}
