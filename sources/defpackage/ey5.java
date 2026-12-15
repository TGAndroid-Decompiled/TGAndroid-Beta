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
import org.telegram.tgnet.tl.TL_account;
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
public final class ey5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ey5(Object obj, Object obj2, byte b) {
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
        if (!photoViewer.K0() && !photoViewer.r) {
            int i3 = photoViewer.O4;
            if (i3 >= 0 && i3 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.O4);
                if (obj instanceof tu6) {
                    tu6 tu6Var = (tu6) obj;
                    if (!tu6Var.b || tu6Var.d()) {
                        tu6Var.z = Boolean.valueOf(!tu6Var.c());
                        photoViewer.k1.setPhotoState(tu6Var.c());
                        boolean c = tu6Var.c();
                        um5 um5Var = photoViewer.l1;
                        if (um5Var != null) {
                            um5Var.f(true);
                            photoViewer.l1 = null;
                        }
                        if (photoViewer.F != null) {
                            photoViewer.l1 = new um5(photoViewer.F, 3);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            if (c) {
                                i = 2131746903;
                            } else {
                                i = 2131746902;
                            }
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) hi6.M0(i, null));
                            if (c) {
                                i2 = 2131231875;
                            } else {
                                i2 = 2131231877;
                            }
                            append.setSpan(new ip2(i2, 0), 0, 1, 33);
                            photoViewer.l1.u(append);
                            photoViewer.f0.addView(photoViewer.l1, h3f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                            photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                            photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                            um5 um5Var2 = photoViewer.l1;
                            um5Var2.r0 = new oh(um5Var2, (byte) 6);
                            um5Var2.d = 3500L;
                            um5Var2.w();
                        }
                        goa.d1 = tu6Var.c();
                        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", goa.d1).apply();
                        return;
                    }
                }
            }
            if (photoViewer.k1.getTag() == null) {
                if (photoViewer.r8) {
                    t7c t7cVar = photoViewer.n1;
                    t7c t7cVar2 = t7cVar;
                    if (t7cVar == null) {
                        tl8 tl8Var = photoViewer.f0;
                        ?? textView = new TextView(activity);
                        textView.d = new cub(textView, (byte) 14);
                        textView.setBackgroundDrawable(cyb.Y(bm.M(3.0f), -871296751));
                        textView.setTextColor(-1);
                        textView.setTextSize(1, 14.0f);
                        textView.setPadding(bm.M(8.0f), bm.M(7.0f), bm.M(8.0f), bm.M(7.0f));
                        textView.setGravity(16);
                        tl8Var.addView((View) textView, h3f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                        textView.setVisibility(8);
                        photoViewer.n1 = textView;
                        t7cVar2 = textView;
                    }
                    t7cVar2.setText(hi6.M0(2131743141, "VideoQualityIsTooLow"));
                    t7c t7cVar3 = photoViewer.n1;
                    qoc qocVar = photoViewer.k1;
                    cub cubVar = t7cVar3.d;
                    if (qocVar != null) {
                        t7cVar3.a = qocVar;
                        t7cVar3.a();
                        t7cVar3.c = true;
                        bm.r(cubVar);
                        bm.g3(cubVar, 2000L);
                        ViewPropertyAnimator viewPropertyAnimator = t7cVar3.b;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.setListener(null);
                            t7cVar3.b.cancel();
                            t7cVar3.b = null;
                        }
                        if (t7cVar3.getVisibility() != 0) {
                            t7cVar3.setAlpha(0.0f);
                            t7cVar3.setVisibility(0);
                            ViewPropertyAnimator listener = t7cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                            t7cVar3.b = listener;
                            listener.start();
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            photoViewer.h2(true);
            photoViewer.x1(1);
        }
    }

    @Override
    public final void onClick(View view) {
        byb O0;
        int i;
        int i2;
        boolean z;
        int i3;
        char c;
        String a0;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Integer num;
        af8 af8Var;
        StringBuilder sb;
        long j;
        long j2;
        int i9;
        int i10 = 8;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                iy5 iy5Var = (iy5) this.b;
                gb9 gb9Var = (gb9) this.c;
                if (!om3.F4) {
                    om3.F4 = true;
                    boolean o = cyb.I.o();
                    boolean z4 = !o;
                    if (!o) {
                        O0 = cyb.O0("Night");
                    } else {
                        O0 = cyb.O0("Blue");
                    }
                    cyb.o = 0;
                    cyb.u1();
                    cyb.x();
                    db9 db9Var = iy5Var.w;
                    if (!o) {
                        i = db9Var.e[0] - 1;
                    } else {
                        i = 0;
                    }
                    db9Var.L(i);
                    gb9Var.d();
                    gb9Var.getLocationInWindow(r1);
                    int[] iArr = {(gb9Var.getMeasuredWidth() / 2) + iArr[0], (gb9Var.getMeasuredHeight() / 2) + iArr[1]};
                    rv7.e().k(276, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z4), gb9Var);
                    if (!o) {
                        i2 = 2131754746;
                    } else {
                        i2 = 2131754745;
                    }
                    gb9Var.setContentDescription(hi6.M0(i2, null));
                    return;
                }
                return;
            case 1:
                s06 s06Var = (s06) this.b;
                ((rj3) this.c).run();
                if (s06Var.Q) {
                    s06Var.v();
                    return;
                }
                return;
            case 2:
                ((s06) this.b).v();
                ((hw6) this.c).run();
                return;
            case 3:
                n26 n26Var = (n26) this.b;
                l26 l26Var = (l26) this.c;
                TLRPC.InputPeer j1 = lj7.s1(n26Var.a).j1(ab7.C1(n26Var.s1));
                if (n26Var.r1 == 2) {
                    if (n26Var.s1 != n26Var.t1) {
                        if (n26Var.o1.size() <= 1) {
                            z3 = false;
                        }
                        l26Var.a(j1, z3, false, false);
                    }
                } else {
                    n26Var.u1 = j1;
                }
                n26Var.dismiss();
                return;
            case 4:
                a46 a46Var = (a46) this.b;
                e eVar = (e) this.c;
                a46Var.R.dismiss();
                if (a46Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i11 = a46Var.d0;
                    if (i11 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i11 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    om3 om3Var = new om3(bundle);
                    om3Var.E2 = new u64(a46Var, om3Var, (byte) 10);
                    eVar.presentFragment(om3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", a46Var.d0);
                p71 p71Var = new p71(bundle2);
                p71Var.d = a46Var.g0;
                p71Var.a0();
                eVar.presentFragment(p71Var);
                return;
            case 5:
                p56[] p56VarArr = (p56[]) this.c;
                String str = LaunchActivity.D1;
                Integer num2 = (Integer) view.getTag();
                ((ei6[]) this.b)[0] = ((p56) view).getCurrentLocale();
                for (int i12 = 0; i12 < 2; i12++) {
                    p56 p56Var = p56VarArr[i12];
                    if (i12 == num2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    p56Var.a.a(z, true);
                }
                return;
            case 6:
                bb6 bb6Var = (bb6) this.b;
                Context context = (Context) this.c;
                e eVar2 = bb6Var.B2;
                int i13 = bb6Var.Y1;
                if (i13 != 11 && i13 != 34) {
                    if (i13 != 19 && i13 != 32 && !bb6Var.e1()) {
                        if (i13 != 18 && i13 != 20 && i13 != 24 && i13 != 25 && i13 != 26 && i13 != 29 && i13 != 22 && i13 != 23 && i13 != 21 && i13 != 27 && i13 != 28 && i13 != 30 && i13 != 35) {
                            if (!dlc.h(bb6Var.a).p() && !lj7.s1(bb6Var.a).N3() && !bb6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, bb6.g1(i13)));
                                    bb6Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            bb6Var.dismiss();
                            return;
                        }
                        bm.g(bb6Var.W0());
                        bb6Var.dismiss();
                        return;
                    }
                    ii1 ii1Var = bb6Var.T1;
                    if (ii1Var.b) {
                        if (dlc.h(bb6Var.a).p() && xo0.k()) {
                            ho0.i(bb6Var.R1, bb6Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bb6Var.H0, context);
                        alertDialog$Builder.a.S = hi6.M0(2131746676, null);
                        if (bb6Var.d1()) {
                            i3 = 2131746674;
                        } else {
                            i3 = 2131746675;
                        }
                        alertDialog$Builder.a.U = bm.V2(hi6.M0(i3, null));
                        alertDialog$Builder.j(hi6.M0(2131752111, null), new ma6(bb6Var, (byte) 0));
                        alertDialog$Builder.g(hi6.M0(2131752564, null), new g95((byte) 21));
                        alertDialog$Builder.o();
                        return;
                    } else if (ii1Var.a) {
                        if (ii1Var.c == 0) {
                            if (ii1Var.e && xo0.k()) {
                                bb6Var.W1 = true;
                                bb6Var.o2.e0 = false;
                                e eVar3 = bb6Var.n1;
                                ii1 ii1Var2 = bb6Var.T1;
                                ke9 ke9Var = new ke9(eVar3, ii1Var2.h, ii1Var2.k);
                                ke9Var.show();
                                ke9Var.G0 = new o1(bb6Var, (byte) 25);
                                return;
                            }
                            bb6Var.U0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(bb6Var.getContext());
                        mf0 mf0Var = new mf0(bb6Var.getContext());
                        mf0Var.setRoundRadius(bm.M(30.0f));
                        frameLayout.addView(mf0Var, h3f.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(cyb.v0(null, cyb.b5, false));
                        frameLayout.addView(new qa6(bb6Var.getContext(), paint, bb6Var.getContext().getDrawable(2131231132)), h3f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(bb6Var.getContext());
                        imageView.setImageResource(2131232066);
                        ezb.s(imageView, cyb.g6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, h3f.e(24, 24, 17));
                        mf0 mf0Var2 = new mf0(bb6Var.getContext());
                        mf0Var2.setRoundRadius(bm.M(30.0f));
                        frameLayout.addView(mf0Var2, h3f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(bb6Var.getContext());
                        frameLayout2.addView(frameLayout, h3f.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        ezb.X(textView, cyb.d5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, h3f.t(-1, -2, 0, 24, 80, 24, 0));
                        ad0 ad0Var = new ad0((yxb) null);
                        TLRPC.Chat M0 = lj7.s1(bb6Var.a).M0(Long.valueOf(-bb6Var.T1.c));
                        ad0Var.p(M0);
                        mf0Var.g(M0, ad0Var);
                        ad0 ad0Var2 = new ad0((yxb) null);
                        TLRPC.Chat M02 = lj7.s1(bb6Var.a).M0(Long.valueOf(-bb6Var.R1));
                        ad0Var2.p(M02);
                        mf0Var2.g(M02, ad0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        ps9.q("ReplaceBoostChannelDescription", null, 2131745910, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(hi6.M0(2131745912, null), new ma6(bb6Var, (byte) 1));
                        alertDialog$Builder2.g(hi6.M0(2131752564, null), new g95((byte) 22));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i14 = ii1Var.f;
                        if (i14 != 0) {
                            ho0.g(i14);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                dk.x((Context) this.c, hi6.M0(2131750836, null), hi6.M0(2131745144, null), -1L, new cc6((mc6) this.b, (byte) 0));
                return;
            case 8:
                mc6 mc6Var = (mc6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (mc6Var.e == null) {
                    jc6 jc6Var = mc6Var.f;
                    if (jc6Var.e.h) {
                        int i15 = -mc6Var.N;
                        mc6Var.N = i15;
                        bm.D3(i15, jc6Var, null);
                        return;
                    }
                    avb avbVar = (avb) view;
                    Switch r3 = avbVar.e;
                    avbVar.setChecked(!r3.h);
                    kc6 kc6Var = mc6Var.r;
                    if (r3.h) {
                        i10 = 0;
                    }
                    kc6Var.setVisibility(i10);
                    bm.r(runnableArr[0]);
                    boolean z5 = r3.h;
                    jc6 jc6Var2 = mc6Var.f;
                    if (z5) {
                        jc6Var2.setChecked(false);
                        mc6Var.f.setCheckBoxIcon(2131232539);
                        mc6Var.h.setText(hi6.M0(2131754186, null));
                        fc6 fc6Var = new fc6(mc6Var, (byte) 1);
                        runnableArr[0] = fc6Var;
                        bm.g3(fc6Var, 60L);
                        return;
                    }
                    jc6Var2.setCheckBoxIcon(0);
                    mc6Var.h.setText(hi6.M0(2131754187, null));
                    fc6 fc6Var2 = new fc6(mc6Var, (byte) 2);
                    runnableArr[0] = fc6Var2;
                    bm.f3(fc6Var2);
                    return;
                }
                return;
            case 9:
                nj6 nj6Var = (nj6) this.b;
                nj6Var.C0((ij6) this.c);
                hj6 hj6Var = nj6Var.P0;
                if (hj6Var != null) {
                    hj6Var.dismiss();
                    return;
                }
                return;
            case 10:
                xl6 xl6Var = (xl6) this.b;
                Context context2 = (Context) this.c;
                String string = xl6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i16 = lastIndexOf + 1;
                    obj.c = i16;
                    spannableStringBuilder.setSpan(new wwb(obj, 0), indexOf, i16, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = hi6.M0(2131748446, null);
                SpannableStringBuilder V2 = bm.V2(hi6.M0(2131748450, null));
                int i17 = xl6Var.H;
                int i18 = i17 / 86400;
                int i19 = i17 % 86400;
                int i20 = i19 / 3600;
                int i21 = (i19 % 3600) / 60;
                if (i18 == 0 && i20 == 0) {
                    i21 = Math.max(1, i21);
                }
                if (i18 != 0 && i20 != 0) {
                    c = 0;
                    a0 = hi6.a0(null, null, 2131748453, hi6.G(i18, "Days", new Object[0]), hi6.G(i20, "Hours", new Object[0]));
                } else {
                    c = 0;
                    if (i20 != 0 && i21 != 0) {
                        a0 = hi6.a0(null, null, 2131748453, hi6.G(i20, "Hours", new Object[0]), hi6.G(i21, "Minutes", new Object[0]));
                    } else if (i18 != 0) {
                        a0 = hi6.a0(null, null, 2131748452, hi6.G(i18, "Days", new Object[0]));
                    } else if (i20 != 0) {
                        a0 = hi6.a0(null, null, 2131748452, hi6.G(i18, "Hours", new Object[0]));
                    } else {
                        a0 = hi6.a0(null, null, 2131748452, hi6.G(i21, "Minutes", new Object[0]));
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = bm.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(hi6.M0(2131748454, null), new z55(xl6Var, (byte) 26));
                alertDialog$Builder3.g(hi6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                return;
            case 11:
                fm6 fm6Var = (fm6) this.b;
                Context context3 = (Context) this.c;
                ko6 ko6Var = fm6Var.E;
                if (ko6Var.W.getTag() == null) {
                    if (fm6Var.n.has_recovery) {
                        ko6Var.C1(0, true);
                        ConnectionsManager.getInstance(ko6.z0(ko6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new dm6(fm6Var, (byte) 1), 10);
                        return;
                    }
                    bm.w1(fm6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = hi6.M0(2131745710, null);
                    alertDialog$Builder4.a.U = hi6.M0(2131745712, null);
                    alertDialog$Builder4.j(hi6.M0(2131752000, null), null);
                    alertDialog$Builder4.g(hi6.M0(2131745756, null), new z55(fm6Var, (byte) 27));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 12:
                on6 on6Var = (on6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = on6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = on6Var.s0) != null) {
                    on6Var.v0.r1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!on6Var.g0) {
                    mn6 mn6Var = on6Var.w;
                    if ((mn6Var == null || mn6Var.getVisibility() == 8) && !on6Var.l0) {
                        if (on6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = on6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = on6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                bg4.g(e, true);
                            }
                            on6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = hi6.M0(2131745710, null);
                            alertDialog$Builder5.a.U = bm.V2(hi6.a0(null, null, 2131751404, on6Var.b));
                            alertDialog$Builder5.h(hi6.M0(2131751405, null), new u64(on6Var, context4, (byte) 27));
                            alertDialog$Builder5.j(hi6.M0(2131752000, null), null);
                            alertDialog$Builder5.g(hi6.M0(2131751407, null), new dn6(on6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (on6Var.v0.W.getTag() == null) {
                            on6Var.v();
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
                jo6 jo6Var = (jo6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = jo6Var.R;
                if (toast != null) {
                    toast.cancel();
                    jo6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i22 = jo6Var.P;
                if (i22 > 0 && currentTimeMillis - jo6Var.Q > 1500) {
                    i4 = 0;
                    jo6Var.P = 0;
                    i5 = 0;
                } else {
                    i4 = 0;
                    i5 = i22;
                }
                int i23 = i5 + 1;
                jo6Var.P = i23;
                jo6Var.Q = currentTimeMillis;
                if (i23 >= 5) {
                    jo6Var.P = i4;
                    jo6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(jo6Var.getContext());
                    alertDialog$Builder6.a.S = hi6.M0(2131745120, null);
                    if (o21.a) {
                        i6 = 2131751598;
                    } else {
                        i6 = 2131751590;
                    }
                    alertDialog$Builder6.e(new String[]{hi6.M0(i6, null), hi6.M0(2131751572, null)}, new y30(jo6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i23 > 1) {
                    Toast makeText = Toast.makeText(context5, hi6.G(5 - i23, "DebugMenuLoginToast", new Object[0]), 0);
                    jo6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 14:
                ab7 ab7Var = (ab7) this.c;
                ld7 ld7Var = ((jd7) this.b).d;
                if (!ld7Var.e0(ab7Var)) {
                    ld7Var.getOrCreateStoryViewer().J(ld7Var.getParentActivity(), ab7Var.l, jgb.a(ld7Var.f));
                    return;
                }
                return;
            case 15:
                ((mt7) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 16:
                r01 r01Var = (r01) this.c;
                if (!((u08) this.b).c2) {
                    r01Var.run();
                    return;
                }
                return;
            case 17:
                b28 b28Var = (b28) this.b;
                xmc xmcVar = (xmc) this.c;
                o61 o61Var = b28Var.m1;
                if (o61Var.e0 && !o61Var.R) {
                    bm.w1(b28Var.j1);
                    xmcVar.a(Long.valueOf(b28Var.o1));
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
                    i7 = 144;
                } else {
                    i7 = 128;
                }
                editTextBoldCursor.setInputType(i7 | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                ImageView imageView2 = passcodeActivity.s;
                if (atomicBoolean.get()) {
                    i8 = cyb.f6;
                } else {
                    i8 = cyb.B6;
                }
                ezb.s(imageView2, i8, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 19:
                ((p) this.b).p0(view, (String) this.c);
                return;
            case 20:
                ef8 ef8Var = (ef8) this.b;
                ((emb) ef8Var.r1).h(new rt8(ef8Var.k0.f, 14, false));
                ((vy0) this.c).dismiss();
                return;
            case 21:
                ef8 ef8Var2 = (ef8) this.b;
                zgb zgbVar = (zgb) this.c;
                nmb nmbVar = ef8Var2.k0;
                if (zgbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i24 = (zgbVar.b.longValue() > 0L ? 1 : (zgbVar.b.longValue() == 0L ? 0 : -1));
                    Long l = zgbVar.b;
                    if (i24 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (zgbVar.e && (num = zgbVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        nmbVar.L(new gw1(bundle4));
                        return;
                    }
                    nmbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                e41 Q = new m41(ef8Var2.D0, ef8Var2.c0).Q(2131624012, 36, hi6.M0(2131744221, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 22:
                ef8 ef8Var3 = ((ze8) this.b).x;
                l14 alert = ((vhb) this.c).getAlert();
                if (alert != null && (af8Var = ef8Var3.r1) != null) {
                    ((emb) af8Var).h(alert);
                    ef8Var3.U0.a();
                    return;
                }
                return;
            case 23:
                hg8 hg8Var = (hg8) this.b;
                yxb yxbVar = (yxb) this.c;
                ArrayList arrayList = hg8Var.B1;
                ArrayList arrayList2 = hg8Var.C1;
                e eVar4 = hg8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = hg8Var.D1;
                if (hg8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(hg8Var.getContext());
                    alertDialog$Builder7.a.S = hi6.M0(2131754437, null);
                    alertDialog$Builder7.g(hi6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{hi6.M0(2131751676, null), hi6.M0(2131754368, null)}, new dg8(hg8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", by2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        am amVar = (am) arrayList2.get(size);
                        boolean z6 = amVar.d;
                        ?? r4 = amVar.a;
                        if (z6) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = amVar.c(z2);
                            }
                            for (int i25 = z2; i25 < r4.size(); i25++) {
                                sb.insert(lastIndexOf2, ((String) r4.get(i25)) + "\n");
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
                boolean z8 = eVar4 instanceof gw1;
                if (z8) {
                    gw1 gw1Var = (gw1) eVar4;
                    if (gw1Var.T7()) {
                        dk.I(hg8Var.getContext(), gw1Var.a(), new xf8(hg8Var), yxbVar);
                        return;
                    }
                }
                if (z8) {
                    j2 = ((gw1) eVar4).a();
                } else {
                    j2 = j;
                }
                dk.X(hg8Var.a, j2, 1, new lb7(hg8Var, (byte) 15));
                return;
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                s06 s06Var2 = (s06) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    s06Var2.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof gw1) {
                        ((gw1) eVar5).V9(photoViewer.S4, false, true);
                    }
                    v11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, lj7.s1(photoViewer.U).n4.J2.f, false, false);
                    return;
                }
                return;
            case 25:
                a(view);
                return;
            case 26:
                v82.v0((gw1) this.c, 41026, new lb7((rp8) this.b, (byte) 16), null);
                return;
            case 27:
                ((s06) this.b).N((s06) this.c);
                return;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.J0.run();
                Integer num3 = (Integer) view.getTag();
                if (num3.intValue() == 0) {
                    i9 = 30;
                } else if (num3.intValue() == 1) {
                    i9 = 90;
                } else if (num3.intValue() == 2) {
                    i9 = 182;
                } else if (num3.intValue() == 3) {
                    i9 = 365;
                } else if (num3.intValue() == 4) {
                    i9 = 548;
                } else if (num3.intValue() == 5) {
                    i9 = 730;
                } else {
                    i9 = 0;
                }
                de deVar = new de(3, null, privacySettingsActivity.getParentActivity());
                deVar.j0 = false;
                deVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i9;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new hw8(privacySettingsActivity, deVar, setaccountttl, (byte) 1));
                return;
            default:
                uw8 uw8Var = (uw8) this.b;
                db9 db9Var2 = (db9) this.c;
                boolean z9 = uw8Var.w;
                uw8Var.w = !z9;
                if (!z9) {
                    db9Var2.I(36);
                    db9Var2.L(69);
                } else {
                    db9Var2.I(69);
                    db9Var2.L(99);
                }
                db9Var2.start();
                return;
        }
    }
}
