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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class uk7 extends nz0 {
    public static uk7 p2;
    public final sk7 S1;
    public final rk7 T1;
    public final tb U1;
    public final qk7 V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final HashSet Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final LinkedHashMap d2;
    public String e2;
    public f5a f2;
    public int g2;
    public int h2;
    public float i2;
    public bi2 j2;
    public final int k2;
    public final tk7 l2;
    public final Boolean m2;
    public final Boolean n2;
    public final pk7 o2;

    public uk7(e eVar, int i, Boolean bool, Boolean bool2, tk7 tk7Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        this.W1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.X1 = arrayList;
        HashSet hashSet = new HashSet();
        this.Y1 = hashSet;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.Z1 = arrayList3;
        this.a2 = new ArrayList();
        HashMap hashMap = new HashMap();
        this.b2 = hashMap;
        ArrayList arrayList4 = new ArrayList();
        this.c2 = arrayList4;
        this.d2 = new LinkedHashMap();
        this.g2 = hm.L(120.0f);
        this.h2 = -1;
        this.o2 = new pk7(this, (byte) 0);
        this.k2 = i;
        this.m2 = bool;
        this.n2 = bool2;
        this.l2 = tk7Var;
        this.o1.setTitle(K0());
        qk7 qk7Var = new qk7(getContext(), this.J0, (byte) 0);
        this.V1 = qk7Var;
        qk7Var.setOnCloseClickListener(new mk7(this, (byte) 0));
        qk7Var.setText(K0());
        qk7Var.setCloseImageVisible(false);
        qk7Var.f.c(false, 0.0f);
        this.j2 = new bi2(this, (byte) 2);
        rk7 rk7Var = new rk7(this, getContext(), this.J0, (byte) 0);
        this.T1 = rk7Var;
        int i2 = brb.h5;
        asb.h(i2, this.J0, rk7Var);
        rk7Var.setOnSearchTextChange(new nk7(this, (byte) 0));
        rk7Var.b.r(nd6.M0(2131745532, null), false);
        tb tbVar = new tb((byte) 21, getContext(), this);
        this.U1 = tbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.addView(qk7Var, 0, dve.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.u0;
        viewGroup2.addView(rk7Var, dve.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.u0;
        viewGroup3.addView(tbVar, dve.f(1.0f, -1, 55, i5, 0, i5, 0));
        ds0 ds0Var = new ds0(getContext(), this.J0, (u99) null);
        ds0Var.setClickable(true);
        ds0Var.setOrientation(1);
        ds0Var.setPadding(hm.L(10.0f), hm.L(10.0f), hm.L(10.0f), hm.L(10.0f));
        asb.h(i2, this.J0, ds0Var);
        sk7 sk7Var = new sk7(this, getContext(), this.J0, (byte) 0);
        this.S1 = sk7Var;
        sk7Var.setOnClickListener(new ok7(this, (byte) 0));
        ds0Var.addView(sk7Var, dve.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.u0;
        viewGroup4.addView(ds0Var, dve.f(-2.0f, -1, 87, i6, 0, i6, 0));
        f5a f5aVar = this.f2;
        u99 u99Var = this.n1;
        f5aVar.n = arrayList;
        f5aVar.f = u99Var;
        int i7 = this.u0;
        u99Var.setPadding(i7, 0, i7, hm.L(60.0f));
        this.n1.j(new wp2(this, (byte) 29));
        this.n1.setOnItemClickListener(new wh(this, i, (byte) 15));
        hd3 hd3Var = new hd3();
        hd3Var.n(350L);
        hd3Var.o(r53.h);
        hd3Var.C = false;
        hd3Var.m = false;
        this.n1.setItemAnimator(hd3Var);
        this.n1.i(new ks(this, (byte) 7));
        rk7Var.setText("");
        rk7Var.d.b(false);
        rk7Var.b(false, hashSet, new mk7(this, (byte) 1), null);
        qk7Var.setText(K0());
        a1(false);
        arrayList2.addAll(rw2.r(this.a).f0);
        hashMap.putAll(rw2.r(this.a).h0);
        arrayList4.addAll(rw2.r(this.a).i0);
        arrayList3.addAll(iu6.d0(this.a).j1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(iu6.d0(this.a).m1);
        }
        c1(false, true);
        J();
    }

    @Override
    public final void H() {
        super.H();
        p2 = null;
        hm.r(this.o2);
    }

    @Override
    public final t99 H0(u99 u99Var) {
        f5a f5aVar = new f5a(this.J0, getContext(), true);
        this.f2 = f5aVar;
        f5aVar.s = true;
        return f5aVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        Boolean bool = this.m2;
        if (bool != null && bool.booleanValue()) {
            if (this.k2 > 1) {
                i = 2131752069;
            } else {
                i = 2131752070;
            }
            return nd6.M0(i, null);
        }
        return nd6.M0(2131752042, null);
    }

    @Override
    public final void N0(Canvas canvas, int i) {
        qk7 qk7Var = this.V1;
        qk7Var.setTranslationY(Math.max(i, (((qk7Var.getMeasuredHeight() - hm.m) - hm.L(40.0f)) / 2.0f) + hm.m) + hm.L(8.0f));
        float translationY = qk7Var.getTranslationY() + qk7Var.getMeasuredHeight();
        rk7 rk7Var = this.T1;
        rk7Var.setTranslationY(translationY);
        float translationY2 = rk7Var.getTranslationY() + rk7Var.getMeasuredHeight();
        tb tbVar = this.U1;
        tbVar.setTranslationY(translationY2);
        int measuredHeight = rk7Var.getMeasuredHeight() + qk7Var.getMeasuredHeight();
        this.n1.setTranslationY((tbVar.getMeasuredHeight() + measuredHeight) - hm.L(8.0f));
    }

    public final boolean Z0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.m2;
        if (bool != null && nec.v(user) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.n2;
        if (bool2 != null && user.premium != bool2.booleanValue()) {
            return false;
        }
        return true;
    }

    @Override
    public final void a0(Configuration configuration) {
        b1(false, true);
    }

    public final void a1(boolean z) {
        int i;
        sk7 sk7Var = this.S1;
        sk7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.Y1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.j2, 0, 1, 33);
            Boolean bool = this.m2;
            if (bool != null && bool.booleanValue()) {
                if (this.k2 > 1) {
                    i = 2131752069;
                } else {
                    i = 2131752070;
                }
                spannableStringBuilder.append((CharSequence) nd6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) nd6.M0(2131752042, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) nd6.M0(2131749418, null));
        }
        sk7Var.c(hashSet.size(), true);
        sk7Var.i(spannableStringBuilder, z, false);
        sk7Var.setEnabled(true);
    }

    public final void b1(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        f5a f5aVar;
        ArrayList arrayList = this.W1;
        arrayList.clear();
        ArrayList arrayList2 = this.X1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.e2);
        float f3 = 56.0f;
        HashSet hashSet = this.Y1;
        if (!isEmpty) {
            ArrayList arrayList3 = this.a2;
            int size = arrayList3.size();
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                TLRPC.User user = (TLRPC.User) obj;
                i2 += hm.L(56.0f);
                arrayList2.add(e5a.c(user, hashSet.contains(Long.valueOf(user.id))));
            }
        } else {
            ArrayList arrayList4 = this.Z1;
            if (!arrayList4.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList4.size();
                i = 0;
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    int i5 = size2;
                    TLRPC.User Y1 = ye7.t1(this.a).Y1(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!Y1.self && !Y1.bot && !nec.C(Y1.id) && !nec.z(Y1) && Z0(Y1)) {
                        i += hm.L(56.0f);
                        arrayList5.add(e5a.c(Y1, hashSet.contains(Long.valueOf(Y1.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += hm.L(32.0f);
                    arrayList2.add(e5a.b(nd6.M0(2131749429, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = aec.h(this.a).e();
            Boolean bool = this.m2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = ye7.t1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User Y12 = ye7.t1(this.a).Y1(Long.valueOf(dialog.id));
                        if (Z0(Y12)) {
                            i += hm.L(56.0f);
                            arrayList6.add(e5a.c(Y12, hashSet.contains(Long.valueOf(Y12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += hm.L(f);
                    arrayList2.add(e5a.b(nd6.M0(2131745518, null)));
                    arrayList2.addAll(arrayList6);
                }
            } else {
                j = e;
            }
            ArrayList arrayList8 = this.c2;
            int size4 = arrayList8.size();
            i2 = i;
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayList8.get(i7);
                i7++;
                String str = (String) obj4;
                ArrayList arrayList9 = new ArrayList();
                List<TLRPC.TL_contact> list = (List) this.b2.get(str);
                if (list != null) {
                    for (TLRPC.TL_contact tL_contact : list) {
                        float f4 = f3;
                        if (tL_contact.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            TLRPC.User Y13 = ye7.t1(this.a).Y1(Long.valueOf(tL_contact.user_id));
                            if (Z0(Y13)) {
                                i2 += hm.L(f4);
                                arrayList9.add(e5a.c(Y13, hashSet.contains(Long.valueOf(Y13.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int L = hm.L(f6) + i2;
                        String upperCase = str.toUpperCase();
                        e5a e5aVar = new e5a(7, false);
                        e5aVar.f = upperCase;
                        arrayList2.add(e5aVar);
                        arrayList2.addAll(arrayList9);
                        i2 = L;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new e5a(5, false));
            i2 += hm.L(150.0f);
        }
        int max = Math.max(0, ((int) (hm.q.y * 0.6f)) - i2);
        e5a e5aVar2 = new e5a(-1, false);
        e5aVar2.k = max;
        arrayList2.add(e5aVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            f5a f5aVar2 = this.f2;
            if (size5 > 0) {
                ok7 ok7Var = new ok7(this, (byte) 1);
                h75 h75Var = f5aVar2.w;
                if (h75Var != null) {
                    h75Var.a(nd6.M0(2131743253, null), ok7Var);
                }
            } else {
                h75 h75Var2 = f5aVar2.w;
                if (h75Var2 != null) {
                    h75Var2.setRightText(null);
                }
            }
        }
        if (z2 && (f5aVar = this.f2) != null) {
            if (z) {
                f5aVar.E(arrayList, arrayList2);
            } else {
                f5aVar.f();
            }
        }
    }

    public final void c1(boolean z, boolean z2) {
        int S;
        b1(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            u99 u99Var = this.n1;
            if (i2 >= u99Var.getChildCount()) {
                break;
            }
            View childAt = u99Var.getChildAt(i2);
            if ((childAt instanceof w5a) && (S = RecyclerView.S(childAt)) > 0) {
                if (i == -1) {
                    i = S;
                }
                int i4 = S - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.X1;
                    if (i4 < arrayList.size()) {
                        w5a w5aVar = (w5a) childAt;
                        w5aVar.c(((e5a) arrayList.get(i4)).j, z);
                        w5aVar.i(z, 1.0f);
                    }
                }
                i3 = S;
            }
            i2++;
        }
        if (z) {
            this.f2.l(0, i);
            f5a f5aVar = this.f2;
            f5aVar.l(i3, f5aVar.b() - i3);
        }
        a1(z);
    }

    @Override
    public final void dismiss() {
        hm.t1(this.T1.getEditText());
        super.dismiss();
    }
}
