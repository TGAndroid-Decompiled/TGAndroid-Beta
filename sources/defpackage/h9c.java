package defpackage;

import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import java.lang.ref.WeakReference;
public final class h9c {
    public int a;
    public int b = -1;
    public byte c;
    public float d;
    public WeakReference e;
    public h8c f;
    public int g;
    public PorterDuff.Mode h;
    public PorterDuffColorFilter i;
    public WeakReference j;
    public boolean k;
    public byte l;
    public boolean m;
    public k9c n;
    public l9c o;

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
        h8c h8cVar = this.f;
        if (h8cVar == null) {
            WeakReference weakReference = this.e;
            if (weakReference != null) {
                h8cVar = (h8c) weakReference.get();
            } else {
                h8cVar = null;
            }
        }
        return n9c.P(i, i2, b, f, h8cVar);
    }

    public final void c(int i, int i2, int i3, float f, h8c h8cVar) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = f;
        if (h8cVar == null) {
            this.e = null;
            this.f = null;
            return;
        }
        Class<?> cls = h8cVar.getClass();
        if (!cls.isSynthetic() && !cls.getName().contains("$$Lambda") && !cls.getName().contains("$$ExternalSynthetic")) {
            this.e = new WeakReference(h8cVar);
            this.f = null;
            return;
        }
        this.e = null;
        this.f = h8cVar;
    }
}
