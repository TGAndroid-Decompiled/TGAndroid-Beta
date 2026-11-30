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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class rzb extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final pxa J;
    public final b69 K;
    public final lvb L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public l99 a;
    public l99 b;
    public TextView c;
    public ozb d;
    public qzb e;
    public final ArrayList f;
    public final ArrayList h;
    public ot8 n;
    public k34 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public szb y;

    public rzb(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = gl.M(64.0f);
        this.J = new pxa(this, (byte) 7);
        this.K = new b69(this, (byte) 23);
        this.L = new lvb(this, (byte) 2);
        this.arguments = uv6.j(i, "type");
    }

    public final void X() {
        int w0;
        if (this.c != null && ((w0 = pqb.w0(null, pqb.Fi, false)) != this.O || this.P != pqb.I.o())) {
            this.P = pqb.I.o();
            this.O = w0;
            pqb.F1(this.c.getBackground(), w0, false);
            pqb.F1(this.c.getBackground(), gqb.b(w0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(pqb.w0(null, pqb.h6, false));
        }
    }

    public final void Y() {
        try {
            if (this.a != null) {
                int w0 = pqb.w0(null, pqb.b7, false);
                if (this.M == null || this.N != w0) {
                    this.N = w0;
                    this.M = new PorterDuffColorFilter(w0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof efa) && (childAt.getBackground() instanceof in2)) {
                        pqb.z1(childAt.getBackground(), pqb.w0(null, pqb.a7, false), false);
                        Drawable drawable = ((in2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(pqb.p7));
        hashSet.add(Integer.valueOf(pqb.Hi));
        hashSet.add(Integer.valueOf(pqb.U7));
        hashSet.add(Integer.valueOf(pqb.T7));
        hashSet.add(Integer.valueOf(pqb.S7));
        hashSet.add(Integer.valueOf(pqb.R7));
        hashSet.add(Integer.valueOf(pqb.Q7));
        hashSet.add(Integer.valueOf(pqb.P7));
        hashSet.add(Integer.valueOf(pqb.O7));
        hashSet.add(Integer.valueOf(pqb.J7));
        hashSet.add(Integer.valueOf(pqb.y6));
        hashSet.add(Integer.valueOf(pqb.G6));
        hashSet.add(Integer.valueOf(pqb.L6));
        hashSet.add(Integer.valueOf(pqb.a7));
        hashSet.add(Integer.valueOf(pqb.b7));
        hashSet.add(Integer.valueOf(pqb.g9));
        hashSet.add(Integer.valueOf(pqb.m9));
        hashSet.add(Integer.valueOf(pqb.A8));
        hashSet.add(Integer.valueOf(pqb.v8));
        hashSet.add(Integer.valueOf(pqb.t8));
        hashSet.add(Integer.valueOf(pqb.s8));
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(sc6.M0(2131748724, null));
        this.actionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 22));
        r7 a = this.actionBar.u().a(0, 2131232505);
        a.N();
        a.I = new mzb(this);
        a.setContentDescription(sc6.M0(2131745556, null));
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        l99 l99Var = new l99(context, null);
        this.a = l99Var;
        l99Var.setLayoutManager(new a66());
        l99 l99Var2 = this.a;
        ozb ozbVar = new ozb(this);
        this.d = ozbVar;
        l99Var2.setAdapter(ozbVar);
        this.a.setClipToPadding(false);
        l99 l99Var3 = this.a;
        b69 b69Var = this.K;
        l99Var3.setOnItemClickListener(b69Var);
        l99 l99Var4 = this.a;
        lvb lvbVar = this.L;
        l99Var4.setOnItemLongClickListener(lvbVar);
        l99 l99Var5 = new l99(context, null);
        this.b = l99Var5;
        l99Var5.setLayoutManager(new a66());
        l99 l99Var6 = this.b;
        qzb qzbVar = new qzb(this);
        this.e = qzbVar;
        l99Var6.setAdapter(qzbVar);
        this.b.setOnItemClickListener(b69Var);
        this.b.setOnItemLongClickListener(lvbVar);
        this.b.setOnScrollListener(new v6b(this, (byte) 4));
        k34 k34Var = new k34(context, null);
        this.r = k34Var;
        k34Var.setShowAtCenter(true);
        this.r.setText(sc6.M0(2131747890, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, que.c(-2.0f, -2));
        this.d.E();
        this.G.setVisibility(8);
        frameLayout.addView(this.a);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.s = frameLayout2;
        frameLayout2.addView(this.b);
        this.s.addView(this.r);
        this.s.setVisibility(8);
        frameLayout.addView(this.s);
        this.d.f();
        this.F = 0.0f;
        gl.e3(this.J, 500L);
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new is9(this, (byte) 14));
        View view = this.fragmentView;
        int i = pqb.d6;
        nrb.h(i, null, view);
        ot8 ot8Var = new ot8(context, (byte) 17);
        this.n = ot8Var;
        ot8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        nrb.X(textView, pqb.Ji, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(gl.o());
        this.c.setBackground(gqb.f(pqb.Fi, 4.0f));
        frameLayout.addView(this.n, que.e(-1, 64, 80));
        nrb.h(i, null, this.n);
        this.n.addView(this.c, que.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new ava(this, (byte) 20));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        t00 t00Var = new t00(this, (byte) 23);
        arrayList.add(new prb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.C8));
        arrayList.add(new prb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.D8));
        int i = pqb.Ri;
        arrayList.add(new prb(this.a, 4, new Class[]{zd5.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, i));
        int i2 = pqb.i7;
        arrayList.add(new prb(this.a, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        int i3 = pqb.j7;
        arrayList.add(new prb(this.a, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i3));
        int i4 = pqb.k7;
        arrayList.add(new prb(this.a, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i4));
        arrayList.add(new prb(this.b, 4, new Class[]{zd5.class}, new String[]{"textView"}, (Drawable[]) null, (orb) null, i));
        arrayList.add(new prb(this.b, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i2));
        arrayList.add(new prb(this.b, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i3));
        arrayList.add(new prb(this.b, 4, new Class[]{zd5.class}, new String[]{"checkBox"}, (Drawable[]) null, (orb) null, i4));
        arrayList.add(new prb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (orb) null, pqb.c7));
        arrayList.add(new prb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.Fi));
        arrayList.add(new prb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, t00Var, pqb.Hi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            X();
            Y();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }
}
