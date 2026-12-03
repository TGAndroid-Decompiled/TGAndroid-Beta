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
public final class l9c extends FrameLayout {
    public final ImageView a;
    public final cy0 b;
    public final kub c;
    public final TextView d;
    public final j9c e;
    public final View f;
    public final View h;
    public final o9c n;

    public l9c(o9c o9cVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = o9cVar;
        View view = new View(context);
        this.f = view;
        int i3 = wtb.h5;
        rtb rtbVar = o9cVar.H0;
        String str = o9cVar.p1;
        uub.h(i3, rtbVar, view);
        addView(view, sye.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231246);
        int i4 = wtb.j5;
        rtb rtbVar2 = o9cVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView, i4, rtbVar2, mode);
        int i5 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i5, o9cVar.H0), 1, -1);
        qub M = uub.M(i5);
        rtb rtbVar3 = o9cVar.H0;
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, rtbVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final l9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                l9c l9cVar = this.b;
                switch (b) {
                    case 0:
                        l9cVar.n.dismiss();
                        return;
                    default:
                        j9c j9cVar = l9cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(l9cVar.getContext(), null);
                        Drawable mutate = l9cVar.getContext().getDrawable(2131232584).mutate();
                        int i6 = wtb.G8;
                        o9c o9cVar2 = l9cVar.n;
                        uub.x(l9cVar, mutate, i6, o9cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = yac.N;
                        ArrayList arrayList = new ArrayList(of6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            lf6 lf6Var = (lf6) arrayList.get(i7);
                            if (lf6Var == null || (((str2 = lf6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(lf6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new g36(of6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            lf6 lf6Var2 = (lf6) arrayList.get(i8);
                            if (!lf6Var2.f.equals(o9cVar2.p1) && "remote".equals(lf6Var2.d)) {
                                TextUtils.equals(o9cVar2.q1, lf6Var2.f);
                                Context context2 = l9cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, o9cVar2.H0, context2, z2, z);
                                a8Var.setText(o9c.z0(o9c.E0(lf6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(o9cVar2.q1, lf6Var2.f));
                                a8Var.setOnClickListener(new tz4(l9cVar, runnableArr, lf6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                                z2 = false;
                            }
                        }
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new kp1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        j9cVar.getLocationInWindow(iArr);
                        Point point = ol.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = ol.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (j9cVar.getMeasuredHeight() + i9) - ol.M(8.0f);
                        }
                        m8Var.showAtLocation(o9cVar2.b, 51, iArr[0] - ol.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, sye.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        cy0 cy0Var = new cy0((byte) 8, context, this);
        this.b = cy0Var;
        uub.X(cy0Var, i4, o9cVar.H0);
        cy0Var.setTextSize(1, 20.0f);
        cy0Var.setTypeface(ol.o());
        cy0Var.setText(of6.M0(2131753751, null));
        cy0Var.setPivotX(0.0f);
        cy0Var.setPivotY(0.0f);
        addView(cy0Var, sye.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        kub kubVar = new kub((byte) 21, context, this);
        this.c = kubVar;
        if (of6.a0) {
            kubVar.setGravity(5);
        }
        kubVar.setPivotX(0.0f);
        kubVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            uub.X(textView, wtb.Gj, o9cVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(o9c.z0(o9c.E0(str, null, null)));
            textView.setPadding(0, ol.M(2.0f), 0, ol.M(2.0f));
        }
        ImageView k = ig4.k(context, 2131232702);
        int i6 = wtb.Gj;
        uub.s(k, i6, o9cVar.H0, mode);
        if (of6.a0) {
            k.setScaleX(-1.0f);
        }
        j9c j9cVar = new j9c(this, context);
        this.e = j9cVar;
        if (of6.a0) {
            j9cVar.setGravity(5);
        }
        j9cVar.b(0.25f, 350L, j63.h);
        uub.U(j9cVar, i6, o9cVar.H0);
        j9cVar.setTextSize(ol.M(14.0f));
        j9cVar.setText(o9c.z0(o9c.E0(o9cVar.q1, null, null)));
        j9cVar.setPadding(ol.M(4.0f), ol.M(2.0f), ol.M(4.0f), ol.M(2.0f));
        j9cVar.setOnClickListener(new View.OnClickListener(this) {
            public final l9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                l9c l9cVar = this.b;
                switch (b) {
                    case 0:
                        l9cVar.n.dismiss();
                        return;
                    default:
                        j9c j9cVar2 = l9cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(l9cVar.getContext(), null);
                        Drawable mutate = l9cVar.getContext().getDrawable(2131232584).mutate();
                        int i62 = wtb.G8;
                        o9c o9cVar2 = l9cVar.n;
                        uub.x(l9cVar, mutate, i62, o9cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = yac.N;
                        ArrayList arrayList = new ArrayList(of6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            lf6 lf6Var = (lf6) arrayList.get(i7);
                            if (lf6Var == null || (((str2 = lf6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(lf6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new g36(of6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            lf6 lf6Var2 = (lf6) arrayList.get(i8);
                            if (!lf6Var2.f.equals(o9cVar2.p1) && "remote".equals(lf6Var2.d)) {
                                TextUtils.equals(o9cVar2.q1, lf6Var2.f);
                                Context context2 = l9cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, o9cVar2.H0, context2, z2, z);
                                a8Var.setText(o9c.z0(o9c.E0(lf6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(o9cVar2.q1, lf6Var2.f));
                                a8Var.setOnClickListener(new tz4(l9cVar, runnableArr, lf6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                                z2 = false;
                            }
                        }
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new kp1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        j9cVar2.getLocationInWindow(iArr);
                        Point point = ol.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = ol.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (j9cVar2.getMeasuredHeight() + i9) - ol.M(8.0f);
                        }
                        m8Var.showAtLocation(o9cVar2.b, 51, iArr[0] - ol.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = of6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            kubVar.addView(j9cVar, sye.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                kubVar.addView(k, sye.t(-2, -2, 16, 0, 1, 0, 0));
                kubVar.addView(this.d, sye.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                kubVar.addView(textView2, sye.t(-2, -2, 16, 0, 0, 4, 0));
                kubVar.addView(k, sye.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            kubVar.addView(j9cVar, sye.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(kubVar, sye.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        uub.h(wtb.V5, o9cVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, sye.d(-1, ol.f1() / ol.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = yze.a((f - ol.m) / ol.M(64.0f), 0.0f, 1.0f);
        if (!this.n.D0()) {
            a = 1.0f;
        }
        float interpolation = j63.g.getInterpolation(a);
        float S1 = ol.S1(0.85f, 1.0f, interpolation);
        cy0 cy0Var = this.b;
        cy0Var.setScaleX(S1);
        cy0Var.setScaleY(ol.S1(0.85f, 1.0f, interpolation));
        cy0Var.setTranslationY(ol.S1(ol.O(-12.0f), 0.0f, interpolation));
        boolean z = of6.a0;
        kub kubVar = this.c;
        if (!z) {
            cy0Var.setTranslationX(ol.S1(ol.O(50.0f), 0.0f, interpolation));
            kubVar.setTranslationX(ol.S1(ol.O(50.0f), 0.0f, interpolation));
        }
        kubVar.setTranslationY(ol.S1(ol.O(-22.0f), 0.0f, interpolation));
        float S12 = ol.S1(0.0f, ol.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(S12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float S13 = ol.S1(0.0f, ol.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(S13);
        view.setAlpha(f2);
    }
}
