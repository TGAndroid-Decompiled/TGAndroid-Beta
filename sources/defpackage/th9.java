package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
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
public final class th9 extends sz0 {
    public static final int i2 = 0;
    public final String R1;
    public final sh9 S1;
    public final HorizontalScrollView T1;
    public final ah9 U1;
    public final ah9 V1;
    public final ah9 W1;
    public final ah9 X1;
    public final lwa Y1;
    public boolean Z1;
    public yua a2;
    public rua b2;
    public v62 c2;
    public bp1 d2;
    public final HashSet e2;
    public boolean f2;
    public zb g2;
    public boolean h2;

    public th9(final Context context, String str, final sh9 sh9Var) {
        super(2, (wue) null, context, false);
        this.e2 = new HashSet();
        this.D1 = pm.M(12.0f);
        D();
        this.R1 = str;
        this.S1 = sh9Var;
        this.n1.setTitle(E0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pm.M(11.0f), pm.M(6.0f), pm.M(11.0f), pm.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.T1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        ah9 ah9Var = new ah9(context, this.K0);
        this.U1 = ah9Var;
        ah9Var.setSorting(sh9Var.d.s);
        linearLayout.addView(ah9Var, g2i.t(-2, -2, 16, 0, 0, 6, 0));
        ah9Var.setOnClickListener(new su8(this, sh9Var, (byte) 6));
        ah9 ah9Var2 = new ah9(context, this.K0);
        this.V1 = ah9Var2;
        ah9Var2.setValue(rf6.M0(2131750267, null));
        linearLayout.addView(ah9Var2, g2i.t(-2, -2, 16, 0, 0, 6, 0));
        ah9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final th9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final sh9 sh9Var2 = sh9Var;
                th9 th9Var = this.b;
                switch (b) {
                    case 0:
                        kh9 kh9Var = sh9Var2.d;
                        if (!kh9Var.h.isEmpty()) {
                            final wx5 wx5Var = new wx5(th9Var.c, th9Var.K0, th9Var.V1, false, true, false);
                            wx5Var.t = false;
                            wx5Var.q0 = true;
                            wx5Var.d0(0.0f, pm.M(-8.0f));
                            wx5Var.i0 = true;
                            wx5Var.p = new po1(wx5Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(kh9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i = th9Var.a;
                            rjf rjfVar = new rjf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mh9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            wjf wjfVar = new wjf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    wx5 wx5Var2 = wx5Var;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var2 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var2.h.size());
                                            kh9Var2.s();
                                            wx5Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i3);
                                            kh9 kh9Var3 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var3.i.size());
                                            kh9Var3.s();
                                            wx5Var2.v();
                                            return;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var2.v();
                                            return;
                                    }
                                }
                            };
                            wue wueVar = th9Var.K0;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, rjfVar, wjfVar, null, wueVar, (byte) 2);
                            l44Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            bwe.s(imageView, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var = new xv3(context2, th9Var.K0);
                            xv3Var.setTextSize(1, 16.0f);
                            xv3Var.setInputType(573441);
                            xv3Var.setRawInputType(573441);
                            bwe.D(xv3Var, ave.u6, th9Var.K0);
                            bwe.l(xv3Var, 30, ave.A6, th9Var.K0);
                            xv3Var.setCursorSize(pm.M(19.0f));
                            xv3Var.setCursorWidth(1.5f);
                            xv3Var.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var, ave.y8, th9Var.K0);
                            xv3Var.setBackground(null);
                            frameLayout.addView(xv3Var, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var.addTextChangedListener(new m00(strArr, l44Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                wx5Var.r(frameLayout, g2i.o(-1, 44));
                                wx5Var.k();
                            }
                            if (!kh9Var.m.isEmpty()) {
                                wx5Var.b(2131232372, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 0), false);
                            }
                            wx5Var.q(l44Var);
                            wx5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        kh9 kh9Var2 = sh9Var2.d;
                        if (!kh9Var2.i.isEmpty()) {
                            final wx5 wx5Var2 = new wx5(th9Var.c, th9Var.K0, th9Var.W1, false, true, false);
                            wx5Var2.t = false;
                            wx5Var2.q0 = true;
                            wx5Var2.d0(0.0f, pm.M(-8.0f));
                            wx5Var2.i0 = true;
                            wx5Var2.p = new po1(wx5Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(kh9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i3 = th9Var.a;
                            rjf rjfVar2 = new rjf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mh9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            wjf wjfVar2 = new wjf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    wx5 wx5Var22 = wx5Var2;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var3 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var3.i.size());
                                            kh9Var3.s();
                                            wx5Var22.v();
                                            return;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            wue wueVar2 = th9Var.K0;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i3, 0, false, rjfVar2, wjfVar2, null, wueVar2, (byte) 3);
                            l44Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            bwe.s(imageView2, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var2 = new xv3(context3, th9Var.K0);
                            xv3Var2.setTextSize(1, 16.0f);
                            xv3Var2.setInputType(573441);
                            xv3Var2.setRawInputType(573441);
                            bwe.D(xv3Var2, ave.u6, th9Var.K0);
                            bwe.l(xv3Var2, 30, ave.A6, th9Var.K0);
                            xv3Var2.setCursorSize(pm.M(19.0f));
                            xv3Var2.setCursorWidth(1.5f);
                            xv3Var2.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var2, ave.y8, th9Var.K0);
                            xv3Var2.setBackground(null);
                            frameLayout2.addView(xv3Var2, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var2.addTextChangedListener(new m00(strArr2, l44Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                wx5Var2.r(frameLayout2, g2i.o(-1, 44));
                                wx5Var2.k();
                            }
                            if (!kh9Var2.n.isEmpty()) {
                                wx5Var2.b(2131232372, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 1), false);
                            }
                            wx5Var2.q(l44Var2);
                            wx5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        kh9 kh9Var3 = sh9Var2.d;
                        if (!kh9Var3.j.isEmpty()) {
                            final wx5 wx5Var3 = new wx5(th9Var.c, th9Var.K0, th9Var.X1, false, true, false);
                            wx5Var3.t = false;
                            wx5Var3.q0 = true;
                            wx5Var3.d0(0.0f, pm.M(-8.0f));
                            wx5Var3.i0 = true;
                            wx5Var3.p = new po1(wx5Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(kh9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i4 = th9Var.a;
                            rjf rjfVar3 = new rjf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mh9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            wjf wjfVar3 = new wjf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    wx5 wx5Var22 = wx5Var3;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            return;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            wue wueVar3 = th9Var.K0;
                            Context context4 = context;
                            l44 l44Var3 = new l44(context4, i4, 0, false, rjfVar3, wjfVar3, null, wueVar3, (byte) 4);
                            l44Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            bwe.s(imageView3, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var3 = new xv3(context4, th9Var.K0);
                            xv3Var3.setTextSize(1, 16.0f);
                            xv3Var3.setInputType(573441);
                            xv3Var3.setRawInputType(573441);
                            bwe.D(xv3Var3, ave.u6, th9Var.K0);
                            bwe.l(xv3Var3, 30, ave.A6, th9Var.K0);
                            xv3Var3.setCursorSize(pm.M(19.0f));
                            xv3Var3.setCursorWidth(1.5f);
                            xv3Var3.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var3, ave.y8, th9Var.K0);
                            xv3Var3.setBackground(null);
                            frameLayout3.addView(xv3Var3, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var3.addTextChangedListener(new m00(strArr3, l44Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                wx5Var3.r(frameLayout3, g2i.o(-1, 44));
                                wx5Var3.k();
                            }
                            if (!kh9Var3.o.isEmpty()) {
                                wx5Var3.b(2131232372, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 2), false);
                            }
                            wx5Var3.q(l44Var3);
                            wx5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        ah9 ah9Var3 = new ah9(context, this.K0);
        this.W1 = ah9Var3;
        ah9Var3.setValue(rf6.M0(2131750268, null));
        linearLayout.addView(ah9Var3, g2i.t(-2, -2, 16, 0, 0, 6, 0));
        ah9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final th9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final sh9 sh9Var2 = sh9Var;
                th9 th9Var = this.b;
                switch (b) {
                    case 0:
                        kh9 kh9Var = sh9Var2.d;
                        if (!kh9Var.h.isEmpty()) {
                            final wx5 wx5Var = new wx5(th9Var.c, th9Var.K0, th9Var.V1, false, true, false);
                            wx5Var.t = false;
                            wx5Var.q0 = true;
                            wx5Var.d0(0.0f, pm.M(-8.0f));
                            wx5Var.i0 = true;
                            wx5Var.p = new po1(wx5Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(kh9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i = th9Var.a;
                            rjf rjfVar = new rjf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mh9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            wjf wjfVar = new wjf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    wx5 wx5Var22 = wx5Var;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            return;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            wue wueVar = th9Var.K0;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, rjfVar, wjfVar, null, wueVar, (byte) 2);
                            l44Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            bwe.s(imageView, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var = new xv3(context2, th9Var.K0);
                            xv3Var.setTextSize(1, 16.0f);
                            xv3Var.setInputType(573441);
                            xv3Var.setRawInputType(573441);
                            bwe.D(xv3Var, ave.u6, th9Var.K0);
                            bwe.l(xv3Var, 30, ave.A6, th9Var.K0);
                            xv3Var.setCursorSize(pm.M(19.0f));
                            xv3Var.setCursorWidth(1.5f);
                            xv3Var.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var, ave.y8, th9Var.K0);
                            xv3Var.setBackground(null);
                            frameLayout.addView(xv3Var, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var.addTextChangedListener(new m00(strArr, l44Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                wx5Var.r(frameLayout, g2i.o(-1, 44));
                                wx5Var.k();
                            }
                            if (!kh9Var.m.isEmpty()) {
                                wx5Var.b(2131232372, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 0), false);
                            }
                            wx5Var.q(l44Var);
                            wx5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        kh9 kh9Var2 = sh9Var2.d;
                        if (!kh9Var2.i.isEmpty()) {
                            final wx5 wx5Var2 = new wx5(th9Var.c, th9Var.K0, th9Var.W1, false, true, false);
                            wx5Var2.t = false;
                            wx5Var2.q0 = true;
                            wx5Var2.d0(0.0f, pm.M(-8.0f));
                            wx5Var2.i0 = true;
                            wx5Var2.p = new po1(wx5Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(kh9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i3 = th9Var.a;
                            rjf rjfVar2 = new rjf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mh9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            wjf wjfVar2 = new wjf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    wx5 wx5Var22 = wx5Var2;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            return;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            wue wueVar2 = th9Var.K0;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i3, 0, false, rjfVar2, wjfVar2, null, wueVar2, (byte) 3);
                            l44Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            bwe.s(imageView2, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var2 = new xv3(context3, th9Var.K0);
                            xv3Var2.setTextSize(1, 16.0f);
                            xv3Var2.setInputType(573441);
                            xv3Var2.setRawInputType(573441);
                            bwe.D(xv3Var2, ave.u6, th9Var.K0);
                            bwe.l(xv3Var2, 30, ave.A6, th9Var.K0);
                            xv3Var2.setCursorSize(pm.M(19.0f));
                            xv3Var2.setCursorWidth(1.5f);
                            xv3Var2.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var2, ave.y8, th9Var.K0);
                            xv3Var2.setBackground(null);
                            frameLayout2.addView(xv3Var2, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var2.addTextChangedListener(new m00(strArr2, l44Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                wx5Var2.r(frameLayout2, g2i.o(-1, 44));
                                wx5Var2.k();
                            }
                            if (!kh9Var2.n.isEmpty()) {
                                wx5Var2.b(2131232372, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 1), false);
                            }
                            wx5Var2.q(l44Var2);
                            wx5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        kh9 kh9Var3 = sh9Var2.d;
                        if (!kh9Var3.j.isEmpty()) {
                            final wx5 wx5Var3 = new wx5(th9Var.c, th9Var.K0, th9Var.X1, false, true, false);
                            wx5Var3.t = false;
                            wx5Var3.q0 = true;
                            wx5Var3.d0(0.0f, pm.M(-8.0f));
                            wx5Var3.i0 = true;
                            wx5Var3.p = new po1(wx5Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(kh9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i4 = th9Var.a;
                            rjf rjfVar3 = new rjf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mh9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            wjf wjfVar3 = new wjf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    wx5 wx5Var22 = wx5Var3;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            return;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            wue wueVar3 = th9Var.K0;
                            Context context4 = context;
                            l44 l44Var3 = new l44(context4, i4, 0, false, rjfVar3, wjfVar3, null, wueVar3, (byte) 4);
                            l44Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            bwe.s(imageView3, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var3 = new xv3(context4, th9Var.K0);
                            xv3Var3.setTextSize(1, 16.0f);
                            xv3Var3.setInputType(573441);
                            xv3Var3.setRawInputType(573441);
                            bwe.D(xv3Var3, ave.u6, th9Var.K0);
                            bwe.l(xv3Var3, 30, ave.A6, th9Var.K0);
                            xv3Var3.setCursorSize(pm.M(19.0f));
                            xv3Var3.setCursorWidth(1.5f);
                            xv3Var3.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var3, ave.y8, th9Var.K0);
                            xv3Var3.setBackground(null);
                            frameLayout3.addView(xv3Var3, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var3.addTextChangedListener(new m00(strArr3, l44Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                wx5Var3.r(frameLayout3, g2i.o(-1, 44));
                                wx5Var3.k();
                            }
                            if (!kh9Var3.o.isEmpty()) {
                                wx5Var3.b(2131232372, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 2), false);
                            }
                            wx5Var3.q(l44Var3);
                            wx5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        ah9 ah9Var4 = new ah9(context, this.K0);
        this.X1 = ah9Var4;
        ah9Var4.setValue(rf6.M0(2131750260, null));
        linearLayout.addView(ah9Var4, g2i.t(-2, -2, 16, 0, 0, 0, 0));
        ah9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final th9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final sh9 sh9Var2 = sh9Var;
                th9 th9Var = this.b;
                switch (b) {
                    case 0:
                        kh9 kh9Var = sh9Var2.d;
                        if (!kh9Var.h.isEmpty()) {
                            final wx5 wx5Var = new wx5(th9Var.c, th9Var.K0, th9Var.V1, false, true, false);
                            wx5Var.t = false;
                            wx5Var.q0 = true;
                            wx5Var.d0(0.0f, pm.M(-8.0f));
                            wx5Var.i0 = true;
                            wx5Var.p = new po1(wx5Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(kh9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i = th9Var.a;
                            rjf rjfVar = new rjf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mh9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            wjf wjfVar = new wjf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    wx5 wx5Var22 = wx5Var;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            return;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            wue wueVar = th9Var.K0;
                            Context context2 = context;
                            l44 l44Var = new l44(context2, i, 0, false, rjfVar, wjfVar, null, wueVar, (byte) 2);
                            l44Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            bwe.s(imageView, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var = new xv3(context2, th9Var.K0);
                            xv3Var.setTextSize(1, 16.0f);
                            xv3Var.setInputType(573441);
                            xv3Var.setRawInputType(573441);
                            bwe.D(xv3Var, ave.u6, th9Var.K0);
                            bwe.l(xv3Var, 30, ave.A6, th9Var.K0);
                            xv3Var.setCursorSize(pm.M(19.0f));
                            xv3Var.setCursorWidth(1.5f);
                            xv3Var.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var, ave.y8, th9Var.K0);
                            xv3Var.setBackground(null);
                            frameLayout.addView(xv3Var, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var.addTextChangedListener(new m00(strArr, l44Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                wx5Var.r(frameLayout, g2i.o(-1, 44));
                                wx5Var.k();
                            }
                            if (!kh9Var.m.isEmpty()) {
                                wx5Var.b(2131232372, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 0), false);
                            }
                            wx5Var.q(l44Var);
                            wx5Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        kh9 kh9Var2 = sh9Var2.d;
                        if (!kh9Var2.i.isEmpty()) {
                            final wx5 wx5Var2 = new wx5(th9Var.c, th9Var.K0, th9Var.W1, false, true, false);
                            wx5Var2.t = false;
                            wx5Var2.q0 = true;
                            wx5Var2.d0(0.0f, pm.M(-8.0f));
                            wx5Var2.i0 = true;
                            wx5Var2.p = new po1(wx5Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(kh9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i3 = th9Var.a;
                            rjf rjfVar2 = new rjf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mh9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            wjf wjfVar2 = new wjf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    wx5 wx5Var22 = wx5Var2;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            return;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            wue wueVar2 = th9Var.K0;
                            Context context3 = context;
                            l44 l44Var2 = new l44(context3, i3, 0, false, rjfVar2, wjfVar2, null, wueVar2, (byte) 3);
                            l44Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            bwe.s(imageView2, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var2 = new xv3(context3, th9Var.K0);
                            xv3Var2.setTextSize(1, 16.0f);
                            xv3Var2.setInputType(573441);
                            xv3Var2.setRawInputType(573441);
                            bwe.D(xv3Var2, ave.u6, th9Var.K0);
                            bwe.l(xv3Var2, 30, ave.A6, th9Var.K0);
                            xv3Var2.setCursorSize(pm.M(19.0f));
                            xv3Var2.setCursorWidth(1.5f);
                            xv3Var2.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var2, ave.y8, th9Var.K0);
                            xv3Var2.setBackground(null);
                            frameLayout2.addView(xv3Var2, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var2.addTextChangedListener(new m00(strArr2, l44Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                wx5Var2.r(frameLayout2, g2i.o(-1, 44));
                                wx5Var2.k();
                            }
                            if (!kh9Var2.n.isEmpty()) {
                                wx5Var2.b(2131232372, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 1), false);
                            }
                            wx5Var2.q(l44Var2);
                            wx5Var2.c0();
                            return;
                        }
                        return;
                    default:
                        kh9 kh9Var3 = sh9Var2.d;
                        if (!kh9Var3.j.isEmpty()) {
                            final wx5 wx5Var3 = new wx5(th9Var.c, th9Var.K0, th9Var.X1, false, true, false);
                            wx5Var3.t = false;
                            wx5Var3.q0 = true;
                            wx5Var3.d0(0.0f, pm.M(-8.0f));
                            wx5Var3.i0 = true;
                            wx5Var3.p = new po1(wx5Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(kh9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    sh9 sh9Var3 = sh9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj).document.id));
                                            Integer num2 = (Integer) sh9Var3.d.p.get(Long.valueOf(((vwc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj).backdrop_id));
                                            Integer num4 = (Integer) sh9Var3.d.q.get(Integer.valueOf(((twc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj).document.id));
                                            Integer num6 = (Integer) sh9Var3.d.r.get(Long.valueOf(((zwc) obj2).document.id));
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
                            int i4 = th9Var.a;
                            rjf rjfVar3 = new rjf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.mh9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            wjf wjfVar3 = new wjf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    wx5 wx5Var22 = wx5Var3;
                                    sh9 sh9Var3 = sh9Var2;
                                    aff affVar = (aff) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((vwc) affVar.H).document.id;
                                            HashSet hashSet = sh9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            kh9 kh9Var22 = sh9Var3.d;
                                            kh9.A(hashSet, valueOf, kh9Var22.h.size());
                                            kh9Var22.s();
                                            wx5Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((twc) affVar.H).backdrop_id;
                                            HashSet hashSet2 = sh9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            kh9 kh9Var32 = sh9Var3.d;
                                            kh9.A(hashSet2, valueOf2, kh9Var32.i.size());
                                            kh9Var32.s();
                                            wx5Var22.v();
                                            return;
                                        default:
                                            long j2 = ((zwc) affVar.H).document.id;
                                            HashSet hashSet3 = sh9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            kh9 kh9Var4 = sh9Var3.d;
                                            kh9.A(hashSet3, valueOf3, kh9Var4.j.size());
                                            kh9Var4.s();
                                            wx5Var22.v();
                                            return;
                                    }
                                }
                            };
                            wue wueVar3 = th9Var.K0;
                            Context context4 = context;
                            l44 l44Var3 = new l44(context4, i4, 0, false, rjfVar3, wjfVar3, null, wueVar3, (byte) 4);
                            l44Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            bwe.s(imageView3, ave.z8, th9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, g2i.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            xv3 xv3Var3 = new xv3(context4, th9Var.K0);
                            xv3Var3.setTextSize(1, 16.0f);
                            xv3Var3.setInputType(573441);
                            xv3Var3.setRawInputType(573441);
                            bwe.D(xv3Var3, ave.u6, th9Var.K0);
                            bwe.l(xv3Var3, 30, ave.A6, th9Var.K0);
                            xv3Var3.setCursorSize(pm.M(19.0f));
                            xv3Var3.setCursorWidth(1.5f);
                            xv3Var3.setHint(rf6.M0(2131749875, null));
                            bwe.X(xv3Var3, ave.y8, th9Var.K0);
                            xv3Var3.setBackground(null);
                            frameLayout3.addView(xv3Var3, g2i.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            xv3Var3.addTextChangedListener(new m00(strArr3, l44Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                wx5Var3.r(frameLayout3, g2i.o(-1, 44));
                                wx5Var3.k();
                            }
                            if (!kh9Var3.o.isEmpty()) {
                                wx5Var3.b(2131232372, rf6.M0(2131745193, null), new oh9(sh9Var2, (byte) 2), false);
                            }
                            wx5Var3.q(l44Var3);
                            wx5Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        va5 va5Var = new va5(3);
        va5Var.O = new rv(this, (byte) 18);
        this.m1.setLayoutManager(va5Var);
        this.m1.setOnItemClickListener(new ga8(this, sh9Var, (byte) 25));
        this.m1.setPadding(pm.M(8.0f) + this.v0, 0, pm.M(8.0f) + this.v0, 0);
        this.m1.setOnScrollListener(new q87(this, (byte) 18));
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.m1.setItemAnimator(ad3Var);
        this.m1.setItemSelectorColorProvider(new h58((byte) 28));
        lwa lwaVar = new lwa(context);
        this.Y1 = lwaVar;
        int M = pm.M(20.0f);
        int M2 = pm.M(9.0f);
        lwaVar.h = M;
        lwaVar.n = M2;
        lwaVar.setRoundRadius(pm.M(22.0f));
        lwaVar.setFullRect(true);
        pm.o2(new pk9(lwaVar, (byte) 12), 12.0f, 12, new ArrayList());
        lwaVar.setPivotY(0.0f);
        this.c.addView(lwaVar, g2i.e(-1, -2, 55));
        this.g2.O(false);
        sh9Var.h = new ph9(this, (byte) 1);
    }

    @Override
    public final qb9 B0(rb9 rb9Var) {
        zb zbVar = new zb(this, rb9Var, getContext(), this.a, new un8(this, (byte) 11), this.K0, (byte) 3);
        this.g2 = zbVar;
        return zbVar;
    }

    @Override
    public final CharSequence E0() {
        String str = this.R1;
        if (str != null) {
            return str;
        }
        return rf6.M0(2131749634, null);
    }

    @Override
    public final void K0(float f) {
        float y = this.b.getY() + f;
        lwa lwaVar = this.Y1;
        float measuredHeight = y - lwaVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + pm.M(8.0f)) / lwaVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / pm.O(128.0f))));
        }
        lwaVar.setScaleX(l);
        lwaVar.setScaleY(l);
        lwaVar.setAlpha(pm.B1(l, 0.5f, 1.0f));
        lwaVar.setTranslationY(measuredHeight);
    }

    public final void U0() {
        int U;
        aff G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            rb9 rb9Var = this.m1;
            if (i >= rb9Var.getChildCount()) {
                break;
            }
            View childAt = rb9Var.getChildAt(i);
            if ((childAt instanceof zm4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.g2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        sh9 sh9Var = this.S1;
        if (z) {
            sh9Var.c.a();
        }
        if (z2) {
            sh9Var.d.r(false);
        }
    }
}
