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
public final class va7 implements Runnable {
    public final byte a;
    public final Object b;

    public va7(Object obj, byte b) {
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
        b94 b94Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                rb7 rb7Var = (rb7) this.b;
                ValueAnimator valueAnimator = rb7Var.h;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    rb7Var.h.start();
                    return;
                }
                return;
            case 1:
                ((zc7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 2:
                po7 po7Var = (po7) this.b;
                String str2 = po7Var.a2;
                if (str2 != null) {
                    if (po7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(po7Var.a).cancelRequest(po7Var.d2, true);
                        po7Var.d2 = -1;
                    }
                    Boolean bool = po7Var.i2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    u75 u75Var = new u75(po7Var, str2, (byte) 10);
                    int i5 = njc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = sx2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        sx2.r(i5).A(0L, false);
                    }
                    xi7 s1 = xi7.s1(i5);
                    String lowerCase = str2.toLowerCase();
                    String L3 = bm.L3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !bkc.C(X1.id) && !bkc.D(X1))) {
                                String lowerCase2 = bkc.r(X1).toLowerCase();
                                String L32 = bm.L3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !op9.t(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || op9.t("_", lowerCase, lowerCase3) || lowerCase3.startsWith(L3) || lowerCase3.contains(" ".concat(L3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || op9.t("_", lowerCase, lowerCase4) || lowerCase4.startsWith(L3) || lowerCase4.contains(" ".concat(L3))) {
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
                    u75Var.a(arrayList);
                    return;
                }
                return;
            case 3:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.z().v0 != null) {
                    if (MediaController.z().v0.j0 == -9223372036854775807L) {
                        bm.g3(this, 500L);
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
                r64 r64Var = ((kjb) this.b).j0;
                if (r64Var instanceof gub) {
                    ((gub) r64Var).getEditText();
                    return;
                }
                return;
            case 6:
                l58 l58Var = (l58) this.b;
                if (l58Var.n && l58Var.isAttachedToWindow()) {
                    l58Var.d();
                    l58Var.postOnAnimation(this);
                    return;
                }
                return;
            case 7:
                ((b78) this.b).d();
                return;
            case 8:
                ie8 ie8Var = (ie8) this.b;
                if (ie8Var.k1 && ie8Var.B0) {
                    zkb zkbVar = ((qkb) ie8Var.q1).d;
                    zkbVar.l1 = false;
                    zkbVar.U();
                    return;
                }
                return;
            case 9:
                hg8 hg8Var = (hg8) this.b;
                TextView textView = hg8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                hg8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(hg8Var.a, property, 1.0f));
                hg8Var.d.setDuration(250L);
                hg8Var.d.setInterpolator(new DecelerateInterpolator());
                hg8Var.d.addListener(new v48(this, (byte) 8));
                hg8Var.d.start();
                return;
            case 10:
                xp8 xp8Var = (xp8) this.b;
                va7 va7Var = xp8Var.z0;
                aq8 aq8Var = xp8Var.c0;
                if (aq8Var != null) {
                    EditTextBoldCursor editField = aq8Var.getEditField();
                    if (!xp8Var.V && editField != null && xp8Var.U && !xp8Var.Z && !bm.D && !bm.E && bm.R1()) {
                        editField.requestFocus();
                        bm.H3(editField);
                        bm.r(va7Var);
                        bm.g3(va7Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ss8 ss8Var = (ss8) this.b;
                ArrayList arrayList3 = ss8Var.p3;
                if (ss8Var.w3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((fu8) k10.g(1, arrayList3))) >= 0 && (m = ss8Var.h3.m(S + 1)) != null) {
                        ss8Var.m3 = false;
                        ss8Var.G1(m, true);
                        ss8Var.A0(0, m.getTop() - ((ss8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), bm.H);
                    }
                    ss8Var.H1();
                    return;
                }
                return;
            case 12:
                q69 q69Var = (q69) this.b;
                q69Var.y = true;
                ValueAnimator valueAnimator2 = q69Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                q69Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                q69Var.z = ofFloat;
                ofFloat.addUpdateListener(q69Var.b0);
                q69Var.z.setInterpolator(new LinearInterpolator());
                q69Var.z.setDuration(150L);
                q69Var.z.start();
                return;
            case 13:
                s79 s79Var = (s79) this.b;
                CameraView cameraView = s79Var.b;
                if (s79Var.i0 && cameraView != null) {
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
                        Bitmap bitmap = ((s79) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((s79) this.b).l0.getHeight() != height) {
                            ((s79) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((s79) this.b).l0);
                            s79 s79Var2 = (s79) this.b;
                            kt4 f5 = s79.f(s79Var2.l0, s79Var2.j0, s79Var2.k0, s79Var2.P);
                            if (f5 != null) {
                                bm.f3(new rz8(this, f5, (byte) 13));
                                return;
                            }
                        } catch (Throwable th) {
                            mf4.g(th, true);
                        }
                    }
                    if (((s79) this.b).i0) {
                        ((s79) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                hf9 hf9Var = (hf9) this.b;
                o54 o54Var = hf9Var.g2;
                int[] iArr = hf9Var.l2;
                kw1 kw1Var = (kw1) o54Var.d;
                iArr[0] = (int) kw1Var.R9;
                iArr[1] = kw1Var.ab;
                if (hf9Var.i2) {
                    M = -bm.M(12.0f);
                    hf9Var.R0(0.0f, hf9Var.l2[0]);
                } else {
                    M = bm.M(12.0f);
                    hf9Var.R0(0.0f, hf9Var.getMeasuredHeight() - hf9Var.l2[1]);
                }
                ((kw1) hf9Var.g2.d).A0.scrollBy(0, M);
                if (hf9Var.h2) {
                    bm.f3(hf9Var.D2);
                    return;
                }
                return;
            case 15:
                oe9 oe9Var = (oe9) this.b;
                va7 va7Var2 = oe9Var.j0;
                if (oe9Var.n) {
                    bm.r(va7Var2);
                    bm.g3(va7Var2, 4000L);
                    return;
                }
                oe9Var.V = false;
                oe9Var.invalidate();
                return;
            case 16:
                mg9 mg9Var = (mg9) this.b;
                RecyclerView recyclerView = mg9Var.a;
                if (recyclerView != null) {
                    if (mg9Var.g) {
                        recyclerView.scrollBy(0, -mg9Var.i);
                        bm.f3(this);
                        return;
                    } else if (mg9Var.h) {
                        recyclerView.scrollBy(0, mg9Var.i);
                        bm.f3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 17:
                ((hh3) this.b).c();
                return;
            case 18:
                qi9 qi9Var = (qi9) this.b;
                if (qi9Var.f && !qi9Var.E.E) {
                    qi9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    qi9 qi9Var2 = (qi9) this.b;
                    GLES20.glViewport(0, 0, qi9Var2.n, qi9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    i58 i58Var = ((qi9) this.b).E.c;
                    if (i58Var.r != null) {
                        if (i58Var.D != null && i58Var.F != null && i58Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            pka pkaVar = (pka) i58Var.r.get("videoBlur");
                            if (pkaVar != null) {
                                GLES20.glUseProgram(pkaVar.a);
                                GLES20.glUniformMatrix4fv(pkaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(i58Var.y));
                                GLES20.glUniform1f(pkaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(pkaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, i58Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(pkaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                gn0 gn0Var = i58Var.F.m;
                                if (gn0Var != null) {
                                    i2 = gn0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (i58Var.b != null && (i58Var.i instanceof a21)) {
                                    GLES20.glUniform1f(pkaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(pkaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, i58Var.g());
                                } else {
                                    GLES20.glUniform1f(pkaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) i58Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) i58Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (i58Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (i58Var.b != null) {
                            i58Var.n(i58Var.g(), i58Var.b, (1.0f - (i58Var.I * 0.5f)) - (i58Var.J * 0.5f));
                        } else if (i58Var.c != null) {
                            i58Var.o(i58Var.j(), i58Var.g(), i58Var.c, 1.0f);
                        } else {
                            int j = i58Var.j();
                            Map map = i58Var.r;
                            f = 0.5f;
                            if (i58Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            pka pkaVar2 = (pka) map.get(str);
                            if (j != 0 && pkaVar2 != null) {
                                GLES20.glUseProgram(pkaVar2.a);
                                GLES20.glUniformMatrix4fv(pkaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(i58Var.y));
                                GLES20.glUniform1f(pkaVar2.d("alpha"), 1.0f);
                                if (i58Var.G) {
                                    GLES20.glUniform1i(pkaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(pkaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(pkaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, i58Var.l.c());
                                } else {
                                    GLES20.glUniform1i(pkaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) i58Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) i58Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                zbf.a();
                            }
                            i = i58Var.q;
                            if (i != 0 && i58Var.d != null && i58Var.I > 0.0f) {
                                i58Var.o(i, i58Var.g(), i58Var.d, (i58Var.J * f) + (i58Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = i58Var.q;
                        if (i != 0) {
                            i58Var.o(i, i58Var.g(), i58Var.d, (i58Var.J * f) + (i58Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    qi9 qi9Var3 = (qi9) this.b;
                    qi9Var3.b.eglSwapBuffers(qi9Var3.c, qi9Var3.e);
                    si9 si9Var = ((qi9) this.b).E;
                    if (!si9Var.s) {
                        si9Var.s = true;
                        bm.f3(new o39(this, (byte) 16));
                    }
                    if (!((qi9) this.b).h) {
                        ((qi9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((bn9) this.b).i();
                return;
            case 20:
                is9 is9Var = (is9) this.b;
                OverScroller overScroller = is9Var.p0;
                if (overScroller != null && is9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = is9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = is9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != is9Var.g0) {
                        is9Var.g0 = i4;
                        is9Var.Y.invalidate();
                    }
                    if (!is9Var.p0.isFinished()) {
                        is9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ls9 ls9Var = (ls9) this.b;
                OverScroller overScroller2 = ls9Var.x0;
                if (overScroller2 != null && ls9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = ls9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = ls9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != ls9Var.e0) {
                        ls9Var.e0 = i4;
                        ls9Var.a0(ls9Var.V, ls9Var.W, ls9Var.X);
                        ls9Var.Y.invalidate();
                    }
                    if (!ls9Var.x0.isFinished()) {
                        ls9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                qs9 qs9Var = (qs9) this.b;
                OverScroller overScroller3 = qs9Var.B0;
                if (overScroller3 != null && qs9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = qs9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = qs9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != qs9Var.l0) {
                        qs9Var.l0 = i4;
                        qs9Var.a0(qs9Var.V, qs9Var.W, qs9Var.X);
                        qs9Var.Y.invalidate();
                    }
                    if (!qs9Var.B0.isFinished()) {
                        qs9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                fx9 fx9Var = (fx9) this.b;
                if (fx9Var.b0 == 5 && (b94Var = fx9Var.X) != null && fx9Var.A) {
                    long k = b94Var.k();
                    long j2 = fx9Var.L;
                    if (k < j2 || k >= fx9Var.M) {
                        fx9Var.X.k1(j2);
                    }
                    fx9Var.d.getClass();
                    fx9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 24:
                hz9 hz9Var = (hz9) this.b;
                lm8 lm8Var = hz9Var.e;
                if (lm8Var != null) {
                    if (!hz9Var.b.a(hz9Var.s)) {
                        fz9 fz9Var = hz9Var.h;
                        if (fz9Var == null) {
                            fz9Var = new fz9();
                            hz9Var.h = fz9Var;
                        }
                        VideoFrame videoFrame = fz9Var.b;
                        if (videoFrame != null) {
                            lm8Var.onFrame(videoFrame);
                        }
                    }
                    bm.g3(this, 500L);
                    return;
                }
                return;
            case 25:
                gz9 gz9Var = (gz9) this.b;
                gz9Var.a();
                if (gz9Var.b) {
                    bm.g3(this, 500L);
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
                        bm.f3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    y2a y2aVar = scrollSlidingTextTabStrip.b;
                    if (y2aVar != null) {
                        y2aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                raa raaVar = (raa) this.b;
                String str4 = raaVar.e2;
                if (str4 != null) {
                    raaVar.V0(raaVar.i2, str4, false);
                    return;
                }
                return;
            case 28:
                zca zcaVar = (zca) this.b;
                zcaVar.a();
                RectF rectF = zcaVar.r;
                zcaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                bm.g3(zcaVar.E, 1000L);
                return;
            default:
                gna gnaVar = (gna) this.b;
                og0 og0Var = gnaVar.b;
                if (og0Var == null) {
                    og0Var = new og0(gnaVar, (byte) 4);
                    gnaVar.b = og0Var;
                }
                int i11 = gnaVar.c + 1;
                gnaVar.c = i11;
                og0Var.b = i11;
                gnaVar.postDelayed(og0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
        }
    }
}
