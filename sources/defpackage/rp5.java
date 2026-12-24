package defpackage;

import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;
public final class rp5 implements gx3 {
    public final boolean H;
    public boolean I;
    public TLRPC.MessageExtendedMedia J;
    public String K;
    public final RadialProgress2 L;
    public int M;
    public final int N;
    public final int O;
    public int P;
    public z4c Q;
    public boolean R;
    public int a;
    public int b;
    public int c;
    public int d;
    public final eg2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public rp5(eg2 eg2Var, fi7 fi7Var, TLRPC.MessageExtendedMedia messageExtendedMedia, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.M = 4;
        this.O = 0;
        this.P = 0;
        this.e = eg2Var;
        this.y = z;
        this.H = false;
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            if ((messageMedia instanceof TLRPC.TL_messageMediaDocument) && fi7.W4(messageMedia.document)) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.H = z2;
            i3 = (int) Math.max(1L, Math.round(fi7.K0(messageMedia.document)));
            this.O = i3;
        } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            TLRPC.TL_messageExtendedMediaPreview tL_messageExtendedMediaPreview = (TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia;
            if ((tL_messageExtendedMediaPreview.flags & 4) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.H = z2;
            i3 = tL_messageExtendedMediaPreview.video_duration;
            this.O = i3;
        } else {
            i3 = 0;
            z2 = false;
        }
        if (z2) {
            this.P = i3;
            this.Q = new z4c(cn.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(eg2Var);
        this.f = imageReceiver;
        imageReceiver.r1 = null;
        this.n = i;
        this.r = i2;
        this.N = ix3.q(eg2Var.g6).k();
        c(messageExtendedMedia, fi7Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(eg2Var, eg2Var.getResourcesProvider());
        this.L = radialProgress2;
        int a = a();
        this.M = a;
        radialProgress2.setIcon(a, false, false);
    }

    public final int a() {
        if (this.H && !this.I) {
            return 0;
        }
        return 4;
    }

    public final void b(int i) {
        if (i != this.M) {
            this.M = i;
            this.L.setIcon(i, true, true);
        }
    }

    public final void c(org.telegram.tgnet.TLRPC.MessageExtendedMedia r14, defpackage.fi7 r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rp5.c(org.telegram.tgnet.TLRPC$MessageExtendedMedia, fi7):void");
    }

    @Override
    public final int getObserverTag() {
        return this.N;
    }

    @Override
    public final void i(long j, long j2) {
        float min;
        int a;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.J.downloadProgress = min;
        this.L.n(true, min);
        if (min < 1.0f) {
            a = 3;
        } else {
            a = a();
        }
        b(a);
        this.e.invalidate();
    }

    @Override
    public final void n(long j, long j2) {
        float min;
        int a;
        if (j2 == 0) {
            min = 0.0f;
        } else {
            min = Math.min(1.0f, ((float) j) / ((float) j2));
        }
        this.J.uploadProgress = min;
        this.L.n(true, min);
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
    public final void G(boolean z) {
    }

    @Override
    public final void S(String str) {
    }
}
