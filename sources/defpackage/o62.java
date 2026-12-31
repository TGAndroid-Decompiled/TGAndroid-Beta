package defpackage;
public final class o62 implements v42, te, ui7 {
    public final byte a;
    public final yjf b;

    public o62(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override
    public final void a(String str) {
        this.b.a(str);
    }

    @Override
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        this.b.a(new qm8(mfcVar));
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        yjf yjfVar = this.b;
        switch (b) {
            case 1:
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                    return;
                }
                return;
            default:
                yjfVar.a(bfVar.h(i, true, true));
                return;
        }
    }
}
