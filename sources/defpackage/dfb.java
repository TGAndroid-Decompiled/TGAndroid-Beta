package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class dfb extends VideoPlayerHolderBase {
    public boolean a;
    public final efb b;

    public dfb(efb efbVar, SurfaceView surfaceView, iu5 iu5Var) {
        this.b = efbVar;
        if (efbVar.a) {
            with(surfaceView);
        } else {
            with(iu5Var);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        efb efbVar = this.b;
        y40 y40Var = efbVar.J0;
        if (y40Var != null) {
            y40Var.a = true;
            this.firstFrameRendered = true;
            y40Var.m();
            if (this.paused && efbVar.G0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                pm.h3(new Runnable(this) {
                    public final dfb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        dfb dfbVar = this.b;
                        switch (b) {
                            case 0:
                                xb8 x = dfbVar.b.x();
                                if (x != null) {
                                    wb8 wb8Var = x.s1;
                                    if (wb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        c50.q(wb8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                xb8 x2 = dfbVar.b.x();
                                if (x2 != null) {
                                    wb8 wb8Var2 = x2.s1;
                                    if (wb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        c50.q(wb8Var2.a.id, sb2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
            if (this.a && i == 3) {
                this.a = false;
                pm.h3(new Runnable(this) {
                    public final dfb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        dfb dfbVar = this.b;
                        switch (b) {
                            case 0:
                                xb8 x = dfbVar.b.x();
                                if (x != null) {
                                    wb8 wb8Var = x.s1;
                                    if (wb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        c50.q(wb8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                xb8 x2 = dfbVar.b.x();
                                if (x2 != null) {
                                    wb8 wb8Var2 = x2.s1;
                                    if (wb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        c50.q(wb8Var2.a.id, sb2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                        }
                    }
                });
            }
        }
    }
}
