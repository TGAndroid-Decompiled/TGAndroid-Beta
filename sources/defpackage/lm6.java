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
public final class lm6 implements Runnable {
    public final byte a;

    public lm6(xv8 xv8Var, Long l) {
        this.a = (byte) 16;
    }

    @Override
    public final void run() {
        m41 b0;
        e Q;
        switch (this.a) {
            case 0:
                CallReceiver.a();
                return;
            case 1:
                CallReceiver.a();
                return;
            case 2:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 3:
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                by4.a().b(0);
                return;
            case 4:
                try {
                    ssa.o(a.b);
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 5:
                nwb.E(false);
                return;
            case 6:
                dv7.e().k(318, new Object[0]);
                return;
            case 7:
                m41.Y().N(kh6.M0(2131745525, null), kh6.M0(2131751063, null)).j();
                return;
            case 8:
                m41.Y().N(kh6.M0(2131745525, null), kh6.M0(2131751063, null)).j();
                return;
            case 9:
                dv7.e().k(260, new Object[0]);
                return;
            case 10:
                e41 t = o08.h().t(kh6.M0(2131749506, null), null);
                t.u = true;
                t.j();
                return;
            case 11:
                OpusDred.downloadEnded();
                return;
            case 12:
                o38.c();
                return;
            case 13:
                Looper myLooper2 = Looper.myLooper();
                if (myLooper2 != null) {
                    myLooper2.quit();
                    return;
                }
                return;
            case 14:
                return;
            case 15:
                Drawable[] drawableArr = PhotoViewer.f9;
                return;
            case 16:
                throw null;
            case 17:
                throw null;
            case 18:
                m41.Y().N(kh6.M0(2131745525, null), kh6.M0(2131751063, null)).j();
                return;
            case 19:
                d25.a1(false, null);
                return;
            case 20:
                e S = LaunchActivity.S();
                if (S != null && (b0 = m41.b0(S)) != null) {
                    e41 I = b0.I(2131624093, kh6.M0(2131745886, null), kh6.M0(2131745849, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 21:
                return;
            case 22:
                hz9.m();
                return;
            case 23:
                dv7.e().k(177, new Object[0]);
                return;
            case 24:
                return;
            case 25:
                e Q2 = LaunchActivity.Q();
                if (Q2 != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    Q2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 26:
                bna.x();
                return;
            case 27:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!o21.b) {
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
                    mf4.g(th, true);
                    return;
                }
            case 28:
                if (!bna.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    bna.d0 = null;
                    bna.x();
                    vs5.z().e(new vc((byte) 10));
                    bna.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = kh6.M0(2131745502, null);
                    alertDialog$Builder.a.T = kh6.M0(2131745501, null);
                    alertDialog$Builder.j(kh6.M0(2131751313, null), new zma((byte) 0));
                    de deVar = alertDialog$Builder.a;
                    deVar.setCanceledOnTouchOutside(false);
                    deVar.show();
                    return;
                }
                return;
            default:
                ota.c();
                return;
        }
    }

    public lm6(byte b) {
        this.a = b;
    }

    public lm6(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
