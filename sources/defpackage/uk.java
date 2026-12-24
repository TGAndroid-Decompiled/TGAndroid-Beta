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
                ((yp) this.b).k();
                return;
            case 2:
                f10 f10Var = (f10) this.b;
                if (!isInitialStickyBroadcast()) {
                    f10Var.n(c10.b(context, intent, (z00) f10Var.w, (AudioDeviceInfo) f10Var.s, f10Var.m()));
                    return;
                }
                return;
            case 3:
                ep1 ep1Var = new ep1(this, (byte) 23);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((b52) this.b).K.postDelayed(ep1Var, 1000L);
                    return;
                } else {
                    ep1Var.run();
                    return;
                }
            case 4:
                ((ot3) this.b).g();
                return;
            case 5:
                if (l21.a) {
                    zf4.b("file system changed");
                }
                ya5 ya5Var = new ya5(this, (byte) 19);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    bm.h3(ya5Var, 1000L);
                    return;
                } else {
                    ya5Var.run();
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
                bm.g3(new sz5(this, str, str2, (byte) 11));
                return;
            case 7:
                a.d.post(new v86(this, (byte) 8));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((z17) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = lwe.a(intent)) != null) {
                    ((hw6) ((pr4) ((z57) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((ly2) this.b).b).execute(new im7(this, context, (byte) 7));
                return;
            case 11:
                ((qh3) this.b).c();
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
                    ltb ltbVar = (ltb) this.b;
                    zo8 zo8Var = ltbVar.f;
                    if (zo8Var == null) {
                        zo8Var = ltbVar.e;
                    }
                    if (zo8Var != null) {
                        zo8Var.a.z0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
