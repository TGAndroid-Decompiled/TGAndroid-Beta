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
public final class gl extends BroadcastReceiver {
    public final byte a;
    public final Object b;

    public gl(Object obj, byte b) {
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
                hl hlVar = (hl) this.b;
                hlVar.c.execute(new fl(hlVar, (byte) 2));
                return;
            case 1:
                ((kq) this.b).k();
                return;
            case 2:
                t10 t10Var = (t10) this.b;
                if (!isInitialStickyBroadcast()) {
                    t10Var.p(q10.b(context, intent, (n10) t10Var.w, (AudioDeviceInfo) t10Var.s, t10Var.o()));
                    return;
                }
                return;
            case 3:
                jp1 jp1Var = new jp1(this, (byte) 25);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    ((c52) this.b).N.postDelayed(jp1Var, 1000L);
                    return;
                } else {
                    jp1Var.run();
                    return;
                }
            case 4:
                ((bu3) this.b).g();
                return;
            case 5:
                if (z21.a) {
                    ug4.b("file system changed");
                }
                s45 s45Var = new s45(this, (byte) 27);
                if ("android.intent.action.MEDIA_UNMOUNTED".equals(intent.getAction())) {
                    nm.i3(s45Var, 1000L);
                    return;
                } else {
                    s45Var.run();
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
                nm.h3(new hz5(this, str, str2, (byte) 13));
                return;
            case 7:
                a.d.post(new yy5(this, (byte) 18));
                return;
            case 8:
                if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                    ((c27) this.b).dismiss();
                    return;
                }
                return;
            case 9:
                if (Objects.equals(intent.getAction(), "android.intent.action.MEDIA_BUTTON") && (a = lkh.a(intent)) != null) {
                    ((mw6) ((cf3) ((d67) this.b).p.c).b).a.dispatchMediaButtonEvent(a);
                    return;
                }
                return;
            case 10:
                ((Executor) ((wx2) this.b).b).execute(new fk7(this, context, (byte) 19));
                return;
            case 11:
                ((ji3) this.b).c();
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
                    lrb lrbVar = (lrb) this.b;
                    po8 po8Var = lrbVar.f;
                    if (po8Var == null) {
                        po8Var = lrbVar.e;
                    }
                    if (po8Var != null) {
                        po8Var.a.m0(intent.getIntExtra("action_id", -1));
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
