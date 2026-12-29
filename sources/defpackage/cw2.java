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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RadialProgressView;
public final class cw2 extends e implements ax7, pu5 {
    public pie H;
    public aw2 I;
    public pie J;
    public vj7 K;
    public long L;
    public boolean M;
    public boolean N;
    public boolean O;
    public String P;
    public String Q;
    public String R;
    public bw2 S;
    public final qu5 T;
    public TLRPC.FileLocation U;
    public byte V;
    public byte W;
    public TLRPC.Photo X;
    public cg0 Y;
    public FrameLayout Z;
    public jva a;
    public l8f a0;
    public qx3 b;
    public boolean b0;
    public qx3 c;
    public boolean c0;
    public qx3 d;
    public dc7 d0;
    public cg0 e;
    public TextView f;
    public TextView h;
    public sd0 n;
    public final ule r;
    public RadialProgressView s;
    public u91 w;
    public AnimatorSet x;
    public pie y;

    public cw2(Bundle bundle, ule uleVar) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.r = uleVar;
        this.T = new qu5(0, true, true);
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final void N(float f) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        radialProgressView.setProgress(f);
    }

    @Override
    public final void W(boolean z, boolean z2) {
        RadialProgressView radialProgressView = this.s;
        if (radialProgressView == null) {
            return;
        }
        this.W = this.V;
        radialProgressView.setProgress(0.0f);
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(yle.O7));
        hashSet.add(Integer.valueOf(yle.N7));
        hashSet.add(Integer.valueOf(yle.M7));
        hashSet.add(Integer.valueOf(yle.L7));
        hashSet.add(Integer.valueOf(yle.K7));
        hashSet.add(Integer.valueOf(yle.J7));
        hashSet.add(Integer.valueOf(yle.I7));
        hashSet.add(Integer.valueOf(yle.D7));
        hashSet.add(Integer.valueOf(yle.f6));
        hashSet.add(Integer.valueOf(yle.e6));
        hashSet.add(Integer.valueOf(yle.B6));
        hashSet.add(Integer.valueOf(yle.n8));
        hashSet.add(Integer.valueOf(yle.u8));
    }

    @Override
    public final void c0() {
        nm.h3(new qv2(this, (byte) 0));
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
        gva gvaVar = this.simpleActionBar;
        if (z) {
            gvaVar.setTitle(fj6.M0(2131747884, null));
        } else {
            gvaVar.setTitle(fj6.M0(2131751205, null));
        }
        this.simpleActionBar.setActionBarMenuOnItemClick(new yv2(this));
        gva gvaVar2 = this.simpleActionBar;
        if (this.M) {
            i = 2131751676;
        } else {
            i = 2131745475;
        }
        this.a = gvaVar2.D(1, fj6.M0(i, null), null, null);
        FrameLayout frameLayout = new FrameLayout(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.Z = frameLayout2;
        int i8 = yle.X5;
        ule uleVar = this.r;
        ane.h(i8, uleVar, frameLayout2);
        cg0 cg0Var = new cg0(context);
        this.e = cg0Var;
        cg0Var.setRoundRadius(nm.M(32.0f));
        FrameLayout frameLayout3 = this.Z;
        cg0 cg0Var2 = this.e;
        int i9 = 3;
        if (fj6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        frameLayout3.addView(cg0Var2, euh.d(64, 64.0f, i2 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        Paint paint = new Paint(1);
        paint.setColor(1426063360);
        u91 u91Var = new u91(this, context, paint, (byte) 5);
        this.w = u91Var;
        FrameLayout frameLayout4 = this.Z;
        if (fj6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        frameLayout4.addView(u91Var, euh.d(64, 64.0f, i3 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.s = radialProgressView;
        radialProgressView.setSize(nm.M(30.0f));
        this.s.setProgressColor(-1);
        this.s.setNoProgress(false);
        FrameLayout frameLayout5 = this.Z;
        RadialProgressView radialProgressView2 = this.s;
        if (fj6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        frameLayout5.addView(radialProgressView2, euh.d(64, 64.0f, i4 | 48, 16.0f, 13.0f, 16.0f, 13.0f));
        q0(false, false);
        TextView textView = new TextView(context);
        this.f = textView;
        ane.X(textView, yle.A6, uleVar);
        this.f.setTextSize(1, 18.0f);
        this.f.setLines(1);
        this.f.setMaxLines(1);
        this.f.setSingleLine(true);
        TextView textView2 = this.f;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView textView3 = this.f;
        if (fj6.a0) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        textView3.setGravity(i5);
        this.f.setTypeface(nm.o());
        FrameLayout frameLayout6 = this.Z;
        TextView textView4 = this.f;
        boolean z2 = fj6.a0;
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
        TextView m = nu8.m(frameLayout6, textView4, euh.d(-2, -2.0f, i10, f, 25.66f, f2, 0.0f), context);
        this.h = m;
        ane.X(m, yle.u6, uleVar);
        this.h.setTextSize(1, 14.0f);
        this.h.setLines(1);
        this.h.setMaxLines(1);
        this.h.setSingleLine(true);
        this.h.setEllipsize(truncateAt);
        TextView textView5 = this.h;
        if (fj6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView5.setGravity(i7);
        FrameLayout frameLayout7 = this.Z;
        TextView textView6 = this.h;
        boolean z3 = fj6.a0;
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
        frameLayout7.addView(textView6, euh.d(-2, -2.0f, i11, f3, 49.66f, f4, 0.0f));
        qx3 qx3Var = new qx3(context, fj6.M0(2131750612, null), false, false, -1, this.r);
        this.b = qx3Var;
        qx3Var.d.setImeOptions(5);
        ane.h(i8, uleVar, this.b);
        this.b.setDivider(true);
        this.b.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final cw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                cw2 cw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        cw2Var.c.d.requestFocus();
                        px3 px3Var = cw2Var.c.d;
                        px3Var.setSelection(px3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            cw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            cw2Var.d.d.requestFocus();
                            cw2Var.d.d.setSelection(cw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        cw2Var.a.performClick();
                        return true;
                }
            }
        });
        this.b.d.setOnFocusChangeListener(new Object());
        this.b.setText(this.Q);
        qx3 qx3Var2 = new qx3(context, fj6.M0(2131748668, null), false, false, -1, this.r);
        this.c = qx3Var2;
        qx3Var2.d.setImeOptions(5);
        ane.h(i8, uleVar, this.c);
        this.c.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final cw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                cw2 cw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        cw2Var.c.d.requestFocus();
                        px3 px3Var = cw2Var.c.d;
                        px3Var.setSelection(px3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            cw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            cw2Var.d.d.requestFocus();
                            cw2Var.d.d.setSelection(cw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        cw2Var.a.performClick();
                        return true;
                }
            }
        });
        this.c.setText(this.R);
        qx3 qx3Var3 = new qx3(context, fj6.M0(2131754388, null), true, true, getMessagesController().r4.L.f(), this.r);
        this.d = qx3Var3;
        ane.G(qx3Var3.d, yle.Rc, uleVar);
        this.d.d.setImeOptions(6);
        ane.h(i8, uleVar, this.d);
        this.d.d.setOnEditorActionListener(new TextView.OnEditorActionListener(this) {
            public final cw2 b;

            {
                this.b = this;
            }

            @Override
            public final boolean onEditorAction(TextView textView7, int i12, KeyEvent keyEvent) {
                byte b = r2;
                cw2 cw2Var = this.b;
                switch (b) {
                    case 0:
                        if (i12 != 5) {
                            return false;
                        }
                        cw2Var.c.d.requestFocus();
                        px3 px3Var = cw2Var.c.d;
                        px3Var.setSelection(px3Var.length());
                        return true;
                    case 1:
                        if (i12 == 6) {
                            cw2Var.a.performClick();
                        } else if (i12 != 5) {
                            return false;
                        } else {
                            cw2Var.d.d.requestFocus();
                            cw2Var.d.d.setSelection(cw2Var.c.d.length());
                        }
                        return true;
                    default:
                        if (i12 != 6) {
                            return false;
                        }
                        cw2Var.a.performClick();
                        return true;
                }
            }
        });
        if (!this.M) {
            final k2d b2 = getMessagesController().b2(Long.valueOf(this.L));
            pie pieVar = new pie(context, uleVar);
            this.y = pieVar;
            pieVar.o(2131232062, fj6.a0(null, null, 2131743813, b2.first_name), true);
            this.y.setBackground(yle.K0(uleVar, true));
            pie pieVar2 = this.y;
            int i12 = yle.p6;
            int i13 = yle.o6;
            pieVar2.g(i12, i13);
            final ic9 ic9Var = new ic9(2131624153, nm.M(50.0f), nm.M(50.0f), false, null);
            this.y.e.setTranslationX(-nm.M(8.0f));
            this.y.e.setAnimation(ic9Var);
            this.y.setOnClickListener(new View.OnClickListener(this) {
                public final cw2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final ic9 ic9Var2 = ic9Var;
                    k2d k2dVar = b2;
                    final cw2 cw2Var = this.b;
                    switch (b) {
                        case 0:
                            cw2Var.V = (byte) 1;
                            qu5 qu5Var = cw2Var.T;
                            qu5Var.P = k2dVar;
                            TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            qu5Var.n(z4, new sd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    ic9 ic9Var3 = ic9Var2;
                                    cw2 cw2Var2 = cw2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!cw2Var2.T.g()) {
                                                ic9Var3.L(86);
                                                cw2Var2.H.e.d();
                                                return;
                                            }
                                            ic9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!cw2Var2.T.g()) {
                                                ic9Var3.L(85);
                                                cw2Var2.y.e.d();
                                                return;
                                            }
                                            ic9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            ic9Var2.I(0);
                            ic9Var2.L(43);
                            cw2Var.y.e.d();
                            return;
                        default:
                            cw2Var.V = (byte) 2;
                            qu5 qu5Var2 = cw2Var.T;
                            qu5Var2.P = k2dVar;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = k2dVar.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            qu5Var2.n(z5, new sd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    ic9 ic9Var3 = ic9Var2;
                                    cw2 cw2Var2 = cw2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!cw2Var2.T.g()) {
                                                ic9Var3.L(86);
                                                cw2Var2.H.e.d();
                                                return;
                                            }
                                            ic9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!cw2Var2.T.g()) {
                                                ic9Var3.L(85);
                                                cw2Var2.y.e.d();
                                                return;
                                            }
                                            ic9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            ic9Var2.I(0);
                            ic9Var2.L(43);
                            cw2Var.H.e.d();
                            return;
                    }
                }
            });
            pie pieVar3 = new pie(context, uleVar);
            this.H = pieVar3;
            pieVar3.o(2131232062, fj6.a0(null, null, 2131743094, b2.first_name), false);
            this.H.setBackground(yle.K0(uleVar, true));
            this.H.g(i12, i13);
            final ic9 ic9Var2 = new ic9(2131623965, nm.M(50.0f), nm.M(50.0f), false, null);
            this.H.e.setTranslationX(-nm.M(8.0f));
            this.H.e.setAnimation(ic9Var2);
            this.H.setOnClickListener(new View.OnClickListener(this) {
                public final cw2 b;

                {
                    this.b = this;
                }

                @Override
                public final void onClick(View view) {
                    boolean z4;
                    boolean z5;
                    byte b = r4;
                    TLRPC.FileLocation fileLocation = null;
                    final ic9 ic9Var22 = ic9Var2;
                    k2d k2dVar = b2;
                    final cw2 cw2Var = this.b;
                    switch (b) {
                        case 0:
                            cw2Var.V = (byte) 1;
                            qu5 qu5Var = cw2Var.T;
                            qu5Var.P = k2dVar;
                            TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
                            if (userProfilePhoto != null) {
                                fileLocation = userProfilePhoto.photo_small;
                            }
                            if (fileLocation != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            qu5Var.n(z4, new sd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    ic9 ic9Var3 = ic9Var22;
                                    cw2 cw2Var2 = cw2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!cw2Var2.T.g()) {
                                                ic9Var3.L(86);
                                                cw2Var2.H.e.d();
                                                return;
                                            }
                                            ic9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!cw2Var2.T.g()) {
                                                ic9Var3.L(85);
                                                cw2Var2.y.e.d();
                                                return;
                                            }
                                            ic9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 2);
                            ic9Var22.I(0);
                            ic9Var22.L(43);
                            cw2Var.y.e.d();
                            return;
                        default:
                            cw2Var.V = (byte) 2;
                            qu5 qu5Var2 = cw2Var.T;
                            qu5Var2.P = k2dVar;
                            TLRPC.UserProfilePhoto userProfilePhoto2 = k2dVar.photo;
                            if (userProfilePhoto2 != null) {
                                fileLocation = userProfilePhoto2.photo_small;
                            }
                            if (fileLocation != null) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            qu5Var2.n(z5, new sd((byte) 10), new DialogInterface.OnDismissListener() {
                                @Override
                                public final void onDismiss(DialogInterface dialogInterface) {
                                    byte b3 = r3;
                                    ic9 ic9Var3 = ic9Var22;
                                    cw2 cw2Var2 = cw2Var;
                                    switch (b3) {
                                        case 0:
                                            if (!cw2Var2.T.g()) {
                                                ic9Var3.L(86);
                                                cw2Var2.H.e.d();
                                                return;
                                            }
                                            ic9Var3.J(0, false, false);
                                            return;
                                        default:
                                            if (!cw2Var2.T.g()) {
                                                ic9Var3.L(85);
                                                cw2Var2.y.e.d();
                                                return;
                                            }
                                            ic9Var3.J(0, false, false);
                                            return;
                                    }
                                }
                            }, 1);
                            ic9Var22.I(0);
                            ic9Var22.L(43);
                            cw2Var.H.e.d();
                            return;
                    }
                }
            });
            this.Y = new cg0(context);
            this.I = new aw2(this, context, uleVar);
            sd0 sd0Var = this.n;
            if (sd0Var == null) {
                sd0Var = new sd0(0, b2);
                this.n = sd0Var;
            }
            this.Y.g(b2.photo, sd0Var);
            this.I.addView(this.Y, euh.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
            this.I.k(fj6.M0(2131745616, null), false);
            this.I.getImageView().setVisibility(0);
            this.I.setBackground(yle.K0(uleVar, true));
            this.I.g(i12, i13);
            this.I.setOnClickListener(new b0(this, context, b2, (byte) 26));
            pie pieVar4 = new pie(context, uleVar);
            this.J = pieVar4;
            pieVar4.o(2131231780, fj6.a0(null, null, 2131743093, new Object[0]), false);
            this.J.setBackground(yle.K0(uleVar, true));
            this.J.g(i12, i13);
            this.J.setNeedDivider(true);
            this.J.e.setTranslationX(nm.M(4.0f));
            this.J.setOnClickListener(new hd1(this, b2, (byte) 24));
            l2d c2 = getMessagesController().c2(this.L);
            if (c2 != null) {
                TLRPC.Photo photo = c2.profile_photo;
                this.X = photo;
                if (photo == null) {
                    this.X = c2.fallback_photo;
                }
            }
            s0();
        }
        l8f l8fVar = new l8f(this, new ga2(this, (byte) 10), new ao2(this, (byte) 2), null);
        this.a0 = l8fVar;
        l8fVar.z1();
        this.a0.setSectionsDrawBackground(true);
        this.a0.setOnScrollListener(new sk1(this, frameLayout, (byte) 2));
        frameLayout.addView(this.a0, euh.e(-1, -1, 119));
        if (this.M && this.O) {
            this.b0 = true;
        }
        this.a0.j3.O(false);
        this.fragmentView = frameLayout;
        return frameLayout;
    }

    @Override
    public final boolean d() {
        if (this.W != 1) {
            return true;
        }
        return false;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        vj7 vj7Var;
        if (i == 2) {
            int intValue = ((Integer) objArr[0]).intValue();
            int i3 = mk7.A5;
            if ((intValue & 2) != 0 || (intValue & 4) != 0) {
                r0();
            }
        } else if (i == ex7.k3 && (vj7Var = (vj7) objArr[0]) == this.K) {
            ArrayList arrayList = new ArrayList(vj7Var.b);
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
    public final gn8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final ch9 getListViewForSimpleGlass() {
        return this.a0;
    }

    @Override
    public final ule getResourceProvider() {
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
        k2d b2 = getMessagesController().b2(Long.valueOf(this.L));
        if (b2 != null && !TextUtils.isEmpty(b2.phone)) {
            return b2.phone;
        }
        return this.P;
    }

    public final void k0(osb osbVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.id = getMessagesController().s1(this.L);
        tLMethod.birthday = osbVar;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new fg(this, (byte) 15));
    }

    public final void l0(k2d k2dVar) {
        this.U = null;
        p0(null, null, null, null, null, 0.0d, 2);
        k2d b2 = getMessagesController().b2(Long.valueOf(this.L));
        b2.photo.personal = false;
        l2d c2 = mk7.w1(this.currentAccount).c2(this.L);
        if (c2 != null) {
            c2.personal_photo = null;
            c2.flags &= -2097153;
            getMessagesStorage().r2(c2, true);
        }
        TLRPC.Photo photo = this.X;
        if (photo != null) {
            b2.photo.photo_id = photo.id;
            ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
            TLRPC.PhotoSize y = pg4.y(arrayList, 100, false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(arrayList, 1000, false, null, false);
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
        arrayList2.add(k2dVar);
        getMessagesStorage().s1(arrayList2, null, false, true);
        s0();
        getNotificationCenter().k(ex7.e0, new Object[0]);
        getNotificationCenter().k(2, 2);
    }

    public final void m0() {
        if (this.d0 != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(this.d0.j1()));
            ex7.f(this.currentAccount).k(ex7.v, arrayList, 0L, Boolean.FALSE);
        }
    }

    public final void n0(TLRPC.PhotoSize photoSize, g6c g6cVar, g6c g6cVar2, TLRPC.PhotoSize photoSize2, TLRPC.VideoSize videoSize, double d, boolean z) {
        boolean z2;
        qu5 qu5Var = this.T;
        if (qu5Var.X) {
            return;
        }
        byte b = this.W;
        if (b == 2) {
            this.U = photoSize.location;
        } else if (b == 1 && getParentLayout() != null) {
            lr5 parentLayout = getParentLayout();
            e lastFragment = getParentLayout().getLastFragment();
            List fragmentStack = lastFragment.getParentLayout().getFragmentStack();
            ArrayList arrayList = new ArrayList();
            int size = parentLayout.getFragmentStack().size() - 1;
            while (true) {
                if (size < 0) {
                    break;
                }
                e eVar = (e) fragmentStack.get(size);
                if (eVar instanceof yv1) {
                    yv1 yv1Var = (yv1) eVar;
                    e eVar2 = lastFragment;
                    if (yv1Var.a() == this.L && yv1Var.k4 == 0) {
                        yv1Var.Db(false, null);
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
        if (g6cVar == null && g6cVar2 == null) {
            this.e.m(au5.e(this.U), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
            if (this.W == 2) {
                q0(true, false);
            } else {
                TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                oha.B(this.currentAccount);
                tL_messageService.random_id = oha.D();
                tL_messageService.dialog_id = this.L;
                tL_messageService.unread = true;
                tL_messageService.out = true;
                int i = getUserConfig().i();
                tL_messageService.id = i;
                tL_messageService.local_id = i;
                ?? tLObject = new TLObject();
                tL_messageService.from_id = tLObject;
                tLObject.user_id = getUserConfig().e();
                tL_messageService.flags |= 256;
                ?? tLObject2 = new TLObject();
                tL_messageService.peer_id = tLObject2;
                tLObject2.user_id = this.L;
                tL_messageService.date = getConnectionsManager().getCurrentTime();
                aec aecVar = new aec();
                tL_messageService.action = aecVar;
                TLRPC.TL_photo tL_photo = new TLRPC.TL_photo();
                aecVar.photo = tL_photo;
                tL_photo.sizes.add(photoSize);
                aecVar.photo.sizes.add(photoSize2);
                aecVar.video = z;
                aecVar.photo.file_reference = new byte[0];
                ArrayList arrayList2 = new ArrayList();
                dc7 dc7Var = new dc7(this.currentAccount, tL_messageService, false, false);
                this.d0 = dc7Var;
                arrayList2.add(dc7Var);
                new ArrayList().add(tL_messageService);
                mk7.w1(this.currentAccount).E5(0, this.L, arrayList2);
                getMessagesController().t4.put(tL_messageService.local_id, qu5Var);
            }
        } else {
            k2d b2 = getMessagesController().b2(Long.valueOf(this.L));
            if (this.d0 == null && b2 != null) {
                if (g6cVar2 != null) {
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
                getMessagesStorage().s1(arrayList3, null, false, true);
                getNotificationCenter().k(ex7.e0, new Object[0]);
                ex7 notificationCenter = getNotificationCenter();
                int i2 = mk7.A5;
                notificationCenter.k(2, 2);
            }
            p0(this.U, photoSize2.location, g6cVar, g6cVar2, videoSize, d, this.W);
            q0(false, true);
        }
        s0();
    }

    public final void o0(TLRPC.FileLocation fileLocation, g6c g6cVar, TLObject tLObject, TLRPC.FileLocation fileLocation2, int i) {
        if (this.d0 == null) {
            if ((fileLocation != null || g6cVar != null) && tLObject != null) {
                pjd pjdVar = (pjd) tLObject;
                ArrayList<TLRPC.PhotoSize> arrayList = pjdVar.photo.sizes;
                k2d b2 = getMessagesController().b2(Long.valueOf(this.L));
                l2d c2 = mk7.w1(this.currentAccount).c2(this.L);
                if (c2 != null) {
                    c2.personal_photo = pjdVar.photo;
                    c2.flags |= 2097152;
                    getMessagesStorage().r2(c2, true);
                }
                if (b2 != null) {
                    TLRPC.PhotoSize y = pg4.y(arrayList, 100, false, null, false);
                    TLRPC.PhotoSize y2 = pg4.y(arrayList, 1000, false, null, false);
                    if (y != null && fileLocation != null) {
                        pg4.I(this.currentAccount);
                        File M = pg4.M(y, null, true, true);
                        pg4.I(this.currentAccount);
                        pg4.M(fileLocation, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(fileLocation.volume_id);
                        sb.append("_");
                        String k = mob.k(sb, fileLocation.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        zt5.z().P(k, mob.k(sb2, y.location.local_id, "@50_50"), au5.l(this.currentAccount, 1, b2));
                    }
                    if (y2 != null && fileLocation2 != null) {
                        pg4.I(this.currentAccount);
                        File M2 = pg4.M(y2, null, true, true);
                        pg4.I(this.currentAccount);
                        pg4.M(fileLocation2, null, true, true).renameTo(M2);
                    }
                    uj8.a(pjdVar.photo, b2, true);
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(b2);
                    getMessagesStorage().s1(arrayList2, null, false, true);
                    getMessagesController().W0(this.L);
                    getNotificationCenter().k(ex7.e0, new Object[0]);
                    getNotificationCenter().k(2, 2);
                    if (getParentActivity() != null) {
                        if (i == 2) {
                            v41.b0(this).V(arrayList2, nm.X2(fj6.a0("UserCustomPhotoSeted", null, 2131743158, b2.first_name)), null, null).j();
                        } else {
                            v41.b0(this).V(arrayList2, nm.X2(fj6.a0("UserCustomPhotoSeted", null, 2131743158, b2.first_name)), null, null).j();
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
        k2d k2dVar;
        getNotificationCenter().b(this, 2);
        getNotificationCenter().b(this, ex7.k3);
        this.L = getArguments().getLong("user_id", 0L);
        this.P = getArguments().getString("phone");
        this.Q = getArguments().getString("first_name_card");
        this.R = getArguments().getString("last_name_card");
        this.M = getArguments().getBoolean("addContact", false);
        this.N = getArguments().getBoolean("focus_notes", false);
        SharedPreferences sharedPreferences = mk7.w1(this.currentAccount).c4;
        this.O = sharedPreferences.getBoolean("dialog_bar_exception" + this.L, false);
        if (this.L != 0) {
            k2dVar = getMessagesController().b2(Long.valueOf(this.L));
        } else {
            k2dVar = null;
        }
        qu5 qu5Var = this.T;
        if (qu5Var != null) {
            qu5Var.a = this;
            qu5Var.b = this;
        }
        this.K = mk7.w1(this.currentAccount).W0(this.L);
        if (k2dVar == null || !super.onFragmentCreate()) {
            return false;
        }
        return true;
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        getNotificationCenter().n(this, 2);
        getNotificationCenter().n(this, ex7.k3);
        qu5 qu5Var = this.T;
        if (qu5Var != null) {
            qu5Var.c();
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
        k2d b2;
        try {
            super.onThemeColorsChanged();
            if (this.e != null && (b2 = getMessagesController().b2(Long.valueOf(this.L))) != null) {
                this.n.p(b2);
                this.e.invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void p(final g6c g6cVar, final g6c g6cVar2, final double d, String str, final TLRPC.PhotoSize photoSize, final TLRPC.PhotoSize photoSize2, final boolean z, final TLRPC.VideoSize videoSize) {
        nm.h3(new Runnable() {
            @Override
            public final void run() {
                cw2.this.n0(photoSize2, g6cVar, g6cVar2, photoSize, videoSize, d, z);
            }
        });
    }

    public final void p0(final TLRPC.FileLocation fileLocation, final TLRPC.FileLocation fileLocation2, g6c g6cVar, final g6c g6cVar2, TLRPC.VideoSize videoSize, double d, final int i) {
        ?? tLMethod = new TLMethod();
        tLMethod.user_id = getMessagesController().s1(this.L);
        if (g6cVar != null) {
            tLMethod.file = g6cVar;
            tLMethod.flags |= 1;
        }
        if (g6cVar2 != null) {
            tLMethod.video = g6cVar2;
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
                nm.h3(new wv2(cw2.this, fileLocation, g6cVar2, tLObject, fileLocation2, i));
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
            this.x.addListener(new y7(this, z, (byte) 23));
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
        k2d b2;
        if (this.f != null && (b2 = getMessagesController().b2(Long.valueOf(this.L))) != null) {
            boolean isEmpty = TextUtils.isEmpty(j0());
            TextView textView = this.f;
            if (isEmpty) {
                textView.setText(fj6.M0(2131748011, null));
            } else {
                kh8 g = kh8.g();
                textView.setText(g.f("+" + j0()));
            }
            this.h.setText(fj6.d0(this.currentAccount, b2, null, null));
            if (this.U == null) {
                cg0 cg0Var = this.e;
                sd0 sd0Var = new sd0(0, b2);
                this.n = sd0Var;
                cg0Var.g(b2, sd0Var);
            }
        }
    }

    public final void s0() {
        TLRPC.Photo photo;
        if (this.M) {
            return;
        }
        k2d b2 = getMessagesController().b2(Long.valueOf(this.L));
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        if (userProfilePhoto != null && userProfilePhoto.personal && (photo = this.X) != null) {
            this.Y.m(au5.i(pg4.y(photo.sizes, 1000, false, null, false), this.X), "50_50", this.n, null);
        }
        sd0 sd0Var = this.n;
        if (sd0Var == null) {
            sd0Var = new sd0(0, b2);
            this.n = sd0Var;
        }
        TLRPC.FileLocation fileLocation = this.U;
        cg0 cg0Var = this.e;
        if (fileLocation == null) {
            cg0Var.g(b2, sd0Var);
        } else {
            cg0Var.m(au5.e(fileLocation), "50_50", this.n, getMessagesController().b2(Long.valueOf(this.L)));
        }
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public cw2(Bundle bundle) {
        super(bundle);
        this.b0 = false;
        this.c0 = true;
        this.T = new qu5(0, true, true);
    }
}
