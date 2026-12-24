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
public final class rua extends e implements f38, l06, rw6, hg4 {
    public if6 H;
    public jua I;
    public le0 J;
    public yg0 K;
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
    public qra V;
    public Runnable W;
    public int X;
    public boolean Y;
    public ValueAnimator Z;
    public final fp0 a;
    public float a0;
    public ac1 b;
    public float b0;
    public yuc c;
    public float c0;
    public c5b d;
    public float d0;
    public c5b e;
    public float e0;
    public iua f;
    public float f0;
    public final ArrayList g0;
    public m06 h;
    public int h0;
    public int i0;
    public int j0;
    public boolean k0;
    public AnimatorSet n;
    public io5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public rua(Bundle bundle) {
        super(bundle);
        this.a = new fp0(0, this, m93.h, 350L, false);
        this.U = 0;
        this.c0 = -1.0f;
        this.g0 = new ArrayList();
        this.j0 = -1;
        this.k0 = true;
    }

    public static ka5 g0(rua ruaVar) {
        return ruaVar.glassEngine;
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final lb5 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void M(float f) {
        io5 io5Var = this.r;
        if (io5Var == null) {
            return;
        }
        io5Var.setProgress(f);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        io5 io5Var = this.r;
        if (io5Var == null) {
            return;
        }
        io5Var.setProgress(0.0f);
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new gl1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new ac1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.k0 = true;
        this.simpleActionBar.setTitle(xo6.M0(2131745048, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new v49(this, (byte) 15));
        this.simpleActionBar.setBackground(null);
        b5b E = this.simpleActionBar.E();
        c5b a = E.a(0, 2131232517);
        a.N();
        a.H0 = new j40(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(xo6.M0(2131745395, null));
        c5b a2 = E.a(1, 2131231253);
        this.e = a2;
        a2.setContentDescription(xo6.M0(2131754834, null));
        this.e.e(2, 2131232210, xo6.M0(2131748379, null));
        iua iuaVar = new iua(this, this, context);
        this.f = iuaVar;
        iuaVar.H();
        yuc yucVar = new yuc(this, new mz8(this, (byte) 23), new hua(this), new hua(this));
        this.c = yucVar;
        yucVar.setCaptureSectionsDecoratorAllowed(true);
        yuc yucVar2 = this.c;
        yucVar2.j3.r = false;
        yucVar2.z1();
        this.c.setSectionsDrawBackground(true);
        zi0.i(this.c, 0, 0, cn.M(12.0f), this.i0);
        this.c.setClipToPadding(false);
        this.c.l(new lk7(this, (byte) 25));
        this.b.addView(this.c, mgf.e(-1, -1, 119));
        View view = new View(context);
        this.T = view;
        view.setBackground(getBaseSimpleGlass().b(this.T));
        this.b.addView(this.T, mgf.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, mgf.e(-1, -2, 55));
        m06 m06Var = new m06(0, true, true);
        this.h = m06Var;
        m06Var.L = true;
        m06Var.a = this;
        m06Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        if6 if6Var = new if6((byte) 23, context, this);
        this.H = if6Var;
        this.x.addView(if6Var, mgf.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.H.setOnClickListener(new gua(this, (byte) 5));
        anf.a(this.H);
        this.x.addOnLayoutChangeListener(new vn1(this, (byte) 10));
        this.I = new zb9(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.I.addView(this.y, mgf.e(90, 90, 51));
        ac1 ac1Var = this.b;
        ac1Var.addView(this.I, ac1Var.indexOfChild(this.c) + 1, mgf.c(-1.0f, -1));
        this.J = new le0((h8c) null);
        yg0 yg0Var = new yg0(context);
        this.K = yg0Var;
        yg0Var.setRoundRadius(cn.M(90.0f));
        this.y.addView(this.K, mgf.c(-1.0f, -1));
        io5 io5Var = new io5(this, context);
        this.r = io5Var;
        io5Var.setSize(cn.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, mgf.c(-1.0f, -1));
        u0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.L = frameLayout3;
        int M = cn.M(32.0f);
        int i = l8c.U6;
        ShapeDrawable I = l8c.I(M, getThemedColor(i));
        j9c M2 = n9c.M(i);
        h8c resourceProvider = getResourceProvider();
        frameLayout3.setBackground(I);
        n9c.j(frameLayout3, I, M2, null, resourceProvider);
        this.L.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        int M3 = cn.M(30.0f);
        int i2 = l8c.xi;
        ShapeDrawable I2 = l8c.I(M3, getThemedColor(i2));
        j9c M4 = n9c.M(i2);
        h8c resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(I2);
        n9c.j(frameLayout4, I2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.N.setImageResource(2131231152);
        this.M.addView(this.N, mgf.e(22, 22, 17));
        this.L.addView(this.M, mgf.c(30.0f, 30));
        this.L.setPivotX(0.0f);
        this.L.setPivotY(0.0f);
        ac1 ac1Var2 = this.b;
        ac1Var2.addView(this.L, ac1Var2.indexOfChild(this.I) + 1, mgf.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setTextSize(1, 22.0f);
        this.O.setTypeface(cn.o());
        this.O.setGravity(17);
        this.O.setSingleLine();
        TextView textView2 = this.O;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView m = j19.m(this.x, this.O, mgf.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        this.P.setGravity(17);
        this.P.setSingleLine();
        this.P.setEllipsize(truncateAt);
        TextView m2 = j19.m(this.x, this.P, mgf.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.Q = m2;
        m2.setTextSize(1, 14.0f);
        n9c.X(this.Q, l8c.v6, getResourceProvider());
        this.Q.setPadding(cn.M(21.0f), cn.M(10.0f), cn.M(21.0f), cn.M(10.0f));
        this.Q.setGravity(17);
        TextView textView3 = this.Q;
        int i3 = l8c.c6;
        n9c.R(textView3, l8c.d0(getThemedColor(i3), 2, -1), null, n9c.M(i3), getResourceProvider());
        this.Q.setOnClickListener(new gua(this, (byte) 6));
        this.S = new View(context);
        w0(true, false);
        this.c.j3.O(false);
        t0(getUserConfig().f());
        y0();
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
        w0(true, false);
        ac1 ac1Var3 = this.b;
        hua huaVar = new hua(this);
        WeakHashMap weakHashMap = m4d.a;
        e4d.i(ac1Var3, huaVar);
        ac1 ac1Var4 = this.b;
        this.fragmentView = ac1Var4;
        return ac1Var4;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yuc yucVar;
        if (i == j38.E3) {
            t0(getUserConfig().f());
            yuc yucVar2 = this.c;
            if (yucVar2 != null) {
                yucVar2.j3.O(true);
            }
        } else if (i == 2) {
            t0(getUserConfig().f());
        } else {
            if (i != j38.i4) {
                if (i != j38.k4) {
                    if (i == j38.u1 && (yucVar = this.c) != null) {
                        yucVar.j3.O(true);
                        return;
                    }
                    return;
                }
            } else if (!this.isPaused) {
                lf5.e(this.currentAccount).j(false);
            }
            yuc yucVar3 = this.c;
            if (yucVar3 != null) {
                yucVar3.j3.O(true);
            }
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
    public final du8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final uo9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0() {
        v4b v4bVar;
        boolean z;
        int i;
        int i2;
        if (this.R && (z = (v4bVar = this.simpleActionBar).Q) != this.k0) {
            this.k0 = z;
            if (z) {
                i = 2131231249;
            } else {
                i = 2131232516;
            }
            v4bVar.setBackButtonImageAnimated(i);
            v4b v4bVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746061;
            }
            v4bVar2.setBackButtonContentDescription(xo6.M0(i2, null));
        }
    }

    public final void i0(ArrayList arrayList) {
        boolean z;
        int i;
        CharSequence charSequence;
        int i2;
        String str;
        int i3;
        String str2;
        int i4 = 0;
        if (this.d.x()) {
            arrayList.add(htc.F(a.getCurrentActionBarHeight()));
            iua iuaVar = this.f;
            ArrayList arrayList2 = iuaVar.d;
            ArrayList arrayList3 = iuaVar.w;
            if (iuaVar.x) {
                ArrayList arrayList4 = iuaVar.r;
                int size = arrayList4.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList4.get(i6);
                    i6++;
                    int i7 = ava.b;
                    htc M = htc.M(ava.class);
                    M.m = (CharSequence) iuaVar.n.get(i5);
                    M.H = (p99) obj;
                    arrayList.add(M);
                    i5++;
                }
                if (!iuaVar.s.isEmpty()) {
                    arrayList.add(htc.s(xo6.M0(2131745035, null)));
                    ArrayList arrayList5 = iuaVar.s;
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        int i8 = ava.b;
                        htc M2 = htc.M(ava.class);
                        M2.m = (CharSequence) iuaVar.n.get(i5);
                        M2.H = (cq7) obj2;
                        arrayList.add(M2);
                        i5++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(htc.s(xo6.M0(2131745022, null)));
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (obj3 instanceof p99) {
                        p99 p99Var = (p99) obj3;
                        String str3 = p99Var.a;
                        int i10 = ava.b;
                        htc M3 = htc.M(ava.class);
                        M3.m = str3;
                        M3.H = p99Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof cq7) {
                        cq7 cq7Var = (cq7) obj3;
                        String str4 = cq7Var.a;
                        int i11 = ava.b;
                        htc M4 = htc.M(ava.class);
                        M4.m = str4;
                        M4.H = cq7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(htc.s(xo6.M0(2131745035, null)));
                int size4 = arrayList2.size();
                while (i4 < size4) {
                    Object obj4 = arrayList2.get(i4);
                    i4++;
                    cq7 cq7Var2 = (cq7) obj4;
                    String str5 = cq7Var2.a;
                    int i12 = ava.b;
                    htc M5 = htc.M(ava.class);
                    M5.m = str5;
                    M5.H = cq7Var2;
                    arrayList.add(M5);
                }
                return;
            }
            return;
        }
        arrayList.add(htc.n(this.x, 188));
        this.g0.clear();
        for (int i13 = 0; i13 < 4; i13++) {
            if (hwc.h(i13).o() && this.currentAccount != i13) {
                this.g0.add(Integer.valueOf(i13));
            }
        }
        Collections.sort(this.g0, new zfa((byte) 4));
        Set set = getMessagesController().A3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(pua.i(xo6.M0(2131749182, null), xo6.M0(2131749183, null), null, null, xo6.M0(2131749184, null), new gua(this, (byte) 0)));
            arrayList.add(htc.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(pua.i(xo6.a0(null, null, 2131752079, xyb.j(new StringBuilder("+"), getUserConfig().f().phone, ao8.g())), cn.R2(xo6.M0(2131752078, null), -1, 0, new fua(this, (byte) 1), null), xo6.M0(2131752076, null), new gua(this, (byte) 1), meb.k2(xo6.M0(2131752074, null)), new gua(this, (byte) 2)));
            arrayList.add(htc.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(pua.i(xo6.M0(2131742146, null), xo6.M0(2131742145, null), xo6.M0(2131742144, null), new gua(this, (byte) 3), xo6.M0(2131742143, null), new gua(this, (byte) 4)));
            arrayList.add(htc.E(null));
        }
        if (this.g0.size() > 0) {
            arrayList.add(htc.v(xo6.M0(2131745045, null)));
            for (int i14 = 0; i14 < this.g0.size(); i14++) {
                int intValue = ((Integer) this.g0.get(i14)).intValue();
                int i15 = lua.b;
                htc M6 = htc.M(lua.class);
                M6.d = i14;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(htc.E(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().r4.B0.f) {
            long f = lf5.e(this.currentAccount).f();
            if (l8c.I.o()) {
                i3 = 2131232752;
            } else {
                i3 = 2131232751;
            }
            String M0 = xo6.M0(2131742635, null);
            int i16 = c5c.d0;
            i = 1790679020;
            String str6 = M0;
            if (ConnectionsManager.getInstance(hwc.w0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = c5c.b(M0);
            }
            String str7 = str6;
            if (f > 0) {
                str2 = c.v(f, false);
            } else {
                str2 = null;
            }
            arrayList.add(nua.i(25, 0, 0, i3, str7, null, str2));
            arrayList.add(htc.E(null));
        } else {
            i = 1790679020;
        }
        arrayList.add(nua.i(1, -14899731, -15431455, 2131232727, xo6.M0(2131745047, null), xo6.M0(2131745046, null), null));
        arrayList.add(nua.i(2, -1007845, -1996271, 2131232733, xo6.M0(2131745043, null), xo6.M0(2131745042, null), null));
        arrayList.add(nua.i(3, -11154873, -14175180, 2131232748, xo6.M0(2131745024, null), xo6.M0(2131745023, null), null));
        arrayList.add(nua.i(5, -765355, -2148011, 2131232749, xo6.M0(2131745028, null), xo6.M0(2131745027, null), null));
        arrayList.add(nua.i(6, -11565578, -13276952, 2131232734, xo6.M0(2131745041, null), xo6.M0(2131745040, null), null));
        arrayList.add(nua.i(7, -14899731, -15497247, 2131232739, xo6.M0(2131745034, null), xo6.M0(2131745033, null), null));
        arrayList.add(nua.i(8, -13451058, -14836538, 2131232735, xo6.M0(2131745038, null), xo6.M0(2131745037, null), null));
        arrayList.add(nua.i(9, -881871, -1940716, 2131232746, xo6.M0(2131745026, null), xo6.M0(2131745025, null), null));
        arrayList.add(nua.i(10, -3903756, -6335009, 2131232744, xo6.M0(2131745031, null), xo6.j0(), null));
        arrayList.add(htc.E(null));
        if (!z && getMessagesController().r4.B0.f) {
            long f2 = lf5.e(this.currentAccount).f();
            if (l8c.I.o()) {
                i2 = 2131232752;
            } else {
                i2 = 2131232751;
            }
            String M02 = xo6.M0(2131742635, null);
            int i17 = c5c.d0;
            String str8 = M02;
            if (ConnectionsManager.getInstance(hwc.w0).getCurrentTime() - i <= 2419200) {
                str8 = c5c.b(M02);
            }
            String str9 = str8;
            if (f2 > 0) {
                str = c.v(f2, false);
            } else {
                str = null;
            }
            arrayList.add(nua.i(25, 0, 0, i2, str9, null, str));
            arrayList.add(htc.E(null));
        }
        if (!getMessagesController().R3()) {
            arrayList.add(nua.i(11, -4826625, -10388225, 2131232747, xo6.M0(2131743677, null), null, null));
        }
        if (getMessagesController().n5()) {
            ygb v = ygb.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = xo6.M0(2131743661, null);
            if (v.e && j > 0) {
                charSequence = djb.P0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(nua.i(12, -1071598, -1608430, 2131232750, M03, null, charSequence));
        }
        ygb v2 = ygb.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(nua.i(13, -14965523, -15431455, 2131231131, xo6.M0(2131749171, null), null, djb.P0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().R3()) {
            arrayList.add(nua.i(15, -765355, -2148011, 2131232736, xo6.M0(2131743698, null), null, null));
        }
        if (!getMessagesController().S3()) {
            boolean z2 = g41.a;
            arrayList.add(nua.i(16, -816335, -1940716, 2131232740, xo6.M0(2131745192, null), null, null));
        }
        if (((htc) y50.g(1, arrayList)).a != 7) {
            arrayList.add(htc.E(null));
        }
        arrayList.add(htc.v(xo6.M0(2131745032, null)));
        arrayList.add(nua.i(17, -1007845, -1996271, 2131232729, xo6.M0(2131753939, null), null, null));
        arrayList.add(nua.i(18, -14965523, -15431455, 2131232737, xo6.M0(2131743688, null), null, null));
        arrayList.add(nua.i(23, -3903756, -6335009, 2131232738, xo6.M0(2131743685, null), null, null));
        arrayList.add(nua.i(19, -11154873, -14175180, 2131232745, xo6.M0(2131746346, null), null, null));
        if (g41.a) {
            arrayList.add(htc.E(null));
            arrayList.add(htc.v(xo6.M0(2131745039, null)));
            arrayList.add(nua.i(20, -11154873, -14175180, 0, xo6.M0(2131751536, null), null, null));
            arrayList.add(nua.i(21, -11154873, -14175180, 0, xo6.M0(2131751537, null), null, null));
            arrayList.add(nua.i(22, -765355, -2148011, 0, xo6.M0(2131751573, null), null, null));
        }
        arrayList.add(htc.m(this.Q));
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
        pq7.v1(this.currentAccount).j0(null);
    }

    @Override
    public final lb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        boolean z;
        TLRPC.User a2 = pq7.v1(this.currentAccount).a2(Long.valueOf(hwc.h(this.currentAccount).e()));
        if (a2 == null) {
            a2 = hwc.h(this.currentAccount).f();
        }
        if (a2 == null) {
            return;
        }
        m06 m06Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = a2.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        m06Var.n(z, new fua(this, (byte) 0), new h5((byte) 6), 0);
    }

    public final void l0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        TLRPC.VideoSize z;
        this.j0 = -1;
        if (tL_error == null) {
            TLRPC.User a2 = getMessagesController().a2(Long.valueOf(getUserConfig().e()));
            if (a2 == null) {
                a2 = getUserConfig().f();
                if (a2 == null) {
                    return;
                }
                getMessagesController().n4(a2, false, false);
            } else {
                getUserConfig().v(a2);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = ok4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = ok4.y(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = ok4.z(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            a2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.s != null) {
                ok4.I(this.currentAccount);
                File M = ok4.M(y, null, true, true);
                ok4.I(this.currentAccount);
                ok4.M(this.s, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String i = xyb.i(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                wz5.z().P(i, xyb.i(sb2, y.location.local_id, "@90_90"), xz5.m(this.currentAccount, 1, a2));
            }
            if (z != null && str != null) {
                ok4.I(this.currentAccount);
                new File(str).renameTo(ok4.M(z, "mp4", true, true));
            } else if (y2 != null && this.w != null) {
                ok4.I(this.currentAccount);
                File M2 = ok4.M(y2, null, true, true);
                ok4.I(this.currentAccount);
                ok4.M(this.w, null, true, true).renameTo(M2);
            }
            getMessagesController().V0(a2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(a2);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull b2 = getMessagesController().b2(getUserConfig().e());
            if (b2 != null) {
                b2.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(b2, false);
            }
            t0(a2);
        }
        this.s = null;
        this.w = null;
        u0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(pq7.A5));
        getNotificationCenter().k(j38.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void m0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.K.m(xz5.e(fileLocation), "90_90", this.J, null);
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
            this.j0 = getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new al7(this, str, (byte) 27));
        }
        this.simpleActionBar.E().requestLayout();
    }

    public final void n0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.H0(LaunchActivity.O1, this.currentAccount, tL_attachMenuBot, null, true);
        x57 e0 = x57.e0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
        if (tL_attachMenuBots != null) {
            e0.getMessagesStorage().a.b(new ll7(e0, tL_attachMenuBots, e0.a, e0.e, (byte) 7));
        }
    }

    public final void o0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
        tLMethod_messages_toggleBotInAttachMenu.bot = pq7.v1(this.currentAccount).r1(tL_attachMenuBot.bot_id);
        tLMethod_messages_toggleBotInAttachMenu.enabled = true;
        tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new al7(this, tL_attachMenuBot, (byte) 28), 66);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        v4b v4bVar = this.simpleActionBar;
        if (v4bVar.Q) {
            if (z) {
                v4bVar.y(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        qra qraVar = this.V;
        if (qraVar != null) {
            qraVar.a();
            this.V = null;
        }
        j38 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qra qraVar2 = new qra(notificationCenter, this);
        qraVar2.b(2);
        qraVar2.b(j38.E3);
        qraVar2.b(j38.i4);
        qraVar2.b(j38.k4);
        qraVar2.b(j38.u1);
        this.V = qraVar2;
        Bundle bundle = this.arguments;
        int i = 0;
        if (bundle != null) {
            this.R = bundle.getBoolean("hasMainTabs", false);
        }
        if (this.R) {
            i = cn.M(72.0f);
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
        qra qraVar = this.V;
        if (qraVar != null) {
            qraVar.a();
            this.V = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        lf5.e(this.currentAccount).j(false);
        suc sucVar = this.c.j3;
        if (sucVar != null) {
            sucVar.O(false);
        }
    }

    public final void p0(htc htcVar) {
        Object obj = htcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
                LaunchActivity.H0(LaunchActivity.O1, this.currentAccount, tL_attachMenuBot, null, true);
            } else {
                fld.a(getParentActivity(), new vh9(this, tL_attachMenuBot, (byte) 11), null);
            }
        } else if (htcVar.J(lua.class)) {
            int i = htcVar.A;
            LaunchActivity launchActivity = LaunchActivity.O1;
            if (launchActivity != null) {
                launchActivity.P0(i);
            }
        } else if (htcVar.J(ava.class)) {
            Object obj2 = htcVar.H;
            if (obj2 instanceof p99) {
                p99 p99Var = (p99) obj2;
                hx5 parentLayout = getParentLayout();
                p99Var.b.run();
                cn.j3(parentLayout, p99Var.c);
            } else if (obj2 instanceof cq7) {
                j38.f(this.currentAccount).k(j38.e1, this.f.I, ((cq7) obj2).c);
            }
            Object obj3 = htcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (htcVar.d) {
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
                    r0(new wl6());
                    return;
                case 10:
                    r0(new LanguageSelectActivity());
                    return;
                case 11:
                    r0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    r0(new djb());
                    return;
                case 13:
                    r0(new d2c());
                    return;
                case 15:
                    r0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    g85.c1(false, km0.a(hwc.w0).b());
                    return;
                case 17:
                    showDialog(el.R(this, this.resourceProvider));
                    return;
                case 18:
                    m31.u(getParentActivity(), xo6.M0(2131743686, null));
                    return;
                case 19:
                    m31.u(getParentActivity(), xo6.M0(2131746344, null));
                    return;
                case 20:
                    ProfileActivity.J3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.J3(getParentActivity(), true);
                    return;
                case 22:
                    tk4.a();
                    return;
                case 23:
                    if (pq7.v1(this.currentAccount).A2()) {
                        i5.b(this.currentAccount);
                        return;
                    } else {
                        m31.u(getParentActivity(), xo6.M0(2131743684, null));
                        return;
                    }
                case 25:
                    r0(new ied());
                    return;
                case 29:
                    Runnable runnable = this.W;
                    if (runnable != null) {
                        runnable.run();
                    }
                    this.W = zu9.A0(this.currentAccount, true, new fz9(this, (byte) 7));
                    return;
            }
        }
    }

    public final boolean q0(htc htcVar, View view) {
        String str;
        Object obj = htcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            sz0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new fua(this, (byte) 2));
            return true;
        }
        if (htcVar.J(ava.class)) {
            Object obj2 = htcVar.H;
            if (obj2 instanceof p99) {
                str = ((p99) obj2).h;
            } else if (obj2 instanceof cq7) {
                str = ((cq7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                g76 K = g76.K(this, view);
                K.b(2131232219, xo6.M0(2131751685, null), new aha(this, str, (byte) 12), false);
                K.Z(this.c.c1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void r0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (cn.S1() && (launchActivity = LaunchActivity.O1) != null && (actionBarLayout = launchActivity.u0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.k(false, false);
            }
            ex5 ex5Var = new ex5(eVar);
            ex5Var.c = true;
            ex5Var.g = true;
            actionBarLayout.R(ex5Var);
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
        this.O.setText(uwc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(ao8.g().f("+" + user.phone));
        }
        String p = uwc.p(user);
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
            str2 = xo6.a0(null, null, 2131743656, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            tk4.g(e, true);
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
            io5 io5Var = this.r;
            if (z) {
                io5Var.setVisibility(0);
                this.n.playTogether(ObjectAnimator.ofFloat(this.r, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(io5Var, View.ALPHA, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new kua((byte) 0, this, z));
            this.n.start();
            return;
        }
        io5 io5Var2 = this.r;
        if (z) {
            io5Var2.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        io5Var2.setAlpha(0.0f);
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

    @Override
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        if (i == 0) {
            h0();
        }
    }

    public final void w0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rua.w0(boolean, boolean):void");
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
                jua juaVar = this.I;
                float f3 = -cn.M(16.0f);
                s28 s28Var = juaVar.n;
                if (s28Var != null && s28Var.c) {
                    f3 = s28Var.e.centerY();
                }
                float a = qhf.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
                float max = Math.max(height, f3);
                this.d0 = height;
                this.e0 = paddingTop;
                this.f0 = f3;
                float M = cn.M(90.0f);
                float scaleX = this.H.getScaleX() * (cn.V1(cn.M(this.I.getHiddenAvatarSizeDp()), M, a) / M);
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
                    this.L.setAlpha(qhf.a(cn.B1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
                    this.L.setScaleX(scaleX);
                    this.L.setScaleY(scaleX);
                    this.L.setTranslationX((cn.M(60.0f) * scaleX) + width);
                    this.L.setTranslationY((cn.M(60.0f) * scaleX) + f5);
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
    public final void y() {
        this.c.E0(0);
    }

    public final void y0() {
        this.O.setTextColor(getThemedColor(l8c.A6));
        this.P.setTextColor(getThemedColor(l8c.s6));
        this.d.V();
        int themedColor = getThemedColor(l8c.X5);
        if (this.S.getBackground() == null || themedColor != this.X) {
            this.X = themedColor;
            this.S.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.q1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override
    public final void K() {
    }

    @Override
    public final void a0() {
    }

    public rua() {
        this(null);
    }

    @Override
    public final void v0(float f, int i) {
    }
}
