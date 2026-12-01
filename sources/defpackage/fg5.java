package defpackage;

import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class fg5 implements qr3 {
    public final boolean E;
    public boolean F;
    public TLRPC.MessageExtendedMedia G;
    public String H;
    public final RadialProgress2 I;
    public int J;
    public final int K;
    public final int L;
    public int M;
    public upb N;
    public boolean O;
    public int a;
    public int b;
    public int c;
    public int d;
    public final yc2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public fg5(yc2 yc2Var, z77 z77Var, TLRPC.MessageExtendedMedia messageExtendedMedia, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.J = 4;
        this.L = 0;
        this.M = 0;
        this.e = yc2Var;
        this.y = z;
        this.E = false;
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && z77.J4(messageMedia.document)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.E = z2;
            i3 = (int) Math.max(1L, Math.round(z77.H0(messageMedia.document)));
            this.L = i3;
        } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            TLRPC.TL_messageExtendedMediaPreview tL_messageExtendedMediaPreview = (TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia;
            if ((tL_messageExtendedMediaPreview.flags & 4) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.E = z2;
            i3 = tL_messageExtendedMediaPreview.video_duration;
            this.L = i3;
        } else {
            i3 = 0;
            z2 = false;
        }
        if (z2) {
            this.M = i3;
            this.N = new upb(gl.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(yc2Var);
        this.f = imageReceiver;
        imageReceiver.p1 = null;
        this.n = i;
        this.r = i2;
        this.K = sr3.q(yc2Var.a6).k();
        c(messageExtendedMedia, z77Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(yc2Var, yc2Var.getResourcesProvider());
        this.I = radialProgress2;
        int a = a();
        this.J = a;
        radialProgress2.setIcon(a, false, false);
    }

    public final int a() {
        if (this.E && !this.F) {
            return 0;
        }
        return 4;
    }

    public final void b(int i) {
        if (i != this.J) {
            this.J = i;
            this.I.setIcon(i, true, true);
        }
    }

    public final void c(org.telegram.tgnet.TLRPC.MessageExtendedMedia r14, defpackage.z77 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg5.c(org.telegram.tgnet.TLRPC$MessageExtendedMedia, z77):void");
    }

    @Override
    public final int getObserverTag() {
        return this.K;
    }

    @Override
    public final void h(long j, long j2) {
        float min;
        int a;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.G.downloadProgress = min;
        this.I.o(true, min);
        if (min < 1.0f) {
            a = 3;
        } else {
            a = a();
        }
        b(a);
        this.e.invalidate();
    }

    @Override
    public final void l(long j, long j2) {
        float min;
        int a;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.G.uploadProgress = min;
        this.I.o(true, min);
        if (min < 1.0f) {
            a = 3;
        } else if (this.y) {
            a = 6;
        } else {
            a = a();
        }
        b(a);
        this.e.invalidate();
    }

    @Override
    public final void B(boolean z) {
    }

    @Override
    public final void O(String str) {
    }
}
