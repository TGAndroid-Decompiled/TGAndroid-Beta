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
public final class az2 extends oy0 implements b94 {
    public static final int m2 = 0;
    public final c94 S1;
    public final fm0 T1;
    public final HashMap U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public String X1;
    public ccc Y1;
    public final d51 Z1;
    public final t8 a2;
    public final jo0 b2;
    public final sr4 c2;
    public final m65 d2;
    public final HashMap e2;
    public t05 f2;
    public int g2;
    public final int h2;
    public final FrameLayout i2;
    public HashSet j2;
    public final Rect k2;
    public xd5 l2;

    public az2(Context context, kqb kqbVar) {
        super(kqbVar, context, true);
        String country;
        t43 t43Var = t43.h;
        this.S1 = new c94(3, this, t43Var, 350L);
        this.T1 = new fm0(4, this, t43Var, 320L, false);
        this.U1 = new HashMap();
        this.V1 = new ArrayList();
        this.W1 = new ArrayList();
        this.e2 = new HashMap();
        this.k2 = new Rect();
        this.x = true;
        this.n = false;
        this.F1 = false;
        this.v1 = false;
        this.h2 = ce7.s1(this.a).l4.S.f();
        gl.T(getWindow());
        l99 l99Var = this.n1;
        int i = this.u0;
        l99Var.setPadding(i, 0, i, gl.M(68.0f) + gl.n);
        this.n1.setClipToPadding(false);
        this.n1.j(new cp2(this, (byte) 3));
        this.n1.setOnItemClickListener(new xy2(this, kqbVar, context));
        d51 d51Var = new d51(kqbVar, context, true);
        this.Z1 = d51Var;
        d51Var.f();
        d51Var.setCountFilled(true);
        d51Var.setText(sc6.M0(2131745666, null));
        d51Var.setOnClickListener(new uy2(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.a2 = t8Var;
        nrb.X(t8Var, pqb.Ji, kqbVar);
        t8Var.setText(sc6.M0(2131745666, null));
        t8Var.setTypeface(gl.o());
        t8Var.setTextSize(1, 14.0f);
        t8Var.setGravity(17);
        t8Var.setPadding(gl.M(16.0f), 0, gl.M(16.0f), 0);
        t8Var.setVisibility(8);
        g1f.a(t8Var);
        this.o1.u().addView(t8Var, que.t(-2, 48, 16, 12, 0, 12, 0));
        t8Var.setOnClickListener(new uy2(this, (byte) 1));
        or4 or4Var = new or4(context, kqbVar);
        String M0 = sc6.M0(2131746846, null);
        l7 l7Var = or4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new b7(this, (byte) 16));
        sr4 sr4Var = new sr4(context, this.a);
        this.c2 = sr4Var;
        sr4Var.setDelegate(new vy2(this));
        jo0 jo0Var = new jo0(this, kqbVar, context);
        this.b2 = jo0Var;
        int i2 = this.u0;
        jo0Var.setPadding(i2, 0, i2, 0);
        jo0Var.addView(or4Var, que.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        jo0Var.addView(sr4Var, que.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        m65 m65Var = new m65(18, kqbVar, context);
        this.d2 = m65Var;
        m65Var.setTranslationY(gl.M(48.0f));
        m65Var.b(sc6.M0(2131745530, null), sc6.M0(2131751414, null), new uy2(this, (byte) 2));
        jo0Var.addView(m65Var, que.e(-1, 32, 48));
        this.b.addView(jo0Var, que.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(gl.M(10.0f) + this.u0, gl.M(10.0f), gl.M(10.0f) + this.u0, gl.M(10.0f) + gl.n);
        frameLayout.addView(d51Var, que.c(48.0f, -1));
        this.b.addView(frameLayout, que.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.i2 = frameLayout2;
        frameLayout2.setTranslationY((-gl.n) - gl.M(68.0f));
        this.b.addView(frameLayout2, que.e(-1, 150, 80));
        ic3 ic3Var = new ic3();
        ic3Var.n(350L);
        ic3Var.o(t43Var);
        ic3Var.C = false;
        ic3Var.m = false;
        this.n1.setItemAnimator(ic3Var);
        this.n1.i(new yy2(this, kqbVar));
        cf2 cf2Var = new cf2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(pdc.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (sc6.D0().B != null) {
            country = sc6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new xe(cf2Var, (byte) 5));
        ex0 ex0Var = this.c;
        vy2 vy2Var = new vy2(this);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(ex0Var, vy2Var);
    }

    @Override
    public final k99 H0(l99 l99Var) {
        ccc cccVar = new ccc(l99Var, getContext(), this.a, 0, true, new t82(this, (byte) 13), this.J0);
        this.Y1 = cccVar;
        cccVar.r = false;
        return cccVar;
    }

    @Override
    public final CharSequence K0() {
        return sc6.M0(2131753273, null);
    }

    public final void Z0() {
        boolean z;
        int M = gl.M(56.0f) + a.getCurrentActionBarHeight() + gl.m + ((int) this.S1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - gl.n) - gl.M(34.0f);
        Rect rect = this.k2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        l99 l99Var = this.n1;
        l99Var.setClipBounds(rect);
        if (z) {
            l99Var.invalidate();
        }
    }

    public final void a1() {
        l99 l99Var;
        float f = gl.q.y;
        int i = 0;
        while (true) {
            l99Var = this.n1;
            if (i >= l99Var.getChildCount()) {
                break;
            }
            View childAt = l99Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + gl.m, f + gl.M(8.0f));
        jo0 jo0Var = this.b2;
        if (jo0Var.getTranslationY() != max) {
            jo0Var.setTranslationY(max);
            l99Var.invalidate();
        }
    }

    @Override
    public final void b0() {
        Z0();
        a1();
    }

    public final void b1(Pair pair) {
        HashMap hashMap = this.U1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.V1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new wy2(this, (byte) 0));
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
                    xd5 xd5Var = new xd5(getContext(), tL_help_country);
                    xd5Var.setOnClickListener(new uy2(this, (byte) 3));
                    this.c2.a(xd5Var);
                    hashMap2.put(tL_help_country.iso2, xd5Var);
                }
            }
        }
        this.Y1.O(true);
        this.Z1.c(hashMap2.size(), true);
    }

    public final void c1(View view) {
        xd5 xd5Var = (xd5) view;
        if (xd5Var.E) {
            this.l2 = null;
            this.c2.c(xd5Var);
            String countryIso2 = xd5Var.getCountryIso2();
            HashMap hashMap = this.e2;
            hashMap.remove(countryIso2);
            this.Z1.c(hashMap.size(), true);
            this.Y1.O(true);
            return;
        }
        xd5 xd5Var2 = this.l2;
        if (xd5Var2 != null) {
            xd5Var2.a();
        }
        this.l2 = xd5Var;
        xd5Var.b();
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 3) {
            Z0();
            this.d2.setTranslationY(gl.M(48.0f) + f);
            this.b2.invalidate();
        } else if (i == 4) {
            wq4.d(this.a2, f);
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
