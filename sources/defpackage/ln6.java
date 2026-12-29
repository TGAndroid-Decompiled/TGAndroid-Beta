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
public final class ln6 implements Runnable {
    public final byte a;

    public ln6(xx8 xx8Var, Long l) {
        this.a = (byte) 17;
    }

    @Override
    public final void run() {
        v41 b0;
        e R;
        switch (this.a) {
            case 0:
                return;
            case 1:
                CallReceiver.a();
                return;
            case 2:
                CallReceiver.a();
                return;
            case 3:
                Looper myLooper = Looper.myLooper();
                if (myLooper != null) {
                    myLooper.quit();
                    return;
                }
                return;
            case 4:
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                sz4.a().b(0);
                return;
            case 5:
                try {
                    tta.o(a.b);
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 6:
                ex7.e().k(322, new Object[0]);
                return;
            case 7:
                yle.B(false);
                return;
            case 8:
                v41.Y().N(fj6.M0(2131745390, null), fj6.M0(2131751028, null)).j();
                return;
            case 9:
                v41.Y().N(fj6.M0(2131745390, null), fj6.M0(2131751028, null)).j();
                return;
            case 10:
                ex7.e().k(264, new Object[0]);
                return;
            case 11:
                o41 t = d38.h().t(fj6.M0(2131749422, null), null);
                t.u = true;
                t.j();
                return;
            case 12:
                OpusDred.downloadEnded();
                return;
            case 13:
                i68.c();
                return;
            case 14:
                Looper myLooper2 = Looper.myLooper();
                if (myLooper2 != null) {
                    myLooper2.quit();
                    return;
                }
                return;
            case 15:
                return;
            case 16:
                Drawable[] drawableArr = PhotoViewer.m9;
                return;
            case 17:
                throw null;
            case 18:
                throw null;
            case 19:
                v41.Y().N(fj6.M0(2131745390, null), fj6.M0(2131751028, null)).j();
                return;
            case 20:
                a45.c1(false, null);
                return;
            case 21:
                e T = LaunchActivity.T();
                if (T != null && (b0 = v41.b0(T)) != null) {
                    o41 I = b0.I(2131624110, fj6.M0(2131745751, null), fj6.M0(2131745714, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 22:
                return;
            case 23:
                h1a.m();
                return;
            case 24:
                ex7.e().k(177, new Object[0]);
                return;
            case 25:
                return;
            case 26:
                e R2 = LaunchActivity.R();
                if (R2 != 0) {
                    ?? obj = new Object();
                    obj.a = true;
                    R2.showAsSheet(new PremiumPreviewFragment(0, "noncontacts"), obj);
                    return;
                }
                return;
            case 27:
                apa.z();
                return;
            case 28:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!z21.b) {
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
                        nm.H(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        nm.H(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    ug4.g(th, true);
                    return;
                }
            default:
                if (!apa.a && (R = LaunchActivity.R()) != null && R.getParentActivity() != null) {
                    apa.c0 = null;
                    apa.z();
                    zt5.z().e(new sd((byte) 10));
                    apa.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(R.getParentActivity());
                    alertDialog$Builder.a.V = fj6.M0(2131745367, null);
                    alertDialog$Builder.a.W = fj6.M0(2131745366, null);
                    alertDialog$Builder.j(fj6.M0(2131751278, null), new xha((byte) 7));
                    ze zeVar = alertDialog$Builder.a;
                    zeVar.setCanceledOnTouchOutside(false);
                    zeVar.show();
                    return;
                }
                return;
        }
    }

    public ln6(byte b) {
        this.a = b;
    }

    public ln6(Object obj, byte b) {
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
