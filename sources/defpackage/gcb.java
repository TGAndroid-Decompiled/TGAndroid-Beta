package defpackage;

import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_depositStarGift;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class gcb implements kyc {
    public final byte a;
    public final meb b;
    public final g85[] c;

    public gcb(meb mebVar, g85[] g85VarArr, byte b) {
        this.a = b;
        this.b = mebVar;
        this.c = g85VarArr;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        g85[] g85VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                g85 g85Var = g85VarArr[0];
                if (g85Var != null) {
                    g85Var.dismiss();
                }
                this.b.M1(l.longValue());
                return;
            default:
                Long l2 = (Long) obj;
                int i = (l2.longValue() > (-97L) ? 1 : (l2.longValue() == (-97L) ? 0 : -1));
                meb mebVar = this.b;
                if (i == 0) {
                    g85 g85Var2 = g85VarArr[0];
                    TL_stars.TL_starGiftUnique A1 = mebVar.A1();
                    if (mebVar.I2() != null && A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        long e = hwc.h(mebVar.a).e();
                        TextView textView = new TextView(mebVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i2 = l8c.l5;
                        n9c.X(textView, i2, mebVar.K0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new go6(cn.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
                        tLMethod_payments_depositStarGift.peer = pq7.v1(mebVar.a).m1(e);
                        tLMethod_payments_depositStarGift.slug = A1.slug;
                        ConnectionsManager.getInstance(mebVar.a).sendRequestTyped(tLMethod_payments_depositStarGift, new oc((byte) 0), new fg5(mebVar, zArr, textView, stargiftdepositpayloadArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, mebVar.K0, mebVar.getContext());
                        String M0 = xo6.M0(2131749986, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = xo6.M0(2131749984, null);
                        TLRPC.User f = hwc.h(mebVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(mebVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(mebVar.getContext());
                        int M = cn.M(20.0f);
                        int i3 = l8c.d5;
                        ShapeDrawable Z = l8c.Z(M, l8c.q1(0.045f, l8c.u0(i3, mebVar.K0)));
                        j9c K = n9c.K(0.045f, i3);
                        h8c h8cVar = mebVar.K0;
                        frameLayout.setBackground(Z);
                        n9c.j(frameLayout, Z, K, null, h8cVar);
                        yg0 yg0Var = new yg0(mebVar.getContext());
                        yg0Var.setRoundRadius(cn.M(21.0f));
                        le0 le0Var = new le0((h8c) null);
                        le0Var.q(f);
                        yg0Var.g(f, le0Var);
                        frameLayout.addView(yg0Var, mgf.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(mebVar.getContext());
                        ax2.t(textView2, 1, 16.0f);
                        n9c.X(textView2, i3, mebVar.K0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(u24.m(uwc.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, mgf.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(mebVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        n9c.X(textView3, i2, mebVar.K0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                ao8 g = ao8.g();
                                textView3.setText(g.f("+" + f.phone));
                            } else if (uwc.p(f) != null) {
                                textView3.setText("@" + uwc.p(f));
                            }
                        }
                        frameLayout.addView(textView3, mgf.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, mgf.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(mebVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        n9c.X(textView4, i3, mebVar.K0);
                        dg9.q(textView4, 17, null, 2131749987);
                        linearLayout.addView(textView4, mgf.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(mebVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        mebVar.Y0(linearLayout2, 2131232281, 14, i2, xo6.M0(2131747933, null), true);
                        mebVar.Y0(linearLayout2, 2131231840, 14, i2, xo6.M0(2131746237, null), false);
                        linearLayout.addView(linearLayout2, mgf.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, mgf.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        efVar.K = (byte) 20;
                        alertDialog$Builder.j(xo6.M0(2131749988, null), new rr1(mebVar, e, stargiftdepositpayloadArr, jArr, g85Var2));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                        efVar.setOnDismissListener(new ch(zArr, runnableArr, (byte) 15));
                        efVar.show();
                        return;
                    }
                    return;
                } else if (l2.longValue() != -99 && l2.longValue() != -98) {
                    long longValue = l2.longValue();
                    g85 g85Var3 = g85VarArr[0];
                    TL_stars.TL_starGiftUnique A12 = mebVar.A1();
                    if (mebVar.I2() != null && A12 != null && !TextUtils.isEmpty(A12.slug)) {
                        ef efVar2 = new ef(3, mebVar.K0, mebVar.getContext());
                        efVar2.r(300L);
                        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift2 = new TLMethod_payments_depositStarGift();
                        tLMethod_payments_depositStarGift2.peer = pq7.v1(mebVar.a).m1(longValue);
                        tLMethod_payments_depositStarGift2.slug = A12.slug;
                        ConnectionsManager.getInstance(mebVar.a).sendRequestTyped(tLMethod_payments_depositStarGift2, new oc((byte) 0), new ls3(mebVar, efVar2, g85Var3, longValue));
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
