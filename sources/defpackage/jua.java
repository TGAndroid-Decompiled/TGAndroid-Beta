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
import org.telegram.tgnet.TLMethod;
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
public final class jua extends e implements a38, d06, kw6, ag4 {
    public af6 H;
    public cua I;
    public je0 J;
    public vg0 K;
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
    public t5f V;
    public int W;
    public boolean X;
    public ValueAnimator Y;
    public float Z;
    public final bp0 a;
    public float a0;
    public ub1 b;
    public float b0;
    public cee c;
    public float c0;
    public u4b d;
    public float d0;
    public u4b e;
    public float e0;
    public bua f;
    public final ArrayList f0;
    public int g0;
    public e06 h;
    public int h0;
    public int i0;
    public boolean j0;
    public AnimatorSet n;
    public zn5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public jua(Bundle bundle) {
        super(bundle);
        this.a = new bp0(0, this, d93.h, 350L, false);
        this.U = 0;
        this.b0 = -1.0f;
        this.f0 = new ArrayList();
        this.i0 = -1;
        this.j0 = true;
    }

    @Override
    public final boolean A() {
        return false;
    }

    @Override
    public final fb5 E() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void L(float f) {
        zn5 zn5Var = this.r;
        if (zn5Var == null) {
            return;
        }
        zn5Var.setProgress(f);
    }

    @Override
    public final void P(int i, float f, float f2, bg4 bg4Var) {
        if (i == 0) {
            i0();
        }
    }

