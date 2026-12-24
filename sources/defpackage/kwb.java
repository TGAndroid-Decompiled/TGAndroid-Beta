package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class kwb extends VideoPlayerHolderBase {
    public boolean a;
    public final lwb b;

    public kwb(lwb lwbVar, SurfaceView surfaceView, dwb dwbVar) {
        this.b = lwbVar;
        if (lwbVar.a) {
            with(surfaceView);
        } else {
            with(dwbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        lwb lwbVar = this.b;
        u50 u50Var = lwbVar.J0;
        if (u50Var != null) {
            u50Var.a = true;
            this.firstFrameRendered = true;
            u50Var.m();
            if (this.paused && lwbVar.G0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                cn.g3(new Runnable(this) {
                    public final kwb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        kwb kwbVar = this.b;
                        switch (b) {
                            case 0:
                                jn8 w = kwbVar.b.w();
                                if (w != null) {
                                    in8 in8Var = w.s1;
                                    if (in8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        y50.q(in8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                jn8 w2 = kwbVar.b.w();
                                if (w2 != null) {
                                    in8 in8Var2 = w2.s1;
                                    if (in8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        y50.q(in8Var2.a.id, sb2);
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
                cn.g3(new Runnable(this) {
                    public final kwb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        kwb kwbVar = this.b;
                        switch (b) {
                            case 0:
                                jn8 w = kwbVar.b.w();
                                if (w != null) {
                                    in8 in8Var = w.s1;
                                    if (in8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        y50.q(in8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                jn8 w2 = kwbVar.b.w();
                                if (w2 != null) {
                                    in8 in8Var2 = w2.s1;
                                    if (in8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        y50.q(in8Var2.a.id, sb2);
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
