package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Scroller;
import android.widget.TextView;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.q;
public class ple extends e implements yt3, uv7 {
    public mle A0;
    public itf A1;
    public final gle[] B0;
    public Bitmap B1;
    public gle C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public hle E1;
    public zm5 F0;
    public hle F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public ske H0;
    public Bitmap H1;
    public final int I;
    public uke I0;
    public boolean I1;
    public final int J;
    public uke J0;
    public boolean J1;
    public final int K;
    public ImageView K0;
    public boolean K1;
    public final int L;
    public ImageView L0;
    public String L1;
    public final boolean M;
    public AnimatorSet M0;
    public int M1;
    public final long N;
    public AnimatorSet N0;
    public ole N1;
    public final long O;
    public vsf[] O0;
    public long O1;
    public final long P;
    public vsf[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public pa9 S1;
    public final int T;
    public final FrameLayout[] T0;
    public r7 T1;
    public long U;
    public qje U0;
    public ValueAnimator U1;
    public dc5 V;
    public nle V0;
    public th8 V1;
    public final oie W;
    public tb6 W0;
    public tke W1;
    public final oie X;
    public zl5 X0;
    public final j05 X1;
    public final oie Y;
    public s01 Y0;
    public boolean Y1;
    public final oie Z;
    public ArrayList Z0;
    public boolean Z1;
    public final wke a;
    public q a0;
    public final HashMap a1;
    public ahd a2;
    public final byte b;
    public int b0;
    public w1d b1;
    public float b2;
    public Scroller c;
    public int c0;
    public w1d c1;
    public float c2;
    public final boolean d;
    public final Runnable d0;
    public w1d d1;
    public float d2;
    public v62 e;
    public boolean e0;
    public int e1;
    public float e2;
    public r7 f;
    public t91 f0;
    public int f1;
    public boolean f2;
    public FrameLayout g0;
    public int g1;
    public int g2;
    public TextView h;
    public TextView h0;
    public int h1;
    public ValueAnimator h2;
    public TextView i0;
    public int i1;
    public boolean i2;
    public final zie j0;
    public int j1;
    public TextView j2;
    public final boolean k0;
    public int k1;
    public WeakReference k2;
    public final boolean l0;
    public int l1;
    public BitmapDrawable l2;
    public final boolean m0;
    public int m1;
    public ti1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public dff o0;
    public int o1;
    public ValueAnimator o2;
    public i8a p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public kf9 s0;
    public float s1;
    public m82 t0;
    public float t1;
    public qu4 u0;
    public ile u1;
    public xa7 v0;
    public so2 v1;
    public final yie w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public k7 y0;
    public int y1;
    public qke z0;
    public sf0 z1;

    public ple(zie zieVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        yie i2;
        this.a = new wke(this);
        this.d = true;
        this.n = 1;
        oie oieVar = new oie(this, 0, false);
        this.W = oieVar;
        oie oieVar2 = new oie(this, 0, true);
        this.X = oieVar2;
        oie oieVar3 = new oie(this, 1, false);
        this.Y = oieVar3;
        oie oieVar4 = new oie(this, 1, true);
        this.Z = oieVar4;
        this.c0 = -1;
        this.d0 = new ike(this, (byte) 0);
        this.B0 = new gle[2];
        this.Q0 = new FrameLayout[2];
        this.R0 = new TextView[2];
        this.S0 = new TextView[2];
        this.T0 = new FrameLayout[2];
        this.a1 = new HashMap();
        this.q1 = 0.5f;
        this.s1 = 0.0f;
        this.x1 = PorterDuff.Mode.SRC_IN;
        this.D1 = 1.0f;
        this.L1 = "640_360";
        this.M1 = 1920;
        this.P1 = true;
        this.X1 = new j05(getParentActivity(), new afe(this, (byte) 1));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = zieVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = zieVar.i(!z2);
            this.w = i2;
            if (i2 != null) {
                this.d = false;
                this.y = i2.c;
                this.H = i2.d;
                this.I = i2.e;
                this.J = i2.f;
                this.K = i2.g;
                this.L = i2.h;
                this.M = i2.i;
                this.N = i2.j;
                this.O = i2.k;
                this.P = i2.l;
                this.Q = i2.m;
                this.R = i2.p;
                this.S = i2.o;
                this.T = i2.n;
            }
        } else {
            if (i == 0) {
                this.d = false;
            }
            i2 = zieVar.i(false);
            this.w = i2;
            if (i2 != null) {
                this.b1 = i2.s;
            }
        }
        if (i2 != null) {
            this.J1 = i2.q;
            if (!TextUtils.isEmpty(i2.o)) {
                this.q1 = i2.p;
            }
            aje.M = aje.B0();
            aje.O = true;
            aje.P = true;
            aje.q(zieVar, false, false);
        }
        yv7.e().k(yv7.D4, new Object[0]);
        oieVar.v = true;
        oieVar3.v = true;
        oieVar2.v = true;
        oieVar4.v = true;
    }

