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
public final class dd7 implements Runnable {
    public final byte a;
    public final Object b;

    public dd7(Object obj, byte b) {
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
        o94 o94Var;
        float f2 = 0.0f;
        int i3 = 2;
        boolean z = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ((id7) this.b).U.animate().alpha(1.0f).setDuration(230L);
                return;
            case 1:
                yo7 yo7Var = (yo7) this.b;
                String str2 = yo7Var.a2;
                if (str2 != null) {
                    if (yo7Var.d2 >= 0) {
                        ConnectionsManager.getInstance(yo7Var.a).cancelRequest(yo7Var.d2, true);
                        yo7Var.d2 = -1;
                    }
                    Boolean bool = yo7Var.i2;
                    z = (bool == null || !bool.booleanValue()) ? false : false;
                    j85 j85Var = new j85(yo7Var, str2, (byte) 11);
                    int i5 = wkc.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = by2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        by2.r(i5).A(0L, false);
                    }
                    ij7 s1 = ij7.s1(i5);
                    String lowerCase = str2.toLowerCase();
                    String L3 = bm.L3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (X1 = s1.X1(Long.valueOf(tL_contact.user_id))) != null && ((z || !X1.bot) && !klc.C(X1.id) && !klc.D(X1))) {
                                String lowerCase2 = klc.r(X1).toLowerCase();
                                String L32 = bm.L3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !ms9.s(" ", lowerCase, lowerCase2) && !L32.startsWith(L3) && !L32.contains(" ".concat(L3))) {
                                    if (X1.usernames != null) {
                                        for (int i7 = 0; i7 < X1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = X1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || ms9.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(L3) || lowerCase3.contains(" ".concat(L3))) {
                                                    arrayList.add(X1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = X1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || ms9.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(L3) || lowerCase4.contains(" ".concat(L3))) {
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
                    j85Var.a(arrayList);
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
                e74 e74Var = ((rkb) this.b).k0;
                if (e74Var instanceof pvb) {
                    ((pvb) e74Var).getEditText();
                    return;
                }
                return;
            case 5:
                b68 b68Var = (b68) this.b;
                if (b68Var.n && b68Var.isAttachedToWindow()) {
                    b68Var.d();
                    b68Var.postOnAnimation(this);
                    return;
                }
                return;
            case 6:
                ((q78) this.b).d();
                return;
            case 7:
                bf8 bf8Var = (bf8) this.b;
                if (bf8Var.l1 && bf8Var.C0) {
                    gmb gmbVar = ((xlb) bf8Var.r1).d;
                    gmbVar.l1 = false;
                    gmbVar.U();
                    return;
                }
                return;
            case 8:
                zg8 zg8Var = (zg8) this.b;
                TextView textView = zg8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                zg8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(zg8Var.a, property, 1.0f));
                zg8Var.d.setDuration(250L);
                zg8Var.d.setInterpolator(new DecelerateInterpolator());
                zg8Var.d.addListener(new x38(this, (byte) 9));
                zg8Var.d.start();
                return;
            case 9:
                nq8 nq8Var = (nq8) this.b;
                dd7 dd7Var = nq8Var.z0;
                qq8 qq8Var = nq8Var.c0;
                if (qq8Var != null) {
                    EditTextBoldCursor editField = qq8Var.getEditField();
                    if (!nq8Var.V && editField != null && nq8Var.U && !nq8Var.Z && !bm.D && !bm.E && bm.R1()) {
                        editField.requestFocus();
                        bm.H3(editField);
                        bm.r(dd7Var);
                        bm.g3(dd7Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                it8 it8Var = (it8) this.b;
                ArrayList arrayList3 = it8Var.p3;
                if (it8Var.w3) {
                    if (!arrayList3.isEmpty() && (T = RecyclerView.T((vu8) o40.h(1, arrayList3))) >= 0 && (m = it8Var.h3.m(T + 1)) != null) {
                        it8Var.m3 = false;
                        it8Var.G1(m, true);
                        it8Var.B0(0, m.getTop() - ((it8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), bm.H);
                    }
                    it8Var.H1();
                    return;
                }
                return;
            case 11:
                h79 h79Var = (h79) this.b;
                h79Var.y = true;
                ValueAnimator valueAnimator = h79Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                h79Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                h79Var.z = ofFloat;
                ofFloat.addUpdateListener(h79Var.b0);
                h79Var.z.setInterpolator(new LinearInterpolator());
                h79Var.z.setDuration(150L);
                h79Var.z.start();
                return;
            case 12:
                j89 j89Var = (j89) this.b;
                CameraView cameraView = j89Var.b;
                if (j89Var.i0 && cameraView != null) {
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
                        Bitmap bitmap = ((j89) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((j89) this.b).l0.getHeight() != height) {
                            ((j89) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((j89) this.b).l0);
                            j89 j89Var2 = (j89) this.b;
                            vt4 f5 = j89.f(j89Var2.l0, j89Var2.j0, j89Var2.k0, j89Var2.P);
                            if (f5 != null) {
                                bm.f3(new j09(this, f5, (byte) 13));
                                return;
                            }
                        } catch (Throwable th) {
                            zf4.g(th, true);
                        }
                    }
                    if (((j89) this.b).i0) {
                        ((j89) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                ag9 ag9Var = (ag9) this.b;
                a64 a64Var = ag9Var.g2;
                int[] iArr = ag9Var.l2;
                gw1 gw1Var = (gw1) a64Var.d;
                iArr[0] = (int) gw1Var.R9;
                iArr[1] = gw1Var.db;
                if (ag9Var.i2) {
                    M = -bm.M(12.0f);
                    ag9Var.S0(0.0f, ag9Var.l2[0]);
                } else {
                    M = bm.M(12.0f);
                    ag9Var.S0(0.0f, ag9Var.getMeasuredHeight() - ag9Var.l2[1]);
                }
                ((gw1) ag9Var.g2.d).A0.scrollBy(0, M);
                if (ag9Var.h2) {
                    bm.f3(ag9Var.D2);
                    return;
                }
                return;
            case 14:
                hf9 hf9Var = (hf9) this.b;
                dd7 dd7Var2 = hf9Var.j0;
                if (hf9Var.n) {
                    bm.r(dd7Var2);
                    bm.g3(dd7Var2, 4000L);
                    return;
                }
                hf9Var.V = false;
                hf9Var.invalidate();
                return;
            case 15:
                fh9 fh9Var = (fh9) this.b;
                RecyclerView recyclerView = fh9Var.a;
                if (recyclerView != null) {
                    if (fh9Var.g) {
                        recyclerView.scrollBy(0, -fh9Var.i);
                        bm.f3(this);
                        return;
                    } else if (fh9Var.h) {
                        recyclerView.scrollBy(0, fh9Var.i);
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
                jj9 jj9Var = (jj9) this.b;
                if (jj9Var.f && !jj9Var.E.E) {
                    jj9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    jj9 jj9Var2 = (jj9) this.b;
                    GLES20.glViewport(0, 0, jj9Var2.n, jj9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    y58 y58Var = ((jj9) this.b).E.c;
                    if (y58Var.r != null) {
                        if (y58Var.D != null && y58Var.F != null && y58Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            tla tlaVar = (tla) y58Var.r.get("videoBlur");
                            if (tlaVar != null) {
                                GLES20.glUseProgram(tlaVar.a);
                                GLES20.glUniformMatrix4fv(tlaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(y58Var.y));
                                GLES20.glUniform1f(tlaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(tlaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, y58Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(tlaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                hn0 hn0Var = y58Var.F.m;
                                if (hn0Var != null) {
                                    i2 = hn0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (y58Var.b != null && (y58Var.i instanceof a21)) {
                                    GLES20.glUniform1f(tlaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(tlaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, y58Var.g());
                                } else {
                                    GLES20.glUniform1f(tlaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) y58Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) y58Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (y58Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (y58Var.b != null) {
                            y58Var.n(y58Var.g(), y58Var.b, (1.0f - (y58Var.I * 0.5f)) - (y58Var.J * 0.5f));
                        } else if (y58Var.c != null) {
                            y58Var.o(y58Var.j(), y58Var.g(), y58Var.c, 1.0f);
                        } else {
                            int j = y58Var.j();
                            Map map = y58Var.r;
                            f = 0.5f;
                            if (y58Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            tla tlaVar2 = (tla) map.get(str);
                            if (j != 0 && tlaVar2 != null) {
                                GLES20.glUseProgram(tlaVar2.a);
                                GLES20.glUniformMatrix4fv(tlaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(y58Var.y));
                                GLES20.glUniform1f(tlaVar2.d("alpha"), 1.0f);
                                if (y58Var.G) {
                                    GLES20.glUniform1i(tlaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(tlaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(tlaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, y58Var.l.c());
                                } else {
                                    GLES20.glUniform1i(tlaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) y58Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) y58Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                kdf.a();
                            }
                            i = y58Var.q;
                            if (i != 0 && y58Var.d != null && y58Var.I > 0.0f) {
                                y58Var.o(i, y58Var.g(), y58Var.d, (y58Var.J * f) + (y58Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = y58Var.q;
                        if (i != 0) {
                            y58Var.o(i, y58Var.g(), y58Var.d, (y58Var.J * f) + (y58Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    jj9 jj9Var3 = (jj9) this.b;
                    jj9Var3.b.eglSwapBuffers(jj9Var3.c, jj9Var3.e);
                    lj9 lj9Var = ((jj9) this.b).E;
                    if (!lj9Var.s) {
                        lj9Var.s = true;
                        bm.f3(new f49(this, (byte) 16));
                    }
                    if (!((jj9) this.b).h) {
                        ((jj9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 18:
                ((xn9) this.b).h();
                return;
            case 19:
                gt9 gt9Var = (gt9) this.b;
                OverScroller overScroller = gt9Var.p0;
                if (overScroller != null && gt9Var.Y != null && overScroller.computeScrollOffset()) {
                    int currX = gt9Var.p0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = gt9Var.f0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != gt9Var.g0) {
                        gt9Var.g0 = i4;
                        gt9Var.Y.invalidate();
                    }
                    if (!gt9Var.p0.isFinished()) {
                        gt9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                jt9 jt9Var = (jt9) this.b;
                OverScroller overScroller2 = jt9Var.x0;
                if (overScroller2 != null && jt9Var.Y != null && overScroller2.computeScrollOffset()) {
                    int currX2 = jt9Var.x0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = jt9Var.d0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != jt9Var.e0) {
                        jt9Var.e0 = i4;
                        jt9Var.a0(jt9Var.V, jt9Var.W, jt9Var.X);
                        jt9Var.Y.invalidate();
                    }
                    if (!jt9Var.x0.isFinished()) {
                        jt9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                ot9 ot9Var = (ot9) this.b;
                OverScroller overScroller3 = ot9Var.B0;
                if (overScroller3 != null && ot9Var.Y != null && overScroller3.computeScrollOffset()) {
                    int currX3 = ot9Var.B0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = ot9Var.k0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != ot9Var.l0) {
                        ot9Var.l0 = i4;
                        ot9Var.a0(ot9Var.V, ot9Var.W, ot9Var.X);
                        ot9Var.Y.invalidate();
                    }
                    if (!ot9Var.B0.isFinished()) {
                        ot9Var.Y.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 22:
                cy9 cy9Var = (cy9) this.b;
                if (cy9Var.b0 == 5 && (o94Var = cy9Var.X) != null && cy9Var.A) {
                    long n = o94Var.n();
                    long j2 = cy9Var.L;
                    if (n < j2 || n >= cy9Var.M) {
                        cy9Var.X.k1(j2);
                    }
                    cy9Var.d.getClass();
                    cy9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 23:
                d0a d0aVar = (d0a) this.b;
                bn8 bn8Var = d0aVar.e;
                if (bn8Var != null) {
                    if (!d0aVar.b.a(d0aVar.s)) {
                        b0a b0aVar = d0aVar.h;
                        if (b0aVar == null) {
                            b0aVar = new b0a();
                            d0aVar.h = b0aVar;
                        }
                        VideoFrame videoFrame = b0aVar.b;
                        if (videoFrame != null) {
                            bn8Var.onFrame(videoFrame);
                        }
                    }
                    bm.g3(this, 500L);
                    return;
                }
                return;
            case 24:
                c0a c0aVar = (c0a) this.b;
                c0aVar.a();
                if (c0aVar.b) {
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
                    v3a v3aVar = scrollSlidingTextTabStrip.b;
                    if (v3aVar != null) {
                        v3aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                oba obaVar = (oba) this.b;
                String str4 = obaVar.e2;
                if (str4 != null) {
                    obaVar.V0(obaVar.i2, str4, false);
                    return;
                }
                return;
            case 27:
                wda wdaVar = (wda) this.b;
                wdaVar.a();
                RectF rectF = wdaVar.r;
                wdaVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                bm.g3(wdaVar.E, 1000L);
                return;
            case 28:
                ioa ioaVar = (ioa) this.b;
                pg0 pg0Var = ioaVar.b;
                if (pg0Var == null) {
                    pg0Var = new pg0(ioaVar, (byte) 4);
                    ioaVar.b = pg0Var;
                }
                int i11 = ioaVar.c + 1;
                ioaVar.c = i11;
                pg0Var.b = i11;
                ioaVar.postDelayed(pg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            default:
                hta htaVar = (hta) this.b;
                RectF rectF2 = htaVar.s;
                htaVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                bm.g3(htaVar.G, 1000L);
                return;
        }
    }
}
