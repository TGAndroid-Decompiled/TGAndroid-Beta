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
public final class i13 extends wz0 implements nb4 {
    public static final int i2 = 0;
    public final ob4 O1;
    public final on0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public kjc U1;
    public final o61 V1;
    public final w8 W1;
    public final sp0 X1;
    public final qu4 Y1;
    public final sb5 Z1;
    public final HashMap a2;
    public vv9 b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public gj5 h2;

    public i13(Context context, rxb rxbVar) {
        super(rxbVar, context, true);
        String country;
        f73 f73Var = f73.h;
        this.O1 = new ob4(3, this, f73Var, 350L);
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
        this.d2 = ij7.s1(this.a).n4.U.f();
        bm.T(getWindow());
        ag9 ag9Var = this.j1;
        int i = this.s0;
        ag9Var.setPadding(i, 0, i, bm.M(68.0f) + bm.n);
        this.j1.setClipToPadding(false);
        this.j1.k(new br2(this, (byte) 4));
        this.j1.setOnItemClickListener(new f13(this, rxbVar, context));
        o61 o61Var = new o61(rxbVar, context, true);
        this.V1 = o61Var;
        o61Var.f();
        o61Var.setCountFilled(true);
        o61Var.setText(fi6.M0(2131745586, null));
        o61Var.setOnClickListener(new c13(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.W1 = w8Var;
        xyb.X(w8Var, vxb.Bi, rxbVar);
        w8Var.setText(fi6.M0(2131745586, null));
        w8Var.setTypeface(bm.o());
        w8Var.setTextSize(1, 14.0f);
        w8Var.setGravity(17);
        w8Var.setPadding(bm.M(16.0f), 0, bm.M(16.0f), 0);
        w8Var.setVisibility(8);
        h9f.a(w8Var);
        this.k1.x().addView(w8Var, x2f.t(-2, 48, 16, 12, 0, 12, 0));
        w8Var.setOnClickListener(new c13(this, (byte) 1));
        mu4 mu4Var = new mu4(context, rxbVar);
        String M0 = fi6.M0(2131746769, null);
        n7 n7Var = mu4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 15));
        qu4 qu4Var = new qu4(context, this.a);
        this.Y1 = qu4Var;
        qu4Var.setDelegate(new d13(this));
        sp0 sp0Var = new sp0(this, rxbVar, context);
        this.X1 = sp0Var;
        int i3 = this.s0;
        sp0Var.setPadding(i3, 0, i3, 0);
        sp0Var.addView(mu4Var, x2f.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        sp0Var.addView(qu4Var, x2f.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        sb5 sb5Var = new sb5(18, rxbVar, context);
        this.Z1 = sb5Var;
        sb5Var.setTranslationY(bm.M(48.0f));
        sb5Var.b(fi6.M0(2131745450, null), fi6.M0(2131751416, null), new c13(this, (byte) 2));
        sp0Var.addView(sb5Var, x2f.e(-1, 32, 48));
        this.b.addView(sp0Var, x2f.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(bm.M(10.0f) + this.s0, bm.M(10.0f), bm.M(10.0f) + this.s0, bm.M(10.0f) + bm.n);
        frameLayout.addView(o61Var, x2f.c(48.0f, -1));
        this.b.addView(frameLayout, x2f.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-bm.n) - bm.M(68.0f));
        this.b.addView(frameLayout2, x2f.e(-1, 150, 80));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73Var);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        this.j1.i(new g13(this, rxbVar));
        ah2 ah2Var = new ah2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(wkc.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (fi6.D0().B != null) {
            country = fi6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new tf(ah2Var, (byte) 5));
        my0 my0Var = this.c;
        d13 d13Var = new d13(this);
        WeakHashMap weakHashMap = jrc.a;
        brc.i(my0Var, d13Var);
    }

    @Override
    public final zf9 B0(ag9 ag9Var) {
        kjc kjcVar = new kjc(ag9Var, getContext(), this.a, 0, true, new la2(this, (byte) 13), this.H0);
        this.U1 = kjcVar;
        kjcVar.r = false;
        return kjcVar;
    }

    @Override
    public final CharSequence E0() {
        return fi6.M0(2131753275, null);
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
        ag9 ag9Var = this.j1;
        ag9Var.setClipBounds(rect);
        if (z) {
            ag9Var.invalidate();
        }
    }

    public final void U0() {
        ag9 ag9Var;
        float f = bm.q.y;
        int i = 0;
        while (true) {
            ag9Var = this.j1;
            if (i >= ag9Var.getChildCount()) {
                break;
            }
            View childAt = ag9Var.getChildAt(i);
            if (RecyclerView.T(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + bm.m, f + bm.M(8.0f));
        sp0 sp0Var = this.X1;
        if (sp0Var.getTranslationY() != max) {
            sp0Var.setTranslationY(max);
            ag9Var.invalidate();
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
                    gj5 gj5Var = new gj5(getContext(), tL_help_country);
                    gj5Var.setOnClickListener(new c13(this, (byte) 3));
                    this.Y1.a(gj5Var);
                    hashMap2.put(tL_help_country.iso2, gj5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        gj5 gj5Var = (gj5) view;
        if (gj5Var.E) {
            this.h2 = null;
            this.Y1.c(gj5Var);
            String countryIso2 = gj5Var.getCountryIso2();
            HashMap hashMap = this.a2;
            hashMap.remove(countryIso2);
            this.V1.c(hashMap.size(), true);
            this.U1.O(true);
            return;
        }
        gj5 gj5Var2 = this.h2;
        if (gj5Var2 != null) {
            gj5Var2.a();
        }
        this.h2 = gj5Var;
        gj5Var.b();
    }

    @Override
    public final void Y() {
        T0();
        U0();
    }

    @Override
    public final void w(int i, float f, float f2, ob4 ob4Var) {
        if (i == 3) {
            T0();
            this.Z1.setTranslationY(bm.M(48.0f) + f);
            this.X1.invalidate();
        } else if (i == 4) {
            tt4.d(this.W1, f);
        }
    }

    @Override
    public final void F(float f, int i) {
    }
}
