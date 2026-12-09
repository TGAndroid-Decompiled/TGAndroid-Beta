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
public final class rj1 extends e implements zu7, lt5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public String G;
    public LinearLayout H;
    public zk5 I;
    public EditTextBoldCursor J;
    public boolean K;
    public ia9 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public LinearLayout Q;
    public cb6 R;
    public oa9 S;
    public oa9 T;
    public wtb U;
    public TextView V;
    public eg1 W;
    public zk5 X;
    public int Y;
    public String Z;
    public t7 a;
    public i41 a0;
    public n63 b;
    public boolean b0;
    public bk2 c;
    public boolean c0;
    public xw3 d;
    public boolean d0;
    public ska e;
    public TLRPC.TL_chatInviteExported e0;
    public uc0 f;
    public boolean f0;
    public wtb g0;
    public k91 h;
    public final ArrayList h0;
    public pg6 i0;
    public final int j0;
    public final long k0;
    public boolean l0;
    public final Boolean m0;
    public oj1 n;
    public TLRPC.InputFile n0;
    public TLRPC.InputFile o0;
    public TLRPC.VideoSize p0;
    public String q0;
    public AnimatorSet r;
    public double r0;
    public pj1 s;
    public boolean s0;
    public boolean t0;
    public Integer u0;
    public zkc v0;
    public final zc0 w;
    public de w0;
    public final mt5 x;
    public final ij1 x0;
    public EditTextBoldCursor y;
    public ValueAnimator y0;
    public int z0;

    public rj1(Bundle bundle) {
        super(bundle);
        this.h0 = new ArrayList();
        this.l0 = true;
        this.x0 = new ij1(this, (byte) 0);
        int i = bundle.getInt("step", 0);
        this.j0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.m0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.w = new zc0((iwb) null);
            this.x = new mt5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new kj1(this, (byte) 1));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.l0 = z;
            this.c0 = !z;
            if (!z && !this.f0) {
                this.f0 = true;
                n0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new kj1(this, (byte) 0));
            }
        }
        this.k0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final void J(float f) {
        pj1 pj1Var = this.s;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        pj1 pj1Var = this.s;
        if (pj1Var == null) {
            return;
        }
        pj1Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new jj1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(nwb.U7));
        hashSet.add(Integer.valueOf(nwb.T7));
        hashSet.add(Integer.valueOf(nwb.S7));
        hashSet.add(Integer.valueOf(nwb.R7));
        hashSet.add(Integer.valueOf(nwb.Q7));
        hashSet.add(Integer.valueOf(nwb.P7));
        hashSet.add(Integer.valueOf(nwb.O7));
        hashSet.add(Integer.valueOf(nwb.J7));
        hashSet.add(Integer.valueOf(nwb.y6));
        hashSet.add(Integer.valueOf(nwb.z6));
        hashSet.add(Integer.valueOf(nwb.h7));
        hashSet.add(Integer.valueOf(nwb.g7));
        hashSet.add(Integer.valueOf(nwb.L6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
        hashSet.add(Integer.valueOf(nwb.s8));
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
        final rj1 rj1Var = this;
        xw3 xw3Var = rj1Var.d;
        if (xw3Var != null) {
            xw3Var.q();
        }
        rj1Var.actionBar.setBackButtonImage(2131231246);
        rj1Var.actionBar.setAllowOverlayTitle(true);
        rj1Var.actionBar.setActionBarMenuOnItemClick(new t8(rj1Var, (byte) 22));
        s6 x = rj1Var.actionBar.x();
        Drawable e = k10.e(context, 2131231248);
        int i14 = nwb.v8;
        int x0 = nwb.x0(null, i14, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e.setColorFilter(new PorterDuffColorFilter(x0, mode));
        bk2 bk2Var = new bk2(nwb.x0(null, i14, false));
        rj1Var.c = bk2Var;
        n63 n63Var = new n63(e, bk2Var);
        rj1Var.b = n63Var;
        int M = bm.M(56.0f);
        String M0 = kh6.M0(2131751312, null);
        boolean z2 = x.c;
        a aVar = x.b;
        if (z2) {
            i = aVar.r0;
        } else {
            i = aVar.q0;
        }
        t7 c = x.c(1, 0, null, i, n63Var, M, M0, null);
        rj1Var.a = c;
        lxb.x(c, e, i14, null, mode);
        int i15 = rj1Var.j0;
        if (i15 == 0) {
            rj1Var.actionBar.setTitle(kh6.M0(2131748021, null));
            rz0 rz0Var = new rz0(rj1Var, context, (byte) 1);
            rz0Var.setOnTouchListener(new r8((byte) 26));
            rj1Var.fragmentView = rz0Var;
            int i16 = nwb.d6;
            rz0Var.setTag(Integer.valueOf(i16));
            lxb.h(i16, null, rj1Var.fragmentView);
            LinearLayout linearLayout = new LinearLayout(context);
            rj1Var.M = linearLayout;
            linearLayout.setOrientation(1);
            rz0Var.addView(rj1Var.M, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            rj1Var.M.addView(frameLayout, k1f.o(-1, -2));
            uc0 uc0Var = new uc0((byte) 2, context, rj1Var);
            rj1Var.f = uc0Var;
            uc0Var.setRoundRadius(bm.M(32.0f));
            zc0 zc0Var = rj1Var.w;
            zc0Var.j(5L, null, null, null);
            rj1Var.f.setImageDrawable(zc0Var);
            uc0 uc0Var2 = rj1Var.f;
            boolean z3 = kh6.a0;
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
            frameLayout.addView(uc0Var2, k1f.d(64, 64.0f, i17, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            k91 k91Var = new k91(rj1Var, context, paint, (byte) 1);
            rj1Var.h = k91Var;
            k91Var.setContentDescription(kh6.M0(2131752170, null));
            k91 k91Var2 = rj1Var.h;
            boolean z4 = kh6.a0;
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
            frameLayout.addView(k91Var2, k1f.d(64, 64.0f, i18, f3, 12.0f, f4, 12.0f));
            rj1Var.h.setOnClickListener(new lj1(rj1Var, (byte) 1));
            rj1Var.L = new ia9(2131623959, bm.M(60.0f), bm.M(60.0f), false, null);
            oj1 oj1Var = new oj1((byte) 0, context, rj1Var);
            rj1Var.n = oj1Var;
            oj1Var.setScaleType(ImageView.ScaleType.CENTER);
            rj1Var.n.setAnimation(rj1Var.L);
            rj1Var.n.setEnabled(false);
            rj1Var.n.setClickable(false);
            rj1Var.n.setPadding(bm.M(0.0f), 0, 0, bm.M(1.0f));
            oj1 oj1Var2 = rj1Var.n;
            boolean z5 = kh6.a0;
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
            frameLayout.addView(oj1Var2, k1f.d(64, 64.0f, i19, f5, 12.0f, f6, 12.0f));
            pj1 pj1Var = new pj1(rj1Var, context, (byte) 0);
            rj1Var.s = pj1Var;
            pj1Var.setSize(bm.M(30.0f));
            rj1Var.s.setProgressColor(-1);
            rj1Var.s.setNoProgress(false);
            pj1 pj1Var2 = rj1Var.s;
            boolean z6 = kh6.a0;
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
            frameLayout.addView(pj1Var2, k1f.d(64, 64.0f, i20, f7, 12.0f, f8, 12.0f));
            rj1Var.j0(false, false);
            xw3 xw3Var2 = new xw3(context, rz0Var, rj1Var, 0, false, null);
            rj1Var = rj1Var;
            rj1Var.d = xw3Var2;
            xw3Var2.setHint(kh6.M0(2131751082, null));
            String str = rj1Var.G;
            if (str != null) {
                rj1Var.d.setText(str);
                rj1Var.G = null;
            }
            rj1Var.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            rj1Var.d.getEditText().setSingleLine(true);
            rj1Var.d.getEditText().setImeOptions(5);
            rj1Var.d.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(rj1Var) {
                public final rj1 b;

                {
                    this.b = rj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i21, KeyEvent keyEvent) {
                    t7 t7Var;
                    byte b = r2;
                    rj1 rj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i21 != 5 || TextUtils.isEmpty(rj1Var2.d.getEditText().getText())) {
                                return false;
                            }
                            rj1Var2.y.requestFocus();
                            return true;
                        default:
                            if (i21 != 6 || (t7Var = rj1Var2.a) == null) {
                                return false;
                            }
                            t7Var.performClick();
                            return true;
                    }
                }
            });
            xw3 xw3Var3 = rj1Var.d;
            boolean z7 = kh6.a0;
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
            frameLayout.addView(xw3Var3, k1f.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            rj1Var.y = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 18.0f);
            lxb.D(rj1Var.y, nwb.H6, null);
            EditTextBoldCursor editTextBoldCursor2 = rj1Var.y;
            int i21 = nwb.G6;
            lxb.X(editTextBoldCursor2, i21, null);
            rj1Var.y.setBackgroundDrawable(null);
            lxb.F(rj1Var.y, nwb.k6, nwb.l6, nwb.p7, rj1Var.getResourceProvider());
            rj1Var.y.setPadding(0, 0, 0, bm.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = rj1Var.y;
            if (kh6.a0) {
                i11 = 5;
            } else {
                i11 = 3;
            }
            editTextBoldCursor3.setGravity(i11);
            rj1Var.y.setInputType(180225);
            rj1Var.y.setImeOptions(6);
            rj1Var.y.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            rj1Var.y.setHint(kh6.M0(2131751417, null));
            lxb.v(rj1Var.y, i21, null);
            rj1Var.y.setCursorSize(bm.M(20.0f));
            rj1Var.y.setCursorWidth(1.5f);
            rj1Var.M.addView(rj1Var.y, k1f.k(24.0f, 18.0f, 24.0f, 0.0f, -1, -2));
            rj1Var.y.setOnEditorActionListener(new TextView.OnEditorActionListener(rj1Var) {
                public final rj1 b;

                {
                    this.b = rj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i212, KeyEvent keyEvent) {
                    t7 t7Var;
                    byte b = r2;
                    rj1 rj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i212 != 5 || TextUtils.isEmpty(rj1Var2.d.getEditText().getText())) {
                                return false;
                            }
                            rj1Var2.y.requestFocus();
                            return true;
                        default:
                            if (i212 != 6 || (t7Var = rj1Var2.a) == null) {
                                return false;
                            }
                            t7Var.performClick();
                            return true;
                    }
                }
            });
            rj1Var.y.addTextChangedListener(new qj1((byte) 0));
            TextView textView = new TextView(context);
            rj1Var.V = textView;
            textView.setTextSize(1, 15.0f);
            lxb.X(rj1Var.V, nwb.F6, null);
            TextView textView2 = rj1Var.V;
            if (kh6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            textView2.setGravity(i12);
            rj1Var.V.setText(kh6.M0(2131751420, null));
            LinearLayout linearLayout2 = rj1Var.M;
            TextView textView3 = rj1Var.V;
            if (kh6.a0) {
                i13 = 5;
            } else {
                i13 = 3;
            }
            linearLayout2.addView(textView3, k1f.t(-2, -2, i13, 24, 10, 24, 20));
        } else if (i15 == 1) {
            ScrollView scrollView = new ScrollView(context);
            rj1Var.fragmentView = scrollView;
            scrollView.setFillViewport(true);
            LinearLayout linearLayout3 = new LinearLayout(context);
            rj1Var.M = linearLayout3;
            linearLayout3.setOrientation(1);
            scrollView.addView(rj1Var.M, new FrameLayout.LayoutParams(-1, -2));
            xi7 messagesController = rj1Var.getMessagesController();
            long j = rj1Var.k0;
            TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
            if (M02 != null && (!we2.T(M02) || we2.n0(M02))) {
                z = true;
            } else {
                z = false;
            }
            rj1Var.K = z;
            a aVar2 = rj1Var.actionBar;
            if (z) {
                i2 = 2131749138;
            } else {
                i2 = 2131752256;
            }
            aVar2.setTitle(kh6.M0(i2, null));
            View view = rj1Var.fragmentView;
            int i22 = nwb.a7;
            view.setTag(Integer.valueOf(i22));
            lxb.h(i22, null, rj1Var.fragmentView);
            zk5 zk5Var = new zk5(context, 23);
            rj1Var.I = zk5Var;
            zk5Var.setHeight(46);
            zk5 zk5Var2 = rj1Var.I;
            int i23 = nwb.d6;
            lxb.h(i23, null, zk5Var2);
            zk5 zk5Var3 = rj1Var.I;
            if (rj1Var.K) {
                i3 = 2131749129;
            } else {
                i3 = 2131752234;
            }
            zk5Var3.setText(kh6.M0(i3, null));
            rj1Var.M.addView(rj1Var.I);
            LinearLayout linearLayout4 = new LinearLayout(context);
            rj1Var.H = linearLayout4;
            linearLayout4.setOrientation(1);
            lxb.h(i23, null, rj1Var.H);
            rj1Var.M.addView(rj1Var.H, k1f.o(-1, -2));
            oa9 oa9Var = new oa9(context, false);
            rj1Var.S = oa9Var;
            pg0 M03 = nwb.M0(false);
            int i24 = nwb.i6;
            hxb M2 = lxb.M(i24);
            oa9Var.setBackground(M03);
            lxb.j(oa9Var, M03, null, M2, null);
            Boolean bool = rj1Var.m0;
            if (bool != null && !bool.booleanValue()) {
                rj1Var.c0 = true;
            }
            boolean z8 = rj1Var.K;
            oa9 oa9Var2 = rj1Var.S;
            if (z8) {
                i4 = 1;
                oa9Var2.b(kh6.M0(2131748373, null), kh6.M0(2131748372, null), false, !rj1Var.c0);
            } else {
                i4 = 1;
                oa9Var2.b(kh6.M0(2131752281, null), kh6.M0(2131752278, null), false, !rj1Var.c0);
            }
            rj1Var.S.setOnClickListener(new lj1(rj1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                rj1Var.H.addView(rj1Var.S, k1f.o(-1, -2));
            }
            oa9 oa9Var3 = new oa9(context, false);
            rj1Var.T = oa9Var3;
            pg0 M04 = nwb.M0(false);
            hxb M3 = lxb.M(i24);
            oa9Var3.setBackground(M04);
            lxb.j(oa9Var3, M04, null, M3, null);
            if (bool != null && bool.booleanValue()) {
                rj1Var.c0 = false;
            }
            boolean z9 = rj1Var.K;
            oa9 oa9Var4 = rj1Var.T;
            if (z9) {
                oa9Var4.b(kh6.M0(2131748376, null), kh6.M0(2131748375, null), false, rj1Var.c0);
            } else {
                oa9Var4.b(kh6.M0(2131752292, null), kh6.M0(2131752291, null), false, rj1Var.c0);
            }
            rj1Var.T.setOnClickListener(new lj1(rj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                rj1Var.H.addView(rj1Var.T, k1f.o(-1, -2));
            }
            ska skaVar = new ska(context, (op9) null);
            rj1Var.e = skaVar;
            rj1Var.M.addView(skaVar, k1f.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            rj1Var.O = linearLayout5;
            linearLayout5.setOrientation(i4);
            lxb.h(i23, null, rj1Var.O);
            rj1Var.M.addView(rj1Var.O, k1f.o(-1, -2));
            zk5 zk5Var4 = new zk5(context);
            rj1Var.X = zk5Var4;
            rj1Var.O.addView(zk5Var4);
            LinearLayout linearLayout6 = new LinearLayout(context);
            rj1Var.P = linearLayout6;
            linearLayout6.setOrientation(0);
            rj1Var.O.addView(rj1Var.P, k1f.k(21.0f, 7.0f, 21.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            rj1Var.J = editTextBoldCursor4;
            editTextBoldCursor4.setText(xi7.s1(rj1Var.currentAccount).P2 + "/");
            rj1Var.J.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = rj1Var.J;
            int i25 = nwb.H6;
            lxb.D(editTextBoldCursor5, i25, null);
            EditTextBoldCursor editTextBoldCursor6 = rj1Var.J;
            int i26 = nwb.G6;
            lxb.X(editTextBoldCursor6, i26, null);
            rj1Var.J.setMaxLines(1);
            rj1Var.J.setLines(1);
            rj1Var.J.setEnabled(false);
            rj1Var.J.setBackgroundDrawable(null);
            rj1Var.J.setPadding(0, 0, 0, 0);
            rj1Var.J.setSingleLine(true);
            rj1Var.J.setInputType(163840);
            rj1Var.J.setImeOptions(6);
            rj1Var.P.addView(rj1Var.J, k1f.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            rj1Var.y = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            lxb.D(rj1Var.y, i25, null);
            lxb.X(rj1Var.y, i26, null);
            rj1Var.y.setMaxLines(1);
            rj1Var.y.setLines(1);
            rj1Var.y.setBackgroundDrawable(null);
            rj1Var.y.setPadding(0, 0, 0, 0);
            rj1Var.y.setSingleLine(true);
            rj1Var.y.setInputType(163872);
            rj1Var.y.setImeOptions(6);
            rj1Var.y.setHint(kh6.M0(2131752224, null));
            lxb.v(rj1Var.y, i26, null);
            rj1Var.y.setCursorSize(bm.M(20.0f));
            rj1Var.y.setCursorWidth(1.5f);
            rj1Var.P.addView(rj1Var.y, k1f.o(-1, 36));
            rj1Var.y.addTextChangedListener(new d7(rj1Var, (byte) 6));
            LinearLayout linearLayout7 = new LinearLayout(context);
            rj1Var.Q = linearLayout7;
            linearLayout7.setOrientation(1);
            rj1Var.O.addView(rj1Var.Q, k1f.o(-1, -2));
            cb6 cb6Var = new cb6(context, rj1Var, null, true, we2.T(rj1Var.getMessagesController().M0(Long.valueOf(j))));
            rj1Var.R = cb6Var;
            cb6Var.b(true);
            rj1Var.R.d(0, null, false);
            rj1Var.Q.addView(rj1Var.R);
            eg1 eg1Var = new eg1((byte) 1, context, rj1Var);
            rj1Var.W = eg1Var;
            lxb.G(eg1Var, nwb.J6, null);
            lxb.C(rj1Var.W, nwb.K6, null);
            rj1Var.W.setTextSize(1, 15.0f);
            eg1 eg1Var2 = rj1Var.W;
            if (kh6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            eg1Var2.setGravity(i5);
            rj1Var.W.setVisibility(8);
            rj1Var.W.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
            LinearLayout linearLayout8 = rj1Var.O;
            eg1 eg1Var3 = rj1Var.W;
            if (kh6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            linearLayout8.addView(eg1Var3, k1f.t(-2, -2, i6, 18, 3, 18, 7));
            wtb wtbVar = new wtb(context);
            rj1Var.U = wtbVar;
            int i27 = nwb.b7;
            lxb.Z(wtbVar, context, 2131231236, i27);
            rj1Var.M.addView(rj1Var.U, k1f.o(-1, -2));
            pg6 pg6Var = new pg6(context);
            rj1Var.i0 = pg6Var;
            rj1Var.M.addView(pg6Var, k1f.o(-1, -2));
            LinearLayout linearLayout9 = new LinearLayout(context);
            rj1Var.N = linearLayout9;
            lxb.h(i23, null, linearLayout9);
            rj1Var.N.setOrientation(1);
            rj1Var.M.addView(rj1Var.N, k1f.o(-1, -2));
            wtb wtbVar2 = new wtb(context);
            rj1Var.g0 = wtbVar2;
            lxb.Z(wtbVar2, context, 2131231236, i27);
            rj1Var.M.addView(rj1Var.g0, k1f.o(-1, -2));
            rj1Var.n0();
        }
        return rj1Var.fragmentView;
    }

    public final void d0() {
        int x0 = nwb.x0(null, nwb.O7, false);
        int x02 = nwb.x0(null, nwb.P7, false);
        int x03 = nwb.x0(null, nwb.Q7, false);
        int x04 = nwb.x0(null, nwb.R7, false);
        int x05 = nwb.x0(null, nwb.S7, false);
        int x06 = nwb.x0(null, nwb.T7, false);
        int x07 = nwb.x0(null, nwb.U7, false) + ((x06 + ((x05 + ((x04 + ((x03 + ((x02 + ((x0 + (nwb.x0(null, nwb.J7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (x07 != this.z0) {
            this.z0 = x07;
            LinearLayout linearLayout = this.N;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.N.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.p(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.U) {
            de deVar = this.w0;
            if (deVar != null) {
                try {
                    deVar.dismiss();
                    this.w0 = null;
                } catch (Exception e) {
                    mf4.g(e, true);
                }
            }
            m0(false);
            this.t0 = false;
        } else if (i == dv7.T) {
            de deVar2 = this.w0;
            if (deVar2 != null) {
                try {
                    deVar2.dismiss();
                    this.w0 = null;
                } catch (Exception e2) {
                    mf4.g(e2, true);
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
                xi7.s1(this.currentAccount).z(longValue, null, this.n0, this.o0, this.p0, this.r0, this.q0, this.E, this.F, null);
            }
            rj1 rj1Var = new rj1(bundle);
            rj1Var.v0 = this.v0;
            presentFragment(rj1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        mt5 mt5Var = this.x;
        if (mt5Var != null && mt5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        mt5 mt5Var = this.x;
        if ((mt5Var == null || dialog != mt5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void e0(String str) {
        if (str != null && str.length() > 0) {
            this.W.setVisibility(0);
        } else {
            this.W.setVisibility(8);
        }
        i41 i41Var = this.a0;
        if (i41Var != null) {
            bm.r(i41Var);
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
                        this.W.setText(kh6.M0(2131748640, null));
                        eg1 eg1Var = this.W;
                        int i2 = nwb.p7;
                        eg1Var.setTag(Integer.valueOf(i2));
                        lxb.X(this.W, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.W.setText(kh6.M0(2131748644, null));
                        eg1 eg1Var2 = this.W;
                        int i3 = nwb.p7;
                        eg1Var2.setTag(Integer.valueOf(i3));
                        lxb.X(this.W, i3, null);
                        return;
                    }
                }
            } else {
                this.W.setText(kh6.M0(2131748644, null));
                eg1 eg1Var3 = this.W;
                int i4 = nwb.p7;
                eg1Var3.setTag(Integer.valueOf(i4));
                lxb.X(this.W, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            eg1 eg1Var4 = this.W;
            if (length > 32) {
                eg1Var4.setText(kh6.M0(2131748643, null));
                eg1 eg1Var5 = this.W;
                int i5 = nwb.p7;
                eg1Var5.setTag(Integer.valueOf(i5));
                lxb.X(this.W, i5, null);
                return;
            }
            eg1Var4.setText(kh6.M0(2131748657, null));
            eg1 eg1Var6 = this.W;
            int i6 = nwb.F6;
            eg1Var6.setTag(Integer.valueOf(i6));
            lxb.X(this.W, i6, null);
            this.Z = str;
            i41 i41Var2 = new i41(this, str, (byte) 28);
            this.a0 = i41Var2;
            bm.g3(i41Var2, 300L);
            return;
        }
        this.W.setText(kh6.M0(2131748642, null));
        eg1 eg1Var7 = this.W;
        int i7 = nwb.p7;
        eg1Var7.setTag(Integer.valueOf(i7));
        lxb.X(this.W, i7, null);
    }

    public final void f0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = xi7.s1(this.currentAccount).h1(this.k0);
        this.Y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new no0(this, str, tL_channels_checkUsername, (byte) 14), 2);
    }

    public final void g0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = xi7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new kj1(this, (byte) 2), 64);
    }

    @Override
    public final el8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.d.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        xw3 xw3Var = this.d;
        int i = nwb.k6;
        arrayList.add(new nxb(xw3Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        xw3 xw3Var2 = this.d;
        int i2 = nwb.l6;
        arrayList.add(new nxb(xw3Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.y, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i));
        arrayList.add(new nxb(this.y, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i2));
        arrayList.add(new nxb(this.e, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, nwb.b7));
        LinearLayout linearLayout = this.Q;
        int i3 = nwb.i6;
        arrayList.add(new nxb(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.i0, 0, new Class[]{pg6.class}, new String[]{"progressBar"}, (Drawable[]) null, (mxb) null, nwb.h6));
        arrayList.add(new nxb(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        arrayList.add(new nxb(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (mxb) null, i3));
        return arrayList;
    }

    public final void h0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            deVar.U = bm.V2(kh6.a0("RevokeLinkAlert", null, 2131745685, xi7.s1(i).P2 + "/" + we2.K(currentChannel, false), currentChannel.title));
        } else {
            deVar.U = bm.V2(kh6.a0("RevokeLinkAlertChannel", null, 2131745684, xi7.s1(i).P2 + "/" + we2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(kh6.M0(2131752563, null), null);
        alertDialog$Builder.j(kh6.M0(2131745687, null), new q11(this, currentChannel, (byte) 10));
        showDialog(deVar);
    }

    public final void i0(de deVar) {
        this.t0 = false;
        this.s0 = false;
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        m0(false);
        deVar.dismiss();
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
                oj1 oj1Var = this.n;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(oj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.s, property, 1.0f));
            } else {
                if (this.n.getVisibility() != 0) {
                    this.n.setAlpha(0.0f);
                }
                this.n.setVisibility(0);
                AnimatorSet animatorSet3 = this.r;
                oj1 oj1Var2 = this.n;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(oj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.s, property2, 0.0f));
            }
            this.r.setDuration(180L);
            this.r.addListener(new a8((byte) 13, this, z));
            this.r.start();
            return;
        }
        oj1 oj1Var3 = this.n;
        if (z) {
            oj1Var3.setAlpha(1.0f);
            this.n.setVisibility(4);
            this.s.setAlpha(1.0f);
            this.s.setVisibility(0);
            return;
        }
        oj1Var3.setAlpha(1.0f);
        this.n.setVisibility(0);
        this.s.setAlpha(0.0f);
        this.s.setVisibility(4);
    }

    public final void k0() {
        if (this.w0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = kh6.M0(2131744422, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = kh6.M0(2131744423, null);
        alertDialog$Builder.j(kh6.M0(2131742798, null), null);
        alertDialog$Builder.g(kh6.M0(2131744431, null), new cf1(this, (byte) 2));
        this.w0 = alertDialog$Builder.o();
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        fa6 fa6Var = new fa6(2, this.currentAccount, null, getParentActivity(), this);
        fa6Var.m2 = true;
        fa6Var.y2 = new ij1(this, (byte) 1);
        showDialog(fa6Var);
    }

    public final void m0(boolean z) {
        float f;
        if (!z) {
            bm.r(this.x0);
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
            ofFloat.addUpdateListener(new g0(this, (byte) 28));
            ValueAnimator valueAnimator2 = this.y0;
            float f4 = this.b.c;
            if (z) {
                f3 = 1.0f;
            }
            valueAnimator2.setDuration(Math.abs(f4 - f3) * 200.0f);
            this.y0.setInterpolator(t63.f);
            this.y0.start();
        }
    }

    public final void n0() {
        int i;
        String M0;
        int i2;
        int i3;
        int M;
        int i4;
        String M02;
        if (this.e == null) {
            return;
        }
        int i5 = 8;
        String str = null;
        if (!this.c0 && !this.l0) {
            this.U.setText(kh6.M0(2131752507, null));
            wtb wtbVar = this.U;
            int i6 = nwb.p7;
            wtbVar.setTag(Integer.valueOf(i6));
            lxb.X(this.U.getTextView(), i6, null);
            this.O.setVisibility(8);
            this.e.setVisibility(8);
            if (this.f0) {
                this.i0.setVisibility(0);
                this.N.setVisibility(8);
                wtb wtbVar2 = this.U;
                lxb.Z(wtbVar2, wtbVar2.getContext(), 2131231236, nwb.b7);
                this.g0.setVisibility(8);
            } else {
                wtb wtbVar3 = this.U;
                lxb.Z(wtbVar3, wtbVar3.getContext(), 2131231235, nwb.b7);
                this.i0.setVisibility(8);
                this.N.setVisibility(0);
                this.g0.setVisibility(0);
            }
        } else {
            wtb wtbVar4 = this.U;
            int i7 = nwb.B6;
            wtbVar4.setTag(Integer.valueOf(i7));
            lxb.X(this.U.getTextView(), i7, null);
            this.e.setVisibility(0);
            this.g0.setVisibility(8);
            this.N.setVisibility(8);
            wtb wtbVar5 = this.U;
            lxb.Z(wtbVar5, wtbVar5.getContext(), 2131231236, nwb.b7);
            this.O.setVisibility(0);
            this.i0.setVisibility(8);
            boolean z = this.K;
            wtb wtbVar6 = this.U;
            boolean z2 = this.c0;
            if (z) {
                if (z2) {
                    i4 = 2131748374;
                } else {
                    i4 = 2131748371;
                }
                wtbVar6.setText(kh6.M0(i4, null));
                zk5 zk5Var = this.X;
                if (this.c0) {
                    M02 = kh6.M0(2131752368, null);
                } else {
                    M02 = kh6.M0(2131752350, null);
                }
                zk5Var.setText(M02);
            } else {
                if (z2) {
                    i = 2131752290;
                } else {
                    i = 2131752225;
                }
                wtbVar6.setText(kh6.M0(i, null));
                zk5 zk5Var2 = this.X;
                if (this.c0) {
                    M0 = kh6.M0(2131752368, null);
                } else {
                    M0 = kh6.M0(2131752350, null);
                }
                zk5Var2.setText(M0);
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
                M = 0;
            } else {
                M = bm.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            cb6 cb6Var = this.R;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            }
            cb6Var.setLink(str);
            eg1 eg1Var = this.W;
            if (!this.c0 && eg1Var.length() != 0) {
                i5 = 0;
            }
            eg1Var.setVisibility(i5);
        }
        this.S.a(!this.c0);
        this.T.a(this.c0);
        this.y.clearFocus();
        bm.w1(this.y);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        xw3 xw3Var = this.d;
        if (xw3Var == null || !xw3Var.e) {
            return true;
        }
        if (z) {
            xw3Var.m(true);
            return false;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        dv7.f(this.currentAccount).b(this, dv7.T);
        dv7.f(this.currentAccount).b(this, dv7.U);
        if (this.j0 == 1 && !this.d0 && this.e0 == null) {
            xi7 messagesController = getMessagesController();
            long j = this.k0;
            TLRPC.ChatFull N0 = messagesController.N0(j);
            if (N0 != null) {
                this.e0 = N0.exported_invite;
            }
            if (this.e0 == null) {
                this.d0 = true;
                TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
                tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-j);
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
                tL_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new kj1(this, (byte) 3));
            }
        }
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.a = this;
            mt5Var.b = this;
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
        dv7.f(this.currentAccount).n(this, dv7.T);
        dv7.f(this.currentAccount).n(this, dv7.U);
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.c();
        }
        bm.B2(getParentActivity(), this.classGuid);
        xw3 xw3Var = this.d;
        if (xw3Var != null) {
            xw3Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        xw3 xw3Var = this.d;
        if (xw3Var != null) {
            xw3Var.u();
        }
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        xw3 xw3Var = this.d;
        if (xw3Var != null) {
            xw3Var.v();
        }
        bm.Y2(getParentActivity(), this.classGuid);
        mt5 mt5Var = this.x;
        if (mt5Var != null) {
            mt5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            mf4.g(e, true);
        }
        try {
            bk2 bk2Var = this.c;
            if (bk2Var != null) {
                bk2Var.b(nwb.x0(null, nwb.v8, false));
            }
            pg6 pg6Var = this.i0;
            if (pg6Var != null && pg6Var.getChildCount() > 0 && (this.i0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.i0.getChildAt(0)).setProgressColor(nwb.x0(null, nwb.h6, false));
            }
        } catch (Exception e2) {
            mf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.j0 != 1) {
            this.d.requestFocus();
            xw3 xw3Var = this.d;
            rw3 rw3Var = xw3Var.a;
            rw3Var.requestFocus();
            ww3 ww3Var = xw3Var.Q;
            if (ww3Var != null) {
                ((f32) ((oo6) ww3Var).a).w(rw3Var);
            } else {
                bm.H3(rw3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.j0 == 0) {
            mt5 mt5Var = this.x;
            if (mt5Var != null) {
                mt5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                xw3 xw3Var = this.d;
                if (xw3Var != null) {
                    xw3Var.setText(string);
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
            mt5 mt5Var = this.x;
            if (mt5Var != null && (str = mt5Var.f) != null) {
                bundle.putString("path", str);
            }
            xw3 xw3Var = this.d;
            if (xw3Var != null) {
                String obj = xw3Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void U() {
    }
}
