package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vm3 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final r18 e;
    public final TLObject f;
    public final TLObject h;

    public vm3(bp3 bp3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = bp3Var;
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
        r18 r18Var = this.e;
        switch (b) {
            case 0:
                bp3 bp3Var = (bp3) r18Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (dg2.r0(chat)) {
                        bp3Var.getMessagesController().V(0, j, z);
                    } else {
                        bp3Var.getMessagesController().e0(-j, bp3Var.getMessagesController().X1(Long.valueOf(bp3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    bp3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        bp3Var.getMessagesController().u(user.id);
                    }
                }
                bp3Var.getMessagesController().H(bp3Var.b3);
                return;
            default:
                qtb qtbVar = (qtb) r18Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    wl6.Q = wl6.g(qtbVar.b, qtbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                mtb mtbVar = qtbVar.J;
                if (mtbVar != null) {
                    mtbVar.f(false);
                }
                qtbVar.J = null;
                qtbVar.N = false;
                RectF rectF = qtbVar.L;
                Point point = cm.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                qtbVar.K = cm.M(8.0f);
                qtbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(qtbVar.b, storyItem, null);
                v18.f(qtbVar.c).k(178, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public vm3(qtb qtbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = qtbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
