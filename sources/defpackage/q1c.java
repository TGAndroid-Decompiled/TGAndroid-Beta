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
public final class q1c extends TableLayout implements c6c {
    public final f6c a;
    private final Path b;
    public final float[] c;
    public final Paint d;
    public final Paint e;
    public final float f;
    public final float h;
    public ArrayList n;
    public ArrayList r;

    public q1c(Context context, f6c f6cVar) {
        super(context);
        this.b = new Path();
        this.c = new float[8];
        this.d = new Paint(1);
        this.e = new Paint(1);
        float max = Math.max(1, cm.M(0.66f));
        this.f = max;
        this.h = max / 2.0f;
        this.a = f6cVar;
        setClipToPadding(false);
        setColumnStretchable(1, true);
    }

    public static Path a(q1c q1cVar) {
        return q1cVar.b;
    }

    public final o1c b(CharSequence charSequence) {
        h7b h7bVar = new h7b(getContext());
        int i = j6c.A6;
        f6c f6cVar = this.a;
        m7c.X(h7bVar, i, f6cVar);
        m7c.G(h7bVar, j6c.Rc, f6cVar);
        h7bVar.setTextSize(1, 14.0f);
        h7bVar.setText(m14.m(charSequence, h7bVar.getPaint().getFontMetricsInt(), false, null, 0));
        v18.i(h7bVar);
        h7bVar.setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        o1c o1cVar = new o1c(this, h7bVar, true);
        tableRow.addView(o1cVar, layoutParams);
        addView(tableRow);
        return o1cVar;
    }

    public final void c(CharSequence charSequence, ArrayList arrayList) {
        bn bnVar = new bn(getContext());
        m7c.X(bnVar, j6c.A6, this.a);
        bnVar.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        ug7.b(spannableStringBuilder, arrayList, false, false, false, false, 0);
        bnVar.setText(ug7.H5(m14.m(spannableStringBuilder, bnVar.getPaint().getFontMetricsInt(), false, null, 0), arrayList, bnVar.getPaint().getFontMetricsInt(), false));
        v18.i(bnVar);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        layoutParams.span = 2;
        tableRow.addView(new o1c(this, bnVar, false), layoutParams);
        addView(tableRow);
    }

