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
public final class tu9 extends e11 {
    public static final int i2 = 0;
    public final String R1;
    public final su9 S1;
    public final HorizontalScrollView T1;
    public final zt9 U1;
    public final zt9 V1;
    public final zt9 W1;
    public final zt9 X1;
    public final ocb Y1;
    public boolean Z1;
    public uab a2;
    public mab b2;
    public z92 c2;
    public ar1 d2;
    public final HashSet e2;
    public boolean f2;
    public zb g2;
    public boolean h2;

    public tu9(final Context context, String str, final su9 su9Var) {
        super(2, (krd) null, context, false);
        this.e2 = new HashSet();
        this.D1 = an.M(12.0f);
        D();
        this.R1 = str;
        this.S1 = su9Var;
        this.n1.setTitle(F0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(an.M(11.0f), an.M(6.0f), an.M(11.0f), an.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.T1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        zt9 zt9Var = new zt9(context, this.K0);
        this.U1 = zt9Var;
        zt9Var.setSorting(su9Var.d.r);
        linearLayout.addView(zt9Var, tzg.t(-2, -2, 16, 0, 0, 6, 0));
        zt9Var.setOnClickListener(new n69(this, su9Var, (byte) 7));
        zt9 zt9Var2 = new zt9(context, this.K0);
        this.V1 = zt9Var2;
        zt9Var2.setValue(qo6.M0(2131750267, null));
        linearLayout.addView(zt9Var2, tzg.t(-2, -2, 16, 0, 0, 6, 0));
        zt9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final tu9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final su9 su9Var2 = su9Var;
                tu9 tu9Var = this.b;
                switch (b) {
                    case 0:
                        ju9 ju9Var = su9Var2.d;
                        if (!ju9Var.h.isEmpty()) {
                            final y66 y66Var = new y66(tu9Var.c, tu9Var.K0, tu9Var.V1, false, true, false);
                            y66Var.t = false;
                            y66Var.q0 = true;
                            y66Var.d0(0.0f, an.M(-8.0f));
                            y66Var.i0 = true;
                            y66Var.p = new sq1(y66Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(ju9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    su9 su9Var3 = su9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = tu9Var.a;
                            jhe jheVar = new jhe() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i3;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList2 = arrayList;
                                    su9 su9Var3 = su9Var2;
                                    String[] strArr2 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            wde wdeVar = (wde) obj2;
                                            String lowerCase = strArr2[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            ju9 ju9Var2 = su9Var3.d;
                                            boolean isEmpty = ju9Var2.l.isEmpty();
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj3 = arrayList2.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ju9Var2.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || de9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) ju9Var2.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = cu9.b;
                                                    lce M = lce.M(cu9.class);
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
                                                String M0 = qo6.M0(2131749876, null);
                                                int i6 = xt9.b;
                                                lce M2 = lce.M(xt9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            wde wdeVar2 = (wde) obj2;
                                            String lowerCase2 = strArr2[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            ju9 ju9Var3 = su9Var3.d;
                                            boolean isEmpty2 = ju9Var3.m.isEmpty();
                                            int size2 = arrayList2.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList2.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ju9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || de9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) ju9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ut9.b;
                                                    lce M3 = lce.M(ut9.class);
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
                                                String M02 = qo6.M0(2131749882, null);
                                                int i9 = xt9.b;
                                                lce M4 = lce.M(xt9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            wde wdeVar3 = (wde) obj2;
                                            String lowerCase3 = strArr2[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            ju9 ju9Var4 = su9Var3.d;
                                            boolean isEmpty3 = ju9Var4.n.isEmpty();
                                            int size3 = arrayList2.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList2.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ju9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || de9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) ju9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i3 = z4;
                                                    } else {
                                                        i3 = num3.intValue();
                                                    }
                                                    int i11 = fu9.b;
                                                    lce M5 = lce.M(fu9.class);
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
                                                String M03 = qo6.M0(2131749874, null);
                                                int i12 = xt9.b;
                                                lce M6 = lce.M(xt9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            ohe oheVar = new ohe() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i3 = 0;
                                    y66 y66Var2 = y66Var;
                                    su9 su9Var3 = su9Var2;
                                    lce lceVar = (lce) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) lceVar.H).document.id;
                                            boolean contains = su9Var3.d.l.contains(Long.valueOf(j));
                                            ju9 ju9Var2 = su9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ju9Var2.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList2 = ju9Var2.h;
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
                                                ju9Var2.l.remove(Long.valueOf(j));
                                            }
                                            ju9Var2.r();
                                            y66Var2.v();
                                            return;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) lceVar.H).backdrop_id;
                                            boolean contains2 = su9Var3.d.m.contains(Integer.valueOf(i4));
                                            ju9 ju9Var3 = su9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ju9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = ju9Var3.i;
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
                                                ju9Var3.m.remove(Integer.valueOf(i4));
                                            }
                                            ju9Var3.r();
                                            y66Var2.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) lceVar.H).document.id;
                                            boolean contains3 = su9Var3.d.n.contains(Long.valueOf(j3));
                                            ju9 ju9Var4 = su9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ju9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ju9Var4.j;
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
                                                ju9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ju9Var4.r();
                                            y66Var2.v();
                                            return;
                                    }
                                }
                            };
                            krd krdVar = tu9Var.K0;
                            Context context2 = context;
                            y94 y94Var = new y94(context2, i, 0, false, jheVar, oheVar, null, krdVar, (byte) 1);
                            y94Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            qsd.s(imageView, ord.z8, tu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, tzg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            o04 o04Var = new o04(context2, tu9Var.K0);
                            o04Var.setTextSize(1, 16.0f);
                            o04Var.setInputType(573441);
                            o04Var.setRawInputType(573441);
                            qsd.D(o04Var, ord.u6, tu9Var.K0);
                            qsd.l(o04Var, 30, ord.A6, tu9Var.K0);
                            o04Var.setCursorSize(an.M(19.0f));
                            o04Var.setCursorWidth(1.5f);
                            o04Var.setHint(qo6.M0(2131749875, null));
                            qsd.X(o04Var, ord.y8, tu9Var.K0);
                            o04Var.setBackground(null);
                            frameLayout.addView(o04Var, tzg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            o04Var.addTextChangedListener(new f10(strArr, y94Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                y66Var.r(frameLayout, tzg.o(-1, 44));
                                y66Var.k();
                            }
                            if (!ju9Var.l.isEmpty()) {
                                y66Var.b(2131232372, qo6.M0(2131745226, null), new nu9(su9Var2, (byte) 0), false);
                            }
                            y66Var.q(y94Var);
                            y66Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        ju9 ju9Var2 = su9Var2.d;
                        if (!ju9Var2.i.isEmpty()) {
                            final y66 y66Var2 = new y66(tu9Var.c, tu9Var.K0, tu9Var.W1, false, true, false);
                            y66Var2.t = false;
                            y66Var2.q0 = true;
                            y66Var2.d0(0.0f, an.M(-8.0f));
                            y66Var2.i0 = true;
                            y66Var2.p = new sq1(y66Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(ju9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    su9 su9Var3 = su9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = tu9Var.a;
                            jhe jheVar2 = new jhe() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    su9 su9Var3 = su9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList3 = (ArrayList) obj;
                                            wde wdeVar = (wde) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            ju9 ju9Var22 = su9Var3.d;
                                            boolean isEmpty = ju9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj3 = arrayList22.get(i4);
                                                i4++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ju9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || de9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) ju9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = cu9.b;
                                                    lce M = lce.M(cu9.class);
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
                                                String M0 = qo6.M0(2131749876, null);
                                                int i6 = xt9.b;
                                                lce M2 = lce.M(xt9.class);
                                                M2.m = M0;
                                                arrayList3.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            wde wdeVar2 = (wde) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            ju9 ju9Var3 = su9Var3.d;
                                            boolean isEmpty2 = ju9Var3.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ju9Var3.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || de9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) ju9Var3.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ut9.b;
                                                    lce M3 = lce.M(ut9.class);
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
                                                String M02 = qo6.M0(2131749882, null);
                                                int i9 = xt9.b;
                                                lce M4 = lce.M(xt9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            wde wdeVar3 = (wde) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            ju9 ju9Var4 = su9Var3.d;
                                            boolean isEmpty3 = ju9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ju9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || de9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) ju9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = fu9.b;
                                                    lce M5 = lce.M(fu9.class);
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
                                                String M03 = qo6.M0(2131749874, null);
                                                int i12 = xt9.b;
                                                lce M6 = lce.M(xt9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            ohe oheVar2 = new ohe() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y66 y66Var22 = y66Var2;
                                    su9 su9Var3 = su9Var2;
                                    lce lceVar = (lce) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) lceVar.H).document.id;
                                            boolean contains = su9Var3.d.l.contains(Long.valueOf(j));
                                            ju9 ju9Var22 = su9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ju9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ju9Var22.h;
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
                                                ju9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ju9Var22.r();
                                            y66Var22.v();
                                            return;
                                        case 1:
                                            int i4 = ((TL_stars.starGiftAttributeBackdrop) lceVar.H).backdrop_id;
                                            boolean contains2 = su9Var3.d.m.contains(Integer.valueOf(i4));
                                            ju9 ju9Var3 = su9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ju9Var3.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList3 = ju9Var3.i;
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
                                                ju9Var3.m.remove(Integer.valueOf(i4));
                                            }
                                            ju9Var3.r();
                                            y66Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) lceVar.H).document.id;
                                            boolean contains3 = su9Var3.d.n.contains(Long.valueOf(j3));
                                            ju9 ju9Var4 = su9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ju9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ju9Var4.j;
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
                                                ju9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ju9Var4.r();
                                            y66Var22.v();
                                            return;
                                    }
                                }
                            };
                            krd krdVar2 = tu9Var.K0;
                            Context context3 = context;
                            y94 y94Var2 = new y94(context3, i3, 0, false, jheVar2, oheVar2, null, krdVar2, (byte) 2);
                            y94Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            qsd.s(imageView2, ord.z8, tu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, tzg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            o04 o04Var2 = new o04(context3, tu9Var.K0);
                            o04Var2.setTextSize(1, 16.0f);
                            o04Var2.setInputType(573441);
                            o04Var2.setRawInputType(573441);
                            qsd.D(o04Var2, ord.u6, tu9Var.K0);
                            qsd.l(o04Var2, 30, ord.A6, tu9Var.K0);
                            o04Var2.setCursorSize(an.M(19.0f));
                            o04Var2.setCursorWidth(1.5f);
                            o04Var2.setHint(qo6.M0(2131749875, null));
                            qsd.X(o04Var2, ord.y8, tu9Var.K0);
                            o04Var2.setBackground(null);
                            frameLayout2.addView(o04Var2, tzg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            o04Var2.addTextChangedListener(new f10(strArr2, y94Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                y66Var2.r(frameLayout2, tzg.o(-1, 44));
                                y66Var2.k();
                            }
                            if (!ju9Var2.m.isEmpty()) {
                                y66Var2.b(2131232372, qo6.M0(2131745226, null), new nu9(su9Var2, (byte) 1), false);
                            }
                            y66Var2.q(y94Var2);
                            y66Var2.c0();
                            return;
                        }
                        return;
                    default:
                        ju9 ju9Var3 = su9Var2.d;
                        if (!ju9Var3.j.isEmpty()) {
                            final y66 y66Var3 = new y66(tu9Var.c, tu9Var.K0, tu9Var.X1, false, true, false);
                            y66Var3.t = false;
                            y66Var3.q0 = true;
                            y66Var3.d0(0.0f, an.M(-8.0f));
                            y66Var3.i0 = true;
                            y66Var3.p = new sq1(y66Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(ju9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    su9 su9Var3 = su9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i4 = tu9Var.a;
                            jhe jheVar3 = new jhe() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    su9 su9Var3 = su9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            wde wdeVar = (wde) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            ju9 ju9Var22 = su9Var3.d;
                                            boolean isEmpty = ju9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ju9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || de9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) ju9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = cu9.b;
                                                    lce M = lce.M(cu9.class);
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
                                                String M0 = qo6.M0(2131749876, null);
                                                int i6 = xt9.b;
                                                lce M2 = lce.M(xt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            wde wdeVar2 = (wde) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            ju9 ju9Var32 = su9Var3.d;
                                            boolean isEmpty2 = ju9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ju9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || de9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) ju9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ut9.b;
                                                    lce M3 = lce.M(ut9.class);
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
                                                String M02 = qo6.M0(2131749882, null);
                                                int i9 = xt9.b;
                                                lce M4 = lce.M(xt9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            wde wdeVar3 = (wde) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            ju9 ju9Var4 = su9Var3.d;
                                            boolean isEmpty3 = ju9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ju9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || de9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) ju9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = fu9.b;
                                                    lce M5 = lce.M(fu9.class);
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
                                                String M03 = qo6.M0(2131749874, null);
                                                int i12 = xt9.b;
                                                lce M6 = lce.M(xt9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            ohe oheVar3 = new ohe() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y66 y66Var22 = y66Var3;
                                    su9 su9Var3 = su9Var2;
                                    lce lceVar = (lce) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) lceVar.H).document.id;
                                            boolean contains = su9Var3.d.l.contains(Long.valueOf(j));
                                            ju9 ju9Var22 = su9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ju9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ju9Var22.h;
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
                                                ju9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ju9Var22.r();
                                            y66Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) lceVar.H).backdrop_id;
                                            boolean contains2 = su9Var3.d.m.contains(Integer.valueOf(i42));
                                            ju9 ju9Var32 = su9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ju9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ju9Var32.i;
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
                                                ju9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ju9Var32.r();
                                            y66Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) lceVar.H).document.id;
                                            boolean contains3 = su9Var3.d.n.contains(Long.valueOf(j3));
                                            ju9 ju9Var4 = su9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ju9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ju9Var4.j;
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
                                                ju9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ju9Var4.r();
                                            y66Var22.v();
                                            return;
                                    }
                                }
                            };
                            krd krdVar3 = tu9Var.K0;
                            Context context4 = context;
                            y94 y94Var3 = new y94(context4, i4, 0, false, jheVar3, oheVar3, null, krdVar3, (byte) 3);
                            y94Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            qsd.s(imageView3, ord.z8, tu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, tzg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            o04 o04Var3 = new o04(context4, tu9Var.K0);
                            o04Var3.setTextSize(1, 16.0f);
                            o04Var3.setInputType(573441);
                            o04Var3.setRawInputType(573441);
                            qsd.D(o04Var3, ord.u6, tu9Var.K0);
                            qsd.l(o04Var3, 30, ord.A6, tu9Var.K0);
                            o04Var3.setCursorSize(an.M(19.0f));
                            o04Var3.setCursorWidth(1.5f);
                            o04Var3.setHint(qo6.M0(2131749875, null));
                            qsd.X(o04Var3, ord.y8, tu9Var.K0);
                            o04Var3.setBackground(null);
                            frameLayout3.addView(o04Var3, tzg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            o04Var3.addTextChangedListener(new f10(strArr3, y94Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                y66Var3.r(frameLayout3, tzg.o(-1, 44));
                                y66Var3.k();
                            }
                            if (!ju9Var3.n.isEmpty()) {
                                y66Var3.b(2131232372, qo6.M0(2131745226, null), new nu9(su9Var2, (byte) 2), false);
                            }
                            y66Var3.q(y94Var3);
                            y66Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        zt9 zt9Var3 = new zt9(context, this.K0);
        this.W1 = zt9Var3;
        zt9Var3.setValue(qo6.M0(2131750268, null));
        linearLayout.addView(zt9Var3, tzg.t(-2, -2, 16, 0, 0, 6, 0));
        zt9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final tu9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final su9 su9Var2 = su9Var;
                tu9 tu9Var = this.b;
                switch (b) {
                    case 0:
                        ju9 ju9Var = su9Var2.d;
                        if (!ju9Var.h.isEmpty()) {
                            final y66 y66Var = new y66(tu9Var.c, tu9Var.K0, tu9Var.V1, false, true, false);
                            y66Var.t = false;
                            y66Var.q0 = true;
                            y66Var.d0(0.0f, an.M(-8.0f));
                            y66Var.i0 = true;
                            y66Var.p = new sq1(y66Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(ju9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    su9 su9Var3 = su9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = tu9Var.a;
                            jhe jheVar = new jhe() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    su9 su9Var3 = su9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            wde wdeVar = (wde) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            ju9 ju9Var22 = su9Var3.d;
                                            boolean isEmpty = ju9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ju9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || de9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) ju9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = cu9.b;
                                                    lce M = lce.M(cu9.class);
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
                                                String M0 = qo6.M0(2131749876, null);
                                                int i6 = xt9.b;
                                                lce M2 = lce.M(xt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            wde wdeVar2 = (wde) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            ju9 ju9Var32 = su9Var3.d;
                                            boolean isEmpty2 = ju9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ju9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || de9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) ju9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ut9.b;
                                                    lce M3 = lce.M(ut9.class);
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
                                                String M02 = qo6.M0(2131749882, null);
                                                int i9 = xt9.b;
                                                lce M4 = lce.M(xt9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            wde wdeVar3 = (wde) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            ju9 ju9Var4 = su9Var3.d;
                                            boolean isEmpty3 = ju9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ju9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || de9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) ju9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = fu9.b;
                                                    lce M5 = lce.M(fu9.class);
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
                                                String M03 = qo6.M0(2131749874, null);
                                                int i12 = xt9.b;
                                                lce M6 = lce.M(xt9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            ohe oheVar = new ohe() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y66 y66Var22 = y66Var;
                                    su9 su9Var3 = su9Var2;
                                    lce lceVar = (lce) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) lceVar.H).document.id;
                                            boolean contains = su9Var3.d.l.contains(Long.valueOf(j));
                                            ju9 ju9Var22 = su9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ju9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ju9Var22.h;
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
                                                ju9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ju9Var22.r();
                                            y66Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) lceVar.H).backdrop_id;
                                            boolean contains2 = su9Var3.d.m.contains(Integer.valueOf(i42));
                                            ju9 ju9Var32 = su9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ju9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ju9Var32.i;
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
                                                ju9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ju9Var32.r();
                                            y66Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) lceVar.H).document.id;
                                            boolean contains3 = su9Var3.d.n.contains(Long.valueOf(j3));
                                            ju9 ju9Var4 = su9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ju9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ju9Var4.j;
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
                                                ju9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ju9Var4.r();
                                            y66Var22.v();
                                            return;
                                    }
                                }
                            };
                            krd krdVar = tu9Var.K0;
                            Context context2 = context;
                            y94 y94Var = new y94(context2, i, 0, false, jheVar, oheVar, null, krdVar, (byte) 1);
                            y94Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            qsd.s(imageView, ord.z8, tu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, tzg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            o04 o04Var = new o04(context2, tu9Var.K0);
                            o04Var.setTextSize(1, 16.0f);
                            o04Var.setInputType(573441);
                            o04Var.setRawInputType(573441);
                            qsd.D(o04Var, ord.u6, tu9Var.K0);
                            qsd.l(o04Var, 30, ord.A6, tu9Var.K0);
                            o04Var.setCursorSize(an.M(19.0f));
                            o04Var.setCursorWidth(1.5f);
                            o04Var.setHint(qo6.M0(2131749875, null));
                            qsd.X(o04Var, ord.y8, tu9Var.K0);
                            o04Var.setBackground(null);
                            frameLayout.addView(o04Var, tzg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            o04Var.addTextChangedListener(new f10(strArr, y94Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                y66Var.r(frameLayout, tzg.o(-1, 44));
                                y66Var.k();
                            }
                            if (!ju9Var.l.isEmpty()) {
                                y66Var.b(2131232372, qo6.M0(2131745226, null), new nu9(su9Var2, (byte) 0), false);
                            }
                            y66Var.q(y94Var);
                            y66Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        ju9 ju9Var2 = su9Var2.d;
                        if (!ju9Var2.i.isEmpty()) {
                            final y66 y66Var2 = new y66(tu9Var.c, tu9Var.K0, tu9Var.W1, false, true, false);
                            y66Var2.t = false;
                            y66Var2.q0 = true;
                            y66Var2.d0(0.0f, an.M(-8.0f));
                            y66Var2.i0 = true;
                            y66Var2.p = new sq1(y66Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(ju9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    su9 su9Var3 = su9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = tu9Var.a;
                            jhe jheVar2 = new jhe() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    su9 su9Var3 = su9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            wde wdeVar = (wde) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            ju9 ju9Var22 = su9Var3.d;
                                            boolean isEmpty = ju9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ju9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || de9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) ju9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = cu9.b;
                                                    lce M = lce.M(cu9.class);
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
                                                String M0 = qo6.M0(2131749876, null);
                                                int i6 = xt9.b;
                                                lce M2 = lce.M(xt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            wde wdeVar2 = (wde) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            ju9 ju9Var32 = su9Var3.d;
                                            boolean isEmpty2 = ju9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ju9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || de9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) ju9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ut9.b;
                                                    lce M3 = lce.M(ut9.class);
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
                                                String M02 = qo6.M0(2131749882, null);
                                                int i9 = xt9.b;
                                                lce M4 = lce.M(xt9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            wde wdeVar3 = (wde) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            ju9 ju9Var4 = su9Var3.d;
                                            boolean isEmpty3 = ju9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ju9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || de9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) ju9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = fu9.b;
                                                    lce M5 = lce.M(fu9.class);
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
                                                String M03 = qo6.M0(2131749874, null);
                                                int i12 = xt9.b;
                                                lce M6 = lce.M(xt9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            ohe oheVar2 = new ohe() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y66 y66Var22 = y66Var2;
                                    su9 su9Var3 = su9Var2;
                                    lce lceVar = (lce) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) lceVar.H).document.id;
                                            boolean contains = su9Var3.d.l.contains(Long.valueOf(j));
                                            ju9 ju9Var22 = su9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ju9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ju9Var22.h;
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
                                                ju9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ju9Var22.r();
                                            y66Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) lceVar.H).backdrop_id;
                                            boolean contains2 = su9Var3.d.m.contains(Integer.valueOf(i42));
                                            ju9 ju9Var32 = su9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ju9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ju9Var32.i;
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
                                                ju9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ju9Var32.r();
                                            y66Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) lceVar.H).document.id;
                                            boolean contains3 = su9Var3.d.n.contains(Long.valueOf(j3));
                                            ju9 ju9Var4 = su9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ju9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ju9Var4.j;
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
                                                ju9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ju9Var4.r();
                                            y66Var22.v();
                                            return;
                                    }
                                }
                            };
                            krd krdVar2 = tu9Var.K0;
                            Context context3 = context;
                            y94 y94Var2 = new y94(context3, i3, 0, false, jheVar2, oheVar2, null, krdVar2, (byte) 2);
                            y94Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            qsd.s(imageView2, ord.z8, tu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, tzg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            o04 o04Var2 = new o04(context3, tu9Var.K0);
                            o04Var2.setTextSize(1, 16.0f);
                            o04Var2.setInputType(573441);
                            o04Var2.setRawInputType(573441);
                            qsd.D(o04Var2, ord.u6, tu9Var.K0);
                            qsd.l(o04Var2, 30, ord.A6, tu9Var.K0);
                            o04Var2.setCursorSize(an.M(19.0f));
                            o04Var2.setCursorWidth(1.5f);
                            o04Var2.setHint(qo6.M0(2131749875, null));
                            qsd.X(o04Var2, ord.y8, tu9Var.K0);
                            o04Var2.setBackground(null);
                            frameLayout2.addView(o04Var2, tzg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            o04Var2.addTextChangedListener(new f10(strArr2, y94Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                y66Var2.r(frameLayout2, tzg.o(-1, 44));
                                y66Var2.k();
                            }
                            if (!ju9Var2.m.isEmpty()) {
                                y66Var2.b(2131232372, qo6.M0(2131745226, null), new nu9(su9Var2, (byte) 1), false);
                            }
                            y66Var2.q(y94Var2);
                            y66Var2.c0();
                            return;
                        }
                        return;
                    default:
                        ju9 ju9Var3 = su9Var2.d;
                        if (!ju9Var3.j.isEmpty()) {
                            final y66 y66Var3 = new y66(tu9Var.c, tu9Var.K0, tu9Var.X1, false, true, false);
                            y66Var3.t = false;
                            y66Var3.q0 = true;
                            y66Var3.d0(0.0f, an.M(-8.0f));
                            y66Var3.i0 = true;
                            y66Var3.p = new sq1(y66Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(ju9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    su9 su9Var3 = su9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i4 = tu9Var.a;
                            jhe jheVar3 = new jhe() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    su9 su9Var3 = su9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            wde wdeVar = (wde) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            ju9 ju9Var22 = su9Var3.d;
                                            boolean isEmpty = ju9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ju9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || de9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) ju9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = cu9.b;
                                                    lce M = lce.M(cu9.class);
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
                                                String M0 = qo6.M0(2131749876, null);
                                                int i6 = xt9.b;
                                                lce M2 = lce.M(xt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            wde wdeVar2 = (wde) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            ju9 ju9Var32 = su9Var3.d;
                                            boolean isEmpty2 = ju9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ju9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || de9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) ju9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ut9.b;
                                                    lce M3 = lce.M(ut9.class);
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
                                                String M02 = qo6.M0(2131749882, null);
                                                int i9 = xt9.b;
                                                lce M4 = lce.M(xt9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            wde wdeVar3 = (wde) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            ju9 ju9Var4 = su9Var3.d;
                                            boolean isEmpty3 = ju9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ju9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || de9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) ju9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = fu9.b;
                                                    lce M5 = lce.M(fu9.class);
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
                                                String M03 = qo6.M0(2131749874, null);
                                                int i12 = xt9.b;
                                                lce M6 = lce.M(xt9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            ohe oheVar3 = new ohe() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y66 y66Var22 = y66Var3;
                                    su9 su9Var3 = su9Var2;
                                    lce lceVar = (lce) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) lceVar.H).document.id;
                                            boolean contains = su9Var3.d.l.contains(Long.valueOf(j));
                                            ju9 ju9Var22 = su9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ju9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ju9Var22.h;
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
                                                ju9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ju9Var22.r();
                                            y66Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) lceVar.H).backdrop_id;
                                            boolean contains2 = su9Var3.d.m.contains(Integer.valueOf(i42));
                                            ju9 ju9Var32 = su9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ju9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ju9Var32.i;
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
                                                ju9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ju9Var32.r();
                                            y66Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) lceVar.H).document.id;
                                            boolean contains3 = su9Var3.d.n.contains(Long.valueOf(j3));
                                            ju9 ju9Var4 = su9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ju9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ju9Var4.j;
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
                                                ju9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ju9Var4.r();
                                            y66Var22.v();
                                            return;
                                    }
                                }
                            };
                            krd krdVar3 = tu9Var.K0;
                            Context context4 = context;
                            y94 y94Var3 = new y94(context4, i4, 0, false, jheVar3, oheVar3, null, krdVar3, (byte) 3);
                            y94Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            qsd.s(imageView3, ord.z8, tu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, tzg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            o04 o04Var3 = new o04(context4, tu9Var.K0);
                            o04Var3.setTextSize(1, 16.0f);
                            o04Var3.setInputType(573441);
                            o04Var3.setRawInputType(573441);
                            qsd.D(o04Var3, ord.u6, tu9Var.K0);
                            qsd.l(o04Var3, 30, ord.A6, tu9Var.K0);
                            o04Var3.setCursorSize(an.M(19.0f));
                            o04Var3.setCursorWidth(1.5f);
                            o04Var3.setHint(qo6.M0(2131749875, null));
                            qsd.X(o04Var3, ord.y8, tu9Var.K0);
                            o04Var3.setBackground(null);
                            frameLayout3.addView(o04Var3, tzg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            o04Var3.addTextChangedListener(new f10(strArr3, y94Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                y66Var3.r(frameLayout3, tzg.o(-1, 44));
                                y66Var3.k();
                            }
                            if (!ju9Var3.n.isEmpty()) {
                                y66Var3.b(2131232372, qo6.M0(2131745226, null), new nu9(su9Var2, (byte) 2), false);
                            }
                            y66Var3.q(y94Var3);
                            y66Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        zt9 zt9Var4 = new zt9(context, this.K0);
        this.X1 = zt9Var4;
        zt9Var4.setValue(qo6.M0(2131750260, null));
        linearLayout.addView(zt9Var4, tzg.t(-2, -2, 16, 0, 0, 0, 0));
        zt9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final tu9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final su9 su9Var2 = su9Var;
                tu9 tu9Var = this.b;
                switch (b) {
                    case 0:
                        ju9 ju9Var = su9Var2.d;
                        if (!ju9Var.h.isEmpty()) {
                            final y66 y66Var = new y66(tu9Var.c, tu9Var.K0, tu9Var.V1, false, true, false);
                            y66Var.t = false;
                            y66Var.q0 = true;
                            y66Var.d0(0.0f, an.M(-8.0f));
                            y66Var.i0 = true;
                            y66Var.p = new sq1(y66Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(ju9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    su9 su9Var3 = su9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i = tu9Var.a;
                            jhe jheVar = new jhe() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList;
                                    su9 su9Var3 = su9Var2;
                                    String[] strArr22 = strArr;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            wde wdeVar = (wde) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            ju9 ju9Var22 = su9Var3.d;
                                            boolean isEmpty = ju9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ju9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || de9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) ju9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = cu9.b;
                                                    lce M = lce.M(cu9.class);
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
                                                String M0 = qo6.M0(2131749876, null);
                                                int i6 = xt9.b;
                                                lce M2 = lce.M(xt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            wde wdeVar2 = (wde) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            ju9 ju9Var32 = su9Var3.d;
                                            boolean isEmpty2 = ju9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ju9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || de9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) ju9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ut9.b;
                                                    lce M3 = lce.M(ut9.class);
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
                                                String M02 = qo6.M0(2131749882, null);
                                                int i9 = xt9.b;
                                                lce M4 = lce.M(xt9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            wde wdeVar3 = (wde) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            ju9 ju9Var4 = su9Var3.d;
                                            boolean isEmpty3 = ju9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ju9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || de9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) ju9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = fu9.b;
                                                    lce M5 = lce.M(fu9.class);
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
                                                String M03 = qo6.M0(2131749874, null);
                                                int i12 = xt9.b;
                                                lce M6 = lce.M(xt9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            ohe oheVar = new ohe() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y66 y66Var22 = y66Var;
                                    su9 su9Var3 = su9Var2;
                                    lce lceVar = (lce) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) lceVar.H).document.id;
                                            boolean contains = su9Var3.d.l.contains(Long.valueOf(j));
                                            ju9 ju9Var22 = su9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ju9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ju9Var22.h;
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
                                                ju9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ju9Var22.r();
                                            y66Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) lceVar.H).backdrop_id;
                                            boolean contains2 = su9Var3.d.m.contains(Integer.valueOf(i42));
                                            ju9 ju9Var32 = su9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ju9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ju9Var32.i;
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
                                                ju9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ju9Var32.r();
                                            y66Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) lceVar.H).document.id;
                                            boolean contains3 = su9Var3.d.n.contains(Long.valueOf(j3));
                                            ju9 ju9Var4 = su9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ju9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ju9Var4.j;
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
                                                ju9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ju9Var4.r();
                                            y66Var22.v();
                                            return;
                                    }
                                }
                            };
                            krd krdVar = tu9Var.K0;
                            Context context2 = context;
                            y94 y94Var = new y94(context2, i, 0, false, jheVar, oheVar, null, krdVar, (byte) 1);
                            y94Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            qsd.s(imageView, ord.z8, tu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, tzg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            o04 o04Var = new o04(context2, tu9Var.K0);
                            o04Var.setTextSize(1, 16.0f);
                            o04Var.setInputType(573441);
                            o04Var.setRawInputType(573441);
                            qsd.D(o04Var, ord.u6, tu9Var.K0);
                            qsd.l(o04Var, 30, ord.A6, tu9Var.K0);
                            o04Var.setCursorSize(an.M(19.0f));
                            o04Var.setCursorWidth(1.5f);
                            o04Var.setHint(qo6.M0(2131749875, null));
                            qsd.X(o04Var, ord.y8, tu9Var.K0);
                            o04Var.setBackground(null);
                            frameLayout.addView(o04Var, tzg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            o04Var.addTextChangedListener(new f10(strArr, y94Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                y66Var.r(frameLayout, tzg.o(-1, 44));
                                y66Var.k();
                            }
                            if (!ju9Var.l.isEmpty()) {
                                y66Var.b(2131232372, qo6.M0(2131745226, null), new nu9(su9Var2, (byte) 0), false);
                            }
                            y66Var.q(y94Var);
                            y66Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        ju9 ju9Var2 = su9Var2.d;
                        if (!ju9Var2.i.isEmpty()) {
                            final y66 y66Var2 = new y66(tu9Var.c, tu9Var.K0, tu9Var.W1, false, true, false);
                            y66Var2.t = false;
                            y66Var2.q0 = true;
                            y66Var2.d0(0.0f, an.M(-8.0f));
                            y66Var2.i0 = true;
                            y66Var2.p = new sq1(y66Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(ju9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    su9 su9Var3 = su9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i3 = tu9Var.a;
                            jhe jheVar2 = new jhe() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList2;
                                    su9 su9Var3 = su9Var2;
                                    String[] strArr22 = strArr2;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            wde wdeVar = (wde) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            ju9 ju9Var22 = su9Var3.d;
                                            boolean isEmpty = ju9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ju9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || de9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) ju9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = cu9.b;
                                                    lce M = lce.M(cu9.class);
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
                                                String M0 = qo6.M0(2131749876, null);
                                                int i6 = xt9.b;
                                                lce M2 = lce.M(xt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            wde wdeVar2 = (wde) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            ju9 ju9Var32 = su9Var3.d;
                                            boolean isEmpty2 = ju9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ju9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || de9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) ju9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ut9.b;
                                                    lce M3 = lce.M(ut9.class);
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
                                                String M02 = qo6.M0(2131749882, null);
                                                int i9 = xt9.b;
                                                lce M4 = lce.M(xt9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            wde wdeVar3 = (wde) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            ju9 ju9Var4 = su9Var3.d;
                                            boolean isEmpty3 = ju9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ju9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || de9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) ju9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = fu9.b;
                                                    lce M5 = lce.M(fu9.class);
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
                                                String M03 = qo6.M0(2131749874, null);
                                                int i12 = xt9.b;
                                                lce M6 = lce.M(xt9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            ohe oheVar2 = new ohe() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y66 y66Var22 = y66Var2;
                                    su9 su9Var3 = su9Var2;
                                    lce lceVar = (lce) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) lceVar.H).document.id;
                                            boolean contains = su9Var3.d.l.contains(Long.valueOf(j));
                                            ju9 ju9Var22 = su9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ju9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ju9Var22.h;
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
                                                ju9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ju9Var22.r();
                                            y66Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) lceVar.H).backdrop_id;
                                            boolean contains2 = su9Var3.d.m.contains(Integer.valueOf(i42));
                                            ju9 ju9Var32 = su9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ju9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ju9Var32.i;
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
                                                ju9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ju9Var32.r();
                                            y66Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) lceVar.H).document.id;
                                            boolean contains3 = su9Var3.d.n.contains(Long.valueOf(j3));
                                            ju9 ju9Var4 = su9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ju9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ju9Var4.j;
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
                                                ju9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ju9Var4.r();
                                            y66Var22.v();
                                            return;
                                    }
                                }
                            };
                            krd krdVar2 = tu9Var.K0;
                            Context context3 = context;
                            y94 y94Var2 = new y94(context3, i3, 0, false, jheVar2, oheVar2, null, krdVar2, (byte) 2);
                            y94Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            qsd.s(imageView2, ord.z8, tu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, tzg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            o04 o04Var2 = new o04(context3, tu9Var.K0);
                            o04Var2.setTextSize(1, 16.0f);
                            o04Var2.setInputType(573441);
                            o04Var2.setRawInputType(573441);
                            qsd.D(o04Var2, ord.u6, tu9Var.K0);
                            qsd.l(o04Var2, 30, ord.A6, tu9Var.K0);
                            o04Var2.setCursorSize(an.M(19.0f));
                            o04Var2.setCursorWidth(1.5f);
                            o04Var2.setHint(qo6.M0(2131749875, null));
                            qsd.X(o04Var2, ord.y8, tu9Var.K0);
                            o04Var2.setBackground(null);
                            frameLayout2.addView(o04Var2, tzg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            o04Var2.addTextChangedListener(new f10(strArr2, y94Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                y66Var2.r(frameLayout2, tzg.o(-1, 44));
                                y66Var2.k();
                            }
                            if (!ju9Var2.m.isEmpty()) {
                                y66Var2.b(2131232372, qo6.M0(2131745226, null), new nu9(su9Var2, (byte) 1), false);
                            }
                            y66Var2.q(y94Var2);
                            y66Var2.c0();
                            return;
                        }
                        return;
                    default:
                        ju9 ju9Var3 = su9Var2.d;
                        if (!ju9Var3.j.isEmpty()) {
                            final y66 y66Var3 = new y66(tu9Var.c, tu9Var.K0, tu9Var.X1, false, true, false);
                            y66Var3.t = false;
                            y66Var3.q0 = true;
                            y66Var3.d0(0.0f, an.M(-8.0f));
                            y66Var3.i0 = true;
                            y66Var3.p = new sq1(y66Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(ju9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    su9 su9Var3 = su9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj).document.id));
                                            Integer num2 = (Integer) su9Var3.d.o.get(Long.valueOf(((TL_stars.starGiftAttributeModel) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj).backdrop_id));
                                            Integer num4 = (Integer) su9Var3.d.p.get(Integer.valueOf(((TL_stars.starGiftAttributeBackdrop) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj).document.id));
                                            Integer num6 = (Integer) su9Var3.d.q.get(Long.valueOf(((TL_stars.starGiftAttributePattern) obj2).document.id));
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
                            int i4 = tu9Var.a;
                            jhe jheVar3 = new jhe() {
                                @Override
                                public final void a(Object obj, Object obj2) {
                                    int intValue;
                                    int intValue2;
                                    int i32;
                                    byte b2 = r4;
                                    boolean z = false;
                                    ArrayList arrayList22 = arrayList3;
                                    su9 su9Var3 = su9Var2;
                                    String[] strArr22 = strArr3;
                                    switch (b2) {
                                        case 0:
                                            ArrayList arrayList32 = (ArrayList) obj;
                                            wde wdeVar = (wde) obj2;
                                            String lowerCase = strArr22[0].toLowerCase();
                                            String N3 = an.N3(lowerCase);
                                            ju9 ju9Var22 = su9Var3.d;
                                            boolean isEmpty = ju9Var22.l.isEmpty();
                                            int size = arrayList22.size();
                                            int i42 = 0;
                                            while (i42 < size) {
                                                Object obj3 = arrayList22.get(i42);
                                                i42++;
                                                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) obj3;
                                                boolean contains = ju9Var22.l.contains(Long.valueOf(stargiftattributemodel.document.id));
                                                boolean z2 = !contains;
                                                if (TextUtils.isEmpty(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(lowerCase) || stargiftattributemodel.name.toLowerCase().startsWith(N3) || de9.s(" ", lowerCase, stargiftattributemodel.name.toLowerCase()) || stargiftattributemodel.name.toLowerCase().contains(" ".concat(N3))) {
                                                    Integer num = (Integer) ju9Var22.o.get(Long.valueOf(stargiftattributemodel.document.id));
                                                    if (num == null) {
                                                        intValue = 0;
                                                    } else {
                                                        intValue = num.intValue();
                                                    }
                                                    int i5 = cu9.b;
                                                    lce M = lce.M(cu9.class);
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
                                                String M0 = qo6.M0(2131749876, null);
                                                int i6 = xt9.b;
                                                lce M2 = lce.M(xt9.class);
                                                M2.m = M0;
                                                arrayList32.add(M2);
                                                return;
                                            }
                                            return;
                                        case 1:
                                            ArrayList arrayList4 = (ArrayList) obj;
                                            wde wdeVar2 = (wde) obj2;
                                            String lowerCase2 = strArr22[0].toLowerCase();
                                            String N32 = an.N3(lowerCase2);
                                            ju9 ju9Var32 = su9Var3.d;
                                            boolean isEmpty2 = ju9Var32.m.isEmpty();
                                            int size2 = arrayList22.size();
                                            int i7 = 0;
                                            while (i7 < size2) {
                                                Object obj4 = arrayList22.get(i7);
                                                i7++;
                                                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) obj4;
                                                boolean contains2 = ju9Var32.m.contains(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                boolean z3 = !contains2;
                                                if (TextUtils.isEmpty(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(lowerCase2) || stargiftattributebackdrop.name.toLowerCase().startsWith(N32) || de9.s(" ", lowerCase2, stargiftattributebackdrop.name.toLowerCase()) || stargiftattributebackdrop.name.toLowerCase().contains(" ".concat(N32))) {
                                                    Integer num2 = (Integer) ju9Var32.p.get(Integer.valueOf(stargiftattributebackdrop.backdrop_id));
                                                    if (num2 == null) {
                                                        intValue2 = 0;
                                                    } else {
                                                        intValue2 = num2.intValue();
                                                    }
                                                    int i8 = ut9.b;
                                                    lce M3 = lce.M(ut9.class);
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
                                                String M02 = qo6.M0(2131749882, null);
                                                int i9 = xt9.b;
                                                lce M4 = lce.M(xt9.class);
                                                M4.m = M02;
                                                arrayList4.add(M4);
                                                return;
                                            }
                                            return;
                                        default:
                                            ArrayList arrayList5 = (ArrayList) obj;
                                            wde wdeVar3 = (wde) obj2;
                                            String lowerCase3 = strArr22[0].toLowerCase();
                                            String N33 = an.N3(lowerCase3);
                                            ju9 ju9Var4 = su9Var3.d;
                                            boolean isEmpty3 = ju9Var4.n.isEmpty();
                                            int size3 = arrayList22.size();
                                            int i10 = 0;
                                            while (i10 < size3) {
                                                Object obj5 = arrayList22.get(i10);
                                                i10++;
                                                TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) obj5;
                                                boolean z4 = z;
                                                boolean contains3 = ju9Var4.n.contains(Long.valueOf(stargiftattributepattern.document.id));
                                                boolean z5 = !contains3;
                                                if (TextUtils.isEmpty(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(lowerCase3) || stargiftattributepattern.name.toLowerCase().startsWith(N33) || de9.s(" ", lowerCase3, stargiftattributepattern.name.toLowerCase()) || stargiftattributepattern.name.toLowerCase().contains(" ".concat(N33))) {
                                                    Integer num3 = (Integer) ju9Var4.q.get(Long.valueOf(stargiftattributepattern.document.id));
                                                    if (num3 == null) {
                                                        i32 = z4;
                                                    } else {
                                                        i32 = num3.intValue();
                                                    }
                                                    int i11 = fu9.b;
                                                    lce M5 = lce.M(fu9.class);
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
                                                String M03 = qo6.M0(2131749874, null);
                                                int i12 = xt9.b;
                                                lce M6 = lce.M(xt9.class);
                                                M6.m = M03;
                                                arrayList5.add(M6);
                                                return;
                                            }
                                            return;
                                    }
                                }
                            };
                            ohe oheVar3 = new ohe() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    int i32 = 0;
                                    y66 y66Var22 = y66Var3;
                                    su9 su9Var3 = su9Var2;
                                    lce lceVar = (lce) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((TL_stars.starGiftAttributeModel) lceVar.H).document.id;
                                            boolean contains = su9Var3.d.l.contains(Long.valueOf(j));
                                            ju9 ju9Var22 = su9Var3.d;
                                            if (!contains) {
                                                HashSet hashSet = ju9Var22.l;
                                                if (hashSet.isEmpty()) {
                                                    ArrayList arrayList22 = ju9Var22.h;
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
                                                ju9Var22.l.remove(Long.valueOf(j));
                                            }
                                            ju9Var22.r();
                                            y66Var22.v();
                                            return;
                                        case 1:
                                            int i42 = ((TL_stars.starGiftAttributeBackdrop) lceVar.H).backdrop_id;
                                            boolean contains2 = su9Var3.d.m.contains(Integer.valueOf(i42));
                                            ju9 ju9Var32 = su9Var3.d;
                                            if (!contains2) {
                                                HashSet hashSet2 = ju9Var32.m;
                                                if (hashSet2.isEmpty()) {
                                                    ArrayList arrayList32 = ju9Var32.i;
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
                                                ju9Var32.m.remove(Integer.valueOf(i42));
                                            }
                                            ju9Var32.r();
                                            y66Var22.v();
                                            return;
                                        default:
                                            long j3 = ((TL_stars.starGiftAttributePattern) lceVar.H).document.id;
                                            boolean contains3 = su9Var3.d.n.contains(Long.valueOf(j3));
                                            ju9 ju9Var4 = su9Var3.d;
                                            if (!contains3) {
                                                HashSet hashSet3 = ju9Var4.n;
                                                if (hashSet3.isEmpty()) {
                                                    ArrayList arrayList4 = ju9Var4.j;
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
                                                ju9Var4.n.remove(Long.valueOf(j3));
                                            }
                                            ju9Var4.r();
                                            y66Var22.v();
                                            return;
                                    }
                                }
                            };
                            krd krdVar3 = tu9Var.K0;
                            Context context4 = context;
                            y94 y94Var3 = new y94(context4, i4, 0, false, jheVar3, oheVar3, null, krdVar3, (byte) 3);
                            y94Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            qsd.s(imageView3, ord.z8, tu9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, tzg.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            o04 o04Var3 = new o04(context4, tu9Var.K0);
                            o04Var3.setTextSize(1, 16.0f);
                            o04Var3.setInputType(573441);
                            o04Var3.setRawInputType(573441);
                            qsd.D(o04Var3, ord.u6, tu9Var.K0);
                            qsd.l(o04Var3, 30, ord.A6, tu9Var.K0);
                            o04Var3.setCursorSize(an.M(19.0f));
                            o04Var3.setCursorWidth(1.5f);
                            o04Var3.setHint(qo6.M0(2131749875, null));
                            qsd.X(o04Var3, ord.y8, tu9Var.K0);
                            o04Var3.setBackground(null);
                            frameLayout3.addView(o04Var3, tzg.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            o04Var3.addTextChangedListener(new f10(strArr3, y94Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                y66Var3.r(frameLayout3, tzg.o(-1, 44));
                                y66Var3.k();
                            }
                            if (!ju9Var3.n.isEmpty()) {
                                y66Var3.b(2131232372, qo6.M0(2131745226, null), new nu9(su9Var2, (byte) 2), false);
                            }
                            y66Var3.q(y94Var3);
                            y66Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        rh5 rh5Var = new rh5(3);
        rh5Var.O = new rt0(this, (byte) 15);
        this.m1.setLayoutManager(rh5Var);
        this.m1.setOnItemClickListener(new il8(this, su9Var, (byte) 25));
        this.m1.setPadding(an.M(8.0f) + this.v0, 0, an.M(8.0f) + this.v0, 0);
        this.m1.setOnScrollListener(new bk7(this, (byte) 16));
        lh3 lh3Var = new lh3();
        lh3Var.m = false;
        lh3Var.C = false;
        lh3Var.o(d93.h);
        lh3Var.n(350L);
        this.m1.setItemAnimator(lh3Var);
        this.m1.setItemSelectorColorProvider(new lf8((byte) 29));
        ocb ocbVar = new ocb(context);
        this.Y1 = ocbVar;
        int M = an.M(20.0f);
        int M2 = an.M(9.0f);
        ocbVar.h = M;
        ocbVar.n = M2;
        ocbVar.setRoundRadius(an.M(22.0f));
        ocbVar.setFullRect(true);
        an.o2(new rx9(ocbVar, (byte) 12), 12.0f, 12, new ArrayList());
        ocbVar.setPivotY(0.0f);
        this.c.addView(ocbVar, tzg.e(-1, -2, 55));
        this.g2.O(false);
        su9Var.h = new ou9(this, (byte) 1);
    }

    @Override
    public final no9 C0(oo9 oo9Var) {
        zb zbVar = new zb(this, oo9Var, getContext(), this.a, new hz8(this, (byte) 11), this.K0, (byte) 3);
        this.g2 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence F0() {
        String str = this.R1;
        if (str != null) {
            return str;
        }
        return qo6.M0(2131749634, null);
    }

    @Override
    public final void K0(float f) {
        float y = this.b.getY() + f;
        ocb ocbVar = this.Y1;
        float measuredHeight = y - ocbVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + an.M(8.0f)) / ocbVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / an.O(128.0f))));
        }
        ocbVar.setScaleX(l);
        ocbVar.setScaleY(l);
        ocbVar.setAlpha(an.B1(l, 0.5f, 1.0f));
        ocbVar.setTranslationY(measuredHeight);
    }

    public final void U0() {
        int U;
        lce G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            oo9 oo9Var = this.m1;
            if (i >= oo9Var.getChildCount()) {
                break;
            }
            View childAt = oo9Var.getChildAt(i);
            if ((childAt instanceof it4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.g2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        su9 su9Var = this.S1;
        if (z) {
            su9Var.c.a();
        }
        if (z2) {
            su9Var.d.q(false);
        }
    }
}
