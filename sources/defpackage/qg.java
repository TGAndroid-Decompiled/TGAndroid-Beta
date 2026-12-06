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
public final class qg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public qg(d80 d80Var, Context context, int i, nvb nvbVar, c80 c80Var) {
        this.a = (byte) 3;
        this.c = d80Var;
        this.d = context;
        this.e = nvbVar;
        this.b = c80Var;
    }

    @Override
    public final void onClick(View view) {
        FrameLayout frameLayout;
        float f;
        float f2;
        TL_stars.SavedStarGift savedStarGift;
        float f3;
        float f4;
        int i = -1;
        boolean z = false;
        switch (this.a) {
            case 0:
                v19 v19Var = (v19) this.e;
                v19Var.a.n0(((hj) this.c).getValue() + 1, (((ij) this.d).getValue() + 1) * 60, v19Var.b);
                ((qy0) ((in6) this.b).a).w0.run();
                return;
            case 1:
                ((vj) this.e).B(((int[]) this.c)[((ej) this.d).getValue()], 0, true);
                ((qy0) ((in6) this.b).a).w0.run();
                return;
            case 2:
                ((vj) this.e).B(((int[]) this.c)[((kj) this.d).getValue()] * 60, 0, true);
                ((qy0) ((in6) this.b).a).w0.run();
                return;
            case 3:
                ((d80) this.c).m();
                xj.k((Context) this.d, (nvb) this.e, new m0((c80) this.b, (byte) 25));
                return;
            case 4:
                ((gw1) this.d).Y9((k97) this.e, false, false);
                q11.t(((qp0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, qh7.s1(uic.t0).n4.L2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                g61 g61Var = (g61) this.b;
                strArr[0] = ((ru0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    qu0 qu0Var = (qu0) obj;
                    qu0Var.b.a(TextUtils.equals(qu0Var.a, strArr[0]), true);
                }
                if (strArr[0] != null) {
                    z = true;
                }
                g61Var.setEnabled(z);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                lv0 lv0Var = (lv0) this.d;
                String[] strArr2 = (String[]) this.e;
                qy0 qy0Var = (qy0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    lv0Var.a(strArr2[0]);
                }
                qy0Var.dismiss();
                return;
            case 7:
                sy5 I = sy5.I(((qy0) this.c).c, (nvb) this.d, (ImageView) this.e);
                I.b(2131231849, fg6.M0(2131749224, null), (ju) this.b, false);
                I.q0 = true;
                I.d0(0.0f, -ul.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                la7 la7Var = (la7) this.e;
                kb7 kb7Var = (kb7) this.b;
                int i3 = ChatActivityEnterView.W7;
                chatActivityEnterView.m7 = !chatActivityEnterView.m7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((k97) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.m7;
                }
                la7Var.a(!chatActivityEnterView.m7, true);
                if (!arrayList2.isEmpty()) {
                    kb7Var.d((k97) arrayList2.get(0));
                }
                kb7Var.n(!chatActivityEnterView.m7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                f97 f97Var = (f97) this.d;
                k97 k97Var = (k97) this.e;
                kb7 kb7Var2 = (kb7) this.b;
                int i5 = ChatActivityEnterView.W7;
                if (f97Var != null) {
                    ArrayList arrayList3 = f97Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((k97) obj2).k.invert_media = chatActivityEnterView2.m7;
                    }
                    f97Var.a();
                } else {
                    k97Var.k.invert_media = chatActivityEnterView2.m7;
                }
                chatActivityEnterView2.v0();
                kb7Var2.f(true);
                chatActivityEnterView2.m7 = false;
                return;
            case 10:
                b32 b32Var = (b32) this.c;
                Context context = (Context) this.d;
                c8 c8Var = (c8) this.e;
                nvb nvbVar = (nvb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    c7b.k1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new lg2(b32Var, c8Var, (byte) 9), nvbVar);
                    return;
                }
                return;
            case 11:
                w96 w96Var = (w96) this.c;
                Context context2 = (Context) this.d;
                qy0 qy0Var2 = (qy0) this.e;
                e eVar = (e) this.b;
                float[] fArr = w96Var.J;
                FrameLayout frameLayout2 = w96Var.n;
                if (w96Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!w96Var.y && w96Var.H) {
                        c8 c8Var2 = new c8(context2, true, false);
                        c8Var2.k(fg6.M0(2131751293, null), 2131232124, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var2, n0f.o(-1, 48));
                        c8Var2.setOnClickListener(new q96(w96Var, (byte) 1));
                    }
                    c8 c8Var3 = new c8(context2, true, false);
                    c8Var3.k(fg6.M0(2131750426, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var3, n0f.o(-1, 48));
                    c8Var3.setOnClickListener(new q96(w96Var, (byte) 2));
                    if (!w96Var.G) {
                        c8 c8Var4 = new c8(context2, false, true);
                        c8Var4.k(fg6.M0(2131745695, null), 2131232116, null);
                        int i7 = svb.p7;
                        c8Var4.d(svb.x0(null, i7, false), svb.x0(null, i7, false));
                        c8Var4.setOnClickListener(new q96(w96Var, (byte) 3));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(c8Var4, n0f.o(-1, 48));
                    }
                    if (qy0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = qy0Var2.c;
                    }
                    if (frameLayout != null) {
                        w96.a(frameLayout2, frameLayout, fArr);
                        float f5 = fArr[1];
                        e91 e91Var = new e91(w96Var, context2, frameLayout, (byte) 12);
                        ib ibVar = new ib(e91Var, (byte) 6);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(ibVar);
                        frameLayout.addView(e91Var, n0f.c(-1.0f, -1));
                        e91Var.setAlpha(0.0f);
                        e91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        o8 o8Var = new o8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        w96Var.s = o8Var;
                        o8Var.setOnDismissListener(new hh4(w96Var, e91Var, frameLayout, ibVar, (byte) 1));
                        w96Var.s.setOutsideTouchable(true);
                        w96Var.s.setFocusable(true);
                        w96Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        w96Var.s.setAnimationStyle(2131755192);
                        w96Var.s.setInputMethodMode(2);
                        w96Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new p96(w96Var, (byte) 2));
                        if (ul.Q1()) {
                            f = f5 + frameLayout.getPaddingTop();
                            f2 = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = f5;
                            f2 = 0.0f;
                        }
                        w96Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - ul.M(16.0f)) + f2), (int) (frameLayout.getY() + f + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                rl6 rl6Var = (rl6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                sy5 K = sy5.K(rl6Var.w, rl6Var.a);
                K.b(2131232190, fg6.M0(2131745152, null), new oa5(rl6Var, str, str2, str3, (byte) 19), false);
                K.Y(5);
                K.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                cea ceaVar = (cea) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    ceaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                dkb dkbVar = (dkb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                dd8 dd8Var = ((yc8) this.c).x;
                yc8 yc8Var = dd8Var.T0;
                if (yc8Var != null) {
                    yc8Var.a();
                }
                storyItem.dialogId = dd8Var.b1;
                storyItem.messageId = storyItem.id;
                k97 k97Var2 = new k97(dd8Var.c2, storyItem);
                k97Var2.r0(false);
                dkbVar.L(new tb7(chat.id, k97Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.s7;
                ((ProfileActivity) this.c).U2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (tt1) this.b);
                return;
            case 16:
                e19 e19Var = (e19) this.c;
                o4b o4bVar = (o4b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                ekc ekcVar = (ekc) this.b;
                ArrayList i8 = o4bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == e19Var.h1) {
                            savedStarGift = (TL_stars.SavedStarGift) i8.get(i9);
                            i = i9;
                        } else {
                            i9++;
                        }
                    } else {
                        savedStarGift = null;
                    }
                }
                if (savedStarGift != null) {
                    savedStarGift.pinned_to_top = false;
                    i8.set(i, savedStarGift2);
                    savedStarGift2.pinned_to_top = true;
                    ArrayList arrayList4 = o4bVar.l;
                    arrayList4.removeAll(i8);
                    if (o4bVar.e && !o4bVar.c) {
                        Collections.sort(arrayList4, new ena((byte) 4));
                    }
                    arrayList4.addAll(0, i8);
                    yt7.f(o4bVar.a).k(234, Long.valueOf(o4bVar.b), o4bVar);
                    o4bVar.q();
                    e19Var.dismiss();
                    ((h41) ekcVar.run()).I(2131624056, fg6.a0(null, null, 2131749982, m2b.o1(savedStarGift2.gift)), fg6.a0(null, null, 2131749983, m2b.o1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 17:
                sy5 J = sy5.J(((gi5) this.c).c, (nvb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(ul.M(12.0f), ul.M(-32.0f));
                ((y0) this.d).a(J);
                return;
            case 18:
                ((VideoAds) this.c).lambda$show$7((sy5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 19:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (nvb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = fg6.M0(2131742731, null);
                alertDialog$Builder.a.U = fg6.M0(2131742732, null);
                alertDialog$Builder.g(fg6.M0(2131752563, null), null);
                alertDialog$Builder.j(fg6.M0(2131751556, null), new b7a((pxc) this.e, (qy0) this.b, (byte) 25));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                g61 g61Var2 = (g61) this.c;
                g61Var2.setLoading(true);
                ((mkc) this.d).a(new lxc(g61Var2, (qy0) this.e, (nvb) this.b, (byte) 1));
                return;
            case 21:
                n1d n1dVar = (n1d) this.c;
                nvb nvbVar2 = (nvb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                nvb nvbVar3 = n1dVar.a;
                if (!TextUtils.isEmpty(n1dVar.s) && n1dVar.r != null) {
                    wd[] wdVarArr = new wd[1];
                    LinearLayout linearLayout = new LinearLayout(n1dVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(ul.M(18.0f), 0, ul.M(18.0f), 0);
                    TLRPC.User user = n1dVar.r;
                    if (user != null) {
                        String l = ijc.l(user);
                        f4 = 12.0f;
                        f3 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(n1dVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                        gf0 gf0Var = new gf0(n1dVar.getContext());
                        gf0Var.setRoundRadius(ul.M(15.0f));
                        uc0 uc0Var = new uc0((nvb) null);
                        uc0Var.q(n1dVar.r);
                        gf0Var.g(n1dVar.r, uc0Var);
                        linearLayout2.addView(gf0Var, n0f.r(30, 30, 16));
                        TextView textView = new TextView(n1dVar.getContext());
                        int i10 = svb.G6;
                        qwb.X(textView, i10, nvbVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(fg6.a0(null, null, 2131742464, l));
                        textView.setTypeface(ul.o());
                        textView.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                        linearLayout2.addView(textView, n0f.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, n0f.r(-1, -2, 55));
                        db6 db6Var = new db6(n1dVar.getContext(), null);
                        qwb.X(db6Var, i10, nvbVar2);
                        qwb.G(db6Var, svb.Xc, nvbVar2);
                        db6Var.setTextSize(1, 16.0f);
                        db6Var.setPadding(ul.M(4.0f), 0, ul.M(4.0f), 0);
                        db6Var.setText(ul.P2(fg6.a0(null, null, 2131742792, ijc.r(n1dVar.r)), -1, 0, new pxc(wdVarArr, runnable, (byte) 11), null));
                        linearLayout.addView(db6Var, n0f.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 4.0f;
                        f4 = 12.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(n1dVar.getContext());
                    frameLayout3.setPadding(ul.M(f3), 0, ul.M(f3), 0);
                    TextView textView2 = new TextView(n1dVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    qwb.X(textView2, svb.G6, nvbVar2);
                    textView2.setText(d1d.a0(n1dVar.s));
                    textView2.setPadding(ul.M(10.0f), ul.M(f4), ul.M(10.0f), ul.M(f4));
                    textView2.setTypeface(ul.p1("fonts/rmono.ttf"));
                    int i11 = svb.a7;
                    int w0 = svb.w0(i11, nvbVar3);
                    int w02 = svb.w0(i11, nvbVar3);
                    int i12 = svb.i6;
                    kg0 Z = svb.Z(w0, svb.v(w02, svb.w0(i12, nvbVar3)), 10, 10);
                    mwb M = qwb.M(i11);
                    mwb p = qwb.p(i11, i12);
                    textView2.setBackground(Z);
                    qwb.j(textView2, Z, M, p, nvbVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, n0f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, n0f.t(-1, -2, 55, 0, 14, 0, 0));
                    b7f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new j05(n1dVar, wdVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, nvbVar2, n1dVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(fg6.M0(2131747506, null), null);
                    wdVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                g61 g61Var3 = (g61) this.c;
                iy9 iy9Var = (iy9) this.d;
                dq7 dq7Var = (dq7) this.e;
                nvb nvbVar4 = (nvb) this.b;
                if (!g61Var3.R) {
                    g61Var3.setLoading(true);
                    iy9Var.a(new ds7(g61Var3, dq7Var, nvbVar4, (byte) 19));
                    return;
                }
                return;
        }
    }

    public qg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
