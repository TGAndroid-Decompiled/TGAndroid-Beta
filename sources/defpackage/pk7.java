package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tlgen.TLMethod_account_updateEmojiStatus;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;
public final class pk7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public pk7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        long n;
        tj6 tj6Var;
        z6c z6cVar;
        int i;
        float f;
        String str;
        int i2;
        int i3;
        a05 a05Var = (a05) this.c;
        e05 e05Var = (e05) this.d;
        TextView textView = e05Var.n;
        tj6 tj6Var2 = (tj6) this.e;
        z6c z6cVar2 = (z6c) this.f;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = a05Var.k1;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        if (peer == null) {
            n = 0;
        } else {
            n = im3.n(peer);
        }
        jv jvVar = new jv(a05Var, n, (byte) 16);
        if (e05Var.w == n) {
            tj6Var = tj6Var2;
            z6cVar = z6cVar2;
        } else {
            e05Var.w = n;
            boolean isLaidOut = e05Var.isLaidOut();
            int i4 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = e05Var.s;
            e05Var.s = null;
            e05Var.r = null;
            if (view != null) {
                if (isLaidOut) {
                    view.setClickable(false);
                    tj6Var = tj6Var2;
                    z6cVar = z6cVar2;
                    view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(k93.h).withEndAction(new jn4(e05Var, view, (byte) 20)).start();
                } else {
                    tj6Var = tj6Var2;
                    z6cVar = z6cVar2;
                    e05Var.removeView(view);
                }
            } else {
                tj6Var = tj6Var2;
                z6cVar = z6cVar2;
            }
            if (n != 0) {
                TLObject f2 = cq7.w1(this.b).f2(n);
                if (f2 instanceof TLRPC.User) {
                    str = lvc.k((TLRPC.User) f2, true);
                } else if (f2 instanceof TLRPC.Chat) {
                    str = ((TLRPC.Chat) f2).title;
                } else {
                    str = "";
                }
                int M = cn.M(16.0f);
                int M2 = cn.M(2.0f);
                int i5 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(e05Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                e05Var.r = gradientDrawable;
                gradientDrawable.setCornerRadius(i5 / 2.0f);
                GradientDrawable gradientDrawable2 = e05Var.r;
                int[] iArr = e05Var.P;
                String str2 = str;
                gradientDrawable2.setColor(mr2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(e05Var.r);
                linearLayout.setOnClickListener(new vk3(jvVar, (byte) 23));
                yg0 yg0Var = new yg0(e05Var.getContext());
                yg0Var.setRoundRadius(M / 2);
                le0 le0Var = new le0((z6c) null);
                le0Var.k(f2);
                yg0Var.g(f2, le0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(yg0Var, layoutParams);
                TextView textView2 = new TextView(e05Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(s24.m(cn.W2(uo6.a0(null, null, 2131750427, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-cn.M(1.0f));
                linearLayout.addView(textView2, eff.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = eff.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i5;
                e05Var.addView(linearLayout, d);
                e05Var.s = linearLayout;
            } else {
                i = 2;
                f = 1.0f;
            }
            e05Var.b();
            e05Var.requestLayout();
            if (isLaidOut) {
                LinearLayout linearLayout2 = e05Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    e05Var.s.setScaleX(0.8f);
                    e05Var.s.setScaleY(0.8f);
                    float f3 = f;
                    e05Var.s.animate().alpha(f3).scaleX(f3).scaleY(f3).setDuration(320L).setInterpolator(k93.h).start();
                }
                float f4 = (e05Var.y + i4) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = e05Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f4 != 0.0f) {
                    e05Var.y = f4;
                    e05Var.h.setTranslationY(e05Var.x + f4);
                    textView.setTranslationY(f4);
                    e05Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f4;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    e05Var.H = ofFloat;
                    ofFloat.addUpdateListener(new b05(e05Var, (byte) 1));
                    e05Var.H.setDuration(320L);
                    e05Var.H.setInterpolator(k93.h);
                    e05Var.H.start();
                }
            }
        }
        if (tL_collectibleInfo.is_assigned_to_my_wallet) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        tj6 tj6Var3 = tj6Var;
        tj6Var3.setVisibility(i2);
        if (tL_collectibleInfo.assigned_to == null) {
            i3 = 2131750409;
        } else {
            i3 = 2131750433;
        }
        tj6Var3.setText(cn.H2(cn.R2(uo6.M0(i3, null), -1, 0, new yo4(a05Var, (byte) 16), z6cVar), true));
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.b():void");
    }

    private final void c() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ef efVar = (ef) this.f;
        String str = LaunchActivity.I1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.s0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle m = yw2.m("onlySelect", true);
                m.putString("importTitle", tL_messages_historyImportParsed.title);
                m.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    m.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    m.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = cq7.w1(i).r4.U3.f.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (uri2.contains((String) it.next())) {
                                m.putInt("dialogsType", 12);
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        Iterator it2 = cq7.w1(i).r4.T3.f.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            } else if (uri2.contains((String) it2.next())) {
                                m.putInt("dialogsType", 11);
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            m.putInt("dialogsType", 13);
                        }
                    }
                }
                if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    SecretMediaViewer.d().c(false, false);
                } else if (PhotoViewer.D0() && PhotoViewer.r0().W0()) {
                    PhotoViewer.r0().C(false, true);
                } else if (o.F() && o.u().Z) {
                    o.u().l(false, true);
                }
                uub.w();
                ul5 ul5Var = ul5.r5;
                if (ul5Var != null) {
                    ul5Var.dismiss();
                }
                f8a f8aVar = f8a.T0;
                if (f8aVar != null) {
                    f8aVar.dismiss();
                }
                if (cn.S1()) {
                    launchActivity.s0.W(true, true);
                    launchActivity.u0.W(true, true);
                }
                eq3 eq3Var = new eq3(m);
                eq3Var.H2 = launchActivity;
                if (!cn.S1() ? !(launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof pw6)) : !(launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof pw6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.O()).U(eq3Var, z2, false);
            } else {
                ArrayList arrayList = launchActivity.a0;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    launchActivity.a0 = arrayList;
                }
                arrayList.add(0, launchActivity.b0);
                launchActivity.b0 = null;
                launchActivity.k0(true);
            }
            try {
                efVar.dismiss();
            } catch (Exception e) {
                rk4.g(e, true);
            }
        }
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        mc6 mc6Var = (mc6) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.I1;
        ArrayList arrayList = launchActivity.h0;
        if (!launchActivity.isFinishing()) {
            try {
                mc6Var.run();
            } catch (Exception e) {
                rk4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.s0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    cq7.w1(i).p4(updates.users, false);
                    cq7.w1(i).i4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || cq7.w1(i).C(bundle, (e) y50.g(1, arrayList), null, null)) {
                        wx1 wx1Var = new wx1(bundle);
                        v28.f(i).k(v28.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.O()).U(wx1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = uo6.M0(2131689472, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                efVar.X = uo6.M0(2131750605, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                efVar.X = uo6.M0(2131748718, null);
            } else {
                efVar.X = uo6.M0(2131748717, null);
            }
            alertDialog$Builder.j(uo6.M0(2131747396, null), null);
            launchActivity.G0(alertDialog$Builder);
        }
    }

    private final void e() {
        b61 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        mc6 mc6Var = (mc6) this.f;
        String str2 = LaunchActivity.I1;
        e eVar = (e) y50.g(1, ((LaunchActivity) this.c).h0);
        try {
            if (tLObject instanceof TL_chatlists.chatlist_ChatlistInvite) {
                TL_chatlists.chatlist_ChatlistInvite chatlist_chatlistinvite = (TL_chatlists.chatlist_ChatlistInvite) tLObject;
                boolean z = chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInvite;
                if (z) {
                    TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInvite.chats;
                    arrayList = tL_chatlists_chatlistInvite.users;
                } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                    TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                    arrayList2 = tL_chatlists_chatlistInviteAlready.chats;
                    arrayList = tL_chatlists_chatlistInviteAlready.users;
                } else {
                    arrayList = null;
                    arrayList2 = null;
                }
                int i = this.b;
                int i2 = 0;
                cq7.w1(i).i4(arrayList2, false);
                cq7.w1(i).p4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = b61.b0(eVar);
                } else {
                    ?? j11Var = new j11(eVar, false);
                    j11Var.S1 = -1;
                    j11Var.W1 = "";
                    j11Var.X1 = new ArrayList();
                    j11Var.Z1 = "";
                    j11Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    j11Var.c2 = arrayList3;
                    j11Var.t2 = -1;
                    j11Var.w2 = -5;
                    j11Var.R1 = str;
                    j11Var.T1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        j11Var.W1 = tL_textWithEntities.text;
                        j11Var.X1 = tL_textWithEntities.entities;
                        j11Var.Y1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        j11Var.a2 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        j11Var.a2 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        j11Var.d2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        j11Var.S1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                ip7 ip7Var = (ip7) arrayList4.get(i2);
                                if (ip7Var.a == j11Var.S1) {
                                    j11Var.W1 = ip7Var.b;
                                    j11Var.X1 = ip7Var.c;
                                    j11Var.Y1 = ip7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    j11Var.W0();
                    eVar.showDialog(j11Var);
                    mc6Var.run();
                    return;
                }
            } else {
                b0 = b61.b0(eVar);
            }
            mc6Var.run();
            return;
        } catch (Exception e) {
            rk4.g(e, true);
            return;
        }
        bxb.v(null, 2131747778, b0, null);
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.f():void");
    }

    private final void g() {
        ((View) this.d).removeOnAttachStateChangeListener((o28) this.e);
        ((v28) this.c).n((n28) this.f, this.b);
    }

    private final void h() {
        pca pcaVar = (pca) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == pcaVar.I) {
            pcaVar.d = arrayList;
            pcaVar.e = arrayList2;
            pcaVar.L = arrayList3;
            pcaVar.f.f(arrayList, null);
            pcaVar.H = false;
            pcaVar.f();
            pcaVar.F();
        }
    }

    private final void i() {
        boolean[] zArr = (boolean[]) this.d;
        cxc cxcVar = (cxc) this.e;
        TLMethod_account_updateEmojiStatus tLMethod_account_updateEmojiStatus = (TLMethod_account_updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                cxcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = yuc.h(i).f();
        if (f != null) {
            f.emoji_status = tLMethod_account_updateEmojiStatus.emoji_status;
            v28.f(i).k(v28.v5, f);
            cq7.w1(i).D5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            cxcVar.a(null);
        }
    }

    private final void j() {
        int i;
        TL_account.inputSimStatus inputsimstatus;
        String str;
        String str2;
        k3b k3bVar = (k3b) this.c;
        int i2 = this.b;
        o oVar = (o) this.f;
        String r = pl4.r((String) this.d, "|", (String) this.e);
        if (!r.equals(k3bVar.X)) {
            k3bVar.X = r;
            Context context = a.b;
            String a = k3bVar.a();
            if (i2 > 0) {
                i = i2;
            } else {
                i = k3bVar.d;
            }
            o3b d = p3b.d(i, context, a);
            TL_account.inputSimInfo inputsiminfo = null;
            if (!d.b && (inputsimstatus = d.a) != null) {
                if (k3bVar.a) {
                    str2 = "recovery";
                } else {
                    str2 = "bind";
                }
                inputsimstatus.trigger = str2;
                inputsimstatus.seq = k3bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
            } else {
                inputsimstatus = null;
            }
            k3bVar.Z = inputsimstatus;
            od8 e = n3b.e(a.b);
            TL_account.inputSimInfo inputsiminfo2 = new TL_account.inputSimInfo();
            boolean z = false;
            int i3 = 0;
            if (i2 <= 0 || (((int[]) e.c).length != 0 && !e.b(i2))) {
                int[] iArr = (int[]) e.c;
                i2 = iArr.length == 1 ? iArr[0] : -1;
            }
            if (i2 > 0) {
                inputsiminfo2.subscription_id = i2;
                inputsiminfo2.flags |= 1;
                while (true) {
                    int[] iArr2 = (int[]) e.c;
                    if (i3 < iArr2.length) {
                        if (iArr2[i3] == i2) {
                            str = ((String[]) e.d)[i3];
                            break;
                        }
                        i3++;
                    } else {
                        str = null;
                        break;
                    }
                }
                inputsiminfo2.carrier = str;
                if (str == null) {
                    str = (String) e.e;
                    inputsiminfo2.carrier = str;
                }
            } else {
                if (((int[]) e.c).length > 1) {
                    z = true;
                }
                inputsiminfo2.ambiguous = z;
                str = (String) e.e;
                inputsiminfo2.carrier = str;
            }
            if ((inputsiminfo2.flags & 1) != 0 || inputsiminfo2.ambiguous || !TextUtils.isEmpty(str)) {
                inputsiminfo = inputsiminfo2;
            }
            k3bVar.Y = inputsiminfo;
        }
        cn.g3(new pxa(oVar, k3bVar.Y, k3bVar.Z, (byte) 6));
    }

    private final void k() {
        int i;
        x5b x5bVar = (x5b) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        qh7 qh7Var = (qh7) this.e;
        dg2 dg2Var = (dg2) this.f;
        int[] iArr = x5bVar.e;
        RLottieNative[] rLottieNativeArr = x5bVar.h1;
        if (x5bVar.Y0) {
            cn.g3(new v5b(x5bVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i2 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            int i3 = 14;
            i = this.b;
            if (i2 >= length) {
                break;
            }
            if (rLottieNativeArr[i2] == null) {
                if (i2 == 0) {
                    i3 = 1;
                } else if (i2 == 1) {
                    i3 = 8;
                } else if (i2 != 2) {
                    if (i2 == 3) {
                        i3 = 20;
                    } else {
                        i3 = 2;
                    }
                }
                if (i3 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i3);
                    mk4.I(yuc.w0);
                    String z2 = cn.z2(mk4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        cn.g3(new w5b(document, i, qh7Var, dg2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(z2, iArr, null, null);
                        x5bVar.i1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            cn.g3(new v5b(x5bVar, (byte) 3));
        } else {
            cn.g3(new v79(x5bVar, i, dg2Var, (byte) 14));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pk7.run():void");
    }

    public pk7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public pk7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public pk7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public pk7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
