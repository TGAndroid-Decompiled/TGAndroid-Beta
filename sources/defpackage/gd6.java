package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class gd6 implements Runnable {
    public final Object H;
    public final byte a = 1;
    public final LaunchActivity b;
    public final Bundle c;
    public final Long d;
    public final hc6 e;
    public final boolean f;
    public final f31 h;
    public final Long n;
    public final Integer r;
    public final Integer s;
    public final byte[] w;
    public final e x;
    public final int y;

    public gd6(LaunchActivity launchActivity, hc6 hc6Var, TLObject tLObject, boolean z, Long l, f31 f31Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.b = launchActivity;
        this.e = hc6Var;
        this.H = tLObject;
        this.f = z;
        this.d = l;
        this.h = f31Var;
        this.n = l2;
        this.r = num;
        this.s = num2;
        this.w = bArr;
        this.x = eVar;
        this.y = i;
        this.c = bundle;
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.H;
        switch (b) {
            case 0:
                hc6 hc6Var = this.e;
                TLObject tLObject = (TLObject) obj;
                String str = LaunchActivity.I1;
                try {
                    hc6Var.run();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                boolean z = tLObject instanceof hlc;
                LaunchActivity launchActivity = this.b;
                if (z) {
                    hlc hlcVar = (hlc) tLObject;
                    if (!hlcVar.chats.isEmpty()) {
                        kq7.w1(launchActivity.S).j4(hlcVar.chats, false);
                        TLRPC.Chat chat = hlcVar.chats.get(0);
                        Long l = this.d;
                        if (chat != null && this.f && yg2.R(chat)) {
                            launchActivity.x0(Long.valueOf(-l.longValue()), null, this.h, null);
                        } else if (chat != null && chat.forum) {
                            Long l2 = this.n;
                            Integer num = this.s;
                            byte[] bArr = this.w;
                            if (l2 != null) {
                                launchActivity.m0(-l.longValue(), this.r, null, num, bArr, null, 0, -1);
                            } else {
                                launchActivity.m0(-l.longValue(), null, null, num, bArr, null, 0, -1);
                            }
                        }
                        e eVar = this.x;
                        Bundle bundle = this.c;
                        if (eVar == null || kq7.w1(this.y).C(bundle, eVar, null, null)) {
                            ((ActionBarLayout) launchActivity.O()).S(new rx1(bundle));
                            return;
                        }
                        return;
                    }
                }
                launchActivity.G0(dl.E(launchActivity, qo6.M0(2131751377, null), qo6.M0(2131748534, null)));
                return;
            default:
                int[] iArr = (int[]) obj;
                String str2 = LaunchActivity.I1;
                LaunchActivity launchActivity2 = this.b;
                yw5 O = launchActivity2.O();
                Bundle bundle2 = this.c;
                if (!((ActionBarLayout) O).S(new rx1(bundle2))) {
                    ryc rycVar = new ryc();
                    TLRPC.TL_inputChannel tL_inputChannel = new TLRPC.TL_inputChannel();
                    Long l3 = this.d;
                    tL_inputChannel.channel_id = l3.longValue();
                    rycVar.id.add(tL_inputChannel);
                    iArr[0] = ConnectionsManager.getInstance(launchActivity2.S).sendRequest(rycVar, new lz2(launchActivity2, this.e, this.f, l3, this.h, this.n, this.r, this.s, this.w, this.x, this.y, bundle2));
                    return;
                }
                return;
        }
    }

    public gd6(LaunchActivity launchActivity, Bundle bundle, Long l, int[] iArr, hc6 hc6Var, boolean z, f31 f31Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i) {
        this.b = launchActivity;
        this.c = bundle;
        this.d = l;
        this.H = iArr;
        this.e = hc6Var;
        this.f = z;
        this.h = f31Var;
        this.n = l2;
        this.r = num;
        this.s = num2;
        this.w = bArr;
        this.x = eVar;
        this.y = i;
    }
}
