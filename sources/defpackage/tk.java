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
public final class tk extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public tk(Object obj, byte b) {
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
                uk ukVar = (uk) this.b;
                ukVar.c.execute(new sk(ukVar, (byte) 2));
                return;
            case 1:
                ((xp) this.b).k();
                return;
            case 2:
                d10 d10Var = (d10) this.b;
                if (!isInitialStickyBroadcast()) {
                    d10Var.n(a10.b(context, intent, (x00) d10Var.w, (AudioDeviceInfo) d10Var.s, d10Var.m()));
                    return;
                }
                return;
            case 3:
                jp1 jp1Var = new jp1(this, (byte) 23);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((h52) this.b).K.postDelayed(jp1Var, 1000L);
                    return;
                } else {
                    jp1Var.run();
                    return;
                }
            case 4:
                ((us3) this.b).g();
                return;
            case 5:
                if (o21.a) {
                    lf4.b("file system changed");
                }
                cb5 cb5Var = new cb5(this, (byte) 17);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    am.g3(cb5Var, 1000L);
                    return;
                } else {
                    cb5Var.run();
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
                am.f3(new ty5(this, str, str2, (byte) 9));
                return;
            case 7:
                a.d.post(new s76(this, (byte) 8));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((vz6) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = zqe.a(intent)) != null) {
                    ((fu6) ((dd3) ((w37) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((cy2) this.b).b).execute(new fk7(this, context, (byte) 5));
                return;
            case 11:
                ((gh3) this.b).c();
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
                    hpb hpbVar = (hpb) this.b;
                    dm8 dm8Var = hpbVar.f;
                    if (dm8Var == null) {
                        dm8Var = hpbVar.e;
                    }
                    if (dm8Var != null) {
                        dm8Var.a.L0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
