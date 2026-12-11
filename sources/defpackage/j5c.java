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
public final class j5c extends e {
    public ValueAnimator E;
    public float F;
    public RadialProgressView G;
    public int H;
    public final int I;
    public final osa J;
    public final cb9 K;
    public final cyb L;
    public PorterDuffColorFilter M;
    public int N;
    public int O;
    public boolean P;
    public ye9 a;
    public ye9 b;
    public TextView c;
    public g5c d;
    public i5c e;
    public final ArrayList f;
    public final ArrayList h;
    public dz8 n;
    public l54 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public k5c y;

    public j5c(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.I = am.M(64.0f);
        this.J = new osa(this, (byte) 8);
        this.K = new cb9(this, (byte) 24);
        this.L = new cyb(this, (byte) 3);
        this.arguments = xz6.j(i, "type");
    }

    public final void a0() {
        int x0;
        if (this.c != null && ((x0 = jwb.x0(null, jwb.Di, false)) != this.O || this.P != jwb.I.o())) {
            this.P = jwb.I.o();
            this.O = x0;
            jwb.H1(this.c.getBackground(), x0, false);
            jwb.H1(this.c.getBackground(), awb.b(x0), true);
        }
        RadialProgressView radialProgressView = this.G;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(jwb.x0(null, jwb.h6, false));
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(jwb.p7));
        hashSet.add(Integer.valueOf(jwb.Fi));
        hashSet.add(Integer.valueOf(jwb.U7));
        hashSet.add(Integer.valueOf(jwb.T7));
        hashSet.add(Integer.valueOf(jwb.S7));
        hashSet.add(Integer.valueOf(jwb.R7));
        hashSet.add(Integer.valueOf(jwb.Q7));
        hashSet.add(Integer.valueOf(jwb.P7));
        hashSet.add(Integer.valueOf(jwb.O7));
        hashSet.add(Integer.valueOf(jwb.J7));
        hashSet.add(Integer.valueOf(jwb.y6));
        hashSet.add(Integer.valueOf(jwb.G6));
        hashSet.add(Integer.valueOf(jwb.L6));
        hashSet.add(Integer.valueOf(jwb.a7));
        hashSet.add(Integer.valueOf(jwb.b7));
        hashSet.add(Integer.valueOf(jwb.g9));
        hashSet.add(Integer.valueOf(jwb.m9));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.v8));
        hashSet.add(Integer.valueOf(jwb.t8));
        hashSet.add(Integer.valueOf(jwb.s8));
    }

    public final void b0() {
        try {
            if (this.a != null) {
                int x0 = jwb.x0(null, jwb.b7, false);
                if (this.M == null || this.N != x0) {
                    this.N = x0;
                    this.M = new PorterDuffColorFilter(x0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof mka) && (childAt.getBackground() instanceof zo2)) {
                        jwb.B1(childAt.getBackground(), jwb.x0(null, jwb.a7, false), false);
                        Drawable drawable = ((zo2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.M);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override
    public final View createView(Context context) {
        this.H = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231246);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(jh6.M0(2131748705, null));
        this.actionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 21));
        t7 a = this.actionBar.x().a(0, 2131232512);
        a.N();
        a.I = new e5c(this);
        a.setContentDescription(jh6.M0(2131745492, null));
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        ye9 ye9Var = new ye9(context, null);
        this.a = ye9Var;
        ye9Var.setLayoutManager(new pa6());
        ye9 ye9Var2 = this.a;
        g5c g5cVar = new g5c(this);
        this.d = g5cVar;
        ye9Var2.setAdapter(g5cVar);
        this.a.setClipToPadding(false);
        ye9 ye9Var3 = this.a;
        cb9 cb9Var = this.K;
        ye9Var3.setOnItemClickListener(cb9Var);
        ye9 ye9Var4 = this.a;
        cyb cybVar = this.L;
        ye9Var4.setOnItemLongClickListener(cybVar);
        ye9 ye9Var5 = new ye9(context, null);
        this.b = ye9Var5;
        ye9Var5.setLayoutManager(new pa6());
        ye9 ye9Var6 = this.b;
        i5c i5cVar = new i5c(this);
        this.e = i5cVar;
        ye9Var6.setAdapter(i5cVar);
        this.b.setOnItemClickListener(cb9Var);
        this.b.setOnItemLongClickListener(cybVar);
        this.b.setOnScrollListener(new y6b(this, (byte) 7));
        l54 l54Var = new l54(context, null);
        this.r = l54Var;
        l54Var.setShowAtCenter(true);
        this.r.setText(jh6.M0(2131747829, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.G = radialProgressView;
        frameLayout.addView(radialProgressView, b1f.c(-2.0f, -2));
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
        am.g3(this.J, 500L);
        getConnectionsManager().sendRequest(new TLRPC.TL_channels_getInactiveChannels(), new lu9(this, (byte) 15));
        View view = this.fragmentView;
        int i = jwb.d6;
        hxb.h(i, null, view);
        dz8 dz8Var = new dz8(context, (byte) 17);
        this.n = dz8Var;
        dz8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        hxb.X(textView, jwb.Hi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(am.o());
        this.c.setBackground(awb.f(jwb.Di, 4.0f));
        frameLayout.addView(this.n, b1f.e(-1, 64, 80));
        hxb.h(i, null, this.n);
        this.n.addView(this.c, b1f.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new opa(this, (byte) 26));
        return this.fragmentView;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        b20 b20Var = new b20(this, (byte) 23);
        arrayList.add(new jxb(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.C8));
        arrayList.add(new jxb(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.D8));
        int i = jwb.Pi;
        arrayList.add(new jxb(this.a, 4, new Class[]{mi5.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, i));
        int i2 = jwb.i7;
        arrayList.add(new jxb(this.a, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        int i3 = jwb.j7;
        arrayList.add(new jxb(this.a, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i3));
        int i4 = jwb.k7;
        arrayList.add(new jxb(this.a, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i4));
        arrayList.add(new jxb(this.b, 4, new Class[]{mi5.class}, new String[]{"textView"}, (Drawable[]) null, (ixb) null, i));
        arrayList.add(new jxb(this.b, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i2));
        arrayList.add(new jxb(this.b, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i3));
        arrayList.add(new jxb(this.b, 4, new Class[]{mi5.class}, new String[]{"checkBox"}, (Drawable[]) null, (ixb) null, i4));
        arrayList.add(new jxb(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (ixb) null, jwb.c7));
        arrayList.add(new jxb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.Di));
        arrayList.add(new jxb(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, b20Var, jwb.Fi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a0();
            b0();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }
}
