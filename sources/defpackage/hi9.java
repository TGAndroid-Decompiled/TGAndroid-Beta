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
public final class hi9 extends zy0 {
    public static final int b2 = 0;
    public final String O1;
    public final gi9 P1;
    public final HorizontalScrollView Q1;
    public final rh9 R1;
    public final rh9 S1;
    public final rh9 T1;
    public final rh9 U1;
    public final iya V1;
    public n72 W1;
    public final HashSet X1;
    public boolean Y1;
    public vb Z1;
    public boolean a2;

    public hi9(final Context context, String str, final gi9 gi9Var) {
        super(2, (atb) null, context, false);
        this.X1 = new HashSet();
        this.A1 = gl.M(12.0f);
        G();
        this.O1 = str;
        this.P1 = gi9Var;
        this.k1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(gl.M(11.0f), gl.M(6.0f), gl.M(11.0f), gl.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.Q1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        rh9 rh9Var = new rh9(this.H0, context, false);
        this.R1 = rh9Var;
        rh9Var.setSorting(gi9Var.c.q);
        linearLayout.addView(rh9Var, vxe.t(-2, -2, 16, 0, 0, 6, 0));
        rh9Var.setOnClickListener(new f29(this, gi9Var, (byte) 5));
        rh9 rh9Var2 = new rh9(this.H0, context, false);
        this.S1 = rh9Var2;
        rh9Var2.setValue(ue6.M0(2131750340, null));
        linearLayout.addView(rh9Var2, vxe.t(-2, -2, 16, 0, 0, 6, 0));
        rh9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final hi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final gi9 gi9Var2 = gi9Var;
                hi9 hi9Var = this.b;
                switch (b) {
                    case 0:
                        zh9 zh9Var = gi9Var2.c;
                        if (!zh9Var.g.isEmpty()) {
                            final hx5 hx5Var = new hx5(hi9Var.c, hi9Var.H0, hi9Var.S1, false, true, false);
                            hx5Var.t = false;
                            hx5Var.j0 = true;
                            hx5Var.d0(0.0f, gl.M(-8.0f));
                            hx5Var.c0 = true;
                            hx5Var.p = new jo1(hx5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(zh9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = hi9Var.a;
                            ohc ohcVar = new ohc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i2;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList2 = arrayList;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            qec qecVar = (qec) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var2 = gi9Var3.c;
                                            boolean isEmpty = zh9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || nm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = th9.b;
                                                    hdc L = hdc.L(th9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList3.add(L);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(ph9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            qec qecVar2 = (qec) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var3 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList2.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!nm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) zh9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = jh9.b;
                                                hdc L2 = hdc.L(jh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ph9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            qec qecVar3 = (qec) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList2.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !nm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i2 = z;
                                                } else {
                                                    i2 = num3.intValue();
                                                }
                                                int i8 = wh9.b;
                                                hdc L3 = hdc.L(wh9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i2;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ph9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            thc thcVar = new thc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i2 = 0;
                                    hx5 hx5Var2 = hx5Var;
                                    gi9 gi9Var3 = gi9Var2;
                                    hdc hdcVar = (hdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) hdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var2 = gi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = zh9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = zh9Var2.g;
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
                                                zh9Var2.k.remove(Long.valueOf(j));
                                            }
                                            zh9Var2.p();
                                            hx5Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) hdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i3));
                                            zh9 zh9Var3 = gi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = zh9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = zh9Var3.h;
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
                                                zh9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            zh9Var3.p();
                                            hx5Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) hdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            zh9Var4.p();
                                            hx5Var2.v();
                                            return;
                                    }
                                }
                            };
                            atb atbVar = hi9Var.H0;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, ohcVar, thcVar, null, atbVar, (byte) 6);
                            l44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232757);
                            cub.s(imageView, etb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var = new fv3(context2, hi9Var.H0);
                            fv3Var.setTextSize(1, 16.0f);
                            fv3Var.setInputType(573441);
                            fv3Var.setRawInputType(573441);
                            cub.D(fv3Var, etb.A6, hi9Var.H0);
                            cub.l(fv3Var, 30, etb.G6, hi9Var.H0);
                            fv3Var.setCursorSize(gl.M(19.0f));
                            fv3Var.setCursorWidth(1.5f);
                            fv3Var.setHint(ue6.M0(2131749948, null));
                            cub.X(fv3Var, etb.E8, hi9Var.H0);
                            fv3Var.setBackground(null);
                            frameLayout.addView(fv3Var, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                hx5Var.r(frameLayout, vxe.o(-1, 44));
                                hx5Var.k();
                            }
                            if (!zh9Var.k.isEmpty()) {
                                hx5Var.b(2131232365, ue6.M0(2131745388, null), new di9(gi9Var2, (byte) 0), false);
                            }
                            hx5Var.q(l44Var);
                            hx5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        zh9 zh9Var2 = gi9Var2.c;
                        if (!zh9Var2.h.isEmpty()) {
                            final hx5 hx5Var2 = new hx5(hi9Var.c, hi9Var.H0, hi9Var.T1, false, true, false);
                            hx5Var2.t = false;
                            hx5Var2.j0 = true;
                            hx5Var2.d0(0.0f, gl.M(-8.0f));
                            hx5Var2.c0 = true;
                            hx5Var2.p = new jo1(hx5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(zh9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = hi9Var.a;
                            ohc ohcVar2 = new ohc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            qec qecVar = (qec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList22.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || nm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = th9.b;
                                                    hdc L = hdc.L(th9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList3.add(L);
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                arrayList3.add(ph9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            qec qecVar2 = (qec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var3 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!nm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) zh9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = jh9.b;
                                                hdc L2 = hdc.L(jh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ph9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            qec qecVar3 = (qec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !nm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = wh9.b;
                                                hdc L3 = hdc.L(wh9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ph9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            thc thcVar2 = new thc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var2;
                                    gi9 gi9Var3 = gi9Var2;
                                    hdc hdcVar = (hdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) hdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            zh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) hdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i3));
                                            zh9 zh9Var3 = gi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = zh9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = zh9Var3.h;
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
                                                zh9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            zh9Var3.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) hdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            zh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            atb atbVar2 = hi9Var.H0;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i2, 0, false, ohcVar2, thcVar2, null, atbVar2, (byte) 7);
                            l44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232757);
                            cub.s(imageView2, etb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var2 = new fv3(context3, hi9Var.H0);
                            fv3Var2.setTextSize(1, 16.0f);
                            fv3Var2.setInputType(573441);
                            fv3Var2.setRawInputType(573441);
                            cub.D(fv3Var2, etb.A6, hi9Var.H0);
                            cub.l(fv3Var2, 30, etb.G6, hi9Var.H0);
                            fv3Var2.setCursorSize(gl.M(19.0f));
                            fv3Var2.setCursorWidth(1.5f);
                            fv3Var2.setHint(ue6.M0(2131749948, null));
                            cub.X(fv3Var2, etb.E8, hi9Var.H0);
                            fv3Var2.setBackground(null);
                            frameLayout2.addView(fv3Var2, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var2.addTextChangedListener(new cz(strArr2, l44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                hx5Var2.r(frameLayout2, vxe.o(-1, 44));
                                hx5Var2.k();
                            }
                            if (!zh9Var2.l.isEmpty()) {
                                hx5Var2.b(2131232365, ue6.M0(2131745388, null), new di9(gi9Var2, (byte) 1), false);
                            }
                            hx5Var2.q(l44Var2);
                            hx5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        zh9 zh9Var3 = gi9Var2.c;
                        if (!zh9Var3.i.isEmpty()) {
                            final hx5 hx5Var3 = new hx5(hi9Var.c, hi9Var.H0, hi9Var.U1, false, true, false);
                            hx5Var3.t = false;
                            hx5Var3.j0 = true;
                            hx5Var3.d0(0.0f, gl.M(-8.0f));
                            hx5Var3.c0 = true;
                            hx5Var3.p = new jo1(hx5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(zh9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = hi9Var.a;
                            ohc ohcVar3 = new ohc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            qec qecVar = (qec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || nm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = th9.b;
                                                    hdc L = hdc.L(th9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ph9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            qec qecVar2 = (qec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!nm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = jh9.b;
                                                hdc L2 = hdc.L(jh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ph9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            qec qecVar3 = (qec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !nm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = wh9.b;
                                                hdc L3 = hdc.L(wh9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ph9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            thc thcVar3 = new thc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var3;
                                    gi9 gi9Var3 = gi9Var2;
                                    hdc hdcVar = (hdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) hdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            zh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) hdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            zh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) hdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            zh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            atb atbVar3 = hi9Var.H0;
                            Context context4 = context;
                            l44 l44Var3 = new l44(context4, i3, 0, false, ohcVar3, thcVar3, null, atbVar3, (byte) 8);
                            l44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232757);
                            cub.s(imageView3, etb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var3 = new fv3(context4, hi9Var.H0);
                            fv3Var3.setTextSize(1, 16.0f);
                            fv3Var3.setInputType(573441);
                            fv3Var3.setRawInputType(573441);
                            cub.D(fv3Var3, etb.A6, hi9Var.H0);
                            cub.l(fv3Var3, 30, etb.G6, hi9Var.H0);
                            fv3Var3.setCursorSize(gl.M(19.0f));
                            fv3Var3.setCursorWidth(1.5f);
                            fv3Var3.setHint(ue6.M0(2131749948, null));
                            cub.X(fv3Var3, etb.E8, hi9Var.H0);
                            fv3Var3.setBackground(null);
                            frameLayout3.addView(fv3Var3, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var3.addTextChangedListener(new cz(strArr3, l44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                hx5Var3.r(frameLayout3, vxe.o(-1, 44));
                                hx5Var3.k();
                            }
                            if (!zh9Var3.m.isEmpty()) {
                                hx5Var3.b(2131232365, ue6.M0(2131745388, null), new di9(gi9Var2, (byte) 2), false);
                            }
                            hx5Var3.q(l44Var3);
                            hx5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        rh9 rh9Var3 = new rh9(this.H0, context, false);
        this.T1 = rh9Var3;
        rh9Var3.setValue(ue6.M0(2131750341, null));
        linearLayout.addView(rh9Var3, vxe.t(-2, -2, 16, 0, 0, 6, 0));
        rh9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final hi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final gi9 gi9Var2 = gi9Var;
                hi9 hi9Var = this.b;
                switch (b) {
                    case 0:
                        zh9 zh9Var = gi9Var2.c;
                        if (!zh9Var.g.isEmpty()) {
                            final hx5 hx5Var = new hx5(hi9Var.c, hi9Var.H0, hi9Var.S1, false, true, false);
                            hx5Var.t = false;
                            hx5Var.j0 = true;
                            hx5Var.d0(0.0f, gl.M(-8.0f));
                            hx5Var.c0 = true;
                            hx5Var.p = new jo1(hx5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(zh9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = hi9Var.a;
                            ohc ohcVar = new ohc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            qec qecVar = (qec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || nm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = th9.b;
                                                    hdc L = hdc.L(th9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ph9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            qec qecVar2 = (qec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!nm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = jh9.b;
                                                hdc L2 = hdc.L(jh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ph9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            qec qecVar3 = (qec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !nm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = wh9.b;
                                                hdc L3 = hdc.L(wh9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ph9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            thc thcVar = new thc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var;
                                    gi9 gi9Var3 = gi9Var2;
                                    hdc hdcVar = (hdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) hdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            zh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) hdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            zh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) hdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            zh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            atb atbVar = hi9Var.H0;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, ohcVar, thcVar, null, atbVar, (byte) 6);
                            l44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232757);
                            cub.s(imageView, etb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var = new fv3(context2, hi9Var.H0);
                            fv3Var.setTextSize(1, 16.0f);
                            fv3Var.setInputType(573441);
                            fv3Var.setRawInputType(573441);
                            cub.D(fv3Var, etb.A6, hi9Var.H0);
                            cub.l(fv3Var, 30, etb.G6, hi9Var.H0);
                            fv3Var.setCursorSize(gl.M(19.0f));
                            fv3Var.setCursorWidth(1.5f);
                            fv3Var.setHint(ue6.M0(2131749948, null));
                            cub.X(fv3Var, etb.E8, hi9Var.H0);
                            fv3Var.setBackground(null);
                            frameLayout.addView(fv3Var, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                hx5Var.r(frameLayout, vxe.o(-1, 44));
                                hx5Var.k();
                            }
                            if (!zh9Var.k.isEmpty()) {
                                hx5Var.b(2131232365, ue6.M0(2131745388, null), new di9(gi9Var2, (byte) 0), false);
                            }
                            hx5Var.q(l44Var);
                            hx5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        zh9 zh9Var2 = gi9Var2.c;
                        if (!zh9Var2.h.isEmpty()) {
                            final hx5 hx5Var2 = new hx5(hi9Var.c, hi9Var.H0, hi9Var.T1, false, true, false);
                            hx5Var2.t = false;
                            hx5Var2.j0 = true;
                            hx5Var2.d0(0.0f, gl.M(-8.0f));
                            hx5Var2.c0 = true;
                            hx5Var2.p = new jo1(hx5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(zh9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = hi9Var.a;
                            ohc ohcVar2 = new ohc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            qec qecVar = (qec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || nm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = th9.b;
                                                    hdc L = hdc.L(th9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ph9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            qec qecVar2 = (qec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!nm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = jh9.b;
                                                hdc L2 = hdc.L(jh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ph9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            qec qecVar3 = (qec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !nm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = wh9.b;
                                                hdc L3 = hdc.L(wh9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ph9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            thc thcVar2 = new thc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var2;
                                    gi9 gi9Var3 = gi9Var2;
                                    hdc hdcVar = (hdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) hdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            zh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) hdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            zh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) hdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            zh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            atb atbVar2 = hi9Var.H0;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i2, 0, false, ohcVar2, thcVar2, null, atbVar2, (byte) 7);
                            l44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232757);
                            cub.s(imageView2, etb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var2 = new fv3(context3, hi9Var.H0);
                            fv3Var2.setTextSize(1, 16.0f);
                            fv3Var2.setInputType(573441);
                            fv3Var2.setRawInputType(573441);
                            cub.D(fv3Var2, etb.A6, hi9Var.H0);
                            cub.l(fv3Var2, 30, etb.G6, hi9Var.H0);
                            fv3Var2.setCursorSize(gl.M(19.0f));
                            fv3Var2.setCursorWidth(1.5f);
                            fv3Var2.setHint(ue6.M0(2131749948, null));
                            cub.X(fv3Var2, etb.E8, hi9Var.H0);
                            fv3Var2.setBackground(null);
                            frameLayout2.addView(fv3Var2, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var2.addTextChangedListener(new cz(strArr2, l44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                hx5Var2.r(frameLayout2, vxe.o(-1, 44));
                                hx5Var2.k();
                            }
                            if (!zh9Var2.l.isEmpty()) {
                                hx5Var2.b(2131232365, ue6.M0(2131745388, null), new di9(gi9Var2, (byte) 1), false);
                            }
                            hx5Var2.q(l44Var2);
                            hx5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        zh9 zh9Var3 = gi9Var2.c;
                        if (!zh9Var3.i.isEmpty()) {
                            final hx5 hx5Var3 = new hx5(hi9Var.c, hi9Var.H0, hi9Var.U1, false, true, false);
                            hx5Var3.t = false;
                            hx5Var3.j0 = true;
                            hx5Var3.d0(0.0f, gl.M(-8.0f));
                            hx5Var3.c0 = true;
                            hx5Var3.p = new jo1(hx5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(zh9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = hi9Var.a;
                            ohc ohcVar3 = new ohc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            qec qecVar = (qec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || nm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = th9.b;
                                                    hdc L = hdc.L(th9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ph9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            qec qecVar2 = (qec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!nm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = jh9.b;
                                                hdc L2 = hdc.L(jh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ph9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            qec qecVar3 = (qec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !nm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = wh9.b;
                                                hdc L3 = hdc.L(wh9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ph9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            thc thcVar3 = new thc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var3;
                                    gi9 gi9Var3 = gi9Var2;
                                    hdc hdcVar = (hdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) hdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            zh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) hdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            zh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) hdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            zh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            atb atbVar3 = hi9Var.H0;
                            Context context4 = context;
                            l44 l44Var3 = new l44(context4, i3, 0, false, ohcVar3, thcVar3, null, atbVar3, (byte) 8);
                            l44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232757);
                            cub.s(imageView3, etb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var3 = new fv3(context4, hi9Var.H0);
                            fv3Var3.setTextSize(1, 16.0f);
                            fv3Var3.setInputType(573441);
                            fv3Var3.setRawInputType(573441);
                            cub.D(fv3Var3, etb.A6, hi9Var.H0);
                            cub.l(fv3Var3, 30, etb.G6, hi9Var.H0);
                            fv3Var3.setCursorSize(gl.M(19.0f));
                            fv3Var3.setCursorWidth(1.5f);
                            fv3Var3.setHint(ue6.M0(2131749948, null));
                            cub.X(fv3Var3, etb.E8, hi9Var.H0);
                            fv3Var3.setBackground(null);
                            frameLayout3.addView(fv3Var3, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var3.addTextChangedListener(new cz(strArr3, l44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                hx5Var3.r(frameLayout3, vxe.o(-1, 44));
                                hx5Var3.k();
                            }
                            if (!zh9Var3.m.isEmpty()) {
                                hx5Var3.b(2131232365, ue6.M0(2131745388, null), new di9(gi9Var2, (byte) 2), false);
                            }
                            hx5Var3.q(l44Var3);
                            hx5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        rh9 rh9Var4 = new rh9(this.H0, context, false);
        this.U1 = rh9Var4;
        rh9Var4.setValue(ue6.M0(2131750333, null));
        linearLayout.addView(rh9Var4, vxe.t(-2, -2, 16, 0, 0, 0, 0));
        rh9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final hi9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final gi9 gi9Var2 = gi9Var;
                hi9 hi9Var = this.b;
                switch (b) {
                    case 0:
                        zh9 zh9Var = gi9Var2.c;
                        if (!zh9Var.g.isEmpty()) {
                            final hx5 hx5Var = new hx5(hi9Var.c, hi9Var.H0, hi9Var.S1, false, true, false);
                            hx5Var.t = false;
                            hx5Var.j0 = true;
                            hx5Var.d0(0.0f, gl.M(-8.0f));
                            hx5Var.c0 = true;
                            hx5Var.p = new jo1(hx5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(zh9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = hi9Var.a;
                            ohc ohcVar = new ohc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            qec qecVar = (qec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || nm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = th9.b;
                                                    hdc L = hdc.L(th9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ph9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            qec qecVar2 = (qec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!nm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = jh9.b;
                                                hdc L2 = hdc.L(jh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ph9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            qec qecVar3 = (qec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !nm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = wh9.b;
                                                hdc L3 = hdc.L(wh9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ph9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            thc thcVar = new thc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var;
                                    gi9 gi9Var3 = gi9Var2;
                                    hdc hdcVar = (hdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) hdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            zh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) hdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            zh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) hdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            zh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            atb atbVar = hi9Var.H0;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, ohcVar, thcVar, null, atbVar, (byte) 6);
                            l44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232757);
                            cub.s(imageView, etb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var = new fv3(context2, hi9Var.H0);
                            fv3Var.setTextSize(1, 16.0f);
                            fv3Var.setInputType(573441);
                            fv3Var.setRawInputType(573441);
                            cub.D(fv3Var, etb.A6, hi9Var.H0);
                            cub.l(fv3Var, 30, etb.G6, hi9Var.H0);
                            fv3Var.setCursorSize(gl.M(19.0f));
                            fv3Var.setCursorWidth(1.5f);
                            fv3Var.setHint(ue6.M0(2131749948, null));
                            cub.X(fv3Var, etb.E8, hi9Var.H0);
                            fv3Var.setBackground(null);
                            frameLayout.addView(fv3Var, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                hx5Var.r(frameLayout, vxe.o(-1, 44));
                                hx5Var.k();
                            }
                            if (!zh9Var.k.isEmpty()) {
                                hx5Var.b(2131232365, ue6.M0(2131745388, null), new di9(gi9Var2, (byte) 0), false);
                            }
                            hx5Var.q(l44Var);
                            hx5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        zh9 zh9Var2 = gi9Var2.c;
                        if (!zh9Var2.h.isEmpty()) {
                            final hx5 hx5Var2 = new hx5(hi9Var.c, hi9Var.H0, hi9Var.T1, false, true, false);
                            hx5Var2.t = false;
                            hx5Var2.j0 = true;
                            hx5Var2.d0(0.0f, gl.M(-8.0f));
                            hx5Var2.c0 = true;
                            hx5Var2.p = new jo1(hx5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(zh9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = hi9Var.a;
                            ohc ohcVar2 = new ohc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList2;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            qec qecVar = (qec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || nm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = th9.b;
                                                    hdc L = hdc.L(th9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ph9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            qec qecVar2 = (qec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!nm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = jh9.b;
                                                hdc L2 = hdc.L(jh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ph9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            qec qecVar3 = (qec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !nm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = wh9.b;
                                                hdc L3 = hdc.L(wh9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ph9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            thc thcVar2 = new thc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var2;
                                    gi9 gi9Var3 = gi9Var2;
                                    hdc hdcVar = (hdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) hdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            zh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) hdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            zh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) hdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            zh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            atb atbVar2 = hi9Var.H0;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i2, 0, false, ohcVar2, thcVar2, null, atbVar2, (byte) 7);
                            l44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232757);
                            cub.s(imageView2, etb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var2 = new fv3(context3, hi9Var.H0);
                            fv3Var2.setTextSize(1, 16.0f);
                            fv3Var2.setInputType(573441);
                            fv3Var2.setRawInputType(573441);
                            cub.D(fv3Var2, etb.A6, hi9Var.H0);
                            cub.l(fv3Var2, 30, etb.G6, hi9Var.H0);
                            fv3Var2.setCursorSize(gl.M(19.0f));
                            fv3Var2.setCursorWidth(1.5f);
                            fv3Var2.setHint(ue6.M0(2131749948, null));
                            cub.X(fv3Var2, etb.E8, hi9Var.H0);
                            fv3Var2.setBackground(null);
                            frameLayout2.addView(fv3Var2, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var2.addTextChangedListener(new cz(strArr2, l44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                hx5Var2.r(frameLayout2, vxe.o(-1, 44));
                                hx5Var2.k();
                            }
                            if (!zh9Var2.l.isEmpty()) {
                                hx5Var2.b(2131232365, ue6.M0(2131745388, null), new di9(gi9Var2, (byte) 1), false);
                            }
                            hx5Var2.q(l44Var2);
                            hx5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        zh9 zh9Var3 = gi9Var2.c;
                        if (!zh9Var3.i.isEmpty()) {
                            final hx5 hx5Var3 = new hx5(hi9Var.c, hi9Var.H0, hi9Var.U1, false, true, false);
                            hx5Var3.t = false;
                            hx5Var3.j0 = true;
                            hx5Var3.d0(0.0f, gl.M(-8.0f));
                            hx5Var3.c0 = true;
                            hx5Var3.p = new jo1(hx5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(zh9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    gi9 gi9Var3 = gi9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gi9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gi9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gi9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = hi9Var.a;
                            ohc ohcVar3 = new ohc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    String str2;
                                    int intValue2;
                                    boolean z;
                                    String str3;
                                    int i22;
                                    byte b3 = r4;
                                    boolean z2 = false;
                                    String str4 = " ";
                                    ArrayList arrayList22 = arrayList3;
                                    gi9 gi9Var3 = gi9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            qec qecVar = (qec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            zh9 zh9Var22 = gi9Var3.c;
                                            boolean isEmpty = zh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = zh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || nm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) zh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = th9.b;
                                                    hdc L = hdc.L(th9.class);
                                                    L.H = stargiftattributemodel;
                                                    L.m = lowerCase;
                                                    L.A = intValue;
                                                    if (!TextUtils.isEmpty(lowerCase)) {
                                                        if (!isEmpty && !contains) {
                                                            z3 = true;
                                                        } else {
                                                            z3 = false;
                                                        }
                                                    }
                                                    L.M(z3);
                                                    arrayList32.add(L);
                                                }
                                            }
                                            if (arrayList32.isEmpty()) {
                                                arrayList32.add(ph9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            qec qecVar2 = (qec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            zh9 zh9Var32 = gi9Var3.c;
                                            boolean isEmpty2 = zh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = zh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!nm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) zh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = jh9.b;
                                                hdc L2 = hdc.L(jh9.class);
                                                L2.H = stargiftattributebackdrop;
                                                L2.m = lowerCase2;
                                                L2.A = intValue2;
                                                if (!TextUtils.isEmpty(lowerCase2)) {
                                                    if (!isEmpty2 && !contains2) {
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                    }
                                                }
                                                L2.M(z4);
                                                arrayList4.add(L2);
                                                str5 = str2;
                                            }
                                            if (arrayList4.isEmpty()) {
                                                arrayList4.add(ph9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            qec qecVar3 = (qec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            zh9 zh9Var4 = gi9Var3.c;
                                            boolean isEmpty3 = zh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = zh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !nm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) zh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = wh9.b;
                                                hdc L3 = hdc.L(wh9.class);
                                                L3.H = stargiftattributepattern;
                                                L3.m = lowerCase3;
                                                L3.A = i22;
                                                if (!TextUtils.isEmpty(lowerCase3)) {
                                                    if (!isEmpty3 && !contains3) {
                                                        z5 = true;
                                                    } else {
                                                        z5 = z;
                                                    }
                                                }
                                                L3.M(z5);
                                                arrayList5.add(L3);
                                                z2 = z;
                                                str4 = str3;
                                            }
                                            if (arrayList5.isEmpty()) {
                                                arrayList5.add(ph9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            thc thcVar3 = new thc() {
                                @Override
                                public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var3;
                                    gi9 gi9Var3 = gi9Var2;
                                    hdc hdcVar = (hdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) hdcVar.H).document.id;
                                            boolean contains = gi9Var3.c.k.contains(Long.valueOf(j));
                                            zh9 zh9Var22 = gi9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = zh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = zh9Var22.g;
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
                                                zh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            zh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) hdcVar.H).backdrop_id;
                                            boolean contains2 = gi9Var3.c.l.contains(Integer.valueOf(i32));
                                            zh9 zh9Var32 = gi9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = zh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = zh9Var32.h;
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
                                                zh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            zh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) hdcVar.H).document.id;
                                            boolean contains3 = gi9Var3.c.m.contains(Long.valueOf(j3));
                                            zh9 zh9Var4 = gi9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = zh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = zh9Var4.i;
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
                                                zh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            zh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            atb atbVar3 = hi9Var.H0;
                            Context context4 = context;
                            l44 l44Var3 = new l44(context4, i3, 0, false, ohcVar3, thcVar3, null, atbVar3, (byte) 8);
                            l44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232757);
                            cub.s(imageView3, etb.F8, hi9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, vxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var3 = new fv3(context4, hi9Var.H0);
                            fv3Var3.setTextSize(1, 16.0f);
                            fv3Var3.setInputType(573441);
                            fv3Var3.setRawInputType(573441);
                            cub.D(fv3Var3, etb.A6, hi9Var.H0);
                            cub.l(fv3Var3, 30, etb.G6, hi9Var.H0);
                            fv3Var3.setCursorSize(gl.M(19.0f));
                            fv3Var3.setCursorWidth(1.5f);
                            fv3Var3.setHint(ue6.M0(2131749948, null));
                            cub.X(fv3Var3, etb.E8, hi9Var.H0);
                            fv3Var3.setBackground(null);
                            frameLayout3.addView(fv3Var3, vxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var3.addTextChangedListener(new cz(strArr3, l44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                hx5Var3.r(frameLayout3, vxe.o(-1, 44));
                                hx5Var3.k();
                            }
                            if (!zh9Var3.m.isEmpty()) {
                                hx5Var3.b(2131232365, ue6.M0(2131745388, null), new di9(gi9Var2, (byte) 2), false);
                            }
                            hx5Var3.q(l44Var3);
                            hx5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        r85 r85Var = new r85(3);
        r85Var.O = new nr1(this, (byte) 14);
        this.j1.setLayoutManager(r85Var);
        this.j1.setOnItemClickListener(new wc8(this, gi9Var, (byte) 21));
        this.j1.setPadding(gl.M(8.0f) + this.s0, 0, gl.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new wt7(this, (byte) 13));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        this.j1.setItemSelectorColorProvider(new af8((byte) 20));
        iya iyaVar = new iya(context);
        this.V1 = iyaVar;
        int M = gl.M(20.0f);
        int M2 = gl.M(9.0f);
        iyaVar.h = M;
        iyaVar.n = M2;
        iyaVar.setRoundRadius(gl.M(22.0f));
        iyaVar.setFullRect(true);
        gl.l2(new lm9(iyaVar, (byte) 8), 12.0f, 12, new ArrayList());
        iyaVar.setPivotY(0.0f);
        this.c.addView(iyaVar, vxe.e(-1, -2, 55));
        this.Z1.O(false);
        gi9Var.d = new ei9(this, (byte) 1);
    }

    @Override
    public final tb9 B0(ub9 ub9Var) {
        vb vbVar = new vb(this, ub9Var, getContext(), this.a, new cn8(this, (byte) 10), this.H0, (byte) 3);
        this.Z1 = vbVar;
        return vbVar;
    }

    @Override
    public final CharSequence E0() {
        String str = this.O1;
        if (str != null) {
            return str;
        }
        return ue6.M0(2131749709, null);
    }

    @Override
    public final void J0(float f) {
        float y = this.b.getY() + f;
        iya iyaVar = this.V1;
        float measuredHeight = y - iyaVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + gl.M(8.0f)) / iyaVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / gl.O(128.0f))));
        }
        iyaVar.setScaleX(l);
        iyaVar.setScaleY(l);
        iyaVar.setAlpha(gl.y1(l, 0.5f, 1.0f));
        iyaVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int S;
        hdc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            ub9 ub9Var = this.j1;
            if (i >= ub9Var.getChildCount()) {
                break;
            }
            View childAt = ub9Var.getChildAt(i);
            if ((childAt instanceof rm4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.Z1.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        gi9 gi9Var = this.P1;
        if (z) {
            gi9Var.b.a();
        }
        if (z2) {
            gi9Var.c.o(false);
        }
    }
}
