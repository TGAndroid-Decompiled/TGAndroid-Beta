package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.RemoteControlClient;
import android.opengl.GLES20;
import android.os.SystemClock;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.webrtc.VideoFrame;
public final class k97 implements Runnable {
    public final byte a;
    public final Object b;

    public k97(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        TLRPC.User X1;
        int S;
        View m;
        int M;
        float f;
        String str;
        int i;
        int i2;
        t84 t84Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ga7 ga7Var = (ga7) this.b;
                ValueAnimator valueAnimator = ga7Var.h;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    ga7Var.h.start();
                    return;
                }
                return;
            case 1:
                ((nb7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 2:
                cn7 cn7Var = (cn7) this.b;
                String str2 = cn7Var.a2;
                if (str2 != null) {
                    if (cn7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(cn7Var.a).cancelRequest(cn7Var.d2, true);
                        cn7Var.d2 = -1;
                    }
                    Boolean bool = cn7Var.i2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    d75 d75Var = new d75(cn7Var, str2, (byte) 9);
                    int i5 = nic.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = ix2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        ix2.r(i5).A(0L, false);
                    }
                    kh7 s1 = kh7.s1(i5);
                    String lowerCase = str2.toLowerCase();
                    String K3 = pl.K3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !bjc.C(X1.id) && !bjc.D(X1))) {
                                String lowerCase2 = bjc.r(X1).toLowerCase();
                                String K32 = pl.K3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !io9.s(" ", lowerCase, lowerCase2) && !K32.startsWith(K3) && !K32.contains(" ".concat(K3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || io9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(K3) || lowerCase3.contains(" ".concat(K3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || io9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(K3) || lowerCase4.contains(" ".concat(K3))) {
                                                arrayList.add(X1);
                                            }
                                        }
                                    }
                                } else {
                                    arrayList.add(X1);
                                }
                            }
                        }
                    }
                    d75Var.a(arrayList);
                    return;
                }
                return;
            case 3:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.z().v0 != null) {
                    if (MediaController.z().v0.j0 == -9223372036854775807L) {
                        pl.f3(this, 500L);
                        return;
                    }
                    RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                    editMetadata.putLong(9, MediaController.z().v0.j0 * 1000);
                    editMetadata.apply();
                    RemoteControlClient remoteControlClient = musicPlayerService.a;
                    if (!MediaController.z().G()) {
                        i3 = 3;
                    }
                    long max = Math.max(MediaController.z().v0.i0 * 1000, 100L);
                    if (!MediaController.z().G()) {
                        f2 = 1.0f;
                    }
                    remoteControlClient.setPlaybackState(i3, max, f2);
                    return;
                }
                return;
            case 4:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 5:
                j64 j64Var = ((fib) this.b).D0;
                if (j64Var instanceof dtb) {
                    ((dtb) j64Var).getEditText();
                    return;
                }
                return;
            case 6:
                x38 x38Var = (x38) this.b;
                if (x38Var.n && x38Var.isAttachedToWindow()) {
                    x38Var.d();
                    x38Var.postOnAnimation(this);
                    return;
                }
                return;
            case 7:
                ((n58) this.b).d();
                return;
            case 8:
                wc8 wc8Var = (wc8) this.b;
                if (wc8Var.E1 && wc8Var.V0) {
                    ujb ujbVar = ((ljb) wc8Var.K1).d;
                    ujbVar.l1 = false;
                    ujbVar.U();
                    return;
                }
                return;
            case 9:
                ve8 ve8Var = (ve8) this.b;
                TextView textView = ve8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                ve8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(ve8Var.a, property, 1.0f));
                ve8Var.d.setDuration(250L);
                ve8Var.d.setInterpolator(new DecelerateInterpolator());
                ve8Var.d.addListener(new e58(this, (byte) 6));
                ve8Var.d.start();
                return;
            case 10:
                jo8 jo8Var = (jo8) this.b;
                k97 k97Var = jo8Var.z0;
                mo8 mo8Var = jo8Var.c0;
                if (mo8Var != null) {
                    EditTextBoldCursor editField = mo8Var.getEditField();
                    if (!jo8Var.V && editField != null && jo8Var.U && !jo8Var.Z && !pl.D && !pl.E && pl.Q1()) {
                        editField.requestFocus();
                        pl.G3(editField);
                        pl.r(k97Var);
                        pl.f3(k97Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                gr8 gr8Var = (gr8) this.b;
                ArrayList arrayList3 = gr8Var.o3;
                if (gr8Var.v3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((ss8) a10.g(1, arrayList3))) >= 0 && (m = gr8Var.g3.m(S + 1)) != null) {
                        gr8Var.l3 = false;
                        gr8Var.F1(m, true);
                        gr8Var.A0(0, m.getTop() - ((gr8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), pl.H);
                    }
                    gr8Var.G1();
                    return;
                }
                return;
            case 12:
                z49 z49Var = (z49) this.b;
                z49Var.y = true;
                ValueAnimator valueAnimator2 = z49Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                z49Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                z49Var.z = ofFloat;
                ofFloat.addUpdateListener(z49Var.b0);
                z49Var.z.setInterpolator(new LinearInterpolator());
                z49Var.z.setDuration(150L);
                z49Var.z.start();
                return;
            case 13:
                d69 d69Var = (d69) this.b;
                CameraView cameraView = d69Var.b;
                if (d69Var.i0 && cameraView != null) {
                    TextureView textureView = cameraView.getTextureView();
                    int width = textureView.getWidth();
                    int height = textureView.getHeight();
                    if (width > 0 && height > 0) {
                        if (width > 720 || height > 720) {
                            float f3 = width;
                            float f4 = height;
                            float min = Math.min(720.0f / f3, 720.0f / f4);
                            width = Math.max(1, (int) (f3 * min));
                            height = Math.max(1, (int) (f4 * min));
                        }
                        Bitmap bitmap = ((d69) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((d69) this.b).l0.getHeight() != height) {
                            ((d69) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((d69) this.b).l0);
                            d69 d69Var2 = (d69) this.b;
                            nm4 f5 = d69.f(d69Var2.l0, d69Var2.j0, d69Var2.k0, d69Var2.P);
                            if (f5 != null) {
                                pl.e3(new qy8(this, f5, (byte) 10));
                                return;
                            }
                        } catch (Throwable th) {
                            ef4.g(th, true);
                        }
                    }
                    if (((d69) this.b).i0) {
                        ((d69) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                td9 td9Var = (td9) this.b;
                g54 g54Var = td9Var.g2;
                int[] iArr = td9Var.l2;
                bw1 bw1Var = (bw1) g54Var.d;
                iArr[0] = (int) bw1Var.R9;
                iArr[1] = bw1Var.ab;
                if (td9Var.i2) {
                    M = -pl.M(12.0f);
                    td9Var.Q0(0.0f, td9Var.l2[0]);
                } else {
                    M = pl.M(12.0f);
                    td9Var.Q0(0.0f, td9Var.getMeasuredHeight() - td9Var.l2[1]);
                }
                ((bw1) td9Var.g2.d).A0.scrollBy(0, M);
                if (td9Var.h2) {
                    pl.e3(td9Var.D2);
                    return;
                }
                return;
            case 15:
                ad9 ad9Var = (ad9) this.b;
                k97 k97Var2 = ad9Var.j0;
                if (ad9Var.n) {
                    pl.r(k97Var2);
                    pl.f3(k97Var2, 4000L);
                    return;
                }
                ad9Var.V = false;
                ad9Var.invalidate();
                return;
            case 16:
                ye9 ye9Var = (ye9) this.b;
                RecyclerView recyclerView = ye9Var.a;
                if (recyclerView != null) {
                    if (ye9Var.g) {
                        recyclerView.scrollBy(0, -ye9Var.i);
                        pl.e3(this);
                        return;
                    } else if (ye9Var.h) {
                        recyclerView.scrollBy(0, ye9Var.i);
                        pl.e3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 17:
                ((wg3) this.b).c();
                return;
            case 18:
                ch9 ch9Var = (ch9) this.b;
                if (ch9Var.f && !ch9Var.E.E) {
                    ch9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    ch9 ch9Var2 = (ch9) this.b;
                    GLES20.glViewport(0, 0, ch9Var2.n, ch9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    u38 u38Var = ((ch9) this.b).E.c;
                    if (u38Var.r != null) {
                        if (u38Var.D != null && u38Var.F != null && u38Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            jja jjaVar = (jja) u38Var.r.get("videoBlur");
                            if (jjaVar != null) {
                                GLES20.glUseProgram(jjaVar.a);
                                GLES20.glUniformMatrix4fv(jjaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(u38Var.y));
                                GLES20.glUniform1f(jjaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(jjaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, u38Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(jjaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                wm0 wm0Var = u38Var.F.m;
                                if (wm0Var != null) {
                                    i2 = wm0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (u38Var.b != null && (u38Var.i instanceof q11)) {
                                    GLES20.glUniform1f(jjaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(jjaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, u38Var.g());
                                } else {
                                    GLES20.glUniform1f(jjaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) u38Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) u38Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (u38Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (u38Var.b != null) {
                            u38Var.n(u38Var.g(), u38Var.b, (1.0f - (u38Var.I * 0.5f)) - (u38Var.J * 0.5f));
                        } else if (u38Var.c != null) {
                            u38Var.o(u38Var.j(), u38Var.g(), u38Var.c, 1.0f);
                        } else {
                            int j = u38Var.j();
                            Map map = u38Var.r;
                            f = 0.5f;
                            if (u38Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            jja jjaVar2 = (jja) map.get(str);
                            if (j != 0 && jjaVar2 != null) {
                                GLES20.glUseProgram(jjaVar2.a);
                                GLES20.glUniformMatrix4fv(jjaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(u38Var.y));
                                GLES20.glUniform1f(jjaVar2.d("alpha"), 1.0f);
                                if (u38Var.G) {
                                    GLES20.glUniform1i(jjaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(jjaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(jjaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, u38Var.l.c());
                                } else {
                                    GLES20.glUniform1i(jjaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) u38Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) u38Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                yaf.a();
                            }
                            i = u38Var.q;
                            if (i != 0 && u38Var.d != null && u38Var.I > 0.0f) {
                                u38Var.o(i, u38Var.g(), u38Var.d, (u38Var.J * f) + (u38Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = u38Var.q;
                        if (i != 0) {
                            u38Var.o(i, u38Var.g(), u38Var.d, (u38Var.J * f) + (u38Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    ch9 ch9Var3 = (ch9) this.b;
                    ch9Var3.b.eglSwapBuffers(ch9Var3.c, ch9Var3.e);
                    eh9 eh9Var = ((ch9) this.b).E;
                    if (!eh9Var.s) {
                        eh9Var.s = true;
                        pl.e3(new l79(this, (byte) 11));
                    }
                    if (!((ch9) this.b).h) {
                        ((ch9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((wl9) this.b).h();
                return;
            case 20:
                cr9 cr9Var = (cr9) this.b;
                OverScroller overScroller = cr9Var.p0;
                if (overScroller != null && cr9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = cr9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = cr9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != cr9Var.g0) {
                        cr9Var.g0 = i4;
                        cr9Var.Y.invalidate();
                    }
                    if (!cr9Var.p0.isFinished()) {
                        cr9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                fr9 fr9Var = (fr9) this.b;
                OverScroller overScroller2 = fr9Var.x0;
                if (overScroller2 != null && fr9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = fr9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = fr9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != fr9Var.e0) {
                        fr9Var.e0 = i4;
                        fr9Var.a0(fr9Var.V, fr9Var.W, fr9Var.X);
                        fr9Var.Y.invalidate();
                    }
                    if (!fr9Var.x0.isFinished()) {
                        fr9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                kr9 kr9Var = (kr9) this.b;
                OverScroller overScroller3 = kr9Var.B0;
                if (overScroller3 != null && kr9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = kr9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = kr9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != kr9Var.l0) {
                        kr9Var.l0 = i4;
                        kr9Var.a0(kr9Var.V, kr9Var.W, kr9Var.X);
                        kr9Var.Y.invalidate();
                    }
                    if (!kr9Var.B0.isFinished()) {
                        kr9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                yv9 yv9Var = (yv9) this.b;
                if (yv9Var.b0 == 5 && (t84Var = yv9Var.X) != null && yv9Var.A) {
                    long k = t84Var.k();
                    long j2 = yv9Var.L;
                    if (k < j2 || k >= yv9Var.M) {
                        yv9Var.X.k1(j2);
                    }
                    yv9Var.d.getClass();
                    yv9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 24:
                by9 by9Var = (by9) this.b;
                xk8 xk8Var = by9Var.e;
                if (xk8Var != null) {
                    if (!by9Var.b.a(by9Var.s)) {
                        zx9 zx9Var = by9Var.h;
                        if (zx9Var == null) {
                            zx9Var = new zx9();
                            by9Var.h = zx9Var;
                        }
                        VideoFrame videoFrame = zx9Var.b;
                        if (videoFrame != null) {
                            xk8Var.onFrame(videoFrame);
                        }
                    }
                    pl.f3(this, 500L);
                    return;
                }
                return;
            case 25:
                ay9 ay9Var = (ay9) this.b;
                ay9Var.a();
                if (ay9Var.b) {
                    pl.f3(this, 500L);
                    return;
                }
                return;
            case 26:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                if (scrollSlidingTextTabStrip.I) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f6 = (((float) elapsedRealtime) / scrollSlidingTextTabStrip.c0) + scrollSlidingTextTabStrip.T;
                    scrollSlidingTextTabStrip.T = f6;
                    scrollSlidingTextTabStrip.setAnimationIdicatorProgress(scrollSlidingTextTabStrip.O.getInterpolation(f6));
                    float f7 = scrollSlidingTextTabStrip.T;
                    if (f7 > 1.0f) {
                        scrollSlidingTextTabStrip.T = 1.0f;
                        f7 = 1.0f;
                    }
                    if (f7 < 1.0f) {
                        pl.e3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    s1a s1aVar = scrollSlidingTextTabStrip.b;
                    if (s1aVar != null) {
                        s1aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                l9a l9aVar = (l9a) this.b;
                String str4 = l9aVar.e2;
                if (str4 != null) {
                    l9aVar.V0(l9aVar.i2, str4, false);
                    return;
                }
                return;
            case 28:
                uba ubaVar = (uba) this.b;
                ubaVar.a();
                RectF rectF = ubaVar.r;
                ubaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                pl.f3(ubaVar.E, 1000L);
                return;
            default:
                yla ylaVar = (yla) this.b;
                eg0 eg0Var = ylaVar.b;
                if (eg0Var == null) {
                    eg0Var = new eg0(ylaVar, (byte) 4);
                    ylaVar.b = eg0Var;
                }
                int i11 = ylaVar.c + 1;
                ylaVar.c = i11;
                eg0Var.b = i11;
                ylaVar.postDelayed(eg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
        }
    }
}
