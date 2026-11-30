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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public abstract class ps7 {
    public static nx0 a;

    public static e31 a() {
        Context context;
        Context context2;
        e S = LaunchActivity.S();
        HashSet hashSet = xw0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            xw0 xw0Var = null;
            while (it.hasNext()) {
                xw0 xw0Var2 = (xw0) it.next();
                if (xw0Var2.a1) {
                    xw0Var = xw0Var2;
                }
            }
            if (xw0Var != null) {
                if (S != null && S.getParentActivity() != null) {
                    context2 = S.getParentActivity();
                } else {
                    context2 = LaunchActivity.H1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new e31(p11.a(context2), null);
            }
        }
        HashSet hashSet2 = o.d1;
        if (!hashSet2.isEmpty()) {
            Iterator it2 = hashSet2.iterator();
            o oVar = null;
            while (it2.hasNext()) {
                o oVar2 = (o) it2.next();
                if (oVar2.W) {
                    oVar = oVar2;
                }
            }
            if (oVar != null) {
                if (S != null && S.getParentActivity() != null) {
                    context = S.getParentActivity();
                } else {
                    context = LaunchActivity.H1;
                    if (context == null) {
                        context = a.b;
                    }
                }
                return new e31(p11.a(context), null);
            }
        }
        if (S != null && S.getLastSheet() != null && S.getLastSheet().j() != null) {
            return S.getLastSheet().j();
        }
        return e31.b0(S);
    }

    public static void b(boolean z, int i, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, rv0 rv0Var) {
        final Context context;
        kqb kqbVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        lnb lnbVar;
        String str4;
        d51 d51Var;
        d51 d51Var2;
        ArrayList arrayList;
        e S;
        String str5;
        e S2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (rv0Var == null || (!TextUtils.isEmpty(tL_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(rv0Var.getOriginHost(), tL_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (rv0Var != null) {
                        rv0Var.v("oauth_result_confirmed", rv0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        n01.w(S3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : sc6.M0(2131743472, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, sc6.M0(2131753111, null), gl.M2(pqb.w0(null, pqb.xj, false), sc6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753110 : 2131753112, str5))).j();
                }
                if (rv0Var != null) {
                    rv0Var.v("oauth_result_confirmed", rv0.x(null, "result_url"));
                } else if (z && (S2 = LaunchActivity.S()) != null && (context2 = S2.getContext()) != null) {
                    gl.e3(new zf1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (rv0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    ij.n0(S4, tL_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (S = LaunchActivity.S()) != null) {
                ij.n0(S, str, false, urlAuthResult2 == null);
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e S5 = LaunchActivity.S();
            if (S5 == null || (context = S5.getContext()) == null) {
                return;
            }
            kqb resourceProvider = S5.getResourceProvider();
            nx0 h = ck9.h(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.O = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (pdc.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new sn7((byte) 1));
            boolean z6 = tL_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = gl.M(14.0f);
            int i3 = pqb.i5;
            Drawable b0 = pqb.b0(M, S5.getThemedColor(i3));
            jrb M2 = nrb.M(i3);
            frameLayout3.setBackground(b0);
            nrb.j(frameLayout3, b0, M2, null, resourceProvider);
            de0 de0Var = new de0(context);
            de0Var.setRoundRadius(gl.M(14.0f));
            de0Var.getImageReceiver().B0 = true;
            rb0 rb0Var = new rb0((kqb) null);
            final int[] iArr = {i};
            TLRPC.User f = pdc.h(iArr[0]).f();
            rb0Var.q(f);
            de0Var.g(f, rb0Var);
            frameLayout3.addView(de0Var, que.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = pqb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            nrb.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230876);
            frameLayout3.addView(imageView, que.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, que.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
            frameLayout.addView(frameLayout2, que.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            g1f.a(frameLayout2);
            if (arrayList3.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = ck9.j(context, 1);
            frameLayout.addView(j, que.e(-1, -1, 119));
            de0 de0Var2 = new de0(context);
            de0Var2.setRoundRadius(gl.M(40.0f));
            rb0 rb0Var2 = new rb0((kqb) null);
            rb0Var2.q(tL_urlAuthResultRequest2.bot);
            de0Var2.g(tL_urlAuthResultRequest2.bot, rb0Var2);
            j.addView(de0Var2, que.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    kqbVar = null;
                    str3 = sc6.M0(2131743472, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    kqbVar = null;
                }
            } else {
                kqbVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            int i5 = pqb.j5;
            TextView b = y2f.b(context, 20.0f, i5, true, kqbVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(gl.N2(sc6.a0(null, null, 2131753098, str3), pqb.Fi, S5.getResourceProvider(), null, false));
            j.addView(b, que.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = y2f.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(gl.T2(sc6.M0(z7 ? 2131753119 : z6 ? 2131753117 : 2131753099, null)));
            j.addView(b2, que.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = gl.M(16.0f);
                int i6 = pqb.d6;
                Drawable d0 = pqb.d0(M3, S5.getThemedColor(i6));
                jrb M4 = nrb.M(i6);
                linearLayout.setBackground(d0);
                nrb.j(linearLayout, d0, M4, null, resourceProvider);
                j.addView(linearLayout, que.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = ck9.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232031);
                    nrb.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, que.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, que.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = y2f.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, que.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = y2f.b(context, 13.0f, pqb.y6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, que.r(-1, -2, 55));
                    linearLayout.addView(j2, que.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = ck9.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232037);
                    nrb.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, que.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, que.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = y2f.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, que.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = y2f.b(context, 13.0f, pqb.y6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : sc6.a0(null, null, 2131753118, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, que.r(-1, -2, 55));
                    linearLayout.addView(j3, que.o(-1, -2));
                }
                TextView b7 = y2f.b(context, 14.0f, pqb.y6, z4, r8);
                b7.setText(sc6.M0(2131753116, r8));
                j.addView(b7, que.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = gl.M(16.0f);
                int i7 = pqb.d6;
                InsetDrawable d02 = pqb.d0(M5, S5.getThemedColor(i7));
                jrb M6 = nrb.M(i7);
                frameLayout4.setBackground(d02);
                nrb.j(frameLayout4, d02, M6, null, resourceProvider);
                lnb lnbVar2 = new lnb(context, S5.getResourceProvider());
                lnbVar2.f(sc6.M0(2131753121, null), true, false);
                int themedColor = S5.getThemedColor(i7);
                int i8 = pqb.i6;
                hf0 Z = pqb.Z(themedColor, S5.getThemedColor(i8), 16, 16);
                jrb M7 = nrb.M(i7);
                jrb M8 = nrb.M(i8);
                lnbVar2.setBackground(Z);
                nrb.j(lnbVar2, Z, M7, M8, resourceProvider);
                lnbVar2.setOnClickListener(new ls7(lnbVar2, (byte) 0));
                frameLayout4.addView(lnbVar2, que.e(-1, -1, 119));
                j.addView(frameLayout4, que.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = y2f.b(context, 14.0f, pqb.y6, false, null);
                b8.setText(sc6.a0(null, null, 2131753120, cec.r(tL_urlAuthResultRequest2.bot)));
                j.addView(b8, que.t(-1, -2, 55, 22, 6, 22, 20));
                lnbVar = lnbVar2;
            } else {
                lnbVar = null;
            }
            LinearLayout j4 = ck9.j(context, 0);
            d51 d51Var3 = new d51(S5.getResourceProvider(), context, true);
            d51Var3.setRoundRadius(24);
            int i9 = pqb.p7;
            d51Var3.setColor(S5.getThemedColor(i9));
            if (d51Var3.getBackground() != null) {
                Drawable background = d51Var3.getBackground();
                jrb M9 = nrb.M(i9);
                d51Var3.setBackground(background);
                str4 = null;
                nrb.j(d51Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            d51Var3.setText(sc6.M0(2131751561, str4));
            j4.addView(d51Var3, que.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            d51 d51Var4 = new d51(S5.getResourceProvider(), context, true);
            d51Var4.setRoundRadius(24);
            d51Var4.setText(sc6.M0(2131753109, null));
            j4.addView(d51Var4, que.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            j.addView(j4, que.t(-1, -2, 7, 12, 12, 12, 8));
            h.z0 = new os7(d51Var4);
            boolean[] zArr = {false};
            nx0[] nx0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            h.t0(pqb.a7);
            String[] strArr = {str2};
            lnb lnbVar3 = lnbVar;
            ms7 ms7Var = new ms7(iArr, d51Var4, d51Var3, tL_messages_requestUrlAuth, h, z, str, urlAuthResult2, strArr, z2, rv0Var, str6, resourceProvider);
            d51 d51Var5 = d51Var4;
            d51 d51Var6 = d51Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && pdc.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    d51Var = d51Var5;
                    d51Var2 = d51Var6;
                    if (pdc.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        ms7Var.a(num);
                        break;
                    }
                    d51Var6 = d51Var2;
                    d51Var5 = d51Var;
                    arrayList3 = arrayList;
                }
            }
            d51Var = d51Var5;
            d51Var2 = d51Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new mh(h, frameLayout3, arrayList, iArr, ms7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final d51 d51Var7 = d51Var2;
            final d51 d51Var8 = d51Var;
            d51Var7.setOnClickListener(new u63(d51Var8, tL_messages_requestUrlAuth, zArr2, h, d51Var7, rv0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final se seVar = new se(tL_urlAuthResultRequest2, strArr, context, i, new ns7(d51Var8, d51Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, lnbVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, rv0Var), S5, (byte) 7);
            final boolean z8 = z6;
            final boolean z9 = z3;
            d51Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!d51.this.R && !d51Var7.R) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                        final se seVar2 = seVar;
                        if (z10) {
                            TLRPC.User f2 = pdc.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                            String M0 = sc6.M0(2131753105, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            if (z8 && !z9) {
                                str7 = cec.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            d98 f3 = d98.f();
                            hdVar.U = gl.T2(sc6.a0(null, null, 2131753102, str7, f3.e("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = sc6.M0(2131753103, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new ed() {
                                @Override
                                public final void w(hd hdVar2, int i11) {
                                    byte b9 = r3;
                                    se seVar3 = seVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            seVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            seVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.j(sc6.M0(2131753104, null), new ed() {
                                @Override
                                public final void w(hd hdVar2, int i11) {
                                    byte b9 = r3;
                                    se seVar3 = seVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            seVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            seVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.c(-2);
                            alertDialog$Builder.o();
                            return;
                        }
                        seVar2.run();
                    }
                }
            });
            h.setOnDismissListener(new mu0(zArr, inputtonconnectoauthsessionArr, nx0VarArr, new nx0[1]));
            nx0 nx0Var = a;
            if (nx0Var != null) {
                nx0Var.dismiss();
                a = null;
            }
            u45 u45Var = new u45(tL_urlAuthResultRequest2, h, nx0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, seVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new ks7(context, strArr, tL_messages_requestUrlAuth, i, u45Var, str6, resourceProvider), false, new a56(zArr2, rv0Var, tL_messages_requestUrlAuth, i, (byte) 14), S5.getResourceProvider());
            } else {
                u45Var.run();
            }
        }
    }

    public static nx0 c(Context context, int i, ArrayList arrayList, String str, gfc gfcVar, boolean z, Runnable runnable, kqb kqbVar) {
        int i2;
        int i3;
        ab1 ab1Var;
        int i4;
        nx0[] nx0VarArr = new nx0[1];
        nx0 h = ck9.h(1, null, context, false);
        LinearLayout j = ck9.j(context, 1);
        h.O = j;
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        nrb.X(textView, pqb.G6, kqbVar);
        j.addView(textView, que.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, gl.M(19.0f), 0, gl.M(19.0f));
        j.addView(linearLayout, que.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (pdc.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        de0[] de0VarArr = new de0[arrayList.size()];
        boolean z2 = true;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            String str2 = (String) arrayList.get(i5);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = gl.M(70.0f);
            int i6 = pqb.G6;
            nx0 nx0Var = h;
            int i7 = i5;
            ShapeDrawable K = pqb.K(M, pqb.p1(0.05f, pqb.v0(i6, kqbVar)));
            jrb K2 = nrb.K(0.05f, i6);
            frameLayout.setBackground(K);
            nrb.j(frameLayout, K, K2, null, kqbVar);
            uv3 f = yv3.f(str2);
            if (f == null) {
                ab1Var = new ab1(new enb(str2, 30.0f, gl.o()), kqbVar, (byte) 3);
                z2 = false;
            } else {
                ab1Var = f;
            }
            de0 de0Var = new de0(context);
            de0VarArr[i7] = de0Var;
            de0Var.getImageReceiver().d = i2;
            de0Var.k(null, null, null, null, ab1Var, null);
            ep7.i(de0Var);
            frameLayout.addView(de0Var, que.e(40, 40, 17));
            if (i7 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, que.t(70, 70, 16, i4, 0, 0, 0));
            g1f.a(frameLayout);
            frameLayout.setOnClickListener(new ix4(nx0VarArr, gfcVar, str2, (byte) 10));
            i5 = i7 + 1;
            h = nx0Var;
        }
        nx0 nx0Var2 = h;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        ot6.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new s45(arrayList, de0VarArr, (byte) 11));
        if (z2) {
            i3 = 2131753100;
        } else {
            i3 = 2131753101;
        }
        textView.setText(sc6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        nrb.X(textView2, pqb.y6, kqbVar);
        textView2.setText(gl.N2(sc6.a0(null, null, 2131753108, str), pqb.Fi, null, null, false));
        j.addView(textView2, que.t(-1, -2, 1, 0, 23, 0, 11));
        d51 i8 = mqb.i(24, kqbVar, context, true);
        if (z) {
            i8.e();
            i8.setText(sc6.M0(2131752562, null));
        } else {
            int i9 = pqb.p7;
            i8.setColor(pqb.v0(i9, kqbVar));
            if (i8.getBackground() != null) {
                Drawable background = i8.getBackground();
                jrb M2 = nrb.M(i9);
                i8.setBackground(background);
                nrb.j(i8, background, M2, null, kqbVar);
            }
            i8.setText(sc6.M0(2131751561, null));
        }
        j.addView(i8, que.t(-1, 48, 7, 12, 12, 12, 12));
        i8.setOnClickListener(new ix4(i8, nx0VarArr, runnable, (byte) 11));
        nx0Var2.show();
        nx0VarArr[0] = nx0Var2;
        return nx0Var2;
    }
}
