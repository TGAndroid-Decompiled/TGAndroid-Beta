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
public final class n23 extends k01 implements df4 {
    public static final int l2 = 0;
    public final ef4 R1;
    public final fo0 S1;
    public final HashMap T1;
    public final ArrayList U1;
    public final ArrayList V1;
    public String W1;
    public ksc X1;
    public final f71 Y1;
    public final w8 Z1;
    public final iq0 a2;
    public final oy4 b2;
    public final og5 c2;
    public final HashMap d2;
    public ha5 e2;
    public int f2;
    public final int g2;
    public final FrameLayout h2;
    public HashSet i2;
    public final Rect j2;
    public eo5 k2;

    public n23(Context context, f6c f6cVar) {
        super(f6cVar, context, true);
        String country;
        i83 i83Var = i83.h;
        this.R1 = new ef4(3, this, i83Var, 350L);
        this.S1 = new fo0(4, this, i83Var, 320L, false);
        this.T1 = new HashMap();
        this.U1 = new ArrayList();
        this.V1 = new ArrayList();
        this.d2 = new HashMap();
        this.j2 = new Rect();
        this.w = true;
        this.h = false;
        this.E1 = false;
        this.u1 = false;
        this.g2 = ep7.s1(this.a).q4.V.f();
        cm.T(getWindow());
        bn9 bn9Var = this.m1;
        int i = this.v0;
        bn9Var.setPadding(i, 0, i, cm.M(68.0f) + cm.n);
        this.m1.setClipToPadding(false);
        this.m1.l(new gs2(this, (byte) 4));
        this.m1.setOnItemClickListener(new k23(this, f6cVar, context));
        f71 f71Var = new f71(f6cVar, context, true);
        this.Y1 = f71Var;
        f71Var.f();
        f71Var.setCountFilled(true);
        f71Var.setText(on6.M0(2131745550, null));
        f71Var.setOnClickListener(new h23(this, (byte) 0));
        w8 w8Var = new w8(this, context);
        this.Z1 = w8Var;
        m7c.X(w8Var, j6c.Bi, f6cVar);
        w8Var.setText(on6.M0(2131745550, null));
        w8Var.setTypeface(cm.o());
        w8Var.setTextSize(1, 14.0f);
        w8Var.setGravity(17);
        w8Var.setPadding(cm.M(16.0f), 0, cm.M(16.0f), 0);
        w8Var.setVisibility(8);
        nkf.a(w8Var);
        this.n1.w().addView(w8Var, zdf.t(-2, 48, 16, 12, 0, 12, 0));
        w8Var.setOnClickListener(new h23(this, (byte) 1));
        ky4 ky4Var = new ky4(context, f6cVar);
        String M0 = on6.M0(2131746733, null);
        n7 n7Var = ky4Var.r;
        n7Var.setHint(M0);
        n7Var.addTextChangedListener(new d7(this, (byte) 15));
        oy4 oy4Var = new oy4(context, this.a);
        this.b2 = oy4Var;
        oy4Var.setDelegate(new i23(this));
        iq0 iq0Var = new iq0(this, f6cVar, context);
        this.a2 = iq0Var;
        int i2 = this.v0;
        iq0Var.setPadding(i2, 0, i2, 0);
        iq0Var.addView(ky4Var, zdf.d(-1, 40.0f, 48, 10.0f, 0.0f, 10.0f, 0.0f));
        iq0Var.addView(oy4Var, zdf.d(-1, 144.0f, 48, -3.0f, 40.0f, -3.0f, 0.0f));
        og5 og5Var = new og5(18, f6cVar, context);
        this.c2 = og5Var;
        og5Var.setTranslationY(cm.M(48.0f));
        og5Var.b(on6.M0(2131745414, null), on6.M0(2131751416, null), new h23(this, (byte) 2));
        iq0Var.addView(og5Var, zdf.e(-1, 32, 48));
        this.b.addView(iq0Var, zdf.e(-1, 216, 48));
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setPadding(cm.M(10.0f) + this.v0, cm.M(10.0f), cm.M(10.0f) + this.v0, cm.M(10.0f) + cm.n);
        frameLayout.addView(f71Var, zdf.c(48.0f, -1));
        this.b.addView(frameLayout, zdf.e(-1, -2, 80));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.h2 = frameLayout2;
        frameLayout2.setTranslationY((-cm.n) - cm.M(68.0f));
        this.b.addView(frameLayout2, zdf.e(-1, 150, 80));
        pg3 pg3Var = new pg3();
        pg3Var.n(350L);
        pg3Var.o(i83Var);
        pg3Var.C = false;
        pg3Var.m = false;
        this.m1.setItemAnimator(pg3Var);
        this.m1.i(new l23(this, f6cVar));
        di2 di2Var = new di2(this, (byte) 28);
        ConnectionsManager connectionsManager = ConnectionsManager.getInstance(ztc.w0);
        TLRPC.TL_help_getCountriesList tL_help_getCountriesList = new TLRPC.TL_help_getCountriesList();
        if (on6.D0().B != null) {
            country = on6.D0().B.c();
        } else {
            country = Locale.getDefault().getCountry();
        }
        tL_help_getCountriesList.lang_code = country;
        connectionsManager.sendRequest(tL_help_getCountriesList, new uf(di2Var, (byte) 5));
        az0 az0Var = this.c;
        i23 i23Var = new i23(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(az0Var, i23Var);
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        ksc kscVar = new ksc(bn9Var, getContext(), this.a, 0, true, new ob2(this, (byte) 13), this.K0);
        this.X1 = kscVar;
        kscVar.r = false;
        return kscVar;
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 3) {
            T0();
            this.c2.setTranslationY(cm.M(48.0f) + f);
            this.a2.invalidate();
        } else if (i == 4) {
            sx4.d(this.Z1, f);
        }
    }

