package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class nf9 implements in9 {
    public final byte a;
    public final Object b;

    public nf9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        un9 un9Var;
        un9 un9Var2;
        vo9 N;
        qgc qgcVar = (qgc) this.b;
        int i2 = qgcVar.L;
        HashSet hashSet = qgcVar.x;
        if (view instanceof ip5) {
            ip5 ip5Var = (ip5) view;
            TLRPC.Chat chat = (TLRPC.Chat) ip5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(chat.id));
            long j = chat.id;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                ip5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                ip5Var.c(true, true);
            }
            if (hashSet.isEmpty() && qgcVar.w != -1 && qgcVar.n.getVisibility() == 0) {
                qgcVar.w = -1;
                qgcVar.n.animate().setListener(null).cancel();
                qgcVar.n.animate().translationY(i2).setDuration(200L).setListener(new mgc(qgcVar, (byte) 0)).start();
                if (qgcVar.s.getVisibility() == 0) {
                    un9Var2 = qgcVar.b;
                } else {
                    un9Var2 = qgcVar.a;
                }
                un9Var2.j1(false);
                int M0 = ((bi6) un9Var2.getLayoutManager()).M0();
                if ((M0 == un9Var2.getAdapter().b() - 1 || (M0 == un9Var2.getAdapter().b() - 2 && un9Var2 == qgcVar.a)) && (N = un9Var2.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == qgcVar.d.c - 2) {
                        bottom += cn.M(12.0f);
                    }
                    if (un9Var2.getMeasuredHeight() - bottom <= i2) {
                        un9Var2.setTranslationY(-(un9Var2.getMeasuredHeight() - bottom));
                        un9Var2.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                qgcVar.a.setPadding(0, 0, 0, 0);
                qgcVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && qgcVar.n.getVisibility() == 8 && qgcVar.w != 1) {
                qgcVar.w = 1;
                qgcVar.n.setVisibility(0);
                qgcVar.n.setTranslationY(i2);
                qgcVar.n.animate().setListener(null).cancel();
                qgcVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new mgc(qgcVar, (byte) 1)).start();
                qgcVar.a.setPadding(0, 0, 0, i2 - cn.M(12.0f));
                qgcVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                qgcVar.c.setText(uo6.a0("LeaveChats", null, 2131748638, uo6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (!hashSet.isEmpty()) {
                if (qgcVar.s.getVisibility() == 0) {
                    un9Var = qgcVar.b;
                } else {
                    un9Var = qgcVar.a;
                }
                int height = un9Var.getHeight() - view.getBottom();
                if (height < i2) {
                    un9Var.C0(0, i2 - height, null);
                }
            }
        }
    }

    @Override
    public final void d(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nf9.d(int, android.view.View):void");
    }
}
