package defpackage;

import android.content.ComponentName;
public final class ni2 implements Comparable {
    public final cna a;
    public final ComponentName b;

    public ni2(cna cnaVar, ComponentName componentName) {
        this.a = cnaVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((ni2) obj).a.m;
    }
}
