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
public abstract class n08 {
    public static dz0 a;

    public static v41 a() {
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
                return new v41(i31.a(context2), null);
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
                return new v41(i31.a(context), null);
            }
        }
        if (T != null && T.getLastSheet() != null && T.getLastSheet().i() != null) {
            return T.getLastSheet().i();
        }
        return v41.b0(T);
    }

    public static void b(boolean z, int i, e5e e5eVar, g2d g2dVar, String str, g2d g2dVar2, String str2, boolean z2, hx0 hx0Var) {
        final Context context;
        ule uleVar;
        String str3;
        boolean z3;
        ?? r8;
        boolean z4;
        tie tieVar;
        String str4;
        w61 w61Var;
        w61 w61Var2;
        ArrayList arrayList;
        e T;
        String str5;
        e T2;
        Context context2;
        if (g2dVar instanceof h2d) {
            h2d h2dVar = (h2d) g2dVar;
            if (hx0Var == null || (!TextUtils.isEmpty(e5eVar.in_app_origin) && TextUtils.equals(hx0Var.getOriginHost(), e5eVar.in_app_origin))) {
                if (!TextUtils.isEmpty(h2dVar.url)) {
                    if (hx0Var != null) {
                        hx0Var.v("oauth_result_confirmed", hx0.x(h2dVar.url, "result_url"));
                        return;
                    }
                    e T3 = LaunchActivity.T();
                    if (T3 != null) {
                        f21.w(T3.getContext(), h2dVar.url, true);
                        return;
                    }
                    return;
                }
                boolean z5 = g2dVar2 instanceof j2d;
                if (z5) {
                    j2d j2dVar = (j2d) g2dVar2;
                    if (j2dVar.is_app) {
                        str5 = !TextUtils.isEmpty(j2dVar.verified_app_name) ? j2dVar.verified_app_name : fj6.M0(2131743240, null);
                    } else {
                        str5 = j2dVar.domain;
                    }
                } else {
                    str5 = null;
                }
                if (!TextUtils.isEmpty(str5)) {
                    a().I(2131623990, fj6.M0(2131753081, null), nm.Q2(yle.v0(null, yle.pj, false), fj6.a0(null, null, z5 && ((j2d) g2dVar2).request_phone_number && !z2 ? 2131753080 : 2131753082, str5))).j();
                }
                if (hx0Var != null) {
                    hx0Var.v("oauth_result_confirmed", hx0.x(null, "result_url"));
                } else if (z && (T2 = LaunchActivity.T()) != null && (context2 = T2.getContext()) != null) {
                    nm.i3(new rh1(context2, (byte) 5), 800L);
                }
            }
        } else if (g2dVar instanceof i2d) {
            if (hx0Var != null) {
                return;
            }
            if (!TextUtils.isEmpty(e5eVar.url)) {
                e T4 = LaunchActivity.T();
                if (T4 != null) {
                    qk.n0(T4, e5eVar.url, false, g2dVar2 == null);
                }
            } else if (!TextUtils.isEmpty(str) && (T = LaunchActivity.T()) != null) {
                qk.n0(T, str, false, g2dVar2 == null);
            }
        } else if (g2dVar instanceof j2d) {
            final j2d j2dVar2 = (j2d) g2dVar;
            final e T5 = LaunchActivity.T();
            if (T5 == null || (context = T5.getContext()) == null) {
                return;
            }
            ule resourceProvider = T5.getResourceProvider();
            dz0 h = y69.h(1, T5.getResourceProvider(), context, false);
            FrameLayout frameLayout = new FrameLayout(context);
            h.Q = frameLayout;
            ArrayList arrayList2 = new ArrayList();
            boolean isTestBackend = ConnectionsManager.getInstance(i).isTestBackend();
            arrayList2.clear();
            for (int i2 = 0; i2 < 4; i2++) {
                if (t9f.h(i2).o() && ConnectionsManager.getInstance(i2).isTestBackend() == isTestBackend) {
                    arrayList2.add(Integer.valueOf(i2));
                }
            }
            Collections.sort(arrayList2, new il7((byte) 7));
            boolean z6 = e5eVar.peer != null;
            boolean z7 = j2dVar2.is_app;
            FrameLayout frameLayout2 = new FrameLayout(context);
            FrameLayout frameLayout3 = new FrameLayout(context);
            int M = nm.M(14.0f);
            int i3 = yle.c5;
            Drawable Z = yle.Z(M, T5.getThemedColor(i3));
            wme M2 = ane.M(i3);
            frameLayout3.setBackground(Z);
            ane.j(frameLayout3, Z, M2, null, resourceProvider);
            cg0 cg0Var = new cg0(context);
            cg0Var.setRoundRadius(nm.M(14.0f));
            cg0Var.getImageReceiver().E0 = true;
            sd0 sd0Var = new sd0((ule) null);
            final int[] iArr = {i};
            k2d f = t9f.h(iArr[0]).f();
            sd0Var.p(f);
            cg0Var.g(f, sd0Var);
            frameLayout3.addView(cg0Var, euh.e(28, 28, 115));
            ImageView imageView = new ImageView(context);
            imageView.setScaleType(ImageView.ScaleType.CENTER);
            int i4 = yle.l5;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            ane.s(imageView, i4, resourceProvider, mode);
            imageView.setImageResource(2131230877);
            frameLayout3.addView(imageView, euh.d(18, 18.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
            frameLayout2.addView(frameLayout3, euh.e(52, 28, 17));
            ArrayList arrayList3 = arrayList2;
            frameLayout2.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
            frameLayout.addView(frameLayout2, euh.q(-2, -2, 0.0f, 51, 6, 4, 6, 0));
            u0i.a(frameLayout2);
            if (arrayList3.size() <= 1 || e5eVar.peer != null) {
                frameLayout2.setVisibility(8);
            }
            LinearLayout j = y69.j(context, 1);
            frameLayout.addView(j, euh.e(-1, -1, 119));
            cg0 cg0Var2 = new cg0(context);
            cg0Var2.setRoundRadius(nm.M(40.0f));
            sd0 sd0Var2 = new sd0((ule) null);
            sd0Var2.p(j2dVar2.bot);
            cg0Var2.g(j2dVar2.bot, sd0Var2);
            j.addView(cg0Var2, euh.t(80, 80, 49, 0, 21, 0, 16));
            if (j2dVar2.is_app) {
                if (TextUtils.isEmpty(j2dVar2.verified_app_name)) {
                    uleVar = null;
                    str3 = fj6.M0(2131743240, null);
                } else {
                    str3 = j2dVar2.verified_app_name;
                    uleVar = null;
                }
            } else {
                uleVar = null;
                str3 = j2dVar2.domain;
            }
            int i5 = yle.d5;
            TextView b = s3i.b(context, 20.0f, i5, true, uleVar);
            b.setGravity(17);
            final String str6 = str3;
            b.setText(nm.R2(fj6.a0(null, null, 2131753068, str3), yle.xi, T5.getResourceProvider(), null, false));
            j.addView(b, euh.s(-1, -2, 49, 32.0f, 0.0f, 32.0f, 9.66f));
            TextView b2 = s3i.b(context, 14.0f, i5, false, null);
            b2.setGravity(17);
            b2.setText(nm.X2(fj6.M0(z7 ? 2131753089 : z6 ? 2131753087 : 2131753069, null)));
            j.addView(b2, euh.t(-1, -2, 49, 32, 0, 32, 24));
            if (TextUtils.isEmpty(j2dVar2.platform) && TextUtils.isEmpty(j2dVar2.browser) && TextUtils.isEmpty(j2dVar2.region) && TextUtils.isEmpty(j2dVar2.ip)) {
                z3 = z7;
            } else {
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setClipToPadding(false);
                linearLayout.setClipChildren(false);
                linearLayout.setOrientation(1);
                int M3 = nm.M(16.0f);
                int i6 = yle.X5;
                Drawable b0 = yle.b0(M3, T5.getThemedColor(i6));
                wme M4 = ane.M(i6);
                linearLayout.setBackground(b0);
                ane.j(linearLayout, b0, M4, null, resourceProvider);
                j.addView(linearLayout, euh.t(-1, -2, 55, 9, -3, 9, -3));
                if (TextUtils.isEmpty(j2dVar2.platform) && TextUtils.isEmpty(j2dVar2.browser)) {
                    z3 = z7;
                } else {
                    LinearLayout j2 = y69.j(context, 0);
                    ImageView imageView2 = new ImageView(context);
                    imageView2.setImageResource(2131232038);
                    ane.s(imageView2, i5, resourceProvider, mode);
                    j2.addView(imageView2, euh.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.setOrientation(1);
                    j2.addView(linearLayout2, euh.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b3 = s3i.b(context, 16.0f, i5, false, null);
                    b3.setText(TextUtils.isEmpty(j2dVar2.platform) ? "—" : j2dVar2.platform);
                    linearLayout2.addView(b3, euh.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    TextView b4 = s3i.b(context, 13.0f, yle.s6, false, null);
                    b4.setText(TextUtils.isEmpty(j2dVar2.browser) ? "—" : j2dVar2.browser);
                    z3 = z7;
                    linearLayout2.addView(b4, euh.r(-1, -2, 55));
                    linearLayout.addView(j2, euh.o(-1, -2));
                }
                if (TextUtils.isEmpty(j2dVar2.region) && TextUtils.isEmpty(j2dVar2.ip)) {
                    r8 = 0;
                    z4 = false;
                } else {
                    LinearLayout j3 = y69.j(context, 0);
                    ImageView imageView3 = new ImageView(context);
                    imageView3.setImageResource(2131232044);
                    ane.s(imageView3, i5, resourceProvider, mode);
                    j3.addView(imageView3, euh.t(24, 24, 19, 17, 0, 20, 0));
                    LinearLayout linearLayout3 = new LinearLayout(context);
                    linearLayout3.setOrientation(1);
                    j3.addView(linearLayout3, euh.s(-1, -2, 55, 0.0f, 10.66f, 20.0f, 11.0f));
                    TextView b5 = s3i.b(context, 16.0f, i5, false, null);
                    b5.setText(TextUtils.isEmpty(j2dVar2.region) ? "—" : j2dVar2.region);
                    linearLayout3.addView(b5, euh.s(-1, -2, 55, 0.0f, 0.0f, 0.0f, 4.33f));
                    r8 = 0;
                    z4 = false;
                    TextView b6 = s3i.b(context, 13.0f, yle.s6, false, null);
                    b6.setText(TextUtils.isEmpty(j2dVar2.ip) ? "—" : fj6.a0(null, null, 2131753088, j2dVar2.ip));
                    linearLayout3.addView(b6, euh.r(-1, -2, 55));
                    linearLayout.addView(j3, euh.o(-1, -2));
                }
                TextView b7 = s3i.b(context, 14.0f, yle.s6, z4, r8);
                b7.setText(fj6.M0(2131753086, r8));
                j.addView(b7, euh.t(-1, -2, 55, 22, 5, 22, 20));
            }
            if (j2dVar2.request_write_access) {
                FrameLayout frameLayout4 = new FrameLayout(context);
                int M5 = nm.M(16.0f);
                int i7 = yle.X5;
                InsetDrawable b02 = yle.b0(M5, T5.getThemedColor(i7));
                wme M6 = ane.M(i7);
                frameLayout4.setBackground(b02);
                ane.j(frameLayout4, b02, M6, null, resourceProvider);
                tie tieVar2 = new tie(context, T5.getResourceProvider());
                tieVar2.f(fj6.M0(2131753091, null), true, false);
                int themedColor = T5.getThemedColor(i7);
                int i8 = yle.c6;
                qw9 X = yle.X(themedColor, T5.getThemedColor(i8), 16, 16);
                wme M7 = ane.M(i7);
                wme M8 = ane.M(i8);
                tieVar2.setBackground(X);
                ane.j(tieVar2, X, M7, M8, resourceProvider);
                tieVar2.setOnClickListener(new cr6(tieVar2, (byte) 7));
                frameLayout4.addView(tieVar2, euh.e(-1, -1, 119));
                j.addView(frameLayout4, euh.t(-1, -2, 7, 9, -3, 9, -3));
                TextView b8 = s3i.b(context, 14.0f, yle.s6, false, null);
                b8.setText(fj6.a0(null, null, 2131753090, faf.r(j2dVar2.bot)));
                j.addView(b8, euh.t(-1, -2, 55, 22, 6, 22, 20));
                tieVar = tieVar2;
            } else {
                tieVar = null;
            }
            LinearLayout j4 = y69.j(context, 0);
            w61 w61Var3 = new w61(T5.getResourceProvider(), context, true);
            w61Var3.setRoundRadius(24);
            int i9 = yle.j7;
            w61Var3.setColor(T5.getThemedColor(i9));
            if (w61Var3.getBackground() != null) {
                Drawable background = w61Var3.getBackground();
                wme M9 = ane.M(i9);
                w61Var3.setBackground(background);
                str4 = null;
                ane.j(w61Var3, background, M9, null, resourceProvider);
            } else {
                str4 = null;
            }
            w61Var3.setText(fj6.M0(2131751527, str4));
            j4.addView(w61Var3, euh.q(-1, 48, 1.0f, 119, 0, 0, 5, 0));
            w61 w61Var4 = new w61(T5.getResourceProvider(), context, true);
            w61Var4.setRoundRadius(24);
            w61Var4.setText(fj6.M0(2131753079, null));
            j4.addView(w61Var4, euh.q(-1, 48, 1.0f, 119, 5, 0, 0, 0));
            j.addView(j4, euh.t(-1, -2, 7, 12, 12, 12, 8));
            h.A0 = new oc5(w61Var4, (byte) 1);
            boolean[] zArr = {false};
            dz0[] dz0VarArr = {null};
            rbc[] rbcVarArr = {null};
            h.q0(yle.U6);
            String[] strArr = {str2};
            tie tieVar3 = tieVar;
            l08 l08Var = new l08(iArr, w61Var4, w61Var3, e5eVar, h, z, str, g2dVar2, strArr, z2, hx0Var, str6, resourceProvider);
            w61 w61Var5 = w61Var4;
            w61 w61Var6 = w61Var3;
            if (j2dVar2.user_id_hint != 0 && t9f.h(i).e() != j2dVar2.user_id_hint) {
                int size = arrayList3.size();
                int i10 = 0;
                while (i10 < size) {
                    arrayList = arrayList3;
                    Object obj = arrayList.get(i10);
                    i10++;
                    Integer num = (Integer) obj;
                    w61Var = w61Var5;
                    w61Var2 = w61Var6;
                    if (t9f.h(num.intValue()).e() == j2dVar2.user_id_hint) {
                        l08Var.a(num);
                        break;
                    }
                    w61Var6 = w61Var2;
                    w61Var5 = w61Var;
                    arrayList3 = arrayList;
                }
            }
            w61Var = w61Var5;
            w61Var2 = w61Var6;
            arrayList = arrayList3;
            frameLayout2.setOnClickListener(new yi(h, frameLayout3, arrayList, iArr, l08Var, (byte) 10));
            boolean[] zArr2 = new boolean[1];
            final w61 w61Var7 = w61Var2;
            final w61 w61Var8 = w61Var;
            w61Var7.setOnClickListener(new m83(w61Var8, e5eVar, zArr2, h, w61Var7, hx0Var, i));
            final boolean[] zArr3 = new boolean[1];
            final pg pgVar = new pg(j2dVar2, strArr, context, i, new m08(w61Var8, w61Var7, j2dVar2, rbcVarArr, e5eVar, strArr, tieVar3, zArr3, zArr, iArr, zArr2, h, str6, resourceProvider, z, str, hx0Var), T5, (byte) 8);
            final boolean z8 = z6;
            final boolean z9 = z3;
            w61Var8.setOnClickListener(new View.OnClickListener() {
                @Override
                public final void onClick(View view) {
                    String str7;
                    if (!w61.this.U && !w61Var7.U) {
                        j2d j2dVar3 = j2dVar2;
                        boolean z10 = j2dVar3.request_phone_number;
                        final pg pgVar2 = pgVar;
                        if (z10) {
                            k2d f2 = t9f.h(iArr[0]).f();
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, T5.getResourceProvider(), context);
                            String M0 = fj6.M0(2131753075, null);
                            ze zeVar = alertDialog$Builder.a;
                            zeVar.V = M0;
                            if (z8 && !z9) {
                                str7 = faf.r(j2dVar3.bot);
                            } else {
                                str7 = str6;
                            }
                            kh8 g = kh8.g();
                            zeVar.X = nm.X2(fj6.a0(null, null, 2131753072, str7, g.f("+" + f2.phone).replaceAll(" ", " ")));
                            String M02 = fj6.M0(2131753073, null);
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
                            alertDialog$Builder.j(fj6.M0(2131753074, null), new re() {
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
            h.setOnDismissListener(new dw0(zArr, rbcVarArr, dz0VarArr, new dz0[1]));
            dz0 dz0Var = a;
            if (dz0Var != null) {
                dz0Var.dismiss();
                a = null;
            }
            sb5 sb5Var = new sb5(j2dVar2, h, dz0VarArr, context, iArr, resourceProvider, zArr, rbcVarArr, pgVar);
            if (j2dVar2.match_codes_first && !j2dVar2.match_codes.isEmpty() && TextUtils.isEmpty(strArr[0])) {
                a = c(context, i, j2dVar2.match_codes, str6, new k08(context, strArr, e5eVar, i, sb5Var, str6, resourceProvider), false, new ya6(zArr2, hx0Var, e5eVar, i, (byte) 15), T5.getResourceProvider());
            } else {
                sb5Var.run();
            }
        }
    }

    public static dz0 c(Context context, int i, ArrayList arrayList, String str, ubf ubfVar, boolean z, Runnable runnable, ule uleVar) {
        int i2;
        int i3;
        pc1 pc1Var;
        int i4;
        dz0[] dz0VarArr = new dz0[1];
        dz0 h = y69.h(1, null, context, false);
        LinearLayout j = y69.j(context, 1);
        h.Q = j;
        TextView textView = new TextView(context);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setTextSize(1, 18.0f);
        ane.X(textView, yle.A6, uleVar);
        j.addView(textView, euh.t(-1, -2, 1, 0, 25, 0, 19));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setPadding(0, nm.M(19.0f), 0, nm.M(19.0f));
        j.addView(linearLayout, euh.t(-1, -2, 1, 0, 0, 0, 0));
        if (ConnectionsManager.getInstance(i).isTestBackend()) {
            i2 = 0;
            while (i2 < 4) {
                if (t9f.h(i2).o() && !ConnectionsManager.getInstance(i2).isTestBackend()) {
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
            int i6 = yle.A6;
            dz0 dz0Var = h;
            int i7 = i5;
            ShapeDrawable I = yle.I(M, yle.q1(0.05f, yle.u0(i6, uleVar)));
            wme K = ane.K(0.05f, i6);
            frameLayout.setBackground(I);
            ane.j(frameLayout, I, K, null, uleVar);
            kz3 f = oz3.f(str2);
            if (f == null) {
                pc1Var = new pc1(new mie(str2, 30.0f, nm.o()), uleVar, false, (byte) 3);
                z2 = false;
            } else {
                pc1Var = f;
            }
            cg0 cg0Var = new cg0(context);
            cg0VarArr[i7] = cg0Var;
            cg0Var.getImageReceiver().d = i2;
            cg0Var.k(null, null, null, null, pc1Var, null);
            ex7.i(cg0Var);
            frameLayout.addView(cg0Var, euh.e(40, 40, 17));
            if (i7 == 0) {
                i4 = 0;
            } else {
                i4 = 24;
            }
            linearLayout.addView(frameLayout, euh.t(70, 70, 16, i4, 0, 0, 0));
            u0i.a(frameLayout);
            frameLayout.setOnClickListener(new l35(dz0VarArr, ubfVar, str2, (byte) 10));
            i5 = i7 + 1;
            h = dz0Var;
        }
        dz0 dz0Var2 = h;
        ?? tLObject = new TLObject();
        tLObject.short_name = "RestrictedEmoji";
        zz6.e0(i2).n0(tLObject, null, false, false, new ca5(arrayList, cg0VarArr, (byte) 15));
        if (z2) {
            i3 = 2131753070;
        } else {
            i3 = 2131753071;
        }
        textView.setText(fj6.M0(i3, null));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        textView2.setTextSize(1, 12.0f);
        ane.X(textView2, yle.s6, uleVar);
        textView2.setText(nm.R2(fj6.a0(null, null, 2131753078, str), yle.xi, null, null, false));
        j.addView(textView2, euh.t(-1, -2, 1, 0, 23, 0, 11));
        w61 h2 = mob.h(24, uleVar, context, true);
        if (z) {
            h2.e();
            h2.setText(fj6.M0(2131752532, null));
        } else {
            int i8 = yle.j7;
            h2.setColor(yle.u0(i8, uleVar));
            if (h2.getBackground() != null) {
                Drawable background = h2.getBackground();
                wme M2 = ane.M(i8);
                h2.setBackground(background);
                ane.j(h2, background, M2, null, uleVar);
            }
            h2.setText(fj6.M0(2131751527, null));
        }
        j.addView(h2, euh.t(-1, 48, 7, 12, 12, 12, 12));
        h2.setOnClickListener(new l35(h2, dz0VarArr, runnable, (byte) 11));
        dz0Var2.show();
        dz0VarArr[0] = dz0Var2;
        return dz0Var2;
    }
}
