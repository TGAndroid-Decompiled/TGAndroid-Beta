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
public final class ht9 extends k01 {
    public static final int i2 = 0;
    public final String R1;
    public final gt9 S1;
    public final HorizontalScrollView T1;
    public final ps9 U1;
    public final ps9 V1;
    public final ps9 W1;
    public final ps9 X1;
    public final yab Y1;
    public boolean Z1;
    public h9b a2;
    public u8b b2;
    public j92 c2;
    public kq1 d2;
    public final HashSet e2;
    public boolean f2;
    public zb g2;
    public boolean h2;

    public ht9(final Context context, String str, final gt9 gt9Var) {
        super(2, (f6c) null, context, false);
        this.e2 = new HashSet();
        this.D1 = cm.M(12.0f);
        D();
        this.R1 = str;
        this.S1 = gt9Var;
        this.n1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(cm.M(11.0f), cm.M(6.0f), cm.M(11.0f), cm.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.T1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        ps9 ps9Var = new ps9(context, this.K0);
        this.U1 = ps9Var;
        ps9Var.setSorting(gt9Var.c.r);
        linearLayout.addView(ps9Var, zdf.t(-2, -2, 16, 0, 0, 6, 0));
        ps9Var.setOnClickListener(new g59(this, gt9Var, (byte) 7));
        ps9 ps9Var2 = new ps9(context, this.K0);
        this.V1 = ps9Var2;
        ps9Var2.setValue(on6.M0(2131750314, null));
        linearLayout.addView(ps9Var2, zdf.t(-2, -2, 16, 0, 0, 6, 0));
        ps9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final ht9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final gt9 gt9Var2 = gt9Var;
                ht9 ht9Var = this.b;
                switch (b) {
                    case 0:
                        ys9 ys9Var = gt9Var2.c;
                        if (!ys9Var.h.isEmpty()) {
                            final y56 y56Var = new y56(ht9Var.c, ht9Var.K0, ht9Var.V1, false, true, false);
                            y56Var.t = false;
                            y56Var.q0 = true;
                            y56Var.d0(0.0f, cm.M(-8.0f));
                            y56Var.i0 = true;
                            y56Var.p = new aq1(y56Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(ys9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    gt9 gt9Var3 = gt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ht9Var.a;
                            rvc rvcVar = new rvc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i3;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    gt9 gt9Var3 = gt9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            ksc kscVar = (ksc) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String L3 = cm.L3(lowerCase);
                                            ys9 ys9Var2 = gt9Var3.c;
                                            boolean isEmpty = ys9Var2.l.isEmpty();
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj3 = arrayList2.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ys9Var2.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || le9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) ys9Var2.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = ss9.b;
                                                    zqc M = zqc.M(ss9.class);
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
                                                String M0 = on6.M0(2131749923, null);
                                                int i6 = ns9.b;
                                                zqc M2 = zqc.M(ns9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ksc kscVar2 = (ksc) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String L32 = cm.L3(lowerCase2);
                                            ys9 ys9Var3 = gt9Var3.c;
                                            boolean isEmpty2 = ys9Var3.m.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList2.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ys9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || le9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) ys9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ks9.b;
                                                    zqc M3 = zqc.M(ks9.class);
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
                                                String M02 = on6.M0(2131749929, null);
                                                int i9 = ns9.b;
                                                zqc M4 = zqc.M(ns9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ksc kscVar3 = (ksc) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String L33 = cm.L3(lowerCase3);
                                            ys9 ys9Var4 = gt9Var3.c;
                                            boolean isEmpty3 = ys9Var4.n.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList2.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ys9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || le9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) ys9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i3 = z4;
                                                    } else {
                                                        i3 = num3.intValue();
                                                    }
                                                    int i11 = vs9.b;
                                                    zqc M5 = zqc.M(vs9.class);
                                                    M5.H = stargiftattributepattern;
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
                                                String M03 = on6.M0(2131749921, null);
                                                int i12 = ns9.b;
                                                zqc M6 = zqc.M(ns9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            wvc wvcVar = new wvc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i3 = 0;
                                    y56 y56Var2 = y56Var;
                                    gt9 gt9Var3 = gt9Var2;
                                    zqc zqcVar = (zqc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zqcVar.H).document.id;
                                            boolean contains = gt9Var3.c.l.contains(Long.valueOf(j));
                                            ys9 ys9Var2 = gt9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = ys9Var2.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = ys9Var2.h;
                                                    int size = arrayList2.size();
                                                    while (i3 < size) {
                                                        Object obj3 = arrayList2.get(i3);
                                                        i3++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ys9Var2.l.remove(Long.valueOf(j));
                                            }
                                            ys9Var2.r();
                                            y56Var2.v();
                                            return;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) zqcVar.H).backdrop_id;
                                            boolean contains2 = gt9Var3.c.m.contains(Integer.valueOf(i4));
                                            ys9 ys9Var3 = gt9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = ys9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = ys9Var3.i;
                                                    int size2 = arrayList3.size();
                                                    while (i3 < size2) {
                                                        Object obj4 = arrayList3.get(i3);
                                                        i3++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            } else {
                                                ys9Var3.m.remove(Integer.valueOf(i4));
                                            }
                                            ys9Var3.r();
                                            y56Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zqcVar.H).document.id;
                                            boolean contains3 = gt9Var3.c.n.contains(Long.valueOf(j3));
                                            ys9 ys9Var4 = gt9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = ys9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ys9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i3 < size3) {
                                                        Object obj5 = arrayList4.get(i3);
                                                        i3++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ys9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ys9Var4.r();
                                            y56Var2.v();
                                            return;
                                    }
                                }
                            };
                            f6c f6cVar = ht9Var.K0;
                            Context context2 = context;
                            x84 x84Var = new x84(context2, i, 0, false, rvcVar, wvcVar, null, f6cVar, (byte) 1);
                            x84Var.k3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232768);
                            m7c.s(imageView, j6c.z8, ht9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, zdf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lz3 lz3Var = new lz3(context2, ht9Var.K0);
                            lz3Var.setTextSize(1, 16.0f);
                            lz3Var.setInputType(573441);
                            lz3Var.setRawInputType(573441);
                            m7c.D(lz3Var, j6c.u6, ht9Var.K0);
                            m7c.l(lz3Var, 30, j6c.A6, ht9Var.K0);
                            lz3Var.setCursorSize(cm.M(19.0f));
                            lz3Var.setCursorWidth(1.5f);
                            lz3Var.setHint(on6.M0(2131749922, null));
                            m7c.X(lz3Var, j6c.y8, ht9Var.K0);
                            lz3Var.setBackground(null);
                            frameLayout.addView(lz3Var, zdf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lz3Var.addTextChangedListener(new h00(strArr, x84Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                y56Var.r(frameLayout, zdf.o(-1, 44));
                                y56Var.k();
                            }
                            if (!ys9Var.l.isEmpty()) {
                                y56Var.b(2131232371, on6.M0(2131745268, null), new ct9(gt9Var2, (byte) 0), false);
                            }
                            y56Var.q(x84Var);
                            y56Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        ys9 ys9Var2 = gt9Var2.c;
                        if (!ys9Var2.i.isEmpty()) {
                            final y56 y56Var2 = new y56(ht9Var.c, ht9Var.K0, ht9Var.W1, false, true, false);
                            y56Var2.t = false;
                            y56Var2.q0 = true;
                            y56Var2.d0(0.0f, cm.M(-8.0f));
                            y56Var2.i0 = true;
                            y56Var2.p = new aq1(y56Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(ys9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    gt9 gt9Var3 = gt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ht9Var.a;
                            rvc rvcVar2 = new rvc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    gt9 gt9Var3 = gt9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            ksc kscVar = (ksc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = cm.L3(lowerCase);
                                            ys9 ys9Var22 = gt9Var3.c;
                                            boolean isEmpty = ys9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj3 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ys9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || le9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) ys9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = ss9.b;
                                                    zqc M = zqc.M(ss9.class);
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
                                                String M0 = on6.M0(2131749923, null);
                                                int i6 = ns9.b;
                                                zqc M2 = zqc.M(ns9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ksc kscVar2 = (ksc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = cm.L3(lowerCase2);
                                            ys9 ys9Var3 = gt9Var3.c;
                                            boolean isEmpty2 = ys9Var3.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ys9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || le9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) ys9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ks9.b;
                                                    zqc M3 = zqc.M(ks9.class);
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
                                                String M02 = on6.M0(2131749929, null);
                                                int i9 = ns9.b;
                                                zqc M4 = zqc.M(ns9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ksc kscVar3 = (ksc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = cm.L3(lowerCase3);
                                            ys9 ys9Var4 = gt9Var3.c;
                                            boolean isEmpty3 = ys9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ys9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || le9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) ys9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = vs9.b;
                                                    zqc M5 = zqc.M(vs9.class);
                                                    M5.H = stargiftattributepattern;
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
                                                String M03 = on6.M0(2131749921, null);
                                                int i12 = ns9.b;
                                                zqc M6 = zqc.M(ns9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            wvc wvcVar2 = new wvc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y56 y56Var22 = y56Var2;
                                    gt9 gt9Var3 = gt9Var2;
                                    zqc zqcVar = (zqc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zqcVar.H).document.id;
                                            boolean contains = gt9Var3.c.l.contains(Long.valueOf(j));
                                            ys9 ys9Var22 = gt9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = ys9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ys9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ys9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ys9Var22.r();
                                            y56Var22.v();
                                            return;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) zqcVar.H).backdrop_id;
                                            boolean contains2 = gt9Var3.c.m.contains(Integer.valueOf(i4));
                                            ys9 ys9Var3 = gt9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = ys9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = ys9Var3.i;
                                                    int size2 = arrayList3.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList3.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i4) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i4));
                                                }
                                            } else {
                                                ys9Var3.m.remove(Integer.valueOf(i4));
                                            }
                                            ys9Var3.r();
                                            y56Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zqcVar.H).document.id;
                                            boolean contains3 = gt9Var3.c.n.contains(Long.valueOf(j3));
                                            ys9 ys9Var4 = gt9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = ys9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ys9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ys9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ys9Var4.r();
                                            y56Var22.v();
                                            return;
                                    }
                                }
                            };
                            f6c f6cVar2 = ht9Var.K0;
                            Context context3 = context;
                            x84 x84Var2 = new x84(context3, i3, 0, false, rvcVar2, wvcVar2, null, f6cVar2, (byte) 2);
                            x84Var2.k3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232768);
                            m7c.s(imageView2, j6c.z8, ht9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, zdf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lz3 lz3Var2 = new lz3(context3, ht9Var.K0);
                            lz3Var2.setTextSize(1, 16.0f);
                            lz3Var2.setInputType(573441);
                            lz3Var2.setRawInputType(573441);
                            m7c.D(lz3Var2, j6c.u6, ht9Var.K0);
                            m7c.l(lz3Var2, 30, j6c.A6, ht9Var.K0);
                            lz3Var2.setCursorSize(cm.M(19.0f));
                            lz3Var2.setCursorWidth(1.5f);
                            lz3Var2.setHint(on6.M0(2131749922, null));
                            m7c.X(lz3Var2, j6c.y8, ht9Var.K0);
                            lz3Var2.setBackground(null);
                            frameLayout2.addView(lz3Var2, zdf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lz3Var2.addTextChangedListener(new h00(strArr2, x84Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                y56Var2.r(frameLayout2, zdf.o(-1, 44));
                                y56Var2.k();
                            }
                            if (!ys9Var2.m.isEmpty()) {
                                y56Var2.b(2131232371, on6.M0(2131745268, null), new ct9(gt9Var2, (byte) 1), false);
                            }
                            y56Var2.q(x84Var2);
                            y56Var2.c0();
                            return;
                        }
                        return;
                    default:
                        ys9 ys9Var3 = gt9Var2.c;
                        if (!ys9Var3.j.isEmpty()) {
                            final y56 y56Var3 = new y56(ht9Var.c, ht9Var.K0, ht9Var.X1, false, true, false);
                            y56Var3.t = false;
                            y56Var3.q0 = true;
                            y56Var3.d0(0.0f, cm.M(-8.0f));
                            y56Var3.i0 = true;
                            y56Var3.p = new aq1(y56Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(ys9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    gt9 gt9Var3 = gt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i4 = ht9Var.a;
                            rvc rvcVar3 = new rvc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    gt9 gt9Var3 = gt9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ksc kscVar = (ksc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = cm.L3(lowerCase);
                                            ys9 ys9Var22 = gt9Var3.c;
                                            boolean isEmpty = ys9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ys9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || le9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) ys9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = ss9.b;
                                                    zqc M = zqc.M(ss9.class);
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
                                                String M0 = on6.M0(2131749923, null);
                                                int i6 = ns9.b;
                                                zqc M2 = zqc.M(ns9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ksc kscVar2 = (ksc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = cm.L3(lowerCase2);
                                            ys9 ys9Var32 = gt9Var3.c;
                                            boolean isEmpty2 = ys9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ys9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || le9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) ys9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ks9.b;
                                                    zqc M3 = zqc.M(ks9.class);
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
                                                String M02 = on6.M0(2131749929, null);
                                                int i9 = ns9.b;
                                                zqc M4 = zqc.M(ns9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ksc kscVar3 = (ksc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = cm.L3(lowerCase3);
                                            ys9 ys9Var4 = gt9Var3.c;
                                            boolean isEmpty3 = ys9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ys9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || le9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) ys9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = vs9.b;
                                                    zqc M5 = zqc.M(vs9.class);
                                                    M5.H = stargiftattributepattern;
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
                                                String M03 = on6.M0(2131749921, null);
                                                int i12 = ns9.b;
                                                zqc M6 = zqc.M(ns9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            wvc wvcVar3 = new wvc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y56 y56Var22 = y56Var3;
                                    gt9 gt9Var3 = gt9Var2;
                                    zqc zqcVar = (zqc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zqcVar.H).document.id;
                                            boolean contains = gt9Var3.c.l.contains(Long.valueOf(j));
                                            ys9 ys9Var22 = gt9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = ys9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ys9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ys9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ys9Var22.r();
                                            y56Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) zqcVar.H).backdrop_id;
                                            boolean contains2 = gt9Var3.c.m.contains(Integer.valueOf(i42));
                                            ys9 ys9Var32 = gt9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = ys9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ys9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ys9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ys9Var32.r();
                                            y56Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zqcVar.H).document.id;
                                            boolean contains3 = gt9Var3.c.n.contains(Long.valueOf(j3));
                                            ys9 ys9Var4 = gt9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = ys9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ys9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ys9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ys9Var4.r();
                                            y56Var22.v();
                                            return;
                                    }
                                }
                            };
                            f6c f6cVar3 = ht9Var.K0;
                            Context context4 = context;
                            x84 x84Var3 = new x84(context4, i4, 0, false, rvcVar3, wvcVar3, null, f6cVar3, (byte) 3);
                            x84Var3.k3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232768);
                            m7c.s(imageView3, j6c.z8, ht9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, zdf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lz3 lz3Var3 = new lz3(context4, ht9Var.K0);
                            lz3Var3.setTextSize(1, 16.0f);
                            lz3Var3.setInputType(573441);
                            lz3Var3.setRawInputType(573441);
                            m7c.D(lz3Var3, j6c.u6, ht9Var.K0);
                            m7c.l(lz3Var3, 30, j6c.A6, ht9Var.K0);
                            lz3Var3.setCursorSize(cm.M(19.0f));
                            lz3Var3.setCursorWidth(1.5f);
                            lz3Var3.setHint(on6.M0(2131749922, null));
                            m7c.X(lz3Var3, j6c.y8, ht9Var.K0);
                            lz3Var3.setBackground(null);
                            frameLayout3.addView(lz3Var3, zdf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lz3Var3.addTextChangedListener(new h00(strArr3, x84Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                y56Var3.r(frameLayout3, zdf.o(-1, 44));
                                y56Var3.k();
                            }
                            if (!ys9Var3.n.isEmpty()) {
                                y56Var3.b(2131232371, on6.M0(2131745268, null), new ct9(gt9Var2, (byte) 2), false);
                            }
                            y56Var3.q(x84Var3);
                            y56Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        ps9 ps9Var3 = new ps9(context, this.K0);
        this.W1 = ps9Var3;
        ps9Var3.setValue(on6.M0(2131750315, null));
        linearLayout.addView(ps9Var3, zdf.t(-2, -2, 16, 0, 0, 6, 0));
        ps9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final ht9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final gt9 gt9Var2 = gt9Var;
                ht9 ht9Var = this.b;
                switch (b) {
                    case 0:
                        ys9 ys9Var = gt9Var2.c;
                        if (!ys9Var.h.isEmpty()) {
                            final y56 y56Var = new y56(ht9Var.c, ht9Var.K0, ht9Var.V1, false, true, false);
                            y56Var.t = false;
                            y56Var.q0 = true;
                            y56Var.d0(0.0f, cm.M(-8.0f));
                            y56Var.i0 = true;
                            y56Var.p = new aq1(y56Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(ys9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    gt9 gt9Var3 = gt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ht9Var.a;
                            rvc rvcVar = new rvc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    gt9 gt9Var3 = gt9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ksc kscVar = (ksc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = cm.L3(lowerCase);
                                            ys9 ys9Var22 = gt9Var3.c;
                                            boolean isEmpty = ys9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ys9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || le9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) ys9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = ss9.b;
                                                    zqc M = zqc.M(ss9.class);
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
                                                String M0 = on6.M0(2131749923, null);
                                                int i6 = ns9.b;
                                                zqc M2 = zqc.M(ns9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ksc kscVar2 = (ksc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = cm.L3(lowerCase2);
                                            ys9 ys9Var32 = gt9Var3.c;
                                            boolean isEmpty2 = ys9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ys9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || le9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) ys9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ks9.b;
                                                    zqc M3 = zqc.M(ks9.class);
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
                                                String M02 = on6.M0(2131749929, null);
                                                int i9 = ns9.b;
                                                zqc M4 = zqc.M(ns9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ksc kscVar3 = (ksc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = cm.L3(lowerCase3);
                                            ys9 ys9Var4 = gt9Var3.c;
                                            boolean isEmpty3 = ys9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ys9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || le9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) ys9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = vs9.b;
                                                    zqc M5 = zqc.M(vs9.class);
                                                    M5.H = stargiftattributepattern;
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
                                                String M03 = on6.M0(2131749921, null);
                                                int i12 = ns9.b;
                                                zqc M6 = zqc.M(ns9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            wvc wvcVar = new wvc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y56 y56Var22 = y56Var;
                                    gt9 gt9Var3 = gt9Var2;
                                    zqc zqcVar = (zqc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zqcVar.H).document.id;
                                            boolean contains = gt9Var3.c.l.contains(Long.valueOf(j));
                                            ys9 ys9Var22 = gt9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = ys9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ys9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ys9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ys9Var22.r();
                                            y56Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) zqcVar.H).backdrop_id;
                                            boolean contains2 = gt9Var3.c.m.contains(Integer.valueOf(i42));
                                            ys9 ys9Var32 = gt9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = ys9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ys9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ys9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ys9Var32.r();
                                            y56Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zqcVar.H).document.id;
                                            boolean contains3 = gt9Var3.c.n.contains(Long.valueOf(j3));
                                            ys9 ys9Var4 = gt9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = ys9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ys9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ys9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ys9Var4.r();
                                            y56Var22.v();
                                            return;
                                    }
                                }
                            };
                            f6c f6cVar = ht9Var.K0;
                            Context context2 = context;
                            x84 x84Var = new x84(context2, i, 0, false, rvcVar, wvcVar, null, f6cVar, (byte) 1);
                            x84Var.k3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232768);
                            m7c.s(imageView, j6c.z8, ht9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, zdf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lz3 lz3Var = new lz3(context2, ht9Var.K0);
                            lz3Var.setTextSize(1, 16.0f);
                            lz3Var.setInputType(573441);
                            lz3Var.setRawInputType(573441);
                            m7c.D(lz3Var, j6c.u6, ht9Var.K0);
                            m7c.l(lz3Var, 30, j6c.A6, ht9Var.K0);
                            lz3Var.setCursorSize(cm.M(19.0f));
                            lz3Var.setCursorWidth(1.5f);
                            lz3Var.setHint(on6.M0(2131749922, null));
                            m7c.X(lz3Var, j6c.y8, ht9Var.K0);
                            lz3Var.setBackground(null);
                            frameLayout.addView(lz3Var, zdf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lz3Var.addTextChangedListener(new h00(strArr, x84Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                y56Var.r(frameLayout, zdf.o(-1, 44));
                                y56Var.k();
                            }
                            if (!ys9Var.l.isEmpty()) {
                                y56Var.b(2131232371, on6.M0(2131745268, null), new ct9(gt9Var2, (byte) 0), false);
                            }
                            y56Var.q(x84Var);
                            y56Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        ys9 ys9Var2 = gt9Var2.c;
                        if (!ys9Var2.i.isEmpty()) {
                            final y56 y56Var2 = new y56(ht9Var.c, ht9Var.K0, ht9Var.W1, false, true, false);
                            y56Var2.t = false;
                            y56Var2.q0 = true;
                            y56Var2.d0(0.0f, cm.M(-8.0f));
                            y56Var2.i0 = true;
                            y56Var2.p = new aq1(y56Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(ys9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    gt9 gt9Var3 = gt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ht9Var.a;
                            rvc rvcVar2 = new rvc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    gt9 gt9Var3 = gt9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ksc kscVar = (ksc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = cm.L3(lowerCase);
                                            ys9 ys9Var22 = gt9Var3.c;
                                            boolean isEmpty = ys9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ys9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || le9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) ys9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = ss9.b;
                                                    zqc M = zqc.M(ss9.class);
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
                                                String M0 = on6.M0(2131749923, null);
                                                int i6 = ns9.b;
                                                zqc M2 = zqc.M(ns9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ksc kscVar2 = (ksc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = cm.L3(lowerCase2);
                                            ys9 ys9Var32 = gt9Var3.c;
                                            boolean isEmpty2 = ys9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ys9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || le9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) ys9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ks9.b;
                                                    zqc M3 = zqc.M(ks9.class);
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
                                                String M02 = on6.M0(2131749929, null);
                                                int i9 = ns9.b;
                                                zqc M4 = zqc.M(ns9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ksc kscVar3 = (ksc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = cm.L3(lowerCase3);
                                            ys9 ys9Var4 = gt9Var3.c;
                                            boolean isEmpty3 = ys9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ys9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || le9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) ys9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = vs9.b;
                                                    zqc M5 = zqc.M(vs9.class);
                                                    M5.H = stargiftattributepattern;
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
                                                String M03 = on6.M0(2131749921, null);
                                                int i12 = ns9.b;
                                                zqc M6 = zqc.M(ns9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            wvc wvcVar2 = new wvc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y56 y56Var22 = y56Var2;
                                    gt9 gt9Var3 = gt9Var2;
                                    zqc zqcVar = (zqc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zqcVar.H).document.id;
                                            boolean contains = gt9Var3.c.l.contains(Long.valueOf(j));
                                            ys9 ys9Var22 = gt9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = ys9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ys9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ys9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ys9Var22.r();
                                            y56Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) zqcVar.H).backdrop_id;
                                            boolean contains2 = gt9Var3.c.m.contains(Integer.valueOf(i42));
                                            ys9 ys9Var32 = gt9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = ys9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ys9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ys9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ys9Var32.r();
                                            y56Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zqcVar.H).document.id;
                                            boolean contains3 = gt9Var3.c.n.contains(Long.valueOf(j3));
                                            ys9 ys9Var4 = gt9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = ys9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ys9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ys9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ys9Var4.r();
                                            y56Var22.v();
                                            return;
                                    }
                                }
                            };
                            f6c f6cVar2 = ht9Var.K0;
                            Context context3 = context;
                            x84 x84Var2 = new x84(context3, i3, 0, false, rvcVar2, wvcVar2, null, f6cVar2, (byte) 2);
                            x84Var2.k3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232768);
                            m7c.s(imageView2, j6c.z8, ht9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, zdf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lz3 lz3Var2 = new lz3(context3, ht9Var.K0);
                            lz3Var2.setTextSize(1, 16.0f);
                            lz3Var2.setInputType(573441);
                            lz3Var2.setRawInputType(573441);
                            m7c.D(lz3Var2, j6c.u6, ht9Var.K0);
                            m7c.l(lz3Var2, 30, j6c.A6, ht9Var.K0);
                            lz3Var2.setCursorSize(cm.M(19.0f));
                            lz3Var2.setCursorWidth(1.5f);
                            lz3Var2.setHint(on6.M0(2131749922, null));
                            m7c.X(lz3Var2, j6c.y8, ht9Var.K0);
                            lz3Var2.setBackground(null);
                            frameLayout2.addView(lz3Var2, zdf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lz3Var2.addTextChangedListener(new h00(strArr2, x84Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                y56Var2.r(frameLayout2, zdf.o(-1, 44));
                                y56Var2.k();
                            }
                            if (!ys9Var2.m.isEmpty()) {
                                y56Var2.b(2131232371, on6.M0(2131745268, null), new ct9(gt9Var2, (byte) 1), false);
                            }
                            y56Var2.q(x84Var2);
                            y56Var2.c0();
                            return;
                        }
                        return;
                    default:
                        ys9 ys9Var3 = gt9Var2.c;
                        if (!ys9Var3.j.isEmpty()) {
                            final y56 y56Var3 = new y56(ht9Var.c, ht9Var.K0, ht9Var.X1, false, true, false);
                            y56Var3.t = false;
                            y56Var3.q0 = true;
                            y56Var3.d0(0.0f, cm.M(-8.0f));
                            y56Var3.i0 = true;
                            y56Var3.p = new aq1(y56Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(ys9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    gt9 gt9Var3 = gt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i4 = ht9Var.a;
                            rvc rvcVar3 = new rvc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    gt9 gt9Var3 = gt9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ksc kscVar = (ksc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = cm.L3(lowerCase);
                                            ys9 ys9Var22 = gt9Var3.c;
                                            boolean isEmpty = ys9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ys9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || le9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) ys9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = ss9.b;
                                                    zqc M = zqc.M(ss9.class);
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
                                                String M0 = on6.M0(2131749923, null);
                                                int i6 = ns9.b;
                                                zqc M2 = zqc.M(ns9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ksc kscVar2 = (ksc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = cm.L3(lowerCase2);
                                            ys9 ys9Var32 = gt9Var3.c;
                                            boolean isEmpty2 = ys9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ys9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || le9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) ys9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ks9.b;
                                                    zqc M3 = zqc.M(ks9.class);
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
                                                String M02 = on6.M0(2131749929, null);
                                                int i9 = ns9.b;
                                                zqc M4 = zqc.M(ns9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ksc kscVar3 = (ksc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = cm.L3(lowerCase3);
                                            ys9 ys9Var4 = gt9Var3.c;
                                            boolean isEmpty3 = ys9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ys9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || le9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) ys9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = vs9.b;
                                                    zqc M5 = zqc.M(vs9.class);
                                                    M5.H = stargiftattributepattern;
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
                                                String M03 = on6.M0(2131749921, null);
                                                int i12 = ns9.b;
                                                zqc M6 = zqc.M(ns9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            wvc wvcVar3 = new wvc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y56 y56Var22 = y56Var3;
                                    gt9 gt9Var3 = gt9Var2;
                                    zqc zqcVar = (zqc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zqcVar.H).document.id;
                                            boolean contains = gt9Var3.c.l.contains(Long.valueOf(j));
                                            ys9 ys9Var22 = gt9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = ys9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ys9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ys9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ys9Var22.r();
                                            y56Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) zqcVar.H).backdrop_id;
                                            boolean contains2 = gt9Var3.c.m.contains(Integer.valueOf(i42));
                                            ys9 ys9Var32 = gt9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = ys9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ys9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ys9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ys9Var32.r();
                                            y56Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zqcVar.H).document.id;
                                            boolean contains3 = gt9Var3.c.n.contains(Long.valueOf(j3));
                                            ys9 ys9Var4 = gt9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = ys9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ys9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ys9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ys9Var4.r();
                                            y56Var22.v();
                                            return;
                                    }
                                }
                            };
                            f6c f6cVar3 = ht9Var.K0;
                            Context context4 = context;
                            x84 x84Var3 = new x84(context4, i4, 0, false, rvcVar3, wvcVar3, null, f6cVar3, (byte) 3);
                            x84Var3.k3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232768);
                            m7c.s(imageView3, j6c.z8, ht9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, zdf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lz3 lz3Var3 = new lz3(context4, ht9Var.K0);
                            lz3Var3.setTextSize(1, 16.0f);
                            lz3Var3.setInputType(573441);
                            lz3Var3.setRawInputType(573441);
                            m7c.D(lz3Var3, j6c.u6, ht9Var.K0);
                            m7c.l(lz3Var3, 30, j6c.A6, ht9Var.K0);
                            lz3Var3.setCursorSize(cm.M(19.0f));
                            lz3Var3.setCursorWidth(1.5f);
                            lz3Var3.setHint(on6.M0(2131749922, null));
                            m7c.X(lz3Var3, j6c.y8, ht9Var.K0);
                            lz3Var3.setBackground(null);
                            frameLayout3.addView(lz3Var3, zdf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lz3Var3.addTextChangedListener(new h00(strArr3, x84Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                y56Var3.r(frameLayout3, zdf.o(-1, 44));
                                y56Var3.k();
                            }
                            if (!ys9Var3.n.isEmpty()) {
                                y56Var3.b(2131232371, on6.M0(2131745268, null), new ct9(gt9Var2, (byte) 2), false);
                            }
                            y56Var3.q(x84Var3);
                            y56Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        ps9 ps9Var4 = new ps9(context, this.K0);
        this.X1 = ps9Var4;
        ps9Var4.setValue(on6.M0(2131750307, null));
        linearLayout.addView(ps9Var4, zdf.t(-2, -2, 16, 0, 0, 0, 0));
        ps9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final ht9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final gt9 gt9Var2 = gt9Var;
                ht9 ht9Var = this.b;
                switch (b) {
                    case 0:
                        ys9 ys9Var = gt9Var2.c;
                        if (!ys9Var.h.isEmpty()) {
                            final y56 y56Var = new y56(ht9Var.c, ht9Var.K0, ht9Var.V1, false, true, false);
                            y56Var.t = false;
                            y56Var.q0 = true;
                            y56Var.d0(0.0f, cm.M(-8.0f));
                            y56Var.i0 = true;
                            y56Var.p = new aq1(y56Var, (byte) 5);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(ys9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    gt9 gt9Var3 = gt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = ht9Var.a;
                            rvc rvcVar = new rvc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    gt9 gt9Var3 = gt9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ksc kscVar = (ksc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = cm.L3(lowerCase);
                                            ys9 ys9Var22 = gt9Var3.c;
                                            boolean isEmpty = ys9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ys9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || le9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) ys9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = ss9.b;
                                                    zqc M = zqc.M(ss9.class);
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
                                                String M0 = on6.M0(2131749923, null);
                                                int i6 = ns9.b;
                                                zqc M2 = zqc.M(ns9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ksc kscVar2 = (ksc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = cm.L3(lowerCase2);
                                            ys9 ys9Var32 = gt9Var3.c;
                                            boolean isEmpty2 = ys9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ys9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || le9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) ys9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ks9.b;
                                                    zqc M3 = zqc.M(ks9.class);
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
                                                String M02 = on6.M0(2131749929, null);
                                                int i9 = ns9.b;
                                                zqc M4 = zqc.M(ns9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ksc kscVar3 = (ksc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = cm.L3(lowerCase3);
                                            ys9 ys9Var4 = gt9Var3.c;
                                            boolean isEmpty3 = ys9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ys9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || le9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) ys9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = vs9.b;
                                                    zqc M5 = zqc.M(vs9.class);
                                                    M5.H = stargiftattributepattern;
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
                                                String M03 = on6.M0(2131749921, null);
                                                int i12 = ns9.b;
                                                zqc M6 = zqc.M(ns9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            wvc wvcVar = new wvc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y56 y56Var22 = y56Var;
                                    gt9 gt9Var3 = gt9Var2;
                                    zqc zqcVar = (zqc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zqcVar.H).document.id;
                                            boolean contains = gt9Var3.c.l.contains(Long.valueOf(j));
                                            ys9 ys9Var22 = gt9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = ys9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ys9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ys9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ys9Var22.r();
                                            y56Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) zqcVar.H).backdrop_id;
                                            boolean contains2 = gt9Var3.c.m.contains(Integer.valueOf(i42));
                                            ys9 ys9Var32 = gt9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = ys9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ys9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ys9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ys9Var32.r();
                                            y56Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zqcVar.H).document.id;
                                            boolean contains3 = gt9Var3.c.n.contains(Long.valueOf(j3));
                                            ys9 ys9Var4 = gt9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = ys9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ys9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ys9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ys9Var4.r();
                                            y56Var22.v();
                                            return;
                                    }
                                }
                            };
                            f6c f6cVar = ht9Var.K0;
                            Context context2 = context;
                            x84 x84Var = new x84(context2, i, 0, false, rvcVar, wvcVar, null, f6cVar, (byte) 1);
                            x84Var.k3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232768);
                            m7c.s(imageView, j6c.z8, ht9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, zdf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lz3 lz3Var = new lz3(context2, ht9Var.K0);
                            lz3Var.setTextSize(1, 16.0f);
                            lz3Var.setInputType(573441);
                            lz3Var.setRawInputType(573441);
                            m7c.D(lz3Var, j6c.u6, ht9Var.K0);
                            m7c.l(lz3Var, 30, j6c.A6, ht9Var.K0);
                            lz3Var.setCursorSize(cm.M(19.0f));
                            lz3Var.setCursorWidth(1.5f);
                            lz3Var.setHint(on6.M0(2131749922, null));
                            m7c.X(lz3Var, j6c.y8, ht9Var.K0);
                            lz3Var.setBackground(null);
                            frameLayout.addView(lz3Var, zdf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lz3Var.addTextChangedListener(new h00(strArr, x84Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                y56Var.r(frameLayout, zdf.o(-1, 44));
                                y56Var.k();
                            }
                            if (!ys9Var.l.isEmpty()) {
                                y56Var.b(2131232371, on6.M0(2131745268, null), new ct9(gt9Var2, (byte) 0), false);
                            }
                            y56Var.q(x84Var);
                            y56Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        ys9 ys9Var2 = gt9Var2.c;
                        if (!ys9Var2.i.isEmpty()) {
                            final y56 y56Var2 = new y56(ht9Var.c, ht9Var.K0, ht9Var.W1, false, true, false);
                            y56Var2.t = false;
                            y56Var2.q0 = true;
                            y56Var2.d0(0.0f, cm.M(-8.0f));
                            y56Var2.i0 = true;
                            y56Var2.p = new aq1(y56Var2, (byte) 3);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(ys9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    gt9 gt9Var3 = gt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = ht9Var.a;
                            rvc rvcVar2 = new rvc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    gt9 gt9Var3 = gt9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ksc kscVar = (ksc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = cm.L3(lowerCase);
                                            ys9 ys9Var22 = gt9Var3.c;
                                            boolean isEmpty = ys9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ys9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || le9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) ys9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = ss9.b;
                                                    zqc M = zqc.M(ss9.class);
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
                                                String M0 = on6.M0(2131749923, null);
                                                int i6 = ns9.b;
                                                zqc M2 = zqc.M(ns9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ksc kscVar2 = (ksc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = cm.L3(lowerCase2);
                                            ys9 ys9Var32 = gt9Var3.c;
                                            boolean isEmpty2 = ys9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ys9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || le9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) ys9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ks9.b;
                                                    zqc M3 = zqc.M(ks9.class);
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
                                                String M02 = on6.M0(2131749929, null);
                                                int i9 = ns9.b;
                                                zqc M4 = zqc.M(ns9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ksc kscVar3 = (ksc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = cm.L3(lowerCase3);
                                            ys9 ys9Var4 = gt9Var3.c;
                                            boolean isEmpty3 = ys9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ys9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || le9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) ys9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = vs9.b;
                                                    zqc M5 = zqc.M(vs9.class);
                                                    M5.H = stargiftattributepattern;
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
                                                String M03 = on6.M0(2131749921, null);
                                                int i12 = ns9.b;
                                                zqc M6 = zqc.M(ns9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            wvc wvcVar2 = new wvc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y56 y56Var22 = y56Var2;
                                    gt9 gt9Var3 = gt9Var2;
                                    zqc zqcVar = (zqc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zqcVar.H).document.id;
                                            boolean contains = gt9Var3.c.l.contains(Long.valueOf(j));
                                            ys9 ys9Var22 = gt9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = ys9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ys9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ys9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ys9Var22.r();
                                            y56Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) zqcVar.H).backdrop_id;
                                            boolean contains2 = gt9Var3.c.m.contains(Integer.valueOf(i42));
                                            ys9 ys9Var32 = gt9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = ys9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ys9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ys9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ys9Var32.r();
                                            y56Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zqcVar.H).document.id;
                                            boolean contains3 = gt9Var3.c.n.contains(Long.valueOf(j3));
                                            ys9 ys9Var4 = gt9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = ys9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ys9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ys9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ys9Var4.r();
                                            y56Var22.v();
                                            return;
                                    }
                                }
                            };
                            f6c f6cVar2 = ht9Var.K0;
                            Context context3 = context;
                            x84 x84Var2 = new x84(context3, i3, 0, false, rvcVar2, wvcVar2, null, f6cVar2, (byte) 2);
                            x84Var2.k3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232768);
                            m7c.s(imageView2, j6c.z8, ht9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, zdf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lz3 lz3Var2 = new lz3(context3, ht9Var.K0);
                            lz3Var2.setTextSize(1, 16.0f);
                            lz3Var2.setInputType(573441);
                            lz3Var2.setRawInputType(573441);
                            m7c.D(lz3Var2, j6c.u6, ht9Var.K0);
                            m7c.l(lz3Var2, 30, j6c.A6, ht9Var.K0);
                            lz3Var2.setCursorSize(cm.M(19.0f));
                            lz3Var2.setCursorWidth(1.5f);
                            lz3Var2.setHint(on6.M0(2131749922, null));
                            m7c.X(lz3Var2, j6c.y8, ht9Var.K0);
                            lz3Var2.setBackground(null);
                            frameLayout2.addView(lz3Var2, zdf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lz3Var2.addTextChangedListener(new h00(strArr2, x84Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                y56Var2.r(frameLayout2, zdf.o(-1, 44));
                                y56Var2.k();
                            }
                            if (!ys9Var2.m.isEmpty()) {
                                y56Var2.b(2131232371, on6.M0(2131745268, null), new ct9(gt9Var2, (byte) 1), false);
                            }
                            y56Var2.q(x84Var2);
                            y56Var2.c0();
                            return;
                        }
                        return;
                    default:
                        ys9 ys9Var3 = gt9Var2.c;
                        if (!ys9Var3.j.isEmpty()) {
                            final y56 y56Var3 = new y56(ht9Var.c, ht9Var.K0, ht9Var.X1, false, true, false);
                            y56Var3.t = false;
                            y56Var3.q0 = true;
                            y56Var3.d0(0.0f, cm.M(-8.0f));
                            y56Var3.i0 = true;
                            y56Var3.p = new aq1(y56Var3, (byte) 4);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(ys9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    gt9 gt9Var3 = gt9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) gt9Var3.c.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) gt9Var3.c.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) gt9Var3.c.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i4 = ht9Var.a;
                            rvc rvcVar3 = new rvc() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    gt9 gt9Var3 = gt9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            ksc kscVar = (ksc) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String L3 = cm.L3(lowerCase);
                                            ys9 ys9Var22 = gt9Var3.c;
                                            boolean isEmpty = ys9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ys9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(L3) || le9.t(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(L3))) {
                                                    Integer num = (Integer) ys9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = ss9.b;
                                                    zqc M = zqc.M(ss9.class);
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
                                                String M0 = on6.M0(2131749923, null);
                                                int i6 = ns9.b;
                                                zqc M2 = zqc.M(ns9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            ksc kscVar2 = (ksc) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String L32 = cm.L3(lowerCase2);
                                            ys9 ys9Var32 = gt9Var3.c;
                                            boolean isEmpty2 = ys9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ys9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(L32) || le9.t(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(L32))) {
                                                    Integer num2 = (Integer) ys9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ks9.b;
                                                    zqc M3 = zqc.M(ks9.class);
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
                                                String M02 = on6.M0(2131749929, null);
                                                int i9 = ns9.b;
                                                zqc M4 = zqc.M(ns9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            ksc kscVar3 = (ksc) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String L33 = cm.L3(lowerCase3);
                                            ys9 ys9Var4 = gt9Var3.c;
                                            boolean isEmpty3 = ys9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ys9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(L33) || le9.t(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(L33))) {
                                                    Integer num3 = (Integer) ys9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = vs9.b;
                                                    zqc M5 = zqc.M(vs9.class);
                                                    M5.H = stargiftattributepattern;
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
                                                String M03 = on6.M0(2131749921, null);
                                                int i12 = ns9.b;
                                                zqc M6 = zqc.M(ns9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            wvc wvcVar3 = new wvc() {
                                @Override
                                public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y56 y56Var22 = y56Var3;
                                    gt9 gt9Var3 = gt9Var2;
                                    zqc zqcVar = (zqc) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) zqcVar.H).document.id;
                                            boolean contains = gt9Var3.c.l.contains(Long.valueOf(j));
                                            ys9 ys9Var22 = gt9Var3.c;
                                            if (!contains) {
                                                HashSet hashSet = ys9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ys9Var22.h;
                                                    int size = arrayList22.size();
                                                    while (i32 < size) {
                                                        Object obj3 = arrayList22.get(i32);
                                                        i32++;
                                                        long j2 = ((TL_stars.starGiftAttributeModel) obj3).document.id;
                                                        if (j2 != j) {
                                                            hashSet.add(Long.valueOf(j2));
                                                        }
                                                    }
                                                } else {
                                                    hashSet.add(Long.valueOf(j));
                                                }
                                            } else {
                                                ys9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ys9Var22.r();
                                            y56Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) zqcVar.H).backdrop_id;
                                            boolean contains2 = gt9Var3.c.m.contains(Integer.valueOf(i42));
                                            ys9 ys9Var32 = gt9Var3.c;
                                            if (!contains2) {
                                                HashSet hashSet2 = ys9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ys9Var32.i;
                                                    int size2 = arrayList32.size();
                                                    while (i32 < size2) {
                                                        Object obj4 = arrayList32.get(i32);
                                                        i32++;
                                                        int i5 = ((TL_stars.starGiftAttributeBackdrop) obj4).backdrop_id;
                                                        if (i5 != i42) {
                                                            hashSet2.add(Integer.valueOf(i5));
                                                        }
                                                    }
                                                } else {
                                                    hashSet2.add(Integer.valueOf(i42));
                                                }
                                            } else {
                                                ys9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ys9Var32.r();
                                            y56Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) zqcVar.H).document.id;
                                            boolean contains3 = gt9Var3.c.n.contains(Long.valueOf(j3));
                                            ys9 ys9Var4 = gt9Var3.c;
                                            if (!contains3) {
                                                HashSet hashSet3 = ys9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ys9Var4.j;
                                                    int size3 = arrayList4.size();
                                                    while (i32 < size3) {
                                                        Object obj5 = arrayList4.get(i32);
                                                        i32++;
                                                        long j4 = ((TL_stars.starGiftAttributePattern) obj5).document.id;
                                                        if (j4 != j3) {
                                                            hashSet3.add(Long.valueOf(j4));
                                                        }
                                                    }
                                                } else {
                                                    hashSet3.add(Long.valueOf(j3));
                                                }
                                            } else {
                                                ys9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ys9Var4.r();
                                            y56Var22.v();
                                            return;
                                    }
                                }
                            };
                            f6c f6cVar3 = ht9Var.K0;
                            Context context4 = context;
                            x84 x84Var3 = new x84(context4, i4, 0, false, rvcVar3, wvcVar3, null, f6cVar3, (byte) 3);
                            x84Var3.k3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232768);
                            m7c.s(imageView3, j6c.z8, ht9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, zdf.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            lz3 lz3Var3 = new lz3(context4, ht9Var.K0);
                            lz3Var3.setTextSize(1, 16.0f);
                            lz3Var3.setInputType(573441);
                            lz3Var3.setRawInputType(573441);
                            m7c.D(lz3Var3, j6c.u6, ht9Var.K0);
                            m7c.l(lz3Var3, 30, j6c.A6, ht9Var.K0);
                            lz3Var3.setCursorSize(cm.M(19.0f));
                            lz3Var3.setCursorWidth(1.5f);
                            lz3Var3.setHint(on6.M0(2131749922, null));
                            m7c.X(lz3Var3, j6c.y8, ht9Var.K0);
                            lz3Var3.setBackground(null);
                            frameLayout3.addView(lz3Var3, zdf.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            lz3Var3.addTextChangedListener(new h00(strArr3, x84Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                y56Var3.r(frameLayout3, zdf.o(-1, 44));
                                y56Var3.k();
                            }
                            if (!ys9Var3.n.isEmpty()) {
                                y56Var3.b(2131232371, on6.M0(2131745268, null), new ct9(gt9Var2, (byte) 2), false);
                            }
                            y56Var3.q(x84Var3);
                            y56Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        tg5 tg5Var = new tg5(3);
        tg5Var.O = new ws0(this, (byte) 15);
        this.m1.setLayoutManager(tg5Var);
        this.m1.setOnItemClickListener(new kk8(this, gt9Var, (byte) 23));
        this.m1.setPadding(cm.M(8.0f) + this.v0, 0, cm.M(8.0f) + this.v0, 0);
        this.m1.setOnScrollListener(new xu7(this, (byte) 15));
        pg3 pg3Var = new pg3();
        pg3Var.m = false;
        pg3Var.C = false;
        pg3Var.o(i83.h);
        pg3Var.n(350L);
        this.m1.setItemAnimator(pg3Var);
        this.m1.setItemSelectorColorProvider(new ce8((byte) 29));
        yab yabVar = new yab(context);
        this.Y1 = yabVar;
        int M = cm.M(20.0f);
        int M2 = cm.M(9.0f);
        yabVar.h = M;
        yabVar.n = M2;
        yabVar.setRoundRadius(cm.M(22.0f));
        yabVar.setFullRect(true);
        cm.n2(new nx9(yabVar, (byte) 9), 12.0f, 12, new ArrayList());
        yabVar.setPivotY(0.0f);
        this.c.addView(yabVar, zdf.e(-1, -2, 55));
        this.g2.O(false);
        gt9Var.d = new dt9(this, (byte) 1);
    }

    @Override
    public final an9 B0(bn9 bn9Var) {
        zb zbVar = new zb(this, bn9Var, getContext(), this.a, new zx8(this, (byte) 11), this.K0, (byte) 3);
        this.g2 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence E0() {
        String str = this.R1;
        if (str != null) {
            return str;
        }
        return on6.M0(2131749681, null);
    }

    @Override
    public final void J0(float f) {
        float y = this.b.getY() + f;
        yab yabVar = this.Y1;
        float measuredHeight = y - yabVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + cm.M(8.0f)) / yabVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / cm.O(128.0f))));
        }
        yabVar.setScaleX(l);
        yabVar.setScaleY(l);
        yabVar.setAlpha(cm.A1(l, 0.5f, 1.0f));
        yabVar.setTranslationY(measuredHeight);
    }

    public final void T0() {
        int U;
        zqc G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            bn9 bn9Var = this.m1;
            if (i >= bn9Var.getChildCount()) {
                break;
            }
            View childAt = bn9Var.getChildAt(i);
            if ((childAt instanceof js4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.g2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        gt9 gt9Var = this.S1;
        if (z) {
            gt9Var.b.a();
        }
        if (z2) {
            gt9Var.c.q(false);
        }
    }
}
