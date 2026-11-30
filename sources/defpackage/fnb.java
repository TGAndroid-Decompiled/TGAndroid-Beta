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
public final class fnb extends TableLayout implements qrb {
    public final trb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public fnb(Context context, trb trbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, hl.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = trbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(fnb fnbVar) {
        return fnbVar.b;
    }

    public final dnb b(CharSequence charSequence) {
        nta ntaVar = new nta(getContext());
        int i = xrb.G6;
        trb trbVar = this.a;
        vsb.X(ntaVar, i, trbVar);
        vsb.G(ntaVar, xrb.Xc, trbVar);
        ntaVar.setTextSize(1, 14.0f);
        ntaVar.setText(bw3.m(charSequence, ntaVar.getPaint().getFontMetricsInt(), false, null, 0));
        lq7.i(ntaVar);
        ntaVar.setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        dnb dnbVar = new dnb(this, ntaVar, true);
        tableRow.addView(dnbVar, layoutParams);
        addView(tableRow);
        return dnbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        gm gmVar = new gm(getContext());
        vsb.X(gmVar, xrb.G6, this.a);
        gmVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        a77.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        gmVar.setText(a77.A5(bw3.m(spannableStringBuilder, gmVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, gmVar.getPaint().getFontMetricsInt(), false));
        lq7.i(gmVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new dnb(this, gmVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new enb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new cnb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        z41 z41Var = new z41(getContext());
        int i = xrb.G6;
        trb trbVar = this.a;
        vsb.X(z41Var, i, trbVar);
        z41Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bw3.m(charSequence, z41Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) a51.b(str2, runnable, trbVar, num));
        }
        z41Var.setText(spannableStringBuilder);
        lq7.i(z41Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new enb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new cnb(this, z41Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, enb[] enbVarArr, z41[] z41VarArr) {
        z41 z41Var = new z41(getContext());
        vsb.X(z41Var, xrb.G6, this.a);
        z41Var.setTextSize(1, 14.0f);
        z41Var.setText(bw3.m(charSequence, z41Var.getPaint().getFontMetricsInt(), false, null, 0));
        lq7.i(z41Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        enb enbVar = new enb(this, str);
        if (enbVarArr != null) {
            enbVarArr[0] = enbVar;
        }
        tableRow.addView(enbVar, layoutParams);
        tableRow.addView(new cnb(this, z41Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (z41VarArr != null) {
            z41VarArr[0] = z41Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, xd6.a0(null, null, 2131742333, xd6.D0().r0().format(new Date(j)), xd6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, ttc ttcVar) {
        Context context = getContext();
        trb trbVar = this.a;
        z41 z41Var = new z41(context, trbVar);
        z41Var.setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
        z41Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = xrb.Xc;
        vsb.X(z41Var, i, trbVar);
        vsb.G(z41Var, i, trbVar);
        z41Var.setTextSize(1, 14.0f);
        z41Var.setSingleLine(true);
        z41Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new wk(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        z41Var.setText(spannableStringBuilder);
        if (str2 != null) {
            z41Var.P = new a51(str2, ttcVar, trbVar);
        }
        return m(z41Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, u0b u0bVar, String str2, stc stcVar) {
        int i2;
        FrameLayout frameLayout = new FrameLayout(getContext());
        final v86 v86Var = new v86(getContext(), null);
        v86Var.setTypeface(hl.o1("fonts/rmono.ttf"));
        float f = i;
        v86Var.setTextSize(1, f);
        int i3 = xrb.j5;
        trb trbVar = this.a;
        vsb.X(v86Var, i3, trbVar);
        v86Var.setMaxLines(4);
        v86Var.setSingleLine(false);
        v86Var.setText(charSequence);
        v86Var.setDisablePaddingsOffsetY(true);
        v86Var.setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(10.66f), hl.M(9.33f));
        frameLayout.addView(v86Var, rwe.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            a51 a51Var = new a51(str2, stcVar, trbVar);
            final z41 z41Var = new z41(getContext(), trbVar);
            z41Var.setTextSize(1, f);
            z41Var.setPadding(0, hl.M(9.33f), 0, hl.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(a51Var, 0, spannableString.length(), 33);
            z41Var.setText(spannableString);
            if (u0bVar != null) {
                i2 = 34;
            } else {
                i2 = 0;
            }
            float f2 = i2 + 12.66f;
            ((FrameLayout.LayoutParams) v86Var.getLayoutParams()).rightMargin = hl.M(f2) + a51Var.a();
            frameLayout.addView(z41Var, rwe.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                @Override
                public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                    v86 v86Var2 = v86.this;
                    if (v86Var2.getLayout() != null && v86Var2.getLayout().getLineCount() > 0) {
                        int left = v86Var2.getLeft();
                        float lineRight = v86Var2.getLayout().getLineRight(0);
                        z41 z41Var2 = z41Var;
                        z41Var2.setTranslationX(Math.min(0.0f, ((lineRight + (v86Var2.getPaddingLeft() + left)) + hl.M(6.0f)) - z41Var2.getLeft()));
                    }
                }
            });
        }
        if (u0bVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232111);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = xrb.v6;
            vsb.s(imageView, i4, trbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new anb(charSequence, u0bVar, (byte) 0));
            c3f.a(imageView);
            hf0 f0 = xrb.f0(xrb.p1(0.1f, xrb.v0(i4, trbVar)), 7, -1);
            rsb K = vsb.K(0.1f, i4);
            imageView.setBackground(f0);
            vsb.j(imageView, f0, null, K, trbVar);
            frameLayout.addView(imageView, rwe.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, u0b u0bVar) {
        k(str, charSequence, i, u0bVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new enb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new cnb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        trb trbVar = this.a;
        z41 z41Var = new z41(context, trbVar);
        z41Var.setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
        z41Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = xrb.Fi;
        vsb.X(z41Var, i2, trbVar);
        vsb.G(z41Var, i2, trbVar);
        z41Var.setTextSize(1, 14.0f);
        z41Var.setSingleLine(true);
        z41Var.setDisablePaddingsOffsetY(true);
        gc0 gc0Var = new gc0(24.0f, i, z41Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = gc0Var.b;
        if (i3 == 0) {
            str4 = xd6.M0(2131744598, null);
            jn2 a = c3b.a(44, "anonymous");
            int M = hl.M(16.0f);
            int M2 = hl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (jfc.C(j)) {
            str4 = xd6.M0(2131744574, null);
            jn2 a2 = c3b.a(44, "fragment");
            int M3 = hl.M(16.0f);
            int M4 = hl.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j));
                if (X1 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String r = jfc.r(X1);
                gc0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                gc0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(gc0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new wk(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            z41Var.P = new a51(str2, runnable2, trbVar);
        }
        z41Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(z41Var, str);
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
        int i5 = xrb.hi;
        trb trbVar = this.a;
        paint.setColor(xrb.v0(i5, trbVar));
        paint2.setColor(xrb.v0(xrb.gi, trbVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof enb) {
                        enb enbVar = (enb) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (enbVar.b != z6 || enbVar.c != z7) {
                            enbVar.b = z6;
                            enbVar.c = z7;
                            enbVar.invalidate();
                        }
                    } else if (childAt instanceof cnb) {
                        cnb cnbVar = (cnb) childAt;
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
                        if (cnbVar.b != z3 || cnbVar.c != z4) {
                            cnbVar.b = z3;
                            cnbVar.c = z4;
                            cnbVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (cnbVar.d != z5 || cnbVar.e != z7) {
                            cnbVar.d = z5;
                            cnbVar.e = z7;
                            cnbVar.invalidate();
                        }
                    } else if (childAt instanceof dnb) {
                        dnb dnbVar = (dnb) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (dnbVar.c != z2 || dnbVar.d != z7) {
                            dnbVar.c = z2;
                            dnbVar.d = z7;
                            dnbVar.invalidate();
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
        trb trbVar = this.a;
        final t86 t86Var = new t86(context, trbVar);
        t86Var.setPadding(hl.M(12.66f), hl.M(9.33f), hl.M(12.66f), hl.M(9.33f));
        int i2 = xrb.Fi;
        vsb.W(t86Var, i2, trbVar);
        t86Var.setLinkTextColor(xrb.v0(i2, trbVar));
        t86Var.setTextSize(14);
        gc0 gc0Var = new gc0(24.0f, i, t86Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = gc0Var.b;
        if (i3 == 0) {
            str3 = xd6.M0(2131744598, null);
            jn2 a = c3b.a(44, "anonymous");
            int M = hl.M(16.0f);
            int M2 = hl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (jfc.C(j)) {
                str3 = xd6.M0(2131744574, null);
                jn2 a2 = c3b.a(44, "fragment");
                int M3 = hl.M(16.0f);
                int M4 = hl.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = ef7.s1(i).X1(Long.valueOf(j));
                String r = jfc.r(X1);
                gc0Var.e(X1);
                str3 = r;
            } else {
                TLRPC.Chat M0 = ef7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                gc0Var.b(M0);
                str3 = str2;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str3));
        spannableStringBuilder.setSpan(gc0Var, 0, 1, 33);
        if (z) {
            t86Var.setClickable(true);
            spannableStringBuilder.setSpan(new wk(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int v0 = xrb.v0(i2, trbVar);
        final ul ulVar = new ul(hl.M(20.0f), t86Var);
        ulVar.k(Integer.valueOf(v0));
        ulVar.J = hl.M(12.0f);
        ulVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(t86Var);
        this.r.add(ulVar);
        t86Var.addOnAttachStateChangeListener(new hp1(ulVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(2131232315).mutate();
        vsb.x(this, mutate, i2, trbVar, PorterDuff.Mode.SRC_IN);
        ngc ngcVar = new ngc() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.bnb.a(java.lang.Object):void");
            }
        };
        ngcVar.a(null);
        t86Var.i(ulVar);
        lq7.f(i).h(t86Var, 2, ngcVar);
        lq7.f(i).h(t86Var, lq7.p5, ngcVar);
        t86Var.l(spannableStringBuilder, false);
        return m(t86Var, str);
    }

    @Override
    public final void updateColors() {
        int i = xrb.hi;
        trb trbVar = this.a;
        this.e.setColor(xrb.v0(i, trbVar));
        this.d.setColor(xrb.v0(xrb.gi, trbVar));
        try {
            if (this.n != null && this.r != null) {
                int v0 = xrb.v0(xrb.Fi, trbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    t86 t86Var = (t86) this.n.get(i2);
                    if (t86Var != null) {
                        t86Var.setLinkTextColor(v0);
                        t86Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    ul ulVar = (ul) this.r.get(i3);
                    if (ulVar != null) {
                        ulVar.k(Integer.valueOf(v0));
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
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
