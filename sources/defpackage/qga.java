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
public final class qga extends e implements jr7, yq5, lm6, z94 {
    public g56 E;
    public jga F;
    public bc0 G;
    public ne0 H;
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
    public rda S;
    public int T;
    public boolean U;
    public ValueAnimator V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public final qm0 a;
    public float a0;
    public k91 b;
    public float b0;
    public tec c;
    public final ArrayList c0;
    public rqa d;
    public int d0;
    public rqa e;
    public int e0;
    public iga f;
    public int f0;
    public boolean g0;
    public zq5 h;
    public AnimatorSet n;
    public we5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public qga(Bundle bundle) {
        super(bundle);
        this.a = new qm0(0, this, q53.h, 350L, false);
        this.R = 0;
        this.Y = -1.0f;
        this.c0 = new ArrayList();
        this.f0 = -1;
        this.g0 = true;
    }

    public static k15 Y(qga qgaVar) {
        return qgaVar.glassEngine;
    }

    @Override
    public final h25 A() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void H(float f) {
        we5 we5Var = this.r;
        if (we5Var == null) {
            return;
        }
        we5Var.setProgress(f);
    }

    @Override
    public final void O(boolean z, boolean z2) {
        we5 we5Var = this.r;
        if (we5Var == null) {
            return;
        }
        we5Var.setProgress(0.0f);
    }

