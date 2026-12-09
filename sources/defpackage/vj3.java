package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vj3 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final zu7 e;
    public final TLObject f;
    public final TLObject h;

    public vj3(bm3 bm3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = bm3Var;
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
        zu7 zu7Var = this.e;
        switch (b) {
            case 0:
                bm3 bm3Var = (bm3) zu7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (we2.r0(chat)) {
                        bm3Var.getMessagesController().V(0, j, z);
                    } else {
                        bm3Var.getMessagesController().e0(-j, bm3Var.getMessagesController().X1(Long.valueOf(bm3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    bm3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        bm3Var.getMessagesController().u(user.id);
                    }
                }
                bm3Var.getMessagesController().H(bm3Var.Y2);
                return;
            default:
                gkb gkbVar = (gkb) zu7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    sf6.N = sf6.g(gkbVar.b, gkbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                bkb bkbVar = gkbVar.G;
                if (bkbVar != null) {
                    bkbVar.f(false);
                }
                gkbVar.G = null;
                gkbVar.K = false;
                RectF rectF = gkbVar.I;
                Point point = bm.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                gkbVar.H = bm.M(8.0f);
                gkbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(gkbVar.b, storyItem, null);
                dv7.f(gkbVar.c).k(178, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public vj3(gkb gkbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = gkbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
