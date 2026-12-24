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
import org.telegram.tlgen.TLMethod_messages_toggleBotInAttachMenu;
import org.telegram.tlgen.TLMethod_photos_uploadProfilePhoto;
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
public final class bna extends e implements tw7, uu5, pq6, nb4 {
    public bm6 E;
    public tma F;
    public ad0 G;
    public mf0 H;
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
    public xcd S;
    public Runnable T;
    public int U;
    public boolean V;
    public ValueAnimator W;
    public float X;
    public float Y;
    public float Z;
    public final mn0 a;
    public float a0;
    public ha1 b;
    public float b0;
    public pmc c;
    public float c0;
    public kxa d;
    public final ArrayList d0;
    public kxa e;
    public int e0;
    public sma f;
    public int f0;
    public int g0;
    public vu5 h;
    public boolean h0;
    public AnimatorSet n;
    public ti5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public bna(Bundle bundle) {
        super(bundle);
        this.a = new mn0(0, this, a73.h, 350L, false);
        this.R = 0;
        this.Z = -1.0f;
        this.d0 = new ArrayList();
        this.g0 = -1;
        this.h0 = true;
    }

    @Override
    public final y55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void I(float f) {
        ti5 ti5Var = this.r;
        if (ti5Var == null) {
            return;
        }
        ti5Var.setProgress(f);
    }

