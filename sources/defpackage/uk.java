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
                e10 e10Var = (e10) this.b;
                if (!isInitialStickyBroadcast()) {
                    e10Var.n(b10.b(context, intent, (y00) e10Var.w, (AudioDeviceInfo) e10Var.s, e10Var.m()));
                    return;
                }
                return;
            case 3:
                hp1 hp1Var = new hp1(this, (byte) 23);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((h52) this.b).K.postDelayed(hp1Var, 1000L);
                    return;
                } else {
                    hp1Var.run();
                    return;
                }
            case 4:
                ((it3) this.b).g();
                return;
            case 5:
                if (o21.a) {
                    zf4.b("file system changed");
                }
                ub5 ub5Var = new ub5(this, (byte) 18);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    bm.g3(ub5Var, 1000L);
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
                bm.f3(new pz5(this, str, str2, (byte) 9));
                return;
            case 7:
                a.d.post(new d86(this, (byte) 9));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((q07) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = tse.a(intent)) != null) {
                    ((av6) ((ul4) ((r47) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((oy2) this.b).b).execute(new cl7(this, context, (byte) 4));
                return;
            case 11:
                ((sh3) this.b).c();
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
                    sqb sqbVar = (sqb) this.b;
                    dn8 dn8Var = sqbVar.f;
                    if (dn8Var == null) {
                        dn8Var = sqbVar.e;
                    }
                    if (dn8Var != null) {
                        dn8Var.a.D2(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
