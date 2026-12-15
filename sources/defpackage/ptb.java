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
public final class ptb extends TableLayout implements zxb {
    public final cyb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public ptb(Context context, cyb cybVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, bm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = cybVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(ptb ptbVar) {
        return ptbVar.b;
    }

    public final ntb b(CharSequence charSequence) {
        nza nzaVar = new nza(getContext());
        int i = gyb.A6;
        cyb cybVar = this.a;
        izb.X(nzaVar, i, cybVar);
        izb.G(nzaVar, gyb.Rc, cybVar);
        nzaVar.setTextSize(1, 14.0f);
        nzaVar.setText(ry3.m(charSequence, nzaVar.getPaint().getFontMetricsInt(), false, null, 0));
        uv7.i(nzaVar);
        nzaVar.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        ntb ntbVar = new ntb(this, nzaVar, true);
        tableRow.addView(ntbVar, layoutParams);
        addView(tableRow);
        return ntbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        an anVar = new an(getContext());
        izb.X(anVar, gyb.A6, this.a);
        anVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        db7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        anVar.setText(db7.E5(ry3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, anVar.getPaint().getFontMetricsInt(), false));
        uv7.i(anVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new ntb(this, anVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new otb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new mtb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        k61 k61Var = new k61(getContext());
        int i = gyb.A6;
        cyb cybVar = this.a;
        izb.X(k61Var, i, cybVar);
        k61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ry3.m(charSequence, k61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) l61.b(str2, runnable, cybVar, num));
        }
        k61Var.setText(spannableStringBuilder);
        uv7.i(k61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new otb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new mtb(this, k61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, otb[] otbVarArr, k61[] k61VarArr) {
        k61 k61Var = new k61(getContext());
        izb.X(k61Var, gyb.A6, this.a);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setText(ry3.m(charSequence, k61Var.getPaint().getFontMetricsInt(), false, null, 0));
        uv7.i(k61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        otb otbVar = new otb(this, str);
        if (otbVarArr != null) {
            otbVarArr[0] = otbVar;
        }
        tableRow.addView(otbVar, layoutParams);
        tableRow.addView(new mtb(this, k61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (k61VarArr != null) {
            k61VarArr[0] = k61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, ki6.a0(null, null, 2131742240, ki6.D0().r0().format(new Date(j)), ki6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, g0d g0dVar) {
        Context context = getContext();
        cyb cybVar = this.a;
        k61 k61Var = new k61(context, cybVar);
        k61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        k61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = gyb.Rc;
        izb.X(k61Var, i, cybVar);
        izb.G(k61Var, i, cybVar);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setSingleLine(true);
        k61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new ql(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        k61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            k61Var.P = new l61(str2, g0dVar, cybVar);
        }
        return m(k61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, dra draVar, String str2, e0d e0dVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        id6 id6Var = new id6(getContext(), null);
        id6Var.setTypeface(bm.q1("fonts/rmono.ttf"));
        float f = i;
        id6Var.setTextSize(1, f);
        int i2 = gyb.d5;
        cyb cybVar = this.a;
        izb.X(id6Var, i2, cybVar);
        id6Var.setMaxLines(4);
        int i3 = 0;
        id6Var.setSingleLine(false);
        id6Var.setText(charSequence);
        id6Var.setDisablePaddingsOffsetY(true);
        id6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(10.66f), bm.M(9.33f));
        frameLayout.addView(id6Var, l3f.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            l61 l61Var = new l61(str2, e0dVar, cybVar);
            k61 k61Var = new k61(getContext(), cybVar);
            k61Var.setTextSize(1, f);
            k61Var.setPadding(0, bm.M(9.33f), 0, bm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(l61Var, 0, spannableString.length(), 33);
            k61Var.setText(spannableString);
            if (draVar != null) {
                i3 = 34;
            }
            float f2 = i3 + 12.66f;
            ((FrameLayout.LayoutParams) id6Var.getLayoutParams()).rightMargin = bm.M(f2) + l61Var.a();
            frameLayout.addView(k61Var, l3f.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new c2b(id6Var, k61Var, (byte) 1));
        }
        if (draVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232113);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = gyb.p6;
            izb.s(imageView, i4, cybVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new msb(charSequence, draVar, (byte) 2));
            v9f.a(imageView);
            zv9 c0 = gyb.c0(gyb.p1(0.1f, gyb.u0(i4, cybVar)), 7, -1);
            ezb K = izb.K(0.1f, i4);
            imageView.setBackground(c0);
            izb.j(imageView, c0, null, K, cybVar);
            frameLayout.addView(imageView, l3f.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, dra draVar) {
        k(str, charSequence, i, draVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new otb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new mtb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        cyb cybVar = this.a;
        k61 k61Var = new k61(context, cybVar);
        k61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        k61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = gyb.xi;
        izb.X(k61Var, i2, cybVar);
        izb.G(k61Var, i2, cybVar);
        k61Var.setTextSize(1, 14.0f);
        k61Var.setSingleLine(true);
        k61Var.setDisablePaddingsOffsetY(true);
        pd0 pd0Var = new pd0(24.0f, i, k61Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = pd0Var.b;
        if (i3 == 0) {
            str4 = ki6.M0(2131744509, null);
            lp2 a = g9b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (wlc.C(j)) {
            str4 = ki6.M0(2131744485, null);
            lp2 a2 = g9b.a(44, "fragment");
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(j));
                if (X1 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String r = wlc.r(X1);
                pd0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                pd0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            k61Var.P = new l61(str2, runnable2, cybVar);
        }
        k61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(k61Var, str);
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
        int i5 = gyb.Zh;
        cyb cybVar = this.a;
        paint.setColor(gyb.u0(i5, cybVar));
        paint2.setColor(gyb.u0(gyb.Yh, cybVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof otb) {
                        otb otbVar = (otb) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (otbVar.b != z6 || otbVar.c != z7) {
                            otbVar.b = z6;
                            otbVar.c = z7;
                            otbVar.invalidate();
                        }
                    } else if (childAt instanceof mtb) {
                        mtb mtbVar = (mtb) childAt;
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
                        if (mtbVar.b != z3 || mtbVar.c != z4) {
                            mtbVar.b = z3;
                            mtbVar.c = z4;
                            mtbVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (mtbVar.d != z5 || mtbVar.e != z7) {
                            mtbVar.d = z5;
                            mtbVar.e = z7;
                            mtbVar.invalidate();
                        }
                    } else if (childAt instanceof ntb) {
                        ntb ntbVar = (ntb) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (ntbVar.c != z2 || ntbVar.d != z7) {
                            ntbVar.c = z2;
                            ntbVar.d = z7;
                            ntbVar.invalidate();
                        }
                    }
                }
            }
        }
    }

    public final TableRow p(String str, final int i, final long j, Runnable runnable) {
        String str2;
        String str3;
        boolean z;
        Context context = getContext();
        cyb cybVar = this.a;
        final gd6 gd6Var = new gd6(context, cybVar);
        gd6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        int i2 = gyb.xi;
        izb.W(gd6Var, i2, cybVar);
        gd6Var.setLinkTextColor(gyb.u0(i2, cybVar));
        gd6Var.setTextSize(14);
        pd0 pd0Var = new pd0(24.0f, i, gd6Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = pd0Var.b;
        if (i3 == 0) {
            str3 = ki6.M0(2131744509, null);
            lp2 a = g9b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (wlc.C(j)) {
                str3 = ki6.M0(2131744485, null);
                lp2 a2 = g9b.a(44, "fragment");
                int M3 = bm.M(16.0f);
                int M4 = bm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = oj7.s1(i).X1(Long.valueOf(j));
                String r = wlc.r(X1);
                pd0Var.e(X1);
                str3 = r;
            } else {
                TLRPC.Chat M0 = oj7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                pd0Var.b(M0);
                str3 = str2;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str3));
        spannableStringBuilder.setSpan(pd0Var, 0, 1, 33);
        if (z) {
            gd6Var.setClickable(true);
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = gyb.u0(i2, cybVar);
        final om omVar = new om(bm.M(20.0f), gd6Var);
        omVar.k(Integer.valueOf(u0));
        omVar.J = bm.M(12.0f);
        omVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(gd6Var);
        this.r.add(omVar);
        gd6Var.addOnAttachStateChangeListener(new nq1(omVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(2131232317).mutate();
        izb.x(this, mutate, i2, cybVar, PorterDuff.Mode.SRC_IN);
        cnc cncVar = new cnc() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.ltb.a(java.lang.Object):void");
            }
        };
        cncVar.a(null);
        gd6Var.i(omVar);
        uv7.f(i).h(gd6Var, 2, cncVar);
        uv7.f(i).h(gd6Var, uv7.r5, cncVar);
        gd6Var.l(spannableStringBuilder, false);
        return m(gd6Var, str);
    }

    @Override
    public final void updateColors() {
        int i = gyb.Zh;
        cyb cybVar = this.a;
        this.e.setColor(gyb.u0(i, cybVar));
        this.d.setColor(gyb.u0(gyb.Yh, cybVar));
        try {
            if (this.n != null && this.r != null) {
                int u0 = gyb.u0(gyb.xi, cybVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    gd6 gd6Var = (gd6) this.n.get(i2);
                    if (gd6Var != null) {
                        gd6Var.setLinkTextColor(u0);
                        gd6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    om omVar = (om) this.r.get(i3);
                    if (omVar != null) {
                        omVar.k(Integer.valueOf(u0));
                    }
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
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
