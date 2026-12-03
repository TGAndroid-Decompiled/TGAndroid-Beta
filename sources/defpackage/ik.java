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
public final class ik extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public ik(Object obj, byte b) {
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
                jk jkVar = (jk) this.b;
                jkVar.c.execute(new hk(jkVar, (byte) 2));
                return;
            case 1:
                ((lp) this.b).k();
                return;
            case 2:
                u00 u00Var = (u00) this.b;
                if (!isInitialStickyBroadcast()) {
                    u00Var.n(r00.b(context, intent, (o00) u00Var.w, (AudioDeviceInfo) u00Var.s, u00Var.m()));
                    return;
                }
                return;
            case 3:
                cp1 cp1Var = new cp1(this, (byte) 23);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((d52) this.b).K.postDelayed(cp1Var, 1000L);
                    return;
                } else {
                    cp1Var.run();
                    return;
                }
            case 4:
                ((ns3) this.b).g();
                return;
            case 5:
                if (e21.a) {
                    ve4.b("file system changed");
                }
                sc5 sc5Var = new sc5(this, (byte) 14);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    pl.f3(sc5Var, 1000L);
                    return;
                } else {
                    sc5Var.run();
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
                pl.e3(new qw5(this, str, str2, (byte) 10));
                return;
            case 7:
                a.d.post(new rc6(this, (byte) 5));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((my6) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = toe.a(intent)) != null) {
                    ((ws6) ((do4) ((o27) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((wx2) this.b).b).execute(new hd7(this, context, (byte) 29));
                return;
            case 11:
                ((xg3) this.b).c();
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
