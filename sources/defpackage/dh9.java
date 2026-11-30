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
public final class dh9 extends oy0 {
    public static final int f2 = 0;
    public final String S1;
    public final ch9 T1;
    public final HorizontalScrollView U1;
    public final ng9 V1;
    public final ng9 W1;
    public final ng9 X1;
    public final ng9 Y1;
    public final dxa Z1;
    public t62 a2;
    public final HashSet b2;
    public boolean c2;
    public wb d2;
    public boolean e2;

    public dh9(final Context context, String str, final ch9 ch9Var) {
        super(2, (trb) null, context, false);
        this.b2 = new HashSet();
        this.E1 = hl.M(12.0f);
        J();
        this.S1 = str;
        this.T1 = ch9Var;
        this.o1.setTitle(K0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(hl.M(11.0f), hl.M(6.0f), hl.M(11.0f), hl.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.U1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        ng9 ng9Var = new ng9(this.J0, context, false);
        this.V1 = ng9Var;
        ng9Var.setSorting(ch9Var.c.q);
        linearLayout.addView(ng9Var, rwe.t(-2, -2, 16, 0, 0, 6, 0));
        ng9Var.setOnClickListener(new b19(this, ch9Var, (byte) 5));
        ng9 ng9Var2 = new ng9(this.J0, context, false);
        this.W1 = ng9Var2;
        ng9Var2.setValue(xd6.M0(2131750340, null));
        linearLayout.addView(ng9Var2, rwe.t(-2, -2, 16, 0, 0, 6, 0));
        ng9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final dh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final ch9 ch9Var2 = ch9Var;
                dh9 dh9Var = this.b;
                switch (b) {
                    case 0:
                        vg9 vg9Var = ch9Var2.c;
                        if (!vg9Var.g.isEmpty()) {
                            final jw5 jw5Var = new jw5(dh9Var.c, dh9Var.J0, dh9Var.W1, false, true, false);
                            jw5Var.t = false;
                            jw5Var.j0 = true;
                            jw5Var.d0(0.0f, hl.M(-8.0f));
                            jw5Var.c0 = true;
                            jw5Var.p = new xn1(jw5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(vg9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ch9 ch9Var3 = ch9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = dh9Var.a;
                            ggc ggcVar = new ggc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i2;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList2 = arrayList;
                                    ch9 ch9Var3 = ch9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            jdc jdcVar = (jdc) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String J3 = hl.J3(lowerCase);
                                            vg9 vg9Var2 = ch9Var3.c;
                                            boolean isEmpty = vg9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vg9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jl9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) vg9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pg9.b;
                                                    acc K = acc.K(pg9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList3.add(K);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(lg9.i(xd6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jdc jdcVar2 = (jdc) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String J32 = hl.J3(lowerCase2);
                                            vg9 vg9Var3 = ch9Var3.c;
                                            boolean isEmpty2 = vg9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList2.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vg9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jl9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vg9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fg9.b;
                                                acc K2 = acc.K(fg9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(lg9.i(xd6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jdc jdcVar3 = (jdc) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String J33 = hl.J3(lowerCase3);
                                            vg9 vg9Var4 = ch9Var3.c;
                                            boolean isEmpty3 = vg9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList2.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vg9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jl9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vg9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i2 = z;
                                                } else {
                                                    i2 = num3.intValue();
                                                }
                                                int i8 = sg9.b;
                                                acc K3 = acc.K(sg9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i2;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(lg9.i(xd6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            lgc lgcVar = new lgc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i2 = 0;
                                    jw5 jw5Var2 = jw5Var;
                                    ch9 ch9Var3 = ch9Var2;
                                    acc accVar = (acc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) accVar.H).document.id;
                                            boolean contains = ch9Var3.c.k.contains(Long.valueOf(j));
                                            vg9 vg9Var2 = ch9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vg9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = vg9Var2.g;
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
                                                vg9Var2.k.remove(Long.valueOf(j));
                                            }
                                            vg9Var2.p();
                                            jw5Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) accVar.H).backdrop_id;
                                            boolean contains2 = ch9Var3.c.l.contains(Integer.valueOf(i3));
                                            vg9 vg9Var3 = ch9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vg9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = vg9Var3.h;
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
                                                vg9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            vg9Var3.p();
                                            jw5Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) accVar.H).document.id;
                                            boolean contains3 = ch9Var3.c.m.contains(Long.valueOf(j3));
                                            vg9 vg9Var4 = ch9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vg9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vg9Var4.i;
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
                                                vg9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vg9Var4.p();
                                            jw5Var2.v();
                                            return;
                                    }
                                }
                            };
                            trb trbVar = dh9Var.J0;
                            Context context2 = context;
                            p34 p34Var = new p34(context2, i, 0, false, ggcVar, lgcVar, null, trbVar, (byte) 6);
                            p34Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232756);
                            vsb.s(imageView, xrb.F8, dh9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lu3 lu3Var = new lu3(context2, dh9Var.J0);
                            lu3Var.setTextSize(1, 16.0f);
                            lu3Var.setInputType(573441);
                            lu3Var.setRawInputType(573441);
                            vsb.D(lu3Var, xrb.A6, dh9Var.J0);
                            vsb.l(lu3Var, 30, xrb.G6, dh9Var.J0);
                            lu3Var.setCursorSize(hl.M(19.0f));
                            lu3Var.setCursorWidth(1.5f);
                            lu3Var.setHint(xd6.M0(2131749948, null));
                            vsb.X(lu3Var, xrb.E8, dh9Var.J0);
                            lu3Var.setBackground(null);
                            frameLayout.addView(lu3Var, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lu3Var.addTextChangedListener(new qy(strArr, p34Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                jw5Var.r(frameLayout, rwe.o(-1, 44));
                                jw5Var.k();
                            }
                            if (!vg9Var.k.isEmpty()) {
                                jw5Var.b(2131232365, xd6.M0(2131745390, null), new zg9(ch9Var2, (byte) 0), false);
                            }
                            jw5Var.q(p34Var);
                            jw5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        vg9 vg9Var2 = ch9Var2.c;
                        if (!vg9Var2.h.isEmpty()) {
                            final jw5 jw5Var2 = new jw5(dh9Var.c, dh9Var.J0, dh9Var.X1, false, true, false);
                            jw5Var2.t = false;
                            jw5Var2.j0 = true;
                            jw5Var2.d0(0.0f, hl.M(-8.0f));
                            jw5Var2.c0 = true;
                            jw5Var2.p = new xn1(jw5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(vg9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ch9 ch9Var3 = ch9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = dh9Var.a;
                            ggc ggcVar2 = new ggc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    ch9 ch9Var3 = ch9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            jdc jdcVar = (jdc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = hl.J3(lowerCase);
                                            vg9 vg9Var22 = ch9Var3.c;
                                            boolean isEmpty = vg9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList22.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vg9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jl9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) vg9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pg9.b;
                                                    acc K = acc.K(pg9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList3.add(K);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(lg9.i(xd6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jdc jdcVar2 = (jdc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = hl.J3(lowerCase2);
                                            vg9 vg9Var3 = ch9Var3.c;
                                            boolean isEmpty2 = vg9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vg9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jl9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vg9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fg9.b;
                                                acc K2 = acc.K(fg9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(lg9.i(xd6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jdc jdcVar3 = (jdc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = hl.J3(lowerCase3);
                                            vg9 vg9Var4 = ch9Var3.c;
                                            boolean isEmpty3 = vg9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vg9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jl9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vg9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sg9.b;
                                                acc K3 = acc.K(sg9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(lg9.i(xd6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            lgc lgcVar2 = new lgc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    jw5 jw5Var22 = jw5Var2;
                                    ch9 ch9Var3 = ch9Var2;
                                    acc accVar = (acc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) accVar.H).document.id;
                                            boolean contains = ch9Var3.c.k.contains(Long.valueOf(j));
                                            vg9 vg9Var22 = ch9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vg9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vg9Var22.g;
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
                                                vg9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vg9Var22.p();
                                            jw5Var22.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) accVar.H).backdrop_id;
                                            boolean contains2 = ch9Var3.c.l.contains(Integer.valueOf(i3));
                                            vg9 vg9Var3 = ch9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vg9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = vg9Var3.h;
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
                                                vg9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            vg9Var3.p();
                                            jw5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) accVar.H).document.id;
                                            boolean contains3 = ch9Var3.c.m.contains(Long.valueOf(j3));
                                            vg9 vg9Var4 = ch9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vg9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vg9Var4.i;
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
                                                vg9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vg9Var4.p();
                                            jw5Var22.v();
                                            return;
                                    }
                                }
                            };
                            trb trbVar2 = dh9Var.J0;
                            Context context3 = context;
                            p34 p34Var2 = new p34(context3, i2, 0, false, ggcVar2, lgcVar2, null, trbVar2, (byte) 7);
                            p34Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232756);
                            vsb.s(imageView2, xrb.F8, dh9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lu3 lu3Var2 = new lu3(context3, dh9Var.J0);
                            lu3Var2.setTextSize(1, 16.0f);
                            lu3Var2.setInputType(573441);
                            lu3Var2.setRawInputType(573441);
                            vsb.D(lu3Var2, xrb.A6, dh9Var.J0);
                            vsb.l(lu3Var2, 30, xrb.G6, dh9Var.J0);
                            lu3Var2.setCursorSize(hl.M(19.0f));
                            lu3Var2.setCursorWidth(1.5f);
                            lu3Var2.setHint(xd6.M0(2131749948, null));
                            vsb.X(lu3Var2, xrb.E8, dh9Var.J0);
                            lu3Var2.setBackground(null);
                            frameLayout2.addView(lu3Var2, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lu3Var2.addTextChangedListener(new qy(strArr2, p34Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                jw5Var2.r(frameLayout2, rwe.o(-1, 44));
                                jw5Var2.k();
                            }
                            if (!vg9Var2.l.isEmpty()) {
                                jw5Var2.b(2131232365, xd6.M0(2131745390, null), new zg9(ch9Var2, (byte) 1), false);
                            }
                            jw5Var2.q(p34Var2);
                            jw5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        vg9 vg9Var3 = ch9Var2.c;
                        if (!vg9Var3.i.isEmpty()) {
                            final jw5 jw5Var3 = new jw5(dh9Var.c, dh9Var.J0, dh9Var.Y1, false, true, false);
                            jw5Var3.t = false;
                            jw5Var3.j0 = true;
                            jw5Var3.d0(0.0f, hl.M(-8.0f));
                            jw5Var3.c0 = true;
                            jw5Var3.p = new xn1(jw5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(vg9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ch9 ch9Var3 = ch9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = dh9Var.a;
                            ggc ggcVar3 = new ggc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    ch9 ch9Var3 = ch9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jdc jdcVar = (jdc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = hl.J3(lowerCase);
                                            vg9 vg9Var22 = ch9Var3.c;
                                            boolean isEmpty = vg9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vg9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jl9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) vg9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pg9.b;
                                                    acc K = acc.K(pg9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(lg9.i(xd6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jdc jdcVar2 = (jdc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = hl.J3(lowerCase2);
                                            vg9 vg9Var32 = ch9Var3.c;
                                            boolean isEmpty2 = vg9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vg9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jl9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vg9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fg9.b;
                                                acc K2 = acc.K(fg9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(lg9.i(xd6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jdc jdcVar3 = (jdc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = hl.J3(lowerCase3);
                                            vg9 vg9Var4 = ch9Var3.c;
                                            boolean isEmpty3 = vg9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vg9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jl9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vg9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sg9.b;
                                                acc K3 = acc.K(sg9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(lg9.i(xd6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            lgc lgcVar3 = new lgc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    jw5 jw5Var22 = jw5Var3;
                                    ch9 ch9Var3 = ch9Var2;
                                    acc accVar = (acc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) accVar.H).document.id;
                                            boolean contains = ch9Var3.c.k.contains(Long.valueOf(j));
                                            vg9 vg9Var22 = ch9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vg9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vg9Var22.g;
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
                                                vg9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vg9Var22.p();
                                            jw5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) accVar.H).backdrop_id;
                                            boolean contains2 = ch9Var3.c.l.contains(Integer.valueOf(i32));
                                            vg9 vg9Var32 = ch9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vg9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vg9Var32.h;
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
                                                vg9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vg9Var32.p();
                                            jw5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) accVar.H).document.id;
                                            boolean contains3 = ch9Var3.c.m.contains(Long.valueOf(j3));
                                            vg9 vg9Var4 = ch9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vg9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vg9Var4.i;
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
                                                vg9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vg9Var4.p();
                                            jw5Var22.v();
                                            return;
                                    }
                                }
                            };
                            trb trbVar3 = dh9Var.J0;
                            Context context4 = context;
                            p34 p34Var3 = new p34(context4, i3, 0, false, ggcVar3, lgcVar3, null, trbVar3, (byte) 8);
                            p34Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232756);
                            vsb.s(imageView3, xrb.F8, dh9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lu3 lu3Var3 = new lu3(context4, dh9Var.J0);
                            lu3Var3.setTextSize(1, 16.0f);
                            lu3Var3.setInputType(573441);
                            lu3Var3.setRawInputType(573441);
                            vsb.D(lu3Var3, xrb.A6, dh9Var.J0);
                            vsb.l(lu3Var3, 30, xrb.G6, dh9Var.J0);
                            lu3Var3.setCursorSize(hl.M(19.0f));
                            lu3Var3.setCursorWidth(1.5f);
                            lu3Var3.setHint(xd6.M0(2131749948, null));
                            vsb.X(lu3Var3, xrb.E8, dh9Var.J0);
                            lu3Var3.setBackground(null);
                            frameLayout3.addView(lu3Var3, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lu3Var3.addTextChangedListener(new qy(strArr3, p34Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                jw5Var3.r(frameLayout3, rwe.o(-1, 44));
                                jw5Var3.k();
                            }
                            if (!vg9Var3.m.isEmpty()) {
                                jw5Var3.b(2131232365, xd6.M0(2131745390, null), new zg9(ch9Var2, (byte) 2), false);
                            }
                            jw5Var3.q(p34Var3);
                            jw5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        ng9 ng9Var3 = new ng9(this.J0, context, false);
        this.X1 = ng9Var3;
        ng9Var3.setValue(xd6.M0(2131750341, null));
        linearLayout.addView(ng9Var3, rwe.t(-2, -2, 16, 0, 0, 6, 0));
        ng9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final dh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final ch9 ch9Var2 = ch9Var;
                dh9 dh9Var = this.b;
                switch (b) {
                    case 0:
                        vg9 vg9Var = ch9Var2.c;
                        if (!vg9Var.g.isEmpty()) {
                            final jw5 jw5Var = new jw5(dh9Var.c, dh9Var.J0, dh9Var.W1, false, true, false);
                            jw5Var.t = false;
                            jw5Var.j0 = true;
                            jw5Var.d0(0.0f, hl.M(-8.0f));
                            jw5Var.c0 = true;
                            jw5Var.p = new xn1(jw5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(vg9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ch9 ch9Var3 = ch9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = dh9Var.a;
                            ggc ggcVar = new ggc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    ch9 ch9Var3 = ch9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jdc jdcVar = (jdc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = hl.J3(lowerCase);
                                            vg9 vg9Var22 = ch9Var3.c;
                                            boolean isEmpty = vg9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vg9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jl9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) vg9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pg9.b;
                                                    acc K = acc.K(pg9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(lg9.i(xd6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jdc jdcVar2 = (jdc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = hl.J3(lowerCase2);
                                            vg9 vg9Var32 = ch9Var3.c;
                                            boolean isEmpty2 = vg9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vg9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jl9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vg9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fg9.b;
                                                acc K2 = acc.K(fg9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(lg9.i(xd6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jdc jdcVar3 = (jdc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = hl.J3(lowerCase3);
                                            vg9 vg9Var4 = ch9Var3.c;
                                            boolean isEmpty3 = vg9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vg9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jl9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vg9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sg9.b;
                                                acc K3 = acc.K(sg9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(lg9.i(xd6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            lgc lgcVar = new lgc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    jw5 jw5Var22 = jw5Var;
                                    ch9 ch9Var3 = ch9Var2;
                                    acc accVar = (acc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) accVar.H).document.id;
                                            boolean contains = ch9Var3.c.k.contains(Long.valueOf(j));
                                            vg9 vg9Var22 = ch9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vg9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vg9Var22.g;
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
                                                vg9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vg9Var22.p();
                                            jw5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) accVar.H).backdrop_id;
                                            boolean contains2 = ch9Var3.c.l.contains(Integer.valueOf(i32));
                                            vg9 vg9Var32 = ch9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vg9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vg9Var32.h;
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
                                                vg9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vg9Var32.p();
                                            jw5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) accVar.H).document.id;
                                            boolean contains3 = ch9Var3.c.m.contains(Long.valueOf(j3));
                                            vg9 vg9Var4 = ch9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vg9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vg9Var4.i;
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
                                                vg9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vg9Var4.p();
                                            jw5Var22.v();
                                            return;
                                    }
                                }
                            };
                            trb trbVar = dh9Var.J0;
                            Context context2 = context;
                            p34 p34Var = new p34(context2, i, 0, false, ggcVar, lgcVar, null, trbVar, (byte) 6);
                            p34Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232756);
                            vsb.s(imageView, xrb.F8, dh9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lu3 lu3Var = new lu3(context2, dh9Var.J0);
                            lu3Var.setTextSize(1, 16.0f);
                            lu3Var.setInputType(573441);
                            lu3Var.setRawInputType(573441);
                            vsb.D(lu3Var, xrb.A6, dh9Var.J0);
                            vsb.l(lu3Var, 30, xrb.G6, dh9Var.J0);
                            lu3Var.setCursorSize(hl.M(19.0f));
                            lu3Var.setCursorWidth(1.5f);
                            lu3Var.setHint(xd6.M0(2131749948, null));
                            vsb.X(lu3Var, xrb.E8, dh9Var.J0);
                            lu3Var.setBackground(null);
                            frameLayout.addView(lu3Var, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lu3Var.addTextChangedListener(new qy(strArr, p34Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                jw5Var.r(frameLayout, rwe.o(-1, 44));
                                jw5Var.k();
                            }
                            if (!vg9Var.k.isEmpty()) {
                                jw5Var.b(2131232365, xd6.M0(2131745390, null), new zg9(ch9Var2, (byte) 0), false);
                            }
                            jw5Var.q(p34Var);
                            jw5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        vg9 vg9Var2 = ch9Var2.c;
                        if (!vg9Var2.h.isEmpty()) {
                            final jw5 jw5Var2 = new jw5(dh9Var.c, dh9Var.J0, dh9Var.X1, false, true, false);
                            jw5Var2.t = false;
                            jw5Var2.j0 = true;
                            jw5Var2.d0(0.0f, hl.M(-8.0f));
                            jw5Var2.c0 = true;
                            jw5Var2.p = new xn1(jw5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(vg9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ch9 ch9Var3 = ch9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = dh9Var.a;
                            ggc ggcVar2 = new ggc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    ch9 ch9Var3 = ch9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jdc jdcVar = (jdc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = hl.J3(lowerCase);
                                            vg9 vg9Var22 = ch9Var3.c;
                                            boolean isEmpty = vg9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vg9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jl9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) vg9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pg9.b;
                                                    acc K = acc.K(pg9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(lg9.i(xd6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jdc jdcVar2 = (jdc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = hl.J3(lowerCase2);
                                            vg9 vg9Var32 = ch9Var3.c;
                                            boolean isEmpty2 = vg9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vg9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jl9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vg9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fg9.b;
                                                acc K2 = acc.K(fg9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(lg9.i(xd6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jdc jdcVar3 = (jdc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = hl.J3(lowerCase3);
                                            vg9 vg9Var4 = ch9Var3.c;
                                            boolean isEmpty3 = vg9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vg9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jl9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vg9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sg9.b;
                                                acc K3 = acc.K(sg9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(lg9.i(xd6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            lgc lgcVar2 = new lgc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    jw5 jw5Var22 = jw5Var2;
                                    ch9 ch9Var3 = ch9Var2;
                                    acc accVar = (acc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) accVar.H).document.id;
                                            boolean contains = ch9Var3.c.k.contains(Long.valueOf(j));
                                            vg9 vg9Var22 = ch9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vg9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vg9Var22.g;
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
                                                vg9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vg9Var22.p();
                                            jw5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) accVar.H).backdrop_id;
                                            boolean contains2 = ch9Var3.c.l.contains(Integer.valueOf(i32));
                                            vg9 vg9Var32 = ch9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vg9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vg9Var32.h;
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
                                                vg9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vg9Var32.p();
                                            jw5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) accVar.H).document.id;
                                            boolean contains3 = ch9Var3.c.m.contains(Long.valueOf(j3));
                                            vg9 vg9Var4 = ch9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vg9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vg9Var4.i;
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
                                                vg9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vg9Var4.p();
                                            jw5Var22.v();
                                            return;
                                    }
                                }
                            };
                            trb trbVar2 = dh9Var.J0;
                            Context context3 = context;
                            p34 p34Var2 = new p34(context3, i2, 0, false, ggcVar2, lgcVar2, null, trbVar2, (byte) 7);
                            p34Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232756);
                            vsb.s(imageView2, xrb.F8, dh9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lu3 lu3Var2 = new lu3(context3, dh9Var.J0);
                            lu3Var2.setTextSize(1, 16.0f);
                            lu3Var2.setInputType(573441);
                            lu3Var2.setRawInputType(573441);
                            vsb.D(lu3Var2, xrb.A6, dh9Var.J0);
                            vsb.l(lu3Var2, 30, xrb.G6, dh9Var.J0);
                            lu3Var2.setCursorSize(hl.M(19.0f));
                            lu3Var2.setCursorWidth(1.5f);
                            lu3Var2.setHint(xd6.M0(2131749948, null));
                            vsb.X(lu3Var2, xrb.E8, dh9Var.J0);
                            lu3Var2.setBackground(null);
                            frameLayout2.addView(lu3Var2, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lu3Var2.addTextChangedListener(new qy(strArr2, p34Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                jw5Var2.r(frameLayout2, rwe.o(-1, 44));
                                jw5Var2.k();
                            }
                            if (!vg9Var2.l.isEmpty()) {
                                jw5Var2.b(2131232365, xd6.M0(2131745390, null), new zg9(ch9Var2, (byte) 1), false);
                            }
                            jw5Var2.q(p34Var2);
                            jw5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        vg9 vg9Var3 = ch9Var2.c;
                        if (!vg9Var3.i.isEmpty()) {
                            final jw5 jw5Var3 = new jw5(dh9Var.c, dh9Var.J0, dh9Var.Y1, false, true, false);
                            jw5Var3.t = false;
                            jw5Var3.j0 = true;
                            jw5Var3.d0(0.0f, hl.M(-8.0f));
                            jw5Var3.c0 = true;
                            jw5Var3.p = new xn1(jw5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(vg9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ch9 ch9Var3 = ch9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = dh9Var.a;
                            ggc ggcVar3 = new ggc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    ch9 ch9Var3 = ch9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jdc jdcVar = (jdc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = hl.J3(lowerCase);
                                            vg9 vg9Var22 = ch9Var3.c;
                                            boolean isEmpty = vg9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vg9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jl9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) vg9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pg9.b;
                                                    acc K = acc.K(pg9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(lg9.i(xd6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jdc jdcVar2 = (jdc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = hl.J3(lowerCase2);
                                            vg9 vg9Var32 = ch9Var3.c;
                                            boolean isEmpty2 = vg9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vg9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jl9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vg9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fg9.b;
                                                acc K2 = acc.K(fg9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(lg9.i(xd6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jdc jdcVar3 = (jdc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = hl.J3(lowerCase3);
                                            vg9 vg9Var4 = ch9Var3.c;
                                            boolean isEmpty3 = vg9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vg9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jl9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vg9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sg9.b;
                                                acc K3 = acc.K(sg9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(lg9.i(xd6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            lgc lgcVar3 = new lgc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    jw5 jw5Var22 = jw5Var3;
                                    ch9 ch9Var3 = ch9Var2;
                                    acc accVar = (acc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) accVar.H).document.id;
                                            boolean contains = ch9Var3.c.k.contains(Long.valueOf(j));
                                            vg9 vg9Var22 = ch9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vg9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vg9Var22.g;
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
                                                vg9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vg9Var22.p();
                                            jw5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) accVar.H).backdrop_id;
                                            boolean contains2 = ch9Var3.c.l.contains(Integer.valueOf(i32));
                                            vg9 vg9Var32 = ch9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vg9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vg9Var32.h;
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
                                                vg9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vg9Var32.p();
                                            jw5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) accVar.H).document.id;
                                            boolean contains3 = ch9Var3.c.m.contains(Long.valueOf(j3));
                                            vg9 vg9Var4 = ch9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vg9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vg9Var4.i;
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
                                                vg9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vg9Var4.p();
                                            jw5Var22.v();
                                            return;
                                    }
                                }
                            };
                            trb trbVar3 = dh9Var.J0;
                            Context context4 = context;
                            p34 p34Var3 = new p34(context4, i3, 0, false, ggcVar3, lgcVar3, null, trbVar3, (byte) 8);
                            p34Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232756);
                            vsb.s(imageView3, xrb.F8, dh9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lu3 lu3Var3 = new lu3(context4, dh9Var.J0);
                            lu3Var3.setTextSize(1, 16.0f);
                            lu3Var3.setInputType(573441);
                            lu3Var3.setRawInputType(573441);
                            vsb.D(lu3Var3, xrb.A6, dh9Var.J0);
                            vsb.l(lu3Var3, 30, xrb.G6, dh9Var.J0);
                            lu3Var3.setCursorSize(hl.M(19.0f));
                            lu3Var3.setCursorWidth(1.5f);
                            lu3Var3.setHint(xd6.M0(2131749948, null));
                            vsb.X(lu3Var3, xrb.E8, dh9Var.J0);
                            lu3Var3.setBackground(null);
                            frameLayout3.addView(lu3Var3, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lu3Var3.addTextChangedListener(new qy(strArr3, p34Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                jw5Var3.r(frameLayout3, rwe.o(-1, 44));
                                jw5Var3.k();
                            }
                            if (!vg9Var3.m.isEmpty()) {
                                jw5Var3.b(2131232365, xd6.M0(2131745390, null), new zg9(ch9Var2, (byte) 2), false);
                            }
                            jw5Var3.q(p34Var3);
                            jw5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        ng9 ng9Var4 = new ng9(this.J0, context, false);
        this.Y1 = ng9Var4;
        ng9Var4.setValue(xd6.M0(2131750333, null));
        linearLayout.addView(ng9Var4, rwe.t(-2, -2, 16, 0, 0, 0, 0));
        ng9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final dh9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final ch9 ch9Var2 = ch9Var;
                dh9 dh9Var = this.b;
                switch (b) {
                    case 0:
                        vg9 vg9Var = ch9Var2.c;
                        if (!vg9Var.g.isEmpty()) {
                            final jw5 jw5Var = new jw5(dh9Var.c, dh9Var.J0, dh9Var.W1, false, true, false);
                            jw5Var.t = false;
                            jw5Var.j0 = true;
                            jw5Var.d0(0.0f, hl.M(-8.0f));
                            jw5Var.c0 = true;
                            jw5Var.p = new xn1(jw5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(vg9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ch9 ch9Var3 = ch9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = dh9Var.a;
                            ggc ggcVar = new ggc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    ch9 ch9Var3 = ch9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jdc jdcVar = (jdc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = hl.J3(lowerCase);
                                            vg9 vg9Var22 = ch9Var3.c;
                                            boolean isEmpty = vg9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vg9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jl9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) vg9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pg9.b;
                                                    acc K = acc.K(pg9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(lg9.i(xd6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jdc jdcVar2 = (jdc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = hl.J3(lowerCase2);
                                            vg9 vg9Var32 = ch9Var3.c;
                                            boolean isEmpty2 = vg9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vg9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jl9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vg9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fg9.b;
                                                acc K2 = acc.K(fg9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(lg9.i(xd6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jdc jdcVar3 = (jdc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = hl.J3(lowerCase3);
                                            vg9 vg9Var4 = ch9Var3.c;
                                            boolean isEmpty3 = vg9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vg9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jl9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vg9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sg9.b;
                                                acc K3 = acc.K(sg9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(lg9.i(xd6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            lgc lgcVar = new lgc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    jw5 jw5Var22 = jw5Var;
                                    ch9 ch9Var3 = ch9Var2;
                                    acc accVar = (acc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) accVar.H).document.id;
                                            boolean contains = ch9Var3.c.k.contains(Long.valueOf(j));
                                            vg9 vg9Var22 = ch9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vg9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vg9Var22.g;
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
                                                vg9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vg9Var22.p();
                                            jw5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) accVar.H).backdrop_id;
                                            boolean contains2 = ch9Var3.c.l.contains(Integer.valueOf(i32));
                                            vg9 vg9Var32 = ch9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vg9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vg9Var32.h;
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
                                                vg9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vg9Var32.p();
                                            jw5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) accVar.H).document.id;
                                            boolean contains3 = ch9Var3.c.m.contains(Long.valueOf(j3));
                                            vg9 vg9Var4 = ch9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vg9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vg9Var4.i;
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
                                                vg9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vg9Var4.p();
                                            jw5Var22.v();
                                            return;
                                    }
                                }
                            };
                            trb trbVar = dh9Var.J0;
                            Context context2 = context;
                            p34 p34Var = new p34(context2, i, 0, false, ggcVar, lgcVar, null, trbVar, (byte) 6);
                            p34Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232756);
                            vsb.s(imageView, xrb.F8, dh9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lu3 lu3Var = new lu3(context2, dh9Var.J0);
                            lu3Var.setTextSize(1, 16.0f);
                            lu3Var.setInputType(573441);
                            lu3Var.setRawInputType(573441);
                            vsb.D(lu3Var, xrb.A6, dh9Var.J0);
                            vsb.l(lu3Var, 30, xrb.G6, dh9Var.J0);
                            lu3Var.setCursorSize(hl.M(19.0f));
                            lu3Var.setCursorWidth(1.5f);
                            lu3Var.setHint(xd6.M0(2131749948, null));
                            vsb.X(lu3Var, xrb.E8, dh9Var.J0);
                            lu3Var.setBackground(null);
                            frameLayout.addView(lu3Var, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lu3Var.addTextChangedListener(new qy(strArr, p34Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                jw5Var.r(frameLayout, rwe.o(-1, 44));
                                jw5Var.k();
                            }
                            if (!vg9Var.k.isEmpty()) {
                                jw5Var.b(2131232365, xd6.M0(2131745390, null), new zg9(ch9Var2, (byte) 0), false);
                            }
                            jw5Var.q(p34Var);
                            jw5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        vg9 vg9Var2 = ch9Var2.c;
                        if (!vg9Var2.h.isEmpty()) {
                            final jw5 jw5Var2 = new jw5(dh9Var.c, dh9Var.J0, dh9Var.X1, false, true, false);
                            jw5Var2.t = false;
                            jw5Var2.j0 = true;
                            jw5Var2.d0(0.0f, hl.M(-8.0f));
                            jw5Var2.c0 = true;
                            jw5Var2.p = new xn1(jw5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(vg9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ch9 ch9Var3 = ch9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = dh9Var.a;
                            ggc ggcVar2 = new ggc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    ch9 ch9Var3 = ch9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jdc jdcVar = (jdc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = hl.J3(lowerCase);
                                            vg9 vg9Var22 = ch9Var3.c;
                                            boolean isEmpty = vg9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vg9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jl9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) vg9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pg9.b;
                                                    acc K = acc.K(pg9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(lg9.i(xd6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jdc jdcVar2 = (jdc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = hl.J3(lowerCase2);
                                            vg9 vg9Var32 = ch9Var3.c;
                                            boolean isEmpty2 = vg9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vg9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jl9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vg9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fg9.b;
                                                acc K2 = acc.K(fg9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(lg9.i(xd6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jdc jdcVar3 = (jdc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = hl.J3(lowerCase3);
                                            vg9 vg9Var4 = ch9Var3.c;
                                            boolean isEmpty3 = vg9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vg9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jl9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vg9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sg9.b;
                                                acc K3 = acc.K(sg9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(lg9.i(xd6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            lgc lgcVar2 = new lgc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    jw5 jw5Var22 = jw5Var2;
                                    ch9 ch9Var3 = ch9Var2;
                                    acc accVar = (acc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) accVar.H).document.id;
                                            boolean contains = ch9Var3.c.k.contains(Long.valueOf(j));
                                            vg9 vg9Var22 = ch9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vg9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vg9Var22.g;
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
                                                vg9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vg9Var22.p();
                                            jw5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) accVar.H).backdrop_id;
                                            boolean contains2 = ch9Var3.c.l.contains(Integer.valueOf(i32));
                                            vg9 vg9Var32 = ch9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vg9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vg9Var32.h;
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
                                                vg9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vg9Var32.p();
                                            jw5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) accVar.H).document.id;
                                            boolean contains3 = ch9Var3.c.m.contains(Long.valueOf(j3));
                                            vg9 vg9Var4 = ch9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vg9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vg9Var4.i;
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
                                                vg9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vg9Var4.p();
                                            jw5Var22.v();
                                            return;
                                    }
                                }
                            };
                            trb trbVar2 = dh9Var.J0;
                            Context context3 = context;
                            p34 p34Var2 = new p34(context3, i2, 0, false, ggcVar2, lgcVar2, null, trbVar2, (byte) 7);
                            p34Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232756);
                            vsb.s(imageView2, xrb.F8, dh9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lu3 lu3Var2 = new lu3(context3, dh9Var.J0);
                            lu3Var2.setTextSize(1, 16.0f);
                            lu3Var2.setInputType(573441);
                            lu3Var2.setRawInputType(573441);
                            vsb.D(lu3Var2, xrb.A6, dh9Var.J0);
                            vsb.l(lu3Var2, 30, xrb.G6, dh9Var.J0);
                            lu3Var2.setCursorSize(hl.M(19.0f));
                            lu3Var2.setCursorWidth(1.5f);
                            lu3Var2.setHint(xd6.M0(2131749948, null));
                            vsb.X(lu3Var2, xrb.E8, dh9Var.J0);
                            lu3Var2.setBackground(null);
                            frameLayout2.addView(lu3Var2, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lu3Var2.addTextChangedListener(new qy(strArr2, p34Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                jw5Var2.r(frameLayout2, rwe.o(-1, 44));
                                jw5Var2.k();
                            }
                            if (!vg9Var2.l.isEmpty()) {
                                jw5Var2.b(2131232365, xd6.M0(2131745390, null), new zg9(ch9Var2, (byte) 1), false);
                            }
                            jw5Var2.q(p34Var2);
                            jw5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        vg9 vg9Var3 = ch9Var2.c;
                        if (!vg9Var3.i.isEmpty()) {
                            final jw5 jw5Var3 = new jw5(dh9Var.c, dh9Var.J0, dh9Var.Y1, false, true, false);
                            jw5Var3.t = false;
                            jw5Var3.j0 = true;
                            jw5Var3.d0(0.0f, hl.M(-8.0f));
                            jw5Var3.c0 = true;
                            jw5Var3.p = new xn1(jw5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(vg9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    ch9 ch9Var3 = ch9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ch9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ch9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ch9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = dh9Var.a;
                            ggc ggcVar3 = new ggc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b2 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    ch9 ch9Var3 = ch9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            jdc jdcVar = (jdc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = hl.J3(lowerCase);
                                            vg9 vg9Var22 = ch9Var3.c;
                                            boolean isEmpty = vg9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vg9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jl9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) vg9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pg9.b;
                                                    acc K = acc.K(pg9.class);
                                                    K.H = stargiftattributemodel;
                                                    K.m = lowerCase;
                                                    K.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    K.L(z3);
                                                    arrayList32.add(K);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(lg9.i(xd6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            jdc jdcVar2 = (jdc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = hl.J3(lowerCase2);
                                            vg9 vg9Var32 = ch9Var3.c;
                                            boolean isEmpty2 = vg9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vg9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jl9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vg9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fg9.b;
                                                acc K2 = acc.K(fg9.class);
                                                K2.H = stargiftattributebackdrop;
                                                K2.m = lowerCase2;
                                                K2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                K2.L(z4);
                                                arrayList4.add(K2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(lg9.i(xd6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            jdc jdcVar3 = (jdc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = hl.J3(lowerCase3);
                                            vg9 vg9Var4 = ch9Var3.c;
                                            boolean isEmpty3 = vg9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vg9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jl9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(J33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vg9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sg9.b;
                                                acc K3 = acc.K(sg9.class);
                                                K3.H = stargiftattributepattern;
                                                K3.m = lowerCase3;
                                                K3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                K3.L(z5);
                                                arrayList5.add(K3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(lg9.i(xd6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            lgc lgcVar3 = new lgc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i22 = 0;
                                    jw5 jw5Var22 = jw5Var3;
                                    ch9 ch9Var3 = ch9Var2;
                                    acc accVar = (acc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f3 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) accVar.H).document.id;
                                            boolean contains = ch9Var3.c.k.contains(Long.valueOf(j));
                                            vg9 vg9Var22 = ch9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vg9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vg9Var22.g;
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
                                                vg9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vg9Var22.p();
                                            jw5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) accVar.H).backdrop_id;
                                            boolean contains2 = ch9Var3.c.l.contains(Integer.valueOf(i32));
                                            vg9 vg9Var32 = ch9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vg9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vg9Var32.h;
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
                                                vg9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vg9Var32.p();
                                            jw5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) accVar.H).document.id;
                                            boolean contains3 = ch9Var3.c.m.contains(Long.valueOf(j3));
                                            vg9 vg9Var4 = ch9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vg9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vg9Var4.i;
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
                                                vg9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vg9Var4.p();
                                            jw5Var22.v();
                                            return;
                                    }
                                }
                            };
                            trb trbVar3 = dh9Var.J0;
                            Context context4 = context;
                            p34 p34Var3 = new p34(context4, i3, 0, false, ggcVar3, lgcVar3, null, trbVar3, (byte) 8);
                            p34Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232756);
                            vsb.s(imageView3, xrb.F8, dh9Var.J0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, rwe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lu3 lu3Var3 = new lu3(context4, dh9Var.J0);
                            lu3Var3.setTextSize(1, 16.0f);
                            lu3Var3.setInputType(573441);
                            lu3Var3.setRawInputType(573441);
                            vsb.D(lu3Var3, xrb.A6, dh9Var.J0);
                            vsb.l(lu3Var3, 30, xrb.G6, dh9Var.J0);
                            lu3Var3.setCursorSize(hl.M(19.0f));
                            lu3Var3.setCursorWidth(1.5f);
                            lu3Var3.setHint(xd6.M0(2131749948, null));
                            vsb.X(lu3Var3, xrb.E8, dh9Var.J0);
                            lu3Var3.setBackground(null);
                            frameLayout3.addView(lu3Var3, rwe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lu3Var3.addTextChangedListener(new qy(strArr3, p34Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                jw5Var3.r(frameLayout3, rwe.o(-1, 44));
                                jw5Var3.k();
                            }
                            if (!vg9Var3.m.isEmpty()) {
                                jw5Var3.b(2131232365, xd6.M0(2131745390, null), new zg9(ch9Var2, (byte) 2), false);
                            }
                            jw5Var3.q(p34Var3);
                            jw5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        u75 u75Var = new u75(3);
        u75Var.O = new cr1(this, (byte) 14);
        this.n1.setLayoutManager(u75Var);
        this.n1.setOnItemClickListener(new rb8(this, ch9Var, (byte) 21));
        this.n1.setPadding(hl.M(8.0f) + this.u0, 0, hl.M(8.0f) + this.u0, 0);
        this.n1.setOnScrollListener(new jc8(this, (byte) 12));
        lc3 lc3Var = new lc3();
        lc3Var.m = false;
        lc3Var.C = false;
        lc3Var.o(v43.h);
        lc3Var.n(350L);
        this.n1.setItemAnimator(lc3Var);
        this.n1.setItemSelectorColorProvider(new vd8((byte) 20));
        dxa dxaVar = new dxa(context);
        this.Z1 = dxaVar;
        int M = hl.M(20.0f);
        int M2 = hl.M(9.0f);
        dxaVar.h = M;
        dxaVar.n = M2;
        dxaVar.setRoundRadius(hl.M(22.0f));
        dxaVar.setFullRect(true);
        hl.l2(new hl9(dxaVar, (byte) 8), 12.0f, 12, new ArrayList());
        dxaVar.setPivotY(0.0f);
        this.c.addView(dxaVar, rwe.e(-1, -2, 55));
        this.d2.O(false);
        ch9Var.d = new ah9(this, (byte) 1);
    }

    @Override
    public final qa9 H0(ra9 ra9Var) {
        wb wbVar = new wb(this, ra9Var, getContext(), this.a, new wl8(this, (byte) 10), this.J0, (byte) 3);
        this.d2 = wbVar;
        return wbVar;
    }

    @Override
    public final CharSequence K0() {
        String str = this.S1;
        if (str != null) {
            return str;
        }
        return xd6.M0(2131749709, null);
    }

    @Override
    public final void P0(float f) {
        float y = this.b.getY() + f;
        dxa dxaVar = this.Z1;
        float measuredHeight = y - dxaVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + hl.M(8.0f)) / dxaVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / hl.O(128.0f))));
        }
        dxaVar.setScaleX(l);
        dxaVar.setScaleY(l);
        dxaVar.setAlpha(hl.y1(l, 0.5f, 1.0f));
        dxaVar.setTranslationY(measuredHeight);
    }

    public final void Z0() {
        int S;
        acc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            ra9 ra9Var = this.n1;
            if (i >= ra9Var.getChildCount()) {
                break;
            }
            View childAt = ra9Var.getChildAt(i);
            if ((childAt instanceof ul4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.d2.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        ch9 ch9Var = this.T1;
        if (z) {
            ch9Var.b.a();
        }
        if (z2) {
            ch9Var.c.o(false);
        }
    }
}
