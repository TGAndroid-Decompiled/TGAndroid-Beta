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
public class ni2 implements zea, n3a, ik0, ni7, hq2, SuccessContinuation, kb9, ok5 {
    public static volatile ni2 d;
    public static final int[] e = {16843067, 16843068};
    public static final mge f = new Object();
    public static final Object h = new Object();
    public static int n;
    public final byte a;
    public Object b;
    public Object c;

    public ni2(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                return;
            case 11:
                this.b = new tr9((byte) 10);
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
                wd1 c = wd1.c(a.b);
                x22 x22Var = new x22((byte) 12);
                c.getClass();
                w1f.e("Must be called from the main thread.");
                yea yeaVar = c.c;
                yeaVar.getClass();
                try {
                    ykd ykdVar = yeaVar.a;
                    cgd cgdVar = new cgd(x22Var);
                    Parcel R = ykdVar.R();
                    sqd.d(R, cgdVar);
                    ykdVar.V(R, 4);
                } catch (RemoteException e2) {
                    yea.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", ykd.class.getSimpleName());
                }
                this.b = new v07((byte) 23);
                yea b2 = c.b();
                this.c = b2;
                b2.a(this);
                T(b2.c());
                return;
        }
    }

    public static void b(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(x73.a[i]);
        if (i2 != 0) {
            iArr2[0] = iArr2[0] + 1;
        }
        iArr[0] = (i * iArr2[0]) + iArr[0];
    }

    public static boolean d(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni2.d(int, int, java.lang.CharSequence):boolean");
    }

    public static boolean j(Editable editable, KeyEvent keyEvent, boolean z) {
        bdc[] bdcVarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (bdcVarArr = (bdc[]) editable.getSpans(selectionStart, selectionEnd, bdc.class)) != null && bdcVarArr.length > 0) {
                for (bdc bdcVar : bdcVarArr) {
                    int spanStart = editable.getSpanStart(bdcVar);
                    int spanEnd = editable.getSpanEnd(bdcVar);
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

    public static ni2 u() {
        ni2 ni2Var;
        ni2 ni2Var2 = d;
        if (ni2Var2 == null) {
            synchronized (ni2.class) {
                ni2Var = d;
                if (ni2Var == null) {
                    ni2Var = new ni2((byte) 0);
                    d = ni2Var;
                }
            }
            return ni2Var;
        }
        return ni2Var2;
    }

    public static boolean v(defpackage.vy3 r7, android.text.Editable r8, int r9, int r10, boolean r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ni2.v(vy3, android.text.Editable, int, int, boolean):boolean");
    }

    public final void A(f9 f9Var) {
        rda rdaVar = (rda) this.b;
        ((ActionMode.Callback) rdaVar.a).onDestroyActionMode(rdaVar.o(f9Var));
        ap apVar = (ap) this.c;
        if (apVar.F != null) {
            apVar.f.getDecorView().removeCallbacks(apVar.G);
        }
        if (apVar.E != null) {
            coc cocVar = apVar.H;
            if (cocVar != null) {
                cocVar.b();
            }
            coc a = lmc.a(apVar.E);
            a.a(0.0f);
            apVar.H = a;
            a.d(new qo(this, (byte) 2));
        }
        apVar.y = null;
        ViewGroup viewGroup = apVar.K;
        WeakHashMap weakHashMap = lmc.a;
        bmc.c(viewGroup);
        apVar.w();
    }

    @Override
    public final void C(sda sdaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((ae1) sdaVar).a());
    }

    @Override
    public final void E(sda sdaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((ae1) sdaVar).a() + " " + z);
    }

    @Override
    public final void F(sda sdaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((ae1) sdaVar).a() + " " + i);
    }

    @Override
    public final bb6 G(rw6 rw6Var) {
        Uri uri;
        byte[] bArr;
        v07 v07Var = (v07) this.c;
        if (v07Var != null && (((uri = (Uri) v07Var.c) != null && uri.equals(rw6Var.n)) || ((bArr = (byte[]) v07Var.b) != null && Arrays.equals(bArr, rw6Var.k)))) {
            bb6 bb6Var = (bb6) ((v07) this.c).d;
            bb6Var.getClass();
            return bb6Var;
        }
        bb6 G = ((ik0) this.b).G(rw6Var);
        if (G == null) {
            return null;
        }
        this.c = new v07(rw6Var, G);
        return G;
    }

    public final void H(long j, File file) {
        synchronized (((e30) this.c).c) {
            ((e30) this.c).d.put(Long.valueOf(j), file);
        }
    }

    public final boolean I(f9 f9Var, k57 k57Var) {
        ViewGroup viewGroup = ((ap) this.c).K;
        WeakHashMap weakHashMap = lmc.a;
        bmc.c(viewGroup);
        rda rdaVar = (rda) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) rdaVar.a;
        rkb o = rdaVar.o(f9Var);
        uqa uqaVar = (uqa) rdaVar.d;
        Menu menu = (Menu) uqaVar.get(k57Var);
        if (menu == null) {
            menu = new i67((Context) rdaVar.b, k57Var);
            uqaVar.put(k57Var, menu);
        }
        return callback.onPrepareActionMode(o, menu);
    }

    public final void J(Exception exc, boolean z) {
        int i;
        this.c = null;
        HashSet hashSet = (HashSet) this.b;
        pr5 q = pr5.q(hashSet);
        hashSet.clear();
        nr5 listIterator = q.listIterator(0);
        while (listIterator.hasNext()) {
            zb3 zb3Var = (zb3) listIterator.next();
            zb3Var.getClass();
            if (z) {
                i = 1;
            } else {
                i = 3;
            }
            zb3Var.l(i, exc);
        }
    }

    public final void K(Object obj) {
        Runnable runnable = (Runnable) this.c;
        if (runnable != null && obj.equals(this.b)) {
            this.c = null;
            runnable.run();
        }
    }

    @Override
    public final void L(sda sdaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((ae1) sdaVar).a() + " " + i);
    }

    public final void M(zb3 zb3Var) {
        ((HashSet) this.b).add(zb3Var);
        if (((zb3) this.c) != null) {
            return;
        }
        this.c = zb3Var;
        j74 d2 = zb3Var.b.d();
        zb3Var.z = d2;
        xb3 xb3Var = zb3Var.s;
        String str = jhc.a;
        d2.getClass();
        xb3Var.getClass();
        xb3Var.obtainMessage(1, new yb3(pd6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d2)).sendToTarget();
    }

    public final void N(si2 si2Var) {
        pi2 pi2Var;
        si2 si2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        v07 v07Var = (v07) this.b;
        si2 si2Var3 = (si2) v07Var.c;
        if (fo.w()) {
            if (si2Var3 == null) {
                if (si2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = si2Var3.a;
                if (si2Var != null && arrayList.size() == si2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        ri2 b = si2Var3.b(i);
                        ri2 b2 = si2Var.b(i);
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
        if (((mi2) v07Var.d) != null && si2Var != null) {
            v07Var.m(si2Var);
        }
        if (((mi2) v07Var.d) != null && (si2Var2 = (si2) v07Var.c) != null) {
            v07Var.k0(si2Var2);
        }
        if (si2Var != null && si2Var.a.size() > 0 && !si2Var.b(0).a.startsWith("audio/") && (pi2Var = (pi2) v07Var.b) != null) {
            pi2Var.k(null, null);
        }
        mi2 mi2Var = (mi2) v07Var.d;
        if (mi2Var != null && si2Var != null) {
            mi2Var.d = si2Var;
            mi2Var.g = 0;
            mi2Var.h = 0;
            mi2Var.p();
        }
        v07Var.c = si2Var;
    }

    @Override
    public final bb6 O(byte[] bArr) {
        byte[] bArr2;
        v07 v07Var = (v07) this.c;
        if (v07Var != null && (bArr2 = (byte[]) v07Var.b) != null && Arrays.equals(bArr2, bArr)) {
            bb6 bb6Var = (bb6) ((v07) this.c).d;
            bb6Var.getClass();
            return bb6Var;
        }
        bb6 O = ((ik0) this.b).O(bArr);
        this.c = new v07(bArr, O);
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

    @Override
    public final void Q(sda sdaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((ae1) sdaVar).a() + " " + str);
    }

    public final a7c R(int i) {
        int i2 = 0;
        while (true) {
            int[] iArr = (int[]) this.b;
            if (i2 < iArr.length) {
                if (i == iArr[i2]) {
                    return ((rx9[]) this.c)[i2];
                }
                i2++;
            } else {
                ald.c("BaseMediaChunkOutput", "Unmatched track of type: " + i);
                return new wp3();
            }
        }
    }

    @Override
    public final void S(sda sdaVar, String str) {
        ae1 ae1Var = (ae1) sdaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + ae1Var.a() + " " + str);
        T(ae1Var);
    }

    public final void T(ae1 ae1Var) {
        String str;
        String M0;
        v07 v07Var = (v07) this.b;
        if (ae1Var != null) {
            w1f.e("Must be called from the main thread.");
            oe9 oe9Var = ae1Var.j;
            String a = ae1Var.a();
            if (!TextUtils.isEmpty(a) && oe9Var != null) {
                mi2 mi2Var = (mi2) v07Var.d;
                if (mi2Var == null || !TextUtils.equals(mi2Var.c.a(), a)) {
                    v07Var.r0(new mi2(ae1Var, (yea) this.c, oe9Var));
                    w1f.e("Must be called from the main thread.");
                    CastDevice castDevice = ae1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer r0 = PhotoViewer.r0();
                    pi2.h();
                    if (r0.F != null && r0.f0 != null && r0.V0()) {
                        p31 p31Var = new p31(r0.f0, new d73());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = ve6.a0(null, null, 2131752059, str);
                        } else {
                            M0 = ve6.M0(2131752060, null);
                        }
                        p31Var.Q(2131624029, 36, M0).j();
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
    public final q28 a(kk5 kk5Var, gk5 gk5Var) {
        ((q9f) this.b).getClass();
        return new u07(new nk5(kk5Var, gk5Var), (List) this.c, false, (byte) 27);
    }

    @Override
    public final void c(long j) {
        ((e) this.b).presentFragment(ov1.fa(j));
        ((aq2) this.c).dismiss();
    }

    @Override
    public final void close() {
        ((aq2) this.c).j1.E(0);
    }

    @Override
    public final void e() {
        aq2 aq2Var = (aq2) this.c;
        aq2Var.r1.d.g3.O(true);
        aq2Var.q1.d.g3.O(true);
    }

    @Override
    public final q28 f() {
        return new u07(((q9f) this.b).f(), (List) this.c, false, (byte) 27);
    }

    @Override
    public final void g() {
        switch (this.a) {
            case 24:
                Point point = gl.q;
                if (point.x > point.y) {
                    ((yk3) this.c).finishPreviewFragment();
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
    public final boolean mo23h(float f2, float f3, int i, View view) {
        switch (this.a) {
            case 24:
                yk3 yk3Var = (yk3) this.c;
                if (view instanceof tg3) {
                    tg3 tg3Var = (tg3) view;
                    if (tg3Var.o2) {
                        yk3Var.h5(tg3Var.getDialogId(), view);
                        return true;
                    }
                }
                mk3 mk3Var = yk3Var.A0;
                if (mk3Var != null && mk3Var.getVisibility() == 0 && yk3Var.A0.n) {
                    return false;
                }
                return yk3Var.C4(view, i, f2, ((xk3) this.b).d);
            default:
                Rect rect = (Rect) this.b;
                cw3 cw3Var = (cw3) this.c;
                if (cw3Var.getParentActivity() != null && (view instanceof bg5)) {
                    ((ImageView) view.getTag(2131296587)).getHitRect(rect);
                    if (!rect.contains((int) f2, (int) f3)) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(cw3Var.getParentActivity());
                        alertDialog$Builder.e(new CharSequence[]{ve6.M0(2131751555, null)}, new xv3(this, i, (byte) 0));
                        cw3Var.showDialog(alertDialog$Builder.a);
                        return true;
                    }
                }
                return false;
        }
    }

    @Override
    public final void i(boolean z) {
        u81 u81Var = ((s81) this.c).b;
        u81Var.y.finishFragment();
        x81 x81Var = u81Var.y;
        ((ov1) this.b).j6(x81Var.Q, x81Var.R + 86400, z);
    }

    @Override
    public final int j0() {
        return 0;
    }

    public final void k(va3 va3Var) {
        synchronized (va3Var) {
        }
        Handler handler = (Handler) this.b;
        if (handler != null) {
            handler.post(new u30(this, va3Var, (byte) 0));
        }
    }

    @Override
    public final void l(float f2) {
        switch (this.a) {
            case 24:
                Point point = gl.q;
                if (point.x > point.y) {
                    ((yk3) this.c).movePreviewFragment(f2);
                    return;
                }
                return;
            default:
                return;
        }
    }

    public final int m(int i, int i2, CharSequence charSequence) {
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
        int i10 = ((int[][]) this.b)[yo8.F(i)][i2];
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
            if (d(iArr[i12], i2, charSequence)) {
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
                        ue6.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
                    i7 += m(iArr[i12], i11, charSequence);
                }
                if (i7 < i13) {
                    i13 = i7;
                    i14 = i8;
                }
                if (i == iArr[(i12 + 1) % 2]) {
                    if (!z2) {
                        i9 = m(i, i11, charSequence) + 2;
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
        if (d(3, i2, charSequence)) {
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
                i3 += m(3, i17, charSequence);
            }
            if (i3 < i13) {
                i13 = i3;
                i14 = i4;
            }
        }
        if (i13 != Integer.MAX_VALUE) {
            ((int[][]) this.b)[yo8.F(i)][i2] = i13;
            ((int[][]) this.c)[yo8.F(i)][i2] = i14;
            return i13;
        }
        kk4.e(charSequence.charAt(i2), "Bad character in input: ASCII value=");
        return 0;
    }

    @Override
    public final void n(boolean z, float f2) {
        ((TextView) this.b).setText("Alpha " + jl0.k1);
        jl0.k1 = f2;
        ((jl0) this.c).h1.K();
    }

    @Override
    public final void o(sda sdaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((ae1) sdaVar).a() + " " + i);
        ((v07) this.b).r0(null);
    }

    public final byte[] p(m64 m64Var) {
        DataOutputStream dataOutputStream = (DataOutputStream) this.c;
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) this.b;
        byteArrayOutputStream.reset();
        try {
            dataOutputStream.writeBytes(m64Var.a);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeBytes(m64Var.b);
            dataOutputStream.writeByte(0);
            dataOutputStream.writeLong(m64Var.c);
            dataOutputStream.writeLong(m64Var.d);
            dataOutputStream.write(m64Var.e);
            dataOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            qmb.h(e2);
            return null;
        }
    }

    @Override
    public final void q(sda sdaVar) {
        ae1 ae1Var = (ae1) sdaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + ae1Var.a());
        T(ae1Var);
    }

    @Override
    public final void r(sda sdaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((ae1) sdaVar).a() + " " + i);
    }

    public final void s() {
        p52 p52Var = (p52) this.c;
        if (p52Var.V0 == this.b) {
            p52Var.V0 = null;
            p52Var.U0 = false;
        }
    }

    public final gm7 t(int i, long j, boolean z) {
        tr9 tr9Var = (tr9) this.b;
        if (i > 0) {
            i = ((SparseIntArray) this.c).get(i, 0);
        }
        Object obj = null;
        if (i == 0) {
            return null;
        }
        long j2 = i;
        LongSparseArray u = tr9Var.u(j, 0L);
        if (u != null) {
            obj = u.get(j2);
        }
        gm7 gm7Var = (gm7) obj;
        if (gm7Var == null && z) {
            gm7 gm7Var2 = new gm7();
            tr9Var.C(j, 0L, j2, gm7Var2);
            return gm7Var2;
        }
        return gm7Var;
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        b03 b03Var = (b03) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            ef4 ef4Var = b03Var.g;
            for (File file : ef4.g(((File) ef4Var.c).listFiles(b03.r))) {
                file.delete();
            }
            ef4 ef4Var2 = b03Var.m.b.b;
            j13.b(ef4.g(((File) ef4Var2.e).listFiles()));
            j13.b(ef4.g(((File) ef4Var2.f).listFiles()));
            j13.b(ef4.g(((File) ef4Var2.h).listFiles()));
            b03Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        v73 v73Var = b03Var.b;
        if (booleanValue) {
            v73Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((l13) b03Var.e.b, new tr9(this, (byte) 24));
        }
        qmb.g("An invalid data collection token was used.");
        return null;
    }

    public final String toString() {
        switch (this.a) {
            case 9:
                try {
                    ck0 ck0Var = (ck0) this.c;
                    if (ck0Var == null) {
                        ck0Var = ((v07) this.b).J();
                        this.c = ck0Var;
                    }
                    return ck0Var.toString();
                } catch (xq7 unused) {
                    return "";
                }
            default:
                return super.toString();
        }
    }

    public final boolean w(CharSequence charSequence, int i, int i2, zy3 zy3Var) {
        byte b;
        if (zy3Var.c == 0) {
            kc3 kc3Var = (kc3) this.c;
            jj7 b2 = zy3Var.b();
            int a = b2.a(8);
            if (a != 0) {
                b2.b.getShort(a + b2.a);
            }
            kc3Var.getClass();
            ThreadLocal threadLocal = kc3.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = kc3Var.a;
            String sb2 = sb.toString();
            int i3 = oz7.a;
            if (textPaint.hasGlyph(sb2)) {
                b = 2;
            } else {
                b = 1;
            }
            zy3Var.c = b;
        }
        if (zy3Var.c != 2) {
            return false;
        }
        return true;
    }

    public final boolean y() {
        if (((mi2) ((v07) this.b).d) != null) {
            return true;
        }
        return false;
    }

    public void z(AttributeSet attributeSet, int i) {
        AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
        gs9 s = gs9.s(absSeekBar.getContext(), attributeSet, e, i);
        Drawable l = s.l(0);
        if (l != null) {
            if (l instanceof AnimationDrawable) {
                AnimationDrawable animationDrawable = (AnimationDrawable) l;
                int numberOfFrames = animationDrawable.getNumberOfFrames();
                AnimationDrawable animationDrawable2 = new AnimationDrawable();
                animationDrawable2.setOneShot(animationDrawable.isOneShot());
                for (int i2 = 0; i2 < numberOfFrames; i2++) {
                    Drawable P = P(animationDrawable.getFrame(i2), true);
                    P.setLevel(10000);
                    animationDrawable2.addFrame(P, animationDrawable.getDuration(i2));
                }
                animationDrawable2.setLevel(10000);
                l = animationDrawable2;
            }
            absSeekBar.setIndeterminateDrawable(l);
        }
        Drawable l2 = s.l(1);
        if (l2 != null) {
            absSeekBar.setProgressDrawable(P(l2, false));
        }
        s.x();
    }

    private final void B() {
    }

    @Override
    public final void x() {
    }

    private final void D(float f2) {
    }

    public ni2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public ni2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public ni2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public ni2(byte b, boolean z) {
        this.a = b;
    }

    public ni2(Context context) {
        this.a = (byte) 23;
        this.b = context;
        this.c = null;
    }

    public ni2(ef4 ef4Var) {
        this.a = (byte) 2;
        this.b = ef4Var;
        this.c = f;
    }

    public ni2(l83 l83Var) {
        this.a = (byte) 20;
        z31 z31Var = new z31((byte) 0);
        z31Var.c = new lof((byte) 17);
        this.c = z31Var;
        this.b = l83Var;
    }

    public ni2(rda rdaVar, tk2 tk2Var, kc3 kc3Var) {
        this.a = (byte) 26;
        this.b = rdaVar;
        this.c = kc3Var;
    }

    public ni2(Handler handler, y30 y30Var) {
        this.a = (byte) 7;
        if (y30Var != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.b = handler;
        this.c = y30Var;
    }

    public ni2(we3 we3Var) {
        this.a = (byte) 22;
        this.c = we3Var;
    }

    public ni2(cw3 cw3Var) {
        this.a = (byte) 25;
        this.c = cw3Var;
        this.b = new Rect();
    }
}
