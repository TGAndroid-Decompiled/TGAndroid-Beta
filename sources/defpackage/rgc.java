package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class rgc implements fb9, hb9 {
    public final sgc a;

    public rgc(sgc sgcVar) {
        this.a = sgcVar;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        long j;
        float f3;
        mgc mgcVar;
        sgc sgcVar = this.a;
        or0 or0Var = sgcVar.U1;
        xl7 xl7Var = sgcVar.Q1;
        HashSet hashSet = sgcVar.X1;
        if (view instanceof spb) {
            w85 w85Var = sgcVar.n2;
            if (w85Var != null) {
                w85Var.run();
                sgcVar.dismiss();
            }
        } else if (view instanceof w7a) {
            w7a w7aVar = (w7a) view;
            TLRPC.User user = w7aVar.getUser();
            TLRPC.Chat chat = w7aVar.getChat();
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
                ihc ihcVar = sgcVar.p2;
                if (ihcVar != null) {
                    qh2 qh2Var = sgcVar.T1;
                    if (qh2Var != null && qh2Var.a.q) {
                        z = true;
                    }
                    ihcVar.a(Boolean.valueOf(z), hashSet);
                    sgcVar.p2 = null;
                }
                sgcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                sgcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == sgcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                sgcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                or0Var.setVisibility(0);
                ViewPropertyAnimator animate = or0Var.animate();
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
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(q53.h).setDuration(320L);
                if (isEmpty) {
                    mgcVar = new mgc(sgcVar, (byte) 1);
                } else {
                    mgcVar = null;
                }
                duration.withEndAction(mgcVar).start();
                f7a f7aVar = sgcVar.f2;
                boolean z4 = !z3;
                if (f7aVar.E != z4) {
                    f7aVar.E = z4;
                    gl.e0(f7aVar.f, new d7a(z4));
                }
            }
            sgcVar.T0();
            xl7Var.b(true, hashSet, new mgc(sgcVar, (byte) 2), null);
            sgcVar.b1(true, true);
            sgcVar.U0();
        }
    }

    public rgc(sgc sgcVar, c73 c73Var, int i) {
        this.a = sgcVar;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }

    @Override
    public final boolean mo21h(float f, float f2, int i, View view) {
        sgc sgcVar = this.a;
        or0 or0Var = sgcVar.U1;
        HashSet hashSet = sgcVar.X1;
        if (view instanceof w7a) {
            w7a w7aVar = (w7a) view;
            TLRPC.User user = w7aVar.getUser();
            long j = user != null ? user.id : -w7aVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                sgcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == sgcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                sgcVar.Y0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                or0Var.setVisibility(0);
                or0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? gl.M(12.0f) : 0.0f).setInterpolator(q53.h).setDuration(320L).withEndAction(isEmpty ? new mgc(sgcVar, (byte) 6) : null).start();
                f7a f7aVar = sgcVar.f2;
                boolean z3 = !z2;
                if (f7aVar.E != z3) {
                    f7aVar.E = z3;
                    gl.e0(f7aVar.f, new d7a(z3));
                }
            }
            sgcVar.T0();
            sgcVar.Q1.b(true, hashSet, new mgc(sgcVar, (byte) 8), null);
            sgcVar.b1(true, true);
            sgcVar.U0();
            return true;
        }
        return false;
    }
}
