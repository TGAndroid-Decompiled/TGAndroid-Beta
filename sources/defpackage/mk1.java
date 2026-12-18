package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Vibrator;
import android.text.InputFilter;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class mk1 extends e implements r18, ez5 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public qq5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public bi9 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public gh6 T;
    public hi9 U;
    public hi9 V;
    public r3c W;
    public r3c X;
    public ah1 Y;
    public qq5 Z;
    public c3b a;
    public int a0;
    public cfa b;
    public String b0;
    public kk1 c;
    public m21 c0;
    public aua d;
    public boolean d0;
    public gd0 e;
    public boolean e0;
    public ea1 f;
    public boolean f0;
    public TLRPC.TL_chatInviteExported g0;
    public ik1 h;
    public boolean h0;
    public r3c i0;
    public final ArrayList j0;
    public tm6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public TLRPC.InputFile p0;
    public TLRPC.InputFile q0;
    public jk1 r;
    public TLRPC.VideoSize r0;
    public final ld0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final fz5 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public rvc x0;
    public TLRPC.FileLocation y;
    public ee y0;
    public final dk1 z0;

    public mk1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        this.n0 = true;
        this.z0 = new dk1(this, (byte) 0);
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new ld0((f6c) null);
            this.w = new fz5(1, true, true);
            TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
            tL_channels_checkUsername.username = "1";
            tL_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new ek1(this, (byte) 1));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                t0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new ek1(this, (byte) 0));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void M(float f) {
        jk1 jk1Var = this.r;
        if (jk1Var == null) {
            return;
        }
        jk1Var.setProgress(f);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        jk1 jk1Var = this.r;
        if (jk1Var == null) {
            return;
        }
        jk1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(j6c.O7));
        hashSet.add(Integer.valueOf(j6c.N7));
        hashSet.add(Integer.valueOf(j6c.M7));
        hashSet.add(Integer.valueOf(j6c.L7));
        hashSet.add(Integer.valueOf(j6c.K7));
        hashSet.add(Integer.valueOf(j6c.J7));
        hashSet.add(Integer.valueOf(j6c.I7));
        hashSet.add(Integer.valueOf(j6c.D7));
        hashSet.add(Integer.valueOf(j6c.s6));
        hashSet.add(Integer.valueOf(j6c.t6));
        hashSet.add(Integer.valueOf(j6c.b7));
        hashSet.add(Integer.valueOf(j6c.a7));
        hashSet.add(Integer.valueOf(j6c.F6));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new hk1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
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
        float f;
        float f2;
        int i7;
        float f3;
        float f4;
        int i8;
        float f5;
        float f6;
        int i9;
        float f7;
        float f8;
        float f9;
        float f10;
        int i10;
        kk1 kk1Var;
        final mk1 mk1Var = this;
        kk1 kk1Var2 = mk1Var.c;
        if (kk1Var2 != null) {
            kk1Var2.q();
        }
        boolean z2 = true;
        mk1Var.setHasOwnBackground(true);
        mk1Var.simpleActionBar.setBackButtonImage(2131231248);
        mk1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(mk1Var, (byte) 23));
        z2b z2bVar = mk1Var.simpleActionBar;
        int i11 = mk1Var.l0;
        if (i11 == 0) {
            i = 2131751712;
        } else if (mk1Var.x0 == null) {
            i = 2131747860;
        } else {
            i = 2131751313;
        }
        mk1Var.a = z2bVar.B(1, on6.M0(i, null), null, null);
        t1 t1Var = new t1(context, (byte) 9);
        mk1Var.O = t1Var;
        t1Var.setOrientation(1);
        cfa cfaVar = new cfa(context, mk1Var.O, mk1Var.resourceProvider, false);
        mk1Var.b = cfaVar;
        cfaVar.setFillViewport(true);
        mk1Var.b.setDrawBackground(true);
        mk1Var.b.setOverScrollMode(0);
        mk1Var.b.addView(mk1Var.O, new FrameLayout.LayoutParams(-1, -2));
        if (i11 == 0) {
            mk1Var.simpleActionBar.setTitle(on6.M0(2131747961, null));
            f01 f01Var = new f01(mk1Var, context, (byte) 1);
            f01Var.setOnTouchListener(new s8((byte) 24));
            f01Var.addView(mk1Var.b, zdf.g());
            mk1Var.fragmentView = f01Var;
            FrameLayout frameLayout = new FrameLayout(context);
            mk1Var.O.addView(frameLayout, zdf.o(-1, -2));
            gd0 gd0Var = new gd0((byte) 2, context, mk1Var);
            mk1Var.e = gd0Var;
            gd0Var.setRoundRadius(cm.M(32.0f));
            ld0 ld0Var = mk1Var.s;
            ld0Var.j(5L, null, null, null);
            mk1Var.e.setImageDrawable(ld0Var);
            gd0 gd0Var2 = mk1Var.e;
            boolean z3 = on6.a0;
            if (z3) {
                i6 = 5;
            } else {
                i6 = 3;
            }
            int i12 = i6 | 48;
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
            frameLayout.addView(gd0Var2, zdf.d(64, 64.0f, i12, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            ea1 ea1Var = new ea1(mk1Var, context, paint, (byte) 1);
            mk1Var.f = ea1Var;
            ea1Var.setContentDescription(on6.M0(2131752171, null));
            ea1 ea1Var2 = mk1Var.f;
            boolean z4 = on6.a0;
            if (z4) {
                i7 = 5;
            } else {
                i7 = 3;
            }
            int i13 = i7 | 48;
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
            frameLayout.addView(ea1Var2, zdf.d(64, 64.0f, i13, f3, 12.0f, f4, 12.0f));
            mk1Var.f.setOnClickListener(new fk1(mk1Var, (byte) 1));
            mk1Var.N = new bi9(2131623959, cm.M(60.0f), cm.M(60.0f), false, null);
            ik1 ik1Var = new ik1((byte) 0, context, mk1Var);
            mk1Var.h = ik1Var;
            ik1Var.setScaleType(ImageView.ScaleType.CENTER);
            mk1Var.h.setAnimation(mk1Var.N);
            mk1Var.h.setEnabled(false);
            mk1Var.h.setClickable(false);
            mk1Var.h.setPadding(cm.M(0.0f), 0, 0, cm.M(1.0f));
            ik1 ik1Var2 = mk1Var.h;
            boolean z5 = on6.a0;
            if (z5) {
                i8 = 5;
            } else {
                i8 = 3;
            }
            int i14 = i8 | 48;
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
            frameLayout.addView(ik1Var2, zdf.d(64, 64.0f, i14, f5, 12.0f, f6, 12.0f));
            jk1 jk1Var = new jk1(mk1Var, context, (byte) 0);
            mk1Var.r = jk1Var;
            jk1Var.setSize(cm.M(30.0f));
            mk1Var.r.setProgressColor(-1);
            mk1Var.r.setNoProgress(false);
            jk1 jk1Var2 = mk1Var.r;
            boolean z6 = on6.a0;
            if (z6) {
                i9 = 5;
            } else {
                i9 = 3;
            }
            int i15 = i9 | 48;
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
            frameLayout.addView(jk1Var2, zdf.d(64, 64.0f, i15, f7, 12.0f, f8, 12.0f));
            mk1Var.p0(false, false);
            kk1 kk1Var3 = new kk1(context, f01Var, mk1Var, 0, false, null, (byte) 0);
            mk1Var = mk1Var;
            mk1Var.c = kk1Var3;
            kk1Var3.N = true;
            kk1Var3.setHint(on6.M0(2131751083, null));
            String str = mk1Var.I;
            if (str != null) {
                mk1Var.c.setText(str);
                mk1Var.I = null;
            }
            mk1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            mk1Var.c.getEditText().setSingleLine(true);
            mk1Var.c.getEditText().setImeOptions(5);
            mk1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(mk1Var) {
                public final mk1 b;

                {
                    this.b = mk1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
                    byte b = r2;
                    mk1 mk1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i16 != 5 || TextUtils.isEmpty(mk1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            mk1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i16 != 6) {
                                return false;
                            }
                            mk1Var2.o0();
                            return true;
                    }
                }
            });
            mk1Var.c.getEditText().addTextChangedListener(new lk1(mk1Var, (byte) 0));
            kk1 kk1Var4 = mk1Var.c;
            boolean z7 = on6.a0;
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
            frameLayout.addView(kk1Var4, zdf.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            mk1Var.O.addView(new aua(context, (le9) null), zdf.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            mk1Var.O.addView(frameLayout2, zdf.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            mk1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            m7c.D(mk1Var.x, j6c.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = mk1Var.x;
            int i16 = j6c.A6;
            m7c.X(editTextBoldCursor2, i16, null);
            mk1Var.x.setBackgroundDrawable(null);
            mk1Var.x.setPadding(0, 0, 0, cm.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = mk1Var.x;
            if (on6.a0) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            editTextBoldCursor3.setGravity(i10);
            mk1Var.x.setInputType(180225);
            mk1Var.x.setImeOptions(6);
            mk1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            mk1Var.x.setHint(on6.M0(2131751418, null));
            m7c.v(mk1Var.x, i16, null);
            mk1Var.x.setCursorSize(cm.M(20.0f));
            mk1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(mk1Var.x, zdf.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            mk1Var.x.setOnEditorActionListener(new TextView.OnEditorActionListener(mk1Var) {
                public final mk1 b;

                {
                    this.b = mk1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i162, KeyEvent keyEvent) {
                    byte b = r2;
                    mk1 mk1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i162 != 5 || TextUtils.isEmpty(mk1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            mk1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i162 != 6) {
                                return false;
                            }
                            mk1Var2.o0();
                            return true;
                    }
                }
            });
            r3c r3cVar = new r3c(context, mk1Var.resourceProvider);
            mk1Var.X = r3cVar;
            r3cVar.setText(on6.M0(2131751421, null));
            mk1Var.O.addView(mk1Var.X, zdf.o(-1, -2));
            c3b c3bVar = mk1Var.a;
            if (c3bVar != null && i11 == 0 && (kk1Var = mk1Var.c) != null) {
                if (kk1Var.a.length() <= 0) {
                    z2 = false;
                }
                c3bVar.a(z2, false);
            }
        } else if (i11 == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(mk1Var.b, zdf.g());
            mk1Var.fragmentView = frameLayout3;
            ep7 messagesController = mk1Var.getMessagesController();
            long j = mk1Var.m0;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (M0 != null && (!dg2.T(M0) || dg2.n0(M0))) {
                z = true;
            } else {
                z = false;
            }
            mk1Var.M = z;
            z2b z2bVar2 = mk1Var.simpleActionBar;
            if (z) {
                i2 = 2131749085;
            } else {
                i2 = 2131752257;
            }
            z2bVar2.setTitle(on6.M0(i2, null));
            qq5 qq5Var = new qq5(context, 23);
            mk1Var.K = qq5Var;
            qq5Var.setHeight(46);
            qq5 qq5Var2 = mk1Var.K;
            if (mk1Var.M) {
                i3 = 2131749076;
            } else {
                i3 = 2131752235;
            }
            qq5Var2.setText(on6.M0(i3, null));
            mk1Var.O.addView(mk1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            mk1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            mk1Var.O.addView(mk1Var.J, zdf.o(-1, -2));
            mk1Var.U = new hi9(context, false);
            Boolean bool = mk1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                mk1Var.e0 = true;
            }
            boolean z8 = mk1Var.M;
            hi9 hi9Var = mk1Var.U;
            if (z8) {
                hi9Var.b(on6.M0(2131748320, null), on6.M0(2131748319, null), false, !mk1Var.e0);
            } else {
                hi9Var.b(on6.M0(2131752282, null), on6.M0(2131752279, null), false, !mk1Var.e0);
            }
            mk1Var.U.setOnClickListener(new fk1(mk1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                mk1Var.J.addView(mk1Var.U, zdf.o(-1, -2));
            }
            mk1Var.V = new hi9(context, false);
            if (bool != null && bool.booleanValue()) {
                mk1Var.e0 = false;
            }
            boolean z9 = mk1Var.M;
            hi9 hi9Var2 = mk1Var.V;
            if (z9) {
                hi9Var2.b(on6.M0(2131748323, null), on6.M0(2131748322, null), false, mk1Var.e0);
            } else {
                hi9Var2.b(on6.M0(2131752293, null), on6.M0(2131752292, null), false, mk1Var.e0);
            }
            mk1Var.V.setOnClickListener(new fk1(mk1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                mk1Var.J.addView(mk1Var.V, zdf.o(-1, -2));
            }
            aua auaVar = new aua(context, (le9) null);
            mk1Var.d = auaVar;
            mk1Var.O.addView(auaVar, zdf.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            mk1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            mk1Var.O.addView(mk1Var.Q, zdf.o(-1, -2));
            qq5 qq5Var3 = new qq5(context, 23);
            mk1Var.Z = qq5Var3;
            mk1Var.Q.addView(qq5Var3);
            LinearLayout linearLayout3 = new LinearLayout(context);
            mk1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            mk1Var.Q.addView(mk1Var.R, zdf.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            mk1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(ep7.s1(mk1Var.currentAccount).S2 + "/");
            mk1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = mk1Var.L;
            int i17 = j6c.B6;
            m7c.D(editTextBoldCursor5, i17, null);
            EditTextBoldCursor editTextBoldCursor6 = mk1Var.L;
            int i18 = j6c.A6;
            m7c.X(editTextBoldCursor6, i18, null);
            mk1Var.L.setMaxLines(1);
            mk1Var.L.setLines(1);
            mk1Var.L.setEnabled(false);
            mk1Var.L.setBackgroundDrawable(null);
            mk1Var.L.setPadding(0, 0, 0, 0);
            mk1Var.L.setSingleLine(true);
            mk1Var.L.setInputType(163840);
            mk1Var.L.setImeOptions(6);
            mk1Var.R.addView(mk1Var.L, zdf.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            mk1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            m7c.D(mk1Var.x, i17, null);
            m7c.X(mk1Var.x, i18, null);
            mk1Var.x.setMaxLines(1);
            mk1Var.x.setLines(1);
            mk1Var.x.setBackgroundDrawable(null);
            mk1Var.x.setPadding(0, 0, 0, 0);
            mk1Var.x.setSingleLine(true);
            mk1Var.x.setInputType(163872);
            mk1Var.x.setImeOptions(6);
            mk1Var.x.setHint(on6.M0(2131752225, null));
            m7c.v(mk1Var.x, i18, null);
            mk1Var.x.setCursorSize(cm.M(20.0f));
            mk1Var.x.setCursorWidth(1.5f);
            mk1Var.R.addView(mk1Var.x, zdf.o(-1, 36));
            mk1Var.x.addTextChangedListener(new lk1(mk1Var, (byte) 1));
            LinearLayout linearLayout4 = new LinearLayout(context);
            mk1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            mk1Var.Q.addView(mk1Var.S, zdf.o(-1, -2));
            gh6 gh6Var = new gh6(context, mk1Var, null, true, dg2.T(mk1Var.getMessagesController().M0(Long.valueOf(j))));
            mk1Var.T = gh6Var;
            gh6Var.b(true);
            mk1Var.T.e(0, null, false);
            mk1Var.S.addView(mk1Var.T);
            ah1 ah1Var = new ah1((byte) 1, context, mk1Var);
            mk1Var.Y = ah1Var;
            m7c.G(ah1Var, j6c.D6, null);
            m7c.C(mk1Var.Y, j6c.E6, null);
            mk1Var.Y.setTextSize(1, 15.0f);
            ah1 ah1Var2 = mk1Var.Y;
            if (on6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            ah1Var2.setGravity(i4);
            mk1Var.Y.setVisibility(8);
            mk1Var.Y.setPadding(cm.M(3.0f), 0, cm.M(3.0f), 0);
            LinearLayout linearLayout5 = mk1Var.Q;
            ah1 ah1Var3 = mk1Var.Y;
            if (on6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            linearLayout5.addView(ah1Var3, zdf.t(-2, -2, i5, 20, 3, 20, 7));
            r3c r3cVar2 = new r3c(context, mk1Var.resourceProvider);
            mk1Var.W = r3cVar2;
            mk1Var.O.addView(r3cVar2, zdf.o(-1, -2));
            tm6 tm6Var = new tm6(context);
            mk1Var.k0 = tm6Var;
            mk1Var.O.addView(tm6Var, zdf.o(-1, -2));
            LinearLayout linearLayout6 = new LinearLayout(context);
            mk1Var.P = linearLayout6;
            linearLayout6.setOrientation(1);
            mk1Var.O.addView(mk1Var.P, zdf.o(-1, -2));
            r3c r3cVar3 = new r3c(context, mk1Var.resourceProvider);
            mk1Var.i0 = r3cVar3;
            mk1Var.O.addView(r3cVar3, zdf.o(-1, -2));
            mk1Var.t0();
        }
        return mk1Var.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == v18.U) {
            ee eeVar = this.y0;
            if (eeVar != null) {
                try {
                    eeVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    pj4.g(e, true);
                }
            }
            s0(false);
            this.v0 = false;
        } else if (i == v18.T) {
            ee eeVar2 = this.y0;
            if (eeVar2 != null) {
                try {
                    eeVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            }
            long longValue = ((Long) objArr[0]).longValue();
            Bundle bundle = new Bundle();
            bundle.putInt("step", 1);
            bundle.putLong("chat_id", longValue);
            bundle.putBoolean("canCreatePublic", this.n0);
            Boolean bool = this.o0;
            if (bool != null) {
                bundle.putBoolean("forcePublic", bool.booleanValue());
            }
            if (this.p0 != null || this.q0 != null || this.r0 != null) {
                ep7.s1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            mk1 mk1Var = new mk1(bundle);
            mk1Var.x0 = this.x0;
            presentFragment(mk1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        fz5 fz5Var = this.w;
        if (fz5Var != null && fz5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        fz5 fz5Var = this.w;
        if ((fz5Var == null || dialog != fz5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final cfa getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        kk1 kk1Var = this.c;
        int i = j6c.e6;
        arrayList.add(new o7c(kk1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        kk1 kk1Var2 = this.c;
        int i2 = j6c.f6;
        arrayList.add(new o7c(kk1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        arrayList.add(new o7c(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i));
        arrayList.add(new o7c(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = j6c.c6;
        arrayList.add(new o7c(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.k0, 0, new Class[]{tm6.class}, new String[]{"progressBar"}, (Drawable[]) null, (n7c) null, j6c.b6));
        arrayList.add(new o7c(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        arrayList.add(new o7c(this.V, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (n7c) null, i3));
        return arrayList;
    }

    public final void i0() {
        int v0 = j6c.v0(null, j6c.I7, false);
        int v02 = j6c.v0(null, j6c.J7, false);
        int v03 = j6c.v0(null, j6c.K7, false);
        int v04 = j6c.v0(null, j6c.L7, false);
        int v05 = j6c.v0(null, j6c.M7, false);
        int v06 = j6c.v0(null, j6c.N7, false);
        int v07 = j6c.v0(null, j6c.O7, false) + ((v06 + ((v05 + ((v04 + ((v03 + ((v02 + ((v0 + (j6c.v0(null, j6c.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v07 != this.A0) {
            this.A0 = v07;
            LinearLayout linearLayout = this.P;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.P.getChildAt(i);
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
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(String str) {
        if (str != null && str.length() > 0) {
            this.Y.setVisibility(0);
        } else {
            this.Y.setVisibility(8);
        }
        m21 m21Var = this.c0;
        if (m21Var != null) {
            cm.r(m21Var);
            this.c0 = null;
            this.b0 = null;
            if (this.a0 != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.a0, true);
            }
        }
        this.d0 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        this.Y.setText(on6.M0(2131748587, null));
                        ah1 ah1Var = this.Y;
                        int i2 = j6c.j7;
                        ah1Var.setTag(Integer.valueOf(i2));
                        m7c.X(this.Y, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.Y.setText(on6.M0(2131748591, null));
                        ah1 ah1Var2 = this.Y;
                        int i3 = j6c.j7;
                        ah1Var2.setTag(Integer.valueOf(i3));
                        m7c.X(this.Y, i3, null);
                        return;
                    }
                }
            } else {
                this.Y.setText(on6.M0(2131748591, null));
                ah1 ah1Var3 = this.Y;
                int i4 = j6c.j7;
                ah1Var3.setTag(Integer.valueOf(i4));
                m7c.X(this.Y, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            ah1 ah1Var4 = this.Y;
            if (length > 32) {
                ah1Var4.setText(on6.M0(2131748590, null));
                ah1 ah1Var5 = this.Y;
                int i5 = j6c.j7;
                ah1Var5.setTag(Integer.valueOf(i5));
                m7c.X(this.Y, i5, null);
                return;
            }
            ah1Var4.setText(on6.M0(2131748604, null));
            ah1 ah1Var6 = this.Y;
            int i6 = j6c.z6;
            ah1Var6.setTag(Integer.valueOf(i6));
            m7c.X(this.Y, i6, null);
            this.b0 = str;
            m21 m21Var2 = new m21(this, str, (byte) 29);
            this.c0 = m21Var2;
            cm.g3(m21Var2, 300L);
            return;
        }
        this.Y.setText(on6.M0(2131748589, null));
        ah1 ah1Var7 = this.Y;
        int i7 = j6c.j7;
        ah1Var7.setTag(Integer.valueOf(i7));
        m7c.X(this.Y, i7, null);
    }

    public final void k0(String str) {
        TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
        tL_channels_checkUsername.username = str;
        tL_channels_checkUsername.channel = ep7.s1(this.currentAccount).h1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_checkUsername, new ep0(this, str, tL_channels_checkUsername, (byte) 14), 2);
    }

    public final void l0(TLRPC.Chat chat) {
        TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
        tL_channels_updateUsername.channel = ep7.i1(chat);
        tL_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_channels_updateUsername, new ek1(this, (byte) 2), 64);
    }

    public final void m0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131689472, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            eeVar.X = cm.V2(on6.a0("RevokeLinkAlert", null, 2131745625, ep7.s1(i).S2 + "/" + dg2.K(currentChannel, false), currentChannel.title));
        } else {
            eeVar.X = cm.V2(on6.a0("RevokeLinkAlertChannel", null, 2131745624, ep7.s1(i).S2 + "/" + dg2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        alertDialog$Builder.j(on6.M0(2131745627, null), new g21(this, currentChannel, (byte) 10));
        showDialog(eeVar);
    }

    public final void n0(ee eeVar) {
        this.v0 = false;
        this.u0 = false;
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        s0(false);
        eeVar.dismiss();
    }

    public final void o0() {
        dk1 dk1Var = this.z0;
        int i = this.l0;
        if (i == 0) {
            if (getParentActivity() != null) {
                if (this.v0) {
                    q0();
                } else if (this.c.a.length() == 0) {
                    Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator != null) {
                        vibrator.vibrate(200L);
                    }
                    cm.C3(this.c);
                } else {
                    this.v0 = true;
                    cm.g3(dk1Var, 200L);
                    if (this.w.g()) {
                        this.u0 = true;
                    } else {
                        this.w0 = Integer.valueOf(ep7.s1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    }
                }
            }
        } else if (i == 1) {
            boolean z = this.e0;
            long j = this.m0;
            if (!z) {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = on6.M0(2131752280, null);
                    ee eeVar = alertDialog$Builder.a;
                    eeVar.V = M0;
                    eeVar.X = on6.M0(2131752281, null);
                    alertDialog$Builder.j(on6.M0(2131752000, null), null);
                    showDialog(eeVar);
                    return;
                } else if (!this.d0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    cm.C3(this.Y);
                    return;
                } else {
                    cm.g3(dk1Var, 200L);
                    ep7 s1 = ep7.s1(this.currentAccount);
                    String str = this.b0;
                    dk1 dk1Var2 = new dk1(this, (byte) 3);
                    dk1 dk1Var3 = new dk1(this, (byte) 4);
                    TLRPC.TL_channels_updateUsername tL_channels_updateUsername = new TLRPC.TL_channels_updateUsername();
                    long j2 = this.m0;
                    tL_channels_updateUsername.channel = s1.h1(j2);
                    tL_channels_updateUsername.username = str;
                    s1.getConnectionsManager().sendRequest(tL_channels_updateUsername, new dm7(s1, j2, str, dk1Var2, this, tL_channels_updateUsername, dk1Var3), 64);
                }
            } else {
                rvc rvcVar = this.x0;
                if (rvcVar != null) {
                    rvcVar.a(this, Long.valueOf(j));
                }
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new xn5(bundle), true);
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        kk1 kk1Var = this.c;
        if (kk1Var != null && kk1Var.e) {
            if (z) {
                kk1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        v18.f(this.currentAccount).b(this, v18.T);
        v18.f(this.currentAccount).b(this, v18.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            ep7 messagesController = getMessagesController();
            long j = this.m0;
            TLRPC.ChatFull N0 = messagesController.N0(j);
            if (N0 != null) {
                this.g0 = N0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                TLRPC.TL_messages_getExportedChatInvites tL_messages_getExportedChatInvites = new TLRPC.TL_messages_getExportedChatInvites();
                tL_messages_getExportedChatInvites.peer = getMessagesController().j1(-j);
                tL_messages_getExportedChatInvites.admin_id = getMessagesController().q1(getUserConfig().f());
                tL_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_getExportedChatInvites, new ek1(this, (byte) 3));
            }
        }
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.a = this;
            fz5Var.b = this;
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        v18.f(this.currentAccount).n(this, v18.T);
        v18.f(this.currentAccount).n(this, v18.U);
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.c();
        }
        cm.B2(getParentActivity(), this.classGuid);
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.u();
        }
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        kk1 kk1Var = this.c;
        if (kk1Var != null) {
            kk1Var.v();
        }
        cm.Y2(getParentActivity(), this.classGuid);
        fz5 fz5Var = this.w;
        if (fz5Var != null) {
            fz5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            pj4.g(e, true);
        }
        try {
            tm6 tm6Var = this.k0;
            if (tm6Var != null && tm6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(j6c.v0(null, j6c.b6, false));
            }
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.l0 != 1) {
            this.c.requestFocus();
            kk1 kk1Var = this.c;
            sz3 sz3Var = kk1Var.a;
            sz3Var.requestFocus();
            xz3 xz3Var = kk1Var.T;
            if (xz3Var != null) {
                ((d42) ((sud) xz3Var).b).v(sz3Var);
            } else {
                cm.H3(sz3Var);
            }
        }
    }

    public final void p0(boolean z, boolean z2) {
        if (this.h == null) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.n.cancel();
            this.n = null;
        }
        if (z2) {
            this.n = new AnimatorSet();
            if (z) {
                this.r.setVisibility(0);
                AnimatorSet animatorSet2 = this.n;
                ik1 ik1Var = this.h;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ik1Var, property, 0.0f), ObjectAnimator.ofFloat(this.r, property, 1.0f));
            } else {
                if (this.h.getVisibility() != 0) {
                    this.h.setAlpha(0.0f);
                }
                this.h.setVisibility(0);
                AnimatorSet animatorSet3 = this.n;
                ik1 ik1Var2 = this.h;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(ik1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.r, property2, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new a8((byte) 12, this, z));
            this.n.start();
            return;
        }
        ik1 ik1Var3 = this.h;
        if (z) {
            ik1Var3.setAlpha(1.0f);
            this.h.setVisibility(4);
            this.r.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        ik1Var3.setAlpha(1.0f);
        this.h.setVisibility(0);
        this.r.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void q0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = on6.M0(2131744356, null);
        ee eeVar = alertDialog$Builder.a;
        eeVar.V = M0;
        eeVar.X = on6.M0(2131744357, null);
        alertDialog$Builder.j(on6.M0(2131742731, null), null);
        alertDialog$Builder.g(on6.M0(2131744365, null), new wf1(this, (byte) 2));
        this.y0 = alertDialog$Builder.o();
    }

    public final void r0() {
        if (getParentActivity() == null) {
            return;
        }
        ig6 ig6Var = new ig6(2, this.currentAccount, null, getParentActivity(), this);
        ig6Var.p2 = true;
        ig6Var.B2 = new dk1(this, (byte) 2);
        showDialog(ig6Var);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            fz5 fz5Var = this.w;
            if (fz5Var != null) {
                fz5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                kk1 kk1Var = this.c;
                if (kk1Var != null) {
                    kk1Var.setText(string);
                } else {
                    this.I = string;
                }
            }
        }
    }

    public final void s0(boolean z) {
        if (!z) {
            cm.r(this.z0);
        }
        c3b c3bVar = this.a;
        if (c3bVar != null) {
            c3bVar.b(z);
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            fz5 fz5Var = this.w;
            if (fz5Var != null && (str = fz5Var.f) != null) {
                bundle.putString("path", str);
            }
            kk1 kk1Var = this.c;
            if (kk1Var != null) {
                String obj = kk1Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    public final void t0() {
        int i;
        String M0;
        int i2;
        int i3;
        int M;
        int i4;
        String M02;
        if (this.d == null) {
            return;
        }
        int i5 = 8;
        String str = null;
        if (!this.e0 && !this.n0) {
            this.W.setText(on6.M0(2131752508, null));
            r3c r3cVar = this.W;
            int i6 = j6c.j7;
            r3cVar.setTag(Integer.valueOf(i6));
            m7c.X(this.W.getTextView(), i6, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z = this.h0;
            tm6 tm6Var = this.k0;
            if (z) {
                tm6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                tm6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        } else {
            r3c r3cVar2 = this.W;
            int i7 = j6c.v6;
            r3cVar2.setTag(Integer.valueOf(i7));
            m7c.X(this.W.getTextView(), i7, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.M;
            r3c r3cVar3 = this.W;
            boolean z3 = this.e0;
            if (z2) {
                if (z3) {
                    i4 = 2131748321;
                } else {
                    i4 = 2131748318;
                }
                r3cVar3.setText(on6.M0(i4, null));
                qq5 qq5Var = this.Z;
                if (this.e0) {
                    M02 = on6.M0(2131752369, null);
                } else {
                    M02 = on6.M0(2131752351, null);
                }
                qq5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131752291;
                } else {
                    i = 2131752226;
                }
                r3cVar3.setText(on6.M0(i, null));
                qq5 qq5Var2 = this.Z;
                if (this.e0) {
                    M0 = on6.M0(2131752369, null);
                } else {
                    M0 = on6.M0(2131752351, null);
                }
                qq5Var2.setText(M0);
            }
            LinearLayout linearLayout = this.R;
            if (this.e0) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.S;
            if (this.e0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
            LinearLayout linearLayout3 = this.Q;
            if (this.e0) {
                M = 0;
            } else {
                M = cm.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            gh6 gh6Var = this.T;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.g0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            }
            gh6Var.setLink(str);
            ah1 ah1Var = this.Y;
            if (!this.e0 && ah1Var.length() != 0) {
                i5 = 0;
            }
            ah1Var.setVisibility(i5);
        }
        this.U.a(!this.e0);
        this.V.a(this.e0);
        this.x.clearFocus();
        cm.w1(this.x);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void a0() {
    }
}
