package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class tec implements j99, l99 {
    public final uec a;

    public tec(uec uecVar) {
        this.a = uecVar;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        long j;
        float f3;
        oec oecVar;
        uec uecVar = this.a;
        ds0 ds0Var = uecVar.Y1;
        rk7 rk7Var = uecVar.U1;
        HashSet hashSet = uecVar.b2;
        if (view instanceof tnb) {
            r75 r75Var = uecVar.r2;
            if (r75Var != null) {
                r75Var.run();
                uecVar.dismiss();
            }
        } else if (view instanceof w5a) {
            w5a w5aVar = (w5a) view;
            TLRPC.User user = w5aVar.getUser();
            TLRPC.Chat chat = w5aVar.getChat();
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
                kfc kfcVar = uecVar.t2;
                if (kfcVar != null) {
                    vh2 vh2Var = uecVar.X1;
                    if (vh2Var != null && vh2Var.a.q) {
                        z = true;
                    }
                    kfcVar.a(Boolean.valueOf(z), hashSet);
                    uecVar.t2 = null;
                }
                uecVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                uecVar.h2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == uecVar.c1() + 1) {
                hashSet.remove(Long.valueOf(j));
                uecVar.e1();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                ds0Var.setVisibility(0);
                ViewPropertyAnimator animate = ds0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = hm.L(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(r53.h).setDuration(320L);
                if (isEmpty) {
                    oecVar = new oec(uecVar, (byte) 1);
                } else {
                    oecVar = null;
                }
                duration.withEndAction(oecVar).start();
                f5a f5aVar = uecVar.j2;
                boolean z4 = !z3;
                if (f5aVar.E != z4) {
                    f5aVar.E = z4;
                    hm.d0(f5aVar.f, new d5a(z4));
                }
            }
            uecVar.Z0();
            rk7Var.b(true, hashSet, new oec(uecVar, (byte) 2), null);
            uecVar.h1(true, true);
            uecVar.a1();
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public tec(uec uecVar, e73 e73Var, int i) {
        this.a = uecVar;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    @Override
    public final boolean mo22h(float f, float f2, int i, View view) {
        uec uecVar = this.a;
        ds0 ds0Var = uecVar.Y1;
        HashSet hashSet = uecVar.b2;
        if (view instanceof w5a) {
            w5a w5aVar = (w5a) view;
            TLRPC.User user = w5aVar.getUser();
            long j = user != null ? user.id : -w5aVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                uecVar.h2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == uecVar.c1() + 1) {
                hashSet.remove(Long.valueOf(j));
                uecVar.e1();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                ds0Var.setVisibility(0);
                ds0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? hm.L(12.0f) : 0.0f).setInterpolator(r53.h).setDuration(320L).withEndAction(isEmpty ? new oec(uecVar, (byte) 6) : null).start();
                f5a f5aVar = uecVar.j2;
                boolean z3 = !z2;
                if (f5aVar.E != z3) {
                    f5aVar.E = z3;
                    hm.d0(f5aVar.f, new d5a(z3));
                }
            }
            uecVar.Z0();
            uecVar.U1.b(true, hashSet, new oec(uecVar, (byte) 8), null);
            uecVar.h1(true, true);
            uecVar.a1();
            return true;
        }
        return false;
    }
}
