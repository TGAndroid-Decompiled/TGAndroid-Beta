package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.NotificationsSettingsActivity;
public final class v87 implements Runnable {
    public final byte a;
    public final ap7 b;
    public final Cloneable c;
    public final Cloneable d;
    public final Cloneable e;
    public final Cloneable f;
    public final Cloneable h;
    public final Cloneable n;
    public final Cloneable r;
    public final Object s;
    public final Cloneable w;

    public v87(NotificationsSettingsActivity notificationsSettingsActivity, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, ArrayList arrayList8, jv2 jv2Var) {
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
        this.s = jv2Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v87.run():void");
    }

    public v87(ce7 ce7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, SparseIntArray sparseIntArray, ej6 ej6Var, ej6 ej6Var2, ej6 ej6Var3, ej6 ej6Var4, ej6 ej6Var5, LongSparseIntArray longSparseIntArray3, byte b) {
        this.a = b;
        this.b = ce7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.e = sparseIntArray;
        this.f = ej6Var;
        this.h = ej6Var2;
        this.n = ej6Var3;
        this.r = ej6Var4;
        this.s = ej6Var5;
        this.w = longSparseIntArray3;
    }
}
