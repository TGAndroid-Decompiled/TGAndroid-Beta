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
public final class ft6 implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        j41 b0;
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
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                wy4.a().b(0);
                return;
            case 2:
                try {
                    qva.o(a.b);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 3:
                p0c.B(false);
                return;
            case 4:
                xw7.e().k(321, new Object[0]);
                return;
            case 5:
                j41.Y().N(wi6.M0(2131745451, null), wi6.M0(2131751061, null)).j();
                return;
            case 6:
                j41.Y().N(wi6.M0(2131745451, null), wi6.M0(2131751061, null)).j();
                return;
            case 7:
                xw7.e().k(263, new Object[0]);
                return;
            case 8:
                b41 t = t28.h().t(wi6.M0(2131749452, null), null);
                t.u = true;
                t.j();
                return;
            case 9:
                OpusDred.downloadEnded();
                return;
            case 10:
                b68.c();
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
                Drawable[] drawableArr = PhotoViewer.f9;
                return;
            case 14:
                throw null;
            case 15:
                throw null;
            case 16:
                j41.Y().N(wi6.M0(2131745451, null), wi6.M0(2131751061, null)).j();
                return;
            case 17:
                e35.c1(false, null);
                return;
            case 18:
                e T = LaunchActivity.T();
                if (T != null && (b0 = j41.b0(T)) != null) {
                    b41 I = b0.I(2131624094, wi6.M0(2131745812, null), wi6.M0(2131745775, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 19:
                return;
            case 20:
                c2a.m();
                return;
            case 21:
                xw7.e().k(177, new Object[0]);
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
                hqa.z();
                return;
            case 25:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!l21.b) {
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
                        bm.H(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        bm.H(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    zf4.g(th, true);
                    return;
                }
            case 26:
                if (!hqa.a && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    hqa.c0 = null;
                    hqa.z();
                    fu5.z().e(new vc((byte) 10));
                    hqa.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(R.getParentActivity());
                    alertDialog$Builder.a.S = wi6.M0(2131745428, null);
                    alertDialog$Builder.a.T = wi6.M0(2131745427, null);
                    alertDialog$Builder.j(wi6.M0(2131751311, null), new ila((byte) 3));
                    de deVar = alertDialog$Builder.a;
                    deVar.setCanceledOnTouchOutside(false);
                    deVar.show();
                    return;
                }
                return;
            case 27:
                for (int i = 0; i < 4; i++) {
                    swa swaVar = swa.X[i];
                    if (swaVar != null && swaVar.getUserConfig().o()) {
                        swaVar.v("sim event: " + vwa.e(a.b));
                        if (swaVar.O.f()) {
                            if (swaVar.T != null) {
                                Utilities.d.a(swaVar.T);
                            }
                            swaVar.T = new owa(swaVar, (byte) 6);
                            Utilities.d.c(swaVar.T, 5000L);
                        }
                        if (swaVar.r()) {
                            swaVar.E(5000L, "subscription_changed", false);
                        } else if (!swaVar.s()) {
                            Utilities.d.c(new owa(swaVar, (byte) 7), 5000L);
                        }
                    }
                }
                return;
            case 28:
                swa.t();
                return;
            default:
                return;
        }
    }

    public ft6(byte b) {
        this.a = b;
    }

    public ft6(Object obj, byte b) {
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
