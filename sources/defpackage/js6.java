package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.media.RemoteControlClient;
import android.os.SystemClock;
import android.util.Property;
import android.view.TextureView;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.OverScroller;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.MusicPlayerService;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;
import org.webrtc.VideoFrame;
public final class js6 implements Runnable {
    public final byte a;
    public Object b;

    public js6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.js6.a():void");
    }

    @Override
    public final void run() {
        boolean z;
        String str;
        File file;
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        int i5;
        boolean z2;
        s8d b2;
        int U;
        View m;
        int M;
        e84 e84Var;
        int i6 = 3;
        float f = 0.0f;
        boolean z3 = true;
        int i7 = 0;
        switch (this.a) {
            case 0:
                MediaController x = MediaController.x();
                is6 is6Var = (is6) this.b;
                z77 z77Var = is6Var.a;
                bmf bmfVar = is6Var.b;
                if (z77Var != null && bmfVar != null) {
                    String str2 = bmfVar.o;
                    long j2 = bmfVar.p;
                    long j3 = bmfVar.a;
                    long j4 = bmfVar.c;
                    long j5 = bmfVar.b;
                    int i8 = bmfVar.k;
                    int i9 = bmfVar.l;
                    int i10 = bmfVar.g;
                    int i11 = bmfVar.h;
                    int i12 = bmfVar.i;
                    int i13 = bmfVar.n;
                    int i14 = bmfVar.m;
                    int i15 = bmfVar.j;
                    if (!nth.B(z77.E0(z77Var.k)) && !bmfVar.V) {
                        z = false;
                    } else {
                        z = true;
                    }
                    File file2 = new File(z77Var.k.attachPath);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    if (n21.a) {
                        file = file2;
                        StringBuilder sb = new StringBuilder("begin convert ");
                        sb.append(str2);
                        sb.append(" startTime = ");
                        sb.append(j3);
                        sb.append(" avatarStartTime = ");
                        sb.append(j4);
                        sb.append(" endTime ");
                        sb.append(j5);
                        sb.append(" rWidth = ");
                        sb.append(i8);
                        sb.append(" rHeight = ");
                        sb.append(i9);
                        sb.append(" rotation = ");
                        sb.append(i10);
                        sb.append(" oWidth = ");
                        sb.append(i11);
                        sb.append(" oHeight = ");
                        sb.append(i12);
                        sb.append(" framerate = ");
                        sb.append(i13);
                        sb.append(" bitrate = ");
                        i = i14;
                        sb.append(i);
                        str = str2;
                        sb.append(" originalBitrate = ");
                        i2 = i15;
                        sb.append(i2);
                        qe4.b(sb.toString());
                    } else {
                        str = str2;
                        file = file2;
                        i = i14;
                        i2 = i15;
                    }
                    if (str == null) {
                        str = "";
                    }
                    int i16 = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
                    if (i16 > 0 && j5 > 0) {
                        i3 = i2;
                        j = j5 - j3;
                        i4 = i8;
                    } else {
                        i3 = i2;
                        if (j5 > 0) {
                            i4 = i8;
                            j = j5;
                        } else {
                            i4 = i8;
                            long j6 = bmfVar.w;
                            if (i16 > 0) {
                                j6 -= j3;
                            }
                            j = j6;
                        }
                    }
                    if (i13 == 0) {
                        i13 = 25;
                    } else if (i13 > 59) {
                        i13 = 59;
                    }
                    if (i10 != 90 && i10 != 270) {
                        i5 = i9;
                        i9 = i4;
                    } else {
                        i5 = i4;
                    }
                    if (!bmfVar.Z && i13 > 40 && Math.min(i5, i9) <= 480) {
                        i13 = 30;
                    }
                    int i17 = i13;
                    if (j4 == -1 && bmfVar.I == null && bmfVar.H == null && bmfVar.C == null && bmfVar.B == null && i9 == i11 && i5 == i12 && i10 == 0 && !bmfVar.s && j3 == -1 && bmfVar.b0.isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
                    long currentTimeMillis = System.currentTimeMillis();
                    x80 x80Var = new x80(x, bmfVar, file, is6Var);
                    bmfVar.X = true;
                    MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
                    MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str, file, j2, i10, z, i11, i12, i9, i5, i17, i, i3, j3, j5, j4, z2, j, x80Var, bmfVar);
                    of.soundInfos.addAll(bmfVar.b0);
                    boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
                    boolean z4 = bmfVar.W;
                    if (!z4) {
                        synchronized (x.b) {
                            z4 = bmfVar.W;
                        }
                    }
                    if (n21.a) {
                        qe4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
                    }
                    boolean z5 = true;
                    sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
                    long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
                    long length = file.length();
                    if (!convertVideo && !z4) {
                        z5 = false;
                    }
                    bmf bmfVar2 = is6Var.b;
                    boolean z6 = bmfVar2.X;
                    if (z6) {
                        bmfVar2.X = false;
                    }
                    pm.h3(new nr6(x, z5, true, is6Var, file, 1.0f, lastFrameTimestamp, z6, length));
                    return;
                }
                return;
            case 1:
                qy6 qy6Var = (qy6) this.b;
                qy6Var.i(true);
                qy6Var.Y.requestLayout();
                qy6Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new ir(qy6Var, (byte) 4));
                return;
            case 2:
                qy6 qy6Var2 = ((oy6) this.b).b;
                if (qy6Var2.g0 != null) {
                    qy6Var2.g0 = null;
                    if (qy6Var2.w0) {
                        qy6Var2.q(qy6Var2.x0);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                y87 y87Var = (y87) this.b;
                ValueAnimator valueAnimator = y87Var.h;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    y87Var.h.start();
                    return;
                }
                return;
            case 4:
                ((da7) this.b).X.animate().alpha(1.0f).setDuration(230L);
                return;
            case 5:
                bm7 bm7Var = (bm7) this.b;
                String str3 = bm7Var.d2;
                if (str3 != null) {
                    if (bm7Var.g2 >= 0) {
                        ConnectionsManager.getInstance(bm7Var.a).cancelRequest(bm7Var.g2, true);
                        bm7Var.g2 = -1;
                    }
                    Boolean bool = bm7Var.l2;
                    z3 = (bool == null || !bool.booleanValue()) ? false : false;
                    i75 i75Var = new i75(bm7Var, str3, (byte) 11);
                    int i18 = zhf.w0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = uv2.r(i18).i0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        uv2.r(i18).A(0L, false);
                    }
                    gg7 w1 = gg7.w1(i18);
                    String lowerCase = str3.toLowerCase();
                    String N3 = pm.N3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i19 = 0; i19 < arrayList2.size(); i19++) {
                            jub jubVar = (jub) arrayList2.get(i19);
                            if (jubVar != null && (b2 = w1.b2(Long.valueOf(jubVar.user_id))) != null && ((z3 || !b2.bot) && !iif.C(b2.id) && !iif.D(b2))) {
                                String lowerCase2 = iif.r(b2).toLowerCase();
                                String N32 = pm.N3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !dd8.t(" ", lowerCase, lowerCase2) && !N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                                    if (b2.usernames != null) {
                                        for (int i20 = 0; i20 < b2.usernames.size(); i20++) {
                                            sad sadVar = b2.usernames.get(i20);
                                            if (sadVar != null && sadVar.active) {
                                                String lowerCase3 = sadVar.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || dd8.t("_", lowerCase, lowerCase3) || lowerCase3.startsWith(N3) || lowerCase3.contains(" ".concat(N3))) {
                                                    arrayList.add(b2);
                                                }
                                            }
                                        }
                                    } else {
                                        String str4 = b2.username;
                                        if (str4 != null) {
                                            String lowerCase4 = str4.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || dd8.t("_", lowerCase, lowerCase4) || lowerCase4.startsWith(N3) || lowerCase4.contains(" ".concat(N3))) {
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
                    i75Var.a(arrayList);
                    return;
                }
                return;
            case 6:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.x().y0 != null) {
                    if (MediaController.x().y0.j0 == -9223372036854775807L) {
                        pm.i3(this, 500L);
                        return;
                    }
                    RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                    editMetadata.putLong(9, MediaController.x().y0.j0 * 1000);
                    editMetadata.apply();
                    RemoteControlClient remoteControlClient = musicPlayerService.a;
                    if (MediaController.x().G()) {
                        i6 = 2;
                    }
                    long max = Math.max(MediaController.x().y0.i0 * 1000, 100L);
                    if (!MediaController.x().G()) {
                        f = 1.0f;
                    }
                    remoteControlClient.setPlaybackState(i6, max, f);
                    return;
                }
                return;
            case 7:
                a.b.sendBroadcast((Intent) this.b);
                return;
            case 8:
                p54 p54Var = ((sdb) this.b).n0;
                if (p54Var instanceof rse) {
                    ((rse) p54Var).getEditText();
                    return;
                }
                return;
            case 9:
                t38 t38Var = (t38) this.b;
                if (t38Var.n && t38Var.isAttachedToWindow()) {
                    t38Var.d();
                    t38Var.postOnAnimation(this);
                    return;
                }
                return;
            case 10:
                ((g58) this.b).d();
                return;
            case 11:
                xb8 xb8Var = (xb8) this.b;
                if (xb8Var.o1 && xb8Var.F0) {
                    efb efbVar = ((web) xb8Var.u1).d;
                    efbVar.o1 = false;
                    efbVar.U();
                    return;
                }
                return;
            case 12:
                rd8 rd8Var = (rd8) this.b;
                TextView textView = rd8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                rd8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(rd8Var.a, property, 1.0f));
                rd8Var.d.setDuration(250L);
                rd8Var.d.setInterpolator(new DecelerateInterpolator());
                rd8Var.d.addListener(new eu7(this, (byte) 12));
                rd8Var.d.start();
                return;
            case 13:
                fn8 fn8Var = (fn8) this.b;
                js6 js6Var = fn8Var.C0;
                in8 in8Var = fn8Var.f0;
                if (in8Var != null) {
                    EditTextBoldCursor editField = in8Var.getEditField();
                    if (!fn8Var.Y && editField != null && fn8Var.X && !fn8Var.c0 && !pm.D && !pm.E && pm.S1()) {
                        editField.requestFocus();
                        pm.J3(editField);
                        pm.r(js6Var);
                        pm.i3(js6Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                aq8 aq8Var = (aq8) this.b;
                ArrayList arrayList3 = aq8Var.r3;
                if (aq8Var.y3) {
                    if (!arrayList3.isEmpty() && (U = RecyclerView.U((jr8) c50.g(1, arrayList3))) >= 0 && (m = aq8Var.j3.m(U + 1)) != null) {
                        aq8Var.o3 = false;
                        aq8Var.I1(m, true);
                        aq8Var.C0(0, m.getTop() - ((aq8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), pm.H);
                    }
                    aq8Var.J1();
                    return;
                }
                return;
            case 15:
                e39 e39Var = (e39) this.b;
                e39Var.y = true;
                ValueAnimator valueAnimator2 = e39Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                e39Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                e39Var.z = ofFloat;
                ofFloat.addUpdateListener(e39Var.b0);
                e39Var.z.setInterpolator(new LinearInterpolator());
                e39Var.z.setDuration(150L);
                e39Var.z.start();
                return;
            case 16:
                l49 l49Var = (l49) this.b;
                CameraView cameraView = l49Var.b;
                if (l49Var.l0 && cameraView != null) {
                    TextureView textureView = cameraView.getTextureView();
                    int width = textureView.getWidth();
                    int height = textureView.getHeight();
                    if (width > 0 && height > 0) {
                        if (width > 720 || height > 720) {
                            float f2 = width;
                            float f3 = height;
                            float min = Math.min(720.0f / f2, 720.0f / f3);
                            width = Math.max(1, (int) (f2 * min));
                            height = Math.max(1, (int) (f3 * min));
                        }
                        Bitmap bitmap = ((l49) this.b).o0;
                        if (bitmap == null || bitmap.getWidth() != width || ((l49) this.b).o0.getHeight() != height) {
                            ((l49) this.b).o0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((l49) this.b).o0);
                            l49 l49Var2 = (l49) this.b;
                            k49 f4 = l49.f(l49Var2.o0, l49Var2.m0, l49Var2.n0, l49Var2.S);
                            if (f4 != null) {
                                pm.h3(new e49(this, f4, (byte) 3));
                                return;
                            }
                        } catch (Throwable th) {
                            qe4.g(th, true);
                        }
                    }
                    if (((l49) this.b).l0) {
                        ((l49) this.b).k0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                rb9 rb9Var = (rb9) this.b;
                k44 k44Var = rb9Var.j2;
                int[] iArr = rb9Var.o2;
                wu1 wu1Var = (wu1) k44Var.e;
                iArr[0] = (int) wu1Var.Y9;
                iArr[1] = wu1Var.kb;
                if (rb9Var.l2) {
                    M = -pm.M(12.0f);
                    rb9Var.T0(0.0f, rb9Var.o2[0]);
                } else {
                    M = pm.M(12.0f);
                    rb9Var.T0(0.0f, rb9Var.getMeasuredHeight() - rb9Var.o2[1]);
                }
                ((wu1) rb9Var.j2.e).E0.scrollBy(0, M);
                if (rb9Var.k2) {
                    pm.h3(rb9Var.G2);
                    return;
                }
                return;
            case 18:
                ya9 ya9Var = (ya9) this.b;
                js6 js6Var2 = ya9Var.m0;
                if (ya9Var.n) {
                    pm.r(js6Var2);
                    pm.i3(js6Var2, 4000L);
                    return;
                }
                ya9Var.b0 = false;
                ya9Var.invalidate();
                return;
            case 19:
                vc9 vc9Var = (vc9) this.b;
                RecyclerView recyclerView = vc9Var.a;
                if (recyclerView != null) {
                    if (vc9Var.g) {
                        recyclerView.scrollBy(0, -vc9Var.i);
                        pm.h3(this);
                        return;
                    } else if (vc9Var.h) {
                        recyclerView.scrollBy(0, vc9Var.i);
                        pm.h3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 20:
                ((rg3) this.b).c();
                return;
            case 21:
                a();
                return;
            case 22:
                ((nj9) this.b).j();
                return;
            case 23:
                mo9 mo9Var = (mo9) this.b;
                OverScroller overScroller = mo9Var.s0;
                if (overScroller != null && mo9Var.b0 != null && overScroller.computeScrollOffset()) {
                    int currX = mo9Var.s0.getCurrX();
                    if (currX >= 0) {
                        i7 = currX;
                    }
                    int i21 = mo9Var.i0;
                    if (i7 > i21) {
                        i7 = i21;
                    }
                    if (i7 != mo9Var.j0) {
                        mo9Var.j0 = i7;
                        mo9Var.b0.invalidate();
                    }
                    if (!mo9Var.s0.isFinished()) {
                        mo9Var.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                po9 po9Var = (po9) this.b;
                OverScroller overScroller2 = po9Var.A0;
                if (overScroller2 != null && po9Var.b0 != null && overScroller2.computeScrollOffset()) {
                    int currX2 = po9Var.A0.getCurrX();
                    if (currX2 >= 0) {
                        i7 = currX2;
                    }
                    int i22 = po9Var.g0;
                    if (i7 > i22) {
                        i7 = i22;
                    }
                    if (i7 != po9Var.h0) {
                        po9Var.h0 = i7;
                        po9Var.a0(po9Var.Y, po9Var.Z, po9Var.a0);
                        po9Var.b0.invalidate();
                    }
                    if (!po9Var.A0.isFinished()) {
                        po9Var.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                uo9 uo9Var = (uo9) this.b;
                OverScroller overScroller3 = uo9Var.E0;
                if (overScroller3 != null && uo9Var.b0 != null && overScroller3.computeScrollOffset()) {
                    int currX3 = uo9Var.E0.getCurrX();
                    if (currX3 >= 0) {
                        i7 = currX3;
                    }
                    int i23 = uo9Var.n0;
                    if (i7 > i23) {
                        i7 = i23;
                    }
                    if (i7 != uo9Var.o0) {
                        uo9Var.o0 = i7;
                        uo9Var.a0(uo9Var.Y, uo9Var.Z, uo9Var.a0);
                        uo9Var.k0();
                    }
                    if (!uo9Var.E0.isFinished()) {
                        uo9Var.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                kt9 kt9Var = (kt9) this.b;
                if (kt9Var.l0 == 5 && (e84Var = kt9Var.e0) != null && kt9Var.E) {
                    long k = e84Var.k();
                    long j7 = kt9Var.S;
                    if (k < j7 || k >= kt9Var.T) {
                        kt9Var.e0.l1(j7);
                    }
                    kt9Var.d.getClass();
                    kt9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 27:
                iv9 iv9Var = (iv9) this.b;
                tj8 tj8Var = iv9Var.e;
                if (tj8Var != null) {
                    if (!iv9Var.b.a(iv9Var.s)) {
                        gv9 gv9Var = iv9Var.h;
                        if (gv9Var == null) {
                            gv9Var = new gv9();
                            iv9Var.h = gv9Var;
                        }
                        VideoFrame videoFrame = gv9Var.b;
                        if (videoFrame != null) {
                            tj8Var.onFrame(videoFrame);
                        }
                    }
                    pm.i3(this, 500L);
                    return;
                }
                return;
            case 28:
                hv9 hv9Var = (hv9) this.b;
                hv9Var.a();
                if (hv9Var.b) {
                    pm.i3(this, 500L);
                    return;
                }
                return;
            default:
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = (ScrollSlidingTextTabStrip) this.b;
                if (scrollSlidingTextTabStrip.L) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    if (elapsedRealtime > 17) {
                        elapsedRealtime = 17;
                    }
                    float f5 = (((float) elapsedRealtime) / scrollSlidingTextTabStrip.f0) + scrollSlidingTextTabStrip.W;
                    scrollSlidingTextTabStrip.W = f5;
                    scrollSlidingTextTabStrip.setAnimationIdicatorProgress(scrollSlidingTextTabStrip.R.getInterpolation(f5));
                    float f6 = scrollSlidingTextTabStrip.W;
                    if (f6 > 1.0f) {
                        scrollSlidingTextTabStrip.W = 1.0f;
                        f6 = 1.0f;
                    }
                    if (f6 < 1.0f) {
                        pm.h3(scrollSlidingTextTabStrip.h0);
                        return;
                    }
                    scrollSlidingTextTabStrip.L = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    cz9 cz9Var = scrollSlidingTextTabStrip.b;
                    if (cz9Var != null) {
                        cz9Var.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public js6() {
        this.a = (byte) 0;
    }
}
