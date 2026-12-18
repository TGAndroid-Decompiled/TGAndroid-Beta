package defpackage;

import android.content.ComponentName;
public final class tk2 implements Comparable {
    public final n1b a;
    public final ComponentName b;

    public tk2(n1b n1bVar, ComponentName componentName) {
        this.a = n1bVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((tk2) obj).a.m;
    }
}
