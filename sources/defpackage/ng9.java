package defpackage;

import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
public final class ng9 implements io9 {
    public final byte a;
    public final Object b;

    public ng9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a(int i, View view) {
        uo9 uo9Var;
        uo9 uo9Var2;
        vp9 N;
        aic aicVar = (aic) this.b;
        int i2 = aicVar.L;
        HashSet hashSet = aicVar.x;
        if (view instanceof mp5) {
            mp5 mp5Var = (mp5) view;
            TLRPC.Chat chat = (TLRPC.Chat) mp5Var.getObject();
            boolean contains = hashSet.contains(Long.valueOf(chat.id));
            long j = chat.id;
            if (contains) {
                hashSet.remove(Long.valueOf(j));
                mp5Var.c(false, true);
            } else {
                hashSet.add(Long.valueOf(j));
                mp5Var.c(true, true);
            }
            if (hashSet.isEmpty() && aicVar.w != -1 && aicVar.n.getVisibility() == 0) {
                aicVar.w = -1;
                aicVar.n.animate().setListener(null).cancel();
                aicVar.n.animate().translationY(i2).setDuration(200L).setListener(new whc(aicVar, (byte) 0)).start();
                if (aicVar.s.getVisibility() == 0) {
                    uo9Var2 = aicVar.b;
                } else {
                    uo9Var2 = aicVar.a;
                }
                uo9Var2.j1(false);
                int M0 = ((di6) uo9Var2.getLayoutManager()).M0();
                if ((M0 == uo9Var2.getAdapter().b() - 1 || (M0 == uo9Var2.getAdapter().b() - 2 && uo9Var2 == aicVar.a)) && (N = uo9Var2.N(M0)) != null) {
                    int bottom = N.a.getBottom();
                    if (M0 == aicVar.d.c - 2) {
                        bottom += cn.M(12.0f);
                    }
                    if (uo9Var2.getMeasuredHeight() - bottom <= i2) {
                        uo9Var2.setTranslationY(-(uo9Var2.getMeasuredHeight() - bottom));
                        uo9Var2.animate().translationY(0.0f).setDuration(200L).start();
                    }
                }
                aicVar.a.setPadding(0, 0, 0, 0);
                aicVar.b.setPadding(0, 0, 0, 0);
            }
            if (!hashSet.isEmpty() && aicVar.n.getVisibility() == 8 && aicVar.w != 1) {
                aicVar.w = 1;
                aicVar.n.setVisibility(0);
                aicVar.n.setTranslationY(i2);
                aicVar.n.animate().setListener(null).cancel();
                aicVar.n.animate().translationY(0.0f).setDuration(200L).setListener(new whc(aicVar, (byte) 1)).start();
                aicVar.a.setPadding(0, 0, 0, i2 - cn.M(12.0f));
                aicVar.b.setPadding(0, 0, 0, i2);
            }
            if (!hashSet.isEmpty()) {
                aicVar.c.setText(xo6.a0("LeaveChats", null, 2131748635, xo6.G(hashSet.size(), "Chats", new Object[0])));
            }
            if (!hashSet.isEmpty()) {
                if (aicVar.s.getVisibility() == 0) {
                    uo9Var = aicVar.b;
                } else {
                    uo9Var = aicVar.a;
                }
                int height = uo9Var.getHeight() - view.getBottom();
                if (height < i2) {
                    uo9Var.C0(0, i2 - height, null);
                }
            }
        }
    }

    @Override
    public final void d(int r26, android.view.View r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ng9.d(int, android.view.View):void");
    }
}
