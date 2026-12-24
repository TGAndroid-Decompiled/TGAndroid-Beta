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
import org.telegram.tlgen.TLMethod_photos_uploadContactProfilePhoto;
import org.telegram.tlgen.TLMethod_users_suggestBirthday;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class qw2 extends e implements tw7, uu5 {
    public gxb E;
    public ow2 F;
    public gxb G;
    public yj7 H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public String O;
    public pw2 P;
    public final vu5 Q;
    public TLRPC.FileLocation R;
    public byte S;
    public byte T;
    public TLRPC.Photo U;
    public mf0 V;
    public FrameLayout W;
    public pmc X;
    public boolean Y;
    public boolean Z;
    public gxa a;
    public fc7 a0;
    public bx3 b;
    public bx3 c;
    public bx3 d;
    public mf0 e;
    public TextView f;
    public TextView h;
    public ad0 n;
    public final k0c r;
    public RadialProgressView s;
    public k91 w;
    public AnimatorSet x;
    public gxb y;

    public qw2(Bundle bundle, k0c k0cVar) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.r = k0cVar;
        this.Q = new vu5(0, true, true);
    }

    @Override
    public final void I(float f) {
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
        bm.g3(new ew2(this, (byte) 0));
    }

    @Override
    public final void U(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        bm.g3(new Runnable() {
            @Override
            public final void run() {
                qw2.this.f0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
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
        hashSet.add(Integer.valueOf(p0c.f6));
        hashSet.add(Integer.valueOf(p0c.e6));
        hashSet.add(Integer.valueOf(p0c.B6));
        hashSet.add(Integer.valueOf(p0c.n8));
        hashSet.add(Integer.valueOf(p0c.u8));
    }

    public final String b0() {
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
        if (Z1 != null && !TextUtils.isEmpty(Z1.phone)) {
            return Z1.phone;
        }
        return this.M;
    }

    public final void c0(TL_account.TL_birthday tL_birthday) {
        TLMethod_users_suggestBirthday tLMethod_users_suggestBirthday = new TLMethod_users_suggestBirthday();
        tLMethod_users_suggestBirthday.id = getMessagesController().q1(this.I);
        tLMethod_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_users_suggestBirthday, new tf(this, (byte) 15));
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
        this.simpleActionBar.setBackButtonImage(2131231248);
        boolean z = this.J;
        dxa dxaVar = this.simpleActionBar;
        if (z) {
            dxaVar.setTitle(wi6.M0(2131747945, null));
        } else {
            dxaVar.setTitle(wi6.M0(2131751238, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new mw2(this));
        dxa dxaVar2 = this.simpleActionBar;
        if (this.J) {
            i = 2131751709;
        } else {
            i = 2131745536;
        }
        this.a = dxaVar2.C(1, wi6.M0(i, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W = frameLayout2;
        int i8 = p0c.X5;
        k0c k0cVar = this.r;
        r1c.h(i8, k0cVar, frameLayout2);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(32.0f));
        FrameLayout frameLayout3 = this.W;
        mf0 mf0Var2 = this.e;
        int i9 = 3;
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout3.addView(mf0Var2, o6f.d(64, 64.0f, i2 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        k91 k91Var = new k91(this, context, paint, (byte) 5);
        this.w = k91Var;
        FrameLayout frameLayout4 = this.W;
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        frameLayout4.addView(k91Var, o6f.d(64, 64.0f, i3 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(bm.M(30.0f));
        this.s.setProgressColor(-1);
        this.s.setNoProgress(false);
        FrameLayout frameLayout5 = this.W;
        RadialProgressView radialProgressView2 = this.s;
        if (wi6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout5.addView(radialProgressView2, o6f.d(64, 64.0f, i4 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        i0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        r1c.X(textView, p0c.A6, k0cVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView textView3 = this.f;
        if (wi6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView3.setGravity(i5);
        this.f.setTypeface(bm.o());
        FrameLayout frameLayout6 = this.W;
        TextView textView4 = this.f;
        boolean z2 = wi6.a0;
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
        TextView m = vu8.m(frameLayout6, textView4, o6f.d(-2, -2.0f, i10, f, 25.66f, f2, 0.0f), context);
        this.h = m;
        r1c.X(m, p0c.u6, k0cVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        TextView textView5 = this.h;
        if (wi6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView5.setGravity(i7);
        FrameLayout frameLayout7 = this.W;
        TextView textView6 = this.h;
        boolean z3 = wi6.a0;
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
        frameLayout7.addView(textView6, o6f.d(-2, -2.0f, i11, f3, 49.66f, f4, 0.0f));
        bx3 bx3Var = new bx3(context, wi6.M0(2131750645, null), false, false, -1, this.r);
        this.b = bx3Var;
        bx3Var.d.setImeOptions(5);
        r1c.h(i8, k0cVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final qw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                qw2 qw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        qw2Var.c.d.requestFocus();
                        ax3 ax3Var = qw2Var.c.d;
                        ax3Var.setSelection(ax3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            qw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            qw2Var.d.d.requestFocus();
                            qw2Var.d.d.setSelection(qw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        qw2Var.a.performClick();
                        return true;
                }
            }
        });
        this.b.d.setOnFocusChangeListener(new Object());
        this.b.setText(this.N);
        bx3 bx3Var2 = new bx3(context, wi6.M0(2131748701, null), false, false, -1, this.r);
        this.c = bx3Var2;
        bx3Var2.d.setImeOptions(5);
        r1c.h(i8, k0cVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final qw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                qw2 qw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        qw2Var.c.d.requestFocus();
                        ax3 ax3Var = qw2Var.c.d;
                        ax3Var.setSelection(ax3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            qw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            qw2Var.d.d.requestFocus();
                            qw2Var.d.d.setSelection(qw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        qw2Var.a.performClick();
                        return true;
                }
            }
        });
        this.c.setText(this.O);
        bx3 bx3Var3 = new bx3(context, wi6.M0(2131754388, null), true, true, getMessagesController().n4.L.f(), this.r);
        this.d = bx3Var3;
        r1c.G(bx3Var3.d, p0c.Rc, k0cVar);
        this.d.d.setImeOptions(6);
        r1c.h(i8, k0cVar, this.d);
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final qw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                qw2 qw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        qw2Var.c.d.requestFocus();
                        ax3 ax3Var = qw2Var.c.d;
                        ax3Var.setSelection(ax3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            qw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            qw2Var.d.d.requestFocus();
                            qw2Var.d.d.setSelection(qw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        qw2Var.a.performClick();
                        return true;
                }
            }
        });
        if (!this.J) {
            final TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
            gxb gxbVar = new gxb(context, k0cVar);
            this.y = gxbVar;
            gxbVar.o(2131232061, wi6.a0(null, null, 2131743875, Z1.first_name), true);
            this.y.setBackground(p0c.K0(k0cVar, true));
            gxb gxbVar2 = this.y;
            int i12 = p0c.p6;
            int i13 = p0c.o6;
            gxbVar2.g(i12, i13);
            final cd9 cd9Var = new cd9(2131624137, bm.M(50.0f), bm.M(50.0f), false, null);
            this.y.e.setTranslationX(-bm.M(8.0f));
            this.y.e.setAnimation(cd9Var);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final qw2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final cd9 cd9Var2 = cd9Var;
                    TLRPC.User user = Z1;
                    final qw2 qw2Var = this.b;
                    switch (b) {
                        case 0:
                            qw2Var.S = (byte) 1;
                            vu5 vu5Var = qw2Var.Q;
                            vu5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            vu5Var.n(z4, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    cd9 cd9Var3 = cd9Var2;
                                    qw2 qw2Var2 = qw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(86);
                                                qw2Var2.E.e.d();
                                                return;
                                            }
                                            cd9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(85);
                                                qw2Var2.y.e.d();
                                                return;
                                            }
                                            cd9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            cd9Var2.I(0);
                            cd9Var2.L(43);
                            qw2Var.y.e.d();
                            return;
                        default:
                            qw2Var.S = (byte) 2;
                            vu5 vu5Var2 = qw2Var.Q;
                            vu5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            vu5Var2.n(z5, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    cd9 cd9Var3 = cd9Var2;
                                    qw2 qw2Var2 = qw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(86);
                                                qw2Var2.E.e.d();
                                                return;
                                            }
                                            cd9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(85);
                                                qw2Var2.y.e.d();
                                                return;
                                            }
                                            cd9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            cd9Var2.I(0);
                            cd9Var2.L(43);
                            qw2Var.E.e.d();
                            return;
                    }
                }
            });
            gxb gxbVar3 = new gxb(context, k0cVar);
            this.E = gxbVar3;
            gxbVar3.o(2131232061, wi6.a0(null, null, 2131743156, Z1.first_name), false);
            this.E.setBackground(p0c.K0(k0cVar, true));
            this.E.g(i12, i13);
            final cd9 cd9Var2 = new cd9(2131623965, bm.M(50.0f), bm.M(50.0f), false, null);
            this.E.e.setTranslationX(-bm.M(8.0f));
            this.E.e.setAnimation(cd9Var2);
            this.E.setOnClickListener(new View.OnClickListener(this) {
                public final qw2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final cd9 cd9Var22 = cd9Var2;
                    TLRPC.User user = Z1;
                    final qw2 qw2Var = this.b;
                    switch (b) {
                        case 0:
                            qw2Var.S = (byte) 1;
                            vu5 vu5Var = qw2Var.Q;
                            vu5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            vu5Var.n(z4, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    cd9 cd9Var3 = cd9Var22;
                                    qw2 qw2Var2 = qw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(86);
                                                qw2Var2.E.e.d();
                                                return;
                                            }
                                            cd9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(85);
                                                qw2Var2.y.e.d();
                                                return;
                                            }
                                            cd9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            cd9Var22.I(0);
                            cd9Var22.L(43);
                            qw2Var.y.e.d();
                            return;
                        default:
                            qw2Var.S = (byte) 2;
                            vu5 vu5Var2 = qw2Var.Q;
                            vu5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            vu5Var2.n(z5, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    cd9 cd9Var3 = cd9Var22;
                                    qw2 qw2Var2 = qw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(86);
                                                qw2Var2.E.e.d();
                                                return;
                                            }
                                            cd9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!qw2Var2.Q.g()) {
                                                cd9Var3.L(85);
                                                qw2Var2.y.e.d();
                                                return;
                                            }
                                            cd9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            cd9Var22.I(0);
                            cd9Var22.L(43);
                            qw2Var.E.e.d();
                            return;
                    }
                }
            });
            this.V = new mf0(context);
            this.F = new ow2(this, context, k0cVar);
            ad0 ad0Var = this.n;
            if (ad0Var == null) {
                ad0Var = new ad0(0, Z1);
                this.n = ad0Var;
            }
            this.V.g(Z1.photo, ad0Var);
            this.F.addView(this.V, o6f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.F.k(wi6.M0(2131745677, null), false);
            this.F.getImageView().setVisibility(0);
            this.F.setBackground(p0c.K0(k0cVar, true));
            this.F.g(i12, i13);
            this.F.setOnClickListener(new c0(this, context, Z1, (byte) 26));
            gxb gxbVar4 = new gxb(context, k0cVar);
            this.G = gxbVar4;
            gxbVar4.o(2131231779, wi6.a0(null, null, 2131743155, new Object[0]), false);
            this.G.setBackground(p0c.K0(k0cVar, true));
            this.G.g(i12, i13);
            this.G.setNeedDivider(true);
            this.G.e.setTranslationX(bm.M(4.0f));
            this.G.setOnClickListener(new cd1(this, Z1, (byte) 24));
            TLRPC.UserFull a2 = getMessagesController().a2(this.I);
            if (a2 != null) {
                TLRPC.Photo photo = a2.profile_photo;
                this.U = photo;
                if (photo == null) {
                    this.U = a2.fallback_photo;
                }
            }
            k0();
        }
        pmc pmcVar = new pmc(this, new ka2(this, (byte) 10), new uv2(this, (byte) 1), null);
        this.X = pmcVar;
        pmcVar.z1();
        this.X.setSectionsDrawBackground(true);
        this.X.setOnScrollListener(new lk1(this, frameLayout, (byte) 2));
        frameLayout.addView(this.X, o6f.e(-1, -1, 119));
        if (this.J && this.L) {
            this.Y = true;
        }
        this.X.g3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final boolean d() {
        if (this.T != 1) {
            return true;
        }
        return false;
    }

    public final void d0(TLRPC.User user) {
        this.R = null;
        h0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
        Z1.photo.personal = false;
        TLRPC.UserFull a2 = pk7.u1(this.currentAccount).a2(this.I);
        if (a2 != null) {
            a2.personal_photo = null;
            a2.flags &= -2097153;
            getMessagesStorage().p2(a2, true);
        }
        TLRPC.Photo photo = this.U;
        if (photo != null) {
            Z1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize y = uf4.y(arrayList, 100, false, null, false);
            TLRPC.PhotoSize y2 = uf4.y(arrayList, 1000, false, null, false);
            if (y != null) {
                Z1.photo.photo_small = y.location;
            }
            if (y2 != null) {
                Z1.photo.photo_big = y2.location;
            }
        } else {
            Z1.photo = null;
            Z1.flags &= -33;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(user);
        getMessagesStorage().q1(arrayList2, null, false, true);
        k0();
        getNotificationCenter().k(xw7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yj7 yj7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = pk7.w5;
            if ((intValue & 2) != 0 || (intValue & 4) != 0) {
                j0();
            }
        } else if (i == xw7.k3 && (yj7Var = (yj7) objArr[0]) == this.H) {
            ArrayList arrayList = new ArrayList(yj7Var.b);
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
            arrayList.add(Integer.valueOf(this.a0.i1()));
            xw7.f(this.currentAccount).k(xw7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void f0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        boolean z2;
        vu5 vu5Var = this.Q;
        if (vu5Var.U) {
            return;
        }
        byte b = this.T;
        if (b == 2) {
            this.R = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            tr5 parentLayout = getParentLayout();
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
                    if (zv1Var.a() == this.I && zv1Var.h4 == 0) {
                        zv1Var.rb(false, null);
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
            this.e.n(gu5.e(this.R), "50_50", this.n, getMessagesController().Z1(Long.valueOf(this.I)));
            if (this.T == 2) {
                i0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                pia.B(this.currentAccount);
                tL_messageService.random_id = pia.D();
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
                fc7 fc7Var = new fc7(this.currentAccount, tL_messageService, false, false);
                this.a0 = fc7Var;
                arrayList2.add(fc7Var);
                new ArrayList().add(tL_messageService);
                pk7.u1(this.currentAccount).C5(0, this.I, arrayList2);
                getMessagesController().p4.put(tL_messageService.local_id, vu5Var);
            }
        } else {
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
            if (this.a0 == null && Z1 != null) {
                if (inputFile2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                Z1.flags |= 32;
                TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                Z1.photo = tL_userProfilePhoto;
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
                arrayList3.add(Z1);
                getMessagesStorage().q1(arrayList3, null, false, true);
                getNotificationCenter().k(xw7.e0, new Object[0]);
                xw7 notificationCenter = getNotificationCenter();
                int i2 = pk7.w5;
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
                TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
                TLRPC.UserFull a2 = pk7.u1(this.currentAccount).a2(this.I);
                if (a2 != null) {
                    a2.personal_photo = tL_photos_photo.photo;
                    a2.flags |= 2097152;
                    getMessagesStorage().p2(a2, true);
                }
                if (Z1 != null) {
                    TLRPC.PhotoSize y = uf4.y(arrayList, 100, false, null, false);
                    TLRPC.PhotoSize y2 = uf4.y(arrayList, 1000, false, null, false);
                    if (y != null && fileLocation != null) {
                        uf4.I(this.currentAccount);
                        File M = uf4.M(y, null, true, true);
                        uf4.I(this.currentAccount);
                        uf4.M(fileLocation, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocation.volume_id);
                        sb.append("_");
                        String l = nu9.l(sb, fileLocation.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        fu5.z().P(l, nu9.l(sb2, y.location.local_id, "@50_50"), gu5.l(this.currentAccount, 1, Z1));
                    }
                    if (y2 != null && fileLocation2 != null) {
                        uf4.I(this.currentAccount);
                        File M2 = uf4.M(y2, null, true, true);
                        uf4.I(this.currentAccount);
                        uf4.M(fileLocation2, null, true, true).renameTo(M2);
                    }
                    bk8.a(tL_photos_photo.photo, Z1, true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Z1);
                    getMessagesStorage().q1(arrayList2, null, false, true);
                    getMessagesController().U0(this.I);
                    getNotificationCenter().k(xw7.e0, new Object[0]);
                    getNotificationCenter().k(2, 2);
                    if (getParentActivity() != null) {
                        if (i == 2) {
                            j41.b0(this).V(arrayList2, bm.W2(wi6.a0("UserCustomPhotoSeted", null, 2131743220, Z1.first_name)), null, null).j();
                        } else {
                            j41.b0(this).V(arrayList2, bm.W2(wi6.a0("UserCustomPhotoSeted", null, 2131743220, Z1.first_name)), null, null).j();
                        }
                    }
                }
                this.R = null;
                k0();
            }
        }
    }

    @Override
    public final rn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final bi9 getListViewForSimpleGlass() {
        return this.X;
    }

    @Override
    public final k0c getResourceProvider() {
        return this.r;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
        TLMethod_photos_uploadContactProfilePhoto tLMethod_photos_uploadContactProfilePhoto = new TLMethod_photos_uploadContactProfilePhoto();
        tLMethod_photos_uploadContactProfilePhoto.user_id = getMessagesController().q1(this.I);
        if (inputFile != null) {
            tLMethod_photos_uploadContactProfilePhoto.file = inputFile;
            tLMethod_photos_uploadContactProfilePhoto.flags |= 1;
        }
        if (inputFile2 != null) {
            tLMethod_photos_uploadContactProfilePhoto.video = inputFile2;
            int i2 = tLMethod_photos_uploadContactProfilePhoto.flags;
            tLMethod_photos_uploadContactProfilePhoto.video_start_ts = d;
            tLMethod_photos_uploadContactProfilePhoto.flags = i2 | 6;
        }
        if (videoSize != null) {
            tLMethod_photos_uploadContactProfilePhoto.flags |= 32;
            tLMethod_photos_uploadContactProfilePhoto.video_emoji_markup = videoSize;
        }
        if (i == 1) {
            tLMethod_photos_uploadContactProfilePhoto.suggest = true;
            tLMethod_photos_uploadContactProfilePhoto.flags |= 8;
        } else {
            tLMethod_photos_uploadContactProfilePhoto.save = true;
            tLMethod_photos_uploadContactProfilePhoto.flags |= 16;
        }
        getConnectionsManager().sendRequest(tLMethod_photos_uploadContactProfilePhoto, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                bm.g3(new kw2(qw2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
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
            this.x.addListener(new a8((byte) 23, this, z));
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
        TLRPC.User Z1;
        if (this.f != null && (Z1 = getMessagesController().Z1(Long.valueOf(this.I))) != null) {
            boolean isEmpty = TextUtils.isEmpty(b0());
            TextView textView = this.f;
            if (isEmpty) {
                textView.setText(wi6.M0(2131748072, null));
            } else {
                mh8 g = mh8.g();
                textView.setText(g.f("+" + b0()));
            }
            this.h.setText(wi6.d0(this.currentAccount, Z1, null, null));
            if (this.R == null) {
                mf0 mf0Var = this.e;
                ad0 ad0Var = new ad0(0, Z1);
                this.n = ad0Var;
                mf0Var.g(Z1, ad0Var);
            }
        }
    }

    public final void k0() {
        TLRPC.Photo photo;
        if (this.J) {
            return;
        }
        TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(this.I));
        TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.U) != null) {
            this.V.n(gu5.i(uf4.y(photo.sizes, 1000, false, null, false), this.U), "50_50", this.n, null);
        }
        ad0 ad0Var = this.n;
        if (ad0Var == null) {
            ad0Var = new ad0(0, Z1);
            this.n = ad0Var;
        }
        TLRPC.FileLocation fileLocation = this.R;
        mf0 mf0Var = this.e;
        if (fileLocation == null) {
            mf0Var.g(Z1, ad0Var);
        } else {
            mf0Var.n(gu5.e(fileLocation), "50_50", this.n, getMessagesController().Z1(Long.valueOf(this.I)));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.User user;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, xw7.k3);
        this.I = getArguments().getLong("user_id", 0L);
        this.M = getArguments().getString("phone");
        this.N = getArguments().getString("first_name_card");
        this.O = getArguments().getString("last_name_card");
        this.J = getArguments().getBoolean("addContact", false);
        this.K = getArguments().getBoolean("focus_notes", false);
        SharedPreferences sharedPreferences = pk7.u1(this.currentAccount).Z3;
        this.L = sharedPreferences.getBoolean("dialog_bar_exception" + this.I, false);
        if (this.I != 0) {
            user = getMessagesController().Z1(Long.valueOf(this.I));
        } else {
            user = null;
        }
        vu5 vu5Var = this.Q;
        if (vu5Var != null) {
            vu5Var.a = this;
            vu5Var.b = this;
        }
        this.H = pk7.u1(this.currentAccount).U0(this.I);
        if (user == null || !super.onFragmentCreate()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, xw7.k3);
        vu5 vu5Var = this.Q;
        if (vu5Var != null) {
            vu5Var.c();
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
        TLRPC.User Z1;
        try {
            super.onThemeColorsChanged();
            if (this.e != null && (Z1 = getMessagesController().Z1(Long.valueOf(this.I))) != null) {
                this.n.q(Z1);
                this.e.invalidate();
            }
        } catch (Exception e) {
            zf4.g(e, true);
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

    public qw2(Bundle bundle) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.Q = new vu5(0, true, true);
    }
}
