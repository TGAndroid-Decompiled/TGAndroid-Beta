package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
public final class pif implements gb9, ib9 {
    public final qif a;

    public pif(qif qifVar) {
        this.a = qifVar;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        long j;
        float f3;
        jif jifVar;
        qif qifVar = this.a;
        os0 os0Var = qifVar.X1;
        yl7 yl7Var = qifVar.T1;
        HashSet hashSet = qifVar.a2;
        if (view instanceof rre) {
            ib5 ib5Var = qifVar.q2;
            if (ib5Var != null) {
                ib5Var.run();
                qifVar.dismiss();
            }
        } else if (view instanceof b7a) {
            b7a b7aVar = (b7a) view;
            s8d user = b7aVar.getUser();
            iqb chat = b7aVar.getChat();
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
                rjf rjfVar = qifVar.s2;
                if (rjfVar != null) {
                    xg2 xg2Var = qifVar.W1;
                    if (xg2Var != null && xg2Var.a.q) {
                        z = true;
                    }
                    rjfVar.a(Boolean.valueOf(z), hashSet);
                    qifVar.s2 = null;
                }
                qifVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                qifVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == qifVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                qifVar.Z0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                os0Var.setVisibility(0);
                ViewPropertyAnimator animate = os0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = pm.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(t43.h).setDuration(320L);
                if (isEmpty) {
                    jifVar = new jif(qifVar, (byte) 1);
                } else {
                    jifVar = null;
                }
                duration.withEndAction(jifVar).start();
                j6a j6aVar = qifVar.i2;
                boolean z4 = !z3;
                if (j6aVar.H != z4) {
                    j6aVar.H = z4;
                    pm.e0(j6aVar.f, new h6a(z4));
                }
            }
            qifVar.U0();
            yl7Var.b(true, hashSet, new jif(qifVar, (byte) 2), null);
            qifVar.c1(true, true);
            qifVar.V0();
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public pif(qif qifVar, i63 i63Var, int i) {
        this.a = qifVar;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void h(float f) {
    }

    @Override
    public final void o(View view, float f, float f2) {
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        qif qifVar = this.a;
        os0 os0Var = qifVar.X1;
        HashSet hashSet = qifVar.a2;
        if (view instanceof b7a) {
            b7a b7aVar = (b7a) view;
            s8d user = b7aVar.getUser();
            long j = user != null ? user.id : -b7aVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                qifVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == qifVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                qifVar.Z0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                os0Var.setVisibility(0);
                os0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? pm.M(12.0f) : 0.0f).setInterpolator(t43.h).setDuration(320L).withEndAction(isEmpty ? new jif(qifVar, (byte) 6) : null).start();
                j6a j6aVar = qifVar.i2;
                boolean z3 = !z2;
                if (j6aVar.H != z3) {
                    j6aVar.H = z3;
                    pm.e0(j6aVar.f, new h6a(z3));
                }
            }
            qifVar.U0();
            qifVar.T1.b(true, hashSet, new jif(qifVar, (byte) 8), null);
            qifVar.c1(true, true);
            qifVar.V0();
            return true;
        }
        return false;
    }
}
