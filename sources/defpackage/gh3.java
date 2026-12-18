package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class gh3 implements qq9 {
    public final Context a;
    public final zk0 b;
    public boolean c = false;

    public gh3(Context context) {
        this.a = context;
        this.b = new zk0(context, false);
    }

    @Override
    public final void a(qi0 qi0Var) {
        byte b = qi0Var.b;
    }

    @Override
    public final qi0[] b(Handler handler, pc4 pc4Var, pc4 pc4Var2, pc4 pc4Var3, pc4 pc4Var4) {
        ArrayList arrayList = new ArrayList();
        e(this.a, this.c ? 1 : 0, handler, pc4Var, arrayList);
        Context context = this.a;
        c(this.a, this.c ? 1 : 0, d(context), handler, pc4Var2, arrayList);
        arrayList.add(new f4c(pc4Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new js7(pc4Var4, looper));
        }
        arrayList.add(new hc1());
        arrayList.add(new zy5(new rl0(context, (byte) 0)));
        return (qi0[]) arrayList.toArray(new qi0[0]);
    }

    public void c(android.content.Context r14, int r15, defpackage.r50 r16, android.os.Handler r17, defpackage.pc4 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh3.c(android.content.Context, int, r50, android.os.Handler, pc4, java.util.ArrayList):void");
    }

    public te3 d(Context context) {
        return new u40(context, (byte) 2).b();
    }

    public void e(android.content.Context r18, int r19, android.os.Handler r20, defpackage.pc4 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gh3.e(android.content.Context, int, android.os.Handler, pc4, java.util.ArrayList):void");
    }
}
