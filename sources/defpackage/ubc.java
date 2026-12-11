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
public final class ubc extends FrameLayout {
    public final ImageView a;
    public final ny0 b;
    public final xwb c;
    public final TextView d;
    public final sbc e;
    public final View f;
    public final View h;
    public final xbc n;

    public ubc(xbc xbcVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = xbcVar;
        View view = new View(context);
        this.f = view;
        int i3 = jwb.h5;
        ewb ewbVar = xbcVar.H0;
        String str = xbcVar.p1;
        hxb.h(i3, ewbVar, view);
        addView(view, b1f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231246);
        int i4 = jwb.j5;
        ewb ewbVar2 = xbcVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        hxb.s(imageView, i4, ewbVar2, mode);
        int i5 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i5, xbcVar.H0), 1, -1);
        dxb M = hxb.M(i5);
        ewb ewbVar3 = xbcVar.H0;
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M, ewbVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final ubc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                ubc ubcVar = this.b;
                switch (b) {
                    case 0:
                        ubcVar.n.dismiss();
                        return;
                    default:
                        sbc sbcVar = ubcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ubcVar.getContext(), null);
                        Drawable mutate = ubcVar.getContext().getDrawable(2131232590).mutate();
                        int i6 = jwb.G8;
                        xbc xbcVar2 = ubcVar.n;
                        hxb.x(ubcVar, mutate, i6, xbcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = hdc.O;
                        ArrayList arrayList = new ArrayList(jh6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            gh6 gh6Var = (gh6) arrayList.get(i7);
                            if (gh6Var == null || (((str2 = gh6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(gh6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new z46(jh6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            gh6 gh6Var2 = (gh6) arrayList.get(i8);
                            if (!gh6Var2.f.equals(xbcVar2.p1) && "remote".equals(gh6Var2.d)) {
                                TextUtils.equals(xbcVar2.q1, gh6Var2.f);
                                Context context2 = ubcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, xbcVar2.H0, context2, z2, z);
                                c8Var.setText(xbc.A0(xbc.F0(gh6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(xbcVar2.q1, gh6Var2.f));
                                c8Var.setOnClickListener(new n15(ubcVar, runnableArr, gh6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new up1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        sbcVar.getLocationInWindow(iArr);
                        Point point = am.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = am.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (sbcVar.getMeasuredHeight() + i9) - am.M(8.0f);
                        }
                        o8Var.showAtLocation(xbcVar2.b, 51, iArr[0] - am.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, b1f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        ny0 ny0Var = new ny0((byte) 8, context, this);
        this.b = ny0Var;
        hxb.X(ny0Var, i4, xbcVar.H0);
        ny0Var.setTextSize(1, 20.0f);
        ny0Var.setTypeface(am.o());
        ny0Var.setText(jh6.M0(2131753752, null));
        ny0Var.setPivotX(0.0f);
        ny0Var.setPivotY(0.0f);
        addView(ny0Var, b1f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        xwb xwbVar = new xwb((byte) 20, context, this);
        this.c = xwbVar;
        if (jh6.a0) {
            xwbVar.setGravity(5);
        }
        xwbVar.setPivotX(0.0f);
        xwbVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            hxb.X(textView, jwb.Ej, xbcVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(xbc.A0(xbc.F0(str, null, null, false)));
            textView.setPadding(0, am.M(2.0f), 0, am.M(2.0f));
        }
        ImageView k = ah4.k(context, 2131232708);
        int i6 = jwb.Ej;
        hxb.s(k, i6, xbcVar.H0, mode);
        if (jh6.a0) {
            k.setScaleX(-1.0f);
        }
        sbc sbcVar = new sbc(this, context);
        this.e = sbcVar;
        if (jh6.a0) {
            sbcVar.setGravity(5);
        }
        sbcVar.b(0.25f, 350L, r63.h);
        hxb.U(sbcVar, i6, xbcVar.H0);
        sbcVar.setTextSize(am.M(14.0f));
        sbcVar.setText(xbc.A0(xbc.F0(xbcVar.q1, null, null, false)));
        sbcVar.setPadding(am.M(4.0f), am.M(2.0f), am.M(4.0f), am.M(2.0f));
        sbcVar.setOnClickListener(new View.OnClickListener(this) {
            public final ubc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                ubc ubcVar = this.b;
                switch (b) {
                    case 0:
                        ubcVar.n.dismiss();
                        return;
                    default:
                        sbc sbcVar2 = ubcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(ubcVar.getContext(), null);
                        Drawable mutate = ubcVar.getContext().getDrawable(2131232590).mutate();
                        int i62 = jwb.G8;
                        xbc xbcVar2 = ubcVar.n;
                        hxb.x(ubcVar, mutate, i62, xbcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = hdc.O;
                        ArrayList arrayList = new ArrayList(jh6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            gh6 gh6Var = (gh6) arrayList.get(i7);
                            if (gh6Var == null || (((str2 = gh6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(gh6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new z46(jh6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            gh6 gh6Var2 = (gh6) arrayList.get(i8);
                            if (!gh6Var2.f.equals(xbcVar2.p1) && "remote".equals(gh6Var2.d)) {
                                TextUtils.equals(xbcVar2.q1, gh6Var2.f);
                                Context context2 = ubcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, xbcVar2.H0, context2, z2, z);
                                c8Var.setText(xbc.A0(xbc.F0(gh6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(xbcVar2.q1, gh6Var2.f));
                                c8Var.setOnClickListener(new n15(ubcVar, runnableArr, gh6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new up1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        sbcVar2.getLocationInWindow(iArr);
                        Point point = am.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = am.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (sbcVar2.getMeasuredHeight() + i9) - am.M(8.0f);
                        }
                        o8Var.showAtLocation(xbcVar2.b, 51, iArr[0] - am.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = jh6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            xwbVar.addView(sbcVar, b1f.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                xwbVar.addView(k, b1f.t(-2, -2, 16, 0, 1, 0, 0));
                xwbVar.addView(this.d, b1f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                xwbVar.addView(textView2, b1f.t(-2, -2, 16, 0, 0, 4, 0));
                xwbVar.addView(k, b1f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            xwbVar.addView(sbcVar, b1f.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(xwbVar, b1f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        hxb.h(jwb.V5, xbcVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, b1f.d(-1, am.h1() / am.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(am.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = i2f.a((f - am.m) / am.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = r63.g.getInterpolation(a);
        float U1 = am.U1(0.85f, 1.0f, interpolation);
        ny0 ny0Var = this.b;
        ny0Var.setScaleX(U1);
        ny0Var.setScaleY(am.U1(0.85f, 1.0f, interpolation));
        ny0Var.setTranslationY(am.U1(am.O(-12.0f), 0.0f, interpolation));
        boolean z = jh6.a0;
        xwb xwbVar = this.c;
        if (!z) {
            ny0Var.setTranslationX(am.U1(am.O(50.0f), 0.0f, interpolation));
            xwbVar.setTranslationX(am.U1(am.O(50.0f), 0.0f, interpolation));
        }
        xwbVar.setTranslationY(am.U1(am.O(-22.0f), 0.0f, interpolation));
        float U12 = am.U1(0.0f, am.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(U12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float U13 = am.U1(0.0f, am.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(U13);
        view.setAlpha(f2);
    }
}
