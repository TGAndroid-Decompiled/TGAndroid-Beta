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
public abstract class rv7 {
    public static ky0 a;

    public static b41 a() {
        Context context;
        Context context2;
        e S = LaunchActivity.S();
        HashSet hashSet = ux0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            ux0 ux0Var = null;
            while (it.hasNext()) {
                ux0 ux0Var2 = (ux0) it.next();
                if (ux0Var2.a1) {
                    ux0Var = ux0Var2;
                }
            }
            if (ux0Var != null) {
                if (S != null && S.getParentActivity() != null) {
                    context2 = S.getParentActivity();
                } else {
                    context2 = LaunchActivity.H1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new b41(m21.a(context2), null);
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
                return new b41(m21.a(context), null);
            }
        }
        if (S != null && S.getLastSheet() != null && S.getLastSheet().j() != null) {
            return S.getLastSheet().j();
        }
        return b41.b0(S);
    }

    public static void b(boolean z, int i, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, ow0 ow0Var) {
        final Context context;
        rtb rtbVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        tqb tqbVar;
        String str4;
        a61 a61Var;
        a61 a61Var2;
        ArrayList arrayList;
        e S;
        String str5;
        e S2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (ow0Var == null || (!TextUtils.isEmpty(tL_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(ow0Var.getOriginHost(), tL_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (ow0Var != null) {
                        ow0Var.v("oauth_result_confirmed", ow0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        k11.w(S3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : of6.M0(2131743466, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, of6.M0(2131753111, null), ol.M2(wtb.w0(null, wtb.xj, false), of6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753110 : 2131753112, str5))).j();
                }
                if (ow0Var != null) {
                    ow0Var.v("oauth_result_confirmed", ow0.x(null, "result_url"));
                } else if (z && (S2 = LaunchActivity.S()) != null && (context2 = S2.getContext()) != null) {
                    ol.e3(new yg1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (ow0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    qj.n0(S4, tL_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (S = LaunchActivity.S()) != null) {
                qj.n0(S, str, false, urlAuthResult2 == null);
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e S5 = LaunchActivity.S();
            if (S5 == null || (context = S5.getContext()) == null) {
                return;
            }
            rtb resourceProvider = S5.getResourceProvider();
            ky0 h = cn9.h(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.N = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (xgc.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new oq7((byte) 1));
            boolean z6 = tL_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = ol.M(14.0f);
            int i3 = wtb.i5;
            Drawable b0 = wtb.b0(M, S5.getThemedColor(i3));
            qub M2 = uub.M(i3);
            frameLayout3.setBackground(b0);
            uub.j(frameLayout3, b0, M2, null, resourceProvider);
            af0 af0Var = new af0(context);
            af0Var.setRoundRadius(ol.M(14.0f));
            af0Var.getImageReceiver().B0 = true;
            oc0 oc0Var = new oc0((rtb) null);
            final int[] iArr = {i};
            TLRPC.User f = xgc.h(iArr[0]).f();
            oc0Var.q(f);
            af0Var.g(f, oc0Var);
            frameLayout3.addView(af0Var, sye.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = wtb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            uub.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230876);
            frameLayout3.addView(imageView, sye.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, sye.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(ol.M(8.0f), ol.M(4.0f), ol.M(8.0f), 0);
            frameLayout.addView(frameLayout2, sye.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            d5f.a(frameLayout2);
            if (arrayList3.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = cn9.j(context, 1);
            frameLayout.addView(j, sye.e(-1, -1, 119));
            af0 af0Var2 = new af0(context);
            af0Var2.setRoundRadius(ol.M(40.0f));
            oc0 oc0Var2 = new oc0((rtb) null);
            oc0Var2.q(tL_urlAuthResultRequest2.bot);
            af0Var2.g(tL_urlAuthResultRequest2.bot, oc0Var2);
            j.addView(af0Var2, sye.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    rtbVar = null;
                    str3 = of6.M0(2131743466, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    rtbVar = null;
                }
            } else {
                rtbVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            int i5 = wtb.j5;
            TextView b = t6f.b(context, 20.0f, i5, true, rtbVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(ol.N2(of6.a0(null, null, 2131753098, str3), wtb.Fi, S5.getResourceProvider(), null, false));
            j.addView(b, sye.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = t6f.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(ol.T2(of6.M0(z7 ? 2131753119 : z6 ? 2131753117 : 2131753099, null)));
            j.addView(b2, sye.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = ol.M(16.0f);
                int i6 = wtb.d6;
                Drawable d0 = wtb.d0(M3, S5.getThemedColor(i6));
                qub M4 = uub.M(i6);
                linearLayout.setBackground(d0);
                uub.j(linearLayout, d0, M4, null, resourceProvider);
                j.addView(linearLayout, sye.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = cn9.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232031);
                    uub.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, sye.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, sye.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = t6f.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, sye.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = t6f.b(context, 13.0f, wtb.y6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, sye.r(-1, -2, 55));
                    linearLayout.addView(j2, sye.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = cn9.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232037);
                    uub.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, sye.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, sye.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = t6f.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, sye.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = t6f.b(context, 13.0f, wtb.y6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : of6.a0(null, null, 2131753118, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, sye.r(-1, -2, 55));
                    linearLayout.addView(j3, sye.o(-1, -2));
                }
                TextView b7 = t6f.b(context, 14.0f, wtb.y6, z4, r8);
                b7.setText(of6.M0(2131753116, r8));
                j.addView(b7, sye.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = ol.M(16.0f);
                int i7 = wtb.d6;
                InsetDrawable d02 = wtb.d0(M5, S5.getThemedColor(i7));
                qub M6 = uub.M(i7);
                frameLayout4.setBackground(d02);
                uub.j(frameLayout4, d02, M6, null, resourceProvider);
                tqb tqbVar2 = new tqb(context, S5.getResourceProvider());
                tqbVar2.f(of6.M0(2131753121, null), true, false);
                int themedColor = S5.getThemedColor(i7);
                int i8 = wtb.i6;
                eg0 Z = wtb.Z(themedColor, S5.getThemedColor(i8), 16, 16);
                qub M7 = uub.M(i7);
                qub M8 = uub.M(i8);
                tqbVar2.setBackground(Z);
                uub.j(tqbVar2, Z, M7, M8, resourceProvider);
                tqbVar2.setOnClickListener(new nv7(tqbVar2, (byte) 0));
                frameLayout4.addView(tqbVar2, sye.e(-1, -1, 119));
                j.addView(frameLayout4, sye.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = t6f.b(context, 14.0f, wtb.y6, false, null);
                b8.setText(of6.a0(null, null, 2131753120, lhc.r(tL_urlAuthResultRequest2.bot)));
                j.addView(b8, sye.t(-1, -2, 55, 22, 6, 22, 20));
                tqbVar = tqbVar2;
            } else {
                tqbVar = null;
            }
            LinearLayout j4 = cn9.j(context, 0);
            a61 a61Var3 = new a61(S5.getResourceProvider(), context, true);
            a61Var3.setRoundRadius(24);
            int i9 = wtb.p7;
            a61Var3.setColor(S5.getThemedColor(i9));
            if (a61Var3.getBackground() != null) {
                Drawable background = a61Var3.getBackground();
                qub M9 = uub.M(i9);
                a61Var3.setBackground(background);
                str4 = null;
                uub.j(a61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            a61Var3.setText(of6.M0(2131751561, str4));
            j4.addView(a61Var3, sye.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            a61 a61Var4 = new a61(S5.getResourceProvider(), context, true);
            a61Var4.setRoundRadius(24);
            a61Var4.setText(of6.M0(2131753109, null));
            j4.addView(a61Var4, sye.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            j.addView(j4, sye.t(-1, -2, 7, 12, 12, 12, 8));
            h.x0 = new qv7(a61Var4);
            boolean[] zArr = {false};
            ky0[] ky0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            h.p0(wtb.a7);
            String[] strArr = {str2};
            tqb tqbVar3 = tqbVar;
            ov7 ov7Var = new ov7(iArr, a61Var4, a61Var3, tL_messages_requestUrlAuth, h, z, str, urlAuthResult2, strArr, z2, ow0Var, str6, resourceProvider);
            a61 a61Var5 = a61Var4;
            a61 a61Var6 = a61Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && xgc.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    a61Var = a61Var5;
                    a61Var2 = a61Var6;
                    if (xgc.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        ov7Var.a(num);
                        break;
                    }
                    a61Var6 = a61Var2;
                    a61Var5 = a61Var;
                    arrayList3 = arrayList;
                }
            }
            a61Var = a61Var5;
            a61Var2 = a61Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new uh(h, frameLayout3, arrayList, iArr, ov7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final a61 a61Var7 = a61Var2;
            final a61 a61Var8 = a61Var;
            a61Var7.setOnClickListener(new k83(a61Var8, tL_messages_requestUrlAuth, zArr2, h, a61Var7, ow0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final af afVar = new af(tL_urlAuthResultRequest2, strArr, context, i, new pv7(a61Var8, a61Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, tqbVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, ow0Var), S5, (byte) 7);
            final boolean z8 = z6;
            final boolean z9 = z3;
            a61Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!a61.this.R && !a61Var7.R) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                        final af afVar2 = afVar;
                        if (z10) {
                            TLRPC.User f2 = xgc.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                            String M0 = of6.M0(2131753105, null);
                            pd pdVar = alertDialog$Builder.a;
                            pdVar.S = M0;
                            if (z8 && !z9) {
                                str7 = lhc.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            ec8 g = ec8.g();
                            pdVar.U = ol.T2(of6.a0(null, null, 2131753102, str7, g.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = of6.M0(2131753103, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new md() {
                                @Override
                                public final void n(pd pdVar2, int i11) {
                                    byte b9 = r3;
                                    af afVar3 = afVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            afVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            afVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.j(of6.M0(2131753104, null), new md() {
                                @Override
                                public final void n(pd pdVar2, int i11) {
                                    byte b9 = r3;
                                    af afVar3 = afVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            afVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            afVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.c(-2);
                            alertDialog$Builder.o();
                            return;
                        }
                        afVar2.run();
                    }
                }
            });
            h.setOnDismissListener(new kv0(zArr, inputtonconnectoauthsessionArr, ky0VarArr, new ky0[1]));
            ky0 ky0Var = a;
            if (ky0Var != null) {
                ky0Var.dismiss();
                a = null;
            }
            o75 o75Var = new o75(tL_urlAuthResultRequest2, h, ky0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, afVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new mv7(context, strArr, tL_messages_requestUrlAuth, i, o75Var, str6, resourceProvider), false, new u76(zArr2, ow0Var, tL_messages_requestUrlAuth, i, (byte) 15), S5.getResourceProvider());
            } else {
                o75Var.run();
            }
        }
    }

    public static ky0 c(Context context, int i, ArrayList arrayList, String str, pic picVar, boolean z, Runnable runnable, rtb rtbVar) {
        int i2;
        int i3;
        yb1 yb1Var;
        int i4;
        ky0[] ky0VarArr = new ky0[1];
        ky0 h = cn9.h(1, null, context, false);
        LinearLayout j = cn9.j(context, 1);
        h.N = j;
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        uub.X(textView, wtb.G6, rtbVar);
        j.addView(textView, sye.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, ol.M(19.0f), 0, ol.M(19.0f));
        j.addView(linearLayout, sye.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (xgc.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        af0[] af0VarArr = new af0[arrayList.size()];
        boolean z2 = true;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            String str2 = (String) arrayList.get(i5);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = ol.M(70.0f);
            int i6 = wtb.G6;
            ky0 ky0Var = h;
            int i7 = i5;
            ShapeDrawable K = wtb.K(M, wtb.p1(0.05f, wtb.v0(i6, rtbVar)));
            qub K2 = uub.K(0.05f, i6);
            frameLayout.setBackground(K);
            uub.j(frameLayout, K, K2, null, rtbVar);
            ox3 f = sx3.f(str2);
            if (f == null) {
                yb1Var = new yb1(new mqb(str2, 30.0f, ol.o()), rtbVar, (byte) 3);
                z2 = false;
            } else {
                yb1Var = f;
            }
            af0 af0Var = new af0(context);
            af0VarArr[i7] = af0Var;
            af0Var.getImageReceiver().d = i2;
            af0Var.k(null, null, null, null, yb1Var, null);
            ds7.i(af0Var);
            frameLayout.addView(af0Var, sye.e(40, 40, 17));
            if (i7 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, sye.t(70, 70, 16, i4, 0, 0, 0));
            d5f.a(frameLayout);
            frameLayout.setOnClickListener(new tz4(ky0VarArr, picVar, str2, (byte) 10));
            i5 = i7 + 1;
            h = ky0Var;
        }
        ky0 ky0Var2 = h;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        gw6.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new t65(arrayList, af0VarArr, (byte) 12));
        if (z2) {
            i3 = 2131753100;
        } else {
            i3 = 2131753101;
        }
        textView.setText(of6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        uub.X(textView2, wtb.y6, rtbVar);
        textView2.setText(ol.N2(of6.a0(null, null, 2131753108, str), wtb.Fi, null, null, false));
        j.addView(textView2, sye.t(-1, -2, 1, 0, 23, 0, 11));
        a61 i8 = ttb.i(24, rtbVar, context, true);
        if (z) {
            i8.e();
            i8.setText(of6.M0(2131752562, null));
        } else {
            int i9 = wtb.p7;
            i8.setColor(wtb.v0(i9, rtbVar));
            if (i8.getBackground() != null) {
                Drawable background = i8.getBackground();
                qub M2 = uub.M(i9);
                i8.setBackground(background);
                uub.j(i8, background, M2, null, rtbVar);
            }
            i8.setText(of6.M0(2131751561, null));
        }
        j.addView(i8, sye.t(-1, 48, 7, 12, 12, 12, 12));
        i8.setOnClickListener(new tz4(i8, ky0VarArr, runnable, (byte) 11));
        ky0Var2.show();
        ky0VarArr[0] = ky0Var2;
        return ky0Var2;
    }
}
