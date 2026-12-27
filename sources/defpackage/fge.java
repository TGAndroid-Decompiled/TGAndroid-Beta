package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class fge implements do9, fo9 {
    public final gge a;

    public fge(gge ggeVar) {
        this.a = ggeVar;
    }

    @Override
    public final void d(float f, float f2, int i, View view) {
        long j;
        float f3;
        age ageVar;
        gge ggeVar = this.a;
        vt0 vt0Var = ggeVar.X1;
        dw7 dw7Var = ggeVar.T1;
        HashSet hashSet = ggeVar.a2;
        if (view instanceof hod) {
            ei5 ei5Var = ggeVar.q2;
            if (ei5Var != null) {
                ei5Var.run();
                ggeVar.dismiss();
            }
        } else if (view instanceof jla) {
            jla jlaVar = (jla) view;
            TLRPC.User user = jlaVar.getUser();
            TLRPC.Chat chat = jlaVar.getChat();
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
                jhe jheVar = ggeVar.s2;
                if (jheVar != null) {
                    wk2 wk2Var = ggeVar.W1;
                    if (wk2Var != null && wk2Var.a.q) {
                        z = true;
                    }
                    jheVar.a(Boolean.valueOf(z), hashSet);
                    ggeVar.s2 = null;
                }
                ggeVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ggeVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ggeVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ggeVar.Z0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                vt0Var.setVisibility(0);
                ViewPropertyAnimator animate = vt0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = an.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(d93.h).setDuration(320L);
                if (isEmpty) {
                    ageVar = new age(ggeVar, (byte) 1);
                } else {
                    ageVar = null;
                }
                duration.withEndAction(ageVar).start();
                ska skaVar = ggeVar.i2;
                boolean z4 = !z3;
                if (skaVar.H != z4) {
                    skaVar.H = z4;
                    an.e0(skaVar.f, new qka(z4));
                }
            }
            ggeVar.U0();
            dw7Var.b(true, hashSet, new age(ggeVar, (byte) 2), null);
            ggeVar.c1(true, true);
            ggeVar.V0();
        }
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    public fge(gge ggeVar, ta3 ta3Var, int i) {
        this.a = ggeVar;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void q(View view, float f, float f2) {
    }

    @Override
    public final boolean mo9d(float f, float f2, int i, View view) {
        gge ggeVar = this.a;
        vt0 vt0Var = ggeVar.X1;
        HashSet hashSet = ggeVar.a2;
        if (view instanceof jla) {
            jla jlaVar = (jla) view;
            TLRPC.User user = jlaVar.getUser();
            long j = user != null ? user.id : -jlaVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ggeVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ggeVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ggeVar.Z0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                vt0Var.setVisibility(0);
                vt0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? an.M(12.0f) : 0.0f).setInterpolator(d93.h).setDuration(320L).withEndAction(isEmpty ? new age(ggeVar, (byte) 6) : null).start();
                ska skaVar = ggeVar.i2;
                boolean z3 = !z2;
                if (skaVar.H != z3) {
                    skaVar.H = z3;
                    an.e0(skaVar.f, new qka(z3));
                }
            }
            ggeVar.U0();
            ggeVar.T1.b(true, hashSet, new age(ggeVar, (byte) 8), null);
            ggeVar.c1(true, true);
            ggeVar.V0();
            return true;
        }
        return false;
    }
}
