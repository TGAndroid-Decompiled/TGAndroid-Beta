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
public final class qb implements x93 {
    public final x93 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public qb(x93 x93Var, byte[] bArr, byte[] bArr2) {
        this.a = x93Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override
    public final void addTransferListener(ufc ufcVar) {
        ufcVar.getClass();
        this.a.addTransferListener(ufcVar);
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
    public final long open(da3 da3Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                ba3 ba3Var = new ba3(this.a, da3Var);
                this.d = new CipherInputStream(ba3Var, cipher);
                if (!ba3Var.d) {
                    ba3Var.a.open(ba3Var.b);
                    ba3Var.d = true;
                    return -1L;
                }
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                cub.c(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            cub.c(e2);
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
