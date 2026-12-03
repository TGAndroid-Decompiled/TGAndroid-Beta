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
public final class a97 implements Runnable {
    public final byte a;
    public final Object b;

    public a97(Object obj, byte b) {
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
        u84 u84Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                w97 w97Var = (w97) this.b;
                ValueAnimator valueAnimator = w97Var.h;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    w97Var.h.start();
                    return;
                }
                return;
            case 1:
                ((db7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 2:
                rm7 rm7Var = (rm7) this.b;
                String str2 = rm7Var.a2;
                if (str2 != null) {
                    if (rm7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(rm7Var.a).cancelRequest(rm7Var.d2, true);
                        rm7Var.d2 = -1;
                    }
                    Boolean bool = rm7Var.i2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    v65 v65Var = new v65(rm7Var, str2, (byte) 9);
                    int i5 = ygc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = jx2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        jx2.r(i5).A(0L, false);
                    }
                    ah7 s1 = ah7.s1(i5);
                    String lowerCase = str2.toLowerCase();
                    String K3 = pl.K3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !mhc.C(X1.id) && !mhc.D(X1))) {
                                String lowerCase2 = mhc.r(X1).toLowerCase();
                                String K32 = pl.K3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !ep9.s(" ", lowerCase, lowerCase2) && !K32.startsWith(K3) && !K32.contains(" ".concat(K3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || ep9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(K3) || lowerCase3.contains(" ".concat(K3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || ep9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(K3) || lowerCase4.contains(" ".concat(K3))) {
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
                    v65Var.a(arrayList);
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
                k64 k64Var = ((sgb) this.b).D0;
                if (k64Var instanceof qrb) {
                    ((qrb) k64Var).getEditText();
                    return;
                }
                return;
            case 6:
                p28 p28Var = (p28) this.b;
                if (p28Var.n && p28Var.isAttachedToWindow()) {
                    p28Var.d();
                    p28Var.postOnAnimation(this);
                    return;
                }
                return;
            case 7:
                ((e48) this.b).d();
                return;
            case 8:
                ob8 ob8Var = (ob8) this.b;
                if (ob8Var.E1 && ob8Var.V0) {
                    hib hibVar = ((yhb) ob8Var.K1).d;
                    hibVar.l1 = false;
                    hibVar.U();
                    return;
                }
                return;
            case 9:
                nd8 nd8Var = (nd8) this.b;
                TextView textView = nd8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                nd8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(nd8Var.a, property, 1.0f));
                nd8Var.d.setDuration(250L);
                nd8Var.d.setInterpolator(new DecelerateInterpolator());
                nd8Var.d.addListener(new kb8(this, (byte) 2));
                nd8Var.d.start();
                return;
            case 10:
                cn8 cn8Var = (cn8) this.b;
                a97 a97Var = cn8Var.z0;
                fn8 fn8Var = cn8Var.c0;
                if (fn8Var != null) {
                    EditTextBoldCursor editField = fn8Var.getEditField();
                    if (!cn8Var.V && editField != null && cn8Var.U && !cn8Var.Z && !pl.D && !pl.E && pl.Q1()) {
                        editField.requestFocus();
                        pl.G3(editField);
                        pl.r(a97Var);
                        pl.f3(a97Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                xp8 xp8Var = (xp8) this.b;
                ArrayList arrayList3 = xp8Var.o3;
                if (xp8Var.v3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((jr8) a10.g(1, arrayList3))) >= 0 && (m = xp8Var.g3.m(S + 1)) != null) {
                        xp8Var.l3 = false;
                        xp8Var.G1(m, true);
                        xp8Var.A0(0, m.getTop() - ((xp8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), pl.H);
                    }
                    xp8Var.H1();
                    return;
                }
                return;
            case 12:
                q39 q39Var = (q39) this.b;
                q39Var.y = true;
                ValueAnimator valueAnimator2 = q39Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                q39Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                q39Var.z = ofFloat;
                ofFloat.addUpdateListener(q39Var.b0);
                q39Var.z.setInterpolator(new LinearInterpolator());
                q39Var.z.setDuration(150L);
                q39Var.z.start();
                return;
            case 13:
                u49 u49Var = (u49) this.b;
                CameraView cameraView = u49Var.b;
                if (u49Var.i0 && cameraView != null) {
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
                        Bitmap bitmap = ((u49) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((u49) this.b).l0.getHeight() != height) {
                            ((u49) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((u49) this.b).l0);
                            u49 u49Var2 = (u49) this.b;
                            em4 f5 = u49.f(u49Var2.l0, u49Var2.j0, u49Var2.k0, u49Var2.P);
                            if (f5 != null) {
                                pl.e3(new s49(this, f5, (byte) 0));
                                return;
                            }
                        } catch (Throwable th) {
                            ve4.g(th, true);
                        }
                    }
                    if (((u49) this.b).i0) {
                        ((u49) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                mc9 mc9Var = (mc9) this.b;
                g54 g54Var = mc9Var.g2;
                int[] iArr = mc9Var.l2;
                cw1 cw1Var = (cw1) g54Var.d;
                iArr[0] = (int) cw1Var.R9;
                iArr[1] = cw1Var.ab;
                if (mc9Var.i2) {
                    M = -pl.M(12.0f);
                    mc9Var.Q0(0.0f, mc9Var.l2[0]);
                } else {
                    M = pl.M(12.0f);
                    mc9Var.Q0(0.0f, mc9Var.getMeasuredHeight() - mc9Var.l2[1]);
                }
                ((cw1) mc9Var.g2.d).A0.scrollBy(0, M);
                if (mc9Var.h2) {
                    pl.e3(mc9Var.D2);
                    return;
                }
                return;
            case 15:
                tb9 tb9Var = (tb9) this.b;
                a97 a97Var2 = tb9Var.j0;
                if (tb9Var.n) {
                    pl.r(a97Var2);
                    pl.f3(a97Var2, 4000L);
                    return;
                }
                tb9Var.V = false;
                tb9Var.invalidate();
                return;
            case 16:
                td9 td9Var = (td9) this.b;
                RecyclerView recyclerView = td9Var.a;
                if (recyclerView != null) {
                    if (td9Var.g) {
                        recyclerView.scrollBy(0, -td9Var.i);
                        pl.e3(this);
                        return;
                    } else if (td9Var.h) {
                        recyclerView.scrollBy(0, td9Var.i);
                        pl.e3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 17:
                ((xg3) this.b).c();
                return;
            case 18:
                xf9 xf9Var = (xf9) this.b;
                if (xf9Var.f && !xf9Var.E.E) {
                    xf9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    xf9 xf9Var2 = (xf9) this.b;
                    GLES20.glViewport(0, 0, xf9Var2.n, xf9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    m28 m28Var = ((xf9) this.b).E.c;
                    if (m28Var.r != null) {
                        if (m28Var.D != null && m28Var.F != null && m28Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            cia ciaVar = (cia) m28Var.r.get("videoBlur");
                            if (ciaVar != null) {
                                GLES20.glUseProgram(ciaVar.a);
                                GLES20.glUniformMatrix4fv(ciaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(m28Var.y));
                                GLES20.glUniform1f(ciaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(ciaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, m28Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(ciaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                wm0 wm0Var = m28Var.F.m;
                                if (wm0Var != null) {
                                    i2 = wm0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (m28Var.b != null && (m28Var.i instanceof q11)) {
                                    GLES20.glUniform1f(ciaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(ciaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, m28Var.g());
                                } else {
                                    GLES20.glUniform1f(ciaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) m28Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) m28Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (m28Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (m28Var.b != null) {
                            m28Var.n(m28Var.g(), m28Var.b, (1.0f - (m28Var.I * 0.5f)) - (m28Var.J * 0.5f));
                        } else if (m28Var.c != null) {
                            m28Var.o(m28Var.j(), m28Var.g(), m28Var.c, 1.0f);
                        } else {
                            int j = m28Var.j();
                            Map map = m28Var.r;
                            f = 0.5f;
                            if (m28Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            cia ciaVar2 = (cia) map.get(str);
                            if (j != 0 && ciaVar2 != null) {
                                GLES20.glUseProgram(ciaVar2.a);
                                GLES20.glUniformMatrix4fv(ciaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(m28Var.y));
                                GLES20.glUniform1f(ciaVar2.d("alpha"), 1.0f);
                                if (m28Var.G) {
                                    GLES20.glUniform1i(ciaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(ciaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(ciaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, m28Var.l.c());
                                } else {
                                    GLES20.glUniform1i(ciaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) m28Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) m28Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                f9f.a();
                            }
                            i = m28Var.q;
                            if (i != 0 && m28Var.d != null && m28Var.I > 0.0f) {
                                m28Var.o(i, m28Var.g(), m28Var.d, (m28Var.J * f) + (m28Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = m28Var.q;
                        if (i != 0) {
                            m28Var.o(i, m28Var.g(), m28Var.d, (m28Var.J * f) + (m28Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    xf9 xf9Var3 = (xf9) this.b;
                    xf9Var3.b.eglSwapBuffers(xf9Var3.c, xf9Var3.e);
                    zf9 zf9Var = ((xf9) this.b).E;
                    if (!zf9Var.s) {
                        zf9Var.s = true;
                        pl.e3(new n99(this, (byte) 7));
                    }
                    if (!((xf9) this.b).h) {
                        ((xf9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 19:
                ((qk9) this.b).i();
                return;
            case 20:
                yp9 yp9Var = (yp9) this.b;
                OverScroller overScroller = yp9Var.p0;
                if (overScroller != null && yp9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = yp9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = yp9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != yp9Var.g0) {
                        yp9Var.g0 = i4;
                        yp9Var.Y.invalidate();
                    }
                    if (!yp9Var.p0.isFinished()) {
                        yp9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                bq9 bq9Var = (bq9) this.b;
                OverScroller overScroller2 = bq9Var.x0;
                if (overScroller2 != null && bq9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = bq9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = bq9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != bq9Var.e0) {
                        bq9Var.e0 = i4;
                        bq9Var.a0(bq9Var.V, bq9Var.W, bq9Var.X);
                        bq9Var.Y.invalidate();
                    }
                    if (!bq9Var.x0.isFinished()) {
                        bq9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                gq9 gq9Var = (gq9) this.b;
                OverScroller overScroller3 = gq9Var.B0;
                if (overScroller3 != null && gq9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = gq9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = gq9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != gq9Var.l0) {
                        gq9Var.l0 = i4;
                        gq9Var.a0(gq9Var.V, gq9Var.W, gq9Var.X);
                        gq9Var.Y.invalidate();
                    }
                    if (!gq9Var.B0.isFinished()) {
                        gq9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 23:
                tu9 tu9Var = (tu9) this.b;
                if (tu9Var.b0 == 5 && (u84Var = tu9Var.X) != null && tu9Var.A) {
                    long k = u84Var.k();
                    long j2 = tu9Var.L;
                    if (k < j2 || k >= tu9Var.M) {
                        tu9Var.X.k1(j2);
                    }
                    tu9Var.d.getClass();
                    tu9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 24:
                tw9 tw9Var = (tw9) this.b;
                pj8 pj8Var = tw9Var.e;
                if (pj8Var != null) {
                    if (!tw9Var.b.a(tw9Var.s)) {
                        rw9 rw9Var = tw9Var.h;
                        if (rw9Var == null) {
                            rw9Var = new rw9();
                            tw9Var.h = rw9Var;
                        }
                        VideoFrame videoFrame = rw9Var.b;
                        if (videoFrame != null) {
                            pj8Var.onFrame(videoFrame);
                        }
                    }
                    pl.f3(this, 500L);
                    return;
                }
                return;
            case 25:
                sw9 sw9Var = (sw9) this.b;
                sw9Var.a();
                if (sw9Var.b) {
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
                    l0a l0aVar = scrollSlidingTextTabStrip.b;
                    if (l0aVar != null) {
                        l0aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 27:
                e8a e8aVar = (e8a) this.b;
                String str4 = e8aVar.e2;
                if (str4 != null) {
                    e8aVar.V0(e8aVar.i2, str4, false);
                    return;
                }
                return;
            case 28:
                maa maaVar = (maa) this.b;
                maaVar.a();
                RectF rectF = maaVar.r;
                maaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                pl.f3(maaVar.E, 1000L);
                return;
            default:
                rka rkaVar = (rka) this.b;
                eg0 eg0Var = rkaVar.b;
                if (eg0Var == null) {
                    eg0Var = new eg0(rkaVar, (byte) 4);
                    rkaVar.b = eg0Var;
                }
                int i11 = rkaVar.c + 1;
                rkaVar.c = i11;
                eg0Var.b = i11;
                rkaVar.postDelayed(eg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
        }
    }
}
