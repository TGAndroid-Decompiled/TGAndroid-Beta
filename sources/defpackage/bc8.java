package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class bc8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public bc8(ed8 ed8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 3;
        this.b = ed8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        float[] fArr = (float[]) this.c;
        il9 il9Var = (il9) this.d;
        td9 td9Var = ((ai5) this.b).j1;
        float x = wx6.x((td9Var.computeVerticalScrollRange() - td9Var.computeVerticalScrollExtent()) - td9Var.computeVerticalScrollOffset(), pl.M(24.0f), 1.0f, 0.0f);
        if (fArr[0] != x) {
            fArr[0] = x;
            il9Var.invalidate();
        }
    }

    private final void b() {
        dp9 dp9Var = (dp9) this.b;
        ny5 ny5Var = (ny5) this.c;
        ls9 ls9Var = (ls9) this.d;
        if (dp9Var.r4 == ny5Var) {
            dp9Var.r4 = null;
            if (dp9Var.K3 && dp9Var.q4 == ls9Var && !ls9Var.I.isEmpty()) {
                dp9Var.O2();
            }
        }
    }

    private final void c() {
        dp9 dp9Var = (dp9) this.b;
        kl0 kl0Var = (kl0) this.c;
        kl0 kl0Var2 = (kl0) this.d;
        ArrayList arrayList = dp9Var.x4;
        ro9 ro9Var = dp9Var.v3;
        if (ro9Var != null && kl0Var != null && kl0Var2 != null) {
            int indexOf = arrayList.indexOf(kl0Var);
            int indexOf2 = arrayList.indexOf(kl0Var2);
            if (indexOf >= 0 && indexOf2 >= 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    kl0 kl0Var3 = (kl0) arrayList.get(i);
                    long j = kl0Var3.t;
                    if (j != 0) {
                        ro9Var.W(i, bt9.l((TL_iv.RichText) dp9Var.u3.get(Long.valueOf(j))));
                    } else {
                        ro9Var.W(i, zs9.y(kl0Var3.b));
                    }
                }
                ro9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc8.run():void");
    }

    public bc8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
