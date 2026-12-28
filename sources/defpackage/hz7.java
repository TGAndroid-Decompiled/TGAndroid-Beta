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
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;
public abstract class hz7 {
    public static dz0 a;

    public static u41 a() {
        Context context;
        Context context2;
        e T = LaunchActivity.T();
        HashSet hashSet = ny0.e1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            ny0 ny0Var = null;
            while (it.hasNext()) {
                ny0 ny0Var2 = (ny0) it.next();
                if (ny0Var2.d1) {
                    ny0Var = ny0Var2;
                }
            }
            if (ny0Var != null) {
                if (T != null && T.getParentActivity() != null) {
                    context2 = T.getParentActivity();
                } else {
                    context2 = LaunchActivity.N1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new u41(h31.a(context2), null);
            }
        }
        HashSet hashSet2 = l.g1;
        if (!hashSet2.isEmpty()) {
            Iterator it2 = hashSet2.iterator();
            l lVar = null;
            while (it2.hasNext()) {
                l lVar2 = (l) it2.next();
                if (lVar2.Z) {
                    lVar = lVar2;
                }
            }
            if (lVar != null) {
                if (T != null && T.getParentActivity() != null) {
                    context = T.getParentActivity();
                } else {
                    context = LaunchActivity.N1;
                    if (context == null) {
                        context = a.b;
                    }
                }
                return new u41(h31.a(context), null);
            }
        }
        if (T != null && T.getLastSheet() != null && T.getLastSheet().i() != null) {
            return T.getLastSheet().i();
        }
        return u41.b0(T);
    }

