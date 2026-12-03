package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class fib extends VideoPlayerHolderBase {
    public boolean a;
    public final gib b;

    public fib(gib gibVar, SurfaceView surfaceView, yhb yhbVar) {
        this.b = gibVar;
        if (gibVar.a) {
            with(surfaceView);
        } else {
            with(yhbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        gib gibVar = this.b;
        z30 z30Var = gibVar.G0;
        if (z30Var != null) {
            z30Var.a = true;
            this.firstFrameRendered = true;
            z30Var.m();
            if (this.paused && gibVar.D0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                ol.d3(new Runnable(this) {
                    public final fib b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        fib fibVar = this.b;
                        switch (b) {
                            case 0:
                                nb8 x = fibVar.b.x();
                                if (x != null) {
                                    mb8 mb8Var = x.I1;
                                    if (mb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        z00.q(mb8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                nb8 x2 = fibVar.b.x();
                                if (x2 != null) {
                                    mb8 mb8Var2 = x2.I1;
                                    if (mb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        z00.q(mb8Var2.a.id, sb2);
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
                ol.d3(new Runnable(this) {
                    public final fib b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        fib fibVar = this.b;
                        switch (b) {
                            case 0:
                                nb8 x = fibVar.b.x();
                                if (x != null) {
                                    mb8 mb8Var = x.I1;
                                    if (mb8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        z00.q(mb8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                nb8 x2 = fibVar.b.x();
                                if (x2 != null) {
                                    mb8 mb8Var2 = x2.I1;
                                    if (mb8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        z00.q(mb8Var2.a.id, sb2);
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
