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
public final class t8c extends FrameLayout {
    public final ImageView a;
    public final qx0 b;
    public final stb c;
    public final TextView d;
    public final r8c e;
    public final View f;
    public final View h;
    public final w8c n;

    public t8c(w8c w8cVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = w8cVar;
        View view = new View(context);
        this.f = view;
        int i3 = etb.h5;
        atb atbVar = w8cVar.H0;
        String str = w8cVar.p1;
        cub.h(i3, atbVar, view);
        addView(view, vxe.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231246);
        int i4 = etb.j5;
        atb atbVar2 = w8cVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        cub.s(imageView, i4, atbVar2, mode);
        int i5 = etb.i6;
        rf0 f0 = etb.f0(etb.v0(i5, w8cVar.H0), 1, -1);
        ytb M = cub.M(i5);
        atb atbVar3 = w8cVar.H0;
        imageView.setBackground(f0);
        cub.j(imageView, f0, null, M, atbVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final t8c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                t8c t8cVar = this.b;
                switch (b) {
                    case 0:
                        t8cVar.n.dismiss();
                        return;
                    default:
                        r8c r8cVar = t8cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(t8cVar.getContext(), null);
                        Drawable mutate = t8cVar.getContext().getDrawable(2131232584).mutate();
                        int i6 = etb.G8;
                        w8c w8cVar2 = t8cVar.n;
                        cub.x(t8cVar, mutate, i6, w8cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = gac.N;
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
                            if (!re6Var2.f.equals(w8cVar2.p1) && "remote".equals(re6Var2.d)) {
                                TextUtils.equals(w8cVar2.q1, re6Var2.f);
                                Context context2 = t8cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, w8cVar2.H0, context2, z2, z);
                                a8Var.setText(w8c.z0(w8c.E0(re6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(w8cVar2.q1, re6Var2.f));
                                a8Var.setOnClickListener(new zy4(t8cVar, runnableArr, re6Var2, (byte) 24));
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
                        r8cVar.getLocationInWindow(iArr);
                        Point point = gl.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = gl.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (r8cVar.getMeasuredHeight() + i9) - gl.M(8.0f);
                        }
                        m8Var.showAtLocation(w8cVar2.b, 51, iArr[0] - gl.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, vxe.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        qx0 qx0Var = new qx0((byte) 8, context, this);
        this.b = qx0Var;
        cub.X(qx0Var, i4, w8cVar.H0);
        qx0Var.setTextSize(1, 20.0f);
        qx0Var.setTypeface(gl.o());
        qx0Var.setText(ue6.M0(2131753751, null));
        qx0Var.setPivotX(0.0f);
        qx0Var.setPivotY(0.0f);
        addView(qx0Var, vxe.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        stb stbVar = new stb((byte) 21, context, this);
        this.c = stbVar;
        if (ue6.a0) {
            stbVar.setGravity(5);
        }
        stbVar.setPivotX(0.0f);
        stbVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            cub.X(textView, etb.Gj, w8cVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(w8c.z0(w8c.E0(str, null, null)));
            textView.setPadding(0, gl.M(2.0f), 0, gl.M(2.0f));
        }
        ImageView k = nf4.k(context, 2131232702);
        int i6 = etb.Gj;
        cub.s(k, i6, w8cVar.H0, mode);
        if (ue6.a0) {
            k.setScaleX(-1.0f);
        }
        r8c r8cVar = new r8c(this, context);
        this.e = r8cVar;
        if (ue6.a0) {
            r8cVar.setGravity(5);
        }
        r8cVar.b(0.25f, 350L, q53.h);
        cub.U(r8cVar, i6, w8cVar.H0);
        r8cVar.setTextSize(gl.M(14.0f));
        r8cVar.setText(w8c.z0(w8c.E0(w8cVar.q1, null, null)));
        r8cVar.setPadding(gl.M(4.0f), gl.M(2.0f), gl.M(4.0f), gl.M(2.0f));
        r8cVar.setOnClickListener(new View.OnClickListener(this) {
            public final t8c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                t8c t8cVar = this.b;
                switch (b) {
                    case 0:
                        t8cVar.n.dismiss();
                        return;
                    default:
                        r8c r8cVar2 = t8cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(t8cVar.getContext(), null);
                        Drawable mutate = t8cVar.getContext().getDrawable(2131232584).mutate();
                        int i62 = etb.G8;
                        w8c w8cVar2 = t8cVar.n;
                        cub.x(t8cVar, mutate, i62, w8cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = gac.N;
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
                            if (!re6Var2.f.equals(w8cVar2.p1) && "remote".equals(re6Var2.d)) {
                                TextUtils.equals(w8cVar2.q1, re6Var2.f);
                                Context context2 = t8cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, w8cVar2.H0, context2, z2, z);
                                a8Var.setText(w8c.z0(w8c.E0(re6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(w8cVar2.q1, re6Var2.f));
                                a8Var.setOnClickListener(new zy4(t8cVar, runnableArr, re6Var2, (byte) 24));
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
                        r8cVar2.getLocationInWindow(iArr);
                        Point point = gl.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = gl.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (r8cVar2.getMeasuredHeight() + i9) - gl.M(8.0f);
                        }
                        m8Var.showAtLocation(w8cVar2.b, 51, iArr[0] - gl.M(8.0f), measuredHeight);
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
            stbVar.addView(r8cVar, vxe.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                stbVar.addView(k, vxe.t(-2, -2, 16, 0, 1, 0, 0));
                stbVar.addView(this.d, vxe.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                stbVar.addView(textView2, vxe.t(-2, -2, 16, 0, 0, 4, 0));
                stbVar.addView(k, vxe.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            stbVar.addView(r8cVar, vxe.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(stbVar, vxe.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        cub.h(etb.V5, w8cVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, vxe.d(-1, gl.f1() / gl.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = bze.a((f - gl.m) / gl.M(64.0f), 0.0f, 1.0f);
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
        stb stbVar = this.c;
        if (!z) {
            qx0Var.setTranslationX(gl.S1(gl.O(50.0f), 0.0f, interpolation));
            stbVar.setTranslationX(gl.S1(gl.O(50.0f), 0.0f, interpolation));
        }
        stbVar.setTranslationY(gl.S1(gl.O(-22.0f), 0.0f, interpolation));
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
