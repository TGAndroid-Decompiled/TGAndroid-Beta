package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class pfc implements ga9, ia9 {
    public final qfc a;

    public pfc(qfc qfcVar) {
        this.a = qfcVar;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        long j;
        float f3;
        kfc kfcVar;
        qfc qfcVar = this.a;
        dr0 dr0Var = qfcVar.Y1;
        yk7 yk7Var = qfcVar.U1;
        HashSet hashSet = qfcVar.b2;
        if (view instanceof pob) {
            z75 z75Var = qfcVar.r2;
            if (z75Var != null) {
                z75Var.run();
                qfcVar.dismiss();
            }
        } else if (view instanceof w6a) {
            w6a w6aVar = (w6a) view;
            TLRPC.User user = w6aVar.getUser();
            TLRPC.Chat chat = w6aVar.getChat();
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
                ggc ggcVar = qfcVar.t2;
                if (ggcVar != null) {
                    yg2 yg2Var = qfcVar.X1;
                    if (yg2Var != null && yg2Var.a.q) {
                        z = true;
                    }
                    ggcVar.a(Boolean.valueOf(z), hashSet);
                    qfcVar.t2 = null;
                }
                qfcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                qfcVar.h2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == qfcVar.c1() + 1) {
                hashSet.remove(Long.valueOf(j));
                qfcVar.e1();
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
                    f4 = hl.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(v43.h).setDuration(320L);
                if (isEmpty) {
                    kfcVar = new kfc(qfcVar, (byte) 1);
                } else {
                    kfcVar = null;
                }
                duration.withEndAction(kfcVar).start();
                f6a f6aVar = qfcVar.j2;
                boolean z4 = !z3;
                if (f6aVar.E != z4) {
                    f6aVar.E = z4;
                    hl.e0(f6aVar.f, new d6a(z4));
                }
            }
            qfcVar.Z0();
            yk7Var.b(true, hashSet, new kfc(qfcVar, (byte) 2), null);
            qfcVar.h1(true, true);
            qfcVar.a1();
        }
    }

    @Override
    public final boolean r(View view) {
        return false;
    }

    public pfc(qfc qfcVar, i63 i63Var, int i) {
        this.a = qfcVar;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void i(float f) {
    }

    @Override
    public final void m(View view, float f, float f2) {
    }

    @Override
    public final boolean mo20h(float f, float f2, int i, View view) {
        qfc qfcVar = this.a;
        dr0 dr0Var = qfcVar.Y1;
        HashSet hashSet = qfcVar.b2;
        if (view instanceof w6a) {
            w6a w6aVar = (w6a) view;
            TLRPC.User user = w6aVar.getUser();
            long j = user != null ? user.id : -w6aVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                qfcVar.h2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == qfcVar.c1() + 1) {
                hashSet.remove(Long.valueOf(j));
                qfcVar.e1();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                dr0Var.setVisibility(0);
                dr0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? hl.M(12.0f) : 0.0f).setInterpolator(v43.h).setDuration(320L).withEndAction(isEmpty ? new kfc(qfcVar, (byte) 6) : null).start();
                f6a f6aVar = qfcVar.j2;
                boolean z3 = !z2;
                if (f6aVar.E != z3) {
                    f6aVar.E = z3;
                    hl.e0(f6aVar.f, new d6a(z3));
                }
            }
            qfcVar.Z0();
            qfcVar.U1.b(true, hashSet, new kfc(qfcVar, (byte) 8), null);
            qfcVar.h1(true, true);
            qfcVar.a1();
            return true;
        }
        return false;
    }
}
