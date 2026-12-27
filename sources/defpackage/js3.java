package defpackage;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.security.keystore.KeyGenParameterSpec;
import java.io.File;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.ui.Dictation.DictationAsr;
public final class js3 implements Runnable {
    public final byte a;
    public final boolean b;

    public js3(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final void run() {
        ys3[] k0;
        CountDownLatch e;
        byte b = this.a;
        KeyPairGenerator keyPairGenerator = null;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (DictationAsr.X()) {
                    if (du3.d() && (e = du3.e()) != null) {
                        try {
                            e.await(20000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException unused) {
                        }
                    }
                    w9c f = du3.f(du3.a(), "tinypar");
                    if (f != null) {
                        DictationAsr.D().mkdirs();
                        if (du3.c(f, new File(DictationAsr.D(), "tinypar.tpar"), z, null) > 0) {
                            for (ys3 ys3Var : DictationAsr.k0()) {
                                synchronized (ys3Var) {
                                    DictationAsr.u0(ys3Var);
                                }
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                KeyPairGenerator keyPairGenerator2 = dug.b;
                if (keyPairGenerator2 == null) {
                    try {
                        keyPairGenerator2 = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                        dug.b = keyPairGenerator2;
                    } catch (Exception e2) {
                        mk4.g(e2, true);
                    }
                }
                keyPairGenerator = keyPairGenerator2;
                if (keyPairGenerator != null) {
                    try {
                        Locale locale = Locale.getDefault();
                        Locale locale2 = Locale.ENGLISH;
                        Locale.setDefault(locale2);
                        Resources resources = a.b.getResources();
                        Configuration configuration = resources.getConfiguration();
                        configuration.setLocale(locale2);
                        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
                        keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("tmessages_passcode", 3).setDigests("SHA-256", "SHA-512").setEncryptionPaddings("OAEPPadding").setUserAuthenticationRequired(true).build());
                        keyPairGenerator.generateKeyPair();
                        Locale.setDefault(locale);
                        Resources resources2 = a.b.getResources();
                        Configuration configuration2 = resources2.getConfiguration();
                        configuration2.setLocale(locale);
                        resources2.updateConfiguration(configuration2, resources2.getDisplayMetrics());
                        an.h3(new js3((byte) 2, z));
                        return;
                    } catch (InvalidAlgorithmParameterException e3) {
                        mk4.g(e3, true);
                        return;
                    } catch (Exception e4) {
                        if (!e4.getClass().getName().equals("android.security.KeyStoreException")) {
                            mk4.g(e4, true);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                e38.e().k(135, Boolean.valueOf(z));
                return;
            case 3:
                Iterator it = il6.n.iterator();
                while (it.hasNext()) {
                    qhe qheVar = (qhe) it.next();
                    if (qheVar != null) {
                        qheVar.a(Boolean.valueOf(z));
                    }
                }
                return;
            case 4:
                OpusDred.lambda$loadDocument$9(z);
                return;
            default:
                e38.e().k(274, Boolean.FALSE, Boolean.valueOf(z));
                return;
        }
    }
}
