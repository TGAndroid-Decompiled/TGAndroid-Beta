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
public final class uk extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public uk(Object obj, byte b) {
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
                vk vkVar = (vk) this.b;
                vkVar.c.execute(new tk(vkVar, (byte) 2));
                return;
            case 1:
                ((xp) this.b).k();
                return;
            case 2:
                e10 e10Var = (e10) this.b;
                if (!isInitialStickyBroadcast()) {
                    e10Var.n(b10.b(context, intent, (y00) e10Var.w, (AudioDeviceInfo) e10Var.s, e10Var.m()));
                    return;
                }
                return;
            case 3:
                wj1 wj1Var = new wj1(this, (byte) 25);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((l52) this.b).K.postDelayed(wj1Var, 1000L);
                    return;
                } else {
                    wj1Var.run();
                    return;
                }
            case 4:
                ((ws3) this.b).g();
                return;
            case 5:
                if (o21.a) {
                    mf4.b("file system changed");
                }
                k75 k75Var = new k75(this, (byte) 19);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    bm.g3(k75Var, 1000L);
                    return;
                } else {
                    k75Var.run();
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
                bm.f3(new ry5(this, str, str2, (byte) 10));
                return;
            case 7:
                a.d.post(new l66(this, (byte) 10));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((h07) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = hre.a(intent)) != null) {
                    ((ru6) ((wr3) ((i47) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((fy2) this.b).b).execute(new sk7(this, context, (byte) 5));
                return;
            case 11:
                ((hh3) this.b).c();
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
                    lpb lpbVar = (lpb) this.b;
                    nm8 nm8Var = lpbVar.f;
                    if (nm8Var == null) {
                        nm8Var = lpbVar.e;
                    }
                    if (nm8Var != null) {
                        nm8Var.a.L0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
