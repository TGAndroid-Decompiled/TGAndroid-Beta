package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class bfb extends VideoPlayerHolderBase {
    public boolean a;
    public final cfb b;

    public bfb(cfb cfbVar, SurfaceView surfaceView, ueb uebVar) {
        this.b = cfbVar;
        if (cfbVar.a) {
            with(surfaceView);
        } else {
            with(uebVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        cfb cfbVar = this.b;
        c30 c30Var = cfbVar.G0;
        if (c30Var != null) {
            c30Var.a = true;
            this.firstFrameRendered = true;
            c30Var.m();
            if (this.paused && cfbVar.D0 != null) {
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
                    public final bfb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        bfb bfbVar = this.b;
                        switch (b) {
                            case 0:
                                m88 w = bfbVar.b.w();
                                if (w != null) {
                                    l88 l88Var = w.y1;
                                    if (l88Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b00.q(l88Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                m88 w2 = bfbVar.b.w();
                                if (w2 != null) {
                                    l88 l88Var2 = w2.y1;
                                    if (l88Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b00.q(l88Var2.a.id, sb2);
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
                    public final bfb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        bfb bfbVar = this.b;
                        switch (b) {
                            case 0:
                                m88 w = bfbVar.b.w();
                                if (w != null) {
                                    l88 l88Var = w.y1;
                                    if (l88Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        b00.q(l88Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                m88 w2 = bfbVar.b.w();
                                if (w2 != null) {
                                    l88 l88Var2 = w2.y1;
                                    if (l88Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        b00.q(l88Var2.a.id, sb2);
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
