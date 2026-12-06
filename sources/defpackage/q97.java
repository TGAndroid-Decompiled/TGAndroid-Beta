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
public final class q97 implements Runnable {
    public final byte a;
    public final Object b;

    public q97(Object obj, byte b) {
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
        x84 x84Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ma7 ma7Var = (ma7) this.b;
                ValueAnimator valueAnimator = ma7Var.h;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    ma7Var.h.start();
                    return;
                }
                return;
            case 1:
                ((tb7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 2:
                in7 in7Var = (in7) this.b;
                String str2 = in7Var.a2;
                if (str2 != null) {
                    if (in7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(in7Var.a).cancelRequest(in7Var.d2, true);
                        in7Var.d2 = -1;
                    }
                    Boolean bool = in7Var.i2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    j75 j75Var = new j75(in7Var, str2, (byte) 9);
                    int i5 = uic.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = nx2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        nx2.r(i5).A(0L, false);
                    }
                    qh7 s1 = qh7.s1(i5);
                    String lowerCase = str2.toLowerCase();
                    String K3 = ul.K3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !ijc.C(X1.id) && !ijc.D(X1))) {
                                String lowerCase2 = ijc.r(X1).toLowerCase();
                                String K32 = ul.K3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !to9.t(" ", lowerCase, lowerCase2) && !K32.startsWith(K3) && !K32.contains(" ".concat(K3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || to9.t("_", lowerCase, lowerCase3) || lowerCase3.startsWith(K3) || lowerCase3.contains(" ".concat(K3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || to9.t("_", lowerCase, lowerCase4) || lowerCase4.startsWith(K3) || lowerCase4.contains(" ".concat(K3))) {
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
                    j75Var.a(arrayList);
                    return;
                }
                return;
            case 3:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.z().v0 != null) {
                    if (MediaController.z().v0.j0 == -9223372036854775807L) {
                        ul.f3(this, 500L);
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
                n64 n64Var = ((oib) this.b).j0;
                if (n64Var instanceof ktb) {
                    ((ktb) n64Var).getEditText();
                    return;
                }
                return;
            case 6:
                d48 d48Var = (d48) this.b;
                if (d48Var.n && d48Var.isAttachedToWindow()) {
                    d48Var.d();
                    d48Var.postOnAnimation(this);
                    return;
                }
                return;
            case 7:
                ((v58) this.b).d();
                return;
            case 8:
                dd8 dd8Var = (dd8) this.b;
                if (dd8Var.k1 && dd8Var.B0) {
                    dkb dkbVar = ((ujb) dd8Var.q1).d;
                    dkbVar.l1 = false;
                    dkbVar.U();
                    return;
                }
                return;
            case 9:
                cf8 cf8Var = (cf8) this.b;
                TextView textView = cf8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                cf8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(cf8Var.a, property, 1.0f));
                cf8Var.d.setDuration(250L);
                cf8Var.d.setInterpolator(new DecelerateInterpolator());
                cf8Var.d.addListener(new m58(this, (byte) 6));
                cf8Var.d.start();
                return;
            case 10:
                qo8 qo8Var = (qo8) this.b;
                q97 q97Var = qo8Var.z0;
                to8 to8Var = qo8Var.c0;
                if (to8Var != null) {
                    EditTextBoldCursor editField = to8Var.getEditField();
                    if (!qo8Var.V && editField != null && qo8Var.U && !qo8Var.Z && !ul.D && !ul.E && ul.Q1()) {
                        editField.requestFocus();
                        ul.G3(editField);
                        ul.r(q97Var);
                        ul.f3(q97Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                nr8 nr8Var = (nr8) this.b;
                ArrayList arrayList3 = nr8Var.p3;
                if (nr8Var.w3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((zs8) f10.g(1, arrayList3))) >= 0 && (m = nr8Var.h3.m(S + 1)) != null) {
                        nr8Var.m3 = false;
                        nr8Var.G1(m, true);
                        nr8Var.A0(0, m.getTop() - ((nr8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), ul.H);
                    }
                    nr8Var.H1();
                    return;
                }
                return;
            case 12:
                i59 i59Var = (i59) this.b;
                i59Var.y = true;
                ValueAnimator valueAnimator2 = i59Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                i59Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                i59Var.z = ofFloat;
                ofFloat.addUpdateListener(i59Var.b0);
                i59Var.z.setInterpolator(new LinearInterpolator());
                i59Var.z.setDuration(150L);
                i59Var.z.start();
                return;
            case 13:
                m69 m69Var = (m69) this.b;
                CameraView cameraView = m69Var.b;
                if (m69Var.i0 && cameraView != null) {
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
                        Bitmap bitmap = ((m69) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((m69) this.b).l0.getHeight() != height) {
                            ((m69) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((m69) this.b).l0);
                            m69 m69Var2 = (m69) this.b;
                            et4 f5 = m69.f(m69Var2.l0, m69Var2.j0, m69Var2.k0, m69Var2.P);
                            if (f5 != null) {
                                ul.e3(new zy8(this, f5, (byte) 10));
                                return;
                            }
                        } catch (Throwable th) {
                            if4.g(th, true);
                        }
                    }
                    if (((m69) this.b).i0) {
                        ((m69) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ce9 ce9Var = (ce9) this.b;
                k54 k54Var = ce9Var.g2;
                int[] iArr = ce9Var.l2;
                gw1 gw1Var = (gw1) k54Var.d;
                iArr[0] = (int) gw1Var.R9;
                iArr[1] = gw1Var.ab;
                if (ce9Var.i2) {
                    M = -ul.M(12.0f);
                    ce9Var.R0(0.0f, ce9Var.l2[0]);
                } else {
                    M = ul.M(12.0f);
                    ce9Var.R0(0.0f, ce9Var.getMeasuredHeight() - ce9Var.l2[1]);
                }
                ((gw1) ce9Var.g2.d).A0.scrollBy(0, M);
                if (ce9Var.h2) {
                    ul.e3(ce9Var.D2);
                    return;
                }
                return;
            case 15:
                jd9 jd9Var = (jd9) this.b;
                q97 q97Var2 = jd9Var.j0;
                if (jd9Var.n) {
                    ul.r(q97Var2);
                    ul.f3(q97Var2, 4000L);
                    return;
                }
                jd9Var.V = false;
                jd9Var.invalidate();
                return;
            case 16:
                if9 if9Var = (if9) this.b;
                RecyclerView recyclerView = if9Var.a;
                if (recyclerView != null) {
                    if (if9Var.g) {
                        recyclerView.scrollBy(0, -if9Var.i);
                        ul.e3(this);
                        return;
                    } else if (if9Var.h) {
                        recyclerView.scrollBy(0, if9Var.i);
                        ul.e3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 17:
                ((ch3) this.b).c();
                return;
            case 18:
                nh9 nh9Var = (nh9) this.b;
                if (nh9Var.f && !nh9Var.E.E) {
                    nh9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    nh9 nh9Var2 = (nh9) this.b;
                    GLES20.glViewport(0, 0, nh9Var2.n, nh9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    a48 a48Var = ((nh9) this.b).E.c;
                    if (a48Var.r != null) {
                        if (a48Var.D != null && a48Var.F != null && a48Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            uja ujaVar = (uja) a48Var.r.get("videoBlur");
                            if (ujaVar != null) {
                                GLES20.glUseProgram(ujaVar.a);
                                GLES20.glUniformMatrix4fv(ujaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(a48Var.y));
                                GLES20.glUniform1f(ujaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(ujaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, a48Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(ujaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                bn0 bn0Var = a48Var.F.m;
                                if (bn0Var != null) {
                                    i2 = bn0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (a48Var.b != null && (a48Var.i instanceof v11)) {
                                    GLES20.glUniform1f(ujaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(ujaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, a48Var.g());
                                } else {
                                    GLES20.glUniform1f(ujaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) a48Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) a48Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (a48Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (a48Var.b != null) {
                            a48Var.n(a48Var.g(), a48Var.b, (1.0f - (a48Var.I * 0.5f)) - (a48Var.J * 0.5f));
                        } else if (a48Var.c != null) {
                            a48Var.o(a48Var.j(), a48Var.g(), a48Var.c, 1.0f);
                        } else {
                            int j = a48Var.j();
                            Map map = a48Var.r;
                            f = 0.5f;
                            if (a48Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            uja ujaVar2 = (uja) map.get(str);
                            if (j != 0 && ujaVar2 != null) {
                                GLES20.glUseProgram(ujaVar2.a);
                                GLES20.glUniformMatrix4fv(ujaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(a48Var.y));
                                GLES20.glUniform1f(ujaVar2.d("alpha"), 1.0f);
                                if (a48Var.G) {
                                    GLES20.glUniform1i(ujaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(ujaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(ujaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, a48Var.l.c());
                                } else {
                                    GLES20.glUniform1i(ujaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) a48Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) a48Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                ebf.a();
                            }
                            i = a48Var.q;
                            if (i != 0 && a48Var.d != null && a48Var.I > 0.0f) {
                                a48Var.o(i, a48Var.g(), a48Var.d, (a48Var.J * f) + (a48Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = a48Var.q;
                        if (i != 0) {
                            a48Var.o(i, a48Var.g(), a48Var.d, (a48Var.J * f) + (a48Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    nh9 nh9Var3 = (nh9) this.b;
                    nh9Var3.b.eglSwapBuffers(nh9Var3.c, nh9Var3.e);
                    ph9 ph9Var = ((nh9) this.b).E;
                    if (!ph9Var.s) {
                        ph9Var.s = true;
                        ul.e3(new u79(this, (byte) 11));
                    }
                    if (!((nh9) this.b).h) {
                        ((nh9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((hm9) this.b).i();
                return;
            case 20:
                nr9 nr9Var = (nr9) this.b;
                OverScroller overScroller = nr9Var.p0;
                if (overScroller != null && nr9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = nr9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = nr9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != nr9Var.g0) {
                        nr9Var.g0 = i4;
                        nr9Var.Y.invalidate();
                    }
                    if (!nr9Var.p0.isFinished()) {
                        nr9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                qr9 qr9Var = (qr9) this.b;
                OverScroller overScroller2 = qr9Var.x0;
                if (overScroller2 != null && qr9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = qr9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = qr9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != qr9Var.e0) {
                        qr9Var.e0 = i4;
                        qr9Var.a0(qr9Var.V, qr9Var.W, qr9Var.X);
                        qr9Var.Y.invalidate();
                    }
                    if (!qr9Var.x0.isFinished()) {
                        qr9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                vr9 vr9Var = (vr9) this.b;
                OverScroller overScroller3 = vr9Var.B0;
                if (overScroller3 != null && vr9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = vr9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = vr9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != vr9Var.l0) {
                        vr9Var.l0 = i4;
                        vr9Var.a0(vr9Var.V, vr9Var.W, vr9Var.X);
                        vr9Var.Y.invalidate();
                    }
                    if (!vr9Var.B0.isFinished()) {
                        vr9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                jw9 jw9Var = (jw9) this.b;
                if (jw9Var.b0 == 5 && (x84Var = jw9Var.X) != null && jw9Var.A) {
                    long k = x84Var.k();
                    long j2 = jw9Var.L;
                    if (k < j2 || k >= jw9Var.M) {
                        jw9Var.X.k1(j2);
                    }
                    jw9Var.d.getClass();
                    jw9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 24:
                my9 my9Var = (my9) this.b;
                el8 el8Var = my9Var.e;
                if (el8Var != null) {
                    if (!my9Var.b.a(my9Var.s)) {
                        ky9 ky9Var = my9Var.h;
                        if (ky9Var == null) {
                            ky9Var = new ky9();
                            my9Var.h = ky9Var;
                        }
                        VideoFrame videoFrame = ky9Var.b;
                        if (videoFrame != null) {
                            el8Var.onFrame(videoFrame);
                        }
                    }
                    ul.f3(this, 500L);
                    return;
                }
                return;
            case 25:
                ly9 ly9Var = (ly9) this.b;
                ly9Var.a();
                if (ly9Var.b) {
                    ul.f3(this, 500L);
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
                        ul.e3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    d2a d2aVar = scrollSlidingTextTabStrip.b;
                    if (d2aVar != null) {
                        d2aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                w9a w9aVar = (w9a) this.b;
                String str4 = w9aVar.e2;
                if (str4 != null) {
                    w9aVar.V0(w9aVar.i2, str4, false);
                    return;
                }
                return;
            case 28:
                fca fcaVar = (fca) this.b;
                fcaVar.a();
                RectF rectF = fcaVar.r;
                fcaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                ul.f3(fcaVar.E, 1000L);
                return;
            default:
                kma kmaVar = (kma) this.b;
                jg0 jg0Var = kmaVar.b;
                if (jg0Var == null) {
                    jg0Var = new jg0(kmaVar, (byte) 4);
                    kmaVar.b = jg0Var;
                }
                int i11 = kmaVar.c + 1;
                kmaVar.c = i11;
                jg0Var.b = i11;
                kmaVar.postDelayed(jg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
        }
    }
}
