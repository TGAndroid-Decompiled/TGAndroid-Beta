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
import java.util.HashSet;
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
public final class vg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public vg(i80 i80Var, Context context, int i, ewb ewbVar, h80 h80Var) {
        this.a = (byte) 3;
        this.c = i80Var;
        this.d = context;
        this.e = ewbVar;
        this.b = h80Var;
    }

    @Override
    public final void onClick(View view) {
        FrameLayout frameLayout;
        float f;
        boolean z;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        float f2;
        float f3;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                t29 t29Var = (t29) this.e;
                t29Var.a.o0(((mj) this.c).getValue() + 1, (((nj) this.d).getValue() + 1) * 60, t29Var.b);
                ((vy0) ((xhd) this.b).a).w0.run();
                return;
            case 1:
                ((ak) this.e).s(((int[]) this.c)[((jj) this.d).getValue()], 0, true);
                ((vy0) ((xhd) this.b).a).w0.run();
                return;
            case 2:
                ((ak) this.e).s(((int[]) this.c)[((pj) this.d).getValue()] * 60, 0, true);
                ((vy0) ((xhd) this.b).a).w0.run();
                return;
            case 3:
                ((i80) this.c).m();
                ck.k((Context) this.d, (ewb) this.e, new m0((h80) this.b, (byte) 26));
                return;
            case 4:
                ((hw1) this.d).Z9((ca7) this.e, false, false);
                v11.t(((wp0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, li7.s1(djc.t0).n4.K2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                l61 l61Var = (l61) this.b;
                strArr[0] = ((wu0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    vu0 vu0Var = (vu0) obj;
                    vu0Var.b.a(TextUtils.equals(vu0Var.a, strArr[0]), true);
                }
                if (strArr[0] == null) {
                    z2 = false;
                }
                l61Var.setEnabled(z2);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                qv0 qv0Var = (qv0) this.d;
                String[] strArr2 = (String[]) this.e;
                vy0 vy0Var = (vy0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    qv0Var.a(strArr2[0]);
                }
                vy0Var.dismiss();
                return;
            case 7:
                uz5 I = uz5.I(((vy0) this.c).c, (ewb) this.d, (ImageView) this.e);
                I.b(2131231850, jh6.M0(2131749207, null), (ou) this.b, false);
                I.q0 = true;
                I.d0(0.0f, -am.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                db7 db7Var = (db7) this.e;
                dc7 dc7Var = (dc7) this.b;
                int i3 = ChatActivityEnterView.W7;
                chatActivityEnterView.m7 = !chatActivityEnterView.m7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((ca7) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.m7;
                }
                db7Var.a(!chatActivityEnterView.m7, true);
                if (!arrayList2.isEmpty()) {
                    dc7Var.d((ca7) arrayList2.get(0));
                }
                dc7Var.n(!chatActivityEnterView.m7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                x97 x97Var = (x97) this.d;
                ca7 ca7Var = (ca7) this.e;
                dc7 dc7Var2 = (dc7) this.b;
                int i5 = ChatActivityEnterView.W7;
                if (x97Var != null) {
                    ArrayList arrayList3 = x97Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((ca7) obj2).k.invert_media = chatActivityEnterView2.m7;
                    }
                    x97Var.a();
                } else {
                    ca7Var.k.invert_media = chatActivityEnterView2.m7;
                }
                chatActivityEnterView2.v0();
                dc7Var2.f(true);
                chatActivityEnterView2.m7 = false;
                return;
            case 10:
                b32 b32Var = (b32) this.c;
                Context context = (Context) this.d;
                c8 c8Var = (c8) this.e;
                ewb ewbVar = (ewb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    t7b.l1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new og2(b32Var, c8Var, (byte) 9), ewbVar);
                    return;
                }
                return;
            case 11:
                final bb6 bb6Var = (bb6) this.c;
                vy0 vy0Var2 = (vy0) this.d;
                e eVar = (e) this.e;
                Context context2 = (Context) this.b;
                float[] fArr = bb6Var.J;
                FrameLayout frameLayout2 = bb6Var.n;
                ImageView imageView = bb6Var.d;
                if (bb6Var.s == null) {
                    if (vy0Var2 == null && eVar != null && eVar.getSimpleActionBar() != null) {
                        uz5 K = uz5.K(eVar, imageView);
                        if (!bb6Var.y && bb6Var.H) {
                            z = true;
                        } else {
                            z = false;
                        }
                        K.l(2131232126, jh6.M0(2131751294, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                bb6 bb6Var2 = bb6Var;
                                switch (b) {
                                    case 0:
                                        bb6Var2.r.a();
                                        return;
                                    case 1:
                                        bb6Var2.g();
                                        return;
                                    default:
                                        bb6Var2.d();
                                        return;
                                }
                            }
                        }, z);
                        K.b(2131232330, jh6.M0(2131750427, null), new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                bb6 bb6Var2 = bb6Var;
                                switch (b) {
                                    case 0:
                                        bb6Var2.r.a();
                                        return;
                                    case 1:
                                        bb6Var2.g();
                                        return;
                                    default:
                                        bb6Var2.d();
                                        return;
                                }
                            }
                        }, false);
                        K.m(2131232118, new Runnable() {
                            @Override
                            public final void run() {
                                byte b = r2;
                                bb6 bb6Var2 = bb6Var;
                                switch (b) {
                                    case 0:
                                        bb6Var2.r.a();
                                        return;
                                    case 1:
                                        bb6Var2.g();
                                        return;
                                    default:
                                        bb6Var2.d();
                                        return;
                                }
                            }
                        }, jh6.M0(2131745678, null), !bb6Var.G, true);
                        K.Y(5);
                        eVar.showSimpleMenu(imageView, K, true, -am.M(8.0f), am.M(8.0f));
                        return;
                    }
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!bb6Var.y && bb6Var.H) {
                        c8 c8Var2 = new c8(context2, true, false);
                        c8Var2.k(jh6.M0(2131751294, null), 2131232126, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, b1f.o(-1, 48));
                        c8Var2.setOnClickListener(new ta6(bb6Var, (byte) 0));
                    }
                    c8 c8Var3 = new c8(context2, true, false);
                    c8Var3.k(jh6.M0(2131750427, null), 2131232330, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, b1f.o(-1, 48));
                    c8Var3.setOnClickListener(new ta6(bb6Var, (byte) 1));
                    if (!bb6Var.G) {
                        c8 c8Var4 = new c8(context2, false, true);
                        c8Var4.k(jh6.M0(2131745678, null), 2131232118, null);
                        int i7 = jwb.p7;
                        c8Var4.d(jwb.x0(null, i7, false), jwb.x0(null, i7, false));
                        c8Var4.setOnClickListener(new ta6(bb6Var, (byte) 2));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, b1f.o(-1, 48));
                    }
                    if (vy0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = vy0Var2.c;
                    }
                    if (frameLayout != null) {
                        bb6.a(frameLayout2, frameLayout, fArr);
                        float f4 = fArr[1];
                        k91 k91Var = new k91(bb6Var, context2, frameLayout, (byte) 12);
                        ib ibVar = new ib(k91Var, (byte) 5);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(ibVar);
                        frameLayout.addView(k91Var, b1f.c(-1.0f, -1));
                        k91Var.setAlpha(0.0f);
                        k91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        bb6Var.s = o8Var;
                        o8Var.setOnDismissListener(new kh4(bb6Var, k91Var, frameLayout, ibVar, (byte) 1));
                        bb6Var.s.setOutsideTouchable(true);
                        bb6Var.s.setFocusable(true);
                        bb6Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        bb6Var.s.setAnimationStyle(2131755192);
                        bb6Var.s.setInputMethodMode(2);
                        bb6Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new ua6(bb6Var, (byte) 0));
                        if (am.R1()) {
                            f4 += frameLayout.getPaddingTop();
                            f = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = 0.0f;
                        }
                        bb6Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - am.M(16.0f)) + f), (int) (frameLayout.getY() + f4 + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                wm6 wm6Var = (wm6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                uz5 K2 = uz5.K(wm6Var.w, wm6Var.a);
                K2.b(2131232192, jh6.M0(2131745129, null), new tb5(wm6Var, str, str2, str3, (byte) 19), false);
                K2.Y(5);
                K2.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                pea peaVar = (pea) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    peaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                ukb ukbVar = (ukb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                zd8 zd8Var = ((ud8) this.c).x;
                ud8 ud8Var = zd8Var.T0;
                if (ud8Var != null) {
                    ud8Var.a();
                }
                storyItem.dialogId = zd8Var.b1;
                storyItem.messageId = storyItem.id;
                ca7 ca7Var2 = new ca7(zd8Var.c2, storyItem);
                ca7Var2.r0(false);
                ukbVar.L(new nc7(chat.id, ca7Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) this.c).V2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (ut1) this.b);
                return;
            case 16:
                c29 c29Var = (c29) this.c;
                f5b f5bVar = (f5b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                pkc pkcVar = (pkc) this.b;
                ArrayList i8 = f5bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == c29Var.h1) {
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
                    ArrayList arrayList4 = f5bVar.l;
                    arrayList4.removeAll(i8);
                    if (f5bVar.e && !f5bVar.c) {
                        Collections.sort(arrayList4, new ama((byte) 6));
                    }
                    arrayList4.addAll(0, i8);
                    ru7.f(f5bVar.a).k(234, Long.valueOf(f5bVar.b), f5bVar);
                    f5bVar.q();
                    c29Var.dismiss();
                    ((m41) pkcVar.run()).I(2131624056, jh6.a0(null, null, 2131749983, d3b.p1(savedStarGift2.gift)), jh6.a0(null, null, 2131749984, d3b.p1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 17:
                uz5 J = uz5.J(((jj5) this.c).c, (ewb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(am.M(12.0f), am.M(-32.0f));
                ((y0) this.d).a(J);
                return;
            case 18:
                ((VideoAds) this.c).lambda$show$7((uz5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 19:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (ewb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = jh6.M0(2131742708, null);
                alertDialog$Builder.a.U = jh6.M0(2131742709, null);
                alertDialog$Builder.g(jh6.M0(2131752564, null), null);
                alertDialog$Builder.j(jh6.M0(2131751557, null), new n4a((xvc) this.e, (vy0) this.b, (byte) 26));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                l61 l61Var2 = (l61) this.c;
                l61Var2.setLoading(true);
                ((xkc) this.d).a(new wxc(l61Var2, (vy0) this.e, (ewb) this.b, (byte) 1));
                return;
            case 21:
                x1d x1dVar = (x1d) this.c;
                ewb ewbVar2 = (ewb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                ewb ewbVar3 = x1dVar.a;
                if (!TextUtils.isEmpty(x1dVar.s) && x1dVar.r != null) {
                    ce[] ceVarArr = new ce[1];
                    LinearLayout linearLayout = new LinearLayout(x1dVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(am.M(18.0f), 0, am.M(18.0f), 0);
                    TLRPC.User user = x1dVar.r;
                    if (user != null) {
                        String l = rjc.l(user);
                        f3 = 12.0f;
                        f2 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(x1dVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                        lf0 lf0Var = new lf0(x1dVar.getContext());
                        lf0Var.setRoundRadius(am.M(15.0f));
                        zc0 zc0Var = new zc0((ewb) null);
                        zc0Var.q(x1dVar.r);
                        lf0Var.g(x1dVar.r, zc0Var);
                        linearLayout2.addView(lf0Var, b1f.r(30, 30, 16));
                        TextView textView = new TextView(x1dVar.getContext());
                        int i10 = jwb.G6;
                        hxb.X(textView, i10, ewbVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(jh6.a0(null, null, 2131742441, l));
                        textView.setTypeface(am.o());
                        textView.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                        linearLayout2.addView(textView, b1f.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, b1f.r(-1, -2, 55));
                        hc6 hc6Var = new hc6(x1dVar.getContext(), null);
                        hxb.X(hc6Var, i10, ewbVar2);
                        hxb.G(hc6Var, jwb.Xc, ewbVar2);
                        hc6Var.setTextSize(1, 16.0f);
                        hc6Var.setPadding(am.M(4.0f), 0, am.M(4.0f), 0);
                        hc6Var.setText(am.Q2(jh6.a0(null, null, 2131742769, rjc.r(x1dVar.r)), -1, 0, new xvc(ceVarArr, runnable, (byte) 21), null));
                        linearLayout.addView(hc6Var, b1f.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f2 = 4.0f;
                        f3 = 12.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(x1dVar.getContext());
                    frameLayout3.setPadding(am.M(f2), 0, am.M(f2), 0);
                    TextView textView2 = new TextView(x1dVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    hxb.X(textView2, jwb.G6, ewbVar2);
                    textView2.setText(n1d.b0(x1dVar.s));
                    textView2.setPadding(am.M(10.0f), am.M(f3), am.M(10.0f), am.M(f3));
                    textView2.setTypeface(am.q1("fonts/rmono.ttf"));
                    int i11 = jwb.a7;
                    int w0 = jwb.w0(i11, ewbVar3);
                    int w02 = jwb.w0(i11, ewbVar3);
                    int i12 = jwb.i6;
                    pg0 Z = jwb.Z(w0, jwb.v(w02, jwb.w0(i12, ewbVar3)), 10, 10);
                    dxb M = hxb.M(i11);
                    dxb p = hxb.p(i11, i12);
                    textView2.setBackground(Z);
                    hxb.j(textView2, Z, M, p, ewbVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, b1f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, b1f.t(-1, -2, 55, 0, 14, 0, 0));
                    n7f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new n15(x1dVar, ceVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, ewbVar2, x1dVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(jh6.M0(2131747489, null), null);
                    ceVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                l61 l61Var3 = (l61) this.c;
                yn9 yn9Var = (yn9) this.d;
                yq7 yq7Var = (yq7) this.e;
                ewb ewbVar4 = (ewb) this.b;
                if (!l61Var3.R) {
                    l61Var3.setLoading(true);
                    yn9Var.a(new xs7(l61Var3, yq7Var, ewbVar4, (byte) 19));
                    return;
                }
                return;
        }
    }

    public vg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
