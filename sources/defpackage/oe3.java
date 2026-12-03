package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class oe3 {
    public final Context a;
    public final g43 b;
    public boolean c = false;

    public oe3(Context context) {
        this.a = context;
        this.b = new g43(context, (byte) 1);
    }

    public void a(android.content.Context r14, int r15, defpackage.v40 r16, android.os.Handler r17, defpackage.p84 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe3.a(android.content.Context, int, v40, android.os.Handler, p84, java.util.ArrayList):void");
    }

    public jc3 b(Context context) {
        return new a40(context, (byte) 2).b();
    }

    public void c(android.content.Context r18, int r19, android.os.Handler r20, defpackage.p84 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oe3.c(android.content.Context, int, android.os.Handler, p84, java.util.ArrayList):void");
    }

    public final th0[] d(Handler handler, p84 p84Var, p84 p84Var2, p84 p84Var3, p84 p84Var4) {
        ArrayList arrayList = new ArrayList();
        c(this.a, this.c ? 1 : 0, handler, p84Var, arrayList);
        Context context = this.a;
        a(this.a, this.c ? 1 : 0, b(context), handler, p84Var2, arrayList);
        arrayList.add(new urb(p84Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new fk7(p84Var4, looper));
        }
        arrayList.add(new db1());
        ?? obj = new Object();
        context.getClass();
        obj.a = context;
        arrayList.add(new or5(obj));
        return (th0[]) arrayList.toArray(new th0[0]);
    }
}
