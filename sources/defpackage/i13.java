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
public final class i13 extends wz0 implements qb4 {
    public static final int i2 = 0;
    public final rb4 O1;
    public final on0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public tjc U1;
    public final o61 V1;
    public final w8 W1;
    public final sp0 X1;
    public final tu4 Y1;
    public final vb5 Z1;
    public final HashMap a2;
    public zv9 b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public jj5 h2;

    public i13(Context context, ayb aybVar) {
        super(aybVar, context, true);
        String country;
        f73 f73Var = f73.h;
        this.O1 = new rb4(3, this, f73Var, 350L);
        this.P1 = new on0(4, this, f73Var, 320L, false);
        this.Q1 = new HashMap();
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.a2 = new HashMap();
        this.g2 = new Rect();
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.r1 = false;
        this.d2 = mj7.s1(this.a).n4.U.f();
        bm.T(getWindow());
        eg9 eg9Var = this.j1;
        int i = this.s0;
        eg9Var.setPadding(i, 0, i, bm.M(68.0f) + bm.n);
        this.j1.setClipToPadding(false);
        this.j1.k(new br2(this, (byte) 4));
        this.j1.setOnItemClickListener(new f13(this, aybVar, context));
        o61 o61Var = new o61(aybVar, context, true);
        this.V1 = o61Var;
        o61Var.f();
        o61Var.setCountFilled(true);
        o61Var.setText(ii6.M0(2131745586, null));
        o61Var.setOnClickListener(new c13(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.W1 = w8Var;
        gzb.X(w8Var, eyb.Bi, aybVar);
        w8Var.setText(ii6.M0(2131745586, null));
        w8Var.setTypeface(bm.o());
        w8Var.setTextSize(1, 14.0f);
        w8Var.setGravity(17);
        w8Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        w8Var.setVisibility(8);
        t9f.a(w8Var);
        this.k1.x().addView(w8Var, j3f.t(-2, 48, 16, 12, 0, 12, 0));
        w8Var.setOnClickListener(new c13(this, (byte) 1));
        pu4 pu4Var = new pu4(context, aybVar);
        String M0 = ii6.M0(2131746769, null);
        n7 n7Var = pu4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 15));
        tu4 tu4Var = new tu4(context, this.a);
        this.Y1 = tu4Var;
        tu4Var.setDelegate(new d13(this));
        sp0 sp0Var = new sp0(this, aybVar, context);
        this.X1 = sp0Var;
        int i3 = this.s0;
        sp0Var.setPadding(i3, 0, i3, 0);
        sp0Var.addView(pu4Var, j3f.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        sp0Var.addView(tu4Var, j3f.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        vb5 vb5Var = new vb5(18, aybVar, context);
        this.Z1 = vb5Var;
        vb5Var.setTranslationY(bm.M(48.0f));
        vb5Var.b(ii6.M0(2131745450, null), ii6.M0(2131751416, null), new c13(this, (byte) 2));
        sp0Var.addView(vb5Var, j3f.e(-1, 32, 48));
        this.b.addView(sp0Var, j3f.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(10.0f) + this.s0, bm.M(10.0f), bm.M(10.0f) + this.s0, bm.M(10.0f) + bm.n);
        frameLayout.addView(o61Var, j3f.c(48.0f, -1));
        this.b.addView(frameLayout, j3f.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-bm.n) - bm.M(68.0f));
        this.b.addView(frameLayout2, j3f.e(-1, 150, 80));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73Var);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        this.j1.i(new g13(this, aybVar));
        ah2 ah2Var = new ah2(this, (byte) 29);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(glc.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (ii6.D0().B != null) {
            country = ii6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new tf(ah2Var, (byte) 5));
        my0 my0Var = this.c;
        d13 d13Var = new d13(this);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(my0Var, d13Var);
    }

    @Override
    public final dg9 B0(eg9 eg9Var) {
        tjc tjcVar = new tjc(eg9Var, getContext(), this.a, 0, true, new la2(this, (byte) 13), this.H0);
        this.U1 = tjcVar;
        tjcVar.r = false;
        return tjcVar;
    }

    @Override
    public final CharSequence E0() {
        return ii6.M0(2131753275, null);
    }

    public final void T0() {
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
        eg9 eg9Var = this.j1;
        eg9Var.setClipBounds(rect);
        if (z) {
            eg9Var.invalidate();
        }
    }

    public final void U0() {
        eg9 eg9Var;
        float f = bm.q.y;
        int i = 0;
        while (true) {
            eg9Var = this.j1;
            if (i >= eg9Var.getChildCount()) {
                break;
            }
            View childAt = eg9Var.getChildAt(i);
            if (RecyclerView.T(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + bm.m, f + bm.M(8.0f));
        sp0 sp0Var = this.X1;
        if (sp0Var.getTranslationY() != max) {
            sp0Var.setTranslationY(max);
            eg9Var.invalidate();
        }
    }

    public final void V0(Pair pair) {
        HashMap hashMap = this.Q1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.R1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new e13(this, (byte) 0));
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
                    jj5 jj5Var = new jj5(getContext(), tL_help_country);
                    jj5Var.setOnClickListener(new c13(this, (byte) 3));
                    this.Y1.a(jj5Var);
                    hashMap2.put(tL_help_country.iso2, jj5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        jj5 jj5Var = (jj5) view;
        if (jj5Var.E) {
            this.h2 = null;
            this.Y1.c(jj5Var);
            String countryIso2 = jj5Var.getCountryIso2();
            HashMap hashMap = this.a2;
            hashMap.remove(countryIso2);
            this.V1.c(hashMap.size(), true);
            this.U1.O(true);
            return;
        }
        jj5 jj5Var2 = this.h2;
        if (jj5Var2 != null) {
            jj5Var2.a();
        }
        this.h2 = jj5Var;
        jj5Var.b();
    }

    @Override
    public final void Y() {
        T0();
        U0();
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 3) {
            T0();
            this.Z1.setTranslationY(bm.M(48.0f) + f);
            this.X1.invalidate();
        } else if (i == 4) {
            wt4.d(this.W1, f);
        }
    }

    @Override
    public final void E(float f, int i) {
    }
}
