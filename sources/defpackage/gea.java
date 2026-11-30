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
public final class gea extends e implements ap7, xo5, jk6, b94 {
    public f36 E;
    public zda F;
    public rb0 G;
    public de0 H;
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
    public hba S;
    public int T;
    public boolean U;
    public ValueAnimator V;
    public float W;
    public float X;
    public float Y;
    public float Z;
    public final fm0 a;
    public float a0;
    public y81 b;
    public float b0;
    public hcc c;
    public final ArrayList c0;
    public doa d;
    public int d0;
    public doa e;
    public int e0;
    public yda f;
    public int f0;
    public boolean g0;
    public yo5 h;
    public AnimatorSet n;
    public tc5 r;
    public TLRPC.FileLocation s;
    public TLRPC.FileLocation w;
    public FrameLayout x;
    public FrameLayout y;

    public gea(Bundle bundle) {
        super(bundle);
        this.a = new fm0(0, this, t43.h, 350L, false);
        this.R = 0;
        this.Y = -1.0f;
        this.c0 = new ArrayList();
        this.f0 = -1;
        this.g0 = true;
    }

    @Override
    public final o05 A() {
        return getBaseSimpleGlass().d();
    }

    @Override
    public final void G(float f) {
        tc5 tc5Var = this.r;
        if (tc5Var == null) {
            return;
        }
        tc5Var.setProgress(f);
    }

    @Override
    public final void N(boolean z, boolean z2) {
        tc5 tc5Var = this.r;
        if (tc5Var == null) {
            return;
        }
        tc5Var.setProgress(0.0f);
    }

    @Override
    public final void T(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2, boolean z, TLRPC.VideoSize videoSize) {
        gl.d3(new ai1(this, inputFile, inputFile2, videoSize, d, str, photoSize2, photoSize, (byte) 6));
    }

    public final void Y() {
        vna vnaVar;
        boolean z;
        int i;
        int i2;
        if (this.O && (z = (vnaVar = this.simpleActionBar).L) != this.g0) {
            this.g0 = z;
            if (z) {
                i = 2131231246;
            } else {
                i = 2131232504;
            }
            vnaVar.setBackButtonImageAnimated(i);
            vna vnaVar2 = this.simpleActionBar;
            if (z) {
                i2 = 2131754874;
            } else {
                i2 = 2131746219;
            }
            vnaVar2.setBackButtonContentDescription(sc6.M0(i2, null));
        }
    }

