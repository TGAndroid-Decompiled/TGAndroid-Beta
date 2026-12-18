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
public final class us6 implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        d51 b0;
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
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                t25.a().b(0);
                return;
            case 3:
                try {
                    s1b.o(a.b);
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 4:
                j6c.B(false);
                return;
            case 5:
                v18.e().k(318, new Object[0]);
                return;
            case 6:
                d51.Y().N(on6.M0(2131745465, null), on6.M0(2131751064, null)).j();
                return;
            case 7:
                d51.Y().N(on6.M0(2131745465, null), on6.M0(2131751064, null)).j();
                return;
            case 8:
                v18.e().k(260, new Object[0]);
                return;
            case 9:
                w41 t = r78.h().t(on6.M0(2131749465, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                za8.c();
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
                Drawable[] drawableArr = PhotoViewer.i9;
                return;
            case 15:
                throw null;
            case 16:
                throw null;
            case 17:
                d51.Y().N(on6.M0(2131745465, null), on6.M0(2131751064, null)).j();
                return;
            case 18:
                y65.b1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = d51.b0(S)) != null) {
                    w41 I = b0.I(2131624109, on6.M0(2131745826, null), on6.M0(2131745789, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                v7a.m();
                return;
            case 22:
                v18.e().k(177, new Object[0]);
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
                hwa.x();
                return;
            case 26:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!g31.b) {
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
                        cm.H(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        cm.H(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    pj4.g(th, true);
                    return;
                }
            case 27:
                if (!hwa.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    hwa.d0 = null;
                    hwa.x();
                    py5.z().e(new vc((byte) 10));
                    hwa.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.V = on6.M0(2131745442, null);
                    alertDialog$Builder.a.W = on6.M0(2131745441, null);
                    alertDialog$Builder.j(on6.M0(2131751314, null), new ffa((byte) 8));
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.setCanceledOnTouchOutside(false);
                    eeVar.show();
                    return;
                }
                return;
            case 28:
                q2b.c();
                return;
        }
        for (int i = 0; i < 4; i++) {
            q2b q2bVar = q2b.e[i];
            if (q2bVar != null && q2bVar.getUserConfig().o() && q2bVar.a.e()) {
                if (q2bVar.d != null) {
                    Utilities.d.a(q2bVar.d);
                }
                q2bVar.d = new o2b(q2bVar, (byte) 2);
                Utilities.d.c(q2bVar.d, 5000L);
            }
        }
    }

    public us6(byte b) {
        this.a = b;
    }

    public us6(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
