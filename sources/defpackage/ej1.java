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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.RadialProgressView;
public final class ej1 extends e implements ss7, gr5 {
    public int A0;
    public TLRPC.FileLocation H;
    public String I;
    public LinearLayout J;
    public xi5 K;
    public EditTextBoldCursor L;
    public boolean M;
    public a79 N;
    public t1 O;
    public LinearLayout P;
    public LinearLayout Q;
    public LinearLayout R;
    public LinearLayout S;
    public w86 T;
    public g79 U;
    public g79 V;
    public hse W;
    public hse X;
    public wf1 Y;
    public xi5 Z;
    public soa a;
    public int a0;
    public l2a b;
    public String b0;
    public cj1 c;
    public p11 c0;
    public iga d;
    public boolean d0;
    public jd0 e;
    public boolean e0;
    public i91 f;
    public boolean f0;
    public kxb g0;
    public aj1 h;
    public boolean h0;
    public hse i0;
    public final ArrayList j0;
    public fe6 k0;
    public final int l0;
    public final long m0;
    public AnimatorSet n;
    public boolean n0;
    public final Boolean o0;
    public k1c p0;
    public k1c q0;
    public bj1 r;
    public dbd r0;
    public final nd0 s;
    public String s0;
    public double t0;
    public boolean u0;
    public boolean v0;
    public final hr5 w;
    public Integer w0;
    public EditTextBoldCursor x;
    public rjf x0;
    public TLRPC.FileLocation y;
    public bf y0;
    public final vi1 z0;

    public ej1(Bundle bundle) {
        super(bundle);
        this.j0 = new ArrayList();
        this.n0 = true;
        this.z0 = new vi1(this, (byte) 4);
        int i = bundle.getInt("step", 0);
        this.l0 = i;
        if (bundle.containsKey("forcePublic")) {
            this.o0 = Boolean.valueOf(bundle.getBoolean("forcePublic", false));
        }
        if (i == 0) {
            this.s = new nd0((wue) null);
            this.w = new hr5(1, true, true);
            ?? tLMethod = new TLMethod();
            tLMethod.username = "1";
            tLMethod.channel = new TLObject();
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new wi1(this, (byte) 2));
            return;
        }
        if (i == 1) {
            boolean z = bundle.getBoolean("canCreatePublic", true);
            this.n0 = z;
            this.e0 = !z;
            if (!z && !this.h0) {
                this.h0 = true;
                t0();
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(new TLMethod<>(), new wi1(this, (byte) 0));
            }
        }
        this.m0 = bundle.getLong("chat_id", 0L);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void D(k1c k1cVar, k1c k1cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, dbd dbdVar) {
        pm.h3(new ui1(this, k1cVar, k1cVar2, dbdVar, str, d, photoSize2, photoSize, (byte) 0));
    }

    @Override
    public final void M(float f) {
        bj1 bj1Var = this.r;
        if (bj1Var == null) {
            return;
        }
        bj1Var.setProgress(f);
    }

