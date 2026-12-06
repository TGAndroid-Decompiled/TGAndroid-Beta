package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class na4 {
    public static na4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public na4(Context context) {
        this.d = context;
    }

    public static na4 c() {
        na4 na4Var = e;
        if (na4Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return na4Var;
    }

    public final oa4 a() {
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
            return new oa4(new pod((Context) this.d, (vbe) obj));
        }
        eg6.i("Invalid build options");
        return null;
    }

    public final k6d b(String str) {
        d();
        k6d k6dVar = (k6d) ((HashMap) this.d).get(str);
        if (k6dVar == null) {
            return null;
        }
        k6dVar.a = Math.max(k6dVar.a, System.currentTimeMillis());
        e();
        return k6dVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.b(new h6d(this, (byte) 1));
        }
    }

    public final void e() {
        ul.r(new h6d(this, (byte) 0));
        if (this.c) {
            return;
        }
        h6d h6dVar = new h6d(this, (byte) 0);
        boolean z = j21.a;
        ul.f3(h6dVar, 1000L);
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
