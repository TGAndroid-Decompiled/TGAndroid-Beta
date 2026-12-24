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
import org.telegram.tlgen.TLMethod_help_getCountriesList;
import org.telegram.ui.ActionBar.a;
public final class f13 extends sz0 implements nb4 {
    public static final int i2 = 0;
    public final ob4 O1;
    public final mn0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public jmc U1;
    public final l61 V1;
    public final w8 W1;
    public final qp0 X1;
    public final su4 Y1;
    public final ec5 Z1;
    public final HashMap a2;
    public d65 b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public wj5 h2;

    public f13(Context context, k0c k0cVar) {
        super(2, 0, k0cVar, context, true);
        String country;
        a73 a73Var = a73.h;
        this.O1 = new ob4(3, this, a73Var, 350L);
        this.P1 = new mn0(4, this, a73Var, 320L, false);
        this.Q1 = new HashMap();
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.a2 = new HashMap();
        this.g2 = new Rect();
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.r1 = false;
        this.d2 = pk7.u1(this.a).n4.Z.f();
        bm.T(getWindow());
        bi9 bi9Var = this.j1;
        int i = this.s0;
        bi9Var.setPadding(i, 0, i, bm.M(68.0f) + bm.n);
        this.j1.setClipToPadding(false);
        this.j1.l(new zq2(this, (byte) 4));
        this.j1.setOnItemClickListener(new c13(this, k0cVar, context));
        l61 l61Var = new l61(k0cVar, context, true);
        this.V1 = l61Var;
        l61Var.f();
        l61Var.setCountFilled(true);
        l61Var.setText(wi6.M0(2131745536, null));
        l61Var.setOnClickListener(new z03(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.W1 = w8Var;
        r1c.X(w8Var, p0c.Bi, k0cVar);
        w8Var.setText(wi6.M0(2131745536, null));
        w8Var.setTypeface(bm.o());
        w8Var.setTextSize(1, 14.0f);
        w8Var.setGravity(17);
        w8Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        w8Var.setVisibility(8);
        cdf.a(w8Var);
        this.k1.w().addView(w8Var, o6f.t(-2, 48, 16, 12, 0, 12, 0));
        w8Var.setOnClickListener(new z03(this, (byte) 1));
        ou4 ou4Var = new ou4(context, k0cVar);
        String M0 = wi6.M0(2131746719, null);
        n7 n7Var = ou4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 15));
        su4 su4Var = new su4(context, this.a);
        this.Y1 = su4Var;
        su4Var.setDelegate(new a13(this));
        qp0 qp0Var = new qp0(this, k0cVar, context);
        this.X1 = qp0Var;
        int i3 = this.s0;
        qp0Var.setPadding(i3, 0, i3, 0);
        qp0Var.addView(ou4Var, o6f.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        qp0Var.addView(su4Var, o6f.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        ec5 ec5Var = new ec5(18, k0cVar, context);
        this.Z1 = ec5Var;
        ec5Var.setTranslationY(bm.M(48.0f));
        ec5Var.b(wi6.M0(2131745400, null), wi6.M0(2131751413, null), new z03(this, (byte) 2));
        qp0Var.addView(ec5Var, o6f.e(-1, 32, 48));
        this.b.addView(qp0Var, o6f.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(10.0f) + this.s0, bm.M(10.0f), bm.M(10.0f) + this.s0, bm.M(10.0f) + bm.n);
        frameLayout.addView(l61Var, o6f.c(48.0f, -1));
        this.b.addView(frameLayout, o6f.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-bm.n) - bm.M(68.0f));
        this.b.addView(frameLayout2, o6f.e(-1, 150, 80));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73Var);
        qe3Var.C = false;
        qe3Var.m = false;
        this.j1.setItemAnimator(qe3Var);
        this.j1.i(new d13(this, k0cVar));
        ah2 ah2Var = new ah2(this, (byte) 29);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(znc.t0);
        TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
        if (wi6.D0().B != null) {
            country = wi6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tLMethod_help_getCountriesList, new tf(ah2Var, (byte) 5));
        iy0 iy0Var = this.c;
        a13 a13Var = new a13(this);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(iy0Var, a13Var);
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jmc jmcVar = new jmc(bi9Var, getContext(), this.a, 0, true, new ka2(this, (byte) 13), this.H0);
        this.U1 = jmcVar;
        jmcVar.r = false;
        return jmcVar;
    }

    @Override
    public final CharSequence F0() {
        return wi6.M0(2131753275, null);
    }

    public final void U0() {
        boolean z;
        int M = bm.M(56.0f) + a.getCurrentActionBarHeight() + bm.m + ((int) this.O1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - bm.n) - bm.M(34.0f);
        Rect rect = this.g2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        bi9 bi9Var = this.j1;
        bi9Var.setClipBounds(rect);
        if (z) {
            bi9Var.invalidate();
        }
    }

    public final void V0() {
        bi9 bi9Var;
        float f = bm.q.y;
        int i = 0;
        while (true) {
            bi9Var = this.j1;
            if (i >= bi9Var.getChildCount()) {
                break;
            }
            View childAt = bi9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + bm.m, f + bm.M(8.0f));
        qp0 qp0Var = this.X1;
        if (qp0Var.getTranslationY() != max) {
            qp0Var.setTranslationY(max);
            bi9Var.invalidate();
        }
    }

    public final void W0(Pair pair) {
        HashMap hashMap = this.Q1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.R1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new b13(this, (byte) 0));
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
                    wj5 wj5Var = new wj5(getContext(), tL_help_country);
                    wj5Var.setOnClickListener(new z03(this, (byte) 3));
                    this.Y1.a(wj5Var);
                    hashMap2.put(tL_help_country.iso2, wj5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void X0(View view) {
        wj5 wj5Var = (wj5) view;
        if (wj5Var.E) {
            this.h2 = null;
            this.Y1.c(wj5Var);
            String countryIso2 = wj5Var.getCountryIso2();
            HashMap hashMap = this.a2;
            hashMap.remove(countryIso2);
            this.V1.c(hashMap.size(), true);
            this.U1.O(true);
            return;
        }
        wj5 wj5Var2 = this.h2;
        if (wj5Var2 != null) {
            wj5Var2.a();
        }
        this.h2 = wj5Var;
        wj5Var.b();
    }

    @Override
    public final void Y() {
        U0();
        V0();
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 3) {
            U0();
            this.Z1.setTranslationY(bm.M(48.0f) + f);
            this.X1.invalidate();
        } else if (i == 4) {
            wt4.d(this.W1, f);
        }
    }

    @Override
    public final void o0(float f, int i) {
    }
}
