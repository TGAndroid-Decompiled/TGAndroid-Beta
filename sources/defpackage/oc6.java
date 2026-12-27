package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class oc6 implements qhe {
    public final byte a;
    public final LaunchActivity b;
    public final hc6 c;
    public final Long d;

    public oc6(LaunchActivity launchActivity, hc6 hc6Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = hc6Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        hc6 hc6Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    hc6Var.run();
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (storyItem == null) {
                    x51 Y = x51.Y();
                    if (Y != null) {
                        sw2.v(null, 2131744056, Y, 2131624248, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    x51 Y2 = x51.Y();
                    if (Y2 != null) {
                        sw2.v(null, 2131744056, Y2, 2131624247, 36);
                        return;
                    }
                    return;
                } else if (R != null) {
                    storyItem.dialogId = l.longValue();
                    ewb createOverlayStoryViewer = R.createOverlayStoryViewer();
                    createOverlayStoryViewer.z();
                    createOverlayStoryViewer.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
            default:
                String str2 = LaunchActivity.I1;
                try {
                    hc6Var.run();
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (storyItem == null) {
                    x51 Y3 = x51.Y();
                    if (Y3 != null) {
                        sw2.v(null, 2131744056, Y3, 2131624248, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    x51 Y4 = x51.Y();
                    if (Y4 != null) {
                        sw2.v(null, 2131744056, Y4, 2131624247, 36);
                        return;
                    }
                    return;
                } else if (R2 != null) {
                    storyItem.dialogId = l.longValue();
                    ewb createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                    createOverlayStoryViewer2.z();
                    createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
        }
    }
}
