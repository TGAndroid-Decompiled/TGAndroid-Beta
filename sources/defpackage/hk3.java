package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class hk3 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final kv7 e;
    public final TLObject f;
    public final TLObject h;

    public hk3(nm3 nm3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = nm3Var;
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
        kv7 kv7Var = this.e;
        switch (b) {
            case 0:
                nm3 nm3Var = (nm3) kv7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (bf2.r0(chat)) {
                        nm3Var.getMessagesController().V(0, j, z);
                    } else {
                        nm3Var.getMessagesController().e0(-j, nm3Var.getMessagesController().X1(Long.valueOf(nm3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    nm3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        nm3Var.getMessagesController().u(user.id);
                    }
                }
                nm3Var.getMessagesController().H(nm3Var.Y2);
                return;
            default:
                nlb nlbVar = (nlb) kv7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    ng6.N = ng6.g(nlbVar.b, nlbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                ilb ilbVar = nlbVar.G;
                if (ilbVar != null) {
                    ilbVar.f(false);
                }
                nlbVar.G = null;
                nlbVar.K = false;
                RectF rectF = nlbVar.I;
                Point point = bm.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                nlbVar.H = bm.M(8.0f);
                nlbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(nlbVar.b, storyItem, null);
                ov7.f(nlbVar.c).k(178, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public hk3(nlb nlbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = nlbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
