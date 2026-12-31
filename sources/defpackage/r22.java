package defpackage;

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public final class r22 implements hb9, w22 {
    public final f32 a;

    public r22(f32 f32Var) {
        this.a = f32Var;
    }

    @Override
    public final boolean f(int i, View view) {
        Object O;
        f32 f32Var = this.a;
        vb9 adapter = f32Var.O.getAdapter();
        b32 b32Var = f32Var.U;
        if (adapter == b32Var) {
            O = b32Var.E(i);
        } else {
            z22 z22Var = f32Var.T;
            O = z22Var.O(z22Var.S(i), z22Var.Q(i));
        }
        if (O != null) {
            f32Var.d0((e32) view, O);
            return true;
        }
        return false;
    }

    @Override
    public final void i(TLRPC.TL_userContact_old2 tL_userContact_old2, boolean z, int i, long j) {
        f32 f32Var = this.a;
        f32Var.d.V(true);
        f32Var.b0.i(tL_userContact_old2, z, i, j);
    }

    @Override
    public final void a(ArrayList arrayList, String str, boolean z, int i, long j, boolean z2) {
    }
}
