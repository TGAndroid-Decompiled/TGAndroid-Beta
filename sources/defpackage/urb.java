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
public final class urb extends TableLayout implements fwb {
    public final iwb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public urb(Context context, iwb iwbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, bm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = iwbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(urb urbVar) {
        return urbVar.b;
    }

    public final srb b(CharSequence charSequence) {
        dya dyaVar = new dya(getContext());
        int i = nwb.G6;
        iwb iwbVar = this.a;
        lxb.X(dyaVar, i, iwbVar);
        lxb.G(dyaVar, nwb.Xc, iwbVar);
        dyaVar.setTextSize(1, 14.0f);
        dyaVar.setText(dy3.m(charSequence, dyaVar.getPaint().getFontMetricsInt(), false, null, 0));
        dv7.i(dyaVar);
        dyaVar.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        srb srbVar = new srb(this, dyaVar, true);
        tableRow.addView(srbVar, layoutParams);
        addView(tableRow);
        return srbVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        an anVar = new an(getContext());
        lxb.X(anVar, nwb.G6, this.a);
        anVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        pa7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        anVar.setText(pa7.C5(dy3.m(spannableStringBuilder, anVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, anVar.getPaint().getFontMetricsInt(), false));
        dv7.i(anVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new srb(this, anVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new trb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new rrb(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        h61 h61Var = new h61(getContext());
        int i = nwb.G6;
        iwb iwbVar = this.a;
        lxb.X(h61Var, i, iwbVar);
        h61Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(dy3.m(charSequence, h61Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) i61.b(str2, runnable, iwbVar, num));
        }
        h61Var.setText(spannableStringBuilder);
        dv7.i(h61Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new trb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new rrb(this, h61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, trb[] trbVarArr, h61[] h61VarArr) {
        h61 h61Var = new h61(getContext());
        lxb.X(h61Var, nwb.G6, this.a);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setText(dy3.m(charSequence, h61Var.getPaint().getFontMetricsInt(), false, null, 0));
        dv7.i(h61Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        trb trbVar = new trb(this, str);
        if (trbVarArr != null) {
            trbVarArr[0] = trbVar;
        }
        tableRow.addView(trbVar, layoutParams);
        tableRow.addView(new rrb(this, h61Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (h61VarArr != null) {
            h61VarArr[0] = h61Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, kh6.a0(null, null, 2131742274, kh6.D0().r0().format(new Date(j)), kh6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, iyc iycVar) {
        Context context = getContext();
        iwb iwbVar = this.a;
        h61 h61Var = new h61(context, iwbVar);
        h61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        h61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = nwb.Xc;
        lxb.X(h61Var, i, iwbVar);
        lxb.G(h61Var, i, iwbVar);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setSingleLine(true);
        h61Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new ql(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        h61Var.setText(spannableStringBuilder);
        if (str2 != null) {
            h61Var.P = new i61(str2, iycVar, iwbVar);
        }
        return m(h61Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, fqa fqaVar, String str2, hyc hycVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        ic6 ic6Var = new ic6(getContext(), null);
        ic6Var.setTypeface(bm.q1("fonts/rmono.ttf"));
        float f = i;
        ic6Var.setTextSize(1, f);
        int i2 = nwb.j5;
        iwb iwbVar = this.a;
        lxb.X(ic6Var, i2, iwbVar);
        ic6Var.setMaxLines(4);
        int i3 = 0;
        ic6Var.setSingleLine(false);
        ic6Var.setText(charSequence);
        ic6Var.setDisablePaddingsOffsetY(true);
        ic6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(10.66f), bm.M(9.33f));
        frameLayout.addView(ic6Var, k1f.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            i61 i61Var = new i61(str2, hycVar, iwbVar);
            h61 h61Var = new h61(getContext(), iwbVar);
            h61Var.setTextSize(1, f);
            h61Var.setPadding(0, bm.M(9.33f), 0, bm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(i61Var, 0, spannableString.length(), 33);
            h61Var.setText(spannableString);
            if (fqaVar != null) {
                i3 = 34;
            }
            float f2 = i3 + 12.66f;
            ((FrameLayout.LayoutParams) ic6Var.getLayoutParams()).rightMargin = bm.M(f2) + i61Var.a();
            frameLayout.addView(h61Var, k1f.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new s0b(ic6Var, h61Var, (byte) 1));
        }
        if (fqaVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232113);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = nwb.v6;
            lxb.s(imageView, i4, iwbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new ahb(charSequence, fqaVar, (byte) 4));
            w7f.a(imageView);
            pg0 f0 = nwb.f0(nwb.r1(0.1f, nwb.w0(i4, iwbVar)), 7, -1);
            hxb K = lxb.K(0.1f, i4);
            imageView.setBackground(f0);
            lxb.j(imageView, f0, null, K, iwbVar);
            frameLayout.addView(imageView, k1f.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, fqa fqaVar) {
        k(str, charSequence, i, fqaVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new trb(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new rrb(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        iwb iwbVar = this.a;
        h61 h61Var = new h61(context, iwbVar);
        h61Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        h61Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = nwb.Di;
        lxb.X(h61Var, i2, iwbVar);
        lxb.G(h61Var, i2, iwbVar);
        h61Var.setTextSize(1, 14.0f);
        h61Var.setSingleLine(true);
        h61Var.setDisablePaddingsOffsetY(true);
        od0 od0Var = new od0(24.0f, i, h61Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = od0Var.b;
        if (i3 == 0) {
            str4 = kh6.M0(2131744539, null);
            zo2 a = s7b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (bkc.C(j)) {
            str4 = kh6.M0(2131744515, null);
            zo2 a2 = s7b.a(44, "fragment");
            int M3 = bm.M(16.0f);
            int M4 = bm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
                if (X1 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String r = bkc.r(X1);
                od0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                od0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(od0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            h61Var.P = new i61(str2, runnable2, iwbVar);
        }
        h61Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(h61Var, str);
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
        int i5 = nwb.fi;
        iwb iwbVar = this.a;
        paint.setColor(nwb.w0(i5, iwbVar));
        paint2.setColor(nwb.w0(nwb.ei, iwbVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof trb) {
                        trb trbVar = (trb) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (trbVar.b != z6 || trbVar.c != z7) {
                            trbVar.b = z6;
                            trbVar.c = z7;
                            trbVar.invalidate();
                        }
                    } else if (childAt instanceof rrb) {
                        rrb rrbVar = (rrb) childAt;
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
                        if (rrbVar.b != z3 || rrbVar.c != z4) {
                            rrbVar.b = z3;
                            rrbVar.c = z4;
                            rrbVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (rrbVar.d != z5 || rrbVar.e != z7) {
                            rrbVar.d = z5;
                            rrbVar.e = z7;
                            rrbVar.invalidate();
                        }
                    } else if (childAt instanceof srb) {
                        srb srbVar = (srb) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (srbVar.c != z2 || srbVar.d != z7) {
                            srbVar.c = z2;
                            srbVar.d = z7;
                            srbVar.invalidate();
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
        iwb iwbVar = this.a;
        final gc6 gc6Var = new gc6(context, iwbVar);
        gc6Var.setPadding(bm.M(12.66f), bm.M(9.33f), bm.M(12.66f), bm.M(9.33f));
        int i2 = nwb.Di;
        lxb.W(gc6Var, i2, iwbVar);
        gc6Var.setLinkTextColor(nwb.w0(i2, iwbVar));
        gc6Var.setTextSize(14);
        od0 od0Var = new od0(24.0f, i, gc6Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = od0Var.b;
        if (i3 == 0) {
            str3 = kh6.M0(2131744539, null);
            zo2 a = s7b.a(44, "anonymous");
            int M = bm.M(16.0f);
            int M2 = bm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (bkc.C(j)) {
                str3 = kh6.M0(2131744515, null);
                zo2 a2 = s7b.a(44, "fragment");
                int M3 = bm.M(16.0f);
                int M4 = bm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = xi7.s1(i).X1(Long.valueOf(j));
                String r = bkc.r(X1);
                od0Var.e(X1);
                str3 = r;
            } else {
                TLRPC.Chat M0 = xi7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                od0Var.b(M0);
                str3 = str2;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str3));
        spannableStringBuilder.setSpan(od0Var, 0, 1, 33);
        if (z) {
            gc6Var.setClickable(true);
            spannableStringBuilder.setSpan(new ql(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int w0 = nwb.w0(i2, iwbVar);
        final om omVar = new om(bm.M(20.0f), gc6Var);
        omVar.k(Integer.valueOf(w0));
        omVar.J = bm.M(12.0f);
        omVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(gc6Var);
        this.r.add(omVar);
        gc6Var.addOnAttachStateChangeListener(new rq1(omVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(2131232317).mutate();
        lxb.x(this, mutate, i2, iwbVar, PorterDuff.Mode.SRC_IN);
        glc glcVar = new glc() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.qrb.a(java.lang.Object):void");
            }
        };
        glcVar.a(null);
        gc6Var.i(omVar);
        dv7.f(i).h(gc6Var, 2, glcVar);
        dv7.f(i).h(gc6Var, dv7.r5, glcVar);
        gc6Var.l(spannableStringBuilder, false);
        return m(gc6Var, str);
    }

    @Override
    public final void updateColors() {
        int i = nwb.fi;
        iwb iwbVar = this.a;
        this.e.setColor(nwb.w0(i, iwbVar));
        this.d.setColor(nwb.w0(nwb.ei, iwbVar));
        try {
            if (this.n != null && this.r != null) {
                int w0 = nwb.w0(nwb.Di, iwbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    gc6 gc6Var = (gc6) this.n.get(i2);
                    if (gc6Var != null) {
                        gc6Var.setLinkTextColor(w0);
                        gc6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    om omVar = (om) this.r.get(i3);
                    if (omVar != null) {
                        omVar.k(Integer.valueOf(w0));
                    }
                }
            }
        } catch (Exception e) {
            mf4.g(e, true);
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
