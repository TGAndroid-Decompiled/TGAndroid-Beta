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

    public bg(a70 a70Var, Context context, int i, kqb kqbVar, z60 z60Var) {
        this.a = (byte) 3;
        this.c = a70Var;
        this.d = context;
        this.e = kqbVar;
        this.b = z60Var;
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
                ax8 ax8Var = (ax8) this.e;
                ax8Var.a.l0(((si) this.c).getValue() + 1, (((ti) this.d).getValue() + 1) * 60, ax8Var.b);
                ((nx0) ((wbd) this.b).b).y0.run();
                return;
            case 1:
                ((gj) this.e).y(((int[]) this.c)[((pi) this.d).getValue()], 0, true);
                ((nx0) ((wbd) this.b).b).y0.run();
                return;
            case 2:
                ((gj) this.e).y(((int[]) this.c)[((vi) this.d).getValue()] * 60, 0, true);
                ((nx0) ((wbd) this.b).b).y0.run();
                return;
            case 3:
                ((a70) this.c).m();
                ij.k((Context) this.d, (kqb) this.e, new m0((z60) this.b, (byte) 25));
                return;
            case 4:
                ((cv1) this.d).Y9((y57) this.e, false, false);
                n01.t(((no0) this.c).getContext(), Uri.parse((String) this.b), true, false, false, null, null, false, ce7.s1(pdc.t0).l4.I2.f, false, false);
                return;
            case 5:
                String[] strArr = (String[]) this.c;
                ArrayList arrayList = (ArrayList) this.e;
                d51 d51Var = (d51) this.b;
                strArr[0] = ((nt0) this.d).a;
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    mt0 mt0Var = (mt0) obj;
                    mt0Var.b.a(TextUtils.equals(mt0Var.a, strArr[0]), true);
                }
                if (strArr[0] != null) {
                    z = true;
                }
                d51Var.setEnabled(z);
                return;
            case 6:
                boolean[] zArr = (boolean[]) this.c;
                hu0 hu0Var = (hu0) this.d;
                String[] strArr2 = (String[]) this.e;
                nx0 nx0Var = (nx0) this.b;
                if (!zArr[0]) {
                    zArr[0] = true;
                    hu0Var.a(strArr2[0]);
                }
                nx0Var.dismiss();
                return;
            case 7:
                gv5 I = gv5.I(((nx0) this.c).c, (kqb) this.d, (ImageView) this.e);
                I.b(2131231849, sc6.M0(2131749223, null), (rt) this.b, false);
                I.j0 = true;
                I.d0(0.0f, -gl.M(6.0f));
                I.s = (short) 0;
                I.c0();
                return;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                y67 y67Var = (y67) this.e;
                x77 x77Var = (x77) this.b;
                int i3 = ChatActivityEnterView.X7;
                chatActivityEnterView.n7 = !chatActivityEnterView.n7;
                for (int i4 = 0; i4 < arrayList2.size(); i4++) {
                    ((y57) arrayList2.get(i4)).k.invert_media = chatActivityEnterView.n7;
                }
                y67Var.a(!chatActivityEnterView.n7, true);
                if (!arrayList2.isEmpty()) {
                    x77Var.d((y57) arrayList2.get(0));
                }
                x77Var.n(!chatActivityEnterView.n7);
                return;
            case 9:
                ChatActivityEnterView chatActivityEnterView2 = (ChatActivityEnterView) this.c;
                t57 t57Var = (t57) this.d;
                y57 y57Var = (y57) this.e;
                x77 x77Var2 = (x77) this.b;
                int i5 = ChatActivityEnterView.X7;
                if (t57Var != null) {
                    ArrayList arrayList3 = t57Var.d;
                    int size2 = arrayList3.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList3.get(i6);
                        i6++;
                        ((y57) obj2).k.invert_media = chatActivityEnterView2.n7;
                    }
                    t57Var.a();
                } else {
                    y57Var.k.invert_media = chatActivityEnterView2.n7;
                }
                chatActivityEnterView2.w0();
                x77Var2.f(true);
                chatActivityEnterView2.n7 = false;
                return;
            case 10:
                s12 s12Var = (s12) this.c;
                Context context = (Context) this.d;
                a8 a8Var = (a8) this.e;
                kqb kqbVar = (kqb) this.b;
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var.d2;
                if (chatAttachAlertPhotoLayout != null) {
                    b2b.j1(context, chatAttachAlertPhotoLayout.getStarsPrice(), true, new ze2(s12Var, a8Var, (byte) 9), kqbVar);
                    return;
                }
                return;
            case 11:
                l66 l66Var = (l66) this.c;
                Context context2 = (Context) this.d;
                nx0 nx0Var2 = (nx0) this.e;
                e eVar = (e) this.b;
                float[] fArr = l66Var.J;
                FrameLayout frameLayout2 = l66Var.n;
                if (l66Var.s == null) {
                    ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = new ActionBarPopupWindow$ActionBarPopupWindowLayout(context2, null);
                    if (!l66Var.y && l66Var.H) {
                        a8 a8Var2 = new a8(context2, true, false);
                        a8Var2.j(sc6.M0(2131751292, null), 2131232124, null);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var2, que.o(-1, 48));
                        a8Var2.setOnClickListener(new f66(l66Var, (byte) 1));
                    }
                    a8 a8Var3 = new a8(context2, true, false);
                    a8Var3.j(sc6.M0(2131750425, null), 2131232328, null);
                    actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var3, que.o(-1, 48));
                    a8Var3.setOnClickListener(new f66(l66Var, (byte) 2));
                    if (!l66Var.G) {
                        a8 a8Var4 = new a8(context2, false, true);
                        a8Var4.j(sc6.M0(2131745742, null), 2131232116, null);
                        int i7 = pqb.p7;
                        a8Var4.d(pqb.w0(null, i7, false), pqb.w0(null, i7, false));
                        a8Var4.setOnClickListener(new f66(l66Var, (byte) 3));
                        actionBarPopupWindow$ActionBarPopupWindowLayout.a(a8Var4, que.o(-1, 48));
                    }
                    if (nx0Var2 == null) {
                        frameLayout = eVar.getParentLayout().getOverlayContainerView();
                    } else {
                        frameLayout = nx0Var2.c;
                    }
                    if (frameLayout != null) {
                        l66.a(frameLayout2, frameLayout, fArr);
                        float f4 = fArr[1];
                        b81 b81Var = new b81(l66Var, context2, frameLayout, (byte) 12);
                        fb fbVar = new fb(b81Var, (byte) 6);
                        frameLayout.getViewTreeObserver().addOnPreDrawListener(fbVar);
                        frameLayout.addView(b81Var, que.c(-1.0f, -1));
                        b81Var.setAlpha(0.0f);
                        b81Var.animate().alpha(1.0f).setDuration(150L);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.measure(View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredWidth(), 0), View.MeasureSpec.makeMeasureSpec(frameLayout.getMeasuredHeight(), 0));
                        m8 m8Var = new m8(actionBarPopupWindow$ActionBarPopupWindowLayout, -2, -2);
                        l66Var.s = m8Var;
                        m8Var.setOnDismissListener(new we4(l66Var, b81Var, frameLayout, fbVar, (byte) 1));
                        l66Var.s.setOutsideTouchable(true);
                        l66Var.s.setFocusable(true);
                        l66Var.s.setBackgroundDrawable(new ColorDrawable(0));
                        l66Var.s.setAnimationStyle(2131755192);
                        l66Var.s.setInputMethodMode(2);
                        l66Var.s.setSoftInputMode(0);
                        actionBarPopupWindow$ActionBarPopupWindowLayout.setDispatchKeyEventListener(new e66(l66Var, (byte) 2));
                        if (gl.P1()) {
                            f = f4 + frameLayout.getPaddingTop();
                            f2 = 0.0f - frameLayout.getPaddingLeft();
                        } else {
                            f = f4;
                            f2 = 0.0f;
                        }
                        l66Var.s.showAtLocation(frameLayout, 0, (int) (frameLayout.getX() + ((frameLayout.getMeasuredWidth() - actionBarPopupWindow$ActionBarPopupWindowLayout.getMeasuredWidth()) - gl.M(16.0f)) + f2), (int) (frameLayout.getY() + f + frameLayout2.getMeasuredHeight()));
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ei6 ei6Var = (ei6) this.c;
                String str = (String) this.d;
                String str2 = (String) this.e;
                String str3 = (String) this.b;
                gv5 K = gv5.K(ei6Var.w, ei6Var.a);
                K.b(2131232190, sc6.M0(2131745199, null), new d75(ei6Var, str, str2, str3, (byte) 19), false);
                K.Y(5);
                K.c0();
                return;
            case 13:
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                cfb cfbVar = (cfb) this.e;
                TLRPC.Chat chat = (TLRPC.Chat) this.b;
                m88 m88Var = ((h88) this.c).x;
                h88 h88Var = m88Var.d1;
                if (h88Var != null) {
                    h88Var.a();
                }
                storyItem.dialogId = m88Var.l1;
                storyItem.messageId = storyItem.id;
                y57 y57Var2 = new y57(m88Var.m2, storyItem);
                y57Var2.r0(false);
                cfbVar.L(new g87(chat.id, y57Var2, false));
                return;
            case 14:
                RectF rectF = ProfileActivity.Z6;
                ((ProfileActivity) this.c).J2((TLRPC.EmojiStatus) this.d, (TLRPC.User) this.e, (ps1) this.b);
                return;
            case 15:
                jw8 jw8Var = (jw8) this.c;
                nza nzaVar = (nza) this.d;
                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) this.e;
                yec yecVar = (yec) this.b;
                ArrayList i8 = nzaVar.i();
                int i9 = 0;
                while (true) {
                    if (i9 < i8.size()) {
                        if (((TL_stars.SavedStarGift) i8.get(i9)).gift.id == jw8Var.l1) {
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
                    ArrayList arrayList4 = nzaVar.l;
                    arrayList4.removeAll(i8);
                    if (nzaVar.e && !nzaVar.c) {
                        Collections.sort(arrayList4, new spa((byte) 3));
                    }
                    arrayList4.addAll(0, i8);
                    ep7.f(nzaVar.a).k(233, Long.valueOf(nzaVar.b), nzaVar);
                    nzaVar.p();
                    jw8Var.dismiss();
                    ((e31) yecVar.run()).I(2131624055, sc6.a0(null, null, 2131749981, kxa.u1(savedStarGift2.gift)), sc6.a0(null, null, 2131749982, kxa.u1(savedStarGift.gift))).j();
                    return;
                }
                return;
            case 16:
                gv5 J = gv5.J(((ve5) this.c).c, (kqb) this.e, (ImageView) this.b, true);
                J.Y(5);
                J.t = false;
                J.d0(gl.M(12.0f), gl.M(-32.0f));
                ((y0) this.d).a(J);
                return;
            case 17:
                ((VideoAds) this.c).lambda$show$7((gv5) this.d, (TLRPC.TL_sponsoredMessage) this.e, (Context) this.b, view);
                return;
            case 18:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, (kqb) this.d, (Activity) this.c);
                alertDialog$Builder.a.S = sc6.M0(2131742781, null);
                alertDialog$Builder.a.U = sc6.M0(2131742782, null);
                alertDialog$Builder.g(sc6.M0(2131752562, null), null);
                alertDialog$Builder.j(sc6.M0(2131751555, null), new kz9((fmc) this.e, (nx0) this.b, (byte) 25));
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 19:
                d51 d51Var2 = (d51) this.c;
                d51Var2.setLoading(true);
                ((gfc) this.d).a(new asc(d51Var2, (nx0) this.e, (kqb) this.b, (byte) 1));
                return;
            case 20:
                gwc gwcVar = (gwc) this.c;
                kqb kqbVar2 = (kqb) this.d;
                Runnable runnable = (Runnable) this.e;
                Runnable runnable2 = (Runnable) this.b;
                kqb kqbVar3 = gwcVar.a;
                if (!TextUtils.isEmpty(gwcVar.s) && gwcVar.r != null) {
                    hd[] hdVarArr = new hd[1];
                    LinearLayout linearLayout = new LinearLayout(gwcVar.getContext());
                    linearLayout.setOrientation(1);
                    linearLayout.setPadding(gl.M(18.0f), 0, gl.M(18.0f), 0);
                    TLRPC.User user = gwcVar.r;
                    if (user != null) {
                        String l = cec.l(user);
                        f3 = 12.0f;
                        LinearLayout linearLayout2 = new LinearLayout(gwcVar.getContext());
                        linearLayout2.setOrientation(0);
                        linearLayout2.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        de0 de0Var = new de0(gwcVar.getContext());
                        de0Var.setRoundRadius(gl.M(15.0f));
                        rb0 rb0Var = new rb0((kqb) null);
                        rb0Var.q(gwcVar.r);
                        de0Var.g(gwcVar.r, rb0Var);
                        linearLayout2.addView(de0Var, que.r(30, 30, 16));
                        TextView textView = new TextView(gwcVar.getContext());
                        int i10 = pqb.G6;
                        nrb.X(textView, i10, kqbVar2);
                        textView.setTextSize(1, 20.0f);
                        textView.setText(sc6.a0(null, null, 2131742587, l));
                        textView.setTypeface(gl.o());
                        textView.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        linearLayout2.addView(textView, que.t(-1, -2, 16, 9, 0, 0, 0));
                        linearLayout.addView(linearLayout2, que.r(-1, -2, 55));
                        s76 s76Var = new s76(gwcVar.getContext(), null);
                        nrb.X(s76Var, i10, kqbVar2);
                        nrb.G(s76Var, pqb.Xc, kqbVar2);
                        s76Var.setTextSize(1, 16.0f);
                        s76Var.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                        s76Var.setText(gl.O2(sc6.a0(null, null, 2131742842, cec.r(gwcVar.r)), -1, 0, new fmc(hdVarArr, runnable, (byte) 28), null));
                        linearLayout.addView(s76Var, que.t(-1, -2, 55, 0, 14, 0, 0));
                    } else {
                        f3 = 12.0f;
                    }
                    FrameLayout frameLayout3 = new FrameLayout(gwcVar.getContext());
                    frameLayout3.setPadding(gl.M(4.0f), 0, gl.M(4.0f), 0);
                    TextView textView2 = new TextView(gwcVar.getContext());
                    textView2.setTextSize(1, 14.0f);
                    nrb.X(textView2, pqb.G6, kqbVar2);
                    textView2.setText(wvc.Y(gwcVar.s));
                    textView2.setPadding(gl.M(10.0f), gl.M(f3), gl.M(10.0f), gl.M(f3));
                    textView2.setTypeface(gl.o1("fonts/rmono.ttf"));
                    int i11 = pqb.a7;
                    int v0 = pqb.v0(i11, kqbVar3);
                    int v02 = pqb.v0(i11, kqbVar3);
                    int i12 = pqb.i6;
                    hf0 Z = pqb.Z(v0, pqb.v(v02, pqb.v0(i12, kqbVar3)), 10, 10);
                    jrb M = nrb.M(i11);
                    jrb p = nrb.p(i11, i12);
                    textView2.setBackground(Z);
                    nrb.j(textView2, Z, M, p, kqbVar2);
                    textView2.setGravity(17);
                    frameLayout3.addView(textView2, que.d(-1, -2.0f, 7, 0.0f, 0.0f, 0.0f, 0.0f));
                    linearLayout.addView(frameLayout3, que.t(-1, -2, 55, 0, 14, 0, 0));
                    g1f.b(textView2, 0.02f, 1.2f);
                    textView2.setOnClickListener(new ix4(gwcVar, hdVarArr, runnable2, (byte) 28));
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, kqbVar2, gwcVar.getContext());
                    alertDialog$Builder2.n(linearLayout);
                    alertDialog$Builder2.j(sc6.M0(2131747550, null), null);
                    hdVarArr[0] = alertDialog$Builder2.o();
                    return;
                }
                return;
            default:
                d51 d51Var3 = (d51) this.c;
                tw9 tw9Var = (tw9) this.d;
                um7 um7Var = (um7) this.e;
                kqb kqbVar4 = (kqb) this.b;
                if (!d51Var3.R) {
                    d51Var3.setLoading(true);
                    tw9Var.a(new uu7(d51Var3, um7Var, kqbVar4, (byte) 18));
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
