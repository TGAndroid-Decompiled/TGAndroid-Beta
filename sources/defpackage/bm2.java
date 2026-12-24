package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public class bm2 implements ysa, fi5, ji5, tm0, vs7, xt2, SuccessContinuation, n95, pa1, r04, cf8 {
    public static volatile bm2 d;
    public static final int[] e = {16843067, 16843068};
    public static final nu7 f = new Object();
    public static final Object h = new Object();
    public static int n;
    public final byte a;
    public Object b;
    public Object c;

    public bm2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                return;
            case 7:
                this.b = ByteBuffer.allocateDirect(500);
                return;
            case 22:
                this.b = EGL14.EGL_NO_CONTEXT;
                this.c = new ArrayList();
                return;
            case 25:
                int i = n16.c;
                this.c = new a6b(-2);
                this.b = new u06(4);
                return;
            case 27:
                this.b = new HashMap();
                this.c = gp2.b;
                return;
            default:
                ng1 c = ng1.c(a.b);
                b02 b02Var = new b02((byte) 15);
                c.getClass();
                zkf.e("Must be called from the main thread.");
                xsa xsaVar = c.c;
                xsaVar.getClass();
                try {
                    h3e h3eVar = xsaVar.a;
                    pyd pydVar = new pyd(b02Var);
                    Parcel R = h3eVar.R();
                    a9e.d(R, pydVar);
                    h3eVar.V(R, 4);
                } catch (RemoteException e2) {
                    xsa.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", h3e.class.getSimpleName());
                }
                this.b = new bb7((byte) 27);
                xsa b2 = c.b();
                this.c = b2;
                b2.a(this);
                e0(b2.c());
                return;
        }
    }

    public static boolean G(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bm2.G(int, int, java.lang.CharSequence):boolean");
    }

    public static gp2 L(gp2 gp2Var, List list) {
        gp2Var.getClass();
        Map map = gp2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new gp2(hashMap);
    }

    public static bm2 Q() {
        bm2 bm2Var;
        bm2 bm2Var2 = d;
        if (bm2Var2 == null) {
            synchronized (bm2.class) {
                bm2Var = d;
                if (bm2Var == null) {
                    bm2Var = new bm2((byte) 0);
                    d = bm2Var;
                }
            }
            return bm2Var;
        }
        return bm2Var2;
    }

    public static void l(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(wb3.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    @Override
    public final u95 B(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        q2e.d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        q2e.d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        q2e.d();
        return new u95(i, iArr[0], i2, i3);
    }

    public final zk0 C() {
        if (((b69) this.b) != null) {
            return new zk0(this);
        }
        uod.j("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override
    public final EGLSurface D(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return q2e.i(eGLContext, eGLDisplay);
    }

    @Override
    public final void E() {
        du0 du0Var = (du0) this.c;
        du0Var.b();
        du0Var.c.invalidate();
    }

    @Override
    public final void E0(Canvas canvas, View view, long j) {
        ((du0) this.c).c.drawChild(canvas, view, j);
    }

    @Override
    public final void F() {
        ((du0) this.c).c.P0(true);
    }

    public final boolean H(int i) {
        return ((ht4) this.b).a.get(i);
    }

    @Override
    public final int I(Object obj) {
        gpb gpbVar;
        yt0 yt0Var = ((du0) this.c).n;
        int indexOf = yt0Var.d.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if ((obj instanceof fi7) && (gpbVar = yt0Var.e) != null) {
            fi7 fi7Var = (fi7) obj;
            ArrayList arrayList = gpbVar.i;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                fi7 fi7Var2 = (fi7) arrayList.get(i);
                if (fi7Var2 == fi7Var || fi7Var2.i1() == fi7Var.i1()) {
                    return yt0Var.d.size() + i;
                }
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final dl6 J(a77 a77Var) {
        Uri uri;
        byte[] bArr;
        bb7 bb7Var = (bb7) this.c;
        if (bb7Var != null && (((uri = (Uri) bb7Var.c) != null && uri.equals(a77Var.n)) || ((bArr = (byte[]) bb7Var.b) != null && Arrays.equals(bArr, a77Var.k)))) {
            dl6 dl6Var = (dl6) ((bb7) this.c).d;
            dl6Var.getClass();
            return dl6Var;
        }
        dl6 J = ((tm0) this.b).J(a77Var);
        if (J == null) {
            return null;
        }
        this.c = new bb7(a77Var, J);
        return J;
    }

    @Override
    public final void K(ii5 ii5Var) {
        int[] iArr;
        w42 w42Var = (w42) this.b;
        du0 du0Var = (du0) this.c;
        int b = du0Var.n.b();
        xt0 xt0Var = du0Var.c;
        int paddingBottom = xt0Var.getPaddingBottom();
        ii5Var.j = false;
        ii5Var.k = false;
        ii5Var.l = b;
        ii5Var.m = 0;
        ii5Var.n = paddingBottom;
        int width = xt0Var.getWidth();
        for (int i : (int[]) ii5Var.c.clone()) {
            w42Var.b(width, cn.M(2.0f), i, cn.M(2.0f));
            int i2 = w42Var.c;
            int i3 = w42Var.b;
            int i4 = w42Var.d;
            int i5 = w42Var.a;
            ii5Var.p(i, i2, (int) (i2 * 1.25f), i3, i4, ds1.i(i5, 1, i3, i2 * i5), 0);
        }
    }

    @Override
    public final float M() {
        return ((du0) this.c).c.getPaddingTop();
    }

    @Override
    public final void N(EGLDisplay eGLDisplay) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            q2e.k((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        q2e.c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        q2e.c("Error terminating display");
    }

    public final int O(int i, int i2, CharSequence charSequence) {
        boolean z;
        int i3;
        int i4;
        int i5;
        boolean z2;
        int i6;
        int i7;
        int i8;
        int i9;
        String str;
        int i10 = ((int[][]) this.b)[j19.F(i)][i2];
        if (i10 > 0) {
            return i10;
        }
        int i11 = i2 + 1;
        if (i11 >= charSequence.length()) {
            z = true;
        } else {
            z = false;
        }
        int[] iArr = {1, 2};
        int i12 = 0;
        int i13 = Integer.MAX_VALUE;
        int i14 = 5;
        for (int i15 = 1; i12 <= i15; i15 = 1) {
            if (G(iArr[i12], i2, charSequence)) {
                int i16 = iArr[i12];
                if (i != i16) {
                    z2 = z;
                    if (i16 != i15) {
                        if (i16 != 2) {
                            if (i16 != 3) {
                                i6 = 4;
                                if (i16 == 4) {
                                    str = "NONE";
                                } else {
                                    throw null;
                                }
                            } else {
                                i6 = 4;
                                str = "C";
                            }
                        } else {
                            i6 = 4;
                            str = "B";
                        }
                    } else {
                        i6 = 4;
                        str = "A";
                    }
                    if (str.equals("A")) {
                        i8 = 1;
                    } else if (str.equals("B")) {
                        i8 = 2;
                    } else if (str.equals("C")) {
                        i8 = 3;
                    } else if (str.equals("SHIFT")) {
                        i8 = i6;
                    } else if (str.equals("NONE")) {
                        i8 = 5;
                    } else {
                        wo6.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i8 = 0;
                    }
                    i7 = 2;
                } else {
                    z2 = z;
                    i6 = 4;
                    i7 = 1;
                    i8 = 5;
                }
                if (!z2) {
                    i7 += O(iArr[i12], i11, charSequence);
                }
                if (i7 < i13) {
                    i13 = i7;
                    i14 = i8;
                }
                if (i == iArr[(i12 + 1) % 2]) {
                    if (!z2) {
                        i9 = O(i, i11, charSequence) + 2;
                    } else {
                        i9 = 2;
                    }
                    if (i9 < i13) {
                        i13 = i9;
                        i14 = i6;
                    }
                }
            } else {
                z2 = z;
            }
            i12++;
            z = z2;
        }
        if (G(3, i2, charSequence)) {
            if (i != 3) {
                i4 = 3;
                i3 = 2;
            } else {
                i3 = 1;
                i4 = 5;
            }
            if (charSequence.charAt(i2) == 241) {
                i5 = 1;
            } else {
                i5 = 2;
            }
            int i17 = i2 + i5;
            if (i17 < charSequence.length()) {
                i3 += O(3, i17, charSequence);
            }
            if (i3 < i13) {
                i13 = i3;
                i14 = i4;
            }
        }
        if (i13 != Integer.MAX_VALUE) {
            ((int[][]) this.b)[j19.F(i)][i2] = i13;
            ((int[][]) this.c)[j19.F(i)][i2] = i14;
            return i13;
        }
        ft7.g(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        return 0;
    }

    public final void P() {
        h82 h82Var = (h82) this.c;
        if (h82Var.Y0 == this.b) {
            h82Var.Y0 = null;
            h82Var.X0 = false;
        }
    }

    public final KeyListener R(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            if (keyListener instanceof s44) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new s44(keyListener);
        }
        return keyListener;
    }

    @Override
    public final int S() {
        return ((du0) this.c).d.J;
    }

    @Override
    public final void T(int i, boolean z) {
        du0 du0Var = (du0) this.c;
        xt0 xt0Var = du0Var.c;
        if (z) {
            cza czaVar = du0Var.J;
            du0Var.b = i;
            czaVar.H = i;
            yxa.G(i);
        }
        xt0Var.J1();
        cn.Z3(xt0Var);
        du0Var.b();
        xt0Var.invalidate();
    }

    public final boolean U() {
        if (((am2) ((bb7) this.b).d) != null) {
            return true;
        }
        return false;
    }

    public void V(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                xh8 R = xh8.R(absSeekBar.getContext(), attributeSet, e, i);
                Drawable H = R.H(0);
                if (H != null) {
                    if (H instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) H;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable d0 = d0(animationDrawable.getFrame(i2), true);
                            d0.setLevel(10000);
                            animationDrawable2.addFrame(d0, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        H = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(H);
                }
                Drawable H2 = R.H(1);
                if (H2 != null) {
                    absSeekBar.setProgressDrawable(d0(H2, false));
                }
                R.X();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, qj9.i, i, 0);
                try {
                    if (obtainStyledAttributes.hasValue(14)) {
                        z = obtainStyledAttributes.getBoolean(14, true);
                    }
                    obtainStyledAttributes.recycle();
                    b0(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public final p44 W(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        ew6 ew6Var = (ew6) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            ab7 ab7Var = (ab7) ew6Var.a;
            if (!(inputConnection instanceof p44)) {
                inputConnection = new p44((EditText) ab7Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (p44) inputConnection2;
    }

    public final void X(gp2 gp2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!L(gp2Var, list).equals(L((gp2) this.c, list))) {
                    throw null;
                }
            } else {
                w5c.o();
                return;
            }
        }
        this.c = gp2Var;
    }

    public final void Y(long j, byte[] bArr) {
        File file;
        char c;
        long j2;
        int i = j38.t2;
        m50 m50Var = (m50) this.c;
        if (m50Var.h) {
            m50Var.h = false;
            m50Var.b.i();
            return;
        }
        a60 a60Var = m50Var.b;
        a60Var.getClass();
        a60.s();
        x50 x50Var = a60Var.z;
        s57 s57Var = null;
        if (a60Var.G == 5 && x50Var != null) {
            file = x50Var.b;
        } else {
            file = null;
        }
        l17 l17Var = (l17) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = l17Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            tk4.e("AudioRecorderV2 failed", illegalStateException);
            j38.f(mediaController.j1).k(j38.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            return;
        }
        MediaController mediaController2 = l17Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.E0(file, j, bArr);
        s57 s57Var2 = mediaController2.F1;
        mediaController2.F1 = null;
        j38.f(mediaController2.j1).k(j38.q2, new Object[0]);
        int i2 = mediaController2.j1;
        if (s57Var2 != null) {
            j38.f(i2).k(i, Integer.valueOf(mediaController2.i1), mediaController2.h1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(s57Var2.d), Float.valueOf(s57Var2.e));
        } else {
            x57 e0 = x57.e0(i2);
            long j3 = mediaController2.m1;
            long j4 = mediaController2.n1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.D1;
            if (mediaController2.h1 == null) {
                c = 2;
                j2 = j3;
            } else {
                s57Var = new s57();
                s57Var.a = absolutePath;
                c = 2;
                j2 = j3;
                s57Var.b = mediaController2.l1;
                s57Var.c = z;
                s57Var.d = 0.0f;
                s57Var.e = 1.0f;
            }
            e0.F1(j2, j4, s57Var);
            j38 f2 = j38.f(mediaController2.j1);
            Integer valueOf = Integer.valueOf(mediaController2.i1);
            TLRPC.TL_document tL_document = mediaController2.h1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (s57Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
        }
    }

    @Override
    public final dl6 Z(byte[] bArr) {
        byte[] bArr2;
        bb7 bb7Var = (bb7) this.c;
        if (bb7Var != null && (bArr2 = (byte[]) bb7Var.b) != null && Arrays.equals(bArr2, bArr)) {
            dl6 dl6Var = (dl6) ((bb7) this.c).d;
            dl6Var.getClass();
            return dl6Var;
        }
        dl6 Z = ((tm0) this.b).Z(bArr);
        this.c = new bb7(bArr, Z);
        return Z;
    }

    @Override
    public final void a(rra rraVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((rg1) rraVar).a() + " " + i);
        ((bb7) this.b).t0(null);
    }

    public final void a0(gm2 gm2Var) {
        dm2 dm2Var;
        gm2 gm2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        bb7 bb7Var = (bb7) this.b;
        gm2 gm2Var3 = (gm2) bb7Var.c;
        if (hq.w()) {
            if (gm2Var3 == null) {
                if (gm2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = gm2Var3.a;
                if (gm2Var != null && arrayList.size() == gm2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        fm2 d2 = gm2Var3.d(i);
                        fm2 d3 = gm2Var.d(i);
                        if (d2 == null) {
                            if (d3 == null) {
                            }
                        } else if (d3 != null && Objects.equals(d2.a, d3.a) && Objects.equals(d2.b, d3.b) && Objects.equals(d2.c, d3.c) && d2.d.equals(d3.d) && d2.e == d3.e && d2.f == d3.f) {
                        }
                    }
                    return;
                }
            }
        }
        if (((am2) bb7Var.d) != null && gm2Var != null) {
            bb7Var.j(gm2Var);
        }
        if (((am2) bb7Var.d) != null && (gm2Var2 = (gm2) bb7Var.c) != null) {
            bb7Var.o0(gm2Var2);
        }
        if (gm2Var != null && gm2Var.a.size() > 0 && !gm2Var.d(0).a.startsWith("audio/") && (dm2Var = (dm2) bb7Var.b) != null) {
            dm2Var.k(null, null);
        }
        am2 am2Var = (am2) bb7Var.d;
        if (am2Var != null && gm2Var != null) {
            am2Var.d = gm2Var;
            am2Var.g = 0;
            am2Var.h = 0;
            am2Var.p();
        }
        bb7Var.c = gm2Var;
    }

    @Override
    public final void b(rra rraVar) {
        rg1 rg1Var = (rg1) rraVar;
        Log.d("CAST_SESSION", "onSessionStarting " + rg1Var.a());
        e0(rg1Var);
    }

    public final void b0(boolean z) {
        e64 e64Var = (e64) ((ab7) ((ew6) this.c).a).c;
        if (e64Var.c != z) {
            if (e64Var.b != null) {
                k44 a = k44.a();
                d64 d64Var = e64Var.b;
                a.getClass();
                elf.a(d64Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(d64Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            e64Var.c = z;
            if (z) {
                e64.a(e64Var.a, k44.a().b());
            }
        }
    }

    @Override
    public final Object b1(Uri uri, qc3 qc3Var) {
        cp4 cp4Var = (cp4) ((cf8) this.b).b1(uri, qc3Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (cp4) cp4Var.a(list);
        }
        return cp4Var;
    }

    @Override
    public final int c(View view) {
        if ((view instanceof d2b) && (view.getLayoutParams() instanceof hp9)) {
            ((du0) this.c).c.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    public final void c0(b69 b69Var) {
        this.b = b69Var;
        if (b69Var.a() != null) {
            b69Var.a().getClass();
            String str = b69Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    @Override
    public final void close() {
        ((qt2) this.c).m1.E(0);
    }

    @Override
    public final void d(rra rraVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((rg1) rraVar).a() + " " + i);
    }

    public final Drawable d0(Drawable drawable, boolean z) {
        boolean z2;
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            int numberOfLayers = layerDrawable.getNumberOfLayers();
            Drawable[] drawableArr = new Drawable[numberOfLayers];
            for (int i = 0; i < numberOfLayers; i++) {
                int id = layerDrawable.getId(i);
                Drawable drawable2 = layerDrawable.getDrawable(i);
                if (id != 16908301 && id != 16908303) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                drawableArr[i] = d0(drawable2, z2);
            }
            LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
            for (int i2 = 0; i2 < numberOfLayers; i2++) {
                layerDrawable2.setId(i2, layerDrawable.getId(i2));
                layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
                layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
                layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
                layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
                layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
                layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
                layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
                layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
                layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
            }
            return layerDrawable2;
        } else if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            if (z) {
                return new ClipDrawable(shapeDrawable, 3, 1);
            }
            return shapeDrawable;
        } else {
            return drawable;
        }
    }

    @Override
    public final void dismiss() {
        ((rl3) this.c).dismiss();
    }

    @Override
    public final void e(rra rraVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((rg1) rraVar).a());
    }

    public final void e0(rg1 rg1Var) {
        String str;
        String M0;
        bb7 bb7Var = (bb7) this.b;
        if (rg1Var != null) {
            zkf.e("Must be called from the main thread.");
            lr9 lr9Var = rg1Var.j;
            String a = rg1Var.a();
            if (!TextUtils.isEmpty(a) && lr9Var != null) {
                am2 am2Var = (am2) bb7Var.d;
                if (am2Var == null || !TextUtils.equals(am2Var.c.a(), a)) {
                    bb7Var.t0(new am2(rg1Var, (xsa) this.c, lr9Var));
                    zkf.e("Must be called from the main thread.");
                    CastDevice castDevice = rg1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer r0 = PhotoViewer.r0();
                    dm2.h();
                    if (r0.I != null && r0.i0 != null && r0.W0()) {
                        d61 d61Var = new d61(r0.i0, new cb3());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = xo6.a0(null, null, 2131752025, str);
                        } else {
                            M0 = xo6.M0(2131752026, null);
                        }
                        d61Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    @Override
    public final void f(rra rraVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((rg1) rraVar).a() + " " + z);
    }

    @Override
    public final int f0() {
        return cn.M(18.0f);
    }

    @Override
    public final boolean g() {
        return !((du0) this.c).J.L.a;
    }

    public final void g0(ArrayList arrayList) {
        e78 e78Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((d78) arrayList.get(i)).a == 1) {
                try {
                    e78Var = new e78((d78) arrayList.get(i));
                } catch (c78 unused) {
                    e78Var = null;
                }
                this.c = e78Var;
            }
        }
    }

    @Override
    public final void h(w91 w91Var, ga1 ga1Var, boolean z) {
        rl3 rl3Var = (rl3) this.c;
        ql3 ql3Var = rl3Var.R1;
        if (ga1Var != null) {
            ((ha1) this.b).i(ga1Var);
            rl3Var.Y1.e();
            ha1 ha1Var = rl3Var.a2;
            of5[] of5VarArr = rl3Var.V1;
            jl2[] jl2VarArr = rl3Var.W1;
            jl2 jl2Var = jl2VarArr[0];
            if (jl2Var != null) {
                of5 of5Var = of5VarArr[0];
                boolean z2 = ha1Var.m;
                of5Var.b = z2;
                jl2Var.c(z2, true);
            }
            jl2 jl2Var2 = jl2VarArr[1];
            if (jl2Var2 != null) {
                of5 of5Var2 = of5VarArr[1];
                boolean z3 = ha1Var.n;
                of5Var2.b = z3;
                jl2Var2.c(z3, true);
            }
            jl2 jl2Var3 = jl2VarArr[2];
            if (jl2Var3 != null) {
                of5 of5Var3 = of5VarArr[2];
                boolean z4 = ha1Var.o;
                of5Var3.b = z4;
                jl2Var3.c(z4, true);
            }
            jl2 jl2Var4 = jl2VarArr[3];
            if (jl2Var4 != null) {
                of5 of5Var4 = of5VarArr[3];
                boolean z5 = ha1Var.p;
                of5Var4.b = z5;
                jl2Var4.c(z5, true);
            }
            jl2 jl2Var5 = jl2VarArr[4];
            if (jl2Var5 != null) {
                of5 of5Var5 = of5VarArr[4];
                boolean z6 = ha1Var.q;
                of5Var5.b = z6;
                jl2Var5.c(z6, true);
            }
            rl3Var.U1.a(ql3Var.d(), true);
            ql3Var.c(true);
        }
    }

    public final int h0(int i) {
        synchronized (h) {
            int i2 = ((SparseIntArray) this.b).get(i, -1);
            if (i2 != -1) {
                return i2;
            }
            int i3 = n;
            n = i3 + 1;
            ((SparseIntArray) this.b).append(i, i3);
            ((SparseIntArray) this.c).append(i3, i);
            return i3;
        }
    }

    @Override
    public final int i() {
        return 0;
    }

    @Override
    public final void j(rra rraVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((rg1) rraVar).a() + " " + i);
    }

    @Override
    public final void k(rra rraVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((rg1) rraVar).a() + " " + i);
    }

    @Override
    public final EGLContext n(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext h2 = q2e.h((EGLContext) this.b, eGLDisplay, i, iArr);
        ((ArrayList) this.c).add(h2);
        return h2;
    }

    @Override
    public final Object o(int i) {
        yt0 yt0Var = ((du0) this.c).n;
        if (i >= 0) {
            if (i < yt0Var.d.size()) {
                return yt0Var.d.get(i);
            }
            int size = i - yt0Var.d.size();
            gpb gpbVar = yt0Var.e;
            if (gpbVar != null && size < gpbVar.i.size()) {
                return yt0Var.e.i.get(size);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void p(boolean z) {
        lb1 lb1Var = ((jb1) this.c).b;
        lb1Var.y.finishFragment();
        ob1 ob1Var = lb1Var.y;
        ((yx1) this.b).q6(ob1Var.T, ob1Var.U + 86400, z);
    }

    @Override
    public final void q(long j) {
        ((e) this.b).presentFragment(yx1.na(j));
        ((qt2) this.c).dismiss();
    }

    @Override
    public final EGLSurface s(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        int[] iArr;
        int[] iArr2 = q2e.e;
        if (i != 3 && i != 10) {
            if (i != 7 && i != 6) {
                wo6.j(dg9.m(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = q2e.b;
            if (!z) {
                if (i == 6) {
                    if (q2e.s()) {
                        iArr2 = q2e.c;
                    } else {
                        throw new w95("BT.2020 PQ OpenGL output isn't supported.");
                    }
                } else if (q2e.t("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                    iArr2 = q2e.d;
                } else {
                    throw new w95("BT.2020 HLG OpenGL output isn't supported.");
                }
            }
        } else {
            iArr = q2e.a;
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, q2e.q(eGLDisplay, iArr), obj, iArr2, 0);
        q2e.c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    @Override
    public final void t() {
        ((du0) this.c).c.J1();
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        v33 v33Var = (v33) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            am4 am4Var = v33Var.g;
            for (File file : am4.e(((File) am4Var.c).listFiles(v33.r))) {
                file.delete();
            }
            am4 am4Var2 = v33Var.m.b.b;
            e53.b(am4.e(((File) am4Var2.e).listFiles()));
            e53.b(am4.e(((File) am4Var2.f).listFiles()));
            e53.b(am4.e(((File) am4Var2.h).listFiles()));
            v33Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        ub3 ub3Var = v33Var.b;
        if (booleanValue) {
            ub3Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((g53) v33Var.e.b, new ew6(this));
        }
        w5c.h("An invalid data collection token was used.");
        return null;
    }

    @Override
    public final void u() {
        ((k04) this.c).b(((t04) this.b).getText());
    }

    @Override
    public final void v(float f2, float f3, int i, int i2) {
        du0 du0Var = (du0) this.c;
        vuc vucVar = du0Var.d;
        vucVar.x1(i);
        xt0 xt0Var = du0Var.c;
        du0Var.d(xt0Var.getWidth());
        xt0Var.e0();
        if (i2 >= 0) {
            f2 = f3;
        } else {
            i2 = 0;
        }
        vucVar.g1(i2, Math.round(f2) - xt0Var.getPaddingTop());
    }

    @Override
    public final void w(rra rraVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((rg1) rraVar).a() + " " + str);
    }

    @Override
    public final boolean x(float f2) {
        du0 du0Var = (du0) this.c;
        xt0 xt0Var = du0Var.c;
        cza czaVar = du0Var.J;
        if (du0Var.a != null && du0Var.getParent() != null && czaVar.n.getCurrentView() == du0Var && !czaVar.L.r1 && !du0Var.y && du0Var.n.b() > 0 && !xt0Var.getFastScroll().n && f2 >= xt0Var.getPaddingTop() - cn.M(2.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void y() {
        qt2 qt2Var = (qt2) this.c;
        qt2Var.u1.d.j3.O(true);
        qt2Var.t1.d.j3.O(true);
    }

    @Override
    public final void z(rra rraVar, String str) {
        rg1 rg1Var = (rg1) rraVar;
        Log.d("CAST_SESSION", "onSessionStarted " + rg1Var.a() + " " + str);
        e0(rg1Var);
    }

    @Override
    public final void A() {
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void r() {
    }

    public bm2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public bm2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public bm2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public bm2(byte b, boolean z) {
        this.a = b;
    }

    public bm2(am4 am4Var) {
        this.a = (byte) 2;
        this.b = am4Var;
        this.c = f;
    }

    public bm2(EditText editText) {
        this.a = (byte) 5;
        this.b = editText;
        this.c = new ew6(editText);
    }

    public bm2(Context context) {
        this.a = (byte) 20;
        this.b = context.getApplicationContext();
        this.c = new mf3((byte) 16);
    }

    public bm2(kc3 kc3Var) {
        this.a = (byte) 19;
        n61 n61Var = new n61((byte) 0);
        n61Var.c = new wuf((byte) 18);
        this.c = n61Var;
        this.b = kc3Var;
    }

    public bm2(ht4 ht4Var, SparseArray sparseArray) {
        this.a = (byte) 4;
        this.b = ht4Var;
        SparseBooleanArray sparseBooleanArray = ht4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = ht4Var.a(i);
            pl plVar = (pl) sparseArray.get(a);
            plVar.getClass();
            sparseArray2.append(a, plVar);
        }
        this.c = sparseArray2;
    }

    public bm2(String str) {
        this.a = (byte) 28;
        this.c = null;
        this.b = str;
    }

    public bm2(Set set) {
        this.a = (byte) 25;
        alf.q(!set.isEmpty());
        alf.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", r14.e.containsAll(set));
        this.c = n16.q(set);
        this.b = new u06(4);
    }

    public bm2(List list) {
        this.a = (byte) 25;
        int i = n16.c;
        this.c = new a6b(-2);
        u06 u06Var = new u06(4);
        u06Var.d(list);
        this.b = u06Var;
    }

    public bm2(g54 g54Var) {
        this.a = (byte) 26;
        this.c = g54Var;
    }

    public bm2(du0 du0Var) {
        this.a = (byte) 10;
        this.c = du0Var;
        this.b = new w42();
    }

    @Override
    public final void m(Canvas canvas, float f2, float f3, float f4, float f5, boolean z) {
    }
}
