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
public final class kg implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public kg(y70 y70Var, Context context, int i, hvb hvbVar, x70 x70Var) {
        this.a = (byte) 3;
        this.c = y70Var;
        this.d = context;
        this.e = hvbVar;
        this.b = x70Var;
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
                m19 m19Var = (m19) this.e;
                m19Var.a.n0(((bj) this.c).getValue() + 1, (((cj) this.d).getValue() + 1) * 60, m19Var.b);
                ((ly0) ((ghd) this.b).a).w0.run();
                return;
            case 1:
                ((pj) this.e).y(((int[]) this.c)[((yi) this.d).getValue()], 0, true);
                ((ly0) ((ghd) this.b).a).w0.run();
                return;
            case 2:
                ((pj) this.e).y(((int[]) this.c)[((ej) this.d).getValue()] * 60, 0, true);
                ((ly0) ((ghd) this.b).a).w0.run();
                return;
            case 3:
                ((y70) this.c).m();
                rj.k((Context) this.d, (hvb) this.e, new m0((x70) this.b, (byte) 26));
                return;
            case 4:
                ((bw1) this.d).Y9((e97) this.e, false, false);
                l11.t(((lp0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, kh7.s1(nic.t0).n4.L2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                b61 b61Var = (b61) this.b;
                strArr[0] = ((mu0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    lu0 lu0Var = (lu0) obj;
                    lu0Var.b.a(TextUtils.equals(lu0Var.a, strArr[0]), true);
                }
                if (strArr[0] != null) {
                    z = true;
                }
                b61Var.setEnabled(z);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                gv0 gv0Var = (gv0) this.d;
                String[] strArr2 = (String[]) this.e;
                ly0 ly0Var = (ly0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    gv0Var.a(strArr2[0]);
                }
                ly0Var.dismiss();
                return;
            case 7:
                ny5 I = ny5.I(((ly0) this.c).c, (hvb) this.d, (ImageView) this.e);
                I.b(2131231849, ag6.M0(2131749223, null), (eu) this.b, false);
                I.p0 = true;
                I.d0(0.0f, -pl.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                fa7 fa7Var = (fa7) this.e;
                eb7 eb7Var = (eb7) this.b;
                int i3 = ChatActivityEnterView.Y7;
                chatActivityEnterView.o7 = !chatActivityEnterView.o7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((e97) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.o7;
                }
                fa7Var.a(!chatActivityEnterView.o7, true);
                if (!arrayList2.isEmpty()) {
                    eb7Var.d((e97) arrayList2.get(0));
                }
                eb7Var.n(!chatActivityEnterView.o7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                z87 z87Var = (z87) this.d;
                e97 e97Var = (e97) this.e;
                eb7 eb7Var2 = (eb7) this.b;
                int i5 = ChatActivityEnterView.Y7;
                if (z87Var != null) {
                    ArrayList arrayList3 = z87Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((e97) obj2).k.invert_media = chatActivityEnterView2.o7;
                    }
                    z87Var.a();
                } else {
                    e97Var.k.invert_media = chatActivityEnterView2.o7;
                }
                chatActivityEnterView2.v0();
                eb7Var2.f(true);
                chatActivityEnterView2.o7 = false;
                return;
            case 10:
                w22 w22Var = (w22) this.c;
                Context context = (Context) this.d;
                b8 b8Var = (b8) this.e;
                hvb hvbVar = (hvb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    t6b.k1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new gg2(w22Var, b8Var, (byte) 9), hvbVar);
                    return;
                }
                return;
            case 11:
                r96 r96Var = (r96) this.c;
                Context context2 = (Context) this.d;
                ly0 ly0Var2 = (ly0) this.e;
                e eVar = (e) this.b;
                float[] fArr = r96Var.J;
                FrameLayout frameLayout2 = r96Var.n;
                if (r96Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!r96Var.y && r96Var.H) {
                        b8 b8Var2 = new b8(context2, true, false);
                        b8Var2.j(ag6.M0(2131751292, null), 2131232124, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var2, j0f.o(-1, 48));
                        b8Var2.setOnClickListener(new l96(r96Var, (byte) 1));
                    }
                    b8 b8Var3 = new b8(context2, true, false);
                    b8Var3.j(ag6.M0(2131750425, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var3, j0f.o(-1, 48));
                    b8Var3.setOnClickListener(new l96(r96Var, (byte) 2));
                    if (!r96Var.G) {
                        b8 b8Var4 = new b8(context2, false, true);
                        b8Var4.j(ag6.M0(2131745694, null), 2131232116, null);
                        int i7 = lvb.p7;
                        b8Var4.d(lvb.w0(null, i7, false), lvb.w0(null, i7, false));
                        b8Var4.setOnClickListener(new l96(r96Var, (byte) 3));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(b8Var4, j0f.o(-1, 48));
                    }
                    if (ly0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = ly0Var2.c;
                    }
                    if (frameLayout != null) {
                        r96.a(frameLayout2, frameLayout, fArr);
                        float f5 = fArr[1];
                        z81 z81Var = new z81(r96Var, context2, frameLayout, (byte) 12);
                        gb gbVar = new gb(z81Var, (byte) 6);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        frameLayout.addView(z81Var, j0f.c(-1.0f, -1));
                        z81Var.setAlpha(0.0f);
                        z81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        n8 n8Var = new n8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        r96Var.s = n8Var;
                        n8Var.setOnDismissListener(new dh4(r96Var, z81Var, frameLayout, gbVar, (byte) 1));
                        r96Var.s.setOutsideTouchable(true);
                        r96Var.s.setFocusable(true);
                        r96Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        r96Var.s.setAnimationStyle(2131755192);
                        r96Var.s.setInputMethodMode(2);
                        r96Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new k96(r96Var, (byte) 2));
                        if (pl.Q1()) {
                            f = f5 + frameLayout.getPaddingTop();
                            f2 = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = f5;
                            f2 = 0.0f;
                        }
                        r96Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - pl.M(16.0f)) + f2), (int) (frameLayout.getY() + f + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ml6 ml6Var = (ml6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                ny5 K = ny5.K(ml6Var.w, ml6Var.a);
                K.b(2131232190, ag6.M0(2131745151, null), new ia5(ml6Var, str, str2, str3, (byte) 19), false);
                K.Y(5);
                K.c0();
                return;
            case 13:
                String str4 = (String) this.c;
                HashSet hashSet = (HashSet) this.e;
                rda rdaVar = (rda) this.b;
                if (!TextUtils.equals(str4, (String) this.d)) {
                    if (!hashSet.remove(str4)) {
                        hashSet.add(str4);
                    }
                    rdaVar.run();
                    return;
                }
                return;
            case 14:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                ujb ujbVar = (ujb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                wc8 wc8Var = ((rc8) this.c).x;
                rc8 rc8Var = wc8Var.n1;
                if (rc8Var != null) {
                    rc8Var.a();
                }
                storyItem.dialogId = wc8Var.v1;
                storyItem.messageId = storyItem.id;
                e97 e97Var2 = new e97(wc8Var.w2, storyItem);
                e97Var2.r0(false);
                ujbVar.L(new nb7(chat.id, e97Var2, false));
                return;
            case 15:
                RectF rectF = ProfileActivity.a7;
                ((ProfileActivity) this.c).K2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (ot1) this.b);
                return;
            case 16:
                v09 v09Var = (v09) this.c;
                f4b f4bVar = (f4b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                xjc xjcVar = (xjc) this.b;
                ArrayList i8 = f4bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == v09Var.h1) {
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
                    ArrayList arrayList4 = f4bVar.l;
                    arrayList4.removeAll(i8);
                    if (f4bVar.e && !f4bVar.c) {
                        Collections.sort(arrayList4, new kua((byte) 3));
                    }
                    arrayList4.addAll(0, i8);
                    rt7.f(f4bVar.a).k(234, Long.valueOf(f4bVar.b), f4bVar);
                    f4bVar.q();
                    v09Var.dismiss();
                    ((c41) xjcVar.run()).I(2131624055, ag6.a0(null, null, 2131749981, d2b.o1(savedStarGift2.gift)), ag6.a0(null, null, 2131749982, d2b.o1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 17:
                ny5 J = ny5.J(((ai5) this.c).c, (hvb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(pl.M(12.0f), pl.M(-32.0f));
                ((y0) this.d).a(J);
                return;
            case 18:
                ((VideoAds) this.c).lambda$show$7((ny5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 19:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (hvb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = ag6.M0(2131742730, null);
                alertDialog$Builder.a.U = ag6.M0(2131742731, null);
                alertDialog$Builder.g(ag6.M0(2131752562, null), null);
                alertDialog$Builder.j(ag6.M0(2131751555, null), new q3a((ixc) this.e, (ly0) this.b, (byte) 25));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 20:
                b61 b61Var2 = (b61) this.c;
                b61Var2.setLoading(true);
                ((fkc) this.d).a(new exc(b61Var2, (ly0) this.e, (hvb) this.b, (byte) 1));
                return;
            case 21:
                g1d g1dVar = (g1d) this.c;
                hvb hvbVar2 = (hvb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                hvb hvbVar3 = g1dVar.a;
                if (!TextUtils.isEmpty(g1dVar.s) && g1dVar.r != null) {
                    qd[] qdVarArr = new qd[1];
                    LinearLayout linearLayout = new LinearLayout(g1dVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(pl.M(18.0f), 0, pl.M(18.0f), 0);
                    TLRPC.User user = g1dVar.r;
                    if (user != null) {
                        String l = bjc.l(user);
                        f4 = 12.0f;
                        f3 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(g1dVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                        bf0 bf0Var = new bf0(g1dVar.getContext());
                        bf0Var.setRoundRadius(pl.M(15.0f));
                        pc0 pc0Var = new pc0((hvb) null);
                        pc0Var.q(g1dVar.r);
                        bf0Var.g(g1dVar.r, pc0Var);
                        linearLayout2.addView(bf0Var, j0f.r(30, 30, 16));
                        TextView textView = new TextView(g1dVar.getContext());
                        int i10 = lvb.G6;
                        jwb.X(textView, i10, hvbVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(ag6.a0(null, null, 2131742463, l));
                        textView.setTypeface(pl.o());
                        textView.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                        linearLayout2.addView(textView, j0f.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, j0f.r(-1, -2, 55));
                        ya6 ya6Var = new ya6(g1dVar.getContext(), null);
                        jwb.X(ya6Var, i10, hvbVar2);
                        jwb.G(ya6Var, lvb.Xc, hvbVar2);
                        ya6Var.setTextSize(1, 16.0f);
                        ya6Var.setPadding(pl.M(4.0f), 0, pl.M(4.0f), 0);
                        ya6Var.setText(pl.P2(ag6.a0(null, null, 2131742791, bjc.r(g1dVar.r)), -1, 0, new ixc(qdVarArr, runnable, (byte) 11), null));
                        linearLayout.addView(ya6Var, j0f.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 4.0f;
                        f4 = 12.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(g1dVar.getContext());
                    frameLayout3.setPadding(pl.M(f3), 0, pl.M(f3), 0);
                    TextView textView2 = new TextView(g1dVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    jwb.X(textView2, lvb.G6, hvbVar2);
                    textView2.setText(w0d.a0(g1dVar.s));
                    textView2.setPadding(pl.M(10.0f), pl.M(f4), pl.M(10.0f), pl.M(f4));
                    textView2.setTypeface(pl.p1("fonts/rmono.ttf"));
                    int i11 = lvb.a7;
                    int v0 = lvb.v0(i11, hvbVar3);
                    int v02 = lvb.v0(i11, hvbVar3);
                    int i12 = lvb.i6;
                    fg0 Z = lvb.Z(v0, lvb.v(v02, lvb.v0(i12, hvbVar3)), 10, 10);
                    fwb M = jwb.M(i11);
                    fwb p = jwb.p(i11, i12);
                    textView2.setBackground(Z);
                    jwb.j(textView2, Z, M, p, hvbVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, j0f.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, j0f.t(-1, -2, 55, 0, 14, 0, 0));
                    x6f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new d05(g1dVar, qdVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, hvbVar2, g1dVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(ag6.M0(2131747505, null), null);
                    qdVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                b61 b61Var3 = (b61) this.c;
                xx9 xx9Var = (xx9) this.d;
                xp7 xp7Var = (xp7) this.e;
                hvb hvbVar4 = (hvb) this.b;
                if (!b61Var3.R) {
                    b61Var3.setLoading(true);
                    xx9Var.a(new xr7(b61Var3, xp7Var, hvbVar4, (byte) 19));
                    return;
                }
                return;
        }
    }

    public kg(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
