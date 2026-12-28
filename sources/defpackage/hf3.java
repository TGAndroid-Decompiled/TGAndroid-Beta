package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class hf3 implements xi9 {
    public final Context a;
    public final sl0 b;
    public boolean c = false;

    public hf3(Context context) {
        this.a = context;
        this.b = new sl0(context, false);
    }

    @Override
    public final void a(ui0 ui0Var) {
        byte b = ui0Var.b;
    }

    @Override
    public final ui0[] b(Handler handler, y94 y94Var, y94 y94Var2, y94 y94Var3, y94 y94Var4) {
        ArrayList arrayList = new ArrayList();
        e(this.a, this.c ? 1 : 0, handler, y94Var, arrayList);
        Context context = this.a;
        c(this.a, this.c ? 1 : 0, d(context), handler, y94Var2, arrayList);
        arrayList.add(new xge(y94Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new om7(y94Var4, looper));
        }
        arrayList.add(new sb1());
        ?? obj = new Object();
        context.getClass();
        obj.a = context;
        arrayList.add(new iu5(obj));
        return (ui0[]) arrayList.toArray(new ui0[0]);
    }

    public void c(android.content.Context r14, int r15, defpackage.a60 r16, android.os.Handler r17, defpackage.y94 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf3.c(android.content.Context, int, a60, android.os.Handler, y94, java.util.ArrayList):void");
    }

    public rc3 d(Context context) {
        return new d50(context, (byte) 2).b();
    }

    public void e(android.content.Context r18, int r19, android.os.Handler r20, defpackage.y94 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hf3.e(android.content.Context, int, android.os.Handler, y94, java.util.ArrayList):void");
    }
}
