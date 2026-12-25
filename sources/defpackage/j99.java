package defpackage;

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
public final class j99 implements w3d {
    public final q99 a;

    public j99(q99 q99Var) {
        this.a = q99Var;
    }

    @Override
    public final void a(int i) {
        boolean z;
        q99 q99Var = this.a;
        int i2 = q99Var.s1;
        int i3 = 0;
        if (i >= i2) {
            z = true;
        } else {
            z = false;
        }
        if (i != i2) {
            q99Var.s1 = i;
        }
        lp7 lp7Var = q99Var.W0;
        if (lp7Var != null) {
            p99 p99Var = q99Var.H0;
            if (p99Var != null) {
                i3 = p99Var.j();
            }
            lp7Var.b(i - i3, z);
        }
    }

    @Override
    public final void b(float f, int i, int i2) {
        tz5 tz5Var;
        q99 q99Var = this.a;
        q99Var.B(f, i);
        if (i2 == 0) {
            int k = q99Var.H0.k(i);
            if (q99Var.m1) {
                k--;
            }
            q99Var.getCurrentItemView();
            int childCount = q99Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = q99Var.getChildAt(i3);
                if (childAt instanceof yg0) {
                    p99 p99Var = q99Var.H0;
                    int k2 = p99Var.k(p99Var.d.indexOf(childAt));
                    if (q99Var.m1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((yg0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < q99Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.v0(false);
                            }
                            tz5 tz5Var2 = (tz5) q99Var.a1.get(k2);
                            if (tz5Var2 != null) {
                                mk4 I = mk4.I(q99Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = tz5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    mk4.N.b(new h34(I, tL_fileLocationToBeDeprecated, (byte) 22));
                                }
                            }
                        } else if (z) {
                            ho l = imageReceiver.l();
                            if (l != null && (tz5Var = (tz5) q99Var.a1.get(k2)) != null) {
                                l.y(tz5Var.j, false, true);
                            }
                            imageReceiver.x0 = false;
                            imageReceiver.w0();
                        }
                    }
                }
            }
        }
    }

    @Override
    public final void c(int i) {
    }
}
