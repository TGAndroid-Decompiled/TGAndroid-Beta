package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class t16 implements rfc {
    public final byte a;
    public final LaunchActivity b;
    public final hi5 c;
    public final Long d;

    public t16(LaunchActivity launchActivity, hi5 hi5Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = hi5Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        hi5 hi5Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                try {
                    hi5Var.run();
                } catch (Exception e) {
                    fd4.g(e, true);
                }
                e Q = LaunchActivity.Q();
                if (storyItem == null) {
                    d41 Y = d41.Y();
                    if (Y != null) {
                        ht2.v(null, 2131744228, Y, 2131624231, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    d41 Y2 = d41.Y();
                    if (Y2 != null) {
                        ht2.v(null, 2131744228, Y2, 2131624230, 36);
                        return;
                    }
                    return;
                } else if (Q != null) {
                    storyItem.dialogId = l.longValue();
                    lfb createOverlayStoryViewer = Q.createOverlayStoryViewer();
                    createOverlayStoryViewer.z();
                    createOverlayStoryViewer.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
            default:
                String str2 = LaunchActivity.C1;
                try {
                    hi5Var.run();
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
                e Q2 = LaunchActivity.Q();
                if (storyItem == null) {
                    d41 Y3 = d41.Y();
                    if (Y3 != null) {
                        ht2.v(null, 2131744228, Y3, 2131624231, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    d41 Y4 = d41.Y();
                    if (Y4 != null) {
                        ht2.v(null, 2131744228, Y4, 2131624230, 36);
                        return;
                    }
                    return;
                } else if (Q2 != null) {
                    storyItem.dialogId = l.longValue();
                    lfb createOverlayStoryViewer2 = Q2.createOverlayStoryViewer();
                    createOverlayStoryViewer2.z();
                    createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
        }
    }
}
