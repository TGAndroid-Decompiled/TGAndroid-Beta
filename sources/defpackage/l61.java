package defpackage;

import android.content.Context;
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
public final class l61 implements zk6, q95, p95, n68, g07, y0d, ih9 {
    public final byte a;
    public boolean b;
    public Object c;

    public l61(boolean z, boolean z2, boolean z3) {
        boolean z4;
        this.a = (byte) 10;
        if (!z && !z2 && !z3) {
            z4 = false;
        } else {
            z4 = true;
        }
        this.b = z4;
    }

    @Override
    public final boolean B(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override
    public final void C0(int i, int i2) {
        this.b = true;
        ((zn9) this.c).q(i, i2);
    }

    @Override
    public final synchronized void G0(s95 s95Var, long j) {
        if (this.b) {
            ((ma7) this.c).G0(s95Var, j);
        }
    }

    @Override
    public final void J() {
        if (this.b) {
            ((ma7) this.c).J();
        }
    }

    @Override
    public final void M(int i, int i2) {
        this.b = true;
        ((zn9) this.c).p(i, i2);
    }

    @Override
    public final synchronized void T0() {
        if (this.b) {
            ((ma7) this.c).T0();
        }
    }

    @Override
    public final void V0(int i, int i2) {
        ((zn9) this.c).n(i, i2, null);
    }

    @Override
    public final void Y(s95 s95Var) {
        if (this.b) {
            ((ma7) this.c).Y(s95Var);
        }
    }

    @Override
    public final void a(hh9 hh9Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    @Override
    public final boolean a1() {
        return true;
    }

    public final void b(int i) {
        tjf.q(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(ft4 ft4Var) {
        for (int i = 0; i < ft4Var.a.size(); i++) {
            b(ft4Var.a(i));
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

    public final ft4 f() {
        tjf.q(!this.b);
        this.b = true;
        return new ft4((SparseBooleanArray) this.c);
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
            if (((zt7) this.c) == null) {
                return h();
            }
            boolean z = true;
            for (int i2 = 0; i2 < i && z; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                l61 l61Var = i4c.a;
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
        qe8.d();
        return false;
    }

    public final void j() {
        this.b = false;
    }

    @Override
    public final void j1(Object obj) {
        this.b = true;
        Void r2 = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((awd) this.c).b;
        signInHubActivity.setResult(signInHubActivity.V, signInHubActivity.W);
        signInHubActivity.finish();
    }

    public final void k(char c) {
        an1 an1Var = (an1) this.c;
        an1Var.a(an1Var.c, 1);
        char[] cArr = an1Var.b;
        int i = an1Var.c;
        an1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void l(String str) {
        int i;
        str.getClass();
        an1 an1Var = (an1) this.c;
        an1Var.a(an1Var.c, str.length() + 2);
        char[] cArr = an1Var.b;
        int i2 = an1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = bwb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    an1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = bwb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            an1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = bwb.a[charAt];
                                str2.getClass();
                                an1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), an1Var.b, i5);
                                int length3 = str2.length() + i5;
                                an1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = an1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                an1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        an1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                an1Var.a(i5, 1);
                an1Var.b[i5] = '\"';
                an1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        an1Var.c = i4 + 1;
    }

    @Override
    public final synchronized void m() {
        if (this.b) {
            ((ma7) this.c).m();
        }
    }

    @Override
    public final void onError(a1d a1dVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.J2 == a1dVar) {
            rk4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.s0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) != null && findViewWithTag.getVisibility() == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.z2, photoViewer.H);
                String M0 = uo6.M0(2131689472, "AppName");
                ef efVar = alertDialog$Builder.a;
                efVar.V = M0;
                efVar.X = uo6.M0(2131752505, null);
                alertDialog$Builder.j(uo6.M0(2131747382, "Open"), new dc8(this, (byte) 10));
                alertDialog$Builder.g(uo6.M0(2131752532, "Cancel"), null);
                photoViewer.c2(alertDialog$Builder);
            }
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (!photoViewer.K3) {
            photoViewer.K3 = true;
            photoViewer.i0.invalidate();
        }
        if (!photoViewer.H2) {
            photoViewer.E0();
            photoViewer.s(false);
        }
        if (photoViewer.I2 != null) {
            a1d a1dVar = photoViewer.J2;
            if (a1dVar == null || !a1dVar.b0) {
                cn.h3(new zr8(this, (byte) 1), 64L);
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        a1d a1dVar;
        int i2;
        bzc bzcVar;
        a1d a1dVar2;
        boolean z2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        a1d a1dVar3 = photoViewer.J2;
        if (a1dVar3 != null) {
            if (!hq.w() && !photoViewer.r) {
                z2 = false;
            } else {
                z2 = true;
            }
            a1dVar3.s0(z2);
        }
        if (this.b && (a1dVar = photoViewer.J2) != null && a1dVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.a7.isEmpty() && photoViewer.g7.isEmpty() && photoViewer.c7.isEmpty() && !photoViewer.j7.isEmpty() && (i2 = photoViewer.S4) >= 0 && i2 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.S4);
                if (obj instanceof l17) {
                    l17 l17Var = (l17) obj;
                    if (l17Var.b && (bzcVar = l17Var.s) != null) {
                        photoViewer.J2.o0(bzcVar.d * ((float) a1dVar2.U()));
                        jr8 jr8Var = photoViewer.c8;
                        if (jr8Var != null) {
                            jr8Var.setProgress(l17Var.s.d);
                        }
                    }
                }
            }
        }
        photoViewer.N2(i, z);
    }

    @Override
    public final boolean onSurfaceDestroyed(SurfaceTexture surfaceTexture) {
        return false;
    }

    @Override
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        cn.g3(new zr8(this, (byte) 0));
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        float f2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.C2 != null) {
            float f3 = i * f;
            int i4 = (int) f3;
            photoViewer.Y = i4;
            float f4 = i2;
            photoViewer.Z = (int) (f * f4);
            photoViewer.J0();
            bs8 bs8Var = photoViewer.C2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / f4;
            }
            bs8Var.a(f2, 0);
            if (photoViewer.F2 instanceof xyc) {
                ((xyc) photoViewer.F2).setHDRInfo(photoViewer.J2.V(null));
                xyc xycVar = (xyc) photoViewer.F2;
                xycVar.d = i4;
                xycVar.e = i2;
                io4 io4Var = xycVar.b;
                if (io4Var != null) {
                    io4Var.postRunnable(new fo4(io4Var, i4, i2, (byte) 0));
                }
                if (photoViewer.g2 == 1) {
                    photoViewer.J1();
                }
            }
            photoViewer.L3 = true;
        }
    }

