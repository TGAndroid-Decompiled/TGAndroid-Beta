package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Looper;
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
public final class uh6 implements Runnable {
    public final byte a;

    public uh6(bq8 bq8Var, Long l) {
        this.a = (byte) 15;
    }

    @Override
    public final void run() {
        e31 b0;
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
                MediaController.Z1 = null;
                MediaController.U();
                return;
            case 3:
                try {
                    yma.n(a.b);
                    return;
                } catch (Exception e) {
                    yc4.g(e, true);
                    return;
                }
            case 4:
                pqb.E(false);
                return;
            case 5:
                ep7.e().k(316, new Object[0]);
                return;
            case 6:
                e31.Y().N(sc6.M0(2131745581, null), sc6.M0(2131751062, null)).j();
                return;
            case 7:
                e31.Y().N(sc6.M0(2131745581, null), sc6.M0(2131751062, null)).j();
                return;
            case 8:
                ep7.e().k(258, new Object[0]);
                return;
            case 9:
                w21 t = qu7.h().t(sc6.M0(2131749514, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                sx7.c();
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
                Drawable[] drawableArr = PhotoViewer.d9;
                return;
            case 15:
                throw null;
            case 16:
                throw null;
            case 17:
                e31.Y().N(sc6.M0(2131745581, null), sc6.M0(2131751062, null)).j();
                return;
            case 18:
                yx4.g1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = e31.b0(S)) != null) {
                    w21 I = b0.I(2131624092, sc6.M0(2131745941, null), sc6.M0(2131745904, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                st9.m();
                return;
            case 22:
                ep7.e().k(176, new Object[0]);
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
                kha.x();
                return;
            case 26:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!g11.b) {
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
                        gl.H(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        gl.H(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    yc4.g(th, true);
                    return;
                }
            case 27:
                if (!kha.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    kha.e0 = null;
                    kha.x();
                    ho5.z().e(new jc((byte) 10));
                    kha.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = sc6.M0(2131745558, null);
                    alertDialog$Builder.a.T = sc6.M0(2131745557, null);
                    alertDialog$Builder.j(sc6.M0(2131751312, null), new eu9((byte) 16));
                    hd hdVar = alertDialog$Builder.a;
                    hdVar.setCanceledOnTouchOutside(false);
                    hdVar.show();
                    return;
                }
                return;
            case 28:
                return;
            default:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    otc otcVar = new otc();
                    hwc hwcVar = otcVar.j0;
                    if (hwcVar != null) {
                        hwcVar.b(false);
                    }
                    if (!otcVar.g0) {
                        otcVar.I0 = true;
                    } else {
                        otcVar.I0 = false;
                        otcVar.f0 = 1;
                        kr1 kr1Var = otcVar.s0;
                        if (kr1Var != null) {
                            kr1Var.setPosition(1);
                        }
                    }
                    S2.presentFragment(otcVar);
                    return;
                }
                return;
        }
    }

    public uh6(byte b) {
        this.a = b;
    }

    public uh6(Object obj, byte b) {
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
