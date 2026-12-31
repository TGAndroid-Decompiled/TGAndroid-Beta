package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class ba4 {
    public static ba4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public ba4(Context context) {
        this.d = context;
    }

    public static ba4 c() {
        ba4 ba4Var = e;
        if (ba4Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return ba4Var;
    }

    public final ca4 a() {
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
            return new ca4(new bpg((Context) this.d, (ech) obj));
        }
        qf6.j("Invalid build options");
        return null;
    }

    public final d7g b(String str) {
        d();
        d7g d7gVar = (d7g) ((HashMap) this.d).get(str);
        if (d7gVar == null) {
            return null;
        }
        d7gVar.a = Math.max(d7gVar.a, System.currentTimeMillis());
        e();
        return d7gVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.b(new a7g(this, (byte) 1));
        }
    }

    public final void e() {
        pm.r(new a7g(this, (byte) 0));
        if (this.c) {
            return;
        }
        a7g a7gVar = new a7g(this, (byte) 0);
        boolean z = n21.a;
        pm.i3(a7gVar, 1000L);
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
