package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;
public final class urb {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public wqb f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public xrb n;
    public yrb o;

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
        wqb wqbVar = this.f;
        if (wqbVar == null) {
            WeakReference weakReference = this.e;
            if (weakReference != null) {
                wqbVar = (wqb) weakReference.get();
            } else {
                wqbVar = null;
            }
        }
        return asb.P(i, i2, b, f, wqbVar);
    }

    public final void c(int i, int i2, int i3, float f, wqb wqbVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (wqbVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = wqbVar.getClass();
        if (!cls.isSynthetic() && !cls.getName().contains("$$Lambda") && !cls.getName().contains("$$ExternalSynthetic")) {
            this.e = new WeakReference(wqbVar);
            this.f = null;
            return;
        }
        this.e = null;
        this.f = wqbVar;
    }
}
