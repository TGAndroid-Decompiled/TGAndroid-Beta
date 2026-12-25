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
public final class ebb implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        b61 Y;
        e j0;
        int i = 0;
        switch (this.a) {
            case 0:
                e T = LaunchActivity.T();
                if ((T instanceof b4d) && (j0 = ((b4d) T).j0()) != null) {
                    T = j0;
                }
                if (T != null) {
                    Y = b61.b0(T);
                } else {
                    Y = b61.Y();
                }
                u51 Q = Y.Q(2131624068, 36, uo6.M0(2131750094, null));
                Q.u = true;
                Q.j();
                return;
            case 1:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    ycd ycdVar = new ycd();
                    ufd ufdVar = ycdVar.r0;
                    if (ufdVar != null) {
                        ufdVar.b(false);
                    }
                    if (!ycdVar.o0) {
                        ycdVar.Q0 = true;
                    } else {
                        ycdVar.Q0 = false;
                        ycdVar.n0 = 1;
                        eu1 eu1Var = ycdVar.A0;
                        if (eu1Var != null) {
                            eu1Var.setPosition(1);
                        }
                    }
                    T2.presentFragment(ycdVar);
                    return;
                }
                return;
            case 2:
                sz0.APP_ERROR.a();
                return;
            case 3:
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(new eib());
                    return;
                }
                return;
            case 4:
                v28.f(yuc.w0).m(222, new Object[0]);
                return;
            case 5:
                cq7.g1().edit().putInt("storydualhint", cq7.g1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 6:
                jzb.x = null;
                return;
            case 7:
                SharedPreferences.Editor edit = cq7.g1().edit();
                m6c.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 8:
                SharedPreferences.Editor edit2 = cq7.g1().edit();
                m6c.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 9:
                d7c.N = false;
                d7c.B(false);
                return;
            case 10:
                jmc.X = null;
                HashMap hashMap = jmc.W;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    jmc.B((qh7) obj);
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
                z6d.b();
                return;
            case 13:
                a7d.d();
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
                gnd.i();
                return;
            default:
                if (z.a()) {
                    gnd.f.clear();
                    for (dnd dndVar : gnd.a.values()) {
                        mnd mndVar = dndVar.v;
                        if (mndVar != null && mndVar.e != null) {
                            mndVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (d5e.a) {
                    while (d5e.b == 0) {
                        d5e.a.wait();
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

    public ebb(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
