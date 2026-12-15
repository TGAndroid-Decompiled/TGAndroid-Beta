package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class kf3 {
    public final Context a;
    public final b53 b;
    public boolean c = false;

    public kf3(Context context) {
        this.a = context;
        this.b = new b53(context, (byte) 1);
    }

    public void a(android.content.Context r14, int r15, defpackage.g50 r16, android.os.Handler r17, defpackage.m94 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf3.a(android.content.Context, int, g50, android.os.Handler, m94, java.util.ArrayList):void");
    }

    public ed3 b(Context context) {
        return new k40(context, (byte) 2).b();
    }

    public void c(android.content.Context r18, int r19, android.os.Handler r20, defpackage.m94 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kf3.c(android.content.Context, int, android.os.Handler, m94, java.util.ArrayList):void");
    }

    public final ei0[] d(Handler handler, m94 m94Var, m94 m94Var2, m94 m94Var3, m94 m94Var4) {
        ArrayList arrayList = new ArrayList();
        c(this.a, this.c ? 1 : 0, handler, m94Var, arrayList);
        Context context = this.a;
        a(this.a, this.c ? 1 : 0, b(context), handler, m94Var2, arrayList);
        arrayList.add(new cwb(m94Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new qm7(m94Var4, looper));
        }
        arrayList.add(new qb1());
        arrayList.add(new du5(new gl0(context, (byte) 0)));
        return (ei0[]) arrayList.toArray(new ei0[0]);
    }
}
