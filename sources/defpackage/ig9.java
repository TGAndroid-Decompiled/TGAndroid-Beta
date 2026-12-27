package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ig9 implements co9 {
    public final byte a;
    public final Object b;

    public ig9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        oo9 oo9Var;
        oo9 oo9Var2;
        pp9 N;
        d1e d1eVar = (d1e) this.b;
        int i2 = d1eVar.L;
        HashSet hashSet = d1eVar.x;
        if (view instanceof dp5) {
            dp5 dp5Var = (dp5) view;
            TLRPC.Chat chat = (TLRPC.Chat) dp5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(chat.id));
            long j = chat.id;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                dp5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                dp5Var.c(true, true);
            }
            if (hashSet.isEmpty() && d1eVar.w != -1 && d1eVar.n.getVisibility() == 0) {
                d1eVar.w = -1;
                d1eVar.n.animate().setListener(null).cancel();
                d1eVar.n.animate().translationY(i2).setDuration(200L).setListener(new z0e(d1eVar, (byte) 0)).start();
                if (d1eVar.s.getVisibility() == 0) {
                    oo9Var2 = d1eVar.b;
                } else {
                    oo9Var2 = d1eVar.a;
                }
                oo9Var2.j1(false);
                int M0 = ((xh6) oo9Var2.getLayoutManager()).M0();
                if ((M0 == oo9Var2.getAdapter().b() - 1 || (M0 == oo9Var2.getAdapter().b() - 2 && oo9Var2 == d1eVar.a)) && (N = oo9Var2.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == d1eVar.d.c - 2) {
                        bottom += an.M(12.0f);
                    }
                    if (oo9Var2.getMeasuredHeight() - bottom <= i2) {
                        oo9Var2.setTranslationY(-(oo9Var2.getMeasuredHeight() - bottom));
                        oo9Var2.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                d1eVar.a.setPadding(0, 0, 0, 0);
                d1eVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && d1eVar.n.getVisibility() == 8 && d1eVar.w != 1) {
                d1eVar.w = 1;
                d1eVar.n.setVisibility(0);
                d1eVar.n.setTranslationY(i2);
                d1eVar.n.animate().setListener(null).cancel();
                d1eVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new z0e(d1eVar, (byte) 1)).start();
                d1eVar.a.setPadding(0, 0, 0, i2 - an.M(12.0f));
                d1eVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                d1eVar.c.setText(qo6.a0("LeaveChats", null, 2131748638, qo6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (!hashSet.isEmpty()) {
                if (d1eVar.s.getVisibility() == 0) {
                    oo9Var = d1eVar.b;
                } else {
                    oo9Var = d1eVar.a;
                }
                int height = oo9Var.getHeight() - view.getBottom();
                if (height < i2) {
                    oo9Var.C0(0, i2 - height, null);
                }
            }
        }
    }

    @Override
    public final void e(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ig9.e(int, android.view.View):void");
    }
}
