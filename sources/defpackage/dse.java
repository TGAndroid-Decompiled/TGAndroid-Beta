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
public final class dse extends e {
    public ValueAnimator H;
    public float I;
    public RadialProgressView J;
    public int K;
    public final int L;
    public final uaa M;
    public final i79 N;
    public final uce O;
    public PorterDuffColorFilter P;
    public int Q;
    public int R;
    public boolean S;
    public kf9 a;
    public kf9 b;
    public TextView c;
    public bse d;
    public aga e;
    public final ArrayList f;
    public final ArrayList h;
    public am8 n;
    public g64 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public ese y;

    public dse(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.L = nm.M(64.0f);
        this.M = new uaa(this, (byte) 14);
        this.N = new i79(this, (byte) 25);
        this.O = new uce(this, (byte) 8);
        this.arguments = g59.i(i, "type");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.j7));
        hashSet.add(Integer.valueOf(aje.zi));
        hashSet.add(Integer.valueOf(aje.O7));
        hashSet.add(Integer.valueOf(aje.N7));
        hashSet.add(Integer.valueOf(aje.M7));
        hashSet.add(Integer.valueOf(aje.L7));
        hashSet.add(Integer.valueOf(aje.K7));
        hashSet.add(Integer.valueOf(aje.J7));
        hashSet.add(Integer.valueOf(aje.I7));
        hashSet.add(Integer.valueOf(aje.D7));
        hashSet.add(Integer.valueOf(aje.s6));
        hashSet.add(Integer.valueOf(aje.A6));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.U6));
        hashSet.add(Integer.valueOf(aje.V6));
        hashSet.add(Integer.valueOf(aje.a9));
        hashSet.add(Integer.valueOf(aje.g9));
        hashSet.add(Integer.valueOf(aje.u8));
        hashSet.add(Integer.valueOf(aje.p8));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.m8));
    }

    @Override
    public final View createView(Context context) {
        this.K = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(ki6.M0(2131748617, null));
        this.actionBar.setActionBarMenuOnItemClick(new uv8(this, (byte) 25));
        r7 a = this.actionBar.y().a(0, 2131232517);
        a.N();
        a.L = new zre(this);
        a.setContentDescription(ki6.M0(2131745398, null));
        a.setSearchFieldHint(ki6.M0(2131745398, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        kf9 kf9Var = new kf9(context, null);
        this.a = kf9Var;
        kf9Var.setLayoutManager(new tb6());
        kf9 kf9Var2 = this.a;
        bse bseVar = new bse(this);
        this.d = bseVar;
        kf9Var2.setAdapter(bseVar);
        this.a.setClipToPadding(false);
        kf9 kf9Var3 = this.a;
        i79 i79Var = this.N;
        kf9Var3.setOnItemClickListener(i79Var);
        kf9 kf9Var4 = this.a;
        uce uceVar = this.O;
        kf9Var4.setOnItemLongClickListener(uceVar);
        kf9 kf9Var5 = new kf9(context, null);
        this.b = kf9Var5;
        kf9Var5.setLayoutManager(new tb6());
        kf9 kf9Var6 = this.b;
        aga agaVar = new aga(this);
        this.e = agaVar;
        kf9Var6.setAdapter(agaVar);
        this.b.setOnItemClickListener(i79Var);
        this.b.setOnItemLongClickListener(uceVar);
        this.b.setOnScrollListener(new hsa(this, (byte) 12));
        g64 g64Var = new g64(context, null);
        this.r = g64Var;
        g64Var.setShowAtCenter(true);
        this.r.setText(ki6.M0(2131747736, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J = radialProgressView;
        frameLayout.addView(radialProgressView, nqh.c(-2.0f, -2));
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
        getConnectionsManager().sendRequest(new hkd((byte) 19), new kpa(this, (byte) 12));
        View view = this.fragmentView;
        int i = aje.X5;
        cke.h(i, null, view);
        am8 am8Var = new am8(context, (byte) 22);
        this.n = am8Var;
        am8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        cke.X(textView, aje.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(nm.o());
        this.c.setBackground(sie.f(aje.xi, 4.0f));
        frameLayout.addView(this.n, nqh.e(-1, 64, 80));
        cke.h(i, null, this.n);
        this.n.addView(this.c, nqh.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new dja(this, (byte) 28));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        v20 v20Var = new v20(this, (byte) 23);
        arrayList.add(new eke(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.w8));
        arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x8));
        int i = aje.Ji;
        arrayList.add(new eke(this.a, 4, new Class[]{qj5.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, i));
        int i2 = aje.c7;
        arrayList.add(new eke(this.a, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        int i3 = aje.d7;
        arrayList.add(new eke(this.a, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i3));
        int i4 = aje.e7;
        arrayList.add(new eke(this.a, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i4));
        arrayList.add(new eke(this.b, 4, new Class[]{qj5.class}, new String[]{"textView"}, (Drawable[]) null, (dke) null, i));
        arrayList.add(new eke(this.b, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i2));
        arrayList.add(new eke(this.b, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i3));
        arrayList.add(new eke(this.b, 4, new Class[]{qj5.class}, new String[]{"checkBox"}, (Drawable[]) null, (dke) null, i4));
        arrayList.add(new eke(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.W6));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.xi));
        arrayList.add(new eke(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.zi));
        return arrayList;
    }

    public final void h0() {
        int v0;
        if (this.c != null && ((v0 = aje.v0(null, aje.xi, false)) != this.R || this.S != aje.I.o())) {
            this.S = aje.I.o();
            this.R = v0;
            aje.G1(this.c.getBackground(), v0, false);
            aje.G1(this.c.getBackground(), sie.b(v0), true);
        }
        RadialProgressView radialProgressView = this.J;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(aje.v0(null, aje.b6, false));
        }
    }

    public final void i0() {
        try {
            if (this.a != null) {
                int v0 = aje.v0(null, aje.V6, false);
                if (this.P == null || this.Q != v0) {
                    this.Q = v0;
                    this.P = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof yka) && (childAt.getBackground() instanceof vo2)) {
                        aje.A1(childAt.getBackground(), aje.v0(null, aje.U6, false), false);
                        Drawable drawable = ((vo2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.P);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            h0();
            i0();
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }
}
