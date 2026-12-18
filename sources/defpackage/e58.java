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
public abstract class e58 {
    public static jz0 a;

    public static d51 a() {
        Context context;
        Context context2;
        e S = LaunchActivity.S();
        HashSet hashSet = ty0.e1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            ty0 ty0Var = null;
            while (it.hasNext()) {
                ty0 ty0Var2 = (ty0) it.next();
                if (ty0Var2.d1) {
                    ty0Var = ty0Var2;
                }
            }
            if (ty0Var != null) {
                if (S != null && S.getParentActivity() != null) {
                    context2 = S.getParentActivity();
                } else {
                    context2 = LaunchActivity.L1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new d51(p31.a(context2), null);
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
                if (S != null && S.getParentActivity() != null) {
                    context = S.getParentActivity();
                } else {
                    context = LaunchActivity.L1;
                    if (context == null) {
                        context = a.b;
                    }
                }
                return new d51(p31.a(context), null);
            }
        }
        if (S != null && S.getLastSheet() != null && S.getLastSheet().j() != null) {
            return S.getLastSheet().j();
        }
        return d51.b0(S);
    }

    public static void b(boolean z, int i, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, nx0 nx0Var) {
        final Context context;
        f6c f6cVar;
        String str3;
        boolean z3;
        ?? r9;
        boolean z4;
        f3c f3cVar;
        String str4;
        f71 f71Var;
        f71 f71Var2;
        ArrayList arrayList;
        e S;
        String str5;
        e S2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (nx0Var == null || (!TextUtils.isEmpty(tL_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(nx0Var.getOriginHost(), tL_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (nx0Var != null) {
                        nx0Var.v("oauth_result_confirmed", nx0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        l21.w(S3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : on6.M0(2131743347, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, on6.M0(2131753113, null), cm.O2(j6c.v0(null, j6c.pj, false), on6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753112 : 2131753114, str5))).j();
                }
                if (nx0Var != null) {
                    nx0Var.v("oauth_result_confirmed", nx0.x(null, "result_url"));
                } else if (z && (S2 = LaunchActivity.S()) != null && (context2 = S2.getContext()) != null) {
                    cm.g3(new di1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (nx0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                e S4 = LaunchActivity.S();
                if (S4 != null) {
                    ek.n0(S4, tL_messages_requestUrlAuth.url, false, urlAuthResult2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (S = LaunchActivity.S()) != null) {
                ek.n0(S, str, false, urlAuthResult2 == null);
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultRequest) {
            final TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest2 = (TLRPC.TL_urlAuthResultRequest) urlAuthResult;
            final e S5 = LaunchActivity.S();
            if (S5 == null || (context = S5.getContext()) == null) {
                return;
            }
            f6c resourceProvider = S5.getResourceProvider();
            jz0 i2 = le9.i(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            i2.Q = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i3 = 0; i3 < 4; i3++) {
                if (ztc.h(i3).o() && ConnectionsManager.getInstance(i3).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i3));
                }
            }
            Collections.sort(arrayList2, new ku7((byte) 3));
            boolean z6 = tL_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = cm.M(14.0f);
            int i4 = j6c.c5;
            Drawable Y = j6c.Y(M, S5.getThemedColor(i4));
            i7c M2 = m7c.M(i4);
            frameLayout3.setBackground(Y);
            m7c.j(frameLayout3, Y, M2, null, resourceProvider);
            xf0 xf0Var = new xf0(context);
            xf0Var.setRoundRadius(cm.M(14.0f));
            xf0Var.getImageReceiver().E0 = true;
            ld0 ld0Var = new ld0((f6c) null);
            final int[] iArr = {i};
            TLRPC.User f = ztc.h(iArr[0]).f();
            ld0Var.q(f);
            xf0Var.g(f, ld0Var);
            frameLayout3.addView(xf0Var, zdf.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i5 = j6c.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            m7c.s(imageView, i5, resourceProvider, mode);
            imageView.setImageResource(2131230876);
            frameLayout3.addView(imageView, zdf.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, zdf.e(52, 28, 17));
            frameLayout2.setPadding(cm.M(8.0f), cm.M(4.0f), cm.M(8.0f), 0);
            frameLayout.addView(frameLayout2, zdf.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            nkf.a(frameLayout2);
            if (arrayList2.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout k = le9.k(context, 1);
            frameLayout.addView(k, zdf.e(-1, -1, 119));
            xf0 xf0Var2 = new xf0(context);
            xf0Var2.setRoundRadius(cm.M(40.0f));
            ld0 ld0Var2 = new ld0((f6c) null);
            ld0Var2.q(tL_urlAuthResultRequest2.bot);
            xf0Var2.g(tL_urlAuthResultRequest2.bot, ld0Var2);
            k.addView(xf0Var2, zdf.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    f6cVar = null;
                    str3 = on6.M0(2131743347, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    f6cVar = null;
                }
            } else {
                f6cVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            final String str6 = str3;
            int i6 = j6c.d5;
            TextView b = ymf.b(context, 20.0f, i6, true, f6cVar);
            b.setGravity(17);
            ArrayList arrayList3 = arrayList2;
            b.setText(cm.P2(on6.a0(null, null, 2131753100, str6), j6c.xi, S5.getResourceProvider(), null, false));
            k.addView(b, zdf.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = ymf.b(context, 14.0f, i6, false, null);
            b2.setGravity(17);
            b2.setText(cm.V2(on6.M0(z7 ? 2131753121 : z6 ? 2131753119 : 2131753101, null)));
            k.addView(b2, zdf.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = cm.M(16.0f);
                int i7 = j6c.X5;
                Drawable a0 = j6c.a0(M3, S5.getThemedColor(i7));
                i7c M4 = m7c.M(i7);
                linearLayout.setBackground(a0);
                m7c.j(linearLayout, a0, M4, null, resourceProvider);
                k.addView(linearLayout, zdf.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout k2 = le9.k(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232037);
                    m7c.s(imageView2, i6, resourceProvider, mode);
                    k2.addView(imageView2, zdf.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    k2.addView(linearLayout2, zdf.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = ymf.b(context, 16.0f, i6, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, zdf.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = ymf.b(context, 13.0f, j6c.s6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, zdf.r(-1, -2, 55));
                    linearLayout.addView(k2, zdf.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r9 = 0;
                    z4 = false;
                } else {
                    LinearLayout k3 = le9.k(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232043);
                    m7c.s(imageView3, i6, resourceProvider, mode);
                    k3.addView(imageView3, zdf.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    k3.addView(linearLayout3, zdf.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = ymf.b(context, 16.0f, i6, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, zdf.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r9 = 0;
                    z4 = false;
                    TextView b6 = ymf.b(context, 13.0f, j6c.s6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : on6.a0(null, null, 2131753120, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, zdf.r(-1, -2, 55));
                    linearLayout.addView(k3, zdf.o(-1, -2));
                }
                TextView b7 = ymf.b(context, 14.0f, j6c.s6, z4, r9);
                b7.setText(on6.M0(2131753118, r9));
                k.addView(b7, zdf.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = cm.M(16.0f);
                int i8 = j6c.X5;
                InsetDrawable a02 = j6c.a0(M5, S5.getThemedColor(i8));
                i7c M6 = m7c.M(i8);
                frameLayout4.setBackground(a02);
                m7c.j(frameLayout4, a02, M6, null, resourceProvider);
                f3c f3cVar2 = new f3c(context, S5.getResourceProvider());
                f3cVar2.f(on6.M0(2131753123, null), true, false);
                int themedColor = S5.getThemedColor(i8);
                int i9 = j6c.c6;
                w2a W = j6c.W(themedColor, S5.getThemedColor(i9), 16, 16);
                i7c M7 = m7c.M(i8);
                i7c M8 = m7c.M(i9);
                f3cVar2.setBackground(W);
                m7c.j(f3cVar2, W, M7, M8, resourceProvider);
                f3cVar2.setOnClickListener(new k67(f3cVar2, (byte) 5));
                frameLayout4.addView(f3cVar2, zdf.e(-1, -1, 119));
                k.addView(frameLayout4, zdf.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = ymf.b(context, 14.0f, j6c.s6, false, null);
                b8.setText(on6.a0(null, null, 2131753122, muc.r(tL_urlAuthResultRequest2.bot)));
                k.addView(b8, zdf.t(-1, -2, 55, 22, 6, 22, 20));
                f3cVar = f3cVar2;
            } else {
                f3cVar = null;
            }
            LinearLayout k4 = le9.k(context, 0);
            f71 f71Var3 = new f71(S5.getResourceProvider(), context, true);
            f71Var3.setRoundRadius(24);
            int i10 = j6c.j7;
            f71Var3.setColor(S5.getThemedColor(i10));
            if (f71Var3.getBackground() != null) {
                Drawable background = f71Var3.getBackground();
                i7c M9 = m7c.M(i10);
                f71Var3.setBackground(background);
                str4 = null;
                m7c.j(f71Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            f71Var3.setText(on6.M0(2131751563, str4));
            k4.addView(f71Var3, zdf.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            f71 f71Var4 = new f71(S5.getResourceProvider(), context, true);
            f71Var4.setRoundRadius(24);
            f71Var4.setText(on6.M0(2131753111, null));
            k4.addView(f71Var4, zdf.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            k.addView(k4, zdf.t(-1, -2, 7, 12, 12, 12, 8));
            i2.A0 = new d58(f71Var4);
            boolean[] zArr = {false};
            jz0[] jz0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            i2.o0(j6c.U6);
            String[] strArr = {str2};
            f3c f3cVar3 = f3cVar;
            b58 b58Var = new b58(iArr, f71Var4, f71Var3, tL_messages_requestUrlAuth, i2, z, str, urlAuthResult2, strArr, z2, nx0Var, str6, resourceProvider);
            f71 f71Var5 = f71Var4;
            f71 f71Var6 = f71Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && ztc.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i11 = 0;
                while (i11 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i11);
                    i11++;
                    Integer num = (Integer) obj;
                    f71Var = f71Var5;
                    f71Var2 = f71Var6;
                    if (ztc.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        b58Var.a(num);
                        break;
                    }
                    f71Var6 = f71Var2;
                    f71Var5 = f71Var;
                    arrayList3 = arrayList;
                }
            }
            f71Var = f71Var5;
            f71Var2 = f71Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new ii(i2, frameLayout3, arrayList, iArr, b58Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final f71 f71Var7 = f71Var2;
            final f71 f71Var8 = f71Var;
            f71Var7.setOnClickListener(new ma3(f71Var8, tL_messages_requestUrlAuth, zArr2, i2, f71Var7, nx0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final pf pfVar = new pf(tL_urlAuthResultRequest2, strArr, context, i, new c58(f71Var8, f71Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, f3cVar3, zArr3, zArr, iArr, zArr2, i2, str6, resourceProvider, z, str, nx0Var), S5, (byte) 7);
            final boolean z8 = z6;
            final boolean z9 = z3;
            f71Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!f71.this.U && !f71Var7.U) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                        final pf pfVar2 = pfVar;
                        if (z10) {
                            TLRPC.User f2 = ztc.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                            String M0 = on6.M0(2131753107, null);
                            ee eeVar = alertDialog$Builder.a;
                            eeVar.V = M0;
                            if (z8 && !z9) {
                                str7 = muc.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            om8 g = om8.g();
                            eeVar.X = cm.V2(on6.a0(null, null, 2131753104, str7, g.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = on6.M0(2131753105, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new wd() {
                                @Override
                                public final void p(ee eeVar2, int i12) {
                                    byte b9 = r3;
                                    pf pfVar3 = pfVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            pfVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            pfVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.j(on6.M0(2131753106, null), new wd() {
                                @Override
                                public final void p(ee eeVar2, int i12) {
                                    byte b9 = r3;
                                    pf pfVar3 = pfVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            pfVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            pfVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.c(-2);
                            alertDialog$Builder.o();
                            return;
                        }
                        pfVar2.run();
                    }
                }
            });
            i2.setOnDismissListener(new jw0(zArr, inputtonconnectoauthsessionArr, jz0VarArr, new jz0[1]));
            jz0 jz0Var = a;
            if (jz0Var != null) {
                jz0Var.dismiss();
                a = null;
            }
            se5 se5Var = new se5(tL_urlAuthResultRequest2, i2, jz0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, pfVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new a58(context, strArr, tL_messages_requestUrlAuth, i, se5Var, str6, resourceProvider), false, new uf6(zArr2, nx0Var, tL_messages_requestUrlAuth, i, (byte) 17), S5.getResourceProvider());
            } else {
                se5Var.run();
            }
        }
    }

    public static jz0 c(Context context, int i, ArrayList arrayList, String str, yvc yvcVar, boolean z, Runnable runnable, f6c f6cVar) {
        int i2;
        int i3;
        dd1 dd1Var;
        int i4;
        jz0[] jz0VarArr = new jz0[1];
        jz0 i5 = le9.i(1, null, context, false);
        LinearLayout k = le9.k(context, 1);
        i5.Q = k;
        TextView textView = new TextView(context);
        textView.setTypeface(cm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        m7c.X(textView, j6c.A6, f6cVar);
        k.addView(textView, zdf.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, cm.M(19.0f), 0, cm.M(19.0f));
        k.addView(linearLayout, zdf.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (ztc.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        xf0[] xf0VarArr = new xf0[arrayList.size()];
        boolean z2 = true;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            String str2 = (String) arrayList.get(i6);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = cm.M(70.0f);
            int i7 = j6c.A6;
            jz0 jz0Var = i5;
            int i8 = i6;
            ShapeDrawable H = j6c.H(M, j6c.p1(0.05f, j6c.u0(i7, f6cVar)));
            i7c K = m7c.K(0.05f, i7);
            frameLayout.setBackground(H);
            m7c.j(frameLayout, H, K, null, f6cVar);
            i14 f = m14.f(str2);
            if (f == null) {
                dd1Var = new dd1(new y2c(str2, 30.0f, cm.o()), f6cVar, false, (byte) 3);
                z2 = false;
            } else {
                dd1Var = f;
            }
            xf0 xf0Var = new xf0(context);
            xf0VarArr[i8] = xf0Var;
            xf0Var.getImageReceiver().d = i2;
            xf0Var.k(null, null, null, null, dd1Var, null);
            v18.i(xf0Var);
            frameLayout.addView(xf0Var, zdf.e(40, 40, 17));
            if (i8 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, zdf.t(70, 70, 16, i4, 0, 0, 0));
            nkf.a(frameLayout);
            frameLayout.setOnClickListener(new i65(jz0VarArr, yvcVar, str2, (byte) 10));
            i6 = i8 + 1;
            i5 = jz0Var;
        }
        jz0 jz0Var2 = i5;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        l47.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new cd5(arrayList, xf0VarArr, (byte) 14));
        if (z2) {
            i3 = 2131753102;
        } else {
            i3 = 2131753103;
        }
        textView.setText(on6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        m7c.X(textView2, j6c.s6, f6cVar);
        textView2.setText(cm.P2(on6.a0(null, null, 2131753110, str), j6c.xi, null, null, false));
        k.addView(textView2, zdf.t(-1, -2, 1, 0, 23, 0, 11));
        f71 f2 = cyb.f(24, f6cVar, context, true);
        if (z) {
            f2.e();
            f2.setText(on6.M0(2131752564, null));
        } else {
            int i9 = j6c.j7;
            f2.setColor(j6c.u0(i9, f6cVar));
            if (f2.getBackground() != null) {
                Drawable background = f2.getBackground();
                i7c M2 = m7c.M(i9);
                f2.setBackground(background);
                m7c.j(f2, background, M2, null, f6cVar);
            }
            f2.setText(on6.M0(2131751563, null));
        }
        k.addView(f2, zdf.t(-1, 48, 7, 12, 12, 12, 12));
        f2.setOnClickListener(new i65(f2, jz0VarArr, runnable, (byte) 11));
        jz0Var2.show();
        jz0VarArr[0] = jz0Var2;
        return jz0Var2;
    }
}
