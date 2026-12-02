package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t36 implements qic {
    public final byte a;
    public final LaunchActivity b;
    public final ok5 c;
    public final Long d;

    public t36(LaunchActivity launchActivity, ok5 ok5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = ok5Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        ok5 ok5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    ok5Var.run();
                } catch (Exception e) {
                    ve4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem == null) {
                    b41 Y = b41.Y();
                    if (Y != null) {
                        wt2.v(null, 2131744246, Y, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    b41 Y2 = b41.Y();
                    if (Y2 != null) {
                        wt2.v(null, 2131744246, Y2, 2131624232, 36);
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
                    ok5Var.run();
                } catch (Exception e2) {
                    ve4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem == null) {
                    b41 Y3 = b41.Y();
                    if (Y3 != null) {
                        wt2.v(null, 2131744246, Y3, 2131624233, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    b41 Y4 = b41.Y();
                    if (Y4 != null) {
                        wt2.v(null, 2131744246, Y4, 2131624232, 36);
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
