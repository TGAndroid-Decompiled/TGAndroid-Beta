package defpackage;

import android.os.Bundle;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class d46 implements Runnable {
    public final Object H;
    public final byte a = 1;
    public final LaunchActivity b;
    public final Bundle c;
    public final Long d;
    public final b36 e;
    public final boolean f;
    public final t11 h;
    public final Long n;
    public final Integer r;
    public final Integer s;
    public final byte[] w;
    public final e x;
    public final int y;

    public d46(LaunchActivity launchActivity, b36 b36Var, TLObject tLObject, boolean z, Long l, t11 t11Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i, Bundle bundle) {
        this.b = launchActivity;
        this.e = b36Var;
        this.H = tLObject;
        this.f = z;
        this.d = l;
        this.h = t11Var;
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
                b36 b36Var = this.e;
                TLObject tLObject = (TLObject) obj;
                String str = LaunchActivity.I1;
                try {
                    b36Var.run();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                boolean z = tLObject instanceof wld;
                LaunchActivity launchActivity = this.b;
                if (z) {
                    wld wldVar = (wld) tLObject;
                    if (!wldVar.chats.isEmpty()) {
                        gg7.w1(launchActivity.S).h4(wldVar.chats, false);
                        iqb iqbVar = wldVar.chats.get(0);
                        Long l = this.d;
                        if (iqbVar != null && this.f && gd2.R(iqbVar)) {
                            launchActivity.x0(Long.valueOf(-l.longValue()), null, this.h, null);
                        } else if (iqbVar != null && iqbVar.forum) {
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
                        if (eVar == null || gg7.w1(this.y).C(bundle, eVar, null, null)) {
                            ((ActionBarLayout) launchActivity.O()).S(new wu1(bundle));
                            return;
                        }
                        return;
                    }
                }
                launchActivity.G0(sk.E(launchActivity, rf6.M0(2131751377, null), rf6.M0(2131748531, null)));
                return;
            default:
                int[] iArr = (int[]) obj;
                String str2 = LaunchActivity.I1;
                LaunchActivity launchActivity2 = this.b;
                fo5 O = launchActivity2.O();
                Bundle bundle2 = this.c;
                if (!((ActionBarLayout) O).S(new wu1(bundle2))) {
                    r2e r2eVar = new r2e();
                    ?? tLObject2 = new TLObject();
                    Long l3 = this.d;
                    tLObject2.channel_id = l3.longValue();
                    r2eVar.id.add(tLObject2);
                    iArr[0] = ConnectionsManager.getInstance(launchActivity2.S).sendRequest(r2eVar, new dv2(launchActivity2, this.e, this.f, l3, this.h, this.n, this.r, this.s, this.w, this.x, this.y, bundle2));
                    return;
                }
                return;
        }
    }

    public d46(LaunchActivity launchActivity, Bundle bundle, Long l, int[] iArr, b36 b36Var, boolean z, t11 t11Var, Long l2, Integer num, Integer num2, byte[] bArr, e eVar, int i) {
        this.b = launchActivity;
        this.c = bundle;
        this.d = l;
        this.H = iArr;
        this.e = b36Var;
        this.f = z;
        this.h = t11Var;
        this.n = l2;
        this.r = num;
        this.s = num2;
        this.w = bArr;
        this.x = eVar;
        this.y = i;
    }
}
