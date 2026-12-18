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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
public final class mr3 implements Runnable {
    public final byte a;
    public final boolean b;

    public mr3(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final void run() {
        yr3[] a0;
        CountDownLatch e;
        byte b = this.a;
        KeyPairGenerator keyPairGenerator = null;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (DictationAsr.N()) {
                    if (ct3.d() && (e = ct3.e()) != null) {
                        try {
                            e.await(20000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException unused) {
                        }
                    }
                    TLRPC.TL_transcriptionModel f = ct3.f(ct3.a(), "tinypar");
                    if (f != null) {
                        DictationAsr.u().mkdirs();
                        if (ct3.c(f, new File(DictationAsr.u(), "tinypar.tpar"), z, null) > 0) {
                            for (yr3 yr3Var : DictationAsr.a0()) {
                                synchronized (yr3Var) {
                                    DictationAsr.j0(yr3Var);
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
                KeyPairGenerator keyPairGenerator2 = j8f.b;
                if (keyPairGenerator2 == null) {
                    try {
                        keyPairGenerator2 = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                        j8f.b = keyPairGenerator2;
                    } catch (Exception e2) {
                        pj4.g(e2, true);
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
                        cm.f3(new mr3((byte) 2, z));
                        return;
                    } catch (InvalidAlgorithmParameterException e3) {
                        pj4.g(e3, true);
                        return;
                    } catch (Exception e4) {
                        if (!e4.getClass().getName().equals("android.security.KeyStoreException")) {
                            pj4.g(e4, true);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                v18.e().k(135, Boolean.valueOf(z));
                return;
            case 3:
                Iterator it = fk6.n.iterator();
                while (it.hasNext()) {
                    yvc yvcVar = (yvc) it.next();
                    if (yvcVar != null) {
                        yvcVar.a(Boolean.valueOf(z));
                    }
                }
                return;
            case 4:
                OpusDred.lambda$loadDocument$9(z);
                return;
            default:
                v18.e().k(270, Boolean.FALSE, Boolean.valueOf(z));
                return;
        }
    }
}
