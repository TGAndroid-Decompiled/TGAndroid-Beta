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
public final class ll1 extends e implements f38, l06 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public xr5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public vj9 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public pi6 T;
    public bk9 U;
    public bk9 V;
    public s5c W;
    public s5c X;
    public yh1 Y;
    public xr5 Z;
    public y4b a;
    public int a0;
    public sga b;
    public String b0;
    public jl1 c;
    public dl1 c0;
    public qva d;
    public boolean d0;
    public ge0 e;
    public boolean e0;
    public eb1 f;
    public boolean f0;
    public TLRPC.TL_chatInviteExported g0;
    public hl1 h;
    public boolean h0;
    public s5c i0;
    public final ArrayList j0;
    public co6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public TLRPC.InputFile p0;
    public TLRPC.InputFile q0;
    public il1 r;
    public TLRPC.VideoSize r0;
    public final le0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final m06 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public dyc x0;
    public TLRPC.FileLocation y;
    public ef y0;
    public final bl1 z0;

    public ll1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        this.n0 = true;
        this.z0 = new bl1(this, (byte) 0);
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new le0((h8c) null);
            this.w = new m06(1, true, true);
            TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
            tLMethod_channels_checkUsername.username = "1";
            tLMethod_channels_checkUsername.channel = new TLRPC.TL_inputChannelEmpty();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new cl1(this, (byte) 1));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                t0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new cl1(this, (byte) 0));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final void M(float f) {
        il1 il1Var = this.r;
        if (il1Var == null) {
            return;
        }
        il1Var.setProgress(f);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        il1 il1Var = this.r;
        if (il1Var == null) {
            return;
        }
        il1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(l8c.O7));
        hashSet.add(Integer.valueOf(l8c.N7));
        hashSet.add(Integer.valueOf(l8c.M7));
        hashSet.add(Integer.valueOf(l8c.L7));
        hashSet.add(Integer.valueOf(l8c.K7));
        hashSet.add(Integer.valueOf(l8c.J7));
        hashSet.add(Integer.valueOf(l8c.I7));
        hashSet.add(Integer.valueOf(l8c.D7));
        hashSet.add(Integer.valueOf(l8c.s6));
        hashSet.add(Integer.valueOf(l8c.t6));
        hashSet.add(Integer.valueOf(l8c.b7));
        hashSet.add(Integer.valueOf(l8c.a7));
        hashSet.add(Integer.valueOf(l8c.F6));
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new gl1(this, inputFile, inputFile2, videoSize, str, d, photoSize2, photoSize, (byte) 0));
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
        jl1 jl1Var;
        final ll1 ll1Var = this;
        jl1 jl1Var2 = ll1Var.c;
        if (jl1Var2 != null) {
            jl1Var2.q();
        }
        boolean z2 = true;
        ll1Var.setHasOwnBackground(true);
        ll1Var.simpleActionBar.setBackButtonImage(2131231249);
        ll1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(ll1Var, (byte) 23));
        v4b v4bVar = ll1Var.simpleActionBar;
        int i11 = ll1Var.l0;
        if (i11 == 0) {
            i = 2131751676;
        } else if (ll1Var.x0 == null) {
            i = 2131747816;
        } else {
            i = 2131751277;
        }
        ll1Var.a = v4bVar.D(1, xo6.M0(i, null), null, null);
        t1 t1Var = new t1(context, (byte) 9);
        ll1Var.O = t1Var;
        t1Var.setOrientation(1);
        sga sgaVar = new sga(context, ll1Var.O, ll1Var.resourceProvider, false);
        ll1Var.b = sgaVar;
        sgaVar.setFillViewport(true);
        ll1Var.b.setDrawBackground(true);
        ll1Var.b.setOverScrollMode(0);
        ll1Var.b.addView(ll1Var.O, new FrameLayout.LayoutParams(-1, -2));
        if (i11 == 0) {
            ll1Var.simpleActionBar.setTitle(xo6.M0(2131747917, null));
            f11 f11Var = new f11(ll1Var, context, (byte) 1);
            f11Var.setOnTouchListener(new s8((byte) 24));
            f11Var.addView(ll1Var.b, mgf.g());
            ll1Var.fragmentView = f11Var;
            FrameLayout frameLayout = new FrameLayout(context);
            ll1Var.O.addView(frameLayout, mgf.o(-1, -2));
            ge0 ge0Var = new ge0((byte) 2, context, ll1Var);
            ll1Var.e = ge0Var;
            ge0Var.setRoundRadius(cn.M(32.0f));
            le0 le0Var = ll1Var.s;
            le0Var.j(5L, null, null, null);
            ll1Var.e.setImageDrawable(le0Var);
            ge0 ge0Var2 = ll1Var.e;
            boolean z3 = xo6.a0;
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
            frameLayout.addView(ge0Var2, mgf.d(64, 64.0f, i12, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            eb1 eb1Var = new eb1(ll1Var, context, paint, (byte) 1);
            ll1Var.f = eb1Var;
            eb1Var.setContentDescription(xo6.M0(2131752136, null));
            eb1 eb1Var2 = ll1Var.f;
            boolean z4 = xo6.a0;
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
            frameLayout.addView(eb1Var2, mgf.d(64, 64.0f, i13, f3, 12.0f, f4, 12.0f));
            ll1Var.f.setOnClickListener(new el1(ll1Var, (byte) 1));
            ll1Var.N = new vj9(2131623959, cn.M(60.0f), cn.M(60.0f), false, null);
            hl1 hl1Var = new hl1((byte) 0, context, ll1Var);
            ll1Var.h = hl1Var;
            hl1Var.setScaleType(ImageView.ScaleType.CENTER);
            ll1Var.h.setAnimation(ll1Var.N);
            ll1Var.h.setEnabled(false);
            ll1Var.h.setClickable(false);
            ll1Var.h.setPadding(cn.M(0.0f), 0, 0, cn.M(1.0f));
            hl1 hl1Var2 = ll1Var.h;
            boolean z5 = xo6.a0;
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
            frameLayout.addView(hl1Var2, mgf.d(64, 64.0f, i14, f5, 12.0f, f6, 12.0f));
            il1 il1Var = new il1(ll1Var, context, (byte) 0);
            ll1Var.r = il1Var;
            il1Var.setSize(cn.M(30.0f));
            ll1Var.r.setProgressColor(-1);
            ll1Var.r.setNoProgress(false);
            il1 il1Var2 = ll1Var.r;
            boolean z6 = xo6.a0;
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
            frameLayout.addView(il1Var2, mgf.d(64, 64.0f, i15, f7, 12.0f, f8, 12.0f));
            ll1Var.p0(false, false);
            jl1 jl1Var3 = new jl1(context, f11Var, ll1Var, 0, false, null, (byte) 0);
            ll1Var = ll1Var;
            ll1Var.c = jl1Var3;
            jl1Var3.N = true;
            jl1Var3.setHint(xo6.M0(2131751047, null));
            String str = ll1Var.I;
            if (str != null) {
                ll1Var.c.setText(str);
                ll1Var.I = null;
            }
            ll1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            ll1Var.c.getEditText().setSingleLine(true);
            ll1Var.c.getEditText().setImeOptions(5);
            ll1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(ll1Var) {
                public final ll1 b;

                {
                    this.b = ll1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
                    byte b = r2;
                    ll1 ll1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i16 != 5 || TextUtils.isEmpty(ll1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            ll1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i16 != 6) {
                                return false;
                            }
                            ll1Var2.o0();
                            return true;
                    }
                }
            });
            ll1Var.c.getEditText().addTextChangedListener(new kl1(ll1Var, (byte) 0));
            jl1 jl1Var4 = ll1Var.c;
            boolean z7 = xo6.a0;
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
            frameLayout.addView(jl1Var4, mgf.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            ll1Var.O.addView(new qva(context, (dg9) null), mgf.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            ll1Var.O.addView(frameLayout2, mgf.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            ll1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            n9c.D(ll1Var.x, l8c.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = ll1Var.x;
            int i16 = l8c.A6;
            n9c.X(editTextBoldCursor2, i16, null);
            ll1Var.x.setBackgroundDrawable(null);
            ll1Var.x.setPadding(0, 0, 0, cn.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = ll1Var.x;
            if (xo6.a0) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            editTextBoldCursor3.setGravity(i10);
            ll1Var.x.setInputType(180225);
            ll1Var.x.setImeOptions(6);
            ll1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            ll1Var.x.setHint(xo6.M0(2131751382, null));
            n9c.v(ll1Var.x, i16, null);
            ll1Var.x.setCursorSize(cn.M(20.0f));
            ll1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(ll1Var.x, mgf.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            ll1Var.x.setOnEditorActionListener(new TextView.OnEditorActionListener(ll1Var) {
                public final ll1 b;

                {
                    this.b = ll1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i162, KeyEvent keyEvent) {
                    byte b = r2;
                    ll1 ll1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i162 != 5 || TextUtils.isEmpty(ll1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            ll1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i162 != 6) {
                                return false;
                            }
                            ll1Var2.o0();
                            return true;
                    }
                }
            });
            s5c s5cVar = new s5c(context, ll1Var.resourceProvider);
            ll1Var.X = s5cVar;
            s5cVar.setText(xo6.M0(2131751385, null));
            ll1Var.O.addView(ll1Var.X, mgf.o(-1, -2));
            y4b y4bVar = ll1Var.a;
            if (y4bVar != null && i11 == 0 && (jl1Var = ll1Var.c) != null) {
                if (jl1Var.a.length() <= 0) {
                    z2 = false;
                }
                y4bVar.a(z2, false);
            }
        } else if (i11 == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(ll1Var.b, mgf.g());
            ll1Var.fragmentView = frameLayout3;
            pq7 messagesController = ll1Var.getMessagesController();
            long j = ll1Var.m0;
            TLRPC.Chat N0 = messagesController.N0(Long.valueOf(j));
            if (N0 != null && (!hh2.T(N0) || hh2.n0(N0))) {
                z = true;
            } else {
                z = false;
            }
            ll1Var.M = z;
            v4b v4bVar2 = ll1Var.simpleActionBar;
            if (z) {
                i2 = 2131749039;
            } else {
                i2 = 2131752222;
            }
            v4bVar2.setTitle(xo6.M0(i2, null));
            xr5 xr5Var = new xr5(context, 23);
            ll1Var.K = xr5Var;
            xr5Var.setHeight(46);
            xr5 xr5Var2 = ll1Var.K;
            if (ll1Var.M) {
                i3 = 2131749030;
            } else {
                i3 = 2131752200;
            }
            xr5Var2.setText(xo6.M0(i3, null));
            ll1Var.O.addView(ll1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            ll1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            ll1Var.O.addView(ll1Var.J, mgf.o(-1, -2));
            ll1Var.U = new bk9(context, false);
            Boolean bool = ll1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                ll1Var.e0 = true;
            }
            boolean z8 = ll1Var.M;
            bk9 bk9Var = ll1Var.U;
            if (z8) {
                bk9Var.b(xo6.M0(2131748274, null), xo6.M0(2131748273, null), false, !ll1Var.e0);
            } else {
                bk9Var.b(xo6.M0(2131752247, null), xo6.M0(2131752244, null), false, !ll1Var.e0);
            }
            ll1Var.U.setOnClickListener(new el1(ll1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                ll1Var.J.addView(ll1Var.U, mgf.o(-1, -2));
            }
            ll1Var.V = new bk9(context, false);
            if (bool != null && bool.booleanValue()) {
                ll1Var.e0 = false;
            }
            boolean z9 = ll1Var.M;
            bk9 bk9Var2 = ll1Var.V;
            if (z9) {
                bk9Var2.b(xo6.M0(2131748277, null), xo6.M0(2131748276, null), false, ll1Var.e0);
            } else {
                bk9Var2.b(xo6.M0(2131752258, null), xo6.M0(2131752257, null), false, ll1Var.e0);
            }
            ll1Var.V.setOnClickListener(new el1(ll1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                ll1Var.J.addView(ll1Var.V, mgf.o(-1, -2));
            }
            qva qvaVar = new qva(context, (dg9) null);
            ll1Var.d = qvaVar;
            ll1Var.O.addView(qvaVar, mgf.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            ll1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            ll1Var.O.addView(ll1Var.Q, mgf.o(-1, -2));
            xr5 xr5Var3 = new xr5(context, 23);
            ll1Var.Z = xr5Var3;
            ll1Var.Q.addView(xr5Var3);
            LinearLayout linearLayout3 = new LinearLayout(context);
            ll1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            ll1Var.Q.addView(ll1Var.R, mgf.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            ll1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(pq7.v1(ll1Var.currentAccount).S2 + "/");
            ll1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = ll1Var.L;
            int i17 = l8c.B6;
            n9c.D(editTextBoldCursor5, i17, null);
            EditTextBoldCursor editTextBoldCursor6 = ll1Var.L;
            int i18 = l8c.A6;
            n9c.X(editTextBoldCursor6, i18, null);
            ll1Var.L.setMaxLines(1);
            ll1Var.L.setLines(1);
            ll1Var.L.setEnabled(false);
            ll1Var.L.setBackgroundDrawable(null);
            ll1Var.L.setPadding(0, 0, 0, 0);
            ll1Var.L.setSingleLine(true);
            ll1Var.L.setInputType(163840);
            ll1Var.L.setImeOptions(6);
            ll1Var.R.addView(ll1Var.L, mgf.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            ll1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            n9c.D(ll1Var.x, i17, null);
            n9c.X(ll1Var.x, i18, null);
            ll1Var.x.setMaxLines(1);
            ll1Var.x.setLines(1);
            ll1Var.x.setBackgroundDrawable(null);
            ll1Var.x.setPadding(0, 0, 0, 0);
            ll1Var.x.setSingleLine(true);
            ll1Var.x.setInputType(163872);
            ll1Var.x.setImeOptions(6);
            ll1Var.x.setHint(xo6.M0(2131752190, null));
            n9c.v(ll1Var.x, i18, null);
            ll1Var.x.setCursorSize(cn.M(20.0f));
            ll1Var.x.setCursorWidth(1.5f);
            ll1Var.R.addView(ll1Var.x, mgf.o(-1, 36));
            ll1Var.x.addTextChangedListener(new kl1(ll1Var, (byte) 1));
            LinearLayout linearLayout4 = new LinearLayout(context);
            ll1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            ll1Var.Q.addView(ll1Var.S, mgf.o(-1, -2));
            pi6 pi6Var = new pi6(context, ll1Var, null, true, hh2.T(ll1Var.getMessagesController().N0(Long.valueOf(j))));
            ll1Var.T = pi6Var;
            pi6Var.b(true);
            ll1Var.T.e(0, null, false);
            ll1Var.S.addView(ll1Var.T);
            yh1 yh1Var = new yh1((byte) 1, context, ll1Var);
            ll1Var.Y = yh1Var;
            n9c.G(yh1Var, l8c.D6, null);
            n9c.C(ll1Var.Y, l8c.E6, null);
            ll1Var.Y.setTextSize(1, 15.0f);
            yh1 yh1Var2 = ll1Var.Y;
            if (xo6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            yh1Var2.setGravity(i4);
            ll1Var.Y.setVisibility(8);
            ll1Var.Y.setPadding(cn.M(3.0f), 0, cn.M(3.0f), 0);
            LinearLayout linearLayout5 = ll1Var.Q;
            yh1 yh1Var3 = ll1Var.Y;
            if (xo6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            linearLayout5.addView(yh1Var3, mgf.t(-2, -2, i5, 20, 3, 20, 7));
            s5c s5cVar2 = new s5c(context, ll1Var.resourceProvider);
            ll1Var.W = s5cVar2;
            ll1Var.O.addView(s5cVar2, mgf.o(-1, -2));
            co6 co6Var = new co6(context);
            ll1Var.k0 = co6Var;
            ll1Var.O.addView(co6Var, mgf.o(-1, -2));
            LinearLayout linearLayout6 = new LinearLayout(context);
            ll1Var.P = linearLayout6;
            linearLayout6.setOrientation(1);
            ll1Var.O.addView(ll1Var.P, mgf.o(-1, -2));
            s5c s5cVar3 = new s5c(context, ll1Var.resourceProvider);
            ll1Var.i0 = s5cVar3;
            ll1Var.O.addView(s5cVar3, mgf.o(-1, -2));
            ll1Var.t0();
        }
        return ll1Var.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == j38.U) {
            ef efVar = this.y0;
            if (efVar != null) {
                try {
                    efVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    tk4.g(e, true);
                }
            }
            s0(false);
            this.v0 = false;
        } else if (i == j38.T) {
            ef efVar2 = this.y0;
            if (efVar2 != null) {
                try {
                    efVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    tk4.g(e2, true);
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
                pq7.v1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            ll1 ll1Var = new ll1(bundle);
            ll1Var.x0 = this.x0;
            presentFragment(ll1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        m06 m06Var = this.w;
        if (m06Var != null && m06Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        m06 m06Var = this.w;
        if ((m06Var == null || dialog != m06Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final sga getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        jl1 jl1Var = this.c;
        int i = l8c.e6;
        arrayList.add(new p9c(jl1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        jl1 jl1Var2 = this.c;
        int i2 = l8c.f6;
        arrayList.add(new p9c(jl1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        arrayList.add(new p9c(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i));
        arrayList.add(new p9c(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = l8c.c6;
        arrayList.add(new p9c(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.k0, 0, new Class[]{co6.class}, new String[]{"progressBar"}, (Drawable[]) null, (o9c) null, l8c.b6));
        arrayList.add(new p9c(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        arrayList.add(new p9c(this.V, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (o9c) null, i3));
        return arrayList;
    }

    public final void i0() {
        int v0 = l8c.v0(null, l8c.I7, false);
        int v02 = l8c.v0(null, l8c.J7, false);
        int v03 = l8c.v0(null, l8c.K7, false);
        int v04 = l8c.v0(null, l8c.L7, false);
        int v05 = l8c.v0(null, l8c.M7, false);
        int v06 = l8c.v0(null, l8c.N7, false);
        int v07 = l8c.v0(null, l8c.O7, false) + ((v06 + ((v05 + ((v04 + ((v03 + ((v02 + ((v0 + (l8c.v0(null, l8c.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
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
        dl1 dl1Var = this.c0;
        if (dl1Var != null) {
            cn.r(dl1Var);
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
                        this.Y.setText(xo6.M0(2131748541, null));
                        yh1 yh1Var = this.Y;
                        int i2 = l8c.j7;
                        yh1Var.setTag(Integer.valueOf(i2));
                        n9c.X(this.Y, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.Y.setText(xo6.M0(2131748545, null));
                        yh1 yh1Var2 = this.Y;
                        int i3 = l8c.j7;
                        yh1Var2.setTag(Integer.valueOf(i3));
                        n9c.X(this.Y, i3, null);
                        return;
                    }
                }
            } else {
                this.Y.setText(xo6.M0(2131748545, null));
                yh1 yh1Var3 = this.Y;
                int i4 = l8c.j7;
                yh1Var3.setTag(Integer.valueOf(i4));
                n9c.X(this.Y, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            yh1 yh1Var4 = this.Y;
            if (length > 32) {
                yh1Var4.setText(xo6.M0(2131748544, null));
                yh1 yh1Var5 = this.Y;
                int i5 = l8c.j7;
                yh1Var5.setTag(Integer.valueOf(i5));
                n9c.X(this.Y, i5, null);
                return;
            }
            yh1Var4.setText(xo6.M0(2131748558, null));
            yh1 yh1Var6 = this.Y;
            int i6 = l8c.z6;
            yh1Var6.setTag(Integer.valueOf(i6));
            n9c.X(this.Y, i6, null);
            this.b0 = str;
            dl1 dl1Var2 = new dl1(this, str, (byte) 0);
            this.c0 = dl1Var2;
            cn.h3(dl1Var2, 300L);
            return;
        }
        this.Y.setText(xo6.M0(2131748543, null));
        yh1 yh1Var7 = this.Y;
        int i7 = l8c.j7;
        yh1Var7.setTag(Integer.valueOf(i7));
        n9c.X(this.Y, i7, null);
    }

    public final void k0(String str) {
        TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
        tLMethod_channels_checkUsername.username = str;
        tLMethod_channels_checkUsername.channel = pq7.v1(this.currentAccount).i1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_checkUsername, new eq0(this, str, tLMethod_channels_checkUsername, (byte) 14), 2);
    }

    public final void l0(TLRPC.Chat chat) {
        TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
        tLMethod_channels_updateUsername.channel = pq7.j1(chat);
        tLMethod_channels_updateUsername.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_channels_updateUsername, new cl1(this, (byte) 2), 64);
    }

    public final void m0(View view) {
        TLRPC.Chat currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xo6.M0(2131689472, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            efVar.X = cn.W2(xo6.a0("RevokeLinkAlert", null, 2131745580, pq7.v1(i).S2 + "/" + hh2.K(currentChannel, false), currentChannel.title));
        } else {
            efVar.X = cn.W2(xo6.a0("RevokeLinkAlertChannel", null, 2131745579, pq7.v1(i).S2 + "/" + hh2.K(currentChannel, false), currentChannel.title));
        }
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        alertDialog$Builder.j(xo6.M0(2131745582, null), new g31(this, currentChannel, (byte) 10));
        showDialog(efVar);
    }

    public final void n0(ef efVar) {
        this.v0 = false;
        this.u0 = false;
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        s0(false);
        efVar.dismiss();
    }

    public final void o0() {
        bl1 bl1Var = this.z0;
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
                    cn.D3(this.c);
                } else {
                    this.v0 = true;
                    cn.h3(bl1Var, 200L);
                    if (this.w.g()) {
                        this.u0 = true;
                    } else {
                        this.w0 = Integer.valueOf(pq7.v1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    }
                }
            }
        } else if (i == 1) {
            boolean z = this.e0;
            long j = this.m0;
            if (!z) {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = xo6.M0(2131752245, null);
                    ef efVar = alertDialog$Builder.a;
                    efVar.V = M0;
                    efVar.X = xo6.M0(2131752246, null);
                    alertDialog$Builder.j(xo6.M0(2131751964, null), null);
                    showDialog(efVar);
                    return;
                } else if (!this.d0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    cn.D3(this.Y);
                    return;
                } else {
                    cn.h3(bl1Var, 200L);
                    pq7 v1 = pq7.v1(this.currentAccount);
                    String str = this.b0;
                    bl1 bl1Var2 = new bl1(this, (byte) 3);
                    bl1 bl1Var3 = new bl1(this, (byte) 4);
                    TLMethod_channels_updateUsername tLMethod_channels_updateUsername = new TLMethod_channels_updateUsername();
                    long j2 = this.m0;
                    tLMethod_channels_updateUsername.channel = v1.i1(j2);
                    tLMethod_channels_updateUsername.username = str;
                    v1.getConnectionsManager().sendRequest(tLMethod_channels_updateUsername, new on7(v1, j2, str, bl1Var2, this, tLMethod_channels_updateUsername, bl1Var3), 64);
                }
            } else {
                dyc dycVar = this.x0;
                if (dycVar != null) {
                    dycVar.a(this, Long.valueOf(j));
                }
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new ep5(bundle), true);
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        jl1 jl1Var = this.c;
        if (jl1Var != null && jl1Var.e) {
            if (z) {
                jl1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        j38.f(this.currentAccount).b(this, j38.T);
        j38.f(this.currentAccount).b(this, j38.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            pq7 messagesController = getMessagesController();
            long j = this.m0;
            TLRPC.ChatFull O0 = messagesController.O0(j);
            if (O0 != null) {
                this.g0 = O0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                TLMethod_messages_getExportedChatInvites tLMethod_messages_getExportedChatInvites = new TLMethod_messages_getExportedChatInvites();
                tLMethod_messages_getExportedChatInvites.peer = getMessagesController().m1(-j);
                tLMethod_messages_getExportedChatInvites.admin_id = getMessagesController().t1(getUserConfig().f());
                tLMethod_messages_getExportedChatInvites.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_getExportedChatInvites, new cl1(this, (byte) 3));
            }
        }
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.a = this;
            m06Var.b = this;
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
        j38.f(this.currentAccount).n(this, j38.T);
        j38.f(this.currentAccount).n(this, j38.U);
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.c();
        }
        cn.C2(getParentActivity(), this.classGuid);
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.u();
        }
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        jl1 jl1Var = this.c;
        if (jl1Var != null) {
            jl1Var.v();
        }
        cn.Z2(getParentActivity(), this.classGuid);
        m06 m06Var = this.w;
        if (m06Var != null) {
            m06Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            tk4.g(e, true);
        }
        try {
            co6 co6Var = this.k0;
            if (co6Var != null && co6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(l8c.v0(null, l8c.b6, false));
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.l0 != 1) {
            this.c.requestFocus();
            jl1 jl1Var = this.c;
            a14 a14Var = jl1Var.a;
            a14Var.requestFocus();
            f14 f14Var = jl1Var.T;
            if (f14Var != null) {
                ((a52) ((fxd) f14Var).b).v(a14Var);
            } else {
                cn.I3(a14Var);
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
                hl1 hl1Var = this.h;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(hl1Var, property, 0.0f), ObjectAnimator.ofFloat(this.r, property, 1.0f));
            } else {
                if (this.h.getVisibility() != 0) {
                    this.h.setAlpha(0.0f);
                }
                this.h.setVisibility(0);
                AnimatorSet animatorSet3 = this.n;
                hl1 hl1Var2 = this.h;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(hl1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.r, property2, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new a8((byte) 12, this, z));
            this.n.start();
            return;
        }
        hl1 hl1Var3 = this.h;
        if (z) {
            hl1Var3.setAlpha(1.0f);
            this.h.setVisibility(4);
            this.r.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        hl1Var3.setAlpha(1.0f);
        this.h.setVisibility(0);
        this.r.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void q0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = xo6.M0(2131744282, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131744283, null);
        alertDialog$Builder.j(xo6.M0(2131742655, null), null);
        alertDialog$Builder.g(xo6.M0(2131744291, null), new af1(this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    public final void r0() {
        if (getParentActivity() == null) {
            return;
        }
        rh6 rh6Var = new rh6(2, this.currentAccount, null, getParentActivity(), this);
        rh6Var.p2 = true;
        rh6Var.B2 = new bl1(this, (byte) 2);
        showDialog(rh6Var);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            m06 m06Var = this.w;
            if (m06Var != null) {
                m06Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                jl1 jl1Var = this.c;
                if (jl1Var != null) {
                    jl1Var.setText(string);
                } else {
                    this.I = string;
                }
            }
        }
    }

    public final void s0(boolean z) {
        if (!z) {
            cn.r(this.z0);
        }
        y4b y4bVar = this.a;
        if (y4bVar != null) {
            y4bVar.b(z);
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            m06 m06Var = this.w;
            if (m06Var != null && (str = m06Var.f) != null) {
                bundle.putString("path", str);
            }
            jl1 jl1Var = this.c;
            if (jl1Var != null) {
                String obj = jl1Var.getText().toString();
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
            this.W.setText(xo6.M0(2131752476, null));
            s5c s5cVar = this.W;
            int i6 = l8c.j7;
            s5cVar.setTag(Integer.valueOf(i6));
            n9c.X(this.W.getTextView(), i6, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z = this.h0;
            co6 co6Var = this.k0;
            if (z) {
                co6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                co6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        } else {
            s5c s5cVar2 = this.W;
            int i7 = l8c.v6;
            s5cVar2.setTag(Integer.valueOf(i7));
            n9c.X(this.W.getTextView(), i7, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.M;
            s5c s5cVar3 = this.W;
            boolean z3 = this.e0;
            if (z2) {
                if (z3) {
                    i4 = 2131748275;
                } else {
                    i4 = 2131748272;
                }
                s5cVar3.setText(xo6.M0(i4, null));
                xr5 xr5Var = this.Z;
                if (this.e0) {
                    M02 = xo6.M0(2131752334, null);
                } else {
                    M02 = xo6.M0(2131752316, null);
                }
                xr5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131752256;
                } else {
                    i = 2131752191;
                }
                s5cVar3.setText(xo6.M0(i, null));
                xr5 xr5Var2 = this.Z;
                if (this.e0) {
                    M0 = xo6.M0(2131752334, null);
                } else {
                    M0 = xo6.M0(2131752316, null);
                }
                xr5Var2.setText(M0);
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
                M = cn.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            pi6 pi6Var = this.T;
            TLRPC.TL_chatInviteExported tL_chatInviteExported = this.g0;
            if (tL_chatInviteExported != null) {
                str = tL_chatInviteExported.link;
            }
            pi6Var.setLink(str);
            yh1 yh1Var = this.Y;
            if (!this.e0 && yh1Var.length() != 0) {
                i5 = 0;
            }
            yh1Var.setVisibility(i5);
        }
        this.U.a(!this.e0);
        this.V.a(this.e0);
        this.x.clearFocus();
        cn.x1(this.x);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void a0() {
    }
}
