package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class dwb extends VideoPlayerHolderBase {
    public boolean a;
    public final ewb b;

    public dwb(ewb ewbVar, SurfaceView surfaceView, wvb wvbVar) {
        this.b = ewbVar;
        if (ewbVar.a) {
            with(surfaceView);
        } else {
            with(wvbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.p1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        ewb ewbVar = this.b;
        s50 s50Var = ewbVar.J0;
        if (s50Var != null) {
            s50Var.a = true;
            this.firstFrameRendered = true;
            s50Var.m();
            if (this.paused && ewbVar.G0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                an.h3(new Runnable(this) {
                    public final dwb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        dwb dwbVar = this.b;
                        switch (b) {
                            case 0:
                                fn8 x = dwbVar.b.x();
                                if (x != null) {
                                    en8 en8Var = x.s1;
                                    if (en8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        w50.q(en8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                fn8 x2 = dwbVar.b.x();
                                if (x2 != null) {
                                    en8 en8Var2 = x2.s1;
                                    if (en8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        w50.q(en8Var2.a.id, sb2);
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
                an.h3(new Runnable(this) {
                    public final dwb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        dwb dwbVar = this.b;
                        switch (b) {
                            case 0:
                                fn8 x = dwbVar.b.x();
                                if (x != null) {
                                    en8 en8Var = x.s1;
                                    if (en8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(x.getCurrentPeer());
                                        sb.append(" storyId=");
                                        w50.q(en8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                fn8 x2 = dwbVar.b.x();
                                if (x2 != null) {
                                    en8 en8Var2 = x2.s1;
                                    if (en8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(x2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        w50.q(en8Var2.a.id, sb2);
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
