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
import android.widget.TextView;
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
public class bj2 implements pfa, e4a, wk0, gj7, vq2, SuccessContinuation, dc9, jl5 {
    public static volatile bj2 d;
    public static final int[] e = {16843067, 16843068};
    public static final khe f = new Object();
    public static final Object h = new Object();
    public static int n;
    public final byte a;
    public Object b;
    public Object c;

    public bj2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                return;
            case 11:
                this.b = new ls9((byte) 10);
                this.c = new SparseIntArray();
                return;
            case 21:
                this.b = new HashSet();
                return;
            case 27:
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
                this.b = byteArrayOutputStream;
                this.c = new DataOutputStream(byteArrayOutputStream);
                return;
            default:
                je1 c = je1.c(a.b);
                l32 l32Var = new l32((byte) 12);
                c.getClass();
                u2f.e("Must be called from the main thread.");
                ofa ofaVar = c.c;
                ofaVar.getClass();
                try {
                    yld yldVar = ofaVar.a;
                    bhd bhdVar = new bhd(l32Var);
                    Parcel R = yldVar.R();
                    srd.d(R, bhdVar);
                    yldVar.V(R, 4);
                } catch (RemoteException e2) {
                    ofa.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", yld.class.getSimpleName());
                }
                this.b = new p17((byte) 23);
                ofa b2 = c.b();
                this.c = b2;
                b2.a(this);
                S(b2.c());
                return;
        }
    }

    public static boolean A(defpackage.qz3 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj2.A(qz3, android.text.Editable, int, int, boolean):boolean");
    }

    public static void p(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(r83.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    public static boolean r(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bj2.r(int, int, java.lang.CharSequence):boolean");
    }

    public static boolean s(Editable editable, KeyEvent keyEvent, boolean z) {
        ydc[] ydcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (ydcVarArr = (ydc[]) editable.getSpans(selectionStart, selectionEnd, ydc.class)) != null && ydcVarArr.length > 0) {
                for (ydc ydcVar : ydcVarArr) {
                    int spanStart = editable.getSpanStart(ydcVar);
                    int spanEnd = editable.getSpanEnd(ydcVar);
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

    public static bj2 z() {
        bj2 bj2Var;
        bj2 bj2Var2 = d;
        if (bj2Var2 == null) {
            synchronized (bj2.class) {
                bj2Var = d;
                if (bj2Var == null) {
                    bj2Var = new bj2((byte) 0);
                    d = bj2Var;
                }
            }
            return bj2Var;
        }
        return bj2Var2;
    }

    public final boolean B(CharSequence charSequence, int i, int i2, uz3 uz3Var) {
        byte b;
        if (uz3Var.c == 0) {
            ed3 ed3Var = (ed3) this.c;
            dk7 b2 = uz3Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            ed3Var.getClass();
            ThreadLocal threadLocal = ed3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = ed3Var.a;
            String sb2 = sb.toString();
            int i3 = f08.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            uz3Var.c = b;
        }
        if (uz3Var.c != 2) {
            return false;
        }
        return true;
    }

    public final boolean C() {
        if (((aj2) ((p17) this.b).d) != null) {
            return true;
        }
        return false;
    }

    public void D(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        ys9 v = ys9.v(absSeekBar.getContext(), attributeSet, e, i);
        Drawable p = v.p(0);
        if (p != null) {
            if (p instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) p;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable Q = Q(animationDrawable.getFrame(i2), true);
                    Q.setLevel(10000);
                    animationDrawable2.addFrame(Q, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                p = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(p);
        }
        Drawable p2 = v.p(1);
        if (p2 != null) {
            absSeekBar.setProgressDrawable(Q(p2, false));
        }
        v.y();
    }

    @Override
    public final void E(long j) {
        ((e) this.b).presentFragment(cw1.ga(j));
        ((oq2) this.c).dismiss();
    }

    @Override
    public final wb6 F(lx6 lx6Var) {
        Uri uri;
        byte[] bArr;
        p17 p17Var = (p17) this.c;
        if (p17Var != null && (((uri = (Uri) p17Var.c) != null && uri.equals(lx6Var.n)) || ((bArr = (byte[]) p17Var.b) != null && Arrays.equals(bArr, lx6Var.k)))) {
            wb6 wb6Var = (wb6) ((p17) this.c).d;
            wb6Var.getClass();
            return wb6Var;
        }
        wb6 F = ((wk0) this.b).F(lx6Var);
        if (F == null) {
            return null;
        }
        this.c = new p17(lx6Var, F);
        return F;
    }

    public final void G(f9 f9Var) {
        hea heaVar = (hea) this.b;
        ((ActionMode.Callback) heaVar.a).onDestroyActionMode(heaVar.o(f9Var));
        op opVar = (op) this.c;
        if (opVar.F != null) {
            opVar.f.getDecorView().removeCallbacks(opVar.G);
        }
        if (opVar.E != null) {
            bpc bpcVar = opVar.H;
            if (bpcVar != null) {
                bpcVar.b();
            }
            bpc a = knc.a(opVar.E);
            a.a(0.0f);
            opVar.H = a;
            a.d(new ep(this, (byte) 2));
        }
        opVar.y = null;
        ViewGroup viewGroup = opVar.K;
        WeakHashMap weakHashMap = knc.a;
        anc.c(viewGroup);
        opVar.w();
    }

    public final void J(long j, File file) {
        synchronized (((s30) this.c).c) {
            ((s30) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final boolean K(f9 f9Var, e67 e67Var) {
        ViewGroup viewGroup = ((op) this.c).K;
        WeakHashMap weakHashMap = knc.a;
        anc.c(viewGroup);
        hea heaVar = (hea) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) heaVar.a;
        llb o = heaVar.o(f9Var);
        lra lraVar = (lra) heaVar.d;
        Menu menu = (Menu) lraVar.get(e67Var);
        if (menu == null) {
            menu = new c77((Context) heaVar.b, e67Var);
            lraVar.put(e67Var, menu);
        }
        return callback.onPrepareActionMode(o, menu);
    }

    public final void L(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        ks5 q = ks5.q(hashSet);
        hashSet.clear();
        is5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            tc3 tc3Var = (tc3) listIterator.next();
            tc3Var.getClass();
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            tc3Var.l(i, exc);
        }
    }

    public final void M(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable != null && obj.equals(this.b)) {
            this.c = null;
            runnable.run();
        }
    }

    public final void N(tc3 tc3Var) {
        ((HashSet) this.b).add(tc3Var);
        if (((tc3) this.c) != null) {
            return;
        }
        this.c = tc3Var;
        e84 d2 = tc3Var.b.d();
        tc3Var.z = d2;
        rc3 rc3Var = tc3Var.s;
        String str = hic.a;
        d2.getClass();
        rc3Var.getClass();
        rc3Var.obtainMessage(1, new sc3(ke6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d2)).sendToTarget();
    }

    @Override
    public final wb6 O(byte[] bArr) {
        byte[] bArr2;
        p17 p17Var = (p17) this.c;
        if (p17Var != null && (bArr2 = (byte[]) p17Var.b) != null && Arrays.equals(bArr2, bArr)) {
            wb6 wb6Var = (wb6) ((p17) this.c).d;
            wb6Var.getClass();
            return wb6Var;
        }
        wb6 O = ((wk0) this.b).O(bArr);
        this.c = new p17(bArr, O);
        return O;
    }

    public final void P(gj2 gj2Var) {
        dj2 dj2Var;
        gj2 gj2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        p17 p17Var = (p17) this.b;
        gj2 gj2Var3 = (gj2) p17Var.c;
        if (to.w()) {
            if (gj2Var3 == null) {
                if (gj2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = gj2Var3.b;
                if (gj2Var != null && arrayList.size() == gj2Var.b.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        fj2 h2 = gj2Var3.h(i);
                        fj2 h3 = gj2Var.h(i);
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
        if (((aj2) p17Var.d) != null && gj2Var != null) {
            p17Var.i(gj2Var);
        }
        if (((aj2) p17Var.d) != null && (gj2Var2 = (gj2) p17Var.c) != null) {
            p17Var.l0(gj2Var2);
        }
        if (gj2Var != null && gj2Var.b.size() > 0 && !gj2Var.h(0).a.startsWith("audio/") && (dj2Var = (dj2) p17Var.b) != null) {
            dj2Var.k(null, null);
        }
        aj2 aj2Var = (aj2) p17Var.d;
        if (aj2Var != null && gj2Var != null) {
            aj2Var.d = gj2Var;
            aj2Var.g = 0;
            aj2Var.h = 0;
            aj2Var.p();
        }
        p17Var.c = gj2Var;
    }

    public final Drawable Q(Drawable drawable, boolean z) {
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
                drawableArr[i] = Q(drawable2, z2);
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

    public final v7c R(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((iy9[]) this.c)[i2];
                }
                i2++;
            } else {
                amd.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new rq3();
            }
        }
    }

    public final void S(ne1 ne1Var) {
        String str;
        String M0;
        p17 p17Var = (p17) this.b;
        if (ne1Var != null) {
            u2f.e("Must be called from the main thread.");
            ff9 ff9Var = ne1Var.j;
            String a = ne1Var.a();
            if (!TextUtils.isEmpty(a) && ff9Var != null) {
                aj2 aj2Var = (aj2) p17Var.d;
                if (aj2Var == null || !TextUtils.equals(aj2Var.c.a(), a)) {
                    p17Var.r0(new aj2(ne1Var, (ofa) this.c, ff9Var));
                    u2f.e("Must be called from the main thread.");
                    CastDevice castDevice = ne1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer r0 = PhotoViewer.r0();
                    dj2.h();
                    if (r0.F != null && r0.f0 != null && r0.V0()) {
                        c41 c41Var = new c41(r0.f0, new x73());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = qf6.a0(null, null, 2131752059, str);
                        } else {
                            M0 = qf6.M0(2131752060, null);
                        }
                        c41Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    public final int T(int i) {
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
    public final void U() {
        oq2 oq2Var = (oq2) this.c;
        oq2Var.r1.d.g3.O(true);
        oq2Var.q1.d.g3.O(true);
    }

    @Override
    public final void a(iea ieaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((ne1) ieaVar).a() + " " + i);
        ((p17) this.b).r0(null);
    }

    @Override
    public final void b(iea ieaVar) {
        ne1 ne1Var = (ne1) ieaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + ne1Var.a());
        S(ne1Var);
    }

    @Override
    public final void c(iea ieaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((ne1) ieaVar).a() + " " + i);
    }

    @Override
    public final void close() {
        ((oq2) this.c).j1.D(0);
    }

    @Override
    public final void d(iea ieaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((ne1) ieaVar).a());
    }

    @Override
    public final h38 e(fl5 fl5Var, bl5 bl5Var) {
        ((qaf) this.b).getClass();
        return new o17(new il5(fl5Var, bl5Var), (List) this.c, false, (byte) 27);
    }

    @Override
    public final void f(iea ieaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((ne1) ieaVar).a() + " " + z);
    }

    @Override
    public final void g() {
        switch (this.a) {
            case 24:
                Point point = pl.q;
                if (point.x > point.y) {
                    ((sl3) this.c).finishPreviewFragment();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final boolean mo17h(float f2, float f3, int i, View view) {
        switch (this.a) {
            case 24:
                sl3 sl3Var = (sl3) this.c;
                if (view instanceof nh3) {
                    nh3 nh3Var = (nh3) view;
                    if (nh3Var.o2) {
                        sl3Var.i5(nh3Var.getDialogId(), view);
                        return true;
                    }
                }
                gl3 gl3Var = sl3Var.A0;
                if (gl3Var != null && gl3Var.getVisibility() == 0 && sl3Var.A0.n) {
                    return false;
                }
                return sl3Var.D4(view, i, f2, ((rl3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                ww3 ww3Var = (ww3) this.c;
                if (ww3Var.getParentActivity() != null && (view instanceof wg5)) {
                    ((ImageView) view.getTag(2131296587)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ww3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{qf6.M0(2131751555, null)}, new rw3(this, i, (byte) 0));
                        ww3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void i(boolean z) {
        h91 h91Var = ((f91) this.c).b;
        h91Var.y.finishFragment();
        k91 k91Var = h91Var.y;
        ((cw1) this.b).k6(k91Var.Q, k91Var.R + 86400, z);
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j(iea ieaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((ne1) ieaVar).a() + " " + i);
    }

    @Override
    public final void k(iea ieaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((ne1) ieaVar).a() + " " + i);
    }

    @Override
    public final void l(float f2) {
        switch (this.a) {
            case 24:
                Point point = pl.q;
                if (point.x > point.y) {
                    ((sl3) this.c).movePreviewFragment(f2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void m(iea ieaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((ne1) ieaVar).a() + " " + str);
    }

    @Override
    public final void n(boolean z, float f2) {
        ((TextView) this.b).setText("Alpha " + wl0.k1);
        wl0.k1 = f2;
        ((wl0) this.c).h1.L();
    }

    @Override
    public final void o(iea ieaVar, String str) {
        ne1 ne1Var = (ne1) ieaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + ne1Var.a() + " " + str);
        S(ne1Var);
    }

    @Override
    public final h38 q() {
        return new o17(((qaf) this.b).q(), (List) this.c, false, (byte) 27);
    }

    public final void t(pb3 pb3Var) {
        synchronized (pb3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new i40(this, pb3Var, (byte) 0));
        }
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        v03 v03Var = (v03) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            ag4 ag4Var = v03Var.g;
            for (File file : ag4.g(((File) ag4Var.c).listFiles(v03.r))) {
                file.delete();
            }
            ag4 ag4Var2 = v03Var.m.b.b;
            d23.b(ag4.g(((File) ag4Var2.e).listFiles()));
            d23.b(ag4.g(((File) ag4Var2.f).listFiles()));
            d23.b(ag4.g(((File) ag4Var2.h).listFiles()));
            v03Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        p83 p83Var = v03Var.b;
        if (booleanValue) {
            p83Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((f23) v03Var.e.b, new ls9(this, (byte) 23));
        }
        knb.g("An invalid data collection token was used.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    qk0 qk0Var = (qk0) this.c;
                    if (qk0Var == null) {
                        qk0Var = ((p17) this.b).J();
                        this.c = qk0Var;
                    }
                    return qk0Var.toString();
                } catch (or7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final int u(int i, int i2, CharSequence charSequence) {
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
        int i10 = ((int[][]) this.b)[op8.F(i)][i2];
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
            if (r(iArr[i12], i2, charSequence)) {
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
                        pf6.i("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
                    i7 += u(iArr[i12], i11, charSequence);
                }
                if (i7 < i13) {
                    i13 = i7;
                    i14 = i8;
                }
                if (i == iArr[(i12 + 1) % 2]) {
                    if (!z2) {
                        i9 = u(i, i11, charSequence) + 2;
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
        if (r(3, i2, charSequence)) {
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
                i3 += u(3, i17, charSequence);
            }
            if (i3 < i13) {
                i13 = i3;
                i14 = i4;
            }
        }
        if (i13 != Integer.MAX_VALUE) {
            ((int[][]) this.b)[op8.F(i)][i2] = i13;
            ((int[][]) this.c)[op8.F(i)][i2] = i14;
            return i13;
        }
        el4.e(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        return 0;
    }

    public final byte[] v(h74 h74Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(h74Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(h74Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(h74Var.c);
            dataOutputStream.writeLong(h74Var.d);
            dataOutputStream.write(h74Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            knb.h(e2);
            return null;
        }
    }

    public final void w() {
        d62 d62Var = (d62) this.c;
        if (d62Var.V0 == this.b) {
            d62Var.V0 = null;
            d62Var.U0 = false;
        }
    }

    public final wm7 y(int i, long j, boolean z) {
        ls9 ls9Var = (ls9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray q = ls9Var.q(j, 0L);
        if (q != null) {
            obj = q.get(j2);
        }
        wm7 wm7Var = (wm7) obj;
        if (wm7Var == null && z) {
            wm7 wm7Var2 = new wm7();
            ls9Var.H(j, 0L, j2, wm7Var2);
            return wm7Var2;
        }
        return wm7Var;
    }

    private final void H() {
    }

    @Override
    public final void x() {
    }

    private final void I(float f2) {
    }

    public bj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public bj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public bj2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public bj2(byte b, boolean z) {
        this.a = b;
    }

    public bj2(Context context) {
        this.a = (byte) 23;
        this.b = context;
        this.c = null;
    }

    public bj2(ag4 ag4Var) {
        this.a = (byte) 2;
        this.b = ag4Var;
        this.c = f;
    }

    public bj2(f93 f93Var) {
        this.a = (byte) 20;
        m41 m41Var = new m41((byte) 0);
        m41Var.c = new lpf((byte) 17);
        this.c = m41Var;
        this.b = f93Var;
    }

    public bj2(hea heaVar, hl2 hl2Var, ed3 ed3Var) {
        this.a = (byte) 26;
        this.b = heaVar;
        this.c = ed3Var;
    }

    public bj2(Handler handler, m40 m40Var) {
        this.a = (byte) 7;
        if (m40Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = m40Var;
    }

    public bj2(qf3 qf3Var) {
        this.a = (byte) 22;
        this.c = qf3Var;
    }

    public bj2(ww3 ww3Var) {
        this.a = (byte) 25;
        this.c = ww3Var;
        this.b = new Rect();
    }
}
