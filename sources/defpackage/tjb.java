package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class tjb extends VideoPlayerHolderBase {
    public boolean a;
    public final ujb b;

    public tjb(ujb ujbVar, SurfaceView surfaceView, mjb mjbVar) {
        this.b = ujbVar;
        if (ujbVar.a) {
            with(surfaceView);
        } else {
            with(mjbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        ujb ujbVar = this.b;
        a40 a40Var = ujbVar.G0;
        if (a40Var != null) {
            a40Var.a = true;
            this.firstFrameRendered = true;
            a40Var.m();
            if (this.paused && ujbVar.D0 != null) {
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
                    public final tjb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        tjb tjbVar = this.b;
                        switch (b) {
                            case 0:
                                wc8 x = tjbVar.b.x();
                                if (x != null) {
                                    vc8 vc8Var = x.I1;
                                    if (vc8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        a10.q(vc8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                wc8 x2 = tjbVar.b.x();
                                if (x2 != null) {
                                    vc8 vc8Var2 = x2.I1;
                                    if (vc8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        a10.q(vc8Var2.a.id, sb2);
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
                    public final tjb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        tjb tjbVar = this.b;
                        switch (b) {
                            case 0:
                                wc8 x = tjbVar.b.x();
                                if (x != null) {
                                    vc8 vc8Var = x.I1;
                                    if (vc8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        a10.q(vc8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                wc8 x2 = tjbVar.b.x();
                                if (x2 != null) {
                                    vc8 vc8Var2 = x2.I1;
                                    if (vc8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        a10.q(vc8Var2.a.id, sb2);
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
