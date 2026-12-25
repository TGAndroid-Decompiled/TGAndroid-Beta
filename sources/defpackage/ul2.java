package defpackage;

import android.content.ComponentName;
public final class ul2 implements Comparable {
    public final b2b a;
    public final ComponentName b;

    public ul2(b2b b2bVar, ComponentName componentName) {
        this.a = b2bVar;
        this.b = componentName;
    }

    @Override
    public final int compareTo(Object obj) {
        return this.a.m - ((ul2) obj).a.m;
    }
}