    public final TableRow d(TextView textView, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new p1c(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new n1c(this, textView, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow e(CharSequence charSequence, String str) {
        return g(str, charSequence, null, null);
    }

    public final TableRow f(String str, CharSequence charSequence, String str2, Runnable runnable, Integer num) {
        b71 b71Var = new b71(getContext());
        int i = j6c.A6;
        f6c f6cVar = this.a;
        m7c.X(b71Var, i, f6cVar);
        b71Var.setTextSize(1, 14.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(m14.m(charSequence, b71Var.getPaint().getFontMetricsInt(), false, null, 0));
        if (str2 != null) {
            spannableStringBuilder.append((CharSequence) " ").append((CharSequence) c71.b(str2, runnable, f6cVar, num));
        }
        b71Var.setText(spannableStringBuilder);
        v18.i(b71Var);
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new p1c(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new n1c(this, b71Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        return tableRow;
    }

    public final TableRow g(String str, CharSequence charSequence, p1c[] p1cVarArr, b71[] b71VarArr) {
        b71 b71Var = new b71(getContext());
        m7c.X(b71Var, j6c.A6, this.a);
        b71Var.setTextSize(1, 14.0f);
        b71Var.setText(m14.m(charSequence, b71Var.getPaint().getFontMetricsInt(), false, null, 0));
        v18.i(b71Var);
        TableRow tableRow = new TableRow(getContext());
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -1);
        p1c p1cVar = new p1c(this, str);
        if (p1cVarArr != null) {
            p1cVarArr[0] = p1cVar;
        }
        tableRow.addView(p1cVar, layoutParams);
        tableRow.addView(new n1c(this, b71Var, false), new TableRow.LayoutParams(0, -1, 1.0f));
        addView(tableRow);
        if (b71VarArr != null) {
            b71VarArr[0] = b71Var;
        }
        return tableRow;
    }

    public final void h(int i, String str) {
        long j = i * 1000;
        g(str, on6.a0(null, null, 2131742202, on6.D0().r0().format(new Date(j)), on6.D0().o0().format(new Date(j))), null, null);
    }

    public final TableRow i(String str, CharSequence charSequence, Runnable runnable, String str2, pad padVar) {
        Context context = getContext();
        f6c f6cVar = this.a;
        b71 b71Var = new b71(context, f6cVar);
        b71Var.setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
        b71Var.setEllipsize(TextUtils.TruncateAt.END);
        int i = j6c.Rc;
        m7c.X(b71Var, i, f6cVar);
        m7c.G(b71Var, i, f6cVar);
        b71Var.setTextSize(1, 14.0f);
        b71Var.setSingleLine(true);
        b71Var.setDisablePaddingsOffsetY(true);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new rl(runnable, (byte) 5), 0, spannableStringBuilder.length(), 33);
        b71Var.setText(spannableStringBuilder);
        if (str2 != null) {
            b71Var.S = new c71(str2, padVar, f6cVar);
        }
        return m(b71Var, str);
    }

    public final void j(String str, CharSequence charSequence, Runnable runnable) {
        i(str, charSequence, runnable, null, null);
    }

    public final TableRow k(String str, CharSequence charSequence, int i, gab gabVar, String str2, oad oadVar) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        mi6 mi6Var = new mi6(getContext(), null);
        mi6Var.setTypeface(cm.q1("fonts/rmono.ttf"));
        float f = i;
        mi6Var.setTextSize(1, f);
        int i2 = j6c.d5;
        f6c f6cVar = this.a;
        m7c.X(mi6Var, i2, f6cVar);
        mi6Var.setMaxLines(4);
        int i3 = 0;
        mi6Var.setSingleLine(false);
        mi6Var.setText(charSequence);
        mi6Var.setDisablePaddingsOffsetY(true);
        mi6Var.setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(10.66f), cm.M(9.33f));
        frameLayout.addView(mi6Var, zdf.d(-1, -1.0f, 119, 0.0f, 0.0f, 34.0f, 0.0f));
        if (str2 != null) {
            c71 c71Var = new c71(str2, oadVar, f6cVar);
            b71 b71Var = new b71(getContext(), f6cVar);
            b71Var.setTextSize(1, f);
            b71Var.setPadding(0, cm.M(9.33f), 0, cm.M(9.33f));
            SpannableString spannableString = new SpannableString("btn");
            spannableString.setSpan(c71Var, 0, spannableString.length(), 33);
            b71Var.setText(spannableString);
            if (gabVar != null) {
                i3 = 34;
            }
            float f2 = i3 + 12.66f;
            ((FrameLayout.LayoutParams) mi6Var.getLayoutParams()).rightMargin = cm.M(f2) + c71Var.a();
            frameLayout.addView(b71Var, zdf.d(-2, -2.0f, 53, 0.0f, 0.0f, f2, 0.0f));
            frameLayout.addOnLayoutChangeListener(new w9b(mi6Var, b71Var, (byte) 1));
        }
        if (gabVar != null) {
            ImageView imageView = new ImageView(getContext());
            imageView.setImageResource(2131232117);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = j6c.p6;
            m7c.s(imageView, i4, f6cVar, PorterDuff.Mode.SRC_IN);
            imageView.setOnClickListener(new n0c(charSequence, gabVar, (byte) 2));
            nkf.a(imageView);
            w2a c0 = j6c.c0(j6c.p1(0.1f, j6c.u0(i4, f6cVar)), 7, -1);
            i7c K = m7c.K(0.1f, i4);
            imageView.setBackground(c0);
            m7c.j(imageView, c0, null, K, f6cVar);
            frameLayout.addView(imageView, zdf.e(30, 30, 21));
        }
        return m(frameLayout, str);
    }

    public final void l(String str, CharSequence charSequence, int i, gab gabVar) {
        k(str, charSequence, i, gabVar, null, null);
    }

    public final TableRow m(View view, String str) {
        TableRow tableRow = new TableRow(getContext());
        tableRow.addView(new p1c(this, str), new TableRow.LayoutParams(-2, -1));
        tableRow.addView(new n1c(this, view, true), new TableRow.LayoutParams(0, -1, 1.0f));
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
        f6c f6cVar = this.a;
        b71 b71Var = new b71(context, f6cVar);
        b71Var.setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
        b71Var.setEllipsize(TextUtils.TruncateAt.END);
        int i2 = j6c.xi;
        m7c.X(b71Var, i2, f6cVar);
        m7c.G(b71Var, i2, f6cVar);
        b71Var.setTextSize(1, 14.0f);
        b71Var.setSingleLine(true);
        b71Var.setDisablePaddingsOffsetY(true);
        ae0 ae0Var = new ae0(24.0f, i, b71Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = ae0Var.b;
        if (i3 == 0) {
            str4 = on6.M0(2131744473, null);
            pq2 a = zgb.a(44, "anonymous");
            int M = cm.M(16.0f);
            int M2 = cm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.f0(a);
            z2 = false;
            z3 = false;
        } else if (muc.C(j)) {
            str4 = on6.M0(2131744449, null);
            pq2 a2 = zgb.a(44, "fragment");
            int M3 = cm.M(16.0f);
            int M4 = cm.M(16.0f);
            a2.e = M3;
            a2.f = M4;
            imageReceiver.f0(a2);
            z3 = true;
            z2 = false;
        } else {
            if (j >= 0) {
                TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
                if (X1 == null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                String r = muc.r(X1);
                ae0Var.e(X1);
                str4 = r;
            } else {
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str3 = "";
                    z = true;
                } else {
                    str3 = M0.title;
                    z = false;
                }
                ae0Var.b(M0);
                str4 = str3;
                z2 = z;
            }
            z3 = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str4));
        spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
        if (z3) {
            spannableStringBuilder.setSpan(new rl(runnable, (byte) 4), 3, spannableStringBuilder.length(), 33);
        }
        if (str2 != null) {
            b71Var.S = new c71(str2, runnable2, f6cVar);
        }
        b71Var.setText(spannableStringBuilder);
        if (z2) {
            return null;
        }
        return m(b71Var, str);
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
        int i5 = j6c.Zh;
        f6c f6cVar = this.a;
        paint.setColor(j6c.u0(i5, f6cVar));
        paint2.setColor(j6c.u0(j6c.Yh, f6cVar));
        int childCount = getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            if (getChildAt(i6) instanceof TableRow) {
                TableRow tableRow = (TableRow) getChildAt(i6);
                int childCount2 = tableRow.getChildCount();
                for (int i7 = 0; i7 < childCount2; i7++) {
                    View childAt = tableRow.getChildAt(i7);
                    boolean z7 = true;
                    if (childAt instanceof p1c) {
                        p1c p1cVar = (p1c) childAt;
                        if (i6 == 0) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (p1cVar.b != z6 || p1cVar.c != z7) {
                            p1cVar.b = z6;
                            p1cVar.c = z7;
                            p1cVar.invalidate();
                        }
                    } else if (childAt instanceof n1c) {
                        n1c n1cVar = (n1c) childAt;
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
                        if (n1cVar.b != z3 || n1cVar.c != z4) {
                            n1cVar.b = z3;
                            n1cVar.c = z4;
                            n1cVar.invalidate();
                        }
                        if (i7 == 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (i7 != childCount2 - 1) {
                            z7 = false;
                        }
                        if (n1cVar.d != z5 || n1cVar.e != z7) {
                            n1cVar.d = z5;
                            n1cVar.e = z7;
                            n1cVar.invalidate();
                        }
                    } else if (childAt instanceof o1c) {
                        o1c o1cVar = (o1c) childAt;
                        if (i6 == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (i6 != childCount - 1) {
                            z7 = false;
                        }
                        if (o1cVar.c != z2 || o1cVar.d != z7) {
                            o1cVar.c = z2;
                            o1cVar.d = z7;
                            o1cVar.invalidate();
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
        f6c f6cVar = this.a;
        final ki6 ki6Var = new ki6(context, f6cVar);
        ki6Var.setPadding(cm.M(12.66f), cm.M(9.33f), cm.M(12.66f), cm.M(9.33f));
        int i2 = j6c.xi;
        m7c.W(ki6Var, i2, f6cVar);
        ki6Var.setLinkTextColor(j6c.u0(i2, f6cVar));
        ki6Var.setTextSize(14);
        ae0 ae0Var = new ae0(24.0f, i, ki6Var);
        int i3 = (j > 2666000L ? 1 : (j == 2666000L ? 0 : -1));
        ImageReceiver imageReceiver = ae0Var.b;
        if (i3 == 0) {
            str3 = on6.M0(2131744473, null);
            pq2 a = zgb.a(44, "anonymous");
            int M = cm.M(16.0f);
            int M2 = cm.M(16.0f);
            a.e = M;
            a.f = M2;
            imageReceiver.f0(a);
            z = false;
        } else {
            if (muc.C(j)) {
                str3 = on6.M0(2131744449, null);
                pq2 a2 = zgb.a(44, "fragment");
                int M3 = cm.M(16.0f);
                int M4 = cm.M(16.0f);
                a2.e = M3;
                a2.f = M4;
                imageReceiver.f0(a2);
            } else if (j >= 0) {
                TLRPC.User X1 = ep7.s1(i).X1(Long.valueOf(j));
                String r = muc.r(X1);
                ae0Var.e(X1);
                str3 = r;
            } else {
                TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
                if (M0 == null) {
                    str2 = "";
                } else {
                    str2 = M0.title;
                }
                ae0Var.b(M0);
                str3 = str2;
            }
            z = true;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x  " + ((Object) str3));
        spannableStringBuilder.setSpan(ae0Var, 0, 1, 33);
        if (z) {
            ki6Var.setClickable(true);
            spannableStringBuilder.setSpan(new rl(runnable, (byte) 3), 3, spannableStringBuilder.length(), 33);
        }
        final int u0 = j6c.u0(i2, f6cVar);
        final pm pmVar = new pm(cm.M(20.0f), ki6Var);
        pmVar.k(Integer.valueOf(u0));
        pmVar.M = cm.M(12.0f);
        pmVar.N = 0;
        if (this.n == null) {
            this.n = new ArrayList();
            this.r = new ArrayList();
        }
        this.n.add(ki6Var);
        this.r.add(pmVar);
        ki6Var.addOnAttachStateChangeListener(new kr1(pmVar, (byte) 2));
        final Drawable mutate = getContext().getResources().getDrawable(2131232321).mutate();
        m7c.x(this, mutate, i2, f6cVar, PorterDuff.Mode.SRC_IN);
        yvc yvcVar = new yvc() {
            @Override
            public final void a(java.lang.Object r10) {
                throw new UnsupportedOperationException("Method not decompiled: defpackage.m1c.a(java.lang.Object):void");
            }
        };
        yvcVar.a(null);
        ki6Var.i(pmVar);
        v18.f(i).h(ki6Var, 2, yvcVar);
        v18.f(i).h(ki6Var, v18.r5, yvcVar);
        ki6Var.l(spannableStringBuilder, false);
        return m(ki6Var, str);
    }

    @Override
    public final void updateColors() {
        int i = j6c.Zh;
        f6c f6cVar = this.a;
        this.e.setColor(j6c.u0(i, f6cVar));
        this.d.setColor(j6c.u0(j6c.Yh, f6cVar));
        try {
            if (this.n != null && this.r != null) {
                int u0 = j6c.u0(j6c.xi, f6cVar);
                for (int i2 = 0; i2 < this.n.size(); i2++) {
                    ki6 ki6Var = (ki6) this.n.get(i2);
                    if (ki6Var != null) {
                        ki6Var.setLinkTextColor(u0);
                        ki6Var.invalidate();
                    }
                }
                for (int i3 = 0; i3 < this.r.size(); i3++) {
                    pm pmVar = (pm) this.r.get(i3);
                    if (pmVar != null) {
                        pmVar.k(Integer.valueOf(u0));
                    }
                }
            }
        } catch (Exception e) {
            pj4.g(e, true);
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
