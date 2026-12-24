package defpackage;

import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class r86 implements cqc {
    public final byte a;
    public final LaunchActivity b;
    public final n86 c;
    public final Long d;

    public r86(LaunchActivity launchActivity, n86 n86Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = n86Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        n86 n86Var = this.c;
        LaunchActivity launchActivity = this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.G1;
                try {
                    n86Var.run();
                } catch (Exception e) {
                    zf4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (storyItem == null) {
                    j41 Y = j41.Y();
                    if (Y != null) {
                        xu2.u(null, 2131744084, Y, 2131624235, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    j41 Y2 = j41.Y();
                    if (Y2 != null) {
                        xu2.u(null, 2131744084, Y2, 2131624234, 36);
                        return;
                    }
                    return;
                } else if (R != null) {
                    storyItem.dialogId = l.longValue();
                    qob createOverlayStoryViewer = R.createOverlayStoryViewer();
                    createOverlayStoryViewer.z();
                    createOverlayStoryViewer.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
            default:
                String str2 = LaunchActivity.G1;
                try {
                    n86Var.run();
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (storyItem == null) {
                    j41 Y3 = j41.Y();
                    if (Y3 != null) {
                        xu2.u(null, 2131744084, Y3, 2131624235, 36);
                        return;
                    }
                    return;
                } else if (storyItem instanceof TL_stories.TL_storyItemDeleted) {
                    j41 Y4 = j41.Y();
                    if (Y4 != null) {
                        xu2.u(null, 2131744084, Y4, 2131624234, 36);
                        return;
                    }
                    return;
                } else if (R2 != null) {
                    storyItem.dialogId = l.longValue();
                    qob createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                    createOverlayStoryViewer2.z();
                    createOverlayStoryViewer2.J(launchActivity, storyItem, null);
                    return;
                } else {
                    return;
                }
        }
    }
}
