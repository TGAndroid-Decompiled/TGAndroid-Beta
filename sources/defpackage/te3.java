package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class te3 {
    public final Context a;
    public final ik0 b;
    public boolean c = false;

    public te3(Context context) {
        this.a = context;
        this.b = new ik0(context, (byte) 2);
    }

    public void a(android.content.Context r14, int r15, defpackage.a50 r16, android.os.Handler r17, defpackage.s84 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te3.a(android.content.Context, int, a50, android.os.Handler, s84, java.util.ArrayList):void");
    }

    public nc3 b(Context context) {
        return new f40(context, (byte) 2).b();
    }

    public void c(android.content.Context r18, int r19, android.os.Handler r20, defpackage.s84 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.te3.c(android.content.Context, int, android.os.Handler, s84, java.util.ArrayList):void");
    }

    public final yh0[] d(Handler handler, s84 s84Var, s84 s84Var2, s84 s84Var3, s84 s84Var4) {
        ArrayList arrayList = new ArrayList();
        c(this.a, this.c ? 1 : 0, handler, s84Var, arrayList);
        Context context = this.a;
        a(this.a, this.c ? 1 : 0, b(context), handler, s84Var2, arrayList);
        arrayList.add(new otb(s84Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new wk7(s84Var4, looper));
        }
        arrayList.add(new ib1());
        arrayList.add(new cs5(new al0(context, (byte) 0)));
        return (yh0[]) arrayList.toArray(new yh0[0]);
    }
}
