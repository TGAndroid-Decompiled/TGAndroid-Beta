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
public final class o03 extends lz0 implements ta4 {
    public static final int i2 = 0;
    public final ua4 O1;
    public final cn0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public lfc U1;
    public final a61 V1;
    public final t8 W1;
    public final gp0 X1;
    public final nt4 Y1;
    public final h95 Z1;
    public final HashMap a2;
    public sfd b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public ug5 h2;

    public o03(Context context, stb stbVar) {
        super(stbVar, context, true);
        String country;
        j63 j63Var = j63.h;
        this.O1 = new ua4(3, this, j63Var, 350L);
        this.P1 = new cn0(4, this, j63Var, 320L, false);
        this.Q1 = new HashMap();
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.a2 = new HashMap();
        this.g2 = new Rect();
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.r1 = false;
        this.d2 = zg7.s1(this.a).l4.S.f();
        ol.T(getWindow());
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, ol.M(68.0f) + ol.n);
        this.j1.setClipToPadding(false);
        this.j1.j(new gq2(this, (byte) 4));
        this.j1.setOnItemClickListener(new l03(this, stbVar, context));
        a61 a61Var = new a61(stbVar, context, true);
        this.V1 = a61Var;
        a61Var.f();
        a61Var.setCountFilled(true);
        a61Var.setText(pf6.M0(2131745661, null));
        a61Var.setOnClickListener(new i03(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.W1 = t8Var;
        vub.X(t8Var, xtb.Ji, stbVar);
        t8Var.setText(pf6.M0(2131745661, null));
        t8Var.setTypeface(ol.o());
        t8Var.setTextSize(1, 14.0f);
        t8Var.setGravity(17);
        t8Var.setPadding(ol.M(16.0f), 0, ol.M(16.0f), 0);
        t8Var.setVisibility(8);
        e5f.a(t8Var);
        this.k1.w().addView(t8Var, tye.t(-2, 48, 16, 12, 0, 12, 0));
        t8Var.setOnClickListener(new i03(this, (byte) 1));
        jt4 jt4Var = new jt4(context, stbVar);
        String M0 = pf6.M0(2131746841, null);
        l7 l7Var = jt4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new b7(this, (byte) 16));
        nt4 nt4Var = new nt4(context, this.a);
        this.Y1 = nt4Var;
        nt4Var.setDelegate(new j03(this));
        gp0 gp0Var = new gp0(this, stbVar, context);
        this.X1 = gp0Var;
        int i3 = this.s0;
        gp0Var.setPadding(i3, 0, i3, 0);
        gp0Var.addView(jt4Var, tye.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        gp0Var.addView(nt4Var, tye.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        h95 h95Var = new h95(18, stbVar, context);
        this.Z1 = h95Var;
        h95Var.setTranslationY(ol.M(48.0f));
        h95Var.b(pf6.M0(2131745525, null), pf6.M0(2131751414, null), new i03(this, (byte) 2));
        gp0Var.addView(h95Var, tye.e(-1, 32, 48));
        this.b.addView(gp0Var, tye.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(ol.M(10.0f) + this.s0, ol.M(10.0f), ol.M(10.0f) + this.s0, ol.M(10.0f) + ol.n);
        frameLayout.addView(a61Var, tye.c(48.0f, -1));
        this.b.addView(frameLayout, tye.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-ol.n) - ol.M(68.0f));
        this.b.addView(frameLayout2, tye.e(-1, 150, 80));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63Var);
        yd3Var.C = false;
        yd3Var.m = false;
        this.j1.setItemAnimator(yd3Var);
        this.j1.i(new m03(this, stbVar));
        jg2 jg2Var = new jg2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (pf6.D0().B != null) {
            country = pf6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new ff(jg2Var, (byte) 5));
        by0 by0Var = this.c;
        j03 j03Var = new j03(this);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(by0Var, j03Var);
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, true, new ba2(this, (byte) 13), this.H0);
        this.U1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 3) {
            T0();
            this.Z1.setTranslationY(ol.M(48.0f) + f);
            this.X1.invalidate();
        } else if (i == 4) {
            rs4.d(this.W1, f);
        }
    }

    @Override
    public final CharSequence E0() {
        return pf6.M0(2131753273, null);
    }

    public final void T0() {
        boolean z;
        int M = ol.M(56.0f) + a.getCurrentActionBarHeight() + ol.m + ((int) this.O1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - ol.n) - ol.M(34.0f);
        Rect rect = this.g2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        mc9 mc9Var = this.j1;
        mc9Var.setClipBounds(rect);
        if (z) {
            mc9Var.invalidate();
        }
    }

    public final void U0() {
        mc9 mc9Var;
        float f = ol.q.y;
        int i = 0;
        while (true) {
            mc9Var = this.j1;
            if (i >= mc9Var.getChildCount()) {
                break;
            }
            View childAt = mc9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + ol.m, f + ol.M(8.0f));
        gp0 gp0Var = this.X1;
        if (gp0Var.getTranslationY() != max) {
            gp0Var.setTranslationY(max);
            mc9Var.invalidate();
        }
    }

    public final void V0(Pair pair) {
        HashMap hashMap = this.Q1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.R1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new k03(this, (byte) 0));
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
                    ug5 ug5Var = new ug5(getContext(), tL_help_country);
                    ug5Var.setOnClickListener(new i03(this, (byte) 3));
                    this.Y1.a(ug5Var);
                    hashMap2.put(tL_help_country.iso2, ug5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        ug5 ug5Var = (ug5) view;
        if (ug5Var.E) {
            this.h2 = null;
            this.Y1.c(ug5Var);
            String countryIso2 = ug5Var.getCountryIso2();
            HashMap hashMap = this.a2;
            hashMap.remove(countryIso2);
            this.V1.c(hashMap.size(), true);
            this.U1.O(true);
            return;
        }
        ug5 ug5Var2 = this.h2;
        if (ug5Var2 != null) {
            ug5Var2.a();
        }
        this.h2 = ug5Var;
        ug5Var.b();
    }

    @Override
    public final void Y() {
        T0();
        U0();
    }

    @Override
    public final void G(float f, int i) {
    }
}
