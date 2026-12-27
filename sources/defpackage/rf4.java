package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class rf4 {
    public static rf4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public rf4(Context context) {
        this.d = context;
    }

    public static rf4 c() {
        rf4 rf4Var = e;
        if (rf4Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return rf4Var;
    }

    public final sf4 a() {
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
            return new sf4(new knf((Context) this.d, (oag) obj));
        }
        po6.j("Invalid build options");
        return null;
    }

    public final e5f b(String str) {
        d();
        e5f e5fVar = (e5f) ((HashMap) this.d).get(str);
        if (e5fVar == null) {
            return null;
        }
        e5fVar.a = Math.max(e5fVar.a, System.currentTimeMillis());
        e();
        return e5fVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.b(new b5f(this, (byte) 1));
        }
    }

    public final void e() {
        an.r(new b5f(this, (byte) 0));
        if (this.c) {
            return;
        }
        b5f b5fVar = new b5f(this, (byte) 0);
        boolean z = a41.a;
        an.i3(b5fVar, 1000L);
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
