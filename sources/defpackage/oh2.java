package defpackage;

import android.content.ComponentName;
public final class oh2 implements Comparable {
    public final tma a;
    public final ComponentName b;

    public oh2(tma tmaVar, ComponentName componentName) {
        this.a = tmaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((oh2) obj).a.m;
    }
}
