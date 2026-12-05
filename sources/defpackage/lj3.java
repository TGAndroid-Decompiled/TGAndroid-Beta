package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class lj3 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final nt7 e;
    public final TLObject f;
    public final TLObject h;

    public lj3(rl3 rl3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = rl3Var;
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
        nt7 nt7Var = this.e;
        switch (b) {
            case 0:
                rl3 rl3Var = (rl3) nt7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (ne2.r0(chat)) {
                        rl3Var.getMessagesController().V(0, j, z);
                    } else {
                        rl3Var.getMessagesController().e0(-j, rl3Var.getMessagesController().X1(Long.valueOf(rl3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    rl3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        rl3Var.getMessagesController().u(user.id);
                    }
                }
                rl3Var.getMessagesController().H(rl3Var.Y2);
                return;
            default:
                bjb bjbVar = (bjb) nt7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    ie6.N = ie6.g(bjbVar.b, bjbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                wib wibVar = bjbVar.G;
                if (wibVar != null) {
                    wibVar.f(false);
                }
                bjbVar.G = null;
                bjbVar.K = false;
                RectF rectF = bjbVar.I;
                Point point = pl.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                bjbVar.H = pl.M(8.0f);
                bjbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(bjbVar.b, storyItem, null);
                rt7.f(bjbVar.c).k(178, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public lj3(bjb bjbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = bjbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
