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
public class jud extends e implements ax3, a38 {
    public fud A0;
    public x2f A1;
    public final ztd[] B0;
    public Bitmap B1;
    public ztd C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public aud E1;
    public os5 F0;
    public aud F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public gtd H0;
    public Bitmap H1;
    public final int I;
    public itd I0;
    public boolean I1;
    public final int J;
    public itd J0;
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
    public iud N1;
    public final long O;
    public k2f[] O0;
    public long O1;
    public final long P;
    public k2f[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public qj9 S1;
    public final int T;
    public final FrameLayout[] T0;
    public t7 T1;
    public long U;
    public esd U0;
    public ValueAnimator U1;
    public ig5 V;
    public hud V0;
    public cq8 V1;
    public final crd W;
    public xh6 W0;
    public htd W1;
    public final crd X;
    public or5 X0;
    public final k45 X1;
    public final crd Y;
    public u11 Y0;
    public boolean Y1;
    public final crd Z;
    public ArrayList Z0;
    public boolean Z1;
    public final ktd a;
    public q a0;
    public final HashMap a1;
    public opc a2;
    public final byte b;
    public int b0;
    public TLRPC.TL_wallPaper b1;
    public float b2;
    public Scroller c;
    public int c0;
    public TLRPC.TL_wallPaper c1;
    public float c2;
    public final boolean d;
    public final Runnable d0;
    public TLRPC.TL_wallPaper d1;
    public float d2;
    public v82 e;
    public boolean e0;
    public int e1;
    public float e2;
    public t7 f;
    public ya1 f0;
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
    public final nrd j0;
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
    public ek1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public poe o0;
    public int o1;
    public ValueAnimator o2;
    public mtd p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public oo9 s0;
    public float s1;
    public ma2 t0;
    public float t1;
    public qy4 u0;
    public bud u1;
    public vh7 v0;
    public hr2 v1;
    public final mrd w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public m7 y0;
    public int y1;
    public etd z0;
    public lg0 z1;

    public jud(nrd nrdVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        mrd i2;
        this.a = new ktd(this);
        this.d = true;
        this.n = 1;
        crd crdVar = new crd(this, 0, false);
        this.W = crdVar;
        crd crdVar2 = new crd(this, 0, true);
        this.X = crdVar2;
        crd crdVar3 = new crd(this, 1, false);
        this.Y = crdVar3;
        crd crdVar4 = new crd(this, 1, true);
        this.Z = crdVar4;
        this.c0 = -1;
        this.d0 = new wsd(this, (byte) 0);
        this.B0 = new ztd[2];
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
        this.X1 = new k45(getParentActivity(), new zl8(this, (byte) 27));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = nrdVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = nrdVar.i(!z2);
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
            i2 = nrdVar.i(false);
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
            ord.M = ord.B0();
            ord.O = true;
            ord.P = true;
            ord.q(nrdVar, false, false);
        }
        e38.e().k(e38.D4, new Object[0]);
        crdVar.v = true;
        crdVar3.v = true;
        crdVar2.v = true;
        crdVar4.v = true;
    }

