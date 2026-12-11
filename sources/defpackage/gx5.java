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
public final class gx5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public gx5(Object obj, Object obj2, byte b) {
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
                if (obj instanceof vt6) {
                    vt6 vt6Var = (vt6) obj;
                    if (!vt6Var.b || vt6Var.d()) {
                        vt6Var.z = Boolean.valueOf(!vt6Var.c());
                        photoViewer.k1.setPhotoState(vt6Var.c());
                        boolean c = vt6Var.c();
                        xl5 xl5Var = photoViewer.l1;
                        if (xl5Var != null) {
                            xl5Var.f(true);
                            photoViewer.l1 = null;
                        }
                        if (photoViewer.F != null) {
                            photoViewer.l1 = new xl5(photoViewer.F, 3);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            if (c) {
                                i = 2131746919;
                            } else {
                                i = 2131746918;
                            }
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) jh6.M0(i, null));
                            if (c) {
                                i2 = 2131231875;
                            } else {
                                i2 = 2131231877;
                            }
                            append.setSpan(new wo2(i2, 0), 0, 1, 33);
                            photoViewer.l1.u(append);
                            photoViewer.f0.addView(photoViewer.l1, b1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                            photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                            photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                            xl5 xl5Var2 = photoViewer.l1;
                            xl5Var2.r0 = new nh(xl5Var2, (byte) 6);
                            xl5Var2.d = 3500L;
                            xl5Var2.w();
                        }
                        uma.c1 = vt6Var.c();
                        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", uma.c1).apply();
                        return;
                    }
                }
            }
            if (photoViewer.k1.getTag() == null) {
                if (photoViewer.r8) {
                    t5c t5cVar = photoViewer.n1;
                    t5c t5cVar2 = t5cVar;
                    if (t5cVar == null) {
                        qk8 qk8Var = photoViewer.f0;
                        ?? textView = new TextView(activity);
                        textView.d = new hub(textView, (byte) 11);
                        textView.setBackgroundDrawable(jwb.b0(am.M(3.0f), -871296751));
                        textView.setTextColor(-1);
                        textView.setTextSize(1, 14.0f);
                        textView.setPadding(am.M(8.0f), am.M(7.0f), am.M(8.0f), am.M(7.0f));
                        textView.setGravity(16);
                        qk8Var.addView((View) textView, b1f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                        textView.setVisibility(8);
                        photoViewer.n1 = textView;
                        t5cVar2 = textView;
                    }
                    t5cVar2.setText(jh6.M0(2131743157, "VideoQualityIsTooLow"));
                    t5c t5cVar3 = photoViewer.n1;
                    qmc qmcVar = photoViewer.k1;
                    hub hubVar = t5cVar3.d;
                    if (qmcVar != null) {
                        t5cVar3.a = qmcVar;
                        t5cVar3.a();
                        t5cVar3.c = true;
                        am.r(hubVar);
                        am.g3(hubVar, 2000L);
                        ViewPropertyAnimator viewPropertyAnimator = t5cVar3.b;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.setListener(null);
                            t5cVar3.b.cancel();
                            t5cVar3.b = null;
                        }
                        if (t5cVar3.getVisibility() != 0) {
                            t5cVar3.setAlpha(0.0f);
                            t5cVar3.setVisibility(0);
                            ViewPropertyAnimator listener = t5cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                            t5cVar3.b = listener;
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
        iwb P0;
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
        vd8 vd8Var;
        StringBuilder sb;
        long j;
        long j2;
        int i9;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                kx5 kx5Var = (kx5) this.b;
                ca9 ca9Var = (ca9) this.c;
                if (!am3.F4) {
                    am3.F4 = true;
                    boolean o = jwb.I.o();
                    boolean z4 = !o;
                    if (!o) {
                        P0 = jwb.P0("Night");
                    } else {
                        P0 = jwb.P0("Blue");
                    }
                    jwb.o = 0;
                    jwb.w1();
                    jwb.A();
                    z99 z99Var = kx5Var.w;
                    if (!o) {
                        i = z99Var.e[0] - 1;
                    } else {
                        i = 0;
                    }
                    z99Var.L(i);
                    ca9Var.d();
                    ca9Var.getLocationInWindow(r1);
                    int[] iArr = {(ca9Var.getMeasuredWidth() / 2) + iArr[0], (ca9Var.getMeasuredHeight() / 2) + iArr[1]};
                    ru7.e().k(276, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z4), ca9Var);
                    if (!o) {
                        i2 = 2131754746;
                    } else {
                        i2 = 2131754745;
                    }
                    ca9Var.setContentDescription(jh6.M0(i2, null));
                    return;
                }
                return;
            case 1:
                uz5 uz5Var = (uz5) this.b;
                ((ej3) this.c).run();
                if (uz5Var.Q) {
                    uz5Var.v();
                    return;
                }
                return;
            case 2:
                ((uz5) this.b).v();
                ((jv6) this.c).run();
                return;
            case 3:
                p16 p16Var = (p16) this.b;
                n16 n16Var = (n16) this.c;
                TLRPC.InputPeer j1 = li7.s1(p16Var.a).j1(ca7.C1(p16Var.s1));
                if (p16Var.r1 == 2) {
                    if (p16Var.s1 != p16Var.t1) {
                        if (p16Var.o1.size() <= 1) {
                            z3 = false;
                        }
                        n16Var.a(j1, z3, false, false);
                    }
                } else {
                    p16Var.u1 = j1;
                }
                p16Var.dismiss();
                return;
            case 4:
                c36 c36Var = (c36) this.b;
                e eVar = (e) this.c;
                c36Var.R.dismiss();
                if (c36Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i10 = c36Var.d0;
                    if (i10 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i10 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    am3 am3Var = new am3(bundle);
                    am3Var.E2 = new e64(c36Var, am3Var, (byte) 9);
                    eVar.presentFragment(am3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", c36Var.d0);
                m71 m71Var = new m71(bundle2);
                m71Var.d = c36Var.g0;
                m71Var.a0();
                eVar.presentFragment(m71Var);
                return;
            case 5:
                r46[] r46VarArr = (r46[]) this.c;
                String str = LaunchActivity.D1;
                Integer num2 = (Integer) view.getTag();
                ((gh6[]) this.b)[0] = ((r46) view).getCurrentLocale();
                for (int i11 = 0; i11 < 2; i11++) {
                    r46 r46Var = r46VarArr[i11];
                    if (i11 == num2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    r46Var.a.a(z, true);
                }
                return;
            case 6:
                da6 da6Var = (da6) this.b;
                Context context = (Context) this.c;
                e eVar2 = da6Var.B2;
                int i12 = da6Var.Y1;
                if (i12 != 11 && i12 != 34) {
                    if (i12 != 19 && i12 != 32 && !da6Var.e1()) {
                        if (i12 != 18 && i12 != 20 && i12 != 24 && i12 != 25 && i12 != 26 && i12 != 29 && i12 != 22 && i12 != 23 && i12 != 21 && i12 != 27 && i12 != 28 && i12 != 30 && i12 != 35) {
                            if (!djc.h(da6Var.a).p() && !li7.s1(da6Var.a).N3() && !da6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, da6.g1(i12)));
                                    da6Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            da6Var.dismiss();
                            return;
                        }
                        am.g(da6Var.W0());
                        da6Var.dismiss();
                        return;
                    }
                    fi1 fi1Var = da6Var.T1;
                    if (fi1Var.b) {
                        if (djc.h(da6Var.a).p() && xo0.k()) {
                            ho0.i(da6Var.R1, da6Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, da6Var.H0, context);
                        alertDialog$Builder.a.S = jh6.M0(2131746692, null);
                        if (da6Var.d1()) {
                            i3 = 2131746690;
                        } else {
                            i3 = 2131746691;
                        }
                        alertDialog$Builder.a.U = am.V2(jh6.M0(i3, null));
                        alertDialog$Builder.j(jh6.M0(2131752111, null), new o96(da6Var, (byte) 0));
                        alertDialog$Builder.g(jh6.M0(2131752564, null), new pb5((byte) 20));
                        alertDialog$Builder.o();
                        return;
                    } else if (fi1Var.a) {
                        if (fi1Var.c == 0) {
                            if (fi1Var.e && xo0.k()) {
                                da6Var.W1 = true;
                                da6Var.o2.e0 = false;
                                e eVar3 = da6Var.n1;
                                fi1 fi1Var2 = da6Var.T1;
                                fd9 fd9Var = new fd9(eVar3, fi1Var2.h, fi1Var2.k);
                                fd9Var.show();
                                fd9Var.G0 = new o1(da6Var, (byte) 25);
                                return;
                            }
                            da6Var.U0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(da6Var.getContext());
                        lf0 lf0Var = new lf0(da6Var.getContext());
                        lf0Var.setRoundRadius(am.M(30.0f));
                        frameLayout.addView(lf0Var, b1f.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(jwb.x0(null, jwb.h5, false));
                        frameLayout.addView(new s96(da6Var.getContext(), paint, da6Var.getContext().getDrawable(2131231132)), b1f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(da6Var.getContext());
                        imageView.setImageResource(2131232066);
                        hxb.s(imageView, jwb.m6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, b1f.e(24, 24, 17));
                        lf0 lf0Var2 = new lf0(da6Var.getContext());
                        lf0Var2.setRoundRadius(am.M(30.0f));
                        frameLayout.addView(lf0Var2, b1f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(da6Var.getContext());
                        frameLayout2.addView(frameLayout, b1f.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        hxb.X(textView, jwb.j5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, b1f.t(-1, -2, 0, 24, 80, 24, 0));
                        zc0 zc0Var = new zc0((ewb) null);
                        TLRPC.Chat M0 = li7.s1(da6Var.a).M0(Long.valueOf(-da6Var.T1.c));
                        zc0Var.p(M0);
                        lf0Var.g(M0, zc0Var);
                        zc0 zc0Var2 = new zc0((ewb) null);
                        TLRPC.Chat M02 = li7.s1(da6Var.a).M0(Long.valueOf(-da6Var.R1));
                        zc0Var2.p(M02);
                        lf0Var2.g(M02, zc0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        gp9.r("ReplaceBoostChannelDescription", null, 2131745926, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(jh6.M0(2131745928, null), new o96(da6Var, (byte) 1));
                        alertDialog$Builder2.g(jh6.M0(2131752564, null), new pb5((byte) 21));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i13 = fi1Var.f;
                        if (i13 != 0) {
                            ho0.g(i13);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                ck.x((Context) this.c, jh6.M0(2131750836, null), jh6.M0(2131745160, null), -1L, new eb6((ob6) this.b, (byte) 0));
                return;
            case 8:
                int i14 = 8;
                ob6 ob6Var = (ob6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (ob6Var.e == null) {
                    lb6 lb6Var = ob6Var.f;
                    if (lb6Var.e.h) {
                        int i15 = -ob6Var.N;
                        ob6Var.N = i15;
                        am.D3(i15, lb6Var, null);
                        return;
                    }
                    ftb ftbVar = (ftb) view;
                    Switch r4 = ftbVar.e;
                    ftbVar.setChecked(!r4.h);
                    mb6 mb6Var = ob6Var.r;
                    if (r4.h) {
                        i14 = 0;
                    }
                    mb6Var.setVisibility(i14);
                    am.r(runnableArr[0]);
                    boolean z5 = r4.h;
                    lb6 lb6Var2 = ob6Var.f;
                    if (z5) {
                        lb6Var2.setChecked(false);
                        ob6Var.f.setCheckBoxIcon(2131232539);
                        ob6Var.h.setText(jh6.M0(2131754186, null));
                        hb6 hb6Var = new hb6(ob6Var, (byte) 1);
                        runnableArr[0] = hb6Var;
                        am.g3(hb6Var, 60L);
                        return;
                    }
                    lb6Var2.setCheckBoxIcon(0);
                    ob6Var.h.setText(jh6.M0(2131754187, null));
                    hb6 hb6Var2 = new hb6(ob6Var, (byte) 2);
                    runnableArr[0] = hb6Var2;
                    am.f3(hb6Var2);
                    return;
                }
                return;
            case 9:
                pi6 pi6Var = (pi6) this.b;
                pi6Var.C0((ki6) this.c);
                ji6 ji6Var = pi6Var.P0;
                if (ji6Var != null) {
                    ji6Var.dismiss();
                    return;
                }
                return;
            case 10:
                zk6 zk6Var = (zk6) this.b;
                Context context2 = (Context) this.c;
                String string = zk6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i16 = lastIndexOf + 1;
                    obj.c = i16;
                    spannableStringBuilder.setSpan(new cvb(obj, 0), indexOf, i16, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = jh6.M0(2131748455, null);
                SpannableStringBuilder V2 = am.V2(jh6.M0(2131748459, null));
                int i17 = zk6Var.H;
                int i18 = i17 / 86400;
                int i19 = i17 % 86400;
                int i20 = i19 / 3600;
                int i21 = (i19 % 3600) / 60;
                if (i18 == 0 && i20 == 0) {
                    i21 = Math.max(1, i21);
                }
                if (i18 != 0 && i20 != 0) {
                    c = 0;
                    a0 = jh6.a0(null, null, 2131748462, jh6.G(i18, "Days", new Object[0]), jh6.G(i20, "Hours", new Object[0]));
                } else {
                    c = 0;
                    if (i20 != 0 && i21 != 0) {
                        a0 = jh6.a0(null, null, 2131748462, jh6.G(i20, "Hours", new Object[0]), jh6.G(i21, "Minutes", new Object[0]));
                    } else if (i18 != 0) {
                        a0 = jh6.a0(null, null, 2131748461, jh6.G(i18, "Days", new Object[0]));
                    } else if (i20 != 0) {
                        a0 = jh6.a0(null, null, 2131748461, jh6.G(i18, "Hours", new Object[0]));
                    } else {
                        a0 = jh6.a0(null, null, 2131748461, jh6.G(i21, "Minutes", new Object[0]));
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = am.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(jh6.M0(2131748463, null), new c35(zk6Var, (byte) 27));
                alertDialog$Builder3.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                return;
            case 11:
                hl6 hl6Var = (hl6) this.b;
                Context context3 = (Context) this.c;
                nn6 nn6Var = hl6Var.E;
                if (nn6Var.W.getTag() == null) {
                    if (hl6Var.n.has_recovery) {
                        nn6Var.C1(0, true);
                        ConnectionsManager.getInstance(nn6.z0(nn6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new fl6(hl6Var, (byte) 1), 10);
                        return;
                    }
                    am.w1(hl6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = jh6.M0(2131745726, null);
                    alertDialog$Builder4.a.U = jh6.M0(2131745728, null);
                    alertDialog$Builder4.j(jh6.M0(2131752000, null), null);
                    alertDialog$Builder4.g(jh6.M0(2131745772, null), new c35(hl6Var, (byte) 28));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 12:
                qm6 qm6Var = (qm6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = qm6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = qm6Var.s0) != null) {
                    qm6Var.v0.r1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!qm6Var.g0) {
                    om6 om6Var = qm6Var.w;
                    if ((om6Var == null || om6Var.getVisibility() == 8) && !qm6Var.l0) {
                        if (qm6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = qm6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = qm6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                lf4.g(e, true);
                            }
                            qm6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = jh6.M0(2131745726, null);
                            alertDialog$Builder5.a.U = am.V2(jh6.a0(null, null, 2131751404, qm6Var.b));
                            alertDialog$Builder5.h(jh6.M0(2131751405, null), new e64(qm6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(jh6.M0(2131752000, null), null);
                            alertDialog$Builder5.g(jh6.M0(2131751407, null), new fm6(qm6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (qm6Var.v0.W.getTag() == null) {
                            qm6Var.v();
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
                mn6 mn6Var = (mn6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = mn6Var.R;
                if (toast != null) {
                    toast.cancel();
                    mn6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i22 = mn6Var.P;
                if (i22 > 0 && currentTimeMillis - mn6Var.Q > 1500) {
                    i4 = 0;
                    mn6Var.P = 0;
                    i5 = 0;
                } else {
                    i4 = 0;
                    i5 = i22;
                }
                int i23 = i5 + 1;
                mn6Var.P = i23;
                mn6Var.Q = currentTimeMillis;
                if (i23 >= 5) {
                    mn6Var.P = i4;
                    mn6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(mn6Var.getContext());
                    alertDialog$Builder6.a.S = jh6.M0(2131745136, null);
                    if (o21.a) {
                        i6 = 2131751598;
                    } else {
                        i6 = 2131751590;
                    }
                    alertDialog$Builder6.e(new String[]{jh6.M0(i6, null), jh6.M0(2131751572, null)}, new y30(mn6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i23 > 1) {
                    Toast makeText = Toast.makeText(context5, jh6.G(5 - i23, "DebugMenuLoginToast", new Object[0]), 0);
                    mn6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 14:
                ca7 ca7Var = (ca7) this.c;
                nc7 nc7Var = ((lc7) this.b).d;
                if (!nc7Var.e0(ca7Var)) {
                    nc7Var.getOrCreateStoryViewer().J(nc7Var.getParentActivity(), ca7Var.l, ueb.a(nc7Var.f));
                    return;
                }
                return;
            case 15:
                ((ms7) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 16:
                r01 r01Var = (r01) this.c;
                if (!((sz7) this.b).c2) {
                    r01Var.run();
                    return;
                }
                return;
            case 17:
                w08 w08Var = (w08) this.b;
                xkc xkcVar = (xkc) this.c;
                l61 l61Var = w08Var.m1;
                if (l61Var.e0 && !l61Var.R) {
                    am.w1(w08Var.j1);
                    xkcVar.a(Long.valueOf(w08Var.o1));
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
                    i8 = jwb.l6;
                } else {
                    i8 = jwb.H6;
                }
                hxb.s(imageView2, i8, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 19:
                ((p) this.b).p0(view, (String) this.c);
                return;
            case 20:
                zd8 zd8Var = (zd8) this.b;
                ((lkb) zd8Var.q1).h(new os8(zd8Var.j0.f, 14, false));
                ((vy0) this.c).dismiss();
                return;
            case 21:
                zd8 zd8Var2 = (zd8) this.b;
                kfb kfbVar = (kfb) this.c;
                ukb ukbVar = zd8Var2.j0;
                if (kfbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i24 = (kfbVar.b.longValue() > 0L ? 1 : (kfbVar.b.longValue() == 0L ? 0 : -1));
                    Long l = kfbVar.b;
                    if (i24 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (kfbVar.e && (num = kfbVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        ukbVar.L(new hw1(bundle4));
                        return;
                    }
                    ukbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                e41 Q = new m41(zd8Var2.C0, zd8Var2.b0).Q(2131624012, 36, jh6.M0(2131744237, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 22:
                zd8 zd8Var3 = ((ud8) this.b).x;
                w04 alert = ((cgb) this.c).getAlert();
                if (alert != null && (vd8Var = zd8Var3.q1) != null) {
                    ((lkb) vd8Var).h(alert);
                    zd8Var3.T0.a();
                    return;
                }
                return;
            case 23:
                cf8 cf8Var = (cf8) this.b;
                ewb ewbVar = (ewb) this.c;
                ArrayList arrayList = cf8Var.B1;
                ArrayList arrayList2 = cf8Var.C1;
                e eVar4 = cf8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = cf8Var.D1;
                if (cf8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(cf8Var.getContext());
                    alertDialog$Builder7.a.S = jh6.M0(2131754437, null);
                    alertDialog$Builder7.g(jh6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{jh6.M0(2131751676, null), jh6.M0(2131754368, null)}, new ye8(cf8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", px2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        zl zlVar = (zl) arrayList2.get(size);
                        boolean z6 = zlVar.d;
                        ?? r6 = zlVar.a;
                        if (z6) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = zlVar.c(z2);
                            }
                            for (int i25 = z2; i25 < r6.size(); i25++) {
                                sb.insert(lastIndexOf2, ((String) r6.get(i25)) + "\n");
                            }
                        }
                        size--;
                        z2 = false;
                    }
                    j = 0;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        zl zlVar2 = (zl) arrayList.get(size2);
                        boolean z7 = zlVar2.d;
                        ArrayList arrayList3 = zlVar2.a;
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
                boolean z8 = eVar4 instanceof hw1;
                if (z8) {
                    hw1 hw1Var = (hw1) eVar4;
                    if (hw1Var.X7()) {
                        ck.I(cf8Var.getContext(), hw1Var.a(), new se8(cf8Var), ewbVar);
                        return;
                    }
                }
                if (z8) {
                    j2 = ((hw1) eVar4).a();
                } else {
                    j2 = j;
                }
                ck.X(cf8Var.a, j2, 1, new vn7(cf8Var, (byte) 13));
                return;
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                uz5 uz5Var2 = (uz5) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    uz5Var2.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof hw1) {
                        ((hw1) eVar5).Z9(photoViewer.S4, false, true);
                    }
                    v11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, li7.s1(photoViewer.U).n4.K2.f, false, false);
                    return;
                }
                return;
            case 25:
                a(view);
                return;
            case 26:
                v82.u0((hw1) this.c, 41026, new vn7((oo8) this.b, (byte) 14), null);
                return;
            case 27:
                ((uz5) this.b).N((uz5) this.c);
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
                ce ceVar = new ce(3, null, privacySettingsActivity.getParentActivity());
                ceVar.j0 = false;
                ceVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i9;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new fv8(privacySettingsActivity, ceVar, setaccountttl, (byte) 1));
                return;
            default:
                sv8 sv8Var = (sv8) this.b;
                z99 z99Var2 = (z99) this.c;
                boolean z9 = sv8Var.w;
                sv8Var.w = !z9;
                if (!z9) {
                    z99Var2.I(36);
                    z99Var2.L(69);
                } else {
                    z99Var2.I(69);
                    z99Var2.L(99);
                }
                z99Var2.start();
                return;
        }
    }
}
