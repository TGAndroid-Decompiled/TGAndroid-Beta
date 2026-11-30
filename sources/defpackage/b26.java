package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class b26 implements ngc {
    public final byte a;
    public final LaunchActivity b;
    public final qi5 c;
    public final Long d;

    public b26(LaunchActivity launchActivity, qi5 qi5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = qi5Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        qi5 qi5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    qi5Var.run();
                } catch (Exception e) {
                    ed4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem == null) {
                    e31 Y = e31.Y();
                    if (Y != null) {
                        ls2.u(null, 2131744252, Y, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    e31 Y2 = e31.Y();
                    if (Y2 != null) {
                        ls2.u(null, 2131744252, Y2, 2131624232, 36);
                        return;
                    }
                    return;
                } else if (Q != null) {
                    storyItem.dialogId = l.longValue();
                    jgb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                    createOverlayStoryViewer.z();
                    createOverlayStoryViewer.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
            default:
                String str2 = LaunchActivity.C1;
                try {
                    qi5Var.run();
                } catch (Exception e2) {
                    ed4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem == null) {
                    e31 Y3 = e31.Y();
                    if (Y3 != null) {
                        ls2.u(null, 2131744252, Y3, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    e31 Y4 = e31.Y();
                    if (Y4 != null) {
                        ls2.u(null, 2131744252, Y4, 2131624232, 36);
                        return;
                    }
                    return;
                } else if (Q2 != null) {
                    storyItem.dialogId = l.longValue();
                    jgb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                    createOverlayStoryViewer2.z();
                    createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
        }
    }
}
