package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class oj6 implements Runnable {
    public final byte a;
    public final long b;
    public final Object c;
    public final Object d;

    public oj6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj6.a():void");
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj6.b():void");
    }

    private final void c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj6.c():void");
    }

    private final void d() {
        ns8 ns8Var = (ns8) this.c;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.b;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        ns8Var.b(false);
    }

    private final void e() {
        xm9 xm9Var = (xm9) this.c;
        TLObject tLObject = (TLObject) this.d;
        long j = xm9Var.l;
        long j2 = this.b;
        if (j == j2) {
            xm9Var.l = 0L;
        }
        if (tLObject instanceof TL_stars.resaleStarGifts) {
            TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject;
            if (!resalestargifts.attributes.isEmpty()) {
                int i = xm9Var.a;
                ArrayList<xrc> arrayList = resalestargifts.attributes;
                long j3 = resalestargifts.attributes_hash;
                xm9.l(i).put(Long.valueOf(j2), new vm9(arrayList, j3));
                cn7 c0 = cn7.c0(i);
                c0.a.b(new p50(arrayList, c0, j2, j3, (byte) 13));
                if (xm9Var.m() == j2) {
                    xm9Var.z();
                    ubf ubfVar = xm9Var.d;
                    if (ubfVar != null) {
                        ubfVar.a(Boolean.FALSE);
                    }
                }
            }
        }
    }

    private final void f() {
        long j;
        px9 px9Var = (px9) this.c;
        long j2 = this.b;
        qz9 W1 = ((dc7) this.d).W1(pz9.a(j2));
        long[] jArr = (long[]) pz9.a.get(Long.valueOf(j2));
        if (jArr != null) {
            j = jArr[1];
        } else {
            j = 0;
        }
        if (W1 != null) {
            px9Var.a = W1;
        }
        if (j > 0 && px9Var.b > 0) {
            px9Var.b = j;
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oj6.run():void");
    }

    public oj6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
