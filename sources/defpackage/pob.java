package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class pob extends VideoPlayerHolderBase {
    public boolean a;
    public final qob b;

    public pob(qob qobVar, SurfaceView surfaceView, iob iobVar) {
        this.b = qobVar;
        if (qobVar.a) {
            with(surfaceView);
        } else {
            with(iobVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        qob qobVar = this.b;
        k40 k40Var = qobVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (this.paused && qobVar.D0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                bm.g3(new Runnable(this) {
                    public final pob b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        pob pobVar = this.b;
                        switch (b) {
                            case 0:
                                vg8 x = pobVar.b.x();
                                if (x != null) {
                                    ug8 ug8Var = x.p1;
                                    if (ug8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(ug8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                vg8 x2 = pobVar.b.x();
                                if (x2 != null) {
                                    ug8 ug8Var2 = x2.p1;
                                    if (ug8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(ug8Var2.a.id, sb2);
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
                bm.g3(new Runnable(this) {
                    public final pob b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        pob pobVar = this.b;
                        switch (b) {
                            case 0:
                                vg8 x = pobVar.b.x();
                                if (x != null) {
                                    ug8 ug8Var = x.p1;
                                    if (ug8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(ug8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                vg8 x2 = pobVar.b.x();
                                if (x2 != null) {
                                    ug8 ug8Var2 = x2.p1;
                                    if (ug8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(ug8Var2.a.id, sb2);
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
