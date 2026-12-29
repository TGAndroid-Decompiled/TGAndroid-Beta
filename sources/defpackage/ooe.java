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
public class ooe extends e implements zt3, ax7 {
    public loe A0;
    public dxf A1;
    public final foe[] B0;
    public Bitmap B1;
    public foe C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public goe E1;
    public bn5 F0;
    public goe F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public rne H0;
    public Bitmap H1;
    public final int I;
    public tne I0;
    public boolean I1;
    public final int J;
    public tne J0;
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
    public noe N1;
    public final long O;
    public pwf[] O0;
    public long O1;
    public final long P;
    public pwf[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public ic9 S1;
    public final int T;
    public final FrameLayout[] T0;
    public r7 T1;
    public long U;
    public ome U0;
    public ValueAnimator U1;
    public fc5 V;
    public moe V0;
    public lj8 V1;
    public final mle W;
    public xb6 W0;
    public sne W1;
    public final mle X;
    public bm5 X0;
    public final k05 X1;
    public final mle Y;
    public t01 Y0;
    public boolean Y1;
    public final mle Z;
    public ArrayList Z0;
    public boolean Z1;
    public final vne a;
    public q a0;
    public final HashMap a1;
    public ujd a2;
    public final byte b;
    public int b0;
    public q4d b1;
    public float b2;
    public Scroller c;
    public int c0;
    public q4d c1;
    public float c2;
    public final boolean d;
    public final Runnable d0;
    public q4d d1;
    public float d2;
    public w62 e;
    public boolean e0;
    public int e1;
    public float e2;
    public r7 f;
    public u91 f0;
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
    public final xle j0;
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
    public ui1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public ajf o0;
    public int o1;
    public ValueAnimator o2;
    public daa p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public ch9 s0;
    public float s1;
    public n82 t0;
    public float t1;
    public ru4 u0;
    public hoe u1;
    public dc7 v0;
    public to2 v1;
    public final wle w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public k7 y0;
    public int y1;
    public pne z0;
    public sf0 z1;

    public ooe(xle xleVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        wle i2;
        this.a = new vne(this);
        this.d = true;
        this.n = 1;
        mle mleVar = new mle(this, 0, false);
        this.W = mleVar;
        mle mleVar2 = new mle(this, 0, true);
        this.X = mleVar2;
        mle mleVar3 = new mle(this, 1, false);
        this.Y = mleVar3;
        mle mleVar4 = new mle(this, 1, true);
        this.Z = mleVar4;
        this.c0 = -1;
        this.d0 = new gne(this, (byte) 0);
        this.B0 = new foe[2];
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
        this.X1 = new k05(getParentActivity(), new whe(this, (byte) 1));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = xleVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = xleVar.i(!z2);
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
            i2 = xleVar.i(false);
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
            yle.M = yle.B0();
            yle.O = true;
            yle.P = true;
            yle.q(xleVar, false, false);
        }
        ex7.e().k(ex7.D4, new Object[0]);
        mleVar.v = true;
        mleVar3.v = true;
        mleVar2.v = true;
        mleVar4.v = true;
    }

    public final void A1(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ooe.A1(boolean):void");
    }

