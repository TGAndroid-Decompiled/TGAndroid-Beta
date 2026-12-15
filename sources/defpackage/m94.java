package defpackage;

import android.media.MediaFormat;
public final class m94 implements bpc, fp8 {
    public bpc a;
    public m94 b;

    public final void a() {
        m94 m94Var = this.b;
        if (m94Var != null) {
            m94Var.a();
        }
    }

    @Override
    public final void b(long j, long j2, hs4 hs4Var, MediaFormat mediaFormat) {
        bpc bpcVar = this.a;
        if (bpcVar != null) {
            bpcVar.b(j, j2, hs4Var, mediaFormat);
        }
    }

    public final void c() {
        m94 m94Var = this.b;
        if (m94Var != null) {
            m94Var.c();
        }
    }

    @Override
    public final void d(int i, Object obj) {
        if (i != 7) {
            if (i != 8) {
                if (i != 10000 || obj == null) {
                    return;
                }
                nfc.e();
                return;
            }
            this.b = (m94) obj;
            return;
        }
        this.a = (bpc) obj;
    }
}
