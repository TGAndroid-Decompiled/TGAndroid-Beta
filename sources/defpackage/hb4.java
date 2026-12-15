package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class hb4 {
    public static hb4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public hb4(Context context) {
        this.d = context;
    }

    public static hb4 c() {
        hb4 hb4Var = e;
        if (hb4Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return hb4Var;
    }

    public final ib4 a() {
        boolean z;
        ?? obj = new Object();
        boolean z2 = this.c;
        obj.a = z2 ? 1 : 0;
        boolean z3 = this.a;
        obj.b = z3 ? 1 : 0;
        boolean z4 = false;
        obj.c = 0;
        obj.d = false;
        obj.e = this.b;
        obj.f = -1.0f;
        if (!z2 && z3) {
            Log.e("FaceDetector", "Contour is not supported for non-SELFIE mode.");
            z = false;
        } else {
            z = true;
        }
        if (obj.b == 2 && obj.c == 1) {
            Log.e("FaceDetector", "Classification is not supported with contour.");
        } else {
            z4 = z;
        }
        if (z4) {
            return new ib4(new hrd((Context) this.d, (nee) obj));
        }
        ji6.j("Invalid build options");
        return null;
    }

    public final d9d b(String str) {
        d();
        d9d d9dVar = (d9d) ((HashMap) this.d).get(str);
        if (d9dVar == null) {
            return null;
        }
        d9dVar.a = Math.max(d9dVar.a, System.currentTimeMillis());
        e();
        return d9dVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.b(new a9d(this, (byte) 1));
        }
    }

    public final void e() {
        bm.r(new a9d(this, (byte) 0));
        if (this.c) {
            return;
        }
        a9d a9dVar = new a9d(this, (byte) 0);
        boolean z = o21.a;
        bm.g3(a9dVar, 1000L);
    }

    public final void f(int i) {
        if (i != 0 && i != 1 && i != 2) {
            StringBuilder sb = new StringBuilder(34);
            sb.append("Invalid landmark type: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        this.a = i;
    }

    public final void g(int i) {
        if (i != 0 && i != 1 && i != 2) {
            StringBuilder sb = new StringBuilder(25);
            sb.append("Invalid mode: ");
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        this.c = i;
    }
}
