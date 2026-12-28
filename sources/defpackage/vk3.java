package defpackage;

import android.graphics.Point;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class vk3 implements Runnable {
    public final byte a = 1;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final uv7 e;
    public final TLObject f;
    public final TLObject h;

    public vk3(zm3 zm3Var, tub tubVar, long j, boolean z, qzc qzcVar, boolean z2) {
        this.e = zm3Var;
        this.f = tubVar;
        this.c = j;
        this.b = z;
        this.h = qzcVar;
        this.d = z2;
    }

    @Override
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.h;
        TLObject tLObject2 = this.f;
        uv7 uv7Var = this.e;
        switch (b) {
            case 0:
                zm3 zm3Var = (zm3) uv7Var;
                tub tubVar = (tub) tLObject2;
                qzc qzcVar = (qzc) tLObject;
                long j = this.c;
                boolean z = this.b;
                if (tubVar != null) {
                    if (pe2.r0(tubVar)) {
                        zm3Var.getMessagesController().V(0, j, z);
                    } else {
                        zm3Var.getMessagesController().f0(-j, zm3Var.getMessagesController().b2(Long.valueOf(zm3Var.getUserConfig().e())), null, z, z);
                    }
                } else {
                    zm3Var.getMessagesController().V(0, j, z);
                    if (qzcVar != null && qzcVar.bot && this.d) {
                        zm3Var.getMessagesController().u(qzcVar.id);
                    }
                }
                zm3Var.getMessagesController().H(zm3Var.b3);
                return;
            default:
                xjb xjbVar = (xjb) uv7Var;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) tLObject2;
                h4c h4cVar = (h4c) tLObject;
                boolean z2 = this.b;
                long j2 = this.c;
                if (!z2) {
                    sg6.Q = sg6.g(xjbVar.b, xjbVar.c, storyItem, j2, storyItem.id, z2, h4cVar, true, this.d);
                }
                sjb sjbVar = xjbVar.J;
                if (sjbVar != null) {
                    sjbVar.f(false);
                }
                xjbVar.J = null;
                xjbVar.N = false;
                RectF rectF = xjbVar.L;
                Point point = nm.q;
                rectF.set(0.0f, 0.0f, point.x, point.y);
                xjbVar.K = nm.M(8.0f);
                xjbVar.p(true);
                e T = LaunchActivity.T();
                storyItem.dialogId = j2;
                storyItem.justUploaded = true;
                T.getOrCreateStoryViewer().J(xjbVar.b, storyItem, null);
                yv7.f(xjbVar.c).k(178, Long.valueOf(h4cVar.id));
                return;
        }
    }

    public vk3(xjb xjbVar, boolean z, TL_stories.StoryItem storyItem, long j, h4c h4cVar, boolean z2) {
        this.e = xjbVar;
        this.b = z;
        this.f = storyItem;
        this.c = j;
        this.h = h4cVar;
        this.d = z2;
    }
}
