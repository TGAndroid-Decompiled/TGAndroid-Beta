package defpackage;

import android.net.Uri;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
public final class qb implements kc3 {
    public final kc3 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public qb(kc3 kc3Var, byte[] bArr, byte[] bArr2) {
        this.a = kc3Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override
    public final void addTransferListener(kmc kmcVar) {
        kmcVar.getClass();
        this.a.addTransferListener(kmcVar);
    }

    @Override
    public final void close() {
        if (this.d != null) {
            this.d = null;
            this.a.close();
        }
    }

    @Override
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override
    public final long open(qc3 qc3Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                oc3 oc3Var = new oc3(this.a, qc3Var);
                this.d = new CipherInputStream(oc3Var, cipher);
                if (!oc3Var.d) {
                    oc3Var.a.open(oc3Var.b);
                    oc3Var.d = true;
                    return -1L;
                }
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                qac.k(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            qac.k(e2);
            return 0L;
        }
    }

    @Override
    public final int read(byte[] bArr, int i, int i2) {
        this.d.getClass();
        int read = this.d.read(bArr, i, i2);
        if (read < 0) {
            return -1;
        }
        return read;
    }
}
