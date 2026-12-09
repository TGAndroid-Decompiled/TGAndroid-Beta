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
public abstract class ny7 {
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
                    context2 = LaunchActivity.H1;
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
                    context = LaunchActivity.H1;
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
        iwb iwbVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        ktb ktbVar;
        String str4;
        l61 l61Var;
        l61 l61Var2;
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
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : kh6.M0(2131743413, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, kh6.M0(2131753112, null), bm.O2(nwb.x0(null, nwb.vj, false), kh6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753111 : 2131753113, str5))).j();
                }
                if (zw0Var != null) {
                    zw0Var.v("oauth_result_confirmed", zw0.x(null, "result_url"));
                } else if (z && (S2 = LaunchActivity.S()) != null && (context2 = S2.getContext()) != null) {
                    bm.g3(new ih1(context2, (byte) 5), 800L);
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
            iwb resourceProvider = S5.getResourceProvider();
            vy0 h = op9.h(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.N = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (njc.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new bs7((byte) 2));
            boolean z6 = tL_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = bm.M(14.0f);
            int i3 = nwb.i5;
            Drawable b0 = nwb.b0(M, S5.getThemedColor(i3));
            hxb M2 = lxb.M(i3);
            frameLayout3.setBackground(b0);
            lxb.j(frameLayout3, b0, M2, null, resourceProvider);
            lf0 lf0Var = new lf0(context);
            lf0Var.setRoundRadius(bm.M(14.0f));
            lf0Var.getImageReceiver().B0 = true;
            zc0 zc0Var = new zc0((iwb) null);
            final int[] iArr = {i};
            TLRPC.User f = njc.h(iArr[0]).f();
            zc0Var.q(f);
            lf0Var.g(f, zc0Var);
            frameLayout3.addView(lf0Var, k1f.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = nwb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            lxb.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230876);
            frameLayout3.addView(imageView, k1f.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, k1f.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(bm.M(8.0f), bm.M(4.0f), bm.M(8.0f), 0);
            frameLayout.addView(frameLayout2, k1f.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            w7f.a(frameLayout2);
            if (arrayList3.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = op9.j(context, 1);
            frameLayout.addView(j, k1f.e(-1, -1, 119));
            lf0 lf0Var2 = new lf0(context);
            lf0Var2.setRoundRadius(bm.M(40.0f));
            zc0 zc0Var2 = new zc0((iwb) null);
            zc0Var2.q(tL_urlAuthResultRequest2.bot);
            lf0Var2.g(tL_urlAuthResultRequest2.bot, zc0Var2);
            j.addView(lf0Var2, k1f.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    iwbVar = null;
                    str3 = kh6.M0(2131743413, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    iwbVar = null;
                }
            } else {
                iwbVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            int i5 = nwb.j5;
            TextView b = n9f.b(context, 20.0f, i5, true, iwbVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(bm.P2(kh6.a0(null, null, 2131753099, str3), nwb.Di, S5.getResourceProvider(), null, false));
            j.addView(b, k1f.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = n9f.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(bm.V2(kh6.M0(z7 ? 2131753120 : z6 ? 2131753118 : 2131753100, null)));
            j.addView(b2, k1f.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = bm.M(16.0f);
                int i6 = nwb.d6;
                Drawable d0 = nwb.d0(M3, S5.getThemedColor(i6));
                hxb M4 = lxb.M(i6);
                linearLayout.setBackground(d0);
                lxb.j(linearLayout, d0, M4, null, resourceProvider);
                j.addView(linearLayout, k1f.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = op9.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232033);
                    lxb.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, k1f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, k1f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = n9f.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, k1f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = n9f.b(context, 13.0f, nwb.y6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, k1f.r(-1, -2, 55));
                    linearLayout.addView(j2, k1f.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = op9.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232039);
                    lxb.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, k1f.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, k1f.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = n9f.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, k1f.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = n9f.b(context, 13.0f, nwb.y6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : kh6.a0(null, null, 2131753119, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, k1f.r(-1, -2, 55));
                    linearLayout.addView(j3, k1f.o(-1, -2));
                }
                TextView b7 = n9f.b(context, 14.0f, nwb.y6, z4, r8);
                b7.setText(kh6.M0(2131753117, r8));
                j.addView(b7, k1f.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = bm.M(16.0f);
                int i7 = nwb.d6;
                InsetDrawable d02 = nwb.d0(M5, S5.getThemedColor(i7));
                hxb M6 = lxb.M(i7);
                frameLayout4.setBackground(d02);
                lxb.j(frameLayout4, d02, M6, null, resourceProvider);
                ktb ktbVar2 = new ktb(context, S5.getResourceProvider());
                ktbVar2.f(kh6.M0(2131753122, null), true, false);
                int themedColor = S5.getThemedColor(i7);
                int i8 = nwb.i6;
                pg0 Z = nwb.Z(themedColor, S5.getThemedColor(i8), 16, 16);
                hxb M7 = lxb.M(i7);
                hxb M8 = lxb.M(i8);
                ktbVar2.setBackground(Z);
                lxb.j(ktbVar2, Z, M7, M8, resourceProvider);
                ktbVar2.setOnClickListener(new sc7(ktbVar2, (byte) 3));
                frameLayout4.addView(ktbVar2, k1f.e(-1, -1, 119));
                j.addView(frameLayout4, k1f.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = n9f.b(context, 14.0f, nwb.y6, false, null);
                b8.setText(kh6.a0(null, null, 2131753121, bkc.r(tL_urlAuthResultRequest2.bot)));
                j.addView(b8, k1f.t(-1, -2, 55, 22, 6, 22, 20));
                ktbVar = ktbVar2;
            } else {
                ktbVar = null;
            }
            LinearLayout j4 = op9.j(context, 0);
            l61 l61Var3 = new l61(S5.getResourceProvider(), context, true);
            l61Var3.setRoundRadius(24);
            int i9 = nwb.p7;
            l61Var3.setColor(S5.getThemedColor(i9));
            if (l61Var3.getBackground() != null) {
                Drawable background = l61Var3.getBackground();
                hxb M9 = lxb.M(i9);
                l61Var3.setBackground(background);
                str4 = null;
                lxb.j(l61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            l61Var3.setText(kh6.M0(2131751562, str4));
            j4.addView(l61Var3, k1f.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            l61 l61Var4 = new l61(S5.getResourceProvider(), context, true);
            l61Var4.setRoundRadius(24);
            l61Var4.setText(kh6.M0(2131753110, null));
            j4.addView(l61Var4, k1f.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            j.addView(j4, k1f.t(-1, -2, 7, 12, 12, 12, 8));
            h.x0 = new my7(l61Var4);
            boolean[] zArr = {false};
            vy0[] vy0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            h.p0(nwb.a7);
            String[] strArr = {str2};
            ktb ktbVar3 = ktbVar;
            ky7 ky7Var = new ky7(iArr, l61Var4, l61Var3, tL_messages_requestUrlAuth, h, z, str, urlAuthResult2, strArr, z2, zw0Var, str6, resourceProvider);
            l61 l61Var5 = l61Var4;
            l61 l61Var6 = l61Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && njc.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    l61Var = l61Var5;
                    l61Var2 = l61Var6;
                    if (njc.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        ky7Var.a(num);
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
            frameLayout2.setOnClickListener(new hi(h, frameLayout3, arrayList, iArr, ky7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final l61 l61Var7 = l61Var2;
            final l61 l61Var8 = l61Var;
            l61Var7.setOnClickListener(new u83(l61Var8, tL_messages_requestUrlAuth, zArr2, h, l61Var7, zw0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final of ofVar = new of(tL_urlAuthResultRequest2, strArr, context, i, new ly7(l61Var8, l61Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, ktbVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, zw0Var), S5, (byte) 7);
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
                            TLRPC.User f2 = njc.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                            String M0 = kh6.M0(2131753106, null);
                            de deVar = alertDialog$Builder.a;
                            deVar.S = M0;
                            if (z8 && !z9) {
                                str7 = bkc.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            ze8 g = ze8.g();
                            deVar.U = bm.V2(kh6.a0(null, null, 2131753103, str7, g.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = kh6.M0(2131753104, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new vd() {
                                @Override
                                public final void m(de deVar2, int i11) {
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
                            alertDialog$Builder.j(kh6.M0(2131753105, null), new vd() {
                                @Override
                                public final void m(de deVar2, int i11) {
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
            h.setOnDismissListener(new vv0(zArr, inputtonconnectoauthsessionArr, vy0VarArr, new vy0[1]));
            vy0 vy0Var = a;
            if (vy0Var != null) {
                vy0Var.dismiss();
                a = null;
            }
            j95 j95Var = new j95(tL_urlAuthResultRequest2, h, vy0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, ofVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new jy7(context, strArr, tL_messages_requestUrlAuth, i, j95Var, str6, resourceProvider), false, new r96(zArr2, zw0Var, tL_messages_requestUrlAuth, i, (byte) 17), S5.getResourceProvider());
            } else {
                j95Var.run();
            }
        }
    }

    public static vy0 c(Context context, int i, ArrayList arrayList, String str, glc glcVar, boolean z, Runnable runnable, iwb iwbVar) {
        int i2;
        int i3;
        jc1 jc1Var;
        int i4;
        vy0[] vy0VarArr = new vy0[1];
        vy0 h = op9.h(1, null, context, false);
        LinearLayout j = op9.j(context, 1);
        h.N = j;
        TextView textView = new TextView(context);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        lxb.X(textView, nwb.G6, iwbVar);
        j.addView(textView, k1f.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, bm.M(19.0f), 0, bm.M(19.0f));
        j.addView(linearLayout, k1f.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (njc.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        lf0[] lf0VarArr = new lf0[arrayList.size()];
        boolean z2 = true;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            String str2 = (String) arrayList.get(i5);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = bm.M(70.0f);
            int i6 = nwb.G6;
            vy0 vy0Var = h;
            int i7 = i5;
            ShapeDrawable K = nwb.K(M, nwb.r1(0.05f, nwb.w0(i6, iwbVar)));
            hxb K2 = lxb.K(0.05f, i6);
            frameLayout.setBackground(K);
            lxb.j(frameLayout, K, K2, null, iwbVar);
            zx3 f = dy3.f(str2);
            if (f == null) {
                jc1Var = new jc1(new dtb(str2, 30.0f, bm.o()), iwbVar, (byte) 3);
                z2 = false;
            } else {
                jc1Var = f;
            }
            lf0 lf0Var = new lf0(context);
            lf0VarArr[i7] = lf0Var;
            lf0Var.getImageReceiver().d = i2;
            lf0Var.k(null, null, null, null, jc1Var, null);
            dv7.i(lf0Var);
            frameLayout.addView(lf0Var, k1f.e(40, 40, 17));
            if (i7 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, k1f.t(70, 70, 16, i4, 0, 0, 0));
            w7f.a(frameLayout);
            frameLayout.setOnClickListener(new n15(vy0VarArr, glcVar, str2, (byte) 10));
            i5 = i7 + 1;
            h = vy0Var;
        }
        vy0 vy0Var2 = h;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        dy6.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new u75(arrayList, lf0VarArr, (byte) 13));
        if (z2) {
            i3 = 2131753101;
        } else {
            i3 = 2131753102;
        }
        textView.setText(kh6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        lxb.X(textView2, nwb.y6, iwbVar);
        textView2.setText(bm.P2(kh6.a0(null, null, 2131753109, str), nwb.Di, null, null, false));
        j.addView(textView2, k1f.t(-1, -2, 1, 0, 23, 0, 11));
        l61 i8 = kwb.i(24, iwbVar, context, true);
        if (z) {
            i8.e();
            i8.setText(kh6.M0(2131752563, null));
        } else {
            int i9 = nwb.p7;
            i8.setColor(nwb.w0(i9, iwbVar));
            if (i8.getBackground() != null) {
                Drawable background = i8.getBackground();
                hxb M2 = lxb.M(i9);
                i8.setBackground(background);
                lxb.j(i8, background, M2, null, iwbVar);
            }
            i8.setText(kh6.M0(2131751562, null));
        }
        j.addView(i8, k1f.t(-1, 48, 7, 12, 12, 12, 12));
        i8.setOnClickListener(new n15(i8, vy0VarArr, runnable, (byte) 11));
        vy0Var2.show();
        vy0VarArr[0] = vy0Var2;
        return vy0Var2;
    }
}
