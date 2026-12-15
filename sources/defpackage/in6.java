package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.os.Looper;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import org.telegram.messenger.CallReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
public final class in6 implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        m41 b0;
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
                ConcurrentHashMap concurrentHashMap = MediaController.J1;
                ny4.a().b(0);
                return;
            case 3:
                try {
                    tta.o(a.b);
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 4:
                vxb.B(false);
                return;
            case 5:
                ov7.e().k(318, new Object[0]);
                return;
            case 6:
                m41.Y().N(fi6.M0(2131745501, null), fi6.M0(2131751064, null)).j();
                return;
            case 7:
                m41.Y().N(fi6.M0(2131745501, null), fi6.M0(2131751064, null)).j();
                return;
            case 8:
                ov7.e().k(260, new Object[0]);
                return;
            case 9:
                e41 t = a18.h().t(fi6.M0(2131749489, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                f48.c();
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
                Drawable[] drawableArr = PhotoViewer.f9;
                return;
            case 15:
                throw null;
            case 16:
                throw null;
            case 17:
                m41.Y().N(fi6.M0(2131745501, null), fi6.M0(2131751064, null)).j();
                return;
            case 18:
                r25.a1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = m41.b0(S)) != null) {
                    e41 I = b0.I(2131624093, fi6.M0(2131745862, null), fi6.M0(2131745825, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                d0a.i();
                return;
            case 22:
                ov7.e().k(177, new Object[0]);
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
                doa.x();
                return;
            case 26:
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
                    zf4.g(th, true);
                    return;
                }
            case 27:
                if (!doa.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    doa.d0 = null;
                    doa.x();
                    pt5.z().e(new vc((byte) 10));
                    doa.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = fi6.M0(2131745478, null);
                    alertDialog$Builder.a.T = fi6.M0(2131745477, null);
                    alertDialog$Builder.j(fi6.M0(2131751314, null), new gja((byte) 3));
                    de deVar = alertDialog$Builder.a;
                    deVar.setCanceledOnTouchOutside(false);
                    deVar.show();
                    return;
                }
                return;
            case 28:
                pua.c();
                return;
        }
        for (int i = 0; i < 4; i++) {
            pua puaVar = pua.e[i];
            if (puaVar != null && puaVar.getUserConfig().o() && puaVar.a.e()) {
                if (puaVar.d != null) {
                    Utilities.d.a(puaVar.d);
                }
                puaVar.d = new nua(puaVar, (byte) 2);
                Utilities.d.c(puaVar.d, 5000L);
            }
        }
    }

    public in6(byte b) {
        this.a = b;
    }

    public in6(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
