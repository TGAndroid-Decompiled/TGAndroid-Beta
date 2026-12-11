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
public final class mja extends e implements nu7, kt5, ap6, za4 {
    public u76 E;
    public fja F;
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
    public k7d S;
    public Runnable T;
    public int U;
    public boolean V;
    public ValueAnimator W;
    public float X;
    public float Y;
    public float Z;
    public final on0 a;
    public float a0;
    public ha1 b;
    public float b0;
    public whc c;
    public float c0;
    public xta d;
    public final ArrayList d0;
    public xta e;
    public int e0;
    public eja f;
    public int f0;
    public int g0;
    public lt5 h;
    public boolean h0;
    public AnimatorSet n;
    public ih5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public mja(Bundle bundle) {
        super(bundle);
        this.a = new on0(0, this, r63.h, 350L, false);
        this.R = 0;
        this.Z = -1.0f;
        this.d0 = new ArrayList();
        this.g0 = -1;
        this.h0 = true;
    }

    public static y35 a0(mja mjaVar) {
        return mjaVar.glassEngine;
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
        am.f3(new kj1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    public final void b0() {
        qta qtaVar;
        boolean z;
        int i;
        int i2;
        if (this.O && (z = (qtaVar = this.simpleActionBar).N) != this.h0) {
            this.h0 = z;
            if (z) {
                i = 2131231246;
            } else {
                i = 2131232511;
            }
            qtaVar.setBackButtonImageAnimated(i);
            qta qtaVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746158;
            }
            qtaVar2.setBackButtonContentDescription(jh6.M0(i2, null));
        }
    }

    public final void c0(ArrayList arrayList) {
        boolean z;
        CharSequence charSequence;
        int i;
        String str;
        int i2;
        String str2;
        int i3 = 0;
        if (this.d.x()) {
            arrayList.add(ggc.E(a.getCurrentActionBarHeight()));
            eja ejaVar = this.f;
            ArrayList arrayList2 = ejaVar.d;
            ArrayList arrayList3 = ejaVar.w;
            if (ejaVar.x) {
                ArrayList arrayList4 = ejaVar.r;
                int size = arrayList4.size();
                int i4 = 0;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList4.get(i5);
                    i5++;
                    int i6 = vja.b;
                    ggc L = ggc.L(vja.class);
                    L.m = (CharSequence) ejaVar.n.get(i4);
                    L.H = (d09) obj;
                    arrayList.add(L);
                    i4++;
                }
                if (!ejaVar.s.isEmpty()) {
                    arrayList.add(ggc.s(jh6.M0(2131745132, null)));
                    ArrayList arrayList5 = ejaVar.s;
                    int size2 = arrayList5.size();
                    while (i3 < size2) {
                        Object obj2 = arrayList5.get(i3);
                        i3++;
                        int i7 = vja.b;
                        ggc L2 = ggc.L(vja.class);
                        L2.m = (CharSequence) ejaVar.n.get(i4);
                        L2.H = (xh7) obj2;
                        arrayList.add(L2);
                        i4++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(ggc.s(jh6.M0(2131745119, null)));
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (obj3 instanceof d09) {
                        d09 d09Var = (d09) obj3;
                        String str3 = d09Var.a;
                        int i9 = vja.b;
                        ggc L3 = ggc.L(vja.class);
                        L3.m = str3;
                        L3.H = d09Var;
                        arrayList.add(L3);
                    } else if (obj3 instanceof xh7) {
                        xh7 xh7Var = (xh7) obj3;
                        String str4 = xh7Var.a;
                        int i10 = vja.b;
                        ggc L4 = ggc.L(vja.class);
                        L4.m = str4;
                        L4.H = xh7Var;
                        arrayList.add(L4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(ggc.s(jh6.M0(2131745132, null)));
                int size4 = arrayList2.size();
                while (i3 < size4) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    xh7 xh7Var2 = (xh7) obj4;
                    String str5 = xh7Var2.a;
                    int i11 = vja.b;
                    ggc L5 = ggc.L(vja.class);
                    L5.m = str5;
                    L5.H = xh7Var2;
                    arrayList.add(L5);
                }
                return;
            }
            return;
        }
        arrayList.add(ggc.n(this.x, 188));
        this.d0.clear();
        for (int i12 = 0; i12 < 4; i12++) {
            if (djc.h(i12).o() && this.currentAccount != i12) {
                this.d0.add(Integer.valueOf(i12));
            }
        }
        Collections.sort(this.d0, new or7((byte) 29));
        Set set = getMessagesController().x3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(kja.i(jh6.M0(2131749273, null), jh6.M0(2131749274, null), null, null, jh6.M0(2131749275, null), new cja(this, (byte) 0)));
            arrayList.add(ggc.D(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(kja.i(jh6.a0(null, null, 2131752115, gwb.k(new StringBuilder("+"), getUserConfig().f().phone, qe8.g())), am.Q2(jh6.M0(2131752114, null), -1, 0, new bja(this, (byte) 1), null), jh6.M0(2131752112, null), new cja(this, (byte) 1), d3b.h2(jh6.M0(2131752110, null)), new cja(this, (byte) 2)));
            arrayList.add(ggc.D(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(kja.i(jh6.M0(2131742280, null), jh6.M0(2131742279, null), jh6.M0(2131742278, null), new cja(this, (byte) 3), jh6.M0(2131742277, null), new cja(this, (byte) 4)));
            arrayList.add(ggc.D(null));
        }
        if (this.d0.size() > 0) {
            arrayList.add(ggc.v(jh6.M0(2131745142, null)));
            for (int i13 = 0; i13 < this.d0.size(); i13++) {
                int intValue = ((Integer) this.d0.get(i13)).intValue();
                int i14 = gja.b;
                ggc L6 = ggc.L(gja.class);
                L6.d = i13;
                L6.A = intValue;
                arrayList.add(L6);
            }
            arrayList.add(ggc.D(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().n4.w0.f) {
            c D = c.D(this.currentAccount);
            if (jwb.I.o()) {
                i2 = 2131232747;
            } else {
                i2 = 2131232746;
            }
            String M0 = jh6.M0(2131742764, null);
            int i15 = btb.a0;
            String str6 = M0;
            if (ConnectionsManager.getInstance(djc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = btb.b(M0);
            }
            String str7 = str6;
            if (D.A() > 0) {
                str2 = c.s(D.A(), false);
            } else {
                str2 = null;
            }
            arrayList.add(ija.i(25, 0, 0, i2, str7, null, str2));
            arrayList.add(ggc.D(null));
        }
        arrayList.add(ija.i(1, -14899731, -15431455, 2131232722, jh6.M0(2131745144, null), jh6.M0(2131745143, null), null));
        arrayList.add(ija.i(2, -1007845, -1996271, 2131232728, jh6.M0(2131745140, null), jh6.M0(2131745139, null), null));
        arrayList.add(ija.i(3, -11154873, -14175180, 2131232743, jh6.M0(2131745121, null), jh6.M0(2131745120, null), null));
        arrayList.add(ija.i(5, -765355, -2148011, 2131232744, jh6.M0(2131745125, null), jh6.M0(2131745124, null), null));
        arrayList.add(ija.i(6, -11565578, -13276952, 2131232729, jh6.M0(2131745138, null), jh6.M0(2131745137, null), null));
        arrayList.add(ija.i(7, -14899731, -15497247, 2131232734, jh6.M0(2131745131, null), jh6.M0(2131745130, null), null));
        arrayList.add(ija.i(8, -13451058, -14836538, 2131232730, jh6.M0(2131745135, null), jh6.M0(2131745134, null), null));
        arrayList.add(ija.i(9, -881871, -1940716, 2131232741, jh6.M0(2131745123, null), jh6.M0(2131745122, null), null));
        arrayList.add(ija.i(10, -3903756, -6335009, 2131232739, jh6.M0(2131745128, null), jh6.j0(), null));
        arrayList.add(ggc.D(null));
        if (!z && getMessagesController().n4.w0.f) {
            c D2 = c.D(this.currentAccount);
            if (jwb.I.o()) {
                i = 2131232747;
            } else {
                i = 2131232746;
            }
            String M02 = jh6.M0(2131742764, null);
            int i16 = btb.a0;
            String str8 = M02;
            if (ConnectionsManager.getInstance(djc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str8 = btb.b(M02);
            }
            String str9 = str8;
            if (D2.A() > 0) {
                str = c.s(D2.A(), false);
            } else {
                str = null;
            }
            arrayList.add(ija.i(25, 0, 0, i, str9, null, str));
            arrayList.add(ggc.D(null));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(ija.i(11, -4826625, -10388225, 2131232742, jh6.M0(2131743803, null), null, null));
        }
        if (getMessagesController().j5()) {
            o5b v = o5b.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = jh6.M0(2131743787, null);
            if (v.e && j > 0) {
                charSequence = t7b.I0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(ija.i(12, -1071598, -1608430, 2131232745, M03, null, charSequence));
        }
        o5b v2 = o5b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(ija.i(13, -14965523, -15431455, 2131231130, jh6.M0(2131749262, null), null, t7b.I0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(ija.i(15, -765355, -2148011, 2131232731, jh6.M0(2131743824, null), null, null));
        }
        if (!getMessagesController().O3()) {
            boolean z2 = o21.a;
            arrayList.add(ija.i(16, -816335, -1940716, 2131232735, jh6.M0(2131745289, null), null, null));
        }
        if (((ggc) j10.g(1, arrayList)).a != 7) {
            arrayList.add(ggc.D(null));
        }
        arrayList.add(ggc.v(jh6.M0(2131745129, null)));
        arrayList.add(ija.i(17, -1007845, -1996271, 2131232724, jh6.M0(2131753971, null), null, null));
        arrayList.add(ija.i(18, -14965523, -15431455, 2131232732, jh6.M0(2131743814, null), null, null));
        arrayList.add(ija.i(23, -3903756, -6335009, 2131232733, jh6.M0(2131743811, null), null, null));
        arrayList.add(ija.i(19, -11154873, -14175180, 2131232740, jh6.M0(2131746443, null), null, null));
        if (o21.a) {
            arrayList.add(ggc.D(null));
            arrayList.add(ggc.v(jh6.M0(2131745136, null)));
            arrayList.add(ija.i(20, -11154873, -14175180, 0, jh6.M0(2131751572, null), null, null));
            arrayList.add(ija.i(21, -11154873, -14175180, 0, jh6.M0(2131751573, null), null, null));
            arrayList.add(ija.i(22, -765355, -2148011, 0, jh6.M0(2131751609, null), null, null));
        }
        arrayList.add(ggc.m(this.N));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new ha1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.h0 = true;
        this.simpleActionBar.setTitle(jh6.M0(2131745145, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new mv8(this, (byte) 14));
        this.simpleActionBar.setBackground(null);
        wta D = this.simpleActionBar.D();
        xta a = D.a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(jh6.M0(2131745492, null));
        xta a2 = D.a(1, 2131231250);
        this.e = a2;
        a2.setContentDescription(jh6.M0(2131754834, null));
        this.e.e(2, 2131232205, jh6.M0(2131748470, null));
        eja ejaVar = new eja(this, this, context);
        this.f = ejaVar;
        ejaVar.H();
        whc whcVar = new whc(this, new cq8(this, (byte) 23), new dja(this), new dja(this));
        this.c = whcVar;
        whcVar.setCaptureSectionsDecoratorAllowed(true);
        whc whcVar2 = this.c;
        whcVar2.h3.r = false;
        whcVar2.y1();
        this.c.setSectionsDrawBackground(true);
        oh0.i(this.c, 0, 0, am.M(12.0f), this.f0);
        this.c.setClipToPadding(false);
        this.c.j(new ao7(this, (byte) 24));
        this.b.addView(this.c, b1f.e(-1, -1, 119));
        View view = new View(context);
        this.Q = view;
        view.setBackground(getBaseSimpleGlass().b(this.Q));
        this.b.addView(this.Q, b1f.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, b1f.e(-1, -2, 55));
        lt5 lt5Var = new lt5(0, true, true);
        this.h = lt5Var;
        lt5Var.I = true;
        lt5Var.a = this;
        lt5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        u76 u76Var = new u76((byte) 23, context, this);
        this.E = u76Var;
        this.x.addView(u76Var, b1f.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.E.setOnClickListener(new cja(this, (byte) 5));
        n7f.a(this.E);
        this.x.addOnLayoutChangeListener(new yl1(this, (byte) 11));
        this.F = new j29(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.F.addView(this.y, b1f.e(90, 90, 51));
        ha1 ha1Var = this.b;
        ha1Var.addView(this.F, ha1Var.indexOfChild(this.c) + 1, b1f.c(-1.0f, -1));
        this.G = new zc0((ewb) null);
        lf0 lf0Var = new lf0(context);
        this.H = lf0Var;
        lf0Var.setRoundRadius(am.M(90.0f));
        this.y.addView(this.H, b1f.c(-1.0f, -1));
        ih5 ih5Var = new ih5(this, context);
        this.r = ih5Var;
        ih5Var.setSize(am.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, b1f.c(-1.0f, -1));
        o0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.I = frameLayout3;
        int M = am.M(32.0f);
        int i = jwb.a7;
        ShapeDrawable K = jwb.K(M, getThemedColor(i));
        dxb M2 = hxb.M(i);
        ewb resourceProvider = getResourceProvider();
        frameLayout3.setBackground(K);
        hxb.j(frameLayout3, K, M2, null, resourceProvider);
        this.I.setPadding(am.M(2.0f), am.M(2.0f), am.M(2.0f), am.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.J = frameLayout4;
        int M3 = am.M(30.0f);
        int i2 = jwb.Di;
        ShapeDrawable K2 = jwb.K(M3, getThemedColor(i2));
        dxb M4 = hxb.M(i2);
        ewb resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(K2);
        hxb.j(frameLayout4, K2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.K.setImageResource(2131231151);
        this.J.addView(this.K, b1f.e(22, 22, 17));
        this.I.addView(this.J, b1f.c(30.0f, 30));
        this.I.setPivotX(0.0f);
        this.I.setPivotY(0.0f);
        ha1 ha1Var2 = this.b;
        ha1Var2.addView(this.I, ha1Var2.indexOfChild(this.F) + 1, b1f.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 22.0f);
        this.L.setTypeface(am.o());
        this.L.setGravity(17);
        this.L.setSingleLine();
        TextView textView2 = this.L;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView l = zr8.l(this.x, this.L, b1f.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        this.M.setGravity(17);
        this.M.setSingleLine();
        this.M.setEllipsize(truncateAt);
        TextView l2 = zr8.l(this.x, this.M, b1f.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.N = l2;
        l2.setTextSize(1, 14.0f);
        hxb.X(this.N, jwb.B6, getResourceProvider());
        this.N.setPadding(am.M(21.0f), am.M(10.0f), am.M(21.0f), am.M(10.0f));
        this.N.setGravity(17);
        TextView textView3 = this.N;
        int i3 = jwb.i6;
        hxb.R(textView3, jwb.f0(getThemedColor(i3), 2, -1), null, hxb.M(i3), getResourceProvider());
        this.N.setOnClickListener(new cja(this, (byte) 6));
        this.P = new View(context);
        p0(true, false);
        this.c.h3.O(false);
        n0(getUserConfig().f());
        r0();
        b0();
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
        dja djaVar = new dja(this);
        WeakHashMap weakHashMap = qpc.a;
        ipc.i(ha1Var3, djaVar);
        ha1 ha1Var4 = this.b;
        this.fragmentView = ha1Var4;
        return ha1Var4;
    }

    public final void d0() {
        li7.s1(this.currentAccount).j0(null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        whc whcVar;
        if (i == ru7.B3) {
            n0(getUserConfig().f());
            whc whcVar2 = this.c;
            if (whcVar2 != null) {
                whcVar2.h3.O(true);
            }
        } else if (i == 2) {
            n0(getUserConfig().f());
        } else if (i == ru7.u1 && (whcVar = this.c) != null) {
            whcVar.h3.O(true);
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

    public final void e0() {
        boolean z;
        TLRPC.User X1 = li7.s1(this.currentAccount).X1(Long.valueOf(djc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = djc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        lt5 lt5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        lt5Var.n(z, new bja(this, (byte) 0), new h5((byte) 6), 0);
    }

    public final void f0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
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
            TLRPC.PhotoSize x = gf4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = gf4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = gf4.y(1000, tL_photos_photo.photo.video_sizes);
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
                gf4.H(this.currentAccount);
                File L = gf4.L(x, null, true, true);
                gf4.H(this.currentAccount);
                gf4.L(this.s, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String l = gp9.l(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                us5.z().P(l, gp9.l(sb2, x.location.local_id, "@90_90"), vs5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                gf4.H(this.currentAccount);
                new File(str).renameTo(gf4.L(y, "mp4", true, true));
            } else if (x2 != null && this.w != null) {
                gf4.H(this.currentAccount);
                File L2 = gf4.L(x2, null, true, true);
                gf4.H(this.currentAccount);
                gf4.L(this.w, null, true, true).renameTo(L2);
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
            n0(X1);
        }
        this.s = null;
        this.w = null;
        o0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(li7.w5));
        getNotificationCenter().k(ru7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void g0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.H.n(vs5.e(fileLocation), "90_90", this.G, null);
            o0(true, false);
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
            this.g0 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new dr7(this, str, (byte) 24));
        }
        this.simpleActionBar.D().requestLayout();
    }

    @Override
    public final vk8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final ye9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(LaunchActivity.I1, this.currentAccount, tL_attachMenuBot, null, true);
        rx6 d0 = rx6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new gd7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void i0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = li7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new dr7(this, tL_attachMenuBot, (byte) 25), 66);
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

    public final void j0(ggc ggcVar) {
        Object obj = ggcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
                LaunchActivity.G0(LaunchActivity.I1, this.currentAccount, tL_attachMenuBot, null, true);
            } else {
                b6d.a(getParentActivity(), new yn9(this, tL_attachMenuBot, (byte) 7), null);
            }
        } else if (ggcVar.I(gja.class)) {
            int i = ggcVar.A;
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        } else if (ggcVar.I(vja.class)) {
            Object obj2 = ggcVar.H;
            if (obj2 instanceof d09) {
                d09 d09Var = (d09) obj2;
                iq5 parentLayout = getParentLayout();
                d09Var.b.run();
                am.i3(parentLayout, d09Var.c);
            } else if (obj2 instanceof xh7) {
                ru7.f(this.currentAccount).k(ru7.e1, this.f.F, ((xh7) obj2).c);
            }
            Object obj3 = ggcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (ggcVar.d) {
                case 1:
                    l0(new UserInfoActivity());
                    return;
                case 2:
                    l0(new ThemeActivity(0));
                    return;
                case 3:
                    l0(new PrivacySettingsActivity());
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
                    l0(new NotificationsSettingsActivity());
                    return;
                case 6:
                    l0(new DataSettingsActivity());
                    return;
                case 7:
                    l0(new FiltersSetupActivity());
                    return;
                case 8:
                    l0(new SessionsActivity(0));
                    return;
                case 9:
                    l0(new ie6());
                    return;
                case 10:
                    l0(new LanguageSelectActivity());
                    return;
                case 11:
                    l0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    l0(new t7b());
                    return;
                case 13:
                    l0(new cqb());
                    return;
                case 15:
                    l0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    d25.a1(false, zk0.a(djc.t0).b());
                    return;
                case 17:
                    showDialog(ck.R(this, this.resourceProvider));
                    return;
                case 18:
                    v11.u(getParentActivity(), jh6.M0(2131743812, null));
                    return;
                case 19:
                    v11.u(getParentActivity(), jh6.M0(2131746441, null));
                    return;
                case 20:
                    ProfileActivity.x3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.x3(getParentActivity(), true);
                    return;
                case 22:
                    lf4.a();
                    return;
                case 23:
                    if (li7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    } else {
                        v11.u(getParentActivity(), jh6.M0(2131743810, null));
                        return;
                    }
                case 25:
                    l0(new hzc());
                    return;
                case 29:
                    Runnable runnable = this.T;
                    if (runnable != null) {
                        runnable.run();
                    }
                    this.T = bl9.t0(this.currentAccount, true, new ox9(this, (byte) 6));
                    return;
            }
        }
    }

    public final boolean k0(ggc ggcVar, View view) {
        String str;
        Object obj = ggcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            fy0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new bja(this, (byte) 2));
            return true;
        }
        if (ggcVar.I(vja.class)) {
            Object obj2 = ggcVar.H;
            if (obj2 instanceof d09) {
                str = ((d09) obj2).h;
            } else if (obj2 instanceof xh7) {
                str = ((xh7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                uz5 K = uz5.K(this, view);
                K.b(2131232214, jh6.M0(2131751721, null), new nx9(this, str, (byte) 23), false);
                K.Z(this.c.a1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void l0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (am.R1() && (launchActivity = LaunchActivity.I1) != null && (actionBarLayout = launchActivity.r0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.b0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.j(false, false);
            }
            fq5 fq5Var = new fq5(eVar);
            fq5Var.c = true;
            fq5Var.g = true;
            actionBarLayout.Q(fq5Var);
            return;
        }
        presentFragment(eVar);
    }

    public final void m0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.Q;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void n0(TLRPC.User user) {
        String str;
        if (this.H == null || this.g0 != -1) {
            return;
        }
        this.G.q(user);
        this.H.g(user, this.G);
        this.L.setText(rjc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(qe8.g().f("+" + user.phone));
        }
        String p = rjc.p(user);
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
            str2 = jh6.a0(null, null, 2131743782, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            lf4.g(e, true);
        }
        textView.setText(str2);
    }

    public final void o0(boolean z, boolean z2) {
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
            this.n.addListener(new z8a((byte) 1, this, z));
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

    @Override
    public final boolean onBackPressed(boolean z) {
        qta qtaVar = this.simpleActionBar;
        if (qtaVar.N) {
            if (z) {
                qtaVar.x(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        k7d k7dVar = this.S;
        if (k7dVar != null) {
            k7dVar.a();
            this.S = null;
        }
        ru7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        k7d k7dVar2 = new k7d(notificationCenter, this);
        k7dVar2.b(2);
        k7dVar2.b(ru7.B3);
        k7dVar2.b(ru7.u1);
        this.S = k7dVar2;
        Bundle bundle = this.arguments;
        int i = 0;
        if (bundle != null) {
            this.O = bundle.getBoolean("hasMainTabs", false);
        }
        if (this.O) {
            i = am.M(72.0f);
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
        k7d k7dVar = this.S;
        if (k7dVar != null) {
            k7dVar.a();
            this.S = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        rhc rhcVar = this.c.h3;
        if (rhcVar != null) {
            rhcVar.O(false);
        }
    }

    public final void p0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mja.p0(boolean, boolean):void");
    }

    @Override
    public final void q(int i, float f, float f2, ab4 ab4Var) {
        if (i == 0) {
            b0();
        }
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
                fja fjaVar = this.F;
                float f3 = -am.M(16.0f);
                cu7 cu7Var = fjaVar.n;
                if (cu7Var != null && cu7Var.c) {
                    f3 = cu7Var.e.centerY();
                }
                float a = i2f.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
                float max = Math.max(height, f3);
                this.a0 = height;
                this.b0 = paddingTop;
                this.c0 = f3;
                float M = am.M(90.0f);
                float scaleX = this.E.getScaleX() * (am.U1(am.M(this.F.getHiddenAvatarSizeDp()), M, a) / M);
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
                    this.I.setAlpha(i2f.a(am.A1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
                    this.I.setScaleX(scaleX);
                    this.I.setScaleY(scaleX);
                    this.I.setTranslationX((am.M(60.0f) * scaleX) + width);
                    this.I.setTranslationY((am.M(60.0f) * scaleX) + f5);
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
        this.L.setTextColor(getThemedColor(jwb.G6));
        this.M.setTextColor(getThemedColor(jwb.y6));
        this.d.V();
        int themedColor = getThemedColor(jwb.d6);
        if (this.P.getBackground() == null || themedColor != this.U) {
            this.U = themedColor;
            this.P.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.r1(0.0f, themedColor), themedColor}));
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
    public final void w() {
        this.c.C0(0);
    }

    @Override
    public final boolean y() {
        return false;
    }

    @Override
    public final void G() {
    }

    @Override
    public final void U() {
    }

    public mja() {
        this(null);
    }

    @Override
    public final void I(float f, int i) {
    }
}
