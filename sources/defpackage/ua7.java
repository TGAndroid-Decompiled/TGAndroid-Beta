package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.l;
public final class ua7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ua7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        long n;
        wue wueVar;
        boolean z;
        int i;
        float f;
        String str;
        int i2;
        int i3;
        jt4 jt4Var = (jt4) this.c;
        mt4 mt4Var = (mt4) this.d;
        TextView textView = mt4Var.n;
        aa6 aa6Var = (aa6) this.e;
        wue wueVar2 = (wue) this.f;
        gjd gjdVar = jt4Var.k1;
        bnc bncVar = gjdVar.assigned_to;
        if (bncVar == null) {
            n = 0;
        } else {
            n = nth.n(bncVar);
        }
        uu uuVar = new uu(jt4Var, n, (byte) 15);
        if (mt4Var.w == n) {
            wueVar = wueVar2;
        } else {
            mt4Var.w = n;
            boolean isLaidOut = mt4Var.isLaidOut();
            int i4 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = mt4Var.s;
            mt4Var.s = null;
            mt4Var.r = null;
            if (view != null) {
                if (isLaidOut) {
                    view.setClickable(false);
                    view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(t43.h).withEndAction(new hh4(mt4Var, view, (byte) 20)).start();
                } else {
                    mt4Var.removeView(view);
                }
            }
            if (n != 0) {
                TLObject f2 = gg7.w1(this.b).f2(n);
                if (f2 instanceof s8d) {
                    str = iif.k((s8d) f2, true);
                } else if (f2 instanceof iqb) {
                    str = ((iqb) f2).title;
                } else {
                    str = "";
                }
                int M = pm.M(16.0f);
                int M2 = pm.M(2.0f);
                int i5 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(mt4Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                mt4Var.r = gradientDrawable;
                String str2 = str;
                gradientDrawable.setCornerRadius(i5 / 2.0f);
                GradientDrawable gradientDrawable2 = mt4Var.r;
                int[] iArr = mt4Var.P;
                z = isLaidOut;
                wueVar = wueVar2;
                gradientDrawable2.setColor(en2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(mt4Var.r);
                linearLayout.setOnClickListener(new dg3(uuVar, (byte) 23));
                wf0 wf0Var = new wf0(mt4Var.getContext());
                wf0Var.setRoundRadius(M / 2);
                nd0 nd0Var = new nd0((wue) null);
                nd0Var.n(f2);
                wf0Var.g(f2, nd0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(wf0Var, layoutParams);
                TextView textView2 = new TextView(mt4Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(wx3.m(pm.X2(rf6.a0(null, null, 2131750427, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-pm.M(1.0f));
                linearLayout.addView(textView2, g2i.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = g2i.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i5;
                mt4Var.addView(linearLayout, d);
                mt4Var.s = linearLayout;
            } else {
                wueVar = wueVar2;
                z = isLaidOut;
                i = 2;
                f = 1.0f;
            }
            mt4Var.b();
            mt4Var.requestLayout();
            if (z) {
                LinearLayout linearLayout2 = mt4Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    mt4Var.s.setScaleX(0.8f);
                    mt4Var.s.setScaleY(0.8f);
                    float f3 = f;
                    mt4Var.s.animate().alpha(f3).scaleX(f3).scaleY(f3).setDuration(320L).setInterpolator(t43.h).start();
                }
                float f4 = (mt4Var.y + i4) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = mt4Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f4 != 0.0f) {
                    mt4Var.y = f4;
                    mt4Var.h.setTranslationY(mt4Var.x + f4);
                    textView.setTranslationY(f4);
                    mt4Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f4;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    mt4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new kt4(mt4Var, (byte) 1));
                    mt4Var.H.setDuration(320L);
                    mt4Var.H.setInterpolator(t43.h);
                    mt4Var.H.start();
                }
            }
        }
        if (gjdVar.is_assigned_to_my_wallet) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        aa6Var.setVisibility(i2);
        if (gjdVar.assigned_to == null) {
            i3 = 2131750409;
        } else {
            i3 = 2131750433;
        }
        aa6Var.setText(pm.I2(pm.S2(rf6.M0(i3, null), -1, 0, new lj4(jt4Var, (byte) 13), wueVar), true));
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua7.b():void");
    }

    private final void c() {
        j41 b0;
        ArrayList<s8d> arrayList;
        ArrayList<iqb> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        b36 b36Var = (b36) this.f;
        String str2 = LaunchActivity.I1;
        e eVar = (e) c50.g(1, ((LaunchActivity) this.c).h0);
        try {
            if (tLObject instanceof phd) {
                phd phdVar = (phd) tLObject;
                boolean z = phdVar instanceof qhd;
                if (z) {
                    qhd qhdVar = (qhd) phdVar;
                    arrayList2 = qhdVar.chats;
                    arrayList = qhdVar.users;
                } else if (phdVar instanceof rhd) {
                    rhd rhdVar = (rhd) phdVar;
                    arrayList2 = rhdVar.chats;
                    arrayList = rhdVar.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                gg7.w1(i).h4(arrayList2, false);
                gg7.w1(i).o4(arrayList, false);
                if (z && ((qhd) phdVar).peers.isEmpty()) {
                    b0 = j41.b0(eVar);
                } else {
                    ?? sz0Var = new sz0(eVar, false);
                    sz0Var.S1 = -1;
                    sz0Var.W1 = "";
                    sz0Var.X1 = new ArrayList();
                    sz0Var.Z1 = "";
                    sz0Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    sz0Var.c2 = arrayList3;
                    sz0Var.t2 = -1;
                    sz0Var.w2 = -5;
                    sz0Var.R1 = str;
                    sz0Var.T1 = phdVar;
                    arrayList3.clear();
                    if (z) {
                        qhd qhdVar2 = (qhd) phdVar;
                        TLRPC.TL_textWithEntities tL_textWithEntities = qhdVar2.title;
                        sz0Var.W1 = tL_textWithEntities.text;
                        sz0Var.X1 = tL_textWithEntities.entities;
                        sz0Var.Y1 = qhdVar2.title_noanimate;
                        sz0Var.a2 = qhdVar2.peers;
                    } else if (phdVar instanceof rhd) {
                        rhd rhdVar2 = (rhd) phdVar;
                        sz0Var.a2 = rhdVar2.missing_peers;
                        sz0Var.d2 = rhdVar2.already_peers;
                        sz0Var.S1 = rhdVar2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                mf7 mf7Var = (mf7) arrayList4.get(i2);
                                if (mf7Var.a == sz0Var.S1) {
                                    sz0Var.W1 = mf7Var.b;
                                    sz0Var.X1 = mf7Var.c;
                                    sz0Var.Y1 = mf7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    sz0Var.W0();
                    eVar.showDialog(sz0Var);
                    b36Var.run();
                    return;
                }
            } else {
                b0 = j41.b0(eVar);
            }
            b36Var.run();
            return;
        } catch (Exception e) {
            qe4.g(e, true);
            return;
        }
        loa.v(null, 2131747745, b0, null);
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        b36 b36Var = (b36) this.d;
        jxb jxbVar = (jxb) this.e;
        g8d g8dVar = (g8d) this.f;
        String str = LaunchActivity.I1;
        ArrayList arrayList = launchActivity.h0;
        if (!launchActivity.isFinishing()) {
            try {
                b36Var.run();
            } catch (Exception e) {
                qe4.g(e, true);
            }
            if (jxbVar == null) {
                if (launchActivity.s0 != null && g8dVar != null && !g8dVar.chats.isEmpty()) {
                    iqb iqbVar = g8dVar.chats.get(0);
                    iqbVar.left = false;
                    iqbVar.kicked = false;
                    int i = this.b;
                    gg7.w1(i).o4(g8dVar.users, false);
                    gg7.w1(i).h4(g8dVar.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", iqbVar.id);
                    if (arrayList.isEmpty() || gg7.w1(i).C(bundle, (e) c50.g(1, arrayList), null, null)) {
                        wu1 wu1Var = new wu1(bundle);
                        ws7.f(i).k(ws7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.O()).U(wu1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = rf6.M0(2131689472, null);
            bf bfVar = alertDialog$Builder.a;
            bfVar.V = M0;
            if (jxbVar.text.startsWith("FLOOD_WAIT")) {
                bfVar.X = rf6.M0(2131750605, null);
            } else if (jxbVar.text.equals("USERS_TOO_MUCH")) {
                bfVar.X = rf6.M0(2131748718, null);
            } else {
                bfVar.X = rf6.M0(2131748717, null);
            }
            alertDialog$Builder.j(rf6.M0(2131747363, null), null);
            launchActivity.G0(alertDialog$Builder);
        }
    }

    private final void e() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        bf bfVar = (bf) this.f;
        String str = LaunchActivity.I1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.s0 != null) {
                jnd jndVar = (jnd) tLObject;
                Bundle m = os2.m("onlySelect", true);
                m.putString("importTitle", jndVar.title);
                m.putBoolean("allowSwitchAccount", true);
                if (jndVar.pm) {
                    m.putInt("dialogsType", 12);
                } else if (jndVar.group) {
                    m.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = ((Set) gg7.w1(i).r4.X3.g).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (uri2.contains((String) it.next())) {
                                m.putInt("dialogsType", 12);
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        Iterator it2 = ((Set) gg7.w1(i).r4.W3.g).iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            } else if (uri2.contains((String) it2.next())) {
                                m.putInt("dialogsType", 11);
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            m.putInt("dialogsType", 13);
                        }
                    }
                }
                if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    SecretMediaViewer.d().c(false, false);
                } else if (PhotoViewer.B0() && PhotoViewer.q0().W0()) {
                    PhotoViewer.q0().A(false, true);
                } else if (l.F() && l.u().Z) {
                    l.u().l(false, true);
                }
                neb.w();
                rd5 rd5Var = rd5.r5;
                if (rd5Var != null) {
                    rd5Var.dismiss();
                }
                ev9 ev9Var = ev9.T0;
                if (ev9Var != null) {
                    ev9Var.dismiss();
                }
                if (pm.S1()) {
                    launchActivity.s0.W(true, true);
                    launchActivity.u0.W(true, true);
                }
                jl3 jl3Var = new jl3(m);
                jl3Var.H2 = launchActivity;
                if (!pm.S1() ? !(launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof hn6)) : !(launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof hn6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.O()).U(jl3Var, z2, false);
            } else {
                ArrayList arrayList = launchActivity.a0;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    launchActivity.a0 = arrayList;
                }
                arrayList.add(0, launchActivity.b0);
                launchActivity.b0 = null;
                launchActivity.k0(true);
            }
            try {
                bfVar.dismiss();
            } catch (Exception e) {
                qe4.g(e, true);
            }
        }
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua7.f():void");
    }

    private final void g() {
        ((View) this.d).removeOnAttachStateChangeListener((ps7) this.e);
        ((ws7) this.c).n((os7) this.f, this.b);
    }

    private final void h() {
        lz9 lz9Var = (lz9) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == lz9Var.I) {
            lz9Var.d = arrayList;
            lz9Var.e = arrayList2;
            lz9Var.L = arrayList3;
            lz9Var.f.f(arrayList, null);
            lz9Var.H = false;
            lz9Var.f();
            lz9Var.F();
        }
    }

    private final void i() {
        boolean[] zArr = (boolean[]) this.d;
        yjf yjfVar = (yjf) this.e;
        dzd dzdVar = (dzd) this.f;
        if (!loa.d(flb.boolTrue, (TLObject) this.c)) {
            if (!zArr[0]) {
                zArr[0] = true;
                yjfVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        s8d f = zhf.h(i).f();
        if (f != null) {
            f.emoji_status = dzdVar.emoji_status;
            ws7.f(i).k(ws7.v5, f);
            gg7.w1(i).C5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            yjfVar.a(null);
        }
    }

    private final void j() {
        int i;
        l6c l6cVar;
        String str;
        String str2;
        hoa hoaVar = (hoa) this.c;
        int i2 = this.b;
        p pVar = (p) this.f;
        String s = of4.s((String) this.d, "|", (String) this.e);
        if (!s.equals(hoaVar.X)) {
            hoaVar.X = s;
            Context context = a.b;
            String a = hoaVar.a();
            if (i2 > 0) {
                i = i2;
            } else {
                i = hoaVar.d;
            }
            t41 m = v4.m(i, context, a);
            j6c j6cVar = null;
            if (!m.b && (l6cVar = (l6c) m.c) != null) {
                if (hoaVar.a) {
                    str2 = "recovery";
                } else {
                    str2 = "bind";
                }
                l6cVar.trigger = str2;
                l6cVar.seq = hoaVar.w();
                l6cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                l6cVar.fresh = true;
            } else {
                l6cVar = null;
            }
            hoaVar.Z = l6cVar;
            x38 q = w4.q(a.b);
            ?? tLObject = new TLObject();
            boolean z = false;
            int i3 = 0;
            if (i2 <= 0 || (((int[]) q.c).length != 0 && !q.b(i2))) {
                int[] iArr = (int[]) q.c;
                i2 = iArr.length == 1 ? iArr[0] : -1;
            }
            if (i2 > 0) {
                tLObject.subscription_id = i2;
                tLObject.flags |= 1;
                while (true) {
                    int[] iArr2 = (int[]) q.c;
                    if (i3 < iArr2.length) {
                        if (iArr2[i3] == i2) {
                            str = ((String[]) q.d)[i3];
                            break;
                        }
                        i3++;
                    } else {
                        str = null;
                        break;
                    }
                }
                tLObject.carrier = str;
                if (str == null) {
                    str = (String) q.e;
                    tLObject.carrier = str;
                }
            } else {
                if (((int[]) q.c).length > 1) {
                    z = true;
                }
                tLObject.ambiguous = z;
                str = (String) q.e;
                tLObject.carrier = str;
            }
            if ((tLObject.flags & 1) != 0 || tLObject.ambiguous || !TextUtils.isEmpty(str)) {
                j6cVar = tLObject;
            }
            hoaVar.Y = j6cVar;
        }
        pm.h3(new lea(pVar, hoaVar.Y, hoaVar.Z, (byte) 8));
    }

    private final void k() {
        int i;
        int i2;
        qqa qqaVar = (qqa) this.c;
        dpd dpdVar = (dpd) this.d;
        z77 z77Var = (z77) this.e;
        hc2 hc2Var = (hc2) this.f;
        int[] iArr = qqaVar.e;
        RLottieNative[] rLottieNativeArr = qqaVar.h1;
        if (qqaVar.Y0) {
            pm.h3(new oqa(qqaVar, (byte) 0));
            return;
        }
        boolean z = false;
        int i3 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            i = this.b;
            if (i3 >= length) {
                break;
            }
            if (rLottieNativeArr[i3] == null) {
                if (i3 == 0) {
                    i2 = 1;
                } else if (i3 == 1) {
                    i2 = 8;
                } else {
                    i2 = 2;
                    if (i3 == 2) {
                        i2 = 14;
                    } else if (i3 == 3) {
                        i2 = 20;
                    }
                }
                if (i2 < dpdVar.documents.size()) {
                    TLRPC.Document document = dpdVar.documents.get(i2);
                    le4.I(zhf.w0);
                    String z2 = pm.z2(le4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        pm.h3(new pqa(document, i, z77Var, hc2Var, dpdVar, (byte) 0));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(z2, iArr, null, null);
                        qqaVar.i1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            pm.h3(new oqa(qqaVar, (byte) 1));
        } else {
            pm.h3(new lw8(qqaVar, i, hc2Var, (byte) 14));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ua7.run():void");
    }

    public ua7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public ua7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public ua7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public ua7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
