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
public final class sk6 implements Runnable {
    public final byte a;

    public sk6(dt8 dt8Var, Long l) {
        this.a = (byte) 15;
    }

    @Override
    public final void run() {
        c41 b0;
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
                jx4.a().b(0);
                return;
            case 3:
                try {
                    dqa.n(a.b);
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 4:
                wtb.E(false);
                return;
            case 5:
                es7.e().k(316, new Object[0]);
                return;
            case 6:
                c41.Y().N(qf6.M0(2131745573, null), qf6.M0(2131751062, null)).j();
                return;
            case 7:
                c41.Y().N(qf6.M0(2131745573, null), qf6.M0(2131751062, null)).j();
                return;
            case 8:
                es7.e().k(258, new Object[0]);
                return;
            case 9:
                u31 t = tx7.h().t(qf6.M0(2131749514, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                u08.c();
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
                c41.Y().N(qf6.M0(2131745573, null), qf6.M0(2131751062, null)).j();
                return;
            case 18:
                l05.a1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = c41.b0(S)) != null) {
                    u31 I = b0.I(2131624092, qf6.M0(2131745934, null), qf6.M0(2131745897, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                tw9.m();
                return;
            case 22:
                es7.e().k(175, new Object[0]);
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
                mka.x();
                return;
            case 26:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!e21.b) {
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
                        pl.H(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        pl.H(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ve4.g(th, true);
                    return;
                }
            case 27:
                if (!mka.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    mka.d0 = null;
                    mka.x();
                    dr5.z().e(new sc((byte) 10));
                    mka.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = qf6.M0(2131745550, null);
                    alertDialog$Builder.a.T = qf6.M0(2131745549, null);
                    alertDialog$Builder.j(qf6.M0(2131751312, null), new dx9((byte) 26));
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.setCanceledOnTouchOutside(false);
                    qdVar.show();
                    return;
                }
                return;
            case 28:
                return;
            default:
                e S2 = LaunchActivity.S();
                if (S2 != null) {
                    ywc ywcVar = new ywc();
                    tzc tzcVar = ywcVar.o0;
                    if (tzcVar != null) {
                        tzcVar.b(false);
                    }
                    if (!ywcVar.l0) {
                        ywcVar.N0 = true;
                    } else {
                        ywcVar.N0 = false;
                        ywcVar.k0 = 1;
                        js1 js1Var = ywcVar.x0;
                        if (js1Var != null) {
                            js1Var.setPosition(1);
                        }
                    }
                    S2.presentFragment(ywcVar);
                    return;
                }
                return;
        }
    }

    public sk6(byte b) {
        this.a = b;
    }

    public sk6(Object obj, byte b) {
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
