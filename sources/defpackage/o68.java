package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public abstract class o68 {
    public static d01 a;

    public static x51 a() {
        Context context;
        Context context2;
        e T = LaunchActivity.T();
        HashSet hashSet = nz0.e1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            nz0 nz0Var = null;
            while (it.hasNext()) {
                nz0 nz0Var2 = (nz0) it.next();
                if (nz0Var2.d1) {
                    nz0Var = nz0Var2;
                }
            }
            if (nz0Var != null) {
                if (T != null && T.getParentActivity() != null) {
                    context2 = T.getParentActivity();
                } else {
                    context2 = LaunchActivity.N1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new x51(j41.a(context2), null);
            }
        }
        HashSet hashSet2 = o.g1;
        if (!hashSet2.isEmpty()) {
            Iterator it2 = hashSet2.iterator();
            o oVar = null;
            while (it2.hasNext()) {
                o oVar2 = (o) it2.next();
                if (oVar2.Z) {
                    oVar = oVar2;
                }
            }
            if (oVar != null) {
                if (T != null && T.getParentActivity() != null) {
                    context = T.getParentActivity();
                } else {
                    context = LaunchActivity.N1;
                    if (context == null) {
                        context = a.b;
                    }
                }
                return new x51(j41.a(context), null);
            }
        }
        if (T != null && T.getLastSheet() != null && T.getLastSheet().j() != null) {
            return T.getLastSheet().j();
        }
        return x51.b0(T);
    }

    public static void b(boolean z, int i, jad jadVar, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, hy0 hy0Var) {
        final Context context;
        krd krdVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        lod lodVar;
        String str4;
        z71 z71Var;
        z71 z71Var2;
        ArrayList arrayList;
        e T;
        String str5;
        e T2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (hy0Var == null || (!TextUtils.isEmpty(jadVar.in_app_origin) && TextUtils.equals(hy0Var.getOriginHost(), jadVar.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (hy0Var != null) {
                        hy0Var.v("oauth_result_confirmed", hy0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e T3 = LaunchActivity.T();
                    if (T3 != null) {
                        g31.w(T3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : qo6.M0(2131743274, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, qo6.M0(2131753081, null), an.Q2(ord.v0(null, ord.pj, false), qo6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753080 : 2131753082, str5))).j();
                }
                if (hy0Var != null) {
                    hy0Var.v("oauth_result_confirmed", hy0.x(null, "result_url"));
                } else if (z && (T2 = LaunchActivity.T()) != null && (context2 = T2.getContext()) != null) {
                    an.i3(new cj1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (hy0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(jadVar.url)) {
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    dl.n0(T4, jadVar.url, false, urlAuthResult2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (T = LaunchActivity.T()) != null) {
                dl.n0(T, str, false, urlAuthResult2 == null);
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e T5 = LaunchActivity.T();
            if (T5 == null || (context = T5.getContext()) == null) {
                return;
            }
            krd resourceProvider = T5.getResourceProvider();
            d01 h = de9.h(1, T5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.Q = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (mfe.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new sv7((byte) 3));
            boolean z6 = jadVar.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = an.M(14.0f);
            int i3 = ord.c5;
            Drawable Z = ord.Z(M, T5.getThemedColor(i3));
            msd M2 = qsd.M(i3);
            frameLayout3.setBackground(Z);
            qsd.j(frameLayout3, Z, M2, null, resourceProvider);
            vg0 vg0Var = new vg0(context);
            vg0Var.setRoundRadius(an.M(14.0f));
            vg0Var.getImageReceiver().E0 = true;
            je0 je0Var = new je0((krd) null);
            final int[] iArr = {i};
            TLRPC.User f = mfe.h(iArr[0]).f();
            je0Var.q(f);
            vg0Var.g(f, je0Var);
            frameLayout3.addView(vg0Var, tzg.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = ord.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            qsd.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230877);
            frameLayout3.addView(imageView, tzg.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, tzg.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(an.M(8.0f), an.M(4.0f), an.M(8.0f), 0);
            frameLayout.addView(frameLayout2, tzg.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            m6h.a(frameLayout2);
            if (arrayList3.size() <= 1 || jadVar.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = de9.j(context, 1);
            frameLayout.addView(j, tzg.e(-1, -1, 119));
            vg0 vg0Var2 = new vg0(context);
            vg0Var2.setRoundRadius(an.M(40.0f));
            je0 je0Var2 = new je0((krd) null);
            je0Var2.q(tL_urlAuthResultRequest2.bot);
            vg0Var2.g(tL_urlAuthResultRequest2.bot, je0Var2);
            j.addView(vg0Var2, tzg.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    krdVar = null;
                    str3 = qo6.M0(2131743274, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    krdVar = null;
                }
            } else {
                krdVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            int i5 = ord.d5;
            TextView b = c9h.b(context, 20.0f, i5, true, krdVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(an.R2(qo6.a0(null, null, 2131753068, str3), ord.xi, T5.getResourceProvider(), null, false));
            j.addView(b, tzg.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = c9h.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(an.X2(qo6.M0(z7 ? 2131753089 : z6 ? 2131753087 : 2131753069, null)));
            j.addView(b2, tzg.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = an.M(16.0f);
                int i6 = ord.X5;
                Drawable b0 = ord.b0(M3, T5.getThemedColor(i6));
                msd M4 = qsd.M(i6);
                linearLayout.setBackground(b0);
                qsd.j(linearLayout, b0, M4, null, resourceProvider);
                j.addView(linearLayout, tzg.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = de9.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232038);
                    qsd.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, tzg.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, tzg.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = c9h.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, tzg.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = c9h.b(context, 13.0f, ord.s6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, tzg.r(-1, -2, 55));
                    linearLayout.addView(j2, tzg.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = de9.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232044);
                    qsd.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, tzg.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, tzg.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = c9h.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, tzg.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = c9h.b(context, 13.0f, ord.s6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : qo6.a0(null, null, 2131753088, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, tzg.r(-1, -2, 55));
                    linearLayout.addView(j3, tzg.o(-1, -2));
                }
                TextView b7 = c9h.b(context, 14.0f, ord.s6, z4, r8);
                b7.setText(qo6.M0(2131753086, r8));
                j.addView(b7, tzg.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = an.M(16.0f);
                int i7 = ord.X5;
                InsetDrawable b02 = ord.b0(M5, T5.getThemedColor(i7));
                msd M6 = qsd.M(i7);
                frameLayout4.setBackground(b02);
                qsd.j(frameLayout4, b02, M6, null, resourceProvider);
                lod lodVar2 = new lod(context, T5.getResourceProvider());
                lodVar2.f(qo6.M0(2131753091, null), true, false);
                int themedColor = T5.getThemedColor(i7);
                int i8 = ord.c6;
                e4a X = ord.X(themedColor, T5.getThemedColor(i8), 16, 16);
                msd M7 = qsd.M(i7);
                msd M8 = qsd.M(i8);
                lodVar2.setBackground(X);
                qsd.j(lodVar2, X, M7, M8, resourceProvider);
                lodVar2.setOnClickListener(new pw6(lodVar2, (byte) 7));
                frameLayout4.addView(lodVar2, tzg.e(-1, -1, 119));
                j.addView(frameLayout4, tzg.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = c9h.b(context, 14.0f, ord.s6, false, null);
                b8.setText(qo6.a0(null, null, 2131753090, zfe.r(tL_urlAuthResultRequest2.bot)));
                j.addView(b8, tzg.t(-1, -2, 55, 22, 6, 22, 20));
                lodVar = lodVar2;
            } else {
                lodVar = null;
            }
            LinearLayout j4 = de9.j(context, 0);
            z71 z71Var3 = new z71(T5.getResourceProvider(), context, true);
            z71Var3.setRoundRadius(24);
            int i9 = ord.j7;
            z71Var3.setColor(T5.getThemedColor(i9));
            if (z71Var3.getBackground() != null) {
                Drawable background = z71Var3.getBackground();
                msd M9 = qsd.M(i9);
                z71Var3.setBackground(background);
                str4 = null;
                qsd.j(z71Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            z71Var3.setText(qo6.M0(2131751527, str4));
            j4.addView(z71Var3, tzg.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            z71 z71Var4 = new z71(T5.getResourceProvider(), context, true);
            z71Var4.setRoundRadius(24);
            z71Var4.setText(qo6.M0(2131753079, null));
            j4.addView(z71Var4, tzg.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            j.addView(j4, tzg.t(-1, -2, 7, 12, 12, 12, 8));
            h.A0 = new n68(z71Var4);
            boolean[] zArr = {false};
            d01[] d01VarArr = {null};
            k5c[] k5cVarArr = {null};
            h.q0(ord.U6);
            String[] strArr = {str2};
            lod lodVar3 = lodVar;
            l68 l68Var = new l68(iArr, z71Var4, z71Var3, jadVar, h, z, str, urlAuthResult2, strArr, z2, hy0Var, str6, resourceProvider);
            z71 z71Var5 = z71Var4;
            z71 z71Var6 = z71Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && mfe.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    z71Var = z71Var5;
                    z71Var2 = z71Var6;
                    if (mfe.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        l68Var.a(num);
                        break;
                    }
                    z71Var6 = z71Var2;
                    z71Var5 = z71Var;
                    arrayList3 = arrayList;
                }
            }
            z71Var = z71Var5;
            z71Var2 = z71Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new hj(h, frameLayout3, arrayList, iArr, l68Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final z71 z71Var7 = z71Var2;
            final z71 z71Var8 = z71Var;
            z71Var7.setOnClickListener(new ib3(z71Var8, jadVar, zArr2, h, z71Var7, hy0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final og ogVar = new og(tL_urlAuthResultRequest2, strArr, context, i, new m68(z71Var8, z71Var7, tL_urlAuthResultRequest2, k5cVarArr, jadVar, strArr, lodVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, hy0Var), T5, (byte) 8);
            final boolean z8 = z6;
            final boolean z9 = z3;
            z71Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!z71.this.U && !z71Var7.U) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                        final og ogVar2 = ogVar;
                        if (z10) {
                            TLRPC.User f2 = mfe.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T5.getResourceProvider(), context);
                            String M0 = qo6.M0(2131753075, null);
                            df dfVar = alertDialog$Builder.a;
                            dfVar.V = M0;
                            if (z8 && !z9) {
                                str7 = zfe.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            wn8 g = wn8.g();
                            dfVar.X = an.X2(qo6.a0(null, null, 2131753072, str7, g.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = qo6.M0(2131753073, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new ve() {
                                @Override
                                public final void o(df dfVar2, int i11) {
                                    byte b9 = r3;
                                    og ogVar3 = ogVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            ogVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            ogVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.j(qo6.M0(2131753074, null), new ve() {
                                @Override
                                public final void o(df dfVar2, int i11) {
                                    byte b9 = r3;
                                    og ogVar3 = ogVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            ogVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            ogVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.c(-2);
                            alertDialog$Builder.o();
                            return;
                        }
                        ogVar2.run();
                    }
                }
            });
            h.setOnDismissListener(new dx0(zArr, k5cVarArr, d01VarArr, new d01[1]));
            d01 d01Var = a;
            if (d01Var != null) {
                d01Var.dismiss();
                a = null;
            }
            vf5 vf5Var = new vf5(tL_urlAuthResultRequest2, h, d01VarArr, context, iArr, resourceProvider, zArr, k5cVarArr, ogVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new k68(context, strArr, jadVar, i, vf5Var, str6, resourceProvider), false, new wg6(zArr2, hy0Var, jadVar, i, (byte) 15), T5.getResourceProvider());
            } else {
                vf5Var.run();
            }
        }
    }

    public static d01 c(Context context, int i, ArrayList arrayList, String str, qhe qheVar, boolean z, Runnable runnable, krd krdVar) {
        int i2;
        int i3;
        wd1 wd1Var;
        int i4;
        d01[] d01VarArr = new d01[1];
        d01 h = de9.h(1, null, context, false);
        LinearLayout j = de9.j(context, 1);
        h.Q = j;
        TextView textView = new TextView(context);
        textView.setTypeface(an.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        qsd.X(textView, ord.A6, krdVar);
        j.addView(textView, tzg.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, an.M(19.0f), 0, an.M(19.0f));
        j.addView(linearLayout, tzg.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (mfe.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        vg0[] vg0VarArr = new vg0[arrayList.size()];
        boolean z2 = true;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            String str2 = (String) arrayList.get(i5);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = an.M(70.0f);
            int i6 = ord.A6;
            d01 d01Var = h;
            int i7 = i5;
            ShapeDrawable I = ord.I(M, ord.q1(0.05f, ord.u0(i6, krdVar)));
            msd K = qsd.K(0.05f, i6);
            frameLayout.setBackground(I);
            qsd.j(frameLayout, I, K, null, krdVar);
            l24 f = p24.f(str2);
            if (f == null) {
                wd1Var = new wd1(new eod(str2, 30.0f, an.o()), krdVar, false, (byte) 3);
                z2 = false;
            } else {
                wd1Var = f;
            }
            vg0 vg0Var = new vg0(context);
            vg0VarArr[i7] = vg0Var;
            vg0Var.getImageReceiver().d = i2;
            vg0Var.k(null, null, null, null, wd1Var, null);
            e38.i(vg0Var);
            frameLayout.addView(vg0Var, tzg.e(40, 40, 17));
            if (i7 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, tzg.t(70, 70, 16, i4, 0, 0, 0));
            m6h.a(frameLayout);
            frameLayout.setOnClickListener(new l75(d01VarArr, qheVar, str2, (byte) 10));
            i5 = i7 + 1;
            h = d01Var;
        }
        d01 d01Var2 = h;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        q57.e0(i2).n0(tL_inputStickerSetShortName, null, false, false, new ee5(arrayList, vg0VarArr, (byte) 16));
        if (z2) {
            i3 = 2131753070;
        } else {
            i3 = 2131753071;
        }
        textView.setText(qo6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        qsd.X(textView2, ord.s6, krdVar);
        textView2.setText(an.R2(qo6.a0(null, null, 2131753078, str), ord.xi, null, null, false));
        j.addView(textView2, tzg.t(-1, -2, 1, 0, 23, 0, 11));
        z71 g = ayb.g(24, krdVar, context, true);
        if (z) {
            g.e();
            g.setText(qo6.M0(2131752532, null));
        } else {
            int i8 = ord.j7;
            g.setColor(ord.u0(i8, krdVar));
            if (g.getBackground() != null) {
                Drawable background = g.getBackground();
                msd M2 = qsd.M(i8);
                g.setBackground(background);
                qsd.j(g, background, M2, null, krdVar);
            }
            g.setText(qo6.M0(2131751527, null));
        }
        j.addView(g, tzg.t(-1, 48, 7, 12, 12, 12, 12));
        g.setOnClickListener(new l75(g, d01VarArr, runnable, (byte) 11));
        d01Var2.show();
        d01VarArr[0] = d01Var2;
        return d01Var2;
    }
}
