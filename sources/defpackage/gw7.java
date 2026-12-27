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
public final class gw7 extends e11 {
    public static gw7 o2;
    public final ew7 R1;
    public final dw7 S1;
    public final wb T1;
    public final cw7 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashMap a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public String d2;
    public ska e2;
    public int f2;
    public int g2;
    public float h2;
    public bl2 i2;
    public final int j2;
    public final fw7 k2;
    public final Boolean l2;
    public final Boolean m2;
    public final ak7 n2;

    public gw7(e eVar, int i, Boolean bool, Boolean bool2, fw7 fw7Var) {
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
        this.f2 = an.M(120.0f);
        this.g2 = -1;
        this.n2 = new ak7(this, (byte) 1);
        this.j2 = i;
        this.l2 = bool;
        this.m2 = bool2;
        this.k2 = fw7Var;
        this.n1.setTitle(F0());
        cw7 cw7Var = new cw7(getContext(), this.K0, (byte) 0);
        this.U1 = cw7Var;
        cw7Var.setOnCloseClickListener(new aw7(this, (byte) 0));
        cw7Var.setText(F0());
        cw7Var.setCloseImageVisible(false);
        cw7Var.f.c(false, 0.0f);
        this.i2 = new bl2(this, (byte) 2);
        dw7 dw7Var = new dw7(this, getContext(), this.K0, (byte) 0);
        this.S1 = dw7Var;
        int i2 = ord.b5;
        qsd.h(i2, this.K0, dw7Var);
        dw7Var.setOnSearchTextChange(new gi7(this, (byte) 2));
        dw7Var.b.s(qo6.M0(2131745398, null), false);
        wb wbVar = new wb((byte) 21, getContext(), this);
        this.T1 = wbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(cw7Var, 0, tzg.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(dw7Var, tzg.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(wbVar, tzg.f(1.0f, -1, 55, i5, 0, i5, 0));
        vt0 vt0Var = new vt0(getContext(), this.K0, (oo9) null);
        vt0Var.setClickable(true);
        vt0Var.setOrientation(1);
        vt0Var.setPadding(an.M(10.0f), an.M(10.0f), an.M(10.0f), an.M(10.0f));
        qsd.h(i2, this.K0, vt0Var);
        ew7 ew7Var = new ew7(this, getContext(), this.K0, (byte) 0);
        this.R1 = ew7Var;
        ew7Var.setOnClickListener(new bw7(this, (byte) 0));
        vt0Var.addView(ew7Var, tzg.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.v0;
        viewGroup4.addView(vt0Var, tzg.f(-2.0f, -1, 87, i6, 0, i6, 0));
        ska skaVar = this.e2;
        oo9 oo9Var = this.m1;
        skaVar.n = arrayList;
        skaVar.f = oo9Var;
        int i7 = this.v0;
        oo9Var.setPadding(i7, 0, i7, an.M(60.0f));
        this.m1.l(new bk7(this, (byte) 1));
        this.m1.setOnItemClickListener(new qi(this, i, (byte) 15));
        lh3 lh3Var = new lh3();
        lh3Var.n(350L);
        lh3Var.o(d93.h);
        lh3Var.C = false;
        lh3Var.m = false;
        this.m1.setItemAnimator(lh3Var);
        this.m1.i(new kt(this, (byte) 11));
        dw7Var.setText("");
        dw7Var.d.b(false);
        dw7Var.b(false, hashSet, new aw7(this, (byte) 1), null);
        cw7Var.setText(F0());
        V0(false);
        arrayList2.addAll(b03.r(this.a).i0);
        hashMap.putAll(b03.r(this.a).k0);
        arrayList4.addAll(b03.r(this.a).l0);
        arrayList3.addAll(q57.e0(this.a).m1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(q57.e0(this.a).p1);
        }
        X0(false, true);
        D();
    }

    @Override
    public final void C() {
        super.C();
        o2 = null;
        an.r(this.n2);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        ska skaVar = new ska(this.K0, getContext(), true);
        this.e2 = skaVar;
        skaVar.s = true;
        return skaVar;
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
            return qo6.M0(i, null);
        }
        return qo6.M0(2131752032, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        cw7 cw7Var = this.U1;
        cw7Var.setTranslationY(Math.max(i, (((cw7Var.getMeasuredHeight() - an.m) - an.M(40.0f)) / 2.0f) + an.m) + an.M(8.0f));
        float translationY = cw7Var.getTranslationY() + cw7Var.getMeasuredHeight();
        dw7 dw7Var = this.S1;
        dw7Var.setTranslationY(translationY);
        float translationY2 = dw7Var.getTranslationY() + dw7Var.getMeasuredHeight();
        wb wbVar = this.T1;
        wbVar.setTranslationY(translationY2);
        int measuredHeight = dw7Var.getMeasuredHeight() + cw7Var.getMeasuredHeight();
        this.m1.setTranslationY((wbVar.getMeasuredHeight() + measuredHeight) - an.M(8.0f));
    }

    public final boolean U0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.l2;
        if (bool != null && zfe.v(user) != bool.booleanValue()) {
            return false;
        }
        Boolean bool2 = this.m2;
        if (bool2 != null && user.premium != bool2.booleanValue()) {
            return false;
        }
        return true;
    }

    public final void V0(boolean z) {
        int i;
        ew7 ew7Var = this.R1;
        ew7Var.setShowZero(false);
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
                spannableStringBuilder.append((CharSequence) qo6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) qo6.M0(2131752032, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) qo6.M0(2131749350, null));
        }
        ew7Var.c(hashSet.size(), true);
        ew7Var.i(spannableStringBuilder, z, false);
        ew7Var.setEnabled(true);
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
        ska skaVar;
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
                TLRPC.User user = (TLRPC.User) obj;
                i2 += an.M(56.0f);
                arrayList2.add(rka.c(user, hashSet.contains(Long.valueOf(user.id))));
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
                    TLRPC.User b2 = kq7.w1(this.a).b2(Long.valueOf(((t9c) obj2).peer.user_id));
                    if (!b2.self && !b2.bot && !zfe.C(b2.id) && !zfe.z(b2) && U0(b2)) {
                        i += an.M(56.0f);
                        arrayList5.add(rka.c(b2, hashSet.contains(Long.valueOf(b2.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += an.M(32.0f);
                    arrayList2.add(rka.b(qo6.M0(2131749361, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = mfe.h(this.a).e();
            Boolean bool = this.l2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = kq7.w1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User b22 = kq7.w1(this.a).b2(Long.valueOf(dialog.id));
                        if (U0(b22)) {
                            i += an.M(56.0f);
                            arrayList6.add(rka.c(b22, hashSet.contains(Long.valueOf(b22.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += an.M(f);
                    arrayList2.add(rka.b(qo6.M0(2131745384, null)));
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
                List<TLRPC.TL_contact> list = (List) this.a2.get(str);
                if (list != null) {
                    for (TLRPC.TL_contact tL_contact : list) {
                        float f4 = f3;
                        if (tL_contact.user_id == j) {
                            f2 = f;
                        } else {
                            f2 = f;
                            TLRPC.User b23 = kq7.w1(this.a).b2(Long.valueOf(tL_contact.user_id));
                            if (U0(b23)) {
                                i2 += an.M(f4);
                                arrayList9.add(rka.c(b23, hashSet.contains(Long.valueOf(b23.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = an.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        rka rkaVar = new rka(7, false);
                        rkaVar.f = upperCase;
                        arrayList2.add(rkaVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new rka(5, false));
            i2 += an.M(150.0f);
        }
        int max = Math.max(0, ((int) (an.q.y * 0.6f)) - i2);
        rka rkaVar2 = new rka(-1, false);
        rkaVar2.k = max;
        arrayList2.add(rkaVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            ska skaVar2 = this.e2;
            if (size5 > 0) {
                bw7 bw7Var = new bw7(this, (byte) 1);
                mh5 mh5Var = skaVar2.w;
                if (mh5Var != null) {
                    mh5Var.a(qo6.M0(2131743079, null), bw7Var);
                }
            } else {
                mh5 mh5Var2 = skaVar2.w;
                if (mh5Var2 != null) {
                    mh5Var2.setRightText(null);
                }
            }
        }
        if (z2 && (skaVar = this.e2) != null) {
            if (z) {
                skaVar.E(arrayList, arrayList2);
            } else {
                skaVar.f();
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
            oo9 oo9Var = this.m1;
            if (i2 >= oo9Var.getChildCount()) {
                break;
            }
            View childAt = oo9Var.getChildAt(i2);
            if ((childAt instanceof jla) && (U = RecyclerView.U(childAt)) > 0) {
                if (i == -1) {
                    i = U;
                }
                int i4 = U - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.W1;
                    if (i4 < arrayList.size()) {
                        jla jlaVar = (jla) childAt;
                        jlaVar.c(((rka) arrayList.get(i4)).j, z);
                        jlaVar.i(z, 1.0f);
                    }
                }
                i3 = U;
            }
            i2++;
        }
        if (z) {
            this.e2.m(0, i);
            ska skaVar = this.e2;
            skaVar.m(i3, skaVar.b() - i3);
        }
        V0(z);
    }

    @Override
    public final void dismiss() {
        an.x1(this.S1.getEditText());
        super.dismiss();
    }
}