    public final void A1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof ka8) {
                ((ka8) childAt).w(true);
            }
        }
    }

    @Override
    public final void H(boolean z) {
        w1();
    }

    @Override
    public final void T(String str) {
        w1();
    }

    public final void V0() {
        AnimatorSet animatorSet = this.G0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G0 = animatorSet2;
        boolean z = this.J1;
        gle gleVar = this.C0;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(gleVar, View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(gleVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(h63.g);
        this.G0.addListener(new zke(this, (byte) 3));
        this.G0.start();
    }

    public final void W0(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ple.W0(boolean):void");
    }

    public final void X0(boolean z) {
        byte b = this.b;
        if (b == 2) {
            if (!z) {
                finishFragment();
                return;
            }
            return;
        }
        aje.o();
        yv7.e().n(this, yv7.I4);
        yie yieVar = this.w;
        if (b == 1) {
            if (this.l0) {
                yieVar.c = this.y;
                yieVar.d = this.H;
                yieVar.e = this.I;
                yieVar.f = this.J;
                yieVar.g = this.K;
                yieVar.h = this.L;
                yieVar.i = this.M;
                yieVar.j = this.N;
                yieVar.k = this.O;
                yieVar.l = this.P;
                yieVar.m = this.Q;
                yieVar.n = this.T;
                yieVar.o = this.S;
                yieVar.p = this.R;
            }
            aje.y1(this.j0, false, true, false, false, false);
        } else {
            if (yieVar != null) {
                aje.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                zie zieVar = this.j0;
                if (zieVar.b != null && aje.H.get(zieVar.k()) == null) {
                    new File(zieVar.b).delete();
                }
            }
        }
        if (!z) {
            finishFragment();
        }
    }

    public final BitmapDrawable Y0(Drawable drawable) {
        WeakReference weakReference = this.k2;
        if (weakReference != null && weakReference.get() == drawable) {
            return this.l2;
        }
        WeakReference weakReference2 = this.k2;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.k2 = null;
        if (drawable != null && drawable.getIntrinsicWidth() != 0 && drawable.getIntrinsicHeight() != 0) {
            this.k2 = new WeakReference(drawable);
            int intrinsicWidth = (int) ((drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) * 24.0f);
            Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, 24, Bitmap.Config.ARGB_8888);
            drawable.setBounds(0, 0, intrinsicWidth, 24);
            ColorFilter colorFilter = drawable.getColorFilter();
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.3f);
            nm.p2(colorMatrix, 0.94f);
            drawable.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            drawable.draw(new Canvas(createBitmap));
            drawable.setColorFilter(colorFilter);
            Utilities.blurBitmap(createBitmap, 3);
            BitmapDrawable bitmapDrawable = new BitmapDrawable(getParentActivity().getResources(), createBitmap);
            this.l2 = bitmapDrawable;
            bitmapDrawable.setFilterBitmap(true);
            return this.l2;
        }
        this.l2 = null;
        return null;
    }

    public final boolean Z0(boolean r7) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ple.Z0(boolean):boolean");
    }

    public final void a1() {
        int themedColor;
        v62 v62Var = this.e;
        int i = 0;
        if (v62Var != null) {
            v62Var.I(getThemedColor(aje.A8));
            this.e.O(getThemedColor(aje.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(aje.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        ske skeVar = this.H0;
        if (skeVar != null) {
            skeVar.invalidate();
        }
        if (this.u1 != null) {
            jr5 jr5Var = this.parentLayout;
            if (jr5Var != null && jr5Var.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().E(getThemedColor(aje.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().u0(-16777216);
                }
            } else {
                setNavigationBarColor(getThemedColor(aje.b5));
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                vsf[] vsfVarArr = this.O0;
                if (i2 >= vsfVarArr.length) {
                    break;
                }
                vsf vsfVar = vsfVarArr[i2];
                if (vsfVar != null) {
                    vsfVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                vsf[] vsfVarArr2 = this.P0;
                if (i >= vsfVarArr2.length) {
                    break;
                }
                vsf vsfVar2 = vsfVarArr2[i];
                if (vsfVar2 != null) {
                    vsfVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            cke.X(textView, aje.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        qu4 qu4Var = this.u0;
        if (qu4Var != null) {
            qu4Var.updateColors();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(aje.c5));
        hashSet.add(Integer.valueOf(aje.b5));
        hashSet.add(Integer.valueOf(aje.X6));
        hashSet.add(Integer.valueOf(aje.Yb));
        hashSet.add(Integer.valueOf(aje.Zd));
        hashSet.add(Integer.valueOf(aje.dc));
        hashSet.add(Integer.valueOf(aje.Yd));
        hashSet.add(Integer.valueOf(aje.Qb));
        hashSet.add(Integer.valueOf(aje.Ld));
        hashSet.add(Integer.valueOf(aje.Ob));
        hashSet.add(Integer.valueOf(aje.Jd));
        hashSet.add(Integer.valueOf(aje.Lb));
        hashSet.add(Integer.valueOf(aje.Fd));
        hashSet.add(Integer.valueOf(aje.dd));
        hashSet.add(Integer.valueOf(aje.xb));
        hashSet.add(Integer.valueOf(aje.wb));
        hashSet.add(Integer.valueOf(aje.vb));
        hashSet.add(Integer.valueOf(aje.ub));
        hashSet.add(Integer.valueOf(aje.Qc));
        hashSet.add(Integer.valueOf(aje.Pc));
        hashSet.add(Integer.valueOf(aje.nb));
        hashSet.add(Integer.valueOf(aje.mb));
        hashSet.add(Integer.valueOf(aje.lb));
        hashSet.add(Integer.valueOf(aje.na));
        hashSet.add(Integer.valueOf(aje.Oc));
        hashSet.add(Integer.valueOf(aje.la));
        hashSet.add(Integer.valueOf(aje.F6));
        hashSet.add(Integer.valueOf(aje.Ej));
        hashSet.add(Integer.valueOf(aje.Cj));
        hashSet.add(Integer.valueOf(aje.De));
        hashSet.add(Integer.valueOf(aje.Ee));
        hashSet.add(Integer.valueOf(aje.m8));
        hashSet.add(Integer.valueOf(aje.n8));
        hashSet.add(Integer.valueOf(aje.v8));
    }

    public final int b1() {
        if (pe2.U(this.currentAccount, -this.O1)) {
            return getMessagesController().r4.w2.f();
        }
        return getMessagesController().r4.o2.f();
    }

    public final ArrayList c1() {
        v20 v20Var = new v20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new eke(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.m8));
        arrayList.add(new eke(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.w8));
        arrayList.add(new eke(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.x8));
        arrayList.add(new eke(this.x0, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.A8));
        arrayList.add(new eke(this.x0, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, aje.y8));
        q qVar = this.a0;
        if (qVar != null) {
            r7 r7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new eke(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.F6));
                arrayList.add(new eke(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.e6));
                arrayList.add(new eke(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.f6));
            }
            arrayList.add(new eke(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dke) null, aje.C5));
            if (r7Var != null) {
                v20 v20Var2 = new v20(qVar, (byte) 5);
                arrayList.add(new eke(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, aje.A6));
                arrayList.add(new eke(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, aje.y8));
                arrayList.add(new eke(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, aje.z8));
                arrayList.add(new eke(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, aje.A8));
            }
        }
        FrameLayout[] frameLayoutArr = this.Q0;
        if (frameLayoutArr != null) {
            for (int i2 = 0; i2 < frameLayoutArr.length; i2++) {
            }
            for (int i3 = 0; i3 < this.T0.length; i3++) {
            }
            for (int i4 = 0; i4 < this.S0.length; i4++) {
            }
            for (int i5 = 0; i5 < this.R0.length; i5++) {
            }
            oie oieVar = this.W;
            oie oieVar2 = this.Y;
            arrayList.add(new eke(this.z0, 0, new Class[]{od2.class}, (Paint) null, new Drawable[]{oieVar, oieVar2}, (dke) null, aje.ob));
            arrayList.add(new eke(this.z0, 0, new Class[]{od2.class}, (Paint) null, new Drawable[]{oieVar, oieVar2}, (dke) null, aje.pb));
            arrayList.add(new eke(this.z0, 0, new Class[]{od2.class}, (Paint) null, new Drawable[]{oieVar, oieVar2}, (dke) null, aje.qb));
            arrayList.add(new eke(this.z0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Hd));
            arrayList.add(new eke(this.z0, 0, new Class[]{od2.class}, (Paint) null, (Drawable[]) null, (dke) null, aje.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((eke) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    @Override
    public final android.view.View createView(android.content.Context r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ple.createView(android.content.Context):android.view.View");
    }

    public final boolean d1(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ple.d1(int):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        w1d w1dVar;
        String str;
        if (i == yv7.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (ahd) objArr[0];
                u1(true);
            }
        } else if (i == yv7.r4) {
            kf9 kf9Var = this.s0;
            if (kf9Var != null) {
                int childCount = kf9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof xi3) {
                        ((xi3) childAt).j0(0, true);
                    }
                }
            }
        } else if (i == yv7.s4) {
            qke qkeVar = this.z0;
            if (qkeVar != null) {
                qkeVar.n1();
            }
        } else if (i == yv7.I4) {
            if (this.y0 != null) {
                o1(true);
            }
        } else if (i == yv7.o4) {
            Object obj = this.G1;
            if (obj instanceof rtf) {
                rtf rtfVar = (rtf) obj;
                if (rtfVar.a == null) {
                    rtfVar.a = (String) objArr[0];
                }
            }
        } else {
            long j = 0;
            if (i == yv7.n4) {
                ArrayList arrayList = (ArrayList) objArr[0];
                this.Z0.clear();
                HashMap hashMap = this.a1;
                hashMap.clear();
                int size = arrayList.size();
                boolean z = false;
                for (int i4 = 0; i4 < size; i4++) {
                    s1d s1dVar = (s1d) arrayList.get(i4);
                    if ((s1dVar instanceof w1d) && s1dVar.pattern) {
                        TLRPC.Document document = s1dVar.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(s1dVar);
                            hashMap.put(Long.valueOf(s1dVar.document.id), s1dVar);
                        }
                        yie yieVar = this.w;
                        if (yieVar != null && (str = yieVar.o) != null && str.equals(s1dVar.slug)) {
                            this.b1 = (w1d) s1dVar;
                            o1(false);
                            w1();
                        } else if (yieVar == null) {
                            w1d w1dVar2 = this.b1;
                            if (w1dVar2 != null) {
                                String str2 = w1dVar2.slug;
                                if (str2 != null) {
                                    if (!str2.equals(s1dVar.slug)) {
                                    }
                                }
                            }
                        }
                        z = true;
                    }
                }
                if (!z && (w1dVar = this.b1) != null) {
                    this.Z0.add(0, w1dVar);
                }
                nle nleVar = this.V0;
                if (nleVar != null) {
                    nleVar.f();
                }
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    s1d s1dVar2 = (s1d) arrayList.get(i5);
                    if (s1dVar2 instanceof w1d) {
                        j = sy6.s(j, s1dVar2.id);
                    }
                }
                ?? tLMethod = new TLMethod();
                tLMethod.hash = j;
                ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new oke(this, (byte) 1)), this.classGuid);
            } else if (i == yv7.D5 && this.O1 != 0) {
                finishFragment();
            }
        }
    }

    public boolean e1() {
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && jr5Var.getBottomSheet() != null) {
            return true;
        }
        return false;
    }

    public final void f1() {
        float f;
        th8 th8Var = this.V1;
        if (th8Var != null) {
            th8Var.invalidate();
        }
        FrameLayout frameLayout = this.D0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.D0.getChildAt(i).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.E0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i2 = 0; i2 < childCount2; i2++) {
                this.E0.getChildAt(i2).invalidate();
            }
        }
        if (this.O0 != null) {
            int i3 = 0;
            while (true) {
                vsf[] vsfVarArr = this.O0;
                if (i3 >= vsfVarArr.length) {
                    break;
                }
                vsf vsfVar = vsfVarArr[i3];
                if (vsfVar != null) {
                    if (this.R1) {
                        f = this.s1 * this.t1;
                    } else {
                        f = 0.0f;
                    }
                    vsfVar.setDimAmount(f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof om1) {
                    q1((om1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof om1) {
                    q1((om1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        hle hleVar = this.E1;
        if (hleVar != null) {
            hleVar.invalidate();
        }
        hle hleVar2 = this.F1;
        if (hleVar2 != null) {
            hleVar2.invalidate();
        }
        ske skeVar = this.H0;
        if (skeVar != null) {
            skeVar.invalidate();
        }
    }

    public final void g1(ji1 ji1Var) {
        if (getParentActivity() == null) {
            return;
        }
        gb6 gb6Var = new gb6(23, this.currentAccount, this.a, getParentActivity(), this);
        gb6Var.n1(ji1Var);
        gb6Var.m1(this.a2, true);
        gb6Var.o1(this.O1);
        if (!e1()) {
            gb6Var.K2 = new ike(this, (byte) 1);
        }
        showDialog(gb6Var);
    }

    @Override
    public final int getObserverTag() {
        return this.y1;
    }

    @Override
    public final wie getResourceProvider() {
        return this.a;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        if (this.Q1) {
            return c1();
        }
        return super.getThemeDescriptions();
    }

    public final void h1() {
        yie i;
        zie zieVar = aje.M;
        if (zieVar == null) {
            return;
        }
        int i2 = zieVar.d0;
        if (i2 >= 0) {
            i = (yie) zieVar.e0.get(i2);
        } else {
            i = zieVar.i(false);
        }
        if (this.w != null) {
            j1();
            aje.y1(this.j0, true, false, false, false, false);
            if (aje.M != null) {
                aje.O = false;
                aje.P = false;
                aje.M = null;
            }
            aje.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            zie zieVar2 = this.j0;
            aje.r(file, zieVar2.a, zieVar2.J, false);
            gj7.w1(this.j0.I).P4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            yv7.e().k(yv7.y4, zieVar, i, Boolean.valueOf(this.m0));
        }
        aje.M1(eVar);
    }

    public final void i1(TLObject tLObject) {
        w1d w1dVar;
        String str;
        boolean z = tLObject instanceof r4d;
        yie yieVar = this.w;
        if (z) {
            r4d r4dVar = (r4d) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = r4dVar.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (r4dVar.wallpapers.get(i) instanceof w1d) {
                    w1d w1dVar2 = (w1d) r4dVar.wallpapers.get(i);
                    if (w1dVar2.pattern) {
                        TLRPC.Document document = w1dVar2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(w1dVar2);
                            hashMap.put(Long.valueOf(w1dVar2.document.id), w1dVar2);
                        }
                        if (yieVar != null && (str = yieVar.o) != null && str.equals(w1dVar2.slug)) {
                            this.b1 = w1dVar2;
                            o1(false);
                            w1();
                        } else if (yieVar == null) {
                            w1d w1dVar3 = this.b1;
                            if (w1dVar3 != null) {
                                String str2 = w1dVar3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(w1dVar2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (w1dVar = this.b1) != null) {
                this.Z0.add(0, w1dVar);
            }
            nle nleVar = this.V0;
            if (nleVar != null) {
                nleVar.f();
            }
            xl7.b0(this.currentAccount).u1(1, r4dVar.wallpapers);
        }
        if (this.b1 == null && yieVar != null && !TextUtils.isEmpty(yieVar.o)) {
            ?? tLMethod = new TLMethod();
            ?? tLObject2 = new TLObject();
            tLObject2.slug = yieVar.o;
            tLMethod.wallpaper = tLObject2;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new oke(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b == 2) {
            if (this.f2 && motionEvent != null) {
                if (motionEvent.getY() > a.getCurrentActionBarHeight() + nm.m) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void j1() {
        w1d w1dVar;
        yie yieVar = this.w;
        if (yieVar != null && !TextUtils.isEmpty(yieVar.o) && (w1dVar = this.b1) != null && w1dVar.document != null) {
            try {
                og4.I(this.currentAccount);
                etf.e(cp5.c(yieVar.o), new hgb(og4.M(this.b1.document, null, true, true), (byte) 3));
            } catch (Throwable th) {
                tg4.g(th, true);
            }
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        yie yieVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (getParentActivity() != null && this.n != i && this.w1 == null && (yieVar = this.w) != null) {
            if (z && i == 2 && (aje.c1() || yieVar.j == 4294967296L)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = ki6.M0(2131752493, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                if (aje.c1() && (!aje.c1() || aje.I.m0.d == 0)) {
                    zeVar.X = ki6.M0(2131752472, null);
                    alertDialog$Builder.j(ki6.M0(2131752495, null), new kke(this, (byte) 7));
                    alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                } else {
                    zeVar.X = ki6.M0(2131752492, null);
                    alertDialog$Builder.j(ki6.M0(2131745679, null), new kke(this, (byte) 5));
                    alertDialog$Builder.g(ki6.M0(2131751694, null), new kke(this, (byte) 6));
                }
                showDialog(zeVar);
                return;
            }
            int i9 = this.n;
            this.n = i;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.h.setText(ki6.M0(2131751937, null));
                        if (yieVar.f != 0) {
                            if (yieVar.h != 0) {
                                i8 = 4;
                            } else if (yieVar.g != 0) {
                                i8 = 3;
                            } else {
                                i8 = 2;
                            }
                        } else {
                            i8 = 1;
                        }
                        q qVar = this.a0;
                        d1(3);
                        qVar.f(2, 4, i8, true);
                        this.a0.e(yieVar.h, 3);
                        this.a0.e(yieVar.g, 2);
                        this.a0.e(yieVar.f, 1);
                        q qVar2 = this.a0;
                        int i10 = yieVar.e;
                        if (i10 == 0) {
                            i10 = yieVar.c;
                        }
                        qVar2.e(i10, 0);
                        this.P0[1].b(0, yieVar.e);
                        this.P0[1].b(1, yieVar.f);
                        this.P0[1].b(2, yieVar.g);
                        this.P0[1].b(3, yieVar.h);
                        if (yieVar.g != 0) {
                            mle mleVar = this.A0;
                            if (i9 == 1) {
                                mleVar.i(0);
                            } else {
                                mleVar.g(0);
                            }
                        } else if (i9 == 2) {
                            this.A0.s(0);
                        }
                        this.z0.C0(0, nm.M(60.0f), null);
                        r1();
                    }
                    i2 = i9;
                } else {
                    this.h.setText(ki6.M0(2131751939, null));
                    int themedColor = getThemedColor(aje.ye);
                    int i11 = aje.ze;
                    if (aje.e1(i11)) {
                        i4 = getThemedColor(i11);
                    } else {
                        i4 = 0;
                    }
                    int i12 = aje.Ae;
                    if (aje.e1(i12)) {
                        i5 = getThemedColor(i12);
                    } else {
                        i5 = 0;
                    }
                    int i13 = aje.Be;
                    if (aje.e1(i13)) {
                        i6 = getThemedColor(i13);
                    } else {
                        i6 = 0;
                    }
                    long j = yieVar.k;
                    int i14 = (int) j;
                    if (i14 == 0 && j != 0) {
                        i4 = 0;
                    }
                    long j2 = yieVar.l;
                    int i15 = (int) j2;
                    if (i15 == 0 && j2 != 0) {
                        i5 = 0;
                    }
                    long j3 = yieVar.m;
                    int i16 = (int) j3;
                    if (i16 == 0 && j3 != 0) {
                        i6 = 0;
                    }
                    int i17 = (int) yieVar.j;
                    if (i14 == 0 && i4 == 0) {
                        i7 = 1;
                    } else if (i16 == 0 && i6 == 0) {
                        if (i15 == 0 && i5 == 0) {
                            i7 = 2;
                        } else {
                            i7 = 3;
                        }
                    } else {
                        i7 = 4;
                    }
                    q qVar3 = this.a0;
                    d1(2);
                    qVar3.f(2, 4, i7, false);
                    q qVar4 = this.a0;
                    if (i16 == 0) {
                        i16 = i6;
                    }
                    qVar4.e(i16, 3);
                    q qVar5 = this.a0;
                    if (i15 == 0) {
                        i15 = i5;
                    }
                    qVar5.e(i15, 2);
                    q qVar6 = this.a0;
                    if (i14 == 0) {
                        i14 = i4;
                    }
                    qVar6.e(i14, 1);
                    q qVar7 = this.a0;
                    if (i17 != 0) {
                        themedColor = i17;
                    }
                    qVar7.e(themedColor, 0);
                    i2 = i9;
                    if (i2 != 1 && yieVar.g != 0) {
                        this.A0.g(0);
                    } else {
                        this.A0.i(0);
                    }
                    this.z0.C0(0, nm.M(60.0f), null);
                }
            } else {
                i2 = i9;
                this.h.setText(ki6.M0(2131751938, null));
                if (yieVar.d != 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                q qVar8 = this.a0;
                d1(1);
                qVar8.f(1, 2, i3, false);
                this.a0.e(yieVar.c, 0);
                int i18 = yieVar.d;
                if (i18 != 0) {
                    this.a0.e(i18, 1);
                }
                if (i2 == 2 || (i2 == 3 && yieVar.g != 0)) {
                    this.A0.s(0);
                }
            }
            if (i != 1 && i != 3) {
                this.a0.setMinBrightness(0.0f);
                this.a0.setMaxBrightness(1.0f);
                return;
            }
            if (i2 == 2 && this.Q0[1].getVisibility() == 0) {
                s1(0, true, true);
            }
            if (i == 1) {
                boolean o = this.j0.o();
                q qVar9 = this.a0;
                if (o) {
                    qVar9.setMinBrightness(0.2f);
                    return;
                }
                qVar9.setMinBrightness(0.05f);
                this.a0.setMaxBrightness(0.8f);
                return;
            }
            this.a0.setMinBrightness(0.0f);
            this.a0.setMaxBrightness(1.0f);
        }
    }

    public final void m1(int i) {
        w1d w1dVar;
        if (i >= 0 && i < this.Z0.size()) {
            w1dVar = (w1d) this.Z0.get(i);
        } else {
            w1dVar = this.d1;
        }
        w1d w1dVar2 = w1dVar;
        if (w1dVar2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h2.cancel();
        }
        gle[] gleVarArr = this.B0;
        gle gleVar = gleVarArr[0];
        gle gleVar2 = gleVarArr[1];
        gleVarArr[0] = gleVar2;
        gleVarArr[1] = gleVar;
        this.y0.removeView(gleVar2);
        this.y0.addView(gleVarArr[0], this.y0.indexOfChild(gleVarArr[1]) + 1);
        gle gleVar3 = gleVarArr[0];
        this.C0 = gleVar3;
        gleVar3.setBackground(gleVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        z1(false);
        x1();
        gleVarArr[1].setVisibility(0);
        gleVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new bg0(this, (byte) 14));
        this.h2.addListener(new zke(this, (byte) 0));
        this.h2.setInterpolator(h63.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().X(yt5.b(w1dVar2.document), this.L1, null, null, null, w1dVar2.document.size, "jpg", w1dVar2, 1);
        this.C0.f();
        this.b1 = w1dVar2;
        this.J1 = this.O0[2].w;
        w1();
    }

    public final void n1(int i, int i2, boolean z) {
        wn7 wn7Var;
        if (i2 == 0) {
            this.e1 = i;
        } else if (i2 == 1) {
            this.g1 = i;
        } else if (i2 == 2) {
            this.h1 = i;
        } else if (i2 == 3) {
            this.i1 = i;
        }
        z1(z);
        if (this.O0 != null) {
            int i3 = 0;
            while (true) {
                vsf[] vsfVarArr = this.O0;
                if (i3 >= vsfVarArr.length) {
                    break;
                }
                vsf vsfVar = vsfVarArr[i3];
                if (vsfVar != null) {
                    vsfVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && aje.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof wn7) {
                wn7Var = (wn7) background;
            } else {
                wn7Var = new wn7();
                wn7Var.t(this.C0);
                if (this.I1) {
                    wn7Var.p(false);
                }
            }
            wn7 wn7Var2 = wn7Var;
            wn7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(wn7Var2);
            this.o1 = wn7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(wf0.c(this.m1), new int[]{this.e1, this.g1}));
            int X0 = nm.X0(nm.y0(this.e1, this.g1), false);
            this.p1 = X0;
            this.o1 = X0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int X02 = nm.X0(this.e1, false);
            this.p1 = X02;
            this.o1 = X02;
        }
        int i4 = aje.Wc;
        boolean e1 = aje.e1(i4);
        wke wkeVar = this.a;
        if (e1 && !(this.C0.getBackground() instanceof wn7)) {
            if (aje.r0() instanceof wn7) {
                getThemedColor(i4);
                wkeVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
            }
        } else {
            wkeVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            cke.s(imageView, aje.Tc, wkeVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            cke.s(imageView2, aje.Tc, wkeVar, PorterDuff.Mode.MULTIPLY);
        }
        gle gleVar = this.C0;
        if (gleVar != null) {
            gleVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (aje.I.o() && (this.C0.getBackground() instanceof wn7)) {
                s01 s01Var = this.Y0;
                if (s01Var != null) {
                    s01Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().U(((wn7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().U(null);
                s01 s01Var2 = this.Y0;
                if (s01Var2 != null) {
                    s01Var2.setTwoSided(false);
                }
            }
            s01 s01Var3 = this.Y0;
            if (s01Var3 != null) {
                s01Var3.setProgress(this.q1);
            }
        }
        qke qkeVar = this.z0;
        if (qkeVar != null) {
            qkeVar.n1();
        }
        FrameLayout frameLayout = this.D0;
        if (frameLayout != null) {
            int childCount = frameLayout.getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                this.D0.getChildAt(i5).invalidate();
            }
        }
        FrameLayout frameLayout2 = this.E0;
        if (frameLayout2 != null) {
            int childCount2 = frameLayout2.getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                this.E0.getChildAt(i6).invalidate();
            }
        }
    }

    public final void o1(boolean r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ple.o1(boolean):void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (!Z0(z)) {
            return false;
        }
        X0(true);
        return super.onBackPressed(z);
    }

    @Override
    public final void onBottomSheetCreated() {
        super.onBottomSheetCreated();
        jr5 jr5Var = this.parentLayout;
        if (jr5Var != null && jr5Var.getBottomSheet() != null) {
            this.parentLayout.getBottomSheet().E(getThemedColor(aje.b5));
            if (this.b == 2 && this.O1 != 0) {
                this.parentLayout.getBottomSheet().u0(-16777216);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        yv7.f(this.currentAccount).b(this, yv7.v3);
        yv7.e().b(this, yv7.r4);
        yv7.e().b(this, yv7.s4);
        getNotificationCenter().b(this, yv7.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            yv7.e().b(this, yv7.I4);
        }
        if (b == 2 || b == 1) {
            aje.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = aje.f0;
        } else {
            Point point = nm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / nm.p));
            sb.append("_");
            this.L1 = emb.k(sb, (int) (max / nm.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            yv7.e().b(this, yv7.o4);
            yv7.e().b(this, yv7.n4);
            this.y1 = au3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                xl7.b0(this.currentAccount).p0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        yv7.f(this.currentAccount).n(this, yv7.v3);
        yv7.e().n(this, yv7.r4);
        yv7.e().n(this, yv7.s4);
        getNotificationCenter().n(this, yv7.D5);
        i8a i8aVar = this.p0;
        if (i8aVar != null && this.V != null) {
            i8aVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            nm.h3(new u0b((byte) 8));
        }
        int i = yv7.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            yv7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            yv7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            yv7.e().n(this, yv7.o4);
            yv7.e().n(this, yv7.n4);
        }
        super.onFragmentDestroy();
        Y0(null);
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.J1) {
            this.A1.b(false);
        }
        aje.b = false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        m82 m82Var = this.t0;
        if (m82Var != null) {
            m82Var.f();
        }
        mle mleVar = this.A0;
        if (mleVar != null) {
            mleVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        aje.b = true;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                dff dffVar = this.o0;
                if (dffVar != null) {
                    nm.B3(dffVar, getThemedColor(aje.m8));
                }
                s01 s01Var = this.Y0;
                if (s01Var != null) {
                    s01Var.setOuterColor(getThemedColor(aje.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                tg4.g(e, true);
            }
        } catch (Exception e2) {
            tg4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (!z && this.b == 2) {
            this.a.k(null, null, null);
            yv7.e().k(yv7.I4, new Object[0]);
        }
    }

    public final void p1(long j) {
        boolean z;
        this.O1 = j;
        if (j != 0 && j != getUserConfig().e()) {
            z = false;
        } else {
            z = true;
        }
        this.P1 = z;
    }

    public final void q1(om1 om1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        aha ahaVar = this.a.c.a[0];
        Bitmap bitmap = ahaVar.g;
        float f2 = 0.0f;
        if (bitmap != null && ahaVar.h == null) {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        } else {
            f = this.c2 + 0.0f;
        }
        float y = om1Var.getY() - ((-this.C0.N) + 0.0f);
        int measuredHeight = this.C0.getMeasuredHeight();
        if (this.R1) {
            f2 = this.s1 * this.t1;
        }
        om1Var.g0(y, f, f2, measuredHeight);
    }

    public final void r1() {
        if (this.y0 != null && this.P0 != null && this.w.g != 0) {
            SharedPreferences g1 = gj7.g1();
            if (!g1.getBoolean("bganimationhint", false)) {
                if (this.F0 == null) {
                    zm5 zm5Var = new zm5(getParentActivity(), 8);
                    this.F0 = zm5Var;
                    zm5Var.setShowingDuration(5000L);
                    this.F0.setAlpha(0.0f);
                    this.F0.setVisibility(4);
                    this.F0.setText(ki6.M0(2131753705, null));
                    this.F0.setExtraTranslationY(nm.M(6.0f));
                    this.p0.addView(this.F0, nqh.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                }
                nm.i3(new oeb(this, g1, (byte) 25), 500L);
            }
        }
    }

    public final void s1(int i, boolean z, boolean z2) {
        boolean z3;
        char c;
        char c2;
        FrameLayout frameLayout;
        float f;
        int i2;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        FrameLayout frameLayout2;
        int i4;
        float f7;
        FrameLayout frameLayout3;
        float f8;
        float f9;
        float f10;
        int i5;
        int i6;
        int i7;
        char c3 = 0;
        if (z && i == 1 && this.b1 != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        byte b = this.b;
        if (z) {
            if (i == 0) {
                if (b == 2) {
                    this.f1 = this.e1;
                    int i8 = this.g1;
                    this.j1 = i8;
                    int i9 = this.h1;
                    this.k1 = i9;
                    int i10 = this.i1;
                    this.l1 = i10;
                    this.n1 = this.T;
                    if (i10 != 0) {
                        i7 = 4;
                    } else if (i9 != 0) {
                        i7 = 3;
                    } else if (i8 != 0) {
                        i7 = 2;
                    } else {
                        i7 = 1;
                    }
                    this.a0.f(0, 4, i7, false);
                    this.a0.e(this.i1, 3);
                    this.a0.e(this.h1, 2);
                    this.a0.e(this.g1, 1);
                    this.a0.e(this.e1, 0);
                }
            } else {
                this.c1 = this.b1;
                this.r1 = this.q1;
                this.V0.f();
                ArrayList arrayList = this.Z0;
                if (arrayList != null) {
                    w1d w1dVar = this.b1;
                    if (w1dVar == null) {
                        i6 = 0;
                    } else {
                        int indexOf = arrayList.indexOf(w1dVar);
                        if (b == 2) {
                            i5 = 1;
                        } else {
                            i5 = 0;
                        }
                        i6 = indexOf + i5;
                    }
                    this.W0.g1(i6, (this.U0.getMeasuredWidth() - nm.M(124.0f)) / 2);
                }
            }
        }
        if (b == 1 || b == 2) {
            vsf[] vsfVarArr = this.O0;
            if (z3) {
                c = 2;
            } else {
                c = 0;
            }
            vsfVarArr[c].setVisibility(0);
        }
        if (i == 1) {
            s01 s01Var = this.Y0;
            if (!s01Var.Q) {
                float f11 = this.q1;
                if (f11 < 0.0f) {
                    float f12 = -f11;
                    this.q1 = f12;
                    s01Var.setProgress(f12);
                }
            }
        }
        int i11 = 58;
        float f13 = 1.0f;
        FrameLayout[] frameLayoutArr = this.Q0;
        if (z2) {
            this.w1 = new AnimatorSet();
            ArrayList arrayList2 = new ArrayList();
            if (i == 0) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            if (z) {
                frameLayoutArr[i].setVisibility(0);
                if (b == 1) {
                    qke qkeVar = this.z0;
                    Property property = View.TRANSLATION_Y;
                    if (i == 1) {
                        f8 = -nm.M(21.0f);
                    } else {
                        f8 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(qkeVar, property, f8));
                    vsf vsfVar = this.O0[2];
                    Property property2 = View.ALPHA;
                    if (z3) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(vsfVar, property2, f9));
                    vsf vsfVar2 = this.O0[0];
                    if (z3) {
                        f10 = 0.0f;
                    } else {
                        f10 = 1.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(vsfVar2, property2, f10));
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property2, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property2, 0.0f));
                    }
                    nm.x1(this.a0.I[1]);
                } else if (b == 2) {
                    qke qkeVar2 = this.z0;
                    Property property3 = View.TRANSLATION_Y;
                    int i12 = -frameLayoutArr[i].getMeasuredHeight();
                    if (this.F1 == null) {
                        i11 = 0;
                    }
                    int M = nm.M(i11 + 72) + i12;
                    if (e1()) {
                        i4 = nm.n;
                    } else {
                        i4 = 0;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(qkeVar2, property3, M + i4));
                    vsf vsfVar3 = this.O0[2];
                    Property property4 = View.ALPHA;
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(vsfVar3, property4, f7));
                    vsf vsfVar4 = this.O0[0];
                    if (z3) {
                        f13 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(vsfVar4, property4, f13));
                    if (frameLayoutArr[i3].getVisibility() == 0) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property4, 0.0f));
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property4, 0.0f, 1.0f));
                        frameLayoutArr[i].setTranslationY(0.0f);
                    } else {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property3, frameLayout3.getMeasuredHeight(), 0.0f));
                    }
                } else {
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], View.ALPHA, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], View.ALPHA, 0.0f));
                    }
                    nm.x1(this.a0.I[1]);
                }
            } else {
                qke qkeVar3 = this.z0;
                Property property5 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(qkeVar3, property5, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property5, frameLayout2.getMeasuredHeight()));
                vsf vsfVar5 = this.O0[0];
                Property property6 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(vsfVar5, property6, 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], property6, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.C0, property6, 1.0f));
            }
            this.w1.playTogether(arrayList2);
            this.w1.addListener(new ale(this, z, i3, i, z3));
            this.w1.setInterpolator(h63.g);
            this.w1.setDuration(200L);
            this.w1.start();
            return;
        }
        if (i == 0) {
            c2 = 1;
        } else {
            c2 = 0;
        }
        if (z) {
            frameLayoutArr[i].setVisibility(0);
            if (b == 1) {
                qke qkeVar4 = this.z0;
                if (i == 1) {
                    f4 = -nm.M(21.0f);
                } else {
                    f4 = 0.0f;
                }
                qkeVar4.setTranslationY(f4);
                vsf vsfVar6 = this.O0[2];
                if (z3) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                vsfVar6.setAlpha(f5);
                vsf vsfVar7 = this.O0[0];
                if (z3) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                vsfVar7.setAlpha(f6);
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                nm.x1(this.a0.I[1]);
            } else if (b == 2) {
                qke qkeVar5 = this.z0;
                if (i == 0) {
                    f = 343.0f;
                } else {
                    f = 316.0f;
                }
                int i13 = -nm.M(f);
                if (this.F1 == null) {
                    i11 = 0;
                }
                int M2 = nm.M(i11 + 72) + i13;
                if (e1()) {
                    i2 = nm.n;
                } else {
                    i2 = 0;
                }
                qkeVar5.setTranslationY(M2 + i2);
                vsf vsfVar8 = this.O0[2];
                if (z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                vsfVar8.setAlpha(f2);
                vsf vsfVar9 = this.O0[0];
                if (z3) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                vsfVar9.setAlpha(f3);
                if (frameLayoutArr[c2].getVisibility() == 0) {
                    frameLayoutArr[c2].setAlpha(0.0f);
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[i].setTranslationY(0.0f);
                } else {
                    frameLayoutArr[i].setTranslationY(0.0f);
                }
            } else {
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                nm.x1(this.a0.I[1]);
            }
        } else {
            this.z0.setTranslationY(0.0f);
            frameLayoutArr[i].setTranslationY(frameLayout.getMeasuredHeight());
            this.O0[0].setAlpha(1.0f);
            this.O0[2].setAlpha(1.0f);
            this.C0.setAlpha(1.0f);
        }
        if (z) {
            if (frameLayoutArr[c2].getVisibility() == 0) {
                frameLayoutArr[c2].setAlpha(1.0f);
                frameLayoutArr[c2].setVisibility(4);
            }
        } else {
            frameLayoutArr[i].setVisibility(4);
        }
        if (b != 1 && b != 2) {
            if (i == 1) {
                frameLayoutArr[c2].setAlpha(0.0f);
                return;
            }
            return;
        }
        vsf[] vsfVarArr2 = this.O0;
        if (!z3) {
            c3 = 2;
        }
        vsfVarArr2[c3].setVisibility(4);
    }

    @Override
    public final void setResourceProvider(wie wieVar) {
        this.a.a = wieVar;
    }

    public final void t1() {
        Window window;
        if (this.m2 != null) {
            return;
        }
        if (e1()) {
            window = this.parentLayout.getBottomSheet().getWindow();
        } else {
            window = getParentActivity().getWindow();
        }
        FrameLayout frameLayout = (FrameLayout) window.getDecorView();
        Bitmap createBitmap = Bitmap.createBitmap(frameLayout.getWidth(), frameLayout.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        this.T1.setAlpha(0.0f);
        frameLayout.draw(canvas);
        this.T1.setAlpha(1.0f);
        Paint paint = new Paint(1);
        paint.setColor(-16777216);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        int[] iArr = new int[2];
        this.T1.getLocationInWindow(iArr);
        float f = iArr[0];
        float f2 = iArr[1];
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + nm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ti1 ti1Var = new ti1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = ti1Var;
        ti1Var.setOnTouchListener(new q52((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new ui1(this, (byte) 3));
        this.o2.addListener(new zke(this, (byte) 6));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(sw3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        nm.h3(new ike(this, (byte) 2));
    }

    public final void u1(boolean z) {
        int i = (this.O1 > 0L ? 1 : (this.O1 == 0L ? 0 : -1));
        if (i > 0) {
            this.E1.c(ki6.M0(2131754165, null));
        } else if (i < 0) {
            tub O0 = getMessagesController().O0(Long.valueOf(-this.O1));
            hle hleVar = this.E1;
            if (O0 != null) {
                hleVar.c(ki6.a0(null, null, 2131754166, O0.title));
                ahd ahdVar = this.a2;
                if (ahdVar != null && ahdVar.level < b1()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                    so2 so2Var = this.v1;
                    if (so2Var == null) {
                        so2Var = new so2(2131231990, 0);
                        this.v1 = so2Var;
                        so2Var.n = 1;
                    }
                    spannableStringBuilder.setSpan(so2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) ki6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
                    this.E1.b(spannableStringBuilder, z);
                    return;
                }
                ahd ahdVar2 = this.a2;
                if (ahdVar2 == null) {
                    if (this.O1 < 0 && !this.Y1 && !this.Z1 && ahdVar2 == null) {
                        this.Y1 = true;
                        getMessagesController().I0().a(this.O1, new lke(this, (byte) 1));
                        return;
                    }
                    return;
                }
                this.E1.b(null, z);
                return;
            }
            hleVar.c(ki6.a0(null, null, 2131754166, ki6.M0(2131754900, null).toLowerCase()));
        } else {
            this.E1.c(ki6.M0(2131754167, null));
        }
    }

    public final void v1() {
        if (this.K1 && this.B1 == null) {
            Bitmap bitmap = this.H1;
            if (bitmap != null) {
                this.C1 = bitmap;
                this.B1 = Utilities.e(bitmap);
            } else {
                ImageReceiver imageReceiver = this.C0.getImageReceiver();
                if (imageReceiver.D() || imageReceiver.q0 != null) {
                    this.C1 = imageReceiver.m();
                    this.B1 = Utilities.e(imageReceiver.m());
                }
            }
        }
        if (this.K1) {
            Bitmap bitmap2 = this.B1;
            if (bitmap2 != null) {
                this.C0.setImageBitmap(bitmap2);
                return;
            }
            return;
        }
        o1(false);
    }

    public final void w1() {
        long j;
        String str;
        File file;
        float f;
        FrameLayout frameLayout;
        float f2;
        int i;
        Object obj = this.b1;
        if (obj == null) {
            obj = this.G1;
        }
        if (!(obj instanceof w1d)) {
            if (obj instanceof yu6) {
                yu6 yu6Var = (yu6) obj;
                TLRPC.Photo photo = yu6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize y = og4.y(photo.sizes, this.M1, true, null, false);
                    og4.I(this.currentAccount);
                    file = og4.M(y, null, true, true);
                    str = og4.t(null, y);
                    i = y.size;
                } else {
                    file = xt5.w(yu6Var.C);
                    str = file.getName();
                    i = yu6Var.G;
                }
                j = i;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
            } else {
                return;
            }
        } else {
            w1d w1dVar = (w1d) obj;
            String t = og4.t(null, w1dVar.document);
            if (!TextUtils.isEmpty(t)) {
                og4.I(this.currentAccount);
                File M = og4.M(w1dVar.document, null, true, true);
                j = w1dVar.document.size;
                str = t;
                file = M;
            } else {
                return;
            }
        }
        boolean exists = file.exists();
        int i2 = this.currentAccount;
        byte b = this.b;
        if (exists) {
            au3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j != 0 && this.O1 == 0) {
                    this.x0.setSubtitle(nm.j0(j, false, false));
                } else {
                    this.x0.setSubtitle(null);
                }
            }
        } else {
            au3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(ki6.M0(2131748417, null));
            }
            this.C0.invalidate();
        }
        float f3 = 0.5f;
        if (this.b1 == null && (frameLayout = this.D0) != null) {
            if (exists) {
                f2 = 1.0f;
            } else {
                f2 = 0.5f;
            }
            frameLayout.setAlpha(f2);
        }
        if (b == 0) {
            this.h0.setEnabled(exists);
            TextView textView = this.h0;
            if (exists) {
                f3 = 1.0f;
            }
            textView.setAlpha(f3);
        } else if (b == 2) {
            this.H0.setEnabled(exists);
            hle hleVar = this.E1;
            if (hleVar != null) {
                if (exists) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                hleVar.setAlpha(f);
            }
            hle hleVar2 = this.F1;
            if (hleVar2 != null) {
                if (exists) {
                    f3 = 1.0f;
                }
                hleVar2.setAlpha(f3);
            }
        } else {
            this.f.setEnabled(exists);
            r7 r7Var = this.f;
            if (exists) {
                f3 = 1.0f;
            }
            r7Var.setAlpha(f3);
        }
    }

    public final void x1() {
        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
        this.C0.invalidate();
        this.U0.n1();
        if (this.q1 >= 0.0f) {
            this.C0.getImageReceiver().U(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.C0.getImageReceiver().O(null);
            }
            if (this.C0.getBackground() instanceof wn7) {
                this.C0.getImageReceiver().U(((wn7) this.C0.getBackground()).h);
            }
        }
        this.a.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        f1();
    }

    public final void y1() {
        char c;
        float f;
        boolean z;
        boolean z2;
        float f2;
        float f3 = 1.0f;
        float f4 = 0.0f;
        byte b = this.b;
        if (b != 1 && b != 2) {
            boolean isEnabled = this.O0[0].isEnabled();
            w1d w1dVar = this.b1;
            if (w1dVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEnabled == z) {
                return;
            }
            if (w1dVar == null) {
                this.O0[0].a(false, true);
            }
            vsf vsfVar = this.O0[0];
            if (this.b1 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            vsfVar.setEnabled(z2);
            if (this.b1 != null) {
                this.O0[0].setVisibility(0);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            int M = (nm.M(9.0f) + ((FrameLayout.LayoutParams) this.O0[1].getLayoutParams()).width) / 2;
            vsf vsfVar2 = this.O0[0];
            Property property = View.ALPHA;
            if (this.b1 == null) {
                f3 = 0.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(vsfVar2, property, f3));
            vsf vsfVar3 = this.O0[0];
            Property property2 = View.TRANSLATION_X;
            if (this.b1 != null) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(vsfVar3, property2, f2));
            vsf vsfVar4 = this.O0[1];
            if (this.b1 == null) {
                f4 = -M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(vsfVar4, property2, f4));
            animatorSet.setInterpolator(h63.g);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new zke(this, (byte) 2));
            animatorSet.start();
            return;
        }
        if (this.b1 == null && (this.G1 instanceof qtf)) {
            this.O0[2].a(false, true);
        }
        vsf[] vsfVarArr = this.O0;
        if (this.b1 != null) {
            c = 2;
        } else {
            c = 0;
        }
        vsfVarArr[c].setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        vsf vsfVar5 = this.O0[2];
        Property property3 = View.ALPHA;
        if (this.b1 != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(vsfVar5, property3, f);
        vsf vsfVar6 = this.O0[0];
        if (this.b1 != null) {
            f3 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(vsfVar6, property3, f3));
        animatorSet2.addListener(new zke(this, (byte) 1));
        animatorSet2.setInterpolator(h63.g);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }

    public final void z1(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ple.z1(boolean):void");
    }

    @Override
    public final void j(long j, long j2) {
    }

    @Override
    public final void n(long j, long j2) {
    }

    public ple(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new wke(this);
        this.d = true;
        this.n = 1;
        oie oieVar = new oie(this, 0, false);
        this.W = oieVar;
        oie oieVar2 = new oie(this, 0, true);
        this.X = oieVar2;
        oie oieVar3 = new oie(this, 1, false);
        this.Y = oieVar3;
        oie oieVar4 = new oie(this, 1, true);
        this.Z = oieVar4;
        this.c0 = -1;
        this.d0 = new ike(this, (byte) 0);
        this.B0 = new gle[2];
        this.Q0 = new FrameLayout[2];
        this.R0 = new TextView[2];
        this.S0 = new TextView[2];
        this.T0 = new FrameLayout[2];
        this.a1 = new HashMap();
        this.q1 = 0.5f;
        this.s1 = 0.0f;
        this.x1 = PorterDuff.Mode.SRC_IN;
        this.D1 = 1.0f;
        this.L1 = "640_360";
        this.M1 = 1920;
        this.P1 = true;
        this.X1 = new j05(getParentActivity(), new afe(this, (byte) 1));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof qtf) {
            qtf qtfVar = (qtf) obj;
            this.J1 = qtfVar.i;
            w1d w1dVar = qtfVar.g;
            this.b1 = w1dVar;
            if (w1dVar != null) {
                float f = qtfVar.h;
                this.q1 = f;
                if (f < 0.0f && !aje.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        oieVar.v = true;
        oieVar3.v = true;
        oieVar2.v = true;
        oieVar4.v = true;
    }

    public ple(zie zieVar) {
        this(zieVar, false, 0, false, false);
    }
}
