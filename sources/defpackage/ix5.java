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
public final class ix5 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ix5(Object obj, Object obj2, byte b) {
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
                if (obj instanceof hu6) {
                    hu6 hu6Var = (hu6) obj;
                    if (!hu6Var.b || hu6Var.d()) {
                        hu6Var.z = Boolean.valueOf(!hu6Var.c());
                        photoViewer.k1.setPhotoState(hu6Var.c());
                        boolean c = hu6Var.c();
                        yl5 yl5Var = photoViewer.l1;
                        if (yl5Var != null) {
                            yl5Var.f(true);
                            photoViewer.l1 = null;
                        }
                        if (photoViewer.F != null) {
                            photoViewer.l1 = new yl5(photoViewer.F, 3);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                            if (c) {
                                i = 2131746927;
                            } else {
                                i = 2131746926;
                            }
                            SpannableStringBuilder append = spannableStringBuilder.append((CharSequence) kh6.M0(i, null));
                            if (c) {
                                i2 = 2131231875;
                            } else {
                                i2 = 2131231877;
                            }
                            append.setSpan(new wo2(i2, 0), 0, 1, 33);
                            photoViewer.l1.u(append);
                            photoViewer.f0.addView(photoViewer.l1, k1f.d(-1, 100.0f, 87, 0.0f, 0.0f, 0.0f, 48.0f));
                            photoViewer.l1.setTranslationY(photoViewer.Q0.getTranslationY());
                            photoViewer.l1.p(0.0f, (photoViewer.k1.getWidth() / 2.0f) + photoViewer.k1.getX() + photoViewer.I0.getX());
                            yl5 yl5Var2 = photoViewer.l1;
                            yl5Var2.r0 = new oh(yl5Var2, (byte) 6);
                            yl5Var2.d = 3500L;
                            yl5Var2.w();
                        }
                        bna.c1 = hu6Var.c();
                        a.b.getSharedPreferences("mainconfig", 0).edit().putBoolean("photoHighQualityDefault", bna.c1).apply();
                        return;
                    }
                }
            }
            if (photoViewer.k1.getTag() == null) {
                if (photoViewer.r8) {
                    z5c z5cVar = photoViewer.n1;
                    z5c z5cVar2 = z5cVar;
                    if (z5cVar == null) {
                        zk8 zk8Var = photoViewer.f0;
                        ?? textView = new TextView(activity);
                        textView.d = new psb(textView, (byte) 13);
                        textView.setBackgroundDrawable(nwb.b0(bm.M(3.0f), -871296751));
                        textView.setTextColor(-1);
                        textView.setTextSize(1, 14.0f);
                        textView.setPadding(bm.M(8.0f), bm.M(7.0f), bm.M(8.0f), bm.M(7.0f));
                        textView.setGravity(16);
                        zk8Var.addView((View) textView, k1f.d(-2, -2.0f, 51, 5.0f, 0.0f, 5.0f, 3.0f));
                        textView.setVisibility(8);
                        photoViewer.n1 = textView;
                        z5cVar2 = textView;
                    }
                    z5cVar2.setText(kh6.M0(2131743171, "VideoQualityIsTooLow"));
                    z5c z5cVar3 = photoViewer.n1;
                    anc ancVar = photoViewer.k1;
                    psb psbVar = z5cVar3.d;
                    if (ancVar != null) {
                        z5cVar3.a = ancVar;
                        z5cVar3.a();
                        z5cVar3.c = true;
                        bm.r(psbVar);
                        bm.g3(psbVar, 2000L);
                        ViewPropertyAnimator viewPropertyAnimator = z5cVar3.b;
                        if (viewPropertyAnimator != null) {
                            viewPropertyAnimator.setListener(null);
                            z5cVar3.b.cancel();
                            z5cVar3.b = null;
                        }
                        if (z5cVar3.getVisibility() != 0) {
                            z5cVar3.setAlpha(0.0f);
                            z5cVar3.setVisibility(0);
                            ViewPropertyAnimator listener = z5cVar3.animate().setDuration(300L).alpha(1.0f).setListener(null);
                            z5cVar3.b = listener;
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
        mwb P0;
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
        ee8 ee8Var;
        StringBuilder sb;
        long j;
        long j2;
        int i9;
        boolean z2 = false;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                mx5 mx5Var = (mx5) this.b;
                la9 la9Var = (la9) this.c;
                if (!bm3.F4) {
                    bm3.F4 = true;
                    boolean o = nwb.I.o();
                    boolean z4 = !o;
                    if (!o) {
                        P0 = nwb.P0("Night");
                    } else {
                        P0 = nwb.P0("Blue");
                    }
                    nwb.o = 0;
                    nwb.w1();
                    nwb.A();
                    ia9 ia9Var = mx5Var.w;
                    if (!o) {
                        i = ia9Var.e[0] - 1;
                    } else {
                        i = 0;
                    }
                    ia9Var.L(i);
                    la9Var.d();
                    la9Var.getLocationInWindow(r1);
                    int[] iArr = {(la9Var.getMeasuredWidth() / 2) + iArr[0], (la9Var.getMeasuredHeight() / 2) + iArr[1]};
                    dv7.e().k(276, P0, Boolean.FALSE, iArr, -1, Boolean.valueOf(z4), la9Var);
                    if (!o) {
                        i2 = 2131754746;
                    } else {
                        i2 = 2131754745;
                    }
                    la9Var.setContentDescription(kh6.M0(i2, null));
                    return;
                }
                return;
            case 1:
                wz5 wz5Var = (wz5) this.b;
                ((fj3) this.c).run();
                if (wz5Var.Q) {
                    wz5Var.v();
                    return;
                }
                return;
            case 2:
                ((wz5) this.b).v();
                ((vv6) this.c).run();
                return;
            case 3:
                r16 r16Var = (r16) this.b;
                p16 p16Var = (p16) this.c;
                TLRPC.InputPeer j1 = xi7.s1(r16Var.a).j1(pa7.C1(r16Var.s1));
                if (r16Var.r1 == 2) {
                    if (r16Var.s1 != r16Var.t1) {
                        if (r16Var.o1.size() <= 1) {
                            z3 = false;
                        }
                        p16Var.a(j1, z3, false, false);
                    }
                } else {
                    r16Var.u1 = j1;
                }
                r16Var.dismiss();
                return;
            case 4:
                e36 e36Var = (e36) this.b;
                e eVar = (e) this.c;
                e36Var.R.dismiss();
                if (e36Var.g0.isEmpty()) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("onlySelect", true);
                    bundle.putBoolean("checkCanWrite", false);
                    int i10 = e36Var.d0;
                    if (i10 == 1) {
                        bundle.putInt("dialogsType", 6);
                    } else if (i10 == 2) {
                        bundle.putInt("dialogsType", 5);
                    } else {
                        bundle.putInt("dialogsType", 4);
                    }
                    bundle.putBoolean("allowGlobalSearch", false);
                    bm3 bm3Var = new bm3(bundle);
                    bm3Var.E2 = new g64(e36Var, bm3Var, (byte) 9);
                    eVar.presentFragment(bm3Var);
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putInt("type", e36Var.d0);
                m71 m71Var = new m71(bundle2);
                m71Var.d = e36Var.g0;
                m71Var.Z();
                eVar.presentFragment(m71Var);
                return;
            case 5:
                u46[] u46VarArr = (u46[]) this.c;
                String str = LaunchActivity.C1;
                Integer num2 = (Integer) view.getTag();
                ((hh6[]) this.b)[0] = ((u46) view).getCurrentLocale();
                for (int i11 = 0; i11 < 2; i11++) {
                    u46 u46Var = u46VarArr[i11];
                    if (i11 == num2.intValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    u46Var.a.a(z, true);
                }
                return;
            case 6:
                fa6 fa6Var = (fa6) this.b;
                Context context = (Context) this.c;
                e eVar2 = fa6Var.B2;
                int i12 = fa6Var.Y1;
                if (i12 != 11 && i12 != 34) {
                    if (i12 != 19 && i12 != 32 && !fa6Var.e1()) {
                        if (i12 != 18 && i12 != 20 && i12 != 24 && i12 != 25 && i12 != 26 && i12 != 29 && i12 != 22 && i12 != 23 && i12 != 21 && i12 != 27 && i12 != 28 && i12 != 30 && i12 != 35) {
                            if (!njc.h(fa6Var.a).p() && !xi7.s1(fa6Var.a).N3() && !fa6Var.E2) {
                                if (eVar2 != null) {
                                    if (eVar2.getVisibleDialog() != null) {
                                        eVar2.getVisibleDialog().dismiss();
                                    }
                                    eVar2.presentFragment(new PremiumPreviewFragment(0, fa6.g1(i12)));
                                    fa6Var.dismiss();
                                    return;
                                }
                                return;
                            }
                            fa6Var.dismiss();
                            return;
                        }
                        bm.g(fa6Var.W0());
                        fa6Var.dismiss();
                        return;
                    }
                    hi1 hi1Var = fa6Var.T1;
                    if (hi1Var.b) {
                        if (njc.h(fa6Var.a).p() && wo0.k()) {
                            go0.i(fa6Var.R1, fa6Var);
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, fa6Var.H0, context);
                        alertDialog$Builder.a.S = kh6.M0(2131746700, null);
                        if (fa6Var.d1()) {
                            i3 = 2131746698;
                        } else {
                            i3 = 2131746699;
                        }
                        alertDialog$Builder.a.U = bm.V2(kh6.M0(i3, null));
                        alertDialog$Builder.j(kh6.M0(2131752110, null), new q96(fa6Var, (byte) 0));
                        alertDialog$Builder.g(kh6.M0(2131752563, null), new pb5((byte) 20));
                        alertDialog$Builder.o();
                        return;
                    } else if (hi1Var.a) {
                        if (hi1Var.c == 0) {
                            if (hi1Var.e && wo0.k()) {
                                fa6Var.W1 = true;
                                fa6Var.o2.e0 = false;
                                e eVar3 = fa6Var.n1;
                                hi1 hi1Var2 = fa6Var.T1;
                                od9 od9Var = new od9(eVar3, hi1Var2.h, hi1Var2.k);
                                od9Var.show();
                                od9Var.G0 = new o1(fa6Var, (byte) 25);
                                return;
                            }
                            fa6Var.U0();
                            return;
                        }
                        ?? frameLayout = new FrameLayout(fa6Var.getContext());
                        lf0 lf0Var = new lf0(fa6Var.getContext());
                        lf0Var.setRoundRadius(bm.M(30.0f));
                        frameLayout.addView(lf0Var, k1f.c(60.0f, 60));
                        frameLayout.setClipChildren(false);
                        Paint paint = new Paint(1);
                        paint.setColor(nwb.x0(null, nwb.h5, false));
                        frameLayout.addView(new u96(fa6Var.getContext(), paint, fa6Var.getContext().getDrawable(2131231132)), k1f.d(28, 28.0f, 0, 34.0f, 34.0f, 0.0f, 0.0f));
                        ImageView imageView = new ImageView(fa6Var.getContext());
                        imageView.setImageResource(2131232066);
                        lxb.s(imageView, nwb.m6, null, PorterDuff.Mode.SRC_ATOP);
                        frameLayout.addView(imageView, k1f.e(24, 24, 17));
                        lf0 lf0Var2 = new lf0(fa6Var.getContext());
                        lf0Var2.setRoundRadius(bm.M(30.0f));
                        frameLayout.addView(lf0Var2, k1f.d(60, 60.0f, 0, 96.0f, 0.0f, 0.0f, 0.0f));
                        ?? frameLayout2 = new FrameLayout(fa6Var.getContext());
                        frameLayout2.addView(frameLayout, k1f.e(-2, 60, 1));
                        frameLayout2.setClipChildren(false);
                        TextView textView = new TextView(context);
                        textView.setLetterSpacing(0.025f);
                        lxb.X(textView, nwb.j5, null);
                        textView.setTextSize(1, 16.0f);
                        frameLayout2.addView(textView, k1f.t(-1, -2, 0, 24, 80, 24, 0));
                        zc0 zc0Var = new zc0((iwb) null);
                        TLRPC.Chat M0 = xi7.s1(fa6Var.a).M0(Long.valueOf(-fa6Var.T1.c));
                        zc0Var.p(M0);
                        lf0Var.g(M0, zc0Var);
                        zc0 zc0Var2 = new zc0((iwb) null);
                        TLRPC.Chat M02 = xi7.s1(fa6Var.a).M0(Long.valueOf(-fa6Var.R1));
                        zc0Var2.p(M02);
                        lf0Var2.g(M02, zc0Var2);
                        ?? alertDialog$Builder2 = new AlertDialog$Builder(context);
                        alertDialog$Builder2.n(frameLayout2);
                        op9.r("ReplaceBoostChannelDescription", null, 2131745934, new Object[]{M0.title, M02.title}, textView);
                        alertDialog$Builder2.j(kh6.M0(2131745936, null), new q96(fa6Var, (byte) 1));
                        alertDialog$Builder2.g(kh6.M0(2131752563, null), new pb5((byte) 21));
                        alertDialog$Builder2.o();
                        return;
                    } else {
                        int i13 = hi1Var.f;
                        if (i13 != 0) {
                            go0.g(i13);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 7:
                dk.x((Context) this.c, kh6.M0(2131750835, null), kh6.M0(2131745174, null), -1L, new fb6((pb6) this.b, (byte) 0));
                return;
            case 8:
                int i14 = 8;
                pb6 pb6Var = (pb6) this.b;
                Runnable[] runnableArr = (Runnable[]) this.c;
                if (pb6Var.e == null) {
                    mb6 mb6Var = pb6Var.f;
                    if (mb6Var.e.h) {
                        int i15 = -pb6Var.N;
                        pb6Var.N = i15;
                        bm.D3(i15, mb6Var, null);
                        return;
                    }
                    ktb ktbVar = (ktb) view;
                    Switch r4 = ktbVar.e;
                    ktbVar.setChecked(!r4.h);
                    nb6 nb6Var = pb6Var.r;
                    if (r4.h) {
                        i14 = 0;
                    }
                    nb6Var.setVisibility(i14);
                    bm.r(runnableArr[0]);
                    boolean z5 = r4.h;
                    mb6 mb6Var2 = pb6Var.f;
                    if (z5) {
                        mb6Var2.setChecked(false);
                        pb6Var.f.setCheckBoxIcon(2131232539);
                        pb6Var.h.setText(kh6.M0(2131754186, null));
                        ib6 ib6Var = new ib6(pb6Var, (byte) 1);
                        runnableArr[0] = ib6Var;
                        bm.g3(ib6Var, 60L);
                        return;
                    }
                    mb6Var2.setCheckBoxIcon(0);
                    pb6Var.h.setText(kh6.M0(2131754187, null));
                    ib6 ib6Var2 = new ib6(pb6Var, (byte) 2);
                    runnableArr[0] = ib6Var2;
                    bm.f3(ib6Var2);
                    return;
                }
                return;
            case 9:
                qi6 qi6Var = (qi6) this.b;
                qi6Var.B0((li6) this.c);
                ki6 ki6Var = qi6Var.P0;
                if (ki6Var != null) {
                    ki6Var.dismiss();
                    return;
                }
                return;
            case 10:
                al6 al6Var = (al6) this.b;
                Context context2 = (Context) this.c;
                String string = al6Var.E.getString("emailPattern");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int indexOf = string.indexOf(42);
                int lastIndexOf = string.lastIndexOf(42);
                if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
                    ?? obj = new Object();
                    obj.a |= 256;
                    obj.b = indexOf;
                    int i16 = lastIndexOf + 1;
                    obj.c = i16;
                    spannableStringBuilder.setSpan(new gvb(obj, 0), indexOf, i16, 0);
                }
                AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(context2);
                alertDialog$Builder3.a.S = kh6.M0(2131748463, null);
                SpannableStringBuilder V2 = bm.V2(kh6.M0(2131748467, null));
                int i17 = al6Var.H;
                int i18 = i17 / 86400;
                int i19 = i17 % 86400;
                int i20 = i19 / 3600;
                int i21 = (i19 % 3600) / 60;
                if (i18 == 0 && i20 == 0) {
                    i21 = Math.max(1, i21);
                }
                if (i18 != 0 && i20 != 0) {
                    c = 0;
                    a0 = kh6.a0(null, null, 2131748470, kh6.G(i18, "Days", new Object[0]), kh6.G(i20, "Hours", new Object[0]));
                } else {
                    c = 0;
                    if (i20 != 0 && i21 != 0) {
                        a0 = kh6.a0(null, null, 2131748470, kh6.G(i20, "Hours", new Object[0]), kh6.G(i21, "Minutes", new Object[0]));
                    } else if (i18 != 0) {
                        a0 = kh6.a0(null, null, 2131748469, kh6.G(i18, "Days", new Object[0]));
                    } else if (i20 != 0) {
                        a0 = kh6.a0(null, null, 2131748469, kh6.G(i18, "Hours", new Object[0]));
                    } else {
                        a0 = kh6.a0(null, null, 2131748469, kh6.G(i21, "Minutes", new Object[0]));
                    }
                }
                CharSequence[] charSequenceArr = new CharSequence[2];
                charSequenceArr[c] = spannableStringBuilder;
                charSequenceArr[1] = a0;
                alertDialog$Builder3.a.U = bm.n0(V2, charSequenceArr);
                alertDialog$Builder3.j(kh6.M0(2131748471, null), new c35(al6Var, (byte) 27));
                alertDialog$Builder3.g(kh6.M0(2131752563, null), null);
                alertDialog$Builder3.o();
                return;
            case 11:
                il6 il6Var = (il6) this.b;
                Context context3 = (Context) this.c;
                nn6 nn6Var = il6Var.E;
                if (nn6Var.W.getTag() == null) {
                    if (il6Var.n.has_recovery) {
                        nn6Var.B1(0, true);
                        ConnectionsManager.getInstance(nn6.y0(nn6Var)).sendRequest(new TLRPC.TL_auth_requestPasswordRecovery(), new gl6(il6Var, (byte) 1), 10);
                        return;
                    }
                    bm.w1(il6Var.a);
                    AlertDialog$Builder alertDialog$Builder4 = new AlertDialog$Builder(context3);
                    alertDialog$Builder4.a.S = kh6.M0(2131745734, null);
                    alertDialog$Builder4.a.U = kh6.M0(2131745736, null);
                    alertDialog$Builder4.j(kh6.M0(2131751999, null), null);
                    alertDialog$Builder4.g(kh6.M0(2131745780, null), new c35(il6Var, (byte) 28));
                    alertDialog$Builder4.o();
                    return;
                }
                return;
            case 12:
                rm6 rm6Var = (rm6) this.b;
                Context context4 = (Context) this.c;
                Bundle bundle3 = rm6Var.r0;
                if (bundle3 != null && (tL_auth_sentCode = rm6Var.s0) != null) {
                    rm6Var.v0.q1(bundle3, tL_auth_sentCode, true);
                    return;
                } else if (!rm6Var.g0) {
                    pm6 pm6Var = rm6Var.w;
                    if ((pm6Var == null || pm6Var.getVisibility() == 8) && !rm6Var.l0) {
                        if (rm6Var.j0 == 0) {
                            TLRPC.TL_auth_reportMissingCode tL_auth_reportMissingCode = new TLRPC.TL_auth_reportMissingCode();
                            tL_auth_reportMissingCode.phone_number = rm6Var.d;
                            tL_auth_reportMissingCode.phone_code_hash = rm6Var.c;
                            tL_auth_reportMissingCode.mnc = "";
                            try {
                                String networkOperator = ((TelephonyManager) a.b.getSystemService("phone")).getNetworkOperator();
                                if (!TextUtils.isEmpty(networkOperator)) {
                                    networkOperator.substring(0, 3);
                                    tL_auth_reportMissingCode.mnc = networkOperator.substring(3);
                                }
                            } catch (Exception e) {
                                mf4.g(e, true);
                            }
                            rm6Var.v0.getConnectionsManager().sendRequest(tL_auth_reportMissingCode, null, 8);
                            AlertDialog$Builder alertDialog$Builder5 = new AlertDialog$Builder(context4);
                            alertDialog$Builder5.a.S = kh6.M0(2131745734, null);
                            alertDialog$Builder5.a.U = bm.V2(kh6.a0(null, null, 2131751403, rm6Var.b));
                            alertDialog$Builder5.h(kh6.M0(2131751404, null), new g64(rm6Var, context4, (byte) 26));
                            alertDialog$Builder5.j(kh6.M0(2131751999, null), null);
                            alertDialog$Builder5.g(kh6.M0(2131751406, null), new gm6(rm6Var, (byte) 1));
                            alertDialog$Builder5.o();
                            return;
                        } else if (rm6Var.v0.W.getTag() == null) {
                            rm6Var.v();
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
                    alertDialog$Builder6.a.S = kh6.M0(2131745150, null);
                    if (o21.a) {
                        i6 = 2131751597;
                    } else {
                        i6 = 2131751589;
                    }
                    alertDialog$Builder6.e(new String[]{kh6.M0(i6, null), kh6.M0(2131751571, null)}, new z30(mn6Var, (byte) 2));
                    alertDialog$Builder6.o();
                    return;
                } else if (i23 > 1) {
                    Toast makeText = Toast.makeText(context5, kh6.G(5 - i23, "DebugMenuLoginToast", new Object[0]), 0);
                    mn6Var.R = makeText;
                    makeText.show();
                    return;
                } else {
                    return;
                }
            case 14:
                pa7 pa7Var = (pa7) this.c;
                zc7 zc7Var = ((xc7) this.b).d;
                if (!zc7Var.d0(pa7Var)) {
                    zc7Var.getOrCreateStoryViewer().J(zc7Var.getParentActivity(), pa7Var.l, zeb.a(zc7Var.f));
                    return;
                }
                return;
            case 15:
                ((zs7) this.b).finishPreviewFragment();
                ((Runnable) this.c).run();
                return;
            case 16:
                r01 r01Var = (r01) this.c;
                if (!((f08) this.b).c2) {
                    r01Var.run();
                    return;
                }
                return;
            case 17:
                h18 h18Var = (h18) this.b;
                glc glcVar = (glc) this.c;
                l61 l61Var = h18Var.m1;
                if (l61Var.e0 && !l61Var.R) {
                    bm.w1(h18Var.j1);
                    glcVar.a(Long.valueOf(h18Var.o1));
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
                    i8 = nwb.l6;
                } else {
                    i8 = nwb.H6;
                }
                lxb.s(imageView2, i8, null, PorterDuff.Mode.SRC_ATOP);
                return;
            case 19:
                ((p) this.b).o0(view, (String) this.c);
                return;
            case 20:
                ie8 ie8Var = (ie8) this.b;
                ((qkb) ie8Var.q1).h(new ys8(ie8Var.j0.f, 14, false));
                ((vy0) this.c).dismiss();
                return;
            case 21:
                ie8 ie8Var2 = (ie8) this.b;
                pfb pfbVar = (pfb) this.c;
                zkb zkbVar = ie8Var2.j0;
                if (pfbVar.b != null) {
                    Bundle bundle4 = new Bundle();
                    int i24 = (pfbVar.b.longValue() > 0L ? 1 : (pfbVar.b.longValue() == 0L ? 0 : -1));
                    Long l = pfbVar.b;
                    if (i24 >= 0) {
                        bundle4.putLong("user_id", l.longValue());
                    } else {
                        bundle4.putLong("chat_id", -l.longValue());
                    }
                    if (pfbVar.e && (num = pfbVar.d) != null) {
                        bundle4.putInt("message_id", num.intValue());
                        zkbVar.L(new kw1(bundle4));
                        return;
                    }
                    zkbVar.L(new ProfileActivity(bundle4, null));
                    return;
                }
                e41 Q = new m41(ie8Var2.C0, ie8Var2.b0).Q(2131624012, 36, kh6.M0(2131744251, null));
                Q.a = 3;
                Q.k(true);
                return;
            case 22:
                ie8 ie8Var3 = ((de8) this.b).x;
                y04 alert = ((hgb) this.c).getAlert();
                if (alert != null && (ee8Var = ie8Var3.q1) != null) {
                    ((qkb) ee8Var).h(alert);
                    ie8Var3.T0.a();
                    return;
                }
                return;
            case 23:
                lf8 lf8Var = (lf8) this.b;
                iwb iwbVar = (iwb) this.c;
                ArrayList arrayList = lf8Var.B1;
                ArrayList arrayList2 = lf8Var.C1;
                e eVar4 = lf8Var.o1;
                TLRPC.TL_userContact_old2 tL_userContact_old2 = lf8Var.D1;
                if (lf8Var.z1) {
                    AlertDialog$Builder alertDialog$Builder7 = new AlertDialog$Builder(lf8Var.getContext());
                    alertDialog$Builder7.a.S = kh6.M0(2131754437, null);
                    alertDialog$Builder7.g(kh6.M0(2131752563, null), null);
                    alertDialog$Builder7.e(new CharSequence[]{kh6.M0(2131751675, null), kh6.M0(2131754368, null)}, new hf8(lf8Var));
                    alertDialog$Builder7.o();
                    return;
                }
                if (!tL_userContact_old2.restriction_reason.isEmpty()) {
                    sb = new StringBuilder(tL_userContact_old2.restriction_reason.get(0).text);
                } else {
                    sb = new StringBuilder(String.format(Locale.US, "BEGIN:VCARD\nVERSION:3.0\nFN:%1$s\nEND:VCARD", sx2.m(0, tL_userContact_old2.first_name, tL_userContact_old2.last_name)));
                }
                int lastIndexOf2 = sb.lastIndexOf("END:VCARD");
                if (lastIndexOf2 >= 0) {
                    tL_userContact_old2.phone = null;
                    int size = arrayList2.size() - 1;
                    while (size >= 0) {
                        am amVar = (am) arrayList2.get(size);
                        boolean z6 = amVar.d;
                        ?? r6 = amVar.a;
                        if (z6) {
                            if (tL_userContact_old2.phone == null) {
                                tL_userContact_old2.phone = amVar.c(z2);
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
                    j = 0;
                }
                boolean z8 = eVar4 instanceof kw1;
                if (z8) {
                    kw1 kw1Var = (kw1) eVar4;
                    if (kw1Var.W7()) {
                        dk.I(lf8Var.getContext(), kw1Var.a(), new bf8(lf8Var), iwbVar);
                        return;
                    }
                }
                if (z8) {
                    j2 = ((kw1) eVar4).a();
                } else {
                    j2 = j;
                }
                dk.X(lf8Var.a, j2, 1, new io7(lf8Var, (byte) 13));
                return;
            case 24:
                PhotoViewer photoViewer = (PhotoViewer) this.b;
                wz5 wz5Var2 = (wz5) this.c;
                Drawable[] drawableArr = PhotoViewer.f9;
                if (photoViewer.S4 != null) {
                    wz5Var2.v();
                    e eVar5 = photoViewer.l4;
                    if (eVar5 instanceof kw1) {
                        ((kw1) eVar5).Y9(photoViewer.S4, false, true);
                    }
                    v11.t(photoViewer.F, Uri.parse(photoViewer.S4.T0), true, false, false, null, null, false, xi7.s1(photoViewer.U).n4.L2.f, false, false);
                    return;
                }
                return;
            case 25:
                a(view);
                return;
            case 26:
                x82.u0((kw1) this.c, 41026, new io7((yo8) this.b, (byte) 14), null);
                return;
            case 27:
                ((wz5) this.b).N((wz5) this.c);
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
                de deVar = new de(3, null, privacySettingsActivity.getParentActivity());
                deVar.j0 = false;
                deVar.show();
                TL_account.setAccountTTL setaccountttl = new TL_account.setAccountTTL();
                TLRPC.TL_accountDaysTTL tL_accountDaysTTL = new TLRPC.TL_accountDaysTTL();
                setaccountttl.ttl = tL_accountDaysTTL;
                tL_accountDaysTTL.days = i9;
                privacySettingsActivity.getConnectionsManager().sendRequest(setaccountttl, new ov8(privacySettingsActivity, deVar, setaccountttl, (byte) 1));
                return;
            default:
                bw8 bw8Var = (bw8) this.b;
                ia9 ia9Var2 = (ia9) this.c;
                boolean z9 = bw8Var.w;
                bw8Var.w = !z9;
                if (!z9) {
                    ia9Var2.I(36);
                    ia9Var2.L(69);
                } else {
                    ia9Var2.I(69);
                    ia9Var2.L(99);
                }
                ia9Var2.start();
                return;
        }
    }
}
