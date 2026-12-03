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
public final class dpb extends TableLayout implements otb {
    public final rtb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public dpb(Context context, rtb rtbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, ol.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = rtbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(dpb dpbVar) {
        return dpbVar.b;
    }

    public final bpb b(CharSequence charSequence) {
        kva kvaVar = new kva(getContext());
        int i = wtb.G6;
        rtb rtbVar = this.a;
        uub.X(kvaVar, i, rtbVar);
        uub.G(kvaVar, wtb.Xc, rtbVar);
        kvaVar.setTextSize(1, 14.0f);
        kvaVar.setText(sx3.m(charSequence, kvaVar.getPaint().getFontMetricsInt(), false, null, 0));
        ds7.i(kvaVar);
        kvaVar.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        bpb bpbVar = new bpb(this, kvaVar, true);
        tableRow.addView(bpbVar, layoutParams);
        addView(tableRow);
        return bpbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        nm nmVar = new nm(getContext());
        uub.X(nmVar, wtb.G6, this.a);
        nmVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        s87.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        nmVar.setText(s87.B5(sx3.m(spannableStringBuilder, nmVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, nmVar.getPaint().getFontMetricsInt(), false));
        ds7.i(nmVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new bpb(this, nmVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new cpb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new apb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        w51 w51Var = new w51(getContext());
        int i = wtb.G6;
        rtb rtbVar = this.a;
        uub.X(w51Var, i, rtbVar);
        w51Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sx3.m(charSequence, w51Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) x51.b(str2, runnable, rtbVar, num));
        }
        w51Var.setText(spannableStringBuilder);
        ds7.i(w51Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new cpb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new apb(this, w51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, cpb[] cpbVarArr, w51[] w51VarArr) {
        w51 w51Var = new w51(getContext());
        uub.X(w51Var, wtb.G6, this.a);
        w51Var.setTextSize(1, 14.0f);
        w51Var.setText(sx3.m(charSequence, w51Var.getPaint().getFontMetricsInt(), false, null, 0));
        ds7.i(w51Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        cpb cpbVar = new cpb(this, str);
        if (cpbVarArr != null) {
            cpbVarArr[0] = cpbVar;
        }
        tableRow.addView(cpbVar, layoutParams);
        tableRow.addView(new apb(this, w51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (w51VarArr != null) {
            w51VarArr[0] = w51Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, of6.a0(null, null, 2131742327, of6.D0().r0().format(new Date(j)), of6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, rvc rvcVar) {
        Context context = getContext();
        rtb rtbVar = this.a;
        w51 w51Var = new w51(context, rtbVar);
        w51Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        w51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = wtb.Xc;
        uub.X(w51Var, i, rtbVar);
        uub.G(w51Var, i, rtbVar);
        w51Var.setTextSize(1, 14.0f);
        w51Var.setSingleLine(true);
        w51Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new dl(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        w51Var.setText(spannableStringBuilder);
        if (str2 != null) {
            w51Var.P = new x51(str2, rvcVar, rtbVar);
        }
        return m(w51Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, o2b o2bVar, String str2, qvc qvcVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        final ma6 ma6Var = new ma6(getContext(), null);
        ma6Var.setTypeface(ol.o1("fonts/rmono.ttf"));
        float f = i;
        ma6Var.setTextSize(1, f);
        int i2 = wtb.j5;
        rtb rtbVar = this.a;
        uub.X(ma6Var, i2, rtbVar);
        ma6Var.setMaxLines(4);
        int i3 = 0;
        ma6Var.setSingleLine(false);
        ma6Var.setText(charSequence);
        ma6Var.setDisablePaddingsOffsetY(true);
        ma6Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(10.66f), ol.M(9.33f));
        frameLayout.addView(ma6Var, sye.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            x51 x51Var = new x51(str2, qvcVar, rtbVar);
            final w51 w51Var = new w51(getContext(), rtbVar);
            w51Var.setTextSize(1, f);
            w51Var.setPadding(0, ol.M(9.33f), 0, ol.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(x51Var, 0, spannableString.length(), 33);
            w51Var.setText(spannableString);
            if (o2bVar != null) {
                i3 = 34;
            }
            float f2 = i3 + 12.66f;
            ((FrameLayout.LayoutParams) ma6Var.getLayoutParams()).rightMargin = ol.M(f2) + x51Var.a();
            frameLayout.addView(w51Var, sye.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                @Override
                public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                    ma6 ma6Var2 = ma6.this;
                    if (ma6Var2.getLayout() != null && ma6Var2.getLayout().getLineCount() > 0) {
                        int left = ma6Var2.getLeft();
                        float lineRight = ma6Var2.getLayout().getLineRight(0);
                        w51 w51Var2 = w51Var;
                        w51Var2.setTranslationX(Math.min(0.0f, ((lineRight + (ma6Var2.getPaddingLeft() + left)) + ol.M(6.0f)) - w51Var2.getLeft()));
                    }
                }
            });
        }
        if (o2bVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232111);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = wtb.v6;
            uub.s(imageView, i4, rtbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new znb(charSequence, o2bVar, (byte) 1));
            d5f.a(imageView);
            eg0 f0 = wtb.f0(wtb.p1(0.1f, wtb.v0(i4, rtbVar)), 7, -1);
            qub K = uub.K(0.1f, i4);
            imageView.setBackground(f0);
            uub.j(imageView, f0, null, K, rtbVar);
            frameLayout.addView(imageView, sye.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, o2b o2bVar) {
        k(str, charSequence, i, o2bVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new cpb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new apb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        rtb rtbVar = this.a;
        w51 w51Var = new w51(context, rtbVar);
        w51Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        w51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = wtb.Fi;
        uub.X(w51Var, i2, rtbVar);
        uub.G(w51Var, i2, rtbVar);
        w51Var.setTextSize(1, 14.0f);
        w51Var.setSingleLine(true);
        w51Var.setDisablePaddingsOffsetY(true);
        dd0 dd0Var = new dd0(24.0f, i, w51Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = dd0Var.b;
        if (i3 == 0) {
            str4 = of6.M0(2131744592, null);
            po2 a = z4b.a(44, "anonymous");
            int M = ol.M(16.0f);
            int M2 = ol.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (lhc.C(j)) {
            str4 = of6.M0(2131744568, null);
            po2 a2 = z4b.a(44, "fragment");
            int M3 = ol.M(16.0f);
            int M4 = ol.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j));
                if (X1 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String r = lhc.r(X1);
                dd0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                dd0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(dd0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new dl(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            w51Var.P = new x51(str2, runnable2, rtbVar);
        }
        w51Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(w51Var, str);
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
        int i5 = wtb.hi;
        rtb rtbVar = this.a;
        paint.setColor(wtb.v0(i5, rtbVar));
        paint2.setColor(wtb.v0(wtb.gi, rtbVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof cpb) {
                        cpb cpbVar = (cpb) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (cpbVar.b != z6 || cpbVar.c != z7) {
                            cpbVar.b = z6;
                            cpbVar.c = z7;
                            cpbVar.invalidate();
                        }
                    } else if (childAt instanceof apb) {
                        apb apbVar = (apb) childAt;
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
                        if (apbVar.b != z3 || apbVar.c != z4) {
                            apbVar.b = z3;
                            apbVar.c = z4;
                            apbVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (apbVar.d != z5 || apbVar.e != z7) {
                            apbVar.d = z5;
                            apbVar.e = z7;
                            apbVar.invalidate();
                        }
                    } else if (childAt instanceof bpb) {
                        bpb bpbVar = (bpb) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (bpbVar.c != z2 || bpbVar.d != z7) {
                            bpbVar.c = z2;
                            bpbVar.d = z7;
                            bpbVar.invalidate();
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
        rtb rtbVar = this.a;
        final ka6 ka6Var = new ka6(context, rtbVar);
        ka6Var.setPadding(ol.M(12.66f), ol.M(9.33f), ol.M(12.66f), ol.M(9.33f));
        int i2 = wtb.Fi;
        uub.W(ka6Var, i2, rtbVar);
        ka6Var.setLinkTextColor(wtb.v0(i2, rtbVar));
        ka6Var.setTextSize(14);
        dd0 dd0Var = new dd0(24.0f, i, ka6Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = dd0Var.b;
        if (i3 == 0) {
            str3 = of6.M0(2131744592, null);
            po2 a = z4b.a(44, "anonymous");
            int M = ol.M(16.0f);
            int M2 = ol.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (lhc.C(j)) {
                str3 = of6.M0(2131744568, null);
                po2 a2 = z4b.a(44, "fragment");
                int M3 = ol.M(16.0f);
                int M4 = ol.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j));
                String r = lhc.r(X1);
                dd0Var.e(X1);
                str3 = r;
            } else {
                TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                dd0Var.b(M0);
                str3 = str2;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str3));
        spannableStringBuilder.setSpan(dd0Var, 0, 1, 33);
        if (z) {
            ka6Var.setClickable(true);
            spannableStringBuilder.setSpan(new dl(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int v0 = wtb.v0(i2, rtbVar);
        final bm bmVar = new bm(ol.M(20.0f), ka6Var);
        bmVar.k(Integer.valueOf(v0));
        bmVar.J = ol.M(12.0f);
        bmVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(ka6Var);
        this.r.add(bmVar);
        ka6Var.addOnAttachStateChangeListener(new gq1(bmVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(2131232315).mutate();
        uub.x(this, mutate, i2, rtbVar, PorterDuff.Mode.SRC_IN);
        pic picVar = new pic() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.zob.a(java.lang.Object):void");
            }
        };
        picVar.a(null);
        ka6Var.i(bmVar);
        ds7.f(i).h(ka6Var, 2, picVar);
        ds7.f(i).h(ka6Var, ds7.p5, picVar);
        ka6Var.l(spannableStringBuilder, false);
        return m(ka6Var, str);
    }

    @Override
    public final void updateColors() {
        int i = wtb.hi;
        rtb rtbVar = this.a;
        this.e.setColor(wtb.v0(i, rtbVar));
        this.d.setColor(wtb.v0(wtb.gi, rtbVar));
        try {
            if (this.n != null && this.r != null) {
                int v0 = wtb.v0(wtb.Fi, rtbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    ka6 ka6Var = (ka6) this.n.get(i2);
                    if (ka6Var != null) {
                        ka6Var.setLinkTextColor(v0);
                        ka6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    bm bmVar = (bm) this.r.get(i3);
                    if (bmVar != null) {
                        bmVar.k(Integer.valueOf(v0));
                    }
                }
            }
        } catch (Exception e) {
            ue4.g(e, true);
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
