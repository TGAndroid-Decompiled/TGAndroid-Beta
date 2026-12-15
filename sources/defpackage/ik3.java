package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class ik3 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final nv7 e;
    public final TLObject f;
    public final TLObject h;

    public ik3(om3 om3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = om3Var;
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
        nv7 nv7Var = this.e;
        switch (b) {
            case 0:
                om3 om3Var = (om3) nv7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (bf2.r0(chat)) {
                        om3Var.getMessagesController().V(0, j, z);
                    } else {
                        om3Var.getMessagesController().e0(-j, om3Var.getMessagesController().X1(Long.valueOf(om3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    om3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        om3Var.getMessagesController().u(user.id);
                    }
                }
                om3Var.getMessagesController().H(om3Var.Y2);
                return;
            default:
                ulb ulbVar = (ulb) nv7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    pg6.N = pg6.g(ulbVar.b, ulbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                plb plbVar = ulbVar.G;
                if (plbVar != null) {
                    plbVar.f(false);
                }
                ulbVar.G = null;
                ulbVar.K = false;
                RectF rectF = ulbVar.I;
                Point point = bm.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                ulbVar.H = bm.M(8.0f);
                ulbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(ulbVar.b, storyItem, null);
                rv7.f(ulbVar.c).k(178, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public ik3(ulb ulbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = ulbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
