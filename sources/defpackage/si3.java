package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class si3 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final kr7 e;
    public final TLObject f;
    public final TLObject h;

    public si3(yk3 yk3Var, TLRPC.Chat chat, long j, boolean z, TLRPC.User user, boolean z2) {
        this.e = yk3Var;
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
        kr7 kr7Var = this.e;
        switch (b) {
            case 0:
                yk3 yk3Var = (yk3) kr7Var;
                TLRPC.Chat chat = (TLRPC.Chat) tLObject2;
                TLRPC.User user = (TLRPC.User) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (chat != null) {
                    if (ae2.r0(chat)) {
                        yk3Var.getMessagesController().V(0, j, z);
                    } else {
                        yk3Var.getMessagesController().e0(-j, yk3Var.getMessagesController().X1(Long.valueOf(yk3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    yk3Var.getMessagesController().V(0, j, z);
                    if (user != null && user.bot && this.d) {
                        yk3Var.getMessagesController().u(user.id);
                    }
                }
                yk3Var.getMessagesController().H(yk3Var.Y2);
                return;
            default:
                vgb vgbVar = (vgb) kr7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                TLRPC.InputGroupCall inputGroupCall = (TLRPC.InputGroupCall) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    cd6.N = cd6.g(vgbVar.b, vgbVar.c, storyItem, j2, storyItem.id, z2, inputGroupCall, true, this.d);
                }
                qgb qgbVar = vgbVar.G;
                if (qgbVar != null) {
                    qgbVar.f(false);
                }
                vgbVar.G = null;
                vgbVar.K = false;
                RectF rectF = vgbVar.I;
                Point point = gl.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                vgbVar.H = gl.M(8.0f);
                vgbVar.p(true);
                e S = LaunchActivity.S();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                S.getOrCreateStoryViewer().J(vgbVar.b, storyItem, null);
                or7.f(vgbVar.c).k(176, Long.valueOf(inputGroupCall.id));
                return;
        }
    }

    public si3(vgb vgbVar, boolean z, TL_stories.StoryItem storyItem, long j, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.e = vgbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = inputGroupCall;
        this.d = z2;
    }
}
