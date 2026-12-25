package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class l2c extends TableLayout implements w6c {
    public final z6c a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public float n;
    public ArrayList r;
    public ArrayList s;

    public l2c(Context context, z6c z6cVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, cn.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = z6cVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(l2c l2cVar) {
        return l2cVar.b;
    }

    public final j2c b(CharSequence charSequence) {
        f8b f8bVar = new f8b(getContext());
        int i = d7c.A6;
        z6c z6cVar = this.a;
        f8c.X(f8bVar, i, z6cVar);
        f8c.G(f8bVar, d7c.Rc, z6cVar);
        f8bVar.setTextSize(1, 14.0f);
        f8bVar.setText(s24.m(charSequence, f8bVar.getPaint().getFontMetricsInt(), false, null, 0));
        v28.i(f8bVar);
        f8bVar.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        j2c j2cVar = new j2c(this, f8bVar, true);
        tableRow.addView(j2cVar, layoutParams);
        addView(tableRow);
        return j2cVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        bo boVar = new bo(getContext());
        f8c.X(boVar, d7c.A6, this.a);
        boVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        qh7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        boVar.setText(qh7.O5(s24.m(spannableStringBuilder, boVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, boVar.getPaint().getFontMetricsInt(), false));
        v28.i(boVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new j2c(this, boVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new k2c(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new i2c(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        z71 z71Var = new z71(getContext());
        int i = d7c.A6;
        z6c z6cVar = this.a;
        f8c.X(z71Var, i, z6cVar);
        z71Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(s24.m(charSequence, z71Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) a81.b(str2, runnable, z6cVar, num));
        }
        z71Var.setText(spannableStringBuilder);
        v28.i(z71Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new k2c(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new i2c(this, z71Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, k2c[] k2cVarArr, z71[] z71VarArr) {
        z71 z71Var = new z71(getContext());
        f8c.X(z71Var, d7c.A6, this.a);
        z71Var.setTextSize(1, 14.0f);
        z71Var.setText(s24.m(charSequence, z71Var.getPaint().getFontMetricsInt(), false, null, 0));
        v28.i(z71Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        k2c k2cVar = new k2c(this, str);
        if (k2cVarArr != null) {
            k2cVarArr[0] = k2cVar;
        }
        tableRow.addView(k2cVar, layoutParams);
        tableRow.addView(new i2c(this, z71Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (z71VarArr != null) {
            z71VarArr[0] = z71Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, uo6.a0(null, null, 2131742129, uo6.D0().r0().format(new Date(j)), uo6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, sbd sbdVar) {
        Context context = getContext();
        z6c z6cVar = this.a;
        z71 z71Var = new z71(context, z6cVar);
        z71Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        z71Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = d7c.Rc;
        f8c.X(z71Var, i, z6cVar);
        f8c.G(z71Var, i, z6cVar);
        z71Var.setTextSize(1, 14.0f);
        z71Var.setSingleLine(true);
        z71Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new rm(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        z71Var.setText(spannableStringBuilder);
        if (str2 != null) {
            z71Var.S = new a81(str2, sbdVar, z6cVar);
        }
        return m(z71Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, xab xabVar, String str2, rbd rbdVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        tj6 tj6Var = new tj6(getContext(), null);
        tj6Var.setTypeface(cn.r1("fonts/rmono.ttf"));
        float f = i;
        tj6Var.setTextSize(1, f);
        int i2 = d7c.d5;
        z6c z6cVar = this.a;
        f8c.X(tj6Var, i2, z6cVar);
        tj6Var.setMaxLines(4);
        int i3 = 0;
        tj6Var.setSingleLine(false);
        tj6Var.setText(charSequence);
        tj6Var.setDisablePaddingsOffsetY(true);
        tj6Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(10.66f), cn.M(9.33f));
        frameLayout.addView(tj6Var, eff.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            a81 a81Var = new a81(str2, rbdVar, z6cVar);
            z71 z71Var = new z71(getContext(), z6cVar);
            z71Var.setTextSize(1, f);
            z71Var.setPadding(0, cn.M(9.33f), 0, cn.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(a81Var, 0, spannableString.length(), 33);
            z71Var.setText(spannableString);
            if (xabVar != null) {
                i3 = 34;
            }
            float f2 = i3 + 12.66f;
            ((FrameLayout.LayoutParams) tj6Var.getLayoutParams()).rightMargin = cn.M(f2) + a81Var.a();
            frameLayout.addView(z71Var, eff.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new wab(tj6Var, z71Var, (byte) 1));
        }
        if (xabVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232118);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = d7c.p6;
            f8c.s(imageView, i4, z6cVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new i1c(charSequence, xabVar, (byte) 2));
            slf.a(imageView);
            k3a d0 = d7c.d0(d7c.q1(0.1f, d7c.u0(i4, z6cVar)), 7, -1);
            b8c K = f8c.K(0.1f, i4);
            imageView.setBackground(d0);
            f8c.j(imageView, d0, null, K, z6cVar);
            frameLayout.addView(imageView, eff.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, xab xabVar) {
        k(str, charSequence, i, xabVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new k2c(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new i2c(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow n(String str, int i, long j, Runnable runnable, String str2, Runnable runnable2) {
        String str3;
        boolean z;
        String str4;
        boolean z2;
        boolean z3;
        Context context = getContext();
        z6c z6cVar = this.a;
        z71 z71Var = new z71(context, z6cVar);
        z71Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        z71Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = d7c.xi;
        f8c.X(z71Var, i2, z6cVar);
        f8c.G(z71Var, i2, z6cVar);
        z71Var.setTextSize(1, 14.0f);
        z71Var.setSingleLine(true);
        z71Var.setDisablePaddingsOffsetY(true);
        af0 af0Var = new af0(24.0f, i, z71Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = af0Var.b;
        if (i3 == 0) {
            str4 = uo6.M0(2131744402, null);
            qr2 a = yhb.a(44, "anonymous");
            int M = cn.M(16.0f);
            int M2 = cn.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.f0(a);
            z2 = false;
            z3 = false;
        } else if (lvc.C(j)) {
            str4 = uo6.M0(2131744378, null);
            qr2 a2 = yhb.a(44, "fragment");
            int M3 = cn.M(16.0f);
            int M4 = cn.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.f0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
                if (b2 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String r = lvc.r(b2);
                af0Var.e(b2);
                str4 = r;
            } else {
                TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = O0.title;
                    z = false;
                }
                af0Var.b(O0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(af0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new rm(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            z71Var.S = new a81(str2, runnable2, z6cVar);
        }
        z71Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(z71Var, str);
    }

    public final void o(String str, int i, long j, Runnable runnable) {
        n(str, i, j, runnable, null, null);
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        super.onLayout(z, i, i2, i3, i4);
        Paint.Style style = Paint.Style.STROKE;
        Paint paint = this.e;
        paint.setStyle(style);
        paint.setStrokeWidth(this.f);
        Paint.Style style2 = Paint.Style.FILL;
        Paint paint2 = this.d;
        paint2.setStyle(style2);
        int i5 = d7c.Zh;
        z6c z6cVar = this.a;
        paint.setColor(d7c.u0(i5, z6cVar));
        paint2.setColor(d7c.u0(d7c.Yh, z6cVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof k2c) {
                        k2c k2cVar = (k2c) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (k2cVar.b != z6 || k2cVar.c != z7) {
                            k2cVar.b = z6;
                            k2cVar.c = z7;
                            k2cVar.invalidate();
                        }
                    } else if (childAt instanceof i2c) {
                        i2c i2cVar = (i2c) childAt;
                        if (i6 == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (i6 == childCount - 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (i2cVar.b != z3 || i2cVar.c != z4) {
                            i2cVar.b = z3;
                            i2cVar.c = z4;
                            i2cVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (i2cVar.d != z5 || i2cVar.e != z7) {
                            i2cVar.d = z5;
                            i2cVar.e = z7;
                            i2cVar.invalidate();
                        }
                    } else if (childAt instanceof j2c) {
                        j2c j2cVar = (j2c) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (j2cVar.c != z2 || j2cVar.d != z7) {
                            j2cVar.c = z2;
                            j2cVar.d = z7;
                            j2cVar.invalidate();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        View view;
        if (this.n > 0.0f) {
            int size = (int) (View.MeasureSpec.getSize(i) * this.n);
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                if (getChildAt(i3) instanceof TableRow) {
                    view = ((TableRow) getChildAt(i3)).getChildAt(0);
                } else {
                    view = null;
                }
                if (view instanceof k2c) {
                    k2c k2cVar = (k2c) view;
                    int i4 = k2c.d;
                    float f = 0.0f;
                    for (String str : k2cVar.getText().toString().split("\\s+")) {
                        f = Math.max(f, k2cVar.getPaint().measureText(str));
                    }
                    int max = Math.max(size, k2cVar.getPaddingRight() + k2cVar.getPaddingLeft() + ((int) Math.ceil(f)));
                    if (k2cVar.getMaxWidth() != max) {
                        k2cVar.setMaxWidth(max);
                    }
                }
            }
        }
        super.onMeasure(i, i2);
    }

    public final TableRow p(String str, final int i, final long j, Runnable runnable) {
        String str2;
        String str3;
        boolean z;
        Context context = getContext();
        z6c z6cVar = this.a;
        final rj6 rj6Var = new rj6(context, z6cVar);
        rj6Var.setPadding(cn.M(12.66f), cn.M(9.33f), cn.M(12.66f), cn.M(9.33f));
        int i2 = d7c.xi;
        f8c.W(rj6Var, i2, z6cVar);
        rj6Var.setLinkTextColor(d7c.u0(i2, z6cVar));
        rj6Var.setTextSize(14);
        af0 af0Var = new af0(24.0f, i, rj6Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = af0Var.b;
        if (i3 == 0) {
            str3 = uo6.M0(2131744402, null);
            qr2 a = yhb.a(44, "anonymous");
            int M = cn.M(16.0f);
            int M2 = cn.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.f0(a);
            z = false;
        } else {
            if (lvc.C(j)) {
                str3 = uo6.M0(2131744378, null);
                qr2 a2 = yhb.a(44, "fragment");
                int M3 = cn.M(16.0f);
                int M4 = cn.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.f0(a2);
            } else if (j >= 0) {
                TLRPC.User b2 = cq7.w1(i).b2(Long.valueOf(j));
                String r = lvc.r(b2);
                af0Var.e(b2);
                str3 = r;
            } else {
                TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    str2 = "";
                } else {
                    str2 = O0.title;
                }
                af0Var.b(O0);
                str3 = str2;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str3));
        spannableStringBuilder.setSpan(af0Var, 0, 1, 33);
        if (z) {
            rj6Var.setClickable(true);
            spannableStringBuilder.setSpan(new rm(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = d7c.u0(i2, z6cVar);
        final pn pnVar = new pn(cn.M(20.0f), rj6Var);
        pnVar.k(Integer.valueOf(u0));
        pnVar.M = cn.M(12.0f);
        pnVar.N = 0;
        if (this.r == null) {
            this.r = new ArrayList();
            this.s = new ArrayList();
        }
        this.r.add(rj6Var);
        this.s.add(pnVar);
        rj6Var.addOnAttachStateChangeListener(new hs1(pnVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(2131232322).mutate();
        f8c.x(this, mutate, i2, z6cVar, PorterDuff.Mode.SRC_IN);
        cxc cxcVar = new cxc() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.h2c.a(java.lang.Object):void");
            }
        };
        cxcVar.a(null);
        rj6Var.i(pnVar);
        v28.f(i).h(rj6Var, 2, cxcVar);
        v28.f(i).h(rj6Var, v28.v5, cxcVar);
        rj6Var.l(spannableStringBuilder, false);
        return m(rj6Var, str);
    }

    @Override
    public final void updateColors() {
        int i = d7c.Zh;
        z6c z6cVar = this.a;
        this.e.setColor(d7c.u0(i, z6cVar));
        this.d.setColor(d7c.u0(d7c.Yh, z6cVar));
        try {
            if (this.r != null && this.s != null) {
                int u0 = d7c.u0(d7c.xi, z6cVar);
                for (int i2 = 0; i2 < this.r.size(); i2++) {
                    rj6 rj6Var = (rj6) this.r.get(i2);
                    if (rj6Var != null) {
                        rj6Var.setLinkTextColor(u0);
                        rj6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.s.size(); i3++) {
                    pn pnVar = (pn) this.s.get(i3);
                    if (pnVar != null) {
                        pnVar.k(Integer.valueOf(u0));
                    }
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            View childAt = getChildAt(i4);
            childAt.invalidate();
            if (childAt instanceof ViewGroup) {
                int i5 = 0;
                while (true) {
                    ViewGroup viewGroup = (ViewGroup) childAt;
                    if (i5 < viewGroup.getChildCount()) {
                        viewGroup.getChildAt(i5).invalidate();
                        i5++;
                    }
                }
            }
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
