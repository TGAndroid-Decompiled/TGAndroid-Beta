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
public final class bv6 implements Runnable {
    public final byte a;
    public Object b;

    public bv6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void a() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv6.a():void");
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
        qzc b2;
        int U;
        View m;
        int M;
        ea4 ea4Var;
        int i6 = 2;
        float f = 0.0f;
        boolean z3 = true;
        int i7 = 0;
        switch (this.a) {
            case 0:
                MediaController x = MediaController.x();
                zu6 zu6Var = (zu6) this.b;
                xa7 xa7Var = zu6Var.a;
                daf dafVar = zu6Var.b;
                if (xa7Var != null && dafVar != null) {
                    String str2 = dafVar.o;
                    long j2 = dafVar.p;
                    long j3 = dafVar.a;
                    long j4 = dafVar.c;
                    long j5 = dafVar.b;
                    int i8 = dafVar.k;
                    int i9 = dafVar.l;
                    int i10 = dafVar.g;
                    int i11 = dafVar.h;
                    int i12 = dafVar.i;
                    int i13 = dafVar.n;
                    int i14 = dafVar.m;
                    int i15 = dafVar.j;
                    if (!fj3.B(xa7.E0(xa7Var.k)) && !dafVar.V) {
                        z = false;
                    } else {
                        z = true;
                    }
                    File file2 = new File(xa7Var.k.attachPath);
                    if (file2.exists()) {
                        file2.delete();
                    }
                    if (y21.a) {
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
                        tg4.b(sb.toString());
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
                            long j6 = dafVar.w;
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
                    if (!dafVar.Z && i13 > 40 && Math.min(i5, i9) <= 480) {
                        i13 = 30;
                    }
                    int i17 = i13;
                    if (j4 == -1 && dafVar.I == null && dafVar.H == null && dafVar.C == null && dafVar.B == null && i9 == i11 && i5 == i12 && i10 == 0 && !dafVar.s && j3 == -1 && dafVar.b0.isEmpty()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    SharedPreferences sharedPreferences = a.b.getSharedPreferences("videoconvert", 0);
                    long currentTimeMillis = System.currentTimeMillis();
                    c90 c90Var = new c90(x, dafVar, file, zu6Var);
                    dafVar.X = true;
                    MediaCodecVideoConvertor mediaCodecVideoConvertor = new MediaCodecVideoConvertor();
                    MediaCodecVideoConvertor.ConvertVideoParams of = MediaCodecVideoConvertor.ConvertVideoParams.of(str, file, j2, i10, z, i11, i12, i9, i5, i17, i, i3, j3, j5, j4, z2, j, c90Var, dafVar);
                    of.soundInfos.addAll(dafVar.b0);
                    boolean convertVideo = mediaCodecVideoConvertor.convertVideo(of);
                    boolean z4 = dafVar.W;
                    if (!z4) {
                        synchronized (x.b) {
                            z4 = dafVar.W;
                        }
                    }
                    if (y21.a) {
                        tg4.b("time=" + (System.currentTimeMillis() - currentTimeMillis) + " canceled=" + z4);
                    }
                    boolean z5 = true;
                    sharedPreferences.edit().putBoolean("isPreviousOk", true).apply();
                    long lastFrameTimestamp = mediaCodecVideoConvertor.getLastFrameTimestamp();
                    long length = file.length();
                    if (!convertVideo && !z4) {
                        z5 = false;
                    }
                    daf dafVar2 = zu6Var.b;
                    boolean z6 = dafVar2.X;
                    if (z6) {
                        dafVar2.X = false;
                    }
                    nm.h3(new eu6(x, z5, true, zu6Var, file, 1.0f, lastFrameTimestamp, z6, length));
                    return;
                }
                return;
            case 1:
                g17 g17Var = (g17) this.b;
                g17Var.i(true);
                g17Var.Y.requestLayout();
                g17Var.Y.getViewTreeObserver().addOnGlobalLayoutListener(new gr(g17Var, (byte) 4));
                return;
            case 2:
                g17 g17Var2 = ((e17) this.b).b;
                if (g17Var2.g0 != null) {
                    g17Var2.g0 = null;
                    if (g17Var2.w0) {
                        g17Var2.q(g17Var2.x0);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                wb7 wb7Var = (wb7) this.b;
                ValueAnimator valueAnimator = wb7Var.h;
                if (valueAnimator != null && !valueAnimator.isRunning()) {
                    wb7Var.h.start();
                    return;
                }
                return;
            case 4:
                ((dd7) this.b).X.animate().alpha(1.0f).setDuration(230L);
                return;
            case 5:
                cp7 cp7Var = (cp7) this.b;
                String str3 = cp7Var.d2;
                if (str3 != null) {
                    if (cp7Var.g2 >= 0) {
                        ConnectionsManager.getInstance(cp7Var.a).cancelRequest(cp7Var.g2, true);
                        cp7Var.g2 = -1;
                    }
                    Boolean bool = cp7Var.l2;
                    z3 = (bool == null || !bool.booleanValue()) ? false : false;
                    aa5 aa5Var = new aa5(cp7Var, str3, (byte) 12);
                    int i18 = b6f.w0;
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = hx2.r(i18).i0;
                    if (arrayList2 == null || arrayList2.isEmpty()) {
                        hx2.r(i18).A(0L, false);
                    }
                    gj7 w1 = gj7.w1(i18);
                    String lowerCase = str3.toLowerCase();
                    String N3 = nm.N3(lowerCase);
                    if (arrayList2 != null) {
                        for (int i19 = 0; i19 < arrayList2.size(); i19++) {
                            rxb rxbVar = (rxb) arrayList2.get(i19);
                            if (rxbVar != null && (b2 = w1.b2(Long.valueOf(rxbVar.user_id))) != null && ((z3 || !b2.bot) && !n6f.C(b2.id) && !n6f.D(b2))) {
                                String lowerCase2 = n6f.r(b2).toLowerCase();
                                String N32 = nm.N3(lowerCase2);
                                if (!lowerCase2.startsWith(lowerCase) && !g59.s(" ", lowerCase, lowerCase2) && !N32.startsWith(N3) && !N32.contains(" ".concat(N3))) {
                                    if (b2.usernames != null) {
                                        for (int i20 = 0; i20 < b2.usernames.size(); i20++) {
                                            g1d g1dVar = b2.usernames.get(i20);
                                            if (g1dVar != null && g1dVar.active) {
                                                String lowerCase3 = g1dVar.username.toLowerCase();
                                                if (lowerCase3.startsWith(lowerCase) || g59.s("_", lowerCase, lowerCase3) || lowerCase3.startsWith(N3) || lowerCase3.contains(" ".concat(N3))) {
                                                    arrayList.add(b2);
                                                }
                                            }
                                        }
                                    } else {
                                        String str4 = b2.username;
                                        if (str4 != null) {
                                            String lowerCase4 = str4.toLowerCase();
                                            if (lowerCase4.startsWith(lowerCase) || g59.s("_", lowerCase, lowerCase4) || lowerCase4.startsWith(N3) || lowerCase4.contains(" ".concat(N3))) {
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
                    aa5Var.a(arrayList);
                    return;
                }
                return;
            case 6:
                MusicPlayerService musicPlayerService = (MusicPlayerService) this.b;
                if (musicPlayerService.a != null && MediaController.x().y0 != null) {
                    if (MediaController.x().y0.j0 == -9223372036854775807L) {
                        nm.i3(this, 500L);
                        return;
                    }
                    RemoteControlClient.MetadataEditor editMetadata = musicPlayerService.a.editMetadata(false);
                    editMetadata.putLong(9, MediaController.x().y0.j0 * 1000);
                    editMetadata.apply();
                    RemoteControlClient remoteControlClient = musicPlayerService.a;
                    if (!MediaController.x().G()) {
                        i6 = 3;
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
                n74 n74Var = ((bjb) this.b).n0;
                if (n74Var instanceof tge) {
                    ((tge) n74Var).getEditText();
                    return;
                }
                return;
            case 9:
                l68 l68Var = (l68) this.b;
                if (l68Var.n && l68Var.isAttachedToWindow()) {
                    l68Var.d();
                    l68Var.postOnAnimation(this);
                    return;
                }
                return;
            case 10:
                ((a88) this.b).d();
                return;
            case 11:
                bf8 bf8Var = (bf8) this.b;
                if (bf8Var.o1 && bf8Var.F0) {
                    qkb qkbVar = ((hkb) bf8Var.u1).d;
                    qkbVar.o1 = false;
                    qkbVar.U();
                    return;
                }
                return;
            case 12:
                ug8 ug8Var = (ug8) this.b;
                TextView textView = ug8Var.b;
                textView.setTag(null);
                AnimatorSet animatorSet = new AnimatorSet();
                ug8Var.d = animatorSet;
                Property property = View.ALPHA;
                animatorSet.playTogether(ObjectAnimator.ofFloat(textView, property, 0.0f), ObjectAnimator.ofFloat(ug8Var.a, property, 1.0f));
                ug8Var.d.setDuration(250L);
                ug8Var.d.setInterpolator(new DecelerateInterpolator());
                ug8Var.d.addListener(new gx7(this, (byte) 12));
                ug8Var.d.start();
                return;
            case 13:
                iq8 iq8Var = (iq8) this.b;
                bv6 bv6Var = iq8Var.C0;
                lq8 lq8Var = iq8Var.f0;
                if (lq8Var != null) {
                    EditTextBoldCursor editField = lq8Var.getEditField();
                    if (!iq8Var.Y && editField != null && iq8Var.X && !iq8Var.c0 && !nm.D && !nm.E && nm.S1()) {
                        editField.requestFocus();
                        nm.J3(editField);
                        nm.r(bv6Var);
                        nm.i3(bv6Var, 100L);
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ft8 ft8Var = (ft8) this.b;
                ArrayList arrayList3 = ft8Var.r3;
                if (ft8Var.y3) {
                    if (!arrayList3.isEmpty() && (U = RecyclerView.U((pu8) h50.g(1, arrayList3))) >= 0 && (m = ft8Var.j3.m(U + 1)) != null) {
                        ft8Var.o3 = false;
                        ft8Var.I1(m, true);
                        ft8Var.C0(0, m.getTop() - ((ft8Var.getMeasuredHeight() - m.getMeasuredHeight()) / 2), nm.H);
                    }
                    ft8Var.J1();
                    return;
                }
                return;
            case 15:
                u69 u69Var = (u69) this.b;
                u69Var.y = true;
                ValueAnimator valueAnimator2 = u69Var.z;
                if (valueAnimator2 != null) {
                    valueAnimator2.cancel();
                }
                u69Var.x = 0.0f;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                u69Var.z = ofFloat;
                ofFloat.addUpdateListener(u69Var.b0);
                u69Var.z.setInterpolator(new LinearInterpolator());
                u69Var.z.setDuration(150L);
                u69Var.z.start();
                return;
            case 16:
                y79 y79Var = (y79) this.b;
                CameraView cameraView = y79Var.b;
                if (y79Var.l0 && cameraView != null) {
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
                        Bitmap bitmap = ((y79) this.b).o0;
                        if (bitmap == null || bitmap.getWidth() != width || ((y79) this.b).o0.getHeight() != height) {
                            ((y79) this.b).o0 = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
                        }
                        try {
                            textureView.getBitmap(((y79) this.b).o0);
                            y79 y79Var2 = (y79) this.b;
                            jf4 f4 = y79.f(y79Var2.o0, y79Var2.m0, y79Var2.n0, y79Var2.S);
                            if (f4 != null) {
                                nm.h3(new fw8(this, f4, (byte) 28));
                                return;
                            }
                        } catch (Throwable th) {
                            tg4.g(th, true);
                        }
                    }
                    if (((y79) this.b).l0) {
                        ((y79) this.b).k0.postDelayed(this, 150L);
                        return;
                    }
                    return;
                }
                return;
            case 17:
                kf9 kf9Var = (kf9) this.b;
                h64 h64Var = kf9Var.j2;
                int[] iArr = kf9Var.o2;
                yv1 yv1Var = (yv1) h64Var.e;
                iArr[0] = (int) yv1Var.Y9;
                iArr[1] = yv1Var.kb;
                if (kf9Var.l2) {
                    M = -nm.M(12.0f);
                    kf9Var.T0(0.0f, kf9Var.o2[0]);
                } else {
                    M = nm.M(12.0f);
                    kf9Var.T0(0.0f, kf9Var.getMeasuredHeight() - kf9Var.o2[1]);
                }
                ((yv1) kf9Var.j2.e).E0.scrollBy(0, M);
                if (kf9Var.k2) {
                    nm.h3(kf9Var.G2);
                    return;
                }
                return;
            case 18:
                re9 re9Var = (re9) this.b;
                bv6 bv6Var2 = re9Var.m0;
                if (re9Var.n) {
                    nm.r(bv6Var2);
                    nm.i3(bv6Var2, 4000L);
                    return;
                }
                re9Var.b0 = false;
                re9Var.invalidate();
                return;
            case 19:
                og9 og9Var = (og9) this.b;
                RecyclerView recyclerView = og9Var.a;
                if (recyclerView != null) {
                    if (og9Var.g) {
                        recyclerView.scrollBy(0, -og9Var.i);
                        nm.h3(this);
                        return;
                    } else if (og9Var.h) {
                        recyclerView.scrollBy(0, og9Var.i);
                        nm.h3(this);
                        return;
                    } else {
                        return;
                    }
                }
                return;
            case 20:
                ((ii3) this.b).c();
                return;
            case 21:
                a();
                return;
            case 22:
                ((gn9) this.b).i();
                return;
            case 23:
                ms9 ms9Var = (ms9) this.b;
                OverScroller overScroller = ms9Var.s0;
                if (overScroller != null && ms9Var.b0 != null && overScroller.computeScrollOffset()) {
                    int currX = ms9Var.s0.getCurrX();
                    if (currX >= 0) {
                        i7 = currX;
                    }
                    int i21 = ms9Var.i0;
                    if (i7 > i21) {
                        i7 = i21;
                    }
                    if (i7 != ms9Var.j0) {
                        ms9Var.j0 = i7;
                        ms9Var.b0.invalidate();
                    }
                    if (!ms9Var.s0.isFinished()) {
                        ms9Var.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 24:
                ps9 ps9Var = (ps9) this.b;
                OverScroller overScroller2 = ps9Var.A0;
                if (overScroller2 != null && ps9Var.b0 != null && overScroller2.computeScrollOffset()) {
                    int currX2 = ps9Var.A0.getCurrX();
                    if (currX2 >= 0) {
                        i7 = currX2;
                    }
                    int i22 = ps9Var.g0;
                    if (i7 > i22) {
                        i7 = i22;
                    }
                    if (i7 != ps9Var.h0) {
                        ps9Var.h0 = i7;
                        ps9Var.a0(ps9Var.Y, ps9Var.Z, ps9Var.a0);
                        ps9Var.b0.invalidate();
                    }
                    if (!ps9Var.A0.isFinished()) {
                        ps9Var.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 25:
                us9 us9Var = (us9) this.b;
                OverScroller overScroller3 = us9Var.E0;
                if (overScroller3 != null && us9Var.b0 != null && overScroller3.computeScrollOffset()) {
                    int currX3 = us9Var.E0.getCurrX();
                    if (currX3 >= 0) {
                        i7 = currX3;
                    }
                    int i23 = us9Var.n0;
                    if (i7 > i23) {
                        i7 = i23;
                    }
                    if (i7 != us9Var.o0) {
                        us9Var.o0 = i7;
                        us9Var.a0(us9Var.Y, us9Var.Z, us9Var.a0);
                        us9Var.k0();
                    }
                    if (!us9Var.E0.isFinished()) {
                        us9Var.b0.postOnAnimation(this);
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ox9 ox9Var = (ox9) this.b;
                if (ox9Var.l0 == 5 && (ea4Var = ox9Var.e0) != null && ox9Var.E) {
                    long k = ea4Var.k();
                    long j7 = ox9Var.S;
                    if (k < j7 || k >= ox9Var.T) {
                        ox9Var.e0.l1(j7);
                    }
                    ox9Var.d.getClass();
                    ox9Var.i.postDelayed(this, 33L);
                    return;
                }
                return;
            case 27:
                oz9 oz9Var = (oz9) this.b;
                vm8 vm8Var = oz9Var.e;
                if (vm8Var != null) {
                    if (!oz9Var.b.a(oz9Var.s)) {
                        mz9 mz9Var = oz9Var.h;
                        if (mz9Var == null) {
                            mz9Var = new mz9();
                            oz9Var.h = mz9Var;
                        }
                        VideoFrame videoFrame = mz9Var.b;
                        if (videoFrame != null) {
                            vm8Var.onFrame(videoFrame);
                        }
                    }
                    nm.i3(this, 500L);
                    return;
                }
                return;
            case 28:
                nz9 nz9Var = (nz9) this.b;
                nz9Var.a();
                if (nz9Var.b) {
                    nm.i3(this, 500L);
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
                        nm.h3(scrollSlidingTextTabStrip.h0);
                        return;
                    }
                    scrollSlidingTextTabStrip.L = false;
                    scrollSlidingTextTabStrip.setEnabled(true);
                    f3a f3aVar = scrollSlidingTextTabStrip.b;
                    if (f3aVar != null) {
                        f3aVar.a(1.0f);
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public bv6() {
        this.a = (byte) 0;
    }
}
