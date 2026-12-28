package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class ti6 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public ti6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti6.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti6.b():void");
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti6.c():void");
    }

    private final void d() {
        vq8 vq8Var = (vq8) this.c;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.b;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        vq8Var.b(false);
    }

    private final void e() {
        long j;
        vv9 vv9Var = (vv9) this.c;
        long j2 = this.b;
        xx9 W1 = ((xa7) this.d).W1(wx9.a(j2));
        long[] jArr = (long[]) wx9.a.get(Long.valueOf(j2));
        if (jArr != null) {
            j = jArr[1];
        } else {
            j = 0;
        }
        if (W1 != null) {
            vv9Var.a = W1;
        }
        if (j > 0 && vv9Var.b > 0) {
            vv9Var.b = j;
        }
    }

    private final void f() {
        ew9 ew9Var = (ew9) this.c;
        ew9Var.H1 = this.b;
        ((Runnable) this.d).run();
        ew9Var.H1 = 0L;
    }

    private final void g() {
        long j;
        Bitmap bitmap = (Bitmap) this.d;
        ox9 ox9Var = (ox9) ((p77) this.c).b;
        ArrayList arrayList = ox9Var.P;
        ArrayList arrayList2 = ox9Var.Q;
        int size = arrayList2.size() - 1;
        if (!ox9Var.K && !ox9Var.r()) {
            long j2 = this.b;
            if (size < 0 || j2 >= ((Long) arrayList2.get(size)).longValue() + ox9Var.R) {
                arrayList.add(bitmap);
                arrayList2.add(Long.valueOf(j2));
                if (arrayList.size() > 48) {
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        if (size2 % 2 == 1) {
                            ((Bitmap) arrayList.remove(size2)).recycle();
                            arrayList2.remove(size2);
                        }
                    }
                    long j3 = ox9Var.R;
                    if (j3 == 0) {
                        j = 500000;
                    } else {
                        j = j3 << 1;
                    }
                    ox9Var.R = j;
                    return;
                }
                return;
            }
        }
        bitmap.recycle();
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ti6.run():void");
    }

    public ti6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
