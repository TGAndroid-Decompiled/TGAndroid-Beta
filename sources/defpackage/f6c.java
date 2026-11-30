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
public final class f6c extends FrameLayout {
    public final ImageView a;
    public final fx0 b;
    public final drb c;
    public final TextView d;
    public final d6c e;
    public final View f;
    public final View h;
    public final i6c n;

    public f6c(i6c i6cVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = i6cVar;
        View view = new View(context);
        this.f = view;
        int i3 = pqb.h5;
        kqb kqbVar = i6cVar.J0;
        String str = i6cVar.t1;
        nrb.h(i3, kqbVar, view);
        addView(view, que.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231246);
        int i4 = pqb.j5;
        kqb kqbVar2 = i6cVar.J0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        nrb.s(imageView, i4, kqbVar2, mode);
        int i5 = pqb.i6;
        hf0 f0 = pqb.f0(pqb.v0(i5, i6cVar.J0), 1, -1);
        jrb M = nrb.M(i5);
        kqb kqbVar3 = i6cVar.J0;
        imageView.setBackground(f0);
        nrb.j(imageView, f0, null, M, kqbVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final f6c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                f6c f6cVar = this.b;
                switch (b) {
                    case 0:
                        f6cVar.n.dismiss();
                        return;
                    default:
                        d6c d6cVar = f6cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(f6cVar.getContext(), null);
                        Drawable mutate = f6cVar.getContext().getDrawable(2131232583).mutate();
                        int i6 = pqb.G8;
                        i6c i6cVar2 = f6cVar.n;
                        nrb.x(f6cVar, mutate, i6, i6cVar2.J0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = r7c.N;
                        ArrayList arrayList = new ArrayList(sc6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            qc6 qc6Var = (qc6) arrayList.get(i7);
                            if (qc6Var == null || (((str2 = qc6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(qc6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new m06(sc6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            qc6 qc6Var2 = (qc6) arrayList.get(i8);
                            if (!qc6Var2.f.equals(i6cVar2.t1) && "remote".equals(qc6Var2.d)) {
                                TextUtils.equals(i6cVar2.u1, qc6Var2.f);
                                Context context2 = f6cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, i6cVar2.J0, context2, z2, z);
                                a8Var.setText(i6c.F0(i6c.K0(qc6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(i6cVar2.u1, qc6Var2.f));
                                a8Var.setOnClickListener(new ix4(f6cVar, runnableArr, qc6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                                z2 = false;
                            }
                        }
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new lo1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        d6cVar.getLocationInWindow(iArr);
                        Point point = gl.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = gl.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (d6cVar.getMeasuredHeight() + i9) - gl.M(8.0f);
                        }
                        m8Var.showAtLocation(i6cVar2.b, 51, iArr[0] - gl.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, que.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        fx0 fx0Var = new fx0((byte) 7, context, this);
        this.b = fx0Var;
        nrb.X(fx0Var, i4, i6cVar.J0);
        fx0Var.setTextSize(1, 20.0f);
        fx0Var.setTypeface(gl.o());
        fx0Var.setText(sc6.M0(2131753751, null));
        fx0Var.setPivotX(0.0f);
        fx0Var.setPivotY(0.0f);
        addView(fx0Var, que.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        drb drbVar = new drb((byte) 21, context, this);
        this.c = drbVar;
        if (sc6.a0) {
            drbVar.setGravity(5);
        }
        drbVar.setPivotX(0.0f);
        drbVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            nrb.X(textView, pqb.Gj, i6cVar.J0);
            textView.setTextSize(1, 14.0f);
            textView.setText(i6c.F0(i6c.K0(str, null, null)));
            textView.setPadding(0, gl.M(2.0f), 0, gl.M(2.0f));
        }
        ImageView k = me4.k(context, 2131232701);
        int i6 = pqb.Gj;
        nrb.s(k, i6, i6cVar.J0, mode);
        if (sc6.a0) {
            k.setScaleX(-1.0f);
        }
        d6c d6cVar = new d6c(this, context);
        this.e = d6cVar;
        if (sc6.a0) {
            d6cVar.setGravity(5);
        }
        d6cVar.b(0.25f, 350L, t43.h);
        nrb.U(d6cVar, i6, i6cVar.J0);
        d6cVar.setTextSize(gl.M(14.0f));
        d6cVar.setText(i6c.F0(i6c.K0(i6cVar.u1, null, null)));
        d6cVar.setPadding(gl.M(4.0f), gl.M(2.0f), gl.M(4.0f), gl.M(2.0f));
        d6cVar.setOnClickListener(new View.OnClickListener(this) {
            public final f6c b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                f6c f6cVar = this.b;
                switch (b) {
                    case 0:
                        f6cVar.n.dismiss();
                        return;
                    default:
                        d6c d6cVar2 = f6cVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(f6cVar.getContext(), null);
                        Drawable mutate = f6cVar.getContext().getDrawable(2131232583).mutate();
                        int i62 = pqb.G8;
                        i6c i6cVar2 = f6cVar.n;
                        nrb.x(f6cVar, mutate, i62, i6cVar2.J0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = r7c.N;
                        ArrayList arrayList = new ArrayList(sc6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            qc6 qc6Var = (qc6) arrayList.get(i7);
                            if (qc6Var == null || (((str2 = qc6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(qc6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new m06(sc6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            qc6 qc6Var2 = (qc6) arrayList.get(i8);
                            if (!qc6Var2.f.equals(i6cVar2.t1) && "remote".equals(qc6Var2.d)) {
                                TextUtils.equals(i6cVar2.u1, qc6Var2.f);
                                Context context2 = f6cVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                a8 a8Var = new a8(2, i6cVar2.J0, context2, z2, z);
                                a8Var.setText(i6c.F0(i6c.K0(qc6Var2.f, null, null)));
                                a8Var.setChecked(TextUtils.equals(i6cVar2.u1, qc6Var2.f));
                                a8Var.setOnClickListener(new ix4(f6cVar, runnableArr, qc6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(a8Var);
                                z2 = false;
                            }
                        }
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new lo1(m8Var, (byte) 1);
                        m8Var.e = true;
                        m8Var.c = (short) 220;
                        m8Var.setOutsideTouchable(true);
                        m8Var.setClippingEnabled(true);
                        m8Var.setAnimationStyle(2131755192);
                        m8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        d6cVar2.getLocationInWindow(iArr);
                        Point point = gl.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = gl.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (d6cVar2.getMeasuredHeight() + i9) - gl.M(8.0f);
                        }
                        m8Var.showAtLocation(i6cVar2.b, 51, iArr[0] - gl.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = sc6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            drbVar.addView(d6cVar, que.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                drbVar.addView(k, que.t(-2, -2, 16, 0, 1, 0, 0));
                drbVar.addView(this.d, que.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                drbVar.addView(textView2, que.t(-2, -2, 16, 0, 0, 4, 0));
                drbVar.addView(k, que.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            drbVar.addView(d6cVar, que.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(drbVar, que.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        nrb.h(pqb.V5, i6cVar.J0, view2);
        view2.setAlpha(0.0f);
        addView(view2, que.d(-1, gl.f1() / gl.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = bwe.a((f - gl.m) / gl.M(64.0f), 0.0f, 1.0f);
        if (!this.n.J0()) {
            a = 1.0f;
        }
        float interpolation = t43.g.getInterpolation(a);
        float S1 = gl.S1(0.85f, 1.0f, interpolation);
        fx0 fx0Var = this.b;
        fx0Var.setScaleX(S1);
        fx0Var.setScaleY(gl.S1(0.85f, 1.0f, interpolation));
        fx0Var.setTranslationY(gl.S1(gl.O(-12.0f), 0.0f, interpolation));
        boolean z = sc6.a0;
        drb drbVar = this.c;
        if (!z) {
            fx0Var.setTranslationX(gl.S1(gl.O(50.0f), 0.0f, interpolation));
            drbVar.setTranslationX(gl.S1(gl.O(50.0f), 0.0f, interpolation));
        }
        drbVar.setTranslationY(gl.S1(gl.O(-22.0f), 0.0f, interpolation));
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
