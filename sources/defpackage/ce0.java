package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class ce0 {
    public static void a(bw1 bw1Var, int i, TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2, int i3) {
        ro5 parentLayout;
        if ((chat != null || user != null) && (parentLayout = bw1Var.getParentLayout()) != null) {
            if (parentLayout.getPulledDialogs() == null) {
                parentLayout.setPulledDialogs(new ArrayList());
            }
            for (be0 be0Var : parentLayout.getPulledDialogs()) {
                if (tL_forumTopic == null) {
                    if (be0Var.f == j) {
                        return;
                    }
                } else {
                    TLRPC.TL_forumTopic tL_forumTopic2 = be0Var.e;
                    if (tL_forumTopic2 != null && tL_forumTopic2.id == tL_forumTopic.id) {
                        return;
                    }
                }
            }
            ?? obj = new Object();
            obj.a = bw1.class;
            obj.b = i;
            obj.f = j;
            obj.h = i3;
            obj.g = i2;
            obj.c = chat;
            obj.d = user;
            obj.e = tL_forumTopic;
            parentLayout.getPulledDialogs().add(obj);
        }
    }

    public static defpackage.m8 b(org.telegram.ui.ActionBar.e r35, android.view.View r36, long r37, long r39, defpackage.stb r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ce0.b(org.telegram.ui.ActionBar.e, android.view.View, long, long, stb):m8");
    }
}
