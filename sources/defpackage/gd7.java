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
public final class gd7 implements Runnable {
    public final byte a;
    public final Object b;

    public gd7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        TLRPC.User X1;
        int T;
        View m;
        int M;
        float f;
        String str;
        int i;
        int i2;
        q94 q94Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((ld7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 1:
                bp7 bp7Var = (bp7) this.b;
                String str2 = bp7Var.a2;
                if (str2 != null) {
                    if (bp7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(bp7Var.a).cancelRequest(bp7Var.d2, true);
                        bp7Var.d2 = -1;
                    }
                    Boolean bool = bp7Var.i2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    l85 l85Var = new l85(bp7Var, str2, (byte) 11);
                    int i5 = dlc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = by2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        by2.r(i5).A(0L, false);
                    }
                    lj7 s1 = lj7.s1(i5);
                    String lowerCase = str2.toLowerCase();
                    String L3 = bm.L3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !rlc.C(X1.id) && !rlc.D(X1))) {
                                String lowerCase2 = rlc.r(X1).toLowerCase();
                                String L32 = bm.L3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !ps9.s(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || ps9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(L3) || lowerCase3.contains(" ".concat(L3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || ps9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(L3) || lowerCase4.contains(" ".concat(L3))) {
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
                    l85Var.a(arrayList);
                    return;
                }
                return;
            case 2:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.y().v0 != null) {
                    if (MediaController.y().v0.j0 == -9223372036854775807L) {
                        bm.g3(this, 500L);
                        return;
                    }
                    RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                    editMetadata.putLong(9, MediaController.y().v0.j0 * 1000);
                    editMetadata.apply();
                    RemoteControlClient remoteControlClient = musicPlayerService.a;
                    if (!MediaController.y().G()) {
                        i3 = 3;
                    }
                    long max = Math.max(MediaController.y().v0.i0 * 1000, 100L);
                    if (!MediaController.y().G()) {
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
                g74 g74Var = ((ykb) this.b).k0;
                if (g74Var instanceof wvb) {
                    ((wvb) g74Var).getEditText();
                    return;
                }
                return;
            case 5:
                e68 e68Var = (e68) this.b;
                if (e68Var.n && e68Var.isAttachedToWindow()) {
                    e68Var.d();
                    e68Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                ((t78) this.b).d();
                return;
            case 7:
                ef8 ef8Var = (ef8) this.b;
                if (ef8Var.l1 && ef8Var.C0) {
                    nmb nmbVar = ((emb) ef8Var.r1).d;
                    nmbVar.l1 = false;
                    nmbVar.U();
                    return;
                }
                return;
            case 8:
                ch8 ch8Var = (ch8) this.b;
                TextView textView = ch8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                ch8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(ch8Var.a, property, 1.0f));
                ch8Var.d.setDuration(250L);
                ch8Var.d.setInterpolator(new DecelerateInterpolator());
                ch8Var.d.addListener(new b48(this, (byte) 9));
                ch8Var.d.start();
                return;
            case 9:
                qq8 qq8Var = (qq8) this.b;
                gd7 gd7Var = qq8Var.z0;
                tq8 tq8Var = qq8Var.c0;
                if (tq8Var != null) {
                    EditTextBoldCursor editField = tq8Var.getEditField();
                    if (!qq8Var.V && editField != null && qq8Var.U && !qq8Var.Z && !bm.D && !bm.E && bm.R1()) {
                        editField.requestFocus();
                        bm.H3(editField);
                        bm.r(gd7Var);
                        bm.g3(gd7Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                lt8 lt8Var = (lt8) this.b;
                ArrayList arrayList3 = lt8Var.p3;
                if (lt8Var.w3) {
                    if (!arrayList3.isEmpty() && (T = RecyclerView.T((yu8) o40.h(1, arrayList3))) >= 0 && (m = lt8Var.h3.m(T + 1)) != null) {
                        lt8Var.m3 = false;
                        lt8Var.G1(m, true);
                        lt8Var.B0(0, m.getTop() - ((lt8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), bm.H);
                    }
                    lt8Var.H1();
                    return;
                }
                return;
            case 11:
                k79 k79Var = (k79) this.b;
                k79Var.y = true;
                ValueAnimator valueAnimator = k79Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                k79Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                k79Var.z = ofFloat;
                ofFloat.addUpdateListener(k79Var.b0);
                k79Var.z.setInterpolator(new LinearInterpolator());
                k79Var.z.setDuration(150L);
                k79Var.z.start();
                return;
            case 12:
                m89 m89Var = (m89) this.b;
                CameraView cameraView = m89Var.b;
                if (m89Var.i0 && cameraView != null) {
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
                        Bitmap bitmap = ((m89) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((m89) this.b).l0.getHeight() != height) {
                            ((m89) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((m89) this.b).l0);
                            m89 m89Var2 = (m89) this.b;
                            xt4 f5 = m89.f(m89Var2.l0, m89Var2.j0, m89Var2.k0, m89Var2.P);
                            if (f5 != null) {
                                bm.f3(new wz8(this, f5, (byte) 14));
                                return;
                            }
                        } catch (Throwable th) {
                            bg4.g(th, true);
                        }
                    }
                    if (((m89) this.b).i0) {
                        ((m89) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                dg9 dg9Var = (dg9) this.b;
                c64 c64Var = dg9Var.g2;
                int[] iArr = dg9Var.l2;
                gw1 gw1Var = (gw1) c64Var.d;
                iArr[0] = (int) gw1Var.R9;
                iArr[1] = gw1Var.db;
                if (dg9Var.i2) {
                    M = -bm.M(12.0f);
                    dg9Var.S0(0.0f, dg9Var.l2[0]);
                } else {
                    M = bm.M(12.0f);
                    dg9Var.S0(0.0f, dg9Var.getMeasuredHeight() - dg9Var.l2[1]);
                }
                ((gw1) dg9Var.g2.d).A0.scrollBy(0, M);
                if (dg9Var.h2) {
                    bm.f3(dg9Var.D2);
                    return;
                }
                return;
            case 14:
                kf9 kf9Var = (kf9) this.b;
                gd7 gd7Var2 = kf9Var.j0;
                if (kf9Var.n) {
                    bm.r(gd7Var2);
                    bm.g3(gd7Var2, 4000L);
                    return;
                }
                kf9Var.V = false;
                kf9Var.invalidate();
                return;
            case 15:
                ih9 ih9Var = (ih9) this.b;
                RecyclerView recyclerView = ih9Var.a;
                if (recyclerView != null) {
                    if (ih9Var.g) {
                        recyclerView.scrollBy(0, -ih9Var.i);
                        bm.f3(this);
                        return;
                    } else if (ih9Var.h) {
                        recyclerView.scrollBy(0, ih9Var.i);
                        bm.f3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                ((sh3) this.b).c();
                return;
            case 17:
                mj9 mj9Var = (mj9) this.b;
                if (mj9Var.f && !mj9Var.E.E) {
                    mj9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    mj9 mj9Var2 = (mj9) this.b;
                    GLES20.glViewport(0, 0, mj9Var2.n, mj9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    b68 b68Var = ((mj9) this.b).E.c;
                    if (b68Var.r != null) {
                        if (b68Var.D != null && b68Var.F != null && b68Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            wla wlaVar = (wla) b68Var.r.get("videoBlur");
                            if (wlaVar != null) {
                                GLES20.glUseProgram(wlaVar.a);
                                GLES20.glUniformMatrix4fv(wlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(b68Var.y));
                                GLES20.glUniform1f(wlaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(wlaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, b68Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(wlaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                hn0 hn0Var = b68Var.F.m;
                                if (hn0Var != null) {
                                    i2 = hn0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (b68Var.b != null && (b68Var.i instanceof a21)) {
                                    GLES20.glUniform1f(wlaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(wlaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, b68Var.g());
                                } else {
                                    GLES20.glUniform1f(wlaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) b68Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) b68Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (b68Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (b68Var.b != null) {
                            b68Var.n(b68Var.g(), b68Var.b, (1.0f - (b68Var.I * 0.5f)) - (b68Var.J * 0.5f));
                        } else if (b68Var.c != null) {
                            b68Var.o(b68Var.j(), b68Var.g(), b68Var.c, 1.0f);
                        } else {
                            int j = b68Var.j();
                            Map map = b68Var.r;
                            f = 0.5f;
                            if (b68Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            wla wlaVar2 = (wla) map.get(str);
                            if (j != 0 && wlaVar2 != null) {
                                GLES20.glUseProgram(wlaVar2.a);
                                GLES20.glUniformMatrix4fv(wlaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(b68Var.y));
                                GLES20.glUniform1f(wlaVar2.d("alpha"), 1.0f);
                                if (b68Var.G) {
                                    GLES20.glUniform1i(wlaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(wlaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(wlaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, b68Var.l.c());
                                } else {
                                    GLES20.glUniform1i(wlaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) b68Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) b68Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                udf.a();
                            }
                            i = b68Var.q;
                            if (i != 0 && b68Var.d != null && b68Var.I > 0.0f) {
                                b68Var.o(i, b68Var.g(), b68Var.d, (b68Var.J * f) + (b68Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = b68Var.q;
                        if (i != 0) {
                            b68Var.o(i, b68Var.g(), b68Var.d, (b68Var.J * f) + (b68Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    mj9 mj9Var3 = (mj9) this.b;
                    mj9Var3.b.eglSwapBuffers(mj9Var3.c, mj9Var3.e);
                    oj9 oj9Var = ((mj9) this.b).E;
                    if (!oj9Var.s) {
                        oj9Var.s = true;
                        bm.f3(new i49(this, (byte) 16));
                    }
                    if (!((mj9) this.b).h) {
                        ((mj9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((ao9) this.b).h();
                return;
            case 19:
                jt9 jt9Var = (jt9) this.b;
                OverScroller overScroller = jt9Var.p0;
                if (overScroller != null && jt9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = jt9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = jt9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != jt9Var.g0) {
                        jt9Var.g0 = i4;
                        jt9Var.Y.invalidate();
                    }
                    if (!jt9Var.p0.isFinished()) {
                        jt9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                mt9 mt9Var = (mt9) this.b;
                OverScroller overScroller2 = mt9Var.x0;
                if (overScroller2 != null && mt9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = mt9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = mt9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != mt9Var.e0) {
                        mt9Var.e0 = i4;
                        mt9Var.a0(mt9Var.V, mt9Var.W, mt9Var.X);
                        mt9Var.Y.invalidate();
                    }
                    if (!mt9Var.x0.isFinished()) {
                        mt9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                rt9 rt9Var = (rt9) this.b;
                OverScroller overScroller3 = rt9Var.B0;
                if (overScroller3 != null && rt9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = rt9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = rt9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != rt9Var.l0) {
                        rt9Var.l0 = i4;
                        rt9Var.a0(rt9Var.V, rt9Var.W, rt9Var.X);
                        rt9Var.Y.invalidate();
                    }
                    if (!rt9Var.B0.isFinished()) {
                        rt9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                fy9 fy9Var = (fy9) this.b;
                if (fy9Var.b0 == 5 && (q94Var = fy9Var.X) != null && fy9Var.A) {
                    long n = q94Var.n();
                    long j2 = fy9Var.L;
                    if (n < j2 || n >= fy9Var.M) {
                        fy9Var.X.k1(j2);
                    }
                    fy9Var.d.getClass();
                    fy9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 23:
                g0a g0aVar = (g0a) this.b;
                en8 en8Var = g0aVar.e;
                if (en8Var != null) {
                    if (!g0aVar.b.a(g0aVar.s)) {
                        e0a e0aVar = g0aVar.h;
                        if (e0aVar == null) {
                            e0aVar = new e0a();
                            g0aVar.h = e0aVar;
                        }
                        VideoFrame videoFrame = e0aVar.b;
                        if (videoFrame != null) {
                            en8Var.onFrame(videoFrame);
                        }
                    }
                    bm.g3(this, 500L);
                    return;
                }
                return;
            case 24:
                f0a f0aVar = (f0a) this.b;
                f0aVar.a();
                if (f0aVar.b) {
                    bm.g3(this, 500L);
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
                        bm.f3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    y3a y3aVar = scrollSlidingTextTabStrip.b;
                    if (y3aVar != null) {
                        y3aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                rba rbaVar = (rba) this.b;
                String str4 = rbaVar.e2;
                if (str4 != null) {
                    rbaVar.V0(rbaVar.i2, str4, false);
                    return;
                }
                return;
            case 27:
                zda zdaVar = (zda) this.b;
                zdaVar.a();
                RectF rectF = zdaVar.r;
                zdaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                bm.g3(zdaVar.E, 1000L);
                return;
            case 28:
                loa loaVar = (loa) this.b;
                pg0 pg0Var = loaVar.b;
                if (pg0Var == null) {
                    pg0Var = new pg0(loaVar, (byte) 4);
                    loaVar.b = pg0Var;
                }
                int i11 = loaVar.c + 1;
                loaVar.c = i11;
                pg0Var.b = i11;
                loaVar.postDelayed(pg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            default:
                kta ktaVar = (kta) this.b;
                RectF rectF2 = ktaVar.s;
                ktaVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                bm.g3(ktaVar.G, 1000L);
                return;
        }
    }
}
