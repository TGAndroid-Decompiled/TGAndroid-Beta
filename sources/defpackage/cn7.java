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
public final class cn7 extends mz0 {
    public static cn7 l2;
    public final an7 O1;
    public final zm7 P1;
    public final tb Q1;
    public final ym7 R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final HashSet U1;
    public final ArrayList V1;
    public final ArrayList W1;
    public final HashMap X1;
    public final ArrayList Y1;
    public final LinkedHashMap Z1;
    public String a2;
    public f9a b2;
    public int c2;
    public int d2;
    public float e2;
    public ji2 f2;
    public final int g2;
    public final bn7 h2;
    public final Boolean i2;
    public final Boolean j2;
    public final k97 k2;

    public cn7(e eVar, int i, Boolean bool, Boolean bool2, bn7 bn7Var) {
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
        this.c2 = pl.M(120.0f);
        this.d2 = -1;
        this.k2 = new k97(this, (byte) 2);
        this.g2 = i;
        this.i2 = bool;
        this.j2 = bool2;
        this.h2 = bn7Var;
        this.k1.setTitle(E0());
        ym7 ym7Var = new ym7(getContext(), this.H0, (byte) 0);
        this.R1 = ym7Var;
        ym7Var.setOnCloseClickListener(new vm7(this, (byte) 0));
        ym7Var.setText(E0());
        ym7Var.setCloseImageVisible(false);
        ym7Var.f.c(false, 0.0f);
        this.f2 = new ji2(this, (byte) 2);
        zm7 zm7Var = new zm7(this, getContext(), this.H0, (byte) 0);
        this.P1 = zm7Var;
        int i2 = lvb.h5;
        jwb.h(i2, this.H0, zm7Var);
        zm7Var.setOnSearchTextChange(new wm7(this, (byte) 0));
        zm7Var.b.s(ag6.M0(2131745508, null), false);
        tb tbVar = new tb((byte) 21, getContext(), this);
        this.Q1 = tbVar;
        ViewGroup viewGroup = this.b;
        int i3 = this.s0;
        viewGroup.addView(ym7Var, 0, j0f.f(-2.0f, -1, 55, i3, 0, i3, 0));
        ViewGroup viewGroup2 = this.b;
        int i4 = this.s0;
        viewGroup2.addView(zm7Var, j0f.f(-2.0f, -1, 55, i4, 0, i4, 0));
        ViewGroup viewGroup3 = this.b;
        int i5 = this.s0;
        viewGroup3.addView(tbVar, j0f.f(1.0f, -1, 55, i5, 0, i5, 0));
        bs0 bs0Var = new bs0(getContext(), this.H0, (td9) null);
        bs0Var.setClickable(true);
        bs0Var.setOrientation(1);
        bs0Var.setPadding(pl.M(10.0f), pl.M(10.0f), pl.M(10.0f), pl.M(10.0f));
        jwb.h(i2, this.H0, bs0Var);
        an7 an7Var = new an7(this, getContext(), this.H0, (byte) 0);
        this.O1 = an7Var;
        an7Var.setOnClickListener(new xm7(this, (byte) 0));
        bs0Var.addView(an7Var, j0f.r(-1, 48, 87));
        ViewGroup viewGroup4 = this.b;
        int i6 = this.s0;
        viewGroup4.addView(bs0Var, j0f.f(-2.0f, -1, 87, i6, 0, i6, 0));
        f9a f9aVar = this.b2;
        td9 td9Var = this.j1;
        f9aVar.n = arrayList;
        f9aVar.f = td9Var;
        int i7 = this.s0;
        td9Var.setPadding(i7, 0, i7, pl.M(60.0f));
        this.j1.j(new hq2(this, (byte) 29));
        this.j1.setOnItemClickListener(new eh(this, i, (byte) 15));
        yd3 yd3Var = new yd3();
        yd3Var.n(350L);
        yd3Var.o(j63.h);
        yd3Var.C = false;
        yd3Var.m = false;
        this.j1.setItemAnimator(yd3Var);
        this.j1.i(new xr(this, (byte) 7));
        zm7Var.setText("");
        zm7Var.d.b(false);
        zm7Var.b(false, hashSet, new vm7(this, (byte) 1), null);
        ym7Var.setText(E0());
        U0(false);
        arrayList2.addAll(ix2.r(this.a).f0);
        hashMap.putAll(ix2.r(this.a).h0);
        arrayList4.addAll(ix2.r(this.a).i0);
        arrayList3.addAll(sw6.d0(this.a).j1);
        if (bool != null && bool.booleanValue()) {
            arrayList3.addAll(sw6.d0(this.a).m1);
        }
        W0(false, true);
        F();
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        f9a f9aVar = new f9a(this.H0, getContext(), true);
        this.b2 = f9aVar;
        f9aVar.s = true;
        return f9aVar;
    }

