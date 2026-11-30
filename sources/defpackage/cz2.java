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
public final class cz2 extends oy0 implements d94 {
    public static final int m2 = 0;
    public final e94 S1;
    public final fm0 T1;
    public final HashMap U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public String X1;
    public jdc Y1;
    public final d51 Z1;
    public final t8 a2;
    public final jo0 b2;
    public final xr4 c2;
    public final p75 d2;
    public final HashMap e2;
    public o15 f2;
    public int g2;
    public final int h2;
    public final FrameLayout i2;
    public HashSet j2;
    public final Rect k2;
    public bf5 l2;

    public cz2(Context context, trb trbVar) {
        super(trbVar, context, true);
        String country;
        v43 v43Var = v43.h;
        this.S1 = new e94(3, this, v43Var, 350L);
        this.T1 = new fm0(4, this, v43Var, 320L, false);
        this.U1 = new HashMap();
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.e2 = new HashMap();
        this.k2 = new Rect();
        this.x = true;
        this.n = false;
        this.F1 = false;
        this.v1 = false;
        this.h2 = ef7.s1(this.a).l4.S.f();
        hl.T(getWindow());
        ra9 ra9Var = this.n1;
        int i = this.u0;
        ra9Var.setPadding(i, 0, i, hl.M(68.0f) + hl.n);
        this.n1.setClipToPadding(false);
        this.n1.j(new dp2(this, (byte) 3));
        this.n1.setOnItemClickListener(new zy2(this, trbVar, context));
        d51 d51Var = new d51(trbVar, context, true);
        this.Z1 = d51Var;
        d51Var.f();
        d51Var.setCountFilled(true);
        d51Var.setText(xd6.M0(2131745666, null));
        d51Var.setOnClickListener(new wy2(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.a2 = t8Var;
        vsb.X(t8Var, xrb.Ji, trbVar);
        t8Var.setText(xd6.M0(2131745666, null));
        t8Var.setTypeface(hl.o());
        t8Var.setTextSize(1, 14.0f);
        t8Var.setGravity(17);
        t8Var.setPadding(hl.M(16.0f), 0, hl.M(16.0f), 0);
        t8Var.setVisibility(8);
        c3f.a(t8Var);
        this.o1.t().addView(t8Var, rwe.t(-2, 48, 16, 12, 0, 12, 0));
        t8Var.setOnClickListener(new wy2(this, (byte) 1));
        tr4 tr4Var = new tr4(context, trbVar);
        String M0 = xd6.M0(2131746846, null);
        l7 l7Var = tr4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new b7(this, (byte) 16));
        xr4 xr4Var = new xr4(context, this.a);
        this.c2 = xr4Var;
        xr4Var.setDelegate(new xy2(this));
        jo0 jo0Var = new jo0(this, trbVar, context);
        this.b2 = jo0Var;
        int i2 = this.u0;
        jo0Var.setPadding(i2, 0, i2, 0);
        jo0Var.addView(tr4Var, rwe.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        jo0Var.addView(xr4Var, rwe.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        p75 p75Var = new p75(18, trbVar, context);
        this.d2 = p75Var;
        p75Var.setTranslationY(hl.M(48.0f));
        p75Var.b(xd6.M0(2131745530, null), xd6.M0(2131751414, null), new wy2(this, (byte) 2));
        jo0Var.addView(p75Var, rwe.e(-1, 32, 48));
        this.b.addView(jo0Var, rwe.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(hl.M(10.0f) + this.u0, hl.M(10.0f), hl.M(10.0f) + this.u0, hl.M(10.0f) + hl.n);
        frameLayout.addView(d51Var, rwe.c(48.0f, -1));
        this.b.addView(frameLayout, rwe.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.i2 = frameLayout2;
        frameLayout2.setTranslationY((-hl.n) - hl.M(68.0f));
        this.b.addView(frameLayout2, rwe.e(-1, 150, 80));
        lc3 lc3Var = new lc3();
        lc3Var.n(350L);
        lc3Var.o(v43Var);
        lc3Var.C = false;
        lc3Var.m = false;
        this.n1.setItemAnimator(lc3Var);
        this.n1.i(new az2(this, trbVar));
        df2 df2Var = new df2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wec.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (xd6.D0().B != null) {
            country = xd6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new ye(df2Var, (byte) 5));
        ex0 ex0Var = this.c;
        xy2 xy2Var = new xy2(this);
        WeakHashMap weakHashMap = hlc.a;
        zkc.i(ex0Var, xy2Var);
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 3) {
            Z0();
            this.d2.setTranslationY(hl.M(48.0f) + f);
            this.b2.invalidate();
        } else if (i == 4) {
            br4.d(this.a2, f);
        }
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        jdc jdcVar = new jdc(ra9Var, getContext(), this.a, 0, true, new u82(this, (byte) 13), this.J0);
        this.Y1 = jdcVar;
        jdcVar.r = false;
        return jdcVar;
    }

    @Override
    public final CharSequence K0() {
        return xd6.M0(2131753273, null);
    }

    public final void Z0() {
        boolean z;
        int M = hl.M(56.0f) + a.getCurrentActionBarHeight() + hl.m + ((int) this.S1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - hl.n) - hl.M(34.0f);
        Rect rect = this.k2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        ra9 ra9Var = this.n1;
        ra9Var.setClipBounds(rect);
        if (z) {
            ra9Var.invalidate();
        }
    }

    public final void a1() {
        ra9 ra9Var;
        float f = hl.q.y;
        int i = 0;
        while (true) {
            ra9Var = this.n1;
            if (i >= ra9Var.getChildCount()) {
                break;
            }
            View childAt = ra9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + hl.m, f + hl.M(8.0f));
        jo0 jo0Var = this.b2;
        if (jo0Var.getTranslationY() != max) {
            jo0Var.setTranslationY(max);
            ra9Var.invalidate();
        }
    }

    public final void b1(Pair pair) {
        HashMap hashMap = this.U1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.V1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new yy2(this, (byte) 0));
        HashSet hashSet = this.j2;
        HashMap hashMap2 = this.e2;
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
                    bf5 bf5Var = new bf5(getContext(), tL_help_country);
                    bf5Var.setOnClickListener(new wy2(this, (byte) 3));
                    this.c2.a(bf5Var);
                    hashMap2.put(tL_help_country.iso2, bf5Var);
                }
            }
        }
        this.Y1.O(true);
        this.Z1.c(hashMap2.size(), true);
    }

    @Override
    public final void c0() {
        Z0();
        a1();
    }

    public final void c1(View view) {
        bf5 bf5Var = (bf5) view;
        if (bf5Var.E) {
            this.l2 = null;
            this.c2.c(bf5Var);
            String countryIso2 = bf5Var.getCountryIso2();
            HashMap hashMap = this.e2;
            hashMap.remove(countryIso2);
            this.Z1.c(hashMap.size(), true);
            this.Y1.O(true);
            return;
        }
        bf5 bf5Var2 = this.l2;
        if (bf5Var2 != null) {
            bf5Var2.a();
        }
        this.l2 = bf5Var;
        bf5Var.b();
    }

    @Override
    public final void X(float f, int i) {
    }
}
