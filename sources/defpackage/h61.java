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
public final class h61 implements vk6, m95, l95, w68, n07, ple, ci9 {
    public final byte a;
    public boolean b;
    public Object c;

    public h61(boolean z, boolean z2, boolean z3) {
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
    public final void C() {
        if (this.b) {
            ((ta7) this.c).C();
        }
    }

    @Override
    public final void G0(int i, int i2) {
        this.b = true;
        ((to9) this.c).q(i, i2);
    }

    @Override
    public final synchronized void H0(o95 o95Var, long j) {
        if (this.b) {
            ((ta7) this.c).H0(o95Var, j);
        }
    }

    @Override
    public final void M(o95 o95Var) {
        if (this.b) {
            ((ta7) this.c).M(o95Var);
        }
    }

    @Override
    public final synchronized void N0() {
        if (this.b) {
            ((ta7) this.c).N0();
        }
    }

    @Override
    public final void V0(Object obj) {
        this.b = true;
        Void r2 = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((tee) this.c).b;
        signInHubActivity.setResult(signInHubActivity.V, signInHubActivity.W);
        signInHubActivity.finish();
    }

    @Override
    public final void a(bi9 bi9Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        i4h.q(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    public final void c(at4 at4Var) {
        for (int i = 0; i < at4Var.a.size(); i++) {
            b(at4Var.a(i));
        }
    }

    @Override
    public final boolean c1() {
        return true;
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

    public final at4 f() {
        i4h.q(!this.b);
        this.b = true;
        return new at4((SparseBooleanArray) this.c);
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

    @Override
    public final synchronized void h() {
        if (this.b) {
            ((ta7) this.c).h();
        }
    }

    @Override
    public final void h0(int i, int i2) {
        this.b = true;
        ((to9) this.c).p(i, i2);
    }

    public final boolean i() {
        return this.b;
    }

    public final boolean j(int i, CharSequence charSequence) {
        if (charSequence != null && i >= 0 && charSequence.length() - i >= 0) {
            if (((ju7) this.c) == null) {
                return i();
            }
            boolean z = true;
            for (int i2 = 0; i2 < i && z; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                h61 h61Var = tod.a;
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
        lf8.d();
        return false;
    }

    @Override
    public final boolean j0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    public final void k() {
        this.b = false;
    }

    public final void l(char c) {
        wm1 wm1Var = (wm1) this.c;
        wm1Var.a(wm1Var.c, 1);
        char[] cArr = wm1Var.b;
        int i = wm1Var.c;
        wm1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void m(String str) {
        int i;
        str.getClass();
        wm1 wm1Var = (wm1) this.c;
        wm1Var.a(wm1Var.c, str.length() + 2);
        char[] cArr = wm1Var.b;
        int i2 = wm1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = swb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    wm1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = swb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            wm1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = swb.a[charAt];
                                str2.getClass();
                                wm1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), wm1Var.b, i5);
                                int length3 = str2.length() + i5;
                                wm1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = wm1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                wm1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        wm1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                wm1Var.a(i5, 1);
                wm1Var.b[i5] = '\"';
                wm1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        wm1Var.c = i4 + 1;
    }

    @Override
    public final void o1(int i, int i2) {
        ((to9) this.c).n(i, i2, null);
    }

    @Override
    public final void onError(rle rleVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.J2 == rleVar) {
            mk4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.s0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) != null && findViewWithTag.getVisibility() == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.z2, photoViewer.H);
                String M0 = qo6.M0(2131689472, "AppName");
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                dfVar.X = qo6.M0(2131752505, null);
                alertDialog$Builder.j(qo6.M0(2131747382, "Open"), new ha8(this, (byte) 12));
                alertDialog$Builder.g(qo6.M0(2131752532, "Cancel"), null);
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
            photoViewer.r(false);
        }
        if (photoViewer.I2 != null) {
            rle rleVar = photoViewer.J2;
            if (rleVar == null || !rleVar.b0) {
                an.i3(new vs8(this, (byte) 1), 64L);
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        rle rleVar;
        int i2;
        sje sjeVar;
        rle rleVar2;
        boolean z2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        rle rleVar3 = photoViewer.J2;
        if (rleVar3 != null) {
            if (!fq.w() && !photoViewer.r) {
                z2 = false;
            } else {
                z2 = true;
            }
            rleVar3.s0(z2);
        }
        if (this.b && (rleVar = photoViewer.J2) != null && rleVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.a7.isEmpty() && photoViewer.g7.isEmpty() && photoViewer.c7.isEmpty() && !photoViewer.j7.isEmpty() && (i2 = photoViewer.S4) >= 0 && i2 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.S4);
                if (obj instanceof t17) {
                    t17 t17Var = (t17) obj;
                    if (t17Var.b && (sjeVar = t17Var.s) != null) {
                        photoViewer.J2.o0(sjeVar.d * ((float) rleVar2.U()));
                        es8 es8Var = photoViewer.c8;
                        if (es8Var != null) {
                            es8Var.setProgress(t17Var.s.d);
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
        an.h3(new vs8(this, (byte) 0));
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
            xs8 xs8Var = photoViewer.C2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / f4;
            }
            xs8Var.a(f2, 0);
            if (photoViewer.F2 instanceof oje) {
                ((oje) photoViewer.F2).setHDRInfo(photoViewer.J2.V(null));
                oje ojeVar = (oje) photoViewer.F2;
                ojeVar.d = i4;
                ojeVar.e = i2;
                do4 do4Var = ojeVar.b;
                if (do4Var != null) {
                    do4Var.postRunnable(new ao4(do4Var, i4, i2, (byte) 0));
                }
                if (photoViewer.g2 == 1) {
                    photoViewer.J1();
                }
            }
            photoViewer.L3 = true;
        }
    }

    public final void p(o0h o0hVar) {
        if (this.b) {
            vsf.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((r9e) this.c).a(hc0.a(o0hVar), new zwd((byte) 8));
        } catch (Throwable unused) {
            vsf.h("BillingLogger", "logging failed.");
        }
    }

    @Override
    public final int s0() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((tee) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override
    public final void y(int i, int i2) {
        this.b = true;
        ((to9) this.c).j(i, i2);
    }

    public h61(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public h61(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public h61() {
        this.a = (byte) 6;
        this.c = new SparseBooleanArray();
    }

    public final void n() {
    }

    public final void o() {
    }

    public h61(Context context) {
        this.a = (byte) 4;
        this.c = context.getApplicationContext();
        this.b = true;
    }

    public h61(ju7 ju7Var, boolean z) {
        this((byte) 13, (Object) ju7Var, false);
        this.a = (byte) 13;
        this.b = z;
    }

    @Override
    public final void onSeekFinished(nl nlVar) {
    }

    @Override
    public final void onSeekStarted(nl nlVar) {
    }

    public h61(lw6 lw6Var, boolean z) {
        this.a = (byte) 9;
        this.c = lw6Var;
        this.b = z;
    }

    public h61(zff zffVar, tee teeVar) {
        this.a = (byte) 8;
        this.b = false;
        this.c = teeVar;
    }

    public h61(h95 h95Var, hi3 hi3Var, n95 n95Var, fke fkeVar) {
        this.a = (byte) 7;
        this.c = new ta7(h95Var, hi3Var, n95Var, fkeVar);
    }

    public h61(byte b) {
        this.a = b;
    }

    @Override
    public final void onRenderedFirstFrame(nl nlVar) {
        long j = nlVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.h8) {
            photoViewer.g8 = j;
            photoViewer.h8 = -1L;
            photoViewer.o();
        }
        if (photoViewer.I2 != null) {
            rle rleVar = photoViewer.J2;
            if (rleVar == null || !rleVar.b0) {
                an.i3(new vs8(this, (byte) 2), 64L);
            }
        }
    }
}
