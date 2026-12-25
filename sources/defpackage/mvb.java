package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class mvb extends VideoPlayerHolderBase {
    public boolean a;
    public final nvb b;

    public mvb(nvb nvbVar, SurfaceView surfaceView, fvb fvbVar) {
        this.b = nvbVar;
        if (nvbVar.a) {
            with(surfaceView);
        } else {
            with(fvbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        nvb nvbVar = this.b;
        u50 u50Var = nvbVar.J0;
        if (u50Var != null) {
            u50Var.a = true;
            this.firstFrameRendered = true;
            u50Var.m();
            if (this.paused && nvbVar.G0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                cn.g3(new Runnable(this) {
                    public final mvb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        mvb mvbVar = this.b;
                        switch (b) {
                            case 0:
                                jm8 w = mvbVar.b.w();
                                if (w != null) {
                                    im8 im8Var = w.s1;
                                    if (im8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        y50.q(im8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                jm8 w2 = mvbVar.b.w();
                                if (w2 != null) {
                                    im8 im8Var2 = w2.s1;
                                    if (im8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        y50.q(im8Var2.a.id, sb2);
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
                cn.g3(new Runnable(this) {
                    public final mvb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        mvb mvbVar = this.b;
                        switch (b) {
                            case 0:
                                jm8 w = mvbVar.b.w();
                                if (w != null) {
                                    im8 im8Var = w.s1;
                                    if (im8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        y50.q(im8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                jm8 w2 = mvbVar.b.w();
                                if (w2 != null) {
                                    im8 im8Var2 = w2.s1;
                                    if (im8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        y50.q(im8Var2.a.id, sb2);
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
