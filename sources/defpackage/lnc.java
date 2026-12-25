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
public final class lnc extends FrameLayout {
    public final ImageView a;
    public final zz0 b;
    public final r7c c;
    public final TextView d;
    public final jnc e;
    public final View f;
    public final View h;
    public final onc n;

    public lnc(onc oncVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = oncVar;
        View view = new View(context);
        this.f = view;
        int i3 = d7c.b5;
        z6c z6cVar = oncVar.K0;
        String str = oncVar.s1;
        f8c.h(i3, z6cVar, view);
        addView(view, eff.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231249);
        int i4 = d7c.d5;
        z6c z6cVar2 = oncVar.K0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        f8c.s(imageView, i4, z6cVar2, mode);
        int i5 = d7c.c6;
        k3a d0 = d7c.d0(d7c.u0(i5, oncVar.K0), 1, -1);
        b8c M = f8c.M(i5);
        z6c z6cVar3 = oncVar.K0;
        imageView.setBackground(d0);
        f8c.j(imageView, d0, null, M, z6cVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final lnc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                lnc lncVar = this.b;
                switch (b) {
                    case 0:
                        lncVar.n.dismiss();
                        return;
                    default:
                        jnc jncVar = lncVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(lncVar.getContext(), null);
                        Drawable mutate = lncVar.getContext().getDrawable(2131232595).mutate();
                        int i6 = d7c.A8;
                        onc oncVar2 = lncVar.n;
                        f8c.x(lncVar, mutate, i6, oncVar2.K0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = yoc.R;
                        ArrayList arrayList = new ArrayList(uo6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ro6 ro6Var = (ro6) arrayList.get(i7);
                            if (ro6Var == null || (((str2 = ro6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ro6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new kc6(uo6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ro6 ro6Var2 = (ro6) arrayList.get(i8);
                            if (!ro6Var2.f.equals(oncVar2.s1) && "remote".equals(ro6Var2.d)) {
                                TextUtils.equals(oncVar2.t1, ro6Var2.f);
                                Context context2 = lncVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, oncVar2.K0, context2, z2, z);
                                c8Var.setText(onc.B0(onc.G0(ro6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(oncVar2.t1, ro6Var2.f));
                                c8Var.setOnClickListener(new o75(lncVar, runnableArr, ro6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new kr1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        jncVar.getLocationInWindow(iArr);
                        Point point = cn.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = cn.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (jncVar.getMeasuredHeight() + i9) - cn.M(8.0f);
                        }
                        o8Var.showAtLocation(oncVar2.b, 51, iArr[0] - cn.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, eff.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        zz0 zz0Var = new zz0((byte) 8, context, this);
        this.b = zz0Var;
        f8c.X(zz0Var, i4, oncVar.K0);
        zz0Var.setTextSize(1, 20.0f);
        zz0Var.setTypeface(cn.o());
        zz0Var.setText(uo6.M0(2131753720, null));
        zz0Var.setPivotX(0.0f);
        zz0Var.setPivotY(0.0f);
        addView(zz0Var, eff.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        r7c r7cVar = new r7c((byte) 21, context, this);
        this.c = r7cVar;
        if (uo6.a0) {
            r7cVar.setGravity(5);
        }
        r7cVar.setPivotX(0.0f);
        r7cVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            f8c.X(textView, d7c.yj, oncVar.K0);
            textView.setTextSize(1, 14.0f);
            textView.setText(onc.B0(onc.G0(str, null, null)));
            textView.setPadding(0, cn.M(2.0f), 0, cn.M(2.0f));
        }
        ImageView l = pl4.l(context, 2131232713);
        int i6 = d7c.yj;
        f8c.s(l, i6, oncVar.K0, mode);
        if (uo6.a0) {
            l.setScaleX(-1.0f);
        }
        jnc jncVar = new jnc(this, context);
        this.e = jncVar;
        if (uo6.a0) {
            jncVar.setGravity(5);
        }
        jncVar.b(0.25f, 350L, k93.h);
        f8c.U(jncVar, i6, oncVar.K0);
        jncVar.setTextSize(cn.M(14.0f));
        jncVar.setText(onc.B0(onc.G0(oncVar.t1, null, null)));
        jncVar.setPadding(cn.M(4.0f), cn.M(2.0f), cn.M(4.0f), cn.M(2.0f));
        jncVar.setOnClickListener(new View.OnClickListener(this) {
            public final lnc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                lnc lncVar = this.b;
                switch (b) {
                    case 0:
                        lncVar.n.dismiss();
                        return;
                    default:
                        jnc jncVar2 = lncVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(lncVar.getContext(), null);
                        Drawable mutate = lncVar.getContext().getDrawable(2131232595).mutate();
                        int i62 = d7c.A8;
                        onc oncVar2 = lncVar.n;
                        f8c.x(lncVar, mutate, i62, oncVar2.K0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = yoc.R;
                        ArrayList arrayList = new ArrayList(uo6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ro6 ro6Var = (ro6) arrayList.get(i7);
                            if (ro6Var == null || (((str2 = ro6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ro6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new kc6(uo6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ro6 ro6Var2 = (ro6) arrayList.get(i8);
                            if (!ro6Var2.f.equals(oncVar2.s1) && "remote".equals(ro6Var2.d)) {
                                TextUtils.equals(oncVar2.t1, ro6Var2.f);
                                Context context2 = lncVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c8 c8Var = new c8(2, oncVar2.K0, context2, z2, z);
                                c8Var.setText(onc.B0(onc.G0(ro6Var2.f, null, null)));
                                c8Var.setChecked(TextUtils.equals(oncVar2.t1, ro6Var2.f));
                                c8Var.setOnClickListener(new o75(lncVar, runnableArr, ro6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(c8Var);
                                z2 = false;
                            }
                        }
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new kr1(o8Var, (byte) 1);
                        o8Var.e = true;
                        o8Var.c = (short) 220;
                        o8Var.setOutsideTouchable(true);
                        o8Var.setClippingEnabled(true);
                        o8Var.setAnimationStyle(2131755192);
                        o8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        jncVar2.getLocationInWindow(iArr);
                        Point point = cn.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = cn.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (jncVar2.getMeasuredHeight() + i9) - cn.M(8.0f);
                        }
                        o8Var.showAtLocation(oncVar2.b, 51, iArr[0] - cn.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = uo6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            r7cVar.addView(jncVar, eff.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                r7cVar.addView(l, eff.t(-2, -2, 16, 0, 1, 0, 0));
                r7cVar.addView(this.d, eff.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                r7cVar.addView(textView2, eff.t(-2, -2, 16, 0, 0, 4, 0));
                r7cVar.addView(l, eff.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            r7cVar.addView(jncVar, eff.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(r7cVar, eff.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        f8c.h(d7c.P5, oncVar.K0, view2);
        view2.setAlpha(0.0f);
        addView(view2, eff.d(-1, cn.i1() / cn.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cn.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = igf.a((f - cn.m) / cn.M(64.0f), 0.0f, 1.0f);
        if (!this.n.F0()) {
            a = 1.0f;
        }
        float interpolation = k93.g.getInterpolation(a);
        float V1 = cn.V1(0.85f, 1.0f, interpolation);
        zz0 zz0Var = this.b;
        zz0Var.setScaleX(V1);
        zz0Var.setScaleY(cn.V1(0.85f, 1.0f, interpolation));
        zz0Var.setTranslationY(cn.V1(cn.O(-12.0f), 0.0f, interpolation));
        boolean z = uo6.a0;
        r7c r7cVar = this.c;
        if (!z) {
            zz0Var.setTranslationX(cn.V1(cn.O(50.0f), 0.0f, interpolation));
            r7cVar.setTranslationX(cn.V1(cn.O(50.0f), 0.0f, interpolation));
        }
        r7cVar.setTranslationY(cn.V1(cn.O(-22.0f), 0.0f, interpolation));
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
