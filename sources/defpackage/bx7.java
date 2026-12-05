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
public abstract class bx7 {
    public static ly0 a;

    public static c41 a() {
        Context context;
        Context context2;
        e S = LaunchActivity.S();
        HashSet hashSet = vx0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            vx0 vx0Var = null;
            while (it.hasNext()) {
                vx0 vx0Var2 = (vx0) it.next();
                if (vx0Var2.a1) {
                    vx0Var = vx0Var2;
                }
            }
            if (vx0Var != null) {
                if (S != null && S.getParentActivity() != null) {
                    context2 = S.getParentActivity();
                } else {
                    context2 = LaunchActivity.H1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new c41(n21.a(context2), null);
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
                return new c41(n21.a(context), null);
            }
        }
        if (S != null && S.getLastSheet() != null && S.getLastSheet().j() != null) {
            return S.getLastSheet().j();
        }
        return c41.b0(S);
    }

    public static void b(boolean z, int i, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, pw0 pw0Var) {
        final Context context;
        hvb hvbVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        hsb hsbVar;
        String str4;
        b61 b61Var;
        b61 b61Var2;
        ArrayList arrayList;
        e S;
        String str5;
        e S2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (pw0Var == null || (!TextUtils.isEmpty(tL_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(pw0Var.getOriginHost(), tL_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (pw0Var != null) {
                        pw0Var.v("oauth_result_confirmed", pw0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        l11.w(S3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : ag6.M0(2131743421, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, ag6.M0(2131753111, null), pl.N2(lvb.w0(null, lvb.xj, false), ag6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753110 : 2131753112, str5))).j();
                }
                if (pw0Var != null) {
                    pw0Var.v("oauth_result_confirmed", pw0.x(null, "result_url"));
                } else if (z && (S2 = LaunchActivity.S()) != null && (context2 = S2.getContext()) != null) {
                    pl.f3(new yg1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (pw0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    rj.n0(S4, tL_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (S = LaunchActivity.S()) != null) {
                rj.n0(S, str, false, urlAuthResult2 == null);
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e S5 = LaunchActivity.S();
            if (S5 == null || (context = S5.getContext()) == null) {
                return;
            }
            hvb resourceProvider = S5.getResourceProvider();
            ly0 h = io9.h(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.N = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (nic.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new cr7((byte) 1));
            boolean z6 = tL_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = pl.M(14.0f);
            int i3 = lvb.i5;
            Drawable b0 = lvb.b0(M, S5.getThemedColor(i3));
            fwb M2 = jwb.M(i3);
            frameLayout3.setBackground(b0);
            jwb.j(frameLayout3, b0, M2, null, resourceProvider);
            bf0 bf0Var = new bf0(context);
            bf0Var.setRoundRadius(pl.M(14.0f));
            bf0Var.getImageReceiver().B0 = true;
            pc0 pc0Var = new pc0((hvb) null);
            final int[] iArr = {i};
            TLRPC.User f = nic.h(iArr[0]).f();
            pc0Var.q(f);
            bf0Var.g(f, pc0Var);
            frameLayout3.addView(bf0Var, j0f.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = lvb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            jwb.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230876);
            frameLayout3.addView(imageView, j0f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, j0f.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(pl.M(8.0f), pl.M(4.0f), pl.M(8.0f), 0);
            frameLayout.addView(frameLayout2, j0f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            x6f.a(frameLayout2);
            if (arrayList3.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout i5 = io9.i(context, 1);
            frameLayout.addView(i5, j0f.e(-1, -1, 119));
            bf0 bf0Var2 = new bf0(context);
            bf0Var2.setRoundRadius(pl.M(40.0f));
            pc0 pc0Var2 = new pc0((hvb) null);
            pc0Var2.q(tL_urlAuthResultRequest2.bot);
            bf0Var2.g(tL_urlAuthResultRequest2.bot, pc0Var2);
            i5.addView(bf0Var2, j0f.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    hvbVar = null;
                    str3 = ag6.M0(2131743421, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    hvbVar = null;
                }
            } else {
                hvbVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            int i6 = lvb.j5;
            TextView b = n8f.b(context, 20.0f, i6, true, hvbVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(pl.O2(ag6.a0(null, null, 2131753098, str3), lvb.Fi, S5.getResourceProvider(), null, false));
            i5.addView(b, j0f.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = n8f.b(context, 14.0f, i6, false, null);
            b2.setGravity(17);
            b2.setText(pl.U2(ag6.M0(z7 ? 2131753119 : z6 ? 2131753117 : 2131753099, null)));
            i5.addView(b2, j0f.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = pl.M(16.0f);
                int i7 = lvb.d6;
                Drawable d0 = lvb.d0(M3, S5.getThemedColor(i7));
                fwb M4 = jwb.M(i7);
                linearLayout.setBackground(d0);
                jwb.j(linearLayout, d0, M4, null, resourceProvider);
                i5.addView(linearLayout, j0f.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout i8 = io9.i(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232031);
                    jwb.s(imageView2, i6, resourceProvider, mode);
                    i8.addView(imageView2, j0f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    i8.addView(linearLayout2, j0f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = n8f.b(context, 16.0f, i6, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, j0f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = n8f.b(context, 13.0f, lvb.y6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, j0f.r(-1, -2, 55));
                    linearLayout.addView(i8, j0f.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout i9 = io9.i(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232037);
                    jwb.s(imageView3, i6, resourceProvider, mode);
                    i9.addView(imageView3, j0f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    i9.addView(linearLayout3, j0f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = n8f.b(context, 16.0f, i6, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, j0f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = n8f.b(context, 13.0f, lvb.y6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : ag6.a0(null, null, 2131753118, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, j0f.r(-1, -2, 55));
                    linearLayout.addView(i9, j0f.o(-1, -2));
                }
                TextView b7 = n8f.b(context, 14.0f, lvb.y6, z4, r8);
                b7.setText(ag6.M0(2131753116, r8));
                i5.addView(b7, j0f.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = pl.M(16.0f);
                int i10 = lvb.d6;
                InsetDrawable d02 = lvb.d0(M5, S5.getThemedColor(i10));
                fwb M6 = jwb.M(i10);
                frameLayout4.setBackground(d02);
                jwb.j(frameLayout4, d02, M6, null, resourceProvider);
                hsb hsbVar2 = new hsb(context, S5.getResourceProvider());
                hsbVar2.f(ag6.M0(2131753121, null), true, false);
                int themedColor = S5.getThemedColor(i10);
                int i11 = lvb.i6;
                fg0 Z = lvb.Z(themedColor, S5.getThemedColor(i11), 16, 16);
                fwb M7 = jwb.M(i10);
                fwb M8 = jwb.M(i11);
                hsbVar2.setBackground(Z);
                jwb.j(hsbVar2, Z, M7, M8, resourceProvider);
                hsbVar2.setOnClickListener(new is7(hsbVar2, (byte) 1));
                frameLayout4.addView(hsbVar2, j0f.e(-1, -1, 119));
                i5.addView(frameLayout4, j0f.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = n8f.b(context, 14.0f, lvb.y6, false, null);
                b8.setText(ag6.a0(null, null, 2131753120, bjc.r(tL_urlAuthResultRequest2.bot)));
                i5.addView(b8, j0f.t(-1, -2, 55, 22, 6, 22, 20));
                hsbVar = hsbVar2;
            } else {
                hsbVar = null;
            }
            LinearLayout i12 = io9.i(context, 0);
            b61 b61Var3 = new b61(S5.getResourceProvider(), context, true);
            b61Var3.setRoundRadius(24);
            int i13 = lvb.p7;
            b61Var3.setColor(S5.getThemedColor(i13));
            if (b61Var3.getBackground() != null) {
                Drawable background = b61Var3.getBackground();
                fwb M9 = jwb.M(i13);
                b61Var3.setBackground(background);
                str4 = null;
                jwb.j(b61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            b61Var3.setText(ag6.M0(2131751561, str4));
            i12.addView(b61Var3, j0f.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            b61 b61Var4 = new b61(S5.getResourceProvider(), context, true);
            b61Var4.setRoundRadius(24);
            b61Var4.setText(ag6.M0(2131753109, null));
            i12.addView(b61Var4, j0f.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            i5.addView(i12, j0f.t(-1, -2, 7, 12, 12, 12, 8));
            h.x0 = new ax7(b61Var4);
            boolean[] zArr = {false};
            ly0[] ly0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            h.p0(lvb.a7);
            String[] strArr = {str2};
            hsb hsbVar3 = hsbVar;
            yw7 yw7Var = new yw7(iArr, b61Var4, b61Var3, tL_messages_requestUrlAuth, h, z, str, urlAuthResult2, strArr, z2, pw0Var, str6, resourceProvider);
            b61 b61Var5 = b61Var4;
            b61 b61Var6 = b61Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && nic.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i14 = 0;
                while (i14 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i14);
                    i14++;
                    Integer num = (Integer) obj;
                    b61Var = b61Var5;
                    b61Var2 = b61Var6;
                    if (nic.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        yw7Var.a(num);
                        break;
                    }
                    b61Var6 = b61Var2;
                    b61Var5 = b61Var;
                    arrayList3 = arrayList;
                }
            }
            b61Var = b61Var5;
            b61Var2 = b61Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new vh(h, frameLayout3, arrayList, iArr, yw7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final b61 b61Var7 = b61Var2;
            final b61 b61Var8 = b61Var;
            b61Var7.setOnClickListener(new k83(b61Var8, tL_messages_requestUrlAuth, zArr2, h, b61Var7, pw0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final bf bfVar = new bf(tL_urlAuthResultRequest2, strArr, context, i, new zw7(b61Var8, b61Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, hsbVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, pw0Var), S5, (byte) 7);
            final boolean z8 = z6;
            final boolean z9 = z3;
            b61Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!b61.this.R && !b61Var7.R) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                        final bf bfVar2 = bfVar;
                        if (z10) {
                            TLRPC.User f2 = nic.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                            String M0 = ag6.M0(2131753105, null);
                            qd qdVar = alertDialog$Builder.a;
                            qdVar.S = M0;
                            if (z8 && !z9) {
                                str7 = bjc.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            nd8 g = nd8.g();
                            qdVar.U = pl.U2(ag6.a0(null, null, 2131753102, str7, g.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = ag6.M0(2131753103, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new nd() {
                                @Override
                                public final void n(qd qdVar2, int i15) {
                                    byte b9 = r3;
                                    bf bfVar3 = bfVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            bfVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            bfVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.j(ag6.M0(2131753104, null), new nd() {
                                @Override
                                public final void n(qd qdVar2, int i15) {
                                    byte b9 = r3;
                                    bf bfVar3 = bfVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            bfVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            bfVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.c(-2);
                            alertDialog$Builder.o();
                            return;
                        }
                        bfVar2.run();
                    }
                }
            });
            h.setOnDismissListener(new lv0(zArr, inputtonconnectoauthsessionArr, ly0VarArr, new ly0[1]));
            ly0 ly0Var = a;
            if (ly0Var != null) {
                ly0Var.dismiss();
                a = null;
            }
            y75 y75Var = new y75(tL_urlAuthResultRequest2, h, ly0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, bfVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new xw7(context, strArr, tL_messages_requestUrlAuth, i, y75Var, str6, resourceProvider), false, new g86(zArr2, pw0Var, tL_messages_requestUrlAuth, i, (byte) 15), S5.getResourceProvider());
            } else {
                y75Var.run();
            }
        }
    }

    public static ly0 c(Context context, int i, ArrayList arrayList, String str, fkc fkcVar, boolean z, Runnable runnable, hvb hvbVar) {
        int i2;
        int i3;
        zb1 zb1Var;
        int i4;
        ly0[] ly0VarArr = new ly0[1];
        ly0 h = io9.h(1, null, context, false);
        LinearLayout i5 = io9.i(context, 1);
        h.N = i5;
        TextView textView = new TextView(context);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        jwb.X(textView, lvb.G6, hvbVar);
        i5.addView(textView, j0f.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, pl.M(19.0f), 0, pl.M(19.0f));
        i5.addView(linearLayout, j0f.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (nic.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        bf0[] bf0VarArr = new bf0[arrayList.size()];
        boolean z2 = true;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            String str2 = (String) arrayList.get(i6);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = pl.M(70.0f);
            int i7 = lvb.G6;
            ly0 ly0Var = h;
            int i8 = i6;
            ShapeDrawable K = lvb.K(M, lvb.p1(0.05f, lvb.v0(i7, hvbVar)));
            fwb K2 = jwb.K(0.05f, i7);
            frameLayout.setBackground(K);
            jwb.j(frameLayout, K, K2, null, hvbVar);
            qx3 f = ux3.f(str2);
            if (f == null) {
                zb1Var = new zb1(new asb(str2, 30.0f, pl.o()), hvbVar, (byte) 3);
                z2 = false;
            } else {
                zb1Var = f;
            }
            bf0 bf0Var = new bf0(context);
            bf0VarArr[i8] = bf0Var;
            bf0Var.getImageReceiver().d = i2;
            bf0Var.k(null, null, null, null, zb1Var, null);
            rt7.i(bf0Var);
            frameLayout.addView(bf0Var, j0f.e(40, 40, 17));
            if (i8 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, j0f.t(70, 70, 16, i4, 0, 0, 0));
            x6f.a(frameLayout);
            frameLayout.setOnClickListener(new d05(ly0VarArr, fkcVar, str2, (byte) 10));
            i6 = i8 + 1;
            h = ly0Var;
        }
        ly0 ly0Var2 = h;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        sw6.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new d75(arrayList, bf0VarArr, (byte) 12));
        if (z2) {
            i3 = 2131753100;
        } else {
            i3 = 2131753101;
        }
        textView.setText(ag6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        jwb.X(textView2, lvb.y6, hvbVar);
        textView2.setText(pl.O2(ag6.a0(null, null, 2131753108, str), lvb.Fi, null, null, false));
        i5.addView(textView2, j0f.t(-1, -2, 1, 0, 23, 0, 11));
        b61 i9 = wub.i(24, hvbVar, context, true);
        if (z) {
            i9.e();
            i9.setText(ag6.M0(2131752562, null));
        } else {
            int i10 = lvb.p7;
            i9.setColor(lvb.v0(i10, hvbVar));
            if (i9.getBackground() != null) {
                Drawable background = i9.getBackground();
                fwb M2 = jwb.M(i10);
                i9.setBackground(background);
                jwb.j(i9, background, M2, null, hvbVar);
            }
            i9.setText(ag6.M0(2131751561, null));
        }
        i5.addView(i9, j0f.t(-1, 48, 7, 12, 12, 12, 12));
        i9.setOnClickListener(new d05(i9, ly0VarArr, runnable, (byte) 11));
        ly0Var2.show();
        ly0VarArr[0] = ly0Var2;
        return ly0Var2;
    }
}
