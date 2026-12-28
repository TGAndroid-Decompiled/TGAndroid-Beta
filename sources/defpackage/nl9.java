package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
public final class nl9 extends d01 {
    public static final int i2 = 0;
    public final String R1;
    public final ml9 S1;
    public final HorizontalScrollView T1;
    public final uk9 U1;
    public final uk9 V1;
    public final uk9 W1;
    public final uk9 X1;
    public final m1b Y1;
    public boolean Z1;
    public sza a2;
    public lza b2;
    public z72 c2;
    public qp1 d2;
    public final HashSet e2;
    public boolean f2;
    public xb g2;
    public boolean h2;

    public nl9(final Context context, String str, final ml9 ml9Var) {
        super(2, (wie) null, context, false);
        this.e2 = new HashSet();
        this.D1 = nm.M(12.0f);
        D();
        this.R1 = str;
        this.S1 = ml9Var;
        this.n1.setTitle(F0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(nm.M(11.0f), nm.M(6.0f), nm.M(11.0f), nm.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.T1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        uk9 uk9Var = new uk9(context, this.K0);
        this.U1 = uk9Var;
        uk9Var.setSorting(ml9Var.d.r);
        linearLayout.addView(uk9Var, nqh.t(-2, -2, 16, 0, 0, 6, 0));
        uk9Var.setOnClickListener(new zx8(this, ml9Var, (byte) 7));
        uk9 uk9Var2 = new uk9(context, this.K0);
        this.V1 = uk9Var2;
        uk9Var2.setValue(ki6.M0(2131750267, null));
        linearLayout.addView(uk9Var2, nqh.t(-2, -2, 16, 0, 0, 6, 0));
        uk9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final nl9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final ml9 ml9Var2 = ml9Var;
                nl9 nl9Var = this.b;
                switch (b) {
                    case 0:
                        dl9 dl9Var = ml9Var2.d;
                        if (!dl9Var.h.isEmpty()) {
                            final g16 g16Var = new g16(nl9Var.c, nl9Var.K0, nl9Var.V1, false, true, false);
                            g16Var.t = false;
                            g16Var.q0 = true;
                            g16Var.d0(0.0f, nm.M(-8.0f));
                            g16Var.i0 = true;
                            g16Var.p = new dp1(g16Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(dl9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ml9 ml9Var3 = ml9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj).document.id));
                                            Integer num2 = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj).backdrop_id));
                                            Integer num4 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj).document.id));
                                            Integer num6 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i = nl9Var.a;
                            w7f w7fVar = new w7f() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i3;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    ml9 ml9Var3 = ml9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            o4f o4fVar = (o4f) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            dl9 dl9Var2 = ml9Var3.d;
                                            boolean isEmpty = dl9Var2.l.isEmpty();
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj3 = arrayList2.get(i4);
                                                i4++;
                                                tpc tpcVar = (tpc) obj3;
                                                boolean contains = dl9Var2.l.contains(Long.valueOf(tpcVar.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || tpcVar.name.toLowerCase().startsWith(lowerCase) || tpcVar.name.toLowerCase().startsWith(N3) || g59.s(" ", lowerCase, tpcVar.name.toLowerCase()) || tpcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) dl9Var2.o.get(Long.valueOf(tpcVar.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = xk9.b;
                                                    d3f M = d3f.M(xk9.class);
                                                    M.H = tpcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = ki6.M0(2131749876, null);
                                                int i6 = sk9.b;
                                                d3f M2 = d3f.M(sk9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            o4f o4fVar2 = (o4f) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            dl9 dl9Var3 = ml9Var3.d;
                                            boolean isEmpty2 = dl9Var3.m.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList2.get(i7);
                                                i7++;
                                                rpc rpcVar = (rpc) obj4;
                                                boolean contains2 = dl9Var3.m.contains(Integer.valueOf(rpcVar.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || rpcVar.name.toLowerCase().startsWith(lowerCase2) || rpcVar.name.toLowerCase().startsWith(N32) || g59.s(" ", lowerCase2, rpcVar.name.toLowerCase()) || rpcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) dl9Var3.p.get(Integer.valueOf(rpcVar.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = pk9.b;
                                                    d3f M3 = d3f.M(pk9.class);
                                                    M3.H = rpcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ki6.M0(2131749882, null);
                                                int i9 = sk9.b;
                                                d3f M4 = d3f.M(sk9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            o4f o4fVar3 = (o4f) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            dl9 dl9Var4 = ml9Var3.d;
                                            boolean isEmpty3 = dl9Var4.n.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList2.get(i10);
                                                i10++;
                                                xpc xpcVar = (xpc) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = dl9Var4.n.contains(Long.valueOf(xpcVar.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || xpcVar.name.toLowerCase().startsWith(lowerCase3) || xpcVar.name.toLowerCase().startsWith(N33) || g59.s(" ", lowerCase3, xpcVar.name.toLowerCase()) || xpcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) dl9Var4.q.get(Long.valueOf(xpcVar.document.id));
                                                    if (num3 == null) {
                                                        i3 = z4;
                                                    } else {
                                                        i3 = num3.intValue();
                                                    }
                                                    int i11 = al9.b;
                                                    d3f M5 = d3f.M(al9.class);
                                                    M5.H = xpcVar;
                                                    M5.m = lowerCase3;
                                                    M5.A = i3;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ki6.M0(2131749874, null);
                                                int i12 = sk9.b;
                                                d3f M6 = d3f.M(sk9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            b8f b8fVar = new b8f() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i3 = 0;
                                    g16 g16Var2 = g16Var;
                                    ml9 ml9Var3 = ml9Var2;
                                    d3f d3fVar = (d3f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((tpc) d3fVar.H).document.id;
                                            boolean contains = ml9Var3.d.l.contains(Long.valueOf(j));
                                            dl9 dl9Var2 = ml9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = dl9Var2.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = dl9Var2.h;
                                                    int size = arrayList2.size();
                                                    while (i3 < size) {
                                                        Object obj3 = arrayList2.get(i3);
                                                        i3++;
                                                        long j2 = ((tpc) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                dl9Var2.l.remove(Long.valueOf(j));
                                            }
                                            dl9Var2.r();
                                            g16Var2.v();
                                            return;
                                        case 1:
                                            int i4 = ((rpc) d3fVar.H).backdrop_id;
                                            boolean contains2 = ml9Var3.d.m.contains(Integer.valueOf(i4));
                                            dl9 dl9Var3 = ml9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = dl9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = dl9Var3.i;
                                                    int size2 = arrayList3.size();
                                                    while (i3 < size2) {
                                                        Object obj4 = arrayList3.get(i3);
                                                        i3++;
                                                        int i5 = ((rpc) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            } else {
                                                dl9Var3.m.remove(Integer.valueOf(i4));
                                            }
                                            dl9Var3.r();
                                            g16Var2.v();
                                            return;
                                        default:
                                            long j3 = ((xpc) d3fVar.H).document.id;
                                            boolean contains3 = ml9Var3.d.n.contains(Long.valueOf(j3));
                                            dl9 dl9Var4 = ml9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = dl9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = dl9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i3 < size3) {
                                                        Object obj5 = arrayList4.get(i3);
                                                        i3++;
                                                        long j4 = ((xpc) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                dl9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            dl9Var4.r();
                                            g16Var2.v();
                                            return;
                                    }
                                }
                            };
                            wie wieVar = nl9Var.K0;
                            Context context2 = context;
                            i64 i64Var = new i64(context2, i, 0, false, w7fVar, b8fVar, null, wieVar, (byte) 2);
                            i64Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            cke.s(imageView, aje.z8, nl9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, nqh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            nx3 nx3Var = new nx3(context2, nl9Var.K0);
                            nx3Var.setTextSize(1, 16.0f);
                            nx3Var.setInputType(573441);
                            nx3Var.setRawInputType(573441);
                            cke.D(nx3Var, aje.u6, nl9Var.K0);
                            cke.l(nx3Var, 30, aje.A6, nl9Var.K0);
                            nx3Var.setCursorSize(nm.M(19.0f));
                            nx3Var.setCursorWidth(1.5f);
                            nx3Var.setHint(ki6.M0(2131749875, null));
                            cke.X(nx3Var, aje.y8, nl9Var.K0);
                            nx3Var.setBackground(null);
                            frameLayout.addView(nx3Var, nqh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            nx3Var.addTextChangedListener(new q00(strArr, i64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                g16Var.r(frameLayout, nqh.o(-1, 44));
                                g16Var.k();
                            }
                            if (!dl9Var.l.isEmpty()) {
                                g16Var.b(2131232372, ki6.M0(2131745226, null), new hl9(ml9Var2, (byte) 0), false);
                            }
                            g16Var.q(i64Var);
                            g16Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        dl9 dl9Var2 = ml9Var2.d;
                        if (!dl9Var2.i.isEmpty()) {
                            final g16 g16Var2 = new g16(nl9Var.c, nl9Var.K0, nl9Var.W1, false, true, false);
                            g16Var2.t = false;
                            g16Var2.q0 = true;
                            g16Var2.d0(0.0f, nm.M(-8.0f));
                            g16Var2.i0 = true;
                            g16Var2.p = new dp1(g16Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(dl9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ml9 ml9Var3 = ml9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj).document.id));
                                            Integer num2 = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj).backdrop_id));
                                            Integer num4 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj).document.id));
                                            Integer num6 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i3 = nl9Var.a;
                            w7f w7fVar2 = new w7f() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    ml9 ml9Var3 = ml9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            o4f o4fVar = (o4f) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            dl9 dl9Var22 = ml9Var3.d;
                                            boolean isEmpty = dl9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj3 = arrayList22.get(i4);
                                                i4++;
                                                tpc tpcVar = (tpc) obj3;
                                                boolean contains = dl9Var22.l.contains(Long.valueOf(tpcVar.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || tpcVar.name.toLowerCase().startsWith(lowerCase) || tpcVar.name.toLowerCase().startsWith(N3) || g59.s(" ", lowerCase, tpcVar.name.toLowerCase()) || tpcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) dl9Var22.o.get(Long.valueOf(tpcVar.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = xk9.b;
                                                    d3f M = d3f.M(xk9.class);
                                                    M.H = tpcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList3.add(M);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = ki6.M0(2131749876, null);
                                                int i6 = sk9.b;
                                                d3f M2 = d3f.M(sk9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            o4f o4fVar2 = (o4f) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            dl9 dl9Var3 = ml9Var3.d;
                                            boolean isEmpty2 = dl9Var3.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                rpc rpcVar = (rpc) obj4;
                                                boolean contains2 = dl9Var3.m.contains(Integer.valueOf(rpcVar.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || rpcVar.name.toLowerCase().startsWith(lowerCase2) || rpcVar.name.toLowerCase().startsWith(N32) || g59.s(" ", lowerCase2, rpcVar.name.toLowerCase()) || rpcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) dl9Var3.p.get(Integer.valueOf(rpcVar.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = pk9.b;
                                                    d3f M3 = d3f.M(pk9.class);
                                                    M3.H = rpcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ki6.M0(2131749882, null);
                                                int i9 = sk9.b;
                                                d3f M4 = d3f.M(sk9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            o4f o4fVar3 = (o4f) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            dl9 dl9Var4 = ml9Var3.d;
                                            boolean isEmpty3 = dl9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                xpc xpcVar = (xpc) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = dl9Var4.n.contains(Long.valueOf(xpcVar.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || xpcVar.name.toLowerCase().startsWith(lowerCase3) || xpcVar.name.toLowerCase().startsWith(N33) || g59.s(" ", lowerCase3, xpcVar.name.toLowerCase()) || xpcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) dl9Var4.q.get(Long.valueOf(xpcVar.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = al9.b;
                                                    d3f M5 = d3f.M(al9.class);
                                                    M5.H = xpcVar;
                                                    M5.m = lowerCase3;
                                                    M5.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ki6.M0(2131749874, null);
                                                int i12 = sk9.b;
                                                d3f M6 = d3f.M(sk9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            b8f b8fVar2 = new b8f() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    g16 g16Var22 = g16Var2;
                                    ml9 ml9Var3 = ml9Var2;
                                    d3f d3fVar = (d3f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((tpc) d3fVar.H).document.id;
                                            boolean contains = ml9Var3.d.l.contains(Long.valueOf(j));
                                            dl9 dl9Var22 = ml9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = dl9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = dl9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((tpc) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                dl9Var22.l.remove(Long.valueOf(j));
                                            }
                                            dl9Var22.r();
                                            g16Var22.v();
                                            return;
                                        case 1:
                                            int i4 = ((rpc) d3fVar.H).backdrop_id;
                                            boolean contains2 = ml9Var3.d.m.contains(Integer.valueOf(i4));
                                            dl9 dl9Var3 = ml9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = dl9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = dl9Var3.i;
                                                    int size2 = arrayList3.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList3.get(i32);
                                                        i32++;
                                                        int i5 = ((rpc) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            } else {
                                                dl9Var3.m.remove(Integer.valueOf(i4));
                                            }
                                            dl9Var3.r();
                                            g16Var22.v();
                                            return;
                                        default:
                                            long j3 = ((xpc) d3fVar.H).document.id;
                                            boolean contains3 = ml9Var3.d.n.contains(Long.valueOf(j3));
                                            dl9 dl9Var4 = ml9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = dl9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = dl9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((xpc) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                dl9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            dl9Var4.r();
                                            g16Var22.v();
                                            return;
                                    }
                                }
                            };
                            wie wieVar2 = nl9Var.K0;
                            Context context3 = context;
                            i64 i64Var2 = new i64(context3, i3, 0, false, w7fVar2, b8fVar2, null, wieVar2, (byte) 3);
                            i64Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            cke.s(imageView2, aje.z8, nl9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, nqh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            nx3 nx3Var2 = new nx3(context3, nl9Var.K0);
                            nx3Var2.setTextSize(1, 16.0f);
                            nx3Var2.setInputType(573441);
                            nx3Var2.setRawInputType(573441);
                            cke.D(nx3Var2, aje.u6, nl9Var.K0);
                            cke.l(nx3Var2, 30, aje.A6, nl9Var.K0);
                            nx3Var2.setCursorSize(nm.M(19.0f));
                            nx3Var2.setCursorWidth(1.5f);
                            nx3Var2.setHint(ki6.M0(2131749875, null));
                            cke.X(nx3Var2, aje.y8, nl9Var.K0);
                            nx3Var2.setBackground(null);
                            frameLayout2.addView(nx3Var2, nqh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            nx3Var2.addTextChangedListener(new q00(strArr2, i64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                g16Var2.r(frameLayout2, nqh.o(-1, 44));
                                g16Var2.k();
                            }
                            if (!dl9Var2.m.isEmpty()) {
                                g16Var2.b(2131232372, ki6.M0(2131745226, null), new hl9(ml9Var2, (byte) 1), false);
                            }
                            g16Var2.q(i64Var2);
                            g16Var2.c0();
                            return;
                        }
                        return;
                    default:
                        dl9 dl9Var3 = ml9Var2.d;
                        if (!dl9Var3.j.isEmpty()) {
                            final g16 g16Var3 = new g16(nl9Var.c, nl9Var.K0, nl9Var.X1, false, true, false);
                            g16Var3.t = false;
                            g16Var3.q0 = true;
                            g16Var3.d0(0.0f, nm.M(-8.0f));
                            g16Var3.i0 = true;
                            g16Var3.p = new dp1(g16Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(dl9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ml9 ml9Var3 = ml9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj).document.id));
                                            Integer num2 = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj).backdrop_id));
                                            Integer num4 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj).document.id));
                                            Integer num6 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i4 = nl9Var.a;
                            w7f w7fVar3 = new w7f() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    ml9 ml9Var3 = ml9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            o4f o4fVar = (o4f) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            dl9 dl9Var22 = ml9Var3.d;
                                            boolean isEmpty = dl9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                tpc tpcVar = (tpc) obj3;
                                                boolean contains = dl9Var22.l.contains(Long.valueOf(tpcVar.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || tpcVar.name.toLowerCase().startsWith(lowerCase) || tpcVar.name.toLowerCase().startsWith(N3) || g59.s(" ", lowerCase, tpcVar.name.toLowerCase()) || tpcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) dl9Var22.o.get(Long.valueOf(tpcVar.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = xk9.b;
                                                    d3f M = d3f.M(xk9.class);
                                                    M.H = tpcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ki6.M0(2131749876, null);
                                                int i6 = sk9.b;
                                                d3f M2 = d3f.M(sk9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            o4f o4fVar2 = (o4f) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            dl9 dl9Var32 = ml9Var3.d;
                                            boolean isEmpty2 = dl9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                rpc rpcVar = (rpc) obj4;
                                                boolean contains2 = dl9Var32.m.contains(Integer.valueOf(rpcVar.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || rpcVar.name.toLowerCase().startsWith(lowerCase2) || rpcVar.name.toLowerCase().startsWith(N32) || g59.s(" ", lowerCase2, rpcVar.name.toLowerCase()) || rpcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) dl9Var32.p.get(Integer.valueOf(rpcVar.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = pk9.b;
                                                    d3f M3 = d3f.M(pk9.class);
                                                    M3.H = rpcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ki6.M0(2131749882, null);
                                                int i9 = sk9.b;
                                                d3f M4 = d3f.M(sk9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            o4f o4fVar3 = (o4f) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            dl9 dl9Var4 = ml9Var3.d;
                                            boolean isEmpty3 = dl9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                xpc xpcVar = (xpc) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = dl9Var4.n.contains(Long.valueOf(xpcVar.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || xpcVar.name.toLowerCase().startsWith(lowerCase3) || xpcVar.name.toLowerCase().startsWith(N33) || g59.s(" ", lowerCase3, xpcVar.name.toLowerCase()) || xpcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) dl9Var4.q.get(Long.valueOf(xpcVar.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = al9.b;
                                                    d3f M5 = d3f.M(al9.class);
                                                    M5.H = xpcVar;
                                                    M5.m = lowerCase3;
                                                    M5.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ki6.M0(2131749874, null);
                                                int i12 = sk9.b;
                                                d3f M6 = d3f.M(sk9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            b8f b8fVar3 = new b8f() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    g16 g16Var22 = g16Var3;
                                    ml9 ml9Var3 = ml9Var2;
                                    d3f d3fVar = (d3f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((tpc) d3fVar.H).document.id;
                                            boolean contains = ml9Var3.d.l.contains(Long.valueOf(j));
                                            dl9 dl9Var22 = ml9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = dl9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = dl9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((tpc) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                dl9Var22.l.remove(Long.valueOf(j));
                                            }
                                            dl9Var22.r();
                                            g16Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((rpc) d3fVar.H).backdrop_id;
                                            boolean contains2 = ml9Var3.d.m.contains(Integer.valueOf(i42));
                                            dl9 dl9Var32 = ml9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = dl9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = dl9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((rpc) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                dl9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            dl9Var32.r();
                                            g16Var22.v();
                                            return;
                                        default:
                                            long j3 = ((xpc) d3fVar.H).document.id;
                                            boolean contains3 = ml9Var3.d.n.contains(Long.valueOf(j3));
                                            dl9 dl9Var4 = ml9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = dl9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = dl9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((xpc) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                dl9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            dl9Var4.r();
                                            g16Var22.v();
                                            return;
                                    }
                                }
                            };
                            wie wieVar3 = nl9Var.K0;
                            Context context4 = context;
                            i64 i64Var3 = new i64(context4, i4, 0, false, w7fVar3, b8fVar3, null, wieVar3, (byte) 4);
                            i64Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            cke.s(imageView3, aje.z8, nl9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, nqh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            nx3 nx3Var3 = new nx3(context4, nl9Var.K0);
                            nx3Var3.setTextSize(1, 16.0f);
                            nx3Var3.setInputType(573441);
                            nx3Var3.setRawInputType(573441);
                            cke.D(nx3Var3, aje.u6, nl9Var.K0);
                            cke.l(nx3Var3, 30, aje.A6, nl9Var.K0);
                            nx3Var3.setCursorSize(nm.M(19.0f));
                            nx3Var3.setCursorWidth(1.5f);
                            nx3Var3.setHint(ki6.M0(2131749875, null));
                            cke.X(nx3Var3, aje.y8, nl9Var.K0);
                            nx3Var3.setBackground(null);
                            frameLayout3.addView(nx3Var3, nqh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            nx3Var3.addTextChangedListener(new q00(strArr3, i64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                g16Var3.r(frameLayout3, nqh.o(-1, 44));
                                g16Var3.k();
                            }
                            if (!dl9Var3.n.isEmpty()) {
                                g16Var3.b(2131232372, ki6.M0(2131745226, null), new hl9(ml9Var2, (byte) 2), false);
                            }
                            g16Var3.q(i64Var3);
                            g16Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        uk9 uk9Var3 = new uk9(context, this.K0);
        this.W1 = uk9Var3;
        uk9Var3.setValue(ki6.M0(2131750268, null));
        linearLayout.addView(uk9Var3, nqh.t(-2, -2, 16, 0, 0, 6, 0));
        uk9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final nl9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final ml9 ml9Var2 = ml9Var;
                nl9 nl9Var = this.b;
                switch (b) {
                    case 0:
                        dl9 dl9Var = ml9Var2.d;
                        if (!dl9Var.h.isEmpty()) {
                            final g16 g16Var = new g16(nl9Var.c, nl9Var.K0, nl9Var.V1, false, true, false);
                            g16Var.t = false;
                            g16Var.q0 = true;
                            g16Var.d0(0.0f, nm.M(-8.0f));
                            g16Var.i0 = true;
                            g16Var.p = new dp1(g16Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(dl9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ml9 ml9Var3 = ml9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj).document.id));
                                            Integer num2 = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj).backdrop_id));
                                            Integer num4 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj).document.id));
                                            Integer num6 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i = nl9Var.a;
                            w7f w7fVar = new w7f() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    ml9 ml9Var3 = ml9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            o4f o4fVar = (o4f) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            dl9 dl9Var22 = ml9Var3.d;
                                            boolean isEmpty = dl9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                tpc tpcVar = (tpc) obj3;
                                                boolean contains = dl9Var22.l.contains(Long.valueOf(tpcVar.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || tpcVar.name.toLowerCase().startsWith(lowerCase) || tpcVar.name.toLowerCase().startsWith(N3) || g59.s(" ", lowerCase, tpcVar.name.toLowerCase()) || tpcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) dl9Var22.o.get(Long.valueOf(tpcVar.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = xk9.b;
                                                    d3f M = d3f.M(xk9.class);
                                                    M.H = tpcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ki6.M0(2131749876, null);
                                                int i6 = sk9.b;
                                                d3f M2 = d3f.M(sk9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            o4f o4fVar2 = (o4f) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            dl9 dl9Var32 = ml9Var3.d;
                                            boolean isEmpty2 = dl9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                rpc rpcVar = (rpc) obj4;
                                                boolean contains2 = dl9Var32.m.contains(Integer.valueOf(rpcVar.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || rpcVar.name.toLowerCase().startsWith(lowerCase2) || rpcVar.name.toLowerCase().startsWith(N32) || g59.s(" ", lowerCase2, rpcVar.name.toLowerCase()) || rpcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) dl9Var32.p.get(Integer.valueOf(rpcVar.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = pk9.b;
                                                    d3f M3 = d3f.M(pk9.class);
                                                    M3.H = rpcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ki6.M0(2131749882, null);
                                                int i9 = sk9.b;
                                                d3f M4 = d3f.M(sk9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            o4f o4fVar3 = (o4f) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            dl9 dl9Var4 = ml9Var3.d;
                                            boolean isEmpty3 = dl9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                xpc xpcVar = (xpc) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = dl9Var4.n.contains(Long.valueOf(xpcVar.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || xpcVar.name.toLowerCase().startsWith(lowerCase3) || xpcVar.name.toLowerCase().startsWith(N33) || g59.s(" ", lowerCase3, xpcVar.name.toLowerCase()) || xpcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) dl9Var4.q.get(Long.valueOf(xpcVar.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = al9.b;
                                                    d3f M5 = d3f.M(al9.class);
                                                    M5.H = xpcVar;
                                                    M5.m = lowerCase3;
                                                    M5.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ki6.M0(2131749874, null);
                                                int i12 = sk9.b;
                                                d3f M6 = d3f.M(sk9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            b8f b8fVar = new b8f() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    g16 g16Var22 = g16Var;
                                    ml9 ml9Var3 = ml9Var2;
                                    d3f d3fVar = (d3f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((tpc) d3fVar.H).document.id;
                                            boolean contains = ml9Var3.d.l.contains(Long.valueOf(j));
                                            dl9 dl9Var22 = ml9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = dl9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = dl9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((tpc) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                dl9Var22.l.remove(Long.valueOf(j));
                                            }
                                            dl9Var22.r();
                                            g16Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((rpc) d3fVar.H).backdrop_id;
                                            boolean contains2 = ml9Var3.d.m.contains(Integer.valueOf(i42));
                                            dl9 dl9Var32 = ml9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = dl9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = dl9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((rpc) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                dl9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            dl9Var32.r();
                                            g16Var22.v();
                                            return;
                                        default:
                                            long j3 = ((xpc) d3fVar.H).document.id;
                                            boolean contains3 = ml9Var3.d.n.contains(Long.valueOf(j3));
                                            dl9 dl9Var4 = ml9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = dl9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = dl9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((xpc) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                dl9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            dl9Var4.r();
                                            g16Var22.v();
                                            return;
                                    }
                                }
                            };
                            wie wieVar = nl9Var.K0;
                            Context context2 = context;
                            i64 i64Var = new i64(context2, i, 0, false, w7fVar, b8fVar, null, wieVar, (byte) 2);
                            i64Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            cke.s(imageView, aje.z8, nl9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, nqh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            nx3 nx3Var = new nx3(context2, nl9Var.K0);
                            nx3Var.setTextSize(1, 16.0f);
                            nx3Var.setInputType(573441);
                            nx3Var.setRawInputType(573441);
                            cke.D(nx3Var, aje.u6, nl9Var.K0);
                            cke.l(nx3Var, 30, aje.A6, nl9Var.K0);
                            nx3Var.setCursorSize(nm.M(19.0f));
                            nx3Var.setCursorWidth(1.5f);
                            nx3Var.setHint(ki6.M0(2131749875, null));
                            cke.X(nx3Var, aje.y8, nl9Var.K0);
                            nx3Var.setBackground(null);
                            frameLayout.addView(nx3Var, nqh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            nx3Var.addTextChangedListener(new q00(strArr, i64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                g16Var.r(frameLayout, nqh.o(-1, 44));
                                g16Var.k();
                            }
                            if (!dl9Var.l.isEmpty()) {
                                g16Var.b(2131232372, ki6.M0(2131745226, null), new hl9(ml9Var2, (byte) 0), false);
                            }
                            g16Var.q(i64Var);
                            g16Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        dl9 dl9Var2 = ml9Var2.d;
                        if (!dl9Var2.i.isEmpty()) {
                            final g16 g16Var2 = new g16(nl9Var.c, nl9Var.K0, nl9Var.W1, false, true, false);
                            g16Var2.t = false;
                            g16Var2.q0 = true;
                            g16Var2.d0(0.0f, nm.M(-8.0f));
                            g16Var2.i0 = true;
                            g16Var2.p = new dp1(g16Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(dl9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ml9 ml9Var3 = ml9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj).document.id));
                                            Integer num2 = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj).backdrop_id));
                                            Integer num4 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj).document.id));
                                            Integer num6 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i3 = nl9Var.a;
                            w7f w7fVar2 = new w7f() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    ml9 ml9Var3 = ml9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            o4f o4fVar = (o4f) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            dl9 dl9Var22 = ml9Var3.d;
                                            boolean isEmpty = dl9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                tpc tpcVar = (tpc) obj3;
                                                boolean contains = dl9Var22.l.contains(Long.valueOf(tpcVar.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || tpcVar.name.toLowerCase().startsWith(lowerCase) || tpcVar.name.toLowerCase().startsWith(N3) || g59.s(" ", lowerCase, tpcVar.name.toLowerCase()) || tpcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) dl9Var22.o.get(Long.valueOf(tpcVar.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = xk9.b;
                                                    d3f M = d3f.M(xk9.class);
                                                    M.H = tpcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ki6.M0(2131749876, null);
                                                int i6 = sk9.b;
                                                d3f M2 = d3f.M(sk9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            o4f o4fVar2 = (o4f) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            dl9 dl9Var32 = ml9Var3.d;
                                            boolean isEmpty2 = dl9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                rpc rpcVar = (rpc) obj4;
                                                boolean contains2 = dl9Var32.m.contains(Integer.valueOf(rpcVar.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || rpcVar.name.toLowerCase().startsWith(lowerCase2) || rpcVar.name.toLowerCase().startsWith(N32) || g59.s(" ", lowerCase2, rpcVar.name.toLowerCase()) || rpcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) dl9Var32.p.get(Integer.valueOf(rpcVar.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = pk9.b;
                                                    d3f M3 = d3f.M(pk9.class);
                                                    M3.H = rpcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ki6.M0(2131749882, null);
                                                int i9 = sk9.b;
                                                d3f M4 = d3f.M(sk9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            o4f o4fVar3 = (o4f) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            dl9 dl9Var4 = ml9Var3.d;
                                            boolean isEmpty3 = dl9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                xpc xpcVar = (xpc) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = dl9Var4.n.contains(Long.valueOf(xpcVar.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || xpcVar.name.toLowerCase().startsWith(lowerCase3) || xpcVar.name.toLowerCase().startsWith(N33) || g59.s(" ", lowerCase3, xpcVar.name.toLowerCase()) || xpcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) dl9Var4.q.get(Long.valueOf(xpcVar.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = al9.b;
                                                    d3f M5 = d3f.M(al9.class);
                                                    M5.H = xpcVar;
                                                    M5.m = lowerCase3;
                                                    M5.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ki6.M0(2131749874, null);
                                                int i12 = sk9.b;
                                                d3f M6 = d3f.M(sk9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            b8f b8fVar2 = new b8f() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    g16 g16Var22 = g16Var2;
                                    ml9 ml9Var3 = ml9Var2;
                                    d3f d3fVar = (d3f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((tpc) d3fVar.H).document.id;
                                            boolean contains = ml9Var3.d.l.contains(Long.valueOf(j));
                                            dl9 dl9Var22 = ml9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = dl9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = dl9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((tpc) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                dl9Var22.l.remove(Long.valueOf(j));
                                            }
                                            dl9Var22.r();
                                            g16Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((rpc) d3fVar.H).backdrop_id;
                                            boolean contains2 = ml9Var3.d.m.contains(Integer.valueOf(i42));
                                            dl9 dl9Var32 = ml9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = dl9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = dl9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((rpc) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                dl9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            dl9Var32.r();
                                            g16Var22.v();
                                            return;
                                        default:
                                            long j3 = ((xpc) d3fVar.H).document.id;
                                            boolean contains3 = ml9Var3.d.n.contains(Long.valueOf(j3));
                                            dl9 dl9Var4 = ml9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = dl9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = dl9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((xpc) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                dl9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            dl9Var4.r();
                                            g16Var22.v();
                                            return;
                                    }
                                }
                            };
                            wie wieVar2 = nl9Var.K0;
                            Context context3 = context;
                            i64 i64Var2 = new i64(context3, i3, 0, false, w7fVar2, b8fVar2, null, wieVar2, (byte) 3);
                            i64Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            cke.s(imageView2, aje.z8, nl9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, nqh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            nx3 nx3Var2 = new nx3(context3, nl9Var.K0);
                            nx3Var2.setTextSize(1, 16.0f);
                            nx3Var2.setInputType(573441);
                            nx3Var2.setRawInputType(573441);
                            cke.D(nx3Var2, aje.u6, nl9Var.K0);
                            cke.l(nx3Var2, 30, aje.A6, nl9Var.K0);
                            nx3Var2.setCursorSize(nm.M(19.0f));
                            nx3Var2.setCursorWidth(1.5f);
                            nx3Var2.setHint(ki6.M0(2131749875, null));
                            cke.X(nx3Var2, aje.y8, nl9Var.K0);
                            nx3Var2.setBackground(null);
                            frameLayout2.addView(nx3Var2, nqh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            nx3Var2.addTextChangedListener(new q00(strArr2, i64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                g16Var2.r(frameLayout2, nqh.o(-1, 44));
                                g16Var2.k();
                            }
                            if (!dl9Var2.m.isEmpty()) {
                                g16Var2.b(2131232372, ki6.M0(2131745226, null), new hl9(ml9Var2, (byte) 1), false);
                            }
                            g16Var2.q(i64Var2);
                            g16Var2.c0();
                            return;
                        }
                        return;
                    default:
                        dl9 dl9Var3 = ml9Var2.d;
                        if (!dl9Var3.j.isEmpty()) {
                            final g16 g16Var3 = new g16(nl9Var.c, nl9Var.K0, nl9Var.X1, false, true, false);
                            g16Var3.t = false;
                            g16Var3.q0 = true;
                            g16Var3.d0(0.0f, nm.M(-8.0f));
                            g16Var3.i0 = true;
                            g16Var3.p = new dp1(g16Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(dl9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ml9 ml9Var3 = ml9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj).document.id));
                                            Integer num2 = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj).backdrop_id));
                                            Integer num4 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj).document.id));
                                            Integer num6 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i4 = nl9Var.a;
                            w7f w7fVar3 = new w7f() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    ml9 ml9Var3 = ml9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            o4f o4fVar = (o4f) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            dl9 dl9Var22 = ml9Var3.d;
                                            boolean isEmpty = dl9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                tpc tpcVar = (tpc) obj3;
                                                boolean contains = dl9Var22.l.contains(Long.valueOf(tpcVar.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || tpcVar.name.toLowerCase().startsWith(lowerCase) || tpcVar.name.toLowerCase().startsWith(N3) || g59.s(" ", lowerCase, tpcVar.name.toLowerCase()) || tpcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) dl9Var22.o.get(Long.valueOf(tpcVar.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = xk9.b;
                                                    d3f M = d3f.M(xk9.class);
                                                    M.H = tpcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ki6.M0(2131749876, null);
                                                int i6 = sk9.b;
                                                d3f M2 = d3f.M(sk9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            o4f o4fVar2 = (o4f) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            dl9 dl9Var32 = ml9Var3.d;
                                            boolean isEmpty2 = dl9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                rpc rpcVar = (rpc) obj4;
                                                boolean contains2 = dl9Var32.m.contains(Integer.valueOf(rpcVar.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || rpcVar.name.toLowerCase().startsWith(lowerCase2) || rpcVar.name.toLowerCase().startsWith(N32) || g59.s(" ", lowerCase2, rpcVar.name.toLowerCase()) || rpcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) dl9Var32.p.get(Integer.valueOf(rpcVar.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = pk9.b;
                                                    d3f M3 = d3f.M(pk9.class);
                                                    M3.H = rpcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ki6.M0(2131749882, null);
                                                int i9 = sk9.b;
                                                d3f M4 = d3f.M(sk9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            o4f o4fVar3 = (o4f) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            dl9 dl9Var4 = ml9Var3.d;
                                            boolean isEmpty3 = dl9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                xpc xpcVar = (xpc) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = dl9Var4.n.contains(Long.valueOf(xpcVar.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || xpcVar.name.toLowerCase().startsWith(lowerCase3) || xpcVar.name.toLowerCase().startsWith(N33) || g59.s(" ", lowerCase3, xpcVar.name.toLowerCase()) || xpcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) dl9Var4.q.get(Long.valueOf(xpcVar.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = al9.b;
                                                    d3f M5 = d3f.M(al9.class);
                                                    M5.H = xpcVar;
                                                    M5.m = lowerCase3;
                                                    M5.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ki6.M0(2131749874, null);
                                                int i12 = sk9.b;
                                                d3f M6 = d3f.M(sk9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            b8f b8fVar3 = new b8f() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    g16 g16Var22 = g16Var3;
                                    ml9 ml9Var3 = ml9Var2;
                                    d3f d3fVar = (d3f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((tpc) d3fVar.H).document.id;
                                            boolean contains = ml9Var3.d.l.contains(Long.valueOf(j));
                                            dl9 dl9Var22 = ml9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = dl9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = dl9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((tpc) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                dl9Var22.l.remove(Long.valueOf(j));
                                            }
                                            dl9Var22.r();
                                            g16Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((rpc) d3fVar.H).backdrop_id;
                                            boolean contains2 = ml9Var3.d.m.contains(Integer.valueOf(i42));
                                            dl9 dl9Var32 = ml9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = dl9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = dl9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((rpc) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                dl9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            dl9Var32.r();
                                            g16Var22.v();
                                            return;
                                        default:
                                            long j3 = ((xpc) d3fVar.H).document.id;
                                            boolean contains3 = ml9Var3.d.n.contains(Long.valueOf(j3));
                                            dl9 dl9Var4 = ml9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = dl9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = dl9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((xpc) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                dl9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            dl9Var4.r();
                                            g16Var22.v();
                                            return;
                                    }
                                }
                            };
                            wie wieVar3 = nl9Var.K0;
                            Context context4 = context;
                            i64 i64Var3 = new i64(context4, i4, 0, false, w7fVar3, b8fVar3, null, wieVar3, (byte) 4);
                            i64Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            cke.s(imageView3, aje.z8, nl9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, nqh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            nx3 nx3Var3 = new nx3(context4, nl9Var.K0);
                            nx3Var3.setTextSize(1, 16.0f);
                            nx3Var3.setInputType(573441);
                            nx3Var3.setRawInputType(573441);
                            cke.D(nx3Var3, aje.u6, nl9Var.K0);
                            cke.l(nx3Var3, 30, aje.A6, nl9Var.K0);
                            nx3Var3.setCursorSize(nm.M(19.0f));
                            nx3Var3.setCursorWidth(1.5f);
                            nx3Var3.setHint(ki6.M0(2131749875, null));
                            cke.X(nx3Var3, aje.y8, nl9Var.K0);
                            nx3Var3.setBackground(null);
                            frameLayout3.addView(nx3Var3, nqh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            nx3Var3.addTextChangedListener(new q00(strArr3, i64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                g16Var3.r(frameLayout3, nqh.o(-1, 44));
                                g16Var3.k();
                            }
                            if (!dl9Var3.n.isEmpty()) {
                                g16Var3.b(2131232372, ki6.M0(2131745226, null), new hl9(ml9Var2, (byte) 2), false);
                            }
                            g16Var3.q(i64Var3);
                            g16Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        uk9 uk9Var4 = new uk9(context, this.K0);
        this.X1 = uk9Var4;
        uk9Var4.setValue(ki6.M0(2131750260, null));
        linearLayout.addView(uk9Var4, nqh.t(-2, -2, 16, 0, 0, 0, 0));
        uk9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final nl9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final ml9 ml9Var2 = ml9Var;
                nl9 nl9Var = this.b;
                switch (b) {
                    case 0:
                        dl9 dl9Var = ml9Var2.d;
                        if (!dl9Var.h.isEmpty()) {
                            final g16 g16Var = new g16(nl9Var.c, nl9Var.K0, nl9Var.V1, false, true, false);
                            g16Var.t = false;
                            g16Var.q0 = true;
                            g16Var.d0(0.0f, nm.M(-8.0f));
                            g16Var.i0 = true;
                            g16Var.p = new dp1(g16Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(dl9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ml9 ml9Var3 = ml9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj).document.id));
                                            Integer num2 = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj).backdrop_id));
                                            Integer num4 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj).document.id));
                                            Integer num6 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i = nl9Var.a;
                            w7f w7fVar = new w7f() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    ml9 ml9Var3 = ml9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            o4f o4fVar = (o4f) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            dl9 dl9Var22 = ml9Var3.d;
                                            boolean isEmpty = dl9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                tpc tpcVar = (tpc) obj3;
                                                boolean contains = dl9Var22.l.contains(Long.valueOf(tpcVar.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || tpcVar.name.toLowerCase().startsWith(lowerCase) || tpcVar.name.toLowerCase().startsWith(N3) || g59.s(" ", lowerCase, tpcVar.name.toLowerCase()) || tpcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) dl9Var22.o.get(Long.valueOf(tpcVar.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = xk9.b;
                                                    d3f M = d3f.M(xk9.class);
                                                    M.H = tpcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ki6.M0(2131749876, null);
                                                int i6 = sk9.b;
                                                d3f M2 = d3f.M(sk9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            o4f o4fVar2 = (o4f) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            dl9 dl9Var32 = ml9Var3.d;
                                            boolean isEmpty2 = dl9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                rpc rpcVar = (rpc) obj4;
                                                boolean contains2 = dl9Var32.m.contains(Integer.valueOf(rpcVar.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || rpcVar.name.toLowerCase().startsWith(lowerCase2) || rpcVar.name.toLowerCase().startsWith(N32) || g59.s(" ", lowerCase2, rpcVar.name.toLowerCase()) || rpcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) dl9Var32.p.get(Integer.valueOf(rpcVar.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = pk9.b;
                                                    d3f M3 = d3f.M(pk9.class);
                                                    M3.H = rpcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ki6.M0(2131749882, null);
                                                int i9 = sk9.b;
                                                d3f M4 = d3f.M(sk9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            o4f o4fVar3 = (o4f) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            dl9 dl9Var4 = ml9Var3.d;
                                            boolean isEmpty3 = dl9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                xpc xpcVar = (xpc) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = dl9Var4.n.contains(Long.valueOf(xpcVar.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || xpcVar.name.toLowerCase().startsWith(lowerCase3) || xpcVar.name.toLowerCase().startsWith(N33) || g59.s(" ", lowerCase3, xpcVar.name.toLowerCase()) || xpcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) dl9Var4.q.get(Long.valueOf(xpcVar.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = al9.b;
                                                    d3f M5 = d3f.M(al9.class);
                                                    M5.H = xpcVar;
                                                    M5.m = lowerCase3;
                                                    M5.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ki6.M0(2131749874, null);
                                                int i12 = sk9.b;
                                                d3f M6 = d3f.M(sk9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            b8f b8fVar = new b8f() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    g16 g16Var22 = g16Var;
                                    ml9 ml9Var3 = ml9Var2;
                                    d3f d3fVar = (d3f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((tpc) d3fVar.H).document.id;
                                            boolean contains = ml9Var3.d.l.contains(Long.valueOf(j));
                                            dl9 dl9Var22 = ml9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = dl9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = dl9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((tpc) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                dl9Var22.l.remove(Long.valueOf(j));
                                            }
                                            dl9Var22.r();
                                            g16Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((rpc) d3fVar.H).backdrop_id;
                                            boolean contains2 = ml9Var3.d.m.contains(Integer.valueOf(i42));
                                            dl9 dl9Var32 = ml9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = dl9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = dl9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((rpc) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                dl9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            dl9Var32.r();
                                            g16Var22.v();
                                            return;
                                        default:
                                            long j3 = ((xpc) d3fVar.H).document.id;
                                            boolean contains3 = ml9Var3.d.n.contains(Long.valueOf(j3));
                                            dl9 dl9Var4 = ml9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = dl9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = dl9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((xpc) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                dl9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            dl9Var4.r();
                                            g16Var22.v();
                                            return;
                                    }
                                }
                            };
                            wie wieVar = nl9Var.K0;
                            Context context2 = context;
                            i64 i64Var = new i64(context2, i, 0, false, w7fVar, b8fVar, null, wieVar, (byte) 2);
                            i64Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            cke.s(imageView, aje.z8, nl9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, nqh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            nx3 nx3Var = new nx3(context2, nl9Var.K0);
                            nx3Var.setTextSize(1, 16.0f);
                            nx3Var.setInputType(573441);
                            nx3Var.setRawInputType(573441);
                            cke.D(nx3Var, aje.u6, nl9Var.K0);
                            cke.l(nx3Var, 30, aje.A6, nl9Var.K0);
                            nx3Var.setCursorSize(nm.M(19.0f));
                            nx3Var.setCursorWidth(1.5f);
                            nx3Var.setHint(ki6.M0(2131749875, null));
                            cke.X(nx3Var, aje.y8, nl9Var.K0);
                            nx3Var.setBackground(null);
                            frameLayout.addView(nx3Var, nqh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            nx3Var.addTextChangedListener(new q00(strArr, i64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                g16Var.r(frameLayout, nqh.o(-1, 44));
                                g16Var.k();
                            }
                            if (!dl9Var.l.isEmpty()) {
                                g16Var.b(2131232372, ki6.M0(2131745226, null), new hl9(ml9Var2, (byte) 0), false);
                            }
                            g16Var.q(i64Var);
                            g16Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        dl9 dl9Var2 = ml9Var2.d;
                        if (!dl9Var2.i.isEmpty()) {
                            final g16 g16Var2 = new g16(nl9Var.c, nl9Var.K0, nl9Var.W1, false, true, false);
                            g16Var2.t = false;
                            g16Var2.q0 = true;
                            g16Var2.d0(0.0f, nm.M(-8.0f));
                            g16Var2.i0 = true;
                            g16Var2.p = new dp1(g16Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(dl9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ml9 ml9Var3 = ml9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj).document.id));
                                            Integer num2 = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj).backdrop_id));
                                            Integer num4 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj).document.id));
                                            Integer num6 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i3 = nl9Var.a;
                            w7f w7fVar2 = new w7f() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    ml9 ml9Var3 = ml9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            o4f o4fVar = (o4f) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            dl9 dl9Var22 = ml9Var3.d;
                                            boolean isEmpty = dl9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                tpc tpcVar = (tpc) obj3;
                                                boolean contains = dl9Var22.l.contains(Long.valueOf(tpcVar.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || tpcVar.name.toLowerCase().startsWith(lowerCase) || tpcVar.name.toLowerCase().startsWith(N3) || g59.s(" ", lowerCase, tpcVar.name.toLowerCase()) || tpcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) dl9Var22.o.get(Long.valueOf(tpcVar.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = xk9.b;
                                                    d3f M = d3f.M(xk9.class);
                                                    M.H = tpcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ki6.M0(2131749876, null);
                                                int i6 = sk9.b;
                                                d3f M2 = d3f.M(sk9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            o4f o4fVar2 = (o4f) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            dl9 dl9Var32 = ml9Var3.d;
                                            boolean isEmpty2 = dl9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                rpc rpcVar = (rpc) obj4;
                                                boolean contains2 = dl9Var32.m.contains(Integer.valueOf(rpcVar.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || rpcVar.name.toLowerCase().startsWith(lowerCase2) || rpcVar.name.toLowerCase().startsWith(N32) || g59.s(" ", lowerCase2, rpcVar.name.toLowerCase()) || rpcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) dl9Var32.p.get(Integer.valueOf(rpcVar.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = pk9.b;
                                                    d3f M3 = d3f.M(pk9.class);
                                                    M3.H = rpcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ki6.M0(2131749882, null);
                                                int i9 = sk9.b;
                                                d3f M4 = d3f.M(sk9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            o4f o4fVar3 = (o4f) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            dl9 dl9Var4 = ml9Var3.d;
                                            boolean isEmpty3 = dl9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                xpc xpcVar = (xpc) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = dl9Var4.n.contains(Long.valueOf(xpcVar.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || xpcVar.name.toLowerCase().startsWith(lowerCase3) || xpcVar.name.toLowerCase().startsWith(N33) || g59.s(" ", lowerCase3, xpcVar.name.toLowerCase()) || xpcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) dl9Var4.q.get(Long.valueOf(xpcVar.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = al9.b;
                                                    d3f M5 = d3f.M(al9.class);
                                                    M5.H = xpcVar;
                                                    M5.m = lowerCase3;
                                                    M5.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ki6.M0(2131749874, null);
                                                int i12 = sk9.b;
                                                d3f M6 = d3f.M(sk9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            b8f b8fVar2 = new b8f() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    g16 g16Var22 = g16Var2;
                                    ml9 ml9Var3 = ml9Var2;
                                    d3f d3fVar = (d3f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((tpc) d3fVar.H).document.id;
                                            boolean contains = ml9Var3.d.l.contains(Long.valueOf(j));
                                            dl9 dl9Var22 = ml9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = dl9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = dl9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((tpc) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                dl9Var22.l.remove(Long.valueOf(j));
                                            }
                                            dl9Var22.r();
                                            g16Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((rpc) d3fVar.H).backdrop_id;
                                            boolean contains2 = ml9Var3.d.m.contains(Integer.valueOf(i42));
                                            dl9 dl9Var32 = ml9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = dl9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = dl9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((rpc) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                dl9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            dl9Var32.r();
                                            g16Var22.v();
                                            return;
                                        default:
                                            long j3 = ((xpc) d3fVar.H).document.id;
                                            boolean contains3 = ml9Var3.d.n.contains(Long.valueOf(j3));
                                            dl9 dl9Var4 = ml9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = dl9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = dl9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((xpc) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                dl9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            dl9Var4.r();
                                            g16Var22.v();
                                            return;
                                    }
                                }
                            };
                            wie wieVar2 = nl9Var.K0;
                            Context context3 = context;
                            i64 i64Var2 = new i64(context3, i3, 0, false, w7fVar2, b8fVar2, null, wieVar2, (byte) 3);
                            i64Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            cke.s(imageView2, aje.z8, nl9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, nqh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            nx3 nx3Var2 = new nx3(context3, nl9Var.K0);
                            nx3Var2.setTextSize(1, 16.0f);
                            nx3Var2.setInputType(573441);
                            nx3Var2.setRawInputType(573441);
                            cke.D(nx3Var2, aje.u6, nl9Var.K0);
                            cke.l(nx3Var2, 30, aje.A6, nl9Var.K0);
                            nx3Var2.setCursorSize(nm.M(19.0f));
                            nx3Var2.setCursorWidth(1.5f);
                            nx3Var2.setHint(ki6.M0(2131749875, null));
                            cke.X(nx3Var2, aje.y8, nl9Var.K0);
                            nx3Var2.setBackground(null);
                            frameLayout2.addView(nx3Var2, nqh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            nx3Var2.addTextChangedListener(new q00(strArr2, i64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                g16Var2.r(frameLayout2, nqh.o(-1, 44));
                                g16Var2.k();
                            }
                            if (!dl9Var2.m.isEmpty()) {
                                g16Var2.b(2131232372, ki6.M0(2131745226, null), new hl9(ml9Var2, (byte) 1), false);
                            }
                            g16Var2.q(i64Var2);
                            g16Var2.c0();
                            return;
                        }
                        return;
                    default:
                        dl9 dl9Var3 = ml9Var2.d;
                        if (!dl9Var3.j.isEmpty()) {
                            final g16 g16Var3 = new g16(nl9Var.c, nl9Var.K0, nl9Var.X1, false, true, false);
                            g16Var3.t = false;
                            g16Var3.q0 = true;
                            g16Var3.d0(0.0f, nm.M(-8.0f));
                            g16Var3.i0 = true;
                            g16Var3.p = new dp1(g16Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(dl9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ml9 ml9Var3 = ml9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj).document.id));
                                            Integer num2 = (Integer) ml9Var3.d.o.get(Long.valueOf(((tpc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj).backdrop_id));
                                            Integer num4 = (Integer) ml9Var3.d.p.get(Integer.valueOf(((rpc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj).document.id));
                                            Integer num6 = (Integer) ml9Var3.d.q.get(Long.valueOf(((xpc) obj2).document.id));
                                            if (num5 == null) {
                                                return 1;
                                            }
                                            if (num6 == null) {
                                                return -1;
                                            }
                                            return num6.intValue() - num5.intValue();
                                    }
                                }
                            });
                            int i4 = nl9Var.a;
                            w7f w7fVar3 = new w7f() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    ml9 ml9Var3 = ml9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            o4f o4fVar = (o4f) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = nm.N3(lowerCase);
                                            dl9 dl9Var22 = ml9Var3.d;
                                            boolean isEmpty = dl9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                tpc tpcVar = (tpc) obj3;
                                                boolean contains = dl9Var22.l.contains(Long.valueOf(tpcVar.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || tpcVar.name.toLowerCase().startsWith(lowerCase) || tpcVar.name.toLowerCase().startsWith(N3) || g59.s(" ", lowerCase, tpcVar.name.toLowerCase()) || tpcVar.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) dl9Var22.o.get(Long.valueOf(tpcVar.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = xk9.b;
                                                    d3f M = d3f.M(xk9.class);
                                                    M.H = tpcVar;
                                                    M.m = lowerCase;
                                                    M.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    M.N(z2);
                                                    arrayList32.add(M);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = ki6.M0(2131749876, null);
                                                int i6 = sk9.b;
                                                d3f M2 = d3f.M(sk9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            o4f o4fVar2 = (o4f) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = nm.N3(lowerCase2);
                                            dl9 dl9Var32 = ml9Var3.d;
                                            boolean isEmpty2 = dl9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                rpc rpcVar = (rpc) obj4;
                                                boolean contains2 = dl9Var32.m.contains(Integer.valueOf(rpcVar.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || rpcVar.name.toLowerCase().startsWith(lowerCase2) || rpcVar.name.toLowerCase().startsWith(N32) || g59.s(" ", lowerCase2, rpcVar.name.toLowerCase()) || rpcVar.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) dl9Var32.p.get(Integer.valueOf(rpcVar.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = pk9.b;
                                                    d3f M3 = d3f.M(pk9.class);
                                                    M3.H = rpcVar;
                                                    M3.m = lowerCase2;
                                                    M3.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    M3.N(z3);
                                                    arrayList4.add(M3);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = ki6.M0(2131749882, null);
                                                int i9 = sk9.b;
                                                d3f M4 = d3f.M(sk9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            o4f o4fVar3 = (o4f) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = nm.N3(lowerCase3);
                                            dl9 dl9Var4 = ml9Var3.d;
                                            boolean isEmpty3 = dl9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                xpc xpcVar = (xpc) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = dl9Var4.n.contains(Long.valueOf(xpcVar.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || xpcVar.name.toLowerCase().startsWith(lowerCase3) || xpcVar.name.toLowerCase().startsWith(N33) || g59.s(" ", lowerCase3, xpcVar.name.toLowerCase()) || xpcVar.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) dl9Var4.q.get(Long.valueOf(xpcVar.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = al9.b;
                                                    d3f M5 = d3f.M(al9.class);
                                                    M5.H = xpcVar;
                                                    M5.m = lowerCase3;
                                                    M5.A = i32;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    M5.N(z5);
                                                    arrayList5.add(M5);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = ki6.M0(2131749874, null);
                                                int i12 = sk9.b;
                                                d3f M6 = d3f.M(sk9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            b8f b8fVar3 = new b8f() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    g16 g16Var22 = g16Var3;
                                    ml9 ml9Var3 = ml9Var2;
                                    d3f d3fVar = (d3f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((tpc) d3fVar.H).document.id;
                                            boolean contains = ml9Var3.d.l.contains(Long.valueOf(j));
                                            dl9 dl9Var22 = ml9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = dl9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = dl9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((tpc) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                dl9Var22.l.remove(Long.valueOf(j));
                                            }
                                            dl9Var22.r();
                                            g16Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((rpc) d3fVar.H).backdrop_id;
                                            boolean contains2 = ml9Var3.d.m.contains(Integer.valueOf(i42));
                                            dl9 dl9Var32 = ml9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = dl9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = dl9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((rpc) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                dl9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            dl9Var32.r();
                                            g16Var22.v();
                                            return;
                                        default:
                                            long j3 = ((xpc) d3fVar.H).document.id;
                                            boolean contains3 = ml9Var3.d.n.contains(Long.valueOf(j3));
                                            dl9 dl9Var4 = ml9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = dl9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = dl9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((xpc) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                dl9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            dl9Var4.r();
                                            g16Var22.v();
                                            return;
                                    }
                                }
                            };
                            wie wieVar3 = nl9Var.K0;
                            Context context4 = context;
                            i64 i64Var3 = new i64(context4, i4, 0, false, w7fVar3, b8fVar3, null, wieVar3, (byte) 4);
                            i64Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            cke.s(imageView3, aje.z8, nl9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, nqh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            nx3 nx3Var3 = new nx3(context4, nl9Var.K0);
                            nx3Var3.setTextSize(1, 16.0f);
                            nx3Var3.setInputType(573441);
                            nx3Var3.setRawInputType(573441);
                            cke.D(nx3Var3, aje.u6, nl9Var.K0);
                            cke.l(nx3Var3, 30, aje.A6, nl9Var.K0);
                            nx3Var3.setCursorSize(nm.M(19.0f));
                            nx3Var3.setCursorWidth(1.5f);
                            nx3Var3.setHint(ki6.M0(2131749875, null));
                            cke.X(nx3Var3, aje.y8, nl9Var.K0);
                            nx3Var3.setBackground(null);
                            frameLayout3.addView(nx3Var3, nqh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            nx3Var3.addTextChangedListener(new q00(strArr3, i64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                g16Var3.r(frameLayout3, nqh.o(-1, 44));
                                g16Var3.k();
                            }
                            if (!dl9Var3.n.isEmpty()) {
                                g16Var3.b(2131232372, ki6.M0(2131745226, null), new hl9(ml9Var2, (byte) 2), false);
                            }
                            g16Var3.q(i64Var3);
                            g16Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        nd5 nd5Var = new nd5(3);
        nd5Var.O = new ts0(this, (byte) 16);
        this.m1.setLayoutManager(nd5Var);
        this.m1.setOnItemClickListener(new ed8(this, ml9Var, (byte) 25));
        this.m1.setPadding(nm.M(8.0f) + this.v0, 0, nm.M(8.0f) + this.v0, 0);
        this.m1.setOnScrollListener(new rc7(this, (byte) 17));
        qe3 qe3Var = new qe3();
        qe3Var.m = false;
        qe3Var.C = false;
        qe3Var.o(h63.h);
        qe3Var.n(350L);
        this.m1.setItemAnimator(qe3Var);
        this.m1.setItemSelectorColorProvider(new q78((byte) 29));
        m1b m1bVar = new m1b(context);
        this.Y1 = m1bVar;
        int M = nm.M(20.0f);
        int M2 = nm.M(9.0f);
        m1bVar.h = M;
        m1bVar.n = M2;
        m1bVar.setRoundRadius(nm.M(22.0f));
        m1bVar.setFullRect(true);
        nm.o2(new mo9(m1bVar, (byte) 12), 12.0f, 12, new ArrayList());
        m1bVar.setPivotY(0.0f);
        this.c.addView(m1bVar, nqh.e(-1, -2, 55));
        this.g2.O(false);
        ml9Var.h = new il9(this, (byte) 1);
    }

    @Override
    public final jf9 C0(kf9 kf9Var) {
        xb xbVar = new xb(this, kf9Var, getContext(), this.a, new xq8(this, (byte) 11), this.K0, (byte) 3);
        this.g2 = xbVar;
        return xbVar;
    }

    @Override
    public final CharSequence F0() {
        String str = this.R1;
        if (str != null) {
            return str;
        }
        return ki6.M0(2131749634, null);
    }

    @Override
    public final void K0(float f) {
        float y = this.b.getY() + f;
        m1b m1bVar = this.Y1;
        float measuredHeight = y - m1bVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + nm.M(8.0f)) / m1bVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / nm.O(128.0f))));
        }
        m1bVar.setScaleX(l);
        m1bVar.setScaleY(l);
        m1bVar.setAlpha(nm.B1(l, 0.5f, 1.0f));
        m1bVar.setTranslationY(measuredHeight);
    }

    public final void U0() {
        int U;
        d3f G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            kf9 kf9Var = this.m1;
            if (i >= kf9Var.getChildCount()) {
                break;
            }
            View childAt = kf9Var.getChildAt(i);
            if ((childAt instanceof kp4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.g2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        ml9 ml9Var = this.S1;
        if (z) {
            ml9Var.c.a();
        }
        if (z2) {
            ml9Var.d.q(false);
        }
    }
}
