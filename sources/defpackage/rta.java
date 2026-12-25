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
public final class rta extends e implements r28, h06, ow6, fg4 {
    public ff6 H;
    public jta I;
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
    public qqa V;
    public int W;
    public boolean X;
    public ValueAnimator Y;
    public float Z;
    public final ep0 a;
    public float a0;
    public yb1 b;
    public float b0;
    public ptc c;
    public float c0;
    public c4b d;
    public float d0;
    public c4b e;
    public float e0;
    public ita f;
    public final ArrayList f0;
    public int g0;
    public i06 h;
    public int h0;
    public int i0;
    public boolean j0;
    public AnimatorSet n;
    public eo5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public rta(Bundle bundle) {
        super(bundle);
        this.a = new ep0(0, this, k93.h, 350L, false);
        this.U = 0;
        this.b0 = -1.0f;
        this.f0 = new ArrayList();
        this.i0 = -1;
        this.j0 = true;
    }

    @Override
    public final boolean C() {
        return false;
    }

    @Override
    public final jb5 F() {
        return getBaseSimpleGlass().f();
    }

    @Override
    public final void M(float f) {
        eo5 eo5Var = this.r;
        if (eo5Var == null) {
            return;
        }
        eo5Var.setProgress(f);
    }

    @Override
    public final void U(boolean z, boolean z2) {
        eo5 eo5Var = this.r;
        if (eo5Var == null) {
            return;
        }
        eo5Var.setProgress(0.0f);
    }

