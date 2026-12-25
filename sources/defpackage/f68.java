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
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;
public abstract class f68 {
    public static h01 a;

    public static b61 a() {
        Context context;
        Context context2;
        e T = LaunchActivity.T();
        HashSet hashSet = rz0.e1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            rz0 rz0Var = null;
            while (it.hasNext()) {
                rz0 rz0Var2 = (rz0) it.next();
                if (rz0Var2.d1) {
                    rz0Var = rz0Var2;
                }
            }
            if (rz0Var != null) {
                if (T != null && T.getParentActivity() != null) {
                    context2 = T.getParentActivity();
                } else {
                    context2 = LaunchActivity.N1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new b61(n41.a(context2), null);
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
                return new b61(n41.a(context), null);
            }
        }
        if (T != null && T.getLastSheet() != null && T.getLastSheet().j() != null) {
            return T.getLastSheet().j();
        }
        return b61.b0(T);
    }

    public static void b(boolean z, int i, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, ly0 ly0Var) {
        final Context context;
        z6c z6cVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        a4c a4cVar;
        String str4;
        d81 d81Var;
        d81 d81Var2;
        ArrayList arrayList;
        e T;
        String str5;
        e T2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (ly0Var == null || (!TextUtils.isEmpty(tLMethod_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(ly0Var.getOriginHost(), tLMethod_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (ly0Var != null) {
                        ly0Var.v("oauth_result_confirmed", ly0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e T3 = LaunchActivity.T();
                    if (T3 != null) {
                        k31.w(T3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : uo6.M0(2131743274, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, uo6.M0(2131753081, null), cn.P2(d7c.v0(null, d7c.pj, false), uo6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753080 : 2131753082, str5))).j();
                }
                if (ly0Var != null) {
                    ly0Var.v("oauth_result_confirmed", ly0.x(null, "result_url"));
                } else if (z && (T2 = LaunchActivity.T()) != null && (context2 = T2.getContext()) != null) {
                    cn.h3(new zi1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (ly0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(tLMethod_messages_requestUrlAuth.url)) {
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    el.n0(T4, tLMethod_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (T = LaunchActivity.T()) != null) {
                el.n0(T, str, false, urlAuthResult2 == null);
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e T5 = LaunchActivity.T();
            if (T5 == null || (context = T5.getContext()) == null) {
                return;
            }
            z6c resourceProvider = T5.getResourceProvider();
            h01 h = hd9.h(1, T5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.Q = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (yuc.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new iv7((byte) 3));
            boolean z6 = tLMethod_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = cn.M(14.0f);
            int i3 = d7c.c5;
            Drawable Z = d7c.Z(M, T5.getThemedColor(i3));
            b8c M2 = f8c.M(i3);
            frameLayout3.setBackground(Z);
            f8c.j(frameLayout3, Z, M2, null, resourceProvider);
            yg0 yg0Var = new yg0(context);
            yg0Var.setRoundRadius(cn.M(14.0f));
            yg0Var.getImageReceiver().E0 = true;
            le0 le0Var = new le0((z6c) null);
            final int[] iArr = {i};
            TLRPC.User f = yuc.h(iArr[0]).f();
            le0Var.q(f);
            yg0Var.g(f, le0Var);
            frameLayout3.addView(yg0Var, eff.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = d7c.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            f8c.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230877);
            frameLayout3.addView(imageView, eff.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, eff.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(cn.M(8.0f), cn.M(4.0f), cn.M(8.0f), 0);
            frameLayout.addView(frameLayout2, eff.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            slf.a(frameLayout2);
            if (arrayList3.size() <= 1 || tLMethod_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = hd9.j(context, 1);
            frameLayout.addView(j, eff.e(-1, -1, 119));
            yg0 yg0Var2 = new yg0(context);
            yg0Var2.setRoundRadius(cn.M(40.0f));
            le0 le0Var2 = new le0((z6c) null);
            le0Var2.q(tL_urlAuthResultRequest2.bot);
            yg0Var2.g(tL_urlAuthResultRequest2.bot, le0Var2);
            j.addView(yg0Var2, eff.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    z6cVar = null;
                    str3 = uo6.M0(2131743274, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    z6cVar = null;
                }
            } else {
                z6cVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            int i5 = d7c.d5;
            TextView b = eof.b(context, 20.0f, i5, true, z6cVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(cn.Q2(uo6.a0(null, null, 2131753068, str3), d7c.xi, T5.getResourceProvider(), null, false));
            j.addView(b, eff.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = eof.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(cn.W2(uo6.M0(z7 ? 2131753089 : z6 ? 2131753087 : 2131753069, null)));
            j.addView(b2, eff.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = cn.M(16.0f);
                int i6 = d7c.X5;
                Drawable b0 = d7c.b0(M3, T5.getThemedColor(i6));
                b8c M4 = f8c.M(i6);
                linearLayout.setBackground(b0);
                f8c.j(linearLayout, b0, M4, null, resourceProvider);
                j.addView(linearLayout, eff.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = hd9.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232038);
                    f8c.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, eff.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, eff.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = eof.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, eff.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = eof.b(context, 13.0f, d7c.s6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, eff.r(-1, -2, 55));
                    linearLayout.addView(j2, eff.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = hd9.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232044);
                    f8c.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, eff.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, eff.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = eof.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, eff.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = eof.b(context, 13.0f, d7c.s6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : uo6.a0(null, null, 2131753088, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, eff.r(-1, -2, 55));
                    linearLayout.addView(j3, eff.o(-1, -2));
                }
                TextView b7 = eof.b(context, 14.0f, d7c.s6, z4, r8);
                b7.setText(uo6.M0(2131753086, r8));
                j.addView(b7, eff.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = cn.M(16.0f);
                int i7 = d7c.X5;
                InsetDrawable b02 = d7c.b0(M5, T5.getThemedColor(i7));
                b8c M6 = f8c.M(i7);
                frameLayout4.setBackground(b02);
                f8c.j(frameLayout4, b02, M6, null, resourceProvider);
                a4c a4cVar2 = new a4c(context, T5.getResourceProvider());
                a4cVar2.f(uo6.M0(2131753091, null), true, false);
                int themedColor = T5.getThemedColor(i7);
                int i8 = d7c.c6;
                k3a X = d7c.X(themedColor, T5.getThemedColor(i8), 16, 16);
                b8c M7 = f8c.M(i7);
                b8c M8 = f8c.M(i8);
                a4cVar2.setBackground(X);
                f8c.j(a4cVar2, X, M7, M8, resourceProvider);
                a4cVar2.setOnClickListener(new tw6(a4cVar2, (byte) 7));
                frameLayout4.addView(a4cVar2, eff.e(-1, -1, 119));
                j.addView(frameLayout4, eff.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = eof.b(context, 14.0f, d7c.s6, false, null);
                b8.setText(uo6.a0(null, null, 2131753090, lvc.r(tL_urlAuthResultRequest2.bot)));
                j.addView(b8, eff.t(-1, -2, 55, 22, 6, 22, 20));
                a4cVar = a4cVar2;
            } else {
                a4cVar = null;
            }
            LinearLayout j4 = hd9.j(context, 0);
            d81 d81Var3 = new d81(T5.getResourceProvider(), context, true);
            d81Var3.setRoundRadius(24);
            int i9 = d7c.j7;
            d81Var3.setColor(T5.getThemedColor(i9));
            if (d81Var3.getBackground() != null) {
                Drawable background = d81Var3.getBackground();
                b8c M9 = f8c.M(i9);
                d81Var3.setBackground(background);
                str4 = null;
                f8c.j(d81Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            d81Var3.setText(uo6.M0(2131751527, str4));
            j4.addView(d81Var3, eff.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            d81 d81Var4 = new d81(T5.getResourceProvider(), context, true);
            d81Var4.setRoundRadius(24);
            d81Var4.setText(uo6.M0(2131753079, null));
            j4.addView(d81Var4, eff.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            j.addView(j4, eff.t(-1, -2, 7, 12, 12, 12, 8));
            h.A0 = new e68(d81Var4);
            boolean[] zArr = {false};
            h01[] h01VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            h.p0(d7c.U6);
            String[] strArr = {str2};
            a4c a4cVar3 = a4cVar;
            c68 c68Var = new c68(iArr, d81Var4, d81Var3, tLMethod_messages_requestUrlAuth, h, z, str, urlAuthResult2, strArr, z2, ly0Var, str6, resourceProvider);
            d81 d81Var5 = d81Var4;
            d81 d81Var6 = d81Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && yuc.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    d81Var = d81Var5;
                    d81Var2 = d81Var6;
                    if (yuc.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        c68Var.a(num);
                        break;
                    }
                    d81Var6 = d81Var2;
                    d81Var5 = d81Var;
                    arrayList3 = arrayList;
                }
            }
            d81Var = d81Var5;
            d81Var2 = d81Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new ij(h, frameLayout3, arrayList, iArr, c68Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final d81 d81Var7 = d81Var2;
            final d81 d81Var8 = d81Var;
            d81Var7.setOnClickListener(new ob3(d81Var8, tLMethod_messages_requestUrlAuth, zArr2, h, d81Var7, ly0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final pg pgVar = new pg(tL_urlAuthResultRequest2, strArr, context, i, new d68(d81Var8, d81Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tLMethod_messages_requestUrlAuth, strArr, a4cVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, ly0Var), T5, (byte) 8);
            final boolean z8 = z6;
            final boolean z9 = z3;
            d81Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!d81.this.U && !d81Var7.U) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                        final pg pgVar2 = pgVar;
                        if (z10) {
                            TLRPC.User f2 = yuc.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T5.getResourceProvider(), context);
                            String M0 = uo6.M0(2131753075, null);
                            ef efVar = alertDialog$Builder.a;
                            efVar.V = M0;
                            if (z8 && !z9) {
                                str7 = lvc.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            an8 g = an8.g();
                            efVar.X = cn.W2(uo6.a0(null, null, 2131753072, str7, g.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = uo6.M0(2131753073, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new we() {
                                @Override
                                public final void y(ef efVar2, int i11) {
                                    byte b9 = r3;
                                    pg pgVar3 = pgVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            pgVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            pgVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.j(uo6.M0(2131753074, null), new we() {
                                @Override
                                public final void y(ef efVar2, int i11) {
                                    byte b9 = r3;
                                    pg pgVar3 = pgVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            pgVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            pgVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.c(-2);
                            alertDialog$Builder.o();
                            return;
                        }
                        pgVar2.run();
                    }
                }
            });
            h.setOnDismissListener(new hx0(zArr, inputtonconnectoauthsessionArr, h01VarArr, new h01[1]));
            h01 h01Var = a;
            if (h01Var != null) {
                h01Var.dismiss();
                a = null;
            }
            yf5 yf5Var = new yf5(tL_urlAuthResultRequest2, h, h01VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, pgVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new b68(context, strArr, tLMethod_messages_requestUrlAuth, i, yf5Var, str6, resourceProvider), false, new bh6(zArr2, ly0Var, tLMethod_messages_requestUrlAuth, i, (byte) 15), T5.getResourceProvider());
            } else {
                yf5Var.run();
            }
        }
    }

    public static h01 c(Context context, int i, ArrayList arrayList, String str, cxc cxcVar, boolean z, Runnable runnable, z6c z6cVar) {
        int i2;
        int i3;
        ae1 ae1Var;
        int i4;
        h01[] h01VarArr = new h01[1];
        h01 h = hd9.h(1, null, context, false);
        LinearLayout j = hd9.j(context, 1);
        h.Q = j;
        TextView textView = new TextView(context);
        textView.setTypeface(cn.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        f8c.X(textView, d7c.A6, z6cVar);
        j.addView(textView, eff.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, cn.M(19.0f), 0, cn.M(19.0f));
        j.addView(linearLayout, eff.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (yuc.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        yg0[] yg0VarArr = new yg0[arrayList.size()];
        boolean z2 = true;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            String str2 = (String) arrayList.get(i5);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = cn.M(70.0f);
            int i6 = d7c.A6;
            h01 h01Var = h;
            int i7 = i5;
            ShapeDrawable I = d7c.I(M, d7c.q1(0.05f, d7c.u0(i6, z6cVar)));
            b8c K = f8c.K(0.05f, i6);
            frameLayout.setBackground(I);
            f8c.j(frameLayout, I, K, null, z6cVar);
            o24 f = s24.f(str2);
            if (f == null) {
                ae1Var = new ae1(new t3c(str2, 30.0f, cn.o()), z6cVar, false, (byte) 3);
                z2 = false;
            } else {
                ae1Var = f;
            }
            yg0 yg0Var = new yg0(context);
            yg0VarArr[i7] = yg0Var;
            yg0Var.getImageReceiver().d = i2;
            yg0Var.k(null, null, null, null, ae1Var, null);
            v28.i(yg0Var);
            frameLayout.addView(yg0Var, eff.e(40, 40, 17));
            if (i7 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, eff.t(70, 70, 16, i4, 0, 0, 0));
            slf.a(frameLayout);
            frameLayout.setOnClickListener(new o75(h01VarArr, cxcVar, str2, (byte) 10));
            i5 = i7 + 1;
            h = h01Var;
        }
        h01 h01Var2 = h;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        i57.e0(i2).n0(tL_inputStickerSetShortName, null, false, false, new fe5(arrayList, yg0VarArr, (byte) 16));
        if (z2) {
            i3 = 2131753070;
        } else {
            i3 = 2131753071;
        }
        textView.setText(uo6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        f8c.X(textView2, d7c.s6, z6cVar);
        textView2.setText(cn.Q2(uo6.a0(null, null, 2131753078, str), d7c.xi, null, null, false));
        j.addView(textView2, eff.t(-1, -2, 1, 0, 23, 0, 11));
        d81 g = bxb.g(24, z6cVar, context, true);
        if (z) {
            g.e();
            g.setText(uo6.M0(2131752532, null));
        } else {
            int i8 = d7c.j7;
            g.setColor(d7c.u0(i8, z6cVar));
            if (g.getBackground() != null) {
                Drawable background = g.getBackground();
                b8c M2 = f8c.M(i8);
                g.setBackground(background);
                f8c.j(g, background, M2, null, z6cVar);
            }
            g.setText(uo6.M0(2131751527, null));
        }
        j.addView(g, eff.t(-1, 48, 7, 12, 12, 12, 12));
        g.setOnClickListener(new o75(g, h01VarArr, runnable, (byte) 11));
        h01Var2.show();
        h01VarArr[0] = h01Var2;
        return h01Var2;
    }
}