    @Override
    public final void U(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new mi1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 6));
    }

    public final void Z() {
        kqa kqaVar;
        boolean z;
        int i;
        int i2;
        if (this.O && (z = (kqaVar = this.simpleActionBar).N) != this.g0) {
            this.g0 = z;
            if (z) {
                i = 2131231246;
            } else {
                i = 2131232504;
            }
            kqaVar.setBackButtonImageAnimated(i);
            kqa kqaVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746219;
            }
            kqaVar2.setBackButtonContentDescription(ve6.M0(i2, null));
        }
    }

    public final void a0(ArrayList arrayList) {
        boolean z;
        CharSequence charSequence;
        int i;
        String str;
        int i2;
        String str2;
        int i3 = 0;
        if (this.d.x()) {
            arrayList.add(fdc.E(a.getCurrentActionBarHeight()));
            iga igaVar = this.f;
            ArrayList arrayList2 = igaVar.d;
            ArrayList arrayList3 = igaVar.w;
            if (igaVar.x) {
                ArrayList arrayList4 = igaVar.r;
                int size = arrayList4.size();
                int i4 = 0;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList4.get(i5);
                    i5++;
                    int i6 = zga.b;
                    fdc L = fdc.L(zga.class);
                    L.m = (CharSequence) igaVar.n.get(i4);
                    L.H = (ww8) obj;
                    arrayList.add(L);
                    i4++;
                }
                if (!igaVar.s.isEmpty()) {
                    arrayList.add(fdc.s(ve6.M0(2131745202, null)));
                    ArrayList arrayList5 = igaVar.s;
                    int size2 = arrayList5.size();
                    while (i3 < size2) {
                        Object obj2 = arrayList5.get(i3);
                        i3++;
                        int i7 = zga.b;
                        fdc L2 = fdc.L(zga.class);
                        L2.m = (CharSequence) igaVar.n.get(i4);
                        L2.H = (sf7) obj2;
                        arrayList.add(L2);
                        i4++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(fdc.s(ve6.M0(2131745189, null)));
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (obj3 instanceof ww8) {
                        ww8 ww8Var = (ww8) obj3;
                        String str3 = ww8Var.a;
                        int i9 = zga.b;
                        fdc L3 = fdc.L(zga.class);
                        L3.m = str3;
                        L3.H = ww8Var;
                        arrayList.add(L3);
                    } else if (obj3 instanceof sf7) {
                        sf7 sf7Var = (sf7) obj3;
                        String str4 = sf7Var.a;
                        int i10 = zga.b;
                        fdc L4 = fdc.L(zga.class);
                        L4.m = str4;
                        L4.H = sf7Var;
                        arrayList.add(L4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(fdc.s(ve6.M0(2131745202, null)));
                int size4 = arrayList2.size();
                while (i3 < size4) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    sf7 sf7Var2 = (sf7) obj4;
                    String str5 = sf7Var2.a;
                    int i11 = zga.b;
                    fdc L5 = fdc.L(zga.class);
                    L5.m = str5;
                    L5.H = sf7Var2;
                    arrayList.add(L5);
                }
                return;
            }
            return;
        }
        arrayList.add(fdc.n(this.x, 188));
        this.c0.clear();
        for (int i12 = 0; i12 < 4; i12++) {
            if (bgc.h(i12).o() && this.currentAccount != i12) {
                this.c0.add(Integer.valueOf(i12));
            }
        }
        Collections.sort(this.c0, new yp7((byte) 26));
        Set set = getMessagesController().v3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(oga.i(ve6.M0(2131749289, null), ve6.M0(2131749290, null), null, null, ve6.M0(2131749291, null), new gga(this, (byte) 0)));
            arrayList.add(fdc.D(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(oga.i(ve6.a0(null, null, 2131752113, nsb.l(new StringBuilder("+"), getUserConfig().f().phone, ob8.f())), gl.O2(ve6.M0(2131752112, null), -1, 0, new fga(this, (byte) 1), null), ve6.M0(2131752110, null), new gga(this, (byte) 1), wza.f2(ve6.M0(2131752108, null)), new gga(this, (byte) 2)));
            arrayList.add(fdc.D(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(oga.i(ve6.M0(2131742353, null), ve6.M0(2131742352, null), ve6.M0(2131742351, null), new gga(this, (byte) 3), ve6.M0(2131742350, null), new gga(this, (byte) 4)));
            arrayList.add(fdc.D(null));
        }
        if (this.c0.size() > 0) {
            pp1.o(2131745212, null, arrayList);
            for (int i13 = 0; i13 < this.c0.size(); i13++) {
                int intValue = ((Integer) this.c0.get(i13)).intValue();
                int i14 = kga.b;
                fdc L6 = fdc.L(kga.class);
                L6.d = i13;
                L6.A = intValue;
                arrayList.add(L6);
            }
            arrayList.add(fdc.D(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().l4.v0.f) {
            c D = c.D(this.currentAccount);
            if (ctb.I.o()) {
                i2 = 2131232739;
            } else {
                i2 = 2131232738;
            }
            String M0 = ve6.M0(2131742837, null);
            int i15 = vpb.W;
            String str6 = M0;
            if (ConnectionsManager.getInstance(bgc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = vpb.b(M0);
            }
            String str7 = str6;
            if (D.A() > 0) {
                str2 = c.s(D.A(), false);
            } else {
                str2 = null;
            }
            arrayList.add(mga.i(25, 0, 0, i2, str7, null, str2));
            arrayList.add(fdc.D(null));
        }
        arrayList.add(mga.i(1, -14899731, -15431455, 2131232715, ve6.M0(2131745214, null), ve6.M0(2131745213, null), null));
        arrayList.add(mga.i(2, -1007845, -1996271, 2131232721, ve6.M0(2131745210, null), ve6.M0(2131745209, null), null));
        arrayList.add(mga.i(3, -11154873, -14175180, 2131232735, ve6.M0(2131745191, null), ve6.M0(2131745190, null), null));
        arrayList.add(mga.i(5, -765355, -2148011, 2131232736, ve6.M0(2131745195, null), ve6.M0(2131745194, null), null));
        arrayList.add(mga.i(6, -11565578, -13276952, 2131232722, ve6.M0(2131745208, null), ve6.M0(2131745207, null), null));
        arrayList.add(mga.i(7, -14899731, -15497247, 2131232726, ve6.M0(2131745201, null), ve6.M0(2131745200, null), null));
        arrayList.add(mga.i(8, -13451058, -14836538, 2131232723, ve6.M0(2131745205, null), ve6.M0(2131745204, null), null));
        arrayList.add(mga.i(9, -881871, -1940716, 2131232733, ve6.M0(2131745193, null), ve6.M0(2131745192, null), null));
        arrayList.add(mga.i(10, -3903756, -6335009, 2131232731, ve6.M0(2131745198, null), ve6.j0(), null));
        arrayList.add(fdc.D(null));
        if (!z && getMessagesController().l4.v0.f) {
            c D2 = c.D(this.currentAccount);
            if (ctb.I.o()) {
                i = 2131232739;
            } else {
                i = 2131232738;
            }
            String M02 = ve6.M0(2131742837, null);
            int i16 = vpb.W;
            String str8 = M02;
            if (ConnectionsManager.getInstance(bgc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str8 = vpb.b(M02);
            }
            String str9 = str8;
            if (D2.A() > 0) {
                str = c.s(D2.A(), false);
            } else {
                str = null;
            }
            arrayList.add(mga.i(25, 0, 0, i, str9, null, str));
            arrayList.add(fdc.D(null));
        }
        if (!getMessagesController().M3()) {
            arrayList.add(mga.i(11, -4826625, -10388225, 2131232734, ve6.M0(2131743876, null), null, null));
        }
        if (getMessagesController().i5()) {
            i2b v = i2b.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = ve6.M0(2131743860, null);
            if (v.e && j > 0) {
                charSequence = l4b.G0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(mga.i(12, -1071598, -1608430, 2131232737, M03, null, charSequence));
        }
        i2b v2 = i2b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(mga.i(13, -14965523, -15431455, 2131231130, ve6.M0(2131749278, null), null, l4b.G0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().M3()) {
            arrayList.add(mga.i(15, -765355, -2148011, 2131232718, ve6.M0(2131743897, null), null, null));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(mga.i(16, -816335, -1940716, 2131232727, ve6.M0(2131745359, null), null, null));
        }
        if (((fdc) m00.g(1, arrayList)).a != 7) {
            arrayList.add(fdc.D(null));
        }
        arrayList.add(fdc.v(ve6.M0(2131745199, null)));
        arrayList.add(mga.i(17, -1007845, -1996271, 2131232717, ve6.M0(2131753971, null), null, null));
        arrayList.add(mga.i(18, -14965523, -15431455, 2131232724, ve6.M0(2131743887, null), null, null));
        arrayList.add(mga.i(23, -3903756, -6335009, 2131232725, ve6.M0(2131743884, null), null, null));
        arrayList.add(mga.i(19, -11154873, -14175180, 2131232732, ve6.M0(2131746504, null), null, null));
        tm0 tm0Var = knd.a;
        tm0Var.a();
        if (tm0Var.e) {
            arrayList.add(fdc.D(null));
            arrayList.add(fdc.v(ve6.M0(2131745203, null)));
            arrayList.add(mga.i(24, -765355, -2148011, 0, ve6.M0(2131745704, null), null, null));
            arrayList.add(mga.i(26, -11154873, -14175180, 0, ve6.M0(2131753904, null), null, null));
            arrayList.add(mga.i(27, -12743701, -13996071, 0, ve6.M0(2131749076, null), null, null));
        }
        if (r11.a) {
            arrayList.add(fdc.D(null));
            arrayList.add(fdc.v(ve6.M0(2131745206, null)));
            arrayList.add(mga.i(20, -11154873, -14175180, 0, ve6.M0(2131751570, null), null, null));
            arrayList.add(mga.i(21, -11154873, -14175180, 0, ve6.M0(2131751571, null), null, null));
            arrayList.add(mga.i(22, -765355, -2148011, 0, ve6.M0(2131751607, null), null, null));
        }
        arrayList.add(fdc.m(this.N));
    }

    public final void b0() {
        fg7.s1(this.currentAccount).j0(null);
    }

    public final void c0() {
        boolean z;
        TLRPC.User X1 = fg7.s1(this.currentAccount).X1(Long.valueOf(bgc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = bgc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        zq5 zq5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        zq5Var.n(z, new fga(this, (byte) 0), new h5((byte) 6), 0);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new k91((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.g0 = true;
        this.simpleActionBar.setTitle(ve6.M0(2131745215, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new ls8(this, (byte) 14));
        this.simpleActionBar.setBackground(null);
        qqa F = this.simpleActionBar.F();
        rqa a = F.a(0, 2131232505);
        a.N();
        a.E0 = new b20(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(ve6.M0(2131745556, null));
        rqa a2 = F.a(1, 2131231250);
        this.e = a2;
        a2.setContentDescription(ve6.M0(2131754834, null));
        this.e.e(2, 2131232203, ve6.M0(2131748489, null));
        iga igaVar = new iga(this, this, context);
        this.f = igaVar;
        igaVar.G();
        tec tecVar = new tec(this, new bn8(this, (byte) 22), new hga(this), new hga(this));
        this.c = tecVar;
        tecVar.setCaptureSectionsDecoratorAllowed(true);
        tec tecVar2 = this.c;
        tecVar2.g3.r = false;
        tecVar2.x1();
        this.c.setSectionsDrawBackground(true);
        pg0.i(this.c, 0, 0, gl.M(12.0f), this.e0);
        this.c.setClipToPadding(false);
        this.c.j(new vt7(this, (byte) 22));
        this.b.addView(this.c, uxe.e(-1, -1, 119));
        View view = new View(context);
        this.Q = view;
        view.setBackground(getBaseSimpleGlass().b(this.Q));
        this.b.addView(this.Q, uxe.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, uxe.e(-1, -2, 55));
        zq5 zq5Var = new zq5(0, true, true);
        this.h = zq5Var;
        zq5Var.I = true;
        zq5Var.a = this;
        zq5Var.b = this;
        this.x = new FrameLayout(context);
        g56 g56Var = new g56((byte) 23, context, this);
        this.E = g56Var;
        this.x.addView(g56Var, uxe.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.E.setOnClickListener(new gga(this, (byte) 5));
        f4f.a(this.E);
        this.x.addOnLayoutChangeListener(new dl1(this, (byte) 8));
        this.F = new cz8(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        frameLayout.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.F.addView(this.y, uxe.e(90, 90, 51));
        k91 k91Var = this.b;
        k91Var.addView(this.F, k91Var.indexOfChild(this.c) + 1, uxe.c(-1.0f, -1));
        this.G = new bc0((ysb) null);
        ne0 ne0Var = new ne0(context);
        this.H = ne0Var;
        ne0Var.setRoundRadius(gl.M(90.0f));
        this.y.addView(this.H, uxe.c(-1.0f, -1));
        we5 we5Var = new we5(this, context);
        this.r = we5Var;
        we5Var.setSize(gl.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, uxe.c(-1.0f, -1));
        m0(false, false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        int M = gl.M(32.0f);
        int i = ctb.a7;
        ShapeDrawable K = ctb.K(M, getThemedColor(i));
        wtb M2 = aub.M(i);
        ysb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(K);
        aub.j(frameLayout2, K, M2, null, resourceProvider);
        this.I.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.J = frameLayout3;
        int M3 = gl.M(30.0f);
        int i2 = ctb.Fi;
        ShapeDrawable K2 = ctb.K(M3, getThemedColor(i2));
        wtb M4 = aub.M(i2);
        ysb resourceProvider2 = getResourceProvider();
        frameLayout3.setBackground(K2);
        aub.j(frameLayout3, K2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.K.setImageResource(2131231151);
        this.J.addView(this.K, uxe.e(22, 22, 17));
        this.I.addView(this.J, uxe.c(30.0f, 30));
        this.I.setPivotX(0.0f);
        this.I.setPivotY(0.0f);
        k91 k91Var2 = this.b;
        k91Var2.addView(this.I, k91Var2.indexOfChild(this.F) + 1, uxe.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 22.0f);
        this.L.setTypeface(gl.o());
        this.L.setGravity(17);
        this.L.setSingleLine();
        TextView textView2 = this.L;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView l = yo8.l(this.x, this.L, uxe.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        this.M.setGravity(17);
        this.M.setSingleLine();
        this.M.setEllipsize(truncateAt);
        TextView l2 = yo8.l(this.x, this.M, uxe.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.N = l2;
        l2.setTextSize(1, 14.0f);
        aub.X(this.N, ctb.B6, getResourceProvider());
        this.N.setPadding(gl.M(21.0f), gl.M(10.0f), gl.M(21.0f), gl.M(10.0f));
        this.N.setGravity(17);
        TextView textView3 = this.N;
        int i3 = ctb.i6;
        aub.R(textView3, ctb.f0(getThemedColor(i3), 2, -1), null, aub.M(i3), getResourceProvider());
        this.N.setOnClickListener(new gga(this, (byte) 6));
        this.P = new View(context);
        n0(true, false);
        this.c.g3.O(false);
        l0(getUserConfig().f());
        p0();
        Z();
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
        n0(true, false);
        k91 k91Var3 = this.b;
        hga hgaVar = new hga(this);
        WeakHashMap weakHashMap = lmc.a;
        dmc.i(k91Var3, hgaVar);
        k91 k91Var4 = this.b;
        this.fragmentView = k91Var4;
        return k91Var4;
    }

    @Override
    public final boolean d() {
        return true;
    }

    public final void d0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        TLRPC.VideoSize y;
        this.f0 = -1;
        if (tL_error == null) {
            TLRPC.User X1 = getMessagesController().X1(Long.valueOf(getUserConfig().e()));
            if (X1 == null) {
                X1 = getUserConfig().f();
                if (X1 == null) {
                    return;
                }
                getMessagesController().i4(X1, false, false);
            } else {
                getUserConfig().v(X1);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize x = vd4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = vd4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = vd4.y(1000, tL_photos_photo.photo.video_sizes);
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
                vd4.H(this.currentAccount);
                File L = vd4.L(x, null, true, true);
                vd4.H(this.currentAccount);
                vd4.L(this.s, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String k = mm9.k(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                iq5.z().O(k, mm9.k(sb2, x.location.local_id, "@90_90"), jq5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                vd4.H(this.currentAccount);
                new File(str).renameTo(vd4.L(y, "mp4", true, true));
            } else if (x2 != null && this.w != null) {
                vd4.H(this.currentAccount);
                File L2 = vd4.L(x2, null, true, true);
                vd4.H(this.currentAccount);
                vd4.L(this.w, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().n1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().l2(Y1, false);
            }
            l0(X1);
        }
        this.s = null;
        this.w = null;
        m0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(fg7.s5));
        getNotificationCenter().k(nr7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        tec tecVar;
        if (i == nr7.z3) {
            l0(getUserConfig().f());
            tec tecVar2 = this.c;
            if (tecVar2 != null) {
                tecVar2.g3.O(true);
            }
        } else if (i == 2) {
            l0(getUserConfig().f());
        } else if (i == nr7.s1 && (tecVar = this.c) != null) {
            tecVar.g3.O(true);
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.H.n(jq5.e(fileLocation), "90_90", this.G, null);
            m0(true, false);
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
            this.f0 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new bp7(this, str, (byte) 26));
        }
        this.simpleActionBar.F().requestLayout();
    }

    public final void f0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
        ov6 d0 = ov6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new bb7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void g0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = fg7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new bp7(this, tL_attachMenuBot, (byte) 25), 66);
    }

    @Override
    public final rh8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final tb9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0(fdc fdcVar) {
        Object obj = fdcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
                LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
            } else {
                w2d.a(getParentActivity(), new yv9(this, tL_attachMenuBot, (byte) 5), null);
            }
        } else if (fdcVar.I(kga.class)) {
            int i = fdcVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        } else if (fdcVar.I(zga.class)) {
            Object obj2 = fdcVar.H;
            if (obj2 instanceof ww8) {
                ww8 ww8Var = (ww8) obj2;
                xn5 parentLayout = getParentLayout();
                ww8Var.b.run();
                gl.g3(parentLayout, ww8Var.c);
            } else if (obj2 instanceof sf7) {
                nr7.f(this.currentAccount).k(nr7.c1, this.f.F, ((sf7) obj2).c);
            }
            Object obj3 = fdcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (fdcVar.d) {
                case 1:
                    j0(new UserInfoActivity());
                    return;
                case 2:
                    j0(new ThemeActivity(0));
                    return;
                case 3:
                    j0(new PrivacySettingsActivity());
                    return;
                case 4:
                case 14:
                default:
                    return;
                case 5:
                    j0(new NotificationsSettingsActivity());
                    return;
                case 6:
                    j0(new DataSettingsActivity());
                    return;
                case 7:
                    j0(new FiltersSetupActivity());
                    return;
                case 8:
                    j0(new SessionsActivity(0));
                    return;
                case 9:
                    j0(new ub6());
                    return;
                case 10:
                    j0(new LanguageSelectActivity());
                    return;
                case 11:
                    j0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    j0(new l4b());
                    return;
                case 13:
                    j0(new vmb());
                    return;
                case 15:
                    j0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    qz4.a1(false, ak0.a(bgc.t0).b());
                    return;
                case 17:
                    showDialog(ij.R(this, this.resourceProvider));
                    return;
                case 18:
                    y01.u(getParentActivity(), ve6.M0(2131743885, null));
                    return;
                case 19:
                    y01.u(getParentActivity(), ve6.M0(2131746502, null));
                    return;
                case 20:
                    ProfileActivity.l3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.l3(getParentActivity(), true);
                    return;
                case 22:
                    ae4.a();
                    return;
                case 23:
                    if (fg7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    } else {
                        y01.u(getParentActivity(), ve6.M0(2131743883, null));
                        return;
                    }
                case 24:
                    presentFragment(new du9(null, (byte) 0));
                    return;
                case 25:
                    j0(new cwc());
                    return;
                case 26:
                    presentFragment(new du9(null, (byte) 1));
                    return;
                case 27:
                    ?? qecVar = new qec();
                    qecVar.e = true;
                    presentFragment((e) qecVar);
                    return;
            }
        }
    }

    public final boolean i0(fdc fdcVar, View view) {
        String str;
        Object obj = fdcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            ix0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new fga(this, (byte) 2));
            return true;
        }
        if (fdcVar.I(zga.class)) {
            Object obj2 = fdcVar.H;
            if (obj2 instanceof ww8) {
                str = ((ww8) obj2).h;
            } else if (obj2 instanceof sf7) {
                str = ((sf7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                ix5 K = ix5.K(this, view);
                K.b(2131232212, ve6.M0(2131751719, null), new bca(this, str, (byte) 4), false);
                K.Z(this.c.Z0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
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
    public final h25 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (gl.P1() && (launchActivity = LaunchActivity.H1) != null && (actionBarLayout = launchActivity.r0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.j(false, false);
            }
            un5 un5Var = new un5(eVar);
            un5Var.c = true;
            un5Var.g = true;
            actionBarLayout.R(un5Var);
            return;
        }
        presentFragment(eVar);
    }

    public final void k0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.Q;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void l0(TLRPC.User user) {
        String str;
        if (this.H == null || this.f0 != -1) {
            return;
        }
        this.G.q(user);
        this.H.g(user, this.G);
        this.L.setText(ogc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(ob8.f().e("+" + user.phone));
        }
        String p = ogc.p(user);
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
            str2 = ve6.a0(null, null, 2131743855, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            ae4.g(e, true);
        }
        textView.setText(str2);
    }

    public final void m0(boolean z, boolean z2) {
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
            we5 we5Var = this.r;
            if (z) {
                we5Var.setVisibility(0);
                this.n.playTogether(ObjectAnimator.ofFloat(this.r, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(we5Var, View.ALPHA, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new c6a((byte) 1, this, z));
            this.n.start();
            return;
        }
        we5 we5Var2 = this.r;
        if (z) {
            we5Var2.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        we5Var2.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void n0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qga.n0(boolean, boolean):void");
    }

    public final void o0() {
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
                jga jgaVar = this.F;
                float f3 = -gl.M(16.0f);
                yq7 yq7Var = jgaVar.n;
                if (yq7Var != null && yq7Var.c) {
                    f3 = yq7Var.e.centerY();
                }
                float a = aze.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
                float max = Math.max(height, f3);
                this.Z = height;
                this.a0 = paddingTop;
                this.b0 = f3;
                float M = gl.M(90.0f);
                float scaleX = this.E.getScaleX() * (gl.S1(gl.M(this.F.getHiddenAvatarSizeDp()), M, a) / M);
                float f4 = (M * scaleX) / 2.0f;
                float width = (this.F.getWidth() / 2.0f) - f4;
                if (max != this.W || scaleX != this.X || a != this.Y || f != this.F.getAlpha() || width != this.y.getTranslationX()) {
                    this.W = max;
                    this.X = scaleX;
                    this.Y = a;
                    this.F.setAlpha(f);
                    this.y.setScaleX(scaleX);
                    this.y.setScaleY(scaleX);
                    this.y.setTranslationX(width);
                    float f5 = max - f4;
                    this.y.setTranslationY(f5);
                    this.I.setAlpha(aze.a(gl.y1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
                    this.I.setScaleX(scaleX);
                    this.I.setScaleY(scaleX);
                    this.I.setTranslationX((gl.M(60.0f) * scaleX) + width);
                    this.I.setTranslationY((gl.M(60.0f) * scaleX) + f5);
                    this.F.setHideProgress(1.0f - a);
                }
            } else if (this.Y != 0.0f) {
                this.Y = 0.0f;
                this.F.setHideProgress(1.0f);
                this.I.setAlpha(0.0f);
            }
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        kqa kqaVar = this.simpleActionBar;
        if (kqaVar.N) {
            if (z) {
                kqaVar.x(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        rda rdaVar = this.S;
        if (rdaVar != null) {
            rdaVar.a();
            this.S = null;
        }
        nr7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        rda rdaVar2 = new rda(notificationCenter, this);
        rdaVar2.b(2);
        rdaVar2.b(nr7.z3);
        rdaVar2.b(nr7.s1);
        this.S = rdaVar2;
        Bundle bundle = this.arguments;
        int i = 0;
        if (bundle != null) {
            this.O = bundle.getBoolean("hasMainTabs", false);
        }
        if (this.O) {
            i = gl.M(72.0f);
        }
        this.e0 = i;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        rda rdaVar = this.S;
        if (rdaVar != null) {
            rdaVar.a();
            this.S = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        oec oecVar = this.c.g3;
        if (oecVar != null) {
            oecVar.O(false);
        }
    }

    public final void p0() {
        this.L.setTextColor(getThemedColor(ctb.G6));
        this.M.setTextColor(getThemedColor(ctb.y6));
        this.d.V();
        int themedColor = getThemedColor(ctb.d6);
        if (this.P.getBackground() == null || themedColor != this.T) {
            this.T = themedColor;
            this.P.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ctb.p1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override
    public final void u() {
        this.c.C0(0);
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
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        if (i == 0) {
            Z();
        }
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void T() {
    }

    public qga() {
        this(null);
    }

    @Override
    public final void D(float f, int i) {
    }
}
