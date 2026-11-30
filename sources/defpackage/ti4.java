package defpackage;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.security.keystore.KeyGenParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.util.Iterator;
import java.util.Locale;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.OpusDred;
public final class ti4 implements Runnable {
    public final byte a;
    public final boolean b;

    public ti4(byte b, boolean z) {
        this.a = b;
        this.b = z;
    }

    @Override
    public final void run() {
        byte b = this.a;
        boolean z = this.b;
        switch (b) {
            case 0:
                KeyPairGenerator keyPairGenerator = boe.b;
                if (keyPairGenerator == null) {
                    try {
                        keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                        boe.b = keyPairGenerator;
                    } catch (Exception e) {
                        yc4.g(e, true);
                        keyPairGenerator = null;
                    }
                }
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
                        gl.d3(new ti4((byte) 1, z));
                        return;
                    } catch (InvalidAlgorithmParameterException e2) {
                        yc4.g(e2, true);
                        return;
                    } catch (Exception e3) {
                        if (!e3.getClass().getName().equals("android.security.KeyStoreException")) {
                            yc4.g(e3, true);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 1:
                ep7.e().k(133, Boolean.valueOf(z));
                return;
            case 2:
                Iterator it = l96.n.iterator();
                while (it.hasNext()) {
                    gfc gfcVar = (gfc) it.next();
                    if (gfcVar != null) {
                        gfcVar.a(Boolean.valueOf(z));
                    }
                }
                return;
            case 3:
                OpusDred.lambda$loadDocument$9(z);
                return;
            default:
                ep7.e().k(268, Boolean.FALSE, Boolean.valueOf(z));
                return;
        }
    }
}
