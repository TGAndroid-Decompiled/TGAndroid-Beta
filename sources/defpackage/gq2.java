package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.WeakHashMap;
import org.telegram.ui.ActionBar.e;
public final class gq2 extends e implements lc4 {
    public final fo0 a;
    public long b;
    public FrameLayout c;
    public l8f d;
    public o02 e;
    public LinearLayout f;
    public w61 h;
    public w61 n;
    public scb r;
    public dxb s;
    public cr2 w;
    public int x;

    public gq2(Bundle bundle) {
        super(bundle);
        this.a = new fo0(0, this, i63.h, 320L, false);
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        int i2;
        float f3 = 1.0f - f;
        this.f.setAlpha(f3);
        LinearLayout linearLayout = this.f;
        int i3 = 8;
        if (f3 > 0.0f) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        linearLayout.setVisibility(i2);
        this.r.setAlpha(f);
        scb scbVar = this.r;
        if (f > 0.0f) {
            i3 = 0;
        }
        scbVar.setVisibility(i3);
    }

    @Override
    public final View createView(Context context) {
        boolean z = true;
        setHasOwnBackground(true);
        cr2 cr2Var = new cr2(getParentActivity(), this.resourceProvider, v41.b0(this), this.currentAccount, this.b);
        this.w = cr2Var;
        cr2Var.h = new sw9(this, (byte) 24);
        cr2Var.d();
        this.w.e();
        this.actionBar.setBackButtonDrawable(new ff0(false));
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new gi2(this, (byte) 3));
        this.actionBar.setTitle(fj6.M0(2131751818, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        int i = yle.U6;
        ane.h(i, null, frameLayout);
        l8f l8fVar = new l8f(this, new ga2(this, (byte) 9), new dq2(this), new kp2(this, (byte) 1));
        this.d = l8fVar;
        l8fVar.setClipToPadding(false);
        l8f l8fVar2 = this.d;
        l8fVar2.j3.r = false;
        l8fVar2.z1();
        this.d.l(new fq2(this, (byte) 0));
        this.actionBar.setAdaptiveBackground(this.d);
        this.c.addView(this.d, euh.c(-1.0f, -1));
        o02 o02Var = new o02(context);
        this.e = o02Var;
        o02Var.setupColorKey(i);
        this.e.setFadeZoneBottom(nm.M(72.0f));
        this.e.setFadeHeightBottom(nm.M(24.0f));
        this.c.addView(this.e, euh.g());
        this.c.addView(this.actionBar, euh.e(-1, -2, 48));
        LinearLayout linearLayout = new LinearLayout(context);
        this.f = linearLayout;
        linearLayout.setOrientation(0);
        this.f.setPadding(nm.M(7.0f), 0, nm.M(7.0f), nm.M(12.0f));
        w61 w61Var = new w61(this.resourceProvider, context, true);
        this.n = w61Var;
        w61Var.e();
        w61 w61Var2 = this.n;
        int f = so2.f(0.125f, getThemedColor(yle.X5), getThemedColor(yle.A6));
        this.x = f;
        w61Var2.setColor(f);
        this.n.setText(fj6.M0(2131751823, null));
        this.n.f();
        this.n.setOnClickListener(new View.OnClickListener(this) {
            public final gq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gq2 gq2Var = this.b;
                switch (b) {
                    case 0:
                        gq2Var.w.f(false, true);
                        return;
                    default:
                        gq2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.n, euh.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        w61 w61Var3 = new w61(this.resourceProvider, context, true);
        this.h = w61Var3;
        w61Var3.setText(fj6.M0(2131751825, null));
        this.h.f();
        this.h.setOnClickListener(new View.OnClickListener(this) {
            public final gq2 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                gq2 gq2Var = this.b;
                switch (b) {
                    case 0:
                        gq2Var.w.f(false, true);
                        return;
                    default:
                        gq2Var.w.f(true, true);
                        return;
                }
            }
        });
        this.f.addView(this.h, euh.q(0, 48, 1.0f, 0, 4, 0, 4, 0));
        this.c.addView(this.f, euh.e(-1, -2, 80));
        scb scbVar = new scb(getParentActivity(), null, 16, this.resourceProvider);
        this.r = scbVar;
        scbVar.d.setText(fj6.M0(2131747761, null));
        this.r.e.setText(fj6.M0(2131747760, null));
        this.r.setAnimateLayoutChange(true);
        this.r.setVisibility(8);
        this.c.addView(this.r, euh.e(-2, -2, 17));
        dxb dxbVar = this.s;
        if (dxbVar != null && dxbVar.requests_pending != 0) {
            z = false;
        }
        this.a.a(z, false);
        h0(0);
        FrameLayout frameLayout2 = this.c;
        dq2 dq2Var = new dq2(this);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(frameLayout2, dq2Var);
        setBulletinDelegate(new o00((byte) 5));
        FrameLayout frameLayout3 = this.c;
        this.fragmentView = frameLayout3;
        return frameLayout3;
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void h0(int i) {
        this.d.setPadding(0, 0, 0, nm.M(60.0f) + i);
        this.f.setPadding(nm.M(7.0f), 0, nm.M(7.0f), nm.M(12.0f) + i);
        this.r.setTranslationY((this.d.getPaddingTop() - this.d.getPaddingBottom()) / 2.0f);
        this.e.setFadeZoneBottom(nm.M(72.0f) + i);
    }

    public final void i0(v6f v6fVar) {
        Object obj = v6fVar.H;
        if (obj instanceof aq2) {
            aq2 aq2Var = (aq2) obj;
            long j = aq2Var.a;
            bxb O0 = mk7.w1(this.currentAccount).O0(Long.valueOf(-j));
            k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(j));
            if (b2 != null) {
                presentFragment(yv1.ra(b2.id));
            } else if (!qe2.t0(O0) && !qe2.j0(O0)) {
                new vp2(getParentActivity(), O0, new ac2(this, aq2Var, (byte) 21)).show();
            } else {
                presentFragment(yv1.ra(-O0.id));
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean onFragmentCreate() {
        this.b = this.arguments.getLong("community_id", 0L);
        getMessagesController().O0(Long.valueOf(this.b));
        this.s = getMessagesController().P0(this.b);
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        cr2 cr2Var = this.w;
        ar2 ar2Var = cr2Var.i;
        if (ar2Var != null) {
            ar2Var.run();
        }
        cr2Var.i = null;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            int f = so2.f(0.125f, getThemedColor(yle.X5), getThemedColor(yle.A6));
            w61 w61Var = this.n;
            if (w61Var != null && f != this.x) {
                this.x = f;
                w61Var.setColor(f);
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void V(float f, int i) {
    }
}
