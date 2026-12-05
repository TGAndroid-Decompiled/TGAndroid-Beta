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
public final class cy5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public cy5(PhotoViewer photoViewer, ny5 ny5Var) {
        this.a = (byte) 22;
        this.c = photoViewer;
        this.b = ny5Var;
    }

    private final void a(View view) {
        int i;
        PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
        privacySettingsActivity.getClass();
        ((AlertDialog$Builder) this.c).a.M0.run();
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
        qd qdVar = new qd(3, null, privacySettingsActivity.getParentActivity());
        qdVar.j0 = false;
        qdVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new du8(privacySettingsActivity, qdVar, setaccountttl, (byte) 1));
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
        sc8 sc8Var;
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
                ((ny5) this.b).v();
                ((ku6) this.c).run();
                return;
            case 1:
                i06 i06Var = (i06) this.b;
                g06 g06Var = (g06) this.c;
                TLRPC.InputPeer j1 = kh7.s1(i06Var.a).j1(e97.C1(i06Var.s1));
                if (i06Var.r1 == 2) {
                    if (i06Var.s1 != i06Var.t1) {
                        if (i06Var.o1.size() <= 1) {
                            z3 = false;
                        }
                        g06Var.a(j1, z3, false, false);
                    }
                } else {
                    i06Var.u1 = j1;
                }
                i06Var.dismiss();
                return;
            case 2:
                u16 u16Var = (u16) this.b;
                e eVar = (e) this.c;
                u16Var.R.dismiss();
                if (u16Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i10 = u16Var.d0;
                    if (i10 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i10 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    rl3 rl3Var = new rl3(bundle);
                    rl3Var.E2 = new y54(u16Var, rl3Var, (byte) 9);
                    eVar.presentFragment(rl3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", u16Var.d0);
                c71 c71Var = new c71(bundle2);
                c71Var.d = u16Var.g0;
                c71Var.Z();
                eVar.presentFragment(c71Var);
                return;
            case 3:
                j36[] j36VarArr = (j36[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ((xf6[]) this.b)[0] = ((j36) view).getCurrentLocale();
                for (int i11 = 0; i11 < 2; i11++) {
                    j36 j36Var = j36VarArr[i11];
                    if (i11 == num2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    j36Var.a.a(z, true);
                }
                return;
            case 4:
                u86 u86Var = (u86) this.b;
                Context context = (Context) this.c;
                e eVar2 = u86Var.B2;
                int i12 = u86Var.Y1;
                if (i12 != 11 && i12 != 34) {
                    if (i12 != 19 && i12 != 32 && !u86Var.e1()) {
                        if (i12 != 18 && i12 != 20 && i12 != 24 && i12 != 25 && i12 != 26 && i12 != 29 && i12 != 22 && i12 != 23 && i12 != 21 && i12 != 27 && i12 != 28 && i12 != 30 && i12 != 35) {
                            if (!nic.h(u86Var.a).p() && !kh7.s1(u86Var.a).N3() && !u86Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, u86.g1(i12)));
                                    u86Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            u86Var.dismiss();
                            return;
                        }
                        pl.g(u86Var.W0());
                        u86Var.dismiss();
                        return;
                    }
                    xh1 xh1Var = u86Var.T1;
                    if (xh1Var.b) {
                        if (nic.h(u86Var.a).p() && mo0.k()) {
                            wn0.i(u86Var.R1, u86Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, u86Var.H0, context);
                        alertDialog$Builder.a.S = ag6.M0(2131746708, null);
                        if (u86Var.d1()) {
                            i = 2131746706;
                        } else {
                            i = 2131746707;
                        }
                        alertDialog$Builder.a.U = pl.U2(ag6.M0(i, null));
                        alertDialog$Builder.j(ag6.M0(2131752109, null), new f86(u86Var, (byte) 0));
                        alertDialog$Builder.g(ag6.M0(2131752562, null), new ea5((byte) 20));
                        alertDialog$Builder.o();
                        return;
                    } else if (xh1Var.a) {
                        if (xh1Var.c == 0) {
                            if (xh1Var.e && mo0.k()) {
                                u86Var.W1 = true;
                                u86Var.o2.e0 = false;
                                e eVar3 = u86Var.n1;
                                xh1 xh1Var2 = u86Var.T1;
                                ac9 ac9Var = new ac9(eVar3, xh1Var2.h, xh1Var2.k);
                                ac9Var.show();
                                ac9Var.G0 = new o1(u86Var, (byte) 25);
                                return;
                            }
                            u86Var.U0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(u86Var.getContext());
                        bf0 bf0Var = new bf0(u86Var.getContext());
                        bf0Var.setRoundRadius(pl.M(30.0f));
                        frameLayout.addView(bf0Var, j0f.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(lvb.w0(null, lvb.h5, false));
                        frameLayout.addView(new j86(u86Var.getContext(), paint, u86Var.getContext().getDrawable(2131231132)), j0f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(u86Var.getContext());
                        imageView.setImageResource(2131232064);
                        jwb.s(imageView, lvb.m6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, j0f.e(24, 24, 17));
                        bf0 bf0Var2 = new bf0(u86Var.getContext());
                        bf0Var2.setRoundRadius(pl.M(30.0f));
                        frameLayout.addView(bf0Var2, j0f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(u86Var.getContext());
                        frameLayout2.addView(frameLayout, j0f.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        jwb.X(textView, lvb.j5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, j0f.t(-1, -2, 0, 24, 80, 24, 0));
                        pc0 pc0Var = new pc0((hvb) null);
                        TLRPC.Chat M0 = kh7.s1(u86Var.a).M0(Long.valueOf(-u86Var.T1.c));
                        pc0Var.p(M0);
                        bf0Var.g(M0, pc0Var);
                        pc0 pc0Var2 = new pc0((hvb) null);
                        TLRPC.Chat M02 = kh7.s1(u86Var.a).M0(Long.valueOf(-u86Var.R1));
                        pc0Var2.p(M02);
                        bf0Var2.g(M02, pc0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        io9.q("ReplaceBoostChannelDescription", null, 2131745942, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(ag6.M0(2131745944, null), new f86(u86Var, (byte) 1));
                        alertDialog$Builder2.g(ag6.M0(2131752562, null), new ea5((byte) 21));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i13 = xh1Var.f;
                        if (i13 != 0) {
                            wn0.g(i13);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 5:
                rj.x((Context) this.c, ag6.M0(2131750834, null), ag6.M0(2131745182, null), -1L, new u96((ea6) this.b, (byte) 0));
                return;
            case 6:
                ea6 ea6Var = (ea6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (ea6Var.e == null) {
                    ba6 ba6Var = ea6Var.f;
                    if (ba6Var.e.h) {
                        int i14 = -ea6Var.N;
                        ea6Var.N = i14;
                        pl.C3(i14, ba6Var, null);
                        return;
                    }
                    hsb hsbVar = (hsb) view;
                    Switch r3 = hsbVar.e;
                    hsbVar.setChecked(!r3.h);
                    ca6 ca6Var = ea6Var.r;
                    if (r3.h) {
                        i9 = 0;
                    }
                    ca6Var.setVisibility(i9);
                    pl.r(runnableArr[0]);
                    boolean z4 = r3.h;
                    ba6 ba6Var2 = ea6Var.f;
                    if (z4) {
                        ba6Var2.setChecked(false);
                        ea6Var.f.setCheckBoxIcon(2131232537);
                        ea6Var.h.setText(ag6.M0(2131754186, null));
                        x96 x96Var = new x96(ea6Var, (byte) 1);
                        runnableArr[0] = x96Var;
                        pl.f3(x96Var, 60L);
                        return;
                    }
                    ba6Var2.setCheckBoxIcon(0);
                    ea6Var.h.setText(ag6.M0(2131754187, null));
                    x96 x96Var2 = new x96(ea6Var, (byte) 2);
                    runnableArr[0] = x96Var2;
                    pl.e3(x96Var2);
                    return;
                }
                return;
            case 7:
                gh6 gh6Var = (gh6) this.b;
                gh6Var.B0((bh6) this.c);
                ah6 ah6Var = gh6Var.P0;
                if (ah6Var != null) {
                    ah6Var.dismiss();
                    return;
                }
                return;
            case 8:
                qj6 qj6Var = (qj6) this.b;
                Context context2 = (Context) this.c;
                String string = qj6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i15 = lastIndexOf + 1;
                    obj.c = i15;
                    spannableStringBuilder.setSpan(new dub(obj, 0), indexOf, i15, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = ag6.M0(2131748471, null);
                SpannableStringBuilder U2 = pl.U2(ag6.M0(2131748475, null));
                int i16 = qj6Var.H;
                int i17 = i16 / 86400;
                int i18 = i16 % 86400;
                int i19 = i18 / 3600;
                int i20 = (i18 % 3600) / 60;
                if (i17 == 0 && i19 == 0) {
                    i20 = Math.max(1, i20);
                }
                if (i17 != 0 && i19 != 0) {
                    c = 0;
                    a0 = ag6.a0(null, null, 2131748478, ag6.G(i17, "Days", new Object[0]), ag6.G(i19, "Hours", new Object[0]));
                } else {
                    c = 0;
                    if (i19 != 0 && i20 != 0) {
                        a0 = ag6.a0(null, null, 2131748478, ag6.G(i19, "Hours", new Object[0]), ag6.G(i20, "Minutes", new Object[0]));
                    } else if (i17 != 0) {
                        a0 = ag6.a0(null, null, 2131748477, ag6.G(i17, "Days", new Object[0]));
                    } else if (i19 != 0) {
                        a0 = ag6.a0(null, null, 2131748477, ag6.G(i17, "Hours", new Object[0]));
                    } else {
                        a0 = ag6.a0(null, null, 2131748477, ag6.G(i20, "Minutes", new Object[0]));
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = pl.n0(U2, charSequenceArr);
                alertDialog$Builder3.j(ag6.M0(2131748479, null), new x35(qj6Var, (byte) 26));
                alertDialog$Builder3.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                return;
            case 9:
                yj6 yj6Var = (yj6) this.b;
                Context context3 = (Context) this.c;
                dm6 dm6Var = yj6Var.E;
                if (dm6Var.W.getTag() == null) {
                    if (yj6Var.n.has_recovery) {
                        dm6Var.B1(0, true);
                        ConnectionsManager.getInstance(dm6.y0(dm6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new wj6(yj6Var, (byte) 1), 10);
                        return;
                    }
                    pl.v1(yj6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = ag6.M0(2131745742, null);
                    alertDialog$Builder4.a.U = ag6.M0(2131745744, null);
                    alertDialog$Builder4.j(ag6.M0(2131751998, null), null);
                    alertDialog$Builder4.g(ag6.M0(2131745788, null), new x35(yj6Var, (byte) 27));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 10:
                gl6 gl6Var = (gl6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = gl6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = gl6Var.s0) != null) {
                    gl6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!gl6Var.g0) {
                    el6 el6Var = gl6Var.w;
                    if ((el6Var == null || el6Var.getVisibility() == 8) && !gl6Var.l0) {
                        if (gl6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = gl6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = gl6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                ef4.g(e, true);
                            }
                            gl6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = ag6.M0(2131745742, null);
                            alertDialog$Builder5.a.U = pl.U2(ag6.a0(null, null, 2131751402, gl6Var.b));
                            alertDialog$Builder5.h(ag6.M0(2131751403, null), new y54(gl6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(ag6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(ag6.M0(2131751405, null), new vk6(gl6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (gl6Var.v0.W.getTag() == null) {
                            gl6Var.v();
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
                cm6 cm6Var = (cm6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = cm6Var.R;
                if (toast != null) {
                    toast.cancel();
                    cm6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i21 = cm6Var.P;
                if (i21 > 0 && currentTimeMillis - cm6Var.Q > 1500) {
                    i2 = 0;
                    cm6Var.P = 0;
                    i3 = 0;
                } else {
                    i2 = 0;
                    i3 = i21;
                }
                int i22 = i3 + 1;
                cm6Var.P = i22;
                cm6Var.Q = currentTimeMillis;
                if (i22 >= 5) {
                    cm6Var.P = i2;
                    cm6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(cm6Var.getContext());
                    alertDialog$Builder6.a.S = ag6.M0(2131745158, null);
                    if (e21.a) {
                        i4 = 2131751596;
                    } else {
                        i4 = 2131751588;
                    }
                    alertDialog$Builder6.e(new String[]{ag6.M0(i4, null), ag6.M0(2131751570, null)}, new p30(cm6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i22 > 1) {
                    Toast makeText = Toast.makeText(context5, ag6.G(5 - i22, "DebugMenuLoginToast", new Object[0]), 0);
                    cm6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 12:
                e97 e97Var = (e97) this.c;
                nb7 nb7Var = ((lb7) this.b).d;
                if (!nb7Var.d0(e97Var)) {
                    nb7Var.getOrCreateStoryViewer().J(nb7Var.getParentActivity(), e97Var.l, udb.a(nb7Var.f));
                    return;
                }
                return;
            case 13:
                ((lr7) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 14:
                h01 h01Var = (h01) this.c;
                if (!((ty7) this.b).c2) {
                    h01Var.run();
                    return;
                }
                return;
            case 15:
                vz7 vz7Var = (vz7) this.b;
                fkc fkcVar = (fkc) this.c;
                b61 b61Var = vz7Var.m1;
                if (b61Var.e0 && !b61Var.R) {
                    pl.v1(vz7Var.j1);
                    fkcVar.a(Long.valueOf(vz7Var.o1));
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
                    i6 = lvb.l6;
                } else {
                    i6 = lvb.H6;
                }
                jwb.s(imageView2, i6, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 17:
                ((p) this.b).o0(view, (String) this.c);
                return;
            case 18:
                wc8 wc8Var = (wc8) this.b;
                ((ljb) wc8Var.K1).h(new mr8(wc8Var.D0.f, 14, false));
                ((ly0) this.c).dismiss();
                return;
            case 19:
                wc8 wc8Var2 = (wc8) this.b;
                leb lebVar = (leb) this.c;
                ujb ujbVar = wc8Var2.D0;
                if (lebVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i23 = (lebVar.b.longValue() > 0L ? 1 : (lebVar.b.longValue() == 0L ? 0 : -1));
                    Long l = lebVar.b;
                    if (i23 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (lebVar.e && (num = lebVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        ujbVar.L(new bw1(bundle4));
                        return;
                    }
                    ujbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                u31 Q = new c41(wc8Var2.W0, wc8Var2.v0).Q(2131624012, 36, ag6.M0(2131744259, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 20:
                wc8 wc8Var3 = ((rc8) this.b).x;
                p04 alert = ((dfb) this.c).getAlert();
                if (alert != null && (sc8Var = wc8Var3.K1) != null) {
                    ((ljb) sc8Var).h(alert);
                    wc8Var3.n1.a();
                    return;
                }
                return;
            case 21:
                zd8 zd8Var = (zd8) this.b;
                hvb hvbVar = (hvb) this.c;
                ArrayList arrayList = zd8Var.B1;
                ArrayList arrayList2 = zd8Var.C1;
                e eVar4 = zd8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = zd8Var.D1;
                if (zd8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(zd8Var.getContext());
                    alertDialog$Builder7.a.S = ag6.M0(2131754437, null);
                    alertDialog$Builder7.g(ag6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{ag6.M0(2131751674, null), ag6.M0(2131754368, null)}, new vd8(zd8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", ix2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        ol olVar = (ol) arrayList2.get(size);
                        boolean z5 = olVar.d;
                        ?? r15 = olVar.a;
                        if (z5) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = olVar.c(z2);
                            }
                            for (int i24 = z2; i24 < r15.size(); i24++) {
                                sb.insert(lastIndexOf2, ((String) r15.get(i24)) + "\n");
                            }
                        }
                        size--;
                        z2 = false;
                    }
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        ol olVar2 = (ol) arrayList.get(size2);
                        boolean z6 = olVar2.d;
                        ArrayList arrayList3 = olVar2.a;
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
                boolean z7 = eVar4 instanceof bw1;
                if (z7) {
                    bw1 bw1Var = (bw1) eVar4;
                    if (bw1Var.W7()) {
                        rj.I(zd8Var.getContext(), bw1Var.a(), new pd8(zd8Var), hvbVar);
                        return;
                    }
                }
                if (z7) {
                    j = ((bw1) eVar4).a();
                } else {
                    j = 0;
                }
                rj.X(zd8Var.a, j, 1, new wm7(zd8Var, (byte) 13));
                return;
            case 22:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                ny5 ny5Var = (ny5) this.b;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    ny5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof bw1) {
                        ((bw1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    l11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, kh7.s1(photoViewer.U).n4.L2.f, false, false);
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
                        if (obj2 instanceof ws6) {
                            ws6 ws6Var = (ws6) obj2;
                            if (!ws6Var.b || ws6Var.d()) {
                                ws6Var.z = Boolean.valueOf(!ws6Var.c());
                                photoViewer2.k1.setPhotoState(ws6Var.c());
                                boolean c2 = ws6Var.c();
                                ok5 ok5Var = photoViewer2.l1;
                                if (ok5Var != null) {
                                    ok5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new ok5(photoViewer2.F, 3);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                                    if (c2) {
                                        i7 = 2131746935;
                                    } else {
                                        i7 = 2131746934;
                                    }
                                    SpannableStringBuilder append = spannableStringBuilder2.append((CharSequence) ag6.M0(i7, null));
                                    if (c2) {
                                        i8 = 2131231874;
                                    } else {
                                        i8 = 2131231876;
                                    }
                                    append.setSpan(new no2(i8, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, j0f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    ok5 ok5Var2 = photoViewer2.l1;
                                    ok5Var2.r0 = new ch(ok5Var2, (byte) 6);
                                    ok5Var2.d = 3500L;
                                    ok5Var2.w();
                                }
                                tla.c1 = ws6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", tla.c1).apply();
                                return;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            y4c y4cVar = photoViewer2.n1;
                            y4c y4cVar2 = y4cVar;
                            if (y4cVar == null) {
                                ?? r32 = photoViewer2.f0;
                                ?? textView2 = new TextView(activity);
                                textView2.d = new pub(textView2, (byte) 7);
                                textView2.setBackgroundDrawable(lvb.b0(pl.M(3.0f), -871296751));
                                textView2.setTextColor(-1);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setPadding(pl.M(8.0f), pl.M(7.0f), pl.M(8.0f), pl.M(7.0f));
                                textView2.setGravity(16);
                                r32.addView(textView2, j0f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                textView2.setVisibility(8);
                                photoViewer2.n1 = textView2;
                                y4cVar2 = textView2;
                            }
                            y4cVar2.setText(ag6.M0(2131743179, "VideoQualityIsTooLow"));
                            y4c y4cVar3 = photoViewer2.n1;
                            ylc ylcVar = photoViewer2.k1;
                            pub pubVar = y4cVar3.d;
                            if (ylcVar != null) {
                                y4cVar3.a = ylcVar;
                                y4cVar3.a();
                                y4cVar3.c = true;
                                pl.r(pubVar);
                                pl.f3(pubVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = y4cVar3.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    y4cVar3.b.cancel();
                                    y4cVar3.b = null;
                                }
                                if (y4cVar3.getVisibility() != 0) {
                                    y4cVar3.setAlpha(0.0f);
                                    y4cVar3.setVisibility(0);
                                    ViewPropertyAnimator listener = y4cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    y4cVar3.b = listener;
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
                o82.u0((bw1) this.c, 41026, new wm7((kn8) this.b, (byte) 14), null);
                return;
            case 25:
                ((ny5) this.b).N((ny5) this.c);
                return;
            case 26:
                a(view);
                return;
            case 27:
                qu8 qu8Var = (qu8) this.b;
                u89 u89Var = (u89) this.c;
                boolean z8 = qu8Var.w;
                qu8Var.w = !z8;
                if (!z8) {
                    u89Var.I(36);
                    u89Var.L(69);
                } else {
                    u89Var.I(69);
                    u89Var.L(99);
                }
                u89Var.start();
                return;
            case 28:
                RectF rectF = ProfileActivity.a7;
                u31.e();
                l11.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.a7;
                long j2 = profileActivity.e1;
                long j3 = profileActivity.E1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
                if (channelParticipant != null) {
                    tL_chatBannedRights = channelParticipant.banned_rights;
                }
                gf2 gf2Var = new gf2(j2, j3, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
                gf2Var.Y0 = new ww8(profileActivity, chat, gf2Var);
                profileActivity.presentFragment(gf2Var);
                return;
        }
    }

    public cy5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
