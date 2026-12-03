package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class u36 implements qic {
    public final byte a;
    public final LaunchActivity b;
    public final pk5 c;
    public final Long d;

    public u36(LaunchActivity launchActivity, pk5 pk5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = pk5Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        pk5 pk5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    pk5Var.run();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem == null) {
                    c41 Y = c41.Y();
                    if (Y != null) {
                        zt2.v(null, 2131744244, Y, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    c41 Y2 = c41.Y();
                    if (Y2 != null) {
                        zt2.v(null, 2131744244, Y2, 2131624232, 36);
                        return;
                    }
                    return;
                } else if (Q != null) {
                    storyItem.dialogId = l.longValue();
                    hib createOverlayStoryViewer = Q.createOverlayStoryViewer();
                    createOverlayStoryViewer.z();
                    createOverlayStoryViewer.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
            default:
                String str2 = LaunchActivity.C1;
                try {
                    pk5Var.run();
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem == null) {
                    c41 Y3 = c41.Y();
                    if (Y3 != null) {
                        zt2.v(null, 2131744244, Y3, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    c41 Y4 = c41.Y();
                    if (Y4 != null) {
                        zt2.v(null, 2131744244, Y4, 2131624232, 36);
                        return;
                    }
                    return;
                } else if (Q2 != null) {
                    storyItem.dialogId = l.longValue();
                    hib createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                    createOverlayStoryViewer2.z();
                    createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
        }
    }
}
