package defpackage;

import android.os.Bundle;
import java.util.HashMap;
import java.util.LinkedHashMap;
public abstract class g43 {
    public Object a;

    public g43(byte b) {
        switch (b) {
            case 2:
                this.a = new Object();
                return;
            case 3:
            default:
                this.a = new LinkedHashMap();
                return;
            case 4:
                this.a = new HashMap();
                return;
        }
    }

    public abstract Object a(Object obj);

    public Object b(f43 f43Var) {
        return null;
    }

    public final Object c(Object obj) {
        synchronized (((HashMap) this.a)) {
            if (((HashMap) this.a).containsKey(obj)) {
                return ((HashMap) this.a).get(obj);
            }
            Object a = a(obj);
            ((HashMap) this.a).put(obj, a);
            return a;
        }
    }

    public void d() {
        synchronized (this.a) {
        }
    }

    public final void e() {
        synchronized (this) {
        }
    }

    public final void f() {
        synchronized (this) {
        }
        e();
    }

    public final void g() {
        synchronized (this) {
        }
    }

    public g43(Object obj) {
        this.a = obj;
    }

    public g43(String str, Bundle bundle) {
        bundle.getClass();
        this.a = bundle;
    }

    public g43(e7d e7dVar, String str, zj5 zj5Var) {
        this.a = e7dVar;
    }
}
