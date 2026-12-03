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
public final class qm7 extends lz0 {
    public static qm7 l2;
    public final om7 O1;
    public final nm7 P1;
    public final tb Q1;
    public final mm7 R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final HashSet U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashMap X1;
    public final ArrayList Y1;
    public final LinkedHashMap Z1;
    public String a2;
    public x7a b2;
    public int c2;
    public int d2;
    public float e2;
    public ji2 f2;
    public final int g2;
    public final pm7 h2;
    public final Boolean i2;
    public final Boolean j2;
    public final y87 k2;

    public qm7(e eVar, int i, Boolean bool, Boolean bool2, pm7 pm7Var) {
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
        this.c2 = ol.M(120.0f);
        this.d2 = -1;
        this.k2 = new y87(this, (byte) 2);
        this.g2 = i;
        this.i2 = bool;
        this.j2 = bool2;
        this.h2 = pm7Var;
        this.k1.setTitle(E0());
        mm7 mm7Var = new mm7(getContext(), this.H0, (byte) 0);
        this.R1 = mm7Var;
        mm7Var.setOnCloseClickListener(new jm7(this, (byte) 0));
        mm7Var.setText(E0());
        mm7Var.setCloseImageVisible(false);
        mm7Var.f.c(false, 0.0f);
        this.f2 = new ji2(this, (byte) 2);
        nm7 nm7Var = new nm7(this, getContext(), this.H0, (byte) 0);
        this.P1 = nm7Var;
        int i2 = wtb.h5;
        uub.h(i2, this.H0, nm7Var);
        nm7Var.setOnSearchTextChange(new km7(this, (byte) 0));
        nm7Var.b.s(of6.M0(2131745551, null), false);
        tb tbVar = new tb((byte) 21, getContext(), this);
        this.Q1 = tbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(mm7Var, 0, sye.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(nm7Var, sye.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(tbVar, sye.f(1.0f, -1, 55, i5, 0, i5, 0));
        as0 as0Var = new as0(getContext(), this.H0, (lc9) null);
        as0Var.setClickable(true);
        as0Var.setOrientation(1);
        as0Var.setPadding(ol.M(10.0f), ol.M(10.0f), ol.M(10.0f), ol.M(10.0f));
        uub.h(i2, this.H0, as0Var);
        om7 om7Var = new om7(this, getContext(), this.H0, (byte) 0);
        this.O1 = om7Var;
        om7Var.setOnClickListener(new lm7(this, (byte) 0));
        as0Var.addView(om7Var, sye.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.s0;
        viewGroup4.addView(as0Var, sye.f(-2.0f, -1, 87, i6, 0, i6, 0));
        x7a x7aVar = this.b2;
        lc9 lc9Var = this.j1;
        x7aVar.n = arrayList;
        x7aVar.f = lc9Var;
        int i7 = this.s0;
        lc9Var.setPadding(i7, 0, i7, ol.M(60.0f));
        this.j1.j(new gq2(this, (byte) 29));
        this.j1.setOnItemClickListener(new dh(this, i, (byte) 15));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.j1.setItemAnimator(yd3Var);
        this.j1.i(new wr(this, (byte) 7));
        nm7Var.setText("");
        nm7Var.d.b(false);
        nm7Var.b(false, hashSet, new jm7(this, (byte) 1), null);
        mm7Var.setText(E0());
        U0(false);
        arrayList2.addAll(ix2.r(this.a).f0);
        hashMap.putAll(ix2.r(this.a).h0);
        arrayList4.addAll(ix2.r(this.a).i0);
        arrayList3.addAll(gw6.d0(this.a).j1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(gw6.d0(this.a).m1);
        }
        W0(false, true);
        F();
    }

    @Override
    public final kc9 B0(lc9 lc9Var) {
        x7a x7aVar = new x7a(this.H0, getContext(), true);
        this.b2 = x7aVar;
        x7aVar.s = true;
        return x7aVar;
    }

    @Override
    public final void E() {
        super.E();
        l2 = null;
        ol.r(this.k2);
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
            return of6.M0(i, null);
        }
        return of6.M0(2131752066, null);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        mm7 mm7Var = this.R1;
        mm7Var.setTranslationY(Math.max(i, (((mm7Var.getMeasuredHeight() - ol.m) - ol.M(40.0f)) / 2.0f) + ol.m) + ol.M(8.0f));
        float translationY = mm7Var.getTranslationY() + mm7Var.getMeasuredHeight();
        nm7 nm7Var = this.P1;
        nm7Var.setTranslationY(translationY);
        float translationY2 = nm7Var.getTranslationY() + nm7Var.getMeasuredHeight();
        tb tbVar = this.Q1;
        tbVar.setTranslationY(translationY2);
        int measuredHeight = nm7Var.getMeasuredHeight() + mm7Var.getMeasuredHeight();
        this.j1.setTranslationY((tbVar.getMeasuredHeight() + measuredHeight) - ol.M(8.0f));
    }

    public final boolean T0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.i2;
        if (bool != null && lhc.v(user) != bool.booleanValue()) {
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
        om7 om7Var = this.O1;
        om7Var.setShowZero(false);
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
                spannableStringBuilder.append((CharSequence) of6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) of6.M0(2131752066, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) of6.M0(2131749442, null));
        }
        om7Var.c(hashSet.size(), true);
        om7Var.i(spannableStringBuilder, z, false);
        om7Var.setEnabled(true);
    }

