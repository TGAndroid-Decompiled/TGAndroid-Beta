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
public final class hv2 extends e implements kp7, tp5 {
    public tnb E;
    public fv2 F;
    public tnb G;
    public he7 H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public String O;
    public gv2 P;
    public final up5 Q;
    public TLRPC.FileLocation R;
    public byte S;
    public byte T;
    public TLRPC.Photo U;
    public df0 V;
    public FrameLayout W;
    public scc X;
    public boolean Y;
    public boolean Z;
    public hoa a;
    public s67 a0;
    public iv3 b;
    public iv3 c;
    public iv3 d;
    public df0 e;
    public TextView f;
    public TextView h;
    public rc0 n;
    public final wqb r;
    public RadialProgressView s;
    public b91 w;
    public AnimatorSet x;
    public tnb y;

    public hv2(Bundle bundle, wqb wqbVar) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.r = wqbVar;
        this.Q = new up5(0, true, true);
    }

    @Override
    public final void H(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void O(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.T = this.S;
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void T() {
        hm.c3(new vu2(this, (byte) 0));
    }

    @Override
    public final void U(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        hm.c3(new Runnable() {
            @Override
            public final void run() {
                hv2.this.f0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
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
        hashSet.add(Integer.valueOf(brb.l6));
        hashSet.add(Integer.valueOf(brb.k6));
        hashSet.add(Integer.valueOf(brb.H6));
        hashSet.add(Integer.valueOf(brb.t8));
        hashSet.add(Integer.valueOf(brb.A8));
    }

    public final String b0() {
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.I));
        if (Y1 != null && !TextUtils.isEmpty(Y1.phone)) {
            return Y1.phone;
        }
        return this.M;
    }

    public final void c0(TL_account.TL_birthday tL_birthday) {
        TLRPC.TL_users_suggestBirthday tL_users_suggestBirthday = new TLRPC.TL_users_suggestBirthday();
        tL_users_suggestBirthday.id = getMessagesController().p1(this.I);
        tL_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_suggestBirthday, new zf(this, (byte) 15));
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
        int i8;
        float f3;
        float f4;
        setHasOwnBackground(true);
        this.simpleActionBar.setBackButtonImage(2131231244);
        boolean z = this.J;
        eoa eoaVar = this.simpleActionBar;
        if (z) {
            eoaVar.setTitle(nd6.M0(2131748005, null));
        } else {
            eoaVar.setTitle(nd6.M0(2131751215, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new dv2(this));
        eoa eoaVar2 = this.simpleActionBar;
        if (this.J) {
            i = 2131751686;
        } else {
            i = 2131745642;
        }
        this.a = eoaVar2.u(nd6.M0(i, null));
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W = frameLayout2;
        int i9 = brb.d6;
        wqb wqbVar = this.r;
        asb.h(i9, wqbVar, frameLayout2);
        df0 df0Var = new df0(context);
        this.e = df0Var;
        df0Var.setRoundRadius(hm.L(32.0f));
        FrameLayout frameLayout3 = this.W;
        df0 df0Var2 = this.e;
        if (nd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout3.addView(df0Var2, dve.d(64, 64.0f, i2 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        b91 b91Var = new b91(this, context, paint, (byte) 6);
        this.w = b91Var;
        FrameLayout frameLayout4 = this.W;
        if (nd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        frameLayout4.addView(b91Var, dve.d(64, 64.0f, i3 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(hm.L(30.0f));
        this.s.setProgressColor(-1);
        this.s.setNoProgress(false);
        FrameLayout frameLayout5 = this.W;
        RadialProgressView radialProgressView2 = this.s;
        if (nd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout5.addView(radialProgressView2, dve.d(64, 64.0f, i4 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        i0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        asb.X(textView, brb.G6, wqbVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView textView3 = this.f;
        if (nd6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView3.setGravity(i5);
        this.f.setTypeface(hm.o());
        FrameLayout frameLayout6 = this.W;
        TextView textView4 = this.f;
        boolean z2 = nd6.a0;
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
        TextView l = um8.l(frameLayout6, textView4, dve.d(-2, -2.0f, i10, f, 25.66f, f2, 0.0f), context);
        this.h = l;
        asb.X(l, brb.A6, wqbVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        TextView textView5 = this.h;
        if (nd6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView5.setGravity(i7);
        FrameLayout frameLayout7 = this.W;
        TextView textView6 = this.h;
        boolean z3 = nd6.a0;
        if (z3) {
            i8 = 5;
        } else {
            i8 = 3;
        }
        int i11 = i8 | 48;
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
        frameLayout7.addView(textView6, dve.d(-2, -2.0f, i11, f3, 49.66f, f4, 0.0f));
        iv3 iv3Var = new iv3(context, nd6.M0(2131750622, null), false, false, -1, this.r);
        this.b = iv3Var;
        iv3Var.d.setImeOptions(5);
        asb.h(i9, wqbVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final hv2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                hv2 hv2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        hv2Var.c.d.requestFocus();
                        hv3 hv3Var = hv2Var.c.d;
                        hv3Var.setSelection(hv3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            hv2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            hv2Var.d.d.requestFocus();
                            hv2Var.d.d.setSelection(hv2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        hv2Var.a.performClick();
                        return true;
                }
            }
        });
        this.b.d.setOnFocusChangeListener(new Object());
        this.b.setText(this.N);
        iv3 iv3Var2 = new iv3(context, nd6.M0(2131748754, null), false, false, -1, this.r);
        this.c = iv3Var2;
        iv3Var2.d.setImeOptions(5);
        asb.h(i9, wqbVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final hv2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                hv2 hv2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        hv2Var.c.d.requestFocus();
                        hv3 hv3Var = hv2Var.c.d;
                        hv3Var.setSelection(hv3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            hv2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            hv2Var.d.d.requestFocus();
                            hv2Var.d.d.setSelection(hv2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        hv2Var.a.performClick();
                        return true;
                }
            }
        });
        this.c.setText(this.O);
        iv3 iv3Var3 = new iv3(context, nd6.M0(2131754388, null), true, true, getMessagesController().m4.E.f(), this.r);
        this.d = iv3Var3;
        asb.G(iv3Var3.d, brb.Xc, wqbVar);
        this.d.d.setImeOptions(6);
        asb.h(i9, wqbVar, this.d);
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final hv2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                hv2 hv2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        hv2Var.c.d.requestFocus();
                        hv3 hv3Var = hv2Var.c.d;
                        hv3Var.setSelection(hv3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            hv2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            hv2Var.d.d.requestFocus();
                            hv2Var.d.d.setSelection(hv2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        hv2Var.a.performClick();
                        return true;
                }
            }
        });
        if (!this.J) {
            final TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.I));
            tnb tnbVar = new tnb(context, wqbVar);
            this.y = tnbVar;
            tnbVar.o(2131232053, nd6.a0(null, null, 2131744019, Y1.first_name), true);
            this.y.setBackground(brb.K0(wqbVar, true));
            tnb tnbVar2 = this.y;
            int i12 = brb.v6;
            int i13 = brb.u6;
            tnbVar2.g(i12, i13);
            final q49 q49Var = new q49(2131624133, hm.L(50.0f), hm.L(50.0f), false, null);
            this.y.e.setTranslationX(-hm.L(8.0f));
            this.y.e.setAnimation(q49Var);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final hv2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final q49 q49Var2 = q49Var;
                    TLRPC.User user = Y1;
                    final hv2 hv2Var = this.b;
                    switch (b) {
                        case 0:
                            hv2Var.S = (byte) 1;
                            up5 up5Var = hv2Var.Q;
                            up5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            up5Var.n(z4, new kd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    q49 q49Var3 = q49Var2;
                                    hv2 hv2Var2 = hv2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!hv2Var2.Q.g()) {
                                                q49Var3.K(86);
                                                hv2Var2.E.e.d();
                                                return;
                                            }
                                            q49Var3.I(0, false, false);
                                            return;
                                        default:
                                            if (!hv2Var2.Q.g()) {
                                                q49Var3.K(85);
                                                hv2Var2.y.e.d();
                                                return;
                                            }
                                            q49Var3.I(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            q49Var2.H(0);
                            q49Var2.K(43);
                            hv2Var.y.e.d();
                            return;
                        default:
                            hv2Var.S = (byte) 2;
                            up5 up5Var2 = hv2Var.Q;
                            up5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            up5Var2.n(z5, new kd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    q49 q49Var3 = q49Var2;
                                    hv2 hv2Var2 = hv2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!hv2Var2.Q.g()) {
                                                q49Var3.K(86);
                                                hv2Var2.E.e.d();
                                                return;
                                            }
                                            q49Var3.I(0, false, false);
                                            return;
                                        default:
                                            if (!hv2Var2.Q.g()) {
                                                q49Var3.K(85);
                                                hv2Var2.y.e.d();
                                                return;
                                            }
                                            q49Var3.I(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            q49Var2.H(0);
                            q49Var2.K(43);
                            hv2Var.E.e.d();
                            return;
                    }
                }
            });
            tnb tnbVar3 = new tnb(context, wqbVar);
            this.E = tnbVar3;
            tnbVar3.o(2131232053, nd6.a0(null, null, 2131743302, Y1.first_name), false);
            this.E.setBackground(brb.K0(wqbVar, true));
            this.E.g(i12, i13);
            final q49 q49Var2 = new q49(2131623965, hm.L(50.0f), hm.L(50.0f), false, null);
            this.E.e.setTranslationX(-hm.L(8.0f));
            this.E.e.setAnimation(q49Var2);
            this.E.setOnClickListener(new View.OnClickListener(this) {
                public final hv2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final q49 q49Var22 = q49Var2;
                    TLRPC.User user = Y1;
                    final hv2 hv2Var = this.b;
                    switch (b) {
                        case 0:
                            hv2Var.S = (byte) 1;
                            up5 up5Var = hv2Var.Q;
                            up5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            up5Var.n(z4, new kd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    q49 q49Var3 = q49Var22;
                                    hv2 hv2Var2 = hv2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!hv2Var2.Q.g()) {
                                                q49Var3.K(86);
                                                hv2Var2.E.e.d();
                                                return;
                                            }
                                            q49Var3.I(0, false, false);
                                            return;
                                        default:
                                            if (!hv2Var2.Q.g()) {
                                                q49Var3.K(85);
                                                hv2Var2.y.e.d();
                                                return;
                                            }
                                            q49Var3.I(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            q49Var22.H(0);
                            q49Var22.K(43);
                            hv2Var.y.e.d();
                            return;
                        default:
                            hv2Var.S = (byte) 2;
                            up5 up5Var2 = hv2Var.Q;
                            up5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            up5Var2.n(z5, new kd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    q49 q49Var3 = q49Var22;
                                    hv2 hv2Var2 = hv2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!hv2Var2.Q.g()) {
                                                q49Var3.K(86);
                                                hv2Var2.E.e.d();
                                                return;
                                            }
                                            q49Var3.I(0, false, false);
                                            return;
                                        default:
                                            if (!hv2Var2.Q.g()) {
                                                q49Var3.K(85);
                                                hv2Var2.y.e.d();
                                                return;
                                            }
                                            q49Var3.I(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            q49Var22.H(0);
                            q49Var22.K(43);
                            hv2Var.E.e.d();
                            return;
                    }
                }
            });
            this.V = new df0(context);
            this.F = new fv2(this, context, wqbVar);
            rc0 rc0Var = this.n;
            if (rc0Var == null) {
                rc0Var = new rc0(0, Y1);
                this.n = rc0Var;
            }
            this.V.g(Y1.photo, rc0Var);
            this.F.addView(this.V, dve.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.F.k(nd6.M0(2131745783, null), false);
            this.F.getImageView().setVisibility(0);
            this.F.setBackground(brb.K0(wqbVar, true));
            this.F.g(i12, i13);
            this.F.setOnClickListener(new c0(this, context, Y1, (byte) 26));
            tnb tnbVar4 = new tnb(context, wqbVar);
            this.G = tnbVar4;
            tnbVar4.o(2131231772, nd6.a0(null, null, 2131743301, new Object[0]), false);
            this.G.setBackground(brb.K0(wqbVar, true));
            this.G.g(i12, i13);
            this.G.setNeedDivider(true);
            this.G.e.setTranslationX(hm.L(4.0f));
            this.G.setOnClickListener(new tc1(this, Y1, (byte) 24));
            TLRPC.UserFull Z1 = getMessagesController().Z1(this.I);
            if (Z1 != null) {
                TLRPC.Photo photo = Z1.profile_photo;
                this.U = photo;
                if (photo == null) {
                    this.U = Z1.fallback_photo;
                }
            }
            k0();
        }
        scc sccVar = new scc(this, new q92(this, (byte) 10), new uh2(this, (byte) 3), null);
        this.X = sccVar;
        sccVar.t1();
        this.X.setSectionsDrawBackground(true);
        this.X.setOnScrollListener(new ck1(this, frameLayout, (byte) 2));
        frameLayout.addView(this.X, dve.e(-1, -1, 119));
        if (this.J && this.L) {
            this.Y = true;
        }
        this.X.g3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(TLRPC.User user) {
        this.R = null;
        h0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.I));
        Y1.photo.personal = false;
        TLRPC.UserFull Z1 = ye7.t1(this.currentAccount).Z1(this.I);
        if (Z1 != null) {
            Z1.personal_photo = null;
            Z1.flags &= -2097153;
            getMessagesStorage().l2(Z1, true);
        }
        TLRPC.Photo photo = this.U;
        if (photo != null) {
            Y1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize w = ad4.w(arrayList, 100, false, null, false);
            TLRPC.PhotoSize w2 = ad4.w(arrayList, 1000, false, null, false);
            if (w != null) {
                Y1.photo.photo_small = w.location;
            }
            if (w2 != null) {
                Y1.photo.photo_big = w2.location;
            }
        } else {
            Y1.photo = null;
            Y1.flags &= -33;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(user);
        getMessagesStorage().n1(arrayList2, null, false, true);
        k0();
        getNotificationCenter().k(op7.c0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        he7 he7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ye7.t5;
            if ((intValue & 2) != 0 || (intValue & 4) != 0) {
                j0();
            }
        } else if (i == op7.f3 && (he7Var = (he7) objArr[0]) == this.H) {
            ArrayList arrayList = new ArrayList(he7Var.b);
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

    public final void e0() {
        if (this.a0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.a0.e1()));
            op7.f(this.currentAccount).k(op7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    @Override
    public final boolean f() {
        if (this.T != 1) {
            return true;
        }
        return false;
    }

    public final void f0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        boolean z2;
        up5 up5Var = this.Q;
        if (up5Var.U) {
            return;
        }
        byte b = this.T;
        if (b == 2) {
            this.R = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            qm5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof zv1) {
                    zv1 zv1Var = (zv1) eVar;
                    e eVar2 = lastFragment;
                    if (zv1Var.a() == this.I && zv1Var.g4 == 0) {
                        zv1Var.sb(false, null);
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
            this.e.n(ep5.e(this.R), "50_50", this.n, getMessagesController().Y1(Long.valueOf(this.I)));
            if (this.T == 2) {
                i0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                jaa.B(this.currentAccount);
                tL_messageService.random_id = jaa.D();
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
                s67 s67Var = new s67(this.currentAccount, tL_messageService, false, false);
                this.a0 = s67Var;
                arrayList2.add(s67Var);
                new ArrayList().add(tL_messageService);
                ye7.t1(this.currentAccount).A5(0, this.I, arrayList2);
                getMessagesController().o4.put(tL_messageService.local_id, up5Var);
            }
        } else {
            TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.I));
            if (this.a0 == null && Y1 != null) {
                if (inputFile2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Y1.flags |= 32;
                TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                Y1.photo = tL_userProfilePhoto;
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
                arrayList3.add(Y1);
                getMessagesStorage().n1(arrayList3, null, false, true);
                getNotificationCenter().k(op7.c0, new Object[0]);
                op7 notificationCenter = getNotificationCenter();
                int i2 = ye7.t5;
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
                TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.I));
                TLRPC.UserFull Z1 = ye7.t1(this.currentAccount).Z1(this.I);
                if (Z1 != null) {
                    Z1.personal_photo = tL_photos_photo.photo;
                    Z1.flags |= 2097152;
                    getMessagesStorage().l2(Z1, true);
                }
                if (Y1 != null) {
                    TLRPC.PhotoSize w = ad4.w(arrayList, 100, false, null, false);
                    TLRPC.PhotoSize w2 = ad4.w(arrayList, 1000, false, null, false);
                    if (w != null && fileLocation != null) {
                        ad4.G(this.currentAccount);
                        File J = ad4.J(w, null, true, true);
                        ad4.G(this.currentAccount);
                        ad4.J(fileLocation, null, true, true).renameTo(J);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocation.volume_id);
                        sb.append("_");
                        String l = mk9.l(sb, fileLocation.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(w.location.volume_id);
                        sb2.append("_");
                        dp5.z().O(l, mk9.l(sb2, w.location.local_id, "@50_50"), ep5.l(this.currentAccount, 1, Y1));
                    }
                    if (w2 != null && fileLocation2 != null) {
                        ad4.G(this.currentAccount);
                        File J2 = ad4.J(w2, null, true, true);
                        ad4.G(this.currentAccount);
                        ad4.J(fileLocation2, null, true, true).renameTo(J2);
                    }
                    cc8.a(tL_photos_photo.photo, Y1, true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Y1);
                    getMessagesStorage().n1(arrayList2, null, false, true);
                    getMessagesController().V0(this.I);
                    getNotificationCenter().k(op7.c0, new Object[0]);
                    getNotificationCenter().k(2, 2);
                    if (getParentActivity() != null) {
                        if (i == 2) {
                            d41.b0(this).V(arrayList2, hm.S2(nd6.a0("UserCustomPhotoSeted", null, 2131743366, Y1.first_name)), null, null).j();
                        } else {
                            d41.b0(this).V(arrayList2, hm.S2(nd6.a0("UserCustomPhotoSeted", null, 2131743366, Y1.first_name)), null, null).j();
                        }
                    }
                }
                this.R = null;
                k0();
            }
        }
    }

    @Override
    public final pf8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final u99 getListViewForSimpleGlass() {
        return this.X;
    }

    @Override
    public final wqb getResourceProvider() {
        return this.r;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
        TLRPC.TL_photos_uploadContactProfilePhoto tL_photos_uploadContactProfilePhoto = new TLRPC.TL_photos_uploadContactProfilePhoto();
        tL_photos_uploadContactProfilePhoto.user_id = getMessagesController().p1(this.I);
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
                hm.c3(new bv2(hv2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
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
            this.x.addListener(new y7((byte) 24, this, z));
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
        TLRPC.User Y1;
        if (this.f != null && (Y1 = getMessagesController().Y1(Long.valueOf(this.I))) != null) {
            boolean isEmpty = TextUtils.isEmpty(b0());
            TextView textView = this.f;
            if (isEmpty) {
                textView.setText(nd6.M0(2131748132, null));
            } else {
                o98 f = o98.f();
                textView.setText(f.e("+" + b0()));
            }
            this.h.setText(nd6.d0(this.currentAccount, Y1, null, null));
            if (this.R == null) {
                df0 df0Var = this.e;
                rc0 rc0Var = new rc0(0, Y1);
                this.n = rc0Var;
                df0Var.g(Y1, rc0Var);
            }
        }
    }

    public final void k0() {
        TLRPC.Photo photo;
        if (this.J) {
            return;
        }
        TLRPC.User Y1 = getMessagesController().Y1(Long.valueOf(this.I));
        TLRPC.UserProfilePhoto userProfilePhoto = Y1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.U) != null) {
            this.V.n(ep5.i(ad4.w(photo.sizes, 1000, false, null, false), this.U), "50_50", this.n, null);
        }
        rc0 rc0Var = this.n;
        if (rc0Var == null) {
            rc0Var = new rc0(0, Y1);
            this.n = rc0Var;
        }
        TLRPC.FileLocation fileLocation = this.R;
        df0 df0Var = this.e;
        if (fileLocation == null) {
            df0Var.g(Y1, rc0Var);
        } else {
            df0Var.n(ep5.e(fileLocation), "50_50", this.n, getMessagesController().Y1(Long.valueOf(this.I)));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.User user;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, op7.f3);
        this.I = getArguments().getLong("user_id", 0L);
        this.M = getArguments().getString("phone");
        this.N = getArguments().getString("first_name_card");
        this.O = getArguments().getString("last_name_card");
        this.J = getArguments().getBoolean("addContact", false);
        this.K = getArguments().getBoolean("focus_notes", false);
        SharedPreferences sharedPreferences = ye7.t1(this.currentAccount).X3;
        this.L = sharedPreferences.getBoolean("dialog_bar_exception" + this.I, false);
        if (this.I != 0) {
            user = getMessagesController().Y1(Long.valueOf(this.I));
        } else {
            user = null;
        }
        up5 up5Var = this.Q;
        if (up5Var != null) {
            up5Var.a = this;
            up5Var.b = this;
        }
        this.H = ye7.t1(this.currentAccount).V0(this.I);
        if (user == null || !super.onFragmentCreate()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, op7.f3);
        up5 up5Var = this.Q;
        if (up5Var != null) {
            up5Var.c();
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
        TLRPC.User Y1;
        try {
            super.onThemeColorsChanged();
            if (this.e != null && (Y1 = getMessagesController().Y1(Long.valueOf(this.I))) != null) {
                this.n.q(Y1);
                this.e.invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final boolean w() {
        return false;
    }

    public hv2(Bundle bundle) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.Q = new up5(0, true, true);
    }
}
