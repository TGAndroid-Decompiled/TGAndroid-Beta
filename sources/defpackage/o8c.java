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
public final class o8c extends FrameLayout {
    public final ImageView a;
    public final qx0 b;
    public final ntb c;
    public final TextView d;
    public final m8c e;
    public final View f;
    public final View h;
    public final r8c n;

    public o8c(r8c r8cVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = r8cVar;
        View view = new View(context);
        this.f = view;
        int i3 = zsb.h5;
        vsb vsbVar = r8cVar.H0;
        String str = r8cVar.p1;
        xtb.h(i3, vsbVar, view);
        addView(view, rxe.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231246);
        int i4 = zsb.j5;
        vsb vsbVar2 = r8cVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        xtb.s(imageView, i4, vsbVar2, mode);
        int i5 = zsb.i6;
        rf0 f0 = zsb.f0(zsb.v0(i5, r8cVar.H0), 1, -1);
        ttb M = xtb.M(i5);
        vsb vsbVar3 = r8cVar.H0;
        imageView.setBackground(f0);
        xtb.j(imageView, f0, null, M, vsbVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final o8c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                o8c o8cVar = this.b;
                switch (b) {
                    case 0:
                        o8cVar.n.dismiss();
                        return;
                    default:
                        m8c m8cVar = o8cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(o8cVar.getContext(), null);
                        Drawable mutate = o8cVar.getContext().getDrawable(2131232583).mutate();
                        int i6 = zsb.G8;
                        r8c r8cVar2 = o8cVar.n;
                        xtb.x(o8cVar, mutate, i6, r8cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = aac.N;
                        ArrayList arrayList = new ArrayList(ue6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            re6 re6Var = (re6) arrayList.get(i7);
                            if (re6Var == null || (((str2 = re6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(re6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new m26(ue6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            re6 re6Var2 = (re6) arrayList.get(i8);
                            if (!re6Var2.f.equals(r8cVar2.p1) && "remote".equals(re6Var2.d)) {
                                TextUtils.equals(r8cVar2.q1, re6Var2.f);
                                Context context2 = o8cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, r8cVar2.H0, context2, z2, z);
                                a8Var.setText(r8c.z0(r8c.E0(re6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(r8cVar2.q1, re6Var2.f));
                                a8Var.setOnClickListener(new zy4(o8cVar, runnableArr, re6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                                z2 = false;
                            }
                        }
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new xo1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        m8cVar.getLocationInWindow(iArr);
                        Point point = gl.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = gl.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (m8cVar.getMeasuredHeight() + i9) - gl.M(8.0f);
                        }
                        m8Var.showAtLocation(r8cVar2.b, 51, iArr[0] - gl.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, rxe.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        qx0 qx0Var = new qx0((byte) 8, context, this);
        this.b = qx0Var;
        xtb.X(qx0Var, i4, r8cVar.H0);
        qx0Var.setTextSize(1, 20.0f);
        qx0Var.setTypeface(gl.o());
        qx0Var.setText(ue6.M0(2131753751, null));
        qx0Var.setPivotX(0.0f);
        qx0Var.setPivotY(0.0f);
        addView(qx0Var, rxe.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        ntb ntbVar = new ntb((byte) 21, context, this);
        this.c = ntbVar;
        if (ue6.a0) {
            ntbVar.setGravity(5);
        }
        ntbVar.setPivotX(0.0f);
        ntbVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            xtb.X(textView, zsb.Gj, r8cVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(r8c.z0(r8c.E0(str, null, null)));
            textView.setPadding(0, gl.M(2.0f), 0, gl.M(2.0f));
        }
        ImageView k = nf4.k(context, 2131232701);
        int i6 = zsb.Gj;
        xtb.s(k, i6, r8cVar.H0, mode);
        if (ue6.a0) {
            k.setScaleX(-1.0f);
        }
        m8c m8cVar = new m8c(this, context);
        this.e = m8cVar;
        if (ue6.a0) {
            m8cVar.setGravity(5);
        }
        m8cVar.b(0.25f, 350L, q53.h);
        xtb.U(m8cVar, i6, r8cVar.H0);
        m8cVar.setTextSize(gl.M(14.0f));
        m8cVar.setText(r8c.z0(r8c.E0(r8cVar.q1, null, null)));
        m8cVar.setPadding(gl.M(4.0f), gl.M(2.0f), gl.M(4.0f), gl.M(2.0f));
        m8cVar.setOnClickListener(new View.OnClickListener(this) {
            public final o8c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                o8c o8cVar = this.b;
                switch (b) {
                    case 0:
                        o8cVar.n.dismiss();
                        return;
                    default:
                        m8c m8cVar2 = o8cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(o8cVar.getContext(), null);
                        Drawable mutate = o8cVar.getContext().getDrawable(2131232583).mutate();
                        int i62 = zsb.G8;
                        r8c r8cVar2 = o8cVar.n;
                        xtb.x(o8cVar, mutate, i62, r8cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = aac.N;
                        ArrayList arrayList = new ArrayList(ue6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            re6 re6Var = (re6) arrayList.get(i7);
                            if (re6Var == null || (((str2 = re6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(re6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new m26(ue6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            re6 re6Var2 = (re6) arrayList.get(i8);
                            if (!re6Var2.f.equals(r8cVar2.p1) && "remote".equals(re6Var2.d)) {
                                TextUtils.equals(r8cVar2.q1, re6Var2.f);
                                Context context2 = o8cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, r8cVar2.H0, context2, z2, z);
                                a8Var.setText(r8c.z0(r8c.E0(re6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(r8cVar2.q1, re6Var2.f));
                                a8Var.setOnClickListener(new zy4(o8cVar, runnableArr, re6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                                z2 = false;
                            }
                        }
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new xo1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        m8cVar2.getLocationInWindow(iArr);
                        Point point = gl.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = gl.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (m8cVar2.getMeasuredHeight() + i9) - gl.M(8.0f);
                        }
                        m8Var.showAtLocation(r8cVar2.b, 51, iArr[0] - gl.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = ue6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            ntbVar.addView(m8cVar, rxe.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                ntbVar.addView(k, rxe.t(-2, -2, 16, 0, 1, 0, 0));
                ntbVar.addView(this.d, rxe.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                ntbVar.addView(textView2, rxe.t(-2, -2, 16, 0, 0, 4, 0));
                ntbVar.addView(k, rxe.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            ntbVar.addView(m8cVar, rxe.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(ntbVar, rxe.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        xtb.h(zsb.V5, r8cVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, rxe.d(-1, gl.f1() / gl.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = xye.a((f - gl.m) / gl.M(64.0f), 0.0f, 1.0f);
        if (!this.n.D0()) {
            a = 1.0f;
        }
        float interpolation = q53.g.getInterpolation(a);
        float S1 = gl.S1(0.85f, 1.0f, interpolation);
        qx0 qx0Var = this.b;
        qx0Var.setScaleX(S1);
        qx0Var.setScaleY(gl.S1(0.85f, 1.0f, interpolation));
        qx0Var.setTranslationY(gl.S1(gl.O(-12.0f), 0.0f, interpolation));
        boolean z = ue6.a0;
        ntb ntbVar = this.c;
        if (!z) {
            qx0Var.setTranslationX(gl.S1(gl.O(50.0f), 0.0f, interpolation));
            ntbVar.setTranslationX(gl.S1(gl.O(50.0f), 0.0f, interpolation));
        }
        ntbVar.setTranslationY(gl.S1(gl.O(-22.0f), 0.0f, interpolation));
        float S12 = gl.S1(0.0f, gl.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(S12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float S13 = gl.S1(0.0f, gl.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(S13);
        view.setAlpha(f2);
    }
}