    public final void V0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        x7a x7aVar;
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
                i2 += ol.M(56.0f);
                arrayList2.add(w7a.c(user, hashSet.contains(Long.valueOf(user.id))));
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
                    TLRPC.User X1 = yg7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!X1.self && !X1.bot && !lhc.C(X1.id) && !lhc.z(X1) && T0(X1)) {
                        i += ol.M(56.0f);
                        arrayList5.add(w7a.c(X1, hashSet.contains(Long.valueOf(X1.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += ol.M(32.0f);
                    arrayList2.add(w7a.b(of6.M0(2131749453, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = xgc.h(this.a).e();
            Boolean bool = this.i2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = yg7.s1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User X12 = yg7.s1(this.a).X1(Long.valueOf(dialog.id));
                        if (T0(X12)) {
                            i += ol.M(56.0f);
                            arrayList6.add(w7a.c(X12, hashSet.contains(Long.valueOf(X12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += ol.M(f);
                    arrayList2.add(w7a.b(of6.M0(2131745537, null)));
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
                            TLRPC.User X13 = yg7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                            if (T0(X13)) {
                                i2 += ol.M(f4);
                                arrayList9.add(w7a.c(X13, hashSet.contains(Long.valueOf(X13.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = ol.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        w7a w7aVar = new w7a(7, false);
                        w7aVar.f = upperCase;
                        arrayList2.add(w7aVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new w7a(5, false));
            i2 += ol.M(150.0f);
        }
        int max = Math.max(0, ((int) (ol.q.y * 0.6f)) - i2);
        w7a w7aVar2 = new w7a(-1, false);
        w7aVar2.k = max;
        arrayList2.add(w7aVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            x7a x7aVar2 = this.b2;
            if (size5 > 0) {
                lm7 lm7Var = new lm7(this, (byte) 1);
                g95 g95Var = x7aVar2.w;
                if (g95Var != null) {
                    g95Var.a(of6.M0(2131743271, null), lm7Var);
                }
            } else {
                g95 g95Var2 = x7aVar2.w;
                if (g95Var2 != null) {
                    g95Var2.setRightText(null);
                }
            }
        }
        if (z2 && (x7aVar = this.b2) != null) {
            if (z) {
                x7aVar.E(arrayList, arrayList2);
            } else {
                x7aVar.f();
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
            lc9 lc9Var = this.j1;
            if (i2 >= lc9Var.getChildCount()) {
                break;
            }
            View childAt = lc9Var.getChildAt(i2);
            if ((childAt instanceof o8a) && (S = RecyclerView.S(childAt)) > 0) {
                if (i == -1) {
                    i = S;
                }
                int i4 = S - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.T1;
                    if (i4 < arrayList.size()) {
                        o8a o8aVar = (o8a) childAt;
                        o8aVar.c(((w7a) arrayList.get(i4)).j, z);
                        o8aVar.i(z, 1.0f);
                    }
                }
                i3 = S;
            }
            i2++;
        }
        if (z) {
            this.b2.m(0, i);
            x7a x7aVar = this.b2;
            x7aVar.m(i3, x7aVar.b() - i3);
        }
        U0(z);
    }

    @Override
    public final void dismiss() {
        ol.u1(this.P1.getEditText());
        super.dismiss();
    }
}