    public final void T0() {
        boolean z;
        int M = cm.M(56.0f) + a.getCurrentActionBarHeight() + cm.m + ((int) this.R1.f);
        int measuredHeight = (this.b.getMeasuredHeight() - cm.n) - cm.M(34.0f);
        Rect rect = this.j2;
        if (rect.top == M && rect.bottom == measuredHeight) {
            z = false;
        } else {
            z = true;
        }
        rect.set(0, M, this.b.getMeasuredWidth(), measuredHeight);
        bn9 bn9Var = this.m1;
        bn9Var.setClipBounds(rect);
        if (z) {
            bn9Var.invalidate();
        }
    }

    public final void U0() {
        bn9 bn9Var;
        float f = cm.q.y;
        int i = 0;
        while (true) {
            bn9Var = this.m1;
            if (i >= bn9Var.getChildCount()) {
                break;
            }
            View childAt = bn9Var.getChildAt(i);
            if (RecyclerView.U(childAt) >= 1 && childAt.getY() < f) {
                f = childAt.getY();
            }
            i++;
        }
        float max = Math.max(a.getCurrentActionBarHeight() + cm.m, f + cm.M(8.0f));
        iq0 iq0Var = this.a2;
        if (iq0Var.getTranslationY() != max) {
            iq0Var.setTranslationY(max);
            bn9Var.invalidate();
        }
    }

    public final void V0(Pair pair) {
        HashMap hashMap = this.T1;
        hashMap.putAll((Map) pair.first);
        ArrayList arrayList = this.U1;
        arrayList.addAll((Collection) pair.second);
        Map.EL.forEach(hashMap, new j23(this, (byte) 0));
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
                    eo5 eo5Var = new eo5(getContext(), tL_help_country);
                    eo5Var.setOnClickListener(new h23(this, (byte) 3));
                    this.b2.a(eo5Var);
                    hashMap2.put(tL_help_country.iso2, eo5Var);
                }
            }
        }
        this.X1.O(true);
        this.Y1.c(hashMap2.size(), true);
    }

    public final void W0(View view) {
        eo5 eo5Var = (eo5) view;
        if (eo5Var.H) {
            this.k2 = null;
            this.b2.c(eo5Var);
            String countryIso2 = eo5Var.getCountryIso2();
            HashMap hashMap = this.d2;
            hashMap.remove(countryIso2);
            this.Y1.c(hashMap.size(), true);
            this.X1.O(true);
            return;
        }
        eo5 eo5Var2 = this.k2;
        if (eo5Var2 != null) {
            eo5Var2.a();
        }
        this.k2 = eo5Var;
        eo5Var.b();
    }

    @Override
    public final void X() {
        T0();
        U0();
    }

    @Override
    public final void z0(float f, int i) {
    }
}
