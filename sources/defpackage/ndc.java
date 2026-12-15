package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class ndc extends FrameLayout {
    public final ImageView a;
    public final ny0 b;
    public final jyb c;
    public final TextView d;
    public final ldc e;
    public final View f;
    public final View h;
    public final qdc n;

    public ndc(qdc qdcVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = qdcVar;
        View view = new View(context);
        this.f = view;
        int i3 = vxb.b5;
        rxb rxbVar = qdcVar.H0;
        String str = qdcVar.p1;
        xyb.h(i3, rxbVar, view);
        addView(view, x2f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231246);
        int i4 = vxb.d5;
        rxb rxbVar2 = qdcVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xyb.s(imageView, i4, rxbVar2, mode);
        int i5 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.u0(i5, qdcVar.H0), 1, -1);
        tyb M = xyb.M(i5);
        rxb rxbVar3 = qdcVar.H0;
        imageView.setBackground(c0);
        xyb.j(imageView, c0, null, M, rxbVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ndc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                ndc ndcVar = this.b;
                switch (b) {
                    case 0:
                        ndcVar.n.dismiss();
                        return;
                    default:
                        ldc ldcVar = ndcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ndcVar.getContext(), null);
                        Drawable mutate = ndcVar.getContext().getDrawable(2131232590).mutate();
                        int i6 = vxb.A8;
                        qdc qdcVar2 = ndcVar.n;
                        xyb.x(ndcVar, mutate, i6, qdcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = afc.O;
                        ArrayList arrayList = new ArrayList(fi6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ci6 ci6Var = (ci6) arrayList.get(i7);
                            if (ci6Var == null || (((str2 = ci6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ci6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new v56(fi6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ci6 ci6Var2 = (ci6) arrayList.get(i8);
                            if (!ci6Var2.f.equals(qdcVar2.p1) && "remote".equals(ci6Var2.d)) {
                                TextUtils.equals(qdcVar2.q1, ci6Var2.f);
                                Context context2 = ndcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, qdcVar2.H0, context2, z2, z);
                                c8Var.setText(qdc.A0(qdc.F0(ci6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(qdcVar2.q1, ci6Var2.f));
                                c8Var.setOnClickListener(new rx4(ndcVar, runnableArr, ci6Var2, (byte) 25));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new tp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        ldcVar.getLocationInWindow(iArr);
                        Point point = bm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = bm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (ldcVar.getMeasuredHeight() + i9) - bm.M(8.0f);
                        }
                        o8Var.showAtLocation(qdcVar2.b, 51, iArr[0] - bm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, x2f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        ny0 ny0Var = new ny0((byte) 8, context, this);
        this.b = ny0Var;
        xyb.X(ny0Var, i4, qdcVar.H0);
        ny0Var.setTextSize(1, 20.0f);
        ny0Var.setTypeface(bm.o());
        ny0Var.setText(fi6.M0(2131753752, null));
        ny0Var.setPivotX(0.0f);
        ny0Var.setPivotY(0.0f);
        addView(ny0Var, x2f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        jyb jybVar = new jyb((byte) 20, context, this);
        this.c = jybVar;
        if (fi6.a0) {
            jybVar.setGravity(5);
        }
        jybVar.setPivotX(0.0f);
        jybVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            xyb.X(textView, vxb.yj, qdcVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(qdc.A0(qdc.F0(str, null, null, false)));
            textView.setPadding(0, bm.M(2.0f), 0, bm.M(2.0f));
        }
        ImageView k = go4.k(context, 2131232708);
        int i6 = vxb.yj;
        xyb.s(k, i6, qdcVar.H0, mode);
        if (fi6.a0) {
            k.setScaleX(-1.0f);
        }
        ldc ldcVar = new ldc(this, context);
        this.e = ldcVar;
        if (fi6.a0) {
            ldcVar.setGravity(5);
        }
        ldcVar.b(0.25f, 350L, f73.h);
        xyb.U(ldcVar, i6, qdcVar.H0);
        ldcVar.setTextSize(bm.M(14.0f));
        ldcVar.setText(qdc.A0(qdc.F0(qdcVar.q1, null, null, false)));
        ldcVar.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        ldcVar.setOnClickListener(new View.OnClickListener(this) {
            public final ndc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                ndc ndcVar = this.b;
                switch (b) {
                    case 0:
                        ndcVar.n.dismiss();
                        return;
                    default:
                        ldc ldcVar2 = ndcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ndcVar.getContext(), null);
                        Drawable mutate = ndcVar.getContext().getDrawable(2131232590).mutate();
                        int i62 = vxb.A8;
                        qdc qdcVar2 = ndcVar.n;
                        xyb.x(ndcVar, mutate, i62, qdcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = afc.O;
                        ArrayList arrayList = new ArrayList(fi6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ci6 ci6Var = (ci6) arrayList.get(i7);
                            if (ci6Var == null || (((str2 = ci6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ci6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new v56(fi6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ci6 ci6Var2 = (ci6) arrayList.get(i8);
                            if (!ci6Var2.f.equals(qdcVar2.p1) && "remote".equals(ci6Var2.d)) {
                                TextUtils.equals(qdcVar2.q1, ci6Var2.f);
                                Context context2 = ndcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, qdcVar2.H0, context2, z2, z);
                                c8Var.setText(qdc.A0(qdc.F0(ci6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(qdcVar2.q1, ci6Var2.f));
                                c8Var.setOnClickListener(new rx4(ndcVar, runnableArr, ci6Var2, (byte) 25));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new tp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        ldcVar2.getLocationInWindow(iArr);
                        Point point = bm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = bm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (ldcVar2.getMeasuredHeight() + i9) - bm.M(8.0f);
                        }
                        o8Var.showAtLocation(qdcVar2.b, 51, iArr[0] - bm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = fi6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            jybVar.addView(ldcVar, x2f.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                jybVar.addView(k, x2f.t(-2, -2, 16, 0, 1, 0, 0));
                jybVar.addView(this.d, x2f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                jybVar.addView(textView2, x2f.t(-2, -2, 16, 0, 0, 4, 0));
                jybVar.addView(k, x2f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            jybVar.addView(ldcVar, x2f.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(jybVar, x2f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        xyb.h(vxb.P5, qdcVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, x2f.d(-1, bm.h1() / bm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = c4f.a((f - bm.m) / bm.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = f73.g.getInterpolation(a);
        float U1 = bm.U1(0.85f, 1.0f, interpolation);
        ny0 ny0Var = this.b;
        ny0Var.setScaleX(U1);
        ny0Var.setScaleY(bm.U1(0.85f, 1.0f, interpolation));
        ny0Var.setTranslationY(bm.U1(bm.O(-12.0f), 0.0f, interpolation));
        boolean z = fi6.a0;
        jyb jybVar = this.c;
        if (!z) {
            ny0Var.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
            jybVar.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
        }
        jybVar.setTranslationY(bm.U1(bm.O(-22.0f), 0.0f, interpolation));
        float U12 = bm.U1(0.0f, bm.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(U12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float U13 = bm.U1(0.0f, bm.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(U13);
        view.setAlpha(f2);
    }
}
