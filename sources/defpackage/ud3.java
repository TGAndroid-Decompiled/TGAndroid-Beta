package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class ud3 {
    public final Context a;
    public final m33 b;
    public boolean c = false;

    public ud3(Context context) {
        this.a = context;
        this.b = new m33(context, (byte) 1);
    }

    public void a(android.content.Context r14, int r15, defpackage.h40 r16, android.os.Handler r17, defpackage.t74 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud3.a(android.content.Context, int, h40, android.os.Handler, t74, java.util.ArrayList):void");
    }

    public pb3 b(Context context) {
        return new m30(context, (byte) 2).b();
    }

    public void c(android.content.Context r18, int r19, android.os.Handler r20, defpackage.t74 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ud3.c(android.content.Context, int, android.os.Handler, t74, java.util.ArrayList):void");
    }

    public final fh0[] d(Handler handler, t74 t74Var, t74 t74Var2, t74 t74Var3, t74 t74Var4) {
        ArrayList arrayList = new ArrayList();
        c(this.a, this.c ? 1 : 0, handler, t74Var, arrayList);
        Context context = this.a;
        a(this.a, this.c ? 1 : 0, b(context), handler, t74Var2, arrayList);
        arrayList.add(new wqb(t74Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new kj7(t74Var4, looper));
        }
        arrayList.add(new qa1());
        ?? obj = new Object();
        context.getClass();
        obj.a = context;
        arrayList.add(new sq5(obj));
        return (fh0[]) arrayList.toArray(new fh0[0]);
    }
}
