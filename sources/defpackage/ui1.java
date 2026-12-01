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
public final class ui1 extends e implements kr7, xq5 {
    public TLRPC.FileLocation E;
    public TLRPC.FileLocation F;
    public String G;
    public LinearLayout H;
    public li5 I;
    public EditTextBoldCursor J;
    public boolean K;
    public t69 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public LinearLayout Q;
    public l86 R;
    public z69 S;
    public z69 T;
    public nqb U;
    public TextView V;
    public hf1 W;
    public li5 X;
    public int Y;
    public String Z;
    public r7 a;
    public l31 a0;
    public k53 b;
    public boolean b0;
    public fj2 c;
    public boolean c0;
    public tv3 d;
    public boolean d0;
    public pha e;
    public TLRPC.TL_chatInviteExported e0;
    public wb0 f;
    public boolean f0;
    public nqb g0;
    public m81 h;
    public final ArrayList h0;
    public zd6 i0;
    public final int j0;
    public final long k0;
    public boolean l0;
    public final Boolean m0;
    public ri1 n;
    public TLRPC.InputFile n0;
    public TLRPC.InputFile o0;
    public TLRPC.VideoSize p0;
    public String q0;
    public AnimatorSet r;
    public double r0;
    public si1 s;
    public boolean s0;
    public boolean t0;
    public Integer u0;
    public ohc v0;
    public final bc0 w;
    public hd w0;
    public final yq5 x;
    public final li1 x0;
    public EditTextBoldCursor y;
    public ValueAnimator y0;
    public int z0;

