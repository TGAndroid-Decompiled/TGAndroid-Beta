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
public final class kk7 implements Runnable {
    public final byte a;
    public final Object b;

    public kk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        TLRPC.User a2;
        int U;
        View m;
        int M;
        float f;
        String str;
        int i;
        int i2;
        ae4 ae4Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((qk7) this.b).X.animate().alpha(1.0f).setDuration(230L);
                return;
            case 1:
                kw7 kw7Var = (kw7) this.b;
                String str2 = kw7Var.d2;
                if (str2 != null) {
                    if (kw7Var.g2 >= 0) {
                        ConnectionsManager.getInstance(kw7Var.a).cancelRequest(kw7Var.g2, true);
                        kw7Var.g2 = -1;
                    }
                    Boolean bool = kw7Var.l2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    je5 je5Var = new je5(kw7Var, str2, (byte) 13);
                    int i5 = hwc.w0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = j03.r(i5).i0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        j03.r(i5).A(0L, false);
                    }
                    pq7 v1 = pq7.v1(i5);
                    String lowerCase = str2.toLowerCase();
                    String M3 = cn.M3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (a2 = v1.a2(Long.valueOf(tL_contact.user_id))) != null && ((z || !a2.bot) && !uwc.C(a2.id) && !uwc.D(a2))) {
                                String lowerCase2 = uwc.r(a2).toLowerCase();
                                String M32 = cn.M3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !dg9.t(" ", lowerCase, lowerCase2) && !M32.startsWith(M3) && !M32.contains(" ".concat(M3))) {
                                    if (a2.usernames != null) {
                                        for (int i7 = 0; i7 < a2.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = a2.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || dg9.t("_", lowerCase, lowerCase3) || lowerCase3.startsWith(M3) || lowerCase3.contains(" ".concat(M3))) {
                                                    arrayList.add(a2);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = a2.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || dg9.t("_", lowerCase, lowerCase4) || lowerCase4.startsWith(M3) || lowerCase4.contains(" ".concat(M3))) {
                                                arrayList.add(a2);
                                            }
                                        }
                                    }
                                } else {
                                    arrayList.add(a2);
                                }
                            }
                        }
                    }
                    je5Var.a(arrayList);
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
                jb4 jb4Var = ((xub) this.b).n0;
                if (jb4Var instanceof d6c) {
                    ((d6c) jb4Var).getEditText();
                    return;
                }
                return;
            case 5:
                ke8 ke8Var = (ke8) this.b;
                if (ke8Var.n && ke8Var.isAttachedToWindow()) {
                    ke8Var.d();
                    ke8Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                ((ag8) this.b).d();
                return;
            case 7:
                jn8 jn8Var = (jn8) this.b;
                if (jn8Var.o1 && jn8Var.F0) {
                    lwb lwbVar = ((cwb) jn8Var.u1).d;
                    lwbVar.o1 = false;
                    lwbVar.U();
                    return;
                }
                return;
            case 8:
                hp8 hp8Var = (hp8) this.b;
                TextView textView = hp8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                hp8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(hp8Var.a, property, 1.0f));
                hp8Var.d.setDuration(250L);
                hp8Var.d.setInterpolator(new DecelerateInterpolator());
                hp8Var.d.addListener(new o58(this, (byte) 11));
                hp8Var.d.start();
                return;
            case 9:
                xy8 xy8Var = (xy8) this.b;
                kk7 kk7Var = xy8Var.C0;
                az8 az8Var = xy8Var.f0;
                if (az8Var != null) {
                    EditTextBoldCursor editField = az8Var.getEditField();
                    if (!xy8Var.Y && editField != null && xy8Var.X && !xy8Var.c0 && !cn.D && !cn.E && cn.S1()) {
                        editField.requestFocus();
                        cn.I3(editField);
                        cn.r(kk7Var);
                        cn.h3(kk7Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                t19 t19Var = (t19) this.b;
                ArrayList arrayList3 = t19Var.r3;
                if (t19Var.y3) {
                    if (!arrayList3.isEmpty() && (U = RecyclerView.U((g39) y50.g(1, arrayList3))) >= 0 && (m = t19Var.j3.m(U + 1)) != null) {
                        t19Var.o3 = false;
                        t19Var.H1(m, true);
                        t19Var.C0(0, m.getTop() - ((t19Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), cn.H);
                    }
                    t19Var.I1();
                    return;
                }
                return;
            case 11:
                xf9 xf9Var = (xf9) this.b;
                xf9Var.y = true;
                ValueAnimator valueAnimator = xf9Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                xf9Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                xf9Var.z = ofFloat;
                ofFloat.addUpdateListener(xf9Var.b0);
                xf9Var.z.setInterpolator(new LinearInterpolator());
                xf9Var.z.setDuration(150L);
                xf9Var.z.start();
                return;
            case 12:
                eh9 eh9Var = (eh9) this.b;
                CameraView cameraView = eh9Var.b;
                if (eh9Var.l0 && cameraView != null) {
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
                        Bitmap bitmap = ((eh9) this.b).o0;
                        if (bitmap == null || bitmap.getWidth() != width || ((eh9) this.b).o0.getHeight() != height) {
                            ((eh9) this.b).o0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((eh9) this.b).o0);
                            eh9 eh9Var2 = (eh9) this.b;
                            aj4 f5 = eh9.f(eh9Var2.o0, eh9Var2.m0, eh9Var2.n0, eh9Var2.S);
                            if (f5 != null) {
                                cn.g3(new bh9(this, f5, (byte) 1));
                                return;
                            }
                        } catch (Throwable th) {
                            tk4.g(th, true);
                        }
                    }
                    if (((eh9) this.b).l0) {
                        ((eh9) this.b).k0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                uo9 uo9Var = (uo9) this.b;
                da4 da4Var = uo9Var.j2;
                int[] iArr = uo9Var.o2;
                yx1 yx1Var = (yx1) da4Var.e;
                iArr[0] = (int) yx1Var.X9;
                iArr[1] = yx1Var.jb;
                if (uo9Var.l2) {
                    M = -cn.M(12.0f);
                    uo9Var.T0(0.0f, uo9Var.o2[0]);
                } else {
                    M = cn.M(12.0f);
                    uo9Var.T0(0.0f, uo9Var.getMeasuredHeight() - uo9Var.o2[1]);
                }
                ((yx1) uo9Var.j2.e).E0.scrollBy(0, M);
                if (uo9Var.k2) {
                    cn.g3(uo9Var.G2);
                    return;
                }
                return;
            case 14:
                bo9 bo9Var = (bo9) this.b;
                kk7 kk7Var2 = bo9Var.m0;
                if (bo9Var.n) {
                    cn.r(kk7Var2);
                    cn.h3(kk7Var2, 4000L);
                    return;
                }
                bo9Var.b0 = false;
                bo9Var.invalidate();
                return;
            case 15:
                zp9 zp9Var = (zp9) this.b;
                RecyclerView recyclerView = zp9Var.a;
                if (recyclerView != null) {
                    if (zp9Var.g) {
                        recyclerView.scrollBy(0, -zp9Var.i);
                        cn.g3(this);
                        return;
                    } else if (zp9Var.h) {
                        recyclerView.scrollBy(0, zp9Var.i);
                        cn.g3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                ((ml3) this.b).c();
                return;
            case 17:
                ds9 ds9Var = (ds9) this.b;
                if (ds9Var.f && !ds9Var.H.H) {
                    ds9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    ds9 ds9Var2 = (ds9) this.b;
                    GLES20.glViewport(0, 0, ds9Var2.n, ds9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    he8 he8Var = ((ds9) this.b).H.c;
                    if (he8Var.r != null) {
                        if (he8Var.D != null && he8Var.F != null && he8Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            nva nvaVar = (nva) he8Var.r.get("videoBlur");
                            if (nvaVar != null) {
                                GLES20.glUseProgram(nvaVar.a);
                                GLES20.glUniformMatrix4fv(nvaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(he8Var.y));
                                GLES20.glUniform1f(nvaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(nvaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, he8Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(nvaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                yo0 yo0Var = he8Var.F.m;
                                if (yo0Var != null) {
                                    i2 = yo0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (he8Var.b != null && (he8Var.i instanceof r31)) {
                                    GLES20.glUniform1f(nvaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(nvaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, he8Var.g());
                                } else {
                                    GLES20.glUniform1f(nvaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) he8Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) he8Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (he8Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (he8Var.b != null) {
                            he8Var.n(he8Var.g(), he8Var.b, (1.0f - (he8Var.I * 0.5f)) - (he8Var.J * 0.5f));
                        } else if (he8Var.c != null) {
                            he8Var.o(he8Var.j(), he8Var.g(), he8Var.c, 1.0f);
                        } else {
                            int j = he8Var.j();
                            Map map = he8Var.r;
                            f = 0.5f;
                            if (he8Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            nva nvaVar2 = (nva) map.get(str);
                            if (j != 0 && nvaVar2 != null) {
                                GLES20.glUseProgram(nvaVar2.a);
                                GLES20.glUniformMatrix4fv(nvaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(he8Var.y));
                                GLES20.glUniform1f(nvaVar2.d("alpha"), 1.0f);
                                if (he8Var.G) {
                                    GLES20.glUniform1i(nvaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(nvaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(nvaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, he8Var.l.c());
                                } else {
                                    GLES20.glUniform1i(nvaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) he8Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) he8Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                hrf.a();
                            }
                            i = he8Var.q;
                            if (i != 0 && he8Var.d != null && he8Var.I > 0.0f) {
                                he8Var.o(i, he8Var.g(), he8Var.d, (he8Var.J * f) + (he8Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = he8Var.q;
                        if (i != 0) {
                            he8Var.o(i, he8Var.g(), he8Var.d, (he8Var.J * f) + (he8Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    ds9 ds9Var3 = (ds9) this.b;
                    ds9Var3.b.eglSwapBuffers(ds9Var3.c, ds9Var3.e);
                    fs9 fs9Var = ((ds9) this.b).H;
                    if (!fs9Var.s) {
                        fs9Var.s = true;
                        cn.g3(new h99(this, (byte) 22));
                    }
                    if (!((ds9) this.b).h) {
                        ((ds9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((sw9) this.b).j();
                return;
            case 19:
                a2a a2aVar = (a2a) this.b;
                OverScroller overScroller = a2aVar.s0;
                if (overScroller != null && a2aVar.b0 != null && overScroller.computeScrollOffset()) {
                    int currX = a2aVar.s0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = a2aVar.i0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != a2aVar.j0) {
                        a2aVar.j0 = i4;
                        a2aVar.b0.invalidate();
                    }
                    if (!a2aVar.s0.isFinished()) {
                        a2aVar.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                d2a d2aVar = (d2a) this.b;
                OverScroller overScroller2 = d2aVar.A0;
                if (overScroller2 != null && d2aVar.b0 != null && overScroller2.computeScrollOffset()) {
                    int currX2 = d2aVar.A0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = d2aVar.g0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != d2aVar.h0) {
                        d2aVar.h0 = i4;
                        d2aVar.a0(d2aVar.Y, d2aVar.Z, d2aVar.a0);
                        d2aVar.b0.invalidate();
                    }
                    if (!d2aVar.A0.isFinished()) {
                        d2aVar.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                i2a i2aVar = (i2a) this.b;
                OverScroller overScroller3 = i2aVar.E0;
                if (overScroller3 != null && i2aVar.b0 != null && overScroller3.computeScrollOffset()) {
                    int currX3 = i2aVar.E0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = i2aVar.n0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != i2aVar.o0) {
                        i2aVar.o0 = i4;
                        i2aVar.a0(i2aVar.Y, i2aVar.Z, i2aVar.a0);
                        i2aVar.k0();
                    }
                    if (!i2aVar.E0.isFinished()) {
                        i2aVar.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                f7a f7aVar = (f7a) this.b;
                if (f7aVar.k0 == 5 && (ae4Var = f7aVar.e0) != null && f7aVar.E) {
                    long k = ae4Var.k();
                    long j2 = f7aVar.S;
                    if (k < j2 || k >= f7aVar.T) {
                        f7aVar.e0.l1(j2);
                    }
                    f7aVar.d.getClass();
                    f7aVar.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 23:
                j9a j9aVar = (j9a) this.b;
                jv8 jv8Var = j9aVar.e;
                if (jv8Var != null) {
                    if (!j9aVar.b.a(j9aVar.s)) {
                        h9a h9aVar = j9aVar.h;
                        if (h9aVar == null) {
                            h9aVar = new h9a();
                            j9aVar.h = h9aVar;
                        }
                        VideoFrame videoFrame = h9aVar.b;
                        if (videoFrame != null) {
                            jv8Var.onFrame(videoFrame);
                        }
                    }
                    cn.h3(this, 500L);
                    return;
                }
                return;
            case 24:
                i9a i9aVar = (i9a) this.b;
                i9aVar.a();
                if (i9aVar.b) {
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
                    fda fdaVar = scrollSlidingTextTabStrip.b;
                    if (fdaVar != null) {
                        fdaVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                gla glaVar = (gla) this.b;
                String str4 = glaVar.h2;
                if (str4 != null) {
                    glaVar.W0(glaVar.l2, str4, false);
                    return;
                }
                return;
            case 27:
                ona onaVar = (ona) this.b;
                onaVar.a();
                RectF rectF = onaVar.r;
                onaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                cn.h3(onaVar.H, 1000L);
                return;
            case 28:
                dya dyaVar = (dya) this.b;
                bi0 bi0Var = dyaVar.b;
                if (bi0Var == null) {
                    bi0Var = new bi0(dyaVar, (byte) 4);
                    dyaVar.b = bi0Var;
                }
                int i11 = dyaVar.c + 1;
                dyaVar.c = i11;
                bi0Var.b = i11;
                dyaVar.postDelayed(bi0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            default:
                u2b u2bVar = (u2b) this.b;
                RectF rectF2 = u2bVar.s;
                u2bVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                cn.h3(u2bVar.J, 1000L);
                return;
        }
    }
}
