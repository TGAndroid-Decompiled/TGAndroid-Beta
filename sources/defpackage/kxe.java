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
public class kxe extends e implements js3, ss7 {
    public hxe A0;
    public w4g A1;
    public final exe[] B0;
    public Bitmap B1;
    public exe C0;
    public Bitmap C1;
    public FrameLayout D0;
    public float D1;
    public FrameLayout E0;
    public fxe E1;
    public xj5 F0;
    public fxe F1;
    public AnimatorSet G0;
    public Object G1;
    public final int H;
    public swe H0;
    public Bitmap H1;
    public final int I;
    public uwe I0;
    public boolean I1;
    public final int J;
    public uwe J0;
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
    public jxe N1;
    public final long O;
    public j4g[] O0;
    public long O1;
    public final long P;
    public j4g[] P0;
    public boolean P1;
    public final long Q;
    public final FrameLayout[] Q0;
    public boolean Q1;
    public final float R;
    public final TextView[] R0;
    public boolean R1;
    public final String S;
    public final TextView[] S0;
    public a79 S1;
    public final int T;
    public final FrameLayout[] T0;
    public t7 T1;
    public long U;
    public pve U0;
    public ValueAnimator U1;
    public l95 V;
    public ixe V0;
    public qe8 V1;
    public final oue W;
    public l86 W0;
    public twe W1;
    public final oue X;
    public xi5 X0;
    public final ux4 X1;
    public final oue Y;
    public i01 Y0;
    public boolean Y1;
    public final oue Z;
    public ArrayList Z0;
    public boolean Z1;
    public final wwe a;
    public q a0;
    public final HashMap a1;
    public osd a2;
    public final byte b;
    public int b0;
    public mbd b1;
    public float b2;
    public Scroller c;
    public int c0;
    public mbd c1;
    public float c2;
    public final boolean d;
    public final Runnable d0;
    public mbd d1;
    public float d2;
    public s52 e;
    public boolean e0;
    public int e1;
    public float e2;
    public t7 f;
    public i91 f0;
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
    public final zue j0;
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
    public ei1 m2;
    public int n;
    public ArrayList n0;
    public int n1;
    public float n2;
    public erf o0;
    public int o1;
    public ValueAnimator o2;
    public c4a p0;
    public int p1;
    public UndoView q0;
    public float q1;
    public Drawable r;
    public FrameLayout r0;
    public float r1;
    public int s;
    public rb9 s0;
    public float s1;
    public qma t0;
    public float t1;
    public ds4 u0;
    public gxe u1;
    public z77 v0;
    public fn2 v1;
    public final yue w;
    public boolean w0;
    public AnimatorSet w1;
    public boolean x;
    public a x0;
    public final PorterDuff.Mode x1;
    public final int y;
    public m7 y0;
    public int y1;
    public qwe z0;
    public mf0 z1;

    public kxe(zue zueVar, boolean z, int i, boolean z2, boolean z3) {
        super(null);
        yue i2;
        this.a = new wwe(this);
        this.d = true;
        this.n = 1;
        oue oueVar = new oue(this, 0, false);
        this.W = oueVar;
        oue oueVar2 = new oue(this, 0, true);
        this.X = oueVar2;
        oue oueVar3 = new oue(this, 1, false);
        this.Y = oueVar3;
        oue oueVar4 = new oue(this, 1, true);
        this.Z = oueVar4;
        this.c0 = -1;
        this.d0 = new hwe(this, (byte) 0);
        this.B0 = new exe[2];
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
        this.X1 = new ux4(getParentActivity(), new m59(this, (byte) 20));
        this.Y1 = false;
        this.Z1 = false;
        this.b = i;
        this.k0 = z3;
        this.j0 = zueVar;
        this.m0 = z;
        this.l0 = z2;
        if (i == 1) {
            i2 = zueVar.i(!z2);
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
            i2 = zueVar.i(false);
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
            ave.M = ave.B0();
            ave.O = true;
            ave.P = true;
            ave.q(zueVar, false, false);
        }
        ws7.e().k(ws7.D4, new Object[0]);
        oueVar.v = true;
        oueVar3.v = true;
        oueVar2.v = true;
        oueVar4.v = true;
    }

