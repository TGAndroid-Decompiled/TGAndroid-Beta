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
public final class ok extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public ok(Object obj, byte b) {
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
                pk pkVar = (pk) this.b;
                pkVar.c.execute(new nk(pkVar, (byte) 2));
                return;
            case 1:
                ((qp) this.b).k();
                return;
            case 2:
                z00 z00Var = (z00) this.b;
                if (!isInitialStickyBroadcast()) {
                    z00Var.n(w00.b(context, intent, (t00) z00Var.w, (AudioDeviceInfo) z00Var.s, z00Var.m()));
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
                ((ss3) this.b).g();
                return;
            case 5:
                if (j21.a) {
                    if4.b("file system changed");
                }
                dd5 dd5Var = new dd5(this, (byte) 15);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ul.f3(dd5Var, 1000L);
                    return;
                } else {
                    dd5Var.run();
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
                ul.e3(new dx5(this, str, str2, (byte) 11));
                return;
            case 7:
                a.d.post(new pa6(this, (byte) 6));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((cz6) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = oqe.a(intent)) != null) {
                    ((mt6) ((kt4) ((e37) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((ay2) this.b).b).execute(new sj7(this, context, (byte) 2));
                return;
            case 11:
                ((ch3) this.b).c();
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
                    pob pobVar = (pob) this.b;
                    gl8 gl8Var = pobVar.f;
                    if (gl8Var == null) {
                        gl8Var = pobVar.e;
                    }
                    if (gl8Var != null) {
                        gl8Var.a.L0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
