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
public final class ep7 extends wz0 {
    public static ep7 l2;
    public final bp7 O1;
    public final ap7 P1;
    public final wb Q1;
    public final zo7 R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final HashSet U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashMap X1;
    public final ArrayList Y1;
    public final LinkedHashMap Z1;
    public String a2;
    public oba b2;
    public int c2;
    public int d2;
    public float e2;
    public ej2 f2;
    public final int g2;
    public final dp7 h2;
    public final Boolean i2;
    public final Boolean j2;
    public final jd7 k2;

    public ep7(e eVar, int i, Boolean bool, Boolean bool2, dp7 dp7Var) {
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
        this.c2 = bm.M(120.0f);
        this.d2 = -1;
        this.k2 = new jd7(this, (byte) 1);
        this.g2 = i;
        this.i2 = bool;
        this.j2 = bool2;
        this.h2 = dp7Var;
        this.k1.setTitle(E0());
        zo7 zo7Var = new zo7(getContext(), this.H0, (byte) 0);
        this.R1 = zo7Var;
        zo7Var.setOnCloseClickListener(new xo7(this, (byte) 0));
        zo7Var.setText(E0());
        zo7Var.setCloseImageVisible(false);
        zo7Var.f.c(false, 0.0f);
        this.f2 = new ej2(this, (byte) 2);
        ap7 ap7Var = new ap7(this, getContext(), this.H0, (byte) 0);
        this.P1 = ap7Var;
        int i2 = gyb.b5;
        izb.h(i2, this.H0, ap7Var);
        ap7Var.setOnSearchTextChange(new ob7(this, (byte) 2));
        ap7Var.b.s(ki6.M0(2131745476, null), false);
        wb wbVar = new wb((byte) 21, getContext(), this);
        this.Q1 = wbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(zo7Var, 0, l3f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(ap7Var, l3f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(wbVar, l3f.f(1.0f, -1, 55, i5, 0, i5, 0));
        ms0 ms0Var = new ms0(getContext(), this.H0, (gg9) null);
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        izb.h(i2, this.H0, ms0Var);
        bp7 bp7Var = new bp7(this, getContext(), this.H0, (byte) 0);
        this.O1 = bp7Var;
        bp7Var.setOnClickListener(new yo7(this, (byte) 0));
        ms0Var.addView(bp7Var, l3f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.s0;
        viewGroup4.addView(ms0Var, l3f.f(-2.0f, -1, 87, i6, 0, i6, 0));
        oba obaVar = this.b2;
        gg9 gg9Var = this.j1;
        obaVar.n = arrayList;
        obaVar.f = gg9Var;
        int i7 = this.s0;
        gg9Var.setPadding(i7, 0, i7, bm.M(60.0f));
        this.j1.k(new cp7(this, (byte) 0));
        this.j1.setOnItemClickListener(new qh(this, i, (byte) 14));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        this.j1.i(new ks(this, (byte) 8));
        ap7Var.setText("");
        ap7Var.d.b(false);
        ap7Var.b(false, hashSet, new xo7(this, (byte) 1), null);
        zo7Var.setText(E0());
        U0(false);
        arrayList2.addAll(by2.r(this.a).f0);
        hashMap.putAll(by2.r(this.a).h0);
        arrayList4.addAll(by2.r(this.a).i0);
        arrayList3.addAll(sy6.d0(this.a).j1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(sy6.d0(this.a).m1);
        }
        W0(false, true);
        G();
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        oba obaVar = new oba(this.H0, getContext(), true);
        this.b2 = obaVar;
        obaVar.s = true;
        return obaVar;
    }

    @Override
    public final CharSequence E0() {
        int i;
        Boolean bool = this.i2;
        if (bool != null && bool.booleanValue()) {
            if (this.g2 > 1) {
                i = 2131752095;
            } else {
                i = 2131752096;
            }
            return ki6.M0(i, null);
        }
        return ki6.M0(2131752068, null);
    }

    @Override
    public final void F() {
        super.F();
        l2 = null;
        bm.r(this.k2);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        zo7 zo7Var = this.R1;
        zo7Var.setTranslationY(Math.max(i, (((zo7Var.getMeasuredHeight() - bm.m) - bm.M(40.0f)) / 2.0f) + bm.m) + bm.M(8.0f));
        float translationY = zo7Var.getTranslationY() + zo7Var.getMeasuredHeight();
        ap7 ap7Var = this.P1;
        ap7Var.setTranslationY(translationY);
        float translationY2 = ap7Var.getTranslationY() + ap7Var.getMeasuredHeight();
        wb wbVar = this.Q1;
        wbVar.setTranslationY(translationY2);
        int measuredHeight = ap7Var.getMeasuredHeight() + zo7Var.getMeasuredHeight();
        this.j1.setTranslationY((wbVar.getMeasuredHeight() + measuredHeight) - bm.M(8.0f));
    }

    public final boolean T0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.i2;
        if (bool != null && wlc.v(user) != bool.booleanValue()) {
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
        bp7 bp7Var = this.O1;
        bp7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.U1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.f2, 0, 1, 33);
            Boolean bool = this.i2;
            if (bool != null && bool.booleanValue()) {
                if (this.g2 > 1) {
                    i = 2131752095;
                } else {
                    i = 2131752096;
                }
                spannableStringBuilder.append((CharSequence) ki6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) ki6.M0(2131752068, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) ki6.M0(2131749417, null));
        }
        bp7Var.c(hashSet.size(), true);
        bp7Var.i(spannableStringBuilder, z, false);
        bp7Var.setEnabled(true);
    }

    public final void V0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        oba obaVar;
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
                i2 += bm.M(56.0f);
                arrayList2.add(nba.c(user, hashSet.contains(Long.valueOf(user.id))));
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
                    TLRPC.User X1 = oj7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!X1.self && !X1.bot && !wlc.C(X1.id) && !wlc.z(X1) && T0(X1)) {
                        i += bm.M(56.0f);
                        arrayList5.add(nba.c(X1, hashSet.contains(Long.valueOf(X1.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += bm.M(32.0f);
                    arrayList2.add(nba.b(ki6.M0(2131749428, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = ilc.h(this.a).e();
            Boolean bool = this.i2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = oj7.s1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User X12 = oj7.s1(this.a).X1(Long.valueOf(dialog.id));
                        if (T0(X12)) {
                            i += bm.M(56.0f);
                            arrayList6.add(nba.c(X12, hashSet.contains(Long.valueOf(X12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += bm.M(f);
                    arrayList2.add(nba.b(ki6.M0(2131745462, null)));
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
                            TLRPC.User X13 = oj7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                            if (T0(X13)) {
                                i2 += bm.M(f4);
                                arrayList9.add(nba.c(X13, hashSet.contains(Long.valueOf(X13.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = bm.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        nba nbaVar = new nba(7, false);
                        nbaVar.f = upperCase;
                        arrayList2.add(nbaVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new nba(5, false));
            i2 += bm.M(150.0f);
        }
        int max = Math.max(0, ((int) (bm.q.y * 0.6f)) - i2);
        nba nbaVar2 = new nba(-1, false);
        nbaVar2.k = max;
        arrayList2.add(nbaVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            oba obaVar2 = this.b2;
            if (size5 > 0) {
                yo7 yo7Var = new yo7(this, (byte) 1);
                yb5 yb5Var = obaVar2.w;
                if (yb5Var != null) {
                    yb5Var.a(ki6.M0(2131743188, null), yo7Var);
                }
            } else {
                yb5 yb5Var2 = obaVar2.w;
                if (yb5Var2 != null) {
                    yb5Var2.setRightText(null);
                }
            }
        }
        if (z2 && (obaVar = this.b2) != null) {
            if (z) {
                obaVar.E(arrayList, arrayList2);
            } else {
                obaVar.f();
            }
        }
    }

    @Override
    public final void W(Configuration configuration) {
        V0(false, true);
    }

    public final void W0(boolean z, boolean z2) {
        int T;
        V0(z, z2);
        int i = -1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            gg9 gg9Var = this.j1;
            if (i2 >= gg9Var.getChildCount()) {
                break;
            }
            View childAt = gg9Var.getChildAt(i2);
            if ((childAt instanceof fca) && (T = RecyclerView.T(childAt)) > 0) {
                if (i == -1) {
                    i = T;
                }
                int i4 = T - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.T1;
                    if (i4 < arrayList.size()) {
                        fca fcaVar = (fca) childAt;
                        fcaVar.c(((nba) arrayList.get(i4)).j, z);
                        fcaVar.i(z, 1.0f);
                    }
                }
                i3 = T;
            }
            i2++;
        }
        if (z) {
            this.b2.m(0, i);
            oba obaVar = this.b2;
            obaVar.m(i3, obaVar.b() - i3);
        }
        U0(z);
    }

    @Override
    public final void dismiss() {
        bm.w1(this.P1.getEditText());
        super.dismiss();
    }
}
