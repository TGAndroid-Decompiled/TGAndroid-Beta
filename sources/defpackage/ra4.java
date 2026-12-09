package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class ra4 {
    public static ra4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public ra4(Context context) {
        this.d = context;
    }

    public static ra4 c() {
        ra4 ra4Var = e;
        if (ra4Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return ra4Var;
    }

    public final sa4 a() {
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
            return new sa4(new ipd((Context) this.d, (oce) obj));
        }
        jh6.j("Invalid build options");
        return null;
    }

    public final e7d b(String str) {
        d();
        e7d e7dVar = (e7d) ((HashMap) this.d).get(str);
        if (e7dVar == null) {
            return null;
        }
        e7dVar.a = Math.max(e7dVar.a, System.currentTimeMillis());
        e();
        return e7dVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.b(new b7d(this, (byte) 1));
        }
    }

    public final void e() {
        bm.r(new b7d(this, (byte) 0));
        if (this.c) {
            return;
        }
        b7d b7dVar = new b7d(this, (byte) 0);
        boolean z = o21.a;
        bm.g3(b7dVar, 1000L);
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
