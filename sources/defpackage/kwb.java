package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;
public final class kwb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public nvb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public nwb n;
    public owb o;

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
        nvb nvbVar = this.f;
        if (nvbVar == null) {
            WeakReference weakReference = this.e;
            if (weakReference != null) {
                nvbVar = (nvb) weakReference.get();
            } else {
                nvbVar = null;
            }
        }
        return qwb.P(i, i2, b, f, nvbVar);
    }

    public final void c(int i, int i2, int i3, float f, nvb nvbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (nvbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = nvbVar.getClass();
        if (!cls.isSynthetic() && !cls.getName().contains("$$Lambda") && !cls.getName().contains("$$ExternalSynthetic")) {
            this.e = new WeakReference(nvbVar);
            this.f = null;
            return;
        }
        this.e = null;
        this.f = nvbVar;
    }
}
