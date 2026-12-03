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
public final class qz5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public qz5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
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
        pd pdVar = new pd(3, null, privacySettingsActivity.getParentActivity());
        pdVar.j0 = false;
        pdVar.show();
        TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
        TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
        setaccountttl.ttl = tL_accountDaysTTL;
        tL_accountDaysTTL.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new ss8(privacySettingsActivity, pdVar, setaccountttl, (byte) 1));
    }

    private final void b(View view) {
        gt8 gt8Var = (gt8) this.b;
        k79 k79Var = (k79) this.c;
        boolean z = gt8Var.w;
        gt8Var.w = !z;
        if (!z) {
            k79Var.I(36);
            k79Var.L(69);
        } else {
            k79Var.I(69);
            k79Var.L(99);
        }
        k79Var.start();
    }

    private final void c(View view) {
        RectF rectF = ProfileActivity.Z6;
        t31.e();
        k11.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
    }

    private final void d(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        ProfileActivity profileActivity = (ProfileActivity) this.b;
        TLRPC.Chat chat = (TLRPC.Chat) this.c;
        RectF rectF = ProfileActivity.Z6;
        long j = profileActivity.e1;
        long j2 = profileActivity.E1;
        TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.default_banned_rights;
        TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
        if (channelParticipant != null) {
            tL_chatBannedRights = channelParticipant.banned_rights;
        } else {
            tL_chatBannedRights = null;
        }
        gf2 gf2Var = new gf2(j, j2, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
        gf2Var.Y0 = new ov8(profileActivity, chat, gf2Var);
        profileActivity.presentFragment(gf2Var);
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        char c;
        char c2;
        String a0;
        int i2;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Integer num;
        ib8 ib8Var;
        StringBuilder sb;
        int i8;
        long j;
        int i9;
        int i10;
        int i11 = 8;
        boolean z3 = false;
        int i12 = 1;
        switch (this.a) {
            case 0:
                xz5 xz5Var = (xz5) this.b;
                vz5 vz5Var = (vz5) this.c;
                TLRPC.InputPeer j1 = yg7.s1(xz5Var.a).j1(s87.B1(xz5Var.s1));
                if (xz5Var.r1 == 2) {
                    if (xz5Var.s1 != xz5Var.t1) {
                        if (xz5Var.o1.size() > 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        vz5Var.a(j1, z, false, false);
                    }
                } else {
                    xz5Var.u1 = j1;
                }
                xz5Var.dismiss();
                return;
            case 1:
                j16 j16Var = (j16) this.b;
                e eVar = (e) this.c;
                j16Var.R.dismiss();
                if (j16Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i13 = j16Var.d0;
                    if (i13 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i13 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    rl3 rl3Var = new rl3(bundle);
                    rl3Var.E2 = new x54(j16Var, rl3Var, (byte) 9);
                    eVar.presentFragment(rl3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", j16Var.d0);
                b71 b71Var = new b71(bundle2);
                b71Var.d = j16Var.g0;
                b71Var.Z();
                eVar.presentFragment(b71Var);
                return;
            case 2:
                y26[] y26VarArr = (y26[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ((lf6[]) this.b)[0] = ((y26) view).getCurrentLocale();
                for (int i14 = 0; i14 < 2; i14++) {
                    y26 y26Var = y26VarArr[i14];
                    if (i14 == num2.intValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    y26Var.a.a(z2, true);
                }
                return;
            case 3:
                i86 i86Var = (i86) this.b;
                Context context = (Context) this.c;
                e eVar2 = i86Var.B2;
                int i15 = i86Var.Y1;
                if (i15 != 11 && i15 != 34) {
                    if (i15 != 19 && i15 != 32 && !i86Var.e1()) {
                        if (i15 != 18 && i15 != 20 && i15 != 24 && i15 != 25 && i15 != 26 && i15 != 29 && i15 != 22 && i15 != 23 && i15 != 21 && i15 != 27 && i15 != 28 && i15 != 30 && i15 != 35) {
                            if (!xgc.h(i86Var.a).p() && !yg7.s1(i86Var.a).L3() && !i86Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, i86.g1(i15)));
                                    i86Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            i86Var.dismiss();
                            return;
                        }
                        ol.g(i86Var.W0());
                        i86Var.dismiss();
                        return;
                    }
                    xh1 xh1Var = i86Var.T1;
                    if (xh1Var.b) {
                        if (xgc.h(i86Var.a).p() && lo0.k()) {
                            vn0.i(i86Var.R1, i86Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, i86Var.H0, context);
                        alertDialog$Builder.a.S = of6.M0(2131746748, null);
                        if (i86Var.d1()) {
                            i = 2131746746;
                        } else {
                            i = 2131746747;
                        }
                        alertDialog$Builder.a.U = ol.T2(of6.M0(i, null));
                        alertDialog$Builder.j(of6.M0(2131752109, null), new t76(i86Var, (byte) 0));
                        alertDialog$Builder.g(of6.M0(2131752562, null), new u95((byte) 20));
                        alertDialog$Builder.o();
                        return;
                    } else if (xh1Var.a) {
                        if (xh1Var.c == 0) {
                            if (xh1Var.e && lo0.k()) {
                                i86Var.W1 = true;
                                i86Var.o2.e0 = false;
                                e eVar3 = i86Var.n1;
                                xh1 xh1Var2 = i86Var.T1;
                                ra9 ra9Var = new ra9(eVar3, xh1Var2.h, xh1Var2.k);
                                ra9Var.show();
                                ra9Var.G0 = new o1(i86Var, (byte) 25);
                                return;
                            }
                            i86Var.U0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(i86Var.getContext());
                        af0 af0Var = new af0(i86Var.getContext());
                        af0Var.setRoundRadius(ol.M(30.0f));
                        frameLayout.addView(af0Var, sye.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(wtb.w0(null, wtb.h5, false));
                        frameLayout.addView(new x76(i86Var.getContext(), paint, i86Var.getContext().getDrawable(2131231132)), sye.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(i86Var.getContext());
                        imageView.setImageResource(2131232064);
                        uub.s(imageView, wtb.m6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, sye.e(24, 24, 17));
                        af0 af0Var2 = new af0(i86Var.getContext());
                        af0Var2.setRoundRadius(ol.M(30.0f));
                        frameLayout.addView(af0Var2, sye.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(i86Var.getContext());
                        frameLayout2.addView(frameLayout, sye.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        uub.X(textView, wtb.j5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, sye.t(-1, -2, 0, 24, 80, 24, 0));
                        oc0 oc0Var = new oc0((rtb) null);
                        TLRPC.Chat M0 = yg7.s1(i86Var.a).M0(Long.valueOf(-i86Var.T1.c));
                        oc0Var.p(M0);
                        af0Var.g(M0, oc0Var);
                        oc0 oc0Var2 = new oc0((rtb) null);
                        TLRPC.Chat M02 = yg7.s1(i86Var.a).M0(Long.valueOf(-i86Var.R1));
                        oc0Var2.p(M02);
                        af0Var2.g(M02, oc0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        cn9.r("ReplaceBoostChannelDescription", null, 2131745984, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(of6.M0(2131745986, null), new t76(i86Var, (byte) 1));
                        alertDialog$Builder2.g(of6.M0(2131752562, null), new u95((byte) 21));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i16 = xh1Var.f;
                        if (i16 != 0) {
                            vn0.g(i16);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                qj.x((Context) this.c, of6.M0(2131750834, null), of6.M0(2131745225, null), -1L, new i96((s96) this.b, (byte) 0));
                return;
            case 5:
                s96 s96Var = (s96) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (s96Var.e == null) {
                    p96 p96Var = s96Var.f;
                    if (p96Var.e.h) {
                        int i17 = -s96Var.N;
                        s96Var.N = i17;
                        ol.B3(i17, p96Var, null);
                        return;
                    }
                    tqb tqbVar = (tqb) view;
                    Switch r3 = tqbVar.e;
                    tqbVar.setChecked(!r3.h);
                    q96 q96Var = s96Var.r;
                    if (r3.h) {
                        i11 = 0;
                    }
                    q96Var.setVisibility(i11);
                    ol.r(runnableArr[0]);
                    boolean z4 = r3.h;
                    p96 p96Var2 = s96Var.f;
                    if (z4) {
                        p96Var2.setChecked(false);
                        s96Var.f.setCheckBoxIcon(2131232533);
                        s96Var.h.setText(of6.M0(2131754186, null));
                        l96 l96Var = new l96(s96Var, (byte) 1);
                        runnableArr[0] = l96Var;
                        ol.e3(l96Var, 60L);
                        return;
                    }
                    p96Var2.setCheckBoxIcon(0);
                    s96Var.h.setText(of6.M0(2131754187, null));
                    l96 l96Var2 = new l96(s96Var, (byte) 2);
                    runnableArr[0] = l96Var2;
                    ol.d3(l96Var2);
                    return;
                }
                return;
            case 6:
                ug6 ug6Var = (ug6) this.b;
                ug6Var.B0((pg6) this.c);
                og6 og6Var = ug6Var.P0;
                if (og6Var != null) {
                    og6Var.dismiss();
                    return;
                }
                return;
            case 7:
                ej6 ej6Var = (ej6) this.b;
                Context context2 = (Context) this.c;
                String string = ej6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i18 = lastIndexOf + 1;
                    obj.c = i18;
                    spannableStringBuilder.setSpan(new psb(obj, 0), indexOf, i18, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = of6.M0(2131748471, null);
                SpannableStringBuilder T2 = ol.T2(of6.M0(2131748475, null));
                int i19 = ej6Var.H;
                int i20 = i19 / 86400;
                int i21 = i19 % 86400;
                int i22 = i21 / 3600;
                int i23 = (i21 % 3600) / 60;
                if (i20 == 0 && i22 == 0) {
                    i23 = Math.max(1, i23);
                }
                if (i20 != 0 && i22 != 0) {
                    c = 0;
                    a0 = of6.a0(null, null, 2131748478, of6.G(i20, "Days", new Object[0]), of6.G(i22, "Hours", new Object[0]));
                    c2 = 1;
                } else {
                    c = 0;
                    if (i22 != 0 && i23 != 0) {
                        c2 = 1;
                        a0 = of6.a0(null, null, 2131748478, of6.G(i22, "Hours", new Object[0]), of6.G(i23, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        if (i20 != 0) {
                            a0 = of6.a0(null, null, 2131748477, of6.G(i20, "Days", new Object[0]));
                        } else if (i22 != 0) {
                            a0 = of6.a0(null, null, 2131748477, of6.G(i20, "Hours", new Object[0]));
                        } else {
                            a0 = of6.a0(null, null, 2131748477, of6.G(i23, "Minutes", new Object[0]));
                        }
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = ol.n0(T2, charSequenceArr);
                alertDialog$Builder3.j(of6.M0(2131748479, null), new n35(ej6Var, (byte) 26));
                alertDialog$Builder3.g(of6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                return;
            case 8:
                mj6 mj6Var = (mj6) this.b;
                Context context3 = (Context) this.c;
                rl6 rl6Var = mj6Var.E;
                if (rl6Var.W.getTag() == null) {
                    if (mj6Var.n.has_recovery) {
                        rl6Var.B1(0, true);
                        ConnectionsManager.getInstance(rl6.y0(rl6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new kj6(mj6Var, (byte) 1), 10);
                        return;
                    }
                    ol.u1(mj6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = of6.M0(2131745785, null);
                    alertDialog$Builder4.a.U = of6.M0(2131745787, null);
                    alertDialog$Builder4.j(of6.M0(2131751998, null), null);
                    alertDialog$Builder4.g(of6.M0(2131745831, null), new n35(mj6Var, (byte) 27));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 9:
                uk6 uk6Var = (uk6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = uk6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = uk6Var.s0) != null) {
                    uk6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!uk6Var.g0) {
                    sk6 sk6Var = uk6Var.w;
                    if ((sk6Var == null || sk6Var.getVisibility() == 8) && !uk6Var.l0) {
                        if (uk6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = uk6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = uk6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                                i2 = 1;
                            } catch (Exception e) {
                                i2 = 1;
                                ue4.g(e, true);
                            }
                            uk6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = of6.M0(2131745785, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = uk6Var.b;
                            alertDialog$Builder5.a.U = ol.T2(of6.a0(null, null, 2131751402, objArr));
                            alertDialog$Builder5.h(of6.M0(2131751403, null), new x54(uk6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(of6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(of6.M0(2131751405, null), new jk6(uk6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (uk6Var.v0.W.getTag() == null) {
                            uk6Var.v();
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else {
                    return;
                }
            case 10:
                ql6 ql6Var = (ql6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = ql6Var.R;
                if (toast != null) {
                    toast.cancel();
                    ql6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i24 = ql6Var.P;
                if (i24 > 0 && currentTimeMillis - ql6Var.Q > 1500) {
                    i3 = 0;
                    ql6Var.P = 0;
                    i4 = 0;
                } else {
                    i3 = 0;
                    i4 = i24;
                }
                int i25 = i4 + 1;
                ql6Var.P = i25;
                ql6Var.Q = currentTimeMillis;
                if (i25 >= 5) {
                    ql6Var.P = i3;
                    ql6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(ql6Var.getContext());
                    alertDialog$Builder6.a.S = of6.M0(2131745201, null);
                    if (d21.a) {
                        i5 = 2131751596;
                    } else {
                        i5 = 2131751588;
                    }
                    alertDialog$Builder6.e(new String[]{of6.M0(i5, null), of6.M0(2131751570, null)}, new o30(ql6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i25 > 1) {
                    Toast makeText = Toast.makeText(context5, of6.G(5 - i25, "DebugMenuLoginToast", new Object[0]), 0);
                    ql6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 11:
                s87 s87Var = (s87) this.c;
                bb7 bb7Var = ((za7) this.b).d;
                if (!bb7Var.d0(s87Var)) {
                    bb7Var.getOrCreateStoryViewer().J(bb7Var.getParentActivity(), s87Var.l, ecb.a(bb7Var.f));
                    return;
                }
                return;
            case 12:
                ((wq7) this.b).finishPreviewFragment();
                ((fq7) this.c).run();
                return;
            case 13:
                g01 g01Var = (g01) this.c;
                if (!((jx7) this.b).c2) {
                    g01Var.run();
                    return;
                }
                return;
            case 14:
                my7 my7Var = (my7) this.b;
                pic picVar = (pic) this.c;
                a61 a61Var = my7Var.m1;
                if (a61Var.e0 && !a61Var.R) {
                    ol.u1(my7Var.j1);
                    picVar.a(Long.valueOf(my7Var.o1));
                    return;
                }
                return;
            case 15:
                PasscodeActivity passcodeActivity = (PasscodeActivity) this.b;
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.c;
                atomicBoolean.set(!atomicBoolean.get());
                int selectionStart = passcodeActivity.h.getSelectionStart();
                int selectionEnd = passcodeActivity.h.getSelectionEnd();
                EditTextBoldCursor editTextBoldCursor = passcodeActivity.h;
                if (atomicBoolean.get()) {
                    i6 = 144;
                } else {
                    i6 = 128;
                }
                editTextBoldCursor.setInputType(i6 | 1);
                passcodeActivity.h.setSelection(selectionStart, selectionEnd);
                ImageView imageView2 = passcodeActivity.s;
                if (atomicBoolean.get()) {
                    i7 = wtb.l6;
                } else {
                    i7 = wtb.H6;
                }
                uub.s(imageView2, i7, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 16:
                ((p) this.b).o0(view, (String) this.c);
                return;
            case 17:
                nb8 nb8Var = (nb8) this.b;
                ((xhb) nb8Var.K1).h(new cq8(nb8Var.D0.f, 14, false));
                ((ky0) this.c).dismiss();
                return;
            case 18:
                nb8 nb8Var2 = (nb8) this.b;
                vcb vcbVar = (vcb) this.c;
                gib gibVar = nb8Var2.D0;
                if (vcbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i26 = (vcbVar.b.longValue() > 0L ? 1 : (vcbVar.b.longValue() == 0L ? 0 : -1));
                    Long l = vcbVar.b;
                    if (i26 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (vcbVar.e && (num = vcbVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        gibVar.L(new bw1(bundle4));
                        return;
                    }
                    gibVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                t31 Q = new b41(nb8Var2.W0, nb8Var2.v0).Q(2131624012, 36, of6.M0(2131744304, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 19:
                nb8 nb8Var3 = ((hb8) this.b).x;
                o04 alert = ((ndb) this.c).getAlert();
                if (alert != null && (ib8Var = nb8Var3.K1) != null) {
                    ((xhb) ib8Var).h(alert);
                    nb8Var3.n1.a();
                    return;
                }
                return;
            case 20:
                qc8 qc8Var = (qc8) this.b;
                rtb rtbVar = (rtb) this.c;
                ArrayList arrayList = qc8Var.B1;
                ArrayList arrayList2 = qc8Var.C1;
                e eVar4 = qc8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = qc8Var.D1;
                if (qc8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(qc8Var.getContext());
                    alertDialog$Builder7.a.S = of6.M0(2131754437, null);
                    alertDialog$Builder7.g(of6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{of6.M0(2131751674, null), of6.M0(2131754368, null)}, new mc8(qc8Var));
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
                        nl nlVar = (nl) arrayList2.get(size);
                        boolean z5 = nlVar.d;
                        int i27 = i12;
                        ?? r4 = nlVar.a;
                        if (z5) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = nlVar.c(z3);
                            }
                            for (int i28 = z3; i28 < r4.size(); i28++) {
                                sb.insert(lastIndexOf2, ((String) r4.get(i28)) + "\n");
                            }
                        }
                        size--;
                        i12 = i27;
                        z3 = false;
                    }
                    i8 = i12;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        nl nlVar2 = (nl) arrayList.get(size2);
                        boolean z6 = nlVar2.d;
                        ArrayList arrayList3 = nlVar2.a;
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
                } else {
                    i8 = 1;
                }
                boolean z7 = eVar4 instanceof bw1;
                if (z7) {
                    bw1 bw1Var = (bw1) eVar4;
                    if (bw1Var.W7()) {
                        qj.I(qc8Var.getContext(), bw1Var.a(), new gc8(qc8Var), rtbVar);
                        return;
                    }
                }
                if (z7) {
                    j = ((bw1) eVar4).a();
                } else {
                    j = 0;
                }
                qj.X(qc8Var.a, j, i8, new km7(qc8Var, (byte) 14));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                by5 by5Var = (by5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    by5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof bw1) {
                        ((bw1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    k11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, yg7.s1(photoViewer.U).l4.K2.f, false, false);
                    return;
                }
                return;
            case 22:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.e9;
                if (!photoViewer2.K0() && !photoViewer2.r) {
                    int i29 = photoViewer2.O4;
                    if (i29 >= 0 && i29 < photoViewer2.g7.size()) {
                        Object obj2 = photoViewer2.g7.get(photoViewer2.O4);
                        if (obj2 instanceof ks6) {
                            ks6 ks6Var = (ks6) obj2;
                            if (!ks6Var.b || ks6Var.d()) {
                                ks6Var.z = Boolean.valueOf(!ks6Var.c());
                                photoViewer2.k1.setPhotoState(ks6Var.c());
                                boolean c3 = ks6Var.c();
                                ek5 ek5Var = photoViewer2.l1;
                                if (ek5Var != null) {
                                    ek5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new ek5(photoViewer2.F, 3);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                                    if (c3) {
                                        i9 = 2131746975;
                                    } else {
                                        i9 = 2131746974;
                                    }
                                    SpannableStringBuilder append = spannableStringBuilder2.append((CharSequence) of6.M0(i9, null));
                                    if (c3) {
                                        i10 = 2131231874;
                                    } else {
                                        i10 = 2131231876;
                                    }
                                    append.setSpan(new mo2(i10, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, sye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    ek5 ek5Var2 = photoViewer2.l1;
                                    ek5Var2.r0 = new bh(ek5Var2, (byte) 6);
                                    ek5Var2.d = 3500L;
                                    ek5Var2.w();
                                }
                                lka.c1 = ks6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", lka.c1).apply();
                                return;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            j3c j3cVar = photoViewer2.n1;
                            j3c j3cVar2 = j3cVar;
                            if (j3cVar == null) {
                                ?? r8 = photoViewer2.f0;
                                ?? textView2 = new TextView(activity);
                                textView2.d = new cyb(textView2, (byte) 1);
                                textView2.setBackgroundDrawable(wtb.b0(ol.M(3.0f), -871296751));
                                textView2.setTextColor(-1);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setPadding(ol.M(8.0f), ol.M(7.0f), ol.M(8.0f), ol.M(7.0f));
                                textView2.setGravity(16);
                                r8.addView(textView2, sye.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                textView2.setVisibility(8);
                                photoViewer2.n1 = textView2;
                                j3cVar2 = textView2;
                            }
                            j3cVar2.setText(of6.M0(2131743224, "VideoQualityIsTooLow"));
                            j3c j3cVar3 = photoViewer2.n1;
                            ikc ikcVar = photoViewer2.k1;
                            cyb cybVar = j3cVar3.d;
                            if (ikcVar != null) {
                                j3cVar3.a = ikcVar;
                                j3cVar3.a();
                                j3cVar3.c = true;
                                ol.r(cybVar);
                                ol.e3(cybVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = j3cVar3.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    j3cVar3.b.cancel();
                                    j3cVar3.b = null;
                                }
                                if (j3cVar3.getVisibility() != 0) {
                                    j3cVar3.setAlpha(0.0f);
                                    j3cVar3.setVisibility(0);
                                    ViewPropertyAnimator listener = j3cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    j3cVar3.b = listener;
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
            case 23:
                o82.u0((bw1) this.c, 41026, new km7((cm8) this.b, (byte) 15), null);
                return;
            case 24:
                ((by5) this.b).N((by5) this.c);
                return;
            case 25:
                a(view);
                return;
            case 26:
                b(view);
                return;
            case 27:
                c(view);
                return;
            case 28:
                d(view);
                return;
            default:
                k29 k29Var = (k29) this.b;
                x54 x54Var = (x54) this.c;
                if (k29Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, k29Var.getValue());
                    ug6 ug6Var2 = (ug6) x54Var.b;
                    TLRPC.User user = (TLRPC.User) x54Var.c;
                    if (ug6Var2.getLocationController().h(ug6Var2.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder8 = new AlertDialog$Builder(ug6Var2.getParentActivity());
                        alertDialog$Builder8.a.S = of6.M0(2131745168, null);
                        alertDialog$Builder8.a.U = of6.M0(2131745169, null);
                        alertDialog$Builder8.j(of6.M0(2131745170, null), new jf(ug6Var2, user, max, (byte) 8));
                        alertDialog$Builder8.g(of6.M0(2131752562, null), null);
                        ug6Var2.showDialog(alertDialog$Builder8.a);
                    } else {
                        ug6Var2.O.M = true;
                        ug6Var2.c.setImageResource(2131232219);
                        ug6Var2.r0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        ug6Var2.getLocationController().o(max, ug6Var2.m0, true);
                        z3 = true;
                    }
                    if (z3) {
                        k29Var.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