    @Override
    public final void E() {
        super.E();
        l2 = null;
        pl.r(this.k2);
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
            return ag6.M0(i, null);
        }
        return ag6.M0(2131752066, null);
    }

    @Override
    public final void H0(Canvas canvas, int i) {
        ym7 ym7Var = this.R1;
        ym7Var.setTranslationY(Math.max(i, (((ym7Var.getMeasuredHeight() - pl.m) - pl.M(40.0f)) / 2.0f) + pl.m) + pl.M(8.0f));
        float translationY = ym7Var.getTranslationY() + ym7Var.getMeasuredHeight();
        zm7 zm7Var = this.P1;
        zm7Var.setTranslationY(translationY);
        float translationY2 = zm7Var.getTranslationY() + zm7Var.getMeasuredHeight();
        tb tbVar = this.Q1;
        tbVar.setTranslationY(translationY2);
        int measuredHeight = zm7Var.getMeasuredHeight() + ym7Var.getMeasuredHeight();
        this.j1.setTranslationY((tbVar.getMeasuredHeight() + measuredHeight) - pl.M(8.0f));
    }

    public final boolean T0(TLRPC.User user) {
        if (user == null) {
            return false;
        }
        Boolean bool = this.i2;
        if (bool != null && bjc.v(user) != bool.booleanValue()) {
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
        an7 an7Var = this.O1;
        an7Var.setShowZero(false);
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
                spannableStringBuilder.append((CharSequence) ag6.M0(i, null));
            } else {
                spannableStringBuilder.append((CharSequence) ag6.M0(2131752066, null));
            }
        } else {
            spannableStringBuilder.append((CharSequence) ag6.M0(2131749442, null));
        }
        an7Var.c(hashSet.size(), true);
        an7Var.i(spannableStringBuilder, z, false);
        an7Var.setEnabled(true);
    }

    public final void V0(boolean z, boolean z2) {
        float f;
        int i;
        long j;
        int i2;
        float f2;
        f9a f9aVar;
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
                i2 += pl.M(56.0f);
                arrayList2.add(e9a.c(user, hashSet.contains(Long.valueOf(user.id))));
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
                    TLRPC.User X1 = kh7.s1(this.a).X1(Long.valueOf(((TLRPC.TL_topPeer) obj2).peer.user_id));
                    if (!X1.self && !X1.bot && !bjc.C(X1.id) && !bjc.z(X1) && T0(X1)) {
                        i += pl.M(56.0f);
                        arrayList5.add(e9a.c(X1, hashSet.contains(Long.valueOf(X1.id))));
                    }
                    size2 = i5;
                }
                f = 32.0f;
                if (!arrayList5.isEmpty()) {
                    i += pl.M(32.0f);
                    arrayList2.add(e9a.b(ag6.M0(2131749453, null)));
                    arrayList2.addAll(arrayList5);
                }
            } else {
                f = 32.0f;
                i = 0;
            }
            long e = nic.h(this.a).e();
            Boolean bool = this.i2;
            if (bool != null && bool.booleanValue()) {
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = kh7.s1(this.a).y;
                int size3 = arrayList7.size();
                int i6 = 0;
                while (i6 < size3) {
                    Object obj3 = arrayList7.get(i6);
                    i6++;
                    TLRPC.Dialog dialog = (TLRPC.Dialog) obj3;
                    long j2 = e;
                    if (dialog.id >= 0) {
                        TLRPC.User X12 = kh7.s1(this.a).X1(Long.valueOf(dialog.id));
                        if (T0(X12)) {
                            i += pl.M(56.0f);
                            arrayList6.add(e9a.c(X12, hashSet.contains(Long.valueOf(X12.id))));
                        }
                    }
                    e = j2;
                }
                j = e;
                if (!arrayList6.isEmpty()) {
                    i += pl.M(f);
                    arrayList2.add(e9a.b(ag6.M0(2131745494, null)));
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
                            TLRPC.User X13 = kh7.s1(this.a).X1(Long.valueOf(tL_contact.user_id));
                            if (T0(X13)) {
                                i2 += pl.M(f4);
                                arrayList9.add(e9a.c(X13, hashSet.contains(Long.valueOf(X13.id))));
                            }
                        }
                        f = f2;
                        f3 = f4;
                    }
                    float f5 = f3;
                    float f6 = f;
                    if (!arrayList9.isEmpty()) {
                        int M = pl.M(f6) + i2;
                        String upperCase = str.toUpperCase();
                        e9a e9aVar = new e9a(7, false);
                        e9aVar.f = upperCase;
                        arrayList2.add(e9aVar);
                        arrayList2.addAll(arrayList9);
                        i2 = M;
                    }
                    f = f6;
                    f3 = f5;
                }
            }
        }
        if (arrayList2.isEmpty()) {
            arrayList2.add(new e9a(5, false));
            i2 += pl.M(150.0f);
        }
        int max = Math.max(0, ((int) (pl.q.y * 0.6f)) - i2);
        e9a e9aVar2 = new e9a(-1, false);
        e9aVar2.k = max;
        arrayList2.add(e9aVar2);
        if (hashSet != null) {
            int size5 = hashSet.size();
            f9a f9aVar2 = this.b2;
            if (size5 > 0) {
                xm7 xm7Var = new xm7(this, (byte) 1);
                q95 q95Var = f9aVar2.w;
                if (q95Var != null) {
                    q95Var.a(ag6.M0(2131743226, null), xm7Var);
                }
            } else {
                q95 q95Var2 = f9aVar2.w;
                if (q95Var2 != null) {
                    q95Var2.setRightText(null);
                }
            }
        }
        if (z2 && (f9aVar = this.b2) != null) {
            if (z) {
                f9aVar.E(arrayList, arrayList2);
            } else {
                f9aVar.f();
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
            td9 td9Var = this.j1;
            if (i2 >= td9Var.getChildCount()) {
                break;
            }
            View childAt = td9Var.getChildAt(i2);
            if ((childAt instanceof w9a) && (S = RecyclerView.S(childAt)) > 0) {
                if (i == -1) {
                    i = S;
                }
                int i4 = S - 1;
                if (i4 >= 0) {
                    ArrayList arrayList = this.T1;
                    if (i4 < arrayList.size()) {
                        w9a w9aVar = (w9a) childAt;
                        w9aVar.c(((e9a) arrayList.get(i4)).j, z);
                        w9aVar.i(z, 1.0f);
                    }
                }
                i3 = S;
            }
            i2++;
        }
        if (z) {
            this.b2.m(0, i);
            f9a f9aVar = this.b2;
            f9aVar.m(i3, f9aVar.b() - i3);
        }
        U0(z);
    }

    @Override
    public final void dismiss() {
        pl.v1(this.P1.getEditText());
        super.dismiss();
    }
}
