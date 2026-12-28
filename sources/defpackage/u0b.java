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
public final class u0b implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        int i = 0;
        switch (this.a) {
            case 0:
                e T = LaunchActivity.T();
                if (T != null) {
                    cof cofVar = new cof();
                    xqf xqfVar = cofVar.r0;
                    if (xqfVar != null) {
                        xqfVar.b(false);
                    }
                    if (!cofVar.o0) {
                        cofVar.Q0 = true;
                    } else {
                        cofVar.Q0 = false;
                        cofVar.n0 = 1;
                        ms1 ms1Var = cofVar.A0;
                        if (ms1Var != null) {
                            ms1Var.setPosition(1);
                        }
                    }
                    T.presentFragment(cofVar);
                    return;
                }
                return;
            case 1:
                oy0.APP_ERROR.a();
                return;
            case 2:
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    T2.presentFragment(new s7b());
                    return;
                }
                return;
            case 3:
                yv7.f(b6f.w0).m(222, new Object[0]);
                return;
            case 4:
                gj7.g1().edit().putInt("storydualhint", gj7.g1().getInt("storydualhint", 0) + 1).apply();
                return;
            case 5:
                lob.x = null;
                return;
            case 6:
                SharedPreferences.Editor edit = gj7.g1().edit();
                jie.f = Boolean.TRUE;
                edit.putBoolean("nothanos", true).apply();
                return;
            case 7:
                SharedPreferences.Editor edit2 = gj7.g1().edit();
                jie.f = Boolean.TRUE;
                edit2.putBoolean("nothanos", true).apply();
                return;
            case 8:
                aje.N = false;
                aje.B(false);
                return;
            case 9:
                xxe.X = null;
                HashMap hashMap = xxe.W;
                ArrayList arrayList = new ArrayList(hashMap.values());
                int size = arrayList.size();
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xxe.B((xa7) obj);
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
                eif.b();
                return;
            case 12:
                fif.c();
                return;
            case 13:
                VoIPPreNotificationService.e();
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
                PhotoViewer.s0().A(false, false);
                return;
            case 21:
                return;
            case 22:
                break;
            case 23:
                fyf.i();
                return;
            default:
                if (z.a()) {
                    fyf.f.clear();
                    for (cyf cyfVar : fyf.a.values()) {
                        lyf lyfVar = cyfVar.v;
                        if (lyfVar != null && lyfVar.e != null) {
                            lyfVar.n();
                        }
                    }
                    return;
                }
                return;
        }
        while (true) {
            try {
                synchronized (bgg.a) {
                    while (bgg.b == 0) {
                        bgg.a.wait();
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

    public u0b(byte b) {
        this.a = b;
    }

    private final void a() {
    }
}
