package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;
public final class l1c {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public k0c f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public o1c n;
    public p1c o;

    public final boolean a() {
        WeakReference weakReference = this.e;
        if (weakReference != null && weakReference.get() == null) {
            return true;
        }
        return false;
    }

    public final int b() {
        int i = this.a;
        int i2 = this.b;
        byte b = this.c;
        float f = this.d;
        k0c k0cVar = this.f;
        if (k0cVar == null) {
            WeakReference weakReference = this.e;
            if (weakReference != null) {
                k0cVar = (k0c) weakReference.get();
            } else {
                k0cVar = null;
            }
        }
        return r1c.P(i, i2, b, f, k0cVar);
    }

    public final void c(int i, int i2, int i3, float f, k0c k0cVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (k0cVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = k0cVar.getClass();
        if (!cls.isSynthetic() && !cls.getName().contains("$$Lambda") && !cls.getName().contains("$$ExternalSynthetic")) {
            this.e = new WeakReference(k0cVar);
            this.f = null;
            return;
        }
        this.e = null;
        this.f = k0cVar;
    }
}
