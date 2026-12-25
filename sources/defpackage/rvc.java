package defpackage;

import android.view.View;
import android.view.ViewPropertyAnimator;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class rvc implements jn9, ln9 {
    public final svc a;

    public rvc(svc svcVar) {
        this.a = svcVar;
    }

    @Override
    public final boolean G(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        long j;
        float f3;
        mvc mvcVar;
        svc svcVar = this.a;
        zt0 zt0Var = svcVar.X1;
        tv7 tv7Var = svcVar.T1;
        HashSet hashSet = svcVar.a2;
        if (view instanceof w3c) {
            ji5 ji5Var = svcVar.q2;
            if (ji5Var != null) {
                ji5Var.run();
                svcVar.dismiss();
            }
        } else if (view instanceof qka) {
            qka qkaVar = (qka) view;
            TLRPC.User user = qkaVar.getUser();
            TLRPC.Chat chat = qkaVar.getChat();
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
                vwc vwcVar = svcVar.s2;
                if (vwcVar != null) {
                    dl2 dl2Var = svcVar.W1;
                    if (dl2Var != null && dl2Var.a.q) {
                        z = true;
                    }
                    vwcVar.a(Boolean.valueOf(z), hashSet);
                    svcVar.s2 = null;
                }
                svcVar.dismiss();
                return;
            }
            boolean z2 = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                svcVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == svcVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                svcVar.Z0();
                return;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z3 = !isEmpty;
            if (z2 != z3) {
                zt0Var.setVisibility(0);
                ViewPropertyAnimator animate = zt0Var.animate();
                float f4 = 0.0f;
                if (!isEmpty) {
                    f3 = 1.0f;
                } else {
                    f3 = 0.0f;
                }
                ViewPropertyAnimator alpha = animate.alpha(f3);
                if (isEmpty) {
                    f4 = cn.M(12.0f);
                }
                ViewPropertyAnimator duration = alpha.translationY(f4).setInterpolator(k93.h).setDuration(320L);
                if (isEmpty) {
                    mvcVar = new mvc(svcVar, (byte) 1);
                } else {
                    mvcVar = null;
                }
                duration.withEndAction(mvcVar).start();
                yja yjaVar = svcVar.i2;
                boolean z4 = !z3;
                if (yjaVar.H != z4) {
                    yjaVar.H = z4;
                    cn.e0(yjaVar.f, new wja(z4));
                }
            }
            svcVar.U0();
            tv7Var.b(true, hashSet, new mvc(svcVar, (byte) 2), null);
            svcVar.c1(true, true);
            svcVar.V0();
        }
    }

    public rvc(svc svcVar, za3 za3Var, int i) {
        this.a = svcVar;
    }

    @Override
    public final void e() {
    }

    @Override
    public final void j(float f) {
    }

    @Override
    public final void x(View view, float f, float f2) {
    }

    @Override
    public final boolean mo10f(float f, float f2, int i, View view) {
        svc svcVar = this.a;
        zt0 zt0Var = svcVar.X1;
        HashSet hashSet = svcVar.a2;
        if (view instanceof qka) {
            qka qkaVar = (qka) view;
            TLRPC.User user = qkaVar.getUser();
            long j = user != null ? user.id : -qkaVar.getChat().id;
            boolean z = !hashSet.isEmpty();
            if (hashSet.contains(Long.valueOf(j))) {
                hashSet.remove(Long.valueOf(j));
            } else {
                hashSet.add(Long.valueOf(j));
                svcVar.g2.put(Long.valueOf(j), user);
            }
            if (hashSet.size() == svcVar.X0() + 1) {
                hashSet.remove(Long.valueOf(j));
                svcVar.Z0();
                return true;
            }
            boolean isEmpty = hashSet.isEmpty();
            boolean z2 = !isEmpty;
            if (z != z2) {
                zt0Var.setVisibility(0);
                zt0Var.animate().alpha(!isEmpty ? 1.0f : 0.0f).translationY(isEmpty ? cn.M(12.0f) : 0.0f).setInterpolator(k93.h).setDuration(320L).withEndAction(isEmpty ? new mvc(svcVar, (byte) 6) : null).start();
                yja yjaVar = svcVar.i2;
                boolean z3 = !z2;
                if (yjaVar.H != z3) {
                    yjaVar.H = z3;
                    cn.e0(yjaVar.f, new wja(z3));
                }
            }
            svcVar.U0();
            svcVar.T1.b(true, hashSet, new mvc(svcVar, (byte) 8), null);
            svcVar.c1(true, true);
            svcVar.V0();
            return true;
        }
        return false;
    }
}
