package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class mhb extends VideoPlayerHolderBase {
    public boolean a;
    public final nhb b;

    public mhb(nhb nhbVar, SurfaceView surfaceView, fhb fhbVar) {
        this.b = nhbVar;
        if (nhbVar.a) {
            with(surfaceView);
        } else {
            with(fhbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        nhb nhbVar = this.b;
        m30 m30Var = nhbVar.G0;
        if (m30Var != null) {
            m30Var.a = true;
            this.firstFrameRendered = true;
            m30Var.m();
            if (this.paused && nhbVar.D0 != null) {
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
                    public final mhb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        mhb mhbVar = this.b;
                        switch (b) {
                            case 0:
                                xa8 w = mhbVar.b.w();
                                if (w != null) {
                                    wa8 wa8Var = w.E1;
                                    if (wa8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        m00.q(wa8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                xa8 w2 = mhbVar.b.w();
                                if (w2 != null) {
                                    wa8 wa8Var2 = w2.E1;
                                    if (wa8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        m00.q(wa8Var2.a.id, sb2);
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
                    public final mhb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        mhb mhbVar = this.b;
                        switch (b) {
                            case 0:
                                xa8 w = mhbVar.b.w();
                                if (w != null) {
                                    wa8 wa8Var = w.E1;
                                    if (wa8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        m00.q(wa8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                xa8 w2 = mhbVar.b.w();
                                if (w2 != null) {
                                    wa8 wa8Var2 = w2.E1;
                                    if (wa8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        m00.q(wa8Var2.a.id, sb2);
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
