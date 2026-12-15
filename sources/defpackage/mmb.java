package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class mmb extends VideoPlayerHolderBase {
    public boolean a;
    public final nmb b;

    public mmb(nmb nmbVar, SurfaceView surfaceView, fmb fmbVar) {
        this.b = nmbVar;
        if (nmbVar.a) {
            with(surfaceView);
        } else {
            with(fmbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        nmb nmbVar = this.b;
        k40 k40Var = nmbVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (this.paused && nmbVar.D0 != null) {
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
                    public final mmb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        mmb mmbVar = this.b;
                        switch (b) {
                            case 0:
                                ef8 w = mmbVar.b.w();
                                if (w != null) {
                                    df8 df8Var = w.p1;
                                    if (df8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(df8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ef8 w2 = mmbVar.b.w();
                                if (w2 != null) {
                                    df8 df8Var2 = w2.p1;
                                    if (df8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(df8Var2.a.id, sb2);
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
                    public final mmb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        mmb mmbVar = this.b;
                        switch (b) {
                            case 0:
                                ef8 w = mmbVar.b.w();
                                if (w != null) {
                                    df8 df8Var = w.p1;
                                    if (df8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(df8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ef8 w2 = mmbVar.b.w();
                                if (w2 != null) {
                                    df8 df8Var2 = w2.p1;
                                    if (df8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(df8Var2.a.id, sb2);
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
