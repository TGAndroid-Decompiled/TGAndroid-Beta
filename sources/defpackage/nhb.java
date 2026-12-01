package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class nhb extends VideoPlayerHolderBase {
    public boolean a;
    public final ohb b;

    public nhb(ohb ohbVar, SurfaceView surfaceView, ghb ghbVar) {
        this.b = ohbVar;
        if (ohbVar.a) {
            with(surfaceView);
        } else {
            with(ghbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        ohb ohbVar = this.b;
        m30 m30Var = ohbVar.G0;
        if (m30Var != null) {
            m30Var.a = true;
            this.firstFrameRendered = true;
            m30Var.m();
            if (this.paused && ohbVar.D0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                gl.d3(new Runnable(this) {
                    public final nhb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        nhb nhbVar = this.b;
                        switch (b) {
                            case 0:
                                ya8 w = nhbVar.b.w();
                                if (w != null) {
                                    xa8 xa8Var = w.E1;
                                    if (xa8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        m00.q(xa8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ya8 w2 = nhbVar.b.w();
                                if (w2 != null) {
                                    xa8 xa8Var2 = w2.E1;
                                    if (xa8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        m00.q(xa8Var2.a.id, sb2);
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
                gl.d3(new Runnable(this) {
                    public final nhb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        nhb nhbVar = this.b;
                        switch (b) {
                            case 0:
                                ya8 w = nhbVar.b.w();
                                if (w != null) {
                                    xa8 xa8Var = w.E1;
                                    if (xa8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        m00.q(xa8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ya8 w2 = nhbVar.b.w();
                                if (w2 != null) {
                                    xa8 xa8Var2 = w2.E1;
                                    if (xa8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        m00.q(xa8Var2.a.id, sb2);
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
