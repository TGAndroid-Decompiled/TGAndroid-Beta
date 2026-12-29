package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class kmb extends VideoPlayerHolderBase {
    public boolean a;
    public final lmb b;

    public kmb(lmb lmbVar, SurfaceView surfaceView, dmb dmbVar) {
        this.b = lmbVar;
        if (lmbVar.a) {
            with(surfaceView);
        } else {
            with(dmbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        lmb lmbVar = this.b;
        d50 d50Var = lmbVar.J0;
        if (d50Var != null) {
            d50Var.a = true;
            this.firstFrameRendered = true;
            d50Var.m();
            if (this.paused && lmbVar.G0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                nm.h3(new Runnable(this) {
                    public final kmb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        kmb kmbVar = this.b;
                        switch (b) {
                            case 0:
                                tg8 x = kmbVar.b.x();
                                if (x != null) {
                                    sg8 sg8Var = x.s1;
                                    if (sg8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        h50.q(sg8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                tg8 x2 = kmbVar.b.x();
                                if (x2 != null) {
                                    sg8 sg8Var2 = x2.s1;
                                    if (sg8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        h50.q(sg8Var2.a.id, sb2);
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
                nm.h3(new Runnable(this) {
                    public final kmb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        kmb kmbVar = this.b;
                        switch (b) {
                            case 0:
                                tg8 x = kmbVar.b.x();
                                if (x != null) {
                                    sg8 sg8Var = x.s1;
                                    if (sg8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        h50.q(sg8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                tg8 x2 = kmbVar.b.x();
                                if (x2 != null) {
                                    sg8 sg8Var2 = x2.s1;
                                    if (sg8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        h50.q(sg8Var2.a.id, sb2);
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
