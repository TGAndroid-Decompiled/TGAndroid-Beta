package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class ne3 {
    public final Context a;
    public final g43 b;
    public boolean c = false;

    public ne3(Context context) {
        this.a = context;
        this.b = new g43(context, (byte) 1);
    }

    public void a(android.content.Context r14, int r15, defpackage.v40 r16, android.os.Handler r17, defpackage.o84 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne3.a(android.content.Context, int, v40, android.os.Handler, o84, java.util.ArrayList):void");
    }

    public ic3 b(Context context) {
        return new a40(context, (byte) 2).b();
    }

    public void c(android.content.Context r18, int r19, android.os.Handler r20, defpackage.o84 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ne3.c(android.content.Context, int, android.os.Handler, o84, java.util.ArrayList):void");
    }

    public final th0[] d(Handler handler, o84 o84Var, o84 o84Var2, o84 o84Var3, o84 o84Var4) {
        ArrayList arrayList = new ArrayList();
        c(this.a, this.c ? 1 : 0, handler, o84Var, arrayList);
        Context context = this.a;
        a(this.a, this.c ? 1 : 0, b(context), handler, o84Var2, arrayList);
        arrayList.add(new htb(o84Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new qk7(o84Var4, looper));
        }
        arrayList.add(new db1());
        ?? obj = new Object();
        context.getClass();
        obj.a = context;
        arrayList.add(new vr5(obj));
        return (th0[]) arrayList.toArray(new th0[0]);
    }
}
