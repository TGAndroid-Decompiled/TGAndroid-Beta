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
public final class vl extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public vl(Object obj, byte b) {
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
                wl wlVar = (wl) this.b;
                wlVar.c.execute(new ul(wlVar, (byte) 2));
                return;
            case 1:
                ((zq) this.b).k();
                return;
            case 2:
                k20 k20Var = (k20) this.b;
                if (!isInitialStickyBroadcast()) {
                    k20Var.o(h20.b(context, intent, (e20) k20Var.w, (AudioDeviceInfo) k20Var.s, k20Var.n()));
                    return;
                }
                return;
            case 3:
                zq1 zq1Var = new zq1(this, (byte) 24);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((g72) this.b).N.postDelayed(zq1Var, 1000L);
                    return;
                } else {
                    zq1Var.run();
                    return;
                }
            case 4:
                ((ix3) this.b).g();
                return;
            case 5:
                if (g41.a) {
                    tk4.b("file system changed");
                }
                rb5 rb5Var = new rb5(this, (byte) 25);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    cn.h3(rb5Var, 1000L);
                    return;
                } else {
                    rb5Var.run();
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
                cn.g3(new k56(this, str, str2, (byte) 12));
                return;
            case 7:
                a.d.post(new u46(this, (byte) 14));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((z77) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = n6f.a(intent)) != null) {
                    ((k27) ((up4) ((ac7) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((w03) this.b).b).execute(new ar7(this, context, (byte) 17));
                return;
            case 11:
                ((ml3) this.b).c();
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
                    j1c j1cVar = (j1c) this.b;
                    lv8 lv8Var = j1cVar.f;
                    if (lv8Var == null) {
                        lv8Var = j1cVar.e;
                    }
                    if (lv8Var != null) {
                        lv8Var.a.F0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
