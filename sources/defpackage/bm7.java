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
public final class bm7 extends zy0 {
    public static bm7 l2;
    public final zl7 O1;
    public final yl7 P1;
    public final sb Q1;
    public final xl7 R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final HashSet U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashMap X1;
    public final ArrayList Y1;
    public final LinkedHashMap Z1;
    public String a2;
    public i7a b2;
    public int c2;
    public int d2;
    public float e2;
    public wh2 f2;
    public final int g2;
    public final am7 h2;
    public final Boolean i2;
    public final Boolean j2;
    public final g87 k2;

    public bm7(e eVar, int i, Boolean bool, Boolean bool2, am7 am7Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        this.S1 = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.T1 = arrayList;
        HashSet hashSet = new HashSet();
        this.U1 = hashSet;
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        this.V1 = arrayList3;
        this.W1 = new ArrayList();
        HashMap hashMap = new HashMap();
        this.X1 = hashMap;
        ArrayList arrayList4 = new ArrayList();
        this.Y1 = arrayList4;
        this.Z1 = new LinkedHashMap();
        this.c2 = gl.M(120.0f);
        this.d2 = -1;
        this.k2 = new g87(this, (byte) 2);
        this.g2 = i;
        this.i2 = bool;
        this.j2 = bool2;
        this.h2 = am7Var;
        this.k1.setTitle(E0());
        xl7 xl7Var = new xl7(getContext(), this.H0, (byte) 0);
        this.R1 = xl7Var;
        xl7Var.setOnCloseClickListener(new ul7(this, (byte) 0));
        xl7Var.setText(E0());
        xl7Var.setCloseImageVisible(false);
        xl7Var.f.c(false, 0.0f);
        this.f2 = new wh2(this, (byte) 2);
        yl7 yl7Var = new yl7(this, getContext(), this.H0, (byte) 0);
        this.P1 = yl7Var;
        int i2 = ctb.h5;
        aub.h(i2, this.H0, yl7Var);
        yl7Var.setOnSearchTextChange(new vl7(this, (byte) 0));
        yl7Var.b.r(ve6.M0(2131745556, null), false);
        sb sbVar = new sb((byte) 21, getContext(), this);
        this.Q1 = sbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(xl7Var, 0, uxe.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(yl7Var, uxe.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(sbVar, uxe.f(1.0f, -1, 55, i5, 0, i5, 0));
        or0 or0Var = new or0(getContext(), this.H0, (tb9) null);
        or0Var.setClickable(true);
        or0Var.setOrientation(1);
        or0Var.setPadding(gl.M(10.0f), gl.M(10.0f), gl.M(10.0f), gl.M(10.0f));
        aub.h(i2, this.H0, or0Var);
        zl7 zl7Var = new zl7(this, getContext(), this.H0, (byte) 0);
        this.O1 = zl7Var;
        zl7Var.setOnClickListener(new wl7(this, (byte) 0));
        or0Var.addView(zl7Var, uxe.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.s0;
        viewGroup4.addView(or0Var, uxe.f(-2.0f, -1, 87, i6, 0, i6, 0));
        i7a i7aVar = this.b2;
        tb9 tb9Var = this.j1;
        i7aVar.n = arrayList;
        i7aVar.f = tb9Var;
        int i7 = this.s0;
        tb9Var.setPadding(i7, 0, i7, gl.M(60.0f));
        this.j1.j(new tp2(this, (byte) 29));
        this.j1.setOnItemClickListener(new vg(this, i, (byte) 15));
        fd3 fd3Var = new fd3();
        fd3Var.n(350L);
        fd3Var.o(q53.h);
        fd3Var.C = false;
        fd3Var.m = false;
        this.j1.setItemAnimator(fd3Var);
        this.j1.i(new jr(this, (byte) 7));
        yl7Var.setText("");
        yl7Var.d.b(false);
        yl7Var.b(false, hashSet, new ul7(this, (byte) 1), null);
        xl7Var.setText(E0());
        U0(false);
        arrayList2.addAll(pw2.r(this.a).f0);
        hashMap.putAll(pw2.r(this.a).h0);
        arrayList4.addAll(pw2.r(this.a).i0);
        arrayList3.addAll(ov6.d0(this.a).j1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(ov6.d0(this.a).m1);
        }
        W0(false, true);
        G();
    }

    @Override
    public final sb9 B0(tb9 tb9Var) {
        i7a i7aVar = new i7a(this.H0, getContext(), true);
        this.b2 = i7aVar;
        i7aVar.s = true;
        return i7aVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        Boolean bool = this.i2;
        if (bool != null && bool.booleanValue()) {
            if (this.g2 > 1) {
                i = 2131752093;
            } else {
                i = 2131752094;
            }
            return ve6.M0(i, null);
        }
        return ve6.M0(2131752066, null);
    }

    @Override
    public final void F() {
        super.F();
        l2 = null;
        gl.r(this.k2);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        xl7 xl7Var = this.R1;
        xl7Var.setTranslationY(Math.max(i, (((xl7Var.getMeasuredHeight() - gl.m) - gl.M(40.0f)) / 2.0f) + gl.m) + gl.M(8.0f));
        float translationY = xl7Var.getTranslationY() + xl7Var.getMeasuredHeight();
        yl7 yl7Var = this.P1;
        yl7Var.setTranslationY(translationY);
        float translationY2 = yl7Var.getTranslationY() + yl7Var.getMeasuredHeight();
        sb sbVar = this.Q1;
        sbVar.setTranslationY(translationY2);
        int measuredHeight = yl7Var.getMeasuredHeight() + xl7Var.getMeasuredHeight();
        this.j1.setTranslationY((sbVar.getMeasuredHeight() + measuredHeight) - gl.M(8.0f));
    }

    public final boolean T0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.i2;
        if (bool != null && ogc.v(user) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.j2;
        if (bool2 != null && user.premium != bool2.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void U0(boolean z) {
        int i;
        zl7 zl7Var = this.O1;
        zl7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.U1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.f2, 0, 1, 33);
            Boolean bool = this.i2;
            if (bool != null && bool.booleanValue()) {
                if (this.g2 > 1) {
                    i = 2131752093;
                } else {
                    i = 2131752094;
                }
                spannableStringBuilder.append((CharSequence) ve6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) ve6.M0(2131752066, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) ve6.M0(2131749442, null));
        }
        zl7Var.c(hashSet.size(), true);
        zl7Var.i(spannableStringBuilder, z, false);
        zl7Var.setEnabled(true);
    }

    public final void V0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        i7a i7aVar;
        ArrayList arrayList = this.S1;
        arrayList.clear();
        ArrayList arrayList2 = this.T1;
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        boolean isEmpty = TextUtils.isEmpty(this.a2);
        float f3 = 56.0f;
        HashSet hashSet = this.U1;
        if (!isEmpty) {
            ArrayList arrayList3 = this.W1;
            int size = arrayList3.size();
            i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                TLRPC.User user = (TLRPC.User) obj;
                i2 += gl.M(56.0f);
                arrayList2.add(h7a.c(user, hashSet.contains(Long.valueOf(user.id))));
            }
        } else {
            ArrayList arrayList4 = this.V1;
            if (!arrayList4.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                int size2 = arrayList4.size();
                i = 0;
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList4.get(i4);
                    i4++;
                    int i5 = size2;
                    TLRPC.User X1 = fg7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!X1.self && !X1.bot && !ogc.C(X1.id) && !ogc.z(X1) && T0(X1)) {
                        i += gl.M(56.0f);
                        arrayList5.add(h7a.c(X1, hashSet.contains(Long.valueOf(X1.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += gl.M(32.0f);
                    arrayList2.add(h7a.b(ve6.M0(2131749453, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = bgc.h(this.a).e();
            Boolean bool = this.i2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = fg7.s1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User X12 = fg7.s1(this.a).X1(Long.valueOf(dialog.id));
                        if (T0(X12)) {
                            i += gl.M(56.0f);
                            arrayList6.add(h7a.c(X12, hashSet.contains(Long.valueOf(X12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += gl.M(f);
                    arrayList2.add(h7a.b(ve6.M0(2131745542, null)));
                    arrayList2.addAll(arrayList6);
                }
            } else {
                j = e;
            }
            ArrayList arrayList8 = this.Y1;
            int size4 = arrayList8.size();
            i2 = i;
            int i7 = 0;
            while (i7 < size4) {
                Object obj4 = arrayList8.get(i7);
                i7++;
                String str = (String) obj4;
                ArrayList arrayList9 = new ArrayList();
                List<TLRPC.TL_contact> list = (List) this.X1.get(str);
                if (list != null) {
                    for (TLRPC.TL_contact tL_contact : list) {
                        float f4 = f3;
                        if (tL_contact.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            TLRPC.User X13 = fg7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                            if (T0(X13)) {
                                i2 += gl.M(f4);
                                arrayList9.add(h7a.c(X13, hashSet.contains(Long.valueOf(X13.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = gl.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        h7a h7aVar = new h7a(7, false);
                        h7aVar.f = upperCase;
                        arrayList2.add(h7aVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new h7a(5, false));
            i2 += gl.M(150.0f);
        }
        int max = Math.max(0, ((int) (gl.q.y * 0.6f)) - i2);
        h7a h7aVar2 = new h7a(-1, false);
        h7aVar2.k = max;
        arrayList2.add(h7aVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            i7a i7aVar2 = this.b2;
            if (size5 > 0) {
                wl7 wl7Var = new wl7(this, (byte) 1);
                n85 n85Var = i7aVar2.w;
                if (n85Var != null) {
                    n85Var.a(ve6.M0(2131743277, null), wl7Var);
                }
            } else {
                n85 n85Var2 = i7aVar2.w;
                if (n85Var2 != null) {
                    n85Var2.setRightText(null);
                }
            }
        }
        if (z2 && (i7aVar = this.b2) != null) {
            if (z) {
                i7aVar.E(arrayList, arrayList2);
            } else {
                i7aVar.f();
            }
        }
    }

    @Override
    public final void W(Configuration configuration) {
        V0(false, true);
    }

    public final void W0(boolean z, boolean z2) {
        int S;
        V0(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            tb9 tb9Var = this.j1;
            if (i2 >= tb9Var.getChildCount()) {
                break;
            }
            View childAt = tb9Var.getChildAt(i2);
            if ((childAt instanceof z7a) && (S = RecyclerView.S(childAt)) > 0) {
                if (i == -1) {
                    i = S;
                }
                int i4 = S - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.T1;
                    if (i4 < arrayList.size()) {
                        z7a z7aVar = (z7a) childAt;
                        z7aVar.c(((h7a) arrayList.get(i4)).j, z);
                        z7aVar.i(z, 1.0f);
                    }
                }
                i3 = S;
            }
            i2++;
        }
        if (z) {
            this.b2.l(0, i);
            i7a i7aVar = this.b2;
            i7aVar.l(i3, i7aVar.b() - i3);
        }
        U0(z);
    }

    @Override
    public final void dismiss() {
        gl.u1(this.P1.getEditText());
        super.dismiss();
    }
}
