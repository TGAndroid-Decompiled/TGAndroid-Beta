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

    public th(c90 c90Var, Context context, int i, wie wieVar, b90 b90Var) {
        this.a = (byte) 3;
        this.c = c90Var;
        this.d = context;
        this.e = wieVar;
        this.b = b90Var;
    }

    @Override
    public final void onClick(View view) {
        FrameLayout frameLayout;
        float f;
        boolean z;
        dmc dmcVar;
        float f2;
        int i = -1;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                n39 n39Var = (n39) this.e;
                n39Var.a.v0(((dk) this.c).getValue() + 1, (((ek) this.d).getValue() + 1) * 60, n39Var.b);
                ((dz0) ((i75) this.b).b).z0.run();
                return;
            case 1:
                ((ok) this.e).C(((int[]) this.c)[((ak) this.d).getValue()], 0, true);
                ((dz0) ((i75) this.b).b).z0.run();
                return;
            case 2:
                ((ok) this.e).C(((int[]) this.c)[((fk) this.d).getValue()] * 60, 0, true);
                ((dz0) ((i75) this.b).b).z0.run();
                return;
            case 3:
                ((c90) this.c).t();
                qk.k((Context) this.d, (wie) this.e, new l0((b90) this.b, (byte) 28));
                return;
            case 4:
                ((yv1) this.d).ja((xa7) this.e, false, false);
                e21.t(((jq0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, gj7.w1(b6f.w0).r4.Q2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                v61 v61Var = (v61) this.b;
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
                v61Var.setEnabled(z2);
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
                g16 I = g16.I(((dz0) this.c).c, (wie) this.d, (ImageView) this.e);
                I.b(2131231855, ki6.M0(2131749119, null), (bv) this.b, false);
                I.q0 = true;
                I.d0(0.0f, -nm.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                vb7 vb7Var = (vb7) this.e;
                vc7 vc7Var = (vc7) this.b;
                float f3 = ChatActivityEnterView.s9;
                chatActivityEnterView.F8 = !chatActivityEnterView.F8;
                for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                    ((xa7) arrayList2.get(i3)).k.invert_media = chatActivityEnterView.F8;
                }
                vb7Var.a(!chatActivityEnterView.F8, true);
                if (!arrayList2.isEmpty()) {
                    vc7Var.d((xa7) arrayList2.get(0));
                }
                vc7Var.n(!chatActivityEnterView.F8);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                ra7 ra7Var = (ra7) this.d;
                xa7 xa7Var = (xa7) this.e;
                vc7 vc7Var2 = (vc7) this.b;
                float f4 = ChatActivityEnterView.s9;
                if (ra7Var != null) {
                    ArrayList arrayList3 = ra7Var.d;
                    int size2 = arrayList3.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        Object obj2 = arrayList3.get(i4);
                        i4++;
                        ((xa7) obj2).k.invert_media = chatActivityEnterView2.F8;
                    }
                    ra7Var.a();
                } else {
                    xa7Var.k.invert_media = chatActivityEnterView2.F8;
                }
                chatActivityEnterView2.x0();
                vc7Var2.f(true);
                chatActivityEnterView2.F8 = false;
                return;
            case 10:
                v22 v22Var = (v22) this.c;
                Context context = (Context) this.d;
                a8 a8Var = (a8) this.e;
                wie wieVar = (wie) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = v22Var.s1;
                if (chatAttachAlertPhotoLayout != null) {
                    s7b.s1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new jg2(v22Var, a8Var, (byte) 10), wieVar);
                    return;
                }
                return;
            case 11:
                final fc6 fc6Var = (fc6) this.c;
                dz0 dz0Var2 = (dz0) this.d;
                e eVar = (e) this.e;
                Context context2 = (Context) this.b;
                float[] fArr = fc6Var.M;
                FrameLayout frameLayout2 = fc6Var.n;
                ImageView imageView = fc6Var.d;
                if (fc6Var.s == null) {
                    if (dz0Var2 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        g16 K = g16.K(eVar, imageView);
                        if (!fc6Var.y && fc6Var.K) {
                            z = true;
                        } else {
                            z = false;
                        }
                        K.l(2131232131, ki6.M0(2131751258, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                fc6 fc6Var2 = fc6Var;
                                switch (b) {
                                    case 0:
                                        fc6Var2.r.c();
                                        return;
                                    case 1:
                                        fc6Var2.g();
                                        return;
                                    default:
                                        fc6Var2.d();
                                        return;
                                }
                            }
                        }, z);
                        K.b(2131232335, ki6.M0(2131750352, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                fc6 fc6Var2 = fc6Var;
                                switch (b) {
                                    case 0:
                                        fc6Var2.r.c();
                                        return;
                                    case 1:
                                        fc6Var2.g();
                                        return;
                                    default:
                                        fc6Var2.d();
                                        return;
                                }
                            }
                        }, false);
                        K.m(2131232123, new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                fc6 fc6Var2 = fc6Var;
                                switch (b) {
                                    case 0:
                                        fc6Var2.r.c();
                                        return;
                                    case 1:
                                        fc6Var2.g();
                                        return;
                                    default:
                                        fc6Var2.d();
                                        return;
                                }
                            }
                        }, ki6.M0(2131745584, null), !fc6Var.J, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView, K, true, -nm.M(8.0f), nm.M(8.0f));
                        return;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!fc6Var.y && fc6Var.K) {
                        a8 a8Var2 = new a8(context2, true, false);
                        a8Var2.k(ki6.M0(2131751258, null), 2131232131, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, nqh.o(-1, 48));
                        a8Var2.setOnClickListener(new xb6(fc6Var, (byte) 0));
                    }
                    a8 a8Var3 = new a8(context2, true, false);
                    a8Var3.k(ki6.M0(2131750352, null), 2131232335, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, nqh.o(-1, 48));
                    a8Var3.setOnClickListener(new xb6(fc6Var, (byte) 1));
                    if (!fc6Var.J) {
                        a8 a8Var4 = new a8(context2, false, true);
                        a8Var4.k(ki6.M0(2131745584, null), 2131232123, null);
                        int i5 = aje.j7;
                        a8Var4.d(aje.v0(null, i5, false), aje.v0(null, i5, false));
                        a8Var4.setOnClickListener(new xb6(fc6Var, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, nqh.o(-1, 48));
                    }
                    if (dz0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = dz0Var2.c;
                    }
                    if (frameLayout != null) {
                        fc6.a(frameLayout2, frameLayout, fArr);
                        float f5 = fArr[1];
                        t91 t91Var = new t91(fc6Var, context2, frameLayout, (byte) 11);
                        hb hbVar = new hb(t91Var, (byte) 5);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(hbVar);
                        frameLayout.addView(t91Var, nqh.c(-1.0f, -1));
                        t91Var.setAlpha(0.0f);
                        t91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        fc6Var.s = m8Var;
                        m8Var.setOnDismissListener(new ui4(fc6Var, t91Var, frameLayout, hbVar, (byte) 1));
                        fc6Var.s.setOutsideTouchable(true);
                        fc6Var.s.setFocusable(true);
                        fc6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        fc6Var.s.setAnimationStyle(2131755192);
                        fc6Var.s.setInputMethodMode(2);
                        fc6Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new yb6(fc6Var, (byte) 0));
                        if (nm.S1()) {
                            f5 += frameLayout.getPaddingTop();
                            f = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = 0.0f;
                        }
                        fc6Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - nm.M(16.0f)) + f), (int) (frameLayout.getY() + f5 + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                zn6 zn6Var = (zn6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                g16 K2 = g16.K(zn6Var.w, zn6Var.a);
                K2.b(2131232197, ki6.M0(2131745035, null), new ke5((Object) zn6Var, str, (Serializable) str2, (Object) str3, (byte) 18), false);
                K2.Y(5);
                K2.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                qea qeaVar = (qea) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    qeaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                qkb qkbVar = (qkb) this.e;
                tub tubVar = (tub) this.b;
                bf8 bf8Var = ((we8) this.c).x;
                we8 we8Var = bf8Var.X0;
                if (we8Var != null) {
                    we8Var.a();
                }
                storyItem.dialogId = bf8Var.f1;
                storyItem.messageId = storyItem.id;
                xa7 xa7Var2 = new xa7(bf8Var.g2, storyItem);
                xa7Var2.s0(false);
                qkbVar.L(new dd7(tubVar.id, xa7Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                ((ProfileActivity) this.c).g3((TLRPC.EmojiStatus) this.d, (qzc) this.e, (pt1) this.b);
                return;
            case 16:
                s29 s29Var = (s29) this.c;
                f5b f5bVar = (f5b) this.d;
                dmc dmcVar2 = (dmc) this.e;
                v7f v7fVar = (v7f) this.b;
                ArrayList i6 = f5bVar.i();
                int i7 = 0;
                while (true) {
                    if (i7 < i6.size()) {
                        if (((dmc) i6.get(i7)).gift.id == s29Var.k1) {
                            dmcVar = (dmc) i6.get(i7);
                            i = i7;
                        } else {
                            i7++;
                        }
                    } else {
                        dmcVar = null;
                    }
                }
                if (dmcVar != null) {
                    dmcVar.pinned_to_top = false;
                    i6.set(i, dmcVar2);
                    dmcVar2.pinned_to_top = true;
                    ArrayList arrayList4 = f5bVar.l;
                    arrayList4.removeAll(i6);
                    if (f5bVar.e && !f5bVar.c) {
                        Collections.sort(arrayList4, new v5a((byte) 13));
                    }
                    arrayList4.addAll(0, i6);
                    yv7.f(f5bVar.a).k(237, Long.valueOf(f5bVar.b), f5bVar);
                    f5bVar.q();
                    s29Var.dismiss();
                    ((u41) v7fVar.run()).I(2131624071, ki6.a0(null, null, 2131749908, c3b.s1(dmcVar2.gift)), ki6.a0(null, null, 2131749909, c3b.s1(dmcVar.gift))).j();
                    return;
                }
                return;
            case 17:
                g16 J = g16.J(((lk5) this.c).c, (wie) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(nm.M(12.0f), nm.M(-32.0f));
                ((x0) this.d).a(J);
                return;
            case 18:
                ((VideoAds) this.c).lambda$show$7((g16) this.d, (bpc) this.e, (Context) this.b, view);
                return;
            case 19:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (wie) this.d, (Activity) this.c);
                alertDialog$Builder.a.V = ki6.M0(2131742581, null);
                alertDialog$Builder.a.X = ki6.M0(2131742582, null);
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                alertDialog$Builder.j(ki6.M0(2131751521, null), new vhf((qkf) this.e, (dz0) this.b, (byte) 2));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                v61 v61Var2 = (v61) this.c;
                v61Var2.setLoading(true);
                ((d8f) this.d).a(new rmf(v61Var2, (dz0) this.e, (wie) this.b, (byte) 1));
                return;
            case 21:
                wqf wqfVar = (wqf) this.c;
                wie wieVar2 = (wie) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                wie wieVar3 = wqfVar.a;
                if (!TextUtils.isEmpty(wqfVar.s) && wqfVar.r != null) {
                    ze[] zeVarArr = new ze[1];
                    LinearLayout linearLayout = new LinearLayout(wqfVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
                    qzc qzcVar = wqfVar.r;
                    if (qzcVar != null) {
                        String l = n6f.l(qzcVar);
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(wqfVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        cg0 cg0Var = new cg0(wqfVar.getContext());
                        cg0Var.setRoundRadius(nm.M(15.0f));
                        sd0 sd0Var = new sd0((wie) null);
                        sd0Var.p(wqfVar.r);
                        cg0Var.g(wqfVar.r, sd0Var);
                        linearLayout2.addView(cg0Var, nqh.r(30, 30, 16));
                        TextView textView = new TextView(wqfVar.getContext());
                        int i8 = aje.A6;
                        cke.X(textView, i8, wieVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(ki6.a0(null, null, 2131742310, l));
                        textView.setTypeface(nm.o());
                        textView.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        linearLayout2.addView(textView, nqh.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, nqh.r(-1, -2, 55));
                        kd6 kd6Var = new kd6(wqfVar.getContext(), null);
                        cke.X(kd6Var, i8, wieVar2);
                        cke.G(kd6Var, aje.Rc, wieVar2);
                        kd6Var.setTextSize(1, 16.0f);
                        kd6Var.setPadding(nm.M(4.0f), 0, nm.M(4.0f), 0);
                        kd6Var.setText(nm.S2(ki6.a0(null, null, 2131742643, n6f.r(wqfVar.r)), -1, 0, new qkf(zeVarArr, runnable, (byte) 21), null));
                        linearLayout.addView(kd6Var, nqh.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(wqfVar.getContext());
                    frameLayout3.setPadding(nm.M(f2), 0, nm.M(f2), 0);
                    TextView textView2 = new TextView(wqfVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    cke.X(textView2, aje.A6, wieVar2);
                    textView2.setText(lqf.i0(wqfVar.s));
                    textView2.setPadding(nm.M(10.0f), nm.M(12.0f), nm.M(10.0f), nm.M(12.0f));
                    textView2.setTypeface(nm.r1("fonts/rmono.ttf"));
                    int i9 = aje.U6;
                    int u0 = aje.u0(i9, wieVar3);
                    int u02 = aje.u0(i9, wieVar3);
                    int i10 = aje.c6;
                    wu9 X = aje.X(u0, aje.s(u02, aje.u0(i10, wieVar3)), 10, 10);
                    yje M = cke.M(i9);
                    yje p = cke.p(i9, i10);
                    textView2.setBackground(X);
                    cke.j(textView2, X, M, p, wieVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, nqh.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, nqh.t(-1, -2, 55, 0, 14, 0, 0));
                    cxh.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new k35(wqfVar, zeVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wieVar2, wqfVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(ki6.M0(2131747396, null), null);
                    zeVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                v61 v61Var3 = (v61) this.c;
                kqf kqfVar = (kqf) this.d;
                fs7 fs7Var = (fs7) this.e;
                wie wieVar4 = (wie) this.b;
                if (!v61Var3.U) {
                    v61Var3.setLoading(true);
                    kqfVar.a(new bg7(v61Var3, fs7Var, wieVar4, (byte) 23));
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
