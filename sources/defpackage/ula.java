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
public final class ula extends e implements ax7, pu5, xq6, lc4 {
    public tx5 H;
    public nla I;
    public sd0 J;
    public cg0 K;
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
    public zia V;
    public int W;
    public boolean X;
    public ValueAnimator Y;
    public float Z;
    public final fo0 a;
    public float a0;
    public qa1 b;
    public float b0;
    public l8f c;
    public float c0;
    public nva d;
    public float d0;
    public nva e;
    public float e0;
    public mla f;
    public final ArrayList f0;
    public int g0;
    public qu5 h;
    public int h0;
    public int i0;
    public boolean j0;
    public AnimatorSet n;
    public qi5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public ula(Bundle bundle) {
        super(bundle);
        this.a = new fo0(0, this, i63.h, 350L, false);
        this.U = 0;
        this.b0 = -1.0f;
        this.f0 = new ArrayList();
        this.i0 = -1;
        this.j0 = true;
    }

    public static d65 h0(ula ulaVar) {
        return ulaVar.glassEngine;
    }

    @Override
    public final boolean B() {
        return false;
    }

    @Override
    public final e75 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0) {
            i0();
        }
    }

    @Override
    public final void N(float f) {
        qi5 qi5Var = this.r;
        if (qi5Var == null) {
            return;
        }
        qi5Var.setProgress(f);
    }

    @Override
    public final void W(boolean z, boolean z2) {
        qi5 qi5Var = this.r;
        if (qi5Var == null) {
            return;
        }
        qi5Var.setProgress(0.0f);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new qa1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.j0 = true;
        this.simpleActionBar.setTitle(fj6.M0(2131745018, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new sv8(this, (byte) 18));
        this.simpleActionBar.setBackground(null);
        mva E = this.simpleActionBar.E();
        nva a = E.a(0, 2131232517);
        a.O();
        a.H0 = new s30(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(fj6.M0(2131745365, null));
        nva a2 = E.a(1, 2131231253);
        this.e = a2;
        a2.setContentDescription(fj6.M0(2131754834, null));
        this.e.e(2, 2131232210, fj6.M0(2131748349, null));
        mla mlaVar = new mla(this, this, context);
        this.f = mlaVar;
        mlaVar.H();
        l8f l8fVar = new l8f(this, new ps8(this, (byte) 23), new lla(this), new lla(this));
        this.c = l8fVar;
        l8fVar.setCaptureSectionsDecoratorAllowed(true);
        l8f l8fVar2 = this.c;
        l8fVar2.j3.r = false;
        l8fVar2.z1();
        this.c.setSectionsDrawBackground(true);
        di0.i(this.c, 0, 0, nm.M(12.0f), this.h0);
        this.c.setClipToPadding(false);
        this.c.l(new xd7(this, (byte) 28));
        this.b.addView(this.c, euh.e(-1, -1, 119));
        View view = new View(context);
        this.T = view;
        view.setBackground(getBaseSimpleGlass().b(this.T));
        this.b.addView(this.T, euh.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, euh.e(-1, -2, 55));
        qu5 qu5Var = new qu5(0, true, true);
        this.h = qu5Var;
        qu5Var.L = true;
        qu5Var.a = this;
        qu5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        tx5 tx5Var = new tx5((byte) 27, context, this);
        this.H = tx5Var;
        this.x.addView(tx5Var, euh.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.H.setOnClickListener(new kla(this, (byte) 5));
        u0i.a(this.H);
        this.x.addOnLayoutChangeListener(new fm1(this, (byte) 10));
        this.I = new s49(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.I.addView(this.y, euh.e(90, 90, 51));
        qa1 qa1Var = this.b;
        qa1Var.addView(this.I, qa1Var.indexOfChild(this.c) + 1, euh.c(-1.0f, -1));
        this.J = new sd0((ule) null);
        cg0 cg0Var = new cg0(context);
        this.K = cg0Var;
        cg0Var.setRoundRadius(nm.M(90.0f));
        this.y.addView(this.K, euh.c(-1.0f, -1));
        qi5 qi5Var = new qi5(this, context);
        this.r = qi5Var;
        qi5Var.setSize(nm.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, euh.c(-1.0f, -1));
        v0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.L = frameLayout3;
        int M = nm.M(32.0f);
        int i = yle.U6;
        ShapeDrawable I = yle.I(M, getThemedColor(i));
        wme M2 = ane.M(i);
        ule resourceProvider = getResourceProvider();
        frameLayout3.setBackground(I);
        ane.j(frameLayout3, I, M2, null, resourceProvider);
        this.L.setPadding(nm.M(2.0f), nm.M(2.0f), nm.M(2.0f), nm.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        int M3 = nm.M(30.0f);
        int i2 = yle.xi;
        ShapeDrawable I2 = yle.I(M3, getThemedColor(i2));
        wme M4 = ane.M(i2);
        ule resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(I2);
        ane.j(frameLayout4, I2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.N.setImageResource(2131231152);
        this.M.addView(this.N, euh.e(22, 22, 17));
        this.L.addView(this.M, euh.c(30.0f, 30));
        this.L.setPivotX(0.0f);
        this.L.setPivotY(0.0f);
        qa1 qa1Var2 = this.b;
        qa1Var2.addView(this.L, qa1Var2.indexOfChild(this.I) + 1, euh.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setTextSize(1, 22.0f);
        this.O.setTypeface(nm.o());
        this.O.setGravity(17);
        this.O.setSingleLine();
        TextView textView2 = this.O;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView m = nu8.m(this.x, this.O, euh.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        this.P.setGravity(17);
        this.P.setSingleLine();
        this.P.setEllipsize(truncateAt);
        TextView m2 = nu8.m(this.x, this.P, euh.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.Q = m2;
        m2.setTextSize(1, 14.0f);
        ane.X(this.Q, yle.v6, getResourceProvider());
        this.Q.setPadding(nm.M(21.0f), nm.M(10.0f), nm.M(21.0f), nm.M(10.0f));
        this.Q.setGravity(17);
        TextView textView3 = this.Q;
        int i3 = yle.c6;
        ane.R(textView3, yle.d0(getThemedColor(i3), 2, -1), null, ane.M(i3), getResourceProvider());
        this.Q.setOnClickListener(new kla(this, (byte) 6));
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
        qa1 qa1Var3 = this.b;
        lla llaVar = new lla(this);
        WeakHashMap weakHashMap = cif.a;
        uhf.i(qa1Var3, llaVar);
        qa1 qa1Var4 = this.b;
        this.fragmentView = qa1Var4;
        return qa1Var4;
    }

    @Override
    public final boolean d() {
        return true;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        l8f l8fVar;
        if (i == ex7.E3) {
            u0(getUserConfig().f());
            l8f l8fVar2 = this.c;
            if (l8fVar2 != null) {
                l8fVar2.j3.O(true);
            }
        } else if (i == 2) {
            u0(getUserConfig().f());
        } else {
            if (i != ex7.i4) {
                if (i != ex7.k4) {
                    if ((i == ex7.u1 || i == ex7.W3) && (l8fVar = this.c) != null) {
                        l8fVar.j3.O(true);
                        return;
                    }
                    return;
                }
            } else if (!this.isPaused) {
                bb5.e(this.currentAccount).k(false);
            }
            l8f l8fVar3 = this.c;
            if (l8fVar3 != null) {
                l8fVar3.j3.O(true);
            }
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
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
        return this.c;
    }

    public final void i0() {
        gva gvaVar;
        boolean z;
        int i;
        int i2;
        if (this.R && (z = (gvaVar = this.simpleActionBar).Q) != this.j0) {
            this.j0 = z;
            if (z) {
                i = 2131231249;
            } else {
                i = 2131232516;
            }
            gvaVar.setBackButtonImageAnimated(i);
            gva gvaVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746031;
            }
            gvaVar2.setBackButtonContentDescription(fj6.M0(i2, null));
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
            arrayList.add(v6f.F(a.getCurrentActionBarHeight()));
            mla mlaVar = this.f;
            ArrayList arrayList2 = mlaVar.d;
            ArrayList arrayList3 = mlaVar.w;
            if (mlaVar.x) {
                ArrayList arrayList4 = mlaVar.r;
                int size = arrayList4.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList4.get(i6);
                    i6++;
                    int i7 = dma.b;
                    v6f M = v6f.M(dma.class);
                    M.m = (CharSequence) mlaVar.n.get(i5);
                    M.H = (i29) obj;
                    arrayList.add(M);
                    i5++;
                }
                if (!mlaVar.s.isEmpty()) {
                    arrayList.add(v6f.s(fj6.M0(2131745005, null)));
                    ArrayList arrayList5 = mlaVar.s;
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        int i8 = dma.b;
                        v6f M2 = v6f.M(dma.class);
                        M2.m = (CharSequence) mlaVar.n.get(i5);
                        M2.H = (zj7) obj2;
                        arrayList.add(M2);
                        i5++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(v6f.s(fj6.M0(2131744992, null)));
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (obj3 instanceof i29) {
                        i29 i29Var = (i29) obj3;
                        String str3 = i29Var.a;
                        int i10 = dma.b;
                        v6f M3 = v6f.M(dma.class);
                        M3.m = str3;
                        M3.H = i29Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof zj7) {
                        zj7 zj7Var = (zj7) obj3;
                        String str4 = zj7Var.a;
                        int i11 = dma.b;
                        v6f M4 = v6f.M(dma.class);
                        M4.m = str4;
                        M4.H = zj7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(v6f.s(fj6.M0(2131745005, null)));
                int size4 = arrayList2.size();
                while (i4 < size4) {
                    Object obj4 = arrayList2.get(i4);
                    i4++;
                    zj7 zj7Var2 = (zj7) obj4;
                    String str5 = zj7Var2.a;
                    int i12 = dma.b;
                    v6f M5 = v6f.M(dma.class);
                    M5.m = str5;
                    M5.H = zj7Var2;
                    arrayList.add(M5);
                }
                return;
            }
            return;
        }
        arrayList.add(v6f.n(this.x, 188));
        this.f0.clear();
        for (int i13 = 0; i13 < 4; i13++) {
            if (t9f.h(i13).o() && this.currentAccount != i13) {
                this.f0.add(Integer.valueOf(i13));
            }
        }
        Collections.sort(this.f0, new k3a((byte) 8));
        Set set = getMessagesController().A3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(sla.i(fj6.M0(2131749185, null), fj6.M0(2131749186, null), null, null, fj6.M0(2131749187, null), new kla(this, (byte) 0)));
            arrayList.add(v6f.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(sla.i(fj6.a0(null, null, 2131752079, mob.l(new StringBuilder("+"), getUserConfig().f().phone, kh8.g())), nm.S2(fj6.M0(2131752078, null), -1, 0, new jla(this, (byte) 1), null), fj6.M0(2131752076, null), new kla(this, (byte) 1), v4b.k2(fj6.M0(2131752074, null)), new kla(this, (byte) 2)));
            arrayList.add(v6f.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(sla.i(fj6.M0(2131742114, null), fj6.M0(2131742113, null), fj6.M0(2131742112, null), new kla(this, (byte) 3), fj6.M0(2131742111, null), new kla(this, (byte) 4)));
            arrayList.add(v6f.E(null));
        }
        if (this.f0.size() > 0) {
            arrayList.add(v6f.v(fj6.M0(2131745015, null)));
            for (int i14 = 0; i14 < this.f0.size(); i14++) {
                int intValue = ((Integer) this.f0.get(i14)).intValue();
                int i15 = ola.b;
                v6f M6 = v6f.M(ola.class);
                M6.d = i14;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(v6f.E(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().r4.D0.f) {
            long f = bb5.e(this.currentAccount).f();
            if (yle.I.o()) {
                i3 = 2131232752;
            } else {
                i3 = 2131232751;
            }
            String M0 = fj6.M0(2131742603, null);
            int i16 = pie.d0;
            i = 1790679020;
            String str6 = M0;
            if (ConnectionsManager.getInstance(t9f.w0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = pie.b(M0);
            }
            String str7 = str6;
            if (f > 0) {
                str2 = c.v(f, false);
            } else {
                str2 = null;
            }
            arrayList.add(qla.i(25, 0, 0, i3, str7, null, str2));
            arrayList.add(v6f.E(null));
        } else {
            i = 1790679020;
        }
        arrayList.add(qla.i(1, -14899731, -15431455, 2131232727, fj6.M0(2131745017, null), fj6.M0(2131745016, null), null));
        arrayList.add(qla.i(2, -1007845, -1996271, 2131232733, fj6.M0(2131745013, null), fj6.M0(2131745012, null), null));
        arrayList.add(qla.i(3, -11154873, -14175180, 2131232748, fj6.M0(2131744994, null), fj6.M0(2131744993, null), null));
        arrayList.add(qla.i(5, -765355, -2148011, 2131232749, fj6.M0(2131744998, null), fj6.M0(2131744997, null), null));
        arrayList.add(qla.i(6, -11565578, -13276952, 2131232734, fj6.M0(2131745011, null), fj6.M0(2131745010, null), null));
        arrayList.add(qla.i(7, -14899731, -15497247, 2131232739, fj6.M0(2131745004, null), fj6.M0(2131745003, null), null));
        arrayList.add(qla.i(8, -13451058, -14836538, 2131232735, fj6.M0(2131745008, null), fj6.M0(2131745007, null), null));
        arrayList.add(qla.i(9, -881871, -1940716, 2131232746, fj6.M0(2131744996, null), fj6.M0(2131744995, null), null));
        arrayList.add(qla.i(10, -3903756, -6335009, 2131232744, fj6.M0(2131745001, null), fj6.j0(), null));
        arrayList.add(v6f.E(null));
        if (!z && getMessagesController().r4.D0.f) {
            long f2 = bb5.e(this.currentAccount).f();
            if (yle.I.o()) {
                i2 = 2131232752;
            } else {
                i2 = 2131232751;
            }
            String M02 = fj6.M0(2131742603, null);
            int i17 = pie.d0;
            String str8 = M02;
            if (ConnectionsManager.getInstance(t9f.w0).getCurrentTime() - i <= 2419200) {
                str8 = pie.b(M02);
            }
            String str9 = str8;
            if (f2 > 0) {
                str = c.v(f2, false);
            } else {
                str = null;
            }
            arrayList.add(qla.i(25, 0, 0, i2, str9, null, str));
            arrayList.add(v6f.E(null));
        }
        if (!getMessagesController().R3()) {
            arrayList.add(qla.i(11, -4826625, -10388225, 2131232747, fj6.M0(2131743646, null), null, null));
        }
        if (getMessagesController().n5()) {
            h7b v = h7b.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = fj6.M0(2131743630, null);
            if (v.e && j > 0) {
                charSequence = l9b.P0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(qla.i(12, -1071598, -1608430, 2131232750, M03, null, charSequence));
        }
        h7b v2 = h7b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(qla.i(13, -14965523, -15431455, 2131231131, fj6.M0(2131749174, null), null, l9b.P0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().R3()) {
            arrayList.add(qla.i(15, -765355, -2148011, 2131232736, fj6.M0(2131743667, null), null, null));
        }
        if (!getMessagesController().S3()) {
            if (getMessagesController().r4.w.f) {
                arrayList.add(qla.i(29, -14899731, -15431455, 2131232730, pie.b(fj6.M0(2131742450, null)), null, null));
            }
            arrayList.add(qla.i(16, -816335, -1940716, 2131232740, fj6.M0(2131745162, null), null, null));
        }
        if (((v6f) h50.g(1, arrayList)).a != 7) {
            arrayList.add(v6f.E(null));
        }
        arrayList.add(v6f.v(fj6.M0(2131745002, null)));
        arrayList.add(qla.i(17, -1007845, -1996271, 2131232729, fj6.M0(2131753939, null), null, null));
        arrayList.add(qla.i(18, -14965523, -15431455, 2131232737, fj6.M0(2131743657, null), null, null));
        arrayList.add(qla.i(23, -3903756, -6335009, 2131232738, fj6.M0(2131743654, null), null, null));
        arrayList.add(qla.i(19, -11154873, -14175180, 2131232745, fj6.M0(2131746316, null), null, null));
        if (z21.a) {
            arrayList.add(v6f.E(null));
            arrayList.add(v6f.v(fj6.M0(2131745009, null)));
            arrayList.add(qla.i(20, -11154873, -14175180, 0, fj6.M0(2131751536, null), null, null));
            arrayList.add(qla.i(21, -11154873, -14175180, 0, fj6.M0(2131751537, null), null, null));
            arrayList.add(qla.i(22, -765355, -2148011, 0, fj6.M0(2131751573, null), null, null));
        }
        arrayList.add(v6f.m(this.Q));
    }

    @Override
    public final e75 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        mk7.w1(this.currentAccount).k0(null);
    }

    public final void l0() {
        boolean z;
        k2d b2 = mk7.w1(this.currentAccount).b2(Long.valueOf(t9f.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = t9f.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        qu5 qu5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        qu5Var.n(z, new jla(this, (byte) 0), new h5((byte) 6), 0);
    }

    public final void m0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        TLRPC.VideoSize z;
        this.i0 = -1;
        if (tL_error == null) {
            k2d b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                }
                getMessagesController().n4(b2, false, false);
            } else {
                getUserConfig().v(b2);
            }
            pjd pjdVar = (pjd) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = pjdVar.photo.sizes;
            TLRPC.PhotoSize y = pg4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(arrayList, 800, false, null, false);
            if (pjdVar.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = pg4.z(1000, pjdVar.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = pjdVar.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.s != null) {
                pg4.I(this.currentAccount);
                File M = pg4.M(y, null, true, true);
                pg4.I(this.currentAccount);
                pg4.M(this.s, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String k = mob.k(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                zt5.z().P(k, mob.k(sb2, y.location.local_id, "@90_90"), au5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                pg4.I(this.currentAccount);
                new File(str).renameTo(pg4.M(z, "mp4", true, true));
            } else if (y2 != null && this.w != null) {
                pg4.I(this.currentAccount);
                File M2 = pg4.M(y2, null, true, true);
                pg4.I(this.currentAccount);
                pg4.M(this.w, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().s1(arrayList2, null, false, true);
            l2d c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = pjdVar.photo;
                getMessagesStorage().r2(c2, false);
            }
            u0(b2);
        }
        this.s = null;
        this.w = null;
        v0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(mk7.A5));
        getNotificationCenter().k(ex7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void n0(g6c g6cVar, g6c g6cVar2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (g6cVar == null && g6cVar2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.K.m(au5.e(fileLocation), "90_90", this.J, null);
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
            if (g6cVar != null) {
                tLMethod.file = g6cVar;
                tLMethod.flags |= 1;
            }
            if (g6cVar2 != null) {
                tLMethod.video = g6cVar2;
                int i = tLMethod.flags;
                tLMethod.video_start_ts = d;
                tLMethod.flags = i | 6;
            }
            if (videoSize != null) {
                tLMethod.video_emoji_markup = videoSize;
                tLMethod.flags |= 16;
            }
            this.i0 = getConnectionsManager().sendRequest(tLMethod, new se7(this, str, (byte) 27));
        }
        this.simpleActionBar.E().requestLayout();
    }

    public final void o0(wrb wrbVar) {
        wrbVar.side_menu_disclaimer_needed = false;
        wrbVar.inactive = false;
        LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, wrbVar, null, true);
        zz6 e0 = zz6.e0(this.currentAccount);
        esb esbVar = e0.b;
        if (esbVar != null) {
            e0.getMessagesStorage().a.b(new ef7(e0, esbVar, e0.a, e0.e, (byte) 8));
        }
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        gva gvaVar = this.simpleActionBar;
        if (gvaVar.Q) {
            if (z) {
                gvaVar.y(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        zia ziaVar = this.V;
        if (ziaVar != null) {
            ziaVar.a();
            this.V = null;
        }
        ex7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        zia ziaVar2 = new zia(notificationCenter, this);
        ziaVar2.b(2);
        ziaVar2.b(ex7.E3);
        ziaVar2.b(ex7.i4);
        ziaVar2.b(ex7.k4);
        ziaVar2.b(ex7.u1);
        ziaVar2.b(ex7.W3);
        this.V = ziaVar2;
        Bundle bundle = this.arguments;
        int i = 0;
        if (bundle != null) {
            this.R = bundle.getBoolean("hasMainTabs", false);
        }
        if (this.R) {
            i = nm.M(72.0f);
        }
        this.h0 = i;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        zia ziaVar = this.V;
        if (ziaVar != null) {
            ziaVar.a();
            this.V = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        bb5.e(this.currentAccount).k(false);
        f8f f8fVar = this.c.j3;
        if (f8fVar != null) {
            f8fVar.O(false);
        }
    }

    @Override
    public final void p(g6c g6cVar, g6c g6cVar2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        nm.h3(new lj1(this, g6cVar, g6cVar2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    public final void p0(wrb wrbVar) {
        ?? tLMethod = new TLMethod();
        tLMethod.bot = mk7.w1(this.currentAccount).s1(wrbVar.bot_id);
        tLMethod.enabled = true;
        tLMethod.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod, new se7(this, wrbVar, (byte) 28), 66);
    }

    public final void q0(v6f v6fVar) {
        Object obj = v6fVar.H;
        if (obj instanceof asb) {
            wrb wrbVar = (wrb) obj;
            if (!wrbVar.inactive && !wrbVar.side_menu_disclaimer_needed) {
                LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, wrbVar, null, true);
            } else {
                cc7.S(getParentActivity(), new yn9(this, wrbVar, (byte) 9), null);
            }
        } else if (v6fVar.J(ola.class)) {
            int i = v6fVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
            }
        } else if (v6fVar.J(dma.class)) {
            Object obj2 = v6fVar.H;
            if (obj2 instanceof i29) {
                i29 i29Var = (i29) obj2;
                lr5 parentLayout = getParentLayout();
                i29Var.b.run();
                nm.k3(parentLayout, i29Var.c);
            } else if (obj2 instanceof zj7) {
                ex7.f(this.currentAccount).k(ex7.e1, this.f.I, ((zj7) obj2).c);
            }
            Object obj3 = v6fVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (v6fVar.d) {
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
                    s0(new of6());
                    return;
                case 10:
                    s0(new LanguageSelectActivity());
                    return;
                case 11:
                    s0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    s0(new l9b());
                    return;
                case 13:
                    s0(new wfe());
                    return;
                case 15:
                    s0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    a45.c1(false, ml0.a(t9f.w0).b());
                    return;
                case 17:
                    showDialog(qk.R(this, this.resourceProvider));
                    return;
                case 18:
                    f21.u(getParentActivity(), fj6.M0(2131743655, null));
                    return;
                case 19:
                    f21.u(getParentActivity(), fj6.M0(2131746314, null));
                    return;
                case 20:
                    ProfileActivity.J3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.J3(getParentActivity(), true);
                    return;
                case 22:
                    ug4.a();
                    return;
                case 23:
                    if (mk7.w1(this.currentAccount).B2()) {
                        csg.b(this.currentAccount);
                        return;
                    } else {
                        f21.u(getParentActivity(), fj6.M0(2131743653, null));
                        return;
                    }
                case 25:
                    s0(new wrf());
                    return;
                case 29:
                    int i2 = this.currentAccount;
                    ArrayList arrayList = hn9.T;
                    h7b.v(i2, false).U();
                    hn9 hn9Var = new hn9(i2, t9f.h(i2).e());
                    hn9Var.e = true;
                    s0(hn9Var);
                    return;
            }
        }
    }

    public final boolean r0(v6f v6fVar, View view) {
        String str;
        Object obj = v6fVar.H;
        if (obj instanceof asb) {
            ny0.l(this.currentAccount, ((wrb) obj).bot_id, new jla(this, (byte) 2));
            return true;
        }
        if (v6fVar.J(dma.class)) {
            Object obj2 = v6fVar.H;
            if (obj2 instanceof i29) {
                str = ((i29) obj2).h;
            } else if (obj2 instanceof zj7) {
                str = ((zj7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                h16 K = h16.K(this, view);
                K.b(2131232219, fj6.M0(2131751685, null), new t8a(this, str, (byte) 12), false);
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
        if (nm.S1() && (launchActivity = LaunchActivity.N1) != null && (actionBarLayout = launchActivity.u0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.k(false, false);
            }
            ir5 ir5Var = new ir5(eVar);
            ir5Var.c = true;
            ir5Var.g = true;
            actionBarLayout.R(ir5Var);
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

    public final void u0(k2d k2dVar) {
        String str;
        if (this.K == null || this.i0 != -1) {
            return;
        }
        this.J.p(k2dVar);
        this.K.g(k2dVar, this.J);
        this.O.setText(faf.r(k2dVar));
        StringBuilder sb = new StringBuilder();
        if (k2dVar != null) {
            sb.append(kh8.g().f("+" + k2dVar.phone));
        }
        String p = faf.p(k2dVar);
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
            str2 = fj6.a0(null, null, 2131743625, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            ug4.g(e, true);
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
            qi5 qi5Var = this.r;
            if (z) {
                qi5Var.setVisibility(0);
                this.n.playTogether(ObjectAnimator.ofFloat(this.r, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(qi5Var, View.ALPHA, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new wl4(this, z, (byte) 29));
            this.n.start();
            return;
        }
        qi5 qi5Var2 = this.r;
        if (z) {
            qi5Var2.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        qi5Var2.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void w0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ula.w0(boolean, boolean):void");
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
                nla nlaVar = this.I;
                float f3 = -nm.M(16.0f);
                ow7 ow7Var = nlaVar.n;
                if (ow7Var != null && ow7Var.c) {
                    f3 = ow7Var.e.centerY();
                }
                float a = mvh.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
                float max = Math.max(height, f3);
                this.c0 = height;
                this.d0 = paddingTop;
                this.e0 = f3;
                float M = nm.M(90.0f);
                float scaleX = this.H.getScaleX() * (nm.V1(nm.M(this.I.getHiddenAvatarSizeDp()), M, a) / M);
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
                    this.L.setAlpha(mvh.a(nm.B1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
                    this.L.setScaleX(scaleX);
                    this.L.setScaleY(scaleX);
                    this.L.setTranslationX((nm.M(60.0f) * scaleX) + width);
                    this.L.setTranslationY((nm.M(60.0f) * scaleX) + f5);
                    this.I.setHideProgress(1.0f - a);
                }
            } else if (this.b0 != 0.0f) {
                this.b0 = 0.0f;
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
        this.O.setTextColor(getThemedColor(yle.A6));
        this.P.setTextColor(getThemedColor(yle.s6));
        this.d.W();
        int themedColor = getThemedColor(yle.X5);
        if (this.S.getBackground() == null || themedColor != this.W) {
            this.W = themedColor;
            this.S.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override
    public final void L() {
    }

    @Override
    public final void c0() {
    }

    public ula() {
        this(null);
    }

    @Override
    public final void V(float f, int i) {
    }
}
