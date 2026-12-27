package defpackage;

import android.net.Uri;
import android.text.SpannableStringBuilder;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;
public final class vq7 implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public vq7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        y08 y08Var = (y08) this.b;
        ns5 ns5Var = (ns5) this.c;
        y08Var.getClass();
        an.F2(ns5Var);
        if (y08Var.F0 == ns5Var) {
            y08Var.F0 = null;
        }
    }

    private final void b() {
        int[] iArr = (int[]) this.c;
        y08 y08Var = (y08) ((WeakReference) this.b).get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i == 0 && y08Var != null) {
            u08 u08Var = y08Var.b[0];
            if (!y08Var.h) {
                boolean z = u08Var.E;
                ArrayList arrayList = u08Var.a;
                if (z) {
                    boolean z2 = u08Var.t;
                    if (z2 && u08Var.y) {
                        u08Var.A = true;
                        u08Var.x = true;
                    } else if (!u08Var.u) {
                        u08Var.B = z2;
                    } else {
                        y08Var.B1();
                        int size = arrayList.size() - 1;
                        while (size >= 0 && (!(arrayList.get(size) instanceof vh7) || !u08Var.g.contains(y08.M1(((vh7) arrayList.get(size)).k)))) {
                            size--;
                        }
                        HashSet hashSet = new HashSet();
                        for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                            if (arrayList.get(size2) instanceof vh7) {
                                hashSet.add(y08.N1(u08Var, size2));
                            } else {
                                arrayList.remove(size2);
                            }
                        }
                        a18 o0 = y08Var.o0(0);
                        if (o0 != null) {
                            ArrayList arrayList2 = o0.d;
                            int i2 = 0;
                            int i3 = 0;
                            while (i2 < arrayList2.size()) {
                                z08 z08Var = (z08) arrayList2.get(i2);
                                if (hashSet.contains(z08Var.i)) {
                                    int i4 = i2 - 1;
                                    arrayList2.remove(i2);
                                    z08Var.i = null;
                                    if (!z08Var.k && !z08Var.j) {
                                        o0.c.add(i3, z08Var);
                                        i2 = i4;
                                        i3++;
                                    } else {
                                        i2 = i4;
                                    }
                                }
                                i2++;
                            }
                        }
                        u08Var.v = false;
                        u08Var.w = false;
                        u08Var.A = false;
                        y08Var.z0(0);
                        y08Var.h2(true);
                        y08Var.Q1(0);
                        if (u08Var.t) {
                            u08Var.B = true;
                            y08Var.g2(u08Var);
                            return;
                        }
                        y08Var.y1(0, false);
                    }
                }
            }
        }
    }

    private final void c() {
        ((y08) this.b).g1((t08) this.c);
    }

    private final void d() {
        x51.b0((e) this.b).Q(2131624127, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void e() {
        ((m18) this.b).a.presentFragment(rx1.ra(((TLRPC.User) this.c).id));
    }

    private final void f() {
        ((m18) this.b).a.presentFragment(ProfileActivity.m3(((TLRPC.User[]) this.c)[0].id));
    }

    private final void g() {
        g31.r(((m18) this.b).a.getParentActivity(), Uri.parse(((o1c) this.c).url), true, false);
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vq7.run():void");
    }
}
