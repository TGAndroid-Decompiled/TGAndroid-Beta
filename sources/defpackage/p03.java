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
public final class p03 extends mz0 implements ta4 {
    public static final int i2 = 0;
    public final ua4 O1;
    public final dn0 P1;
    public final HashMap Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public String T1;
    public lfc U1;
    public final b61 V1;
    public final t8 W1;
    public final hp0 X1;
    public final ot4 Y1;
    public final i95 Z1;
    public final HashMap a2;
    public rfd b2;
    public int c2;
    public final int d2;
    public final FrameLayout e2;
    public HashSet f2;
    public final Rect g2;
    public vg5 h2;

    public p03(Context context, stb stbVar) {
        super(stbVar, context, true);
        String country;
        k63 k63Var = k63.h;
        this.O1 = new ua4(3, this, k63Var, 350L);
        this.P1 = new dn0(4, this, k63Var, 320L, false);
        this.Q1 = new HashMap();
        this.R1 = new ArrayList();
        this.S1 = new ArrayList();
        this.a2 = new HashMap();
        this.g2 = new Rect();
        this.w = true;
        this.h = false;
        this.B1 = false;
        this.r1 = false;
        this.d2 = ah7.s1(this.a).n4.T.f();
        pl.T(getWindow());
        mc9 mc9Var = this.j1;
        int i = this.s0;
        mc9Var.setPadding(i, 0, i, pl.M(68.0f) + pl.n);
        this.j1.setClipToPadding(false);
        this.j1.j(new hq2(this, (byte) 4));
        this.j1.setOnItemClickListener(new m03(this, stbVar, context));
        b61 b61Var = new b61(stbVar, context, true);
        this.V1 = b61Var;
        b61Var.f();
        b61Var.setCountFilled(true);
        b61Var.setText(qf6.M0(2131745659, null));
        b61Var.setOnClickListener(new j03(this, (byte) 0));
        t8 t8Var = new t8(this, context);
        this.W1 = t8Var;
        uub.X(t8Var, wtb.Ji, stbVar);
        t8Var.setText(qf6.M0(2131745659, null));
        t8Var.setTypeface(pl.o());
        t8Var.setTextSize(1, 14.0f);
        t8Var.setGravity(17);
        t8Var.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        t8Var.setVisibility(8);
        d5f.a(t8Var);
        this.k1.w().addView(t8Var, sye.t(-2, 48, 16, 12, 0, 12, 0));
        t8Var.setOnClickListener(new j03(this, (byte) 1));
        kt4 kt4Var = new kt4(context, stbVar);
        String M0 = qf6.M0(2131746841, null);
        l7 l7Var = kt4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new b7(this, (byte) 16));
        ot4 ot4Var = new ot4(context, this.a);
        this.Y1 = ot4Var;
        ot4Var.setDelegate(new k03(this));
        hp0 hp0Var = new hp0(this, stbVar, context);
        this.X1 = hp0Var;
        int i3 = this.s0;
        hp0Var.setPadding(i3, 0, i3, 0);
        hp0Var.addView(kt4Var, sye.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        hp0Var.addView(ot4Var, sye.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        i95 i95Var = new i95(18, stbVar, context);
        this.Z1 = i95Var;
        i95Var.setTranslationY(pl.M(48.0f));
        i95Var.b(qf6.M0(2131745523, null), qf6.M0(2131751414, null), new j03(this, (byte) 2));
        hp0Var.addView(i95Var, sye.e(-1, 32, 48));
        this.b.addView(hp0Var, sye.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(pl.M(10.0f) + this.s0, pl.M(10.0f), pl.M(10.0f) + this.s0, pl.M(10.0f) + pl.n);
        frameLayout.addView(b61Var, sye.c(48.0f, -1));
        this.b.addView(frameLayout, sye.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e2 = frameLayout2;
        frameLayout2.setTranslationY((-pl.n) - pl.M(68.0f));
        this.b.addView(frameLayout2, sye.e(-1, 150, 80));
        zd3 zd3Var = new zd3();
        zd3Var.n(350L);
        zd3Var.o(k63Var);
        zd3Var.C = false;
        zd3Var.m = false;
        this.j1.setItemAnimator(zd3Var);
        this.j1.i(new n03(this, stbVar));
        kg2 kg2Var = new kg2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ygc.t0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (qf6.D0().B != null) {
            country = qf6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new gf(kg2Var, (byte) 5));
        cy0 cy0Var = this.c;
        k03 k03Var = new k03(this);
        WeakHashMap weakHashMap = knc.a;
        cnc.i(cy0Var, k03Var);
    }

    @Override
    public final lc9 B0(mc9 mc9Var) {
        lfc lfcVar = new lfc(mc9Var, getContext(), this.a, 0, true, new ca2(this, (byte) 13), this.H0);
        this.U1 = lfcVar;
        lfcVar.r = false;
        return lfcVar;
    }

    @Override
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 3) {
            T0();
            this.Z1.setTranslationY(pl.M(48.0f) + f);
            this.X1.invalidate();
        } else if (i == 4) {
            ss4.d(this.W1, f);
        }
    }

    @Override
    public final CharSequence E0() {
        return qf6.M0(2131753273, null);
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
        mc9 mc9Var = this.j1;
        mc9Var.setClipBounds(rect);
        if (z) {
            mc9Var.invalidate();
        }
    }

    public final void U0() {
        mc9 mc9Var;
        float f = pl.q.y;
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
        float max = Math.max(a.getCurrentActionBarHeight() + pl.m, f + pl.M(8.0f));
        hp0 hp0Var = this.X1;
        if (hp0Var.getTranslationY() != max) {
            hp0Var.setTranslationY(max);
            mc9Var.invalidate();
        }
    }

    public final void V0(Pair pair) {
        HashMap hashMap = this.Q1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.R1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new l03(this, (byte) 0));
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
                    vg5 vg5Var = new vg5(getContext(), tL_help_country);
                    vg5Var.setOnClickListener(new j03(this, (byte) 3));
                    this.Y1.a(vg5Var);
                    hashMap2.put(tL_help_country.iso2, vg5Var);
                }
            }
        }
        this.U1.O(true);
        this.V1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        vg5 vg5Var = (vg5) view;
        if (vg5Var.E) {
            this.h2 = null;
            this.Y1.c(vg5Var);
            String countryIso2 = vg5Var.getCountryIso2();
            HashMap hashMap = this.a2;
            hashMap.remove(countryIso2);
            this.V1.c(hashMap.size(), true);
            this.U1.O(true);
            return;
        }
        vg5 vg5Var2 = this.h2;
        if (vg5Var2 != null) {
            vg5Var2.a();
        }
        this.h2 = vg5Var;
        vg5Var.b();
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
