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
public final class qb implements q93 {
    public final q93 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public qb(q93 q93Var, byte[] bArr, byte[] bArr2) {
        this.a = q93Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override
    public final void addTransferListener(hbc hbcVar) {
        hbcVar.getClass();
        this.a.addTransferListener(hbcVar);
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
    public final long open(w93 w93Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                u93 u93Var = new u93(this.a, w93Var);
                this.d = new CipherInputStream(u93Var, cipher);
                if (!u93Var.d) {
                    u93Var.a.open(u93Var.b);
                    u93Var.d = true;
                    return -1L;
                }
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                bqb.f(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            bqb.f(e2);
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
