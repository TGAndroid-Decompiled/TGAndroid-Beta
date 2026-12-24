package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.Utilities;
public final class ls0 extends FrameLayout {
    public static final int H = 0;
    public boolean E;
    public final is0 F;
    public final lra G;
    public lhb a;
    public int b;
    public final fs0 c;
    public final mmc d;
    public final qe3 e;
    public final q22 f;
    public final pc5 h;
    public final gs0 n;
    public final hs0 r;
    public final teb s;
    public final w8 w;
    public final l61 x;
    public boolean y;

    public ls0(lra lraVar, Context context) {
        super(context);
        this.G = lraVar;
        this.b = Utilities.j(hqa.r1, 6, 2);
        this.f = new q22();
        this.y = false;
        this.E = false;
        mmc mmcVar = new mmc();
        this.d = mmcVar;
        mmcVar.O = new es0(this, (byte) 0);
        mmcVar.x1(this.b);
        qe3 qe3Var = new qe3();
        this.e = qe3Var;
        qe3Var.n(280L);
        qe3Var.o(a73.h);
        qe3Var.m = false;
        fs0 fs0Var = new fs0(this, context);
        this.c = fs0Var;
        fs0Var.setScrollingTouchSlop(1);
        fs0Var.setPinnedSectionOffsetY(-bm.M(2.0f));
        fs0Var.setPadding(0, bm.M(2.0f), 0, 0);
        fs0Var.setItemAnimator(null);
        fs0Var.setClipToPadding(false);
        fs0Var.setSectionsType(2);
        fs0Var.setLayoutManager(mmcVar);
        addView(fs0Var, n6f.c(-1.0f, -1));
        fs0Var.i(new ks(this, (byte) 1));
        fs0Var.setOnItemClickListener(new u(this, (byte) 7));
        fs0Var.setOnItemLongClickListener(new mh0(this, (byte) 11));
        gs0 gs0Var = new gs0(this, context);
        this.n = gs0Var;
        fs0Var.setAdapter(gs0Var);
        hs0 hs0Var = new hs0(this, context);
        this.r = hs0Var;
        hs0Var.x = false;
        teb tebVar = new teb(context, hs0Var, 1, null);
        this.s = tebVar;
        tebVar.setVisibility(8);
        tebVar.setAnimateLayoutChange(true);
        addView(tebVar, n6f.c(-1.0f, -1));
        tebVar.setOnTouchListener(new s8((byte) 17));
        tebVar.e(true, false);
        tebVar.b.setVisibility(8);
        tebVar.d.setText(wi6.M0(2131746290, null));
        tebVar.e.setText(wi6.G(pk7.u1(lraVar.b).n4.H2.f(), "ProfileBotPreviewEmptyText", new Object[0]));
        String M0 = wi6.M0(2131746294, null);
        l61 l61Var = tebVar.f;
        l61Var.i(M0, false, true);
        l61Var.setVisibility(0);
        l61Var.setOnClickListener(new ds0(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.w = w8Var;
        int i = p0c.s6;
        k0c k0cVar = lraVar.c;
        r1c.X(w8Var, i, k0cVar);
        w8Var.setText(wi6.M0(2131746295, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(bm.o());
        LinearLayout.LayoutParams t = n6f.t(165, -2, 17, 0, 17, 0, 12);
        d1c d1cVar = tebVar.a;
        d1cVar.addView(w8Var, t);
        l61 l61Var2 = new l61(k0cVar, context, false);
        this.x = l61Var2;
        l61Var2.setMinWidth(bm.M(200.0f));
        d1cVar.addView(l61Var2, n6f.r(-2, 44, 17));
        tebVar.addView(hs0Var, 0, n6f.c(-1.0f, -1));
        fs0Var.setEmptyView(tebVar);
        fs0Var.X1 = true;
        fs0Var.Y1 = false;
        new m16(new z20(this, (byte) 1)).h(fs0Var);
        a57 a57Var = new a57(this);
        pc5 pc5Var = new pc5(fs0Var, a57Var, ps0.H);
        this.h = pc5Var;
        tc5 tc5Var = new tc5(fs0Var, pc5Var, a57Var);
        fs0Var.p3 = pc5Var;
        fs0Var.q3 = tc5Var;
        fs0Var.k(pc5Var.d);
        is0 is0Var = new is0(context, k0cVar);
        this.F = is0Var;
        addView(is0Var, n6f.e(-1, -2, 48));
    }

    public final void a(nua nuaVar) {
        boolean z;
        boolean z2;
        boolean z3 = false;
        pc5 pc5Var = this.h;
        if (pc5Var != null && pc5Var.g()) {
            nuaVar.a0 = false;
            nuaVar.W = false;
            nuaVar.b0 = false;
            return;
        }
        this.c.getClass();
        int U = RecyclerView.U(nuaVar);
        int i = this.d.J;
        if (U >= 0 && U < i) {
            z = true;
        } else {
            z = false;
        }
        nuaVar.b0 = z;
        int i2 = U % i;
        if (i2 == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        nuaVar.W = z2;
        if (i2 == i - 1) {
            z3 = true;
        }
        nuaVar.a0 = z3;
    }

    public final void b() {
        fs0 fs0Var = this.c;
        int childCount = fs0Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = fs0Var.getChildAt(i);
            if (childAt instanceof nua) {
                a((nua) childAt);
                childAt.invalidate();
            }
        }
    }

    public final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls0.c():void");
    }

    public final void d(int i) {
        if (i > 0) {
            int M = bm.M(2.0f);
            int i2 = this.d.J;
            int M2 = bm.M(2.0f);
            q22 q22Var = this.f;
            q22Var.b(i, M, i2, M2);
            int i3 = q22Var.d;
            int i4 = q22Var.e;
            fs0 fs0Var = this.c;
            if (fs0Var.getPaddingLeft() == i3 && fs0Var.getPaddingRight() == i4) {
                return;
            }
            fs0Var.setPadding(i3, fs0Var.getPaddingTop(), i4, fs0Var.getPaddingBottom());
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        fs0 fs0Var = this.c;
        fs0Var.setPadding(fs0Var.getPaddingLeft(), fs0Var.f3, fs0Var.getPaddingRight(), this.F.getMeasuredHeight() + bm.M(42.0f));
    }

    public void setList(lhb lhbVar) {
        if (this.a != lhbVar) {
            this.h.c();
            this.y = false;
            this.E = false;
            this.b = this.G.E;
        }
        this.a = lhbVar;
        gs0 gs0Var = this.n;
        gs0Var.e = lhbVar;
        gs0Var.M();
        gs0Var.f();
        c();
    }

    public void setVisibleHeight(int i) {
        float f = (-(getMeasuredHeight() - Math.max(i, bm.M(280.0f)))) / 2.0f;
        this.s.setTranslationY(f);
        this.r.setTranslationY(-f);
    }
}
