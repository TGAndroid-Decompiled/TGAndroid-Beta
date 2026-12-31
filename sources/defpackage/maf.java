package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.LocalTranslate.LocalTranslate;
public final class maf extends FrameLayout {
    public final ImageView a;
    public final ImageView b;
    public final ky0 c;
    public final nve d;
    public final TextView e;
    public final iaf f;
    public final View h;
    public final View n;
    public final paf r;

    public maf(paf pafVar, Context context) {
        super(context);
        int i;
        int i2;
        int i3;
        this.r = pafVar;
        View view = new View(context);
        this.h = view;
        int i4 = ave.b5;
        wue wueVar = pafVar.K0;
        String str = pafVar.s1;
        bwe.h(i4, wueVar, view);
        addView(view, g2i.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setImageResource(2131231249);
        int i5 = ave.d5;
        wue wueVar2 = pafVar.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        bwe.s(imageView, i5, wueVar2, mode);
        int i6 = ave.c6;
        rq9 d0 = ave.d0(ave.u0(i6, pafVar.K0), 1, -1);
        xve M = bwe.M(i6);
        wue wueVar3 = pafVar.K0;
        imageView.setBackground(d0);
        bwe.j(imageView, d0, null, M, wueVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final maf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                boolean z;
                String str2;
                int measuredHeight;
                boolean z2;
                boolean z3;
                String[] l0;
                byte b = r2;
                maf mafVar = this.b;
                switch (b) {
                    case 0:
                        mafVar.r.dismiss();
                        return;
                    case 1:
                        paf pafVar2 = mafVar.r;
                        e eVar = pafVar2.L1;
                        if (eVar == null) {
                            eVar = LaunchActivity.T();
                        }
                        pafVar2.dismiss();
                        if (eVar != null) {
                            eVar.presentFragment(new ute());
                            return;
                        }
                        return;
                    default:
                        maf mafVar2 = this.b;
                        iaf iafVar = mafVar2.f;
                        paf pafVar3 = mafVar2.r;
                        String str3 = pafVar3.s1;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(mafVar2.getContext(), null);
                        int M2 = pm.M(22.0f);
                        Paint paint = new Paint(1);
                        paint.setShadowLayer(pm.O(4.0f), 0.0f, 0.0f, 637534208);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(new kaf(mafVar2, paint, M2));
                        View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.getChildAt(0);
                        childAt.setOutlineProvider(new laf(M2));
                        childAt.setClipToOutline(true);
                        Runnable[] runnableArr = new Runnable[1];
                        if (LocalTranslate.g() && pafVar3.p1 == null && !pafVar3.o1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList = new ArrayList();
                        if (z) {
                            String i7 = LocalTranslate.i(str3);
                            for (String str4 : ute.l0(mafVar2.getContext(), pafVar3.a)) {
                                if (!str4.equals(i7)) {
                                    arrayList.add(str4);
                                }
                            }
                        } else {
                            List list = ecf.W;
                            ArrayList arrayList2 = new ArrayList(rf6.D0().N.values());
                            int i8 = 0;
                            while (i8 < arrayList2.size()) {
                                of6 of6Var = (of6) arrayList2.get(i8);
                                if (of6Var == null || (((str2 = of6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(of6Var.d))) {
                                    arrayList2.remove(i8);
                                    i8--;
                                }
                                i8++;
                            }
                            Collections.sort(arrayList2, new z26(rf6.D0().B, (byte) 1));
                            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                                of6 of6Var2 = (of6) arrayList2.get(i9);
                                String str5 = of6Var2.f;
                                if (str5 != null && !str5.equals(str3) && "remote".equals(of6Var2.d) && !arrayList.contains(str5)) {
                                    TextUtils.equals(pafVar3.t1, str5);
                                    arrayList.add(str5);
                                }
                            }
                        }
                        String str6 = pafVar3.t1;
                        if (z) {
                            str6 = LocalTranslate.i(str6);
                        }
                        String str7 = str6;
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            String str8 = (String) arrayList.get(i10);
                            Context context2 = mafVar2.getContext();
                            if (i10 == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i10 == arrayList.size() - 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            c8 c8Var = new c8(2, pafVar3.K0, context2, z2, z3);
                            if (z) {
                                paf.O0(c8Var, str8, cf6.w(cf6.v(str8), str8));
                                long m = cf6.m(cf6.u(str8));
                                if (m > 0) {
                                    c8Var.setItemHeight(56);
                                    c8Var.setSubtext(rlf.b(m));
                                    c8Var.getSubtextView().setPadding(0, 0, 0, 0);
                                }
                            } else {
                                c8Var.setText(paf.A0(paf.H0(str8, null, null)));
                            }
                            c8Var.setChecked(TextUtils.equals(str7, str8));
                            c8Var.setOnClickListener(new vh(mafVar2, runnableArr, str7, str8, (byte) 18));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(pm.M(5.0f));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new ip1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        iafVar.getLocationInWindow(iArr);
                        Point point = pm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i11 = iArr[1];
                        if (i11 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = pm.M(8.0f) + (i11 - measuredHeight2);
                        } else {
                            measuredHeight = (iafVar.getMeasuredHeight() + i11) - pm.M(8.0f);
                        }
                        o8Var.showAtLocation(pafVar3.b, 51, iArr[0] - pm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, g2i.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        ky0 ky0Var = new ky0((byte) 8, context, this);
        this.c = ky0Var;
        bwe.X(ky0Var, i5, pafVar.K0);
        ky0Var.setTextSize(1, 20.0f);
        ky0Var.setTypeface(pm.o());
        ky0Var.setText(rf6.M0(2131753720, null));
        ky0Var.setPivotX(0.0f);
        ky0Var.setPivotY(0.0f);
        addView(ky0Var, g2i.d(-1, -2.0f, 55, 22.0f, 20.0f, 64.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.b = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(2131232376);
        bwe.s(imageView2, i5, pafVar.K0, mode);
        imageView2.setBackground(ave.d0(ave.u0(i6, pafVar.K0), 1, -1));
        imageView2.setContentDescription(rf6.M0(2131745018, null));
        imageView2.setOnClickListener(new View.OnClickListener(this) {
            public final maf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                boolean z;
                String str2;
                int measuredHeight;
                boolean z2;
                boolean z3;
                String[] l0;
                byte b = r2;
                maf mafVar = this.b;
                switch (b) {
                    case 0:
                        mafVar.r.dismiss();
                        return;
                    case 1:
                        paf pafVar2 = mafVar.r;
                        e eVar = pafVar2.L1;
                        if (eVar == null) {
                            eVar = LaunchActivity.T();
                        }
                        pafVar2.dismiss();
                        if (eVar != null) {
                            eVar.presentFragment(new ute());
                            return;
                        }
                        return;
                    default:
                        maf mafVar2 = this.b;
                        iaf iafVar = mafVar2.f;
                        paf pafVar3 = mafVar2.r;
                        String str3 = pafVar3.s1;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(mafVar2.getContext(), null);
                        int M2 = pm.M(22.0f);
                        Paint paint = new Paint(1);
                        paint.setShadowLayer(pm.O(4.0f), 0.0f, 0.0f, 637534208);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(new kaf(mafVar2, paint, M2));
                        View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.getChildAt(0);
                        childAt.setOutlineProvider(new laf(M2));
                        childAt.setClipToOutline(true);
                        Runnable[] runnableArr = new Runnable[1];
                        if (LocalTranslate.g() && pafVar3.p1 == null && !pafVar3.o1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList = new ArrayList();
                        if (z) {
                            String i7 = LocalTranslate.i(str3);
                            for (String str4 : ute.l0(mafVar2.getContext(), pafVar3.a)) {
                                if (!str4.equals(i7)) {
                                    arrayList.add(str4);
                                }
                            }
                        } else {
                            List list = ecf.W;
                            ArrayList arrayList2 = new ArrayList(rf6.D0().N.values());
                            int i8 = 0;
                            while (i8 < arrayList2.size()) {
                                of6 of6Var = (of6) arrayList2.get(i8);
                                if (of6Var == null || (((str2 = of6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(of6Var.d))) {
                                    arrayList2.remove(i8);
                                    i8--;
                                }
                                i8++;
                            }
                            Collections.sort(arrayList2, new z26(rf6.D0().B, (byte) 1));
                            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                                of6 of6Var2 = (of6) arrayList2.get(i9);
                                String str5 = of6Var2.f;
                                if (str5 != null && !str5.equals(str3) && "remote".equals(of6Var2.d) && !arrayList.contains(str5)) {
                                    TextUtils.equals(pafVar3.t1, str5);
                                    arrayList.add(str5);
                                }
                            }
                        }
                        String str6 = pafVar3.t1;
                        if (z) {
                            str6 = LocalTranslate.i(str6);
                        }
                        String str7 = str6;
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            String str8 = (String) arrayList.get(i10);
                            Context context2 = mafVar2.getContext();
                            if (i10 == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i10 == arrayList.size() - 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            c8 c8Var = new c8(2, pafVar3.K0, context2, z2, z3);
                            if (z) {
                                paf.O0(c8Var, str8, cf6.w(cf6.v(str8), str8));
                                long m = cf6.m(cf6.u(str8));
                                if (m > 0) {
                                    c8Var.setItemHeight(56);
                                    c8Var.setSubtext(rlf.b(m));
                                    c8Var.getSubtextView().setPadding(0, 0, 0, 0);
                                }
                            } else {
                                c8Var.setText(paf.A0(paf.H0(str8, null, null)));
                            }
                            c8Var.setChecked(TextUtils.equals(str7, str8));
                            c8Var.setOnClickListener(new vh(mafVar2, runnableArr, str7, str8, (byte) 18));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(pm.M(5.0f));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new ip1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        iafVar.getLocationInWindow(iArr);
                        Point point = pm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i11 = iArr[1];
                        if (i11 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = pm.M(8.0f) + (i11 - measuredHeight2);
                        } else {
                            measuredHeight = (iafVar.getMeasuredHeight() + i11) - pm.M(8.0f);
                        }
                        o8Var.showAtLocation(pafVar3.b, 51, iArr[0] - pm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        if (rf6.a0) {
            i = 3;
        } else {
            i = 5;
        }
        addView(imageView2, g2i.d(48, 48.0f, i | 48, 8.0f, 18.0f, 8.0f, 0.0f));
        nve nveVar = new nve((byte) 22, context, this);
        this.d = nveVar;
        if (rf6.a0) {
            nveVar.setGravity(5);
        }
        nveVar.setPivotX(0.0f);
        nveVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.e = textView;
            textView.setLines(1);
            bwe.X(textView, ave.yj, pafVar.K0);
            textView.setTextSize(1, 14.0f);
            textView.setText(paf.A0(paf.H0(str, null, null)));
            textView.setPadding(0, pm.M(2.0f), 0, pm.M(2.0f));
        }
        ImageView m = of4.m(context, 2131232713);
        int i7 = ave.yj;
        bwe.s(m, i7, pafVar.K0, mode);
        if (rf6.a0) {
            m.setScaleX(-1.0f);
        }
        iaf iafVar = new iaf(this, context);
        this.f = iafVar;
        if (rf6.a0) {
            iafVar.setGravity(5);
        }
        iafVar.b(0.25f, 350L, t43.h);
        bwe.U(iafVar, i7, pafVar.K0);
        iafVar.setTextSize(pm.M(14.0f));
        iafVar.setText(paf.A0(paf.H0(pafVar.t1, null, null)));
        iafVar.setPadding(pm.M(4.0f), pm.M(2.0f), pm.M(4.0f), pm.M(2.0f));
        iafVar.setOnClickListener(new View.OnClickListener(this) {
            public final maf b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                boolean z;
                String str2;
                int measuredHeight;
                boolean z2;
                boolean z3;
                String[] l0;
                byte b = r2;
                maf mafVar = this.b;
                switch (b) {
                    case 0:
                        mafVar.r.dismiss();
                        return;
                    case 1:
                        paf pafVar2 = mafVar.r;
                        e eVar = pafVar2.L1;
                        if (eVar == null) {
                            eVar = LaunchActivity.T();
                        }
                        pafVar2.dismiss();
                        if (eVar != null) {
                            eVar.presentFragment(new ute());
                            return;
                        }
                        return;
                    default:
                        maf mafVar2 = this.b;
                        iaf iafVar2 = mafVar2.f;
                        paf pafVar3 = mafVar2.r;
                        String str3 = pafVar3.s1;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(mafVar2.getContext(), null);
                        int M2 = pm.M(22.0f);
                        Paint paint = new Paint(1);
                        paint.setShadowLayer(pm.O(4.0f), 0.0f, 0.0f, 637534208);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(new kaf(mafVar2, paint, M2));
                        View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.getChildAt(0);
                        childAt.setOutlineProvider(new laf(M2));
                        childAt.setClipToOutline(true);
                        Runnable[] runnableArr = new Runnable[1];
                        if (LocalTranslate.g() && pafVar3.p1 == null && !pafVar3.o1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ArrayList arrayList = new ArrayList();
                        if (z) {
                            String i72 = LocalTranslate.i(str3);
                            for (String str4 : ute.l0(mafVar2.getContext(), pafVar3.a)) {
                                if (!str4.equals(i72)) {
                                    arrayList.add(str4);
                                }
                            }
                        } else {
                            List list = ecf.W;
                            ArrayList arrayList2 = new ArrayList(rf6.D0().N.values());
                            int i8 = 0;
                            while (i8 < arrayList2.size()) {
                                of6 of6Var = (of6) arrayList2.get(i8);
                                if (of6Var == null || (((str2 = of6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(of6Var.d))) {
                                    arrayList2.remove(i8);
                                    i8--;
                                }
                                i8++;
                            }
                            Collections.sort(arrayList2, new z26(rf6.D0().B, (byte) 1));
                            for (int i9 = 0; i9 < arrayList2.size(); i9++) {
                                of6 of6Var2 = (of6) arrayList2.get(i9);
                                String str5 = of6Var2.f;
                                if (str5 != null && !str5.equals(str3) && "remote".equals(of6Var2.d) && !arrayList.contains(str5)) {
                                    TextUtils.equals(pafVar3.t1, str5);
                                    arrayList.add(str5);
                                }
                            }
                        }
                        String str6 = pafVar3.t1;
                        if (z) {
                            str6 = LocalTranslate.i(str6);
                        }
                        String str7 = str6;
                        for (int i10 = 0; i10 < arrayList.size(); i10++) {
                            String str8 = (String) arrayList.get(i10);
                            Context context2 = mafVar2.getContext();
                            if (i10 == 0) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (i10 == arrayList.size() - 1) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            c8 c8Var = new c8(2, pafVar3.K0, context2, z2, z3);
                            if (z) {
                                paf.O0(c8Var, str8, cf6.w(cf6.v(str8), str8));
                                long m2 = cf6.m(cf6.u(str8));
                                if (m2 > 0) {
                                    c8Var.setItemHeight(56);
                                    c8Var.setSubtext(rlf.b(m2));
                                    c8Var.getSubtextView().setPadding(0, 0, 0, 0);
                                }
                            } else {
                                c8Var.setText(paf.A0(paf.H0(str8, null, null)));
                            }
                            c8Var.setChecked(TextUtils.equals(str7, str8));
                            c8Var.setOnClickListener(new vh(mafVar2, runnableArr, str7, str8, (byte) 18));
                            actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                        }
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setEdgeRowsInset(pm.M(5.0f));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new ip1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        iafVar2.getLocationInWindow(iArr);
                        Point point = pm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i11 = iArr[1];
                        if (i11 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = pm.M(8.0f) + (i11 - measuredHeight2);
                        } else {
                            measuredHeight = (iafVar2.getMeasuredHeight() + i11) - pm.M(8.0f);
                        }
                        o8Var.showAtLocation(pafVar3.b, 51, iArr[0] - pm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = rf6.a0;
        TextView textView2 = this.e;
        if (z) {
            if (textView2 != null) {
                i3 = 3;
            } else {
                i3 = 0;
            }
            nveVar.addView(iafVar, g2i.t(-2, -2, 16, 0, 0, i3, 0));
            if (this.e != null) {
                nveVar.addView(m, g2i.t(-2, -2, 16, 0, 1, 0, 0));
                nveVar.addView(this.e, g2i.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                nveVar.addView(textView2, g2i.t(-2, -2, 16, 0, 0, 4, 0));
                nveVar.addView(m, g2i.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.e != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            nveVar.addView(iafVar, g2i.t(-2, -2, 16, i2, 0, 0, 0));
        }
        addView(nveVar, g2i.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.n = view2;
        bwe.h(ave.P5, pafVar.K0, view2);
        view2.setAlpha(0.0f);
        addView(view2, g2i.d(-1, pm.i1() / pm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pm.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = o3i.a((f - pm.m) / pm.M(64.0f), 0.0f, 1.0f);
        if (!this.r.F0()) {
            a = 1.0f;
        }
        float interpolation = t43.g.getInterpolation(a);
        float V1 = pm.V1(0.85f, 1.0f, interpolation);
        ky0 ky0Var = this.c;
        ky0Var.setScaleX(V1);
        ky0Var.setScaleY(pm.V1(0.85f, 1.0f, interpolation));
        ky0Var.setTranslationY(pm.V1(pm.O(-12.0f), 0.0f, interpolation));
        boolean z = rf6.a0;
        nve nveVar = this.d;
        if (!z) {
            ky0Var.setTranslationX(pm.V1(pm.O(50.0f), 0.0f, interpolation));
            nveVar.setTranslationX(pm.V1(pm.O(50.0f), 0.0f, interpolation));
        }
        nveVar.setTranslationY(pm.V1(pm.O(-22.0f), 0.0f, interpolation));
        float V12 = pm.V1(0.0f, pm.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(V12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        this.b.setTranslationY(pm.V1(pm.O(-14.0f), 0.0f, interpolation));
        float V13 = pm.V1(0.0f, pm.O(22.0f), interpolation);
        View view = this.n;
        view.setTranslationY(V13);
        view.setAlpha(f2);
    }
}
