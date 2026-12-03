package defpackage;

import android.os.Handler;
import java.util.ArrayList;
public final class tmb {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public tmb(Handler handler) {
        this.a = handler;
    }

    public static smb d() {
        smb smbVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            if (arrayList.isEmpty()) {
                smbVar = new Object();
            } else {
                smbVar = (smb) arrayList.remove(arrayList.size() - 1);
            }
        }
        return smbVar;
    }

    public final smb a(int i) {
        smb d = d();
        d.a = this.a.obtainMessage(i);
        return d;
    }

    public final smb b(int i, int i2, int i3) {
        smb d = d();
        d.a = this.a.obtainMessage(i, i2, i3);
        return d;
    }

    public final smb c(int i, Object obj) {
        smb d = d();
        d.a = this.a.obtainMessage(i, obj);
        return d;
    }

    public final void e(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void f() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void g(int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        v2f.f(z);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
