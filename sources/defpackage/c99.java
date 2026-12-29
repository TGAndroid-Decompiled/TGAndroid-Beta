package defpackage;

import android.view.View;
import java.util.HashSet;
public final class c99 implements qg9 {
    public final byte a;
    public final Object b;

    public c99(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        ch9 ch9Var;
        ch9 ch9Var2;
        ci9 N;
        eve eveVar = (eve) this.b;
        int i2 = eveVar.L;
        HashSet hashSet = eveVar.x;
        if (view instanceof sj5) {
            sj5 sj5Var = (sj5) view;
            bxb bxbVar = (bxb) sj5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(bxbVar.id));
            long j = bxbVar.id;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                sj5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                sj5Var.c(true, true);
            }
            if (hashSet.isEmpty() && eveVar.w != -1 && eveVar.n.getVisibility() == 0) {
                eveVar.w = -1;
                eveVar.n.animate().setListener(null).cancel();
                eveVar.n.animate().translationY(i2).setDuration(200L).setListener(new bve(eveVar, (byte) 0)).start();
                if (eveVar.s.getVisibility() == 0) {
                    ch9Var2 = eveVar.b;
                } else {
                    ch9Var2 = eveVar.a;
                }
                ch9Var2.j1(false);
                int M0 = ((xb6) ch9Var2.getLayoutManager()).M0();
                if ((M0 == ch9Var2.getAdapter().b() - 1 || (M0 == ch9Var2.getAdapter().b() - 2 && ch9Var2 == eveVar.a)) && (N = ch9Var2.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == eveVar.d.c - 2) {
                        bottom += nm.M(12.0f);
                    }
                    if (ch9Var2.getMeasuredHeight() - bottom <= i2) {
                        ch9Var2.setTranslationY(-(ch9Var2.getMeasuredHeight() - bottom));
                        ch9Var2.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                eveVar.a.setPadding(0, 0, 0, 0);
                eveVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && eveVar.n.getVisibility() == 8 && eveVar.w != 1) {
                eveVar.w = 1;
                eveVar.n.setVisibility(0);
                eveVar.n.setTranslationY(i2);
                eveVar.n.animate().setListener(null).cancel();
                eveVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new bve(eveVar, (byte) 1)).start();
                eveVar.a.setPadding(0, 0, 0, i2 - nm.M(12.0f));
                eveVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                eveVar.c.setText(fj6.a0("LeaveChats", null, 2131748635, fj6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (!hashSet.isEmpty()) {
                if (eveVar.s.getVisibility() == 0) {
                    ch9Var = eveVar.b;
                } else {
                    ch9Var = eveVar.a;
                }
                int height = ch9Var.getHeight() - view.getBottom();
                if (height < i2) {
                    ch9Var.C0(0, i2 - height, null);
                }
            }
        }
    }

    @Override
    public final void f(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c99.f(int, android.view.View):void");
    }
}
