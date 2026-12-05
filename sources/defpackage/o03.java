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
public final class o03 extends mz0 implements sa4 {
    public static final int i2 = 0;
    public final ta4 O1;
    public final dn0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public ahc U1;
    public final b61 V1;
    public final u8 W1;
    public final hp0 X1;
    public final wt4 Y1;
    public final q95 Z1;
    public final HashMap a2;
    public ghd b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public ch5 h2;

    public o03(Context context, hvb hvbVar) {
        super(hvbVar, context, true);
        String country;
        j63 j63Var = j63.h;
        this.O1 = new ta4(3, this, j63Var, 350L);
        this.P1 = new dn0(4, this, j63Var, 320L, false);
        this.Q1 = new HashMap();
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.a2 = new HashMap();
        this.g2 = new Rect();
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.r1 = false;
        this.d2 = kh7.s1(this.a).n4.U.f();
        pl.T(getWindow());
        td9 td9Var = this.j1;
        int i = this.s0;
        td9Var.setPadding(i, 0, i, pl.M(68.0f) + pl.n);
        this.j1.setClipToPadding(false);
        this.j1.j(new hq2(this, (byte) 4));
        this.j1.setOnItemClickListener(new l03(this, hvbVar, context));
        b61 b61Var = new b61(hvbVar, context, true);
        this.V1 = b61Var;
        b61Var.f();
        b61Var.setCountFilled(true);
        b61Var.setText(ag6.M0(2131745618, null));
        b61Var.setOnClickListener(new i03(this, (byte) 0));
        u8 u8Var = new u8(this, context);
        this.W1 = u8Var;
        jwb.X(u8Var, lvb.Ji, hvbVar);
        u8Var.setText(ag6.M0(2131745618, null));
        u8Var.setTypeface(pl.o());
        u8Var.setTextSize(1, 14.0f);
        u8Var.setGravity(17);
        u8Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        u8Var.setVisibility(8);
        x6f.a(u8Var);
        this.k1.w().addView(u8Var, j0f.t(-2, 48, 16, 12, 0, 12, 0));
        u8Var.setOnClickListener(new i03(this, (byte) 1));
        st4 st4Var = new st4(context, hvbVar);
        String M0 = ag6.M0(2131746801, null);
        m7 m7Var = st4Var.r;
        m7Var.setHint(M0);
        m7Var.addTextChangedListener(new c7(this, (byte) 16));
        wt4 wt4Var = new wt4(context, this.a);
        this.Y1 = wt4Var;
        wt4Var.setDelegate(new j03(this));
        hp0 hp0Var = new hp0(this, hvbVar, context);
        this.X1 = hp0Var;
        int i3 = this.s0;
        hp0Var.setPadding(i3, 0, i3, 0);
        hp0Var.addView(st4Var, j0f.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        hp0Var.addView(wt4Var, j0f.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        q95 q95Var = new q95(18, hvbVar, context);
        this.Z1 = q95Var;
        q95Var.setTranslationY(pl.M(48.0f));
        q95Var.b(ag6.M0(2131745482, null), ag6.M0(2131751414, null), new i03(this, (byte) 2));
        hp0Var.addView(q95Var, j0f.e(-1, 32, 48));
        this.b.addView(hp0Var, j0f.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pl.M(10.0f) + this.s0, pl.M(10.0f), pl.M(10.0f) + this.s0, pl.M(10.0f) + pl.n);
        frameLayout.addView(b61Var, j0f.c(48.0f, -1));
        this.b.addView(frameLayout, j0f.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-pl.n) - pl.M(68.0f));
        this.b.addView(frameLayout2, j0f.e(-1, 150, 80));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63Var);
        yd3Var.C = false;
        yd3Var.m = false;
        this.j1.setItemAnimator(yd3Var);
        this.j1.i(new m03(this, hvbVar));
        jg2 jg2Var = new jg2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(nic.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (ag6.D0().B != null) {
            country = ag6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new gf(jg2Var, (byte) 5));
        cy0 cy0Var = this.c;
        j03 j03Var = new j03(this);
        WeakHashMap weakHashMap = zoc.a;
        roc.i(cy0Var, j03Var);
    }

    @Override
    public final void A(int i, float f, float f2, ta4 ta4Var) {
        if (i == 3) {
            T0();
            this.Z1.setTranslationY(pl.M(48.0f) + f);
            this.X1.invalidate();
        } else if (i == 4) {
            at4.d(this.W1, f);
        }
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        ahc ahcVar = new ahc(td9Var, getContext(), this.a, 0, true, new ba2(this, (byte) 13), this.H0);
        this.U1 = ahcVar;
        ahcVar.r = false;
        return ahcVar;
    }

    @Override
    public final CharSequence E0() {
        return ag6.M0(2131753273, null);
    }

    public final void T0() {
        boolean z;
        int M = pl.M(56.0f) + a.getCurrentActionBarHeight() + pl.m + ((int) this.O1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - pl.n) - pl.M(34.0f);
        Rect rect = this.g2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        td9 td9Var = this.j1;
        td9Var.setClipBounds(rect);
        if (z) {
            td9Var.invalidate();
        }
    }

    public final void U0() {
        td9 td9Var;
        float f = pl.q.y;
        int i = 0;
        while (true) {
            td9Var = this.j1;
            if (i >= td9Var.getChildCount()) {
                break;
            }
            View childAt = td9Var.getChildAt(i);
            if (RecyclerView.S(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + pl.m, f + pl.M(8.0f));
        hp0 hp0Var = this.X1;
        if (hp0Var.getTranslationY() != max) {
            hp0Var.setTranslationY(max);
            td9Var.invalidate();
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
                    ch5 ch5Var = new ch5(getContext(), tL_help_country);
                    ch5Var.setOnClickListener(new i03(this, (byte) 3));
                    this.Y1.a(ch5Var);
                    hashMap2.put(tL_help_country.iso2, ch5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        ch5 ch5Var = (ch5) view;
        if (ch5Var.E) {
            this.h2 = null;
            this.Y1.c(ch5Var);
            String countryIso2 = ch5Var.getCountryIso2();
            HashMap hashMap = this.a2;
            hashMap.remove(countryIso2);
            this.V1.c(hashMap.size(), true);
            this.U1.O(true);
            return;
        }
        ch5 ch5Var2 = this.h2;
        if (ch5Var2 != null) {
            ch5Var2.a();
        }
        this.h2 = ch5Var;
        ch5Var.b();
    }

    @Override
    public final void Y() {
        T0();
        U0();
    }

    @Override
    public final void J(float f, int i) {
    }
}
