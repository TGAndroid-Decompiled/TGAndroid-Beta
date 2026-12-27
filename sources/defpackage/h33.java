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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.a;
public final class h33 extends e11 implements ag4 {
    public static final int l2 = 0;
    public final bg4 R1;
    public final bp0 S1;
    public final HashMap T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public String W1;
    public wde X1;
    public final z71 Y1;
    public final w8 Z1;
    public final dr0 a2;
    public final mz4 b2;
    public final mh5 c2;
    public final HashMap d2;
    public kb5 e2;
    public int f2;
    public final int g2;
    public final FrameLayout h2;
    public HashSet i2;
    public final Rect j2;
    public cp5 k2;

    public h33(Context context, krd krdVar) {
        super(2, 0, krdVar, context, true);
        String country;
        d93 d93Var = d93.h;
        this.R1 = new bg4(3, this, d93Var, 350L);
        this.S1 = new bp0(4, this, d93Var, 320L, false);
        this.T1 = new HashMap();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.d2 = new HashMap();
        this.j2 = new Rect();
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.u1 = false;
        this.g2 = kq7.w1(this.a).r4.Z.f();
        an.T(getWindow());
        oo9 oo9Var = this.m1;
        int i = this.v0;
        oo9Var.setPadding(i, 0, i, an.M(68.0f) + an.n);
        this.m1.setClipToPadding(false);
        this.m1.l(new ts2(this, (byte) 5));
        this.m1.setOnItemClickListener(new e33(this, krdVar, context));
        z71 z71Var = new z71(krdVar, context, true);
        this.Y1 = z71Var;
        z71Var.f();
        z71Var.setCountFilled(true);
        z71Var.setText(qo6.M0(2131745508, null));
        z71Var.setOnClickListener(new b33(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.Z1 = w8Var;
        qsd.X(w8Var, ord.Bi, krdVar);
        w8Var.setText(qo6.M0(2131745508, null));
        w8Var.setTypeface(an.o());
        w8Var.setTextSize(1, 14.0f);
        w8Var.setGravity(17);
        w8Var.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
        w8Var.setVisibility(8);
        m6h.a(w8Var);
        this.n1.y().addView(w8Var, tzg.t(-2, 48, 16, 12, 0, 12, 0));
        w8Var.setOnClickListener(new b33(this, (byte) 1));
        iz4 iz4Var = new iz4(context, krdVar);
        String M0 = qo6.M0(2131746691, null);
        n7 n7Var = iz4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 16));
        mz4 mz4Var = new mz4(context, this.a);
        this.b2 = mz4Var;
        mz4Var.setDelegate(new c33(this));
        dr0 dr0Var = new dr0(this, krdVar, context);
        this.a2 = dr0Var;
        int i2 = this.v0;
        dr0Var.setPadding(i2, 0, i2, 0);
        dr0Var.addView(iz4Var, tzg.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        dr0Var.addView(mz4Var, tzg.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        mh5 mh5Var = new mh5(18, krdVar, context);
        this.c2 = mh5Var;
        mh5Var.setTranslationY(an.M(48.0f));
        mh5Var.b(qo6.M0(2131745372, null), qo6.M0(2131751380, null), new b33(this, (byte) 2));
        dr0Var.addView(mh5Var, tzg.e(-1, 32, 48));
        this.b.addView(dr0Var, tzg.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(an.M(10.0f) + this.v0, an.M(10.0f), an.M(10.0f) + this.v0, an.M(10.0f) + an.n);
        frameLayout.addView(z71Var, tzg.c(48.0f, -1));
        this.b.addView(frameLayout, tzg.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        frameLayout2.setTranslationY((-an.n) - an.M(68.0f));
        this.b.addView(frameLayout2, tzg.e(-1, 150, 80));
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93Var);
        lh3Var.C = false;
        lh3Var.m = false;
        this.m1.setItemAnimator(lh3Var);
        this.m1.i(new f33(this, krdVar));
        yi2 yi2Var = new yi2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(mfe.w0);
        ?? tLMethod = new TLMethod();
        if (qo6.D0().B != null) {
            country = qo6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tLMethod.lang_code = country;
        connectionsManager.sendRequest(tLMethod, new sg(yi2Var, (byte) 5));
        uz0 uz0Var = this.c;
        c33 c33Var = new c33(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(uz0Var, c33Var);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        wde wdeVar = new wde(oo9Var, getContext(), this.a, 0, true, new hc2(this, (byte) 13), this.K0);
        this.X1 = wdeVar;
        wdeVar.r = false;
        return wdeVar;
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 3) {
            U0();
            this.c2.setTranslationY(an.M(48.0f) + f);
            this.a2.invalidate();
        } else if (i == 4) {
            qy4.d(this.Z1, f);
        }
    }

    public final void U0() {
        boolean z;
        int M = an.M(56.0f) + a.getCurrentActionBarHeight() + an.m + ((int) this.R1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - an.n) - an.M(34.0f);
        Rect rect = this.j2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        oo9 oo9Var = this.m1;
        oo9Var.setClipBounds(rect);
        if (z) {
            oo9Var.invalidate();
        }
    }

    public final void V0() {
        oo9 oo9Var;
        float f = an.q.y;
        int i = 0;
        while (true) {
            oo9Var = this.m1;
            if (i >= oo9Var.getChildCount()) {
                break;
            }
            View childAt = oo9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + an.m, f + an.M(8.0f));
        dr0 dr0Var = this.a2;
        if (dr0Var.getTranslationY() != max) {
            dr0Var.setTranslationY(max);
            oo9Var.invalidate();
        }
    }

    public final void W0(Pair pair) {
        HashMap hashMap = this.T1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.U1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new d33(this, (byte) 0));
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
                    cp5 cp5Var = new cp5(getContext(), tL_help_country);
                    cp5Var.setOnClickListener(new b33(this, (byte) 3));
                    this.b2.a(cp5Var);
                    hashMap2.put(tL_help_country.iso2, cp5Var);
                }
            }
        }
        this.X1.O(true);
        this.Y1.c(hashMap2.size(), true);
    }

    public final void X0(View view) {
        cp5 cp5Var = (cp5) view;
        if (cp5Var.H) {
            this.k2 = null;
            this.b2.c(cp5Var);
            String countryIso2 = cp5Var.getCountryIso2();
            HashMap hashMap = this.d2;
            hashMap.remove(countryIso2);
            this.Y1.c(hashMap.size(), true);
            this.X1.O(true);
            return;
        }
        cp5 cp5Var2 = this.k2;
        if (cp5Var2 != null) {
            cp5Var2.a();
        }
        this.k2 = cp5Var;
        cp5Var.b();
    }

    @Override
    public final void Y() {
        U0();
        V0();
    }

    @Override
    public final void e0(float f, int i) {
    }
}
