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
public final class e51 implements ol7, qe6, k55, j55, pz7, pt6, acf, d99, ile {
    public final byte a;
    public boolean b;
    public Object c;

    public e51(boolean z, boolean z2, boolean z3) {
        boolean z4;
        this.a = (byte) 11;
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
            ((w37) this.c).C();
        }
    }

    @Override
    public final synchronized void E0() {
        if (this.b) {
            ((w37) this.c).E0();
        }
    }

    @Override
    public final void G0(Object obj) {
        this.b = true;
        Void r2 = (Void) obj;
        SignInHubActivity signInHubActivity = (SignInHubActivity) ((x6b) this.c).b;
        signInHubActivity.setResult(signInHubActivity.V, signInHubActivity.W);
        signInHubActivity.finish();
    }

    @Override
    public final void I(m55 m55Var) {
        if (this.b) {
            ((w37) this.c).I(m55Var);
        }
    }

    @Override
    public final boolean M0() {
        return true;
    }

    @Override
    public final void O0(int i, int i2) {
        ((of9) this.c).n(i, i2, null);
    }

    @Override
    public final void W(int i, int i2) {
        this.b = true;
        ((of9) this.c).p(i, i2);
    }

    @Override
    public final boolean a() {
        return this.b;
    }

    @Override
    public final void b(c99 c99Var, int i) {
        StringBuilder sb = (StringBuilder) this.c;
        if (this.b) {
            this.b = false;
        } else {
            sb.append(", ");
        }
        sb.append(i);
    }

    public final void c(int i) {
        evh.q(!this.b);
        ((SparseBooleanArray) this.c).append(i, true);
    }

    @Override
    public final MediaCodecInfo d(int i) {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr[i];
    }

    public final void e(cp4 cp4Var) {
        for (int i = 0; i < cp4Var.a.size(); i++) {
            c(cp4Var.a(i));
        }
    }

    @Override
    public final void f(int i, int i2) {
        this.b = true;
        ((of9) this.c).j(i, i2);
    }

    public final void g(int... iArr) {
        for (int i : iArr) {
            c(i);
        }
    }

    public final cp4 h() {
        evh.q(!this.b);
        this.b = true;
        return new cp4((SparseBooleanArray) this.c);
    }

    public final void i() {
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
    public final synchronized void i1(m55 m55Var, long j) {
        if (this.b) {
            ((w37) this.c).i1(m55Var, j);
        }
    }

    public final boolean j() {
        return this.b;
    }

    @Override
    public final boolean j0(String str, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureRequired(str);
    }

    public final boolean k(int i, CharSequence charSequence) {
        if (charSequence != null && i >= 0 && charSequence.length() - i >= 0) {
            if (((gn7) this.c) == null) {
                return j();
            }
            boolean z = true;
            for (int i2 = 0; i2 < i && z; i2++) {
                byte directionality = Character.getDirectionality(charSequence.charAt(i2));
                e51 e51Var = fge.a;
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
            return j();
        }
        q78.d();
        return false;
    }

    public final void l() {
        this.b = false;
    }

    public final void m(char c) {
        ll1 ll1Var = (ll1) this.c;
        ll1Var.a(ll1Var.c, 1);
        char[] cArr = ll1Var.b;
        int i = ll1Var.c;
        ll1Var.c = i + 1;
        cArr[i] = c;
    }

    @Override
    public final void n(boolean z) {
        boolean z2 = this.b;
        yv1 yv1Var = ((vr1) this.c).b;
        if (z && (yv1Var.f != null || z2)) {
            xl7 messagesStorage = yv1Var.getMessagesStorage();
            messagesStorage.a.b(new vk7(messagesStorage, yv1Var.q6, new ur1(this, z2, (byte) 1), (byte) 0));
            return;
        }
        yv1Var.Sa(yv1Var.w4, z);
    }

    public final void o(String str) {
        int i;
        str.getClass();
        ll1 ll1Var = (ll1) this.c;
        ll1Var.a(ll1Var.c, str.length() + 2);
        char[] cArr = ll1Var.b;
        int i2 = ll1Var.c;
        int i3 = i2 + 1;
        cArr[i2] = '\"';
        int length = str.length();
        str.getChars(0, length, cArr, i3);
        int i4 = length + i3;
        int i5 = i3;
        while (i5 < i4) {
            char c = cArr[i5];
            byte[] bArr = elb.b;
            if (c < bArr.length && bArr[c] != 0) {
                int length2 = str.length();
                for (int i6 = i5 - i3; i6 < length2; i6++) {
                    ll1Var.a(i5, 2);
                    char charAt = str.charAt(i6);
                    byte[] bArr2 = elb.b;
                    if (charAt < bArr2.length) {
                        byte b = bArr2[charAt];
                        if (b == 0) {
                            i = i5 + 1;
                            ll1Var.b[i5] = charAt;
                        } else {
                            if (b == 1) {
                                String str2 = elb.a[charAt];
                                str2.getClass();
                                ll1Var.a(i5, str2.length());
                                str2.getChars(0, str2.length(), ll1Var.b, i5);
                                int length3 = str2.length() + i5;
                                ll1Var.c = length3;
                                i5 = length3;
                            } else {
                                char[] cArr2 = ll1Var.b;
                                cArr2[i5] = '\\';
                                cArr2[i5 + 1] = (char) b;
                                i5 += 2;
                                ll1Var.c = i5;
                            }
                        }
                    } else {
                        i = i5 + 1;
                        ll1Var.b[i5] = charAt;
                    }
                    i5 = i;
                }
                ll1Var.a(i5, 1);
                ll1Var.b[i5] = '\"';
                ll1Var.c = i5 + 1;
                return;
            }
            i5++;
        }
        cArr[i4] = '\"';
        ll1Var.c = i4 + 1;
    }

    @Override
    public final void onError(ccf ccfVar, Exception exc) {
        View findViewWithTag;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (photoViewer.J2 == ccfVar) {
            tg4.g(exc, true);
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = photoViewer.s0.b;
            if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (findViewWithTag = actionBarPopupWindow$ActionBarPopupWindowLayout.findViewWithTag(10)) != null && findViewWithTag.getVisibility() == 0) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, photoViewer.z2, photoViewer.H);
                String M0 = ki6.M0(2131689472, "AppName");
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                zeVar.X = ki6.M0(2131752505, null);
                alertDialog$Builder.j(ki6.M0(2131747382, "Open"), new e58(this, (byte) 10));
                alertDialog$Builder.g(ki6.M0(2131752532, "Cancel"), null);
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
            ccf ccfVar = photoViewer.J2;
            if (ccfVar == null || !ccfVar.b0) {
                nm.i3(new lk8(this, (byte) 1), 64L);
            }
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        ccf ccfVar;
        int i2;
        daf dafVar;
        ccf ccfVar2;
        boolean z2;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        ccf ccfVar3 = photoViewer.J2;
        if (ccfVar3 != null) {
            if (!sp.w() && !photoViewer.r) {
                z2 = false;
            } else {
                z2 = true;
            }
            ccfVar3.s0(z2);
        }
        if (this.b && (ccfVar = photoViewer.J2) != null && ccfVar.U() != -9223372036854775807L) {
            this.b = false;
            if (photoViewer.a7.isEmpty() && photoViewer.g7.isEmpty() && photoViewer.c7.isEmpty() && !photoViewer.j7.isEmpty() && (i2 = photoViewer.S4) >= 0 && i2 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.S4);
                if (obj instanceof uu6) {
                    uu6 uu6Var = (uu6) obj;
                    if (uu6Var.b && (dafVar = uu6Var.s) != null) {
                        photoViewer.J2.o0(dafVar.d * ((float) ccfVar2.U()));
                        vj8 vj8Var = photoViewer.c8;
                        if (vj8Var != null) {
                            vj8Var.setProgress(uu6Var.s.d);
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
        nm.h3(new lk8(this, (byte) 0));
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
            nk8 nk8Var = photoViewer.C2;
            if (i2 == 0) {
                f2 = 1.0f;
            } else {
                f2 = f3 / f4;
            }
            nk8Var.a(f2, 0);
            if (photoViewer.F2 instanceof z9f) {
                ((z9f) photoViewer.F2).setHDRInfo(photoViewer.J2.V(null));
                z9f z9fVar = (z9f) photoViewer.F2;
                z9fVar.d = i4;
                z9fVar.e = i2;
                lk4 lk4Var = z9fVar.b;
                if (lk4Var != null) {
                    lk4Var.postRunnable(new ik4(lk4Var, i4, i2, (byte) 0));
                }
                if (photoViewer.g2 == 1) {
                    photoViewer.J1();
                }
            }
            photoViewer.L3 = true;
        }
    }

    @Override
    public final boolean p() {
        return true;
    }

    @Override
    public final int p0() {
        MediaCodecInfo[] mediaCodecInfoArr = (MediaCodecInfo[]) this.c;
        if (mediaCodecInfoArr == null) {
            mediaCodecInfoArr = new MediaCodecList(this.b ? 1 : 0).getCodecInfos();
            this.c = mediaCodecInfoArr;
        }
        return mediaCodecInfoArr.length;
    }

    @Override
    public final void q0(int i, int i2) {
        this.b = true;
        ((of9) this.c).q(i, i2);
    }

    @Override
    public final synchronized void s() {
        if (this.b) {
            ((w37) this.c).s();
        }
    }

    @Override
    public final void t(boolean z) {
        boolean z2 = !this.b;
        this.b = z2;
        wv1 wv1Var = ((yv1) this.c).Na;
        wv1Var.s(wv1Var.f, wv1Var.g, z, Boolean.valueOf(z2), false);
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                return ((x6b) this.c).toString();
            default:
                return super.toString();
        }
    }

    public final void u(vqh vqhVar) {
        if (this.b) {
            djg.h("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            ((o0f) this.c).a(rb0.a(vqhVar), new wte((byte) 7));
        } catch (Throwable unused) {
            djg.h("BillingLogger", "logging failed.");
        }
    }

    @Override
    public final boolean v(String str, String str2, MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported(str);
    }

    public e51(Object obj, byte b) {
        this.a = b;
        this.c = obj;
        this.b = true;
    }

    public e51(Object obj, byte b, boolean z) {
        this.a = b;
        this.c = obj;
    }

    public e51(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    public final void q() {
    }

    public final void r() {
    }

    public e51() {
        this.a = (byte) 7;
        this.c = new SparseBooleanArray();
    }

    public e51(Context context) {
        this.a = (byte) 5;
        this.c = context.getApplicationContext();
        this.b = true;
    }

    public e51(gn7 gn7Var, boolean z) {
        this((Object) gn7Var, (byte) 15, false);
        this.a = (byte) 15;
        this.b = z;
    }

    @Override
    public final void onSeekFinished(al alVar) {
    }

    @Override
    public final void onSeekStarted(al alVar) {
    }

    public e51(h6g h6gVar, x6b x6bVar) {
        this.a = (byte) 9;
        this.b = false;
        this.c = x6bVar;
    }

    public e51(f55 f55Var, mf3 mf3Var, l55 l55Var, qaf qafVar) {
        this.a = (byte) 8;
        this.c = new w37(f55Var, mf3Var, l55Var, qafVar);
    }

    public e51(yv1 yv1Var, boolean z) {
        this.a = (byte) 16;
        this.c = yv1Var;
        this.b = z;
    }

    public e51(byte b) {
        this.a = b;
    }

    @Override
    public final void onRenderedFirstFrame(al alVar) {
        long j = alVar.e;
        PhotoViewer photoViewer = (PhotoViewer) this.c;
        if (j == photoViewer.h8) {
            photoViewer.g8 = j;
            photoViewer.h8 = -1L;
            photoViewer.o();
        }
        if (photoViewer.I2 != null) {
            ccf ccfVar = photoViewer.J2;
            if (ccfVar == null || !ccfVar.b0) {
                nm.i3(new lk8(this, (byte) 2), 64L);
            }
        }
    }
}
