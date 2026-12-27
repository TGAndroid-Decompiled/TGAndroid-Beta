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
public class sl2 implements qsa, wh5, ai5, qm0, rs7, pt2, SuccessContinuation, h95, ja1, m04, xe8 {
    public static volatile sl2 d;
    public static final int[] e = {16843067, 16843068};
    public static final ju7 f = new Object();
    public static final Object h = new Object();
    public static int n;
    public final byte a;
    public Object b;
    public Object c;

    public sl2(byte b) {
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
                int i = f16.c;
                this.c = new t5b(-2);
                this.b = new m06(4);
                return;
            case 27:
                this.b = new HashMap();
                this.c = yo2.b;
                return;
            default:
                hg1 c = hg1.c(a.b);
                uz1 uz1Var = new uz1((byte) 15);
                c.getClass();
                g4h.e("Must be called from the main thread.");
                psa psaVar = c.c;
                psaVar.getClass();
                try {
                    omf omfVar = psaVar.a;
                    whf whfVar = new whf(uz1Var);
                    Parcel R = omfVar.R();
                    hsf.d(R, whfVar);
                    omfVar.V(R, 4);
                } catch (RemoteException e2) {
                    psa.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", omf.class.getSimpleName());
                }
                this.b = new ta7((byte) 27);
                psa b2 = c.b();
                this.c = b2;
                b2.a(this);
                e0(b2.c());
                return;
        }
    }

    public static boolean J(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl2.J(int, int, java.lang.CharSequence):boolean");
    }

    public static yo2 P(yo2 yo2Var, List list) {
        yo2Var.getClass();
        Map map = yo2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new yo2(hashMap);
    }

    public static sl2 R() {
        sl2 sl2Var;
        sl2 sl2Var2 = d;
        if (sl2Var2 == null) {
            synchronized (sl2.class) {
                sl2Var = d;
                if (sl2Var == null) {
                    sl2Var = new sl2((byte) 0);
                    d = sl2Var;
                }
            }
            return sl2Var;
        }
        return sl2Var2;
    }

    public static void a(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(ie3.a[i]);
        if (i2 != 0) {
            iArr2[0] = (iArr2[0] + 1) % 103;
        }
        iArr[0] = ((i * iArr2[0]) + iArr[0]) % 103;
    }

    @Override
    public final void A() {
        ((yt0) this.c).c.P0(true);
    }

    @Override
    public final void B(long j) {
        ((e) this.b).presentFragment(rx1.ra(j));
        ((it2) this.c).dismiss();
    }

    @Override
    public final void C(jra jraVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((lg1) jraVar).a() + " " + str);
    }

    @Override
    public final void D(jra jraVar, String str) {
        lg1 lg1Var = (lg1) jraVar;
        Log.d("CAST_SESSION", "onSessionStarted " + lg1Var.a() + " " + str);
        e0(lg1Var);
    }

    @Override
    public final int E(Object obj) {
        zob zobVar;
        tt0 tt0Var = ((yt0) this.c).n;
        int indexOf = tt0Var.d.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if ((obj instanceof vh7) && (zobVar = tt0Var.e) != null) {
            vh7 vh7Var = (vh7) obj;
            ArrayList arrayList = zobVar.i;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                vh7 vh7Var2 = (vh7) arrayList.get(i);
                if (vh7Var2 == vh7Var || vh7Var2.i1() == vh7Var.i1()) {
                    return tt0Var.d.size() + i;
                }
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final EGLSurface F(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return ylf.i(eGLContext, eGLDisplay);
    }

    @Override
    public final void G(zh5 zh5Var) {
        int[] iArr;
        p42 p42Var = (p42) this.b;
        yt0 yt0Var = (yt0) this.c;
        int b = yt0Var.n.b();
        st0 st0Var = yt0Var.c;
        int paddingBottom = st0Var.getPaddingBottom();
        zh5Var.j = false;
        zh5Var.k = false;
        zh5Var.l = b;
        zh5Var.m = 0;
        zh5Var.n = paddingBottom;
        int width = st0Var.getWidth();
        for (int i : (int[]) zh5Var.c.clone()) {
            p42Var.b(width, an.M(2.0f), i, an.M(2.0f));
            int i2 = p42Var.c;
            int i3 = p42Var.b;
            int i4 = p42Var.d;
            int i5 = p42Var.a;
            zh5Var.p(i, i2, (int) (i2 * 1.25f), i3, i4, xr1.i(i5, 1, i3, i2 * i5), 0);
        }
    }

    @Override
    public final void H(EGLDisplay eGLDisplay) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            ylf.k((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        ylf.c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        ylf.c("Error terminating display");
    }

    @Override
    public final float I() {
        return ((yt0) this.c).c.getPaddingTop();
    }

    @Override
    public final int K() {
        return ((yt0) this.c).d.J;
    }

    public final void L(int i, int i2, CharSequence charSequence) {
        boolean z;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        String str;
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
            if (J(iArr[i12], i2, charSequence)) {
                int i16 = iArr[i12];
                if (i != i16) {
                    i6 = i11;
                    if (i16 != i15) {
                        if (i16 != 2) {
                            if (i16 != 3) {
                                i7 = 4;
                                if (i16 == 4) {
                                    str = "NONE";
                                } else {
                                    throw null;
                                }
                            } else {
                                i7 = 4;
                                str = "C";
                            }
                        } else {
                            i7 = 4;
                            str = "B";
                        }
                    } else {
                        i7 = 4;
                        str = "A";
                    }
                    if (str.equals("A")) {
                        i9 = 1;
                    } else if (str.equals("B")) {
                        i9 = 2;
                    } else if (str.equals("C")) {
                        i9 = 3;
                    } else if (str.equals("SHIFT")) {
                        i9 = i7;
                    } else if (str.equals("NONE")) {
                        i9 = 5;
                    } else {
                        po6.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
                        i9 = 0;
                    }
                    i8 = 2;
                } else {
                    i6 = i11;
                    i7 = 4;
                    i8 = 1;
                    i9 = 5;
                }
                if (!z) {
                    i8 += ((int[][]) this.b)[g19.F(iArr[i12])][i6];
                }
                if (i8 < i13) {
                    i13 = i8;
                    i14 = i9;
                }
                if (i == iArr[(i12 + 1) % 2]) {
                    if (!z) {
                        i10 = ((int[][]) this.b)[g19.F(i)][i6] + 2;
                    } else {
                        i10 = 2;
                    }
                    if (i10 < i13) {
                        i13 = i10;
                        i14 = i7;
                    }
                }
            } else {
                i6 = i11;
            }
            i12++;
            i11 = i6;
        }
        if (J(3, i2, charSequence)) {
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
                i3 += ((int[][]) this.b)[2][i17];
            }
            if (i3 < i13) {
                i13 = i3;
                i14 = i4;
            }
        }
        if (i13 != Integer.MAX_VALUE) {
            ((int[][]) this.b)[g19.F(i)][i2] = i13;
            ((int[][]) this.c)[g19.F(i)][i2] = i14;
            return;
        }
        bt7.i(charSequence.charAt(i2), "Bad character in input: ASCII value=");
    }

    @Override
    public final xk6 M(t67 t67Var) {
        Uri uri;
        byte[] bArr;
        ta7 ta7Var = (ta7) this.c;
        if (ta7Var != null && (((uri = (Uri) ta7Var.c) != null && uri.equals(t67Var.n)) || ((bArr = (byte[]) ta7Var.b) != null && Arrays.equals(bArr, t67Var.k)))) {
            xk6 xk6Var = (xk6) ((ta7) this.c).d;
            xk6Var.getClass();
            return xk6Var;
        }
        xk6 M = ((qm0) this.b).M(t67Var);
        if (M == null) {
            return null;
        }
        this.c = new ta7(t67Var, M);
        return M;
    }

    @Override
    public final void N(int i, boolean z) {
        yt0 yt0Var = (yt0) this.c;
        st0 st0Var = yt0Var.c;
        if (z) {
            tya tyaVar = yt0Var.J;
            yt0Var.b = i;
            tyaVar.H = i;
            pxa.G(i);
        }
        st0Var.K1();
        an.a4(st0Var);
        yt0Var.b();
        st0Var.invalidate();
    }

    public final boolean O(int i) {
        return ((at4) this.b).a.get(i);
    }

    public final void Q() {
        a82 a82Var = (a82) this.c;
        if (a82Var.Y0 == this.b) {
            a82Var.Y0 = null;
            a82Var.X0 = false;
        }
    }

    @Override
    public final xk6 S(byte[] bArr) {
        byte[] bArr2;
        ta7 ta7Var = (ta7) this.c;
        if (ta7Var != null && (bArr2 = (byte[]) ta7Var.b) != null && Arrays.equals(bArr2, bArr)) {
            xk6 xk6Var = (xk6) ((ta7) this.c).d;
            xk6Var.getClass();
            return xk6Var;
        }
        xk6 S = ((qm0) this.b).S(bArr);
        this.c = new ta7(bArr, S);
        return S;
    }

    @Override
    public final void T() {
        it2 it2Var = (it2) this.c;
        it2Var.u1.d.j3.O(true);
        it2Var.t1.d.j3.O(true);
    }

    public final KeyListener U(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            if (keyListener instanceof n44) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new n44(keyListener);
        }
        return keyListener;
    }

    public final boolean V() {
        if (((rl2) ((ta7) this.b).d) != null) {
            return true;
        }
        return false;
    }

    public void W(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                sh8 T = sh8.T(absSeekBar.getContext(), attributeSet, e, i);
                Drawable L = T.L(0);
                if (L != null) {
                    if (L instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) L;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable d0 = d0(animationDrawable.getFrame(i2), true);
                            d0.setLevel(10000);
                            animationDrawable2.addFrame(d0, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        L = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(L);
                }
                Drawable L2 = T.L(1);
                if (L2 != null) {
                    absSeekBar.setProgressDrawable(d0(L2, false));
                }
                T.X();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, lj9.i, i, 0);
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

    public final k44 X(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        hk3 hk3Var = (hk3) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            sa7 sa7Var = (sa7) hk3Var.b;
            if (!(inputConnection instanceof k44)) {
                inputConnection = new k44((EditText) sa7Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (k44) inputConnection2;
    }

    public final void Y(yo2 yo2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!P(yo2Var, list).equals(P((yo2) this.c, list))) {
                    throw null;
                }
            } else {
                zwd.f();
                return;
            }
        }
        this.c = yo2Var;
    }

    @Override
    public final Object Y0(Uri uri, ic3 ic3Var) {
        to4 to4Var = (to4) ((xe8) this.b).Y0(uri, ic3Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (to4) to4Var.a(list);
        }
        return to4Var;
    }

    public final void Z(long j, byte[] bArr) {
        File file;
        char c;
        long j2;
        int i = e38.t2;
        k50 k50Var = (k50) this.c;
        if (k50Var.h) {
            k50Var.h = false;
            k50Var.b.i();
            return;
        }
        y50 y50Var = k50Var.b;
        y50Var.getClass();
        y50.s();
        v50 v50Var = y50Var.z;
        l57 l57Var = null;
        if (y50Var.G == 5 && v50Var != null) {
            file = v50Var.b;
        } else {
            file = null;
        }
        e17 e17Var = (e17) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = e17Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            mk4.e("AudioRecorderV2 failed", illegalStateException);
            e38.f(mediaController.j1).k(e38.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            return;
        }
        MediaController mediaController2 = e17Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.E0(file, j, bArr);
        l57 l57Var2 = mediaController2.F1;
        mediaController2.F1 = null;
        e38.f(mediaController2.j1).k(e38.q2, new Object[0]);
        int i2 = mediaController2.j1;
        if (l57Var2 != null) {
            e38.f(i2).k(i, Integer.valueOf(mediaController2.i1), mediaController2.h1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(l57Var2.d), Float.valueOf(l57Var2.e));
        } else {
            q57 e0 = q57.e0(i2);
            long j3 = mediaController2.m1;
            long j4 = mediaController2.n1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.D1;
            if (mediaController2.h1 == null) {
                c = 2;
                j2 = j3;
            } else {
                l57Var = new l57();
                l57Var.a = absolutePath;
                c = 2;
                j2 = j3;
                l57Var.b = mediaController2.l1;
                l57Var.c = z;
                l57Var.d = 0.0f;
                l57Var.e = 1.0f;
            }
            e0.F1(j2, j4, l57Var);
            e38 f2 = e38.f(mediaController2.j1);
            Integer valueOf = Integer.valueOf(mediaController2.i1);
            TLRPC.TL_document tL_document = mediaController2.h1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (l57Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
        }
    }

    public final void a0(xl2 xl2Var) {
        ul2 ul2Var;
        xl2 xl2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        ta7 ta7Var = (ta7) this.b;
        xl2 xl2Var3 = (xl2) ta7Var.c;
        if (fq.w()) {
            if (xl2Var3 == null) {
                if (xl2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = xl2Var3.a;
                if (xl2Var != null && arrayList.size() == xl2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        wl2 a = xl2Var3.a(i);
                        wl2 a2 = xl2Var.a(i);
                        if (a == null) {
                            if (a2 == null) {
                            }
                        } else if (a2 != null && Objects.equals(a.a, a2.a) && Objects.equals(a.b, a2.b) && Objects.equals(a.c, a2.c) && a.d.equals(a2.d) && a.e == a2.e && a.f == a2.f) {
                        }
                    }
                    return;
                }
            }
        }
        if (((rl2) ta7Var.d) != null && xl2Var != null) {
            ta7Var.j(xl2Var);
        }
        if (((rl2) ta7Var.d) != null && (xl2Var2 = (xl2) ta7Var.c) != null) {
            ta7Var.l0(xl2Var2);
        }
        if (xl2Var != null && xl2Var.a.size() > 0 && !xl2Var.a(0).a.startsWith("audio/") && (ul2Var = (ul2) ta7Var.b) != null) {
            ul2Var.k(null, null);
        }
        rl2 rl2Var = (rl2) ta7Var.d;
        if (rl2Var != null && xl2Var != null) {
            rl2Var.d = xl2Var;
            rl2Var.g = 0;
            rl2Var.h = 0;
            rl2Var.p();
        }
        ta7Var.c = xl2Var;
    }

    @Override
    public final EGLContext b(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext h2 = ylf.h((EGLContext) this.b, eGLDisplay, i, iArr);
        ((ArrayList) this.c).add(h2);
        return h2;
    }

    public final void b0(boolean z) {
        y54 y54Var = (y54) ((sa7) ((hk3) this.c).b).c;
        if (y54Var.c != z) {
            if (y54Var.b != null) {
                f44 a = f44.a();
                x54 x54Var = y54Var.b;
                a.getClass();
                l4h.a(x54Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(x54Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            y54Var.c = z;
            if (z) {
                y54.a(y54Var.a, f44.a().b());
            }
        }
    }

    @Override
    public final int c(View view) {
        if ((view instanceof v1b) && (view.getLayoutParams() instanceof bp9)) {
            ((yt0) this.c).c.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    public final void c0(w59 w59Var) {
        this.b = w59Var;
        if (w59Var.a() != null) {
            w59Var.a().getClass();
            String str = w59Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    @Override
    public final void close() {
        ((it2) this.c).m1.E(0);
    }

    @Override
    public final void d(jra jraVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((lg1) jraVar).a() + " " + i);
        ((ta7) this.b).r0(null);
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
        ((kl3) this.c).dismiss();
    }

    public final void e0(lg1 lg1Var) {
        String str;
        String M0;
        ta7 ta7Var = (ta7) this.b;
        if (lg1Var != null) {
            g4h.e("Must be called from the main thread.");
            fr9 fr9Var = lg1Var.j;
            String a = lg1Var.a();
            if (!TextUtils.isEmpty(a) && fr9Var != null) {
                rl2 rl2Var = (rl2) ta7Var.d;
                if (rl2Var == null || !TextUtils.equals(rl2Var.c.a(), a)) {
                    ta7Var.r0(new rl2(lg1Var, (psa) this.c, fr9Var));
                    g4h.e("Must be called from the main thread.");
                    CastDevice castDevice = lg1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer s0 = PhotoViewer.s0();
                    ul2.h();
                    if (s0.I != null && s0.i0 != null && s0.W0()) {
                        x51 x51Var = new x51(s0.i0, new ua3());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = qo6.a0(null, null, 2131752025, str);
                        } else {
                            M0 = qo6.M0(2131752026, null);
                        }
                        x51Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    @Override
    public final void f(q91 q91Var, aa1 aa1Var, boolean z) {
        kl3 kl3Var = (kl3) this.c;
        jl3 jl3Var = kl3Var.R1;
        if (aa1Var != null) {
            ((ba1) this.b).i(aa1Var);
            kl3Var.Y1.e();
            ba1 ba1Var = kl3Var.a2;
            gf5[] gf5VarArr = kl3Var.V1;
            al2[] al2VarArr = kl3Var.W1;
            al2 al2Var = al2VarArr[0];
            if (al2Var != null) {
                gf5 gf5Var = gf5VarArr[0];
                boolean z2 = ba1Var.m;
                gf5Var.b = z2;
                al2Var.c(z2, true);
            }
            al2 al2Var2 = al2VarArr[1];
            if (al2Var2 != null) {
                gf5 gf5Var2 = gf5VarArr[1];
                boolean z3 = ba1Var.n;
                gf5Var2.b = z3;
                al2Var2.c(z3, true);
            }
            al2 al2Var3 = al2VarArr[2];
            if (al2Var3 != null) {
                gf5 gf5Var3 = gf5VarArr[2];
                boolean z4 = ba1Var.o;
                gf5Var3.b = z4;
                al2Var3.c(z4, true);
            }
            al2 al2Var4 = al2VarArr[3];
            if (al2Var4 != null) {
                gf5 gf5Var4 = gf5VarArr[3];
                boolean z5 = ba1Var.p;
                gf5Var4.b = z5;
                al2Var4.c(z5, true);
            }
            al2 al2Var5 = al2VarArr[4];
            if (al2Var5 != null) {
                gf5 gf5Var5 = gf5VarArr[4];
                boolean z6 = ba1Var.q;
                gf5Var5.b = z6;
                al2Var5.c(z6, true);
            }
            kl3Var.U1.a(jl3Var.d(), true);
            jl3Var.c(true);
        }
    }

    public final void f0(ArrayList arrayList) {
        z68 z68Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((y68) arrayList.get(i)).a == 1) {
                try {
                    z68Var = new z68((y68) arrayList.get(i));
                } catch (x68 unused) {
                    z68Var = null;
                }
                this.c = z68Var;
            }
        }
    }

    @Override
    public final boolean g() {
        return !((yt0) this.c).J.L.a;
    }

    public final int g0(int i) {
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
    public final void h() {
        ((e04) this.c).b(((o04) this.b).getText());
    }

    @Override
    public final Object i(int i) {
        tt0 tt0Var = ((yt0) this.c).n;
        if (i >= 0) {
            if (i < tt0Var.d.size()) {
                return tt0Var.d.get(i);
            }
            int size = i - tt0Var.d.size();
            zob zobVar = tt0Var.e;
            if (zobVar != null && size < zobVar.i.size()) {
                return tt0Var.e.i.get(size);
            }
            return null;
        }
        return null;
    }

    @Override
    public final EGLSurface j(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        int[] iArr;
        int[] iArr2 = ylf.e;
        if (i != 3 && i != 10) {
            if (i != 7 && i != 6) {
                po6.j(ayb.i(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = ylf.b;
            if (!z) {
                if (i == 6) {
                    if (ylf.s()) {
                        iArr2 = ylf.c;
                    } else {
                        throw new q95("BT.2020 PQ OpenGL output isn't supported.");
                    }
                } else if (ylf.t("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                    iArr2 = ylf.d;
                } else {
                    throw new q95("BT.2020 HLG OpenGL output isn't supported.");
                }
            }
        } else {
            iArr = ylf.a;
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, ylf.q(eGLDisplay, iArr), obj, iArr2, 0);
        ylf.c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    @Override
    public final void j0(Canvas canvas, View view, long j) {
        ((yt0) this.c).c.drawChild(canvas, view, j);
    }

    public final wk0 k() {
        if (((w59) this.b) != null) {
            return new wk0(this);
        }
        yaf.i("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final void m(jra jraVar) {
        lg1 lg1Var = (lg1) jraVar;
        Log.d("CAST_SESSION", "onSessionStarting " + lg1Var.a());
        e0(lg1Var);
    }

    @Override
    public final void n(jra jraVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((lg1) jraVar).a() + " " + i);
    }

    @Override
    public final void o(jra jraVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((lg1) jraVar).a());
    }

    @Override
    public final void p(boolean z) {
        fb1 fb1Var = ((db1) this.c).b;
        fb1Var.y.finishFragment();
        ib1 ib1Var = fb1Var.y;
        ((rx1) this.b).q6(ib1Var.T, ib1Var.U + 86400, z);
    }

    @Override
    public final void r(jra jraVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((lg1) jraVar).a() + " " + z);
    }

    @Override
    public final void s() {
        ((yt0) this.c).c.K1();
    }

    @Override
    public final void t(jra jraVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((lg1) jraVar).a() + " " + i);
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        n33 n33Var = (n33) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            tl4 tl4Var = n33Var.g;
            for (File file : tl4.e(((File) tl4Var.c).listFiles(n33.r))) {
                file.delete();
            }
            tl4 tl4Var2 = n33Var.m.b.b;
            w43.b(tl4.e(((File) tl4Var2.e).listFiles()));
            w43.b(tl4.e(((File) tl4Var2.f).listFiles()));
            w43.b(tl4.e(((File) tl4Var2.h).listFiles()));
            n33Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        mb3 mb3Var = n33Var.b;
        if (booleanValue) {
            mb3Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((y43) n33Var.e.b, new mgf(this, (byte) 24));
        }
        dld.b("An invalid data collection token was used.");
        return null;
    }

    @Override
    public final o95 u(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        ylf.d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        ylf.d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        ylf.d();
        return new o95(i, iArr[0], i2, i3);
    }

    @Override
    public final void v(float f2, float f3, int i, int i2) {
        yt0 yt0Var = (yt0) this.c;
        zde zdeVar = yt0Var.d;
        zdeVar.x1(i);
        st0 st0Var = yt0Var.c;
        yt0Var.d(st0Var.getWidth());
        st0Var.e0();
        if (i2 >= 0) {
            f2 = f3;
        } else {
            i2 = 0;
        }
        zdeVar.g1(i2, Math.round(f2) - st0Var.getPaddingTop());
    }

    @Override
    public final boolean w(float f2) {
        yt0 yt0Var = (yt0) this.c;
        st0 st0Var = yt0Var.c;
        tya tyaVar = yt0Var.J;
        if (yt0Var.a != null && yt0Var.getParent() != null && tyaVar.n.getCurrentView() == yt0Var && !tyaVar.L.r1 && !yt0Var.y && yt0Var.n.b() > 0 && !st0Var.getFastScroll().n && f2 >= st0Var.getPaddingTop() - an.M(2.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final int x() {
        return an.M(18.0f);
    }

    @Override
    public final void y(jra jraVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((lg1) jraVar).a() + " " + i);
    }

    @Override
    public final void z() {
        yt0 yt0Var = (yt0) this.c;
        yt0Var.b();
        yt0Var.c.invalidate();
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void l0() {
    }

    @Override
    public final void q() {
    }

    public sl2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public sl2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public sl2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public sl2(byte b, boolean z) {
        this.a = b;
    }

    public sl2(tl4 tl4Var) {
        this.a = (byte) 2;
        this.b = tl4Var;
        this.c = f;
    }

    public sl2(EditText editText) {
        this.a = (byte) 5;
        this.b = editText;
        this.c = new hk3(editText);
    }

    public sl2(Context context) {
        this.a = (byte) 20;
        this.b = context.getApplicationContext();
        this.c = new ef3((byte) 16);
    }

    public sl2(cc3 cc3Var) {
        this.a = (byte) 19;
        h61 h61Var = new h61((byte) 0);
        h61Var.c = new ceh((byte) 18);
        this.c = h61Var;
        this.b = cc3Var;
    }

    public sl2(at4 at4Var, SparseArray sparseArray) {
        this.a = (byte) 4;
        this.b = at4Var;
        SparseBooleanArray sparseBooleanArray = at4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = at4Var.a(i);
            nl nlVar = (nl) sparseArray.get(a);
            nlVar.getClass();
            sparseArray2.append(a, nlVar);
        }
        this.c = sparseArray2;
    }

    public sl2(String str) {
        this.a = (byte) 28;
        this.c = null;
        this.b = str;
    }

    public sl2(Set set) {
        this.a = (byte) 25;
        i4h.q(!set.isEmpty());
        i4h.p("trackTypes must only contain TRACK_TYPE_AUDIO and/or TRACK_TYPE_VIDEO.", m14.e.containsAll(set));
        this.c = f16.q(set);
        this.b = new m06(4);
    }

    public sl2(List list) {
        this.a = (byte) 25;
        int i = f16.c;
        this.c = new t5b(-2);
        m06 m06Var = new m06(4);
        m06Var.d(list);
        this.b = m06Var;
    }

    public sl2(a54 a54Var) {
        this.a = (byte) 26;
        this.c = a54Var;
    }

    public sl2(yt0 yt0Var) {
        this.a = (byte) 10;
        this.c = yt0Var;
        this.b = new p42();
    }

    @Override
    public final void e(Canvas canvas, float f2, float f3, float f4, float f5, boolean z) {
    }
}
