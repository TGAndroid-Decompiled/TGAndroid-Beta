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
import org.telegram.tgnet.tl.TL_stars;
public final class jm9 extends wz0 {
    public static final int f2 = 0;
    public final String O1;
    public final im9 P1;
    public final HorizontalScrollView Q1;
    public final sl9 R1;
    public final sl9 S1;
    public final sl9 T1;
    public final sl9 U1;
    public final e3b V1;
    public boolean W1;
    public o1b X1;
    public d1b Y1;
    public g82 Z1;
    public op1 a2;
    public final HashSet b2;
    public boolean c2;
    public zb d2;
    public boolean e2;

    public jm9(final Context context, String str, final im9 im9Var) {
        super(2, (cyb) null, context, false);
        this.b2 = new HashSet();
        this.A1 = bm.M(12.0f);
        G();
        this.O1 = str;
        this.P1 = im9Var;
        this.k1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(bm.M(11.0f), bm.M(6.0f), bm.M(11.0f), bm.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.Q1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        sl9 sl9Var = new sl9(context, this.H0);
        this.R1 = sl9Var;
        sl9Var.setSorting(im9Var.c.q);
        linearLayout.addView(sl9Var, l3f.t(-2, -2, 16, 0, 0, 6, 0));
        sl9Var.setOnClickListener(new ny8(this, im9Var, (byte) 7));
        sl9 sl9Var2 = new sl9(context, this.H0);
        this.S1 = sl9Var2;
        sl9Var2.setValue(ki6.M0(2131750338, null));
        linearLayout.addView(sl9Var2, l3f.t(-2, -2, 16, 0, 0, 6, 0));
        sl9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final jm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final im9 im9Var2 = im9Var;
                jm9 jm9Var = this.b;
                switch (b) {
                    case 0:
                        am9 am9Var = im9Var2.c;
                        if (!am9Var.g.isEmpty()) {
                            final v06 v06Var = new v06(jm9Var.c, jm9Var.H0, jm9Var.S1, false, true, false);
                            v06Var.t = false;
                            v06Var.q0 = true;
                            v06Var.d0(0.0f, bm.M(-8.0f));
                            v06Var.i0 = true;
                            v06Var.p = new uo1(v06Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(am9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    im9 im9Var3 = im9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = jm9Var.a;
                            vmc vmcVar = new vmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i2;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    im9 im9Var3 = im9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            vjc vjcVar = (vjc) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            am9 am9Var2 = im9Var3.c;
                                            boolean isEmpty = am9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = am9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ss9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) am9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ul9.b;
                                                    kic M = kic.M(ul9.class);
                                                    M.H = stargiftattributemodel;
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
                                                String M0 = ki6.M0(2131749947, null);
                                                int i5 = ql9.b;
                                                kic M2 = kic.M(ql9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            vjc vjcVar2 = (vjc) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            am9 am9Var3 = im9Var3.c;
                                            boolean isEmpty2 = am9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList2.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = am9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ss9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) am9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nl9.b;
                                                    kic M3 = kic.M(nl9.class);
                                                    M3.H = stargiftattributebackdrop;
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
                                                String M02 = ki6.M0(2131749953, null);
                                                int i8 = ql9.b;
                                                kic M4 = kic.M(ql9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            vjc vjcVar3 = (vjc) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            am9 am9Var4 = im9Var3.c;
                                            boolean isEmpty3 = am9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList2.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = am9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ss9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) am9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i2 = z4;
                                                    } else {
                                                        i2 = num3.intValue();
                                                    }
                                                    int i10 = xl9.b;
                                                    kic M5 = kic.M(xl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = i2;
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
                                                String M03 = ki6.M0(2131749945, null);
                                                int i11 = ql9.b;
                                                kic M6 = kic.M(ql9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            anc ancVar = new anc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i2 = 0;
                                    v06 v06Var2 = v06Var;
                                    im9 im9Var3 = im9Var2;
                                    kic kicVar = (kic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) kicVar.H).document.id;
                                            boolean contains = im9Var3.c.k.contains(Long.valueOf(j));
                                            am9 am9Var2 = im9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = am9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = am9Var2.g;
                                                    int size = arrayList2.size();
                                                    while (i2 < size) {
                                                        Object obj3 = arrayList2.get(i2);
                                                        i2++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                am9Var2.k.remove(Long.valueOf(j));
                                            }
                                            am9Var2.r();
                                            v06Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) kicVar.H).backdrop_id;
                                            boolean contains2 = im9Var3.c.l.contains(Integer.valueOf(i3));
                                            am9 am9Var3 = im9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = am9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = am9Var3.h;
                                                    int size2 = arrayList3.size();
                                                    while (i2 < size2) {
                                                        Object obj4 = arrayList3.get(i2);
                                                        i2++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            } else {
                                                am9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            am9Var3.r();
                                            v06Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) kicVar.H).document.id;
                                            boolean contains3 = im9Var3.c.m.contains(Long.valueOf(j3));
                                            am9 am9Var4 = im9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = am9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = am9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i2 < size3) {
                                                        Object obj5 = arrayList4.get(i2);
                                                        i2++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                am9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            am9Var4.r();
                                            v06Var2.v();
                                            return;
                                    }
                                }
                            };
                            cyb cybVar = jm9Var.H0;
                            Context context2 = context;
                            e64 e64Var = new e64(context2, i, 0, false, vmcVar, ancVar, null, cybVar, (byte) 1);
                            e64Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232764);
                            izb.s(imageView, gyb.z8, jm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, l3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var = new yw3(context2, jm9Var.H0);
                            yw3Var.setTextSize(1, 16.0f);
                            yw3Var.setInputType(573441);
                            yw3Var.setRawInputType(573441);
                            izb.D(yw3Var, gyb.u6, jm9Var.H0);
                            izb.l(yw3Var, 30, gyb.A6, jm9Var.H0);
                            yw3Var.setCursorSize(bm.M(19.0f));
                            yw3Var.setCursorWidth(1.5f);
                            yw3Var.setHint(ki6.M0(2131749946, null));
                            izb.X(yw3Var, gyb.y8, jm9Var.H0);
                            yw3Var.setBackground(null);
                            frameLayout.addView(yw3Var, l3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var.addTextChangedListener(new b00(strArr, e64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                v06Var.r(frameLayout, l3f.o(-1, 44));
                                v06Var.k();
                            }
                            if (!am9Var.k.isEmpty()) {
                                v06Var.b(2131232367, ki6.M0(2131745304, null), new em9(im9Var2, (byte) 0), false);
                            }
                            v06Var.q(e64Var);
                            v06Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        am9 am9Var2 = im9Var2.c;
                        if (!am9Var2.h.isEmpty()) {
                            final v06 v06Var2 = new v06(jm9Var.c, jm9Var.H0, jm9Var.T1, false, true, false);
                            v06Var2.t = false;
                            v06Var2.q0 = true;
                            v06Var2.d0(0.0f, bm.M(-8.0f));
                            v06Var2.i0 = true;
                            v06Var2.p = new uo1(v06Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(am9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    im9 im9Var3 = im9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = jm9Var.a;
                            vmc vmcVar2 = new vmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    im9 im9Var3 = im9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            vjc vjcVar = (vjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            am9 am9Var22 = im9Var3.c;
                                            boolean isEmpty = am9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList22.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = am9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ss9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) am9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ul9.b;
                                                    kic M = kic.M(ul9.class);
                                                    M.H = stargiftattributemodel;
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
                                                String M0 = ki6.M0(2131749947, null);
                                                int i5 = ql9.b;
                                                kic M2 = kic.M(ql9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            vjc vjcVar2 = (vjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            am9 am9Var3 = im9Var3.c;
                                            boolean isEmpty2 = am9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = am9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ss9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) am9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nl9.b;
                                                    kic M3 = kic.M(nl9.class);
                                                    M3.H = stargiftattributebackdrop;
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
                                                String M02 = ki6.M0(2131749953, null);
                                                int i8 = ql9.b;
                                                kic M4 = kic.M(ql9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            vjc vjcVar3 = (vjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            am9 am9Var4 = im9Var3.c;
                                            boolean isEmpty3 = am9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = am9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ss9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) am9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xl9.b;
                                                    kic M5 = kic.M(xl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = i22;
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
                                                String M03 = ki6.M0(2131749945, null);
                                                int i11 = ql9.b;
                                                kic M6 = kic.M(ql9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            anc ancVar2 = new anc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    v06 v06Var22 = v06Var2;
                                    im9 im9Var3 = im9Var2;
                                    kic kicVar = (kic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) kicVar.H).document.id;
                                            boolean contains = im9Var3.c.k.contains(Long.valueOf(j));
                                            am9 am9Var22 = im9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = am9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = am9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                am9Var22.k.remove(Long.valueOf(j));
                                            }
                                            am9Var22.r();
                                            v06Var22.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) kicVar.H).backdrop_id;
                                            boolean contains2 = im9Var3.c.l.contains(Integer.valueOf(i3));
                                            am9 am9Var3 = im9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = am9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = am9Var3.h;
                                                    int size2 = arrayList3.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList3.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i3) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i3));
                                                }
                                            } else {
                                                am9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            am9Var3.r();
                                            v06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) kicVar.H).document.id;
                                            boolean contains3 = im9Var3.c.m.contains(Long.valueOf(j3));
                                            am9 am9Var4 = im9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = am9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = am9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                am9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            am9Var4.r();
                                            v06Var22.v();
                                            return;
                                    }
                                }
                            };
                            cyb cybVar2 = jm9Var.H0;
                            Context context3 = context;
                            e64 e64Var2 = new e64(context3, i2, 0, false, vmcVar2, ancVar2, null, cybVar2, (byte) 2);
                            e64Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232764);
                            izb.s(imageView2, gyb.z8, jm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, l3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var2 = new yw3(context3, jm9Var.H0);
                            yw3Var2.setTextSize(1, 16.0f);
                            yw3Var2.setInputType(573441);
                            yw3Var2.setRawInputType(573441);
                            izb.D(yw3Var2, gyb.u6, jm9Var.H0);
                            izb.l(yw3Var2, 30, gyb.A6, jm9Var.H0);
                            yw3Var2.setCursorSize(bm.M(19.0f));
                            yw3Var2.setCursorWidth(1.5f);
                            yw3Var2.setHint(ki6.M0(2131749946, null));
                            izb.X(yw3Var2, gyb.y8, jm9Var.H0);
                            yw3Var2.setBackground(null);
                            frameLayout2.addView(yw3Var2, l3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var2.addTextChangedListener(new b00(strArr2, e64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                v06Var2.r(frameLayout2, l3f.o(-1, 44));
                                v06Var2.k();
                            }
                            if (!am9Var2.l.isEmpty()) {
                                v06Var2.b(2131232367, ki6.M0(2131745304, null), new em9(im9Var2, (byte) 1), false);
                            }
                            v06Var2.q(e64Var2);
                            v06Var2.c0();
                            return;
                        }
                        return;
                    default:
                        am9 am9Var3 = im9Var2.c;
                        if (!am9Var3.i.isEmpty()) {
                            final v06 v06Var3 = new v06(jm9Var.c, jm9Var.H0, jm9Var.U1, false, true, false);
                            v06Var3.t = false;
                            v06Var3.q0 = true;
                            v06Var3.d0(0.0f, bm.M(-8.0f));
                            v06Var3.i0 = true;
                            v06Var3.p = new uo1(v06Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(am9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    im9 im9Var3 = im9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = jm9Var.a;
                            vmc vmcVar3 = new vmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    im9 im9Var3 = im9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            vjc vjcVar = (vjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            am9 am9Var22 = im9Var3.c;
                                            boolean isEmpty = am9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = am9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ss9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) am9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ul9.b;
                                                    kic M = kic.M(ul9.class);
                                                    M.H = stargiftattributemodel;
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
                                                String M0 = ki6.M0(2131749947, null);
                                                int i5 = ql9.b;
                                                kic M2 = kic.M(ql9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            vjc vjcVar2 = (vjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            am9 am9Var32 = im9Var3.c;
                                            boolean isEmpty2 = am9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = am9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ss9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) am9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nl9.b;
                                                    kic M3 = kic.M(nl9.class);
                                                    M3.H = stargiftattributebackdrop;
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
                                                String M02 = ki6.M0(2131749953, null);
                                                int i8 = ql9.b;
                                                kic M4 = kic.M(ql9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            vjc vjcVar3 = (vjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            am9 am9Var4 = im9Var3.c;
                                            boolean isEmpty3 = am9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = am9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ss9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) am9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xl9.b;
                                                    kic M5 = kic.M(xl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = i22;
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
                                                String M03 = ki6.M0(2131749945, null);
                                                int i11 = ql9.b;
                                                kic M6 = kic.M(ql9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            anc ancVar3 = new anc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    v06 v06Var22 = v06Var3;
                                    im9 im9Var3 = im9Var2;
                                    kic kicVar = (kic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) kicVar.H).document.id;
                                            boolean contains = im9Var3.c.k.contains(Long.valueOf(j));
                                            am9 am9Var22 = im9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = am9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = am9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                am9Var22.k.remove(Long.valueOf(j));
                                            }
                                            am9Var22.r();
                                            v06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) kicVar.H).backdrop_id;
                                            boolean contains2 = im9Var3.c.l.contains(Integer.valueOf(i32));
                                            am9 am9Var32 = im9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = am9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = am9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                am9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            am9Var32.r();
                                            v06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) kicVar.H).document.id;
                                            boolean contains3 = im9Var3.c.m.contains(Long.valueOf(j3));
                                            am9 am9Var4 = im9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = am9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = am9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                am9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            am9Var4.r();
                                            v06Var22.v();
                                            return;
                                    }
                                }
                            };
                            cyb cybVar3 = jm9Var.H0;
                            Context context4 = context;
                            e64 e64Var3 = new e64(context4, i3, 0, false, vmcVar3, ancVar3, null, cybVar3, (byte) 3);
                            e64Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232764);
                            izb.s(imageView3, gyb.z8, jm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, l3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var3 = new yw3(context4, jm9Var.H0);
                            yw3Var3.setTextSize(1, 16.0f);
                            yw3Var3.setInputType(573441);
                            yw3Var3.setRawInputType(573441);
                            izb.D(yw3Var3, gyb.u6, jm9Var.H0);
                            izb.l(yw3Var3, 30, gyb.A6, jm9Var.H0);
                            yw3Var3.setCursorSize(bm.M(19.0f));
                            yw3Var3.setCursorWidth(1.5f);
                            yw3Var3.setHint(ki6.M0(2131749946, null));
                            izb.X(yw3Var3, gyb.y8, jm9Var.H0);
                            yw3Var3.setBackground(null);
                            frameLayout3.addView(yw3Var3, l3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var3.addTextChangedListener(new b00(strArr3, e64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                v06Var3.r(frameLayout3, l3f.o(-1, 44));
                                v06Var3.k();
                            }
                            if (!am9Var3.m.isEmpty()) {
                                v06Var3.b(2131232367, ki6.M0(2131745304, null), new em9(im9Var2, (byte) 2), false);
                            }
                            v06Var3.q(e64Var3);
                            v06Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        sl9 sl9Var3 = new sl9(context, this.H0);
        this.T1 = sl9Var3;
        sl9Var3.setValue(ki6.M0(2131750339, null));
        linearLayout.addView(sl9Var3, l3f.t(-2, -2, 16, 0, 0, 6, 0));
        sl9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final jm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final im9 im9Var2 = im9Var;
                jm9 jm9Var = this.b;
                switch (b) {
                    case 0:
                        am9 am9Var = im9Var2.c;
                        if (!am9Var.g.isEmpty()) {
                            final v06 v06Var = new v06(jm9Var.c, jm9Var.H0, jm9Var.S1, false, true, false);
                            v06Var.t = false;
                            v06Var.q0 = true;
                            v06Var.d0(0.0f, bm.M(-8.0f));
                            v06Var.i0 = true;
                            v06Var.p = new uo1(v06Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(am9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    im9 im9Var3 = im9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = jm9Var.a;
                            vmc vmcVar = new vmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    im9 im9Var3 = im9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            vjc vjcVar = (vjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            am9 am9Var22 = im9Var3.c;
                                            boolean isEmpty = am9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = am9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ss9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) am9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ul9.b;
                                                    kic M = kic.M(ul9.class);
                                                    M.H = stargiftattributemodel;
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
                                                String M0 = ki6.M0(2131749947, null);
                                                int i5 = ql9.b;
                                                kic M2 = kic.M(ql9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            vjc vjcVar2 = (vjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            am9 am9Var32 = im9Var3.c;
                                            boolean isEmpty2 = am9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = am9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ss9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) am9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nl9.b;
                                                    kic M3 = kic.M(nl9.class);
                                                    M3.H = stargiftattributebackdrop;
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
                                                String M02 = ki6.M0(2131749953, null);
                                                int i8 = ql9.b;
                                                kic M4 = kic.M(ql9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            vjc vjcVar3 = (vjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            am9 am9Var4 = im9Var3.c;
                                            boolean isEmpty3 = am9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = am9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ss9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) am9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xl9.b;
                                                    kic M5 = kic.M(xl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = i22;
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
                                                String M03 = ki6.M0(2131749945, null);
                                                int i11 = ql9.b;
                                                kic M6 = kic.M(ql9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            anc ancVar = new anc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    v06 v06Var22 = v06Var;
                                    im9 im9Var3 = im9Var2;
                                    kic kicVar = (kic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) kicVar.H).document.id;
                                            boolean contains = im9Var3.c.k.contains(Long.valueOf(j));
                                            am9 am9Var22 = im9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = am9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = am9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                am9Var22.k.remove(Long.valueOf(j));
                                            }
                                            am9Var22.r();
                                            v06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) kicVar.H).backdrop_id;
                                            boolean contains2 = im9Var3.c.l.contains(Integer.valueOf(i32));
                                            am9 am9Var32 = im9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = am9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = am9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                am9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            am9Var32.r();
                                            v06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) kicVar.H).document.id;
                                            boolean contains3 = im9Var3.c.m.contains(Long.valueOf(j3));
                                            am9 am9Var4 = im9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = am9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = am9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                am9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            am9Var4.r();
                                            v06Var22.v();
                                            return;
                                    }
                                }
                            };
                            cyb cybVar = jm9Var.H0;
                            Context context2 = context;
                            e64 e64Var = new e64(context2, i, 0, false, vmcVar, ancVar, null, cybVar, (byte) 1);
                            e64Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232764);
                            izb.s(imageView, gyb.z8, jm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, l3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var = new yw3(context2, jm9Var.H0);
                            yw3Var.setTextSize(1, 16.0f);
                            yw3Var.setInputType(573441);
                            yw3Var.setRawInputType(573441);
                            izb.D(yw3Var, gyb.u6, jm9Var.H0);
                            izb.l(yw3Var, 30, gyb.A6, jm9Var.H0);
                            yw3Var.setCursorSize(bm.M(19.0f));
                            yw3Var.setCursorWidth(1.5f);
                            yw3Var.setHint(ki6.M0(2131749946, null));
                            izb.X(yw3Var, gyb.y8, jm9Var.H0);
                            yw3Var.setBackground(null);
                            frameLayout.addView(yw3Var, l3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var.addTextChangedListener(new b00(strArr, e64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                v06Var.r(frameLayout, l3f.o(-1, 44));
                                v06Var.k();
                            }
                            if (!am9Var.k.isEmpty()) {
                                v06Var.b(2131232367, ki6.M0(2131745304, null), new em9(im9Var2, (byte) 0), false);
                            }
                            v06Var.q(e64Var);
                            v06Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        am9 am9Var2 = im9Var2.c;
                        if (!am9Var2.h.isEmpty()) {
                            final v06 v06Var2 = new v06(jm9Var.c, jm9Var.H0, jm9Var.T1, false, true, false);
                            v06Var2.t = false;
                            v06Var2.q0 = true;
                            v06Var2.d0(0.0f, bm.M(-8.0f));
                            v06Var2.i0 = true;
                            v06Var2.p = new uo1(v06Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(am9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    im9 im9Var3 = im9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = jm9Var.a;
                            vmc vmcVar2 = new vmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    im9 im9Var3 = im9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            vjc vjcVar = (vjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            am9 am9Var22 = im9Var3.c;
                                            boolean isEmpty = am9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = am9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ss9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) am9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ul9.b;
                                                    kic M = kic.M(ul9.class);
                                                    M.H = stargiftattributemodel;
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
                                                String M0 = ki6.M0(2131749947, null);
                                                int i5 = ql9.b;
                                                kic M2 = kic.M(ql9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            vjc vjcVar2 = (vjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            am9 am9Var32 = im9Var3.c;
                                            boolean isEmpty2 = am9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = am9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ss9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) am9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nl9.b;
                                                    kic M3 = kic.M(nl9.class);
                                                    M3.H = stargiftattributebackdrop;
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
                                                String M02 = ki6.M0(2131749953, null);
                                                int i8 = ql9.b;
                                                kic M4 = kic.M(ql9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            vjc vjcVar3 = (vjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            am9 am9Var4 = im9Var3.c;
                                            boolean isEmpty3 = am9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = am9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ss9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) am9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xl9.b;
                                                    kic M5 = kic.M(xl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = i22;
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
                                                String M03 = ki6.M0(2131749945, null);
                                                int i11 = ql9.b;
                                                kic M6 = kic.M(ql9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            anc ancVar2 = new anc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    v06 v06Var22 = v06Var2;
                                    im9 im9Var3 = im9Var2;
                                    kic kicVar = (kic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) kicVar.H).document.id;
                                            boolean contains = im9Var3.c.k.contains(Long.valueOf(j));
                                            am9 am9Var22 = im9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = am9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = am9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                am9Var22.k.remove(Long.valueOf(j));
                                            }
                                            am9Var22.r();
                                            v06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) kicVar.H).backdrop_id;
                                            boolean contains2 = im9Var3.c.l.contains(Integer.valueOf(i32));
                                            am9 am9Var32 = im9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = am9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = am9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                am9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            am9Var32.r();
                                            v06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) kicVar.H).document.id;
                                            boolean contains3 = im9Var3.c.m.contains(Long.valueOf(j3));
                                            am9 am9Var4 = im9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = am9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = am9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                am9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            am9Var4.r();
                                            v06Var22.v();
                                            return;
                                    }
                                }
                            };
                            cyb cybVar2 = jm9Var.H0;
                            Context context3 = context;
                            e64 e64Var2 = new e64(context3, i2, 0, false, vmcVar2, ancVar2, null, cybVar2, (byte) 2);
                            e64Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232764);
                            izb.s(imageView2, gyb.z8, jm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, l3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var2 = new yw3(context3, jm9Var.H0);
                            yw3Var2.setTextSize(1, 16.0f);
                            yw3Var2.setInputType(573441);
                            yw3Var2.setRawInputType(573441);
                            izb.D(yw3Var2, gyb.u6, jm9Var.H0);
                            izb.l(yw3Var2, 30, gyb.A6, jm9Var.H0);
                            yw3Var2.setCursorSize(bm.M(19.0f));
                            yw3Var2.setCursorWidth(1.5f);
                            yw3Var2.setHint(ki6.M0(2131749946, null));
                            izb.X(yw3Var2, gyb.y8, jm9Var.H0);
                            yw3Var2.setBackground(null);
                            frameLayout2.addView(yw3Var2, l3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var2.addTextChangedListener(new b00(strArr2, e64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                v06Var2.r(frameLayout2, l3f.o(-1, 44));
                                v06Var2.k();
                            }
                            if (!am9Var2.l.isEmpty()) {
                                v06Var2.b(2131232367, ki6.M0(2131745304, null), new em9(im9Var2, (byte) 1), false);
                            }
                            v06Var2.q(e64Var2);
                            v06Var2.c0();
                            return;
                        }
                        return;
                    default:
                        am9 am9Var3 = im9Var2.c;
                        if (!am9Var3.i.isEmpty()) {
                            final v06 v06Var3 = new v06(jm9Var.c, jm9Var.H0, jm9Var.U1, false, true, false);
                            v06Var3.t = false;
                            v06Var3.q0 = true;
                            v06Var3.d0(0.0f, bm.M(-8.0f));
                            v06Var3.i0 = true;
                            v06Var3.p = new uo1(v06Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(am9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    im9 im9Var3 = im9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = jm9Var.a;
                            vmc vmcVar3 = new vmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    im9 im9Var3 = im9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            vjc vjcVar = (vjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            am9 am9Var22 = im9Var3.c;
                                            boolean isEmpty = am9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = am9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ss9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) am9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ul9.b;
                                                    kic M = kic.M(ul9.class);
                                                    M.H = stargiftattributemodel;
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
                                                String M0 = ki6.M0(2131749947, null);
                                                int i5 = ql9.b;
                                                kic M2 = kic.M(ql9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            vjc vjcVar2 = (vjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            am9 am9Var32 = im9Var3.c;
                                            boolean isEmpty2 = am9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = am9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ss9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) am9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nl9.b;
                                                    kic M3 = kic.M(nl9.class);
                                                    M3.H = stargiftattributebackdrop;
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
                                                String M02 = ki6.M0(2131749953, null);
                                                int i8 = ql9.b;
                                                kic M4 = kic.M(ql9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            vjc vjcVar3 = (vjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            am9 am9Var4 = im9Var3.c;
                                            boolean isEmpty3 = am9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = am9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ss9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) am9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xl9.b;
                                                    kic M5 = kic.M(xl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = i22;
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
                                                String M03 = ki6.M0(2131749945, null);
                                                int i11 = ql9.b;
                                                kic M6 = kic.M(ql9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            anc ancVar3 = new anc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    v06 v06Var22 = v06Var3;
                                    im9 im9Var3 = im9Var2;
                                    kic kicVar = (kic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) kicVar.H).document.id;
                                            boolean contains = im9Var3.c.k.contains(Long.valueOf(j));
                                            am9 am9Var22 = im9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = am9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = am9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                am9Var22.k.remove(Long.valueOf(j));
                                            }
                                            am9Var22.r();
                                            v06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) kicVar.H).backdrop_id;
                                            boolean contains2 = im9Var3.c.l.contains(Integer.valueOf(i32));
                                            am9 am9Var32 = im9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = am9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = am9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                am9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            am9Var32.r();
                                            v06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) kicVar.H).document.id;
                                            boolean contains3 = im9Var3.c.m.contains(Long.valueOf(j3));
                                            am9 am9Var4 = im9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = am9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = am9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                am9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            am9Var4.r();
                                            v06Var22.v();
                                            return;
                                    }
                                }
                            };
                            cyb cybVar3 = jm9Var.H0;
                            Context context4 = context;
                            e64 e64Var3 = new e64(context4, i3, 0, false, vmcVar3, ancVar3, null, cybVar3, (byte) 3);
                            e64Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232764);
                            izb.s(imageView3, gyb.z8, jm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, l3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var3 = new yw3(context4, jm9Var.H0);
                            yw3Var3.setTextSize(1, 16.0f);
                            yw3Var3.setInputType(573441);
                            yw3Var3.setRawInputType(573441);
                            izb.D(yw3Var3, gyb.u6, jm9Var.H0);
                            izb.l(yw3Var3, 30, gyb.A6, jm9Var.H0);
                            yw3Var3.setCursorSize(bm.M(19.0f));
                            yw3Var3.setCursorWidth(1.5f);
                            yw3Var3.setHint(ki6.M0(2131749946, null));
                            izb.X(yw3Var3, gyb.y8, jm9Var.H0);
                            yw3Var3.setBackground(null);
                            frameLayout3.addView(yw3Var3, l3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var3.addTextChangedListener(new b00(strArr3, e64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                v06Var3.r(frameLayout3, l3f.o(-1, 44));
                                v06Var3.k();
                            }
                            if (!am9Var3.m.isEmpty()) {
                                v06Var3.b(2131232367, ki6.M0(2131745304, null), new em9(im9Var2, (byte) 2), false);
                            }
                            v06Var3.q(e64Var3);
                            v06Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        sl9 sl9Var4 = new sl9(context, this.H0);
        this.U1 = sl9Var4;
        sl9Var4.setValue(ki6.M0(2131750331, null));
        linearLayout.addView(sl9Var4, l3f.t(-2, -2, 16, 0, 0, 0, 0));
        sl9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final jm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final im9 im9Var2 = im9Var;
                jm9 jm9Var = this.b;
                switch (b) {
                    case 0:
                        am9 am9Var = im9Var2.c;
                        if (!am9Var.g.isEmpty()) {
                            final v06 v06Var = new v06(jm9Var.c, jm9Var.H0, jm9Var.S1, false, true, false);
                            v06Var.t = false;
                            v06Var.q0 = true;
                            v06Var.d0(0.0f, bm.M(-8.0f));
                            v06Var.i0 = true;
                            v06Var.p = new uo1(v06Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(am9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    im9 im9Var3 = im9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = jm9Var.a;
                            vmc vmcVar = new vmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    im9 im9Var3 = im9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            vjc vjcVar = (vjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            am9 am9Var22 = im9Var3.c;
                                            boolean isEmpty = am9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = am9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ss9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) am9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ul9.b;
                                                    kic M = kic.M(ul9.class);
                                                    M.H = stargiftattributemodel;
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
                                                String M0 = ki6.M0(2131749947, null);
                                                int i5 = ql9.b;
                                                kic M2 = kic.M(ql9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            vjc vjcVar2 = (vjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            am9 am9Var32 = im9Var3.c;
                                            boolean isEmpty2 = am9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = am9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ss9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) am9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nl9.b;
                                                    kic M3 = kic.M(nl9.class);
                                                    M3.H = stargiftattributebackdrop;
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
                                                String M02 = ki6.M0(2131749953, null);
                                                int i8 = ql9.b;
                                                kic M4 = kic.M(ql9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            vjc vjcVar3 = (vjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            am9 am9Var4 = im9Var3.c;
                                            boolean isEmpty3 = am9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = am9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ss9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) am9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xl9.b;
                                                    kic M5 = kic.M(xl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = i22;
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
                                                String M03 = ki6.M0(2131749945, null);
                                                int i11 = ql9.b;
                                                kic M6 = kic.M(ql9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            anc ancVar = new anc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    v06 v06Var22 = v06Var;
                                    im9 im9Var3 = im9Var2;
                                    kic kicVar = (kic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) kicVar.H).document.id;
                                            boolean contains = im9Var3.c.k.contains(Long.valueOf(j));
                                            am9 am9Var22 = im9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = am9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = am9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                am9Var22.k.remove(Long.valueOf(j));
                                            }
                                            am9Var22.r();
                                            v06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) kicVar.H).backdrop_id;
                                            boolean contains2 = im9Var3.c.l.contains(Integer.valueOf(i32));
                                            am9 am9Var32 = im9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = am9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = am9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                am9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            am9Var32.r();
                                            v06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) kicVar.H).document.id;
                                            boolean contains3 = im9Var3.c.m.contains(Long.valueOf(j3));
                                            am9 am9Var4 = im9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = am9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = am9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                am9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            am9Var4.r();
                                            v06Var22.v();
                                            return;
                                    }
                                }
                            };
                            cyb cybVar = jm9Var.H0;
                            Context context2 = context;
                            e64 e64Var = new e64(context2, i, 0, false, vmcVar, ancVar, null, cybVar, (byte) 1);
                            e64Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232764);
                            izb.s(imageView, gyb.z8, jm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, l3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var = new yw3(context2, jm9Var.H0);
                            yw3Var.setTextSize(1, 16.0f);
                            yw3Var.setInputType(573441);
                            yw3Var.setRawInputType(573441);
                            izb.D(yw3Var, gyb.u6, jm9Var.H0);
                            izb.l(yw3Var, 30, gyb.A6, jm9Var.H0);
                            yw3Var.setCursorSize(bm.M(19.0f));
                            yw3Var.setCursorWidth(1.5f);
                            yw3Var.setHint(ki6.M0(2131749946, null));
                            izb.X(yw3Var, gyb.y8, jm9Var.H0);
                            yw3Var.setBackground(null);
                            frameLayout.addView(yw3Var, l3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var.addTextChangedListener(new b00(strArr, e64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                v06Var.r(frameLayout, l3f.o(-1, 44));
                                v06Var.k();
                            }
                            if (!am9Var.k.isEmpty()) {
                                v06Var.b(2131232367, ki6.M0(2131745304, null), new em9(im9Var2, (byte) 0), false);
                            }
                            v06Var.q(e64Var);
                            v06Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        am9 am9Var2 = im9Var2.c;
                        if (!am9Var2.h.isEmpty()) {
                            final v06 v06Var2 = new v06(jm9Var.c, jm9Var.H0, jm9Var.T1, false, true, false);
                            v06Var2.t = false;
                            v06Var2.q0 = true;
                            v06Var2.d0(0.0f, bm.M(-8.0f));
                            v06Var2.i0 = true;
                            v06Var2.p = new uo1(v06Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(am9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    im9 im9Var3 = im9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = jm9Var.a;
                            vmc vmcVar2 = new vmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    im9 im9Var3 = im9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            vjc vjcVar = (vjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            am9 am9Var22 = im9Var3.c;
                                            boolean isEmpty = am9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = am9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ss9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) am9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ul9.b;
                                                    kic M = kic.M(ul9.class);
                                                    M.H = stargiftattributemodel;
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
                                                String M0 = ki6.M0(2131749947, null);
                                                int i5 = ql9.b;
                                                kic M2 = kic.M(ql9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            vjc vjcVar2 = (vjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            am9 am9Var32 = im9Var3.c;
                                            boolean isEmpty2 = am9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = am9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ss9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) am9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nl9.b;
                                                    kic M3 = kic.M(nl9.class);
                                                    M3.H = stargiftattributebackdrop;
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
                                                String M02 = ki6.M0(2131749953, null);
                                                int i8 = ql9.b;
                                                kic M4 = kic.M(ql9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            vjc vjcVar3 = (vjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            am9 am9Var4 = im9Var3.c;
                                            boolean isEmpty3 = am9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = am9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ss9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) am9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xl9.b;
                                                    kic M5 = kic.M(xl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = i22;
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
                                                String M03 = ki6.M0(2131749945, null);
                                                int i11 = ql9.b;
                                                kic M6 = kic.M(ql9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            anc ancVar2 = new anc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    v06 v06Var22 = v06Var2;
                                    im9 im9Var3 = im9Var2;
                                    kic kicVar = (kic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) kicVar.H).document.id;
                                            boolean contains = im9Var3.c.k.contains(Long.valueOf(j));
                                            am9 am9Var22 = im9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = am9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = am9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                am9Var22.k.remove(Long.valueOf(j));
                                            }
                                            am9Var22.r();
                                            v06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) kicVar.H).backdrop_id;
                                            boolean contains2 = im9Var3.c.l.contains(Integer.valueOf(i32));
                                            am9 am9Var32 = im9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = am9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = am9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                am9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            am9Var32.r();
                                            v06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) kicVar.H).document.id;
                                            boolean contains3 = im9Var3.c.m.contains(Long.valueOf(j3));
                                            am9 am9Var4 = im9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = am9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = am9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                am9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            am9Var4.r();
                                            v06Var22.v();
                                            return;
                                    }
                                }
                            };
                            cyb cybVar2 = jm9Var.H0;
                            Context context3 = context;
                            e64 e64Var2 = new e64(context3, i2, 0, false, vmcVar2, ancVar2, null, cybVar2, (byte) 2);
                            e64Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232764);
                            izb.s(imageView2, gyb.z8, jm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, l3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var2 = new yw3(context3, jm9Var.H0);
                            yw3Var2.setTextSize(1, 16.0f);
                            yw3Var2.setInputType(573441);
                            yw3Var2.setRawInputType(573441);
                            izb.D(yw3Var2, gyb.u6, jm9Var.H0);
                            izb.l(yw3Var2, 30, gyb.A6, jm9Var.H0);
                            yw3Var2.setCursorSize(bm.M(19.0f));
                            yw3Var2.setCursorWidth(1.5f);
                            yw3Var2.setHint(ki6.M0(2131749946, null));
                            izb.X(yw3Var2, gyb.y8, jm9Var.H0);
                            yw3Var2.setBackground(null);
                            frameLayout2.addView(yw3Var2, l3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var2.addTextChangedListener(new b00(strArr2, e64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                v06Var2.r(frameLayout2, l3f.o(-1, 44));
                                v06Var2.k();
                            }
                            if (!am9Var2.l.isEmpty()) {
                                v06Var2.b(2131232367, ki6.M0(2131745304, null), new em9(im9Var2, (byte) 1), false);
                            }
                            v06Var2.q(e64Var2);
                            v06Var2.c0();
                            return;
                        }
                        return;
                    default:
                        am9 am9Var3 = im9Var2.c;
                        if (!am9Var3.i.isEmpty()) {
                            final v06 v06Var3 = new v06(jm9Var.c, jm9Var.H0, jm9Var.U1, false, true, false);
                            v06Var3.t = false;
                            v06Var3.q0 = true;
                            v06Var3.d0(0.0f, bm.M(-8.0f));
                            v06Var3.i0 = true;
                            v06Var3.p = new uo1(v06Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(am9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    im9 im9Var3 = im9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) im9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) im9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) im9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = jm9Var.a;
                            vmc vmcVar3 = new vmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    im9 im9Var3 = im9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            vjc vjcVar = (vjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            am9 am9Var22 = im9Var3.c;
                                            boolean isEmpty = am9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = am9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ss9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) am9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = ul9.b;
                                                    kic M = kic.M(ul9.class);
                                                    M.H = stargiftattributemodel;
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
                                                String M0 = ki6.M0(2131749947, null);
                                                int i5 = ql9.b;
                                                kic M2 = kic.M(ql9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            vjc vjcVar2 = (vjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            am9 am9Var32 = im9Var3.c;
                                            boolean isEmpty2 = am9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = am9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ss9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) am9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nl9.b;
                                                    kic M3 = kic.M(nl9.class);
                                                    M3.H = stargiftattributebackdrop;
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
                                                String M02 = ki6.M0(2131749953, null);
                                                int i8 = ql9.b;
                                                kic M4 = kic.M(ql9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            vjc vjcVar3 = (vjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            am9 am9Var4 = im9Var3.c;
                                            boolean isEmpty3 = am9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = am9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ss9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) am9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xl9.b;
                                                    kic M5 = kic.M(xl9.class);
                                                    M5.H = stargiftattributepattern;
                                                    M5.m = lowerCase3;
                                                    M5.A = i22;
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
                                                String M03 = ki6.M0(2131749945, null);
                                                int i11 = ql9.b;
                                                kic M6 = kic.M(ql9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            anc ancVar3 = new anc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    v06 v06Var22 = v06Var3;
                                    im9 im9Var3 = im9Var2;
                                    kic kicVar = (kic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) kicVar.H).document.id;
                                            boolean contains = im9Var3.c.k.contains(Long.valueOf(j));
                                            am9 am9Var22 = im9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = am9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = am9Var22.g;
                                                    int size = arrayList22.size();
                                                    while (i22 < size) {
                                                        Object obj3 = arrayList22.get(i22);
                                                        i22++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                am9Var22.k.remove(Long.valueOf(j));
                                            }
                                            am9Var22.r();
                                            v06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) kicVar.H).backdrop_id;
                                            boolean contains2 = im9Var3.c.l.contains(Integer.valueOf(i32));
                                            am9 am9Var32 = im9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = am9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = am9Var32.h;
                                                    int size2 = arrayList32.size();
                                                    while (i22 < size2) {
                                                        Object obj4 = arrayList32.get(i22);
                                                        i22++;
                                                        int i4 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i4 != i32) {
                                                            hashSet2.add(Integer.valueOf(i4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i32));
                                                }
                                            } else {
                                                am9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            am9Var32.r();
                                            v06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) kicVar.H).document.id;
                                            boolean contains3 = im9Var3.c.m.contains(Long.valueOf(j3));
                                            am9 am9Var4 = im9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = am9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = am9Var4.i;
                                                    int size3 = arrayList4.size();
                                                    while (i22 < size3) {
                                                        Object obj5 = arrayList4.get(i22);
                                                        i22++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                am9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            am9Var4.r();
                                            v06Var22.v();
                                            return;
                                    }
                                }
                            };
                            cyb cybVar3 = jm9Var.H0;
                            Context context4 = context;
                            e64 e64Var3 = new e64(context4, i3, 0, false, vmcVar3, ancVar3, null, cybVar3, (byte) 3);
                            e64Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232764);
                            izb.s(imageView3, gyb.z8, jm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, l3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            yw3 yw3Var3 = new yw3(context4, jm9Var.H0);
                            yw3Var3.setTextSize(1, 16.0f);
                            yw3Var3.setInputType(573441);
                            yw3Var3.setRawInputType(573441);
                            izb.D(yw3Var3, gyb.u6, jm9Var.H0);
                            izb.l(yw3Var3, 30, gyb.A6, jm9Var.H0);
                            yw3Var3.setCursorSize(bm.M(19.0f));
                            yw3Var3.setCursorWidth(1.5f);
                            yw3Var3.setHint(ki6.M0(2131749946, null));
                            izb.X(yw3Var3, gyb.y8, jm9Var.H0);
                            yw3Var3.setBackground(null);
                            frameLayout3.addView(yw3Var3, l3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            yw3Var3.addTextChangedListener(new b00(strArr3, e64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                v06Var3.r(frameLayout3, l3f.o(-1, 44));
                                v06Var3.k();
                            }
                            if (!am9Var3.m.isEmpty()) {
                                v06Var3.b(2131232367, ki6.M0(2131745304, null), new em9(im9Var2, (byte) 2), false);
                            }
                            v06Var3.q(e64Var3);
                            v06Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        dc5 dc5Var = new dc5(3);
        dc5Var.O = new is1(this, (byte) 14);
        this.j1.setLayoutManager(dc5Var);
        this.j1.setOnItemClickListener(new se8(this, im9Var, (byte) 22));
        this.j1.setPadding(bm.M(8.0f) + this.s0, 0, bm.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new cp7(this, (byte) 15));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        this.j1.setItemSelectorColorProvider(new ld8((byte) 24));
        e3b e3bVar = new e3b(context);
        this.V1 = e3bVar;
        int M = bm.M(20.0f);
        int M2 = bm.M(9.0f);
        e3bVar.h = M;
        e3bVar.n = M2;
        e3bVar.setRoundRadius(bm.M(22.0f));
        e3bVar.setFullRect(true);
        bm.n2(new kp9(e3bVar, (byte) 10), 12.0f, 12, new ArrayList());
        e3bVar.setPivotY(0.0f);
        this.c.addView(e3bVar, l3f.e(-1, -2, 55));
        this.d2.O(false);
        im9Var.d = new fm9(this, (byte) 1);
    }

    @Override
    public final fg9 B0(gg9 gg9Var) {
        zb zbVar = new zb(this, gg9Var, getContext(), this.a, new ir8(this, (byte) 11), this.H0, (byte) 3);
        this.d2 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence E0() {
        String str = this.O1;
        if (str != null) {
            return str;
        }
        return ki6.M0(2131749705, null);
    }

    @Override
    public final void J0(float f) {
        float y = this.b.getY() + f;
        e3b e3bVar = this.V1;
        float measuredHeight = y - e3bVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + bm.M(8.0f)) / e3bVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / bm.O(128.0f))));
        }
        e3bVar.setScaleX(l);
        e3bVar.setScaleY(l);
        e3bVar.setAlpha(bm.A1(l, 0.5f, 1.0f));
        e3bVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int T;
        kic G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            gg9 gg9Var = this.j1;
            if (i >= gg9Var.getChildCount()) {
                break;
            }
            View childAt = gg9Var.getChildAt(i);
            if ((childAt instanceof ro4) && (T = RecyclerView.T(childAt) - 1) >= 0 && (G = this.d2.G(T)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        im9 im9Var = this.P1;
        if (z) {
            im9Var.b.a();
        }
        if (z2) {
            im9Var.c.q(false);
        }
    }
}
