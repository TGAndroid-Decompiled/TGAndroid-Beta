package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
public final class ic8 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;

    public ic8(ld8 ld8Var, TLRPC.TL_error tL_error, TLObject tLObject, boolean z) {
        this.a = (byte) 3;
        this.b = ld8Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    private final void a() {
        float[] fArr = (float[]) this.c;
        tl9 tl9Var = (tl9) this.d;
        ce9 ce9Var = ((gi5) this.b).j1;
        float w = ez6.w((ce9Var.computeVerticalScrollRange() - ce9Var.computeVerticalScrollExtent()) - ce9Var.computeVerticalScrollOffset(), ul.M(24.0f), 1.0f, 0.0f);
        if (fArr[0] != w) {
            fArr[0] = w;
            tl9Var.invalidate();
        }
    }

    private final void b() {
        op9 op9Var = (op9) this.b;
        sy5 sy5Var = (sy5) this.c;
        ws9 ws9Var = (ws9) this.d;
        if (op9Var.s4 == sy5Var) {
            op9Var.s4 = null;
            if (op9Var.L3 && op9Var.r4 == ws9Var && !ws9Var.I.isEmpty()) {
                op9Var.P2();
            }
        }
    }

    private final void c() {
        op9 op9Var = (op9) this.b;
        ql0 ql0Var = (ql0) this.c;
        ql0 ql0Var2 = (ql0) this.d;
        ArrayList arrayList = op9Var.y4;
        cp9 cp9Var = op9Var.w3;
        if (cp9Var != null && ql0Var != null && ql0Var2 != null) {
            int indexOf = arrayList.indexOf(ql0Var);
            int indexOf2 = arrayList.indexOf(ql0Var2);
            if (indexOf >= 0 && indexOf2 >= 0) {
                for (int i = 0; i < arrayList.size(); i++) {
                    ql0 ql0Var3 = (ql0) arrayList.get(i);
                    long j = ql0Var3.t;
                    if (j != 0) {
                        cp9Var.W(i, mt9.l((TL_iv.RichText) op9Var.v3.get(Long.valueOf(j))));
                    } else {
                        cp9Var.W(i, kt9.y(ql0Var3.b));
                    }
                }
                cp9Var.h0(Math.min(indexOf, indexOf2), Math.max(indexOf, indexOf2));
            }
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic8.run():void");
    }

    public ic8(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
