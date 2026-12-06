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
public abstract class ix7 {
    public static qy0 a;

    public static h41 a() {
        Context context;
        Context context2;
        e S = LaunchActivity.S();
        HashSet hashSet = ay0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            ay0 ay0Var = null;
            while (it.hasNext()) {
                ay0 ay0Var2 = (ay0) it.next();
                if (ay0Var2.a1) {
                    ay0Var = ay0Var2;
                }
            }
            if (ay0Var != null) {
                if (S != null && S.getParentActivity() != null) {
                    context2 = S.getParentActivity();
                } else {
                    context2 = LaunchActivity.H1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new h41(s21.a(context2), null);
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
                return new h41(s21.a(context), null);
            }
        }
        if (S != null && S.getLastSheet() != null && S.getLastSheet().j() != null) {
            return S.getLastSheet().j();
        }
        return h41.b0(S);
    }

    public static void b(boolean z, int i, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, uw0 uw0Var) {
        final Context context;
        nvb nvbVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        osb osbVar;
        String str4;
        g61 g61Var;
        g61 g61Var2;
        ArrayList arrayList;
        e S;
        String str5;
        e S2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (uw0Var == null || (!TextUtils.isEmpty(tL_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(uw0Var.getOriginHost(), tL_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (uw0Var != null) {
                        uw0Var.v("oauth_result_confirmed", uw0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        q11.w(S3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : fg6.M0(2131743422, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, fg6.M0(2131753112, null), ul.N2(svb.x0(null, svb.vj, false), fg6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753111 : 2131753113, str5))).j();
                }
                if (uw0Var != null) {
                    uw0Var.v("oauth_result_confirmed", uw0.x(null, "result_url"));
                } else if (z && (S2 = LaunchActivity.S()) != null && (context2 = S2.getContext()) != null) {
                    ul.f3(new eh1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (uw0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    xj.n0(S4, tL_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (S = LaunchActivity.S()) != null) {
                xj.n0(S, str, false, urlAuthResult2 == null);
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e S5 = LaunchActivity.S();
            if (S5 == null || (context = S5.getContext()) == null) {
                return;
            }
            nvb resourceProvider = S5.getResourceProvider();
            qy0 h = to9.h(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.N = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (uic.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new ir7((byte) 1));
            boolean z6 = tL_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = ul.M(14.0f);
            int i3 = svb.i5;
            Drawable b0 = svb.b0(M, S5.getThemedColor(i3));
            mwb M2 = qwb.M(i3);
            frameLayout3.setBackground(b0);
            qwb.j(frameLayout3, b0, M2, null, resourceProvider);
            gf0 gf0Var = new gf0(context);
            gf0Var.setRoundRadius(ul.M(14.0f));
            gf0Var.getImageReceiver().B0 = true;
            uc0 uc0Var = new uc0((nvb) null);
            final int[] iArr = {i};
            TLRPC.User f = uic.h(iArr[0]).f();
            uc0Var.q(f);
            gf0Var.g(f, uc0Var);
            frameLayout3.addView(gf0Var, n0f.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = svb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            qwb.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230876);
            frameLayout3.addView(imageView, n0f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, n0f.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(ul.M(8.0f), ul.M(4.0f), ul.M(8.0f), 0);
            frameLayout.addView(frameLayout2, n0f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            b7f.a(frameLayout2);
            if (arrayList3.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = to9.j(context, 1);
            frameLayout.addView(j, n0f.e(-1, -1, 119));
            gf0 gf0Var2 = new gf0(context);
            gf0Var2.setRoundRadius(ul.M(40.0f));
            uc0 uc0Var2 = new uc0((nvb) null);
            uc0Var2.q(tL_urlAuthResultRequest2.bot);
            gf0Var2.g(tL_urlAuthResultRequest2.bot, uc0Var2);
            j.addView(gf0Var2, n0f.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    nvbVar = null;
                    str3 = fg6.M0(2131743422, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    nvbVar = null;
                }
            } else {
                nvbVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            int i5 = svb.j5;
            TextView b = s8f.b(context, 20.0f, i5, true, nvbVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(ul.O2(fg6.a0(null, null, 2131753099, str3), svb.Di, S5.getResourceProvider(), null, false));
            j.addView(b, n0f.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = s8f.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(ul.U2(fg6.M0(z7 ? 2131753120 : z6 ? 2131753118 : 2131753100, null)));
            j.addView(b2, n0f.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = ul.M(16.0f);
                int i6 = svb.d6;
                Drawable d0 = svb.d0(M3, S5.getThemedColor(i6));
                mwb M4 = qwb.M(i6);
                linearLayout.setBackground(d0);
                qwb.j(linearLayout, d0, M4, null, resourceProvider);
                j.addView(linearLayout, n0f.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = to9.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232031);
                    qwb.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, n0f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, n0f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = s8f.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, n0f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = s8f.b(context, 13.0f, svb.y6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, n0f.r(-1, -2, 55));
                    linearLayout.addView(j2, n0f.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = to9.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232037);
                    qwb.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, n0f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, n0f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = s8f.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, n0f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = s8f.b(context, 13.0f, svb.y6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : fg6.a0(null, null, 2131753119, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, n0f.r(-1, -2, 55));
                    linearLayout.addView(j3, n0f.o(-1, -2));
                }
                TextView b7 = s8f.b(context, 14.0f, svb.y6, z4, r8);
                b7.setText(fg6.M0(2131753117, r8));
                j.addView(b7, n0f.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = ul.M(16.0f);
                int i7 = svb.d6;
                InsetDrawable d02 = svb.d0(M5, S5.getThemedColor(i7));
                mwb M6 = qwb.M(i7);
                frameLayout4.setBackground(d02);
                qwb.j(frameLayout4, d02, M6, null, resourceProvider);
                osb osbVar2 = new osb(context, S5.getResourceProvider());
                osbVar2.f(fg6.M0(2131753122, null), true, false);
                int themedColor = S5.getThemedColor(i7);
                int i8 = svb.i6;
                kg0 Z = svb.Z(themedColor, S5.getThemedColor(i8), 16, 16);
                mwb M7 = qwb.M(i7);
                mwb M8 = qwb.M(i8);
                osbVar2.setBackground(Z);
                qwb.j(osbVar2, Z, M7, M8, resourceProvider);
                osbVar2.setOnClickListener(new os7(osbVar2, (byte) 1));
                frameLayout4.addView(osbVar2, n0f.e(-1, -1, 119));
                j.addView(frameLayout4, n0f.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = s8f.b(context, 14.0f, svb.y6, false, null);
                b8.setText(fg6.a0(null, null, 2131753121, ijc.r(tL_urlAuthResultRequest2.bot)));
                j.addView(b8, n0f.t(-1, -2, 55, 22, 6, 22, 20));
                osbVar = osbVar2;
            } else {
                osbVar = null;
            }
            LinearLayout j4 = to9.j(context, 0);
            g61 g61Var3 = new g61(S5.getResourceProvider(), context, true);
            g61Var3.setRoundRadius(24);
            int i9 = svb.p7;
            g61Var3.setColor(S5.getThemedColor(i9));
            if (g61Var3.getBackground() != null) {
                Drawable background = g61Var3.getBackground();
                mwb M9 = qwb.M(i9);
                g61Var3.setBackground(background);
                str4 = null;
                qwb.j(g61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            g61Var3.setText(fg6.M0(2131751562, str4));
            j4.addView(g61Var3, n0f.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            g61 g61Var4 = new g61(S5.getResourceProvider(), context, true);
            g61Var4.setRoundRadius(24);
            g61Var4.setText(fg6.M0(2131753110, null));
            j4.addView(g61Var4, n0f.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            j.addView(j4, n0f.t(-1, -2, 7, 12, 12, 12, 8));
            h.x0 = new hx7(g61Var4);
            boolean[] zArr = {false};
            qy0[] qy0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            h.p0(svb.a7);
            String[] strArr = {str2};
            osb osbVar3 = osbVar;
            fx7 fx7Var = new fx7(iArr, g61Var4, g61Var3, tL_messages_requestUrlAuth, h, z, str, urlAuthResult2, strArr, z2, uw0Var, str6, resourceProvider);
            g61 g61Var5 = g61Var4;
            g61 g61Var6 = g61Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && uic.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    g61Var = g61Var5;
                    g61Var2 = g61Var6;
                    if (uic.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        fx7Var.a(num);
                        break;
                    }
                    g61Var6 = g61Var2;
                    g61Var5 = g61Var;
                    arrayList3 = arrayList;
                }
            }
            g61Var = g61Var5;
            g61Var2 = g61Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new bi(h, frameLayout3, arrayList, iArr, fx7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final g61 g61Var7 = g61Var2;
            final g61 g61Var8 = g61Var;
            g61Var7.setOnClickListener(new p83(g61Var8, tL_messages_requestUrlAuth, zArr2, h, g61Var7, uw0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final hf hfVar = new hf(tL_urlAuthResultRequest2, strArr, context, i, new gx7(g61Var8, g61Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, osbVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, uw0Var), S5, (byte) 7);
            final boolean z8 = z6;
            final boolean z9 = z3;
            g61Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!g61.this.R && !g61Var7.R) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                        final hf hfVar2 = hfVar;
                        if (z10) {
                            TLRPC.User f2 = uic.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                            String M0 = fg6.M0(2131753106, null);
                            wd wdVar = alertDialog$Builder.a;
                            wdVar.S = M0;
                            if (z8 && !z9) {
                                str7 = ijc.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            ud8 g = ud8.g();
                            wdVar.U = ul.U2(fg6.a0(null, null, 2131753103, str7, g.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = fg6.M0(2131753104, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new td() {
                                @Override
                                public final void r(wd wdVar2, int i11) {
                                    byte b9 = r3;
                                    hf hfVar3 = hfVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            hfVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            hfVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.j(fg6.M0(2131753105, null), new td() {
                                @Override
                                public final void r(wd wdVar2, int i11) {
                                    byte b9 = r3;
                                    hf hfVar3 = hfVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            hfVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            hfVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.c(-2);
                            alertDialog$Builder.o();
                            return;
                        }
                        hfVar2.run();
                    }
                }
            });
            h.setOnDismissListener(new qv0(zArr, inputtonconnectoauthsessionArr, qy0VarArr, new qy0[1]));
            qy0 qy0Var = a;
            if (qy0Var != null) {
                qy0Var.dismiss();
                a = null;
            }
            e85 e85Var = new e85(tL_urlAuthResultRequest2, h, qy0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, hfVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new ex7(context, strArr, tL_messages_requestUrlAuth, i, e85Var, str6, resourceProvider), false, new l86(zArr2, uw0Var, tL_messages_requestUrlAuth, i, (byte) 16), S5.getResourceProvider());
            } else {
                e85Var.run();
            }
        }
    }

    public static qy0 c(Context context, int i, ArrayList arrayList, String str, mkc mkcVar, boolean z, Runnable runnable, nvb nvbVar) {
        int i2;
        int i3;
        ec1 ec1Var;
        int i4;
        qy0[] qy0VarArr = new qy0[1];
        qy0 h = to9.h(1, null, context, false);
        LinearLayout j = to9.j(context, 1);
        h.N = j;
        TextView textView = new TextView(context);
        textView.setTypeface(ul.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        qwb.X(textView, svb.G6, nvbVar);
        j.addView(textView, n0f.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, ul.M(19.0f), 0, ul.M(19.0f));
        j.addView(linearLayout, n0f.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (uic.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        gf0[] gf0VarArr = new gf0[arrayList.size()];
        boolean z2 = true;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            String str2 = (String) arrayList.get(i5);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = ul.M(70.0f);
            int i6 = svb.G6;
            qy0 qy0Var = h;
            int i7 = i5;
            ShapeDrawable K = svb.K(M, svb.r1(0.05f, svb.w0(i6, nvbVar)));
            mwb K2 = qwb.K(0.05f, i6);
            frameLayout.setBackground(K);
            qwb.j(frameLayout, K, K2, null, nvbVar);
            ux3 f = yx3.f(str2);
            if (f == null) {
                ec1Var = new ec1(new hsb(str2, 30.0f, ul.o()), nvbVar, (byte) 3);
                z2 = false;
            } else {
                ec1Var = f;
            }
            gf0 gf0Var = new gf0(context);
            gf0VarArr[i7] = gf0Var;
            gf0Var.getImageReceiver().d = i2;
            gf0Var.k(null, null, null, null, ec1Var, null);
            yt7.i(gf0Var);
            frameLayout.addView(gf0Var, n0f.e(40, 40, 17));
            if (i7 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, n0f.t(70, 70, 16, i4, 0, 0, 0));
            b7f.a(frameLayout);
            frameLayout.setOnClickListener(new j05(qy0VarArr, mkcVar, str2, (byte) 10));
            i5 = i7 + 1;
            h = qy0Var;
        }
        qy0 qy0Var2 = h;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        yw6.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new j75(arrayList, gf0VarArr, (byte) 12));
        if (z2) {
            i3 = 2131753101;
        } else {
            i3 = 2131753102;
        }
        textView.setText(fg6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        qwb.X(textView2, svb.y6, nvbVar);
        textView2.setText(ul.O2(fg6.a0(null, null, 2131753109, str), svb.Di, null, null, false));
        j.addView(textView2, n0f.t(-1, -2, 1, 0, 23, 0, 11));
        g61 i8 = pvb.i(24, nvbVar, context, true);
        if (z) {
            i8.e();
            i8.setText(fg6.M0(2131752563, null));
        } else {
            int i9 = svb.p7;
            i8.setColor(svb.w0(i9, nvbVar));
            if (i8.getBackground() != null) {
                Drawable background = i8.getBackground();
                mwb M2 = qwb.M(i9);
                i8.setBackground(background);
                qwb.j(i8, background, M2, null, nvbVar);
            }
            i8.setText(fg6.M0(2131751562, null));
        }
        j.addView(i8, n0f.t(-1, 48, 7, 12, 12, 12, 12));
        i8.setOnClickListener(new j05(i8, qy0VarArr, runnable, (byte) 11));
        qy0Var2.show();
        qy0VarArr[0] = qy0Var2;
        return qy0Var2;
    }
}
