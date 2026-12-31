package defpackage;

import android.view.View;
import java.util.HashSet;
public final class t39 implements fb9 {
    public final byte a;
    public final Object b;

    public t39(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        rb9 rb9Var;
        rb9 rb9Var2;
        rc9 N;
        a4f a4fVar = (a4f) this.b;
        int i2 = a4fVar.L;
        HashSet hashSet = a4fVar.x;
        if (view instanceof tg5) {
            tg5 tg5Var = (tg5) view;
            iqb iqbVar = (iqb) tg5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(iqbVar.id));
            long j = iqbVar.id;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                tg5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                tg5Var.c(true, true);
            }
            if (hashSet.isEmpty() && a4fVar.w != -1 && a4fVar.n.getVisibility() == 0) {
                a4fVar.w = -1;
                a4fVar.n.animate().setListener(null).cancel();
                a4fVar.n.animate().translationY(i2).setDuration(200L).setListener(new x3f(a4fVar, (byte) 0)).start();
                if (a4fVar.s.getVisibility() == 0) {
                    rb9Var2 = a4fVar.b;
                } else {
                    rb9Var2 = a4fVar.a;
                }
                rb9Var2.j1(false);
                int M0 = ((l86) rb9Var2.getLayoutManager()).M0();
                if ((M0 == rb9Var2.getAdapter().b() - 1 || (M0 == rb9Var2.getAdapter().b() - 2 && rb9Var2 == a4fVar.a)) && (N = rb9Var2.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == a4fVar.d.c - 2) {
                        bottom += pm.M(12.0f);
                    }
                    if (rb9Var2.getMeasuredHeight() - bottom <= i2) {
                        rb9Var2.setTranslationY(-(rb9Var2.getMeasuredHeight() - bottom));
                        rb9Var2.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                a4fVar.a.setPadding(0, 0, 0, 0);
                a4fVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && a4fVar.n.getVisibility() == 8 && a4fVar.w != 1) {
                a4fVar.w = 1;
                a4fVar.n.setVisibility(0);
                a4fVar.n.setTranslationY(i2);
                a4fVar.n.animate().setListener(null).cancel();
                a4fVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new x3f(a4fVar, (byte) 1)).start();
                a4fVar.a.setPadding(0, 0, 0, i2 - pm.M(12.0f));
                a4fVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                a4fVar.c.setText(rf6.a0("LeaveChats", null, 2131748635, rf6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (!hashSet.isEmpty()) {
                if (a4fVar.s.getVisibility() == 0) {
                    rb9Var = a4fVar.b;
                } else {
                    rb9Var = a4fVar.a;
                }
                int height = rb9Var.getHeight() - view.getBottom();
                if (height < i2) {
                    rb9Var.C0(0, i2 - height, null);
                }
            }
        }
    }

    @Override
    public final void f(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t39.f(int, android.view.View):void");
    }
}
