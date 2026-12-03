package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Looper;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.CallReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class qk6 implements Runnable {
    public final byte a;

    public qk6(ct8 ct8Var, Long l) {
        this.a = (byte) 15;
    }

    @Override
    public final void run() {
        b41 b0;
        e Q;
        switch (this.a) {
            case 0:
                CallReceiver.a();
                return;
            case 1:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 2:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                hx4.a().b(0);
                return;
            case 3:
                try {
                    cqa.n(a.b);
                    return;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 4:
                wtb.E(false);
                return;
            case 5:
                ds7.e().k(316, new Object[0]);
                return;
            case 6:
                b41.Y().N(of6.M0(2131745576, null), of6.M0(2131751062, null)).j();
                return;
            case 7:
                b41.Y().N(of6.M0(2131745576, null), of6.M0(2131751062, null)).j();
                return;
            case 8:
                ds7.e().k(258, new Object[0]);
                return;
            case 9:
                t31 t = sx7.h().t(of6.M0(2131749514, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                t08.c();
                return;
            case 12:
                Looper myLooper2 = Looper.myLooper();
                if (myLooper2 != null) {
                    myLooper2.quit();
                    return;
                }
                return;
            case 13:
                return;
            case 14:
                Drawable[] drawableArr = PhotoViewer.e9;
                return;
            case 15:
                throw null;
            case 16:
                throw null;
            case 17:
                b41.Y().N(of6.M0(2131745576, null), of6.M0(2131751062, null)).j();
                return;
            case 18:
                j05.a1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = b41.b0(S)) != null) {
                    t31 I = b0.I(2131624092, of6.M0(2131745936, null), of6.M0(2131745899, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                sw9.m();
                return;
            case 22:
                ds7.e().k(175, new Object[0]);
                return;
            case 23:
                return;
            case 24:
                e Q2 = LaunchActivity.Q();
                if (Q2 != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 25:
                lka.x();
                return;
            case 26:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!d21.b) {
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
                        ol.H(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        ol.H(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ue4.g(th, true);
                    return;
                }
            case 27:
                if (!lka.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    lka.d0 = null;
                    lka.x();
                    br5.z().e(new rc((byte) 10));
                    lka.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = of6.M0(2131745553, null);
                    alertDialog$Builder.a.T = of6.M0(2131745552, null);
                    alertDialog$Builder.j(of6.M0(2131751312, null), new cx9((byte) 26));
                    pd pdVar = alertDialog$Builder.a;
                    pdVar.setCanceledOnTouchOutside(false);
                    pdVar.show();
                    return;
                }
                return;
            case 28:
                return;
            default:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    xwc xwcVar = new xwc();
                    szc szcVar = xwcVar.o0;
                    if (szcVar != null) {
                        szcVar.b(false);
                    }
                    if (!xwcVar.l0) {
                        xwcVar.N0 = true;
                    } else {
                        xwcVar.N0 = false;
                        xwcVar.k0 = 1;
                        is1 is1Var = xwcVar.x0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    }
                    S2.presentFragment(xwcVar);
                    return;
                }
                return;
        }
    }

    public qk6(byte b) {
        this.a = b;
    }

    public qk6(Object obj, byte b) {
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
