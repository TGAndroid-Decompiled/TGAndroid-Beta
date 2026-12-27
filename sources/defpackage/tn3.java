package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class tn3 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final a38 e;
    public final TLObject f;
    public final TLObject h;

    public tn3(zp3 zp3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = zp3Var;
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
        a38 a38Var = this.e;
        switch (b) {
            case 0:
                zp3 zp3Var = (zp3) a38Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (yg2.r0(chat)) {
                        zp3Var.getMessagesController().V(0, j, z);
                    } else {
                        zp3Var.getMessagesController().f0(-j, zp3Var.getMessagesController().b2(Long.valueOf(zp3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    zp3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        zp3Var.getMessagesController().u(user.id);
                    }
                }
                zp3Var.getMessagesController().H(zp3Var.b3);
                return;
            default:
                lvb lvbVar = (lvb) a38Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    ym6.Q = ym6.g(lvbVar.b, lvbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                hvb hvbVar = lvbVar.J;
                if (hvbVar != null) {
                    hvbVar.f(false);
                }
                lvbVar.J = null;
                lvbVar.N = false;
                RectF rectF = lvbVar.L;
                Point point = an.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                lvbVar.K = an.M(8.0f);
                lvbVar.p(true);
                e T = LaunchActivity.T();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                T.getOrCreateStoryViewer().J(lvbVar.b, storyItem, null);
                e38.f(lvbVar.c).k(178, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public tn3(lvb lvbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = lvbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
