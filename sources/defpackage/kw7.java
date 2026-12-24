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
public final class kw7 extends k11 {
    public static kw7 o2;
    public final iw7 R1;
    public final hw7 S1;
    public final wb T1;
    public final gw7 U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashSet X1;
    public final ArrayList Y1;
    public final ArrayList Z1;
    public final HashMap a2;
    public final ArrayList b2;
    public final LinkedHashMap c2;
    public String d2;
    public ala e2;
    public int f2;
    public int g2;
    public float h2;
    public kl2 i2;
    public final int j2;
    public final jw7 k2;
    public final Boolean l2;
    public final Boolean m2;
    public final kk7 n2;

    public kw7(e eVar, int i, Boolean bool, Boolean bool2, jw7 jw7Var) {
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
        this.f2 = cn.M(120.0f);
        this.g2 = -1;
        this.n2 = new kk7(this, (byte) 1);
        this.j2 = i;
        this.l2 = bool;
        this.m2 = bool2;
        this.k2 = jw7Var;
        this.n1.setTitle(F0());
        gw7 gw7Var = new gw7(getContext(), this.K0, (byte) 0);
        this.U1 = gw7Var;
        gw7Var.setOnCloseClickListener(new ew7(this, (byte) 0));
        gw7Var.setText(F0());
        gw7Var.setCloseImageVisible(false);
        gw7Var.f.c(false, 0.0f);
        this.i2 = new kl2(this, (byte) 2);
        hw7 hw7Var = new hw7(this, getContext(), this.K0, (byte) 0);
        this.S1 = hw7Var;
        int i2 = l8c.b5;
        n9c.h(i2, this.K0, hw7Var);
        hw7Var.setOnSearchTextChange(new sj7(this, (byte) 1));
        hw7Var.b.s(xo6.M0(2131745395, null), false);
        wb wbVar = new wb((byte) 21, getContext(), this);
        this.T1 = wbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.v0;
        viewGroup.addView(gw7Var, 0, mgf.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.v0;
        viewGroup2.addView(hw7Var, mgf.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.v0;
        viewGroup3.addView(wbVar, mgf.f(1.0f, -1, 55, i5, 0, i5, 0));
        au0 au0Var = new au0(getContext(), this.K0, (uo9) null);
        au0Var.setClickable(true);
        au0Var.setOrientation(1);
        au0Var.setPadding(cn.M(10.0f), cn.M(10.0f), cn.M(10.0f), cn.M(10.0f));
        n9c.h(i2, this.K0, au0Var);
        iw7 iw7Var = new iw7(this, getContext(), this.K0, (byte) 0);
        this.R1 = iw7Var;
        iw7Var.setOnClickListener(new fw7(this, (byte) 0));
        au0Var.addView(iw7Var, mgf.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.v0;
        viewGroup4.addView(au0Var, mgf.f(-2.0f, -1, 87, i6, 0, i6, 0));
        ala alaVar = this.e2;
        uo9 uo9Var = this.m1;
        alaVar.n = arrayList;
        alaVar.f = uo9Var;
        int i7 = this.v0;
        uo9Var.setPadding(i7, 0, i7, cn.M(60.0f));
        this.m1.l(new lk7(this, (byte) 1));
        this.m1.setOnItemClickListener(new ri(this, i, (byte) 15));
        th3 th3Var = new th3();
        th3Var.n(350L);
        th3Var.o(m93.h);
        th3Var.C = false;
        th3Var.m = false;
        this.m1.setItemAnimator(th3Var);
        this.m1.i(new mt(this, (byte) 9));
        hw7Var.setText("");
        hw7Var.d.b(false);
        hw7Var.b(false, hashSet, new ew7(this, (byte) 1), null);
        gw7Var.setText(F0());
        V0(false);
        arrayList2.addAll(j03.r(this.a).i0);
        hashMap.putAll(j03.r(this.a).k0);
        arrayList4.addAll(j03.r(this.a).l0);
        arrayList3.addAll(x57.e0(this.a).m1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(x57.e0(this.a).p1);
        }
        X0(false, true);
        E();
    }

    @Override
    public final to9 C0(uo9 uo9Var) {
        ala alaVar = new ala(this.K0, getContext(), true);
        this.e2 = alaVar;
        alaVar.s = true;
        return alaVar;
    }

    @Override
    public final void D() {
        super.D();
        o2 = null;
        cn.r(this.n2);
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
            return xo6.M0(i, null);
        }
        return xo6.M0(2131752032, null);
    }

    @Override
    public final void I0(Canvas canvas, int i) {
        gw7 gw7Var = this.U1;
        gw7Var.setTranslationY(Math.max(i, (((gw7Var.getMeasuredHeight() - cn.m) - cn.M(40.0f)) / 2.0f) + cn.m) + cn.M(8.0f));
        float translationY = gw7Var.getTranslationY() + gw7Var.getMeasuredHeight();
        hw7 hw7Var = this.S1;
        hw7Var.setTranslationY(translationY);
        float translationY2 = hw7Var.getTranslationY() + hw7Var.getMeasuredHeight();
        wb wbVar = this.T1;
        wbVar.setTranslationY(translationY2);
        int measuredHeight = hw7Var.getMeasuredHeight() + gw7Var.getMeasuredHeight();
        this.m1.setTranslationY((wbVar.getMeasuredHeight() + measuredHeight) - cn.M(8.0f));
    }

    public final boolean U0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.l2;
        if (bool != null && uwc.v(user) != bool.booleanValue()) {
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
        iw7 iw7Var = this.R1;
        iw7Var.setShowZero(false);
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
                spannableStringBuilder.append((CharSequence) xo6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) xo6.M0(2131752032, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) xo6.M0(2131749347, null));
        }
        iw7Var.c(hashSet.size(), true);
        iw7Var.i(spannableStringBuilder, z, false);
        iw7Var.setEnabled(true);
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
        ala alaVar;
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
                i2 += cn.M(56.0f);
                arrayList2.add(zka.c(user, hashSet.contains(Long.valueOf(user.id))));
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
                    TLRPC.User a2 = pq7.v1(this.a).a2(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!a2.self && !a2.bot && !uwc.C(a2.id) && !uwc.z(a2) && U0(a2)) {
                        i += cn.M(56.0f);
                        arrayList5.add(zka.c(a2, hashSet.contains(Long.valueOf(a2.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += cn.M(32.0f);
                    arrayList2.add(zka.b(xo6.M0(2131749358, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = hwc.h(this.a).e();
            Boolean bool = this.l2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = pq7.v1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User a22 = pq7.v1(this.a).a2(Long.valueOf(dialog.id));
                        if (U0(a22)) {
                            i += cn.M(56.0f);
                            arrayList6.add(zka.c(a22, hashSet.contains(Long.valueOf(a22.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += cn.M(f);
                    arrayList2.add(zka.b(xo6.M0(2131745381, null)));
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
                            TLRPC.User a23 = pq7.v1(this.a).a2(Long.valueOf(tL_contact.user_id));
                            if (U0(a23)) {
                                i2 += cn.M(f4);
                                arrayList9.add(zka.c(a23, hashSet.contains(Long.valueOf(a23.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = cn.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        zka zkaVar = new zka(7, false);
                        zkaVar.f = upperCase;
                        arrayList2.add(zkaVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new zka(5, false));
            i2 += cn.M(150.0f);
        }
        int max = Math.max(0, ((int) (cn.q.y * 0.6f)) - i2);
        zka zkaVar2 = new zka(-1, false);
        zkaVar2.k = max;
        arrayList2.add(zkaVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            ala alaVar2 = this.e2;
            if (size5 > 0) {
                fw7 fw7Var = new fw7(this, (byte) 1);
                vh5 vh5Var = alaVar2.w;
                if (vh5Var != null) {
                    vh5Var.a(xo6.M0(2131743076, null), fw7Var);
                }
            } else {
                vh5 vh5Var2 = alaVar2.w;
                if (vh5Var2 != null) {
                    vh5Var2.setRightText(null);
                }
            }
        }
        if (z2 && (alaVar = this.e2) != null) {
            if (z) {
                alaVar.E(arrayList, arrayList2);
            } else {
                alaVar.f();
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
            uo9 uo9Var = this.m1;
            if (i2 >= uo9Var.getChildCount()) {
                break;
            }
            View childAt = uo9Var.getChildAt(i2);
            if ((childAt instanceof rla) && (U = RecyclerView.U(childAt)) > 0) {
                if (i == -1) {
                    i = U;
                }
                int i4 = U - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.W1;
                    if (i4 < arrayList.size()) {
                        rla rlaVar = (rla) childAt;
                        rlaVar.c(((zka) arrayList.get(i4)).j, z);
                        rlaVar.i(z, 1.0f);
                    }
                }
                i3 = U;
            }
            i2++;
        }
        if (z) {
            this.e2.m(0, i);
            ala alaVar = this.e2;
            alaVar.m(i3, alaVar.b() - i3);
        }
        V0(z);
    }

    @Override
    public final void dismiss() {
        cn.x1(this.S1.getEditText());
        super.dismiss();
    }
}
