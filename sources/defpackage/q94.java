package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class q94 {
    public static q94 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public q94(Context context) {
        this.d = context;
    }

    public static q94 c() {
        q94 q94Var = e;
        if (q94Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return q94Var;
    }

    public final r94 a() {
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
            return new r94(new uld((Context) this.d, (b9e) obj));
        }
        ue6.j("Invalid build options");
        return null;
    }

    public final o3d b(String str) {
        d();
        o3d o3dVar = (o3d) ((HashMap) this.d).get(str);
        if (o3dVar == null) {
            return null;
        }
        o3dVar.a = Math.max(o3dVar.a, System.currentTimeMillis());
        e();
        return o3dVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.c(new l3d(this, (byte) 1));
        }
    }

    public final void e() {
        gl.r(new l3d(this, (byte) 0));
        if (this.c) {
            return;
        }
        l3d l3dVar = new l3d(this, (byte) 0);
        boolean z = r11.a;
        gl.e3(l3dVar, 1000L);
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
