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
public final class ke7 implements Runnable {
    public final byte a;
    public final Object b;

    public ke7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        TLRPC.User Z1;
        int U;
        View m;
        int M;
        float f;
        String str;
        int i;
        int i2;
        o94 o94Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((pe7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 1:
                gq7 gq7Var = (gq7) this.b;
                String str2 = gq7Var.a2;
                if (str2 != null) {
                    if (gq7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(gq7Var.a).cancelRequest(gq7Var.d2, true);
                        gq7Var.d2 = -1;
                    }
                    Boolean bool = gq7Var.i2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    w85 w85Var = new w85(gq7Var, str2, (byte) 12);
                    int i5 = znc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = yx2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        yx2.r(i5).A(0L, false);
                    }
                    pk7 u1 = pk7.u1(i5);
                    String lowerCase = str2.toLowerCase();
                    String M3 = bm.M3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (Z1 = u1.Z1(Long.valueOf(tL_contact.user_id))) != null && ((z || !Z1.bot) && !moc.C(Z1.id) && !moc.D(Z1))) {
                                String lowerCase2 = moc.r(Z1).toLowerCase();
                                String M32 = bm.M3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !nu9.t(" ", lowerCase, lowerCase2) && !M32.startsWith(M3) && !M32.contains(" ".concat(M3))) {
                                    if (Z1.usernames != null) {
                                        for (int i7 = 0; i7 < Z1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = Z1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || nu9.t("_", lowerCase, lowerCase3) || lowerCase3.startsWith(M3) || lowerCase3.contains(" ".concat(M3))) {
                                                    arrayList.add(Z1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = Z1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || nu9.t("_", lowerCase, lowerCase4) || lowerCase4.startsWith(M3) || lowerCase4.contains(" ".concat(M3))) {
                                                arrayList.add(Z1);
                                            }
                                        }
                                    }
                                } else {
                                    arrayList.add(Z1);
                                }
                            }
                        }
                    }
                    w85Var.a(arrayList);
                    return;
                }
                return;
            case 2:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.y().v0 != null) {
                    if (MediaController.y().v0.j0 == -9223372036854775807L) {
                        bm.h3(this, 500L);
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
                e74 e74Var = ((bnb) this.b).k0;
                if (e74Var instanceof hyb) {
                    ((hyb) e74Var).getEditText();
                    return;
                }
                return;
            case 5:
                y78 y78Var = (y78) this.b;
                if (y78Var.n && y78Var.isAttachedToWindow()) {
                    y78Var.d();
                    y78Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                ((n98) this.b).d();
                return;
            case 7:
                vg8 vg8Var = (vg8) this.b;
                if (vg8Var.l1 && vg8Var.C0) {
                    qob qobVar = ((hob) vg8Var.r1).d;
                    qobVar.l1 = false;
                    qobVar.U();
                    return;
                }
                return;
            case 8:
                ui8 ui8Var = (ui8) this.b;
                TextView textView = ui8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                ui8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(ui8Var.a, property, 1.0f));
                ui8Var.d.setDuration(250L);
                ui8Var.d.setInterpolator(new DecelerateInterpolator());
                ui8Var.d.addListener(new t58(this, (byte) 9));
                ui8Var.d.start();
                return;
            case 9:
                js8 js8Var = (js8) this.b;
                ke7 ke7Var = js8Var.z0;
                ms8 ms8Var = js8Var.c0;
                if (ms8Var != null) {
                    EditTextBoldCursor editField = ms8Var.getEditField();
                    if (!js8Var.V && editField != null && js8Var.U && !js8Var.Z && !bm.D && !bm.E && bm.S1()) {
                        editField.requestFocus();
                        bm.I3(editField);
                        bm.r(ke7Var);
                        bm.h3(ke7Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                fv8 fv8Var = (fv8) this.b;
                ArrayList arrayList3 = fv8Var.o3;
                if (fv8Var.v3) {
                    if (!arrayList3.isEmpty() && (U = RecyclerView.U((sw8) o40.h(1, arrayList3))) >= 0 && (m = fv8Var.g3.m(U + 1)) != null) {
                        fv8Var.l3 = false;
                        fv8Var.H1(m, true);
                        fv8Var.C0(0, m.getTop() - ((fv8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), bm.H);
                    }
                    fv8Var.I1();
                    return;
                }
                return;
            case 11:
                h99 h99Var = (h99) this.b;
                h99Var.y = true;
                ValueAnimator valueAnimator = h99Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                h99Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                h99Var.z = ofFloat;
                ofFloat.addUpdateListener(h99Var.b0);
                h99Var.z.setInterpolator(new LinearInterpolator());
                h99Var.z.setDuration(150L);
                h99Var.z.start();
                return;
            case 12:
                ka9 ka9Var = (ka9) this.b;
                CameraView cameraView = ka9Var.b;
                if (ka9Var.i0 && cameraView != null) {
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
                        Bitmap bitmap = ((ka9) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((ka9) this.b).l0.getHeight() != height) {
                            ((ka9) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((ka9) this.b).l0);
                            ka9 ka9Var2 = (ka9) this.b;
                            fn4 f5 = ka9.f(ka9Var2.l0, ka9Var2.j0, ka9Var2.k0, ka9Var2.P);
                            if (f5 != null) {
                                bm.g3(new d09(this, f5, (byte) 19));
                                return;
                            }
                        } catch (Throwable th) {
                            zf4.g(th, true);
                        }
                    }
                    if (((ka9) this.b).i0) {
                        ((ka9) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                bi9 bi9Var = (bi9) this.b;
                b64 b64Var = bi9Var.g2;
                int[] iArr = bi9Var.l2;
                zv1 zv1Var = (zv1) b64Var.d;
                iArr[0] = (int) zv1Var.T9;
                iArr[1] = zv1Var.fb;
                if (bi9Var.i2) {
                    M = -bm.M(12.0f);
                    bi9Var.T0(0.0f, bi9Var.l2[0]);
                } else {
                    M = bm.M(12.0f);
                    bi9Var.T0(0.0f, bi9Var.getMeasuredHeight() - bi9Var.l2[1]);
                }
                ((zv1) bi9Var.g2.d).B0.scrollBy(0, M);
                if (bi9Var.h2) {
                    bm.g3(bi9Var.D2);
                    return;
                }
                return;
            case 14:
                ih9 ih9Var = (ih9) this.b;
                ke7 ke7Var2 = ih9Var.j0;
                if (ih9Var.n) {
                    bm.r(ke7Var2);
                    bm.h3(ke7Var2, 4000L);
                    return;
                }
                ih9Var.V = false;
                ih9Var.invalidate();
                return;
            case 15:
                gj9 gj9Var = (gj9) this.b;
                RecyclerView recyclerView = gj9Var.a;
                if (recyclerView != null) {
                    if (gj9Var.g) {
                        recyclerView.scrollBy(0, -gj9Var.i);
                        bm.g3(this);
                        return;
                    } else if (gj9Var.h) {
                        recyclerView.scrollBy(0, gj9Var.i);
                        bm.g3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 16:
                ((qh3) this.b).c();
                return;
            case 17:
                kl9 kl9Var = (kl9) this.b;
                if (kl9Var.f && !kl9Var.E.E) {
                    kl9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    kl9 kl9Var2 = (kl9) this.b;
                    GLES20.glViewport(0, 0, kl9Var2.n, kl9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    v78 v78Var = ((kl9) this.b).E.c;
                    if (v78Var.r != null) {
                        if (v78Var.D != null && v78Var.F != null && v78Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            xna xnaVar = (xna) v78Var.r.get("videoBlur");
                            if (xnaVar != null) {
                                GLES20.glUseProgram(xnaVar.a);
                                GLES20.glUniformMatrix4fv(xnaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(v78Var.y));
                                GLES20.glUniform1f(xnaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(xnaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, v78Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(xnaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                fn0 fn0Var = v78Var.F.m;
                                if (fn0Var != null) {
                                    i2 = fn0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (v78Var.b != null && (v78Var.i instanceof x11)) {
                                    GLES20.glUniform1f(xnaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(xnaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, v78Var.g());
                                } else {
                                    GLES20.glUniform1f(xnaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) v78Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) v78Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (v78Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (v78Var.b != null) {
                            v78Var.n(v78Var.g(), v78Var.b, (1.0f - (v78Var.I * 0.5f)) - (v78Var.J * 0.5f));
                        } else if (v78Var.c != null) {
                            v78Var.o(v78Var.j(), v78Var.g(), v78Var.c, 1.0f);
                        } else {
                            int j = v78Var.j();
                            Map map = v78Var.r;
                            f = 0.5f;
                            if (v78Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            xna xnaVar2 = (xna) map.get(str);
                            if (j != 0 && xnaVar2 != null) {
                                GLES20.glUseProgram(xnaVar2.a);
                                GLES20.glUniformMatrix4fv(xnaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(v78Var.y));
                                GLES20.glUniform1f(xnaVar2.d("alpha"), 1.0f);
                                if (v78Var.G) {
                                    GLES20.glUniform1i(xnaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(xnaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(xnaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, v78Var.l.c());
                                } else {
                                    GLES20.glUniform1i(xnaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) v78Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) v78Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                ehf.a();
                            }
                            i = v78Var.q;
                            if (i != 0 && v78Var.d != null && v78Var.I > 0.0f) {
                                v78Var.o(i, v78Var.g(), v78Var.d, (v78Var.J * f) + (v78Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = v78Var.q;
                        if (i != 0) {
                            v78Var.o(i, v78Var.g(), v78Var.d, (v78Var.J * f) + (v78Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    kl9 kl9Var3 = (kl9) this.b;
                    kl9Var3.b.eglSwapBuffers(kl9Var3.c, kl9Var3.e);
                    ml9 ml9Var = ((kl9) this.b).E;
                    if (!ml9Var.s) {
                        ml9Var.s = true;
                        bm.g3(new j69(this, (byte) 15));
                    }
                    if (!((kl9) this.b).h) {
                        ((kl9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((yp9) this.b).i();
                return;
            case 19:
                hv9 hv9Var = (hv9) this.b;
                OverScroller overScroller = hv9Var.p0;
                if (overScroller != null && hv9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = hv9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = hv9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != hv9Var.g0) {
                        hv9Var.g0 = i4;
                        hv9Var.Y.invalidate();
                    }
                    if (!hv9Var.p0.isFinished()) {
                        hv9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                kv9 kv9Var = (kv9) this.b;
                OverScroller overScroller2 = kv9Var.x0;
                if (overScroller2 != null && kv9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = kv9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = kv9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != kv9Var.e0) {
                        kv9Var.e0 = i4;
                        kv9Var.a0(kv9Var.V, kv9Var.W, kv9Var.X);
                        kv9Var.Y.invalidate();
                    }
                    if (!kv9Var.x0.isFinished()) {
                        kv9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                pv9 pv9Var = (pv9) this.b;
                OverScroller overScroller3 = pv9Var.B0;
                if (overScroller3 != null && pv9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = pv9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = pv9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != pv9Var.l0) {
                        pv9Var.l0 = i4;
                        pv9Var.a0(pv9Var.V, pv9Var.W, pv9Var.X);
                        pv9Var.k0();
                    }
                    if (!pv9Var.B0.isFinished()) {
                        pv9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                c0a c0aVar = (c0a) this.b;
                if (c0aVar.b0 == 5 && (o94Var = c0aVar.X) != null && c0aVar.A) {
                    long k = o94Var.k();
                    long j2 = c0aVar.L;
                    if (k < j2 || k >= c0aVar.M) {
                        c0aVar.X.k1(j2);
                    }
                    c0aVar.d.getClass();
                    c0aVar.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 23:
                c2a c2aVar = (c2a) this.b;
                xo8 xo8Var = c2aVar.e;
                if (xo8Var != null) {
                    if (!c2aVar.b.a(c2aVar.s)) {
                        a2a a2aVar = c2aVar.h;
                        if (a2aVar == null) {
                            a2aVar = new a2a();
                            c2aVar.h = a2aVar;
                        }
                        VideoFrame videoFrame = a2aVar.b;
                        if (videoFrame != null) {
                            xo8Var.onFrame(videoFrame);
                        }
                    }
                    bm.h3(this, 500L);
                    return;
                }
                return;
            case 24:
                b2a b2aVar = (b2a) this.b;
                b2aVar.a();
                if (b2aVar.b) {
                    bm.h3(this, 500L);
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
                        bm.g3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    v5a v5aVar = scrollSlidingTextTabStrip.b;
                    if (v5aVar != null) {
                        v5aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                pda pdaVar = (pda) this.b;
                String str4 = pdaVar.e2;
                if (str4 != null) {
                    pdaVar.W0(pdaVar.i2, str4, false);
                    return;
                }
                return;
            case 27:
                yfa yfaVar = (yfa) this.b;
                yfaVar.a();
                RectF rectF = yfaVar.r;
                yfaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                bm.h3(yfaVar.E, 1000L);
                return;
            case 28:
                mqa mqaVar = (mqa) this.b;
                pg0 pg0Var = mqaVar.b;
                if (pg0Var == null) {
                    pg0Var = new pg0(mqaVar, (byte) 4);
                    mqaVar.b = pg0Var;
                }
                int i11 = mqaVar.c + 1;
                mqaVar.c = i11;
                pg0Var.b = i11;
                mqaVar.postDelayed(pg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            default:
                eva evaVar = (eva) this.b;
                RectF rectF2 = evaVar.s;
                evaVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                bm.h3(evaVar.G, 1000L);
                return;
        }
    }
}
