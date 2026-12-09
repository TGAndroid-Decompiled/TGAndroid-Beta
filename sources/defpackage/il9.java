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
public final class il9 extends wz0 {
    public static final int b2 = 0;
    public final String O1;
    public final hl9 P1;
    public final HorizontalScrollView Q1;
    public final sk9 R1;
    public final sk9 S1;
    public final sk9 T1;
    public final sk9 U1;
    public final s1b V1;
    public j82 W1;
    public final HashSet X1;
    public boolean Y1;
    public zb Z1;
    public boolean a2;

    public il9(final Context context, String str, final hl9 hl9Var) {
        super(2, (iwb) null, context, false);
        this.X1 = new HashSet();
        this.A1 = bm.M(12.0f);
        G();
        this.O1 = str;
        this.P1 = hl9Var;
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
        sk9 sk9Var = new sk9(context, this.H0);
        this.R1 = sk9Var;
        sk9Var.setSorting(hl9Var.c.q);
        linearLayout.addView(sk9Var, k1f.t(-2, -2, 16, 0, 0, 6, 0));
        sk9Var.setOnClickListener(new px8(this, hl9Var, (byte) 8));
        sk9 sk9Var2 = new sk9(context, this.H0);
        this.S1 = sk9Var2;
        sk9Var2.setValue(kh6.M0(2131750341, null));
        linearLayout.addView(sk9Var2, k1f.t(-2, -2, 16, 0, 0, 6, 0));
        sk9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final il9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final hl9 hl9Var2 = hl9Var;
                il9 il9Var = this.b;
                switch (b) {
                    case 0:
                        al9 al9Var = hl9Var2.c;
                        if (!al9Var.g.isEmpty()) {
                            final wz5 wz5Var = new wz5(il9Var.c, il9Var.H0, il9Var.S1, false, true, false);
                            wz5Var.t = false;
                            wz5Var.q0 = true;
                            wz5Var.d0(0.0f, bm.M(-8.0f));
                            wz5Var.i0 = true;
                            wz5Var.p = new zo1(wz5Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(al9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    hl9 hl9Var3 = hl9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = il9Var.a;
                            zkc zkcVar = new zkc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i2;
                                    byte b3 = r4;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    hl9 hl9Var3 = hl9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            bic bicVar = (bic) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            al9 al9Var2 = hl9Var3.c;
                                            boolean isEmpty = al9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = al9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || op9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) al9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = uk9.b;
                                                    sgc L = sgc.L(uk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    L.M(z2);
                                                    arrayList3.add(L);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = kh6.M0(2131749950, null);
                                                int i5 = qk9.b;
                                                sgc L2 = sgc.L(qk9.class);
                                                L2.m = M0;
                                                arrayList3.add(L2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            bic bicVar2 = (bic) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            al9 al9Var3 = hl9Var3.c;
                                            boolean isEmpty2 = al9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList2.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = al9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || op9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) al9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nk9.b;
                                                    sgc L4 = sgc.L(nk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = kh6.M0(2131749956, null);
                                                int i8 = qk9.b;
                                                sgc L5 = sgc.L(qk9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            bic bicVar3 = (bic) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            al9 al9Var4 = hl9Var3.c;
                                            boolean isEmpty3 = al9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList2.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = al9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || op9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) al9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i2 = z4;
                                                    } else {
                                                        i2 = num3.intValue();
                                                    }
                                                    int i10 = xk9.b;
                                                    sgc L6 = sgc.L(xk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = i2;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = kh6.M0(2131749948, null);
                                                int i11 = qk9.b;
                                                sgc L7 = sgc.L(qk9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            elc elcVar = new elc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i2 = 0;
                                    wz5 wz5Var2 = wz5Var;
                                    hl9 hl9Var3 = hl9Var2;
                                    sgc sgcVar = (sgc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) sgcVar.H).document.id;
                                            boolean contains = hl9Var3.c.k.contains(Long.valueOf(j));
                                            al9 al9Var2 = hl9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = al9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = al9Var2.g;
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
                                                al9Var2.k.remove(Long.valueOf(j));
                                            }
                                            al9Var2.s();
                                            wz5Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) sgcVar.H).backdrop_id;
                                            boolean contains2 = hl9Var3.c.l.contains(Integer.valueOf(i3));
                                            al9 al9Var3 = hl9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = al9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = al9Var3.h;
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
                                                al9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            al9Var3.s();
                                            wz5Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) sgcVar.H).document.id;
                                            boolean contains3 = hl9Var3.c.m.contains(Long.valueOf(j3));
                                            al9 al9Var4 = hl9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = al9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = al9Var4.i;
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
                                                al9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            al9Var4.s();
                                            wz5Var2.v();
                                            return;
                                    }
                                }
                            };
                            iwb iwbVar = il9Var.H0;
                            Context context2 = context;
                            p54 p54Var = new p54(context2, i, 0, false, zkcVar, elcVar, null, iwbVar, (byte) 1);
                            p54Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232764);
                            lxb.s(imageView, nwb.F8, il9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, k1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            jw3 jw3Var = new jw3(context2, il9Var.H0);
                            jw3Var.setTextSize(1, 16.0f);
                            jw3Var.setInputType(573441);
                            jw3Var.setRawInputType(573441);
                            lxb.D(jw3Var, nwb.A6, il9Var.H0);
                            lxb.l(jw3Var, 30, nwb.G6, il9Var.H0);
                            jw3Var.setCursorSize(bm.M(19.0f));
                            jw3Var.setCursorWidth(1.5f);
                            jw3Var.setHint(kh6.M0(2131749949, null));
                            lxb.X(jw3Var, nwb.E8, il9Var.H0);
                            jw3Var.setBackground(null);
                            frameLayout.addView(jw3Var, k1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            jw3Var.addTextChangedListener(new b00(strArr, p54Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                wz5Var.r(frameLayout, k1f.o(-1, 44));
                                wz5Var.k();
                            }
                            if (!al9Var.k.isEmpty()) {
                                wz5Var.b(2131232367, kh6.M0(2131745334, null), new el9(hl9Var2, (byte) 0), false);
                            }
                            wz5Var.q(p54Var);
                            wz5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        al9 al9Var2 = hl9Var2.c;
                        if (!al9Var2.h.isEmpty()) {
                            final wz5 wz5Var2 = new wz5(il9Var.c, il9Var.H0, il9Var.T1, false, true, false);
                            wz5Var2.t = false;
                            wz5Var2.q0 = true;
                            wz5Var2.d0(0.0f, bm.M(-8.0f));
                            wz5Var2.i0 = true;
                            wz5Var2.p = new zo1(wz5Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(al9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    hl9 hl9Var3 = hl9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = il9Var.a;
                            zkc zkcVar2 = new zkc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    hl9 hl9Var3 = hl9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            bic bicVar = (bic) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            al9 al9Var22 = hl9Var3.c;
                                            boolean isEmpty = al9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList22.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = al9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || op9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) al9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = uk9.b;
                                                    sgc L = sgc.L(uk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    L.M(z2);
                                                    arrayList3.add(L);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                String M0 = kh6.M0(2131749950, null);
                                                int i5 = qk9.b;
                                                sgc L2 = sgc.L(qk9.class);
                                                L2.m = M0;
                                                arrayList3.add(L2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            bic bicVar2 = (bic) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            al9 al9Var3 = hl9Var3.c;
                                            boolean isEmpty2 = al9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = al9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || op9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) al9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nk9.b;
                                                    sgc L4 = sgc.L(nk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = kh6.M0(2131749956, null);
                                                int i8 = qk9.b;
                                                sgc L5 = sgc.L(qk9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            bic bicVar3 = (bic) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            al9 al9Var4 = hl9Var3.c;
                                            boolean isEmpty3 = al9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = al9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || op9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) al9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xk9.b;
                                                    sgc L6 = sgc.L(xk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = i22;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = kh6.M0(2131749948, null);
                                                int i11 = qk9.b;
                                                sgc L7 = sgc.L(qk9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            elc elcVar2 = new elc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    wz5 wz5Var22 = wz5Var2;
                                    hl9 hl9Var3 = hl9Var2;
                                    sgc sgcVar = (sgc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) sgcVar.H).document.id;
                                            boolean contains = hl9Var3.c.k.contains(Long.valueOf(j));
                                            al9 al9Var22 = hl9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = al9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = al9Var22.g;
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
                                                al9Var22.k.remove(Long.valueOf(j));
                                            }
                                            al9Var22.s();
                                            wz5Var22.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) sgcVar.H).backdrop_id;
                                            boolean contains2 = hl9Var3.c.l.contains(Integer.valueOf(i3));
                                            al9 al9Var3 = hl9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = al9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = al9Var3.h;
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
                                                al9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            al9Var3.s();
                                            wz5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) sgcVar.H).document.id;
                                            boolean contains3 = hl9Var3.c.m.contains(Long.valueOf(j3));
                                            al9 al9Var4 = hl9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = al9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = al9Var4.i;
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
                                                al9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            al9Var4.s();
                                            wz5Var22.v();
                                            return;
                                    }
                                }
                            };
                            iwb iwbVar2 = il9Var.H0;
                            Context context3 = context;
                            p54 p54Var2 = new p54(context3, i2, 0, false, zkcVar2, elcVar2, null, iwbVar2, (byte) 2);
                            p54Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232764);
                            lxb.s(imageView2, nwb.F8, il9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, k1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            jw3 jw3Var2 = new jw3(context3, il9Var.H0);
                            jw3Var2.setTextSize(1, 16.0f);
                            jw3Var2.setInputType(573441);
                            jw3Var2.setRawInputType(573441);
                            lxb.D(jw3Var2, nwb.A6, il9Var.H0);
                            lxb.l(jw3Var2, 30, nwb.G6, il9Var.H0);
                            jw3Var2.setCursorSize(bm.M(19.0f));
                            jw3Var2.setCursorWidth(1.5f);
                            jw3Var2.setHint(kh6.M0(2131749949, null));
                            lxb.X(jw3Var2, nwb.E8, il9Var.H0);
                            jw3Var2.setBackground(null);
                            frameLayout2.addView(jw3Var2, k1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            jw3Var2.addTextChangedListener(new b00(strArr2, p54Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                wz5Var2.r(frameLayout2, k1f.o(-1, 44));
                                wz5Var2.k();
                            }
                            if (!al9Var2.l.isEmpty()) {
                                wz5Var2.b(2131232367, kh6.M0(2131745334, null), new el9(hl9Var2, (byte) 1), false);
                            }
                            wz5Var2.q(p54Var2);
                            wz5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        al9 al9Var3 = hl9Var2.c;
                        if (!al9Var3.i.isEmpty()) {
                            final wz5 wz5Var3 = new wz5(il9Var.c, il9Var.H0, il9Var.U1, false, true, false);
                            wz5Var3.t = false;
                            wz5Var3.q0 = true;
                            wz5Var3.d0(0.0f, bm.M(-8.0f));
                            wz5Var3.i0 = true;
                            wz5Var3.p = new zo1(wz5Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(al9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    hl9 hl9Var3 = hl9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = il9Var.a;
                            zkc zkcVar3 = new zkc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    hl9 hl9Var3 = hl9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            bic bicVar = (bic) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            al9 al9Var22 = hl9Var3.c;
                                            boolean isEmpty = al9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = al9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || op9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) al9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = uk9.b;
                                                    sgc L = sgc.L(uk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = kh6.M0(2131749950, null);
                                                int i5 = qk9.b;
                                                sgc L2 = sgc.L(qk9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            bic bicVar2 = (bic) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            al9 al9Var32 = hl9Var3.c;
                                            boolean isEmpty2 = al9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = al9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || op9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) al9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nk9.b;
                                                    sgc L4 = sgc.L(nk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = kh6.M0(2131749956, null);
                                                int i8 = qk9.b;
                                                sgc L5 = sgc.L(qk9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            bic bicVar3 = (bic) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            al9 al9Var4 = hl9Var3.c;
                                            boolean isEmpty3 = al9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = al9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || op9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) al9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xk9.b;
                                                    sgc L6 = sgc.L(xk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = i22;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = kh6.M0(2131749948, null);
                                                int i11 = qk9.b;
                                                sgc L7 = sgc.L(qk9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            elc elcVar3 = new elc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    wz5 wz5Var22 = wz5Var3;
                                    hl9 hl9Var3 = hl9Var2;
                                    sgc sgcVar = (sgc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) sgcVar.H).document.id;
                                            boolean contains = hl9Var3.c.k.contains(Long.valueOf(j));
                                            al9 al9Var22 = hl9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = al9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = al9Var22.g;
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
                                                al9Var22.k.remove(Long.valueOf(j));
                                            }
                                            al9Var22.s();
                                            wz5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) sgcVar.H).backdrop_id;
                                            boolean contains2 = hl9Var3.c.l.contains(Integer.valueOf(i32));
                                            al9 al9Var32 = hl9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = al9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = al9Var32.h;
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
                                                al9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            al9Var32.s();
                                            wz5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) sgcVar.H).document.id;
                                            boolean contains3 = hl9Var3.c.m.contains(Long.valueOf(j3));
                                            al9 al9Var4 = hl9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = al9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = al9Var4.i;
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
                                                al9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            al9Var4.s();
                                            wz5Var22.v();
                                            return;
                                    }
                                }
                            };
                            iwb iwbVar3 = il9Var.H0;
                            Context context4 = context;
                            p54 p54Var3 = new p54(context4, i3, 0, false, zkcVar3, elcVar3, null, iwbVar3, (byte) 3);
                            p54Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232764);
                            lxb.s(imageView3, nwb.F8, il9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, k1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            jw3 jw3Var3 = new jw3(context4, il9Var.H0);
                            jw3Var3.setTextSize(1, 16.0f);
                            jw3Var3.setInputType(573441);
                            jw3Var3.setRawInputType(573441);
                            lxb.D(jw3Var3, nwb.A6, il9Var.H0);
                            lxb.l(jw3Var3, 30, nwb.G6, il9Var.H0);
                            jw3Var3.setCursorSize(bm.M(19.0f));
                            jw3Var3.setCursorWidth(1.5f);
                            jw3Var3.setHint(kh6.M0(2131749949, null));
                            lxb.X(jw3Var3, nwb.E8, il9Var.H0);
                            jw3Var3.setBackground(null);
                            frameLayout3.addView(jw3Var3, k1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            jw3Var3.addTextChangedListener(new b00(strArr3, p54Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                wz5Var3.r(frameLayout3, k1f.o(-1, 44));
                                wz5Var3.k();
                            }
                            if (!al9Var3.m.isEmpty()) {
                                wz5Var3.b(2131232367, kh6.M0(2131745334, null), new el9(hl9Var2, (byte) 2), false);
                            }
                            wz5Var3.q(p54Var3);
                            wz5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        sk9 sk9Var3 = new sk9(context, this.H0);
        this.T1 = sk9Var3;
        sk9Var3.setValue(kh6.M0(2131750342, null));
        linearLayout.addView(sk9Var3, k1f.t(-2, -2, 16, 0, 0, 6, 0));
        sk9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final il9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final hl9 hl9Var2 = hl9Var;
                il9 il9Var = this.b;
                switch (b) {
                    case 0:
                        al9 al9Var = hl9Var2.c;
                        if (!al9Var.g.isEmpty()) {
                            final wz5 wz5Var = new wz5(il9Var.c, il9Var.H0, il9Var.S1, false, true, false);
                            wz5Var.t = false;
                            wz5Var.q0 = true;
                            wz5Var.d0(0.0f, bm.M(-8.0f));
                            wz5Var.i0 = true;
                            wz5Var.p = new zo1(wz5Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(al9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    hl9 hl9Var3 = hl9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = il9Var.a;
                            zkc zkcVar = new zkc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    hl9 hl9Var3 = hl9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            bic bicVar = (bic) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            al9 al9Var22 = hl9Var3.c;
                                            boolean isEmpty = al9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = al9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || op9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) al9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = uk9.b;
                                                    sgc L = sgc.L(uk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = kh6.M0(2131749950, null);
                                                int i5 = qk9.b;
                                                sgc L2 = sgc.L(qk9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            bic bicVar2 = (bic) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            al9 al9Var32 = hl9Var3.c;
                                            boolean isEmpty2 = al9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = al9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || op9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) al9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nk9.b;
                                                    sgc L4 = sgc.L(nk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = kh6.M0(2131749956, null);
                                                int i8 = qk9.b;
                                                sgc L5 = sgc.L(qk9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            bic bicVar3 = (bic) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            al9 al9Var4 = hl9Var3.c;
                                            boolean isEmpty3 = al9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = al9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || op9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) al9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xk9.b;
                                                    sgc L6 = sgc.L(xk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = i22;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = kh6.M0(2131749948, null);
                                                int i11 = qk9.b;
                                                sgc L7 = sgc.L(qk9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            elc elcVar = new elc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    wz5 wz5Var22 = wz5Var;
                                    hl9 hl9Var3 = hl9Var2;
                                    sgc sgcVar = (sgc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) sgcVar.H).document.id;
                                            boolean contains = hl9Var3.c.k.contains(Long.valueOf(j));
                                            al9 al9Var22 = hl9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = al9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = al9Var22.g;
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
                                                al9Var22.k.remove(Long.valueOf(j));
                                            }
                                            al9Var22.s();
                                            wz5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) sgcVar.H).backdrop_id;
                                            boolean contains2 = hl9Var3.c.l.contains(Integer.valueOf(i32));
                                            al9 al9Var32 = hl9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = al9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = al9Var32.h;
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
                                                al9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            al9Var32.s();
                                            wz5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) sgcVar.H).document.id;
                                            boolean contains3 = hl9Var3.c.m.contains(Long.valueOf(j3));
                                            al9 al9Var4 = hl9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = al9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = al9Var4.i;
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
                                                al9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            al9Var4.s();
                                            wz5Var22.v();
                                            return;
                                    }
                                }
                            };
                            iwb iwbVar = il9Var.H0;
                            Context context2 = context;
                            p54 p54Var = new p54(context2, i, 0, false, zkcVar, elcVar, null, iwbVar, (byte) 1);
                            p54Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232764);
                            lxb.s(imageView, nwb.F8, il9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, k1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            jw3 jw3Var = new jw3(context2, il9Var.H0);
                            jw3Var.setTextSize(1, 16.0f);
                            jw3Var.setInputType(573441);
                            jw3Var.setRawInputType(573441);
                            lxb.D(jw3Var, nwb.A6, il9Var.H0);
                            lxb.l(jw3Var, 30, nwb.G6, il9Var.H0);
                            jw3Var.setCursorSize(bm.M(19.0f));
                            jw3Var.setCursorWidth(1.5f);
                            jw3Var.setHint(kh6.M0(2131749949, null));
                            lxb.X(jw3Var, nwb.E8, il9Var.H0);
                            jw3Var.setBackground(null);
                            frameLayout.addView(jw3Var, k1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            jw3Var.addTextChangedListener(new b00(strArr, p54Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                wz5Var.r(frameLayout, k1f.o(-1, 44));
                                wz5Var.k();
                            }
                            if (!al9Var.k.isEmpty()) {
                                wz5Var.b(2131232367, kh6.M0(2131745334, null), new el9(hl9Var2, (byte) 0), false);
                            }
                            wz5Var.q(p54Var);
                            wz5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        al9 al9Var2 = hl9Var2.c;
                        if (!al9Var2.h.isEmpty()) {
                            final wz5 wz5Var2 = new wz5(il9Var.c, il9Var.H0, il9Var.T1, false, true, false);
                            wz5Var2.t = false;
                            wz5Var2.q0 = true;
                            wz5Var2.d0(0.0f, bm.M(-8.0f));
                            wz5Var2.i0 = true;
                            wz5Var2.p = new zo1(wz5Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(al9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    hl9 hl9Var3 = hl9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = il9Var.a;
                            zkc zkcVar2 = new zkc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    hl9 hl9Var3 = hl9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            bic bicVar = (bic) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            al9 al9Var22 = hl9Var3.c;
                                            boolean isEmpty = al9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = al9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || op9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) al9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = uk9.b;
                                                    sgc L = sgc.L(uk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = kh6.M0(2131749950, null);
                                                int i5 = qk9.b;
                                                sgc L2 = sgc.L(qk9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            bic bicVar2 = (bic) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            al9 al9Var32 = hl9Var3.c;
                                            boolean isEmpty2 = al9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = al9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || op9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) al9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nk9.b;
                                                    sgc L4 = sgc.L(nk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = kh6.M0(2131749956, null);
                                                int i8 = qk9.b;
                                                sgc L5 = sgc.L(qk9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            bic bicVar3 = (bic) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            al9 al9Var4 = hl9Var3.c;
                                            boolean isEmpty3 = al9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = al9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || op9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) al9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xk9.b;
                                                    sgc L6 = sgc.L(xk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = i22;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = kh6.M0(2131749948, null);
                                                int i11 = qk9.b;
                                                sgc L7 = sgc.L(qk9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            elc elcVar2 = new elc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    wz5 wz5Var22 = wz5Var2;
                                    hl9 hl9Var3 = hl9Var2;
                                    sgc sgcVar = (sgc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) sgcVar.H).document.id;
                                            boolean contains = hl9Var3.c.k.contains(Long.valueOf(j));
                                            al9 al9Var22 = hl9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = al9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = al9Var22.g;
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
                                                al9Var22.k.remove(Long.valueOf(j));
                                            }
                                            al9Var22.s();
                                            wz5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) sgcVar.H).backdrop_id;
                                            boolean contains2 = hl9Var3.c.l.contains(Integer.valueOf(i32));
                                            al9 al9Var32 = hl9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = al9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = al9Var32.h;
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
                                                al9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            al9Var32.s();
                                            wz5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) sgcVar.H).document.id;
                                            boolean contains3 = hl9Var3.c.m.contains(Long.valueOf(j3));
                                            al9 al9Var4 = hl9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = al9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = al9Var4.i;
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
                                                al9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            al9Var4.s();
                                            wz5Var22.v();
                                            return;
                                    }
                                }
                            };
                            iwb iwbVar2 = il9Var.H0;
                            Context context3 = context;
                            p54 p54Var2 = new p54(context3, i2, 0, false, zkcVar2, elcVar2, null, iwbVar2, (byte) 2);
                            p54Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232764);
                            lxb.s(imageView2, nwb.F8, il9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, k1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            jw3 jw3Var2 = new jw3(context3, il9Var.H0);
                            jw3Var2.setTextSize(1, 16.0f);
                            jw3Var2.setInputType(573441);
                            jw3Var2.setRawInputType(573441);
                            lxb.D(jw3Var2, nwb.A6, il9Var.H0);
                            lxb.l(jw3Var2, 30, nwb.G6, il9Var.H0);
                            jw3Var2.setCursorSize(bm.M(19.0f));
                            jw3Var2.setCursorWidth(1.5f);
                            jw3Var2.setHint(kh6.M0(2131749949, null));
                            lxb.X(jw3Var2, nwb.E8, il9Var.H0);
                            jw3Var2.setBackground(null);
                            frameLayout2.addView(jw3Var2, k1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            jw3Var2.addTextChangedListener(new b00(strArr2, p54Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                wz5Var2.r(frameLayout2, k1f.o(-1, 44));
                                wz5Var2.k();
                            }
                            if (!al9Var2.l.isEmpty()) {
                                wz5Var2.b(2131232367, kh6.M0(2131745334, null), new el9(hl9Var2, (byte) 1), false);
                            }
                            wz5Var2.q(p54Var2);
                            wz5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        al9 al9Var3 = hl9Var2.c;
                        if (!al9Var3.i.isEmpty()) {
                            final wz5 wz5Var3 = new wz5(il9Var.c, il9Var.H0, il9Var.U1, false, true, false);
                            wz5Var3.t = false;
                            wz5Var3.q0 = true;
                            wz5Var3.d0(0.0f, bm.M(-8.0f));
                            wz5Var3.i0 = true;
                            wz5Var3.p = new zo1(wz5Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(al9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    hl9 hl9Var3 = hl9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = il9Var.a;
                            zkc zkcVar3 = new zkc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    hl9 hl9Var3 = hl9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            bic bicVar = (bic) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            al9 al9Var22 = hl9Var3.c;
                                            boolean isEmpty = al9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = al9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || op9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) al9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = uk9.b;
                                                    sgc L = sgc.L(uk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = kh6.M0(2131749950, null);
                                                int i5 = qk9.b;
                                                sgc L2 = sgc.L(qk9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            bic bicVar2 = (bic) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            al9 al9Var32 = hl9Var3.c;
                                            boolean isEmpty2 = al9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = al9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || op9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) al9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nk9.b;
                                                    sgc L4 = sgc.L(nk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = kh6.M0(2131749956, null);
                                                int i8 = qk9.b;
                                                sgc L5 = sgc.L(qk9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            bic bicVar3 = (bic) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            al9 al9Var4 = hl9Var3.c;
                                            boolean isEmpty3 = al9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = al9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || op9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) al9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xk9.b;
                                                    sgc L6 = sgc.L(xk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = i22;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = kh6.M0(2131749948, null);
                                                int i11 = qk9.b;
                                                sgc L7 = sgc.L(qk9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            elc elcVar3 = new elc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    wz5 wz5Var22 = wz5Var3;
                                    hl9 hl9Var3 = hl9Var2;
                                    sgc sgcVar = (sgc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) sgcVar.H).document.id;
                                            boolean contains = hl9Var3.c.k.contains(Long.valueOf(j));
                                            al9 al9Var22 = hl9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = al9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = al9Var22.g;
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
                                                al9Var22.k.remove(Long.valueOf(j));
                                            }
                                            al9Var22.s();
                                            wz5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) sgcVar.H).backdrop_id;
                                            boolean contains2 = hl9Var3.c.l.contains(Integer.valueOf(i32));
                                            al9 al9Var32 = hl9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = al9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = al9Var32.h;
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
                                                al9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            al9Var32.s();
                                            wz5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) sgcVar.H).document.id;
                                            boolean contains3 = hl9Var3.c.m.contains(Long.valueOf(j3));
                                            al9 al9Var4 = hl9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = al9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = al9Var4.i;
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
                                                al9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            al9Var4.s();
                                            wz5Var22.v();
                                            return;
                                    }
                                }
                            };
                            iwb iwbVar3 = il9Var.H0;
                            Context context4 = context;
                            p54 p54Var3 = new p54(context4, i3, 0, false, zkcVar3, elcVar3, null, iwbVar3, (byte) 3);
                            p54Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232764);
                            lxb.s(imageView3, nwb.F8, il9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, k1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            jw3 jw3Var3 = new jw3(context4, il9Var.H0);
                            jw3Var3.setTextSize(1, 16.0f);
                            jw3Var3.setInputType(573441);
                            jw3Var3.setRawInputType(573441);
                            lxb.D(jw3Var3, nwb.A6, il9Var.H0);
                            lxb.l(jw3Var3, 30, nwb.G6, il9Var.H0);
                            jw3Var3.setCursorSize(bm.M(19.0f));
                            jw3Var3.setCursorWidth(1.5f);
                            jw3Var3.setHint(kh6.M0(2131749949, null));
                            lxb.X(jw3Var3, nwb.E8, il9Var.H0);
                            jw3Var3.setBackground(null);
                            frameLayout3.addView(jw3Var3, k1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            jw3Var3.addTextChangedListener(new b00(strArr3, p54Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                wz5Var3.r(frameLayout3, k1f.o(-1, 44));
                                wz5Var3.k();
                            }
                            if (!al9Var3.m.isEmpty()) {
                                wz5Var3.b(2131232367, kh6.M0(2131745334, null), new el9(hl9Var2, (byte) 2), false);
                            }
                            wz5Var3.q(p54Var3);
                            wz5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        sk9 sk9Var4 = new sk9(context, this.H0);
        this.U1 = sk9Var4;
        sk9Var4.setValue(kh6.M0(2131750334, null));
        linearLayout.addView(sk9Var4, k1f.t(-2, -2, 16, 0, 0, 0, 0));
        sk9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final il9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final hl9 hl9Var2 = hl9Var;
                il9 il9Var = this.b;
                switch (b) {
                    case 0:
                        al9 al9Var = hl9Var2.c;
                        if (!al9Var.g.isEmpty()) {
                            final wz5 wz5Var = new wz5(il9Var.c, il9Var.H0, il9Var.S1, false, true, false);
                            wz5Var.t = false;
                            wz5Var.q0 = true;
                            wz5Var.d0(0.0f, bm.M(-8.0f));
                            wz5Var.i0 = true;
                            wz5Var.p = new zo1(wz5Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(al9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    hl9 hl9Var3 = hl9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = il9Var.a;
                            zkc zkcVar = new zkc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    hl9 hl9Var3 = hl9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            bic bicVar = (bic) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            al9 al9Var22 = hl9Var3.c;
                                            boolean isEmpty = al9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = al9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || op9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) al9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = uk9.b;
                                                    sgc L = sgc.L(uk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = kh6.M0(2131749950, null);
                                                int i5 = qk9.b;
                                                sgc L2 = sgc.L(qk9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            bic bicVar2 = (bic) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            al9 al9Var32 = hl9Var3.c;
                                            boolean isEmpty2 = al9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = al9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || op9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) al9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nk9.b;
                                                    sgc L4 = sgc.L(nk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = kh6.M0(2131749956, null);
                                                int i8 = qk9.b;
                                                sgc L5 = sgc.L(qk9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            bic bicVar3 = (bic) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            al9 al9Var4 = hl9Var3.c;
                                            boolean isEmpty3 = al9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = al9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || op9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) al9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xk9.b;
                                                    sgc L6 = sgc.L(xk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = i22;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = kh6.M0(2131749948, null);
                                                int i11 = qk9.b;
                                                sgc L7 = sgc.L(qk9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            elc elcVar = new elc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    wz5 wz5Var22 = wz5Var;
                                    hl9 hl9Var3 = hl9Var2;
                                    sgc sgcVar = (sgc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) sgcVar.H).document.id;
                                            boolean contains = hl9Var3.c.k.contains(Long.valueOf(j));
                                            al9 al9Var22 = hl9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = al9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = al9Var22.g;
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
                                                al9Var22.k.remove(Long.valueOf(j));
                                            }
                                            al9Var22.s();
                                            wz5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) sgcVar.H).backdrop_id;
                                            boolean contains2 = hl9Var3.c.l.contains(Integer.valueOf(i32));
                                            al9 al9Var32 = hl9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = al9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = al9Var32.h;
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
                                                al9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            al9Var32.s();
                                            wz5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) sgcVar.H).document.id;
                                            boolean contains3 = hl9Var3.c.m.contains(Long.valueOf(j3));
                                            al9 al9Var4 = hl9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = al9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = al9Var4.i;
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
                                                al9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            al9Var4.s();
                                            wz5Var22.v();
                                            return;
                                    }
                                }
                            };
                            iwb iwbVar = il9Var.H0;
                            Context context2 = context;
                            p54 p54Var = new p54(context2, i, 0, false, zkcVar, elcVar, null, iwbVar, (byte) 1);
                            p54Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232764);
                            lxb.s(imageView, nwb.F8, il9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, k1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            jw3 jw3Var = new jw3(context2, il9Var.H0);
                            jw3Var.setTextSize(1, 16.0f);
                            jw3Var.setInputType(573441);
                            jw3Var.setRawInputType(573441);
                            lxb.D(jw3Var, nwb.A6, il9Var.H0);
                            lxb.l(jw3Var, 30, nwb.G6, il9Var.H0);
                            jw3Var.setCursorSize(bm.M(19.0f));
                            jw3Var.setCursorWidth(1.5f);
                            jw3Var.setHint(kh6.M0(2131749949, null));
                            lxb.X(jw3Var, nwb.E8, il9Var.H0);
                            jw3Var.setBackground(null);
                            frameLayout.addView(jw3Var, k1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            jw3Var.addTextChangedListener(new b00(strArr, p54Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                wz5Var.r(frameLayout, k1f.o(-1, 44));
                                wz5Var.k();
                            }
                            if (!al9Var.k.isEmpty()) {
                                wz5Var.b(2131232367, kh6.M0(2131745334, null), new el9(hl9Var2, (byte) 0), false);
                            }
                            wz5Var.q(p54Var);
                            wz5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        al9 al9Var2 = hl9Var2.c;
                        if (!al9Var2.h.isEmpty()) {
                            final wz5 wz5Var2 = new wz5(il9Var.c, il9Var.H0, il9Var.T1, false, true, false);
                            wz5Var2.t = false;
                            wz5Var2.q0 = true;
                            wz5Var2.d0(0.0f, bm.M(-8.0f));
                            wz5Var2.i0 = true;
                            wz5Var2.p = new zo1(wz5Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(al9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    hl9 hl9Var3 = hl9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = il9Var.a;
                            zkc zkcVar2 = new zkc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    hl9 hl9Var3 = hl9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            bic bicVar = (bic) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            al9 al9Var22 = hl9Var3.c;
                                            boolean isEmpty = al9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = al9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || op9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) al9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = uk9.b;
                                                    sgc L = sgc.L(uk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = kh6.M0(2131749950, null);
                                                int i5 = qk9.b;
                                                sgc L2 = sgc.L(qk9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            bic bicVar2 = (bic) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            al9 al9Var32 = hl9Var3.c;
                                            boolean isEmpty2 = al9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = al9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || op9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) al9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nk9.b;
                                                    sgc L4 = sgc.L(nk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = kh6.M0(2131749956, null);
                                                int i8 = qk9.b;
                                                sgc L5 = sgc.L(qk9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            bic bicVar3 = (bic) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            al9 al9Var4 = hl9Var3.c;
                                            boolean isEmpty3 = al9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = al9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || op9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) al9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xk9.b;
                                                    sgc L6 = sgc.L(xk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = i22;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = kh6.M0(2131749948, null);
                                                int i11 = qk9.b;
                                                sgc L7 = sgc.L(qk9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            elc elcVar2 = new elc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    wz5 wz5Var22 = wz5Var2;
                                    hl9 hl9Var3 = hl9Var2;
                                    sgc sgcVar = (sgc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) sgcVar.H).document.id;
                                            boolean contains = hl9Var3.c.k.contains(Long.valueOf(j));
                                            al9 al9Var22 = hl9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = al9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = al9Var22.g;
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
                                                al9Var22.k.remove(Long.valueOf(j));
                                            }
                                            al9Var22.s();
                                            wz5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) sgcVar.H).backdrop_id;
                                            boolean contains2 = hl9Var3.c.l.contains(Integer.valueOf(i32));
                                            al9 al9Var32 = hl9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = al9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = al9Var32.h;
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
                                                al9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            al9Var32.s();
                                            wz5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) sgcVar.H).document.id;
                                            boolean contains3 = hl9Var3.c.m.contains(Long.valueOf(j3));
                                            al9 al9Var4 = hl9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = al9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = al9Var4.i;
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
                                                al9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            al9Var4.s();
                                            wz5Var22.v();
                                            return;
                                    }
                                }
                            };
                            iwb iwbVar2 = il9Var.H0;
                            Context context3 = context;
                            p54 p54Var2 = new p54(context3, i2, 0, false, zkcVar2, elcVar2, null, iwbVar2, (byte) 2);
                            p54Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232764);
                            lxb.s(imageView2, nwb.F8, il9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, k1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            jw3 jw3Var2 = new jw3(context3, il9Var.H0);
                            jw3Var2.setTextSize(1, 16.0f);
                            jw3Var2.setInputType(573441);
                            jw3Var2.setRawInputType(573441);
                            lxb.D(jw3Var2, nwb.A6, il9Var.H0);
                            lxb.l(jw3Var2, 30, nwb.G6, il9Var.H0);
                            jw3Var2.setCursorSize(bm.M(19.0f));
                            jw3Var2.setCursorWidth(1.5f);
                            jw3Var2.setHint(kh6.M0(2131749949, null));
                            lxb.X(jw3Var2, nwb.E8, il9Var.H0);
                            jw3Var2.setBackground(null);
                            frameLayout2.addView(jw3Var2, k1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            jw3Var2.addTextChangedListener(new b00(strArr2, p54Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                wz5Var2.r(frameLayout2, k1f.o(-1, 44));
                                wz5Var2.k();
                            }
                            if (!al9Var2.l.isEmpty()) {
                                wz5Var2.b(2131232367, kh6.M0(2131745334, null), new el9(hl9Var2, (byte) 1), false);
                            }
                            wz5Var2.q(p54Var2);
                            wz5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        al9 al9Var3 = hl9Var2.c;
                        if (!al9Var3.i.isEmpty()) {
                            final wz5 wz5Var3 = new wz5(il9Var.c, il9Var.H0, il9Var.U1, false, true, false);
                            wz5Var3.t = false;
                            wz5Var3.q0 = true;
                            wz5Var3.d0(0.0f, bm.M(-8.0f));
                            wz5Var3.i0 = true;
                            wz5Var3.p = new zo1(wz5Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(al9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    hl9 hl9Var3 = hl9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) hl9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) hl9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) hl9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = il9Var.a;
                            zkc zkcVar3 = new zkc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    hl9 hl9Var3 = hl9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            bic bicVar = (bic) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            al9 al9Var22 = hl9Var3.c;
                                            boolean isEmpty = al9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = al9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || op9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) al9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = uk9.b;
                                                    sgc L = sgc.L(uk9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    L.M(z2);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                String M0 = kh6.M0(2131749950, null);
                                                int i5 = qk9.b;
                                                sgc L2 = sgc.L(qk9.class);
                                                L2.m = M0;
                                                arrayList32.add(L2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            bic bicVar2 = (bic) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            al9 al9Var32 = hl9Var3.c;
                                            boolean isEmpty2 = al9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = al9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || op9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) al9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = nk9.b;
                                                    sgc L4 = sgc.L(nk9.class);
                                                    L4.H = stargiftattributebackdrop;
                                                    L4.m = lowerCase2;
                                                    L4.A = intValue2;
                                                    if (!TextUtils.isEmpty(lowerCase2)) {
                                                        if (!isEmpty2 && !contains2) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L4.M(z3);
                                                    arrayList4.add(L4);
                                                }
                                            }
                                            if (arrayList4.isEmpty()) {
                                                String M02 = kh6.M0(2131749956, null);
                                                int i8 = qk9.b;
                                                sgc L5 = sgc.L(qk9.class);
                                                L5.m = M02;
                                                arrayList4.add(L5);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            bic bicVar3 = (bic) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            al9 al9Var4 = hl9Var3.c;
                                            boolean isEmpty3 = al9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = al9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || op9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) al9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = xk9.b;
                                                    sgc L6 = sgc.L(xk9.class);
                                                    L6.H = stargiftattributepattern;
                                                    L6.m = lowerCase3;
                                                    L6.A = i22;
                                                    if (!TextUtils.isEmpty(lowerCase3)) {
                                                        if (!isEmpty3 && !contains3) {
                                                            z5 = true;
                                                        } else {
                                                            z5 = z4;
                                                        }
                                                    }
                                                    L6.M(z5);
                                                    arrayList5.add(L6);
                                                }
                                                z = z4;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                String M03 = kh6.M0(2131749948, null);
                                                int i11 = qk9.b;
                                                sgc L7 = sgc.L(qk9.class);
                                                L7.m = M03;
                                                arrayList5.add(L7);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            elc elcVar3 = new elc() {
                                @Override
                                public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    wz5 wz5Var22 = wz5Var3;
                                    hl9 hl9Var3 = hl9Var2;
                                    sgc sgcVar = (sgc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) sgcVar.H).document.id;
                                            boolean contains = hl9Var3.c.k.contains(Long.valueOf(j));
                                            al9 al9Var22 = hl9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = al9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = al9Var22.g;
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
                                                al9Var22.k.remove(Long.valueOf(j));
                                            }
                                            al9Var22.s();
                                            wz5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) sgcVar.H).backdrop_id;
                                            boolean contains2 = hl9Var3.c.l.contains(Integer.valueOf(i32));
                                            al9 al9Var32 = hl9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = al9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = al9Var32.h;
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
                                                al9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            al9Var32.s();
                                            wz5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) sgcVar.H).document.id;
                                            boolean contains3 = hl9Var3.c.m.contains(Long.valueOf(j3));
                                            al9 al9Var4 = hl9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = al9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = al9Var4.i;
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
                                                al9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            al9Var4.s();
                                            wz5Var22.v();
                                            return;
                                    }
                                }
                            };
                            iwb iwbVar3 = il9Var.H0;
                            Context context4 = context;
                            p54 p54Var3 = new p54(context4, i3, 0, false, zkcVar3, elcVar3, null, iwbVar3, (byte) 3);
                            p54Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232764);
                            lxb.s(imageView3, nwb.F8, il9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, k1f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            jw3 jw3Var3 = new jw3(context4, il9Var.H0);
                            jw3Var3.setTextSize(1, 16.0f);
                            jw3Var3.setInputType(573441);
                            jw3Var3.setRawInputType(573441);
                            lxb.D(jw3Var3, nwb.A6, il9Var.H0);
                            lxb.l(jw3Var3, 30, nwb.G6, il9Var.H0);
                            jw3Var3.setCursorSize(bm.M(19.0f));
                            jw3Var3.setCursorWidth(1.5f);
                            jw3Var3.setHint(kh6.M0(2131749949, null));
                            lxb.X(jw3Var3, nwb.E8, il9Var.H0);
                            jw3Var3.setBackground(null);
                            frameLayout3.addView(jw3Var3, k1f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            jw3Var3.addTextChangedListener(new b00(strArr3, p54Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                wz5Var3.r(frameLayout3, k1f.o(-1, 44));
                                wz5Var3.k();
                            }
                            if (!al9Var3.m.isEmpty()) {
                                wz5Var3.b(2131232367, kh6.M0(2131745334, null), new el9(hl9Var2, (byte) 2), false);
                            }
                            wz5Var3.q(p54Var3);
                            wz5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        gb5 gb5Var = new gb5(3);
        gb5Var.O = new ls1(this, (byte) 14);
        this.j1.setLayoutManager(gb5Var);
        this.j1.setOnItemClickListener(new gg8(this, hl9Var, (byte) 20));
        this.j1.setPadding(bm.M(8.0f) + this.s0, 0, bm.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new no7(this, (byte) 15));
        je3 je3Var = new je3();
        je3Var.m = false;
        je3Var.C = false;
        je3Var.o(t63.h);
        je3Var.n(350L);
        this.j1.setItemAnimator(je3Var);
        this.j1.setItemSelectorColorProvider(new mc8((byte) 23));
        s1b s1bVar = new s1b(context);
        this.V1 = s1bVar;
        int M = bm.M(20.0f);
        int M2 = bm.M(9.0f);
        s1bVar.h = M;
        s1bVar.n = M2;
        s1bVar.setRoundRadius(bm.M(22.0f));
        s1bVar.setFullRect(true);
        bm.n2(new xx9(s1bVar, (byte) 8), 12.0f, 12, new ArrayList());
        s1bVar.setPivotY(0.0f);
        this.c.addView(s1bVar, k1f.e(-1, -2, 55));
        this.Z1.O(false);
        hl9Var.d = new fl9(this, (byte) 1);
    }

    @Override
    public final gf9 B0(hf9 hf9Var) {
        zb zbVar = new zb(this, hf9Var, getContext(), this.a, new mq8(this, (byte) 11), this.H0, (byte) 3);
        this.Z1 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence E0() {
        String str = this.O1;
        if (str != null) {
            return str;
        }
        return kh6.M0(2131749711, null);
    }

    @Override
    public final void J0(float f) {
        float y = this.b.getY() + f;
        s1b s1bVar = this.V1;
        float measuredHeight = y - s1bVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + bm.M(8.0f)) / s1bVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / bm.O(128.0f))));
        }
        s1bVar.setScaleX(l);
        s1bVar.setScaleY(l);
        s1bVar.setAlpha(bm.A1(l, 0.5f, 1.0f));
        s1bVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int S;
        sgc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            hf9 hf9Var = this.j1;
            if (i >= hf9Var.getChildCount()) {
                break;
            }
            View childAt = hf9Var.getChildAt(i);
            if ((childAt instanceof bo4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.Z1.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        hl9 hl9Var = this.P1;
        if (z) {
            hl9Var.b.a();
        }
        if (z2) {
            hl9Var.c.r(false);
        }
    }
}
