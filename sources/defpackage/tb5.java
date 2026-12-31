package defpackage;

import android.content.SharedPreferences;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;
public final class tb5 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public tb5(n96 n96Var, TLObject tLObject, HashSet hashSet, jxb jxbVar) {
        this.a = (byte) 12;
        this.b = n96Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = jxbVar;
    }

    private final void a() {
        cw6 cw6Var = (cw6) this.b;
        jxb jxbVar = (jxb) this.c;
        TLObject tLObject = (TLObject) this.d;
        SharedPreferences sharedPreferences = (SharedPreferences) this.e;
        ArrayList arrayList = cw6Var.K1;
        if (jxbVar == null && (tLObject instanceof fod)) {
            fod fodVar = (fod) tLObject;
            arrayList.clear();
            arrayList.addAll(fodVar.reactions);
            cw6.X1(sharedPreferences, fodVar.hash, fodVar.reactions);
            cw6Var.getNotificationCenter().k(ws7.n3, 0L);
        }
        cw6Var.N1 = false;
    }

    private final void b() {
        ((cw6) this.b).e1(5, true, false, false, new av6((boolean[]) this.c, (ArrayList[]) this.d, (vu6) this.e, (byte) 0));
    }

    private final void c() {
        cw6 cw6Var = (cw6) this.b;
        String[] strArr = (String[]) this.c;
        zv6 zv6Var = (zv6) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        for (String str : strArr) {
            if (cw6Var.F1.get(str) != null) {
                return;
            }
        }
        zv6Var.c(null, arrayList);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tb5.run():void");
    }

    public tb5(yj6 yj6Var, TLObject tLObject, String str, jxb jxbVar) {
        this.a = (byte) 17;
        this.b = yj6Var;
        this.c = tLObject;
        this.e = str;
        this.d = jxbVar;
    }

    public tb5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public tb5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public tb5(String str, Serializable serializable, Serializable serializable2, Object obj, byte b) {
        this.a = b;
        this.e = str;
        this.b = serializable;
        this.c = serializable2;
        this.d = obj;
    }
}
