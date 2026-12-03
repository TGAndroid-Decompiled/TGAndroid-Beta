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
public final class m9c extends FrameLayout {
    public final ImageView a;
    public final dy0 b;
    public final kub c;
    public final TextView d;
    public final k9c e;
    public final View f;
    public final View h;
    public final p9c n;

    public m9c(p9c p9cVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = p9cVar;
        View view = new View(context);
        this.f = view;
        int i3 = wtb.h5;
        stb stbVar = p9cVar.H0;
        String str = p9cVar.p1;
        uub.h(i3, stbVar, view);
        addView(view, sye.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231246);
        int i4 = wtb.j5;
        stb stbVar2 = p9cVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        uub.s(imageView, i4, stbVar2, mode);
        int i5 = wtb.i6;
        fg0 f0 = wtb.f0(wtb.v0(i5, p9cVar.H0), 1, -1);
        qub M = uub.M(i5);
        stb stbVar3 = p9cVar.H0;
        imageView.setBackground(f0);
        uub.j(imageView, f0, null, M, stbVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final m9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                m9c m9cVar = this.b;
                switch (b) {
                    case 0:
                        m9cVar.n.dismiss();
                        return;
                    default:
                        k9c k9cVar = m9cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(m9cVar.getContext(), null);
                        Drawable mutate = m9cVar.getContext().getDrawable(2131232584).mutate();
                        int i6 = wtb.G8;
                        p9c p9cVar2 = m9cVar.n;
                        uub.x(m9cVar, mutate, i6, p9cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = zac.N;
                        ArrayList arrayList = new ArrayList(qf6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            nf6 nf6Var = (nf6) arrayList.get(i7);
                            if (nf6Var == null || (((str2 = nf6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(nf6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new i36(qf6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            nf6 nf6Var2 = (nf6) arrayList.get(i8);
                            if (!nf6Var2.f.equals(p9cVar2.p1) && "remote".equals(nf6Var2.d)) {
                                TextUtils.equals(p9cVar2.q1, nf6Var2.f);
                                Context context2 = m9cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, p9cVar2.H0, context2, z2, z);
                                a8Var.setText(p9c.z0(p9c.E0(nf6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(p9cVar2.q1, nf6Var2.f));
                                a8Var.setOnClickListener(new vz4(m9cVar, runnableArr, nf6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                                z2 = false;
                            }
                        }
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new np1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        k9cVar.getLocationInWindow(iArr);
                        Point point = pl.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = pl.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (k9cVar.getMeasuredHeight() + i9) - pl.M(8.0f);
                        }
                        m8Var.showAtLocation(p9cVar2.b, 51, iArr[0] - pl.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, sye.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        dy0 dy0Var = new dy0((byte) 8, context, this);
        this.b = dy0Var;
        uub.X(dy0Var, i4, p9cVar.H0);
        dy0Var.setTextSize(1, 20.0f);
        dy0Var.setTypeface(pl.o());
        dy0Var.setText(qf6.M0(2131753751, null));
        dy0Var.setPivotX(0.0f);
        dy0Var.setPivotY(0.0f);
        addView(dy0Var, sye.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        kub kubVar = new kub((byte) 21, context, this);
        this.c = kubVar;
        if (qf6.a0) {
            kubVar.setGravity(5);
        }
        kubVar.setPivotX(0.0f);
        kubVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            uub.X(textView, wtb.Gj, p9cVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(p9c.z0(p9c.E0(str, null, null)));
            textView.setPadding(0, pl.M(2.0f), 0, pl.M(2.0f));
        }
        ImageView k = en4.k(context, 2131232702);
        int i6 = wtb.Gj;
        uub.s(k, i6, p9cVar.H0, mode);
        if (qf6.a0) {
            k.setScaleX(-1.0f);
        }
        k9c k9cVar = new k9c(this, context);
        this.e = k9cVar;
        if (qf6.a0) {
            k9cVar.setGravity(5);
        }
        k9cVar.b(0.25f, 350L, k63.h);
        uub.U(k9cVar, i6, p9cVar.H0);
        k9cVar.setTextSize(pl.M(14.0f));
        k9cVar.setText(p9c.z0(p9c.E0(p9cVar.q1, null, null)));
        k9cVar.setPadding(pl.M(4.0f), pl.M(2.0f), pl.M(4.0f), pl.M(2.0f));
        k9cVar.setOnClickListener(new View.OnClickListener(this) {
            public final m9c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                m9c m9cVar = this.b;
                switch (b) {
                    case 0:
                        m9cVar.n.dismiss();
                        return;
                    default:
                        k9c k9cVar2 = m9cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(m9cVar.getContext(), null);
                        Drawable mutate = m9cVar.getContext().getDrawable(2131232584).mutate();
                        int i62 = wtb.G8;
                        p9c p9cVar2 = m9cVar.n;
                        uub.x(m9cVar, mutate, i62, p9cVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = zac.N;
                        ArrayList arrayList = new ArrayList(qf6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            nf6 nf6Var = (nf6) arrayList.get(i7);
                            if (nf6Var == null || (((str2 = nf6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(nf6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new i36(qf6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            nf6 nf6Var2 = (nf6) arrayList.get(i8);
                            if (!nf6Var2.f.equals(p9cVar2.p1) && "remote".equals(nf6Var2.d)) {
                                TextUtils.equals(p9cVar2.q1, nf6Var2.f);
                                Context context2 = m9cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, p9cVar2.H0, context2, z2, z);
                                a8Var.setText(p9c.z0(p9c.E0(nf6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(p9cVar2.q1, nf6Var2.f));
                                a8Var.setOnClickListener(new vz4(m9cVar, runnableArr, nf6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                                z2 = false;
                            }
                        }
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new np1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        k9cVar2.getLocationInWindow(iArr);
                        Point point = pl.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = pl.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (k9cVar2.getMeasuredHeight() + i9) - pl.M(8.0f);
                        }
                        m8Var.showAtLocation(p9cVar2.b, 51, iArr[0] - pl.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = qf6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            kubVar.addView(k9cVar, sye.t(-2, -2, 16, 0, 0, i2, 0));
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
            kubVar.addView(k9cVar, sye.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(kubVar, sye.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        uub.h(wtb.V5, p9cVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, sye.d(-1, pl.g1() / pl.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = yze.a((f - pl.m) / pl.M(64.0f), 0.0f, 1.0f);
        if (!this.n.D0()) {
            a = 1.0f;
        }
        float interpolation = k63.g.getInterpolation(a);
        float T1 = pl.T1(0.85f, 1.0f, interpolation);
        dy0 dy0Var = this.b;
        dy0Var.setScaleX(T1);
        dy0Var.setScaleY(pl.T1(0.85f, 1.0f, interpolation));
        dy0Var.setTranslationY(pl.T1(pl.O(-12.0f), 0.0f, interpolation));
        boolean z = qf6.a0;
        kub kubVar = this.c;
        if (!z) {
            dy0Var.setTranslationX(pl.T1(pl.O(50.0f), 0.0f, interpolation));
            kubVar.setTranslationX(pl.T1(pl.O(50.0f), 0.0f, interpolation));
        }
        kubVar.setTranslationY(pl.T1(pl.O(-22.0f), 0.0f, interpolation));
        float T12 = pl.T1(0.0f, pl.O(-25.0f), interpolation);
        ImageView imageView = this.a;
        imageView.setTranslationX(T12);
        float f2 = 1.0f - interpolation;
        imageView.setAlpha(f2);
        float T13 = pl.T1(0.0f, pl.O(22.0f), interpolation);
        View view = this.h;
        view.setTranslationY(T13);
        view.setAlpha(f2);
    }
}
