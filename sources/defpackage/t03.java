package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import j$.util.Map;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class t03 extends rz0 implements wa4 {
    public static final int i2 = 0;
    public final xa4 O1;
    public final in0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public hhc U1;
    public final g61 V1;
    public final v8 W1;
    public final mp0 X1;
    public final au4 Y1;
    public final w95 Z1;
    public final HashMap a2;
    public in6 b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public ih5 h2;

    public t03(Context context, nvb nvbVar) {
        super(nvbVar, context, true);
        String country;
        n63 n63Var = n63.h;
        this.O1 = new xa4(3, this, n63Var, 350L);
        this.P1 = new in0(4, this, n63Var, 320L, false);
        this.Q1 = new HashMap();
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.a2 = new HashMap();
        this.g2 = new Rect();
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.r1 = false;
        this.d2 = qh7.s1(this.a).n4.U.f();
        ul.T(getWindow());
        ce9 ce9Var = this.j1;
        int i = this.s0;
        ce9Var.setPadding(i, 0, i, ul.M(68.0f) + ul.n);
        this.j1.setClipToPadding(false);
        this.j1.j(new lq2(this, (byte) 4));
        this.j1.setOnItemClickListener(new q03(this, nvbVar, context));
        g61 g61Var = new g61(nvbVar, context, true);
        this.V1 = g61Var;
        g61Var.f();
        g61Var.setCountFilled(true);
        g61Var.setText(fg6.M0(2131745619, null));
        g61Var.setOnClickListener(new n03(this, (byte) 0));
        v8 v8Var = new v8(this, context);
        this.W1 = v8Var;
        qwb.X(v8Var, svb.Hi, nvbVar);
        v8Var.setText(fg6.M0(2131745619, null));
        v8Var.setTypeface(ul.o());
        v8Var.setTextSize(1, 14.0f);
        v8Var.setGravity(17);
        v8Var.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        v8Var.setVisibility(8);
        b7f.a(v8Var);
        this.k1.x().addView(v8Var, n0f.t(-2, 48, 16, 12, 0, 12, 0));
        v8Var.setOnClickListener(new n03(this, (byte) 1));
        wt4 wt4Var = new wt4(context, nvbVar);
        String M0 = fg6.M0(2131746802, null);
        n7 n7Var = wt4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 16));
        au4 au4Var = new au4(context, this.a);
        this.Y1 = au4Var;
        au4Var.setDelegate(new o03(this));
        mp0 mp0Var = new mp0(this, nvbVar, context);
        this.X1 = mp0Var;
        int i3 = this.s0;
        mp0Var.setPadding(i3, 0, i3, 0);
        mp0Var.addView(wt4Var, n0f.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        mp0Var.addView(au4Var, n0f.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        w95 w95Var = new w95(18, nvbVar, context);
        this.Z1 = w95Var;
        w95Var.setTranslationY(ul.M(48.0f));
        w95Var.b(fg6.M0(2131745483, null), fg6.M0(2131751415, null), new n03(this, (byte) 2));
        mp0Var.addView(w95Var, n0f.e(-1, 32, 48));
        this.b.addView(mp0Var, n0f.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(ul.M(10.0f) + this.s0, ul.M(10.0f), ul.M(10.0f) + this.s0, ul.M(10.0f) + ul.n);
        frameLayout.addView(g61Var, n0f.c(48.0f, -1));
        this.b.addView(frameLayout, n0f.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-ul.n) - ul.M(68.0f));
        this.b.addView(frameLayout2, n0f.e(-1, 150, 80));
        ee3 ee3Var = new ee3();
        ee3Var.n(350L);
        ee3Var.o(n63Var);
        ee3Var.C = false;
        ee3Var.m = false;
        this.j1.setItemAnimator(ee3Var);
        this.j1.i(new r03(this, nvbVar));
        og2 og2Var = new og2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(uic.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (fg6.D0().B != null) {
            country = fg6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new nf(og2Var, (byte) 5));
        hy0 hy0Var = this.c;
        o03 o03Var = new o03(this);
        WeakHashMap weakHashMap = gpc.a;
        yoc.i(hy0Var, o03Var);
    }

    @Override
    public final be9 B0(ce9 ce9Var) {
        hhc hhcVar = new hhc(ce9Var, getContext(), this.a, 0, true, new ga2(this, (byte) 13), this.H0);
        this.U1 = hhcVar;
        hhcVar.r = false;
        return hhcVar;
    }

    @Override
    public final CharSequence E0() {
        return fg6.M0(2131753274, null);
    }

    public final void T0() {
        boolean z;
        int M = ul.M(56.0f) + a.getCurrentActionBarHeight() + ul.m + ((int) this.O1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - ul.n) - ul.M(34.0f);
        Rect rect = this.g2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        ce9 ce9Var = this.j1;
        ce9Var.setClipBounds(rect);
        if (z) {
            ce9Var.invalidate();
        }
    }

    public final void U0() {
        ce9 ce9Var;
        float f = ul.q.y;
        int i = 0;
        while (true) {
            ce9Var = this.j1;
            if (i >= ce9Var.getChildCount()) {
                break;
            }
            View childAt = ce9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + ul.m, f + ul.M(8.0f));
        mp0 mp0Var = this.X1;
        if (mp0Var.getTranslationY() != max) {
            mp0Var.setTranslationY(max);
            ce9Var.invalidate();
        }
    }

    public final void V0(Pair pair) {
        HashMap hashMap = this.Q1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.R1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new p03(this, (byte) 0));
        HashSet hashSet = this.f2;
        HashMap hashMap2 = this.a2;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                int size = arrayList.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        for (TLRPC.TL_help_country tL_help_country : (List) hashMap.get((String) obj)) {
                            if (TextUtils.equals(str, tL_help_country.iso2)) {
                                break;
                            }
                        }
                    } else {
                        tL_help_country = null;
                        break;
                    }
                }
                if (tL_help_country != null) {
                    ih5 ih5Var = new ih5(getContext(), tL_help_country);
                    ih5Var.setOnClickListener(new n03(this, (byte) 3));
                    this.Y1.a(ih5Var);
                    hashMap2.put(tL_help_country.iso2, ih5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        ih5 ih5Var = (ih5) view;
        if (ih5Var.E) {
            this.h2 = null;
            this.Y1.c(ih5Var);
            String countryIso2 = ih5Var.getCountryIso2();
            HashMap hashMap = this.a2;
            hashMap.remove(countryIso2);
            this.V1.c(hashMap.size(), true);
            this.U1.O(true);
            return;
        }
        ih5 ih5Var2 = this.h2;
        if (ih5Var2 != null) {
            ih5Var2.a();
        }
        this.h2 = ih5Var;
        ih5Var.b();
    }

    @Override
    public final void Y() {
        T0();
        U0();
    }

    @Override
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 3) {
            T0();
            this.Z1.setTranslationY(ul.M(48.0f) + f);
            this.X1.invalidate();
        } else if (i == 4) {
            ct4.d(this.W1, f);
        }
    }

    @Override
    public final void J(float f, int i) {
    }
}