    @Override
    public final void V(boolean z, boolean z2) {
        bj1 bj1Var = this.r;
        if (bj1Var == null) {
            return;
        }
        bj1Var.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ave.O7));
        hashSet.add(Integer.valueOf(ave.N7));
        hashSet.add(Integer.valueOf(ave.M7));
        hashSet.add(Integer.valueOf(ave.L7));
        hashSet.add(Integer.valueOf(ave.K7));
        hashSet.add(Integer.valueOf(ave.J7));
        hashSet.add(Integer.valueOf(ave.I7));
        hashSet.add(Integer.valueOf(ave.D7));
        hashSet.add(Integer.valueOf(ave.s6));
        hashSet.add(Integer.valueOf(ave.t6));
        hashSet.add(Integer.valueOf(ave.b7));
        hashSet.add(Integer.valueOf(ave.a7));
        hashSet.add(Integer.valueOf(ave.F6));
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
        cj1 cj1Var;
        final ej1 ej1Var = this;
        cj1 cj1Var2 = ej1Var.c;
        if (cj1Var2 != null) {
            cj1Var2.q();
        }
        boolean z2 = true;
        ej1Var.setHasOwnBackground(true);
        ej1Var.simpleActionBar.setBackButtonImage(2131231249);
        ej1Var.simpleActionBar.setActionBarMenuOnItemClick(new u8(ej1Var, (byte) 23));
        poa poaVar = ej1Var.simpleActionBar;
        int i11 = ej1Var.l0;
        if (i11 == 0) {
            i = 2131751676;
        } else if (ej1Var.x0 == null) {
            i = 2131747786;
        } else {
            i = 2131751277;
        }
        ej1Var.a = poaVar.D(1, rf6.M0(i, null), null, null);
        t1 t1Var = new t1(context, (byte) 12);
        ej1Var.O = t1Var;
        t1Var.setOrientation(1);
        l2a l2aVar = new l2a(context, ej1Var.O, ej1Var.resourceProvider, false);
        ej1Var.b = l2aVar;
        l2aVar.setFillViewport(true);
        ej1Var.b.setDrawBackground(true);
        ej1Var.b.setOverScrollMode(0);
        ej1Var.b.addView(ej1Var.O, new FrameLayout.LayoutParams(-1, -2));
        if (i11 == 0) {
            ej1Var.simpleActionBar.setTitle(rf6.M0(2131747887, null));
            oz0 oz0Var = new oz0(ej1Var, context, (byte) 1);
            oz0Var.setOnTouchListener(new s8((byte) 24));
            oz0Var.addView(ej1Var.b, g2i.g());
            ej1Var.fragmentView = oz0Var;
            FrameLayout frameLayout = new FrameLayout(context);
            ej1Var.O.addView(frameLayout, g2i.o(-1, -2));
            jd0 jd0Var = new jd0((byte) 2, context, ej1Var);
            ej1Var.e = jd0Var;
            jd0Var.setRoundRadius(pm.M(32.0f));
            nd0 nd0Var = ej1Var.s;
            nd0Var.j(5L, null, null, null);
            ej1Var.e.setImageDrawable(nd0Var);
            jd0 jd0Var2 = ej1Var.e;
            boolean z3 = rf6.a0;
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
            frameLayout.addView(jd0Var2, g2i.d(64, 64.0f, i12, f, 12.0f, f2, 12.0f));
            Paint paint = new Paint(1);
            paint.setColor(1426063360);
            i91 i91Var = new i91(ej1Var, context, paint, (byte) 1);
            ej1Var.f = i91Var;
            i91Var.setContentDescription(rf6.M0(2131752136, null));
            i91 i91Var2 = ej1Var.f;
            boolean z4 = rf6.a0;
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
            frameLayout.addView(i91Var2, g2i.d(64, 64.0f, i13, f3, 12.0f, f4, 12.0f));
            ej1Var.f.setOnClickListener(new yi1(ej1Var, (byte) 1));
            ej1Var.N = new a79(2131623959, pm.M(60.0f), pm.M(60.0f), false, null);
            aj1 aj1Var = new aj1((byte) 0, context, ej1Var);
            ej1Var.h = aj1Var;
            aj1Var.setScaleType(ImageView.ScaleType.CENTER);
            ej1Var.h.setAnimation(ej1Var.N);
            ej1Var.h.setEnabled(false);
            ej1Var.h.setClickable(false);
            ej1Var.h.setPadding(pm.M(0.0f), 0, 0, pm.M(1.0f));
            aj1 aj1Var2 = ej1Var.h;
            boolean z5 = rf6.a0;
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
            frameLayout.addView(aj1Var2, g2i.d(64, 64.0f, i14, f5, 12.0f, f6, 12.0f));
            bj1 bj1Var = new bj1(ej1Var, context, (byte) 0);
            ej1Var.r = bj1Var;
            bj1Var.setSize(pm.M(30.0f));
            ej1Var.r.setProgressColor(-1);
            ej1Var.r.setNoProgress(false);
            bj1 bj1Var2 = ej1Var.r;
            boolean z6 = rf6.a0;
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
            frameLayout.addView(bj1Var2, g2i.d(64, 64.0f, i15, f7, 12.0f, f8, 12.0f));
            ej1Var.p0(false, false);
            cj1 cj1Var3 = new cj1(context, oz0Var, ej1Var, 0, false, null, (byte) 0);
            ej1Var = ej1Var;
            ej1Var.c = cj1Var3;
            cj1Var3.N = true;
            cj1Var3.setHint(rf6.M0(2131751047, null));
            String str = ej1Var.I;
            if (str != null) {
                ej1Var.c.setText(str);
                ej1Var.I = null;
            }
            ej1Var.c.setFilters(new InputFilter[]{new InputFilter.LengthFilter(100)});
            ej1Var.c.getEditText().setSingleLine(true);
            ej1Var.c.getEditText().setImeOptions(5);
            ej1Var.c.getEditText().setOnEditorActionListener(new TextView.OnEditorActionListener(ej1Var) {
                public final ej1 b;

                {
                    this.b = ej1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
                    byte b = r2;
                    ej1 ej1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i16 != 5 || TextUtils.isEmpty(ej1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            ej1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i16 != 6) {
                                return false;
                            }
                            ej1Var2.o0();
                            return true;
                    }
                }
            });
            ej1Var.c.getEditText().addTextChangedListener(new dj1(ej1Var, (byte) 0));
            cj1 cj1Var4 = ej1Var.c;
            boolean z7 = rf6.a0;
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
            frameLayout.addView(cj1Var4, g2i.d(-1, -2.0f, 16, f9, 0.0f, f10, 0.0f));
            ej1Var.O.addView(new iga(context, (dd8) null), g2i.o(-1, -2));
            FrameLayout frameLayout2 = new FrameLayout(context);
            ej1Var.O.addView(frameLayout2, g2i.o(-1, -2));
            EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
            ej1Var.x = editTextBoldCursor;
            editTextBoldCursor.setTextSize(1, 16.0f);
            bwe.D(ej1Var.x, ave.B6, null);
            EditTextBoldCursor editTextBoldCursor2 = ej1Var.x;
            int i16 = ave.A6;
            bwe.X(editTextBoldCursor2, i16, null);
            ej1Var.x.setBackgroundDrawable(null);
            ej1Var.x.setPadding(0, 0, 0, pm.M(6.0f));
            EditTextBoldCursor editTextBoldCursor3 = ej1Var.x;
            if (rf6.a0) {
                i10 = 5;
            } else {
                i10 = 3;
            }
            editTextBoldCursor3.setGravity(i10);
            ej1Var.x.setInputType(180225);
            ej1Var.x.setImeOptions(6);
            ej1Var.x.setFilters(new InputFilter[]{new InputFilter.LengthFilter(120)});
            ej1Var.x.setHint(rf6.M0(2131751382, null));
            bwe.v(ej1Var.x, i16, null);
            ej1Var.x.setCursorSize(pm.M(20.0f));
            ej1Var.x.setCursorWidth(1.5f);
            frameLayout2.addView(ej1Var.x, g2i.d(-1, -2.0f, 48, 21.0f, 15.0f, 21.0f, 9.0f));
            ej1Var.x.setOnEditorActionListener(new TextView.OnEditorActionListener(ej1Var) {
                public final ej1 b;

                {
                    this.b = ej1Var;
                }

                @Override
                public final boolean onEditorAction(TextView textView, int i162, KeyEvent keyEvent) {
                    byte b = r2;
                    ej1 ej1Var2 = this.b;
                    switch (b) {
                        case 0:
                            if (i162 != 5 || TextUtils.isEmpty(ej1Var2.c.getEditText().getText())) {
                                return false;
                            }
                            ej1Var2.x.requestFocus();
                            return true;
                        default:
                            if (i162 != 6) {
                                return false;
                            }
                            ej1Var2.o0();
                            return true;
                    }
                }
            });
            hse hseVar = new hse(context, ej1Var.resourceProvider);
            ej1Var.X = hseVar;
            hseVar.setText(rf6.M0(2131751385, null));
            ej1Var.O.addView(ej1Var.X, g2i.o(-1, -2));
            soa soaVar = ej1Var.a;
            if (soaVar != null && i11 == 0 && (cj1Var = ej1Var.c) != null) {
                if (cj1Var.a.length() <= 0) {
                    z2 = false;
                }
                soaVar.a(z2, false);
            }
        } else if (i11 == 1) {
            FrameLayout frameLayout3 = new FrameLayout(context);
            frameLayout3.addView(ej1Var.b, g2i.g());
            ej1Var.fragmentView = frameLayout3;
            gg7 messagesController = ej1Var.getMessagesController();
            long j = ej1Var.m0;
            iqb O0 = messagesController.O0(Long.valueOf(j));
            if (O0 != null && (!gd2.T(O0) || gd2.n0(O0))) {
                z = true;
            } else {
                z = false;
            }
            ej1Var.M = z;
            poa poaVar2 = ej1Var.simpleActionBar;
            if (z) {
                i2 = 2131749042;
            } else {
                i2 = 2131752222;
            }
            poaVar2.setTitle(rf6.M0(i2, null));
            xi5 xi5Var = new xi5(context, 23);
            ej1Var.K = xi5Var;
            xi5Var.setHeight(46);
            xi5 xi5Var2 = ej1Var.K;
            if (ej1Var.M) {
                i3 = 2131749033;
            } else {
                i3 = 2131752200;
            }
            xi5Var2.setText(rf6.M0(i3, null));
            ej1Var.O.addView(ej1Var.K);
            LinearLayout linearLayout = new LinearLayout(context);
            ej1Var.J = linearLayout;
            linearLayout.setOrientation(1);
            ej1Var.O.addView(ej1Var.J, g2i.o(-1, -2));
            ej1Var.U = new g79(context, false);
            Boolean bool = ej1Var.o0;
            if (bool != null && !bool.booleanValue()) {
                ej1Var.e0 = true;
            }
            boolean z8 = ej1Var.M;
            g79 g79Var = ej1Var.U;
            if (z8) {
                g79Var.b(rf6.M0(2131748244, null), rf6.M0(2131748243, null), false, !ej1Var.e0);
            } else {
                g79Var.b(rf6.M0(2131752247, null), rf6.M0(2131752244, null), false, !ej1Var.e0);
            }
            ej1Var.U.setOnClickListener(new yi1(ej1Var, (byte) 2));
            if (bool == null || bool.booleanValue()) {
                ej1Var.J.addView(ej1Var.U, g2i.o(-1, -2));
            }
            ej1Var.V = new g79(context, false);
            if (bool != null && bool.booleanValue()) {
                ej1Var.e0 = false;
            }
            boolean z9 = ej1Var.M;
            g79 g79Var2 = ej1Var.V;
            if (z9) {
                g79Var2.b(rf6.M0(2131748247, null), rf6.M0(2131748246, null), false, ej1Var.e0);
            } else {
                g79Var2.b(rf6.M0(2131752258, null), rf6.M0(2131752257, null), false, ej1Var.e0);
            }
            ej1Var.V.setOnClickListener(new yi1(ej1Var, (byte) 3));
            if (bool == null || !bool.booleanValue()) {
                ej1Var.J.addView(ej1Var.V, g2i.o(-1, -2));
            }
            iga igaVar = new iga(context, (dd8) null);
            ej1Var.d = igaVar;
            ej1Var.O.addView(igaVar, g2i.o(-1, -2));
            LinearLayout linearLayout2 = new LinearLayout(context);
            ej1Var.Q = linearLayout2;
            linearLayout2.setOrientation(1);
            ej1Var.O.addView(ej1Var.Q, g2i.o(-1, -2));
            xi5 xi5Var3 = new xi5(context, 23);
            ej1Var.Z = xi5Var3;
            ej1Var.Q.addView(xi5Var3);
            LinearLayout linearLayout3 = new LinearLayout(context);
            ej1Var.R = linearLayout3;
            linearLayout3.setOrientation(0);
            ej1Var.Q.addView(ej1Var.R, g2i.k(23.0f, 7.0f, 23.0f, 0.0f, -1, 36));
            EditTextBoldCursor editTextBoldCursor4 = new EditTextBoldCursor(context);
            ej1Var.L = editTextBoldCursor4;
            editTextBoldCursor4.setText(gg7.w1(ej1Var.currentAccount).S2 + "/");
            ej1Var.L.setTextSize(1, 18.0f);
            EditTextBoldCursor editTextBoldCursor5 = ej1Var.L;
            int i17 = ave.B6;
            bwe.D(editTextBoldCursor5, i17, null);
            EditTextBoldCursor editTextBoldCursor6 = ej1Var.L;
            int i18 = ave.A6;
            bwe.X(editTextBoldCursor6, i18, null);
            ej1Var.L.setMaxLines(1);
            ej1Var.L.setLines(1);
            ej1Var.L.setEnabled(false);
            ej1Var.L.setBackgroundDrawable(null);
            ej1Var.L.setPadding(0, 0, 0, 0);
            ej1Var.L.setSingleLine(true);
            ej1Var.L.setInputType(163840);
            ej1Var.L.setImeOptions(6);
            ej1Var.R.addView(ej1Var.L, g2i.o(-2, 36));
            EditTextBoldCursor editTextBoldCursor7 = new EditTextBoldCursor(context);
            ej1Var.x = editTextBoldCursor7;
            editTextBoldCursor7.setTextSize(1, 18.0f);
            bwe.D(ej1Var.x, i17, null);
            bwe.X(ej1Var.x, i18, null);
            ej1Var.x.setMaxLines(1);
            ej1Var.x.setLines(1);
            ej1Var.x.setBackgroundDrawable(null);
            ej1Var.x.setPadding(0, 0, 0, 0);
            ej1Var.x.setSingleLine(true);
            ej1Var.x.setInputType(163872);
            ej1Var.x.setImeOptions(6);
            ej1Var.x.setHint(rf6.M0(2131752190, null));
            bwe.v(ej1Var.x, i18, null);
            ej1Var.x.setCursorSize(pm.M(20.0f));
            ej1Var.x.setCursorWidth(1.5f);
            ej1Var.R.addView(ej1Var.x, g2i.o(-1, 36));
            ej1Var.x.addTextChangedListener(new dj1(ej1Var, (byte) 1));
            LinearLayout linearLayout4 = new LinearLayout(context);
            ej1Var.S = linearLayout4;
            linearLayout4.setOrientation(1);
            ej1Var.Q.addView(ej1Var.S, g2i.o(-1, -2));
            w86 w86Var = new w86(context, ej1Var, null, true, gd2.T(ej1Var.getMessagesController().O0(Long.valueOf(j))));
            ej1Var.T = w86Var;
            w86Var.b(true);
            ej1Var.T.e(0, null, false);
            ej1Var.S.addView(ej1Var.T);
            wf1 wf1Var = new wf1((byte) 1, context, ej1Var);
            ej1Var.Y = wf1Var;
            bwe.G(wf1Var, ave.D6, null);
            bwe.C(ej1Var.Y, ave.E6, null);
            ej1Var.Y.setTextSize(1, 15.0f);
            wf1 wf1Var2 = ej1Var.Y;
            if (rf6.a0) {
                i4 = 5;
            } else {
                i4 = 3;
            }
            wf1Var2.setGravity(i4);
            ej1Var.Y.setVisibility(8);
            ej1Var.Y.setPadding(pm.M(3.0f), 0, pm.M(3.0f), 0);
            LinearLayout linearLayout5 = ej1Var.Q;
            wf1 wf1Var3 = ej1Var.Y;
            if (rf6.a0) {
                i5 = 5;
            } else {
                i5 = 3;
            }
            linearLayout5.addView(wf1Var3, g2i.t(-2, -2, i5, 20, 3, 20, 7));
            hse hseVar2 = new hse(context, ej1Var.resourceProvider);
            ej1Var.W = hseVar2;
            ej1Var.O.addView(hseVar2, g2i.o(-1, -2));
            fe6 fe6Var = new fe6(context);
            ej1Var.k0 = fe6Var;
            ej1Var.O.addView(fe6Var, g2i.o(-1, -2));
            LinearLayout linearLayout6 = new LinearLayout(context);
            ej1Var.P = linearLayout6;
            linearLayout6.setOrientation(1);
            ej1Var.O.addView(ej1Var.P, g2i.o(-1, -2));
            hse hseVar3 = new hse(context, ej1Var.resourceProvider);
            ej1Var.i0 = hseVar3;
            ej1Var.O.addView(hseVar3, g2i.o(-1, -2));
            ej1Var.t0();
        }
        return ej1Var.fragmentView;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.U) {
            bf bfVar = this.y0;
            if (bfVar != null) {
                try {
                    bfVar.dismiss();
                    this.y0 = null;
                } catch (Exception e) {
                    qe4.g(e, true);
                }
            }
            s0(false);
            this.v0 = false;
        } else if (i == ws7.T) {
            bf bfVar2 = this.y0;
            if (bfVar2 != null) {
                try {
                    bfVar2.dismiss();
                    this.y0 = null;
                } catch (Exception e2) {
                    qe4.g(e2, true);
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
                gg7.w1(this.currentAccount).z(longValue, null, this.p0, this.q0, this.r0, this.t0, this.s0, this.y, this.H, null);
            }
            ej1 ej1Var = new ej1(bundle);
            ej1Var.x0 = this.x0;
            presentFragment(ej1Var, true);
        }
    }

    @Override
    public final void dismissCurrentDialog() {
        hr5 hr5Var = this.w;
        if (hr5Var != null && hr5Var.f(this.visibleDialog)) {
            return;
        }
        super.dismissCurrentDialog();
    }

    @Override
    public final boolean dismissDialogOnPause(Dialog dialog) {
        hr5 hr5Var = this.w;
        if ((hr5Var == null || dialog != hr5Var.c) && super.dismissDialogOnPause(dialog)) {
            return true;
        }
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    @Override
    public final li8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return this.c.getText().toString();
    }

    @Override
    public final l2a getScrollViewForSimpleGlass() {
        return this.b;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        ArrayList arrayList = new ArrayList();
        cj1 cj1Var = this.c;
        int i = ave.e6;
        arrayList.add(new dwe(cj1Var, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        cj1 cj1Var2 = this.c;
        int i2 = ave.f6;
        arrayList.add(new dwe(cj1Var2, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        arrayList.add(new dwe(this.x, 32, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i));
        arrayList.add(new dwe(this.x, 65568, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i2));
        LinearLayout linearLayout = this.S;
        int i3 = ave.c6;
        arrayList.add(new dwe(linearLayout, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.k0, 0, new Class[]{fe6.class}, new String[]{"progressBar"}, (Drawable[]) null, (cwe) null, ave.b6));
        arrayList.add(new dwe(this.U, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        arrayList.add(new dwe(this.V, 4096, (Class[]) null, (Paint) null, (Drawable[]) null, (cwe) null, i3));
        return arrayList;
    }

    public final void i0() {
        int v0 = ave.v0(null, ave.I7, false);
        int v02 = ave.v0(null, ave.J7, false);
        int v03 = ave.v0(null, ave.K7, false);
        int v04 = ave.v0(null, ave.L7, false);
        int v05 = ave.v0(null, ave.M7, false);
        int v06 = ave.v0(null, ave.N7, false);
        int v07 = ave.v0(null, ave.O7, false) + ((v06 + ((v05 + ((v04 + ((v03 + ((v02 + ((v0 + (ave.v0(null, ave.D7, false) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
        if (v07 != this.A0) {
            this.A0 = v07;
            LinearLayout linearLayout = this.P;
            if (linearLayout != null) {
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = this.P.getChildAt(i);
                    if (childAt instanceof nb) {
                        nb nbVar = (nb) childAt;
                        nbVar.d.o(nbVar.f);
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
        p11 p11Var = this.c0;
        if (p11Var != null) {
            pm.r(p11Var);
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
                        this.Y.setText(rf6.M0(2131748541, null));
                        wf1 wf1Var = this.Y;
                        int i2 = ave.j7;
                        wf1Var.setTag(Integer.valueOf(i2));
                        bwe.X(this.Y, i2, null);
                        return;
                    } else if ((charAt < '0' || charAt > '9') && ((charAt < 'a' || charAt > 'z') && ((charAt < 'A' || charAt > 'Z') && charAt != '_'))) {
                        this.Y.setText(rf6.M0(2131748545, null));
                        wf1 wf1Var2 = this.Y;
                        int i3 = ave.j7;
                        wf1Var2.setTag(Integer.valueOf(i3));
                        bwe.X(this.Y, i3, null);
                        return;
                    }
                }
            } else {
                this.Y.setText(rf6.M0(2131748545, null));
                wf1 wf1Var3 = this.Y;
                int i4 = ave.j7;
                wf1Var3.setTag(Integer.valueOf(i4));
                bwe.X(this.Y, i4, null);
                return;
            }
        }
        if (str != null && str.length() >= 4) {
            int length = str.length();
            wf1 wf1Var4 = this.Y;
            if (length > 32) {
                wf1Var4.setText(rf6.M0(2131748544, null));
                wf1 wf1Var5 = this.Y;
                int i5 = ave.j7;
                wf1Var5.setTag(Integer.valueOf(i5));
                bwe.X(this.Y, i5, null);
                return;
            }
            wf1Var4.setText(rf6.M0(2131748558, null));
            wf1 wf1Var6 = this.Y;
            int i6 = ave.z6;
            wf1Var6.setTag(Integer.valueOf(i6));
            bwe.X(this.Y, i6, null);
            this.b0 = str;
            p11 p11Var2 = new p11(this, str, (byte) 29);
            this.c0 = p11Var2;
            pm.i3(p11Var2, 300L);
            return;
        }
        this.Y.setText(rf6.M0(2131748543, null));
        wf1 wf1Var7 = this.Y;
        int i7 = ave.j7;
        wf1Var7.setTag(Integer.valueOf(i7));
        bwe.X(this.Y, i7, null);
    }

    public final void k0(String str) {
        ?? tLMethod = new TLMethod();
        tLMethod.username = str;
        tLMethod.channel = gg7.w1(this.currentAccount).j1(this.m0);
        this.a0 = ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new wo0(this, str, (Object) tLMethod, (byte) 14), 2);
    }

    public final void l0(iqb iqbVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.channel = gg7.k1(iqbVar);
        tLMethod.username = "";
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new wi1(this, (byte) 1), 64);
    }

    public final void m0(View view) {
        iqb currentChannel = ((nb) view.getParent()).getCurrentChannel();
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131689472, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        boolean z = currentChannel.megagroup;
        int i = this.currentAccount;
        if (z) {
            bfVar.X = pm.X2(rf6.a0("RevokeLinkAlert", null, 2131745550, gg7.w1(i).S2 + "/" + gd2.K(false, currentChannel), currentChannel.title));
        } else {
            bfVar.X = pm.X2(rf6.a0("RevokeLinkAlertChannel", null, 2131745549, gg7.w1(i).S2 + "/" + gd2.K(false, currentChannel), currentChannel.title));
        }
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        alertDialog$Builder.j(rf6.M0(2131745552, null), new o11(this, currentChannel, (byte) 10));
        showDialog(bfVar);
    }

    public final void n0(bf bfVar) {
        this.v0 = false;
        this.u0 = false;
        if (this.w0 != null) {
            ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.w0.intValue(), true);
            this.w0 = null;
        }
        s0(false);
        bfVar.dismiss();
    }

    public final void o0() {
        vi1 vi1Var = this.z0;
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
                    pm.E3(this.c);
                } else {
                    this.v0 = true;
                    pm.i3(vi1Var, 200L);
                    if (this.w.g()) {
                        this.u0 = true;
                    } else {
                        this.w0 = Integer.valueOf(gg7.w1(this.currentAccount).S(this.c.getText().toString(), new ArrayList(), this.x.getText().toString(), 2, false, null, null, -1, this));
                    }
                }
            }
        } else if (i == 1) {
            boolean z = this.e0;
            long j = this.m0;
            if (!z) {
                if (this.x.length() == 0) {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
                    String M0 = rf6.M0(2131752245, null);
                    bf bfVar = alertDialog$Builder.a;
                    bfVar.V = M0;
                    bfVar.X = rf6.M0(2131752246, null);
                    alertDialog$Builder.j(rf6.M0(2131751964, null), null);
                    showDialog(bfVar);
                    return;
                } else if (!this.d0) {
                    Vibrator vibrator2 = (Vibrator) getParentActivity().getSystemService("vibrator");
                    if (vibrator2 != null) {
                        vibrator2.vibrate(200L);
                    }
                    pm.E3(this.Y);
                    return;
                } else {
                    pm.i3(vi1Var, 200L);
                    gg7 w1 = gg7.w1(this.currentAccount);
                    String str = this.b0;
                    vi1 vi1Var2 = new vi1(this, (byte) 2);
                    vi1 vi1Var3 = new vi1(this, (byte) 3);
                    ?? tLMethod = new TLMethod();
                    long j2 = this.m0;
                    tLMethod.channel = w1.j1(j2);
                    tLMethod.username = str;
                    w1.getConnectionsManager().sendRequest(tLMethod, new na7(w1, j2, str, vi1Var2, this, (b4e) tLMethod, vi1Var3), 64);
                }
            } else {
                rjf rjfVar = this.x0;
                if (rjfVar != null) {
                    rjfVar.a(this, Long.valueOf(j));
                }
            }
            if (this.x0 == null) {
                Bundle bundle = new Bundle();
                bundle.putInt("step", 2);
                bundle.putLong("chatId", j);
                bundle.putInt("chatType", 2);
                presentFragment(new mg5(bundle), true);
            }
        }
    }

    @Override
    public final void onActivityResultFragment(int i, int i2, Intent intent) {
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.h(i, i2, intent);
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        cj1 cj1Var = this.c;
        if (cj1Var != null && cj1Var.e) {
            if (z) {
                cj1Var.m(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        ws7.f(this.currentAccount).b(this, ws7.T);
        ws7.f(this.currentAccount).b(this, ws7.U);
        if (this.l0 == 1 && !this.f0 && this.g0 == null) {
            gg7 messagesController = getMessagesController();
            long j = this.m0;
            lqb P0 = messagesController.P0(j);
            if (P0 != null) {
                this.g0 = P0.exported_invite;
            }
            if (this.g0 == null) {
                this.f0 = true;
                ?? tLMethod = new TLMethod();
                tLMethod.peer = getMessagesController().n1(-j);
                tLMethod.admin_id = getMessagesController().u1(getUserConfig().f());
                tLMethod.limit = 1;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new wi1(this, (byte) 3));
            }
        }
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.a = this;
            hr5Var.b = this;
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
        ws7.f(this.currentAccount).n(this, ws7.T);
        ws7.f(this.currentAccount).n(this, ws7.U);
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.c();
        }
        pm.C2(getParentActivity(), this.classGuid);
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.q();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.u();
        }
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.i();
        }
    }

    @Override
    public final void onRequestPermissionsResultFragment(int i, String[] strArr, int[] iArr) {
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.j(i, strArr, iArr);
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        cj1 cj1Var = this.c;
        if (cj1Var != null) {
            cj1Var.v();
        }
        pm.a3(getParentActivity(), this.classGuid);
        hr5 hr5Var = this.w;
        if (hr5Var != null) {
            hr5Var.k();
        }
    }

    @Override
    public final void onThemeColorsChanged() {
        try {
            super.onThemeColorsChanged();
            i0();
        } catch (Exception e) {
            qe4.g(e, true);
        }
        try {
            fe6 fe6Var = this.k0;
            if (fe6Var != null && fe6Var.getChildCount() > 0 && (this.k0.getChildAt(0) instanceof RadialProgressView)) {
                ((RadialProgressView) this.k0.getChildAt(0)).setProgressColor(ave.v0(null, ave.b6, false));
            }
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }

    @Override
    public final void onTransitionAnimationEnd(boolean z, boolean z2) {
        if (z && this.l0 != 1) {
            this.c.requestFocus();
            cj1 cj1Var = this.c;
            dw3 dw3Var = cj1Var.a;
            dw3Var.requestFocus();
            iw3 iw3Var = cj1Var.T;
            if (iw3Var != null) {
                ((s12) ((jt2) iw3Var).b).v(dw3Var);
            } else {
                pm.J3(dw3Var);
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
                aj1 aj1Var = this.h;
                Property property = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(aj1Var, property, 0.0f), ObjectAnimator.ofFloat(this.r, property, 1.0f));
            } else {
                if (this.h.getVisibility() != 0) {
                    this.h.setAlpha(0.0f);
                }
                this.h.setVisibility(0);
                AnimatorSet animatorSet3 = this.n;
                aj1 aj1Var2 = this.h;
                Property property2 = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(aj1Var2, property2, 1.0f), ObjectAnimator.ofFloat(this.r, property2, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new a8(this, z, (byte) 12));
            this.n.start();
            return;
        }
        aj1 aj1Var3 = this.h;
        if (z) {
            aj1Var3.setAlpha(1.0f);
            this.h.setVisibility(4);
            this.r.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        aj1Var3.setAlpha(1.0f);
        this.h.setVisibility(0);
        this.r.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void q0() {
        if (this.y0 != null) {
            return;
        }
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getParentActivity());
        String M0 = rf6.M0(2131744250, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = rf6.M0(2131744251, null);
        alertDialog$Builder.j(rf6.M0(2131742621, null), null);
        alertDialog$Builder.g(rf6.M0(2131744259, null), new xc1(this, (byte) 4));
        this.y0 = alertDialog$Builder.o();
    }

    public final void r0() {
        if (getParentActivity() == null) {
            return;
        }
        z76 z76Var = new z76(2, this.currentAccount, null, getParentActivity(), this);
        z76Var.p2 = true;
        z76Var.B2 = new vi1(this, (byte) 1);
        showDialog(z76Var);
    }

    @Override
    public final void restoreSelfArgs(Bundle bundle) {
        if (this.l0 == 0) {
            hr5 hr5Var = this.w;
            if (hr5Var != null) {
                hr5Var.f = bundle.getString("path");
            }
            String string = bundle.getString("nameTextView");
            if (string != null) {
                cj1 cj1Var = this.c;
                if (cj1Var != null) {
                    cj1Var.setText(string);
                } else {
                    this.I = string;
                }
            }
        }
    }

    public final void s0(boolean z) {
        if (!z) {
            pm.r(this.z0);
        }
        soa soaVar = this.a;
        if (soaVar != null) {
            soaVar.b(z);
        }
    }

    @Override
    public final void saveSelfArgs(Bundle bundle) {
        String str;
        if (this.l0 == 0) {
            hr5 hr5Var = this.w;
            if (hr5Var != null && (str = hr5Var.f) != null) {
                bundle.putString("path", str);
            }
            cj1 cj1Var = this.c;
            if (cj1Var != null) {
                String obj = cj1Var.getText().toString();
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
            this.W.setText(rf6.M0(2131752476, null));
            hse hseVar = this.W;
            int i6 = ave.j7;
            hseVar.setTag(Integer.valueOf(i6));
            bwe.X(this.W.getTextView(), i6, null);
            this.Q.setVisibility(8);
            this.d.setVisibility(8);
            boolean z = this.h0;
            fe6 fe6Var = this.k0;
            if (z) {
                fe6Var.setVisibility(0);
                this.P.setVisibility(8);
                this.i0.setVisibility(8);
            } else {
                fe6Var.setVisibility(8);
                this.P.setVisibility(0);
                this.i0.setVisibility(0);
            }
        } else {
            hse hseVar2 = this.W;
            int i7 = ave.v6;
            hseVar2.setTag(Integer.valueOf(i7));
            bwe.X(this.W.getTextView(), i7, null);
            this.d.setVisibility(0);
            this.i0.setVisibility(8);
            this.P.setVisibility(8);
            this.Q.setVisibility(0);
            this.k0.setVisibility(8);
            boolean z2 = this.M;
            hse hseVar3 = this.W;
            boolean z3 = this.e0;
            if (z2) {
                if (z3) {
                    i4 = 2131748245;
                } else {
                    i4 = 2131748242;
                }
                hseVar3.setText(rf6.M0(i4, null));
                xi5 xi5Var = this.Z;
                if (this.e0) {
                    M02 = rf6.M0(2131752334, null);
                } else {
                    M02 = rf6.M0(2131752316, null);
                }
                xi5Var.setText(M02);
            } else {
                if (z3) {
                    i = 2131752256;
                } else {
                    i = 2131752191;
                }
                hseVar3.setText(rf6.M0(i, null));
                xi5 xi5Var2 = this.Z;
                if (this.e0) {
                    M0 = rf6.M0(2131752334, null);
                } else {
                    M0 = rf6.M0(2131752316, null);
                }
                xi5Var2.setText(M0);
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
                M = pm.M(7.0f);
            }
            linearLayout3.setPadding(0, 0, 0, M);
            w86 w86Var = this.T;
            kxb kxbVar = this.g0;
            if (kxbVar != null) {
                str = kxbVar.link;
            }
            w86Var.setLink(str);
            wf1 wf1Var = this.Y;
            if (!this.e0 && wf1Var.length() != 0) {
                i5 = 0;
            }
            wf1Var.setVisibility(i5);
        }
        this.U.a(!this.e0);
        this.V.a(this.e0);
        this.x.clearFocus();
        pm.x1(this.x);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void b0() {
    }
}
