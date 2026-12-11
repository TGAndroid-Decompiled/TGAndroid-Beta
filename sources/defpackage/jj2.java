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
public class jj2 implements uha, il0, qk7, dr2, SuccessContinuation, pe9, zm5, t49 {
    public static volatile jj2 d;
    public static final int[] e = {16843067, 16843068};
    public static final rje f = new Object();
    public static final Object h = new Object();
    public static int n;
    public final byte a;
    public Object b;
    public Object c;

    public jj2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                return;
            case 10:
                this.b = new ou9((byte) 13);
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
                se1 c = se1.c(a.b);
                p32 p32Var = new p32((byte) 12);
                c.getClass();
                f5f.e("Must be called from the main thread.");
                tha thaVar = c.c;
                thaVar.getClass();
                try {
                    fod fodVar = thaVar.a;
                    hjd hjdVar = new hjd(p32Var);
                    Parcel R = fodVar.R();
                    ztd.d(R, hjdVar);
                    fodVar.V(R, 4);
                } catch (RemoteException e2) {
                    tha.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", fod.class.getSimpleName());
                }
                this.b = new x27((byte) 23);
                tha b2 = c.b();
                this.c = b2;
                b2.a(this);
                R(b2.c());
                return;
        }
    }

    public static void p(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(y83.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    public static boolean q(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj2.q(int, int, java.lang.CharSequence):boolean");
    }

    public static boolean r(Editable editable, KeyEvent keyEvent, boolean z) {
        cgc[] cgcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (cgcVarArr = (cgc[]) editable.getSpans(selectionStart, selectionEnd, cgc.class)) != null && cgcVarArr.length > 0) {
                for (cgc cgcVar : cgcVarArr) {
                    int spanStart = editable.getSpanStart(cgcVar);
                    int spanEnd = editable.getSpanEnd(cgcVar);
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

    public static jj2 x() {
        jj2 jj2Var;
        jj2 jj2Var2 = d;
        if (jj2Var2 == null) {
            synchronized (jj2.class) {
                jj2Var = d;
                if (jj2Var == null) {
                    jj2Var = new jj2((byte) 0);
                    d = jj2Var;
                }
            }
            return jj2Var;
        }
        return jj2Var2;
    }

    public static boolean y(defpackage.wz3 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jj2.y(wz3, android.text.Editable, int, int, boolean):boolean");
    }

    public final boolean A() {
        if (((ij2) ((x27) this.b).d) != null) {
            return true;
        }
        return false;
    }

    public void B(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        op9 v = op9.v(absSeekBar.getContext(), attributeSet, e, i);
        Drawable o = v.o(0);
        if (o != null) {
            if (o instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) o;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable P = P(animationDrawable.getFrame(i2), true);
                    P.setLevel(10000);
                    animationDrawable2.addFrame(P, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                o = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(o);
        }
        Drawable o2 = v.o(1);
        if (o2 != null) {
            absSeekBar.setProgressDrawable(P(o2, false));
        }
        v.y();
    }

    public final void C(h9 h9Var) {
        k7d k7dVar = (k7d) this.b;
        ((ActionMode.Callback) k7dVar.a).onDestroyActionMode(k7dVar.h(h9Var));
        aq aqVar = (aq) this.c;
        if (aqVar.F != null) {
            aqVar.f.getDecorView().removeCallbacks(aqVar.G);
        }
        if (aqVar.E != null) {
            grc grcVar = aqVar.H;
            if (grcVar != null) {
                grcVar.b();
            }
            grc a = qpc.a(aqVar.E);
            a.a(0.0f);
            aqVar.H = a;
            a.d(new qp(this, (byte) 2));
        }
        aqVar.y = null;
        ViewGroup viewGroup = aqVar.K;
        WeakHashMap weakHashMap = qpc.a;
        gpc.c(viewGroup);
        aqVar.w();
    }

    @Override
    public final pd6 F(uy6 uy6Var) {
        Uri uri;
        byte[] bArr;
        x27 x27Var = (x27) this.c;
        if (x27Var != null && (((uri = (Uri) x27Var.c) != null && uri.equals(uy6Var.n)) || ((bArr = (byte[]) x27Var.b) != null && Arrays.equals(bArr, uy6Var.k)))) {
            pd6 pd6Var = (pd6) ((x27) this.c).d;
            pd6Var.getClass();
            return pd6Var;
        }
        pd6 F = ((il0) this.b).F(uy6Var);
        if (F == null) {
            return null;
        }
        this.c = new x27(uy6Var, F);
        return F;
    }

    public final void G(long j, File file) {
        synchronized (((b40) this.c).c) {
            ((b40) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final void H(long j, File file) {
        synchronized (((b40) this.c).c) {
            ((b40) this.c).d.put(Long.valueOf(j), file);
        }
        ((b40) this.c).a.post(new a40(this, j, (ft6) this.b, file, (byte) 1));
    }

    public final boolean I(h9 h9Var, m77 m77Var) {
        ViewGroup viewGroup = ((aq) this.c).K;
        WeakHashMap weakHashMap = qpc.a;
        gpc.c(viewGroup);
        k7d k7dVar = (k7d) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) k7dVar.a;
        ynb h2 = k7dVar.h(h9Var);
        aua auaVar = (aua) k7dVar.d;
        Menu menu = (Menu) auaVar.get(m77Var);
        if (menu == null) {
            menu = new k87((Context) k7dVar.b, m77Var);
            auaVar.put(m77Var, menu);
        }
        return callback.onPrepareActionMode(h2, menu);
    }

    @Override
    public final void J(long j) {
        ((e) this.b).presentFragment(hw1.ha(j));
        ((wq2) this.c).dismiss();
    }

    public final void K(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        bu5 q = bu5.q(hashSet);
        hashSet.clear();
        zt5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            ad3 ad3Var = (ad3) listIterator.next();
            ad3Var.getClass();
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            ad3Var.l(i, exc);
        }
    }

    public final void L(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable != null && obj.equals(this.b)) {
            this.c = null;
            runnable.run();
        }
    }

    public final void M(ad3 ad3Var) {
        ((HashSet) this.b).add(ad3Var);
        if (((ad3) this.c) != null) {
            return;
        }
        this.c = ad3Var;
        k84 e2 = ad3Var.b.e();
        ad3Var.z = e2;
        yc3 yc3Var = ad3Var.s;
        String str = nkc.a;
        e2.getClass();
        yc3Var.getClass();
        yc3Var.obtainMessage(1, new zc3(dg6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e2)).sendToTarget();
    }

    public final void N(oj2 oj2Var) {
        lj2 lj2Var;
        oj2 oj2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        x27 x27Var = (x27) this.b;
        oj2 oj2Var3 = (oj2) x27Var.c;
        if (fp.w()) {
            if (oj2Var3 == null) {
                if (oj2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = oj2Var3.a;
                if (oj2Var != null && arrayList.size() == oj2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        nj2 e2 = oj2Var3.e(i);
                        nj2 e3 = oj2Var.e(i);
                        if (e2 == null) {
                            if (e3 == null) {
                            }
                        } else if (e3 != null && Objects.equals(e2.a, e3.a) && Objects.equals(e2.b, e3.b) && Objects.equals(e2.c, e3.c) && e2.d.equals(e3.d) && e2.e == e3.e && e2.f == e3.f) {
                        }
                    }
                    return;
                }
            }
        }
        if (((ij2) x27Var.d) != null && oj2Var != null) {
            x27Var.i(oj2Var);
        }
        if (((ij2) x27Var.d) != null && (oj2Var2 = (oj2) x27Var.c) != null) {
            x27Var.j0(oj2Var2);
        }
        if (oj2Var != null && oj2Var.a.size() > 0 && !oj2Var.e(0).a.startsWith("audio/") && (lj2Var = (lj2) x27Var.b) != null) {
            lj2Var.k(null, null);
        }
        ij2 ij2Var = (ij2) x27Var.d;
        if (ij2Var != null && oj2Var != null) {
            ij2Var.d = oj2Var;
            ij2Var.g = 0;
            ij2Var.h = 0;
            ij2Var.p();
        }
        x27Var.c = oj2Var;
    }

    @Override
    public final pd6 O(byte[] bArr) {
        byte[] bArr2;
        x27 x27Var = (x27) this.c;
        if (x27Var != null && (bArr2 = (byte[]) x27Var.b) != null && Arrays.equals(bArr2, bArr)) {
            pd6 pd6Var = (pd6) ((x27) this.c).d;
            pd6Var.getClass();
            return pd6Var;
        }
        pd6 O = ((il0) this.b).O(bArr);
        this.c = new x27(bArr, O);
        return O;
    }

    public final Drawable P(Drawable drawable, boolean z) {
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
                drawableArr[i] = P(drawable2, z2);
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

    public final dac Q(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((m0a[]) this.c)[i2];
                }
                i2++;
            } else {
                hod.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new yq3();
            }
        }
    }

    public final void R(we1 we1Var) {
        String str;
        String M0;
        x27 x27Var = (x27) this.b;
        if (we1Var != null) {
            f5f.e("Must be called from the main thread.");
            ph9 ph9Var = we1Var.j;
            String a = we1Var.a();
            if (!TextUtils.isEmpty(a) && ph9Var != null) {
                ij2 ij2Var = (ij2) x27Var.d;
                if (ij2Var == null || !TextUtils.equals(ij2Var.c.a(), a)) {
                    x27Var.p0(new ij2(we1Var, (tha) this.c, ph9Var));
                    f5f.e("Must be called from the main thread.");
                    CastDevice castDevice = we1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer r0 = PhotoViewer.r0();
                    lj2.h();
                    if (r0.F != null && r0.f0 != null && r0.V0()) {
                        m41 m41Var = new m41(r0.f0, new e83());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = jh6.a0(null, null, 2131752061, str);
                        } else {
                            M0 = jh6.M0(2131752062, null);
                        }
                        m41Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    public final int S(int i) {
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
    public final void Z() {
        wq2 wq2Var = (wq2) this.c;
        wq2Var.r1.d.h3.O(true);
        wq2Var.q1.d.h3.O(true);
    }

    @Override
    public final void a(nga ngaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((we1) ngaVar).a() + " " + i);
        ((x27) this.b).p0(null);
    }

    @Override
    public final void b(nga ngaVar) {
        we1 we1Var = (we1) ngaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + we1Var.a());
        R(we1Var);
    }

    @Override
    public final boolean mo14c(float f2, float f3, int i, View view) {
        switch (this.a) {
            case 23:
                am3 am3Var = (am3) this.c;
                if (view instanceof xh3) {
                    xh3 xh3Var = (xh3) view;
                    if (xh3Var.n2) {
                        am3Var.j5(xh3Var.getDialogId(), view);
                        return true;
                    }
                }
                ol3 ol3Var = am3Var.A0;
                if (ol3Var != null && ol3Var.getVisibility() == 0 && am3Var.A0.n) {
                    return false;
                }
                return am3Var.E4(view, i, f2, ((zl3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                dx3 dx3Var = (dx3) this.c;
                if (dx3Var.getParentActivity() != null && (view instanceof mi5)) {
                    ((ImageView) view.getTag(2131296587)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(dx3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{jh6.M0(2131751557, null)}, new yw3(this, i, (byte) 0));
                        dx3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void close() {
        ((wq2) this.c).j1.C(0);
    }

    @Override
    public final void d(nga ngaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((we1) ngaVar).a() + " " + i);
    }

    @Override
    public final void e(nga ngaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((we1) ngaVar).a());
    }

    @Override
    public final void f(boolean z) {
        s91 s91Var = ((q91) this.c).b;
        s91Var.y.finishFragment();
        v91 v91Var = s91Var.y;
        ((hw1) this.b).l6(v91Var.Q, v91Var.R + 86400, z);
    }

    @Override
    public final void g() {
        switch (this.a) {
            case 23:
                Point point = am.q;
                if (point.x > point.y) {
                    ((am3) this.c).finishPreviewFragment();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final Object mo8get() {
        Context context = (Context) ((u9) this.b).a;
        qz2 qz2Var = (qz2) ((u9) this.c).a;
        context.getClass();
        qz2Var.getClass();
        return rm4.a(psf.d, new tf8(new rz2((byte) 1), (byte) 11), nne.a(qz2Var), new qm4(context, (byte) 0));
    }

    @Override
    public final s58 h(vm5 vm5Var, rm5 rm5Var) {
        ((wcf) this.b).getClass();
        return new w27(new ym5(vm5Var, rm5Var), (List) this.c, false, (byte) 26);
    }

    @Override
    public final void i(nga ngaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((we1) ngaVar).a() + " " + z);
    }

    @Override
    public final void j(nga ngaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((we1) ngaVar).a() + " " + i);
    }

    @Override
    public final void k(nga ngaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((we1) ngaVar).a() + " " + i);
    }

    @Override
    public final s58 l() {
        return new w27(((wcf) this.b).l(), (List) this.c, false, (byte) 26);
    }

    @Override
    public final void m(nga ngaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((we1) ngaVar).a() + " " + str);
    }

    @Override
    public final void n(float f2) {
        switch (this.a) {
            case 23:
                Point point = am.q;
                if (point.x > point.y) {
                    ((am3) this.c).movePreviewFragment(f2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void o(nga ngaVar, String str) {
        we1 we1Var = (we1) ngaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + we1Var.a() + " " + str);
        R(we1Var);
    }

    public final void s(wb3 wb3Var) {
        synchronized (wb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new s40(this, wb3Var, (byte) 0));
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
        int i10 = ((int[][]) this.b)[zr8.F(i)][i2];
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
                        ih6.i("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
            ((int[][]) this.b)[zr8.F(i)][i2] = i13;
            ((int[][]) this.c)[zr8.F(i)][i2] = i14;
            return i13;
        }
        ul4.e(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        return 0;
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        b13 b13Var = (b13) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            qg4 qg4Var = b13Var.g;
            for (File file : qg4.g(((File) qg4Var.c).listFiles(b13.r))) {
                file.delete();
            }
            qg4 qg4Var2 = b13Var.m.b.b;
            k23.b(qg4.g(((File) qg4Var2.e).listFiles()));
            k23.b(qg4.g(((File) qg4Var2.f).listFiles()));
            k23.b(qg4.g(((File) qg4Var2.h).listFiles()));
            b13Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        w83 w83Var = b13Var.b;
        if (booleanValue) {
            w83Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((m23) b13Var.e.b, new ou9(this, (byte) 26));
        }
        xpb.d("An invalid data collection token was used.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    bl0 bl0Var = (bl0) this.c;
                    if (bl0Var == null) {
                        bl0Var = ((x27) this.b).J();
                        this.c = bl0Var;
                    }
                    return bl0Var.toString();
                } catch (bu7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final byte[] u(n74 n74Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(n74Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(n74Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(n74Var.c);
            dataOutputStream.writeLong(n74Var.d);
            dataOutputStream.write(n74Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            xpb.f(e2);
            return null;
        }
    }

    public final void v() {
        i62 i62Var = (i62) this.c;
        if (i62Var.V0 == this.b) {
            i62Var.V0 = null;
            i62Var.U0 = false;
        }
    }

    public final ho7 w(int i, long j, boolean z) {
        ou9 ou9Var = (ou9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray z2 = ou9Var.z(j, 0L);
        if (z2 != null) {
            obj = z2.get(j2);
        }
        ho7 ho7Var = (ho7) obj;
        if (ho7Var == null && z) {
            ho7 ho7Var2 = new ho7();
            ou9Var.G(j, 0L, j2, ho7Var2);
            return ho7Var2;
        }
        return ho7Var;
    }

    public final boolean z(CharSequence charSequence, int i, int i2, a04 a04Var) {
        byte b;
        if (a04Var.c == 0) {
            md3 md3Var = (md3) this.c;
            nl7 b2 = a04Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            md3Var.getClass();
            ThreadLocal threadLocal = md3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = md3Var.a;
            String sb2 = sb.toString();
            int i3 = n28.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            a04Var.c = b;
        }
        if (a04Var.c != 2) {
            return false;
        }
        return true;
    }

    private final void D() {
    }

    private final void E(float f2) {
    }

    public jj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public jj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public jj2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public jj2(byte b, boolean z) {
        this.a = b;
    }

    public jj2(Context context) {
        this.a = (byte) 22;
        this.b = context;
        this.c = null;
    }

    public jj2(qg4 qg4Var) {
        this.a = (byte) 2;
        this.b = qg4Var;
        this.c = f;
    }

    public jj2(m93 m93Var) {
        this.a = (byte) 19;
        w41 w41Var = new w41((byte) 0);
        w41Var.c = new rrf((byte) 17);
        this.c = w41Var;
        this.b = m93Var;
    }

    public jj2(k7d k7dVar, pl2 pl2Var, md3 md3Var) {
        this.a = (byte) 25;
        this.b = k7dVar;
        this.c = md3Var;
    }

    public jj2(Handler handler, w40 w40Var) {
        this.a = (byte) 7;
        if (w40Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = w40Var;
    }

    public jj2(yf3 yf3Var) {
        this.a = (byte) 21;
        this.c = yf3Var;
    }

    public jj2(dx3 dx3Var) {
        this.a = (byte) 24;
        this.c = dx3Var;
        this.b = new Rect();
    }
}
