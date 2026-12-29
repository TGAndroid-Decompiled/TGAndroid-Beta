package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class eve extends e {
    public ValueAnimator H;
    public float I;
    public RadialProgressView J;
    public int K;
    public final int L;
    public final oca M;
    public final c99 N;
    public final tlb O;
    public PorterDuffColorFilter P;
    public int Q;
    public int R;
    public boolean S;
    public ch9 a;
    public ch9 b;
    public TextView c;
    public cve d;
    public tha e;
    public final ArrayList f;
    public final ArrayList h;
    public sn8 n;
    public h64 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public fve y;

    public eve(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.L = nm.M(64.0f);
        this.M = new oca(this, (byte) 14);
        this.N = new c99(this, (byte) 25);
        this.O = new tlb(this, (byte) 11);
        this.arguments = y69.i(i, "type");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.j7));
        hashSet.add(Integer.valueOf(yle.zi));
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.s6));
        hashSet.add(Integer.valueOf(yle.A6));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.U6));
        hashSet.add(Integer.valueOf(yle.V6));
        hashSet.add(Integer.valueOf(yle.a9));
        hashSet.add(Integer.valueOf(yle.g9));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.p8));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.m8));
    }

    @Override
    public final View createView(Context context) {
        this.K = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(fj6.M0(2131748614, null));
        this.actionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 26));
        r7 a = this.actionBar.y().a(0, 2131232517);
        a.O();
        a.L = new ave(this);
        a.setContentDescription(fj6.M0(2131745365, null));
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ch9 ch9Var = new ch9(context, null);
        this.a = ch9Var;
        ch9Var.setLayoutManager(new xb6());
        ch9 ch9Var2 = this.a;
        cve cveVar = new cve(this);
        this.d = cveVar;
        ch9Var2.setAdapter(cveVar);
        this.a.setClipToPadding(false);
        ch9 ch9Var3 = this.a;
        c99 c99Var = this.N;
        ch9Var3.setOnItemClickListener(c99Var);
        ch9 ch9Var4 = this.a;
        tlb tlbVar = this.O;
        ch9Var4.setOnItemLongClickListener(tlbVar);
        ch9 ch9Var5 = new ch9(context, null);
        this.b = ch9Var5;
        ch9Var5.setLayoutManager(new xb6());
        ch9 ch9Var6 = this.b;
        tha thaVar = new tha(this);
        this.e = thaVar;
        ch9Var6.setAdapter(thaVar);
        this.b.setOnItemClickListener(c99Var);
        this.b.setOnItemLongClickListener(tlbVar);
        this.b.setOnScrollListener(new aua(this, (byte) 12));
        h64 h64Var = new h64(context, null);
        this.r = h64Var;
        h64Var.setShowAtCenter(true);
        this.r.setText(fj6.M0(2131747703, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J = radialProgressView;
        frameLayout.addView(radialProgressView, euh.c(-2.0f, -2));
        this.d.E();
        this.J.setVisibility(8);
        frameLayout.addView(this.a);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.addView(this.b);
        this.s.addView(this.r);
        this.s.setVisibility(8);
        frameLayout.addView(this.s);
        this.d.f();
        this.I = 0.0f;
        nm.i3(this.M, 500L);
        getConnectionsManager().sendRequest(new cnd((byte) 19), new dra(this, (byte) 12));
        View view = this.fragmentView;
        int i = yle.X5;
        ane.h(i, null, view);
        sn8 sn8Var = new sn8(context, (byte) 22);
        this.n = sn8Var;
        sn8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        ane.X(textView, yle.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(nm.o());
        this.c.setBackground(qle.f(yle.xi, 4.0f));
        frameLayout.addView(this.n, euh.e(-1, 64, 80));
        ane.h(i, null, this.n);
        this.n.addView(this.c, euh.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new yka(this, (byte) 29));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 23);
        arrayList.add(new cne(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.w8));
        arrayList.add(new cne(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.x8));
        int i = yle.Ji;
        arrayList.add(new cne(this.a, 4, new Class[]{sj5.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, i));
        int i2 = yle.c7;
        arrayList.add(new cne(this.a, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        int i3 = yle.d7;
        arrayList.add(new cne(this.a, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i3));
        int i4 = yle.e7;
        arrayList.add(new cne(this.a, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i4));
        arrayList.add(new cne(this.b, 4, new Class[]{sj5.class}, new String[]{"textView"}, (Drawable[]) null, (bne) null, i));
        arrayList.add(new cne(this.b, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i2));
        arrayList.add(new cne(this.b, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i3));
        arrayList.add(new cne(this.b, 4, new Class[]{sj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (bne) null, i4));
        arrayList.add(new cne(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.W6));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.xi));
        arrayList.add(new cne(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.zi));
        return arrayList;
    }

    public final void h0() {
        int v0;
        if (this.c != null && ((v0 = yle.v0(null, yle.xi, false)) != this.R || this.S != yle.I.o())) {
            this.S = yle.I.o();
            this.R = v0;
            yle.G1(this.c.getBackground(), v0, false);
            yle.G1(this.c.getBackground(), qle.b(v0), true);
        }
        RadialProgressView radialProgressView = this.J;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(yle.v0(null, yle.b6, false));
        }
    }

    public final void i0() {
        try {
            if (this.a != null) {
                int v0 = yle.v0(null, yle.V6, false);
                if (this.P == null || this.Q != v0) {
                    this.Q = v0;
                    this.P = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof tma) && (childAt.getBackground() instanceof wo2)) {
                        yle.A1(childAt.getBackground(), yle.v0(null, yle.U6, false), false);
                        Drawable drawable = ((wo2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.P);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
            i0();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
