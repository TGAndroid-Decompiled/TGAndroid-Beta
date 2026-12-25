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
public final class ibb implements cxc {
    public final byte a;
    public final ndb b;
    public final e85[] c;

    public ibb(ndb ndbVar, e85[] e85VarArr, byte b) {
        this.a = b;
        this.b = ndbVar;
        this.c = e85VarArr;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        e85[] e85VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                e85 e85Var = e85VarArr[0];
                if (e85Var != null) {
                    e85Var.dismiss();
                }
                this.b.M1(l.longValue());
                return;
            default:
                Long l2 = (Long) obj;
                int i = (l2.longValue() > (-97L) ? 1 : (l2.longValue() == (-97L) ? 0 : -1));
                ndb ndbVar = this.b;
                if (i == 0) {
                    e85 e85Var2 = e85VarArr[0];
                    TL_stars.TL_starGiftUnique A1 = ndbVar.A1();
                    if (ndbVar.I2() != null && A1 != null && !TextUtils.isEmpty(A1.slug)) {
                        long e = yuc.h(ndbVar.a).e();
                        TextView textView = new TextView(ndbVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i2 = d7c.l5;
                        f8c.X(textView, i2, ndbVar.K0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new do6(cn.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift = new TLMethod_payments_depositStarGift();
                        tLMethod_payments_depositStarGift.peer = cq7.w1(ndbVar.a).n1(e);
                        tLMethod_payments_depositStarGift.slug = A1.slug;
                        ConnectionsManager.getInstance(ndbVar.a).sendRequestTyped(tLMethod_payments_depositStarGift, new oc((byte) 0), new bg5(ndbVar, zArr, textView, stargiftdepositpayloadArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ndbVar.K0, ndbVar.getContext());
                        String M0 = uo6.M0(2131749985, null);
                        ef efVar = alertDialog$Builder.a;
                        efVar.V = M0;
                        efVar.X = uo6.M0(2131749983, null);
                        TLRPC.User f = yuc.h(ndbVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(ndbVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(ndbVar.getContext());
                        int M = cn.M(20.0f);
                        int i3 = d7c.d5;
                        ShapeDrawable Z = d7c.Z(M, d7c.q1(0.045f, d7c.u0(i3, ndbVar.K0)));
                        b8c K = f8c.K(0.045f, i3);
                        z6c z6cVar = ndbVar.K0;
                        frameLayout.setBackground(Z);
                        f8c.j(frameLayout, Z, K, null, z6cVar);
                        yg0 yg0Var = new yg0(ndbVar.getContext());
                        yg0Var.setRoundRadius(cn.M(21.0f));
                        le0 le0Var = new le0((z6c) null);
                        le0Var.q(f);
                        yg0Var.g(f, le0Var);
                        frameLayout.addView(yg0Var, eff.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(ndbVar.getContext());
                        yw2.t(textView2, 1, 16.0f);
                        f8c.X(textView2, i3, ndbVar.K0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(s24.m(lvc.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, eff.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(ndbVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        f8c.X(textView3, i2, ndbVar.K0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                an8 g = an8.g();
                                textView3.setText(g.f("+" + f.phone));
                            } else if (lvc.p(f) != null) {
                                textView3.setText("@" + lvc.p(f));
                            }
                        }
                        frameLayout.addView(textView3, eff.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, eff.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(ndbVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        f8c.X(textView4, i3, ndbVar.K0);
                        hd9.p(textView4, 17, null, 2131749986);
                        linearLayout.addView(textView4, eff.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(ndbVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        ndbVar.Y0(linearLayout2, 2131232281, 14, i2, uo6.M0(2131747936, null), true);
                        ndbVar.Y0(linearLayout2, 2131231840, 14, i2, uo6.M0(2131746240, null), false);
                        linearLayout.addView(linearLayout2, eff.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, eff.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        efVar.K = (byte) 20;
                        alertDialog$Builder.j(uo6.M0(2131749987, null), new pr1(ndbVar, e, stargiftdepositpayloadArr, jArr, e85Var2));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        efVar.setOnDismissListener(new ch(zArr, runnableArr, (byte) 15));
                        efVar.show();
                        return;
                    }
                    return;
                } else if (l2.longValue() != -99 && l2.longValue() != -98) {
                    long longValue = l2.longValue();
                    e85 e85Var3 = e85VarArr[0];
                    TL_stars.TL_starGiftUnique A12 = ndbVar.A1();
                    if (ndbVar.I2() != null && A12 != null && !TextUtils.isEmpty(A12.slug)) {
                        ef efVar2 = new ef(3, ndbVar.K0, ndbVar.getContext());
                        efVar2.r(300L);
                        TLMethod_payments_depositStarGift tLMethod_payments_depositStarGift2 = new TLMethod_payments_depositStarGift();
                        tLMethod_payments_depositStarGift2.peer = cq7.w1(ndbVar.a).n1(longValue);
                        tLMethod_payments_depositStarGift2.slug = A12.slug;
                        ConnectionsManager.getInstance(ndbVar.a).sendRequestTyped(tLMethod_payments_depositStarGift2, new oc((byte) 0), new js3(ndbVar, efVar2, e85Var3, longValue));
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
