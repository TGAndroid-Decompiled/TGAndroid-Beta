package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class s84 {
    public static s84 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public s84(Context context) {
        this.d = context;
    }

    public static s84 c() {
        s84 s84Var = e;
        if (s84Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return s84Var;
    }

    public final t84 a() {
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
            return new t84(new zid((Context) this.d, (f6e) obj));
        }
        kr5.i("Invalid build options");
        return null;
    }

    public final t0d b(String str) {
        d();
        t0d t0dVar = (t0d) ((HashMap) this.d).get(str);
        if (t0dVar == null) {
            return null;
        }
        t0dVar.a = Math.max(t0dVar.a, System.currentTimeMillis());
        e();
        return t0dVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.c(new q0d(this, (byte) 1));
        }
    }

    public final void e() {
        gl.r(new q0d(this, (byte) 0));
        if (this.c) {
            return;
        }
        q0d q0dVar = new q0d(this, (byte) 0);
        boolean z = g11.a;
        gl.e3(q0dVar, 1000L);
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
