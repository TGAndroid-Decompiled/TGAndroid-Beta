package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class pd0 {
    public static void a(ov1 ov1Var, int i, TLRPC.Chat chat, TLRPC.User user, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2, int i3) {
        wn5 parentLayout;
        if ((chat != null || user != null) && (parentLayout = ov1Var.getParentLayout()) != null) {
            if (parentLayout.getPulledDialogs() == null) {
                parentLayout.setPulledDialogs(new ArrayList());
            }
            for (od0 od0Var : parentLayout.getPulledDialogs()) {
                if (tL_forumTopic == null) {
                    if (od0Var.f == j) {
                        return;
                    }
                } else {
                    TLRPC.TL_forumTopic tL_forumTopic2 = od0Var.e;
                    if (tL_forumTopic2 != null && tL_forumTopic2.id == tL_forumTopic.id) {
                        return;
                    }
                }
            }
            ?? obj = new Object();
            obj.a = ov1.class;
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

    public static defpackage.m8 b(org.telegram.ui.ActionBar.e r35, android.view.View r36, long r37, long r39, defpackage.atb r41) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pd0.b(org.telegram.ui.ActionBar.e, android.view.View, long, long, atb):m8");
    }
}