    public static void b(boolean z, int i, h2e h2eVar, mzc mzcVar, String str, mzc mzcVar2, String str2, boolean z2, hx0 hx0Var) {
        final Context context;
        wie wieVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        xfe xfeVar;
        String str4;
        v61 v61Var;
        v61 v61Var2;
        ArrayList arrayList;
        e T;
        String str5;
        e T2;
        Context context2;
        if (mzcVar instanceof nzc) {
            nzc nzcVar = (nzc) mzcVar;
            if (hx0Var == null || (!TextUtils.isEmpty(h2eVar.in_app_origin) && TextUtils.equals(hx0Var.getOriginHost(), h2eVar.in_app_origin))) {
                if (!TextUtils.isEmpty(nzcVar.url)) {
                    if (hx0Var != null) {
                        hx0Var.v("oauth_result_confirmed", hx0.x(nzcVar.url, "result_url"));
                        return;
                    }
                    e T3 = LaunchActivity.T();
                    if (T3 != null) {
                        e21.w(T3.getContext(), nzcVar.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = mzcVar2 instanceof pzc;
                if (z5) {
                    pzc pzcVar = (pzc) mzcVar2;
                    if (pzcVar.is_app) {
                        str5 = !TextUtils.isEmpty(pzcVar.verified_app_name) ? pzcVar.verified_app_name : ki6.M0(2131743274, null);
                    } else {
                        str5 = pzcVar.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, ki6.M0(2131753081, null), nm.Q2(aje.v0(null, aje.pj, false), ki6.a0(null, null, z5 && ((pzc) mzcVar2).request_phone_number && !z2 ? 2131753080 : 2131753082, str5))).j();
                }
                if (hx0Var != null) {
                    hx0Var.v("oauth_result_confirmed", hx0.x(null, "result_url"));
                } else if (z && (T2 = LaunchActivity.T()) != null && (context2 = T2.getContext()) != null) {
                    nm.i3(new qh1(context2, (byte) 5), 800L);
                }
            }
        } else if (mzcVar instanceof ozc) {
            if (hx0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(h2eVar.url)) {
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    qk.n0(T4, h2eVar.url, false, mzcVar2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (T = LaunchActivity.T()) != null) {
                qk.n0(T, str, false, mzcVar2 == null);
            }
        } else if (mzcVar instanceof pzc) {
            final pzc pzcVar2 = (pzc) mzcVar;
            final e T5 = LaunchActivity.T();
            if (T5 == null || (context = T5.getContext()) == null) {
                return;
            }
            wie resourceProvider = T5.getResourceProvider();
            dz0 h = g59.h(1, T5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.Q = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (b6f.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new yk7((byte) 4));
            boolean z6 = h2eVar.peer != null;
            boolean z7 = pzcVar2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = nm.M(14.0f);
            int i3 = aje.c5;
            Drawable Z = aje.Z(M, T5.getThemedColor(i3));
            yje M2 = cke.M(i3);
            frameLayout3.setBackground(Z);
            cke.j(frameLayout3, Z, M2, null, resourceProvider);
            cg0 cg0Var = new cg0(context);
            cg0Var.setRoundRadius(nm.M(14.0f));
            cg0Var.getImageReceiver().E0 = true;
            sd0 sd0Var = new sd0((wie) null);
            final int[] iArr = {i};
            qzc f = b6f.h(iArr[0]).f();
            sd0Var.p(f);
            cg0Var.g(f, sd0Var);
            frameLayout3.addView(cg0Var, nqh.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = aje.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            cke.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230877);
            frameLayout3.addView(imageView, nqh.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, nqh.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
            frameLayout.addView(frameLayout2, nqh.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            cxh.a(frameLayout2);
            if (arrayList3.size() <= 1 || h2eVar.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = g59.j(context, 1);
            frameLayout.addView(j, nqh.e(-1, -1, 119));
            cg0 cg0Var2 = new cg0(context);
            cg0Var2.setRoundRadius(nm.M(40.0f));
            sd0 sd0Var2 = new sd0((wie) null);
            sd0Var2.p(pzcVar2.bot);
            cg0Var2.g(pzcVar2.bot, sd0Var2);
            j.addView(cg0Var2, nqh.t(80, 80, 49, 0, 21, 0, 16));
            if (pzcVar2.is_app) {
                if (TextUtils.isEmpty(pzcVar2.verified_app_name)) {
                    wieVar = null;
                    str3 = ki6.M0(2131743274, null);
                } else {
                    str3 = pzcVar2.verified_app_name;
                    wieVar = null;
                }
            } else {
                wieVar = null;
                str3 = pzcVar2.domain;
            }
            int i5 = aje.d5;
            TextView b = c0i.b(context, 20.0f, i5, true, wieVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(nm.R2(ki6.a0(null, null, 2131753068, str3), aje.xi, T5.getResourceProvider(), null, false));
            j.addView(b, nqh.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = c0i.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(nm.X2(ki6.M0(z7 ? 2131753089 : z6 ? 2131753087 : 2131753069, null)));
            j.addView(b2, nqh.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(pzcVar2.platform) && TextUtils.isEmpty(pzcVar2.browser) && TextUtils.isEmpty(pzcVar2.region) && TextUtils.isEmpty(pzcVar2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = nm.M(16.0f);
                int i6 = aje.X5;
                Drawable b0 = aje.b0(M3, T5.getThemedColor(i6));
                yje M4 = cke.M(i6);
                linearLayout.setBackground(b0);
                cke.j(linearLayout, b0, M4, null, resourceProvider);
                j.addView(linearLayout, nqh.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(pzcVar2.platform) && TextUtils.isEmpty(pzcVar2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = g59.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232038);
                    cke.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, nqh.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, nqh.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = c0i.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(pzcVar2.platform) ? "—" : pzcVar2.platform);
                    linearLayout2.addView(b3, nqh.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = c0i.b(context, 13.0f, aje.s6, false, null);
                    b4.setText(TextUtils.isEmpty(pzcVar2.browser) ? "—" : pzcVar2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, nqh.r(-1, -2, 55));
                    linearLayout.addView(j2, nqh.o(-1, -2));
                }
                if (TextUtils.isEmpty(pzcVar2.region) && TextUtils.isEmpty(pzcVar2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = g59.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232044);
                    cke.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, nqh.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, nqh.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = c0i.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(pzcVar2.region) ? "—" : pzcVar2.region);
                    linearLayout3.addView(b5, nqh.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = c0i.b(context, 13.0f, aje.s6, false, null);
                    b6.setText(TextUtils.isEmpty(pzcVar2.ip) ? "—" : ki6.a0(null, null, 2131753088, pzcVar2.ip));
                    linearLayout3.addView(b6, nqh.r(-1, -2, 55));
                    linearLayout.addView(j3, nqh.o(-1, -2));
                }
                TextView b7 = c0i.b(context, 14.0f, aje.s6, z4, r8);
                b7.setText(ki6.M0(2131753086, r8));
                j.addView(b7, nqh.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (pzcVar2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = nm.M(16.0f);
                int i7 = aje.X5;
                InsetDrawable b02 = aje.b0(M5, T5.getThemedColor(i7));
                yje M6 = cke.M(i7);
                frameLayout4.setBackground(b02);
                cke.j(frameLayout4, b02, M6, null, resourceProvider);
                xfe xfeVar2 = new xfe(context, T5.getResourceProvider());
                xfeVar2.f(ki6.M0(2131753091, null), true, false);
                int themedColor = T5.getThemedColor(i7);
                int i8 = aje.c6;
                wu9 X = aje.X(themedColor, T5.getThemedColor(i8), 16, 16);
                yje M7 = cke.M(i7);
                yje M8 = cke.M(i8);
                xfeVar2.setBackground(X);
                cke.j(xfeVar2, X, M7, M8, resourceProvider);
                xfeVar2.setOnClickListener(new hq6(xfeVar2, (byte) 7));
                frameLayout4.addView(xfeVar2, nqh.e(-1, -1, 119));
                j.addView(frameLayout4, nqh.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = c0i.b(context, 14.0f, aje.s6, false, null);
                b8.setText(ki6.a0(null, null, 2131753090, n6f.r(pzcVar2.bot)));
                j.addView(b8, nqh.t(-1, -2, 55, 22, 6, 22, 20));
                xfeVar = xfeVar2;
            } else {
                xfeVar = null;
            }
            LinearLayout j4 = g59.j(context, 0);
            v61 v61Var3 = new v61(T5.getResourceProvider(), context, true);
            v61Var3.setRoundRadius(24);
            int i9 = aje.j7;
            v61Var3.setColor(T5.getThemedColor(i9));
            if (v61Var3.getBackground() != null) {
                Drawable background = v61Var3.getBackground();
                yje M9 = cke.M(i9);
                v61Var3.setBackground(background);
                str4 = null;
                cke.j(v61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            v61Var3.setText(ki6.M0(2131751527, str4));
            j4.addView(v61Var3, nqh.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            v61 v61Var4 = new v61(T5.getResourceProvider(), context, true);
            v61Var4.setRoundRadius(24);
            v61Var4.setText(ki6.M0(2131753079, null));
            j4.addView(v61Var4, nqh.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            j.addView(j4, nqh.t(-1, -2, 7, 12, 12, 12, 8));
            h.A0 = new mc5(v61Var4, (byte) 1);
            boolean[] zArr = {false};
            dz0[] dz0VarArr = {null};
            a9c[] a9cVarArr = {null};
            h.q0(aje.U6);
            String[] strArr = {str2};
            xfe xfeVar3 = xfeVar;
            fz7 fz7Var = new fz7(iArr, v61Var4, v61Var3, h2eVar, h, z, str, mzcVar2, strArr, z2, hx0Var, str6, resourceProvider);
            v61 v61Var5 = v61Var4;
            v61 v61Var6 = v61Var3;
            if (pzcVar2.user_id_hint != 0 && b6f.h(i).e() != pzcVar2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    v61Var = v61Var5;
                    v61Var2 = v61Var6;
                    if (b6f.h(num.intValue()).e() == pzcVar2.user_id_hint) {
                        fz7Var.a(num);
                        break;
                    }
                    v61Var6 = v61Var2;
                    v61Var5 = v61Var;
                    arrayList3 = arrayList;
                }
            }
            v61Var = v61Var5;
            v61Var2 = v61Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new yi(h, frameLayout3, arrayList, iArr, fz7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final v61 v61Var7 = v61Var2;
            final v61 v61Var8 = v61Var;
            v61Var7.setOnClickListener(new l83(v61Var8, h2eVar, zArr2, h, v61Var7, hx0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final pg pgVar = new pg(pzcVar2, strArr, context, i, new gz7(v61Var8, v61Var7, pzcVar2, a9cVarArr, h2eVar, strArr, xfeVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, hx0Var), T5, (byte) 8);
            final boolean z8 = z6;
            final boolean z9 = z3;
            v61Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!v61.this.U && !v61Var7.U) {
                        pzc pzcVar3 = pzcVar2;
                        boolean z10 = pzcVar3.request_phone_number;
                        final pg pgVar2 = pgVar;
                        if (z10) {
                            qzc f2 = b6f.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T5.getResourceProvider(), context);
                            String M0 = ki6.M0(2131753075, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (z8 && !z9) {
                                str7 = n6f.r(pzcVar3.bot);
                            } else {
                                str7 = str6;
                            }
                            sf8 g = sf8.g();
                            zeVar.X = nm.X2(ki6.a0(null, null, 2131753072, str7, g.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = ki6.M0(2131753073, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new re() {
                                @Override
                                public final void u(ze zeVar2, int i11) {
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
                            alertDialog$Builder.j(ki6.M0(2131753074, null), new re() {
                                @Override
                                public final void u(ze zeVar2, int i11) {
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
            h.setOnDismissListener(new dw0(zArr, a9cVarArr, dz0VarArr, new dz0[1]));
            dz0 dz0Var = a;
            if (dz0Var != null) {
                dz0Var.dismiss();
                a = null;
            }
            qb5 qb5Var = new qb5(pzcVar2, h, dz0VarArr, context, iArr, resourceProvider, zArr, a9cVarArr, pgVar);
            if (pzcVar2.match_codes_first && !pzcVar2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, pzcVar2.match_codes, str6, new ez7(context, strArr, h2eVar, i, qb5Var, str6, resourceProvider), false, new ua6(zArr2, hx0Var, h2eVar, i, (byte) 15), T5.getResourceProvider());
            } else {
                qb5Var.run();
            }
        }
    }

    public static dz0 c(Context context, int i, ArrayList arrayList, String str, d8f d8fVar, boolean z, Runnable runnable, wie wieVar) {
        int i2;
        int i3;
        oc1 oc1Var;
        int i4;
        dz0[] dz0VarArr = new dz0[1];
        dz0 h = g59.h(1, null, context, false);
        LinearLayout j = g59.j(context, 1);
        h.Q = j;
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        cke.X(textView, aje.A6, wieVar);
        j.addView(textView, nqh.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, nm.M(19.0f), 0, nm.M(19.0f));
        j.addView(linearLayout, nqh.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (b6f.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        cg0[] cg0VarArr = new cg0[arrayList.size()];
        boolean z2 = true;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            String str2 = (String) arrayList.get(i5);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = nm.M(70.0f);
            int i6 = aje.A6;
            dz0 dz0Var = h;
            int i7 = i5;
            ShapeDrawable I = aje.I(M, aje.q1(0.05f, aje.u0(i6, wieVar)));
            yje K = cke.K(0.05f, i6);
            frameLayout.setBackground(I);
            cke.j(frameLayout, I, K, null, wieVar);
            jz3 f = nz3.f(str2);
            if (f == null) {
                oc1Var = new oc1(new qfe(str2, 30.0f, nm.o()), wieVar, false, (byte) 3);
                z2 = false;
            } else {
                oc1Var = f;
            }
            cg0 cg0Var = new cg0(context);
            cg0VarArr[i7] = cg0Var;
            cg0Var.getImageReceiver().d = i2;
            cg0Var.k(null, null, null, null, oc1Var, null);
            yv7.i(cg0Var);
            frameLayout.addView(cg0Var, nqh.e(40, 40, 17));
            if (i7 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, nqh.t(70, 70, 16, i4, 0, 0, 0));
            cxh.a(frameLayout);
            frameLayout.setOnClickListener(new k35(dz0VarArr, d8fVar, str2, (byte) 10));
            i5 = i7 + 1;
            h = dz0Var;
        }
        dz0 dz0Var2 = h;
        ?? tLObject = new TLObject();
        tLObject.short_name = "RestrictedEmoji";
        sy6.e0(i2).n0(tLObject, null, false, false, new aa5(arrayList, cg0VarArr, (byte) 16));
        if (z2) {
            i3 = 2131753070;
        } else {
            i3 = 2131753071;
        }
        textView.setText(ki6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        cke.X(textView2, aje.s6, wieVar);
        textView2.setText(nm.R2(ki6.a0(null, null, 2131753078, str), aje.xi, null, null, false));
        j.addView(textView2, nqh.t(-1, -2, 1, 0, 23, 0, 11));
        v61 h2 = emb.h(24, wieVar, context, true);
        if (z) {
            h2.e();
            h2.setText(ki6.M0(2131752532, null));
        } else {
            int i8 = aje.j7;
            h2.setColor(aje.u0(i8, wieVar));
            if (h2.getBackground() != null) {
                Drawable background = h2.getBackground();
                yje M2 = cke.M(i8);
                h2.setBackground(background);
                cke.j(h2, background, M2, null, wieVar);
            }
            h2.setText(ki6.M0(2131751527, null));
        }
        j.addView(h2, nqh.t(-1, 48, 7, 12, 12, 12, 12));
        h2.setOnClickListener(new k35(h2, dz0VarArr, runnable, (byte) 11));
        dz0Var2.show();
        dz0VarArr[0] = dz0Var2;
        return dz0Var2;
    }
}
