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
public final class gp3 implements Runnable {
    public final byte a;
    public final boolean b;

    public gp3(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final void run() {
        jp3[] a0;
        CountDownLatch e;
        byte b = this.a;
        KeyPairGenerator keyPairGenerator = null;
        boolean z = this.b;
        switch (b) {
            case 0:
                if (DictationAsr.N()) {
                    if (oq3.d() && (e = oq3.e()) != null) {
                        try {
                            e.await(20000L, TimeUnit.MILLISECONDS);
                        } catch (InterruptedException unused) {
                        }
                    }
                    TLRPC.TL_transcriptionModel f = oq3.f(oq3.a(), "tinypar");
                    if (f != null) {
                        DictationAsr.u().mkdirs();
                        if (oq3.c(f, new File(DictationAsr.u(), "tinypar.tpar"), z, null) > 0) {
                            for (jp3 jp3Var : DictationAsr.a0()) {
                                synchronized (jp3Var) {
                                    DictationAsr.j0(jp3Var);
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
                KeyPairGenerator keyPairGenerator2 = wwe.b;
                if (keyPairGenerator2 == null) {
                    try {
                        keyPairGenerator2 = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                        wwe.b = keyPairGenerator2;
                    } catch (Exception e2) {
                        cg4.g(e2, true);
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
                        bm.f3(new gp3((byte) 2, z));
                        return;
                    } catch (InvalidAlgorithmParameterException e3) {
                        cg4.g(e3, true);
                        return;
                    } catch (Exception e4) {
                        if (!e4.getClass().getName().equals("android.security.KeyStoreException")) {
                            cg4.g(e4, true);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 2:
                uv7.e().k(135, Boolean.valueOf(z));
                return;
            case 3:
                Iterator it = bf6.n.iterator();
                while (it.hasNext()) {
                    cnc cncVar = (cnc) it.next();
                    if (cncVar != null) {
                        cncVar.a(Boolean.valueOf(z));
                    }
                }
                return;
            case 4:
                OpusDred.lambda$loadDocument$9(z);
                return;
            default:
                uv7.e().k(270, Boolean.FALSE, Boolean.valueOf(z));
                return;
        }
    }
}
