package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.CancellationSignal;
import android.util.SparseBooleanArray;
import android.view.View;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.PhotoViewer;
public final class n41 implements t96, ht7, to6, kic, d39 {
    public final byte a;
    public boolean b;
    public Object c;

    public n41(boolean z, boolean z2, boolean z3) {
        boolean z4;
        this.a = (byte) 8;
        if (!z && !z2 && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.b = z4;
    }

    @Override
    public final void I(int i, int i2) {
        this.b = true;
        ((aa9) this.c).p(i, i2);
    }

    @Override
    public final boolean R(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override
    public final void R0(int i, int i2) {
        ((aa9) this.c).n(i, i2, null);
    }

    @Override
    public final int V() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override
    public final void a(c39 c39Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        kze.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(pl4 pl4Var) {
        for (int i = 0; i < pl4Var.a.size(); i++) {
            b(pl4Var.a(i));
        }
    }

    public final void d(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
    }

    @Override
    public final void d1(Object obj) {
        this.b = true;
        Void r2 = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((e29) this.c).b;
        signInHubActivity.setResult(signInHubActivity.S, signInHubActivity.T);
        signInHubActivity.finish();
    }

    @Override
    public final MediaCodecInfo e(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    @Override
    public final void f(int i, int i2) {
        this.b = true;
        ((aa9) this.c).j(i, i2);
    }

    public final pl4 g() {
        kze.p(!this.b);
        this.b = true;
        return new pl4((SparseBooleanArray) this.c);
    }

    public final void h() {
        synchronized (this) {
            if (this.b) {
                return;
            }
            this.b = true;
            CancellationSignal cancellationSignal = (CancellationSignal) this.c;
            if (cancellationSignal != null) {
                try {
                    cancellationSignal.cancel();
                } catch (Throwable th) {
                    synchronized (this) {
                        notifyAll();
                        throw th;
                    }
                }
            }
            synchronized (this) {
                notifyAll();
            }
        }
    }

    public final boolean i() {
        return this.b;
    }

    public final boolean j(int i, CharSequence charSequence) {
        if (charSequence != null && i >= 0 && charSequence.length() - i >= 0) {
            if (((yk2) this.c) == null) {
                return i();
            }
            boolean z = true;
            for (int i2 = 0; i2 < i && z; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                n41 n41Var = fob.a;
                if (directionality != 0) {
                    if (directionality != 1 && directionality != 2) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                break;
                            case 16:
                            case 17:
                                break;
                            default:
                                z = true;
                                break;
                        }
                    }
                    z = false;
                }
                z = true;
            }
            if (!z) {
                return true;
            }
            if (z) {
                return false;
            }
            return i();
        }
        vr8.c();
        return false;
    }

    public final void k() {
        this.b = false;
    }

    public final void l(char c) {
        wk1 wk1Var = (wk1) this.c;
        wk1Var.a(wk1Var.c, 1);
        char[] cArr = wk1Var.b;
        int i = wk1Var.c;
        wk1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void m(String str) {
        int i;
        str.getClass();
        wk1 wk1Var = (wk1) this.c;
        wk1Var.a(wk1Var.c, str.length() + 2);
        char[] cArr = wk1Var.b;
        int i2 = wk1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = agb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    wk1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = agb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            wk1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = agb.a[charAt];
                                str2.getClass();
                                wk1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), wk1Var.b, i5);
                                int length3 = str2.length() + i5;
                                wk1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = wk1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                wk1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        wk1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                wk1Var.a(i5, 1);
                wk1Var.b[i5] = '\"';
                wk1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        wk1Var.c = i4 + 1;
    }

    @Override
    public final void onError(mic micVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.G2 == micVar) {
            fd4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.p0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) != null && findViewWithTag.getVisibility() == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.w2, photoViewer.E);
                String M0 = nd6.M0(2131689472, "AppName");
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131752511, null);
                alertDialog$Builder.j(nd6.M0(2131747512, "Open"), new ez7(this, (byte) 9));
                alertDialog$Builder.g(nd6.M0(2131752538, "Cancel"), null);
                photoViewer.b2(alertDialog$Builder);
            }
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (!photoViewer.H3) {
            photoViewer.H3 = true;
            photoViewer.f0.invalidate();
        }
        if (!photoViewer.E2) {
            photoViewer.D0();
            photoViewer.q(false);
        }
        if (photoViewer.F2 != null) {
            mic micVar = photoViewer.G2;
            if (micVar == null || !micVar.W) {
                hm.d3(new le8(this, (byte) 1), 64L);
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        mic micVar;
        int i2;
        qhc qhcVar;
        mic micVar2;
        boolean z2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        mic micVar3 = photoViewer.G2;
        if (micVar3 != null) {
            if (!gp.w() && !photoViewer.r) {
                z2 = false;
            } else {
                z2 = true;
            }
            micVar3.s0(z2);
        }
        if (this.b && (micVar = photoViewer.G2) != null && micVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.X6.isEmpty() && photoViewer.d7.isEmpty() && photoViewer.Z6.isEmpty() && !photoViewer.g7.isEmpty() && (i2 = photoViewer.P4) >= 0 && i2 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.P4);
                if (obj instanceof lq6) {
                    lq6 lq6Var = (lq6) obj;
                    if (lq6Var.b && (qhcVar = lq6Var.s) != null) {
                        photoViewer.G2.o0(qhcVar.d * ((float) micVar2.U()));
                        vd8 vd8Var = photoViewer.Y7;
                        if (vd8Var != null) {
                            vd8Var.setProgress(lq6Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.M2(i, z);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        hm.c3(new le8(this, (byte) 0));
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.z2 != null) {
            float f3 = i * f;
            int i4 = (int) f3;
            photoViewer.V = i4;
            float f4 = i2;
            photoViewer.W = (int) (f * f4);
            photoViewer.I0();
            ne8 ne8Var = photoViewer.z2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / f4;
            }
            ne8Var.a(f2, 0);
            if (photoViewer.C2 instanceof mhc) {
                ((mhc) photoViewer.C2).setHDRInfo(photoViewer.G2.V(null));
                mhc mhcVar = (mhc) photoViewer.C2;
                mhcVar.d = i4;
                mhcVar.e = i2;
                vg4 vg4Var = mhcVar.b;
                if (vg4Var != null) {
                    vg4Var.postRunnable(new sg4(vg4Var, i4, i2, (byte) 0));
                }
                if (photoViewer.d2 == 1) {
                    photoViewer.I1();
                }
            }
            photoViewer.I3 = true;
        }
    }

    public final void p(twe tweVar) {
        if (this.b) {
            xod.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((h8c) this.c).a(pa0.a(tweVar), new okb((byte) 19));
        } catch (Throwable unused) {
            xod.h("BillingLogger", "logging failed.");
        }
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((e29) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override
    public final boolean v0() {
        return true;
    }

    @Override
    public final void x0(int i, int i2) {
        this.b = true;
        ((aa9) this.c).q(i, i2);
    }

    public n41(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public n41(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public final void n() {
    }

    public final void o() {
    }

    public n41() {
        this.a = (byte) 5;
        this.c = new SparseBooleanArray();
    }

    public n41(yk2 yk2Var, boolean z) {
        this((byte) 11, (Object) yk2Var, false);
        this.a = (byte) 11;
        this.b = z;
    }

    public n41(fl6 fl6Var, boolean z) {
        this.a = (byte) 7;
        this.c = fl6Var;
        this.b = z;
    }

    public n41(wbd wbdVar, e29 e29Var) {
        this.a = (byte) 6;
        this.b = false;
        this.c = e29Var;
    }

    @Override
    public final void onSeekFinished(uk ukVar) {
    }

    @Override
    public final void onSeekStarted(uk ukVar) {
    }

    public n41(byte b) {
        this.a = b;
    }

    @Override
    public final void onRenderedFirstFrame(uk ukVar) {
        long j = ukVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.d8) {
            photoViewer.c8 = j;
            photoViewer.d8 = -1L;
            photoViewer.n();
        }
        if (photoViewer.F2 != null) {
            mic micVar = photoViewer.G2;
            if (micVar == null || !micVar.W) {
                hm.d3(new le8(this, (byte) 2), 64L);
            }
        }
    }
}
