package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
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
import org.telegram.tgnet.tl.TL_fragment;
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
public final class hy5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public hy5(PhotoViewer photoViewer, sy5 sy5Var) {
        this.a = (byte) 22;
        this.c = photoViewer;
        this.b = sy5Var;
    }

    private final void a(View view) {
        int i;
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        privacySettingsActivity.getClass();
        ((AlertDialog$Builder) this.c).a.J0.run();
        Integer num = (Integer) view.getTag();
        if (num.intValue() == 0) {
            i = 30;
        } else if (num.intValue() == 1) {
            i = 90;
        } else if (num.intValue() == 2) {
            i = 182;
        } else if (num.intValue() == 3) {
            i = 365;
        } else if (num.intValue() == 4) {
            i = 548;
        } else if (num.intValue() == 5) {
            i = 730;
        } else {
            i = 0;
        }
        wd wdVar = new wd(3, null, privacySettingsActivity.getParentActivity());
        wdVar.j0 = false;
        wdVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new ju8(privacySettingsActivity, wdVar, setaccountttl, (byte) 1));
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        char c;
        String a0;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Integer num;
        zc8 zc8Var;
        StringBuilder sb;
        long j;
        int i7;
        int i8;
        int i9 = 8;
        TLRPC.TL_chatBannedRights tL_chatBannedRights = null;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ((sy5) this.b).v();
                ((qu6) this.c).run();
                return;
            case 1:
                n06 n06Var = (n06) this.b;
                l06 l06Var = (l06) this.c;
                TLRPC.InputPeer j1 = qh7.s1(n06Var.a).j1(k97.C1(n06Var.s1));
                if (n06Var.r1 == 2) {
                    if (n06Var.s1 != n06Var.t1) {
                        if (n06Var.o1.size() <= 1) {
                            z3 = false;
                        }
                        l06Var.a(j1, z3, false, false);
                    }
                } else {
                    n06Var.u1 = j1;
                }
                n06Var.dismiss();
                return;
            case 2:
                z16 z16Var = (z16) this.b;
                e eVar = (e) this.c;
                z16Var.R.dismiss();
                if (z16Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i10 = z16Var.d0;
                    if (i10 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i10 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    xl3 xl3Var = new xl3(bundle);
                    xl3Var.E2 = new c64(z16Var, xl3Var, (byte) 9);
                    eVar.presentFragment(xl3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", z16Var.d0);
                h71 h71Var = new h71(bundle2);
                h71Var.d = z16Var.g0;
                h71Var.Z();
                eVar.presentFragment(h71Var);
                return;
            case 3:
                o36[] o36VarArr = (o36[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ((cg6[]) this.b)[0] = ((o36) view).getCurrentLocale();
                for (int i11 = 0; i11 < 2; i11++) {
                    o36 o36Var = o36VarArr[i11];
                    if (i11 == num2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    o36Var.a.a(z, true);
                }
                return;
            case 4:
                z86 z86Var = (z86) this.b;
                Context context = (Context) this.c;
                e eVar2 = z86Var.B2;
                int i12 = z86Var.Y1;
                if (i12 != 11 && i12 != 34) {
                    if (i12 != 19 && i12 != 32 && !z86Var.e1()) {
                        if (i12 != 18 && i12 != 20 && i12 != 24 && i12 != 25 && i12 != 26 && i12 != 29 && i12 != 22 && i12 != 23 && i12 != 21 && i12 != 27 && i12 != 28 && i12 != 30 && i12 != 35) {
                            if (!uic.h(z86Var.a).p() && !qh7.s1(z86Var.a).N3() && !z86Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, z86.g1(i12)));
                                    z86Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            z86Var.dismiss();
                            return;
                        }
                        ul.g(z86Var.W0());
                        z86Var.dismiss();
                        return;
                    }
                    di1 di1Var = z86Var.T1;
                    if (di1Var.b) {
                        if (uic.h(z86Var.a).p() && ro0.k()) {
                            bo0.i(z86Var.R1, z86Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z86Var.H0, context);
                        alertDialog$Builder.a.S = fg6.M0(2131746709, null);
                        if (z86Var.d1()) {
                            i = 2131746707;
                        } else {
                            i = 2131746708;
                        }
                        alertDialog$Builder.a.U = ul.U2(fg6.M0(i, null));
                        alertDialog$Builder.j(fg6.M0(2131752110, null), new k86(z86Var, (byte) 0));
                        alertDialog$Builder.g(fg6.M0(2131752563, null), new ka5((byte) 20));
                        alertDialog$Builder.o();
                        return;
                    } else if (di1Var.a) {
                        if (di1Var.c == 0) {
                            if (di1Var.e && ro0.k()) {
                                z86Var.W1 = true;
                                z86Var.o2.e0 = false;
                                e eVar3 = z86Var.n1;
                                di1 di1Var2 = z86Var.T1;
                                jc9 jc9Var = new jc9(eVar3, di1Var2.h, di1Var2.k);
                                jc9Var.show();
                                jc9Var.G0 = new o1(z86Var, (byte) 25);
                                return;
                            }
                            z86Var.U0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(z86Var.getContext());
                        gf0 gf0Var = new gf0(z86Var.getContext());
                        gf0Var.setRoundRadius(ul.M(30.0f));
                        frameLayout.addView(gf0Var, n0f.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(svb.x0(null, svb.h5, false));
                        frameLayout.addView(new o86(z86Var.getContext(), paint, z86Var.getContext().getDrawable(2131231132)), n0f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(z86Var.getContext());
                        imageView.setImageResource(2131232064);
                        qwb.s(imageView, svb.m6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, n0f.e(24, 24, 17));
                        gf0 gf0Var2 = new gf0(z86Var.getContext());
                        gf0Var2.setRoundRadius(ul.M(30.0f));
                        frameLayout.addView(gf0Var2, n0f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(z86Var.getContext());
                        frameLayout2.addView(frameLayout, n0f.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        qwb.X(textView, svb.j5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, n0f.t(-1, -2, 0, 24, 80, 24, 0));
                        uc0 uc0Var = new uc0((nvb) null);
                        TLRPC.Chat M0 = qh7.s1(z86Var.a).M0(Long.valueOf(-z86Var.T1.c));
                        uc0Var.p(M0);
                        gf0Var.g(M0, uc0Var);
                        uc0 uc0Var2 = new uc0((nvb) null);
                        TLRPC.Chat M02 = qh7.s1(z86Var.a).M0(Long.valueOf(-z86Var.R1));
                        uc0Var2.p(M02);
                        gf0Var2.g(M02, uc0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        to9.r("ReplaceBoostChannelDescription", null, 2131745943, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(fg6.M0(2131745945, null), new k86(z86Var, (byte) 1));
                        alertDialog$Builder2.g(fg6.M0(2131752563, null), new ka5((byte) 21));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i13 = di1Var.f;
                        if (i13 != 0) {
                            bo0.g(i13);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 5:
                xj.x((Context) this.c, fg6.M0(2131750835, null), fg6.M0(2131745183, null), -1L, new z96((ja6) this.b, (byte) 0));
                return;
            case 6:
                ja6 ja6Var = (ja6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (ja6Var.e == null) {
                    ga6 ga6Var = ja6Var.f;
                    if (ga6Var.e.h) {
                        int i14 = -ja6Var.N;
                        ja6Var.N = i14;
                        ul.C3(i14, ga6Var, null);
                        return;
                    }
                    osb osbVar = (osb) view;
                    Switch r3 = osbVar.e;
                    osbVar.setChecked(!r3.h);
                    ha6 ha6Var = ja6Var.r;
                    if (r3.h) {
                        i9 = 0;
                    }
                    ha6Var.setVisibility(i9);
                    ul.r(runnableArr[0]);
                    boolean z4 = r3.h;
                    ga6 ga6Var2 = ja6Var.f;
                    if (z4) {
                        ga6Var2.setChecked(false);
                        ja6Var.f.setCheckBoxIcon(2131232537);
                        ja6Var.h.setText(fg6.M0(2131754186, null));
                        ca6 ca6Var = new ca6(ja6Var, (byte) 1);
                        runnableArr[0] = ca6Var;
                        ul.f3(ca6Var, 60L);
                        return;
                    }
                    ga6Var2.setCheckBoxIcon(0);
                    ja6Var.h.setText(fg6.M0(2131754187, null));
                    ca6 ca6Var2 = new ca6(ja6Var, (byte) 2);
                    runnableArr[0] = ca6Var2;
                    ul.e3(ca6Var2);
                    return;
                }
                return;
            case 7:
                lh6 lh6Var = (lh6) this.b;
                lh6Var.B0((gh6) this.c);
                fh6 fh6Var = lh6Var.P0;
                if (fh6Var != null) {
                    fh6Var.dismiss();
                    return;
                }
                return;
            case 8:
                vj6 vj6Var = (vj6) this.b;
                Context context2 = (Context) this.c;
                String string = vj6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i15 = lastIndexOf + 1;
                    obj.c = i15;
                    spannableStringBuilder.setSpan(new kub(obj, 0), indexOf, i15, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = fg6.M0(2131748472, null);
                SpannableStringBuilder U2 = ul.U2(fg6.M0(2131748476, null));
                int i16 = vj6Var.H;
                int i17 = i16 / 86400;
                int i18 = i16 % 86400;
                int i19 = i18 / 3600;
                int i20 = (i18 % 3600) / 60;
                if (i17 == 0 && i19 == 0) {
                    i20 = Math.max(1, i20);
                }
                if (i17 != 0 && i19 != 0) {
                    c = 0;
                    a0 = fg6.a0(null, null, 2131748479, fg6.G(i17, "Days", new Object[0]), fg6.G(i19, "Hours", new Object[0]));
                } else {
                    c = 0;
                    if (i19 != 0 && i20 != 0) {
                        a0 = fg6.a0(null, null, 2131748479, fg6.G(i19, "Hours", new Object[0]), fg6.G(i20, "Minutes", new Object[0]));
                    } else if (i17 != 0) {
                        a0 = fg6.a0(null, null, 2131748478, fg6.G(i17, "Days", new Object[0]));
                    } else if (i19 != 0) {
                        a0 = fg6.a0(null, null, 2131748478, fg6.G(i17, "Hours", new Object[0]));
                    } else {
                        a0 = fg6.a0(null, null, 2131748478, fg6.G(i20, "Minutes", new Object[0]));
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = ul.n0(U2, charSequenceArr);
                alertDialog$Builder3.j(fg6.M0(2131748480, null), new d45(vj6Var, (byte) 26));
                alertDialog$Builder3.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder3.o();
                return;
            case 9:
                dk6 dk6Var = (dk6) this.b;
                Context context3 = (Context) this.c;
                im6 im6Var = dk6Var.E;
                if (im6Var.W.getTag() == null) {
                    if (dk6Var.n.has_recovery) {
                        im6Var.B1(0, true);
                        ConnectionsManager.getInstance(im6.y0(im6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new bk6(dk6Var, (byte) 1), 10);
                        return;
                    }
                    ul.v1(dk6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = fg6.M0(2131745743, null);
                    alertDialog$Builder4.a.U = fg6.M0(2131745745, null);
                    alertDialog$Builder4.j(fg6.M0(2131751999, null), null);
                    alertDialog$Builder4.g(fg6.M0(2131745789, null), new d45(dk6Var, (byte) 27));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 10:
                ll6 ll6Var = (ll6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = ll6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = ll6Var.s0) != null) {
                    ll6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!ll6Var.g0) {
                    jl6 jl6Var = ll6Var.w;
                    if ((jl6Var == null || jl6Var.getVisibility() == 8) && !ll6Var.l0) {
                        if (ll6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = ll6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = ll6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                if4.g(e, true);
                            }
                            ll6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = fg6.M0(2131745743, null);
                            alertDialog$Builder5.a.U = ul.U2(fg6.a0(null, null, 2131751403, ll6Var.b));
                            alertDialog$Builder5.h(fg6.M0(2131751404, null), new c64(ll6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(fg6.M0(2131751999, null), null);
                            alertDialog$Builder5.g(fg6.M0(2131751406, null), new al6(ll6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (ll6Var.v0.W.getTag() == null) {
                            ll6Var.v();
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else {
                    return;
                }
            case 11:
                hm6 hm6Var = (hm6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = hm6Var.R;
                if (toast != null) {
                    toast.cancel();
                    hm6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i21 = hm6Var.P;
                if (i21 > 0 && currentTimeMillis - hm6Var.Q > 1500) {
                    i2 = 0;
                    hm6Var.P = 0;
                    i3 = 0;
                } else {
                    i2 = 0;
                    i3 = i21;
                }
                int i22 = i3 + 1;
                hm6Var.P = i22;
                hm6Var.Q = currentTimeMillis;
                if (i22 >= 5) {
                    hm6Var.P = i2;
                    hm6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(hm6Var.getContext());
                    alertDialog$Builder6.a.S = fg6.M0(2131745159, null);
                    if (j21.a) {
                        i4 = 2131751597;
                    } else {
                        i4 = 2131751589;
                    }
                    alertDialog$Builder6.e(new String[]{fg6.M0(i4, null), fg6.M0(2131751571, null)}, new u30(hm6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i22 > 1) {
                    Toast makeText = Toast.makeText(context5, fg6.G(5 - i22, "DebugMenuLoginToast", new Object[0]), 0);
                    hm6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 12:
                k97 k97Var = (k97) this.c;
                tb7 tb7Var = ((rb7) this.b).d;
                if (!tb7Var.d0(k97Var)) {
                    tb7Var.getOrCreateStoryViewer().J(tb7Var.getParentActivity(), k97Var.l, deb.a(tb7Var.f));
                    return;
                }
                return;
            case 13:
                ((rr7) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 14:
                m01 m01Var = (m01) this.c;
                if (!((az7) this.b).c2) {
                    m01Var.run();
                    return;
                }
                return;
            case 15:
                c08 c08Var = (c08) this.b;
                mkc mkcVar = (mkc) this.c;
                g61 g61Var = c08Var.m1;
                if (g61Var.e0 && !g61Var.R) {
                    ul.v1(c08Var.j1);
                    mkcVar.a(Long.valueOf(c08Var.o1));
                    return;
                }
                return;
            case 16:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                EditTextBoldCursor editTextBoldCursor = passcodeActivity.h;
                if (atomicBoolean.get()) {
                    i5 = 144;
                } else {
                    i5 = 128;
                }
                editTextBoldCursor.setInputType(i5 | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                ImageView imageView2 = passcodeActivity.s;
                if (atomicBoolean.get()) {
                    i6 = svb.l6;
                } else {
                    i6 = svb.H6;
                }
                qwb.s(imageView2, i6, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 17:
                ((p) this.b).o0(view, (String) this.c);
                return;
            case 18:
                dd8 dd8Var = (dd8) this.b;
                ((ujb) dd8Var.q1).h(new tr8(dd8Var.j0.f, 14, false));
                ((qy0) this.c).dismiss();
                return;
            case 19:
                dd8 dd8Var2 = (dd8) this.b;
                ueb uebVar = (ueb) this.c;
                dkb dkbVar = dd8Var2.j0;
                if (uebVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i23 = (uebVar.b.longValue() > 0L ? 1 : (uebVar.b.longValue() == 0L ? 0 : -1));
                    Long l = uebVar.b;
                    if (i23 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (uebVar.e && (num = uebVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        dkbVar.L(new gw1(bundle4));
                        return;
                    }
                    dkbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                z31 Q = new h41(dd8Var2.C0, dd8Var2.b0).Q(2131624012, 36, fg6.M0(2131744260, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 20:
                dd8 dd8Var3 = ((yc8) this.b).x;
                t04 alert = ((mfb) this.c).getAlert();
                if (alert != null && (zc8Var = dd8Var3.q1) != null) {
                    ((ujb) zc8Var).h(alert);
                    dd8Var3.T0.a();
                    return;
                }
                return;
            case 21:
                ge8 ge8Var = (ge8) this.b;
                nvb nvbVar = (nvb) this.c;
                ArrayList arrayList = ge8Var.B1;
                ArrayList arrayList2 = ge8Var.C1;
                e eVar4 = ge8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = ge8Var.D1;
                if (ge8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(ge8Var.getContext());
                    alertDialog$Builder7.a.S = fg6.M0(2131754437, null);
                    alertDialog$Builder7.g(fg6.M0(2131752563, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{fg6.M0(2131751675, null), fg6.M0(2131754368, null)}, new ce8(ge8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", nx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        tl tlVar = (tl) arrayList2.get(size);
                        boolean z5 = tlVar.d;
                        ?? r15 = tlVar.a;
                        if (z5) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = tlVar.c(z2);
                            }
                            for (int i24 = z2; i24 < r15.size(); i24++) {
                                sb.insert(lastIndexOf2, ((String) r15.get(i24)) + "\n");
                            }
                        }
                        size--;
                        z2 = false;
                    }
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        tl tlVar2 = (tl) arrayList.get(size2);
                        boolean z6 = tlVar2.d;
                        ArrayList arrayList3 = tlVar2.a;
                        if (z6) {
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
                }
                boolean z7 = eVar4 instanceof gw1;
                if (z7) {
                    gw1 gw1Var = (gw1) eVar4;
                    if (gw1Var.W7()) {
                        xj.I(ge8Var.getContext(), gw1Var.a(), new wd8(ge8Var), nvbVar);
                        return;
                    }
                }
                if (z7) {
                    j = ((gw1) eVar4).a();
                } else {
                    j = 0;
                }
                xj.X(ge8Var.a, j, 1, new cn7(ge8Var, (byte) 13));
                return;
            case 22:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                sy5 sy5Var = (sy5) this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    sy5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof gw1) {
                        ((gw1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    q11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, qh7.s1(photoViewer.U).n4.L2.f, false, false);
                    return;
                }
                return;
            case 23:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer2.K0() && !photoViewer2.r) {
                    int i25 = photoViewer2.O4;
                    if (i25 >= 0 && i25 < photoViewer2.g7.size()) {
                        Object obj2 = photoViewer2.g7.get(photoViewer2.O4);
                        if (obj2 instanceof ct6) {
                            ct6 ct6Var = (ct6) obj2;
                            if (!ct6Var.b || ct6Var.d()) {
                                ct6Var.z = Boolean.valueOf(!ct6Var.c());
                                photoViewer2.k1.setPhotoState(ct6Var.c());
                                boolean c2 = ct6Var.c();
                                uk5 uk5Var = photoViewer2.l1;
                                if (uk5Var != null) {
                                    uk5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new uk5(photoViewer2.F, 3);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                                    if (c2) {
                                        i7 = 2131746936;
                                    } else {
                                        i7 = 2131746935;
                                    }
                                    SpannableStringBuilder append = spannableStringBuilder2.append((CharSequence) fg6.M0(i7, null));
                                    if (c2) {
                                        i8 = 2131231874;
                                    } else {
                                        i8 = 2131231876;
                                    }
                                    append.setSpan(new ro2(i8, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, n0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    uk5 uk5Var2 = photoViewer2.l1;
                                    uk5Var2.r0 = new ih(uk5Var2, (byte) 6);
                                    uk5Var2.d = 3500L;
                                    uk5Var2.w();
                                }
                                fma.c1 = ct6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", fma.c1).apply();
                                return;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            f5c f5cVar = photoViewer2.n1;
                            f5c f5cVar2 = f5cVar;
                            if (f5cVar == null) {
                                ?? r32 = photoViewer2.f0;
                                ?? textView2 = new TextView(activity);
                                textView2.d = new wub(textView2, (byte) 7);
                                textView2.setBackgroundDrawable(svb.b0(ul.M(3.0f), -871296751));
                                textView2.setTextColor(-1);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setPadding(ul.M(8.0f), ul.M(7.0f), ul.M(8.0f), ul.M(7.0f));
                                textView2.setGravity(16);
                                r32.addView(textView2, n0f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                textView2.setVisibility(8);
                                photoViewer2.n1 = textView2;
                                f5cVar2 = textView2;
                            }
                            f5cVar2.setText(fg6.M0(2131743180, "VideoQualityIsTooLow"));
                            f5c f5cVar3 = photoViewer2.n1;
                            fmc fmcVar = photoViewer2.k1;
                            wub wubVar = f5cVar3.d;
                            if (fmcVar != null) {
                                f5cVar3.a = fmcVar;
                                f5cVar3.a();
                                f5cVar3.c = true;
                                ul.r(wubVar);
                                ul.f3(wubVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = f5cVar3.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    f5cVar3.b.cancel();
                                    f5cVar3.b = null;
                                }
                                if (f5cVar3.getVisibility() != 0) {
                                    f5cVar3.setAlpha(0.0f);
                                    f5cVar3.setVisibility(0);
                                    ViewPropertyAnimator listener = f5cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    f5cVar3.b = listener;
                                    listener.start();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    photoViewer2.h2(true);
                    photoViewer2.x1(1);
                    return;
                }
                return;
            case 24:
                t82.u0((gw1) this.c, 41026, new cn7((rn8) this.b, (byte) 14), null);
                return;
            case 25:
                ((sy5) this.b).N((sy5) this.c);
                return;
            case 26:
                a(view);
                return;
            case 27:
                wu8 wu8Var = (wu8) this.b;
                d99 d99Var = (d99) this.c;
                boolean z8 = wu8Var.w;
                wu8Var.w = !z8;
                if (!z8) {
                    d99Var.I(36);
                    d99Var.L(69);
                } else {
                    d99Var.I(69);
                    d99Var.L(99);
                }
                d99Var.start();
                return;
            case 28:
                RectF rectF = ProfileActivity.s7;
                z31.e();
                q11.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.s7;
                long j2 = profileActivity.e1;
                long j3 = profileActivity.E1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
                if (channelParticipant != null) {
                    tL_chatBannedRights = channelParticipant.banned_rights;
                }
                lf2 lf2Var = new lf2(j2, j3, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
                lf2Var.Y0 = new fx8(profileActivity, chat, lf2Var);
                profileActivity.presentFragment(lf2Var);
                return;
        }
    }

    public hy5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
