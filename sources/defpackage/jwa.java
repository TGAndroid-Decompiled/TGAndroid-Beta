package defpackage;

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;
public final class jwa implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        e31 Y;
        e b0;
        int i = 0;
        switch (this.a) {
            case 0:
                e S = LaunchActivity.S();
                if ((S instanceof hmc) && (b0 = ((hmc) S).b0()) != null) {
                    S = b0;
                }
                if (S != null) {
                    Y = e31.b0(S);
                } else {
                    Y = e31.Y();
                }
                w21 Q = Y.Q(2131624052, 36, xd6.M0(2131750167, null));
                Q.u = true;
                Q.j();
                return;
            case 1:
                yw0.APP_ERROR.a();
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new h3b());
                    return;
                }
                return;
            case 3:
                lq7.f(wec.t0).m(217, new Object[0]);
                return;
            case 4:
                ef7.e1().edit().putInt("storydualhint", ef7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 5:
                dkb.y = null;
                return;
            case 6:
                SharedPreferences.Editor edit = ef7.e1().edit();
                frb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 7:
                SharedPreferences.Editor edit2 = ef7.e1().edit();
                frb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 8:
                xrb.N = false;
                xrb.E(false);
                return;
            case 9:
                s6c.W = null;
                HashMap hashMap = s6c.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    s6c.B((a77) obj);
                }
                hashMap.clear();
                return;
            case 10:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 11:
                fpc.b();
                return;
            case 12:
                gpc.c();
                return;
            case 13:
                VoIPPreNotificationService.d();
                return;
            case 14:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 15:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 16:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 17:
                VoIPService.lambda$onDestroy$94();
                return;
            case 18:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 19:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 20:
                PhotoViewer.r0().z(false, false);
                return;
            case 21:
                return;
            case 22:
                break;
            case 23:
                z4d.i();
                return;
            default:
                if (z.a()) {
                    z4d.f.clear();
                    for (w4d w4dVar : z4d.a.values()) {
                        f5d f5dVar = w4dVar.v;
                        if (f5dVar != null && f5dVar.e != null) {
                            f5dVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (ymd.a) {
                    while (ymd.b == 0) {
                        ymd.a.wait();
                    }
                }
                long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
                if (nativeHeapAllocatedSize > 419430400) {
                    Log.e("WidgetEngine", "native heap " + (nativeHeapAllocatedSize >> 20) + " MB, over 400 MB: the engine stops");
                    WidgetEngineService.exitNow(1);
                }
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public jwa(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
