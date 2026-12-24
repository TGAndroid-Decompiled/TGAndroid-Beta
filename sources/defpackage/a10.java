package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class a10 implements dyc {
    public final byte a;
    public final long b;
    public final Object c;

    public a10(pq7 pq7Var, long j, os0 os0Var) {
        this.a = (byte) 4;
        this.c = pq7Var;
        this.b = j;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        boolean z;
        int i;
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.c;
        switch (b) {
            case 0:
                k10 k10Var = (k10) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = k10Var.e2;
                k10Var.U1.setLoading(false);
                k10Var.t2 = false;
                if (bool != null) {
                    if (j > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s51 s51Var = new s51(k10Var.getContext(), k10Var.K0);
                    s51Var.a.setImageResource(2131231123);
                    if (z) {
                        i = 2131750188;
                    } else {
                        i = 2131750187;
                    }
                    String M0 = xo6.M0(i, null);
                    TextView textView = s51Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(cn.o());
                    String a0 = xo6.a0(null, null, 2131750223, Integer.valueOf(k10Var.f2.d.gifts_per_round));
                    TextView textView2 = s51Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    k10Var.Y0();
                    w51.f(frameLayout, s51Var, 2750).j();
                    ygb.v(k10Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    k10Var.Y0();
                    new d61(frameLayout, k10Var.K0).Q(2131624012, 36, xo6.a0(null, null, 2131743324, str)).j();
                    return;
                }
                return;
            case 1:
                e eVar = (e) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    if (TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                        zt2.d(2, -j, eVar);
                        return;
                    } else {
                        d61.b0(eVar).g0(tL_error, false);
                        return;
                    }
                }
                zt2.d(1, -j, eVar);
                return;
            case 2:
                m55 m55Var = (m55) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = m55Var.e;
                if (tL_StarGiftAuctionState != null) {
                    m55Var.getMessagesController().o4(tL_StarGiftAuctionState.users, false);
                    m55Var.getMessagesController().h4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool3 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool3)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        m55Var.j(j2, new vpc(m55Var, j2, tL_StarGiftAuctionState, (byte) 3));
                        return;
                    }
                    m55Var.f(j2, tL_StarGiftAuctionState);
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.J1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    cn.g3(new ij2(launchActivity, l, this.b, (byte) 28));
                    return;
                }
                return;
            default:
                pq7 pq7Var = (pq7) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (((TLRPC.Bool) obj) != null) {
                    pq7Var.i3(0, j, true);
                    return;
                }
                return;
        }
    }

    public a10(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
