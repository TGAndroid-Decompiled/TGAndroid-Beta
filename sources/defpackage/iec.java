package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class iec implements a99, c99 {
    public final jec a;

    public iec(jec jecVar) {
        this.a = jecVar;
    }

    @Override
    public final boolean C(View view) {
        return false;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        long j;
        float f3;
        dec decVar;
        jec jecVar = this.a;
        dr0 dr0Var = jecVar.Y1;
        wj7 wj7Var = jecVar.U1;
        HashSet hashSet = jecVar.b2;
        if (view instanceof hnb) {
            w65 w65Var = jecVar.r2;
            if (w65Var != null) {
                w65Var.run();
                jecVar.dismiss();
            }
        } else if (view instanceof p5a) {
            p5a p5aVar = (p5a) view;
            TLRPC.User user = p5aVar.getUser();
            TLRPC.Chat chat = p5aVar.getChat();
            if (user == null) {
                if (chat != null) {
                    j = -chat.id;
                } else {
                    return;
                }
            } else {
                j = user.id;
            }
            boolean z = false;
            if (hashSet.isEmpty()) {
                hashSet.add(Long.valueOf(j));
                zec zecVar = jecVar.t2;
                if (zecVar != null) {
                    xg2 xg2Var = jecVar.X1;
                    if (xg2Var != null && xg2Var.a.q) {
                        z = true;
                    }
                    zecVar.a(Boolean.valueOf(z), hashSet);
                    jecVar.t2 = null;
                }
                jecVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                jecVar.h2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == jecVar.c1() + 1) {
                hashSet.remove(Long.valueOf(j));
                jecVar.e1();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                dr0Var.setVisibility(0);
                ViewPropertyAnimator animate = dr0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = gl.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(t43.h).setDuration(320L);
                if (isEmpty) {
                    decVar = new dec(jecVar, (byte) 1);
                } else {
                    decVar = null;
                }
                duration.withEndAction(decVar).start();
                y4a y4aVar = jecVar.j2;
                boolean z4 = !z3;
                if (y4aVar.E != z4) {
                    y4aVar.E = z4;
                    gl.e0(y4aVar.f, new w4a(z4));
                }
            }
            jecVar.Z0();
            wj7Var.b(true, hashSet, new dec(jecVar, (byte) 2), null);
            jecVar.h1(true, true);
            jecVar.a1();
        }
    }

    public iec(jec jecVar, f63 f63Var, int i) {
        this.a = jecVar;
    }

    @Override
    public final void f() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void u(View view, float f, float f2) {
    }

    @Override
    public final boolean mo8d(float f, float f2, int i, View view) {
        jec jecVar = this.a;
        dr0 dr0Var = jecVar.Y1;
        HashSet hashSet = jecVar.b2;
        if (view instanceof p5a) {
            p5a p5aVar = (p5a) view;
            TLRPC.User user = p5aVar.getUser();
            long j = user != null ? user.id : -p5aVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                jecVar.h2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == jecVar.c1() + 1) {
                hashSet.remove(Long.valueOf(j));
                jecVar.e1();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                dr0Var.setVisibility(0);
                dr0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? gl.M(12.0f) : 0.0f).setInterpolator(t43.h).setDuration(320L).withEndAction(isEmpty ? new dec(jecVar, (byte) 6) : null).start();
                y4a y4aVar = jecVar.j2;
                boolean z3 = !z2;
                if (y4aVar.E != z3) {
                    y4aVar.E = z3;
                    gl.e0(y4aVar.f, new w4a(z3));
                }
            }
            jecVar.Z0();
            jecVar.U1.b(true, hashSet, new dec(jecVar, (byte) 8), null);
            jecVar.h1(true, true);
            jecVar.a1();
            return true;
        }
        return false;
    }
}
