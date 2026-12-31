package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class qd3 implements ff9 {
    public final Context a;
    public final f63 b;
    public boolean c = false;

    public qd3(Context context) {
        this.a = context;
        this.b = new f63(context);
    }

    @Override
    public final void a(oi0 oi0Var) {
        byte b = oi0Var.b;
    }

    @Override
    public final oi0[] b(Handler handler, y74 y74Var, y74 y74Var2, y74 y74Var3, y74 y74Var4) {
        ArrayList arrayList = new ArrayList();
        e(this.a, this.c ? 1 : 0, handler, y74Var, arrayList);
        Context context = this.a;
        c(this.a, this.c ? 1 : 0, d(context), handler, y74Var2, arrayList);
        arrayList.add(new vse(y74Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new nj7(y74Var4, looper));
        }
        arrayList.add(new eb1());
        arrayList.add(new cr5(new ml0(context)));
        return (oi0[]) arrayList.toArray(new oi0[0]);
    }

    public void c(android.content.Context r14, int r15, defpackage.v50 r16, android.os.Handler r17, defpackage.y74 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd3.c(android.content.Context, int, v50, android.os.Handler, y74, java.util.ArrayList):void");
    }

    public db3 d(Context context) {
        return new y40(context, (byte) 2).b();
    }

    public void e(android.content.Context r18, int r19, android.os.Handler r20, defpackage.y74 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd3.e(android.content.Context, int, android.os.Handler, y74, java.util.ArrayList):void");
    }
}
