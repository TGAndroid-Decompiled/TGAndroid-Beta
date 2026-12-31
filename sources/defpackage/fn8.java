package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.text.Editable;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class fn8 extends e implements ss7, bqa {
    public int A0;
    public int B0;
    public final js6 C0;
    public mfc D0;
    public boolean E0;
    public boolean F0;
    public int H;
    public CharSequence I;
    public Editable J;
    public boolean K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public final byte R;
    public int S;
    public boolean T;
    public bib U;
    public w34 V;
    public d16 W;
    public boolean X;
    public boolean Y;
    public int Z;
    public t7 a;
    public int a0;
    public st b;
    public int b0;
    public pve c;
    public boolean c0;
    public l86 d;
    public int d0;
    public oz0 e;
    public boolean e0;
    public final wu1 f;
    public in8 f0;
    public final boolean g0;
    public xj5 h;
    public final boolean h0;
    public en8 i0;
    public boolean j0;
    public int k0;
    public int l0;
    public int m0;
    public final int n;
    public int n0;
    public int o0;
    public int p0;
    public int q0;
    public int[] r;
    public int r0;
    public int s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public final CharSequence[] w;
    public int w0;
    public final boolean[] x;
    public int x0;
    public int y;
    public int y0;
    public int z0;

    public fn8(wu1 wu1Var) {
        super(null);
        this.H = 1;
        this.K = true;
        this.L = false;
        this.N = true;
        this.S = pm.M(3.0f);
        this.k0 = -1;
        this.C0 = new js6(this, (byte) 13);
        this.h0 = true;
        int f = getMessagesController().r4.P3.f();
        this.n = f;
        this.w = new CharSequence[f];
        this.x = new boolean[f];
        this.f = wu1Var;
        this.g0 = zhf.h(l5.a(this.currentAccount).a).p();
        this.P = false;
        this.R = (byte) 2;
    }

    public static a l0(fn8 fn8Var) {
        return fn8Var.actionBar;
    }

    public static a m0(fn8 fn8Var) {
        return fn8Var.actionBar;
    }

    public final void A0(int i, View view) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (view instanceof in8) {
            in8 in8Var = (in8) view;
            int i9 = this.m0;
            boolean z = this.h0;
            if (i == i9) {
                if (z) {
                    i5 = getMessagesController().r4.Z2.f();
                } else {
                    i5 = 255;
                }
                CharSequence charSequence = this.I;
                if (charSequence != null) {
                    i8 = charSequence.length();
                } else {
                    i8 = 0;
                }
                i4 = i5 - i8;
            } else if (i == this.n0) {
                Editable editable = this.J;
                if (editable != null) {
                    i6 = editable.length();
                } else {
                    i6 = 0;
                }
                i5 = 200;
                i4 = 200 - i6;
            } else {
                int i10 = this.r0;
                if (i >= i10 && i < this.H + i10) {
                    int i11 = i - i10;
                    if (z) {
                        i2 = getMessagesController().r4.a3.f();
                    } else {
                        i2 = 100;
                    }
                    CharSequence charSequence2 = this.w[i11];
                    if (charSequence2 != null) {
                        i3 = charSequence2.length();
                    } else {
                        i3 = 0;
                    }
                    i4 = i2 - i3;
                    i5 = i2;
                } else {
                    return;
                }
            }
            float f = i5;
            if (i4 <= f - (0.7f * f)) {
                in8Var.setText2(String.format("%d", Integer.valueOf(i4)));
                kpa textView2 = in8Var.getTextView2();
                if (i4 < 0) {
                    i7 = ave.j7;
                } else {
                    i7 = ave.u6;
                }
                bwe.W(textView2, i7, null);
                textView2.setTag(Integer.valueOf(i7));
                return;
            }
            in8Var.setText2("");
        }
    }

    public final void B0(int i) {
        boolean z;
        in8 in8Var;
        if (this.g0) {
            if (i == 1) {
                w34 w34Var = this.V;
                if (w34Var != null && w34Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                w34 w34Var2 = this.V;
                if (w34Var2 != null && w34Var2.g1 != zhf.w0) {
                    this.e.removeView(w34Var2);
                    w34Var2 = null;
                    this.V = null;
                }
                if (w34Var2 == null) {
                    w34 w34Var3 = new w34(null, true, false, false, getParentActivity(), true, null, null, true, this.resourceProvider, false, false);
                    this.V = w34Var3;
                    w34Var3.z2 = false;
                    w34Var3.Y0 = false;
                    w34Var3.setVisibility(8);
                    if (pm.S1()) {
                        this.V.setForseMultiwindowLayout(true);
                    }
                    this.V.setDelegate(new an8(this));
                    this.e.addView(this.V);
                }
                this.V.setVisibility(0);
                this.T = true;
                w34 w34Var4 = this.V;
                if (this.a0 <= 0) {
                    if (pm.S1()) {
                        this.a0 = pm.M(150.0f);
                    } else {
                        this.a0 = gg7.f1().getInt("kbd_height", pm.M(200.0f));
                    }
                }
                int i2 = this.b0;
                if (i2 <= 0) {
                    if (pm.S1()) {
                        i2 = pm.M(150.0f);
                        this.b0 = i2;
                    } else {
                        i2 = gg7.f1().getInt("kbd_height_land3", pm.M(200.0f));
                        this.b0 = i2;
                    }
                }
                Point point = pm.q;
                if (point.x <= point.y) {
                    i2 = this.a0;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) w34Var4.getLayoutParams();
                layoutParams.height = i2;
                w34Var4.setLayoutParams(layoutParams);
                if (!pm.E && !pm.S1() && (in8Var = this.f0) != null) {
                    pm.x1(in8Var.getEditField());
                }
                this.Z = i2;
                this.W.a();
                this.e.requestLayout();
                jz1 emojiButton = this.f0.getEmojiButton();
                if (emojiButton != null) {
                    emojiButton.j(hz1.d, true);
                }
                if (!z && !this.c0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Z, 0.0f);
                    ofFloat.addUpdateListener(new xm8(this, (byte) 0));
                    ofFloat.addListener(new zm8(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                    return;
                }
                return;
            }
            jz1 emojiButton2 = this.f0.getEmojiButton();
            if (emojiButton2 != null) {
                emojiButton2.j(hz1.e, true);
            }
            w34 w34Var5 = this.V;
            if (w34Var5 != null) {
                this.T = false;
                this.F0 = false;
                if (pm.D || pm.E) {
                    w34Var5.setVisibility(8);
                }
            }
            if (i == 0) {
                this.Z = 0;
            }
            this.W.a();
            this.e.requestLayout();
        }
    }

    public final void C0() {
        this.l0 = -1;
        this.m0 = -1;
        this.p0 = -1;
        this.q0 = -1;
        this.n0 = -1;
        this.o0 = -1;
        this.r0 = -1;
        this.s0 = -1;
        this.v0 = -1;
        this.w0 = -1;
        this.y0 = -1;
        this.z0 = -1;
        this.x0 = -1;
        this.A0 = -1;
        this.u0 = -1;
        int i = 0;
        this.B0 = 0;
        boolean z = this.h0;
        if (!z || !this.M) {
            this.l0 = 0;
            this.m0 = 1;
            this.p0 = 2;
            this.B0 = 4;
            this.q0 = 3;
            i = 4;
        }
        int i2 = this.H;
        if (i2 != 0) {
            this.r0 = i;
            i += i2;
            this.B0 = i;
        }
        if (i2 != this.w.length) {
            int i3 = i + 1;
            this.B0 = i3;
            this.s0 = i;
            i = i3;
        }
        int i4 = i + 1;
        this.B0 = i4;
        this.t0 = i;
        if (!z || !this.M) {
            int i5 = i + 2;
            this.B0 = i5;
            this.u0 = i4;
            if (z) {
                int i6 = i + 3;
                this.B0 = i6;
                this.z0 = i5;
                if (this.N) {
                    this.B0 = i + 4;
                    this.y0 = i6;
                    return;
                }
                return;
            }
            iqb iqbVar = this.f.e;
            if (!gd2.T(iqbVar) || iqbVar.megagroup) {
                int i7 = this.B0;
                this.B0 = i7 + 1;
                this.v0 = i7;
            }
            byte b = this.R;
            if (b != 1) {
                int i8 = this.B0;
                this.B0 = i8 + 1;
                this.w0 = i8;
            }
            if (b == 0) {
                int i9 = this.B0;
                this.B0 = i9 + 1;
                this.x0 = i9;
            }
            int i10 = this.B0;
            int i11 = i10 + 1;
            this.B0 = i11;
            this.A0 = i10;
            if (this.P) {
                this.n0 = i11;
                this.B0 = i10 + 3;
                this.o0 = i10 + 2;
            }
        }
    }

    @Override
    public final void P(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        if (this.g0) {
            if (i > pm.M(50.0f) && this.c0 && !pm.E && !pm.S1()) {
                if (z) {
                    this.b0 = i;
                    gg7.f1().edit().putInt("kbd_height_land3", this.b0).commit();
                } else {
                    this.a0 = i;
                    gg7.f1().edit().putInt("kbd_height", this.a0).commit();
                }
            }
            if (this.T) {
                if (z) {
                    i2 = this.b0;
                } else {
                    i2 = this.a0;
                }
                if (this.F0) {
                    i2 += pm.M(120.0f);
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
                int i3 = layoutParams.width;
                int i4 = pm.q.x;
                if (i3 != i4 || layoutParams.height != i2 || this.E0 != this.F0) {
                    layoutParams.width = i4;
                    layoutParams.height = i2;
                    this.V.setLayoutParams(layoutParams);
                    this.Z = layoutParams.height;
                    this.W.a();
                    this.e.requestLayout();
                    boolean z4 = this.E0;
                    if (z4 != this.F0) {
                        if (z4) {
                            M = -pm.M(120.0f);
                        } else {
                            M = pm.M(120.0f);
                        }
                        p0(M);
                    }
                    this.E0 = this.F0;
                }
            }
            if (this.d0 != i || this.e0 != z) {
                this.d0 = i;
                this.e0 = z;
                boolean z5 = this.c0;
                in8 in8Var = this.f0;
                if (in8Var != null) {
                    if (in8Var.getEditField().isFocused() && this.W.c() && i > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.c0 = z2;
                } else {
                    this.c0 = false;
                    z2 = false;
                }
                if (z2 && this.T) {
                    B0(0);
                }
                if (this.Z != 0 && !(z3 = this.c0) && z3 != z5 && !this.T) {
                    this.Z = 0;
                    this.W.a();
                    this.e.requestLayout();
                }
                if (this.c0 && this.X) {
                    this.X = false;
                    pm.r(this.C0);
                }
            }
        }
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.X6));
        hashSet.add(Integer.valueOf(ave.c6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.Ei));
        hashSet.add(Integer.valueOf(ave.B6));
        hashSet.add(Integer.valueOf(ave.u6));
        hashSet.add(Integer.valueOf(ave.F6));
        hashSet.add(Integer.valueOf(ave.n8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.p8));
        hashSet.add(Integer.valueOf(ave.m8));
    }

    @Override
    public final View createView(Context context) {
        String upperCase;
        int i;
        int i2;
        bwe.h(ave.X5, getResourceProvider(), this.actionBar);
        a aVar = this.actionBar;
        int i3 = ave.A6;
        bwe.l(aVar, 1, i3, getResourceProvider());
        bwe.b(this.actionBar, i3, getResourceProvider(), true);
        bwe.l(this.actionBar, 3, ave.t8, getResourceProvider());
        bwe.l(this.actionBar, 5, i3, getResourceProvider());
        this.actionBar.setBackButtonImage(2131231249);
        boolean z = this.h0;
        if (z) {
            a aVar2 = this.actionBar;
            if (this.M) {
                i2 = 2131743517;
            } else {
                i2 = 2131743485;
            }
            aVar2.setTitle(rf6.M0(i2, null));
        } else {
            a aVar3 = this.actionBar;
            if (this.R == 1) {
                aVar3.setTitle(rf6.M0(2131747865, null));
            } else {
                aVar3.setTitle(rf6.M0(2131747866, null));
            }
        }
        fo5 fo5Var = this.parentLayout;
        if (fo5Var != null && ((ActionBarLayout) fo5Var).W0) {
            this.actionBar.setOccupyStatusBar(false);
        }
        this.actionBar.setAllowOverlayTitle(true);
        this.actionBar.setActionBarMenuOnItemClick(new ym8(this));
        t6 y = this.actionBar.y();
        if (z) {
            if (this.M) {
                i = 2131743518;
            } else {
                i = 2131743486;
            }
            upperCase = rf6.M0(i, null);
        } else {
            upperCase = rf6.M0(2131751676, null).toUpperCase();
        }
        this.a = y.d(1, upperCase);
        this.b = new st((byte) 22, context, this);
        oz0 oz0Var = new oz0(this, context, (byte) 4);
        this.e = oz0Var;
        oz0Var.setDelegate(this);
        oz0 oz0Var2 = this.e;
        this.fragmentView = oz0Var2;
        bwe.h(ave.U6, null, oz0Var2);
        FrameLayout frameLayout = (FrameLayout) this.fragmentView;
        this.c = new pve(context, null, (byte) 10);
        ad3 ad3Var = new ad3();
        ad3Var.m = false;
        ad3Var.C = false;
        ad3Var.o(t43.h);
        ad3Var.n(350L);
        this.c.setItemAnimator(ad3Var);
        this.c.setVerticalScrollBarEnabled(false);
        ((ad3) this.c.getItemAnimator()).C = false;
        l86 l86Var = new l86(1, false);
        this.d = l86Var;
        this.c.setLayoutManager(l86Var);
        new cy5(new o30(this, (byte) 5)).h(this.c);
        frameLayout.addView(this.c, g2i.e(-1, -1, 51));
        this.c.setAdapter(this.b);
        this.c.setOnItemClickListener(new si4(this, (byte) 22));
        this.c.setOnScrollListener(new q87(this, (byte) 7));
        xj5 xj5Var = new xj5(context, 4);
        this.h = xj5Var;
        xj5Var.setText(rf6.M0(2131746686, null));
        this.h.setAlpha(0.0f);
        this.h.setVisibility(4);
        frameLayout.addView(this.h, g2i.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        if (this.g0) {
            ws7.e().b(this, ws7.r4);
            bib bibVar = new bib(context, this.currentAccount, null, this.resourceProvider);
            this.U = bibVar;
            bibVar.H = true;
            bibVar.I = true;
            bibVar.setHorizontalPadding(pm.M(24.0f));
            frameLayout.addView(this.U, g2i.e(-2, 160, 51));
        }
        this.W = new d16(this.e, false, null);
        r0();
        return this.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.r4) {
            w34 w34Var = this.V;
            if (w34Var != null) {
                w34Var.T.n1();
            }
            in8 in8Var = this.f0;
            if (in8Var != null) {
                int currentTextColor = in8Var.getEditField().getCurrentTextColor();
                this.f0.getEditField().setTextColor(-1);
                this.f0.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    @Override
    public final boolean hideKeyboardOnShow() {
        if (this.k0 < 0) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean isLightStatusBar() {
        if (getLastStoryViewer() == null || getLastStoryViewer().K0) {
            int v0 = ave.v0(null, ave.X5, false);
            if (this.actionBar.D()) {
                v0 = ave.v0(null, ave.q8, false);
            }
            if (en2.h(v0) > 0.699999988079071d) {
                return true;
            }
        }
        return false;
    }

    public final void o0() {
        int i;
        bib bibVar = this.U;
        if (bibVar != null) {
            bibVar.setDelegate(null);
            this.U.f();
        }
        int i2 = this.H;
        this.x[i2] = false;
        int i3 = i2 + 1;
        this.H = i3;
        if (this.r != null) {
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                int[] iArr2 = this.r;
                if (i4 < iArr2.length) {
                    i = iArr2[i4];
                } else {
                    i = this.s + 1;
                    this.s = i;
                }
                iArr[i4] = i;
            }
            this.r = iArr;
        }
        if (this.H == this.w.length) {
            this.b.s(this.s0);
        }
        this.b.i(this.s0);
        C0();
        this.j0 = false;
        this.k0 = (this.r0 + this.H) - 1;
        this.b.g(this.t0);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        if (this.T) {
            if (z) {
                t0(true);
                return false;
            }
            return false;
        }
        return q0(z);
    }

    @Override
    public final void onBecomeFullyVisible() {
        View view;
        super.onBecomeFullyVisible();
        if (this.j0 && this.k0 >= 0) {
            int i = 0;
            while (true) {
                if (i < this.c.getChildCount()) {
                    view = this.c.getChildAt(i);
                    this.c.getClass();
                    if (RecyclerView.U(view) == this.k0) {
                        break;
                    }
                    i++;
                } else {
                    view = null;
                    break;
                }
            }
            if (view instanceof in8) {
                pm.i3(new k(((in8) view).getTextView(), (byte) 5), 300L);
                this.k0 = -1;
            }
            this.j0 = false;
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        super.onFragmentCreate();
        C0();
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        this.Y = true;
        if (this.g0) {
            ws7.e().n(this, ws7.r4);
            w34 w34Var = this.V;
            if (w34Var != null) {
                this.e.removeView(w34Var);
            }
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        if (this.g0) {
            t0(false);
            bib bibVar = this.U;
            if (bibVar != null) {
                bibVar.f();
            }
            in8 in8Var = this.f0;
            if (in8Var != null) {
                in8Var.setEmojiButtonVisibility(false);
                this.f0.getTextView().clearFocus();
                pm.x1(this.f0.getEditField());
            }
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        st stVar = this.b;
        if (stVar != null) {
            stVar.f();
        }
        pm.a3(getParentActivity(), this.classGuid);
    }

    @Override
    public final void onThemeColorsChanged() {
        int i;
        l00 l00Var;
        float f;
        super.onThemeColorsChanged();
        try {
            pve pveVar = this.c;
            if (pveVar != null) {
                for (int i2 = 0; i2 < pveVar.getChildCount(); i2++) {
                    View childAt = pveVar.getChildAt(i2);
                    rc9 W = pveVar.W(childAt);
                    if (W != null && (((i = W.f) == 4 || i == 5) && (childAt instanceof in8) && (l00Var = ((in8) childAt).d) != null)) {
                        int themedColor = getThemedColor(ave.A6);
                        if (l00Var.isEnabled()) {
                            f = 1.0f;
                        } else {
                            f = 0.6f;
                        }
                        l00Var.setTextColor(ave.q1(f, themedColor));
                    }
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public final void p0(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new gn1(this, f, (byte) 7));
        ofFloat.addListener(new zm8(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(kb.w);
        ofFloat.start();
    }

    public final boolean q0(boolean z) {
        int i;
        int i2;
        boolean z2;
        mfc mfcVar = this.D0;
        boolean z3 = mfcVar instanceof kgc;
        CharSequence[] charSequenceArr = this.w;
        boolean z4 = false;
        if (z3) {
            q1d q1dVar = ((kgc) mfcVar).todo;
            int i3 = 0;
            for (int i4 = 0; i4 < Math.min(this.H, charSequenceArr.length); i4++) {
                if (!TextUtils.isEmpty(charSequenceArr[i4])) {
                    i3++;
                }
            }
            if ((!this.M && !TextUtils.equals(q1dVar.title.text, i72.m0(this.I))) || i3 != q1dVar.list.size()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                for (int i5 = 0; i5 < i3; i5++) {
                    if (!TextUtils.equals(charSequenceArr[i5].toString(), q1dVar.list.get(i5).title.text)) {
                        break;
                    }
                }
            }
            z4 = z2;
        } else {
            boolean isEmpty = TextUtils.isEmpty(i72.m0(this.I));
            if (isEmpty) {
                for (int i6 = 0; i6 < this.H && (isEmpty = TextUtils.isEmpty(i72.m0(charSequenceArr[i6]))); i6++) {
                }
            }
            z4 = isEmpty;
        }
        if (z && !z4) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
            boolean z5 = this.h0;
            if (z5) {
                i = 2131752510;
            } else {
                i = 2131752516;
            }
            String M0 = rf6.M0(i, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            if (z5) {
                i2 = 2131752511;
            } else {
                i2 = 2131752517;
            }
            bfVar.X = rf6.M0(i2, null);
            alertDialog$Builder.j(rf6.M0(2131747112, null), new kv7(this, (byte) 19));
            alertDialog$Builder.g(rf6.M0(2131752532, null), null);
            showDialog(bfVar);
        }
        return z4;
    }

    public final void r0() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fn8.r0():void");
    }

    public final void s0() {
        if (this.F0) {
            this.V.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.V.getLayoutParams();
            layoutParams.height -= pm.M(120.0f);
            this.V.setLayoutParams(layoutParams);
            this.Z = layoutParams.height;
            this.E0 = this.F0;
            this.F0 = false;
            p0(-pm.M(120.0f));
        }
    }

    public final void t0(boolean z) {
        if (this.g0) {
            if (this.T) {
                w34 w34Var = this.V;
                w34Var.T.I0();
                w34Var.M.scrollTo(0, 0);
                w34Var.C(1);
                w34Var.U.g1(0, 0);
                this.V.r(false);
                if (z) {
                    this.V.y();
                }
                this.F0 = false;
                B0(0);
            }
            if (z) {
                w34 w34Var2 = this.V;
                if (w34Var2 != null && w34Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.V.getMeasuredHeight());
                    ofFloat.addUpdateListener(new xm8(this, (byte) 1));
                    ofFloat.addListener(new zm8(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(kb.w);
                    ofFloat.start();
                    return;
                }
                u0();
            }
        }
    }

    public final void u0() {
        w34 w34Var;
        jz1 emojiButton;
        if (!this.T && (w34Var = this.V) != null && w34Var.getVisibility() != 8) {
            in8 in8Var = this.f0;
            if (in8Var != null && (emojiButton = in8Var.getEmojiButton()) != null) {
                emojiButton.j(hz1.e, false);
            }
            this.V.setVisibility(8);
        }
        int i = this.Z;
        this.Z = 0;
        if (i != 0) {
            this.W.a();
        }
    }

    public final void v0(in8 in8Var, boolean z) {
        rc9 W;
        if (this.g0 && z) {
            if (this.f0 == in8Var && this.T && this.F0) {
                s0();
                this.T = false;
            }
            in8 in8Var2 = this.f0;
            this.f0 = in8Var;
            in8Var.setEmojiButtonVisibility(true);
            jz1 emojiButton = in8Var.getEmojiButton();
            hz1 hz1Var = hz1.e;
            emojiButton.j(hz1Var, false);
            pve pveVar = this.c;
            View I = pveVar.I(in8Var);
            if (I == null) {
                W = null;
            } else {
                W = pveVar.W(I);
            }
            bib bibVar = this.U;
            if (bibVar != null) {
                bibVar.f();
                bib bibVar2 = this.U;
                if (bibVar2 != null && W != null) {
                    View view = W.a;
                    if ((view instanceof in8) && bibVar2.getDelegate() != view) {
                        this.U.setDelegate((in8) view);
                    }
                }
            }
            if (in8Var2 != null && in8Var2 != in8Var) {
                if (this.T) {
                    s0();
                    t0(false);
                    x0();
                }
                in8Var2.setEmojiButtonVisibility(false);
                in8Var2.getEmojiButton().j(hz1Var, false);
            }
        }
    }

    public final void w0(in8 in8Var) {
        this.f0 = in8Var;
        if (this.T) {
            s0();
            x0();
            return;
        }
        B0(1);
    }

    public final void x0() {
        int i;
        this.W.e = true;
        EditTextBoldCursor editField = this.f0.getEditField();
        editField.requestFocus();
        pm.J3(editField);
        if (pm.D) {
            i = 0;
        } else {
            i = 2;
        }
        B0(i);
        if (!pm.D && !this.c0 && !pm.E && !pm.S1()) {
            this.X = true;
            js6 js6Var = this.C0;
            pm.r(js6Var);
            pm.i3(js6Var, 100L);
        }
    }

    public final void y0(mfc mfcVar, boolean z) {
        z0(mfcVar, z, -1);
    }

    public final void z0(mfc mfcVar, boolean z, int i) {
        int i2;
        q1d q1dVar;
        int i3;
        this.D0 = mfcVar;
        this.M = z;
        if (mfcVar instanceof kgc) {
            kgc kgcVar = (kgc) mfcVar;
            TextPaint textPaint = new TextPaint(1);
            textPaint.setTextSize(pm.M(16.0f));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(kgcVar.todo.title.text);
            this.I = spannableStringBuilder;
            CharSequence m = wx3.m(spannableStringBuilder, textPaint.getFontMetricsInt(), false, null, 0);
            this.I = m;
            Spannable Q5 = z77.Q5(m, kgcVar.todo.title.entities, textPaint.getFontMetricsInt(), false);
            this.I = Q5;
            z77.b(Q5, kgcVar.todo.title.entities, false, false, false, false, 0);
            int size = kgcVar.todo.list.size();
            this.H = size;
            this.y = size;
            this.s = 0;
            this.r = new int[size];
            int i4 = 0;
            while (true) {
                i2 = this.H;
                q1dVar = kgcVar.todo;
                if (i4 >= i2) {
                    break;
                }
                TLRPC.TL_textWithEntities tL_textWithEntities = q1dVar.list.get(i4).title;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(tL_textWithEntities.text);
                CharSequence[] charSequenceArr = this.w;
                charSequenceArr[i4] = spannableStringBuilder2;
                CharSequence m2 = wx3.m(spannableStringBuilder2, textPaint.getFontMetricsInt(), false, null, 0);
                charSequenceArr[i4] = m2;
                Spannable Q52 = z77.Q5(m2, tL_textWithEntities.entities, textPaint.getFontMetricsInt(), false);
                charSequenceArr[i4] = Q52;
                z77.b(Q52, tL_textWithEntities.entities, false, false, false, false, 0);
                this.r[i4] = kgcVar.todo.list.get(i4).id;
                this.s = Math.max(this.s, this.r[i4]);
                i4++;
            }
            this.N = q1dVar.others_can_complete;
            this.L = q1dVar.others_can_append;
            if (this.M) {
                this.H = i2 + 1;
                C0();
                this.j0 = true;
                int i5 = this.r0;
                if (i < 0) {
                    i3 = this.H - 1;
                } else {
                    i3 = i;
                }
                this.k0 = i5 + i3;
            }
        }
    }
}
