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
public abstract class gw7 {
    public static sy0 a;

    public static j41 a() {
        Context context;
        Context context2;
        e T = LaunchActivity.T();
        HashSet hashSet = cy0.e1;
        if (!hashSet.isEmpty()) {
            Iterator it = hashSet.iterator();
            cy0 cy0Var = null;
            while (it.hasNext()) {
                cy0 cy0Var2 = (cy0) it.next();
                if (cy0Var2.d1) {
                    cy0Var = cy0Var2;
                }
            }
            if (cy0Var != null) {
                if (T != null && T.getParentActivity() != null) {
                    context2 = T.getParentActivity();
                } else {
                    context2 = LaunchActivity.N1;
                    if (context2 == null) {
                        context2 = a.b;
                    }
                }
                return new j41(w21.a(context2), null);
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
                return new j41(w21.a(context), null);
            }
        }
        if (T != null && T.getLastSheet() != null && T.getLastSheet().j() != null) {
            return T.getLastSheet().j();
        }
        return j41.b0(T);
    }

    public static void b(boolean z, int i, fee feeVar, o8d o8dVar, String str, o8d o8dVar2, String str2, boolean z2, ww0 ww0Var) {
        final Context context;
        wue wueVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        vre vreVar;
        String str4;
        k61 k61Var;
        k61 k61Var2;
        ArrayList arrayList;
        e T;
        String str5;
        e T2;
        Context context2;
        if (o8dVar instanceof p8d) {
            p8d p8dVar = (p8d) o8dVar;
            if (ww0Var == null || (!TextUtils.isEmpty(feeVar.in_app_origin) && TextUtils.equals(ww0Var.getOriginHost(), feeVar.in_app_origin))) {
                if (!TextUtils.isEmpty(p8dVar.url)) {
                    if (ww0Var != null) {
                        ww0Var.v("oauth_result_confirmed", ww0.x(p8dVar.url, "result_url"));
                        return;
                    }
                    e T3 = LaunchActivity.T();
                    if (T3 != null) {
                        j4h.w(T3.getContext(), p8dVar.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = o8dVar2 instanceof r8d;
                if (z5) {
                    r8d r8dVar = (r8d) o8dVar2;
                    if (r8dVar.is_app) {
                        str5 = !TextUtils.isEmpty(r8dVar.verified_app_name) ? r8dVar.verified_app_name : rf6.M0(2131743238, null);
                    } else {
                        str5 = r8dVar.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, rf6.M0(2131753081, null), pm.Q2(ave.v0(null, ave.pj, false), rf6.a0(null, null, z5 && ((r8d) o8dVar2).request_phone_number && !z2 ? 2131753080 : 2131753082, str5))).j();
                }
                if (ww0Var != null) {
                    ww0Var.v("oauth_result_confirmed", ww0.x(null, "result_url"));
                } else if (z && (T2 = LaunchActivity.T()) != null && (context2 = T2.getContext()) != null) {
                    pm.i3(new ch1(context2, (byte) 5), 800L);
                }
            }
        } else if (o8dVar instanceof q8d) {
            if (ww0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(feeVar.url)) {
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    sk.n0(T4, feeVar.url, false, o8dVar2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (T = LaunchActivity.T()) != null) {
                sk.n0(T, str, false, o8dVar2 == null);
            }
        } else if (o8dVar instanceof r8d) {
            final r8d r8dVar2 = (r8d) o8dVar;
            final e T5 = LaunchActivity.T();
            if (T5 == null || (context = T5.getContext()) == null) {
                return;
            }
            wue resourceProvider = T5.getResourceProvider();
            sy0 g = dd8.g(1, T5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            g.Q = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (zhf.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new eh7((byte) 7));
            boolean z6 = feeVar.peer != null;
            boolean z7 = r8dVar2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = pm.M(14.0f);
            int i3 = ave.c5;
            Drawable Z = ave.Z(M, T5.getThemedColor(i3));
            xve M2 = bwe.M(i3);
            frameLayout3.setBackground(Z);
            bwe.j(frameLayout3, Z, M2, null, resourceProvider);
            wf0 wf0Var = new wf0(context);
            wf0Var.setRoundRadius(pm.M(14.0f));
            wf0Var.getImageReceiver().E0 = true;
            nd0 nd0Var = new nd0((wue) null);
            final int[] iArr = {i};
            s8d f = zhf.h(iArr[0]).f();
            nd0Var.p(f);
            wf0Var.g(f, nd0Var);
            frameLayout3.addView(wf0Var, g2i.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = ave.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            bwe.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230877);
            frameLayout3.addView(imageView, g2i.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, g2i.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
            frameLayout.addView(frameLayout2, g2i.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            u8i.a(frameLayout2);
            if (arrayList3.size() <= 1 || feeVar.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = dd8.j(context, 1);
            frameLayout.addView(j, g2i.e(-1, -1, 119));
            wf0 wf0Var2 = new wf0(context);
            wf0Var2.setRoundRadius(pm.M(40.0f));
            nd0 nd0Var2 = new nd0((wue) null);
            nd0Var2.p(r8dVar2.bot);
            wf0Var2.g(r8dVar2.bot, nd0Var2);
            j.addView(wf0Var2, g2i.t(80, 80, 49, 0, 21, 0, 16));
            if (r8dVar2.is_app) {
                if (TextUtils.isEmpty(r8dVar2.verified_app_name)) {
                    wueVar = null;
                    str3 = rf6.M0(2131743238, null);
                } else {
                    str3 = r8dVar2.verified_app_name;
                    wueVar = null;
                }
            } else {
                wueVar = null;
                str3 = r8dVar2.domain;
            }
            int i5 = ave.d5;
            TextView b = nci.b(context, 20.0f, i5, true, wueVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(pm.R2(rf6.a0(null, null, 2131753068, str3), ave.xi, T5.getResourceProvider(), null, false));
            j.addView(b, g2i.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = nci.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(pm.X2(rf6.M0(z7 ? 2131753089 : z6 ? 2131753087 : 2131753069, null)));
            j.addView(b2, g2i.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(r8dVar2.platform) && TextUtils.isEmpty(r8dVar2.browser) && TextUtils.isEmpty(r8dVar2.region) && TextUtils.isEmpty(r8dVar2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = pm.M(16.0f);
                int i6 = ave.X5;
                Drawable b0 = ave.b0(M3, T5.getThemedColor(i6));
                xve M4 = bwe.M(i6);
                linearLayout.setBackground(b0);
                bwe.j(linearLayout, b0, M4, null, resourceProvider);
                j.addView(linearLayout, g2i.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(r8dVar2.platform) && TextUtils.isEmpty(r8dVar2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = dd8.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232038);
                    bwe.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, g2i.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, g2i.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = nci.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(r8dVar2.platform) ? "—" : r8dVar2.platform);
                    linearLayout2.addView(b3, g2i.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = nci.b(context, 13.0f, ave.s6, false, null);
                    b4.setText(TextUtils.isEmpty(r8dVar2.browser) ? "—" : r8dVar2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, g2i.r(-1, -2, 55));
                    linearLayout.addView(j2, g2i.o(-1, -2));
                }
                if (TextUtils.isEmpty(r8dVar2.region) && TextUtils.isEmpty(r8dVar2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = dd8.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232044);
                    bwe.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, g2i.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, g2i.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = nci.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(r8dVar2.region) ? "—" : r8dVar2.region);
                    linearLayout3.addView(b5, g2i.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = nci.b(context, 13.0f, ave.s6, false, null);
                    b6.setText(TextUtils.isEmpty(r8dVar2.ip) ? "—" : rf6.a0(null, null, 2131753088, r8dVar2.ip));
                    linearLayout3.addView(b6, g2i.r(-1, -2, 55));
                    linearLayout.addView(j3, g2i.o(-1, -2));
                }
                TextView b7 = nci.b(context, 14.0f, ave.s6, z4, r8);
                b7.setText(rf6.M0(2131753086, r8));
                j.addView(b7, g2i.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (r8dVar2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = pm.M(16.0f);
                int i7 = ave.X5;
                InsetDrawable b02 = ave.b0(M5, T5.getThemedColor(i7));
                xve M6 = bwe.M(i7);
                frameLayout4.setBackground(b02);
                bwe.j(frameLayout4, b02, M6, null, resourceProvider);
                vre vreVar2 = new vre(context, T5.getResourceProvider());
                vreVar2.f(rf6.M0(2131753091, null), true, false);
                int themedColor = T5.getThemedColor(i7);
                int i8 = ave.c6;
                rq9 X = ave.X(themedColor, T5.getThemedColor(i8), 16, 16);
                xve M7 = bwe.M(i7);
                xve M8 = bwe.M(i8);
                vreVar2.setBackground(X);
                bwe.j(vreVar2, X, M7, M8, resourceProvider);
                vreVar2.setOnClickListener(new ln6(vreVar2, (byte) 7));
                frameLayout4.addView(vreVar2, g2i.e(-1, -1, 119));
                j.addView(frameLayout4, g2i.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = nci.b(context, 14.0f, ave.s6, false, null);
                b8.setText(rf6.a0(null, null, 2131753090, iif.r(r8dVar2.bot)));
                j.addView(b8, g2i.t(-1, -2, 55, 22, 6, 22, 20));
                vreVar = vreVar2;
            } else {
                vreVar = null;
            }
            LinearLayout j4 = dd8.j(context, 0);
            k61 k61Var3 = new k61(T5.getResourceProvider(), context, true);
            k61Var3.setRoundRadius(24);
            int i9 = ave.j7;
            k61Var3.setColor(T5.getThemedColor(i9));
            if (k61Var3.getBackground() != null) {
                Drawable background = k61Var3.getBackground();
                xve M9 = bwe.M(i9);
                k61Var3.setBackground(background);
                str4 = null;
                bwe.j(k61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            k61Var3.setText(rf6.M0(2131751527, str4));
            j4.addView(k61Var3, g2i.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            k61 k61Var4 = new k61(T5.getResourceProvider(), context, true);
            k61Var4.setRoundRadius(24);
            k61Var4.setText(rf6.M0(2131753079, null));
            j4.addView(k61Var4, g2i.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            j.addView(j4, g2i.t(-1, -2, 7, 12, 12, 12, 8));
            g.A0 = new u95(k61Var4, (byte) 1);
            boolean[] zArr = {false};
            sy0[] sy0VarArr = {null};
            v7c[] v7cVarArr = {null};
            g.p0(ave.U6);
            String[] strArr = {str2};
            vre vreVar3 = vreVar;
            ew7 ew7Var = new ew7(iArr, k61Var4, k61Var3, feeVar, g, z, str, o8dVar2, strArr, z2, ww0Var, str6, resourceProvider);
            k61 k61Var5 = k61Var4;
            k61 k61Var6 = k61Var3;
            if (r8dVar2.user_id_hint != 0 && zhf.h(i).e() != r8dVar2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    k61Var = k61Var5;
                    k61Var2 = k61Var6;
                    if (zhf.h(num.intValue()).e() == r8dVar2.user_id_hint) {
                        ew7Var.a(num);
                        break;
                    }
                    k61Var6 = k61Var2;
                    k61Var5 = k61Var;
                    arrayList3 = arrayList;
                }
            }
            k61Var = k61Var5;
            k61Var2 = k61Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new bj(g, frameLayout3, arrayList, iArr, ew7Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final k61 k61Var7 = k61Var2;
            final k61 k61Var8 = k61Var;
            k61Var7.setOnClickListener(new x63(k61Var8, feeVar, zArr2, g, k61Var7, ww0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final rg rgVar = new rg(r8dVar2, strArr, context, i, new fw7(k61Var8, k61Var7, r8dVar2, v7cVarArr, feeVar, strArr, vreVar3, zArr3, zArr, iArr, zArr2, g, str6, resourceProvider, z, str, ww0Var), T5, (byte) 8);
            final boolean z8 = z6;
            final boolean z9 = z3;
            k61Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!k61.this.U && !k61Var7.U) {
                        r8d r8dVar3 = r8dVar2;
                        boolean z10 = r8dVar3.request_phone_number;
                        final rg rgVar2 = rgVar;
                        if (z10) {
                            s8d f2 = zhf.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T5.getResourceProvider(), context);
                            String M0 = rf6.M0(2131753075, null);
                            bf bfVar = alertDialog$Builder.a;
                            bfVar.V = M0;
                            if (z8 && !z9) {
                                str7 = iif.r(r8dVar3.bot);
                            } else {
                                str7 = str6;
                            }
                            oc8 g2 = oc8.g();
                            bfVar.X = pm.X2(rf6.a0(null, null, 2131753072, str7, g2.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = rf6.M0(2131753073, null);
                            final boolean[] zArr4 = zArr3;
                            alertDialog$Builder.g(M02, new te() {
                                @Override
                                public final void q(bf bfVar2, int i11) {
                                    byte b9 = r3;
                                    rg rgVar3 = rgVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            rgVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            rgVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.j(rf6.M0(2131753074, null), new te() {
                                @Override
                                public final void q(bf bfVar2, int i11) {
                                    byte b9 = r3;
                                    rg rgVar3 = rgVar2;
                                    boolean[] zArr5 = zArr4;
                                    switch (b9) {
                                        case 0:
                                            zArr5[0] = false;
                                            rgVar3.run();
                                            return;
                                        default:
                                            zArr5[0] = true;
                                            rgVar3.run();
                                            return;
                                    }
                                }
                            });
                            alertDialog$Builder.c(-2);
                            alertDialog$Builder.o();
                            return;
                        }
                        rgVar2.run();
                    }
                }
            });
            g.setOnDismissListener(new sv0(zArr, v7cVarArr, sy0VarArr, new sy0[1]));
            sy0 sy0Var = a;
            if (sy0Var != null) {
                sy0Var.dismiss();
                a = null;
            }
            y85 y85Var = new y85(r8dVar2, g, sy0VarArr, context, iArr, resourceProvider, zArr, v7cVarArr, rgVar);
            if (r8dVar2.match_codes_first && !r8dVar2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, r8dVar2.match_codes, str6, new dw7(context, strArr, feeVar, i, y85Var, str6, resourceProvider), false, new l76(zArr2, ww0Var, feeVar, i, (byte) 15), T5.getResourceProvider());
            } else {
                y85Var.run();
            }
        }
    }

    public static sy0 c(Context context, int i, ArrayList arrayList, String str, yjf yjfVar, boolean z, Runnable runnable, wue wueVar) {
        int i2;
        int i3;
        ac1 ac1Var;
        int i4;
        sy0[] sy0VarArr = new sy0[1];
        sy0 g = dd8.g(1, null, context, false);
        LinearLayout j = dd8.j(context, 1);
        g.Q = j;
        TextView textView = new TextView(context);
        textView.setTypeface(pm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        bwe.X(textView, ave.A6, wueVar);
        j.addView(textView, g2i.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, pm.M(19.0f), 0, pm.M(19.0f));
        j.addView(linearLayout, g2i.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (zhf.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
                    break;
                }
                i2++;
            }
        }
        i2 = i;
        wf0[] wf0VarArr = new wf0[arrayList.size()];
        boolean z2 = true;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            String str2 = (String) arrayList.get(i5);
            FrameLayout frameLayout = new FrameLayout(context);
            int M = pm.M(70.0f);
            int i6 = ave.A6;
            sy0 sy0Var = g;
            int i7 = i5;
            ShapeDrawable I = ave.I(M, ave.q1(0.05f, ave.u0(i6, wueVar)));
            xve K = bwe.K(0.05f, i6);
            frameLayout.setBackground(I);
            bwe.j(frameLayout, I, K, null, wueVar);
            sx3 f = wx3.f(str2);
            if (f == null) {
                ac1Var = new ac1(new ore(str2, 30.0f, pm.o()), wueVar, false, (byte) 3);
                z2 = false;
            } else {
                ac1Var = f;
            }
            wf0 wf0Var = new wf0(context);
            wf0VarArr[i7] = wf0Var;
            wf0Var.getImageReceiver().d = i2;
            wf0Var.k(null, null, null, null, ac1Var, null);
            ws7.i(wf0Var);
            frameLayout.addView(wf0Var, g2i.e(40, 40, 17));
            if (i7 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, g2i.t(70, 70, 16, i4, 0, 0, 0));
            u8i.a(frameLayout);
            frameLayout.setOnClickListener(new v05(sy0VarArr, yjfVar, str2, (byte) 10));
            i5 = i7 + 1;
            g = sy0Var;
        }
        sy0 sy0Var2 = g;
        ?? tLObject = new TLObject();
        tLObject.short_name = "RestrictedEmoji";
        cw6.e0(i2).n0(tLObject, null, false, false, new i75(arrayList, wf0VarArr, (byte) 15));
        if (z2) {
            i3 = 2131753070;
        } else {
            i3 = 2131753071;
        }
        textView.setText(rf6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        bwe.X(textView2, ave.s6, wueVar);
        textView2.setText(pm.R2(rf6.a0(null, null, 2131753078, str), ave.xi, null, null, false));
        j.addView(textView2, g2i.t(-1, -2, 1, 0, 23, 0, 11));
        k61 i8 = loa.i(24, wueVar, context, true);
        if (z) {
            i8.e();
            i8.setText(rf6.M0(2131752532, null));
        } else {
            int i9 = ave.j7;
            i8.setColor(ave.u0(i9, wueVar));
            if (i8.getBackground() != null) {
                Drawable background = i8.getBackground();
                xve M2 = bwe.M(i9);
                i8.setBackground(background);
                bwe.j(i8, background, M2, null, wueVar);
            }
            i8.setText(rf6.M0(2131751527, null));
        }
        j.addView(i8, g2i.t(-1, 48, 7, 12, 12, 12, 12));
        i8.setOnClickListener(new v05(i8, sy0VarArr, runnable, (byte) 11));
        sy0Var2.show();
        sy0VarArr[0] = sy0Var2;
        return sy0Var2;
    }
}
