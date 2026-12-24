package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class soc implements qh9, sh9 {
    public final toc a;

    public soc(toc tocVar) {
        this.a = tocVar;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        long j;
        float f3;
        noc nocVar;
        toc tocVar = this.a;
        is0 is0Var = tocVar.U1;
        cq7 cq7Var = tocVar.Q1;
        HashSet hashSet = tocVar.X1;
        if (view instanceof gxb) {
            wc5 wc5Var = tocVar.n2;
            if (wc5Var != null) {
                wc5Var.run();
                tocVar.dismiss();
            }
        } else if (view instanceof aea) {
            aea aeaVar = (aea) view;
            TLRPC.User user = aeaVar.getUser();
            TLRPC.Chat chat = aeaVar.getChat();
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
                vpc vpcVar = tocVar.p2;
                if (vpcVar != null) {
                    yi2 yi2Var = tocVar.T1;
                    if (yi2Var != null && yi2Var.a.q) {
                        z = true;
                    }
                    vpcVar.a(Boolean.valueOf(z), hashSet);
                    tocVar.p2 = null;
                }
                tocVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                tocVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == tocVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                tocVar.Z0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                is0Var.setVisibility(0);
                ViewPropertyAnimator animate = is0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = bm.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(a73.h).setDuration(320L);
                if (isEmpty) {
                    nocVar = new noc(tocVar, (byte) 1);
                } else {
                    nocVar = null;
                }
                duration.withEndAction(nocVar).start();
                jda jdaVar = tocVar.f2;
                boolean z4 = !z3;
                if (jdaVar.E != z4) {
                    jdaVar.E = z4;
                    bm.e0(jdaVar.f, new hda(z4));
                }
            }
            tocVar.U0();
            cq7Var.b(true, hashSet, new noc(tocVar, (byte) 2), null);
            tocVar.c1(true, true);
            tocVar.V0();
        }
    }

    @Override
    public final boolean v(View view) {
        return false;
    }

    public soc(toc tocVar, m83 m83Var, int i) {
        this.a = tocVar;
    }

    @Override
    public final void g() {
    }

    @Override
    public final void m(float f) {
    }

    @Override
    public final void s(View view, float f, float f2) {
    }

    @Override
    public final boolean mo14f(float f, float f2, int i, View view) {
        toc tocVar = this.a;
        is0 is0Var = tocVar.U1;
        HashSet hashSet = tocVar.X1;
        if (view instanceof aea) {
            aea aeaVar = (aea) view;
            TLRPC.User user = aeaVar.getUser();
            long j = user != null ? user.id : -aeaVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                tocVar.d2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == tocVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                tocVar.Z0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                is0Var.setVisibility(0);
                is0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? bm.M(12.0f) : 0.0f).setInterpolator(a73.h).setDuration(320L).withEndAction(isEmpty ? new noc(tocVar, (byte) 6) : null).start();
                jda jdaVar = tocVar.f2;
                boolean z3 = !z2;
                if (jdaVar.E != z3) {
                    jdaVar.E = z3;
                    bm.e0(jdaVar.f, new hda(z3));
                }
            }
            tocVar.U0();
            tocVar.Q1.b(true, hashSet, new noc(tocVar, (byte) 8), null);
            tocVar.c1(true, true);
            tocVar.V0();
            return true;
        }
        return false;
    }
}
