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
public final class k36 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public k36(Object obj, Object obj2, byte b) {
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
        if (!photoViewer.K0() && !photoViewer.r) {
            int i3 = photoViewer.R4;
            if (i3 >= 0 && i3 < photoViewer.j7.size()) {
                Object obj = photoViewer.j7.get(photoViewer.R4);
                if (obj instanceof p07) {
                    p07 p07Var = (p07) obj;
                    if (!p07Var.b || p07Var.d()) {
                        p07Var.z = Boolean.valueOf(!p07Var.c());
                        photoViewer.n1.setPhotoState(p07Var.c());
                        boolean c = p07Var.c();
                        pr5 pr5Var = photoViewer.o1;
                        if (pr5Var != null) {
                            pr5Var.f(true);
                            photoViewer.o1 = null;
                        }
                        if (photoViewer.I != null) {
                            photoViewer.o1 = new pr5(photoViewer.I, 3);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            if (c) {
                                i = 2131746867;
                            } else {
                                i = 2131746866;
                            }
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) on6.M0(i, null));
                            if (c) {
                                i2 = 2131231879;
                            } else {
                                i2 = 2131231881;
                            }
                            append.setSpan(new mq2(i2, 0), 0, 1, 33);
                            photoViewer.o1.v(append);
                            photoViewer.i0.addView(photoViewer.o1, zdf.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                            photoViewer.o1.setTranslationY(photoViewer.T0.getTranslationY());
                            photoViewer.o1.q(0.0f, (photoViewer.n1.getWidth() / 2.0f) + photoViewer.n1.getX() + photoViewer.L0.getX());
                            pr5 pr5Var2 = photoViewer.o1;
                            pr5Var2.u0 = new ph(pr5Var2, (byte) 6);
                            pr5Var2.d = 3500L;
                            pr5Var2.x();
                        }
                        hwa.d1 = p07Var.c();
                        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", hwa.d1).apply();
                        return;
                    }
                }
            }
            if (photoViewer.n1.getTag() == null) {
                if (photoViewer.u8) {
                    egc egcVar = photoViewer.q1;
                    egc egcVar2 = egcVar;
                    if (egcVar == null) {
                        ls8 ls8Var = photoViewer.i0;
                        ?? textView = new TextView(activity);
                        textView.d = new stb(textView, (byte) 20);
                        textView.setBackgroundDrawable(j6c.Y(cm.M(3.0f), -871296751));
                        textView.setTextColor(-1);
                        textView.setTextSize(1, 14.0f);
                        textView.setPadding(cm.M(8.0f), cm.M(7.0f), cm.M(8.0f), cm.M(7.0f));
                        textView.setGravity(16);
                        ls8Var.addView((View) textView, zdf.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                        textView.setVisibility(8);
                        photoViewer.q1 = textView;
                        egcVar2 = textView;
                    }
                    egcVar2.setText(on6.M0(2131743105, "VideoQualityIsTooLow"));
                    egc egcVar3 = photoViewer.q1;
                    vxc vxcVar = photoViewer.n1;
                    stb stbVar = egcVar3.d;
                    if (vxcVar != null) {
                        egcVar3.a = vxcVar;
                        egcVar3.a();
                        egcVar3.c = true;
                        cm.r(stbVar);
                        cm.g3(stbVar, 2000L);
                        ViewPropertyAnimator viewPropertyAnimator = egcVar3.b;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.setListener(null);
                            egcVar3.b.cancel();
                            egcVar3.b = null;
                        }
                        if (egcVar3.getVisibility() != 0) {
                            egcVar3.setAlpha(0.0f);
                            egcVar3.setVisibility(0);
                            ViewPropertyAnimator listener = egcVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                            egcVar3.b = listener;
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
        i6c O0;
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
        tl8 tl8Var;
        StringBuilder sb;
        long j;
        int i10;
        long j2;
        int i11;
        boolean z3 = false;
        int i12 = 1;
        switch (this.a) {
            case 0:
                o36 o36Var = (o36) this.b;
                ei9 ei9Var = (ei9) this.c;
                if (!bp3.I4) {
                    bp3.I4 = true;
                    boolean o = j6c.I.o();
                    boolean z4 = !o;
                    if (!o) {
                        O0 = j6c.O0("Night");
                    } else {
                        O0 = j6c.O0("Blue");
                    }
                    j6c.o = 0;
                    j6c.u1();
                    j6c.x();
                    bi9 bi9Var = o36Var.w;
                    bi9Var.L(!o ? bi9Var.e[0] - 1 : 0);
                    ei9Var.d();
                    ei9Var.getLocationInWindow(r1);
                    int[] iArr = {(ei9Var.getMeasuredWidth() / 2) + iArr[0], (ei9Var.getMeasuredHeight() / 2) + iArr[1]};
                    v18.e().k(276, O0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z4), ei9Var);
                    if (!o) {
                        i = 2131754746;
                    } else {
                        i = 2131754745;
                    }
                    ei9Var.setContentDescription(on6.M0(i, null));
                    return;
                }
                return;
            case 1:
                y56 y56Var = (y56) this.b;
                ((fm3) this.c).run();
                if (y56Var.Q) {
                    y56Var.v();
                    return;
                }
                return;
            case 2:
                ((y56) this.b).v();
                ((xn6) this.c).run();
                return;
            case 3:
                v76 v76Var = (v76) this.b;
                t76 t76Var = (t76) this.c;
                TLRPC.InputPeer j1 = ep7.s1(v76Var.a).j1(ug7.C1(v76Var.v1));
                if (v76Var.u1 == 2) {
                    if (v76Var.v1 != v76Var.w1) {
                        if (v76Var.r1.size() > 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        t76Var.a(j1, z, false, false);
                    }
                } else {
                    v76Var.x1 = j1;
                }
                v76Var.dismiss();
                return;
            case 4:
                h96 h96Var = (h96) this.b;
                e eVar = (e) this.c;
                h96Var.U.dismiss();
                if (h96Var.j0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i13 = h96Var.g0;
                    if (i13 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i13 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    bp3 bp3Var = new bp3(bundle);
                    bp3Var.H2 = new p34(h96Var, bp3Var, (byte) 12);
                    eVar.presentFragment(bp3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", h96Var.g0);
                g81 g81Var = new g81(bundle2);
                g81Var.d = h96Var.j0;
                g81Var.g0();
                eVar.presentFragment(g81Var);
                return;
            case 5:
                xa6[] xa6VarArr = (xa6[]) this.c;
                String str = LaunchActivity.G1;
                Integer num2 = (Integer) view.getTag();
                ((ln6[]) this.b)[0] = ((xa6) view).getCurrentLocale();
                for (int i14 = 0; i14 < 2; i14++) {
                    xa6 xa6Var = xa6VarArr[i14];
                    if (i14 == num2.intValue()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    xa6Var.a.a(z2, true);
                }
                return;
            case 6:
                ig6 ig6Var = (ig6) this.b;
                Context context = (Context) this.c;
                e eVar2 = ig6Var.E2;
                int i15 = ig6Var.b2;
                if (i15 != 11 && i15 != 34) {
                    if (i15 != 19 && i15 != 32 && !ig6Var.e1()) {
                        if (i15 != 18 && i15 != 20 && i15 != 24 && i15 != 25 && i15 != 26 && i15 != 29 && i15 != 22 && i15 != 23 && i15 != 21 && i15 != 27 && i15 != 28 && i15 != 30 && i15 != 35) {
                            if (!ztc.h(ig6Var.a).p() && !ep7.s1(ig6Var.a).N3() && !ig6Var.H2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, ig6.g1(i15)));
                                    ig6Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            ig6Var.dismiss();
                            return;
                        }
                        cm.g(ig6Var.W0());
                        ig6Var.dismiss();
                        return;
                    }
                    cj1 cj1Var = ig6Var.W1;
                    if (cj1Var.b) {
                        if (ztc.h(ig6Var.a).p() && np0.k()) {
                            xo0.i(ig6Var.U1, ig6Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ig6Var.K0, context);
                        alertDialog$Builder.a.V = on6.M0(2131746640, null);
                        if (ig6Var.d1()) {
                            i2 = 2131746638;
                        } else {
                            i2 = 2131746639;
                        }
                        alertDialog$Builder.a.X = cm.V2(on6.M0(i2, null));
                        alertDialog$Builder.j(on6.M0(2131752111, null), new tf6(ig6Var, (byte) 0));
                        alertDialog$Builder.g(on6.M0(2131752564, null), new wd5((byte) 24));
                        alertDialog$Builder.o();
                        return;
                    } else if (cj1Var.a) {
                        if (cj1Var.c == 0) {
                            if (cj1Var.e && np0.k()) {
                                ig6Var.Z1 = true;
                                ig6Var.r2.h0 = false;
                                e eVar3 = ig6Var.q1;
                                cj1 cj1Var2 = ig6Var.W1;
                                il9 il9Var = new il9(eVar3, cj1Var2.h, cj1Var2.k);
                                il9Var.show();
                                il9Var.J0 = new n1(ig6Var, (byte) 25);
                                return;
                            }
                            ig6Var.U0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(ig6Var.getContext());
                        xf0 xf0Var = new xf0(ig6Var.getContext());
                        xf0Var.setRoundRadius(cm.M(30.0f));
                        frameLayout.addView(xf0Var, zdf.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(j6c.v0(null, j6c.b5, false));
                        frameLayout.addView(new xf6(ig6Var.getContext(), paint, ig6Var.getContext().getDrawable(2131231132)), zdf.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(ig6Var.getContext());
                        imageView.setImageResource(2131232070);
                        m7c.s(imageView, j6c.g6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, zdf.e(24, 24, 17));
                        xf0 xf0Var2 = new xf0(ig6Var.getContext());
                        xf0Var2.setRoundRadius(cm.M(30.0f));
                        frameLayout.addView(xf0Var2, zdf.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(ig6Var.getContext());
                        frameLayout2.addView(frameLayout, zdf.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        m7c.X(textView, j6c.d5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, zdf.t(-1, -2, 0, 24, 80, 24, 0));
                        ld0 ld0Var = new ld0((f6c) null);
                        TLRPC.Chat M0 = ep7.s1(ig6Var.a).M0(Long.valueOf(-ig6Var.W1.c));
                        ld0Var.p(M0);
                        xf0Var.g(M0, ld0Var);
                        ld0 ld0Var2 = new ld0((f6c) null);
                        TLRPC.Chat M02 = ep7.s1(ig6Var.a).M0(Long.valueOf(-ig6Var.U1));
                        ld0Var2.p(M02);
                        xf0Var2.g(M02, ld0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        le9.r("ReplaceBoostChannelDescription", null, 2131745874, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(on6.M0(2131745876, null), new tf6(ig6Var, (byte) 1));
                        alertDialog$Builder2.g(on6.M0(2131752564, null), new wd5((byte) 25));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i16 = cj1Var.f;
                        if (i16 != 0) {
                            xo0.g(i16);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                ek.x((Context) this.c, on6.M0(2131750836, null), on6.M0(2131745108, null), -1L, new jh6((th6) this.b, (byte) 0));
                return;
            case 8:
                th6 th6Var = (th6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (th6Var.e == null) {
                    qh6 qh6Var = th6Var.f;
                    if (qh6Var.e.h) {
                        int i17 = -th6Var.Q;
                        th6Var.Q = i17;
                        cm.D3(i17, qh6Var, null);
                        return;
                    }
                    f3c f3cVar = (f3c) view;
                    Switch r3 = f3cVar.e;
                    f3cVar.setChecked(!r3.h);
                    rh6 rh6Var = th6Var.r;
                    if (r3.h) {
                        i3 = 0;
                    } else {
                        i3 = 8;
                    }
                    rh6Var.setVisibility(i3);
                    cm.r(runnableArr[0]);
                    boolean z5 = r3.h;
                    qh6 qh6Var2 = th6Var.f;
                    if (z5) {
                        qh6Var2.setChecked(false);
                        th6Var.f.setCheckBoxIcon(2131232543);
                        th6Var.h.setText(on6.M0(2131754186, null));
                        mh6 mh6Var = new mh6(th6Var, (byte) 1);
                        runnableArr[0] = mh6Var;
                        cm.g3(mh6Var, 60L);
                        return;
                    }
                    qh6Var2.setCheckBoxIcon(0);
                    th6Var.h.setText(on6.M0(2131754187, null));
                    mh6 mh6Var2 = new mh6(th6Var, (byte) 2);
                    runnableArr[0] = mh6Var2;
                    cm.f3(mh6Var2);
                    return;
                }
                return;
            case 9:
                vo6 vo6Var = (vo6) this.b;
                vo6Var.J0((qo6) this.c);
                po6 po6Var = vo6Var.S0;
                if (po6Var != null) {
                    po6Var.dismiss();
                    return;
                }
                return;
            case 10:
                fr6 fr6Var = (fr6) this.b;
                Context context2 = (Context) this.c;
                String string = fr6Var.H.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i18 = lastIndexOf + 1;
                    obj.c = i18;
                    spannableStringBuilder.setSpan(new b5c(obj, 0), indexOf, i18, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.V = on6.M0(2131748410, null);
                SpannableStringBuilder V2 = cm.V2(on6.M0(2131748414, null));
                int i19 = fr6Var.K;
                int i20 = i19 / 86400;
                int i21 = i19 % 86400;
                int i22 = i21 / 3600;
                int i23 = (i21 % 3600) / 60;
                if (i20 == 0 && i22 == 0) {
                    i23 = Math.max(1, i23);
                }
                if (i20 != 0 && i22 != 0) {
                    c = 0;
                    a0 = on6.a0(null, null, 2131748417, on6.G(i20, "Days", new Object[0]), on6.G(i22, "Hours", new Object[0]));
                    c2 = 1;
                } else {
                    c = 0;
                    if (i22 != 0 && i23 != 0) {
                        c2 = 1;
                        a0 = on6.a0(null, null, 2131748417, on6.G(i22, "Hours", new Object[0]), on6.G(i23, "Minutes", new Object[0]));
                    } else {
                        c2 = 1;
                        if (i20 != 0) {
                            a0 = on6.a0(null, null, 2131748416, on6.G(i20, "Days", new Object[0]));
                        } else if (i22 != 0) {
                            a0 = on6.a0(null, null, 2131748416, on6.G(i20, "Hours", new Object[0]));
                        } else {
                            a0 = on6.a0(null, null, 2131748416, on6.G(i23, "Minutes", new Object[0]));
                        }
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[c2] = a0;
                alertDialog$Builder3.a.X = cm.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(on6.M0(2131748418, null), new qa5(fr6Var, (byte) 26));
                alertDialog$Builder3.g(on6.M0(2131752564, null), null);
                alertDialog$Builder3.o();
                return;
            case 11:
                nr6 nr6Var = (nr6) this.b;
                Context context3 = (Context) this.c;
                ut6 ut6Var = nr6Var.H;
                if (ut6Var.Z.getTag() == null) {
                    if (nr6Var.n.has_recovery) {
                        ut6Var.J1(0, true);
                        ConnectionsManager.getInstance(ut6.G0(ut6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new lr6(nr6Var, (byte) 1), 10);
                        return;
                    }
                    cm.w1(nr6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.V = on6.M0(2131745674, null);
                    alertDialog$Builder4.a.X = on6.M0(2131745676, null);
                    alertDialog$Builder4.j(on6.M0(2131752000, null), null);
                    alertDialog$Builder4.g(on6.M0(2131745720, null), new qa5(nr6Var, (byte) 27));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 12:
                ys6 ys6Var = (ys6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = ys6Var.u0;
                if (bundle3 != null && (tL_auth_sentCode = ys6Var.v0) != null) {
                    ys6Var.y0.y1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!ys6Var.j0) {
                    ws6 ws6Var = ys6Var.w;
                    if ((ws6Var == null || ws6Var.getVisibility() == 8) && !ys6Var.o0) {
                        if (ys6Var.m0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = ys6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = ys6Var.c;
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
                                pj4.g(e, true);
                            }
                            ys6Var.y0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.V = on6.M0(2131745674, null);
                            Object[] objArr = new Object[i4];
                            objArr[0] = ys6Var.b;
                            alertDialog$Builder5.a.X = cm.V2(on6.a0(null, null, 2131751404, objArr));
                            alertDialog$Builder5.h(on6.M0(2131751405, null), new p34(ys6Var, context4, (byte) 29));
                            alertDialog$Builder5.j(on6.M0(2131752000, null), null);
                            alertDialog$Builder5.g(on6.M0(2131751407, null), new ls6(ys6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (ys6Var.y0.Z.getTag() == null) {
                            ys6Var.v();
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
                tt6 tt6Var = (tt6) this.b;
                Context context5 = (Context) this.c;
                Toast toast = tt6Var.U;
                if (toast != null) {
                    toast.cancel();
                    tt6Var.U = null;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i24 = tt6Var.S;
                if (i24 > 0 && currentTimeMillis - tt6Var.T > 1500) {
                    i5 = 0;
                    tt6Var.S = 0;
                    i6 = 0;
                } else {
                    i5 = 0;
                    i6 = i24;
                }
                int i25 = i6 + 1;
                tt6Var.S = i25;
                tt6Var.T = currentTimeMillis;
                if (i25 >= 5) {
                    tt6Var.S = i5;
                    tt6Var.T = 0L;
                    AlertDialog$Builder alertDialog$Builder6 = new AlertDialog$Builder(tt6Var.getContext());
                    alertDialog$Builder6.a.V = on6.M0(2131745084, null);
                    if (g31.a) {
                        i7 = 2131751598;
                    } else {
                        i7 = 2131751590;
                    }
                    alertDialog$Builder6.e(new String[]{on6.M0(i7, null), on6.M0(2131751572, null)}, new i40(tt6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i25 > 1) {
                    Toast makeText = Toast.makeText(context5, on6.G(5 - i25, "DebugMenuLoginToast", new Object[0]), 0);
                    tt6Var.U = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 14:
                ug7 ug7Var = (ug7) this.c;
                ej7 ej7Var = ((cj7) this.b).d;
                if (!ej7Var.k0(ug7Var)) {
                    ej7Var.getOrCreateStoryViewer().J(ej7Var.getParentActivity(), ug7Var.l, dob.a(ej7Var.f));
                    return;
                }
                return;
            case 15:
                ((pz7) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 16:
                h11 h11Var = (h11) this.c;
                if (!((i78) this.b).f2) {
                    h11Var.run();
                    return;
                }
                return;
            case 17:
                q88 q88Var = (q88) this.b;
                yvc yvcVar = (yvc) this.c;
                f71 f71Var = q88Var.p1;
                if (f71Var.h0 && !f71Var.U) {
                    cm.w1(q88Var.m1);
                    yvcVar.a(Long.valueOf(q88Var.r1));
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
                    i9 = j6c.f6;
                } else {
                    i9 = j6c.B6;
                }
                m7c.s(imageView2, i9, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 19:
                ((p) this.b).v0(view, (String) this.c);
                return;
            case 20:
                xl8 xl8Var = (xl8) this.b;
                ((bub) xl8Var.u1).h(new m09(xl8Var.n0.f, 14, false));
                ((jz0) this.c).dismiss();
                return;
            case 21:
                xl8 xl8Var2 = (xl8) this.b;
                uob uobVar = (uob) this.c;
                kub kubVar = xl8Var2.n0;
                if (uobVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i26 = (uobVar.b.longValue() > 0L ? 1 : (uobVar.b.longValue() == 0L ? 0 : -1));
                    Long l = uobVar.b;
                    if (i26 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (uobVar.e && (num = uobVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        kubVar.L(new zw1(bundle4));
                        return;
                    }
                    kubVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                w41 Q = new d51(xl8Var2.G0, xl8Var2.f0).Q(2131624012, 36, on6.M0(2131744185, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 22:
                xl8 xl8Var3 = ((sl8) this.b).x;
                h44 alert = ((spb) this.c).getAlert();
                if (alert != null && (tl8Var = xl8Var3.u1) != null) {
                    ((bub) tl8Var).h(alert);
                    xl8Var3.X0.a();
                    return;
                }
                return;
            case 23:
                an8 an8Var = (an8) this.b;
                f6c f6cVar = (f6c) this.c;
                ArrayList arrayList = an8Var.E1;
                ArrayList arrayList2 = an8Var.F1;
                e eVar4 = an8Var.r1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = an8Var.G1;
                if (an8Var.C1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(an8Var.getContext());
                    alertDialog$Builder7.a.V = on6.M0(2131754437, null);
                    alertDialog$Builder7.g(on6.M0(2131752564, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{on6.M0(2131751676, null), on6.M0(2131754368, null)}, new wm8(an8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                    j = 0;
                } else {
                    j = 0;
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", gz2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        bm bmVar = (bm) arrayList2.get(size);
                        boolean z6 = bmVar.d;
                        int i27 = i12;
                        ?? r9 = bmVar.a;
                        if (z6) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = bmVar.c(z3);
                            }
                            for (int i28 = z3; i28 < r9.size(); i28++) {
                                sb.insert(lastIndexOf2, ((String) r9.get(i28)) + "\n");
                            }
                        }
                        size--;
                        i12 = i27;
                        z3 = false;
                    }
                    i10 = i12;
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        bm bmVar2 = (bm) arrayList.get(size2);
                        boolean z7 = bmVar2.d;
                        ArrayList arrayList3 = bmVar2.a;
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
                boolean z8 = eVar4 instanceof zw1;
                if (z8) {
                    zw1 zw1Var = (zw1) eVar4;
                    if (zw1Var.a8()) {
                        ek.I(an8Var.getContext(), zw1Var.a(), new qm8(an8Var), f6cVar);
                        return;
                    }
                }
                if (z8) {
                    j2 = ((zw1) eVar4).a();
                } else {
                    j2 = j;
                }
                ek.X(an8Var.a, j2, i10, new hi7(an8Var, (byte) 14));
                return;
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                y56 y56Var2 = (y56) this.c;
                Drawable[] drawableArr = PhotoViewer.i9;
                if (photoViewer.V4 != null) {
                    y56Var2.v();
                    e eVar5 = photoViewer.o4;
                    if (eVar5 instanceof zw1) {
                        ((zw1) eVar5).ca(photoViewer.V4, false, true);
                    }
                    l21.t(photoViewer.I, Uri.parse(photoViewer.V4.T0), true, false, false, null, null, false, ep7.s1(photoViewer.X).q4.K2.f, false, false);
                    return;
                }
                return;
            case 25:
                a(view);
                return;
            case 26:
                y92.u0((zw1) this.c, 41026, new hi7((lw8) this.b, (byte) 15), null);
                return;
            case 27:
                ((y56) this.b).N((y56) this.c);
                return;
            case 28:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.M0.run();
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
                ee eeVar = new ee(3, null, privacySettingsActivity.getParentActivity());
                eeVar.m0 = false;
                eeVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i11;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new nh8(privacySettingsActivity, eeVar, setaccountttl, (byte) 4));
                return;
            default:
                q39 q39Var = (q39) this.b;
                bi9 bi9Var2 = (bi9) this.c;
                boolean z9 = q39Var.w;
                q39Var.w = !z9;
                if (!z9) {
                    bi9Var2.I(36);
                    bi9Var2.L(69);
                } else {
                    bi9Var2.I(69);
                    bi9Var2.L(99);
                }
                bi9Var2.start();
                return;
        }
    }
}
