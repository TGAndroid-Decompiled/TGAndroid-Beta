package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class ja4 {
    public static ja4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public ja4(Context context) {
        this.d = context;
    }

    public static ja4 c() {
        ja4 ja4Var = e;
        if (ja4Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return ja4Var;
    }

    public final ka4 a() {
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
            return new ka4(new kod((Context) this.d, (qbe) obj));
        }
        zf6.i("Invalid build options");
        return null;
    }

    public final d6d b(String str) {
        d();
        d6d d6dVar = (d6d) ((HashMap) this.d).get(str);
        if (d6dVar == null) {
            return null;
        }
        d6dVar.a = Math.max(d6dVar.a, System.currentTimeMillis());
        e();
        return d6dVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.b(new a6d(this, (byte) 1));
        }
    }

    public final void e() {
        pl.r(new a6d(this, (byte) 0));
        if (this.c) {
            return;
        }
        a6d a6dVar = new a6d(this, (byte) 0);
        boolean z = e21.a;
        pl.f3(a6dVar, 1000L);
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
