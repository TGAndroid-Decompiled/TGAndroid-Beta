package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class o56 implements glc {
    public final byte a;
    public final LaunchActivity b;
    public final g76 c;
    public final Long d;

    public o56(LaunchActivity launchActivity, g76 g76Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = g76Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        g76 g76Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    g76Var.run();
                } catch (Exception e) {
                    mf4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem == null) {
                    m41 Y = m41.Y();
                    if (Y != null) {
                        lu2.u(null, 2131744193, Y, 2131624234, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    m41 Y2 = m41.Y();
                    if (Y2 != null) {
                        lu2.u(null, 2131744193, Y2, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (Q != null) {
                    storyItem.dialogId = l.longValue();
                    zkb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                    createOverlayStoryViewer.z();
                    createOverlayStoryViewer.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
            default:
                String str2 = LaunchActivity.C1;
                try {
                    g76Var.run();
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem == null) {
                    m41 Y3 = m41.Y();
                    if (Y3 != null) {
                        lu2.u(null, 2131744193, Y3, 2131624234, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    m41 Y4 = m41.Y();
                    if (Y4 != null) {
                        lu2.u(null, 2131744193, Y4, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (Q2 != null) {
                    storyItem.dialogId = l.longValue();
                    zkb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                    createOverlayStoryViewer2.z();
                    createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
        }
    }
}
