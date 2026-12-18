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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kab implements yvc {
    public final byte a;
    public final pcb b;
    public final y65[] c;

    public kab(pcb pcbVar, y65[] y65VarArr, byte b) {
        this.a = b;
        this.b = pcbVar;
        this.c = y65VarArr;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        y65[] y65VarArr = this.c;
        switch (b) {
            case 0:
                Long l = (Long) obj;
                y65 y65Var = y65VarArr[0];
                if (y65Var != null) {
                    y65Var.dismiss();
                }
                this.b.K1(l.longValue());
                return;
            default:
                Long l2 = (Long) obj;
                int i = (l2.longValue() > (-97L) ? 1 : (l2.longValue() == (-97L) ? 0 : -1));
                pcb pcbVar = this.b;
                if (i == 0) {
                    y65 y65Var2 = y65VarArr[0];
                    TL_stars.TL_starGiftUnique y1 = pcbVar.y1();
                    if (pcbVar.E2() != null && y1 != null && !TextUtils.isEmpty(y1.slug)) {
                        long e = ztc.h(pcbVar.a).e();
                        TextView textView = new TextView(pcbVar.getContext());
                        textView.setTextSize(1, 13.0f);
                        int i2 = j6c.l5;
                        m7c.X(textView, i2, pcbVar.K0);
                        textView.setGravity(17);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(" ");
                        spannableStringBuilder.setSpan(new xm6(cm.M(160.0f), textView), 0, spannableStringBuilder.length(), 33);
                        textView.setText(spannableStringBuilder);
                        TL_stars.starGiftDepositPayload[] stargiftdepositpayloadArr = new TL_stars.starGiftDepositPayload[1];
                        long[] jArr = new long[1];
                        Runnable[] runnableArr = new Runnable[1];
                        boolean[] zArr = new boolean[1];
                        TL_stars.depositStarGift depositstargift = new TL_stars.depositStarGift();
                        depositstargift.peer = ep7.s1(pcbVar.a).j1(e);
                        depositstargift.slug = y1.slug;
                        ConnectionsManager.getInstance(pcbVar.a).sendRequestTyped(depositstargift, new tc((byte) 0), new ve5(pcbVar, zArr, textView, stargiftdepositpayloadArr, runnableArr, jArr, (byte) 5));
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pcbVar.K0, pcbVar.getContext());
                        String M0 = on6.M0(2131750032, null);
                        ee eeVar = alertDialog$Builder.a;
                        eeVar.V = M0;
                        eeVar.X = on6.M0(2131750030, null);
                        TLRPC.User f = ztc.h(pcbVar.a).f();
                        LinearLayout linearLayout = new LinearLayout(pcbVar.getContext());
                        linearLayout.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(pcbVar.getContext());
                        int M = cm.M(20.0f);
                        int i3 = j6c.d5;
                        ShapeDrawable Y = j6c.Y(M, j6c.p1(0.045f, j6c.u0(i3, pcbVar.K0)));
                        i7c K = m7c.K(0.045f, i3);
                        f6c f6cVar = pcbVar.K0;
                        frameLayout.setBackground(Y);
                        m7c.j(frameLayout, Y, K, null, f6cVar);
                        xf0 xf0Var = new xf0(pcbVar.getContext());
                        xf0Var.setRoundRadius(cm.M(21.0f));
                        ld0 ld0Var = new ld0((f6c) null);
                        ld0Var.q(f);
                        xf0Var.g(f, ld0Var);
                        frameLayout.addView(xf0Var, zdf.d(42, 42.0f, 19, 12.0f, 0.0f, 0.0f, 0.0f));
                        TextView textView2 = new TextView(pcbVar.getContext());
                        xv2.t(textView2, 1, 16.0f);
                        m7c.X(textView2, i3, pcbVar.K0);
                        textView2.setSingleLine();
                        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                        textView2.setEllipsize(truncateAt);
                        textView2.setText(m14.m(muc.r(f), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                        frameLayout.addView(textView2, zdf.d(-1, -2.0f, 51, 66.0f, 11.0f, 12.0f, 0.0f));
                        TextView textView3 = new TextView(pcbVar.getContext());
                        textView3.setTextSize(1, 14.0f);
                        m7c.X(textView3, i2, pcbVar.K0);
                        textView3.setSingleLine();
                        textView3.setEllipsize(truncateAt);
                        if (f != null) {
                            if (!TextUtils.isEmpty(f.phone)) {
                                om8 g = om8.g();
                                textView3.setText(g.f("+" + f.phone));
                            } else if (muc.p(f) != null) {
                                textView3.setText("@" + muc.p(f));
                            }
                        }
                        frameLayout.addView(textView3, zdf.d(-1, -2.0f, 51, 66.0f, 33.0f, 12.0f, 0.0f));
                        linearLayout.addView(frameLayout, zdf.k(20.0f, 0.0f, 20.0f, 16.0f, -1, 62));
                        TextView textView4 = new TextView(pcbVar.getContext());
                        textView4.setTextSize(1, 15.0f);
                        m7c.X(textView4, i3, pcbVar.K0);
                        le9.q(textView4, 17, null, 2131750033);
                        linearLayout.addView(textView4, zdf.k(24.0f, 0.0f, 24.0f, 0.0f, -1, -2));
                        LinearLayout linearLayout2 = new LinearLayout(pcbVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setGravity(16);
                        pcbVar.W0(linearLayout2, 2131232280, 14, i2, on6.M0(2131747977, null), true);
                        pcbVar.W0(linearLayout2, 2131231839, 14, i2, on6.M0(2131746282, null), false);
                        linearLayout.addView(linearLayout2, zdf.t(-2, -2, 1, 0, 7, 0, 3));
                        linearLayout.addView(textView, zdf.k(24.0f, 4.0f, 24.0f, 4.0f, -1, -2));
                        alertDialog$Builder.n(linearLayout);
                        eeVar.K = (byte) 20;
                        alertDialog$Builder.j(on6.M0(2131750034, null), new tq1(pcbVar, e, stargiftdepositpayloadArr, jArr, y65Var2));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        eeVar.setOnDismissListener(new cg(zArr, runnableArr, (byte) 15));
                        eeVar.show();
                        return;
                    }
                    return;
                } else if (l2.longValue() != -99 && l2.longValue() != -98) {
                    long longValue = l2.longValue();
                    y65 y65Var3 = y65VarArr[0];
                    TL_stars.TL_starGiftUnique y12 = pcbVar.y1();
                    if (pcbVar.E2() != null && y12 != null && !TextUtils.isEmpty(y12.slug)) {
                        ee eeVar2 = new ee(3, pcbVar.K0, pcbVar.getContext());
                        eeVar2.r(300L);
                        TL_stars.depositStarGift depositstargift2 = new TL_stars.depositStarGift();
                        depositstargift2.peer = ep7.s1(pcbVar.a).j1(longValue);
                        depositstargift2.slug = y12.slug;
                        ConnectionsManager.getInstance(pcbVar.a).sendRequestTyped(depositstargift2, new tc((byte) 0), new hr3(pcbVar, eeVar2, y65Var3, longValue));
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
