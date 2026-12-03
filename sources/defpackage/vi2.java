package defpackage;

import android.content.ComponentName;
public final class vi2 implements Comparable {
    public final wpa a;
    public final ComponentName b;

    public vi2(wpa wpaVar, ComponentName componentName) {
        this.a = wpaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((vi2) obj).a.m;
    }
}
