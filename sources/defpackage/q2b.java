package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class q2b implements ubf {
    public final byte a;
    public final v4b b;
    public final a45[] c;

    public q2b(v4b v4bVar, a45[] a45VarArr, byte b) {
        this.a = b;
        this.b = v4bVar;
        this.c = a45VarArr;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        a45[] a45VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                a45 a45Var = a45VarArr[0];
                if (a45Var != null) {
                    a45Var.dismiss();
                }
                this.b.M1(l.longValue());
                return;
            default:
                Long l2 = (Long) obj;
                int i = (l2.longValue() > (-97L) ? 1 : (l2.longValue() == (-97L) ? 0 : -1));
                v4b v4bVar = this.b;
                if (i == 0) {
                    a45 a45Var2 = a45VarArr[0];
                    TL_stars.TL_starGiftUnique A1 = v4bVar.A1();
                    if (v4bVar.I2() != null && A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        long e = t9f.h(v4bVar.a).e();
                        TextView textView = new TextView(v4bVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i2 = yle.l5;
                        ane.X(textView, i2, v4bVar.K0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new xh6(nm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        lid[] lidVarArr = new lid[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        ?? tLMethod = new TLMethod();
                        tLMethod.peer = mk7.w1(v4bVar.a).n1(e);
                        tLMethod.slug = A1.slug;
                        ConnectionsManager.getInstance(v4bVar.a).sendRequestTyped(tLMethod, new lc((byte) 0), new rb5(v4bVar, zArr, textView, lidVarArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, v4bVar.K0, v4bVar.getContext());
                        String M0 = fj6.M0(2131749985, null);
                        ze zeVar = alertDialog$Builder.a;
                        zeVar.V = M0;
                        zeVar.X = fj6.M0(2131749983, null);
                        k2d f = t9f.h(v4bVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(v4bVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(v4bVar.getContext());
                        int M = nm.M(20.0f);
                        int i3 = yle.d5;
                        ShapeDrawable Z = yle.Z(M, yle.q1(0.045f, yle.u0(i3, v4bVar.K0)));
                        wme K = ane.K(0.045f, i3);
                        ule uleVar = v4bVar.K0;
                        frameLayout.setBackground(Z);
                        ane.j(frameLayout, Z, K, null, uleVar);
                        cg0 cg0Var = new cg0(v4bVar.getContext());
                        cg0Var.setRoundRadius(nm.M(21.0f));
                        sd0 sd0Var = new sd0((ule) null);
                        sd0Var.p(f);
                        cg0Var.g(f, sd0Var);
                        frameLayout.addView(cg0Var, euh.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(v4bVar.getContext());
                        eu2.t(textView2, 1, 16.0f);
                        ane.X(textView2, i3, v4bVar.K0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(oz3.m(faf.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, euh.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(v4bVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        ane.X(textView3, i2, v4bVar.K0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                kh8 g = kh8.g();
                                textView3.setText(g.f("+" + f.phone));
                            } else if (faf.p(f) != null) {
                                textView3.setText("@" + faf.p(f));
                            }
                        }
                        frameLayout.addView(textView3, euh.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, euh.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(v4bVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        ane.X(textView4, i3, v4bVar.K0);
                        y69.p(textView4, 17, null, 2131749986);
                        linearLayout.addView(textView4, euh.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(v4bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        v4bVar.Y0(linearLayout2, 2131232281, 14, i2, fj6.M0(2131747903, null), true);
                        v4bVar.Y0(linearLayout2, 2131231840, 14, i2, fj6.M0(2131746207, null), false);
                        linearLayout.addView(linearLayout2, euh.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, euh.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        zeVar.K = (byte) 20;
                        alertDialog$Builder.j(fj6.M0(2131749987, null), new cq1(v4bVar, e, lidVarArr, jArr, a45Var2));
                        alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                        zeVar.setOnDismissListener(new yg(zArr, runnableArr, (byte) 15));
                        zeVar.show();
                        return;
                    }
                    return;
                } else if (l2.longValue() != -99 && l2.longValue() != -98) {
                    long longValue = l2.longValue();
                    a45 a45Var3 = a45VarArr[0];
                    TL_stars.TL_starGiftUnique A12 = v4bVar.A1();
                    if (v4bVar.I2() != null && A12 != null && !TextUtils.isEmpty(A12.slug)) {
                        ze zeVar2 = new ze(3, v4bVar.K0, v4bVar.getContext());
                        zeVar2.r(300L);
                        ?? tLMethod2 = new TLMethod();
                        tLMethod2.peer = mk7.w1(v4bVar.a).n1(longValue);
                        tLMethod2.slug = A12.slug;
                        ConnectionsManager.getInstance(v4bVar.a).sendRequestTyped(tLMethod2, new lc((byte) 0), new fp3(v4bVar, zeVar2, a45Var3, longValue));
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
