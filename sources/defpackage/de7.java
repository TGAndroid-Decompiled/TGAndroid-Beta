package defpackage;

import android.util.SparseIntArray;
import java.util.ArrayList;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.ui.NotificationsSettingsActivity;
public final class de7 implements Runnable {
    public final byte a;
    public final nv7 b;
    public final Cloneable c;
    public final Cloneable d;
    public final Cloneable e;
    public final Cloneable f;
    public final Cloneable h;
    public final Cloneable n;
    public final Cloneable r;
    public final Object s;
    public final Cloneable w;

    public de7(NotificationsSettingsActivity notificationsSettingsActivity, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, ArrayList arrayList7, ArrayList arrayList8, sx2 sx2Var) {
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
        this.s = sx2Var;
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.de7.run():void");
    }

    public de7(lj7 lj7Var, LongSparseIntArray longSparseIntArray, LongSparseIntArray longSparseIntArray2, SparseIntArray sparseIntArray, to6 to6Var, to6 to6Var2, to6 to6Var3, to6 to6Var4, to6 to6Var5, LongSparseIntArray longSparseIntArray3, byte b) {
        this.a = b;
        this.b = lj7Var;
        this.c = longSparseIntArray;
        this.d = longSparseIntArray2;
        this.e = sparseIntArray;
        this.f = to6Var;
        this.h = to6Var2;
        this.n = to6Var3;
        this.r = to6Var4;
        this.s = to6Var5;
        this.w = longSparseIntArray3;
    }
}
