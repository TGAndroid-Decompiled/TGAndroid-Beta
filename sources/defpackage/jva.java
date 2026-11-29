package defpackage;

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;
public final class jva implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        d41 Y;
        e c0;
        switch (this.a) {
            case 0:
                e S = LaunchActivity.S();
                if ((S instanceof klc) && (c0 = ((klc) S).c0()) != null) {
                    S = c0;
                }
                if (S != null) {
                    Y = d41.b0(S);
                } else {
                    Y = d41.Y();
                }
                v31 Q = Y.Q(2131624052, 36, nd6.M0(2131750143, null));
                Q.u = true;
                Q.j();
                return;
            case 1:
                xx0.APP_ERROR.a();
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    S2.presentFragment(new h2b());
                    return;
                }
                return;
            case 3:
                op7.f(aec.t0).m(217, new Object[0]);
                return;
            case 4:
                ye7.f1().edit().putInt("storydualhint", ye7.f1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 5:
                gjb.y = null;
                return;
            case 6:
                SharedPreferences.Editor edit = ye7.f1().edit();
                iqb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 7:
                SharedPreferences.Editor edit2 = ye7.f1().edit();
                iqb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 8:
                brb.N = false;
                brb.E(false);
                return;
            case 9:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 10:
                hoc.b();
                return;
            case 11:
                ioc.c();
                return;
            case 12:
                VoIPPreNotificationService.d();
                return;
            case 13:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 14:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 15:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 16:
                VoIPService.lambda$onDestroy$94();
                return;
            case 17:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 18:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 19:
                PhotoViewer.r0().z(false, false);
                return;
            case 20:
                return;
            case 21:
                break;
            case 22:
                r3d.i();
                return;
            default:
                if (z.a()) {
                    r3d.f.clear();
                    for (o3d o3dVar : r3d.a.values()) {
                        y3d y3dVar = o3dVar.v;
                        if (y3dVar != null && y3dVar.e != null) {
                            y3dVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (qld.a) {
                    while (qld.b == 0) {
                        qld.a.wait();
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

    public jva(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
