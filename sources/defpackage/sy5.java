package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_account_setAccountTTL;
import org.telegram.tlgen.TLMethod_auth_reportMissingCode;
import org.telegram.tlgen.TLMethod_auth_requestPasswordRecovery;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.Switch;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class sy5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public sy5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        int i;
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Activity activity = (Activity) this.c;
        Drawable[] drawableArr = PhotoViewer.f9;
        if (!photoViewer.L0() && !photoViewer.r) {
            int i3 = photoViewer.O4;
            if (i3 >= 0 && i3 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.O4);
                if (obj instanceof xv6) {
                    xv6 xv6Var = (xv6) obj;
                    if (!xv6Var.b || xv6Var.d()) {
                        xv6Var.z = Boolean.valueOf(!xv6Var.c());
                        photoViewer.k1.setPhotoState(xv6Var.c());
                        boolean c = xv6Var.c();
                        in5 in5Var = photoViewer.l1;
                        if (in5Var != null) {
                            in5Var.f(true);
                            photoViewer.l1 = null;
                        }
                        if (photoViewer.F != null) {
                            photoViewer.l1 = new in5(photoViewer.F, 3);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            if (c) {
                                i = 2131746853;
                            } else {
                                i = 2131746852;
                            }
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) wi6.M0(i, null));
                            if (c) {
                                i2 = 2131231879;
                            } else {
                                i2 = 2131231881;
                            }
                            append.setSpan(new gp2(i2, 0), 0, 1, 33);
                            photoViewer.l1.u(append);
                            photoViewer.f0.addView(photoViewer.l1, n6f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                            photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                            photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                            in5 in5Var2 = photoViewer.l1;
                            in5Var2.r0 = new oh(in5Var2, (byte) 6);
                            in5Var2.d = 3500L;
                            in5Var2.x();
                        }
                        hqa.e1 = xv6Var.c();
                        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", hqa.e1).apply();
                        return;
                    }
                }
            }
            if (photoViewer.k1.getTag() == null) {
                if (photoViewer.r8) {
                    mac macVar = photoViewer.n1;
                    mac macVar2 = macVar;
                    if (macVar == null) {
                        mn8 mn8Var = photoViewer.f0;
                        ?? textView = new TextView(activity);
                        textView.d = new eyb(textView, (byte) 12);
                        textView.setBackgroundDrawable(p0c.Z(bm.M(3.0f), -871296751));
                        textView.setTextColor(-1);
                        textView.setTextSize(1, 14.0f);
                        textView.setPadding(bm.M(8.0f), bm.M(7.0f), bm.M(8.0f), bm.M(7.0f));
                        textView.setGravity(16);
                        mn8Var.addView((View) textView, n6f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                        textView.setVisibility(8);
                        photoViewer.n1 = textView;
                        macVar2 = textView;
                    }
                    macVar2.setText(wi6.M0(2131743060, "VideoQualityIsTooLow"));
                    mac macVar3 = photoViewer.n1;
                    zrc zrcVar = photoViewer.k1;
                    eyb eybVar = macVar3.d;
                    if (zrcVar != null) {
                        macVar3.a = zrcVar;
                        macVar3.a();
                        macVar3.c = true;
                        bm.r(eybVar);
                        bm.h3(eybVar, 2000L);
                        ViewPropertyAnimator viewPropertyAnimator = macVar3.b;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.setListener(null);
                            macVar3.b.cancel();
                            macVar3.b = null;
                        }
                        if (macVar3.getVisibility() != 0) {
                            macVar3.setAlpha(0.0f);
                            macVar3.setVisibility(0);
                            ViewPropertyAnimator listener = macVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                            macVar3.b = listener;
                            listener.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            photoViewer.i2(true);
            photoViewer.y1(1);
        }
    }

    @Override
    public final void onClick(View view) {
        o0c P0;
        int i;
        int i2;
        boolean z;
        int i3;
        char c;
        String a0;
        int i4;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Integer num;
        rg8 rg8Var;
        StringBuilder sb;
        long j;
        long j2;
        int i10;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                wy5 wy5Var = (wy5) this.b;
                fd9 fd9Var = (fd9) this.c;
                if (!om3.F4) {
                    om3.F4 = true;
                    boolean o = p0c.I.o();
                    boolean z4 = !o;
                    if (!o) {
                        P0 = p0c.P0("Night");
                    } else {
                        P0 = p0c.P0("Blue");
                    }
                    p0c.o = 0;
                    p0c.u1();
                    p0c.x();
                    cd9 cd9Var = wy5Var.w;
                    if (!o) {
                        i = cd9Var.e[0] - 1;
                    } else {
                        i = 0;
                    }
                    cd9Var.L(i);
                    fd9Var.d();
                    fd9Var.getLocationInWindow(r1);
                    int[] iArr = {(fd9Var.getMeasuredWidth() / 2) + iArr[0], (fd9Var.getMeasuredHeight() / 2) + iArr[1]};
                    xw7.e().k(279, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z4), fd9Var);
                    if (!o) {
                        i2 = 2131754746;
                    } else {
                        i2 = 2131754745;
                    }
                    fd9Var.setContentDescription(wi6.M0(i2, null));
                    return;
                }
                return;
            case 1:
                g16 g16Var = (g16) this.b;
                ((qj3) this.c).run();
                if (g16Var.Q) {
                    g16Var.v();
                    return;
                }
                return;
            case 2:
                ((g16) this.b).v();
                ((kx6) this.c).run();
                return;
            case 3:
                b36 b36Var = (b36) this.b;
                z26 z26Var = (z26) this.c;
                TLRPC.InputPeer l1 = pk7.u1(b36Var.a).l1(fc7.F1(b36Var.s1));
                if (b36Var.r1 == 2) {
                    if (b36Var.s1 != b36Var.t1) {
                        if (b36Var.o1.size() <= 1) {
                            z3 = false;
                        }
                        z26Var.a(l1, z3, false, false);
                    }
                } else {
                    b36Var.u1 = l1;
                }
                b36Var.dismiss();
                return;
            case 4:
                o46 o46Var = (o46) this.b;
                e eVar = (e) this.c;
                o46Var.R.dismiss();
                if (o46Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i11 = o46Var.d0;
                    if (i11 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i11 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    om3 om3Var = new om3(bundle);
                    om3Var.E2 = new t64(o46Var, om3Var, (byte) 10);
                    eVar.presentFragment(om3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", o46Var.d0);
                m71 m71Var = new m71(bundle2);
                m71Var.d = o46Var.g0;
                m71Var.Z();
                eVar.presentFragment(m71Var);
                return;
            case 5:
                e66[] e66VarArr = (e66[]) this.c;
                String str = LaunchActivity.G1;
                Integer num2 = (Integer) view.getTag();
                ((ti6[]) this.b)[0] = ((e66) view).getCurrentLocale();
                for (int i12 = 0; i12 < 2; i12++) {
                    e66 e66Var = e66VarArr[i12];
                    if (i12 == num2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    e66Var.a.a(z, true);
                }
                return;
            case 6:
                qb6 qb6Var = (qb6) this.b;
                Context context = (Context) this.c;
                e eVar2 = qb6Var.B2;
                int i13 = qb6Var.Y1;
                if (i13 != 11 && i13 != 34) {
                    if (i13 != 19 && i13 != 32 && !qb6Var.f1()) {
                        if (i13 != 18 && i13 != 20 && i13 != 24 && i13 != 25 && i13 != 26 && i13 != 29 && i13 != 22 && i13 != 23 && i13 != 21 && i13 != 27 && i13 != 28 && i13 != 30 && i13 != 35) {
                            if (!znc.h(qb6Var.a).p() && !pk7.u1(qb6Var.a).P3() && !qb6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, qb6.h1(i13)));
                                    qb6Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            qb6Var.dismiss();
                            return;
                        }
                        bm.g(qb6Var.X0());
                        qb6Var.dismiss();
                        return;
                    }
                    fi1 fi1Var = qb6Var.T1;
                    if (fi1Var.b) {
                        if (znc.h(qb6Var.a).p() && vo0.k()) {
                            fo0.i(qb6Var.R1, qb6Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, qb6Var.H0, context);
                        alertDialog$Builder.a.S = wi6.M0(2131746626, null);
                        if (qb6Var.e1()) {
                            i3 = 2131746624;
                        } else {
                            i3 = 2131746625;
                        }
                        alertDialog$Builder.a.U = bm.W2(wi6.M0(i3, null));
                        alertDialog$Builder.j(wi6.M0(2131752108, null), new bb6(qb6Var, (byte) 0));
                        alertDialog$Builder.g(wi6.M0(2131752564, null), new ad5((byte) 20));
                        alertDialog$Builder.o();
                        return;
                    } else if (fi1Var.a) {
                        if (fi1Var.c == 0) {
                            if (fi1Var.e && vo0.k()) {
                                qb6Var.W1 = true;
                                qb6Var.o2.e0 = false;
                                e eVar3 = qb6Var.n1;
                                fi1 fi1Var2 = qb6Var.T1;
                                ig9 ig9Var = new ig9(eVar3, fi1Var2.h, fi1Var2.k);
                                ig9Var.show();
                                ig9Var.G0 = new o1(qb6Var, (byte) 25);
                                return;
                            }
                            qb6Var.V0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(qb6Var.getContext());
                        mf0 mf0Var = new mf0(qb6Var.getContext());
                        mf0Var.setRoundRadius(bm.M(30.0f));
                        frameLayout.addView(mf0Var, n6f.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(p0c.v0(null, p0c.b5, false));
                        frameLayout.addView(new fb6(qb6Var.getContext(), paint, qb6Var.getContext().getDrawable(2131231132)), n6f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(qb6Var.getContext());
                        imageView.setImageResource(2131232070);
                        r1c.s(imageView, p0c.g6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, n6f.e(24, 24, 17));
                        mf0 mf0Var2 = new mf0(qb6Var.getContext());
                        mf0Var2.setRoundRadius(bm.M(30.0f));
                        frameLayout.addView(mf0Var2, n6f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(qb6Var.getContext());
                        frameLayout2.addView(frameLayout, n6f.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        r1c.X(textView, p0c.d5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, n6f.t(-1, -2, 0, 24, 80, 24, 0));
                        ad0 ad0Var = new ad0((k0c) null);
                        TLRPC.Chat M0 = pk7.u1(qb6Var.a).M0(Long.valueOf(-qb6Var.T1.c));
                        ad0Var.p(M0);
                        mf0Var.g(M0, ad0Var);
                        ad0 ad0Var2 = new ad0((k0c) null);
                        TLRPC.Chat M02 = pk7.u1(qb6Var.a).M0(Long.valueOf(-qb6Var.R1));
                        ad0Var2.p(M02);
                        mf0Var2.g(M02, ad0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        nu9.r("ReplaceBoostChannelDescription", null, 2131745860, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(wi6.M0(2131745862, null), new bb6(qb6Var, (byte) 1));
                        alertDialog$Builder2.g(wi6.M0(2131752564, null), new ad5((byte) 21));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i14 = fi1Var.f;
                        if (i14 != 0) {
                            fo0.g(i14);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                dk.x((Context) this.c, wi6.M0(2131750833, null), wi6.M0(2131745094, null), -1L, new rc6((bd6) this.b, (byte) 0));
                return;
            case 8:
                int i15 = 8;
                bd6 bd6Var = (bd6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (bd6Var.e == null) {
                    yc6 yc6Var = bd6Var.f;
                    if (yc6Var.e.h) {
                        int i16 = -bd6Var.N;
                        bd6Var.N = i16;
                        bm.E3(i16, yc6Var, null);
                        return;
                    }
                    kxb kxbVar = (kxb) view;
                    Switch r3 = kxbVar.e;
                    kxbVar.setChecked(!r3.h);
                    zc6 zc6Var = bd6Var.r;
                    if (r3.h) {
                        i15 = 0;
                    }
                    zc6Var.setVisibility(i15);
                    bm.r(runnableArr[0]);
                    boolean z5 = r3.h;
                    yc6 yc6Var2 = bd6Var.f;
                    if (z5) {
                        yc6Var2.setChecked(false);
                        bd6Var.f.setCheckBoxIcon(2131232543);
                        bd6Var.h.setText(wi6.M0(2131754186, null));
                        uc6 uc6Var = new uc6(bd6Var, (byte) 1);
                        runnableArr[0] = uc6Var;
                        bm.h3(uc6Var, 60L);
                        return;
                    }
                    yc6Var2.setCheckBoxIcon(0);
                    bd6Var.h.setText(wi6.M0(2131754187, null));
                    uc6 uc6Var2 = new uc6(bd6Var, (byte) 2);
                    runnableArr[0] = uc6Var2;
                    bm.g3(uc6Var2);
                    return;
                }
                return;
            case 9:
                ck6 ck6Var = (ck6) this.b;
                ck6Var.C0((xj6) this.c);
                wj6 wj6Var = ck6Var.P0;
                if (wj6Var != null) {
                    wj6Var.dismiss();
                    return;
                }
                return;
            case 10:
                nm6 nm6Var = (nm6) this.b;
                Context context2 = (Context) this.c;
                String string = nm6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i17 = lastIndexOf + 1;
                    obj.c = i17;
                    spannableStringBuilder.setSpan(new hzb(obj, 0), indexOf, i17, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = wi6.M0(2131748397, null);
                SpannableStringBuilder W2 = bm.W2(wi6.M0(2131748401, null));
                int i18 = nm6Var.H;
                int i19 = i18 / 86400;
                int i20 = i18 % 86400;
                int i21 = i20 / 3600;
                int i22 = (i20 % 3600) / 60;
                if (i19 == 0 && i21 == 0) {
                    i22 = Math.max(1, i22);
                }
                if (i19 != 0 && i21 != 0) {
                    c = 0;
                    a0 = wi6.a0(null, null, 2131748404, wi6.G(i19, "Days", new Object[0]), wi6.G(i21, "Hours", new Object[0]));
                } else {
                    c = 0;
                    if (i21 != 0 && i22 != 0) {
                        a0 = wi6.a0(null, null, 2131748404, wi6.G(i21, "Hours", new Object[0]), wi6.G(i22, "Minutes", new Object[0]));
                    } else if (i19 != 0) {
                        a0 = wi6.a0(null, null, 2131748403, wi6.G(i19, "Days", new Object[0]));
                    } else if (i21 != 0) {
                        a0 = wi6.a0(null, null, 2131748403, wi6.G(i19, "Hours", new Object[0]));
                    } else {
                        a0 = wi6.a0(null, null, 2131748403, wi6.G(i22, "Minutes", new Object[0]));
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = bm.n0(W2, charSequenceArr);
                alertDialog$Builder3.j(wi6.M0(2131748405, null), new c45(nm6Var, (byte) 27));
                alertDialog$Builder3.g(wi6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                return;
            case 11:
                vm6 vm6Var = (vm6) this.b;
                Context context3 = (Context) this.c;
                cp6 cp6Var = vm6Var.E;
                if (cp6Var.W.getTag() == null) {
                    if (vm6Var.n.has_recovery) {
                        cp6Var.K1(0, true);
                        TLMethod_auth_requestPasswordRecovery tLMethod_auth_requestPasswordRecovery = new TLMethod_auth_requestPasswordRecovery();
                        i4 = ((e) cp6Var).currentAccount;
                        ConnectionsManager.getInstance(i4).sendRequest(tLMethod_auth_requestPasswordRecovery, new tm6(vm6Var, (byte) 1), 10);
                        return;
                    }
                    bm.x1(vm6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = wi6.M0(2131745660, null);
                    alertDialog$Builder4.a.U = wi6.M0(2131745662, null);
                    alertDialog$Builder4.j(wi6.M0(2131751997, null), null);
                    alertDialog$Builder4.g(wi6.M0(2131745706, null), new c45(vm6Var, (byte) 28));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 12:
                fo6 fo6Var = (fo6) this.b;
                Context context4 = (Context) this.c;
                cp6 cp6Var2 = fo6Var.v0;
                if (cp6Var2.G == 4) {
                    if (!fo6Var.g0) {
                        mwa.f0(cp6Var2, new vc((byte) 10), true);
                        return;
                    }
                    return;
                }
                Bundle bundle3 = fo6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = fo6Var.s0) != null) {
                    cp6Var2.y1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!fo6Var.g0) {
                    do6 do6Var = fo6Var.w;
                    if ((do6Var == null || do6Var.getVisibility() == 8) && !fo6Var.l0) {
                        if (fo6Var.j0 == 0) {
                            TLMethod_auth_reportMissingCode tLMethod_auth_reportMissingCode = new TLMethod_auth_reportMissingCode();
                            tLMethod_auth_reportMissingCode.phone_number = fo6Var.d;
                            tLMethod_auth_reportMissingCode.phone_code_hash = fo6Var.c;
                            tLMethod_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tLMethod_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                            }
                            fo6Var.v0.getConnectionsManager().sendRequest(tLMethod_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = wi6.M0(2131745660, null);
                            alertDialog$Builder5.a.U = bm.W2(wi6.a0(null, null, 2131751401, fo6Var.b));
                            alertDialog$Builder5.h(wi6.M0(2131751402, null), new t64(fo6Var, context4, (byte) 27));
                            alertDialog$Builder5.j(wi6.M0(2131751997, null), null);
                            alertDialog$Builder5.g(wi6.M0(2131751404, null), new tn6(fo6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (fo6Var.v0.W.getTag() == null) {
                            fo6Var.v();
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else {
                    return;
                }
            case 13:
                bp6 bp6Var = (bp6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = bp6Var.R;
                if (toast != null) {
                    toast.cancel();
                    bp6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i23 = bp6Var.P;
                if (i23 > 0 && currentTimeMillis - bp6Var.Q > 1500) {
                    i5 = 0;
                    bp6Var.P = 0;
                    i6 = 0;
                } else {
                    i5 = 0;
                    i6 = i23;
                }
                int i24 = i6 + 1;
                bp6Var.P = i24;
                bp6Var.Q = currentTimeMillis;
                if (i24 >= 5) {
                    bp6Var.P = i5;
                    bp6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(bp6Var.getContext());
                    alertDialog$Builder6.a.S = wi6.M0(2131745070, null);
                    if (l21.a) {
                        i7 = 2131751595;
                    } else {
                        i7 = 2131751587;
                    }
                    alertDialog$Builder6.e(new String[]{wi6.M0(i7, null), wi6.M0(2131751569, null)}, new y30(bp6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i24 > 1) {
                    Toast makeText = Toast.makeText(context5, wi6.G(5 - i24, "DebugMenuLoginToast", new Object[0]), 0);
                    bp6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 14:
                fc7 fc7Var = (fc7) this.c;
                pe7 pe7Var = ((ne7) this.b).d;
                if (!pe7Var.d0(fc7Var)) {
                    pe7Var.getOrCreateStoryViewer().J(pe7Var.getParentActivity(), fc7Var.l, gib.a(pe7Var.f));
                    return;
                }
                return;
            case 15:
                ((su7) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 16:
                o01 o01Var = (o01) this.c;
                if (!((k28) this.b).c2) {
                    o01Var.run();
                    return;
                }
                return;
            case 17:
                r38 r38Var = (r38) this.b;
                cqc cqcVar = (cqc) this.c;
                l61 l61Var = r38Var.m1;
                if (l61Var.e0 && !l61Var.R) {
                    bm.x1(r38Var.j1);
                    cqcVar.a(Long.valueOf(r38Var.o1));
                    return;
                }
                return;
            case 18:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                EditTextBoldCursor editTextBoldCursor = passcodeActivity.h;
                if (atomicBoolean.get()) {
                    i8 = 144;
                } else {
                    i8 = 128;
                }
                editTextBoldCursor.setInputType(i8 | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                ImageView imageView2 = passcodeActivity.s;
                if (atomicBoolean.get()) {
                    i9 = p0c.f6;
                } else {
                    i9 = p0c.B6;
                }
                r1c.s(imageView2, i9, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 19:
                ((p) this.b).p0(view, (String) this.c);
                return;
            case 20:
                vg8 vg8Var = (vg8) this.b;
                ((hob) vg8Var.r1).h(new lv8(vg8Var.k0.f, 14, false));
                ((ry0) this.c).dismiss();
                return;
            case 21:
                vg8 vg8Var2 = (vg8) this.b;
                wib wibVar = (wib) this.c;
                qob qobVar = vg8Var2.k0;
                if (wibVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i25 = (wibVar.b.longValue() > 0L ? 1 : (wibVar.b.longValue() == 0L ? 0 : -1));
                    Long l = wibVar.b;
                    if (i25 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (wibVar.e && (num = wibVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        qobVar.L(new zv1(bundle4));
                        return;
                    }
                    qobVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                b41 Q = new j41(vg8Var2.D0, vg8Var2.c0).Q(2131624012, 36, wi6.M0(2131744142, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 22:
                vg8 vg8Var3 = ((qg8) this.b).x;
                l14 alert = ((zjb) this.c).getAlert();
                if (alert != null && (rg8Var = vg8Var3.r1) != null) {
                    ((hob) rg8Var).h(alert);
                    vg8Var3.U0.a();
                    return;
                }
                return;
            case 23:
                zh8 zh8Var = (zh8) this.b;
                k0c k0cVar = (k0c) this.c;
                ArrayList arrayList = zh8Var.B1;
                ArrayList arrayList2 = zh8Var.C1;
                e eVar4 = zh8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = zh8Var.D1;
                if (zh8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(zh8Var.getContext());
                    alertDialog$Builder7.a.S = wi6.M0(2131754437, null);
                    alertDialog$Builder7.g(wi6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{wi6.M0(2131751673, null), wi6.M0(2131754368, null)}, new uh8(zh8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", yx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        am amVar = (am) arrayList2.get(size);
                        boolean z6 = amVar.d;
                        ?? r15 = amVar.a;
                        if (z6) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = amVar.c(z2);
                            }
                            for (int i26 = z2; i26 < r15.size(); i26++) {
                                sb.insert(lastIndexOf2, ((String) r15.get(i26)) + "\n");
                            }
                        }
                        size--;
                        z2 = false;
                    }
                    j = 0;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        am amVar2 = (am) arrayList.get(size2);
                        boolean z7 = amVar2.d;
                        ArrayList arrayList3 = amVar2.a;
                        if (z7) {
                            for (int size3 = arrayList3.size() - 1; size3 >= 0; size3 += -1) {
                                sb.insert(lastIndexOf2, ((String) arrayList3.get(size3)) + "\n");
                            }
                        }
                    }
                    tL_userContact_old2.restriction_reason.clear();
                    TLRPC.RestrictionReason restrictionReason = new TLRPC.RestrictionReason();
                    restrictionReason.text = sb.toString();
                    restrictionReason.reason = "";
                    restrictionReason.platform = "";
                    tL_userContact_old2.restriction_reason.add(restrictionReason);
                } else {
                    j = 0;
                }
                boolean z8 = eVar4 instanceof zv1;
                if (z8) {
                    zv1 zv1Var = (zv1) eVar4;
                    if (zv1Var.U7()) {
                        dk.I(zh8Var.getContext(), zv1Var.a(), new oh8(zh8Var), k0cVar);
                        return;
                    }
                }
                if (z8) {
                    j2 = ((zv1) eVar4).a();
                } else {
                    j2 = j;
                }
                dk.X(zh8Var.a, j2, 1, new qc7(zh8Var, (byte) 15));
                return;
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                g16 g16Var2 = (g16) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    g16Var2.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof zv1) {
                        ((zv1) eVar5).X9(photoViewer.S4, false, true);
                    }
                    s11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, pk7.u1(photoViewer.U).n4.P2.f, false, false);
                    return;
                }
                return;
            case 25:
                a(view);
                return;
            case 26:
                q82.v0((zv1) this.c, 41026, new qc7((kr8) this.b, (byte) 16), null);
                return;
            case 27:
                ((g16) this.b).N((g16) this.c);
                return;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.J0.run();
                Integer num3 = (Integer) view.getTag();
                if (num3.intValue() == 0) {
                    i10 = 30;
                } else if (num3.intValue() == 1) {
                    i10 = 90;
                } else if (num3.intValue() == 2) {
                    i10 = 182;
                } else if (num3.intValue() == 3) {
                    i10 = 365;
                } else if (num3.intValue() == 4) {
                    i10 = 548;
                } else if (num3.intValue() == 5) {
                    i10 = 730;
                } else {
                    i10 = 0;
                }
                de deVar = new de(3, null, privacySettingsActivity.getParentActivity());
                deVar.j0 = false;
                deVar.show();
                TLMethod_account_setAccountTTL tLMethod_account_setAccountTTL = new TLMethod_account_setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                tLMethod_account_setAccountTTL.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i10;
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod_account_setAccountTTL, new lc8(privacySettingsActivity, deVar, tLMethod_account_setAccountTTL, (byte) 4));
                return;
            default:
                my8 my8Var = (my8) this.b;
                cd9 cd9Var2 = (cd9) this.c;
                boolean z9 = my8Var.w;
                my8Var.w = !z9;
                if (!z9) {
                    cd9Var2.I(36);
                    cd9Var2.L(69);
                } else {
                    cd9Var2.I(69);
                    cd9Var2.L(99);
                }
                cd9Var2.start();
                return;
        }
    }
}
