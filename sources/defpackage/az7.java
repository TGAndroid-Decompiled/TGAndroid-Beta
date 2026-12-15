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
public abstract class az7 {
    public static vy0 a;

    public static m41 a() {
        Context context;
        Context context2;
        e S = LaunchActivity.S();
        HashSet hashSet = fy0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            fy0 fy0Var = null;
            while (it.hasNext()) {
                fy0 fy0Var2 = (fy0) it.next();
                if (fy0Var2.a1) {
                    fy0Var = fy0Var2;
                }
            }
            if (fy0Var != null) {
                if (S != null && S.getParentActivity() != null) {
                    context2 = S.getParentActivity();
                } else {
                    context2 = LaunchActivity.I1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new m41(x21.a(context2), null);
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
                    context = LaunchActivity.I1;
                    if (context == null) {
                        context = a.b;
                    }
                }
                return new m41(x21.a(context), null);
            }
        }
        if (S != null && S.getLastSheet() != null && S.getLastSheet().j() != null) {
            return S.getLastSheet().j();
        }
        return m41.b0(S);
    }

    public static void b(boolean z, int i, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, zw0 zw0Var) {
        final Context context;
        yxb yxbVar;
        String str3;
        FrameLayout frameLayout;
        boolean z3;
        ?? r9;
        avb avbVar;
        String str4;
        o61 o61Var;
        o61 o61Var2;
        ArrayList arrayList;
        e S;
        String str5;
        e S2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (zw0Var == null || (!TextUtils.isEmpty(tL_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(zw0Var.getOriginHost(), tL_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (zw0Var != null) {
                        zw0Var.v("oauth_result_confirmed", zw0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        v11.w(S3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z4 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z4) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : hi6.M0(2131743383, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, hi6.M0(2131753113, null), bm.O2(cyb.v0(null, cyb.pj, false), hi6.a0(null, null, z4 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753112 : 2131753114, str5))).j();
                }
                if (zw0Var != null) {
                    zw0Var.v("oauth_result_confirmed", zw0.x(null, "result_url"));
                } else if (z && (S2 = LaunchActivity.S()) != null && (context2 = S2.getContext()) != null) {
                    bm.g3(new jh1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (zw0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    dk.n0(S4, tL_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (S = LaunchActivity.S()) != null) {
                dk.n0(S, str, false, urlAuthResult2 == null);
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e S5 = LaunchActivity.S();
            if (S5 == null || (context = S5.getContext()) == null) {
                return;
            }
            yxb resourceProvider = S5.getResourceProvider();
            vy0 g = ps9.g(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout2 = new FrameLayout(context);
            g.N = frameLayout2;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (dlc.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new ns7((byte) 2));
            boolean z5 = tL_messages_requestUrlAuth.peer != null;
            final boolean z6 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout3 = new FrameLayout(context);
            FrameLayout frameLayout4 = new FrameLayout(context);
            int M = bm.M(14.0f);
            int i3 = cyb.c5;
            Drawable Y = cyb.Y(M, S5.getThemedColor(i3));
            azb M2 = ezb.M(i3);
            frameLayout4.setBackground(Y);
            ezb.j(frameLayout4, Y, M2, null, resourceProvider);
            mf0 mf0Var = new mf0(context);
            mf0Var.setRoundRadius(bm.M(14.0f));
            mf0Var.getImageReceiver().B0 = true;
            ad0 ad0Var = new ad0((yxb) null);
            final int[] iArr = {i};
            TLRPC.User f = dlc.h(iArr[0]).f();
            ad0Var.q(f);
            mf0Var.g(f, ad0Var);
            frameLayout4.addView(mf0Var, h3f.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = cyb.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ezb.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230876);
            frameLayout4.addView(imageView, h3f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout3.addView(frameLayout4, h3f.e(52, 28, 17));
            frameLayout3.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
            frameLayout2.addView(frameLayout3, h3f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            r9f.a(frameLayout3);
            if (arrayList2.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout3.setVisibility(8);
            }
            LinearLayout i5 = ps9.i(context, 1);
            frameLayout2.addView(i5, h3f.e(-1, -1, 119));
            mf0 mf0Var2 = new mf0(context);
            mf0Var2.setRoundRadius(bm.M(40.0f));
            ad0 ad0Var2 = new ad0((yxb) null);
            ad0Var2.q(tL_urlAuthResultRequest2.bot);
            mf0Var2.g(tL_urlAuthResultRequest2.bot, ad0Var2);
            i5.addView(mf0Var2, h3f.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    yxbVar = null;
                    str3 = hi6.M0(2131743383, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    yxbVar = null;
                }
            } else {
                yxbVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            final String str6 = str3;
            int i6 = cyb.d5;
            TextView b = kbf.b(context, 20.0f, i6, true, yxbVar);
            b.setGravity(17);
            b.setText(bm.P2(hi6.a0(null, null, 2131753100, str6), cyb.xi, S5.getResourceProvider(), null, false));
            i5.addView(b, h3f.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = kbf.b(context, 14.0f, i6, false, null);
            b2.setGravity(17);
            b2.setText(bm.V2(hi6.M0(z6 ? 2131753121 : z5 ? 2131753119 : 2131753101, null)));
            i5.addView(b2, h3f.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                frameLayout = frameLayout4;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = bm.M(16.0f);
                int i7 = cyb.X5;
                Drawable a0 = cyb.a0(M3, S5.getThemedColor(i7));
                azb M4 = ezb.M(i7);
                linearLayout.setBackground(a0);
                ezb.j(linearLayout, a0, M4, null, resourceProvider);
                i5.addView(linearLayout, h3f.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    frameLayout = frameLayout4;
                } else {
                    LinearLayout i8 = ps9.i(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232033);
                    ezb.s(imageView2, i6, resourceProvider, mode);
                    i8.addView(imageView2, h3f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    i8.addView(linearLayout2, h3f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = kbf.b(context, 16.0f, i6, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, h3f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = kbf.b(context, 13.0f, cyb.s6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    frameLayout = frameLayout4;
                    linearLayout2.addView(b4, h3f.r(-1, -2, 55));
                    linearLayout.addView(i8, h3f.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    z3 = false;
                    r9 = 0;
                } else {
                    LinearLayout i9 = ps9.i(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232039);
                    ezb.s(imageView3, i6, resourceProvider, mode);
                    i9.addView(imageView3, h3f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    i9.addView(linearLayout3, h3f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = kbf.b(context, 16.0f, i6, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, h3f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    z3 = false;
                    r9 = 0;
                    TextView b6 = kbf.b(context, 13.0f, cyb.s6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : hi6.a0(null, null, 2131753120, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, h3f.r(-1, -2, 55));
                    linearLayout.addView(i9, h3f.o(-1, -2));
                }
                TextView b7 = kbf.b(context, 14.0f, cyb.s6, z3, r9);
                b7.setText(hi6.M0(2131753118, r9));
                i5.addView(b7, h3f.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout5 = new FrameLayout(context);
                int M5 = bm.M(16.0f);
                int i10 = cyb.X5;
                InsetDrawable a02 = cyb.a0(M5, S5.getThemedColor(i10));
                azb M6 = ezb.M(i10);
                frameLayout5.setBackground(a02);
                ezb.j(frameLayout5, a02, M6, null, resourceProvider);
                avb avbVar2 = new avb(context, S5.getResourceProvider());
                avbVar2.f(hi6.M0(2131753123, null), true, false);
                int themedColor = S5.getThemedColor(i10);
                int i11 = cyb.c6;
                wv9 W = cyb.W(themedColor, S5.getThemedColor(i11), 16, 16);
                azb M7 = ezb.M(i10);
                azb M8 = ezb.M(i11);
                avbVar2.setBackground(W);
                ezb.j(avbVar2, W, M7, M8, resourceProvider);
                avbVar2.setOnClickListener(new dc7(avbVar2, (byte) 4));
                frameLayout5.addView(avbVar2, h3f.e(-1, -1, 119));
                i5.addView(frameLayout5, h3f.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = kbf.b(context, 14.0f, cyb.s6, false, null);
                b8.setText(hi6.a0(null, null, 2131753122, rlc.r(tL_urlAuthResultRequest2.bot)));
                i5.addView(b8, h3f.t(-1, -2, 55, 22, 6, 22, 20));
                avbVar = avbVar2;
            } else {
                avbVar = null;
            }
            LinearLayout i12 = ps9.i(context, 0);
            o61 o61Var3 = new o61(S5.getResourceProvider(), context, true);
            o61Var3.setRoundRadius(24);
            int i13 = cyb.j7;
            o61Var3.setColor(S5.getThemedColor(i13));
            if (o61Var3.getBackground() != null) {
                Drawable background = o61Var3.getBackground();
                azb M9 = ezb.M(i13);
                o61Var3.setBackground(background);
                str4 = null;
                ezb.j(o61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            o61Var3.setText(hi6.M0(2131751563, str4));
            i12.addView(o61Var3, h3f.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            o61 o61Var4 = new o61(S5.getResourceProvider(), context, true);
            o61Var4.setRoundRadius(24);
            o61Var4.setText(hi6.M0(2131753111, null));
            i12.addView(o61Var4, h3f.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            i5.addView(i12, h3f.t(-1, -2, 7, 12, 12, 12, 8));
            g.x0 = new zy7(o61Var4);
            boolean[] zArr = {false};
            vy0[] vy0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            g.p0(cyb.U6);
            String[] strArr = {str2};
            avb avbVar3 = avbVar;
            final boolean z7 = z5;
            ArrayList arrayList3 = arrayList2;
            xy7 xy7Var = new xy7(iArr, o61Var4, o61Var3, tL_messages_requestUrlAuth, g, z, str, urlAuthResult2, strArr, z2, zw0Var, str6, resourceProvider);
            o61 o61Var5 = o61Var4;
            o61 o61Var6 = o61Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && dlc.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i14 = 0;
                while (i14 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i14);
                    i14++;
                    Integer num = (Integer) obj;
                    o61Var = o61Var5;
                    o61Var2 = o61Var6;
                    if (dlc.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        xy7Var.a(num);
                        break;
                    }
                    o61Var6 = o61Var2;
                    o61Var5 = o61Var;
                    arrayList3 = arrayList;
                }
            }
            o61Var = o61Var5;
            o61Var2 = o61Var6;
            arrayList = arrayList3;
            frameLayout3.setOnClickListener(new hi(g, frameLayout, arrayList, iArr, xy7Var, (byte) 11));
            boolean[] zArr2 = new boolean[1];
            final o61 o61Var7 = o61Var2;
            final o61 o61Var8 = o61Var;
            o61Var7.setOnClickListener(new g93(o61Var8, tL_messages_requestUrlAuth, zArr2, g, o61Var7, zw0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final of ofVar = new of(tL_urlAuthResultRequest2, strArr, context, i, new yy7(o61Var8, o61Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, avbVar3, zArr3, zArr, iArr, zArr2, g, str6, resourceProvider, z, str, zw0Var), S5, (byte) 7);
            o61Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!o61.this.R && !o61Var7.R) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z8 = tL_urlAuthResultRequest3.request_phone_number;
                        final of ofVar2 = ofVar;
                        if (z8) {
                            TLRPC.User f2 = dlc.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                            String M0 = hi6.M0(2131753107, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (z7 && !z6) {
                                str7 = rlc.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            vf8 g2 = vf8.g();
                            deVar.U = bm.V2(hi6.a0(null, null, 2131753104, str7, g2.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = hi6.M0(2131753105, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new vd() {
                                @Override
                                public final void o(de deVar2, int i15) {
                                    byte b9 = r3;
                                    of ofVar3 = ofVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            ofVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            ofVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.j(hi6.M0(2131753106, null), new vd() {
                                @Override
                                public final void o(de deVar2, int i15) {
                                    byte b9 = r3;
                                    of ofVar3 = ofVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            ofVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            ofVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.c(-2);
                            alertDialog$Builder.o();
                            return;
                        }
                        ofVar2.run();
                    }
                }
            });
            g.setOnDismissListener(new vv0(zArr, inputtonconnectoauthsessionArr, vy0VarArr, new vy0[1]));
            vy0 vy0Var = a;
            if (vy0Var != null) {
                vy0Var.dismiss();
                a = null;
            }
            ba5 ba5Var = new ba5(tL_urlAuthResultRequest2, g, vy0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, ofVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new wy7(context, strArr, tL_messages_requestUrlAuth, i, ba5Var, str6, resourceProvider), false, new na6(zArr2, zw0Var, tL_messages_requestUrlAuth, i, (byte) 17), S5.getResourceProvider());
            } else {
                ba5Var.run();
            }
        }
    }

    public static vy0 c(Context context, int i, ArrayList arrayList, String str, xmc xmcVar, boolean z, Runnable runnable, yxb yxbVar) {
        int i2;
        int i3;
        mc1 mc1Var;
        int i4;
        vy0[] vy0VarArr = new vy0[1];
        vy0 g = ps9.g(1, null, context, false);
        LinearLayout i5 = ps9.i(context, 1);
        g.N = i5;
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        ezb.X(textView, cyb.A6, yxbVar);
        i5.addView(textView, h3f.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, bm.M(19.0f), 0, bm.M(19.0f));
        i5.addView(linearLayout, h3f.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (dlc.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        mf0[] mf0VarArr = new mf0[arrayList.size()];
        boolean z2 = true;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            String str2 = (String) arrayList.get(i6);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = bm.M(70.0f);
            int i7 = cyb.A6;
            vy0 vy0Var = g;
            int i8 = i6;
            ShapeDrawable H = cyb.H(M, cyb.p1(0.05f, cyb.u0(i7, yxbVar)));
            azb K = ezb.K(0.05f, i7);
            frameLayout.setBackground(H);
            ezb.j(frameLayout, H, K, null, yxbVar);
            my3 f = qy3.f(str2);
            if (f == null) {
                mc1Var = new mc1(new tub(str2, 30.0f, bm.o()), yxbVar, (byte) 3);
                z2 = false;
            } else {
                mc1Var = f;
            }
            mf0 mf0Var = new mf0(context);
            mf0VarArr[i8] = mf0Var;
            mf0Var.getImageReceiver().d = i2;
            mf0Var.k(null, null, null, null, mc1Var, null);
            rv7.i(mf0Var);
            frameLayout.addView(mf0Var, h3f.e(40, 40, 17));
            if (i8 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, h3f.t(70, 70, 16, i4, 0, 0, 0));
            r9f.a(frameLayout);
            frameLayout.setOnClickListener(new tx4(vy0VarArr, xmcVar, str2, (byte) 11));
            i6 = i8 + 1;
            g = vy0Var;
        }
        vy0 vy0Var2 = g;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        py6.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new l85(arrayList, mf0VarArr, (byte) 14));
        if (z2) {
            i3 = 2131753102;
        } else {
            i3 = 2131753103;
        }
        textView.setText(hi6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        ezb.X(textView2, cyb.s6, yxbVar);
        textView2.setText(bm.P2(hi6.a0(null, null, 2131753110, str), cyb.xi, null, null, false));
        i5.addView(textView2, h3f.t(-1, -2, 1, 0, 23, 0, 11));
        o61 i9 = j4c.i(24, yxbVar, context, true);
        if (z) {
            i9.e();
            i9.setText(hi6.M0(2131752564, null));
        } else {
            int i10 = cyb.j7;
            i9.setColor(cyb.u0(i10, yxbVar));
            if (i9.getBackground() != null) {
                Drawable background = i9.getBackground();
                azb M2 = ezb.M(i10);
                i9.setBackground(background);
                ezb.j(i9, background, M2, null, yxbVar);
            }
            i9.setText(hi6.M0(2131751563, null));
        }
        i5.addView(i9, h3f.t(-1, 48, 7, 12, 12, 12, 12));
        i9.setOnClickListener(new tx4(i9, vy0VarArr, runnable, (byte) 12));
        vy0Var2.show();
        vy0VarArr[0] = vy0Var2;
        return vy0Var2;
    }
}
