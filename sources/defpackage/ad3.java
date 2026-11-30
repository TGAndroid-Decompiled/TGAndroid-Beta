package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class ad3 {
    public final Context a;
    public final vj0 b;
    public boolean c = false;

    public ad3(Context context) {
        this.a = context;
        this.b = new vj0(context, 0);
    }

    public void a(android.content.Context r14, int r15, defpackage.x30 r16, android.os.Handler r17, defpackage.y64 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad3.a(android.content.Context, int, x30, android.os.Handler, y64, java.util.ArrayList):void");
    }

    public va3 b(Context context) {
        return new c30(context, (byte) 2).b();
    }

    public void c(android.content.Context r18, int r19, android.os.Handler r20, defpackage.y64 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ad3.c(android.content.Context, int, android.os.Handler, y64, java.util.ArrayList):void");
    }

    public final vg0[] d(Handler handler, y64 y64Var, y64 y64Var2, y64 y64Var3, y64 y64Var4) {
        ArrayList arrayList = new ArrayList();
        c(this.a, this.c ? 1 : 0, handler, y64Var, arrayList);
        Context context = this.a;
        a(this.a, this.c ? 1 : 0, b(context), handler, y64Var2, arrayList);
        arrayList.add(new tpb(y64Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new ki7(y64Var4, looper));
        }
        arrayList.add(new ea1());
        arrayList.add(new wp5(new vj0(context, (byte) 0)));
        return (vg0[]) arrayList.toArray(new vg0[0]);
    }
}
