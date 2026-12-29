package defpackage;

import android.content.SharedPreferences;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class me5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public me5(bd6 bd6Var, TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 12;
        this.b = bd6Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = tL_error;
    }

    private final void a() {
        zz6 zz6Var = (zz6) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        SharedPreferences sharedPreferences = (SharedPreferences) this.e;
        ArrayList arrayList = zz6Var.K1;
        if (tL_error == null && (tLObject instanceof vfd)) {
            vfd vfdVar = (vfd) tLObject;
            arrayList.clear();
            arrayList.addAll(vfdVar.reactions);
            zz6.X1(sharedPreferences, vfdVar.hash, vfdVar.reactions);
            zz6Var.getNotificationCenter().k(ex7.n3, 0L);
        }
        zz6Var.N1 = false;
    }

    private final void b() {
        ((zz6) this.b).e1(5, true, false, false, new wy6((boolean[]) this.c, (ArrayList[]) this.d, (ry6) this.e, (byte) 0));
    }

    private final void c() {
        zz6 zz6Var = (zz6) this.b;
        String[] strArr = (String[]) this.c;
        wz6 wz6Var = (wz6) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        for (String str : strArr) {
            if (zz6Var.F1.get(str) != null) {
                return;
            }
        }
        wz6Var.c(null, arrayList);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.me5.run():void");
    }

    public me5(pn6 pn6Var, TLObject tLObject, String str, TLRPC.TL_error tL_error) {
        this.a = (byte) 17;
        this.b = pn6Var;
        this.c = tLObject;
        this.e = str;
        this.d = tL_error;
    }

    public me5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public me5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public me5(String str, Serializable serializable, Serializable serializable2, Object obj, byte b) {
        this.a = b;
        this.e = str;
        this.b = serializable;
        this.c = serializable2;
        this.d = obj;
    }
}
