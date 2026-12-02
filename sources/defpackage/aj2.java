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
public class aj2 implements pfa, e4a, vk0, gj7, uq2, SuccessContinuation, dc9, il5 {
    public static volatile aj2 d;
    public static final int[] e = {16843067, 16843068};
    public static final lhe f = new Object();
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
                ie1 c = ie1.c(a.b);
                k32 k32Var = new k32((byte) 12);
                c.getClass();
                v2f.e("Must be called from the main thread.");
                ofa ofaVar = c.c;
                ofaVar.getClass();
                try {
                    zld zldVar = ofaVar.a;
                    chd chdVar = new chd(k32Var);
                    Parcel R = zldVar.R();
                    trd.d(R, chdVar);
                    zldVar.V(R, 4);
                } catch (RemoteException e2) {
                    ofa.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", zld.class.getSimpleName());
                }
                this.b = new o17((byte) 23);
                ofa b2 = c.b();
                this.c = b2;
                b2.a(this);
                S(b2.c());
                return;
        }
    }

    public static boolean A(defpackage.pz3 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj2.A(pz3, android.text.Editable, int, int, boolean):boolean");
    }

    public static void p(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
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

    public final boolean B(CharSequence charSequence, int i, int i2, tz3 tz3Var) {
        byte b;
        if (tz3Var.c == 0) {
            dd3 dd3Var = (dd3) this.c;
            dk7 b2 = tz3Var.b();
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
            int i3 = f08.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            tz3Var.c = b;
        }
        if (tz3Var.c != 2) {
            return false;
        }
        return true;
    }

    public final boolean C() {
        if (((zi2) ((o17) this.b).d) != null) {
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
        ((e) this.b).presentFragment(bw1.ga(j));
        ((nq2) this.c).dismiss();
    }

    @Override
    public final vb6 F(kx6 kx6Var) {
        Uri uri;
        byte[] bArr;
        o17 o17Var = (o17) this.c;
        if (o17Var != null && (((uri = (Uri) o17Var.c) != null && uri.equals(kx6Var.n)) || ((bArr = (byte[]) o17Var.b) != null && Arrays.equals(bArr, kx6Var.k)))) {
            vb6 vb6Var = (vb6) ((o17) this.c).d;
            vb6Var.getClass();
            return vb6Var;
        }
        vb6 F = ((vk0) this.b).F(kx6Var);
        if (F == null) {
            return null;
        }
        this.c = new o17(kx6Var, F);
        return F;
    }

    public final void G(f9 f9Var) {
        hea heaVar = (hea) this.b;
        ((ActionMode.Callback) heaVar.a).onDestroyActionMode(heaVar.o(f9Var));
        np npVar = (np) this.c;
        if (npVar.F != null) {
            npVar.f.getDecorView().removeCallbacks(npVar.G);
        }
        if (npVar.E != null) {
            bpc bpcVar = npVar.H;
            if (bpcVar != null) {
                bpcVar.b();
            }
            bpc a = knc.a(npVar.E);
            a.a(0.0f);
            npVar.H = a;
            a.d(new dp(this, (byte) 2));
        }
        npVar.y = null;
        ViewGroup viewGroup = npVar.K;
        WeakHashMap weakHashMap = knc.a;
        anc.c(viewGroup);
        npVar.w();
    }

    public final void J(long j, File file) {
        synchronized (((r30) this.c).c) {
            ((r30) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final boolean K(f9 f9Var, d67 d67Var) {
        ViewGroup viewGroup = ((np) this.c).K;
        WeakHashMap weakHashMap = knc.a;
        anc.c(viewGroup);
        hea heaVar = (hea) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) heaVar.a;
        llb o = heaVar.o(f9Var);
        lra lraVar = (lra) heaVar.d;
        Menu menu = (Menu) lraVar.get(d67Var);
        if (menu == null) {
            menu = new b77((Context) heaVar.b, d67Var);
            lraVar.put(d67Var, menu);
        }
        return callback.onPrepareActionMode(o, menu);
    }

    public final void L(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        js5 q = js5.q(hashSet);
        hashSet.clear();
        hs5 listIterator = q.listIterator(0);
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
        String str = hic.a;
        d2.getClass();
        qc3Var.getClass();
        qc3Var.obtainMessage(1, new rc3(je6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d2)).sendToTarget();
    }

    @Override
    public final vb6 O(byte[] bArr) {
        byte[] bArr2;
        o17 o17Var = (o17) this.c;
        if (o17Var != null && (bArr2 = (byte[]) o17Var.b) != null && Arrays.equals(bArr2, bArr)) {
            vb6 vb6Var = (vb6) ((o17) this.c).d;
            vb6Var.getClass();
            return vb6Var;
        }
        vb6 O = ((vk0) this.b).O(bArr);
        this.c = new o17(bArr, O);
        return O;
    }

    public final void P(fj2 fj2Var) {
        cj2 cj2Var;
        fj2 fj2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        o17 o17Var = (o17) this.b;
        fj2 fj2Var3 = (fj2) o17Var.c;
        if (so.w()) {
            if (fj2Var3 == null) {
                if (fj2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = fj2Var3.b;
                if (fj2Var != null && arrayList.size() == fj2Var.b.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ej2 h2 = fj2Var3.h(i);
                        ej2 h3 = fj2Var.h(i);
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
        if (((zi2) o17Var.d) != null && fj2Var != null) {
            o17Var.i(fj2Var);
        }
        if (((zi2) o17Var.d) != null && (fj2Var2 = (fj2) o17Var.c) != null) {
            o17Var.l0(fj2Var2);
        }
        if (fj2Var != null && fj2Var.b.size() > 0 && !fj2Var.h(0).a.startsWith("audio/") && (cj2Var = (cj2) o17Var.b) != null) {
            cj2Var.k(null, null);
        }
        zi2 zi2Var = (zi2) o17Var.d;
        if (zi2Var != null && fj2Var != null) {
            zi2Var.d = fj2Var;
            zi2Var.g = 0;
            zi2Var.h = 0;
            zi2Var.p();
        }
        o17Var.c = fj2Var;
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
                bmd.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new qq3();
            }
        }
    }

    public final void S(me1 me1Var) {
        String str;
        String M0;
        o17 o17Var = (o17) this.b;
        if (me1Var != null) {
            v2f.e("Must be called from the main thread.");
            ff9 ff9Var = me1Var.j;
            String a = me1Var.a();
            if (!TextUtils.isEmpty(a) && ff9Var != null) {
                zi2 zi2Var = (zi2) o17Var.d;
                if (zi2Var == null || !TextUtils.equals(zi2Var.c.a(), a)) {
                    o17Var.r0(new zi2(me1Var, (ofa) this.c, ff9Var));
                    v2f.e("Must be called from the main thread.");
                    CastDevice castDevice = me1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer r0 = PhotoViewer.r0();
                    cj2.h();
                    if (r0.F != null && r0.f0 != null && r0.V0()) {
                        b41 b41Var = new b41(r0.f0, new w73());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = pf6.a0(null, null, 2131752059, str);
                        } else {
                            M0 = pf6.M0(2131752060, null);
                        }
                        b41Var.Q(2131624029, 36, M0).j();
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
        nq2 nq2Var = (nq2) this.c;
        nq2Var.r1.d.g3.O(true);
        nq2Var.q1.d.g3.O(true);
    }

    @Override
    public final void a(iea ieaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((me1) ieaVar).a() + " " + i);
        ((o17) this.b).r0(null);
    }

    @Override
    public final void b(iea ieaVar) {
        me1 me1Var = (me1) ieaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + me1Var.a());
        S(me1Var);
    }

    @Override
    public final void c(iea ieaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((me1) ieaVar).a() + " " + i);
    }

    @Override
    public final void close() {
        ((nq2) this.c).j1.D(0);
    }

    @Override
    public final void d(iea ieaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((me1) ieaVar).a());
    }

    @Override
    public final h38 e(el5 el5Var, al5 al5Var) {
        ((raf) this.b).getClass();
        return new n17(new hl5(el5Var, al5Var), (List) this.c, false, (byte) 27);
    }

    @Override
    public final void f(iea ieaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((me1) ieaVar).a() + " " + z);
    }

    @Override
    public final void g() {
        switch (this.a) {
            case 24:
                Point point = ol.q;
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
    public final CharSequence getContentDescription() {
        return null;
    }

    @Override
    public final boolean mo17h(float f2, float f3, int i, View view) {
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
                vw3 vw3Var = (vw3) this.c;
                if (vw3Var.getParentActivity() != null && (view instanceof vg5)) {
                    ((ImageView) view.getTag(2131296587)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vw3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{pf6.M0(2131751555, null)}, new qw3(this, i, (byte) 0));
                        vw3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void i(boolean z) {
        g91 g91Var = ((e91) this.c).b;
        g91Var.y.finishFragment();
        j91 j91Var = g91Var.y;
        ((bw1) this.b).k6(j91Var.Q, j91Var.R + 86400, z);
    }

    @Override
    public final int i0() {
        return 0;
    }

    @Override
    public final void j(iea ieaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((me1) ieaVar).a() + " " + i);
    }

    @Override
    public final void k(iea ieaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((me1) ieaVar).a() + " " + i);
    }

    @Override
    public final void l(float f2) {
        switch (this.a) {
            case 24:
                Point point = ol.q;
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
    public final void m(iea ieaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((me1) ieaVar).a() + " " + str);
    }

    @Override
    public final void n(boolean z, float f2) {
        ((TextView) this.b).setText("Alpha " + vl0.k1);
        vl0.k1 = f2;
        ((vl0) this.c).h1.L();
    }

    @Override
    public final void o(iea ieaVar, String str) {
        me1 me1Var = (me1) ieaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + me1Var.a() + " " + str);
        S(me1Var);
    }

    @Override
    public final h38 q() {
        return new n17(((raf) this.b).q(), (List) this.c, false, (byte) 27);
    }

    public final void t(ob3 ob3Var) {
        synchronized (ob3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new h40(this, ob3Var, (byte) 0));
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
            zf4 zf4Var = u03Var.g;
            for (File file : zf4.g(((File) zf4Var.c).listFiles(u03.r))) {
                file.delete();
            }
            zf4 zf4Var2 = u03Var.m.b.b;
            c23.b(zf4.g(((File) zf4Var2.e).listFiles()));
            c23.b(zf4.g(((File) zf4Var2.f).listFiles()));
            c23.b(zf4.g(((File) zf4Var2.h).listFiles()));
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
            return ((Task) this.b).onSuccessTask((e23) u03Var.e.b, new ls9(this, (byte) 23));
        }
        knb.g("An invalid data collection token was used.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    pk0 pk0Var = (pk0) this.c;
                    if (pk0Var == null) {
                        pk0Var = ((o17) this.b).J();
                        this.c = pk0Var;
                    }
                    return pk0Var.toString();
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
                        of6.i("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
            knb.h(e2);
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

    public aj2(zf4 zf4Var) {
        this.a = (byte) 2;
        this.b = zf4Var;
        this.c = f;
    }

    public aj2(e93 e93Var) {
        this.a = (byte) 20;
        l41 l41Var = new l41((byte) 0);
        l41Var.c = new mpf((byte) 17);
        this.c = l41Var;
        this.b = e93Var;
    }

    public aj2(hea heaVar, gl2 gl2Var, dd3 dd3Var) {
        this.a = (byte) 26;
        this.b = heaVar;
        this.c = dd3Var;
    }

    public aj2(Handler handler, l40 l40Var) {
        this.a = (byte) 7;
        if (l40Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = l40Var;
    }

    public aj2(pf3 pf3Var) {
        this.a = (byte) 22;
        this.c = pf3Var;
    }

    public aj2(vw3 vw3Var) {
        this.a = (byte) 25;
        this.c = vw3Var;
        this.b = new Rect();
    }
}
