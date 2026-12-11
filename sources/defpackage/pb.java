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
public final class pb implements o93 {
    public final o93 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public pb(o93 o93Var, byte[] bArr, byte[] bArr2) {
        this.a = o93Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override
    public final void addTransferListener(bbc bbcVar) {
        bbcVar.getClass();
        this.a.addTransferListener(bbcVar);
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
    public final long open(u93 u93Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                s93 s93Var = new s93(this.a, u93Var);
                this.d = new CipherInputStream(s93Var, cipher);
                if (!s93Var.d) {
                    s93Var.a.open(s93Var.b);
                    s93Var.d = true;
                    return -1L;
                }
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                xpb.f(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            xpb.f(e2);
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
