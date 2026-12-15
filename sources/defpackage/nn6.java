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
public final class nn6 implements Runnable {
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
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                sy4.a().b(0);
                return;
            case 3:
                try {
                    zta.o(a.b);
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 4:
                gyb.B(false);
                return;
            case 5:
                uv7.e().k(318, new Object[0]);
                return;
            case 6:
                m41.Y().N(ki6.M0(2131745501, null), ki6.M0(2131751064, null)).j();
                return;
            case 7:
                m41.Y().N(ki6.M0(2131745501, null), ki6.M0(2131751064, null)).j();
                return;
            case 8:
                uv7.e().k(260, new Object[0]);
                return;
            case 9:
                e41 t = g18.h().t(ki6.M0(2131749489, null), null);
                t.u = true;
                t.j();
                return;
            case 10:
                OpusDred.downloadEnded();
                return;
            case 11:
                m48.c();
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
                m41.Y().N(ki6.M0(2131745501, null), ki6.M0(2131751064, null)).j();
                return;
            case 18:
                w25.a1(false, null);
                return;
            case 19:
                e S = LaunchActivity.S();
                if (S != null && (b0 = m41.b0(S)) != null) {
                    e41 I = b0.I(2131624093, ki6.M0(2131745862, null), ki6.M0(2131745825, null));
                    I.j = 5000;
                    I.j();
                    return;
                }
                return;
            case 20:
                return;
            case 21:
                j0a.i();
                return;
            case 22:
                uv7.e().k(177, new Object[0]);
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
                joa.x();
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
                    cg4.g(th, true);
                    return;
                }
            case 27:
                if (!joa.a && (Q = LaunchActivity.Q()) != null && Q.getParentActivity() != null) {
                    joa.d0 = null;
                    joa.x();
                    ut5.z().e(new vc((byte) 10));
                    joa.a = true;
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(Q.getParentActivity());
                    alertDialog$Builder.a.S = ki6.M0(2131745478, null);
                    alertDialog$Builder.a.T = ki6.M0(2131745477, null);
                    alertDialog$Builder.j(ki6.M0(2131751314, null), new mja((byte) 3));
                    de deVar = alertDialog$Builder.a;
                    deVar.setCanceledOnTouchOutside(false);
                    deVar.show();
                    return;
                }
                return;
            case 28:
                vua.c();
                return;
        }
        for (int i = 0; i < 4; i++) {
            vua vuaVar = vua.e[i];
            if (vuaVar != null && vuaVar.getUserConfig().o() && vuaVar.a.e()) {
                if (vuaVar.d != null) {
                    Utilities.d.a(vuaVar.d);
                }
                vuaVar.d = new tua(vuaVar, (byte) 2);
                Utilities.d.c(vuaVar.d, 5000L);
            }
        }
    }

    public nn6(byte b) {
        this.a = b;
    }

    public nn6(Object obj, byte b) {
        this.a = b;
    }

    private final void a() {
    }

    private final void b() {
    }

    private final void c() {
    }
}
