package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.ThemeActivity;
import org.telegram.ui.UserInfoActivity;
import org.telegram.ui.Wallet.c;
public final class tja extends e implements zu7, lt5, bp6, ab4 {
    public i46 E;
    public mja F;
    public zc0 G;
    public lf0 H;
    public FrameLayout I;
    public FrameLayout J;
    public ImageView K;
    public TextView L;
    public TextView M;
    public TextView N;
    public boolean O;
    public View P;
    public View Q;
    public int R;
    public t7d S;
    public Runnable T;
    public int U;
    public boolean V;
    public ValueAnimator W;
    public float X;
    public float Y;
    public float Z;
    public final nn0 a;
    public float a0;
    public ha1 b;
    public float b0;
    public gic c;
    public float c0;
    public eua d;
    public final ArrayList d0;
    public eua e;
    public int e0;
    public lja f;
    public int f0;
    public int g0;
    public mt5 h;
    public boolean h0;
    public AnimatorSet n;
    public ih5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public tja(Bundle bundle) {
        super(bundle);
        this.a = new nn0(0, this, t63.h, 350L, false);
        this.R = 0;
        this.Z = -1.0f;
        this.d0 = new ArrayList();
        this.g0 = -1;
        this.h0 = true;
    }

    public static y35 Z(tja tjaVar) {
        return tjaVar.glassEngine;
    }

