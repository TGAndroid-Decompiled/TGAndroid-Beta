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
public final class al extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public al(Object obj, byte b) {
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
                bl blVar = (bl) this.b;
                blVar.c.execute(new zk(blVar, (byte) 2));
                return;
            case 1:
                ((yp) this.b).k();
                return;
            case 2:
                u00 u00Var = (u00) this.b;
                if (!isInitialStickyBroadcast()) {
                    u00Var.l(r00.b(context, intent, (o00) u00Var.w, (AudioDeviceInfo) u00Var.s, u00Var.k()));
                    return;
                }
                return;
            case 3:
                zo1 zo1Var = new zo1(this, (byte) 23);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((v42) this.b).r.postDelayed(zo1Var, 1000L);
                    return;
                } else {
                    zo1Var.run();
                    return;
                }
            case 4:
                ((sr3) this.b).g();
                return;
            case 5:
                if (f21.a) {
                    fd4.b("file system changed");
                }
                na5 na5Var = new na5(this, (byte) 15);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    hm.d3(na5Var, 1000L);
                    return;
                } else {
                    na5Var.run();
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
                hm.c3(new gu5(this, str, str2, (byte) 11));
                return;
            case 7:
                a.d.post(new z76(this, (byte) 6));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((mw6) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = ile.a(intent)) != null) {
                    ((vq6) ((dj4) ((n07) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((ex2) this.b).b).execute(new sa7(this, context, (byte) 29));
                return;
            case 11:
                ((gg3) this.b).c();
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
                    yjb yjbVar = (yjb) this.b;
                    xg8 xg8Var = yjbVar.f;
                    if (xg8Var == null) {
                        xg8Var = yjbVar.e;
                    }
                    if (xg8Var != null) {
                        xg8Var.a.B0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
