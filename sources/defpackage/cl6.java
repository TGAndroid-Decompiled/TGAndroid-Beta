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
public final class cl6 implements Runnable {
    public final byte a;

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
                rx4.a().b(0);
                return;
            case 3:
                try {
                    jra.n(a.b);
                    return;
                } catch (Exception e) {
                    ef4.g(e, true);
                    return;
                }
            case 4:
                lvb.E(false);
                return;
            case 5:
                rt7.e().k(318, new Object[0]);
                return;
            case 6:
                c41.Y().N(ag6.M0(2131745533, null), ag6.M0(2131751062, null)).j();
                return;
            case 7:
                c41.Y().N(ag6.M0(2131745533, null), ag6.M0(2131751062, null)).j();
                return;
            case 8:
                rt7.e().k(260, new Object[0]);
                return;
            case 9:
                u31 t = cz7.h().t(ag6.M0(2131749514, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                b28.c();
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
                c41.Y().N(ag6.M0(2131745533, null), ag6.M0(2131751062, null)).j();
                return;
            case 18:
                t05.a1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = c41.b0(S)) != null) {
                    u31 I = b0.I(2131624092, ag6.M0(2131745894, null), ag6.M0(2131745857, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                by9.m();
                return;
            case 22:
                rt7.e().k(177, new Object[0]);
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
                tla.x();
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
                    ef4.g(th, true);
                    return;
                }
            case 27:
                if (!tla.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    tla.d0 = null;
                    tla.x();
                    kr5.z().e(new sc((byte) 10));
                    tla.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = ag6.M0(2131745510, null);
                    alertDialog$Builder.a.T = ag6.M0(2131745509, null);
                    alertDialog$Builder.j(ag6.M0(2131751312, null), new rla((byte) 1));
                    qd qdVar = alertDialog$Builder.a;
                    qdVar.setCanceledOnTouchOutside(false);
                    qdVar.show();
                    return;
                }
                return;
            case 28:
                esa.c();
                return;
        }
        for (int i = 0; i < 4; i++) {
            esa esaVar = esa.e[i];
            if (esaVar != null && esaVar.getUserConfig().o() && esaVar.a.e()) {
                if (esaVar.d != null) {
                    Utilities.d.a(esaVar.d);
                }
                esaVar.d = new csa(esaVar, (byte) 2);
                Utilities.d.c(esaVar.d, 5000L);
            }
        }
    }

    public cl6(byte b) {
        this.a = b;
    }

    public cl6(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
