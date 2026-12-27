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
import org.telegram.ui.p;
public final class j46 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public j46(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a(View view) {
        int i;
        int i2;
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        Activity activity = (Activity) this.c;
        Drawable[] drawableArr = PhotoViewer.i9;
        if (!photoViewer.L0() && !photoViewer.r) {
            int i3 = photoViewer.R4;
            if (i3 >= 0 && i3 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.R4);
                if (obj instanceof t17) {
                    t17 t17Var = (t17) obj;
                    if (!t17Var.b || t17Var.d()) {
                        t17Var.z = Boolean.valueOf(!t17Var.c());
                        photoViewer.n1.setPhotoState(t17Var.c());
                        boolean c = t17Var.c();
                        ns5 ns5Var = photoViewer.o1;
                        if (ns5Var != null) {
                            ns5Var.f(true);
                            photoViewer.o1 = null;
                        }
                        if (photoViewer.I != null) {
                            photoViewer.o1 = new ns5(photoViewer.I, 3);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            if (c) {
                                i = 2131746825;
                            } else {
                                i = 2131746824;
                            }
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) qo6.M0(i, null));
                            if (c) {
                                i2 = 2131231880;
                            } else {
                                i2 = 2131231882;
                            }
                            append.setSpan(new hr2(i2, 0), 0, 1, 33);
                            photoViewer.o1.v(append);
                            photoViewer.i0.addView(photoViewer.o1, tzg.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                            photoViewer.o1.setTranslationY(photoViewer.T0.getTranslationY());
                            photoViewer.o1.q(0.0f, (photoViewer.n1.getWidth() / 2.0f) + photoViewer.n1.getX() + photoViewer.L0.getX());
                            ns5 ns5Var2 = photoViewer.o1;
                            ns5Var2.u0 = new oi(ns5Var2, (byte) 6);
                            ns5Var2.d = 3500L;
                            ns5Var2.y();
                        }
                        pxa.d1 = t17Var.c();
                        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", pxa.d1).apply();
                        return;
                    }
                }
            }
            if (photoViewer.n1.getTag() == null) {
                if (photoViewer.u8) {
                    n1e n1eVar = photoViewer.q1;
                    n1e n1eVar2 = n1eVar;
                    if (n1eVar == null) {
                        ut8 ut8Var = photoViewer.i0;
                        ?? textView = new TextView(activity);
                        textView.d = new oub(textView, (byte) 23);
                        textView.setBackgroundDrawable(ord.Z(an.M(3.0f), -871296751));
                        textView.setTextColor(-1);
                        textView.setTextSize(1, 14.0f);
                        textView.setPadding(an.M(8.0f), an.M(7.0f), an.M(8.0f), an.M(7.0f));
                        textView.setGravity(16);
                        ut8Var.addView((View) textView, tzg.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                        textView.setVisibility(8);
                        photoViewer.q1 = textView;
                        n1eVar2 = textView;
                    }
                    n1eVar2.setText(qo6.M0(2131743032, "VideoQualityIsTooLow"));
                    n1e n1eVar3 = photoViewer.q1;
                    mje mjeVar = photoViewer.n1;
                    oub oubVar = n1eVar3.d;
                    if (mjeVar != null) {
                        n1eVar3.a = mjeVar;
                        n1eVar3.a();
                        n1eVar3.c = true;
                        an.r(oubVar);
                        an.i3(oubVar, 2000L);
                        ViewPropertyAnimator viewPropertyAnimator = n1eVar3.b;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.setListener(null);
                            n1eVar3.b.cancel();
                            n1eVar3.b = null;
                        }
                        if (n1eVar3.getVisibility() != 0) {
                            n1eVar3.setAlpha(0.0f);
                            n1eVar3.setVisibility(0);
                            ViewPropertyAnimator listener = n1eVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                            n1eVar3.b = listener;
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
        nrd Q0;
        int i;
        int i2;
        boolean z;
        int i3;
        byte b;
        String a0;
        TLRPC.TL_auth_sentCode tL_auth_sentCode;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        Integer num;
        bn8 bn8Var;
        StringBuilder sb;
        long j;
        long j2;
        int i9;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                o46 o46Var = (o46) this.b;
                tj9 tj9Var = (tj9) this.c;
                if (!zp3.I4) {
                    zp3.I4 = true;
                    boolean o = ord.I.o();
                    boolean z4 = !o;
                    if (!o) {
                        Q0 = ord.Q0("Night");
                    } else {
                        Q0 = ord.Q0("Blue");
                    }
                    ord.o = 0;
                    ord.v1();
                    ord.x();
                    qj9 qj9Var = o46Var.w;
                    if (!o) {
                        i = qj9Var.e[0] - 1;
                    } else {
                        i = 0;
                    }
                    qj9Var.L(i);
                    tj9Var.d();
                    tj9Var.getLocationInWindow(r1);
                    int[] iArr = {(tj9Var.getMeasuredWidth() / 2) + iArr[0], (tj9Var.getMeasuredHeight() / 2) + iArr[1]};
                    e38.e().k(280, Q0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z4), tj9Var);
                    if (!o) {
                        i2 = 2131754746;
                    } else {
                        i2 = 2131754745;
                    }
                    tj9Var.setContentDescription(qo6.M0(i2, null));
                    return;
                }
                return;
            case 1:
                y66 y66Var = (y66) this.b;
                ((dn3) this.c).run();
                if (y66Var.Q) {
                    y66Var.v();
                    return;
                }
                return;
            case 2:
                ((y66) this.b).v();
                ((zo6) this.c).run();
                return;
            case 3:
                v86 v86Var = (v86) this.b;
                t86 t86Var = (t86) this.c;
                TLRPC.InputPeer n1 = kq7.w1(v86Var.a).n1(vh7.F1(v86Var.v1));
                if (v86Var.u1 == 2) {
                    if (v86Var.v1 != v86Var.w1) {
                        if (v86Var.r1.size() <= 1) {
                            z3 = false;
                        }
                        t86Var.a(n1, z3, false, false);
                    }
                } else {
                    v86Var.x1 = n1;
                }
                v86Var.dismiss();
                return;
            case 4:
                ha6 ha6Var = (ha6) this.b;
                e eVar = (e) this.c;
                ha6Var.U.dismiss();
                if (ha6Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i10 = ha6Var.g0;
                    if (i10 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i10 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    zp3 zp3Var = new zp3(bundle);
                    zp3Var.H2 = new j04(ha6Var, zp3Var, (byte) 13);
                    eVar.presentFragment(zp3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", ha6Var.g0);
                a91 a91Var = new a91(bundle2);
                a91Var.d = ha6Var.j0;
                a91Var.h0();
                eVar.presentFragment(a91Var);
                return;
            case 5:
                xb6[] xb6VarArr = (xb6[]) this.c;
                String str = LaunchActivity.I1;
                Integer num2 = (Integer) view.getTag();
                ((no6[]) this.b)[0] = ((xb6) view).getCurrentLocale();
                for (int i11 = 0; i11 < 2; i11++) {
                    xb6 xb6Var = xb6VarArr[i11];
                    if (i11 == num2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    xb6Var.a.a(z, true);
                }
                return;
            case 6:
                kh6 kh6Var = (kh6) this.b;
                Context context = (Context) this.c;
                e eVar2 = kh6Var.E2;
                int i12 = kh6Var.b2;
                if (i12 != 11 && i12 != 34) {
                    if (i12 != 19 && i12 != 32 && !kh6Var.f1()) {
                        if (i12 != 18 && i12 != 20 && i12 != 24 && i12 != 25 && i12 != 26 && i12 != 29 && i12 != 22 && i12 != 23 && i12 != 21 && i12 != 27 && i12 != 28 && i12 != 30 && i12 != 35) {
                            if (!mfe.h(kh6Var.a).p() && !kq7.w1(kh6Var.a).T3() && !kh6Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, kh6.h1(i12)));
                                    kh6Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            kh6Var.dismiss();
                            return;
                        }
                        an.g(kh6Var.X0());
                        kh6Var.dismiss();
                        return;
                    }
                    uj1 uj1Var = kh6Var.W1;
                    if (uj1Var.b) {
                        if (mfe.h(kh6Var.a).p() && jq0.k()) {
                            tp0.i(kh6Var.U1, kh6Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kh6Var.K0, context);
                        alertDialog$Builder.a.V = qo6.M0(2131746598, null);
                        if (kh6Var.e1()) {
                            i3 = 2131746596;
                        } else {
                            i3 = 2131746597;
                        }
                        alertDialog$Builder.a.X = an.X2(qo6.M0(i3, null));
                        alertDialog$Builder.j(qo6.M0(2131752075, null), new vg6(kh6Var, (byte) 0));
                        alertDialog$Builder.g(qo6.M0(2131752532, null), new ye5((byte) 24));
                        alertDialog$Builder.o();
                        return;
                    } else if (uj1Var.a) {
                        if (uj1Var.c == 0) {
                            if (uj1Var.e && jq0.k()) {
                                kh6Var.Z1 = true;
                                kh6Var.r2.h0 = false;
                                e eVar3 = kh6Var.q1;
                                uj1 uj1Var2 = kh6Var.W1;
                                wm9 wm9Var = new wm9(eVar3, uj1Var2.h, uj1Var2.k);
                                wm9Var.show();
                                wm9Var.J0 = new n1(kh6Var, (byte) 25);
                                return;
                            }
                            kh6Var.V0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(kh6Var.getContext());
                        vg0 vg0Var = new vg0(kh6Var.getContext());
                        vg0Var.setRoundRadius(an.M(30.0f));
                        frameLayout.addView(vg0Var, tzg.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(ord.v0(null, ord.b5, false));
                        frameLayout.addView(new zg6(kh6Var.getContext(), paint, kh6Var.getContext().getDrawable(2131231133)), tzg.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(kh6Var.getContext());
                        imageView.setImageResource(2131232071);
                        qsd.s(imageView, ord.g6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, tzg.e(24, 24, 17));
                        vg0 vg0Var2 = new vg0(kh6Var.getContext());
                        vg0Var2.setRoundRadius(an.M(30.0f));
                        frameLayout.addView(vg0Var2, tzg.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(kh6Var.getContext());
                        frameLayout2.addView(frameLayout, tzg.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        qsd.X(textView, ord.d5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, tzg.t(-1, -2, 0, 24, 80, 24, 0));
                        je0 je0Var = new je0((krd) null);
                        TLRPC.Chat O0 = kq7.w1(kh6Var.a).O0(Long.valueOf(-kh6Var.W1.c));
                        je0Var.p(O0);
                        vg0Var.g(O0, je0Var);
                        je0 je0Var2 = new je0((krd) null);
                        TLRPC.Chat O02 = kq7.w1(kh6Var.a).O0(Long.valueOf(-kh6Var.U1));
                        je0Var2.p(O02);
                        vg0Var2.g(O02, je0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        de9.q("ReplaceBoostChannelDescription", null, 2131745832, new Object[]{O0.title, O02.title}, textView);
                        alertDialog$Builder2.j(qo6.M0(2131745834, null), new vg6(kh6Var, (byte) 1));
                        alertDialog$Builder2.g(qo6.M0(2131752532, null), new ye5((byte) 25));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i13 = uj1Var.f;
                        if (i13 != 0) {
                            tp0.g(i13);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                dl.x((Context) this.c, qo6.M0(2131750800, null), qo6.M0(2131745066, null), -1L, new mi6((wi6) this.b, (byte) 0));
                return;
            case 8:
                int i14 = 8;
                wi6 wi6Var = (wi6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (wi6Var.e == null) {
                    ti6 ti6Var = wi6Var.f;
                    if (ti6Var.e.h) {
                        int i15 = -wi6Var.Q;
                        wi6Var.Q = i15;
                        an.F3(i15, ti6Var, null);
                        return;
                    }
                    lod lodVar = (lod) view;
                    Switch r3 = lodVar.e;
                    lodVar.setChecked(!r3.h);
                    ui6 ui6Var = wi6Var.r;
                    if (r3.h) {
                        i14 = 0;
                    }
                    ui6Var.setVisibility(i14);
                    an.r(runnableArr[0]);
                    boolean z5 = r3.h;
                    ti6 ti6Var2 = wi6Var.f;
                    if (z5) {
                        ti6Var2.setChecked(false);
                        wi6Var.f.setCheckBoxIcon(2131232544);
                        wi6Var.h.setText(qo6.M0(2131754154, null));
                        pi6 pi6Var = new pi6(wi6Var, (byte) 1);
                        runnableArr[0] = pi6Var;
                        an.i3(pi6Var, 60L);
                        return;
                    }
                    ti6Var2.setCheckBoxIcon(0);
                    wi6Var.h.setText(qo6.M0(2131754155, null));
                    pi6 pi6Var2 = new pi6(wi6Var, (byte) 2);
                    runnableArr[0] = pi6Var2;
                    an.h3(pi6Var2);
                    return;
                }
                return;
            case 9:
                xp6 xp6Var = (xp6) this.b;
                xp6Var.J0((sp6) this.c);
                rp6 rp6Var = xp6Var.S0;
                if (rp6Var != null) {
                    rp6Var.dismiss();
                    return;
                }
                return;
            case 10:
                js6 js6Var = (js6) this.b;
                Context context2 = (Context) this.c;
                String string = js6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i16 = lastIndexOf + 1;
                    obj.c = i16;
                    spannableStringBuilder.setSpan(new hqd(obj, 0), indexOf, i16, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = qo6.M0(2131748367, null);
                SpannableStringBuilder X2 = an.X2(qo6.M0(2131748371, null));
                int i17 = js6Var.K;
                int i18 = i17 / 86400;
                int i19 = i17 % 86400;
                int i20 = i19 / 3600;
                int i21 = (i19 % 3600) / 60;
                if (i18 == 0 && i20 == 0) {
                    i21 = Math.max(1, i21);
                }
                if (i18 != 0 && i20 != 0) {
                    b = 0;
                    a0 = qo6.a0(null, null, 2131748374, qo6.G(i18, "Days", new Object[0]), qo6.G(i20, "Hours", new Object[0]));
                } else {
                    b = 0;
                    if (i20 != 0 && i21 != 0) {
                        a0 = qo6.a0(null, null, 2131748374, qo6.G(i20, "Hours", new Object[0]), qo6.G(i21, "Minutes", new Object[0]));
                    } else if (i18 != 0) {
                        a0 = qo6.a0(null, null, 2131748373, qo6.G(i18, "Days", new Object[0]));
                    } else if (i20 != 0) {
                        a0 = qo6.a0(null, null, 2131748373, qo6.G(i18, "Hours", new Object[0]));
                    } else {
                        a0 = qo6.a0(null, null, 2131748373, qo6.G(i21, "Minutes", new Object[0]));
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[b] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.X = an.n0(X2, charSequenceArr);
                alertDialog$Builder3.j(qo6.M0(2131748375, null), new cs6(js6Var, b));
                alertDialog$Builder3.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder3.o();
                return;
            case 11:
                rs6 rs6Var = (rs6) this.b;
                Context context3 = (Context) this.c;
                xu6 xu6Var = rs6Var.H;
                if (xu6Var.Z.getTag() == null) {
                    if (rs6Var.n.has_recovery) {
                        xu6Var.R1(0, true);
                        ConnectionsManager.getInstance(xu6.N0(xu6Var)).sendRequest(new asc((byte) 10), new ps6(rs6Var, (byte) 1), 10);
                        return;
                    }
                    an.x1(rs6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.V = qo6.M0(2131745632, null);
                    alertDialog$Builder4.a.X = qo6.M0(2131745634, null);
                    alertDialog$Builder4.j(qo6.M0(2131751964, null), null);
                    alertDialog$Builder4.g(qo6.M0(2131745678, null), new cs6(rs6Var, (byte) 1));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 12:
                cu6 cu6Var = (cu6) this.b;
                Context context4 = (Context) this.c;
                xu6 xu6Var2 = cu6Var.y0;
                if (xu6Var2.J == 4) {
                    if (!cu6Var.j0) {
                        w3b.n0(xu6Var2, new wd((byte) 10), true);
                        return;
                    }
                    return;
                }
                Bundle bundle3 = cu6Var.u0;
                if (bundle3 != null && (tL_auth_sentCode = cu6Var.v0) != null) {
                    xu6Var2.F1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!cu6Var.j0) {
                    au6 au6Var = cu6Var.w;
                    if ((au6Var == null || au6Var.getVisibility() == 8) && !cu6Var.o0) {
                        if (cu6Var.m0 == 0) {
                            ?? tLMethod = new TLMethod();
                            tLMethod.phone_number = cu6Var.d;
                            tLMethod.phone_code_hash = cu6Var.c;
                            tLMethod.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tLMethod.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                mk4.g(e, true);
                            }
                            cu6Var.y0.getConnectionsManager().sendRequest(tLMethod, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.V = qo6.M0(2131745632, null);
                            alertDialog$Builder5.a.X = an.X2(qo6.a0(null, null, 2131751368, cu6Var.b));
                            alertDialog$Builder5.h(qo6.M0(2131751369, null), new tt6(cu6Var, context4, (byte) 0));
                            alertDialog$Builder5.j(qo6.M0(2131751964, null), null);
                            alertDialog$Builder5.g(qo6.M0(2131751371, null), new pt6(cu6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (cu6Var.y0.Z.getTag() == null) {
                            cu6Var.v();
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
                wu6 wu6Var = (wu6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = wu6Var.U;
                if (toast != null) {
                    toast.cancel();
                    wu6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i22 = wu6Var.S;
                if (i22 > 0 && currentTimeMillis - wu6Var.T > 1500) {
                    i4 = 0;
                    wu6Var.S = 0;
                    i5 = 0;
                } else {
                    i4 = 0;
                    i5 = i22;
                }
                int i23 = i5 + 1;
                wu6Var.S = i23;
                wu6Var.T = currentTimeMillis;
                if (i23 >= 5) {
                    wu6Var.S = i4;
                    wu6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(wu6Var.getContext());
                    alertDialog$Builder6.a.V = qo6.M0(2131745042, null);
                    if (a41.a) {
                        i6 = 2131751562;
                    } else {
                        i6 = 2131751554;
                    }
                    alertDialog$Builder6.e(new String[]{qo6.M0(i6, null), qo6.M0(2131751536, null)}, new h50(wu6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i23 > 1) {
                    Toast makeText = Toast.makeText(context5, qo6.G(5 - i23, "DebugMenuLoginToast", new Object[0]), 0);
                    wu6Var.U = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 14:
                vh7 vh7Var = (vh7) this.c;
                gk7 gk7Var = ((ek7) this.b).d;
                if (!gk7Var.l0(vh7Var)) {
                    gk7Var.getOrCreateStoryViewer().J(gk7Var.getParentActivity(), vh7Var.l, vpb.a(gk7Var.f));
                    return;
                }
                return;
            case 15:
                ((y08) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 16:
                b21 b21Var = (b21) this.c;
                if (!((s88) this.b).f2) {
                    b21Var.run();
                    return;
                }
                return;
            case 17:
                aa8 aa8Var = (aa8) this.b;
                qhe qheVar = (qhe) this.c;
                z71 z71Var = aa8Var.p1;
                if (z71Var.h0 && !z71Var.U) {
                    an.x1(aa8Var.m1);
                    qheVar.a(Long.valueOf(aa8Var.r1));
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
                    i8 = ord.f6;
                } else {
                    i8 = ord.B6;
                }
                qsd.s(imageView2, i8, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 19:
                ((p) this.b).w0(view, (String) this.c);
                return;
            case 20:
                fn8 fn8Var = (fn8) this.b;
                ((vvb) fn8Var.u1).h(new w19(fn8Var.n0.f, 14, false));
                ((d01) this.c).dismiss();
                return;
            case 21:
                fn8 fn8Var2 = (fn8) this.b;
                lqb lqbVar = (lqb) this.c;
                ewb ewbVar = fn8Var2.n0;
                if (lqbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i24 = (lqbVar.b.longValue() > 0L ? 1 : (lqbVar.b.longValue() == 0L ? 0 : -1));
                    Long l = lqbVar.b;
                    if (i24 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (lqbVar.e && (num = lqbVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        ewbVar.L(new rx1(bundle4));
                        return;
                    }
                    ewbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                q51 Q = new x51(fn8Var2.G0, fn8Var2.f0).Q(2131624012, 36, qo6.M0(2131744114, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 22:
                fn8 fn8Var3 = ((an8) this.b).x;
                i54 alert = ((mrb) this.c).getAlert();
                if (alert != null && (bn8Var = fn8Var3.u1) != null) {
                    ((vvb) bn8Var).h(alert);
                    fn8Var3.X0.a();
                    return;
                }
                return;
            case 23:
                io8 io8Var = (io8) this.b;
                krd krdVar = (krd) this.c;
                ArrayList arrayList = io8Var.E1;
                ArrayList arrayList2 = io8Var.F1;
                e eVar4 = io8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = io8Var.G1;
                if (io8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(io8Var.getContext());
                    alertDialog$Builder7.a.V = qo6.M0(2131754437, null);
                    alertDialog$Builder7.g(qo6.M0(2131752532, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{qo6.M0(2131751640, null), qo6.M0(2131754368, null)}, new eo8(io8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", b03.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        zm zmVar = (zm) arrayList2.get(size);
                        boolean z6 = zmVar.d;
                        ?? r15 = zmVar.a;
                        if (z6) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = zmVar.c(z2);
                            }
                            for (int i25 = z2; i25 < r15.size(); i25++) {
                                sb.insert(lastIndexOf2, ((String) r15.get(i25)) + "\n");
                            }
                        }
                        size--;
                        z2 = false;
                    }
                    j = 0;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        zm zmVar2 = (zm) arrayList.get(size2);
                        boolean z7 = zmVar2.d;
                        ArrayList arrayList3 = zmVar2.a;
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
                boolean z8 = eVar4 instanceof rx1;
                if (z8) {
                    rx1 rx1Var = (rx1) eVar4;
                    if (rx1Var.f8()) {
                        dl.I(io8Var.getContext(), rx1Var.a(), new yn8(io8Var), krdVar);
                        return;
                    }
                }
                if (z8) {
                    j2 = ((rx1) eVar4).a();
                } else {
                    j2 = j;
                }
                dl.X(io8Var.a, j2, 1, new gi7(io8Var, (byte) 15));
                return;
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                y66 y66Var2 = (y66) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.V4 != null) {
                    y66Var2.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof rx1) {
                        ((rx1) eVar5).ja(photoViewer.V4, false, true);
                    }
                    g31.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, kq7.w1(photoViewer.X).r4.R2.f, false, false);
                    return;
                }
                return;
            case 25:
                a(view);
                return;
            case 26:
                oa2.v0((rx1) this.c, 41026, new gi7((tx8) this.b, (byte) 16), null);
                return;
            case 27:
                ((y66) this.b).N((y66) this.c);
                return;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.M0.run();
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
                df dfVar = new df(3, null, privacySettingsActivity.getParentActivity());
                dfVar.m0 = false;
                dfVar.show();
                ?? tLMethod2 = new TLMethod();
                ?? tLObject = new TLObject();
                tLMethod2.ttl = tLObject;
                tLObject.days = i9;
                privacySettingsActivity.getConnectionsManager().sendRequest(tLMethod2, new ui8(privacySettingsActivity, dfVar, (Object) tLMethod2, (byte) 4));
                return;
            default:
                y49 y49Var = (y49) this.b;
                qj9 qj9Var2 = (qj9) this.c;
                boolean z9 = y49Var.w;
                y49Var.w = !z9;
                if (!z9) {
                    qj9Var2.I(36);
                    qj9Var2.L(69);
                } else {
                    qj9Var2.I(69);
                    qj9Var2.L(99);
                }
                qj9Var2.start();
                return;
        }
    }
}
