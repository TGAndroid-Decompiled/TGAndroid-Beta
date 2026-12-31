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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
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
import org.telegram.ui.m;
public final class kx5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public kx5(PhotoViewer photoViewer, wx5 wx5Var) {
        this.a = (byte) 23;
        this.c = photoViewer;
        this.b = wx5Var;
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
        bf bfVar = new bf(3, null, privacySettingsActivity.getParentActivity());
        bfVar.m0 = false;
        bfVar.show();
        ?? tLMethod = new TLMethod();
        ?? tLObject = new TLObject();
        tLMethod.ttl = tLObject;
        tLObject.days = i;
        privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod, new z78(privacySettingsActivity, bfVar, (Object) tLMethod, (byte) 4));
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        int i;
        char c;
        String a0;
        ahd ahdVar;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        Integer num;
        tb8 tb8Var;
        StringBuilder sb;
        long j;
        int i7;
        int i8;
        int i9 = 8;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                wx5 wx5Var = (wx5) this.b;
                ((pi3) this.c).run();
                if (wx5Var.Q) {
                    wx5Var.v();
                    return;
                }
                return;
            case 1:
                ((wx5) this.b).v();
                ((ag6) this.c).run();
                return;
            case 2:
                oz5 oz5Var = (oz5) this.b;
                nz5 nz5Var = (nz5) this.c;
                h4c n1 = gg7.w1(oz5Var.a).n1(z77.G1(oz5Var.v1));
                if (oz5Var.u1 == 2) {
                    if (oz5Var.v1 != oz5Var.w1) {
                        if (oz5Var.r1.size() <= 1) {
                            z3 = false;
                        }
                        nz5Var.a(n1, z3, false, false);
                    }
                } else {
                    oz5Var.x1 = n1;
                }
                oz5Var.dismiss();
                return;
            case 3:
                a16 a16Var = (a16) this.b;
                e eVar = (e) this.c;
                a16Var.U.dismiss();
                if (a16Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i10 = a16Var.g0;
                    if (i10 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i10 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    jl3 jl3Var = new jl3(bundle);
                    jl3Var.H2 = new sv3(a16Var, jl3Var, (byte) 13);
                    eVar.presentFragment(jl3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", a16Var.g0);
                k71 k71Var = new k71(bundle2);
                k71Var.d = a16Var.j0;
                k71Var.e0();
                eVar.presentFragment(k71Var);
                return;
            case 4:
                p26[] p26VarArr = (p26[]) this.c;
                String str = LaunchActivity.I1;
                Integer num2 = (Integer) view.getTag();
                ((of6[]) this.b)[0] = ((p26) view).getCurrentLocale();
                for (int i11 = 0; i11 < 2; i11++) {
                    p26 p26Var = p26VarArr[i11];
                    if (i11 == num2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    p26Var.a.a(z, true);
                }
                return;
            case 5:
                z76 z76Var = (z76) this.b;
                Context context = (Context) this.c;
                e eVar2 = z76Var.E2;
                int i12 = z76Var.b2;
                if (i12 != 11 && i12 != 34) {
                    if (i12 != 19 && i12 != 32 && !z76Var.f1()) {
                        if (i12 != 18 && i12 != 20 && i12 != 24 && i12 != 25 && i12 != 26 && i12 != 29 && i12 != 22 && i12 != 23 && i12 != 21 && i12 != 27 && i12 != 28 && i12 != 30 && i12 != 35) {
                            if (!zhf.h(z76Var.a).p() && !gg7.w1(z76Var.a).R3() && !z76Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, z76.h1(i12)));
                                    z76Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            z76Var.dismiss();
                            return;
                        }
                        pm.g(z76Var.X0());
                        z76Var.dismiss();
                        return;
                    }
                    vh1 vh1Var = z76Var.W1;
                    if (vh1Var.b) {
                        if (zhf.h(z76Var.a).p() && fp0.k()) {
                            x3h.i(z76Var.U1, z76Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z76Var.K0, context);
                        alertDialog$Builder.a.V = rf6.M0(2131746565, null);
                        if (z76Var.e1()) {
                            i = 2131746563;
                        } else {
                            i = 2131746564;
                        }
                        alertDialog$Builder.a.X = pm.X2(rf6.M0(i, null));
                        alertDialog$Builder.j(rf6.M0(2131752075, null), new n76(z76Var, (byte) 0));
                        alertDialog$Builder.g(rf6.M0(2131752532, null), new c85((byte) 24));
                        alertDialog$Builder.o();
                        return;
                    } else if (vh1Var.a) {
                        if (vh1Var.c == 0) {
                            if (vh1Var.e && fp0.k()) {
                                z76Var.Z1 = true;
                                z76Var.r2.h0 = false;
                                e eVar3 = z76Var.q1;
                                vh1 vh1Var2 = z76Var.W1;
                                z99 z99Var = new z99(eVar3, vh1Var2.h, vh1Var2.k);
                                z99Var.show();
                                z99Var.J0 = new n1(z76Var, (byte) 25);
                                return;
                            }
                            z76Var.V0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(z76Var.getContext());
                        wf0 wf0Var = new wf0(z76Var.getContext());
                        wf0Var.setRoundRadius(pm.M(30.0f));
                        frameLayout.addView(wf0Var, g2i.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(ave.v0(null, ave.b5, false));
                        frameLayout.addView(new q76(z76Var.getContext(), paint, z76Var.getContext().getDrawable(2131231133)), g2i.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(z76Var.getContext());
                        imageView.setImageResource(2131232071);
                        bwe.s(imageView, ave.g6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, g2i.e(24, 24, 17));
                        wf0 wf0Var2 = new wf0(z76Var.getContext());
                        wf0Var2.setRoundRadius(pm.M(30.0f));
                        frameLayout.addView(wf0Var2, g2i.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(z76Var.getContext());
                        frameLayout2.addView(frameLayout, g2i.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        bwe.X(textView, ave.d5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, g2i.t(-1, -2, 0, 24, 80, 24, 0));
                        nd0 nd0Var = new nd0((wue) null);
                        iqb O0 = gg7.w1(z76Var.a).O0(Long.valueOf(-z76Var.W1.c));
                        nd0Var.o(O0);
                        wf0Var.g(O0, nd0Var);
                        nd0 nd0Var2 = new nd0((wue) null);
                        iqb O02 = gg7.w1(z76Var.a).O0(Long.valueOf(-z76Var.U1));
                        nd0Var2.o(O02);
                        wf0Var2.g(O02, nd0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        dd8.p("ReplaceBoostChannelDescription", null, 2131745799, new Object[]{O0.title, O02.title}, textView);
                        alertDialog$Builder2.j(rf6.M0(2131745801, null), new n76(z76Var, (byte) 1));
                        alertDialog$Builder2.g(rf6.M0(2131752532, null), new c85((byte) 25));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i13 = vh1Var.f;
                        if (i13 != 0) {
                            x3h.g(i13);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 6:
                sk.x((Context) this.c, rf6.M0(2131750800, null), rf6.M0(2131745033, null), -1L, new z86((i96) this.b, (byte) 0));
                return;
            case 7:
                i96 i96Var = (i96) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (i96Var.e == null) {
                    g96 g96Var = i96Var.f;
                    if (g96Var.e.h) {
                        int i14 = -i96Var.Q;
                        i96Var.Q = i14;
                        pm.F3(i14, g96Var, null);
                        return;
                    }
                    vre vreVar = (vre) view;
                    Switch r3 = vreVar.e;
                    vreVar.setChecked(!r3.h);
                    h96 h96Var = i96Var.r;
                    if (r3.h) {
                        i9 = 0;
                    }
                    h96Var.setVisibility(i9);
                    pm.r(runnableArr[0]);
                    boolean z4 = r3.h;
                    g96 g96Var2 = i96Var.f;
                    if (z4) {
                        g96Var2.setChecked(false);
                        i96Var.f.setCheckBoxIcon(2131232544);
                        i96Var.h.setText(rf6.M0(2131754154, null));
                        c96 c96Var = new c96(i96Var, (byte) 1);
                        runnableArr[0] = c96Var;
                        pm.i3(c96Var, 60L);
                        return;
                    }
                    g96Var2.setCheckBoxIcon(0);
                    i96Var.h.setText(rf6.M0(2131754155, null));
                    c96 c96Var2 = new c96(i96Var, (byte) 2);
                    runnableArr[0] = c96Var2;
                    pm.h3(c96Var2);
                    return;
                }
                return;
            case 8:
                vg6 vg6Var = (vg6) this.b;
                vg6Var.J0((qg6) this.c);
                pg6 pg6Var = vg6Var.S0;
                if (pg6Var != null) {
                    pg6Var.dismiss();
                    return;
                }
                return;
            case 9:
                ej6 ej6Var = (ej6) this.b;
                Context context2 = (Context) this.c;
                String string = ej6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i15 = lastIndexOf + 1;
                    obj.c = i15;
                    spannableStringBuilder.setSpan(new rte(obj, 0), indexOf, i15, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = rf6.M0(2131748334, null);
                SpannableStringBuilder X2 = pm.X2(rf6.M0(2131748338, null));
                int i16 = ej6Var.K;
                int i17 = i16 / 86400;
                int i18 = i16 % 86400;
                int i19 = i18 / 3600;
                int i20 = (i18 % 3600) / 60;
                if (i17 == 0 && i19 == 0) {
                    i20 = Math.max(1, i20);
                }
                if (i17 != 0 && i19 != 0) {
                    c = 0;
                    a0 = rf6.a0(null, null, 2131748341, rf6.G(i17, "Days", new Object[0]), rf6.G(i19, "Hours", new Object[0]));
                } else {
                    c = 0;
                    if (i19 != 0 && i20 != 0) {
                        a0 = rf6.a0(null, null, 2131748341, rf6.G(i19, "Hours", new Object[0]), rf6.G(i20, "Minutes", new Object[0]));
                    } else if (i17 != 0) {
                        a0 = rf6.a0(null, null, 2131748340, rf6.G(i17, "Days", new Object[0]));
                    } else if (i19 != 0) {
                        a0 = rf6.a0(null, null, 2131748340, rf6.G(i17, "Hours", new Object[0]));
                    } else {
                        a0 = rf6.a0(null, null, 2131748340, rf6.G(i20, "Minutes", new Object[0]));
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.X = pm.n0(X2, charSequenceArr);
                alertDialog$Builder3.j(rf6.M0(2131748342, null), new q56(ej6Var, (byte) 2));
                alertDialog$Builder3.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder3.o();
                return;
            case 10:
                nj6 nj6Var = (nj6) this.b;
                Context context3 = (Context) this.c;
                tl6 tl6Var = nj6Var.H;
                if (tl6Var.Z.getTag() == null) {
                    if (nj6Var.n.has_recovery) {
                        tl6Var.R1(0, true);
                        ConnectionsManager.getInstance(tl6.N0(tl6Var)).sendRequest(new ewd((byte) 17), new kj6(nj6Var, (byte) 1), 10);
                        return;
                    }
                    pm.x1(nj6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.V = rf6.M0(2131745599, null);
                    alertDialog$Builder4.a.X = rf6.M0(2131745601, null);
                    alertDialog$Builder4.j(rf6.M0(2131751964, null), null);
                    alertDialog$Builder4.g(rf6.M0(2131745645, null), new q56(nj6Var, (byte) 3));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 11:
                yk6 yk6Var = (yk6) this.b;
                Context context4 = (Context) this.c;
                tl6 tl6Var2 = yk6Var.y0;
                if (tl6Var2.J == 4) {
                    if (!yk6Var.j0) {
                        aoa.m0(tl6Var2, new ud((byte) 10), true);
                        return;
                    }
                    return;
                }
                Bundle bundle3 = yk6Var.u0;
                if (bundle3 != null && (ahdVar = yk6Var.v0) != null) {
                    tl6Var2.F1(bundle3, ahdVar, true);
                    return;
                } else if (!yk6Var.j0) {
                    wk6 wk6Var = yk6Var.w;
                    if ((wk6Var == null || wk6Var.getVisibility() == 8) && !yk6Var.o0) {
                        if (yk6Var.m0 == 0) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.phone_number = yk6Var.d;
                            tLMethod.phone_code_hash = yk6Var.c;
                            tLMethod.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tLMethod.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                qe4.g(e, true);
                            }
                            yk6Var.y0.getConnectionsManager().sendRequest(tLMethod, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.V = rf6.M0(2131745599, null);
                            alertDialog$Builder5.a.X = pm.X2(rf6.a0(null, null, 2131751368, yk6Var.b));
                            alertDialog$Builder5.h(rf6.M0(2131751369, null), new jk6(yk6Var, context4, (byte) 1));
                            alertDialog$Builder5.j(rf6.M0(2131751964, null), null);
                            alertDialog$Builder5.g(rf6.M0(2131751371, null), new nk6(yk6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (yk6Var.y0.Z.getTag() == null) {
                            yk6Var.v();
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                } else {
                    return;
                }
            case 12:
                sl6 sl6Var = (sl6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = sl6Var.U;
                if (toast != null) {
                    toast.cancel();
                    sl6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i21 = sl6Var.S;
                if (i21 > 0 && currentTimeMillis - sl6Var.T > 1500) {
                    i2 = 0;
                    sl6Var.S = 0;
                    i3 = 0;
                } else {
                    i2 = 0;
                    i3 = i21;
                }
                int i22 = i3 + 1;
                sl6Var.S = i22;
                sl6Var.T = currentTimeMillis;
                if (i22 >= 5) {
                    sl6Var.S = i2;
                    sl6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(sl6Var.getContext());
                    alertDialog$Builder6.a.V = rf6.M0(2131745009, null);
                    if (n21.a) {
                        i4 = 2131751562;
                    } else {
                        i4 = 2131751554;
                    }
                    alertDialog$Builder6.e(new String[]{rf6.M0(i4, null), rf6.M0(2131751536, null)}, new n40(sl6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i22 > 1) {
                    Toast makeText = Toast.makeText(context5, rf6.G(5 - i22, "DebugMenuLoginToast", new Object[0]), 0);
                    sl6Var.U = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 13:
                z77 z77Var = (z77) this.c;
                da7 da7Var = (da7) ((st) this.b).e;
                if (!da7Var.k0(z77Var)) {
                    da7Var.getOrCreateStoryViewer().J(da7Var.getParentActivity(), z77Var.l, b9b.a(da7Var.f));
                    return;
                }
                return;
            case 14:
                ((rq7) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 15:
                p01 p01Var = (p01) this.c;
                if (!((ly7) this.b).f2) {
                    p01Var.run();
                    return;
                }
                return;
            case 16:
                rz7 rz7Var = (rz7) this.b;
                yjf yjfVar = (yjf) this.c;
                k61 k61Var = rz7Var.p1;
                if (k61Var.h0 && !k61Var.U) {
                    pm.x1(rz7Var.m1);
                    yjfVar.a(Long.valueOf(rz7Var.r1));
                    return;
                }
                return;
            case 17:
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
                    i6 = ave.f6;
                } else {
                    i6 = ave.B6;
                }
                bwe.s(imageView2, i6, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 18:
                ((m) this.b).v0(view, (String) this.c);
                return;
            case 19:
                xb8 xb8Var = (xb8) this.b;
                ((web) xb8Var.u1).h(new gq8(xb8Var.n0.f, 14, false));
                ((sy0) this.c).dismiss();
                return;
            case 20:
                xb8 xb8Var2 = (xb8) this.b;
                q9b q9bVar = (q9b) this.c;
                efb efbVar = xb8Var2.n0;
                if (q9bVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i23 = (q9bVar.b.longValue() > 0L ? 1 : (q9bVar.b.longValue() == 0L ? 0 : -1));
                    Long l = q9bVar.b;
                    if (i23 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (q9bVar.e && (num = q9bVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        efbVar.L(new wu1(bundle4));
                        return;
                    }
                    efbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                c41 Q = new j41(xb8Var2.G0, xb8Var2.f0).Q(2131624012, 36, rf6.M0(2131744078, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 21:
                xb8 xb8Var3 = ((sb8) this.b).x;
                l04 alert = ((tab) this.c).getAlert();
                if (alert != null && (tb8Var = xb8Var3.u1) != null) {
                    ((web) tb8Var).h(alert);
                    xb8Var3.X0.a();
                    return;
                }
                return;
            case 22:
                vc8 vc8Var = (vc8) this.b;
                wue wueVar = (wue) this.c;
                ArrayList arrayList = vc8Var.E1;
                ArrayList arrayList2 = vc8Var.F1;
                e eVar4 = vc8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = vc8Var.G1;
                if (vc8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(vc8Var.getContext());
                    alertDialog$Builder7.a.V = rf6.M0(2131754437, null);
                    alertDialog$Builder7.g(rf6.M0(2131752532, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{rf6.M0(2131751640, null), rf6.M0(2131754368, null)}, new dl0(vc8Var, (byte) 2));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", uv2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        om omVar = (om) arrayList2.get(size);
                        boolean z5 = omVar.d;
                        ?? r15 = omVar.a;
                        if (z5) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = omVar.c(z2);
                            }
                            for (int i24 = z2; i24 < r15.size(); i24++) {
                                sb.insert(lastIndexOf2, ((String) r15.get(i24)) + "\n");
                            }
                        }
                        size--;
                        z2 = false;
                    }
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        om omVar2 = (om) arrayList.get(size2);
                        boolean z6 = omVar2.d;
                        ArrayList arrayList3 = omVar2.a;
                        if (z6) {
                            for (int size3 = arrayList3.size() - 1; size3 >= 0; size3 += -1) {
                                sb.insert(lastIndexOf2, ((String) arrayList3.get(size3)) + "\n");
                            }
                        }
                    }
                    tL_userContact_old2.restriction_reason.clear();
                    ?? tLObject = new TLObject();
                    tLObject.text = sb.toString();
                    tLObject.reason = "";
                    tLObject.platform = "";
                    tL_userContact_old2.restriction_reason.add(tLObject);
                }
                boolean z7 = eVar4 instanceof wu1;
                if (z7) {
                    wu1 wu1Var = (wu1) eVar4;
                    if (wu1Var.f8()) {
                        sk.I(vc8Var.getContext(), wu1Var.a(), new qc8(vc8Var), wueVar);
                        return;
                    }
                }
                if (z7) {
                    j = ((wu1) eVar4).a();
                } else {
                    j = 0;
                }
                sk.X(vc8Var.a, j, 1, new i87(vc8Var, (byte) 15));
                return;
            case 23:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                wx5 wx5Var2 = (wx5) this.b;
                Drawable[] drawableArr = PhotoViewer.m9;
                if (photoViewer.V4 != null) {
                    wx5Var2.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof wu1) {
                        ((wu1) eVar5).ja(photoViewer.V4, false, true);
                    }
                    j4h.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, gg7.w1(photoViewer.X).r4.S2.f, false, false);
                    return;
                }
                return;
            case 24:
                PhotoViewer photoViewer2 = (PhotoViewer) this.b;
                Activity activity = (Activity) this.c;
                Drawable[] drawableArr2 = PhotoViewer.m9;
                if (!photoViewer2.K0() && !photoViewer2.r) {
                    int i25 = photoViewer2.R4;
                    if (i25 >= 0 && i25 < photoViewer2.j7.size()) {
                        Object obj2 = photoViewer2.j7.get(photoViewer2.R4);
                        if (obj2 instanceof ds6) {
                            ds6 ds6Var = (ds6) obj2;
                            if (!ds6Var.b || ds6Var.d()) {
                                ds6Var.z = Boolean.valueOf(!ds6Var.c());
                                photoViewer2.n1.setPhotoState(ds6Var.c());
                                boolean c2 = ds6Var.c();
                                wj5 wj5Var = photoViewer2.o1;
                                if (wj5Var != null) {
                                    wj5Var.f(true);
                                    photoViewer2.o1 = null;
                                }
                                if (photoViewer2.I != null) {
                                    photoViewer2.o1 = new wj5(photoViewer2.I, 3);
                                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder("x ");
                                    if (c2) {
                                        i7 = 2131746792;
                                    } else {
                                        i7 = 2131746791;
                                    }
                                    SpannableStringBuilder append = spannableStringBuilder2.append((CharSequence) rf6.M0(i7, null));
                                    if (c2) {
                                        i8 = 2131231880;
                                    } else {
                                        i8 = 2131231882;
                                    }
                                    append.setSpan(new fn2(i8, 0), 0, 1, 33);
                                    photoViewer2.o1.v(append);
                                    photoViewer2.i0.addView(photoViewer2.o1, g2i.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                                    photoViewer2.o1.setTranslationY(photoViewer2.T0.getTranslationY());
                                    photoViewer2.o1.q(0.0f, (photoViewer2.n1.getWidth() / 2.0f) + photoViewer2.n1.getX() + photoViewer2.L0.getX());
                                    wj5 wj5Var2 = photoViewer2.o1;
                                    wj5Var2.u0 = new pi(wj5Var2, (byte) 6);
                                    wj5Var2.d = 3500L;
                                    wj5Var2.y();
                                }
                                oia.d1 = ds6Var.c();
                                a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", oia.d1).apply();
                                return;
                            }
                        }
                    }
                    if (photoViewer2.n1.getTag() == null) {
                        if (photoViewer2.y8) {
                            k4f k4fVar = photoViewer2.q1;
                            k4f k4fVar2 = k4fVar;
                            if (k4fVar == null) {
                                ?? r7 = photoViewer2.i0;
                                ?? textView2 = new TextView(activity);
                                textView2.d = new ocb(textView2, (byte) 25);
                                textView2.setBackgroundDrawable(ave.Z(pm.M(3.0f), -871296751));
                                textView2.setTextColor(-1);
                                textView2.setTextSize(1, 14.0f);
                                textView2.setPadding(pm.M(8.0f), pm.M(7.0f), pm.M(8.0f), pm.M(7.0f));
                                textView2.setGravity(16);
                                r7.addView(textView2, g2i.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                                textView2.setVisibility(8);
                                photoViewer2.q1 = textView2;
                                k4fVar2 = textView2;
                            }
                            k4fVar2.setText(rf6.M0(2131742995, "VideoQualityIsTooLow"));
                            k4f k4fVar3 = photoViewer2.q1;
                            vlf vlfVar = photoViewer2.n1;
                            ocb ocbVar = k4fVar3.d;
                            if (vlfVar != null) {
                                k4fVar3.a = vlfVar;
                                k4fVar3.a();
                                k4fVar3.c = true;
                                pm.r(ocbVar);
                                pm.i3(ocbVar, 2000L);
                                ViewPropertyAnimator viewPropertyAnimator = k4fVar3.b;
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setListener(null);
                                    k4fVar3.b.cancel();
                                    k4fVar3.b = null;
                                }
                                if (k4fVar3.getVisibility() != 0) {
                                    k4fVar3.setAlpha(0.0f);
                                    k4fVar3.setVisibility(0);
                                    ViewPropertyAnimator listener = k4fVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                                    k4fVar3.b = listener;
                                    listener.start();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    photoViewer2.i2(true);
                    photoViewer2.y1(1);
                    return;
                }
                return;
            case 25:
                i72.u0((wu1) this.c, 41026, new i87((hm8) this.b, (byte) 16), null);
                return;
            case 26:
                ((wx5) this.b).N((wx5) this.c);
                return;
            case 27:
                a(view);
                return;
            case 28:
                ct8 ct8Var = (ct8) this.b;
                a79 a79Var = (a79) this.c;
                boolean z8 = ct8Var.w;
                ct8Var.w = !z8;
                if (!z8) {
                    a79Var.I(36);
                    a79Var.L(69);
                } else {
                    a79Var.I(69);
                    a79Var.L(99);
                }
                a79Var.start();
                return;
            default:
                RectF rectF = ProfileActivity.o7;
                c41.e();
                j4h.u(((ProfileActivity) this.b).getParentActivity(), ((gjd) this.c).url);
                return;
        }
    }

    public kx5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
