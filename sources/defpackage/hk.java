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
public final class hk extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public hk(Object obj, byte b) {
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
                ik ikVar = (ik) this.b;
                ikVar.c.execute(new gk(ikVar, (byte) 2));
                return;
            case 1:
                ((kp) this.b).k();
                return;
            case 2:
                t00 t00Var = (t00) this.b;
                if (!isInitialStickyBroadcast()) {
                    t00Var.n(q00.b(context, intent, (n00) t00Var.w, (AudioDeviceInfo) t00Var.s, t00Var.m()));
                    return;
                }
                return;
            case 3:
                ap1 ap1Var = new ap1(this, (byte) 23);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((c52) this.b).K.postDelayed(ap1Var, 1000L);
                    return;
                } else {
                    ap1Var.run();
                    return;
                }
            case 4:
                ((ms3) this.b).g();
                return;
            case 5:
                if (d21.a) {
                    ve4.b("file system changed");
                }
                rc5 rc5Var = new rc5(this, (byte) 14);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ol.e3(rc5Var, 1000L);
                    return;
                } else {
                    rc5Var.run();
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
                ol.d3(new pw5(this, str, str2, (byte) 10));
                return;
            case 7:
                a.d.post(new qc6(this, (byte) 5));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((ly6) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = uoe.a(intent)) != null) {
                    ((vs6) ((co4) ((n27) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((vx2) this.b).b).execute(new wc7(this, context, (byte) 29));
                return;
            case 11:
                ((wg3) this.b).c();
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
                    umb umbVar = (umb) this.b;
                    sj8 sj8Var = umbVar.f;
                    if (sj8Var == null) {
                        sj8Var = umbVar.e;
                    }
                    if (sj8Var != null) {
                        sj8Var.a.C0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
