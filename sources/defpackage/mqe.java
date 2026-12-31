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
public final class mqe extends TableLayout implements tue {
    public final wue a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public float n;
    public ArrayList r;
    public ArrayList s;

    public mqe(Context context, wue wueVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, pm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = wueVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(mqe mqeVar) {
        return mqeVar.b;
    }

    public final kqe b(CharSequence charSequence) {
        ysa ysaVar = new ysa(getContext());
        int i = ave.A6;
        wue wueVar = this.a;
        bwe.X(ysaVar, i, wueVar);
        bwe.G(ysaVar, ave.Rc, wueVar);
        ysaVar.setTextSize(1, 14.0f);
        ysaVar.setText(wx3.m(charSequence, ysaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ws7.i(ysaVar);
        ysaVar.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        kqe kqeVar = new kqe(this, ysaVar, true);
        tableRow.addView(kqeVar, layoutParams);
        addView(tableRow);
        return kqeVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        on onVar = new on(getContext());
        bwe.X(onVar, ave.A6, this.a);
        onVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        z77.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        onVar.setText(z77.Q5(wx3.m(spannableStringBuilder, onVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, onVar.getPaint().getFontMetricsInt(), false));
        ws7.i(onVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new kqe(this, onVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new lqe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new jqe(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        g61 g61Var = new g61(getContext());
        int i = ave.A6;
        wue wueVar = this.a;
        bwe.X(g61Var, i, wueVar);
        g61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(wx3.m(charSequence, g61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) h61.b(str2, runnable, wueVar, num));
        }
        g61Var.setText(spannableStringBuilder);
        ws7.i(g61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new lqe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new jqe(this, g61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, lqe[] lqeVarArr, g61[] g61VarArr) {
        g61 g61Var = new g61(getContext());
        bwe.X(g61Var, ave.A6, this.a);
        g61Var.setTextSize(1, 14.0f);
        g61Var.setText(wx3.m(charSequence, g61Var.getPaint().getFontMetricsInt(), false, null, 0));
        ws7.i(g61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        lqe lqeVar = new lqe(this, str);
        if (lqeVarArr != null) {
            lqeVarArr[0] = lqeVar;
        }
        tableRow.addView(lqeVar, layoutParams);
        tableRow.addView(new jqe(this, g61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (g61VarArr != null) {
            g61VarArr[0] = g61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, rf6.a0(null, null, 2131742092, rf6.D0().r0().format(new Date(j)), rf6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, tyf tyfVar) {
        Context context = getContext();
        wue wueVar = this.a;
        g61 g61Var = new g61(context, wueVar);
        g61Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        g61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = ave.Rc;
        bwe.X(g61Var, i, wueVar);
        bwe.G(g61Var, i, wueVar);
        g61Var.setTextSize(1, 14.0f);
        g61Var.setSingleLine(true);
        g61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new em(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        g61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            g61Var.S = new h61(str2, tyfVar, wueVar);
        }
        return m(g61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, jua juaVar, String str2, syf syfVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        aa6 aa6Var = new aa6(getContext(), null);
        aa6Var.setTypeface(pm.r1("fonts/rmono.ttf"));
        float f = i;
        aa6Var.setTextSize(1, f);
        int i2 = ave.d5;
        wue wueVar = this.a;
        bwe.X(aa6Var, i2, wueVar);
        aa6Var.setMaxLines(4);
        int i3 = 0;
        aa6Var.setSingleLine(false);
        aa6Var.setText(charSequence);
        aa6Var.setDisablePaddingsOffsetY(true);
        aa6Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(10.66f), pm.M(9.33f));
        frameLayout.addView(aa6Var, g2i.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            h61 h61Var = new h61(str2, syfVar, wueVar);
            g61 g61Var = new g61(getContext(), wueVar);
            g61Var.setTextSize(1, f);
            g61Var.setPadding(0, pm.M(9.33f), 0, pm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(h61Var, 0, spannableString.length(), 33);
            g61Var.setText(spannableString);
            if (juaVar != null) {
                i3 = 34;
            }
            float f2 = i3 + 12.66f;
            ((FrameLayout.LayoutParams) aa6Var.getLayoutParams()).rightMargin = pm.M(f2) + h61Var.a();
            frameLayout.addView(g61Var, g2i.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new rva(aa6Var, g61Var, (byte) 1));
        }
        if (juaVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232118);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = ave.p6;
            bwe.s(imageView, i4, wueVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new kpe(charSequence, juaVar, (byte) 1));
            u8i.a(imageView);
            rq9 d0 = ave.d0(ave.q1(0.1f, ave.u0(i4, wueVar)), 7, -1);
            xve K = bwe.K(0.1f, i4);
            imageView.setBackground(d0);
            bwe.j(imageView, d0, null, K, wueVar);
            frameLayout.addView(imageView, g2i.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, jua juaVar) {
        k(str, charSequence, i, juaVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new lqe(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new jqe(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        wue wueVar = this.a;
        g61 g61Var = new g61(context, wueVar);
        g61Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        g61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = ave.xi;
        bwe.X(g61Var, i2, wueVar);
        bwe.G(g61Var, i2, wueVar);
        g61Var.setTextSize(1, 14.0f);
        g61Var.setSingleLine(true);
        g61Var.setDisablePaddingsOffsetY(true);
        ae0 ae0Var = new ae0(24.0f, i, g61Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = ae0Var.b;
        if (i3 == 0) {
            str4 = rf6.M0(2131744367, null);
            in2 a = h2b.a(44, "anonymous");
            int M = pm.M(16.0f);
            int M2 = pm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z2 = false;
            z3 = false;
        } else if (iif.C(j)) {
            str4 = rf6.M0(2131744343, null);
            in2 a2 = h2b.a(44, "fragment");
            int M3 = pm.M(16.0f);
            int M4 = pm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.e0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
                if (b2 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String r = iif.r(b2);
                ae0Var.e(b2);
                str4 = r;
            } else {
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = O0.title;
                    z = false;
                }
                ae0Var.b(O0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new em(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            g61Var.S = new h61(str2, runnable2, wueVar);
        }
        g61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(g61Var, str);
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
        int i5 = ave.Zh;
        wue wueVar = this.a;
        paint.setColor(ave.u0(i5, wueVar));
        paint2.setColor(ave.u0(ave.Yh, wueVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof lqe) {
                        lqe lqeVar = (lqe) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (lqeVar.b != z6 || lqeVar.c != z7) {
                            lqeVar.b = z6;
                            lqeVar.c = z7;
                            lqeVar.invalidate();
                        }
                    } else if (childAt instanceof jqe) {
                        jqe jqeVar = (jqe) childAt;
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
                        if (jqeVar.b != z3 || jqeVar.c != z4) {
                            jqeVar.b = z3;
                            jqeVar.c = z4;
                            jqeVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (jqeVar.d != z5 || jqeVar.e != z7) {
                            jqeVar.d = z5;
                            jqeVar.e = z7;
                            jqeVar.invalidate();
                        }
                    } else if (childAt instanceof kqe) {
                        kqe kqeVar = (kqe) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (kqeVar.c != z2 || kqeVar.d != z7) {
                            kqeVar.c = z2;
                            kqeVar.d = z7;
                            kqeVar.invalidate();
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
                if (view instanceof lqe) {
                    lqe lqeVar = (lqe) view;
                    int i4 = lqe.d;
                    float f = 0.0f;
                    for (String str : lqeVar.getText().toString().split("\\s+")) {
                        f = Math.max(f, lqeVar.getPaint().measureText(str));
                    }
                    int max = Math.max(size, lqeVar.getPaddingRight() + lqeVar.getPaddingLeft() + ((int) Math.ceil(f)));
                    if (lqeVar.getMaxWidth() != max) {
                        lqeVar.setMaxWidth(max);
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
        wue wueVar = this.a;
        final y96 y96Var = new y96(context, wueVar);
        y96Var.setPadding(pm.M(12.66f), pm.M(9.33f), pm.M(12.66f), pm.M(9.33f));
        int i2 = ave.xi;
        bwe.W(y96Var, i2, wueVar);
        y96Var.setLinkTextColor(ave.u0(i2, wueVar));
        y96Var.setTextSize(14);
        ae0 ae0Var = new ae0(24.0f, i, y96Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = ae0Var.b;
        if (i3 == 0) {
            str3 = rf6.M0(2131744367, null);
            in2 a = h2b.a(44, "anonymous");
            int M = pm.M(16.0f);
            int M2 = pm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.e0(a);
            z = false;
        } else {
            if (iif.C(j)) {
                str3 = rf6.M0(2131744343, null);
                in2 a2 = h2b.a(44, "fragment");
                int M3 = pm.M(16.0f);
                int M4 = pm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.e0(a2);
            } else if (j >= 0) {
                s8d b2 = gg7.w1(i).b2(Long.valueOf(j));
                String r = iif.r(b2);
                ae0Var.e(b2);
                str3 = r;
            } else {
                iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
                if (O0 == null) {
                    str2 = "";
                } else {
                    str2 = O0.title;
                }
                ae0Var.b(O0);
                str3 = str2;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str3));
        spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
        if (z) {
            y96Var.setClickable(true);
            spannableStringBuilder.setSpan(new em(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = ave.u0(i2, wueVar);
        final cn cnVar = new cn(pm.M(20.0f), y96Var);
        cnVar.k(Integer.valueOf(u0));
        cnVar.M = pm.M(12.0f);
        cnVar.N = 0;
        if (this.r == null) {
            this.r = new ArrayList();
            this.s = new ArrayList();
        }
        this.r.add(y96Var);
        this.s.add(cnVar);
        y96Var.addOnAttachStateChangeListener(new bq1(cnVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(2131232322).mutate();
        bwe.x(this, mutate, i2, wueVar, PorterDuff.Mode.SRC_IN);
        yjf yjfVar = new yjf() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.iqe.a(java.lang.Object):void");
            }
        };
        yjfVar.a(null);
        y96Var.i(cnVar);
        ws7.f(i).h(y96Var, 2, yjfVar);
        ws7.f(i).h(y96Var, ws7.v5, yjfVar);
        y96Var.l(spannableStringBuilder, false);
        return m(y96Var, str);
    }

    @Override
    public final void updateColors() {
        int i = ave.Zh;
        wue wueVar = this.a;
        this.e.setColor(ave.u0(i, wueVar));
        this.d.setColor(ave.u0(ave.Yh, wueVar));
        try {
            if (this.r != null && this.s != null) {
                int u0 = ave.u0(ave.xi, wueVar);
                for (int i2 = 0; i2 < this.r.size(); i2++) {
                    y96 y96Var = (y96) this.r.get(i2);
                    if (y96Var != null) {
                        y96Var.setLinkTextColor(u0);
                        y96Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.s.size(); i3++) {
                    cn cnVar = (cn) this.s.get(i3);
                    if (cnVar != null) {
                        cnVar.k(Integer.valueOf(u0));
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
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
