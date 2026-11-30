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
public class uh2 implements vda, l2a, xj0, mh7, cm9, r73, m71, ju3, m18 {
    public static volatile uh2 d;
    public static final int[] e = {16843067, 16843068};
    public static final jfe f = new Object();
    public static final Object h = new Object();
    public static int n;
    public final byte a;
    public Object b;
    public Object c;

    public uh2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                return;
            case 11:
                this.b = new rq9((byte) 11);
                this.c = new SparseIntArray();
                return;
            case 14:
                return;
            case 26:
                this.b = new HashMap();
                this.c = zk2.b;
                return;
            default:
                kd1 c = kd1.c(a.b);
                h22 h22Var = new h22((byte) 12);
                c.getClass();
                r0f.e("Must be called from the main thread.");
                uda udaVar = c.c;
                udaVar.getClass();
                try {
                    vjd vjdVar = udaVar.a;
                    zed zedVar = new zed(h22Var);
                    Parcel R = vjdVar.R();
                    ppd.d(R, zedVar);
                    vjdVar.V(R, 4);
                } catch (RemoteException e2) {
                    uda.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", vjd.class.getSimpleName());
                }
                this.b = new wz6((byte) 23);
                uda b2 = c.b();
                this.c = b2;
                b2.a(this);
                Y(b2.c());
                return;
        }
    }

    public static uh2 G() {
        uh2 uh2Var;
        uh2 uh2Var2 = d;
        if (uh2Var2 == null) {
            synchronized (uh2.class) {
                uh2Var = d;
                if (uh2Var == null) {
                    uh2Var = new uh2((byte) 0);
                    d = uh2Var;
                }
            }
            return uh2Var;
        }
        return uh2Var2;
    }

    public static defpackage.uh2 k(android.content.Context r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh2.k(android.content.Context):uh2");
    }

    public static zk2 t(zk2 zk2Var, List list) {
        zk2Var.getClass();
        Map map = zk2Var.a;
        HashMap hashMap = new HashMap(map);
        HashSet hashSet = new HashSet(list);
        for (String str : map.keySet()) {
            if (!hashSet.contains(str)) {
                hashMap.remove(str);
            }
        }
        return new zk2(hashMap);
    }

    @Override
    public final void A(boolean z) {
        i81 i81Var = ((g81) this.c).b;
        i81Var.y.finishFragment();
        l81 l81Var = i81Var.y;
        ((cv1) this.b).j6(l81Var.Q, l81Var.R + 86400, z);
    }

    @Override
    public final void B(mk0 mk0Var) {
        c82 c82Var = (c82) this.c;
        s12 s12Var = c82Var.b;
        e eVar = s12Var.Z1;
        if (eVar != null && mk0Var != null && (mk0Var.b instanceof TL_iv.pageBlockMap) && hl.I1(eVar)) {
            s12 s12Var2 = new s12(c82Var.getContext(), s12Var.Z1, false, false, false, null);
            s12Var2.W3 = new Object();
            s12Var2.J1 = true;
            s12Var2.u3.setVisibility(8);
            s12Var2.t4 = new ie(c82Var, mk0Var, s12Var2, (byte) 26);
            s12Var2.a1();
            s12Var2.show();
        }
    }

    public final ArrayList C() {
        ?? arrayList;
        ArrayList arrayList2 = new ArrayList();
        Context context = (Context) this.b;
        Class cls = (Class) ((al6) this.c).b;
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
            arrayList2.add(new cr2(str2, (byte) 0));
        }
        return arrayList2;
    }

    @Override
    public final void D(int i) {
        c82 c82Var = (c82) this.c;
        c82Var.b.I1(c82Var, i);
        c82Var.f0();
        c82Var.a0();
    }

    public final gl7 E(int i, long j, boolean z) {
        rq9 rq9Var = (rq9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray C0 = rq9Var.C0(j, 0L);
        if (C0 != null) {
            obj = C0.get(j2);
        }
        gl7 gl7Var = (gl7) obj;
        if (gl7Var == null && z) {
            gl7 gl7Var2 = new gl7();
            rq9Var.J0(j, 0L, j2, gl7Var2);
            return gl7Var2;
        }
        return gl7Var;
    }

    public final p84 F(Object... objArr) {
        Constructor b;
        synchronized (((AtomicBoolean) this.c)) {
            if (!((AtomicBoolean) this.c).get()) {
                try {
                    try {
                        b = ((pa3) this.b).b();
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating extension", e2);
                    }
                } catch (ClassNotFoundException unused) {
                    ((AtomicBoolean) this.c).set(true);
                }
            }
            b = null;
        }
        if (b == null) {
            return null;
        }
        try {
            return (p84) b.newInstance(objArr);
        } catch (Exception e3) {
            js3.f("Unexpected error creating extractor", e3);
            return null;
        }
    }

    public final boolean H() {
        if (((th2) ((wz6) this.b).d) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final da6 I(tv6 tv6Var) {
        Uri uri;
        byte[] bArr;
        wz6 wz6Var = (wz6) this.c;
        if (wz6Var != null && (((uri = (Uri) wz6Var.c) != null && uri.equals(tv6Var.n)) || ((bArr = (byte[]) wz6Var.b) != null && Arrays.equals(bArr, tv6Var.k)))) {
            da6 da6Var = (da6) ((wz6) this.c).d;
            da6Var.getClass();
            return da6Var;
        }
        da6 I = ((xj0) this.b).I(tv6Var);
        if (I == null) {
            return null;
        }
        this.c = new wz6(tv6Var, I);
        return I;
    }

    @Override
    public final void J(dm9 dm9Var, View view) {
        c82 c82Var = (c82) this.c;
        jw5 jw5Var = new jw5(c82Var, (trb) this.b, view, false, false, true);
        jw5Var.b0 = true;
        e eVar = c82Var.b.Z1;
        c82Var.getContext();
        c82Var.I = rm9.b(jw5Var, eVar, dm9Var, true);
    }

    public void K(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        er9 v = er9.v(absSeekBar.getContext(), attributeSet, e, i);
        Drawable p = v.p(0);
        if (p != null) {
            if (p instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) p;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable W = W(animationDrawable.getFrame(i2), true);
                    W.setLevel(10000);
                    animationDrawable2.addFrame(W, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                p = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(p);
        }
        Drawable p2 = v.p(1);
        if (p2 != null) {
            absSeekBar.setProgressDrawable(W(p2, false));
        }
        v.y();
    }

    @Override
    public final void L() {
        jm9 jm9Var = ((c82) this.c).s;
        if (jm9Var != null) {
            int i = 0;
            jm9Var.e(false, true);
            int i2 = jm9Var.c0;
            if (i2 != 2) {
                i = i2;
            }
            jm9Var.g(i, true);
        }
    }

    public final void M(f9 f9Var) {
        nca ncaVar = (nca) this.b;
        ((ActionMode.Callback) ncaVar.a).onDestroyActionMode(ncaVar.q(f9Var));
        bp bpVar = (bp) this.c;
        if (bpVar.F != null) {
            bpVar.f.getDecorView().removeCallbacks(bpVar.G);
        }
        if (bpVar.E != null) {
            ymc ymcVar = bpVar.H;
            if (ymcVar != null) {
                ymcVar.b();
            }
            ymc a = hlc.a(bpVar.E);
            a.a(0.0f);
            bpVar.H = a;
            a.d(new ro(this, (byte) 2));
        }
        bpVar.y = null;
        ViewGroup viewGroup = bpVar.K;
        WeakHashMap weakHashMap = hlc.a;
        xkc.c(viewGroup);
        bpVar.w();
    }

    @Override
    public final jw5 N(View view) {
        c82 c82Var = (c82) this.c;
        jw5 jw5Var = new jw5(c82Var, (trb) this.b, view, false, false, true);
        c82Var.I = jw5Var;
        return jw5Var;
    }

    @Override
    public final void O() {
        c82 c82Var = (c82) this.c;
        c82Var.c0();
        c82Var.d0();
    }

    @Override
    public final void P(bm9 bm9Var, View view) {
        c82 c82Var = (c82) this.c;
        jw5 jw5Var = new jw5(c82Var, (trb) this.b, view, false, false, true);
        jw5Var.b0 = true;
        c82Var.I = rm9.c(jw5Var, c82Var.b.Z1, c82Var.getContext(), (trb) this.b, bm9Var, true);
    }

    public final void Q(long j, File file) {
        synchronized (((u20) this.c).c) {
            ((u20) this.c).d.put(Long.valueOf(j), file);
        }
    }

    @Override
    public final da6 R(byte[] bArr) {
        byte[] bArr2;
        wz6 wz6Var = (wz6) this.c;
        if (wz6Var != null && (bArr2 = (byte[]) wz6Var.b) != null && Arrays.equals(bArr2, bArr)) {
            da6 da6Var = (da6) ((wz6) this.c).d;
            da6Var.getClass();
            return da6Var;
        }
        da6 R = ((xj0) this.b).R(bArr);
        this.c = new wz6(bArr, R);
        return R;
    }

    public final void S(zk2 zk2Var) {
        for (Map.Entry entry : new HashMap((HashMap) this.b).entrySet()) {
            if (entry.getKey() == null) {
                List list = (List) entry.getValue();
                if (!t(zk2Var, list).equals(t((zk2) this.c, list))) {
                    throw null;
                }
            } else {
                fhc.d();
                return;
            }
        }
        this.c = zk2Var;
    }

    public final boolean T(f9 f9Var, l47 l47Var) {
        ViewGroup viewGroup = ((bp) this.c).K;
        WeakHashMap weakHashMap = hlc.a;
        xkc.c(viewGroup);
        nca ncaVar = (nca) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) ncaVar.a;
        mjb q = ncaVar.q(f9Var);
        npa npaVar = (npa) ncaVar.d;
        Menu menu = (Menu) npaVar.get(l47Var);
        if (menu == null) {
            menu = new j57((Context) ncaVar.b, l47Var);
            npaVar.put(l47Var, menu);
        }
        return callback.onPrepareActionMode(q, menu);
    }

    public final void U() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public final void V(zh2 zh2Var) {
        wh2 wh2Var;
        zh2 zh2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        wz6 wz6Var = (wz6) this.b;
        zh2 zh2Var3 = (zh2) wz6Var.c;
        if (go.w()) {
            if (zh2Var3 == null) {
                if (zh2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = zh2Var3.a;
                if (zh2Var != null && arrayList.size() == zh2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        yh2 c = zh2Var3.c(i);
                        yh2 c2 = zh2Var.c(i);
                        if (c == null) {
                            if (c2 == null) {
                            }
                        } else if (c2 != null && Objects.equals(c.a, c2.a) && Objects.equals(c.b, c2.b) && Objects.equals(c.c, c2.c) && c.d.equals(c2.d) && c.e == c2.e && c.f == c2.f) {
                        }
                    }
                    return;
                }
            }
        }
        if (((th2) wz6Var.d) != null && zh2Var != null) {
            wz6Var.o(zh2Var);
        }
        if (((th2) wz6Var.d) != null && (zh2Var2 = (zh2) wz6Var.c) != null) {
            wz6Var.h0(zh2Var2);
        }
        if (zh2Var != null && zh2Var.a.size() > 0 && !zh2Var.c(0).a.startsWith("audio/") && (wh2Var = (wh2) wz6Var.b) != null) {
            wh2Var.k(null, null);
        }
        th2 th2Var = (th2) wz6Var.d;
        if (th2Var != null && zh2Var != null) {
            th2Var.d = zh2Var;
            th2Var.g = 0;
            th2Var.h = 0;
            th2Var.p();
        }
        wz6Var.c = zh2Var;
    }

    public final Drawable W(Drawable drawable, boolean z) {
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
                drawableArr[i] = W(drawable2, z2);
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

    public final v5c X(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((pw9[]) this.c)[i2];
                }
                i2++;
            } else {
                xjd.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new cp3();
            }
        }
    }

    public final void Y(od1 od1Var) {
        String str;
        String M0;
        wz6 wz6Var = (wz6) this.b;
        if (od1Var != null) {
            r0f.e("Must be called from the main thread.");
            kd9 kd9Var = od1Var.j;
            String a = od1Var.a();
            if (!TextUtils.isEmpty(a) && kd9Var != null) {
                th2 th2Var = (th2) wz6Var.d;
                if (th2Var == null || !TextUtils.equals(th2Var.c.a(), a)) {
                    wz6Var.n0(new th2(od1Var, (uda) this.c, kd9Var));
                    r0f.e("Must be called from the main thread.");
                    CastDevice castDevice = od1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer r0 = PhotoViewer.r0();
                    wh2.h();
                    if (r0.F != null && r0.f0 != null && r0.V0()) {
                        e31 e31Var = new e31(r0.f0, new j63());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = xd6.a0(null, null, 2131752059, str);
                        } else {
                            M0 = xd6.M0(2131752060, null);
                        }
                        e31Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    public final int Z(int i) {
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh2.a(float):boolean");
    }

    @Override
    public final void b(aq9 aq9Var, String str) {
        c82 c82Var = (c82) this.c;
        m1c m1cVar = c82Var.w;
        if (m1cVar == null) {
            trb trbVar = (trb) this.b;
            m1cVar = new m1c(new x72(this, trbVar, (byte) 0), trbVar);
            c82Var.w = m1cVar;
        }
        m1cVar.e(aq9Var, str);
    }

    @Override
    public final void c(oca ocaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((od1) ocaVar).a() + " " + i);
        ((wz6) this.b).n0(null);
    }

    @Override
    public final t73 createDataSource() {
        return new cb3((Context) this.b, ((zi4) this.c).createDataSource());
    }

    @Override
    public final void d(oca ocaVar) {
        od1 od1Var = (od1) ocaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + od1Var.a());
        Y(od1Var);
    }

    @Override
    public final void dismiss() {
        ((pf3) this.c).dismiss();
    }

    @Override
    public final void e(oca ocaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((od1) ocaVar).a() + " " + i);
    }

    @Override
    public final void f(int i) {
        ((c82) this.c).S(74, i);
    }

    @Override
    public final void g(u61 u61Var, d71 d71Var, boolean z) {
        pf3 pf3Var = (pf3) this.c;
        of3 of3Var = pf3Var.S1;
        if (d71Var != null) {
            ((e71) this.b).i(d71Var);
            pf3Var.Z1.e();
            e71 e71Var = pf3Var.b2;
            k55[] k55VarArr = pf3Var.W1;
            ch2[] ch2VarArr = pf3Var.X1;
            ch2 ch2Var = ch2VarArr[0];
            if (ch2Var != null) {
                k55 k55Var = k55VarArr[0];
                boolean z2 = e71Var.m;
                k55Var.b = z2;
                ch2Var.c(z2, true);
            }
            ch2 ch2Var2 = ch2VarArr[1];
            if (ch2Var2 != null) {
                k55 k55Var2 = k55VarArr[1];
                boolean z3 = e71Var.n;
                k55Var2.b = z3;
                ch2Var2.c(z3, true);
            }
            ch2 ch2Var3 = ch2VarArr[2];
            if (ch2Var3 != null) {
                k55 k55Var3 = k55VarArr[2];
                boolean z4 = e71Var.o;
                k55Var3.b = z4;
                ch2Var3.c(z4, true);
            }
            ch2 ch2Var4 = ch2VarArr[3];
            if (ch2Var4 != null) {
                k55 k55Var4 = k55VarArr[3];
                boolean z5 = e71Var.p;
                k55Var4.b = z5;
                ch2Var4.c(z5, true);
            }
            ch2 ch2Var5 = ch2VarArr[4];
            if (ch2Var5 != null) {
                k55 k55Var5 = k55VarArr[4];
                boolean z6 = e71Var.q;
                k55Var5.b = z6;
                ch2Var5.c(z6, true);
            }
            pf3Var.V1.a(of3Var.d(), true);
            of3Var.c(true);
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final void h(oca ocaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((od1) ocaVar).a());
    }

    @Override
    public final void i() {
        int i;
        c82 c82Var = (c82) this.c;
        em9 em9Var = c82Var.r;
        jm9 jm9Var = c82Var.s;
        if (jm9Var != null) {
            sl9 sl9Var = em9Var.v3;
            if (sl9Var != null && sl9Var.w() && em9Var.H4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (jm9Var.b0 == 2) {
                jm9Var.c0 = i;
            } else {
                jm9Var.g(i, true);
            }
            if (i != 0) {
                c82Var.b0();
            }
        }
        c82Var.e0();
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j(oca ocaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((od1) ocaVar).a() + " " + z);
    }

    @Override
    public final void l(oca ocaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((od1) ocaVar).a() + " " + i);
    }

    @Override
    public final void m(oca ocaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((od1) ocaVar).a() + " " + i);
    }

    @Override
    public final void n() {
        ((cu3) this.c).b(((lu3) this.b).getText());
    }

    @Override
    public final void o(boolean z, float f2) {
        ((TextView) this.b).setText("Alpha " + yk0.o1);
        yk0.o1 = f2;
        ((yk0) this.c).l1.L();
    }

    @Override
    public final void onContentChanged() {
        c82 c82Var = (c82) this.c;
        jm9 jm9Var = c82Var.s;
        if (jm9Var != null) {
            jm9Var.setSendLoading(c82Var.r.l3());
        }
        c82Var.Z(true);
        c82Var.d0();
        r72 r72Var = c82Var.Q;
        hl.r(r72Var);
        hl.e3(r72Var, 1000L);
    }

    @Override
    public final void p(oca ocaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((od1) ocaVar).a() + " " + str);
    }

    @Override
    public final void q(oca ocaVar, String str) {
        od1 od1Var = (od1) ocaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + od1Var.a() + " " + str);
        Y(od1Var);
    }

    public final void r() {
        String str = (String) this.b;
        try {
            new File((File) ((ie4) this.c).c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    @Override
    public final void s() {
        jm9 jm9Var = ((c82) this.c).s;
        if (jm9Var != null) {
            int i = jm9Var.b0;
            if (i == 2) {
                i = 0;
            }
            jm9Var.c0 = i;
            jm9Var.e(false, false);
            jm9Var.g(2, true);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    rj0 rj0Var = (rj0) this.c;
                    if (rj0Var == null) {
                        rj0Var = ((wz6) this.b).H();
                        this.c = rj0Var;
                    }
                    return rj0Var.toString();
                } catch (vp7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    @Override
    public final void u(tj9 tj9Var, boolean z) {
        ((c82) this.c).b.d1(tj9Var, z);
    }

    @Override
    public final Object w(Uri uri, x73 x73Var) {
        jh4 jh4Var = (jh4) ((m18) this.b).w(uri, x73Var);
        List list = (List) this.c;
        if (list != null && !list.isEmpty()) {
            return (jh4) jh4Var.a(list);
        }
        return jh4Var;
    }

    public final void y(ba3 ba3Var) {
        synchronized (ba3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new k30(this, ba3Var, (byte) 0));
        }
    }

    @Override
    public final void z() {
        c82 c82Var = (c82) this.c;
        if (c82Var.getCurrentItemTop() != c82Var.J) {
            c82Var.b.I1(c82Var, 0);
        }
        c82Var.f0();
        c82Var.a0();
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

    public uh2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public uh2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public uh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public uh2(ie4 ie4Var) {
        this.a = (byte) 2;
        this.b = ie4Var;
        this.c = f;
    }

    public uh2(Context context) {
        this.a = (byte) 21;
        zi4 zi4Var = new zi4((byte) 5);
        this.b = context.getApplicationContext();
        this.c = zi4Var;
    }

    public uh2(String str) {
        this.a = (byte) 27;
        this.c = null;
        this.b = str;
    }

    public uh2(Handler handler, o30 o30Var) {
        this.a = (byte) 7;
        if (o30Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = o30Var;
    }

    public uh2(EditText editText) {
        this.a = (byte) 25;
        this.b = editText;
        nz3 nz3Var = new nz3(editText);
        this.c = nz3Var;
        editText.addTextChangedListener(nz3Var);
        if (wx3.b == null) {
            synchronized (wx3.a) {
                if (wx3.b == null) {
                    ?? factory = new Editable.Factory();
                    try {
                        wx3.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, wx3.class.getClassLoader());
                    } catch (Throwable unused) {
                    }
                    wx3.b = factory;
                }
            }
        }
        editText.setEditableFactory(wx3.b);
    }

    public uh2(pa3 pa3Var) {
        this.a = (byte) 22;
        this.b = pa3Var;
        this.c = new AtomicBoolean(false);
    }
}
