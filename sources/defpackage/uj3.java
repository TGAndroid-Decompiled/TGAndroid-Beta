package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class uj3 implements Runnable {
    public final byte a = 0;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final nu7 e;
    public final TLObject f;
    public final TLObject h;

    public uj3(am3 am3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = am3Var;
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
        nu7 nu7Var = this.e;
        switch (b) {
            case 0:
                am3 am3Var = (am3) nu7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (ve2.r0(chat)) {
                        am3Var.getMessagesController().V(0, j, z);
                    } else {
                        am3Var.getMessagesController().e0(-j, am3Var.getMessagesController().X1(Long.valueOf(am3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    am3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        am3Var.getMessagesController().u(user.id);
                    }
                }
                am3Var.getMessagesController().H(am3Var.Y2);
                return;
            default:
                bkb bkbVar = (bkb) nu7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    rf6.N = rf6.g(bkbVar.b, bkbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                wjb wjbVar = bkbVar.G;
                if (wjbVar != null) {
                    wjbVar.f(false);
                }
                bkbVar.G = null;
                bkbVar.K = false;
                RectF rectF = bkbVar.I;
                Point point = am.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                bkbVar.H = am.M(8.0f);
                bkbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(bkbVar.b, storyItem, null);
                ru7.f(bkbVar.c).k(178, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public uj3(bkb bkbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = bkbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
