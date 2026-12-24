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
public final class hz6 implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        d61 b0;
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
                x35.a().b(0);
                return;
            case 2:
                try {
                    g3b.o(a.b);
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 3:
                l8c.B(false);
                return;
            case 4:
                j38.e().k(322, new Object[0]);
                return;
            case 5:
                d61.Y().N(xo6.M0(2131745420, null), xo6.M0(2131751028, null)).j();
                return;
            case 6:
                d61.Y().N(xo6.M0(2131745420, null), xo6.M0(2131751028, null)).j();
                return;
            case 7:
                j38.e().k(264, new Object[0]);
                return;
            case 8:
                w51 t = g98.h().t(xo6.M0(2131749419, null), null);
                t.u = true;
                t.j();
                return;
            case 9:
                OpusDred.downloadEnded();
                return;
            case 10:
                nc8.c();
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
                d61.Y().N(xo6.M0(2131745420, null), xo6.M0(2131751028, null)).j();
                return;
            case 17:
                g85.c1(false, null);
                return;
            case 18:
                e T = LaunchActivity.T();
                if (T != null && (b0 = d61.b0(T)) != null) {
                    w51 I = b0.I(2131624110, xo6.M0(2131745781, null), xo6.M0(2131745744, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 19:
                return;
            case 20:
                j9a.m();
                return;
            case 21:
                j38.e().k(177, new Object[0]);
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
                yxa.z();
                return;
            case 25:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!g41.b) {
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
                    tk4.g(th, true);
                    return;
                }
            case 26:
                if (!yxa.a && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    yxa.c0 = null;
                    yxa.z();
                    wz5.z().e(new wd((byte) 10));
                    yxa.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(R.getParentActivity());
                    alertDialog$Builder.a.V = xo6.M0(2131745397, null);
                    alertDialog$Builder.a.W = xo6.M0(2131745396, null);
                    alertDialog$Builder.j(xo6.M0(2131751278, null), new vga((byte) 8));
                    ef efVar = alertDialog$Builder.a;
                    efVar.setCanceledOnTouchOutside(false);
                    efVar.show();
                    return;
                }
                return;
            case 27:
                for (int i = 0; i < 4; i++) {
                    k4b k4bVar = k4b.a0[i];
                    if (k4bVar != null && k4bVar.getUserConfig().o()) {
                        k4bVar.v("sim event: " + n4b.e(a.b));
                        if (k4bVar.R.f()) {
                            if (k4bVar.W != null) {
                                Utilities.d.a(k4bVar.W);
                            }
                            k4bVar.W = new g4b(k4bVar, (byte) 6);
                            Utilities.d.c(k4bVar.W, 5000L);
                        }
                        if (k4bVar.r()) {
                            k4bVar.E(5000L, "subscription_changed", false);
                        } else if (!k4bVar.s()) {
                            Utilities.d.c(new g4b(k4bVar, (byte) 7), 5000L);
                        }
                    }
                }
                return;
            case 28:
                k4b.t();
                return;
            default:
                return;
        }
    }

    public hz6(byte b) {
        this.a = b;
    }

    public hz6(Object obj, byte b) {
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
