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
public final class bm7 extends sz0 {
    public static bm7 o2;
    public final zl7 R1;
    public final yl7 S1;
    public final wb T1;
    public final xl7 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashMap a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public String d2;
    public j6a e2;
    public int f2;
    public int g2;
    public float h2;
    public ch2 i2;
    public final int j2;
    public final am7 k2;
    public final Boolean l2;
    public final Boolean m2;
    public final js6 n2;

    public bm7(e eVar, int i, Boolean bool, Boolean bool2, am7 am7Var) {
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
        this.f2 = pm.M(120.0f);
        this.g2 = -1;
        this.n2 = new js6(this, (byte) 5);
        this.j2 = i;
        this.l2 = bool;
        this.m2 = bool2;
        this.k2 = am7Var;
        this.n1.setTitle(E0());
        xl7 xl7Var = new xl7(getContext(), this.K0, (byte) 0);
        this.U1 = xl7Var;
        xl7Var.setOnCloseClickListener(new vl7(this, (byte) 0));
        xl7Var.setText(E0());
        xl7Var.setCloseImageVisible(false);
        xl7Var.f.c(false, 0.0f);
        this.i2 = new ch2(this, (byte) 2);
        yl7 yl7Var = new yl7(this, getContext(), this.K0, (byte) 0);
        this.S1 = yl7Var;
        int i2 = ave.b5;
        bwe.h(i2, this.K0, yl7Var);
        yl7Var.setOnSearchTextChange(new i87(this, (byte) 2));
        yl7Var.b.s(rf6.M0(2131745365, null), false);
        wb wbVar = new wb((byte) 23, getContext(), this);
        this.T1 = wbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(xl7Var, 0, g2i.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(yl7Var, g2i.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(wbVar, g2i.f(1.0f, -1, 55, i5, 0, i5, 0));
        os0 os0Var = new os0(getContext(), this.K0, (rb9) null);
        os0Var.setClickable(true);
        os0Var.setOrientation(1);
        os0Var.setPadding(pm.M(10.0f), pm.M(10.0f), pm.M(10.0f), pm.M(10.0f));
        bwe.h(i2, this.K0, os0Var);
        zl7 zl7Var = new zl7(this, getContext(), this.K0, (byte) 0);
        this.R1 = zl7Var;
        zl7Var.setOnClickListener(new wl7(this, (byte) 0));
        os0Var.addView(zl7Var, g2i.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.v0;
        viewGroup4.addView(os0Var, g2i.f(-2.0f, -1, 87, i6, 0, i6, 0));
        j6a j6aVar = this.e2;
        rb9 rb9Var = this.m1;
        j6aVar.n = arrayList;
        j6aVar.f = rb9Var;
        int i7 = this.v0;
        rb9Var.setPadding(i7, 0, i7, pm.M(60.0f));
        this.m1.l(new q87(this, (byte) 3));
        this.m1.setOnItemClickListener(new qi(this, i, (byte) 15));
        ad3 ad3Var = new ad3();
        ad3Var.n(350L);
        ad3Var.o(t43.h);
        ad3Var.C = false;
        ad3Var.m = false;
        this.m1.setItemAnimator(ad3Var);
        this.m1.i(new ys(this, (byte) 12));
        yl7Var.setText("");
        yl7Var.d.b(false);
        yl7Var.b(false, hashSet, new vl7(this, (byte) 1), null);
        xl7Var.setText(E0());
        V0(false);
        arrayList2.addAll(uv2.r(this.a).i0);
        hashMap.putAll(uv2.r(this.a).k0);
        arrayList4.addAll(uv2.r(this.a).l0);
        arrayList3.addAll(cw6.e0(this.a).m1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(cw6.e0(this.a).p1);
        }
        X0(false, true);
        D();
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        j6a j6aVar = new j6a(this.K0, getContext(), true);
        this.e2 = j6aVar;
        j6aVar.s = true;
        return j6aVar;
    }

    @Override
    public final void C() {
        super.C();
        o2 = null;
        pm.r(this.n2);
    }

    @Override
    public final CharSequence E0() {
        int i;
        Boolean bool = this.l2;
        if (bool != null && bool.booleanValue()) {
            if (this.j2 > 1) {
                i = 2131752059;
            } else {
                i = 2131752060;
            }
            return rf6.M0(i, null);
        }
        return rf6.M0(2131752032, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        xl7 xl7Var = this.U1;
        xl7Var.setTranslationY(Math.max(i, (((xl7Var.getMeasuredHeight() - pm.m) - pm.M(40.0f)) / 2.0f) + pm.m) + pm.M(8.0f));
        float translationY = xl7Var.getTranslationY() + xl7Var.getMeasuredHeight();
        yl7 yl7Var = this.S1;
        yl7Var.setTranslationY(translationY);
        float translationY2 = yl7Var.getTranslationY() + yl7Var.getMeasuredHeight();
        wb wbVar = this.T1;
        wbVar.setTranslationY(translationY2);
        int measuredHeight = yl7Var.getMeasuredHeight() + xl7Var.getMeasuredHeight();
        this.m1.setTranslationY((wbVar.getMeasuredHeight() + measuredHeight) - pm.M(8.0f));
    }

    public final boolean U0(s8d s8dVar) {
        if (s8dVar == null) {
            return false;
        }
        Boolean bool = this.l2;
        if (bool != null && iif.v(s8dVar) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.m2;
        if (bool2 != null && s8dVar.premium != bool2.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void V0(boolean z) {
        int i;
        zl7 zl7Var = this.R1;
        zl7Var.setShowZero(false);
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
                spannableStringBuilder.append((CharSequence) rf6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) rf6.M0(2131752032, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) rf6.M0(2131749350, null));
        }
        zl7Var.c(hashSet.size(), true);
        zl7Var.i(spannableStringBuilder, z, false);
        zl7Var.setEnabled(true);
    }

    @Override
    public final void W(Configuration configuration) {
        W0(false, true);
    }

    public final void W0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        j6a j6aVar;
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
                s8d s8dVar = (s8d) obj;
                i2 += pm.M(56.0f);
                arrayList2.add(i6a.c(s8dVar, hashSet.contains(Long.valueOf(s8dVar.id))));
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
                    s8d b2 = gg7.w1(this.a).b2(Long.valueOf(((v1d) obj2).peer.user_id));
                    if (!b2.self && !b2.bot && !iif.C(b2.id) && !iif.z(b2) && U0(b2)) {
                        i += pm.M(56.0f);
                        arrayList5.add(i6a.c(b2, hashSet.contains(Long.valueOf(b2.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += pm.M(32.0f);
                    arrayList2.add(i6a.b(rf6.M0(2131749361, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = zhf.h(this.a).e();
            Boolean bool = this.l2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = gg7.w1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    qub qubVar = (qub) obj3;
                    long j2 = e;
                    if (qubVar.id >= 0) {
                        s8d b22 = gg7.w1(this.a).b2(Long.valueOf(qubVar.id));
                        if (U0(b22)) {
                            i += pm.M(56.0f);
                            arrayList6.add(i6a.c(b22, hashSet.contains(Long.valueOf(b22.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += pm.M(f);
                    arrayList2.add(i6a.b(rf6.M0(2131745351, null)));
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
                List<jub> list = (List) this.a2.get(str);
                if (list != null) {
                    for (jub jubVar : list) {
                        float f4 = f3;
                        if (jubVar.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            s8d b23 = gg7.w1(this.a).b2(Long.valueOf(jubVar.user_id));
                            if (U0(b23)) {
                                i2 += pm.M(f4);
                                arrayList9.add(i6a.c(b23, hashSet.contains(Long.valueOf(b23.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = pm.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        i6a i6aVar = new i6a(7, false);
                        i6aVar.f = upperCase;
                        arrayList2.add(i6aVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new i6a(5, false));
            i2 += pm.M(150.0f);
        }
        int max = Math.max(0, ((int) (pm.q.y * 0.6f)) - i2);
        i6a i6aVar2 = new i6a(-1, false);
        i6aVar2.k = max;
        arrayList2.add(i6aVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            j6a j6aVar2 = this.e2;
            if (size5 > 0) {
                wl7 wl7Var = new wl7(this, (byte) 1);
                qa5 qa5Var = j6aVar2.w;
                if (qa5Var != null) {
                    qa5Var.a(rf6.M0(2131743043, null), wl7Var);
                }
            } else {
                qa5 qa5Var2 = j6aVar2.w;
                if (qa5Var2 != null) {
                    qa5Var2.setRightText(null);
                }
            }
        }
        if (z2 && (j6aVar = this.e2) != null) {
            if (z) {
                j6aVar.E(arrayList, arrayList2);
            } else {
                j6aVar.f();
            }
        }
    }

    public final void X0(boolean z, boolean z2) {
        int U;
        W0(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i2 >= rb9Var.getChildCount()) {
                break;
            }
            View childAt = rb9Var.getChildAt(i2);
            if ((childAt instanceof b7a) && (U = RecyclerView.U(childAt)) > 0) {
                if (i == -1) {
                    i = U;
                }
                int i4 = U - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.W1;
                    if (i4 < arrayList.size()) {
                        b7a b7aVar = (b7a) childAt;
                        b7aVar.c(((i6a) arrayList.get(i4)).j, z);
                        b7aVar.i(z, 1.0f);
                    }
                }
                i3 = U;
            }
            i2++;
        }
        if (z) {
            this.e2.m(0, i);
            j6a j6aVar = this.e2;
            j6aVar.m(i3, j6aVar.b() - i3);
        }
        V0(z);
    }

    @Override
    public final void dismiss() {
        pm.x1(this.S1.getEditText());
        super.dismiss();
    }
}
