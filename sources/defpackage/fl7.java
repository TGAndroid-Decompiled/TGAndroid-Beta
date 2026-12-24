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
public final class fl7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fl7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        long n;
        vj6 vj6Var;
        h8c h8cVar;
        int i;
        float f;
        String str;
        int i2;
        int i3;
        c05 c05Var = (c05) this.c;
        g05 g05Var = (g05) this.d;
        TextView textView = g05Var.n;
        vj6 vj6Var2 = (vj6) this.e;
        h8c h8cVar2 = (h8c) this.f;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = c05Var.k1;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        if (peer == null) {
            n = 0;
        } else {
            n = km3.n(peer);
        }
        jv jvVar = new jv(c05Var, n, (byte) 16);
        if (g05Var.w == n) {
            vj6Var = vj6Var2;
            h8cVar = h8cVar2;
        } else {
            g05Var.w = n;
            boolean isLaidOut = g05Var.isLaidOut();
            int i4 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = g05Var.s;
            g05Var.s = null;
            g05Var.r = null;
            if (view != null) {
                if (isLaidOut) {
                    view.setClickable(false);
                    vj6Var = vj6Var2;
                    h8cVar = h8cVar2;
                    view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(m93.h).withEndAction(new ln4(g05Var, view, (byte) 20)).start();
                } else {
                    vj6Var = vj6Var2;
                    h8cVar = h8cVar2;
                    g05Var.removeView(view);
                }
            } else {
                vj6Var = vj6Var2;
                h8cVar = h8cVar2;
            }
            if (n != 0) {
                TLObject e2 = pq7.v1(this.b).e2(n);
                if (e2 instanceof TLRPC.User) {
                    str = uwc.k((TLRPC.User) e2, true);
                } else if (e2 instanceof TLRPC.Chat) {
                    str = ((TLRPC.Chat) e2).title;
                } else {
                    str = "";
                }
                int M = cn.M(16.0f);
                int M2 = cn.M(2.0f);
                int i5 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(g05Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                g05Var.r = gradientDrawable;
                gradientDrawable.setCornerRadius(i5 / 2.0f);
                GradientDrawable gradientDrawable2 = g05Var.r;
                int[] iArr = g05Var.P;
                String str2 = str;
                gradientDrawable2.setColor(or2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(g05Var.r);
                linearLayout.setOnClickListener(new xk3(jvVar, (byte) 23));
                yg0 yg0Var = new yg0(g05Var.getContext());
                yg0Var.setRoundRadius(M / 2);
                le0 le0Var = new le0((h8c) null);
                le0Var.k(e2);
                yg0Var.g(e2, le0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(yg0Var, layoutParams);
                TextView textView2 = new TextView(g05Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(u24.m(cn.W2(xo6.a0(null, null, 2131750427, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-cn.M(1.0f));
                linearLayout.addView(textView2, mgf.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = mgf.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i5;
                g05Var.addView(linearLayout, d);
                g05Var.s = linearLayout;
            } else {
                i = 2;
                f = 1.0f;
            }
            g05Var.b();
            g05Var.requestLayout();
            if (isLaidOut) {
                LinearLayout linearLayout2 = g05Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    g05Var.s.setScaleX(0.8f);
                    g05Var.s.setScaleY(0.8f);
                    float f2 = f;
                    g05Var.s.animate().alpha(f2).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(m93.h).start();
                }
                float f3 = (g05Var.y + i4) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = g05Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f3 != 0.0f) {
                    g05Var.y = f3;
                    g05Var.h.setTranslationY(g05Var.x + f3);
                    textView.setTranslationY(f3);
                    g05Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f3;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    g05Var.H = ofFloat;
                    ofFloat.addUpdateListener(new d05(g05Var, (byte) 1));
                    g05Var.H.setDuration(320L);
                    g05Var.H.setInterpolator(m93.h);
                    g05Var.H.start();
                }
            }
        }
        if (tL_collectibleInfo.is_assigned_to_my_wallet) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        vj6 vj6Var3 = vj6Var;
        vj6Var3.setVisibility(i2);
        if (tL_collectibleInfo.assigned_to == null) {
            i3 = 2131750410;
        } else {
            i3 = 2131750433;
        }
        vj6Var3.setText(cn.H2(cn.R2(xo6.M0(i3, null), -1, 0, new dp4(c05Var, (byte) 15), h8cVar), true));
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl7.b():void");
    }

    private final void c() {
        d61 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        pc6 pc6Var = (pc6) this.f;
        String str2 = LaunchActivity.J1;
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
                pq7.v1(i).h4(arrayList2, false);
                pq7.v1(i).o4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = d61.b0(eVar);
                } else {
                    ?? k11Var = new k11(eVar, false);
                    k11Var.S1 = -1;
                    k11Var.W1 = "";
                    k11Var.X1 = new ArrayList();
                    k11Var.Z1 = "";
                    k11Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    k11Var.c2 = arrayList3;
                    k11Var.t2 = -1;
                    k11Var.w2 = -5;
                    k11Var.R1 = str;
                    k11Var.T1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        k11Var.W1 = tL_textWithEntities.text;
                        k11Var.X1 = tL_textWithEntities.entities;
                        k11Var.Y1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        k11Var.a2 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        k11Var.a2 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        k11Var.d2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        k11Var.S1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                vp7 vp7Var = (vp7) arrayList4.get(i2);
                                if (vp7Var.a == k11Var.S1) {
                                    k11Var.W1 = vp7Var.b;
                                    k11Var.X1 = vp7Var.c;
                                    k11Var.Y1 = vp7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    k11Var.W0();
                    eVar.showDialog(k11Var);
                    pc6Var.run();
                    return;
                }
            } else {
                b0 = d61.b0(eVar);
            }
            pc6Var.run();
            return;
        } catch (Exception e) {
            tk4.g(e, true);
            return;
        }
        xyb.v(null, 2131747775, b0, null);
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        pc6 pc6Var = (pc6) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.J1;
        ArrayList arrayList = launchActivity.h0;
        if (!launchActivity.isFinishing()) {
            try {
                pc6Var.run();
            } catch (Exception e) {
                tk4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.s0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    pq7.v1(i).o4(updates.users, false);
                    pq7.v1(i).h4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || pq7.v1(i).C(bundle, (e) y50.g(1, arrayList), null, null)) {
                        yx1 yx1Var = new yx1(bundle);
                        j38.f(i).k(j38.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.O()).U(yx1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = xo6.M0(2131689472, null);
            ef efVar = alertDialog$Builder.a;
            efVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                efVar.X = xo6.M0(2131750605, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                efVar.X = xo6.M0(2131748715, null);
            } else {
                efVar.X = xo6.M0(2131748714, null);
            }
            alertDialog$Builder.j(xo6.M0(2131747393, null), null);
            launchActivity.G0(alertDialog$Builder);
        }
    }

    private final void e() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        ef efVar = (ef) this.f;
        String str = LaunchActivity.J1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.s0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle m = ax2.m("onlySelect", true);
                m.putString("importTitle", tL_messages_historyImportParsed.title);
                m.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    m.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    m.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = pq7.v1(i).r4.U3.f.iterator();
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
                        Iterator it2 = pq7.v1(i).r4.T3.f.iterator();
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
                svb.w();
                yl5 yl5Var = yl5.r5;
                if (yl5Var != null) {
                    yl5Var.dismiss();
                }
                f9a f9aVar = f9a.T0;
                if (f9aVar != null) {
                    f9aVar.dismiss();
                }
                if (cn.S1()) {
                    launchActivity.s0.W(true, true);
                    launchActivity.u0.W(true, true);
                }
                gq3 gq3Var = new gq3(m);
                gq3Var.H2 = launchActivity;
                if (!cn.S1() ? !(launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof sw6)) : !(launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof sw6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.O()).U(gq3Var, z2, false);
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
                tk4.g(e, true);
            }
        }
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl7.f():void");
    }

    private final void g() {
        ((View) this.d).removeOnAttachStateChangeListener((c38) this.e);
        ((j38) this.c).n((b38) this.f, this.b);
    }

    private final void h() {
        pda pdaVar = (pda) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == pdaVar.I) {
            pdaVar.d = arrayList;
            pdaVar.e = arrayList2;
            pdaVar.L = arrayList3;
            pdaVar.f.f(arrayList, null);
            pdaVar.H = false;
            pdaVar.f();
            pdaVar.F();
        }
    }

    private final void i() {
        boolean[] zArr = (boolean[]) this.d;
        kyc kycVar = (kyc) this.e;
        TLMethod_account_updateEmojiStatus tLMethod_account_updateEmojiStatus = (TLMethod_account_updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                kycVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = hwc.h(i).f();
        if (f != null) {
            f.emoji_status = tLMethod_account_updateEmojiStatus.emoji_status;
            j38.f(i).k(j38.v5, f);
            pq7.v1(i).C5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            kycVar.a(null);
        }
    }

    private final void j() {
        int i;
        TL_account.inputSimStatus inputsimstatus;
        String str;
        String str2;
        k4b k4bVar = (k4b) this.c;
        int i2 = this.b;
        o oVar = (o) this.f;
        String r = rl4.r((String) this.d, "|", (String) this.e);
        if (!r.equals(k4bVar.X)) {
            k4bVar.X = r;
            Context context = a.b;
            String a = k4bVar.a();
            if (i2 > 0) {
                i = i2;
            } else {
                i = k4bVar.d;
            }
            o4b d = p4b.d(i, context, a);
            TL_account.inputSimInfo inputsiminfo = null;
            if (!d.b && (inputsimstatus = d.a) != null) {
                if (k4bVar.a) {
                    str2 = "recovery";
                } else {
                    str2 = "bind";
                }
                inputsimstatus.trigger = str2;
                inputsimstatus.seq = k4bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
            } else {
                inputsimstatus = null;
            }
            k4bVar.Z = inputsimstatus;
            oe8 e = n4b.e(a.b);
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
            k4bVar.Y = inputsiminfo;
        }
        cn.g3(new sta(oVar, k4bVar.Y, k4bVar.Z, (byte) 7));
    }

    private final void k() {
        int i;
        w6b w6bVar = (w6b) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        fi7 fi7Var = (fi7) this.e;
        eg2 eg2Var = (eg2) this.f;
        int[] iArr = w6bVar.e;
        RLottieNative[] rLottieNativeArr = w6bVar.h1;
        if (w6bVar.Y0) {
            cn.g3(new u6b(w6bVar, (byte) 2));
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
                    ok4.I(hwc.w0);
                    String z2 = cn.z2(ok4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        cn.g3(new v6b(document, i, fi7Var, eg2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(z2, iArr, null, null);
                        w6bVar.i1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            cn.g3(new u6b(w6bVar, (byte) 3));
        } else {
            cn.g3(new s89(w6bVar, i, eg2Var, (byte) 14));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl7.run():void");
    }

    public fl7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public fl7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public fl7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public fl7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
