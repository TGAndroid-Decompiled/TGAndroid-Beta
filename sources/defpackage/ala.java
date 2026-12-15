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
public final class ala extends e implements ov7, iu5, yp6, qb4 {
    public t86 E;
    public tka F;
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
    public q9d S;
    public Runnable T;
    public int U;
    public boolean V;
    public ValueAnimator W;
    public float X;
    public float Y;
    public float Z;
    public final on0 a;
    public float a0;
    public ka1 b;
    public float b0;
    public yjc c;
    public float c0;
    public jva d;
    public final ArrayList d0;
    public jva e;
    public int e0;
    public ska f;
    public int f0;
    public int g0;
    public ju5 h;
    public boolean h0;
    public AnimatorSet n;
    public gi5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public ala(Bundle bundle) {
        super(bundle);
        this.a = new on0(0, this, f73.h, 350L, false);
        this.R = 0;
        this.Z = -1.0f;
        this.d0 = new ArrayList();
        this.g0 = -1;
        this.h0 = true;
    }

    @Override
    public final n55 B() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void J(float f) {
        gi5 gi5Var = this.r;
        if (gi5Var == null) {
            return;
        }
        gi5Var.setProgress(f);
    }

    @Override
    public final void P(boolean z, boolean z2) {
        gi5 gi5Var = this.r;
        if (gi5Var == null) {
            return;
        }
        gi5Var.setProgress(0.0f);
    }

