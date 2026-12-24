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
public final class ngc extends FrameLayout {
    public final ImageView a;
    public final jy0 b;
    public final d1c c;
    public final TextView d;
    public final lgc e;
    public final View f;
    public final View h;
    public final qgc n;

    public ngc(qgc qgcVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = qgcVar;
        View view = new View(context);
        this.f = view;
        int i3 = p0c.b5;
        k0c k0cVar = qgcVar.H0;
        String str = qgcVar.p1;
        r1c.h(i3, k0cVar, view);
        addView(view, n6f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231248);
        int i4 = p0c.d5;
        k0c k0cVar2 = qgcVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        r1c.s(imageView, i4, k0cVar2, mode);
        int i5 = p0c.c6;
        tx9 d0 = p0c.d0(p0c.u0(i5, qgcVar.H0), 1, -1);
        n1c M = r1c.M(i5);
        k0c k0cVar3 = qgcVar.H0;
        imageView.setBackground(d0);
        r1c.j(imageView, d0, null, M, k0cVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ngc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                ngc ngcVar = this.b;
                switch (b) {
                    case 0:
                        ngcVar.n.dismiss();
                        return;
                    default:
                        lgc lgcVar = ngcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ngcVar.getContext(), null);
                        Drawable mutate = ngcVar.getContext().getDrawable(2131232594).mutate();
                        int i6 = p0c.A8;
                        qgc qgcVar2 = ngcVar.n;
                        r1c.x(ngcVar, mutate, i6, qgcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = aic.O;
                        ArrayList arrayList = new ArrayList(wi6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ti6 ti6Var = (ti6) arrayList.get(i7);
                            if (ti6Var == null || (((str2 = ti6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ti6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new m66(wi6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ti6 ti6Var2 = (ti6) arrayList.get(i8);
                            if (!ti6Var2.f.equals(qgcVar2.p1) && "remote".equals(ti6Var2.d)) {
                                TextUtils.equals(qgcVar2.q1, ti6Var2.f);
                                Context context2 = ngcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, qgcVar2.H0, context2, z2, z);
                                c8Var.setText(qgc.B0(qgc.G0(ti6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(qgcVar2.q1, ti6Var2.f));
                                c8Var.setOnClickListener(new p25(ngcVar, runnableArr, ti6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new qp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        lgcVar.getLocationInWindow(iArr);
                        Point point = bm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = bm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (lgcVar.getMeasuredHeight() + i9) - bm.M(8.0f);
                        }
                        o8Var.showAtLocation(qgcVar2.b, 51, iArr[0] - bm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, n6f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        jy0 jy0Var = new jy0((byte) 8, context, this);
        this.b = jy0Var;
        r1c.X(jy0Var, i4, qgcVar.H0);
        jy0Var.setTextSize(1, 20.0f);
        jy0Var.setTypeface(bm.o());
        jy0Var.setText(wi6.M0(2131753752, null));
        jy0Var.setPivotX(0.0f);
        jy0Var.setPivotY(0.0f);
        addView(jy0Var, n6f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        d1c d1cVar = new d1c((byte) 20, context, this);
        this.c = d1cVar;
        if (wi6.a0) {
            d1cVar.setGravity(5);
        }
        d1cVar.setPivotX(0.0f);
        d1cVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            r1c.X(textView, p0c.yj, qgcVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(qgc.B0(qgc.G0(str, null, null)));
            textView.setPadding(0, bm.M(2.0f), 0, bm.M(2.0f));
        }
        ImageView k = ho4.k(context, 2131232712);
        int i6 = p0c.yj;
        r1c.s(k, i6, qgcVar.H0, mode);
        if (wi6.a0) {
            k.setScaleX(-1.0f);
        }
        lgc lgcVar = new lgc(this, context);
        this.e = lgcVar;
        if (wi6.a0) {
            lgcVar.setGravity(5);
        }
        lgcVar.b(0.25f, 350L, a73.h);
        r1c.U(lgcVar, i6, qgcVar.H0);
        lgcVar.setTextSize(bm.M(14.0f));
        lgcVar.setText(qgc.B0(qgc.G0(qgcVar.q1, null, null)));
        lgcVar.setPadding(bm.M(4.0f), bm.M(2.0f), bm.M(4.0f), bm.M(2.0f));
        lgcVar.setOnClickListener(new View.OnClickListener(this) {
            public final ngc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                ngc ngcVar = this.b;
                switch (b) {
                    case 0:
                        ngcVar.n.dismiss();
                        return;
                    default:
                        lgc lgcVar2 = ngcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ngcVar.getContext(), null);
                        Drawable mutate = ngcVar.getContext().getDrawable(2131232594).mutate();
                        int i62 = p0c.A8;
                        qgc qgcVar2 = ngcVar.n;
                        r1c.x(ngcVar, mutate, i62, qgcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = aic.O;
                        ArrayList arrayList = new ArrayList(wi6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ti6 ti6Var = (ti6) arrayList.get(i7);
                            if (ti6Var == null || (((str2 = ti6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ti6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new m66(wi6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ti6 ti6Var2 = (ti6) arrayList.get(i8);
                            if (!ti6Var2.f.equals(qgcVar2.p1) && "remote".equals(ti6Var2.d)) {
                                TextUtils.equals(qgcVar2.q1, ti6Var2.f);
                                Context context2 = ngcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, qgcVar2.H0, context2, z2, z);
                                c8Var.setText(qgc.B0(qgc.G0(ti6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(qgcVar2.q1, ti6Var2.f));
                                c8Var.setOnClickListener(new p25(ngcVar, runnableArr, ti6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new qp1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        lgcVar2.getLocationInWindow(iArr);
                        Point point = bm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = bm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (lgcVar2.getMeasuredHeight() + i9) - bm.M(8.0f);
                        }
                        o8Var.showAtLocation(qgcVar2.b, 51, iArr[0] - bm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = wi6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            d1cVar.addView(lgcVar, n6f.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                d1cVar.addView(k, n6f.t(-2, -2, 16, 0, 1, 0, 0));
                d1cVar.addView(this.d, n6f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                d1cVar.addView(textView2, n6f.t(-2, -2, 16, 0, 0, 4, 0));
                d1cVar.addView(k, n6f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            d1cVar.addView(lgcVar, n6f.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(d1cVar, n6f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        r1c.h(p0c.P5, qgcVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, n6f.d(-1, bm.i1() / bm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(bm.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = t7f.a((f - bm.m) / bm.M(64.0f), 0.0f, 1.0f);
        if (!this.n.F0()) {
            a = 1.0f;
        }
        float interpolation = a73.g.getInterpolation(a);
        float V1 = bm.V1(0.85f, 1.0f, interpolation);
        jy0 jy0Var = this.b;
        jy0Var.setScaleX(V1);
        jy0Var.setScaleY(bm.V1(0.85f, 1.0f, interpolation));
        jy0Var.setTranslationY(bm.V1(bm.O(-12.0f), 0.0f, interpolation));
        boolean z = wi6.a0;
        d1c d1cVar = this.c;
        if (!z) {
            jy0Var.setTranslationX(bm.V1(bm.O(50.0f), 0.0f, interpolation));
            d1cVar.setTranslationX(bm.V1(bm.O(50.0f), 0.0f, interpolation));
        }
        d1cVar.setTranslationY(bm.V1(bm.O(-22.0f), 0.0f, interpolation));
        float V12 = bm.V1(0.0f, bm.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(V12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float V13 = bm.V1(0.0f, bm.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(V13);
        view.setAlpha(f2);
    }
}
