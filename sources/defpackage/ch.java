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
public final class ch implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ch(a80 a80Var, Context context, int i, wqb wqbVar, z70 z70Var) {
        this.a = (byte) 3;
        this.c = a80Var;
        this.d = context;
        this.e = wqbVar;
        this.b = z70Var;
    }

    @Override
    public final void onClick(View view) {
        FrameLayout frameLayout;
        float f;
        float f2;
        TL_stars.SavedStarGift savedStarGift;
        float f3;
        int i = -1;
        boolean z = false;
        switch (this.a) {
            case 0:
                kx8 kx8Var = (kx8) this.e;
                kx8Var.a.n0(((tj) this.c).getValue() + 1, (((uj) this.d).getValue() + 1) * 60, kx8Var.b);
                ((my0) ((jcd) this.b).b).y0.run();
                return;
            case 1:
                ((hk) this.e).y(((int[]) this.c)[((qj) this.d).getValue()], 0, true);
                ((my0) ((jcd) this.b).b).y0.run();
                return;
            case 2:
                ((hk) this.e).y(((int[]) this.c)[((wj) this.d).getValue()] * 60, 0, true);
                ((my0) ((jcd) this.b).b).y0.run();
                return;
            case 3:
                ((a80) this.c).m();
                jk.k((Context) this.d, (wqb) this.e, new m0((z70) this.b, (byte) 27));
                return;
            case 4:
                ((zv1) this.d).Z9((s67) this.e, false, false);
                m11.t(((np0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, ye7.t1(aec.t0).m4.I2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                c61 c61Var = (c61) this.b;
                strArr[0] = ((nu0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    mu0 mu0Var = (mu0) obj;
                    mu0Var.b.a(TextUtils.equals(mu0Var.a, strArr[0]), true);
                }
                if (strArr[0] != null) {
                    z = true;
                }
                c61Var.setEnabled(z);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                hv0 hv0Var = (hv0) this.d;
                String[] strArr2 = (String[]) this.e;
                my0 my0Var = (my0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    hv0Var.a(strArr2[0]);
                }
                my0Var.dismiss();
                return;
            case 7:
                bw5 G = bw5.G(((my0) this.c).c, (wqb) this.d, (ImageView) this.e);
                G.b(2131231847, nd6.M0(2131749199, null), (ru) this.b, false);
                G.e0 = true;
                G.b0(0.0f, -hm.L(6.0f));
                G.s = (short) 0;
                G.a0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                s77 s77Var = (s77) this.e;
                r87 r87Var = (r87) this.b;
                int i3 = ChatActivityEnterView.f8;
                chatActivityEnterView.v7 = !chatActivityEnterView.v7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((s67) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.v7;
                }
                s77Var.a(!chatActivityEnterView.v7, true);
                if (!arrayList2.isEmpty()) {
                    r87Var.d((s67) arrayList2.get(0));
                }
                r87Var.n(!chatActivityEnterView.v7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                n67 n67Var = (n67) this.d;
                s67 s67Var = (s67) this.e;
                r87 r87Var2 = (r87) this.b;
                int i5 = ChatActivityEnterView.f8;
                if (n67Var != null) {
                    ArrayList arrayList3 = n67Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((s67) obj2).k.invert_media = chatActivityEnterView2.v7;
                    }
                    n67Var.a();
                } else {
                    s67Var.k.invert_media = chatActivityEnterView2.v7;
                }
                chatActivityEnterView2.w0();
                r87Var2.f(true);
                chatActivityEnterView2.v7 = false;
                return;
            case 10:
                o22 o22Var = (o22) this.c;
                Context context = (Context) this.d;
                a8 a8Var = (a8) this.e;
                wqb wqbVar = (wqb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = o22Var.d2;
                if (chatAttachAlertPhotoLayout != null) {
                    h2b.k1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new wf2(o22Var, a8Var, (byte) 11), wqbVar);
                    return;
                }
                return;
            case 11:
                g76 g76Var = (g76) this.c;
                Context context2 = (Context) this.d;
                my0 my0Var2 = (my0) this.e;
                e eVar = (e) this.b;
                float[] fArr = g76Var.J;
                FrameLayout frameLayout2 = g76Var.n;
                if (g76Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!g76Var.y && g76Var.H) {
                        a8 a8Var2 = new a8(context2, true, false);
                        a8Var2.j(nd6.M0(2131751268, null), 2131232122, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, dve.o(-1, 48));
                        a8Var2.setOnClickListener(new a76(g76Var, (byte) 1));
                    }
                    a8 a8Var3 = new a8(context2, true, false);
                    a8Var3.j(nd6.M0(2131750401, null), 2131232326, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, dve.o(-1, 48));
                    a8Var3.setOnClickListener(new a76(g76Var, (byte) 2));
                    if (!g76Var.G) {
                        a8 a8Var4 = new a8(context2, false, true);
                        a8Var4.j(nd6.M0(2131745718, null), 2131232114, null);
                        int i7 = brb.p7;
                        a8Var4.d(brb.w0(null, i7, false), brb.w0(null, i7, false));
                        a8Var4.setOnClickListener(new a76(g76Var, (byte) 3));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, dve.o(-1, 48));
                    }
                    if (my0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = my0Var2.c;
                    }
                    if (frameLayout != null) {
                        g76.a(frameLayout2, frameLayout, fArr);
                        float f4 = fArr[1];
                        b91 b91Var = new b91(g76Var, context2, frameLayout, (byte) 13);
                        gb gbVar = new gb(b91Var, (byte) 6);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        frameLayout.addView(b91Var, dve.c(-1.0f, -1));
                        b91Var.setAlpha(0.0f);
                        b91Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        g76Var.s = m8Var;
                        m8Var.setOnDismissListener(new df4(g76Var, b91Var, frameLayout, gbVar, (byte) 1));
                        g76Var.s.setOutsideTouchable(true);
                        g76Var.s.setFocusable(true);
                        g76Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        g76Var.s.setAnimationStyle(2131755192);
                        g76Var.s.setInputMethodMode(2);
                        g76Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new z66(g76Var, (byte) 2));
                        if (hm.O1()) {
                            f = f4 + frameLayout.getPaddingTop();
                            f2 = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = f4;
                            f2 = 0.0f;
                        }
                        g76Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - hm.L(16.0f)) + f2), (int) (frameLayout.getY() + f + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                bj6 bj6Var = (bj6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                bw5 I = bw5.I(bj6Var.w, bj6Var.a);
                I.b(2131232188, nd6.M0(2131745175, null), new y75(bj6Var, str, str2, str3, (byte) 19), false);
                I.W(5);
                I.a0();
                return;
            case 13:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                lfb lfbVar = (lfb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                x88 x88Var = ((r88) this.c).x;
                r88 r88Var = x88Var.j1;
                if (r88Var != null) {
                    r88Var.a();
                }
                storyItem.dialogId = x88Var.r1;
                storyItem.messageId = storyItem.id;
                s67 s67Var2 = new s67(x88Var.s2, storyItem);
                s67Var2.r0(false);
                lfbVar.L(new a97(chat.id, s67Var2, false));
                return;
            case 14:
                RectF rectF = ProfileActivity.e7;
                ((ProfileActivity) this.c).M2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (nt1) this.b);
                return;
            case 15:
                tw8 tw8Var = (tw8) this.c;
                vza vzaVar = (vza) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                jfc jfcVar = (jfc) this.b;
                ArrayList i8 = vzaVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == tw8Var.l1) {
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
                    ArrayList arrayList4 = vzaVar.l;
                    arrayList4.removeAll(i8);
                    if (vzaVar.e && !vzaVar.c) {
                        Collections.sort(arrayList4, new bqa((byte) 3));
                    }
                    arrayList4.addAll(0, i8);
                    op7.f(vzaVar.a).k(232, Long.valueOf(vzaVar.b), vzaVar);
                    vzaVar.p();
                    tw8Var.dismiss();
                    ((d41) jfcVar.run()).I(2131624055, nd6.a0(null, null, 2131749957, sxa.u1(savedStarGift2.gift)), nd6.a0(null, null, 2131749958, sxa.u1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 16:
                bw5 H = bw5.H(((kh9) this.c).c, (wqb) this.e, (ImageView) this.b, true);
                H.W(5);
                H.t = false;
                H.b0(hm.L(12.0f), hm.L(-32.0f));
                ((y0) this.d).a(H);
                return;
            case 17:
                ((VideoAds) this.c).lambda$show$7((bw5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 18:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (wqb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = nd6.M0(2131742757, null);
                alertDialog$Builder.a.U = nd6.M0(2131742758, null);
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.j(nd6.M0(2131751531, null), new sz9((xmc) this.e, (my0) this.b, (byte) 25));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 19:
                c61 c61Var2 = (c61) this.c;
                c61Var2.setLoading(true);
                ((rfc) this.d).a(new ksc(c61Var2, (my0) this.e, (wqb) this.b, (byte) 1));
                return;
            case 20:
                qwc qwcVar = (qwc) this.c;
                wqb wqbVar2 = (wqb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                wqb wqbVar3 = qwcVar.a;
                if (!TextUtils.isEmpty(qwcVar.s) && qwcVar.r != null) {
                    ie[] ieVarArr = new ie[1];
                    LinearLayout linearLayout = new LinearLayout(qwcVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(hm.L(18.0f), 0, hm.L(18.0f), 0);
                    TLRPC.User user = qwcVar.r;
                    if (user != null) {
                        String l = nec.l(user);
                        f3 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(qwcVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                        df0 df0Var = new df0(qwcVar.getContext());
                        df0Var.setRoundRadius(hm.L(15.0f));
                        rc0 rc0Var = new rc0((wqb) null);
                        rc0Var.q(qwcVar.r);
                        df0Var.g(qwcVar.r, rc0Var);
                        linearLayout2.addView(df0Var, dve.r(30, 30, 16));
                        TextView textView = new TextView(qwcVar.getContext());
                        int i10 = brb.G6;
                        asb.X(textView, i10, wqbVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(nd6.a0(null, null, 2131742563, l));
                        textView.setTypeface(hm.o());
                        textView.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                        linearLayout2.addView(textView, dve.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, dve.r(-1, -2, 55));
                        n86 n86Var = new n86(qwcVar.getContext(), null);
                        asb.X(n86Var, i10, wqbVar2);
                        asb.G(n86Var, brb.Xc, wqbVar2);
                        n86Var.setTextSize(1, 16.0f);
                        n86Var.setPadding(hm.L(4.0f), 0, hm.L(4.0f), 0);
                        n86Var.setText(hm.N2(nd6.a0(null, null, 2131742818, nec.r(qwcVar.r)), -1, 0, new xmc(ieVarArr, runnable, (byte) 26), null));
                        linearLayout.addView(n86Var, dve.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 4.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(qwcVar.getContext());
                    frameLayout3.setPadding(hm.L(f3), 0, hm.L(f3), 0);
                    TextView textView2 = new TextView(qwcVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    asb.X(textView2, brb.G6, wqbVar2);
                    textView2.setText(gwc.a0(qwcVar.s));
                    textView2.setPadding(hm.L(10.0f), hm.L(12.0f), hm.L(10.0f), hm.L(12.0f));
                    textView2.setTypeface(hm.n1("fonts/rmono.ttf"));
                    int i11 = brb.a7;
                    int v0 = brb.v0(i11, wqbVar3);
                    int v02 = brb.v0(i11, wqbVar3);
                    int i12 = brb.i6;
                    hg0 Z = brb.Z(v0, brb.v(v02, brb.v0(i12, wqbVar3)), 10, 10);
                    wrb M = asb.M(i11);
                    wrb p = asb.p(i11, i12);
                    textView2.setBackground(Z);
                    asb.j(textView2, Z, M, p, wqbVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, dve.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, dve.t(-1, -2, 55, 0, 14, 0, 0));
                    s1f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new ey4(qwcVar, ieVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, wqbVar2, qwcVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(nd6.M0(2131747526, null), null);
                    ieVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                c61 c61Var3 = (c61) this.c;
                xt9 xt9Var = (xt9) this.d;
                pn7 pn7Var = (pn7) this.e;
                wqb wqbVar4 = (wqb) this.b;
                if (!c61Var3.R) {
                    c61Var3.setLoading(true);
                    xt9Var.a(new e88(c61Var3, pn7Var, wqbVar4, (byte) 17));
                    return;
                }
                return;
        }
    }

    public ch(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = obj4;
    }
}
