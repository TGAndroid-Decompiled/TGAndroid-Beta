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
public final class fta implements Runnable {
    public final byte a;

    public fta(byte b) {
        this.a = b;
    }

    @Override
    public final void run() {
        m41 Y;
        e d0;
        int i = 0;
        switch (this.a) {
            case 0:
                while (i < 4) {
                    hta htaVar = hta.e[i];
                    if (htaVar != null && htaVar.getUserConfig().o() && htaVar.a.e()) {
                        if (htaVar.d != null) {
                            Utilities.d.a(htaVar.d);
                        }
                        htaVar.d = new eta(htaVar, (byte) 2);
                        Utilities.d.c(htaVar.d, 5000L);
                    }
                    i++;
                }
                return;
            case 1:
                return;
            case 2:
                e S = LaunchActivity.S();
                if ((S instanceof pqc) && (d0 = ((pqc) S).d0()) != null) {
                    S = d0;
                }
                if (S != null) {
                    Y = m41.b0(S);
                } else {
                    Y = m41.Y();
                }
                e41 Q = Y.Q(2131624053, 36, jh6.M0(2131750169, null));
                Q.u = true;
                Q.j();
                return;
            case 3:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    hzc hzcVar = new hzc();
                    y1d y1dVar = hzcVar.o0;
                    if (y1dVar != null) {
                        y1dVar.b(false);
                    }
                    if (!hzcVar.l0) {
                        hzcVar.N0 = true;
                    } else {
                        hzcVar.N0 = false;
                        hzcVar.k0 = 1;
                        rs1 rs1Var = hzcVar.x0;
                        if (rs1Var != null) {
                            rs1Var.setPosition(1);
                        }
                    }
                    S2.presentFragment(hzcVar);
                    return;
                }
                return;
            case 4:
                gy0.APP_ERROR.a();
                return;
            case 5:
                e S3 = LaunchActivity.S();
                if (S3 != null) {
                    S3.presentFragment(new t7b());
                    return;
                }
                return;
            case 6:
                ru7.f(djc.t0).m(219, new Object[0]);
                return;
            case 7:
                li7.e1().edit().putInt("storydualhint", li7.e1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 8:
                pob.y = null;
                return;
            case 9:
                SharedPreferences.Editor edit = li7.e1().edit();
                rvb.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 10:
                SharedPreferences.Editor edit2 = li7.e1().edit();
                rvb.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 11:
                jwb.N = false;
                jwb.E(false);
                return;
            case 12:
                abc.W = null;
                HashMap hashMap = abc.V;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    abc.B((ca7) obj);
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
                mtc.b();
                return;
            case 15:
                ntc.c();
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
                PhotoViewer.r0().A(false, false);
                return;
            case 24:
                return;
            case 25:
                while (true) {
                    try {
                        synchronized (ird.a) {
                            while (ird.b == 0) {
                                ird.a.wait();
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
                j9d.i();
                return;
            default:
                if (z.a()) {
                    j9d.f.clear();
                    for (g9d g9dVar : j9d.a.values()) {
                        q9d q9dVar = g9dVar.v;
                        if (q9dVar != null && q9dVar.e != null) {
                            q9dVar.n();
                        }
                    }
                    return;
                }
                return;
        }
    }

    public fta(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }
}
