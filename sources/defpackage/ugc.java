package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ugc implements ib9, kb9 {
    public final vgc a;

    public ugc(vgc vgcVar) {
        this.a = vgcVar;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        long j;
        float f3;
        pgc pgcVar;
        vgc vgcVar = this.a;
        or0 or0Var = vgcVar.U1;
        yl7 yl7Var = vgcVar.Q1;
        HashSet hashSet = vgcVar.X1;
        if (view instanceof vpb) {
            x85 x85Var = vgcVar.n2;
            if (x85Var != null) {
                x85Var.run();
                vgcVar.dismiss();
            }
        } else if (view instanceof z7a) {
            z7a z7aVar = (z7a) view;
            TLRPC.User user = z7aVar.getUser();
            TLRPC.Chat chat = z7aVar.getChat();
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
                lhc lhcVar = vgcVar.p2;
                if (lhcVar != null) {
                    qh2 qh2Var = vgcVar.T1;
                    if (qh2Var != null && qh2Var.a.q) {
                        z = true;
                    }
                    lhcVar.a(Boolean.valueOf(z), hashSet);
                    vgcVar.p2 = null;
                }
                vgcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                vgcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == vgcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                vgcVar.Y0();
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
                    pgcVar = new pgc(vgcVar, (byte) 1);
                } else {
                    pgcVar = null;
                }
                duration.withEndAction(pgcVar).start();
                i7a i7aVar = vgcVar.f2;
                boolean z4 = !z3;
                if (i7aVar.E != z4) {
                    i7aVar.E = z4;
                    gl.e0(i7aVar.f, new g7a(z4));
                }
            }
            vgcVar.T0();
            yl7Var.b(true, hashSet, new pgc(vgcVar, (byte) 2), null);
            vgcVar.b1(true, true);
            vgcVar.U0();
        }
    }

    public ugc(vgc vgcVar, c73 c73Var, int i) {
        this.a = vgcVar;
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
    public final boolean mo23h(float f, float f2, int i, View view) {
        vgc vgcVar = this.a;
        or0 or0Var = vgcVar.U1;
        HashSet hashSet = vgcVar.X1;
        if (view instanceof z7a) {
            z7a z7aVar = (z7a) view;
            TLRPC.User user = z7aVar.getUser();
            long j = user != null ? user.id : -z7aVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                vgcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == vgcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                vgcVar.Y0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                or0Var.setVisibility(0);
                or0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? gl.M(12.0f) : 0.0f).setInterpolator(q53.h).setDuration(320L).withEndAction(isEmpty ? new pgc(vgcVar, (byte) 6) : null).start();
                i7a i7aVar = vgcVar.f2;
                boolean z3 = !z2;
                if (i7aVar.E != z3) {
                    i7aVar.E = z3;
                    gl.e0(i7aVar.f, new g7a(z3));
                }
            }
            vgcVar.T0();
            vgcVar.Q1.b(true, hashSet, new pgc(vgcVar, (byte) 8), null);
            vgcVar.b1(true, true);
            vgcVar.U0();
            return true;
        }
        return false;
    }
}
