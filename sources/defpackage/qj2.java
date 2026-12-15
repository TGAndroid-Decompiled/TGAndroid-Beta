package defpackage;

import android.content.ComponentName;
public final class qj2 implements Comparable {
    public final rta a;
    public final ComponentName b;

    public qj2(rta rtaVar, ComponentName componentName) {
        this.a = rtaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((qj2) obj).a.m;
    }
}
