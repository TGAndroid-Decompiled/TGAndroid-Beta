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
public final class omc extends FrameLayout {
    public final ImageView a;
    public final bz0 b;
    public final y6c c;
    public final TextView d;
    public final mmc e;
    public final View f;
    public final View h;
    public final rmc n;

    public omc(rmc rmcVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = rmcVar;
        View view = new View(context);
        this.f = view;
        int i3 = j6c.b5;
        f6c f6cVar = rmcVar.K0;
        String str = rmcVar.s1;
        m7c.h(i3, f6cVar, view);
        addView(view, zdf.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231248);
        int i4 = j6c.d5;
        f6c f6cVar2 = rmcVar.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        m7c.s(imageView, i4, f6cVar2, mode);
        int i5 = j6c.c6;
        w2a c0 = j6c.c0(j6c.u0(i5, rmcVar.K0), 1, -1);
        i7c M = m7c.M(i5);
        f6c f6cVar3 = rmcVar.K0;
        imageView.setBackground(c0);
        m7c.j(imageView, c0, null, M, f6cVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final omc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                omc omcVar = this.b;
                switch (b) {
                    case 0:
                        omcVar.n.dismiss();
                        return;
                    default:
                        mmc mmcVar = omcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(omcVar.getContext(), null);
                        Drawable mutate = omcVar.getContext().getDrawable(2131232594).mutate();
                        int i6 = j6c.A8;
                        rmc rmcVar2 = omcVar.n;
                        m7c.x(omcVar, mutate, i6, rmcVar2.K0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = boc.R;
                        ArrayList arrayList = new ArrayList(on6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ln6 ln6Var = (ln6) arrayList.get(i7);
                            if (ln6Var == null || (((str2 = ln6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ln6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new fb6(on6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ln6 ln6Var2 = (ln6) arrayList.get(i8);
                            if (!ln6Var2.f.equals(rmcVar2.s1) && "remote".equals(ln6Var2.d)) {
                                TextUtils.equals(rmcVar2.t1, ln6Var2.f);
                                Context context2 = omcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, rmcVar2.K0, context2, z2, z);
                                c8Var.setText(rmc.A0(rmc.F0(ln6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(rmcVar2.t1, ln6Var2.f));
                                c8Var.setOnClickListener(new i65(omcVar, runnableArr, ln6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new oq1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        mmcVar.getLocationInWindow(iArr);
                        Point point = cm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = cm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (mmcVar.getMeasuredHeight() + i9) - cm.M(8.0f);
                        }
                        o8Var.showAtLocation(rmcVar2.b, 51, iArr[0] - cm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, zdf.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        bz0 bz0Var = new bz0((byte) 8, context, this);
        this.b = bz0Var;
        m7c.X(bz0Var, i4, rmcVar.K0);
        bz0Var.setTextSize(1, 20.0f);
        bz0Var.setTypeface(cm.o());
        bz0Var.setText(on6.M0(2131753752, null));
        bz0Var.setPivotX(0.0f);
        bz0Var.setPivotY(0.0f);
        addView(bz0Var, zdf.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        y6c y6cVar = new y6c((byte) 21, context, this);
        this.c = y6cVar;
        if (on6.a0) {
            y6cVar.setGravity(5);
        }
        y6cVar.setPivotX(0.0f);
        y6cVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            m7c.X(textView, j6c.yj, rmcVar.K0);
            textView.setTextSize(1, 14.0f);
            textView.setText(rmc.A0(rmc.F0(str, null, null, false)));
            textView.setPadding(0, cm.M(2.0f), 0, cm.M(2.0f));
        }
        ImageView l = nk4.l(context, 2131232712);
        int i6 = j6c.yj;
        m7c.s(l, i6, rmcVar.K0, mode);
        if (on6.a0) {
            l.setScaleX(-1.0f);
        }
        mmc mmcVar = new mmc(this, context);
        this.e = mmcVar;
        if (on6.a0) {
            mmcVar.setGravity(5);
        }
        mmcVar.b(0.25f, 350L, i83.h);
        m7c.U(mmcVar, i6, rmcVar.K0);
        mmcVar.setTextSize(cm.M(14.0f));
        mmcVar.setText(rmc.A0(rmc.F0(rmcVar.t1, null, null, false)));
        mmcVar.setPadding(cm.M(4.0f), cm.M(2.0f), cm.M(4.0f), cm.M(2.0f));
        mmcVar.setOnClickListener(new View.OnClickListener(this) {
            public final omc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                omc omcVar = this.b;
                switch (b) {
                    case 0:
                        omcVar.n.dismiss();
                        return;
                    default:
                        mmc mmcVar2 = omcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(omcVar.getContext(), null);
                        Drawable mutate = omcVar.getContext().getDrawable(2131232594).mutate();
                        int i62 = j6c.A8;
                        rmc rmcVar2 = omcVar.n;
                        m7c.x(omcVar, mutate, i62, rmcVar2.K0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = boc.R;
                        ArrayList arrayList = new ArrayList(on6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ln6 ln6Var = (ln6) arrayList.get(i7);
                            if (ln6Var == null || (((str2 = ln6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ln6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new fb6(on6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ln6 ln6Var2 = (ln6) arrayList.get(i8);
                            if (!ln6Var2.f.equals(rmcVar2.s1) && "remote".equals(ln6Var2.d)) {
                                TextUtils.equals(rmcVar2.t1, ln6Var2.f);
                                Context context2 = omcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, rmcVar2.K0, context2, z2, z);
                                c8Var.setText(rmc.A0(rmc.F0(ln6Var2.f, null, null, false)));
                                c8Var.setChecked(TextUtils.equals(rmcVar2.t1, ln6Var2.f));
                                c8Var.setOnClickListener(new i65(omcVar, runnableArr, ln6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new oq1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        mmcVar2.getLocationInWindow(iArr);
                        Point point = cm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = cm.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (mmcVar2.getMeasuredHeight() + i9) - cm.M(8.0f);
                        }
                        o8Var.showAtLocation(rmcVar2.b, 51, iArr[0] - cm.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = on6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            y6cVar.addView(mmcVar, zdf.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                y6cVar.addView(l, zdf.t(-2, -2, 16, 0, 1, 0, 0));
                y6cVar.addView(this.d, zdf.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                y6cVar.addView(textView2, zdf.t(-2, -2, 16, 0, 0, 4, 0));
                y6cVar.addView(l, zdf.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            y6cVar.addView(mmcVar, zdf.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(y6cVar, zdf.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        m7c.h(j6c.P5, rmcVar.K0, view2);
        view2.setAlpha(0.0f);
        addView(view2, zdf.d(-1, cm.h1() / cm.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = dff.a((f - cm.m) / cm.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = i83.g.getInterpolation(a);
        float U1 = cm.U1(0.85f, 1.0f, interpolation);
        bz0 bz0Var = this.b;
        bz0Var.setScaleX(U1);
        bz0Var.setScaleY(cm.U1(0.85f, 1.0f, interpolation));
        bz0Var.setTranslationY(cm.U1(cm.O(-12.0f), 0.0f, interpolation));
        boolean z = on6.a0;
        y6c y6cVar = this.c;
        if (!z) {
            bz0Var.setTranslationX(cm.U1(cm.O(50.0f), 0.0f, interpolation));
            y6cVar.setTranslationX(cm.U1(cm.O(50.0f), 0.0f, interpolation));
        }
        y6cVar.setTranslationY(cm.U1(cm.O(-22.0f), 0.0f, interpolation));
        float U12 = cm.U1(0.0f, cm.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(U12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float U13 = cm.U1(0.0f, cm.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(U13);
        view.setAlpha(f2);
    }
}
