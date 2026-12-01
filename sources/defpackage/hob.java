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
public final class hob extends TableLayout implements ssb {
    public final vsb a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public hob(Context context, vsb vsbVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, gl.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = vsbVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(hob hobVar) {
        return hobVar.b;
    }

    public final fob b(CharSequence charSequence) {
        oua ouaVar = new oua(getContext());
        int i = zsb.G6;
        vsb vsbVar = this.a;
        xtb.X(ouaVar, i, vsbVar);
        xtb.G(ouaVar, zsb.Xc, vsbVar);
        ouaVar.setTextSize(1, 14.0f);
        ouaVar.setText(yw3.m(charSequence, ouaVar.getPaint().getFontMetricsInt(), false, null, 0));
        kr7.i(ouaVar);
        ouaVar.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        fob fobVar = new fob(this, ouaVar, true);
        tableRow.addView(fobVar, layoutParams);
        addView(tableRow);
        return fobVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        fm fmVar = new fm(getContext());
        xtb.X(fmVar, zsb.G6, this.a);
        fmVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        z77.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        fmVar.setText(z77.A5(yw3.m(spannableStringBuilder, fmVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, fmVar.getPaint().getFontMetricsInt(), false));
        kr7.i(fmVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new fob(this, fmVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new gob(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new eob(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        k51 k51Var = new k51(getContext());
        int i = zsb.G6;
        vsb vsbVar = this.a;
        xtb.X(k51Var, i, vsbVar);
        k51Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(yw3.m(charSequence, k51Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) l51.b(str2, runnable, vsbVar, num));
        }
        k51Var.setText(spannableStringBuilder);
        kr7.i(k51Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new gob(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new eob(this, k51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, gob[] gobVarArr, k51[] k51VarArr) {
        k51 k51Var = new k51(getContext());
        xtb.X(k51Var, zsb.G6, this.a);
        k51Var.setTextSize(1, 14.0f);
        k51Var.setText(yw3.m(charSequence, k51Var.getPaint().getFontMetricsInt(), false, null, 0));
        kr7.i(k51Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        gob gobVar = new gob(this, str);
        if (gobVarArr != null) {
            gobVarArr[0] = gobVar;
        }
        tableRow.addView(gobVar, layoutParams);
        tableRow.addView(new eob(this, k51Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (k51VarArr != null) {
            k51VarArr[0] = k51Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, ue6.a0(null, null, 2131742333, ue6.D0().r0().format(new Date(j)), ue6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, tuc tucVar) {
        Context context = getContext();
        vsb vsbVar = this.a;
        k51 k51Var = new k51(context, vsbVar);
        k51Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        k51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = zsb.Xc;
        xtb.X(k51Var, i, vsbVar);
        xtb.G(k51Var, i, vsbVar);
        k51Var.setTextSize(1, 14.0f);
        k51Var.setSingleLine(true);
        k51Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new vk(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        k51Var.setText(spannableStringBuilder);
        if (str2 != null) {
            k51Var.P = new l51(str2, tucVar, vsbVar);
        }
        return m(k51Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, v1b v1bVar, String str2, suc sucVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        final t96 t96Var = new t96(getContext(), null);
        t96Var.setTypeface(gl.o1("fonts/rmono.ttf"));
        float f = i;
        t96Var.setTextSize(1, f);
        int i2 = zsb.j5;
        vsb vsbVar = this.a;
        xtb.X(t96Var, i2, vsbVar);
        t96Var.setMaxLines(4);
        int i3 = 0;
        t96Var.setSingleLine(false);
        t96Var.setText(charSequence);
        t96Var.setDisablePaddingsOffsetY(true);
        t96Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(10.66f), gl.M(9.33f));
        frameLayout.addView(t96Var, rxe.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            l51 l51Var = new l51(str2, sucVar, vsbVar);
            final k51 k51Var = new k51(getContext(), vsbVar);
            k51Var.setTextSize(1, f);
            k51Var.setPadding(0, gl.M(9.33f), 0, gl.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(l51Var, 0, spannableString.length(), 33);
            k51Var.setText(spannableString);
            if (v1bVar != null) {
                i3 = 34;
            }
            float f2 = i3 + 12.66f;
            ((FrameLayout.LayoutParams) t96Var.getLayoutParams()).rightMargin = gl.M(f2) + l51Var.a();
            frameLayout.addView(k51Var, rxe.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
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
        if (v1bVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232111);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = zsb.v6;
            xtb.s(imageView, i4, vsbVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new dnb(charSequence, v1bVar, (byte) 1));
            c4f.a(imageView);
            rf0 f0 = zsb.f0(zsb.p1(0.1f, zsb.v0(i4, vsbVar)), 7, -1);
            ttb K = xtb.K(0.1f, i4);
            imageView.setBackground(f0);
            xtb.j(imageView, f0, null, K, vsbVar);
            frameLayout.addView(imageView, rxe.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, v1b v1bVar) {
        k(str, charSequence, i, v1bVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new gob(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new eob(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        vsb vsbVar = this.a;
        k51 k51Var = new k51(context, vsbVar);
        k51Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        k51Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = zsb.Fi;
        xtb.X(k51Var, i2, vsbVar);
        xtb.G(k51Var, i2, vsbVar);
        k51Var.setTextSize(1, 14.0f);
        k51Var.setSingleLine(true);
        k51Var.setDisablePaddingsOffsetY(true);
        qc0 qc0Var = new qc0(24.0f, i, k51Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = qc0Var.b;
        if (i3 == 0) {
            str4 = ue6.M0(2131744598, null);
            co2 a = d4b.a(44, "anonymous");
            int M = gl.M(16.0f);
            int M2 = gl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z2 = false;
            z3 = false;
        } else if (lgc.C(j)) {
            str4 = ue6.M0(2131744574, null);
            co2 a2 = d4b.a(44, "fragment");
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
                String r = lgc.r(X1);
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
            k51Var.P = new l51(str2, runnable2, vsbVar);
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
        int i5 = zsb.hi;
        vsb vsbVar = this.a;
        paint.setColor(zsb.v0(i5, vsbVar));
        paint2.setColor(zsb.v0(zsb.gi, vsbVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof gob) {
                        gob gobVar = (gob) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (gobVar.b != z6 || gobVar.c != z7) {
                            gobVar.b = z6;
                            gobVar.c = z7;
                            gobVar.invalidate();
                        }
                    } else if (childAt instanceof eob) {
                        eob eobVar = (eob) childAt;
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
                        if (eobVar.b != z3 || eobVar.c != z4) {
                            eobVar.b = z3;
                            eobVar.c = z4;
                            eobVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (eobVar.d != z5 || eobVar.e != z7) {
                            eobVar.d = z5;
                            eobVar.e = z7;
                            eobVar.invalidate();
                        }
                    } else if (childAt instanceof fob) {
                        fob fobVar = (fob) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (fobVar.c != z2 || fobVar.d != z7) {
                            fobVar.c = z2;
                            fobVar.d = z7;
                            fobVar.invalidate();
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
        vsb vsbVar = this.a;
        final r96 r96Var = new r96(context, vsbVar);
        r96Var.setPadding(gl.M(12.66f), gl.M(9.33f), gl.M(12.66f), gl.M(9.33f));
        int i2 = zsb.Fi;
        xtb.W(r96Var, i2, vsbVar);
        r96Var.setLinkTextColor(zsb.v0(i2, vsbVar));
        r96Var.setTextSize(14);
        qc0 qc0Var = new qc0(24.0f, i, r96Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = qc0Var.b;
        if (i3 == 0) {
            str3 = ue6.M0(2131744598, null);
            co2 a = d4b.a(44, "anonymous");
            int M = gl.M(16.0f);
            int M2 = gl.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.g0(a);
            z = false;
        } else {
            if (lgc.C(j)) {
                str3 = ue6.M0(2131744574, null);
                co2 a2 = d4b.a(44, "fragment");
                int M3 = gl.M(16.0f);
                int M4 = gl.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.g0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = fg7.s1(i).X1(Long.valueOf(j));
                String r = lgc.r(X1);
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
        final int v0 = zsb.v0(i2, vsbVar);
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
        xtb.x(this, mutate, i2, vsbVar, PorterDuff.Mode.SRC_IN);
        phc phcVar = new phc() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.dob.a(java.lang.Object):void");
            }
        };
        phcVar.a(null);
        r96Var.i(tlVar);
        kr7.f(i).h(r96Var, 2, phcVar);
        kr7.f(i).h(r96Var, kr7.p5, phcVar);
        r96Var.l(spannableStringBuilder, false);
        return m(r96Var, str);
    }

    @Override
    public final void updateColors() {
        int i = zsb.hi;
        vsb vsbVar = this.a;
        this.e.setColor(zsb.v0(i, vsbVar));
        this.d.setColor(zsb.v0(zsb.gi, vsbVar));
        try {
            if (this.n != null && this.r != null) {
                int v0 = zsb.v0(zsb.Fi, vsbVar);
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
