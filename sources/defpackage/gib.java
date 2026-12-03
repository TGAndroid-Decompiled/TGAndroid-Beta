package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class gib extends VideoPlayerHolderBase {
    public boolean a;
    public final hib b;

    public gib(hib hibVar, SurfaceView surfaceView, zhb zhbVar) {
        this.b = hibVar;
        if (hibVar.a) {
            with(surfaceView);
        } else {
            with(zhbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        hib hibVar = this.b;
        a40 a40Var = hibVar.G0;
        if (a40Var != null) {
            a40Var.a = true;
            this.firstFrameRendered = true;
            a40Var.m();
            if (this.paused && hibVar.D0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                pl.e3(new Runnable(this) {
                    public final gib b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        gib gibVar = this.b;
                        switch (b) {
                            case 0:
                                ob8 x = gibVar.b.x();
                                if (x != null) {
                                    nb8 nb8Var = x.I1;
                                    if (nb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        a10.q(nb8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ob8 x2 = gibVar.b.x();
                                if (x2 != null) {
                                    nb8 nb8Var2 = x2.I1;
                                    if (nb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        a10.q(nb8Var2.a.id, sb2);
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
                pl.e3(new Runnable(this) {
                    public final gib b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        gib gibVar = this.b;
                        switch (b) {
                            case 0:
                                ob8 x = gibVar.b.x();
                                if (x != null) {
                                    nb8 nb8Var = x.I1;
                                    if (nb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        a10.q(nb8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ob8 x2 = gibVar.b.x();
                                if (x2 != null) {
                                    nb8 nb8Var2 = x2.I1;
                                    if (nb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        a10.q(nb8Var2.a.id, sb2);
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
