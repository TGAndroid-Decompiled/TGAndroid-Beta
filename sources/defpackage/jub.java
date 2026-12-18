package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class jub extends VideoPlayerHolderBase {
    public boolean a;
    public final kub b;

    public jub(kub kubVar, SurfaceView surfaceView, cub cubVar) {
        this.b = kubVar;
        if (kubVar.a) {
            with(surfaceView);
        } else {
            with(cubVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        kub kubVar = this.b;
        u40 u40Var = kubVar.J0;
        if (u40Var != null) {
            u40Var.a = true;
            this.firstFrameRendered = true;
            u40Var.m();
            if (this.paused && kubVar.G0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                cm.f3(new Runnable(this) {
                    public final jub b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        jub jubVar = this.b;
                        switch (b) {
                            case 0:
                                xl8 x = jubVar.b.x();
                                if (x != null) {
                                    wl8 wl8Var = x.s1;
                                    if (wl8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        y40.q(wl8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                xl8 x2 = jubVar.b.x();
                                if (x2 != null) {
                                    wl8 wl8Var2 = x2.s1;
                                    if (wl8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        y40.q(wl8Var2.a.id, sb2);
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
                cm.f3(new Runnable(this) {
                    public final jub b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        jub jubVar = this.b;
                        switch (b) {
                            case 0:
                                xl8 x = jubVar.b.x();
                                if (x != null) {
                                    wl8 wl8Var = x.s1;
                                    if (wl8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        y40.q(wl8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                xl8 x2 = jubVar.b.x();
                                if (x2 != null) {
                                    wl8 wl8Var2 = x2.s1;
                                    if (wl8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        y40.q(wl8Var2.a.id, sb2);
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
