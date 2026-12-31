package defpackage;

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public final class l36 implements yjf {
    public final byte a;
    public final LaunchActivity b;
    public final b36 c;
    public final Long d;

    public l36(LaunchActivity launchActivity, b36 b36Var, Long l, byte b) {
        this.a = b;
        this.b = launchActivity;
        this.c = b36Var;
        this.d = l;
    }

    @Override
    public final void a(Object obj) {
        byte b = this.a;
        Long l = this.d;
        b36 b36Var = this.c;
        LaunchActivity launchActivity = this.b;
        e0d e0dVar = (e0d) obj;
        switch (b) {
            case 0:
                String str = LaunchActivity.I1;
                try {
                    b36Var.run();
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                e R = LaunchActivity.R();
                if (e0dVar == null) {
                    j41 Y = j41.Y();
                    if (Y != null) {
                        os2.v(null, 2131744020, Y, 2131624248, 36);
                        return;
                    }
                    return;
                } else if (e0dVar instanceof g0d) {
                    j41 Y2 = j41.Y();
                    if (Y2 != null) {
                        os2.v(null, 2131744020, Y2, 2131624247, 36);
                        return;
                    }
                    return;
                } else if (R != null) {
                    e0dVar.dialogId = l.longValue();
                    efb createOverlayStoryViewer = R.createOverlayStoryViewer();
                    createOverlayStoryViewer.z();
                    createOverlayStoryViewer.J(launchActivity, e0dVar, null);
                    return;
                } else {
                    return;
                }
            default:
                String str2 = LaunchActivity.I1;
                try {
                    b36Var.run();
                } catch (Exception e2) {
                    qe4.g(e2, true);
                }
                e R2 = LaunchActivity.R();
                if (e0dVar == null) {
                    j41 Y3 = j41.Y();
                    if (Y3 != null) {
                        os2.v(null, 2131744020, Y3, 2131624248, 36);
                        return;
                    }
                    return;
                } else if (e0dVar instanceof g0d) {
                    j41 Y4 = j41.Y();
                    if (Y4 != null) {
                        os2.v(null, 2131744020, Y4, 2131624247, 36);
                        return;
                    }
                    return;
                } else if (R2 != null) {
                    e0dVar.dialogId = l.longValue();
                    efb createOverlayStoryViewer2 = R2.createOverlayStoryViewer();
                    createOverlayStoryViewer2.z();
                    createOverlayStoryViewer2.J(launchActivity, e0dVar, null);
                    return;
                } else {
                    return;
                }
        }
    }
}
