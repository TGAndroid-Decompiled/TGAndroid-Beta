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
public final class ak extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public ak(Object obj, byte b) {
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
                bk bkVar = (bk) this.b;
                bkVar.c.execute(new zj(bkVar, (byte) 2));
                return;
            case 1:
                ((yo) this.b).k();
                return;
            case 2:
                uz uzVar = (uz) this.b;
                if (!isInitialStickyBroadcast()) {
                    uzVar.k(rz.b(context, intent, (nz) uzVar.w, (AudioDeviceInfo) uzVar.s, uzVar.j()));
                    return;
                }
                return;
            case 3:
                io1 io1Var = new io1(this, (byte) 21);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((z32) this.b).r.postDelayed(io1Var, 1000L);
                    return;
                } else {
                    io1Var.run();
                    return;
                }
            case 4:
                ((yq3) this.b).g();
                return;
            case 5:
                if (g11.a) {
                    ed4.b("file system changed");
                }
                ub5 ub5Var = new ub5(this, (byte) 12);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    hl.e3(ub5Var, 1000L);
                    return;
                } else {
                    ub5Var.run();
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
                hl.d3(new ou5(this, str, str2, (byte) 11));
                return;
            case 7:
                a.d.post(new hb6(this, (byte) 3));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((vw6) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = pme.a(intent)) != null) {
                    ((er6) ((bj4) ((v07) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((jw2) this.b).b).execute(new ya7(this, context, (byte) 29));
                return;
            case 11:
                ((kf3) this.b).c();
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
                    vkb vkbVar = (vkb) this.b;
                    wh8 wh8Var = vkbVar.f;
                    if (wh8Var == null) {
                        wh8Var = vkbVar.e;
                    }
                    if (wh8Var != null) {
                        wh8Var.a.B0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