    public final void A1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof ii8) {
                ((ii8) childAt).w(true);
            }
        }
    }

    @Override
    public final void F(boolean z) {
        w1();
    }

    @Override
    public final void S(String str) {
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
        ztd ztdVar = this.C0;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ztdVar, View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(ztdVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(d93.g);
        this.G0.addListener(new otd(this, (byte) 1));
        this.G0.start();
    }

    public final void W0(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jud.W0(boolean):void");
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
        ord.o();
        e38.e().n(this, e38.I4);
        mrd mrdVar = this.w;
        if (b == 1) {
            if (this.l0) {
                mrdVar.c = this.y;
                mrdVar.d = this.H;
                mrdVar.e = this.I;
                mrdVar.f = this.J;
                mrdVar.g = this.K;
                mrdVar.h = this.L;
                mrdVar.i = this.M;
                mrdVar.j = this.N;
                mrdVar.k = this.O;
                mrdVar.l = this.P;
                mrdVar.m = this.Q;
                mrdVar.n = this.T;
                mrdVar.o = this.S;
                mrdVar.p = this.R;
            }
            ord.y1(this.j0, false, true, false, false, false);
        } else {
            if (mrdVar != null) {
                ord.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                nrd nrdVar = this.j0;
                if (nrdVar.b != null && ord.H.get(nrdVar.k()) == null) {
                    new File(nrdVar.b).delete();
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
            an.p2(colorMatrix, 0.94f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jud.Z0(boolean):boolean");
    }

    public final void a1() {
        int themedColor;
        v82 v82Var = this.e;
        int i = 0;
        if (v82Var != null) {
            v82Var.I(getThemedColor(ord.A8));
            this.e.O(getThemedColor(ord.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(ord.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        gtd gtdVar = this.H0;
        if (gtdVar != null) {
            gtdVar.invalidate();
        }
        if (this.u1 != null) {
            yw5 yw5Var = this.parentLayout;
            if (yw5Var != null && yw5Var.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().E(getThemedColor(ord.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().u0(-16777216);
                }
            } else {
                setNavigationBarColor(getThemedColor(ord.b5));
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                k2f[] k2fVarArr = this.O0;
                if (i2 >= k2fVarArr.length) {
                    break;
                }
                k2f k2fVar = k2fVarArr[i2];
                if (k2fVar != null) {
                    k2fVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                k2f[] k2fVarArr2 = this.P0;
                if (i >= k2fVarArr2.length) {
                    break;
                }
                k2f k2fVar2 = k2fVarArr2[i];
                if (k2fVar2 != null) {
                    k2fVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            qsd.X(textView, ord.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        qy4 qy4Var = this.u0;
        if (qy4Var != null) {
            qy4Var.updateColors();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.c5));
        hashSet.add(Integer.valueOf(ord.b5));
        hashSet.add(Integer.valueOf(ord.X6));
        hashSet.add(Integer.valueOf(ord.Yb));
        hashSet.add(Integer.valueOf(ord.Zd));
        hashSet.add(Integer.valueOf(ord.dc));
        hashSet.add(Integer.valueOf(ord.Yd));
        hashSet.add(Integer.valueOf(ord.Qb));
        hashSet.add(Integer.valueOf(ord.Ld));
        hashSet.add(Integer.valueOf(ord.Ob));
        hashSet.add(Integer.valueOf(ord.Jd));
        hashSet.add(Integer.valueOf(ord.Lb));
        hashSet.add(Integer.valueOf(ord.Fd));
        hashSet.add(Integer.valueOf(ord.dd));
        hashSet.add(Integer.valueOf(ord.xb));
        hashSet.add(Integer.valueOf(ord.wb));
        hashSet.add(Integer.valueOf(ord.vb));
        hashSet.add(Integer.valueOf(ord.ub));
        hashSet.add(Integer.valueOf(ord.Qc));
        hashSet.add(Integer.valueOf(ord.Pc));
        hashSet.add(Integer.valueOf(ord.nb));
        hashSet.add(Integer.valueOf(ord.mb));
        hashSet.add(Integer.valueOf(ord.lb));
        hashSet.add(Integer.valueOf(ord.na));
        hashSet.add(Integer.valueOf(ord.Oc));
        hashSet.add(Integer.valueOf(ord.la));
        hashSet.add(Integer.valueOf(ord.F6));
        hashSet.add(Integer.valueOf(ord.Ej));
        hashSet.add(Integer.valueOf(ord.Cj));
        hashSet.add(Integer.valueOf(ord.De));
        hashSet.add(Integer.valueOf(ord.Ee));
        hashSet.add(Integer.valueOf(ord.m8));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.v8));
    }

    public final int b1() {
        if (yg2.U(this.currentAccount, -this.O1)) {
            return getMessagesController().r4.x2.f();
        }
        return getMessagesController().r4.p2.f();
    }

    public final ArrayList c1() {
        k30 k30Var = new k30(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ssd(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.m8));
        arrayList.add(new ssd(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.w8));
        arrayList.add(new ssd(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.x8));
        arrayList.add(new ssd(this.x0, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.A8));
        arrayList.add(new ssd(this.x0, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var, ord.y8));
        q qVar = this.a0;
        if (qVar != null) {
            t7 t7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new ssd(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.F6));
                arrayList.add(new ssd(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.e6));
                arrayList.add(new ssd(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.f6));
            }
            arrayList.add(new ssd(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (rsd) null, ord.C5));
            if (t7Var != null) {
                k30 k30Var2 = new k30(qVar, (byte) 5);
                arrayList.add(new ssd(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var2, ord.A6));
                arrayList.add(new ssd(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var2, ord.y8));
                arrayList.add(new ssd(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var2, ord.z8));
                arrayList.add(new ssd(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, k30Var2, ord.A8));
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
            crd crdVar = this.W;
            crd crdVar2 = this.Y;
            arrayList.add(new ssd(this.z0, 0, new Class[]{wf2.class}, (Paint) null, new Drawable[]{crdVar, crdVar2}, (rsd) null, ord.ob));
            arrayList.add(new ssd(this.z0, 0, new Class[]{wf2.class}, (Paint) null, new Drawable[]{crdVar, crdVar2}, (rsd) null, ord.pb));
            arrayList.add(new ssd(this.z0, 0, new Class[]{wf2.class}, (Paint) null, new Drawable[]{crdVar, crdVar2}, (rsd) null, ord.qb));
            arrayList.add(new ssd(this.z0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Hd));
            arrayList.add(new ssd(this.z0, 0, new Class[]{wf2.class}, (Paint) null, (Drawable[]) null, (rsd) null, ord.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((ssd) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    @Override
    public final android.view.View createView(android.content.Context r51) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jud.createView(android.content.Context):android.view.View");
    }

    public final boolean d1(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jud.d1(int):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        if (i == e38.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (opc) objArr[0];
                u1(true);
            }
        } else if (i == e38.r4) {
            oo9 oo9Var = this.s0;
            if (oo9Var != null) {
                int childCount = oo9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof vl3) {
                        ((vl3) childAt).i0(0, true);
                    }
                }
            }
        } else if (i == e38.s4) {
            etd etdVar = this.z0;
            if (etdVar != null) {
                etdVar.n1();
            }
        } else if (i == e38.I4) {
            if (this.y0 != null) {
                o1(true);
            }
        } else if (i == e38.o4) {
            Object obj = this.G1;
            if (obj instanceof h3f) {
                h3f h3fVar = (h3f) obj;
                if (h3fVar.a == null) {
                    h3fVar.a = (String) objArr[0];
                }
            }
        } else {
            long j = 0;
            if (i == e38.n4) {
                ArrayList arrayList = (ArrayList) objArr[0];
                this.Z0.clear();
                HashMap hashMap = this.a1;
                hashMap.clear();
                int size = arrayList.size();
                boolean z = false;
                for (int i4 = 0; i4 < size; i4++) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList.get(i4);
                    if ((wallPaper instanceof TLRPC.TL_wallPaper) && wallPaper.pattern) {
                        TLRPC.Document document = wallPaper.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(wallPaper);
                            hashMap.put(Long.valueOf(wallPaper.document.id), wallPaper);
                        }
                        mrd mrdVar = this.w;
                        if (mrdVar != null && (str = mrdVar.o) != null && str.equals(wallPaper.slug)) {
                            this.b1 = (TLRPC.TL_wallPaper) wallPaper;
                            o1(false);
                            w1();
                        } else if (mrdVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper2 = this.b1;
                            if (tL_wallPaper2 != null) {
                                String str2 = tL_wallPaper2.slug;
                                if (str2 != null) {
                                    if (!str2.equals(wallPaper.slug)) {
                                    }
                                }
                            }
                        }
                        z = true;
                    }
                }
                if (!z && (tL_wallPaper = this.b1) != null) {
                    this.Z0.add(0, tL_wallPaper);
                }
                hud hudVar = this.V0;
                if (hudVar != null) {
                    hudVar.f();
                }
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    TLRPC.WallPaper wallPaper2 = (TLRPC.WallPaper) arrayList.get(i5);
                    if (wallPaper2 instanceof TLRPC.TL_wallPaper) {
                        j = q57.s(j, wallPaper2.id);
                    }
                }
                ?? tLMethod = new TLMethod();
                tLMethod.hash = j;
                ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new ctd(this, (byte) 1)), this.classGuid);
            } else if (i == e38.D5 && this.O1 != 0) {
                finishFragment();
            }
        }
    }

    public boolean e1() {
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && yw5Var.getBottomSheet() != null) {
            return true;
        }
        return false;
    }

    public final void f1() {
        float f;
        cq8 cq8Var = this.V1;
        if (cq8Var != null) {
            cq8Var.invalidate();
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
                k2f[] k2fVarArr = this.O0;
                if (i3 >= k2fVarArr.length) {
                    break;
                }
                k2f k2fVar = k2fVarArr[i3];
                if (k2fVar != null) {
                    if (this.R1) {
                        f = this.s1 * this.t1;
                    } else {
                        f = 0.0f;
                    }
                    k2fVar.setDimAmount(f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof zn1) {
                    q1((zn1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof zn1) {
                    q1((zn1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        aud audVar = this.E1;
        if (audVar != null) {
            audVar.invalidate();
        }
        aud audVar2 = this.F1;
        if (audVar2 != null) {
            audVar2.invalidate();
        }
        gtd gtdVar = this.H0;
        if (gtdVar != null) {
            gtdVar.invalidate();
        }
    }

    public final void g1(uj1 uj1Var) {
        if (getParentActivity() == null) {
            return;
        }
        kh6 kh6Var = new kh6(23, this.currentAccount, this.a, getParentActivity(), this);
        kh6Var.n1(uj1Var);
        kh6Var.m1(this.a2, true);
        kh6Var.o1(this.O1);
        if (!e1()) {
            kh6Var.K2 = new wsd(this, (byte) 1);
        }
        showDialog(kh6Var);
    }

    @Override
    public final int getObserverTag() {
        return this.y1;
    }

    @Override
    public final krd getResourceProvider() {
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
        mrd i;
        nrd nrdVar = ord.M;
        if (nrdVar == null) {
            return;
        }
        int i2 = nrdVar.d0;
        if (i2 >= 0) {
            i = (mrd) nrdVar.e0.get(i2);
        } else {
            i = nrdVar.i(false);
        }
        if (this.w != null) {
            j1();
            ord.y1(this.j0, true, false, false, false, false);
            if (ord.M != null) {
                ord.O = false;
                ord.P = false;
                ord.M = null;
            }
            ord.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            nrd nrdVar2 = this.j0;
            ord.r(file, nrdVar2.a, nrdVar2.J, false);
            kq7.w1(this.j0.I).P4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            e38.e().k(e38.y4, nrdVar, i, Boolean.valueOf(this.m0));
        }
        ord.M1(eVar);
    }

    public final void i1(TLObject tLObject) {
        TLRPC.TL_wallPaper tL_wallPaper;
        String str;
        boolean z = tLObject instanceof yhc;
        mrd mrdVar = this.w;
        if (z) {
            yhc yhcVar = (yhc) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = yhcVar.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (yhcVar.wallpapers.get(i) instanceof TLRPC.TL_wallPaper) {
                    TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) yhcVar.wallpapers.get(i);
                    if (tL_wallPaper2.pattern) {
                        TLRPC.Document document = tL_wallPaper2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(tL_wallPaper2);
                            hashMap.put(Long.valueOf(tL_wallPaper2.document.id), tL_wallPaper2);
                        }
                        if (mrdVar != null && (str = mrdVar.o) != null && str.equals(tL_wallPaper2.slug)) {
                            this.b1 = tL_wallPaper2;
                            o1(false);
                            w1();
                        } else if (mrdVar == null) {
                            TLRPC.TL_wallPaper tL_wallPaper3 = this.b1;
                            if (tL_wallPaper3 != null) {
                                String str2 = tL_wallPaper3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(tL_wallPaper2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (tL_wallPaper = this.b1) != null) {
                this.Z0.add(0, tL_wallPaper);
            }
            hud hudVar = this.V0;
            if (hudVar != null) {
                hudVar.f();
            }
            at7.b0(this.currentAccount).u1(1, yhcVar.wallpapers);
        }
        if (this.b1 == null && mrdVar != null && !TextUtils.isEmpty(mrdVar.o)) {
            ?? tLMethod = new TLMethod();
            TLRPC.TL_inputWallPaperSlug tL_inputWallPaperSlug = new TLRPC.TL_inputWallPaperSlug();
            tL_inputWallPaperSlug.slug = mrdVar.o;
            tLMethod.wallpaper = tL_inputWallPaperSlug;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new ctd(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b == 2) {
            if (this.f2 && motionEvent != null) {
                if (motionEvent.getY() > a.getCurrentActionBarHeight() + an.m) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void j1() {
        TLRPC.TL_wallPaper tL_wallPaper;
        mrd mrdVar = this.w;
        if (mrdVar != null && !TextUtils.isEmpty(mrdVar.o) && (tL_wallPaper = this.b1) != null && tL_wallPaper.document != null) {
            try {
                hk4.I(this.currentAccount);
                t2f.e(ru5.c(mrdVar.o), new rrb(hk4.M(this.b1.document, null, true, true), (byte) 3));
            } catch (Throwable th) {
                mk4.g(th, true);
            }
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        mrd mrdVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (getParentActivity() != null && this.n != i && this.w1 == null && (mrdVar = this.w) != null) {
            if (z && i == 2 && (ord.c1() || mrdVar.j == 4294967296L)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = qo6.M0(2131752493, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M0;
                if (ord.c1() && (!ord.c1() || ord.I.m0.d == 0)) {
                    dfVar.X = qo6.M0(2131752472, null);
                    alertDialog$Builder.j(qo6.M0(2131752495, null), new ysd(this, (byte) 7));
                    alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                } else {
                    dfVar.X = qo6.M0(2131752492, null);
                    alertDialog$Builder.j(qo6.M0(2131745679, null), new ysd(this, (byte) 5));
                    alertDialog$Builder.g(qo6.M0(2131751694, null), new ysd(this, (byte) 6));
                }
                showDialog(dfVar);
                return;
            }
            int i9 = this.n;
            this.n = i;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.h.setText(qo6.M0(2131751937, null));
                        if (mrdVar.f != 0) {
                            if (mrdVar.h != 0) {
                                i8 = 4;
                            } else if (mrdVar.g != 0) {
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
                        this.a0.e(mrdVar.h, 3);
                        this.a0.e(mrdVar.g, 2);
                        this.a0.e(mrdVar.f, 1);
                        q qVar2 = this.a0;
                        int i10 = mrdVar.e;
                        if (i10 == 0) {
                            i10 = mrdVar.c;
                        }
                        qVar2.e(i10, 0);
                        this.P0[1].b(0, mrdVar.e);
                        this.P0[1].b(1, mrdVar.f);
                        this.P0[1].b(2, mrdVar.g);
                        this.P0[1].b(3, mrdVar.h);
                        if (mrdVar.g != 0) {
                            fud fudVar = this.A0;
                            if (i9 == 1) {
                                fudVar.i(0);
                            } else {
                                fudVar.g(0);
                            }
                        } else if (i9 == 2) {
                            this.A0.s(0);
                        }
                        this.z0.C0(0, an.M(60.0f), null);
                        r1();
                    }
                    i2 = i9;
                } else {
                    this.h.setText(qo6.M0(2131751939, null));
                    int themedColor = getThemedColor(ord.ye);
                    int i11 = ord.ze;
                    if (ord.e1(i11)) {
                        i4 = getThemedColor(i11);
                    } else {
                        i4 = 0;
                    }
                    int i12 = ord.Ae;
                    if (ord.e1(i12)) {
                        i5 = getThemedColor(i12);
                    } else {
                        i5 = 0;
                    }
                    int i13 = ord.Be;
                    if (ord.e1(i13)) {
                        i6 = getThemedColor(i13);
                    } else {
                        i6 = 0;
                    }
                    long j = mrdVar.k;
                    int i14 = (int) j;
                    if (i14 == 0 && j != 0) {
                        i4 = 0;
                    }
                    long j2 = mrdVar.l;
                    int i15 = (int) j2;
                    if (i15 == 0 && j2 != 0) {
                        i5 = 0;
                    }
                    long j3 = mrdVar.m;
                    int i16 = (int) j3;
                    if (i16 == 0 && j3 != 0) {
                        i6 = 0;
                    }
                    int i17 = (int) mrdVar.j;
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
                    if (i2 != 1 && mrdVar.g != 0) {
                        this.A0.g(0);
                    } else {
                        this.A0.i(0);
                    }
                    this.z0.C0(0, an.M(60.0f), null);
                }
            } else {
                i2 = i9;
                this.h.setText(qo6.M0(2131751938, null));
                if (mrdVar.d != 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                q qVar8 = this.a0;
                d1(1);
                qVar8.f(1, 2, i3, false);
                this.a0.e(mrdVar.c, 0);
                int i18 = mrdVar.d;
                if (i18 != 0) {
                    this.a0.e(i18, 1);
                }
                if (i2 == 2 || (i2 == 3 && mrdVar.g != 0)) {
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
        TLRPC.TL_wallPaper tL_wallPaper;
        if (i >= 0 && i < this.Z0.size()) {
            tL_wallPaper = (TLRPC.TL_wallPaper) this.Z0.get(i);
        } else {
            tL_wallPaper = this.d1;
        }
        TLRPC.TL_wallPaper tL_wallPaper2 = tL_wallPaper;
        if (tL_wallPaper2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h2.cancel();
        }
        ztd[] ztdVarArr = this.B0;
        ztd ztdVar = ztdVarArr[0];
        ztd ztdVar2 = ztdVarArr[1];
        ztdVarArr[0] = ztdVar2;
        ztdVarArr[1] = ztdVar;
        this.y0.removeView(ztdVar2);
        this.y0.addView(ztdVarArr[0], this.y0.indexOfChild(ztdVarArr[1]) + 1);
        ztd ztdVar3 = ztdVarArr[0];
        this.C0 = ztdVar3;
        ztdVar3.setBackground(ztdVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        z1(false);
        x1();
        ztdVarArr[1].setVisibility(0);
        ztdVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new ug0(this, (byte) 14));
        this.h2.addListener(new otd(this, (byte) 0));
        this.h2.setInterpolator(d93.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().Y(oz5.b(tL_wallPaper2.document), this.L1, null, null, null, tL_wallPaper2.document.size, "jpg", tL_wallPaper2, 1);
        this.C0.f();
        this.b1 = tL_wallPaper2;
        this.J1 = this.O0[2].w;
        w1();
    }

    public final void n1(int i, int i2, boolean z) {
        zu7 zu7Var;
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
                k2f[] k2fVarArr = this.O0;
                if (i3 >= k2fVarArr.length) {
                    break;
                }
                k2f k2fVar = k2fVarArr[i3];
                if (k2fVar != null) {
                    k2fVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && ord.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof zu7) {
                zu7Var = (zu7) background;
            } else {
                zu7Var = new zu7();
                zu7Var.t(this.C0);
                if (this.I1) {
                    zu7Var.p(false);
                }
            }
            zu7 zu7Var2 = zu7Var;
            zu7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(zu7Var2);
            this.o1 = zu7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(pg0.c(this.m1), new int[]{this.e1, this.g1}));
            int X0 = an.X0(an.y0(this.e1, this.g1), false);
            this.p1 = X0;
            this.o1 = X0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int X02 = an.X0(this.e1, false);
            this.p1 = X02;
            this.o1 = X02;
        }
        int i4 = ord.Wc;
        boolean e1 = ord.e1(i4);
        ktd ktdVar = this.a;
        if (e1 && !(this.C0.getBackground() instanceof zu7)) {
            if (ord.r0() instanceof zu7) {
                getThemedColor(i4);
                ktdVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
            }
        } else {
            ktdVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            qsd.s(imageView, ord.Tc, ktdVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            qsd.s(imageView2, ord.Tc, ktdVar, PorterDuff.Mode.MULTIPLY);
        }
        ztd ztdVar = this.C0;
        if (ztdVar != null) {
            ztdVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (ord.I.o() && (this.C0.getBackground() instanceof zu7)) {
                u11 u11Var = this.Y0;
                if (u11Var != null) {
                    u11Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().V(((zu7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().V(null);
                u11 u11Var2 = this.Y0;
                if (u11Var2 != null) {
                    u11Var2.setTwoSided(false);
                }
            }
            u11 u11Var3 = this.Y0;
            if (u11Var3 != null) {
                u11Var3.setProgress(this.q1);
            }
        }
        etd etdVar = this.z0;
        if (etdVar != null) {
            etdVar.n1();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jud.o1(boolean):void");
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
        yw5 yw5Var = this.parentLayout;
        if (yw5Var != null && yw5Var.getBottomSheet() != null) {
            this.parentLayout.getBottomSheet().E(getThemedColor(ord.b5));
            if (this.b == 2 && this.O1 != 0) {
                this.parentLayout.getBottomSheet().u0(-16777216);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        e38.f(this.currentAccount).b(this, e38.v3);
        e38.e().b(this, e38.r4);
        e38.e().b(this, e38.s4);
        getNotificationCenter().b(this, e38.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            e38.e().b(this, e38.I4);
        }
        if (b == 2 || b == 1) {
            ord.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = ord.f0;
        } else {
            Point point = an.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / an.p));
            sb.append("_");
            this.L1 = ayb.j(sb, (int) (max / an.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            e38.e().b(this, e38.o4);
            e38.e().b(this, e38.n4);
            this.y1 = cx3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                at7.b0(this.currentAccount).p0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        e38.f(this.currentAccount).n(this, e38.v3);
        e38.e().n(this, e38.r4);
        e38.e().n(this, e38.s4);
        getNotificationCenter().n(this, e38.D5);
        mtd mtdVar = this.p0;
        if (mtdVar != null && this.V != null) {
            mtdVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            an.h3(new wbb((byte) 8));
        }
        int i = e38.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            e38.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            e38.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            e38.e().n(this, e38.o4);
            e38.e().n(this, e38.n4);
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
        ord.b = false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        ma2 ma2Var = this.t0;
        if (ma2Var != null) {
            ma2Var.f();
        }
        fud fudVar = this.A0;
        if (fudVar != null) {
            fudVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        ord.b = true;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                poe poeVar = this.o0;
                if (poeVar != null) {
                    an.B3(poeVar, getThemedColor(ord.m8));
                }
                u11 u11Var = this.Y0;
                if (u11Var != null) {
                    u11Var.setOuterColor(getThemedColor(ord.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                mk4.g(e, true);
            }
        } catch (Exception e2) {
            mk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (!z && this.b == 2) {
            this.a.k(null, null, null);
            e38.e().k(e38.I4, new Object[0]);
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

    public final void q1(zn1 zn1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        dra draVar = this.a.c.a[0];
        Bitmap bitmap = draVar.g;
        float f2 = 0.0f;
        if (bitmap != null && draVar.h == null) {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        } else {
            f = this.c2 + 0.0f;
        }
        float y = zn1Var.getY() - ((-this.C0.N) + 0.0f);
        int measuredHeight = this.C0.getMeasuredHeight();
        if (this.R1) {
            f2 = this.s1 * this.t1;
        }
        zn1Var.f0(y, f, f2, measuredHeight);
    }

    public final void r1() {
        if (this.y0 != null && this.P0 != null && this.w.g != 0) {
            SharedPreferences g1 = kq7.g1();
            if (!g1.getBoolean("bganimationhint", false)) {
                if (this.F0 == null) {
                    os5 os5Var = new os5(getParentActivity(), 8);
                    this.F0 = os5Var;
                    os5Var.setShowingDuration(5000L);
                    this.F0.setAlpha(0.0f);
                    this.F0.setVisibility(4);
                    this.F0.setText(qo6.M0(2131753705, null));
                    this.F0.setExtraTranslationY(an.M(6.0f));
                    this.p0.addView(this.F0, tzg.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                }
                an.i3(new lpb(this, g1, (byte) 28), 500L);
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
                    TLRPC.TL_wallPaper tL_wallPaper = this.b1;
                    if (tL_wallPaper == null) {
                        i6 = 0;
                    } else {
                        int indexOf = arrayList.indexOf(tL_wallPaper);
                        if (b == 2) {
                            i5 = 1;
                        } else {
                            i5 = 0;
                        }
                        i6 = indexOf + i5;
                    }
                    this.W0.g1(i6, (this.U0.getMeasuredWidth() - an.M(124.0f)) / 2);
                }
            }
        }
        if (b == 1 || b == 2) {
            k2f[] k2fVarArr = this.O0;
            if (z3) {
                c = 2;
            } else {
                c = 0;
            }
            k2fVarArr[c].setVisibility(0);
        }
        if (i == 1) {
            u11 u11Var = this.Y0;
            if (!u11Var.Q) {
                float f11 = this.q1;
                if (f11 < 0.0f) {
                    float f12 = -f11;
                    this.q1 = f12;
                    u11Var.setProgress(f12);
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
                    etd etdVar = this.z0;
                    Property property = View.TRANSLATION_Y;
                    if (i == 1) {
                        f8 = -an.M(21.0f);
                    } else {
                        f8 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(etdVar, property, f8));
                    k2f k2fVar = this.O0[2];
                    Property property2 = View.ALPHA;
                    if (z3) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(k2fVar, property2, f9));
                    k2f k2fVar2 = this.O0[0];
                    if (z3) {
                        f10 = 0.0f;
                    } else {
                        f10 = 1.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(k2fVar2, property2, f10));
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property2, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property2, 0.0f));
                    }
                    an.x1(this.a0.I[1]);
                } else if (b == 2) {
                    etd etdVar2 = this.z0;
                    Property property3 = View.TRANSLATION_Y;
                    int i12 = -frameLayoutArr[i].getMeasuredHeight();
                    if (this.F1 == null) {
                        i11 = 0;
                    }
                    int M = an.M(i11 + 72) + i12;
                    if (e1()) {
                        i4 = an.n;
                    } else {
                        i4 = 0;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(etdVar2, property3, M + i4));
                    k2f k2fVar3 = this.O0[2];
                    Property property4 = View.ALPHA;
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(k2fVar3, property4, f7));
                    k2f k2fVar4 = this.O0[0];
                    if (z3) {
                        f13 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(k2fVar4, property4, f13));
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
                    an.x1(this.a0.I[1]);
                }
            } else {
                etd etdVar3 = this.z0;
                Property property5 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(etdVar3, property5, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property5, frameLayout2.getMeasuredHeight()));
                k2f k2fVar5 = this.O0[0];
                Property property6 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(k2fVar5, property6, 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], property6, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.C0, property6, 1.0f));
            }
            this.w1.playTogether(arrayList2);
            this.w1.addListener(new rtd(this, z, i3, i, z3));
            this.w1.setInterpolator(d93.g);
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
                etd etdVar4 = this.z0;
                if (i == 1) {
                    f4 = -an.M(21.0f);
                } else {
                    f4 = 0.0f;
                }
                etdVar4.setTranslationY(f4);
                k2f k2fVar6 = this.O0[2];
                if (z3) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                k2fVar6.setAlpha(f5);
                k2f k2fVar7 = this.O0[0];
                if (z3) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                k2fVar7.setAlpha(f6);
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                an.x1(this.a0.I[1]);
            } else if (b == 2) {
                etd etdVar5 = this.z0;
                if (i == 0) {
                    f = 343.0f;
                } else {
                    f = 316.0f;
                }
                int i13 = -an.M(f);
                if (this.F1 == null) {
                    i11 = 0;
                }
                int M2 = an.M(i11 + 72) + i13;
                if (e1()) {
                    i2 = an.n;
                } else {
                    i2 = 0;
                }
                etdVar5.setTranslationY(M2 + i2);
                k2f k2fVar8 = this.O0[2];
                if (z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                k2fVar8.setAlpha(f2);
                k2f k2fVar9 = this.O0[0];
                if (z3) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                k2fVar9.setAlpha(f3);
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
                an.x1(this.a0.I[1]);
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
        k2f[] k2fVarArr2 = this.O0;
        if (!z3) {
            c3 = 2;
        }
        k2fVarArr2[c3].setVisibility(4);
    }

    @Override
    public final void setResourceProvider(krd krdVar) {
        this.a.a = krdVar;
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + an.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ek1 ek1Var = new ek1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = ek1Var;
        ek1Var.setOnTouchListener(new q72((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new fk1(this, (byte) 3));
        this.o2.addListener(new otd(this, (byte) 4));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(tz3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        an.h3(new wsd(this, (byte) 2));
    }

    public final void u1(boolean z) {
        int i = (this.O1 > 0L ? 1 : (this.O1 == 0L ? 0 : -1));
        if (i > 0) {
            this.E1.c(qo6.M0(2131754165, null));
        } else if (i < 0) {
            TLRPC.Chat O0 = getMessagesController().O0(Long.valueOf(-this.O1));
            aud audVar = this.E1;
            if (O0 != null) {
                audVar.c(qo6.a0(null, null, 2131754166, O0.title));
                opc opcVar = this.a2;
                if (opcVar != null && opcVar.level < b1()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                    hr2 hr2Var = this.v1;
                    if (hr2Var == null) {
                        hr2Var = new hr2(2131231990, 0);
                        this.v1 = hr2Var;
                        hr2Var.n = 1;
                    }
                    spannableStringBuilder.setSpan(hr2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) qo6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
                    this.E1.b(spannableStringBuilder, z);
                    return;
                }
                opc opcVar2 = this.a2;
                if (opcVar2 == null) {
                    if (this.O1 < 0 && !this.Y1 && !this.Z1 && opcVar2 == null) {
                        this.Y1 = true;
                        getMessagesController().I0().a(this.O1, new zsd(this, (byte) 1));
                        return;
                    }
                    return;
                }
                this.E1.b(null, z);
                return;
            }
            audVar.c(qo6.a0(null, null, 2131754166, qo6.M0(2131754900, null).toLowerCase()));
        } else {
            this.E1.c(qo6.M0(2131754167, null));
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
        if (!(obj instanceof TLRPC.TL_wallPaper)) {
            if (obj instanceof x17) {
                x17 x17Var = (x17) obj;
                TLRPC.Photo photo = x17Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize y = hk4.y(photo.sizes, this.M1, true, null, false);
                    hk4.I(this.currentAccount);
                    file = hk4.M(y, null, true, true);
                    str = hk4.t(null, y);
                    i = y.size;
                } else {
                    file = nz5.w(x17Var.C);
                    str = file.getName();
                    i = x17Var.G;
                }
                j = i;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
            } else {
                return;
            }
        } else {
            TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) obj;
            String t = hk4.t(null, tL_wallPaper.document);
            if (!TextUtils.isEmpty(t)) {
                hk4.I(this.currentAccount);
                File M = hk4.M(tL_wallPaper.document, null, true, true);
                j = tL_wallPaper.document.size;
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
            cx3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j != 0 && this.O1 == 0) {
                    this.x0.setSubtitle(an.j0(j, false, false));
                } else {
                    this.x0.setSubtitle(null);
                }
            }
        } else {
            cx3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(qo6.M0(2131748417, null));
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
            aud audVar = this.E1;
            if (audVar != null) {
                if (exists) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                audVar.setAlpha(f);
            }
            aud audVar2 = this.F1;
            if (audVar2 != null) {
                if (exists) {
                    f3 = 1.0f;
                }
                audVar2.setAlpha(f3);
            }
        } else {
            this.f.setEnabled(exists);
            t7 t7Var = this.f;
            if (exists) {
                f3 = 1.0f;
            }
            t7Var.setAlpha(f3);
        }
    }

    public final void x1() {
        this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
        this.C0.invalidate();
        this.U0.n1();
        if (this.q1 >= 0.0f) {
            this.C0.getImageReceiver().V(null);
        } else {
            if (Build.VERSION.SDK_INT >= 29) {
                this.C0.getImageReceiver().O(null);
            }
            if (this.C0.getBackground() instanceof zu7) {
                this.C0.getImageReceiver().V(((zu7) this.C0.getBackground()).h);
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
            TLRPC.TL_wallPaper tL_wallPaper = this.b1;
            if (tL_wallPaper != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEnabled == z) {
                return;
            }
            if (tL_wallPaper == null) {
                this.O0[0].a(false, true);
            }
            k2f k2fVar = this.O0[0];
            if (this.b1 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            k2fVar.setEnabled(z2);
            if (this.b1 != null) {
                this.O0[0].setVisibility(0);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            int M = (an.M(9.0f) + ((FrameLayout.LayoutParams) this.O0[1].getLayoutParams()).width) / 2;
            k2f k2fVar2 = this.O0[0];
            Property property = View.ALPHA;
            if (this.b1 == null) {
                f3 = 0.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(k2fVar2, property, f3));
            k2f k2fVar3 = this.O0[0];
            Property property2 = View.TRANSLATION_X;
            if (this.b1 != null) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(k2fVar3, property2, f2));
            k2f k2fVar4 = this.O0[1];
            if (this.b1 == null) {
                f4 = -M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(k2fVar4, property2, f4));
            animatorSet.setInterpolator(d93.g);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new qtd(this));
            animatorSet.start();
            return;
        }
        if (this.b1 == null && (this.G1 instanceof g3f)) {
            this.O0[2].a(false, true);
        }
        k2f[] k2fVarArr = this.O0;
        if (this.b1 != null) {
            c = 2;
        } else {
            c = 0;
        }
        k2fVarArr[c].setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        k2f k2fVar5 = this.O0[2];
        Property property3 = View.ALPHA;
        if (this.b1 != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(k2fVar5, property3, f);
        k2f k2fVar6 = this.O0[0];
        if (this.b1 != null) {
            f3 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(k2fVar6, property3, f3));
        animatorSet2.addListener(new ptd(this));
        animatorSet2.setInterpolator(d93.g);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }

    public final void z1(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jud.z1(boolean):void");
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void n(long j, long j2) {
    }

    public jud(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new ktd(this);
        this.d = true;
        this.n = 1;
        crd crdVar = new crd(this, 0, false);
        this.W = crdVar;
        crd crdVar2 = new crd(this, 0, true);
        this.X = crdVar2;
        crd crdVar3 = new crd(this, 1, false);
        this.Y = crdVar3;
        crd crdVar4 = new crd(this, 1, true);
        this.Z = crdVar4;
        this.c0 = -1;
        this.d0 = new wsd(this, (byte) 0);
        this.B0 = new ztd[2];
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
        this.X1 = new k45(getParentActivity(), new zl8(this, (byte) 27));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof g3f) {
            g3f g3fVar = (g3f) obj;
            this.J1 = g3fVar.i;
            TLRPC.TL_wallPaper tL_wallPaper = g3fVar.g;
            this.b1 = tL_wallPaper;
            if (tL_wallPaper != null) {
                float f = g3fVar.h;
                this.q1 = f;
                if (f < 0.0f && !ord.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        crdVar.v = true;
        crdVar3.v = true;
        crdVar2.v = true;
        crdVar4.v = true;
    }

    public jud(nrd nrdVar) {
        this(nrdVar, false, 0, false, false);
    }
}
