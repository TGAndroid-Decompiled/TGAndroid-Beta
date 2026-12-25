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
import org.telegram.tlgen.TLMethod_channels_getInactiveChannels;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class qgc extends e {
    public ValueAnimator H;
    public float I;
    public RadialProgressView J;
    public int K;
    public final int L;
    public final l2b M;
    public final nf9 N;
    public final p0c O;
    public PorterDuffColorFilter P;
    public int Q;
    public int R;
    public boolean S;
    public un9 a;
    public un9 b;
    public TextView c;
    public ngc d;
    public pgc e;
    public final ArrayList f;
    public final ArrayList h;
    public s79 n;
    public aa4 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public rgc y;

    public qgc(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.L = cn.M(64.0f);
        this.M = new l2b(this, (byte) 10);
        this.N = new nf9(this, (byte) 25);
        this.O = new p0c(this, (byte) 8);
        this.arguments = hd9.i(i, "type");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.j7));
        hashSet.add(Integer.valueOf(d7c.zi));
        hashSet.add(Integer.valueOf(d7c.O7));
        hashSet.add(Integer.valueOf(d7c.N7));
        hashSet.add(Integer.valueOf(d7c.M7));
        hashSet.add(Integer.valueOf(d7c.L7));
        hashSet.add(Integer.valueOf(d7c.K7));
        hashSet.add(Integer.valueOf(d7c.J7));
        hashSet.add(Integer.valueOf(d7c.I7));
        hashSet.add(Integer.valueOf(d7c.D7));
        hashSet.add(Integer.valueOf(d7c.s6));
        hashSet.add(Integer.valueOf(d7c.A6));
        hashSet.add(Integer.valueOf(d7c.F6));
        hashSet.add(Integer.valueOf(d7c.U6));
        hashSet.add(Integer.valueOf(d7c.V6));
        hashSet.add(Integer.valueOf(d7c.a9));
        hashSet.add(Integer.valueOf(d7c.g9));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.m8));
    }

    @Override
    public final View createView(Context context) {
        this.K = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(uo6.M0(2131748617, null));
        this.actionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 21));
        t7 a = this.actionBar.z().a(0, 2131232517);
        a.N();
        a.L = new lgc(this);
        a.setContentDescription(uo6.M0(2131745398, null));
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        un9 un9Var = new un9(context, null);
        this.a = un9Var;
        un9Var.setLayoutManager(new bi6());
        un9 un9Var2 = this.a;
        ngc ngcVar = new ngc(this);
        this.d = ngcVar;
        un9Var2.setAdapter(ngcVar);
        this.a.setClipToPadding(false);
        un9 un9Var3 = this.a;
        nf9 nf9Var = this.N;
        un9Var3.setOnItemClickListener(nf9Var);
        un9 un9Var4 = this.a;
        p0c p0cVar = this.O;
        un9Var4.setOnItemLongClickListener(p0cVar);
        un9 un9Var5 = new un9(context, null);
        this.b = un9Var5;
        un9Var5.setLayoutManager(new bi6());
        un9 un9Var6 = this.b;
        pgc pgcVar = new pgc(this);
        this.e = pgcVar;
        un9Var6.setAdapter(pgcVar);
        this.b.setOnItemClickListener(nf9Var);
        this.b.setOnItemLongClickListener(p0cVar);
        this.b.setOnScrollListener(new wbb(this, (byte) 8));
        aa4 aa4Var = new aa4(context, null);
        this.r = aa4Var;
        aa4Var.setShowAtCenter(true);
        this.r.setText(uo6.M0(2131747736, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J = radialProgressView;
        frameLayout.addView(radialProgressView, eff.c(-2.0f, -2));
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
        cn.h3(this.M, 500L);
        getConnectionsManager().sendRequest(new TLMethod_channels_getInactiveChannels(), new aja(this, (byte) 13));
        View view = this.fragmentView;
        int i = d7c.X5;
        f8c.h(i, null, view);
        s79 s79Var = new s79(context, (byte) 16);
        this.n = s79Var;
        s79Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        f8c.X(textView, d7c.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(cn.o());
        this.c.setBackground(v6c.f(d7c.xi, 4.0f));
        frameLayout.addView(this.n, eff.e(-1, 64, 80));
        f8c.h(i, null, this.n);
        this.n.addView(this.c, eff.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new usa(this, (byte) 28));
        return this.fragmentView;
    }

    public final void g0() {
        int v0;
        if (this.c != null && ((v0 = d7c.v0(null, d7c.xi, false)) != this.R || this.S != d7c.I.o())) {
            this.S = d7c.I.o();
            this.R = v0;
            d7c.G1(this.c.getBackground(), v0, false);
            d7c.G1(this.c.getBackground(), v6c.b(v0), true);
        }
        RadialProgressView radialProgressView = this.J;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(d7c.v0(null, d7c.b6, false));
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        m30 m30Var = new m30(this, (byte) 23);
        arrayList.add(new h8c(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.w8));
        arrayList.add(new h8c(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.x8));
        int i = d7c.Ji;
        arrayList.add(new h8c(this.a, 4, new Class[]{ip5.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, i));
        int i2 = d7c.c7;
        arrayList.add(new h8c(this.a, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        int i3 = d7c.d7;
        arrayList.add(new h8c(this.a, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i3));
        int i4 = d7c.e7;
        arrayList.add(new h8c(this.a, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i4));
        arrayList.add(new h8c(this.b, 4, new Class[]{ip5.class}, new String[]{"textView"}, (Drawable[]) null, (g8c) null, i));
        arrayList.add(new h8c(this.b, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i2));
        arrayList.add(new h8c(this.b, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i3));
        arrayList.add(new h8c(this.b, 4, new Class[]{ip5.class}, new String[]{"checkBox"}, (Drawable[]) null, (g8c) null, i4));
        arrayList.add(new h8c(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (g8c) null, d7c.W6));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.xi));
        arrayList.add(new h8c(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, m30Var, d7c.zi));
        return arrayList;
    }

    public final void h0() {
        try {
            if (this.a != null) {
                int v0 = d7c.v0(null, d7c.V6, false);
                if (this.P == null || this.Q != v0) {
                    this.Q = v0;
                    this.P = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof qua) && (childAt.getBackground() instanceof qr2)) {
                        d7c.A1(childAt.getBackground(), d7c.v0(null, d7c.U6, false), false);
                        Drawable drawable = ((qr2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.P);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            g0();
            h0();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
