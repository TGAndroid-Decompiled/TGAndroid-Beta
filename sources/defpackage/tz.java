package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tz implements smc {
    public final byte a;
    public final long b;
    public final Object c;

    public tz(mj7 mj7Var, long j, yq0 yq0Var) {
        this.a = (byte) 4;
        this.c = mj7Var;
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
                e00 e00Var = (e00) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = e00Var.b2;
                e00Var.R1.setLoading(false);
                e00Var.q2 = false;
                if (bool != null) {
                    if (j > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    a41 a41Var = new a41(e00Var.getContext(), e00Var.H0);
                    a41Var.a.setImageResource(2131231122);
                    if (z) {
                        i = 2131750258;
                    } else {
                        i = 2131750257;
                    }
                    String M0 = ii6.M0(i, null);
                    TextView textView = a41Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(bm.o());
                    String a0 = ii6.a0(null, null, 2131750293, Integer.valueOf(e00Var.c2.d.gifts_per_round));
                    TextView textView2 = a41Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    e00Var.X0();
                    e41.f(frameLayout, a41Var, 2750).j();
                    e7b.v(e00Var.a, false).n(null, false, true);
                }
                if (str != null) {
                    e00Var.X0();
                    new m41(frameLayout, e00Var.H0).Q(2131624012, 36, ii6.a0(null, null, 2131743436, str)).j();
                    return;
                }
                return;
            case 1:
                e eVar = (e) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    if (TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                        rr2.d(2, -j, eVar);
                        return;
                    } else {
                        m41.b0(eVar).g0(tL_error, false);
                        return;
                    }
                }
                rr2.d(1, -j, eVar);
                return;
            case 2:
                f05 f05Var = (f05) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = f05Var.e;
                if (tL_StarGiftAuctionState != null) {
                    f05Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    f05Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool3 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool3)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        f05Var.j(j2, new xec(f05Var, j2, tL_StarGiftAuctionState, (byte) 3));
                        return;
                    }
                    f05Var.f(j2, tL_StarGiftAuctionState);
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.D1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    bm.f3(new bh2(launchActivity, l, this.b, (byte) 26));
                    return;
                }
                return;
            default:
                mj7 mj7Var = (mj7) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (((TLRPC.Bool) obj) != null) {
                    mj7Var.e3(0, j, true);
                    return;
                }
                return;
        }
    }

    public tz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