    @Override
    public final void V(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        bm.f3(new nj1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    public final void b0() {
        cva cvaVar;
        boolean z;
        int i;
        int i2;
        if (this.O && (z = (cvaVar = this.simpleActionBar).N) != this.h0) {
            this.h0 = z;
            if (z) {
                i = 2131231246;
            } else {
                i = 2131232511;
            }
            cvaVar.setBackButtonImageAnimated(i);
            cva cvaVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746142;
            }
            cvaVar2.setBackButtonContentDescription(ii6.M0(i2, null));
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
            arrayList.add(iic.F(a.getCurrentActionBarHeight()));
            ska skaVar = this.f;
            ArrayList arrayList2 = skaVar.d;
            ArrayList arrayList3 = skaVar.w;
            if (skaVar.x) {
                ArrayList arrayList4 = skaVar.r;
                int size = arrayList4.size();
                int i4 = 0;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList4.get(i5);
                    i5++;
                    int i6 = jla.b;
                    iic M = iic.M(jla.class);
                    M.m = (CharSequence) skaVar.n.get(i4);
                    M.H = (j19) obj;
                    arrayList.add(M);
                    i4++;
                }
                if (!skaVar.s.isEmpty()) {
                    arrayList.add(iic.s(ii6.M0(2131745116, null)));
                    ArrayList arrayList5 = skaVar.s;
                    int size2 = arrayList5.size();
                    while (i3 < size2) {
                        Object obj2 = arrayList5.get(i3);
                        i3++;
                        int i7 = jla.b;
                        iic M2 = iic.M(jla.class);
                        M2.m = (CharSequence) skaVar.n.get(i4);
                        M2.H = (yi7) obj2;
                        arrayList.add(M2);
                        i4++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(iic.s(ii6.M0(2131745103, null)));
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (obj3 instanceof j19) {
                        j19 j19Var = (j19) obj3;
                        String str3 = j19Var.a;
                        int i9 = jla.b;
                        iic M3 = iic.M(jla.class);
                        M3.m = str3;
                        M3.H = j19Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof yi7) {
                        yi7 yi7Var = (yi7) obj3;
                        String str4 = yi7Var.a;
                        int i10 = jla.b;
                        iic M4 = iic.M(jla.class);
                        M4.m = str4;
                        M4.H = yi7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(iic.s(ii6.M0(2131745116, null)));
                int size4 = arrayList2.size();
                while (i3 < size4) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    yi7 yi7Var2 = (yi7) obj4;
                    String str5 = yi7Var2.a;
                    int i11 = jla.b;
                    iic M5 = iic.M(jla.class);
                    M5.m = str5;
                    M5.H = yi7Var2;
                    arrayList.add(M5);
                }
                return;
            }
            return;
        }
        arrayList.add(iic.n(this.x, 188));
        this.d0.clear();
        for (int i12 = 0; i12 < 4; i12++) {
            if (glc.h(i12).o() && this.currentAccount != i12) {
                this.d0.add(Integer.valueOf(i12));
            }
        }
        Collections.sort(this.d0, new os7((byte) 29));
        Set set = getMessagesController().x3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(yka.i(ii6.M0(2131749264, null), ii6.M0(2131749265, null), null, null, ii6.M0(2131749266, null), new qka(this, (byte) 0)));
            arrayList.add(iic.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(yka.i(ii6.a0(null, null, 2131752115, l4c.k(new StringBuilder("+"), getUserConfig().f().phone, wf8.g())), bm.Q2(ii6.M0(2131752114, null), -1, 0, new pka(this, (byte) 1), null), ii6.M0(2131752112, null), new qka(this, (byte) 1), t4b.g2(ii6.M0(2131752110, null)), new qka(this, (byte) 2)));
            arrayList.add(iic.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(yka.i(ii6.M0(2131742260, null), ii6.M0(2131742259, null), ii6.M0(2131742258, null), new qka(this, (byte) 3), ii6.M0(2131742257, null), new qka(this, (byte) 4)));
            arrayList.add(iic.E(null));
        }
        if (this.d0.size() > 0) {
            arrayList.add(iic.v(ii6.M0(2131745126, null)));
            for (int i13 = 0; i13 < this.d0.size(); i13++) {
                int intValue = ((Integer) this.d0.get(i13)).intValue();
                int i14 = uka.b;
                iic M6 = iic.M(uka.class);
                M6.d = i13;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(iic.E(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().n4.w0.f) {
            c D = c.D(this.currentAccount);
            if (eyb.I.o()) {
                i2 = 2131232747;
            } else {
                i2 = 2131232746;
            }
            String M0 = ii6.M0(2131742747, null);
            int i15 = yub.a0;
            String str6 = M0;
            if (ConnectionsManager.getInstance(glc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = yub.b(M0);
            }
            String str7 = str6;
            if (D.A() > 0) {
                str2 = c.s(D.A(), false);
            } else {
                str2 = null;
            }
            arrayList.add(wka.i(25, 0, 0, i2, str7, null, str2));
            arrayList.add(iic.E(null));
        }
        arrayList.add(wka.i(1, -14899731, -15431455, 2131232722, ii6.M0(2131745128, null), ii6.M0(2131745127, null), null));
        arrayList.add(wka.i(2, -1007845, -1996271, 2131232728, ii6.M0(2131745124, null), ii6.M0(2131745123, null), null));
        arrayList.add(wka.i(3, -11154873, -14175180, 2131232743, ii6.M0(2131745105, null), ii6.M0(2131745104, null), null));
        arrayList.add(wka.i(5, -765355, -2148011, 2131232744, ii6.M0(2131745109, null), ii6.M0(2131745108, null), null));
        arrayList.add(wka.i(6, -11565578, -13276952, 2131232729, ii6.M0(2131745122, null), ii6.M0(2131745121, null), null));
        arrayList.add(wka.i(7, -14899731, -15497247, 2131232734, ii6.M0(2131745115, null), ii6.M0(2131745114, null), null));
        arrayList.add(wka.i(8, -13451058, -14836538, 2131232730, ii6.M0(2131745119, null), ii6.M0(2131745118, null), null));
        arrayList.add(wka.i(9, -881871, -1940716, 2131232741, ii6.M0(2131745107, null), ii6.M0(2131745106, null), null));
        arrayList.add(wka.i(10, -3903756, -6335009, 2131232739, ii6.M0(2131745112, null), ii6.j0(), null));
        arrayList.add(iic.E(null));
        if (!z && getMessagesController().n4.w0.f) {
            c D2 = c.D(this.currentAccount);
            if (eyb.I.o()) {
                i = 2131232747;
            } else {
                i = 2131232746;
            }
            String M02 = ii6.M0(2131742747, null);
            int i16 = yub.a0;
            String str8 = M02;
            if (ConnectionsManager.getInstance(glc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str8 = yub.b(M02);
            }
            String str9 = str8;
            if (D2.A() > 0) {
                str = c.s(D2.A(), false);
            } else {
                str = null;
            }
            arrayList.add(wka.i(25, 0, 0, i, str9, null, str));
            arrayList.add(iic.E(null));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(wka.i(11, -4826625, -10388225, 2131232742, ii6.M0(2131743787, null), null, null));
        }
        if (getMessagesController().j5()) {
            e7b v = e7b.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = ii6.M0(2131743771, null);
            if (v.e && j > 0) {
                charSequence = k9b.I0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(wka.i(12, -1071598, -1608430, 2131232745, M03, null, charSequence));
        }
        e7b v2 = e7b.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(wka.i(13, -14965523, -15431455, 2131231130, ii6.M0(2131749253, null), null, k9b.I0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(wka.i(15, -765355, -2148011, 2131232731, ii6.M0(2131743808, null), null, null));
        }
        if (!getMessagesController().O3()) {
            boolean z2 = o21.a;
            arrayList.add(wka.i(16, -816335, -1940716, 2131232735, ii6.M0(2131745273, null), null, null));
        }
        if (((iic) o40.h(1, arrayList)).a != 7) {
            arrayList.add(iic.E(null));
        }
        arrayList.add(iic.v(ii6.M0(2131745113, null)));
        arrayList.add(wka.i(17, -1007845, -1996271, 2131232724, ii6.M0(2131753971, null), null, null));
        arrayList.add(wka.i(18, -14965523, -15431455, 2131232732, ii6.M0(2131743798, null), null, null));
        arrayList.add(wka.i(23, -3903756, -6335009, 2131232733, ii6.M0(2131743795, null), null, null));
        arrayList.add(wka.i(19, -11154873, -14175180, 2131232740, ii6.M0(2131746427, null), null, null));
        if (o21.a) {
            arrayList.add(iic.E(null));
            arrayList.add(iic.v(ii6.M0(2131745120, null)));
            arrayList.add(wka.i(20, -11154873, -14175180, 0, ii6.M0(2131751572, null), null, null));
            arrayList.add(wka.i(21, -11154873, -14175180, 0, ii6.M0(2131751573, null), null, null));
            arrayList.add(wka.i(22, -765355, -2148011, 0, ii6.M0(2131751609, null), null, null));
        }
        arrayList.add(iic.m(this.N));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new ka1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.h0 = true;
        this.simpleActionBar.setTitle(ii6.M0(2131745129, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new pw8(this, (byte) 14));
        this.simpleActionBar.setBackground(null);
        iva D = this.simpleActionBar.D();
        jva a = D.a(0, 2131232512);
        a.N();
        a.E0 = new y20(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(ii6.M0(2131745476, null));
        jva a2 = D.a(1, 2131231250);
        this.e = a2;
        a2.setContentDescription(ii6.M0(2131754834, null));
        this.e.e(2, 2131232205, ii6.M0(2131748461, null));
        ska skaVar = new ska(this, this, context);
        this.f = skaVar;
        skaVar.H();
        yjc yjcVar = new yjc(this, new gr8(this, (byte) 23), new rka(this), new rka(this));
        this.c = yjcVar;
        yjcVar.setCaptureSectionsDecoratorAllowed(true);
        yjc yjcVar2 = this.c;
        yjcVar2.h3.r = false;
        yjcVar2.y1();
        this.c.setSectionsDrawBackground(true);
        oh0.i(this.c, 0, 0, bm.M(12.0f), this.f0);
        this.c.setClipToPadding(false);
        this.c.k(new ap7(this, (byte) 24));
        this.b.addView(this.c, j3f.e(-1, -1, 119));
        View view = new View(context);
        this.Q = view;
        view.setBackground(getBaseSimpleGlass().b(this.Q));
        this.b.addView(this.Q, j3f.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, j3f.e(-1, -2, 55));
        ju5 ju5Var = new ju5(0, true, true);
        this.h = ju5Var;
        ju5Var.I = true;
        ju5Var.a = this;
        ju5Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        t86 t86Var = new t86((byte) 23, context, this);
        this.E = t86Var;
        this.x.addView(t86Var, j3f.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.E.setOnClickListener(new qka(this, (byte) 5));
        t9f.a(this.E);
        this.x.addOnLayoutChangeListener(new bm1(this, (byte) 10));
        this.F = new q39(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.F.addView(this.y, j3f.e(90, 90, 51));
        ka1 ka1Var = this.b;
        ka1Var.addView(this.F, ka1Var.indexOfChild(this.c) + 1, j3f.c(-1.0f, -1));
        this.G = new ad0((ayb) null);
        mf0 mf0Var = new mf0(context);
        this.H = mf0Var;
        mf0Var.setRoundRadius(bm.M(90.0f));
        this.y.addView(this.H, j3f.c(-1.0f, -1));
        gi5 gi5Var = new gi5(this, context);
        this.r = gi5Var;
        gi5Var.setSize(bm.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, j3f.c(-1.0f, -1));
        o0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.I = frameLayout3;
        int M = bm.M(32.0f);
        int i = eyb.U6;
        ShapeDrawable H = eyb.H(M, getThemedColor(i));
        czb M2 = gzb.M(i);
        ayb resourceProvider = getResourceProvider();
        frameLayout3.setBackground(H);
        gzb.j(frameLayout3, H, M2, null, resourceProvider);
        this.I.setPadding(bm.M(2.0f), bm.M(2.0f), bm.M(2.0f), bm.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.J = frameLayout4;
        int M3 = bm.M(30.0f);
        int i2 = eyb.xi;
        ShapeDrawable H2 = eyb.H(M3, getThemedColor(i2));
        czb M4 = gzb.M(i2);
        ayb resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(H2);
        gzb.j(frameLayout4, H2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.K.setImageResource(2131231151);
        this.J.addView(this.K, j3f.e(22, 22, 17));
        this.I.addView(this.J, j3f.c(30.0f, 30));
        this.I.setPivotX(0.0f);
        this.I.setPivotY(0.0f);
        ka1 ka1Var2 = this.b;
        ka1Var2.addView(this.I, ka1Var2.indexOfChild(this.F) + 1, j3f.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 22.0f);
        this.L.setTypeface(bm.o());
        this.L.setGravity(17);
        this.L.setSingleLine();
        TextView textView2 = this.L;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView l = dt8.l(this.x, this.L, j3f.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        this.M.setGravity(17);
        this.M.setSingleLine();
        this.M.setEllipsize(truncateAt);
        TextView l2 = dt8.l(this.x, this.M, j3f.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.N = l2;
        l2.setTextSize(1, 14.0f);
        gzb.X(this.N, eyb.v6, getResourceProvider());
        this.N.setPadding(bm.M(21.0f), bm.M(10.0f), bm.M(21.0f), bm.M(10.0f));
        this.N.setGravity(17);
        TextView textView3 = this.N;
        int i3 = eyb.c6;
        gzb.R(textView3, eyb.c0(getThemedColor(i3), 2, -1), null, gzb.M(i3), getResourceProvider());
        this.N.setOnClickListener(new qka(this, (byte) 6));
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
        ka1 ka1Var3 = this.b;
        rka rkaVar = new rka(this);
        WeakHashMap weakHashMap = trc.a;
        lrc.i(ka1Var3, rkaVar);
        ka1 ka1Var4 = this.b;
        this.fragmentView = ka1Var4;
        return ka1Var4;
    }

    public final void d0() {
        mj7.s1(this.currentAccount).j0(null);
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        yjc yjcVar;
        if (i == sv7.B3) {
            n0(getUserConfig().f());
            yjc yjcVar2 = this.c;
            if (yjcVar2 != null) {
                yjcVar2.h3.O(true);
            }
        } else if (i == 2) {
            n0(getUserConfig().f());
        } else if (i == sv7.u1 && (yjcVar = this.c) != null) {
            yjcVar.h3.O(true);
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
        TLRPC.User X1 = mj7.s1(this.currentAccount).X1(Long.valueOf(glc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = glc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        ju5 ju5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        ju5Var.n(z, new pka(this, (byte) 0), new h5((byte) 6), 0);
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
            TLRPC.PhotoSize x = xf4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = xf4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = xf4.y(1000, tL_photos_photo.photo.video_sizes);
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
                xf4.H(this.currentAccount);
                File L = xf4.L(x, null, true, true);
                xf4.H(this.currentAccount);
                xf4.L(this.s, null, true, true).renameTo(L);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String k = qs9.k(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                st5.z().P(k, qs9.k(sb2, x.location.local_id, "@90_90"), tt5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                xf4.H(this.currentAccount);
                new File(str).renameTo(xf4.L(y, "mp4", true, true));
            } else if (x2 != null && this.w != null) {
                xf4.H(this.currentAccount);
                File L2 = xf4.L(x2, null, true, true);
                xf4.H(this.currentAccount);
                xf4.L(this.w, null, true, true).renameTo(L2);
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
            n0(X1);
        }
        this.s = null;
        this.w = null;
        o0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(mj7.w5));
        getNotificationCenter().k(sv7.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void g0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.H.n(tt5.e(fileLocation), "90_90", this.G, null);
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
            this.g0 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new ds7(this, str, (byte) 24));
        }
        this.simpleActionBar.D().requestLayout();
    }

    @Override
    public final zl8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final eg9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(LaunchActivity.I1, this.currentAccount, tL_attachMenuBot, null, true);
        qy6 d0 = qy6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.b(new he7(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    public final void i0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = mj7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new ds7(this, tL_attachMenuBot, (byte) 25), 66);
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
    public final n55 j() {
        return getBaseSimpleGlass().e();
    }

    public final void j0(iic iicVar) {
        Object obj = iicVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
                LaunchActivity.G0(LaunchActivity.I1, this.currentAccount, tL_attachMenuBot, null, true);
            } else {
                h8d.a(getParentActivity(), new uo9(this, tL_attachMenuBot, (byte) 8), null);
            }
        } else if (iicVar.J(uka.class)) {
            int i = iicVar.A;
            LaunchActivity launchActivity = LaunchActivity.I1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        } else if (iicVar.J(jla.class)) {
            Object obj2 = iicVar.H;
            if (obj2 instanceof j19) {
                j19 j19Var = (j19) obj2;
                gr5 parentLayout = getParentLayout();
                j19Var.b.run();
                bm.i3(parentLayout, j19Var.c);
            } else if (obj2 instanceof yi7) {
                sv7.f(this.currentAccount).k(sv7.e1, this.f.F, ((yi7) obj2).c);
            }
            Object obj3 = iicVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (iicVar.d) {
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
                    l0(new hf6());
                    return;
                case 10:
                    l0(new LanguageSelectActivity());
                    return;
                case 11:
                    l0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    l0(new k9b());
                    return;
                case 13:
                    l0(new yrb());
                    return;
                case 15:
                    l0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    u25.a1(false, zk0.a(glc.t0).b());
                    return;
                case 17:
                    showDialog(dk.R(this, this.resourceProvider));
                    return;
                case 18:
                    v11.u(getParentActivity(), ii6.M0(2131743796, null));
                    return;
                case 19:
                    v11.u(getParentActivity(), ii6.M0(2131746425, null));
                    return;
                case 20:
                    ProfileActivity.x3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.x3(getParentActivity(), true);
                    return;
                case 22:
                    cg4.a();
                    return;
                case 23:
                    if (mj7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    } else {
                        v11.u(getParentActivity(), ii6.M0(2131743794, null));
                        return;
                    }
                case 25:
                    l0(new k1d());
                    return;
                case 29:
                    Runnable runnable = this.T;
                    if (runnable != null) {
                        runnable.run();
                    }
                    this.T = im9.s0(this.currentAccount, true, new ip9(this, (byte) 8));
                    return;
            }
        }
    }

    public final boolean k0(iic iicVar, View view) {
        String str;
        Object obj = iicVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            fy0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new pka(this, (byte) 2));
            return true;
        }
        if (iicVar.J(jla.class)) {
            Object obj2 = iicVar.H;
            if (obj2 instanceof j19) {
                str = ((j19) obj2).h;
            } else if (obj2 instanceof yi7) {
                str = ((yi7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                t06 K = t06.K(this, view);
                K.b(2131232214, ii6.M0(2131751721, null), new uy9(this, str, (byte) 24), false);
                K.Z(this.c.b1(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void l0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (bm.R1() && (launchActivity = LaunchActivity.I1) != null && (actionBarLayout = launchActivity.r0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.b0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.j(false, false);
            }
            dr5 dr5Var = new dr5(eVar);
            dr5Var.c = true;
            dr5Var.g = true;
            actionBarLayout.Q(dr5Var);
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
        this.L.setText(tlc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(wf8.g().f("+" + user.phone));
        }
        String p = tlc.p(user);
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
            str2 = ii6.a0(null, null, 2131743766, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            cg4.g(e, true);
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
            gi5 gi5Var = this.r;
            if (z) {
                gi5Var.setVisibility(0);
                this.n.playTogether(ObjectAnimator.ofFloat(this.r, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(gi5Var, View.ALPHA, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new iaa((byte) 1, this, z));
            this.n.start();
            return;
        }
        gi5 gi5Var2 = this.r;
        if (z) {
            gi5Var2.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        gi5Var2.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        cva cvaVar = this.simpleActionBar;
        if (cvaVar.N) {
            if (z) {
                cvaVar.x(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        q9d q9dVar = this.S;
        if (q9dVar != null) {
            q9dVar.a();
            this.S = null;
        }
        sv7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        q9d q9dVar2 = new q9d(notificationCenter, this);
        q9dVar2.b(2);
        q9dVar2.b(sv7.B3);
        q9dVar2.b(sv7.u1);
        this.S = q9dVar2;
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
        q9d q9dVar = this.S;
        if (q9dVar != null) {
            q9dVar.a();
            this.S = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        tjc tjcVar = this.c.h3;
        if (tjcVar != null) {
            tjcVar.O(false);
        }
    }

    public final void p0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ala.p0(boolean, boolean):void");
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
                tka tkaVar = this.F;
                float f3 = -bm.M(16.0f);
                cv7 cv7Var = tkaVar.n;
                if (cv7Var != null && cv7Var.c) {
                    f3 = cv7Var.e.centerY();
                }
                float a = o4f.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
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
                    this.I.setAlpha(o4f.a(bm.A1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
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
        this.L.setTextColor(getThemedColor(eyb.A6));
        this.M.setTextColor(getThemedColor(eyb.s6));
        this.d.V();
        int themedColor = getThemedColor(eyb.X5);
        if (this.P.getBackground() == null || themedColor != this.U) {
            this.U = themedColor;
            this.P.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eyb.p1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        if (i == 0) {
            b0();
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
        this.c.D0(0);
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

    public ala() {
        this(null);
    }

    @Override
    public final void E(float f, int i) {
    }
}
