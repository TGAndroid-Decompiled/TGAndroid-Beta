package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class fmb extends VideoPlayerHolderBase {
    public boolean a;
    public final gmb b;

    public fmb(gmb gmbVar, SurfaceView surfaceView, ylb ylbVar) {
        this.b = gmbVar;
        if (gmbVar.a) {
            with(surfaceView);
        } else {
            with(ylbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        gmb gmbVar = this.b;
        k40 k40Var = gmbVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (this.paused && gmbVar.D0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                bm.f3(new Runnable(this) {
                    public final fmb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        fmb fmbVar = this.b;
                        switch (b) {
                            case 0:
                                bf8 w = fmbVar.b.w();
                                if (w != null) {
                                    af8 af8Var = w.p1;
                                    if (af8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(af8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                bf8 w2 = fmbVar.b.w();
                                if (w2 != null) {
                                    af8 af8Var2 = w2.p1;
                                    if (af8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(af8Var2.a.id, sb2);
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
                bm.f3(new Runnable(this) {
                    public final fmb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        fmb fmbVar = this.b;
                        switch (b) {
                            case 0:
                                bf8 w = fmbVar.b.w();
                                if (w != null) {
                                    af8 af8Var = w.p1;
                                    if (af8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(af8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                bf8 w2 = fmbVar.b.w();
                                if (w2 != null) {
                                    af8 af8Var2 = w2.p1;
                                    if (af8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(af8Var2.a.id, sb2);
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