    public final void A1(boolean r24) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxe.A1(boolean):void");
    }

    public final void B1() {
        int childCount = this.U0.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = this.U0.getChildAt(i);
            if (childAt instanceof m78) {
                ((m78) childAt).w(true);
            }
        }
    }

    @Override
    public final void G(boolean z) {
        x1();
    }

    @Override
    public final void S(String str) {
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
        exe exeVar = this.C0;
        if (z) {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(exeVar, View.SCALE_X, this.D1), ObjectAnimator.ofFloat(this.C0, View.SCALE_Y, this.D1));
        } else {
            animatorSet2.playTogether(ObjectAnimator.ofFloat(exeVar, View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.C0, View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.C0, View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.C0, View.TRANSLATION_Y, 0.0f));
        }
        this.G0.setInterpolator(t43.g);
        this.G0.addListener(new ywe(this, (byte) 3));
        this.G0.start();
    }

    public final void W0(boolean r34) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxe.W0(boolean):void");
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
        ave.o();
        ws7.e().n(this, ws7.I4);
        yue yueVar = this.w;
        if (b == 1) {
            if (this.l0) {
                yueVar.c = this.y;
                yueVar.d = this.H;
                yueVar.e = this.I;
                yueVar.f = this.J;
                yueVar.g = this.K;
                yueVar.h = this.L;
                yueVar.i = this.M;
                yueVar.j = this.N;
                yueVar.k = this.O;
                yueVar.l = this.P;
                yueVar.m = this.Q;
                yueVar.n = this.T;
                yueVar.o = this.S;
                yueVar.p = this.R;
            }
            ave.y1(this.j0, false, true, false, false, false);
        } else {
            if (yueVar != null) {
                ave.y1(this.j0, false, this.m0, false, false, false);
            }
            ((ActionBarLayout) this.parentLayout).W(false, false);
            if (this.m0) {
                zue zueVar = this.j0;
                if (zueVar.b != null && ave.H.get(zueVar.k()) == null) {
                    new File(zueVar.b).delete();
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
            pm.p2(colorMatrix, 0.94f);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxe.Z0(boolean):boolean");
    }

    public final void a1() {
        int themedColor;
        s52 s52Var = this.e;
        int i = 0;
        if (s52Var != null) {
            s52Var.J(getThemedColor(ave.A8));
            this.e.P(getThemedColor(ave.y8), false);
        }
        if (this.r != null && (themedColor = getThemedColor(ave.X5)) != this.s) {
            this.s = themedColor;
            this.r.setColorFilter(new PorterDuffColorFilter(themedColor, PorterDuff.Mode.MULTIPLY));
        }
        swe sweVar = this.H0;
        if (sweVar != null) {
            sweVar.invalidate();
        }
        if (this.u1 != null) {
            fo5 fo5Var = this.parentLayout;
            if (fo5Var != null && fo5Var.getBottomSheet() != null) {
                this.parentLayout.getBottomSheet().E(getThemedColor(ave.b5));
                if (this.b == 2 && this.O1 != 0) {
                    this.parentLayout.getBottomSheet().t0(-16777216);
                }
            } else {
                setNavigationBarColor(getThemedColor(ave.b5));
            }
        }
        if (this.O0 != null) {
            int i2 = 0;
            while (true) {
                j4g[] j4gVarArr = this.O0;
                if (i2 >= j4gVarArr.length) {
                    break;
                }
                j4g j4gVar = j4gVarArr[i2];
                if (j4gVar != null) {
                    j4gVar.invalidate();
                }
                i2++;
            }
        }
        if (this.P0 != null) {
            while (true) {
                j4g[] j4gVarArr2 = this.P0;
                if (i >= j4gVarArr2.length) {
                    break;
                }
                j4g j4gVar2 = j4gVarArr2[i];
                if (j4gVar2 != null) {
                    j4gVar2.invalidate();
                }
                i++;
            }
        }
        TextView textView = this.j2;
        if (textView != null) {
            bwe.X(textView, ave.A6, this.a);
        }
        q qVar = this.a0;
        if (qVar != null) {
            qVar.invalidate();
        }
        ds4 ds4Var = this.u0;
        if (ds4Var != null) {
            ds4Var.updateColors();
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.c5));
        hashSet.add(Integer.valueOf(ave.b5));
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.Yb));
        hashSet.add(Integer.valueOf(ave.Zd));
        hashSet.add(Integer.valueOf(ave.dc));
        hashSet.add(Integer.valueOf(ave.Yd));
        hashSet.add(Integer.valueOf(ave.Qb));
        hashSet.add(Integer.valueOf(ave.Ld));
        hashSet.add(Integer.valueOf(ave.Ob));
        hashSet.add(Integer.valueOf(ave.Jd));
        hashSet.add(Integer.valueOf(ave.Lb));
        hashSet.add(Integer.valueOf(ave.Fd));
        hashSet.add(Integer.valueOf(ave.dd));
        hashSet.add(Integer.valueOf(ave.xb));
        hashSet.add(Integer.valueOf(ave.wb));
        hashSet.add(Integer.valueOf(ave.vb));
        hashSet.add(Integer.valueOf(ave.ub));
        hashSet.add(Integer.valueOf(ave.Qc));
        hashSet.add(Integer.valueOf(ave.Pc));
        hashSet.add(Integer.valueOf(ave.nb));
        hashSet.add(Integer.valueOf(ave.mb));
        hashSet.add(Integer.valueOf(ave.lb));
        hashSet.add(Integer.valueOf(ave.na));
        hashSet.add(Integer.valueOf(ave.Oc));
        hashSet.add(Integer.valueOf(ave.la));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.Ej));
        hashSet.add(Integer.valueOf(ave.Cj));
        hashSet.add(Integer.valueOf(ave.De));
        hashSet.add(Integer.valueOf(ave.Ee));
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.v8));
    }

    public final int b1() {
        if (gd2.U(this.currentAccount, -this.O1)) {
            return getMessagesController().r4.y2.f();
        }
        return getMessagesController().r4.q2.f();
    }

    public final ArrayList c1() {
        q20 q20Var = new q20(this, (byte) 22);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new dwe(this.o0, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.m8));
        arrayList.add(new dwe(this.actionBar, 134217728, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.w8));
        arrayList.add(new dwe(this.actionBar, 67108864, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.x8));
        arrayList.add(new dwe(this.x0, Integer.MIN_VALUE, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.A8));
        arrayList.add(new dwe(this.x0, 1073741824, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var, ave.y8));
        q qVar = this.a0;
        if (qVar != null) {
            t7 t7Var = qVar.M;
            EditTextBoldCursor[] editTextBoldCursorArr = qVar.I;
            for (int i = 0; i < editTextBoldCursorArr.length; i++) {
                arrayList.add(new dwe(editTextBoldCursorArr[i], 8390656, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.F6));
                arrayList.add(new dwe(editTextBoldCursorArr[i], 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.e6));
                arrayList.add(new dwe(editTextBoldCursorArr[i], 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.f6));
            }
            arrayList.add(new dwe(qVar.J, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, ave.C5));
            if (t7Var != null) {
                q20 q20Var2 = new q20(qVar, (byte) 5);
                arrayList.add(new dwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var2, ave.A6));
                arrayList.add(new dwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var2, ave.y8));
                arrayList.add(new dwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var2, ave.z8));
                arrayList.add(new dwe(t7Var, 0, (Class[]) null, (Paint) null, (Drawable[]) null, q20Var2, ave.A8));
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
            oue oueVar = this.W;
            oue oueVar2 = this.Y;
            arrayList.add(new dwe(this.z0, 0, new Class[]{hc2.class}, (Paint) null, new Drawable[]{oueVar, oueVar2}, (cwe) null, ave.ob));
            arrayList.add(new dwe(this.z0, 0, new Class[]{hc2.class}, (Paint) null, new Drawable[]{oueVar, oueVar2}, (cwe) null, ave.pb));
            arrayList.add(new dwe(this.z0, 0, new Class[]{hc2.class}, (Paint) null, new Drawable[]{oueVar, oueVar2}, (cwe) null, ave.qb));
            arrayList.add(new dwe(this.z0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Hd));
            arrayList.add(new dwe(this.z0, 0, new Class[]{hc2.class}, (Paint) null, (Drawable[]) null, (cwe) null, ave.Nb));
        }
        for (int i6 = 0; i6 < arrayList.size(); i6++) {
            ((dwe) arrayList.get(i6)).n = this.a;
        }
        return arrayList;
    }

    @Override
    public final android.view.View createView(android.content.Context r53) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxe.createView(android.content.Context):android.view.View");
    }

    public final boolean d1(int r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxe.d1(int):boolean");
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        mbd mbdVar;
        String str;
        if (i == ws7.v3) {
            if (this.O1 == ((Long) objArr[2]).longValue()) {
                this.a2 = (osd) objArr[0];
                v1(true);
            }
        } else if (i == ws7.r4) {
            rb9 rb9Var = this.s0;
            if (rb9Var != null) {
                int childCount = rb9Var.getChildCount();
                for (int i3 = 0; i3 < childCount; i3++) {
                    View childAt = this.s0.getChildAt(i3);
                    if (childAt instanceof hh3) {
                        ((hh3) childAt).h0(0, true);
                    }
                }
            }
        } else if (i == ws7.s4) {
            qwe qweVar = this.z0;
            if (qweVar != null) {
                qweVar.n1();
            }
        } else if (i == ws7.I4) {
            if (this.y0 != null) {
                o1(true);
            }
        } else if (i == ws7.o4) {
            Object obj = this.G1;
            if (obj instanceof h5g) {
                h5g h5gVar = (h5g) obj;
                if (h5gVar.a == null) {
                    h5gVar.a = (String) objArr[0];
                }
            }
        } else {
            long j = 0;
            if (i == ws7.n4) {
                ArrayList arrayList = (ArrayList) objArr[0];
                this.Z0.clear();
                HashMap hashMap = this.a1;
                hashMap.clear();
                int size = arrayList.size();
                boolean z = false;
                for (int i4 = 0; i4 < size; i4++) {
                    ibd ibdVar = (ibd) arrayList.get(i4);
                    if ((ibdVar instanceof mbd) && ibdVar.pattern) {
                        TLRPC.Document document = ibdVar.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(ibdVar);
                            hashMap.put(Long.valueOf(ibdVar.document.id), ibdVar);
                        }
                        yue yueVar = this.w;
                        if (yueVar != null && (str = yueVar.o) != null && str.equals(ibdVar.slug)) {
                            this.b1 = (mbd) ibdVar;
                            o1(false);
                            x1();
                        } else if (yueVar == null) {
                            mbd mbdVar2 = this.b1;
                            if (mbdVar2 != null) {
                                String str2 = mbdVar2.slug;
                                if (str2 != null) {
                                    if (!str2.equals(ibdVar.slug)) {
                                    }
                                }
                            }
                        }
                        z = true;
                    }
                }
                if (!z && (mbdVar = this.b1) != null) {
                    this.Z0.add(0, mbdVar);
                }
                ixe ixeVar = this.V0;
                if (ixeVar != null) {
                    ixeVar.f();
                }
                int size2 = arrayList.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    ibd ibdVar2 = (ibd) arrayList.get(i5);
                    if (ibdVar2 instanceof mbd) {
                        j = cw6.s(j, ibdVar2.id);
                    }
                }
                ?? tLMethod = new TLMethod();
                tLMethod.hash = j;
                ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new owe(this, (byte) 1)), this.classGuid);
            } else if (i == ws7.D5 && this.O1 != 0) {
                finishFragment();
            }
        }
    }

    public boolean e1() {
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && fo5Var.getBottomSheet() != null) {
            return true;
        }
        return false;
    }

    public final void f1() {
        float f;
        qe8 qe8Var = this.V1;
        if (qe8Var != null) {
            qe8Var.invalidate();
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
                j4g[] j4gVarArr = this.O0;
                if (i3 >= j4gVarArr.length) {
                    break;
                }
                j4g j4gVar = j4gVarArr[i3];
                if (j4gVar != null) {
                    if (this.R1) {
                        f = this.s1 * this.t1;
                    } else {
                        f = 0.0f;
                    }
                    j4gVar.setDimAmount(f);
                    this.O0[i3].invalidate();
                }
                i3++;
            }
        }
        if (this.s0 != null) {
            for (int i4 = 0; i4 < this.s0.getChildCount(); i4++) {
                View childAt = this.s0.getChildAt(i4);
                if (childAt instanceof wl1) {
                    r1((wl1) childAt);
                    childAt.invalidate();
                }
            }
        }
        if (this.z0 != null) {
            for (int i5 = 0; i5 < this.z0.getChildCount(); i5++) {
                View childAt2 = this.z0.getChildAt(i5);
                if (childAt2 instanceof wl1) {
                    r1((wl1) childAt2);
                    childAt2.invalidate();
                }
            }
        }
        fxe fxeVar = this.E1;
        if (fxeVar != null) {
            fxeVar.invalidate();
        }
        fxe fxeVar2 = this.F1;
        if (fxeVar2 != null) {
            fxeVar2.invalidate();
        }
        swe sweVar = this.H0;
        if (sweVar != null) {
            sweVar.invalidate();
        }
    }

    public final void g1(vh1 vh1Var) {
        if (getParentActivity() == null) {
            return;
        }
        z76 z76Var = new z76(23, this.currentAccount, this.a, getParentActivity(), this);
        z76Var.n1(vh1Var);
        z76Var.m1(this.a2, true);
        z76Var.o1(this.O1);
        if (!e1()) {
            z76Var.K2 = new hwe(this, (byte) 1);
        }
        showDialog(z76Var);
    }

    @Override
    public final int getObserverTag() {
        return this.y1;
    }

    @Override
    public final wue getResourceProvider() {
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
        yue i;
        zue zueVar = ave.M;
        if (zueVar == null) {
            return;
        }
        int i2 = zueVar.d0;
        if (i2 >= 0) {
            i = (yue) zueVar.e0.get(i2);
        } else {
            i = zueVar.i(false);
        }
        if (this.w != null) {
            j1();
            ave.y1(this.j0, true, false, false, false, false);
            if (ave.M != null) {
                ave.O = false;
                ave.P = false;
                ave.M = null;
            }
            ave.q(this.j0, true, this.k0);
            ((ActionBarLayout) this.parentLayout).W(false, false);
        } else {
            ((ActionBarLayout) this.parentLayout).W(false, false);
            File file = new File(this.j0.b);
            zue zueVar2 = this.j0;
            ave.r(file, zueVar2.a, zueVar2.J, false);
            gg7.w1(this.j0.I).N4(this.j0, null, false, false);
            SharedPreferences.Editor edit = org.telegram.messenger.a.b.getSharedPreferences("themeconfig", 0).edit();
            edit.putString("lastDayTheme", this.j0.k());
            edit.commit();
        }
        e eVar = (e) getParentLayout().getFragmentStack().get(Math.max(0, getParentLayout().getFragmentStack().size() - 2));
        finishFragment();
        if (this.b == 0) {
            ws7.e().k(ws7.y4, zueVar, i, Boolean.valueOf(this.m0));
        }
        ave.M1(eVar);
    }

    public final void i1(TLObject tLObject) {
        mbd mbdVar;
        String str;
        boolean z = tLObject instanceof nfd;
        yue yueVar = this.w;
        if (z) {
            nfd nfdVar = (nfd) tLObject;
            this.Z0.clear();
            HashMap hashMap = this.a1;
            hashMap.clear();
            int size = nfdVar.wallpapers.size();
            boolean z2 = false;
            for (int i = 0; i < size; i++) {
                if (nfdVar.wallpapers.get(i) instanceof mbd) {
                    mbd mbdVar2 = (mbd) nfdVar.wallpapers.get(i);
                    if (mbdVar2.pattern) {
                        TLRPC.Document document = mbdVar2.document;
                        if (document != null && !hashMap.containsKey(Long.valueOf(document.id))) {
                            this.Z0.add(mbdVar2);
                            hashMap.put(Long.valueOf(mbdVar2.document.id), mbdVar2);
                        }
                        if (yueVar != null && (str = yueVar.o) != null && str.equals(mbdVar2.slug)) {
                            this.b1 = mbdVar2;
                            o1(false);
                            x1();
                        } else if (yueVar == null) {
                            mbd mbdVar3 = this.b1;
                            if (mbdVar3 != null) {
                                String str2 = mbdVar3.slug;
                                if (str2 != null) {
                                    if (!str2.equals(mbdVar2.slug)) {
                                    }
                                }
                            }
                        }
                        z2 = true;
                    }
                }
            }
            if (!z2 && (mbdVar = this.b1) != null) {
                this.Z0.add(0, mbdVar);
            }
            ixe ixeVar = this.V0;
            if (ixeVar != null) {
                ixeVar.f();
            }
            wi7.c0(this.currentAccount).v1(1, nfdVar.wallpapers);
        }
        if (this.b1 == null && yueVar != null && !TextUtils.isEmpty(yueVar.o)) {
            ?? tLMethod = new TLMethod();
            ?? tLObject2 = new TLObject();
            tLObject2.slug = yueVar.o;
            tLMethod.wallpaper = tLObject2;
            ConnectionsManager.getInstance(this.currentAccount).bindRequestToGuid(getConnectionsManager().sendRequest(tLMethod, new owe(this, (byte) 0)), this.classGuid);
        }
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        if (this.b == 2) {
            if (this.f2 && motionEvent != null) {
                if (motionEvent.getY() > a.getCurrentActionBarHeight() + pm.m) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    public final void j1() {
        mbd mbdVar;
        yue yueVar = this.w;
        if (yueVar != null && !TextUtils.isEmpty(yueVar.o) && (mbdVar = this.b1) != null && mbdVar.document != null) {
            try {
                le4.I(this.currentAccount);
                s4g.e(am5.c(yueVar.o), new yab(le4.M(this.b1.document, null, true, true), (byte) 3));
            } catch (Throwable th) {
                qe4.g(th, true);
            }
        }
    }

    public final void k1() {
        l1(2, true);
    }

    public final void l1(int i, boolean z) {
        yue yueVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (getParentActivity() != null && this.n != i && this.w1 == null && (yueVar = this.w) != null) {
            if (z && i == 2 && (ave.c1() || yueVar.j == 4294967296L)) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                String M0 = rf6.M0(2131752493, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M0;
                if (ave.c1() && (!ave.c1() || ave.I.m0.d == 0)) {
                    bfVar.X = rf6.M0(2131752472, null);
                    alertDialog$Builder.j(rf6.M0(2131752495, null), new jwe(this, (byte) 7));
                    alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                } else {
                    bfVar.X = rf6.M0(2131752492, null);
                    alertDialog$Builder.j(rf6.M0(2131745646, null), new jwe(this, (byte) 5));
                    alertDialog$Builder.g(rf6.M0(2131751694, null), new jwe(this, (byte) 6));
                }
                showDialog(bfVar);
                return;
            }
            int i9 = this.n;
            this.n = i;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.h.setText(rf6.M0(2131751937, null));
                        if (yueVar.f != 0) {
                            if (yueVar.h != 0) {
                                i8 = 4;
                            } else if (yueVar.g != 0) {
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
                        this.a0.e(yueVar.h, 3);
                        this.a0.e(yueVar.g, 2);
                        this.a0.e(yueVar.f, 1);
                        q qVar2 = this.a0;
                        int i10 = yueVar.e;
                        if (i10 == 0) {
                            i10 = yueVar.c;
                        }
                        qVar2.e(i10, 0);
                        this.P0[1].b(0, yueVar.e);
                        this.P0[1].b(1, yueVar.f);
                        this.P0[1].b(2, yueVar.g);
                        this.P0[1].b(3, yueVar.h);
                        if (yueVar.g != 0) {
                            hxe hxeVar = this.A0;
                            if (i9 == 1) {
                                hxeVar.i(0);
                            } else {
                                hxeVar.g(0);
                            }
                        } else if (i9 == 2) {
                            this.A0.s(0);
                        }
                        this.z0.C0(0, pm.M(60.0f), null);
                        s1();
                    }
                    i2 = i9;
                } else {
                    this.h.setText(rf6.M0(2131751939, null));
                    int themedColor = getThemedColor(ave.ye);
                    int i11 = ave.ze;
                    if (ave.e1(i11)) {
                        i4 = getThemedColor(i11);
                    } else {
                        i4 = 0;
                    }
                    int i12 = ave.Ae;
                    if (ave.e1(i12)) {
                        i5 = getThemedColor(i12);
                    } else {
                        i5 = 0;
                    }
                    int i13 = ave.Be;
                    if (ave.e1(i13)) {
                        i6 = getThemedColor(i13);
                    } else {
                        i6 = 0;
                    }
                    long j = yueVar.k;
                    int i14 = (int) j;
                    if (i14 == 0 && j != 0) {
                        i4 = 0;
                    }
                    long j2 = yueVar.l;
                    int i15 = (int) j2;
                    if (i15 == 0 && j2 != 0) {
                        i5 = 0;
                    }
                    long j3 = yueVar.m;
                    int i16 = (int) j3;
                    if (i16 == 0 && j3 != 0) {
                        i6 = 0;
                    }
                    int i17 = (int) yueVar.j;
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
                    if (i2 != 1 && yueVar.g != 0) {
                        this.A0.g(0);
                    } else {
                        this.A0.i(0);
                    }
                    this.z0.C0(0, pm.M(60.0f), null);
                }
            } else {
                i2 = i9;
                this.h.setText(rf6.M0(2131751938, null));
                if (yueVar.d != 0) {
                    i3 = 2;
                } else {
                    i3 = 1;
                }
                q qVar8 = this.a0;
                d1(1);
                qVar8.f(1, 2, i3, false);
                this.a0.e(yueVar.c, 0);
                int i18 = yueVar.d;
                if (i18 != 0) {
                    this.a0.e(i18, 1);
                }
                if (i2 == 2 || (i2 == 3 && yueVar.g != 0)) {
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
        mbd mbdVar;
        if (i >= 0 && i < this.Z0.size()) {
            mbdVar = (mbd) this.Z0.get(i);
        } else {
            mbdVar = this.d1;
        }
        mbd mbdVar2 = mbdVar;
        if (mbdVar2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.h2;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h2.cancel();
        }
        exe[] exeVarArr = this.B0;
        exe exeVar = exeVarArr[0];
        exe exeVar2 = exeVarArr[1];
        exeVarArr[0] = exeVar2;
        exeVarArr[1] = exeVar;
        this.y0.removeView(exeVar2);
        this.y0.addView(exeVarArr[0], this.y0.indexOfChild(exeVarArr[1]) + 1);
        exe exeVar3 = exeVarArr[0];
        this.C0 = exeVar3;
        exeVar3.setBackground(exeVarArr[1].getBackground());
        this.C0.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
        A1(false);
        y1();
        exeVarArr[1].setVisibility(0);
        exeVarArr[1].setAlpha(1.0f);
        this.C0.setVisibility(0);
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.h2 = ofFloat;
        ofFloat.addUpdateListener(new vf0(this, (byte) 14));
        this.h2.addListener(new ywe(this, (byte) 0));
        this.h2.setInterpolator(t43.f);
        this.h2.setDuration(300L);
        this.h2.start();
        this.C0.getImageReceiver().v1 = (short) 300;
        this.C0.getImageReceiver().X(tq5.c(mbdVar2.document), this.L1, null, null, null, mbdVar2.document.size, "jpg", mbdVar2, 1);
        this.C0.f();
        this.b1 = mbdVar2;
        this.J1 = this.O0[2].w;
        x1();
    }

    public final void n1(int i, int i2, boolean z) {
        vk7 vk7Var;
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
                j4g[] j4gVarArr = this.O0;
                if (i3 >= j4gVarArr.length) {
                    break;
                }
                j4g j4gVar = j4gVarArr[i3];
                if (j4gVar != null) {
                    j4gVar.b(i2, i);
                }
                i3++;
            }
        }
        if (this.h1 != 0) {
            if (this.Y0 != null && ave.I.o()) {
                this.Y0.setTwoSided(true);
            }
            Drawable background = this.C0.getBackground();
            if (background instanceof vk7) {
                vk7Var = (vk7) background;
            } else {
                vk7Var = new vk7();
                vk7Var.t(this.C0);
                if (this.I1) {
                    vk7Var.p(false);
                }
            }
            vk7 vk7Var2 = vk7Var;
            vk7Var2.q(true, this.e1, this.g1, this.h1, this.i1);
            this.C0.setBackground(vk7Var2);
            this.o1 = vk7.g(this.e1, this.g1, this.h1, this.i1);
            this.p1 = 754974720;
        } else if (this.g1 != 0) {
            this.C0.setBackground(new GradientDrawable(qf0.c(this.m1), new int[]{this.e1, this.g1}));
            int X0 = pm.X0(pm.y0(this.e1, this.g1), false);
            this.p1 = X0;
            this.o1 = X0;
        } else {
            this.C0.setBackgroundColor(this.e1);
            int X02 = pm.X0(this.e1, false);
            this.p1 = X02;
            this.o1 = X02;
        }
        int i4 = ave.Wc;
        boolean e1 = ave.e1(i4);
        wwe wweVar = this.a;
        if (e1 && !(this.C0.getBackground() instanceof vk7)) {
            if (ave.r0() instanceof vk7) {
                getThemedColor(i4);
                wweVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
            }
        } else {
            wweVar.k(this.C0.getBackground(), this.C0.getBackground(), Float.valueOf(this.q1));
        }
        ImageView imageView = this.K0;
        if (imageView != null) {
            bwe.s(imageView, ave.Tc, wweVar, PorterDuff.Mode.MULTIPLY);
        }
        ImageView imageView2 = this.L0;
        if (imageView2 != null) {
            bwe.s(imageView2, ave.Tc, wweVar, PorterDuff.Mode.MULTIPLY);
        }
        exe exeVar = this.C0;
        if (exeVar != null) {
            exeVar.getImageReceiver().r1 = new PorterDuffColorFilter(this.o1, this.x1);
            this.C0.getImageReceiver().setAlpha(Math.abs(this.q1));
            this.C0.invalidate();
            if (ave.I.o() && (this.C0.getBackground() instanceof vk7)) {
                i01 i01Var = this.Y0;
                if (i01Var != null) {
                    i01Var.setTwoSided(true);
                }
                if (this.q1 < 0.0f) {
                    this.C0.getImageReceiver().U(((vk7) this.C0.getBackground()).h);
                }
            } else {
                this.C0.getImageReceiver().U(null);
                i01 i01Var2 = this.Y0;
                if (i01Var2 != null) {
                    i01Var2.setTwoSided(false);
                }
            }
            i01 i01Var3 = this.Y0;
            if (i01Var3 != null) {
                i01Var3.setProgress(this.q1);
            }
        }
        qwe qweVar = this.z0;
        if (qweVar != null) {
            qweVar.n1();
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kxe.o1(boolean):void");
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
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && fo5Var.getBottomSheet() != null) {
            this.parentLayout.getBottomSheet().E(getThemedColor(ave.b5));
            if (this.b == 2 && this.O1 != 0) {
                this.parentLayout.getBottomSheet().t0(-16777216);
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.v3);
        ws7.e().b(this, ws7.r4);
        ws7.e().b(this, ws7.s4);
        getNotificationCenter().b(this, ws7.D5);
        byte b = this.b;
        if (b == 1 || b == 0) {
            ws7.e().b(this, ws7.I4);
        }
        if (b == 2 || b == 1) {
            ave.N = true;
        }
        if (b == 0 && this.w == null) {
            this.J1 = ave.f0;
        } else {
            Point point = pm.q;
            int min = Math.min(point.x, point.y);
            int max = Math.max(point.x, point.y);
            StringBuilder sb = new StringBuilder();
            sb.append((int) (min / pm.p));
            sb.append("_");
            this.L1 = loa.l(sb, (int) (max / pm.p), "_f");
            this.M1 = Math.max(point.x, point.y);
            ws7.e().b(this, ws7.o4);
            ws7.e().b(this, ws7.n4);
            this.y1 = ls3.q(this.currentAccount).k();
            if (this.Z0 == null) {
                this.Z0 = new ArrayList();
                wi7.c0(this.currentAccount).q0();
            }
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        ws7.f(this.currentAccount).n(this, ws7.v3);
        ws7.e().n(this, ws7.r4);
        ws7.e().n(this, ws7.s4);
        getNotificationCenter().n(this, ws7.D5);
        c4a c4aVar = this.p0;
        if (c4aVar != null && this.V != null) {
            c4aVar.getViewTreeObserver().removeOnGlobalLayoutListener(this.V);
        }
        byte b = this.b;
        if ((b == 2 || b == 1) && this.u1 == null) {
            pm.h3(new doa((byte) 12));
        }
        int i = ws7.I4;
        if (b == 2) {
            Bitmap bitmap = this.B1;
            if (bitmap != null) {
                bitmap.recycle();
                this.B1 = null;
            }
            this.a.k(null, null, null);
            ws7.e().k(i, new Object[0]);
        } else if (b == 1 || b == 0) {
            ws7.e().n(this, i);
        }
        if (b != 0 || this.w != null) {
            ws7.e().n(this, ws7.o4);
            ws7.e().n(this, ws7.n4);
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
        ave.b = false;
    }

    @Override
    public final void onResume() {
        super.onResume();
        qma qmaVar = this.t0;
        if (qmaVar != null) {
            qmaVar.f();
        }
        hxe hxeVar = this.A0;
        if (hxeVar != null) {
            hxeVar.f();
        }
        if (this.J1) {
            this.A1.b(true);
        }
        ave.b = true;
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            a1();
            try {
                erf erfVar = this.o0;
                if (erfVar != null) {
                    pm.B3(erfVar, getThemedColor(ave.m8));
                }
                i01 i01Var = this.Y0;
                if (i01Var != null) {
                    i01Var.setOuterColor(getThemedColor(ave.Ej));
                    this.Y0.invalidate();
                }
            } catch (Exception e) {
                qe4.g(e, true);
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationStart(boolean z, boolean z2) {
        super.onTransitionAnimationStart(z, z2);
        if (!z && this.b == 2) {
            this.a.k(null, null, null);
            ws7.e().k(ws7.I4, new Object[0]);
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

    public final void r1(wl1 wl1Var) {
        float f;
        if (this.C0 == null) {
            return;
        }
        nca ncaVar = this.a.c.a[0];
        Bitmap bitmap = ncaVar.g;
        float f2 = 0.0f;
        if (bitmap != null && ncaVar.h == null) {
            float width = bitmap.getWidth();
            f = ((this.C0.getMeasuredWidth() - (Math.max(this.C0.getMeasuredWidth() / width, this.C0.getMeasuredHeight() / bitmap.getHeight()) * width)) / 2.0f) + this.c2 + 0.0f;
        } else {
            f = this.c2 + 0.0f;
        }
        float y = wl1Var.getY() - ((-this.C0.N) + 0.0f);
        int measuredHeight = this.C0.getMeasuredHeight();
        if (this.R1) {
            f2 = this.s1 * this.t1;
        }
        wl1Var.e0(y, f, f2, measuredHeight);
    }

    public final void s1() {
        if (this.y0 != null && this.P0 != null && this.w.g != 0) {
            SharedPreferences g1 = gg7.g1();
            if (!g1.getBoolean("bganimationhint", false)) {
                if (this.F0 == null) {
                    xj5 xj5Var = new xj5(getParentActivity(), 8);
                    this.F0 = xj5Var;
                    xj5Var.setShowingDuration(5000L);
                    this.F0.setAlpha(0.0f);
                    this.F0.setVisibility(4);
                    this.F0.setText(rf6.M0(2131753705, null));
                    this.F0.setExtraTranslationY(pm.M(6.0f));
                    this.p0.addView(this.F0, g2i.d(-2, -2.0f, 51, 10.0f, 0.0f, 10.0f, 0.0f));
                }
                pm.i3(new mwe(this, g1, (byte) 0), 500L);
            }
        }
    }

    @Override
    public final void setResourceProvider(wue wueVar) {
        this.a.a = wueVar;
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
                    mbd mbdVar = this.b1;
                    if (mbdVar == null) {
                        i6 = 0;
                    } else {
                        int indexOf = arrayList.indexOf(mbdVar);
                        if (b == 2) {
                            i5 = 1;
                        } else {
                            i5 = 0;
                        }
                        i6 = indexOf + i5;
                    }
                    this.W0.g1(i6, (this.U0.getMeasuredWidth() - pm.M(124.0f)) / 2);
                }
            }
        }
        if (b == 1 || b == 2) {
            j4g[] j4gVarArr = this.O0;
            if (z3) {
                c = 2;
            } else {
                c = 0;
            }
            j4gVarArr[c].setVisibility(0);
        }
        if (i == 1) {
            i01 i01Var = this.Y0;
            if (!i01Var.Q) {
                float f11 = this.q1;
                if (f11 < 0.0f) {
                    float f12 = -f11;
                    this.q1 = f12;
                    i01Var.setProgress(f12);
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
                    qwe qweVar = this.z0;
                    Property property = View.TRANSLATION_Y;
                    if (i == 1) {
                        f8 = -pm.M(21.0f);
                    } else {
                        f8 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(qweVar, property, f8));
                    j4g j4gVar = this.O0[2];
                    Property property2 = View.ALPHA;
                    if (z3) {
                        f9 = 1.0f;
                    } else {
                        f9 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(j4gVar, property2, f9));
                    j4g j4gVar2 = this.O0[0];
                    if (z3) {
                        f10 = 0.0f;
                    } else {
                        f10 = 1.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(j4gVar2, property2, f10));
                    if (i == 1) {
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property2, 0.0f, 1.0f));
                    } else {
                        frameLayoutArr[i].setAlpha(1.0f);
                        arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i3], property2, 0.0f));
                    }
                    pm.x1(this.a0.I[1]);
                } else if (b == 2) {
                    qwe qweVar2 = this.z0;
                    Property property3 = View.TRANSLATION_Y;
                    int i12 = -frameLayoutArr[i].getMeasuredHeight();
                    if (this.F1 == null) {
                        i11 = 0;
                    }
                    int M = pm.M(i11 + 72) + i12;
                    if (e1()) {
                        i4 = pm.n;
                    } else {
                        i4 = 0;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(qweVar2, property3, M + i4));
                    j4g j4gVar3 = this.O0[2];
                    Property property4 = View.ALPHA;
                    if (z3) {
                        f7 = 1.0f;
                    } else {
                        f7 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(j4gVar3, property4, f7));
                    j4g j4gVar4 = this.O0[0];
                    if (z3) {
                        f13 = 0.0f;
                    }
                    arrayList2.add(ObjectAnimator.ofFloat(j4gVar4, property4, f13));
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
                    pm.x1(this.a0.I[1]);
                }
            } else {
                qwe qweVar3 = this.z0;
                Property property5 = View.TRANSLATION_Y;
                arrayList2.add(ObjectAnimator.ofFloat(qweVar3, property5, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(frameLayoutArr[i], property5, frameLayout2.getMeasuredHeight()));
                j4g j4gVar5 = this.O0[0];
                Property property6 = View.ALPHA;
                arrayList2.add(ObjectAnimator.ofFloat(j4gVar5, property6, 1.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.O0[2], property6, 0.0f));
                arrayList2.add(ObjectAnimator.ofFloat(this.C0, property6, 1.0f));
            }
            this.w1.playTogether(arrayList2);
            this.w1.addListener(new zwe(this, z, i3, i, z3));
            this.w1.setInterpolator(t43.g);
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
                qwe qweVar4 = this.z0;
                if (i == 1) {
                    f4 = -pm.M(21.0f);
                } else {
                    f4 = 0.0f;
                }
                qweVar4.setTranslationY(f4);
                j4g j4gVar6 = this.O0[2];
                if (z3) {
                    f5 = 1.0f;
                } else {
                    f5 = 0.0f;
                }
                j4gVar6.setAlpha(f5);
                j4g j4gVar7 = this.O0[0];
                if (z3) {
                    f6 = 0.0f;
                } else {
                    f6 = 1.0f;
                }
                j4gVar7.setAlpha(f6);
                if (i == 1) {
                    frameLayoutArr[i].setAlpha(1.0f);
                } else {
                    frameLayoutArr[i].setAlpha(1.0f);
                    frameLayoutArr[c2].setAlpha(0.0f);
                }
                pm.x1(this.a0.I[1]);
            } else if (b == 2) {
                qwe qweVar5 = this.z0;
                if (i == 0) {
                    f = 343.0f;
                } else {
                    f = 316.0f;
                }
                int i13 = -pm.M(f);
                if (this.F1 == null) {
                    i11 = 0;
                }
                int M2 = pm.M(i11 + 72) + i13;
                if (e1()) {
                    i2 = pm.n;
                } else {
                    i2 = 0;
                }
                qweVar5.setTranslationY(M2 + i2);
                j4g j4gVar8 = this.O0[2];
                if (z3) {
                    f2 = 1.0f;
                } else {
                    f2 = 0.0f;
                }
                j4gVar8.setAlpha(f2);
                j4g j4gVar9 = this.O0[0];
                if (z3) {
                    f3 = 0.0f;
                } else {
                    f3 = 1.0f;
                }
                j4gVar9.setAlpha(f3);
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
                pm.x1(this.a0.I[1]);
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
        j4g[] j4gVarArr2 = this.O0;
        if (!z3) {
            c3 = 2;
        }
        j4gVarArr2[c3].setVisibility(4);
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
        float max = Math.max(createBitmap.getHeight(), createBitmap.getWidth()) + pm.n;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint2.setShader(new BitmapShader(createBitmap, tileMode, tileMode));
        ei1 ei1Var = new ei1(this, getParentActivity(), canvas, (this.T1.getMeasuredWidth() / 2.0f) + f, (this.T1.getMeasuredHeight() / 2.0f) + f2, max, paint, createBitmap, paint2, f, f2, (byte) 2);
        this.m2 = ei1Var;
        ei1Var.setOnTouchListener(new n42((byte) 24));
        this.n2 = 0.0f;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.o2 = ofFloat;
        ofFloat.addUpdateListener(new fi1(this, (byte) 3));
        this.o2.addListener(new ywe(this, (byte) 6));
        this.o2.setDuration(400L);
        this.o2.setInterpolator(dv3.e);
        this.o2.start();
        frameLayout.addView(this.m2, new ViewGroup.LayoutParams(-1, -1));
        pm.h3(new hwe(this, (byte) 2));
    }

    public final void v1(boolean z) {
        int i = (this.O1 > 0L ? 1 : (this.O1 == 0L ? 0 : -1));
        if (i > 0) {
            this.E1.c(rf6.M0(2131754165, null));
        } else if (i < 0) {
            iqb O0 = getMessagesController().O0(Long.valueOf(-this.O1));
            fxe fxeVar = this.E1;
            if (O0 != null) {
                fxeVar.c(rf6.a0(null, null, 2131754166, O0.title));
                osd osdVar = this.a2;
                if (osdVar != null && osdVar.level < b1()) {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("l");
                    fn2 fn2Var = this.v1;
                    if (fn2Var == null) {
                        fn2Var = new fn2(2131231990, 0);
                        this.v1 = fn2Var;
                        fn2Var.n = 1;
                    }
                    spannableStringBuilder.setSpan(fn2Var, 0, 1, 33);
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) rf6.G(b1(), "ReactionLevelRequiredBtn", new Object[0]));
                    this.E1.b(spannableStringBuilder, z);
                    return;
                }
                osd osdVar2 = this.a2;
                if (osdVar2 == null) {
                    if (this.O1 < 0 && !this.Y1 && !this.Z1 && osdVar2 == null) {
                        this.Y1 = true;
                        getMessagesController().I0().j(this.O1, new kwe(this, (byte) 1));
                        return;
                    }
                    return;
                }
                this.E1.b(null, z);
                return;
            }
            fxeVar.c(rf6.a0(null, null, 2131754166, rf6.M0(2131754900, null).toLowerCase()));
        } else {
            this.E1.c(rf6.M0(2131754167, null));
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
        if (!(obj instanceof mbd)) {
            if (obj instanceof hs6) {
                hs6 hs6Var = (hs6) obj;
                TLRPC.Photo photo = hs6Var.K;
                if (photo != null) {
                    TLRPC.PhotoSize y = le4.y(photo.sizes, this.M1, true, null, false);
                    le4.I(this.currentAccount);
                    file = le4.M(y, null, true, true);
                    str = le4.t(null, y);
                    i = y.size;
                } else {
                    file = sq5.w(hs6Var.C);
                    str = file.getName();
                    i = hs6Var.G;
                }
                j = i;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
            } else {
                return;
            }
        } else {
            mbd mbdVar = (mbd) obj;
            String t = le4.t(null, mbdVar.document);
            if (!TextUtils.isEmpty(t)) {
                le4.I(this.currentAccount);
                File M = le4.M(mbdVar.document, null, true, true);
                j = mbdVar.document.size;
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
            ls3.q(i2).v(this);
            this.C0.invalidate();
            if (b == 2) {
                if (j != 0 && this.O1 == 0) {
                    this.x0.setSubtitle(pm.j0(j, false, false));
                } else {
                    this.x0.setSubtitle(null);
                }
            }
        } else {
            ls3.q(i2).a(str, null, this);
            if (b == 2 && this.O1 == 0) {
                this.x0.setSubtitle(rf6.M0(2131748414, null));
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
            fxe fxeVar = this.E1;
            if (fxeVar != null) {
                if (exists) {
                    f = 1.0f;
                } else {
                    f = 0.5f;
                }
                fxeVar.setAlpha(f);
            }
            fxe fxeVar2 = this.F1;
            if (fxeVar2 != null) {
                if (exists) {
                    f3 = 1.0f;
                }
                fxeVar2.setAlpha(f3);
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
            if (this.C0.getBackground() instanceof vk7) {
                this.C0.getImageReceiver().U(((vk7) this.C0.getBackground()).h);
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
            mbd mbdVar = this.b1;
            if (mbdVar != null) {
                z = true;
            } else {
                z = false;
            }
            if (isEnabled == z) {
                return;
            }
            if (mbdVar == null) {
                this.O0[0].a(false, true);
            }
            j4g j4gVar = this.O0[0];
            if (this.b1 != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            j4gVar.setEnabled(z2);
            if (this.b1 != null) {
                this.O0[0].setVisibility(0);
            }
            AnimatorSet animatorSet = new AnimatorSet();
            int M = (pm.M(9.0f) + ((FrameLayout.LayoutParams) this.O0[1].getLayoutParams()).width) / 2;
            j4g j4gVar2 = this.O0[0];
            Property property = View.ALPHA;
            if (this.b1 == null) {
                f3 = 0.0f;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(j4gVar2, property, f3));
            j4g j4gVar3 = this.O0[0];
            Property property2 = View.TRANSLATION_X;
            if (this.b1 != null) {
                f2 = 0.0f;
            } else {
                f2 = M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(j4gVar3, property2, f2));
            j4g j4gVar4 = this.O0[1];
            if (this.b1 == null) {
                f4 = -M;
            }
            animatorSet.playTogether(ObjectAnimator.ofFloat(j4gVar4, property2, f4));
            animatorSet.setInterpolator(t43.g);
            animatorSet.setDuration(200L);
            animatorSet.addListener(new ywe(this, (byte) 2));
            animatorSet.start();
            return;
        }
        if (this.b1 == null && (this.G1 instanceof g5g)) {
            this.O0[2].a(false, true);
        }
        j4g[] j4gVarArr = this.O0;
        if (this.b1 != null) {
            c = 2;
        } else {
            c = 0;
        }
        j4gVarArr[c].setVisibility(0);
        AnimatorSet animatorSet2 = new AnimatorSet();
        j4g j4gVar5 = this.O0[2];
        Property property3 = View.ALPHA;
        if (this.b1 != null) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(j4gVar5, property3, f);
        j4g j4gVar6 = this.O0[0];
        if (this.b1 != null) {
            f3 = 0.0f;
        }
        animatorSet2.playTogether(ofFloat, ObjectAnimator.ofFloat(j4gVar6, property3, f3));
        animatorSet2.addListener(new ywe(this, (byte) 1));
        animatorSet2.setInterpolator(t43.g);
        animatorSet2.setDuration(200L);
        animatorSet2.start();
    }

    @Override
    public final void i(long j, long j2) {
    }

    @Override
    public final void m(long j, long j2) {
    }

    public kxe(Object obj, Bitmap bitmap, boolean z) {
        super(null);
        this.a = new wwe(this);
        this.d = true;
        this.n = 1;
        oue oueVar = new oue(this, 0, false);
        this.W = oueVar;
        oue oueVar2 = new oue(this, 0, true);
        this.X = oueVar2;
        oue oueVar3 = new oue(this, 1, false);
        this.Y = oueVar3;
        oue oueVar4 = new oue(this, 1, true);
        this.Z = oueVar4;
        this.c0 = -1;
        this.d0 = new hwe(this, (byte) 0);
        this.B0 = new exe[2];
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
        this.X1 = new ux4(getParentActivity(), new m59(this, (byte) 20));
        this.Y1 = false;
        this.Z1 = false;
        this.b = (byte) 2;
        this.G1 = obj;
        this.H1 = bitmap;
        this.I1 = z;
        if (obj instanceof g5g) {
            g5g g5gVar = (g5g) obj;
            this.J1 = g5gVar.i;
            mbd mbdVar = g5gVar.g;
            this.b1 = mbdVar;
            if (mbdVar != null) {
                float f = g5gVar.h;
                this.q1 = f;
                if (f < 0.0f && !ave.I.o()) {
                    this.q1 *= -1.0f;
                }
            }
        }
        oueVar.v = true;
        oueVar3.v = true;
        oueVar2.v = true;
        oueVar4.v = true;
    }

    public kxe(zue zueVar) {
        this(zueVar, false, 0, false, false);
    }
}
