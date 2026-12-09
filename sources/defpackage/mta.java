package defpackage;

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;
public final class mta implements Runnable {
    public final byte a;

    public mta(byte b) {
        this.a = b;
    }

    @Override
    public final void run() {
        m41 Y;
        e c0;
        int i = 0;
        switch (this.a) {
            case 0:
                while (i < 4) {
                    ota otaVar = ota.e[i];
                    if (otaVar != null && otaVar.getUserConfig().o() && otaVar.a.e()) {
                        if (otaVar.d != null) {
                            Utilities.d.a(otaVar.d);
                        }
                        otaVar.d = new lta(otaVar, (byte) 2);
                        Utilities.d.c(otaVar.d, 5000L);
                    }
                    i++;
                }
                return;
            case 1:
                return;
            case 2:
                e S = LaunchActivity.S();
                if ((S instanceof zqc) && (c0 = ((zqc) S).c0()) != null) {
                    S = c0;
                }
                if (S != null) {
                    Y = m41.b0(S);
                } else {
                    Y = m41.Y();
                }
                e41 Q = Y.Q(2131624053, 36, kh6.M0(2131750168, null));
                Q.u = true;
                Q.j();
                return;
            case 3:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    ozc ozcVar = new ozc();
                    i2d i2dVar = ozcVar.o0;
                    if (i2dVar != null) {
                        i2dVar.b(false);
                    }
                    if (!ozcVar.l0) {
                        ozcVar.N0 = true;
                    } else {
                        ozcVar.N0 = false;
                        ozcVar.k0 = 1;
                        ts1 ts1Var = ozcVar.x0;
                        if (ts1Var != null) {
                            ts1Var.setPosition(1);
                        }
                    }
                    S2.presentFragment(ozcVar);
                    return;
                }
                return;
            case 4:
                gy0.APP_ERROR.a();
                return;
            case 5:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new y7b());
                    return;
                }
                return;
            case 6:
                dv7.f(njc.t0).m(219, new Object[0]);
                return;
            case 7:
                xi7.e1().edit().putInt("storydualhint", xi7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 8:
                tob.y = null;
                return;
            case 9:
                SharedPreferences.Editor edit = xi7.e1().edit();
                vvb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 10:
                SharedPreferences.Editor edit2 = xi7.e1().edit();
                vvb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 11:
                nwb.N = false;
                nwb.E(false);
                return;
            case 12:
                gbc.W = null;
                HashMap hashMap = gbc.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    gbc.B((pa7) obj);
                }
                hashMap.clear();
                return;
            case 13:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 14:
                vtc.b();
                return;
            case 15:
                wtc.c();
                return;
            case 16:
                VoIPPreNotificationService.d();
                return;
            case 17:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 18:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 19:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 20:
                VoIPService.lambda$onDestroy$94();
                return;
            case 21:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 22:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 23:
                PhotoViewer.r0().B(false, false);
                return;
            case 24:
                return;
            case 25:
                while (true) {
                    try {
                        synchronized (prd.a) {
                            while (prd.b == 0) {
                                prd.a.wait();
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
            case 26:
                s9d.i();
                return;
            default:
                if (z.a()) {
                    s9d.f.clear();
                    for (p9d p9dVar : s9d.a.values()) {
                        y9d y9dVar = p9dVar.v;
                        if (y9dVar != null && y9dVar.e != null) {
                            y9dVar.n();
                        }
                    }
                    return;
                }
                return;
        }
    }

    public mta(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
