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
public final class cy5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public cy5(Object obj, Object obj2, byte b) {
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
                if (obj instanceof qu6) {
                    qu6 qu6Var = (qu6) obj;
                    if (!qu6Var.b || qu6Var.d()) {
                        qu6Var.z = Boolean.valueOf(!qu6Var.c());
                        photoViewer.k1.setPhotoState(qu6Var.c());
                        boolean c = qu6Var.c();
                        sm5 sm5Var = photoViewer.l1;
                        if (sm5Var != null) {
                            sm5Var.f(true);
                            photoViewer.l1 = null;
                        }
                        if (photoViewer.F != null) {
                            photoViewer.l1 = new sm5(photoViewer.F, 3);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            if (c) {
                                i = 2131746903;
                            } else {
                                i = 2131746902;
                            }
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) fi6.M0(i, null));
                            if (c) {
                                i2 = 2131231875;
                            } else {
                                i2 = 2131231877;
                            }
                            append.setSpan(new ip2(i2, 0), 0, 1, 33);
                            photoViewer.l1.u(append);
                            photoViewer.f0.addView(photoViewer.l1, x2f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                            photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                            photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                            sm5 sm5Var2 = photoViewer.l1;
                            sm5Var2.r0 = new oh(sm5Var2, (byte) 6);
                            sm5Var2.d = 3500L;
                            sm5Var2.w();
                        }
                        doa.d1 = qu6Var.c();
                        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", doa.d1).apply();
                        return;
                    }
                }
            }
            if (photoViewer.k1.getTag() == null) {
                if (photoViewer.r8) {
                    m7c m7cVar = photoViewer.n1;
                    m7c m7cVar2 = m7cVar;
                    if (m7cVar == null) {
                        ql8 ql8Var = photoViewer.f0;
                        ?? textView = new TextView(activity);
                        textView.d = new vtb(textView, (byte) 14);
                        textView.setBackgroundDrawable(vxb.Y(bm.M(3.0f), -871296751));
                        textView.setTextColor(-1);
                        textView.setTextSize(1, 14.0f);
                        textView.setPadding(bm.M(8.0f), bm.M(7.0f), bm.M(8.0f), bm.M(7.0f));
                        textView.setGravity(16);
                        ql8Var.addView((View) textView, x2f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                        textView.setVisibility(8);
                        photoViewer.n1 = textView;
                        m7cVar2 = textView;
                    }
                    m7cVar2.setText(fi6.M0(2131743141, "VideoQualityIsTooLow"));
                    m7c m7cVar3 = photoViewer.n1;
                    joc jocVar = photoViewer.k1;
                    vtb vtbVar = m7cVar3.d;
                    if (jocVar != null) {
                        m7cVar3.a = jocVar;
                        m7cVar3.a();
                        m7cVar3.c = true;
                        bm.r(vtbVar);
                        bm.g3(vtbVar, 2000L);
                        ViewPropertyAnimator viewPropertyAnimator = m7cVar3.b;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.setListener(null);
                            m7cVar3.b.cancel();
                            m7cVar3.b = null;
                        }
                        if (m7cVar3.getVisibility() != 0) {
                            m7cVar3.setAlpha(0.0f);
                            m7cVar3.setVisibility(0);
                            ViewPropertyAnimator listener = m7cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                            m7cVar3.b = listener;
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
        uxb O0;
        int i;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        char c;
        char c2;
        String a0;
        int i4;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        Integer num;
        xe8 xe8Var;
        StringBuilder sb;
        long j;
        int i10;
        long j2;
        int i11;
        boolean z3 = false;
        int i12 = 1;
        switch (this.a) {
            case 0:
                gy5 gy5Var = (gy5) this.b;
                db9 db9Var = (db9) this.c;
                if (!nm3.F4) {
                    nm3.F4 = true;
                    boolean o = vxb.I.o();
                    boolean z4 = !o;
                    if (!o) {
                        O0 = vxb.O0("Night");
                    } else {
                        O0 = vxb.O0("Blue");
                    }
                    vxb.o = 0;
                    vxb.u1();
                    vxb.x();
                    ab9 ab9Var = gy5Var.w;
                    ab9Var.L(!o ? ab9Var.e[0] - 1 : 0);
                    db9Var.d();
                    db9Var.getLocationInWindow(r1);
                    int[] iArr = {(db9Var.getMeasuredWidth() / 2) + iArr[0], (db9Var.getMeasuredHeight() / 2) + iArr[1]};
                    ov7.e().k(276, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z4), db9Var);
                    if (!o) {
                        i = 2131754746;
                    } else {
                        i = 2131754745;
                    }
                    db9Var.setContentDescription(fi6.M0(i, null));
                    return;
                }
                return;
            case 1:
                q06 q06Var = (q06) this.b;
                ((qj3) this.c).run();
                if (q06Var.Q) {
                    q06Var.v();
                    return;
                }
                return;
            case 2:
                ((q06) this.b).v();
                ((ew6) this.c).run();
                return;
            case 3:
                l26 l26Var = (l26) this.b;
                j26 j26Var = (j26) this.c;
                TLRPC.InputPeer j1 = ij7.s1(l26Var.a).j1(xa7.C1(l26Var.s1));
                if (l26Var.r1 == 2) {
                    if (l26Var.s1 != l26Var.t1) {
                        if (l26Var.o1.size() > 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        j26Var.a(j1, z, false, false);
                    }
                } else {
                    l26Var.u1 = j1;
                }
                l26Var.dismiss();
                return;
            case 4:
                y36 y36Var = (y36) this.b;
                e eVar = (e) this.c;
                y36Var.R.dismiss();
                if (y36Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i13 = y36Var.d0;
                    if (i13 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i13 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    nm3 nm3Var = new nm3(bundle);
                    nm3Var.E2 = new s64(y36Var, nm3Var, (byte) 10);
                    eVar.presentFragment(nm3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", y36Var.d0);
                p71 p71Var = new p71(bundle2);
                p71Var.d = y36Var.g0;
                p71Var.a0();
                eVar.presentFragment(p71Var);
                return;
            case 5:
                n56[] n56VarArr = (n56[]) this.c;
                String str = LaunchActivity.D1;
                Integer num2 = (Integer) view.getTag();
                ((ci6[]) this.b)[0] = ((n56) view).getCurrentLocale();
                for (int i14 = 0; i14 < 2; i14++) {
                    n56 n56Var = n56VarArr[i14];
                    if (i14 == num2.intValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    n56Var.a.a(z2, true);
                }
                return;
            case 6:
                za6 za6Var = (za6) this.b;
                Context context = (Context) this.c;
                e eVar2 = za6Var.B2;
                int i15 = za6Var.Y1;
                if (i15 != 11 && i15 != 34) {
                    if (i15 != 19 && i15 != 32 && !za6Var.e1()) {
                        if (i15 != 18 && i15 != 20 && i15 != 24 && i15 != 25 && i15 != 26 && i15 != 29 && i15 != 22 && i15 != 23 && i15 != 21 && i15 != 27 && i15 != 28 && i15 != 30 && i15 != 35) {
                            if (!wkc.h(za6Var.a).p() && !ij7.s1(za6Var.a).N3() && !za6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, za6.g1(i15)));
                                    za6Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            za6Var.dismiss();
                            return;
                        }
                        bm.g(za6Var.W0());
                        za6Var.dismiss();
                        return;
                    }
                    ii1 ii1Var = za6Var.T1;
                    if (ii1Var.b) {
                        if (wkc.h(za6Var.a).p() && xo0.k()) {
                            ho0.i(za6Var.R1, za6Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, za6Var.H0, context);
                        alertDialog$Builder.a.S = fi6.M0(2131746676, null);
                        if (za6Var.d1()) {
                            i2 = 2131746674;
                        } else {
                            i2 = 2131746675;
                        }
                        alertDialog$Builder.a.U = bm.V2(fi6.M0(i2, null));
                        alertDialog$Builder.j(fi6.M0(2131752111, null), new ka6(za6Var, (byte) 0));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), new e95((byte) 21));
                        alertDialog$Builder.o();
                        return;
                    } else if (ii1Var.a) {
                        if (ii1Var.c == 0) {
                            if (ii1Var.e && xo0.k()) {
                                za6Var.W1 = true;
                                za6Var.o2.e0 = false;
                                e eVar3 = za6Var.n1;
                                ii1 ii1Var2 = za6Var.T1;
                                he9 he9Var = new he9(eVar3, ii1Var2.h, ii1Var2.k);
                                he9Var.show();
                                he9Var.G0 = new o1(za6Var, (byte) 25);
                                return;
                            }
                            za6Var.U0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(za6Var.getContext());
                        mf0 mf0Var = new mf0(za6Var.getContext());
                        mf0Var.setRoundRadius(bm.M(30.0f));
                        frameLayout.addView(mf0Var, x2f.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(vxb.v0(null, vxb.b5, false));
                        frameLayout.addView(new oa6(za6Var.getContext(), paint, za6Var.getContext().getDrawable(2131231132)), x2f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(za6Var.getContext());
                        imageView.setImageResource(2131232066);
                        xyb.s(imageView, vxb.g6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, x2f.e(24, 24, 17));
                        mf0 mf0Var2 = new mf0(za6Var.getContext());
                        mf0Var2.setRoundRadius(bm.M(30.0f));
                        frameLayout.addView(mf0Var2, x2f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(za6Var.getContext());
                        frameLayout2.addView(frameLayout, x2f.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        xyb.X(textView, vxb.d5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, x2f.t(-1, -2, 0, 24, 80, 24, 0));
                        ad0 ad0Var = new ad0((rxb) null);
                        TLRPC.Chat M0 = ij7.s1(za6Var.a).M0(Long.valueOf(-za6Var.T1.c));
                        ad0Var.p(M0);
                        mf0Var.g(M0, ad0Var);
                        ad0 ad0Var2 = new ad0((rxb) null);
                        TLRPC.Chat M02 = ij7.s1(za6Var.a).M0(Long.valueOf(-za6Var.R1));
                        ad0Var2.p(M02);
                        mf0Var2.g(M02, ad0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        ms9.q("ReplaceBoostChannelDescription", null, 2131745910, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(fi6.M0(2131745912, null), new ka6(za6Var, (byte) 1));
                        alertDialog$Builder2.g(fi6.M0(2131752564, null), new e95((byte) 22));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i16 = ii1Var.f;
                        if (i16 != 0) {
                            ho0.g(i16);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                dk.x((Context) this.c, fi6.M0(2131750836, null), fi6.M0(2131745144, null), -1L, new ac6((kc6) this.b, (byte) 0));
                return;
            case 8:
                kc6 kc6Var = (kc6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (kc6Var.e == null) {
                    hc6 hc6Var = kc6Var.f;
                    if (hc6Var.e.h) {
                        int i17 = -kc6Var.N;
                        kc6Var.N = i17;
                        bm.D3(i17, hc6Var, null);
                        return;
                    }
                    tub tubVar = (tub) view;
                    Switch r3 = tubVar.e;
                    tubVar.setChecked(!r3.h);
                    ic6 ic6Var = kc6Var.r;
                    if (r3.h) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    ic6Var.setVisibility(i3);
                    bm.r(runnableArr[0]);
                    boolean z5 = r3.h;
                    hc6 hc6Var2 = kc6Var.f;
                    if (z5) {
                        hc6Var2.setChecked(false);
                        kc6Var.f.setCheckBoxIcon(2131232539);
                        kc6Var.h.setText(fi6.M0(2131754186, null));
                        dc6 dc6Var = new dc6(kc6Var, (byte) 1);
                        runnableArr[0] = dc6Var;
                        bm.g3(dc6Var, 60L);
                        return;
                    }
                    hc6Var2.setCheckBoxIcon(0);
                    kc6Var.h.setText(fi6.M0(2131754187, null));
                    dc6 dc6Var2 = new dc6(kc6Var, (byte) 2);
                    runnableArr[0] = dc6Var2;
                    bm.f3(dc6Var2);
                    return;
                }
                return;
            case 9:
                lj6 lj6Var = (lj6) this.b;
                lj6Var.C0((gj6) this.c);
                fj6 fj6Var = lj6Var.P0;
                if (fj6Var != null) {
                    fj6Var.dismiss();
                    return;
                }
                return;
            case 10:
                vl6 vl6Var = (vl6) this.b;
                Context context2 = (Context) this.c;
                String string = vl6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i18 = lastIndexOf + 1;
                    obj.c = i18;
                    spannableStringBuilder.setSpan(new pwb(obj, 0), indexOf, i18, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = fi6.M0(2131748446, null);
                SpannableStringBuilder V2 = bm.V2(fi6.M0(2131748450, null));
                int i19 = vl6Var.H;
                int i20 = i19 / 86400;
                int i21 = i19 % 86400;
                int i22 = i21 / 3600;
                int i23 = (i21 % 3600) / 60;
                if (i20 == 0 && i22 == 0) {
                    i23 = Math.max(1, i23);
                }
                if (i20 != 0 && i22 != 0) {
                    c = 0;
                    a0 = fi6.a0(null, null, 2131748453, fi6.G(i20, "Days", new Object[0]), fi6.G(i22, "Hours", new Object[0]));
                    c2 = 1;
                } else {
                    c = 0;
                    if (i22 != 0 && i23 != 0) {
                        c2 = 1;
                        a0 = fi6.a0(null, null, 2131748453, fi6.G(i22, "Hours", new Object[0]), fi6.G(i23, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        if (i20 != 0) {
                            a0 = fi6.a0(null, null, 2131748452, fi6.G(i20, "Days", new Object[0]));
                        } else if (i22 != 0) {
                            a0 = fi6.a0(null, null, 2131748452, fi6.G(i20, "Hours", new Object[0]));
                        } else {
                            a0 = fi6.a0(null, null, 2131748452, fi6.G(i23, "Minutes", new Object[0]));
                        }
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = bm.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(fi6.M0(2131748454, null), new x55(vl6Var, (byte) 26));
                alertDialog$Builder3.g(fi6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                return;
            case 11:
                dm6 dm6Var = (dm6) this.b;
                Context context3 = (Context) this.c;
                io6 io6Var = dm6Var.E;
                if (io6Var.W.getTag() == null) {
                    if (dm6Var.n.has_recovery) {
                        io6Var.C1(0, true);
                        ConnectionsManager.getInstance(io6.z0(io6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new bm6(dm6Var, (byte) 1), 10);
                        return;
                    }
                    bm.w1(dm6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = fi6.M0(2131745710, null);
                    alertDialog$Builder4.a.U = fi6.M0(2131745712, null);
                    alertDialog$Builder4.j(fi6.M0(2131752000, null), null);
                    alertDialog$Builder4.g(fi6.M0(2131745756, null), new x55(dm6Var, (byte) 27));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 12:
                mn6 mn6Var = (mn6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = mn6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = mn6Var.s0) != null) {
                    mn6Var.v0.r1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!mn6Var.g0) {
                    kn6 kn6Var = mn6Var.w;
                    if ((kn6Var == null || kn6Var.getVisibility() == 8) && !mn6Var.l0) {
                        if (mn6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = mn6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = mn6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                                i4 = 1;
                            } catch (Exception e) {
                                i4 = 1;
                                zf4.g(e, true);
                            }
                            mn6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = fi6.M0(2131745710, null);
                            Object[] objArr = new Object[i4];
                            objArr[0] = mn6Var.b;
                            alertDialog$Builder5.a.U = bm.V2(fi6.a0(null, null, 2131751404, objArr));
                            alertDialog$Builder5.h(fi6.M0(2131751405, null), new s64(mn6Var, context4, (byte) 27));
                            alertDialog$Builder5.j(fi6.M0(2131752000, null), null);
                            alertDialog$Builder5.g(fi6.M0(2131751407, null), new bn6(mn6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (mn6Var.v0.W.getTag() == null) {
                            mn6Var.v();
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
                ho6 ho6Var = (ho6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = ho6Var.R;
                if (toast != null) {
                    toast.cancel();
                    ho6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i24 = ho6Var.P;
                if (i24 > 0 && currentTimeMillis - ho6Var.Q > 1500) {
                    i5 = 0;
                    ho6Var.P = 0;
                    i6 = 0;
                } else {
                    i5 = 0;
                    i6 = i24;
                }
                int i25 = i6 + 1;
                ho6Var.P = i25;
                ho6Var.Q = currentTimeMillis;
                if (i25 >= 5) {
                    ho6Var.P = i5;
                    ho6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(ho6Var.getContext());
                    alertDialog$Builder6.a.S = fi6.M0(2131745120, null);
                    if (o21.a) {
                        i7 = 2131751598;
                    } else {
                        i7 = 2131751590;
                    }
                    alertDialog$Builder6.e(new String[]{fi6.M0(i7, null), fi6.M0(2131751572, null)}, new y30(ho6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i25 > 1) {
                    Toast makeText = Toast.makeText(context5, fi6.G(5 - i25, "DebugMenuLoginToast", new Object[0]), 0);
                    ho6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 14:
                xa7 xa7Var = (xa7) this.c;
                id7 id7Var = ((gd7) this.b).d;
                if (!id7Var.e0(xa7Var)) {
                    id7Var.getOrCreateStoryViewer().J(id7Var.getParentActivity(), xa7Var.l, ggb.a(id7Var.f));
                    return;
                }
                return;
            case 15:
                ((jt7) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 16:
                r01 r01Var = (r01) this.c;
                if (!((r08) this.b).c2) {
                    r01Var.run();
                    return;
                }
                return;
            case 17:
                y18 y18Var = (y18) this.b;
                qmc qmcVar = (qmc) this.c;
                o61 o61Var = y18Var.m1;
                if (o61Var.e0 && !o61Var.R) {
                    bm.w1(y18Var.j1);
                    qmcVar.a(Long.valueOf(y18Var.o1));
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
                    i9 = vxb.f6;
                } else {
                    i9 = vxb.B6;
                }
                xyb.s(imageView2, i9, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 19:
                ((p) this.b).p0(view, (String) this.c);
                return;
            case 20:
                bf8 bf8Var = (bf8) this.b;
                ((xlb) bf8Var.r1).h(new ot8(bf8Var.k0.f, 14, false));
                ((vy0) this.c).dismiss();
                return;
            case 21:
                bf8 bf8Var2 = (bf8) this.b;
                wgb wgbVar = (wgb) this.c;
                gmb gmbVar = bf8Var2.k0;
                if (wgbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i26 = (wgbVar.b.longValue() > 0L ? 1 : (wgbVar.b.longValue() == 0L ? 0 : -1));
                    Long l = wgbVar.b;
                    if (i26 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (wgbVar.e && (num = wgbVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        gmbVar.L(new gw1(bundle4));
                        return;
                    }
                    gmbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                e41 Q = new m41(bf8Var2.D0, bf8Var2.c0).Q(2131624012, 36, fi6.M0(2131744221, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 22:
                bf8 bf8Var3 = ((we8) this.b).x;
                j14 alert = ((ohb) this.c).getAlert();
                if (alert != null && (xe8Var = bf8Var3.r1) != null) {
                    ((xlb) xe8Var).h(alert);
                    bf8Var3.U0.a();
                    return;
                }
                return;
            case 23:
                eg8 eg8Var = (eg8) this.b;
                rxb rxbVar = (rxb) this.c;
                ArrayList arrayList = eg8Var.B1;
                ArrayList arrayList2 = eg8Var.C1;
                e eVar4 = eg8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = eg8Var.D1;
                if (eg8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(eg8Var.getContext());
                    alertDialog$Builder7.a.S = fi6.M0(2131754437, null);
                    alertDialog$Builder7.g(fi6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{fi6.M0(2131751676, null), fi6.M0(2131754368, null)}, new ag8(eg8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                    j = 0;
                } else {
                    j = 0;
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", by2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        am amVar = (am) arrayList2.get(size);
                        boolean z6 = amVar.d;
                        int i27 = i12;
                        ?? r8 = amVar.a;
                        if (z6) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = amVar.c(z3);
                            }
                            for (int i28 = z3; i28 < r8.size(); i28++) {
                                sb.insert(lastIndexOf2, ((String) r8.get(i28)) + "\n");
                            }
                        }
                        size--;
                        i12 = i27;
                        z3 = false;
                    }
                    i10 = i12;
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
                    i10 = 1;
                }
                boolean z8 = eVar4 instanceof gw1;
                if (z8) {
                    gw1 gw1Var = (gw1) eVar4;
                    if (gw1Var.T7()) {
                        dk.I(eg8Var.getContext(), gw1Var.a(), new uf8(eg8Var), rxbVar);
                        return;
                    }
                }
                if (z8) {
                    j2 = ((gw1) eVar4).a();
                } else {
                    j2 = j;
                }
                dk.X(eg8Var.a, j2, i10, new lc7(eg8Var, (byte) 14));
                return;
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                q06 q06Var2 = (q06) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    q06Var2.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof gw1) {
                        ((gw1) eVar5).V9(photoViewer.S4, false, true);
                    }
                    v11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, ij7.s1(photoViewer.U).n4.J2.f, false, false);
                    return;
                }
                return;
            case 25:
                a(view);
                return;
            case 26:
                v82.v0((gw1) this.c, 41026, new lc7((op8) this.b, (byte) 15), null);
                return;
            case 27:
                ((q06) this.b).N((q06) this.c);
                return;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.J0.run();
                Integer num3 = (Integer) view.getTag();
                if (num3.intValue() == 0) {
                    i11 = 30;
                } else if (num3.intValue() == 1) {
                    i11 = 90;
                } else if (num3.intValue() == 2) {
                    i11 = 182;
                } else if (num3.intValue() == 3) {
                    i11 = 365;
                } else if (num3.intValue() == 4) {
                    i11 = 548;
                } else if (num3.intValue() == 5) {
                    i11 = 730;
                } else {
                    i11 = 0;
                }
                de deVar = new de(3, null, privacySettingsActivity.getParentActivity());
                deVar.j0 = false;
                deVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i11;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new ew8(privacySettingsActivity, deVar, setaccountttl, (byte) 1));
                return;
            default:
                rw8 rw8Var = (rw8) this.b;
                ab9 ab9Var2 = (ab9) this.c;
                boolean z9 = rw8Var.w;
                rw8Var.w = !z9;
                if (!z9) {
                    ab9Var2.I(36);
                    ab9Var2.L(69);
                } else {
                    ab9Var2.I(69);
                    ab9Var2.L(99);
                }
                ab9Var2.start();
                return;
        }
    }
}
