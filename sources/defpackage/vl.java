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
                    k20Var.p(h20.b(context, intent, (e20) k20Var.w, (AudioDeviceInfo) k20Var.s, k20Var.o()));
                    return;
                }
                return;
            case 3:
                xq1 xq1Var = new xq1(this, (byte) 25);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((e72) this.b).N.postDelayed(xq1Var, 1000L);
                    return;
                } else {
                    xq1Var.run();
                    return;
                }
            case 4:
                ((gx3) this.b).g();
                return;
            case 5:
                if (e41.a) {
                    rk4.b("file system changed");
                }
                w85 w85Var = new w85(this, (byte) 27);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    cn.h3(w85Var, 1000L);
                    return;
                } else {
                    w85Var.run();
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
                cn.g3(new h56(this, str, str2, (byte) 12));
                return;
            case 7:
                a.d.post(new q46(this, (byte) 16));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((k77) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = j5f.a(intent)) != null) {
                    ((w17) ((sp4) ((lb7) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((u03) this.b).b).execute(new wq7(this, context, (byte) 16));
                return;
            case 11:
                ((kl3) this.b).c();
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
                    c0c c0cVar = (c0c) this.b;
                    lu8 lu8Var = c0cVar.f;
                    if (lu8Var == null) {
                        lu8Var = c0cVar.e;
                    }
                    if (lu8Var != null) {
                        lu8Var.a.F0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
