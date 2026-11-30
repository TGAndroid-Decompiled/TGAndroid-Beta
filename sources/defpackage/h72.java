package defpackage;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PhotoViewer;
public final class h72 extends k12 implements qrb, qqa, hq7 {
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public final oi5 E;
    public int E0;
    public a34 F;
    public int F0;
    public final vz5 G;
    public int G0;
    public boolean H;
    public int H0;
    public boolean I;
    public int I0;
    public final boolean J;
    public int J0;
    public final int K;
    public int K0;
    public final CharSequence[] L;
    public int L0;
    public final boolean[] M;
    public int M0;
    public int N;
    public final ahc N0;
    public Editable O;
    public final ahc O0;
    public Editable P;
    public final ahc[] P0;
    public Editable Q;
    public final ArrayList Q0;
    public final m2d R;
    public int R0;
    public boolean S;
    public int S0;
    public boolean T;
    public final int T0;
    public boolean U;
    public final int[] U0;
    public int V;
    public final p1 V0;
    public int W;
    public boolean W0;
    public int X0;
    public boolean Y0;
    public int Z0;
    public boolean a0;
    public boolean a1;
    public boolean b0;
    public boolean b1;
    public boolean c0;
    public int c1;
    public boolean d0;
    public int d1;
    public boolean e0;
    public int e1;
    public final boolean f0;
    public boolean f1;
    public boolean g0;
    public boolean g1;
    public boolean h0;
    public kl8 h1;
    public boolean i0;
    public boolean i1;
    public boolean j0;
    public boolean j1;
    public g72 k0;
    public final Paint k1;
    public int l0;
    public g41 l1;
    public boolean m0;
    public int m1;
    public final boolean n;
    public int n0;
    public final tk8 n1;
    public int o0;
    public Drawable o1;
    public int p0;
    public Drawable p1;
    public int q0;
    public int q1;
    public final s20 r;
    public int r0;
    public int r1;
    public final nsb s;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public final x62 w;
    public int w0;
    public final v22 x;
    public int x0;
    public final z62 y;
    public int y0;
    public int z0;