    @Override
    public final void b0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        cn.g3(new el1(this, inputFile, inputFile2, videoSize, photoSize2, photoSize, d, str, (byte) 6));
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new yb1((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231249);
        this.j0 = true;
        this.simpleActionBar.setTitle(uo6.M0(2131745051, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new y39(this, (byte) 14));
        this.simpleActionBar.setBackground(null);
        b4b F = this.simpleActionBar.F();
        c4b a = F.a(0, 2131232517);
        a.N();
        a.H0 = new j40(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(uo6.M0(2131745398, null));
        c4b a2 = F.a(1, 2131231253);
        this.e = a2;
        a2.setContentDescription(uo6.M0(2131754834, null));
        this.e.e(2, 2131232210, uo6.M0(2131748382, null));
        ita itaVar = new ita(this, this, context);
        this.f = itaVar;
        itaVar.H();
        ptc ptcVar = new ptc(this, new my8(this, (byte) 23), new hta(this), new hta(this));
        this.c = ptcVar;
        ptcVar.setCaptureSectionsDecoratorAllowed(true);
        ptc ptcVar2 = this.c;
        ptcVar2.j3.r = false;
        ptcVar2.z1();
        this.c.setSectionsDrawBackground(true);
        zi0.i(this.c, 0, 0, cn.M(12.0f), this.h0);
        this.c.setClipToPadding(false);
        this.c.l(new wj7(this, (byte) 25));
        this.b.addView(this.c, eff.e(-1, -1, 119));
        View view = new View(context);
        this.T = view;
        view.setBackground(getBaseSimpleGlass().b(this.T));
        this.b.addView(this.T, eff.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, eff.e(-1, -2, 55));
        i06 i06Var = new i06(0, true, true);
        this.h = i06Var;
        i06Var.L = true;
        i06Var.a = this;
        i06Var.b = this;
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        frameLayout.setClickable(true);
        ff6 ff6Var = new ff6((byte) 23, context, this);
        this.H = ff6Var;
        this.x.addView(ff6Var, eff.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.H.setOnClickListener(new gta(this, (byte) 5));
        slf.a(this.H);
        this.x.addOnLayoutChangeListener(new tn1(this, (byte) 10));
        this.I = new ab9(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        frameLayout2.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.I.addView(this.y, eff.e(90, 90, 51));
        yb1 yb1Var = this.b;
        yb1Var.addView(this.I, yb1Var.indexOfChild(this.c) + 1, eff.c(-1.0f, -1));
        this.J = new le0((z6c) null);
        yg0 yg0Var = new yg0(context);
        this.K = yg0Var;
        yg0Var.setRoundRadius(cn.M(90.0f));
        this.y.addView(this.K, eff.c(-1.0f, -1));
        eo5 eo5Var = new eo5(this, context);
        this.r = eo5Var;
        eo5Var.setSize(cn.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, eff.c(-1.0f, -1));
        v0(false, false);
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.L = frameLayout3;
        int M = cn.M(32.0f);
        int i = d7c.U6;
        ShapeDrawable I = d7c.I(M, getThemedColor(i));
        b8c M2 = f8c.M(i);
        z6c resourceProvider = getResourceProvider();
        frameLayout3.setBackground(I);
        f8c.j(frameLayout3, I, M2, null, resourceProvider);
        this.L.setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.M = frameLayout4;
        int M3 = cn.M(30.0f);
        int i2 = d7c.xi;
        ShapeDrawable I2 = d7c.I(M3, getThemedColor(i2));
        b8c M4 = f8c.M(i2);
        z6c resourceProvider2 = getResourceProvider();
        frameLayout4.setBackground(I2);
        f8c.j(frameLayout4, I2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.N = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.N.setImageResource(2131231152);
        this.M.addView(this.N, eff.e(22, 22, 17));
        this.L.addView(this.M, eff.c(30.0f, 30));
        this.L.setPivotX(0.0f);
        this.L.setPivotY(0.0f);
        yb1 yb1Var2 = this.b;
        yb1Var2.addView(this.L, yb1Var2.indexOfChild(this.I) + 1, eff.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.O = textView;
        textView.setTextSize(1, 22.0f);
        this.O.setTypeface(cn.o());
        this.O.setGravity(17);
        this.O.setSingleLine();
        TextView textView2 = this.O;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView m = k09.m(this.x, this.O, eff.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.P = m;
        m.setTextSize(1, 13.0f);
        this.P.setGravity(17);
        this.P.setSingleLine();
        this.P.setEllipsize(truncateAt);
        TextView m2 = k09.m(this.x, this.P, eff.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.Q = m2;
        m2.setTextSize(1, 14.0f);
        f8c.X(this.Q, d7c.v6, getResourceProvider());
        this.Q.setPadding(cn.M(21.0f), cn.M(10.0f), cn.M(21.0f), cn.M(10.0f));
        this.Q.setGravity(17);
        TextView textView3 = this.Q;
        int i3 = d7c.c6;
        f8c.R(textView3, d7c.d0(getThemedColor(i3), 2, -1), null, f8c.M(i3), getResourceProvider());
        this.Q.setOnClickListener(new gta(this, (byte) 6));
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
        yb1 yb1Var3 = this.b;
        hta htaVar = new hta(this);
        WeakHashMap weakHashMap = b3d.a;
        t2d.i(yb1Var3, htaVar);
        yb1 yb1Var4 = this.b;
        this.fragmentView = yb1Var4;
        return yb1Var4;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ptc ptcVar;
        if (i == v28.E3) {
            t0(getUserConfig().f());
            ptc ptcVar2 = this.c;
            if (ptcVar2 != null) {
                ptcVar2.j3.O(true);
            }
        } else if (i == 2) {
            t0(getUserConfig().f());
        } else {
            if (i != v28.i4) {
                if (i != v28.k4) {
                    if ((i == v28.u1 || i == v28.W3) && (ptcVar = this.c) != null) {
                        ptcVar.j3.O(true);
                        return;
                    }
                    return;
                }
            } else if (!this.isPaused) {
                hf5.e(this.currentAccount).j(false);
            }
            ptc ptcVar3 = this.c;
            if (ptcVar3 != null) {
                ptcVar3.j3.O(true);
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
    public final dt8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final un9 getListViewForSimpleGlass() {
        return this.c;
    }

    public final void h0() {
        v3b v3bVar;
        boolean z;
        int i;
        int i2;
        if (this.R && (z = (v3bVar = this.simpleActionBar).Q) != this.j0) {
            this.j0 = z;
            if (z) {
                i = 2131231249;
            } else {
                i = 2131232516;
            }
            v3bVar.setBackButtonImageAnimated(i);
            v3b v3bVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746064;
            }
            v3bVar2.setBackButtonContentDescription(uo6.M0(i2, null));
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
            arrayList.add(yrc.F(a.getCurrentActionBarHeight()));
            ita itaVar = this.f;
            ArrayList arrayList2 = itaVar.d;
            ArrayList arrayList3 = itaVar.w;
            if (itaVar.x) {
                ArrayList arrayList4 = itaVar.r;
                int size = arrayList4.size();
                int i5 = 0;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList4.get(i6);
                    i6++;
                    int i7 = aua.b;
                    yrc M = yrc.M(aua.class);
                    M.m = (CharSequence) itaVar.n.get(i5);
                    M.H = (q89) obj;
                    arrayList.add(M);
                    i5++;
                }
                if (!itaVar.s.isEmpty()) {
                    arrayList.add(yrc.s(uo6.M0(2131745038, null)));
                    ArrayList arrayList5 = itaVar.s;
                    int size2 = arrayList5.size();
                    while (i4 < size2) {
                        Object obj2 = arrayList5.get(i4);
                        i4++;
                        int i8 = aua.b;
                        yrc M2 = yrc.M(aua.class);
                        M2.m = (CharSequence) itaVar.n.get(i5);
                        M2.H = (pp7) obj2;
                        arrayList.add(M2);
                        i5++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(yrc.s(uo6.M0(2131745025, null)));
                int size3 = arrayList3.size();
                int i9 = 0;
                while (i9 < size3) {
                    Object obj3 = arrayList3.get(i9);
                    i9++;
                    if (obj3 instanceof q89) {
                        q89 q89Var = (q89) obj3;
                        String str3 = q89Var.a;
                        int i10 = aua.b;
                        yrc M3 = yrc.M(aua.class);
                        M3.m = str3;
                        M3.H = q89Var;
                        arrayList.add(M3);
                    } else if (obj3 instanceof pp7) {
                        pp7 pp7Var = (pp7) obj3;
                        String str4 = pp7Var.a;
                        int i11 = aua.b;
                        yrc M4 = yrc.M(aua.class);
                        M4.m = str4;
                        M4.H = pp7Var;
                        arrayList.add(M4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(yrc.s(uo6.M0(2131745038, null)));
                int size4 = arrayList2.size();
                while (i4 < size4) {
                    Object obj4 = arrayList2.get(i4);
                    i4++;
                    pp7 pp7Var2 = (pp7) obj4;
                    String str5 = pp7Var2.a;
                    int i12 = aua.b;
                    yrc M5 = yrc.M(aua.class);
                    M5.m = str5;
                    M5.H = pp7Var2;
                    arrayList.add(M5);
                }
                return;
            }
            return;
        }
        arrayList.add(yrc.n(this.x, 188));
        this.f0.clear();
        for (int i13 = 0; i13 < 4; i13++) {
            if (yuc.h(i13).o() && this.currentAccount != i13) {
                this.f0.add(Integer.valueOf(i13));
            }
        }
        Collections.sort(this.f0, new zea((byte) 4));
        Set set = getMessagesController().A3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(pta.i(uo6.M0(2131749185, null), uo6.M0(2131749186, null), null, null, uo6.M0(2131749187, null), new gta(this, (byte) 0)));
            arrayList.add(yrc.E(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(pta.i(uo6.a0(null, null, 2131752079, bxb.k(new StringBuilder("+"), getUserConfig().f().phone, an8.g())), cn.R2(uo6.M0(2131752078, null), -1, 0, new fta(this, (byte) 1), null), uo6.M0(2131752076, null), new gta(this, (byte) 1), ndb.k2(uo6.M0(2131752074, null)), new gta(this, (byte) 2)));
            arrayList.add(yrc.E(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(pta.i(uo6.M0(2131742149, null), uo6.M0(2131742148, null), uo6.M0(2131742147, null), new gta(this, (byte) 3), uo6.M0(2131742146, null), new gta(this, (byte) 4)));
            arrayList.add(yrc.E(null));
        }
        if (this.f0.size() > 0) {
            arrayList.add(yrc.v(uo6.M0(2131745048, null)));
            for (int i14 = 0; i14 < this.f0.size(); i14++) {
                int intValue = ((Integer) this.f0.get(i14)).intValue();
                int i15 = lta.b;
                yrc M6 = yrc.M(lta.class);
                M6.d = i14;
                M6.A = intValue;
                arrayList.add(M6);
            }
            arrayList.add(yrc.E(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().r4.B0.f) {
            long f = hf5.e(this.currentAccount).f();
            if (d7c.I.o()) {
                i3 = 2131232752;
            } else {
                i3 = 2131232751;
            }
            String M0 = uo6.M0(2131742638, null);
            int i16 = w3c.d0;
            i = 1790679020;
            String str6 = M0;
            if (ConnectionsManager.getInstance(yuc.w0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = w3c.b(M0);
            }
            String str7 = str6;
            if (f > 0) {
                str2 = c.v(f, false);
            } else {
                str2 = null;
            }
            arrayList.add(nta.i(25, 0, 0, i3, str7, null, str2));
            arrayList.add(yrc.E(null));
        } else {
            i = 1790679020;
        }
        arrayList.add(nta.i(1, -14899731, -15431455, 2131232727, uo6.M0(2131745050, null), uo6.M0(2131745049, null), null));
        arrayList.add(nta.i(2, -1007845, -1996271, 2131232733, uo6.M0(2131745046, null), uo6.M0(2131745045, null), null));
        arrayList.add(nta.i(3, -11154873, -14175180, 2131232748, uo6.M0(2131745027, null), uo6.M0(2131745026, null), null));
        arrayList.add(nta.i(5, -765355, -2148011, 2131232749, uo6.M0(2131745031, null), uo6.M0(2131745030, null), null));
        arrayList.add(nta.i(6, -11565578, -13276952, 2131232734, uo6.M0(2131745044, null), uo6.M0(2131745043, null), null));
        arrayList.add(nta.i(7, -14899731, -15497247, 2131232739, uo6.M0(2131745037, null), uo6.M0(2131745036, null), null));
        arrayList.add(nta.i(8, -13451058, -14836538, 2131232735, uo6.M0(2131745041, null), uo6.M0(2131745040, null), null));
        arrayList.add(nta.i(9, -881871, -1940716, 2131232746, uo6.M0(2131745029, null), uo6.M0(2131745028, null), null));
        arrayList.add(nta.i(10, -3903756, -6335009, 2131232744, uo6.M0(2131745034, null), uo6.j0(), null));
        arrayList.add(yrc.E(null));
        if (!z && getMessagesController().r4.B0.f) {
            long f2 = hf5.e(this.currentAccount).f();
            if (d7c.I.o()) {
                i2 = 2131232752;
            } else {
                i2 = 2131232751;
            }
            String M02 = uo6.M0(2131742638, null);
            int i17 = w3c.d0;
            String str8 = M02;
            if (ConnectionsManager.getInstance(yuc.w0).getCurrentTime() - i <= 2419200) {
                str8 = w3c.b(M02);
            }
            String str9 = str8;
            if (f2 > 0) {
                str = c.v(f2, false);
            } else {
                str = null;
            }
            arrayList.add(nta.i(25, 0, 0, i2, str9, null, str));
            arrayList.add(yrc.E(null));
        }
        if (!getMessagesController().S3()) {
            arrayList.add(nta.i(11, -4826625, -10388225, 2131232747, uo6.M0(2131743680, null), null, null));
        }
        if (getMessagesController().o5()) {
            zfb v = zfb.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = uo6.M0(2131743664, null);
            if (v.e && j > 0) {
                charSequence = eib.P0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(nta.i(12, -1071598, -1608430, 2131232750, M03, null, charSequence));
        }
        zfb v2 = zfb.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(nta.i(13, -14965523, -15431455, 2131231131, uo6.M0(2131749174, null), null, eib.P0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().S3()) {
            arrayList.add(nta.i(15, -765355, -2148011, 2131232736, uo6.M0(2131743701, null), null, null));
        }
        if (!getMessagesController().T3()) {
            if (getMessagesController().r4.w.f) {
                arrayList.add(nta.i(29, -14899731, -15431455, 2131232730, w3c.b(uo6.M0(2131742485, null)), null, null));
            }
            arrayList.add(nta.i(16, -816335, -1940716, 2131232740, uo6.M0(2131745195, null), null, null));
        }
        if (((yrc) y50.g(1, arrayList)).a != 7) {
            arrayList.add(yrc.E(null));
        }
        arrayList.add(yrc.v(uo6.M0(2131745035, null)));
        arrayList.add(nta.i(17, -1007845, -1996271, 2131232729, uo6.M0(2131753939, null), null, null));
        arrayList.add(nta.i(18, -14965523, -15431455, 2131232737, uo6.M0(2131743691, null), null, null));
        arrayList.add(nta.i(23, -3903756, -6335009, 2131232738, uo6.M0(2131743688, null), null, null));
        arrayList.add(nta.i(19, -11154873, -14175180, 2131232745, uo6.M0(2131746349, null), null, null));
        if (e41.a) {
            arrayList.add(yrc.E(null));
            arrayList.add(yrc.v(uo6.M0(2131745042, null)));
            arrayList.add(nta.i(20, -11154873, -14175180, 0, uo6.M0(2131751536, null), null, null));
            arrayList.add(nta.i(21, -11154873, -14175180, 0, uo6.M0(2131751537, null), null, null));
            arrayList.add(nta.i(22, -765355, -2148011, 0, uo6.M0(2131751573, null), null, null));
        }
        arrayList.add(yrc.m(this.Q));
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
        cq7.w1(this.currentAccount).k0(null);
    }

    @Override
    public final jb5 k() {
        return getBaseSimpleGlass().e();
    }

    public final void k0() {
        boolean z;
        TLRPC.User b2 = cq7.w1(this.currentAccount).b2(Long.valueOf(yuc.h(this.currentAccount).e()));
        if (b2 == null) {
            b2 = yuc.h(this.currentAccount).f();
        }
        if (b2 == null) {
            return;
        }
        i06 i06Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = b2.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        i06Var.n(z, new fta(this, (byte) 0), new h5((byte) 6), 0);
    }

    public final void l0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
        TLRPC.VideoSize z;
        this.i0 = -1;
        if (tL_error == null) {
            TLRPC.User b2 = getMessagesController().b2(Long.valueOf(getUserConfig().e()));
            if (b2 == null) {
                b2 = getUserConfig().f();
                if (b2 == null) {
                    return;
                }
                getMessagesController().o4(b2, false, false);
            } else {
                getUserConfig().v(b2);
            }
            TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
            ArrayList<TLRPC.PhotoSize> arrayList = tL_photos_photo.photo.sizes;
            TLRPC.PhotoSize y = mk4.y(arrayList, 150, false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                z = null;
            } else {
                z = mk4.z(1000, tL_photos_photo.photo.video_sizes);
            }
            TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
            b2.photo = tL_userProfilePhoto;
            tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
            if (y != null) {
                tL_userProfilePhoto.photo_small = y.location;
            }
            if (y2 != null) {
                tL_userProfilePhoto.photo_big = y2.location;
            }
            if (y != null && this.s != null) {
                mk4.I(this.currentAccount);
                File M = mk4.M(y, null, true, true);
                mk4.I(this.currentAccount);
                mk4.M(this.s, null, true, true).renameTo(M);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String j = bxb.j(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(y.location.volume_id);
                sb2.append("_");
                sz5.z().P(j, bxb.j(sb2, y.location.local_id, "@90_90"), tz5.m(this.currentAccount, 1, b2));
            }
            if (z != null && str != null) {
                mk4.I(this.currentAccount);
                new File(str).renameTo(mk4.M(z, "mp4", true, true));
            } else if (y2 != null && this.w != null) {
                mk4.I(this.currentAccount);
                File M2 = mk4.M(y2, null, true, true);
                mk4.I(this.currentAccount);
                mk4.M(this.w, null, true, true).renameTo(M2);
            }
            getMessagesController().W0(b2.id);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(b2);
            getMessagesStorage().q1(arrayList2, null, false, true);
            TLRPC.UserFull c2 = getMessagesController().c2(getUserConfig().e());
            if (c2 != null) {
                c2.profile_photo = tL_photos_photo.photo;
                getMessagesStorage().p2(c2, false);
            }
            t0(b2);
        }
        this.s = null;
        this.w = null;
        v0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(cq7.A5));
        getNotificationCenter().k(v28.l0, new Object[0]);
        getUserConfig().u(true);
    }

    public final void m0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, double d, String str) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.K.m(tz5.e(fileLocation), "90_90", this.J, null);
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
            this.i0 = getConnectionsManager().sendRequest(tLMethod_photos_uploadProfilePhoto, new ao7(this, str, (byte) 26));
        }
        this.simpleActionBar.F().requestLayout();
    }

    public final void n0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, tL_attachMenuBot, null, true);
        i57 e0 = i57.e0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
        if (tL_attachMenuBots != null) {
            e0.getMessagesStorage().a.b(new vk7(e0, tL_attachMenuBots, e0.a, e0.e, (byte) 7));
        }
    }

    public final void o0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLMethod_messages_toggleBotInAttachMenu tLMethod_messages_toggleBotInAttachMenu = new TLMethod_messages_toggleBotInAttachMenu();
        tLMethod_messages_toggleBotInAttachMenu.bot = cq7.w1(this.currentAccount).s1(tL_attachMenuBot.bot_id);
        tLMethod_messages_toggleBotInAttachMenu.enabled = true;
        tLMethod_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tLMethod_messages_toggleBotInAttachMenu, new ao7(this, tL_attachMenuBot, (byte) 27), 66);
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        v3b v3bVar = this.simpleActionBar;
        if (v3bVar.Q) {
            if (z) {
                v3bVar.z(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        qqa qqaVar = this.V;
        if (qqaVar != null) {
            qqaVar.a();
            this.V = null;
        }
        v28 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        qqa qqaVar2 = new qqa(notificationCenter, this);
        qqaVar2.b(2);
        qqaVar2.b(v28.E3);
        qqaVar2.b(v28.i4);
        qqaVar2.b(v28.k4);
        qqaVar2.b(v28.u1);
        qqaVar2.b(v28.W3);
        this.V = qqaVar2;
        Bundle bundle = this.arguments;
        int i = 0;
        if (bundle != null) {
            this.R = bundle.getBoolean("hasMainTabs", false);
        }
        if (this.R) {
            i = cn.M(72.0f);
        }
        this.h0 = i;
        return super.onFragmentCreate();
    }

    @Override
    public final void onFragmentDestroy() {
        super.onFragmentDestroy();
        qqa qqaVar = this.V;
        if (qqaVar != null) {
            qqaVar.a();
            this.V = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        hf5.e(this.currentAccount).j(false);
        jtc jtcVar = this.c.j3;
        if (jtcVar != null) {
            jtcVar.O(false);
        }
    }

    public final void p0(yrc yrcVar) {
        Object obj = yrcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
                LaunchActivity.H0(LaunchActivity.N1, this.currentAccount, tL_attachMenuBot, null, true);
            } else {
                vjd.a(getParentActivity(), new ut9(this, tL_attachMenuBot, (byte) 10), null);
            }
        } else if (yrcVar.J(lta.class)) {
            int i = yrcVar.A;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity != null) {
                launchActivity.P0(i);
            }
        } else if (yrcVar.J(aua.class)) {
            Object obj2 = yrcVar.H;
            if (obj2 instanceof q89) {
                q89 q89Var = (q89) obj2;
                dx5 parentLayout = getParentLayout();
                q89Var.b.run();
                cn.j3(parentLayout, q89Var.c);
            } else if (obj2 instanceof pp7) {
                v28.f(this.currentAccount).k(v28.e1, this.f.I, ((pp7) obj2).c);
            }
            Object obj3 = yrcVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (yrcVar.d) {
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
                    r0(new ul6());
                    return;
                case 10:
                    r0(new LanguageSelectActivity());
                    return;
                case 11:
                    r0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    r0(new eib());
                    return;
                case 13:
                    r0(new x0c());
                    return;
                case 15:
                    r0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    e85.c1(false, km0.a(yuc.w0).b());
                    return;
                case 17:
                    showDialog(el.R(this, this.resourceProvider));
                    return;
                case 18:
                    k31.u(getParentActivity(), uo6.M0(2131743689, null));
                    return;
                case 19:
                    k31.u(getParentActivity(), uo6.M0(2131746347, null));
                    return;
                case 20:
                    ProfileActivity.J3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.J3(getParentActivity(), true);
                    return;
                case 22:
                    rk4.a();
                    return;
                case 23:
                    if (cq7.w1(this.currentAccount).B2()) {
                        i5.b(this.currentAccount);
                        return;
                    } else {
                        k31.u(getParentActivity(), uo6.M0(2131743687, null));
                        return;
                    }
                case 25:
                    r0(new ycd());
                    return;
                case 29:
                    int i2 = this.currentAccount;
                    ArrayList arrayList = zt9.V;
                    zfb.v(i2, false).U();
                    zt9 zt9Var = new zt9(i2, yuc.h(i2).e());
                    zt9Var.e = true;
                    r0(zt9Var);
                    return;
            }
        }
    }

    public final boolean q0(yrc yrcVar, View view) {
        String str;
        Object obj = yrcVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            rz0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new fta(this, (byte) 2));
            return true;
        }
        if (yrcVar.J(aua.class)) {
            Object obj2 = yrcVar.H;
            if (obj2 instanceof q89) {
                str = ((q89) obj2).h;
            } else if (obj2 instanceof pp7) {
                str = ((pp7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                d76 K = d76.K(this, view);
                K.b(2131232219, uo6.M0(2131751685, null), new yka(this, str, (byte) 8), false);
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
        if (cn.S1() && (launchActivity = LaunchActivity.N1) != null && (actionBarLayout = launchActivity.u0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.k(false, false);
            }
            ax5 ax5Var = new ax5(eVar);
            ax5Var.c = true;
            ax5Var.g = true;
            actionBarLayout.R(ax5Var);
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
        if (this.K == null || this.i0 != -1) {
            return;
        }
        this.J.q(user);
        this.K.g(user, this.J);
        this.O.setText(lvc.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(an8.g().f("+" + user.phone));
        }
        String p = lvc.p(user);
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
            str2 = uo6.a0(null, null, 2131743659, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            rk4.g(e, true);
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
            eo5 eo5Var = this.r;
            if (z) {
                eo5Var.setVisibility(0);
                this.n.playTogether(ObjectAnimator.ofFloat(this.r, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(eo5Var, View.ALPHA, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new kta((byte) 0, this, z));
            this.n.start();
            return;
        }
        eo5 eo5Var2 = this.r;
        if (z) {
            eo5Var2.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        eo5Var2.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    @Override
    public final void w(int i, float f, float f2, gg4 gg4Var) {
        if (i == 0) {
            h0();
        }
    }

    public final void w0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rta.w0(boolean, boolean):void");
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
                jta jtaVar = this.I;
                float f3 = -cn.M(16.0f);
                f28 f28Var = jtaVar.n;
                if (f28Var != null && f28Var.c) {
                    f3 = f28Var.e.centerY();
                }
                float a = igf.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
                float max = Math.max(height, f3);
                this.c0 = height;
                this.d0 = paddingTop;
                this.e0 = f3;
                float M = cn.M(90.0f);
                float scaleX = this.H.getScaleX() * (cn.V1(cn.M(this.I.getHiddenAvatarSizeDp()), M, a) / M);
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
                    this.L.setAlpha(igf.a(cn.B1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
                    this.L.setScaleX(scaleX);
                    this.L.setScaleY(scaleX);
                    this.L.setTranslationX((cn.M(60.0f) * scaleX) + width);
                    this.L.setTranslationY((cn.M(60.0f) * scaleX) + f5);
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
        this.O.setTextColor(getThemedColor(d7c.A6));
        this.P.setTextColor(getThemedColor(d7c.s6));
        this.d.V();
        int themedColor = getThemedColor(d7c.X5);
        if (this.S.getBackground() == null || themedColor != this.W) {
            this.W = themedColor;
            this.S.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.q1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override
    public final void K() {
    }

    @Override
    public final void a0() {
    }

    public rta() {
        this(null);
    }

    @Override
    public final void u0(float f, int i) {
    }
}
