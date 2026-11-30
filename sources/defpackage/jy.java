package defpackage;

import android.text.TextUtils;
import android.util.LongSparseArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class jy implements zec {
    public final byte a;
    public final long b;
    public final Object c;

    public jy(ce7 ce7Var, long j, pp0 pp0Var) {
        this.a = (byte) 4;
        this.c = ce7Var;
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
                ty tyVar = (ty) obj3;
                Boolean bool = (Boolean) obj;
                String str = (String) obj2;
                FrameLayout frameLayout = tyVar.f2;
                tyVar.V1.setLoading(false);
                tyVar.u2 = false;
                if (bool != null) {
                    if (j > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    s21 s21Var = new s21(tyVar.getContext(), tyVar.J0);
                    s21Var.a.setImageResource(2131231122);
                    if (z) {
                        i = 2131750260;
                    } else {
                        i = 2131750259;
                    }
                    String M0 = sc6.M0(i, null);
                    TextView textView = s21Var.b;
                    textView.setText(M0);
                    textView.setSingleLine(true);
                    textView.setTextSize(1, 15.0f);
                    textView.setMaxLines(1);
                    textView.setTypeface(gl.o());
                    String a0 = sc6.a0(null, null, 2131750295, Integer.valueOf(tyVar.g2.d.gifts_per_round));
                    TextView textView2 = s21Var.c;
                    textView2.setText(a0);
                    textView2.setSingleLine(false);
                    textView2.setMaxLines(5);
                    tyVar.d1();
                    w21.f(frameLayout, s21Var, 2750).j();
                    wza.v(tyVar.a, false).n(null, false, true);
                }
                if (str != null) {
                    tyVar.d1();
                    new e31(frameLayout, tyVar.J0).Q(2131624012, 36, sc6.a0(null, null, 2131743525, str)).j();
                    return;
                }
                return;
            case 1:
                e eVar = (e) obj3;
                TLRPC.Bool bool2 = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    if (TextUtils.equals("COMMUNITY_REQUEST_CREATED", tL_error.text)) {
                        pp2.d(2, -j, eVar);
                        return;
                    } else {
                        e31.b0(eVar).g0(tL_error, false);
                        return;
                    }
                }
                pp2.d(1, -j, eVar);
                return;
            case 2:
                lw4 lw4Var = (lw4) obj3;
                TL_payments.TL_StarGiftAuctionState tL_StarGiftAuctionState = (TL_payments.TL_StarGiftAuctionState) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                LongSparseArray longSparseArray = lw4Var.e;
                if (tL_StarGiftAuctionState != null) {
                    lw4Var.getMessagesController().j4(tL_StarGiftAuctionState.users, false);
                    lw4Var.getMessagesController().c4(tL_StarGiftAuctionState.chats, false);
                    Boolean bool3 = Boolean.FALSE;
                    long j2 = this.b;
                    if (!((Boolean) longSparseArray.get(j2, bool3)).booleanValue()) {
                        longSparseArray.put(j2, Boolean.TRUE);
                        lw4Var.j(j2, new g7c(lw4Var, j2, tL_StarGiftAuctionState, (byte) 3));
                        return;
                    }
                    lw4Var.f(j2, tL_StarGiftAuctionState);
                    return;
                }
                return;
            case 3:
                LaunchActivity launchActivity = (LaunchActivity) obj3;
                Long l = (Long) obj2;
                String str2 = LaunchActivity.C1;
                if ("paid".equals((String) obj) && l.longValue() != 0) {
                    gl.d3(new df2(launchActivity, l, this.b, (byte) 26));
                    return;
                }
                return;
            default:
                ce7 ce7Var = (ce7) obj3;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (((TLRPC.Bool) obj) != null) {
                    ce7Var.e3(0, j, true);
                    return;
                }
                return;
        }
    }

    public jy(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