    public final void Z(ArrayList arrayList) {
        boolean z;
        CharSequence charSequence;
        int i;
        String str;
        int i2;
        String str2;
        int i3 = 0;
        if (this.d.x()) {
            arrayList.add(tac.D(a.getCurrentActionBarHeight()));
            yda ydaVar = this.f;
            ArrayList arrayList2 = ydaVar.d;
            ArrayList arrayList3 = ydaVar.w;
            if (ydaVar.x) {
                ArrayList arrayList4 = ydaVar.r;
                int size = arrayList4.size();
                int i4 = 0;
                int i5 = 0;
                while (i5 < size) {
                    Object obj = arrayList4.get(i5);
                    i5++;
                    int i6 = pea.b;
                    tac K = tac.K(pea.class);
                    K.m = (CharSequence) ydaVar.n.get(i4);
                    K.H = (ku8) obj;
                    arrayList.add(K);
                    i4++;
                }
                if (!ydaVar.s.isEmpty()) {
                    arrayList.add(tac.r(sc6.M0(2131745202, null)));
                    ArrayList arrayList5 = ydaVar.s;
                    int size2 = arrayList5.size();
                    while (i3 < size2) {
                        Object obj2 = arrayList5.get(i3);
                        i3++;
                        int i7 = pea.b;
                        tac K2 = tac.K(pea.class);
                        K2.m = (CharSequence) ydaVar.n.get(i4);
                        K2.H = (pd7) obj2;
                        arrayList.add(K2);
                        i4++;
                    }
                    return;
                }
                return;
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(tac.r(sc6.M0(2131745189, null)));
                int size3 = arrayList3.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj3 = arrayList3.get(i8);
                    i8++;
                    if (obj3 instanceof ku8) {
                        ku8 ku8Var = (ku8) obj3;
                        String str3 = ku8Var.a;
                        int i9 = pea.b;
                        tac K3 = tac.K(pea.class);
                        K3.m = str3;
                        K3.H = ku8Var;
                        arrayList.add(K3);
                    } else if (obj3 instanceof pd7) {
                        pd7 pd7Var = (pd7) obj3;
                        String str4 = pd7Var.a;
                        int i10 = pea.b;
                        tac K4 = tac.K(pea.class);
                        K4.m = str4;
                        K4.H = pd7Var;
                        arrayList.add(K4);
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                arrayList.add(tac.r(sc6.M0(2131745202, null)));
                int size4 = arrayList2.size();
                while (i3 < size4) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    pd7 pd7Var2 = (pd7) obj4;
                    String str5 = pd7Var2.a;
                    int i11 = pea.b;
                    tac K5 = tac.K(pea.class);
                    K5.m = str5;
                    K5.H = pd7Var2;
                    arrayList.add(K5);
                }
                return;
            }
            return;
        }
        arrayList.add(tac.n(this.x, 188));
        this.c0.clear();
        for (int i12 = 0; i12 < 4; i12++) {
            if (pdc.h(i12).o() && this.currentAccount != i12) {
                this.c0.add(Integer.valueOf(i12));
            }
        }
        Collections.sort(this.c0, new sn7((byte) 26));
        Set set = getMessagesController().v3;
        if (set.contains("PREMIUM_GRACE")) {
            arrayList.add(eea.i(sc6.M0(2131749289, null), sc6.M0(2131749290, null), null, null, sc6.M0(2131749291, null), new wda(this, (byte) 0)));
            arrayList.add(tac.C(null));
        } else if (set.contains("VALIDATE_PHONE_NUMBER") && getUserConfig().f() != null) {
            arrayList.add(eea.i(sc6.a0(null, null, 2131752113, mqb.k(new StringBuilder("+"), getUserConfig().f().phone, d98.f())), gl.O2(sc6.M0(2131752112, null), -1, 0, new vda(this, (byte) 1), null), sc6.M0(2131752110, null), new wda(this, (byte) 1), kxa.l2(sc6.M0(2131752108, null)), new wda(this, (byte) 2)));
            arrayList.add(tac.C(null));
        } else if (set.contains("VALIDATE_PASSWORD")) {
            arrayList.add(eea.i(sc6.M0(2131742426, null), sc6.M0(2131742425, null), sc6.M0(2131742424, null), new wda(this, (byte) 3), sc6.M0(2131742423, null), new wda(this, (byte) 4)));
            arrayList.add(tac.C(null));
        }
        if (this.c0.size() > 0) {
            dp1.o(2131745212, null, arrayList);
            for (int i13 = 0; i13 < this.c0.size(); i13++) {
                int intValue = ((Integer) this.c0.get(i13)).intValue();
                int i14 = aea.b;
                tac K6 = tac.K(aea.class);
                K6.d = i13;
                K6.A = intValue;
                arrayList.add(K6);
            }
            arrayList.add(tac.C(null));
        }
        if (getConnectionsManager().getCurrentTime() - 1791538462 < 2419200) {
            z = true;
        } else {
            z = false;
        }
        if (z && getMessagesController().l4.v0.f) {
            c C = c.C(this.currentAccount);
            if (pqb.I.o()) {
                i2 = 2131232739;
            } else {
                i2 = 2131232738;
            }
            String M0 = sc6.M0(2131742837, null);
            int i15 = hnb.W;
            String str6 = M0;
            if (ConnectionsManager.getInstance(pdc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str6 = hnb.b(M0);
            }
            String str7 = str6;
            if (C.z() > 0) {
                str2 = c.s(C.z(), false);
            } else {
                str2 = null;
            }
            arrayList.add(cea.i(25, 0, 0, i2, str7, null, str2));
            arrayList.add(tac.C(null));
        }
        arrayList.add(cea.i(1, -14899731, -15431455, 2131232715, sc6.M0(2131745214, null), sc6.M0(2131745213, null), null));
        arrayList.add(cea.i(2, -1007845, -1996271, 2131232721, sc6.M0(2131745210, null), sc6.M0(2131745209, null), null));
        arrayList.add(cea.i(3, -11154873, -14175180, 2131232735, sc6.M0(2131745191, null), sc6.M0(2131745190, null), null));
        arrayList.add(cea.i(5, -765355, -2148011, 2131232736, sc6.M0(2131745195, null), sc6.M0(2131745194, null), null));
        arrayList.add(cea.i(6, -11565578, -13276952, 2131232722, sc6.M0(2131745208, null), sc6.M0(2131745207, null), null));
        arrayList.add(cea.i(7, -14899731, -15497247, 2131232726, sc6.M0(2131745201, null), sc6.M0(2131745200, null), null));
        arrayList.add(cea.i(8, -13451058, -14836538, 2131232723, sc6.M0(2131745205, null), sc6.M0(2131745204, null), null));
        arrayList.add(cea.i(9, -881871, -1940716, 2131232733, sc6.M0(2131745193, null), sc6.M0(2131745192, null), null));
        arrayList.add(cea.i(10, -3903756, -6335009, 2131232731, sc6.M0(2131745198, null), sc6.j0(), null));
        arrayList.add(tac.C(null));
        if (!z && getMessagesController().l4.v0.f) {
            c C2 = c.C(this.currentAccount);
            if (pqb.I.o()) {
                i = 2131232739;
            } else {
                i = 2131232738;
            }
            String M02 = sc6.M0(2131742837, null);
            int i16 = hnb.W;
            String str8 = M02;
            if (ConnectionsManager.getInstance(pdc.t0).getCurrentTime() - 1790679020 <= 2419200) {
                str8 = hnb.b(M02);
            }
            String str9 = str8;
            if (C2.z() > 0) {
                str = c.s(C2.z(), false);
            } else {
                str = null;
            }
            arrayList.add(cea.i(25, 0, 0, i, str9, null, str));
            arrayList.add(tac.C(null));
        }
        if (!getMessagesController().M3()) {
            arrayList.add(cea.i(11, -4826625, -10388225, 2131232734, sc6.M0(2131743876, null), null, null));
        }
        if (getMessagesController().i5()) {
            wza v = wza.v(this.currentAccount, false);
            long j = v.m().amount;
            String M03 = sc6.M0(2131743860, null);
            if (v.e && j > 0) {
                charSequence = b2b.G0(v.m(), 0.85f, ' ');
            } else {
                charSequence = "";
            }
            arrayList.add(cea.i(12, -1071598, -1608430, 2131232737, M03, null, charSequence));
        }
        wza v2 = wza.v(this.currentAccount, true);
        TL_stars.StarsAmount m = v2.m();
        if (v2.e && m.positive()) {
            arrayList.add(cea.i(13, -14965523, -15431455, 2131231130, sc6.M0(2131749278, null), null, b2b.G0(m, 0.85f, ' ')));
        }
        if (!getMessagesController().M3()) {
            arrayList.add(cea.i(15, -765355, -2148011, 2131232718, sc6.M0(2131743897, null), null, null));
        }
        if (!getMessagesController().N3()) {
            arrayList.add(cea.i(16, -816335, -1940716, 2131232727, sc6.M0(2131745359, null), null, null));
        }
        if (((tac) b00.g(1, arrayList)).a != 7) {
            arrayList.add(tac.C(null));
        }
        arrayList.add(tac.u(sc6.M0(2131745199, null)));
        arrayList.add(cea.i(17, -1007845, -1996271, 2131232717, sc6.M0(2131753971, null), null, null));
        arrayList.add(cea.i(18, -14965523, -15431455, 2131232724, sc6.M0(2131743887, null), null, null));
        arrayList.add(cea.i(23, -3903756, -6335009, 2131232725, sc6.M0(2131743884, null), null, null));
        arrayList.add(cea.i(19, -11154873, -14175180, 2131232732, sc6.M0(2131746504, null), null, null));
        im0 im0Var = mkd.a;
        im0Var.a();
        if (im0Var.d) {
            arrayList.add(tac.C(null));
            arrayList.add(tac.u(sc6.M0(2131745203, null)));
            arrayList.add(cea.i(24, -765355, -2148011, 0, sc6.M0(2131745704, null), null, null));
            arrayList.add(cea.i(26, -11154873, -14175180, 0, sc6.M0(2131753904, null), null, null));
            arrayList.add(cea.i(27, -12743701, -13996071, 0, sc6.M0(2131749076, null), null, null));
        }
        if (g11.a) {
            arrayList.add(tac.C(null));
            arrayList.add(tac.u(sc6.M0(2131745206, null)));
            arrayList.add(cea.i(20, -11154873, -14175180, 0, sc6.M0(2131751570, null), null, null));
            arrayList.add(cea.i(21, -11154873, -14175180, 0, sc6.M0(2131751571, null), null, null));
            arrayList.add(cea.i(22, -765355, -2148011, 0, sc6.M0(2131751607, null), null, null));
        }
        arrayList.add(tac.m(this.N));
    }

    public final void a0() {
        ce7.s1(this.currentAccount).j0(null);
    }

    public final void b0() {
        boolean z;
        TLRPC.User X1 = ce7.s1(this.currentAccount).X1(Long.valueOf(pdc.h(this.currentAccount).e()));
        if (X1 == null) {
            X1 = pdc.h(this.currentAccount).f();
        }
        if (X1 == null) {
            return;
        }
        yo5 yo5Var = this.h;
        TLRPC.UserProfilePhoto userProfilePhoto = X1.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_big != null && !(userProfilePhoto instanceof TLRPC.TL_userProfilePhotoEmpty)) {
            z = true;
        } else {
            z = false;
        }
        yo5Var.n(z, new vda(this, (byte) 0), new h5((byte) 6), 0);
    }

