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
public final class ata extends e implements r18, ez5, hv6, df4 {
    public la6 H;
    public ssa I;
    public ld0 J;
    public xf0 K;
    public FrameLayout L;
    public FrameLayout M;
    public ImageView N;
    public TextView O;
    public TextView P;
    public TextView Q;
    public boolean R;
    public View S;
    public View T;
    public int U;
    public zpa V;
    public Runnable W;
    public int X;
    public boolean Y;
    public ValueAnimator Z;
    public final fo0 a;
    public float a0;
    public bb1 b;
    public float b0;
    public qsc c;
    public float c0;
    public g3b d;
    public float d0;
    public g3b e;
    public float e0;
    public rsa f;
    public float f0;
    public final ArrayList g0;
    public fz5 h;
    public int h0;
    public int i0;
    public int j0;
    public boolean k0;
    public AnimatorSet n;
    public bn5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public ata(Bundle bundle) {
        super(bundle);
        this.a = new fo0(0, this, i83.h, 350L, false);
        this.U = 0;
        this.c0 = -1.0f;
        this.g0 = new ArrayList();
        this.j0 = -1;
        this.k0 = true;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final ca5 E() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void L(int i, float f, float f2, ef4 ef4Var) {
        if (i == 0) {
            h0();
        }
    }

    @Override
    public final void M(float f) {
        bn5 bn5Var = this.r;
        if (bn5Var == null) {
            return;
        }
        bn5Var.setProgress(f);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        bn5 bn5Var = this.r;
        if (bn5Var == null) {
            return;
        }
        bn5Var.setProgress(0.0f);
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cm.f3(new hk1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new bb1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231248);
        this.k0 = true;
        this.simpleActionBar.setTitle(on6.M0(2131745093, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new h39(this, (byte) 15));
        this.simpleActionBar.setBackground(null);
        f3b C = this.simpleActionBar.C();
        g3b a = C.a(0, 2131232516);
        a.N();
        a.H0 = new i30(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(on6.M0(2131745440, null));
        g3b a2 = C.a(1, 2131231252);
        this.e = a2;
        a2.setContentDescription(on6.M0(2131754834, null));
        this.e.e(2, 2131232209, on6.M0(2131748425, null));
        rsa rsaVar = new rsa(this, this, context);
        this.f = rsaVar;
        rsaVar.H();
        qsc qscVar = new qsc(this, new zx8(this, (byte) 23), new qsa(this), new qsa(this));
        this.c = qscVar;
        qscVar.setCaptureSectionsDecoratorAllowed(true);
        qsc qscVar2 = this.c;
        qscVar2.k3.r = false;
        qscVar2.y1();
        this.c.setSectionsDrawBackground(true);
        zh0.i(this.c, 0, 0, cm.M(12.0f), this.i0);
        this.c.setClipToPadding(false);
        this.c.l(new xu7(this, (byte) 24));
        this.b.addView(this.c, zdf.e(-1, -1, 119));
        View view = new View(context);
        this.T = view;
        view.setBackground(getBaseSimpleGlass().b(this.T));
        this.b.addView(this.T, zdf.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, zdf.e(-1, -2, 55));
        fz5 fz5Var = new fz5(0, true, true);
        this.h = fz5Var;
        fz5Var.L = true;
        fz5Var.a = this;
        fz5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        la6 la6Var = new la6((byte) 24, context, this);
        this.H = la6Var;
        this.x.addView(la6Var, zdf.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.H.setOnClickListener(new psa(this, (byte) 5));
        nkf.a(this.H);
        this.x.addOnLayoutChangeListener(new xm1(this, (byte) 10));
        this.I = new ka9(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.I.addView(this.y, zdf.e(90, 90, 51));
        bb1 bb1Var = this.b;
        bb1Var.addView(this.I, bb1Var.indexOfChild(this.c) + 1, zdf.c(-1.0f, -1));
        this.J = new ld0((f6c) null);
        xf0 xf0Var = new xf0(context);
        this.K = xf0Var;
        xf0Var.setRoundRadius(cm.M(90.0f));
        this.y.addView(this.K, zdf.c(-1.0f, -1));
        bn5 bn5Var = new bn5(this, context);
        this.r = bn5Var;
        bn5Var.setSize(cm.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, zdf.c(-1.0f, -1));
        u0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.L = frameLayout3;
        int M = cm.M(32.0f);
        int i = j6c.U6;
        ShapeDrawable H = j6c.H(M, getThemedColor(i));
        i7c M2 = m7c.M(i);
        f6c resourceProvider = getResourceProvider();
        frameLayout3.setBackground(H);
        m7c.j(frameLayout3, H, M2, null, resourceProvider);
        this.L.setPadding(cm.M(2.0f), cm.M(2.0f), cm.M(2.0f), cm.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        int M3 = cm.M(30.0f);
        int i2 = j6c.xi;
        ShapeDrawable H2 = j6c.H(M3, getThemedColor(i2));
        i7c M4 = m7c.M(i2);
        f6c resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(H2);
        m7c.j(frameLayout4, H2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.N.setImageResource(2131231151);
        this.M.addView(this.N, zdf.e(22, 22, 17));
        this.L.addView(this.M, zdf.c(30.0f, 30));
        this.L.setPivotX(0.0f);
        this.L.setPivotY(0.0f);
        bb1 bb1Var2 = this.b;
        bb1Var2.addView(this.L, bb1Var2.indexOfChild(this.I) + 1, zdf.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setTextSize(1, 22.0f);
        this.O.setTypeface(cm.o());
        this.O.setGravity(17);
        this.O.setSingleLine();
        TextView textView2 = this.O;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView l = wz8.l(this.x, this.O, zdf.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.P = l;
        l.setTextSize(1, 13.0f);
        this.P.setGravity(17);
        this.P.setSingleLine();
        this.P.setEllipsize(truncateAt);
        TextView l2 = wz8.l(this.x, this.P, zdf.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.Q = l2;
        l2.setTextSize(1, 14.0f);
        m7c.X(this.Q, j6c.v6, getResourceProvider());
        this.Q.setPadding(cm.M(21.0f), cm.M(10.0f), cm.M(21.0f), cm.M(10.0f));
        this.Q.setGravity(17);
        TextView textView3 = this.Q;
        int i3 = j6c.c6;
        m7c.R(textView3, j6c.c0(getThemedColor(i3), 2, -1), null, m7c.M(i3), getResourceProvider());
        this.Q.setOnClickListener(new psa(this, (byte) 6));
        this.S = new View(context);
        v0(true, false);
        this.c.k3.O(false);
        t0(getUserConfig().f());
        x0();
        h0();
        this.simpleActionBar.setBackground(null);
        int i4 = this.mSystemInsets.b;
        if (this.T != null) {
            int currentActionBarHeight = a.getCurrentActionBarHeight() + i4;
            ViewGroup.LayoutParams layoutParams = this.T.getLayoutParams();
            if (layoutParams.height != currentActionBarHeight) {
                layoutParams.height = currentActionBarHeight;
                this.T.setLayoutParams(layoutParams);
            }
        }
        v0(true, false);
        bb1 bb1Var3 = this.b;
        qsa qsaVar = new qsa(this);
        WeakHashMap weakHashMap = c2d.a;
        u1d.i(bb1Var3, qsaVar);
        bb1 bb1Var4 = this.b;
        this.fragmentView = bb1Var4;
        return bb1Var4;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        qsc qscVar;
        if (i == v18.B3) {
            t0(getUserConfig().f());
            qsc qscVar2 = this.c;
            if (qscVar2 != null) {
                qscVar2.k3.O(true);
            }
        } else if (i == 2) {
            t0(getUserConfig().f());
        } else if (i == v18.u1 && (qscVar = this.c) != null) {
            qscVar.k3.O(true);
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean f() {
        return true;
    }

    @Override
    public final qs8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final bn9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0() {
        z2b z2bVar;
        boolean z;
        int i;
        int i2;
        if (this.R && (z = (z2bVar = this.simpleActionBar).Q) != this.k0) {
            this.k0 = z;
            if (z) {
                i = 2131231248;
            } else {
                i = 2131232515;
            }
            z2bVar.setBackButtonImageAnimated(i);
            z2b z2bVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746106;
            }
            z2bVar2.setBackButtonContentDescription(on6.M0(i2, null));
        }
    }

    public final void i0(ArrayList arrayList) {
        boolean z;
        CharSequence charSequence;
        int i;
        String str;
        int i2;
        String str2;
        int i3 = 0;
        if (this.d.x()) {
            arrayList.add(zqc.F(a.getCurrentActionBarHeight()));
            rsa rsaVar = this.f;
            ArrayList arrayList2 = rsaVar.d;
            ArrayList arrayList3 = rsaVar.w;
            if (rsaVar.x) {
                ArrayList arrayList4 = rsaVar.r;
                int size = arrayList4.size();
                int i4 = 0;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList4.get(i5);
                    i5++;
                    int i6 = jta.b;
                    zqc M = zqc.M(jta.class);
                    M.m = (CharSequence) rsaVar.n.get(i4);
                    M.H = (d89) obj;
                    arrayList.add(M);
                    i4++;
                }
                if (!rsaVar.s.isEmpty()) {
                    arrayList.add(zqc.s(on6.M0(2131745080, null)));
                    ArrayList arrayList5 = rsaVar.s;
                    int size2 = arrayList5.size();
                    while (i3 < size2) {
                        Object obj2 = arrayList5.get(i3);
                        i3++;
                        int i7 = jta.b;
                        zqc M2 = zqc.M(jta.class);
                        M2.m = (CharSequence) rsaVar.n.get(i4);
                        M2.H = (ro7) obj2;
                        arrayList.add(M2);
                        i4++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(zqc.s(on6.M0(2131745067, null)));
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (obj3 instanceof d89) {
                        d89 d89Var = (d89) obj3;
                        String str3 = d89Var.a;
                        int i9 = jta.b;
                        zqc M3 = zqc.M(jta.class);
                        M3.m = str3;
                        M3.H = d89Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof ro7) {
                        ro7 ro7Var = (ro7) obj3;
                        String str4 = ro7Var.a;
                        int i10 = jta.b;
                        zqc M4 = zqc.M(jta.class);
                        M4.m = str4;
                        M4.H = ro7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(zqc.s(on6.M0(2131745080, null)));
                int size4 = arrayList2.size();
                while (i3 < size4) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    ro7 ro7Var2 = (ro7) obj4;
                    String str5 = ro7Var2.a;
                    int i11 = jta.b;
                    zqc M5 = zqc.M(jta.class);
                    M5.m = str5;
                    M5.H = ro7Var2;
                    arrayList.add(M5);
                }
                return;
            }
            return;
        }
        arrayList.add(zqc.n(this.x, 188));
        this.g0.clear();
        for (int i12 = 0; i12 < 4; i12++) {
            if (ztc.h(i12).o() && this.currentAccount != i12) {
                this.g0.add(Integer.valueOf(i12));
            }
        }
        Collections.sort(this.g0, new lfa((byte) 2));
        Set set = getMessagesController().A3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(ysa.i(on6.M0(2131749228, null), on6.M0(2131749229, null), null, null, on6.M0(2131749230, null), new psa(this, (byte) 0)));
            arrayList.add(zqc.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(ysa.i(on6.a0(null, null, 2131752115, cyb.i(new StringBuilder("+"), getUserConfig().f().phone, om8.g())), cm.Q2(on6.M0(2131752114, null), -1, 0, new osa(this, (byte) 1), null), on6.M0(2131752112, null), new psa(this, (byte) 1), pcb.h2(on6.M0(2131752110, null)), new psa(this, (byte) 2)));
            arrayList.add(zqc.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(ysa.i(on6.M0(2131742222, null), on6.M0(2131742221, null), on6.M0(2131742220, null), new psa(this, (byte) 3), on6.M0(2131742219, null), new psa(this, (byte) 4)));
            arrayList.add(zqc.E(null));
        }
        if (this.g0.size() > 0) {
            arrayList.add(zqc.v(on6.M0(2131745090, null)));
            for (int i13 = 0; i13 < this.g0.size(); i13++) {
                int intValue = ((Integer) this.g0.get(i13)).intValue();
                int i14 = usa.b;
                zqc M6 = zqc.M(usa.class);
                M6.d = i13;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(zqc.E(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().q4.x0.f) {
            c D = c.D(this.currentAccount);
            if (j6c.I.o()) {
                i2 = 2131232751;
            } else {
                i2 = 2131232750;
            }
            String M0 = on6.M0(2131742711, null);
            int i15 = b3c.d0;
            String str6 = M0;
            if (ConnectionsManager.getInstance(ztc.w0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = b3c.b(M0);
            }
            String str7 = str6;
            if (D.A() > 0) {
                str2 = c.s(D.A(), false);
            } else {
                str2 = null;
            }
            arrayList.add(wsa.i(25, 0, 0, i2, str7, null, str2));
            arrayList.add(zqc.E(null));
        }
        arrayList.add(wsa.i(1, -14899731, -15431455, 2131232726, on6.M0(2131745092, null), on6.M0(2131745091, null), null));
        arrayList.add(wsa.i(2, -1007845, -1996271, 2131232732, on6.M0(2131745088, null), on6.M0(2131745087, null), null));
        arrayList.add(wsa.i(3, -11154873, -14175180, 2131232747, on6.M0(2131745069, null), on6.M0(2131745068, null), null));
        arrayList.add(wsa.i(5, -765355, -2148011, 2131232748, on6.M0(2131745073, null), on6.M0(2131745072, null), null));
        arrayList.add(wsa.i(6, -11565578, -13276952, 2131232733, on6.M0(2131745086, null), on6.M0(2131745085, null), null));
        arrayList.add(wsa.i(7, -14899731, -15497247, 2131232738, on6.M0(2131745079, null), on6.M0(2131745078, null), null));
        arrayList.add(wsa.i(8, -13451058, -14836538, 2131232734, on6.M0(2131745083, null), on6.M0(2131745082, null), null));
        arrayList.add(wsa.i(9, -881871, -1940716, 2131232745, on6.M0(2131745071, null), on6.M0(2131745070, null), null));
        arrayList.add(wsa.i(10, -3903756, -6335009, 2131232743, on6.M0(2131745076, null), on6.j0(), null));
        arrayList.add(zqc.E(null));
        if (!z && getMessagesController().q4.x0.f) {
            c D2 = c.D(this.currentAccount);
            if (j6c.I.o()) {
                i = 2131232751;
            } else {
                i = 2131232750;
            }
            String M02 = on6.M0(2131742711, null);
            int i16 = b3c.d0;
            String str8 = M02;
            if (ConnectionsManager.getInstance(ztc.w0).getCurrentTime() - 1790679020 <= 2419200) {
                str8 = b3c.b(M02);
            }
            String str9 = str8;
            if (D2.A() > 0) {
                str = c.s(D2.A(), false);
            } else {
                str = null;
            }
            arrayList.add(wsa.i(25, 0, 0, i, str9, null, str));
            arrayList.add(zqc.E(null));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(wsa.i(11, -4826625, -10388225, 2131232746, on6.M0(2131743751, null), null, null));
        }
        if (getMessagesController().j5()) {
            afb v = afb.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = on6.M0(2131743735, null);
            if (v.e && j > 0) {
                charSequence = fhb.P0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(wsa.i(12, -1071598, -1608430, 2131232749, M03, null, charSequence));
        }
        afb v2 = afb.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(wsa.i(13, -14965523, -15431455, 2131231130, on6.M0(2131749217, null), null, fhb.P0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(wsa.i(15, -765355, -2148011, 2131232735, on6.M0(2131743772, null), null, null));
        }
        if (!getMessagesController().O3()) {
            boolean z2 = g31.a;
            arrayList.add(wsa.i(16, -816335, -1940716, 2131232739, on6.M0(2131745237, null), null, null));
        }
        if (((zqc) y40.g(1, arrayList)).a != 7) {
            arrayList.add(zqc.E(null));
        }
        arrayList.add(zqc.v(on6.M0(2131745077, null)));
        arrayList.add(wsa.i(17, -1007845, -1996271, 2131232728, on6.M0(2131753971, null), null, null));
        arrayList.add(wsa.i(18, -14965523, -15431455, 2131232736, on6.M0(2131743762, null), null, null));
        arrayList.add(wsa.i(23, -3903756, -6335009, 2131232737, on6.M0(2131743759, null), null, null));
        arrayList.add(wsa.i(19, -11154873, -14175180, 2131232744, on6.M0(2131746391, null), null, null));
        if (g31.a) {
            arrayList.add(zqc.E(null));
            arrayList.add(zqc.v(on6.M0(2131745084, null)));
            arrayList.add(wsa.i(20, -11154873, -14175180, 0, on6.M0(2131751572, null), null, null));
            arrayList.add(wsa.i(21, -11154873, -14175180, 0, on6.M0(2131751573, null), null, null));
            arrayList.add(wsa.i(22, -765355, -2148011, 0, on6.M0(2131751609, null), null, null));
        }
        arrayList.add(zqc.m(this.Q));
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean isSwipeBackEnabled(MotionEvent motionEvent) {
        return !this.a.f;
    }

    public final void j0() {
        ep7.s1(this.currentAccount).j0(null);
    }

    @Override
    public final ca5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        boolean z;
        TLRPC.User X1 = ep7.s1(this.currentAccount).X1(Long.valueOf(ztc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = ztc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        fz5 fz5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        fz5Var.n(z, new osa(this, (byte) 0), new h5((byte) 6), 0);
    }

    public final void l0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        TLRPC.VideoSize y;
        this.j0 = -1;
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
            TLRPC.PhotoSize x = kj4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = kj4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = kj4.y(1000, tL_photos_photo.photo.video_sizes);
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
                kj4.H(this.currentAccount);
                File L = kj4.L(x, null, true, true);
                kj4.H(this.currentAccount);
                kj4.L(this.s, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String h = cyb.h(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                py5.z().P(h, cyb.h(sb2, x.location.local_id, "@90_90"), qy5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                kj4.H(this.currentAccount);
                new File(str).renameTo(kj4.L(y, "mp4", true, true));
            } else if (x2 != null && this.w != null) {
                kj4.H(this.currentAccount);
                File L2 = kj4.L(x2, null, true, true);
                kj4.H(this.currentAccount);
                kj4.L(this.w, null, true, true).renameTo(L2);
            }
            getMessagesController().U0(X1.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(X1);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull Y1 = getMessagesController().Y1(getUserConfig().e());
            if (Y1 != null) {
                Y1.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(Y1, false);
            }
            t0(X1);
        }
        this.s = null;
        this.w = null;
        u0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(ep7.z5));
        getNotificationCenter().k(v18.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void m0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.K.m(qy5.e(fileLocation), "90_90", this.J, null);
            u0(true, false);
        } else if (this.s == null) {
            return;
        } else {
            if (photoSize != null) {
                this.s = photoSize.location;
            }
            if (photoSize2 != null) {
                this.w = photoSize2.location;
            }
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
            this.j0 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new ym7(this, str, (byte) 25));
        }
        this.simpleActionBar.C().requestLayout();
    }

    public final void n0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(LaunchActivity.L1, this.currentAccount, tL_attachMenuBot, null, true);
        l47 d0 = l47.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new zj7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void o0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ep7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new ym7(this, tL_attachMenuBot, (byte) 26), 66);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        z2b z2bVar = this.simpleActionBar;
        if (z2bVar.Q) {
            if (z) {
                z2bVar.w(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        zpa zpaVar = this.V;
        if (zpaVar != null) {
            zpaVar.a();
            this.V = null;
        }
        v18 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zpa zpaVar2 = new zpa(notificationCenter, this);
        zpaVar2.c(2);
        zpaVar2.c(v18.B3);
        zpaVar2.c(v18.u1);
        this.V = zpaVar2;
        Bundle bundle = this.arguments;
        int i = 0;
        if (bundle != null) {
            this.R = bundle.getBoolean("hasMainTabs", false);
        }
        if (this.R) {
            i = cm.M(72.0f);
        }
        this.i0 = i;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        Runnable runnable = this.W;
        if (runnable != null) {
            runnable.run();
            this.W = null;
        }
        zpa zpaVar = this.V;
        if (zpaVar != null) {
            zpaVar.a();
            this.V = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ksc kscVar = this.c.k3;
        if (kscVar != null) {
            kscVar.O(false);
        }
    }

    public final void p0(zqc zqcVar) {
        Object obj = zqcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
                LaunchActivity.G0(LaunchActivity.L1, this.currentAccount, tL_attachMenuBot, null, true);
            } else {
                qid.a(getParentActivity(), new tv9(this, tL_attachMenuBot, (byte) 8), null);
            }
        } else if (zqcVar.J(usa.class)) {
            int i = zqcVar.A;
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        } else if (zqcVar.J(jta.class)) {
            Object obj2 = zqcVar.H;
            if (obj2 instanceof d89) {
                d89 d89Var = (d89) obj2;
                aw5 parentLayout = getParentLayout();
                d89Var.b.run();
                cm.i3(parentLayout, d89Var.c);
            } else if (obj2 instanceof ro7) {
                v18.f(this.currentAccount).k(v18.e1, this.f.I, ((ro7) obj2).c);
            }
            Object obj3 = zqcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (zqcVar.d) {
                case 1:
                    r0(new UserInfoActivity());
                    return;
                case 2:
                    r0(new ThemeActivity(0));
                    return;
                case 3:
                    r0(new PrivacySettingsActivity());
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
                    r0(new NotificationsSettingsActivity());
                    return;
                case 6:
                    r0(new DataSettingsActivity());
                    return;
                case 7:
                    r0(new FiltersSetupActivity());
                    return;
                case 8:
                    r0(new SessionsActivity(0));
                    return;
                case 9:
                    r0(new nk6());
                    return;
                case 10:
                    r0(new LanguageSelectActivity());
                    return;
                case 11:
                    r0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    r0(new fhb());
                    return;
                case 13:
                    r0(new c0c());
                    return;
                case 15:
                    r0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    y65.b1(false, kl0.a(ztc.w0).b());
                    return;
                case 17:
                    showDialog(ek.R(this, this.resourceProvider));
                    return;
                case 18:
                    l21.u(getParentActivity(), on6.M0(2131743760, null));
                    return;
                case 19:
                    l21.u(getParentActivity(), on6.M0(2131746389, null));
                    return;
                case 20:
                    ProfileActivity.E3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.E3(getParentActivity(), true);
                    return;
                case 22:
                    pj4.a();
                    return;
                case 23:
                    if (ep7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    } else {
                        l21.u(getParentActivity(), on6.M0(2131743758, null));
                        return;
                    }
                case 25:
                    r0(new vbd());
                    return;
                case 29:
                    Runnable runnable = this.W;
                    if (runnable != null) {
                        runnable.run();
                    }
                    this.W = it9.A0(this.currentAccount, true, new nx9(this, (byte) 7));
                    return;
            }
        }
    }

    public final boolean q0(zqc zqcVar, View view) {
        String str;
        Object obj = zqcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            ty0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new osa(this, (byte) 2));
            return true;
        }
        if (zqcVar.J(jta.class)) {
            Object obj2 = zqcVar.H;
            if (obj2 instanceof d89) {
                str = ((d89) obj2).h;
            } else if (obj2 instanceof ro7) {
                str = ((ro7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                y56 K = y56.K(this, view);
                K.b(2131232218, on6.M0(2131751721, null), new gka(this, str, (byte) 8), false);
                K.Z(this.c.b1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void r0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (cm.R1() && (launchActivity = LaunchActivity.L1) != null && (actionBarLayout = launchActivity.u0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.b0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.j(false, false);
            }
            xv5 xv5Var = new xv5(eVar);
            xv5Var.c = true;
            xv5Var.g = true;
            actionBarLayout.Q(xv5Var);
            return;
        }
        presentFragment(eVar);
    }

    public final void s0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.T;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void t0(TLRPC.User user) {
        String str;
        if (this.K == null || this.j0 != -1) {
            return;
        }
        this.J.q(user);
        this.K.g(user, this.J);
        this.O.setText(muc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(om8.g().f("+" + user.phone));
        }
        String p = muc.p(user);
        if (p != null) {
            sb.append(" • @");
            sb.append(p);
        }
        this.P.setText(sb);
        TextView textView = this.Q;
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
            str2 = on6.a0(null, null, 2131743730, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            pj4.g(e, true);
        }
        textView.setText(str2);
    }

    public final void u0(boolean z, boolean z2) {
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
            bn5 bn5Var = this.r;
            if (z) {
                bn5Var.setVisibility(0);
                this.n.playTogether(ObjectAnimator.ofFloat(this.r, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(bn5Var, View.ALPHA, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new tsa((byte) 0, this, z));
            this.n.start();
            return;
        }
        bn5 bn5Var2 = this.r;
        if (z) {
            bn5Var2.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        bn5Var2.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ata.v0(boolean, boolean):void");
    }

    public final void w0() {
        if (this.I != null && this.y != null) {
            float height = this.H.getHeight() / 2.0f;
            View view = this.H;
            float f = 1.0f;
            while (view != null && view != this.fragmentView && (view.getParent() instanceof View)) {
                height += view.getY();
                f *= view.getAlpha();
                view = (View) view.getParent();
            }
            if (view == this.fragmentView && this.H.isAttachedToWindow() && this.H.getHeight() != 0) {
                float f2 = 0.0f;
                for (View view2 = this.x; view2 != null && view2 != this.c && (view2.getParent() instanceof View); view2 = (View) view2.getParent()) {
                    f2 += view2.getY();
                }
                float paddingTop = (height - f2) + this.c.getPaddingTop();
                ssa ssaVar = this.I;
                float f3 = -cm.M(16.0f);
                e18 e18Var = ssaVar.n;
                if (e18Var != null && e18Var.c) {
                    f3 = e18Var.e.centerY();
                }
                float a = dff.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
                float max = Math.max(height, f3);
                this.d0 = height;
                this.e0 = paddingTop;
                this.f0 = f3;
                float M = cm.M(90.0f);
                float scaleX = this.H.getScaleX() * (cm.U1(cm.M(this.I.getHiddenAvatarSizeDp()), M, a) / M);
                float f4 = (M * scaleX) / 2.0f;
                float width = (this.I.getWidth() / 2.0f) - f4;
                if (max != this.a0 || scaleX != this.b0 || a != this.c0 || f != this.I.getAlpha() || width != this.y.getTranslationX()) {
                    this.a0 = max;
                    this.b0 = scaleX;
                    this.c0 = a;
                    this.I.setAlpha(f);
                    this.y.setScaleX(scaleX);
                    this.y.setScaleY(scaleX);
                    this.y.setTranslationX(width);
                    float f5 = max - f4;
                    this.y.setTranslationY(f5);
                    this.L.setAlpha(dff.a(cm.A1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
                    this.L.setScaleX(scaleX);
                    this.L.setScaleY(scaleX);
                    this.L.setTranslationX((cm.M(60.0f) * scaleX) + width);
                    this.L.setTranslationY((cm.M(60.0f) * scaleX) + f5);
                    this.I.setHideProgress(1.0f - a);
                }
            } else if (this.c0 != 0.0f) {
                this.c0 = 0.0f;
                this.I.setHideProgress(1.0f);
                this.L.setAlpha(0.0f);
            }
        }
    }

    @Override
    public final void x() {
        this.c.E0(0);
    }

    public final void x0() {
        this.O.setTextColor(getThemedColor(j6c.A6));
        this.P.setTextColor(getThemedColor(j6c.s6));
        this.d.V();
        int themedColor = getThemedColor(j6c.X5);
        if (this.S.getBackground() == null || themedColor != this.X) {
            this.X = themedColor;
            this.S.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.p1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override
    public final void J() {
    }

    @Override
    public final void a0() {
    }

    public ata() {
        this(null);
    }

    @Override
    public final void z0(float f, int i) {
    }
}
