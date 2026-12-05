package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class hjc implements id9, kd9 {
    public final ijc a;

    public hjc(ijc ijcVar) {
        this.a = ijcVar;
    }

    @Override
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        long j;
        float f3;
        cjc cjcVar;
        ijc ijcVar = this.a;
        bs0 bs0Var = ijcVar.U1;
        zm7 zm7Var = ijcVar.Q1;
        HashSet hashSet = ijcVar.X1;
        if (view instanceof dsb) {
            aa5 aa5Var = ijcVar.n2;
            if (aa5Var != null) {
                aa5Var.run();
                ijcVar.dismiss();
            }
        } else if (view instanceof w9a) {
            w9a w9aVar = (w9a) view;
            TLRPC.User user = w9aVar.getUser();
            TLRPC.Chat chat = w9aVar.getChat();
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
                yjc yjcVar = ijcVar.p2;
                if (yjcVar != null) {
                    di2 di2Var = ijcVar.T1;
                    if (di2Var != null && di2Var.a.q) {
                        z = true;
                    }
                    yjcVar.a(Boolean.valueOf(z), hashSet);
                    ijcVar.p2 = null;
                }
                ijcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ijcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ijcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ijcVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                bs0Var.setVisibility(0);
                ViewPropertyAnimator animate = bs0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = pl.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(j63.h).setDuration(320L);
                if (isEmpty) {
                    cjcVar = new cjc(ijcVar, (byte) 1);
                } else {
                    cjcVar = null;
                }
                duration.withEndAction(cjcVar).start();
                f9a f9aVar = ijcVar.f2;
                boolean z4 = !z3;
                if (f9aVar.E != z4) {
                    f9aVar.E = z4;
                    pl.e0(f9aVar.f, new d9a(z4));
                }
            }
            ijcVar.T0();
            zm7Var.b(true, hashSet, new cjc(ijcVar, (byte) 2), null);
            ijcVar.b1(true, true);
            ijcVar.U0();
        }
    }

    public hjc(ijc ijcVar, v73 v73Var, int i) {
        this.a = ijcVar;
    }

    @Override
    public final void k() {
    }

    @Override
    public final void l(float f) {
    }

    @Override
    public final void H(View view, float f, float f2) {
    }

    @Override
    public final boolean mo11f(float f, float f2, int i, View view) {
        ijc ijcVar = this.a;
        bs0 bs0Var = ijcVar.U1;
        HashSet hashSet = ijcVar.X1;
        if (view instanceof w9a) {
            w9a w9aVar = (w9a) view;
            TLRPC.User user = w9aVar.getUser();
            long j = user != null ? user.id : -w9aVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                ijcVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == ijcVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                ijcVar.Y0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                bs0Var.setVisibility(0);
                bs0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? pl.M(12.0f) : 0.0f).setInterpolator(j63.h).setDuration(320L).withEndAction(isEmpty ? new cjc(ijcVar, (byte) 6) : null).start();
                f9a f9aVar = ijcVar.f2;
                boolean z3 = !z2;
                if (f9aVar.E != z3) {
                    f9aVar.E = z3;
                    pl.e0(f9aVar.f, new d9a(z3));
                }
            }
            ijcVar.T0();
            ijcVar.Q1.b(true, hashSet, new cjc(ijcVar, (byte) 8), null);
            ijcVar.b1(true, true);
            ijcVar.U0();
            return true;
        }
        return false;
    }
}