    public final void c0(TLRPC.TL_error tL_error, TLObject tLObject, String str) {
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
            TLRPC.PhotoSize x = tc4.x(arrayList, 150, false, null, false);
            TLRPC.PhotoSize x2 = tc4.x(arrayList, 800, false, null, false);
            if (tL_photos_photo.photo.video_sizes.isEmpty()) {
                y = null;
            } else {
                y = tc4.y(1000, tL_photos_photo.photo.video_sizes);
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
                tc4.H(this.currentAccount);
                File K = tc4.K(x, null, true, true);
                tc4.H(this.currentAccount);
                tc4.K(this.s, null, true, true).renameTo(K);
                StringBuilder sb = new StringBuilder();
                sb.append(this.s.volume_id);
                sb.append("_");
                String l = ck9.l(sb, this.s.local_id, "@90_90");
                StringBuilder sb2 = new StringBuilder();
                sb2.append(x.location.volume_id);
                sb2.append("_");
                ho5.z().O(l, ck9.l(sb2, x.location.local_id, "@90_90"), io5.m(this.currentAccount, 1, X1));
            }
            if (y != null && str != null) {
                tc4.H(this.currentAccount);
                new File(str).renameTo(tc4.K(y, "mp4", true, true));
            } else if (x2 != null && this.w != null) {
                tc4.H(this.currentAccount);
                File K2 = tc4.K(x2, null, true, true);
                tc4.H(this.currentAccount);
                tc4.K(this.w, null, true, true).renameTo(K2);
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
            k0(X1);
        }
        this.s = null;
        this.w = null;
        l0(false, true);
        getNotificationCenter().k(2, Integer.valueOf(ce7.s5));
        getNotificationCenter().k(ep7.j0, new Object[0]);
        getUserConfig().u(true);
    }

