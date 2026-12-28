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
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.a;
public final class m03 extends d01 implements kc4 {
    public static final int l2 = 0;
    public final lc4 R1;
    public final fo0 S1;
    public final HashMap T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public String W1;
    public o4f X1;
    public final v61 Y1;
    public final u8 Z1;
    public final fq0 a2;
    public final mv4 b2;
    public final id5 c2;
    public final HashMap d2;
    public i75 e2;
    public int f2;
    public final int g2;
    public final FrameLayout h2;
    public HashSet i2;
    public final Rect j2;
    public pj5 k2;

    public m03(Context context, wie wieVar) {
        super(2, 0, wieVar, context, true);
        String country;
        h63 h63Var = h63.h;
        this.R1 = new lc4(3, this, h63Var, 350L);
        this.S1 = new fo0(4, this, h63Var, 320L, false);
        this.T1 = new HashMap();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.d2 = new HashMap();
        this.j2 = new Rect();
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.u1 = false;
        this.g2 = gj7.w1(this.a).r4.Y.f();
        nm.T(getWindow());
        kf9 kf9Var = this.m1;
        int i = this.v0;
        kf9Var.setPadding(i, 0, i, nm.M(68.0f) + nm.n);
        this.m1.setClipToPadding(false);
        this.m1.l(new eq2(this, (byte) 5));
        this.m1.setOnItemClickListener(new j03(this, wieVar, context));
        v61 v61Var = new v61(wieVar, context, true);
        this.Y1 = v61Var;
        v61Var.f();
        v61Var.setCountFilled(true);
        v61Var.setText(ki6.M0(2131745508, null));
        v61Var.setOnClickListener(new g03(this, (byte) 0));
        u8 u8Var = new u8(this, context);
        this.Z1 = u8Var;
        cke.X(u8Var, aje.Bi, wieVar);
        u8Var.setText(ki6.M0(2131745508, null));
        u8Var.setTypeface(nm.o());
        u8Var.setTextSize(1, 14.0f);
        u8Var.setGravity(17);
        u8Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        u8Var.setVisibility(8);
        cxh.a(u8Var);
        this.n1.y().addView(u8Var, nqh.t(-2, 48, 16, 12, 0, 12, 0));
        u8Var.setOnClickListener(new g03(this, (byte) 1));
        iv4 iv4Var = new iv4(context, wieVar);
        String M0 = ki6.M0(2131746691, null);
        l7 l7Var = iv4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new u(this, (byte) 20));
        mv4 mv4Var = new mv4(context, this.a);
        this.b2 = mv4Var;
        mv4Var.setDelegate(new h03(this));
        fq0 fq0Var = new fq0(this, wieVar, context);
        this.a2 = fq0Var;
        int i2 = this.v0;
        fq0Var.setPadding(i2, 0, i2, 0);
        fq0Var.addView(iv4Var, nqh.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        fq0Var.addView(mv4Var, nqh.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        id5 id5Var = new id5(18, wieVar, context);
        this.c2 = id5Var;
        id5Var.setTranslationY(nm.M(48.0f));
        id5Var.b(ki6.M0(2131745372, null), ki6.M0(2131751380, null), new g03(this, (byte) 2));
        fq0Var.addView(id5Var, nqh.e(-1, 32, 48));
        this.b.addView(fq0Var, nqh.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(nm.M(10.0f) + this.v0, nm.M(10.0f), nm.M(10.0f) + this.v0, nm.M(10.0f) + nm.n);
        frameLayout.addView(v61Var, nqh.c(48.0f, -1));
        this.b.addView(frameLayout, nqh.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        frameLayout2.setTranslationY((-nm.n) - nm.M(68.0f));
        this.b.addView(frameLayout2, nqh.e(-1, 150, 80));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63Var);
        qe3Var.C = false;
        qe3Var.m = false;
        this.m1.setItemAnimator(qe3Var);
        this.m1.i(new k03(this, wieVar));
        mg2 mg2Var = new mg2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(b6f.w0);
        ?? tLMethod = new TLMethod();
        if (ki6.D0().B != null) {
            country = ki6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod.lang_code = country;
        connectionsManager.sendRequest(tLMethod, new fg(mg2Var, (byte) 5));
        uy0 uy0Var = this.c;
        h03 h03Var = new h03(this);
        WeakHashMap weakHashMap = fef.a;
        xdf.i(uy0Var, h03Var);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, true, new fa2(this, (byte) 13), this.K0);
        this.X1 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override
    public final CharSequence F0() {
        return ki6.M0(2131753243, null);
    }

    @Override
    public final void G(int i, float f, float f2, lc4 lc4Var) {
        if (i == 3) {
            U0();
            this.c2.setTranslationY(nm.M(48.0f) + f);
            this.a2.invalidate();
        } else if (i == 4) {
            qu4.d(this.Z1, f);
        }
    }

    public final void U0() {
        boolean z;
        int M = nm.M(56.0f) + a.getCurrentActionBarHeight() + nm.m + ((int) this.R1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - nm.n) - nm.M(34.0f);
        Rect rect = this.j2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        kf9 kf9Var = this.m1;
        kf9Var.setClipBounds(rect);
        if (z) {
            kf9Var.invalidate();
        }
    }

    public final void V0() {
        kf9 kf9Var;
        float f = nm.q.y;
        int i = 0;
        while (true) {
            kf9Var = this.m1;
            if (i >= kf9Var.getChildCount()) {
                break;
            }
            View childAt = kf9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + nm.m, f + nm.M(8.0f));
        fq0 fq0Var = this.a2;
        if (fq0Var.getTranslationY() != max) {
            fq0Var.setTranslationY(max);
            kf9Var.invalidate();
        }
    }

    public final void W0(Pair pair) {
        HashMap hashMap = this.T1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.U1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new i03(this, (byte) 0));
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
                        for (t8d t8dVar : (List) hashMap.get((String) obj)) {
                            if (TextUtils.equals(str, t8dVar.iso2)) {
                                break;
                            }
                        }
                    } else {
                        t8dVar = null;
                        break;
                    }
                }
                if (t8dVar != null) {
                    pj5 pj5Var = new pj5(getContext(), t8dVar);
                    pj5Var.setOnClickListener(new g03(this, (byte) 3));
                    this.b2.a(pj5Var);
                    hashMap2.put(t8dVar.iso2, pj5Var);
                }
            }
        }
        this.X1.O(true);
        this.Y1.c(hashMap2.size(), true);
    }

    public final void X0(View view) {
        pj5 pj5Var = (pj5) view;
        if (pj5Var.H) {
            this.k2 = null;
            this.b2.c(pj5Var);
            String countryIso2 = pj5Var.getCountryIso2();
            HashMap hashMap = this.d2;
            hashMap.remove(countryIso2);
            this.Y1.c(hashMap.size(), true);
            this.X1.O(true);
            return;
        }
        pj5 pj5Var2 = this.k2;
        if (pj5Var2 != null) {
            pj5Var2.a();
        }
        this.k2 = pj5Var;
        pj5Var.b();
    }

    @Override
    public final void Y() {
        U0();
        V0();
    }

    @Override
    public final void a0(float f, int i) {
    }
}
