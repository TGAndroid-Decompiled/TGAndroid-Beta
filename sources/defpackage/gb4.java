package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class gb4 {
    public static gb4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public gb4(Context context) {
        this.d = context;
    }

    public static gb4 c() {
        gb4 gb4Var = e;
        if (gb4Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return gb4Var;
    }

    public final hb4 a() {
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
            return new hb4(new drd((Context) this.d, (jee) obj));
        }
        gi6.j("Invalid build options");
        return null;
    }

    public final z8d b(String str) {
        d();
        z8d z8dVar = (z8d) ((HashMap) this.d).get(str);
        if (z8dVar == null) {
            return null;
        }
        z8dVar.a = Math.max(z8dVar.a, System.currentTimeMillis());
        e();
        return z8dVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.b(new w8d(this, (byte) 1));
        }
    }

    public final void e() {
        bm.r(new w8d(this, (byte) 0));
        if (this.c) {
            return;
        }
        w8d w8dVar = new w8d(this, (byte) 0);
        boolean z = o21.a;
        bm.g3(w8dVar, 1000L);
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
