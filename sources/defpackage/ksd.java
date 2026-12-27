package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;
public final class ksd {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public krd f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public nsd n;
    public osd o;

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
        krd krdVar = this.f;
        if (krdVar == null) {
            WeakReference weakReference = this.e;
            if (weakReference != null) {
                krdVar = (krd) weakReference.get();
            } else {
                krdVar = null;
            }
        }
        return qsd.P(i, i2, b, f, krdVar);
    }

    public final void c(int i, int i2, int i3, float f, krd krdVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (krdVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = krdVar.getClass();
        if (!cls.isSynthetic() && !cls.getName().contains("$$Lambda") && !cls.getName().contains("$$ExternalSynthetic")) {
            this.e = new WeakReference(krdVar);
            this.f = null;
            return;
        }
        this.e = null;
        this.f = krdVar;
    }
}
