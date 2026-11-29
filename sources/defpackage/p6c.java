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
public final class p6c extends FrameLayout {
    public final ImageView a;
    public final ey0 b;
    public final qrb c;
    public final TextView d;
    public final n6c e;
    public final View f;
    public final View h;
    public final s6c n;

    public p6c(s6c s6cVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = s6cVar;
        View view = new View(context);
        this.f = view;
        int i3 = brb.h5;
        wqb wqbVar = s6cVar.J0;
        String str = s6cVar.t1;
        asb.h(i3, wqbVar, view);
        addView(view, dve.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231244);
        int i4 = brb.j5;
        wqb wqbVar2 = s6cVar.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        asb.s(imageView, i4, wqbVar2, mode);
        int i5 = brb.i6;
        hg0 f0 = brb.f0(brb.v0(i5, s6cVar.J0), 1, -1);
        wrb M = asb.M(i5);
        wqb wqbVar3 = s6cVar.J0;
        imageView.setBackground(f0);
        asb.j(imageView, f0, null, M, wqbVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final p6c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                p6c p6cVar = this.b;
                switch (b) {
                    case 0:
                        p6cVar.n.dismiss();
                        return;
                    default:
                        n6c n6cVar = p6cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(p6cVar.getContext(), null);
                        Drawable mutate = p6cVar.getContext().getDrawable(2131232581).mutate();
                        int i6 = brb.G8;
                        s6c s6cVar2 = p6cVar.n;
                        asb.x(p6cVar, mutate, i6, s6cVar2.J0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = b8c.N;
                        ArrayList arrayList = new ArrayList(nd6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ld6 ld6Var = (ld6) arrayList.get(i7);
                            if (ld6Var == null || (((str2 = ld6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ld6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new h16(nd6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ld6 ld6Var2 = (ld6) arrayList.get(i8);
                            if (!ld6Var2.f.equals(s6cVar2.t1) && "remote".equals(ld6Var2.d)) {
                                TextUtils.equals(s6cVar2.u1, ld6Var2.f);
                                Context context2 = p6cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, s6cVar2.J0, context2, z2, z);
                                a8Var.setText(s6c.F0(s6c.K0(ld6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(s6cVar2.u1, ld6Var2.f));
                                a8Var.setOnClickListener(new ey4(p6cVar, runnableArr, ld6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                                z2 = false;
                            }
                        }
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new jp1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        n6cVar.getLocationInWindow(iArr);
                        Point point = hm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = hm.L(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (n6cVar.getMeasuredHeight() + i9) - hm.L(8.0f);
                        }
                        m8Var.showAtLocation(s6cVar2.b, 51, iArr[0] - hm.L(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, dve.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        ey0 ey0Var = new ey0((byte) 7, context, this);
        this.b = ey0Var;
        asb.X(ey0Var, i4, s6cVar.J0);
        ey0Var.setTextSize(1, 20.0f);
        ey0Var.setTypeface(hm.o());
        ey0Var.setText(nd6.M0(2131753727, null));
        ey0Var.setPivotX(0.0f);
        ey0Var.setPivotY(0.0f);
        addView(ey0Var, dve.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        qrb qrbVar = new qrb((byte) 21, context, this);
        this.c = qrbVar;
        if (nd6.a0) {
            qrbVar.setGravity(5);
        }
        qrbVar.setPivotX(0.0f);
        qrbVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            asb.X(textView, brb.Gj, s6cVar.J0);
            textView.setTextSize(1, 14.0f);
            textView.setText(s6c.F0(s6c.K0(str, null, null)));
            textView.setPadding(0, hm.L(2.0f), 0, hm.L(2.0f));
        }
        ImageView k = te4.k(context, 2131232699);
        int i6 = brb.Gj;
        asb.s(k, i6, s6cVar.J0, mode);
        if (nd6.a0) {
            k.setScaleX(-1.0f);
        }
        n6c n6cVar = new n6c(this, context);
        this.e = n6cVar;
        if (nd6.a0) {
            n6cVar.setGravity(5);
        }
        n6cVar.b(0.25f, 350L, r53.h);
        asb.U(n6cVar, i6, s6cVar.J0);
        n6cVar.setTextSize(hm.L(14.0f));
        n6cVar.setText(s6c.F0(s6c.K0(s6cVar.u1, null, null)));
        n6cVar.setPadding(hm.L(4.0f), hm.L(2.0f), hm.L(4.0f), hm.L(2.0f));
        n6cVar.setOnClickListener(new View.OnClickListener(this) {
            public final p6c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                p6c p6cVar = this.b;
                switch (b) {
                    case 0:
                        p6cVar.n.dismiss();
                        return;
                    default:
                        n6c n6cVar2 = p6cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(p6cVar.getContext(), null);
                        Drawable mutate = p6cVar.getContext().getDrawable(2131232581).mutate();
                        int i62 = brb.G8;
                        s6c s6cVar2 = p6cVar.n;
                        asb.x(p6cVar, mutate, i62, s6cVar2.J0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = b8c.N;
                        ArrayList arrayList = new ArrayList(nd6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            ld6 ld6Var = (ld6) arrayList.get(i7);
                            if (ld6Var == null || (((str2 = ld6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(ld6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new h16(nd6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            ld6 ld6Var2 = (ld6) arrayList.get(i8);
                            if (!ld6Var2.f.equals(s6cVar2.t1) && "remote".equals(ld6Var2.d)) {
                                TextUtils.equals(s6cVar2.u1, ld6Var2.f);
                                Context context2 = p6cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, s6cVar2.J0, context2, z2, z);
                                a8Var.setText(s6c.F0(s6c.K0(ld6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(s6cVar2.u1, ld6Var2.f));
                                a8Var.setOnClickListener(new ey4(p6cVar, runnableArr, ld6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                                z2 = false;
                            }
                        }
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new jp1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        n6cVar2.getLocationInWindow(iArr);
                        Point point = hm.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = hm.L(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (n6cVar2.getMeasuredHeight() + i9) - hm.L(8.0f);
                        }
                        m8Var.showAtLocation(s6cVar2.b, 51, iArr[0] - hm.L(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = nd6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            qrbVar.addView(n6cVar, dve.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                qrbVar.addView(k, dve.t(-2, -2, 16, 0, 1, 0, 0));
                qrbVar.addView(this.d, dve.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                qrbVar.addView(textView2, dve.t(-2, -2, 16, 0, 0, 4, 0));
                qrbVar.addView(k, dve.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            qrbVar.addView(n6cVar, dve.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(qrbVar, dve.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        asb.h(brb.V5, s6cVar.J0, view2);
        view2.setAlpha(0.0f);
        addView(view2, dve.d(-1, hm.e1() / hm.N(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(hm.L(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = owe.a((f - hm.m) / hm.L(64.0f), 0.0f, 1.0f);
        if (!this.n.J0()) {
            a = 1.0f;
        }
        float interpolation = r53.g.getInterpolation(a);
        float R1 = hm.R1(0.85f, 1.0f, interpolation);
        ey0 ey0Var = this.b;
        ey0Var.setScaleX(R1);
        ey0Var.setScaleY(hm.R1(0.85f, 1.0f, interpolation));
        ey0Var.setTranslationY(hm.R1(hm.N(-12.0f), 0.0f, interpolation));
        boolean z = nd6.a0;
        qrb qrbVar = this.c;
        if (!z) {
            ey0Var.setTranslationX(hm.R1(hm.N(50.0f), 0.0f, interpolation));
            qrbVar.setTranslationX(hm.R1(hm.N(50.0f), 0.0f, interpolation));
        }
        qrbVar.setTranslationY(hm.R1(hm.N(-22.0f), 0.0f, interpolation));
        float R12 = hm.R1(0.0f, hm.N(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(R12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float R13 = hm.R1(0.0f, hm.N(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(R13);
        view.setAlpha(f2);
    }
}
