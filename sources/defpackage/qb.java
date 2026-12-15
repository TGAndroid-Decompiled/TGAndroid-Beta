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
public final class qb implements ca3 {
    public final ca3 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public qb(ca3 ca3Var, byte[] bArr, byte[] bArr2) {
        this.a = ca3Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override
    public final void addTransferListener(fdc fdcVar) {
        fdcVar.getClass();
        this.a.addTransferListener(fdcVar);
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
    public final long open(ia3 ia3Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                ga3 ga3Var = new ga3(this.a, ia3Var);
                this.d = new CipherInputStream(ga3Var, cipher);
                if (!ga3Var.d) {
                    ga3Var.a.open(ga3Var.b);
                    ga3Var.d = true;
                    return -1L;
                }
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                vrb.c(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            vrb.c(e2);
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
