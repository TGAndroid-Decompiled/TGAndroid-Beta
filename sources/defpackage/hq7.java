package defpackage;

import android.content.res.Configuration;
import android.graphics.Canvas;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import org.telegram.ui.ActionBar.e;
public final class hq7 extends d01 {
    public static hq7 o2;
    public final fq7 R1;
    public final eq7 S1;
    public final ub T1;
    public final dq7 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashMap a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public String d2;
    public jca e2;
    public int f2;
    public int g2;
    public float h2;
    public pi2 i2;
    public final int j2;
    public final gq7 k2;
    public final Boolean l2;
    public final Boolean m2;
    public final hw6 n2;

    public hq7(e eVar, int i, Boolean bool, Boolean bool2, gq7 gq7Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        this.V1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.W1 = arrayList;
        HashSet hashSet = new HashSet();
        this.X1 = hashSet;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.Y1 = arrayList3;
        this.Z1 = new ArrayList();
        HashMap hashMap = new HashMap();
        this.a2 = hashMap;
        ArrayList arrayList4 = new ArrayList();
        this.b2 = arrayList4;
        this.c2 = new LinkedHashMap();
        this.f2 = nm.M(120.0f);
        this.g2 = -1;
        this.n2 = new hw6(this, (byte) 5);
        this.j2 = i;
        this.l2 = bool;
        this.m2 = bool2;
        this.k2 = gq7Var;
        this.n1.setTitle(F0());
        dq7 dq7Var = new dq7(getContext(), this.K0, (byte) 0);
        this.U1 = dq7Var;
        dq7Var.setOnCloseClickListener(new bq7(this, (byte) 0));
        dq7Var.setText(F0());
        dq7Var.setCloseImageVisible(false);
        dq7Var.f.c(false, 0.0f);
        this.i2 = new pi2(this, (byte) 2);
        eq7 eq7Var = new eq7(this, getContext(), this.K0, (byte) 0);
        this.S1 = eq7Var;
        int i2 = yle.b5;
        ane.h(i2, this.K0, eq7Var);
        eq7Var.setOnSearchTextChange(new mc7(this, (byte) 2));
        eq7Var.b.s(fj6.M0(2131745365, null), false);
        ub ubVar = new ub((byte) 22, getContext(), this);
        this.T1 = ubVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(dq7Var, 0, euh.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(eq7Var, euh.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(ubVar, euh.f(1.0f, -1, 55, i5, 0, i5, 0));
        ys0 ys0Var = new ys0(getContext(), this.K0, (ch9) null);
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(10.0f));
        ane.h(i2, this.K0, ys0Var);
        fq7 fq7Var = new fq7(this, getContext(), this.K0, (byte) 0);
        this.R1 = fq7Var;
        fq7Var.setOnClickListener(new cq7(this, (byte) 0));
        ys0Var.addView(fq7Var, euh.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.v0;
        viewGroup4.addView(ys0Var, euh.f(-2.0f, -1, 87, i6, 0, i6, 0));
        jca jcaVar = this.e2;
        ch9 ch9Var = this.m1;
        jcaVar.n = arrayList;
        jcaVar.f = ch9Var;
        int i7 = this.v0;
        ch9Var.setPadding(i7, 0, i7, nm.M(60.0f));
        this.m1.l(new xd7(this, (byte) 2));
        this.m1.setOnItemClickListener(new oi(this, i, (byte) 15));
        re3 re3Var = new re3();
        re3Var.n(350L);
        re3Var.o(i63.h);
        re3Var.C = false;
        re3Var.m = false;
        this.m1.setItemAnimator(re3Var);
        this.m1.i(new ws(this, (byte) 11));
        eq7Var.setText("");
        eq7Var.d.b(false);
        eq7Var.b(false, hashSet, new bq7(this, (byte) 1), null);
        dq7Var.setText(F0());
        V0(false);
        arrayList2.addAll(jx2.r(this.a).i0);
        hashMap.putAll(jx2.r(this.a).k0);
        arrayList4.addAll(jx2.r(this.a).l0);
        arrayList3.addAll(zz6.e0(this.a).m1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(zz6.e0(this.a).p1);
        }
        X0(false, true);
        D();
    }

    @Override
    public final void C() {
        super.C();
        o2 = null;
        nm.r(this.n2);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        jca jcaVar = new jca(this.K0, getContext(), true);
        this.e2 = jcaVar;
        jcaVar.s = true;
        return jcaVar;
    }

    @Override
    public final CharSequence F0() {
        int i;
        Boolean bool = this.l2;
        if (bool != null && bool.booleanValue()) {
            if (this.j2 > 1) {
                i = 2131752059;
            } else {
                i = 2131752060;
            }
            return fj6.M0(i, null);
        }
        return fj6.M0(2131752032, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        dq7 dq7Var = this.U1;
        dq7Var.setTranslationY(Math.max(i, (((dq7Var.getMeasuredHeight() - nm.m) - nm.M(40.0f)) / 2.0f) + nm.m) + nm.M(8.0f));
        float translationY = dq7Var.getTranslationY() + dq7Var.getMeasuredHeight();
        eq7 eq7Var = this.S1;
        eq7Var.setTranslationY(translationY);
        float translationY2 = eq7Var.getTranslationY() + eq7Var.getMeasuredHeight();
        ub ubVar = this.T1;
        ubVar.setTranslationY(translationY2);
        int measuredHeight = eq7Var.getMeasuredHeight() + dq7Var.getMeasuredHeight();
        this.m1.setTranslationY((ubVar.getMeasuredHeight() + measuredHeight) - nm.M(8.0f));
    }

    public final boolean U0(k2d k2dVar) {
        if (k2dVar == null) {
            return false;
        }
        Boolean bool = this.l2;
        if (bool != null && faf.v(k2dVar) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.m2;
        if (bool2 != null && k2dVar.premium != bool2.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void V0(boolean z) {
        int i;
        fq7 fq7Var = this.R1;
        fq7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.X1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.i2, 0, 1, 33);
            Boolean bool = this.l2;
            if (bool != null && bool.booleanValue()) {
                if (this.j2 > 1) {
                    i = 2131752059;
                } else {
                    i = 2131752060;
                }
                spannableStringBuilder.append((CharSequence) fj6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) fj6.M0(2131752032, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) fj6.M0(2131749350, null));
        }
        fq7Var.c(hashSet.size(), true);
        fq7Var.i(spannableStringBuilder, z, false);
        fq7Var.setEnabled(true);
    }

    public final void W0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        jca jcaVar;
        ArrayList arrayList = this.V1;
        arrayList.clear();
        ArrayList arrayList2 = this.W1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.d2);
        float f3 = 56.0f;
        HashSet hashSet = this.X1;
        if (!isEmpty) {
            ArrayList arrayList3 = this.Z1;
            int size = arrayList3.size();
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                k2d k2dVar = (k2d) obj;
                i2 += nm.M(56.0f);
                arrayList2.add(ica.c(k2dVar, hashSet.contains(Long.valueOf(k2dVar.id))));
            }
        } else {
            ArrayList arrayList4 = this.Y1;
            if (!arrayList4.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList4.size();
                i = 0;
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    int i5 = size2;
                    k2d b2 = mk7.w1(this.a).b2(Long.valueOf(((mvc) obj2).peer.user_id));
                    if (!b2.self && !b2.bot && !faf.C(b2.id) && !faf.z(b2) && U0(b2)) {
                        i += nm.M(56.0f);
                        arrayList5.add(ica.c(b2, hashSet.contains(Long.valueOf(b2.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += nm.M(32.0f);
                    arrayList2.add(ica.b(fj6.M0(2131749361, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = t9f.h(this.a).e();
            Boolean bool = this.l2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = mk7.w1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    g0c g0cVar = (g0c) obj3;
                    long j2 = e;
                    if (g0cVar.id >= 0) {
                        k2d b22 = mk7.w1(this.a).b2(Long.valueOf(g0cVar.id));
                        if (U0(b22)) {
                            i += nm.M(56.0f);
                            arrayList6.add(ica.c(b22, hashSet.contains(Long.valueOf(b22.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += nm.M(f);
                    arrayList2.add(ica.b(fj6.M0(2131745351, null)));
                    arrayList2.addAll(arrayList6);
                }
            } else {
                j = e;
            }
            ArrayList arrayList8 = this.b2;
            int size4 = arrayList8.size();
            i2 = i;
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayList8.get(i7);
                i7++;
                String str = (String) obj4;
                ArrayList arrayList9 = new ArrayList();
                List<zzb> list = (List) this.a2.get(str);
                if (list != null) {
                    for (zzb zzbVar : list) {
                        float f4 = f3;
                        if (zzbVar.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            k2d b23 = mk7.w1(this.a).b2(Long.valueOf(zzbVar.user_id));
                            if (U0(b23)) {
                                i2 += nm.M(f4);
                                arrayList9.add(ica.c(b23, hashSet.contains(Long.valueOf(b23.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = nm.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        ica icaVar = new ica(7, false);
                        icaVar.f = upperCase;
                        arrayList2.add(icaVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ica(5, false));
            i2 += nm.M(150.0f);
        }
        int max = Math.max(0, ((int) (nm.q.y * 0.6f)) - i2);
        ica icaVar2 = new ica(-1, false);
        icaVar2.k = max;
        arrayList2.add(icaVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            jca jcaVar2 = this.e2;
            if (size5 > 0) {
                cq7 cq7Var = new cq7(this, (byte) 1);
                kd5 kd5Var = jcaVar2.w;
                if (kd5Var != null) {
                    kd5Var.a(fj6.M0(2131743045, null), cq7Var);
                }
            } else {
                kd5 kd5Var2 = jcaVar2.w;
                if (kd5Var2 != null) {
                    kd5Var2.setRightText(null);
                }
            }
        }
        if (z2 && (jcaVar = this.e2) != null) {
            if (z) {
                jcaVar.E(arrayList, arrayList2);
            } else {
                jcaVar.f();
            }
        }
    }

    @Override
    public final void X(Configuration configuration) {
        W0(false, true);
    }

    public final void X0(boolean z, boolean z2) {
        int U;
        W0(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            ch9 ch9Var = this.m1;
            if (i2 >= ch9Var.getChildCount()) {
                break;
            }
            View childAt = ch9Var.getChildAt(i2);
            if ((childAt instanceof bda) && (U = RecyclerView.U(childAt)) > 0) {
                if (i == -1) {
                    i = U;
                }
                int i4 = U - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.W1;
                    if (i4 < arrayList.size()) {
                        bda bdaVar = (bda) childAt;
                        bdaVar.c(((ica) arrayList.get(i4)).j, z);
                        bdaVar.i(z, 1.0f);
                    }
                }
                i3 = U;
            }
            i2++;
        }
        if (z) {
            this.e2.m(0, i);
            jca jcaVar = this.e2;
            jcaVar.m(i3, jcaVar.b() - i3);
        }
        V0(z);
    }

    @Override
    public final void dismiss() {
        nm.x1(this.S1.getEditText());
        super.dismiss();
    }
}
