package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
public final class fda extends FrameLayout implements sr7 {
    public final r99 a;
    public final hda b;

    public fda(hda hdaVar, Context context) {
        super(context);
        this.b = hdaVar;
        this.a = new r99((byte) 3);
    }

    @Override
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        hda hdaVar = this.b;
        smb smbVar = hdaVar.r;
        if (hdaVar.y <= 0 && i4 != 0 && i2 == 0) {
            float f = smbVar.f0;
            float f2 = i4 + f;
            if (f2 <= f) {
                f = f2;
            }
            hdaVar.setOffset(f);
            smbVar.f0 = f;
            hf8 currentPeerView = smbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            hmb hmbVar = smbVar.w;
            if (hmbVar != null) {
                hmbVar.invalidate();
            }
        }
    }

    @Override
    public final boolean n(View view, View view2, int i, int i2) {
        if (this.b.y <= 0 && i == 2) {
            return true;
        }
        return false;
    }

    @Override
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        hda hdaVar = this.b;
        smb smbVar = hdaVar.r;
        if (hdaVar.y <= 0) {
            float f = smbVar.f0;
            float f2 = hdaVar.c;
            if (f < f2 && i2 > 0) {
                float f3 = f + i2;
                iArr[1] = i2;
                if (f3 <= f2) {
                    f2 = f3;
                }
                hdaVar.setOffset(f2);
                smbVar.f0 = f2;
                hf8 currentPeerView = smbVar.o0.getCurrentPeerView();
                if (currentPeerView != null) {
                    currentPeerView.invalidate();
                }
                hmb hmbVar = smbVar.w;
                if (hmbVar != null) {
                    hmbVar.invalidate();
                }
            }
        }
    }

    @Override
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}
