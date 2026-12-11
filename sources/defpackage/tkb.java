package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class tkb extends VideoPlayerHolderBase {
    public boolean a;
    public final ukb b;

    public tkb(ukb ukbVar, SurfaceView surfaceView, mkb mkbVar) {
        this.b = ukbVar;
        if (ukbVar.a) {
            with(surfaceView);
        } else {
            with(mkbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        ukb ukbVar = this.b;
        k40 k40Var = ukbVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (this.paused && ukbVar.D0 != null) {
                prepareStub();
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        if (i == 3 || i == 2) {
            if (this.firstFrameRendered && i == 2) {
                this.a = true;
                am.f3(new Runnable(this) {
                    public final tkb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        tkb tkbVar = this.b;
                        switch (b) {
                            case 0:
                                zd8 w = tkbVar.b.w();
                                if (w != null) {
                                    yd8 yd8Var = w.o1;
                                    if (yd8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        j10.q(yd8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                zd8 w2 = tkbVar.b.w();
                                if (w2 != null) {
                                    yd8 yd8Var2 = w2.o1;
                                    if (yd8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        j10.q(yd8Var2.a.id, sb2);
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
                am.f3(new Runnable(this) {
                    public final tkb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        tkb tkbVar = this.b;
                        switch (b) {
                            case 0:
                                zd8 w = tkbVar.b.w();
                                if (w != null) {
                                    yd8 yd8Var = w.o1;
                                    if (yd8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        j10.q(yd8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                zd8 w2 = tkbVar.b.w();
                                if (w2 != null) {
                                    yd8 yd8Var2 = w2.o1;
                                    if (yd8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        j10.q(yd8Var2.a.id, sb2);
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
