package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class ki3 implements is9 {
    public final Context a;
    public final zl0 b;
    public boolean c = false;

    public ki3(Context context) {
        this.a = context;
        this.b = new zl0(context, false);
    }

    @Override
    public final void a(qj0 qj0Var) {
        byte b = qj0Var.b;
    }

    @Override
    public final qj0[] b(Handler handler, ud4 ud4Var, ud4 ud4Var2, ud4 ud4Var3, ud4 ud4Var4) {
        ArrayList arrayList = new ArrayList();
        e(this.a, this.c ? 1 : 0, handler, ud4Var, arrayList);
        Context context = this.a;
        c(this.a, this.c ? 1 : 0, d(context), handler, ud4Var2, arrayList);
        arrayList.add(new h6c(ud4Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new vt7(ud4Var4, looper));
        }
        arrayList.add(new gd1());
        arrayList.add(new g06(new rm0(context, (byte) 0)));
        return (qj0[]) arrayList.toArray(new qj0[0]);
    }

    public void c(android.content.Context r14, int r15, defpackage.r60 r16, android.os.Handler r17, defpackage.ud4 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki3.c(android.content.Context, int, r60, android.os.Handler, ud4, java.util.ArrayList):void");
    }

    public wf3 d(Context context) {
        return new u50(context, (byte) 2).b();
    }

    public void e(android.content.Context r18, int r19, android.os.Handler r20, defpackage.ud4 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki3.e(android.content.Context, int, android.os.Handler, ud4, java.util.ArrayList):void");
    }
}
