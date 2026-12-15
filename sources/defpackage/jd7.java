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
public final class jd7 implements Runnable {
    public final byte a;
    public final Object b;

    public jd7(Object obj, byte b) {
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
        r94 r94Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((od7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 1:
                ep7 ep7Var = (ep7) this.b;
                String str2 = ep7Var.a2;
                if (str2 != null) {
                    if (ep7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(ep7Var.a).cancelRequest(ep7Var.d2, true);
                        ep7Var.d2 = -1;
                    }
                    Boolean bool = ep7Var.i2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    o85 o85Var = new o85(ep7Var, str2, (byte) 11);
                    int i5 = ilc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = by2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        by2.r(i5).A(0L, false);
                    }
                    oj7 s1 = oj7.s1(i5);
                    String lowerCase = str2.toLowerCase();
                    String L3 = bm.L3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !wlc.C(X1.id) && !wlc.D(X1))) {
                                String lowerCase2 = wlc.r(X1).toLowerCase();
                                String L32 = bm.L3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !ss9.s(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || ss9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(L3) || lowerCase3.contains(" ".concat(L3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || ss9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(L3) || lowerCase4.contains(" ".concat(L3))) {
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
                    o85Var.a(arrayList);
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
                h74 h74Var = ((dlb) this.b).k0;
                if (h74Var instanceof awb) {
                    ((awb) h74Var).getEditText();
                    return;
                }
                return;
            case 5:
                h68 h68Var = (h68) this.b;
                if (h68Var.n && h68Var.isAttachedToWindow()) {
                    h68Var.d();
                    h68Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                ((w78) this.b).d();
                return;
            case 7:
                hf8 hf8Var = (hf8) this.b;
                if (hf8Var.l1 && hf8Var.C0) {
                    smb smbVar = ((jmb) hf8Var.r1).d;
                    smbVar.l1 = false;
                    smbVar.U();
                    return;
                }
                return;
            case 8:
                fh8 fh8Var = (fh8) this.b;
                TextView textView = fh8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                fh8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(fh8Var.a, property, 1.0f));
                fh8Var.d.setDuration(250L);
                fh8Var.d.setInterpolator(new DecelerateInterpolator());
                fh8Var.d.addListener(new e48(this, (byte) 9));
                fh8Var.d.start();
                return;
            case 9:
                tq8 tq8Var = (tq8) this.b;
                jd7 jd7Var = tq8Var.z0;
                wq8 wq8Var = tq8Var.c0;
                if (wq8Var != null) {
                    EditTextBoldCursor editField = wq8Var.getEditField();
                    if (!tq8Var.V && editField != null && tq8Var.U && !tq8Var.Z && !bm.D && !bm.E && bm.R1()) {
                        editField.requestFocus();
                        bm.H3(editField);
                        bm.r(jd7Var);
                        bm.g3(jd7Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                ot8 ot8Var = (ot8) this.b;
                ArrayList arrayList3 = ot8Var.p3;
                if (ot8Var.w3) {
                    if (!arrayList3.isEmpty() && (T = RecyclerView.T((bv8) o40.h(1, arrayList3))) >= 0 && (m = ot8Var.h3.m(T + 1)) != null) {
                        ot8Var.m3 = false;
                        ot8Var.G1(m, true);
                        ot8Var.B0(0, m.getTop() - ((ot8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), bm.H);
                    }
                    ot8Var.H1();
                    return;
                }
                return;
            case 11:
                n79 n79Var = (n79) this.b;
                n79Var.y = true;
                ValueAnimator valueAnimator = n79Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                n79Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                n79Var.z = ofFloat;
                ofFloat.addUpdateListener(n79Var.b0);
                n79Var.z.setInterpolator(new LinearInterpolator());
                n79Var.z.setDuration(150L);
                n79Var.z.start();
                return;
            case 12:
                p89 p89Var = (p89) this.b;
                CameraView cameraView = p89Var.b;
                if (p89Var.i0 && cameraView != null) {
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
                        Bitmap bitmap = ((p89) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((p89) this.b).l0.getHeight() != height) {
                            ((p89) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((p89) this.b).l0);
                            p89 p89Var2 = (p89) this.b;
                            yt4 f5 = p89.f(p89Var2.l0, p89Var2.j0, p89Var2.k0, p89Var2.P);
                            if (f5 != null) {
                                bm.f3(new zz8(this, f5, (byte) 14));
                                return;
                            }
                        } catch (Throwable th) {
                            cg4.g(th, true);
                        }
                    }
                    if (((p89) this.b).i0) {
                        ((p89) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                gg9 gg9Var = (gg9) this.b;
                d64 d64Var = gg9Var.g2;
                int[] iArr = gg9Var.l2;
                gw1 gw1Var = (gw1) d64Var.d;
                iArr[0] = (int) gw1Var.R9;
                iArr[1] = gw1Var.db;
                if (gg9Var.i2) {
                    M = -bm.M(12.0f);
                    gg9Var.S0(0.0f, gg9Var.l2[0]);
                } else {
                    M = bm.M(12.0f);
                    gg9Var.S0(0.0f, gg9Var.getMeasuredHeight() - gg9Var.l2[1]);
                }
                ((gw1) gg9Var.g2.d).A0.scrollBy(0, M);
                if (gg9Var.h2) {
                    bm.f3(gg9Var.D2);
                    return;
                }
                return;
            case 14:
                nf9 nf9Var = (nf9) this.b;
                jd7 jd7Var2 = nf9Var.j0;
                if (nf9Var.n) {
                    bm.r(jd7Var2);
                    bm.g3(jd7Var2, 4000L);
                    return;
                }
                nf9Var.V = false;
                nf9Var.invalidate();
                return;
            case 15:
                lh9 lh9Var = (lh9) this.b;
                RecyclerView recyclerView = lh9Var.a;
                if (recyclerView != null) {
                    if (lh9Var.g) {
                        recyclerView.scrollBy(0, -lh9Var.i);
                        bm.f3(this);
                        return;
                    } else if (lh9Var.h) {
                        recyclerView.scrollBy(0, lh9Var.i);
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
                pj9 pj9Var = (pj9) this.b;
                if (pj9Var.f && !pj9Var.E.E) {
                    pj9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    pj9 pj9Var2 = (pj9) this.b;
                    GLES20.glViewport(0, 0, pj9Var2.n, pj9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    e68 e68Var = ((pj9) this.b).E.c;
                    if (e68Var.r != null) {
                        if (e68Var.D != null && e68Var.F != null && e68Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            zla zlaVar = (zla) e68Var.r.get("videoBlur");
                            if (zlaVar != null) {
                                GLES20.glUseProgram(zlaVar.a);
                                GLES20.glUniformMatrix4fv(zlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(e68Var.y));
                                GLES20.glUniform1f(zlaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(zlaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, e68Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(zlaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                hn0 hn0Var = e68Var.F.m;
                                if (hn0Var != null) {
                                    i2 = hn0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (e68Var.b != null && (e68Var.i instanceof a21)) {
                                    GLES20.glUniform1f(zlaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(zlaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, e68Var.g());
                                } else {
                                    GLES20.glUniform1f(zlaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) e68Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) e68Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (e68Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (e68Var.b != null) {
                            e68Var.n(e68Var.g(), e68Var.b, (1.0f - (e68Var.I * 0.5f)) - (e68Var.J * 0.5f));
                        } else if (e68Var.c != null) {
                            e68Var.o(e68Var.j(), e68Var.g(), e68Var.c, 1.0f);
                        } else {
                            int j = e68Var.j();
                            Map map = e68Var.r;
                            f = 0.5f;
                            if (e68Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            zla zlaVar2 = (zla) map.get(str);
                            if (j != 0 && zlaVar2 != null) {
                                GLES20.glUseProgram(zlaVar2.a);
                                GLES20.glUniformMatrix4fv(zlaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(e68Var.y));
                                GLES20.glUniform1f(zlaVar2.d("alpha"), 1.0f);
                                if (e68Var.G) {
                                    GLES20.glUniform1i(zlaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(zlaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(zlaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, e68Var.l.c());
                                } else {
                                    GLES20.glUniform1i(zlaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) e68Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) e68Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                ydf.a();
                            }
                            i = e68Var.q;
                            if (i != 0 && e68Var.d != null && e68Var.I > 0.0f) {
                                e68Var.o(i, e68Var.g(), e68Var.d, (e68Var.J * f) + (e68Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = e68Var.q;
                        if (i != 0) {
                            e68Var.o(i, e68Var.g(), e68Var.d, (e68Var.J * f) + (e68Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    pj9 pj9Var3 = (pj9) this.b;
                    pj9Var3.b.eglSwapBuffers(pj9Var3.c, pj9Var3.e);
                    rj9 rj9Var = ((pj9) this.b).E;
                    if (!rj9Var.s) {
                        rj9Var.s = true;
                        bm.f3(new j49(this, (byte) 17));
                    }
                    if (!((pj9) this.b).h) {
                        ((pj9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((do9) this.b).h();
                return;
            case 19:
                mt9 mt9Var = (mt9) this.b;
                OverScroller overScroller = mt9Var.p0;
                if (overScroller != null && mt9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = mt9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = mt9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != mt9Var.g0) {
                        mt9Var.g0 = i4;
                        mt9Var.Y.invalidate();
                    }
                    if (!mt9Var.p0.isFinished()) {
                        mt9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                pt9 pt9Var = (pt9) this.b;
                OverScroller overScroller2 = pt9Var.x0;
                if (overScroller2 != null && pt9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = pt9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = pt9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != pt9Var.e0) {
                        pt9Var.e0 = i4;
                        pt9Var.a0(pt9Var.V, pt9Var.W, pt9Var.X);
                        pt9Var.Y.invalidate();
                    }
                    if (!pt9Var.x0.isFinished()) {
                        pt9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ut9 ut9Var = (ut9) this.b;
                OverScroller overScroller3 = ut9Var.B0;
                if (overScroller3 != null && ut9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = ut9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = ut9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != ut9Var.l0) {
                        ut9Var.l0 = i4;
                        ut9Var.a0(ut9Var.V, ut9Var.W, ut9Var.X);
                        ut9Var.Y.invalidate();
                    }
                    if (!ut9Var.B0.isFinished()) {
                        ut9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                iy9 iy9Var = (iy9) this.b;
                if (iy9Var.b0 == 5 && (r94Var = iy9Var.X) != null && iy9Var.A) {
                    long n = r94Var.n();
                    long j2 = iy9Var.L;
                    if (n < j2 || n >= iy9Var.M) {
                        iy9Var.X.k1(j2);
                    }
                    iy9Var.d.getClass();
                    iy9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 23:
                j0a j0aVar = (j0a) this.b;
                hn8 hn8Var = j0aVar.e;
                if (hn8Var != null) {
                    if (!j0aVar.b.a(j0aVar.s)) {
                        h0a h0aVar = j0aVar.h;
                        if (h0aVar == null) {
                            h0aVar = new h0a();
                            j0aVar.h = h0aVar;
                        }
                        VideoFrame videoFrame = h0aVar.b;
                        if (videoFrame != null) {
                            hn8Var.onFrame(videoFrame);
                        }
                    }
                    bm.g3(this, 500L);
                    return;
                }
                return;
            case 24:
                i0a i0aVar = (i0a) this.b;
                i0aVar.a();
                if (i0aVar.b) {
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
                    b4a b4aVar = scrollSlidingTextTabStrip.b;
                    if (b4aVar != null) {
                        b4aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                uba ubaVar = (uba) this.b;
                String str4 = ubaVar.e2;
                if (str4 != null) {
                    ubaVar.V0(ubaVar.i2, str4, false);
                    return;
                }
                return;
            case 27:
                cea ceaVar = (cea) this.b;
                ceaVar.a();
                RectF rectF = ceaVar.r;
                ceaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                bm.g3(ceaVar.E, 1000L);
                return;
            case 28:
                ooa ooaVar = (ooa) this.b;
                pg0 pg0Var = ooaVar.b;
                if (pg0Var == null) {
                    pg0Var = new pg0(ooaVar, (byte) 4);
                    ooaVar.b = pg0Var;
                }
                int i11 = ooaVar.c + 1;
                ooaVar.c = i11;
                pg0Var.b = i11;
                ooaVar.postDelayed(pg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            default:
                nta ntaVar = (nta) this.b;
                RectF rectF2 = ntaVar.s;
                ntaVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                bm.g3(ntaVar.G, 1000L);
                return;
        }
    }
}
