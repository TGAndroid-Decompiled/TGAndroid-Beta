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
public final class ic7 implements Runnable {
    public final byte a;
    public final Object b;

    public ic7(Object obj, byte b) {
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
        a94 a94Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((nc7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 1:
                co7 co7Var = (co7) this.b;
                String str2 = co7Var.a2;
                if (str2 != null) {
                    if (co7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(co7Var.a).cancelRequest(co7Var.d2, true);
                        co7Var.d2 = -1;
                    }
                    Boolean bool = co7Var.i2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    t75 t75Var = new t75(co7Var, str2, (byte) 11);
                    int i5 = djc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = px2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        px2.r(i5).A(0L, false);
                    }
                    li7 s1 = li7.s1(i5);
                    String lowerCase = str2.toLowerCase();
                    String L3 = am.L3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !rjc.C(X1.id) && !rjc.D(X1))) {
                                String lowerCase2 = rjc.r(X1).toLowerCase();
                                String L32 = am.L3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !gp9.t(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || gp9.t("_", lowerCase, lowerCase3) || lowerCase3.startsWith(L3) || lowerCase3.contains(" ".concat(L3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || gp9.t("_", lowerCase, lowerCase4) || lowerCase4.startsWith(L3) || lowerCase4.contains(" ".concat(L3))) {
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
                    t75Var.a(arrayList);
                    return;
                }
                return;
            case 2:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.y().v0 != null) {
                    if (MediaController.y().v0.j0 == -9223372036854775807L) {
                        am.g3(this, 500L);
                        return;
                    }
                    RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                    editMetadata.putLong(9, MediaController.y().v0.j0 * 1000);
                    editMetadata.apply();
                    RemoteControlClient remoteControlClient = musicPlayerService.a;
                    if (!MediaController.y().H()) {
                        i3 = 3;
                    }
                    long max = Math.max(MediaController.y().v0.i0 * 1000, 100L);
                    if (!MediaController.y().H()) {
                        f2 = 1.0f;
                    }
                    remoteControlClient.setPlaybackState(i3, max, f2);
                    return;
                }
                return;
            case 3:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 4:
                p64 p64Var = ((fjb) this.b).j0;
                if (p64Var instanceof bub) {
                    ((bub) p64Var).getEditText();
                    return;
                }
                return;
            case 5:
                a58 a58Var = (a58) this.b;
                if (a58Var.n && a58Var.isAttachedToWindow()) {
                    a58Var.d();
                    a58Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                ((q68) this.b).d();
                return;
            case 7:
                zd8 zd8Var = (zd8) this.b;
                if (zd8Var.k1 && zd8Var.B0) {
                    ukb ukbVar = ((lkb) zd8Var.q1).d;
                    ukbVar.l1 = false;
                    ukbVar.U();
                    return;
                }
                return;
            case 8:
                yf8 yf8Var = (yf8) this.b;
                TextView textView = yf8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                yf8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(yf8Var.a, property, 1.0f));
                yf8Var.d.setDuration(250L);
                yf8Var.d.setInterpolator(new DecelerateInterpolator());
                yf8Var.d.addListener(new j48(this, (byte) 8));
                yf8Var.d.start();
                return;
            case 9:
                np8 np8Var = (np8) this.b;
                ic7 ic7Var = np8Var.z0;
                qp8 qp8Var = np8Var.c0;
                if (qp8Var != null) {
                    EditTextBoldCursor editField = qp8Var.getEditField();
                    if (!np8Var.V && editField != null && np8Var.U && !np8Var.Z && !am.D && !am.E && am.R1()) {
                        editField.requestFocus();
                        am.H3(editField);
                        am.r(ic7Var);
                        am.g3(ic7Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                is8 is8Var = (is8) this.b;
                ArrayList arrayList3 = is8Var.p3;
                if (is8Var.w3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((vt8) j10.g(1, arrayList3))) >= 0 && (m = is8Var.h3.m(S + 1)) != null) {
                        is8Var.m3 = false;
                        is8Var.G1(m, true);
                        is8Var.A0(0, m.getTop() - ((is8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), am.H);
                    }
                    is8Var.H1();
                    return;
                }
                return;
            case 11:
                g69 g69Var = (g69) this.b;
                g69Var.y = true;
                ValueAnimator valueAnimator = g69Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                g69Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                g69Var.z = ofFloat;
                ofFloat.addUpdateListener(g69Var.b0);
                g69Var.z.setInterpolator(new LinearInterpolator());
                g69Var.z.setDuration(150L);
                g69Var.z.start();
                return;
            case 12:
                i79 i79Var = (i79) this.b;
                CameraView cameraView = i79Var.b;
                if (i79Var.i0 && cameraView != null) {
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
                        Bitmap bitmap = ((i79) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((i79) this.b).l0.getHeight() != height) {
                            ((i79) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((i79) this.b).l0);
                            i79 i79Var2 = (i79) this.b;
                            it4 f5 = i79.f(i79Var2.l0, i79Var2.j0, i79Var2.k0, i79Var2.P);
                            if (f5 != null) {
                                am.f3(new iz8(this, f5, (byte) 13));
                                return;
                            }
                        } catch (Throwable th) {
                            lf4.g(th, true);
                        }
                    }
                    if (((i79) this.b).i0) {
                        ((i79) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ye9 ye9Var = (ye9) this.b;
                m54 m54Var = ye9Var.g2;
                int[] iArr = ye9Var.l2;
                hw1 hw1Var = (hw1) m54Var.d;
                iArr[0] = (int) hw1Var.R9;
                iArr[1] = hw1Var.eb;
                if (ye9Var.i2) {
                    M = -am.M(12.0f);
                    ye9Var.R0(0.0f, ye9Var.l2[0]);
                } else {
                    M = am.M(12.0f);
                    ye9Var.R0(0.0f, ye9Var.getMeasuredHeight() - ye9Var.l2[1]);
                }
                ((hw1) ye9Var.g2.d).A0.scrollBy(0, M);
                if (ye9Var.h2) {
                    am.f3(ye9Var.D2);
                    return;
                }
                return;
            case 14:
                fe9 fe9Var = (fe9) this.b;
                ic7 ic7Var2 = fe9Var.j0;
                if (fe9Var.n) {
                    am.r(ic7Var2);
                    am.g3(ic7Var2, 4000L);
                    return;
                }
                fe9Var.V = false;
                fe9Var.invalidate();
                return;
            case 15:
                dg9 dg9Var = (dg9) this.b;
                RecyclerView recyclerView = dg9Var.a;
                if (recyclerView != null) {
                    if (dg9Var.g) {
                        recyclerView.scrollBy(0, -dg9Var.i);
                        am.f3(this);
                        return;
                    } else if (dg9Var.h) {
                        recyclerView.scrollBy(0, dg9Var.i);
                        am.f3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                ((gh3) this.b).c();
                return;
            case 17:
                hi9 hi9Var = (hi9) this.b;
                if (hi9Var.f && !hi9Var.E.E) {
                    hi9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    hi9 hi9Var2 = (hi9) this.b;
                    GLES20.glViewport(0, 0, hi9Var2.n, hi9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    x48 x48Var = ((hi9) this.b).E.c;
                    if (x48Var.r != null) {
                        if (x48Var.D != null && x48Var.F != null && x48Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            jka jkaVar = (jka) x48Var.r.get("videoBlur");
                            if (jkaVar != null) {
                                GLES20.glUseProgram(jkaVar.a);
                                GLES20.glUniformMatrix4fv(jkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(x48Var.y));
                                GLES20.glUniform1f(jkaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(jkaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, x48Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(jkaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                hn0 hn0Var = x48Var.F.m;
                                if (hn0Var != null) {
                                    i2 = hn0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (x48Var.b != null && (x48Var.i instanceof a21)) {
                                    GLES20.glUniform1f(jkaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(jkaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, x48Var.g());
                                } else {
                                    GLES20.glUniform1f(jkaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) x48Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) x48Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (x48Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (x48Var.b != null) {
                            x48Var.n(x48Var.g(), x48Var.b, (1.0f - (x48Var.I * 0.5f)) - (x48Var.J * 0.5f));
                        } else if (x48Var.c != null) {
                            x48Var.o(x48Var.j(), x48Var.g(), x48Var.c, 1.0f);
                        } else {
                            int j = x48Var.j();
                            Map map = x48Var.r;
                            f = 0.5f;
                            if (x48Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            jka jkaVar2 = (jka) map.get(str);
                            if (j != 0 && jkaVar2 != null) {
                                GLES20.glUseProgram(jkaVar2.a);
                                GLES20.glUniformMatrix4fv(jkaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(x48Var.y));
                                GLES20.glUniform1f(jkaVar2.d("alpha"), 1.0f);
                                if (x48Var.G) {
                                    GLES20.glUniform1i(jkaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(jkaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(jkaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, x48Var.l.c());
                                } else {
                                    GLES20.glUniform1i(jkaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) x48Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) x48Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                rbf.a();
                            }
                            i = x48Var.q;
                            if (i != 0 && x48Var.d != null && x48Var.I > 0.0f) {
                                x48Var.o(i, x48Var.g(), x48Var.d, (x48Var.J * f) + (x48Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = x48Var.q;
                        if (i != 0) {
                            x48Var.o(i, x48Var.g(), x48Var.d, (x48Var.J * f) + (x48Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    hi9 hi9Var3 = (hi9) this.b;
                    hi9Var3.b.eglSwapBuffers(hi9Var3.c, hi9Var3.e);
                    ji9 ji9Var = ((hi9) this.b).E;
                    if (!ji9Var.s) {
                        ji9Var.s = true;
                        am.f3(new b59(this, (byte) 14));
                    }
                    if (!((hi9) this.b).h) {
                        ((hi9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((sm9) this.b).i();
                return;
            case 19:
                bs9 bs9Var = (bs9) this.b;
                OverScroller overScroller = bs9Var.p0;
                if (overScroller != null && bs9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = bs9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = bs9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != bs9Var.g0) {
                        bs9Var.g0 = i4;
                        bs9Var.Y.invalidate();
                    }
                    if (!bs9Var.p0.isFinished()) {
                        bs9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                es9 es9Var = (es9) this.b;
                OverScroller overScroller2 = es9Var.x0;
                if (overScroller2 != null && es9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = es9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = es9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != es9Var.e0) {
                        es9Var.e0 = i4;
                        es9Var.a0(es9Var.V, es9Var.W, es9Var.X);
                        es9Var.Y.invalidate();
                    }
                    if (!es9Var.x0.isFinished()) {
                        es9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                js9 js9Var = (js9) this.b;
                OverScroller overScroller3 = js9Var.B0;
                if (overScroller3 != null && js9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = js9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = js9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != js9Var.l0) {
                        js9Var.l0 = i4;
                        js9Var.a0(js9Var.V, js9Var.W, js9Var.X);
                        js9Var.Y.invalidate();
                    }
                    if (!js9Var.B0.isFinished()) {
                        js9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                ww9 ww9Var = (ww9) this.b;
                if (ww9Var.b0 == 5 && (a94Var = ww9Var.X) != null && ww9Var.A) {
                    long k = a94Var.k();
                    long j2 = ww9Var.L;
                    if (k < j2 || k >= ww9Var.M) {
                        ww9Var.X.k1(j2);
                    }
                    ww9Var.d.getClass();
                    ww9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 23:
                yy9 yy9Var = (yy9) this.b;
                bm8 bm8Var = yy9Var.e;
                if (bm8Var != null) {
                    if (!yy9Var.b.a(yy9Var.s)) {
                        wy9 wy9Var = yy9Var.h;
                        if (wy9Var == null) {
                            wy9Var = new wy9();
                            yy9Var.h = wy9Var;
                        }
                        VideoFrame videoFrame = wy9Var.b;
                        if (videoFrame != null) {
                            bm8Var.onFrame(videoFrame);
                        }
                    }
                    am.g3(this, 500L);
                    return;
                }
                return;
            case 24:
                xy9 xy9Var = (xy9) this.b;
                xy9Var.a();
                if (xy9Var.b) {
                    am.g3(this, 500L);
                    return;
                }
                return;
            case 25:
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
                        am.f3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    p2a p2aVar = scrollSlidingTextTabStrip.b;
                    if (p2aVar != null) {
                        p2aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                jaa jaaVar = (jaa) this.b;
                String str4 = jaaVar.e2;
                if (str4 != null) {
                    jaaVar.V0(jaaVar.i2, str4, false);
                    return;
                }
                return;
            case 27:
                sca scaVar = (sca) this.b;
                scaVar.a();
                RectF rectF = scaVar.r;
                scaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                am.g3(scaVar.E, 1000L);
                return;
            case 28:
                zma zmaVar = (zma) this.b;
                og0 og0Var = zmaVar.b;
                if (og0Var == null) {
                    og0Var = new og0(zmaVar, (byte) 4);
                    zmaVar.b = og0Var;
                }
                int i11 = zmaVar.c + 1;
                zmaVar.c = i11;
                og0Var.b = i11;
                zmaVar.postDelayed(og0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            default:
                yra yraVar = (yra) this.b;
                RectF rectF2 = yraVar.s;
                yraVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                am.g3(yraVar.G, 1000L);
                return;
        }
    }
}
