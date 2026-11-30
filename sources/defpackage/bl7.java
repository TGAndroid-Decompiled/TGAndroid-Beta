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
public final class bl7 extends oy0 {
    public static bl7 p2;
    public final zk7 S1;
    public final yk7 T1;
    public final tb U1;
    public final xk7 V1;
    public final ArrayList W1;
    public final ArrayList X1;
    public final HashSet Y1;
    public final ArrayList Z1;
    public final ArrayList a2;
    public final HashMap b2;
    public final ArrayList c2;
    public final LinkedHashMap d2;
    public String e2;
    public f6a f2;
    public int g2;
    public int h2;
    public float i2;
    public dh2 j2;
    public final int k2;
    public final al7 l2;
    public final Boolean m2;
    public final Boolean n2;
    public final wk7 o2;

    public bl7(e eVar, int i, Boolean bool, Boolean bool2, al7 al7Var) {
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
        this.g2 = hl.M(120.0f);
        this.h2 = -1;
        this.o2 = new wk7(this, (byte) 0);
        this.k2 = i;
        this.m2 = bool;
        this.n2 = bool2;
        this.l2 = al7Var;
        this.o1.setTitle(K0());
        xk7 xk7Var = new xk7(getContext(), this.J0, (byte) 0);
        this.V1 = xk7Var;
        xk7Var.setOnCloseClickListener(new tk7(this, (byte) 0));
        xk7Var.setText(K0());
        xk7Var.setCloseImageVisible(false);
        xk7Var.f.c(false, 0.0f);
        this.j2 = new dh2(this, (byte) 2);
        yk7 yk7Var = new yk7(this, getContext(), this.J0, (byte) 0);
        this.T1 = yk7Var;
        int i2 = xrb.h5;
        vsb.h(i2, this.J0, yk7Var);
        yk7Var.setOnSearchTextChange(new uk7(this, (byte) 0));
        yk7Var.b.r(xd6.M0(2131745556, null), false);
        tb tbVar = new tb((byte) 21, getContext(), this);
        this.U1 = tbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.u0;
        viewGroup.addView(xk7Var, 0, rwe.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.u0;
        viewGroup2.addView(yk7Var, rwe.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.u0;
        viewGroup3.addView(tbVar, rwe.f(1.0f, -1, 55, i5, 0, i5, 0));
        dr0 dr0Var = new dr0(getContext(), this.J0, (ra9) null);
        dr0Var.setClickable(true);
        dr0Var.setOrientation(1);
        dr0Var.setPadding(hl.M(10.0f), hl.M(10.0f), hl.M(10.0f), hl.M(10.0f));
        vsb.h(i2, this.J0, dr0Var);
        zk7 zk7Var = new zk7(this, getContext(), this.J0, (byte) 0);
        this.S1 = zk7Var;
        zk7Var.setOnClickListener(new vk7(this, (byte) 0));
        dr0Var.addView(zk7Var, rwe.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.u0;
        viewGroup4.addView(dr0Var, rwe.f(-2.0f, -1, 87, i6, 0, i6, 0));
        f6a f6aVar = this.f2;
        ra9 ra9Var = this.n1;
        f6aVar.n = arrayList;
        f6aVar.f = ra9Var;
        int i7 = this.u0;
        ra9Var.setPadding(i7, 0, i7, hl.M(60.0f));
        this.n1.j(new dp2(this, (byte) 28));
        this.n1.setOnItemClickListener(new wg(this, i, (byte) 15));
        lc3 lc3Var = new lc3();
        lc3Var.n(350L);
        lc3Var.o(v43.h);
        lc3Var.C = false;
        lc3Var.m = false;
        this.n1.setItemAnimator(lc3Var);
        this.n1.i(new kr(this, (byte) 7));
        yk7Var.setText("");
        yk7Var.d.b(false);
        yk7Var.b(false, hashSet, new tk7(this, (byte) 1), null);
        xk7Var.setText(K0());
        a1(false);
        arrayList2.addAll(wv2.r(this.a).f0);
        hashMap.putAll(wv2.r(this.a).h0);
        arrayList4.addAll(wv2.r(this.a).i0);
        arrayList3.addAll(qu6.d0(this.a).j1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(qu6.d0(this.a).m1);
        }
        c1(false, true);
        J();
    }

    @Override
    public final void H() {
        super.H();
        p2 = null;
        hl.r(this.o2);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        f6a f6aVar = new f6a(this.J0, getContext(), true);
        this.f2 = f6aVar;
        f6aVar.s = true;
        return f6aVar;
    }

    @Override
    public final CharSequence K0() {
        int i;
        Boolean bool = this.m2;
        if (bool != null && bool.booleanValue()) {
            if (this.k2 > 1) {
                i = 2131752093;
            } else {
                i = 2131752094;
            }
            return xd6.M0(i, null);
        }
        return xd6.M0(2131752066, null);
    }

    @Override
    public final void N0(Canvas canvas, int i) {
        xk7 xk7Var = this.V1;
        xk7Var.setTranslationY(Math.max(i, (((xk7Var.getMeasuredHeight() - hl.m) - hl.M(40.0f)) / 2.0f) + hl.m) + hl.M(8.0f));
        float translationY = xk7Var.getTranslationY() + xk7Var.getMeasuredHeight();
        yk7 yk7Var = this.T1;
        yk7Var.setTranslationY(translationY);
        float translationY2 = yk7Var.getTranslationY() + yk7Var.getMeasuredHeight();
        tb tbVar = this.U1;
        tbVar.setTranslationY(translationY2);
        int measuredHeight = yk7Var.getMeasuredHeight() + xk7Var.getMeasuredHeight();
        this.n1.setTranslationY((tbVar.getMeasuredHeight() + measuredHeight) - hl.M(8.0f));
    }

    public final boolean Z0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.m2;
        if (bool != null && jfc.v(user) != bool.booleanValue()) {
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
        zk7 zk7Var = this.S1;
        zk7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.Y1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.j2, 0, 1, 33);
            Boolean bool = this.m2;
            if (bool != null && bool.booleanValue()) {
                if (this.k2 > 1) {
                    i = 2131752093;
                } else {
                    i = 2131752094;
                }
                spannableStringBuilder.append((CharSequence) xd6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) xd6.M0(2131752066, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) xd6.M0(2131749442, null));
        }
        zk7Var.c(hashSet.size(), true);
        zk7Var.i(spannableStringBuilder, z, false);
        zk7Var.setEnabled(true);
    }

    public final void b1(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        f6a f6aVar;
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
                i2 += hl.M(56.0f);
                arrayList2.add(e6a.c(user, hashSet.contains(Long.valueOf(user.id))));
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
                    TLRPC.User X1 = ef7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!X1.self && !X1.bot && !jfc.C(X1.id) && !jfc.z(X1) && Z0(X1)) {
                        i += hl.M(56.0f);
                        arrayList5.add(e6a.c(X1, hashSet.contains(Long.valueOf(X1.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += hl.M(32.0f);
                    arrayList2.add(e6a.b(xd6.M0(2131749453, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = wec.h(this.a).e();
            Boolean bool = this.m2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = ef7.s1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User X12 = ef7.s1(this.a).X1(Long.valueOf(dialog.id));
                        if (Z0(X12)) {
                            i += hl.M(56.0f);
                            arrayList6.add(e6a.c(X12, hashSet.contains(Long.valueOf(X12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += hl.M(f);
                    arrayList2.add(e6a.b(xd6.M0(2131745542, null)));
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
                            TLRPC.User X13 = ef7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                            if (Z0(X13)) {
                                i2 += hl.M(f4);
                                arrayList9.add(e6a.c(X13, hashSet.contains(Long.valueOf(X13.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = hl.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        e6a e6aVar = new e6a(7, false);
                        e6aVar.f = upperCase;
                        arrayList2.add(e6aVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new e6a(5, false));
            i2 += hl.M(150.0f);
        }
        int max = Math.max(0, ((int) (hl.q.y * 0.6f)) - i2);
        e6a e6aVar2 = new e6a(-1, false);
        e6aVar2.k = max;
        arrayList2.add(e6aVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            f6a f6aVar2 = this.f2;
            if (size5 > 0) {
                vk7 vk7Var = new vk7(this, (byte) 1);
                p75 p75Var = f6aVar2.w;
                if (p75Var != null) {
                    p75Var.a(xd6.M0(2131743277, null), vk7Var);
                }
            } else {
                p75 p75Var2 = f6aVar2.w;
                if (p75Var2 != null) {
                    p75Var2.setRightText(null);
                }
            }
        }
        if (z2 && (f6aVar = this.f2) != null) {
            if (z) {
                f6aVar.E(arrayList, arrayList2);
            } else {
                f6aVar.f();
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
            ra9 ra9Var = this.n1;
            if (i2 >= ra9Var.getChildCount()) {
                break;
            }
            View childAt = ra9Var.getChildAt(i2);
            if ((childAt instanceof w6a) && (S = RecyclerView.S(childAt)) > 0) {
                if (i == -1) {
                    i = S;
                }
                int i4 = S - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.X1;
                    if (i4 < arrayList.size()) {
                        w6a w6aVar = (w6a) childAt;
                        w6aVar.c(((e6a) arrayList.get(i4)).j, z);
                        w6aVar.i(z, 1.0f);
                    }
                }
                i3 = S;
            }
            i2++;
        }
        if (z) {
            this.f2.l(0, i);
            f6a f6aVar = this.f2;
            f6aVar.l(i3, f6aVar.b() - i3);
        }
        a1(z);
    }

    @Override
    public final void dismiss() {
        hl.u1(this.T1.getEditText());
        super.dismiss();
    }
}
