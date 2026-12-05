package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jz implements yjc {
    public final byte a;
    public final long b;
    public final Object c;

    public jz(kh7 kh7Var, long j, nq0 nq0Var) {
        this.a = (byte) 4;
        this.c = kh7Var;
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
                tz tzVar = (tz) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = tzVar.b2;
                tzVar.R1.setLoading(false);
                tzVar.q2 = false;
                if (bool != null) {
                    if (j > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    q31 q31Var = new q31(tzVar.getContext(), tzVar.H0);
                    q31Var.a.setImageResource(2131231122);
                    if (z) {
                        i = 2131750260;
                    } else {
                        i = 2131750259;
                    }
                    String M0 = ag6.M0(i, null);
                    TextView textView = q31Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(pl.o());
                    String a0 = ag6.a0(null, null, 2131750295, Integer.valueOf(tzVar.c2.d.gifts_per_round));
                    TextView textView2 = q31Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    tzVar.X0();
                    u31.f(frameLayout, q31Var, 2750).j();
                    o4b.v(tzVar.a, false).n(null, false, true);
                }
                if (str != null) {
                    tzVar.X0();
                    new c41(frameLayout, tzVar.H0).Q(2131624012, 36, ag6.a0(null, null, 2131743474, str)).j();
                    return;
                }
                return;
            case 1:
                e eVar = (e) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    if (TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                        xq2.d(2, -j, eVar);
                        return;
                    } else {
                        c41.b0(eVar).g0(tL_error, false);
                        return;
                    }
                }
                xq2.d(1, -j, eVar);
                return;
            case 2:
                gz4 gz4Var = (gz4) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = gz4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    gz4Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    gz4Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool3 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool3)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        gz4Var.j(j2, new bcc(gz4Var, j2, tL_StarGiftAuctionState, (byte) 3));
                        return;
                    }
                    gz4Var.f(j2, tL_StarGiftAuctionState);
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.C1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    pl.e3(new kg2(launchActivity, l, this.b, (byte) 26));
                    return;
                }
                return;
            default:
                kh7 kh7Var = (kh7) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (((TLRPC.Bool) obj) != null) {
                    kh7Var.e3(0, j, true);
                    return;
                }
                return;
        }
    }

    public jz(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
