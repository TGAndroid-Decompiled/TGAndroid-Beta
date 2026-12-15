package defpackage;

import android.view.SurfaceView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class rmb extends VideoPlayerHolderBase {
    public boolean a;
    public final smb b;

    public rmb(smb smbVar, SurfaceView surfaceView, kmb kmbVar) {
        this.b = smbVar;
        if (smbVar.a) {
            with(surfaceView);
        } else {
            with(kmbVar);
        }
    }

    @Override
    public final boolean needRepeat() {
        return this.b.m1;
    }

    @Override
    public final void onRenderedFirstFrame() {
        smb smbVar = this.b;
        k40 k40Var = smbVar.G0;
        if (k40Var != null) {
            k40Var.a = true;
            this.firstFrameRendered = true;
            k40Var.m();
            if (this.paused && smbVar.D0 != null) {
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
                    public final rmb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        rmb rmbVar = this.b;
                        switch (b) {
                            case 0:
                                hf8 w = rmbVar.b.w();
                                if (w != null) {
                                    gf8 gf8Var = w.p1;
                                    if (gf8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(gf8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                hf8 w2 = rmbVar.b.w();
                                if (w2 != null) {
                                    gf8 gf8Var2 = w2.p1;
                                    if (gf8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(gf8Var2.a.id, sb2);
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
                    public final rmb b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void run() {
                        byte b = r2;
                        rmb rmbVar = this.b;
                        switch (b) {
                            case 0:
                                hf8 w = rmbVar.b.w();
                                if (w != null) {
                                    gf8 gf8Var = w.p1;
                                    if (gf8Var.a != null) {
                                        StringBuilder sb = new StringBuilder("StoryViewer displayed story buffering dialogId=");
                                        sb.append(w.getCurrentPeer());
                                        sb.append(" storyId=");
                                        o40.q(gf8Var.a.id, sb);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            default:
                                hf8 w2 = rmbVar.b.w();
                                if (w2 != null) {
                                    gf8 gf8Var2 = w2.p1;
                                    if (gf8Var2.a != null) {
                                        StringBuilder sb2 = new StringBuilder("StoryViewer displayed story playing dialogId=");
                                        sb2.append(w2.getCurrentPeer());
                                        sb2.append(" storyId=");
                                        o40.q(gf8Var2.a.id, sb2);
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
