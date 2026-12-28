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
public final class cp7 extends d01 {
    public static cp7 o2;
    public final ap7 R1;
    public final zo7 S1;
    public final ub T1;
    public final yo7 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashMap a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public String d2;
    public oaa e2;
    public int f2;
    public int g2;
    public float h2;
    public oi2 i2;
    public final int j2;
    public final bp7 k2;
    public final Boolean l2;
    public final Boolean m2;
    public final bv6 n2;

    public cp7(e eVar, int i, Boolean bool, Boolean bool2, bp7 bp7Var) {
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
        this.n2 = new bv6(this, (byte) 5);
        this.j2 = i;
        this.l2 = bool;
        this.m2 = bool2;
        this.k2 = bp7Var;
        this.n1.setTitle(F0());
        yo7 yo7Var = new yo7(getContext(), this.K0, (byte) 0);
        this.U1 = yo7Var;
        yo7Var.setOnCloseClickListener(new wo7(this, (byte) 0));
        yo7Var.setText(F0());
        yo7Var.setCloseImageVisible(false);
        yo7Var.f.c(false, 0.0f);
        this.i2 = new oi2(this, (byte) 2);
        zo7 zo7Var = new zo7(this, getContext(), this.K0, (byte) 0);
        this.S1 = zo7Var;
        int i2 = aje.b5;
        cke.h(i2, this.K0, zo7Var);
        zo7Var.setOnSearchTextChange(new gb7(this, (byte) 2));
        zo7Var.b.s(ki6.M0(2131745398, null), false);
        ub ubVar = new ub((byte) 22, getContext(), this);
        this.T1 = ubVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(yo7Var, 0, nqh.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(zo7Var, nqh.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(ubVar, nqh.f(1.0f, -1, 55, i5, 0, i5, 0));
        ys0 ys0Var = new ys0(getContext(), this.K0, (kf9) null);
        ys0Var.setClickable(true);
        ys0Var.setOrientation(1);
        ys0Var.setPadding(nm.M(10.0f), nm.M(10.0f), nm.M(10.0f), nm.M(10.0f));
        cke.h(i2, this.K0, ys0Var);
        ap7 ap7Var = new ap7(this, getContext(), this.K0, (byte) 0);
        this.R1 = ap7Var;
        ap7Var.setOnClickListener(new xo7(this, (byte) 0));
        ys0Var.addView(ap7Var, nqh.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.v0;
        viewGroup4.addView(ys0Var, nqh.f(-2.0f, -1, 87, i6, 0, i6, 0));
        oaa oaaVar = this.e2;
        kf9 kf9Var = this.m1;
        oaaVar.n = arrayList;
        oaaVar.f = kf9Var;
        int i7 = this.v0;
        kf9Var.setPadding(i7, 0, i7, nm.M(60.0f));
        this.m1.l(new rc7(this, (byte) 2));
        this.m1.setOnItemClickListener(new oi(this, i, (byte) 15));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(h63.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.m1.setItemAnimator(qe3Var);
        this.m1.i(new ws(this, (byte) 11));
        zo7Var.setText("");
        zo7Var.d.b(false);
        zo7Var.b(false, hashSet, new wo7(this, (byte) 1), null);
        yo7Var.setText(F0());
        V0(false);
        arrayList2.addAll(hx2.r(this.a).i0);
        hashMap.putAll(hx2.r(this.a).k0);
        arrayList4.addAll(hx2.r(this.a).l0);
        arrayList3.addAll(sy6.e0(this.a).m1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(sy6.e0(this.a).p1);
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
    public final jf9 C0(kf9 kf9Var) {
        oaa oaaVar = new oaa(this.K0, getContext(), true);
        this.e2 = oaaVar;
        oaaVar.s = true;
        return oaaVar;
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
            return ki6.M0(i, null);
        }
        return ki6.M0(2131752032, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        yo7 yo7Var = this.U1;
        yo7Var.setTranslationY(Math.max(i, (((yo7Var.getMeasuredHeight() - nm.m) - nm.M(40.0f)) / 2.0f) + nm.m) + nm.M(8.0f));
        float translationY = yo7Var.getTranslationY() + yo7Var.getMeasuredHeight();
        zo7 zo7Var = this.S1;
        zo7Var.setTranslationY(translationY);
        float translationY2 = zo7Var.getTranslationY() + zo7Var.getMeasuredHeight();
        ub ubVar = this.T1;
        ubVar.setTranslationY(translationY2);
        int measuredHeight = zo7Var.getMeasuredHeight() + yo7Var.getMeasuredHeight();
        this.m1.setTranslationY((ubVar.getMeasuredHeight() + measuredHeight) - nm.M(8.0f));
    }

    public final boolean U0(qzc qzcVar) {
        if (qzcVar == null) {
            return false;
        }
        Boolean bool = this.l2;
        if (bool != null && n6f.v(qzcVar) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.m2;
        if (bool2 != null && qzcVar.premium != bool2.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void V0(boolean z) {
        int i;
        ap7 ap7Var = this.R1;
        ap7Var.setShowZero(false);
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
                spannableStringBuilder.append((CharSequence) ki6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131752032, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131749350, null));
        }
        ap7Var.c(hashSet.size(), true);
        ap7Var.i(spannableStringBuilder, z, false);
        ap7Var.setEnabled(true);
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
        oaa oaaVar;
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
                qzc qzcVar = (qzc) obj;
                i2 += nm.M(56.0f);
                arrayList2.add(naa.c(qzcVar, hashSet.contains(Long.valueOf(qzcVar.id))));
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
                    qzc b2 = gj7.w1(this.a).b2(Long.valueOf(((tsc) obj2).peer.user_id));
                    if (!b2.self && !b2.bot && !n6f.C(b2.id) && !n6f.z(b2) && U0(b2)) {
                        i += nm.M(56.0f);
                        arrayList5.add(naa.c(b2, hashSet.contains(Long.valueOf(b2.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += nm.M(32.0f);
                    arrayList2.add(naa.b(ki6.M0(2131749361, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = b6f.h(this.a).e();
            Boolean bool = this.l2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = gj7.w1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    yxb yxbVar = (yxb) obj3;
                    long j2 = e;
                    if (yxbVar.id >= 0) {
                        qzc b22 = gj7.w1(this.a).b2(Long.valueOf(yxbVar.id));
                        if (U0(b22)) {
                            i += nm.M(56.0f);
                            arrayList6.add(naa.c(b22, hashSet.contains(Long.valueOf(b22.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += nm.M(f);
                    arrayList2.add(naa.b(ki6.M0(2131745384, null)));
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
                List<rxb> list = (List) this.a2.get(str);
                if (list != null) {
                    for (rxb rxbVar : list) {
                        float f4 = f3;
                        if (rxbVar.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            qzc b23 = gj7.w1(this.a).b2(Long.valueOf(rxbVar.user_id));
                            if (U0(b23)) {
                                i2 += nm.M(f4);
                                arrayList9.add(naa.c(b23, hashSet.contains(Long.valueOf(b23.id))));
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
                        naa naaVar = new naa(7, false);
                        naaVar.f = upperCase;
                        arrayList2.add(naaVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new naa(5, false));
            i2 += nm.M(150.0f);
        }
        int max = Math.max(0, ((int) (nm.q.y * 0.6f)) - i2);
        naa naaVar2 = new naa(-1, false);
        naaVar2.k = max;
        arrayList2.add(naaVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            oaa oaaVar2 = this.e2;
            if (size5 > 0) {
                xo7 xo7Var = new xo7(this, (byte) 1);
                id5 id5Var = oaaVar2.w;
                if (id5Var != null) {
                    id5Var.a(ki6.M0(2131743079, null), xo7Var);
                }
            } else {
                id5 id5Var2 = oaaVar2.w;
                if (id5Var2 != null) {
                    id5Var2.setRightText(null);
                }
            }
        }
        if (z2 && (oaaVar = this.e2) != null) {
            if (z) {
                oaaVar.E(arrayList, arrayList2);
            } else {
                oaaVar.f();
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
            kf9 kf9Var = this.m1;
            if (i2 >= kf9Var.getChildCount()) {
                break;
            }
            View childAt = kf9Var.getChildAt(i2);
            if ((childAt instanceof hba) && (U = RecyclerView.U(childAt)) > 0) {
                if (i == -1) {
                    i = U;
                }
                int i4 = U - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.W1;
                    if (i4 < arrayList.size()) {
                        hba hbaVar = (hba) childAt;
                        hbaVar.c(((naa) arrayList.get(i4)).j, z);
                        hbaVar.i(z, 1.0f);
                    }
                }
                i3 = U;
            }
            i2++;
        }
        if (z) {
            this.e2.m(0, i);
            oaa oaaVar = this.e2;
            oaaVar.m(i3, oaaVar.b() - i3);
        }
        V0(z);
    }

    @Override
    public final void dismiss() {
        nm.x1(this.S1.getEditText());
        super.dismiss();
    }
}
