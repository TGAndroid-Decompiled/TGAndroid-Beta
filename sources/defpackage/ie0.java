package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class ie0 {
    public static void a(gw1 gw1Var, int i, TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2, int i3) {
        fp5 parentLayout;
        if ((chat != null || user != null) && (parentLayout = gw1Var.getParentLayout()) != null) {
            if (parentLayout.getPulledDialogs() == null) {
                parentLayout.setPulledDialogs(new ArrayList());
            }
            for (he0 he0Var : parentLayout.getPulledDialogs()) {
                if (tL_forumTopic == null) {
                    if (he0Var.f == j) {
                        return;
                    }
                } else {
                    TLRPC.TL_forumTopic tL_forumTopic2 = he0Var.e;
                    if (tL_forumTopic2 != null && tL_forumTopic2.id == tL_forumTopic.id) {
                        return;
                    }
                }
            }
            ?? obj = new Object();
            obj.a = gw1.class;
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

    public static defpackage.o8 b(org.telegram.ui.ActionBar.e r35, android.view.View r36, long r37, long r39, defpackage.nvb r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie0.b(org.telegram.ui.ActionBar.e, android.view.View, long, long, nvb):o8");
    }
}
