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
public final class lob extends TableLayout implements xsb {
    public final atb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public lob(Context context, atb atbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, gl.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = atbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(lob lobVar) {
        return lobVar.b;
    }

    public final job b(CharSequence charSequence) {
        sua suaVar = new sua(getContext());
        int i = etb.G6;
        atb atbVar = this.a;
        cub.X(suaVar, i, atbVar);
        cub.G(suaVar, etb.Xc, atbVar);
        suaVar.setTextSize(1, 14.0f);
        suaVar.setText(yw3.m(charSequence, suaVar.getPaint().getFontMetricsInt(), false, null, 0));
        or7.i(suaVar);
        suaVar.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        job jobVar = new job(this, suaVar, true);
        tableRow.addView(jobVar, layoutParams);
        addView(tableRow);
        return jobVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        fm fmVar = new fm(getContext());
        cub.X(fmVar, etb.G6, this.a);
        fmVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        z77.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        fmVar.setText(z77.A5(yw3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, fmVar.getPaint().getFontMetricsInt(), false));
        or7.i(fmVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new job(this, fmVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new kob(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new iob(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        k51 k51Var = new k51(getContext());
        int i = etb.G6;
        atb atbVar = this.a;
        cub.X(k51Var, i, atbVar);
        k51Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yw3.m(charSequence, k51Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) l51.b(str2, runnable, atbVar, num));
        }
        k51Var.setText(spannableStringBuilder);
        or7.i(k51Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new kob(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new iob(this, k51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, kob[] kobVarArr, k51[] k51VarArr) {
        k51 k51Var = new k51(getContext());
        cub.X(k51Var, etb.G6, this.a);
        k51Var.setTextSize(1, 14.0f);
        k51Var.setText(yw3.m(charSequence, k51Var.getPaint().getFontMetricsInt(), false, null, 0));
        or7.i(k51Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        kob kobVar = new kob(this, str);
        if (kobVarArr != null) {
            kobVarArr[0] = kobVar;
        }
        tableRow.addView(kobVar, layoutParams);
        tableRow.addView(new iob(this, k51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (k51VarArr != null) {
            k51VarArr[0] = k51Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, ue6.a0(null, null, 2131742328, ue6.D0().r0().format(new Date(j)), ue6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, xuc xucVar) {
        Context context = getContext();
        atb atbVar = this.a;
        k51 k51Var = new k51(context, atbVar);
        k51Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        k51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = etb.Xc;
        cub.X(k51Var, i, atbVar);
        cub.G(k51Var, i, atbVar);
        k51Var.setTextSize(1, 14.0f);
        k51Var.setSingleLine(true);
        k51Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new vk(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        k51Var.setText(spannableStringBuilder);
        if (str2 != null) {
            k51Var.P = new l51(str2, xucVar, atbVar);
        }
        return m(k51Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, w1b w1bVar, String str2, wuc wucVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        final t96 t96Var = new t96(getContext(), null);
        t96Var.setTypeface(gl.o1("fonts/rmono.ttf"));
        float f = i;
        t96Var.setTextSize(1, f);
        int i2 = etb.j5;
        atb atbVar = this.a;
        cub.X(t96Var, i2, atbVar);
        t96Var.setMaxLines(4);
        int i3 = 0;
        t96Var.setSingleLine(false);
        t96Var.setText(charSequence);
        t96Var.setDisablePaddingsOffsetY(true);
        t96Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(10.66f), gl.M(9.33f));
        frameLayout.addView(t96Var, vxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            l51 l51Var = new l51(str2, wucVar, atbVar);
            final k51 k51Var = new k51(getContext(), atbVar);
            k51Var.setTextSize(1, f);
            k51Var.setPadding(0, gl.M(9.33f), 0, gl.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(l51Var, 0, spannableString.length(), 33);
            k51Var.setText(spannableString);
            if (w1bVar != null) {
                i3 = 34;
            }
            float f2 = i3 + 12.66f;
            ((FrameLayout.LayoutParams) t96Var.getLayoutParams()).rightMargin = gl.M(f2) + l51Var.a();
            frameLayout.addView(k51Var, vxe.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() {
                @Override
                public final void onLayoutChange(View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
                    t96 t96Var2 = t96.this;
                    if (t96Var2.getLayout() != null && t96Var2.getLayout().getLineCount() > 0) {
                        int left = t96Var2.getLeft();
                        float lineRight = t96Var2.getLayout().getLineRight(0);
                        k51 k51Var2 = k51Var;
                        k51Var2.setTranslationX(Math.min(0.0f, ((lineRight + (t96Var2.getPaddingLeft() + left)) + gl.M(6.0f)) - k51Var2.getLeft()));
                    }
                }
            });
        }
        if (w1bVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232111);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = etb.v6;
            cub.s(imageView, i4, atbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new hnb(charSequence, w1bVar, (byte) 1));
            g4f.a(imageView);
            rf0 f0 = etb.f0(etb.p1(0.1f, etb.v0(i4, atbVar)), 7, -1);
            ytb K = cub.K(0.1f, i4);
            imageView.setBackground(f0);
            cub.j(imageView, f0, null, K, atbVar);
            frameLayout.addView(imageView, vxe.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, w1b w1bVar) {
        k(str, charSequence, i, w1bVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new kob(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new iob(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        atb atbVar = this.a;
        k51 k51Var = new k51(context, atbVar);
        k51Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        k51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = etb.Fi;
        cub.X(k51Var, i2, atbVar);
        cub.G(k51Var, i2, atbVar);
        k51Var.setTextSize(1, 14.0f);
        k51Var.setSingleLine(true);
        k51Var.setDisablePaddingsOffsetY(true);
        qc0 qc0Var = new qc0(24.0f, i, k51Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = qc0Var.b;
        if (i3 == 0) {
            str4 = ue6.M0(2131744593, null);
            co2 a = h4b.a(44, "anonymous");
            int M = gl.M(16.0f);
            int M2 = gl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (rgc.C(j)) {
            str4 = ue6.M0(2131744569, null);
            co2 a2 = h4b.a(44, "fragment");
            int M3 = gl.M(16.0f);
            int M4 = gl.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.g0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
                if (X1 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String r = rgc.r(X1);
                qc0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                qc0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(qc0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new vk(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            k51Var.P = new l51(str2, runnable2, atbVar);
        }
        k51Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(k51Var, str);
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
        int i5 = etb.hi;
        atb atbVar = this.a;
        paint.setColor(etb.v0(i5, atbVar));
        paint2.setColor(etb.v0(etb.gi, atbVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof kob) {
                        kob kobVar = (kob) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (kobVar.b != z6 || kobVar.c != z7) {
                            kobVar.b = z6;
                            kobVar.c = z7;
                            kobVar.invalidate();
                        }
                    } else if (childAt instanceof iob) {
                        iob iobVar = (iob) childAt;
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
                        if (iobVar.b != z3 || iobVar.c != z4) {
                            iobVar.b = z3;
                            iobVar.c = z4;
                            iobVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (iobVar.d != z5 || iobVar.e != z7) {
                            iobVar.d = z5;
                            iobVar.e = z7;
                            iobVar.invalidate();
                        }
                    } else if (childAt instanceof job) {
                        job jobVar = (job) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (jobVar.c != z2 || jobVar.d != z7) {
                            jobVar.c = z2;
                            jobVar.d = z7;
                            jobVar.invalidate();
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
        atb atbVar = this.a;
        final r96 r96Var = new r96(context, atbVar);
        r96Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        int i2 = etb.Fi;
        cub.W(r96Var, i2, atbVar);
        r96Var.setLinkTextColor(etb.v0(i2, atbVar));
        r96Var.setTextSize(14);
        qc0 qc0Var = new qc0(24.0f, i, r96Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = qc0Var.b;
        if (i3 == 0) {
            str3 = ue6.M0(2131744593, null);
            co2 a = h4b.a(44, "anonymous");
            int M = gl.M(16.0f);
            int M2 = gl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (rgc.C(j)) {
                str3 = ue6.M0(2131744569, null);
                co2 a2 = h4b.a(44, "fragment");
                int M3 = gl.M(16.0f);
                int M4 = gl.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
                String r = rgc.r(X1);
                qc0Var.e(X1);
                str3 = r;
            } else {
                TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                qc0Var.b(M0);
                str3 = str2;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str3));
        spannableStringBuilder.setSpan(qc0Var, 0, 1, 33);
        if (z) {
            r96Var.setClickable(true);
            spannableStringBuilder.setSpan(new vk(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int v0 = etb.v0(i2, atbVar);
        final tl tlVar = new tl(gl.M(20.0f), r96Var);
        tlVar.k(Integer.valueOf(v0));
        tlVar.J = gl.M(12.0f);
        tlVar.K = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(r96Var);
        this.r.add(tlVar);
        r96Var.addOnAttachStateChangeListener(new tp1(tlVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(2131232315).mutate();
        cub.x(this, mutate, i2, atbVar, PorterDuff.Mode.SRC_IN);
        vhc vhcVar = new vhc() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.hob.a(java.lang.Object):void");
            }
        };
        vhcVar.a(null);
        r96Var.i(tlVar);
        or7.f(i).h(r96Var, 2, vhcVar);
        or7.f(i).h(r96Var, or7.p5, vhcVar);
        r96Var.l(spannableStringBuilder, false);
        return m(r96Var, str);
    }

    @Override
    public final void updateColors() {
        int i = etb.hi;
        atb atbVar = this.a;
        this.e.setColor(etb.v0(i, atbVar));
        this.d.setColor(etb.v0(etb.gi, atbVar));
        try {
            if (this.n != null && this.r != null) {
                int v0 = etb.v0(etb.Fi, atbVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    r96 r96Var = (r96) this.n.get(i2);
                    if (r96Var != null) {
                        r96Var.setLinkTextColor(v0);
                        r96Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    tl tlVar = (tl) this.r.get(i3);
                    if (tlVar != null) {
                        tlVar.k(Integer.valueOf(v0));
                    }
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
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
