package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.NotificationsSettingsActivity;
public final class sk7 implements Runnable {
    public final byte a;
    public final r28 b;
    public final Cloneable c;
    public final Cloneable d;
    public final Cloneable e;
    public final Cloneable f;
    public final Cloneable h;
    public final Cloneable n;
    public final Cloneable r;
    public final Object s;
    public final Cloneable w;

    public sk7(NotificationsSettingsActivity notificationsSettingsActivity, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, ArrayList arrayList8, xz2 xz2Var) {
        this.a = (byte) 2;
        this.b = notificationsSettingsActivity;
        this.c = arrayList;
        this.d = arrayList2;
        this.w = arrayList3;
        this.e = arrayList4;
        this.f = arrayList5;
        this.h = arrayList6;
        this.n = arrayList7;
        this.r = arrayList8;
        this.s = xz2Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sk7.run():void");
    }

    public sk7(cq7 cq7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, SparseIntArray sparseIntArray, jv6 jv6Var, jv6 jv6Var2, jv6 jv6Var3, jv6 jv6Var4, jv6 jv6Var5, LongSparseIntArray longSparseIntArray3, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.e = sparseIntArray;
        this.f = jv6Var;
        this.h = jv6Var2;
        this.n = jv6Var3;
        this.r = jv6Var4;
        this.s = jv6Var5;
        this.w = longSparseIntArray3;
    }
}
