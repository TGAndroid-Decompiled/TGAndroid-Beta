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
public final class abc extends FrameLayout {
    public final ImageView a;
    public final dy0 b;
    public final zvb c;
    public final TextView d;
    public final yac e;
    public final View f;
    public final View h;
    public final dbc n;

    public abc(dbc dbcVar, Context context) {
        super(context);
        int i;
        int i2;
        this.n = dbcVar;
        View view = new View(context);
        this.f = view;
        int i3 = lvb.h5;
        hvb hvbVar = dbcVar.H0;
        String str = dbcVar.p1;
        jwb.h(i3, hvbVar, view);
        addView(view, j0f.d(-1, 44.0f, 55, 0.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.a = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(2131231246);
        int i4 = lvb.j5;
        hvb hvbVar2 = dbcVar.H0;
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        jwb.s(imageView, i4, hvbVar2, mode);
        int i5 = lvb.i6;
        fg0 f0 = lvb.f0(lvb.v0(i5, dbcVar.H0), 1, -1);
        fwb M = jwb.M(i5);
        hvb hvbVar3 = dbcVar.H0;
        imageView.setBackground(f0);
        jwb.j(imageView, f0, null, M, hvbVar3);
        imageView.setAlpha(0.0f);
        imageView.setOnClickListener(new View.OnClickListener(this) {
            public final abc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                abc abcVar = this.b;
                switch (b) {
                    case 0:
                        abcVar.n.dismiss();
                        return;
                    default:
                        yac yacVar = abcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(abcVar.getContext(), null);
                        Drawable mutate = abcVar.getContext().getDrawable(2131232588).mutate();
                        int i6 = lvb.G8;
                        dbc dbcVar2 = abcVar.n;
                        jwb.x(abcVar, mutate, i6, dbcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = ncc.O;
                        ArrayList arrayList = new ArrayList(ag6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            xf6 xf6Var = (xf6) arrayList.get(i7);
                            if (xf6Var == null || (((str2 = xf6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(xf6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new r36(ag6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            xf6 xf6Var2 = (xf6) arrayList.get(i8);
                            if (!xf6Var2.f.equals(dbcVar2.p1) && "remote".equals(xf6Var2.d)) {
                                TextUtils.equals(dbcVar2.q1, xf6Var2.f);
                                Context context2 = abcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                b8 b8Var = new b8(2, dbcVar2.H0, context2, z2, z);
                                b8Var.setText(dbc.A0(dbc.F0(xf6Var2.f, null, null)));
                                b8Var.setChecked(TextUtils.equals(dbcVar2.q1, xf6Var2.f));
                                b8Var.setOnClickListener(new d05(abcVar, runnableArr, xf6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
                                z2 = false;
                            }
                        }
                        n8 n8Var = new n8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new mp1(n8Var, (byte) 1);
                        n8Var.e = true;
                        n8Var.c = (short) 220;
                        n8Var.setOutsideTouchable(true);
                        n8Var.setClippingEnabled(true);
                        n8Var.setAnimationStyle(2131755192);
                        n8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        yacVar.getLocationInWindow(iArr);
                        Point point = pl.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = pl.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (yacVar.getMeasuredHeight() + i9) - pl.M(8.0f);
                        }
                        n8Var.showAtLocation(dbcVar2.b, 51, iArr[0] - pl.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        addView(imageView, j0f.d(54, 54.0f, 48, 1.0f, 1.0f, 1.0f, 1.0f));
        dy0 dy0Var = new dy0((byte) 8, context, this);
        this.b = dy0Var;
        jwb.X(dy0Var, i4, dbcVar.H0);
        dy0Var.setTextSize(1, 20.0f);
        dy0Var.setTypeface(pl.o());
        dy0Var.setText(ag6.M0(2131753751, null));
        dy0Var.setPivotX(0.0f);
        dy0Var.setPivotY(0.0f);
        addView(dy0Var, j0f.d(-1, -2.0f, 55, 22.0f, 20.0f, 22.0f, 0.0f));
        zvb zvbVar = new zvb((byte) 21, context, this);
        this.c = zvbVar;
        if (ag6.a0) {
            zvbVar.setGravity(5);
        }
        zvbVar.setPivotX(0.0f);
        zvbVar.setPivotY(0.0f);
        if (!TextUtils.isEmpty(str) && !"und".equals(str)) {
            TextView textView = new TextView(context);
            this.d = textView;
            textView.setLines(1);
            jwb.X(textView, lvb.Gj, dbcVar.H0);
            textView.setTextSize(1, 14.0f);
            textView.setText(dbc.A0(dbc.F0(str, null, null)));
            textView.setPadding(0, pl.M(2.0f), 0, pl.M(2.0f));
        }
        ImageView k = tg4.k(context, 2131232706);
        int i6 = lvb.Gj;
        jwb.s(k, i6, dbcVar.H0, mode);
        if (ag6.a0) {
            k.setScaleX(-1.0f);
        }
        yac yacVar = new yac(this, context);
        this.e = yacVar;
        if (ag6.a0) {
            yacVar.setGravity(5);
        }
        yacVar.b(0.25f, 350L, j63.h);
        jwb.U(yacVar, i6, dbcVar.H0);
        yacVar.setTextSize(pl.M(14.0f));
        yacVar.setText(dbc.A0(dbc.F0(dbcVar.q1, null, null)));
        yacVar.setPadding(pl.M(4.0f), pl.M(2.0f), pl.M(4.0f), pl.M(2.0f));
        yacVar.setOnClickListener(new View.OnClickListener(this) {
            public final abc b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view2) {
                int measuredHeight;
                boolean z;
                String str2;
                byte b = r2;
                abc abcVar = this.b;
                switch (b) {
                    case 0:
                        abcVar.n.dismiss();
                        return;
                    default:
                        yac yacVar2 = abcVar.e;
                        ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(abcVar.getContext(), null);
                        Drawable mutate = abcVar.getContext().getDrawable(2131232588).mutate();
                        int i62 = lvb.G8;
                        dbc dbcVar2 = abcVar.n;
                        jwb.x(abcVar, mutate, i62, dbcVar2.H0, PorterDuff.Mode.MULTIPLY);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackground(mutate);
                        Runnable[] runnableArr = new Runnable[1];
                        List list = ncc.O;
                        ArrayList arrayList = new ArrayList(ag6.D0().N.values());
                        int i7 = 0;
                        while (i7 < arrayList.size()) {
                            xf6 xf6Var = (xf6) arrayList.get(i7);
                            if (xf6Var == null || (((str2 = xf6Var.c) != null && str2.endsWith("_raw")) || !"remote".equals(xf6Var.d))) {
                                arrayList.remove(i7);
                                i7--;
                            }
                            i7++;
                        }
                        Collections.sort(arrayList, new r36(ag6.D0().B, (byte) 1));
                        boolean z2 = true;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            xf6 xf6Var2 = (xf6) arrayList.get(i8);
                            if (!xf6Var2.f.equals(dbcVar2.p1) && "remote".equals(xf6Var2.d)) {
                                TextUtils.equals(dbcVar2.q1, xf6Var2.f);
                                Context context2 = abcVar.getContext();
                                if (i8 == arrayList.size() - 1) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                b8 b8Var = new b8(2, dbcVar2.H0, context2, z2, z);
                                b8Var.setText(dbc.A0(dbc.F0(xf6Var2.f, null, null)));
                                b8Var.setChecked(TextUtils.equals(dbcVar2.q1, xf6Var2.f));
                                b8Var.setOnClickListener(new d05(abcVar, runnableArr, xf6Var2, (byte) 24));
                                actionBarPopupWindow$ActionBarPopupWindowLayout.addView(b8Var);
                                z2 = false;
                            }
                        }
                        n8 n8Var = new n8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        runnableArr[0] = new mp1(n8Var, (byte) 1);
                        n8Var.e = true;
                        n8Var.c = (short) 220;
                        n8Var.setOutsideTouchable(true);
                        n8Var.setClippingEnabled(true);
                        n8Var.setAnimationStyle(2131755192);
                        n8Var.setFocusable(true);
                        int[] iArr = new int[2];
                        yacVar2.getLocationInWindow(iArr);
                        Point point = pl.q;
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(point.x, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(point.y, Integer.MIN_VALUE));
                        int measuredHeight2 = actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredHeight();
                        int i9 = iArr[1];
                        if (i9 > (point.y * 0.9f) - measuredHeight2) {
                            measuredHeight = pl.M(8.0f) + (i9 - measuredHeight2);
                        } else {
                            measuredHeight = (yacVar2.getMeasuredHeight() + i9) - pl.M(8.0f);
                        }
                        n8Var.showAtLocation(dbcVar2.b, 51, iArr[0] - pl.M(8.0f), measuredHeight);
                        return;
                }
            }
        });
        boolean z = ag6.a0;
        TextView textView2 = this.d;
        if (z) {
            if (textView2 != null) {
                i2 = 3;
            } else {
                i2 = 0;
            }
            zvbVar.addView(yacVar, j0f.t(-2, -2, 16, 0, 0, i2, 0));
            if (this.d != null) {
                zvbVar.addView(k, j0f.t(-2, -2, 16, 0, 1, 0, 0));
                zvbVar.addView(this.d, j0f.t(-2, -2, 16, 4, 0, 0, 0));
            }
        } else {
            if (textView2 != null) {
                zvbVar.addView(textView2, j0f.t(-2, -2, 16, 0, 0, 4, 0));
                zvbVar.addView(k, j0f.t(-2, -2, 16, 0, 1, 0, 0));
            }
            if (this.d != null) {
                i = 3;
            } else {
                i = 0;
            }
            zvbVar.addView(yacVar, j0f.t(-2, -2, 16, i, 0, 0, 0));
        }
        addView(zvbVar, j0f.d(-1, -2.0f, 55, 22.0f, 43.0f, 22.0f, 0.0f));
        View view2 = new View(context);
        this.h = view2;
        jwb.h(lvb.V5, dbcVar.H0, view2);
        view2.setAlpha(0.0f);
        addView(view2, j0f.d(-1, pl.g1() / pl.O(1.0f), 55, 0.0f, 56.0f, 0.0f, 0.0f));
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(78.0f), 1073741824));
    }

    @Override
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        float a = p1f.a((f - pl.m) / pl.M(64.0f), 0.0f, 1.0f);
        if (!this.n.E0()) {
            a = 1.0f;
        }
        float interpolation = j63.g.getInterpolation(a);
        float T1 = pl.T1(0.85f, 1.0f, interpolation);
        dy0 dy0Var = this.b;
        dy0Var.setScaleX(T1);
        dy0Var.setScaleY(pl.T1(0.85f, 1.0f, interpolation));
        dy0Var.setTranslationY(pl.T1(pl.O(-12.0f), 0.0f, interpolation));
        boolean z = ag6.a0;
        zvb zvbVar = this.c;
        if (!z) {
            dy0Var.setTranslationX(pl.T1(pl.O(50.0f), 0.0f, interpolation));
            zvbVar.setTranslationX(pl.T1(pl.O(50.0f), 0.0f, interpolation));
        }
        zvbVar.setTranslationY(pl.T1(pl.O(-22.0f), 0.0f, interpolation));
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
