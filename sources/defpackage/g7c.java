package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;
public final class g7c {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public f6c f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public j7c n;
    public k7c o;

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
        f6c f6cVar = this.f;
        if (f6cVar == null) {
            WeakReference weakReference = this.e;
            if (weakReference != null) {
                f6cVar = (f6c) weakReference.get();
            } else {
                f6cVar = null;
            }
        }
        return m7c.P(i, i2, b, f, f6cVar);
    }

    public final void c(int i, int i2, int i3, float f, f6c f6cVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (f6cVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = f6cVar.getClass();
        if (!cls.isSynthetic() && !cls.getName().contains("$$Lambda") && !cls.getName().contains("$$ExternalSynthetic")) {
            this.e = new WeakReference(f6cVar);
            this.f = null;
            return;
        }
        this.e = null;
        this.f = f6cVar;
    }
}
