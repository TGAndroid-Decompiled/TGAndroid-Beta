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
public final class vj7 implements Runnable {
    public final byte a;
    public final Object b;

    public vj7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        TLRPC.User b2;
        int U;
        View m;
        int M;
        float f;
        String str;
        int i;
        int i2;
        yd4 yd4Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((bk7) this.b).X.animate().alpha(1.0f).setDuration(230L);
                return;
            case 1:
                wv7 wv7Var = (wv7) this.b;
                String str2 = wv7Var.d2;
                if (str2 != null) {
                    if (wv7Var.g2 >= 0) {
                        ConnectionsManager.getInstance(wv7Var.a).cancelRequest(wv7Var.g2, true);
                        wv7Var.g2 = -1;
                    }
                    Boolean bool = wv7Var.l2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    fe5 fe5Var = new fe5(wv7Var, str2, (byte) 12);
                    int i5 = yuc.w0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = h03.r(i5).i0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        h03.r(i5).A(0L, false);
                    }
                    cq7 w1 = cq7.w1(i5);
                    String lowerCase = str2.toLowerCase();
                    String M3 = cn.M3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (b2 = w1.b2(Long.valueOf(tL_contact.user_id))) != null && ((z || !b2.bot) && !lvc.C(b2.id) && !lvc.D(b2))) {
                                String lowerCase2 = lvc.r(b2).toLowerCase();
                                String M32 = cn.M3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !hd9.s(" ", lowerCase, lowerCase2) && !M32.startsWith(M3) && !M32.contains(" ".concat(M3))) {
                                    if (b2.usernames != null) {
                                        for (int i7 = 0; i7 < b2.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = b2.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || hd9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(M3) || lowerCase3.contains(" ".concat(M3))) {
                                                    arrayList.add(b2);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = b2.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || hd9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(M3) || lowerCase4.contains(" ".concat(M3))) {
                                                arrayList.add(b2);
                                            }
                                        }
                                    }
                                } else {
                                    arrayList.add(b2);
                                }
                            }
                        }
                    }
                    fe5Var.a(arrayList);
                    return;
                }
                return;
            case 2:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.x().y0 != null) {
                    if (MediaController.x().y0.j0 == -9223372036854775807L) {
                        cn.h3(this, 500L);
                        return;
                    }
                    RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                    editMetadata.putLong(9, MediaController.x().y0.j0 * 1000);
                    editMetadata.apply();
                    RemoteControlClient remoteControlClient = musicPlayerService.a;
                    if (!MediaController.x().G()) {
                        i3 = 3;
                    }
                    long max = Math.max(MediaController.x().y0.i0 * 1000, 100L);
                    if (!MediaController.x().G()) {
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
                hb4 hb4Var = ((ytb) this.b).n0;
                if (hb4Var instanceof w4c) {
                    ((w4c) hb4Var).getEditText();
                    return;
                }
                return;
            case 5:
                kd8 kd8Var = (kd8) this.b;
                if (kd8Var.n && kd8Var.isAttachedToWindow()) {
                    kd8Var.d();
                    kd8Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                ((af8) this.b).d();
                return;
            case 7:
                jm8 jm8Var = (jm8) this.b;
                if (jm8Var.o1 && jm8Var.F0) {
                    nvb nvbVar = ((evb) jm8Var.u1).d;
                    nvbVar.o1 = false;
                    nvbVar.U();
                    return;
                }
                return;
            case 8:
                ho8 ho8Var = (ho8) this.b;
                TextView textView = ho8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                ho8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(ho8Var.a, property, 1.0f));
                ho8Var.d.setDuration(250L);
                ho8Var.d.setInterpolator(new DecelerateInterpolator());
                ho8Var.d.addListener(new a58(this, (byte) 11));
                ho8Var.d.start();
                return;
            case 9:
                xx8 xx8Var = (xx8) this.b;
                vj7 vj7Var = xx8Var.C0;
                ay8 ay8Var = xx8Var.f0;
                if (ay8Var != null) {
                    EditTextBoldCursor editField = ay8Var.getEditField();
                    if (!xx8Var.Y && editField != null && xx8Var.X && !xx8Var.c0 && !cn.D && !cn.E && cn.S1()) {
                        editField.requestFocus();
                        cn.I3(editField);
                        cn.r(vj7Var);
                        cn.h3(vj7Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                u09 u09Var = (u09) this.b;
                ArrayList arrayList3 = u09Var.r3;
                if (u09Var.y3) {
                    if (!arrayList3.isEmpty() && (U = RecyclerView.U((g29) y50.g(1, arrayList3))) >= 0 && (m = u09Var.j3.m(U + 1)) != null) {
                        u09Var.o3 = false;
                        u09Var.I1(m, true);
                        u09Var.C0(0, m.getTop() - ((u09Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), cn.H);
                    }
                    u09Var.J1();
                    return;
                }
                return;
            case 11:
                ye9 ye9Var = (ye9) this.b;
                ye9Var.y = true;
                ValueAnimator valueAnimator = ye9Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                ye9Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ye9Var.z = ofFloat;
                ofFloat.addUpdateListener(ye9Var.b0);
                ye9Var.z.setInterpolator(new LinearInterpolator());
                ye9Var.z.setDuration(150L);
                ye9Var.z.start();
                return;
            case 12:
                dg9 dg9Var = (dg9) this.b;
                CameraView cameraView = dg9Var.b;
                if (dg9Var.l0 && cameraView != null) {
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
                        Bitmap bitmap = ((dg9) this.b).o0;
                        if (bitmap == null || bitmap.getWidth() != width || ((dg9) this.b).o0.getHeight() != height) {
                            ((dg9) this.b).o0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((dg9) this.b).o0);
                            dg9 dg9Var2 = (dg9) this.b;
                            yi4 f5 = dg9.f(dg9Var2.o0, dg9Var2.m0, dg9Var2.n0, dg9Var2.S);
                            if (f5 != null) {
                                cn.g3(new x39(this, f5, (byte) 28));
                                return;
                            }
                        } catch (Throwable th) {
                            rk4.g(th, true);
                        }
                    }
                    if (((dg9) this.b).l0) {
                        ((dg9) this.b).k0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                un9 un9Var = (un9) this.b;
                ba4 ba4Var = un9Var.j2;
                int[] iArr = un9Var.o2;
                wx1 wx1Var = (wx1) ba4Var.e;
                iArr[0] = (int) wx1Var.X9;
                iArr[1] = wx1Var.jb;
                if (un9Var.l2) {
                    M = -cn.M(12.0f);
                    un9Var.T0(0.0f, un9Var.o2[0]);
                } else {
                    M = cn.M(12.0f);
                    un9Var.T0(0.0f, un9Var.getMeasuredHeight() - un9Var.o2[1]);
                }
                ((wx1) un9Var.j2.e).E0.scrollBy(0, M);
                if (un9Var.k2) {
                    cn.g3(un9Var.G2);
                    return;
                }
                return;
            case 14:
                bn9 bn9Var = (bn9) this.b;
                vj7 vj7Var2 = bn9Var.m0;
                if (bn9Var.n) {
                    cn.r(vj7Var2);
                    cn.h3(vj7Var2, 4000L);
                    return;
                }
                bn9Var.b0 = false;
                bn9Var.invalidate();
                return;
            case 15:
                zo9 zo9Var = (zo9) this.b;
                RecyclerView recyclerView = zo9Var.a;
                if (recyclerView != null) {
                    if (zo9Var.g) {
                        recyclerView.scrollBy(0, -zo9Var.i);
                        cn.g3(this);
                        return;
                    } else if (zo9Var.h) {
                        recyclerView.scrollBy(0, zo9Var.i);
                        cn.g3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                ((kl3) this.b).c();
                return;
            case 17:
                dr9 dr9Var = (dr9) this.b;
                if (dr9Var.f && !dr9Var.H.H) {
                    dr9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    dr9 dr9Var2 = (dr9) this.b;
                    GLES20.glViewport(0, 0, dr9Var2.n, dr9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    hd8 hd8Var = ((dr9) this.b).H.c;
                    if (hd8Var.r != null) {
                        if (hd8Var.D != null && hd8Var.F != null && hd8Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            nua nuaVar = (nua) hd8Var.r.get("videoBlur");
                            if (nuaVar != null) {
                                GLES20.glUseProgram(nuaVar.a);
                                GLES20.glUniformMatrix4fv(nuaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(hd8Var.y));
                                GLES20.glUniform1f(nuaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(nuaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, hd8Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(nuaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                xo0 xo0Var = hd8Var.F.m;
                                if (xo0Var != null) {
                                    i2 = xo0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (hd8Var.b != null && (hd8Var.i instanceof p31)) {
                                    GLES20.glUniform1f(nuaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(nuaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, hd8Var.g());
                                } else {
                                    GLES20.glUniform1f(nuaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) hd8Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) hd8Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (hd8Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (hd8Var.b != null) {
                            hd8Var.n(hd8Var.g(), hd8Var.b, (1.0f - (hd8Var.I * 0.5f)) - (hd8Var.J * 0.5f));
                        } else if (hd8Var.c != null) {
                            hd8Var.o(hd8Var.j(), hd8Var.g(), hd8Var.c, 1.0f);
                        } else {
                            int j = hd8Var.j();
                            Map map = hd8Var.r;
                            f = 0.5f;
                            if (hd8Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            nua nuaVar2 = (nua) map.get(str);
                            if (j != 0 && nuaVar2 != null) {
                                GLES20.glUseProgram(nuaVar2.a);
                                GLES20.glUniformMatrix4fv(nuaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(hd8Var.y));
                                GLES20.glUniform1f(nuaVar2.d("alpha"), 1.0f);
                                if (hd8Var.G) {
                                    GLES20.glUniform1i(nuaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(nuaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(nuaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, hd8Var.l.c());
                                } else {
                                    GLES20.glUniform1i(nuaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) hd8Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) hd8Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                aqf.a();
                            }
                            i = hd8Var.q;
                            if (i != 0 && hd8Var.d != null && hd8Var.I > 0.0f) {
                                hd8Var.o(i, hd8Var.g(), hd8Var.d, (hd8Var.J * f) + (hd8Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = hd8Var.q;
                        if (i != 0) {
                            hd8Var.o(i, hd8Var.g(), hd8Var.d, (hd8Var.J * f) + (hd8Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    dr9 dr9Var3 = (dr9) this.b;
                    dr9Var3.b.eglSwapBuffers(dr9Var3.c, dr9Var3.e);
                    fr9 fr9Var = ((dr9) this.b).H;
                    if (!fr9Var.s) {
                        fr9Var.s = true;
                        cn.g3(new s69(this, (byte) 24));
                    }
                    if (!((dr9) this.b).h) {
                        ((dr9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((sv9) this.b).j();
                return;
            case 19:
                z0a z0aVar = (z0a) this.b;
                OverScroller overScroller = z0aVar.s0;
                if (overScroller != null && z0aVar.b0 != null && overScroller.computeScrollOffset()) {
                    int currX = z0aVar.s0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = z0aVar.i0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != z0aVar.j0) {
                        z0aVar.j0 = i4;
                        z0aVar.b0.invalidate();
                    }
                    if (!z0aVar.s0.isFinished()) {
                        z0aVar.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                c1a c1aVar = (c1a) this.b;
                OverScroller overScroller2 = c1aVar.A0;
                if (overScroller2 != null && c1aVar.b0 != null && overScroller2.computeScrollOffset()) {
                    int currX2 = c1aVar.A0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = c1aVar.g0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != c1aVar.h0) {
                        c1aVar.h0 = i4;
                        c1aVar.a0(c1aVar.Y, c1aVar.Z, c1aVar.a0);
                        c1aVar.b0.invalidate();
                    }
                    if (!c1aVar.A0.isFinished()) {
                        c1aVar.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                h1a h1aVar = (h1a) this.b;
                OverScroller overScroller3 = h1aVar.E0;
                if (overScroller3 != null && h1aVar.b0 != null && overScroller3.computeScrollOffset()) {
                    int currX3 = h1aVar.E0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = h1aVar.n0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != h1aVar.o0) {
                        h1aVar.o0 = i4;
                        h1aVar.a0(h1aVar.Y, h1aVar.Z, h1aVar.a0);
                        h1aVar.k0();
                    }
                    if (!h1aVar.E0.isFinished()) {
                        h1aVar.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                f6a f6aVar = (f6a) this.b;
                if (f6aVar.l0 == 5 && (yd4Var = f6aVar.e0) != null && f6aVar.E) {
                    long k = yd4Var.k();
                    long j2 = f6aVar.S;
                    if (k < j2 || k >= f6aVar.T) {
                        f6aVar.e0.l1(j2);
                    }
                    f6aVar.d.getClass();
                    f6aVar.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 23:
                j8a j8aVar = (j8a) this.b;
                ju8 ju8Var = j8aVar.e;
                if (ju8Var != null) {
                    if (!j8aVar.b.a(j8aVar.s)) {
                        h8a h8aVar = j8aVar.h;
                        if (h8aVar == null) {
                            h8aVar = new h8a();
                            j8aVar.h = h8aVar;
                        }
                        VideoFrame videoFrame = h8aVar.b;
                        if (videoFrame != null) {
                            ju8Var.onFrame(videoFrame);
                        }
                    }
                    cn.h3(this, 500L);
                    return;
                }
                return;
            case 24:
                i8a i8aVar = (i8a) this.b;
                i8aVar.a();
                if (i8aVar.b) {
                    cn.h3(this, 500L);
                    return;
                }
                return;
            case 25:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                if (scrollSlidingTextTabStrip.L) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f6 = (((float) elapsedRealtime) / scrollSlidingTextTabStrip.f0) + scrollSlidingTextTabStrip.W;
                    scrollSlidingTextTabStrip.W = f6;
                    scrollSlidingTextTabStrip.setAnimationIdicatorProgress(scrollSlidingTextTabStrip.R.getInterpolation(f6));
                    float f7 = scrollSlidingTextTabStrip.W;
                    if (f7 > 1.0f) {
                        scrollSlidingTextTabStrip.W = 1.0f;
                        f7 = 1.0f;
                    }
                    if (f7 < 1.0f) {
                        cn.g3(scrollSlidingTextTabStrip.h0);
                        return;
                    }
                    scrollSlidingTextTabStrip.L = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    fca fcaVar = scrollSlidingTextTabStrip.b;
                    if (fcaVar != null) {
                        fcaVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                fka fkaVar = (fka) this.b;
                String str4 = fkaVar.h2;
                if (str4 != null) {
                    fkaVar.W0(fkaVar.l2, str4, false);
                    return;
                }
                return;
            case 27:
                oma omaVar = (oma) this.b;
                omaVar.a();
                RectF rectF = omaVar.r;
                omaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                cn.h3(omaVar.H, 1000L);
                return;
            case 28:
                cxa cxaVar = (cxa) this.b;
                bi0 bi0Var = cxaVar.b;
                if (bi0Var == null) {
                    bi0Var = new bi0(cxaVar, (byte) 4);
                    cxaVar.b = bi0Var;
                }
                int i11 = cxaVar.c + 1;
                cxaVar.c = i11;
                bi0Var.b = i11;
                cxaVar.postDelayed(bi0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            default:
                u1b u1bVar = (u1b) this.b;
                RectF rectF2 = u1bVar.s;
                u1bVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                cn.h3(u1bVar.J, 1000L);
                return;
        }
    }
}
