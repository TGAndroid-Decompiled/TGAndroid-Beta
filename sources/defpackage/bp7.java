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
public final class bp7 extends wz0 {
    public static bp7 l2;
    public final yo7 O1;
    public final xo7 P1;
    public final wb Q1;
    public final wo7 R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final HashSet U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashMap X1;
    public final ArrayList Y1;
    public final LinkedHashMap Z1;
    public String a2;
    public lba b2;
    public int c2;
    public int d2;
    public float e2;
    public ej2 f2;
    public final int g2;
    public final ap7 h2;
    public final Boolean i2;
    public final Boolean j2;
    public final gd7 k2;

    public bp7(e eVar, int i, Boolean bool, Boolean bool2, ap7 ap7Var) {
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
        this.k2 = new gd7(this, (byte) 1);
        this.g2 = i;
        this.i2 = bool;
        this.j2 = bool2;
        this.h2 = ap7Var;
        this.k1.setTitle(E0());
        wo7 wo7Var = new wo7(getContext(), this.H0, (byte) 0);
        this.R1 = wo7Var;
        wo7Var.setOnCloseClickListener(new uo7(this, (byte) 0));
        wo7Var.setText(E0());
        wo7Var.setCloseImageVisible(false);
        wo7Var.f.c(false, 0.0f);
        this.f2 = new ej2(this, (byte) 2);
        xo7 xo7Var = new xo7(this, getContext(), this.H0, (byte) 0);
        this.P1 = xo7Var;
        int i2 = cyb.b5;
        ezb.h(i2, this.H0, xo7Var);
        xo7Var.setOnSearchTextChange(new lb7(this, (byte) 2));
        xo7Var.b.s(hi6.M0(2131745476, null), false);
        wb wbVar = new wb((byte) 21, getContext(), this);
        this.Q1 = wbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(wo7Var, 0, h3f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(xo7Var, h3f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(wbVar, h3f.f(1.0f, -1, 55, i5, 0, i5, 0));
        ms0 ms0Var = new ms0(getContext(), this.H0, (dg9) null);
        ms0Var.setClickable(true);
        ms0Var.setOrientation(1);
        ms0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        ezb.h(i2, this.H0, ms0Var);
        yo7 yo7Var = new yo7(this, getContext(), this.H0, (byte) 0);
        this.O1 = yo7Var;
        yo7Var.setOnClickListener(new vo7(this, (byte) 0));
        ms0Var.addView(yo7Var, h3f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.s0;
        viewGroup4.addView(ms0Var, h3f.f(-2.0f, -1, 87, i6, 0, i6, 0));
        lba lbaVar = this.b2;
        dg9 dg9Var = this.j1;
        lbaVar.n = arrayList;
        lbaVar.f = dg9Var;
        int i7 = this.s0;
        dg9Var.setPadding(i7, 0, i7, bm.M(60.0f));
        this.j1.k(new zo7(this, (byte) 0));
        this.j1.setOnItemClickListener(new qh(this, i, (byte) 14));
        ve3 ve3Var = new ve3();
        ve3Var.n(350L);
        ve3Var.o(f73.h);
        ve3Var.C = false;
        ve3Var.m = false;
        this.j1.setItemAnimator(ve3Var);
        this.j1.i(new ks(this, (byte) 8));
        xo7Var.setText("");
        xo7Var.d.b(false);
        xo7Var.b(false, hashSet, new uo7(this, (byte) 1), null);
        wo7Var.setText(E0());
        U0(false);
        arrayList2.addAll(by2.r(this.a).f0);
        hashMap.putAll(by2.r(this.a).h0);
        arrayList4.addAll(by2.r(this.a).i0);
        arrayList3.addAll(py6.d0(this.a).j1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(py6.d0(this.a).m1);
        }
        W0(false, true);
        G();
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        lba lbaVar = new lba(this.H0, getContext(), true);
        this.b2 = lbaVar;
        lbaVar.s = true;
        return lbaVar;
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
            return hi6.M0(i, null);
        }
        return hi6.M0(2131752068, null);
    }

    @Override
    public final void F() {
        super.F();
        l2 = null;
        bm.r(this.k2);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        wo7 wo7Var = this.R1;
        wo7Var.setTranslationY(Math.max(i, (((wo7Var.getMeasuredHeight() - bm.m) - bm.M(40.0f)) / 2.0f) + bm.m) + bm.M(8.0f));
        float translationY = wo7Var.getTranslationY() + wo7Var.getMeasuredHeight();
        xo7 xo7Var = this.P1;
        xo7Var.setTranslationY(translationY);
        float translationY2 = xo7Var.getTranslationY() + xo7Var.getMeasuredHeight();
        wb wbVar = this.Q1;
        wbVar.setTranslationY(translationY2);
        int measuredHeight = xo7Var.getMeasuredHeight() + wo7Var.getMeasuredHeight();
        this.j1.setTranslationY((wbVar.getMeasuredHeight() + measuredHeight) - bm.M(8.0f));
    }

    public final boolean T0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.i2;
        if (bool != null && rlc.v(user) != bool.booleanValue()) {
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
        yo7 yo7Var = this.O1;
        yo7Var.setShowZero(false);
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
                spannableStringBuilder.append((CharSequence) hi6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) hi6.M0(2131752068, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) hi6.M0(2131749417, null));
        }
        yo7Var.c(hashSet.size(), true);
        yo7Var.i(spannableStringBuilder, z, false);
        yo7Var.setEnabled(true);
    }

