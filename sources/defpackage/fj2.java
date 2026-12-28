package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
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
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
public class fj2 implements iia, sd5, wd5, ul0, ol7, lu1, kq9, b90, bva, f93, bf9 {
    public static volatile fj2 d;
    public static final int[] e = {16843067, 16843068};
    public static final k4i f = new k4i((byte) 22);
    public static final Object h = new Object();
    public static int n;
    public final byte a;
    public Object b;
    public Object c;

    public fj2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                return;
            case 8:
                this.b = ByteBuffer.allocateDirect(500);
                return;
            case 25:
                this.b = new HashSet();
                return;
            default:
                ye1 c = ye1.c(a.b);
                zx1 zx1Var = new zx1((byte) 15);
                c.getClass();
                dvh.e("Must be called from the main thread.");
                hia hiaVar = c.c;
                hiaVar.getClass();
                try {
                    wcg wcgVar = hiaVar.a;
                    d8g d8gVar = new d8g(zx1Var);
                    Parcel R = wcgVar.R();
                    pig.d(R, d8gVar);
                    wcgVar.V(R, 4);
                } catch (RemoteException e2) {
                    hia.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", wcg.class.getSimpleName());
                }
                this.b = new w37((byte) 29);
                hia b2 = c.b();
                this.c = b2;
                b2.a(this);
                r0(b2.c());
                return;
        }
    }

    public static fj2 M() {
        fj2 fj2Var;
        fj2 fj2Var2 = d;
        if (fj2Var2 == null) {
            synchronized (fj2.class) {
                fj2Var = d;
                if (fj2Var == null) {
                    fj2Var = new fj2((byte) 0);
                    d = fj2Var;
                }
            }
            return fj2Var;
        }
        return fj2Var2;
    }

    public static defpackage.fj2 a(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj2.a(android.content.Context):fj2");
    }

    public final void A() {
        String str = (String) this.b;
        try {
            new File((File) ((ai4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override
    public final void B(gha ghaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((cf1) ghaVar).a());
    }

    @Override
    public final void C(gha ghaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((cf1) ghaVar).a() + " " + z);
    }

    @Override
    public final void D(gha ghaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((cf1) ghaVar).a() + " " + i);
    }

    @Override
    public final void E0(int i, boolean z) {
        bt0 bt0Var = (bt0) this.c;
        us0 us0Var = bt0Var.c;
        if (z) {
            koa koaVar = bt0Var.J;
            bt0Var.b = i;
            koaVar.H = i;
            fna.G(i);
        }
        us0Var.K1();
        nm.a4(us0Var);
        bt0Var.b();
        us0Var.invalidate();
    }

    @Override
    public final void F() {
        ((bt0) this.c).c.K1();
    }

    @Override
    public final void G() {
        rq9 rq9Var = ((h92) this.c).O;
        if (rq9Var != null) {
            int i = rq9Var.e0;
            if (i == 2) {
                i = 0;
            }
            rq9Var.f0 = i;
            rq9Var.e(false, false);
            rq9Var.g(2, true);
        }
    }

    public final ArrayList H() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.b;
        Class cls = (Class) ((pp6) this.c).b;
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, cls), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", cls + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str)) && str.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str.substring(31));
                }
            }
        }
        for (String str2 : arrayList) {
            arrayList2.add(new os2(str2, (byte) 0));
        }
        return arrayList2;
    }

    @Override
    public final void I(float f2, float f3, int i, int i2) {
        bt0 bt0Var = (bt0) this.c;
        r4f r4fVar = bt0Var.d;
        r4fVar.x1(i);
        us0 us0Var = bt0Var.c;
        bt0Var.d(us0Var.getWidth());
        us0Var.e0();
        if (i2 >= 0) {
            f2 = f3;
        } else {
            i2 = 0;
        }
        r4fVar.g1(i2, Math.round(f2) - us0Var.getPaddingTop());
    }

    public final wb4 J(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((hc3) this.b).a();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            a = null;
        }
        if (a == null) {
            return null;
        }
        try {
            return (wb4) a.newInstance(objArr);
        } catch (Exception e3) {
            as3.e("Unexpected error creating extractor", e3);
            return null;
        }
    }

    @Override
    public final boolean K(float f2) {
        bt0 bt0Var = (bt0) this.c;
        us0 us0Var = bt0Var.c;
        koa koaVar = bt0Var.J;
        if (bt0Var.a != null && bt0Var.getParent() != null && koaVar.n.getCurrentView() == bt0Var && !koaVar.L.r1 && !bt0Var.y && bt0Var.n.b() > 0 && !us0Var.getFastScroll().n && f2 >= us0Var.getPaddingTop() - nm.M(2.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final void L(do9 do9Var, boolean z) {
        ((h92) this.c).d.A0(do9Var, z);
    }

    @Override
    public final void N() {
        h92 h92Var = (h92) this.c;
        if (h92Var.getCurrentItemTop() != h92Var.a0) {
            h92Var.d.q1(h92Var, 0);
        }
        h92Var.y0();
        h92Var.t0();
    }

    public final KeyListener O(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            if (keyListener instanceof k14) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new k14(keyListener);
        }
        return keyListener;
    }

    @Override
    public final void P(nm0 nm0Var) {
        h92 h92Var = (h92) this.c;
        v22 v22Var = h92Var.d;
        e eVar = v22Var.n1;
        if (eVar != null && nm0Var != null && (nm0Var.b instanceof TL_iv.pageBlockMap) && nm.L1(eVar)) {
            v22 v22Var2 = new v22(h92Var.getContext(), v22Var.n1, false, false, false, null);
            v22Var2.g3 = new kl2((byte) 16);
            v22Var2.T0 = true;
            v22Var2.E2.setVisibility(8);
            v22Var2.y4 = new ag(h92Var, nm0Var, v22Var2, (byte) 26);
            v22Var2.v0();
            v22Var2.show();
        }
    }

    @Override
    public final void Q(int i) {
        h92 h92Var = (h92) this.c;
        h92Var.d.q1(h92Var, i);
        h92Var.y0();
        h92Var.t0();
    }

    public final boolean R() {
        if (((ej2) ((w37) this.b).d) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void S(gha ghaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((cf1) ghaVar).a() + " " + i);
    }

    @Override
    public final void T() {
        bt0 bt0Var = (bt0) this.c;
        bt0Var.b();
        bt0Var.c.invalidate();
    }

    @Override
    public final void U(lq9 lq9Var, View view) {
        h92 h92Var = (h92) this.c;
        g16 g16Var = new g16(h92Var, (wie) this.b, view, false, false, true);
        g16Var.h0 = true;
        e eVar = h92Var.d.n1;
        h92Var.getContext();
        h92Var.W = zq9.b(g16Var, eVar, lq9Var, true);
    }

    public void V(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                wa7 L = wa7.L(absSeekBar.getContext(), attributeSet, e, i);
                Drawable A = L.A(0);
                if (A != null) {
                    if (A instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) A;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable n0 = n0(animationDrawable.getFrame(i2), true);
                            n0.setLevel(10000);
                            animationDrawable2.addFrame(n0, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        A = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(A);
                }
                Drawable A2 = L.A(1);
                if (A2 != null) {
                    absSeekBar.setProgressDrawable(n0(A2, false));
                }
                L.Q();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, ka9.i, i, 0);
                try {
                    if (obtainStyledAttributes.hasValue(14)) {
                        z = obtainStyledAttributes.getBoolean(14, true);
                    }
                    obtainStyledAttributes.recycle();
                    k0(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    @Override
    public final se6 W(vz6 vz6Var) {
        Uri uri;
        byte[] bArr;
        w37 w37Var = (w37) this.c;
        if (w37Var != null && (((uri = (Uri) w37Var.c) != null && uri.equals(vz6Var.n)) || ((bArr = (byte[]) w37Var.b) != null && Arrays.equals(bArr, vz6Var.k)))) {
            se6 se6Var = (se6) ((w37) this.c).d;
            se6Var.getClass();
            return se6Var;
        }
        se6 W = ((ul0) this.b).W(vz6Var);
        if (W == null) {
            return null;
        }
        this.c = new w37(vz6Var, W);
        return W;
    }

    @Override
    public final void X() {
        ((bt0) this.c).c.P0(true);
    }

    public final h14 Y(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        u6g u6gVar = (u6g) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            dy3 dy3Var = (dy3) u6gVar.a;
            if (!(inputConnection instanceof h14)) {
                inputConnection = new h14((EditText) dy3Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (h14) inputConnection2;
    }

    public final void Z(long j, byte[] bArr) {
        File file;
        char c;
        long j2;
        int i = yv7.t2;
        v40 v40Var = (v40) this.c;
        if (v40Var.h) {
            v40Var.h = false;
            v40Var.b.i();
            return;
        }
        j50 j50Var = v40Var.b;
        j50Var.getClass();
        j50.s();
        g50 g50Var = j50Var.z;
        ny6 ny6Var = null;
        if (j50Var.G == 5 && g50Var != null) {
            file = g50Var.b;
        } else {
            file = null;
        }
        gu6 gu6Var = (gu6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = gu6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            tg4.e("AudioRecorderV2 failed", illegalStateException);
            yv7.f(mediaController.j1).k(yv7.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            return;
        }
        MediaController mediaController2 = gu6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.E0(file, j, bArr);
        ny6 ny6Var2 = mediaController2.F1;
        mediaController2.F1 = null;
        yv7.f(mediaController2.j1).k(yv7.q2, new Object[0]);
        int i2 = mediaController2.j1;
        if (ny6Var2 != null) {
            yv7.f(i2).k(i, Integer.valueOf(mediaController2.i1), mediaController2.h1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(ny6Var2.d), Float.valueOf(ny6Var2.e));
        } else {
            sy6 e0 = sy6.e0(i2);
            long j3 = mediaController2.m1;
            long j4 = mediaController2.n1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.D1;
            if (mediaController2.h1 == null) {
                c = 2;
                j2 = j3;
            } else {
                ny6Var = new ny6();
                ny6Var.a = absolutePath;
                c = 2;
                j2 = j3;
                ny6Var.b = mediaController2.l1;
                ny6Var.c = z;
                ny6Var.d = 0.0f;
                ny6Var.e = 1.0f;
            }
            e0.F1(j2, j4, ny6Var);
            yv7 f2 = yv7.f(mediaController2.j1);
            Integer valueOf = Integer.valueOf(mediaController2.i1);
            TLRPC.TL_document tL_document = mediaController2.h1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (ny6Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
        }
    }

    @Override
    public final void a0() {
        rq9 rq9Var = ((h92) this.c).O;
        if (rq9Var != null) {
            int i = 0;
            rq9Var.e(false, true);
            int i2 = rq9Var.f0;
            if (i2 != 2) {
                i = i2;
            }
            rq9Var.g(i, true);
        }
    }

    @Override
    public final boolean b(float r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj2.b(float):boolean");
    }

    @Override
    public final g16 b0(View view) {
        h92 h92Var = (h92) this.c;
        g16 g16Var = new g16(h92Var, (wie) this.b, view, false, false, true);
        h92Var.W = g16Var;
        return g16Var;
    }

    @Override
    public final void c(hu9 hu9Var, String str) {
        h92 h92Var = (h92) this.c;
        rse rseVar = h92Var.P;
        if (rseVar == null) {
            wie wieVar = (wie) this.b;
            rseVar = new rse(new e92(this, wieVar, (byte) 0), wieVar);
            h92Var.P = rseVar;
        }
        rseVar.k(hu9Var, str);
    }

    public final void c0(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        dv5 q = dv5.q(hashSet);
        hashSet.clear();
        xr4 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            cd3 cd3Var = (cd3) listIterator.next();
            cd3Var.getClass();
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            cd3Var.l(i, exc);
        }
    }

    @Override
    public final h93 createDataSource() {
        return new zc3((Context) this.b, ((sm4) this.c).createDataSource());
    }

    @Override
    public final int d(View view) {
        if ((view instanceof xqa) && (view.getLayoutParams() instanceof wf9)) {
            ((bt0) this.c).c.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final int d0(Object obj) {
        qdb qdbVar;
        vs0 vs0Var = ((bt0) this.c).n;
        int indexOf = vs0Var.d.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if ((obj instanceof xa7) && (qdbVar = vs0Var.e) != null) {
            xa7 xa7Var = (xa7) obj;
            ArrayList arrayList = qdbVar.i;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                xa7 xa7Var2 = (xa7) arrayList.get(i);
                if (xa7Var2 == xa7Var || xa7Var2.j1() == xa7Var.j1()) {
                    return vs0Var.d.size() + i;
                }
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void dismiss() {
        m8 m8Var = ((m8[]) this.b)[0];
        if (m8Var != null) {
            m8Var.dismiss();
        }
    }

    @Override
    public final boolean mo11e(float f2, float f3, int i, View view) {
        zm3 zm3Var = (zm3) this.c;
        if (view instanceof xi3) {
            xi3 xi3Var = (xi3) view;
            if (xi3Var.r2) {
                zm3Var.q5(xi3Var.getDialogId(), view);
                return true;
            }
        }
        nm3 nm3Var = zm3Var.D0;
        if (nm3Var != null && nm3Var.getVisibility() == 0 && zm3Var.D0.n) {
            return false;
        }
        return zm3Var.L4(view, i, f2, ((ym3) this.b).d);
    }

    @Override
    public final void e0() {
        h92 h92Var = (h92) this.c;
        h92Var.v0();
        h92Var.w0();
    }

    @Override
    public final void f(boolean z, boolean z2) {
        int l7;
        u31 u31Var;
        yv1 yv1Var = (yv1) this.b;
        yv1 yv1Var2 = (yv1) this.c;
        if (z) {
            ArrayList arrayList = new ArrayList(yv1Var2.a5);
            ArrayList arrayList2 = new ArrayList(yv1Var2.c5.values());
            n41 n41Var = null;
            if (z2) {
                SharedPreferences sharedPreferences = gj7.w1(((e) yv1Var2).currentAccount).c4;
                if (yv1Var2.a5.isEmpty()) {
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    edit.remove("pin_" + yv1Var2.q6).commit();
                } else {
                    SharedPreferences.Editor edit2 = sharedPreferences.edit();
                    edit2.putInt("pin_" + yv1Var2.q6, ((Integer) yv1Var2.a5.get(0)).intValue()).commit();
                }
                yv1Var2.zd(0, true);
            } else {
                yv1Var2.getNotificationCenter().k(yv7.v0, Long.valueOf(yv1Var2.q6), arrayList, Boolean.FALSE, 0, 0, 0, 0, Boolean.TRUE);
            }
            n41 n41Var2 = yv1Var2.T3;
            if (n41Var2 != null) {
                n41Var2.b();
            }
            yv1Var2.U3 = true;
            int i = yv1Var2.V3 + 1;
            yv1Var2.V3 = i;
            if (yv1Var2.B4) {
                l7 = yv1Var.l7();
            } else {
                l7 = yv1Var2.l7();
            }
            int i2 = l7;
            if (!yv1Var2.B4) {
                yv1Var = yv1Var2;
            }
            ArrayList arrayList3 = new ArrayList(yv1Var.a5);
            rda rdaVar = new rda(this, z2, arrayList, arrayList2, i2, i);
            rt1 rt1Var = new rt1(this, z2, arrayList3, i);
            wv1 wv1Var = yv1Var2.Na;
            if (yv1Var2.getParentActivity() == null) {
                rt1Var.run();
            } else {
                if (z2) {
                    ?? k41Var = new k41(yv1Var2.getParentActivity(), wv1Var);
                    k41Var.g(2131624077, 28, 28, "Pin", "Line");
                    k41Var.b.setText(ki6.M0(2131746788, null));
                    k41Var.c.setText(ki6.M0(2131746787, null));
                    u31Var = k41Var;
                } else {
                    u31 u31Var2 = new u31(yv1Var2.getParentActivity(), wv1Var);
                    u31Var2.g(2131624077, 28, 28, "Pin", "Line");
                    u31Var2.b.setText(ki6.G(i2, "MessagesUnpinned", new Object[0]));
                    u31Var = u31Var2;
                }
                l41 l41Var = new l41(wv1Var, yv1Var2.getParentActivity(), true);
                l41Var.b = rdaVar;
                l41Var.c = rt1Var;
                u31Var.setButton(l41Var);
                n41Var = n41.g(yv1Var2, u31Var, 5000);
            }
            yv1Var2.T3 = n41Var;
            return;
        }
        xa7 xa7Var = (xa7) yv1Var2.c5.get(Integer.valueOf(yv1Var2.e5));
        if (xa7Var == null) {
            xa7Var = (xa7) yv1Var2.L6[0].get(yv1Var2.e5);
        }
        yv1Var2.Zc(xa7Var);
    }

    public final void f0(cd3 cd3Var) {
        ((HashSet) this.b).add(cd3Var);
        if (((cd3) this.c) != null) {
            return;
        }
        this.c = cd3Var;
        l94 g = cd3Var.b.g();
        cd3Var.z = g;
        ad3 ad3Var = cd3Var.s;
        String str = t7f.a;
        g.getClass();
        ad3Var.getClass();
        ad3Var.obtainMessage(1, new bd3(eh6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), g)).sendToTarget();
    }

    @Override
    public final void g(gha ghaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((cf1) ghaVar).a() + " " + i);
        ((w37) this.b).i0(null);
    }

    @Override
    public final int g0() {
        return nm.M(18.0f);
    }

    public final void h0() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    @Override
    public final boolean i() {
        return !((bt0) this.c).J.L.a;
    }

    @Override
    public final void i0(jq9 jq9Var, View view) {
        h92 h92Var = (h92) this.c;
        g16 g16Var = new g16(h92Var, (wie) this.b, view, false, false, true);
        g16Var.h0 = true;
        h92Var.W = zq9.c(g16Var, h92Var.d.n1, h92Var.getContext(), (wie) this.b, jq9Var, true);
    }

    @Override
    public final void j() {
        Point point = nm.q;
        if (point.x > point.y) {
            ((zm3) this.c).finishPreviewFragment();
        }
    }

    public final void j0(kj2 kj2Var) {
        hj2 hj2Var;
        kj2 kj2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        w37 w37Var = (w37) this.b;
        kj2 kj2Var3 = (kj2) w37Var.c;
        if (sp.w()) {
            if (kj2Var3 == null) {
                if (kj2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = kj2Var3.a;
                if (kj2Var != null && arrayList.size() == kj2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        jj2 b = kj2Var3.b(i);
                        jj2 b2 = kj2Var.b(i);
                        if (b == null) {
                            if (b2 == null) {
                            }
                        } else if (b2 != null && Objects.equals(b.a, b2.a) && Objects.equals(b.b, b2.b) && Objects.equals(b.c, b2.c) && b.d.equals(b2.d) && b.e == b2.e && b.f == b2.f) {
                        }
                    }
                    return;
                }
            }
        }
        if (((ej2) w37Var.d) != null && kj2Var != null) {
            w37Var.l(kj2Var);
        }
        if (((ej2) w37Var.d) != null && (kj2Var2 = (kj2) w37Var.c) != null) {
            w37Var.d0(kj2Var2);
        }
        if (kj2Var != null && kj2Var.a.size() > 0 && !kj2Var.b(0).a.startsWith("audio/") && (hj2Var = (hj2) w37Var.b) != null) {
            hj2Var.k(null, null);
        }
        ej2 ej2Var = (ej2) w37Var.d;
        if (ej2Var != null && kj2Var != null) {
            ej2Var.d = kj2Var;
            ej2Var.g = 0;
            ej2Var.h = 0;
            ej2Var.p();
        }
        w37Var.c = kj2Var;
    }

    @Override
    public final void k(gha ghaVar) {
        cf1 cf1Var = (cf1) ghaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + cf1Var.a());
        r0(cf1Var);
    }

    public final void k0(boolean z) {
        u24 u24Var = (u24) ((dy3) ((u6g) this.c).a).c;
        if (u24Var.c != z) {
            if (u24Var.b != null) {
                c14 a = c14.a();
                t24 t24Var = u24Var.b;
                a.getClass();
                kvh.a(t24Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(t24Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            u24Var.c = z;
            if (z) {
                u24.a(u24Var.a, c14.a().b());
            }
        }
    }

    @Override
    public final int l() {
        return 0;
    }

    @Override
    public final void l0(gha ghaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((cf1) ghaVar).a() + " " + str);
    }

    @Override
    public final void m(int i) {
        rk2 rk2Var = (rk2) this.c;
        rk2Var.s1 = i;
        rk2Var.A0(true);
    }

    public final void m0(ix8 ix8Var) {
        this.b = ix8Var;
        if (ix8Var.a() != null) {
            ix8Var.a().getClass();
            String str = ix8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    @Override
    public final void n(boolean z) {
        aa1 aa1Var = ((y91) this.c).b;
        aa1Var.y.finishFragment();
        da1 da1Var = aa1Var.y;
        ((yv1) this.b).q6(da1Var.T, da1Var.U + 86400, z);
    }

    public final Drawable n0(Drawable drawable, boolean z) {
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
                drawableArr[i] = n0(drawable2, z2);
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
    public final void o() {
        pk2 pk2Var = (pk2) this.b;
        pk2Var.z(0 - pk2Var.getScrollX(), ((rk2) this.c).m1.getMeasuredHeight() - pk2Var.getScrollY(), false);
    }

    @Override
    public final void o0(gha ghaVar, String str) {
        cf1 cf1Var = (cf1) ghaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + cf1Var.a() + " " + str);
        r0(cf1Var);
    }

    @Override
    public final void onContentChanged() {
        h92 h92Var = (h92) this.c;
        rq9 rq9Var = h92Var.O;
        if (rq9Var != null) {
            rq9Var.setSendLoading(h92Var.N.r3());
        }
        h92Var.s0(true);
        h92Var.w0();
        z82 z82Var = h92Var.p0;
        nm.r(z82Var);
        nm.i3(z82Var, 1000L);
    }

    @Override
    public final void p(float f2) {
        Point point = nm.q;
        if (point.x > point.y) {
            ((zm3) this.c).movePreviewFragment(f2);
        }
    }

    @Override
    public final se6 p0(byte[] bArr) {
        byte[] bArr2;
        w37 w37Var = (w37) this.c;
        if (w37Var != null && (bArr2 = (byte[]) w37Var.b) != null && Arrays.equals(bArr2, bArr)) {
            se6 se6Var = (se6) ((w37) this.c).d;
            se6Var.getClass();
            return se6Var;
        }
        se6 p0 = ((ul0) this.b).p0(bArr);
        this.c = new w37(bArr, p0);
        return p0;
    }

    @Override
    public final Object q(int i) {
        vs0 vs0Var = ((bt0) this.c).n;
        if (i >= 0) {
            if (i < vs0Var.d.size()) {
                return vs0Var.d.get(i);
            }
            int size = i - vs0Var.d.size();
            qdb qdbVar = vs0Var.e;
            if (qdbVar != null && size < qdbVar.i.size()) {
                return vs0Var.e.i.get(size);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void q0(vd5 vd5Var) {
        int[] iArr;
        r22 r22Var = (r22) this.b;
        bt0 bt0Var = (bt0) this.c;
        int b = bt0Var.n.b();
        us0 us0Var = bt0Var.c;
        int paddingBottom = us0Var.getPaddingBottom();
        vd5Var.j = false;
        vd5Var.k = false;
        vd5Var.l = b;
        vd5Var.m = 0;
        vd5Var.n = paddingBottom;
        int width = us0Var.getWidth();
        for (int i : (int[]) vd5Var.c.clone()) {
            r22Var.b(width, nm.M(2.0f), i, nm.M(2.0f));
            int i2 = r22Var.c;
            int i3 = r22Var.b;
            int i4 = r22Var.d;
            int i5 = r22Var.a;
            vd5Var.p(i, i2, (int) (i2 * 1.25f), i3, i4, mq1.i(i5, 1, i3, i2 * i5), 0);
        }
    }

    public final dk0 r() {
        if (((ix8) this.b) != null) {
            return new dk0(this);
        }
        i1g.h("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    public final void r0(cf1 cf1Var) {
        String str;
        String M0;
        w37 w37Var = (w37) this.b;
        if (cf1Var != null) {
            dvh.e("Must be called from the main thread.");
            ai9 ai9Var = cf1Var.j;
            String a = cf1Var.a();
            if (!TextUtils.isEmpty(a) && ai9Var != null) {
                ej2 ej2Var = (ej2) w37Var.d;
                if (ej2Var == null || !TextUtils.equals(ej2Var.c.a(), a)) {
                    w37Var.i0(new ej2(cf1Var, (hia) this.c, ai9Var));
                    dvh.e("Must be called from the main thread.");
                    CastDevice castDevice = cf1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer s0 = PhotoViewer.s0();
                    hj2.h();
                    if (s0.I != null && s0.i0 != null && s0.W0()) {
                        u41 u41Var = new u41(s0.i0, new x73());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = ki6.a0(null, null, 2131752025, str);
                        } else {
                            M0 = ki6.M0(2131752026, null);
                        }
                        u41Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    @Override
    public final void s(gha ghaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((cf1) ghaVar).a() + " " + i);
    }

    @Override
    public final float s0() {
        return ((bt0) this.c).c.getPaddingTop();
    }

    @Override
    public final void t(int i) {
        ((h92) this.c).l0(74, i);
    }

    public final void t0(ArrayList arrayList) {
        sz7 sz7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((rz7) arrayList.get(i)).a == 1) {
                try {
                    sz7Var = new sz7((rz7) arrayList.get(i));
                } catch (qz7 unused) {
                    sz7Var = null;
                }
                this.c = sz7Var;
            }
        }
    }

    @Override
    public final void u(String str) {
        ((yv1) this.c).Da(str, false);
    }

    @Override
    public final void u0(Canvas canvas, View view, long j) {
        ((bt0) this.c).c.drawChild(canvas, view, j);
    }

    @Override
    public final void v(int i) {
        ((yv1) this.c).l(i, 0, true, 0, true, 0);
    }

    public final int v0(int i) {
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
    public final void w() {
        int i;
        h92 h92Var = (h92) this.c;
        mq9 mq9Var = h92Var.N;
        rq9 rq9Var = h92Var.O;
        if (rq9Var != null) {
            aq9 aq9Var = mq9Var.y3;
            if (aq9Var != null && aq9Var.w() && mq9Var.N4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (rq9Var.e0 == 2) {
                rq9Var.f0 = i;
            } else {
                rq9Var.g(i, true);
            }
            if (i != 0) {
                h92Var.u0();
            }
        }
        h92Var.x0();
    }

    @Override
    public final void x(int i, int i2) {
        int i3;
        yv1 yv1Var = ((u92) this.c).K;
        if (yv1Var != null) {
            yv1Var.getMessagesController().c5(i, yv1Var.a());
            vub vubVar = yv1Var.y8;
            rzc rzcVar = yv1Var.z8;
            if (rzcVar != null || vubVar != null) {
                yv1Var.o6();
                UndoView undoView = yv1Var.R3;
                if (undoView != null) {
                    long a = yv1Var.a();
                    qzc i4 = yv1Var.i();
                    if (rzcVar != null) {
                        i3 = rzcVar.ttl_period;
                    } else {
                        i3 = vubVar.ttl_period;
                    }
                    undoView.k(a, i2, i4, Integer.valueOf(i3), null, null);
                }
            }
        }
    }

    public final boolean y(int i) {
        return ((cp4) this.b).a.get(i);
    }

    @Override
    public final int y0() {
        return ((bt0) this.c).d.J;
    }

    @Override
    public final void E() {
    }

    @Override
    public final void z() {
    }

    public fj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public fj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public fj2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public fj2(byte b, boolean z) {
        this.a = b;
    }

    public fj2(ai4 ai4Var) {
        this.a = (byte) 2;
        this.b = ai4Var;
        this.c = f;
    }

    public fj2(EditText editText) {
        this.a = (byte) 6;
        this.b = editText;
        this.c = new u6g(editText);
    }

    public fj2(Context context, byte b) {
        this.a = b;
        switch (b) {
            case 28:
                this.b = context;
                this.c = null;
                return;
            default:
                sm4 sm4Var = new sm4((byte) 6);
                this.b = context.getApplicationContext();
                this.c = sm4Var;
                return;
        }
    }

    public fj2(cp4 cp4Var, SparseArray sparseArray) {
        this.a = (byte) 5;
        this.b = cp4Var;
        SparseBooleanArray sparseBooleanArray = cp4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = cp4Var.a(i);
            al alVar = (al) sparseArray.get(a);
            alVar.getClass();
            sparseArray2.append(a, alVar);
        }
        this.c = sparseArray2;
    }

    public fj2(ah3 ah3Var) {
        this.a = (byte) 27;
        this.c = ah3Var;
    }

    public fj2(hc3 hc3Var) {
        this.a = (byte) 26;
        this.b = hc3Var;
        this.c = new AtomicBoolean(false);
    }

    public fj2(bt0 bt0Var) {
        this.a = (byte) 11;
        this.c = bt0Var;
        this.b = new r22();
    }

    @Override
    public final void h(Canvas canvas, float f2, float f3, float f4, float f5, boolean z) {
    }
}
