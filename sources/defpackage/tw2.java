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
public final class tw2 extends e implements qv7, ku5 {
    public avb E;
    public rw2 F;
    public avb G;
    public wi7 H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public String O;
    public sw2 P;
    public final lu5 Q;
    public TLRPC.FileLocation R;
    public byte S;
    public byte T;
    public TLRPC.Photo U;
    public mf0 V;
    public FrameLayout W;
    public akc X;
    public boolean Y;
    public boolean Z;
    public hva a;
    public db7 a0;
    public ax3 b;
    public ax3 c;
    public ax3 d;
    public mf0 e;
    public TextView f;
    public TextView h;
    public ad0 n;
    public final cyb r;
    public RadialProgressView s;
    public n91 w;
    public AnimatorSet x;
    public avb y;

    public tw2(Bundle bundle, cyb cybVar) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.r = cybVar;
        this.Q = new lu5(0, true, true);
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
        bm.f3(new gw2(this, (byte) 0));
    }

    @Override
    public final void V(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        bm.f3(new Runnable() {
            @Override
            public final void run() {
                tw2.this.g0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(gyb.O7));
        hashSet.add(Integer.valueOf(gyb.N7));
        hashSet.add(Integer.valueOf(gyb.M7));
        hashSet.add(Integer.valueOf(gyb.L7));
        hashSet.add(Integer.valueOf(gyb.K7));
        hashSet.add(Integer.valueOf(gyb.J7));
        hashSet.add(Integer.valueOf(gyb.I7));
        hashSet.add(Integer.valueOf(gyb.D7));
        hashSet.add(Integer.valueOf(gyb.f6));
        hashSet.add(Integer.valueOf(gyb.e6));
        hashSet.add(Integer.valueOf(gyb.B6));
        hashSet.add(Integer.valueOf(gyb.n8));
        hashSet.add(Integer.valueOf(gyb.u8));
    }

    public final String c0() {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
            return X1.phone;
        }
        return this.M;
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
        eva evaVar = this.simpleActionBar;
        if (z) {
            evaVar.setTitle(ki6.M0(2131747994, null));
        } else {
            evaVar.setTitle(ki6.M0(2131751241, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw2(this));
        eva evaVar2 = this.simpleActionBar;
        if (this.J) {
            i = 2131751712;
        } else {
            i = 2131745586;
        }
        this.a = evaVar2.C(1, ki6.M0(i, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W = frameLayout2;
        int i8 = gyb.X5;
        cyb cybVar = this.r;
        izb.h(i8, cybVar, frameLayout2);
        mf0 mf0Var = new mf0(context);
        this.e = mf0Var;
        mf0Var.setRoundRadius(bm.M(32.0f));
        FrameLayout frameLayout3 = this.W;
        mf0 mf0Var2 = this.e;
        int i9 = 3;
        if (ki6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout3.addView(mf0Var2, l3f.d(64, 64.0f, i2 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        n91 n91Var = new n91(this, context, paint, (byte) 5);
        this.w = n91Var;
        FrameLayout frameLayout4 = this.W;
        if (ki6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        frameLayout4.addView(n91Var, l3f.d(64, 64.0f, i3 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(bm.M(30.0f));
        this.s.setProgressColor(-1);
        this.s.setNoProgress(false);
        FrameLayout frameLayout5 = this.W;
        RadialProgressView radialProgressView2 = this.s;
        if (ki6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout5.addView(radialProgressView2, l3f.d(64, 64.0f, i4 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        j0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        izb.X(textView, gyb.A6, cybVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView textView3 = this.f;
        if (ki6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView3.setGravity(i5);
        this.f.setTypeface(bm.o());
        FrameLayout frameLayout6 = this.W;
        TextView textView4 = this.f;
        boolean z2 = ki6.a0;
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
        TextView l = ft8.l(frameLayout6, textView4, l3f.d(-2, -2.0f, i10, f, 25.66f, f2, 0.0f), context);
        this.h = l;
        izb.X(l, gyb.u6, cybVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        TextView textView5 = this.h;
        if (ki6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView5.setGravity(i7);
        FrameLayout frameLayout7 = this.W;
        TextView textView6 = this.h;
        boolean z3 = ki6.a0;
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
        frameLayout7.addView(textView6, l3f.d(-2, -2.0f, i11, f3, 49.66f, f4, 0.0f));
        ax3 ax3Var = new ax3(context, ki6.M0(2131750648, null), false, false, -1, this.r);
        this.b = ax3Var;
        ax3Var.d.setImeOptions(5);
        izb.h(i8, cybVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final tw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                tw2 tw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        tw2Var.c.d.requestFocus();
                        zw3 zw3Var = tw2Var.c.d;
                        zw3Var.setSelection(zw3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            tw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            tw2Var.d.d.requestFocus();
                            tw2Var.d.d.setSelection(tw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        tw2Var.a.performClick();
                        return true;
                }
            }
        });
        this.b.d.setOnFocusChangeListener(new Object());
        this.b.setText(this.N);
        ax3 ax3Var2 = new ax3(context, ki6.M0(2131748750, null), false, false, -1, this.r);
        this.c = ax3Var2;
        ax3Var2.d.setImeOptions(5);
        izb.h(i8, cybVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final tw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                tw2 tw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        tw2Var.c.d.requestFocus();
                        zw3 zw3Var = tw2Var.c.d;
                        zw3Var.setSelection(zw3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            tw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            tw2Var.d.d.requestFocus();
                            tw2Var.d.d.setSelection(tw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        tw2Var.a.performClick();
                        return true;
                }
            }
        });
        this.c.setText(this.O);
        ax3 ax3Var3 = new ax3(context, ki6.M0(2131754388, null), true, true, getMessagesController().n4.G.f(), this.r);
        this.d = ax3Var3;
        izb.G(ax3Var3.d, gyb.Rc, cybVar);
        this.d.d.setImeOptions(6);
        izb.h(i8, cybVar, this.d);
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final tw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                tw2 tw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        tw2Var.c.d.requestFocus();
                        zw3 zw3Var = tw2Var.c.d;
                        zw3Var.setSelection(zw3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            tw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            tw2Var.d.d.requestFocus();
                            tw2Var.d.d.setSelection(tw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        tw2Var.a.performClick();
                        return true;
                }
            }
        });
        if (!this.J) {
            final TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            avb avbVar = new avb(context, cybVar);
            this.y = avbVar;
            avbVar.o(2131232057, ki6.a0(null, null, 2131743954, X1.first_name), true);
            this.y.setBackground(gyb.J0(cybVar, true));
            avb avbVar2 = this.y;
            int i12 = gyb.p6;
            int i13 = gyb.o6;
            avbVar2.g(i12, i13);
            final gb9 gb9Var = new gb9(2131624136, bm.M(50.0f), bm.M(50.0f), false, null);
            this.y.e.setTranslationX(-bm.M(8.0f));
            this.y.e.setAnimation(gb9Var);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final tw2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final gb9 gb9Var2 = gb9Var;
                    TLRPC.User user = X1;
                    final tw2 tw2Var = this.b;
                    switch (b) {
                        case 0:
                            tw2Var.S = (byte) 1;
                            lu5 lu5Var = tw2Var.Q;
                            lu5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            lu5Var.n(z4, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    gb9 gb9Var3 = gb9Var2;
                                    tw2 tw2Var2 = tw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(86);
                                                tw2Var2.E.e.d();
                                                return;
                                            }
                                            gb9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(85);
                                                tw2Var2.y.e.d();
                                                return;
                                            }
                                            gb9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            gb9Var2.I(0);
                            gb9Var2.L(43);
                            tw2Var.y.e.d();
                            return;
                        default:
                            tw2Var.S = (byte) 2;
                            lu5 lu5Var2 = tw2Var.Q;
                            lu5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            lu5Var2.n(z5, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    gb9 gb9Var3 = gb9Var2;
                                    tw2 tw2Var2 = tw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(86);
                                                tw2Var2.E.e.d();
                                                return;
                                            }
                                            gb9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(85);
                                                tw2Var2.y.e.d();
                                                return;
                                            }
                                            gb9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            gb9Var2.I(0);
                            gb9Var2.L(43);
                            tw2Var.E.e.d();
                            return;
                    }
                }
            });
            avb avbVar3 = new avb(context, cybVar);
            this.E = avbVar3;
            avbVar3.o(2131232057, ki6.a0(null, null, 2131743237, X1.first_name), false);
            this.E.setBackground(gyb.J0(cybVar, true));
            this.E.g(i12, i13);
            final gb9 gb9Var2 = new gb9(2131623965, bm.M(50.0f), bm.M(50.0f), false, null);
            this.E.e.setTranslationX(-bm.M(8.0f));
            this.E.e.setAnimation(gb9Var2);
            this.E.setOnClickListener(new View.OnClickListener(this) {
                public final tw2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final gb9 gb9Var22 = gb9Var2;
                    TLRPC.User user = X1;
                    final tw2 tw2Var = this.b;
                    switch (b) {
                        case 0:
                            tw2Var.S = (byte) 1;
                            lu5 lu5Var = tw2Var.Q;
                            lu5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            lu5Var.n(z4, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    gb9 gb9Var3 = gb9Var22;
                                    tw2 tw2Var2 = tw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(86);
                                                tw2Var2.E.e.d();
                                                return;
                                            }
                                            gb9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(85);
                                                tw2Var2.y.e.d();
                                                return;
                                            }
                                            gb9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            gb9Var22.I(0);
                            gb9Var22.L(43);
                            tw2Var.y.e.d();
                            return;
                        default:
                            tw2Var.S = (byte) 2;
                            lu5 lu5Var2 = tw2Var.Q;
                            lu5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            lu5Var2.n(z5, new vc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    gb9 gb9Var3 = gb9Var22;
                                    tw2 tw2Var2 = tw2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(86);
                                                tw2Var2.E.e.d();
                                                return;
                                            }
                                            gb9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!tw2Var2.Q.g()) {
                                                gb9Var3.L(85);
                                                tw2Var2.y.e.d();
                                                return;
                                            }
                                            gb9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            gb9Var22.I(0);
                            gb9Var22.L(43);
                            tw2Var.E.e.d();
                            return;
                    }
                }
            });
            this.V = new mf0(context);
            this.F = new rw2(this, context, cybVar);
            ad0 ad0Var = this.n;
            if (ad0Var == null) {
                ad0Var = new ad0(0, X1);
                this.n = ad0Var;
            }
            this.V.g(X1.photo, ad0Var);
            this.F.addView(this.V, l3f.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.F.k(ki6.M0(2131745727, null), false);
            this.F.getImageView().setVisibility(0);
            this.F.setBackground(gyb.J0(cybVar, true));
            this.F.g(i12, i13);
            this.F.setOnClickListener(new c0(this, context, X1, (byte) 26));
            avb avbVar4 = new avb(context, cybVar);
            this.G = avbVar4;
            avbVar4.o(2131231775, ki6.a0(null, null, 2131743236, new Object[0]), false);
            this.G.setBackground(gyb.J0(cybVar, true));
            this.G.g(i12, i13);
            this.G.setNeedDivider(true);
            this.G.e.setTranslationX(bm.M(4.0f));
            this.G.setOnClickListener(new fd1(this, X1, (byte) 24));
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.I);
            if (Y1 != null) {
                TLRPC.Photo photo = Y1.profile_photo;
                this.U = photo;
                if (photo == null) {
                    this.U = Y1.fallback_photo;
                }
            }
            l0();
        }
        akc akcVar = new akc(this, new la2(this, (byte) 10), new ow2(this, (byte) 0), null);
        this.X = akcVar;
        akcVar.y1();
        this.X.setSectionsDrawBackground(true);
        this.X.setOnScrollListener(new ok1(this, frameLayout, (byte) 2));
        frameLayout.addView(this.X, l3f.e(-1, -1, 119));
        if (this.J && this.L) {
            this.Y = true;
        }
        this.X.h3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0(TL_account.TL_birthday tL_birthday) {
        TLRPC.TL_users_suggestBirthday tL_users_suggestBirthday = new TLRPC.TL_users_suggestBirthday();
        tL_users_suggestBirthday.id = getMessagesController().o1(this.I);
        tL_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_suggestBirthday, new tf(this, (byte) 15));
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        wi7 wi7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = oj7.w5;
            if ((intValue & 2) != 0 || (intValue & 4) != 0) {
                k0();
            }
        } else if (i == uv7.h3 && (wi7Var = (wi7) objArr[0]) == this.H) {
            ArrayList arrayList = new ArrayList(wi7Var.b);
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
                l0();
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

    public final void e0(TLRPC.User user) {
        this.R = null;
        i0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        X1.photo.personal = false;
        TLRPC.UserFull Y1 = oj7.s1(this.currentAccount).Y1(this.I);
        if (Y1 != null) {
            Y1.personal_photo = null;
            Y1.flags &= -2097153;
            getMessagesStorage().p2(Y1, true);
        }
        TLRPC.Photo photo = this.U;
        if (photo != null) {
            X1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize x = xf4.x(arrayList, 100, false, null, false);
            TLRPC.PhotoSize x2 = xf4.x(arrayList, 1000, false, null, false);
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
        getMessagesStorage().q1(arrayList2, null, false, true);
        l0();
        getNotificationCenter().k(uv7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void f0() {
        if (this.a0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.a0.f1()));
            uv7.f(this.currentAccount).k(uv7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void g0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        boolean z2;
        lu5 lu5Var = this.Q;
        if (lu5Var.U) {
            return;
        }
        byte b = this.T;
        if (b == 2) {
            this.R = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            ir5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof gw1) {
                    gw1 gw1Var = (gw1) eVar;
                    e eVar2 = lastFragment;
                    if (gw1Var.a() == this.I && gw1Var.g4 == 0) {
                        gw1Var.pb(false, null);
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
            this.e.n(vt5.e(this.R), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
            if (this.T == 2) {
                j0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                tga.B(this.currentAccount);
                tL_messageService.random_id = tga.D();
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
                db7 db7Var = new db7(this.currentAccount, tL_messageService, false, false);
                this.a0 = db7Var;
                arrayList2.add(db7Var);
                new ArrayList().add(tL_messageService);
                oj7.s1(this.currentAccount).A5(0, this.I, arrayList2);
                getMessagesController().p4.put(tL_messageService.local_id, lu5Var);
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
                getMessagesStorage().q1(arrayList3, null, false, true);
                getNotificationCenter().k(uv7.e0, new Object[0]);
                uv7 notificationCenter = getNotificationCenter();
                int i2 = oj7.w5;
                notificationCenter.k(2, 2);
            }
            i0(this.R, photoSize2.location, inputFile, inputFile2, videoSize, d, this.T);
            j0(false, true);
        }
        l0();
    }

    @Override
    public final bm8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final gg9 getListViewForSimpleGlass() {
        return this.X;
    }

    @Override
    public final cyb getResourceProvider() {
        return this.r;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.a0 == null) {
            if ((fileLocation != null || inputFile != null) && tLObject != null) {
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
                TLRPC.UserFull Y1 = oj7.s1(this.currentAccount).Y1(this.I);
                if (Y1 != null) {
                    Y1.personal_photo = tL_photos_photo.photo;
                    Y1.flags |= 2097152;
                    getMessagesStorage().p2(Y1, true);
                }
                if (X1 != null) {
                    TLRPC.PhotoSize x = xf4.x(arrayList, 100, false, null, false);
                    TLRPC.PhotoSize x2 = xf4.x(arrayList, 1000, false, null, false);
                    if (x != null && fileLocation != null) {
                        xf4.H(this.currentAccount);
                        File L = xf4.L(x, null, true, true);
                        xf4.H(this.currentAccount);
                        xf4.L(fileLocation, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocation.volume_id);
                        sb.append("_");
                        String k = ss9.k(sb, fileLocation.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        ut5.z().P(k, ss9.k(sb2, x.location.local_id, "@50_50"), vt5.l(this.currentAccount, 1, X1));
                    }
                    if (x2 != null && fileLocation2 != null) {
                        xf4.H(this.currentAccount);
                        File L2 = xf4.L(x2, null, true, true);
                        xf4.H(this.currentAccount);
                        xf4.L(fileLocation2, null, true, true).renameTo(L2);
                    }
                    mi8.a(tL_photos_photo.photo, X1, true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(X1);
                    getMessagesStorage().q1(arrayList2, null, false, true);
                    getMessagesController().U0(this.I);
                    getNotificationCenter().k(uv7.e0, new Object[0]);
                    getNotificationCenter().k(2, 2);
                    if (getParentActivity() != null) {
                        if (i == 2) {
                            m41.b0(this).V(arrayList2, bm.V2(ki6.a0("UserCustomPhotoSeted", null, 2131743301, X1.first_name)), null, null).j();
                        } else {
                            m41.b0(this).V(arrayList2, bm.V2(ki6.a0("UserCustomPhotoSeted", null, 2131743301, X1.first_name)), null, null).j();
                        }
                    }
                }
                this.R = null;
                l0();
            }
        }
    }

    public final void i0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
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
                bm.f3(new mw2(tw2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
            }
        });
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0(boolean z, boolean z2) {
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

    public final void k0() {
        TLRPC.User X1;
        if (this.f != null && (X1 = getMessagesController().X1(Long.valueOf(this.I))) != null) {
            boolean isEmpty = TextUtils.isEmpty(c0());
            TextView textView = this.f;
            if (isEmpty) {
                textView.setText(ki6.M0(2131748121, null));
            } else {
                yf8 g = yf8.g();
                textView.setText(g.f("+" + c0()));
            }
            this.h.setText(ki6.d0(this.currentAccount, X1, null, null));
            if (this.R == null) {
                mf0 mf0Var = this.e;
                ad0 ad0Var = new ad0(0, X1);
                this.n = ad0Var;
                mf0Var.g(X1, ad0Var);
            }
        }
    }

    public final void l0() {
        TLRPC.Photo photo;
        if (this.J) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.U) != null) {
            this.V.n(vt5.i(xf4.x(photo.sizes, 1000, false, null, false), this.U), "50_50", this.n, null);
        }
        ad0 ad0Var = this.n;
        if (ad0Var == null) {
            ad0Var = new ad0(0, X1);
            this.n = ad0Var;
        }
        TLRPC.FileLocation fileLocation = this.R;
        mf0 mf0Var = this.e;
        if (fileLocation == null) {
            mf0Var.g(X1, ad0Var);
        } else {
            mf0Var.n(vt5.e(fileLocation), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.User user;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, uv7.h3);
        this.I = getArguments().getLong("user_id", 0L);
        this.M = getArguments().getString("phone");
        this.N = getArguments().getString("first_name_card");
        this.O = getArguments().getString("last_name_card");
        this.J = getArguments().getBoolean("addContact", false);
        this.K = getArguments().getBoolean("focus_notes", false);
        SharedPreferences sharedPreferences = oj7.s1(this.currentAccount).Z3;
        this.L = sharedPreferences.getBoolean("dialog_bar_exception" + this.I, false);
        if (this.I != 0) {
            user = getMessagesController().X1(Long.valueOf(this.I));
        } else {
            user = null;
        }
        lu5 lu5Var = this.Q;
        if (lu5Var != null) {
            lu5Var.a = this;
            lu5Var.b = this;
        }
        this.H = oj7.s1(this.currentAccount).U0(this.I);
        if (user == null || !super.onFragmentCreate()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, uv7.h3);
        lu5 lu5Var = this.Q;
        if (lu5Var != null) {
            lu5Var.c();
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
        k0();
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
            cg4.g(e, true);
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

    public tw2(Bundle bundle) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.Q = new lu5(0, true, true);
    }
}
