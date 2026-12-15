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
public final class jxa implements Runnable {
    public final byte a;

    public jxa(byte b) {
        this.a = b;
    }

    @Override
    public final void run() {
        m41 Y;
        e d0;
        int i = 0;
        switch (this.a) {
            case 0:
                return;
            case 1:
                e S = LaunchActivity.S();
                if ((S instanceof usc) && (d0 = ((usc) S).d0()) != null) {
                    S = d0;
                }
                if (S != null) {
                    Y = m41.b0(S);
                } else {
                    Y = m41.Y();
                }
                e41 Q = Y.Q(2131624053, 36, ki6.M0(2131750165, null));
                Q.u = true;
                Q.j();
                return;
            case 2:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    m1d m1dVar = new m1d();
                    g4d g4dVar = m1dVar.o0;
                    if (g4dVar != null) {
                        g4dVar.b(false);
                    }
                    if (!m1dVar.l0) {
                        m1dVar.N0 = true;
                    } else {
                        m1dVar.N0 = false;
                        m1dVar.k0 = 1;
                        rs1 rs1Var = m1dVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    }
                    S2.presentFragment(m1dVar);
                    return;
                }
                return;
            case 3:
                gy0.APP_ERROR.a();
                return;
            case 4:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new m9b());
                    return;
                }
                return;
            case 5:
                uv7.f(ilc.t0).m(219, new Object[0]);
                return;
            case 6:
                oj7.e1().edit().putInt("storydualhint", oj7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 7:
                nqb.y = null;
                return;
            case 8:
                SharedPreferences.Editor edit = oj7.e1().edit();
                pxb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 9:
                SharedPreferences.Editor edit2 = oj7.e1().edit();
                pxb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 10:
                gyb.N = false;
                gyb.B(false);
                return;
            case 11:
                edc.W = null;
                HashMap hashMap = edc.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    edc.B((db7) obj);
                }
                hashMap.clear();
                return;
            case 12:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 13:
                rvc.b();
                return;
            case 14:
                svc.b();
                return;
            case 15:
                VoIPPreNotificationService.d();
                return;
            case 16:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 17:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 18:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 19:
                VoIPService.lambda$onDestroy$94();
                return;
            case 20:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 21:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 22:
                PhotoViewer.r0().A(false, false);
                return;
            case 23:
                return;
            case 24:
                break;
            case 25:
                rbd.i();
                return;
            default:
                if (z.a()) {
                    rbd.f.clear();
                    for (obd obdVar : rbd.a.values()) {
                        xbd xbdVar = obdVar.v;
                        if (xbdVar != null && xbdVar.e != null) {
                            xbdVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (otd.a) {
                    while (otd.b == 0) {
                        otd.a.wait();
                    }
                }
                long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
                if (nativeHeapAllocatedSize > 419430400) {
                    Log.e("WidgetEngine", "native heap " + (nativeHeapAllocatedSize >> 20) + " MB, over 400 MB: the engine stops");
                    WidgetEngineService.a();
                }
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public jxa(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
