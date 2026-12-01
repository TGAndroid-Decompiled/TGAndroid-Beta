package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class jhb extends VideoPlayerHolderBase {
    public boolean a;
    public final khb b;

    public jhb(khb khbVar, SurfaceView surfaceView, chb chbVar) {
        this.b = khbVar;
        if (khbVar.a) {
            with(surfaceView);
        } else {
            with(chbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        khb khbVar = this.b;
        m30 m30Var = khbVar.G0;
        if (m30Var != null) {
            m30Var.a = true;
            this.firstFrameRendered = true;
            m30Var.m();
            if (this.paused && khbVar.D0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                gl.d3(new Runnable(this) {
                    public final jhb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        jhb jhbVar = this.b;
                        switch (b) {
                            case 0:
                                ua8 w = jhbVar.b.w();
                                if (w != null) {
                                    ta8 ta8Var = w.E1;
                                    if (ta8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        m00.q(ta8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ua8 w2 = jhbVar.b.w();
                                if (w2 != null) {
                                    ta8 ta8Var2 = w2.E1;
                                    if (ta8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        m00.q(ta8Var2.a.id, sb2);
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
                gl.d3(new Runnable(this) {
                    public final jhb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        jhb jhbVar = this.b;
                        switch (b) {
                            case 0:
                                ua8 w = jhbVar.b.w();
                                if (w != null) {
                                    ta8 ta8Var = w.E1;
                                    if (ta8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        m00.q(ta8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                ua8 w2 = jhbVar.b.w();
                                if (w2 != null) {
                                    ta8 ta8Var2 = w2.E1;
                                    if (ta8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        m00.q(ta8Var2.a.id, sb2);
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
