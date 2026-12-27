package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
public class bi3 implements cs9 {
    public final Context a;
    public final qa3 b;
    public boolean c = false;

    public bi3(Context context) {
        this.a = context;
        this.b = new qa3(context);
    }

    @Override
    public final void a(nj0 nj0Var) {
        byte b = nj0Var.b;
    }

    @Override
    public final nj0[] b(Handler handler, nd4 nd4Var, nd4 nd4Var2, nd4 nd4Var3, nd4 nd4Var4) {
        ArrayList arrayList = new ArrayList();
        e(this.a, this.c ? 1 : 0, handler, nd4Var, arrayList);
        Context context = this.a;
        c(this.a, this.c ? 1 : 0, d(context), handler, nd4Var2, arrayList);
        arrayList.add(new lpd(nd4Var3, handler.getLooper()));
        Looper looper = handler.getLooper();
        for (int i = 0; i < 4; i++) {
            arrayList.add(new rt7(nd4Var4, looper));
        }
        arrayList.add(new ad1());
        arrayList.add(new yz5(new om0(context, (byte) 0)));
        return (nj0[]) arrayList.toArray(new nj0[0]);
    }

    public void c(android.content.Context r14, int r15, defpackage.p60 r16, android.os.Handler r17, defpackage.nd4 r18, java.util.ArrayList r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi3.c(android.content.Context, int, p60, android.os.Handler, nd4, java.util.ArrayList):void");
    }

    public of3 d(Context context) {
        return new s50(context, (byte) 2).b();
    }

    public void e(android.content.Context r18, int r19, android.os.Handler r20, defpackage.nd4 r21, java.util.ArrayList r22) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bi3.e(android.content.Context, int, android.os.Handler, nd4, java.util.ArrayList):void");
    }
}