    public ui1(Bundle bundle) {
        super(bundle);
        this.h0 = new ArrayList();
        this.l0 = true;
        this.x0 = new li1(this, (byte) 0);
        int i = bundle.getInt("step", 0);
        this.j0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.m0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.w = new bc0((atb) null);
            this.x = new yq5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new ni1(this, (byte) 1));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.l0 = z;
            this.c0 = !z;
            if (!z && !this.f0) {
                this.f0 = true;
                n0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new ni1(this, (byte) 0));
            }
        }
        this.k0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final void I(float f) {
        si1 si1Var = this.s;
        if (si1Var == null) {
            return;
        }
        si1Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        si1 si1Var = this.s;
        if (si1Var == null) {
            return;
        }
        si1Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(etb.U7));
        hashSet.add(Integer.valueOf(etb.T7));
        hashSet.add(Integer.valueOf(etb.S7));
        hashSet.add(Integer.valueOf(etb.R7));
        hashSet.add(Integer.valueOf(etb.Q7));
        hashSet.add(Integer.valueOf(etb.P7));
        hashSet.add(Integer.valueOf(etb.O7));
        hashSet.add(Integer.valueOf(etb.J7));
        hashSet.add(Integer.valueOf(etb.y6));
        hashSet.add(Integer.valueOf(etb.z6));
        hashSet.add(Integer.valueOf(etb.h7));
        hashSet.add(Integer.valueOf(etb.g7));
        hashSet.add(Integer.valueOf(etb.L6));
        hashSet.add(Integer.valueOf(etb.t8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.s8));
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
        final ui1 ui1Var = this;
        tv3 tv3Var = ui1Var.d;
        if (tv3Var != null) {
            tv3Var.q();
        }
        ui1Var.actionBar.setBackButtonImage(2131231246);
        ui1Var.actionBar.setAllowOverlayTitle(true);
        ui1Var.actionBar.setActionBarMenuOnItemClick(new r8(ui1Var, (byte) 22));
        r6 x = ui1Var.actionBar.x();
        Drawable e = m00.e(context, 2131231248);
        int i14 = etb.v8;
        int w0 = etb.w0(null, i14, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        e.setColorFilter(new PorterDuffColorFilter(w0, mode));
        fj2 fj2Var = new fj2(etb.w0(null, i14, false));
        ui1Var.c = fj2Var;
        k53 k53Var = new k53(e, fj2Var);
        ui1Var.b = k53Var;
        int M = gl.M(56.0f);
        String M0 = ue6.M0(2131751311, null);
        boolean z2 = x.c;
        a aVar = x.b;
        if (z2) {
            i = aVar.r0;
        } else {
            i = aVar.q0;
        }
        r7 c = x.c(1, 0, null, i, k53Var, M, M0, null);
        ui1Var.a = c;
        cub.x(c, e, i14, null, mode);
        int i15 = ui1Var.j0;
        if (i15 == 0) {
            ui1Var.actionBar.setTitle(ue6.M0(2131748032, null));
            uy0 uy0Var = new uy0(ui1Var, context, (byte) 1);
            uy0Var.setOnTouchListener(new p8((byte) 26));
            ui1Var.fragmentView = uy0Var;
            int i16 = etb.d6;
            uy0Var.setTag(Integer.valueOf(i16));
            cub.h(i16, null, ui1Var.fragmentView);
            LinearLayout linearLayout = new LinearLayout(context);
            ui1Var.M = linearLayout;
            linearLayout.setOrientation(1);
            uy0Var.addView(ui1Var.M, new FrameLayout.LayoutParams(-1, -2));
            FrameLayout frameLayout = new FrameLayout(context);
            ui1Var.M.addView(frameLayout, vxe.o(-1, -2));
            wb0 wb0Var = new wb0((byte) 2, context, ui1Var);
            ui1Var.f = wb0Var;
            wb0Var.setRoundRadius(gl.M(32.0f));
            bc0 bc0Var = ui1Var.w;
            bc0Var.j(5L, null, null, null);
            ui1Var.f.setImageDrawable(bc0Var);
            wb0 wb0Var2 = ui1Var.f;
            boolean z3 = ue6.a0;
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
            frameLayout.addView(wb0Var2, vxe.d(64, 64.0f, i17, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            m81 m81Var = new m81(ui1Var, context, paint, (byte) 1);
            ui1Var.h = m81Var;
            m81Var.setContentDescription(ue6.M0(2131752169, null));
            m81 m81Var2 = ui1Var.h;
            boolean z4 = ue6.a0;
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
            frameLayout.addView(m81Var2, vxe.d(64, 64.0f, i18, f3, 12.0f, f4, 12.0f));
            ui1Var.h.setOnClickListener(new oi1(ui1Var, (byte) 1));
            ui1Var.L = new t69(2131623959, gl.M(60.0f), gl.M(60.0f), false, null);
            ri1 ri1Var = new ri1((byte) 0, context, ui1Var);
            ui1Var.n = ri1Var;
            ri1Var.setScaleType(ImageView.ScaleType.CENTER);
            ui1Var.n.setAnimation(ui1Var.L);
            ui1Var.n.setEnabled(false);
            ui1Var.n.setClickable(false);
            ui1Var.n.setPadding(gl.M(0.0f), 0, 0, gl.M(1.0f));
            ri1 ri1Var2 = ui1Var.n;
            boolean z5 = ue6.a0;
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
            frameLayout.addView(ri1Var2, vxe.d(64, 64.0f, i19, f5, 12.0f, f6, 12.0f));
            si1 si1Var = new si1(ui1Var, context, (byte) 0);
            ui1Var.s = si1Var;
            si1Var.setSize(gl.M(30.0f));
            ui1Var.s.setProgressColor(-1);
            ui1Var.s.setNoProgress(false);
            si1 si1Var2 = ui1Var.s;
            boolean z6 = ue6.a0;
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
            frameLayout.addView(si1Var2, vxe.d(64, 64.0f, i20, f7, 12.0f, f8, 12.0f));
            ui1Var.j0(false, false);
            tv3 tv3Var2 = new tv3(context, uy0Var, ui1Var, 0, false, null);
            ui1Var = ui1Var;
            ui1Var.d = tv3Var2;
            tv3Var2.setHint(ue6.M0(2131751081, null));
            String str = ui1Var.G;
            if (str != null) {
                ui1Var.d.setText(str);
                ui1Var.G = null;
            }
            ui1Var.d.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            ui1Var.d.getEditText().setSingleLine(true);
            ui1Var.d.getEditText().setImeOptions(5);
            ui1Var.d.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(ui1Var) {
                public final ui1 b;

                {
                    this.b = ui1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i21, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b = r2;
                    ui1 ui1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i21 != 5 || TextUtils.isEmpty(ui1Var2.d.getEditText().getText())) {
                                return false;
                            }
                            ui1Var2.y.requestFocus();
                            return true;
                        default:
                            if (i21 != 6 || (r7Var = ui1Var2.a) == null) {
                                return false;
                            }
                            r7Var.performClick();
                            return true;
                    }
                }
            });
            tv3 tv3Var3 = ui1Var.d;
            boolean z7 = ue6.a0;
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
            frameLayout.addView(tv3Var3, vxe.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            ui1Var.y = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 18.0f);
            cub.D(ui1Var.y, etb.H6, null);
            EditTextBoldCursor editTextBoldCursor2 = ui1Var.y;
            int i21 = etb.G6;
            cub.X(editTextBoldCursor2, i21, null);
            ui1Var.y.setBackgroundDrawable(null);
            cub.F(ui1Var.y, etb.k6, etb.l6, etb.p7, ui1Var.getResourceProvider());
            ui1Var.y.setPadding(0, 0, 0, gl.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = ui1Var.y;
            if (ue6.a0) {
                i11 = 5;
            } else {
                i11 = 3;
            }
            editTextBoldCursor3.setGravity(i11);
            ui1Var.y.setInputType(180225);
            ui1Var.y.setImeOptions(6);
            ui1Var.y.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            ui1Var.y.setHint(ue6.M0(2131751416, null));
            cub.v(ui1Var.y, i21, null);
            ui1Var.y.setCursorSize(gl.M(20.0f));
            ui1Var.y.setCursorWidth(1.5f);
            ui1Var.M.addView(ui1Var.y, vxe.k(24.0f, 18.0f, 24.0f, 0.0f, -1, -2));
            ui1Var.y.setOnEditorActionListener(new TextView.OnEditorActionListener(ui1Var) {
                public final ui1 b;

                {
                    this.b = ui1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i212, KeyEvent keyEvent) {
                    r7 r7Var;
                    byte b = r2;
                    ui1 ui1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i212 != 5 || TextUtils.isEmpty(ui1Var2.d.getEditText().getText())) {
                                return false;
                            }
                            ui1Var2.y.requestFocus();
                            return true;
                        default:
                            if (i212 != 6 || (r7Var = ui1Var2.a) == null) {
                                return false;
                            }
                            r7Var.performClick();
                            return true;
                    }
                }
            });
            ui1Var.y.addTextChangedListener(new ti1((byte) 0));
            TextView textView = new TextView(context);
            ui1Var.V = textView;
            textView.setTextSize(1, 15.0f);
            cub.X(ui1Var.V, etb.F6, null);
            TextView textView2 = ui1Var.V;
            if (ue6.a0) {
                i12 = 5;
            } else {
                i12 = 3;
            }
            textView2.setGravity(i12);
            ui1Var.V.setText(ue6.M0(2131751419, null));
            LinearLayout linearLayout2 = ui1Var.M;
            TextView textView3 = ui1Var.V;
            if (ue6.a0) {
                i13 = 5;
            } else {
                i13 = 3;
            }
            linearLayout2.addView(textView3, vxe.t(-2, -2, i13, 24, 10, 24, 20));
        } else if (i15 == 1) {
            ScrollView scrollView = new ScrollView(context);
            ui1Var.fragmentView = scrollView;
            scrollView.setFillViewport(true);
            LinearLayout linearLayout3 = new LinearLayout(context);
            ui1Var.M = linearLayout3;
            linearLayout3.setOrientation(1);
            scrollView.addView(ui1Var.M, new FrameLayout.LayoutParams(-1, -2));
            fg7 messagesController = ui1Var.getMessagesController();
            long j = ui1Var.k0;
            TLRPC.Chat M02 = messagesController.M0(Long.valueOf(j));
            if (M02 != null && (!ae2.T(M02) || ae2.n0(M02))) {
                z = true;
            } else {
                z = false;
            }
            ui1Var.K = z;
            a aVar2 = ui1Var.actionBar;
            if (z) {
                i2 = 2131749146;
            } else {
                i2 = 2131752255;
            }
            aVar2.setTitle(ue6.M0(i2, null));
            View view = ui1Var.fragmentView;
            int i22 = etb.a7;
            view.setTag(Integer.valueOf(i22));
            cub.h(i22, null, ui1Var.fragmentView);
            li5 li5Var = new li5(context, 23);
            ui1Var.I = li5Var;
            li5Var.setHeight(46);
            li5 li5Var2 = ui1Var.I;
            int i23 = etb.d6;
            cub.h(i23, null, li5Var2);
            li5 li5Var3 = ui1Var.I;
            if (ui1Var.K) {
                i3 = 2131749137;
            } else {
                i3 = 2131752233;
            }
            li5Var3.setText(ue6.M0(i3, null));
            ui1Var.M.addView(ui1Var.I);
            LinearLayout linearLayout4 = new LinearLayout(context);
            ui1Var.H = linearLayout4;
            linearLayout4.setOrientation(1);
            cub.h(i23, null, ui1Var.H);
            ui1Var.M.addView(ui1Var.H, vxe.o(-1, -2));
            z69 z69Var = new z69(context, false);
            ui1Var.S = z69Var;
            rf0 L0 = etb.L0(false);
            int i24 = etb.i6;
            ytb M2 = cub.M(i24);
            z69Var.setBackground(L0);
            cub.j(z69Var, L0, null, M2, null);
            Boolean bool = ui1Var.m0;
            if (bool != null && !bool.booleanValue()) {
                ui1Var.c0 = true;
            }
            boolean z8 = ui1Var.K;
            z69 z69Var2 = ui1Var.S;
            if (z8) {
                i4 = 1;
                z69Var2.b(ue6.M0(2131748384, null), ue6.M0(2131748383, null), false, !ui1Var.c0);
            } else {
                i4 = 1;
                z69Var2.b(ue6.M0(2131752280, null), ue6.M0(2131752277, null), false, !ui1Var.c0);
            }
            ui1Var.S.setOnClickListener(new oi1(ui1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                ui1Var.H.addView(ui1Var.S, vxe.o(-1, -2));
            }
            z69 z69Var3 = new z69(context, false);
            ui1Var.T = z69Var3;
            rf0 L02 = etb.L0(false);
            ytb M3 = cub.M(i24);
            z69Var3.setBackground(L02);
            cub.j(z69Var3, L02, null, M3, null);
            if (bool != null && bool.booleanValue()) {
                ui1Var.c0 = false;
            }
            boolean z9 = ui1Var.K;
            z69 z69Var4 = ui1Var.T;
            if (z9) {
                z69Var4.b(ue6.M0(2131748387, null), ue6.M0(2131748386, null), false, ui1Var.c0);
            } else {
                z69Var4.b(ue6.M0(2131752291, null), ue6.M0(2131752290, null), false, ui1Var.c0);
            }
            ui1Var.T.setOnClickListener(new oi1(ui1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                ui1Var.H.addView(ui1Var.T, vxe.o(-1, -2));
            }
            pha phaVar = new pha(context, (nm9) null);
            ui1Var.e = phaVar;
            ui1Var.M.addView(phaVar, vxe.o(-1, -2));
            LinearLayout linearLayout5 = new LinearLayout(context);
            ui1Var.O = linearLayout5;
            linearLayout5.setOrientation(i4);
            cub.h(i23, null, ui1Var.O);
            ui1Var.M.addView(ui1Var.O, vxe.o(-1, -2));
            li5 li5Var4 = new li5(context);
            ui1Var.X = li5Var4;
            ui1Var.O.addView(li5Var4);
            LinearLayout linearLayout6 = new LinearLayout(context);
            ui1Var.P = linearLayout6;
            linearLayout6.setOrientation(0);
            ui1Var.O.addView(ui1Var.P, vxe.k(21.0f, 7.0f, 21.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            ui1Var.J = editTextBoldCursor4;
            editTextBoldCursor4.setText(fg7.s1(ui1Var.currentAccount).N2 + "/");
            ui1Var.J.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = ui1Var.J;
            int i25 = etb.H6;
            cub.D(editTextBoldCursor5, i25, null);
            EditTextBoldCursor editTextBoldCursor6 = ui1Var.J;
            int i26 = etb.G6;
            cub.X(editTextBoldCursor6, i26, null);
            ui1Var.J.setMaxLines(1);
            ui1Var.J.setLines(1);
            ui1Var.J.setEnabled(false);
            ui1Var.J.setBackgroundDrawable(null);
            ui1Var.J.setPadding(0, 0, 0, 0);
            ui1Var.J.setSingleLine(true);
            ui1Var.J.setInputType(163840);
            ui1Var.J.setImeOptions(6);
            ui1Var.P.addView(ui1Var.J, vxe.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            ui1Var.y = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            cub.D(ui1Var.y, i25, null);
            cub.X(ui1Var.y, i26, null);
            ui1Var.y.setMaxLines(1);
            ui1Var.y.setLines(1);
            ui1Var.y.setBackgroundDrawable(null);
            ui1Var.y.setPadding(0, 0, 0, 0);
            ui1Var.y.setSingleLine(true);
            ui1Var.y.setInputType(163872);
            ui1Var.y.setImeOptions(6);
            ui1Var.y.setHint(ue6.M0(2131752223, null));
            cub.v(ui1Var.y, i26, null);
            ui1Var.y.setCursorSize(gl.M(20.0f));
            ui1Var.y.setCursorWidth(1.5f);
            ui1Var.P.addView(ui1Var.y, vxe.o(-1, 36));
            ui1Var.y.addTextChangedListener(new b7(ui1Var, (byte) 6));
            LinearLayout linearLayout7 = new LinearLayout(context);
            ui1Var.Q = linearLayout7;
            linearLayout7.setOrientation(1);
            ui1Var.O.addView(ui1Var.Q, vxe.o(-1, -2));
            l86 l86Var = new l86(context, ui1Var, null, true, ae2.T(ui1Var.getMessagesController().M0(Long.valueOf(j))));
            ui1Var.R = l86Var;
            l86Var.b(true);
            ui1Var.R.d(0, null, false);
            ui1Var.Q.addView(ui1Var.R);
            hf1 hf1Var = new hf1((byte) 1, context, ui1Var);
            ui1Var.W = hf1Var;
            cub.G(hf1Var, etb.J6, null);
            cub.C(ui1Var.W, etb.K6, null);
            ui1Var.W.setTextSize(1, 15.0f);
            hf1 hf1Var2 = ui1Var.W;
            if (ue6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            hf1Var2.setGravity(i5);
            ui1Var.W.setVisibility(8);
            ui1Var.W.setPadding(gl.M(3.0f), 0, gl.M(3.0f), 0);
            LinearLayout linearLayout8 = ui1Var.O;
            hf1 hf1Var3 = ui1Var.W;
            if (ue6.a0) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            linearLayout8.addView(hf1Var3, vxe.t(-2, -2, i6, 18, 3, 18, 7));
            nqb nqbVar = new nqb(context);
            ui1Var.U = nqbVar;
            int i27 = etb.b7;
            cub.Z(nqbVar, context, 2131231236, i27);
            ui1Var.M.addView(ui1Var.U, vxe.o(-1, -2));
            zd6 zd6Var = new zd6(context);
            ui1Var.i0 = zd6Var;
            ui1Var.M.addView(zd6Var, vxe.o(-1, -2));
            LinearLayout linearLayout9 = new LinearLayout(context);
            ui1Var.N = linearLayout9;
            cub.h(i23, null, linearLayout9);
            ui1Var.N.setOrientation(1);
            ui1Var.M.addView(ui1Var.N, vxe.o(-1, -2));
            nqb nqbVar2 = new nqb(context);
            ui1Var.g0 = nqbVar2;
            cub.Z(nqbVar2, context, 2131231236, i27);
            ui1Var.M.addView(ui1Var.g0, vxe.o(-1, -2));
            ui1Var.n0();
        }
        return ui1Var.fragmentView;
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0() {
        int w0 = etb.w0(null, etb.O7, false);
        int w02 = etb.w0(null, etb.P7, false);
        int w03 = etb.w0(null, etb.Q7, false);
        int w04 = etb.w0(null, etb.R7, false);
        int w05 = etb.w0(null, etb.S7, false);
        int w06 = etb.w0(null, etb.T7, false);
        int w07 = etb.w0(null, etb.U7, false) + ((w06 + ((w05 + ((w04 + ((w03 + ((w02 + ((w0 + (etb.w0(null, etb.J7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (w07 != this.z0) {
            this.z0 = w07;
            LinearLayout linearLayout = this.N;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.N.getChildAt(i);
                    if (childAt instanceof jb) {
                        jb jbVar = (jb) childAt;
                        jbVar.d.p(jbVar.f);
                        jbVar.a.invalidate();
                    }
                }
            }
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.S) {
            hd hdVar = this.w0;
            if (hdVar != null) {
                try {
                    hdVar.dismiss();
                    this.w0 = null;
                } catch (Exception e) {
                    zd4.g(e, true);
                }
            }
            m0(false);
            this.t0 = false;
        } else if (i == or7.R) {
            hd hdVar2 = this.w0;
            if (hdVar2 != null) {
                try {
                    hdVar2.dismiss();
                    this.w0 = null;
                } catch (Exception e2) {
                    zd4.g(e2, true);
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
                fg7.s1(this.currentAccount).z(longValue, null, this.n0, this.o0, this.p0, this.r0, this.q0, this.E, this.F, null);
            }
            ui1 ui1Var = new ui1(bundle);
            ui1Var.v0 = this.v0;
            presentFragment(ui1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        yq5 yq5Var = this.x;
        if (yq5Var != null && yq5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        yq5 yq5Var = this.x;
        if ((yq5Var == null || dialog != yq5Var.c) && super.dismissDialogOnPause(dialog)) {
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
        l31 l31Var = this.a0;
        if (l31Var != null) {
            gl.r(l31Var);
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
                        this.W.setText(ue6.M0(2131748651, null));
                        hf1 hf1Var = this.W;
                        int i2 = etb.p7;
                        hf1Var.setTag(Integer.valueOf(i2));
                        cub.X(this.W, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.W.setText(ue6.M0(2131748655, null));
                        hf1 hf1Var2 = this.W;
                        int i3 = etb.p7;
                        hf1Var2.setTag(Integer.valueOf(i3));
                        cub.X(this.W, i3, null);
                        return;
                    }
                }
            } else {
                this.W.setText(ue6.M0(2131748655, null));
                hf1 hf1Var3 = this.W;
                int i4 = etb.p7;
                hf1Var3.setTag(Integer.valueOf(i4));
                cub.X(this.W, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            hf1 hf1Var4 = this.W;
            if (length > 32) {
                hf1Var4.setText(ue6.M0(2131748654, null));
                hf1 hf1Var5 = this.W;
                int i5 = etb.p7;
                hf1Var5.setTag(Integer.valueOf(i5));
                cub.X(this.W, i5, null);
                return;
            }
            hf1Var4.setText(ue6.M0(2131748668, null));
            hf1 hf1Var6 = this.W;
            int i6 = etb.F6;
            hf1Var6.setTag(Integer.valueOf(i6));
            cub.X(this.W, i6, null);
            this.Z = str;
            l31 l31Var2 = new l31(this, str, (byte) 27);
            this.a0 = l31Var2;
            gl.e3(l31Var2, 300L);
            return;
        }
        this.W.setText(ue6.M0(2131748653, null));
        hf1 hf1Var7 = this.W;
        int i7 = etb.p7;
        hf1Var7.setTag(Integer.valueOf(i7));
        cub.X(this.W, i7, null);
    }

    public final void f0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = fg7.s1(this.currentAccount).h1(this.k0);
        this.Y = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new qn0(this, str, tL_channels_checkUsername, (byte) 14), 2);
    }

    public final void g0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = fg7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new ni1(this, (byte) 2), 64);
    }

    @Override
    public final sh8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.d.getText().toString();
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        tv3 tv3Var = this.d;
        int i = etb.k6;
        arrayList.add(new eub(tv3Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        tv3 tv3Var2 = this.d;
        int i2 = etb.l6;
        arrayList.add(new eub(tv3Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.y, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i));
        arrayList.add(new eub(this.y, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i2));
        arrayList.add(new eub(this.e, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, etb.b7));
        LinearLayout linearLayout = this.Q;
        int i3 = etb.i6;
        arrayList.add(new eub(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i3));
        arrayList.add(new eub(this.i0, 0, new Class[]{zd6.class}, new String[]{"progressBar"}, (Drawable[]) null, (dub) null, etb.h6));
        arrayList.add(new eub(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i3));
        arrayList.add(new eub(this.T, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (dub) null, i3));
        return arrayList;
    }

    public final void h0(View view) {
        TLRPC.Chat currentChannel = ((jb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ue6.M0(2131689472, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            hdVar.U = gl.T2(ue6.a0("RevokeLinkAlert", null, 2131745739, fg7.s1(i).N2 + "/" + ae2.K(currentChannel, false), currentChannel.title));
        } else {
            hdVar.U = gl.T2(ue6.a0("RevokeLinkAlertChannel", null, 2131745738, fg7.s1(i).N2 + "/" + ae2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(ue6.M0(2131752562, null), null);
        alertDialog$Builder.j(ue6.M0(2131745741, null), new t01(this, currentChannel, (byte) 10));
        showDialog(hdVar);
    }

    public final void i0(hd hdVar) {
        this.t0 = false;
        this.s0 = false;
        if (this.u0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.u0.intValue(), true);
            this.u0 = null;
        }
        m0(false);
        hdVar.dismiss();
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
                ri1 ri1Var = this.n;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ri1Var, property, 0.0f), ObjectAnimator.ofFloat(this.s, property, 1.0f));
            } else {
                if (this.n.getVisibility() != 0) {
                    this.n.setAlpha(0.0f);
                }
                this.n.setVisibility(0);
                AnimatorSet animatorSet3 = this.r;
                ri1 ri1Var2 = this.n;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(ri1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.s, property2, 0.0f));
            }
            this.r.setDuration(180L);
            this.r.addListener(new y7((byte) 13, this, z));
            this.r.start();
            return;
        }
        ri1 ri1Var3 = this.n;
        if (z) {
            ri1Var3.setAlpha(1.0f);
            this.n.setVisibility(4);
            this.s.setAlpha(1.0f);
            this.s.setVisibility(0);
            return;
        }
        ri1Var3.setAlpha(1.0f);
        this.n.setVisibility(0);
        this.s.setAlpha(0.0f);
        this.s.setVisibility(4);
    }

    public final void k0() {
        if (this.w0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = ue6.M0(2131744479, null);
        hd hdVar = alertDialog$Builder.a;
        hdVar.S = M0;
        hdVar.U = ue6.M0(2131744480, null);
        alertDialog$Builder.j(ue6.M0(2131742855, null), null);
        alertDialog$Builder.g(ue6.M0(2131744488, null), new fe1(this, (byte) 2));
        this.w0 = alertDialog$Builder.o();
    }

    public final void l0() {
        if (getParentActivity() == null) {
            return;
        }
        o76 o76Var = new o76(2, this.currentAccount, null, getParentActivity(), this);
        o76Var.m2 = true;
        o76Var.y2 = new li1(this, (byte) 1);
        showDialog(o76Var);
    }

    public final void m0(boolean z) {
        float f;
        if (!z) {
            gl.r(this.x0);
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
            this.y0.setInterpolator(q53.f);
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
            this.U.setText(ue6.M0(2131752506, null));
            nqb nqbVar = this.U;
            int i6 = etb.p7;
            nqbVar.setTag(Integer.valueOf(i6));
            cub.X(this.U.getTextView(), i6, null);
            this.O.setVisibility(8);
            this.e.setVisibility(8);
            if (this.f0) {
                this.i0.setVisibility(0);
                this.N.setVisibility(8);
                nqb nqbVar2 = this.U;
                cub.Z(nqbVar2, nqbVar2.getContext(), 2131231236, etb.b7);
                this.g0.setVisibility(8);
            } else {
                nqb nqbVar3 = this.U;
                cub.Z(nqbVar3, nqbVar3.getContext(), 2131231235, etb.b7);
                this.i0.setVisibility(8);
                this.N.setVisibility(0);
                this.g0.setVisibility(0);
            }
        } else {
            nqb nqbVar4 = this.U;
            int i7 = etb.B6;
            nqbVar4.setTag(Integer.valueOf(i7));
            cub.X(this.U.getTextView(), i7, null);
            this.e.setVisibility(0);
            this.g0.setVisibility(8);
            this.N.setVisibility(8);
            nqb nqbVar5 = this.U;
            cub.Z(nqbVar5, nqbVar5.getContext(), 2131231236, etb.b7);
            this.O.setVisibility(0);
            this.i0.setVisibility(8);
            boolean z = this.K;
            nqb nqbVar6 = this.U;
            boolean z2 = this.c0;
            if (z) {
                if (z2) {
                    i4 = 2131748385;
                } else {
                    i4 = 2131748382;
                }
                nqbVar6.setText(ue6.M0(i4, null));
                li5 li5Var = this.X;
                if (this.c0) {
                    M02 = ue6.M0(2131752367, null);
                } else {
                    M02 = ue6.M0(2131752349, null);
                }
                li5Var.setText(M02);
            } else {
                if (z2) {
                    i = 2131752289;
                } else {
                    i = 2131752224;
                }
                nqbVar6.setText(ue6.M0(i, null));
                li5 li5Var2 = this.X;
                if (this.c0) {
                    M0 = ue6.M0(2131752367, null);
                } else {
                    M0 = ue6.M0(2131752349, null);
                }
                li5Var2.setText(M0);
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
                M = gl.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            l86 l86Var = this.R;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.e0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            }
            l86Var.setLink(str);
            hf1 hf1Var = this.W;
            if (!this.c0 && hf1Var.length() != 0) {
                i5 = 0;
            }
            hf1Var.setVisibility(i5);
        }
        this.S.a(!this.c0);
        this.T.a(this.c0);
        this.y.clearFocus();
        gl.u1(this.y);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        yq5 yq5Var = this.x;
        if (yq5Var != null) {
            yq5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        tv3 tv3Var = this.d;
        if (tv3Var == null || !tv3Var.e) {
            return true;
        }
        if (z) {
            tv3Var.m(true);
            return false;
        }
        return false;
    }

    @Override
    public final boolean onFragmentCreate() {
        or7.f(this.currentAccount).b(this, or7.R);
        or7.f(this.currentAccount).b(this, or7.S);
        if (this.j0 == 1 && !this.d0 && this.e0 == null) {
            fg7 messagesController = getMessagesController();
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
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new ni1(this, (byte) 3));
            }
        }
        yq5 yq5Var = this.x;
        if (yq5Var != null) {
            yq5Var.a = this;
            yq5Var.b = this;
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
        or7.f(this.currentAccount).n(this, or7.R);
        or7.f(this.currentAccount).n(this, or7.S);
        yq5 yq5Var = this.x;
        if (yq5Var != null) {
            yq5Var.c();
        }
        gl.z2(getParentActivity(), this.classGuid);
        tv3 tv3Var = this.d;
        if (tv3Var != null) {
            tv3Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        tv3 tv3Var = this.d;
        if (tv3Var != null) {
            tv3Var.u();
        }
        yq5 yq5Var = this.x;
        if (yq5Var != null) {
            yq5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        yq5 yq5Var = this.x;
        if (yq5Var != null) {
            yq5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        tv3 tv3Var = this.d;
        if (tv3Var != null) {
            tv3Var.v();
        }
        gl.W2(getParentActivity(), this.classGuid);
        yq5 yq5Var = this.x;
        if (yq5Var != null) {
            yq5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            d0();
        } catch (Exception e) {
            zd4.g(e, true);
        }
        try {
            fj2 fj2Var = this.c;
            if (fj2Var != null) {
                fj2Var.b(etb.w0(null, etb.v8, false));
            }
            zd6 zd6Var = this.i0;
            if (zd6Var != null && zd6Var.getChildCount() > 0 && (this.i0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.i0.getChildAt(0)).setProgressColor(etb.w0(null, etb.h6, false));
            }
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.j0 != 1) {
            this.d.requestFocus();
            tv3 tv3Var = this.d;
            mv3 mv3Var = tv3Var.a;
            mv3Var.requestFocus();
            sv3 sv3Var = tv3Var.Q;
            if (sv3Var != null) {
                ((j22) ((sed) sv3Var).a).w(mv3Var);
            } else {
                gl.F3(mv3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.j0 == 0) {
            yq5 yq5Var = this.x;
            if (yq5Var != null) {
                yq5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                tv3 tv3Var = this.d;
                if (tv3Var != null) {
                    tv3Var.setText(string);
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
            yq5 yq5Var = this.x;
            if (yq5Var != null && (str = yq5Var.f) != null) {
                bundle.putString("path", str);
            }
            tv3 tv3Var = this.d;
            if (tv3Var != null) {
                String obj = tv3Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void U() {
    }
}
