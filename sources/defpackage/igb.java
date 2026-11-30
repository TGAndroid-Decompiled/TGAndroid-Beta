package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class igb extends VideoPlayerHolderBase {
    public boolean a;
    public final jgb b;

    public igb(jgb jgbVar, SurfaceView surfaceView, bgb bgbVar) {
        this.b = jgbVar;
        if (jgbVar.a) {
            with(surfaceView);
        } else {
            with(bgbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        jgb jgbVar = this.b;
        c30 c30Var = jgbVar.G0;
        if (c30Var != null) {
            c30Var.a = true;
            this.firstFrameRendered = true;
            c30Var.m();
            if (this.paused && jgbVar.D0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                hl.d3(new Runnable(this) {
                    public final igb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        igb igbVar = this.b;
                        switch (b) {
                            case 0:
                                t98 w = igbVar.b.w();
                                if (w != null) {
                                    s98 s98Var = w.E1;
                                    if (s98Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b00.q(s98Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                t98 w2 = igbVar.b.w();
                                if (w2 != null) {
                                    s98 s98Var2 = w2.E1;
                                    if (s98Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b00.q(s98Var2.a.id, sb2);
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
                hl.d3(new Runnable(this) {
                    public final igb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        igb igbVar = this.b;
                        switch (b) {
                            case 0:
                                t98 w = igbVar.b.w();
                                if (w != null) {
                                    s98 s98Var = w.E1;
                                    if (s98Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b00.q(s98Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                t98 w2 = igbVar.b.w();
                                if (w2 != null) {
                                    s98 s98Var2 = w2.E1;
                                    if (s98Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b00.q(s98Var2.a.id, sb2);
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
