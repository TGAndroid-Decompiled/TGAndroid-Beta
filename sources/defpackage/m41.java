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
public final class m41 implements ub6, aw7, uq6, klc, y59 {
    public final byte a;
    public boolean b;
    public Object c;

    public m41(boolean z, boolean z2, boolean z3) {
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
    public final void B(int i, int i2) {
        this.b = true;
        ((sc9) this.c).p(i, i2);
    }

    @Override
    public final void E0(Object obj) {
        this.b = true;
        Void r2 = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((v59) this.c).b;
        signInHubActivity.setResult(signInHubActivity.S, signInHubActivity.T);
        signInHubActivity.finish();
    }

    @Override
    public final boolean R(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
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
    public final void X(int i, int i2) {
        this.b = true;
        ((sc9) this.c).q(i, i2);
    }

    @Override
    public final void a(x59 x59Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        v2f.p(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(dn4 dn4Var) {
        for (int i = 0; i < dn4Var.a.size(); i++) {
            b(dn4Var.a(i));
        }
    }

    public final void d(int... iArr) {
        for (int i : iArr) {
            b(i);
        }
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

    public final dn4 f() {
        v2f.p(!this.b);
        this.b = true;
        return new dn4((SparseBooleanArray) this.c);
    }

    public final void g() {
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

    public final boolean h() {
        return this.b;
    }

    public final boolean i(int i, CharSequence charSequence) {
        if (charSequence != null && i >= 0 && charSequence.length() - i >= 0) {
            if (((hl2) this.c) == null) {
                return h();
            }
            boolean z = true;
            for (int i2 = 0; i2 < i && z; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                m41 m41Var = crb.a;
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
            return h();
        }
        zf8.d();
        return false;
    }

    public final void j() {
        this.b = false;
    }

    public final void k(char c) {
        yk1 yk1Var = (yk1) this.c;
        yk1Var.a(yk1Var.c, 1);
        char[] cArr = yk1Var.b;
        int i = yk1Var.c;
        yk1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void l(String str) {
        int i;
        str.getClass();
        yk1 yk1Var = (yk1) this.c;
        yk1Var.a(yk1Var.c, str.length() + 2);
        char[] cArr = yk1Var.b;
        int i2 = yk1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = wib.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    yk1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = wib.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            yk1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = wib.a[charAt];
                                str2.getClass();
                                yk1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), yk1Var.b, i5);
                                int length3 = str2.length() + i5;
                                yk1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = yk1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                yk1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        yk1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                yk1Var.a(i5, 1);
                yk1Var.b[i5] = '\"';
                yk1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        yk1Var.c = i4 + 1;
    }

    @Override
    public final void m0(int i, int i2) {
        ((sc9) this.c).n(i, i2, null);
    }

    public final void o(a0f a0fVar) {
        if (this.b) {
            gsd.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((fbc) this.c).a(na0.a(a0fVar), new knb((byte) 20));
        } catch (Throwable unused) {
            gsd.h("BillingLogger", "logging failed.");
        }
    }

    @Override
    public final void onError(mlc mlcVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.G2 == mlcVar) {
            ve4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.p0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) != null && findViewWithTag.getVisibility() == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.w2, photoViewer.E);
                String M0 = qf6.M0(2131689472, "AppName");
                qd qdVar = alertDialog$Builder.a;
                qdVar.S = M0;
                qdVar.U = qf6.M0(2131752535, null);
                alertDialog$Builder.j(qf6.M0(2131747531, "Open"), new i48(this, (byte) 6));
                alertDialog$Builder.g(qf6.M0(2131752562, "Cancel"), null);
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
            mlc mlcVar = photoViewer.G2;
            if (mlcVar == null || !mlcVar.X) {
                pl.f3(new eh8(this, (byte) 1), 64L);
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        mlc mlcVar;
        int i2;
        pkc pkcVar;
        mlc mlcVar2;
        boolean z2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        mlc mlcVar3 = photoViewer.G2;
        if (mlcVar3 != null) {
            if (!to.w() && !photoViewer.r) {
                z2 = false;
            } else {
                z2 = true;
            }
            mlcVar3.s0(z2);
        }
        if (this.b && (mlcVar = photoViewer.G2) != null && mlcVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.X6.isEmpty() && photoViewer.d7.isEmpty() && photoViewer.Z6.isEmpty() && !photoViewer.g7.isEmpty() && (i2 = photoViewer.P4) >= 0 && i2 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.P4);
                if (obj instanceof ms6) {
                    ms6 ms6Var = (ms6) obj;
                    if (ms6Var.b && (pkcVar = ms6Var.s) != null) {
                        photoViewer.G2.o0(pkcVar.d * ((float) mlcVar2.U()));
                        og8 og8Var = photoViewer.Y7;
                        if (og8Var != null) {
                            og8Var.setProgress(ms6Var.s.d);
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
        pl.e3(new eh8(this, (byte) 0));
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
            gh8 gh8Var = photoViewer.z2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / f4;
            }
            gh8Var.a(f2, 0);
            if (photoViewer.C2 instanceof lkc) {
                ((lkc) photoViewer.C2).setHDRInfo(photoViewer.G2.V(null));
                lkc lkcVar = (lkc) photoViewer.C2;
                lkcVar.d = i4;
                lkcVar.e = i2;
                mi4 mi4Var = lkcVar.b;
                if (mi4Var != null) {
                    mi4Var.postRunnable(new ii4(mi4Var, i4, i2, (byte) 0));
                }
                if (photoViewer.d2 == 1) {
                    photoViewer.I1();
                }
            }
            photoViewer.I3 = true;
        }
    }

    @Override
    public final void q(int i, int i2) {
        this.b = true;
        ((sc9) this.c).j(i, i2);
    }

    @Override
    public final boolean t(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return ((v59) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean v0() {
        return true;
    }

    public m41(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public m41(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public final void m() {
    }

    public final void n() {
    }

    public m41() {
        this.a = (byte) 5;
        this.c = new SparseBooleanArray();
    }

    public m41(hl2 hl2Var, boolean z) {
        this((byte) 11, (Object) hl2Var, false);
        this.a = (byte) 11;
        this.b = z;
    }

    public m41(gn6 gn6Var, boolean z) {
        this.a = (byte) 7;
        this.c = gn6Var;
        this.b = z;
    }

    public m41(efd efdVar, v59 v59Var) {
        this.a = (byte) 6;
        this.b = false;
        this.c = v59Var;
    }

    @Override
    public final void onSeekFinished(ck ckVar) {
    }

    @Override
    public final void onSeekStarted(ck ckVar) {
    }

    public m41(byte b) {
        this.a = b;
    }

    @Override
    public final void onRenderedFirstFrame(ck ckVar) {
        long j = ckVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.d8) {
            photoViewer.c8 = j;
            photoViewer.d8 = -1L;
            photoViewer.n();
        }
        if (photoViewer.F2 != null) {
            mlc mlcVar = photoViewer.G2;
            if (mlcVar == null || !mlcVar.X) {
                pl.f3(new eh8(this, (byte) 2), 64L);
            }
        }
    }
}
