package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class pkb extends VideoPlayerHolderBase {
    public boolean a;
    public final qkb b;

    public pkb(qkb qkbVar, SurfaceView surfaceView, ikb ikbVar) {
        this.b = qkbVar;
        if (qkbVar.a) {
            with(surfaceView);
        } else {
            with(ikbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        qkb qkbVar = this.b;
        d50 d50Var = qkbVar.J0;
        if (d50Var != null) {
            d50Var.a = true;
            this.firstFrameRendered = true;
            d50Var.m();
            if (this.paused && qkbVar.G0 != null) {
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
                    public final pkb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        pkb pkbVar = this.b;
                        switch (b) {
                            case 0:
                                bf8 x = pkbVar.b.x();
                                if (x != null) {
                                    af8 af8Var = x.s1;
                                    if (af8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        h50.q(af8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                bf8 x2 = pkbVar.b.x();
                                if (x2 != null) {
                                    af8 af8Var2 = x2.s1;
                                    if (af8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        h50.q(af8Var2.a.id, sb2);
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
                    public final pkb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        pkb pkbVar = this.b;
                        switch (b) {
                            case 0:
                                bf8 x = pkbVar.b.x();
                                if (x != null) {
                                    af8 af8Var = x.s1;
                                    if (af8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        h50.q(af8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                bf8 x2 = pkbVar.b.x();
                                if (x2 != null) {
                                    af8 af8Var2 = x2.s1;
                                    if (af8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        h50.q(af8Var2.a.id, sb2);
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