    @Override
    public final void O(boolean z, boolean z2) {
        ti5 ti5Var = this.r;
        if (ti5Var == null) {
            return;
        }
        ti5Var.setProgress(0.0f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.g3(new kj1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    public final void a0() {
        dxa dxaVar;
        boolean z;
        int i;
        int i2;
        if (this.O && (z = (dxaVar = this.simpleActionBar).N) != this.h0) {
            this.h0 = z;
            if (z) {
                i = 2131231248;
            } else {
                i = 2131232515;
            }
            dxaVar.setBackButtonImageAnimated(i);
            dxa dxaVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746092;
            }
            dxaVar2.setBackButtonContentDescription(wi6.M0(i2, null));
        }
    }

    public final void b0(ArrayList arrayList) {
        boolean z;
        int i;
        CharSequence charSequence;
        int i2;
        String str;
        int i3;
        String str2;
        int i4 = 0;
        if (this.d.x()) {
            arrayList.add(ykc.F(a.getCurrentActionBarHeight()));
            sma smaVar = this.f;
            ArrayList arrayList2 = smaVar.d;
            ArrayList arrayList3 = smaVar.w;
            if (smaVar.x) {
                ArrayList arrayList4 = smaVar.r;
                int size = arrayList4.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList4.get(i6);
                    i6++;
                    int i7 = kna.b;
                    ykc M = ykc.M(kna.class);
                    M.m = (CharSequence) smaVar.n.get(i5);
                    M.H = (x29) obj;
                    arrayList.add(M);
                    i5++;
                }
                if (!smaVar.s.isEmpty()) {
                    arrayList.add(ykc.s(wi6.M0(2131745066, null)));
                    ArrayList arrayList5 = smaVar.s;
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        int i8 = kna.b;
                        ykc M2 = ykc.M(kna.class);
                        M2.m = (CharSequence) smaVar.n.get(i5);
                        M2.H = (ck7) obj2;
                        arrayList.add(M2);
                        i5++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(ykc.s(wi6.M0(2131745053, null)));
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (obj3 instanceof x29) {
                        x29 x29Var = (x29) obj3;
                        String str3 = x29Var.a;
                        int i10 = kna.b;
                        ykc M3 = ykc.M(kna.class);
                        M3.m = str3;
                        M3.H = x29Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof ck7) {
                        ck7 ck7Var = (ck7) obj3;
                        String str4 = ck7Var.a;
                        int i11 = kna.b;
                        ykc M4 = ykc.M(kna.class);
                        M4.m = str4;
                        M4.H = ck7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(ykc.s(wi6.M0(2131745066, null)));
                int size4 = arrayList2.size();
                while (i4 < size4) {
                    Object obj4 = arrayList2.get(i4);
                    i4++;
                    ck7 ck7Var2 = (ck7) obj4;
                    String str5 = ck7Var2.a;
                    int i12 = kna.b;
                    ykc M5 = ykc.M(kna.class);
                    M5.m = str5;
                    M5.H = ck7Var2;
                    arrayList.add(M5);
                }
                return;
            }
            return;
        }
        arrayList.add(ykc.n(this.x, 188));
        this.d0.clear();
        for (int i13 = 0; i13 < 4; i13++) {
            if (znc.h(i13).o() && this.currentAccount != i13) {
                this.d0.add(Integer.valueOf(i13));
            }
        }
        Collections.sort(this.d0, new jla((byte) 1));
        Set set = getMessagesController().x3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(zma.i(wi6.M0(2131749215, null), wi6.M0(2131749216, null), null, null, wi6.M0(2131749217, null), new pma(this, (byte) 0)));
            arrayList.add(ykc.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(zma.i(wi6.a0(null, null, 2131752112, m0c.k(new StringBuilder("+"), getUserConfig().f().phone, mh8.g())), bm.R2(wi6.M0(2131752111, null), -1, 0, new oma(this, (byte) 1), null), wi6.M0(2131752109, null), new pma(this, (byte) 1), o6b.k2(wi6.M0(2131752107, null)), new pma(this, (byte) 2)));
            arrayList.add(ykc.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(zma.i(wi6.M0(2131742177, null), wi6.M0(2131742176, null), wi6.M0(2131742175, null), new pma(this, (byte) 3), wi6.M0(2131742174, null), new pma(this, (byte) 4)));
            arrayList.add(ykc.E(null));
        }
        if (this.d0.size() > 0) {
            arrayList.add(ykc.v(wi6.M0(2131745076, null)));
            for (int i14 = 0; i14 < this.d0.size(); i14++) {
                int intValue = ((Integer) this.d0.get(i14)).intValue();
                int i15 = vma.b;
                ykc M6 = ykc.M(vma.class);
                M6.d = i14;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(ykc.E(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().n4.B0.f) {
            long f = u95.e(this.currentAccount).f();
            if (p0c.I.o()) {
                i3 = 2131232751;
            } else {
                i3 = 2131232750;
            }
            String M0 = wi6.M0(2131742666, null);
            int i16 = gxb.a0;
            i = 1790679020;
            String str6 = M0;
            if (ConnectionsManager.getInstance(znc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = gxb.b(M0);
            }
            String str7 = str6;
            if (f > 0) {
                str2 = c.v(f, false);
            } else {
                str2 = null;
            }
            arrayList.add(xma.i(25, 0, 0, i3, str7, null, str2));
            arrayList.add(ykc.E(null));
        } else {
            i = 1790679020;
        }
        arrayList.add(xma.i(1, -14899731, -15431455, 2131232726, wi6.M0(2131745078, null), wi6.M0(2131745077, null), null));
        arrayList.add(xma.i(2, -1007845, -1996271, 2131232732, wi6.M0(2131745074, null), wi6.M0(2131745073, null), null));
        arrayList.add(xma.i(3, -11154873, -14175180, 2131232747, wi6.M0(2131745055, null), wi6.M0(2131745054, null), null));
        arrayList.add(xma.i(5, -765355, -2148011, 2131232748, wi6.M0(2131745059, null), wi6.M0(2131745058, null), null));
        arrayList.add(xma.i(6, -11565578, -13276952, 2131232733, wi6.M0(2131745072, null), wi6.M0(2131745071, null), null));
        arrayList.add(xma.i(7, -14899731, -15497247, 2131232738, wi6.M0(2131745065, null), wi6.M0(2131745064, null), null));
        arrayList.add(xma.i(8, -13451058, -14836538, 2131232734, wi6.M0(2131745069, null), wi6.M0(2131745068, null), null));
        arrayList.add(xma.i(9, -881871, -1940716, 2131232745, wi6.M0(2131745057, null), wi6.M0(2131745056, null), null));
        arrayList.add(xma.i(10, -3903756, -6335009, 2131232743, wi6.M0(2131745062, null), wi6.j0(), null));
        arrayList.add(ykc.E(null));
        if (!z && getMessagesController().n4.B0.f) {
            long f2 = u95.e(this.currentAccount).f();
            if (p0c.I.o()) {
                i2 = 2131232751;
            } else {
                i2 = 2131232750;
            }
            String M02 = wi6.M0(2131742666, null);
            int i17 = gxb.a0;
            String str8 = M02;
            if (ConnectionsManager.getInstance(znc.t0).getCurrentTime() - i <= 2419200) {
                str8 = gxb.b(M02);
            }
            String str9 = str8;
            if (f2 > 0) {
                str = c.v(f2, false);
            } else {
                str = null;
            }
            arrayList.add(xma.i(25, 0, 0, i2, str9, null, str));
            arrayList.add(ykc.E(null));
        }
        if (!getMessagesController().P3()) {
            arrayList.add(xma.i(11, -4826625, -10388225, 2131232746, wi6.M0(2131743708, null), null, null));
        }
        if (getMessagesController().l5()) {
            a9b v = a9b.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = wi6.M0(2131743692, null);
            if (v.e && j > 0) {
                charSequence = fbb.I0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(xma.i(12, -1071598, -1608430, 2131232749, M03, null, charSequence));
        }
        a9b v2 = a9b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(xma.i(13, -14965523, -15431455, 2131231130, wi6.M0(2131749204, null), null, fbb.I0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().P3()) {
            arrayList.add(xma.i(15, -765355, -2148011, 2131232735, wi6.M0(2131743729, null), null, null));
        }
        if (!getMessagesController().Q3()) {
            boolean z2 = l21.a;
            arrayList.add(xma.i(16, -816335, -1940716, 2131232739, wi6.M0(2131745223, null), null, null));
        }
        if (((ykc) o40.h(1, arrayList)).a != 7) {
            arrayList.add(ykc.E(null));
        }
        arrayList.add(ykc.v(wi6.M0(2131745063, null)));
        arrayList.add(xma.i(17, -1007845, -1996271, 2131232728, wi6.M0(2131753971, null), null, null));
        arrayList.add(xma.i(18, -14965523, -15431455, 2131232736, wi6.M0(2131743719, null), null, null));
        arrayList.add(xma.i(23, -3903756, -6335009, 2131232737, wi6.M0(2131743716, null), null, null));
        arrayList.add(xma.i(19, -11154873, -14175180, 2131232744, wi6.M0(2131746377, null), null, null));
        if (l21.a) {
            arrayList.add(ykc.E(null));
            arrayList.add(ykc.v(wi6.M0(2131745070, null)));
            arrayList.add(xma.i(20, -11154873, -14175180, 0, wi6.M0(2131751569, null), null, null));
            arrayList.add(xma.i(21, -11154873, -14175180, 0, wi6.M0(2131751570, null), null, null));
            arrayList.add(xma.i(22, -765355, -2148011, 0, wi6.M0(2131751606, null), null, null));
        }
        arrayList.add(ykc.m(this.N));
    }

    public final void c0() {
        pk7.u1(this.currentAccount).j0(null);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new ha1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.h0 = true;
        this.simpleActionBar.setTitle(wi6.M0(2131745079, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ey8(this, (byte) 15));
        this.simpleActionBar.setBackground(null);
        jxa D = this.simpleActionBar.D();
        kxa a = D.a(0, 2131232516);
        a.N();
        a.E0 = new y20(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(wi6.M0(2131745426, null));
        kxa a2 = D.a(1, 2131231252);
        this.e = a2;
        a2.setContentDescription(wi6.M0(2131754834, null));
        this.e.e(2, 2131232209, wi6.M0(2131748412, null));
        sma smaVar = new sma(this, this, context);
        this.f = smaVar;
        smaVar.H();
        pmc pmcVar = new pmc(this, new ys8(this, (byte) 23), new rma(this), new rma(this));
        this.c = pmcVar;
        pmcVar.setCaptureSectionsDecoratorAllowed(true);
        pmc pmcVar2 = this.c;
        pmcVar2.g3.r = false;
        pmcVar2.z1();
        this.c.setSectionsDrawBackground(true);
        oh0.i(this.c, 0, 0, bm.M(12.0f), this.f0);
        this.c.setClipToPadding(false);
        this.c.l(new eq7(this, (byte) 24));
        this.b.addView(this.c, n6f.e(-1, -1, 119));
        View view = new View(context);
        this.Q = view;
        view.setBackground(getBaseSimpleGlass().b(this.Q));
        this.b.addView(this.Q, n6f.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, n6f.e(-1, -2, 55));
        vu5 vu5Var = new vu5(0, true, true);
        this.h = vu5Var;
        vu5Var.I = true;
        vu5Var.a = this;
        vu5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        bm6 bm6Var = new bm6((byte) 22, context, this);
        this.E = bm6Var;
        this.x.addView(bm6Var, n6f.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.E.setOnClickListener(new pma(this, (byte) 5));
        bdf.a(this.E);
        this.x.addOnLayoutChangeListener(new yl1(this, (byte) 10));
        this.F = new i59(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.F.addView(this.y, n6f.e(90, 90, 51));
        ha1 ha1Var = this.b;
        ha1Var.addView(this.F, ha1Var.indexOfChild(this.c) + 1, n6f.c(-1.0f, -1));
        this.G = new ad0((k0c) null);
        mf0 mf0Var = new mf0(context);
        this.H = mf0Var;
        mf0Var.setRoundRadius(bm.M(90.0f));
        this.y.addView(this.H, n6f.c(-1.0f, -1));
        ti5 ti5Var = new ti5(this, context);
        this.r = ti5Var;
        ti5Var.setSize(bm.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, n6f.c(-1.0f, -1));
        n0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.I = frameLayout3;
        int M = bm.M(32.0f);
        int i = p0c.U6;
        ShapeDrawable I = p0c.I(M, getThemedColor(i));
        n1c M2 = r1c.M(i);
        k0c resourceProvider = getResourceProvider();
        frameLayout3.setBackground(I);
        r1c.j(frameLayout3, I, M2, null, resourceProvider);
        this.I.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.J = frameLayout4;
        int M3 = bm.M(30.0f);
        int i2 = p0c.xi;
        ShapeDrawable I2 = p0c.I(M3, getThemedColor(i2));
        n1c M4 = r1c.M(i2);
        k0c resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(I2);
        r1c.j(frameLayout4, I2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.K.setImageResource(2131231151);
        this.J.addView(this.K, n6f.e(22, 22, 17));
        this.I.addView(this.J, n6f.c(30.0f, 30));
        this.I.setPivotX(0.0f);
        this.I.setPivotY(0.0f);
        ha1 ha1Var2 = this.b;
        ha1Var2.addView(this.I, ha1Var2.indexOfChild(this.F) + 1, n6f.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 22.0f);
        this.L.setTypeface(bm.o());
        this.L.setGravity(17);
        this.L.setSingleLine();
        TextView textView2 = this.L;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView m = vu8.m(this.x, this.L, n6f.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.M = m;
        m.setTextSize(1, 13.0f);
        this.M.setGravity(17);
        this.M.setSingleLine();
        this.M.setEllipsize(truncateAt);
        TextView m2 = vu8.m(this.x, this.M, n6f.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.N = m2;
        m2.setTextSize(1, 14.0f);
        r1c.X(this.N, p0c.v6, getResourceProvider());
        this.N.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), bm.M(10.0f));
        this.N.setGravity(17);
        TextView textView3 = this.N;
        int i3 = p0c.c6;
        r1c.R(textView3, p0c.d0(getThemedColor(i3), 2, -1), null, r1c.M(i3), getResourceProvider());
        this.N.setOnClickListener(new pma(this, (byte) 6));
        this.P = new View(context);
        p0(true, false);
        this.c.g3.O(false);
        m0(getUserConfig().f());
        r0();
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
        p0(true, false);
        ha1 ha1Var3 = this.b;
        rma rmaVar = new rma(this);
        WeakHashMap weakHashMap = cvc.a;
        uuc.i(ha1Var3, rmaVar);
        ha1 ha1Var4 = this.b;
        this.fragmentView = ha1Var4;
        return ha1Var4;
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0() {
        boolean z;
        TLRPC.User Z1 = pk7.u1(this.currentAccount).Z1(Long.valueOf(znc.h(this.currentAccount).e()));
        if (Z1 == null) {
            Z1 = znc.h(this.currentAccount).f();
        }
        if (Z1 == null) {
            return;
        }
        vu5 vu5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = Z1.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        vu5Var.n(z, new oma(this, (byte) 0), new h5((byte) 6), 0);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        pmc pmcVar;
        if (i == xw7.E3) {
            m0(getUserConfig().f());
            pmc pmcVar2 = this.c;
            if (pmcVar2 != null) {
                pmcVar2.g3.O(true);
            }
        } else if (i == 2) {
            m0(getUserConfig().f());
        } else {
            if (i != xw7.h4) {
                if (i != xw7.j4) {
                    if (i == xw7.u1 && (pmcVar = this.c) != null) {
                        pmcVar.g3.O(true);
                        return;
                    }
                    return;
                }
            } else if (!this.isPaused) {
                u95.e(this.currentAccount).j(false);
            }
            pmc pmcVar3 = this.c;
            if (pmcVar3 != null) {
                pmcVar3.g3.O(true);
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        TLRPC.VideoSize z;
        this.g0 = -1;
        if (tL_error == null) {
            TLRPC.User Z1 = getMessagesController().Z1(Long.valueOf(getUserConfig().e()));
            if (Z1 == null) {
                Z1 = getUserConfig().f();
                if (Z1 == null) {
                    return;
                }
                getMessagesController().l4(Z1, false, false);
            } else {
                getUserConfig().v(Z1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = uf4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = uf4.y(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = uf4.z(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            Z1.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.s != null) {
                uf4.I(this.currentAccount);
                File M = uf4.M(y, null, true, true);
                uf4.I(this.currentAccount);
                uf4.M(this.s, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String l = nu9.l(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                fu5.z().P(l, nu9.l(sb2, y.location.local_id, "@90_90"), gu5.m(this.currentAccount, 1, Z1));
            }
            if (z != null && str != null) {
                uf4.I(this.currentAccount);
                new File(str).renameTo(uf4.M(z, "mp4", true, true));
            } else if (y2 != null && this.w != null) {
                uf4.I(this.currentAccount);
                File M2 = uf4.M(y2, null, true, true);
                uf4.I(this.currentAccount);
                uf4.M(this.w, null, true, true).renameTo(M2);
            }
            getMessagesController().U0(Z1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Z1);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull a2 = getMessagesController().a2(getUserConfig().e());
            if (a2 != null) {
                a2.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(a2, false);
            }
            m0(Z1);
        }
        this.s = null;
        this.w = null;
        n0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(pk7.w5));
        getNotificationCenter().k(xw7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void f0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.H.n(gu5.e(fileLocation), "90_90", this.G, null);
            n0(true, false);
        } else if (this.s == null) {
            return;
        } else {
            if (photoSize != null) {
                this.s = photoSize.location;
            }
            if (photoSize2 != null) {
                this.w = photoSize2.location;
            }
            TLMethod_photos_uploadProfilePhoto tLMethod_photos_uploadProfilePhoto = new TLMethod_photos_uploadProfilePhoto();
            if (inputFile != null) {
                tLMethod_photos_uploadProfilePhoto.file = inputFile;
                tLMethod_photos_uploadProfilePhoto.flags |= 1;
            }
            if (inputFile2 != null) {
                tLMethod_photos_uploadProfilePhoto.video = inputFile2;
                int i = tLMethod_photos_uploadProfilePhoto.flags;
                tLMethod_photos_uploadProfilePhoto.video_start_ts = d;
                tLMethod_photos_uploadProfilePhoto.flags = i | 6;
            }
            if (videoSize != null) {
                tLMethod_photos_uploadProfilePhoto.video_emoji_markup = videoSize;
                tLMethod_photos_uploadProfilePhoto.flags |= 16;
            }
            this.g0 = getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new ze7(this, str, (byte) 27));
        }
        this.simpleActionBar.D().requestLayout();
    }

    public final void g0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.H0(LaunchActivity.L1, this.currentAccount, tL_attachMenuBot, null, true);
        uz6 e0 = uz6.e0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
        if (tL_attachMenuBots != null) {
            e0.getMessagesStorage().a.b(new kf7(e0, tL_attachMenuBots, e0.a, e0.e, (byte) 7));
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
        return this.c;
    }

    public final void h0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
        tLMethod_messages_toggleBotInAttachMenu.bot = pk7.u1(this.currentAccount).q1(tL_attachMenuBot.bot_id);
        tLMethod_messages_toggleBotInAttachMenu.enabled = true;
        tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new ze7(this, tL_attachMenuBot, (byte) 28), 66);
    }

    public final void i0(ykc ykcVar) {
        Object obj = ykcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
                LaunchActivity.H0(LaunchActivity.L1, this.currentAccount, tL_attachMenuBot, null, true);
            } else {
                qbd.a(getParentActivity(), new co9(this, tL_attachMenuBot, (byte) 10), null);
            }
        } else if (ykcVar.J(vma.class)) {
            int i = ykcVar.A;
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null) {
                launchActivity.P0(i);
            }
        } else if (ykcVar.J(kna.class)) {
            Object obj2 = ykcVar.H;
            if (obj2 instanceof x29) {
                x29 x29Var = (x29) obj2;
                tr5 parentLayout = getParentLayout();
                x29Var.b.run();
                bm.j3(parentLayout, x29Var.c);
            } else if (obj2 instanceof ck7) {
                xw7.f(this.currentAccount).k(xw7.e1, this.f.F, ((ck7) obj2).c);
            }
            Object obj3 = ykcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (ykcVar.d) {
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
                    k0(new vf6());
                    return;
                case 10:
                    k0(new LanguageSelectActivity());
                    return;
                case 11:
                    k0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    k0(new fbb());
                    return;
                case 13:
                    k0(new hub());
                    return;
                case 15:
                    k0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    e35.c1(false, yk0.a(znc.t0).b());
                    return;
                case 17:
                    showDialog(dk.R(this, this.resourceProvider));
                    return;
                case 18:
                    s11.u(getParentActivity(), wi6.M0(2131743717, null));
                    return;
                case 19:
                    s11.u(getParentActivity(), wi6.M0(2131746375, null));
                    return;
                case 20:
                    ProfileActivity.z3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.z3(getParentActivity(), true);
                    return;
                case 22:
                    zf4.a();
                    return;
                case 23:
                    if (pk7.u1(this.currentAccount).y2()) {
                        i5.b(this.currentAccount);
                        return;
                    } else {
                        s11.u(getParentActivity(), wi6.M0(2131743715, null));
                        return;
                    }
                case 25:
                    k0(new s4d());
                    return;
                case 29:
                    Runnable runnable = this.T;
                    if (runnable != null) {
                        runnable.run();
                    }
                    this.T = ho9.t0(this.currentAccount, true, new gr9(this, (byte) 8));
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
    public final y55 j() {
        return getBaseSimpleGlass().e();
    }

    public final boolean j0(ykc ykcVar, View view) {
        String str;
        Object obj = ykcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            by0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new oma(this, (byte) 2));
            return true;
        }
        if (ykcVar.J(kna.class)) {
            Object obj2 = ykcVar.H;
            if (obj2 instanceof x29) {
                str = ((x29) obj2).h;
            } else if (obj2 instanceof ck7) {
                str = ((ck7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                g16 K = g16.K(this, view);
                K.b(2131232218, wi6.M0(2131751718, null), new ay9(this, str, (byte) 29), false);
                K.Z(this.c.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void k0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (bm.S1() && (launchActivity = LaunchActivity.L1) != null && (actionBarLayout = launchActivity.r0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.b0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.j(false, false);
            }
            qr5 qr5Var = new qr5(eVar);
            qr5Var.c = true;
            qr5Var.g = true;
            actionBarLayout.Q(qr5Var);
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
        this.L.setText(moc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(mh8.g().f("+" + user.phone));
        }
        String p = moc.p(user);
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
            str2 = wi6.a0(null, null, 2131743687, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            zf4.g(e, true);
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
            ti5 ti5Var = this.r;
            if (z) {
                ti5Var.setVisibility(0);
                this.n.playTogether(ObjectAnimator.ofFloat(this.r, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(ti5Var, View.ALPHA, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new uma((byte) 0, this, z));
            this.n.start();
            return;
        }
        ti5 ti5Var2 = this.r;
        if (z) {
            ti5Var2.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        ti5Var2.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        dxa dxaVar = this.simpleActionBar;
        if (dxaVar.N) {
            if (z) {
                dxaVar.w(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        xcd xcdVar = this.S;
        if (xcdVar != null) {
            xcdVar.a();
            this.S = null;
        }
        xw7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        xcd xcdVar2 = new xcd(notificationCenter, this);
        xcdVar2.b(2);
        xcdVar2.b(xw7.E3);
        xcdVar2.b(xw7.h4);
        xcdVar2.b(xw7.j4);
        xcdVar2.b(xw7.u1);
        this.S = xcdVar2;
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
        xcd xcdVar = this.S;
        if (xcdVar != null) {
            xcdVar.a();
            this.S = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        u95.e(this.currentAccount).j(false);
        jmc jmcVar = this.c.g3;
        if (jmcVar != null) {
            jmcVar.O(false);
        }
    }

    public final void p0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bna.p0(boolean, boolean):void");
    }

    public final void q0() {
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
                tma tmaVar = this.F;
                float f3 = -bm.M(16.0f);
                hw7 hw7Var = tmaVar.n;
                if (hw7Var != null && hw7Var.c) {
                    f3 = hw7Var.e.centerY();
                }
                float a = t7f.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
                float max = Math.max(height, f3);
                this.a0 = height;
                this.b0 = paddingTop;
                this.c0 = f3;
                float M = bm.M(90.0f);
                float scaleX = this.E.getScaleX() * (bm.V1(bm.M(this.F.getHiddenAvatarSizeDp()), M, a) / M);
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
                    this.I.setAlpha(t7f.a(bm.B1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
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

    public final void r0() {
        this.L.setTextColor(getThemedColor(p0c.A6));
        this.M.setTextColor(getThemedColor(p0c.s6));
        this.d.V();
        int themedColor = getThemedColor(p0c.X5);
        if (this.P.getBackground() == null || themedColor != this.U) {
            this.U = themedColor;
            this.P.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.p1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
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
    public final void v() {
        this.c.E0(0);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        if (i == 0) {
            a0();
        }
    }

    @Override
    public final void F() {
    }

    @Override
    public final void T() {
    }

    public bna() {
        this(null);
    }

    @Override
    public final void o0(float f, int i) {
    }
}
