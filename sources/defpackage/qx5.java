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
import java.net.URLEncoder;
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
public final class qx5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public qx5(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        int i;
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Activity activity = (Activity) this.c;
        Drawable[] drawableArr = PhotoViewer.e9;
        if (!photoViewer.K0() && !photoViewer.r) {
            int i3 = photoViewer.O4;
            if (i3 >= 0 && i3 < photoViewer.g7.size()) {
                Object obj = photoViewer.g7.get(photoViewer.O4);
                if (obj instanceof lq6) {
                    lq6 lq6Var = (lq6) obj;
                    if (!lq6Var.b || lq6Var.d()) {
                        lq6Var.z = Boolean.valueOf(!lq6Var.c());
                        photoViewer.k1.setPhotoState(lq6Var.c());
                        boolean c = lq6Var.c();
                        ei5 ei5Var = photoViewer.l1;
                        if (ei5Var != null) {
                            ei5Var.f(true);
                            photoViewer.l1 = null;
                        }
                        if (photoViewer.F != null) {
                            photoViewer.l1 = new ei5(photoViewer.F, 3);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            if (c) {
                                i = 2131746956;
                            } else {
                                i = 2131746955;
                            }
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) nd6.M0(i, null));
                            if (c) {
                                i2 = 2131231872;
                            } else {
                                i2 = 2131231874;
                            }
                            append.setSpan(new do2(i2, 0), 0, 1, 33);
                            photoViewer.l1.u(append);
                            photoViewer.f0.addView(photoViewer.l1, dve.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                            photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                            photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                            ei5 ei5Var2 = photoViewer.l1;
                            ei5Var2.r0 = new uh(ei5Var2, (byte) 6);
                            ei5Var2.d = 3500L;
                            ei5Var2.w();
                        }
                        rha.d1 = lq6Var.c();
                        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", rha.d1).apply();
                        return;
                    }
                }
            }
            if (photoViewer.k1.getTag() == null) {
                if (photoViewer.q8) {
                    m0c m0cVar = photoViewer.n1;
                    m0c m0cVar2 = m0cVar;
                    if (m0cVar == null) {
                        kf8 kf8Var = photoViewer.f0;
                        ?? textView = new TextView(activity);
                        textView.d = new l0c(textView, (byte) 0);
                        textView.setBackgroundDrawable(brb.b0(hm.L(3.0f), -871296751));
                        textView.setTextColor(-1);
                        textView.setTextSize(1, 14.0f);
                        textView.setPadding(hm.L(8.0f), hm.L(7.0f), hm.L(8.0f), hm.L(7.0f));
                        textView.setGravity(16);
                        kf8Var.addView((View) textView, dve.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                        textView.setVisibility(8);
                        photoViewer.n1 = textView;
                        m0cVar2 = textView;
                    }
                    m0cVar2.setText(nd6.M0(2131743206, "VideoQualityIsTooLow"));
                    m0c m0cVar3 = photoViewer.n1;
                    khc khcVar = photoViewer.k1;
                    l0c l0cVar = m0cVar3.d;
                    if (khcVar != null) {
                        m0cVar3.a = khcVar;
                        m0cVar3.a();
                        m0cVar3.c = true;
                        hm.r(l0cVar);
                        hm.d3(l0cVar, 2000L);
                        ViewPropertyAnimator viewPropertyAnimator = m0cVar3.b;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.setListener(null);
                            m0cVar3.b.cancel();
                            m0cVar3.b = null;
                        }
                        if (m0cVar3.getVisibility() != 0) {
                            m0cVar3.setAlpha(0.0f);
                            m0cVar3.setVisibility(0);
                            ViewPropertyAnimator listener = m0cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                            m0cVar3.b = listener;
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

    private final void b(View view) {
        boolean z;
        qz8 qz8Var = (qz8) this.b;
        z44 z44Var = (z44) this.c;
        if (qz8Var.K.getTag() == null) {
            int max = (int) Math.max(1.0f, qz8Var.getValue());
            te6 te6Var = (te6) z44Var.b;
            TLRPC.User user = (TLRPC.User) z44Var.c;
            if (te6Var.getLocationController().h(te6Var.m0) == null) {
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(te6Var.getParentActivity());
                String M0 = nd6.M0(2131745149, null);
                ie ieVar = alertDialog$Builder.a;
                ieVar.S = M0;
                ieVar.U = nd6.M0(2131745150, null);
                alertDialog$Builder.j(nd6.M0(2131745151, null), new cg(te6Var, user, max, (byte) 8));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                te6Var.showDialog(ieVar);
                z = false;
            } else {
                te6Var.O.M = true;
                te6Var.c.setImageResource(2131232217);
                te6Var.r0().k(0L, 24, Integer.valueOf(max), user, null, null);
                te6Var.getLocationController().o(max, te6Var.m0, true);
                z = true;
            }
            if (z) {
                qz8Var.a();
            }
        }
    }

    @Override
    public final void onClick(View view) {
        boolean z;
        boolean z2;
        int i;
        int i2;
        char c;
        char c2;
        String a0;
        int i3;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Integer num;
        s88 s88Var;
        StringBuilder sb;
        int i9;
        long j;
        int i10;
        String str;
        String str2 = "";
        TLRPC.TL_chatBannedRights tL_chatBannedRights = null;
        boolean z3 = false;
        int i11 = 1;
        switch (this.a) {
            case 0:
                xx5 xx5Var = (xx5) this.b;
                vx5 vx5Var = (vx5) this.c;
                TLRPC.InputPeer k1 = ye7.t1(xx5Var.a).k1(s67.B1(xx5Var.w1));
                if (xx5Var.v1 == 2) {
                    if (xx5Var.w1 != xx5Var.x1) {
                        if (xx5Var.s1.size() > 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        vx5Var.a(k1, z, false, false);
                    }
                } else {
                    xx5Var.y1 = k1;
                }
                xx5Var.dismiss();
                return;
            case 1:
                kz5 kz5Var = (kz5) this.b;
                e eVar = (e) this.c;
                kz5Var.R.dismiss();
                if (kz5Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i12 = kz5Var.d0;
                    if (i12 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i12 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    bl3 bl3Var = new bl3(bundle);
                    bl3Var.E2 = new z44(kz5Var, bl3Var, (byte) 9);
                    eVar.presentFragment(bl3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", kz5Var.d0);
                d71 d71Var = new d71(bundle2);
                d71Var.d = kz5Var.g0;
                d71Var.Z();
                eVar.presentFragment(d71Var);
                return;
            case 2:
                z06[] z06VarArr = (z06[]) this.c;
                String str3 = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ((ld6[]) this.b)[0] = ((z06) view).getCurrentLocale();
                for (int i13 = 0; i13 < 2; i13++) {
                    z06 z06Var = z06VarArr[i13];
                    if (i13 == num2.intValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z06Var.a.a(z2, true);
                }
                return;
            case 3:
                j66 j66Var = (j66) this.b;
                Context context = (Context) this.c;
                e eVar2 = j66Var.F2;
                int i14 = j66Var.c2;
                if (i14 != 11 && i14 != 34) {
                    if (i14 != 19 && i14 != 32 && !j66Var.k1()) {
                        if (i14 != 18 && i14 != 20 && i14 != 24 && i14 != 25 && i14 != 26 && i14 != 29 && i14 != 22 && i14 != 23 && i14 != 21 && i14 != 27 && i14 != 28 && i14 != 30 && i14 != 35) {
                            if (!aec.h(j66Var.a).p() && !ye7.t1(j66Var.a).N3() && !j66Var.I2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, j66.m1(i14)));
                                    j66Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            j66Var.dismiss();
                            return;
                        }
                        hm.g(j66Var.c1());
                        j66Var.dismiss();
                        return;
                    }
                    wh1 wh1Var = j66Var.X1;
                    if (wh1Var.b) {
                        if (aec.h(j66Var.a).p() && oo0.k()) {
                            yn0.i(j66Var.V1, j66Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j66Var.J0, context);
                        alertDialog$Builder.a.S = nd6.M0(2131746729, null);
                        if (j66Var.j1()) {
                            i = 2131746727;
                        } else {
                            i = 2131746728;
                        }
                        alertDialog$Builder.a.U = hm.S2(nd6.M0(i, null));
                        alertDialog$Builder.j(nd6.M0(2131752085, null), new u56(j66Var, (byte) 0));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), new no5((byte) 15));
                        alertDialog$Builder.o();
                        return;
                    } else if (wh1Var.a) {
                        if (wh1Var.c == 0) {
                            if (wh1Var.e && oo0.k()) {
                                j66Var.a2 = true;
                                j66Var.s2.e0 = false;
                                e eVar3 = j66Var.r1;
                                wh1 wh1Var2 = j66Var.X1;
                                y79 y79Var = new y79(eVar3, wh1Var2.h, wh1Var2.k);
                                y79Var.show();
                                y79Var.I0 = new o1(j66Var, (byte) 24);
                                return;
                            }
                            j66Var.a1();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(j66Var.getContext());
                        df0 df0Var = new df0(j66Var.getContext());
                        df0Var.setRoundRadius(hm.L(30.0f));
                        frameLayout.addView(df0Var, dve.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(brb.w0(null, brb.h5, false));
                        frameLayout.addView(new b91(j66Var.getContext(), paint, j66Var.getContext().getDrawable(2131231130)), dve.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(j66Var.getContext());
                        imageView.setImageResource(2131232062);
                        asb.s(imageView, brb.m6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, dve.e(24, 24, 17));
                        df0 df0Var2 = new df0(j66Var.getContext());
                        df0Var2.setRoundRadius(hm.L(30.0f));
                        frameLayout.addView(df0Var2, dve.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(j66Var.getContext());
                        frameLayout2.addView(frameLayout, dve.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        asb.X(textView, brb.j5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, dve.t(-1, -2, 0, 24, 80, 24, 0));
                        rc0 rc0Var = new rc0((wqb) null);
                        TLRPC.Chat N0 = ye7.t1(j66Var.a).N0(Long.valueOf(-j66Var.X1.c));
                        rc0Var.p(N0);
                        df0Var.g(N0, rc0Var);
                        rc0 rc0Var2 = new rc0((wqb) null);
                        TLRPC.Chat N02 = ye7.t1(j66Var.a).N0(Long.valueOf(-j66Var.V1));
                        rc0Var2.p(N02);
                        df0Var2.g(N02, rc0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        mk9.r("ReplaceBoostChannelDescription", null, 2131745965, new Object[]{N0.title, N02.title}, textView);
                        alertDialog$Builder2.j(nd6.M0(2131745967, null), new u56(j66Var, (byte) 1));
                        alertDialog$Builder2.g(nd6.M0(2131752538, null), new no5((byte) 16));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i15 = wh1Var.f;
                        if (i15 != 0) {
                            yn0.g(i15);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 4:
                jk.x((Context) this.c, nd6.M0(2131750810, null), nd6.M0(2131745206, null), -1L, new j76((t76) this.b, (byte) 0));
                return;
            case 5:
                t76 t76Var = (t76) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (t76Var.e == null) {
                    q76 q76Var = t76Var.f;
                    if (q76Var.e.h) {
                        int i16 = -t76Var.N;
                        t76Var.N = i16;
                        hm.A3(i16, q76Var, null);
                        return;
                    }
                    xnb xnbVar = (xnb) view;
                    Switch r4 = xnbVar.e;
                    xnbVar.setChecked(!r4.h);
                    r76 r76Var = t76Var.r;
                    if (r4.h) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                    r76Var.setVisibility(i2);
                    hm.r(runnableArr[0]);
                    boolean z4 = r4.h;
                    q76 q76Var2 = t76Var.f;
                    if (z4) {
                        q76Var2.setChecked(false);
                        t76Var.f.setCheckBoxIcon(2131232530);
                        t76Var.h.setText(nd6.M0(2131754162, null));
                        m76 m76Var = new m76(t76Var, (byte) 1);
                        runnableArr[0] = m76Var;
                        hm.d3(m76Var, 60L);
                        return;
                    }
                    q76Var2.setCheckBoxIcon(0);
                    t76Var.h.setText(nd6.M0(2131754163, null));
                    m76 m76Var2 = new m76(t76Var, (byte) 2);
                    runnableArr[0] = m76Var2;
                    hm.c3(m76Var2);
                    return;
                }
                return;
            case 6:
                te6 te6Var = (te6) this.b;
                te6Var.B0((oe6) this.c);
                ne6 ne6Var = te6Var.P0;
                if (ne6Var != null) {
                    ne6Var.dismiss();
                    return;
                }
                return;
            case 7:
                dh6 dh6Var = (dh6) this.b;
                Context context2 = (Context) this.c;
                String string = dh6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i17 = lastIndexOf + 1;
                    obj.c = i17;
                    spannableStringBuilder.setSpan(new tpb(obj, 0), indexOf, i17, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = nd6.M0(2131748450, null);
                SpannableStringBuilder S2 = hm.S2(nd6.M0(2131748454, null));
                int i18 = dh6Var.H;
                int i19 = i18 / 86400;
                int i20 = i18 % 86400;
                int i21 = i20 / 3600;
                int i22 = (i20 % 3600) / 60;
                if (i19 == 0 && i21 == 0) {
                    i22 = Math.max(1, i22);
                }
                if (i19 != 0 && i21 != 0) {
                    c = 0;
                    a0 = nd6.a0(null, null, 2131748457, nd6.G(i19, "Days", new Object[0]), nd6.G(i21, "Hours", new Object[0]));
                    c2 = 1;
                } else {
                    c = 0;
                    if (i21 != 0 && i22 != 0) {
                        c2 = 1;
                        a0 = nd6.a0(null, null, 2131748457, nd6.G(i21, "Hours", new Object[0]), nd6.G(i22, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        if (i19 != 0) {
                            a0 = nd6.a0(null, null, 2131748456, nd6.G(i19, "Days", new Object[0]));
                        } else if (i21 != 0) {
                            a0 = nd6.a0(null, null, 2131748456, nd6.G(i19, "Hours", new Object[0]));
                        } else {
                            a0 = nd6.a0(null, null, 2131748456, nd6.G(i22, "Minutes", new Object[0]));
                        }
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.U = hm.m0(S2, charSequenceArr);
                alertDialog$Builder3.j(nd6.M0(2131748458, null), new ux4(dh6Var, (byte) 29));
                alertDialog$Builder3.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder3.o();
                return;
            case 8:
                mh6 mh6Var = (mh6) this.b;
                Context context3 = (Context) this.c;
                rj6 rj6Var = mh6Var.E;
                if (rj6Var.W.getTag() == null) {
                    if (mh6Var.n.has_recovery) {
                        rj6Var.B1(0, true);
                        ConnectionsManager.getInstance(rj6.y0(rj6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new jh6(mh6Var, (byte) 1), 10);
                        return;
                    }
                    hm.t1(mh6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = nd6.M0(2131745766, null);
                    alertDialog$Builder4.a.U = nd6.M0(2131745768, null);
                    alertDialog$Builder4.j(nd6.M0(2131751974, null), null);
                    alertDialog$Builder4.g(nd6.M0(2131745812, null), new lh6(mh6Var, (byte) 0));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 9:
                vi6 vi6Var = (vi6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = vi6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = vi6Var.s0) != null) {
                    vi6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!vi6Var.g0) {
                    si6 si6Var = vi6Var.w;
                    if ((si6Var == null || si6Var.getVisibility() == 8) && !vi6Var.l0) {
                        if (vi6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = vi6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = vi6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                                i3 = 1;
                            } catch (Exception e) {
                                i3 = 1;
                                fd4.g(e, true);
                            }
                            vi6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = nd6.M0(2131745766, null);
                            Object[] objArr = new Object[i3];
                            objArr[0] = vi6Var.b;
                            alertDialog$Builder5.a.U = hm.S2(nd6.a0(null, null, 2131751378, objArr));
                            alertDialog$Builder5.h(nd6.M0(2131751379, null), new z44(vi6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(nd6.M0(2131751974, null), null);
                            alertDialog$Builder5.g(nd6.M0(2131751381, null), new ji6(vi6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (vi6Var.v0.W.getTag() == null) {
                            vi6Var.v();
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
                qj6 qj6Var = (qj6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = qj6Var.R;
                if (toast != null) {
                    toast.cancel();
                    qj6Var.R = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i23 = qj6Var.P;
                if (i23 > 0 && currentTimeMillis - qj6Var.Q > 1500) {
                    i4 = 0;
                    qj6Var.P = 0;
                    i5 = 0;
                } else {
                    i4 = 0;
                    i5 = i23;
                }
                int i24 = i5 + 1;
                qj6Var.P = i24;
                qj6Var.Q = currentTimeMillis;
                if (i24 >= 5) {
                    qj6Var.P = i4;
                    qj6Var.Q = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(qj6Var.getContext());
                    alertDialog$Builder6.a.S = nd6.M0(2131745182, null);
                    if (f21.a) {
                        i6 = 2131751572;
                    } else {
                        i6 = 2131751564;
                    }
                    alertDialog$Builder6.e(new String[]{nd6.M0(i6, null), nd6.M0(2131751546, null)}, new r30(qj6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i24 > 1) {
                    Toast makeText = Toast.makeText(context5, nd6.G(5 - i24, "DebugMenuLoginToast", new Object[0]), 0);
                    qj6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 11:
                s67 s67Var = (s67) this.c;
                a97 a97Var = ((y87) this.b).d;
                if (!a97Var.d0(s67Var)) {
                    a97Var.getOrCreateStoryViewer().J(a97Var.getParentActivity(), s67Var.l, i9b.a(a97Var.f));
                    return;
                }
                return;
            case 12:
                i01 i01Var = (i01) this.c;
                if (!((ru7) this.b).g2) {
                    i01Var.run();
                    return;
                }
                return;
            case 13:
                uv7 uv7Var = (uv7) this.b;
                rfc rfcVar = (rfc) this.c;
                c61 c61Var = uv7Var.q1;
                if (c61Var.e0 && !c61Var.R) {
                    hm.t1(uv7Var.n1);
                    rfcVar.a(Long.valueOf(uv7Var.s1));
                    return;
                }
                return;
            case 14:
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
                    i8 = brb.l6;
                } else {
                    i8 = brb.H6;
                }
                asb.s(imageView2, i8, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 15:
                ((p) this.b).o0(view, (String) this.c);
                return;
            case 16:
                x88 x88Var = (x88) this.b;
                ((cfb) x88Var.G1).h(new jn8(x88Var.z0.f, 14, false));
                ((my0) this.c).dismiss();
                return;
            case 17:
                x88 x88Var2 = (x88) this.b;
                y9b y9bVar = (y9b) this.c;
                lfb lfbVar = x88Var2.z0;
                if (y9bVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i25 = (y9bVar.b.longValue() > 0L ? 1 : (y9bVar.b.longValue() == 0L ? 0 : -1));
                    Long l = y9bVar.b;
                    if (i25 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (y9bVar.e && (num = y9bVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        lfbVar.L(new zv1(bundle4));
                        return;
                    }
                    lfbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                v31 Q = new d41(x88Var2.S0, x88Var2.r0).Q(2131624012, 36, nd6.M0(2131744286, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 18:
                x88 x88Var3 = ((r88) this.b).x;
                qz3 alert = ((rab) this.c).getAlert();
                if (alert != null && (s88Var = x88Var3.G1) != null) {
                    ((cfb) s88Var).h(alert);
                    x88Var3.j1.a();
                    return;
                }
                return;
            case 19:
                aa8 aa8Var = (aa8) this.b;
                wqb wqbVar = (wqb) this.c;
                ArrayList arrayList = aa8Var.F1;
                ArrayList arrayList2 = aa8Var.G1;
                e eVar4 = aa8Var.s1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = aa8Var.H1;
                if (aa8Var.D1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(aa8Var.getContext());
                    alertDialog$Builder7.a.S = nd6.M0(2131754437, null);
                    alertDialog$Builder7.g(nd6.M0(2131752538, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{nd6.M0(2131751650, null), nd6.M0(2131754368, null)}, new w98(aa8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", rw2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        gm gmVar = (gm) arrayList2.get(size);
                        boolean z5 = gmVar.d;
                        int i26 = i11;
                        ?? r5 = gmVar.a;
                        if (z5) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = gmVar.c(z3);
                            }
                            for (int i27 = z3; i27 < r5.size(); i27++) {
                                sb.insert(lastIndexOf2, ((String) r5.get(i27)) + "\n");
                            }
                        }
                        size--;
                        i11 = i26;
                        z3 = false;
                    }
                    i9 = i11;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        gm gmVar2 = (gm) arrayList.get(size2);
                        boolean z6 = gmVar2.d;
                        ArrayList arrayList3 = gmVar2.a;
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
                    i9 = 1;
                }
                boolean z7 = eVar4 instanceof zv1;
                if (z7) {
                    zv1 zv1Var = (zv1) eVar4;
                    if (zv1Var.X7()) {
                        jk.J(aa8Var.getContext(), zv1Var.a(), new q98(aa8Var), wqbVar);
                        return;
                    }
                }
                if (z7) {
                    j = ((zv1) eVar4).a();
                } else {
                    j = 0;
                }
                jk.X(aa8Var.a, j, i9, new nk7(aa8Var, (byte) 14));
                return;
            case 20:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                bw5 bw5Var = (bw5) this.c;
                Drawable[] drawableArr = PhotoViewer.e9;
                if (photoViewer.S4 != null) {
                    bw5Var.u();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof zv1) {
                        ((zv1) eVar5).Z9(photoViewer.S4, false, true);
                    }
                    m11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, ye7.t1(photoViewer.U).m4.I2.f, false, false);
                    return;
                }
                return;
            case 21:
                a(view);
                return;
            case 22:
                d82.g0((zv1) this.c, 41026, new nk7((jj8) this.b, (byte) 15), null);
                return;
            case 23:
                ((bw5) this.b).L((bw5) this.c);
                return;
            case 24:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.M0.run();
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
                ie ieVar = new ie(3, null, privacySettingsActivity.getParentActivity());
                ieVar.j0 = false;
                ieVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i10;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new dq8(privacySettingsActivity, ieVar, setaccountttl, (byte) 0));
                return;
            case 25:
                mq8 mq8Var = (mq8) this.b;
                q49 q49Var = (q49) this.c;
                boolean z8 = mq8Var.w;
                mq8Var.w = !z8;
                if (!z8) {
                    q49Var.H(36);
                    q49Var.K(69);
                } else {
                    q49Var.H(69);
                    q49Var.K(99);
                }
                q49Var.start();
                return;
            case 26:
                RectF rectF = ProfileActivity.e7;
                v31.e();
                m11.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
                return;
            case 27:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.e7;
                long j2 = profileActivity.e1;
                long j3 = profileActivity.E1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
                if (channelParticipant != null) {
                    tL_chatBannedRights = channelParticipant.banned_rights;
                }
                we2 we2Var = new we2(j2, j3, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
                we2Var.Y0 = new vs8(profileActivity, chat, we2Var);
                profileActivity.presentFragment(we2Var);
                return;
            case 28:
                b(view);
                return;
            default:
                d09 d09Var = (d09) this.b;
                Context context6 = (Context) this.c;
                StringBuilder sb2 = new StringBuilder();
                String obj2 = d09Var.a[0].getText().toString();
                String obj3 = d09Var.a[3].getText().toString();
                String obj4 = d09Var.a[2].getText().toString();
                String obj5 = d09Var.a[1].getText().toString();
                String obj6 = d09Var.a[4].getText().toString();
                try {
                    if (d09Var.w == 3) {
                        k86 a = yz8.a();
                        a.o(d09Var.w);
                        if (obj2 == null) {
                            obj2 = "";
                        }
                        a.c = obj2;
                        if (obj6 != null) {
                            str2 = obj6;
                        }
                        a.f = str2;
                        d09Var.b0(context6, a.c().e());
                        return;
                    }
                    if (!TextUtils.isEmpty(obj2)) {
                        sb2.append("server=");
                        sb2.append(URLEncoder.encode(obj2, "UTF-8"));
                    }
                    if (!TextUtils.isEmpty(obj5)) {
                        if (sb2.length() != 0) {
                            sb2.append("&");
                        }
                        sb2.append("port=");
                        sb2.append(URLEncoder.encode(obj5, "UTF-8"));
                    }
                    if (d09Var.w == 2) {
                        str = "https://t.me/proxy?";
                        if (sb2.length() != 0) {
                            sb2.append("&");
                        }
                        sb2.append("secret=");
                        sb2.append(URLEncoder.encode(obj6, "UTF-8"));
                    } else {
                        str = "https://t.me/socks?";
                        if (!TextUtils.isEmpty(obj4)) {
                            if (sb2.length() != 0) {
                                sb2.append("&");
                            }
                            sb2.append("user=");
                            sb2.append(URLEncoder.encode(obj4, "UTF-8"));
                        }
                        if (!TextUtils.isEmpty(obj3)) {
                            if (sb2.length() != 0) {
                                sb2.append("&");
                            }
                            sb2.append("pass=");
                            sb2.append(URLEncoder.encode(obj3, "UTF-8"));
                        }
                    }
                    if (sb2.length() != 0) {
                        d09Var.b0(context6, str.concat(sb2.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
        }
    }
}
