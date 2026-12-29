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
public final class gn9 extends d01 {
    public static final int i2 = 0;
    public final String R1;
    public final fn9 S1;
    public final HorizontalScrollView T1;
    public final mm9 U1;
    public final mm9 V1;
    public final mm9 W1;
    public final mm9 X1;
    public final f3b Y1;
    public boolean Z1;
    public m1b a2;
    public f1b b2;
    public a82 c2;
    public tp1 d2;
    public final HashSet e2;
    public boolean f2;
    public xb g2;
    public boolean h2;

    public gn9(final Context context, String str, final fn9 fn9Var) {
        super(2, (ule) null, context, false);
        this.e2 = new HashSet();
        this.D1 = nm.M(12.0f);
        D();
        this.R1 = str;
        this.S1 = fn9Var;
        this.n1.setTitle(F0());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(nm.M(11.0f), nm.M(6.0f), nm.M(11.0f), nm.M(6.0f));
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        linearLayout.setClipToPadding(false);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.T1 = horizontalScrollView;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        horizontalScrollView.setClipChildren(false);
        horizontalScrollView.setClipToPadding(false);
        horizontalScrollView.addView(linearLayout);
        mm9 mm9Var = new mm9(context, this.K0);
        this.U1 = mm9Var;
        mm9Var.setSorting(fn9Var.d.s);
        linearLayout.addView(mm9Var, euh.t(-2, -2, 16, 0, 0, 6, 0));
        mm9Var.setOnClickListener(new rz8(this, fn9Var, (byte) 7));
        mm9 mm9Var2 = new mm9(context, this.K0);
        this.V1 = mm9Var2;
        mm9Var2.setValue(fj6.M0(2131750267, null));
        linearLayout.addView(mm9Var2, euh.t(-2, -2, 16, 0, 0, 6, 0));
        mm9Var2.setOnClickListener(new View.OnClickListener(this) {
            public final gn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final fn9 fn9Var2 = fn9Var;
                gn9 gn9Var = this.b;
                switch (b) {
                    case 0:
                        xm9 xm9Var = fn9Var2.d;
                        if (!xm9Var.h.isEmpty()) {
                            final h16 h16Var = new h16(gn9Var.c, gn9Var.K0, gn9Var.V1, false, true, false);
                            h16Var.t = false;
                            h16Var.q0 = true;
                            h16Var.d0(0.0f, nm.M(-8.0f));
                            h16Var.i0 = true;
                            h16Var.p = new hp1(h16Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(xm9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i = gn9Var.a;
                            nbf nbfVar = new nbf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            sbf sbfVar = new sbf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    h16 h16Var2 = h16Var;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var2 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var2.h.size());
                                            xm9Var2.s();
                                            h16Var2.v();
                                            return;
                                        case 1:
                                            int i3 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i3);
                                            xm9 xm9Var3 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var3.i.size());
                                            xm9Var3.s();
                                            h16Var2.v();
                                            return;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var2.v();
                                            return;
                                    }
                                }
                            };
                            ule uleVar = gn9Var.K0;
                            Context context2 = context;
                            j64 j64Var = new j64(context2, i, 0, false, nbfVar, sbfVar, null, uleVar, (byte) 2);
                            j64Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            ane.s(imageView, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var = new ox3(context2, gn9Var.K0);
                            ox3Var.setTextSize(1, 16.0f);
                            ox3Var.setInputType(573441);
                            ox3Var.setRawInputType(573441);
                            ane.D(ox3Var, yle.u6, gn9Var.K0);
                            ane.l(ox3Var, 30, yle.A6, gn9Var.K0);
                            ox3Var.setCursorSize(nm.M(19.0f));
                            ox3Var.setCursorWidth(1.5f);
                            ox3Var.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var, yle.y8, gn9Var.K0);
                            ox3Var.setBackground(null);
                            frameLayout.addView(ox3Var, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var.addTextChangedListener(new q00(strArr, j64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                h16Var.r(frameLayout, euh.o(-1, 44));
                                h16Var.k();
                            }
                            if (!xm9Var.m.isEmpty()) {
                                h16Var.b(2131232372, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 0), false);
                            }
                            h16Var.q(j64Var);
                            h16Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        xm9 xm9Var2 = fn9Var2.d;
                        if (!xm9Var2.i.isEmpty()) {
                            final h16 h16Var2 = new h16(gn9Var.c, gn9Var.K0, gn9Var.W1, false, true, false);
                            h16Var2.t = false;
                            h16Var2.q0 = true;
                            h16Var2.d0(0.0f, nm.M(-8.0f));
                            h16Var2.i0 = true;
                            h16Var2.p = new hp1(h16Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(xm9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i3 = gn9Var.a;
                            nbf nbfVar2 = new nbf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            sbf sbfVar2 = new sbf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    h16 h16Var22 = h16Var2;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var3 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var3.i.size());
                                            xm9Var3.s();
                                            h16Var22.v();
                                            return;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            return;
                                    }
                                }
                            };
                            ule uleVar2 = gn9Var.K0;
                            Context context3 = context;
                            j64 j64Var2 = new j64(context3, i3, 0, false, nbfVar2, sbfVar2, null, uleVar2, (byte) 3);
                            j64Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            ane.s(imageView2, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var2 = new ox3(context3, gn9Var.K0);
                            ox3Var2.setTextSize(1, 16.0f);
                            ox3Var2.setInputType(573441);
                            ox3Var2.setRawInputType(573441);
                            ane.D(ox3Var2, yle.u6, gn9Var.K0);
                            ane.l(ox3Var2, 30, yle.A6, gn9Var.K0);
                            ox3Var2.setCursorSize(nm.M(19.0f));
                            ox3Var2.setCursorWidth(1.5f);
                            ox3Var2.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var2, yle.y8, gn9Var.K0);
                            ox3Var2.setBackground(null);
                            frameLayout2.addView(ox3Var2, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var2.addTextChangedListener(new q00(strArr2, j64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                h16Var2.r(frameLayout2, euh.o(-1, 44));
                                h16Var2.k();
                            }
                            if (!xm9Var2.n.isEmpty()) {
                                h16Var2.b(2131232372, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 1), false);
                            }
                            h16Var2.q(j64Var2);
                            h16Var2.c0();
                            return;
                        }
                        return;
                    default:
                        xm9 xm9Var3 = fn9Var2.d;
                        if (!xm9Var3.j.isEmpty()) {
                            final h16 h16Var3 = new h16(gn9Var.c, gn9Var.K0, gn9Var.X1, false, true, false);
                            h16Var3.t = false;
                            h16Var3.q0 = true;
                            h16Var3.d0(0.0f, nm.M(-8.0f));
                            h16Var3.i0 = true;
                            h16Var3.p = new hp1(h16Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(xm9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i4 = gn9Var.a;
                            nbf nbfVar3 = new nbf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            sbf sbfVar3 = new sbf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    h16 h16Var22 = h16Var3;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            return;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            return;
                                    }
                                }
                            };
                            ule uleVar3 = gn9Var.K0;
                            Context context4 = context;
                            j64 j64Var3 = new j64(context4, i4, 0, false, nbfVar3, sbfVar3, null, uleVar3, (byte) 4);
                            j64Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            ane.s(imageView3, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var3 = new ox3(context4, gn9Var.K0);
                            ox3Var3.setTextSize(1, 16.0f);
                            ox3Var3.setInputType(573441);
                            ox3Var3.setRawInputType(573441);
                            ane.D(ox3Var3, yle.u6, gn9Var.K0);
                            ane.l(ox3Var3, 30, yle.A6, gn9Var.K0);
                            ox3Var3.setCursorSize(nm.M(19.0f));
                            ox3Var3.setCursorWidth(1.5f);
                            ox3Var3.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var3, yle.y8, gn9Var.K0);
                            ox3Var3.setBackground(null);
                            frameLayout3.addView(ox3Var3, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var3.addTextChangedListener(new q00(strArr3, j64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                h16Var3.r(frameLayout3, euh.o(-1, 44));
                                h16Var3.k();
                            }
                            if (!xm9Var3.o.isEmpty()) {
                                h16Var3.b(2131232372, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 2), false);
                            }
                            h16Var3.q(j64Var3);
                            h16Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        mm9 mm9Var3 = new mm9(context, this.K0);
        this.W1 = mm9Var3;
        mm9Var3.setValue(fj6.M0(2131750268, null));
        linearLayout.addView(mm9Var3, euh.t(-2, -2, 16, 0, 0, 6, 0));
        mm9Var3.setOnClickListener(new View.OnClickListener(this) {
            public final gn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final fn9 fn9Var2 = fn9Var;
                gn9 gn9Var = this.b;
                switch (b) {
                    case 0:
                        xm9 xm9Var = fn9Var2.d;
                        if (!xm9Var.h.isEmpty()) {
                            final h16 h16Var = new h16(gn9Var.c, gn9Var.K0, gn9Var.V1, false, true, false);
                            h16Var.t = false;
                            h16Var.q0 = true;
                            h16Var.d0(0.0f, nm.M(-8.0f));
                            h16Var.i0 = true;
                            h16Var.p = new hp1(h16Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(xm9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i = gn9Var.a;
                            nbf nbfVar = new nbf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            sbf sbfVar = new sbf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    h16 h16Var22 = h16Var;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            return;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            return;
                                    }
                                }
                            };
                            ule uleVar = gn9Var.K0;
                            Context context2 = context;
                            j64 j64Var = new j64(context2, i, 0, false, nbfVar, sbfVar, null, uleVar, (byte) 2);
                            j64Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            ane.s(imageView, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var = new ox3(context2, gn9Var.K0);
                            ox3Var.setTextSize(1, 16.0f);
                            ox3Var.setInputType(573441);
                            ox3Var.setRawInputType(573441);
                            ane.D(ox3Var, yle.u6, gn9Var.K0);
                            ane.l(ox3Var, 30, yle.A6, gn9Var.K0);
                            ox3Var.setCursorSize(nm.M(19.0f));
                            ox3Var.setCursorWidth(1.5f);
                            ox3Var.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var, yle.y8, gn9Var.K0);
                            ox3Var.setBackground(null);
                            frameLayout.addView(ox3Var, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var.addTextChangedListener(new q00(strArr, j64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                h16Var.r(frameLayout, euh.o(-1, 44));
                                h16Var.k();
                            }
                            if (!xm9Var.m.isEmpty()) {
                                h16Var.b(2131232372, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 0), false);
                            }
                            h16Var.q(j64Var);
                            h16Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        xm9 xm9Var2 = fn9Var2.d;
                        if (!xm9Var2.i.isEmpty()) {
                            final h16 h16Var2 = new h16(gn9Var.c, gn9Var.K0, gn9Var.W1, false, true, false);
                            h16Var2.t = false;
                            h16Var2.q0 = true;
                            h16Var2.d0(0.0f, nm.M(-8.0f));
                            h16Var2.i0 = true;
                            h16Var2.p = new hp1(h16Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(xm9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i3 = gn9Var.a;
                            nbf nbfVar2 = new nbf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            sbf sbfVar2 = new sbf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    h16 h16Var22 = h16Var2;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            return;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            return;
                                    }
                                }
                            };
                            ule uleVar2 = gn9Var.K0;
                            Context context3 = context;
                            j64 j64Var2 = new j64(context3, i3, 0, false, nbfVar2, sbfVar2, null, uleVar2, (byte) 3);
                            j64Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            ane.s(imageView2, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var2 = new ox3(context3, gn9Var.K0);
                            ox3Var2.setTextSize(1, 16.0f);
                            ox3Var2.setInputType(573441);
                            ox3Var2.setRawInputType(573441);
                            ane.D(ox3Var2, yle.u6, gn9Var.K0);
                            ane.l(ox3Var2, 30, yle.A6, gn9Var.K0);
                            ox3Var2.setCursorSize(nm.M(19.0f));
                            ox3Var2.setCursorWidth(1.5f);
                            ox3Var2.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var2, yle.y8, gn9Var.K0);
                            ox3Var2.setBackground(null);
                            frameLayout2.addView(ox3Var2, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var2.addTextChangedListener(new q00(strArr2, j64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                h16Var2.r(frameLayout2, euh.o(-1, 44));
                                h16Var2.k();
                            }
                            if (!xm9Var2.n.isEmpty()) {
                                h16Var2.b(2131232372, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 1), false);
                            }
                            h16Var2.q(j64Var2);
                            h16Var2.c0();
                            return;
                        }
                        return;
                    default:
                        xm9 xm9Var3 = fn9Var2.d;
                        if (!xm9Var3.j.isEmpty()) {
                            final h16 h16Var3 = new h16(gn9Var.c, gn9Var.K0, gn9Var.X1, false, true, false);
                            h16Var3.t = false;
                            h16Var3.q0 = true;
                            h16Var3.d0(0.0f, nm.M(-8.0f));
                            h16Var3.i0 = true;
                            h16Var3.p = new hp1(h16Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(xm9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i4 = gn9Var.a;
                            nbf nbfVar3 = new nbf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            sbf sbfVar3 = new sbf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    h16 h16Var22 = h16Var3;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            return;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            return;
                                    }
                                }
                            };
                            ule uleVar3 = gn9Var.K0;
                            Context context4 = context;
                            j64 j64Var3 = new j64(context4, i4, 0, false, nbfVar3, sbfVar3, null, uleVar3, (byte) 4);
                            j64Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            ane.s(imageView3, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var3 = new ox3(context4, gn9Var.K0);
                            ox3Var3.setTextSize(1, 16.0f);
                            ox3Var3.setInputType(573441);
                            ox3Var3.setRawInputType(573441);
                            ane.D(ox3Var3, yle.u6, gn9Var.K0);
                            ane.l(ox3Var3, 30, yle.A6, gn9Var.K0);
                            ox3Var3.setCursorSize(nm.M(19.0f));
                            ox3Var3.setCursorWidth(1.5f);
                            ox3Var3.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var3, yle.y8, gn9Var.K0);
                            ox3Var3.setBackground(null);
                            frameLayout3.addView(ox3Var3, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var3.addTextChangedListener(new q00(strArr3, j64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                h16Var3.r(frameLayout3, euh.o(-1, 44));
                                h16Var3.k();
                            }
                            if (!xm9Var3.o.isEmpty()) {
                                h16Var3.b(2131232372, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 2), false);
                            }
                            h16Var3.q(j64Var3);
                            h16Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        mm9 mm9Var4 = new mm9(context, this.K0);
        this.X1 = mm9Var4;
        mm9Var4.setValue(fj6.M0(2131750260, null));
        linearLayout.addView(mm9Var4, euh.t(-2, -2, 16, 0, 0, 0, 0));
        mm9Var4.setOnClickListener(new View.OnClickListener(this) {
            public final gn9 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r4;
                final fn9 fn9Var2 = fn9Var;
                gn9 gn9Var = this.b;
                switch (b) {
                    case 0:
                        xm9 xm9Var = fn9Var2.d;
                        if (!xm9Var.h.isEmpty()) {
                            final h16 h16Var = new h16(gn9Var.c, gn9Var.K0, gn9Var.V1, false, true, false);
                            h16Var.t = false;
                            h16Var.q0 = true;
                            h16Var.d0(0.0f, nm.M(-8.0f));
                            h16Var.i0 = true;
                            h16Var.p = new hp1(h16Var, (byte) 6);
                            final String[] strArr = {""};
                            final ArrayList arrayList = new ArrayList(xm9Var.h);
                            Collections.sort(arrayList, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i = gn9Var.a;
                            nbf nbfVar = new nbf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            sbf sbfVar = new sbf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    h16 h16Var22 = h16Var;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            return;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            return;
                                    }
                                }
                            };
                            ule uleVar = gn9Var.K0;
                            Context context2 = context;
                            j64 j64Var = new j64(context2, i, 0, false, nbfVar, sbfVar, null, uleVar, (byte) 2);
                            j64Var.j3.r = false;
                            FrameLayout frameLayout = new FrameLayout(context2);
                            ImageView imageView = new ImageView(context2);
                            imageView.setScaleType(ImageView.ScaleType.CENTER);
                            imageView.setImageResource(2131232769);
                            ane.s(imageView, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout.addView(imageView, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var = new ox3(context2, gn9Var.K0);
                            ox3Var.setTextSize(1, 16.0f);
                            ox3Var.setInputType(573441);
                            ox3Var.setRawInputType(573441);
                            ane.D(ox3Var, yle.u6, gn9Var.K0);
                            ane.l(ox3Var, 30, yle.A6, gn9Var.K0);
                            ox3Var.setCursorSize(nm.M(19.0f));
                            ox3Var.setCursorWidth(1.5f);
                            ox3Var.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var, yle.y8, gn9Var.K0);
                            ox3Var.setBackground(null);
                            frameLayout.addView(ox3Var, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var.addTextChangedListener(new q00(strArr, j64Var, false, (byte) 11));
                            if (arrayList.size() > 8) {
                                h16Var.r(frameLayout, euh.o(-1, 44));
                                h16Var.k();
                            }
                            if (!xm9Var.m.isEmpty()) {
                                h16Var.b(2131232372, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 0), false);
                            }
                            h16Var.q(j64Var);
                            h16Var.c0();
                            return;
                        }
                        return;
                    case 1:
                        xm9 xm9Var2 = fn9Var2.d;
                        if (!xm9Var2.i.isEmpty()) {
                            final h16 h16Var2 = new h16(gn9Var.c, gn9Var.K0, gn9Var.W1, false, true, false);
                            h16Var2.t = false;
                            h16Var2.q0 = true;
                            h16Var2.d0(0.0f, nm.M(-8.0f));
                            h16Var2.i0 = true;
                            h16Var2.p = new hp1(h16Var2, (byte) 4);
                            final String[] strArr2 = {""};
                            final ArrayList arrayList2 = new ArrayList(xm9Var2.i);
                            Collections.sort(arrayList2, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i3 = gn9Var.a;
                            nbf nbfVar2 = new nbf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            sbf sbfVar2 = new sbf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    h16 h16Var22 = h16Var2;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            return;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            return;
                                    }
                                }
                            };
                            ule uleVar2 = gn9Var.K0;
                            Context context3 = context;
                            j64 j64Var2 = new j64(context3, i3, 0, false, nbfVar2, sbfVar2, null, uleVar2, (byte) 3);
                            j64Var2.j3.r = false;
                            FrameLayout frameLayout2 = new FrameLayout(context3);
                            ImageView imageView2 = new ImageView(context3);
                            imageView2.setScaleType(ImageView.ScaleType.CENTER);
                            imageView2.setImageResource(2131232769);
                            ane.s(imageView2, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout2.addView(imageView2, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var2 = new ox3(context3, gn9Var.K0);
                            ox3Var2.setTextSize(1, 16.0f);
                            ox3Var2.setInputType(573441);
                            ox3Var2.setRawInputType(573441);
                            ane.D(ox3Var2, yle.u6, gn9Var.K0);
                            ane.l(ox3Var2, 30, yle.A6, gn9Var.K0);
                            ox3Var2.setCursorSize(nm.M(19.0f));
                            ox3Var2.setCursorWidth(1.5f);
                            ox3Var2.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var2, yle.y8, gn9Var.K0);
                            ox3Var2.setBackground(null);
                            frameLayout2.addView(ox3Var2, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var2.addTextChangedListener(new q00(strArr2, j64Var2, false, (byte) 12));
                            if (arrayList2.size() > 8) {
                                h16Var2.r(frameLayout2, euh.o(-1, 44));
                                h16Var2.k();
                            }
                            if (!xm9Var2.n.isEmpty()) {
                                h16Var2.b(2131232372, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 1), false);
                            }
                            h16Var2.q(j64Var2);
                            h16Var2.c0();
                            return;
                        }
                        return;
                    default:
                        xm9 xm9Var3 = fn9Var2.d;
                        if (!xm9Var3.j.isEmpty()) {
                            final h16 h16Var3 = new h16(gn9Var.c, gn9Var.K0, gn9Var.X1, false, true, false);
                            h16Var3.t = false;
                            h16Var3.q0 = true;
                            h16Var3.d0(0.0f, nm.M(-8.0f));
                            h16Var3.i0 = true;
                            h16Var3.p = new hp1(h16Var3, (byte) 5);
                            final String[] strArr3 = {""};
                            final ArrayList arrayList3 = new ArrayList(xm9Var3.j);
                            Collections.sort(arrayList3, new Comparator() {
                                @Override
                                public final int compare(Object obj, Object obj2) {
                                    byte b2 = r2;
                                    fn9 fn9Var3 = fn9Var2;
                                    switch (b2) {
                                        case 0:
                                            Integer num = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj).document.id));
                                            Integer num2 = (Integer) fn9Var3.d.p.get(Long.valueOf(((lsc) obj2).document.id));
                                            if (num == null) {
                                                return 1;
                                            }
                                            if (num2 == null) {
                                                return -1;
                                            }
                                            return num2.intValue() - num.intValue();
                                        case 1:
                                            Integer num3 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj).backdrop_id));
                                            Integer num4 = (Integer) fn9Var3.d.q.get(Integer.valueOf(((jsc) obj2).backdrop_id));
                                            if (num3 == null) {
                                                return 1;
                                            }
                                            if (num4 == null) {
                                                return -1;
                                            }
                                            return num4.intValue() - num3.intValue();
                                        default:
                                            Integer num5 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj).document.id));
                                            Integer num6 = (Integer) fn9Var3.d.r.get(Long.valueOf(((psc) obj2).document.id));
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
                            int i4 = gn9Var.a;
                            nbf nbfVar3 = new nbf() {
                                @Override
                                public final void a(java.lang.Object r18, java.lang.Object r19) {
                                    throw new UnsupportedOperationException("Method not decompiled: defpackage.zm9.a(java.lang.Object, java.lang.Object):void");
                                }
                            };
                            sbf sbfVar3 = new sbf() {
                                @Override
                                public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
                                    byte b2 = r3;
                                    h16 h16Var22 = h16Var3;
                                    fn9 fn9Var3 = fn9Var2;
                                    v6f v6fVar = (v6f) obj;
                                    View view2 = (View) obj2;
                                    Integer num = (Integer) number;
                                    Float f = (Float) serializable;
                                    Float f2 = (Float) serializable2;
                                    switch (b2) {
                                        case 0:
                                            long j = ((lsc) v6fVar.H).document.id;
                                            HashSet hashSet = fn9Var3.d.m;
                                            Long valueOf = Long.valueOf(j);
                                            xm9 xm9Var22 = fn9Var3.d;
                                            xm9.A(hashSet, valueOf, xm9Var22.h.size());
                                            xm9Var22.s();
                                            h16Var22.v();
                                            return;
                                        case 1:
                                            int i32 = ((jsc) v6fVar.H).backdrop_id;
                                            HashSet hashSet2 = fn9Var3.d.n;
                                            Integer valueOf2 = Integer.valueOf(i32);
                                            xm9 xm9Var32 = fn9Var3.d;
                                            xm9.A(hashSet2, valueOf2, xm9Var32.i.size());
                                            xm9Var32.s();
                                            h16Var22.v();
                                            return;
                                        default:
                                            long j2 = ((psc) v6fVar.H).document.id;
                                            HashSet hashSet3 = fn9Var3.d.o;
                                            Long valueOf3 = Long.valueOf(j2);
                                            xm9 xm9Var4 = fn9Var3.d;
                                            xm9.A(hashSet3, valueOf3, xm9Var4.j.size());
                                            xm9Var4.s();
                                            h16Var22.v();
                                            return;
                                    }
                                }
                            };
                            ule uleVar3 = gn9Var.K0;
                            Context context4 = context;
                            j64 j64Var3 = new j64(context4, i4, 0, false, nbfVar3, sbfVar3, null, uleVar3, (byte) 4);
                            j64Var3.j3.r = false;
                            FrameLayout frameLayout3 = new FrameLayout(context4);
                            ImageView imageView3 = new ImageView(context4);
                            imageView3.setScaleType(ImageView.ScaleType.CENTER);
                            imageView3.setImageResource(2131232769);
                            ane.s(imageView3, yle.z8, gn9Var.K0, PorterDuff.Mode.SRC_IN);
                            frameLayout3.addView(imageView3, euh.d(24, 24.0f, 19, 10.0f, 0.0f, 0.0f, 0.0f));
                            ox3 ox3Var3 = new ox3(context4, gn9Var.K0);
                            ox3Var3.setTextSize(1, 16.0f);
                            ox3Var3.setInputType(573441);
                            ox3Var3.setRawInputType(573441);
                            ane.D(ox3Var3, yle.u6, gn9Var.K0);
                            ane.l(ox3Var3, 30, yle.A6, gn9Var.K0);
                            ox3Var3.setCursorSize(nm.M(19.0f));
                            ox3Var3.setCursorWidth(1.5f);
                            ox3Var3.setHint(fj6.M0(2131749875, null));
                            ane.X(ox3Var3, yle.y8, gn9Var.K0);
                            ox3Var3.setBackground(null);
                            frameLayout3.addView(ox3Var3, euh.d(-1, -2.0f, 19, 43.0f, 0.0f, 8.0f, 0.0f));
                            ox3Var3.addTextChangedListener(new q00(strArr3, j64Var3, false, (byte) 13));
                            if (arrayList3.size() > 8) {
                                h16Var3.r(frameLayout3, euh.o(-1, 44));
                                h16Var3.k();
                            }
                            if (!xm9Var3.o.isEmpty()) {
                                h16Var3.b(2131232372, fj6.M0(2131745193, null), new bn9(fn9Var2, (byte) 2), false);
                            }
                            h16Var3.q(j64Var3);
                            h16Var3.c0();
                            return;
                        }
                        return;
                }
            }
        });
        getContext();
        pd5 pd5Var = new pd5(3);
        pd5Var.O = new ts0(this, (byte) 16);
        this.m1.setLayoutManager(pd5Var);
        this.m1.setOnItemClickListener(new ve8(this, fn9Var, (byte) 26));
        this.m1.setPadding(nm.M(8.0f) + this.v0, 0, nm.M(8.0f) + this.v0, 0);
        this.m1.setOnScrollListener(new xd7(this, (byte) 17));
        re3 re3Var = new re3();
        re3Var.m = false;
        re3Var.C = false;
        re3Var.o(i63.h);
        re3Var.n(350L);
        this.m1.setItemAnimator(re3Var);
        this.m1.setItemSelectorColorProvider(new s98((byte) 28));
        f3b f3bVar = new f3b(context);
        this.Y1 = f3bVar;
        int M = nm.M(20.0f);
        int M2 = nm.M(9.0f);
        f3bVar.h = M;
        f3bVar.n = M2;
        f3bVar.setRoundRadius(nm.M(22.0f));
        f3bVar.setFullRect(true);
        nm.o2(new fq9(f3bVar, (byte) 12), 12.0f, 12, new ArrayList());
        f3bVar.setPivotY(0.0f);
        this.c.addView(f3bVar, euh.e(-1, -2, 55));
        this.g2.O(false);
        fn9Var.h = new cn9(this, (byte) 1);
    }

    @Override
    public final bh9 C0(ch9 ch9Var) {
        xb xbVar = new xb(this, ch9Var, getContext(), this.a, new ps8(this, (byte) 11), this.K0, (byte) 3);
        this.g2 = xbVar;
        return xbVar;
    }

    @Override
    public final CharSequence F0() {
        String str = this.R1;
        if (str != null) {
            return str;
        }
        return fj6.M0(2131749634, null);
    }

    @Override
    public final void K0(float f) {
        float y = this.b.getY() + f;
        f3b f3bVar = this.Y1;
        float measuredHeight = y - f3bVar.getMeasuredHeight();
        float l = 1.0f - Utilities.l(Math.max(0.0f, (-measuredHeight) + nm.M(8.0f)) / f3bVar.getMeasuredHeight());
        float height = this.c.getHeight() / 2.0f;
        if (measuredHeight > height) {
            l = Math.min(l, Utilities.l(1.0f - ((measuredHeight - height) / nm.O(128.0f))));
        }
        f3bVar.setScaleX(l);
        f3bVar.setScaleY(l);
        f3bVar.setAlpha(nm.B1(l, 0.5f, 1.0f));
        f3bVar.setTranslationY(measuredHeight);
    }

    public final void U0() {
        int U;
        v6f G;
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (true) {
            ch9 ch9Var = this.m1;
            if (i >= ch9Var.getChildCount()) {
                break;
            }
            View childAt = ch9Var.getChildAt(i);
            if ((childAt instanceof lp4) && (U = RecyclerView.U(childAt) - 1) >= 0 && (G = this.g2.G(U)) != null) {
                if (G.d < 10) {
                    z = true;
                } else {
                    z2 = true;
                }
            }
            i++;
        }
        fn9 fn9Var = this.S1;
        if (z) {
            fn9Var.c.a();
        }
        if (z2) {
            fn9Var.d.r(false);
        }
    }
}
