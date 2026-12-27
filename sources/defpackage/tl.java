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
public final class tl extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public tl(Object obj, byte b) {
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
                ul ulVar = (ul) this.b;
                ulVar.c.execute(new sl(ulVar, (byte) 2));
                return;
            case 1:
                ((xq) this.b).k();
                return;
            case 2:
                i20 i20Var = (i20) this.b;
                if (!isInitialStickyBroadcast()) {
                    i20Var.p(f20.b(context, intent, (c20) i20Var.w, (AudioDeviceInfo) i20Var.s, i20Var.o()));
                    return;
                }
                return;
            case 3:
                tq1 tq1Var = new tq1(this, (byte) 25);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((z62) this.b).N.postDelayed(tq1Var, 1000L);
                    return;
                } else {
                    tq1Var.run();
                    return;
                }
            case 4:
                ((cx3) this.b).g();
                return;
            case 5:
                if (a41.a) {
                    mk4.b("file system changed");
                }
                lb5 lb5Var = new lb5(this, (byte) 25);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    an.i3(lb5Var, 1000L);
                    return;
                } else {
                    lb5Var.run();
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
                an.h3(new c56(this, str, str2, (byte) 12));
                return;
            case 7:
                a.d.post(new m46(this, (byte) 14));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((s77) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = ypg.a(intent)) != null) {
                    ((d27) ((zo4) ((sb7) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((o03) this.b).b).execute(new vq7(this, context, (byte) 17));
                return;
            case 11:
                ((fl3) this.b).c();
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
                    c1c c1cVar = (c1c) this.b;
                    hv8 hv8Var = c1cVar.f;
                    if (hv8Var == null) {
                        hv8Var = c1cVar.e;
                    }
                    if (hv8Var != null) {
                        hv8Var.a.H0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
