package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class i46 implements mkc {
    public final byte a;
    public final LaunchActivity b;
    public final uh5 c;
    public final Long d;

    public i46(LaunchActivity launchActivity, uh5 uh5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = uh5Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        uh5 uh5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    uh5Var.run();
                } catch (Exception e) {
                    if4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem == null) {
                    h41 Y = h41.Y();
                    if (Y != null) {
                        gu2.u(null, 2131744202, Y, 2131624234, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    h41 Y2 = h41.Y();
                    if (Y2 != null) {
                        gu2.u(null, 2131744202, Y2, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (Q != null) {
                    storyItem.dialogId = l.longValue();
                    dkb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                    createOverlayStoryViewer.z();
                    createOverlayStoryViewer.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
            default:
                String str2 = LaunchActivity.C1;
                try {
                    uh5Var.run();
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem == null) {
                    h41 Y3 = h41.Y();
                    if (Y3 != null) {
                        gu2.u(null, 2131744202, Y3, 2131624234, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    h41 Y4 = h41.Y();
                    if (Y4 != null) {
                        gu2.u(null, 2131744202, Y4, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (Q2 != null) {
                    storyItem.dialogId = l.longValue();
                    dkb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                    createOverlayStoryViewer2.z();
                    createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
        }
    }
}
