package defpackage;

import org.telegram.tgnet.TLRPC;
public final class c82 implements j62, vd, kl7 {
    public final byte a;
    public final glc b;

    public c82(glc glcVar, byte b) {
        this.a = b;
        this.b = glcVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        this.b.a(new hp8(messageMedia));
    }

    @Override
    public final void m(de deVar, int i) {
        byte b = this.a;
        glc glcVar = this.b;
        switch (b) {
            case 1:
                if (glcVar != null) {
                    glcVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                glcVar.a(deVar.h(i, true, true));
                return;
        }
    }
}
