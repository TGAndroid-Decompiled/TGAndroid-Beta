package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class rhc implements ac9, cc9 {
    public final shc a;

    public rhc(shc shcVar) {
        this.a = shcVar;
    }

    @Override
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        long j;
        float f3;
        mhc mhcVar;
        shc shcVar = this.a;
        as0 as0Var = shcVar.U1;
        nm7 nm7Var = shcVar.Q1;
        HashSet hashSet = shcVar.X1;
        if (view instanceof pqb) {
            q95 q95Var = shcVar.n2;
            if (q95Var != null) {
                q95Var.run();
                shcVar.dismiss();
            }
        } else if (view instanceof o8a) {
            o8a o8aVar = (o8a) view;
            TLRPC.User user = o8aVar.getUser();
            TLRPC.Chat chat = o8aVar.getChat();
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
                iic iicVar = shcVar.p2;
                if (iicVar != null) {
                    di2 di2Var = shcVar.T1;
                    if (di2Var != null && di2Var.a.q) {
                        z = true;
                    }
                    iicVar.a(Boolean.valueOf(z), hashSet);
                    shcVar.p2 = null;
                }
                shcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                shcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == shcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                shcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                as0Var.setVisibility(0);
                ViewPropertyAnimator animate = as0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = ol.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(j63.h).setDuration(320L);
                if (isEmpty) {
                    mhcVar = new mhc(shcVar, (byte) 1);
                } else {
                    mhcVar = null;
                }
                duration.withEndAction(mhcVar).start();
                x7a x7aVar = shcVar.f2;
                boolean z4 = !z3;
                if (x7aVar.E != z4) {
                    x7aVar.E = z4;
                    ol.e0(x7aVar.f, new v7a(z4));
                }
            }
            shcVar.T0();
            nm7Var.b(true, hashSet, new mhc(shcVar, (byte) 2), null);
            shcVar.b1(true, true);
            shcVar.U0();
        }
    }

    public rhc(shc shcVar, v73 v73Var, int i) {
        this.a = shcVar;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void J(View view, float f, float f2) {
    }

    @Override
    public final boolean mo17h(float f, float f2, int i, View view) {
        shc shcVar = this.a;
        as0 as0Var = shcVar.U1;
        HashSet hashSet = shcVar.X1;
        if (view instanceof o8a) {
            o8a o8aVar = (o8a) view;
            TLRPC.User user = o8aVar.getUser();
            long j = user != null ? user.id : -o8aVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                shcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == shcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                shcVar.Y0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                as0Var.setVisibility(0);
                as0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? ol.M(12.0f) : 0.0f).setInterpolator(j63.h).setDuration(320L).withEndAction(isEmpty ? new mhc(shcVar, (byte) 6) : null).start();
                x7a x7aVar = shcVar.f2;
                boolean z3 = !z2;
                if (x7aVar.E != z3) {
                    x7aVar.E = z3;
                    ol.e0(x7aVar.f, new v7a(z3));
                }
            }
            shcVar.T0();
            shcVar.Q1.b(true, hashSet, new mhc(shcVar, (byte) 8), null);
            shcVar.b1(true, true);
            shcVar.U0();
            return true;
        }
        return false;
    }
}