    public final void V0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        lba lbaVar;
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
                arrayList2.add(kba.c(user, hashSet.contains(Long.valueOf(user.id))));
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
                    TLRPC.User X1 = lj7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!X1.self && !X1.bot && !rlc.C(X1.id) && !rlc.z(X1) && T0(X1)) {
                        i += bm.M(56.0f);
                        arrayList5.add(kba.c(X1, hashSet.contains(Long.valueOf(X1.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += bm.M(32.0f);
                    arrayList2.add(kba.b(hi6.M0(2131749428, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = dlc.h(this.a).e();
            Boolean bool = this.i2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = lj7.s1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User X12 = lj7.s1(this.a).X1(Long.valueOf(dialog.id));
                        if (T0(X12)) {
                            i += bm.M(56.0f);
                            arrayList6.add(kba.c(X12, hashSet.contains(Long.valueOf(X12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += bm.M(f);
                    arrayList2.add(kba.b(hi6.M0(2131745462, null)));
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
                            TLRPC.User X13 = lj7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                            if (T0(X13)) {
                                i2 += bm.M(f4);
                                arrayList9.add(kba.c(X13, hashSet.contains(Long.valueOf(X13.id))));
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
                        kba kbaVar = new kba(7, false);
                        kbaVar.f = upperCase;
                        arrayList2.add(kbaVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new kba(5, false));
            i2 += bm.M(150.0f);
        }
        int max = Math.max(0, ((int) (bm.q.y * 0.6f)) - i2);
        kba kbaVar2 = new kba(-1, false);
        kbaVar2.k = max;
        arrayList2.add(kbaVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            lba lbaVar2 = this.b2;
            if (size5 > 0) {
                vo7 vo7Var = new vo7(this, (byte) 1);
                ub5 ub5Var = lbaVar2.w;
                if (ub5Var != null) {
                    ub5Var.a(hi6.M0(2131743188, null), vo7Var);
                }
            } else {
                ub5 ub5Var2 = lbaVar2.w;
                if (ub5Var2 != null) {
                    ub5Var2.setRightText(null);
                }
            }
        }
        if (z2 && (lbaVar = this.b2) != null) {
            if (z) {
                lbaVar.E(arrayList, arrayList2);
            } else {
                lbaVar.f();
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
            dg9 dg9Var = this.j1;
            if (i2 >= dg9Var.getChildCount()) {
                break;
            }
            View childAt = dg9Var.getChildAt(i2);
            if ((childAt instanceof cca) && (T = RecyclerView.T(childAt)) > 0) {
                if (i == -1) {
                    i = T;
                }
                int i4 = T - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.T1;
                    if (i4 < arrayList.size()) {
                        cca ccaVar = (cca) childAt;
                        ccaVar.c(((kba) arrayList.get(i4)).j, z);
                        ccaVar.i(z, 1.0f);
                    }
                }
                i3 = T;
            }
            i2++;
        }
        if (z) {
            this.b2.m(0, i);
            lba lbaVar = this.b2;
            lbaVar.m(i3, lbaVar.b() - i3);
        }
        U0(z);
    }

    @Override
    public final void dismiss() {
        bm.w1(this.P1.getEditText());
        super.dismiss();
    }
}
