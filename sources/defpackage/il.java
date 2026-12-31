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
public final class il extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public il(Object obj, byte b) {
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
                jl jlVar = (jl) this.b;
                jlVar.c.execute(new hl(jlVar, (byte) 2));
                return;
            case 1:
                ((mq) this.b).k();
                return;
            case 2:
                o10 o10Var = (o10) this.b;
                if (!isInitialStickyBroadcast()) {
                    o10Var.p(l10.b(context, intent, (i10) o10Var.w, (AudioDeviceInfo) o10Var.s, o10Var.o()));
                    return;
                }
                return;
            case 3:
                ro1 ro1Var = new ro1(this, (byte) 25);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((y32) this.b).N.postDelayed(ro1Var, 1000L);
                    return;
                } else {
                    ro1Var.run();
                    return;
                }
            case 4:
                ((ls3) this.b).g();
                return;
            case 5:
                if (n21.a) {
                    qe4.b("file system changed");
                }
                u65 u65Var = new u65(this, (byte) 24);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    pm.i3(u65Var, 1000L);
                    return;
                } else {
                    u65Var.run();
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
                pm.h3(new vv5(this, str, str2, (byte) 13));
                return;
            case 7:
                a.d.post(new zv5(this, (byte) 15));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((fy6) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = xsh.a(intent)) != null) {
                    ((os6) ((bn3) ((g27) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((hw2) this.b).b).execute(new zf7(this, context, (byte) 19));
                return;
            case 11:
                ((rg3) this.b).c();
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
                    akb akbVar = (akb) this.b;
                    vj8 vj8Var = akbVar.f;
                    if (vj8Var == null) {
                        vj8Var = akbVar.e;
                    }
                    if (vj8Var != null) {
                        vj8Var.a.z0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