    public final void p(zff zffVar) {
        if (this.b) {
            f8e.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((epc) this.c).a(jc0.a(zffVar), new qac((byte) 10));
        } catch (Throwable unused) {
            f8e.h("BillingLogger", "logging failed.");
        }
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((awd) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean u0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    @Override
    public final int v0() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override
    public final void x(int i, int i2) {
        this.b = true;
        ((zn9) this.c).j(i, i2);
    }

    public l61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public l61(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public final void n() {
    }

    public final void o() {
    }

    public l61() {
        this.a = (byte) 6;
        this.c = new SparseBooleanArray();
    }

    public l61(Context context) {
        this.a = (byte) 4;
        this.c = context.getApplicationContext();
        this.b = true;
    }

    public l61(zt7 zt7Var, boolean z) {
        this((byte) 13, (Object) zt7Var, false);
        this.a = (byte) 13;
        this.b = z;
    }

    @Override
    public final void onSeekFinished(pl plVar) {
    }

    @Override
    public final void onSeekStarted(pl plVar) {
    }

    public l61(pw6 pw6Var, boolean z) {
        this.a = (byte) 9;
        this.c = pw6Var;
        this.b = z;
    }

    public l61(jvd jvdVar, awd awdVar) {
        this.a = (byte) 8;
        this.b = false;
        this.c = awdVar;
    }

    public l61(l95 l95Var, oi3 oi3Var, r95 r95Var, ozc ozcVar) {
        this.a = (byte) 7;
        this.c = new ma7(l95Var, oi3Var, r95Var, ozcVar);
    }

    public l61(byte b) {
        this.a = b;
    }

    @Override
    public final void onRenderedFirstFrame(pl plVar) {
        long j = plVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.h8) {
            photoViewer.g8 = j;
            photoViewer.h8 = -1L;
            photoViewer.p();
        }
        if (photoViewer.I2 != null) {
            a1d a1dVar = photoViewer.J2;
            if (a1dVar == null || !a1dVar.b0) {
                cn.h3(new zr8(this, (byte) 2), 64L);
            }
        }
    }
}
