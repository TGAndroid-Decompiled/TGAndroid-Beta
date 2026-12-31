package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.ui.PhotoViewer;
public final class ag8 implements jof {
    public final PhotoViewer a;

    public ag8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ag8.a():void");
    }

    @Override
    public final void g(float f) {
        uh8 uh8Var;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.J2 == null && ((uh8Var = photoViewer.j0) == null || !uh8Var.y)) {
            return;
        }
        if (!photoViewer.P8 && photoViewer.f8.getVisibility() == 0) {
            f = ((photoViewer.g8.getRightProgress() - photoViewer.g8.getLeftProgress()) * f) + photoViewer.g8.getLeftProgress();
        }
        long y0 = photoViewer.y0();
        if (y0 == -9223372036854775807L) {
            photoViewer.d3 = f;
        } else {
            photoViewer.D1((int) (f * ((float) y0)));
        }
        photoViewer.m2(false);
        photoViewer.x3 = false;
    }

    @Override
    public final void h(float f) {
        gh8 gh8Var;
        gh8 gh8Var2;
        PhotoViewer photoViewer = this.a;
        uh8 uh8Var = photoViewer.j0;
        if (uh8Var != null && uh8Var.y && (gh8Var2 = photoViewer.v3) != null) {
            int i = photoViewer.t3.h - kof.S;
            gh8Var2.R = uh8Var;
            if (gh8Var2.d0 != 0) {
                gh8Var2.d0 = 0L;
                gh8Var2.j0 = null;
                gh8Var2.i0 = null;
                gh8Var2.h0 = null;
                gh8Var2.b(-1);
            }
            if (i != 0) {
                gh8Var2.r = i;
                int i2 = ((int) (i * f)) / 5;
                if (gh8Var2.n != i2) {
                    gh8Var2.n = i2;
                }
            }
            String h0 = pm.h0((int) ((uh8Var.getVideoDuration() * f) / 1000), false, false);
            gh8Var2.H = h0;
            gh8Var2.I = (int) Math.ceil(gh8Var2.J.measureText(h0));
            gh8Var2.invalidate();
            if (gh8Var2.f != null) {
                Utilities.e.a(gh8Var2.f);
            }
            double videoDuration = (f * uh8Var.getVideoDuration()) / 1000.0d;
            gh8Var2.S = videoDuration;
            String b = uh8Var.b((int) videoDuration);
            if (b != null) {
                gh8Var2.U.c0(b, null, null, null, 0L);
            }
        } else if (photoViewer.J2 != null && (gh8Var = photoViewer.v3) != null) {
            gh8Var.e(photoViewer.V4, f, photoViewer.t3.h - kof.S);
        }
        this.a.m2(true);
        this.a.T2();
    }
}
