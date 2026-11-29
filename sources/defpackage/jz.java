package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jz implements kfc {
    public final byte a;
    public final long b;
    public final Object c;

    public jz(ye7 ye7Var, long j, pq0 pq0Var) {
        this.a = (byte) 4;
        this.c = ye7Var;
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
                FrameLayout frameLayout = tzVar.f2;
                tzVar.V1.setLoading(false);
                tzVar.u2 = false;
                if (bool != null) {
                    if (j > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r31 r31Var = new r31(tzVar.getContext(), tzVar.J0);
                    r31Var.a.setImageResource(2131231120);
                    if (z) {
                        i = 2131750236;
                    } else {
                        i = 2131750235;
                    }
                    String M0 = nd6.M0(i, null);
                    TextView textView = r31Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(hm.o());
                    String a0 = nd6.a0(null, null, 2131750271, Integer.valueOf(tzVar.g2.d.gifts_per_round));
                    TextView textView2 = r31Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    tzVar.d1();
                    v31.f(frameLayout, r31Var, 2750).j();
                    e0b.v(tzVar.a, false).n(null, false, true);
                }
                if (str != null) {
                    tzVar.d1();
                    new d41(frameLayout, tzVar.J0).Q(2131624012, 36, nd6.a0(null, null, 2131743501, str)).j();
                    return;
                }
                return;
            case 1:
                e eVar = (e) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    if (TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                        mq2.d(2, -j, eVar);
                        return;
                    } else {
                        d41.b0(eVar).g0(tL_error, false);
                        return;
                    }
                }
                mq2.d(1, -j, eVar);
                return;
            case 2:
                gx4 gx4Var = (gx4) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = gx4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    gx4Var.getMessagesController().k4(tL_StarGiftAuctionState.users, false);
                    gx4Var.getMessagesController().d4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool3 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool3)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        gx4Var.j(j2, new q7c(gx4Var, j2, tL_StarGiftAuctionState, (byte) 3));
                        return;
                    }
                    gx4Var.f(j2, tL_StarGiftAuctionState);
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.C1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    hm.c3(new ag2(launchActivity, l, this.b, (byte) 26));
                    return;
                }
                return;
            default:
                ye7 ye7Var = (ye7) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (((TLRPC.Bool) obj) != null) {
                    ye7Var.f3(0, j, true);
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