    @Override
    public final v45 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void J(float f) {
        ih5 ih5Var = this.r;
        if (ih5Var == null) {
            return;
        }
        ih5Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        ih5 ih5Var = this.r;
        if (ih5Var == null) {
            return;
        }
        ih5Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new jj1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 6));
    }

    public final void a0() {
        xta xtaVar;
        boolean z;
        int i;
        int i2;
        if (this.O && (z = (xtaVar = this.simpleActionBar).N) != this.h0) {
            this.h0 = z;
            if (z) {
                i = 2131231246;
            } else {
                i = 2131232511;
            }
            xtaVar.setBackButtonImageAnimated(i);
            xta xtaVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746166;
            }
            xtaVar2.setBackButtonContentDescription(kh6.M0(i2, null));
        }
    }

    public final void b0(ArrayList arrayList) {
        boolean z;
        CharSequence charSequence;
        int i;
        String str;
        int i2;
        String str2;
        int i3 = 0;
        if (this.d.x()) {
            arrayList.add(sgc.E(a.getCurrentActionBarHeight()));
            lja ljaVar = this.f;
            ArrayList arrayList2 = ljaVar.d;
            ArrayList arrayList3 = ljaVar.w;
            if (ljaVar.x) {
                ArrayList arrayList4 = ljaVar.r;
                int size = arrayList4.size();
                int i4 = 0;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList4.get(i5);
                    i5++;
                    int i6 = cka.b;
                    sgc L = sgc.L(cka.class);
                    L.m = (CharSequence) ljaVar.n.get(i4);
                    L.H = (n09) obj;
                    arrayList.add(L);
                    i4++;
                }
                if (!ljaVar.s.isEmpty()) {
                    arrayList.add(sgc.s(kh6.M0(2131745146, null)));
                    ArrayList arrayList5 = ljaVar.s;
                    int size2 = arrayList5.size();
                    while (i3 < size2) {
                        Object obj2 = arrayList5.get(i3);
                        i3++;
                        int i7 = cka.b;
                        sgc L2 = sgc.L(cka.class);
                        L2.m = (CharSequence) ljaVar.n.get(i4);
                        L2.H = (ki7) obj2;
                        arrayList.add(L2);
                        i4++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(sgc.s(kh6.M0(2131745133, null)));
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (obj3 instanceof n09) {
                        n09 n09Var = (n09) obj3;
                        String str3 = n09Var.a;
                        int i9 = cka.b;
                        sgc L3 = sgc.L(cka.class);
                        L3.m = str3;
                        L3.H = n09Var;
                        arrayList.add(L3);
                    } else if (obj3 instanceof ki7) {
                        ki7 ki7Var = (ki7) obj3;
                        String str4 = ki7Var.a;
                        int i10 = cka.b;
                        sgc L4 = sgc.L(cka.class);
                        L4.m = str4;
                        L4.H = ki7Var;
                        arrayList.add(L4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(sgc.s(kh6.M0(2131745146, null)));
                int size4 = arrayList2.size();
                while (i3 < size4) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    ki7 ki7Var2 = (ki7) obj4;
                    String str5 = ki7Var2.a;
                    int i11 = cka.b;
                    sgc L5 = sgc.L(cka.class);
                    L5.m = str5;
                    L5.H = ki7Var2;
                    arrayList.add(L5);
                }
                return;
            }
            return;
        }
        arrayList.add(sgc.n(this.x, 188));
        this.d0.clear();
        for (int i12 = 0; i12 < 4; i12++) {
            if (njc.h(i12).o() && this.currentAccount != i12) {
                this.d0.add(Integer.valueOf(i12));
            }
        }
        Collections.sort(this.d0, new bs7((byte) 29));
        Set set = getMessagesController().x3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(rja.i(kh6.M0(2131749281, null), kh6.M0(2131749282, null), null, null, kh6.M0(2131749283, null), new jja(this, (byte) 0)));
            arrayList.add(sgc.D(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(rja.i(kh6.a0(null, null, 2131752114, kwb.k(new StringBuilder("+"), getUserConfig().f().phone, ze8.g())), bm.Q2(kh6.M0(2131752113, null), -1, 0, new ija(this, (byte) 1), null), kh6.M0(2131752111, null), new jja(this, (byte) 1), h3b.f2(kh6.M0(2131752109, null)), new jja(this, (byte) 2)));
            arrayList.add(sgc.D(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(rja.i(kh6.M0(2131742294, null), kh6.M0(2131742293, null), kh6.M0(2131742292, null), new jja(this, (byte) 3), kh6.M0(2131742291, null), new jja(this, (byte) 4)));
            arrayList.add(sgc.D(null));
        }
        if (this.d0.size() > 0) {
            arrayList.add(sgc.v(kh6.M0(2131745156, null)));
            for (int i13 = 0; i13 < this.d0.size(); i13++) {
                int intValue = ((Integer) this.d0.get(i13)).intValue();
                int i14 = nja.b;
                sgc L6 = sgc.L(nja.class);
                L6.d = i13;
                L6.A = intValue;
                arrayList.add(L6);
            }
            arrayList.add(sgc.D(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().n4.x0.f) {
            c D = c.D(this.currentAccount);
            if (nwb.I.o()) {
                i2 = 2131232747;
            } else {
                i2 = 2131232746;
            }
            String M0 = kh6.M0(2131742778, null);
            int i15 = gtb.W;
            String str6 = M0;
            if (ConnectionsManager.getInstance(njc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = gtb.b(M0);
            }
            String str7 = str6;
            if (D.A() > 0) {
                str2 = c.s(D.A(), false);
            } else {
                str2 = null;
            }
            arrayList.add(pja.i(25, 0, 0, i2, str7, null, str2));
            arrayList.add(sgc.D(null));
        }
        arrayList.add(pja.i(1, -14899731, -15431455, 2131232722, kh6.M0(2131745158, null), kh6.M0(2131745157, null), null));
        arrayList.add(pja.i(2, -1007845, -1996271, 2131232728, kh6.M0(2131745154, null), kh6.M0(2131745153, null), null));
        arrayList.add(pja.i(3, -11154873, -14175180, 2131232743, kh6.M0(2131745135, null), kh6.M0(2131745134, null), null));
        arrayList.add(pja.i(5, -765355, -2148011, 2131232744, kh6.M0(2131745139, null), kh6.M0(2131745138, null), null));
        arrayList.add(pja.i(6, -11565578, -13276952, 2131232729, kh6.M0(2131745152, null), kh6.M0(2131745151, null), null));
        arrayList.add(pja.i(7, -14899731, -15497247, 2131232734, kh6.M0(2131745145, null), kh6.M0(2131745144, null), null));
        arrayList.add(pja.i(8, -13451058, -14836538, 2131232730, kh6.M0(2131745149, null), kh6.M0(2131745148, null), null));
        arrayList.add(pja.i(9, -881871, -1940716, 2131232741, kh6.M0(2131745137, null), kh6.M0(2131745136, null), null));
        arrayList.add(pja.i(10, -3903756, -6335009, 2131232739, kh6.M0(2131745142, null), kh6.j0(), null));
        arrayList.add(sgc.D(null));
        if (!z && getMessagesController().n4.x0.f) {
            c D2 = c.D(this.currentAccount);
            if (nwb.I.o()) {
                i = 2131232747;
            } else {
                i = 2131232746;
            }
            String M02 = kh6.M0(2131742778, null);
            int i16 = gtb.W;
            String str8 = M02;
            if (ConnectionsManager.getInstance(njc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str8 = gtb.b(M02);
            }
            String str9 = str8;
            if (D2.A() > 0) {
                str = c.s(D2.A(), false);
            } else {
                str = null;
            }
            arrayList.add(pja.i(25, 0, 0, i, str9, null, str));
            arrayList.add(sgc.D(null));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(pja.i(11, -4826625, -10388225, 2131232742, kh6.M0(2131743817, null), null, null));
        }
        if (getMessagesController().j5()) {
            s5b v = s5b.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = kh6.M0(2131743801, null);
            if (v.e && j > 0) {
                charSequence = y7b.H0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(pja.i(12, -1071598, -1608430, 2131232745, M03, null, charSequence));
        }
        s5b v2 = s5b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(pja.i(13, -14965523, -15431455, 2131231130, kh6.M0(2131749270, null), null, y7b.H0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(pja.i(15, -765355, -2148011, 2131232731, kh6.M0(2131743838, null), null, null));
        }
        if (!getMessagesController().O3()) {
            boolean z2 = o21.a;
            arrayList.add(pja.i(16, -816335, -1940716, 2131232735, kh6.M0(2131745303, null), null, null));
        }
        if (((sgc) k10.g(1, arrayList)).a != 7) {
            arrayList.add(sgc.D(null));
        }
        arrayList.add(sgc.v(kh6.M0(2131745143, null)));
        arrayList.add(pja.i(17, -1007845, -1996271, 2131232724, kh6.M0(2131753971, null), null, null));
        arrayList.add(pja.i(18, -14965523, -15431455, 2131232732, kh6.M0(2131743828, null), null, null));
        arrayList.add(pja.i(23, -3903756, -6335009, 2131232733, kh6.M0(2131743825, null), null, null));
        arrayList.add(pja.i(19, -11154873, -14175180, 2131232740, kh6.M0(2131746451, null), null, null));
        if (o21.a) {
            arrayList.add(sgc.D(null));
            arrayList.add(sgc.v(kh6.M0(2131745150, null)));
            arrayList.add(pja.i(20, -11154873, -14175180, 0, kh6.M0(2131751571, null), null, null));
            arrayList.add(pja.i(21, -11154873, -14175180, 0, kh6.M0(2131751572, null), null, null));
            arrayList.add(pja.i(22, -765355, -2148011, 0, kh6.M0(2131751608, null), null, null));
        }
        arrayList.add(sgc.m(this.N));
    }

    public final void c0() {
        xi7.s1(this.currentAccount).j0(null);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new ha1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.h0 = true;
        this.simpleActionBar.setTitle(kh6.M0(2131745159, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new vv8(this, (byte) 14));
        this.simpleActionBar.setBackground(null);
        dua E = this.simpleActionBar.E();
        eua a = E.a(0, 2131232512);
        a.N();
        a.E0 = new z20(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(kh6.M0(2131745500, null));
        eua a2 = E.a(1, 2131231250);
        this.e = a2;
        a2.setContentDescription(kh6.M0(2131754834, null));
        this.e.e(2, 2131232205, kh6.M0(2131748478, null));
        lja ljaVar = new lja(this, this, context);
        this.f = ljaVar;
        ljaVar.H();
        gic gicVar = new gic(this, new mq8(this, (byte) 23), new kja(this), new kja(this));
        this.c = gicVar;
        gicVar.setCaptureSectionsDecoratorAllowed(true);
        gic gicVar2 = this.c;
        gicVar2.h3.r = false;
        gicVar2.y1();
        this.c.setSectionsDrawBackground(true);
        nh0.i(this.c, 0, 0, bm.M(12.0f), this.f0);
        this.c.setClipToPadding(false);
        this.c.j(new no7(this, (byte) 24));
        this.b.addView(this.c, k1f.e(-1, -1, 119));
        View view = new View(context);
        this.Q = view;
        view.setBackground(getBaseSimpleGlass().b(this.Q));
        this.b.addView(this.Q, k1f.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, k1f.e(-1, -2, 55));
        mt5 mt5Var = new mt5(0, true, true);
        this.h = mt5Var;
        mt5Var.I = true;
        mt5Var.a = this;
        mt5Var.b = this;
        this.x = new FrameLayout(context);
        i46 i46Var = new i46((byte) 24, context, this);
        this.E = i46Var;
        this.x.addView(i46Var, k1f.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.E.setOnClickListener(new jja(this, (byte) 5));
        w7f.a(this.E);
        this.x.addOnLayoutChangeListener(new bm1(this, (byte) 10));
        this.F = new u29(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        frameLayout.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.F.addView(this.y, k1f.e(90, 90, 51));
        ha1 ha1Var = this.b;
        ha1Var.addView(this.F, ha1Var.indexOfChild(this.c) + 1, k1f.c(-1.0f, -1));
        this.G = new zc0((iwb) null);
        lf0 lf0Var = new lf0(context);
        this.H = lf0Var;
        lf0Var.setRoundRadius(bm.M(90.0f));
        this.y.addView(this.H, k1f.c(-1.0f, -1));
        ih5 ih5Var = new ih5(this, context);
        this.r = ih5Var;
        ih5Var.setSize(bm.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, k1f.c(-1.0f, -1));
        n0(false, false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        int M = bm.M(32.0f);
        int i = nwb.a7;
        ShapeDrawable K = nwb.K(M, getThemedColor(i));
        hxb M2 = lxb.M(i);
        iwb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(K);
        lxb.j(frameLayout2, K, M2, null, resourceProvider);
        this.I.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.J = frameLayout3;
        int M3 = bm.M(30.0f);
        int i2 = nwb.Di;
        ShapeDrawable K2 = nwb.K(M3, getThemedColor(i2));
        hxb M4 = lxb.M(i2);
        iwb resourceProvider2 = getResourceProvider();
        frameLayout3.setBackground(K2);
        lxb.j(frameLayout3, K2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.K.setImageResource(2131231151);
        this.J.addView(this.K, k1f.e(22, 22, 17));
        this.I.addView(this.J, k1f.c(30.0f, 30));
        this.I.setPivotX(0.0f);
        this.I.setPivotY(0.0f);
        ha1 ha1Var2 = this.b;
        ha1Var2.addView(this.I, ha1Var2.indexOfChild(this.F) + 1, k1f.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 22.0f);
        this.L.setTypeface(bm.o());
        this.L.setGravity(17);
        this.L.setSingleLine();
        TextView textView2 = this.L;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView l = js8.l(this.x, this.L, k1f.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        this.M.setGravity(17);
        this.M.setSingleLine();
        this.M.setEllipsize(truncateAt);
        TextView l2 = js8.l(this.x, this.M, k1f.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.N = l2;
        l2.setTextSize(1, 14.0f);
        lxb.X(this.N, nwb.B6, getResourceProvider());
        this.N.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), bm.M(10.0f));
        this.N.setGravity(17);
        TextView textView3 = this.N;
        int i3 = nwb.i6;
        lxb.R(textView3, nwb.f0(getThemedColor(i3), 2, -1), null, lxb.M(i3), getResourceProvider());
        this.N.setOnClickListener(new jja(this, (byte) 6));
        this.P = new View(context);
        o0(true, false);
        this.c.h3.O(false);
        m0(getUserConfig().f());
        q0();
        a0();
        this.simpleActionBar.setBackground(null);
        int i4 = this.mSystemInsets.b;
        if (this.Q != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i4;
            ViewGroup.LayoutParams layoutParams = this.Q.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                this.Q.setLayoutParams(layoutParams);
            }
        }
        o0(true, false);
        ha1 ha1Var3 = this.b;
        kja kjaVar = new kja(this);
        WeakHashMap weakHashMap = aqc.a;
        spc.i(ha1Var3, kjaVar);
        ha1 ha1Var4 = this.b;
        this.fragmentView = ha1Var4;
        return ha1Var4;
    }

    public final void d0() {
        boolean z;
        TLRPC.User X1 = xi7.s1(this.currentAccount).X1(Long.valueOf(njc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = njc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        mt5 mt5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        mt5Var.n(z, new ija(this, (byte) 0), new h5((byte) 6), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        gic gicVar;
        if (i == dv7.B3) {
            m0(getUserConfig().f());
            gic gicVar2 = this.c;
            if (gicVar2 != null) {
                gicVar2.h3.O(true);
            }
        } else if (i == 2) {
            m0(getUserConfig().f());
        } else if (i == dv7.u1 && (gicVar = this.c) != null) {
            gicVar.h3.O(true);
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean e() {
        return true;
    }

    public final void e0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        TLRPC.VideoSize y;
        this.g0 = -1;
        if (tL_error == null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getUserConfig().e()));
            if (X1 == null) {
                X1 = getUserConfig().f();
                if (X1 == null) {
                    return;
                }
                getMessagesController().j4(X1, false, false);
            } else {
                getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = hf4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = hf4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = hf4.y(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            X1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (x != null) {
                tL_userProfilePhoto.photo_small = x.location;
            }
            if (x2 != null) {
                tL_userProfilePhoto.photo_big = x2.location;
            }
            if (x != null && this.s != null) {
                hf4.H(this.currentAccount);
                File L = hf4.L(x, null, true, true);
                hf4.H(this.currentAccount);
                hf4.L(this.s, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String l = op9.l(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                vs5.z().P(l, op9.l(sb2, x.location.local_id, "@90_90"), ws5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                hf4.H(this.currentAccount);
                new File(str).renameTo(hf4.L(y, "mp4", true, true));
            } else if (x2 != null && this.w != null) {
                hf4.H(this.currentAccount);
                File L2 = hf4.L(x2, null, true, true);
                hf4.H(this.currentAccount);
                hf4.L(this.w, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().o1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().m2(Y1, false);
            }
            m0(X1);
        }
        this.s = null;
        this.w = null;
        n0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(xi7.w5));
        getNotificationCenter().k(dv7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void f0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.H.n(ws5.e(fileLocation), "90_90", this.G, null);
            n0(true, false);
        } else if (this.s == null) {
            return;
        } else {
            TLRPC.TL_photos_uploadProfilePhoto tL_photos_uploadProfilePhoto = new TLRPC.TL_photos_uploadProfilePhoto();
            if (inputFile != null) {
                tL_photos_uploadProfilePhoto.file = inputFile;
                tL_photos_uploadProfilePhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tL_photos_uploadProfilePhoto.video = inputFile2;
                int i = tL_photos_uploadProfilePhoto.flags;
                tL_photos_uploadProfilePhoto.video_start_ts = d;
                tL_photos_uploadProfilePhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tL_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
                tL_photos_uploadProfilePhoto.flags |= 16;
            }
            this.g0 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new qr7(this, str, (byte) 26));
        }
        this.simpleActionBar.E().requestLayout();
    }

    public final void g0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
        dy6 d0 = dy6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new sd7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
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
        return this.c;
    }

    public final void h0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = xi7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new qr7(this, tL_attachMenuBot, (byte) 25), 66);
    }

    public final void i0(sgc sgcVar) {
        Runnable hj9Var;
        Object obj = sgcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
                LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
            } else {
                l6d.a(getParentActivity(), new jp9(this, tL_attachMenuBot, (byte) 6), null);
            }
        } else if (sgcVar.I(nja.class)) {
            int i = sgcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        } else if (sgcVar.I(cka.class)) {
            Object obj2 = sgcVar.H;
            if (obj2 instanceof n09) {
                n09 n09Var = (n09) obj2;
                jq5 parentLayout = getParentLayout();
                n09Var.b.run();
                bm.i3(parentLayout, n09Var.c);
            } else if (obj2 instanceof ki7) {
                dv7.f(this.currentAccount).k(dv7.e1, this.f.F, ((ki7) obj2).c);
            }
            Object obj3 = sgcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (sgcVar.d) {
                case 1:
                    k0(new UserInfoActivity());
                    return;
                case 2:
                    k0(new ThemeActivity(0));
                    return;
                case 3:
                    k0(new PrivacySettingsActivity());
                    return;
                case 4:
                case 14:
                case 24:
                case 26:
                case 27:
                case 28:
                default:
                    return;
                case 5:
                    k0(new NotificationsSettingsActivity());
                    return;
                case 6:
                    k0(new DataSettingsActivity());
                    return;
                case 7:
                    k0(new FiltersSetupActivity());
                    return;
                case 8:
                    k0(new SessionsActivity(0));
                    return;
                case 9:
                    k0(new je6());
                    return;
                case 10:
                    k0(new LanguageSelectActivity());
                    return;
                case 11:
                    k0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    k0(new y7b());
                    return;
                case 13:
                    k0(new gqb());
                    return;
                case 15:
                    k0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    d25.a1(false, yk0.a(njc.t0).b());
                    return;
                case 17:
                    showDialog(dk.R(this, this.resourceProvider));
                    return;
                case 18:
                    v11.u(getParentActivity(), kh6.M0(2131743826, null));
                    return;
                case 19:
                    v11.u(getParentActivity(), kh6.M0(2131746449, null));
                    return;
                case 20:
                    ProfileActivity.w3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.w3(getParentActivity(), true);
                    return;
                case 22:
                    mf4.a();
                    return;
                case 23:
                    if (xi7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    } else {
                        v11.u(getParentActivity(), kh6.M0(2131743824, null));
                        return;
                    }
                case 25:
                    k0(new ozc());
                    return;
                case 29:
                    Runnable runnable = this.T;
                    if (runnable != null) {
                        runnable.run();
                    }
                    int i2 = this.currentAccount;
                    xx9 xx9Var = new xx9(this, (byte) 6);
                    jl9 c0 = jl9.c0(i2);
                    if (c0 != null) {
                        xx9Var.a(c0);
                        hj9Var = new vc((byte) 10);
                    } else {
                        dv7 f = dv7.f(i2);
                        te8 te8Var = new te8(i2, f, xx9Var, (byte) 1);
                        f.a(te8Var, dv7.I3);
                        hj9Var = new hj9(f, te8Var, (byte) 8);
                    }
                    this.T = hj9Var;
                    return;
            }
        }
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.a.f;
    }

    @Override
    public final v45 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(sgc sgcVar, View view) {
        String str;
        Object obj = sgcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            fy0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new ija(this, (byte) 2));
            return true;
        }
        if (sgcVar.I(cka.class)) {
            Object obj2 = sgcVar.H;
            if (obj2 instanceof n09) {
                str = ((n09) obj2).h;
            } else if (obj2 instanceof ki7) {
                str = ((ki7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                wz5 K = wz5.K(this, view);
                K.b(2131232214, kh6.M0(2131751720, null), new wx9(this, str, (byte) 23), false);
                K.Z(this.c.a1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void k0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (bm.R1() && (launchActivity = LaunchActivity.H1) != null && (actionBarLayout = launchActivity.r0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.j(false, false);
            }
            gq5 gq5Var = new gq5(eVar);
            gq5Var.c = true;
            gq5Var.g = true;
            actionBarLayout.R(gq5Var);
            return;
        }
        presentFragment(eVar);
    }

    public final void l0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.Q;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void m0(TLRPC.User user) {
        String str;
        if (this.H == null || this.g0 != -1) {
            return;
        }
        this.G.q(user);
        this.H.g(user, this.G);
        this.L.setText(bkc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(ze8.g().f("+" + user.phone));
        }
        String p = bkc.p(user);
        if (p != null) {
            sb.append(" • @");
            sb.append(p);
        }
        this.M.setText(sb);
        TextView textView = this.N;
        String str2 = null;
        try {
            PackageInfo packageInfo = org.telegram.messenger.a.b.getPackageManager().getPackageInfo(org.telegram.messenger.a.b.getPackageName(), 0);
            int i = packageInfo.versionCode;
            int i2 = i / 10;
            int i3 = i % 10;
            if (i3 != 1 && i3 != 2) {
                org.telegram.messenger.a.t();
                str = "universal " + Build.CPU_ABI + " " + Build.CPU_ABI2;
            } else {
                str = "store bundled " + Build.CPU_ABI + " " + Build.CPU_ABI2;
            }
            Locale locale = Locale.US;
            str2 = kh6.a0(null, null, 2131743796, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            mf4.g(e, true);
        }
        textView.setText(str2);
    }

    public final void n0(boolean z, boolean z2) {
        if (this.r == null) {
            return;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.n = null;
        }
        if (z2) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.n = animatorSet2;
            ih5 ih5Var = this.r;
            if (z) {
                ih5Var.setVisibility(0);
                this.n.playTogether(ObjectAnimator.ofFloat(this.r, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ih5Var, View.ALPHA, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new h9a((byte) 1, this, z));
            this.n.start();
            return;
        }
        ih5 ih5Var2 = this.r;
        if (z) {
            ih5Var2.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        ih5Var2.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void o0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tja.o0(boolean, boolean):void");
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        xta xtaVar = this.simpleActionBar;
        if (xtaVar.N) {
            if (z) {
                xtaVar.x(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        t7d t7dVar = this.S;
        if (t7dVar != null) {
            t7dVar.a();
            this.S = null;
        }
        dv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        t7d t7dVar2 = new t7d(notificationCenter, this);
        t7dVar2.b(2);
        t7dVar2.b(dv7.B3);
        t7dVar2.b(dv7.u1);
        this.S = t7dVar2;
        Bundle bundle = this.arguments;
        int i = 0;
        if (bundle != null) {
            this.O = bundle.getBoolean("hasMainTabs", false);
        }
        if (this.O) {
            i = bm.M(72.0f);
        }
        this.f0 = i;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        Runnable runnable = this.T;
        if (runnable != null) {
            runnable.run();
            this.T = null;
        }
        t7d t7dVar = this.S;
        if (t7dVar != null) {
            t7dVar.a();
            this.S = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        bic bicVar = this.c.h3;
        if (bicVar != null) {
            bicVar.O(false);
        }
    }

    public final void p0() {
        if (this.F != null && this.y != null) {
            float height = this.E.getHeight() / 2.0f;
            View view = this.E;
            float f = 1.0f;
            while (view != null && view != this.fragmentView && (view.getParent() instanceof View)) {
                height += view.getY();
                f *= view.getAlpha();
                view = (View) view.getParent();
            }
            if (view == this.fragmentView && this.E.isAttachedToWindow() && this.E.getHeight() != 0) {
                float f2 = 0.0f;
                for (View view2 = this.x; view2 != null && view2 != this.c && (view2.getParent() instanceof View); view2 = (View) view2.getParent()) {
                    f2 += view2.getY();
                }
                float paddingTop = (height - f2) + this.c.getPaddingTop();
                mja mjaVar = this.F;
                float f3 = -bm.M(16.0f);
                ou7 ou7Var = mjaVar.n;
                if (ou7Var != null && ou7Var.c) {
                    f3 = ou7Var.e.centerY();
                }
                float a = r2f.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
                float max = Math.max(height, f3);
                this.a0 = height;
                this.b0 = paddingTop;
                this.c0 = f3;
                float M = bm.M(90.0f);
                float scaleX = this.E.getScaleX() * (bm.U1(bm.M(this.F.getHiddenAvatarSizeDp()), M, a) / M);
                float f4 = (M * scaleX) / 2.0f;
                float width = (this.F.getWidth() / 2.0f) - f4;
                if (max != this.X || scaleX != this.Y || a != this.Z || f != this.F.getAlpha() || width != this.y.getTranslationX()) {
                    this.X = max;
                    this.Y = scaleX;
                    this.Z = a;
                    this.F.setAlpha(f);
                    this.y.setScaleX(scaleX);
                    this.y.setScaleY(scaleX);
                    this.y.setTranslationX(width);
                    float f5 = max - f4;
                    this.y.setTranslationY(f5);
                    this.I.setAlpha(r2f.a(bm.A1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
                    this.I.setScaleX(scaleX);
                    this.I.setScaleY(scaleX);
                    this.I.setTranslationX((bm.M(60.0f) * scaleX) + width);
                    this.I.setTranslationY((bm.M(60.0f) * scaleX) + f5);
                    this.F.setHideProgress(1.0f - a);
                }
            } else if (this.Z != 0.0f) {
                this.Z = 0.0f;
                this.F.setHideProgress(1.0f);
                this.I.setAlpha(0.0f);
            }
        }
    }

    public final void q0() {
        this.L.setTextColor(getThemedColor(nwb.G6));
        this.M.setTextColor(getThemedColor(nwb.y6));
        this.d.V();
        int themedColor = getThemedColor(nwb.d6);
        if (this.P.getBackground() == null || themedColor != this.U) {
            this.U = themedColor;
            this.P.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{nwb.r1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        if (i == 0) {
            a0();
        }
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    @Override
    public final void w() {
        this.c.C0(0);
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void H() {
    }

    @Override
    public final void U() {
    }

    public tja() {
        this(null);
    }

    @Override
    public final void D(float f, int i) {
    }
}
