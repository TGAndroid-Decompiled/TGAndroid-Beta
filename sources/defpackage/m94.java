package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class m94 {
    public static m94 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public m94(Context context) {
        this.d = context;
    }

    public static m94 c() {
        m94 m94Var = e;
        if (m94Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return m94Var;
    }

    public final n94 a() {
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
            return new n94(new ljd((Context) this.d, (s6e) obj));
        }
        no5.i("Invalid build options");
        return null;
    }

    public final e1d b(String str) {
        d();
        e1d e1dVar = (e1d) ((HashMap) this.d).get(str);
        if (e1dVar == null) {
            return null;
        }
        e1dVar.a = Math.max(e1dVar.a, System.currentTimeMillis());
        e();
        return e1dVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.c(new b1d(this, (byte) 1));
        }
    }

    public final void e() {
        hm.r(new b1d(this, (byte) 0));
        if (this.c) {
            return;
        }
        b1d b1dVar = new b1d(this, (byte) 0);
        boolean z = f21.a;
        hm.d3(b1dVar, 1000L);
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
