package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Shader;
import android.net.Uri;
import android.opengl.GLES20;
import android.os.Looper;
import android.text.TextUtils;
import android.view.TextureView;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
import org.webrtc.EglBase;
import org.webrtc.VideoFileRenderer;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSource;
public final class mge implements Runnable {
    public final byte a;
    public final Object b;
    public final Object c;

    public mge(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run() {
        int i;
        float[] fArr;
        TLRPC.User user = null;
        ArrayList arrayList = null;
        switch (this.a) {
            case 0:
                rge rgeVar = (rge) this.b;
                TLObject tLObject = (TLObject) this.c;
                StringBuilder sb = new StringBuilder("@");
                String str = rgeVar.d;
                sb.append(str);
                String sb2 = sb.toString();
                if (tLObject instanceof TLRPC.User) {
                    user = (TLRPC.User) tLObject;
                }
                boolean v = zfe.v(user);
                df dfVar = new df(3, rgeVar.f, rgeVar.a);
                boolean[] zArr = new boolean[1];
                int i2 = rgeVar.b;
                og5 og5Var = new og5(zArr, dfVar, v, rgeVar, tLObject, sb2);
                ?? tLMethod = new TLMethod();
                tLMethod.username = str;
                tLMethod.peer = kq7.o1(tLObject);
                dfVar.setOnCancelListener(new zg(zArr, rgeVar, ConnectionsManager.getInstance(i2).sendRequest(tLMethod, new ed5(og5Var, (byte) 1), 1024)));
                dfVar.r(300L);
                return;
            case 1:
                rge rgeVar2 = (rge) this.b;
                akc akcVar = (akc) this.c;
                c F = c.F(rgeVar2.b);
                String str2 = "@" + rgeVar2.d;
                long C = F.C();
                long j = akcVar.amount;
                if (C < j) {
                    tge.k().t(qo6.a0(null, null, 2131749476, c.t(akcVar.amount, false)), null).j();
                    return;
                }
                pe5 pe5Var = new pe5(akcVar.nft_address, j, akcVar.payload, null, 3);
                df dfVar2 = new df(3, rgeVar2.f, rgeVar2.a);
                F.w0(pe5Var, new ie(dfVar2, (byte) 2), new bx0(dfVar2, rgeVar2, pe5Var, str2, false, (byte) 24), new mge(dfVar2, str2, (byte) 2));
                return;
            case 2:
                ((df) this.b).dismiss();
                w50.w(qo6.a0(null, null, 2131750406, (String) this.c), tge.k(), 2131623990, 36);
                return;
            case 3:
                w50.w(qo6.a0(null, null, 2131750422, (String) this.b, (String) this.c), tge.k(), 2131623990, 36);
                return;
            case 4:
                xk6 xk6Var = (xk6) this.c;
                if (((wta) this.b).a instanceof h2) {
                    xk6Var.cancel(false);
                    return;
                }
                return;
            case 5:
                ((VideoAds) this.b).lambda$showPremium$19((w19) this.c);
                return;
            case 6:
                ((VideoAds) this.b).lambda$load$0((TLObject) this.c);
                return;
            case 7:
                ((VideoAds) this.b).lambda$show$16((qhe) this.c);
                return;
            case 8:
                zp5.V0((Context) this.b, null, (ta3) this.c, null);
                return;
            case 9:
                VideoCapturerDevice.lambda$checkScreenCapturerSize$1((VideoCapturerDevice) this.b, (Point) this.c);
                return;
            case 10:
                VideoFileRenderer.a((VideoFileRenderer) this.b, (VideoFrame) this.c);
                return;
            case 11:
                VideoFileRenderer.c((VideoFileRenderer) this.b, (CountDownLatch) this.c);
                return;
            case 12:
                fke fkeVar = (fke) this.b;
                eke ekeVar = (eke) this.c;
                fkeVar.getClass();
                try {
                    ekeVar.run();
                    return;
                } catch (Exception e) {
                    fkeVar.b(e);
                    return;
                }
            case 13:
                rle rleVar = (rle) this.b;
                cd4 cd4Var = (cd4) this.c;
                Throwable cause = cd4Var.getCause();
                if ((cause instanceof f07) && (cause.toString().contains("av1") || cause.toString().contains("av01"))) {
                    mk4.g(cd4Var, true);
                    mk4.d("av1 codec failed, we think this codec is not supported");
                    kq7.g1().edit().putBoolean("unsupport_video/av01", true).commit();
                    HashMap hashMap = rle.u0;
                    if (hashMap != null) {
                        hashMap.clear();
                    }
                    ArrayList arrayList2 = rleVar.S;
                    if (arrayList2 != null) {
                        int i3 = 0;
                        while (i3 < arrayList2.size()) {
                            ole oleVar = (ole) arrayList2.get(i3);
                            int i4 = 0;
                            while (true) {
                                ArrayList arrayList3 = oleVar.d;
                                if (i4 < arrayList3.size()) {
                                    qle qleVar = (qle) arrayList3.get(i4);
                                    if (!TextUtils.isEmpty(qleVar.m) && !rle.D0(qleVar.m)) {
                                        arrayList3.remove(i4);
                                        i4--;
                                    }
                                    i4++;
                                } else {
                                    if (arrayList3.isEmpty()) {
                                        arrayList2.remove(i3);
                                        i3--;
                                    }
                                    i3++;
                                }
                            }
                        }
                        arrayList = arrayList2;
                    }
                    rleVar.S = arrayList;
                    if (arrayList != null) {
                        rleVar.j0(arrayList, rleVar.T);
                        return;
                    }
                    return;
                }
                TextureView textureView = rleVar.n;
                if (textureView != null && ((!rleVar.I && (cause instanceof h07)) || (cause instanceof zzb))) {
                    rleVar.I = true;
                    if (rleVar.d != null) {
                        ViewGroup viewGroup = (ViewGroup) textureView.getParent();
                        if (viewGroup != null) {
                            int indexOfChild = viewGroup.indexOfChild(rleVar.n);
                            viewGroup.removeView(rleVar.n);
                            viewGroup.addView(rleVar.n, indexOfChild);
                        }
                        kv3 kv3Var = rleVar.b;
                        if (kv3Var != null) {
                            kv3Var.postRunnable(new g8e(rleVar, (byte) 18));
                            return;
                        }
                        rleVar.d.T0(rleVar.n);
                        rleVar.d.v1(rleVar.n);
                        ArrayList arrayList4 = rleVar.S;
                        if (arrayList4 != null) {
                            rleVar.j0(arrayList4, rleVar.T);
                        } else {
                            boolean z = rleVar.a0;
                            Uri uri = rleVar.W;
                            String str3 = rleVar.Y;
                            if (z) {
                                rleVar.k0(uri, str3, rleVar.X, rleVar.Z);
                            } else {
                                rleVar.i0(uri, str3);
                            }
                        }
                        rleVar.g0();
                        return;
                    }
                    return;
                }
                rleVar.N.onError(rleVar, cd4Var);
                return;
            case 14:
                ((rle) ((q3a) this.b).f).O.m(true, (float[]) this.c);
                return;
            case 15:
                tle tleVar = (tle) this.b;
                if (tleVar.b == ((jrb) this.c) && tleVar.d) {
                    tleVar.j();
                    return;
                }
                return;
            case 16:
                String str4 = ghe.a;
                ((nd4) ((dme) ((l8b) this.b).c)).a.G.Y((yo2) this.c);
                return;
            case 17:
                rme rmeVar = (rme) this.c;
                String str5 = ghe.a;
                td4 td4Var = ((nd4) ((dme) ((l8b) this.b).c)).a;
                td4Var.k0 = rmeVar;
                td4Var.m.e(25, new df3(rmeVar));
                return;
            case 18:
                String str6 = ghe.a;
                ff3 ff3Var = ((nd4) ((dme) ((l8b) this.b).c)).a.s;
                nl U = ff3Var.U();
                ff3Var.V(U, 1030, new yr2(U, (Exception) this.c, (byte) 22));
                return;
            case 19:
                String str7 = ghe.a;
                ff3 ff3Var2 = ((nd4) ((dme) ((l8b) this.b).c)).a.s;
                nl U2 = ff3Var2.U();
                ff3Var2.V(U2, 1019, new yr2(U2, (String) this.c, (byte) 29));
                return;
            case 20:
                ime imeVar = (ime) this.b;
                hk4.I(imeVar.H);
                an.h3(new mge(imeVar, hk4.L((TLRPC.Document) this.c), (byte) 21));
                return;
            case 21:
                ime imeVar2 = (ime) this.b;
                imeVar2.r = (File) this.c;
                imeVar2.b();
                return;
            case 22:
                mme mmeVar = (mme) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                if (bitmap != null) {
                    if (mmeVar.x != null) {
                        Bitmap bitmap2 = mmeVar.w;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        mmeVar.w = mmeVar.x;
                    }
                    mmeVar.x = bitmap;
                    Bitmap bitmap3 = mmeVar.x;
                    Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                    BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                    mmeVar.K = bitmapShader;
                    bitmapShader.setLocalMatrix(mmeVar.P);
                    mmeVar.N.setShader(mmeVar.K);
                    mmeVar.invalidate();
                    int M = an.M(150.0f);
                    float width = bitmap.getWidth() / bitmap.getHeight();
                    if (width > 1.0f) {
                        i = (int) (M / width);
                    } else {
                        M = (int) (M * width);
                        i = M;
                    }
                    ViewGroup.LayoutParams layoutParams = mmeVar.getLayoutParams();
                    if (mmeVar.getVisibility() != 0 || layoutParams.width != M || layoutParams.height != i) {
                        layoutParams.width = M;
                        layoutParams.height = i;
                        mmeVar.setVisibility(0);
                        mmeVar.requestLayout();
                    }
                }
                mmeVar.f = null;
                return;
            case 23:
                ((VideoSource) this.b).lambda$setVideoProcessor$2((VideoFrame) this.c);
                return;
            case 24:
                bqe bqeVar = (bqe) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                bqeVar.getClass();
                synchronized (EglBase.lock) {
                    GLES20.glUseProgram(0);
                }
                are areVar = bqeVar.w;
                if (areVar != null) {
                    areVar.d();
                    bqeVar.w = null;
                }
                dte dteVar = bqeVar.s;
                cte cteVar = dteVar.d;
                cteVar.a = null;
                int[] iArr = cteVar.b;
                if (iArr != null) {
                    GLES20.glDeleteTextures(3, iArr, 0);
                    cteVar.b = null;
                }
                dteVar.e = null;
                bqeVar.M.release();
                if (bqeVar.r != null) {
                    bqeVar.c("eglBase detach and release.");
                    bqeVar.r.detachCurrent();
                    bqeVar.r.release();
                    bqeVar.r = null;
                }
                bqeVar.e.clear();
                countDownLatch.countDown();
                return;
            case 25:
                ((bqe) this.b).c("Quitting render thread.");
                ((Looper) this.c).quit();
                return;
            case 26:
                bqe bqeVar2 = (bqe) this.b;
                t55 t55Var = (t55) this.c;
                dte dteVar2 = bqeVar2.s;
                are areVar2 = bqeVar2.w;
                if (g19.B(areVar2) && areVar2.g != null && (fArr = areVar2.k) != null) {
                    double asin = Math.asin(fArr[2]);
                    if (asin < 1.5707963267948966d && asin > -1.5707963267948966d) {
                        float[] fArr2 = areVar2.k;
                        float f = fArr2[1];
                        float f2 = fArr2[0];
                    }
                    float f3 = areVar2.l;
                    int i5 = (int) (areVar2.i[0] / f3);
                    int i6 = (int) (areVar2.j[0] / f3);
                    GLES20.glBindFramebuffer(36160, areVar2.g[0]);
                    GLES20.glFramebufferTexture2D(36160, 36064, 3553, areVar2.f[0], 0);
                    ByteBuffer allocateDirect = ByteBuffer.allocateDirect((i5 * i6) << 2);
                    GLES20.glReadPixels(0, 0, i5, i6, 6408, 5121, allocateDirect);
                    Bitmap createBitmap = Bitmap.createBitmap(i5, i6, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(allocateDirect);
                    GLES20.glBindFramebuffer(36160, 0);
                    pm5 pm5Var = (pm5) t55Var.b;
                    if (createBitmap != null && createBitmap.getPixel(0, 0) != 0) {
                        Utilities.stackBlurBitmap(createBitmap, Math.max(7, Math.max(createBitmap.getWidth(), createBitmap.getHeight()) / 180));
                        an.h3(new xe5(pm5Var, createBitmap, (byte) 6));
                        return;
                    }
                    return;
                }
                return;
            case 27:
                yqe yqeVar = (yqe) this.b;
                yqeVar.Y.a(new hqe(yqeVar, (VoIPService) this.c, (byte) 1), true);
                return;
            case 28:
                yqe yqeVar2 = (yqe) this.b;
                ValueAnimator valueAnimator = (ValueAnimator) this.c;
                sre.W = false;
                sre.b();
                ViewPropertyAnimator duration = yqeVar2.O.animate().setDuration(150L);
                d93 d93Var = d93.f;
                duration.setInterpolator(d93Var).start();
                yqeVar2.L.animate().alpha(1.0f).setDuration(150L).setInterpolator(d93Var).start();
                yqeVar2.M.animate().alpha(1.0f).setDuration(150L).setInterpolator(d93Var).start();
                yqeVar2.R.animate().alpha(1.0f).setDuration(150L).setInterpolator(d93Var).start();
                yqeVar2.b0.animate().alpha(1.0f).setDuration(150L).setInterpolator(d93Var).start();
                yqeVar2.m0.animate().alpha(1.0f).setDuration(150L).setInterpolator(d93Var).start();
                yqeVar2.k0.animate().alpha(1.0f).setDuration(350L).setInterpolator(d93Var).start();
                yqeVar2.l0.animate().alpha(1.0f).setDuration(350L).setInterpolator(d93Var).start();
                yqeVar2.P0.animate().alpha(1.0f).setDuration(350L).setInterpolator(d93Var).start();
                valueAnimator.addListener(new oqe(yqeVar2, (byte) 2));
                valueAnimator.setDuration(350L);
                valueAnimator.setInterpolator(d93Var);
                valueAnimator.start();
                return;
            default:
                ((VoIPService) this.b).lambda$startScreenCapture$61((TLRPC.Updates) this.c);
                return;
        }
    }
}
