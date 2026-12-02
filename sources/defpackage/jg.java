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
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.video.VideoAds;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.ProfileActivity;
public final class jg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public jg(x70 x70Var, Context context, int i, stb stbVar, w70 w70Var) {
        this.a = (byte) 3;
        this.c = x70Var;
        this.d = context;
        this.e = stbVar;
        this.b = w70Var;
    }

    @Override
    public final void onClick(View view) {
        FrameLayout frameLayout;
        float f;
        float f2;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        float f3;
        float f4;
        boolean z = false;
        switch (this.a) {
            case 0:
                e09 e09Var = (e09) this.e;
                e09Var.a.n0(((aj) this.c).getValue() + 1, (((bj) this.d).getValue() + 1) * 60, e09Var.b);
                ((ky0) ((sfd) this.b).a).w0.run();
                return;
            case 1:
                ((oj) this.e).y(((int[]) this.c)[((xi) this.d).getValue()], 0, true);
                ((ky0) ((sfd) this.b).a).w0.run();
                return;
            case 2:
                ((oj) this.e).y(((int[]) this.c)[((dj) this.d).getValue()] * 60, 0, true);
                ((ky0) ((sfd) this.b).a).w0.run();
                return;
            case 3:
                ((x70) this.c).m();
                qj.k((Context) this.d, (stb) this.e, new m0((w70) this.b, (byte) 26));
                return;
            case 4:
                ((bw1) this.d).Y9((t87) this.e, false, false);
                k11.t(((kp0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, zg7.s1(ygc.t0).l4.J2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                a61 a61Var = (a61) this.b;
                strArr[0] = ((lu0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ku0 ku0Var = (ku0) obj;
                    ku0Var.b.a(TextUtils.equals(ku0Var.a, strArr[0]), true);
                }
                if (strArr[0] != null) {
                    z = true;
                }
                a61Var.setEnabled(z);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                fv0 fv0Var = (fv0) this.d;
                String[] strArr2 = (String[]) this.e;
                ky0 ky0Var = (ky0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    fv0Var.a(strArr2[0]);
                }
                ky0Var.dismiss();
                return;
            case 7:
                cy5 I = cy5.I(((ky0) this.c).c, (stb) this.d, (ImageView) this.e);
                I.b(2131231849, pf6.M0(2131749223, null), (du) this.b, false);
                I.j0 = true;
                I.d0(0.0f, -ol.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                u97 u97Var = (u97) this.e;
                ta7 ta7Var = (ta7) this.b;
                int i3 = ChatActivityEnterView.Y7;
                chatActivityEnterView.o7 = !chatActivityEnterView.o7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((t87) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.o7;
                }
                u97Var.a(!chatActivityEnterView.o7, true);
                if (!arrayList2.isEmpty()) {
                    ta7Var.d((t87) arrayList2.get(0));
                }
                ta7Var.n(!chatActivityEnterView.o7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                o87 o87Var = (o87) this.d;
                t87 t87Var = (t87) this.e;
                ta7 ta7Var2 = (ta7) this.b;
                int i5 = ChatActivityEnterView.Y7;
                if (o87Var != null) {
                    ArrayList arrayList3 = o87Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((t87) obj2).k.invert_media = chatActivityEnterView2.o7;
                    }
                    o87Var.a();
                } else {
                    t87Var.k.invert_media = chatActivityEnterView2.o7;
                }
                chatActivityEnterView2.w0();
                ta7Var2.f(true);
                chatActivityEnterView2.o7 = false;
                return;
            case 10:
                w22 w22Var = (w22) this.c;
                Context context = (Context) this.d;
                a8 a8Var = (a8) this.e;
                stb stbVar = (stb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    f5b.k1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new gg2(w22Var, a8Var, (byte) 9), stbVar);
                    return;
                }
                return;
            case 11:
                g96 g96Var = (g96) this.c;
                Context context2 = (Context) this.d;
                ky0 ky0Var2 = (ky0) this.e;
                e eVar = (e) this.b;
                float[] fArr = g96Var.J;
                FrameLayout frameLayout2 = g96Var.n;
                if (g96Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!g96Var.y && g96Var.H) {
                        a8 a8Var2 = new a8(context2, true, false);
                        a8Var2.j(pf6.M0(2131751292, null), 2131232124, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, tye.o(-1, 48));
                        a8Var2.setOnClickListener(new a96(g96Var, (byte) 1));
                    }
                    a8 a8Var3 = new a8(context2, true, false);
                    a8Var3.j(pf6.M0(2131750425, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, tye.o(-1, 48));
                    a8Var3.setOnClickListener(new a96(g96Var, (byte) 2));
                    if (!g96Var.G) {
                        a8 a8Var4 = new a8(context2, false, true);
                        a8Var4.j(pf6.M0(2131745737, null), 2131232116, null);
                        int i7 = xtb.p7;
                        a8Var4.d(xtb.w0(null, i7, false), xtb.w0(null, i7, false));
                        a8Var4.setOnClickListener(new a96(g96Var, (byte) 3));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, tye.o(-1, 48));
                    }
                    if (ky0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = ky0Var2.c;
                    }
                    if (frameLayout != null) {
                        g96.a(frameLayout2, frameLayout, fArr);
                        float f5 = fArr[1];
                        y81 y81Var = new y81(g96Var, context2, frameLayout, (byte) 12);
                        gb gbVar = new gb(y81Var, (byte) 6);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        frameLayout.addView(y81Var, tye.c(-1.0f, -1));
                        y81Var.setAlpha(0.0f);
                        y81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        g96Var.s = m8Var;
                        m8Var.setOnDismissListener(new tg4(g96Var, y81Var, frameLayout, gbVar, (byte) 1));
                        g96Var.s.setOutsideTouchable(true);
                        g96Var.s.setFocusable(true);
                        g96Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        g96Var.s.setAnimationStyle(2131755192);
                        g96Var.s.setInputMethodMode(2);
                        g96Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new z86(g96Var, (byte) 2));
                        if (ol.P1()) {
                            f = f5 + frameLayout.getPaddingTop();
                            f2 = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = f5;
                            f2 = 0.0f;
                        }
                        g96Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - ol.M(16.0f)) + f2), (int) (frameLayout.getY() + f + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                al6 al6Var = (al6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                cy5 K = cy5.K(al6Var.w, al6Var.a);
                K.b(2131232190, pf6.M0(2131745194, null), new z95(al6Var, str, str2, str3, (byte) 19), false);
                K.Y(5);
                K.c0();
                return;
            case 13:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                hib hibVar = (hib) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ob8 ob8Var = ((ib8) this.c).x;
                ib8 ib8Var = ob8Var.n1;
                if (ib8Var != null) {
                    ib8Var.a();
                }
                storyItem.dialogId = ob8Var.v1;
                storyItem.messageId = storyItem.id;
                t87 t87Var2 = new t87(ob8Var.w2, storyItem);
                t87Var2.r0(false);
                hibVar.L(new cb7(chat.id, t87Var2, false));
                return;
            case 14:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) this.c).K2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (ot1) this.b);
                return;
            case 15:
                nz8 nz8Var = (nz8) this.c;
                t2b t2bVar = (t2b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                iic iicVar = (iic) this.b;
                ArrayList i8 = t2bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == nz8Var.h1) {
                            savedStarGift = (TL_stars.SavedStarGift) i8.get(i9);
                            i = i9;
                        } else {
                            i9++;
                        }
                    } else {
                        savedStarGift = null;
                        i = -1;
                    }
                }
                if (savedStarGift != null) {
                    savedStarGift.pinned_to_top = false;
                    i8.set(i, savedStarGift2);
                    savedStarGift2.pinned_to_top = true;
                    ArrayList arrayList4 = t2bVar.l;
                    arrayList4.removeAll(i8);
                    if (t2bVar.e && !t2bVar.c) {
                        Collections.sort(arrayList4, new ysa((byte) 3));
                    }
                    arrayList4.addAll(0, i8);
                    es7.f(t2bVar.a).k(232, Long.valueOf(t2bVar.b), t2bVar);
                    t2bVar.p();
                    nz8Var.dismiss();
                    ((b41) iicVar.run()).I(2131624055, pf6.a0(null, null, 2131749981, q0b.o1(savedStarGift2.gift)), pf6.a0(null, null, 2131749982, q0b.o1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 16:
                cy5 J = cy5.J(((rh5) this.c).c, (stb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(ol.M(12.0f), ol.M(-32.0f));
                ((y0) this.d).a(J);
                return;
            case 17:
                ((VideoAds) this.c).lambda$show$7((cy5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 18:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (stb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = pf6.M0(2131742775, null);
                alertDialog$Builder.a.U = pf6.M0(2131742776, null);
                alertDialog$Builder.g(pf6.M0(2131752562, null), null);
                alertDialog$Builder.j(pf6.M0(2131751555, null), new k2a((jmc) this.e, (ky0) this.b, (byte) 25));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 19:
                a61 a61Var2 = (a61) this.c;
                a61Var2.setLoading(true);
                ((qic) this.d).a(new ovc(a61Var2, (ky0) this.e, (stb) this.b, (byte) 1));
                return;
            case 20:
                szc szcVar = (szc) this.c;
                stb stbVar2 = (stb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                stb stbVar3 = szcVar.a;
                if (!TextUtils.isEmpty(szcVar.s) && szcVar.r != null) {
                    pd[] pdVarArr = new pd[1];
                    LinearLayout linearLayout = new LinearLayout(szcVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                    TLRPC.User user = szcVar.r;
                    if (user != null) {
                        String l = mhc.l(user);
                        f4 = 12.0f;
                        f3 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(szcVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                        af0 af0Var = new af0(szcVar.getContext());
                        af0Var.setRoundRadius(ol.M(15.0f));
                        oc0 oc0Var = new oc0((stb) null);
                        oc0Var.q(szcVar.r);
                        af0Var.g(szcVar.r, oc0Var);
                        linearLayout2.addView(af0Var, tye.r(30, 30, 16));
                        TextView textView = new TextView(szcVar.getContext());
                        int i10 = xtb.G6;
                        vub.X(textView, i10, stbVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(pf6.a0(null, null, 2131742508, l));
                        textView.setTypeface(ol.o());
                        textView.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                        linearLayout2.addView(textView, tye.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, tye.r(-1, -2, 55));
                        na6 na6Var = new na6(szcVar.getContext(), null);
                        vub.X(na6Var, i10, stbVar2);
                        vub.G(na6Var, xtb.Xc, stbVar2);
                        na6Var.setTextSize(1, 16.0f);
                        na6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                        na6Var.setText(ol.O2(pf6.a0(null, null, 2131742836, mhc.r(szcVar.r)), -1, 0, new qzc(pdVarArr, runnable, (byte) 0), null));
                        linearLayout.addView(na6Var, tye.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 4.0f;
                        f4 = 12.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(szcVar.getContext());
                    frameLayout3.setPadding(ol.M(f3), 0, ol.M(f3), 0);
                    TextView textView2 = new TextView(szcVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    vub.X(textView2, xtb.G6, stbVar2);
                    textView2.setText(hzc.a0(szcVar.s));
                    textView2.setPadding(ol.M(10.0f), ol.M(f4), ol.M(10.0f), ol.M(f4));
                    textView2.setTypeface(ol.o1("fonts/rmono.ttf"));
                    int i11 = xtb.a7;
                    int v0 = xtb.v0(i11, stbVar3);
                    int v02 = xtb.v0(i11, stbVar3);
                    int i12 = xtb.i6;
                    eg0 Z = xtb.Z(v0, xtb.v(v02, xtb.v0(i12, stbVar3)), 10, 10);
                    rub M = vub.M(i11);
                    rub p = vub.p(i11, i12);
                    textView2.setBackground(Z);
                    vub.j(textView2, Z, M, p, stbVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, tye.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, tye.t(-1, -2, 55, 0, 14, 0, 0));
                    e5f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new uz4(szcVar, pdVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, stbVar2, szcVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(pf6.M0(2131747545, null), null);
                    pdVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                a61 a61Var3 = (a61) this.c;
                pw9 pw9Var = (pw9) this.d;
                mp7 mp7Var = (mp7) this.e;
                stb stbVar4 = (stb) this.b;
                if (!a61Var3.R) {
                    a61Var3.setLoading(true);
                    pw9Var.a(new cr7(a61Var3, mp7Var, stbVar4, (byte) 19));
                    return;
                }
                return;
        }
    }

    public jg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
