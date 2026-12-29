package defpackage;

import android.content.SharedPreferences;
import android.os.Debug;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.utils.twidget.WidgetEngineService;
import org.telegram.utils.twidget.z;
public final class uua implements Runnable {
    public final byte a;

    public uua(byte b) {
        this.a = b;
    }

    @Override
    public final void run() {
        long nativeHeapAllocatedSize;
        v41 Y;
        e k0;
        int i = 0;
        switch (this.a) {
            case 0:
                yua.t();
                return;
            case 1:
                for (int i2 = 0; i2 < 4; i2++) {
                    yua yuaVar = yua.a0[i2];
                    if (yuaVar != null && yuaVar.getUserConfig().o()) {
                        yuaVar.v("sim event: " + u4.q(a.b));
                        if (yuaVar.R.f()) {
                            if (yuaVar.W != null) {
                                Utilities.d.a(yuaVar.W);
                            }
                            yuaVar.W = new tua(yuaVar, (byte) 6);
                            Utilities.d.c(yuaVar.W, 5000L);
                        }
                        if (yuaVar.r()) {
                            yuaVar.E(5000L, "subscription_changed", false);
                        } else if (!yuaVar.s()) {
                            Utilities.d.c(new tua(yuaVar, (byte) 7), 5000L);
                        }
                    }
                }
                return;
            case 2:
                return;
            case 3:
                e T = LaunchActivity.T();
                if ((T instanceof djf) && (k0 = ((djf) T).k0()) != null) {
                    T = k0;
                }
                if (T != null) {
                    Y = v41.b0(T);
                } else {
                    Y = v41.Y();
                }
                o41 Q = Y.Q(2131624068, 36, fj6.M0(2131750094, null));
                Q.u = true;
                Q.j();
                return;
            case 4:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    wrf wrfVar = new wrf();
                    quf qufVar = wrfVar.r0;
                    if (qufVar != null) {
                        qufVar.b(false);
                    }
                    if (!wrfVar.o0) {
                        wrfVar.Q0 = true;
                    } else {
                        wrfVar.Q0 = false;
                        wrfVar.n0 = 1;
                        os1 os1Var = wrfVar.A0;
                        if (os1Var != null) {
                            os1Var.setPosition(1);
                        }
                    }
                    T2.presentFragment(wrfVar);
                    return;
                }
                return;
            case 5:
                oy0.APP_ERROR.a();
                return;
            case 6:
                e T3 = LaunchActivity.T();
                if (T3 != null) {
                    T3.presentFragment(new l9b());
                    return;
                }
                return;
            case 7:
                ex7.f(t9f.w0).m(222, new Object[0]);
                return;
            case 8:
                mk7.g1().edit().putInt("storydualhint", mk7.g1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 9:
                tqb.x = null;
                return;
            case 10:
                SharedPreferences.Editor edit = mk7.g1().edit();
                hle.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 11:
                SharedPreferences.Editor edit2 = mk7.g1().edit();
                hle.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 12:
                yle.N = false;
                yle.B(false);
                return;
            case 13:
                a1f.X = null;
                HashMap hashMap = a1f.W;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    a1f.B((dc7) obj);
                }
                hashMap.clear();
                return;
            case 14:
                if (VoIPService.getSharedState() != null) {
                    VoIPService.getSharedState().acceptIncomingCall();
                    return;
                }
                return;
            case 15:
                amf.b();
                return;
            case 16:
                bmf.c();
                return;
            case 17:
                VoIPPreNotificationService.e();
                return;
            case 18:
                VoIPService.lambda$startConferenceGroupCall$38();
                return;
            case 19:
                VoIPService.lambda$startOutgoingCall$6();
                return;
            case 20:
                VoIPService.lambda$startGroupCall$27();
                return;
            case 21:
                VoIPService.lambda$onDestroy$94();
                return;
            case 22:
                VoIPService.lambda$configureDeviceForCall$107();
                return;
            case 23:
                VoIPService.lambda$acceptIncomingCall$97();
                return;
            case 24:
                PhotoViewer.s0().A(false, false);
                return;
            case 25:
                return;
            case 26:
                break;
            case 27:
                z1g.i();
                return;
            default:
                if (z.a()) {
                    z1g.f.clear();
                    for (w1g w1gVar : z1g.a.values()) {
                        f2g f2gVar = w1gVar.v;
                        if (f2gVar != null && f2gVar.e != null) {
                            f2gVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (ujg.a) {
                    while (ujg.b == 0) {
                        ujg.a.wait();
                    }
                }
                if (Debug.getNativeHeapAllocatedSize() > 419430400) {
                    Log.e("WidgetEngine", "native heap " + (nativeHeapAllocatedSize >> 20) + " MB, over 400 MB: the engine stops");
                    WidgetEngineService.a();
                }
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
                return;
            }
        }
    }

    public uua(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
