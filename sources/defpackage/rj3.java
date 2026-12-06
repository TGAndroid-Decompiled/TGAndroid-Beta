package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class rj3 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final ut7 e;
    public final TLObject f;
    public final TLObject h;

    public rj3(xl3 xl3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = xl3Var;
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
        ut7 ut7Var = this.e;
        switch (b) {
            case 0:
                xl3 xl3Var = (xl3) ut7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (se2.r0(chat)) {
                        xl3Var.getMessagesController().V(0, j, z);
                    } else {
                        xl3Var.getMessagesController().e0(-j, xl3Var.getMessagesController().X1(Long.valueOf(xl3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    xl3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        xl3Var.getMessagesController().u(user.id);
                    }
                }
                xl3Var.getMessagesController().H(xl3Var.Y2);
                return;
            default:
                kjb kjbVar = (kjb) ut7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    ne6.N = ne6.g(kjbVar.b, kjbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                fjb fjbVar = kjbVar.G;
                if (fjbVar != null) {
                    fjbVar.f(false);
                }
                kjbVar.G = null;
                kjbVar.K = false;
                RectF rectF = kjbVar.I;
                Point point = ul.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                kjbVar.H = ul.M(8.0f);
                kjbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(kjbVar.b, storyItem, null);
                yt7.f(kjbVar.c).k(178, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public rj3(kjb kjbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = kjbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
