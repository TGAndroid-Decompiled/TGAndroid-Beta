package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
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
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.TextView;
import com.google.android.gms.cast.CastDevice;
import j$.util.Objects;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public class th2 implements pca, e1a, xj0, jg7, vk9, o73, m71, fu3, f08 {
    public static volatile th2 d;
    public static final int[] e = {16843067, 16843068};
    public static final pde f = new Object();
    public static final Object h = new Object();
    public static int n;
    public final byte a;
    public Object b;
    public Object c;

    public th2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                return;
            case 11:
                this.b = new kp9((byte) 10);
                this.c = new SparseIntArray();
                return;
            case 14:
                return;
            case 26:
                this.b = new HashMap();
                this.c = yk2.b;
                return;
            default:
                kd1 c = kd1.c(a.b);
                h22 h22Var = new h22((byte) 10);
                c.getClass();
                vye.e("Must be called from the main thread.");
                oca ocaVar = c.c;
                ocaVar.getClass();
                try {
                    did didVar = ocaVar.a;
                    hdd hddVar = new hdd(h22Var);
                    Parcel R = didVar.R();
                    xnd.d(R, hddVar);
                    didVar.V(R, 4);
                } catch (RemoteException e2) {
                    oca.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", did.class.getSimpleName());
                }
                this.b = new vy6((byte) 23);
                oca b2 = c.b();
                this.c = b2;
                b2.a(this);
                W(b2.c());
                return;
        }
    }

    public static defpackage.th2 e(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th2.e(android.content.Context):th2");
    }

    public static yk2 k(yk2 yk2Var, List list) {
        yk2Var.getClass();
        Map map = yk2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new yk2(hashMap);
    }

    public static th2 t() {
        th2 th2Var;
        th2 th2Var2 = d;
        if (th2Var2 == null) {
            synchronized (th2.class) {
                th2Var = d;
                if (th2Var == null) {
                    th2Var = new th2((byte) 0);
                    d = th2Var;
                }
            }
            return th2Var;
        }
        return th2Var2;
    }

    @Override
    public final void A(boolean z) {
        i81 i81Var = ((g81) this.c).b;
        i81Var.y.finishFragment();
        l81 l81Var = i81Var.y;
        ((cv1) this.b).j6(l81Var.Q, l81Var.R + 86400, z);
    }

    @Override
    public final void B(iba ibaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((od1) ibaVar).a());
    }

    @Override
    public final void C(iba ibaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((od1) ibaVar).a() + " " + z);
    }

    @Override
    public final void D(iba ibaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((od1) ibaVar).a() + " " + i);
    }

    @Override
    public final void E(int i) {
        b82 b82Var = (b82) this.c;
        b82Var.b.I1(b82Var, i);
        b82Var.e0();
        b82Var.Z();
    }

    public final void F(f9 f9Var) {
        hba hbaVar = (hba) this.b;
        ((ActionMode.Callback) hbaVar.a).onDestroyActionMode(hbaVar.q(f9Var));
        bp bpVar = (bp) this.c;
        if (bpVar.F != null) {
            bpVar.f.getDecorView().removeCallbacks(bpVar.G);
        }
        if (bpVar.E != null) {
            qlc qlcVar = bpVar.H;
            if (qlcVar != null) {
                qlcVar.b();
            }
            qlc a = zjc.a(bpVar.E);
            a.a(0.0f);
            bpVar.H = a;
            a.d(new ro(this, (byte) 2));
        }
        bpVar.y = null;
        ViewGroup viewGroup = bpVar.K;
        WeakHashMap weakHashMap = zjc.a;
        pjc.c(viewGroup);
        bpVar.w();
    }

    public final void G(long j, File file) {
        synchronized (((u20) this.c).c) {
            ((u20) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final void H(yk2 yk2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!k(yk2Var, list).equals(k((yk2) this.c, list))) {
                    throw null;
                }
            } else {
                wtb.o();
                return;
            }
        }
        this.c = yk2Var;
    }

    @Override
    public final Object I(Uri uri, u73 u73Var) {
        dh4 dh4Var = (dh4) ((f08) this.b).I(uri, u73Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (dh4) dh4Var.a(list);
        }
        return dh4Var;
    }

    @Override
    public final void J(iba ibaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((od1) ibaVar).a() + " " + i);
    }

    @Override
    public final void K(wk9 wk9Var, View view) {
        b82 b82Var = (b82) this.c;
        gv5 gv5Var = new gv5(b82Var, (kqb) this.b, view, false, false, true);
        gv5Var.b0 = true;
        e eVar = b82Var.b.Z1;
        b82Var.getContext();
        b82Var.I = kl9.b(gv5Var, eVar, wk9Var, true);
    }

    @Override
    public final void L() {
        cl9 cl9Var = ((b82) this.c).s;
        if (cl9Var != null) {
            int i = 0;
            cl9Var.e(false, true);
            int i2 = cl9Var.c0;
            if (i2 != 2) {
                i = i2;
            }
            cl9Var.g(i, true);
        }
    }

    public final boolean M(f9 f9Var, j37 j37Var) {
        ViewGroup viewGroup = ((bp) this.c).K;
        WeakHashMap weakHashMap = zjc.a;
        pjc.c(viewGroup);
        hba hbaVar = (hba) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) hbaVar.a;
        fib q = hbaVar.q(f9Var);
        goa goaVar = (goa) hbaVar.d;
        Menu menu = (Menu) goaVar.get(j37Var);
        if (menu == null) {
            menu = new h47((Context) hbaVar.b, j37Var);
            goaVar.put(j37Var, menu);
        }
        return callback.onPrepareActionMode(q, menu);
    }

    @Override
    public final void N(iba ibaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((od1) ibaVar).a() + " " + str);
    }

    @Override
    public final gv5 O(View view) {
        b82 b82Var = (b82) this.c;
        gv5 gv5Var = new gv5(b82Var, (kqb) this.b, view, false, false, true);
        b82Var.I = gv5Var;
        return gv5Var;
    }

    @Override
    public final void P(iba ibaVar, String str) {
        od1 od1Var = (od1) ibaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + od1Var.a() + " " + str);
        W(od1Var);
    }

    public final void Q() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    @Override
    public final void R() {
        b82 b82Var = (b82) this.c;
        b82Var.b0();
        b82Var.c0();
    }

    @Override
    public final void S(uk9 uk9Var, View view) {
        b82 b82Var = (b82) this.c;
        gv5 gv5Var = new gv5(b82Var, (kqb) this.b, view, false, false, true);
        gv5Var.b0 = true;
        b82Var.I = kl9.c(gv5Var, b82Var.b.Z1, b82Var.getContext(), (kqb) this.b, uk9Var, true);
    }

    public final void T(yh2 yh2Var) {
        vh2 vh2Var;
        yh2 yh2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        vy6 vy6Var = (vy6) this.b;
        yh2 yh2Var3 = (yh2) vy6Var.c;
        if (fo.w()) {
            if (yh2Var3 == null) {
                if (yh2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = yh2Var3.a;
                if (yh2Var != null && arrayList.size() == yh2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        xh2 h2 = yh2Var3.h(i);
                        xh2 h3 = yh2Var.h(i);
                        if (h2 == null) {
                            if (h3 == null) {
                            }
                        } else if (h3 != null && Objects.equals(h2.a, h3.a) && Objects.equals(h2.b, h3.b) && Objects.equals(h2.c, h3.c) && h2.d.equals(h3.d) && h2.e == h3.e && h2.f == h3.f) {
                        }
                    }
                    return;
                }
            }
        }
        if (((sh2) vy6Var.d) != null && yh2Var != null) {
            vy6Var.q(yh2Var);
        }
        if (((sh2) vy6Var.d) != null && (yh2Var2 = (yh2) vy6Var.c) != null) {
            vy6Var.l0(yh2Var2);
        }
        if (yh2Var != null && yh2Var.a.size() > 0 && !yh2Var.h(0).a.startsWith("audio/") && (vh2Var = (vh2) vy6Var.b) != null) {
            vh2Var.k(null, null);
        }
        sh2 sh2Var = (sh2) vy6Var.d;
        if (sh2Var != null && yh2Var != null) {
            sh2Var.d = yh2Var;
            sh2Var.g = 0;
            sh2Var.h = 0;
            sh2Var.p();
        }
        vy6Var.c = yh2Var;
    }

    public final Drawable U(Drawable drawable, boolean z) {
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
                drawableArr[i] = U(drawable2, z2);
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

    public final o4c V(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((hv9[]) this.c)[i2];
                }
                i2++;
            } else {
                bid.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new zo3();
            }
        }
    }

    public final void W(od1 od1Var) {
        String str;
        String M0;
        vy6 vy6Var = (vy6) this.b;
        if (od1Var != null) {
            vye.e("Must be called from the main thread.");
            dc9 dc9Var = od1Var.j;
            String a = od1Var.a();
            if (!TextUtils.isEmpty(a) && dc9Var != null) {
                sh2 sh2Var = (sh2) vy6Var.d;
                if (sh2Var == null || !TextUtils.equals(sh2Var.c.a(), a)) {
                    vy6Var.q0(new sh2(od1Var, (oca) this.c, dc9Var));
                    vye.e("Must be called from the main thread.");
                    CastDevice castDevice = od1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer q0 = PhotoViewer.q0();
                    vh2.h();
                    if (q0.F != null && q0.f0 != null && q0.V0()) {
                        e31 e31Var = new e31(q0.f0, new g63());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = sc6.a0(null, null, 2131752059, str);
                        } else {
                            M0 = sc6.M0(2131752060, null);
                        }
                        e31Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    @Override
    public final a96 X(ru6 ru6Var) {
        Uri uri;
        byte[] bArr;
        vy6 vy6Var = (vy6) this.c;
        if (vy6Var != null && (((uri = (Uri) vy6Var.c) != null && uri.equals(ru6Var.n)) || ((bArr = (byte[]) vy6Var.b) != null && Arrays.equals(bArr, ru6Var.k)))) {
            a96 a96Var = (a96) ((vy6) this.c).d;
            a96Var.getClass();
            return a96Var;
        }
        a96 X = ((xj0) this.b).X(ru6Var);
        if (X == null) {
            return null;
        }
        this.c = new vy6(ru6Var, X);
        return X;
    }

    public final int Y(int i) {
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
    public final boolean a(float r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.th2.a(float):boolean");
    }

    @Override
    public final void b(so9 so9Var, String str) {
        b82 b82Var = (b82) this.c;
        gr2 gr2Var = b82Var.w;
        if (gr2Var == null) {
            kqb kqbVar = (kqb) this.b;
            gr2Var = new gr2(new w72(this, kqbVar, (byte) 0), kqbVar);
            b82Var.w = gr2Var;
        }
        gr2Var.z(so9Var, str);
    }

    @Override
    public final a96 b0(byte[] bArr) {
        byte[] bArr2;
        vy6 vy6Var = (vy6) this.c;
        if (vy6Var != null && (bArr2 = (byte[]) vy6Var.b) != null && Arrays.equals(bArr2, bArr)) {
            a96 a96Var = (a96) ((vy6) this.c).d;
            a96Var.getClass();
            return a96Var;
        }
        a96 b0 = ((xj0) this.b).b0(bArr);
        this.c = new vy6(bArr, b0);
        return b0;
    }

    @Override
    public final void c() {
        ((yt3) this.c).b(((hu3) this.b).getText());
    }

    @Override
    public final q73 createDataSource() {
        return new za3((Context) this.b, ((si4) this.c).createDataSource());
    }

    @Override
    public final void d(int i) {
        ((b82) this.c).S(74, i);
    }

    @Override
    public final void dismiss() {
        ((mf3) this.c).dismiss();
    }

    @Override
    public final void f() {
        int i;
        b82 b82Var = (b82) this.c;
        xk9 xk9Var = b82Var.r;
        cl9 cl9Var = b82Var.s;
        if (cl9Var != null) {
            lk9 lk9Var = xk9Var.v3;
            if (lk9Var != null && lk9Var.w() && xk9Var.H4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (cl9Var.b0 == 2) {
                cl9Var.c0 = i;
            } else {
                cl9Var.g(i, true);
            }
            if (i != 0) {
                b82Var.a0();
            }
        }
        b82Var.d0();
    }

    @Override
    public final void g(u61 u61Var, d71 d71Var, boolean z) {
        mf3 mf3Var = (mf3) this.c;
        lf3 lf3Var = mf3Var.S1;
        if (d71Var != null) {
            ((e71) this.b).i(d71Var);
            mf3Var.Z1.e();
            e71 e71Var = mf3Var.b2;
            g45[] g45VarArr = mf3Var.W1;
            bh2[] bh2VarArr = mf3Var.X1;
            bh2 bh2Var = bh2VarArr[0];
            if (bh2Var != null) {
                g45 g45Var = g45VarArr[0];
                boolean z2 = e71Var.m;
                g45Var.b = z2;
                bh2Var.c(z2, true);
            }
            bh2 bh2Var2 = bh2VarArr[1];
            if (bh2Var2 != null) {
                g45 g45Var2 = g45VarArr[1];
                boolean z3 = e71Var.n;
                g45Var2.b = z3;
                bh2Var2.c(z3, true);
            }
            bh2 bh2Var3 = bh2VarArr[2];
            if (bh2Var3 != null) {
                g45 g45Var3 = g45VarArr[2];
                boolean z4 = e71Var.o;
                g45Var3.b = z4;
                bh2Var3.c(z4, true);
            }
            bh2 bh2Var4 = bh2VarArr[3];
            if (bh2Var4 != null) {
                g45 g45Var4 = g45VarArr[3];
                boolean z5 = e71Var.p;
                g45Var4.b = z5;
                bh2Var4.c(z5, true);
            }
            bh2 bh2Var5 = bh2VarArr[4];
            if (bh2Var5 != null) {
                g45 g45Var5 = g45VarArr[4];
                boolean z6 = e71Var.q;
                g45Var5.b = z6;
                bh2Var5.c(z6, true);
            }
            mf3Var.V1.a(lf3Var.d(), true);
            lf3Var.c(true);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final void h() {
        cl9 cl9Var = ((b82) this.c).s;
        if (cl9Var != null) {
            int i = cl9Var.b0;
            if (i == 2) {
                i = 0;
            }
            cl9Var.c0 = i;
            cl9Var.e(false, false);
            cl9Var.g(2, true);
        }
    }

    public final void i() {
        String str = (String) this.b;
        try {
            new File((File) ((ce4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j(mi9 mi9Var, boolean z) {
        ((b82) this.c).b.d1(mi9Var, z);
    }

    public final void l(y93 y93Var) {
        synchronized (y93Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new k30(this, y93Var, (byte) 0));
        }
    }

    @Override
    public final void m(iba ibaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((od1) ibaVar).a() + " " + i);
        ((vy6) this.b).q0(null);
    }

    @Override
    public final void n(iba ibaVar) {
        od1 od1Var = (od1) ibaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + od1Var.a());
        W(od1Var);
    }

    @Override
    public final void o(boolean z, float f2) {
        ((TextView) this.b).setText("Alpha " + yk0.o1);
        yk0.o1 = f2;
        ((yk0) this.c).l1.L();
    }

    @Override
    public final void onContentChanged() {
        b82 b82Var = (b82) this.c;
        cl9 cl9Var = b82Var.s;
        if (cl9Var != null) {
            cl9Var.setSendLoading(b82Var.r.l3());
        }
        b82Var.Y(true);
        b82Var.c0();
        q72 q72Var = b82Var.Q;
        gl.r(q72Var);
        gl.e3(q72Var, 1000L);
    }

    @Override
    public final void p(iba ibaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((od1) ibaVar).a() + " " + i);
    }

    public final ArrayList q() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.b;
        Class cls = (Class) ((wj6) this.c).b;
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
            arrayList2.add(new br2(str2, (byte) 0));
        }
        return arrayList2;
    }

    public final ek7 r(int i, long j, boolean z) {
        kp9 kp9Var = (kp9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray H0 = kp9Var.H0(j, 0L);
        if (H0 != null) {
            obj = H0.get(j2);
        }
        ek7 ek7Var = (ek7) obj;
        if (ek7Var == null && z) {
            ek7 ek7Var2 = new ek7();
            kp9Var.N0(j, 0L, j2, ek7Var2);
            return ek7Var2;
        }
        return ek7Var;
    }

    public final n84 s(Object... objArr) {
        Constructor a;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        a = ((ma3) this.b).a();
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
            return (n84) a.newInstance(objArr);
        } catch (Exception e3) {
            bv3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    rj0 rj0Var = (rj0) this.c;
                    if (rj0Var == null) {
                        rj0Var = ((vy6) this.b).I();
                        this.c = rj0Var;
                    }
                    return rj0Var.toString();
                } catch (oo7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    @Override
    public final void u() {
        b82 b82Var = (b82) this.c;
        if (b82Var.getCurrentItemTop() != b82Var.J) {
            b82Var.b.I1(b82Var, 0);
        }
        b82Var.e0();
        b82Var.Z();
    }

    public final boolean w() {
        if (((sh2) ((vy6) this.b).d) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void y(mk0 mk0Var) {
        b82 b82Var = (b82) this.c;
        s12 s12Var = b82Var.b;
        e eVar = s12Var.Z1;
        if (eVar != null && mk0Var != null && (mk0Var.b instanceof TL_iv.pageBlockMap) && gl.I1(eVar)) {
            s12 s12Var2 = new s12(b82Var.getContext(), s12Var.Z1, false, false, false, null);
            s12Var2.W3 = new Object();
            s12Var2.J1 = true;
            s12Var2.u3.setVisibility(8);
            s12Var2.t4 = new he(b82Var, mk0Var, s12Var2, (byte) 26);
            s12Var2.a1();
            s12Var2.show();
        }
    }

    public void z(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        uq9 v = uq9.v(absSeekBar.getContext(), attributeSet, e, i);
        Drawable p = v.p(0);
        if (p != null) {
            if (p instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) p;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable U = U(animationDrawable.getFrame(i2), true);
                    U.setLevel(10000);
                    animationDrawable2.addFrame(U, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                p = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(p);
        }
        Drawable p2 = v.p(1);
        if (p2 != null) {
            absSeekBar.setProgressDrawable(U(p2, false));
        }
        v.y();
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void v() {
    }

    @Override
    public final void x() {
    }

    public th2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public th2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public th2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public th2(ce4 ce4Var) {
        this.a = (byte) 2;
        this.b = ce4Var;
        this.c = f;
    }

    public th2(Context context) {
        this.a = (byte) 21;
        si4 si4Var = new si4((byte) 5);
        this.b = context.getApplicationContext();
        this.c = si4Var;
    }

    public th2(String str) {
        this.a = (byte) 27;
        this.c = null;
        this.b = str;
    }

    public th2(Handler handler, o30 o30Var) {
        this.a = (byte) 7;
        if (o30Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = o30Var;
    }

    public th2(EditText editText) {
        this.a = (byte) 25;
        this.b = editText;
        kz3 kz3Var = new kz3(editText);
        this.c = kz3Var;
        editText.addTextChangedListener(kz3Var);
        if (tx3.b == null) {
            synchronized (tx3.a) {
                if (tx3.b == null) {
                    ?? factory = new Editable.Factory();
                    try {
                        tx3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, tx3.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    tx3.b = factory;
                }
            }
        }
        editText.setEditableFactory(tx3.b);
    }

    public th2(ma3 ma3Var) {
        this.a = (byte) 22;
        this.b = ma3Var;
        this.c = new AtomicBoolean(false);
    }
}
