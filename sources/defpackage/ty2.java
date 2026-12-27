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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class ty2 extends e implements a38, d06 {
    public hod H;
    public ry2 I;
    public hod J;
    public tp7 K;
    public long L;
    public boolean M;
    public boolean N;
    public boolean O;
    public String P;
    public String Q;
    public String R;
    public sy2 S;
    public final e06 T;
    public TLRPC.FileLocation U;
    public byte V;
    public byte W;
    public TLRPC.Photo X;
    public vg0 Y;
    public FrameLayout Z;
    public q4b a;
    public cee a0;
    public q04 b;
    public boolean b0;
    public q04 c;
    public boolean c0;
    public q04 d;
    public vh7 d0;
    public vg0 e;
    public TextView f;
    public TextView h;
    public je0 n;
    public final krd r;
    public RadialProgressView s;
    public ya1 w;
    public AnimatorSet x;
    public hod y;

    public ty2(Bundle bundle, krd krdVar) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.r = krdVar;
        this.T = new e06(0, true, true);
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final void L(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.W = this.V;
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void a0() {
        an.h3(new hy2(this, (byte) 0));
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(ord.O7));
        hashSet.add(Integer.valueOf(ord.N7));
        hashSet.add(Integer.valueOf(ord.M7));
        hashSet.add(Integer.valueOf(ord.L7));
        hashSet.add(Integer.valueOf(ord.K7));
        hashSet.add(Integer.valueOf(ord.J7));
        hashSet.add(Integer.valueOf(ord.I7));
        hashSet.add(Integer.valueOf(ord.D7));
        hashSet.add(Integer.valueOf(ord.f6));
        hashSet.add(Integer.valueOf(ord.e6));
        hashSet.add(Integer.valueOf(ord.B6));
        hashSet.add(Integer.valueOf(ord.n8));
        hashSet.add(Integer.valueOf(ord.u8));
    }

    @Override
    public final void b0(final TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        an.h3(new Runnable() {
            @Override
            public final void run() {
                ty2.this.n0(photoSize2, inputFile, inputFile2, photoSize, videoSize, d, z);
            }
        });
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
        this.simpleActionBar.setBackButtonImage(2131231249);
        boolean z = this.M;
        n4b n4bVar = this.simpleActionBar;
        if (z) {
            n4bVar.setTitle(qo6.M0(2131747917, null));
        } else {
            n4bVar.setTitle(qo6.M0(2131751205, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new py2(this));
        n4b n4bVar2 = this.simpleActionBar;
        if (this.M) {
            i = 2131751676;
        } else {
            i = 2131745508;
        }
        this.a = n4bVar2.D(1, qo6.M0(i, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        int i8 = ord.X5;
        krd krdVar = this.r;
        qsd.h(i8, krdVar, frameLayout2);
        vg0 vg0Var = new vg0(context);
        this.e = vg0Var;
        vg0Var.setRoundRadius(an.M(32.0f));
        FrameLayout frameLayout3 = this.Z;
        vg0 vg0Var2 = this.e;
        int i9 = 3;
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout3.addView(vg0Var2, tzg.d(64, 64.0f, i2 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        ya1 ya1Var = new ya1(this, context, paint, (byte) 5);
        this.w = ya1Var;
        FrameLayout frameLayout4 = this.Z;
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        frameLayout4.addView(ya1Var, tzg.d(64, 64.0f, i3 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(an.M(30.0f));
        this.s.setProgressColor(-1);
        this.s.setNoProgress(false);
        FrameLayout frameLayout5 = this.Z;
        RadialProgressView radialProgressView2 = this.s;
        if (qo6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout5.addView(radialProgressView2, tzg.d(64, 64.0f, i4 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        q0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        qsd.X(textView, ord.A6, krdVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView textView3 = this.f;
        if (qo6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView3.setGravity(i5);
        this.f.setTypeface(an.o());
        FrameLayout frameLayout6 = this.Z;
        TextView textView4 = this.f;
        boolean z2 = qo6.a0;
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
        TextView m = g19.m(frameLayout6, textView4, tzg.d(-2, -2.0f, i10, f, 25.66f, f2, 0.0f), context);
        this.h = m;
        qsd.X(m, ord.u6, krdVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        TextView textView5 = this.h;
        if (qo6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView5.setGravity(i7);
        FrameLayout frameLayout7 = this.Z;
        TextView textView6 = this.h;
        boolean z3 = qo6.a0;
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
        frameLayout7.addView(textView6, tzg.d(-2, -2.0f, i11, f3, 49.66f, f4, 0.0f));
        q04 q04Var = new q04(context, qo6.M0(2131750612, null), false, false, -1, this.r);
        this.b = q04Var;
        q04Var.d.setImeOptions(5);
        qsd.h(i8, krdVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ty2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                ty2 ty2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        ty2Var.c.d.requestFocus();
                        p04 p04Var = ty2Var.c.d;
                        p04Var.setSelection(p04Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            ty2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            ty2Var.d.d.requestFocus();
                            ty2Var.d.d.setSelection(ty2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        ty2Var.a.performClick();
                        return true;
                }
            }
        });
        this.b.d.setOnFocusChangeListener(new Object());
        this.b.setText(this.Q);
        q04 q04Var2 = new q04(context, qo6.M0(2131748671, null), false, false, -1, this.r);
        this.c = q04Var2;
        q04Var2.d.setImeOptions(5);
        qsd.h(i8, krdVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ty2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                ty2 ty2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        ty2Var.c.d.requestFocus();
                        p04 p04Var = ty2Var.c.d;
                        p04Var.setSelection(p04Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            ty2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            ty2Var.d.d.requestFocus();
                            ty2Var.d.d.setSelection(ty2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        ty2Var.a.performClick();
                        return true;
                }
            }
        });
        this.c.setText(this.R);
        q04 q04Var3 = new q04(context, qo6.M0(2131754388, null), true, true, getMessagesController().r4.L.f(), this.r);
        this.d = q04Var3;
        qsd.G(q04Var3.d, ord.Rc, krdVar);
        this.d.d.setImeOptions(6);
        qsd.h(i8, krdVar, this.d);
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final ty2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                ty2 ty2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        ty2Var.c.d.requestFocus();
                        p04 p04Var = ty2Var.c.d;
                        p04Var.setSelection(p04Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            ty2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            ty2Var.d.d.requestFocus();
                            ty2Var.d.d.setSelection(ty2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        ty2Var.a.performClick();
                        return true;
                }
            }
        });
        if (!this.M) {
            final TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
            hod hodVar = new hod(context, krdVar);
            this.y = hodVar;
            hodVar.o(2131232062, qo6.a0(null, null, 2131743847, b2.first_name), true);
            this.y.setBackground(ord.K0(krdVar, true));
            hod hodVar2 = this.y;
            int i12 = ord.p6;
            int i13 = ord.o6;
            hodVar2.g(i12, i13);
            final qj9 qj9Var = new qj9(2131624153, an.M(50.0f), an.M(50.0f), false, null);
            this.y.e.setTranslationX(-an.M(8.0f));
            this.y.e.setAnimation(qj9Var);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final ty2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final qj9 qj9Var2 = qj9Var;
                    TLRPC.User user = b2;
                    final ty2 ty2Var = this.b;
                    switch (b) {
                        case 0:
                            ty2Var.V = (byte) 1;
                            e06 e06Var = ty2Var.T;
                            e06Var.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            e06Var.n(z4, new wd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    qj9 qj9Var3 = qj9Var2;
                                    ty2 ty2Var2 = ty2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(86);
                                                ty2Var2.H.e.d();
                                                return;
                                            }
                                            qj9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(85);
                                                ty2Var2.y.e.d();
                                                return;
                                            }
                                            qj9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            qj9Var2.I(0);
                            qj9Var2.L(43);
                            ty2Var.y.e.d();
                            return;
                        default:
                            ty2Var.V = (byte) 2;
                            e06 e06Var2 = ty2Var.T;
                            e06Var2.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            e06Var2.n(z5, new wd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    qj9 qj9Var3 = qj9Var2;
                                    ty2 ty2Var2 = ty2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(86);
                                                ty2Var2.H.e.d();
                                                return;
                                            }
                                            qj9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(85);
                                                ty2Var2.y.e.d();
                                                return;
                                            }
                                            qj9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            qj9Var2.I(0);
                            qj9Var2.L(43);
                            ty2Var.H.e.d();
                            return;
                    }
                }
            });
            hod hodVar3 = new hod(context, krdVar);
            this.H = hodVar3;
            hodVar3.o(2131232062, qo6.a0(null, null, 2131743128, b2.first_name), false);
            this.H.setBackground(ord.K0(krdVar, true));
            this.H.g(i12, i13);
            final qj9 qj9Var2 = new qj9(2131623965, an.M(50.0f), an.M(50.0f), false, null);
            this.H.e.setTranslationX(-an.M(8.0f));
            this.H.e.setAnimation(qj9Var2);
            this.H.setOnClickListener(new View.OnClickListener(this) {
                public final ty2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final qj9 qj9Var22 = qj9Var2;
                    TLRPC.User user = b2;
                    final ty2 ty2Var = this.b;
                    switch (b) {
                        case 0:
                            ty2Var.V = (byte) 1;
                            e06 e06Var = ty2Var.T;
                            e06Var.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            e06Var.n(z4, new wd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    qj9 qj9Var3 = qj9Var22;
                                    ty2 ty2Var2 = ty2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(86);
                                                ty2Var2.H.e.d();
                                                return;
                                            }
                                            qj9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(85);
                                                ty2Var2.y.e.d();
                                                return;
                                            }
                                            qj9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            qj9Var22.I(0);
                            qj9Var22.L(43);
                            ty2Var.y.e.d();
                            return;
                        default:
                            ty2Var.V = (byte) 2;
                            e06 e06Var2 = ty2Var.T;
                            e06Var2.P = user;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = user.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            e06Var2.n(z5, new wd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    qj9 qj9Var3 = qj9Var22;
                                    ty2 ty2Var2 = ty2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(86);
                                                ty2Var2.H.e.d();
                                                return;
                                            }
                                            qj9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!ty2Var2.T.g()) {
                                                qj9Var3.L(85);
                                                ty2Var2.y.e.d();
                                                return;
                                            }
                                            qj9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            qj9Var22.I(0);
                            qj9Var22.L(43);
                            ty2Var.H.e.d();
                            return;
                    }
                }
            });
            this.Y = new vg0(context);
            this.I = new ry2(this, context, krdVar);
            je0 je0Var = this.n;
            if (je0Var == null) {
                je0Var = new je0(0, b2);
                this.n = je0Var;
            }
            this.Y.g(b2.photo, je0Var);
            this.I.addView(this.Y, tzg.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.I.k(qo6.M0(2131745649, null), false);
            this.I.getImageView().setVisibility(0);
            this.I.setBackground(ord.K0(krdVar, true));
            this.I.g(i12, i13);
            this.I.setOnClickListener(new b0(this, context, b2, (byte) 26));
            hod hodVar4 = new hod(context, krdVar);
            this.J = hodVar4;
            hodVar4.o(2131231780, qo6.a0(null, null, 2131743127, new Object[0]), false);
            this.J.setBackground(ord.K0(krdVar, true));
            this.J.g(i12, i13);
            this.J.setNeedDivider(true);
            this.J.e.setTranslationX(an.M(4.0f));
            this.J.setOnClickListener(new pe1(this, b2, (byte) 24));
            TLRPC.UserFull c2 = getMessagesController().c2(this.L);
            if (c2 != null) {
                TLRPC.Photo photo = c2.profile_photo;
                this.X = photo;
                if (photo == null) {
                    this.X = c2.fallback_photo;
                }
            }
            s0();
        }
        cee ceeVar = new cee(this, new hc2(this, (byte) 10), new oq2(this, (byte) 2), null);
        this.a0 = ceeVar;
        ceeVar.z1();
        this.a0.setSectionsDrawBackground(true);
        this.a0.setOnScrollListener(new cm1(this, frameLayout, (byte) 2));
        frameLayout.addView(this.a0, tzg.e(-1, -1, 119));
        if (this.M && this.O) {
            this.b0 = true;
        }
        this.a0.j3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tp7 tp7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = kq7.A5;
            if ((intValue & 2) != 0 || (intValue & 4) != 0) {
                r0();
            }
        } else if (i == e38.k3 && (tp7Var = (tp7) objArr[0]) == this.K) {
            ArrayList arrayList = new ArrayList(tp7Var.b);
            int i4 = 0;
            while (i4 < arrayList.size()) {
                if (arrayList.get(i4) == null) {
                    arrayList.remove(i4);
                    i4--;
                }
                i4++;
            }
            if (arrayList.size() > 0) {
                this.X = (TLRPC.Photo) arrayList.get(0);
                s0();
            }
        }
    }

    @Override
    public final boolean g() {
        if (this.W != 1) {
            return true;
        }
        return false;
    }

    @Override
    public final zt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final oo9 getListViewForSimpleGlass() {
        return this.a0;
    }

    @Override
    public final krd getResourceProvider() {
        return this.r;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final String j0() {
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
        if (b2 != null && !TextUtils.isEmpty(b2.phone)) {
            return b2.phone;
        }
        return this.P;
    }

    public final void k0(TL_account.TL_birthday tL_birthday) {
        ?? tLMethod = new TLMethod();
        tLMethod.id = getMessagesController().s1(this.L);
        tLMethod.birthday = tL_birthday;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new sg(this, (byte) 15));
    }

    public final void l0(TLRPC.User user) {
        this.U = null;
        p0(null, null, null, null, null, 0.0d, 2);
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
        b2.photo.personal = false;
        TLRPC.UserFull c2 = kq7.w1(this.currentAccount).c2(this.L);
        if (c2 != null) {
            c2.personal_photo = null;
            c2.flags &= -2097153;
            getMessagesStorage().q2(c2, true);
        }
        TLRPC.Photo photo = this.X;
        if (photo != null) {
            b2.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize y = hk4.y(arrayList, 100, false, null, false);
            TLRPC.PhotoSize y2 = hk4.y(arrayList, 1000, false, null, false);
            if (y != null) {
                b2.photo.photo_small = y.location;
            }
            if (y2 != null) {
                b2.photo.photo_big = y2.location;
            }
        } else {
            b2.photo = null;
            b2.flags &= -33;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(user);
        getMessagesStorage().r1(arrayList2, null, false, true);
        s0();
        getNotificationCenter().k(e38.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void m0() {
        if (this.d0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.d0.i1()));
            e38.f(this.currentAccount).k(e38.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void n0(TLRPC.PhotoSize photoSize, TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        boolean z2;
        e06 e06Var = this.T;
        if (e06Var.X) {
            return;
        }
        byte b = this.W;
        if (b == 2) {
            this.U = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            yw5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof rx1) {
                    rx1 rx1Var = (rx1) eVar;
                    e eVar2 = lastFragment;
                    if (rx1Var.a() == this.L && rx1Var.k4 == 0) {
                        rx1Var.Db(false, null);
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
            this.e.m(oz5.e(this.U), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
            if (this.W == 2) {
                q0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                wpa.B(this.currentAccount);
                tL_messageService.random_id = wpa.D();
                tL_messageService.dialog_id = this.L;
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
                tL_peerUser2.user_id = this.L;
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
                vh7 vh7Var = new vh7(this.currentAccount, tL_messageService, false, false);
                this.d0 = vh7Var;
                arrayList2.add(vh7Var);
                new ArrayList().add(tL_messageService);
                kq7.w1(this.currentAccount).G5(0, this.L, arrayList2);
                getMessagesController().t4.put(tL_messageService.local_id, e06Var);
            }
        } else {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
            if (this.d0 == null && b2 != null) {
                if (inputFile2 != null) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                b2.flags |= 32;
                TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                b2.photo = tL_userProfilePhoto;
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
                arrayList3.add(b2);
                getMessagesStorage().r1(arrayList3, null, false, true);
                getNotificationCenter().k(e38.e0, new Object[0]);
                e38 notificationCenter = getNotificationCenter();
                int i2 = kq7.A5;
                notificationCenter.k(2, 2);
            }
            p0(this.U, photoSize2.location, inputFile, inputFile2, videoSize, d, this.W);
            q0(false, true);
        }
        s0();
    }

    public final void o0(TLRPC.FileLocation fileLocation, TLRPC.InputFile inputFile, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.d0 == null) {
            if ((fileLocation != null || inputFile != null) && tLObject != null) {
                lpc lpcVar = (lpc) tLObject;
                ArrayList<TLRPC.PhotoSize> arrayList = lpcVar.photo.sizes;
                TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
                TLRPC.UserFull c2 = kq7.w1(this.currentAccount).c2(this.L);
                if (c2 != null) {
                    c2.personal_photo = lpcVar.photo;
                    c2.flags |= 2097152;
                    getMessagesStorage().q2(c2, true);
                }
                if (b2 != null) {
                    TLRPC.PhotoSize y = hk4.y(arrayList, 100, false, null, false);
                    TLRPC.PhotoSize y2 = hk4.y(arrayList, 1000, false, null, false);
                    if (y != null && fileLocation != null) {
                        hk4.I(this.currentAccount);
                        File M = hk4.M(y, null, true, true);
                        hk4.I(this.currentAccount);
                        hk4.M(fileLocation, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocation.volume_id);
                        sb.append("_");
                        String j = ayb.j(sb, fileLocation.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        nz5.z().P(j, ayb.j(sb2, y.location.local_id, "@50_50"), oz5.l(this.currentAccount, 1, b2));
                    }
                    if (y2 != null && fileLocation2 != null) {
                        hk4.I(this.currentAccount);
                        File M2 = hk4.M(y2, null, true, true);
                        hk4.I(this.currentAccount);
                        hk4.M(fileLocation2, null, true, true).renameTo(M2);
                    }
                    lq8.a(lpcVar.photo, b2, true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(b2);
                    getMessagesStorage().r1(arrayList2, null, false, true);
                    getMessagesController().W0(this.L);
                    getNotificationCenter().k(e38.e0, new Object[0]);
                    getNotificationCenter().k(2, 2);
                    if (getParentActivity() != null) {
                        if (i == 2) {
                            x51.b0(this).V(arrayList2, an.X2(qo6.a0("UserCustomPhotoSeted", null, 2131743192, b2.first_name)), null, null).j();
                        } else {
                            x51.b0(this).V(arrayList2, an.X2(qo6.a0("UserCustomPhotoSeted", null, 2131743192, b2.first_name)), null, null).j();
                        }
                    }
                }
                this.U = null;
                s0();
            }
        }
    }

    @Override
    public final boolean onFragmentCreate() {
        TLRPC.User user;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, e38.k3);
        this.L = getArguments().getLong("user_id", 0L);
        this.P = getArguments().getString("phone");
        this.Q = getArguments().getString("first_name_card");
        this.R = getArguments().getString("last_name_card");
        this.M = getArguments().getBoolean("addContact", false);
        this.N = getArguments().getBoolean("focus_notes", false);
        SharedPreferences sharedPreferences = kq7.w1(this.currentAccount).c4;
        this.O = sharedPreferences.getBoolean("dialog_bar_exception" + this.L, false);
        if (this.L != 0) {
            user = getMessagesController().b2(Long.valueOf(this.L));
        } else {
            user = null;
        }
        e06 e06Var = this.T;
        if (e06Var != null) {
            e06Var.a = this;
            e06Var.b = this;
        }
        this.K = kq7.w1(this.currentAccount).W0(this.L);
        if (user == null || !super.onFragmentCreate()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, e38.k3);
        e06 e06Var = this.T;
        if (e06Var != null) {
            e06Var.c();
        }
    }

    @Override
    public final void onPause() {
        super.onPause();
        this.T.i();
    }

    @Override
    public final void onResume() {
        super.onResume();
        r0();
        this.T.k();
    }

    @Override
    public final void onThemeColorsChanged() {
        TLRPC.User b2;
        try {
            super.onThemeColorsChanged();
            if (this.e != null && (b2 = getMessagesController().b2(Long.valueOf(this.L))) != null) {
                this.n.q(b2);
                this.e.invalidate();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public final void p0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, TLRPC.InputFile inputFile, final TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, final int i) {
        ?? tLMethod = new TLMethod();
        tLMethod.user_id = getMessagesController().s1(this.L);
        if (inputFile != null) {
            tLMethod.file = inputFile;
            tLMethod.flags |= 1;
        }
        if (inputFile2 != null) {
            tLMethod.video = inputFile2;
            int i2 = tLMethod.flags;
            tLMethod.video_start_ts = d;
            tLMethod.flags = i2 | 6;
        }
        if (videoSize != null) {
            tLMethod.flags |= 32;
            tLMethod.video_emoji_markup = videoSize;
        }
        if (i == 1) {
            tLMethod.suggest = true;
            tLMethod.flags |= 8;
        } else {
            tLMethod.save = true;
            tLMethod.flags |= 16;
        }
        getConnectionsManager().sendRequest(tLMethod, new RequestDelegate() {
            @Override
            public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                an.h3(new ny2(ty2.this, fileLocation, inputFile2, tLObject, fileLocation2, i));
            }
        });
    }

    public final void q0(boolean z, boolean z2) {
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

    public final void r0() {
        TLRPC.User b2;
        if (this.f != null && (b2 = getMessagesController().b2(Long.valueOf(this.L))) != null) {
            boolean isEmpty = TextUtils.isEmpty(j0());
            TextView textView = this.f;
            if (isEmpty) {
                textView.setText(qo6.M0(2131748044, null));
            } else {
                wn8 g = wn8.g();
                textView.setText(g.f("+" + j0()));
            }
            this.h.setText(qo6.d0(this.currentAccount, b2, null, null));
            if (this.U == null) {
                vg0 vg0Var = this.e;
                je0 je0Var = new je0(0, b2);
                this.n = je0Var;
                vg0Var.g(b2, je0Var);
            }
        }
    }

    public final void s0() {
        TLRPC.Photo photo;
        if (this.M) {
            return;
        }
        TLRPC.User b2 = getMessagesController().b2(Long.valueOf(this.L));
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.X) != null) {
            this.Y.m(oz5.i(hk4.y(photo.sizes, 1000, false, null, false), this.X), "50_50", this.n, null);
        }
        je0 je0Var = this.n;
        if (je0Var == null) {
            je0Var = new je0(0, b2);
            this.n = je0Var;
        }
        TLRPC.FileLocation fileLocation = this.U;
        vg0 vg0Var = this.e;
        if (fileLocation == null) {
            vg0Var.g(b2, je0Var);
        } else {
            vg0Var.m(oz5.e(fileLocation), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public ty2(Bundle bundle) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.T = new e06(0, true, true);
    }
}
