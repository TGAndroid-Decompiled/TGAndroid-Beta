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
public final class qi6 implements Runnable {
    public final byte a;

    public qi6(iq8 iq8Var, Long l) {
        this.a = (byte) 15;
    }

    @Override
    public final void run() {
        d41 b0;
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
                rv4.a().b(0);
                return;
            case 3:
                try {
                    hna.n(a.b);
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 4:
                brb.E(false);
                return;
            case 5:
                op7.e().k(316, new Object[0]);
                return;
            case 6:
                d41.Y().N(nd6.M0(2131745557, null), nd6.M0(2131751038, null)).j();
                return;
            case 7:
                d41.Y().N(nd6.M0(2131745557, null), nd6.M0(2131751038, null)).j();
                return;
            case 8:
                op7.e().k(258, new Object[0]);
                return;
            case 9:
                v31 t = av7.h().t(nd6.M0(2131749490, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                dy7.c();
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
                d41.Y().N(nd6.M0(2131745557, null), nd6.M0(2131751038, null)).j();
                return;
            case 18:
                uy4.g1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = d41.b0(S)) != null) {
                    v31 I = b0.I(2131624092, nd6.M0(2131745917, null), nd6.M0(2131745880, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                bu9.m();
                return;
            case 22:
                op7.e().k(175, new Object[0]);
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
                rha.x();
                return;
            case 26:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!f21.b) {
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
                        hm.G(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        hm.G(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    fd4.g(th, true);
                    return;
                }
            case 27:
                if (!rha.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    rha.e0 = null;
                    rha.x();
                    dp5.z().e(new kd((byte) 10));
                    rha.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = nd6.M0(2131745534, null);
                    alertDialog$Builder.a.T = nd6.M0(2131745533, null);
                    alertDialog$Builder.j(nd6.M0(2131751288, null), new ou9((byte) 22));
                    ie ieVar = alertDialog$Builder.a;
                    ieVar.setCanceledOnTouchOutside(false);
                    ieVar.show();
                    return;
                }
                return;
            case 28:
                return;
            default:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    ytc ytcVar = new ytc();
                    twc twcVar = ytcVar.j0;
                    if (twcVar != null) {
                        twcVar.b(false);
                    }
                    if (!ytcVar.g0) {
                        ytcVar.I0 = true;
                    } else {
                        ytcVar.I0 = false;
                        ytcVar.f0 = 1;
                        is1 is1Var = ytcVar.s0;
                        if (is1Var != null) {
                            is1Var.setPosition(1);
                        }
                    }
                    S2.presentFragment(ytcVar);
                    return;
                }
                return;
        }
    }

    public qi6(byte b) {
        this.a = b;
    }

    public qi6(Object obj, byte b) {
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
