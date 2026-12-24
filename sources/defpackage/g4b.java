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
public final class g4b implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        j41 Y;
        e c0;
        int i = 0;
        switch (this.a) {
            case 0:
                e T = LaunchActivity.T();
                if ((T instanceof bwc) && (c0 = ((bwc) T).c0()) != null) {
                    T = c0;
                }
                if (T != null) {
                    Y = j41.b0(T);
                } else {
                    Y = j41.Y();
                }
                b41 Q = Y.Q(2131624054, 36, wi6.M0(2131750128, null));
                Q.u = true;
                Q.j();
                return;
            case 1:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    s4d s4dVar = new s4d();
                    m7d m7dVar = s4dVar.o0;
                    if (m7dVar != null) {
                        m7dVar.b(false);
                    }
                    if (!s4dVar.l0) {
                        s4dVar.N0 = true;
                    } else {
                        s4dVar.N0 = false;
                        s4dVar.k0 = 1;
                        ks1 ks1Var = s4dVar.x0;
                        if (ks1Var != null) {
                            ks1Var.setPosition(1);
                        }
                    }
                    T2.presentFragment(s4dVar);
                    return;
                }
                return;
            case 2:
                cy0.APP_ERROR.a();
                return;
            case 3:
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(new fbb());
                    return;
                }
                return;
            case 4:
                xw7.f(znc.t0).m(222, new Object[0]);
                return;
            case 5:
                pk7.e1().edit().putInt("storydualhint", pk7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 6:
                tsb.x = null;
                return;
            case 7:
                SharedPreferences.Editor edit = pk7.e1().edit();
                wzb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 8:
                SharedPreferences.Editor edit2 = pk7.e1().edit();
                wzb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 9:
                p0c.N = false;
                p0c.B(false);
                return;
            case 10:
                tfc.X = null;
                HashMap hashMap = tfc.W;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    tfc.B((fc7) obj);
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
                yyc.b();
                return;
            case 13:
                zyc.b();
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
                PhotoViewer.s0().C(false, false);
                return;
            case 22:
                return;
            case 23:
                break;
            case 24:
                zed.i();
                return;
            default:
                if (z.a()) {
                    zed.f.clear();
                    for (wed wedVar : zed.a.values()) {
                        ffd ffdVar = wedVar.v;
                        if (ffdVar != null && ffdVar.e != null) {
                            ffdVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (vwd.a) {
                    while (vwd.b == 0) {
                        vwd.a.wait();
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

    public g4b(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
