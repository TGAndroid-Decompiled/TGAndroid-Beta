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
public final class o31 implements ba6, fu7, bp6, hjc, c49 {
    public final byte a;
    public boolean b;
    public Object c;

    public o31(boolean z, boolean z2, boolean z3) {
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
        ((xa9) this.c).p(i, i2);
    }

    @Override
    public final boolean R(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override
    public final void R0(int i, int i2) {
        ((xa9) this.c).n(i, i2, null);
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
    public final void a(b49 b49Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        u0f.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(ml4 ml4Var) {
        for (int i = 0; i < ml4Var.a.size(); i++) {
            b(ml4Var.a(i));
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
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((d39) this.c).b;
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
        ((xa9) this.c).j(i, i2);
    }

    public final ml4 g() {
        u0f.p(!this.b);
        this.b = true;
        return new ml4((SparseBooleanArray) this.c);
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
            if (((ak2) this.c) == null) {
                return i();
            }
            boolean z = true;
            for (int i2 = 0; i2 < i && z; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                o31 o31Var = bpb.a;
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
        vd8.d();
        return false;
    }

    public final void k() {
        this.b = false;
    }

    public final void l(char c) {
        yj1 yj1Var = (yj1) this.c;
        yj1Var.a(yj1Var.c, 1);
        char[] cArr = yj1Var.b;
        int i = yj1Var.c;
        yj1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void m(String str) {
        int i;
        str.getClass();
        yj1 yj1Var = (yj1) this.c;
        yj1Var.a(yj1Var.c, str.length() + 2);
        char[] cArr = yj1Var.b;
        int i2 = yj1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = xgb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    yj1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = xgb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            yj1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = xgb.a[charAt];
                                str2.getClass();
                                yj1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), yj1Var.b, i5);
                                int length3 = str2.length() + i5;
                                yj1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = yj1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                yj1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        yj1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                yj1Var.a(i5, 1);
                yj1Var.b[i5] = '\"';
                yj1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        yj1Var.c = i4 + 1;
    }

    @Override
    public final void onError(jjc jjcVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.G2 == jjcVar) {
            ed4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.p0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) != null && findViewWithTag.getVisibility() == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.w2, photoViewer.E);
                String M0 = xd6.M0(2131689472, "AppName");
                id idVar = alertDialog$Builder.a;
                idVar.S = M0;
                idVar.U = xd6.M0(2131752535, null);
                alertDialog$Builder.j(xd6.M0(2131747536, "Open"), new o28(this, (byte) 6));
                alertDialog$Builder.g(xd6.M0(2131752562, "Cancel"), null);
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
            jjc jjcVar = photoViewer.G2;
            if (jjcVar == null || !jjcVar.W) {
                hl.e3(new jf8(this, (byte) 1), 64L);
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        jjc jjcVar;
        int i2;
        nic nicVar;
        jjc jjcVar2;
        boolean z2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        jjc jjcVar3 = photoViewer.G2;
        if (jjcVar3 != null) {
            if (!go.w() && !photoViewer.r) {
                z2 = false;
            } else {
                z2 = true;
            }
            jjcVar3.s0(z2);
        }
        if (this.b && (jjcVar = photoViewer.G2) != null && jjcVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.X6.isEmpty() && photoViewer.d7.isEmpty() && photoViewer.Z6.isEmpty() && !photoViewer.g7.isEmpty() && (i2 = photoViewer.P4) >= 0 && i2 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.P4);
                if (obj instanceof uq6) {
                    uq6 uq6Var = (uq6) obj;
                    if (uq6Var.b && (nicVar = uq6Var.s) != null) {
                        photoViewer.G2.o0(nicVar.d * ((float) jjcVar2.U()));
                        te8 te8Var = photoViewer.Y7;
                        if (te8Var != null) {
                            te8Var.setProgress(uq6Var.s.d);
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
        hl.d3(new jf8(this, (byte) 0));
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
            lf8 lf8Var = photoViewer.z2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / f4;
            }
            lf8Var.a(f2, 0);
            if (photoViewer.C2 instanceof jic) {
                ((jic) photoViewer.C2).setHDRInfo(photoViewer.G2.V(null));
                jic jicVar = (jic) photoViewer.C2;
                jicVar.d = i4;
                jicVar.e = i2;
                ug4 ug4Var = jicVar.b;
                if (ug4Var != null) {
                    ug4Var.postRunnable(new rg4(ug4Var, i4, i2, (byte) 0));
                }
                if (photoViewer.d2 == 1) {
                    photoViewer.I1();
                }
            }
            photoViewer.I3 = true;
        }
    }

    public final void p(aye ayeVar) {
        if (this.b) {
            dqd.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((e9c) this.c).a(p90.a(ayeVar), new llb((byte) 21));
        } catch (Throwable unused) {
            dqd.h("BillingLogger", "logging failed.");
        }
    }

    @Override
    public final boolean t0() {
        return true;
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((d39) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override
    public final void x0(int i, int i2) {
        this.b = true;
        ((xa9) this.c).q(i, i2);
    }

    public o31(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public o31(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public final void n() {
    }

    public final void o() {
    }

    public o31() {
        this.a = (byte) 5;
        this.c = new SparseBooleanArray();
    }

    public o31(ak2 ak2Var, boolean z) {
        this((byte) 11, (Object) ak2Var, false);
        this.a = (byte) 11;
        this.b = z;
    }

    public o31(ol6 ol6Var, boolean z) {
        this.a = (byte) 7;
        this.c = ol6Var;
        this.b = z;
    }

    public o31(cdd cddVar, d39 d39Var) {
        this.a = (byte) 6;
        this.b = false;
        this.c = d39Var;
    }

    @Override
    public final void onSeekFinished(uj ujVar) {
    }

    @Override
    public final void onSeekStarted(uj ujVar) {
    }

    public o31(byte b) {
        this.a = b;
    }

    @Override
    public final void onRenderedFirstFrame(uj ujVar) {
        long j = ujVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.d8) {
            photoViewer.c8 = j;
            photoViewer.d8 = -1L;
            photoViewer.n();
        }
        if (photoViewer.F2 != null) {
            jjc jjcVar = photoViewer.G2;
            if (jjcVar == null || !jjcVar.W) {
                hl.e3(new jf8(this, (byte) 2), 64L);
            }
        }
    }
}
