package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class a10 implements vwc {
    public final byte a;
    public final long b;
    public final Object c;

    public a10(cq7 cq7Var, long j, ns0 ns0Var) {
        this.a = (byte) 4;
        this.c = cq7Var;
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
                    q51 q51Var = new q51(k10Var.getContext(), k10Var.K0);
                    q51Var.a.setImageResource(2131231123);
                    if (z) {
                        i = 2131750187;
                    } else {
                        i = 2131750186;
                    }
                    String M0 = uo6.M0(i, null);
                    TextView textView = q51Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(cn.o());
                    String a0 = uo6.a0(null, null, 2131750222, Integer.valueOf(k10Var.f2.d.gifts_per_round));
                    TextView textView2 = q51Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    k10Var.Y0();
                    u51.f(frameLayout, q51Var, 2750).j();
                    zfb.v(k10Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    k10Var.Y0();
                    new b61(frameLayout, k10Var.K0).Q(2131624012, 36, uo6.a0(null, null, 2131743327, str)).j();
                    return;
                }
                return;
            case 1:
                e eVar = (e) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    if (TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                        xt2.d(2, -j, eVar);
                        return;
                    } else {
                        b61.b0(eVar).g0(tL_error, false);
                        return;
                    }
                }
                xt2.d(1, -j, eVar);
                return;
            case 2:
                k55 k55Var = (k55) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = k55Var.e;
                if (tL_StarGiftAuctionState != null) {
                    k55Var.getMessagesController().p4(tL_StarGiftAuctionState.users, false);
                    k55Var.getMessagesController().i4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool3 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool3)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        k55Var.j(j2, new moc(k55Var, j2, tL_StarGiftAuctionState, (byte) 3));
                        return;
                    }
                    k55Var.f(j2, tL_StarGiftAuctionState);
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.I1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    cn.g3(new gj2(launchActivity, l, this.b, (byte) 28));
                    return;
                }
                return;
            default:
                cq7 cq7Var = (cq7) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (((TLRPC.Bool) obj) != null) {
                    cq7Var.j3(0, j, true);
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
