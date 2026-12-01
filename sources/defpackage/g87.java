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
public final class g87 implements Runnable {
    public final byte a;
    public final Object b;

    public g87(Object obj, byte b) {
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
        z74 z74Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                c97 c97Var = (c97) this.b;
                ValueAnimator valueAnimator = c97Var.h;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    c97Var.h.start();
                    return;
                }
                return;
            case 1:
                ((ja7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 2:
                bm7 bm7Var = (bm7) this.b;
                String str2 = bm7Var.a2;
                if (str2 != null) {
                    if (bm7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(bm7Var.a).cancelRequest(bm7Var.d2, true);
                        bm7Var.d2 = -1;
                    }
                    Boolean bool = bm7Var.i2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    a65 a65Var = new a65(bm7Var, str2, (byte) 9);
                    int i5 = bgc.t0;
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
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !ogc.C(X1.id) && !ogc.D(X1))) {
                                String lowerCase2 = ogc.r(X1).toLowerCase();
                                String J32 = gl.J3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !mm9.s(" ", lowerCase, lowerCase2) && !J32.startsWith(J3) && !J32.contains(" ".concat(J3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || mm9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(J3) || lowerCase3.contains(" ".concat(J3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || mm9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(J3) || lowerCase4.contains(" ".concat(J3))) {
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
                    a65Var.a(arrayList);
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
                p54 p54Var = ((yfb) this.b).z0;
                if (p54Var instanceof vqb) {
                    ((vqb) p54Var).getEditText();
                    return;
                }
                return;
            case 6:
                y18 y18Var = (y18) this.b;
                if (y18Var.n && y18Var.isAttachedToWindow()) {
                    y18Var.d();
                    y18Var.postOnAnimation(this);
                    return;
                }
                return;
            case 7:
                ((o38) this.b).d();
                return;
            case 8:
                xa8 xa8Var = (xa8) this.b;
                if (xa8Var.A1 && xa8Var.R0) {
                    nhb nhbVar = ((ehb) xa8Var.G1).d;
                    nhbVar.l1 = false;
                    nhbVar.U();
                    return;
                }
                return;
            case 9:
                wc8 wc8Var = (wc8) this.b;
                TextView textView = wc8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                wc8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(wc8Var.a, property, 1.0f));
                wc8Var.d.setDuration(250L);
                wc8Var.d.setInterpolator(new DecelerateInterpolator());
                wc8Var.d.addListener(new ta8(this, (byte) 2));
                wc8Var.d.start();
                return;
            case 10:
                lm8 lm8Var = (lm8) this.b;
                g87 g87Var = lm8Var.z0;
                om8 om8Var = lm8Var.c0;
                if (om8Var != null) {
                    EditTextBoldCursor editField = om8Var.getEditField();
                    if (!lm8Var.V && editField != null && lm8Var.U && !lm8Var.Z && !gl.D && !gl.E && gl.P1()) {
                        editField.requestFocus();
                        gl.F3(editField);
                        gl.r(g87Var);
                        gl.e3(g87Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                hp8 hp8Var = (hp8) this.b;
                ArrayList arrayList3 = hp8Var.o3;
                if (hp8Var.v3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((tq8) m00.g(1, arrayList3))) >= 0 && (m = hp8Var.g3.m(S + 1)) != null) {
                        hp8Var.l3 = false;
                        hp8Var.F1(m, true);
                        hp8Var.A0(0, m.getTop() - ((hp8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), gl.H);
                    }
                    hp8Var.G1();
                    return;
                }
                return;
            case 12:
                y29 y29Var = (y29) this.b;
                y29Var.y = true;
                ValueAnimator valueAnimator2 = y29Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                y29Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                y29Var.z = ofFloat;
                ofFloat.addUpdateListener(y29Var.b0);
                y29Var.z.setInterpolator(new LinearInterpolator());
                y29Var.z.setDuration(150L);
                y29Var.z.start();
                return;
            case 13:
                a49 a49Var = (a49) this.b;
                CameraView cameraView = a49Var.b;
                if (a49Var.i0 && cameraView != null) {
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
                        Bitmap bitmap = ((a49) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((a49) this.b).l0.getHeight() != height) {
                            ((a49) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((a49) this.b).l0);
                            a49 a49Var2 = (a49) this.b;
                            jl4 f5 = a49.f(a49Var2.l0, a49Var2.j0, a49Var2.k0, a49Var2.P);
                            if (f5 != null) {
                                gl.d3(new is8(this, f5, (byte) 29));
                                return;
                            }
                        } catch (Throwable th) {
                            ae4.g(th, true);
                        }
                    }
                    if (((a49) this.b).i0) {
                        ((a49) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                tb9 tb9Var = (tb9) this.b;
                l44 l44Var = tb9Var.g2;
                int[] iArr = tb9Var.l2;
                ov1 ov1Var = (ov1) l44Var.d;
                iArr[0] = (int) ov1Var.R9;
                iArr[1] = ov1Var.ab;
                if (tb9Var.i2) {
                    M = -gl.M(12.0f);
                    tb9Var.Q0(0.0f, tb9Var.l2[0]);
                } else {
                    M = gl.M(12.0f);
                    tb9Var.Q0(0.0f, tb9Var.getMeasuredHeight() - tb9Var.l2[1]);
                }
                ((ov1) tb9Var.g2.d).A0.scrollBy(0, M);
                if (tb9Var.h2) {
                    gl.d3(tb9Var.D2);
                    return;
                }
                return;
            case 15:
                ab9 ab9Var = (ab9) this.b;
                g87 g87Var2 = ab9Var.j0;
                if (ab9Var.n) {
                    gl.r(g87Var2);
                    gl.e3(g87Var2, 4000L);
                    return;
                }
                ab9Var.V = false;
                ab9Var.invalidate();
                return;
            case 16:
                cd9 cd9Var = (cd9) this.b;
                RecyclerView recyclerView = cd9Var.a;
                if (recyclerView != null) {
                    if (cd9Var.g) {
                        recyclerView.scrollBy(0, -cd9Var.i);
                        gl.d3(this);
                        return;
                    } else if (cd9Var.h) {
                        recyclerView.scrollBy(0, cd9Var.i);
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
                gf9 gf9Var = (gf9) this.b;
                if (gf9Var.f && !gf9Var.E.E) {
                    gf9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    gf9 gf9Var2 = (gf9) this.b;
                    GLES20.glViewport(0, 0, gf9Var2.n, gf9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    v18 v18Var = ((gf9) this.b).E.c;
                    if (v18Var.r != null) {
                        if (v18Var.D != null && v18Var.F != null && v18Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            mha mhaVar = (mha) v18Var.r.get("videoBlur");
                            if (mhaVar != null) {
                                GLES20.glUseProgram(mhaVar.a);
                                GLES20.glUniformMatrix4fv(mhaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(v18Var.y));
                                GLES20.glUniform1f(mhaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(mhaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, v18Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(mhaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                jm0 jm0Var = v18Var.F.m;
                                if (jm0Var != null) {
                                    i2 = jm0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (v18Var.b != null && (v18Var.i instanceof d11)) {
                                    GLES20.glUniform1f(mhaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(mhaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, v18Var.g());
                                } else {
                                    GLES20.glUniform1f(mhaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) v18Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) v18Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (v18Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (v18Var.b != null) {
                            v18Var.n(v18Var.g(), v18Var.b, (1.0f - (v18Var.I * 0.5f)) - (v18Var.J * 0.5f));
                        } else if (v18Var.c != null) {
                            v18Var.o(v18Var.j(), v18Var.g(), v18Var.c, 1.0f);
                        } else {
                            int j = v18Var.j();
                            Map map = v18Var.r;
                            f = 0.5f;
                            if (v18Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            mha mhaVar2 = (mha) map.get(str);
                            if (j != 0 && mhaVar2 != null) {
                                GLES20.glUseProgram(mhaVar2.a);
                                GLES20.glUniformMatrix4fv(mhaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(v18Var.y));
                                GLES20.glUniform1f(mhaVar2.d("alpha"), 1.0f);
                                if (v18Var.G) {
                                    GLES20.glUniform1i(mhaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(mhaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(mhaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, v18Var.l.c());
                                } else {
                                    GLES20.glUniform1i(mhaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) v18Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) v18Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                f8f.a();
                            }
                            i = v18Var.q;
                            if (i != 0 && v18Var.d != null && v18Var.I > 0.0f) {
                                v18Var.o(i, v18Var.g(), v18Var.d, (v18Var.J * f) + (v18Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = v18Var.q;
                        if (i != 0) {
                            v18Var.o(i, v18Var.g(), v18Var.d, (v18Var.J * f) + (v18Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    gf9 gf9Var3 = (gf9) this.b;
                    gf9Var3.b.eglSwapBuffers(gf9Var3.c, gf9Var3.e);
                    if9 if9Var = ((gf9) this.b).E;
                    if (!if9Var.s) {
                        if9Var.s = true;
                        gl.d3(new ba9(this, (byte) 5));
                    }
                    if (!((gf9) this.b).h) {
                        ((gf9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((zj9) this.b).i();
                return;
            case 20:
                gp9 gp9Var = (gp9) this.b;
                OverScroller overScroller = gp9Var.p0;
                if (overScroller != null && gp9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = gp9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = gp9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != gp9Var.g0) {
                        gp9Var.g0 = i4;
                        gp9Var.Y.invalidate();
                    }
                    if (!gp9Var.p0.isFinished()) {
                        gp9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                jp9 jp9Var = (jp9) this.b;
                OverScroller overScroller2 = jp9Var.x0;
                if (overScroller2 != null && jp9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = jp9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = jp9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != jp9Var.e0) {
                        jp9Var.e0 = i4;
                        jp9Var.a0(jp9Var.V, jp9Var.W, jp9Var.X);
                        jp9Var.Y.invalidate();
                    }
                    if (!jp9Var.x0.isFinished()) {
                        jp9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                op9 op9Var = (op9) this.b;
                OverScroller overScroller3 = op9Var.B0;
                if (overScroller3 != null && op9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = op9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = op9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != op9Var.l0) {
                        op9Var.l0 = i4;
                        op9Var.a0(op9Var.V, op9Var.W, op9Var.X);
                        op9Var.Y.invalidate();
                    }
                    if (!op9Var.B0.isFinished()) {
                        op9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                cu9 cu9Var = (cu9) this.b;
                if (cu9Var.b0 == 5 && (z74Var = cu9Var.X) != null && cu9Var.A) {
                    long k = z74Var.k();
                    long j2 = cu9Var.L;
                    if (k < j2 || k >= cu9Var.M) {
                        cu9Var.X.k1(j2);
                    }
                    cu9Var.d.getClass();
                    cu9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 24:
                cw9 cw9Var = (cw9) this.b;
                yi8 yi8Var = cw9Var.e;
                if (yi8Var != null) {
                    if (!cw9Var.b.a(cw9Var.s)) {
                        aw9 aw9Var = cw9Var.h;
                        if (aw9Var == null) {
                            aw9Var = new aw9();
                            cw9Var.h = aw9Var;
                        }
                        VideoFrame videoFrame = aw9Var.b;
                        if (videoFrame != null) {
                            yi8Var.onFrame(videoFrame);
                        }
                    }
                    gl.e3(this, 500L);
                    return;
                }
                return;
            case 25:
                bw9 bw9Var = (bw9) this.b;
                bw9Var.a();
                if (bw9Var.b) {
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
                    uz9 uz9Var = scrollSlidingTextTabStrip.b;
                    if (uz9Var != null) {
                        uz9Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                o7a o7aVar = (o7a) this.b;
                String str4 = o7aVar.e2;
                if (str4 != null) {
                    o7aVar.V0(o7aVar.i2, str4, false);
                    return;
                }
                return;
            case 28:
                w9a w9aVar = (w9a) this.b;
                w9aVar.a();
                RectF rectF = w9aVar.r;
                w9aVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                gl.e3(w9aVar.E, 1000L);
                return;
            default:
                aka akaVar = (aka) this.b;
                qf0 qf0Var = akaVar.b;
                if (qf0Var == null) {
                    qf0Var = new qf0(akaVar, (byte) 4);
                    akaVar.b = qf0Var;
                }
                int i11 = akaVar.c + 1;
                akaVar.c = i11;
                qf0Var.b = i11;
                akaVar.postDelayed(qf0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
        }
    }
}
