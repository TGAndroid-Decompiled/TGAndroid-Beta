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
public final class gq7 extends sz0 {
    public static gq7 l2;
    public final dq7 O1;
    public final cq7 P1;
    public final wb Q1;
    public final bq7 R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final HashSet U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashMap X1;
    public final ArrayList Y1;
    public final LinkedHashMap Z1;
    public String a2;
    public jda b2;
    public int c2;
    public int d2;
    public float e2;
    public ej2 f2;
    public final int g2;
    public final fq7 h2;
    public final Boolean i2;
    public final Boolean j2;
    public final ke7 k2;

    public gq7(e eVar, int i, Boolean bool, Boolean bool2, fq7 fq7Var) {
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
        this.k2 = new ke7(this, (byte) 1);
        this.g2 = i;
        this.i2 = bool;
        this.j2 = bool2;
        this.h2 = fq7Var;
        this.k1.setTitle(F0());
        bq7 bq7Var = new bq7(getContext(), this.H0, (byte) 0);
        this.R1 = bq7Var;
        bq7Var.setOnCloseClickListener(new zp7(this, (byte) 0));
        bq7Var.setText(F0());
        bq7Var.setCloseImageVisible(false);
        bq7Var.f.c(false, 0.0f);
        this.f2 = new ej2(this, (byte) 2);
        cq7 cq7Var = new cq7(this, getContext(), this.H0, (byte) 0);
        this.P1 = cq7Var;
        int i2 = p0c.b5;
        r1c.h(i2, this.H0, cq7Var);
        cq7Var.setOnSearchTextChange(new qc7(this, (byte) 2));
        cq7Var.b.s(wi6.M0(2131745426, null), false);
        wb wbVar = new wb((byte) 21, getContext(), this);
        this.Q1 = wbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(bq7Var, 0, o6f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(cq7Var, o6f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(wbVar, o6f.f(1.0f, -1, 55, i5, 0, i5, 0));
        is0 is0Var = new is0(getContext(), this.H0, (bi9) null);
        is0Var.setClickable(true);
        is0Var.setOrientation(1);
        is0Var.setPadding(bm.M(10.0f), bm.M(10.0f), bm.M(10.0f), bm.M(10.0f));
        r1c.h(i2, this.H0, is0Var);
        dq7 dq7Var = new dq7(this, getContext(), this.H0, (byte) 0);
        this.O1 = dq7Var;
        dq7Var.setOnClickListener(new aq7(this, (byte) 0));
        is0Var.addView(dq7Var, o6f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.s0;
        viewGroup4.addView(is0Var, o6f.f(-2.0f, -1, 87, i6, 0, i6, 0));
        jda jdaVar = this.b2;
        bi9 bi9Var = this.j1;
        jdaVar.n = arrayList;
        jdaVar.f = bi9Var;
        int i7 = this.s0;
        bi9Var.setPadding(i7, 0, i7, bm.M(60.0f));
        this.j1.l(new eq7(this, (byte) 0));
        this.j1.setOnItemClickListener(new qh(this, i, (byte) 13));
        qe3 qe3Var = new qe3();
        qe3Var.n(350L);
        qe3Var.o(a73.h);
        qe3Var.C = false;
        qe3Var.m = false;
        this.j1.setItemAnimator(qe3Var);
        this.j1.i(new ks(this, (byte) 9));
        cq7Var.setText("");
        cq7Var.d.b(false);
        cq7Var.b(false, hashSet, new zp7(this, (byte) 1), null);
        bq7Var.setText(F0());
        V0(false);
        arrayList2.addAll(yx2.r(this.a).f0);
        hashMap.putAll(yx2.r(this.a).h0);
        arrayList4.addAll(yx2.r(this.a).i0);
        arrayList3.addAll(uz6.e0(this.a).j1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(uz6.e0(this.a).m1);
        }
        X0(false, true);
        F();
    }

    @Override
    public final ai9 C0(bi9 bi9Var) {
        jda jdaVar = new jda(this.H0, getContext(), true);
        this.b2 = jdaVar;
        jdaVar.s = true;
        return jdaVar;
    }

    @Override
    public final void E() {
        super.E();
        l2 = null;
        bm.r(this.k2);
    }

    @Override
    public final CharSequence F0() {
        int i;
        Boolean bool = this.i2;
        if (bool != null && bool.booleanValue()) {
            if (this.g2 > 1) {
                i = 2131752092;
            } else {
                i = 2131752093;
            }
            return wi6.M0(i, null);
        }
        return wi6.M0(2131752065, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        bq7 bq7Var = this.R1;
        bq7Var.setTranslationY(Math.max(i, (((bq7Var.getMeasuredHeight() - bm.m) - bm.M(40.0f)) / 2.0f) + bm.m) + bm.M(8.0f));
        float translationY = bq7Var.getTranslationY() + bq7Var.getMeasuredHeight();
        cq7 cq7Var = this.P1;
        cq7Var.setTranslationY(translationY);
        float translationY2 = cq7Var.getTranslationY() + cq7Var.getMeasuredHeight();
        wb wbVar = this.Q1;
        wbVar.setTranslationY(translationY2);
        int measuredHeight = cq7Var.getMeasuredHeight() + bq7Var.getMeasuredHeight();
        this.j1.setTranslationY((wbVar.getMeasuredHeight() + measuredHeight) - bm.M(8.0f));
    }

    public final boolean U0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.i2;
        if (bool != null && moc.v(user) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.j2;
        if (bool2 != null && user.premium != bool2.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void V0(boolean z) {
        int i;
        dq7 dq7Var = this.O1;
        dq7Var.setShowZero(false);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        HashSet hashSet = this.U1;
        if (hashSet.size() == 0) {
            spannableStringBuilder.append((CharSequence) "d").setSpan(this.f2, 0, 1, 33);
            Boolean bool = this.i2;
            if (bool != null && bool.booleanValue()) {
                if (this.g2 > 1) {
                    i = 2131752092;
                } else {
                    i = 2131752093;
                }
                spannableStringBuilder.append((CharSequence) wi6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) wi6.M0(2131752065, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) wi6.M0(2131749380, null));
        }
        dq7Var.c(hashSet.size(), true);
        dq7Var.i(spannableStringBuilder, z, false);
        dq7Var.setEnabled(true);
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
        jda jdaVar;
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
                arrayList2.add(ida.c(user, hashSet.contains(Long.valueOf(user.id))));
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
                    TLRPC.User Z1 = pk7.u1(this.a).Z1(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!Z1.self && !Z1.bot && !moc.C(Z1.id) && !moc.z(Z1) && U0(Z1)) {
                        i += bm.M(56.0f);
                        arrayList5.add(ida.c(Z1, hashSet.contains(Long.valueOf(Z1.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += bm.M(32.0f);
                    arrayList2.add(ida.b(wi6.M0(2131749391, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = znc.h(this.a).e();
            Boolean bool = this.i2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = pk7.u1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User Z12 = pk7.u1(this.a).Z1(Long.valueOf(dialog.id));
                        if (U0(Z12)) {
                            i += bm.M(56.0f);
                            arrayList6.add(ida.c(Z12, hashSet.contains(Long.valueOf(Z12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += bm.M(f);
                    arrayList2.add(ida.b(wi6.M0(2131745412, null)));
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
                            TLRPC.User Z13 = pk7.u1(this.a).Z1(Long.valueOf(tL_contact.user_id));
                            if (U0(Z13)) {
                                i2 += bm.M(f4);
                                arrayList9.add(ida.c(Z13, hashSet.contains(Long.valueOf(Z13.id))));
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
                        ida idaVar = new ida(7, false);
                        idaVar.f = upperCase;
                        arrayList2.add(idaVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new ida(5, false));
            i2 += bm.M(150.0f);
        }
        int max = Math.max(0, ((int) (bm.q.y * 0.6f)) - i2);
        ida idaVar2 = new ida(-1, false);
        idaVar2.k = max;
        arrayList2.add(idaVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            jda jdaVar2 = this.b2;
            if (size5 > 0) {
                aq7 aq7Var = new aq7(this, (byte) 1);
                ec5 ec5Var = jdaVar2.w;
                if (ec5Var != null) {
                    ec5Var.a(wi6.M0(2131743107, null), aq7Var);
                }
            } else {
                ec5 ec5Var2 = jdaVar2.w;
                if (ec5Var2 != null) {
                    ec5Var2.setRightText(null);
                }
            }
        }
        if (z2 && (jdaVar = this.b2) != null) {
            if (z) {
                jdaVar.E(arrayList, arrayList2);
            } else {
                jdaVar.f();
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
            bi9 bi9Var = this.j1;
            if (i2 >= bi9Var.getChildCount()) {
                break;
            }
            View childAt = bi9Var.getChildAt(i2);
            if ((childAt instanceof aea) && (U = RecyclerView.U(childAt)) > 0) {
                if (i == -1) {
                    i = U;
                }
                int i4 = U - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.T1;
                    if (i4 < arrayList.size()) {
                        aea aeaVar = (aea) childAt;
                        aeaVar.c(((ida) arrayList.get(i4)).j, z);
                        aeaVar.i(z, 1.0f);
                    }
                }
                i3 = U;
            }
            i2++;
        }
        if (z) {
            this.b2.m(0, i);
            jda jdaVar = this.b2;
            jdaVar.m(i3, jdaVar.b() - i3);
        }
        V0(z);
    }

    @Override
    public final void dismiss() {
        bm.x1(this.P1.getEditText());
        super.dismiss();
    }
}