    public h72(s12 s12Var, Context context, boolean z, trb trbVar, Boolean bool) {
        super(s12Var, trbVar, context);
        this.N = 1;
        this.S = true;
        this.T = true;
        this.U = true;
        this.c0 = true;
        this.g0 = true;
        this.h0 = true;
        this.l0 = -1;
        ahc ahcVar = new ahc(this);
        this.N0 = ahcVar;
        ahc ahcVar2 = new ahc(this);
        this.O0 = ahcVar2;
        this.P0 = new ahc[]{ahcVar, ahcVar2};
        ArrayList arrayList = new ArrayList();
        this.Q0 = arrayList;
        this.U0 = new int[]{3600, 10800, 28800, 86400, 259200};
        this.V0 = new p1(this, (byte) 17);
        this.W0 = false;
        this.X0 = -1;
        this.i1 = false;
        this.j1 = false;
        Paint paint = new Paint(1);
        this.k1 = paint;
        this.n1 = new tk8();
        this.n = z;
        int answersMaxCount = getAnswersMaxCount();
        this.K = answersMaxCount;
        this.L = new CharSequence[answersMaxCount];
        this.M = new boolean[answersMaxCount];
        boolean p = wec.h(k5.a(this.b.G3).a).p();
        this.J = p;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            this.d0 = booleanValue;
            this.f0 = booleanValue;
            boolean z2 = !booleanValue;
            this.U = z2;
            this.S = z2;
        }
        n0();
        paint.setColor(xrb.v0(xrb.Yl, this.a));
        this.b.o3.setDelegate(this);
        s20 s20Var = new s20(this, context, (byte) 1);
        this.r = s20Var;
        nsb nsbVar = new nsb(context, null, (byte) 3);
        this.s = nsbVar;
        setBlur3Capture(nsbVar);
        this.d = nsbVar;
        this.h = true;
        this.f = true;
        x62 x62Var = new x62(this);
        this.w = x62Var;
        nsbVar.setItemAnimator(x62Var);
        arrayList.clear();
        x62Var.m = false;
        x62Var.C = false;
        x62Var.o(v43.h);
        x62Var.n(350L);
        nsbVar.setClipToPadding(false);
        nsbVar.setVerticalScrollBarEnabled(false);
        nsbVar.setSections(true);
        v22 v22Var = new v22(this, hl.M(65.0f) + hl.m, nsbVar, (byte) 3);
        this.x = v22Var;
        nsbVar.setLayoutManager(v22Var);
        v22Var.O = true;
        new pw5(new r10(this, (byte) 3)).h(nsbVar);
        addView(nsbVar, rwe.e(-1, -1, 51));
        nsbVar.setPreserveFocusAfterLayout(true);
        nsbVar.setAdapter(s20Var);
        nsbVar.setOnItemClickListener(new o62(this, trbVar, s12Var, context));
        nsbVar.setOnScrollListener(new y(this, (byte) 21));
        oi5 oi5Var = new oi5(context, 4);
        this.E = oi5Var;
        oi5Var.setAlpha(0.0f);
        oi5Var.setVisibility(4);
        addView(oi5Var, rwe.d(-2, -2.0f, 51, 19.0f, 0.0f, 19.0f, 0.0f));
        this.T0 = ef7.s1(this.b.G3).l4.U.f();
        this.R = new m2d(this.b.G3);
        lq7.f(this.b.G3).b(this, lq7.w0);
        if (p) {
            lq7.e().b(this, lq7.l4);
            ?? xibVar = new xib(context, this.b.G3, null, trbVar);
            this.y = xibVar;
            xibVar.E = true;
            xibVar.F = true;
            xibVar.setHorizontalPadding(hl.M(24.0f));
            addView((View) xibVar, rwe.e(-2, 160, 51));
        }
        this.G = new vz5(this.b.o3, false, null);
        S();
    }

    public static CharSequence Y(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        CharSequence n1 = hl.n1(charSequence);
        while (TextUtils.indexOf(n1, "\n\n\n") >= 0) {
            n1 = TextUtils.replace(n1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        while (TextUtils.indexOf(n1, "\n\n\n") == 0) {
            n1 = TextUtils.replace(n1, new String[]{"\n\n\n"}, new CharSequence[]{"\n\n"});
        }
        return n1;
    }

    public static g41 g0(e eVar, int i, ngc ngcVar, io1 io1Var) {
        if (eVar == null) {
            return null;
        }
        g41 g41Var = new g41(eVar.getContext(), eVar, eVar.getResourceProvider(), io1Var);
        g41Var.W3 = new u62(g41Var, ngcVar, eVar);
        g41Var.X3 = new v62(ngcVar, g41Var);
        g41Var.d2.getClass();
        ChatAttachAlertPhotoLayout.i0();
        g41Var.u1(1, true);
        g41Var.Q0(i);
        g41Var.t4 = new m62(ngcVar, (byte) 0);
        g41Var.R1 = new w62(g41Var, ngcVar, eVar);
        g41Var.S1 = new i01(ngcVar, g41Var, (byte) 29);
        g41Var.a1();
        g41Var.w0(true);
        g41Var.show();
        return g41Var;
    }

    private int getAnswersMaxCount() {
        if (this.n) {
            return getMessagesController().l4.G3.f();
        }
        return getMessagesController().l4.R.f();
    }

    private int getCurrentAccount() {
        s12 s12Var = this.b;
        if (s12Var != null) {
            return s12Var.G3;
        }
        return wec.t0;
    }

    private ef7 getMessagesController() {
        return ef7.s1(getCurrentAccount());
    }

    @Override
    public final void A() {
        s20 s20Var = this.r;
        if (s20Var != null) {
            s20Var.f();
        }
        if (this.J) {
            Z(false);
            z62 z62Var = this.y;
            if (z62Var != null) {
                z62Var.f();
            }
            kl8 kl8Var = this.h1;
            if (kl8Var != null) {
                kl8Var.setEmojiButtonVisibility(false);
                this.h1.getTextView().clearFocus();
                hl.u1(this.h1.getEditField());
            }
        }
    }

    @Override
    public final void C(int r5, int r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h72.C(int, int):void");
    }

    @Override
    public final void H(k12 k12Var) {
        s12 s12Var = this.b;
        try {
            s12Var.U2.getTitleTextView().setBuildFullLayout(true);
        } catch (Exception unused) {
        }
        if (this.n) {
            s12Var.U2.setTitle(xd6.M0(2131743699, null));
        } else if (this.f0) {
            s12Var.U2.setTitle(xd6.M0(2131748010, null));
        } else {
            s12Var.U2.setTitle(xd6.M0(2131748011, null));
        }
        s12Var.H1();
        this.x.g1(0, 0);
    }

    @Override
    public final void J() {
        this.s.B0(1);
    }

    @Override
    public final void K(int i, boolean z) {
        boolean z2;
        boolean z3;
        int i2;
        int M;
        if (this.J) {
            if (i > hl.M(50.0f) && this.f1 && !hl.E && !hl.P1()) {
                if (z) {
                    this.e1 = i;
                    ef7.d1().edit().putInt("kbd_height_land3", this.e1).commit();
                } else {
                    this.d1 = i;
                    ef7.d1().edit().putInt("kbd_height", this.d1).commit();
                }
            }
            boolean z4 = this.b1;
            s12 s12Var = this.b;
            vz5 vz5Var = this.G;
            if (z4) {
                if (z) {
                    i2 = this.e1;
                } else {
                    i2 = this.d1;
                }
                if (this.i1) {
                    i2 += hl.M(120.0f);
                }
                int i3 = i2 + hl.n;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F.getLayoutParams();
                int i4 = layoutParams.width;
                int i5 = hl.q.x;
                if (i4 != i5 || layoutParams.height != i3 || this.j1 != this.i1) {
                    layoutParams.width = i5;
                    layoutParams.height = i3;
                    this.F.setLayoutParams(layoutParams);
                    this.c1 = layoutParams.height;
                    vz5Var.a();
                    s12Var.o3.requestLayout();
                    boolean z5 = this.j1;
                    if (z5 != this.i1) {
                        if (z5) {
                            M = -hl.M(120.0f);
                        } else {
                            M = hl.M(120.0f);
                        }
                        P(M);
                    }
                    this.j1 = this.i1;
                }
            }
            if (this.Z0 != i || this.a1 != z) {
                this.Z0 = i;
                this.a1 = z;
                boolean z6 = this.f1;
                kl8 kl8Var = this.h1;
                if (kl8Var != null) {
                    if (kl8Var.getEditField().isFocused() && vz5Var.c() && i > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    this.f1 = z2;
                } else {
                    this.f1 = false;
                    z2 = false;
                }
                if (z2 && this.b1) {
                    j0(0);
                }
                if (this.c1 != 0 && !(z3 = this.f1) && z3 != z6 && !this.b1) {
                    this.c1 = 0;
                    vz5Var.a();
                    s12Var.o3.requestLayout();
                }
                if (this.f1 && this.H) {
                    this.H = false;
                    hl.r(this.V0);
                }
            }
        }
    }

    public final void O() {
        z62 z62Var = this.y;
        if (z62Var != null) {
            z62Var.setDelegate(null);
            z62Var.f();
        }
        this.s.setItemAnimator(this.w);
        int i = this.N;
        this.M[i] = false;
        int i2 = i + 1;
        this.N = i2;
        int length = this.L.length;
        s20 s20Var = this.r;
        if (i2 == length) {
            s20Var.s(this.v0);
        }
        s20Var.i(this.v0);
        n0();
        this.l0 = (this.u0 + this.N) - 1;
        s20Var.g(this.w0);
        s20Var.g(this.B0);
    }

    public final void P(float f) {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new sm1(this, f, (byte) 3));
        ofFloat.addListener(new q62(this, (byte) 0));
        ofFloat.setDuration(250L);
        ofFloat.setInterpolator(hb.w);
        ofFloat.start();
    }

    public final void Q() {
        boolean z;
        if (!this.d0 && !this.b0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.U = false;
        }
        int i = this.D0;
        if (i < 0) {
            return;
        }
        ub9 L = this.s.L(i);
        if (L == null) {
            this.r.g(this.D0);
            return;
        }
        il8 il8Var = (il8) L.a;
        if (!z) {
            il8Var.setChecked(false);
        }
        il8Var.getCheckBox().a.a(!z, true);
    }

    public final boolean R() {
        boolean z;
        int i;
        int i2;
        if (TextUtils.isEmpty(Y(this.O)) && TextUtils.isEmpty(Y(this.P)) && TextUtils.isEmpty(Y(this.Q)) && this.n1.a.size() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            for (int i3 = 0; i3 < this.N && (z = TextUtils.isEmpty(Y(this.L[i3]))); i3++) {
            }
        }
        if (!z) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(this.b.Z1.getParentActivity());
            boolean z2 = this.n;
            if (z2) {
                i = 2131752540;
            } else {
                i = 2131752546;
            }
            String M0 = xd6.M0(i, null);
            id idVar = alertDialog$Builder.a;
            idVar.S = M0;
            if (z2) {
                i2 = 2131752541;
            } else {
                i2 = 2131752547;
            }
            idVar.U = xd6.M0(i2, null);
            alertDialog$Builder.j(xd6.M0(2131747299, null), new ce1(this, (byte) 18));
            alertDialog$Builder.g(xd6.M0(2131752562, null), null);
            alertDialog$Builder.o();
        }
        return z;
    }

    public final void S() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean z2 = this.d0;
        CharSequence[] charSequenceArr = this.L;
        boolean z3 = false;
        if (z2) {
            int i4 = 0;
            i = 0;
            while (true) {
                boolean[] zArr = this.M;
                if (i4 >= zArr.length) {
                    break;
                }
                if (!TextUtils.isEmpty(Y(charSequenceArr[i4])) && zArr[i4]) {
                    i++;
                }
                i4++;
            }
        } else {
            i = 0;
        }
        if (this.n) {
            i2 = getMessagesController().l4.Q2.f();
            i3 = getMessagesController().l4.R2.f();
        } else {
            i2 = 255;
            i3 = 100;
        }
        if ((TextUtils.isEmpty(Y(this.P)) || this.P.length() <= this.T0) && ((TextUtils.isEmpty(Y(this.Q)) || this.Q.length() <= 200) && !TextUtils.isEmpty(Y(this.O)) && this.O.length() <= i2)) {
            z = true;
        } else {
            z = false;
        }
        int i5 = 0;
        int i6 = 0;
        boolean z4 = false;
        while (true) {
            if (i5 >= charSequenceArr.length) {
                break;
            }
            if (!TextUtils.isEmpty(Y(charSequenceArr[i5]))) {
                if (charSequenceArr[i5].length() > i3) {
                    i6 = 0;
                    z4 = true;
                    break;
                }
                i6++;
                z4 = true;
            }
            i5++;
        }
        if (i6 < 1 || (this.d0 && i < 1)) {
            z = false;
        }
        if (TextUtils.isEmpty(this.Q) && TextUtils.isEmpty(this.O) && TextUtils.isEmpty(this.P) && !z4 && this.n1.a.size() <= 0) {
            this.i0 = true;
            z3 = true;
        } else {
            this.i0 = false;
        }
        s12 s12Var = this.b;
        s12Var.r0 = z3;
        this.Y0 = z;
        s12Var.H1();
    }

    public final void T(pob pobVar, boolean z) {
        if (this.W != 0) {
            pobVar.q(xd6.M0(2131746849, null), xd6.Q(this.W), z, false);
        } else if (this.V != 0) {
            pobVar.q(xd6.M0(2131746851, null), xd6.G(this.V / 3600, "Hours", new Object[0]), z, false);
        } else {
            pobVar.q(xd6.M0(2131746849, null), null, z, false);
        }
    }

    public final void U(pk8 pk8Var, boolean z) {
        boolean z2;
        TLRPC.Photo photo;
        String str = pk8Var.b;
        m2d m2dVar = this.R;
        boolean containsKey = m2dVar.c.containsKey(str);
        TLRPC.WebPage webPage = (TLRPC.WebPage) m2dVar.b.get(pk8Var.b);
        fm0 fm0Var = pk8Var.s;
        ImageReceiver imageReceiver = pk8Var.a;
        if (!containsKey && !(webPage instanceof TLRPC.TL_webPagePending)) {
            z2 = false;
        } else {
            z2 = true;
        }
        pk8Var.r.a(z2, z);
        pk8Var.n = webPage;
        if (webPage != null && (photo = webPage.photo) != null) {
            TLRPC.PhotoSize x = zc4.x(photo.sizes, 40, false, null, false);
            imageReceiver.Z(mp5.f(zc4.x(webPage.photo.sizes, hl.M(36.0f), false, x, true), webPage.photo), "48_48", mp5.f(x, webPage.photo), "48_48_b", null, 0L, null, webPage, 1);
            fm0Var.a(true, z);
            return;
        }
        fm0Var.a(false, z);
        imageReceiver.f();
    }

    public final void V() {
        if (this.i1) {
            this.F.r(false);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.F.getLayoutParams();
            layoutParams.height -= hl.M(120.0f);
            this.F.setLayoutParams(layoutParams);
            this.c1 = layoutParams.height;
            this.j1 = this.i1;
            this.i1 = false;
            P(-hl.M(120.0f));
        }
    }

    public final void W(android.view.View r10, defpackage.kl8 r11, boolean r12) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h72.W(android.view.View, kl8, boolean):void");
    }

    public final void Z(boolean z) {
        if (this.J) {
            if (this.b1) {
                a34 a34Var = this.F;
                a34Var.Q.F0();
                a34Var.J.scrollTo(0, 0);
                a34Var.D(1);
                a34Var.R.g1(0, 0);
                this.F.r(false);
                if (z) {
                    this.F.y();
                }
                this.i1 = false;
                j0(0);
            }
            if (z) {
                a34 a34Var2 = this.F;
                if (a34Var2 != null && a34Var2.getVisibility() == 0) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, this.F.getMeasuredHeight());
                    ofFloat.addUpdateListener(new n62(this, (byte) 0));
                    this.g1 = true;
                    ofFloat.addListener(new q62(this, (byte) 2));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(hb.w);
                    ofFloat.start();
                    return;
                }
                a0();
            }
        }
    }

    public final void a0() {
        a34 a34Var;
        lz1 emojiButton;
        if (!this.b1 && (a34Var = this.F) != null && a34Var.getVisibility() != 8) {
            kl8 kl8Var = this.h1;
            if (kl8Var != null && (emojiButton = kl8Var.getEmojiButton()) != null) {
                emojiButton.j(jz1.e, false);
            }
            this.F.setVisibility(8);
        }
        int i = this.c1;
        this.c1 = 0;
        if (i != 0) {
            this.G.a();
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Zl));
        hashSet.add(Integer.valueOf(xrb.d7));
        hashSet.add(Integer.valueOf(xrb.i6));
        hashSet.add(Integer.valueOf(xrb.z6));
        hashSet.add(Integer.valueOf(xrb.G6));
        hashSet.add(Integer.valueOf(xrb.Mi));
        hashSet.add(Integer.valueOf(xrb.H6));
        hashSet.add(Integer.valueOf(xrb.A6));
        hashSet.add(Integer.valueOf(xrb.L6));
        hashSet.add(Integer.valueOf(xrb.B6));
        hashSet.add(Integer.valueOf(xrb.a7));
        hashSet.add(Integer.valueOf(xrb.b7));
    }

    public final void b0(kl8 kl8Var, boolean z) {
        ub9 U;
        if (this.J && z) {
            if (this.h1 == kl8Var && this.b1 && this.i1) {
                V();
                this.b1 = false;
            }
            kl8 kl8Var2 = this.h1;
            this.h1 = kl8Var;
            kl8Var.setEmojiButtonVisibility(true);
            lz1 emojiButton = kl8Var.getEmojiButton();
            jz1 jz1Var = jz1.e;
            emojiButton.j(jz1Var, false);
            nsb nsbVar = this.s;
            View G = nsbVar.G(kl8Var);
            if (G == null) {
                U = null;
            } else {
                U = nsbVar.U(G);
            }
            z62 z62Var = this.y;
            if (z62Var != null) {
                z62Var.f();
                if (U != null) {
                    View view = U.a;
                    if ((view instanceof kl8) && z62Var.getDelegate() != view) {
                        z62Var.setDelegate((kl8) view);
                    }
                }
            }
            if (kl8Var2 != null && kl8Var2 != kl8Var) {
                if (this.b1) {
                    V();
                    Z(false);
                    f0();
                }
                kl8Var2.setEmojiButtonVisibility(false);
                kl8Var2.getEmojiButton().j(jz1Var, false);
            }
        }
    }

    public final void c0(kl8 kl8Var) {
        this.h1 = kl8Var;
        if (this.b1) {
            V();
            f0();
            return;
        }
        j0(1);
    }

    public final void d0(int i) {
        int i2;
        this.m1 = i;
        e eVar = this.b.Z1;
        this.n1.b(i);
        if (i != -2 && i != -3) {
            i2 = 41026;
        } else {
            i2 = 74;
        }
        this.l1 = g0(eVar, i2, new k62(this, i, (byte) 0), new io1(this, (byte) 25));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.WebPage webPage;
        if (i == lq7.w0) {
            ik6 ik6Var = (ik6) objArr[0];
            for (Map.Entry entry : this.R.b.entrySet()) {
                if (entry.getValue() != null && (webPage = (TLRPC.WebPage) ik6Var.f(((TLRPC.WebPage) entry.getValue()).id)) != null) {
                    entry.setValue(webPage);
                }
            }
            tk8 tk8Var = this.n1;
            int size = tk8Var.a.size();
            for (int i3 = 0; i3 < size; i3++) {
                kk8 kk8Var = (kk8) tk8Var.a.get(i3);
                if (kk8Var instanceof pk8) {
                    U((pk8) kk8Var, true);
                }
            }
        } else if (i == lq7.l4) {
            a34 a34Var = this.F;
            if (a34Var != null) {
                a34Var.Q.k1();
            }
            kl8 kl8Var = this.h1;
            if (kl8Var != null) {
                int currentTextColor = kl8Var.getEditField().getCurrentTextColor();
                this.h1.getEditField().setTextColor(-1);
                this.h1.getEditField().setTextColor(currentTextColor);
            }
        }
    }

    public final void e0(int i) {
        s12 s12Var;
        e eVar;
        tk8 tk8Var = this.n1;
        if (tk8Var.b(i) != null) {
            kk8 b = tk8Var.b(i);
            if (b != null && (s12Var = this.b) != null && (eVar = s12Var.Z1) != null) {
                Activity parentActivity = eVar.getParentActivity();
                if (b instanceof ok8) {
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(((ok8) b).b);
                    PhotoViewer.r0().T1(parentActivity, null, null);
                    PhotoViewer.r0().o1(arrayList, 0, 14, false, new r62(this, i), null);
                    return;
                }
                int i2 = 0;
                if (b instanceof uk8) {
                    uk8 uk8Var = (uk8) b;
                    cx2.e().m(parentActivity);
                    cx2.e().l(new ed(this, i, (byte) 4));
                    cx2 e = cx2.e();
                    TLRPC.Document document = uk8Var.b;
                    if (a77.H2(document)) {
                        i2 = 2;
                    }
                    e.j(document, null, "", null, null, i2, false, uk8Var.c, this.a, 200);
                    return;
                } else if (b instanceof nk8) {
                    nk8 nk8Var = (nk8) b;
                    String str = nk8Var.d;
                    l0(i, new fo1(str, hl.j0(nk8Var.e, true, true) + " " + nk8Var.f, (byte) 1), hl.M(240.0f), hl.M(60.0f));
                    return;
                } else if (b instanceof sk8) {
                    sk8 sk8Var = (sk8) b;
                    TLRPC.Document F0 = sk8Var.b.F0();
                    String x1 = a77.x1(F0);
                    l0(i, new r(x1, a77.v1(F0) + " - " + xd6.R((int) a77.H0(F0)), sk8Var, (byte) 1), hl.M(240.0f), hl.M(60.0f));
                    return;
                } else if (b instanceof rk8) {
                    l0(i, new u12((rk8) b, (byte) 1), hl.M(300.0f), (hl.M(300.0f) * 9) / 16);
                    return;
                } else if (b instanceof pk8) {
                    pk8 pk8Var = (pk8) b;
                    jj.d0(getContext(), this.a, pk8Var.b, pk8Var.n, new k62(this, i, (byte) 1), new l62(this, i, (byte) 0));
                    return;
                } else {
                    d0(i);
                    return;
                }
            }
            return;
        }
        d0(i);
    }

    public final void f0() {
        int i;
        kl8 kl8Var = this.h1;
        if (kl8Var != null) {
            this.G.e = true;
            EditTextBoldCursor editField = kl8Var.getEditField();
            editField.requestFocus();
            hl.F3(editField);
        }
        if (hl.D) {
            i = 0;
        } else {
            i = 2;
        }
        j0(i);
        if (!hl.D && !this.f1 && !hl.E && !hl.P1()) {
            this.H = true;
            p1 p1Var = this.V0;
            hl.r(p1Var);
            hl.e3(p1Var, 100L);
        }
    }

    @Override
    public int getButtonsHideOffset() {
        return hl.M(70.0f);
    }

    @Override
    public int getCurrentItemTop() {
        View childAt;
        ub9 U;
        int i;
        nsb nsbVar = this.s;
        if (nsbVar.getChildCount() <= 1 || (childAt = nsbVar.getChildAt(1)) == null) {
            return Integer.MAX_VALUE;
        }
        View G = nsbVar.G(childAt);
        if (G == null) {
            U = null;
        } else {
            U = nsbVar.U(G);
        }
        ba9 ba9Var = (ba9) U;
        int y = (((int) childAt.getY()) - hl.m) - hl.M(20.0f);
        if (y > 0 && ba9Var != null && ba9Var.b() == 1) {
            i = y;
        } else {
            i = 0;
        }
        if (y < 0 || ba9Var == null || ba9Var.b() != 1) {
            y = i;
        }
        return hl.M(25.0f) + y;
    }

    public int getEmojiPadding() {
        return this.c1;
    }

    @Override
    public int getFirstOffset() {
        return hl.M(17.0f) + getListTopPadding();
    }

    @Override
    public int getListTopPadding() {
        return this.S0;
    }

    @Override
    public ArrayList<xsb> getThemeDescriptions() {
        ArrayList<xsb> arrayList = new ArrayList<>();
        int i = xrb.A5;
        nsb nsbVar = this.s;
        arrayList.add(new xsb(nsbVar, 32768, (Class[]) null, (Paint) null, (Drawable[]) null, (wsb) null, i));
        arrayList.add(new xsb(nsbVar, 16, new Class[]{a72.class}, (Paint) null, (Drawable[]) null, (wsb) null, xrb.a7));
        int i2 = xrb.p7;
        arrayList.add(new xsb(nsbVar, 262144, new Class[]{oh5.class}, new String[]{"textView2"}, (Drawable[]) null, (wsb) null, i2));
        int i3 = xrb.m6;
        arrayList.add(new xsb(nsbVar, 8388608, new Class[]{kl8.class}, new String[]{"deleteImageView"}, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(nsbVar, 8388608, new Class[]{kl8.class}, new String[]{"moveImageView"}, (Drawable[]) null, (wsb) null, i3));
        arrayList.add(new xsb(nsbVar, 262144, new Class[]{kl8.class}, new String[]{"textView2"}, (Drawable[]) null, (wsb) null, i2));
        arrayList.add(new xsb(nsbVar, 0, new Class[]{kl8.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i3));
        int i4 = xrb.k7;
        arrayList.add(new xsb(nsbVar, 0, new Class[]{kl8.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i4));
        arrayList.add(new xsb(nsbVar, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, xrb.M6));
        int i5 = xrb.N6;
        arrayList.add(new xsb(nsbVar, 0, new Class[]{tob.class}, new String[]{"checkBox"}, (Drawable[]) null, (wsb) null, i5));
        arrayList.add(new xsb(nsbVar, 32, new Class[]{pob.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, i5));
        arrayList.add(new xsb(nsbVar, 0, new Class[]{pob.class}, new String[]{"imageView"}, (Drawable[]) null, (wsb) null, i4));
        return arrayList;
    }

    public final void h0(int i, kk8 kk8Var) {
        int i2;
        tk8 tk8Var = this.n1;
        if (kk8Var != null) {
            tk8Var.a.put(i, kk8Var);
        } else {
            tk8Var.a.remove(i);
        }
        if (i == -2) {
            i2 = this.o0;
        } else if (i == -3) {
            i2 = this.q0;
        } else {
            int i3 = this.u0;
            if (i3 >= 0 && i >= 0 && i < this.N) {
                i2 = i + i3;
            } else {
                i2 = -1;
            }
        }
        if (i2 >= 0) {
            ub9 L = this.s.L(i2);
            if (L != null) {
                View view = L.a;
                if (view instanceof kl8) {
                    ((kl8) view).e.a(kk8Var, true);
                }
            }
            this.r.g(i2);
        }
        if (kk8Var instanceof pk8) {
            pk8 pk8Var = (pk8) kk8Var;
            String str = pk8Var.b;
            af2 af2Var = new af2(this, kk8Var, (byte) 10);
            m2d m2dVar = this.R;
            HashMap hashMap = m2dVar.c;
            HashMap hashMap2 = m2dVar.b;
            if (hashMap2.containsKey(str)) {
                af2Var.a((TLRPC.WebPage) hashMap2.get(str), null);
            } else {
                boolean containsKey = hashMap.containsKey(str);
                ArrayList arrayList = (ArrayList) hashMap.get(str);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    hashMap.put(str, arrayList);
                }
                arrayList.add(af2Var);
                if (!containsKey) {
                    TL_account.getWebPagePreview getwebpagepreview = new TL_account.getWebPagePreview();
                    getwebpagepreview.message = str;
                    ConnectionsManager.getInstance(m2dVar.a).sendRequestTyped(getwebpagepreview, new ic((byte) 0), new sc7(m2dVar, str, (byte) 21));
                }
            }
            U(pk8Var, false);
        }
        S();
    }

    @Override
    public final boolean i() {
        return this.Y0;
    }

    public final void i0(int r5, android.view.View r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h72.i0(int, android.view.View):void");
    }

    @Override
    public final int j() {
        return 1;
    }

    public final void j0(int i) {
        boolean z;
        kl8 kl8Var;
        if (this.J) {
            vz5 vz5Var = this.G;
            lz1 lz1Var = null;
            s12 s12Var = this.b;
            if (i == 1) {
                a34 a34Var = this.F;
                if (a34Var != null && a34Var.getVisibility() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                a34 a34Var2 = this.F;
                if (a34Var2 != null && a34Var2.d1 != wec.t0) {
                    s12Var.o3.removeView(a34Var2);
                    this.F = null;
                    a34Var2 = null;
                }
                if (a34Var2 == null) {
                    a34 a34Var3 = new a34(null, true, false, false, getContext(), true, null, null, true, this.a, false, false);
                    this.F = a34Var3;
                    a34Var3.c = 3;
                    a34Var3.x0 = false;
                    a34Var3.x2 = false;
                    a34Var3.setShouldDrawBackground(false);
                    a34 a34Var4 = this.F;
                    a34Var4.V0 = false;
                    a34Var4.setVisibility(8);
                    if (hl.P1()) {
                        this.F.setForseMultiwindowLayout(true);
                    }
                    this.F.setDelegate(new p62(this));
                    s12Var.o3.addView(this.F);
                    this.F.setBottomInset(hl.n);
                }
                this.F.setVisibility(0);
                this.b1 = true;
                a34 a34Var5 = this.F;
                if (this.d1 <= 0) {
                    if (hl.P1()) {
                        this.d1 = hl.M(150.0f);
                    } else {
                        this.d1 = ef7.d1().getInt("kbd_height", hl.M(200.0f));
                    }
                }
                int i2 = this.e1;
                if (i2 <= 0) {
                    if (hl.P1()) {
                        i2 = hl.M(150.0f);
                        this.e1 = i2;
                    } else {
                        i2 = ef7.d1().getInt("kbd_height_land3", hl.M(200.0f));
                        this.e1 = i2;
                    }
                }
                Point point = hl.q;
                if (point.x <= point.y) {
                    i2 = this.d1;
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) a34Var5.getLayoutParams();
                layoutParams.height = hl.n + i2;
                a34Var5.setLayoutParams(layoutParams);
                if (!hl.E && !hl.P1() && (kl8Var = this.h1) != null) {
                    hl.u1(kl8Var.getEditField());
                }
                this.c1 = i2;
                vz5Var.a();
                s12Var.o3.requestLayout();
                kl8 kl8Var2 = this.h1;
                if (kl8Var2 != null) {
                    lz1Var = kl8Var2.getEmojiButton();
                }
                if (lz1Var != null) {
                    lz1Var.j(jz1.d, true);
                }
                if (!z && !this.f1) {
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(this.c1, 0.0f);
                    ofFloat.addUpdateListener(new n62(this, (byte) 1));
                    ofFloat.addListener(new q62(this, (byte) 1));
                    ofFloat.setDuration(250L);
                    ofFloat.setInterpolator(hb.w);
                    ofFloat.start();
                    return;
                }
                return;
            }
            kl8 kl8Var3 = this.h1;
            if (kl8Var3 != null) {
                lz1Var = kl8Var3.getEmojiButton();
            }
            if (lz1Var != null) {
                lz1Var.j(jz1.e, true);
            }
            a34 a34Var6 = this.F;
            if (a34Var6 != null) {
                this.b1 = false;
                this.i1 = false;
                if (hl.D || hl.E) {
                    a34Var6.setVisibility(8);
                }
            }
            if (i == 0) {
                this.c1 = 0;
            }
            vz5Var.a();
            s12Var.o3.requestLayout();
        }
    }

    @Override
    public final boolean k() {
        if (this.b1) {
            Z(true);
            return true;
        } else if (!R()) {
            return true;
        } else {
            return false;
        }
    }

    public final void k0(int i) {
        ub9 L = this.s.L(this.u0 + i);
        if (L != null) {
            View view = L.a;
            if (view instanceof kl8) {
                kl8 kl8Var = (kl8) view;
                if (kl8Var.getTop() > hl.M(40.0f)) {
                    z62 z62Var = this.y;
                    if (z62Var != null) {
                        z62Var.f();
                    }
                    String M0 = xd6.M0(2131746901, null);
                    oi5 oi5Var = this.E;
                    oi5Var.setText(M0);
                    oi5Var.c(kl8Var.getCheckBox());
                    ImageView imageView = oi5Var.b;
                    imageView.setTranslationX(imageView.getTranslationX() + hl.M(48.0f));
                    oi5Var.setTranslationY(oi5Var.getTranslationY() + hl.M(10.0f));
                }
            }
        }
    }

    public final void l0(int i, ogc ogcVar, int i2, int i3) {
        jw5 I = jw5.I(this, null, new View(getContext()));
        I.s = (short) 0;
        I.t = false;
        I.b(2131232339, xd6.M0(2131745990, null), new l62(this, i, (byte) 1), false);
        I.b(2131232116, xd6.M0(2131751555, null), new l62(this, i, (byte) 2), true);
        dy9 dy9Var = new dy9(getContext(), this.a);
        I.p = new fm1(dy9Var, (byte) 1);
        I.d0 = hl.M(185.0f);
        I.b0();
        dy9Var.e(I);
        jl0 c = dy9Var.n.c(null, null, false);
        c.q(cyd.k(dy9Var.b));
        c.r(hl.M(8.0f));
        c.S.e = true;
        c.s(hl.M(16.0f));
        dy9Var.G = c;
        dy9Var.F = (Drawable) ogcVar.a(dy9Var.s);
        Point point = hl.q;
        int i4 = (point.x - i2) / 2;
        int i5 = (point.y - i3) / 2;
        int i6 = i2 + i4;
        int i7 = i3 + i5;
        c.setBounds(i4 - hl.M(8.0f), i5 - hl.M(8.0f), hl.M(8.0f) + i6, hl.M(8.0f) + i7);
        dy9Var.F.setBounds(i4, i5, i6, i7);
        ((FrameLayout.LayoutParams) dy9Var.y.getLayoutParams()).gravity = 1;
        dy9Var.M = true;
        dy9Var.show();
    }

    public final void m0() {
        trb trbVar = this.a;
        try {
            int v0 = xrb.v0(xrb.N6, trbVar);
            int v02 = xrb.v0(xrb.k7, trbVar);
            if (v0 != this.q1 || v02 != this.r1) {
                this.q1 = v0;
                this.r1 = v02;
                Drawable drawable = this.o1;
                if (drawable != null) {
                    drawable.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
                }
                Drawable drawable2 = this.p1;
                if (drawable2 != null) {
                    drawable2.setColorFilter(new PorterDuffColorFilter(v02, PorterDuff.Mode.MULTIPLY));
                }
                nsb nsbVar = this.s;
                if (nsbVar != null) {
                    for (int i = 0; i < nsbVar.getChildCount(); i++) {
                        View childAt = nsbVar.getChildAt(i);
                        if (childAt instanceof pob) {
                            childAt.invalidate();
                        }
                    }
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    public final void n0() {
        boolean z;
        int i;
        this.p0 = -1;
        this.q0 = -1;
        this.r0 = -1;
        this.G0 = -1;
        this.C0 = -1;
        this.I0 = -1;
        this.J0 = -1;
        this.K0 = -1;
        this.L0 = -1;
        this.D0 = -1;
        this.F0 = -1;
        this.E0 = -1;
        this.H0 = -1;
        ahc ahcVar = this.N0;
        ahcVar.b = -1;
        ahc ahcVar2 = this.O0;
        ahcVar2.b = -1;
        this.M0 = -1;
        this.z0 = -1;
        this.A0 = -1;
        this.v0 = -1;
        this.u0 = -1;
        this.y0 = -1;
        this.o0 = -1;
        this.m0 = true;
        int i2 = 3;
        this.R0 = 3;
        this.n0 = 2;
        boolean z2 = this.n;
        if (!z2) {
            this.R0 = 4;
            this.o0 = 3;
            i2 = 4;
        }
        int i3 = i2 + 1;
        this.s0 = i2;
        int i4 = i2 + 2;
        this.R0 = i4;
        this.t0 = i3;
        int i5 = this.N;
        if (i5 != 0) {
            this.u0 = i4;
            i4 += i5;
            this.R0 = i4;
        }
        if (i5 != this.L.length) {
            int i6 = i4 + 1;
            this.R0 = i6;
            this.v0 = i4;
            i4 = i6;
        }
        this.w0 = i4;
        int i7 = i4 + 2;
        this.R0 = i7;
        this.x0 = i4 + 1;
        if (z2) {
            i = i4 + 3;
            this.R0 = i;
            this.A0 = i7;
            if (this.h0) {
                int i8 = i4 + 4;
                this.R0 = i8;
                this.z0 = i;
                i = i8;
            }
        } else {
            TLRPC.Chat chat = ((cv1) this.b.Z1).e;
            if (gd2.T(chat) && !chat.megagroup) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                int i9 = this.R0;
                this.R0 = i9 + 1;
                this.C0 = i9;
            } else {
                this.b0 = true;
            }
            int i10 = this.R0;
            int i11 = i10 + 1;
            this.R0 = i11;
            this.G0 = i10;
            if (!z) {
                int i12 = i10 + 2;
                this.R0 = i12;
                this.D0 = i11;
                i11 = i12;
            } else {
                this.U = false;
            }
            this.E0 = i11;
            this.F0 = i11 + 1;
            int i13 = i11 + 3;
            this.R0 = i13;
            this.H0 = i11 + 2;
            if (z) {
                ahcVar.b = i13;
                i13 = i11 + 5;
                this.R0 = i13;
                ahcVar2.b = i11 + 4;
                if (ahcVar2.a) {
                    int i14 = i11 + 6;
                    this.R0 = i14;
                    this.M0 = i13;
                    i13 = i14;
                }
            }
            int i15 = i13 + 1;
            this.R0 = i15;
            this.I0 = i13;
            if (this.V != 0 || this.W != 0) {
                this.J0 = i15;
                int i16 = i13 + 3;
                this.K0 = i13 + 2;
                int i17 = i13 + 4;
                this.R0 = i17;
                this.L0 = i16;
                i15 = i17;
            }
            i = i15 + 1;
            this.R0 = i;
            this.y0 = i15;
            if (this.d0) {
                this.p0 = i;
                int i18 = i15 + 3;
                this.q0 = i15 + 2;
                int i19 = i15 + 4;
                this.R0 = i19;
                this.r0 = i18;
                i = i19;
            }
        }
        this.R0 = i + 1;
        this.B0 = i;
    }

    @Override
    public final void p() {
        this.I = true;
        s12 s12Var = this.b;
        lq7.f(s12Var.G3).n(this, lq7.w0);
        if (this.J) {
            lq7.e().n(this, lq7.l4);
            a34 a34Var = this.F;
            if (a34Var != null) {
                s12Var.o3.removeView(a34Var);
            }
        }
    }

    @Override
    public final void requestLayout() {
        if (this.j0) {
            return;
        }
        super.requestLayout();
    }

    @Override
    public final boolean s() {
        if (!R()) {
            return false;
        }
        return true;
    }

    public void setDelegate(g72 g72Var) {
        this.k0 = g72Var;
    }

    @Override
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        this.b.b.invalidate();
    }

    @Override
    public final void t() {
        this.b.H1();
    }

    @Override
    public final void updateColors() {
        try {
            this.k1.setColor(xrb.v0(xrb.Yl, this.a));
            m0();
            invalidate();
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void v(float f) {
        this.b.H1();
    }

    @Override
    public final void w(int i) {
        int i2;
        boolean z;
        if (i == 40) {
            boolean z2 = this.n;
            int i3 = 0;
            int i4 = 1;
            s12 s12Var = this.b;
            CharSequence[] charSequenceArr = this.L;
            if (z2) {
                CharSequence[] charSequenceArr2 = {Y(this.O)};
                int i5 = s12Var.G3;
                ArrayList<TLRPC.MessageEntity> Y = qu6.d0(i5).Y(charSequenceArr2, true, true);
                CharSequence charSequence = charSequenceArr2[0];
                if (Y != null) {
                    int size = Y.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        TLRPC.MessageEntity messageEntity = Y.get(i6);
                        if (messageEntity.offset + messageEntity.length > charSequence.length()) {
                            messageEntity.length = charSequence.length() - messageEntity.offset;
                        }
                    }
                }
                TLRPC.TL_messageMediaToDo tL_messageMediaToDo = new TLRPC.TL_messageMediaToDo();
                TLRPC.TodoList todoList = new TLRPC.TodoList();
                tL_messageMediaToDo.todo = todoList;
                boolean z3 = this.h0;
                if (z3 && this.g0) {
                    z = true;
                } else {
                    z = false;
                }
                todoList.others_can_append = z;
                todoList.others_can_complete = z3;
                todoList.title = new TLRPC.TL_textWithEntities();
                tL_messageMediaToDo.todo.title.text = charSequence.toString();
                tL_messageMediaToDo.todo.title.entities = Y;
                for (int i7 = 0; i7 < charSequenceArr.length; i7++) {
                    if (!TextUtils.isEmpty(Y(charSequenceArr[i7]))) {
                        CharSequence[] charSequenceArr3 = {Y(charSequenceArr[i7])};
                        ArrayList<TLRPC.MessageEntity> Y2 = qu6.d0(i5).Y(charSequenceArr3, true, true);
                        CharSequence charSequence2 = charSequenceArr3[0];
                        if (Y2 != null) {
                            int size2 = Y2.size();
                            for (int i8 = 0; i8 < size2; i8++) {
                                TLRPC.MessageEntity messageEntity2 = Y2.get(i8);
                                if (messageEntity2.offset + messageEntity2.length > charSequence2.length()) {
                                    messageEntity2.length = charSequence2.length() - messageEntity2.offset;
                                }
                            }
                        }
                        TLRPC.TodoItem todoItem = new TLRPC.TodoItem();
                        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
                        todoItem.title = tL_textWithEntities;
                        tL_textWithEntities.text = charSequence2.toString();
                        todoItem.title.entities = Y2;
                        todoItem.id = tL_messageMediaToDo.todo.list.size() + 1;
                        tL_messageMediaToDo.todo.list.add(todoItem);
                    }
                }
                jj.X(i5, s12Var.W0(), s12Var.S0() + 1, new ft(this, (cv1) s12Var.Z1, tL_messageMediaToDo, (byte) 12));
                return;
            }
            boolean z4 = this.d0;
            nsb nsbVar = this.s;
            boolean[] zArr = this.M;
            if (z4 && !this.Y0) {
                int i9 = 0;
                while (i3 < zArr.length) {
                    if (!TextUtils.isEmpty(Y(charSequenceArr[i3])) && zArr[i3]) {
                        i9++;
                    }
                    i3++;
                }
                if (i9 <= 0) {
                    for (int i10 = this.u0; i10 < this.u0 + this.N; i10++) {
                        ub9 L = nsbVar.L(i10);
                        if (L != null) {
                            View view = L.a;
                            if (view instanceof kl8) {
                                kl8 kl8Var = (kl8) view;
                                if (kl8Var.getTop() > hl.M(40.0f)) {
                                    z62 z62Var = this.y;
                                    if (z62Var != null) {
                                        z62Var.f();
                                    }
                                    String M0 = xd6.M0(2131746874, null);
                                    oi5 oi5Var = this.E;
                                    oi5Var.setText(M0);
                                    oi5Var.c(kl8Var.getCheckBox());
                                    return;
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            int i11 = 0;
            while (true) {
                int length = charSequenceArr.length;
                tk8 tk8Var = this.n1;
                if (i11 < length) {
                    if (TextUtils.isEmpty(Y(charSequenceArr[i11])) && tk8Var.b(i11) != null) {
                        this.W0 = true;
                        this.X0 = i11;
                        nsbVar.B0(this.u0 + i11);
                        return;
                    }
                    i11++;
                } else {
                    CharSequence[] charSequenceArr4 = {Y(this.O)};
                    int i12 = s12Var.G3;
                    ArrayList<TLRPC.MessageEntity> Y3 = qu6.d0(i12).Y(charSequenceArr4, true, true);
                    CharSequence charSequence3 = charSequenceArr4[0];
                    if (Y3 != null) {
                        int size3 = Y3.size();
                        for (int i13 = 0; i13 < size3; i13++) {
                            TLRPC.MessageEntity messageEntity3 = Y3.get(i13);
                            if (messageEntity3.offset + messageEntity3.length > charSequence3.length()) {
                                messageEntity3.length = charSequence3.length() - messageEntity3.offset;
                            }
                        }
                    }
                    TLRPC.TL_messageMediaPoll tL_messageMediaPoll = new TLRPC.TL_messageMediaPoll();
                    TLRPC.TL_poll tL_poll = new TLRPC.TL_poll();
                    tL_messageMediaPoll.poll = tL_poll;
                    tL_poll.multiple_choice = this.c0;
                    tL_poll.quiz = this.d0;
                    tL_poll.public_voters = !this.b0;
                    tL_poll.open_answers = this.U;
                    tL_poll.revoting_disabled = !this.S;
                    tL_poll.shuffle_answers = this.T;
                    tL_poll.subscribers_only = this.N0.a;
                    if (this.O0.a) {
                        ArrayList arrayList = this.Q0;
                        if (!arrayList.isEmpty()) {
                            TLRPC.Poll poll = tL_messageMediaPoll.poll;
                            poll.flags |= 4096;
                            poll.countries_iso2.addAll(arrayList);
                        }
                    }
                    TLRPC.Poll poll2 = tL_messageMediaPoll.poll;
                    poll2.creator = true;
                    int i14 = this.V;
                    if (i14 != 0) {
                        poll2.hide_results_until_close = this.a0;
                        poll2.close_period = i14;
                        poll2.flags |= 16;
                    } else {
                        int i15 = this.W;
                        if (i15 != 0) {
                            poll2.hide_results_until_close = this.a0;
                            poll2.close_date = i15;
                            poll2.flags |= 32;
                        }
                    }
                    poll2.question = new TLRPC.TL_textWithEntities();
                    tL_messageMediaPoll.poll.question.text = charSequence3.toString();
                    tL_messageMediaPoll.poll.question.entities = Y3;
                    ArrayList arrayList2 = new ArrayList(this.K);
                    int i16 = 0;
                    while (i16 < charSequenceArr.length) {
                        if (TextUtils.isEmpty(Y(charSequenceArr[i16]))) {
                            tk8Var.h(tL_messageMediaPoll.poll.answers.size());
                            i2 = i3;
                        } else {
                            CharSequence[] charSequenceArr5 = new CharSequence[i4];
                            charSequenceArr5[i3] = Y(charSequenceArr[i16]);
                            ArrayList<TLRPC.MessageEntity> Y4 = qu6.d0(i12).Y(charSequenceArr5, i4, i4);
                            CharSequence charSequence4 = charSequenceArr5[i3];
                            if (Y4 != null) {
                                int size4 = Y4.size();
                                int i17 = i3;
                                while (i17 < size4) {
                                    TLRPC.MessageEntity messageEntity4 = Y4.get(i17);
                                    int i18 = i3;
                                    if (messageEntity4.offset + messageEntity4.length > charSequence4.length()) {
                                        messageEntity4.length = charSequence4.length() - messageEntity4.offset;
                                    }
                                    i17++;
                                    i3 = i18;
                                }
                            }
                            i2 = i3;
                            TLRPC.TL_pollAnswer tL_pollAnswer = new TLRPC.TL_pollAnswer();
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = new TLRPC.TL_textWithEntities();
                            tL_pollAnswer.text = tL_textWithEntities2;
                            tL_textWithEntities2.text = charSequence4.toString();
                            tL_pollAnswer.text.entities = Y4;
                            byte[] bArr = new byte[1];
                            tL_pollAnswer.option = bArr;
                            bArr[i2] = (byte) (tL_messageMediaPoll.poll.answers.size() + 48);
                            if ((this.c0 || this.d0) && zArr[i16]) {
                                arrayList2.add(Integer.valueOf(tL_messageMediaPoll.poll.answers.size()));
                            }
                            tL_messageMediaPoll.poll.answers.add(tL_pollAnswer);
                        }
                        i16++;
                        i3 = i2;
                        i4 = 1;
                    }
                    int i19 = i3;
                    tL_messageMediaPoll.results = new TLRPC.TL_pollResults();
                    CharSequence Y5 = Y(this.Q);
                    if (Y5 != null) {
                        tL_messageMediaPoll.results.solution = Y5.toString();
                        CharSequence[] charSequenceArr6 = new CharSequence[1];
                        charSequenceArr6[i19] = Y5;
                        ArrayList<TLRPC.MessageEntity> Y6 = qu6.d0(i12).Y(charSequenceArr6, true, true);
                        if (Y6 != null && !Y6.isEmpty()) {
                            tL_messageMediaPoll.results.solution_entities = Y6;
                        }
                        if (!TextUtils.isEmpty(tL_messageMediaPoll.results.solution)) {
                            tL_messageMediaPoll.results.flags |= 16;
                        }
                    }
                    jj.X(i12, s12Var.W0(), s12Var.S0() + 1, new ku0(this, (cv1) s12Var.Z1, tL_messageMediaPoll, arrayList2, (byte) 6));
                    return;
                }
            }
        }
    }
}
