package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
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
import android.os.Bundle;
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
import android.widget.TextView;
import android.widget.Toast;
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
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.PhotoViewer;
public class uh2 implements uda, ab5, eb5, ol0, ni7, xc2, mm9, w80, ResultCallback, mp2, SuccessContinuation, m25, t81, li4 {
    public static volatile uh2 d;
    public static final int[] e = {16843067, 16843068};
    public static final wii f = new wii((byte) 22);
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
            case 7:
                this.b = ByteBuffer.allocateDirect(500);
                return;
            case 27:
                this.b = EGL14.EGL_NO_CONTEXT;
                this.c = new ArrayList();
                return;
            default:
                ke1 c = ke1.c(a.b);
                zw1 zw1Var = new zw1((byte) 15);
                c.getClass();
                z6i.e("Must be called from the main thread.");
                tda tdaVar = c.c;
                tdaVar.getClass();
                try {
                    fog fogVar = tdaVar.a;
                    mjg mjgVar = new mjg(zw1Var);
                    Parcel R = fogVar.R();
                    ytg.d(R, mjgVar);
                    fogVar.V(R, 4);
                } catch (RemoteException e2) {
                    tda.c.a(e2, "Unable to call %s on %s.", "addCastStateListener", fog.class.getSimpleName());
                }
                this.b = new oh2((byte) 1, false);
                tda b2 = c.b();
                this.c = b2;
                b2.a(this);
                v0(b2.c());
                return;
        }
    }

    public static boolean U(int r7, int r8, java.lang.CharSequence r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh2.U(int, int, java.lang.CharSequence):boolean");
    }

    public static uh2 a0() {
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

    public static void e(ArrayList arrayList, int i, int[] iArr, int[] iArr2, int i2) {
        arrayList.add(x93.a[i]);
        if (i2 != 0) {
            iArr2[0] = (iArr2[0] + 1) % 103;
        }
        iArr[0] = ((i * iArr2[0]) + iArr[0]) % 103;
    }

    @Override
    public final void A() {
        ((wx5) this.b).v();
        wu1 wu1Var = (wu1) this.c;
        wu1Var.Zc(true);
        j41.A(wu1Var, wu1Var.getMessagesController().t2(wu1Var.q6, wu1Var.b(), null), wu1Var.Na).j();
    }

    @Override
    public final void B() {
        tm9 tm9Var = ((b82) this.c).O;
        if (tm9Var != null) {
            int i = tm9Var.e0;
            if (i == 2) {
                i = 0;
            }
            tm9Var.f0 = i;
            tm9Var.e(false, false);
            tm9Var.g(2, true);
        }
    }

    @Override
    public final EGLSurface C(EGLContext eGLContext, EGLDisplay eGLDisplay) {
        return wng.i(eGLContext, eGLDisplay);
    }

    @Override
    public final void C0(mi4 mi4Var, boolean z) {
        int i;
        jl3 jl3Var = (jl3) this.c;
        int i2 = jl3Var.i0[0].h;
        int i3 = mi4Var.a;
        if (i2 != i3) {
            if (mi4Var.f) {
                jl3Var.D0.n(i3);
                jl3Var.showDialog(new z76(3, jl3.U1(jl3Var), null, (Context) this.b, jl3Var));
                return;
            }
            ArrayList V0 = jl3Var.getMessagesController().V0();
            if (!mi4Var.e && ((i = mi4Var.a) < 0 || i >= V0.size())) {
                return;
            }
            il3 il3Var = jl3Var.i0[1];
            il3Var.h = mi4Var.a;
            il3Var.setVisibility(0);
            il3[] il3VarArr = jl3Var.i0;
            il3VarArr[1].setTranslationX(il3VarArr[0].getMeasuredWidth());
            jl3Var.s5(false);
            jl3Var.x5(true);
            jl3Var.P5(mi4Var.a, true);
            jl3Var.n3 = z;
        }
    }

    @Override
    public final void D(gk9 gk9Var, boolean z) {
        ((b82) this.c).d.z0(gk9Var, z);
    }

    @Override
    public final void D0() {
        fp2 fp2Var = (fp2) this.c;
        fp2Var.u1.d.j3.O(true);
        fp2Var.t1.d.j3.O(true);
    }

    @Override
    public final void E(tca tcaVar, boolean z) {
        Log.d("CAST_SESSION", "onSessionResumed " + ((oe1) tcaVar).a() + " " + z);
    }

    @Override
    public final boolean F() {
        wx5 wx5Var = ((jl3) this.c).P0;
        if (wx5Var != null && wx5Var.G()) {
            return true;
        }
        return false;
    }

    @Override
    public final void G(int i) {
        r0((mf7) ((jl3) this.c).getMessagesController().V0().get(i));
    }

    @Override
    public final void G1(db5 db5Var) {
        int[] iArr;
        o12 o12Var = (o12) this.b;
        qs0 qs0Var = (qs0) this.c;
        int b = qs0Var.n.b();
        ks0 ks0Var = qs0Var.c;
        int paddingBottom = ks0Var.getPaddingBottom();
        db5Var.j = false;
        db5Var.k = false;
        db5Var.l = b;
        db5Var.m = 0;
        db5Var.n = paddingBottom;
        int width = ks0Var.getWidth();
        for (int i : (int[]) db5Var.c.clone()) {
            o12Var.b(width, pm.M(2.0f), i, pm.M(2.0f));
            int i2 = o12Var.c;
            int i3 = o12Var.b;
            int i4 = o12Var.d;
            int i5 = o12Var.a;
            db5Var.p(i, i2, (int) (i2 * 1.25f), i3, i4, vp1.i(i5, 1, i3, i2 * i5), 0);
        }
    }

    @Override
    public final void H() {
        b82 b82Var = (b82) this.c;
        if (b82Var.getCurrentItemTop() != b82Var.a0) {
            b82Var.d.q1(b82Var, 0);
        }
        b82Var.x0();
        b82Var.s0();
    }

    @Override
    public final void I() {
        ((wx5) this.b).v();
        wu1 wu1Var = (wu1) this.c;
        if (wu1Var.q6 != 0 && wu1Var.k4 != 3) {
            Bundle bundle = new Bundle();
            bundle.putLong("dialog_id", wu1Var.q6);
            if (wu1Var.b() != 0) {
                bundle.putLong("topic_id", wu1Var.b());
            }
            wu1Var.presentFragment(new d09(bundle, wu1Var.Na));
        }
    }

    @Override
    public final ib6 J(ex6 ex6Var) {
        Uri uri;
        byte[] bArr;
        f17 f17Var = (f17) this.c;
        if (f17Var != null && (((uri = (Uri) f17Var.c) != null && uri.equals(ex6Var.n)) || ((bArr = (byte[]) f17Var.b) != null && Arrays.equals(bArr, ex6Var.k)))) {
            ib6 ib6Var = (ib6) ((f17) this.c).d;
            ib6Var.getClass();
            return ib6Var;
        }
        ib6 J = ((ol0) this.b).J(ex6Var);
        if (J == null) {
            return null;
        }
        this.c = new f17(ex6Var, J);
        return J;
    }

    @Override
    public final void J0(int i, int i2) {
        int i3;
        wu1 wu1Var = ((o82) this.c).K;
        if (wu1Var != null) {
            wu1Var.getMessagesController().a5(i, wu1Var.a());
            lqb lqbVar = wu1Var.y8;
            t8d t8dVar = wu1Var.z8;
            if (t8dVar != null || lqbVar != null) {
                wu1Var.o6();
                UndoView undoView = wu1Var.R3;
                if (undoView != null) {
                    long a = wu1Var.a();
                    s8d h2 = wu1Var.h();
                    if (t8dVar != null) {
                        i3 = t8dVar.ttl_period;
                    } else {
                        i3 = lqbVar.ttl_period;
                    }
                    undoView.k(a, i2, h2, Integer.valueOf(i3), null, null);
                }
            }
        }
    }

    @Override
    public final ib6 K(byte[] bArr) {
        byte[] bArr2;
        f17 f17Var = (f17) this.c;
        if (f17Var != null && (bArr2 = (byte[]) f17Var.b) != null && Arrays.equals(bArr2, bArr)) {
            ib6 ib6Var = (ib6) ((f17) this.c).d;
            ib6Var.getClass();
            return ib6Var;
        }
        ib6 K = ((ol0) this.b).K(bArr);
        this.c = new f17(bArr, K);
        return K;
    }

    @Override
    public final void L(long j) {
        ((e) this.b).presentFragment(wu1.ra(j));
        ((fp2) this.c).dismiss();
    }

    @Override
    public final void M(EGLDisplay eGLDisplay) {
        ArrayList arrayList = (ArrayList) this.c;
        for (int i = 0; i < arrayList.size(); i++) {
            wng.k((EGLContext) arrayList.get(i), eGLDisplay);
        }
        EGL14.eglReleaseThread();
        wng.c("Error releasing thread");
        EGL14.eglTerminate(eGLDisplay);
        wng.c("Error terminating display");
    }

    @Override
    public final void N(hm0 hm0Var) {
        b82 b82Var = (b82) this.c;
        s12 s12Var = b82Var.d;
        e eVar = s12Var.n1;
        if (eVar != null && hm0Var != null && (hm0Var.b instanceof elc) && pm.L1(eVar)) {
            s12 s12Var2 = new s12(b82Var.getContext(), s12Var.n1, false, false, false, null);
            s12Var2.g3 = new yj2((byte) 16);
            s12Var2.T0 = true;
            s12Var2.E2.setVisibility(8);
            s12Var2.y4 = new cg(b82Var, hm0Var, s12Var2, (byte) 26);
            s12Var2.u0();
            s12Var2.show();
        }
    }

    @Override
    public final void O() {
        int i;
        ((wx5) this.b).v();
        wu1 wu1Var = (wu1) this.c;
        i = ((e) wu1Var).currentAccount;
        SharedPreferences sharedPreferences = gg7.w1(i).c4;
        boolean z = sharedPreferences.getBoolean("sound_enabled_" + vu7.r(wu1Var.q6, wu1Var.b(), false), true);
        boolean z2 = !z ? 1 : 0;
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putBoolean("sound_enabled_" + vu7.r(wu1Var.q6, wu1Var.b(), false), z2).apply();
        if (j41.a(wu1Var)) {
            j41.S(z ? 1 : 0, wu1Var.getResourceProvider(), wu1Var).j();
        }
        wu1Var.Td(false);
    }

    @Override
    public final void P(int i) {
        b82 b82Var = (b82) this.c;
        b82Var.d.q1(b82Var, i);
        b82Var.x0();
        b82Var.s0();
    }

    @Override
    public final void Q(int i) {
        ((wx5) this.b).v();
        wu1 wu1Var = (wu1) this.c;
        if (i == 0) {
            if (wu1Var.getMessagesController().t2(wu1Var.q6, wu1Var.b(), null)) {
                wu1Var.Zc(true);
            }
            if (j41.a(wu1Var)) {
                j41.z(wu1Var, 4, i, wu1Var.getResourceProvider()).j();
                return;
            }
            return;
        }
        wu1Var.getNotificationsController().K(wu1Var.q6, i, wu1Var.b());
        if (j41.a(wu1Var)) {
            j41.z(wu1Var, 5, i, wu1Var.getResourceProvider()).j();
        }
    }

    @Override
    public final void R(nm9 nm9Var, View view) {
        b82 b82Var = (b82) this.c;
        wx5 wx5Var = new wx5(b82Var, (wue) this.b, view, false, false, true);
        wx5Var.h0 = true;
        e eVar = b82Var.d.n1;
        b82Var.getContext();
        b82Var.W = bn9.b(wx5Var, eVar, nm9Var, true);
    }

    public final xj0 S() {
        if (((zt8) this.b) != null) {
            return new xj0(this);
        }
        scg.i("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override
    public final void V(tca tcaVar, int i) {
        Log.d("CAST_SESSION", "onSessionResumeFailed " + ((oe1) tcaVar).a() + " " + i);
    }

    public final void W(int i, int i2, CharSequence charSequence) {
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
            if (U(iArr[i12], i2, charSequence)) {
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
                        qf6.j("No enum constant com.google.zxing.oned.Code128Writer.MinimalEncoder.Latch.".concat(str));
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
                    i8 += ((int[][]) this.b)[qp8.F(iArr[i12])][i6];
                }
                if (i8 < i13) {
                    i13 = i8;
                    i14 = i9;
                }
                if (i == iArr[(i12 + 1) % 2]) {
                    if (!z) {
                        i10 = ((int[][]) this.b)[qp8.F(i)][i6] + 2;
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
        if (U(3, i2, charSequence)) {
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
            ((int[][]) this.b)[qp8.F(i)][i2] = i13;
            ((int[][]) this.c)[qp8.F(i)][i2] = i14;
            return;
        }
        xi7.i(charSequence.charAt(i2), "Bad character in input: ASCII value=");
    }

    @Override
    public final float W1() {
        return ((qs0) this.c).c.getPaddingTop();
    }

    public final boolean X(int i) {
        return ((rm4) this.b).a.get(i);
    }

    @Override
    public final void Y() {
        tm9 tm9Var = ((b82) this.c).O;
        if (tm9Var != null) {
            int i = 0;
            tm9Var.e(false, true);
            int i2 = tm9Var.f0;
            if (i2 != 2) {
                i = i2;
            }
            tm9Var.g(i, true);
        }
    }

    @Override
    public final wx5 Z(View view) {
        b82 b82Var = (b82) this.c;
        wx5 wx5Var = new wx5(b82Var, (wue) this.b, view, false, false, true);
        b82Var.W = wx5Var;
        return wx5Var;
    }

    @Override
    public final void a(float f2) {
        jl3 jl3Var = (jl3) this.c;
        int i = (f2 > 1.0f ? 1 : (f2 == 1.0f ? 0 : -1));
        if (i != 0 || jl3Var.i0[1].getVisibility() == 0 || jl3Var.o2) {
            boolean z = jl3Var.n3;
            il3[] il3VarArr = jl3Var.i0;
            if (z) {
                il3 il3Var = il3VarArr[0];
                il3Var.setTranslationX((-f2) * il3Var.getMeasuredWidth());
                il3[] il3VarArr2 = jl3Var.i0;
                il3VarArr2[1].setTranslationX(il3VarArr2[0].getMeasuredWidth() - (f2 * jl3Var.i0[0].getMeasuredWidth()));
            } else {
                il3 il3Var2 = il3VarArr[0];
                il3Var2.setTranslationX(il3Var2.getMeasuredWidth() * f2);
                il3[] il3VarArr3 = jl3Var.i0;
                il3VarArr3[1].setTranslationX((f2 * il3VarArr3[0].getMeasuredWidth()) - jl3Var.i0[0].getMeasuredWidth());
            }
            if (i == 0) {
                il3[] il3VarArr4 = jl3Var.i0;
                il3 il3Var3 = il3VarArr4[0];
                il3VarArr4[0] = il3VarArr4[1];
                il3VarArr4[1] = il3Var3;
                il3Var3.setVisibility(8);
                jl3Var.s5(true);
                jl3Var.z5(false);
                jl3Var.P5(-1, true);
                jl3Var.D0.T = false;
                jl3Var.T2(jl3Var.i0[0]);
                jl3Var.i0[0].d.getClass();
                jl3Var.i0[1].d.getClass();
            }
        }
    }

    @Override
    public final int b(View view) {
        if ((view instanceof wla) && (view.getLayoutParams() instanceof dc9)) {
            ((qs0) this.c).c.getClass();
            int U = RecyclerView.U(view);
            if (U != -1) {
                return U;
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    public final KeyListener b0(KeyListener keyListener) {
        if (!(keyListener instanceof NumberKeyListener)) {
            if (keyListener instanceof uz3) {
                return keyListener;
            }
            if (keyListener == null) {
                return null;
            }
            if (keyListener instanceof NumberKeyListener) {
                return keyListener;
            }
            return new uz3(keyListener);
        }
        return keyListener;
    }

    @Override
    public final boolean c() {
        return !((jl3) this.c).o2;
    }

    public final boolean c0() {
        if (((th2) ((oh2) this.b).d) != null) {
            return true;
        }
        return false;
    }

    @Override
    public final void c1() {
        qs0 qs0Var = (qs0) this.c;
        qs0Var.b();
        qs0Var.c.invalidate();
    }

    @Override
    public final void close() {
        ((fp2) this.c).m1.C(0);
    }

    @Override
    public final void d0() {
        b82 b82Var = (b82) this.c;
        b82Var.u0();
        b82Var.v0();
    }

    @Override
    public final void dismiss() {
        switch (this.a) {
            case 14:
                ((wx5) this.b).v();
                return;
            case 17:
                o8 o8Var = ((o8[]) this.b)[0];
                if (o8Var != null) {
                    o8Var.dismiss();
                    return;
                }
                return;
            default:
                ((xg3) this.c).dismiss();
                return;
        }
    }

    public void e0(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.a) {
            case 1:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                c27 I = c27.I(absSeekBar.getContext(), attributeSet, e, i);
                Drawable D = I.D(0);
                if (D != null) {
                    if (D instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) D;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable s0 = s0(animationDrawable.getFrame(i2), true);
                            s0.setLevel(10000);
                            animationDrawable2.addFrame(s0, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        D = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(D);
                }
                Drawable D2 = I.D(1);
                if (D2 != null) {
                    absSeekBar.setProgressDrawable(s0(D2, false));
                }
                I.N();
                return;
            default:
                TypedArray obtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, v69.i, i, 0);
                try {
                    if (obtainStyledAttributes.hasValue(14)) {
                        z = obtainStyledAttributes.getBoolean(14, true);
                    }
                    obtainStyledAttributes.recycle();
                    o0(z);
                    return;
                } catch (Throwable th) {
                    obtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    @Override
    public final int e2() {
        return ((qs0) this.c).d.J;
    }

    @Override
    public final void f() {
        ((jl3) this.c).Z4(true, false);
    }

    @Override
    public final void f0(lm9 lm9Var, View view) {
        b82 b82Var = (b82) this.c;
        wx5 wx5Var = new wx5(b82Var, (wue) this.b, view, false, false, true);
        wx5Var.h0 = true;
        b82Var.W = bn9.c(wx5Var, b82Var.d.n1, b82Var.getContext(), (wue) this.b, lm9Var, true);
    }

    @Override
    public final void f1() {
        ((qs0) this.c).c.P0(true);
    }

    @Override
    public final boolean g() {
        return !((qs0) this.c).J.L.a;
    }

    @Override
    public final void g0(tca tcaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartFailed " + ((oe1) tcaVar).a() + " " + i);
    }

    @Override
    public final void h(tca tcaVar, int i) {
        Log.d("CAST_SESSION", "onSessionEnded " + ((oe1) tcaVar).a() + " " + i);
        ((oh2) this.b).L(null);
    }

    public final rz3 h0(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        tm6 tm6Var = (tm6) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            nw3 nw3Var = (nw3) tm6Var.b;
            if (!(inputConnection instanceof rz3)) {
                inputConnection = new rz3((EditText) nw3Var.b, inputConnection, editorInfo);
            }
            inputConnection2 = inputConnection;
        }
        return (rz3) inputConnection2;
    }

    @Override
    public final void h2(int i, boolean z) {
        qs0 qs0Var = (qs0) this.c;
        ks0 ks0Var = qs0Var.c;
        if (z) {
            rja rjaVar = qs0Var.J;
            qs0Var.b = i;
            rjaVar.H = i;
            oia.G(i);
        }
        ks0Var.K1();
        pm.a4(ks0Var);
        qs0Var.b();
        ks0Var.invalidate();
    }

    @Override
    public final boolean i(float r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh2.i(float):boolean");
    }

    @Override
    public final int j() {
        return 0;
    }

    @Override
    public final boolean k(defpackage.oi4 r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uh2.k(oi4):boolean");
    }

    public final void k0(long j, byte[] bArr) {
        File file;
        char c;
        long j2;
        int i = ws7.t2;
        q40 q40Var = (q40) this.c;
        if (q40Var.h) {
            q40Var.h = false;
            q40Var.b.i();
            return;
        }
        e50 e50Var = q40Var.b;
        e50Var.getClass();
        e50.s();
        b50 b50Var = e50Var.z;
        xv6 xv6Var = null;
        if (e50Var.G == 5 && b50Var != null) {
            file = b50Var.b;
        } else {
            file = null;
        }
        pr6 pr6Var = (pr6) this.b;
        if (file == null) {
            IllegalStateException illegalStateException = new IllegalStateException("Preview file is unavailable");
            MediaController mediaController = pr6Var.a;
            ConcurrentHashMap concurrentHashMap = MediaController.N1;
            qe4.e("AudioRecorderV2 failed", illegalStateException);
            ws7.f(mediaController.j1).k(ws7.o2, Integer.valueOf(mediaController.i1));
            mediaController.s(false);
            return;
        }
        MediaController mediaController2 = pr6Var.a;
        mediaController2.k1 = file;
        mediaController2.l1 = j;
        mediaController2.E0(file, j, bArr);
        xv6 xv6Var2 = mediaController2.F1;
        mediaController2.F1 = null;
        ws7.f(mediaController2.j1).k(ws7.q2, new Object[0]);
        int i2 = mediaController2.j1;
        if (xv6Var2 != null) {
            ws7.f(i2).k(i, Integer.valueOf(mediaController2.i1), mediaController2.h1, file.getAbsolutePath(), Boolean.TRUE, Float.valueOf(xv6Var2.d), Float.valueOf(xv6Var2.e));
        } else {
            cw6 e0 = cw6.e0(i2);
            long j3 = mediaController2.m1;
            long j4 = mediaController2.n1;
            String absolutePath = file.getAbsolutePath();
            boolean z = mediaController2.D1;
            if (mediaController2.h1 == null) {
                c = 2;
                j2 = j3;
            } else {
                xv6Var = new xv6();
                xv6Var.a = absolutePath;
                c = 2;
                j2 = j3;
                xv6Var.b = mediaController2.l1;
                xv6Var.c = z;
                xv6Var.d = 0.0f;
                xv6Var.e = 1.0f;
            }
            e0.F1(j2, j4, xv6Var);
            ws7 f2 = ws7.f(mediaController2.j1);
            Integer valueOf = Integer.valueOf(mediaController2.i1);
            TLRPC.TL_document tL_document = mediaController2.h1;
            String absolutePath2 = file.getAbsolutePath();
            Object[] objArr = new Object[3];
            objArr[0] = valueOf;
            objArr[1] = tL_document;
            objArr[c] = absolutePath2;
            f2.k(i, objArr);
        }
        if (xv6Var2 == null) {
            mediaController2.W(false);
            MediaController.h0(false);
        }
    }

    @Override
    public final void l(a81 a81Var, k81 k81Var, boolean z) {
        xg3 xg3Var = (xg3) this.c;
        wg3 wg3Var = xg3Var.R1;
        if (k81Var != null) {
            ((l81) this.b).i(k81Var);
            xg3Var.Y1.e();
            l81 l81Var = xg3Var.a2;
            k85[] k85VarArr = xg3Var.V1;
            bh2[] bh2VarArr = xg3Var.W1;
            bh2 bh2Var = bh2VarArr[0];
            if (bh2Var != null) {
                k85 k85Var = k85VarArr[0];
                boolean z2 = l81Var.m;
                k85Var.b = z2;
                bh2Var.c(z2, true);
            }
            bh2 bh2Var2 = bh2VarArr[1];
            if (bh2Var2 != null) {
                k85 k85Var2 = k85VarArr[1];
                boolean z3 = l81Var.n;
                k85Var2.b = z3;
                bh2Var2.c(z3, true);
            }
            bh2 bh2Var3 = bh2VarArr[2];
            if (bh2Var3 != null) {
                k85 k85Var3 = k85VarArr[2];
                boolean z4 = l81Var.o;
                k85Var3.b = z4;
                bh2Var3.c(z4, true);
            }
            bh2 bh2Var4 = bh2VarArr[3];
            if (bh2Var4 != null) {
                k85 k85Var4 = k85VarArr[3];
                boolean z5 = l81Var.p;
                k85Var4.b = z5;
                bh2Var4.c(z5, true);
            }
            bh2 bh2Var5 = bh2VarArr[4];
            if (bh2Var5 != null) {
                k85 k85Var5 = k85VarArr[4];
                boolean z6 = l81Var.q;
                k85Var5.b = z6;
                bh2Var5.c(z6, true);
            }
            xg3Var.U1.a(wg3Var.d(), true);
            wg3Var.c(true);
        }
    }

    @Override
    public final void l0() {
        ((qs0) this.c).c.K1();
    }

    @Override
    public final EGLContext m(EGLDisplay eGLDisplay, int i, int[] iArr) {
        EGLContext h2 = wng.h((EGLContext) this.b, eGLDisplay, i, iArr);
        ((ArrayList) this.c).add(h2);
        return h2;
    }

    public final void m0(zh2 zh2Var) {
        wh2 wh2Var;
        zh2 zh2Var2;
        Log.d("CAST_CONTROLLER", "set current media");
        oh2 oh2Var = (oh2) this.b;
        zh2 zh2Var3 = (zh2) oh2Var.c;
        if (up.x()) {
            if (zh2Var3 == null) {
                if (zh2Var == null) {
                    return;
                }
            } else {
                ArrayList arrayList = zh2Var3.a;
                if (zh2Var != null && arrayList.size() == zh2Var.a.size()) {
                    for (int i = 0; i < arrayList.size(); i++) {
                        yh2 b = zh2Var3.b(i);
                        yh2 b2 = zh2Var.b(i);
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
        if (((th2) oh2Var.d) != null && zh2Var != null) {
            oh2Var.h(zh2Var);
        }
        if (((th2) oh2Var.d) != null && (zh2Var2 = (zh2) oh2Var.c) != null) {
            oh2Var.J(zh2Var2);
        }
        if (zh2Var != null && zh2Var.a.size() > 0 && !zh2Var.b(0).a.startsWith("audio/") && (wh2Var = (wh2) oh2Var.b) != null) {
            wh2Var.k(null, null);
        }
        th2 th2Var = (th2) oh2Var.d;
        if (th2Var != null && zh2Var != null) {
            th2Var.d = zh2Var;
            th2Var.g = 0;
            th2Var.h = 0;
            th2Var.p();
        }
        oh2Var.c = zh2Var;
    }

    @Override
    public final Object n(int i) {
        ls0 ls0Var = ((qs0) this.c).n;
        if (i >= 0) {
            if (i < ls0Var.d.size()) {
                return ls0Var.d.get(i);
            }
            int size = i - ls0Var.d.size();
            f8b f8bVar = ls0Var.e;
            if (f8bVar != null && size < f8bVar.i.size()) {
                return ls0Var.e.i.get(size);
            }
            return null;
        }
        return null;
    }

    @Override
    public final void n0(float f2, float f3, int i, int i2) {
        qs0 qs0Var = (qs0) this.c;
        ngf ngfVar = qs0Var.d;
        ngfVar.x1(i);
        ks0 ks0Var = qs0Var.c;
        qs0Var.d(ks0Var.getWidth());
        ks0Var.e0();
        if (i2 >= 0) {
            f2 = f3;
        } else {
            i2 = 0;
        }
        ngfVar.g1(i2, Math.round(f2) - ks0Var.getPaddingTop());
    }

    @Override
    public final void o(cq9 cq9Var, String str) {
        b82 b82Var = (b82) this.c;
        o4f o4fVar = b82Var.P;
        if (o4fVar == null) {
            wue wueVar = (wue) this.b;
            o4fVar = new o4f(new y72(this, wueVar, (byte) 0), wueVar);
            b82Var.P = o4fVar;
        }
        o4fVar.k(cq9Var, str);
    }

    public final void o0(boolean z) {
        b14 b14Var = (b14) ((nw3) ((tm6) this.c).b).c;
        if (b14Var.c != z) {
            if (b14Var.b != null) {
                mz3 a = mz3.a();
                a14 a14Var = b14Var.b;
                a.getClass();
                e7i.a(a14Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = a.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    a.b.remove(a14Var);
                } finally {
                    reentrantReadWriteLock.writeLock().unlock();
                }
            }
            b14Var.c = z;
            if (z) {
                b14.a(b14Var.a, mz3.a().b());
            }
        }
    }

    @Override
    public final void onComplete(Object obj) {
        switch (this.a) {
            case 18:
                List list = (List) obj;
                ArrayList d2 = ((gf2) this.b).d(7);
                we2 we2Var = (we2) this.c;
                ws7.f(we2Var.a).d(new sa2(this, d2, (byte) 9));
                we2Var.T1 = false;
                return;
            default:
                xl1 xl1Var = (xl1) this.c;
                for (e14 e14Var : (List) obj) {
                    if (((gwe) this.b).equals(e14Var.c)) {
                        e14Var.l();
                        xl1Var.onComplete(e14Var);
                        return;
                    }
                }
                xl1Var.onComplete(null);
                return;
        }
    }

    @Override
    public final void onContentChanged() {
        b82 b82Var = (b82) this.c;
        tm9 tm9Var = b82Var.O;
        if (tm9Var != null) {
            tm9Var.setSendLoading(b82Var.N.r3());
        }
        b82Var.r0(true);
        b82Var.v0();
        t72 t72Var = b82Var.p0;
        pm.r(t72Var);
        pm.i3(t72Var, 1000L);
    }

    @Override
    public final void onError(jxb jxbVar) {
        switch (this.a) {
            case 18:
                Toast.makeText(((we2) this.c).getContext(), jxbVar.text, 0).show();
                return;
            default:
                ((xl1) this.c).onComplete(null);
                return;
        }
    }

    @Override
    public final void p0(int i, int i2) {
        int i3 = 0;
        while (true) {
            il3[] il3VarArr = ((jl3) this.c).i0;
            if (i3 < il3VarArr.length) {
                il3 il3Var = il3VarArr[i3];
                int i4 = il3Var.h;
                if (i4 == i) {
                    il3Var.h = i2;
                } else if (i4 == i2) {
                    il3Var.h = i;
                }
                i3++;
            } else {
                return;
            }
        }
    }

    @Override
    public final EGLSurface q(EGLDisplay eGLDisplay, Object obj, int i, boolean z) {
        int[] iArr;
        int[] iArr2 = wng.e;
        if (i != 3 && i != 10) {
            if (i != 7 && i != 6) {
                qf6.j(loa.k(i, "Unsupported color transfer: "));
                return null;
            }
            iArr = wng.b;
            if (!z) {
                if (i == 6) {
                    if (wng.s()) {
                        iArr2 = wng.c;
                    } else {
                        throw new v25("BT.2020 PQ OpenGL output isn't supported.");
                    }
                } else if (wng.t("EGL_EXT_gl_colorspace_bt2020_hlg")) {
                    iArr2 = wng.d;
                } else {
                    throw new v25("BT.2020 HLG OpenGL output isn't supported.");
                }
            }
        } else {
            iArr = wng.a;
        }
        EGLSurface eglCreateWindowSurface = EGL14.eglCreateWindowSurface(eGLDisplay, wng.q(eGLDisplay, iArr), obj, iArr2, 0);
        wng.c("Error creating a new EGL surface");
        return eglCreateWindowSurface;
    }

    public final void q0(zt8 zt8Var) {
        this.b = zt8Var;
        if (zt8Var.a() != null) {
            zt8Var.a().getClass();
            String str = zt8Var.a().d;
            if (str != null) {
                this.c = str;
            }
        }
    }

    @Override
    public final void r(tca tcaVar) {
        oe1 oe1Var = (oe1) tcaVar;
        Log.d("CAST_SESSION", "onSessionStarting " + oe1Var.a());
        v0(oe1Var);
    }

    public final void r0(mf7 mf7Var) {
        boolean c = mf7Var.c();
        jl3 jl3Var = (jl3) this.c;
        if (c) {
            vp4.X0(jl3Var, mf7Var.a, null);
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jl3Var.getParentActivity());
        String M0 = rf6.M0(2131750713, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131750712, null);
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131751521, null), new y72(this, mf7Var, (byte) 29));
        jl3Var.showDialog(bfVar);
        TextView textView = (TextView) bfVar.d(-1);
        if (textView != null) {
            bwe.X(textView, ave.k7, jl3Var.getResourceProvider());
        }
    }

    @Override
    public final void s(boolean z) {
        n91 n91Var = (n91) ((r31) this.c).c;
        n91Var.y.finishFragment();
        q91 q91Var = n91Var.y;
        ((wu1) this.b).q6(q91Var.T, q91Var.U + 86400, z);
    }

    public final Drawable s0(Drawable drawable, boolean z) {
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
                drawableArr[i] = s0(drawable2, z2);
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
    public final int t() {
        return pm.M(18.0f);
    }

    @Override
    public final boolean t0(float f2) {
        qs0 qs0Var = (qs0) this.c;
        ks0 ks0Var = qs0Var.c;
        rja rjaVar = qs0Var.J;
        if (qs0Var.a != null && qs0Var.getParent() != null && rjaVar.n.getCurrentView() == qs0Var && !rjaVar.L.r1 && !qs0Var.y && qs0Var.n.b() > 0 && !ks0Var.getFastScroll().n && f2 >= ks0Var.getPaddingTop() - pm.M(2.0f)) {
            return true;
        }
        return false;
    }

    @Override
    public final Task then(Object obj) {
        Boolean bool = (Boolean) obj;
        fz2 fz2Var = (fz2) this.c;
        if (!bool.booleanValue()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Deleting cached crash reports...", null);
            }
            xf4 xf4Var = fz2Var.g;
            for (File file : xf4.e(((File) xf4Var.c).listFiles(fz2.r))) {
                file.delete();
            }
            xf4 xf4Var2 = fz2Var.m.b.b;
            n03.b(xf4.e(((File) xf4Var2.e).listFiles()));
            n03.b(xf4.e(((File) xf4Var2.f).listFiles()));
            n03.b(xf4.e(((File) xf4Var2.h).listFiles()));
            fz2Var.q.trySetResult(null);
            return Tasks.forResult(null);
        }
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Sending cached crash reports...", null);
        }
        boolean booleanValue = bool.booleanValue();
        b73 b73Var = fz2Var.b;
        if (booleanValue) {
            b73Var.h.trySetResult(null);
            return ((Task) this.b).onSuccessTask((p03) fz2Var.e.b, new jt2(this, (byte) 27));
        }
        une.b("An invalid data collection token was used.");
        return null;
    }

    @Override
    public final void u(int i) {
        ((b82) this.c).k0(74, i);
    }

    @Override
    public final int u0(int i) {
        jl3 jl3Var = (jl3) this.c;
        if (jl3Var.W0 != 3) {
            if (i == jl3Var.D0.getDefaultTabId()) {
                return jl3Var.getMessagesStorage().O;
            }
            ArrayList V0 = jl3Var.getMessagesController().V0();
            if (i >= 0 && i < V0.size()) {
                return ((mf7) jl3Var.getMessagesController().V0().get(i)).d;
            }
            return 0;
        }
        return 0;
    }

    @Override
    public final void v(Canvas canvas, View view, long j) {
        ((qs0) this.c).c.drawChild(canvas, view, j);
    }

    public final void v0(oe1 oe1Var) {
        String str;
        String M0;
        oh2 oh2Var = (oh2) this.b;
        if (oe1Var != null) {
            z6i.e("Must be called from the main thread.");
            ie9 ie9Var = oe1Var.j;
            String a = oe1Var.a();
            if (!TextUtils.isEmpty(a) && ie9Var != null) {
                th2 th2Var = (th2) oh2Var.d;
                if (th2Var == null || !TextUtils.equals(th2Var.c.a(), a)) {
                    oh2Var.L(new th2(oe1Var, (tda) this.c, ie9Var));
                    z6i.e("Must be called from the main thread.");
                    CastDevice castDevice = oe1Var.k;
                    if (castDevice != null) {
                        str = castDevice.d;
                    } else {
                        str = null;
                    }
                    PhotoViewer q0 = PhotoViewer.q0();
                    wh2.h();
                    if (q0.I != null && q0.i0 != null && q0.W0()) {
                        j41 j41Var = new j41(q0.i0, new j63());
                        if (!TextUtils.isEmpty(str)) {
                            M0 = rf6.a0(null, null, 2131752025, str);
                        } else {
                            M0 = rf6.M0(2131752026, null);
                        }
                        j41Var.Q(2131624029, 36, M0).j();
                    }
                }
            }
        }
    }

    @Override
    public final void w() {
        int i;
        b82 b82Var = (b82) this.c;
        om9 om9Var = b82Var.N;
        tm9 tm9Var = b82Var.O;
        if (tm9Var != null) {
            cm9 cm9Var = om9Var.y3;
            if (cm9Var != null && cm9Var.w() && om9Var.N4()) {
                i = 1;
            } else {
                i = 0;
            }
            if (tm9Var.e0 == 2) {
                tm9Var.f0 = i;
            } else {
                tm9Var.g(i, true);
            }
            if (i != 0) {
                b82Var.t0();
            }
        }
        b82Var.w0();
    }

    public final void w0(ArrayList arrayList) {
        rw7 rw7Var;
        for (int i = 0; i < arrayList.size(); i++) {
            if (((qw7) arrayList.get(i)).a == 1) {
                try {
                    rw7Var = new rw7((qw7) arrayList.get(i));
                } catch (pw7 unused) {
                    rw7Var = null;
                }
                this.c = rw7Var;
            }
        }
    }

    @Override
    public final void x(tca tcaVar, int i) {
        Log.d("CAST_SESSION", "onSessionStartSuspended " + ((oe1) tcaVar).a() + " " + i);
    }

    public final int x0(int i) {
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
    public final int x1(Object obj) {
        f8b f8bVar;
        ls0 ls0Var = ((qs0) this.c).n;
        int indexOf = ls0Var.d.indexOf(obj);
        if (indexOf >= 0) {
            return indexOf;
        }
        if ((obj instanceof z77) && (f8bVar = ls0Var.e) != null) {
            z77 z77Var = (z77) obj;
            ArrayList arrayList = f8bVar.i;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                z77 z77Var2 = (z77) arrayList.get(i);
                if (z77Var2 == z77Var || z77Var2.j1() == z77Var.j1()) {
                    return ls0Var.d.size() + i;
                }
            }
            return Integer.MIN_VALUE;
        }
        return Integer.MIN_VALUE;
    }

    @Override
    public final void y(tca tcaVar) {
        Log.d("CAST_SESSION", "onSessionEnding " + ((oe1) tcaVar).a());
    }

    @Override
    public final void y0(tca tcaVar, String str) {
        Log.d("CAST_SESSION", "onSessionResuming " + ((oe1) tcaVar).a() + " " + str);
    }

    @Override
    public final t25 z(int i, int i2, int i3) {
        int[] iArr = new int[1];
        GLES20.glGenFramebuffers(1, iArr, 0);
        wng.d();
        GLES20.glBindFramebuffer(36160, iArr[0]);
        wng.d();
        GLES20.glFramebufferTexture2D(36160, 36064, 3553, i, 0);
        wng.d();
        return new t25(i, iArr[0], i2, i3);
    }

    @Override
    public final void z0(tca tcaVar, String str) {
        oe1 oe1Var = (oe1) tcaVar;
        Log.d("CAST_SESSION", "onSessionStarted " + oe1Var.a() + " " + str);
        v0(oe1Var);
    }

    @Override
    public final void B1() {
    }

    @Override
    public final void T() {
    }

    @Override
    public final void clear() {
    }

    @Override
    public final void p() {
    }

    @Override
    public final void p1() {
    }

    private final void i0(Throwable th) {
    }

    private final void j0(Throwable th) {
    }

    @Override
    public final void onError(Throwable th) {
        byte b = this.a;
    }

    public uh2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    public uh2(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    public uh2(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public uh2(byte b, boolean z) {
        this.a = b;
    }

    public uh2(xf4 xf4Var) {
        this.a = (byte) 2;
        this.b = xf4Var;
        this.c = f;
    }

    public uh2(EditText editText) {
        this.a = (byte) 5;
        this.b = editText;
        this.c = new tm6(editText);
    }

    public uh2(Context context) {
        this.a = (byte) 25;
        this.b = context.getApplicationContext();
        this.c = new ta3((byte) 16);
    }

    public uh2(r73 r73Var) {
        this.a = (byte) 24;
        t41 t41Var = new t41((byte) 0);
        t41Var.c = new jri((byte) 18);
        this.c = t41Var;
        this.b = r73Var;
    }

    public uh2(rm4 rm4Var, SparseArray sparseArray) {
        this.a = (byte) 4;
        this.b = rm4Var;
        SparseBooleanArray sparseBooleanArray = rm4Var.a;
        SparseArray sparseArray2 = new SparseArray(sparseBooleanArray.size());
        for (int i = 0; i < sparseBooleanArray.size(); i++) {
            int a = rm4Var.a(i);
            cl clVar = (cl) sparseArray.get(a);
            clVar.getClass();
            sparseArray2.append(a, clVar);
        }
        this.c = sparseArray2;
    }

    public uh2(qs0 qs0Var) {
        this.a = (byte) 10;
        this.c = qs0Var;
        this.b = new o12();
    }

    @Override
    public final void d(Canvas canvas, float f2, float f3, float f4, float f5, boolean z) {
    }
}
