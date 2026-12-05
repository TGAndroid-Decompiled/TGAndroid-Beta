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
public final class dk9 extends mz0 {
    public static final int b2 = 0;
    public final String O1;
    public final ck9 P1;
    public final HorizontalScrollView Q1;
    public final nj9 R1;
    public final nj9 S1;
    public final nj9 T1;
    public final nj9 U1;
    public final o0b V1;
    public a82 W1;
    public final HashSet X1;
    public boolean Y1;
    public wb Z1;
    public boolean a2;

    public dk9(final Context context, String str, final ck9 ck9Var) {
        super(2, (hvb) null, context, false);
        this.X1 = new HashSet();
        this.A1 = pl.M(12.0f);
        F();
        this.O1 = str;
        this.P1 = ck9Var;
        this.k1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pl.M(11.0f), pl.M(6.0f), pl.M(11.0f), pl.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.Q1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        nj9 nj9Var = new nj9(this.H0, context, false);
        this.R1 = nj9Var;
        nj9Var.setSorting(ck9Var.c.q);
        linearLayout.addView(nj9Var, j0f.t(-2, -2, 16, 0, 0, 6, 0));
        nj9Var.setOnClickListener(new o39(this, ck9Var, (byte) 6));
        nj9 nj9Var2 = new nj9(this.H0, context, false);
        this.S1 = nj9Var2;
        nj9Var2.setValue(ag6.M0(2131750340, null));
        linearLayout.addView(nj9Var2, j0f.t(-2, -2, 16, 0, 0, 6, 0));
        nj9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final dk9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final ck9 ck9Var2 = ck9Var;
                dk9 dk9Var = this.b;
                switch (b) {
                    case 0:
                        vj9 vj9Var = ck9Var2.c;
                        if (!vj9Var.g.isEmpty()) {
                            final ny5 ny5Var = new ny5(dk9Var.c, dk9Var.H0, dk9Var.S1, false, true, false);
                            ny5Var.t = false;
                            ny5Var.p0 = true;
                            ny5Var.d0(0.0f, pl.M(-8.0f));
                            ny5Var.h0 = true;
                            ny5Var.p = new oo1(ny5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(vj9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    ck9 ck9Var3 = ck9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = dk9Var.a;
                            yjc yjcVar = new yjc() {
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
                                    ck9 ck9Var3 = ck9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            ahc ahcVar = (ahc) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            vj9 vj9Var2 = ck9Var3.c;
                                            boolean isEmpty = vj9Var2.k.isEmpty();
                                            int size = arrayList2.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList2.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vj9Var2.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || io9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) vj9Var2.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pj9.b;
                                                    rfc L = rfc.L(pj9.class);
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
                                                arrayList3.add(lj9.i(ag6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ahc ahcVar2 = (ahc) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            vj9 vj9Var3 = ck9Var3.c;
                                            boolean isEmpty2 = vj9Var3.l.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList2.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vj9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!io9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vj9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fj9.b;
                                                rfc L2 = rfc.L(fj9.class);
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
                                                arrayList4.add(lj9.i(ag6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ahc ahcVar3 = (ahc) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            vj9 vj9Var4 = ck9Var3.c;
                                            boolean isEmpty3 = vj9Var4.m.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList2.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vj9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !io9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vj9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i2 = z;
                                                } else {
                                                    i2 = num3.intValue();
                                                }
                                                int i8 = sj9.b;
                                                rfc L3 = rfc.L(sj9.class);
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
                                                arrayList5.add(lj9.i(ag6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            dkc dkcVar = new dkc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i2 = 0;
                                    ny5 ny5Var2 = ny5Var;
                                    ck9 ck9Var3 = ck9Var2;
                                    rfc rfcVar = (rfc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) rfcVar.H).document.id;
                                            boolean contains = ck9Var3.c.k.contains(Long.valueOf(j));
                                            vj9 vj9Var2 = ck9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vj9Var2.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = vj9Var2.g;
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
                                                vj9Var2.k.remove(Long.valueOf(j));
                                            }
                                            vj9Var2.p();
                                            ny5Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) rfcVar.H).backdrop_id;
                                            boolean contains2 = ck9Var3.c.l.contains(Integer.valueOf(i3));
                                            vj9 vj9Var3 = ck9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vj9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = vj9Var3.h;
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
                                                vj9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            vj9Var3.p();
                                            ny5Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) rfcVar.H).document.id;
                                            boolean contains3 = ck9Var3.c.m.contains(Long.valueOf(j3));
                                            vj9 vj9Var4 = ck9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vj9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vj9Var4.i;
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
                                                vj9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vj9Var4.p();
                                            ny5Var2.v();
                                            return;
                                    }
                                }
                            };
                            hvb hvbVar = dk9Var.H0;
                            Context context2 = context;
                            h54 h54Var = new h54(context2, i, 0, false, yjcVar, dkcVar, null, hvbVar, (byte) 6);
                            h54Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232761);
                            jwb.s(imageView, lvb.F8, dk9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            bw3 bw3Var = new bw3(context2, dk9Var.H0);
                            bw3Var.setTextSize(1, 16.0f);
                            bw3Var.setInputType(573441);
                            bw3Var.setRawInputType(573441);
                            jwb.D(bw3Var, lvb.A6, dk9Var.H0);
                            jwb.l(bw3Var, 30, lvb.G6, dk9Var.H0);
                            bw3Var.setCursorSize(pl.M(19.0f));
                            bw3Var.setCursorWidth(1.5f);
                            bw3Var.setHint(ag6.M0(2131749948, null));
                            jwb.X(bw3Var, lvb.E8, dk9Var.H0);
                            bw3Var.setBackground(null);
                            frameLayout.addView(bw3Var, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            bw3Var.addTextChangedListener(new qz(strArr, h54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                ny5Var.r(frameLayout, j0f.o(-1, 44));
                                ny5Var.k();
                            }
                            if (!vj9Var.k.isEmpty()) {
                                ny5Var.b(2131232365, ag6.M0(2131745342, null), new zj9(ck9Var2, (byte) 0), false);
                            }
                            ny5Var.q(h54Var);
                            ny5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        vj9 vj9Var2 = ck9Var2.c;
                        if (!vj9Var2.h.isEmpty()) {
                            final ny5 ny5Var2 = new ny5(dk9Var.c, dk9Var.H0, dk9Var.T1, false, true, false);
                            ny5Var2.t = false;
                            ny5Var2.p0 = true;
                            ny5Var2.d0(0.0f, pl.M(-8.0f));
                            ny5Var2.h0 = true;
                            ny5Var2.p = new oo1(ny5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(vj9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    ck9 ck9Var3 = ck9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = dk9Var.a;
                            yjc yjcVar2 = new yjc() {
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
                                    ck9 ck9Var3 = ck9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            ahc ahcVar = (ahc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            vj9 vj9Var22 = ck9Var3.c;
                                            boolean isEmpty = vj9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i3 = 0;
                                            while (i3 < size) {
                                                Object obj3 = arrayList22.get(i3);
                                                i3++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vj9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || io9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) vj9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pj9.b;
                                                    rfc L = rfc.L(pj9.class);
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
                                                arrayList3.add(lj9.i(ag6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ahc ahcVar2 = (ahc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            vj9 vj9Var3 = ck9Var3.c;
                                            boolean isEmpty2 = vj9Var3.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vj9Var3.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!io9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vj9Var3.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fj9.b;
                                                rfc L2 = rfc.L(fj9.class);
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
                                                arrayList4.add(lj9.i(ag6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ahc ahcVar3 = (ahc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            vj9 vj9Var4 = ck9Var3.c;
                                            boolean isEmpty3 = vj9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vj9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !io9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vj9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sj9.b;
                                                rfc L3 = rfc.L(sj9.class);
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
                                                arrayList5.add(lj9.i(ag6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            dkc dkcVar2 = new dkc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    ny5 ny5Var22 = ny5Var2;
                                    ck9 ck9Var3 = ck9Var2;
                                    rfc rfcVar = (rfc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) rfcVar.H).document.id;
                                            boolean contains = ck9Var3.c.k.contains(Long.valueOf(j));
                                            vj9 vj9Var22 = ck9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vj9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vj9Var22.g;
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
                                                vj9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vj9Var22.p();
                                            ny5Var22.v();
                                            return;
                                        case 1:
                                            int i3 = ((TL_stars.starGiftAttributeBackdrop) rfcVar.H).backdrop_id;
                                            boolean contains2 = ck9Var3.c.l.contains(Integer.valueOf(i3));
                                            vj9 vj9Var3 = ck9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vj9Var3.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = vj9Var3.h;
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
                                                vj9Var3.l.remove(Integer.valueOf(i3));
                                            }
                                            vj9Var3.p();
                                            ny5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) rfcVar.H).document.id;
                                            boolean contains3 = ck9Var3.c.m.contains(Long.valueOf(j3));
                                            vj9 vj9Var4 = ck9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vj9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vj9Var4.i;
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
                                                vj9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vj9Var4.p();
                                            ny5Var22.v();
                                            return;
                                    }
                                }
                            };
                            hvb hvbVar2 = dk9Var.H0;
                            Context context3 = context;
                            h54 h54Var2 = new h54(context3, i2, 0, false, yjcVar2, dkcVar2, null, hvbVar2, (byte) 7);
                            h54Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232761);
                            jwb.s(imageView2, lvb.F8, dk9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            bw3 bw3Var2 = new bw3(context3, dk9Var.H0);
                            bw3Var2.setTextSize(1, 16.0f);
                            bw3Var2.setInputType(573441);
                            bw3Var2.setRawInputType(573441);
                            jwb.D(bw3Var2, lvb.A6, dk9Var.H0);
                            jwb.l(bw3Var2, 30, lvb.G6, dk9Var.H0);
                            bw3Var2.setCursorSize(pl.M(19.0f));
                            bw3Var2.setCursorWidth(1.5f);
                            bw3Var2.setHint(ag6.M0(2131749948, null));
                            jwb.X(bw3Var2, lvb.E8, dk9Var.H0);
                            bw3Var2.setBackground(null);
                            frameLayout2.addView(bw3Var2, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            bw3Var2.addTextChangedListener(new qz(strArr2, h54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                ny5Var2.r(frameLayout2, j0f.o(-1, 44));
                                ny5Var2.k();
                            }
                            if (!vj9Var2.l.isEmpty()) {
                                ny5Var2.b(2131232365, ag6.M0(2131745342, null), new zj9(ck9Var2, (byte) 1), false);
                            }
                            ny5Var2.q(h54Var2);
                            ny5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        vj9 vj9Var3 = ck9Var2.c;
                        if (!vj9Var3.i.isEmpty()) {
                            final ny5 ny5Var3 = new ny5(dk9Var.c, dk9Var.H0, dk9Var.U1, false, true, false);
                            ny5Var3.t = false;
                            ny5Var3.p0 = true;
                            ny5Var3.d0(0.0f, pl.M(-8.0f));
                            ny5Var3.h0 = true;
                            ny5Var3.p = new oo1(ny5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(vj9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    ck9 ck9Var3 = ck9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = dk9Var.a;
                            yjc yjcVar3 = new yjc() {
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
                                    ck9 ck9Var3 = ck9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ahc ahcVar = (ahc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            vj9 vj9Var22 = ck9Var3.c;
                                            boolean isEmpty = vj9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vj9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || io9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) vj9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pj9.b;
                                                    rfc L = rfc.L(pj9.class);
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
                                                arrayList32.add(lj9.i(ag6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ahc ahcVar2 = (ahc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            vj9 vj9Var32 = ck9Var3.c;
                                            boolean isEmpty2 = vj9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vj9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!io9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vj9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fj9.b;
                                                rfc L2 = rfc.L(fj9.class);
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
                                                arrayList4.add(lj9.i(ag6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ahc ahcVar3 = (ahc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            vj9 vj9Var4 = ck9Var3.c;
                                            boolean isEmpty3 = vj9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vj9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !io9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vj9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sj9.b;
                                                rfc L3 = rfc.L(sj9.class);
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
                                                arrayList5.add(lj9.i(ag6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            dkc dkcVar3 = new dkc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    ny5 ny5Var22 = ny5Var3;
                                    ck9 ck9Var3 = ck9Var2;
                                    rfc rfcVar = (rfc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) rfcVar.H).document.id;
                                            boolean contains = ck9Var3.c.k.contains(Long.valueOf(j));
                                            vj9 vj9Var22 = ck9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vj9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vj9Var22.g;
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
                                                vj9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vj9Var22.p();
                                            ny5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) rfcVar.H).backdrop_id;
                                            boolean contains2 = ck9Var3.c.l.contains(Integer.valueOf(i32));
                                            vj9 vj9Var32 = ck9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vj9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vj9Var32.h;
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
                                                vj9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vj9Var32.p();
                                            ny5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) rfcVar.H).document.id;
                                            boolean contains3 = ck9Var3.c.m.contains(Long.valueOf(j3));
                                            vj9 vj9Var4 = ck9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vj9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vj9Var4.i;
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
                                                vj9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vj9Var4.p();
                                            ny5Var22.v();
                                            return;
                                    }
                                }
                            };
                            hvb hvbVar3 = dk9Var.H0;
                            Context context4 = context;
                            h54 h54Var3 = new h54(context4, i3, 0, false, yjcVar3, dkcVar3, null, hvbVar3, (byte) 8);
                            h54Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232761);
                            jwb.s(imageView3, lvb.F8, dk9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            bw3 bw3Var3 = new bw3(context4, dk9Var.H0);
                            bw3Var3.setTextSize(1, 16.0f);
                            bw3Var3.setInputType(573441);
                            bw3Var3.setRawInputType(573441);
                            jwb.D(bw3Var3, lvb.A6, dk9Var.H0);
                            jwb.l(bw3Var3, 30, lvb.G6, dk9Var.H0);
                            bw3Var3.setCursorSize(pl.M(19.0f));
                            bw3Var3.setCursorWidth(1.5f);
                            bw3Var3.setHint(ag6.M0(2131749948, null));
                            jwb.X(bw3Var3, lvb.E8, dk9Var.H0);
                            bw3Var3.setBackground(null);
                            frameLayout3.addView(bw3Var3, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            bw3Var3.addTextChangedListener(new qz(strArr3, h54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                ny5Var3.r(frameLayout3, j0f.o(-1, 44));
                                ny5Var3.k();
                            }
                            if (!vj9Var3.m.isEmpty()) {
                                ny5Var3.b(2131232365, ag6.M0(2131745342, null), new zj9(ck9Var2, (byte) 2), false);
                            }
                            ny5Var3.q(h54Var3);
                            ny5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        nj9 nj9Var3 = new nj9(this.H0, context, false);
        this.T1 = nj9Var3;
        nj9Var3.setValue(ag6.M0(2131750341, null));
        linearLayout.addView(nj9Var3, j0f.t(-2, -2, 16, 0, 0, 6, 0));
        nj9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final dk9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final ck9 ck9Var2 = ck9Var;
                dk9 dk9Var = this.b;
                switch (b) {
                    case 0:
                        vj9 vj9Var = ck9Var2.c;
                        if (!vj9Var.g.isEmpty()) {
                            final ny5 ny5Var = new ny5(dk9Var.c, dk9Var.H0, dk9Var.S1, false, true, false);
                            ny5Var.t = false;
                            ny5Var.p0 = true;
                            ny5Var.d0(0.0f, pl.M(-8.0f));
                            ny5Var.h0 = true;
                            ny5Var.p = new oo1(ny5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(vj9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    ck9 ck9Var3 = ck9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = dk9Var.a;
                            yjc yjcVar = new yjc() {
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
                                    ck9 ck9Var3 = ck9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ahc ahcVar = (ahc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            vj9 vj9Var22 = ck9Var3.c;
                                            boolean isEmpty = vj9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vj9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || io9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) vj9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pj9.b;
                                                    rfc L = rfc.L(pj9.class);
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
                                                arrayList32.add(lj9.i(ag6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ahc ahcVar2 = (ahc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            vj9 vj9Var32 = ck9Var3.c;
                                            boolean isEmpty2 = vj9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vj9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!io9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vj9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fj9.b;
                                                rfc L2 = rfc.L(fj9.class);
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
                                                arrayList4.add(lj9.i(ag6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ahc ahcVar3 = (ahc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            vj9 vj9Var4 = ck9Var3.c;
                                            boolean isEmpty3 = vj9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vj9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !io9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vj9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sj9.b;
                                                rfc L3 = rfc.L(sj9.class);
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
                                                arrayList5.add(lj9.i(ag6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            dkc dkcVar = new dkc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    ny5 ny5Var22 = ny5Var;
                                    ck9 ck9Var3 = ck9Var2;
                                    rfc rfcVar = (rfc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) rfcVar.H).document.id;
                                            boolean contains = ck9Var3.c.k.contains(Long.valueOf(j));
                                            vj9 vj9Var22 = ck9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vj9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vj9Var22.g;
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
                                                vj9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vj9Var22.p();
                                            ny5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) rfcVar.H).backdrop_id;
                                            boolean contains2 = ck9Var3.c.l.contains(Integer.valueOf(i32));
                                            vj9 vj9Var32 = ck9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vj9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vj9Var32.h;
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
                                                vj9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vj9Var32.p();
                                            ny5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) rfcVar.H).document.id;
                                            boolean contains3 = ck9Var3.c.m.contains(Long.valueOf(j3));
                                            vj9 vj9Var4 = ck9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vj9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vj9Var4.i;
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
                                                vj9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vj9Var4.p();
                                            ny5Var22.v();
                                            return;
                                    }
                                }
                            };
                            hvb hvbVar = dk9Var.H0;
                            Context context2 = context;
                            h54 h54Var = new h54(context2, i, 0, false, yjcVar, dkcVar, null, hvbVar, (byte) 6);
                            h54Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232761);
                            jwb.s(imageView, lvb.F8, dk9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            bw3 bw3Var = new bw3(context2, dk9Var.H0);
                            bw3Var.setTextSize(1, 16.0f);
                            bw3Var.setInputType(573441);
                            bw3Var.setRawInputType(573441);
                            jwb.D(bw3Var, lvb.A6, dk9Var.H0);
                            jwb.l(bw3Var, 30, lvb.G6, dk9Var.H0);
                            bw3Var.setCursorSize(pl.M(19.0f));
                            bw3Var.setCursorWidth(1.5f);
                            bw3Var.setHint(ag6.M0(2131749948, null));
                            jwb.X(bw3Var, lvb.E8, dk9Var.H0);
                            bw3Var.setBackground(null);
                            frameLayout.addView(bw3Var, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            bw3Var.addTextChangedListener(new qz(strArr, h54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                ny5Var.r(frameLayout, j0f.o(-1, 44));
                                ny5Var.k();
                            }
                            if (!vj9Var.k.isEmpty()) {
                                ny5Var.b(2131232365, ag6.M0(2131745342, null), new zj9(ck9Var2, (byte) 0), false);
                            }
                            ny5Var.q(h54Var);
                            ny5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        vj9 vj9Var2 = ck9Var2.c;
                        if (!vj9Var2.h.isEmpty()) {
                            final ny5 ny5Var2 = new ny5(dk9Var.c, dk9Var.H0, dk9Var.T1, false, true, false);
                            ny5Var2.t = false;
                            ny5Var2.p0 = true;
                            ny5Var2.d0(0.0f, pl.M(-8.0f));
                            ny5Var2.h0 = true;
                            ny5Var2.p = new oo1(ny5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(vj9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    ck9 ck9Var3 = ck9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = dk9Var.a;
                            yjc yjcVar2 = new yjc() {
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
                                    ck9 ck9Var3 = ck9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ahc ahcVar = (ahc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            vj9 vj9Var22 = ck9Var3.c;
                                            boolean isEmpty = vj9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vj9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || io9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) vj9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pj9.b;
                                                    rfc L = rfc.L(pj9.class);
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
                                                arrayList32.add(lj9.i(ag6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ahc ahcVar2 = (ahc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            vj9 vj9Var32 = ck9Var3.c;
                                            boolean isEmpty2 = vj9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vj9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!io9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vj9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fj9.b;
                                                rfc L2 = rfc.L(fj9.class);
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
                                                arrayList4.add(lj9.i(ag6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ahc ahcVar3 = (ahc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            vj9 vj9Var4 = ck9Var3.c;
                                            boolean isEmpty3 = vj9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vj9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !io9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vj9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sj9.b;
                                                rfc L3 = rfc.L(sj9.class);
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
                                                arrayList5.add(lj9.i(ag6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            dkc dkcVar2 = new dkc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    ny5 ny5Var22 = ny5Var2;
                                    ck9 ck9Var3 = ck9Var2;
                                    rfc rfcVar = (rfc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) rfcVar.H).document.id;
                                            boolean contains = ck9Var3.c.k.contains(Long.valueOf(j));
                                            vj9 vj9Var22 = ck9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vj9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vj9Var22.g;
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
                                                vj9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vj9Var22.p();
                                            ny5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) rfcVar.H).backdrop_id;
                                            boolean contains2 = ck9Var3.c.l.contains(Integer.valueOf(i32));
                                            vj9 vj9Var32 = ck9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vj9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vj9Var32.h;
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
                                                vj9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vj9Var32.p();
                                            ny5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) rfcVar.H).document.id;
                                            boolean contains3 = ck9Var3.c.m.contains(Long.valueOf(j3));
                                            vj9 vj9Var4 = ck9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vj9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vj9Var4.i;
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
                                                vj9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vj9Var4.p();
                                            ny5Var22.v();
                                            return;
                                    }
                                }
                            };
                            hvb hvbVar2 = dk9Var.H0;
                            Context context3 = context;
                            h54 h54Var2 = new h54(context3, i2, 0, false, yjcVar2, dkcVar2, null, hvbVar2, (byte) 7);
                            h54Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232761);
                            jwb.s(imageView2, lvb.F8, dk9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            bw3 bw3Var2 = new bw3(context3, dk9Var.H0);
                            bw3Var2.setTextSize(1, 16.0f);
                            bw3Var2.setInputType(573441);
                            bw3Var2.setRawInputType(573441);
                            jwb.D(bw3Var2, lvb.A6, dk9Var.H0);
                            jwb.l(bw3Var2, 30, lvb.G6, dk9Var.H0);
                            bw3Var2.setCursorSize(pl.M(19.0f));
                            bw3Var2.setCursorWidth(1.5f);
                            bw3Var2.setHint(ag6.M0(2131749948, null));
                            jwb.X(bw3Var2, lvb.E8, dk9Var.H0);
                            bw3Var2.setBackground(null);
                            frameLayout2.addView(bw3Var2, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            bw3Var2.addTextChangedListener(new qz(strArr2, h54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                ny5Var2.r(frameLayout2, j0f.o(-1, 44));
                                ny5Var2.k();
                            }
                            if (!vj9Var2.l.isEmpty()) {
                                ny5Var2.b(2131232365, ag6.M0(2131745342, null), new zj9(ck9Var2, (byte) 1), false);
                            }
                            ny5Var2.q(h54Var2);
                            ny5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        vj9 vj9Var3 = ck9Var2.c;
                        if (!vj9Var3.i.isEmpty()) {
                            final ny5 ny5Var3 = new ny5(dk9Var.c, dk9Var.H0, dk9Var.U1, false, true, false);
                            ny5Var3.t = false;
                            ny5Var3.p0 = true;
                            ny5Var3.d0(0.0f, pl.M(-8.0f));
                            ny5Var3.h0 = true;
                            ny5Var3.p = new oo1(ny5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(vj9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    ck9 ck9Var3 = ck9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = dk9Var.a;
                            yjc yjcVar3 = new yjc() {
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
                                    ck9 ck9Var3 = ck9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ahc ahcVar = (ahc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            vj9 vj9Var22 = ck9Var3.c;
                                            boolean isEmpty = vj9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vj9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || io9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) vj9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pj9.b;
                                                    rfc L = rfc.L(pj9.class);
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
                                                arrayList32.add(lj9.i(ag6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ahc ahcVar2 = (ahc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            vj9 vj9Var32 = ck9Var3.c;
                                            boolean isEmpty2 = vj9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vj9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!io9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vj9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fj9.b;
                                                rfc L2 = rfc.L(fj9.class);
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
                                                arrayList4.add(lj9.i(ag6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ahc ahcVar3 = (ahc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            vj9 vj9Var4 = ck9Var3.c;
                                            boolean isEmpty3 = vj9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vj9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !io9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vj9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sj9.b;
                                                rfc L3 = rfc.L(sj9.class);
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
                                                arrayList5.add(lj9.i(ag6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            dkc dkcVar3 = new dkc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    ny5 ny5Var22 = ny5Var3;
                                    ck9 ck9Var3 = ck9Var2;
                                    rfc rfcVar = (rfc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) rfcVar.H).document.id;
                                            boolean contains = ck9Var3.c.k.contains(Long.valueOf(j));
                                            vj9 vj9Var22 = ck9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vj9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vj9Var22.g;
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
                                                vj9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vj9Var22.p();
                                            ny5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) rfcVar.H).backdrop_id;
                                            boolean contains2 = ck9Var3.c.l.contains(Integer.valueOf(i32));
                                            vj9 vj9Var32 = ck9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vj9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vj9Var32.h;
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
                                                vj9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vj9Var32.p();
                                            ny5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) rfcVar.H).document.id;
                                            boolean contains3 = ck9Var3.c.m.contains(Long.valueOf(j3));
                                            vj9 vj9Var4 = ck9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vj9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vj9Var4.i;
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
                                                vj9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vj9Var4.p();
                                            ny5Var22.v();
                                            return;
                                    }
                                }
                            };
                            hvb hvbVar3 = dk9Var.H0;
                            Context context4 = context;
                            h54 h54Var3 = new h54(context4, i3, 0, false, yjcVar3, dkcVar3, null, hvbVar3, (byte) 8);
                            h54Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232761);
                            jwb.s(imageView3, lvb.F8, dk9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            bw3 bw3Var3 = new bw3(context4, dk9Var.H0);
                            bw3Var3.setTextSize(1, 16.0f);
                            bw3Var3.setInputType(573441);
                            bw3Var3.setRawInputType(573441);
                            jwb.D(bw3Var3, lvb.A6, dk9Var.H0);
                            jwb.l(bw3Var3, 30, lvb.G6, dk9Var.H0);
                            bw3Var3.setCursorSize(pl.M(19.0f));
                            bw3Var3.setCursorWidth(1.5f);
                            bw3Var3.setHint(ag6.M0(2131749948, null));
                            jwb.X(bw3Var3, lvb.E8, dk9Var.H0);
                            bw3Var3.setBackground(null);
                            frameLayout3.addView(bw3Var3, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            bw3Var3.addTextChangedListener(new qz(strArr3, h54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                ny5Var3.r(frameLayout3, j0f.o(-1, 44));
                                ny5Var3.k();
                            }
                            if (!vj9Var3.m.isEmpty()) {
                                ny5Var3.b(2131232365, ag6.M0(2131745342, null), new zj9(ck9Var2, (byte) 2), false);
                            }
                            ny5Var3.q(h54Var3);
                            ny5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        nj9 nj9Var4 = new nj9(this.H0, context, false);
        this.U1 = nj9Var4;
        nj9Var4.setValue(ag6.M0(2131750333, null));
        linearLayout.addView(nj9Var4, j0f.t(-2, -2, 16, 0, 0, 0, 0));
        nj9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final dk9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final ck9 ck9Var2 = ck9Var;
                dk9 dk9Var = this.b;
                switch (b) {
                    case 0:
                        vj9 vj9Var = ck9Var2.c;
                        if (!vj9Var.g.isEmpty()) {
                            final ny5 ny5Var = new ny5(dk9Var.c, dk9Var.H0, dk9Var.S1, false, true, false);
                            ny5Var.t = false;
                            ny5Var.p0 = true;
                            ny5Var.d0(0.0f, pl.M(-8.0f));
                            ny5Var.h0 = true;
                            ny5Var.p = new oo1(ny5Var, (byte) 9);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(vj9Var.g);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    ck9 ck9Var3 = ck9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = dk9Var.a;
                            yjc yjcVar = new yjc() {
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
                                    ck9 ck9Var3 = ck9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ahc ahcVar = (ahc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            vj9 vj9Var22 = ck9Var3.c;
                                            boolean isEmpty = vj9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vj9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || io9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) vj9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pj9.b;
                                                    rfc L = rfc.L(pj9.class);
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
                                                arrayList32.add(lj9.i(ag6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ahc ahcVar2 = (ahc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            vj9 vj9Var32 = ck9Var3.c;
                                            boolean isEmpty2 = vj9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vj9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!io9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vj9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fj9.b;
                                                rfc L2 = rfc.L(fj9.class);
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
                                                arrayList4.add(lj9.i(ag6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ahc ahcVar3 = (ahc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            vj9 vj9Var4 = ck9Var3.c;
                                            boolean isEmpty3 = vj9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vj9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !io9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vj9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sj9.b;
                                                rfc L3 = rfc.L(sj9.class);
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
                                                arrayList5.add(lj9.i(ag6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            dkc dkcVar = new dkc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    ny5 ny5Var22 = ny5Var;
                                    ck9 ck9Var3 = ck9Var2;
                                    rfc rfcVar = (rfc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) rfcVar.H).document.id;
                                            boolean contains = ck9Var3.c.k.contains(Long.valueOf(j));
                                            vj9 vj9Var22 = ck9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vj9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vj9Var22.g;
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
                                                vj9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vj9Var22.p();
                                            ny5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) rfcVar.H).backdrop_id;
                                            boolean contains2 = ck9Var3.c.l.contains(Integer.valueOf(i32));
                                            vj9 vj9Var32 = ck9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vj9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vj9Var32.h;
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
                                                vj9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vj9Var32.p();
                                            ny5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) rfcVar.H).document.id;
                                            boolean contains3 = ck9Var3.c.m.contains(Long.valueOf(j3));
                                            vj9 vj9Var4 = ck9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vj9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vj9Var4.i;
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
                                                vj9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vj9Var4.p();
                                            ny5Var22.v();
                                            return;
                                    }
                                }
                            };
                            hvb hvbVar = dk9Var.H0;
                            Context context2 = context;
                            h54 h54Var = new h54(context2, i, 0, false, yjcVar, dkcVar, null, hvbVar, (byte) 6);
                            h54Var.g3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232761);
                            jwb.s(imageView, lvb.F8, dk9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            bw3 bw3Var = new bw3(context2, dk9Var.H0);
                            bw3Var.setTextSize(1, 16.0f);
                            bw3Var.setInputType(573441);
                            bw3Var.setRawInputType(573441);
                            jwb.D(bw3Var, lvb.A6, dk9Var.H0);
                            jwb.l(bw3Var, 30, lvb.G6, dk9Var.H0);
                            bw3Var.setCursorSize(pl.M(19.0f));
                            bw3Var.setCursorWidth(1.5f);
                            bw3Var.setHint(ag6.M0(2131749948, null));
                            jwb.X(bw3Var, lvb.E8, dk9Var.H0);
                            bw3Var.setBackground(null);
                            frameLayout.addView(bw3Var, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            bw3Var.addTextChangedListener(new qz(strArr, h54Var, false, (byte) 15));
                            if (arrayList.size() > 8) {
                                ny5Var.r(frameLayout, j0f.o(-1, 44));
                                ny5Var.k();
                            }
                            if (!vj9Var.k.isEmpty()) {
                                ny5Var.b(2131232365, ag6.M0(2131745342, null), new zj9(ck9Var2, (byte) 0), false);
                            }
                            ny5Var.q(h54Var);
                            ny5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        vj9 vj9Var2 = ck9Var2.c;
                        if (!vj9Var2.h.isEmpty()) {
                            final ny5 ny5Var2 = new ny5(dk9Var.c, dk9Var.H0, dk9Var.T1, false, true, false);
                            ny5Var2.t = false;
                            ny5Var2.p0 = true;
                            ny5Var2.d0(0.0f, pl.M(-8.0f));
                            ny5Var2.h0 = true;
                            ny5Var2.p = new oo1(ny5Var2, (byte) 7);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(vj9Var2.h);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    ck9 ck9Var3 = ck9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i2 = dk9Var.a;
                            yjc yjcVar2 = new yjc() {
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
                                    ck9 ck9Var3 = ck9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ahc ahcVar = (ahc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            vj9 vj9Var22 = ck9Var3.c;
                                            boolean isEmpty = vj9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vj9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || io9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) vj9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pj9.b;
                                                    rfc L = rfc.L(pj9.class);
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
                                                arrayList32.add(lj9.i(ag6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ahc ahcVar2 = (ahc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            vj9 vj9Var32 = ck9Var3.c;
                                            boolean isEmpty2 = vj9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vj9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!io9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vj9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fj9.b;
                                                rfc L2 = rfc.L(fj9.class);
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
                                                arrayList4.add(lj9.i(ag6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ahc ahcVar3 = (ahc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            vj9 vj9Var4 = ck9Var3.c;
                                            boolean isEmpty3 = vj9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vj9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !io9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vj9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sj9.b;
                                                rfc L3 = rfc.L(sj9.class);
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
                                                arrayList5.add(lj9.i(ag6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            dkc dkcVar2 = new dkc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    ny5 ny5Var22 = ny5Var2;
                                    ck9 ck9Var3 = ck9Var2;
                                    rfc rfcVar = (rfc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) rfcVar.H).document.id;
                                            boolean contains = ck9Var3.c.k.contains(Long.valueOf(j));
                                            vj9 vj9Var22 = ck9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vj9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vj9Var22.g;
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
                                                vj9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vj9Var22.p();
                                            ny5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) rfcVar.H).backdrop_id;
                                            boolean contains2 = ck9Var3.c.l.contains(Integer.valueOf(i32));
                                            vj9 vj9Var32 = ck9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vj9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vj9Var32.h;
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
                                                vj9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vj9Var32.p();
                                            ny5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) rfcVar.H).document.id;
                                            boolean contains3 = ck9Var3.c.m.contains(Long.valueOf(j3));
                                            vj9 vj9Var4 = ck9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vj9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vj9Var4.i;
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
                                                vj9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vj9Var4.p();
                                            ny5Var22.v();
                                            return;
                                    }
                                }
                            };
                            hvb hvbVar2 = dk9Var.H0;
                            Context context3 = context;
                            h54 h54Var2 = new h54(context3, i2, 0, false, yjcVar2, dkcVar2, null, hvbVar2, (byte) 7);
                            h54Var2.g3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232761);
                            jwb.s(imageView2, lvb.F8, dk9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            bw3 bw3Var2 = new bw3(context3, dk9Var.H0);
                            bw3Var2.setTextSize(1, 16.0f);
                            bw3Var2.setInputType(573441);
                            bw3Var2.setRawInputType(573441);
                            jwb.D(bw3Var2, lvb.A6, dk9Var.H0);
                            jwb.l(bw3Var2, 30, lvb.G6, dk9Var.H0);
                            bw3Var2.setCursorSize(pl.M(19.0f));
                            bw3Var2.setCursorWidth(1.5f);
                            bw3Var2.setHint(ag6.M0(2131749948, null));
                            jwb.X(bw3Var2, lvb.E8, dk9Var.H0);
                            bw3Var2.setBackground(null);
                            frameLayout2.addView(bw3Var2, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            bw3Var2.addTextChangedListener(new qz(strArr2, h54Var2, false, (byte) 16));
                            if (arrayList2.size() > 8) {
                                ny5Var2.r(frameLayout2, j0f.o(-1, 44));
                                ny5Var2.k();
                            }
                            if (!vj9Var2.l.isEmpty()) {
                                ny5Var2.b(2131232365, ag6.M0(2131745342, null), new zj9(ck9Var2, (byte) 1), false);
                            }
                            ny5Var2.q(h54Var2);
                            ny5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        vj9 vj9Var3 = ck9Var2.c;
                        if (!vj9Var3.i.isEmpty()) {
                            final ny5 ny5Var3 = new ny5(dk9Var.c, dk9Var.H0, dk9Var.U1, false, true, false);
                            ny5Var3.t = false;
                            ny5Var3.p0 = true;
                            ny5Var3.d0(0.0f, pl.M(-8.0f));
                            ny5Var3.h0 = true;
                            ny5Var3.p = new oo1(ny5Var3, (byte) 8);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(vj9Var3.i);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b3 = r2;
                                    ck9 ck9Var3 = ck9Var2;
                                    switch (b3) {
                                        case 0:
                                            Integer num = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) ck9Var3.c.n.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) ck9Var3.c.o.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) ck9Var3.c.p.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = dk9Var.a;
                            yjc yjcVar3 = new yjc() {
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
                                    ck9 ck9Var3 = ck9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b3) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ahc ahcVar = (ahc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String K3 = pl.K3(lowerCase);
                                            vj9 vj9Var22 = ck9Var3.c;
                                            boolean isEmpty = vj9Var22.k.isEmpty();
                                            int size = arrayList22.size();
                                            int i32 = 0;
                                            while (i32 < size) {
                                                Object obj3 = arrayList22.get(i32);
                                                i32++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = vj9Var22.k.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z3 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(K3) || io9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(K3))) {
                                                    Integer num = (Integer) vj9Var22.n.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i4 = pj9.b;
                                                    rfc L = rfc.L(pj9.class);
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
                                                arrayList32.add(lj9.i(ag6.M0(2131749949, null)));
                                                return;
                                            }
                                            return;
                                        case 1:
                                            String str5 = " ";
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ahc ahcVar2 = (ahc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String K32 = pl.K3(lowerCase2);
                                            vj9 vj9Var32 = ck9Var3.c;
                                            boolean isEmpty2 = vj9Var32.l.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i5 = 0;
                                            while (i5 < size2) {
                                                Object obj4 = arrayList22.get(i5);
                                                i5++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = vj9Var32.l.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z4 = !contains2;
                                                if (!TextUtils.isEmpty(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) && !stargiftattributebackdrop.name.toLowerCase().startsWith(K32)) {
                                                    str2 = str5;
                                                    if (!io9.s(str2, lowerCase2, stargiftattributebackdrop.name.toLowerCase()) && !stargiftattributebackdrop.name.toLowerCase().contains(str2.concat(K32))) {
                                                        str5 = str2;
                                                    }
                                                } else {
                                                    str2 = str5;
                                                }
                                                Integer num2 = (Integer) vj9Var32.o.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                if (num2 == null) {
                                                    intValue2 = 0;
                                                } else {
                                                    intValue2 = num2.intValue();
                                                }
                                                int i6 = fj9.b;
                                                rfc L2 = rfc.L(fj9.class);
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
                                                arrayList4.add(lj9.i(ag6.M0(2131749955, null)));
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ahc ahcVar3 = (ahc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String K33 = pl.K3(lowerCase3);
                                            vj9 vj9Var4 = ck9Var3.c;
                                            boolean isEmpty3 = vj9Var4.m.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size3) {
                                                Object obj5 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean contains3 = vj9Var4.m.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (!TextUtils.isEmpty(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) && !stargiftattributepattern.name.toLowerCase().startsWith(K33) && !io9.s(str4, lowerCase3, stargiftattributepattern.name.toLowerCase())) {
                                                    z = z2;
                                                    if (!stargiftattributepattern.name.toLowerCase().contains(str4.concat(K33))) {
                                                        str3 = str4;
                                                        z2 = z;
                                                        str4 = str3;
                                                    }
                                                } else {
                                                    z = z2;
                                                }
                                                str3 = str4;
                                                Integer num3 = (Integer) vj9Var4.p.get(Long.valueOf(stargiftattributepattern.document.id));
                                                if (num3 == null) {
                                                    i22 = z;
                                                } else {
                                                    i22 = num3.intValue();
                                                }
                                                int i8 = sj9.b;
                                                rfc L3 = rfc.L(sj9.class);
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
                                                arrayList5.add(lj9.i(ag6.M0(2131749947, null)));
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            dkc dkcVar3 = new dkc() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b3 = r3;
                                    int i22 = 0;
                                    ny5 ny5Var22 = ny5Var3;
                                    ck9 ck9Var3 = ck9Var2;
                                    rfc rfcVar = (rfc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b3) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) rfcVar.H).document.id;
                                            boolean contains = ck9Var3.c.k.contains(Long.valueOf(j));
                                            vj9 vj9Var22 = ck9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = vj9Var22.k;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = vj9Var22.g;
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
                                                vj9Var22.k.remove(Long.valueOf(j));
                                            }
                                            vj9Var22.p();
                                            ny5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((TL_stars.starGiftAttributeBackdrop) rfcVar.H).backdrop_id;
                                            boolean contains2 = ck9Var3.c.l.contains(Integer.valueOf(i32));
                                            vj9 vj9Var32 = ck9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = vj9Var32.l;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = vj9Var32.h;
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
                                                vj9Var32.l.remove(Integer.valueOf(i32));
                                            }
                                            vj9Var32.p();
                                            ny5Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) rfcVar.H).document.id;
                                            boolean contains3 = ck9Var3.c.m.contains(Long.valueOf(j3));
                                            vj9 vj9Var4 = ck9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = vj9Var4.m;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = vj9Var4.i;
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
                                                vj9Var4.m.remove(Long.valueOf(j3));
                                            }
                                            vj9Var4.p();
                                            ny5Var22.v();
                                            return;
                                    }
                                }
                            };
                            hvb hvbVar3 = dk9Var.H0;
                            Context context4 = context;
                            h54 h54Var3 = new h54(context4, i3, 0, false, yjcVar3, dkcVar3, null, hvbVar3, (byte) 8);
                            h54Var3.g3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232761);
                            jwb.s(imageView3, lvb.F8, dk9Var.H0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, j0f.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            bw3 bw3Var3 = new bw3(context4, dk9Var.H0);
                            bw3Var3.setTextSize(1, 16.0f);
                            bw3Var3.setInputType(573441);
                            bw3Var3.setRawInputType(573441);
                            jwb.D(bw3Var3, lvb.A6, dk9Var.H0);
                            jwb.l(bw3Var3, 30, lvb.G6, dk9Var.H0);
                            bw3Var3.setCursorSize(pl.M(19.0f));
                            bw3Var3.setCursorWidth(1.5f);
                            bw3Var3.setHint(ag6.M0(2131749948, null));
                            jwb.X(bw3Var3, lvb.E8, dk9Var.H0);
                            bw3Var3.setBackground(null);
                            frameLayout3.addView(bw3Var3, j0f.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            bw3Var3.addTextChangedListener(new qz(strArr3, h54Var3, false, (byte) 17));
                            if (arrayList3.size() > 8) {
                                ny5Var3.r(frameLayout3, j0f.o(-1, 44));
                                ny5Var3.k();
                            }
                            if (!vj9Var3.m.isEmpty()) {
                                ny5Var3.b(2131232365, ag6.M0(2131745342, null), new zj9(ck9Var2, (byte) 2), false);
                            }
                            ny5Var3.q(h54Var3);
                            ny5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        v95 v95Var = new v95(3);
        v95Var.O = new as1(this, (byte) 14);
        this.j1.setLayoutManager(v95Var);
        this.j1.setOnItemClickListener(new ue8(this, ck9Var, (byte) 21));
        this.j1.setPadding(pl.M(8.0f) + this.s0, 0, pl.M(8.0f) + this.s0, 0);
        this.j1.setOnScrollListener(new qr7(this, (byte) 14));
        yd3 yd3Var = new yd3();
        yd3Var.m = false;
        yd3Var.C = false;
        yd3Var.o(j63.h);
        yd3Var.n(350L);
        this.j1.setItemAnimator(yd3Var);
        this.j1.setItemSelectorColorProvider(new ab8((byte) 24));
        o0b o0bVar = new o0b(context);
        this.V1 = o0bVar;
        int M = pl.M(20.0f);
        int M2 = pl.M(9.0f);
        o0bVar.h = M;
        o0bVar.n = M2;
        o0bVar.setRoundRadius(pl.M(22.0f));
        o0bVar.setFullRect(true);
        pl.m2(new pw9(o0bVar, (byte) 7), 12.0f, 12, new ArrayList());
        o0bVar.setPivotY(0.0f);
        this.c.addView(o0bVar, j0f.e(-1, -2, 55));
        this.Z1.O(false);
        ck9Var.d = new ak9(this, (byte) 1);
    }

    @Override
    public final sd9 B0(td9 td9Var) {
        wb wbVar = new wb(this, td9Var, getContext(), this.a, new zo8(this, (byte) 11), this.H0, (byte) 3);
        this.Z1 = wbVar;
        return wbVar;
    }

    @Override
    public final CharSequence E0() {
        String str = this.O1;
        if (str != null) {
            return str;
        }
        return ag6.M0(2131749709, null);
    }

    @Override
    public final void J0(float f) {
        float y = this.b.getY() + f;
        o0b o0bVar = this.V1;
        float measuredHeight = y - o0bVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + pl.M(8.0f)) / o0bVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / pl.O(128.0f))));
        }
        o0bVar.setScaleX(l);
        o0bVar.setScaleY(l);
        o0bVar.setAlpha(pl.z1(l, 0.5f, 1.0f));
        o0bVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int S;
        rfc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            td9 td9Var = this.j1;
            if (i >= td9Var.getChildCount()) {
                break;
            }
            View childAt = td9Var.getChildAt(i);
            if ((childAt instanceof vn4) && (S = RecyclerView.S(childAt) - 1) >= 0 && (G = this.Z1.G(S)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        ck9 ck9Var = this.P1;
        if (z) {
            ck9Var.b.a();
        }
        if (z2) {
            ck9Var.c.o(false);
        }
    }
}
