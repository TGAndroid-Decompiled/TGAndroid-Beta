package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class gj1 extends e implements kp7, tp5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public String G;
    public LinearLayout H;
    public fh5 I;
    public EditTextBoldCursor J;
    public boolean K;
    public q49 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public LinearLayout Q;
    public g76 R;
    public w49 S;
    public w49 T;
    public job U;
    public TextView V;
    public tf1 W;
    public fh5 X;
    public int Y;
    public String Z;
    public r7 a;
    public z31 a0;
    public l53 b;
    public boolean b0;
    public kj2 c;
    public boolean c0;
    public qv3 d;
    public boolean d0;
    public kfa e;
    public TLRPC.TL_chatInviteExported e0;
    public mc0 f;
    public boolean f0;
    public job g0;
    public b91 h;
    public final ArrayList h0;
    public tc6 i0;
    public final int j0;
    public final long k0;
    public boolean l0;
    public final Boolean m0;
    public dj1 n;
    public TLRPC.InputFile n0;
    public TLRPC.InputFile o0;
    public TLRPC.VideoSize p0;
    public String q0;
    public AnimatorSet r;
    public double r0;
    public ej1 s;
    public boolean s0;
    public boolean t0;
    public Integer u0;
    public kfc v0;
    public final rc0 w;
    public ie w0;
    public final up5 x;
    public final xi1 x0;
    public EditTextBoldCursor y;
    public ValueAnimator y0;
    public int z0;

    public gj1(Bundle bundle) {
        super(bundle);
        this.h0 = new ArrayList();
        this.l0 = true;
        this.x0 = new xi1(this, (byte) 0);
        int i = bundle.getInt("step", 0);
        this.j0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.m0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.w = new rc0((wqb) null);
            this.x = new up5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new zi1(this, (byte) 1));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.l0 = z;
            this.c0 = !z;
            if (!z && !this.f0) {
                this.f0 = true;
                n0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new zi1(this, (byte) 0));
            }
        }
        this.k0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final void H(float f) {
        ej1 ej1Var = this.s;
        if (ej1Var == null) {
            return;
        }
        ej1Var.setProgress(f);
    }

    @Override
    public final void O(boolean z, boolean z2) {
        ej1 ej1Var = this.s;
        if (ej1Var == null) {
            return;
        }
        ej1Var.setProgress(0.0f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        hm.c3(new yi1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(brb.U7));
        hashSet.add(Integer.valueOf(brb.T7));
        hashSet.add(Integer.valueOf(brb.S7));
        hashSet.add(Integer.valueOf(brb.R7));
        hashSet.add(Integer.valueOf(brb.Q7));
        hashSet.add(Integer.valueOf(brb.P7));
        hashSet.add(Integer.valueOf(brb.O7));
        hashSet.add(Integer.valueOf(brb.J7));
        hashSet.add(Integer.valueOf(brb.y6));
        hashSet.add(Integer.valueOf(brb.z6));
        hashSet.add(Integer.valueOf(brb.h7));
        hashSet.add(Integer.valueOf(brb.g7));
        hashSet.add(Integer.valueOf(brb.L6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.s8));
    }

    @Override
    public final View createView(Context context) {
        int i;
        boolean z;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        float f2;
        int i8;
        float f3;
        float f4;
        int i9;
        float f5;
        float f6;
        int i10;
        float f7;
        float f8;
        float f9;
        float f10;
        int i11;
        int i12;
        int i13;
        final gj1 gj1Var = this;
        qv3 qv3Var = gj1Var.d;
        if (qv3Var != null) {
            qv3Var.o();
        }
        gj1Var.actionBar.setBackButtonImage(2131231244);
        gj1Var.actionBar.setAllowOverlayTitle(true);
        gj1Var.actionBar.setActionBarMenuOnItemClick(new r8(gj1Var, (byte) 22));
        r6 u = gj1Var.actionBar.u();
        Drawable e = b10.e(context, 2131231246);
        int i14 = brb.v8;
        int w0 = brb.w0(null, i14, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e.setColorFilter(new PorterDuffColorFilter(w0, mode));
        kj2 kj2Var = new kj2(brb.w0(null, i14, false));
        gj1Var.c = kj2Var;
        l53 l53Var = new l53(e, kj2Var);
        gj1Var.b = l53Var;
        int L = hm.L(56.0f);
        String M0 = nd6.M0(2131751287, null);
        boolean z2 = u.c;
        a aVar = u.b;
        if (z2) {
            i = aVar.r0;
        } else {
            i = aVar.q0;
        }
        r7 c = u.c(1, 0, null, i, l53Var, L, M0, null);
        gj1Var.a = c;
        asb.x(c, e, i14, null, mode);
        int i15 = gj1Var.j0;
        if (i15 == 0) {
            gj1Var.actionBar.setTitle(nd6.M0(2131748008, null));
            iz0 iz0Var = new iz0(gj1Var, context, (byte) 1);
            iz0Var.setOnTouchListener(new p8((byte) 26));
            gj1Var.fragmentView = iz0Var;
            int i16 = brb.d6;
            iz0Var.setTag(Integer.valueOf(i16));
            asb.h(i16, null, gj1Var.fragmentView);
            LinearLayout linearLayout = new LinearLayout(context);
            gj1Var.M = linearLayout;
            linearLayout.setOrientation(1);
            iz0Var.addView(gj1Var.M, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            gj1Var.M.addView(frameLayout, dve.o(-1, -2));
            mc0 mc0Var = new mc0((byte) 2, context, gj1Var);
            gj1Var.f = mc0Var;
            mc0Var.setRoundRadius(hm.L(32.0f));
            rc0 rc0Var = gj1Var.w;
            rc0Var.j(5L, null, null, null);
            gj1Var.f.setImageDrawable(rc0Var);
            mc0 mc0Var2 = gj1Var.f;
            boolean z3 = nd6.a0;
            if (z3) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i17 = i7 | 48;
            if (z3) {
                f = 0.0f;
            } else {
                f = 16.0f;
            }
            if (z3) {
                f2 = 16.0f;
            } else {
                f2 = 0.0f;
            }
            frameLayout.addView(mc0Var2, dve.d(64, 64.0f, i17, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            b91 b91Var = new b91(gj1Var, context, paint, (byte) 1);
            gj1Var.h = b91Var;
            b91Var.setContentDescription(nd6.M0(2131752145, null));
            b91 b91Var2 = gj1Var.h;
            boolean z4 = nd6.a0;
            if (z4) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            int i18 = i8 | 48;
            if (z4) {
                f3 = 0.0f;
            } else {
                f3 = 16.0f;
            }
            if (z4) {
                f4 = 16.0f;
            } else {
                f4 = 0.0f;
            }
            frameLayout.addView(b91Var2, dve.d(64, 64.0f, i18, f3, 12.0f, f4, 12.0f));
            gj1Var.h.setOnClickListener(new aj1(gj1Var, (byte) 1));
            gj1Var.L = new q49(2131623959, hm.L(60.0f), hm.L(60.0f), false, null);
            dj1 dj1Var = new dj1((byte) 0, context, gj1Var);
            gj1Var.n = dj1Var;
            dj1Var.setScaleType(ImageView.ScaleType.CENTER);
            gj1Var.n.setAnimation(gj1Var.L);
            gj1Var.n.setEnabled(false);
            gj1Var.n.setClickable(false);
            gj1Var.n.setPadding(hm.L(0.0f), 0, 0, hm.L(1.0f));
            dj1 dj1Var2 = gj1Var.n;
            boolean z5 = nd6.a0;
            if (z5) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i19 = i9 | 48;
            if (z5) {
                f5 = 0.0f;
            } else {
                f5 = 15.0f;
            }
            if (z5) {
                f6 = 15.0f;
            } else {
                f6 = 0.0f;
            }
            frameLayout.addView(dj1Var2, dve.d(64, 64.0f, i19, f5, 12.0f, f6, 12.0f));
            ej1 ej1Var = new ej1(gj1Var, context, (byte) 0);
            gj1Var.s = ej1Var;
            ej1Var.setSize(hm.L(30.0f));
            gj1Var.s.setProgressColor(-1);
            gj1Var.s.setNoProgress(false);
            ej1 ej1Var2 = gj1Var.s;
            boolean z6 = nd6.a0;
            if (z6) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            int i20 = i10 | 48;
            if (z6) {
                f7 = 0.0f;
            } else {
                f7 = 16.0f;
            }
            if (z6) {
                f8 = 16.0f;
            } else {
                f8 = 0.0f;
            }
            frameLayout.addView(ej1Var2, dve.d(64, 64.0f, i20, f7, 12.0f, f8, 12.0f));
            gj1Var.j0(false, false);
            qv3 qv3Var2 = new qv3(context, iz0Var, gj1Var, 0, false, null);
            gj1Var = gj1Var;
            gj1Var.d = qv3Var2;
            qv3Var2.setHint(nd6.M0(2131751057, null));
            String str = gj1Var.G;
            if (str != null) {
                gj1Var.d.setText(str);
                gj1Var.G = null;
            }
            gj1Var.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            gj1Var.d.getEditText().setSingleLine(true);
            gj1Var.d.getEditText().setImeOptions(5);
            gj1Var.d.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(gj1Var) {
                public final gj1 b;

                {
                    this.b = gj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i21, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b = r2;
                    gj1 gj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i21 != 5 || TextUtils.isEmpty(gj1Var2.d.getEditText().getText())) {
                                return false;
                            }
                            gj1Var2.y.requestFocus();
                            return true;
                        default:
                            if (i21 != 6 || (r7Var = gj1Var2.a) == null) {
                                return false;
                            }
                            r7Var.performClick();
                            return true;
                    }
                }
            });
            qv3 qv3Var3 = gj1Var.d;
            boolean z7 = nd6.a0;
            if (z7) {
                f9 = 5.0f;
            } else {
                f9 = 96.0f;
            }
            if (z7) {
                f10 = 96.0f;
            } else {
                f10 = 5.0f;
            }
            frameLayout.addView(qv3Var3, dve.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            gj1Var.y = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 18.0f);
            asb.D(gj1Var.y, brb.H6, null);
            EditTextBoldCursor editTextBoldCursor2 = gj1Var.y;
            int i21 = brb.G6;
            asb.X(editTextBoldCursor2, i21, null);
            gj1Var.y.setBackgroundDrawable(null);
            asb.F(gj1Var.y, brb.k6, brb.l6, brb.p7, gj1Var.getResourceProvider());
            gj1Var.y.setPadding(0, 0, 0, hm.L(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = gj1Var.y;
            if (nd6.a0) {
                i11 = 5;
            } else {
                i11 = 3;
            }
            editTextBoldCursor3.setGravity(i11);
            gj1Var.y.setInputType(180225);
            gj1Var.y.setImeOptions(6);
            gj1Var.y.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            gj1Var.y.setHint(nd6.M0(2131751392, null));
            asb.v(gj1Var.y, i21, null);
            gj1Var.y.setCursorSize(hm.L(20.0f));
            gj1Var.y.setCursorWidth(1.5f);
            gj1Var.M.addView(gj1Var.y, dve.k(24.0f, 18.0f, 24.0f, 0.0f, -1, -2));
            gj1Var.y.setOnEditorActionListener(new TextView.OnEditorActionListener(gj1Var) {
                public final gj1 b;

                {
                    this.b = gj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i212, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b = r2;
                    gj1 gj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i212 != 5 || TextUtils.isEmpty(gj1Var2.d.getEditText().getText())) {
                                return false;
                            }
                            gj1Var2.y.requestFocus();
                            return true;
                        default:
                            if (i212 != 6 || (r7Var = gj1Var2.a) == null) {
                                return false;
                            }
                            r7Var.performClick();
                            return true;
                    }
                }
            });
            gj1Var.y.addTextChangedListener(new fj1((byte) 0));
            TextView textView = new TextView(context);
            gj1Var.V = textView;
            textView.setTextSize(1, 15.0f);
            asb.X(gj1Var.V, brb.F6, null);
            TextView textView2 = gj1Var.V;
            if (nd6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            textView2.setGravity(i12);
            gj1Var.V.setText(nd6.M0(2131751395, null));
            LinearLayout linearLayout2 = gj1Var.M;
            TextView textView3 = gj1Var.V;
            if (nd6.a0) {
                i13 = 5;
            } else {
                i13 = 3;
            }
            linearLayout2.addView(textView3, dve.t(-2, -2, i13, 24, 10, 24, 20));
        } else if (i15 == 1) {
            ScrollView scrollView = new ScrollView(context);
            gj1Var.fragmentView = scrollView;
            scrollView.setFillViewport(true);
            LinearLayout linearLayout3 = new LinearLayout(context);
            gj1Var.M = linearLayout3;
            linearLayout3.setOrientation(1);
            scrollView.addView(gj1Var.M, new FrameLayout.LayoutParams(-1, -2));
            ye7 messagesController = gj1Var.getMessagesController();
            long j = gj1Var.k0;
            TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
            if (N0 != null && (!de2.T(N0) || de2.n0(N0))) {
                z = true;
            } else {
                z = false;
            }
            gj1Var.K = z;
            a aVar2 = gj1Var.actionBar;
            if (z) {
                i2 = 2131749122;
            } else {
                i2 = 2131752231;
            }
            aVar2.setTitle(nd6.M0(i2, null));
            View view = gj1Var.fragmentView;
            int i22 = brb.a7;
            view.setTag(Integer.valueOf(i22));
            asb.h(i22, null, gj1Var.fragmentView);
            fh5 fh5Var = new fh5(context, 23);
            gj1Var.I = fh5Var;
            fh5Var.setHeight(46);
            fh5 fh5Var2 = gj1Var.I;
            int i23 = brb.d6;
            asb.h(i23, null, fh5Var2);
            fh5 fh5Var3 = gj1Var.I;
            if (gj1Var.K) {
                i3 = 2131749113;
            } else {
                i3 = 2131752209;
            }
            fh5Var3.setText(nd6.M0(i3, null));
            gj1Var.M.addView(gj1Var.I);
            LinearLayout linearLayout4 = new LinearLayout(context);
            gj1Var.H = linearLayout4;
            linearLayout4.setOrientation(1);
            asb.h(i23, null, gj1Var.H);
            gj1Var.M.addView(gj1Var.H, dve.o(-1, -2));
            w49 w49Var = new w49(context, false);
            gj1Var.S = w49Var;
            hg0 L0 = brb.L0(false);
            int i24 = brb.i6;
            wrb M = asb.M(i24);
            w49Var.setBackground(L0);
            asb.j(w49Var, L0, null, M, null);
            Boolean bool = gj1Var.m0;
            if (bool != null && !bool.booleanValue()) {
                gj1Var.c0 = true;
            }
            boolean z8 = gj1Var.K;
            w49 w49Var2 = gj1Var.S;
            if (z8) {
                i4 = 1;
                w49Var2.b(nd6.M0(2131748360, null), nd6.M0(2131748359, null), false, !gj1Var.c0);
            } else {
                i4 = 1;
                w49Var2.b(nd6.M0(2131752256, null), nd6.M0(2131752253, null), false, !gj1Var.c0);
            }
            gj1Var.S.setOnClickListener(new aj1(gj1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                gj1Var.H.addView(gj1Var.S, dve.o(-1, -2));
            }
            w49 w49Var3 = new w49(context, false);
            gj1Var.T = w49Var3;
            hg0 L02 = brb.L0(false);
            wrb M2 = asb.M(i24);
            w49Var3.setBackground(L02);
            asb.j(w49Var3, L02, null, M2, null);
            if (bool != null && bool.booleanValue()) {
                gj1Var.c0 = false;
            }
            boolean z9 = gj1Var.K;
            w49 w49Var4 = gj1Var.T;
            if (z9) {
                w49Var4.b(nd6.M0(2131748363, null), nd6.M0(2131748362, null), false, gj1Var.c0);
            } else {
                w49Var4.b(nd6.M0(2131752267, null), nd6.M0(2131752266, null), false, gj1Var.c0);
            }
            gj1Var.T.setOnClickListener(new aj1(gj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                gj1Var.H.addView(gj1Var.T, dve.o(-1, -2));
            }
            kfa kfaVar = new kfa(context, (mk9) null);
            gj1Var.e = kfaVar;
            gj1Var.M.addView(kfaVar, dve.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            gj1Var.O = linearLayout5;
            linearLayout5.setOrientation(i4);
            asb.h(i23, null, gj1Var.O);
            gj1Var.M.addView(gj1Var.O, dve.o(-1, -2));
            fh5 fh5Var4 = new fh5(context);
            gj1Var.X = fh5Var4;
            gj1Var.O.addView(fh5Var4);
            LinearLayout linearLayout6 = new LinearLayout(context);
            gj1Var.P = linearLayout6;
            linearLayout6.setOrientation(0);
            gj1Var.O.addView(gj1Var.P, dve.k(21.0f, 7.0f, 21.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            gj1Var.J = editTextBoldCursor4;
            editTextBoldCursor4.setText(ye7.t1(gj1Var.currentAccount).N2 + "/");
            gj1Var.J.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = gj1Var.J;
            int i25 = brb.H6;
            asb.D(editTextBoldCursor5, i25, null);
            EditTextBoldCursor editTextBoldCursor6 = gj1Var.J;
            int i26 = brb.G6;
            asb.X(editTextBoldCursor6, i26, null);
            gj1Var.J.setMaxLines(1);
            gj1Var.J.setLines(1);
            gj1Var.J.setEnabled(false);
            gj1Var.J.setBackgroundDrawable(null);
            gj1Var.J.setPadding(0, 0, 0, 0);
            gj1Var.J.setSingleLine(true);
            gj1Var.J.setInputType(163840);
            gj1Var.J.setImeOptions(6);
            gj1Var.P.addView(gj1Var.J, dve.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            gj1Var.y = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            asb.D(gj1Var.y, i25, null);
            asb.X(gj1Var.y, i26, null);
            gj1Var.y.setMaxLines(1);
            gj1Var.y.setLines(1);
            gj1Var.y.setBackgroundDrawable(null);
            gj1Var.y.setPadding(0, 0, 0, 0);
            gj1Var.y.setSingleLine(true);
            gj1Var.y.setInputType(163872);
            gj1Var.y.setImeOptions(6);
            gj1Var.y.setHint(nd6.M0(2131752199, null));
            asb.v(gj1Var.y, i26, null);
            gj1Var.y.setCursorSize(hm.L(20.0f));
            gj1Var.y.setCursorWidth(1.5f);
            gj1Var.P.addView(gj1Var.y, dve.o(-1, 36));
            gj1Var.y.addTextChangedListener(new b7(gj1Var, (byte) 7));
            LinearLayout linearLayout7 = new LinearLayout(context);
            gj1Var.Q = linearLayout7;
            linearLayout7.setOrientation(1);
            gj1Var.O.addView(gj1Var.Q, dve.o(-1, -2));
            g76 g76Var = new g76(context, gj1Var, null, true, de2.T(gj1Var.getMessagesController().N0(Long.valueOf(j))));
            gj1Var.R = g76Var;
            g76Var.b(true);
            gj1Var.R.d(0, null, false);
            gj1Var.Q.addView(gj1Var.R);
            tf1 tf1Var = new tf1((byte) 1, context, gj1Var);
            gj1Var.W = tf1Var;
            asb.G(tf1Var, brb.J6, null);
            asb.C(gj1Var.W, brb.K6, null);
            gj1Var.W.setTextSize(1, 15.0f);
            tf1 tf1Var2 = gj1Var.W;
            if (nd6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            tf1Var2.setGravity(i5);
            gj1Var.W.setVisibility(8);
            gj1Var.W.setPadding(hm.L(3.0f), 0, hm.L(3.0f), 0);
            LinearLayout linearLayout8 = gj1Var.O;
            tf1 tf1Var3 = gj1Var.W;
            if (nd6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            linearLayout8.addView(tf1Var3, dve.t(-2, -2, i6, 18, 3, 18, 7));
            job jobVar = new job(context);
            gj1Var.U = jobVar;
            int i27 = brb.b7;
            asb.Z(jobVar, context, 2131231234, i27);
            gj1Var.M.addView(gj1Var.U, dve.o(-1, -2));
            tc6 tc6Var = new tc6(context);
            gj1Var.i0 = tc6Var;
            gj1Var.M.addView(tc6Var, dve.o(-1, -2));
            LinearLayout linearLayout9 = new LinearLayout(context);
            gj1Var.N = linearLayout9;
            asb.h(i23, null, linearLayout9);
            gj1Var.N.setOrientation(1);
            gj1Var.M.addView(gj1Var.N, dve.o(-1, -2));
            job jobVar2 = new job(context);
            gj1Var.g0 = jobVar2;
            asb.Z(jobVar2, context, 2131231234, i27);
            gj1Var.M.addView(gj1Var.g0, dve.o(-1, -2));
            gj1Var.n0();
        }
        return gj1Var.fragmentView;
    }

    public final void d0() {
        int w0 = brb.w0(null, brb.O7, false);
        int w02 = brb.w0(null, brb.P7, false);
        int w03 = brb.w0(null, brb.Q7, false);
        int w04 = brb.w0(null, brb.R7, false);
        int w05 = brb.w0(null, brb.S7, false);
        int w06 = brb.w0(null, brb.T7, false);
        int w07 = brb.w0(null, brb.U7, false) + ((w06 + ((w05 + ((w04 + ((w03 + ((w02 + ((w0 + (brb.w0(null, brb.J7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (w07 != this.z0) {
            this.z0 = w07;
            LinearLayout linearLayout = this.N;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.N.getChildAt(i);
                    if (childAt instanceof kb) {
                        kb kbVar = (kb) childAt;
                        kbVar.d.p(kbVar.f);
                        kbVar.a.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == op7.S) {
            ie ieVar = this.w0;
            if (ieVar != null) {
                try {
                    ieVar.dismiss();
                    this.w0 = null;
                } catch (Exception e) {
                    fd4.g(e, true);
                }
            }
            m0(false);
            this.t0 = false;
        } else if (i == op7.R) {
            ie ieVar2 = this.w0;
            if (ieVar2 != null) {
                try {
                    ieVar2.dismiss();
                    this.w0 = null;
                } catch (Exception e2) {
                    fd4.g(e2, true);
                }
            }
            long longValue = ((Long) objArr[0]).longValue();
            Bundle bundle = new Bundle();
            bundle.putInt("step", 1);
            bundle.putLong("chat_id", longValue);
            bundle.putBoolean("canCreatePublic", this.l0);
            Boolean bool = this.m0;
            if (bool != null) {
                bundle.putBoolean("forcePublic", bool.booleanValue());
            }
            if (this.n0 != null || this.o0 != null || this.p0 != null) {
                ye7.t1(this.currentAccount).z(longValue, null, this.n0, this.o0, this.p0, this.r0, this.q0, this.E, this.F, null);
            }
            gj1 gj1Var = new gj1(bundle);
            gj1Var.v0 = this.v0;
            presentFragment(gj1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        up5 up5Var = this.x;
        if (up5Var != null && up5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        up5 up5Var = this.x;
        if ((up5Var == null || dialog != up5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    public final void e0(String str) {
        if (str != null && str.length() > 0) {
            this.W.setVisibility(0);
        } else {
            this.W.setVisibility(8);
        }
        z31 z31Var = this.a0;
        if (z31Var != null) {
            hm.r(z31Var);
            this.a0 = null;
            this.Z = null;
            if (this.Y != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.Y, true);
            }
        }
        this.b0 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        this.W.setText(nd6.M0(2131748627, null));
                        tf1 tf1Var = this.W;
                        int i2 = brb.p7;
                        tf1Var.setTag(Integer.valueOf(i2));
                        asb.X(this.W, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.W.setText(nd6.M0(2131748631, null));
                        tf1 tf1Var2 = this.W;
                        int i3 = brb.p7;
                        tf1Var2.setTag(Integer.valueOf(i3));
                        asb.X(this.W, i3, null);
                        return;
                    }
                }
            } else {
                this.W.setText(nd6.M0(2131748631, null));
                tf1 tf1Var3 = this.W;
                int i4 = brb.p7;
                tf1Var3.setTag(Integer.valueOf(i4));
                asb.X(this.W, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            tf1 tf1Var4 = this.W;
            if (length > 32) {
                tf1Var4.setText(nd6.M0(2131748630, null));
                tf1 tf1Var5 = this.W;
                int i5 = brb.p7;
                tf1Var5.setTag(Integer.valueOf(i5));
                asb.X(this.W, i5, null);
                return;
            }
            tf1Var4.setText(nd6.M0(2131748644, null));
            tf1 tf1Var6 = this.W;
            int i6 = brb.F6;
            tf1Var6.setTag(Integer.valueOf(i6));
            asb.X(this.W, i6, null);
            this.Z = str;
            z31 z31Var2 = new z31(this, str, (byte) 28);
            this.a0 = z31Var2;
            hm.d3(z31Var2, 300L);
            return;
        }
        this.W.setText(nd6.M0(2131748629, null));
        tf1 tf1Var7 = this.W;
        int i7 = brb.p7;
        tf1Var7.setTag(Integer.valueOf(i7));
        asb.X(this.W, i7, null);
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = ye7.t1(this.currentAccount).i1(this.k0);
        this.Y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new fo0(this, str, tL_channels_checkUsername, (byte) 14), 2);
    }

    public final void g0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = ye7.j1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new zi1(this, (byte) 2), 64);
    }

    @Override
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.d.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        qv3 qv3Var = this.d;
        int i = brb.k6;
        arrayList.add(new csb(qv3Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        qv3 qv3Var2 = this.d;
        int i2 = brb.l6;
        arrayList.add(new csb(qv3Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.y, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i));
        arrayList.add(new csb(this.y, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i2));
        arrayList.add(new csb(this.e, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, brb.b7));
        LinearLayout linearLayout = this.Q;
        int i3 = brb.i6;
        arrayList.add(new csb(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(this.i0, 0, new Class[]{tc6.class}, new String[]{"progressBar"}, (Drawable[]) null, (bsb) null, brb.h6));
        arrayList.add(new csb(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i3));
        arrayList.add(new csb(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (bsb) null, i3));
        return arrayList;
    }

    public final void h0(View view) {
        TLRPC.Chat currentChannel = ((kb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = nd6.M0(2131689472, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            ieVar.U = hm.S2(nd6.a0("RevokeLinkAlert", null, 2131745717, ye7.t1(i).N2 + "/" + de2.K(currentChannel, false), currentChannel.title));
        } else {
            ieVar.U = hm.S2(nd6.a0("RevokeLinkAlertChannel", null, 2131745716, ye7.t1(i).N2 + "/" + de2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
        alertDialog$Builder.j(nd6.M0(2131745719, null), new h11(this, currentChannel, (byte) 10));
        showDialog(ieVar);
    }

    public final void i0(ie ieVar) {
        this.t0 = false;
        this.s0 = false;
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        m0(false);
        ieVar.dismiss();
    }

    public final void j0(boolean z, boolean z2) {
        if (this.n == null) {
            return;
        }
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.r.cancel();
            this.r = null;
        }
        if (z2) {
            this.r = new AnimatorSet();
            if (z) {
                this.s.setVisibility(0);
                AnimatorSet animatorSet2 = this.r;
                dj1 dj1Var = this.n;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(dj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.s, property, 1.0f));
            } else {
                if (this.n.getVisibility() != 0) {
                    this.n.setAlpha(0.0f);
                }
                this.n.setVisibility(0);
                AnimatorSet animatorSet3 = this.r;
                dj1 dj1Var2 = this.n;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(dj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.s, property2, 0.0f));
            }
            this.r.setDuration(180L);
            this.r.addListener(new y7((byte) 13, this, z));
            this.r.start();
            return;
        }
        dj1 dj1Var3 = this.n;
        if (z) {
            dj1Var3.setAlpha(1.0f);
            this.n.setVisibility(4);
            this.s.setAlpha(1.0f);
            this.s.setVisibility(0);
            return;
        }
        dj1Var3.setAlpha(1.0f);
        this.n.setVisibility(0);
        this.s.setAlpha(0.0f);
        this.s.setVisibility(4);
    }

    public final void k0() {
        if (this.w0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = nd6.M0(2131744457, null);
        ie ieVar = alertDialog$Builder.a;
        ieVar.S = M0;
        ieVar.U = nd6.M0(2131744458, null);
        alertDialog$Builder.j(nd6.M0(2131742833, null), null);
        alertDialog$Builder.g(nd6.M0(2131744466, null), new yc1(this, (byte) 4));
        this.w0 = alertDialog$Builder.o();
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        j66 j66Var = new j66(2, this.currentAccount, null, getParentActivity(), this);
        j66Var.q2 = true;
        j66Var.C2 = new xi1(this, (byte) 1);
        showDialog(j66Var);
    }

    public final void m0(boolean z) {
        float f;
        if (!z) {
            hm.r(this.x0);
        }
        if (this.b != null) {
            ValueAnimator valueAnimator = this.y0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f2 = this.b.c;
            float f3 = 0.0f;
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
            this.y0 = ofFloat;
            ofFloat.addUpdateListener(new g0(this, (byte) 27));
            ValueAnimator valueAnimator2 = this.y0;
            float f4 = this.b.c;
            if (z) {
                f3 = 1.0f;
            }
            valueAnimator2.setDuration(Math.abs(f4 - f3) * 200.0f);
            this.y0.setInterpolator(r53.f);
            this.y0.start();
        }
    }

    public final void n0() {
        int i;
        String M0;
        int i2;
        int i3;
        int L;
        int i4;
        String M02;
        if (this.e == null) {
            return;
        }
        int i5 = 8;
        String str = null;
        if (!this.c0 && !this.l0) {
            this.U.setText(nd6.M0(2131752482, null));
            job jobVar = this.U;
            int i6 = brb.p7;
            jobVar.setTag(Integer.valueOf(i6));
            asb.X(this.U.getTextView(), i6, null);
            this.O.setVisibility(8);
            this.e.setVisibility(8);
            if (this.f0) {
                this.i0.setVisibility(0);
                this.N.setVisibility(8);
                job jobVar2 = this.U;
                asb.Z(jobVar2, jobVar2.getContext(), 2131231234, brb.b7);
                this.g0.setVisibility(8);
            } else {
                job jobVar3 = this.U;
                asb.Z(jobVar3, jobVar3.getContext(), 2131231233, brb.b7);
                this.i0.setVisibility(8);
                this.N.setVisibility(0);
                this.g0.setVisibility(0);
            }
        } else {
            job jobVar4 = this.U;
            int i7 = brb.B6;
            jobVar4.setTag(Integer.valueOf(i7));
            asb.X(this.U.getTextView(), i7, null);
            this.e.setVisibility(0);
            this.g0.setVisibility(8);
            this.N.setVisibility(8);
            job jobVar5 = this.U;
            asb.Z(jobVar5, jobVar5.getContext(), 2131231234, brb.b7);
            this.O.setVisibility(0);
            this.i0.setVisibility(8);
            boolean z = this.K;
            job jobVar6 = this.U;
            boolean z2 = this.c0;
            if (z) {
                if (z2) {
                    i4 = 2131748361;
                } else {
                    i4 = 2131748358;
                }
                jobVar6.setText(nd6.M0(i4, null));
                fh5 fh5Var = this.X;
                if (this.c0) {
                    M02 = nd6.M0(2131752343, null);
                } else {
                    M02 = nd6.M0(2131752325, null);
                }
                fh5Var.setText(M02);
            } else {
                if (z2) {
                    i = 2131752265;
                } else {
                    i = 2131752200;
                }
                jobVar6.setText(nd6.M0(i, null));
                fh5 fh5Var2 = this.X;
                if (this.c0) {
                    M0 = nd6.M0(2131752343, null);
                } else {
                    M0 = nd6.M0(2131752325, null);
                }
                fh5Var2.setText(M0);
            }
            LinearLayout linearLayout = this.P;
            if (this.c0) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.Q;
            if (this.c0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
            LinearLayout linearLayout3 = this.O;
            if (this.c0) {
                L = 0;
            } else {
                L = hm.L(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, L);
            g76 g76Var = this.R;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            }
            g76Var.setLink(str);
            tf1 tf1Var = this.W;
            if (!this.c0 && tf1Var.length() != 0) {
                i5 = 0;
            }
            tf1Var.setVisibility(i5);
        }
        this.S.a(!this.c0);
        this.T.a(this.c0);
        this.y.clearFocus();
        hm.t1(this.y);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        up5 up5Var = this.x;
        if (up5Var != null) {
            up5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        qv3 qv3Var = this.d;
        if (qv3Var == null || !qv3Var.e) {
            return true;
        }
        if (z) {
            qv3Var.k(true);
            return false;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        op7.f(this.currentAccount).b(this, op7.R);
        op7.f(this.currentAccount).b(this, op7.S);
        if (this.j0 == 1 && !this.d0 && this.e0 == null) {
            ye7 messagesController = getMessagesController();
            long j = this.k0;
            TLRPC.ChatFull O0 = messagesController.O0(j);
            if (O0 != null) {
                this.e0 = O0.exported_invite;
            }
            if (this.e0 == null) {
                this.d0 = true;
                TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
                tL_messages_getExportedChatInvites.peer = getMessagesController().k1(-j);
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().r1(getUserConfig().f());
                tL_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new zi1(this, (byte) 3));
            }
        }
        up5 up5Var = this.x;
        if (up5Var != null) {
            up5Var.a = this;
            up5Var.b = this;
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        op7.f(this.currentAccount).n(this, op7.R);
        op7.f(this.currentAccount).n(this, op7.S);
        up5 up5Var = this.x;
        if (up5Var != null) {
            up5Var.c();
        }
        hm.y2(getParentActivity(), this.classGuid);
        qv3 qv3Var = this.d;
        if (qv3Var != null) {
            qv3Var.o();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        qv3 qv3Var = this.d;
        if (qv3Var != null) {
            qv3Var.r();
        }
        up5 up5Var = this.x;
        if (up5Var != null) {
            up5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        up5 up5Var = this.x;
        if (up5Var != null) {
            up5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        qv3 qv3Var = this.d;
        if (qv3Var != null) {
            qv3Var.s();
        }
        hm.V2(getParentActivity(), this.classGuid);
        up5 up5Var = this.x;
        if (up5Var != null) {
            up5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            fd4.g(e, true);
        }
        try {
            kj2 kj2Var = this.c;
            if (kj2Var != null) {
                kj2Var.b(brb.w0(null, brb.v8, false));
            }
            tc6 tc6Var = this.i0;
            if (tc6Var != null && tc6Var.getChildCount() > 0 && (this.i0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.i0.getChildAt(0)).setProgressColor(brb.w0(null, brb.h6, false));
            }
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.j0 != 1) {
            this.d.requestFocus();
            lv3 lv3Var = this.d.a;
            lv3Var.requestFocus();
            hm.E3(lv3Var);
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.j0 == 0) {
            up5 up5Var = this.x;
            if (up5Var != null) {
                up5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                qv3 qv3Var = this.d;
                if (qv3Var != null) {
                    qv3Var.setText(string);
                } else {
                    this.G = string;
                }
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.j0 == 0) {
            up5 up5Var = this.x;
            if (up5Var != null && (str = up5Var.f) != null) {
                bundle.putString("path", str);
            }
            qv3 qv3Var = this.d;
            if (qv3Var != null) {
                String obj = qv3Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    @Override
    public final boolean w() {
        return false;
    }

    @Override
    public final void T() {
    }
}
