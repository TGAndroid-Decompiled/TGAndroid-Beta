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
public final class rz5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public rz5(Object obj, Object obj2, byte b) {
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
        privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new ts8(privacySettingsActivity, pdVar, setaccountttl, (byte) 1));
    }

    private final void b(View view) {
        ht8 ht8Var = (ht8) this.b;
        l79 l79Var = (l79) this.c;
        boolean z = ht8Var.w;
        ht8Var.w = !z;
        if (!z) {
            l79Var.H(36);
            l79Var.K(69);
        } else {
            l79Var.H(69);
            l79Var.K(99);
        }
        l79Var.start();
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
        gf2Var.Y0 = new pv8(profileActivity, chat, gf2Var);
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
        jb8 jb8Var;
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
                yz5 yz5Var = (yz5) this.b;
                wz5 wz5Var = (wz5) this.c;
                TLRPC.InputPeer j1 = zg7.s1(yz5Var.a).j1(t87.B1(yz5Var.s1));
                if (yz5Var.r1 == 2) {
                    if (yz5Var.s1 != yz5Var.t1) {
                        if (yz5Var.o1.size() > 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        wz5Var.a(j1, z, false, false);
                    }
                } else {
                    yz5Var.u1 = j1;
                }
                yz5Var.dismiss();
                return;
            case 1:
                k16 k16Var = (k16) this.b;
                e eVar = (e) this.c;
                k16Var.R.dismiss();
                if (k16Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i13 = k16Var.d0;
                    if (i13 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i13 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    rl3 rl3Var = new rl3(bundle);
                    rl3Var.E2 = new x54(k16Var, rl3Var, (byte) 9);
                    eVar.presentFragment(rl3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", k16Var.d0);
                b71 b71Var = new b71(bundle2);
                b71Var.d = k16Var.g0;
                b71Var.Z();
                eVar.presentFragment(b71Var);
                return;
            case 2:
                z26[] z26VarArr = (z26[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ((mf6[]) this.b)[0] = ((z26) view).getCurrentLocale();
                for (int i14 = 0; i14 < 2; i14++) {
                    z26 z26Var = z26VarArr[i14];
                    if (i14 == num2.intValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z26Var.a.a(z2, true);
                }
                return;
            case 3:
                j86 j86Var = (j86) this.b;
                Context context = (Context) this.c;
                e eVar2 = j86Var.B2;
                int i15 = j86Var.Y1;
                if (i15 != 11 && i15 != 34) {
                    if (i15 != 19 && i15 != 32 && !j86Var.e1()) {
                        if (i15 != 18 && i15 != 20 && i15 != 24 && i15 != 25 && i15 != 26 && i15 != 29 && i15 != 22 && i15 != 23 && i15 != 21 && i15 != 27 && i15 != 28 && i15 != 30 && i15 != 35) {
                            if (!ygc.h(j86Var.a).p() && !zg7.s1(j86Var.a).L3() && !j86Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, j86.g1(i15)));
                                    j86Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            j86Var.dismiss();
                            return;
                        }
                        ol.g(j86Var.W0());
                        j86Var.dismiss();
                        return;
                    }
                    xh1 xh1Var = j86Var.T1;
                    if (xh1Var.b) {
                        if (ygc.h(j86Var.a).p() && lo0.k()) {
                            vn0.i(j86Var.R1, j86Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j86Var.H0, context);
                        alertDialog$Builder.a.S = pf6.M0(2131746748, null);
                        if (j86Var.d1()) {
                            i = 2131746746;
                        } else {
                            i = 2131746747;
                        }
                        alertDialog$Builder.a.U = ol.T2(pf6.M0(i, null));
                        alertDialog$Builder.j(pf6.M0(2131752109, null), new u76(j86Var, (byte) 0));
                        alertDialog$Builder.g(pf6.M0(2131752562, null), new v95((byte) 20));
                        alertDialog$Builder.o();
                        return;
                    } else if (xh1Var.a) {
                        if (xh1Var.c == 0) {
                            if (xh1Var.e && lo0.k()) {
                                j86Var.W1 = true;
                                j86Var.o2.e0 = false;
                                e eVar3 = j86Var.n1;
                                xh1 xh1Var2 = j86Var.T1;
                                sa9 sa9Var = new sa9(eVar3, xh1Var2.h, xh1Var2.k);
                                sa9Var.show();
                                sa9Var.G0 = new o1(j86Var, (byte) 25);
                                return;
                            }
                            j86Var.U0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(j86Var.getContext());
                        af0 af0Var = new af0(j86Var.getContext());
                        af0Var.setRoundRadius(ol.M(30.0f));
                        frameLayout.addView(af0Var, tye.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(xtb.w0(null, xtb.h5, false));
                        frameLayout.addView(new y76(j86Var.getContext(), paint, j86Var.getContext().getDrawable(2131231132)), tye.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(j86Var.getContext());
                        imageView.setImageResource(2131232064);
                        vub.s(imageView, xtb.m6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, tye.e(24, 24, 17));
                        af0 af0Var2 = new af0(j86Var.getContext());
                        af0Var2.setRoundRadius(ol.M(30.0f));
                        frameLayout.addView(af0Var2, tye.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(j86Var.getContext());
                        frameLayout2.addView(frameLayout, tye.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        vub.X(textView, xtb.j5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, tye.t(-1, -2, 0, 24, 80, 24, 0));
                        oc0 oc0Var = new oc0((stb) null);
                        TLRPC.Chat M0 = zg7.s1(j86Var.a).M0(Long.valueOf(-j86Var.T1.c));
                        oc0Var.p(M0);
                        af0Var.g(M0, oc0Var);
                        oc0 oc0Var2 = new oc0((stb) null);
                        TLRPC.Chat M02 = zg7.s1(j86Var.a).M0(Long.valueOf(-j86Var.R1));
                        oc0Var2.p(M02);
                        af0Var2.g(M02, oc0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        dn9.r("ReplaceBoostChannelDescription", null, 2131745984, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(pf6.M0(2131745986, null), new u76(j86Var, (byte) 1));
                        alertDialog$Builder2.g(pf6.M0(2131752562, null), new v95((byte) 21));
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
                qj.x((Context) this.c, pf6.M0(2131750834, null), pf6.M0(2131745225, null), -1L, new j96((t96) this.b, (byte) 0));
                return;
            case 5:
                t96 t96Var = (t96) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (t96Var.e == null) {
                    q96 q96Var = t96Var.f;
                    if (q96Var.e.h) {
                        int i17 = -t96Var.N;
                        t96Var.N = i17;
                        ol.B3(i17, q96Var, null);
                        return;
                    }
                    uqb uqbVar = (uqb) view;
                    Switch r3 = uqbVar.e;
                    uqbVar.setChecked(!r3.h);
                    r96 r96Var = t96Var.r;
                    if (r3.h) {
                        i11 = 0;
                    }
                    r96Var.setVisibility(i11);
                    ol.r(runnableArr[0]);
                    boolean z4 = r3.h;
                    q96 q96Var2 = t96Var.f;
                    if (z4) {
                        q96Var2.setChecked(false);
                        t96Var.f.setCheckBoxIcon(2131232533);
                        t96Var.h.setText(pf6.M0(2131754186, null));
                        m96 m96Var = new m96(t96Var, (byte) 1);
                        runnableArr[0] = m96Var;
                        ol.e3(m96Var, 60L);
                        return;
                    }
                    q96Var2.setCheckBoxIcon(0);
                    t96Var.h.setText(pf6.M0(2131754187, null));
                    m96 m96Var2 = new m96(t96Var, (byte) 2);
                    runnableArr[0] = m96Var2;
                    ol.d3(m96Var2);
                    return;
                }
                return;
            case 6:
                vg6 vg6Var = (vg6) this.b;
                vg6Var.B0((qg6) this.c);
                pg6 pg6Var = vg6Var.P0;
                if (pg6Var != null) {
                    pg6Var.dismiss();
                    return;
                }
                return;
            case 7:
                fj6 fj6Var = (fj6) this.b;
                Context context2 = (Context) this.c;
                String string = fj6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i18 = lastIndexOf + 1;
                    obj.c = i18;
                    spannableStringBuilder.setSpan(new qsb(obj, 0), indexOf, i18, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = pf6.M0(2131748471, null);
                SpannableStringBuilder T2 = ol.T2(pf6.M0(2131748475, null));
                int i19 = fj6Var.H;
                int i20 = i19 / 86400;
                int i21 = i19 % 86400;
                int i22 = i21 / 3600;
                int i23 = (i21 % 3600) / 60;
                if (i20 == 0 && i22 == 0) {
                    i23 = Math.max(1, i23);
                }
                if (i20 != 0 && i22 != 0) {
                    c = 0;
                    a0 = pf6.a0(null, null, 2131748478, pf6.G(i20, "Days", new Object[0]), pf6.G(i22, "Hours", new Object[0]));
                    c2 = 1;
                } else {
                    c = 0;
                    if (i22 != 0 && i23 != 0) {
                        c2 = 1;
                        a0 = pf6.a0(null, null, 2131748478, pf6.G(i22, "Hours", new Object[0]), pf6.G(i23, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        if (i20 != 0) {
                            a0 = pf6.a0(null, null, 2131748477, pf6.G(i20, "Days", new Object[0]));
                        } else if (i22 != 0) {
                            a0 = pf6.a0(null, null, 2131748477, pf6.G(i20, "Hours", new Object[0]));
                        } else {
                            a0 = pf6.a0(null, null, 2131748477, pf6.G(i23, "Minutes", new Object[0]));
                        }
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = ol.n0(T2, charSequenceArr);
                alertDialog$Builder3.j(pf6.M0(2131748479, null), new o35(fj6Var, (byte) 26));
                alertDialog$Builder3.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder3.o();
                return;
            case 8:
                nj6 nj6Var = (nj6) this.b;
                Context context3 = (Context) this.c;
                sl6 sl6Var = nj6Var.E;
                if (sl6Var.W.getTag() == null) {
                    if (nj6Var.n.has_recovery) {
                        sl6Var.B1(0, true);
                        ConnectionsManager.getInstance(sl6.y0(sl6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new lj6(nj6Var, (byte) 1), 10);
                        return;
                    }
                    ol.u1(nj6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = pf6.M0(2131745785, null);
                    alertDialog$Builder4.a.U = pf6.M0(2131745787, null);
                    alertDialog$Builder4.j(pf6.M0(2131751998, null), null);
                    alertDialog$Builder4.g(pf6.M0(2131745831, null), new o35(nj6Var, (byte) 27));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 9:
                vk6 vk6Var = (vk6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = vk6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = vk6Var.s0) != null) {
                    vk6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!vk6Var.g0) {
                    tk6 tk6Var = vk6Var.w;
                    if ((tk6Var == null || tk6Var.getVisibility() == 8) && !vk6Var.l0) {
                        if (vk6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = vk6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = vk6Var.c;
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
                                ve4.g(e, true);
                            }
                            vk6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = pf6.M0(2131745785, null);
                            Object[] objArr = new Object[i2];
                            objArr[0] = vk6Var.b;
                            alertDialog$Builder5.a.U = ol.T2(pf6.a0(null, null, 2131751402, objArr));
                            alertDialog$Builder5.h(pf6.M0(2131751403, null), new x54(vk6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(pf6.M0(2131751998, null), null);
                            alertDialog$Builder5.g(pf6.M0(2131751405, null), new kk6(vk6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (vk6Var.v0.W.getTag() == null) {
                            vk6Var.v();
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
                rl6 rl6Var = (rl6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = rl6Var.R;
                if (toast != null) {
                    toast.cancel();
                    rl6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i24 = rl6Var.P;
                if (i24 > 0 && currentTimeMillis - rl6Var.Q > 1500) {
                    i3 = 0;
                    rl6Var.P = 0;
                    i4 = 0;
                } else {
                    i3 = 0;
                    i4 = i24;
                }
                int i25 = i4 + 1;
                rl6Var.P = i25;
                rl6Var.Q = currentTimeMillis;
                if (i25 >= 5) {
                    rl6Var.P = i3;
                    rl6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(rl6Var.getContext());
                    alertDialog$Builder6.a.S = pf6.M0(2131745201, null);
                    if (d21.a) {
                        i5 = 2131751596;
                    } else {
                        i5 = 2131751588;
                    }
                    alertDialog$Builder6.e(new String[]{pf6.M0(i5, null), pf6.M0(2131751570, null)}, new o30(rl6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i25 > 1) {
                    Toast makeText = Toast.makeText(context5, pf6.G(5 - i25, "DebugMenuLoginToast", new Object[0]), 0);
                    rl6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 11:
                t87 t87Var = (t87) this.c;
                cb7 cb7Var = ((ab7) this.b).d;
                if (!cb7Var.d0(t87Var)) {
                    cb7Var.getOrCreateStoryViewer().J(cb7Var.getParentActivity(), t87Var.l, fcb.a(cb7Var.f));
                    return;
                }
                return;
            case 12:
                ((xq7) this.b).finishPreviewFragment();
                ((gq7) this.c).run();
                return;
            case 13:
                g01 g01Var = (g01) this.c;
                if (!((kx7) this.b).c2) {
                    g01Var.run();
                    return;
                }
                return;
            case 14:
                ny7 ny7Var = (ny7) this.b;
                qic qicVar = (qic) this.c;
                a61 a61Var = ny7Var.m1;
                if (a61Var.e0 && !a61Var.R) {
                    ol.u1(ny7Var.j1);
                    qicVar.a(Long.valueOf(ny7Var.o1));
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
                    i7 = xtb.l6;
                } else {
                    i7 = xtb.H6;
                }
                vub.s(imageView2, i7, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 16:
                ((p) this.b).o0(view, (String) this.c);
                return;
            case 17:
                ob8 ob8Var = (ob8) this.b;
                ((yhb) ob8Var.K1).h(new dq8(ob8Var.D0.f, 14, false));
                ((ky0) this.c).dismiss();
                return;
            case 18:
                ob8 ob8Var2 = (ob8) this.b;
                wcb wcbVar = (wcb) this.c;
                hib hibVar = ob8Var2.D0;
                if (wcbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i26 = (wcbVar.b.longValue() > 0L ? 1 : (wcbVar.b.longValue() == 0L ? 0 : -1));
                    Long l = wcbVar.b;
                    if (i26 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (wcbVar.e && (num = wcbVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        hibVar.L(new bw1(bundle4));
                        return;
                    }
                    hibVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                t31 Q = new b41(ob8Var2.W0, ob8Var2.v0).Q(2131624012, 36, pf6.M0(2131744304, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 19:
                ob8 ob8Var3 = ((ib8) this.b).x;
                o04 alert = ((odb) this.c).getAlert();
                if (alert != null && (jb8Var = ob8Var3.K1) != null) {
                    ((yhb) jb8Var).h(alert);
                    ob8Var3.n1.a();
                    return;
                }
                return;
            case 20:
                rc8 rc8Var = (rc8) this.b;
                stb stbVar = (stb) this.c;
                ArrayList arrayList = rc8Var.B1;
                ArrayList arrayList2 = rc8Var.C1;
                e eVar4 = rc8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = rc8Var.D1;
                if (rc8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(rc8Var.getContext());
                    alertDialog$Builder7.a.S = pf6.M0(2131754437, null);
                    alertDialog$Builder7.g(pf6.M0(2131752562, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{pf6.M0(2131751674, null), pf6.M0(2131754368, null)}, new nc8(rc8Var));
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
                        qj.I(rc8Var.getContext(), bw1Var.a(), new hc8(rc8Var), stbVar);
                        return;
                    }
                }
                if (z7) {
                    j = ((bw1) eVar4).a();
                } else {
                    j = 0;
                }
                qj.X(rc8Var.a, j, i8, new lm7(rc8Var, (byte) 14));
                return;
            case 21:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                cy5 cy5Var = (cy5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    cy5Var.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof bw1) {
                        ((bw1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    k11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, zg7.s1(photoViewer.U).l4.J2.f, false, false);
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
                        if (obj2 instanceof ls6) {
                            ls6 ls6Var = (ls6) obj2;
                            if (!ls6Var.b || ls6Var.d()) {
                                ls6Var.z = Boolean.valueOf(!ls6Var.c());
                                photoViewer2.k1.setPhotoState(ls6Var.c());
                                boolean c3 = ls6Var.c();
                                fk5 fk5Var = photoViewer2.l1;
                                if (fk5Var != null) {
                                    fk5Var.f(true);
                                    photoViewer2.l1 = null;
                                }
                                if (photoViewer2.F != null) {
                                    photoViewer2.l1 = new fk5(photoViewer2.F, 3);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                                    if (c3) {
                                        i9 = 2131746975;
                                    } else {
                                        i9 = 2131746974;
                                    }
                                    SpannableStringBuilder append = spannableStringBuilder2.append((CharSequence) pf6.M0(i9, null));
                                    if (c3) {
                                        i10 = 2131231874;
                                    } else {
                                        i10 = 2131231876;
                                    }
                                    append.setSpan(new mo2(i10, 0), 0, 1, 33);
                                    photoViewer2.l1.u(append);
                                    photoViewer2.f0.addView(photoViewer2.l1, tye.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.l1.setTranslationY(photoViewer2.Q0.getTranslationY());
                                    photoViewer2.l1.p(0.0f, (photoViewer2.k1.getWidth() / 2.0f) + photoViewer2.k1.getX() + photoViewer2.I0.getX());
                                    fk5 fk5Var2 = photoViewer2.l1;
                                    fk5Var2.r0 = new bh(fk5Var2, (byte) 6);
                                    fk5Var2.d = 3500L;
                                    fk5Var2.w();
                                }
                                mka.c1 = ls6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", mka.c1).apply();
                                return;
                            }
                        }
                    }
                    if (photoViewer2.k1.getTag() == null) {
                        if (photoViewer2.q8) {
                            k3c k3cVar = photoViewer2.n1;
                            k3c k3cVar2 = k3cVar;
                            if (k3cVar == null) {
                                ?? r8 = photoViewer2.f0;
                                ?? textView2 = new TextView(activity);
                                textView2.d = new dyb(textView2, (byte) 1);
                                textView2.setBackgroundDrawable(xtb.b0(ol.M(3.0f), -871296751));
                                textView2.setTextColor(-1);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setPadding(ol.M(8.0f), ol.M(7.0f), ol.M(8.0f), ol.M(7.0f));
                                textView2.setGravity(16);
                                r8.addView(textView2, tye.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                textView2.setVisibility(8);
                                photoViewer2.n1 = textView2;
                                k3cVar2 = textView2;
                            }
                            k3cVar2.setText(pf6.M0(2131743224, "VideoQualityIsTooLow"));
                            k3c k3cVar3 = photoViewer2.n1;
                            jkc jkcVar = photoViewer2.k1;
                            dyb dybVar = k3cVar3.d;
                            if (jkcVar != null) {
                                k3cVar3.a = jkcVar;
                                k3cVar3.a();
                                k3cVar3.c = true;
                                ol.r(dybVar);
                                ol.e3(dybVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = k3cVar3.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    k3cVar3.b.cancel();
                                    k3cVar3.b = null;
                                }
                                if (k3cVar3.getVisibility() != 0) {
                                    k3cVar3.setAlpha(0.0f);
                                    k3cVar3.setVisibility(0);
                                    ViewPropertyAnimator listener = k3cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    k3cVar3.b = listener;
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
                o82.u0((bw1) this.c, 41026, new lm7((dm8) this.b, (byte) 15), null);
                return;
            case 24:
                ((cy5) this.b).N((cy5) this.c);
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
                l29 l29Var = (l29) this.b;
                x54 x54Var = (x54) this.c;
                if (l29Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, l29Var.getValue());
                    vg6 vg6Var2 = (vg6) x54Var.b;
                    TLRPC.User user = (TLRPC.User) x54Var.c;
                    if (vg6Var2.getLocationController().h(vg6Var2.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder8 = new AlertDialog$Builder(vg6Var2.getParentActivity());
                        alertDialog$Builder8.a.S = pf6.M0(2131745168, null);
                        alertDialog$Builder8.a.U = pf6.M0(2131745169, null);
                        alertDialog$Builder8.j(pf6.M0(2131745170, null), new jf(vg6Var2, user, max, (byte) 8));
                        alertDialog$Builder8.g(pf6.M0(2131752562, null), null);
                        vg6Var2.showDialog(alertDialog$Builder8.a);
                    } else {
                        vg6Var2.O.M = true;
                        vg6Var2.c.setImageResource(2131232219);
                        vg6Var2.r0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        vg6Var2.getLocationController().o(max, vg6Var2.m0, true);
                        z3 = true;
                    }
                    if (z3) {
                        l29Var.a();
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
