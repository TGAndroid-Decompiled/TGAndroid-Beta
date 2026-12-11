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
public final class v03 extends wz0 implements za4 {
    public static final int i2 = 0;
    public final ab4 O1;
    public final on0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public rhc U1;
    public final l61 V1;
    public final v8 W1;
    public final sp0 X1;
    public final du4 Y1;
    public final ab5 Z1;
    public final HashMap a2;
    public xhd b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public li5 h2;

    public v03(Context context, ewb ewbVar) {
        super(ewbVar, context, true);
        String country;
        r63 r63Var = r63.h;
        this.O1 = new ab4(3, this, r63Var, 350L);
        this.P1 = new on0(4, this, r63Var, 320L, false);
        this.Q1 = new HashMap();
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.a2 = new HashMap();
        this.g2 = new Rect();
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.r1 = false;
        this.d2 = li7.s1(this.a).n4.U.f();
        am.T(getWindow());
        ye9 ye9Var = this.j1;
        int i = this.s0;
        ye9Var.setPadding(i, 0, i, am.M(68.0f) + am.n);
        this.j1.setClipToPadding(false);
        this.j1.j(new pq2(this, (byte) 4));
        this.j1.setOnItemClickListener(new s03(this, ewbVar, context));
        l61 l61Var = new l61(ewbVar, context, true);
        this.V1 = l61Var;
        l61Var.f();
        l61Var.setCountFilled(true);
        l61Var.setText(jh6.M0(2131745602, null));
        l61Var.setOnClickListener(new p03(this, (byte) 0));
        v8 v8Var = new v8(this, context);
        this.W1 = v8Var;
        hxb.X(v8Var, jwb.Hi, ewbVar);
        v8Var.setText(jh6.M0(2131745602, null));
        v8Var.setTypeface(am.o());
        v8Var.setTextSize(1, 14.0f);
        v8Var.setGravity(17);
        v8Var.setPadding(am.M(16.0f), 0, am.M(16.0f), 0);
        v8Var.setVisibility(8);
        n7f.a(v8Var);
        this.k1.x().addView(v8Var, b1f.t(-2, 48, 16, 12, 0, 12, 0));
        v8Var.setOnClickListener(new p03(this, (byte) 1));
        zt4 zt4Var = new zt4(context, ewbVar);
        String M0 = jh6.M0(2131746785, null);
        n7 n7Var = zt4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 15));
        du4 du4Var = new du4(context, this.a);
        this.Y1 = du4Var;
        du4Var.setDelegate(new q03(this));
        sp0 sp0Var = new sp0(this, ewbVar, context);
        this.X1 = sp0Var;
        int i3 = this.s0;
        sp0Var.setPadding(i3, 0, i3, 0);
        sp0Var.addView(zt4Var, b1f.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        sp0Var.addView(du4Var, b1f.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        ab5 ab5Var = new ab5(18, ewbVar, context);
        this.Z1 = ab5Var;
        ab5Var.setTranslationY(am.M(48.0f));
        ab5Var.b(jh6.M0(2131745466, null), jh6.M0(2131751416, null), new p03(this, (byte) 2));
        sp0Var.addView(ab5Var, b1f.e(-1, 32, 48));
        this.b.addView(sp0Var, b1f.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(am.M(10.0f) + this.s0, am.M(10.0f), am.M(10.0f) + this.s0, am.M(10.0f) + am.n);
        frameLayout.addView(l61Var, b1f.c(48.0f, -1));
        this.b.addView(frameLayout, b1f.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-am.n) - am.M(68.0f));
        this.b.addView(frameLayout2, b1f.e(-1, 150, 80));
        he3 he3Var = new he3();
        he3Var.n(350L);
        he3Var.o(r63Var);
        he3Var.C = false;
        he3Var.m = false;
        this.j1.setItemAnimator(he3Var);
        this.j1.i(new t03(this, ewbVar));
        rg2 rg2Var = new rg2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(djc.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (jh6.D0().B != null) {
            country = jh6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new sf(rg2Var, (byte) 5));
        my0 my0Var = this.c;
        q03 q03Var = new q03(this);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(my0Var, q03Var);
    }

    @Override
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, true, new ia2(this, (byte) 13), this.H0);
        this.U1 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override
    public final CharSequence E0() {
        return jh6.M0(2131753275, null);
    }

    public final void T0() {
        boolean z;
        int M = am.M(56.0f) + a.getCurrentActionBarHeight() + am.m + ((int) this.O1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - am.n) - am.M(34.0f);
        Rect rect = this.g2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        ye9 ye9Var = this.j1;
        ye9Var.setClipBounds(rect);
        if (z) {
            ye9Var.invalidate();
        }
    }

    public final void U0() {
        ye9 ye9Var;
        float f = am.q.y;
        int i = 0;
        while (true) {
            ye9Var = this.j1;
            if (i >= ye9Var.getChildCount()) {
                break;
            }
            View childAt = ye9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + am.m, f + am.M(8.0f));
        sp0 sp0Var = this.X1;
        if (sp0Var.getTranslationY() != max) {
            sp0Var.setTranslationY(max);
            ye9Var.invalidate();
        }
    }

    public final void V0(Pair pair) {
        HashMap hashMap = this.Q1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.R1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new r03(this, (byte) 0));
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
                    li5 li5Var = new li5(getContext(), tL_help_country);
                    li5Var.setOnClickListener(new p03(this, (byte) 3));
                    this.Y1.a(li5Var);
                    hashMap2.put(tL_help_country.iso2, li5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        li5 li5Var = (li5) view;
        if (li5Var.E) {
            this.h2 = null;
            this.Y1.c(li5Var);
            String countryIso2 = li5Var.getCountryIso2();
            HashMap hashMap = this.a2;
            hashMap.remove(countryIso2);
            this.V1.c(hashMap.size(), true);
            this.U1.O(true);
            return;
        }
        li5 li5Var2 = this.h2;
        if (li5Var2 != null) {
            li5Var2.a();
        }
        this.h2 = li5Var;
        li5Var.b();
    }

    @Override
    public final void Y() {
        T0();
        U0();
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 3) {
            T0();
            this.Z1.setTranslationY(am.M(48.0f) + f);
            this.X1.invalidate();
        } else if (i == 4) {
            gt4.d(this.W1, f);
        }
    }

    @Override
    public final void I(float f, int i) {
    }
}