    @Override
    public final View createView(Context context) {
        setHasOwnBackground(true);
        this.b = new y81((byte) 8, context, this);
        this.simpleActionBar.setBackButtonImage(2131231246);
        this.g0 = true;
        this.simpleActionBar.setTitle(sc6.M0(2131745215, null));
        this.simpleActionBar.setActionBarMenuOnItemClick(new xp8(this, (byte) 15));
        this.simpleActionBar.setBackground(null);
        coa v = this.simpleActionBar.v();
        doa a = v.a(0, 2131232505);
        a.N();
        a.C0 = new q10(this, (byte) 22);
        this.d = a;
        a.setSearchFieldHint(sc6.M0(2131745556, null));
        doa a2 = v.a(1, 2131231250);
        this.e = a2;
        a2.setContentDescription(sc6.M0(2131754834, null));
        this.e.e(2, 2131232203, sc6.M0(2131748489, null));
        yda ydaVar = new yda(this, this, context);
        this.f = ydaVar;
        ydaVar.G();
        hcc hccVar = new hcc(this, new jl8(this, (byte) 21), new xda(this), new xda(this));
        this.c = hccVar;
        hccVar.setCaptureSectionsDecoratorAllowed(true);
        hcc hccVar2 = this.c;
        hccVar2.g3.r = false;
        hccVar2.u1();
        this.c.setSectionsDrawBackground(true);
        eg0.g(this.c, 0, 0, gl.M(12.0f), this.e0);
        this.c.setClipToPadding(false);
        this.c.j(new cb8(this, (byte) 21));
        this.b.addView(this.c, que.e(-1, -1, 119));
        View view = new View(context);
        this.Q = view;
        view.setBackground(getBaseSimpleGlass().a(this.Q));
        this.b.addView(this.Q, que.e(-1, 0, 48));
        this.b.addView(this.simpleActionBar, que.e(-1, -2, 55));
        yo5 yo5Var = new yo5(0, true, true);
        this.h = yo5Var;
        yo5Var.I = true;
        yo5Var.a = this;
        yo5Var.b = this;
        this.x = new FrameLayout(context);
        f36 f36Var = new f36((byte) 23, context, this);
        this.E = f36Var;
        this.x.addView(f36Var, que.d(120, 120.0f, 49, 0.0f, 11.0f, 0.0f, 0.0f));
        this.E.setOnClickListener(new wda(this, (byte) 5));
        g1f.a(this.E);
        this.x.addOnLayoutChangeListener(new rk1(this, (byte) 7));
        this.F = new qw8(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.y = frameLayout;
        frameLayout.setPivotX(0.0f);
        this.y.setPivotY(0.0f);
        this.F.addView(this.y, que.e(90, 90, 51));
        y81 y81Var = this.b;
        y81Var.addView(this.F, y81Var.indexOfChild(this.c) + 1, que.c(-1.0f, -1));
        this.G = new rb0((kqb) null);
        de0 de0Var = new de0(context);
        this.H = de0Var;
        de0Var.setRoundRadius(gl.M(90.0f));
        this.y.addView(this.H, que.c(-1.0f, -1));
        tc5 tc5Var = new tc5(this, context);
        this.r = tc5Var;
        tc5Var.setSize(gl.M(26.0f));
        this.r.setProgressColor(-1);
        this.r.setNoProgress(false);
        this.y.addView(this.r, que.c(-1.0f, -1));
        l0(false, false);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.I = frameLayout2;
        int M = gl.M(32.0f);
        int i = pqb.a7;
        ShapeDrawable K = pqb.K(M, getThemedColor(i));
        jrb M2 = nrb.M(i);
        kqb resourceProvider = getResourceProvider();
        frameLayout2.setBackground(K);
        nrb.j(frameLayout2, K, M2, null, resourceProvider);
        this.I.setPadding(gl.M(2.0f), gl.M(2.0f), gl.M(2.0f), gl.M(2.0f));
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.J = frameLayout3;
        int M3 = gl.M(30.0f);
        int i2 = pqb.Fi;
        ShapeDrawable K2 = pqb.K(M3, getThemedColor(i2));
        jrb M4 = nrb.M(i2);
        kqb resourceProvider2 = getResourceProvider();
        frameLayout3.setBackground(K2);
        nrb.j(frameLayout3, K2, M4, null, resourceProvider2);
        ImageView imageView = new ImageView(context);
        this.K = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.K.setImageResource(2131231151);
        this.J.addView(this.K, que.e(22, 22, 17));
        this.I.addView(this.J, que.c(30.0f, 30));
        this.I.setPivotX(0.0f);
        this.I.setPivotY(0.0f);
        y81 y81Var2 = this.b;
        y81Var2.addView(this.I, y81Var2.indexOfChild(this.F) + 1, que.e(34, 34, 51));
        TextView textView = new TextView(context);
        this.L = textView;
        textView.setTextSize(1, 22.0f);
        this.L.setTypeface(gl.o());
        this.L.setGravity(17);
        this.L.setSingleLine();
        TextView textView2 = this.L;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView2.setEllipsize(truncateAt);
        TextView l = km8.l(this.x, this.L, que.d(-1, -2.0f, 49, 16.0f, 126.33299f, 16.0f, 0.0f), context);
        this.M = l;
        l.setTextSize(1, 13.0f);
        this.M.setGravity(17);
        this.M.setSingleLine();
        this.M.setEllipsize(truncateAt);
        TextView l2 = km8.l(this.x, this.M, que.d(-1, -2.0f, 49, 0.0f, 156.0f, 0.0f, 0.0f), context);
        this.N = l2;
        l2.setTextSize(1, 14.0f);
        nrb.X(this.N, pqb.B6, getResourceProvider());
        this.N.setPadding(gl.M(21.0f), gl.M(10.0f), gl.M(21.0f), gl.M(10.0f));
        this.N.setGravity(17);
        TextView textView3 = this.N;
        int i3 = pqb.i6;
        nrb.R(textView3, pqb.f0(getThemedColor(i3), 2, -1), null, nrb.M(i3), getResourceProvider());
        this.N.setOnClickListener(new wda(this, (byte) 6));
        this.P = new View(context);
        m0(true, false);
        this.c.g3.O(false);
        k0(getUserConfig().f());
        o0();
        Y();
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
        m0(true, false);
        y81 y81Var3 = this.b;
        xda xdaVar = new xda(this);
        WeakHashMap weakHashMap = zjc.a;
        rjc.i(y81Var3, xdaVar);
        y81 y81Var4 = this.b;
        this.fragmentView = y81Var4;
        return y81Var4;
    }

    public final void d0(TLRPC.InputFile inputFile, TLRPC.InputFile inputFile2, TLRPC.VideoSize videoSize, double d, String str, TLRPC.PhotoSize photoSize, TLRPC.PhotoSize photoSize2) {
        if (inputFile == null && inputFile2 == null && videoSize == null) {
            TLRPC.FileLocation fileLocation = photoSize.location;
            this.s = fileLocation;
            this.w = photoSize2.location;
            this.H.n(io5.e(fileLocation), "90_90", this.G, null);
            l0(true, false);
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
            this.f0 = getConnectionsManager().sendRequest(tL_photos_uploadProfilePhoto, new zm7(this, str, (byte) 26));
        }
        this.simpleActionBar.v().requestLayout();
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        hcc hccVar;
        if (i == ep7.A3) {
            k0(getUserConfig().f());
            hcc hccVar2 = this.c;
            if (hccVar2 != null) {
                hccVar2.g3.O(true);
            }
        } else if (i == 2) {
            k0(getUserConfig().f());
        } else if (i == ep7.s1 && (hccVar = this.c) != null) {
            hccVar.g3.O(true);
        }
    }

    @Override
    public final boolean drawEdgeNavigationBar() {
        return false;
    }

    public final void e0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        tL_attachMenuBot.side_menu_disclaimer_needed = false;
        tL_attachMenuBot.inactive = false;
        LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
        ot6 d0 = ot6.d0(this.currentAccount);
        TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
        if (tL_attachMenuBots != null) {
            d0.getMessagesStorage().a.c(new y87(d0, tL_attachMenuBots, d0.a, d0.e, (byte) 7));
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void f0(TLRPC.TL_attachMenuBot tL_attachMenuBot) {
        TLRPC.TL_messages_toggleBotInAttachMenu tL_messages_toggleBotInAttachMenu = new TLRPC.TL_messages_toggleBotInAttachMenu();
        tL_messages_toggleBotInAttachMenu.bot = ce7.s1(this.currentAccount).o1(tL_attachMenuBot.bot_id);
        tL_messages_toggleBotInAttachMenu.enabled = true;
        tL_messages_toggleBotInAttachMenu.write_allowed = true;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_toggleBotInAttachMenu, new zm7(this, tL_attachMenuBot, (byte) 25), 66);
    }

    public final void g0(tac tacVar) {
        Object obj = tacVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            TLRPC.TL_attachMenuBot tL_attachMenuBot = (TLRPC.TL_attachMenuBot) obj;
            if (!tL_attachMenuBot.inactive && !tL_attachMenuBot.side_menu_disclaimer_needed) {
                LaunchActivity.G0(LaunchActivity.H1, this.currentAccount, tL_attachMenuBot, null, true);
            } else {
                b0d.a(getParentActivity(), new tw9(this, tL_attachMenuBot, (byte) 4), null);
            }
        } else if (tacVar.H(aea.class)) {
            int i = tacVar.A;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity != null) {
                launchActivity.N0(i);
            }
        } else if (tacVar.H(pea.class)) {
            Object obj2 = tacVar.H;
            if (obj2 instanceof ku8) {
                ku8 ku8Var = (ku8) obj2;
                vl5 parentLayout = getParentLayout();
                ku8Var.b.run();
                gl.g3(parentLayout, ku8Var.c);
            } else if (obj2 instanceof pd7) {
                ep7.f(this.currentAccount).k(ep7.c1, this.f.F, ((pd7) obj2).c);
            }
            Object obj3 = tacVar.H;
            if (obj3 != null) {
                this.f.E(obj3);
            }
        } else {
            switch (tacVar.d) {
                case 1:
                    i0(new UserInfoActivity());
                    return;
                case 2:
                    i0(new ThemeActivity(0));
                    return;
                case 3:
                    i0(new PrivacySettingsActivity());
                    return;
                case 4:
                case 14:
                default:
                    return;
                case 5:
                    i0(new NotificationsSettingsActivity());
                    return;
                case 6:
                    i0(new DataSettingsActivity());
                    return;
                case 7:
                    i0(new FiltersSetupActivity());
                    return;
                case 8:
                    i0(new SessionsActivity(0));
                    return;
                case 9:
                    i0(new t96());
                    return;
                case 10:
                    i0(new LanguageSelectActivity());
                    return;
                case 11:
                    i0(new PremiumPreviewFragment(0, "settings"));
                    return;
                case 12:
                    i0(new b2b());
                    return;
                case 13:
                    i0(new ikb());
                    return;
                case 15:
                    i0(new PremiumPreviewFragment(1, "settings"));
                    return;
                case 16:
                    yx4.g1(false, pj0.a(pdc.t0).b());
                    return;
                case 17:
                    showDialog(ij.R(this, this.resourceProvider));
                    return;
                case 18:
                    n01.u(getParentActivity(), sc6.M0(2131743885, null));
                    return;
                case 19:
                    n01.u(getParentActivity(), sc6.M0(2131746502, null));
                    return;
                case 20:
                    ProfileActivity.l3(getParentActivity(), false);
                    return;
                case 21:
                    ProfileActivity.l3(getParentActivity(), true);
                    return;
                case 22:
                    yc4.a();
                    return;
                case 23:
                    if (ce7.s1(this.currentAccount).x2()) {
                        i5.b(this.currentAccount);
                        return;
                    } else {
                        n01.u(getParentActivity(), sc6.M0(2131743883, null));
                        return;
                    }
                case 24:
                    presentFragment(new ur9(null, (byte) 0));
                    return;
                case 25:
                    i0(new otc());
                    return;
                case 26:
                    presentFragment(new ur9(null, (byte) 1));
                    return;
                case 27:
                    ?? eccVar = new ecc();
                    eccVar.e = true;
                    presentFragment((e) eccVar);
                    return;
            }
        }
    }

    @Override
    public final ff8 getCloseIntoObject() {
        return null;
    }

    @Override
    public final String getInitialSearchString() {
        return null;
    }

    @Override
    public final l99 getListViewForSimpleGlass() {
        return this.c;
    }

    public final boolean h0(tac tacVar, View view) {
        String str;
        Object obj = tacVar.H;
        if (obj instanceof TLRPC.TL_attachMenuBot) {
            xw0.l(this.currentAccount, ((TLRPC.TL_attachMenuBot) obj).bot_id, new vda(this, (byte) 2));
            return true;
        }
        if (tacVar.H(pea.class)) {
            Object obj2 = tacVar.H;
            if (obj2 instanceof ku8) {
                str = ((ku8) obj2).h;
            } else if (obj2 instanceof pd7) {
                str = ((pd7) obj2).c;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                gv5 K = gv5.K(this, view);
                K.b(2131232212, sc6.M0(2131751719, null), new x9a(this, str, (byte) 3), false);
                K.Z(this.c.Y0(view, false));
                K.c0();
                return true;
            }
        }
        return false;
    }

    public final void i0(e eVar) {
        LaunchActivity launchActivity;
        ActionBarLayout actionBarLayout;
        if (gl.P1() && (launchActivity = LaunchActivity.H1) != null && (actionBarLayout = launchActivity.r0) != null) {
            if (!actionBarLayout.getFragmentStack().isEmpty()) {
                while (actionBarLayout.getFragmentStack().size() - 1 > 0) {
                    actionBarLayout.c0((e) actionBarLayout.getFragmentStack().get(0), false);
                }
                actionBarLayout.j(false, false);
            }
            sl5 sl5Var = new sl5(eVar);
            sl5Var.c = true;
            sl5Var.g = true;
            actionBarLayout.R(sl5Var);
            return;
        }
        presentFragment(eVar);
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
    public final o05 j() {
        return getBaseSimpleGlass().c();
    }

    public final void j0(float f) {
        this.simpleActionBar.setTitlesAlpha(f);
        View view = this.Q;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    public final void k0(TLRPC.User user) {
        String str;
        if (this.H == null || this.f0 != -1) {
            return;
        }
        this.G.q(user);
        this.H.g(user, this.G);
        this.L.setText(cec.r(user));
        StringBuilder sb = new StringBuilder();
        if (user != null) {
            sb.append(d98.f().e("+" + user.phone));
        }
        String p = cec.p(user);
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
            str2 = sc6.a0(null, null, 2131743855, "v" + packageInfo.versionName + " (" + i2 + ")\n" + str);
        } catch (Exception e) {
            yc4.g(e, true);
        }
        textView.setText(str2);
    }

    public final void l0(boolean z, boolean z2) {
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
            tc5 tc5Var = this.r;
            if (z) {
                tc5Var.setVisibility(0);
                this.n.playTogether(ObjectAnimator.ofFloat(this.r, View.ALPHA, 1.0f));
            } else {
                animatorSet2.playTogether(ObjectAnimator.ofFloat(tc5Var, View.ALPHA, 0.0f));
            }
            this.n.setDuration(180L);
            this.n.addListener(new t3a((byte) 1, this, z));
            this.n.start();
            return;
        }
        tc5 tc5Var2 = this.r;
        if (z) {
            tc5Var2.setAlpha(1.0f);
            this.r.setVisibility(0);
            return;
        }
        tc5Var2.setAlpha(0.0f);
        this.r.setVisibility(4);
    }

    public final void m0(boolean r5, boolean r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gea.m0(boolean, boolean):void");
    }

    public final void n0() {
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
                zda zdaVar = this.F;
                float f3 = -gl.M(16.0f);
                po7 po7Var = zdaVar.n;
                if (po7Var != null && po7Var.c) {
                    f3 = po7Var.e.centerY();
                }
                float a = bwe.a((height - f3) / Math.max(1.0f, paddingTop - f3), 0.0f, 1.0f);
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
                    this.I.setAlpha(bwe.a(gl.y1(a, 0.75f, 1.0f), 0.0f, 1.0f) * f);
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

    public final void o0() {
        this.L.setTextColor(getThemedColor(pqb.G6));
        this.M.setTextColor(getThemedColor(pqb.y6));
        this.d.V();
        int themedColor = getThemedColor(pqb.d6);
        if (this.P.getBackground() == null || themedColor != this.T) {
            this.T = themedColor;
            this.P.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{pqb.p1(0.0f, themedColor), themedColor}));
        }
        this.c.invalidate();
    }

    @Override
    public final boolean onBackPressed(boolean z) {
        vna vnaVar = this.simpleActionBar;
        if (vnaVar.L) {
            if (z) {
                vnaVar.o(true);
                return false;
            }
            return false;
        }
        return super.onBackPressed(z);
    }

    @Override
    public final boolean onFragmentCreate() {
        hba hbaVar = this.S;
        if (hbaVar != null) {
            hbaVar.a();
            this.S = null;
        }
        ep7 notificationCenter = getNotificationCenter();
        notificationCenter.getClass();
        hba hbaVar2 = new hba(notificationCenter, this);
        hbaVar2.b(2);
        hbaVar2.b(ep7.A3);
        hbaVar2.b(ep7.s1);
        this.S = hbaVar2;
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
        hba hbaVar = this.S;
        if (hbaVar != null) {
            hbaVar.a();
            this.S = null;
        }
    }

    @Override
    public final void onResume() {
        super.onResume();
        ccc cccVar = this.c.g3;
        if (cccVar != null) {
            cccVar.O(false);
        }
    }

    @Override
    public final void t(int i, float f, float f2, c94 c94Var) {
        if (i == 0) {
            Y();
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
    public final void v() {
        this.c.B0(0);
    }

    @Override
    public final boolean x() {
        return false;
    }

    @Override
    public final void S() {
    }

    public gea() {
        this(null);
    }

    @Override
    public final void v0(float f, int i) {
    }
}
