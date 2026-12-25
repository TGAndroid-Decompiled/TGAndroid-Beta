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
public final class n33 extends j11 implements fg4 {
    public static final int l2 = 0;
    public final gg4 R1;
    public final ep0 S1;
    public final HashMap T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public String W1;
    public jtc X1;
    public final d81 Y1;
    public final w8 Z1;
    public final hr0 a2;
    public final qz4 b2;
    public final rh5 c2;
    public final HashMap d2;
    public ob5 e2;
    public int f2;
    public final int g2;
    public final FrameLayout h2;
    public HashSet i2;
    public final Rect j2;
    public hp5 k2;

    public n33(Context context, z6c z6cVar) {
        super(2, 0, z6cVar, context, true);
        String country;
        k93 k93Var = k93.h;
        this.R1 = new gg4(3, this, k93Var, 350L);
        this.S1 = new ep0(4, this, k93Var, 320L, false);
        this.T1 = new HashMap();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.d2 = new HashMap();
        this.j2 = new Rect();
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.u1 = false;
        this.g2 = cq7.w1(this.a).r4.Z.f();
        cn.T(getWindow());
        un9 un9Var = this.m1;
        int i = this.v0;
        un9Var.setPadding(i, 0, i, cn.M(68.0f) + cn.n);
        this.m1.setClipToPadding(false);
        this.m1.l(new zs2(this, (byte) 5));
        this.m1.setOnItemClickListener(new k33(this, z6cVar, context));
        d81 d81Var = new d81(z6cVar, context, true);
        this.Y1 = d81Var;
        d81Var.f();
        d81Var.setCountFilled(true);
        d81Var.setText(uo6.M0(2131745508, null));
        d81Var.setOnClickListener(new h33(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.Z1 = w8Var;
        f8c.X(w8Var, d7c.Bi, z6cVar);
        w8Var.setText(uo6.M0(2131745508, null));
        w8Var.setTypeface(cn.o());
        w8Var.setTextSize(1, 14.0f);
        w8Var.setGravity(17);
        w8Var.setPadding(cn.M(16.0f), 0, cn.M(16.0f), 0);
        w8Var.setVisibility(8);
        slf.a(w8Var);
        this.n1.z().addView(w8Var, eff.t(-2, 48, 16, 12, 0, 12, 0));
        w8Var.setOnClickListener(new h33(this, (byte) 1));
        mz4 mz4Var = new mz4(context, z6cVar);
        String M0 = uo6.M0(2131746691, null);
        n7 n7Var = mz4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 16));
        qz4 qz4Var = new qz4(context, this.a);
        this.b2 = qz4Var;
        qz4Var.setDelegate(new i33(this));
        hr0 hr0Var = new hr0(this, z6cVar, context);
        this.a2 = hr0Var;
        int i2 = this.v0;
        hr0Var.setPadding(i2, 0, i2, 0);
        hr0Var.addView(mz4Var, eff.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        hr0Var.addView(qz4Var, eff.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        rh5 rh5Var = new rh5(18, z6cVar, context);
        this.c2 = rh5Var;
        rh5Var.setTranslationY(cn.M(48.0f));
        rh5Var.b(uo6.M0(2131745372, null), uo6.M0(2131751380, null), new h33(this, (byte) 2));
        hr0Var.addView(rh5Var, eff.e(-1, 32, 48));
        this.b.addView(hr0Var, eff.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cn.M(10.0f) + this.v0, cn.M(10.0f), cn.M(10.0f) + this.v0, cn.M(10.0f) + cn.n);
        frameLayout.addView(d81Var, eff.c(48.0f, -1));
        this.b.addView(frameLayout, eff.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        frameLayout2.setTranslationY((-cn.n) - cn.M(68.0f));
        this.b.addView(frameLayout2, eff.e(-1, 150, 80));
        rh3 rh3Var = new rh3();
        rh3Var.n(350L);
        rh3Var.o(k93Var);
        rh3Var.C = false;
        rh3Var.m = false;
        this.m1.setItemAnimator(rh3Var);
        this.m1.i(new l33(this, z6cVar));
        fj2 fj2Var = new fj2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(yuc.w0);
        TLMethod_help_getCountriesList tLMethod_help_getCountriesList = new TLMethod_help_getCountriesList();
        if (uo6.D0().B != null) {
            country = uo6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tLMethod_help_getCountriesList, new ug(fj2Var, (byte) 5));
        yz0 yz0Var = this.c;
        i33 i33Var = new i33(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(yz0Var, i33Var);
    }

    @Override
    public final tn9 C0(un9 un9Var) {
        jtc jtcVar = new jtc(un9Var, getContext(), this.a, 0, true, new nc2(this, (byte) 13), this.K0);
        this.X1 = jtcVar;
        jtcVar.r = false;
        return jtcVar;
    }

    @Override
    public final CharSequence F0() {
        return uo6.M0(2131753243, null);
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
        un9 un9Var = this.m1;
        un9Var.setClipBounds(rect);
        if (z) {
            un9Var.invalidate();
        }
    }

    public final void V0() {
        un9 un9Var;
        float f = cn.q.y;
        int i = 0;
        while (true) {
            un9Var = this.m1;
            if (i >= un9Var.getChildCount()) {
                break;
            }
            View childAt = un9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + cn.m, f + cn.M(8.0f));
        hr0 hr0Var = this.a2;
        if (hr0Var.getTranslationY() != max) {
            hr0Var.setTranslationY(max);
            un9Var.invalidate();
        }
    }

    public final void W0(Pair pair) {
        HashMap hashMap = this.T1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.U1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new j33(this, (byte) 0));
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
                    hp5 hp5Var = new hp5(getContext(), tL_help_country);
                    hp5Var.setOnClickListener(new h33(this, (byte) 3));
                    this.b2.a(hp5Var);
                    hashMap2.put(tL_help_country.iso2, hp5Var);
                }
            }
        }
        this.X1.O(true);
        this.Y1.c(hashMap2.size(), true);
    }

    public final void X0(View view) {
        hp5 hp5Var = (hp5) view;
        if (hp5Var.H) {
            this.k2 = null;
            this.b2.c(hp5Var);
            String countryIso2 = hp5Var.getCountryIso2();
            HashMap hashMap = this.d2;
            hashMap.remove(countryIso2);
            this.Y1.c(hashMap.size(), true);
            this.X1.O(true);
            return;
        }
        hp5 hp5Var2 = this.k2;
        if (hp5Var2 != null) {
            hp5Var2.a();
        }
        this.k2 = hp5Var;
        hp5Var.b();
    }

    @Override
    public final void Y() {
        U0();
        V0();
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 3) {
            U0();
            this.c2.setTranslationY(cn.M(48.0f) + f);
            this.a2.invalidate();
        } else if (i == 4) {
            uy4.d(this.Z1, f);
        }
    }

    @Override
    public final void u0(float f, int i) {
    }
}
