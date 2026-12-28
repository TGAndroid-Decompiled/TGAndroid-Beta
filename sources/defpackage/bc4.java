package defpackage;

import android.content.Context;
import android.util.Log;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
public final class bc4 {
    public static bc4 e;
    public boolean a = false;
    public boolean b = true;
    public boolean c = false;
    public Object d;

    public bc4(Context context) {
        this.d = context;
    }

    public static bc4 c() {
        bc4 bc4Var = e;
        if (bc4Var == null) {
            ?? obj = new Object();
            e = obj;
            return obj;
        }
        return bc4Var;
    }

    public final cc4 a() {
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
            return new cc4(new sdg((Context) this.d, (w0h) obj));
        }
        ji6.l("Invalid build options");
        return null;
    }

    public final ovf b(String str) {
        d();
        ovf ovfVar = (ovf) ((HashMap) this.d).get(str);
        if (ovfVar == null) {
            return null;
        }
        ovfVar.a = Math.max(ovfVar.a, System.currentTimeMillis());
        e();
        return ovfVar;
    }

    public final void d() {
        if (!this.a && !this.b) {
            this.b = true;
            if (((HashMap) this.d) == null) {
                this.d = new HashMap();
            }
            Utilities.e.b(new lvf(this, (byte) 1));
        }
    }

    public final void e() {
        nm.r(new lvf(this, (byte) 0));
        if (this.c) {
            return;
        }
        lvf lvfVar = new lvf(this, (byte) 0);
        boolean z = y21.a;
        nm.i3(lvfVar, 1000L);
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
