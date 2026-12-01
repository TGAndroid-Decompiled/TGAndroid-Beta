package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class p94 {
    public static p94 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public p94(Context context) {
        this.d = context;
    }

    public static p94 c() {
        p94 p94Var = e;
        if (p94Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return p94Var;
    }

    public final q94 a() {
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
            return new q94(new rld((Context) this.d, (y8e) obj));
        }
        te6.j("Invalid build options");
        return null;
    }

    public final l3d b(String str) {
        d();
        l3d l3dVar = (l3d) ((HashMap) this.d).get(str);
        if (l3dVar == null) {
            return null;
        }
        l3dVar.a = Math.max(l3dVar.a, System.currentTimeMillis());
        e();
        return l3dVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.c(new i3d(this, (byte) 1));
        }
    }

    public final void e() {
        gl.r(new i3d(this, (byte) 0));
        if (this.c) {
            return;
        }
        i3d i3dVar = new i3d(this, (byte) 0);
        boolean z = r11.a;
        gl.e3(i3dVar, 1000L);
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
