package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.media.AudioDeviceInfo;
import android.view.KeyEvent;
import j$.util.Objects;
import java.util.concurrent.Executor;
import org.telegram.messenger.a;
public final class vk extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public vk(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void onReceive(Context context, Intent intent) {
        String str;
        String str2;
        KeyEvent a;
        switch (this.a) {
            case 0:
                wk wkVar = (wk) this.b;
                wkVar.c.execute(new uk(wkVar, (byte) 2));
                return;
            case 1:
                ((zp) this.b).k();
                return;
            case 2:
                k10 k10Var = (k10) this.b;
                if (!isInitialStickyBroadcast()) {
                    k10Var.n(h10.b(context, intent, (e10) k10Var.w, (AudioDeviceInfo) k10Var.s, k10Var.m()));
                    return;
                }
                return;
            case 3:
                fq1 fq1Var = new fq1(this, (byte) 22);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((j62) this.b).N.postDelayed(fq1Var, 1000L);
                    return;
                } else {
                    fq1Var.run();
                    return;
                }
            case 4:
                ((bw3) this.b).g();
                return;
            case 5:
                if (g31.a) {
                    pj4.b("file system changed");
                }
                ff5 ff5Var = new ff5(this, (byte) 19);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    cm.g3(ff5Var, 1000L);
                    return;
                } else {
                    ff5Var.run();
                    return;
                }
            case 6:
                if (intent.getStringExtra("mode") != null) {
                    str = intent.getStringExtra("mode");
                } else {
                    str = "toggle";
                }
                if (intent.getStringExtra("style") != null) {
                    str2 = intent.getStringExtra("style");
                } else {
                    str2 = "reveal";
                }
                cm.f3(new t46(this, str, str2, (byte) 10));
                return;
            case 7:
                a.d.post(new nd6(this, (byte) 8));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((o67) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = a4f.a(intent)) != null) {
                    ((z07) ((br4) ((na7) this.b).p.b).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((uz2) this.b).b).execute(new dq7(this, context, (byte) 15));
                return;
            case 11:
                ((hk3) this.b).c();
                return;
            case 12:
                try {
                    ((IntentSender) this.b).sendIntent(context, 0, null, null, null);
                    return;
                } catch (IntentSender.SendIntentException unused) {
                    return;
                }
            default:
                if ("org.telegram.utils.pip.ACTION".equals(intent.getAction())) {
                    hzb hzbVar = (hzb) this.b;
                    zt8 zt8Var = hzbVar.f;
                    if (zt8Var == null) {
                        zt8Var = hzbVar.e;
                    }
                    if (zt8Var != null) {
                        zt8Var.a.z0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
