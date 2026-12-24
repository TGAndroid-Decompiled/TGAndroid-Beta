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
public final class ccb implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        d61 Y;
        e j0;
        int i = 0;
        switch (this.a) {
            case 0:
                e T = LaunchActivity.T();
                if ((T instanceof m5d) && (j0 = ((m5d) T).j0()) != null) {
                    T = j0;
                }
                if (T != null) {
                    Y = d61.b0(T);
                } else {
                    Y = d61.Y();
                }
                w51 Q = Y.Q(2131624068, 36, xo6.M0(2131750095, null));
                Q.u = true;
                Q.j();
                return;
            case 1:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    ied iedVar = new ied();
                    chd chdVar = iedVar.r0;
                    if (chdVar != null) {
                        chdVar.b(false);
                    }
                    if (!iedVar.o0) {
                        iedVar.Q0 = true;
                    } else {
                        iedVar.Q0 = false;
                        iedVar.n0 = 1;
                        gu1 gu1Var = iedVar.A0;
                        if (gu1Var != null) {
                            gu1Var.setPosition(1);
                        }
                    }
                    T2.presentFragment(iedVar);
                    return;
                }
                return;
            case 2:
                tz0.APP_ERROR.a();
                return;
            case 3:
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(new djb());
                    return;
                }
                return;
            case 4:
                j38.f(hwc.w0).m(222, new Object[0]);
                return;
            case 5:
                pq7.f1().edit().putInt("storydualhint", pq7.f1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 6:
                q0c.x = null;
                return;
            case 7:
                SharedPreferences.Editor edit = pq7.f1().edit();
                t7c.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 8:
                SharedPreferences.Editor edit2 = pq7.f1().edit();
                t7c.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 9:
                l8c.N = false;
                l8c.B(false);
                return;
            case 10:
                rnc.X = null;
                HashMap hashMap = rnc.W;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    rnc.B((fi7) obj);
                }
                hashMap.clear();
                return;
            case 11:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 12:
                k8d.b();
                return;
            case 13:
                l8d.d();
                return;
            case 14:
                VoIPPreNotificationService.d();
                return;
            case 15:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 16:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 17:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 18:
                VoIPService.lambda$onDestroy$94();
                return;
            case 19:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 20:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 21:
                PhotoViewer.r0().C(false, false);
                return;
            case 22:
                return;
            case 23:
                break;
            case 24:
                ood.i();
                return;
            default:
                if (z.a()) {
                    ood.f.clear();
                    for (lod lodVar : ood.a.values()) {
                        wod wodVar = lodVar.v;
                        if (wodVar != null && wodVar.e != null) {
                            wodVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (k6e.a) {
                    while (k6e.b == 0) {
                        k6e.a.wait();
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

    public ccb(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
