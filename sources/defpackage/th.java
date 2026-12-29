package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;
public final class th implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public th(c90 c90Var, Context context, int i, ule uleVar, b90 b90Var) {
        this.a = (byte) 3;
        this.c = c90Var;
        this.d = context;
        this.e = uleVar;
        this.b = b90Var;
    }

    @Override
    public final void onClick(View view) {
        FrameLayout frameLayout;
        float f;
        boolean z;
        voc vocVar;
        int i;
        View view2;
        float f2;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                f59 f59Var = (f59) this.e;
                f59Var.a.v0(((dk) this.c).getValue() + 1, (((ek) this.d).getValue() + 1) * 60, f59Var.b);
                ((dz0) ((j75) this.b).b).z0.run();
                return;
            case 1:
                ((ok) this.e).C(((int[]) this.c)[((ak) this.d).getValue()], 0, true);
                ((dz0) ((j75) this.b).b).z0.run();
                return;
            case 2:
                ((ok) this.e).C(((int[]) this.c)[((fk) this.d).getValue()] * 60, 0, true);
                ((dz0) ((j75) this.b).b).z0.run();
                return;
            case 3:
                ((c90) this.c).t();
                qk.k((Context) this.d, (ule) this.e, new l0((b90) this.b, (byte) 28));
                return;
            case 4:
                ((yv1) this.d).ja((dc7) this.e, false, false);
                f21.t(((jq0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, mk7.w1(t9f.w0).r4.S2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                w61 w61Var = (w61) this.b;
                strArr[0] = ((ev0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    dv0 dv0Var = (dv0) obj;
                    dv0Var.b.a(TextUtils.equals(dv0Var.a, strArr[0]), true);
                }
                if (strArr[0] == null) {
                    z2 = false;
                }
                w61Var.setEnabled(z2);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                yv0 yv0Var = (yv0) this.d;
                String[] strArr2 = (String[]) this.e;
                dz0 dz0Var = (dz0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    yv0Var.a(strArr2[0]);
                }
                dz0Var.dismiss();
                return;
            case 7:
                h16 I = h16.I(((dz0) this.c).c, (ule) this.d, (ImageView) this.e);
                I.b(2131231855, fj6.M0(2131749119, null), (bv) this.b, false);
                I.q0 = true;
                I.d0(0.0f, -nm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                bd7 bd7Var = (bd7) this.e;
                be7 be7Var = (be7) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((dc7) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                bd7Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    be7Var.d((dc7) arrayList2.get(0));
                }
                be7Var.n(!chatActivityEnterView.F8);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                xb7 xb7Var = (xb7) this.d;
                dc7 dc7Var = (dc7) this.e;
                be7 be7Var2 = (be7) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (xb7Var != null) {
                    ArrayList arrayList3 = xb7Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((dc7) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    xb7Var.a();
                } else {
                    dc7Var.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.x0();
                be7Var2.f(true);
                chatActivityEnterView2.F8 = false;
                return;
            case 10:
                w22 w22Var = (w22) this.c;
                Context context = (Context) this.d;
                a8 a8Var = (a8) this.e;
                ule uleVar = (ule) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    l9b.s1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new kg2(w22Var, a8Var, (byte) 10), uleVar);
                    return;
                }
                return;
            case 11:
                final jc6 jc6Var = (jc6) this.c;
                dz0 dz0Var2 = (dz0) this.d;
                e eVar = (e) this.e;
                Context context2 = (Context) this.b;
                float[] fArr = jc6Var.M;
                FrameLayout frameLayout2 = jc6Var.n;
                ImageView imageView = jc6Var.d;
                if (jc6Var.s == null) {
                    if (dz0Var2 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        h16 K = h16.K(eVar, imageView);
                        if (!jc6Var.y && jc6Var.K) {
                            z = true;
                        } else {
                            z = false;
                        }
                        K.l(2131232131, fj6.M0(2131751258, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                jc6 jc6Var2 = jc6Var;
                                switch (b) {
                                    case 0:
                                        jc6Var2.r.c();
                                        return;
                                    case 1:
                                        jc6Var2.g();
                                        return;
                                    default:
                                        jc6Var2.d();
                                        return;
                                }
                            }
                        }, z);
                        K.b(2131232335, fj6.M0(2131750352, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                jc6 jc6Var2 = jc6Var;
                                switch (b) {
                                    case 0:
                                        jc6Var2.r.c();
                                        return;
                                    case 1:
                                        jc6Var2.g();
                                        return;
                                    default:
                                        jc6Var2.d();
                                        return;
                                }
                            }
                        }, false);
                        K.m(2131232123, new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                jc6 jc6Var2 = jc6Var;
                                switch (b) {
                                    case 0:
                                        jc6Var2.r.c();
                                        return;
                                    case 1:
                                        jc6Var2.g();
                                        return;
                                    default:
                                        jc6Var2.d();
                                        return;
                                }
                            }
                        }, fj6.M0(2131745551, null), !jc6Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView, K, true, -nm.M(8.0f), nm.M(8.0f));
                        return;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!jc6Var.y && jc6Var.K) {
                        a8 a8Var2 = new a8(context2, true, false);
                        a8Var2.k(fj6.M0(2131751258, null), 2131232131, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, euh.o(-1, 48));
                        a8Var2.setOnClickListener(new bc6(jc6Var, (byte) 0));
                    }
                    a8 a8Var3 = new a8(context2, true, false);
                    a8Var3.k(fj6.M0(2131750352, null), 2131232335, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, euh.o(-1, 48));
                    a8Var3.setOnClickListener(new bc6(jc6Var, (byte) 1));
                    if (!jc6Var.J) {
                        a8 a8Var4 = new a8(context2, false, true);
                        a8Var4.k(fj6.M0(2131745551, null), 2131232123, null);
                        int i5 = yle.j7;
                        a8Var4.d(yle.v0(null, i5, false), yle.v0(null, i5, false));
                        a8Var4.setOnClickListener(new bc6(jc6Var, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, euh.o(-1, 48));
                    }
                    if (dz0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = dz0Var2.c;
                    }
                    FrameLayout frameLayout3 = frameLayout;
                    if (frameLayout3 != null) {
                        jc6.a(frameLayout2, frameLayout3, fArr);
                        float f5 = fArr[1];
                        u91 u91Var = new u91(jc6Var, context2, frameLayout3, (byte) 11);
                        hb hbVar = new hb(u91Var, (byte) 5);
                        frameLayout3.getViewTreeObserver().addOnPreDrawListener(hbVar);
                        frameLayout3.addView(u91Var, euh.c(-1.0f, -1));
                        u91Var.setAlpha(0.0f);
                        u91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout3.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout3.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        jc6Var.s = m8Var;
                        m8Var.setOnDismissListener(new vi4(jc6Var, u91Var, frameLayout3, hbVar, (byte) 1));
                        jc6Var.s.setOutsideTouchable(true);
                        jc6Var.s.setFocusable(true);
                        jc6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        jc6Var.s.setAnimationStyle(2131755192);
                        jc6Var.s.setInputMethodMode(2);
                        jc6Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new cc6(jc6Var, (byte) 0));
                        if (nm.S1()) {
                            f5 += frameLayout3.getPaddingTop();
                            f = 0.0f - frameLayout3.getPaddingLeft();
                        } else {
                            f = 0.0f;
                        }
                        jc6Var.s.showAtLocation(frameLayout3, 0, (int) (frameLayout3.getX() + ((frameLayout3.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - nm.M(16.0f)) + f), (int) (frameLayout3.getY() + f5 + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                uo6 uo6Var = (uo6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                h16 K2 = h16.K(uo6Var.w, uo6Var.a);
                K2.b(2131232197, fj6.M0(2131745002, null), new me5((Object) uo6Var, str, (Serializable) str2, (Object) str3, (byte) 19), false);
                K2.Y(5);
                K2.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                jga jgaVar = (jga) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    jgaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                lmb lmbVar = (lmb) this.e;
                bxb bxbVar = (bxb) this.b;
                tg8 tg8Var = ((og8) this.c).x;
                og8 og8Var = tg8Var.X0;
                if (og8Var != null) {
                    og8Var.a();
                }
                storyItem.dialogId = tg8Var.f1;
                storyItem.messageId = storyItem.id;
                dc7 dc7Var2 = new dc7(tg8Var.g2, storyItem);
                dc7Var2.s0(false);
                lmbVar.L(new je7(bxbVar.id, dc7Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.c).g3((TLRPC.EmojiStatus) this.d, (k2d) this.e, (rt1) this.b);
                return;
            case 16:
                k49 k49Var = (k49) this.c;
                y6b y6bVar = (y6b) this.d;
                voc vocVar2 = (voc) this.e;
                mbf mbfVar = (mbf) this.b;
                ArrayList i6 = y6bVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 < i6.size()) {
                        if (((voc) i6.get(i7)).gift.id == k49Var.k1) {
                            vocVar = (voc) i6.get(i7);
                            i = i7;
                        } else {
                            i7++;
                        }
                    } else {
                        vocVar = null;
                        i = -1;
                    }
                }
                if (vocVar != null) {
                    vocVar.pinned_to_top = false;
                    i6.set(i, vocVar2);
                    vocVar2.pinned_to_top = true;
                    ArrayList arrayList4 = y6bVar.l;
                    arrayList4.removeAll(i6);
                    if (y6bVar.e && !y6bVar.c) {
                        Collections.sort(arrayList4, new k3a((byte) 16));
                    }
                    arrayList4.addAll(0, i6);
                    ex7.f(y6bVar.a).k(237, Long.valueOf(y6bVar.b), y6bVar);
                    y6bVar.q();
                    k49Var.dismiss();
                    ((v41) mbfVar.run()).I(2131624071, fj6.a0(null, null, 2131749908, v4b.s1(vocVar2.gift)), fj6.a0(null, null, 2131749909, v4b.s1(vocVar.gift))).j();
                    return;
                }
                return;
            case 17:
                h16 J = h16.J(((nk5) this.c).c, (ule) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(nm.M(12.0f), nm.M(-32.0f));
                ((x0) this.d).a(J);
                return;
            case 18:
                e2f e2fVar = (e2f) this.c;
                String str5 = (String) this.e;
                String str6 = (String) this.b;
                h2f h2fVar = e2fVar.r;
                g2f g2fVar = h2fVar.G1;
                Runnable runnable = ((Runnable[]) this.d)[0];
                if (runnable != null) {
                    runnable.run();
                }
                if (!TextUtils.equals(str5, str6)) {
                    View view3 = g2fVar.d;
                    if (view3 == h2fVar.x1 || view3 == h2fVar.r1) {
                        h2fVar.u1 = h2fVar.t1;
                    }
                    a2f a2fVar = e2fVar.f;
                    h2fVar.t1 = str6;
                    a2fVar.setText(h2f.B0(h2f.H0(str6, null, null)));
                    if (h2fVar.p1 != null) {
                        view2 = h2fVar.q1;
                    } else {
                        view2 = h2fVar.w1;
                    }
                    g2fVar.D(view2);
                    h2f.P0(h2fVar.t1);
                    h2fVar.U0();
                    return;
                }
                return;
            case 19:
                ((VideoAds) this.c).lambda$show$7((h16) this.d, (trc) this.e, (Context) this.b, view);
                return;
            case 20:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (ule) this.d, (Activity) this.c);
                alertDialog$Builder.a.V = fj6.M0(2131742546, null);
                alertDialog$Builder.a.X = fj6.M0(2131742547, null);
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new wkf((lkf) this.e, (dz0) this.b, (byte) 3));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 21:
                w61 w61Var2 = (w61) this.c;
                w61Var2.setLoading(true);
                ((ubf) this.d).a(new lqf(w61Var2, (dz0) this.e, (ule) this.b, (byte) 1));
                return;
            case 22:
                puf pufVar = (puf) this.c;
                ule uleVar2 = (ule) this.d;
                Runnable runnable2 = (Runnable) this.e;
                Runnable runnable3 = (Runnable) this.b;
                ule uleVar3 = pufVar.a;
                if (!TextUtils.isEmpty(pufVar.s) && pufVar.r != null) {
                    ze[] zeVarArr = new ze[1];
                    LinearLayout linearLayout = new LinearLayout(pufVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                    k2d k2dVar = pufVar.r;
                    if (k2dVar != null) {
                        String l = faf.l(k2dVar);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(pufVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        cg0 cg0Var = new cg0(pufVar.getContext());
                        cg0Var.setRoundRadius(nm.M(15.0f));
                        sd0 sd0Var = new sd0((ule) null);
                        sd0Var.p(pufVar.r);
                        cg0Var.g(pufVar.r, sd0Var);
                        linearLayout2.addView(cg0Var, euh.r(30, 30, 16));
                        TextView textView = new TextView(pufVar.getContext());
                        int i8 = yle.A6;
                        ane.X(textView, i8, uleVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(fj6.a0(null, null, 2131742275, l));
                        textView.setTypeface(nm.o());
                        textView.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        linearLayout2.addView(textView, euh.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, euh.r(-1, -2, 55));
                        od6 od6Var = new od6(pufVar.getContext(), null);
                        ane.X(od6Var, i8, uleVar2);
                        ane.G(od6Var, yle.Rc, uleVar2);
                        od6Var.setTextSize(1, 16.0f);
                        od6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        od6Var.setText(nm.S2(fj6.a0(null, null, 2131742608, faf.r(pufVar.r)), -1, 0, new lkf(zeVarArr, runnable2, (byte) 28), null));
                        linearLayout.addView(od6Var, euh.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout4 = new FrameLayout(pufVar.getContext());
                    frameLayout4.setPadding(nm.M(f2), 0, nm.M(f2), 0);
                    TextView textView2 = new TextView(pufVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    ane.X(textView2, yle.A6, uleVar2);
                    textView2.setText(euf.i0(pufVar.s));
                    textView2.setPadding(nm.M(10.0f), nm.M(12.0f), nm.M(10.0f), nm.M(12.0f));
                    textView2.setTypeface(nm.r1("fonts/rmono.ttf"));
                    int i9 = yle.U6;
                    int u0 = yle.u0(i9, uleVar3);
                    int u02 = yle.u0(i9, uleVar3);
                    int i10 = yle.c6;
                    qw9 X = yle.X(u0, yle.s(u02, yle.u0(i10, uleVar3)), 10, 10);
                    wme M = ane.M(i9);
                    wme p = ane.p(i9, i10);
                    textView2.setBackground(X);
                    ane.j(textView2, X, M, p, uleVar2);
                    textView2.setGravity(17);
                    frameLayout4.addView(textView2, euh.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout4, euh.t(-1, -2, 55, 0, 14, 0, 0));
                    u0i.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new l35(pufVar, zeVarArr, runnable3, (byte) 27));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, uleVar2, pufVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(fj6.M0(2131747363, null), null);
                    zeVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                w61 w61Var3 = (w61) this.c;
                duf dufVar = (duf) this.d;
                kt7 kt7Var = (kt7) this.e;
                ule uleVar4 = (ule) this.b;
                if (!w61Var3.U) {
                    w61Var3.setLoading(true);
                    dufVar.a(new wy6(w61Var3, kt7Var, uleVar4, (byte) 26));
                    return;
                }
                return;
        }
    }

    public th(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
