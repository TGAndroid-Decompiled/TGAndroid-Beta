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
public final class o03 extends d01 implements lc4 {
    public static final int l2 = 0;
    public final mc4 R1;
    public final fo0 S1;
    public final HashMap T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public String W1;
    public f8f X1;
    public final w61 Y1;
    public final u8 Z1;
    public final fq0 a2;
    public final nv4 b2;
    public final kd5 c2;
    public final HashMap d2;
    public j75 e2;
    public int f2;
    public final int g2;
    public final FrameLayout h2;
    public HashSet i2;
    public final Rect j2;
    public rj5 k2;

    public o03(Context context, ule uleVar) {
        super(2, 0, uleVar, context, true);
        String country;
        i63 i63Var = i63.h;
        this.R1 = new mc4(3, this, i63Var, 350L);
        this.S1 = new fo0(4, this, i63Var, 320L, false);
        this.T1 = new HashMap();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.d2 = new HashMap();
        this.j2 = new Rect();
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.u1 = false;
        this.g2 = mk7.w1(this.a).r4.Z.f();
        nm.T(getWindow());
        ch9 ch9Var = this.m1;
        int i = this.v0;
        ch9Var.setPadding(i, 0, i, nm.M(68.0f) + nm.n);
        this.m1.setClipToPadding(false);
        this.m1.l(new fq2(this, (byte) 5));
        this.m1.setOnItemClickListener(new l03(this, uleVar, context));
        w61 w61Var = new w61(uleVar, context, true);
        this.Y1 = w61Var;
        w61Var.f();
        w61Var.setCountFilled(true);
        w61Var.setText(fj6.M0(2131745475, null));
        w61Var.setOnClickListener(new i03(this, (byte) 0));
        u8 u8Var = new u8(this, context);
        this.Z1 = u8Var;
        ane.X(u8Var, yle.Bi, uleVar);
        u8Var.setText(fj6.M0(2131745475, null));
        u8Var.setTypeface(nm.o());
        u8Var.setTextSize(1, 14.0f);
        u8Var.setGravity(17);
        u8Var.setPadding(nm.M(16.0f), 0, nm.M(16.0f), 0);
        u8Var.setVisibility(8);
        u0i.a(u8Var);
        this.n1.y().addView(u8Var, euh.t(-2, 48, 16, 12, 0, 12, 0));
        u8Var.setOnClickListener(new i03(this, (byte) 1));
        jv4 jv4Var = new jv4(context, uleVar);
        String M0 = fj6.M0(2131746658, null);
        l7 l7Var = jv4Var.r;
        l7Var.setHint(M0);
        l7Var.addTextChangedListener(new u(this, (byte) 20));
        nv4 nv4Var = new nv4(context, this.a);
        this.b2 = nv4Var;
        nv4Var.setDelegate(new j03(this));
        fq0 fq0Var = new fq0(this, uleVar, context);
        this.a2 = fq0Var;
        int i2 = this.v0;
        fq0Var.setPadding(i2, 0, i2, 0);
        fq0Var.addView(jv4Var, euh.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        fq0Var.addView(nv4Var, euh.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        kd5 kd5Var = new kd5(18, uleVar, context);
        this.c2 = kd5Var;
        kd5Var.setTranslationY(nm.M(48.0f));
        kd5Var.b(fj6.M0(2131745339, null), fj6.M0(2131751380, null), new i03(this, (byte) 2));
        fq0Var.addView(kd5Var, euh.e(-1, 32, 48));
        this.b.addView(fq0Var, euh.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(nm.M(10.0f) + this.v0, nm.M(10.0f), nm.M(10.0f) + this.v0, nm.M(10.0f) + nm.n);
        frameLayout.addView(w61Var, euh.c(48.0f, -1));
        this.b.addView(frameLayout, euh.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        frameLayout2.setTranslationY((-nm.n) - nm.M(68.0f));
        this.b.addView(frameLayout2, euh.e(-1, 150, 80));
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63Var);
        re3Var.C = false;
        re3Var.m = false;
        this.m1.setItemAnimator(re3Var);
        this.m1.i(new m03(this, uleVar));
        ng2 ng2Var = new ng2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(t9f.w0);
        ?? tLMethod = new TLMethod();
        if (fj6.D0().B != null) {
            country = fj6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod.lang_code = country;
        connectionsManager.sendRequest(tLMethod, new fg(ng2Var, (byte) 5));
        uy0 uy0Var = this.c;
        j03 j03Var = new j03(this);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(uy0Var, j03Var);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new ga2(this, (byte) 13), this.K0);
        this.X1 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override
    public final CharSequence F0() {
        return fj6.M0(2131753243, null);
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 3) {
            U0();
            this.c2.setTranslationY(nm.M(48.0f) + f);
            this.a2.invalidate();
        } else if (i == 4) {
            ru4.d(this.Z1, f);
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
        ch9 ch9Var = this.m1;
        ch9Var.setClipBounds(rect);
        if (z) {
            ch9Var.invalidate();
        }
    }

    public final void V0() {
        ch9 ch9Var;
        float f = nm.q.y;
        int i = 0;
        while (true) {
            ch9Var = this.m1;
            if (i >= ch9Var.getChildCount()) {
                break;
            }
            View childAt = ch9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + nm.m, f + nm.M(8.0f));
        fq0 fq0Var = this.a2;
        if (fq0Var.getTranslationY() != max) {
            fq0Var.setTranslationY(max);
            ch9Var.invalidate();
        }
    }

    public final void W0(Pair pair) {
        HashMap hashMap = this.T1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.U1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new k03(this, (byte) 0));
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
                        for (nbd nbdVar : (List) hashMap.get((String) obj)) {
                            if (TextUtils.equals(str, nbdVar.iso2)) {
                                break;
                            }
                        }
                    } else {
                        nbdVar = null;
                        break;
                    }
                }
                if (nbdVar != null) {
                    rj5 rj5Var = new rj5(getContext(), nbdVar);
                    rj5Var.setOnClickListener(new i03(this, (byte) 3));
                    this.b2.a(rj5Var);
                    hashMap2.put(nbdVar.iso2, rj5Var);
                }
            }
        }
        this.X1.O(true);
        this.Y1.c(hashMap2.size(), true);
    }

    public final void X0(View view) {
        rj5 rj5Var = (rj5) view;
        if (rj5Var.H) {
            this.k2 = null;
            this.b2.c(rj5Var);
            String countryIso2 = rj5Var.getCountryIso2();
            HashMap hashMap = this.d2;
            hashMap.remove(countryIso2);
            this.Y1.c(hashMap.size(), true);
            this.X1.O(true);
            return;
        }
        rj5 rj5Var2 = this.k2;
        if (rj5Var2 != null) {
            rj5Var2.a();
        }
        this.k2 = rj5Var;
        rj5Var.b();
    }

    @Override
    public final void Z() {
        U0();
        V0();
    }

    @Override
    public final void V(float f, int i) {
    }
}
