package defpackage;

import android.content.ComponentName;
public final class qj2 implements Comparable {
    public final sta a;
    public final ComponentName b;

    public qj2(sta staVar, ComponentName componentName) {
        this.a = staVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((qj2) obj).a.m;
    }
}
