package defpackage;

import android.text.Editable;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
public final class u72 implements v42, z12 {
    public final b82 a;
    public final s12 b;

    public u72(b82 b82Var, s12 s12Var) {
        this.a = b82Var;
        this.b = s12Var;
    }

    @Override
    public final void c(mfc mfcVar, int i, boolean z, int i2, long j) {
        s12 s12Var = this.b;
        if (mfcVar != null && mfcVar.geo != null) {
            ?? tLObject = new TLObject();
            tLObject.geo = mfcVar.geo;
            tLObject.zoom = 15;
            tLObject.w = 600;
            tLObject.h = 400;
            b82 b82Var = this.a;
            b82Var.N.W1(tLObject);
            b82Var.r0(true);
            s12Var.V(true);
            return;
        }
        s12Var.V(true);
    }

    @Override
    public final void d(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        if (!arrayList.isEmpty()) {
            this.a.N.f2((z77) arrayList.get(0));
        }
        this.b.V(true);
    }
}
