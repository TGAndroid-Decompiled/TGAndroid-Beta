package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class if3 implements pk9 {
    public final Context a;
    public final sl0 b;
    public boolean c = false;

    public if3(Context context) {
        this.a = context;
        this.b = new sl0(context, false);
    }

    @Override
    public final void a(ui0 ui0Var) {
        byte b = ui0Var.b;
    }

    @Override
    public final ui0[] b(Handler handler, z94 z94Var, z94 z94Var2, z94 z94Var3, z94 z94Var4) {
        ArrayList arrayList = new ArrayList();
        e(this.a, this.c ? 1 : 0, handler, z94Var, arrayList);
        Context context = this.a;
        c(this.a, this.c ? 1 : 0, d(context), handler, z94Var2, arrayList);
        arrayList.add(new tje(z94Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new tn7(z94Var4, looper));
        }
        arrayList.add(new tb1());
        ?? obj = new Object();
        context.getClass();
        obj.a = context;
        arrayList.add(new ku5(obj));
        return (ui0[]) arrayList.toArray(new ui0[0]);
    }

    public void c(android.content.Context r14, int r15, defpackage.a60 r16, android.os.Handler r17, defpackage.z94 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if3.c(android.content.Context, int, a60, android.os.Handler, z94, java.util.ArrayList):void");
    }

    public sc3 d(Context context) {
        return new d50(context, (byte) 2).b();
    }

    public void e(android.content.Context r18, int r19, android.os.Handler r20, defpackage.z94 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.if3.e(android.content.Context, int, android.os.Handler, z94, java.util.ArrayList):void");
    }
}
