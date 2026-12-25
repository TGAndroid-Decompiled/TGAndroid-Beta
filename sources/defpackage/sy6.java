package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Looper;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class sy6 implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        b61 b0;
        e R;
        switch (this.a) {
            case 0:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 1:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                v35.a().b(0);
                return;
            case 2:
                try {
                    g2b.o(a.b);
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 3:
                d7c.B(false);
                return;
            case 4:
                v28.e().k(322, new Object[0]);
                return;
            case 5:
                b61.Y().N(uo6.M0(2131745423, null), uo6.M0(2131751028, null)).j();
                return;
            case 6:
                b61.Y().N(uo6.M0(2131745423, null), uo6.M0(2131751028, null)).j();
                return;
            case 7:
                v28.e().k(264, new Object[0]);
                return;
            case 8:
                u51 t = j88.h().t(uo6.M0(2131749422, null), null);
                t.u = true;
                t.j();
                return;
            case 9:
                OpusDred.downloadEnded();
                return;
            case 10:
                ob8.c();
                return;
            case 11:
                Looper myLooper2 = Looper.myLooper();
                if (myLooper2 != null) {
                    myLooper2.quit();
                    return;
                }
                return;
            case 12:
                return;
            case 13:
                Drawable[] drawableArr = PhotoViewer.i9;
                return;
            case 14:
                throw null;
            case 15:
                throw null;
            case 16:
                b61.Y().N(uo6.M0(2131745423, null), uo6.M0(2131751028, null)).j();
                return;
            case 17:
                e85.c1(false, null);
                return;
            case 18:
                e T = LaunchActivity.T();
                if (T != null && (b0 = b61.b0(T)) != null) {
                    u51 I = b0.I(2131624110, uo6.M0(2131745784, null), uo6.M0(2131745747, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 19:
                return;
            case 20:
                j8a.m();
                return;
            case 21:
                v28.e().k(177, new Object[0]);
                return;
            case 22:
                return;
            case 23:
                e R2 = LaunchActivity.R();
                if (R2 != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    R2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 24:
                xwa.z();
                return;
            case 25:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!e41.b) {
                        if (file2.isDirectory()) {
                            new File(file2, ".nomedia").delete();
                        }
                        if (file3.isDirectory()) {
                            new File(file3, ".nomedia").delete();
                            return;
                        }
                        return;
                    }
                    if (file2.isDirectory()) {
                        cn.H(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        cn.H(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    rk4.g(th, true);
                    return;
                }
            case 26:
                if (!xwa.a && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    xwa.c0 = null;
                    xwa.z();
                    sz5.z().e(new wd((byte) 10));
                    xwa.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(R.getParentActivity());
                    alertDialog$Builder.a.V = uo6.M0(2131745400, null);
                    alertDialog$Builder.a.W = uo6.M0(2131745399, null);
                    alertDialog$Builder.j(uo6.M0(2131751278, null), new wfa((byte) 8));
                    ef efVar = alertDialog$Builder.a;
                    efVar.setCanceledOnTouchOutside(false);
                    efVar.show();
                    return;
                }
                return;
            case 27:
                for (int i = 0; i < 4; i++) {
                    k3b k3bVar = k3b.a0[i];
                    if (k3bVar != null && k3bVar.getUserConfig().o()) {
                        k3bVar.v("sim event: " + n3b.e(a.b));
                        if (k3bVar.R.f()) {
                            if (k3bVar.W != null) {
                                Utilities.d.a(k3bVar.W);
                            }
                            k3bVar.W = new f3b(k3bVar, (byte) 6);
                            Utilities.d.c(k3bVar.W, 5000L);
                        }
                        if (k3bVar.r()) {
                            k3bVar.E(5000L, "subscription_changed", false);
                        } else if (!k3bVar.s()) {
                            Utilities.d.c(new f3b(k3bVar, (byte) 7), 5000L);
                        }
                    }
                }
                return;
            case 28:
                k3b.t();
                return;
            default:
                return;
        }
    }

    public sy6(byte b) {
        this.a = b;
    }

    public sy6(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }

    private final void d() {
    }
}
