package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.graphics.Paint;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Property;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class iw2 extends e implements zu7, lt5 {
    public gtb E;
    public gw2 F;
    public gtb G;
    public gi7 H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public String O;
    public hw2 P;
    public final mt5 Q;
    public TLRPC.FileLocation R;
    public byte S;
    public byte T;
    public TLRPC.Photo U;
    public lf0 V;
    public FrameLayout W;
    public gic X;
    public boolean Y;
    public boolean Z;
    public aua a;
    public pa7 a0;
    public lw3 b;
    public lw3 c;
    public lw3 d;
    public lf0 e;
    public TextView f;
    public TextView h;
    public zc0 n;
    public final iwb r;
    public RadialProgressView s;
    public k91 w;
    public AnimatorSet x;
    public gtb y;

    public iw2(Bundle bundle, iwb iwbVar) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.r = iwbVar;
        this.Q = new mt5(0, true, true);
    }

    @Override
    public final void J(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.T = this.S;
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void U() {
        bm.f3(new wv2(this, (byte) 0));
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        bm.f3(new Runnable() {
            @Override
            public final void run() {
                iw2.this.f0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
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
        hashSet.add(Integer.valueOf(nwb.l6));
        hashSet.add(Integer.valueOf(nwb.k6));
        hashSet.add(Integer.valueOf(nwb.H6));
        hashSet.add(Integer.valueOf(nwb.t8));
        hashSet.add(Integer.valueOf(nwb.A8));
    }

    public final String b0() {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
            return X1.phone;
        }
        return this.M;
    }

    public final void c0(TL_account.TL_birthday tL_birthday) {
        TLRPC.TL_users_suggestBirthday tL_users_suggestBirthday = new TLRPC.TL_users_suggestBirthday();
        tL_users_suggestBirthday.id = getMessagesController().o1(this.I);
        tL_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_suggestBirthday, new tf(this, (byte) 15));
    }

    @Override
    public final View createView(Context context) {
        int i;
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
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231246);
        boolean z = this.J;
        xta xtaVar = this.simpleActionBar;
        if (z) {
            xtaVar.setTitle(kh6.M0(2131748018, null));
        } else {
            xtaVar.setTitle(kh6.M0(2131751240, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new ew2(this));
        xta xtaVar2 = this.simpleActionBar;
        if (this.J) {
            i = 2131751711;
        } else {
            i = 2131745610;
        }
        this.a = xtaVar2.C(1, kh6.M0(i, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W = frameLayout2;
        int i8 = nwb.d6;
        iwb iwbVar = this.r;
        lxb.h(i8, iwbVar, frameLayout2);
        lf0 lf0Var = new lf0(context);
        this.e = lf0Var;
        lf0Var.setRoundRadius(bm.M(32.0f));
        FrameLayout frameLayout3 = this.W;
        lf0 lf0Var2 = this.e;
        int i9 = 3;
        if (kh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout3.addView(lf0Var2, k1f.d(64, 64.0f, i2 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        k91 k91Var = new k91(this, context, paint, (byte) 6);
        this.w = k91Var;
        FrameLayout frameLayout4 = this.W;
        if (kh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        frameLayout4.addView(k91Var, k1f.d(64, 64.0f, i3 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(bm.M(30.0f));
        this.s.setProgressColor(-1);
        this.s.setNoProgress(false);
        FrameLayout frameLayout5 = this.W;
        RadialProgressView radialProgressView2 = this.s;
        if (kh6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout5.addView(radialProgressView2, k1f.d(64, 64.0f, i4 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        i0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        lxb.X(textView, nwb.G6, iwbVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView textView3 = this.f;
        if (kh6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView3.setGravity(i5);
        this.f.setTypeface(bm.o());
        FrameLayout frameLayout6 = this.W;
        TextView textView4 = this.f;
        boolean z2 = kh6.a0;
        if (z2) {
            i6 = 5;
        } else {
            i6 = 3;
        }
        int i10 = i6 | 48;
        if (z2) {
            f = 0.0f;
        } else {
            f = 94.0f;
        }
        if (z2) {
            f2 = 94.0f;
        } else {
            f2 = 0.0f;
        }
        TextView l = js8.l(frameLayout6, textView4, k1f.d(-2, -2.0f, i10, f, 25.66f, f2, 0.0f), context);
        this.h = l;
        lxb.X(l, nwb.A6, iwbVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        TextView textView5 = this.h;
        if (kh6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView5.setGravity(i7);
        FrameLayout frameLayout7 = this.W;
        TextView textView6 = this.h;
        boolean z3 = kh6.a0;
        if (z3) {
            i9 = 5;
        }
        int i11 = i9 | 48;
        if (z3) {
            f3 = 0.0f;
        } else {
            f3 = 94.0f;
        }
        if (z3) {
            f4 = 94.0f;
        } else {
            f4 = 0.0f;
        }
        frameLayout7.addView(textView6, k1f.d(-2, -2.0f, i11, f3, 49.66f, f4, 0.0f));
        lw3 lw3Var = new lw3(context, kh6.M0(2131750647, null), false, false, -1, this.r);
        this.b = lw3Var;
        lw3Var.d.setImeOptions(5);
        lxb.h(i8, iwbVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final iw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                iw2 iw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        iw2Var.c.d.requestFocus();
                        kw3 kw3Var = iw2Var.c.d;
                        kw3Var.setSelection(kw3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            iw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            iw2Var.d.d.requestFocus();
                            iw2Var.d.d.setSelection(iw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        iw2Var.a.performClick();
                        return true;
                }
            }
        });
        this.b.d.setOnFocusChangeListener(new Object());
        this.b.setText(this.N);
        lw3 lw3Var2 = new lw3(context, kh6.M0(2131748767, null), false, false, -1, this.r);
        this.c = lw3Var2;
        lw3Var2.d.setImeOptions(5);
        lxb.h(i8, iwbVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final iw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                iw2 iw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        iw2Var.c.d.requestFocus();
                        kw3 kw3Var = iw2Var.c.d;
                        kw3Var.setSelection(kw3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            iw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            iw2Var.d.d.requestFocus();
                            iw2Var.d.d.setSelection(iw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        iw2Var.a.performClick();
                        return true;
                }
            }
        });
        this.c.setText(this.O);
        lw3 lw3Var3 = new lw3(context, kh6.M0(2131754388, null), true, true, getMessagesController().n4.G.f(), this.r);
        this.d = lw3Var3;
        lxb.G(lw3Var3.d, nwb.Xc, iwbVar);
        this.d.d.setImeOptions(6);
        lxb.h(i8, iwbVar, this.d);
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final iw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                iw2 iw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        iw2Var.c.d.requestFocus();
                        kw3 kw3Var = iw2Var.c.d;
                        kw3Var.setSelection(kw3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            iw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            iw2Var.d.d.requestFocus();
                            iw2Var.d.d.setSelection(iw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        iw2Var.a.performClick();
                        return true;
                }
            }
        });
        if (!this.J) {
            final TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            gtb gtbVar = new gtb(context, iwbVar);
            this.y = gtbVar;
            gtbVar.o(2131232057, kh6.a0(null, null, 2131743984, X1.first_name), true);
            this.y.setBackground(nwb.L0(iwbVar, true));
            gtb gtbVar2 = this.y;
            int i12 = nwb.v6;
            int i13 = nwb.u6;
            gtbVar2.g(i12, i13);
            final ia9 ia9Var = new ia9(2131624136, bm.M(50.0f), bm.M(50.0f), false, null);
            this.y.e.setTranslationX(-bm.M(8.0f));
            this.y.e.setAnimation(ia9Var);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final iw2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final ia9 ia9Var2 = ia9Var;
                    TLRPC.User user = X1;
                    final iw2 iw2Var = this.b;
                    switch (b) {
                        case 0:
                            iw2Var.S = (byte) 1;
                            mt5 mt5Var = iw2Var.Q;
                            mt5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            mt5Var.n(z4, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    ia9 ia9Var3 = ia9Var2;
                                    iw2 iw2Var2 = iw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!iw2Var2.Q.g()) {
                                                ia9Var3.L(86);
                                                iw2Var2.E.e.d();
                                                return;
                                            }
                                            ia9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!iw2Var2.Q.g()) {
                                                ia9Var3.L(85);
                                                iw2Var2.y.e.d();
                                                return;
                                            }
                                            ia9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            ia9Var2.I(0);
                            ia9Var2.L(43);
                            iw2Var.y.e.d();
                            return;
                        default:
                            iw2Var.S = (byte) 2;
                            mt5 mt5Var2 = iw2Var.Q;
                            mt5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            mt5Var2.n(z5, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    ia9 ia9Var3 = ia9Var2;
                                    iw2 iw2Var2 = iw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!iw2Var2.Q.g()) {
                                                ia9Var3.L(86);
                                                iw2Var2.E.e.d();
                                                return;
                                            }
                                            ia9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!iw2Var2.Q.g()) {
                                                ia9Var3.L(85);
                                                iw2Var2.y.e.d();
                                                return;
                                            }
                                            ia9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            ia9Var2.I(0);
                            ia9Var2.L(43);
                            iw2Var.E.e.d();
                            return;
                    }
                }
            });
            gtb gtbVar3 = new gtb(context, iwbVar);
            this.E = gtbVar3;
            gtbVar3.o(2131232057, kh6.a0(null, null, 2131743267, X1.first_name), false);
            this.E.setBackground(nwb.L0(iwbVar, true));
            this.E.g(i12, i13);
            final ia9 ia9Var2 = new ia9(2131623965, bm.M(50.0f), bm.M(50.0f), false, null);
            this.E.e.setTranslationX(-bm.M(8.0f));
            this.E.e.setAnimation(ia9Var2);
            this.E.setOnClickListener(new View.OnClickListener(this) {
                public final iw2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final ia9 ia9Var22 = ia9Var2;
                    TLRPC.User user = X1;
                    final iw2 iw2Var = this.b;
                    switch (b) {
                        case 0:
                            iw2Var.S = (byte) 1;
                            mt5 mt5Var = iw2Var.Q;
                            mt5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            mt5Var.n(z4, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    ia9 ia9Var3 = ia9Var22;
                                    iw2 iw2Var2 = iw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!iw2Var2.Q.g()) {
                                                ia9Var3.L(86);
                                                iw2Var2.E.e.d();
                                                return;
                                            }
                                            ia9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!iw2Var2.Q.g()) {
                                                ia9Var3.L(85);
                                                iw2Var2.y.e.d();
                                                return;
                                            }
                                            ia9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            ia9Var22.I(0);
                            ia9Var22.L(43);
                            iw2Var.y.e.d();
                            return;
                        default:
                            iw2Var.S = (byte) 2;
                            mt5 mt5Var2 = iw2Var.Q;
                            mt5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            mt5Var2.n(z5, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    ia9 ia9Var3 = ia9Var22;
                                    iw2 iw2Var2 = iw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!iw2Var2.Q.g()) {
                                                ia9Var3.L(86);
                                                iw2Var2.E.e.d();
                                                return;
                                            }
                                            ia9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!iw2Var2.Q.g()) {
                                                ia9Var3.L(85);
                                                iw2Var2.y.e.d();
                                                return;
                                            }
                                            ia9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            ia9Var22.I(0);
                            ia9Var22.L(43);
                            iw2Var.E.e.d();
                            return;
                    }
                }
            });
            this.V = new lf0(context);
            this.F = new gw2(this, context, iwbVar);
            zc0 zc0Var = this.n;
            if (zc0Var == null) {
                zc0Var = new zc0(0, X1);
                this.n = zc0Var;
            }
            this.V.g(X1.photo, zc0Var);
            this.F.addView(this.V, k1f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.F.k(kh6.M0(2131745751, null), false);
            this.F.getImageView().setVisibility(0);
            this.F.setBackground(nwb.L0(iwbVar, true));
            this.F.g(i12, i13);
            this.F.setOnClickListener(new c0(this, context, X1, (byte) 26));
            gtb gtbVar4 = new gtb(context, iwbVar);
            this.G = gtbVar4;
            gtbVar4.o(2131231775, kh6.a0(null, null, 2131743266, new Object[0]), false);
            this.G.setBackground(nwb.L0(iwbVar, true));
            this.G.g(i12, i13);
            this.G.setNeedDivider(true);
            this.G.e.setTranslationX(bm.M(4.0f));
            this.G.setOnClickListener(new cd1(this, X1, (byte) 24));
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.I);
            if (Y1 != null) {
                TLRPC.Photo photo = Y1.profile_photo;
                this.U = photo;
                if (photo == null) {
                    this.U = Y1.fallback_photo;
                }
            }
            k0();
        }
        gic gicVar = new gic(this, new ka2(this, (byte) 10), new nv2(this, (byte) 1), null);
        this.X = gicVar;
        gicVar.y1();
        this.X.setSectionsDrawBackground(true);
        this.X.setOnScrollListener(new ok1(this, frameLayout, (byte) 2));
        frameLayout.addView(this.X, k1f.e(-1, -1, 119));
        if (this.J && this.L) {
            this.Y = true;
        }
        this.X.h3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(TLRPC.User user) {
        this.R = null;
        h0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        X1.photo.personal = false;
        TLRPC.UserFull Y1 = xi7.s1(this.currentAccount).Y1(this.I);
        if (Y1 != null) {
            Y1.personal_photo = null;
            Y1.flags &= -2097153;
            getMessagesStorage().m2(Y1, true);
        }
        TLRPC.Photo photo = this.U;
        if (photo != null) {
            X1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize x = hf4.x(arrayList, 100, false, null, false);
            TLRPC.PhotoSize x2 = hf4.x(arrayList, 1000, false, null, false);
            if (x != null) {
                X1.photo.photo_small = x.location;
            }
            if (x2 != null) {
                X1.photo.photo_big = x2.location;
            }
        } else {
            X1.photo = null;
            X1.flags &= -33;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(user);
        getMessagesStorage().o1(arrayList2, null, false, true);
        k0();
        getNotificationCenter().k(dv7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gi7 gi7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = xi7.w5;
            if ((intValue & 2) != 0 || (intValue & 4) != 0) {
                j0();
            }
        } else if (i == dv7.h3 && (gi7Var = (gi7) objArr[0]) == this.H) {
            ArrayList arrayList = new ArrayList(gi7Var.b);
            int i4 = 0;
            while (i4 < arrayList.size()) {
                if (arrayList.get(i4) == null) {
                    arrayList.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (arrayList.size() > 0) {
                this.U = (TLRPC.Photo) arrayList.get(0);
                k0();
            }
        }
    }

    @Override
    public final boolean e() {
        if (this.T != 1) {
            return true;
        }
        return false;
    }

    public final void e0() {
        if (this.a0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.a0.f1()));
            dv7.f(this.currentAccount).k(dv7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void f0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        boolean z2;
        mt5 mt5Var = this.Q;
        if (mt5Var.U) {
            return;
        }
        byte b = this.T;
        if (b == 2) {
            this.R = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            jq5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof kw1) {
                    kw1 kw1Var = (kw1) eVar;
                    e eVar2 = lastFragment;
                    if (kw1Var.a() == this.I && kw1Var.g4 == 0) {
                        kw1Var.sb(false, null);
                        int size2 = arrayList.size() - 1;
                        while (size2 >= 0) {
                            e eVar3 = eVar2;
                            if (arrayList.get(size2) != eVar3) {
                                ((e) arrayList.get(size2)).removeSelfFromStack();
                            }
                            size2--;
                            eVar2 = eVar3;
                        }
                        eVar2.finishFragment();
                    } else {
                        lastFragment = eVar2;
                    }
                }
                arrayList.add((e) fragmentStack.get(size));
                size--;
            }
        }
        if (inputFile == null && inputFile2 == null) {
            this.e.n(ws5.e(this.R), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
            if (this.T == 2) {
                i0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                qfa.B(this.currentAccount);
                tL_messageService.random_id = qfa.D();
                tL_messageService.dialog_id = this.I;
                tL_messageService.unread = true;
                tL_messageService.out = true;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_messageService.from_id = tL_peerUser;
                tL_peerUser.user_id = getUserConfig().e();
                tL_messageService.flags |= 256;
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                tL_messageService.peer_id = tL_peerUser2;
                tL_peerUser2.user_id = this.I;
                tL_messageService.date = getConnectionsManager().getCurrentTime();
                TLRPC.TL_messageActionSuggestProfilePhoto tL_messageActionSuggestProfilePhoto = new TLRPC.TL_messageActionSuggestProfilePhoto();
                tL_messageService.action = tL_messageActionSuggestProfilePhoto;
                TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
                tL_messageActionSuggestProfilePhoto.photo = tL_photo;
                tL_photo.sizes.add(photoSize);
                tL_messageActionSuggestProfilePhoto.photo.sizes.add(photoSize2);
                tL_messageActionSuggestProfilePhoto.video = z;
                tL_messageActionSuggestProfilePhoto.photo.file_reference = new byte[0];
                ArrayList arrayList2 = new ArrayList();
                pa7 pa7Var = new pa7(this.currentAccount, tL_messageService, false, false);
                this.a0 = pa7Var;
                arrayList2.add(pa7Var);
                new ArrayList().add(tL_messageService);
                xi7.s1(this.currentAccount).A5(0, this.I, arrayList2);
                getMessagesController().p4.put(tL_messageService.local_id, mt5Var);
            }
        } else {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            if (this.a0 == null && X1 != null) {
                if (inputFile2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                X1.flags |= 32;
                TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                X1.photo = tL_userProfilePhoto;
                tL_userProfilePhoto.personal = true;
                tL_userProfilePhoto.photo_id = 0L;
                tL_userProfilePhoto.has_video = z2;
                if (photoSize != null) {
                    tL_userProfilePhoto.photo_small = photoSize.location;
                }
                if (photoSize2 != null) {
                    tL_userProfilePhoto.photo_big = photoSize2.location;
                }
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(X1);
                getMessagesStorage().o1(arrayList3, null, false, true);
                getNotificationCenter().k(dv7.e0, new Object[0]);
                dv7 notificationCenter = getNotificationCenter();
                int i2 = xi7.w5;
                notificationCenter.k(2, 2);
            }
            h0(this.R, photoSize2.location, inputFile, inputFile2, videoSize, d, this.T);
            i0(false, true);
        }
        k0();
    }

    public final void g0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.a0 == null) {
            if ((fileLocation != null || inputFile != null) && tLObject != null) {
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
                TLRPC.UserFull Y1 = xi7.s1(this.currentAccount).Y1(this.I);
                if (Y1 != null) {
                    Y1.personal_photo = tL_photos_photo.photo;
                    Y1.flags |= 2097152;
                    getMessagesStorage().m2(Y1, true);
                }
                if (X1 != null) {
                    TLRPC.PhotoSize x = hf4.x(arrayList, 100, false, null, false);
                    TLRPC.PhotoSize x2 = hf4.x(arrayList, 1000, false, null, false);
                    if (x != null && fileLocation != null) {
                        hf4.H(this.currentAccount);
                        File L = hf4.L(x, null, true, true);
                        hf4.H(this.currentAccount);
                        hf4.L(fileLocation, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocation.volume_id);
                        sb.append("_");
                        String l = op9.l(sb, fileLocation.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        vs5.z().P(l, op9.l(sb2, x.location.local_id, "@50_50"), ws5.l(this.currentAccount, 1, X1));
                    }
                    if (x2 != null && fileLocation2 != null) {
                        hf4.H(this.currentAccount);
                        File L2 = hf4.L(x2, null, true, true);
                        hf4.H(this.currentAccount);
                        hf4.L(fileLocation2, null, true, true).renameTo(L2);
                    }
                    oh8.a(tL_photos_photo.photo, X1, true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(X1);
                    getMessagesStorage().o1(arrayList2, null, false, true);
                    getMessagesController().U0(this.I);
                    getNotificationCenter().k(dv7.e0, new Object[0]);
                    getNotificationCenter().k(2, 2);
                    if (getParentActivity() != null) {
                        if (i == 2) {
                            m41.b0(this).V(arrayList2, bm.V2(kh6.a0("UserCustomPhotoSeted", null, 2131743331, X1.first_name)), null, null).j();
                        } else {
                            m41.b0(this).V(arrayList2, bm.V2(kh6.a0("UserCustomPhotoSeted", null, 2131743331, X1.first_name)), null, null).j();
                        }
                    }
                }
                this.R = null;
                k0();
            }
        }
    }

    @Override
    public final el8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final hf9 getListViewForSimpleGlass() {
        return this.X;
    }

    @Override
    public final iwb getResourceProvider() {
        return this.r;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
        TLRPC.TL_photos_uploadContactProfilePhoto tL_photos_uploadContactProfilePhoto = new TLRPC.TL_photos_uploadContactProfilePhoto();
        tL_photos_uploadContactProfilePhoto.user_id = getMessagesController().o1(this.I);
        if (inputFile != null) {
            tL_photos_uploadContactProfilePhoto.file = inputFile;
            tL_photos_uploadContactProfilePhoto.flags |= 1;
        }
        if (inputFile2 != null) {
            tL_photos_uploadContactProfilePhoto.video = inputFile2;
            int i2 = tL_photos_uploadContactProfilePhoto.flags;
            tL_photos_uploadContactProfilePhoto.video_start_ts = d;
            tL_photos_uploadContactProfilePhoto.flags = i2 | 6;
        }
        if (videoSize != null) {
            tL_photos_uploadContactProfilePhoto.flags |= 32;
            tL_photos_uploadContactProfilePhoto.video_emoji_markup = videoSize;
        }
        if (i == 1) {
            tL_photos_uploadContactProfilePhoto.suggest = true;
            tL_photos_uploadContactProfilePhoto.flags |= 8;
        } else {
            tL_photos_uploadContactProfilePhoto.save = true;
            tL_photos_uploadContactProfilePhoto.flags |= 16;
        }
        getConnectionsManager().sendRequest(tL_photos_uploadContactProfilePhoto, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bm.f3(new cw2(iw2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
            }
        });
    }

    public final void i0(boolean z, boolean z2) {
        if (this.s == null) {
            return;
        }
        AnimatorSet animatorSet = this.x;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.x = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.x = animatorSet2;
            RadialProgressView radialProgressView = this.s;
            if (z) {
                radialProgressView.setVisibility(0);
                this.w.setVisibility(0);
                AnimatorSet animatorSet3 = this.x;
                RadialProgressView radialProgressView2 = this.s;
                Property property = View.ALPHA;
                animatorSet3.playTogether(ObjectAnimator.ofFloat(radialProgressView2, property, 1.0f), ObjectAnimator.ofFloat(this.w, property, 1.0f));
            } else {
                Property property2 = View.ALPHA;
                animatorSet2.playTogether(ObjectAnimator.ofFloat(radialProgressView, property2, 0.0f), ObjectAnimator.ofFloat(this.w, property2, 0.0f));
            }
            this.x.setDuration(180L);
            this.x.addListener(new a8((byte) 24, this, z));
            this.x.start();
            return;
        }
        RadialProgressView radialProgressView3 = this.s;
        if (z) {
            radialProgressView3.setAlpha(1.0f);
            this.s.setVisibility(0);
            this.w.setAlpha(1.0f);
            this.w.setVisibility(0);
            return;
        }
        radialProgressView3.setAlpha(0.0f);
        this.s.setVisibility(4);
        this.w.setAlpha(0.0f);
        this.w.setVisibility(4);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        TLRPC.User X1;
        if (this.f != null && (X1 = getMessagesController().X1(Long.valueOf(this.I))) != null) {
            boolean isEmpty = TextUtils.isEmpty(b0());
            TextView textView = this.f;
            if (isEmpty) {
                textView.setText(kh6.M0(2131748145, null));
            } else {
                ze8 g = ze8.g();
                textView.setText(g.f("+" + b0()));
            }
            this.h.setText(kh6.d0(this.currentAccount, X1, null, null));
            if (this.R == null) {
                lf0 lf0Var = this.e;
                zc0 zc0Var = new zc0(0, X1);
                this.n = zc0Var;
                lf0Var.g(X1, zc0Var);
            }
        }
    }

    public final void k0() {
        TLRPC.Photo photo;
        if (this.J) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.U) != null) {
            this.V.n(ws5.i(hf4.x(photo.sizes, 1000, false, null, false), this.U), "50_50", this.n, null);
        }
        zc0 zc0Var = this.n;
        if (zc0Var == null) {
            zc0Var = new zc0(0, X1);
            this.n = zc0Var;
        }
        TLRPC.FileLocation fileLocation = this.R;
        lf0 lf0Var = this.e;
        if (fileLocation == null) {
            lf0Var.g(X1, zc0Var);
        } else {
            lf0Var.n(ws5.e(fileLocation), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.User user;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, dv7.h3);
        this.I = getArguments().getLong("user_id", 0L);
        this.M = getArguments().getString("phone");
        this.N = getArguments().getString("first_name_card");
        this.O = getArguments().getString("last_name_card");
        this.J = getArguments().getBoolean("addContact", false);
        this.K = getArguments().getBoolean("focus_notes", false);
        SharedPreferences sharedPreferences = xi7.s1(this.currentAccount).Z3;
        this.L = sharedPreferences.getBoolean("dialog_bar_exception" + this.I, false);
        if (this.I != 0) {
            user = getMessagesController().X1(Long.valueOf(this.I));
        } else {
            user = null;
        }
        mt5 mt5Var = this.Q;
        if (mt5Var != null) {
            mt5Var.a = this;
            mt5Var.b = this;
        }
        this.H = xi7.s1(this.currentAccount).U0(this.I);
        if (user == null || !super.onFragmentCreate()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, dv7.h3);
        mt5 mt5Var = this.Q;
        if (mt5Var != null) {
            mt5Var.c();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.Q.i();
    }

    @Override
    public final void onResume() {
        super.onResume();
        j0();
        this.Q.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        TLRPC.User X1;
        try {
            super.onThemeColorsChanged();
            if (this.e != null && (X1 = getMessagesController().X1(Long.valueOf(this.I))) != null) {
                this.n.q(X1);
                this.e.invalidate();
            }
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final boolean y() {
        return false;
    }

    public iw2(Bundle bundle) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.Q = new mt5(0, true, true);
    }
}
