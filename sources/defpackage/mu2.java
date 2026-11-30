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
public final class mu2 extends e implements hq7, bq5 {
    public pob E;
    public ku2 F;
    public pob G;
    public ne7 H;
    public long I;
    public boolean J;
    public boolean K;
    public boolean L;
    public String M;
    public String N;
    public String O;
    public lu2 P;
    public final cq5 Q;
    public TLRPC.FileLocation R;
    public byte S;
    public byte T;
    public TLRPC.Photo U;
    public de0 V;
    public FrameLayout W;
    public odc X;
    public boolean Y;
    public boolean Z;
    public fpa a;
    public a77 a0;
    public nu3 b;
    public nu3 c;
    public nu3 d;
    public de0 e;
    public TextView f;
    public TextView h;
    public rb0 n;
    public final trb r;
    public RadialProgressView s;
    public b81 w;
    public AnimatorSet x;
    public pob y;

    public mu2(Bundle bundle, trb trbVar) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.r = trbVar;
        this.Q = new cq5(0, true, true);
    }

    @Override
    public final void G(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void N(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.T = this.S;
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void S() {
        hl.d3(new zt2(this, (byte) 0));
    }

    @Override
    public final void T(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        hl.d3(new Runnable() {
            @Override
            public final void run() {
                mu2.this.e0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
    }

    public final String a0() {
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        if (X1 != null && !TextUtils.isEmpty(X1.phone)) {
            return X1.phone;
        }
        return this.M;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(xrb.U7));
        hashSet.add(Integer.valueOf(xrb.T7));
        hashSet.add(Integer.valueOf(xrb.S7));
        hashSet.add(Integer.valueOf(xrb.R7));
        hashSet.add(Integer.valueOf(xrb.Q7));
        hashSet.add(Integer.valueOf(xrb.P7));
        hashSet.add(Integer.valueOf(xrb.O7));
        hashSet.add(Integer.valueOf(xrb.J7));
        hashSet.add(Integer.valueOf(xrb.l6));
        hashSet.add(Integer.valueOf(xrb.k6));
        hashSet.add(Integer.valueOf(xrb.H6));
        hashSet.add(Integer.valueOf(xrb.t8));
        hashSet.add(Integer.valueOf(xrb.A8));
    }

    public final void b0(TL_account.TL_birthday tL_birthday) {
        TLRPC.TL_users_suggestBirthday tL_users_suggestBirthday = new TLRPC.TL_users_suggestBirthday();
        tL_users_suggestBirthday.id = getMessagesController().o1(this.I);
        tL_users_suggestBirthday.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_users_suggestBirthday, new ye(this, (byte) 15));
    }

    public final void c0(TLRPC.User user) {
        this.R = null;
        g0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        X1.photo.personal = false;
        TLRPC.UserFull Y1 = ef7.s1(this.currentAccount).Y1(this.I);
        if (Y1 != null) {
            Y1.personal_photo = null;
            Y1.flags &= -2097153;
            getMessagesStorage().l2(Y1, true);
        }
        TLRPC.Photo photo = this.U;
        if (photo != null) {
            X1.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize x = zc4.x(arrayList, 100, false, null, false);
            TLRPC.PhotoSize x2 = zc4.x(arrayList, 1000, false, null, false);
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
        getMessagesStorage().n1(arrayList2, null, false, true);
        j0();
        getNotificationCenter().k(lq7.c0, new Object[0]);
        getNotificationCenter().k(2, 2);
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
        cpa cpaVar = this.simpleActionBar;
        if (z) {
            cpaVar.setTitle(xd6.M0(2131748029, null));
        } else {
            cpaVar.setTitle(xd6.M0(2131751239, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new iu2(this));
        cpa cpaVar2 = this.simpleActionBar;
        if (this.J) {
            i = 2131751710;
        } else {
            i = 2131745666;
        }
        this.a = cpaVar2.t(xd6.M0(i, null));
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.W = frameLayout2;
        int i8 = xrb.d6;
        trb trbVar = this.r;
        vsb.h(i8, trbVar, frameLayout2);
        de0 de0Var = new de0(context);
        this.e = de0Var;
        de0Var.setRoundRadius(hl.M(32.0f));
        FrameLayout frameLayout3 = this.W;
        de0 de0Var2 = this.e;
        int i9 = 3;
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout3.addView(de0Var2, rwe.d(64, 64.0f, i2 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        b81 b81Var = new b81(this, context, paint, (byte) 6);
        this.w = b81Var;
        FrameLayout frameLayout4 = this.W;
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        frameLayout4.addView(b81Var, rwe.d(64, 64.0f, i3 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(hl.M(30.0f));
        this.s.setProgressColor(-1);
        this.s.setNoProgress(false);
        FrameLayout frameLayout5 = this.W;
        RadialProgressView radialProgressView2 = this.s;
        if (xd6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout5.addView(radialProgressView2, rwe.d(64, 64.0f, i4 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        h0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        vsb.X(textView, xrb.G6, trbVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView textView3 = this.f;
        if (xd6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView3.setGravity(i5);
        this.f.setTypeface(hl.o());
        FrameLayout frameLayout6 = this.W;
        TextView textView4 = this.f;
        boolean z2 = xd6.a0;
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
        TextView l = tn8.l(frameLayout6, textView4, rwe.d(-2, -2.0f, i10, f, 25.66f, f2, 0.0f), context);
        this.h = l;
        vsb.X(l, xrb.A6, trbVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        TextView textView5 = this.h;
        if (xd6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView5.setGravity(i7);
        FrameLayout frameLayout7 = this.W;
        TextView textView6 = this.h;
        boolean z3 = xd6.a0;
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
        frameLayout7.addView(textView6, rwe.d(-2, -2.0f, i11, f3, 49.66f, f4, 0.0f));
        nu3 nu3Var = new nu3(context, xd6.M0(2131750646, null), false, false, -1, this.r);
        this.b = nu3Var;
        nu3Var.d.setImeOptions(5);
        vsb.h(i8, trbVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final mu2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                mu2 mu2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        mu2Var.c.d.requestFocus();
                        mu3 mu3Var = mu2Var.c.d;
                        mu3Var.setSelection(mu3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            mu2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            mu2Var.d.d.requestFocus();
                            mu2Var.d.d.setSelection(mu2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        mu2Var.a.performClick();
                        return true;
                }
            }
        });
        this.b.d.setOnFocusChangeListener(new Object());
        this.b.setText(this.N);
        nu3 nu3Var2 = new nu3(context, xd6.M0(2131748778, null), false, false, -1, this.r);
        this.c = nu3Var2;
        nu3Var2.d.setImeOptions(5);
        vsb.h(i8, trbVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final mu2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                mu2 mu2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        mu2Var.c.d.requestFocus();
                        mu3 mu3Var = mu2Var.c.d;
                        mu3Var.setSelection(mu3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            mu2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            mu2Var.d.d.requestFocus();
                            mu2Var.d.d.setSelection(mu2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        mu2Var.a.performClick();
                        return true;
                }
            }
        });
        this.c.setText(this.O);
        nu3 nu3Var3 = new nu3(context, xd6.M0(2131754388, null), true, true, getMessagesController().l4.E.f(), this.r);
        this.d = nu3Var3;
        vsb.G(nu3Var3.d, xrb.Xc, trbVar);
        this.d.d.setImeOptions(6);
        vsb.h(i8, trbVar, this.d);
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final mu2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                mu2 mu2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        mu2Var.c.d.requestFocus();
                        mu3 mu3Var = mu2Var.c.d;
                        mu3Var.setSelection(mu3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            mu2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            mu2Var.d.d.requestFocus();
                            mu2Var.d.d.setSelection(mu2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        mu2Var.a.performClick();
                        return true;
                }
            }
        });
        if (!this.J) {
            final TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
            pob pobVar = new pob(context, trbVar);
            this.y = pobVar;
            pobVar.o(2131232055, xd6.a0(null, null, 2131744043, X1.first_name), true);
            this.y.setBackground(xrb.K0(trbVar, true));
            pob pobVar2 = this.y;
            int i12 = xrb.v6;
            int i13 = xrb.u6;
            pobVar2.g(i12, i13);
            final p59 p59Var = new p59(2131624135, hl.M(50.0f), hl.M(50.0f), false, null);
            this.y.e.setTranslationX(-hl.M(8.0f));
            this.y.e.setAnimation(p59Var);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final mu2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final p59 p59Var2 = p59Var;
                    TLRPC.User user = X1;
                    final mu2 mu2Var = this.b;
                    switch (b) {
                        case 0:
                            mu2Var.S = (byte) 1;
                            cq5 cq5Var = mu2Var.Q;
                            cq5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            cq5Var.n(z4, new kc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    p59 p59Var3 = p59Var2;
                                    mu2 mu2Var2 = mu2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!mu2Var2.Q.g()) {
                                                p59Var3.K(86);
                                                mu2Var2.E.e.d();
                                                return;
                                            }
                                            p59Var3.I(0, false, false);
                                            return;
                                        default:
                                            if (!mu2Var2.Q.g()) {
                                                p59Var3.K(85);
                                                mu2Var2.y.e.d();
                                                return;
                                            }
                                            p59Var3.I(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            p59Var2.H(0);
                            p59Var2.K(43);
                            mu2Var.y.e.d();
                            return;
                        default:
                            mu2Var.S = (byte) 2;
                            cq5 cq5Var2 = mu2Var.Q;
                            cq5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            cq5Var2.n(z5, new kc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    p59 p59Var3 = p59Var2;
                                    mu2 mu2Var2 = mu2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!mu2Var2.Q.g()) {
                                                p59Var3.K(86);
                                                mu2Var2.E.e.d();
                                                return;
                                            }
                                            p59Var3.I(0, false, false);
                                            return;
                                        default:
                                            if (!mu2Var2.Q.g()) {
                                                p59Var3.K(85);
                                                mu2Var2.y.e.d();
                                                return;
                                            }
                                            p59Var3.I(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            p59Var2.H(0);
                            p59Var2.K(43);
                            mu2Var.E.e.d();
                            return;
                    }
                }
            });
            pob pobVar3 = new pob(context, trbVar);
            this.E = pobVar3;
            pobVar3.o(2131232055, xd6.a0(null, null, 2131743326, X1.first_name), false);
            this.E.setBackground(xrb.K0(trbVar, true));
            this.E.g(i12, i13);
            final p59 p59Var2 = new p59(2131623965, hl.M(50.0f), hl.M(50.0f), false, null);
            this.E.e.setTranslationX(-hl.M(8.0f));
            this.E.e.setAnimation(p59Var2);
            this.E.setOnClickListener(new View.OnClickListener(this) {
                public final mu2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final p59 p59Var22 = p59Var2;
                    TLRPC.User user = X1;
                    final mu2 mu2Var = this.b;
                    switch (b) {
                        case 0:
                            mu2Var.S = (byte) 1;
                            cq5 cq5Var = mu2Var.Q;
                            cq5Var.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            cq5Var.n(z4, new kc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    p59 p59Var3 = p59Var22;
                                    mu2 mu2Var2 = mu2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!mu2Var2.Q.g()) {
                                                p59Var3.K(86);
                                                mu2Var2.E.e.d();
                                                return;
                                            }
                                            p59Var3.I(0, false, false);
                                            return;
                                        default:
                                            if (!mu2Var2.Q.g()) {
                                                p59Var3.K(85);
                                                mu2Var2.y.e.d();
                                                return;
                                            }
                                            p59Var3.I(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            p59Var22.H(0);
                            p59Var22.K(43);
                            mu2Var.y.e.d();
                            return;
                        default:
                            mu2Var.S = (byte) 2;
                            cq5 cq5Var2 = mu2Var.Q;
                            cq5Var2.M = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            cq5Var2.n(z5, new kc((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b2 = r3;
                                    p59 p59Var3 = p59Var22;
                                    mu2 mu2Var2 = mu2Var;
                                    switch (b2) {
                                        case 0:
                                            if (!mu2Var2.Q.g()) {
                                                p59Var3.K(86);
                                                mu2Var2.E.e.d();
                                                return;
                                            }
                                            p59Var3.I(0, false, false);
                                            return;
                                        default:
                                            if (!mu2Var2.Q.g()) {
                                                p59Var3.K(85);
                                                mu2Var2.y.e.d();
                                                return;
                                            }
                                            p59Var3.I(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            p59Var22.H(0);
                            p59Var22.K(43);
                            mu2Var.E.e.d();
                            return;
                    }
                }
            });
            this.V = new de0(context);
            this.F = new ku2(this, context, trbVar);
            rb0 rb0Var = this.n;
            if (rb0Var == null) {
                rb0Var = new rb0(0, X1);
                this.n = rb0Var;
            }
            this.V.g(X1.photo, rb0Var);
            this.F.addView(this.V, rwe.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.F.k(xd6.M0(2131745807, null), false);
            this.F.getImageView().setVisibility(0);
            this.F.setBackground(xrb.K0(trbVar, true));
            this.F.g(i12, i13);
            this.F.setOnClickListener(new c0(this, context, X1, (byte) 26));
            pob pobVar4 = new pob(context, trbVar);
            this.G = pobVar4;
            pobVar4.o(2131231774, xd6.a0(null, null, 2131743325, new Object[0]), false);
            this.G.setBackground(xrb.K0(trbVar, true));
            this.G.g(i12, i13);
            this.G.setNeedDivider(true);
            this.G.e.setTranslationX(hl.M(4.0f));
            this.G.setOnClickListener(new ub1(this, X1, (byte) 24));
            TLRPC.UserFull Y1 = getMessagesController().Y1(this.I);
            if (Y1 != null) {
                TLRPC.Photo photo = Y1.profile_photo;
                this.U = photo;
                if (photo == null) {
                    this.U = Y1.fallback_photo;
                }
            }
            j0();
        }
        odc odcVar = new odc(this, new u82(this, (byte) 10), new hu2(this, (byte) 0), null);
        this.X = odcVar;
        odcVar.u1();
        this.X.setSectionsDrawBackground(true);
        this.X.setOnScrollListener(new dj1(this, frameLayout, (byte) 2));
        frameLayout.addView(this.X, rwe.e(-1, -1, 119));
        if (this.J && this.L) {
            this.Y = true;
        }
        this.X.g3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    public final void d0() {
        if (this.a0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.a0.e1()));
            lq7.f(this.currentAccount).k(lq7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ne7 ne7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = ef7.s5;
            if ((intValue & 2) != 0 || (intValue & 4) != 0) {
                i0();
            }
        } else if (i == lq7.f3 && (ne7Var = (ne7) objArr[0]) == this.H) {
            ArrayList arrayList = new ArrayList(ne7Var.b);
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
                j0();
            }
        }
    }

    public final void e0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        boolean z2;
        cq5 cq5Var = this.Q;
        if (cq5Var.U) {
            return;
        }
        byte b = this.T;
        if (b == 2) {
            this.R = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            zm5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof cv1) {
                    cv1 cv1Var = (cv1) eVar;
                    e eVar2 = lastFragment;
                    if (cv1Var.a() == this.I && cv1Var.g4 == 0) {
                        cv1Var.rb(false, null);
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
            this.e.n(mp5.e(this.R), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
            if (this.T == 2) {
                h0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                kba.B(this.currentAccount);
                tL_messageService.random_id = kba.D();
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
                a77 a77Var = new a77(this.currentAccount, tL_messageService, false, false);
                this.a0 = a77Var;
                arrayList2.add(a77Var);
                new ArrayList().add(tL_messageService);
                ef7.s1(this.currentAccount).z5(0, this.I, arrayList2);
                getMessagesController().n4.put(tL_messageService.local_id, cq5Var);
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
                getMessagesStorage().n1(arrayList3, null, false, true);
                getNotificationCenter().k(lq7.c0, new Object[0]);
                lq7 notificationCenter = getNotificationCenter();
                int i2 = ef7.s5;
                notificationCenter.k(2, 2);
            }
            g0(this.R, photoSize2.location, inputFile, inputFile2, videoSize, d, this.T);
            h0(false, true);
        }
        j0();
    }

    @Override
    public final boolean f() {
        if (this.T != 1) {
            return true;
        }
        return false;
    }

    public final void f0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.a0 == null) {
            if ((fileLocation != null || inputFile != null) && tLObject != null) {
                TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
                TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
                TLRPC.UserFull Y1 = ef7.s1(this.currentAccount).Y1(this.I);
                if (Y1 != null) {
                    Y1.personal_photo = tL_photos_photo.photo;
                    Y1.flags |= 2097152;
                    getMessagesStorage().l2(Y1, true);
                }
                if (X1 != null) {
                    TLRPC.PhotoSize x = zc4.x(arrayList, 100, false, null, false);
                    TLRPC.PhotoSize x2 = zc4.x(arrayList, 1000, false, null, false);
                    if (x != null && fileLocation != null) {
                        zc4.H(this.currentAccount);
                        File K = zc4.K(x, null, true, true);
                        zc4.H(this.currentAccount);
                        zc4.K(fileLocation, null, true, true).renameTo(K);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocation.volume_id);
                        sb.append("_");
                        String k = jl9.k(sb, fileLocation.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        lp5.z().O(k, jl9.k(sb2, x.location.local_id, "@50_50"), mp5.l(this.currentAccount, 1, X1));
                    }
                    if (x2 != null && fileLocation2 != null) {
                        zc4.H(this.currentAccount);
                        File K2 = zc4.K(x2, null, true, true);
                        zc4.H(this.currentAccount);
                        zc4.K(fileLocation2, null, true, true).renameTo(K2);
                    }
                    ad8.a(tL_photos_photo.photo, X1, true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(X1);
                    getMessagesStorage().n1(arrayList2, null, false, true);
                    getMessagesController().U0(this.I);
                    getNotificationCenter().k(lq7.c0, new Object[0]);
                    getNotificationCenter().k(2, 2);
                    if (getParentActivity() != null) {
                        if (i == 2) {
                            e31.b0(this).V(arrayList2, hl.T2(xd6.a0("UserCustomPhotoSeted", null, 2131743390, X1.first_name)), null, null).j();
                        } else {
                            e31.b0(this).V(arrayList2, hl.T2(xd6.a0("UserCustomPhotoSeted", null, 2131743390, X1.first_name)), null, null).j();
                        }
                    }
                }
                this.R = null;
                j0();
            }
        }
    }

    public final void g0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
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
                hl.d3(new fu2(mu2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
            }
        });
    }

    @Override
    public final ng8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final ra9 getListViewForSimpleGlass() {
        return this.X;
    }

    @Override
    public final trb getResourceProvider() {
        return this.r;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(boolean z, boolean z2) {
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

    public final void i0() {
        TLRPC.User X1;
        if (this.f != null && (X1 = getMessagesController().X1(Long.valueOf(this.I))) != null) {
            boolean isEmpty = TextUtils.isEmpty(a0());
            TextView textView = this.f;
            if (isEmpty) {
                textView.setText(xd6.M0(2131748156, null));
            } else {
                ka8 f = ka8.f();
                textView.setText(f.e("+" + a0()));
            }
            this.h.setText(xd6.d0(this.currentAccount, X1, null, null));
            if (this.R == null) {
                de0 de0Var = this.e;
                rb0 rb0Var = new rb0(0, X1);
                this.n = rb0Var;
                de0Var.g(X1, rb0Var);
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        TLRPC.Photo photo;
        if (this.J) {
            return;
        }
        TLRPC.User X1 = getMessagesController().X1(Long.valueOf(this.I));
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.U) != null) {
            this.V.n(mp5.i(zc4.x(photo.sizes, 1000, false, null, false), this.U), "50_50", this.n, null);
        }
        rb0 rb0Var = this.n;
        if (rb0Var == null) {
            rb0Var = new rb0(0, X1);
            this.n = rb0Var;
        }
        TLRPC.FileLocation fileLocation = this.R;
        de0 de0Var = this.e;
        if (fileLocation == null) {
            de0Var.g(X1, rb0Var);
        } else {
            de0Var.n(mp5.e(fileLocation), "50_50", this.n, getMessagesController().X1(Long.valueOf(this.I)));
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.User user;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, lq7.f3);
        this.I = getArguments().getLong("user_id", 0L);
        this.M = getArguments().getString("phone");
        this.N = getArguments().getString("first_name_card");
        this.O = getArguments().getString("last_name_card");
        this.J = getArguments().getBoolean("addContact", false);
        this.K = getArguments().getBoolean("focus_notes", false);
        SharedPreferences sharedPreferences = ef7.s1(this.currentAccount).X3;
        this.L = sharedPreferences.getBoolean("dialog_bar_exception" + this.I, false);
        if (this.I != 0) {
            user = getMessagesController().X1(Long.valueOf(this.I));
        } else {
            user = null;
        }
        cq5 cq5Var = this.Q;
        if (cq5Var != null) {
            cq5Var.a = this;
            cq5Var.b = this;
        }
        this.H = ef7.s1(this.currentAccount).U0(this.I);
        if (user == null || !super.onFragmentCreate()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, lq7.f3);
        cq5 cq5Var = this.Q;
        if (cq5Var != null) {
            cq5Var.c();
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
        i0();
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
            ed4.g(e, true);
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

    public mu2(Bundle bundle) {
        super(bundle);
        this.Y = false;
        this.Z = true;
        this.Q = new cq5(0, true, true);
    }
}
