package defpackage;

import android.view.View;
import java.util.HashSet;
public final class i79 implements ye9 {
    public final byte a;
    public final Object b;

    public i79(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        kf9 kf9Var;
        kf9 kf9Var2;
        kg9 N;
        dse dseVar = (dse) this.b;
        int i2 = dseVar.L;
        HashSet hashSet = dseVar.x;
        if (view instanceof qj5) {
            qj5 qj5Var = (qj5) view;
            tub tubVar = (tub) qj5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(tubVar.id));
            long j = tubVar.id;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                qj5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                qj5Var.c(true, true);
            }
            if (hashSet.isEmpty() && dseVar.w != -1 && dseVar.n.getVisibility() == 0) {
                dseVar.w = -1;
                dseVar.n.animate().setListener(null).cancel();
                dseVar.n.animate().translationY(i2).setDuration(200L).setListener(new ase(dseVar, (byte) 0)).start();
                if (dseVar.s.getVisibility() == 0) {
                    kf9Var2 = dseVar.b;
                } else {
                    kf9Var2 = dseVar.a;
                }
                kf9Var2.j1(false);
                int M0 = ((tb6) kf9Var2.getLayoutManager()).M0();
                if ((M0 == kf9Var2.getAdapter().b() - 1 || (M0 == kf9Var2.getAdapter().b() - 2 && kf9Var2 == dseVar.a)) && (N = kf9Var2.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == dseVar.d.c - 2) {
                        bottom += nm.M(12.0f);
                    }
                    if (kf9Var2.getMeasuredHeight() - bottom <= i2) {
                        kf9Var2.setTranslationY(-(kf9Var2.getMeasuredHeight() - bottom));
                        kf9Var2.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                dseVar.a.setPadding(0, 0, 0, 0);
                dseVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && dseVar.n.getVisibility() == 8 && dseVar.w != 1) {
                dseVar.w = 1;
                dseVar.n.setVisibility(0);
                dseVar.n.setTranslationY(i2);
                dseVar.n.animate().setListener(null).cancel();
                dseVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new ase(dseVar, (byte) 1)).start();
                dseVar.a.setPadding(0, 0, 0, i2 - nm.M(12.0f));
                dseVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                dseVar.c.setText(ki6.a0("LeaveChats", null, 2131748638, ki6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (!hashSet.isEmpty()) {
                if (dseVar.s.getVisibility() == 0) {
                    kf9Var = dseVar.b;
                } else {
                    kf9Var = dseVar.a;
                }
                int height = kf9Var.getHeight() - view.getBottom();
                if (height < i2) {
                    kf9Var.C0(0, i2 - height, null);
                }
            }
        }
    }

    @Override
    public final void f(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i79.f(int, android.view.View):void");
    }
}
