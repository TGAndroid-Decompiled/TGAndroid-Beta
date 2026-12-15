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
public final class udc extends FrameLayout {
    public final ImageView a;
    public final ny0 b;
    public final qyb c;
    public final TextView d;
    public final sdc e;
    public final View f;
    public final View h;
    public final xdc n;

    public udc(xdc xdcVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = xdcVar;
        View view = new View(context);
        this.f = view;
        int i3 = cyb.b5;
        yxb yxbVar = xdcVar.H0;
        String str = xdcVar.p1;
        ezb.h(i3, yxbVar, view);
        addView(view, h3f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231246);
        int i4 = cyb.d5;
        yxb yxbVar2 = xdcVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        ezb.s(imageView, i4, yxbVar2, mode);
        int i5 = cyb.c6;
        wv9 c0 = cyb.c0(cyb.u0(i5, xdcVar.H0), 1, -1);
        azb M = ezb.M(i5);
        yxb yxbVar3 = xdcVar.H0;
        imageView.setBackground(c0);
        ezb.j(imageView, c0, null, M, yxbVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final udc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                udc udcVar = this.b;
                switch (b) {
                    case 0:
                        udcVar.n.dismiss();
                        return;
                    default:
                        sdc sdcVar = udcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(udcVar.getContext(), null);
                        Drawable mutate = udcVar.getContext().getDrawable(2131232590).mutate();
                        int i6 = cyb.A8;
                        xdc xdcVar2 = udcVar.n;
                        ezb.x(udcVar, mutate, i6, xdcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = hfc.O;
                        ArrayList arrayList = new ArrayList(hi6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ei6 ei6Var = (ei6) arrayList.get(i7);
                            if (ei6Var == null || (((str2 = ei6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ei6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new x56(hi6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ei6 ei6Var2 = (ei6) arrayList.get(i8);
                            if (!ei6Var2.f.equals(xdcVar2.p1) && "remote".equals(ei6Var2.d)) {
                                TextUtils.equals(xdcVar2.q1, ei6Var2.f);
                                Context context2 = udcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, xdcVar2.H0, context2, z2, z);
                                c8Var.setText(xdc.A0(xdc.F0(ei6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(xdcVar2.q1, ei6Var2.f));
                                c8Var.setOnClickListener(new tx4(udcVar, runnableArr, ei6Var2, (byte) 25));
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
                        sdcVar.getLocationInWindow(iArr);
                        Point point = bm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = bm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (sdcVar.getMeasuredHeight() + i9) - bm.M(8.0f);
                        }
                        o8Var.showAtLocation(xdcVar2.b, 51, iArr[0] - bm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, h3f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        ny0 ny0Var = new ny0((byte) 8, context, this);
        this.b = ny0Var;
        ezb.X(ny0Var, i4, xdcVar.H0);
        ny0Var.setTextSize(1, 20.0f);
        ny0Var.setTypeface(bm.o());
        ny0Var.setText(hi6.M0(2131753752, null));
        ny0Var.setPivotX(0.0f);
        ny0Var.setPivotY(0.0f);
        addView(ny0Var, h3f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        qyb qybVar = new qyb((byte) 20, context, this);
        this.c = qybVar;
        if (hi6.a0) {
            qybVar.setGravity(5);
        }
        qybVar.setPivotX(0.0f);
        qybVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            ezb.X(textView, cyb.yj, xdcVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(xdc.A0(xdc.F0(str, null, null, false)));
            textView.setPadding(0, bm.M(2.0f), 0, bm.M(2.0f));
        }
        ImageView k = io4.k(context, 2131232708);
        int i6 = cyb.yj;
        ezb.s(k, i6, xdcVar.H0, mode);
        if (hi6.a0) {
            k.setScaleX(-1.0f);
        }
        sdc sdcVar = new sdc(this, context);
        this.e = sdcVar;
        if (hi6.a0) {
            sdcVar.setGravity(5);
        }
        sdcVar.b(0.25f, 350L, f73.h);
        ezb.U(sdcVar, i6, xdcVar.H0);
        sdcVar.setTextSize(bm.M(14.0f));
        sdcVar.setText(xdc.A0(xdc.F0(xdcVar.q1, null, null, false)));
        sdcVar.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        sdcVar.setOnClickListener(new View.OnClickListener(this) {
            public final udc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                udc udcVar = this.b;
                switch (b) {
                    case 0:
                        udcVar.n.dismiss();
                        return;
                    default:
                        sdc sdcVar2 = udcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(udcVar.getContext(), null);
                        Drawable mutate = udcVar.getContext().getDrawable(2131232590).mutate();
                        int i62 = cyb.A8;
                        xdc xdcVar2 = udcVar.n;
                        ezb.x(udcVar, mutate, i62, xdcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = hfc.O;
                        ArrayList arrayList = new ArrayList(hi6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ei6 ei6Var = (ei6) arrayList.get(i7);
                            if (ei6Var == null || (((str2 = ei6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ei6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new x56(hi6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ei6 ei6Var2 = (ei6) arrayList.get(i8);
                            if (!ei6Var2.f.equals(xdcVar2.p1) && "remote".equals(ei6Var2.d)) {
                                TextUtils.equals(xdcVar2.q1, ei6Var2.f);
                                Context context2 = udcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, xdcVar2.H0, context2, z2, z);
                                c8Var.setText(xdc.A0(xdc.F0(ei6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(xdcVar2.q1, ei6Var2.f));
                                c8Var.setOnClickListener(new tx4(udcVar, runnableArr, ei6Var2, (byte) 25));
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
                        sdcVar2.getLocationInWindow(iArr);
                        Point point = bm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = bm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (sdcVar2.getMeasuredHeight() + i9) - bm.M(8.0f);
                        }
                        o8Var.showAtLocation(xdcVar2.b, 51, iArr[0] - bm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = hi6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            qybVar.addView(sdcVar, h3f.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                qybVar.addView(k, h3f.t(-2, -2, 16, 0, 1, 0, 0));
                qybVar.addView(this.d, h3f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                qybVar.addView(textView2, h3f.t(-2, -2, 16, 0, 0, 4, 0));
                qybVar.addView(k, h3f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            qybVar.addView(sdcVar, h3f.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(qybVar, h3f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        ezb.h(cyb.P5, xdcVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, h3f.d(-1, bm.h1() / bm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = m4f.a((f - bm.m) / bm.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = f73.g.getInterpolation(a);
        float U1 = bm.U1(0.85f, 1.0f, interpolation);
        ny0 ny0Var = this.b;
        ny0Var.setScaleX(U1);
        ny0Var.setScaleY(bm.U1(0.85f, 1.0f, interpolation));
        ny0Var.setTranslationY(bm.U1(bm.O(-12.0f), 0.0f, interpolation));
        boolean z = hi6.a0;
        qyb qybVar = this.c;
        if (!z) {
            ny0Var.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
            qybVar.setTranslationX(bm.U1(bm.O(50.0f), 0.0f, interpolation));
        }
        qybVar.setTranslationY(bm.U1(bm.O(-22.0f), 0.0f, interpolation));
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
