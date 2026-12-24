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
public final class p33 extends k11 implements hg4 {
    public static final int l2 = 0;
    public final ig4 R1;
    public final fp0 S1;
    public final HashMap T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public String W1;
    public suc X1;
    public final f81 Y1;
    public final w8 Z1;
    public final ir0 a2;
    public final sz4 b2;
    public final vh5 c2;
    public final HashMap d2;
    public qb5 e2;
    public int f2;
    public final int g2;
    public final FrameLayout h2;
    public HashSet i2;
    public final Rect j2;
    public lp5 k2;

    public p33(Context context, h8c h8cVar) {
        super(2, 0, h8cVar, context, true);
        String country;
        m93 m93Var = m93.h;
        this.R1 = new ig4(3, this, m93Var, 350L);
        this.S1 = new fp0(4, this, m93Var, 320L, false);
        this.T1 = new HashMap();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.d2 = new HashMap();
        this.j2 = new Rect();
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.u1 = false;
        this.g2 = pq7.v1(this.a).r4.Z.f();
        cn.T(getWindow());
        uo9 uo9Var = this.m1;
        int i = this.v0;
        uo9Var.setPadding(i, 0, i, cn.M(68.0f) + cn.n);
        this.m1.setClipToPadding(false);
        this.m1.l(new bt2(this, (byte) 5));
        this.m1.setOnItemClickListener(new m33(this, h8cVar, context));
        f81 f81Var = new f81(h8cVar, context, true);
        this.Y1 = f81Var;
        f81Var.f();
        f81Var.setCountFilled(true);
        f81Var.setText(xo6.M0(2131745505, null));
        f81Var.setOnClickListener(new j33(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.Z1 = w8Var;
        n9c.X(w8Var, l8c.Bi, h8cVar);
        w8Var.setText(xo6.M0(2131745505, null));
        w8Var.setTypeface(cn.o());
        w8Var.setTextSize(1, 14.0f);
        w8Var.setGravity(17);
        w8Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        w8Var.setVisibility(8);
        anf.a(w8Var);
        this.n1.y().addView(w8Var, mgf.t(-2, 48, 16, 12, 0, 12, 0));
        w8Var.setOnClickListener(new j33(this, (byte) 1));
        oz4 oz4Var = new oz4(context, h8cVar);
        String M0 = xo6.M0(2131746688, null);
        n7 n7Var = oz4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 16));
        sz4 sz4Var = new sz4(context, this.a);
        this.b2 = sz4Var;
        sz4Var.setDelegate(new k33(this));
        ir0 ir0Var = new ir0(this, h8cVar, context);
        this.a2 = ir0Var;
        int i2 = this.v0;
        ir0Var.setPadding(i2, 0, i2, 0);
        ir0Var.addView(oz4Var, mgf.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        ir0Var.addView(sz4Var, mgf.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        vh5 vh5Var = new vh5(18, h8cVar, context);
        this.c2 = vh5Var;
        vh5Var.setTranslationY(cn.M(48.0f));
        vh5Var.b(xo6.M0(2131745369, null), xo6.M0(2131751380, null), new j33(this, (byte) 2));
        ir0Var.addView(vh5Var, mgf.e(-1, 32, 48));
        this.b.addView(ir0Var, mgf.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cn.M(10.0f) + this.v0, cn.M(10.0f), cn.M(10.0f) + this.v0, cn.M(10.0f) + cn.n);
        frameLayout.addView(f81Var, mgf.c(48.0f, -1));
        this.b.addView(frameLayout, mgf.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        frameLayout2.setTranslationY((-cn.n) - cn.M(68.0f));
        this.b.addView(frameLayout2, mgf.e(-1, 150, 80));
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93Var);
        th3Var.C = false;
        th3Var.m = false;
        this.m1.setItemAnimator(th3Var);
        this.m1.i(new n33(this, h8cVar));
        hj2 hj2Var = new hj2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(hwc.w0);
        TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
        if (xo6.D0().B != null) {
            country = xo6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tLMethod_help_getCountriesList, new ug(hj2Var, (byte) 5));
        zz0 zz0Var = this.c;
        k33 k33Var = new k33(this);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(zz0Var, k33Var);
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        suc sucVar = new suc(uo9Var, getContext(), this.a, 0, true, new pc2(this, (byte) 13), this.K0);
        this.X1 = sucVar;
        sucVar.r = false;
        return sucVar;
    }

    @Override
    public final CharSequence F0() {
        return xo6.M0(2131753243, null);
    }

    public final void U0() {
        boolean z;
        int M = cn.M(56.0f) + a.getCurrentActionBarHeight() + cn.m + ((int) this.R1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - cn.n) - cn.M(34.0f);
        Rect rect = this.j2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        uo9 uo9Var = this.m1;
        uo9Var.setClipBounds(rect);
        if (z) {
            uo9Var.invalidate();
        }
    }

    public final void V0() {
        uo9 uo9Var;
        float f = cn.q.y;
        int i = 0;
        while (true) {
            uo9Var = this.m1;
            if (i >= uo9Var.getChildCount()) {
                break;
            }
            View childAt = uo9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + cn.m, f + cn.M(8.0f));
        ir0 ir0Var = this.a2;
        if (ir0Var.getTranslationY() != max) {
            ir0Var.setTranslationY(max);
            uo9Var.invalidate();
        }
    }

    public final void W0(Pair pair) {
        HashMap hashMap = this.T1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.U1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new l33(this, (byte) 0));
        HashSet hashSet = this.i2;
        HashMap hashMap2 = this.d2;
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
                    lp5 lp5Var = new lp5(getContext(), tL_help_country);
                    lp5Var.setOnClickListener(new j33(this, (byte) 3));
                    this.b2.a(lp5Var);
                    hashMap2.put(tL_help_country.iso2, lp5Var);
                }
            }
        }
        this.X1.O(true);
        this.Y1.c(hashMap2.size(), true);
    }

    public final void X0(View view) {
        lp5 lp5Var = (lp5) view;
        if (lp5Var.H) {
            this.k2 = null;
            this.b2.c(lp5Var);
            String countryIso2 = lp5Var.getCountryIso2();
            HashMap hashMap = this.d2;
            hashMap.remove(countryIso2);
            this.Y1.c(hashMap.size(), true);
            this.X1.O(true);
            return;
        }
        lp5 lp5Var2 = this.k2;
        if (lp5Var2 != null) {
            lp5Var2.a();
        }
        this.k2 = lp5Var;
        lp5Var.b();
    }

    @Override
    public final void Y() {
        U0();
        V0();
    }

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 3) {
            U0();
            this.c2.setTranslationY(cn.M(48.0f) + f);
            this.a2.invalidate();
        } else if (i == 4) {
            wy4.d(this.Z1, f);
        }
    }

    @Override
    public final void v0(float f, int i) {
    }
}
