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
public final class hl6 implements Runnable {
    public final byte a;

    @Override
    public final void run() {
        h41 b0;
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
                xx4.a().b(0);
                return;
            case 3:
                try {
                    wra.n(a.b);
                    return;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 4:
                svb.E(false);
                return;
            case 5:
                yt7.e().k(318, new Object[0]);
                return;
            case 6:
                h41.Y().N(fg6.M0(2131745534, null), fg6.M0(2131751063, null)).j();
                return;
            case 7:
                h41.Y().N(fg6.M0(2131745534, null), fg6.M0(2131751063, null)).j();
                return;
            case 8:
                yt7.e().k(260, new Object[0]);
                return;
            case 9:
                z31 t = jz7.h().t(fg6.M0(2131749515, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                i28.c();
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
                h41.Y().N(fg6.M0(2131745534, null), fg6.M0(2131751063, null)).j();
                return;
            case 18:
                z05.a1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = h41.b0(S)) != null) {
                    z31 I = b0.I(2131624093, fg6.M0(2131745895, null), fg6.M0(2131745858, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                my9.m();
                return;
            case 22:
                yt7.e().k(177, new Object[0]);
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
                fma.x();
                return;
            case 26:
                try {
                    File file = new File(Environment.getExternalStorageDirectory(), "Telegram");
                    File file2 = new File(file, "Telegram Images");
                    file2.mkdir();
                    File file3 = new File(file, "Telegram Video");
                    file3.mkdir();
                    if (!j21.b) {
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
                        ul.H(new File(file2, ".nomedia"));
                    }
                    if (file3.isDirectory()) {
                        ul.H(new File(file3, ".nomedia"));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if4.g(th, true);
                    return;
                }
            case 27:
                if (!fma.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    fma.d0 = null;
                    fma.x();
                    rr5.z().e(new uc((byte) 10));
                    fma.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = fg6.M0(2131745511, null);
                    alertDialog$Builder.a.T = fg6.M0(2131745510, null);
                    alertDialog$Builder.j(fg6.M0(2131751313, null), new dma((byte) 0));
                    wd wdVar = alertDialog$Builder.a;
                    wdVar.setCanceledOnTouchOutside(false);
                    wdVar.show();
                    return;
                }
                return;
            case 28:
                rsa.c();
                return;
        }
        for (int i = 0; i < 4; i++) {
            rsa rsaVar = rsa.e[i];
            if (rsaVar != null && rsaVar.getUserConfig().o() && rsaVar.a.e()) {
                if (rsaVar.d != null) {
                    Utilities.d.a(rsaVar.d);
                }
                rsaVar.d = new psa(rsaVar, (byte) 2);
                Utilities.d.c(rsaVar.d, 5000L);
            }
        }
    }

    public hl6(byte b) {
        this.a = b;
    }

    public hl6(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
