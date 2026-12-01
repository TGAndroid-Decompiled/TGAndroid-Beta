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
public final class bg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public bg(k70 k70Var, Context context, int i, vsb vsbVar, j70 j70Var) {
        this.a = (byte) 3;
        this.c = k70Var;
        this.d = context;
        this.e = vsbVar;
        this.b = j70Var;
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
                jz8 jz8Var = (jz8) this.e;
                jz8Var.a.m0(((si) this.c).getValue() + 1, (((ti) this.d).getValue() + 1) * 60, jz8Var.b);
                ((yx0) ((oed) this.b).a).w0.run();
                return;
            case 1:
                ((gj) this.e).y(((int[]) this.c)[((pi) this.d).getValue()], 0, true);
                ((yx0) ((oed) this.b).a).w0.run();
                return;
            case 2:
                ((gj) this.e).y(((int[]) this.c)[((vi) this.d).getValue()] * 60, 0, true);
                ((yx0) ((oed) this.b).a).w0.run();
                return;
            case 3:
                ((k70) this.c).m();
                ij.k((Context) this.d, (vsb) this.e, new m0((j70) this.b, (byte) 26));
                return;
            case 4:
                ((ov1) this.d).X9((z77) this.e, false, false);
                y01.t(((yo0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, fg7.s1(yfc.t0).l4.J2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                o51 o51Var = (o51) this.b;
                strArr[0] = ((zt0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    yt0 yt0Var = (yt0) obj;
                    yt0Var.b.a(TextUtils.equals(yt0Var.a, strArr[0]), true);
                }
                if (strArr[0] != null) {
                    z = true;
                }
                o51Var.setEnabled(z);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                tu0 tu0Var = (tu0) this.d;
                String[] strArr2 = (String[]) this.e;
                yx0 yx0Var = (yx0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    tu0Var.a(strArr2[0]);
                }
                yx0Var.dismiss();
                return;
            case 7:
                hx5 I = hx5.I(((yx0) this.c).c, (vsb) this.d, (ImageView) this.e);
                I.b(2131231849, ue6.M0(2131749223, null), (qt) this.b, false);
                I.j0 = true;
                I.d0(0.0f, -gl.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                a97 a97Var = (a97) this.e;
                z97 z97Var = (z97) this.b;
                int i3 = ChatActivityEnterView.X7;
                chatActivityEnterView.n7 = !chatActivityEnterView.n7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((z77) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.n7;
                }
                a97Var.a(!chatActivityEnterView.n7, true);
                if (!arrayList2.isEmpty()) {
                    z97Var.d((z77) arrayList2.get(0));
                }
                z97Var.n(!chatActivityEnterView.n7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                u77 u77Var = (u77) this.d;
                z77 z77Var = (z77) this.e;
                z97 z97Var2 = (z97) this.b;
                int i5 = ChatActivityEnterView.X7;
                if (u77Var != null) {
                    ArrayList arrayList3 = u77Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((z77) obj2).k.invert_media = chatActivityEnterView2.n7;
                    }
                    u77Var.a();
                } else {
                    z77Var.k.invert_media = chatActivityEnterView2.n7;
                }
                chatActivityEnterView2.w0();
                z97Var2.f(true);
                chatActivityEnterView2.n7 = false;
                return;
            case 10:
                j22 j22Var = (j22) this.c;
                Context context = (Context) this.d;
                a8 a8Var = (a8) this.e;
                vsb vsbVar = (vsb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = j22Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    i4b.j1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new tf2(j22Var, a8Var, (byte) 9), vsbVar);
                    return;
                }
                return;
            case 11:
                l86 l86Var = (l86) this.c;
                Context context2 = (Context) this.d;
                yx0 yx0Var2 = (yx0) this.e;
                e eVar = (e) this.b;
                float[] fArr = l86Var.J;
                FrameLayout frameLayout2 = l86Var.n;
                if (l86Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!l86Var.y && l86Var.H) {
                        a8 a8Var2 = new a8(context2, true, false);
                        a8Var2.j(ue6.M0(2131751292, null), 2131232124, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, rxe.o(-1, 48));
                        a8Var2.setOnClickListener(new f86(l86Var, (byte) 1));
                    }
                    a8 a8Var3 = new a8(context2, true, false);
                    a8Var3.j(ue6.M0(2131750425, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, rxe.o(-1, 48));
                    a8Var3.setOnClickListener(new f86(l86Var, (byte) 2));
                    if (!l86Var.G) {
                        a8 a8Var4 = new a8(context2, false, true);
                        a8Var4.j(ue6.M0(2131745742, null), 2131232116, null);
                        int i7 = zsb.p7;
                        a8Var4.d(zsb.w0(null, i7, false), zsb.w0(null, i7, false));
                        a8Var4.setOnClickListener(new f86(l86Var, (byte) 3));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, rxe.o(-1, 48));
                    }
                    if (yx0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = yx0Var2.c;
                    }
                    if (frameLayout != null) {
                        l86.a(frameLayout2, frameLayout, fArr);
                        float f5 = fArr[1];
                        m81 m81Var = new m81(l86Var, context2, frameLayout, (byte) 12);
                        fb fbVar = new fb(m81Var, (byte) 6);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(fbVar);
                        frameLayout.addView(m81Var, rxe.c(-1.0f, -1));
                        m81Var.setAlpha(0.0f);
                        m81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        l86Var.s = m8Var;
                        m8Var.setOnDismissListener(new xf4(l86Var, m81Var, frameLayout, fbVar, (byte) 1));
                        l86Var.s.setOutsideTouchable(true);
                        l86Var.s.setFocusable(true);
                        l86Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        l86Var.s.setAnimationStyle(2131755192);
                        l86Var.s.setInputMethodMode(2);
                        l86Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new e86(l86Var, (byte) 2));
                        if (gl.P1()) {
                            f = f5 + frameLayout.getPaddingTop();
                            f2 = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = f5;
                            f2 = 0.0f;
                        }
                        l86Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - gl.M(16.0f)) + f2), (int) (frameLayout.getY() + f + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                fk6 fk6Var = (fk6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                hx5 K = hx5.K(fk6Var.w, fk6Var.a);
                K.b(2131232190, ue6.M0(2131745199, null), new e95(fk6Var, str, str2, str3, (byte) 19), false);
                K.Y(5);
                K.c0();
                return;
            case 13:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                khb khbVar = (khb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                ua8 ua8Var = ((oa8) this.c).x;
                oa8 oa8Var = ua8Var.j1;
                if (oa8Var != null) {
                    oa8Var.a();
                }
                storyItem.dialogId = ua8Var.r1;
                storyItem.messageId = storyItem.id;
                z77 z77Var2 = new z77(ua8Var.s2, storyItem);
                z77Var2.r0(false);
                khbVar.L(new ia7(chat.id, z77Var2, false));
                return;
            case 14:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) this.c).J2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (bt1) this.b);
                return;
            case 15:
                sy8 sy8Var = (sy8) this.c;
                w1b w1bVar = (w1b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                hhc hhcVar = (hhc) this.b;
                ArrayList i8 = w1bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == sy8Var.h1) {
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
                    ArrayList arrayList4 = w1bVar.l;
                    arrayList4.removeAll(i8);
                    if (w1bVar.e && !w1bVar.c) {
                        Collections.sort(arrayList4, new bsa((byte) 3));
                    }
                    arrayList4.addAll(0, i8);
                    kr7.f(w1bVar.a).k(232, Long.valueOf(w1bVar.b), w1bVar);
                    w1bVar.p();
                    sy8Var.dismiss();
                    ((p31) hhcVar.run()).I(2131624055, ue6.a0(null, null, 2131749981, tza.o1(savedStarGift2.gift)), ue6.a0(null, null, 2131749982, tza.o1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 16:
                hx5 J = hx5.J(((wg5) this.c).c, (vsb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(gl.M(12.0f), gl.M(-32.0f));
                ((y0) this.d).a(J);
                return;
            case 17:
                ((VideoAds) this.c).lambda$show$7((hx5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 18:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (vsb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = ue6.M0(2131742781, null);
                alertDialog$Builder.a.U = ue6.M0(2131742782, null);
                alertDialog$Builder.g(ue6.M0(2131752562, null), null);
                alertDialog$Builder.j(ue6.M0(2131751555, null), new q1a((ooc) this.e, (yx0) this.b, (byte) 25));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 19:
                o51 o51Var2 = (o51) this.c;
                o51Var2.setLoading(true);
                ((phc) this.d).a(new ouc(o51Var2, (yx0) this.e, (vsb) this.b, (byte) 1));
                return;
            case 20:
                syc sycVar = (syc) this.c;
                vsb vsbVar2 = (vsb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                vsb vsbVar3 = sycVar.a;
                if (!TextUtils.isEmpty(sycVar.s) && sycVar.r != null) {
                    hd[] hdVarArr = new hd[1];
                    LinearLayout linearLayout = new LinearLayout(sycVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                    TLRPC.User user = sycVar.r;
                    if (user != null) {
                        String l = lgc.l(user);
                        f4 = 12.0f;
                        f3 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(sycVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        ne0 ne0Var = new ne0(sycVar.getContext());
                        ne0Var.setRoundRadius(gl.M(15.0f));
                        bc0 bc0Var = new bc0((vsb) null);
                        bc0Var.q(sycVar.r);
                        ne0Var.g(sycVar.r, bc0Var);
                        linearLayout2.addView(ne0Var, rxe.r(30, 30, 16));
                        TextView textView = new TextView(sycVar.getContext());
                        int i10 = zsb.G6;
                        xtb.X(textView, i10, vsbVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(ue6.a0(null, null, 2131742514, l));
                        textView.setTypeface(gl.o());
                        textView.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        linearLayout2.addView(textView, rxe.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, rxe.r(-1, -2, 55));
                        t96 t96Var = new t96(sycVar.getContext(), null);
                        xtb.X(t96Var, i10, vsbVar2);
                        xtb.G(t96Var, zsb.Xc, vsbVar2);
                        t96Var.setTextSize(1, 16.0f);
                        t96Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        t96Var.setText(gl.O2(ue6.a0(null, null, 2131742842, lgc.r(sycVar.r)), -1, 0, new ooc(hdVarArr, runnable, (byte) 29), null));
                        linearLayout.addView(t96Var, rxe.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 4.0f;
                        f4 = 12.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(sycVar.getContext());
                    frameLayout3.setPadding(gl.M(f3), 0, gl.M(f3), 0);
                    TextView textView2 = new TextView(sycVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    xtb.X(textView2, zsb.G6, vsbVar2);
                    textView2.setText(iyc.Z(sycVar.s));
                    textView2.setPadding(gl.M(10.0f), gl.M(f4), gl.M(10.0f), gl.M(f4));
                    textView2.setTypeface(gl.o1("fonts/rmono.ttf"));
                    int i11 = zsb.a7;
                    int v0 = zsb.v0(i11, vsbVar3);
                    int v02 = zsb.v0(i11, vsbVar3);
                    int i12 = zsb.i6;
                    rf0 Z = zsb.Z(v0, zsb.v(v02, zsb.v0(i12, vsbVar3)), 10, 10);
                    ttb M = xtb.M(i11);
                    ttb p = xtb.p(i11, i12);
                    textView2.setBackground(Z);
                    xtb.j(textView2, Z, M, p, vsbVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, rxe.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, rxe.t(-1, -2, 55, 0, 14, 0, 0));
                    c4f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new zy4(sycVar, hdVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, vsbVar2, sycVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(ue6.M0(2131747550, null), null);
                    hdVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                o51 o51Var3 = (o51) this.c;
                vv9 vv9Var = (vv9) this.d;
                vo7 vo7Var = (vo7) this.e;
                vsb vsbVar4 = (vsb) this.b;
                if (!o51Var3.R) {
                    o51Var3.setLoading(true);
                    vv9Var.a(new iq7(o51Var3, vo7Var, vsbVar4, (byte) 19));
                    return;
                }
                return;
        }
    }

    public bg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
