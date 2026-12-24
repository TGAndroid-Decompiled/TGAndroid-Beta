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
public final class k4b implements cqc {
    public final byte a;
    public final o6b b;
    public final e35[] c;

    public k4b(o6b o6bVar, e35[] e35VarArr, byte b) {
        this.a = b;
        this.b = o6bVar;
        this.c = e35VarArr;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e35[] e35VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                e35 e35Var = e35VarArr[0];
                if (e35Var != null) {
                    e35Var.dismiss();
                }
                this.b.M1(l.longValue());
                return;
            default:
                Long l2 = (Long) obj;
                int i = (l2.longValue() > (-97L) ? 1 : (l2.longValue() == (-97L) ? 0 : -1));
                o6b o6bVar = this.b;
                if (i == 0) {
                    e35 e35Var2 = e35VarArr[0];
                    TL_stars.TL_starGiftUnique A1 = o6bVar.A1();
                    if (o6bVar.I2() != null && A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        long e = znc.h(o6bVar.a).e();
                        TextView textView = new TextView(o6bVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i2 = p0c.l5;
                        r1c.X(textView, i2, o6bVar.H0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new fi6(bm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
                        tLMethod_payments_depositStarGift.peer = pk7.u1(o6bVar.a).l1(e);
                        tLMethod_payments_depositStarGift.slug = A1.slug;
                        ConnectionsManager.getInstance(o6bVar.a).sendRequestTyped(tLMethod_payments_depositStarGift, new tc((byte) 0), new oa5(o6bVar, zArr, textView, stargiftdepositpayloadArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                        String M0 = wi6.M0(2131750019, null);
                        de deVar = alertDialog$Builder.a;
                        deVar.S = M0;
                        deVar.U = wi6.M0(2131750017, null);
                        TLRPC.User f = znc.h(o6bVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(o6bVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(o6bVar.getContext());
                        int M = bm.M(20.0f);
                        int i3 = p0c.d5;
                        ShapeDrawable Z = p0c.Z(M, p0c.p1(0.045f, p0c.u0(i3, o6bVar.H0)));
                        n1c K = r1c.K(0.045f, i3);
                        k0c k0cVar = o6bVar.H0;
                        frameLayout.setBackground(Z);
                        r1c.j(frameLayout, Z, K, null, k0cVar);
                        mf0 mf0Var = new mf0(o6bVar.getContext());
                        mf0Var.setRoundRadius(bm.M(21.0f));
                        ad0 ad0Var = new ad0((k0c) null);
                        ad0Var.q(f);
                        mf0Var.g(f, ad0Var);
                        frameLayout.addView(mf0Var, o6f.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(o6bVar.getContext());
                        xu2.r(textView2, 1, 16.0f);
                        r1c.X(textView2, i3, o6bVar.H0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(sy3.m(moc.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, o6f.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(o6bVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        r1c.X(textView3, i2, o6bVar.H0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                mh8 g = mh8.g();
                                textView3.setText(g.f("+" + f.phone));
                            } else if (moc.p(f) != null) {
                                textView3.setText("@" + moc.p(f));
                            }
                        }
                        frameLayout.addView(textView3, o6f.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, o6f.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(o6bVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        r1c.X(textView4, i3, o6bVar.H0);
                        nu9.q(textView4, 17, null, 2131750020);
                        linearLayout.addView(textView4, o6f.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(o6bVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        o6bVar.Y0(linearLayout2, 2131232280, 14, i2, wi6.M0(2131747964, null), true);
                        o6bVar.Y0(linearLayout2, 2131231839, 14, i2, wi6.M0(2131746268, null), false);
                        linearLayout.addView(linearLayout2, o6f.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, o6f.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        deVar.H = (byte) 20;
                        alertDialog$Builder.j(wi6.M0(2131750021, null), new up1(o6bVar, e, stargiftdepositpayloadArr, jArr, e35Var2));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
                        deVar.setOnDismissListener(new bg(zArr, runnableArr, (byte) 15));
                        deVar.show();
                        return;
                    }
                    return;
                } else if (l2.longValue() != -99 && l2.longValue() != -98) {
                    long longValue = l2.longValue();
                    e35 e35Var3 = e35VarArr[0];
                    TL_stars.TL_starGiftUnique A12 = o6bVar.A1();
                    if (o6bVar.I2() != null && A12 != null && !TextUtils.isEmpty(A12.slug)) {
                        de deVar2 = new de(3, o6bVar.H0, o6bVar.getContext());
                        deVar2.r(300L);
                        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift2 = new TLMethod_payments_depositStarGift();
                        tLMethod_payments_depositStarGift2.peer = pk7.u1(o6bVar.a).l1(longValue);
                        tLMethod_payments_depositStarGift2.slug = A12.slug;
                        ConnectionsManager.getInstance(o6bVar.a).sendRequestTyped(tLMethod_payments_depositStarGift2, new tc((byte) 0), new to3(o6bVar, deVar2, e35Var3, longValue));
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
