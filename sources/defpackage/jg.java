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

    public jg(x70 x70Var, Context context, int i, rtb rtbVar, w70 w70Var) {
        this.a = (byte) 3;
        this.c = x70Var;
        this.d = context;
        this.e = rtbVar;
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
                d09 d09Var = (d09) this.e;
                d09Var.a.n0(((aj) this.c).getValue() + 1, (((bj) this.d).getValue() + 1) * 60, d09Var.b);
                ((ky0) ((rfd) this.b).a).w0.run();
                return;
            case 1:
                ((oj) this.e).y(((int[]) this.c)[((xi) this.d).getValue()], 0, true);
                ((ky0) ((rfd) this.b).a).w0.run();
                return;
            case 2:
                ((oj) this.e).y(((int[]) this.c)[((dj) this.d).getValue()] * 60, 0, true);
                ((ky0) ((rfd) this.b).a).w0.run();
                return;
            case 3:
                ((x70) this.c).m();
                qj.k((Context) this.d, (rtb) this.e, new m0((w70) this.b, (byte) 26));
                return;
            case 4:
                ((bw1) this.d).Y9((s87) this.e, false, false);
                k11.t(((kp0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, yg7.s1(xgc.t0).l4.K2.f, false, false);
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
                by5 I = by5.I(((ky0) this.c).c, (rtb) this.d, (ImageView) this.e);
                I.b(2131231849, of6.M0(2131749223, null), (du) this.b, false);
                I.j0 = true;
                I.d0(0.0f, -ol.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                t97 t97Var = (t97) this.e;
                sa7 sa7Var = (sa7) this.b;
                int i3 = ChatActivityEnterView.Y7;
                chatActivityEnterView.o7 = !chatActivityEnterView.o7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((s87) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.o7;
                }
                t97Var.a(!chatActivityEnterView.o7, true);
                if (!arrayList2.isEmpty()) {
                    sa7Var.d((s87) arrayList2.get(0));
                }
                sa7Var.n(!chatActivityEnterView.o7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                n87 n87Var = (n87) this.d;
                s87 s87Var = (s87) this.e;
                sa7 sa7Var2 = (sa7) this.b;
                int i5 = ChatActivityEnterView.Y7;
                if (n87Var != null) {
                    ArrayList arrayList3 = n87Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((s87) obj2).k.invert_media = chatActivityEnterView2.o7;
                    }
                    n87Var.a();
                } else {
                    s87Var.k.invert_media = chatActivityEnterView2.o7;
                }
                chatActivityEnterView2.w0();
                sa7Var2.f(true);
                chatActivityEnterView2.o7 = false;
                return;
            case 10:
                w22 w22Var = (w22) this.c;
                Context context = (Context) this.d;
                a8 a8Var = (a8) this.e;
                rtb rtbVar = (rtb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var.p1;
                if (chatAttachAlertPhotoLayout != null) {
                    e5b.k1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new gg2(w22Var, a8Var, (byte) 9), rtbVar);
                    return;
                }
                return;
            case 11:
                f96 f96Var = (f96) this.c;
                Context context2 = (Context) this.d;
                ky0 ky0Var2 = (ky0) this.e;
                e eVar = (e) this.b;
                float[] fArr = f96Var.J;
                FrameLayout frameLayout2 = f96Var.n;
                if (f96Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!f96Var.y && f96Var.H) {
                        a8 a8Var2 = new a8(context2, true, false);
                        a8Var2.j(of6.M0(2131751292, null), 2131232124, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, sye.o(-1, 48));
                        a8Var2.setOnClickListener(new z86(f96Var, (byte) 1));
                    }
                    a8 a8Var3 = new a8(context2, true, false);
                    a8Var3.j(of6.M0(2131750425, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, sye.o(-1, 48));
                    a8Var3.setOnClickListener(new z86(f96Var, (byte) 2));
                    if (!f96Var.G) {
                        a8 a8Var4 = new a8(context2, false, true);
                        a8Var4.j(of6.M0(2131745737, null), 2131232116, null);
                        int i7 = wtb.p7;
                        a8Var4.d(wtb.w0(null, i7, false), wtb.w0(null, i7, false));
                        a8Var4.setOnClickListener(new z86(f96Var, (byte) 3));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, sye.o(-1, 48));
                    }
                    if (ky0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = ky0Var2.c;
                    }
                    if (frameLayout != null) {
                        f96.a(frameLayout2, frameLayout, fArr);
                        float f5 = fArr[1];
                        y81 y81Var = new y81(f96Var, context2, frameLayout, (byte) 12);
                        gb gbVar = new gb(y81Var, (byte) 6);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(gbVar);
                        frameLayout.addView(y81Var, sye.c(-1.0f, -1));
                        y81Var.setAlpha(0.0f);
                        y81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        f96Var.s = m8Var;
                        m8Var.setOnDismissListener(new sg4(f96Var, y81Var, frameLayout, gbVar, (byte) 1));
                        f96Var.s.setOutsideTouchable(true);
                        f96Var.s.setFocusable(true);
                        f96Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        f96Var.s.setAnimationStyle(2131755192);
                        f96Var.s.setInputMethodMode(2);
                        f96Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new y86(f96Var, (byte) 2));
                        if (ol.P1()) {
                            f = f5 + frameLayout.getPaddingTop();
                            f2 = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = f5;
                            f2 = 0.0f;
                        }
                        f96Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - ol.M(16.0f)) + f2), (int) (frameLayout.getY() + f + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                zk6 zk6Var = (zk6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                by5 K = by5.K(zk6Var.w, zk6Var.a);
                K.b(2131232190, of6.M0(2131745194, null), new y95(zk6Var, str, str2, str3, (byte) 19), false);
                K.Y(5);
                K.c0();
                return;
            case 13:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                gib gibVar = (gib) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                nb8 nb8Var = ((hb8) this.c).x;
                hb8 hb8Var = nb8Var.n1;
                if (hb8Var != null) {
                    hb8Var.a();
                }
                storyItem.dialogId = nb8Var.v1;
                storyItem.messageId = storyItem.id;
                s87 s87Var2 = new s87(nb8Var.w2, storyItem);
                s87Var2.r0(false);
                gibVar.L(new bb7(chat.id, s87Var2, false));
                return;
            case 14:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) this.c).K2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (ot1) this.b);
                return;
            case 15:
                mz8 mz8Var = (mz8) this.c;
                s2b s2bVar = (s2b) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                hic hicVar = (hic) this.b;
                ArrayList i8 = s2bVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == mz8Var.h1) {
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
                    ArrayList arrayList4 = s2bVar.l;
                    arrayList4.removeAll(i8);
                    if (s2bVar.e && !s2bVar.c) {
                        Collections.sort(arrayList4, new xsa((byte) 3));
                    }
                    arrayList4.addAll(0, i8);
                    ds7.f(s2bVar.a).k(232, Long.valueOf(s2bVar.b), s2bVar);
                    s2bVar.p();
                    mz8Var.dismiss();
                    ((b41) hicVar.run()).I(2131624055, of6.a0(null, null, 2131749981, p0b.o1(savedStarGift2.gift)), of6.a0(null, null, 2131749982, p0b.o1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 16:
                by5 J = by5.J(((qh5) this.c).c, (rtb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(ol.M(12.0f), ol.M(-32.0f));
                ((y0) this.d).a(J);
                return;
            case 17:
                ((VideoAds) this.c).lambda$show$7((by5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 18:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (rtb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = of6.M0(2131742775, null);
                alertDialog$Builder.a.U = of6.M0(2131742776, null);
                alertDialog$Builder.g(of6.M0(2131752562, null), null);
                alertDialog$Builder.j(of6.M0(2131751555, null), new j2a((imc) this.e, (ky0) this.b, (byte) 25));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 19:
                a61 a61Var2 = (a61) this.c;
                a61Var2.setLoading(true);
                ((pic) this.d).a(new nvc(a61Var2, (ky0) this.e, (rtb) this.b, (byte) 1));
                return;
            case 20:
                rzc rzcVar = (rzc) this.c;
                rtb rtbVar2 = (rtb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                rtb rtbVar3 = rzcVar.a;
                if (!TextUtils.isEmpty(rzcVar.s) && rzcVar.r != null) {
                    pd[] pdVarArr = new pd[1];
                    LinearLayout linearLayout = new LinearLayout(rzcVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(ol.M(18.0f), 0, ol.M(18.0f), 0);
                    TLRPC.User user = rzcVar.r;
                    if (user != null) {
                        String l = lhc.l(user);
                        f4 = 12.0f;
                        f3 = 4.0f;
                        LinearLayout linearLayout2 = new LinearLayout(rzcVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                        af0 af0Var = new af0(rzcVar.getContext());
                        af0Var.setRoundRadius(ol.M(15.0f));
                        oc0 oc0Var = new oc0((rtb) null);
                        oc0Var.q(rzcVar.r);
                        af0Var.g(rzcVar.r, oc0Var);
                        linearLayout2.addView(af0Var, sye.r(30, 30, 16));
                        TextView textView = new TextView(rzcVar.getContext());
                        int i10 = wtb.G6;
                        uub.X(textView, i10, rtbVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(of6.a0(null, null, 2131742508, l));
                        textView.setTypeface(ol.o());
                        textView.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                        linearLayout2.addView(textView, sye.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, sye.r(-1, -2, 55));
                        ma6 ma6Var = new ma6(rzcVar.getContext(), null);
                        uub.X(ma6Var, i10, rtbVar2);
                        uub.G(ma6Var, wtb.Xc, rtbVar2);
                        ma6Var.setTextSize(1, 16.0f);
                        ma6Var.setPadding(ol.M(4.0f), 0, ol.M(4.0f), 0);
                        ma6Var.setText(ol.O2(of6.a0(null, null, 2131742836, lhc.r(rzcVar.r)), -1, 0, new pzc(pdVarArr, runnable, (byte) 0), null));
                        linearLayout.addView(ma6Var, sye.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 4.0f;
                        f4 = 12.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(rzcVar.getContext());
                    frameLayout3.setPadding(ol.M(f3), 0, ol.M(f3), 0);
                    TextView textView2 = new TextView(rzcVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    uub.X(textView2, wtb.G6, rtbVar2);
                    textView2.setText(gzc.a0(rzcVar.s));
                    textView2.setPadding(ol.M(10.0f), ol.M(f4), ol.M(10.0f), ol.M(f4));
                    textView2.setTypeface(ol.o1("fonts/rmono.ttf"));
                    int i11 = wtb.a7;
                    int v0 = wtb.v0(i11, rtbVar3);
                    int v02 = wtb.v0(i11, rtbVar3);
                    int i12 = wtb.i6;
                    eg0 Z = wtb.Z(v0, wtb.v(v02, wtb.v0(i12, rtbVar3)), 10, 10);
                    qub M = uub.M(i11);
                    qub p = uub.p(i11, i12);
                    textView2.setBackground(Z);
                    uub.j(textView2, Z, M, p, rtbVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, sye.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, sye.t(-1, -2, 55, 0, 14, 0, 0));
                    d5f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new tz4(rzcVar, pdVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, rtbVar2, rzcVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(of6.M0(2131747545, null), null);
                    pdVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                a61 a61Var3 = (a61) this.c;
                ow9 ow9Var = (ow9) this.d;
                lp7 lp7Var = (lp7) this.e;
                rtb rtbVar4 = (rtb) this.b;
                if (!a61Var3.R) {
                    a61Var3.setLoading(true);
                    ow9Var.a(new br7(a61Var3, lp7Var, rtbVar4, (byte) 19));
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
