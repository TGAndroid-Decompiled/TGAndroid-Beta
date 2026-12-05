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
public class aj2 implements wga, m5a, wk0, rj7, vq2, SuccessContinuation, kd9, ql5 {
    public static volatile aj2 d;
    public static final int[] e = {16843067, 16843068};
    public static final aje f = new Object();
    public static final Object h = new Object();
    public static int n;
    public final byte a;
    public Object b;
    public Object c;

    public aj2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                return;
            case 11:
                this.b = new qt9((byte) 10);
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
                k32 k32Var = new k32((byte) 12);
                c.getClass();
                n4f.e("Must be called from the main thread.");
                vga vgaVar = c.c;
                vgaVar.getClass();
                try {
                    ond ondVar = vgaVar.a;
                    qid qidVar = new qid(k32Var);
                    Parcel R = ondVar.R();
                    itd.d(R, qidVar);
                    ondVar.V(R, 4);
                } catch (RemoteException e2) {
                    vga.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", ond.class.getSimpleName());
                }
                this.b = new z17((byte) 23);
                vga b2 = c.b();
                this.c = b2;
                b2.a(this);
                T(b2.c());
                return;
        }
    }

    public static boolean A(defpackage.qz3 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj2.A(qz3, android.text.Editable, int, int, boolean):boolean");
    }

    public static void d(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(q83.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    public static boolean r(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj2.r(int, int, java.lang.CharSequence):boolean");
    }

    public static boolean s(Editable editable, KeyEvent keyEvent, boolean z) {
        nfc[] nfcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (nfcVarArr = (nfc[]) editable.getSpans(selectionStart, selectionEnd, nfc.class)) != null && nfcVarArr.length > 0) {
                for (nfc nfcVar : nfcVarArr) {
                    int spanStart = editable.getSpanStart(nfcVar);
                    int spanEnd = editable.getSpanEnd(nfcVar);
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

    public static aj2 z() {
        aj2 aj2Var;
        aj2 aj2Var2 = d;
        if (aj2Var2 == null) {
            synchronized (aj2.class) {
                aj2Var = d;
                if (aj2Var == null) {
                    aj2Var = new aj2((byte) 0);
                    d = aj2Var;
                }
            }
            return aj2Var;
        }
        return aj2Var2;
    }

    public final boolean B(CharSequence charSequence, int i, int i2, uz3 uz3Var) {
        byte b;
        if (uz3Var.c == 0) {
            dd3 dd3Var = (dd3) this.c;
            ok7 b2 = uz3Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            dd3Var.getClass();
            ThreadLocal threadLocal = dd3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = dd3Var.a;
            String sb2 = sb.toString();
            int i3 = m18.a;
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
        if (((zi2) ((z17) this.b).d) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void D(long j) {
        ((e) this.b).presentFragment(bw1.ga(j));
        ((oq2) this.c).dismiss();
    }

    public void E(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        du9 u = du9.u(absSeekBar.getContext(), attributeSet, e, i);
        Drawable n2 = u.n(0);
        if (n2 != null) {
            if (n2 instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) n2;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable Q = Q(animationDrawable.getFrame(i2), true);
                    Q.setLevel(10000);
                    animationDrawable2.addFrame(Q, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                n2 = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(n2);
        }
        Drawable n3 = u.n(1);
        if (n3 != null) {
            absSeekBar.setProgressDrawable(Q(n3, false));
        }
        u.x();
    }

    public final void F(g9 g9Var) {
        ofa ofaVar = (ofa) this.b;
        ((ActionMode.Callback) ofaVar.a).onDestroyActionMode(ofaVar.r(g9Var));
        op opVar = (op) this.c;
        if (opVar.F != null) {
            opVar.f.getDecorView().removeCallbacks(opVar.G);
        }
        if (opVar.E != null) {
            qqc qqcVar = opVar.H;
            if (qqcVar != null) {
                qqcVar.b();
            }
            qqc a = zoc.a(opVar.E);
            a.a(0.0f);
            opVar.H = a;
            a.d(new ep(this, (byte) 2));
        }
        opVar.y = null;
        ViewGroup viewGroup = opVar.K;
        WeakHashMap weakHashMap = zoc.a;
        poc.c(viewGroup);
        opVar.w();
    }

    @Override
    public final gc6 G(vx6 vx6Var) {
        Uri uri;
        byte[] bArr;
        z17 z17Var = (z17) this.c;
        if (z17Var != null && (((uri = (Uri) z17Var.c) != null && uri.equals(vx6Var.n)) || ((bArr = (byte[]) z17Var.b) != null && Arrays.equals(bArr, vx6Var.k)))) {
            gc6 gc6Var = (gc6) ((z17) this.c).d;
            gc6Var.getClass();
            return gc6Var;
        }
        gc6 G = ((wk0) this.b).G(vx6Var);
        if (G == null) {
            return null;
        }
        this.c = new z17(vx6Var, G);
        return G;
    }

    public final void J(long j, File file) {
        synchronized (((s30) this.c).c) {
            ((s30) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final boolean K(g9 g9Var, o67 o67Var) {
        ViewGroup viewGroup = ((op) this.c).K;
        WeakHashMap weakHashMap = zoc.a;
        poc.c(viewGroup);
        ofa ofaVar = (ofa) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) ofaVar.a;
        ymb r = ofaVar.r(g9Var);
        xsa xsaVar = (xsa) ofaVar.d;
        Menu menu = (Menu) xsaVar.get(o67Var);
        if (menu == null) {
            menu = new m77((Context) ofaVar.b, o67Var);
            xsaVar.put(o67Var, menu);
        }
        return callback.onPrepareActionMode(r, menu);
    }

    public final void L(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        rs5 q = rs5.q(hashSet);
        hashSet.clear();
        ps5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            sc3 sc3Var = (sc3) listIterator.next();
            sc3Var.getClass();
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            sc3Var.l(i, exc);
        }
    }

    public final void M(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable != null && obj.equals(this.b)) {
            this.c = null;
            runnable.run();
        }
    }

    public final void N(sc3 sc3Var) {
        ((HashSet) this.b).add(sc3Var);
        if (((sc3) this.c) != null) {
            return;
        }
        this.c = sc3Var;
        d84 d2 = sc3Var.b.d();
        sc3Var.z = d2;
        qc3 qc3Var = sc3Var.s;
        String str = wjc.a;
        d2.getClass();
        qc3Var.getClass();
        qc3Var.obtainMessage(1, new rc3(ue6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d2)).sendToTarget();
    }

    @Override
    public final gc6 O(byte[] bArr) {
        byte[] bArr2;
        z17 z17Var = (z17) this.c;
        if (z17Var != null && (bArr2 = (byte[]) z17Var.b) != null && Arrays.equals(bArr2, bArr)) {
            gc6 gc6Var = (gc6) ((z17) this.c).d;
            gc6Var.getClass();
            return gc6Var;
        }
        gc6 O = ((wk0) this.b).O(bArr);
        this.c = new z17(bArr, O);
        return O;
    }

    public final void P(fj2 fj2Var) {
        cj2 cj2Var;
        fj2 fj2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        z17 z17Var = (z17) this.b;
        fj2 fj2Var3 = (fj2) z17Var.c;
        if (to.w()) {
            if (fj2Var3 == null) {
                if (fj2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = fj2Var3.a;
                if (fj2Var != null && arrayList.size() == fj2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ej2 b = fj2Var3.b(i);
                        ej2 b2 = fj2Var.b(i);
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
        if (((zi2) z17Var.d) != null && fj2Var != null) {
            z17Var.i(fj2Var);
        }
        if (((zi2) z17Var.d) != null && (fj2Var2 = (fj2) z17Var.c) != null) {
            z17Var.l0(fj2Var2);
        }
        if (fj2Var != null && fj2Var.a.size() > 0 && !fj2Var.b(0).a.startsWith("audio/") && (cj2Var = (cj2) z17Var.b) != null) {
            cj2Var.k(null, null);
        }
        zi2 zi2Var = (zi2) z17Var.d;
        if (zi2Var != null && fj2Var != null) {
            zi2Var.d = fj2Var;
            zi2Var.g = 0;
            zi2Var.h = 0;
            zi2Var.p();
        }
        z17Var.c = fj2Var;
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

    public final j9c R(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((pz9[]) this.c)[i2];
                }
                i2++;
            } else {
                qnd.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new rq3();
            }
        }
    }

    @Override
    public final void S() {
        oq2 oq2Var = (oq2) this.c;
        oq2Var.r1.d.g3.O(true);
        oq2Var.q1.d.g3.O(true);
    }

    public final void T(ne1 ne1Var) {
        String str;
        String M0;
        z17 z17Var = (z17) this.b;
        if (ne1Var != null) {
            n4f.e("Must be called from the main thread.");
            kg9 kg9Var = ne1Var.j;
            String a = ne1Var.a();
            if (!TextUtils.isEmpty(a) && kg9Var != null) {
                zi2 zi2Var = (zi2) z17Var.d;
                if (zi2Var == null || !TextUtils.equals(zi2Var.c.a(), a)) {
                    z17Var.r0(new zi2(ne1Var, (vga) this.c, kg9Var));
                    n4f.e("Must be called from the main thread.");
                    CastDevice castDevice = ne1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer r0 = PhotoViewer.r0();
                    cj2.h();
                    if (r0.F != null && r0.f0 != null && r0.V0()) {
                        c41 c41Var = new c41(r0.f0, new w73());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = ag6.a0(null, null, 2131752059, str);
                        } else {
                            M0 = ag6.M0(2131752060, null);
                        }
                        c41Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    public final int U(int i) {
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
    public final void a(pfa pfaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((ne1) pfaVar).a() + " " + i);
        ((z17) this.b).r0(null);
    }

    @Override
    public final void b(pfa pfaVar) {
        ne1 ne1Var = (ne1) pfaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + ne1Var.a());
        T(ne1Var);
    }

    @Override
    public final void c(pfa pfaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((ne1) pfaVar).a() + " " + i);
    }

    @Override
    public final void close() {
        ((oq2) this.c).j1.D(0);
    }

    @Override
    public final void e(pfa pfaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((ne1) pfaVar).a());
    }

    @Override
    public final boolean mo11f(float f2, float f3, int i, View view) {
        switch (this.a) {
            case 24:
                rl3 rl3Var = (rl3) this.c;
                if (view instanceof mh3) {
                    mh3 mh3Var = (mh3) view;
                    if (mh3Var.o2) {
                        rl3Var.i5(mh3Var.getDialogId(), view);
                        return true;
                    }
                }
                fl3 fl3Var = rl3Var.A0;
                if (fl3Var != null && fl3Var.getVisibility() == 0 && rl3Var.A0.n) {
                    return false;
                }
                return rl3Var.D4(view, i, f2, ((ql3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                xw3 xw3Var = (xw3) this.c;
                if (xw3Var.getParentActivity() != null && (view instanceof dh5)) {
                    ((ImageView) view.getTag(2131296587)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(xw3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{ag6.M0(2131751555, null)}, new sw3(this, i, (byte) 0));
                        xw3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void g(boolean z) {
        h91 h91Var = ((f91) this.c).b;
        h91Var.y.finishFragment();
        k91 k91Var = h91Var.y;
        ((bw1) this.b).k6(k91Var.Q, k91Var.R + 86400, z);
    }

    @Override
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final void h(pfa pfaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((ne1) pfaVar).a() + " " + z);
    }

    @Override
    public final p48 i(ml5 ml5Var, il5 il5Var) {
        ((fcf) this.b).getClass();
        return new y17(new pl5(ml5Var, il5Var), (List) this.c, false, (byte) 27);
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j(pfa pfaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((ne1) pfaVar).a() + " " + i);
    }

    @Override
    public final void k() {
        switch (this.a) {
            case 24:
                Point point = pl.q;
                if (point.x > point.y) {
                    ((rl3) this.c).finishPreviewFragment();
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void l(float f2) {
        switch (this.a) {
            case 24:
                Point point = pl.q;
                if (point.x > point.y) {
                    ((rl3) this.c).movePreviewFragment(f2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override
    public final void m(pfa pfaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((ne1) pfaVar).a() + " " + i);
    }

    @Override
    public final void n(boolean z, float f2) {
        ((TextView) this.b).setText("Alpha " + wl0.k1);
        wl0.k1 = f2;
        ((wl0) this.c).h1.L();
    }

    @Override
    public final void o(pfa pfaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((ne1) pfaVar).a() + " " + str);
    }

    @Override
    public final void p(pfa pfaVar, String str) {
        ne1 ne1Var = (ne1) pfaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + ne1Var.a() + " " + str);
        T(ne1Var);
    }

    @Override
    public final p48 q() {
        return new y17(((fcf) this.b).q(), (List) this.c, false, (byte) 27);
    }

    public final void t(ob3 ob3Var) {
        synchronized (ob3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new i40(this, ob3Var, (byte) 0));
        }
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        u03 u03Var = (u03) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            jg4 jg4Var = u03Var.g;
            for (File file : jg4.g(((File) jg4Var.c).listFiles(u03.r))) {
                file.delete();
            }
            jg4 jg4Var2 = u03Var.m.b.b;
            c23.b(jg4.g(((File) jg4Var2.e).listFiles()));
            c23.b(jg4.g(((File) jg4Var2.f).listFiles()));
            c23.b(jg4.g(((File) jg4Var2.h).listFiles()));
            u03Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        o83 o83Var = u03Var.b;
        if (booleanValue) {
            o83Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((e23) u03Var.e.b, new qt9(this, (byte) 23));
        }
        xob.c("An invalid data collection token was used.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    qk0 qk0Var = (qk0) this.c;
                    if (qk0Var == null) {
                        qk0Var = ((z17) this.b).J();
                        this.c = qk0Var;
                    }
                    return qk0Var.toString();
                } catch (bt7 unused) {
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
        int i10 = ((int[][]) this.b)[xq8.F(i)][i2];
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
                        zf6.i("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
            ((int[][]) this.b)[xq8.F(i)][i2] = i13;
            ((int[][]) this.c)[xq8.F(i)][i2] = i14;
            return i13;
        }
        ol4.e(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        return 0;
    }

    public final byte[] v(g74 g74Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(g74Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(g74Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(g74Var.c);
            dataOutputStream.writeLong(g74Var.d);
            dataOutputStream.write(g74Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            xob.d(e2);
            return null;
        }
    }

    public final void w() {
        c62 c62Var = (c62) this.c;
        if (c62Var.V0 == this.b) {
            c62Var.V0 = null;
            c62Var.U0 = false;
        }
    }

    public final hn7 y(int i, long j, boolean z) {
        qt9 qt9Var = (qt9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray p = qt9Var.p(j, 0L);
        if (p != null) {
            obj = p.get(j2);
        }
        hn7 hn7Var = (hn7) obj;
        if (hn7Var == null && z) {
            hn7 hn7Var2 = new hn7();
            qt9Var.C(j, 0L, j2, hn7Var2);
            return hn7Var2;
        }
        return hn7Var;
    }

    private final void H() {
    }

    @Override
    public final void x() {
    }

    private final void I(float f2) {
    }

    public aj2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public aj2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public aj2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public aj2(byte b, boolean z) {
        this.a = b;
    }

    public aj2(Context context) {
        this.a = (byte) 23;
        this.b = context;
        this.c = null;
    }

    public aj2(jg4 jg4Var) {
        this.a = (byte) 2;
        this.b = jg4Var;
        this.c = f;
    }

    public aj2(e93 e93Var) {
        this.a = (byte) 20;
        m41 m41Var = new m41((byte) 0);
        m41Var.c = new arf((byte) 17);
        this.c = m41Var;
        this.b = e93Var;
    }

    public aj2(ofa ofaVar, gl2 gl2Var, dd3 dd3Var) {
        this.a = (byte) 26;
        this.b = ofaVar;
        this.c = dd3Var;
    }

    public aj2(Handler handler, m40 m40Var) {
        this.a = (byte) 7;
        if (m40Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = m40Var;
    }

    public aj2(pf3 pf3Var) {
        this.a = (byte) 22;
        this.c = pf3Var;
    }

    public aj2(xw3 xw3Var) {
        this.a = (byte) 25;
        this.c = xw3Var;
        this.b = new Rect();
    }
}
