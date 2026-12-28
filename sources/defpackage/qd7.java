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
public final class qd7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qd7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        long n;
        kd6 kd6Var;
        wie wieVar;
        int i;
        float f;
        String str;
        int i2;
        int i3;
        wv4 wv4Var = (wv4) this.c;
        aw4 aw4Var = (aw4) this.d;
        TextView textView = aw4Var.n;
        kd6 kd6Var2 = (kd6) this.e;
        wie wieVar2 = (wie) this.f;
        j8d j8dVar = wv4Var.k1;
        cic cicVar = j8dVar.assigned_to;
        if (cicVar == null) {
            n = 0;
        } else {
            n = fj3.n(cicVar);
        }
        tu tuVar = new tu(wv4Var, n, (byte) 15);
        if (aw4Var.w == n) {
            kd6Var = kd6Var2;
            wieVar = wieVar2;
        } else {
            aw4Var.w = n;
            boolean isLaidOut = aw4Var.isLaidOut();
            int i4 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = aw4Var.s;
            aw4Var.s = null;
            aw4Var.r = null;
            if (view != null) {
                if (isLaidOut) {
                    view.setClickable(false);
                    kd6Var = kd6Var2;
                    wieVar = wieVar2;
                    view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(h63.h).withEndAction(new mj4(aw4Var, view, (byte) 20)).start();
                } else {
                    kd6Var = kd6Var2;
                    wieVar = wieVar2;
                    aw4Var.removeView(view);
                }
            } else {
                kd6Var = kd6Var2;
                wieVar = wieVar2;
            }
            if (n != 0) {
                TLObject f2 = gj7.w1(this.b).f2(n);
                if (f2 instanceof qzc) {
                    str = n6f.k((qzc) f2, true);
                } else if (f2 instanceof tub) {
                    str = ((tub) f2).title;
                } else {
                    str = "";
                }
                int M = nm.M(16.0f);
                int M2 = nm.M(2.0f);
                int i5 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(aw4Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                aw4Var.r = gradientDrawable;
                gradientDrawable.setCornerRadius(i5 / 2.0f);
                GradientDrawable gradientDrawable2 = aw4Var.r;
                int[] iArr = aw4Var.P;
                String str2 = str;
                gradientDrawable2.setColor(ro2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(aw4Var.r);
                linearLayout.setOnClickListener(new th3(tuVar, (byte) 23));
                cg0 cg0Var = new cg0(aw4Var.getContext());
                cg0Var.setRoundRadius(M / 2);
                sd0 sd0Var = new sd0((wie) null);
                sd0Var.n(f2);
                cg0Var.g(f2, sd0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(cg0Var, layoutParams);
                TextView textView2 = new TextView(aw4Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(nz3.m(nm.X2(ki6.a0(null, null, 2131750427, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-nm.M(1.0f));
                linearLayout.addView(textView2, nqh.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = nqh.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i5;
                aw4Var.addView(linearLayout, d);
                aw4Var.s = linearLayout;
            } else {
                i = 2;
                f = 1.0f;
            }
            aw4Var.b();
            aw4Var.requestLayout();
            if (isLaidOut) {
                LinearLayout linearLayout2 = aw4Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    aw4Var.s.setScaleX(0.8f);
                    aw4Var.s.setScaleY(0.8f);
                    float f3 = f;
                    aw4Var.s.animate().alpha(f3).scaleX(f3).scaleY(f3).setDuration(320L).setInterpolator(h63.h).start();
                }
                float f4 = (aw4Var.y + i4) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = aw4Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f4 != 0.0f) {
                    aw4Var.y = f4;
                    aw4Var.h.setTranslationY(aw4Var.x + f4);
                    textView.setTranslationY(f4);
                    aw4Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f4;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    aw4Var.H = ofFloat;
                    ofFloat.addUpdateListener(new xv4(aw4Var, (byte) 1));
                    aw4Var.H.setDuration(320L);
                    aw4Var.H.setInterpolator(h63.h);
                    aw4Var.H.start();
                }
            }
        }
        if (j8dVar.is_assigned_to_my_wallet) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        kd6 kd6Var3 = kd6Var;
        kd6Var3.setVisibility(i2);
        if (j8dVar.assigned_to == null) {
            i3 = 2131750409;
        } else {
            i3 = 2131750433;
        }
        kd6Var3.setText(nm.I2(nm.S2(ki6.M0(i3, null), -1, 0, new zk4(wv4Var, (byte) 16), wieVar), true));
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd7.b():void");
    }

    private final void c() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ze zeVar = (ze) this.f;
        String str = LaunchActivity.I1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.s0 != null) {
                icd icdVar = (icd) tLObject;
                Bundle m = du2.m("onlySelect", true);
                m.putString("importTitle", icdVar.title);
                m.putBoolean("allowSwitchAccount", true);
                if (icdVar.pm) {
                    m.putInt("dialogsType", 12);
                } else if (icdVar.group) {
                    m.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = ((Set) gj7.w1(i).r4.V3.g).iterator();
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
                        Iterator it2 = ((Set) gj7.w1(i).r4.U3.g).iterator();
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
                } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                    PhotoViewer.s0().A(false, true);
                } else if (l.F() && l.u().Z) {
                    l.u().l(false, true);
                }
                xjb.w();
                mg5 mg5Var = mg5.r5;
                if (mg5Var != null) {
                    mg5Var.dismiss();
                }
                kz9 kz9Var = kz9.T0;
                if (kz9Var != null) {
                    kz9Var.dismiss();
                }
                if (nm.S1()) {
                    launchActivity.s0.W(true, true);
                    launchActivity.u0.W(true, true);
                }
                zm3 zm3Var = new zm3(m);
                zm3Var.H2 = launchActivity;
                if (!nm.S1() ? !(launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof dq6)) : !(launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof dq6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.O()).U(zm3Var, z2, false);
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
                zeVar.dismiss();
            } catch (Exception e) {
                tg4.g(e, true);
            }
        }
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        j66 j66Var = (j66) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        ezc ezcVar = (ezc) this.f;
        String str = LaunchActivity.I1;
        ArrayList arrayList = launchActivity.h0;
        if (!launchActivity.isFinishing()) {
            try {
                j66Var.run();
            } catch (Exception e) {
                tg4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.s0 != null && ezcVar != null && !ezcVar.chats.isEmpty()) {
                    tub tubVar = ezcVar.chats.get(0);
                    tubVar.left = false;
                    tubVar.kicked = false;
                    int i = this.b;
                    gj7.w1(i).q4(ezcVar.users, false);
                    gj7.w1(i).j4(ezcVar.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", tubVar.id);
                    if (arrayList.isEmpty() || gj7.w1(i).C(bundle, (e) h50.g(1, arrayList), null, null)) {
                        yv1 yv1Var = new yv1(bundle);
                        yv7.f(i).k(yv7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.O()).U(yv1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = ki6.M0(2131689472, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                zeVar.X = ki6.M0(2131750605, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                zeVar.X = ki6.M0(2131748718, null);
            } else {
                zeVar.X = ki6.M0(2131748717, null);
            }
            alertDialog$Builder.j(ki6.M0(2131747396, null), null);
            launchActivity.G0(alertDialog$Builder);
        }
    }

    private final void e() {
        u41 b0;
        ArrayList<qzc> arrayList;
        ArrayList<tub> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        j66 j66Var = (j66) this.f;
        String str2 = LaunchActivity.I1;
        e eVar = (e) h50.g(1, ((LaunchActivity) this.c).h0);
        try {
            if (tLObject instanceof t6d) {
                t6d t6dVar = (t6d) tLObject;
                boolean z = t6dVar instanceof u6d;
                if (z) {
                    u6d u6dVar = (u6d) t6dVar;
                    arrayList2 = u6dVar.chats;
                    arrayList = u6dVar.users;
                } else if (t6dVar instanceof v6d) {
                    v6d v6dVar = (v6d) t6dVar;
                    arrayList2 = v6dVar.chats;
                    arrayList = v6dVar.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                gj7.w1(i).j4(arrayList2, false);
                gj7.w1(i).q4(arrayList, false);
                if (z && ((u6d) t6dVar).peers.isEmpty()) {
                    b0 = u41.b0(eVar);
                } else {
                    ?? d01Var = new d01(eVar, false);
                    d01Var.S1 = -1;
                    d01Var.W1 = "";
                    d01Var.X1 = new ArrayList();
                    d01Var.Z1 = "";
                    d01Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    d01Var.c2 = arrayList3;
                    d01Var.t2 = -1;
                    d01Var.w2 = -5;
                    d01Var.R1 = str;
                    d01Var.T1 = t6dVar;
                    arrayList3.clear();
                    if (z) {
                        u6d u6dVar2 = (u6d) t6dVar;
                        TLRPC.TL_textWithEntities tL_textWithEntities = u6dVar2.title;
                        d01Var.W1 = tL_textWithEntities.text;
                        d01Var.X1 = tL_textWithEntities.entities;
                        d01Var.Y1 = u6dVar2.title_noanimate;
                        d01Var.a2 = u6dVar2.peers;
                    } else if (t6dVar instanceof v6d) {
                        v6d v6dVar2 = (v6d) t6dVar;
                        d01Var.a2 = v6dVar2.missing_peers;
                        d01Var.d2 = v6dVar2.already_peers;
                        d01Var.S1 = v6dVar2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                ni7 ni7Var = (ni7) arrayList4.get(i2);
                                if (ni7Var.a == d01Var.S1) {
                                    d01Var.W1 = ni7Var.b;
                                    d01Var.X1 = ni7Var.c;
                                    d01Var.Y1 = ni7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    d01Var.W0();
                    eVar.showDialog(d01Var);
                    j66Var.run();
                    return;
                }
            } else {
                b0 = u41.b0(eVar);
            }
            j66Var.run();
            return;
        } catch (Exception e) {
            tg4.g(e, true);
            return;
        }
        emb.w(null, 2131747778, b0, null);
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd7.f():void");
    }

    private final void g() {
        ((View) this.d).removeOnAttachStateChangeListener((rv7) this.e);
        ((yv7) this.c).n((qv7) this.f, this.b);
    }

    private final void h() {
        o3a o3aVar = (o3a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == o3aVar.I) {
            o3aVar.d = arrayList;
            o3aVar.e = arrayList2;
            o3aVar.L = arrayList3;
            o3aVar.f.f(arrayList, null);
            o3aVar.H = false;
            o3aVar.f();
            o3aVar.F();
        }
    }

    private final void i() {
        boolean[] zArr = (boolean[]) this.d;
        d8f d8fVar = (d8f) this.e;
        gnd gndVar = (gnd) this.f;
        if (!emb.d(hqb.boolTrue, (TLObject) this.c)) {
            if (!zArr[0]) {
                zArr[0] = true;
                d8fVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        qzc f = b6f.h(i).f();
        if (f != null) {
            f.emoji_status = gndVar.emoji_status;
            yv7.f(i).k(yv7.v5, f);
            gj7.w1(i).E5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            d8fVar.a(null);
        }
    }

    private final void j() {
        int i;
        s7c s7cVar;
        String str;
        String str2;
        eta etaVar = (eta) this.c;
        int i2 = this.b;
        p pVar = (p) this.f;
        String r = rh4.r((String) this.d, "|", (String) this.e);
        if (!r.equals(etaVar.X)) {
            etaVar.X = r;
            Context context = a.b;
            String a = etaVar.a();
            if (i2 > 0) {
                i = i2;
            } else {
                i = etaVar.d;
            }
            e51 m = t4.m(i, context, a);
            q7c q7cVar = null;
            if (!m.b && (s7cVar = (s7c) m.c) != null) {
                if (etaVar.a) {
                    str2 = "recovery";
                } else {
                    str2 = "bind";
                }
                s7cVar.trigger = str2;
                s7cVar.seq = etaVar.w();
                s7cVar.check_date = (int) (System.currentTimeMillis() / 1000);
                s7cVar.fresh = true;
            } else {
                s7cVar = null;
            }
            etaVar.Z = s7cVar;
            p68 q = u4.q(a.b);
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
                q7cVar = tLObject;
            }
            etaVar.Y = q7cVar;
        }
        nm.h3(new xna(pVar, etaVar.Y, etaVar.Z, (byte) 6));
    }

    private final void k() {
        int i;
        int i2;
        nva nvaVar = (nva) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        xa7 xa7Var = (xa7) this.e;
        od2 od2Var = (od2) this.f;
        int[] iArr = nvaVar.e;
        RLottieNative[] rLottieNativeArr = nvaVar.h1;
        if (nvaVar.Y0) {
            nm.h3(new lva(nvaVar, (byte) 2));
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
                } else if (i3 == 2) {
                    i2 = 14;
                } else if (i3 == 3) {
                    i2 = 20;
                } else {
                    i2 = 2;
                }
                if (i2 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
                    og4.I(b6f.w0);
                    String z2 = nm.z2(og4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        nm.h3(new mva(document, i, xa7Var, od2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(z2, iArr, null, null);
                        nvaVar.i1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            nm.h3(new lva(nvaVar, (byte) 3));
        } else {
            nm.h3(new wz8(nvaVar, i, od2Var, (byte) 16));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qd7.run():void");
    }

    public qd7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public qd7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public qd7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public qd7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
