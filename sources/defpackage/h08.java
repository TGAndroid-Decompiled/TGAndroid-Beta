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
public abstract class h08 {
    public static ry0 a;

    public static j41 a() {
        Context context;
        Context context2;
        e T = LaunchActivity.T();
        HashSet hashSet = by0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            by0 by0Var = null;
            while (it.hasNext()) {
                by0 by0Var2 = (by0) it.next();
                if (by0Var2.a1) {
                    by0Var = by0Var2;
                }
            }
            if (by0Var != null) {
                if (T != null && T.getParentActivity() != null) {
                    context2 = T.getParentActivity();
                } else {
                    context2 = LaunchActivity.L1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new j41(u21.a(context2), null);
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
                if (T != null && T.getParentActivity() != null) {
                    context = T.getParentActivity();
                } else {
                    context = LaunchActivity.L1;
                    if (context == null) {
                        context = a.b;
                    }
                }
                return new j41(u21.a(context), null);
            }
        }
        if (T != null && T.getLastSheet() != null && T.getLastSheet().j() != null) {
            return T.getLastSheet().j();
        }
        return j41.b0(T);
    }

    public static void b(boolean z, int i, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, vw0 vw0Var) {
        final Context context;
        k0c k0cVar;
        String str3;
        boolean z3;
        ?? r9;
        boolean z4;
        kxb kxbVar;
        String str4;
        l61 l61Var;
        l61 l61Var2;
        ArrayList arrayList;
        e T;
        String str5;
        e T2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (vw0Var == null || (!TextUtils.isEmpty(tLMethod_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(vw0Var.getOriginHost(), tLMethod_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (vw0Var != null) {
                        vw0Var.v("oauth_result_confirmed", vw0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e T3 = LaunchActivity.T();
                    if (T3 != null) {
                        s11.w(T3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : wi6.M0(2131743302, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, wi6.M0(2131753113, null), bm.P2(p0c.v0(null, p0c.pj, false), wi6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753112 : 2131753114, str5))).j();
                }
                if (vw0Var != null) {
                    vw0Var.v("oauth_result_confirmed", vw0.x(null, "result_url"));
                } else if (z && (T2 = LaunchActivity.T()) != null && (context2 = T2.getContext()) != null) {
                    bm.h3(new gh1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (vw0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(tLMethod_messages_requestUrlAuth.url)) {
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    dk.n0(T4, tLMethod_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (T = LaunchActivity.T()) != null) {
                dk.n0(T, str, false, urlAuthResult2 == null);
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e T5 = LaunchActivity.T();
            if (T5 == null || (context = T5.getContext()) == null) {
                return;
            }
            k0c resourceProvider = T5.getResourceProvider();
            ry0 g = nu9.g(1, T5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            g.N = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (znc.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new wt7((byte) 2));
            boolean z6 = tLMethod_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = bm.M(14.0f);
            int i3 = p0c.c5;
            Drawable Z = p0c.Z(M, T5.getThemedColor(i3));
            n1c M2 = r1c.M(i3);
            frameLayout3.setBackground(Z);
            r1c.j(frameLayout3, Z, M2, null, resourceProvider);
            mf0 mf0Var = new mf0(context);
            mf0Var.setRoundRadius(bm.M(14.0f));
            mf0Var.getImageReceiver().B0 = true;
            ad0 ad0Var = new ad0((k0c) null);
            final int[] iArr = {i};
            TLRPC.User f = znc.h(iArr[0]).f();
            ad0Var.q(f);
            mf0Var.g(f, ad0Var);
            frameLayout3.addView(mf0Var, n6f.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = p0c.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            r1c.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230876);
            frameLayout3.addView(imageView, n6f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, n6f.e(52, 28, 17));
            frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
            frameLayout.addView(frameLayout2, n6f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            bdf.a(frameLayout2);
            if (arrayList2.size() <= 1 || tLMethod_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout i5 = nu9.i(context, 1);
            frameLayout.addView(i5, n6f.e(-1, -1, 119));
            mf0 mf0Var2 = new mf0(context);
            mf0Var2.setRoundRadius(bm.M(40.0f));
            ad0 ad0Var2 = new ad0((k0c) null);
            ad0Var2.q(tL_urlAuthResultRequest2.bot);
            mf0Var2.g(tL_urlAuthResultRequest2.bot, ad0Var2);
            i5.addView(mf0Var2, n6f.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    k0cVar = null;
                    str3 = wi6.M0(2131743302, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    k0cVar = null;
                }
            } else {
                k0cVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            final String str6 = str3;
            int i6 = p0c.d5;
            TextView b = sef.b(context, 20.0f, i6, true, k0cVar);
            b.setGravity(17);
            ArrayList arrayList3 = arrayList2;
            b.setText(bm.Q2(wi6.a0(null, null, 2131753100, str6), p0c.xi, T5.getResourceProvider(), null, false));
            i5.addView(b, n6f.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = sef.b(context, 14.0f, i6, false, null);
            b2.setGravity(17);
            b2.setText(bm.W2(wi6.M0(z7 ? 2131753121 : z6 ? 2131753119 : 2131753101, null)));
            i5.addView(b2, n6f.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = bm.M(16.0f);
                int i7 = p0c.X5;
                Drawable b0 = p0c.b0(M3, T5.getThemedColor(i7));
                n1c M4 = r1c.M(i7);
                linearLayout.setBackground(b0);
                r1c.j(linearLayout, b0, M4, null, resourceProvider);
                i5.addView(linearLayout, n6f.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout i8 = nu9.i(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232037);
                    r1c.s(imageView2, i6, resourceProvider, mode);
                    i8.addView(imageView2, n6f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    i8.addView(linearLayout2, n6f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = sef.b(context, 16.0f, i6, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, n6f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = sef.b(context, 13.0f, p0c.s6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, n6f.r(-1, -2, 55));
                    linearLayout.addView(i8, n6f.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r9 = 0;
                    z4 = false;
                } else {
                    LinearLayout i9 = nu9.i(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232043);
                    r1c.s(imageView3, i6, resourceProvider, mode);
                    i9.addView(imageView3, n6f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    i9.addView(linearLayout3, n6f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = sef.b(context, 16.0f, i6, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, n6f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r9 = 0;
                    z4 = false;
                    TextView b6 = sef.b(context, 13.0f, p0c.s6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : wi6.a0(null, null, 2131753120, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, n6f.r(-1, -2, 55));
                    linearLayout.addView(i9, n6f.o(-1, -2));
                }
                TextView b7 = sef.b(context, 14.0f, p0c.s6, z4, r9);
                b7.setText(wi6.M0(2131753118, r9));
                i5.addView(b7, n6f.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = bm.M(16.0f);
                int i10 = p0c.X5;
                InsetDrawable b02 = p0c.b0(M5, T5.getThemedColor(i10));
                n1c M6 = r1c.M(i10);
                frameLayout4.setBackground(b02);
                r1c.j(frameLayout4, b02, M6, null, resourceProvider);
                kxb kxbVar2 = new kxb(context, T5.getResourceProvider());
                kxbVar2.f(wi6.M0(2131753123, null), true, false);
                int themedColor = T5.getThemedColor(i10);
                int i11 = p0c.c6;
                tx9 X = p0c.X(themedColor, T5.getThemedColor(i11), 16, 16);
                n1c M7 = r1c.M(i10);
                n1c M8 = r1c.M(i11);
                kxbVar2.setBackground(X);
                r1c.j(kxbVar2, X, M7, M8, resourceProvider);
                kxbVar2.setOnClickListener(new v17(kxbVar2, (byte) 5));
                frameLayout4.addView(kxbVar2, n6f.e(-1, -1, 119));
                i5.addView(frameLayout4, n6f.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = sef.b(context, 14.0f, p0c.s6, false, null);
                b8.setText(wi6.a0(null, null, 2131753122, moc.r(tL_urlAuthResultRequest2.bot)));
                i5.addView(b8, n6f.t(-1, -2, 55, 22, 6, 22, 20));
                kxbVar = kxbVar2;
            } else {
                kxbVar = null;
            }
            LinearLayout i12 = nu9.i(context, 0);
            l61 l61Var3 = new l61(T5.getResourceProvider(), context, true);
            l61Var3.setRoundRadius(24);
            int i13 = p0c.j7;
            l61Var3.setColor(T5.getThemedColor(i13));
            if (l61Var3.getBackground() != null) {
                Drawable background = l61Var3.getBackground();
                n1c M9 = r1c.M(i13);
                l61Var3.setBackground(background);
                str4 = null;
                r1c.j(l61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            l61Var3.setText(wi6.M0(2131751560, str4));
            i12.addView(l61Var3, n6f.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            l61 l61Var4 = new l61(T5.getResourceProvider(), context, true);
            l61Var4.setRoundRadius(24);
            l61Var4.setText(wi6.M0(2131753111, null));
            i12.addView(l61Var4, n6f.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            i5.addView(i12, n6f.t(-1, -2, 7, 12, 12, 12, 8));
            g.x0 = new g08(l61Var4);
            boolean[] zArr = {false};
            ry0[] ry0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            g.q0(p0c.U6);
            String[] strArr = {str2};
            kxb kxbVar3 = kxbVar;
            e08 e08Var = new e08(iArr, l61Var4, l61Var3, tLMethod_messages_requestUrlAuth, g, z, str, urlAuthResult2, strArr, z2, vw0Var, str6, resourceProvider);
            l61 l61Var5 = l61Var4;
            l61 l61Var6 = l61Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && znc.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i14 = 0;
                while (i14 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i14);
                    i14++;
                    Integer num = (Integer) obj;
                    l61Var = l61Var5;
                    l61Var2 = l61Var6;
                    if (znc.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        e08Var.a(num);
                        break;
                    }
                    l61Var6 = l61Var2;
                    l61Var5 = l61Var;
                    arrayList3 = arrayList;
                }
            }
            l61Var = l61Var5;
            l61Var2 = l61Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new hi(g, frameLayout3, arrayList, iArr, e08Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final l61 l61Var7 = l61Var2;
            final l61 l61Var8 = l61Var;
            l61Var7.setOnClickListener(new b93(l61Var8, tLMethod_messages_requestUrlAuth, zArr2, g, l61Var7, vw0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final of ofVar = new of(tL_urlAuthResultRequest2, strArr, context, i, new f08(l61Var8, l61Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tLMethod_messages_requestUrlAuth, strArr, kxbVar3, zArr3, zArr, iArr, zArr2, g, str6, resourceProvider, z, str, vw0Var), T5, (byte) 8);
            final boolean z8 = z6;
            final boolean z9 = z3;
            l61Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!l61.this.R && !l61Var7.R) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                        final of ofVar2 = ofVar;
                        if (z10) {
                            TLRPC.User f2 = znc.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T5.getResourceProvider(), context);
                            String M0 = wi6.M0(2131753107, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (z8 && !z9) {
                                str7 = moc.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            mh8 g2 = mh8.g();
                            deVar.U = bm.W2(wi6.a0(null, null, 2131753104, str7, g2.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = wi6.M0(2131753105, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new vd() {
                                @Override
                                public final void u(de deVar2, int i15) {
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
                            alertDialog$Builder.j(wi6.M0(2131753106, null), new vd() {
                                @Override
                                public final void u(de deVar2, int i15) {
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
            g.setOnDismissListener(new rv0(zArr, inputtonconnectoauthsessionArr, ry0VarArr, new ry0[1]));
            ry0 ry0Var = a;
            if (ry0Var != null) {
                ry0Var.dismiss();
                a = null;
            }
            la5 la5Var = new la5(tL_urlAuthResultRequest2, g, ry0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, ofVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new d08(context, strArr, tLMethod_messages_requestUrlAuth, i, la5Var, str6, resourceProvider), false, new cb6(zArr2, vw0Var, tLMethod_messages_requestUrlAuth, i, (byte) 15), T5.getResourceProvider());
            } else {
                la5Var.run();
            }
        }
    }

    public static ry0 c(Context context, int i, ArrayList arrayList, String str, cqc cqcVar, boolean z, Runnable runnable, k0c k0cVar) {
        int i2;
        int i3;
        jc1 jc1Var;
        int i4;
        ry0[] ry0VarArr = new ry0[1];
        ry0 g = nu9.g(1, null, context, false);
        LinearLayout i5 = nu9.i(context, 1);
        g.N = i5;
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        r1c.X(textView, p0c.A6, k0cVar);
        i5.addView(textView, n6f.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, bm.M(19.0f), 0, bm.M(19.0f));
        i5.addView(linearLayout, n6f.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (znc.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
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
            int i7 = p0c.A6;
            ry0 ry0Var = g;
            int i8 = i6;
            ShapeDrawable I = p0c.I(M, p0c.p1(0.05f, p0c.u0(i7, k0cVar)));
            n1c K = r1c.K(0.05f, i7);
            frameLayout.setBackground(I);
            r1c.j(frameLayout, I, K, null, k0cVar);
            oy3 f = sy3.f(str2);
            if (f == null) {
                jc1Var = new jc1(new dxb(str2, 30.0f, bm.o()), k0cVar, (byte) 3);
                z2 = false;
            } else {
                jc1Var = f;
            }
            mf0 mf0Var = new mf0(context);
            mf0VarArr[i8] = mf0Var;
            mf0Var.getImageReceiver().d = i2;
            mf0Var.k(null, null, null, null, jc1Var, null);
            xw7.i(mf0Var);
            frameLayout.addView(mf0Var, n6f.e(40, 40, 17));
            if (i8 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, n6f.t(70, 70, 16, i4, 0, 0, 0));
            bdf.a(frameLayout);
            frameLayout.setOnClickListener(new p25(ry0VarArr, cqcVar, str2, (byte) 10));
            i6 = i8 + 1;
            g = ry0Var;
        }
        ry0 ry0Var2 = g;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        uz6.e0(i2).n0(tL_inputStickerSetShortName, null, false, false, new w85(arrayList, mf0VarArr, (byte) 16));
        if (z2) {
            i3 = 2131753102;
        } else {
            i3 = 2131753103;
        }
        textView.setText(wi6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        r1c.X(textView2, p0c.s6, k0cVar);
        textView2.setText(bm.Q2(wi6.a0(null, null, 2131753110, str), p0c.xi, null, null, false));
        i5.addView(textView2, n6f.t(-1, -2, 1, 0, 23, 0, 11));
        l61 i9 = m0c.i(24, k0cVar, context, true);
        if (z) {
            i9.e();
            i9.setText(wi6.M0(2131752564, null));
        } else {
            int i10 = p0c.j7;
            i9.setColor(p0c.u0(i10, k0cVar));
            if (i9.getBackground() != null) {
                Drawable background = i9.getBackground();
                n1c M2 = r1c.M(i10);
                i9.setBackground(background);
                r1c.j(i9, background, M2, null, k0cVar);
            }
            i9.setText(wi6.M0(2131751560, null));
        }
        i5.addView(i9, n6f.t(-1, 48, 7, 12, 12, 12, 12));
        i9.setOnClickListener(new p25(i9, ry0VarArr, runnable, (byte) 11));
        ry0Var2.show();
        ry0VarArr[0] = ry0Var2;
        return ry0Var2;
    }
}
