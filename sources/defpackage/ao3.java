package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ao3 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final f38 e;
    public final TLObject f;
    public final TLObject h;

    public ao3(gq3 gq3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = gq3Var;
        this.f = chat;
        this.c = j;
        this.b = z;
        this.h = user;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.h;
        TLObject tLObject2 = this.f;
        f38 f38Var = this.e;
        switch (b) {
            case 0:
                gq3 gq3Var = (gq3) f38Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (hh2.r0(chat)) {
                        gq3Var.getMessagesController().V(0, j, z);
                    } else {
                        gq3Var.getMessagesController().e0(-j, gq3Var.getMessagesController().a2(Long.valueOf(gq3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    gq3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        gq3Var.getMessagesController().u(user.id);
                    }
                }
                gq3Var.getMessagesController().H(gq3Var.b3);
                return;
            default:
                svb svbVar = (svb) f38Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    fn6.Q = fn6.g(svbVar.b, svbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                ovb ovbVar = svbVar.J;
                if (ovbVar != null) {
                    ovbVar.f(false);
                }
                svbVar.J = null;
                svbVar.N = false;
                RectF rectF = svbVar.L;
                Point point = cn.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                svbVar.K = cn.M(8.0f);
                svbVar.p(true);
                e T = LaunchActivity.T();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                T.getOrCreateStoryViewer().J(svbVar.b, storyItem, null);
                j38.f(svbVar.c).k(178, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public ao3(svb svbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = svbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
