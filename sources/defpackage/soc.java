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
public final class soc extends FrameLayout {
    public final ImageView a;
    public final a01 b;
    public final z8c c;
    public final TextView d;
    public final qoc e;
    public final View f;
    public final View h;
    public final voc n;

    public soc(voc vocVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = vocVar;
        View view = new View(context);
        this.f = view;
        int i3 = l8c.b5;
        h8c h8cVar = vocVar.K0;
        String str = vocVar.s1;
        n9c.h(i3, h8cVar, view);
        addView(view, mgf.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231249);
        int i4 = l8c.d5;
        h8c h8cVar2 = vocVar.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        n9c.s(imageView, i4, h8cVar2, mode);
        int i5 = l8c.c6;
        l4a d0 = l8c.d0(l8c.u0(i5, vocVar.K0), 1, -1);
        j9c M = n9c.M(i5);
        h8c h8cVar3 = vocVar.K0;
        imageView.setBackground(d0);
        n9c.j(imageView, d0, null, M, h8cVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final soc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                soc socVar = this.b;
                switch (b) {
                    case 0:
                        socVar.n.dismiss();
                        return;
                    default:
                        qoc qocVar = socVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(socVar.getContext(), null);
                        Drawable mutate = socVar.getContext().getDrawable(2131232595).mutate();
                        int i6 = l8c.A8;
                        voc vocVar2 = socVar.n;
                        n9c.x(socVar, mutate, i6, vocVar2.K0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = hqc.R;
                        ArrayList arrayList = new ArrayList(xo6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            uo6 uo6Var = (uo6) arrayList.get(i7);
                            if (uo6Var == null || (((str2 = uo6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(uo6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new nc6(xo6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            uo6 uo6Var2 = (uo6) arrayList.get(i8);
                            if (!uo6Var2.f.equals(vocVar2.s1) && "remote".equals(uo6Var2.d)) {
                                TextUtils.equals(vocVar2.t1, uo6Var2.f);
                                Context context2 = socVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, vocVar2.K0, context2, z2, z);
                                c8Var.setText(voc.B0(voc.G0(uo6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(vocVar2.t1, uo6Var2.f));
                                c8Var.setOnClickListener(new r75(socVar, runnableArr, uo6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new mr1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        qocVar.getLocationInWindow(iArr);
                        Point point = cn.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = cn.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (qocVar.getMeasuredHeight() + i9) - cn.M(8.0f);
                        }
                        o8Var.showAtLocation(vocVar2.b, 51, iArr[0] - cn.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, mgf.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        a01 a01Var = new a01((byte) 8, context, this);
        this.b = a01Var;
        n9c.X(a01Var, i4, vocVar.K0);
        a01Var.setTextSize(1, 20.0f);
        a01Var.setTypeface(cn.o());
        a01Var.setText(xo6.M0(2131753720, null));
        a01Var.setPivotX(0.0f);
        a01Var.setPivotY(0.0f);
        addView(a01Var, mgf.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        z8c z8cVar = new z8c((byte) 21, context, this);
        this.c = z8cVar;
        if (xo6.a0) {
            z8cVar.setGravity(5);
        }
        z8cVar.setPivotX(0.0f);
        z8cVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            n9c.X(textView, l8c.yj, vocVar.K0);
            textView.setTextSize(1, 14.0f);
            textView.setText(voc.B0(voc.G0(str, null, null)));
            textView.setPadding(0, cn.M(2.0f), 0, cn.M(2.0f));
        }
        ImageView l = rl4.l(context, 2131232713);
        int i6 = l8c.yj;
        n9c.s(l, i6, vocVar.K0, mode);
        if (xo6.a0) {
            l.setScaleX(-1.0f);
        }
        qoc qocVar = new qoc(this, context);
        this.e = qocVar;
        if (xo6.a0) {
            qocVar.setGravity(5);
        }
        qocVar.b(0.25f, 350L, m93.h);
        n9c.U(qocVar, i6, vocVar.K0);
        qocVar.setTextSize(cn.M(14.0f));
        qocVar.setText(voc.B0(voc.G0(vocVar.t1, null, null)));
        qocVar.setPadding(cn.M(4.0f), cn.M(2.0f), cn.M(4.0f), cn.M(2.0f));
        qocVar.setOnClickListener(new View.OnClickListener(this) {
            public final soc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                soc socVar = this.b;
                switch (b) {
                    case 0:
                        socVar.n.dismiss();
                        return;
                    default:
                        qoc qocVar2 = socVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(socVar.getContext(), null);
                        Drawable mutate = socVar.getContext().getDrawable(2131232595).mutate();
                        int i62 = l8c.A8;
                        voc vocVar2 = socVar.n;
                        n9c.x(socVar, mutate, i62, vocVar2.K0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = hqc.R;
                        ArrayList arrayList = new ArrayList(xo6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            uo6 uo6Var = (uo6) arrayList.get(i7);
                            if (uo6Var == null || (((str2 = uo6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(uo6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new nc6(xo6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            uo6 uo6Var2 = (uo6) arrayList.get(i8);
                            if (!uo6Var2.f.equals(vocVar2.s1) && "remote".equals(uo6Var2.d)) {
                                TextUtils.equals(vocVar2.t1, uo6Var2.f);
                                Context context2 = socVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, vocVar2.K0, context2, z2, z);
                                c8Var.setText(voc.B0(voc.G0(uo6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(vocVar2.t1, uo6Var2.f));
                                c8Var.setOnClickListener(new r75(socVar, runnableArr, uo6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new mr1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        qocVar2.getLocationInWindow(iArr);
                        Point point = cn.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = cn.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (qocVar2.getMeasuredHeight() + i9) - cn.M(8.0f);
                        }
                        o8Var.showAtLocation(vocVar2.b, 51, iArr[0] - cn.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = xo6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            z8cVar.addView(qocVar, mgf.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                z8cVar.addView(l, mgf.t(-2, -2, 16, 0, 1, 0, 0));
                z8cVar.addView(this.d, mgf.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                z8cVar.addView(textView2, mgf.t(-2, -2, 16, 0, 0, 4, 0));
                z8cVar.addView(l, mgf.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            z8cVar.addView(qocVar, mgf.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(z8cVar, mgf.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        n9c.h(l8c.P5, vocVar.K0, view2);
        view2.setAlpha(0.0f);
        addView(view2, mgf.d(-1, cn.i1() / cn.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = qhf.a((f - cn.m) / cn.M(64.0f), 0.0f, 1.0f);
        if (!this.n.F0()) {
            a = 1.0f;
        }
        float interpolation = m93.g.getInterpolation(a);
        float V1 = cn.V1(0.85f, 1.0f, interpolation);
        a01 a01Var = this.b;
        a01Var.setScaleX(V1);
        a01Var.setScaleY(cn.V1(0.85f, 1.0f, interpolation));
        a01Var.setTranslationY(cn.V1(cn.O(-12.0f), 0.0f, interpolation));
        boolean z = xo6.a0;
        z8c z8cVar = this.c;
        if (!z) {
            a01Var.setTranslationX(cn.V1(cn.O(50.0f), 0.0f, interpolation));
            z8cVar.setTranslationX(cn.V1(cn.O(50.0f), 0.0f, interpolation));
        }
        z8cVar.setTranslationY(cn.V1(cn.O(-22.0f), 0.0f, interpolation));
        float V12 = cn.V1(0.0f, cn.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(V12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float V13 = cn.V1(0.0f, cn.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(V13);
        view.setAlpha(f2);
    }
}
