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
import org.telegram.tlgen.TLMethod_channels_checkUsername;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.tlgen.TLMethod_channels_updateUsername;
import org.telegram.tlgen.TLMethod_messages_getExportedChatInvites;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class pj1 extends e implements tw7, uu5 {
    public TLRPC.FileLocation E;
    public String F;
    public LinearLayout G;
    public jm5 H;
    public EditTextBoldCursor I;
    public boolean J;
    public cd9 K;
    public u1 L;
    public LinearLayout M;
    public LinearLayout N;
    public LinearLayout O;
    public LinearLayout P;
    public oc6 Q;
    public id9 R;
    public id9 S;
    public wxb T;
    public wxb U;
    public dg1 V;
    public jm5 W;
    public int X;
    public String Y;
    public f41 Z;
    public gxa a;
    public boolean a0;
    public h9a b;
    public boolean b0;
    public nj1 c;
    public boolean c0;
    public aoa d;
    public TLRPC.TL_chatInviteExported d0;
    public vc0 e;
    public boolean e0;
    public k91 f;
    public wxb f0;
    public final ArrayList g0;
    public lj1 h;
    public bi6 h0;
    public final int i0;
    public final long j0;
    public boolean k0;
    public final Boolean l0;
    public TLRPC.InputFile m0;
    public AnimatorSet n;
    public TLRPC.InputFile n0;
    public TLRPC.VideoSize o0;
    public String p0;
    public double q0;
    public mj1 r;
    public boolean r0;
    public final ad0 s;
    public boolean s0;
    public Integer t0;
    public vpc u0;
    public de v0;
    public final vu5 w;
    public final gj1 w0;
    public EditTextBoldCursor x;
    public int x0;
    public TLRPC.FileLocation y;

    public pj1(Bundle bundle) {
        super(bundle);
        this.g0 = new ArrayList();
        this.k0 = true;
        this.w0 = new gj1(this, (byte) 0);
        int i = bundle.getInt("step", 0);
        this.i0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.l0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new ad0((k0c) null);
            this.w = new vu5(1, true, true);
            TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
            tLMethod_channels_checkUsername.username = "1";
            tLMethod_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new hj1(this, (byte) 1));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.k0 = z;
            this.b0 = !z;
            if (!z && !this.e0) {
                this.e0 = true;
                m0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new hj1(this, (byte) 0));
            }
        }
        this.j0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final void I(float f) {
        mj1 mj1Var = this.r;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(f);
    }

    @Override
    public final void O(boolean z, boolean z2) {
        mj1 mj1Var = this.r;
        if (mj1Var == null) {
            return;
        }
        mj1Var.setProgress(0.0f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.g3(new kj1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(p0c.O7));
        hashSet.add(Integer.valueOf(p0c.N7));
        hashSet.add(Integer.valueOf(p0c.M7));
        hashSet.add(Integer.valueOf(p0c.L7));
        hashSet.add(Integer.valueOf(p0c.K7));
        hashSet.add(Integer.valueOf(p0c.J7));
        hashSet.add(Integer.valueOf(p0c.I7));
        hashSet.add(Integer.valueOf(p0c.D7));
        hashSet.add(Integer.valueOf(p0c.s6));
        hashSet.add(Integer.valueOf(p0c.t6));
        hashSet.add(Integer.valueOf(p0c.b7));
        hashSet.add(Integer.valueOf(p0c.a7));
        hashSet.add(Integer.valueOf(p0c.F6));
    }

    public final void b0() {
        int v0 = p0c.v0(null, p0c.I7, false);
        int v02 = p0c.v0(null, p0c.J7, false);
        int v03 = p0c.v0(null, p0c.K7, false);
        int v04 = p0c.v0(null, p0c.L7, false);
        int v05 = p0c.v0(null, p0c.M7, false);
        int v06 = p0c.v0(null, p0c.N7, false);
        int v07 = p0c.v0(null, p0c.O7, false) + ((v06 + ((v05 + ((v04 + ((v03 + ((v02 + ((v0 + (p0c.v0(null, p0c.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v07 != this.x0) {
            this.x0 = v07;
            LinearLayout linearLayout = this.M;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.M.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.p(nbVar.f);
                        nbVar.a.invalidate();
                    }
                }
            }
        }
    }

    public final void c0(String str) {
        if (str != null && str.length() > 0) {
            this.V.setVisibility(0);
        } else {
            this.V.setVisibility(8);
        }
        f41 f41Var = this.Z;
        if (f41Var != null) {
            bm.r(f41Var);
            this.Z = null;
            this.Y = null;
            if (this.X != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.X, true);
            }
        }
        this.a0 = false;
        if (str != null) {
            if (!str.startsWith("_") && !str.endsWith("_")) {
                for (int i = 0; i < str.length(); i++) {
                    char charAt = str.charAt(i);
                    if (i == 0 && charAt >= '0' && charAt <= '9') {
                        this.V.setText(wi6.M0(2131748574, null));
                        dg1 dg1Var = this.V;
                        int i2 = p0c.j7;
                        dg1Var.setTag(Integer.valueOf(i2));
                        r1c.X(this.V, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.V.setText(wi6.M0(2131748578, null));
                        dg1 dg1Var2 = this.V;
                        int i3 = p0c.j7;
                        dg1Var2.setTag(Integer.valueOf(i3));
                        r1c.X(this.V, i3, null);
                        return;
                    }
                }
            } else {
                this.V.setText(wi6.M0(2131748578, null));
                dg1 dg1Var3 = this.V;
                int i4 = p0c.j7;
                dg1Var3.setTag(Integer.valueOf(i4));
                r1c.X(this.V, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            dg1 dg1Var4 = this.V;
            if (length > 32) {
                dg1Var4.setText(wi6.M0(2131748577, null));
                dg1 dg1Var5 = this.V;
                int i5 = p0c.j7;
                dg1Var5.setTag(Integer.valueOf(i5));
                r1c.X(this.V, i5, null);
                return;
            }
            dg1Var4.setText(wi6.M0(2131748591, null));
            dg1 dg1Var6 = this.V;
            int i6 = p0c.z6;
            dg1Var6.setTag(Integer.valueOf(i6));
            r1c.X(this.V, i6, null);
            this.Y = str;
            f41 f41Var2 = new f41(this, str, (byte) 28);
            this.Z = f41Var2;
            bm.h3(f41Var2, 300L);
            return;
        }
        this.V.setText(wi6.M0(2131748576, null));
        dg1 dg1Var7 = this.V;
        int i7 = p0c.j7;
        dg1Var7.setTag(Integer.valueOf(i7));
        r1c.X(this.V, i7, null);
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
        nj1 nj1Var;
        final pj1 pj1Var = this;
        nj1 nj1Var2 = pj1Var.c;
        if (nj1Var2 != null) {
            nj1Var2.q();
        }
        boolean z2 = true;
        pj1Var.setHasOwnBackground(true);
        pj1Var.simpleActionBar.setBackButtonImage(2131231248);
        pj1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(pj1Var, (byte) 23));
        dxa dxaVar = pj1Var.simpleActionBar;
        int i11 = pj1Var.i0;
        if (i11 == 0) {
            i = 2131751709;
        } else if (pj1Var.u0 == null) {
            i = 2131747847;
        } else {
            i = 2131751310;
        }
        pj1Var.a = dxaVar.C(1, wi6.M0(i, null), null, null);
        u1 u1Var = new u1(context, (byte) 9);
        pj1Var.L = u1Var;
        u1Var.setOrientation(1);
        h9a h9aVar = new h9a(context, pj1Var.L, pj1Var.resourceProvider, false);
        pj1Var.b = h9aVar;
        h9aVar.setFillViewport(true);
        pj1Var.b.setDrawBackground(true);
        pj1Var.b.setOverScrollMode(0);
        pj1Var.b.addView(pj1Var.L, new FrameLayout.LayoutParams(-1, -2));
        if (i11 == 0) {
            pj1Var.simpleActionBar.setTitle(wi6.M0(2131747948, null));
            nz0 nz0Var = new nz0(pj1Var, context, (byte) 1);
            nz0Var.setOnTouchListener(new s8((byte) 24));
            nz0Var.addView(pj1Var.b, o6f.g());
            pj1Var.fragmentView = nz0Var;
            FrameLayout frameLayout = new FrameLayout(context);
            pj1Var.L.addView(frameLayout, o6f.o(-1, -2));
            vc0 vc0Var = new vc0((byte) 2, context, pj1Var);
            pj1Var.e = vc0Var;
            vc0Var.setRoundRadius(bm.M(32.0f));
            ad0 ad0Var = pj1Var.s;
            ad0Var.j(5L, null, null, null);
            pj1Var.e.setImageDrawable(ad0Var);
            vc0 vc0Var2 = pj1Var.e;
            boolean z3 = wi6.a0;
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
            frameLayout.addView(vc0Var2, o6f.d(64, 64.0f, i12, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            k91 k91Var = new k91(pj1Var, context, paint, (byte) 1);
            pj1Var.f = k91Var;
            k91Var.setContentDescription(wi6.M0(2131752168, null));
            k91 k91Var2 = pj1Var.f;
            boolean z4 = wi6.a0;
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
            frameLayout.addView(k91Var2, o6f.d(64, 64.0f, i13, f3, 12.0f, f4, 12.0f));
            pj1Var.f.setOnClickListener(new ij1(pj1Var, (byte) 1));
            pj1Var.K = new cd9(2131623959, bm.M(60.0f), bm.M(60.0f), false, null);
            lj1 lj1Var = new lj1((byte) 0, context, pj1Var);
            pj1Var.h = lj1Var;
            lj1Var.setScaleType(ImageView.ScaleType.CENTER);
            pj1Var.h.setAnimation(pj1Var.K);
            pj1Var.h.setEnabled(false);
            pj1Var.h.setClickable(false);
            pj1Var.h.setPadding(bm.M(0.0f), 0, 0, bm.M(1.0f));
            lj1 lj1Var2 = pj1Var.h;
            boolean z5 = wi6.a0;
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
            frameLayout.addView(lj1Var2, o6f.d(64, 64.0f, i14, f5, 12.0f, f6, 12.0f));
            mj1 mj1Var = new mj1(pj1Var, context, (byte) 0);
            pj1Var.r = mj1Var;
            mj1Var.setSize(bm.M(30.0f));
            pj1Var.r.setProgressColor(-1);
            pj1Var.r.setNoProgress(false);
            mj1 mj1Var2 = pj1Var.r;
            boolean z6 = wi6.a0;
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
            frameLayout.addView(mj1Var2, o6f.d(64, 64.0f, i15, f7, 12.0f, f8, 12.0f));
            pj1Var.i0(false, false);
            nj1 nj1Var3 = new nj1(context, nz0Var, pj1Var, 0, false, null, (byte) 0);
            pj1Var = pj1Var;
            pj1Var.c = nj1Var3;
            nj1Var3.K = true;
            nj1Var3.setHint(wi6.M0(2131751080, null));
            String str = pj1Var.F;
            if (str != null) {
                pj1Var.c.setText(str);
                pj1Var.F = null;
            }
            pj1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            pj1Var.c.getEditText().setSingleLine(true);
            pj1Var.c.getEditText().setImeOptions(5);
            pj1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(pj1Var) {
                public final pj1 b;

                {
                    this.b = pj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
                    byte b = r2;
                    pj1 pj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i16 != 5 || TextUtils.isEmpty(pj1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            pj1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i16 != 6) {
                                return false;
                            }
                            pj1Var2.h0();
                            return true;
                    }
                }
            });
            pj1Var.c.getEditText().addTextChangedListener(new oj1(pj1Var, (byte) 0));
            nj1 nj1Var4 = pj1Var.c;
            boolean z7 = wi6.a0;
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
            frameLayout.addView(nj1Var4, o6f.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            pj1Var.L.addView(new aoa(context, (nu9) null), o6f.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            pj1Var.L.addView(frameLayout2, o6f.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            pj1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            r1c.D(pj1Var.x, p0c.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = pj1Var.x;
            int i16 = p0c.A6;
            r1c.X(editTextBoldCursor2, i16, null);
            pj1Var.x.setBackgroundDrawable(null);
            pj1Var.x.setPadding(0, 0, 0, bm.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = pj1Var.x;
            if (wi6.a0) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            editTextBoldCursor3.setGravity(i10);
            pj1Var.x.setInputType(180225);
            pj1Var.x.setImeOptions(6);
            pj1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            pj1Var.x.setHint(wi6.M0(2131751415, null));
            r1c.v(pj1Var.x, i16, null);
            pj1Var.x.setCursorSize(bm.M(20.0f));
            pj1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(pj1Var.x, o6f.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            pj1Var.x.setOnEditorActionListener(new TextView.OnEditorActionListener(pj1Var) {
                public final pj1 b;

                {
                    this.b = pj1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i162, KeyEvent keyEvent) {
                    byte b = r2;
                    pj1 pj1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i162 != 5 || TextUtils.isEmpty(pj1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            pj1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i162 != 6) {
                                return false;
                            }
                            pj1Var2.h0();
                            return true;
                    }
                }
            });
            wxb wxbVar = new wxb(context, pj1Var.resourceProvider);
            pj1Var.U = wxbVar;
            wxbVar.setText(wi6.M0(2131751418, null));
            pj1Var.L.addView(pj1Var.U, o6f.o(-1, -2));
            gxa gxaVar = pj1Var.a;
            if (gxaVar != null && i11 == 0 && (nj1Var = pj1Var.c) != null) {
                if (nj1Var.a.length() <= 0) {
                    z2 = false;
                }
                gxaVar.a(z2, false);
            }
        } else if (i11 == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(pj1Var.b, o6f.g());
            pj1Var.fragmentView = frameLayout3;
            pk7 messagesController = pj1Var.getMessagesController();
            long j = pj1Var.j0;
            TLRPC.Chat M0 = messagesController.M0(Long.valueOf(j));
            if (M0 != null && (!bf2.T(M0) || bf2.n0(M0))) {
                z = true;
            } else {
                z = false;
            }
            pj1Var.J = z;
            dxa dxaVar2 = pj1Var.simpleActionBar;
            if (z) {
                i2 = 2131749072;
            } else {
                i2 = 2131752254;
            }
            dxaVar2.setTitle(wi6.M0(i2, null));
            jm5 jm5Var = new jm5(context, 23);
            pj1Var.H = jm5Var;
            jm5Var.setHeight(46);
            jm5 jm5Var2 = pj1Var.H;
            if (pj1Var.J) {
                i3 = 2131749063;
            } else {
                i3 = 2131752232;
            }
            jm5Var2.setText(wi6.M0(i3, null));
            pj1Var.L.addView(pj1Var.H);
            LinearLayout linearLayout = new LinearLayout(context);
            pj1Var.G = linearLayout;
            linearLayout.setOrientation(1);
            pj1Var.L.addView(pj1Var.G, o6f.o(-1, -2));
            pj1Var.R = new id9(context, false);
            Boolean bool = pj1Var.l0;
            if (bool != null && !bool.booleanValue()) {
                pj1Var.b0 = true;
            }
            boolean z8 = pj1Var.J;
            id9 id9Var = pj1Var.R;
            if (z8) {
                id9Var.b(wi6.M0(2131748307, null), wi6.M0(2131748306, null), false, !pj1Var.b0);
            } else {
                id9Var.b(wi6.M0(2131752279, null), wi6.M0(2131752276, null), false, !pj1Var.b0);
            }
            pj1Var.R.setOnClickListener(new ij1(pj1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                pj1Var.G.addView(pj1Var.R, o6f.o(-1, -2));
            }
            pj1Var.S = new id9(context, false);
            if (bool != null && bool.booleanValue()) {
                pj1Var.b0 = false;
            }
            boolean z9 = pj1Var.J;
            id9 id9Var2 = pj1Var.S;
            if (z9) {
                id9Var2.b(wi6.M0(2131748310, null), wi6.M0(2131748309, null), false, pj1Var.b0);
            } else {
                id9Var2.b(wi6.M0(2131752290, null), wi6.M0(2131752289, null), false, pj1Var.b0);
            }
            pj1Var.S.setOnClickListener(new ij1(pj1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                pj1Var.G.addView(pj1Var.S, o6f.o(-1, -2));
            }
            aoa aoaVar = new aoa(context, (nu9) null);
            pj1Var.d = aoaVar;
            pj1Var.L.addView(aoaVar, o6f.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            pj1Var.N = linearLayout2;
            linearLayout2.setOrientation(1);
            pj1Var.L.addView(pj1Var.N, o6f.o(-1, -2));
            jm5 jm5Var3 = new jm5(context, 23);
            pj1Var.W = jm5Var3;
            pj1Var.N.addView(jm5Var3);
            LinearLayout linearLayout3 = new LinearLayout(context);
            pj1Var.O = linearLayout3;
            linearLayout3.setOrientation(0);
            pj1Var.N.addView(pj1Var.O, o6f.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            pj1Var.I = editTextBoldCursor4;
            editTextBoldCursor4.setText(pk7.u1(pj1Var.currentAccount).P2 + "/");
            pj1Var.I.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = pj1Var.I;
            int i17 = p0c.B6;
            r1c.D(editTextBoldCursor5, i17, null);
            EditTextBoldCursor editTextBoldCursor6 = pj1Var.I;
            int i18 = p0c.A6;
            r1c.X(editTextBoldCursor6, i18, null);
            pj1Var.I.setMaxLines(1);
            pj1Var.I.setLines(1);
            pj1Var.I.setEnabled(false);
            pj1Var.I.setBackgroundDrawable(null);
            pj1Var.I.setPadding(0, 0, 0, 0);
            pj1Var.I.setSingleLine(true);
            pj1Var.I.setInputType(163840);
            pj1Var.I.setImeOptions(6);
            pj1Var.O.addView(pj1Var.I, o6f.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            pj1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            r1c.D(pj1Var.x, i17, null);
            r1c.X(pj1Var.x, i18, null);
            pj1Var.x.setMaxLines(1);
            pj1Var.x.setLines(1);
            pj1Var.x.setBackgroundDrawable(null);
            pj1Var.x.setPadding(0, 0, 0, 0);
            pj1Var.x.setSingleLine(true);
            pj1Var.x.setInputType(163872);
            pj1Var.x.setImeOptions(6);
            pj1Var.x.setHint(wi6.M0(2131752222, null));
            r1c.v(pj1Var.x, i18, null);
            pj1Var.x.setCursorSize(bm.M(20.0f));
            pj1Var.x.setCursorWidth(1.5f);
            pj1Var.O.addView(pj1Var.x, o6f.o(-1, 36));
            pj1Var.x.addTextChangedListener(new oj1(pj1Var, (byte) 1));
            LinearLayout linearLayout4 = new LinearLayout(context);
            pj1Var.P = linearLayout4;
            linearLayout4.setOrientation(1);
            pj1Var.N.addView(pj1Var.P, o6f.o(-1, -2));
            oc6 oc6Var = new oc6(context, pj1Var, null, true, bf2.T(pj1Var.getMessagesController().M0(Long.valueOf(j))));
            pj1Var.Q = oc6Var;
            oc6Var.b(true);
            pj1Var.Q.e(0, null, false);
            pj1Var.P.addView(pj1Var.Q);
            dg1 dg1Var = new dg1((byte) 1, context, pj1Var);
            pj1Var.V = dg1Var;
            r1c.G(dg1Var, p0c.D6, null);
            r1c.C(pj1Var.V, p0c.E6, null);
            pj1Var.V.setTextSize(1, 15.0f);
            dg1 dg1Var2 = pj1Var.V;
            if (wi6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            dg1Var2.setGravity(i4);
            pj1Var.V.setVisibility(8);
            pj1Var.V.setPadding(bm.M(3.0f), 0, bm.M(3.0f), 0);
            LinearLayout linearLayout5 = pj1Var.N;
            dg1 dg1Var3 = pj1Var.V;
            if (wi6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            linearLayout5.addView(dg1Var3, o6f.t(-2, -2, i5, 20, 3, 20, 7));
            wxb wxbVar2 = new wxb(context, pj1Var.resourceProvider);
            pj1Var.T = wxbVar2;
            pj1Var.L.addView(wxbVar2, o6f.o(-1, -2));
            bi6 bi6Var = new bi6(context);
            pj1Var.h0 = bi6Var;
            pj1Var.L.addView(bi6Var, o6f.o(-1, -2));
            LinearLayout linearLayout6 = new LinearLayout(context);
            pj1Var.M = linearLayout6;
            linearLayout6.setOrientation(1);
            pj1Var.L.addView(pj1Var.M, o6f.o(-1, -2));
            wxb wxbVar3 = new wxb(context, pj1Var.resourceProvider);
            pj1Var.f0 = wxbVar3;
            pj1Var.L.addView(wxbVar3, o6f.o(-1, -2));
            pj1Var.m0();
        }
        return pj1Var.fragmentView;
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0(String str) {
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
        tLMethod_channels_checkUsername.username = str;
        tLMethod_channels_checkUsername.channel = pk7.u1(this.currentAccount).h1(this.j0);
        this.X = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new mo0(this, str, tLMethod_channels_checkUsername, (byte) 14), 2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.U) {
            de deVar = this.v0;
            if (deVar != null) {
                try {
                    deVar.dismiss();
                    this.v0 = null;
                } catch (Exception e) {
                    zf4.g(e, true);
                }
            }
            l0(false);
            this.s0 = false;
        } else if (i == xw7.T) {
            de deVar2 = this.v0;
            if (deVar2 != null) {
                try {
                    deVar2.dismiss();
                    this.v0 = null;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            }
            long longValue = ((Long) objArr[0]).longValue();
            Bundle bundle = new Bundle();
            bundle.putInt("step", 1);
            bundle.putLong("chat_id", longValue);
            bundle.putBoolean("canCreatePublic", this.k0);
            Boolean bool = this.l0;
            if (bool != null) {
                bundle.putBoolean("forcePublic", bool.booleanValue());
            }
            if (this.m0 != null || this.n0 != null || this.o0 != null) {
                pk7.u1(this.currentAccount).z(longValue, null, this.m0, this.n0, this.o0, this.q0, this.p0, this.y, this.E, null);
            }
            pj1 pj1Var = new pj1(bundle);
            pj1Var.u0 = this.u0;
            presentFragment(pj1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        vu5 vu5Var = this.w;
        if (vu5Var != null && vu5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        vu5 vu5Var = this.w;
        if ((vu5Var == null || dialog != vu5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    public final void e0(TLRPC.Chat chat) {
        TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
        tLMethod_channels_updateUsername.channel = pk7.i1(chat);
        tLMethod_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_updateUsername, new hj1(this, (byte) 2), 64);
    }

    public final void f0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = wi6.M0(2131689472, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            deVar.U = bm.W2(wi6.a0("RevokeLinkAlert", null, 2131745611, pk7.u1(i).P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
        } else {
            deVar.U = bm.W2(wi6.a0("RevokeLinkAlertChannel", null, 2131745610, pk7.u1(i).P2 + "/" + bf2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        alertDialog$Builder.j(wi6.M0(2131745613, null), new n11(this, currentChannel, (byte) 10));
        showDialog(deVar);
    }

    public final void g0(de deVar) {
        this.s0 = false;
        this.r0 = false;
        if (this.t0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.t0.intValue(), true);
            this.t0 = null;
        }
        l0(false);
        deVar.dismiss();
    }

    @Override
    public final rn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final h9a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        nj1 nj1Var = this.c;
        int i = p0c.e6;
        arrayList.add(new t1c(nj1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        nj1 nj1Var2 = this.c;
        int i2 = p0c.f6;
        arrayList.add(new t1c(nj1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        arrayList.add(new t1c(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i));
        arrayList.add(new t1c(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i2));
        LinearLayout linearLayout = this.P;
        int i3 = p0c.c6;
        arrayList.add(new t1c(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.h0, 0, new Class[]{bi6.class}, new String[]{"progressBar"}, (Drawable[]) null, (s1c) null, p0c.b6));
        arrayList.add(new t1c(this.R, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        arrayList.add(new t1c(this.S, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (s1c) null, i3));
        return arrayList;
    }

    public final void h0() {
        gj1 gj1Var = this.w0;
        int i = this.i0;
        if (i == 0) {
            if (getParentActivity() != null) {
                if (this.s0) {
                    j0();
                } else if (this.c.a.length() == 0) {
                    Vibrator vibrator = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator != null) {
                        vibrator.vibrate(200L);
                    }
                    bm.D3(this.c);
                } else {
                    this.s0 = true;
                    bm.h3(gj1Var, 200L);
                    if (this.w.g()) {
                        this.r0 = true;
                    } else {
                        this.t0 = Integer.valueOf(pk7.u1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    }
                }
            }
        } else if (i == 1) {
            boolean z = this.b0;
            long j = this.j0;
            if (!z) {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = wi6.M0(2131752277, null);
                    de deVar = alertDialog$Builder.a;
                    deVar.S = M0;
                    deVar.U = wi6.M0(2131752278, null);
                    alertDialog$Builder.j(wi6.M0(2131751997, null), null);
                    showDialog(deVar);
                    return;
                } else if (!this.a0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    bm.D3(this.V);
                    return;
                } else {
                    bm.h3(gj1Var, 200L);
                    pk7 u1 = pk7.u1(this.currentAccount);
                    String str = this.Y;
                    gj1 gj1Var2 = new gj1(this, (byte) 3);
                    gj1 gj1Var3 = new gj1(this, (byte) 4);
                    TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                    long j2 = this.j0;
                    tLMethod_channels_updateUsername.channel = u1.h1(j2);
                    tLMethod_channels_updateUsername.username = str;
                    u1.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new nh7(u1, j2, str, gj1Var2, this, tLMethod_channels_updateUsername, gj1Var3), 64);
                }
            } else {
                vpc vpcVar = this.u0;
                if (vpcVar != null) {
                    vpcVar.a(this, Long.valueOf(j));
                }
            }
            if (this.u0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new pj5(bundle), true);
            }
        }
    }

    public final void i0(boolean z, boolean z2) {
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
                lj1 lj1Var = this.h;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(lj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.r, property, 1.0f));
            } else {
                if (this.h.getVisibility() != 0) {
                    this.h.setAlpha(0.0f);
                }
                this.h.setVisibility(0);
                AnimatorSet animatorSet3 = this.n;
                lj1 lj1Var2 = this.h;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(lj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.r, property2, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new a8((byte) 12, this, z));
            this.n.start();
            return;
        }
        lj1 lj1Var3 = this.h;
        if (z) {
            lj1Var3.setAlpha(1.0f);
            this.h.setVisibility(4);
            this.r.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        lj1Var3.setAlpha(1.0f);
        this.h.setVisibility(0);
        this.r.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        if (this.v0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = wi6.M0(2131744313, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131744314, null);
        alertDialog$Builder.j(wi6.M0(2131742686, null), null);
        alertDialog$Builder.g(wi6.M0(2131744322, null), new bf1(this, (byte) 2));
        this.v0 = alertDialog$Builder.o();
    }

    public final void k0() {
        if (getParentActivity() == null) {
            return;
        }
        qb6 qb6Var = new qb6(2, this.currentAccount, null, getParentActivity(), this);
        qb6Var.m2 = true;
        qb6Var.y2 = new gj1(this, (byte) 2);
        showDialog(qb6Var);
    }

    public final void l0(boolean z) {
        if (!z) {
            bm.r(this.w0);
        }
        gxa gxaVar = this.a;
        if (gxaVar != null) {
            gxaVar.b(z);
        }
    }

    public final void m0() {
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
        if (!this.b0 && !this.k0) {
            this.T.setText(wi6.M0(2131752508, null));
            wxb wxbVar = this.T;
            int i6 = p0c.j7;
            wxbVar.setTag(Integer.valueOf(i6));
            r1c.X(this.T.getTextView(), i6, null);
            this.N.setVisibility(8);
            this.d.setVisibility(8);
            boolean z = this.e0;
            bi6 bi6Var = this.h0;
            if (z) {
                bi6Var.setVisibility(0);
                this.M.setVisibility(8);
                this.f0.setVisibility(8);
            } else {
                bi6Var.setVisibility(8);
                this.M.setVisibility(0);
                this.f0.setVisibility(0);
            }
        } else {
            wxb wxbVar2 = this.T;
            int i7 = p0c.v6;
            wxbVar2.setTag(Integer.valueOf(i7));
            r1c.X(this.T.getTextView(), i7, null);
            this.d.setVisibility(0);
            this.f0.setVisibility(8);
            this.M.setVisibility(8);
            this.N.setVisibility(0);
            this.h0.setVisibility(8);
            boolean z2 = this.J;
            wxb wxbVar3 = this.T;
            boolean z3 = this.b0;
            if (z2) {
                if (z3) {
                    i4 = 2131748308;
                } else {
                    i4 = 2131748305;
                }
                wxbVar3.setText(wi6.M0(i4, null));
                jm5 jm5Var = this.W;
                if (this.b0) {
                    M02 = wi6.M0(2131752366, null);
                } else {
                    M02 = wi6.M0(2131752348, null);
                }
                jm5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131752288;
                } else {
                    i = 2131752223;
                }
                wxbVar3.setText(wi6.M0(i, null));
                jm5 jm5Var2 = this.W;
                if (this.b0) {
                    M0 = wi6.M0(2131752366, null);
                } else {
                    M0 = wi6.M0(2131752348, null);
                }
                jm5Var2.setText(M0);
            }
            LinearLayout linearLayout = this.O;
            if (this.b0) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            linearLayout.setVisibility(i2);
            LinearLayout linearLayout2 = this.P;
            if (this.b0) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            linearLayout2.setVisibility(i3);
            LinearLayout linearLayout3 = this.N;
            if (this.b0) {
                M = 0;
            } else {
                M = bm.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            oc6 oc6Var = this.Q;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.d0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            }
            oc6Var.setLink(str);
            dg1 dg1Var = this.V;
            if (!this.b0 && dg1Var.length() != 0) {
                i5 = 0;
            }
            dg1Var.setVisibility(i5);
        }
        this.R.a(!this.b0);
        this.S.a(this.b0);
        this.x.clearFocus();
        bm.x1(this.x);
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        nj1 nj1Var = this.c;
        if (nj1Var != null && nj1Var.e) {
            if (z) {
                nj1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        xw7.f(this.currentAccount).b(this, xw7.T);
        xw7.f(this.currentAccount).b(this, xw7.U);
        if (this.i0 == 1 && !this.c0 && this.d0 == null) {
            pk7 messagesController = getMessagesController();
            long j = this.j0;
            TLRPC.ChatFull N0 = messagesController.N0(j);
            if (N0 != null) {
                this.d0 = N0.exported_invite;
            }
            if (this.d0 == null) {
                this.c0 = true;
                TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
                tLMethod_messages_getExportedChatInvites.peer = getMessagesController().l1(-j);
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().s1(getUserConfig().f());
                tLMethod_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getExportedChatInvites, new hj1(this, (byte) 3));
            }
        }
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.a = this;
            vu5Var.b = this;
        }
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        if (this.t0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.t0.intValue(), true);
            this.t0 = null;
        }
        xw7.f(this.currentAccount).n(this, xw7.T);
        xw7.f(this.currentAccount).n(this, xw7.U);
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.c();
        }
        bm.C2(getParentActivity(), this.classGuid);
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.u();
        }
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        nj1 nj1Var = this.c;
        if (nj1Var != null) {
            nj1Var.v();
        }
        bm.Z2(getParentActivity(), this.classGuid);
        vu5 vu5Var = this.w;
        if (vu5Var != null) {
            vu5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            b0();
        } catch (Exception e) {
            zf4.g(e, true);
        }
        try {
            bi6 bi6Var = this.h0;
            if (bi6Var != null && bi6Var.getChildCount() > 0 && (this.h0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.h0.getChildAt(0)).setProgressColor(p0c.v0(null, p0c.b6, false));
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.i0 != 1) {
            this.c.requestFocus();
            nj1 nj1Var = this.c;
            hx3 hx3Var = nj1Var.a;
            hx3Var.requestFocus();
            mx3 mx3Var = nj1Var.Q;
            if (mx3Var != null) {
                ((u22) ((mnd) mx3Var).b).v(hx3Var);
            } else {
                bm.I3(hx3Var);
            }
        }
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.i0 == 0) {
            vu5 vu5Var = this.w;
            if (vu5Var != null) {
                vu5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                nj1 nj1Var = this.c;
                if (nj1Var != null) {
                    nj1Var.setText(string);
                } else {
                    this.F = string;
                }
            }
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.i0 == 0) {
            vu5 vu5Var = this.w;
            if (vu5Var != null && (str = vu5Var.f) != null) {
                bundle.putString("path", str);
            }
            nj1 nj1Var = this.c;
            if (nj1Var != null) {
                String obj = nj1Var.getText().toString();
                if (obj.length() != 0) {
                    bundle.putString("nameTextView", obj);
                }
            }
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void T() {
    }
}
