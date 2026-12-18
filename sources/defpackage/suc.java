package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class suc implements qm9, sm9 {
    public final tuc a;

    public suc(tuc tucVar) {
        this.a = tucVar;
    }

    @Override
    public final boolean J(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        long j;
        float f3;
        nuc nucVar;
        tuc tucVar = this.a;
        at0 at0Var = tucVar.X1;
        vu7 vu7Var = tucVar.T1;
        HashSet hashSet = tucVar.a2;
        if (view instanceof b3c) {
            gh5 gh5Var = tucVar.q2;
            if (gh5Var != null) {
                gh5Var.run();
                tucVar.dismiss();
            }
        } else if (view instanceof yja) {
            yja yjaVar = (yja) view;
            TLRPC.User user = yjaVar.getUser();
            TLRPC.Chat chat = yjaVar.getChat();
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
                rvc rvcVar = tucVar.s2;
                if (rvcVar != null) {
                    ck2 ck2Var = tucVar.W1;
                    if (ck2Var != null && ck2Var.a.q) {
                        z = true;
                    }
                    rvcVar.a(Boolean.valueOf(z), hashSet);
                    tucVar.s2 = null;
                }
                tucVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                tucVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == tucVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                tucVar.Y0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                at0Var.setVisibility(0);
                ViewPropertyAnimator animate = at0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = cm.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(i83.h).setDuration(320L);
                if (isEmpty) {
                    nucVar = new nuc(tucVar, (byte) 1);
                } else {
                    nucVar = null;
                }
                duration.withEndAction(nucVar).start();
                hja hjaVar = tucVar.i2;
                boolean z4 = !z3;
                if (hjaVar.H != z4) {
                    hjaVar.H = z4;
                    cm.e0(hjaVar.f, new fja(z4));
                }
            }
            tucVar.T0();
            vu7Var.b(true, hashSet, new nuc(tucVar, (byte) 2), null);
            tucVar.b1(true, true);
            tucVar.U0();
        }
    }

    public suc(tuc tucVar, x93 x93Var, int i) {
        this.a = tucVar;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void y(View view, float f, float f2) {
    }

    @Override
    public final boolean mo9f(float f, float f2, int i, View view) {
        tuc tucVar = this.a;
        at0 at0Var = tucVar.X1;
        HashSet hashSet = tucVar.a2;
        if (view instanceof yja) {
            yja yjaVar = (yja) view;
            TLRPC.User user = yjaVar.getUser();
            long j = user != null ? user.id : -yjaVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                tucVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == tucVar.W0() + 1) {
                hashSet.remove(Long.valueOf(j));
                tucVar.Y0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                at0Var.setVisibility(0);
                at0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? cm.M(12.0f) : 0.0f).setInterpolator(i83.h).setDuration(320L).withEndAction(isEmpty ? new nuc(tucVar, (byte) 6) : null).start();
                hja hjaVar = tucVar.i2;
                boolean z3 = !z2;
                if (hjaVar.H != z3) {
                    hjaVar.H = z3;
                    cm.e0(hjaVar.f, new fja(z3));
                }
            }
            tucVar.T0();
            tucVar.T1.b(true, hashSet, new nuc(tucVar, (byte) 8), null);
            tucVar.b1(true, true);
            tucVar.U0();
            return true;
        }
        return false;
    }
}
