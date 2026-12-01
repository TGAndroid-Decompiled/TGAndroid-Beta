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
public final class mb implements n83 {
    public final n83 a;
    public final byte[] b;
    public final byte[] c;
    public CipherInputStream d;

    public mb(n83 n83Var, byte[] bArr, byte[] bArr2) {
        this.a = n83Var;
        this.b = bArr;
        this.c = bArr2;
    }

    @Override
    public final void addTransferListener(v7c v7cVar) {
        v7cVar.getClass();
        this.a.addTransferListener(v7cVar);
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
    public final long open(t83 t83Var) {
        try {
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            try {
                cipher.init(2, new SecretKeySpec(this.b, "AES"), new IvParameterSpec(this.c));
                r83 r83Var = new r83(this.a, t83Var);
                this.d = new CipherInputStream(r83Var, cipher);
                if (!r83Var.d) {
                    r83Var.a.open(r83Var.b);
                    r83Var.d = true;
                    return -1L;
                }
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e) {
                nmb.h(e);
                return 0L;
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e2) {
            nmb.h(e2);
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
