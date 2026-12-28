package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
public final class t6f implements ze9, bf9 {
    public final u6f a;

    public t6f(u6f u6fVar) {
        this.a = u6fVar;
    }

    @Override
    public final void e(float f, float f2, int i, View view) {
        long j;
        float f3;
        o6f o6fVar;
        u6f u6fVar = this.a;
        ys0 ys0Var = u6fVar.X1;
        zo7 zo7Var = u6fVar.T1;
        HashSet hashSet = u6fVar.a2;
        if (view instanceof tfe) {
            ae5 ae5Var = u6fVar.q2;
            if (ae5Var != null) {
                ae5Var.run();
                u6fVar.dismiss();
            }
        } else if (view instanceof hba) {
            hba hbaVar = (hba) view;
            qzc user = hbaVar.getUser();
            tub chat = hbaVar.getChat();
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
                w7f w7fVar = u6fVar.s2;
                if (w7fVar != null) {
                    ji2 ji2Var = u6fVar.W1;
                    if (ji2Var != null && ji2Var.a.q) {
                        z = true;
                    }
                    w7fVar.a(Boolean.valueOf(z), hashSet);
                    u6fVar.s2 = null;
                }
                u6fVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                u6fVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == u6fVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                u6fVar.Z0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                ys0Var.setVisibility(0);
                ViewPropertyAnimator animate = ys0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = nm.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(h63.h).setDuration(320L);
                if (isEmpty) {
                    o6fVar = new o6f(u6fVar, (byte) 1);
                } else {
                    o6fVar = null;
                }
                duration.withEndAction(o6fVar).start();
                oaa oaaVar = u6fVar.i2;
                boolean z4 = !z3;
                if (oaaVar.H != z4) {
                    oaaVar.H = z4;
                    nm.e0(oaaVar.f, new maa(z4));
                }
            }
            u6fVar.U0();
            zo7Var.b(true, hashSet, new o6f(u6fVar, (byte) 2), null);
            u6fVar.c1(true, true);
            u6fVar.V0();
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    public t6f(u6f u6fVar, w73 w73Var, int i) {
        this.a = u6fVar;
    }

    @Override
    public final void j() {
    }

    @Override
    public final void p(float f) {
    }

    @Override
    public final void r(View view, float f, float f2) {
    }

    @Override
    public final boolean mo11e(float f, float f2, int i, View view) {
        u6f u6fVar = this.a;
        ys0 ys0Var = u6fVar.X1;
        HashSet hashSet = u6fVar.a2;
        if (view instanceof hba) {
            hba hbaVar = (hba) view;
            qzc user = hbaVar.getUser();
            long j = user != null ? user.id : -hbaVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                u6fVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == u6fVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                u6fVar.Z0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                ys0Var.setVisibility(0);
                ys0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? nm.M(12.0f) : 0.0f).setInterpolator(h63.h).setDuration(320L).withEndAction(isEmpty ? new o6f(u6fVar, (byte) 6) : null).start();
                oaa oaaVar = u6fVar.i2;
                boolean z3 = !z2;
                if (oaaVar.H != z3) {
                    oaaVar.H = z3;
                    nm.e0(oaaVar.f, new maa(z3));
                }
            }
            u6fVar.U0();
            u6fVar.T1.b(true, hashSet, new o6f(u6fVar, (byte) 8), null);
            u6fVar.c1(true, true);
            u6fVar.V0();
            return true;
        }
        return false;
    }
}
