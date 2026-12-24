package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class se6 implements kyc {
    public final byte a;
    public final LaunchActivity b;
    public final pc6 c;
    public final Long d;

    public se6(LaunchActivity launchActivity, pc6 pc6Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = pc6Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        pc6 pc6Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.J1;
                try {
                    pc6Var.run();
                } catch (Exception e) {
                    tk4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (storyItem == null) {
                    d61 Y = d61.Y();
                    if (Y != null) {
                        ax2.v(null, 2131744053, Y, 2131624248, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    d61 Y2 = d61.Y();
                    if (Y2 != null) {
                        ax2.v(null, 2131744053, Y2, 2131624247, 36);
                        return;
                    }
                    return;
                } else if (R != null) {
                    storyItem.dialogId = l.longValue();
                    lwb createOverlayStoryViewer = R.createOverlayStoryViewer();
                    createOverlayStoryViewer.z();
                    createOverlayStoryViewer.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
            default:
                String str2 = LaunchActivity.J1;
                try {
                    pc6Var.run();
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (storyItem == null) {
                    d61 Y3 = d61.Y();
                    if (Y3 != null) {
                        ax2.v(null, 2131744053, Y3, 2131624248, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    d61 Y4 = d61.Y();
                    if (Y4 != null) {
                        ax2.v(null, 2131744053, Y4, 2131624247, 36);
                        return;
                    }
                    return;
                } else if (R2 != null) {
                    storyItem.dialogId = l.longValue();
                    lwb createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                    createOverlayStoryViewer2.z();
                    createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
        }
    }
}
