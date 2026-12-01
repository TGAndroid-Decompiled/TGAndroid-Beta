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
public final class ei9 extends zy0 {
    public static final int b2 = 0;
    public final String O1;
    public final di9 P1;
    public final HorizontalScrollView Q1;
    public final oh9 R1;
    public final oh9 S1;
    public final oh9 T1;
    public final oh9 U1;
    public final eya V1;
    public n72 W1;
    public final HashSet X1;
    public boolean Y1;
    public vb Z1;
    public boolean a2;

    public ei9(final Context context, String str, final di9 di9Var) {
        super(2, (vsb) null, context, false);
        this.X1 = new HashSet();
        this.A1 = gl.M(12.0f);
        G();
        this.O1 = str;
        this.P1 = di9Var;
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
        oh9 oh9Var = new oh9(this.H0, context, false);
        this.R1 = oh9Var;
        oh9Var.setSorting(di9Var.c.q);
        linearLayout.addView(oh9Var, rxe.t(-2, -2, 16, 0, 0, 6, 0));
        oh9Var.setOnClickListener(new b29(this, di9Var, (byte) 5));
        oh9 oh9Var2 = new oh9(this.H0, context, false);
        this.S1 = oh9Var2;
        oh9Var2.setValue(ue6.M0(2131750340, null));
        linearLayout.addView(oh9Var2, rxe.t(-2, -2, 16, 0, 0, 6, 0));
        oh9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ei9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final di9 di9Var2 = di9Var;
                ei9 ei9Var = this.b;
                switch (b) {
                    case 0:
                        wh9 wh9Var = di9Var2.c;
                        if (!wh9Var.g.isEmpty()) {
                            final hx5 hx5Var = new hx5(ei9Var.c, ei9Var.H0, ei9Var.S1, false, true, false);
                            hx5Var.t = false;
                            hx5Var.j0 = true;
                            hx5Var.d0(0.0f, gl.M(-8.0f));
                            hx5Var.c0 = true;
                            hx5Var.p = new jo1(hx5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(wh9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    di9 di9Var3 = di9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ei9Var.a;
                            ihc ihcVar = new ihc() {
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
                                    di9 di9Var3 = di9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            lec lecVar = (lec) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            wh9 wh9Var2 = di9Var3.c;
                                            boolean isEmpty = wh9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wh9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) wh9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = qh9.b;
                                                    cdc K = cdc.K(qh9.class);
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
                                                arrayList3.add(mh9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lec lecVar2 = (lec) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            wh9 wh9Var3 = di9Var3.c;
                                            boolean isEmpty2 = wh9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList2.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wh9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) wh9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = gh9.b;
                                                cdc K2 = cdc.K(gh9.class);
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
                                                arrayList4.add(mh9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lec lecVar3 = (lec) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            wh9 wh9Var4 = di9Var3.c;
                                            boolean isEmpty3 = wh9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList2.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = wh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) wh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i2 = z;
                                                } else {
                                                    i2 = num3.intValue();
                                                }
                                                int i8 = th9.b;
                                                cdc K3 = cdc.K(th9.class);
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
                                                arrayList5.add(mh9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nhc nhcVar = new nhc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i2 = 0;
                                    hx5 hx5Var2 = hx5Var;
                                    di9 di9Var3 = di9Var2;
                                    cdc cdcVar = (cdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cdcVar.H).document.id;
                                            boolean contains = di9Var3.c.k.contains(Long.valueOf(j));
                                            wh9 wh9Var2 = di9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = wh9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = wh9Var2.g;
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
                                                wh9Var2.k.remove(Long.valueOf(j));
                                            }
                                            wh9Var2.p();
                                            hx5Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) cdcVar.H).backdrop_id;
                                            boolean contains2 = di9Var3.c.l.contains(Integer.valueOf(i3));
                                            wh9 wh9Var3 = di9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = wh9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = wh9Var3.h;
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
                                                wh9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            wh9Var3.p();
                                            hx5Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cdcVar.H).document.id;
                                            boolean contains3 = di9Var3.c.m.contains(Long.valueOf(j3));
                                            wh9 wh9Var4 = di9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = wh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wh9Var4.i;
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
                                                wh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            wh9Var4.p();
                                            hx5Var2.v();
                                            return;
                                    }
                                }
                            };
                            vsb vsbVar = ei9Var.H0;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, ihcVar, nhcVar, null, vsbVar, (byte) 6);
                            l44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232756);
                            xtb.s(imageView, zsb.F8, ei9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var = new fv3(context2, ei9Var.H0);
                            fv3Var.setTextSize(1, 16.0f);
                            fv3Var.setInputType(573441);
                            fv3Var.setRawInputType(573441);
                            xtb.D(fv3Var, zsb.A6, ei9Var.H0);
                            xtb.l(fv3Var, 30, zsb.G6, ei9Var.H0);
                            fv3Var.setCursorSize(gl.M(19.0f));
                            fv3Var.setCursorWidth(1.5f);
                            fv3Var.setHint(ue6.M0(2131749948, null));
                            xtb.X(fv3Var, zsb.E8, ei9Var.H0);
                            fv3Var.setBackground(null);
                            frameLayout.addView(fv3Var, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                hx5Var.r(frameLayout, rxe.o(-1, 44));
                                hx5Var.k();
                            }
                            if (!wh9Var.k.isEmpty()) {
                                hx5Var.b(2131232365, ue6.M0(2131745390, null), new ai9(di9Var2, (byte) 0), false);
                            }
                            hx5Var.q(l44Var);
                            hx5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        wh9 wh9Var2 = di9Var2.c;
                        if (!wh9Var2.h.isEmpty()) {
                            final hx5 hx5Var2 = new hx5(ei9Var.c, ei9Var.H0, ei9Var.T1, false, true, false);
                            hx5Var2.t = false;
                            hx5Var2.j0 = true;
                            hx5Var2.d0(0.0f, gl.M(-8.0f));
                            hx5Var2.c0 = true;
                            hx5Var2.p = new jo1(hx5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(wh9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    di9 di9Var3 = di9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = ei9Var.a;
                            ihc ihcVar2 = new ihc() {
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
                                    di9 di9Var3 = di9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            lec lecVar = (lec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            wh9 wh9Var22 = di9Var3.c;
                                            boolean isEmpty = wh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList22.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) wh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = qh9.b;
                                                    cdc K = cdc.K(qh9.class);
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
                                                arrayList3.add(mh9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lec lecVar2 = (lec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            wh9 wh9Var3 = di9Var3.c;
                                            boolean isEmpty2 = wh9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wh9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) wh9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = gh9.b;
                                                cdc K2 = cdc.K(gh9.class);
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
                                                arrayList4.add(mh9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lec lecVar3 = (lec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            wh9 wh9Var4 = di9Var3.c;
                                            boolean isEmpty3 = wh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = wh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) wh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = th9.b;
                                                cdc K3 = cdc.K(th9.class);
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
                                                arrayList5.add(mh9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nhc nhcVar2 = new nhc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var2;
                                    di9 di9Var3 = di9Var2;
                                    cdc cdcVar = (cdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cdcVar.H).document.id;
                                            boolean contains = di9Var3.c.k.contains(Long.valueOf(j));
                                            wh9 wh9Var22 = di9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = wh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wh9Var22.g;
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
                                                wh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            wh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) cdcVar.H).backdrop_id;
                                            boolean contains2 = di9Var3.c.l.contains(Integer.valueOf(i3));
                                            wh9 wh9Var3 = di9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = wh9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = wh9Var3.h;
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
                                                wh9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            wh9Var3.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cdcVar.H).document.id;
                                            boolean contains3 = di9Var3.c.m.contains(Long.valueOf(j3));
                                            wh9 wh9Var4 = di9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = wh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wh9Var4.i;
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
                                                wh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            wh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            vsb vsbVar2 = ei9Var.H0;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i2, 0, false, ihcVar2, nhcVar2, null, vsbVar2, (byte) 7);
                            l44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232756);
                            xtb.s(imageView2, zsb.F8, ei9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var2 = new fv3(context3, ei9Var.H0);
                            fv3Var2.setTextSize(1, 16.0f);
                            fv3Var2.setInputType(573441);
                            fv3Var2.setRawInputType(573441);
                            xtb.D(fv3Var2, zsb.A6, ei9Var.H0);
                            xtb.l(fv3Var2, 30, zsb.G6, ei9Var.H0);
                            fv3Var2.setCursorSize(gl.M(19.0f));
                            fv3Var2.setCursorWidth(1.5f);
                            fv3Var2.setHint(ue6.M0(2131749948, null));
                            xtb.X(fv3Var2, zsb.E8, ei9Var.H0);
                            fv3Var2.setBackground(null);
                            frameLayout2.addView(fv3Var2, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var2.addTextChangedListener(new cz(strArr2, l44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                hx5Var2.r(frameLayout2, rxe.o(-1, 44));
                                hx5Var2.k();
                            }
                            if (!wh9Var2.l.isEmpty()) {
                                hx5Var2.b(2131232365, ue6.M0(2131745390, null), new ai9(di9Var2, (byte) 1), false);
                            }
                            hx5Var2.q(l44Var2);
                            hx5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        wh9 wh9Var3 = di9Var2.c;
                        if (!wh9Var3.i.isEmpty()) {
                            final hx5 hx5Var3 = new hx5(ei9Var.c, ei9Var.H0, ei9Var.U1, false, true, false);
                            hx5Var3.t = false;
                            hx5Var3.j0 = true;
                            hx5Var3.d0(0.0f, gl.M(-8.0f));
                            hx5Var3.c0 = true;
                            hx5Var3.p = new jo1(hx5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(wh9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    di9 di9Var3 = di9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ei9Var.a;
                            ihc ihcVar3 = new ihc() {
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
                                    di9 di9Var3 = di9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lec lecVar = (lec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            wh9 wh9Var22 = di9Var3.c;
                                            boolean isEmpty = wh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) wh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = qh9.b;
                                                    cdc K = cdc.K(qh9.class);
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
                                                arrayList32.add(mh9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lec lecVar2 = (lec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            wh9 wh9Var32 = di9Var3.c;
                                            boolean isEmpty2 = wh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) wh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = gh9.b;
                                                cdc K2 = cdc.K(gh9.class);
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
                                                arrayList4.add(mh9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lec lecVar3 = (lec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            wh9 wh9Var4 = di9Var3.c;
                                            boolean isEmpty3 = wh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = wh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) wh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = th9.b;
                                                cdc K3 = cdc.K(th9.class);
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
                                                arrayList5.add(mh9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nhc nhcVar3 = new nhc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var3;
                                    di9 di9Var3 = di9Var2;
                                    cdc cdcVar = (cdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cdcVar.H).document.id;
                                            boolean contains = di9Var3.c.k.contains(Long.valueOf(j));
                                            wh9 wh9Var22 = di9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = wh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wh9Var22.g;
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
                                                wh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            wh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cdcVar.H).backdrop_id;
                                            boolean contains2 = di9Var3.c.l.contains(Integer.valueOf(i32));
                                            wh9 wh9Var32 = di9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = wh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wh9Var32.h;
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
                                                wh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            wh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cdcVar.H).document.id;
                                            boolean contains3 = di9Var3.c.m.contains(Long.valueOf(j3));
                                            wh9 wh9Var4 = di9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = wh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wh9Var4.i;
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
                                                wh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            wh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            vsb vsbVar3 = ei9Var.H0;
                            Context context4 = context;
                            l44 l44Var3 = new l44(context4, i3, 0, false, ihcVar3, nhcVar3, null, vsbVar3, (byte) 8);
                            l44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232756);
                            xtb.s(imageView3, zsb.F8, ei9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var3 = new fv3(context4, ei9Var.H0);
                            fv3Var3.setTextSize(1, 16.0f);
                            fv3Var3.setInputType(573441);
                            fv3Var3.setRawInputType(573441);
                            xtb.D(fv3Var3, zsb.A6, ei9Var.H0);
                            xtb.l(fv3Var3, 30, zsb.G6, ei9Var.H0);
                            fv3Var3.setCursorSize(gl.M(19.0f));
                            fv3Var3.setCursorWidth(1.5f);
                            fv3Var3.setHint(ue6.M0(2131749948, null));
                            xtb.X(fv3Var3, zsb.E8, ei9Var.H0);
                            fv3Var3.setBackground(null);
                            frameLayout3.addView(fv3Var3, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var3.addTextChangedListener(new cz(strArr3, l44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                hx5Var3.r(frameLayout3, rxe.o(-1, 44));
                                hx5Var3.k();
                            }
                            if (!wh9Var3.m.isEmpty()) {
                                hx5Var3.b(2131232365, ue6.M0(2131745390, null), new ai9(di9Var2, (byte) 2), false);
                            }
                            hx5Var3.q(l44Var3);
                            hx5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        oh9 oh9Var3 = new oh9(this.H0, context, false);
        this.T1 = oh9Var3;
        oh9Var3.setValue(ue6.M0(2131750341, null));
        linearLayout.addView(oh9Var3, rxe.t(-2, -2, 16, 0, 0, 6, 0));
        oh9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final ei9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final di9 di9Var2 = di9Var;
                ei9 ei9Var = this.b;
                switch (b) {
                    case 0:
                        wh9 wh9Var = di9Var2.c;
                        if (!wh9Var.g.isEmpty()) {
                            final hx5 hx5Var = new hx5(ei9Var.c, ei9Var.H0, ei9Var.S1, false, true, false);
                            hx5Var.t = false;
                            hx5Var.j0 = true;
                            hx5Var.d0(0.0f, gl.M(-8.0f));
                            hx5Var.c0 = true;
                            hx5Var.p = new jo1(hx5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(wh9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    di9 di9Var3 = di9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ei9Var.a;
                            ihc ihcVar = new ihc() {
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
                                    di9 di9Var3 = di9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lec lecVar = (lec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            wh9 wh9Var22 = di9Var3.c;
                                            boolean isEmpty = wh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) wh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = qh9.b;
                                                    cdc K = cdc.K(qh9.class);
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
                                                arrayList32.add(mh9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lec lecVar2 = (lec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            wh9 wh9Var32 = di9Var3.c;
                                            boolean isEmpty2 = wh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) wh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = gh9.b;
                                                cdc K2 = cdc.K(gh9.class);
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
                                                arrayList4.add(mh9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lec lecVar3 = (lec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            wh9 wh9Var4 = di9Var3.c;
                                            boolean isEmpty3 = wh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = wh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) wh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = th9.b;
                                                cdc K3 = cdc.K(th9.class);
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
                                                arrayList5.add(mh9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nhc nhcVar = new nhc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var;
                                    di9 di9Var3 = di9Var2;
                                    cdc cdcVar = (cdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cdcVar.H).document.id;
                                            boolean contains = di9Var3.c.k.contains(Long.valueOf(j));
                                            wh9 wh9Var22 = di9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = wh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wh9Var22.g;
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
                                                wh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            wh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cdcVar.H).backdrop_id;
                                            boolean contains2 = di9Var3.c.l.contains(Integer.valueOf(i32));
                                            wh9 wh9Var32 = di9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = wh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wh9Var32.h;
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
                                                wh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            wh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cdcVar.H).document.id;
                                            boolean contains3 = di9Var3.c.m.contains(Long.valueOf(j3));
                                            wh9 wh9Var4 = di9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = wh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wh9Var4.i;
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
                                                wh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            wh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            vsb vsbVar = ei9Var.H0;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, ihcVar, nhcVar, null, vsbVar, (byte) 6);
                            l44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232756);
                            xtb.s(imageView, zsb.F8, ei9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var = new fv3(context2, ei9Var.H0);
                            fv3Var.setTextSize(1, 16.0f);
                            fv3Var.setInputType(573441);
                            fv3Var.setRawInputType(573441);
                            xtb.D(fv3Var, zsb.A6, ei9Var.H0);
                            xtb.l(fv3Var, 30, zsb.G6, ei9Var.H0);
                            fv3Var.setCursorSize(gl.M(19.0f));
                            fv3Var.setCursorWidth(1.5f);
                            fv3Var.setHint(ue6.M0(2131749948, null));
                            xtb.X(fv3Var, zsb.E8, ei9Var.H0);
                            fv3Var.setBackground(null);
                            frameLayout.addView(fv3Var, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                hx5Var.r(frameLayout, rxe.o(-1, 44));
                                hx5Var.k();
                            }
                            if (!wh9Var.k.isEmpty()) {
                                hx5Var.b(2131232365, ue6.M0(2131745390, null), new ai9(di9Var2, (byte) 0), false);
                            }
                            hx5Var.q(l44Var);
                            hx5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        wh9 wh9Var2 = di9Var2.c;
                        if (!wh9Var2.h.isEmpty()) {
                            final hx5 hx5Var2 = new hx5(ei9Var.c, ei9Var.H0, ei9Var.T1, false, true, false);
                            hx5Var2.t = false;
                            hx5Var2.j0 = true;
                            hx5Var2.d0(0.0f, gl.M(-8.0f));
                            hx5Var2.c0 = true;
                            hx5Var2.p = new jo1(hx5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(wh9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    di9 di9Var3 = di9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = ei9Var.a;
                            ihc ihcVar2 = new ihc() {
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
                                    di9 di9Var3 = di9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lec lecVar = (lec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            wh9 wh9Var22 = di9Var3.c;
                                            boolean isEmpty = wh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) wh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = qh9.b;
                                                    cdc K = cdc.K(qh9.class);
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
                                                arrayList32.add(mh9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lec lecVar2 = (lec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            wh9 wh9Var32 = di9Var3.c;
                                            boolean isEmpty2 = wh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) wh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = gh9.b;
                                                cdc K2 = cdc.K(gh9.class);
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
                                                arrayList4.add(mh9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lec lecVar3 = (lec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            wh9 wh9Var4 = di9Var3.c;
                                            boolean isEmpty3 = wh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = wh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) wh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = th9.b;
                                                cdc K3 = cdc.K(th9.class);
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
                                                arrayList5.add(mh9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nhc nhcVar2 = new nhc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var2;
                                    di9 di9Var3 = di9Var2;
                                    cdc cdcVar = (cdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cdcVar.H).document.id;
                                            boolean contains = di9Var3.c.k.contains(Long.valueOf(j));
                                            wh9 wh9Var22 = di9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = wh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wh9Var22.g;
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
                                                wh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            wh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cdcVar.H).backdrop_id;
                                            boolean contains2 = di9Var3.c.l.contains(Integer.valueOf(i32));
                                            wh9 wh9Var32 = di9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = wh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wh9Var32.h;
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
                                                wh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            wh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cdcVar.H).document.id;
                                            boolean contains3 = di9Var3.c.m.contains(Long.valueOf(j3));
                                            wh9 wh9Var4 = di9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = wh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wh9Var4.i;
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
                                                wh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            wh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            vsb vsbVar2 = ei9Var.H0;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i2, 0, false, ihcVar2, nhcVar2, null, vsbVar2, (byte) 7);
                            l44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232756);
                            xtb.s(imageView2, zsb.F8, ei9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var2 = new fv3(context3, ei9Var.H0);
                            fv3Var2.setTextSize(1, 16.0f);
                            fv3Var2.setInputType(573441);
                            fv3Var2.setRawInputType(573441);
                            xtb.D(fv3Var2, zsb.A6, ei9Var.H0);
                            xtb.l(fv3Var2, 30, zsb.G6, ei9Var.H0);
                            fv3Var2.setCursorSize(gl.M(19.0f));
                            fv3Var2.setCursorWidth(1.5f);
                            fv3Var2.setHint(ue6.M0(2131749948, null));
                            xtb.X(fv3Var2, zsb.E8, ei9Var.H0);
                            fv3Var2.setBackground(null);
                            frameLayout2.addView(fv3Var2, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var2.addTextChangedListener(new cz(strArr2, l44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                hx5Var2.r(frameLayout2, rxe.o(-1, 44));
                                hx5Var2.k();
                            }
                            if (!wh9Var2.l.isEmpty()) {
                                hx5Var2.b(2131232365, ue6.M0(2131745390, null), new ai9(di9Var2, (byte) 1), false);
                            }
                            hx5Var2.q(l44Var2);
                            hx5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        wh9 wh9Var3 = di9Var2.c;
                        if (!wh9Var3.i.isEmpty()) {
                            final hx5 hx5Var3 = new hx5(ei9Var.c, ei9Var.H0, ei9Var.U1, false, true, false);
                            hx5Var3.t = false;
                            hx5Var3.j0 = true;
                            hx5Var3.d0(0.0f, gl.M(-8.0f));
                            hx5Var3.c0 = true;
                            hx5Var3.p = new jo1(hx5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(wh9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    di9 di9Var3 = di9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ei9Var.a;
                            ihc ihcVar3 = new ihc() {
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
                                    di9 di9Var3 = di9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lec lecVar = (lec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            wh9 wh9Var22 = di9Var3.c;
                                            boolean isEmpty = wh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) wh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = qh9.b;
                                                    cdc K = cdc.K(qh9.class);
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
                                                arrayList32.add(mh9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lec lecVar2 = (lec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            wh9 wh9Var32 = di9Var3.c;
                                            boolean isEmpty2 = wh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) wh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = gh9.b;
                                                cdc K2 = cdc.K(gh9.class);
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
                                                arrayList4.add(mh9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lec lecVar3 = (lec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            wh9 wh9Var4 = di9Var3.c;
                                            boolean isEmpty3 = wh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = wh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) wh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = th9.b;
                                                cdc K3 = cdc.K(th9.class);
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
                                                arrayList5.add(mh9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nhc nhcVar3 = new nhc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var3;
                                    di9 di9Var3 = di9Var2;
                                    cdc cdcVar = (cdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cdcVar.H).document.id;
                                            boolean contains = di9Var3.c.k.contains(Long.valueOf(j));
                                            wh9 wh9Var22 = di9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = wh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wh9Var22.g;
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
                                                wh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            wh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cdcVar.H).backdrop_id;
                                            boolean contains2 = di9Var3.c.l.contains(Integer.valueOf(i32));
                                            wh9 wh9Var32 = di9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = wh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wh9Var32.h;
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
                                                wh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            wh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cdcVar.H).document.id;
                                            boolean contains3 = di9Var3.c.m.contains(Long.valueOf(j3));
                                            wh9 wh9Var4 = di9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = wh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wh9Var4.i;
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
                                                wh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            wh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            vsb vsbVar3 = ei9Var.H0;
                            Context context4 = context;
                            l44 l44Var3 = new l44(context4, i3, 0, false, ihcVar3, nhcVar3, null, vsbVar3, (byte) 8);
                            l44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232756);
                            xtb.s(imageView3, zsb.F8, ei9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var3 = new fv3(context4, ei9Var.H0);
                            fv3Var3.setTextSize(1, 16.0f);
                            fv3Var3.setInputType(573441);
                            fv3Var3.setRawInputType(573441);
                            xtb.D(fv3Var3, zsb.A6, ei9Var.H0);
                            xtb.l(fv3Var3, 30, zsb.G6, ei9Var.H0);
                            fv3Var3.setCursorSize(gl.M(19.0f));
                            fv3Var3.setCursorWidth(1.5f);
                            fv3Var3.setHint(ue6.M0(2131749948, null));
                            xtb.X(fv3Var3, zsb.E8, ei9Var.H0);
                            fv3Var3.setBackground(null);
                            frameLayout3.addView(fv3Var3, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var3.addTextChangedListener(new cz(strArr3, l44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                hx5Var3.r(frameLayout3, rxe.o(-1, 44));
                                hx5Var3.k();
                            }
                            if (!wh9Var3.m.isEmpty()) {
                                hx5Var3.b(2131232365, ue6.M0(2131745390, null), new ai9(di9Var2, (byte) 2), false);
                            }
                            hx5Var3.q(l44Var3);
                            hx5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        oh9 oh9Var4 = new oh9(this.H0, context, false);
        this.U1 = oh9Var4;
        oh9Var4.setValue(ue6.M0(2131750333, null));
        linearLayout.addView(oh9Var4, rxe.t(-2, -2, 16, 0, 0, 0, 0));
        oh9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final ei9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final di9 di9Var2 = di9Var;
                ei9 ei9Var = this.b;
                switch (b) {
                    case 0:
                        wh9 wh9Var = di9Var2.c;
                        if (!wh9Var.g.isEmpty()) {
                            final hx5 hx5Var = new hx5(ei9Var.c, ei9Var.H0, ei9Var.S1, false, true, false);
                            hx5Var.t = false;
                            hx5Var.j0 = true;
                            hx5Var.d0(0.0f, gl.M(-8.0f));
                            hx5Var.c0 = true;
                            hx5Var.p = new jo1(hx5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(wh9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    di9 di9Var3 = di9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ei9Var.a;
                            ihc ihcVar = new ihc() {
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
                                    di9 di9Var3 = di9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lec lecVar = (lec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            wh9 wh9Var22 = di9Var3.c;
                                            boolean isEmpty = wh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) wh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = qh9.b;
                                                    cdc K = cdc.K(qh9.class);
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
                                                arrayList32.add(mh9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lec lecVar2 = (lec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            wh9 wh9Var32 = di9Var3.c;
                                            boolean isEmpty2 = wh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) wh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = gh9.b;
                                                cdc K2 = cdc.K(gh9.class);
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
                                                arrayList4.add(mh9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lec lecVar3 = (lec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            wh9 wh9Var4 = di9Var3.c;
                                            boolean isEmpty3 = wh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = wh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) wh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = th9.b;
                                                cdc K3 = cdc.K(th9.class);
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
                                                arrayList5.add(mh9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nhc nhcVar = new nhc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var;
                                    di9 di9Var3 = di9Var2;
                                    cdc cdcVar = (cdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cdcVar.H).document.id;
                                            boolean contains = di9Var3.c.k.contains(Long.valueOf(j));
                                            wh9 wh9Var22 = di9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = wh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wh9Var22.g;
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
                                                wh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            wh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cdcVar.H).backdrop_id;
                                            boolean contains2 = di9Var3.c.l.contains(Integer.valueOf(i32));
                                            wh9 wh9Var32 = di9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = wh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wh9Var32.h;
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
                                                wh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            wh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cdcVar.H).document.id;
                                            boolean contains3 = di9Var3.c.m.contains(Long.valueOf(j3));
                                            wh9 wh9Var4 = di9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = wh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wh9Var4.i;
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
                                                wh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            wh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            vsb vsbVar = ei9Var.H0;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, ihcVar, nhcVar, null, vsbVar, (byte) 6);
                            l44Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232756);
                            xtb.s(imageView, zsb.F8, ei9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var = new fv3(context2, ei9Var.H0);
                            fv3Var.setTextSize(1, 16.0f);
                            fv3Var.setInputType(573441);
                            fv3Var.setRawInputType(573441);
                            xtb.D(fv3Var, zsb.A6, ei9Var.H0);
                            xtb.l(fv3Var, 30, zsb.G6, ei9Var.H0);
                            fv3Var.setCursorSize(gl.M(19.0f));
                            fv3Var.setCursorWidth(1.5f);
                            fv3Var.setHint(ue6.M0(2131749948, null));
                            xtb.X(fv3Var, zsb.E8, ei9Var.H0);
                            fv3Var.setBackground(null);
                            frameLayout.addView(fv3Var, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var.addTextChangedListener(new cz(strArr, l44Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                hx5Var.r(frameLayout, rxe.o(-1, 44));
                                hx5Var.k();
                            }
                            if (!wh9Var.k.isEmpty()) {
                                hx5Var.b(2131232365, ue6.M0(2131745390, null), new ai9(di9Var2, (byte) 0), false);
                            }
                            hx5Var.q(l44Var);
                            hx5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        wh9 wh9Var2 = di9Var2.c;
                        if (!wh9Var2.h.isEmpty()) {
                            final hx5 hx5Var2 = new hx5(ei9Var.c, ei9Var.H0, ei9Var.T1, false, true, false);
                            hx5Var2.t = false;
                            hx5Var2.j0 = true;
                            hx5Var2.d0(0.0f, gl.M(-8.0f));
                            hx5Var2.c0 = true;
                            hx5Var2.p = new jo1(hx5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(wh9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    di9 di9Var3 = di9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = ei9Var.a;
                            ihc ihcVar2 = new ihc() {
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
                                    di9 di9Var3 = di9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lec lecVar = (lec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            wh9 wh9Var22 = di9Var3.c;
                                            boolean isEmpty = wh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) wh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = qh9.b;
                                                    cdc K = cdc.K(qh9.class);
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
                                                arrayList32.add(mh9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lec lecVar2 = (lec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            wh9 wh9Var32 = di9Var3.c;
                                            boolean isEmpty2 = wh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) wh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = gh9.b;
                                                cdc K2 = cdc.K(gh9.class);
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
                                                arrayList4.add(mh9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lec lecVar3 = (lec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            wh9 wh9Var4 = di9Var3.c;
                                            boolean isEmpty3 = wh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = wh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) wh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = th9.b;
                                                cdc K3 = cdc.K(th9.class);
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
                                                arrayList5.add(mh9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nhc nhcVar2 = new nhc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var2;
                                    di9 di9Var3 = di9Var2;
                                    cdc cdcVar = (cdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cdcVar.H).document.id;
                                            boolean contains = di9Var3.c.k.contains(Long.valueOf(j));
                                            wh9 wh9Var22 = di9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = wh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wh9Var22.g;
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
                                                wh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            wh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cdcVar.H).backdrop_id;
                                            boolean contains2 = di9Var3.c.l.contains(Integer.valueOf(i32));
                                            wh9 wh9Var32 = di9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = wh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wh9Var32.h;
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
                                                wh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            wh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cdcVar.H).document.id;
                                            boolean contains3 = di9Var3.c.m.contains(Long.valueOf(j3));
                                            wh9 wh9Var4 = di9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = wh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wh9Var4.i;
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
                                                wh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            wh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            vsb vsbVar2 = ei9Var.H0;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i2, 0, false, ihcVar2, nhcVar2, null, vsbVar2, (byte) 7);
                            l44Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232756);
                            xtb.s(imageView2, zsb.F8, ei9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var2 = new fv3(context3, ei9Var.H0);
                            fv3Var2.setTextSize(1, 16.0f);
                            fv3Var2.setInputType(573441);
                            fv3Var2.setRawInputType(573441);
                            xtb.D(fv3Var2, zsb.A6, ei9Var.H0);
                            xtb.l(fv3Var2, 30, zsb.G6, ei9Var.H0);
                            fv3Var2.setCursorSize(gl.M(19.0f));
                            fv3Var2.setCursorWidth(1.5f);
                            fv3Var2.setHint(ue6.M0(2131749948, null));
                            xtb.X(fv3Var2, zsb.E8, ei9Var.H0);
                            fv3Var2.setBackground(null);
                            frameLayout2.addView(fv3Var2, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var2.addTextChangedListener(new cz(strArr2, l44Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                hx5Var2.r(frameLayout2, rxe.o(-1, 44));
                                hx5Var2.k();
                            }
                            if (!wh9Var2.l.isEmpty()) {
                                hx5Var2.b(2131232365, ue6.M0(2131745390, null), new ai9(di9Var2, (byte) 1), false);
                            }
                            hx5Var2.q(l44Var2);
                            hx5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        wh9 wh9Var3 = di9Var2.c;
                        if (!wh9Var3.i.isEmpty()) {
                            final hx5 hx5Var3 = new hx5(ei9Var.c, ei9Var.H0, ei9Var.U1, false, true, false);
                            hx5Var3.t = false;
                            hx5Var3.j0 = true;
                            hx5Var3.d0(0.0f, gl.M(-8.0f));
                            hx5Var3.c0 = true;
                            hx5Var3.p = new jo1(hx5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(wh9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    di9 di9Var3 = di9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) di9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) di9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) di9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ei9Var.a;
                            ihc ihcVar3 = new ihc() {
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
                                    di9 di9Var3 = di9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            lec lecVar = (lec) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String J3 = gl.J3(lowerCase);
                                            wh9 wh9Var22 = di9Var3.c;
                                            boolean isEmpty = wh9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = wh9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(J3) || jm9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(J3))) {
                                                    Integer num = (Integer) wh9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = qh9.b;
                                                    cdc K = cdc.K(qh9.class);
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
                                                arrayList32.add(mh9.i(ue6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            lec lecVar2 = (lec) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String J32 = gl.J3(lowerCase2);
                                            wh9 wh9Var32 = di9Var3.c;
                                            boolean isEmpty2 = wh9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = wh9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(J32)) {
                                                    str2 = str5;
                                                    if (!jm9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(J32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) wh9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = gh9.b;
                                                cdc K2 = cdc.K(gh9.class);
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
                                                arrayList4.add(mh9.i(ue6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            lec lecVar3 = (lec) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String J33 = gl.J3(lowerCase3);
                                            wh9 wh9Var4 = di9Var3.c;
                                            boolean isEmpty3 = wh9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = wh9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(J33) && !jm9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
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
                                                Integer num3 = (Integer) wh9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = th9.b;
                                                cdc K3 = cdc.K(th9.class);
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
                                                arrayList5.add(mh9.i(ue6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            nhc nhcVar3 = new nhc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    hx5 hx5Var22 = hx5Var3;
                                    di9 di9Var3 = di9Var2;
                                    cdc cdcVar = (cdc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) cdcVar.H).document.id;
                                            boolean contains = di9Var3.c.k.contains(Long.valueOf(j));
                                            wh9 wh9Var22 = di9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = wh9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = wh9Var22.g;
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
                                                wh9Var22.k.remove(Long.valueOf(j));
                                            }
                                            wh9Var22.p();
                                            hx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) cdcVar.H).backdrop_id;
                                            boolean contains2 = di9Var3.c.l.contains(Integer.valueOf(i32));
                                            wh9 wh9Var32 = di9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = wh9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = wh9Var32.h;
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
                                                wh9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            wh9Var32.p();
                                            hx5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) cdcVar.H).document.id;
                                            boolean contains3 = di9Var3.c.m.contains(Long.valueOf(j3));
                                            wh9 wh9Var4 = di9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = wh9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = wh9Var4.i;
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
                                                wh9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            wh9Var4.p();
                                            hx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            vsb vsbVar3 = ei9Var.H0;
                            Context context4 = context;
                            l44 l44Var3 = new l44(context4, i3, 0, false, ihcVar3, nhcVar3, null, vsbVar3, (byte) 8);
                            l44Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232756);
                            xtb.s(imageView3, zsb.F8, ei9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, rxe.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            fv3 fv3Var3 = new fv3(context4, ei9Var.H0);
                            fv3Var3.setTextSize(1, 16.0f);
                            fv3Var3.setInputType(573441);
                            fv3Var3.setRawInputType(573441);
                            xtb.D(fv3Var3, zsb.A6, ei9Var.H0);
                            xtb.l(fv3Var3, 30, zsb.G6, ei9Var.H0);
                            fv3Var3.setCursorSize(gl.M(19.0f));
                            fv3Var3.setCursorWidth(1.5f);
                            fv3Var3.setHint(ue6.M0(2131749948, null));
                            xtb.X(fv3Var3, zsb.E8, ei9Var.H0);
                            fv3Var3.setBackground(null);
                            frameLayout3.addView(fv3Var3, rxe.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            fv3Var3.addTextChangedListener(new cz(strArr3, l44Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                hx5Var3.r(frameLayout3, rxe.o(-1, 44));
                                hx5Var3.k();
                            }
                            if (!wh9Var3.m.isEmpty()) {
                                hx5Var3.b(2131232365, ue6.M0(2131745390, null), new ai9(di9Var2, (byte) 2), false);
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
        this.j1.setOnItemClickListener(new sc8(this, di9Var, (byte) 21));
        this.j1.setPadding(gl.M(8.0f) + this.s0, 0, gl.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new st7(this, (byte) 13));
        fd3 fd3Var = new fd3();
        fd3Var.m = false;
        fd3Var.C = false;
        fd3Var.o(q53.h);
        fd3Var.n(350L);
        this.j1.setItemAnimator(fd3Var);
        this.j1.setItemSelectorColorProvider(new we8((byte) 20));
        eya eyaVar = new eya(context);
        this.V1 = eyaVar;
        int M = gl.M(20.0f);
        int M2 = gl.M(9.0f);
        eyaVar.h = M;
        eyaVar.n = M2;
        eyaVar.setRoundRadius(gl.M(22.0f));
        eyaVar.setFullRect(true);
        gl.l2(new hm9(eyaVar, (byte) 8), 12.0f, 12, new ArrayList());
        eyaVar.setPivotY(0.0f);
        this.c.addView(eyaVar, rxe.e(-1, -2, 55));
        this.Z1.O(false);
        di9Var.d = new bi9(this, (byte) 1);
    }

    @Override
    public final pb9 B0(qb9 qb9Var) {
        vb vbVar = new vb(this, qb9Var, getContext(), this.a, new ym8(this, (byte) 10), this.H0, (byte) 3);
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
        eya eyaVar = this.V1;
        float measuredHeight = y - eyaVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + gl.M(8.0f)) / eyaVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / gl.O(128.0f))));
        }
        eyaVar.setScaleX(l);
        eyaVar.setScaleY(l);
        eyaVar.setAlpha(gl.y1(l, 0.5f, 1.0f));
        eyaVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int S;
        cdc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            qb9 qb9Var = this.j1;
            if (i >= qb9Var.getChildCount()) {
                break;
            }
            View childAt = qb9Var.getChildAt(i);
            if ((childAt instanceof rm4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.Z1.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        di9 di9Var = this.P1;
        if (z) {
            di9Var.b.a();
        }
        if (z2) {
            di9Var.c.o(false);
        }
    }
}
