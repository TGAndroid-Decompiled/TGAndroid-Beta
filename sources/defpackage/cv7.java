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
public abstract class cv7 {
    public static yx0 a;

    public static p31 a() {
        Context context;
        Context context2;
        e S = LaunchActivity.S();
        HashSet hashSet = ix0.b1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            ix0 ix0Var = null;
            while (it.hasNext()) {
                ix0 ix0Var2 = (ix0) it.next();
                if (ix0Var2.a1) {
                    ix0Var = ix0Var2;
                }
            }
            if (ix0Var != null) {
                if (S != null && S.getParentActivity() != null) {
                    context2 = S.getParentActivity();
                } else {
                    context2 = LaunchActivity.H1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new p31(a21.a(context2), null);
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
                return new p31(a21.a(context), null);
            }
        }
        if (S != null && S.getLastSheet() != null && S.getLastSheet().j() != null) {
            return S.getLastSheet().j();
        }
        return p31.b0(S);
    }

    public static void b(boolean z, int i, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, TLRPC.UrlAuthResult urlAuthResult, String str, TLRPC.UrlAuthResult urlAuthResult2, String str2, boolean z2, cw0 cw0Var) {
        final Context context;
        atb atbVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        bqb bqbVar;
        String str4;
        o51 o51Var;
        o51 o51Var2;
        ArrayList arrayList;
        e S;
        String str5;
        e S2;
        Context context2;
        if (urlAuthResult instanceof TLRPC.TL_urlAuthResultAccepted) {
            TLRPC.TL_urlAuthResultAccepted tL_urlAuthResultAccepted = (TLRPC.TL_urlAuthResultAccepted) urlAuthResult;
            if (cw0Var == null || (!TextUtils.isEmpty(tL_messages_requestUrlAuth.in_app_origin) && TextUtils.equals(cw0Var.getOriginHost(), tL_messages_requestUrlAuth.in_app_origin))) {
                if (!TextUtils.isEmpty(tL_urlAuthResultAccepted.url)) {
                    if (cw0Var != null) {
                        cw0Var.v("oauth_result_confirmed", cw0.x(tL_urlAuthResultAccepted.url, "result_url"));
                        return;
                    }
                    e S3 = LaunchActivity.S();
                    if (S3 != null) {
                        y01.w(S3.getContext(), tL_urlAuthResultAccepted.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = urlAuthResult2 instanceof TLRPC.TL_urlAuthResultRequest;
                if (z5) {
                    TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) urlAuthResult2;
                    if (tL_urlAuthResultRequest.is_app) {
                        str5 = !TextUtils.isEmpty(tL_urlAuthResultRequest.verified_app_name) ? tL_urlAuthResultRequest.verified_app_name : ue6.M0(2131743470, null);
                    } else {
                        str5 = tL_urlAuthResultRequest.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, ue6.M0(2131753111, null), gl.M2(etb.w0(null, etb.xj, false), ue6.a0(null, null, z5 && ((TLRPC.TL_urlAuthResultRequest) urlAuthResult2).request_phone_number && !z2 ? 2131753110 : 2131753112, str5))).j();
                }
                if (cw0Var != null) {
                    cw0Var.v("oauth_result_confirmed", cw0.x(null, "result_url"));
                } else if (z && (S2 = LaunchActivity.S()) != null && (context2 = S2.getContext()) != null) {
                    gl.e3(new lg1(context2, (byte) 5), 800L);
                }
            }
        } else if (urlAuthResult instanceof TLRPC.TL_urlAuthResultDefault) {
            if (cw0Var != null) {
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
            atb resourceProvider = S5.getResourceProvider();
            yx0 h = nm9.h(1, S5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.N = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (dgc.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new zp7((byte) 1));
            boolean z6 = tL_messages_requestUrlAuth.peer != null;
            boolean z7 = tL_urlAuthResultRequest2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = gl.M(14.0f);
            int i3 = etb.i5;
            Drawable b0 = etb.b0(M, S5.getThemedColor(i3));
            ytb M2 = cub.M(i3);
            frameLayout3.setBackground(b0);
            cub.j(frameLayout3, b0, M2, null, resourceProvider);
            ne0 ne0Var = new ne0(context);
            ne0Var.setRoundRadius(gl.M(14.0f));
            ne0Var.getImageReceiver().B0 = true;
            bc0 bc0Var = new bc0((atb) null);
            final int[] iArr = {i};
            TLRPC.User f = dgc.h(iArr[0]).f();
            bc0Var.q(f);
            ne0Var.g(f, bc0Var);
            frameLayout3.addView(ne0Var, vxe.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = etb.r5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            cub.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230876);
            frameLayout3.addView(imageView, vxe.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, vxe.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
            frameLayout.addView(frameLayout2, vxe.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            g4f.a(frameLayout2);
            if (arrayList3.size() <= 1 || tL_messages_requestUrlAuth.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout i5 = nm9.i(context, 1);
            frameLayout.addView(i5, vxe.e(-1, -1, 119));
            ne0 ne0Var2 = new ne0(context);
            ne0Var2.setRoundRadius(gl.M(40.0f));
            bc0 bc0Var2 = new bc0((atb) null);
            bc0Var2.q(tL_urlAuthResultRequest2.bot);
            ne0Var2.g(tL_urlAuthResultRequest2.bot, bc0Var2);
            i5.addView(ne0Var2, vxe.t(80, 80, 49, 0, 21, 0, 16));
            if (tL_urlAuthResultRequest2.is_app) {
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.verified_app_name)) {
                    atbVar = null;
                    str3 = ue6.M0(2131743470, null);
                } else {
                    str3 = tL_urlAuthResultRequest2.verified_app_name;
                    atbVar = null;
                }
            } else {
                atbVar = null;
                str3 = tL_urlAuthResultRequest2.domain;
            }
            int i6 = etb.j5;
            TextView b = v5f.b(context, 20.0f, i6, true, atbVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(gl.N2(ue6.a0(null, null, 2131753098, str3), etb.Fi, S5.getResourceProvider(), null, false));
            i5.addView(b, vxe.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = v5f.b(context, 14.0f, i6, false, null);
            b2.setGravity(17);
            b2.setText(gl.T2(ue6.M0(z7 ? 2131753119 : z6 ? 2131753117 : 2131753099, null)));
            i5.addView(b2, vxe.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) && TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = gl.M(16.0f);
                int i7 = etb.d6;
                Drawable d0 = etb.d0(M3, S5.getThemedColor(i7));
                ytb M4 = cub.M(i7);
                linearLayout.setBackground(d0);
                cub.j(linearLayout, d0, M4, null, resourceProvider);
                i5.addView(linearLayout, vxe.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) && TextUtils.isEmpty(tL_urlAuthResultRequest2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout i8 = nm9.i(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232031);
                    cub.s(imageView2, i6, resourceProvider, mode);
                    i8.addView(imageView2, vxe.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    i8.addView(linearLayout2, vxe.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = v5f.b(context, 16.0f, i6, false, null);
                    b3.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.platform) ? "—" : tL_urlAuthResultRequest2.platform);
                    linearLayout2.addView(b3, vxe.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = v5f.b(context, 13.0f, etb.y6, false, null);
                    b4.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.browser) ? "—" : tL_urlAuthResultRequest2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, vxe.r(-1, -2, 55));
                    linearLayout.addView(i8, vxe.o(-1, -2));
                }
                if (TextUtils.isEmpty(tL_urlAuthResultRequest2.region) && TextUtils.isEmpty(tL_urlAuthResultRequest2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout i9 = nm9.i(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232037);
                    cub.s(imageView3, i6, resourceProvider, mode);
                    i9.addView(imageView3, vxe.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    i9.addView(linearLayout3, vxe.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = v5f.b(context, 16.0f, i6, false, null);
                    b5.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.region) ? "—" : tL_urlAuthResultRequest2.region);
                    linearLayout3.addView(b5, vxe.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = v5f.b(context, 13.0f, etb.y6, false, null);
                    b6.setText(TextUtils.isEmpty(tL_urlAuthResultRequest2.ip) ? "—" : ue6.a0(null, null, 2131753118, tL_urlAuthResultRequest2.ip));
                    linearLayout3.addView(b6, vxe.r(-1, -2, 55));
                    linearLayout.addView(i9, vxe.o(-1, -2));
                }
                TextView b7 = v5f.b(context, 14.0f, etb.y6, z4, r8);
                b7.setText(ue6.M0(2131753116, r8));
                i5.addView(b7, vxe.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (tL_urlAuthResultRequest2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = gl.M(16.0f);
                int i10 = etb.d6;
                InsetDrawable d02 = etb.d0(M5, S5.getThemedColor(i10));
                ytb M6 = cub.M(i10);
                frameLayout4.setBackground(d02);
                cub.j(frameLayout4, d02, M6, null, resourceProvider);
                bqb bqbVar2 = new bqb(context, S5.getResourceProvider());
                bqbVar2.f(ue6.M0(2131753121, null), true, false);
                int themedColor = S5.getThemedColor(i10);
                int i11 = etb.i6;
                rf0 Z = etb.Z(themedColor, S5.getThemedColor(i11), 16, 16);
                ytb M7 = cub.M(i10);
                ytb M8 = cub.M(i11);
                bqbVar2.setBackground(Z);
                cub.j(bqbVar2, Z, M7, M8, resourceProvider);
                bqbVar2.setOnClickListener(new yu7(bqbVar2, (byte) 0));
                frameLayout4.addView(bqbVar2, vxe.e(-1, -1, 119));
                i5.addView(frameLayout4, vxe.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = v5f.b(context, 14.0f, etb.y6, false, null);
                b8.setText(ue6.a0(null, null, 2131753120, rgc.r(tL_urlAuthResultRequest2.bot)));
                i5.addView(b8, vxe.t(-1, -2, 55, 22, 6, 22, 20));
                bqbVar = bqbVar2;
            } else {
                bqbVar = null;
            }
            LinearLayout i12 = nm9.i(context, 0);
            o51 o51Var3 = new o51(S5.getResourceProvider(), context, true);
            o51Var3.setRoundRadius(24);
            int i13 = etb.p7;
            o51Var3.setColor(S5.getThemedColor(i13));
            if (o51Var3.getBackground() != null) {
                Drawable background = o51Var3.getBackground();
                ytb M9 = cub.M(i13);
                o51Var3.setBackground(background);
                str4 = null;
                cub.j(o51Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            o51Var3.setText(ue6.M0(2131751561, str4));
            i12.addView(o51Var3, vxe.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            o51 o51Var4 = new o51(S5.getResourceProvider(), context, true);
            o51Var4.setRoundRadius(24);
            o51Var4.setText(ue6.M0(2131753109, null));
            i12.addView(o51Var4, vxe.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            i5.addView(i12, vxe.t(-1, -2, 7, 12, 12, 12, 8));
            h.x0 = new bv7(o51Var4);
            boolean[] zArr = {false};
            yx0[] yx0VarArr = {null};
            TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = {null};
            h.p0(etb.a7);
            String[] strArr = {str2};
            bqb bqbVar3 = bqbVar;
            zu7 zu7Var = new zu7(iArr, o51Var4, o51Var3, tL_messages_requestUrlAuth, h, z, str, urlAuthResult2, strArr, z2, cw0Var, str6, resourceProvider);
            o51 o51Var5 = o51Var4;
            o51 o51Var6 = o51Var3;
            if (tL_urlAuthResultRequest2.user_id_hint != 0 && dgc.h(i).e() != tL_urlAuthResultRequest2.user_id_hint) {
                int size = arrayList3.size();
                int i14 = 0;
                while (i14 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i14);
                    i14++;
                    Integer num = (Integer) obj;
                    o51Var = o51Var5;
                    o51Var2 = o51Var6;
                    if (dgc.h(num.intValue()).e() == tL_urlAuthResultRequest2.user_id_hint) {
                        zu7Var.a(num);
                        break;
                    }
                    o51Var6 = o51Var2;
                    o51Var5 = o51Var;
                    arrayList3 = arrayList;
                }
            }
            o51Var = o51Var5;
            o51Var2 = o51Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new mh(h, frameLayout3, arrayList, iArr, zu7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final o51 o51Var7 = o51Var2;
            final o51 o51Var8 = o51Var;
            o51Var7.setOnClickListener(new r73(o51Var8, tL_messages_requestUrlAuth, zArr2, h, o51Var7, cw0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final se seVar = new se(tL_urlAuthResultRequest2, strArr, context, i, new av7(o51Var8, o51Var7, tL_urlAuthResultRequest2, inputtonconnectoauthsessionArr, tL_messages_requestUrlAuth, strArr, bqbVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, cw0Var), S5, (byte) 7);
            final boolean z8 = z6;
            final boolean z9 = z3;
            o51Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!o51.this.R && !o51Var7.R) {
                        TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest3 = tL_urlAuthResultRequest2;
                        boolean z10 = tL_urlAuthResultRequest3.request_phone_number;
                        final se seVar2 = seVar;
                        if (z10) {
                            TLRPC.User f2 = dgc.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, S5.getResourceProvider(), context);
                            String M0 = ue6.M0(2131753105, null);
                            hd hdVar = alertDialog$Builder.a;
                            hdVar.S = M0;
                            if (z8 && !z9) {
                                str7 = rgc.r(tL_urlAuthResultRequest3.bot);
                            } else {
                                str7 = str6;
                            }
                            pb8 f3 = pb8.f();
                            hdVar.U = gl.T2(ue6.a0(null, null, 2131753102, str7, f3.e("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = ue6.M0(2131753103, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new ed() {
                                @Override
                                public final void r(hd hdVar2, int i15) {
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
                            alertDialog$Builder.j(ue6.M0(2131753104, null), new ed() {
                                @Override
                                public final void r(hd hdVar2, int i15) {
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
            h.setOnDismissListener(new yu0(zArr, inputtonconnectoauthsessionArr, yx0VarArr, new yx0[1]));
            yx0 yx0Var = a;
            if (yx0Var != null) {
                yx0Var.dismiss();
                a = null;
            }
            u65 u65Var = new u65(tL_urlAuthResultRequest2, h, yx0VarArr, context, iArr, resourceProvider, zArr, inputtonconnectoauthsessionArr, seVar);
            if (tL_urlAuthResultRequest2.match_codes_first && !tL_urlAuthResultRequest2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, tL_urlAuthResultRequest2.match_codes, str6, new xu7(context, strArr, tL_messages_requestUrlAuth, i, u65Var, str6, resourceProvider), false, new a76(zArr2, cw0Var, tL_messages_requestUrlAuth, i, (byte) 15), S5.getResourceProvider());
            } else {
                u65Var.run();
            }
        }
    }

    public static yx0 c(Context context, int i, ArrayList arrayList, String str, vhc vhcVar, boolean z, Runnable runnable, atb atbVar) {
        int i2;
        int i3;
        mb1 mb1Var;
        int i4;
        yx0[] yx0VarArr = new yx0[1];
        yx0 h = nm9.h(1, null, context, false);
        LinearLayout i5 = nm9.i(context, 1);
        h.N = i5;
        TextView textView = new TextView(context);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        cub.X(textView, etb.G6, atbVar);
        i5.addView(textView, vxe.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, gl.M(19.0f), 0, gl.M(19.0f));
        i5.addView(linearLayout, vxe.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (dgc.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        ne0[] ne0VarArr = new ne0[arrayList.size()];
        boolean z2 = true;
        int i6 = 0;
        while (i6 < arrayList.size()) {
            String str2 = (String) arrayList.get(i6);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = gl.M(70.0f);
            int i7 = etb.G6;
            yx0 yx0Var = h;
            int i8 = i6;
            ShapeDrawable K = etb.K(M, etb.p1(0.05f, etb.v0(i7, atbVar)));
            ytb K2 = cub.K(0.05f, i7);
            frameLayout.setBackground(K);
            cub.j(frameLayout, K, K2, null, atbVar);
            uw3 f = yw3.f(str2);
            if (f == null) {
                mb1Var = new mb1(new upb(str2, 30.0f, gl.o()), atbVar, (byte) 3);
                z2 = false;
            } else {
                mb1Var = f;
            }
            ne0 ne0Var = new ne0(context);
            ne0VarArr[i8] = ne0Var;
            ne0Var.getImageReceiver().d = i2;
            ne0Var.k(null, null, null, null, mb1Var, null);
            or7.i(ne0Var);
            frameLayout.addView(ne0Var, vxe.e(40, 40, 17));
            if (i8 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, vxe.t(70, 70, 16, i4, 0, 0, 0));
            g4f.a(frameLayout);
            frameLayout.setOnClickListener(new zy4(yx0VarArr, vhcVar, str2, (byte) 10));
            i6 = i8 + 1;
            h = yx0Var;
        }
        yx0 yx0Var2 = h;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        tL_inputStickerSetShortName.short_name = "RestrictedEmoji";
        nv6.d0(i2).m0(tL_inputStickerSetShortName, null, false, false, new z55(arrayList, ne0VarArr, (byte) 12));
        if (z2) {
            i3 = 2131753100;
        } else {
            i3 = 2131753101;
        }
        textView.setText(ue6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        cub.X(textView2, etb.y6, atbVar);
        textView2.setText(gl.N2(ue6.a0(null, null, 2131753108, str), etb.Fi, null, null, false));
        i5.addView(textView2, vxe.t(-1, -2, 1, 0, 23, 0, 11));
        o51 i9 = psb.i(24, atbVar, context, true);
        if (z) {
            i9.e();
            i9.setText(ue6.M0(2131752562, null));
        } else {
            int i10 = etb.p7;
            i9.setColor(etb.v0(i10, atbVar));
            if (i9.getBackground() != null) {
                Drawable background = i9.getBackground();
                ytb M2 = cub.M(i10);
                i9.setBackground(background);
                cub.j(i9, background, M2, null, atbVar);
            }
            i9.setText(ue6.M0(2131751561, null));
        }
        i5.addView(i9, vxe.t(-1, 48, 7, 12, 12, 12, 12));
        i9.setOnClickListener(new zy4(i9, yx0VarArr, runnable, (byte) 11));
        yx0Var2.show();
        yx0VarArr[0] = yx0Var2;
        return yx0Var2;
    }
}
