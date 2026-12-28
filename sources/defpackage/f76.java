package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class f76 implements Runnable {
    public final Object H;
    public final byte a = 1;
    public final LaunchActivity b;
    public final Bundle c;
    public final Long d;
    public final j66 e;
    public final boolean f;
    public final d21 h;
    public final Long n;
    public final Integer r;
    public final Integer s;
    public final byte[] w;
    public final e x;
    public final int y;

    public f76(LaunchActivity launchActivity, j66 j66Var, TLObject tLObject, boolean z, Long l, d21 d21Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.b = launchActivity;
        this.e = j66Var;
        this.H = tLObject;
        this.f = z;
        this.d = l;
        this.h = d21Var;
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
                j66 j66Var = this.e;
                TLObject tLObject = (TLObject) obj;
                String str = LaunchActivity.I1;
                try {
                    j66Var.run();
                } catch (Exception e) {
                    tg4.g(e, true);
                }
                boolean z = tLObject instanceof vad;
                LaunchActivity launchActivity = this.b;
                if (z) {
                    vad vadVar = (vad) tLObject;
                    if (!vadVar.chats.isEmpty()) {
                        gj7.w1(launchActivity.S).j4(vadVar.chats, false);
                        tub tubVar = vadVar.chats.get(0);
                        Long l = this.d;
                        if (tubVar != null && this.f && pe2.R(tubVar)) {
                            launchActivity.x0(Long.valueOf(-l.longValue()), null, this.h, null);
                        } else if (tubVar != null && tubVar.forum) {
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
                        if (eVar == null || gj7.w1(this.y).C(bundle, eVar, null, null)) {
                            ((ActionBarLayout) launchActivity.O()).S(new yv1(bundle));
                            return;
                        }
                        return;
                    }
                }
                launchActivity.G0(qk.E(launchActivity, ki6.M0(2131751377, null), ki6.M0(2131748534, null)));
                return;
            default:
                int[] iArr = (int[]) obj;
                String str2 = LaunchActivity.I1;
                LaunchActivity launchActivity2 = this.b;
                jr5 O = launchActivity2.O();
                Bundle bundle2 = this.c;
                if (!((ActionBarLayout) O).S(new yv1(bundle2))) {
                    uqd uqdVar = new uqd();
                    ?? tLObject2 = new TLObject();
                    Long l3 = this.d;
                    tLObject2.channel_id = l3.longValue();
                    uqdVar.id.add(tLObject2);
                    iArr[0] = ConnectionsManager.getInstance(launchActivity2.S).sendRequest(uqdVar, new rw2(launchActivity2, this.e, this.f, l3, this.h, this.n, this.r, this.s, this.w, this.x, this.y, bundle2));
                    return;
                }
                return;
        }
    }

    public f76(LaunchActivity launchActivity, Bundle bundle, Long l, int[] iArr, j66 j66Var, boolean z, d21 d21Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i) {
        this.b = launchActivity;
        this.c = bundle;
        this.d = l;
        this.H = iArr;
        this.e = j66Var;
        this.f = z;
        this.h = d21Var;
        this.n = l2;
        this.r = num;
        this.s = num2;
        this.w = bArr;
        this.x = eVar;
        this.y = i;
    }
}