    @Override
    public final void U(boolean z, boolean z2) {
        zn5 zn5Var = this.r;
        if (zn5Var == null) {
            return;
        }
        zn5Var.setProgress(0.0f);
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        an.h3(new al1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new ub1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.j0 = true;
        this.simpleActionBar.setTitle(qo6.M0(2131745051, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new q49(this, (byte) 15));
        this.simpleActionBar.setBackground(null);
        t4b E = this.simpleActionBar.E();
        u4b a = E.a(0, 2131232517);
        a.N();
        a.H0 = new h40(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(qo6.M0(2131745398, null));
        u4b a2 = E.a(1, 2131231253);
        this.e = a2;
        a2.setContentDescription(qo6.M0(2131754834, null));
        this.e.e(2, 2131232210, qo6.M0(2131748382, null));
        bua buaVar = new bua(this, this, context);
        this.f = buaVar;
        buaVar.H();
        cee ceeVar = new cee(this, new hz8(this, (byte) 23), new aua(this), new aua(this));
        this.c = ceeVar;
        ceeVar.setCaptureSectionsDecoratorAllowed(true);
        cee ceeVar2 = this.c;
        ceeVar2.j3.r = false;
        ceeVar2.z1();
        this.c.setSectionsDrawBackground(true);
        wi0.i(this.c, 0, 0, an.M(12.0f), this.h0);
        this.c.setClipToPadding(false);
        this.c.l(new bk7(this, (byte) 25));
        this.b.addView(this.c, tzg.e(-1, -1, 119));
        View view = new View(context);
        this.T = view;
        view.setBackground(getBaseSimpleGlass().b(this.T));
        this.b.addView(this.T, tzg.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, tzg.e(-1, -2, 55));
        e06 e06Var = new e06(0, true, true);
        this.h = e06Var;
        e06Var.L = true;
        e06Var.a = this;
        e06Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        af6 af6Var = new af6((byte) 23, context, this);
        this.H = af6Var;
        this.x.addView(af6Var, tzg.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.H.setOnClickListener(new zta(this, (byte) 5));
        m6h.a(this.H);
        this.x.addOnLayoutChangeListener(new pn1(this, (byte) 10));
        this.I = new vb9(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.I.addView(this.y, tzg.e(90, 90, 51));
        ub1 ub1Var = this.b;
        ub1Var.addView(this.I, ub1Var.indexOfChild(this.c) + 1, tzg.c(-1.0f, -1));
        this.J = new je0((krd) null);
        vg0 vg0Var = new vg0(context);
        this.K = vg0Var;
        vg0Var.setRoundRadius(an.M(90.0f));
        this.y.addView(this.K, tzg.c(-1.0f, -1));
        zn5 zn5Var = new zn5(this, context);
        this.r = zn5Var;
        zn5Var.setSize(an.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, tzg.c(-1.0f, -1));
        v0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.L = frameLayout3;
        int M = an.M(32.0f);
        int i = ord.U6;
        ShapeDrawable I = ord.I(M, getThemedColor(i));
        msd M2 = qsd.M(i);
        krd resourceProvider = getResourceProvider();
        frameLayout3.setBackground(I);
        qsd.j(frameLayout3, I, M2, null, resourceProvider);
        this.L.setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        int M3 = an.M(30.0f);
        int i2 = ord.xi;
        ShapeDrawable I2 = ord.I(M3, getThemedColor(i2));
        msd M4 = qsd.M(i2);
        krd resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(I2);
        qsd.j(frameLayout4, I2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.N.setImageResource(2131231152);
        this.M.addView(this.N, tzg.e(22, 22, 17));
        this.L.addView(this.M, tzg.c(30.0f, 30));
        this.L.setPivotX(0.0f);
        this.L.setPivotY(0.0f);
        ub1 ub1Var2 = this.b;
        ub1Var2.addView(this.L, ub1Var2.indexOfChild(this.I) + 1, tzg.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setTextSize(1, 22.0f);
        this.O.setTypeface(an.o());
        this.O.setGravity(17);
        this.O.setSingleLine();
        TextView textView2 = this.O;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView m = g19.m(this.x, this.O, tzg.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        this.P.setGravity(17);
        this.P.setSingleLine();
        this.P.setEllipsize(truncateAt);
        TextView m2 = g19.m(this.x, this.P, tzg.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.Q = m2;
        m2.setTextSize(1, 14.0f);
        qsd.X(this.Q, ord.v6, getResourceProvider());
        this.Q.setPadding(an.M(21.0f), an.M(10.0f), an.M(21.0f), an.M(10.0f));
        this.Q.setGravity(17);
        TextView textView3 = this.Q;
        int i3 = ord.c6;
        qsd.R(textView3, ord.d0(getThemedColor(i3), 2, -1), null, qsd.M(i3), getResourceProvider());
        this.Q.setOnClickListener(new zta(this, (byte) 6));
        this.S = new View(context);
        w0(true, false);
        this.c.j3.O(false);
        u0(getUserConfig().f());
        y0();
        i0();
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
        w0(true, false);
        ub1 ub1Var3 = this.b;
        aua auaVar = new aua(this);
        WeakHashMap weakHashMap = sne.a;
        kne.i(ub1Var3, auaVar);
        ub1 ub1Var4 = this.b;
        this.fragmentView = ub1Var4;
        return ub1Var4;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        cee ceeVar;
        if (i == e38.E3) {
            u0(getUserConfig().f());
            cee ceeVar2 = this.c;
            if (ceeVar2 != null) {
                ceeVar2.j3.O(true);
            }
        } else if (i == 2) {
            u0(getUserConfig().f());
        } else {
            if (i != e38.i4) {
                if (i != e38.k4) {
                    if ((i == e38.u1 || i == e38.W3) && (ceeVar = this.c) != null) {
                        ceeVar.j3.O(true);
                        return;
                    }
                    return;
                }
            } else if (!this.isPaused) {
                df5.e(this.currentAccount).k(false);
            }
            cee ceeVar3 = this.c;
            if (ceeVar3 != null) {
                ceeVar3.j3.O(true);
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    @Override
    public final boolean g() {
        return true;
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
        return this.c;
    }

    public final void i0() {
        n4b n4bVar;
        boolean z;
        int i;
        int i2;
        if (this.R && (z = (n4bVar = this.simpleActionBar).Q) != this.j0) {
            this.j0 = z;
            if (z) {
                i = 2131231249;
            } else {
                i = 2131232516;
            }
            n4bVar.setBackButtonImageAnimated(i);
            n4b n4bVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746064;
            }
            n4bVar2.setBackButtonContentDescription(qo6.M0(i2, null));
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

    public final void j0(ArrayList arrayList) {
        boolean z;
        int i;
        CharSequence charSequence;
        int i2;
        String str;
        int i3;
        String str2;
        int i4 = 0;
        if (this.d.x()) {
            arrayList.add(lce.F(a.getCurrentActionBarHeight()));
            bua buaVar = this.f;
            ArrayList arrayList2 = buaVar.d;
            ArrayList arrayList3 = buaVar.w;
            if (buaVar.x) {
                ArrayList arrayList4 = buaVar.r;
                int size = arrayList4.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList4.get(i6);
                    i6++;
                    int i7 = sua.b;
                    lce M = lce.M(sua.class);
                    M.m = (CharSequence) buaVar.n.get(i5);
                    M.H = (l99) obj;
                    arrayList.add(M);
                    i5++;
                }
                if (!buaVar.s.isEmpty()) {
                    arrayList.add(lce.s(qo6.M0(2131745038, null)));
                    ArrayList arrayList5 = buaVar.s;
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        int i8 = sua.b;
                        lce M2 = lce.M(sua.class);
                        M2.m = (CharSequence) buaVar.n.get(i5);
                        M2.H = (xp7) obj2;
                        arrayList.add(M2);
                        i5++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(lce.s(qo6.M0(2131745025, null)));
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (obj3 instanceof l99) {
                        l99 l99Var = (l99) obj3;
                        String str3 = l99Var.a;
                        int i10 = sua.b;
                        lce M3 = lce.M(sua.class);
                        M3.m = str3;
                        M3.H = l99Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof xp7) {
                        xp7 xp7Var = (xp7) obj3;
                        String str4 = xp7Var.a;
                        int i11 = sua.b;
                        lce M4 = lce.M(sua.class);
                        M4.m = str4;
                        M4.H = xp7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(lce.s(qo6.M0(2131745038, null)));
                int size4 = arrayList2.size();
                while (i4 < size4) {
                    Object obj4 = arrayList2.get(i4);
                    i4++;
                    xp7 xp7Var2 = (xp7) obj4;
                    String str5 = xp7Var2.a;
                    int i12 = sua.b;
                    lce M5 = lce.M(sua.class);
                    M5.m = str5;
                    M5.H = xp7Var2;
                    arrayList.add(M5);
                }
                return;
            }
            return;
        }
        arrayList.add(lce.n(this.x, 188));
        this.f0.clear();
        for (int i13 = 0; i13 < 4; i13++) {
            if (mfe.h(i13).o() && this.currentAccount != i13) {
                this.f0.add(Integer.valueOf(i13));
            }
        }
        Collections.sort(this.f0, new rfa((byte) 4));
        Set set = getMessagesController().A3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(hua.i(qo6.M0(2131749185, null), qo6.M0(2131749186, null), null, null, qo6.M0(2131749187, null), new zta(this, (byte) 0)));
            arrayList.add(lce.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(hua.i(qo6.a0(null, null, 2131752079, ayb.k(new StringBuilder("+"), getUserConfig().f().phone, wn8.g())), an.S2(qo6.M0(2131752078, null), -1, 0, new yta(this, (byte) 1), null), qo6.M0(2131752076, null), new zta(this, (byte) 1), geb.k2(qo6.M0(2131752074, null)), new zta(this, (byte) 2)));
            arrayList.add(lce.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(hua.i(qo6.M0(2131742149, null), qo6.M0(2131742148, null), qo6.M0(2131742147, null), new zta(this, (byte) 3), qo6.M0(2131742146, null), new zta(this, (byte) 4)));
            arrayList.add(lce.E(null));
        }
        if (this.f0.size() > 0) {
            arrayList.add(lce.v(qo6.M0(2131745048, null)));
            for (int i14 = 0; i14 < this.f0.size(); i14++) {
                int intValue = ((Integer) this.f0.get(i14)).intValue();
                int i15 = dua.b;
                lce M6 = lce.M(dua.class);
                M6.d = i14;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(lce.E(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().r4.D0.f) {
            long f = df5.e(this.currentAccount).f();
            if (ord.I.o()) {
                i3 = 2131232752;
            } else {
                i3 = 2131232751;
            }
            String M0 = qo6.M0(2131742638, null);
            int i16 = hod.d0;
            i = 1790679020;
            String str6 = M0;
            if (ConnectionsManager.getInstance(mfe.w0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = hod.b(M0);
            }
            String str7 = str6;
            if (f > 0) {
                str2 = c.v(f, false);
            } else {
                str2 = null;
            }
            arrayList.add(fua.i(25, 0, 0, i3, str7, null, str2));
            arrayList.add(lce.E(null));
        } else {
            i = 1790679020;
        }
        arrayList.add(fua.i(1, -14899731, -15431455, 2131232727, qo6.M0(2131745050, null), qo6.M0(2131745049, null), null));
        arrayList.add(fua.i(2, -1007845, -1996271, 2131232733, qo6.M0(2131745046, null), qo6.M0(2131745045, null), null));
        arrayList.add(fua.i(3, -11154873, -14175180, 2131232748, qo6.M0(2131745027, null), qo6.M0(2131745026, null), null));
        arrayList.add(fua.i(5, -765355, -2148011, 2131232749, qo6.M0(2131745031, null), qo6.M0(2131745030, null), null));
        arrayList.add(fua.i(6, -11565578, -13276952, 2131232734, qo6.M0(2131745044, null), qo6.M0(2131745043, null), null));
        arrayList.add(fua.i(7, -14899731, -15497247, 2131232739, qo6.M0(2131745037, null), qo6.M0(2131745036, null), null));
        arrayList.add(fua.i(8, -13451058, -14836538, 2131232735, qo6.M0(2131745041, null), qo6.M0(2131745040, null), null));
        arrayList.add(fua.i(9, -881871, -1940716, 2131232746, qo6.M0(2131745029, null), qo6.M0(2131745028, null), null));
        arrayList.add(fua.i(10, -3903756, -6335009, 2131232744, qo6.M0(2131745034, null), qo6.j0(), null));
        arrayList.add(lce.E(null));
        if (!z && getMessagesController().r4.D0.f) {
            long f2 = df5.e(this.currentAccount).f();
            if (ord.I.o()) {
                i2 = 2131232752;
            } else {
                i2 = 2131232751;
            }
            String M02 = qo6.M0(2131742638, null);
            int i17 = hod.d0;
            String str8 = M02;
            if (ConnectionsManager.getInstance(mfe.w0).getCurrentTime() - i <= 2419200) {
                str8 = hod.b(M02);
            }
            String str9 = str8;
            if (f2 > 0) {
                str = c.v(f2, false);
            } else {
                str = null;
            }
            arrayList.add(fua.i(25, 0, 0, i2, str9, null, str));
            arrayList.add(lce.E(null));
        }
        if (!getMessagesController().T3()) {
            arrayList.add(fua.i(11, -4826625, -10388225, 2131232747, qo6.M0(2131743680, null), null, null));
        }
        if (getMessagesController().p5()) {
            sgb v = sgb.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = qo6.M0(2131743664, null);
            if (v.e && j > 0) {
                charSequence = wib.P0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(fua.i(12, -1071598, -1608430, 2131232750, M03, null, charSequence));
        }
        sgb v2 = sgb.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(fua.i(13, -14965523, -15431455, 2131231131, qo6.M0(2131749174, null), null, wib.P0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().T3()) {
            arrayList.add(fua.i(15, -765355, -2148011, 2131232736, qo6.M0(2131743701, null), null, null));
        }
        if (!getMessagesController().U3()) {
            if (getMessagesController().r4.w.f) {
                arrayList.add(fua.i(29, -14899731, -15431455, 2131232730, hod.b(qo6.M0(2131742485, null)), null, null));
            }
            arrayList.add(fua.i(16, -816335, -1940716, 2131232740, qo6.M0(2131745195, null), null, null));
        }
        if (((lce) w50.g(1, arrayList)).a != 7) {
            arrayList.add(lce.E(null));
        }
        arrayList.add(lce.v(qo6.M0(2131745035, null)));
        arrayList.add(fua.i(17, -1007845, -1996271, 2131232729, qo6.M0(2131753939, null), null, null));
        arrayList.add(fua.i(18, -14965523, -15431455, 2131232737, qo6.M0(2131743691, null), null, null));
        arrayList.add(fua.i(23, -3903756, -6335009, 2131232738, qo6.M0(2131743688, null), null, null));
        arrayList.add(fua.i(19, -11154873, -14175180, 2131232745, qo6.M0(2131746349, null), null, null));
        if (a41.a) {
            arrayList.add(lce.E(null));
            arrayList.add(lce.v(qo6.M0(2131745042, null)));
            arrayList.add(fua.i(20, -11154873, -14175180, 0, qo6.M0(2131751536, null), null, null));
            arrayList.add(fua.i(21, -11154873, -14175180, 0, qo6.M0(2131751537, null), null, null));
            arrayList.add(fua.i(22, -765355, -2148011, 0, qo6.M0(2131751573, null), null, null));
        }
        arrayList.add(lce.m(this.Q));
    }

    @Override
    public final fb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        kq7.w1(this.currentAccount).k0(null);
    }

    public final void l0() {
        boolean z;
        TLRPC.User b2 = kq7.w1(this.currentAccount).b2(Long.valueOf(mfe.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = mfe.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        e06 e06Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        e06Var.n(z, new yta(this, (byte) 0), new h5((byte) 6), 0);
    }

    public final void m0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        TLRPC.VideoSize z;
        this.i0 = -1;
        if (tL_error == null) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                }
                getMessagesController().p4(b2, false, false);
            } else {
                getUserConfig().v(b2);
            }
            lpc lpcVar = (lpc) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = lpcVar.photo.sizes;
            TLRPC.PhotoSize y = hk4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = hk4.y(arrayList, 800, false, null, false);
            if (lpcVar.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = hk4.z(1000, lpcVar.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = lpcVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.s != null) {
                hk4.I(this.currentAccount);
                File M = hk4.M(y, null, true, true);
                hk4.I(this.currentAccount);
                hk4.M(this.s, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String j = ayb.j(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                nz5.z().P(j, ayb.j(sb2, y.location.local_id, "@90_90"), oz5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                hk4.I(this.currentAccount);
                new File(str).renameTo(hk4.M(z, "mp4", true, true));
            } else if (y2 != null && this.w != null) {
                hk4.I(this.currentAccount);
                File M2 = hk4.M(y2, null, true, true);
                hk4.I(this.currentAccount);
                hk4.M(this.w, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().r1(arrayList2, null, false, true);
            TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = lpcVar.photo;
                getMessagesStorage().q2(c2, false);
            }
            u0(b2);
        }
        this.s = null;
        this.w = null;
        v0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(kq7.A5));
        getNotificationCenter().k(e38.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void n0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.K.m(oz5.e(fileLocation), "90_90", this.J, null);
            v0(true, false);
        } else if (this.s == null) {
            return;
        } else {
            if (photoSize != null) {
                this.s = photoSize.location;
            }
            if (photoSize2 != null) {
                this.w = photoSize2.location;
            }
            ?? tLMethod = new TLMethod();
            if (inputFile != null) {
                tLMethod.file = inputFile;
                tLMethod.flags |= 1;
            }
            if (inputFile2 != null) {
                tLMethod.video = inputFile2;
                int i = tLMethod.flags;
                tLMethod.video_start_ts = d;
                tLMethod.flags = i | 6;
            }
            if (videoSize != null) {
                tLMethod.video_emoji_markup = videoSize;
                tLMethod.flags |= 16;
            }
            this.i0 = getConnectionsManager().sendRequest(tLMethod, new pk7(this, str, (byte) 27));
        }
        this.simpleActionBar.E().requestLayout();
    }

    public final void o0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, tL_attachMenuBot, null, true);
        q57 e0 = q57.e0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
        if (tL_attachMenuBots != null) {
            e0.getMessagesStorage().a.b(new zk7(e0, tL_attachMenuBots, e0.a, e0.e, (byte) 7));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        n4b n4bVar = this.simpleActionBar;
        if (n4bVar.Q) {
            if (z) {
                n4bVar.y(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        t5f t5fVar = this.V;
        if (t5fVar != null) {
            t5fVar.a();
            this.V = null;
        }
        e38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        t5f t5fVar2 = new t5f(notificationCenter, this);
        t5fVar2.b(2);
        t5fVar2.b(e38.E3);
        t5fVar2.b(e38.i4);
        t5fVar2.b(e38.k4);
        t5fVar2.b(e38.u1);
        t5fVar2.b(e38.W3);
        this.V = t5fVar2;
        Bundle bundle = this.arguments;
        int i = 0;
        if (bundle != null) {
            this.R = bundle.getBoolean("hasMainTabs", false);
        }
        if (this.R) {
            i = an.M(72.0f);
        }
        this.h0 = i;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        t5f t5fVar = this.V;
        if (t5fVar != null) {
            t5fVar.a();
            this.V = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        df5.e(this.currentAccount).k(false);
        wde wdeVar = this.c.j3;
        if (wdeVar != null) {
            wdeVar.O(false);
        }
    }

    public final void p0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = kq7.w1(this.currentAccount).s1(tL_attachMenuBot.bot_id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new pk7(this, tL_attachMenuBot, (byte) 28), 66);
    }

    public final void q0(lce lceVar) {
        Object obj = lceVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
                LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, tL_attachMenuBot, null, true);
            } else {
                m4f.a(getParentActivity(), new pu9(this, tL_attachMenuBot, (byte) 10), null);
            }
        } else if (lceVar.J(dua.class)) {
            int i = lceVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
            }
        } else if (lceVar.J(sua.class)) {
            Object obj2 = lceVar.H;
            if (obj2 instanceof l99) {
                l99 l99Var = (l99) obj2;
                yw5 parentLayout = getParentLayout();
                l99Var.b.run();
                an.k3(parentLayout, l99Var.c);
            } else if (obj2 instanceof xp7) {
                e38.f(this.currentAccount).k(e38.e1, this.f.I, ((xp7) obj2).c);
            }
            Object obj3 = lceVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (lceVar.d) {
                case 1:
                    s0(new UserInfoActivity());
                    return;
                case 2:
                    s0(new ThemeActivity(0));
                    return;
                case 3:
                    s0(new PrivacySettingsActivity());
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
                    s0(new NotificationsSettingsActivity());
                    return;
                case 6:
                    s0(new DataSettingsActivity());
                    return;
                case 7:
                    s0(new FiltersSetupActivity());
                    return;
                case 8:
                    s0(new SessionsActivity(0));
                    return;
                case 9:
                    s0(new ql6());
                    return;
                case 10:
                    s0(new LanguageSelectActivity());
                    return;
                case 11:
                    s0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    s0(new wib());
                    return;
                case 13:
                    s0(new ild());
                    return;
                case 15:
                    s0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    b85.c1(false, hm0.a(mfe.w0).b());
                    return;
                case 17:
                    showDialog(dl.R(this, this.resourceProvider));
                    return;
                case 18:
                    g31.u(getParentActivity(), qo6.M0(2131743689, null));
                    return;
                case 19:
                    g31.u(getParentActivity(), qo6.M0(2131746347, null));
                    return;
                case 20:
                    ProfileActivity.J3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.J3(getParentActivity(), true);
                    return;
                case 22:
                    mk4.a();
                    return;
                case 23:
                    if (kq7.w1(this.currentAccount).B2()) {
                        i5.b(this.currentAccount);
                        return;
                    } else {
                        g31.u(getParentActivity(), qo6.M0(2131743687, null));
                        return;
                    }
                case 25:
                    s0(new pxe());
                    return;
                case 29:
                    int i2 = this.currentAccount;
                    ArrayList arrayList = uu9.V;
                    sgb.v(i2, false).U();
                    uu9 uu9Var = new uu9(i2, mfe.h(i2).e());
                    uu9Var.e = true;
                    s0(uu9Var);
                    return;
            }
        }
    }

    public final boolean r0(lce lceVar, View view) {
        String str;
        Object obj = lceVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            nz0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new yta(this, (byte) 2));
            return true;
        }
        if (lceVar.J(sua.class)) {
            Object obj2 = lceVar.H;
            if (obj2 instanceof l99) {
                str = ((l99) obj2).h;
            } else if (obj2 instanceof xp7) {
                str = ((xp7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                y66 K = y66.K(this, view);
                K.b(2131232219, qo6.M0(2131751685, null), new tja(this, str, (byte) 10), false);
                K.Z(this.c.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void s0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (an.S1() && (launchActivity = LaunchActivity.N1) != null && (actionBarLayout = launchActivity.u0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.k(false, false);
            }
            vw5 vw5Var = new vw5(eVar);
            vw5Var.c = true;
            vw5Var.g = true;
            actionBarLayout.R(vw5Var);
            return;
        }
        presentFragment(eVar);
    }

    public final void t0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.T;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void u0(TLRPC.User user) {
        String str;
        if (this.K == null || this.i0 != -1) {
            return;
        }
        this.J.q(user);
        this.K.g(user, this.J);
        this.O.setText(zfe.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(wn8.g().f("+" + user.phone));
        }
        String p = zfe.p(user);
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
            str2 = qo6.a0(null, null, 2131743659, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            mk4.g(e, true);
        }
        textView.setText(str2);
    }

    @Override
    public final boolean useFadeDrawableForActionBar() {
        return false;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }

    public final void v0(boolean z, boolean z2) {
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
            zn5 zn5Var = this.r;
            if (z) {
                zn5Var.setVisibility(0);
                this.n.playTogether(ObjectAnimator.ofFloat(this.r, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(zn5Var, View.ALPHA, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new pp4((byte) 29, this, z));
            this.n.start();
            return;
        }
        zn5 zn5Var2 = this.r;
        if (z) {
            zn5Var2.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        zn5Var2.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void w0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jua.w0(boolean, boolean):void");
    }

    @Override
    public final void x() {
        this.c.E0(0);
    }

    public final void x0() {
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
                cua cuaVar = this.I;
                float f3 = -an.M(16.0f);
                n28 n28Var = cuaVar.n;
                if (n28Var != null && n28Var.c) {
                    f3 = n28Var.e.centerY();
                }
                float a = x0h.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
                float max = Math.max(height, f3);
                this.c0 = height;
                this.d0 = paddingTop;
                this.e0 = f3;
                float M = an.M(90.0f);
                float scaleX = this.H.getScaleX() * (an.V1(an.M(this.I.getHiddenAvatarSizeDp()), M, a) / M);
                float f4 = (M * scaleX) / 2.0f;
                float width = (this.I.getWidth() / 2.0f) - f4;
                if (max != this.Z || scaleX != this.a0 || a != this.b0 || f != this.I.getAlpha() || width != this.y.getTranslationX()) {
                    this.Z = max;
                    this.a0 = scaleX;
                    this.b0 = a;
                    this.I.setAlpha(f);
                    this.y.setScaleX(scaleX);
                    this.y.setScaleY(scaleX);
                    this.y.setTranslationX(width);
                    float f5 = max - f4;
                    this.y.setTranslationY(f5);
                    this.L.setAlpha(x0h.a(an.B1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
                    this.L.setScaleX(scaleX);
                    this.L.setScaleY(scaleX);
                    this.L.setTranslationX((an.M(60.0f) * scaleX) + width);
                    this.L.setTranslationY((an.M(60.0f) * scaleX) + f5);
                    this.I.setHideProgress(1.0f - a);
                }
            } else if (this.b0 != 0.0f) {
                this.b0 = 0.0f;
                this.I.setHideProgress(1.0f);
                this.L.setAlpha(0.0f);
            }
        }
    }

    public final void y0() {
        this.O.setTextColor(getThemedColor(ord.A6));
        this.P.setTextColor(getThemedColor(ord.s6));
        this.d.V();
        int themedColor = getThemedColor(ord.X5);
        if (this.S.getBackground() == null || themedColor != this.W) {
            this.W = themedColor;
            this.S.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ord.q1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override
    public final void J() {
    }

    @Override
    public final void a0() {
    }

    public jua() {
        this(null);
    }

    @Override
    public final void e0(float f, int i) {
    }
}
