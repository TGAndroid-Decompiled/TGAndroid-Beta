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
public final class f87 implements Runnable {
    public final byte a;
    public final Object b;

    public f87(Object obj, byte b) {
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
        y74 y74Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                b97 b97Var = (b97) this.b;
                ValueAnimator valueAnimator = b97Var.h;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    b97Var.h.start();
                    return;
                }
                return;
            case 1:
                ((ia7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 2:
                am7 am7Var = (am7) this.b;
                String str2 = am7Var.a2;
                if (str2 != null) {
                    if (am7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(am7Var.a).cancelRequest(am7Var.d2, true);
                        am7Var.d2 = -1;
                    }
                    Boolean bool = am7Var.i2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    z55 z55Var = new z55(am7Var, str2, (byte) 9);
                    int i5 = yfc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = pw2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        pw2.r(i5).A(0L, false);
                    }
                    fg7 s1 = fg7.s1(i5);
                    String lowerCase = str2.toLowerCase();
                    String J3 = gl.J3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !lgc.C(X1.id) && !lgc.D(X1))) {
                                String lowerCase2 = lgc.r(X1).toLowerCase();
                                String J32 = gl.J3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !jm9.s(" ", lowerCase, lowerCase2) && !J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || jm9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(J3) || lowerCase3.contains(" ".concat(J3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || jm9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(J3) || lowerCase4.contains(" ".concat(J3))) {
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
                    z55Var.a(arrayList);
                    return;
                }
                return;
            case 3:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.z().v0 != null) {
                    if (MediaController.z().v0.j0 == -9223372036854775807L) {
                        gl.e3(this, 500L);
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
                o54 o54Var = ((vfb) this.b).z0;
                if (o54Var instanceof sqb) {
                    ((sqb) o54Var).getEditText();
                    return;
                }
                return;
            case 6:
                v18 v18Var = (v18) this.b;
                if (v18Var.n && v18Var.isAttachedToWindow()) {
                    v18Var.d();
                    v18Var.postOnAnimation(this);
                    return;
                }
                return;
            case 7:
                ((l38) this.b).d();
                return;
            case 8:
                ua8 ua8Var = (ua8) this.b;
                if (ua8Var.A1 && ua8Var.R0) {
                    khb khbVar = ((bhb) ua8Var.G1).d;
                    khbVar.l1 = false;
                    khbVar.U();
                    return;
                }
                return;
            case 9:
                tc8 tc8Var = (tc8) this.b;
                TextView textView = tc8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                tc8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(tc8Var.a, property, 1.0f));
                tc8Var.d.setDuration(250L);
                tc8Var.d.setInterpolator(new DecelerateInterpolator());
                tc8Var.d.addListener(new qa8(this, (byte) 2));
                tc8Var.d.start();
                return;
            case 10:
                im8 im8Var = (im8) this.b;
                f87 f87Var = im8Var.z0;
                lm8 lm8Var = im8Var.c0;
                if (lm8Var != null) {
                    EditTextBoldCursor editField = lm8Var.getEditField();
                    if (!im8Var.V && editField != null && im8Var.U && !im8Var.Z && !gl.D && !gl.E && gl.P1()) {
                        editField.requestFocus();
                        gl.F3(editField);
                        gl.r(f87Var);
                        gl.e3(f87Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ep8 ep8Var = (ep8) this.b;
                ArrayList arrayList3 = ep8Var.o3;
                if (ep8Var.v3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((qq8) m00.g(1, arrayList3))) >= 0 && (m = ep8Var.g3.m(S + 1)) != null) {
                        ep8Var.l3 = false;
                        ep8Var.F1(m, true);
                        ep8Var.A0(0, m.getTop() - ((ep8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), gl.H);
                    }
                    ep8Var.G1();
                    return;
                }
                return;
            case 12:
                v29 v29Var = (v29) this.b;
                v29Var.y = true;
                ValueAnimator valueAnimator2 = v29Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                v29Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                v29Var.z = ofFloat;
                ofFloat.addUpdateListener(v29Var.b0);
                v29Var.z.setInterpolator(new LinearInterpolator());
                v29Var.z.setDuration(150L);
                v29Var.z.start();
                return;
            case 13:
                x39 x39Var = (x39) this.b;
                CameraView cameraView = x39Var.b;
                if (x39Var.i0 && cameraView != null) {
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
                        Bitmap bitmap = ((x39) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((x39) this.b).l0.getHeight() != height) {
                            ((x39) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((x39) this.b).l0);
                            x39 x39Var2 = (x39) this.b;
                            jl4 f5 = x39.f(x39Var2.l0, x39Var2.j0, x39Var2.k0, x39Var2.P);
                            if (f5 != null) {
                                gl.d3(new fs8(this, f5, (byte) 29));
                                return;
                            }
                        } catch (Throwable th) {
                            zd4.g(th, true);
                        }
                    }
                    if (((x39) this.b).i0) {
                        ((x39) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                qb9 qb9Var = (qb9) this.b;
                k44 k44Var = qb9Var.g2;
                int[] iArr = qb9Var.l2;
                ov1 ov1Var = (ov1) k44Var.d;
                iArr[0] = (int) ov1Var.R9;
                iArr[1] = ov1Var.ab;
                if (qb9Var.i2) {
                    M = -gl.M(12.0f);
                    qb9Var.Q0(0.0f, qb9Var.l2[0]);
                } else {
                    M = gl.M(12.0f);
                    qb9Var.Q0(0.0f, qb9Var.getMeasuredHeight() - qb9Var.l2[1]);
                }
                ((ov1) qb9Var.g2.d).A0.scrollBy(0, M);
                if (qb9Var.h2) {
                    gl.d3(qb9Var.D2);
                    return;
                }
                return;
            case 15:
                xa9 xa9Var = (xa9) this.b;
                f87 f87Var2 = xa9Var.j0;
                if (xa9Var.n) {
                    gl.r(f87Var2);
                    gl.e3(f87Var2, 4000L);
                    return;
                }
                xa9Var.V = false;
                xa9Var.invalidate();
                return;
            case 16:
                zc9 zc9Var = (zc9) this.b;
                RecyclerView recyclerView = zc9Var.a;
                if (recyclerView != null) {
                    if (zc9Var.g) {
                        recyclerView.scrollBy(0, -zc9Var.i);
                        gl.d3(this);
                        return;
                    } else if (zc9Var.h) {
                        recyclerView.scrollBy(0, zc9Var.i);
                        gl.d3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 17:
                ((dg3) this.b).c();
                return;
            case 18:
                df9 df9Var = (df9) this.b;
                if (df9Var.f && !df9Var.E.E) {
                    df9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    df9 df9Var2 = (df9) this.b;
                    GLES20.glViewport(0, 0, df9Var2.n, df9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    s18 s18Var = ((df9) this.b).E.c;
                    if (s18Var.r != null) {
                        if (s18Var.D != null && s18Var.F != null && s18Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            jha jhaVar = (jha) s18Var.r.get("videoBlur");
                            if (jhaVar != null) {
                                GLES20.glUseProgram(jhaVar.a);
                                GLES20.glUniformMatrix4fv(jhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(s18Var.y));
                                GLES20.glUniform1f(jhaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(jhaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, s18Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(jhaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                jm0 jm0Var = s18Var.F.m;
                                if (jm0Var != null) {
                                    i2 = jm0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (s18Var.b != null && (s18Var.i instanceof d11)) {
                                    GLES20.glUniform1f(jhaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(jhaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, s18Var.g());
                                } else {
                                    GLES20.glUniform1f(jhaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) s18Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) s18Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (s18Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (s18Var.b != null) {
                            s18Var.n(s18Var.g(), s18Var.b, (1.0f - (s18Var.I * 0.5f)) - (s18Var.J * 0.5f));
                        } else if (s18Var.c != null) {
                            s18Var.o(s18Var.j(), s18Var.g(), s18Var.c, 1.0f);
                        } else {
                            int j = s18Var.j();
                            Map map = s18Var.r;
                            f = 0.5f;
                            if (s18Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            jha jhaVar2 = (jha) map.get(str);
                            if (j != 0 && jhaVar2 != null) {
                                GLES20.glUseProgram(jhaVar2.a);
                                GLES20.glUniformMatrix4fv(jhaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(s18Var.y));
                                GLES20.glUniform1f(jhaVar2.d("alpha"), 1.0f);
                                if (s18Var.G) {
                                    GLES20.glUniform1i(jhaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(jhaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(jhaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, s18Var.l.c());
                                } else {
                                    GLES20.glUniform1i(jhaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) s18Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) s18Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                c8f.a();
                            }
                            i = s18Var.q;
                            if (i != 0 && s18Var.d != null && s18Var.I > 0.0f) {
                                s18Var.o(i, s18Var.g(), s18Var.d, (s18Var.J * f) + (s18Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = s18Var.q;
                        if (i != 0) {
                            s18Var.o(i, s18Var.g(), s18Var.d, (s18Var.J * f) + (s18Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    df9 df9Var3 = (df9) this.b;
                    df9Var3.b.eglSwapBuffers(df9Var3.c, df9Var3.e);
                    ff9 ff9Var = ((df9) this.b).E;
                    if (!ff9Var.s) {
                        ff9Var.s = true;
                        gl.d3(new r89(this, (byte) 7));
                    }
                    if (!((df9) this.b).h) {
                        ((df9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((wj9) this.b).i();
                return;
            case 20:
                dp9 dp9Var = (dp9) this.b;
                OverScroller overScroller = dp9Var.p0;
                if (overScroller != null && dp9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = dp9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = dp9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != dp9Var.g0) {
                        dp9Var.g0 = i4;
                        dp9Var.Y.invalidate();
                    }
                    if (!dp9Var.p0.isFinished()) {
                        dp9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                gp9 gp9Var = (gp9) this.b;
                OverScroller overScroller2 = gp9Var.x0;
                if (overScroller2 != null && gp9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = gp9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = gp9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != gp9Var.e0) {
                        gp9Var.e0 = i4;
                        gp9Var.a0(gp9Var.V, gp9Var.W, gp9Var.X);
                        gp9Var.Y.invalidate();
                    }
                    if (!gp9Var.x0.isFinished()) {
                        gp9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                lp9 lp9Var = (lp9) this.b;
                OverScroller overScroller3 = lp9Var.B0;
                if (overScroller3 != null && lp9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = lp9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = lp9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != lp9Var.l0) {
                        lp9Var.l0 = i4;
                        lp9Var.a0(lp9Var.V, lp9Var.W, lp9Var.X);
                        lp9Var.Y.invalidate();
                    }
                    if (!lp9Var.B0.isFinished()) {
                        lp9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                zt9 zt9Var = (zt9) this.b;
                if (zt9Var.b0 == 5 && (y74Var = zt9Var.X) != null && zt9Var.A) {
                    long k = y74Var.k();
                    long j2 = zt9Var.L;
                    if (k < j2 || k >= zt9Var.M) {
                        zt9Var.X.k1(j2);
                    }
                    zt9Var.d.getClass();
                    zt9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 24:
                zv9 zv9Var = (zv9) this.b;
                vi8 vi8Var = zv9Var.e;
                if (vi8Var != null) {
                    if (!zv9Var.b.a(zv9Var.s)) {
                        xv9 xv9Var = zv9Var.h;
                        if (xv9Var == null) {
                            xv9Var = new xv9();
                            zv9Var.h = xv9Var;
                        }
                        VideoFrame videoFrame = xv9Var.b;
                        if (videoFrame != null) {
                            vi8Var.onFrame(videoFrame);
                        }
                    }
                    gl.e3(this, 500L);
                    return;
                }
                return;
            case 25:
                yv9 yv9Var = (yv9) this.b;
                yv9Var.a();
                if (yv9Var.b) {
                    gl.e3(this, 500L);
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
                        gl.d3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    rz9 rz9Var = scrollSlidingTextTabStrip.b;
                    if (rz9Var != null) {
                        rz9Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                l7a l7aVar = (l7a) this.b;
                String str4 = l7aVar.e2;
                if (str4 != null) {
                    l7aVar.V0(l7aVar.i2, str4, false);
                    return;
                }
                return;
            case 28:
                t9a t9aVar = (t9a) this.b;
                t9aVar.a();
                RectF rectF = t9aVar.r;
                t9aVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                gl.e3(t9aVar.E, 1000L);
                return;
            default:
                xja xjaVar = (xja) this.b;
                qf0 qf0Var = xjaVar.b;
                if (qf0Var == null) {
                    qf0Var = new qf0(xjaVar, (byte) 4);
                    xjaVar.b = qf0Var;
                }
                int i11 = xjaVar.c + 1;
                xjaVar.c = i11;
                qf0Var.b = i11;
                xjaVar.postDelayed(qf0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
        }
    }
}
