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
public final class n51 implements sj6, j85, i85, m58, kz6, zzc, og9 {
    public final byte a;
    public boolean b;
    public Object c;

    public n51(boolean z, boolean z2, boolean z3) {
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
    public final int A0() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override
    public final void E0(int i, int i2) {
        this.b = true;
        ((gn9) this.c).q(i, i2);
    }

    @Override
    public final void G() {
        if (this.b) {
            ((p97) this.c).G();
        }
    }

    @Override
    public final void K0(int i, int i2) {
        ((gn9) this.c).n(i, i2, null);
    }

    @Override
    public final void O(int i, int i2) {
        this.b = true;
        ((gn9) this.c).p(i, i2);
    }

    @Override
    public final synchronized void O0() {
        if (this.b) {
            ((p97) this.c).O0();
        }
    }

    @Override
    public final synchronized void Z0(l85 l85Var, long j) {
        if (this.b) {
            ((p97) this.c).Z0(l85Var, j);
        }
    }

    @Override
    public final void a(ng9 ng9Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void b(int i) {
        nif.q(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    @Override
    public final void b1(Object obj) {
        this.b = true;
        Void r2 = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((zzb) this.c).b;
        signInHubActivity.setResult(signInHubActivity.V, signInHubActivity.W);
        signInHubActivity.finish();
    }

    public final void c(bs4 bs4Var) {
        for (int i = 0; i < bs4Var.a.size(); i++) {
            b(bs4Var.a(i));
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

    public final bs4 f() {
        nif.q(!this.b);
        this.b = true;
        return new bs4((SparseBooleanArray) this.c);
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
    public final void g0(l85 l85Var) {
        if (this.b) {
            ((p97) this.c).g0(l85Var);
        }
    }

    @Override
    public final synchronized void h() {
        if (this.b) {
            ((p97) this.c).h();
        }
    }

    public final boolean i() {
        return this.b;
    }

    public final boolean j(int i, CharSequence charSequence) {
        if (charSequence != null && i >= 0 && charSequence.length() - i >= 0) {
            if (((bt7) this.c) == null) {
                return i();
            }
            boolean z = true;
            for (int i2 = 0; i2 < i && z; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                n51 n51Var = n3c.a;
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
        ce8.d();
        return false;
    }

    public final void k() {
        this.b = false;
    }

    public final void l(char c) {
        em1 em1Var = (em1) this.c;
        em1Var.a(em1Var.c, 1);
        char[] cArr = em1Var.b;
        int i = em1Var.c;
        em1Var.c = i + 1;
        cArr[i] = c;
    }

    public final void m(String str) {
        int i;
        str.getClass();
        em1 em1Var = (em1) this.c;
        em1Var.a(em1Var.c, str.length() + 2);
        char[] cArr = em1Var.b;
        int i2 = em1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = yub.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    em1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = yub.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            em1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = yub.a[charAt];
                                str2.getClass();
                                em1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), em1Var.b, i5);
                                int length3 = str2.length() + i5;
                                em1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = em1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                em1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        em1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                em1Var.a(i5, 1);
                em1Var.b[i5] = '\"';
                em1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        em1Var.c = i4 + 1;
    }

    @Override
    public final void onError(b0d b0dVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.J2 == b0dVar) {
            pj4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.s0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) != null && findViewWithTag.getVisibility() == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.z2, photoViewer.H);
                String M0 = on6.M0(2131689472, "AppName");
                ee eeVar = alertDialog$Builder.a;
                eeVar.V = M0;
                eeVar.X = on6.M0(2131752537, null);
                alertDialog$Builder.j(on6.M0(2131747423, "Open"), new td8(this, (byte) 8));
                alertDialog$Builder.g(on6.M0(2131752564, "Cancel"), null);
                photoViewer.b2(alertDialog$Builder);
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
            photoViewer.D0();
            photoViewer.q(false);
        }
        if (photoViewer.I2 != null) {
            b0d b0dVar = photoViewer.J2;
            if (b0dVar == null || !b0dVar.a0) {
                cm.g3(new lr8(this, (byte) 1), 64L);
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        b0d b0dVar;
        int i2;
        byc bycVar;
        b0d b0dVar2;
        boolean z2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        b0d b0dVar3 = photoViewer.J2;
        if (b0dVar3 != null) {
            if (!hp.w() && !photoViewer.r) {
                z2 = false;
            } else {
                z2 = true;
            }
            b0dVar3.s0(z2);
        }
        if (this.b && (b0dVar = photoViewer.J2) != null && b0dVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.a7.isEmpty() && photoViewer.g7.isEmpty() && photoViewer.c7.isEmpty() && !photoViewer.j7.isEmpty() && (i2 = photoViewer.S4) >= 0 && i2 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.S4);
                if (obj instanceof p07) {
                    p07 p07Var = (p07) obj;
                    if (p07Var.b && (bycVar = p07Var.s) != null) {
                        photoViewer.J2.o0(bycVar.d * ((float) b0dVar2.U()));
                        vq8 vq8Var = photoViewer.c8;
                        if (vq8Var != null) {
                            vq8Var.setProgress(p07Var.s.d);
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
        cm.f3(new lr8(this, (byte) 0));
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
            photoViewer.I0();
            nr8 nr8Var = photoViewer.C2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / f4;
            }
            nr8Var.a(f2, 0);
            if (photoViewer.F2 instanceof xxc) {
                ((xxc) photoViewer.F2).setHDRInfo(photoViewer.J2.V(null));
                xxc xxcVar = (xxc) photoViewer.F2;
                xxcVar.d = i4;
                xxcVar.e = i2;
                gn4 gn4Var = xxcVar.b;
                if (gn4Var != null) {
                    gn4Var.postRunnable(new cn4(gn4Var, i4, i2, (byte) 0));
                }
                if (photoViewer.g2 == 1) {
                    photoViewer.I1();
                }
            }
            photoViewer.L3 = true;
        }
    }

    public final void p(vef vefVar) {
        if (this.b) {
            z6e.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((hoc) this.c).a(jb0.a(vefVar), new nhc((byte) 7));
        } catch (Throwable unused) {
            z6e.h("BillingLogger", "logging failed.");
        }
    }

    public final String toString() {
        switch (this.a) {
            case 8:
                return ((zzb) this.c).toString();
            default:
                return super.toString();
        }
    }

    @Override
    public final boolean w(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    @Override
    public final boolean w1() {
        return true;
    }

    @Override
    public final void x(int i, int i2) {
        this.b = true;
        ((gn9) this.c).j(i, i2);
    }

    @Override
    public final boolean x0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    public n51(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public n51(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public n51() {
        this.a = (byte) 6;
        this.c = new SparseBooleanArray();
    }

    public final void n() {
    }

    public final void o() {
    }

    public n51(Context context) {
        this.a = (byte) 4;
        this.c = context.getApplicationContext();
        this.b = true;
    }

    public n51(bt7 bt7Var, boolean z) {
        this((byte) 13, (Object) bt7Var, false);
        this.a = (byte) 13;
        this.b = z;
    }

    public n51(iv6 iv6Var, boolean z) {
        this.a = (byte) 9;
        this.c = iv6Var;
        this.b = z;
    }

    @Override
    public final void onSeekFinished(pk pkVar) {
    }

    @Override
    public final void onSeekStarted(pk pkVar) {
    }

    public n51(fud fudVar, zzb zzbVar) {
        this.a = (byte) 8;
        this.b = false;
        this.c = zzbVar;
    }

    public n51(e85 e85Var, lh3 lh3Var, k85 k85Var, pyc pycVar) {
        this.a = (byte) 7;
        this.c = new p97(e85Var, lh3Var, k85Var, pycVar);
    }

    public n51(byte b) {
        this.a = b;
    }

    @Override
    public final void onRenderedFirstFrame(pk pkVar) {
        long j = pkVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.h8) {
            photoViewer.g8 = j;
            photoViewer.h8 = -1L;
            photoViewer.n();
        }
        if (photoViewer.I2 != null) {
            b0d b0dVar = photoViewer.J2;
            if (b0dVar == null || !b0dVar.a0) {
                cm.g3(new lr8(this, (byte) 2), 64L);
            }
        }
    }
}
