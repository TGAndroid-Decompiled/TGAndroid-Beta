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
public final class gm9 extends wz0 {
    public static final int f2 = 0;
    public final String O1;
    public final fm9 P1;
    public final HorizontalScrollView Q1;
    public final pl9 R1;
    public final pl9 S1;
    public final pl9 T1;
    public final pl9 U1;
    public final b3b V1;
    public boolean W1;
    public l1b X1;
    public a1b Y1;
    public g82 Z1;
    public op1 a2;
    public final HashSet b2;
    public boolean c2;
    public zb d2;
    public boolean e2;

    public gm9(final Context context, String str, final fm9 fm9Var) {
        super(2, (yxb) null, context, false);
        this.b2 = new HashSet();
        this.A1 = bm.M(12.0f);
        G();
        this.O1 = str;
        this.P1 = fm9Var;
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
        pl9 pl9Var = new pl9(context, this.H0);
        this.R1 = pl9Var;
        pl9Var.setSorting(fm9Var.c.q);
        linearLayout.addView(pl9Var, h3f.t(-2, -2, 16, 0, 0, 6, 0));
        pl9Var.setOnClickListener(new ky8(this, fm9Var, (byte) 7));
        pl9 pl9Var2 = new pl9(context, this.H0);
        this.S1 = pl9Var2;
        pl9Var2.setValue(hi6.M0(2131750338, null));
        linearLayout.addView(pl9Var2, h3f.t(-2, -2, 16, 0, 0, 6, 0));
        pl9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final gm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final fm9 fm9Var2 = fm9Var;
                gm9 gm9Var = this.b;
                switch (b) {
                    case 0:
                        xl9 xl9Var = fm9Var2.c;
                        if (!xl9Var.g.isEmpty()) {
                            final s06 s06Var = new s06(gm9Var.c, gm9Var.H0, gm9Var.S1, false, true, false);
                            s06Var.t = false;
                            s06Var.q0 = true;
                            s06Var.d0(0.0f, bm.M(-8.0f));
                            s06Var.i0 = true;
                            s06Var.p = new uo1(s06Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(xl9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fm9 fm9Var3 = fm9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = gm9Var.a;
                            qmc qmcVar = new qmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i2;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    fm9 fm9Var3 = fm9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            rjc rjcVar = (rjc) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            xl9 xl9Var2 = fm9Var3.c;
                                            boolean isEmpty = xl9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = xl9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ps9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) xl9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = rl9.b;
                                                    gic M = gic.M(rl9.class);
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
                                                String M0 = hi6.M0(2131749947, null);
                                                int i5 = nl9.b;
                                                gic M2 = gic.M(nl9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            rjc rjcVar2 = (rjc) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            xl9 xl9Var3 = fm9Var3.c;
                                            boolean isEmpty2 = xl9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList2.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = xl9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ps9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) xl9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = kl9.b;
                                                    gic M3 = gic.M(kl9.class);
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
                                                String M02 = hi6.M0(2131749953, null);
                                                int i8 = nl9.b;
                                                gic M4 = gic.M(nl9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            rjc rjcVar3 = (rjc) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            xl9 xl9Var4 = fm9Var3.c;
                                            boolean isEmpty3 = xl9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList2.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = xl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ps9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) xl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i2 = z4;
                                                    } else {
                                                        i2 = num3.intValue();
                                                    }
                                                    int i10 = ul9.b;
                                                    gic M5 = gic.M(ul9.class);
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
                                                String M03 = hi6.M0(2131749945, null);
                                                int i11 = nl9.b;
                                                gic M6 = gic.M(nl9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            vmc vmcVar = new vmc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i2 = 0;
                                    s06 s06Var2 = s06Var;
                                    fm9 fm9Var3 = fm9Var2;
                                    gic gicVar = (gic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) gicVar.H).document.id;
                                            boolean contains = fm9Var3.c.k.contains(Long.valueOf(j));
                                            xl9 xl9Var2 = fm9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = xl9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = xl9Var2.g;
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
                                                xl9Var2.k.remove(Long.valueOf(j));
                                            }
                                            xl9Var2.r();
                                            s06Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) gicVar.H).backdrop_id;
                                            boolean contains2 = fm9Var3.c.l.contains(Integer.valueOf(i3));
                                            xl9 xl9Var3 = fm9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = xl9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = xl9Var3.h;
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
                                                xl9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            xl9Var3.r();
                                            s06Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) gicVar.H).document.id;
                                            boolean contains3 = fm9Var3.c.m.contains(Long.valueOf(j3));
                                            xl9 xl9Var4 = fm9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = xl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = xl9Var4.i;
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
                                                xl9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            xl9Var4.r();
                                            s06Var2.v();
                                            return;
                                    }
                                }
                            };
                            yxb yxbVar = gm9Var.H0;
                            Context context2 = context;
                            d64 d64Var = new d64(context2, i, 0, false, qmcVar, vmcVar, null, yxbVar, (byte) 1);
                            d64Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232764);
                            ezb.s(imageView, cyb.z8, gm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, h3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xw3 xw3Var = new xw3(context2, gm9Var.H0);
                            xw3Var.setTextSize(1, 16.0f);
                            xw3Var.setInputType(573441);
                            xw3Var.setRawInputType(573441);
                            ezb.D(xw3Var, cyb.u6, gm9Var.H0);
                            ezb.l(xw3Var, 30, cyb.A6, gm9Var.H0);
                            xw3Var.setCursorSize(bm.M(19.0f));
                            xw3Var.setCursorWidth(1.5f);
                            xw3Var.setHint(hi6.M0(2131749946, null));
                            ezb.X(xw3Var, cyb.y8, gm9Var.H0);
                            xw3Var.setBackground(null);
                            frameLayout.addView(xw3Var, h3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xw3Var.addTextChangedListener(new b00(strArr, d64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                s06Var.r(frameLayout, h3f.o(-1, 44));
                                s06Var.k();
                            }
                            if (!xl9Var.k.isEmpty()) {
                                s06Var.b(2131232367, hi6.M0(2131745304, null), new bm9(fm9Var2, (byte) 0), false);
                            }
                            s06Var.q(d64Var);
                            s06Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        xl9 xl9Var2 = fm9Var2.c;
                        if (!xl9Var2.h.isEmpty()) {
                            final s06 s06Var2 = new s06(gm9Var.c, gm9Var.H0, gm9Var.T1, false, true, false);
                            s06Var2.t = false;
                            s06Var2.q0 = true;
                            s06Var2.d0(0.0f, bm.M(-8.0f));
                            s06Var2.i0 = true;
                            s06Var2.p = new uo1(s06Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(xl9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fm9 fm9Var3 = fm9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = gm9Var.a;
                            qmc qmcVar2 = new qmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    fm9 fm9Var3 = fm9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            rjc rjcVar = (rjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            xl9 xl9Var22 = fm9Var3.c;
                                            boolean isEmpty = xl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList22.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = xl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ps9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) xl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = rl9.b;
                                                    gic M = gic.M(rl9.class);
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
                                                String M0 = hi6.M0(2131749947, null);
                                                int i5 = nl9.b;
                                                gic M2 = gic.M(nl9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            rjc rjcVar2 = (rjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            xl9 xl9Var3 = fm9Var3.c;
                                            boolean isEmpty2 = xl9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = xl9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ps9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) xl9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = kl9.b;
                                                    gic M3 = gic.M(kl9.class);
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
                                                String M02 = hi6.M0(2131749953, null);
                                                int i8 = nl9.b;
                                                gic M4 = gic.M(nl9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            rjc rjcVar3 = (rjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            xl9 xl9Var4 = fm9Var3.c;
                                            boolean isEmpty3 = xl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = xl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ps9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) xl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = ul9.b;
                                                    gic M5 = gic.M(ul9.class);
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
                                                String M03 = hi6.M0(2131749945, null);
                                                int i11 = nl9.b;
                                                gic M6 = gic.M(nl9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            vmc vmcVar2 = new vmc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    s06 s06Var22 = s06Var2;
                                    fm9 fm9Var3 = fm9Var2;
                                    gic gicVar = (gic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) gicVar.H).document.id;
                                            boolean contains = fm9Var3.c.k.contains(Long.valueOf(j));
                                            xl9 xl9Var22 = fm9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = xl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = xl9Var22.g;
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
                                                xl9Var22.k.remove(Long.valueOf(j));
                                            }
                                            xl9Var22.r();
                                            s06Var22.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) gicVar.H).backdrop_id;
                                            boolean contains2 = fm9Var3.c.l.contains(Integer.valueOf(i3));
                                            xl9 xl9Var3 = fm9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = xl9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = xl9Var3.h;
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
                                                xl9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            xl9Var3.r();
                                            s06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) gicVar.H).document.id;
                                            boolean contains3 = fm9Var3.c.m.contains(Long.valueOf(j3));
                                            xl9 xl9Var4 = fm9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = xl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = xl9Var4.i;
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
                                                xl9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            xl9Var4.r();
                                            s06Var22.v();
                                            return;
                                    }
                                }
                            };
                            yxb yxbVar2 = gm9Var.H0;
                            Context context3 = context;
                            d64 d64Var2 = new d64(context3, i2, 0, false, qmcVar2, vmcVar2, null, yxbVar2, (byte) 2);
                            d64Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232764);
                            ezb.s(imageView2, cyb.z8, gm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, h3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xw3 xw3Var2 = new xw3(context3, gm9Var.H0);
                            xw3Var2.setTextSize(1, 16.0f);
                            xw3Var2.setInputType(573441);
                            xw3Var2.setRawInputType(573441);
                            ezb.D(xw3Var2, cyb.u6, gm9Var.H0);
                            ezb.l(xw3Var2, 30, cyb.A6, gm9Var.H0);
                            xw3Var2.setCursorSize(bm.M(19.0f));
                            xw3Var2.setCursorWidth(1.5f);
                            xw3Var2.setHint(hi6.M0(2131749946, null));
                            ezb.X(xw3Var2, cyb.y8, gm9Var.H0);
                            xw3Var2.setBackground(null);
                            frameLayout2.addView(xw3Var2, h3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xw3Var2.addTextChangedListener(new b00(strArr2, d64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                s06Var2.r(frameLayout2, h3f.o(-1, 44));
                                s06Var2.k();
                            }
                            if (!xl9Var2.l.isEmpty()) {
                                s06Var2.b(2131232367, hi6.M0(2131745304, null), new bm9(fm9Var2, (byte) 1), false);
                            }
                            s06Var2.q(d64Var2);
                            s06Var2.c0();
                            return;
                        }
                        return;
                    default:
                        xl9 xl9Var3 = fm9Var2.c;
                        if (!xl9Var3.i.isEmpty()) {
                            final s06 s06Var3 = new s06(gm9Var.c, gm9Var.H0, gm9Var.U1, false, true, false);
                            s06Var3.t = false;
                            s06Var3.q0 = true;
                            s06Var3.d0(0.0f, bm.M(-8.0f));
                            s06Var3.i0 = true;
                            s06Var3.p = new uo1(s06Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(xl9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fm9 fm9Var3 = fm9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = gm9Var.a;
                            qmc qmcVar3 = new qmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    fm9 fm9Var3 = fm9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            rjc rjcVar = (rjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            xl9 xl9Var22 = fm9Var3.c;
                                            boolean isEmpty = xl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = xl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ps9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) xl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = rl9.b;
                                                    gic M = gic.M(rl9.class);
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
                                                String M0 = hi6.M0(2131749947, null);
                                                int i5 = nl9.b;
                                                gic M2 = gic.M(nl9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            rjc rjcVar2 = (rjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            xl9 xl9Var32 = fm9Var3.c;
                                            boolean isEmpty2 = xl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = xl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ps9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) xl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = kl9.b;
                                                    gic M3 = gic.M(kl9.class);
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
                                                String M02 = hi6.M0(2131749953, null);
                                                int i8 = nl9.b;
                                                gic M4 = gic.M(nl9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            rjc rjcVar3 = (rjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            xl9 xl9Var4 = fm9Var3.c;
                                            boolean isEmpty3 = xl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = xl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ps9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) xl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = ul9.b;
                                                    gic M5 = gic.M(ul9.class);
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
                                                String M03 = hi6.M0(2131749945, null);
                                                int i11 = nl9.b;
                                                gic M6 = gic.M(nl9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            vmc vmcVar3 = new vmc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    s06 s06Var22 = s06Var3;
                                    fm9 fm9Var3 = fm9Var2;
                                    gic gicVar = (gic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) gicVar.H).document.id;
                                            boolean contains = fm9Var3.c.k.contains(Long.valueOf(j));
                                            xl9 xl9Var22 = fm9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = xl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = xl9Var22.g;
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
                                                xl9Var22.k.remove(Long.valueOf(j));
                                            }
                                            xl9Var22.r();
                                            s06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) gicVar.H).backdrop_id;
                                            boolean contains2 = fm9Var3.c.l.contains(Integer.valueOf(i32));
                                            xl9 xl9Var32 = fm9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = xl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = xl9Var32.h;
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
                                                xl9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            xl9Var32.r();
                                            s06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) gicVar.H).document.id;
                                            boolean contains3 = fm9Var3.c.m.contains(Long.valueOf(j3));
                                            xl9 xl9Var4 = fm9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = xl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = xl9Var4.i;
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
                                                xl9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            xl9Var4.r();
                                            s06Var22.v();
                                            return;
                                    }
                                }
                            };
                            yxb yxbVar3 = gm9Var.H0;
                            Context context4 = context;
                            d64 d64Var3 = new d64(context4, i3, 0, false, qmcVar3, vmcVar3, null, yxbVar3, (byte) 3);
                            d64Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232764);
                            ezb.s(imageView3, cyb.z8, gm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, h3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xw3 xw3Var3 = new xw3(context4, gm9Var.H0);
                            xw3Var3.setTextSize(1, 16.0f);
                            xw3Var3.setInputType(573441);
                            xw3Var3.setRawInputType(573441);
                            ezb.D(xw3Var3, cyb.u6, gm9Var.H0);
                            ezb.l(xw3Var3, 30, cyb.A6, gm9Var.H0);
                            xw3Var3.setCursorSize(bm.M(19.0f));
                            xw3Var3.setCursorWidth(1.5f);
                            xw3Var3.setHint(hi6.M0(2131749946, null));
                            ezb.X(xw3Var3, cyb.y8, gm9Var.H0);
                            xw3Var3.setBackground(null);
                            frameLayout3.addView(xw3Var3, h3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xw3Var3.addTextChangedListener(new b00(strArr3, d64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                s06Var3.r(frameLayout3, h3f.o(-1, 44));
                                s06Var3.k();
                            }
                            if (!xl9Var3.m.isEmpty()) {
                                s06Var3.b(2131232367, hi6.M0(2131745304, null), new bm9(fm9Var2, (byte) 2), false);
                            }
                            s06Var3.q(d64Var3);
                            s06Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        pl9 pl9Var3 = new pl9(context, this.H0);
        this.T1 = pl9Var3;
        pl9Var3.setValue(hi6.M0(2131750339, null));
        linearLayout.addView(pl9Var3, h3f.t(-2, -2, 16, 0, 0, 6, 0));
        pl9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final gm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final fm9 fm9Var2 = fm9Var;
                gm9 gm9Var = this.b;
                switch (b) {
                    case 0:
                        xl9 xl9Var = fm9Var2.c;
                        if (!xl9Var.g.isEmpty()) {
                            final s06 s06Var = new s06(gm9Var.c, gm9Var.H0, gm9Var.S1, false, true, false);
                            s06Var.t = false;
                            s06Var.q0 = true;
                            s06Var.d0(0.0f, bm.M(-8.0f));
                            s06Var.i0 = true;
                            s06Var.p = new uo1(s06Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(xl9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fm9 fm9Var3 = fm9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = gm9Var.a;
                            qmc qmcVar = new qmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    fm9 fm9Var3 = fm9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            rjc rjcVar = (rjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            xl9 xl9Var22 = fm9Var3.c;
                                            boolean isEmpty = xl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = xl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ps9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) xl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = rl9.b;
                                                    gic M = gic.M(rl9.class);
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
                                                String M0 = hi6.M0(2131749947, null);
                                                int i5 = nl9.b;
                                                gic M2 = gic.M(nl9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            rjc rjcVar2 = (rjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            xl9 xl9Var32 = fm9Var3.c;
                                            boolean isEmpty2 = xl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = xl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ps9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) xl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = kl9.b;
                                                    gic M3 = gic.M(kl9.class);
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
                                                String M02 = hi6.M0(2131749953, null);
                                                int i8 = nl9.b;
                                                gic M4 = gic.M(nl9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            rjc rjcVar3 = (rjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            xl9 xl9Var4 = fm9Var3.c;
                                            boolean isEmpty3 = xl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = xl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ps9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) xl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = ul9.b;
                                                    gic M5 = gic.M(ul9.class);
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
                                                String M03 = hi6.M0(2131749945, null);
                                                int i11 = nl9.b;
                                                gic M6 = gic.M(nl9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            vmc vmcVar = new vmc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    s06 s06Var22 = s06Var;
                                    fm9 fm9Var3 = fm9Var2;
                                    gic gicVar = (gic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) gicVar.H).document.id;
                                            boolean contains = fm9Var3.c.k.contains(Long.valueOf(j));
                                            xl9 xl9Var22 = fm9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = xl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = xl9Var22.g;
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
                                                xl9Var22.k.remove(Long.valueOf(j));
                                            }
                                            xl9Var22.r();
                                            s06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) gicVar.H).backdrop_id;
                                            boolean contains2 = fm9Var3.c.l.contains(Integer.valueOf(i32));
                                            xl9 xl9Var32 = fm9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = xl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = xl9Var32.h;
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
                                                xl9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            xl9Var32.r();
                                            s06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) gicVar.H).document.id;
                                            boolean contains3 = fm9Var3.c.m.contains(Long.valueOf(j3));
                                            xl9 xl9Var4 = fm9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = xl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = xl9Var4.i;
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
                                                xl9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            xl9Var4.r();
                                            s06Var22.v();
                                            return;
                                    }
                                }
                            };
                            yxb yxbVar = gm9Var.H0;
                            Context context2 = context;
                            d64 d64Var = new d64(context2, i, 0, false, qmcVar, vmcVar, null, yxbVar, (byte) 1);
                            d64Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232764);
                            ezb.s(imageView, cyb.z8, gm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, h3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xw3 xw3Var = new xw3(context2, gm9Var.H0);
                            xw3Var.setTextSize(1, 16.0f);
                            xw3Var.setInputType(573441);
                            xw3Var.setRawInputType(573441);
                            ezb.D(xw3Var, cyb.u6, gm9Var.H0);
                            ezb.l(xw3Var, 30, cyb.A6, gm9Var.H0);
                            xw3Var.setCursorSize(bm.M(19.0f));
                            xw3Var.setCursorWidth(1.5f);
                            xw3Var.setHint(hi6.M0(2131749946, null));
                            ezb.X(xw3Var, cyb.y8, gm9Var.H0);
                            xw3Var.setBackground(null);
                            frameLayout.addView(xw3Var, h3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xw3Var.addTextChangedListener(new b00(strArr, d64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                s06Var.r(frameLayout, h3f.o(-1, 44));
                                s06Var.k();
                            }
                            if (!xl9Var.k.isEmpty()) {
                                s06Var.b(2131232367, hi6.M0(2131745304, null), new bm9(fm9Var2, (byte) 0), false);
                            }
                            s06Var.q(d64Var);
                            s06Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        xl9 xl9Var2 = fm9Var2.c;
                        if (!xl9Var2.h.isEmpty()) {
                            final s06 s06Var2 = new s06(gm9Var.c, gm9Var.H0, gm9Var.T1, false, true, false);
                            s06Var2.t = false;
                            s06Var2.q0 = true;
                            s06Var2.d0(0.0f, bm.M(-8.0f));
                            s06Var2.i0 = true;
                            s06Var2.p = new uo1(s06Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(xl9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fm9 fm9Var3 = fm9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = gm9Var.a;
                            qmc qmcVar2 = new qmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    fm9 fm9Var3 = fm9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            rjc rjcVar = (rjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            xl9 xl9Var22 = fm9Var3.c;
                                            boolean isEmpty = xl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = xl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ps9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) xl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = rl9.b;
                                                    gic M = gic.M(rl9.class);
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
                                                String M0 = hi6.M0(2131749947, null);
                                                int i5 = nl9.b;
                                                gic M2 = gic.M(nl9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            rjc rjcVar2 = (rjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            xl9 xl9Var32 = fm9Var3.c;
                                            boolean isEmpty2 = xl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = xl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ps9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) xl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = kl9.b;
                                                    gic M3 = gic.M(kl9.class);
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
                                                String M02 = hi6.M0(2131749953, null);
                                                int i8 = nl9.b;
                                                gic M4 = gic.M(nl9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            rjc rjcVar3 = (rjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            xl9 xl9Var4 = fm9Var3.c;
                                            boolean isEmpty3 = xl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = xl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ps9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) xl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = ul9.b;
                                                    gic M5 = gic.M(ul9.class);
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
                                                String M03 = hi6.M0(2131749945, null);
                                                int i11 = nl9.b;
                                                gic M6 = gic.M(nl9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            vmc vmcVar2 = new vmc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    s06 s06Var22 = s06Var2;
                                    fm9 fm9Var3 = fm9Var2;
                                    gic gicVar = (gic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) gicVar.H).document.id;
                                            boolean contains = fm9Var3.c.k.contains(Long.valueOf(j));
                                            xl9 xl9Var22 = fm9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = xl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = xl9Var22.g;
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
                                                xl9Var22.k.remove(Long.valueOf(j));
                                            }
                                            xl9Var22.r();
                                            s06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) gicVar.H).backdrop_id;
                                            boolean contains2 = fm9Var3.c.l.contains(Integer.valueOf(i32));
                                            xl9 xl9Var32 = fm9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = xl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = xl9Var32.h;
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
                                                xl9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            xl9Var32.r();
                                            s06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) gicVar.H).document.id;
                                            boolean contains3 = fm9Var3.c.m.contains(Long.valueOf(j3));
                                            xl9 xl9Var4 = fm9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = xl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = xl9Var4.i;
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
                                                xl9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            xl9Var4.r();
                                            s06Var22.v();
                                            return;
                                    }
                                }
                            };
                            yxb yxbVar2 = gm9Var.H0;
                            Context context3 = context;
                            d64 d64Var2 = new d64(context3, i2, 0, false, qmcVar2, vmcVar2, null, yxbVar2, (byte) 2);
                            d64Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232764);
                            ezb.s(imageView2, cyb.z8, gm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, h3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xw3 xw3Var2 = new xw3(context3, gm9Var.H0);
                            xw3Var2.setTextSize(1, 16.0f);
                            xw3Var2.setInputType(573441);
                            xw3Var2.setRawInputType(573441);
                            ezb.D(xw3Var2, cyb.u6, gm9Var.H0);
                            ezb.l(xw3Var2, 30, cyb.A6, gm9Var.H0);
                            xw3Var2.setCursorSize(bm.M(19.0f));
                            xw3Var2.setCursorWidth(1.5f);
                            xw3Var2.setHint(hi6.M0(2131749946, null));
                            ezb.X(xw3Var2, cyb.y8, gm9Var.H0);
                            xw3Var2.setBackground(null);
                            frameLayout2.addView(xw3Var2, h3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xw3Var2.addTextChangedListener(new b00(strArr2, d64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                s06Var2.r(frameLayout2, h3f.o(-1, 44));
                                s06Var2.k();
                            }
                            if (!xl9Var2.l.isEmpty()) {
                                s06Var2.b(2131232367, hi6.M0(2131745304, null), new bm9(fm9Var2, (byte) 1), false);
                            }
                            s06Var2.q(d64Var2);
                            s06Var2.c0();
                            return;
                        }
                        return;
                    default:
                        xl9 xl9Var3 = fm9Var2.c;
                        if (!xl9Var3.i.isEmpty()) {
                            final s06 s06Var3 = new s06(gm9Var.c, gm9Var.H0, gm9Var.U1, false, true, false);
                            s06Var3.t = false;
                            s06Var3.q0 = true;
                            s06Var3.d0(0.0f, bm.M(-8.0f));
                            s06Var3.i0 = true;
                            s06Var3.p = new uo1(s06Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(xl9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fm9 fm9Var3 = fm9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = gm9Var.a;
                            qmc qmcVar3 = new qmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    fm9 fm9Var3 = fm9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            rjc rjcVar = (rjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            xl9 xl9Var22 = fm9Var3.c;
                                            boolean isEmpty = xl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = xl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ps9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) xl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = rl9.b;
                                                    gic M = gic.M(rl9.class);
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
                                                String M0 = hi6.M0(2131749947, null);
                                                int i5 = nl9.b;
                                                gic M2 = gic.M(nl9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            rjc rjcVar2 = (rjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            xl9 xl9Var32 = fm9Var3.c;
                                            boolean isEmpty2 = xl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = xl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ps9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) xl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = kl9.b;
                                                    gic M3 = gic.M(kl9.class);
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
                                                String M02 = hi6.M0(2131749953, null);
                                                int i8 = nl9.b;
                                                gic M4 = gic.M(nl9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            rjc rjcVar3 = (rjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            xl9 xl9Var4 = fm9Var3.c;
                                            boolean isEmpty3 = xl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = xl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ps9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) xl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = ul9.b;
                                                    gic M5 = gic.M(ul9.class);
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
                                                String M03 = hi6.M0(2131749945, null);
                                                int i11 = nl9.b;
                                                gic M6 = gic.M(nl9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            vmc vmcVar3 = new vmc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    s06 s06Var22 = s06Var3;
                                    fm9 fm9Var3 = fm9Var2;
                                    gic gicVar = (gic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) gicVar.H).document.id;
                                            boolean contains = fm9Var3.c.k.contains(Long.valueOf(j));
                                            xl9 xl9Var22 = fm9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = xl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = xl9Var22.g;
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
                                                xl9Var22.k.remove(Long.valueOf(j));
                                            }
                                            xl9Var22.r();
                                            s06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) gicVar.H).backdrop_id;
                                            boolean contains2 = fm9Var3.c.l.contains(Integer.valueOf(i32));
                                            xl9 xl9Var32 = fm9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = xl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = xl9Var32.h;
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
                                                xl9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            xl9Var32.r();
                                            s06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) gicVar.H).document.id;
                                            boolean contains3 = fm9Var3.c.m.contains(Long.valueOf(j3));
                                            xl9 xl9Var4 = fm9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = xl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = xl9Var4.i;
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
                                                xl9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            xl9Var4.r();
                                            s06Var22.v();
                                            return;
                                    }
                                }
                            };
                            yxb yxbVar3 = gm9Var.H0;
                            Context context4 = context;
                            d64 d64Var3 = new d64(context4, i3, 0, false, qmcVar3, vmcVar3, null, yxbVar3, (byte) 3);
                            d64Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232764);
                            ezb.s(imageView3, cyb.z8, gm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, h3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xw3 xw3Var3 = new xw3(context4, gm9Var.H0);
                            xw3Var3.setTextSize(1, 16.0f);
                            xw3Var3.setInputType(573441);
                            xw3Var3.setRawInputType(573441);
                            ezb.D(xw3Var3, cyb.u6, gm9Var.H0);
                            ezb.l(xw3Var3, 30, cyb.A6, gm9Var.H0);
                            xw3Var3.setCursorSize(bm.M(19.0f));
                            xw3Var3.setCursorWidth(1.5f);
                            xw3Var3.setHint(hi6.M0(2131749946, null));
                            ezb.X(xw3Var3, cyb.y8, gm9Var.H0);
                            xw3Var3.setBackground(null);
                            frameLayout3.addView(xw3Var3, h3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xw3Var3.addTextChangedListener(new b00(strArr3, d64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                s06Var3.r(frameLayout3, h3f.o(-1, 44));
                                s06Var3.k();
                            }
                            if (!xl9Var3.m.isEmpty()) {
                                s06Var3.b(2131232367, hi6.M0(2131745304, null), new bm9(fm9Var2, (byte) 2), false);
                            }
                            s06Var3.q(d64Var3);
                            s06Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        pl9 pl9Var4 = new pl9(context, this.H0);
        this.U1 = pl9Var4;
        pl9Var4.setValue(hi6.M0(2131750331, null));
        linearLayout.addView(pl9Var4, h3f.t(-2, -2, 16, 0, 0, 0, 0));
        pl9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final gm9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final fm9 fm9Var2 = fm9Var;
                gm9 gm9Var = this.b;
                switch (b) {
                    case 0:
                        xl9 xl9Var = fm9Var2.c;
                        if (!xl9Var.g.isEmpty()) {
                            final s06 s06Var = new s06(gm9Var.c, gm9Var.H0, gm9Var.S1, false, true, false);
                            s06Var.t = false;
                            s06Var.q0 = true;
                            s06Var.d0(0.0f, bm.M(-8.0f));
                            s06Var.i0 = true;
                            s06Var.p = new uo1(s06Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(xl9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fm9 fm9Var3 = fm9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = gm9Var.a;
                            qmc qmcVar = new qmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    fm9 fm9Var3 = fm9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            rjc rjcVar = (rjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            xl9 xl9Var22 = fm9Var3.c;
                                            boolean isEmpty = xl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = xl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ps9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) xl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = rl9.b;
                                                    gic M = gic.M(rl9.class);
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
                                                String M0 = hi6.M0(2131749947, null);
                                                int i5 = nl9.b;
                                                gic M2 = gic.M(nl9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            rjc rjcVar2 = (rjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            xl9 xl9Var32 = fm9Var3.c;
                                            boolean isEmpty2 = xl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = xl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ps9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) xl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = kl9.b;
                                                    gic M3 = gic.M(kl9.class);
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
                                                String M02 = hi6.M0(2131749953, null);
                                                int i8 = nl9.b;
                                                gic M4 = gic.M(nl9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            rjc rjcVar3 = (rjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            xl9 xl9Var4 = fm9Var3.c;
                                            boolean isEmpty3 = xl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = xl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ps9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) xl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = ul9.b;
                                                    gic M5 = gic.M(ul9.class);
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
                                                String M03 = hi6.M0(2131749945, null);
                                                int i11 = nl9.b;
                                                gic M6 = gic.M(nl9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            vmc vmcVar = new vmc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    s06 s06Var22 = s06Var;
                                    fm9 fm9Var3 = fm9Var2;
                                    gic gicVar = (gic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) gicVar.H).document.id;
                                            boolean contains = fm9Var3.c.k.contains(Long.valueOf(j));
                                            xl9 xl9Var22 = fm9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = xl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = xl9Var22.g;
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
                                                xl9Var22.k.remove(Long.valueOf(j));
                                            }
                                            xl9Var22.r();
                                            s06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) gicVar.H).backdrop_id;
                                            boolean contains2 = fm9Var3.c.l.contains(Integer.valueOf(i32));
                                            xl9 xl9Var32 = fm9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = xl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = xl9Var32.h;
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
                                                xl9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            xl9Var32.r();
                                            s06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) gicVar.H).document.id;
                                            boolean contains3 = fm9Var3.c.m.contains(Long.valueOf(j3));
                                            xl9 xl9Var4 = fm9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = xl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = xl9Var4.i;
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
                                                xl9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            xl9Var4.r();
                                            s06Var22.v();
                                            return;
                                    }
                                }
                            };
                            yxb yxbVar = gm9Var.H0;
                            Context context2 = context;
                            d64 d64Var = new d64(context2, i, 0, false, qmcVar, vmcVar, null, yxbVar, (byte) 1);
                            d64Var.h3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232764);
                            ezb.s(imageView, cyb.z8, gm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, h3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xw3 xw3Var = new xw3(context2, gm9Var.H0);
                            xw3Var.setTextSize(1, 16.0f);
                            xw3Var.setInputType(573441);
                            xw3Var.setRawInputType(573441);
                            ezb.D(xw3Var, cyb.u6, gm9Var.H0);
                            ezb.l(xw3Var, 30, cyb.A6, gm9Var.H0);
                            xw3Var.setCursorSize(bm.M(19.0f));
                            xw3Var.setCursorWidth(1.5f);
                            xw3Var.setHint(hi6.M0(2131749946, null));
                            ezb.X(xw3Var, cyb.y8, gm9Var.H0);
                            xw3Var.setBackground(null);
                            frameLayout.addView(xw3Var, h3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xw3Var.addTextChangedListener(new b00(strArr, d64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                s06Var.r(frameLayout, h3f.o(-1, 44));
                                s06Var.k();
                            }
                            if (!xl9Var.k.isEmpty()) {
                                s06Var.b(2131232367, hi6.M0(2131745304, null), new bm9(fm9Var2, (byte) 0), false);
                            }
                            s06Var.q(d64Var);
                            s06Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        xl9 xl9Var2 = fm9Var2.c;
                        if (!xl9Var2.h.isEmpty()) {
                            final s06 s06Var2 = new s06(gm9Var.c, gm9Var.H0, gm9Var.T1, false, true, false);
                            s06Var2.t = false;
                            s06Var2.q0 = true;
                            s06Var2.d0(0.0f, bm.M(-8.0f));
                            s06Var2.i0 = true;
                            s06Var2.p = new uo1(s06Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(xl9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fm9 fm9Var3 = fm9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = gm9Var.a;
                            qmc qmcVar2 = new qmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    fm9 fm9Var3 = fm9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            rjc rjcVar = (rjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            xl9 xl9Var22 = fm9Var3.c;
                                            boolean isEmpty = xl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = xl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ps9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) xl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = rl9.b;
                                                    gic M = gic.M(rl9.class);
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
                                                String M0 = hi6.M0(2131749947, null);
                                                int i5 = nl9.b;
                                                gic M2 = gic.M(nl9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            rjc rjcVar2 = (rjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            xl9 xl9Var32 = fm9Var3.c;
                                            boolean isEmpty2 = xl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = xl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ps9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) xl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = kl9.b;
                                                    gic M3 = gic.M(kl9.class);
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
                                                String M02 = hi6.M0(2131749953, null);
                                                int i8 = nl9.b;
                                                gic M4 = gic.M(nl9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            rjc rjcVar3 = (rjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            xl9 xl9Var4 = fm9Var3.c;
                                            boolean isEmpty3 = xl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = xl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ps9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) xl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = ul9.b;
                                                    gic M5 = gic.M(ul9.class);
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
                                                String M03 = hi6.M0(2131749945, null);
                                                int i11 = nl9.b;
                                                gic M6 = gic.M(nl9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            vmc vmcVar2 = new vmc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    s06 s06Var22 = s06Var2;
                                    fm9 fm9Var3 = fm9Var2;
                                    gic gicVar = (gic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) gicVar.H).document.id;
                                            boolean contains = fm9Var3.c.k.contains(Long.valueOf(j));
                                            xl9 xl9Var22 = fm9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = xl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = xl9Var22.g;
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
                                                xl9Var22.k.remove(Long.valueOf(j));
                                            }
                                            xl9Var22.r();
                                            s06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) gicVar.H).backdrop_id;
                                            boolean contains2 = fm9Var3.c.l.contains(Integer.valueOf(i32));
                                            xl9 xl9Var32 = fm9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = xl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = xl9Var32.h;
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
                                                xl9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            xl9Var32.r();
                                            s06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) gicVar.H).document.id;
                                            boolean contains3 = fm9Var3.c.m.contains(Long.valueOf(j3));
                                            xl9 xl9Var4 = fm9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = xl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = xl9Var4.i;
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
                                                xl9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            xl9Var4.r();
                                            s06Var22.v();
                                            return;
                                    }
                                }
                            };
                            yxb yxbVar2 = gm9Var.H0;
                            Context context3 = context;
                            d64 d64Var2 = new d64(context3, i2, 0, false, qmcVar2, vmcVar2, null, yxbVar2, (byte) 2);
                            d64Var2.h3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232764);
                            ezb.s(imageView2, cyb.z8, gm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, h3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xw3 xw3Var2 = new xw3(context3, gm9Var.H0);
                            xw3Var2.setTextSize(1, 16.0f);
                            xw3Var2.setInputType(573441);
                            xw3Var2.setRawInputType(573441);
                            ezb.D(xw3Var2, cyb.u6, gm9Var.H0);
                            ezb.l(xw3Var2, 30, cyb.A6, gm9Var.H0);
                            xw3Var2.setCursorSize(bm.M(19.0f));
                            xw3Var2.setCursorWidth(1.5f);
                            xw3Var2.setHint(hi6.M0(2131749946, null));
                            ezb.X(xw3Var2, cyb.y8, gm9Var.H0);
                            xw3Var2.setBackground(null);
                            frameLayout2.addView(xw3Var2, h3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xw3Var2.addTextChangedListener(new b00(strArr2, d64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                s06Var2.r(frameLayout2, h3f.o(-1, 44));
                                s06Var2.k();
                            }
                            if (!xl9Var2.l.isEmpty()) {
                                s06Var2.b(2131232367, hi6.M0(2131745304, null), new bm9(fm9Var2, (byte) 1), false);
                            }
                            s06Var2.q(d64Var2);
                            s06Var2.c0();
                            return;
                        }
                        return;
                    default:
                        xl9 xl9Var3 = fm9Var2.c;
                        if (!xl9Var3.i.isEmpty()) {
                            final s06 s06Var3 = new s06(gm9Var.c, gm9Var.H0, gm9Var.U1, false, true, false);
                            s06Var3.t = false;
                            s06Var3.q0 = true;
                            s06Var3.d0(0.0f, bm.M(-8.0f));
                            s06Var3.i0 = true;
                            s06Var3.p = new uo1(s06Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(xl9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fm9 fm9Var3 = fm9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) fm9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) fm9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) fm9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = gm9Var.a;
                            qmc qmcVar3 = new qmc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    fm9 fm9Var3 = fm9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            rjc rjcVar = (rjc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = bm.L3(lowerCase);
                                            xl9 xl9Var22 = fm9Var3.c;
                                            boolean isEmpty = xl9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = xl9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || ps9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) xl9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = rl9.b;
                                                    gic M = gic.M(rl9.class);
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
                                                String M0 = hi6.M0(2131749947, null);
                                                int i5 = nl9.b;
                                                gic M2 = gic.M(nl9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            rjc rjcVar2 = (rjc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = bm.L3(lowerCase2);
                                            xl9 xl9Var32 = fm9Var3.c;
                                            boolean isEmpty2 = xl9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i6 = 0;
                                            while (i6 < size2) {
                                                Object obj4 = arrayList22.get(i6);
                                                i6++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = xl9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || ps9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) xl9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i7 = kl9.b;
                                                    gic M3 = gic.M(kl9.class);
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
                                                String M02 = hi6.M0(2131749953, null);
                                                int i8 = nl9.b;
                                                gic M4 = gic.M(nl9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            rjc rjcVar3 = (rjc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = bm.L3(lowerCase3);
                                            xl9 xl9Var4 = fm9Var3.c;
                                            boolean isEmpty3 = xl9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i9 = 0;
                                            while (i9 < size3) {
                                                Object obj5 = arrayList22.get(i9);
                                                i9++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = xl9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || ps9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) xl9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i22 = z4;
                                                    } else {
                                                        i22 = num3.intValue();
                                                    }
                                                    int i10 = ul9.b;
                                                    gic M5 = gic.M(ul9.class);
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
                                                String M03 = hi6.M0(2131749945, null);
                                                int i11 = nl9.b;
                                                gic M6 = gic.M(nl9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            vmc vmcVar3 = new vmc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    s06 s06Var22 = s06Var3;
                                    fm9 fm9Var3 = fm9Var2;
                                    gic gicVar = (gic) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) gicVar.H).document.id;
                                            boolean contains = fm9Var3.c.k.contains(Long.valueOf(j));
                                            xl9 xl9Var22 = fm9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = xl9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = xl9Var22.g;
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
                                                xl9Var22.k.remove(Long.valueOf(j));
                                            }
                                            xl9Var22.r();
                                            s06Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) gicVar.H).backdrop_id;
                                            boolean contains2 = fm9Var3.c.l.contains(Integer.valueOf(i32));
                                            xl9 xl9Var32 = fm9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = xl9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = xl9Var32.h;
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
                                                xl9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            xl9Var32.r();
                                            s06Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) gicVar.H).document.id;
                                            boolean contains3 = fm9Var3.c.m.contains(Long.valueOf(j3));
                                            xl9 xl9Var4 = fm9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = xl9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = xl9Var4.i;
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
                                                xl9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            xl9Var4.r();
                                            s06Var22.v();
                                            return;
                                    }
                                }
                            };
                            yxb yxbVar3 = gm9Var.H0;
                            Context context4 = context;
                            d64 d64Var3 = new d64(context4, i3, 0, false, qmcVar3, vmcVar3, null, yxbVar3, (byte) 3);
                            d64Var3.h3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232764);
                            ezb.s(imageView3, cyb.z8, gm9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, h3f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xw3 xw3Var3 = new xw3(context4, gm9Var.H0);
                            xw3Var3.setTextSize(1, 16.0f);
                            xw3Var3.setInputType(573441);
                            xw3Var3.setRawInputType(573441);
                            ezb.D(xw3Var3, cyb.u6, gm9Var.H0);
                            ezb.l(xw3Var3, 30, cyb.A6, gm9Var.H0);
                            xw3Var3.setCursorSize(bm.M(19.0f));
                            xw3Var3.setCursorWidth(1.5f);
                            xw3Var3.setHint(hi6.M0(2131749946, null));
                            ezb.X(xw3Var3, cyb.y8, gm9Var.H0);
                            xw3Var3.setBackground(null);
                            frameLayout3.addView(xw3Var3, h3f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xw3Var3.addTextChangedListener(new b00(strArr3, d64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                s06Var3.r(frameLayout3, h3f.o(-1, 44));
                                s06Var3.k();
                            }
                            if (!xl9Var3.m.isEmpty()) {
                                s06Var3.b(2131232367, hi6.M0(2131745304, null), new bm9(fm9Var2, (byte) 2), false);
                            }
                            s06Var3.q(d64Var3);
                            s06Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        ac5 ac5Var = new ac5(3);
        ac5Var.O = new is1(this, (byte) 14);
        this.j1.setLayoutManager(ac5Var);
        this.j1.setOnItemClickListener(new pe8(this, fm9Var, (byte) 22));
        this.j1.setPadding(bm.M(8.0f) + this.s0, 0, bm.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new zo7(this, (byte) 15));
        ve3 ve3Var = new ve3();
        ve3Var.m = false;
        ve3Var.C = false;
        ve3Var.o(f73.h);
        ve3Var.n(350L);
        this.j1.setItemAnimator(ve3Var);
        this.j1.setItemSelectorColorProvider(new id8((byte) 24));
        b3b b3bVar = new b3b(context);
        this.V1 = b3bVar;
        int M = bm.M(20.0f);
        int M2 = bm.M(9.0f);
        b3bVar.h = M;
        b3bVar.n = M2;
        b3bVar.setRoundRadius(bm.M(22.0f));
        b3bVar.setFullRect(true);
        bm.n2(new hp9(b3bVar, (byte) 10), 12.0f, 12, new ArrayList());
        b3bVar.setPivotY(0.0f);
        this.c.addView(b3bVar, h3f.e(-1, -2, 55));
        this.d2.O(false);
        fm9Var.d = new cm9(this, (byte) 1);
    }

    @Override
    public final cg9 B0(dg9 dg9Var) {
        zb zbVar = new zb(this, dg9Var, getContext(), this.a, new fr8(this, (byte) 11), this.H0, (byte) 3);
        this.d2 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence E0() {
        String str = this.O1;
        if (str != null) {
            return str;
        }
        return hi6.M0(2131749705, null);
    }

    @Override
    public final void J0(float f) {
        float y = this.b.getY() + f;
        b3b b3bVar = this.V1;
        float measuredHeight = y - b3bVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + bm.M(8.0f)) / b3bVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / bm.O(128.0f))));
        }
        b3bVar.setScaleX(l);
        b3bVar.setScaleY(l);
        b3bVar.setAlpha(bm.A1(l, 0.5f, 1.0f));
        b3bVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int T;
        gic G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            dg9 dg9Var = this.j1;
            if (i >= dg9Var.getChildCount()) {
                break;
            }
            View childAt = dg9Var.getChildAt(i);
            if ((childAt instanceof qo4) && (T = RecyclerView.T(childAt) - 1) >= 0 && (G = this.d2.G(T)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        fm9 fm9Var = this.P1;
        if (z) {
            fm9Var.b.a();
        }
        if (z2) {
            fm9Var.c.q(false);
        }
    }
}
