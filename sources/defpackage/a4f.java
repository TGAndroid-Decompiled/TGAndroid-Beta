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
public final class a4f extends e {
    public ValueAnimator H;
    public float I;
    public RadialProgressView J;
    public int K;
    public final int L;
    public final o6a M;
    public final t39 N;
    public final i9b O;
    public PorterDuffColorFilter P;
    public int Q;
    public int R;
    public boolean S;
    public rb9 a;
    public rb9 b;
    public TextView c;
    public y3f d;
    public mba e;
    public final ArrayList f;
    public final ArrayList h;
    public yi8 n;
    public j44 r;
    public FrameLayout s;
    public int w;
    public final HashSet x;
    public b4f y;

    public a4f(int i) {
        super(null);
        this.f = new ArrayList();
        this.h = new ArrayList();
        this.x = new HashSet();
        this.L = pm.M(64.0f);
        this.M = new o6a(this, (byte) 14);
        this.N = new t39(this, (byte) 25);
        this.O = new i9b(this, (byte) 12);
        this.arguments = dd8.h(i, "type");
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.j7));
        hashSet.add(Integer.valueOf(ave.zi));
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.A6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.U6));
        hashSet.add(Integer.valueOf(ave.V6));
        hashSet.add(Integer.valueOf(ave.a9));
        hashSet.add(Integer.valueOf(ave.g9));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        this.K = this.arguments.getInt("type", 0);
        this.actionBar.setBackButtonImage(2131231249);
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setTitle(rf6.M0(2131748614, null));
        this.actionBar.setActionBarMenuOnItemClick(new po8(this, (byte) 29));
        t7 a = this.actionBar.y().a(0, 2131232517);
        a.O();
        a.L = new w3f(this);
        a.setContentDescription(rf6.M0(2131745365, null));
        a.setSearchFieldHint(rf6.M0(2131745365, null));
        FrameLayout frameLayout = new FrameLayout(context);
        this.fragmentView = frameLayout;
        rb9 rb9Var = new rb9(context, null);
        this.a = rb9Var;
        rb9Var.setLayoutManager(new l86());
        rb9 rb9Var2 = this.a;
        y3f y3fVar = new y3f(this);
        this.d = y3fVar;
        rb9Var2.setAdapter(y3fVar);
        this.a.setClipToPadding(false);
        rb9 rb9Var3 = this.a;
        t39 t39Var = this.N;
        rb9Var3.setOnItemClickListener(t39Var);
        rb9 rb9Var4 = this.a;
        i9b i9bVar = this.O;
        rb9Var4.setOnItemLongClickListener(i9bVar);
        rb9 rb9Var5 = new rb9(context, null);
        this.b = rb9Var5;
        rb9Var5.setLayoutManager(new l86());
        rb9 rb9Var6 = this.b;
        mba mbaVar = new mba(this);
        this.e = mbaVar;
        rb9Var6.setAdapter(mbaVar);
        this.b.setOnItemClickListener(t39Var);
        this.b.setOnItemLongClickListener(i9bVar);
        this.b.setOnScrollListener(new pma(this, (byte) 13));
        j44 j44Var = new j44(context, null);
        this.r = j44Var;
        j44Var.setShowAtCenter(true);
        this.r.setText(rf6.M0(2131747703, null));
        this.r.c();
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.J = radialProgressView;
        frameLayout.addView(radialProgressView, g2i.c(-2.0f, -2));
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
        pm.i3(this.M, 500L);
        getConnectionsManager().sendRequest(new ewd((byte) 19), new oka(this, (byte) 12));
        View view = this.fragmentView;
        int i = ave.X5;
        bwe.h(i, null, view);
        yi8 yi8Var = new yi8(context, (byte) 22);
        this.n = yi8Var;
        yi8Var.setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        bwe.X(textView, ave.Bi, null);
        this.c.setGravity(17);
        this.c.setTextSize(1, 14.0f);
        this.c.setTypeface(pm.o());
        this.c.setBackground(sue.f(ave.xi, 4.0f));
        frameLayout.addView(this.n, g2i.e(-1, 64, 80));
        bwe.h(i, null, this.n);
        this.n.addView(this.c, g2i.d(-1, -1.0f, 0, 16.0f, 12.0f, 16.0f, 12.0f));
        this.n.setVisibility(8);
        this.c.setOnClickListener(new nea(this, (byte) 29));
        return this.fragmentView;
    }

    public final void e0() {
        int v0;
        if (this.c != null && ((v0 = ave.v0(null, ave.xi, false)) != this.R || this.S != ave.I.o())) {
            this.S = ave.I.o();
            this.R = v0;
            ave.G1(this.c.getBackground(), v0, false);
            ave.G1(this.c.getBackground(), sue.b(v0), true);
        }
        RadialProgressView radialProgressView = this.J;
        if (radialProgressView != null) {
            radialProgressView.setProgressColor(ave.v0(null, ave.b6, false));
        }
    }

    public final void f0() {
        try {
            if (this.a != null) {
                int v0 = ave.v0(null, ave.V6, false);
                if (this.P == null || this.Q != v0) {
                    this.Q = v0;
                    this.P = new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY);
                }
                for (int i = 0; i < this.a.getChildCount(); i++) {
                    View childAt = this.a.getChildAt(i);
                    if ((childAt instanceof iga) && (childAt.getBackground() instanceof in2)) {
                        ave.A1(childAt.getBackground(), ave.v0(null, ave.U6, false), false);
                        Drawable drawable = ((in2) childAt.getBackground()).b;
                        if (drawable != null) {
                            drawable.setColorFilter(this.P);
                        }
                        childAt.invalidate();
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        q20 q20Var = new q20(this, (byte) 23);
        arrayList.add(new dwe(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.w8));
        arrayList.add(new dwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x8));
        int i = ave.Ji;
        arrayList.add(new dwe(this.a, 4, new Class[]{tg5.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, i));
        int i2 = ave.c7;
        arrayList.add(new dwe(this.a, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        int i3 = ave.d7;
        arrayList.add(new dwe(this.a, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i3));
        int i4 = ave.e7;
        arrayList.add(new dwe(this.a, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i4));
        arrayList.add(new dwe(this.b, 4, new Class[]{tg5.class}, new String[]{"textView"}, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.b, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.b, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.b, 4, new Class[]{tg5.class}, new String[]{"checkBox"}, (Drawable[]) null, (cwe) null, i4));
        arrayList.add(new dwe(this.r, 4, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.W6));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.xi));
        arrayList.add(new dwe(this.c, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.zi));
        return arrayList;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            e0();
            f0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }
}