    public final void B1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof cc8) {
                ((cc8) childAt).w(true);
            }
        }
    }

    @Override
    public final void H(boolean z) {
        x1();
    }

    @Override
    public final void T(String str) {
        x1();
    }

    public final void V0() {
        AnimatorSet animatorSet = this.G0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.G0 = animatorSet2;
        boolean z = this.J1;
        foe foeVar = this.C0;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(foeVar, View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(foeVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(i63.g);
        this.G0.addListener(new yne(this, (byte) 3));
        this.G0.start();
    }

    public final void W0(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ooe.W0(boolean):void");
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
        yle.o();
        ex7.e().n(this, ex7.I4);
        wle wleVar = this.w;
        if (b == 1) {
            if (this.l0) {
                wleVar.c = this.y;
                wleVar.d = this.H;
                wleVar.e = this.I;
                wleVar.f = this.J;
                wleVar.g = this.K;
                wleVar.h = this.L;
                wleVar.i = this.M;
                wleVar.j = this.N;
                wleVar.k = this.O;
                wleVar.l = this.P;
                wleVar.m = this.Q;
                wleVar.n = this.T;
                wleVar.o = this.S;
                wleVar.p = this.R;
            }
            yle.y1(this.j0, false, true, false, false, false);
        } else {
            if (wleVar != null) {
                yle.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                xle xleVar = this.j0;
                if (xleVar.b != null && yle.H.get(xleVar.k()) == null) {
                    new File(xleVar.b).delete();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ooe.Z0(boolean):boolean");
    }

    public final void a1() {
        int themedColor;
        w62 w62Var = this.e;
        int i = 0;
        if (w62Var != null) {
            w62Var.J(getThemedColor(yle.A8));
            this.e.P(getThemedColor(yle.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(yle.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        rne rneVar = this.H0;
        if (rneVar != null) {
            rneVar.invalidate();
        }
        if (this.u1 != null) {
            lr5 lr5Var = this.parentLayout;
            if (lr5Var != null && lr5Var.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().E(getThemedColor(yle.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().u0(-16777216);
                }
            } else {
                setNavigationBarColor(getThemedColor(yle.b5));
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                pwf[] pwfVarArr = this.O0;
                if (i2 >= pwfVarArr.length) {
                    break;
                }
                pwf pwfVar = pwfVarArr[i2];
                if (pwfVar != null) {
                    pwfVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                pwf[] pwfVarArr2 = this.P0;
                if (i >= pwfVarArr2.length) {
                    break;
                }
                pwf pwfVar2 = pwfVarArr2[i];
                if (pwfVar2 != null) {
                    pwfVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            ane.X(textView, yle.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        ru4 ru4Var = this.u0;
        if (ru4Var != null) {
            ru4Var.updateColors();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.c5));
        hashSet.add(Integer.valueOf(yle.b5));
        hashSet.add(Integer.valueOf(yle.X6));
        hashSet.add(Integer.valueOf(yle.Yb));
        hashSet.add(Integer.valueOf(yle.Zd));
        hashSet.add(Integer.valueOf(yle.dc));
        hashSet.add(Integer.valueOf(yle.Yd));
        hashSet.add(Integer.valueOf(yle.Qb));
        hashSet.add(Integer.valueOf(yle.Ld));
        hashSet.add(Integer.valueOf(yle.Ob));
        hashSet.add(Integer.valueOf(yle.Jd));
        hashSet.add(Integer.valueOf(yle.Lb));
        hashSet.add(Integer.valueOf(yle.Fd));
        hashSet.add(Integer.valueOf(yle.dd));
        hashSet.add(Integer.valueOf(yle.xb));
        hashSet.add(Integer.valueOf(yle.wb));
        hashSet.add(Integer.valueOf(yle.vb));
        hashSet.add(Integer.valueOf(yle.ub));
        hashSet.add(Integer.valueOf(yle.Qc));
        hashSet.add(Integer.valueOf(yle.Pc));
        hashSet.add(Integer.valueOf(yle.nb));
        hashSet.add(Integer.valueOf(yle.mb));
        hashSet.add(Integer.valueOf(yle.lb));
        hashSet.add(Integer.valueOf(yle.na));
        hashSet.add(Integer.valueOf(yle.Oc));
        hashSet.add(Integer.valueOf(yle.la));
        hashSet.add(Integer.valueOf(yle.F6));
        hashSet.add(Integer.valueOf(yle.Ej));
        hashSet.add(Integer.valueOf(yle.Cj));
        hashSet.add(Integer.valueOf(yle.De));
        hashSet.add(Integer.valueOf(yle.Ee));
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.v8));
    }

    public final int b1() {
        if (qe2.U(this.currentAccount, -this.O1)) {
            return getMessagesController().r4.y2.f();
        }
        return getMessagesController().r4.q2.f();
    }

    public final ArrayList c1() {
        v20 v20Var = new v20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new cne(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.m8));
        arrayList.add(new cne(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.w8));
        arrayList.add(new cne(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.x8));
        arrayList.add(new cne(this.x0, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.A8));
        arrayList.add(new cne(this.x0, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var, yle.y8));
        q qVar = this.a0;
        if (qVar != null) {
            r7 r7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new cne(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.F6));
                arrayList.add(new cne(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.e6));
                arrayList.add(new cne(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.f6));
            }
            arrayList.add(new cne(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bne) null, yle.C5));
            if (r7Var != null) {
                v20 v20Var2 = new v20(qVar, (byte) 5);
                arrayList.add(new cne(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, yle.A6));
                arrayList.add(new cne(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, yle.y8));
                arrayList.add(new cne(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, yle.z8));
                arrayList.add(new cne(r7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, v20Var2, yle.A8));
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
            mle mleVar = this.W;
            mle mleVar2 = this.Y;
            arrayList.add(new cne(this.z0, 0, new Class[]{pd2.class}, (Paint) null, new Drawable[]{mleVar, mleVar2}, (bne) null, yle.ob));
            arrayList.add(new cne(this.z0, 0, new Class[]{pd2.class}, (Paint) null, new Drawable[]{mleVar, mleVar2}, (bne) null, yle.pb));
            arrayList.add(new cne(this.z0, 0, new Class[]{pd2.class}, (Paint) null, new Drawable[]{mleVar, mleVar2}, (bne) null, yle.qb));
            arrayList.add(new cne(this.z0, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Hd));
            arrayList.add(new cne(this.z0, 0, new Class[]{pd2.class}, (Paint) null, (Drawable[]) null, (bne) null, yle.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((cne) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    @Override
    public final android.view.View createView(android.content.Context r49) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ooe.createView(android.content.Context):android.view.View");
    }

    public final boolean d1(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ooe.d1(int):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        q4d q4dVar;
        String str;
        if (i == ex7.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (ujd) objArr[0];
                v1(true);
            }
        } else if (i == ex7.r4) {
            ch9 ch9Var = this.s0;
            if (ch9Var != null) {
                int childCount = ch9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof yi3) {
                        ((yi3) childAt).j0(0, true);
                    }
                }
            }
        } else if (i == ex7.s4) {
            pne pneVar = this.z0;
            if (pneVar != null) {
                pneVar.n1();
            }
        } else if (i == ex7.I4) {
            if (this.y0 != null) {
                o1(true);
            }
        } else if (i == ex7.o4) {
            Object obj = this.G1;
            if (obj instanceof nxf) {
                nxf nxfVar = (nxf) obj;
                if (nxfVar.a == null) {
                    nxfVar.a = (String) objArr[0];
                }
            }
        } else {
            long j = 0;
            if (i == ex7.n4) {
                ArrayList arrayList = (ArrayList) objArr[0];
                this.Z0.clear();
                HashMap hashMap = this.a1;
                hashMap.clear();
                int size = arrayList.size();
                boolean z = false;
                for (int i4 = 0; i4 < size; i4++) {
                    m4d m4dVar = (m4d) arrayList.get(i4);
                    if ((m4dVar instanceof q4d) && m4dVar.pattern) {
                        TLRPC.Document document = m4dVar.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(m4dVar);
                            hashMap.put(Long.valueOf(m4dVar.document.id), m4dVar);
                        }
                        wle wleVar = this.w;
                        if (wleVar != null && (str = wleVar.o) != null && str.equals(m4dVar.slug)) {
                            this.b1 = (q4d) m4dVar;
                            o1(false);
                            x1();
                        } else if (wleVar == null) {
                            q4d q4dVar2 = this.b1;
                            if (q4dVar2 != null) {
                                String str2 = q4dVar2.slug;
                                if (str2 != null) {
                                    if (!str2.equals(m4dVar.slug)) {
                                    }
                                }
                            }
                        }
                        z = true;
                    }
                }
                if (!z && (q4dVar = this.b1) != null) {
                    this.Z0.add(0, q4dVar);
                }
                moe moeVar = this.V0;
                if (moeVar != null) {
                    moeVar.f();
                }
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    m4d m4dVar2 = (m4d) arrayList.get(i5);
                    if (m4dVar2 instanceof q4d) {
                        j = zz6.s(j, m4dVar2.id);
                    }
                }
                ?? tLMethod = new TLMethod();
                tLMethod.hash = j;
                ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new nne(this, (byte) 1)), this.classGuid);
            } else if (i == ex7.D5 && this.O1 != 0) {
                finishFragment();
            }
        }
    }

    public boolean e1() {
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && lr5Var.getBottomSheet() != null) {
            return true;
        }
        return false;
    }

    public final void f1() {
        float f;
        lj8 lj8Var = this.V1;
        if (lj8Var != null) {
            lj8Var.invalidate();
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
                pwf[] pwfVarArr = this.O0;
                if (i3 >= pwfVarArr.length) {
                    break;
                }
                pwf pwfVar = pwfVarArr[i3];
                if (pwfVar != null) {
                    if (this.R1) {
                        f = this.s1 * this.t1;
                    } else {
                        f = 0.0f;
                    }
                    pwfVar.setDimAmount(f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof pm1) {
                    r1((pm1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof pm1) {
                    r1((pm1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        goe goeVar = this.E1;
        if (goeVar != null) {
            goeVar.invalidate();
        }
        goe goeVar2 = this.F1;
        if (goeVar2 != null) {
            goeVar2.invalidate();
        }
        rne rneVar = this.H0;
        if (rneVar != null) {
            rneVar.invalidate();
        }
    }

    public final void g1(ki1 ki1Var) {
        if (getParentActivity() == null) {
            return;
        }
        kb6 kb6Var = new kb6(23, this.currentAccount, this.a, getParentActivity(), this);
        kb6Var.n1(ki1Var);
        kb6Var.m1(this.a2, true);
        kb6Var.o1(this.O1);
        if (!e1()) {
            kb6Var.K2 = new gne(this, (byte) 1);
        }
        showDialog(kb6Var);
    }

    @Override
    public final int getObserverTag() {
        return this.y1;
    }

    @Override
    public final ule getResourceProvider() {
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
        wle i;
        xle xleVar = yle.M;
        if (xleVar == null) {
            return;
        }
        int i2 = xleVar.d0;
        if (i2 >= 0) {
            i = (wle) xleVar.e0.get(i2);
        } else {
            i = xleVar.i(false);
        }
        if (this.w != null) {
            j1();
            yle.y1(this.j0, true, false, false, false, false);
            if (yle.M != null) {
                yle.O = false;
                yle.P = false;
                yle.M = null;
            }
            yle.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            xle xleVar2 = this.j0;
            yle.r(file, xleVar2.a, xleVar2.J, false);
            mk7.w1(this.j0.I).N4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            ex7.e().k(ex7.y4, xleVar, i, Boolean.valueOf(this.m0));
        }
        yle.M1(eVar);
    }

    public final void i1(TLObject tLObject) {
        q4d q4dVar;
        String str;
        boolean z = tLObject instanceof l7d;
        wle wleVar = this.w;
        if (z) {
            l7d l7dVar = (l7d) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = l7dVar.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (l7dVar.wallpapers.get(i) instanceof q4d) {
                    q4d q4dVar2 = (q4d) l7dVar.wallpapers.get(i);
                    if (q4dVar2.pattern) {
                        TLRPC.Document document = q4dVar2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(q4dVar2);
                            hashMap.put(Long.valueOf(q4dVar2.document.id), q4dVar2);
                        }
                        if (wleVar != null && (str = wleVar.o) != null && str.equals(q4dVar2.slug)) {
                            this.b1 = q4dVar2;
                            o1(false);
                            x1();
                        } else if (wleVar == null) {
                            q4d q4dVar3 = this.b1;
                            if (q4dVar3 != null) {
                                String str2 = q4dVar3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(q4dVar2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (q4dVar = this.b1) != null) {
                this.Z0.add(0, q4dVar);
            }
            moe moeVar = this.V0;
            if (moeVar != null) {
                moeVar.f();
            }
            cn7.c0(this.currentAccount).v1(1, l7dVar.wallpapers);
        }
        if (this.b1 == null && wleVar != null && !TextUtils.isEmpty(wleVar.o)) {
            ?? tLMethod = new TLMethod();
            ?? tLObject2 = new TLObject();
            tLObject2.slug = wleVar.o;
            tLMethod.wallpaper = tLObject2;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new nne(this, (byte) 0)), this.classGuid);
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
        q4d q4dVar;
        wle wleVar = this.w;
        if (wleVar != null && !TextUtils.isEmpty(wleVar.o) && (q4dVar = this.b1) != null && q4dVar.document != null) {
            try {
                pg4.I(this.currentAccount);
                zwf.e(ep5.c(wleVar.o), new cib(pg4.M(this.b1.document, null, true, true), (byte) 3));
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        wle wleVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (getParentActivity() != null && this.n != i && this.w1 == null && (wleVar = this.w) != null) {
            if (z && i == 2 && (yle.c1() || wleVar.j == 4294967296L)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = fj6.M0(2131752493, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.V = M0;
                if (yle.c1() && (!yle.c1() || yle.I.m0.d == 0)) {
                    zeVar.X = fj6.M0(2131752472, null);
                    alertDialog$Builder.j(fj6.M0(2131752495, null), new ine(this, (byte) 7));
                    alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                } else {
                    zeVar.X = fj6.M0(2131752492, null);
                    alertDialog$Builder.j(fj6.M0(2131745646, null), new ine(this, (byte) 5));
                    alertDialog$Builder.g(fj6.M0(2131751694, null), new ine(this, (byte) 6));
                }
                showDialog(zeVar);
                return;
            }
            int i9 = this.n;
            this.n = i;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.h.setText(fj6.M0(2131751937, null));
                        if (wleVar.f != 0) {
                            if (wleVar.h != 0) {
                                i8 = 4;
                            } else if (wleVar.g != 0) {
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
                        this.a0.e(wleVar.h, 3);
                        this.a0.e(wleVar.g, 2);
                        this.a0.e(wleVar.f, 1);
                        q qVar2 = this.a0;
                        int i10 = wleVar.e;
                        if (i10 == 0) {
                            i10 = wleVar.c;
                        }
                        qVar2.e(i10, 0);
                        this.P0[1].b(0, wleVar.e);
                        this.P0[1].b(1, wleVar.f);
                        this.P0[1].b(2, wleVar.g);
                        this.P0[1].b(3, wleVar.h);
                        if (wleVar.g != 0) {
                            loe loeVar = this.A0;
                            if (i9 == 1) {
                                loeVar.i(0);
                            } else {
                                loeVar.g(0);
                            }
                        } else if (i9 == 2) {
                            this.A0.s(0);
                        }
                        this.z0.C0(0, nm.M(60.0f), null);
                        s1();
                    }
                    i2 = i9;
                } else {
                    this.h.setText(fj6.M0(2131751939, null));
                    int themedColor = getThemedColor(yle.ye);
                    int i11 = yle.ze;
                    if (yle.e1(i11)) {
                        i4 = getThemedColor(i11);
                    } else {
                        i4 = 0;
                    }
                    int i12 = yle.Ae;
                    if (yle.e1(i12)) {
                        i5 = getThemedColor(i12);
                    } else {
                        i5 = 0;
                    }
                    int i13 = yle.Be;
                    if (yle.e1(i13)) {
                        i6 = getThemedColor(i13);
                    } else {
                        i6 = 0;
                    }
                    long j = wleVar.k;
                    int i14 = (int) j;
                    if (i14 == 0 && j != 0) {
                        i4 = 0;
                    }
                    long j2 = wleVar.l;
                    int i15 = (int) j2;
                    if (i15 == 0 && j2 != 0) {
                        i5 = 0;
                    }
                    long j3 = wleVar.m;
                    int i16 = (int) j3;
                    if (i16 == 0 && j3 != 0) {
                        i6 = 0;
                    }
                    int i17 = (int) wleVar.j;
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
                    if (i2 != 1 && wleVar.g != 0) {
                        this.A0.g(0);
                    } else {
                        this.A0.i(0);
                    }
                    this.z0.C0(0, nm.M(60.0f), null);
                }
            } else {
                i2 = i9;
                this.h.setText(fj6.M0(2131751938, null));
                if (wleVar.d != 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                q qVar8 = this.a0;
                d1(1);
                qVar8.f(1, 2, i3, false);
                this.a0.e(wleVar.c, 0);
                int i18 = wleVar.d;
                if (i18 != 0) {
                    this.a0.e(i18, 1);
                }
                if (i2 == 2 || (i2 == 3 && wleVar.g != 0)) {
                    this.A0.s(0);
                }
            }
            if (i != 1 && i != 3) {
                this.a0.setMinBrightness(0.0f);
                this.a0.setMaxBrightness(1.0f);
                return;
            }
            if (i2 == 2 && this.Q0[1].getVisibility() == 0) {
                t1(0, true, true);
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
        q4d q4dVar;
        if (i >= 0 && i < this.Z0.size()) {
            q4dVar = (q4d) this.Z0.get(i);
        } else {
            q4dVar = this.d1;
        }
        q4d q4dVar2 = q4dVar;
        if (q4dVar2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h2.cancel();
        }
        foe[] foeVarArr = this.B0;
        foe foeVar = foeVarArr[0];
        foe foeVar2 = foeVarArr[1];
        foeVarArr[0] = foeVar2;
        foeVarArr[1] = foeVar;
        this.y0.removeView(foeVar2);
        this.y0.addView(foeVarArr[0], this.y0.indexOfChild(foeVarArr[1]) + 1);
        foe foeVar3 = foeVarArr[0];
        this.C0 = foeVar3;
        foeVar3.setBackground(foeVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        A1(false);
        y1();
        foeVarArr[1].setVisibility(0);
        foeVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new bg0(this, (byte) 14));
        this.h2.addListener(new yne(this, (byte) 0));
        this.h2.setInterpolator(i63.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().X(au5.b(q4dVar2.document), this.L1, null, null, null, q4dVar2.document.size, "jpg", q4dVar2, 1);
        this.C0.f();
        this.b1 = q4dVar2;
        this.J1 = this.O0[2].w;
        x1();
    }

    public final void n1(int i, int i2, boolean z) {
        bp7 bp7Var;
        if (i2 == 0) {
            this.e1 = i;
        } else if (i2 == 1) {
            this.g1 = i;
        } else if (i2 == 2) {
            this.h1 = i;
        } else if (i2 == 3) {
            this.i1 = i;
        }
        A1(z);
        if (this.O0 != null) {
            int i3 = 0;
            while (true) {
                pwf[] pwfVarArr = this.O0;
                if (i3 >= pwfVarArr.length) {
                    break;
                }
                pwf pwfVar = pwfVarArr[i3];
                if (pwfVar != null) {
                    pwfVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && yle.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof bp7) {
                bp7Var = (bp7) background;
            } else {
                bp7Var = new bp7();
                bp7Var.t(this.C0);
                if (this.I1) {
                    bp7Var.p(false);
                }
            }
            bp7 bp7Var2 = bp7Var;
            bp7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(bp7Var2);
            this.o1 = bp7.g(this.e1, this.g1, this.h1, this.i1);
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
        int i4 = yle.Wc;
        boolean e1 = yle.e1(i4);
        vne vneVar = this.a;
        if (e1 && !(this.C0.getBackground() instanceof bp7)) {
            if (yle.r0() instanceof bp7) {
                getThemedColor(i4);
                vneVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
            }
        } else {
            vneVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            ane.s(imageView, yle.Tc, vneVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            ane.s(imageView2, yle.Tc, vneVar, PorterDuff.Mode.MULTIPLY);
        }
        foe foeVar = this.C0;
        if (foeVar != null) {
            foeVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (yle.I.o() && (this.C0.getBackground() instanceof bp7)) {
                t01 t01Var = this.Y0;
                if (t01Var != null) {
                    t01Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().U(((bp7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().U(null);
                t01 t01Var2 = this.Y0;
                if (t01Var2 != null) {
                    t01Var2.setTwoSided(false);
                }
            }
            t01 t01Var3 = this.Y0;
            if (t01Var3 != null) {
                t01Var3.setProgress(this.q1);
            }
        }
        pne pneVar = this.z0;
        if (pneVar != null) {
            pneVar.n1();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ooe.o1(boolean):void");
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
        lr5 lr5Var = this.parentLayout;
        if (lr5Var != null && lr5Var.getBottomSheet() != null) {
            this.parentLayout.getBottomSheet().E(getThemedColor(yle.b5));
            if (this.b == 2 && this.O1 != 0) {
                this.parentLayout.getBottomSheet().u0(-16777216);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ex7.f(this.currentAccount).b(this, ex7.v3);
        ex7.e().b(this, ex7.r4);
        ex7.e().b(this, ex7.s4);
        getNotificationCenter().b(this, ex7.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            ex7.e().b(this, ex7.I4);
        }
        if (b == 2 || b == 1) {
            yle.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = yle.f0;
        } else {
            Point point = nm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / nm.p));
            sb.append("_");
            this.L1 = mob.k(sb, (int) (max / nm.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            ex7.e().b(this, ex7.o4);
            ex7.e().b(this, ex7.n4);
            this.y1 = bu3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                cn7.c0(this.currentAccount).q0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ex7.f(this.currentAccount).n(this, ex7.v3);
        ex7.e().n(this, ex7.r4);
        ex7.e().n(this, ex7.s4);
        getNotificationCenter().n(this, ex7.D5);
        daa daaVar = this.p0;
        if (daaVar != null && this.V != null) {
            daaVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            nm.h3(new uua((byte) 12));
        }
        int i = ex7.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            ex7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            ex7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            ex7.e().n(this, ex7.o4);
            ex7.e().n(this, ex7.n4);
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
        yle.b = false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        n82 n82Var = this.t0;
        if (n82Var != null) {
            n82Var.f();
        }
        loe loeVar = this.A0;
        if (loeVar != null) {
            loeVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        yle.b = true;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                ajf ajfVar = this.o0;
                if (ajfVar != null) {
                    nm.B3(ajfVar, getThemedColor(yle.m8));
                }
                t01 t01Var = this.Y0;
                if (t01Var != null) {
                    t01Var.setOuterColor(getThemedColor(yle.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (!z && this.b == 2) {
            this.a.k(null, null, null);
            ex7.e().k(ex7.I4, new Object[0]);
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

    public final void q1(boolean z, boolean z2, float f) {
        this.K1 = z;
        this.J1 = z2;
        this.s1 = Math.min(f, 1.0f);
    }

    public final void r1(pm1 pm1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        uia uiaVar = this.a.c.a[0];
        Bitmap bitmap = uiaVar.g;
        float f2 = 0.0f;
        if (bitmap != null && uiaVar.h == null) {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        } else {
            f = this.c2 + 0.0f;
        }
        float y = pm1Var.getY() - ((-this.C0.N) + 0.0f);
        int measuredHeight = this.C0.getMeasuredHeight();
        if (this.R1) {
            f2 = this.s1 * this.t1;
        }
        pm1Var.g0(y, f, f2, measuredHeight);
    }

    public final void s1() {
        if (this.y0 != null && this.P0 != null && this.w.g != 0) {
            SharedPreferences g1 = mk7.g1();
            if (!g1.getBoolean("bganimationhint", false)) {
                if (this.F0 == null) {
                    bn5 bn5Var = new bn5(getParentActivity(), 8);
                    this.F0 = bn5Var;
                    bn5Var.setShowingDuration(5000L);
                    this.F0.setAlpha(0.0f);
                    this.F0.setVisibility(4);
                    this.F0.setText(fj6.M0(2131753705, null));
                    this.F0.setExtraTranslationY(nm.M(6.0f));
                    this.p0.addView(this.F0, euh.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                }
                nm.i3(new lne(this, g1, (byte) 0), 500L);
            }
        }
    }

    @Override
    public final void setResourceProvider(ule uleVar) {
        this.a.a = uleVar;
    }

    public final void t1(int i, boolean z, boolean z2) {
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
                    q4d q4dVar = this.b1;
                    if (q4dVar == null) {
                        i6 = 0;
                    } else {
                        int indexOf = arrayList.indexOf(q4dVar);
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
            pwf[] pwfVarArr = this.O0;
            if (z3) {
                c = 2;
            } else {
                c = 0;
            }
            pwfVarArr[c].setVisibility(0);
        }
        if (i == 1) {
            t01 t01Var = this.Y0;
            if (!t01Var.Q) {
                float f11 = this.q1;
                if (f11 < 0.0f) {
                    float f12 = -f11;
                    this.q1 = f12;
                    t01Var.setProgress(f12);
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
                    pne pneVar = this.z0;
                    Property property = View.TRANSLATION_Y;
                    if (i == 1) {
                        f8 = -nm.M(21.0f);
                    } else {
                        f8 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(pneVar, property, f8));
                    pwf pwfVar = this.O0[2];
                    Property property2 = View.ALPHA;
                    if (z3) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(pwfVar, property2, f9));
                    pwf pwfVar2 = this.O0[0];
                    if (z3) {
                        f10 = 0.0f;
                    } else {
                        f10 = 1.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(pwfVar2, property2, f10));
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property2, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property2, 0.0f));
                    }
                    nm.x1(this.a0.I[1]);
                } else if (b == 2) {
                    pne pneVar2 = this.z0;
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
                    arrayList2.add(ObjectAnimator.ofFloat(pneVar2, property3, M + i4));
                    pwf pwfVar3 = this.O0[2];
                    Property property4 = View.ALPHA;
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(pwfVar3, property4, f7));
                    pwf pwfVar4 = this.O0[0];
                    if (z3) {
                        f13 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(pwfVar4, property4, f13));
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
                pne pneVar3 = this.z0;
                Property property5 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(pneVar3, property5, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property5, frameLayout2.getMeasuredHeight()));
                pwf pwfVar5 = this.O0[0];
                Property property6 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(pwfVar5, property6, 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], property6, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.C0, property6, 1.0f));
            }
            this.w1.playTogether(arrayList2);
            this.w1.addListener(new zne(this, z, i3, i, z3));
            this.w1.setInterpolator(i63.g);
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
                pne pneVar4 = this.z0;
                if (i == 1) {
                    f4 = -nm.M(21.0f);
                } else {
                    f4 = 0.0f;
                }
                pneVar4.setTranslationY(f4);
                pwf pwfVar6 = this.O0[2];
                if (z3) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                pwfVar6.setAlpha(f5);
                pwf pwfVar7 = this.O0[0];
                if (z3) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                pwfVar7.setAlpha(f6);
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                nm.x1(this.a0.I[1]);
            } else if (b == 2) {
                pne pneVar5 = this.z0;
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
                pneVar5.setTranslationY(M2 + i2);
                pwf pwfVar8 = this.O0[2];
                if (z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                pwfVar8.setAlpha(f2);
                pwf pwfVar9 = this.O0[0];
                if (z3) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                pwfVar9.setAlpha(f3);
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
        pwf[] pwfVarArr2 = this.O0;
        if (!z3) {
            c3 = 2;
        }
        pwfVarArr2[c3].setVisibility(4);
    }

    public final void u1() {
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
        ui1 ui1Var = new ui1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = ui1Var;
        ui1Var.setOnTouchListener(new r52((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new vi1(this, (byte) 3));
        this.o2.addListener(new yne(this, (byte) 6));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(tw3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        nm.h3(new gne(this, (byte) 2));
    }

    public final void v1(boolean z) {
        int i = (this.O1 > 0L ? 1 : (this.O1 == 0L ? 0 : -1));
        if (i > 0) {
            this.E1.c(fj6.M0(2131754165, null));
        } else if (i < 0) {
            bxb O0 = getMessagesController().O0(Long.valueOf(-this.O1));
            goe goeVar = this.E1;
            if (O0 != null) {
                goeVar.c(fj6.a0(null, null, 2131754166, O0.title));
                ujd ujdVar = this.a2;
                if (ujdVar != null && ujdVar.level < b1()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                    to2 to2Var = this.v1;
                    if (to2Var == null) {
                        to2Var = new to2(2131231990, 0);
                        this.v1 = to2Var;
                        to2Var.n = 1;
                    }
                    spannableStringBuilder.setSpan(to2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) fj6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
                    this.E1.b(spannableStringBuilder, z);
                    return;
                }
                ujd ujdVar2 = this.a2;
                if (ujdVar2 == null) {
                    if (this.O1 < 0 && !this.Y1 && !this.Z1 && ujdVar2 == null) {
                        this.Y1 = true;
                        getMessagesController().I0().a(this.O1, new jne(this, (byte) 1));
                        return;
                    }
                    return;
                }
                this.E1.b(null, z);
                return;
            }
            goeVar.c(fj6.a0(null, null, 2131754166, fj6.M0(2131754900, null).toLowerCase()));
        } else {
            this.E1.c(fj6.M0(2131754167, null));
        }
    }

    public final void w1() {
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

    public final void x1() {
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
        if (!(obj instanceof q4d)) {
            if (obj instanceof fw6) {
                fw6 fw6Var = (fw6) obj;
                TLRPC.Photo photo = fw6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize y = pg4.y(photo.sizes, this.M1, true, null, false);
                    pg4.I(this.currentAccount);
                    file = pg4.M(y, null, true, true);
                    str = pg4.t(null, y);
                    i = y.size;
                } else {
                    file = zt5.w(fw6Var.C);
                    str = file.getName();
                    i = fw6Var.G;
                }
                j = i;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
            } else {
                return;
            }
        } else {
            q4d q4dVar = (q4d) obj;
            String t = pg4.t(null, q4dVar.document);
            if (!TextUtils.isEmpty(t)) {
                pg4.I(this.currentAccount);
                File M = pg4.M(q4dVar.document, null, true, true);
                j = q4dVar.document.size;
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
            bu3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j != 0 && this.O1 == 0) {
                    this.x0.setSubtitle(nm.j0(j, false, false));
                } else {
                    this.x0.setSubtitle(null);
                }
            }
        } else {
            bu3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(fj6.M0(2131748414, null));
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
            goe goeVar = this.E1;
            if (goeVar != null) {
                if (exists) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                goeVar.setAlpha(f);
            }
            goe goeVar2 = this.F1;
            if (goeVar2 != null) {
                if (exists) {
                    f3 = 1.0f;
                }
                goeVar2.setAlpha(f3);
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

    public final void y1() {
        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
        this.C0.invalidate();
        this.U0.n1();
        if (this.q1 >= 0.0f) {
            this.C0.getImageReceiver().U(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.C0.getImageReceiver().O(null);
            }
            if (this.C0.getBackground() instanceof bp7) {
                this.C0.getImageReceiver().U(((bp7) this.C0.getBackground()).h);
            }
        }
        this.a.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        f1();
    }

    public final void z1() {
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
            q4d q4dVar = this.b1;
            if (q4dVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEnabled == z) {
                return;
            }
            if (q4dVar == null) {
                this.O0[0].a(false, true);
            }
            pwf pwfVar = this.O0[0];
            if (this.b1 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            pwfVar.setEnabled(z2);
            if (this.b1 != null) {
                this.O0[0].setVisibility(0);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            int M = (nm.M(9.0f) + ((FrameLayout.LayoutParams) this.O0[1].getLayoutParams()).width) / 2;
            pwf pwfVar2 = this.O0[0];
            Property property = View.ALPHA;
            if (this.b1 == null) {
                f3 = 0.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(pwfVar2, property, f3));
            pwf pwfVar3 = this.O0[0];
            Property property2 = View.TRANSLATION_X;
            if (this.b1 != null) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(pwfVar3, property2, f2));
            pwf pwfVar4 = this.O0[1];
            if (this.b1 == null) {
                f4 = -M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(pwfVar4, property2, f4));
            animatorSet.setInterpolator(i63.g);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new yne(this, (byte) 2));
            animatorSet.start();
            return;
        }
        if (this.b1 == null && (this.G1 instanceof mxf)) {
            this.O0[2].a(false, true);
        }
        pwf[] pwfVarArr = this.O0;
        if (this.b1 != null) {
            c = 2;
        } else {
            c = 0;
        }
        pwfVarArr[c].setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        pwf pwfVar5 = this.O0[2];
        Property property3 = View.ALPHA;
        if (this.b1 != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(pwfVar5, property3, f);
        pwf pwfVar6 = this.O0[0];
        if (this.b1 != null) {
            f3 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(pwfVar6, property3, f3));
        animatorSet2.addListener(new yne(this, (byte) 1));
        animatorSet2.setInterpolator(i63.g);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }

    @Override
    public final void j(long j, long j2) {
    }

    @Override
    public final void n(long j, long j2) {
    }

    public ooe(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new vne(this);
        this.d = true;
        this.n = 1;
        mle mleVar = new mle(this, 0, false);
        this.W = mleVar;
        mle mleVar2 = new mle(this, 0, true);
        this.X = mleVar2;
        mle mleVar3 = new mle(this, 1, false);
        this.Y = mleVar3;
        mle mleVar4 = new mle(this, 1, true);
        this.Z = mleVar4;
        this.c0 = -1;
        this.d0 = new gne(this, (byte) 0);
        this.B0 = new foe[2];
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
        this.X1 = new k05(getParentActivity(), new whe(this, (byte) 1));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof mxf) {
            mxf mxfVar = (mxf) obj;
            this.J1 = mxfVar.i;
            q4d q4dVar = mxfVar.g;
            this.b1 = q4dVar;
            if (q4dVar != null) {
                float f = mxfVar.h;
                this.q1 = f;
                if (f < 0.0f && !yle.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        mleVar.v = true;
        mleVar3.v = true;
        mleVar2.v = true;
        mleVar4.v = true;
    }

    public ooe(xle xleVar) {
        this(xleVar, false, 0, false, false);
    }
}
