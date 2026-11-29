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
import android.view.ViewPropertyAnimator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraView;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.telegram.ui.Components.ShutterButton;
import org.telegram.ui.LaunchActivity;
import org.webrtc.VideoFrame;
public final class pk7 implements Runnable {
    public final byte a;
    public final Object b;

    public pk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final void run() {
        TLRPC.User Y1;
        int S;
        View m;
        int L;
        float f;
        String str;
        int i;
        int i2;
        v74 v74Var;
        boolean z;
        boolean z2;
        float f2 = 1.0f;
        int i3 = 2;
        boolean z3 = true;
        int i4 = 0;
        switch (this.a) {
            case 0:
                uk7 uk7Var = (uk7) this.b;
                String str2 = uk7Var.e2;
                if (str2 != null) {
                    if (uk7Var.h2 >= 0) {
                        ConnectionsManager.getInstance(uk7Var.a).cancelRequest(uk7Var.h2, true);
                        uk7Var.h2 = -1;
                    }
                    Boolean bool = uk7Var.m2;
                    z3 = (bool == null || !bool.booleanValue()) ? false : false;
                    i45 i45Var = new i45(uk7Var, str2, (byte) 9);
                    int i5 = aec.t0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = rw2.r(i5).f0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        rw2.r(i5).A(0L, false);
                    }
                    ye7 t1 = ye7.t1(i5);
                    String lowerCase = str2.toLowerCase();
                    String I3 = hm.I3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i6 = 0; i6 < arrayList2.size(); i6++) {
                            TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList2.get(i6);
                            if (tL_contact != null && (Y1 = t1.Y1(Long.valueOf(tL_contact.user_id))) != null && ((z3 || !Y1.bot) && !nec.C(Y1.id) && !nec.D(Y1))) {
                                String lowerCase2 = nec.r(Y1).toLowerCase();
                                String I32 = hm.I3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !mk9.t(" ", lowerCase, lowerCase2) && !I32.startsWith(I3) && !I32.contains(" ".concat(I3))) {
                                    if (Y1.usernames != null) {
                                        for (int i7 = 0; i7 < Y1.usernames.size(); i7++) {
                                            TLRPC.TL_username tL_username = Y1.usernames.get(i7);
                                            if (tL_username != null && tL_username.active) {
                                                String lowerCase3 = tL_username.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || mk9.t("_", lowerCase, lowerCase3) || lowerCase3.startsWith(I3) || lowerCase3.contains(" ".concat(I3))) {
                                                    arrayList.add(Y1);
                                                }
                                            }
                                        }
                                    } else {
                                        String str3 = Y1.username;
                                        if (str3 != null) {
                                            String lowerCase4 = str3.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || mk9.t("_", lowerCase, lowerCase4) || lowerCase4.startsWith(I3) || lowerCase4.contains(" ".concat(I3))) {
                                                arrayList.add(Y1);
                                            }
                                        }
                                    }
                                } else {
                                    arrayList.add(Y1);
                                }
                            }
                        }
                    }
                    i45Var.a(arrayList);
                    return;
                }
                return;
            case 1:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.z().v0 != null) {
                    if (MediaController.z().v0.j0 == -9223372036854775807L) {
                        hm.d3(this, 500L);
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
                    if (MediaController.z().G()) {
                        f2 = 0.0f;
                    }
                    remoteControlClient.setPlaybackState(i3, max, f2);
                    return;
                }
                return;
            case 2:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 3:
                m54 m54Var = ((wdb) this.b).z0;
                if (m54Var instanceof tob) {
                    ((tob) m54Var).getEditText();
                    return;
                }
                return;
            case 4:
                zz7 zz7Var = (zz7) this.b;
                if (zz7Var.n && zz7Var.isAttachedToWindow()) {
                    zz7Var.d();
                    zz7Var.postOnAnimation(this);
                    return;
                }
                return;
            case 5:
                ((o18) this.b).d();
                return;
            case 6:
                x88 x88Var = (x88) this.b;
                if (x88Var.A1 && x88Var.R0) {
                    lfb lfbVar = ((cfb) x88Var.G1).d;
                    lfbVar.l1 = false;
                    lfbVar.U();
                    return;
                }
                return;
            case 7:
                wa8 wa8Var = (wa8) this.b;
                TextView textView = wa8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                wa8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(wa8Var.a, property, 1.0f));
                wa8Var.d.setDuration(250L);
                wa8Var.d.setInterpolator(new DecelerateInterpolator());
                wa8Var.d.addListener(new t88(this, (byte) 2));
                wa8Var.d.start();
                return;
            case 8:
                ik8 ik8Var = (ik8) this.b;
                pk7 pk7Var = ik8Var.z0;
                lk8 lk8Var = ik8Var.c0;
                if (lk8Var != null) {
                    EditTextBoldCursor editField = lk8Var.getEditField();
                    if (!ik8Var.V && editField != null && ik8Var.U && !ik8Var.Z && !hm.D && !hm.E && hm.O1()) {
                        editField.requestFocus();
                        hm.E3(editField);
                        hm.r(pk7Var);
                        hm.d3(pk7Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                dn8 dn8Var = (dn8) this.b;
                ArrayList arrayList3 = dn8Var.o3;
                if (dn8Var.v3) {
                    if (!arrayList3.isEmpty() && (S = RecyclerView.S((po8) b10.g(1, arrayList3))) >= 0 && (m = dn8Var.g3.m(S + 1)) != null) {
                        dn8Var.l3 = false;
                        dn8Var.B1(m, true);
                        dn8Var.y0(0, m.getTop() - ((dn8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), hm.H);
                    }
                    dn8Var.C1();
                    return;
                }
                return;
            case 10:
                u09 u09Var = (u09) this.b;
                u09Var.y = true;
                ValueAnimator valueAnimator = u09Var.z;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                u09Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                u09Var.z = ofFloat;
                ofFloat.addUpdateListener(u09Var.b0);
                u09Var.z.setInterpolator(new LinearInterpolator());
                u09Var.z.setDuration(150L);
                u09Var.z.start();
                return;
            case 11:
                y19 y19Var = (y19) this.b;
                CameraView cameraView = y19Var.b;
                if (y19Var.i0 && cameraView != null) {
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
                        Bitmap bitmap = ((y19) this.b).l0;
                        if (bitmap == null || bitmap.getWidth() != width || ((y19) this.b).l0.getHeight() != height) {
                            ((y19) this.b).l0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((y19) this.b).l0);
                            y19 y19Var2 = (y19) this.b;
                            pk4 f5 = y19.f(y19Var2.l0, y19Var2.j0, y19Var2.k0, y19Var2.P);
                            if (f5 != null) {
                                hm.c3(new lr8(this, f5, (byte) 26));
                                return;
                            }
                        } catch (Throwable th) {
                            fd4.g(th, true);
                        }
                    }
                    if (((y19) this.b).i0) {
                        ((y19) this.b).h0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                u99 u99Var = (u99) this.b;
                h44 h44Var = u99Var.g2;
                int[] iArr = u99Var.l2;
                zv1 zv1Var = (zv1) h44Var.d;
                iArr[0] = (int) zv1Var.Q9;
                iArr[1] = zv1Var.Za;
                if (u99Var.i2) {
                    L = -hm.L(12.0f);
                    u99Var.O0(0.0f, u99Var.l2[0]);
                } else {
                    L = hm.L(12.0f);
                    u99Var.O0(0.0f, u99Var.getMeasuredHeight() - u99Var.l2[1]);
                }
                ((zv1) u99Var.g2.d).A0.scrollBy(0, L);
                if (u99Var.h2) {
                    hm.c3(u99Var.D2);
                    return;
                }
                return;
            case 13:
                b99 b99Var = (b99) this.b;
                pk7 pk7Var2 = b99Var.j0;
                if (b99Var.n) {
                    hm.r(pk7Var2);
                    hm.d3(pk7Var2, 4000L);
                    return;
                }
                b99Var.V = false;
                b99Var.invalidate();
                return;
            case 14:
                bb9 bb9Var = (bb9) this.b;
                RecyclerView recyclerView = bb9Var.a;
                if (recyclerView != null) {
                    if (bb9Var.g) {
                        recyclerView.scrollBy(0, -bb9Var.i);
                        hm.c3(this);
                        return;
                    } else if (bb9Var.h) {
                        recyclerView.scrollBy(0, bb9Var.i);
                        hm.c3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 15:
                ((gg3) this.b).c();
                return;
            case 16:
                fd9 fd9Var = (fd9) this.b;
                if (fd9Var.f && !fd9Var.E.E) {
                    fd9Var.a();
                    GLES20.glBindFramebuffer(36160, 0);
                    fd9 fd9Var2 = (fd9) this.b;
                    GLES20.glViewport(0, 0, fd9Var2.n, fd9Var2.r);
                    GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                    GLES20.glClear(16384);
                    wz7 wz7Var = ((fd9) this.b).E.c;
                    if (wz7Var.r != null) {
                        if (wz7Var.D != null && wz7Var.F != null && wz7Var.E) {
                            GLES20.glBindFramebuffer(36160, 0);
                            ifa ifaVar = (ifa) wz7Var.r.get("videoBlur");
                            if (ifaVar != null) {
                                GLES20.glUseProgram(ifaVar.a);
                                GLES20.glUniformMatrix4fv(ifaVar.d("mvpMatrix"), 1, false, FloatBuffer.wrap(wz7Var.y));
                                GLES20.glUniform1f(ifaVar.d("flipy"), 0.0f);
                                GLES20.glUniform1i(ifaVar.d("texture"), 0);
                                GLES20.glActiveTexture(33984);
                                GLES20.glBindTexture(3553, wz7Var.D.c());
                                GLES20.glTexParameteri(3553, 10241, 9729);
                                GLES20.glUniform1i(ifaVar.d("blured"), 1);
                                GLES20.glActiveTexture(33985);
                                ym0 ym0Var = wz7Var.F.m;
                                if (ym0Var != null) {
                                    i2 = ym0Var.s[2];
                                } else {
                                    i2 = -1;
                                }
                                GLES20.glBindTexture(3553, i2);
                                if (wz7Var.b != null && (wz7Var.i instanceof r11)) {
                                    GLES20.glUniform1f(ifaVar.d("eraser"), 1.0f);
                                    GLES20.glUniform1i(ifaVar.d("mask"), 2);
                                    GLES20.glActiveTexture(33986);
                                    GLES20.glBindTexture(3553, wz7Var.g());
                                } else {
                                    GLES20.glUniform1f(ifaVar.d("eraser"), 0.0f);
                                }
                                GLES20.glBlendFunc(1, 0);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) wz7Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) wz7Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                synchronized (wz7Var.F.h) {
                                    GLES20.glDrawArrays(5, 0, 4);
                                }
                            }
                        }
                        if (wz7Var.b != null) {
                            wz7Var.n(wz7Var.g(), wz7Var.b, (1.0f - (wz7Var.I * 0.5f)) - (wz7Var.J * 0.5f));
                        } else if (wz7Var.c != null) {
                            wz7Var.o(wz7Var.j(), wz7Var.g(), wz7Var.c, 1.0f);
                        } else {
                            int j = wz7Var.j();
                            Map map = wz7Var.r;
                            f = 0.5f;
                            if (wz7Var.G) {
                                str = "maskingBlit";
                            } else {
                                str = "blit";
                            }
                            ifa ifaVar2 = (ifa) map.get(str);
                            if (j != 0 && ifaVar2 != null) {
                                GLES20.glUseProgram(ifaVar2.a);
                                GLES20.glUniformMatrix4fv(ifaVar2.d("mvpMatrix"), 1, false, FloatBuffer.wrap(wz7Var.y));
                                GLES20.glUniform1f(ifaVar2.d("alpha"), 1.0f);
                                if (wz7Var.G) {
                                    GLES20.glUniform1i(ifaVar2.d("texture"), 1);
                                    GLES20.glUniform1i(ifaVar2.d("mask"), 0);
                                    GLES20.glUniform1f(ifaVar2.d("preview"), 0.4f);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                    GLES20.glActiveTexture(33985);
                                    GLES20.glBindTexture(3553, wz7Var.l.c());
                                } else {
                                    GLES20.glUniform1i(ifaVar2.d("texture"), 0);
                                    GLES20.glActiveTexture(33984);
                                    GLES20.glBindTexture(3553, j);
                                }
                                GLES20.glBlendFunc(1, 771);
                                GLES20.glVertexAttribPointer(0, 2, 5126, false, 8, (Buffer) wz7Var.m);
                                GLES20.glEnableVertexAttribArray(0);
                                GLES20.glVertexAttribPointer(1, 2, 5126, false, 8, (Buffer) wz7Var.n);
                                GLES20.glEnableVertexAttribArray(1);
                                GLES20.glDrawArrays(5, 0, 4);
                                u5f.a();
                            }
                            i = wz7Var.q;
                            if (i != 0 && wz7Var.d != null && wz7Var.I > 0.0f) {
                                wz7Var.o(i, wz7Var.g(), wz7Var.d, (wz7Var.J * f) + (wz7Var.I * f));
                            }
                        }
                        f = 0.5f;
                        i = wz7Var.q;
                        if (i != 0) {
                            wz7Var.o(i, wz7Var.g(), wz7Var.d, (wz7Var.J * f) + (wz7Var.I * f));
                        }
                    }
                    GLES20.glBlendFunc(1, 771);
                    fd9 fd9Var3 = (fd9) this.b;
                    fd9Var3.b.eglSwapBuffers(fd9Var3.c, fd9Var3.e);
                    hd9 hd9Var = ((fd9) this.b).E;
                    if (!hd9Var.s) {
                        hd9Var.s = true;
                        hm.c3(new j89(this, (byte) 4));
                    }
                    if (!((fd9) this.b).h) {
                        ((fd9) this.b).h = true;
                        return;
                    }
                    return;
                }
                return;
            case 17:
                ((xh9) this.b).i();
                return;
            case 18:
                gn9 gn9Var = (gn9) this.b;
                OverScroller overScroller = gn9Var.n0;
                if (overScroller != null && gn9Var.W != null && overScroller.computeScrollOffset()) {
                    int currX = gn9Var.n0.getCurrX();
                    if (currX >= 0) {
                        i4 = currX;
                    }
                    int i8 = gn9Var.d0;
                    if (i4 > i8) {
                        i4 = i8;
                    }
                    if (i4 != gn9Var.e0) {
                        gn9Var.e0 = i4;
                        gn9Var.W.invalidate();
                    }
                    if (!gn9Var.n0.isFinished()) {
                        gn9Var.W.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 19:
                jn9 jn9Var = (jn9) this.b;
                OverScroller overScroller2 = jn9Var.v0;
                if (overScroller2 != null && jn9Var.W != null && overScroller2.computeScrollOffset()) {
                    int currX2 = jn9Var.v0.getCurrX();
                    if (currX2 >= 0) {
                        i4 = currX2;
                    }
                    int i9 = jn9Var.b0;
                    if (i4 > i9) {
                        i4 = i9;
                    }
                    if (i4 != jn9Var.c0) {
                        jn9Var.c0 = i4;
                        jn9Var.Y(jn9Var.T, jn9Var.U, jn9Var.V);
                        jn9Var.W.invalidate();
                    }
                    if (!jn9Var.v0.isFinished()) {
                        jn9Var.W.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 20:
                on9 on9Var = (on9) this.b;
                OverScroller overScroller3 = on9Var.z0;
                if (overScroller3 != null && on9Var.W != null && overScroller3.computeScrollOffset()) {
                    int currX3 = on9Var.z0.getCurrX();
                    if (currX3 >= 0) {
                        i4 = currX3;
                    }
                    int i10 = on9Var.i0;
                    if (i4 > i10) {
                        i4 = i10;
                    }
                    if (i4 != on9Var.j0) {
                        on9Var.j0 = i4;
                        on9Var.Y(on9Var.T, on9Var.U, on9Var.V);
                        on9Var.W.invalidate();
                    }
                    if (!on9Var.z0.isFinished()) {
                        on9Var.W.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 21:
                bs9 bs9Var = (bs9) this.b;
                if (bs9Var.b0 == 5 && (v74Var = bs9Var.X) != null && bs9Var.A) {
                    long k = v74Var.k();
                    long j2 = bs9Var.L;
                    if (k < j2 || k >= bs9Var.M) {
                        bs9Var.X.k1(j2);
                    }
                    bs9Var.d.getClass();
                    bs9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 22:
                bu9 bu9Var = (bu9) this.b;
                vg8 vg8Var = bu9Var.e;
                if (vg8Var != null) {
                    if (!bu9Var.b.a(bu9Var.s)) {
                        zt9 zt9Var = bu9Var.h;
                        if (zt9Var == null) {
                            zt9Var = new zt9();
                            bu9Var.h = zt9Var;
                        }
                        VideoFrame videoFrame = zt9Var.b;
                        if (videoFrame != null) {
                            vg8Var.onFrame(videoFrame);
                        }
                    }
                    hm.d3(this, 500L);
                    return;
                }
                return;
            case 23:
                au9 au9Var = (au9) this.b;
                au9Var.a();
                if (au9Var.b) {
                    hm.d3(this, 500L);
                    return;
                }
                return;
            case 24:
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
                        hm.c3(scrollSlidingTextTabStrip.e0);
                        return;
                    }
                    scrollSlidingTextTabStrip.I = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    tx9 tx9Var = scrollSlidingTextTabStrip.b;
                    if (tx9Var != null) {
                        tx9Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                l5a l5aVar = (l5a) this.b;
                String str4 = l5aVar.i2;
                if (str4 != null) {
                    l5aVar.b1(l5aVar.m2, str4, false);
                    return;
                }
                return;
            case 26:
                t7a t7aVar = (t7a) this.b;
                t7aVar.a();
                RectF rectF = t7aVar.r;
                t7aVar.invalidate(((int) rectF.left) - 5, ((int) rectF.top) - 5, ((int) rectF.right) + 5, ((int) rectF.bottom) + 5);
                hm.d3(t7aVar.E, 1000L);
                return;
            case 27:
                wha whaVar = (wha) this.b;
                gg0 gg0Var = whaVar.b;
                if (gg0Var == null) {
                    gg0Var = new gg0(whaVar, (byte) 4);
                    whaVar.b = gg0Var;
                }
                int i11 = whaVar.c + 1;
                whaVar.c = i11;
                gg0Var.b = i11;
                whaVar.postDelayed(gg0Var, ViewConfiguration.getLongPressTimeout() - ViewConfiguration.getTapTimeout());
                return;
            case 28:
                vma vmaVar = (vma) this.b;
                RectF rectF2 = vmaVar.s;
                vmaVar.invalidate(((int) rectF2.left) - 5, ((int) rectF2.top) - 5, ((int) rectF2.right) + 5, ((int) rectF2.bottom) + 5);
                hm.d3(vmaVar.G, 1000L);
                return;
            default:
                ShutterButton shutterButton = (ShutterButton) this.b;
                lna lnaVar = shutterButton.e;
                if (lnaVar != null) {
                    final h62 h62Var = (h62) lnaVar;
                    ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = h62Var.e;
                    o22 o22Var = chatAttachAlertPhotoLayout.b;
                    r62 r62Var = chatAttachAlertPhotoLayout.S;
                    byte b = o22Var.N2;
                    e eVar = o22Var.Z1;
                    if ((b == 2 || (eVar instanceof zv1)) && !chatAttachAlertPhotoLayout.t0 && !o22Var.P1 && chatAttachAlertPhotoLayout.Q != null && !o22Var.A1) {
                        if (eVar == null) {
                            eVar = LaunchActivity.Q();
                        }
                        if (eVar != null && eVar.getParentActivity() != null) {
                            if (!chatAttachAlertPhotoLayout.x0) {
                                yqb.x(null, 2131749277, new d41(chatAttachAlertPhotoLayout.Q, h62Var.c), null);
                            } else if (chatAttachAlertPhotoLayout.getContext().checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                chatAttachAlertPhotoLayout.R0 = true;
                                eVar.getParentActivity().requestPermissions(new String[]{"android.permission.RECORD_AUDIO"}, 21);
                            } else {
                                for (int i12 = 0; i12 < 2; i12++) {
                                    chatAttachAlertPhotoLayout.T[i12].animate().alpha(0.0f).translationX(hm.L(30.0f)).setDuration(150L).setInterpolator(r53.f).start();
                                }
                                ViewPropertyAnimator duration = chatAttachAlertPhotoLayout.s0.animate().alpha(0.0f).translationX(-hm.L(30.0f)).setDuration(150L);
                                r53 r53Var = r53.f;
                                duration.setInterpolator(r53Var).start();
                                chatAttachAlertPhotoLayout.r0.animate().alpha(0.0f).setDuration(150L).setInterpolator(r53Var).start();
                                e eVar2 = o22Var.Z1;
                                if ((eVar2 instanceof zv1) && ((zv1) eVar2).x()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                h62Var.a = hm.s0(z);
                                hm.R3(r62Var, true);
                                r62Var.setText(hm.g0(0, true, false));
                                chatAttachAlertPhotoLayout.h0 = 0;
                                chatAttachAlertPhotoLayout.i0 = new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        h62 h62Var2 = h62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = h62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.i0 != null) {
                                                    int i13 = chatAttachAlertPhotoLayout2.h0 + 1;
                                                    chatAttachAlertPhotoLayout2.h0 = i13;
                                                    chatAttachAlertPhotoLayout2.S.setText(hm.g0(i13, true, false));
                                                    hm.d3(chatAttachAlertPhotoLayout2.i0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                hm.d3(h62Var2.e.i0, 1000L);
                                                return;
                                        }
                                    }
                                };
                                hm.d2(eVar.getParentActivity());
                                CameraController cameraController = CameraController.getInstance();
                                Object cameraSessionObject = chatAttachAlertPhotoLayout.Q.getCameraSessionObject();
                                File file = h62Var.a;
                                if (o22Var.N2 != 0) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                cameraController.recordVideo(cameraSessionObject, file, z2, new yc1(h62Var, (byte) 19), new Runnable() {
                                    @Override
                                    public final void run() {
                                        byte b2 = r2;
                                        h62 h62Var2 = h62Var;
                                        switch (b2) {
                                            case 0:
                                                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = h62Var2.e;
                                                if (chatAttachAlertPhotoLayout2.i0 != null) {
                                                    int i13 = chatAttachAlertPhotoLayout2.h0 + 1;
                                                    chatAttachAlertPhotoLayout2.h0 = i13;
                                                    chatAttachAlertPhotoLayout2.S.setText(hm.g0(i13, true, false));
                                                    hm.d3(chatAttachAlertPhotoLayout2.i0, 1000L);
                                                    return;
                                                }
                                                return;
                                            default:
                                                hm.d3(h62Var2.e.i0, 1000L);
                                                return;
                                        }
                                    }
                                }, chatAttachAlertPhotoLayout.Q);
                                chatAttachAlertPhotoLayout.l0.a(mna.b);
                                chatAttachAlertPhotoLayout.Q.runHaptic();
                                return;
                            }
                        }
                    }
                    shutterButton.w = false;
                    return;
                }
                return;
        }
    }
}
