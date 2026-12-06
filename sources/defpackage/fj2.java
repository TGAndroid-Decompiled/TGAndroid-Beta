package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Handler;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsSeekBar;
import android.widget.ImageView;
import com.google.android.gms.cast.CastDevice;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import j$.util.Objects;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;
import org.telegram.messenger.a;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PhotoViewer;
public class fj2 implements hha, cl0, xj7, zq2, SuccessContinuation, td9, wl5, t39 {
    public static volatile fj2 d;
    public static final int[] e = {16843067, 16843068};
    public static final fje f = new Object();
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
            case 10:
                this.b = new mhd((byte) 12);
                this.c = new SparseIntArray();
                return;
            case 20:
                this.b = new HashSet();
                return;
            case 26:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                return;
            default:
                oe1 c = oe1.c(a.b);
                p32 p32Var = new p32((byte) 12);
                c.getClass();
                r4f.e("Must be called from the main thread.");
                gha ghaVar = c.c;
                ghaVar.getClass();
                try {
                    tnd tndVar = ghaVar.a;
                    wid widVar = new wid(p32Var);
                    Parcel R = tndVar.R();
                    ntd.d(R, widVar);
                    tndVar.V(R, 4);
                } catch (RemoteException e2) {
                    gha.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", tnd.class.getSimpleName());
                }
                this.b = new f27((byte) 23);
                gha b2 = c.b();
                this.c = b2;
                b2.a(this);
                Q(b2.c());
                return;
        }
    }

    public static void p(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(v83.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    public static boolean q(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj2.q(int, int, java.lang.CharSequence):boolean");
    }

    public static boolean r(Editable editable, KeyEvent keyEvent, boolean z) {
        ufc[] ufcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (ufcVarArr = (ufc[]) editable.getSpans(selectionStart, selectionEnd, ufc.class)) != null && ufcVarArr.length > 0) {
                for (ufc ufcVar : ufcVarArr) {
                    int spanStart = editable.getSpanStart(ufcVar);
                    int spanEnd = editable.getSpanEnd(ufcVar);
                    if (z) {
                        if (spanStart == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart && selectionStart < spanEnd) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                    } else {
                        if (spanEnd == selectionStart) {
                            editable.delete(spanStart, spanEnd);
                            return true;
                        }
                        if (selectionStart <= spanStart) {
                        }
                    }
                }
            }
        }
        return false;
    }

    public static fj2 x() {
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

    public static boolean y(defpackage.uz3 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fj2.y(uz3, android.text.Editable, int, int, boolean):boolean");
    }

    public final boolean A() {
        if (((ej2) ((f27) this.b).d) != null) {
            return true;
        }
        return false;
    }

    public void B(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        ou9 v = ou9.v(absSeekBar.getContext(), attributeSet, e, i);
        Drawable p = v.p(0);
        if (p != null) {
            if (p instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) p;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable N = N(animationDrawable.getFrame(i2), true);
                    N.setLevel(10000);
                    animationDrawable2.addFrame(N, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                p = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(p);
        }
        Drawable p2 = v.p(1);
        if (p2 != null) {
            absSeekBar.setProgressDrawable(N(p2, false));
        }
        v.y();
    }

    public final void C(h9 h9Var) {
        zfa zfaVar = (zfa) this.b;
        ((ActionMode.Callback) zfaVar.a).onDestroyActionMode(zfaVar.p(h9Var));
        tp tpVar = (tp) this.c;
        if (tpVar.F != null) {
            tpVar.f.getDecorView().removeCallbacks(tpVar.G);
        }
        if (tpVar.E != null) {
            xqc xqcVar = tpVar.H;
            if (xqcVar != null) {
                xqcVar.b();
            }
            xqc a = gpc.a(tpVar.E);
            a.a(0.0f);
            tpVar.H = a;
            a.d(new jp(this, (byte) 2));
        }
        tpVar.y = null;
        ViewGroup viewGroup = tpVar.K;
        WeakHashMap weakHashMap = gpc.a;
        woc.c(viewGroup);
        tpVar.w();
    }

    @Override
    public final lc6 F(by6 by6Var) {
        Uri uri;
        byte[] bArr;
        f27 f27Var = (f27) this.c;
        if (f27Var != null && (((uri = (Uri) f27Var.c) != null && uri.equals(by6Var.n)) || ((bArr = (byte[]) f27Var.b) != null && Arrays.equals(bArr, by6Var.k)))) {
            lc6 lc6Var = (lc6) ((f27) this.c).d;
            lc6Var.getClass();
            return lc6Var;
        }
        lc6 F = ((cl0) this.b).F(by6Var);
        if (F == null) {
            return null;
        }
        this.c = new f27(by6Var, F);
        return F;
    }

    public final void G(long j, File file) {
        synchronized (((x30) this.c).c) {
            ((x30) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final boolean H(h9 h9Var, u67 u67Var) {
        ViewGroup viewGroup = ((tp) this.c).K;
        WeakHashMap weakHashMap = gpc.a;
        woc.c(viewGroup);
        zfa zfaVar = (zfa) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) zfaVar.a;
        gnb p = zfaVar.p(h9Var);
        kta ktaVar = (kta) zfaVar.d;
        Menu menu = (Menu) ktaVar.get(u67Var);
        if (menu == null) {
            menu = new s77((Context) zfaVar.b, u67Var);
            ktaVar.put(u67Var, menu);
        }
        return callback.onPrepareActionMode(p, menu);
    }

    public final void I(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        ys5 q = ys5.q(hashSet);
        hashSet.clear();
        ws5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            xc3 xc3Var = (xc3) listIterator.next();
            xc3Var.getClass();
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            xc3Var.l(i, exc);
        }
    }

    public final void J(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable != null && obj.equals(this.b)) {
            this.c = null;
            runnable.run();
        }
    }

    public final void K(xc3 xc3Var) {
        ((HashSet) this.b).add(xc3Var);
        if (((xc3) this.c) != null) {
            return;
        }
        this.c = xc3Var;
        h84 e2 = xc3Var.b.e();
        xc3Var.z = e2;
        vc3 vc3Var = xc3Var.s;
        String str = dkc.a;
        e2.getClass();
        vc3Var.getClass();
        vc3Var.obtainMessage(1, new wc3(ze6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e2)).sendToTarget();
    }

    public final void L(kj2 kj2Var) {
        hj2 hj2Var;
        kj2 kj2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        f27 f27Var = (f27) this.b;
        kj2 kj2Var3 = (kj2) f27Var.c;
        if (yo.w()) {
            if (kj2Var3 == null) {
                if (kj2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = kj2Var3.b;
                if (kj2Var != null && arrayList.size() == kj2Var.b.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        jj2 h2 = kj2Var3.h(i);
                        jj2 h3 = kj2Var.h(i);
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
        if (((ej2) f27Var.d) != null && kj2Var != null) {
            f27Var.i(kj2Var);
        }
        if (((ej2) f27Var.d) != null && (kj2Var2 = (kj2) f27Var.c) != null) {
            f27Var.k0(kj2Var2);
        }
        if (kj2Var != null && kj2Var.b.size() > 0 && !kj2Var.h(0).a.startsWith("audio/") && (hj2Var = (hj2) f27Var.b) != null) {
            hj2Var.k(null, null);
        }
        ej2 ej2Var = (ej2) f27Var.d;
        if (ej2Var != null && kj2Var != null) {
            ej2Var.d = kj2Var;
            ej2Var.g = 0;
            ej2Var.h = 0;
            ej2Var.p();
        }
        f27Var.c = kj2Var;
    }

    @Override
    public final void M(long j) {
        ((e) this.b).presentFragment(gw1.ga(j));
        ((sq2) this.c).dismiss();
    }

    public final Drawable N(Drawable drawable, boolean z) {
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
                drawableArr[i] = N(drawable2, z2);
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
    public final lc6 O(byte[] bArr) {
        byte[] bArr2;
        f27 f27Var = (f27) this.c;
        if (f27Var != null && (bArr2 = (byte[]) f27Var.b) != null && Arrays.equals(bArr2, bArr)) {
            lc6 lc6Var = (lc6) ((f27) this.c).d;
            lc6Var.getClass();
            return lc6Var;
        }
        lc6 O = ((cl0) this.b).O(bArr);
        this.c = new f27(bArr, O);
        return O;
    }

    public final p9c P(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((a0a[]) this.c)[i2];
                }
                i2++;
            } else {
                vnd.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new wq3();
            }
        }
    }

    public final void Q(se1 se1Var) {
        String str;
        String M0;
        f27 f27Var = (f27) this.b;
        if (se1Var != null) {
            r4f.e("Must be called from the main thread.");
            vg9 vg9Var = se1Var.j;
            String a = se1Var.a();
            if (!TextUtils.isEmpty(a) && vg9Var != null) {
                ej2 ej2Var = (ej2) f27Var.d;
                if (ej2Var == null || !TextUtils.equals(ej2Var.c.a(), a)) {
                    f27Var.q0(new ej2(se1Var, (gha) this.c, vg9Var));
                    r4f.e("Must be called from the main thread.");
                    CastDevice castDevice = se1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer r0 = PhotoViewer.r0();
                    hj2.h();
                    if (r0.F != null && r0.f0 != null && r0.V0()) {
                        h41 h41Var = new h41(r0.f0, new b83());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = fg6.a0(null, null, 2131752060, str);
                        } else {
                            M0 = fg6.M0(2131752061, null);
                        }
                        h41Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    public final int R(int i) {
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
    public final void a(aga agaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((se1) agaVar).a() + " " + i);
        ((f27) this.b).q0(null);
    }

    @Override
    public final void b(aga agaVar) {
        se1 se1Var = (se1) agaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + se1Var.a());
        Q(se1Var);
    }

    @Override
    public final void b0() {
        sq2 sq2Var = (sq2) this.c;
        sq2Var.r1.d.h3.O(true);
        sq2Var.q1.d.h3.O(true);
    }

    @Override
    public final boolean mo5c(float f2, float f3, int i, View view) {
        switch (this.a) {
            case 23:
                xl3 xl3Var = (xl3) this.c;
                if (view instanceof sh3) {
                    sh3 sh3Var = (sh3) view;
                    if (sh3Var.n2) {
                        xl3Var.i5(sh3Var.getDialogId(), view);
                        return true;
                    }
                }
                ll3 ll3Var = xl3Var.A0;
                if (ll3Var != null && ll3Var.getVisibility() == 0 && xl3Var.A0.n) {
                    return false;
                }
                return xl3Var.D4(view, i, f2, ((wl3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                bx3 bx3Var = (bx3) this.c;
                if (bx3Var.getParentActivity() != null && (view instanceof jh5)) {
                    ((ImageView) view.getTag(2131296587)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bx3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{fg6.M0(2131751556, null)}, new ww3(this, i, (byte) 0));
                        bx3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void close() {
        ((sq2) this.c).j1.E(0);
    }

    @Override
    public final void d(aga agaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((se1) agaVar).a() + " " + i);
    }

    @Override
    public final void e(aga agaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((se1) agaVar).a());
    }

    @Override
    public final void f(aga agaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((se1) agaVar).a() + " " + z);
    }

    @Override
    public final void g(aga agaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((se1) agaVar).a() + " " + i);
    }

    @Override
    public final Object mo0get() {
        Context context = (Context) ((u9) this.b).a;
        oz2 oz2Var = (oz2) ((u9) this.c).a;
        context.getClass();
        oz2Var.getClass();
        return nm4.a(esf.d, new n59(new pz2((byte) 1), (byte) 4), cne.a(oz2Var), new mm4(context, (byte) 0));
    }

    @Override
    public final v48 h(sl5 sl5Var, ol5 ol5Var) {
        ((lcf) this.b).getClass();
        return new e27(new vl5(sl5Var, ol5Var), (List) this.c, false, (byte) 26);
    }

    @Override
    public final void i(boolean z) {
        m91 m91Var = ((k91) this.c).b;
        m91Var.y.finishFragment();
        p91 p91Var = m91Var.y;
        ((gw1) this.b).k6(p91Var.Q, p91Var.R + 86400, z);
    }

    @Override
    public final void j() {
        switch (this.a) {
            case 23:
                Point point = ul.q;
                if (point.x > point.y) {
                    ((xl3) this.c).finishPreviewFragment();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void k(aga agaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((se1) agaVar).a() + " " + i);
    }

    @Override
    public final void l(aga agaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((se1) agaVar).a() + " " + str);
    }

    @Override
    public final void m(aga agaVar, String str) {
        se1 se1Var = (se1) agaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + se1Var.a() + " " + str);
        Q(se1Var);
    }

    @Override
    public final v48 n() {
        return new e27(((lcf) this.b).n(), (List) this.c, false, (byte) 26);
    }

    @Override
    public final void o(float f2) {
        switch (this.a) {
            case 23:
                Point point = ul.q;
                if (point.x > point.y) {
                    ((xl3) this.c).movePreviewFragment(f2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final void s(tb3 tb3Var) {
        synchronized (tb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new n40(this, tb3Var, (byte) 0));
        }
    }

    public final int t(int i, int i2, CharSequence charSequence) {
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
        int i10 = ((int[][]) this.b)[er8.F(i)][i2];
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
            if (q(iArr[i12], i2, charSequence)) {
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
                        eg6.i("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
                    i7 += t(iArr[i12], i11, charSequence);
                }
                if (i7 < i13) {
                    i13 = i7;
                    i14 = i8;
                }
                if (i == iArr[(i12 + 1) % 2]) {
                    if (!z2) {
                        i9 = t(i, i11, charSequence) + 2;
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
        if (q(3, i2, charSequence)) {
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
                i3 += t(3, i17, charSequence);
            }
            if (i3 < i13) {
                i13 = i3;
                i14 = i4;
            }
        }
        if (i13 != Integer.MAX_VALUE) {
            ((int[][]) this.b)[er8.F(i)][i2] = i13;
            ((int[][]) this.c)[er8.F(i)][i2] = i14;
            return i13;
        }
        ql4.e(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        return 0;
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        z03 z03Var = (z03) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            ng4 ng4Var = z03Var.g;
            for (File file : ng4.g(((File) ng4Var.c).listFiles(z03.r))) {
                file.delete();
            }
            ng4 ng4Var2 = z03Var.m.b.b;
            h23.b(ng4.g(((File) ng4Var2.e).listFiles()));
            h23.b(ng4.g(((File) ng4Var2.f).listFiles()));
            h23.b(ng4.g(((File) ng4Var2.h).listFiles()));
            z03Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        t83 t83Var = z03Var.b;
        if (booleanValue) {
            t83Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((j23) z03Var.e.b, new mhd(this));
        }
        fpb.c("An invalid data collection token was used.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    vk0 vk0Var = (vk0) this.c;
                    if (vk0Var == null) {
                        vk0Var = ((f27) this.b).J();
                        this.c = vk0Var;
                    }
                    return vk0Var.toString();
                } catch (it7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final byte[] u(k74 k74Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(k74Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(k74Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(k74Var.c);
            dataOutputStream.writeLong(k74Var.d);
            dataOutputStream.write(k74Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            fpb.d(e2);
            return null;
        }
    }

    public final void v() {
        h62 h62Var = (h62) this.c;
        if (h62Var.V0 == this.b) {
            h62Var.V0 = null;
            h62Var.U0 = false;
        }
    }

    public final nn7 w(int i, long j, boolean z) {
        mhd mhdVar = (mhd) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray x = mhdVar.x(j, 0L);
        if (x != null) {
            obj = x.get(j2);
        }
        nn7 nn7Var = (nn7) obj;
        if (nn7Var == null && z) {
            nn7 nn7Var2 = new nn7();
            mhdVar.I(j, 0L, j2, nn7Var2);
            return nn7Var2;
        }
        return nn7Var;
    }

    public final boolean z(CharSequence charSequence, int i, int i2, yz3 yz3Var) {
        byte b;
        if (yz3Var.c == 0) {
            jd3 jd3Var = (jd3) this.c;
            uk7 b2 = yz3Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            jd3Var.getClass();
            ThreadLocal threadLocal = jd3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = jd3Var.a;
            String sb2 = sb.toString();
            int i3 = t18.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            yz3Var.c = b;
        }
        if (yz3Var.c != 2) {
            return false;
        }
        return true;
    }

    private final void D() {
    }

    private final void E(float f2) {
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

    public fj2(Context context) {
        this.a = (byte) 22;
        this.b = context;
        this.c = null;
    }

    public fj2(ng4 ng4Var) {
        this.a = (byte) 2;
        this.b = ng4Var;
        this.c = f;
    }

    public fj2(j93 j93Var) {
        this.a = (byte) 19;
        r41 r41Var = new r41((byte) 0);
        r41Var.c = new grf((byte) 17);
        this.c = r41Var;
        this.b = j93Var;
    }

    public fj2(zfa zfaVar, ll2 ll2Var, jd3 jd3Var) {
        this.a = (byte) 25;
        this.b = zfaVar;
        this.c = jd3Var;
    }

    public fj2(Handler handler, r40 r40Var) {
        this.a = (byte) 7;
        if (r40Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = r40Var;
    }

    public fj2(vf3 vf3Var) {
        this.a = (byte) 21;
        this.c = vf3Var;
    }

    public fj2(bx3 bx3Var) {
        this.a = (byte) 24;
        this.c = bx3Var;
        this.b = new Rect();
    }
}
