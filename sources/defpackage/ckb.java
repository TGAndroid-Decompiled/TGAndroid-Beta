package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class ckb extends VideoPlayerHolderBase {
    public boolean a;
    public final dkb b;

    public ckb(dkb dkbVar, SurfaceView surfaceView, vjb vjbVar) {
        this.b = dkbVar;
        if (dkbVar.a) {
            with(surfaceView);
        } else {
            with(vjbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        dkb dkbVar = this.b;
        f40 f40Var = dkbVar.G0;
        if (f40Var != null) {
            f40Var.a = true;
            this.firstFrameRendered = true;
            f40Var.m();
            if (this.paused && dkbVar.D0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                ul.e3(new Runnable(this) {
                    public final ckb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        ckb ckbVar = this.b;
                        switch (b) {
                            case 0:
                                dd8 w = ckbVar.b.w();
                                if (w != null) {
                                    cd8 cd8Var = w.o1;
                                    if (cd8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        f10.q(cd8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                dd8 w2 = ckbVar.b.w();
                                if (w2 != null) {
                                    cd8 cd8Var2 = w2.o1;
                                    if (cd8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        f10.q(cd8Var2.a.id, sb2);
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
                ul.e3(new Runnable(this) {
                    public final ckb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        ckb ckbVar = this.b;
                        switch (b) {
                            case 0:
                                dd8 w = ckbVar.b.w();
                                if (w != null) {
                                    cd8 cd8Var = w.o1;
                                    if (cd8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        f10.q(cd8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                dd8 w2 = ckbVar.b.w();
                                if (w2 != null) {
                                    cd8 cd8Var2 = w2.o1;
                                    if (cd8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        f10.q(cd8Var2.a.id, sb2);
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
