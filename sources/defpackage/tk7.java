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
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
import org.telegram.ui.o;
public final class tk7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public tk7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        long n;
        krd krdVar;
        boolean z;
        int i;
        float f;
        String str;
        int i2;
        int i3;
        wz4 wz4Var = (wz4) this.c;
        a05 a05Var = (a05) this.d;
        TextView textView = a05Var.n;
        pj6 pj6Var = (pj6) this.e;
        krd krdVar2 = (krd) this.f;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = wz4Var.k1;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        if (peer == null) {
            n = 0;
        } else {
            n = dm3.n(peer);
        }
        hv hvVar = new hv(wz4Var, n, (byte) 15);
        if (a05Var.w == n) {
            krdVar = krdVar2;
        } else {
            a05Var.w = n;
            boolean isLaidOut = a05Var.isLaidOut();
            int i4 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = a05Var.s;
            a05Var.s = null;
            a05Var.r = null;
            if (view != null) {
                if (isLaidOut) {
                    view.setClickable(false);
                    view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(d93.h).withEndAction(new en4(a05Var, view, (byte) 20)).start();
                } else {
                    a05Var.removeView(view);
                }
            }
            if (n != 0) {
                TLObject f2 = kq7.w1(this.b).f2(n);
                if (f2 instanceof TLRPC.User) {
                    str = zfe.k((TLRPC.User) f2, true);
                } else if (f2 instanceof TLRPC.Chat) {
                    str = ((TLRPC.Chat) f2).title;
                } else {
                    str = "";
                }
                int M = an.M(16.0f);
                int M2 = an.M(2.0f);
                int i5 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(a05Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                a05Var.r = gradientDrawable;
                String str2 = str;
                gradientDrawable.setCornerRadius(i5 / 2.0f);
                GradientDrawable gradientDrawable2 = a05Var.r;
                int[] iArr = a05Var.P;
                z = isLaidOut;
                krdVar = krdVar2;
                gradientDrawable2.setColor(gr2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(a05Var.r);
                linearLayout.setOnClickListener(new pk3(hvVar, (byte) 23));
                vg0 vg0Var = new vg0(a05Var.getContext());
                vg0Var.setRoundRadius(M / 2);
                je0 je0Var = new je0((krd) null);
                je0Var.k(f2);
                vg0Var.g(f2, je0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(vg0Var, layoutParams);
                TextView textView2 = new TextView(a05Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(p24.m(an.X2(qo6.a0(null, null, 2131750427, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-an.M(1.0f));
                linearLayout.addView(textView2, tzg.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = tzg.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i5;
                a05Var.addView(linearLayout, d);
                a05Var.s = linearLayout;
            } else {
                krdVar = krdVar2;
                z = isLaidOut;
                i = 2;
                f = 1.0f;
            }
            a05Var.b();
            a05Var.requestLayout();
            if (z) {
                LinearLayout linearLayout2 = a05Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    a05Var.s.setScaleX(0.8f);
                    a05Var.s.setScaleY(0.8f);
                    float f3 = f;
                    a05Var.s.animate().alpha(f3).scaleX(f3).scaleY(f3).setDuration(320L).setInterpolator(d93.h).start();
                }
                float f4 = (a05Var.y + i4) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = a05Var.H;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f4 != 0.0f) {
                    a05Var.y = f4;
                    a05Var.h.setTranslationY(a05Var.x + f4);
                    textView.setTranslationY(f4);
                    a05Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f4;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    a05Var.H = ofFloat;
                    ofFloat.addUpdateListener(new xz4(a05Var, (byte) 1));
                    a05Var.H.setDuration(320L);
                    a05Var.H.setInterpolator(d93.h);
                    a05Var.H.start();
                }
            }
        }
        if (tL_collectibleInfo.is_assigned_to_my_wallet) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        pj6Var.setVisibility(i2);
        if (tL_collectibleInfo.assigned_to == null) {
            i3 = 2131750409;
        } else {
            i3 = 2131750433;
        }
        pj6Var.setText(an.I2(an.S2(qo6.M0(i3, null), -1, 0, new bp4(wz4Var, (byte) 14), krdVar), true));
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk7.b():void");
    }

    private final void c() {
        boolean z;
        boolean z2;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        TLObject tLObject = (TLObject) this.d;
        Uri uri = (Uri) this.e;
        int i = this.b;
        df dfVar = (df) this.f;
        String str = LaunchActivity.I1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.s0 != null) {
                imc imcVar = (imc) tLObject;
                Bundle m = sw2.m("onlySelect", true);
                m.putString("importTitle", imcVar.title);
                m.putBoolean("allowSwitchAccount", true);
                if (imcVar.pm) {
                    m.putInt("dialogsType", 12);
                } else if (imcVar.group) {
                    m.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = kq7.w1(i).r4.W3.f.iterator();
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
                        Iterator it2 = kq7.w1(i).r4.V3.f.iterator();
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
                } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                    PhotoViewer.s0().B(false, true);
                } else if (o.F() && o.u().Z) {
                    o.u().l(false, true);
                }
                lvb.w();
                pl5 pl5Var = pl5.r5;
                if (pl5Var != null) {
                    pl5Var.dismiss();
                }
                y8a y8aVar = y8a.T0;
                if (y8aVar != null) {
                    y8aVar.dismiss();
                }
                if (an.S1()) {
                    launchActivity.s0.W(true, true);
                    launchActivity.u0.W(true, true);
                }
                zp3 zp3Var = new zp3(m);
                zp3Var.H2 = launchActivity;
                if (!an.S1() ? !(launchActivity.s0.getFragmentStack().size() <= 1 || !(launchActivity.s0.getFragmentStack().get(launchActivity.s0.getFragmentStack().size() - 1) instanceof lw6)) : !(launchActivity.t0.getFragmentStack().isEmpty() || !(launchActivity.t0.getFragmentStack().get(launchActivity.t0.getFragmentStack().size() - 1) instanceof lw6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.O()).U(zp3Var, z2, false);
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
                dfVar.dismiss();
            } catch (Exception e) {
                mk4.g(e, true);
            }
        }
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        hc6 hc6Var = (hc6) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.I1;
        ArrayList arrayList = launchActivity.h0;
        if (!launchActivity.isFinishing()) {
            try {
                hc6Var.run();
            } catch (Exception e) {
                mk4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.s0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    kq7.w1(i).q4(updates.users, false);
                    kq7.w1(i).j4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || kq7.w1(i).C(bundle, (e) w50.g(1, arrayList), null, null)) {
                        rx1 rx1Var = new rx1(bundle);
                        e38.f(i).k(e38.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.O()).U(rx1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = qo6.M0(2131689472, null);
            df dfVar = alertDialog$Builder.a;
            dfVar.V = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                dfVar.X = qo6.M0(2131750605, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                dfVar.X = qo6.M0(2131748718, null);
            } else {
                dfVar.X = qo6.M0(2131748717, null);
            }
            alertDialog$Builder.j(qo6.M0(2131747396, null), null);
            launchActivity.G0(alertDialog$Builder);
        }
    }

    private final void e() {
        x51 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        hc6 hc6Var = (hc6) this.f;
        String str2 = LaunchActivity.I1;
        e eVar = (e) w50.g(1, ((LaunchActivity) this.c).h0);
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
                kq7.w1(i).j4(arrayList2, false);
                kq7.w1(i).q4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = x51.b0(eVar);
                } else {
                    ?? e11Var = new e11(eVar, false);
                    e11Var.S1 = -1;
                    e11Var.W1 = "";
                    e11Var.X1 = new ArrayList();
                    e11Var.Z1 = "";
                    e11Var.b2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    e11Var.c2 = arrayList3;
                    e11Var.t2 = -1;
                    e11Var.w2 = -5;
                    e11Var.R1 = str;
                    e11Var.T1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        e11Var.W1 = tL_textWithEntities.text;
                        e11Var.X1 = tL_textWithEntities.entities;
                        e11Var.Y1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        e11Var.a2 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        e11Var.a2 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        e11Var.d2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        e11Var.S1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().L0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                qp7 qp7Var = (qp7) arrayList4.get(i2);
                                if (qp7Var.a == e11Var.S1) {
                                    e11Var.W1 = qp7Var.b;
                                    e11Var.X1 = qp7Var.c;
                                    e11Var.Y1 = qp7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    e11Var.W0();
                    eVar.showDialog(e11Var);
                    hc6Var.run();
                    return;
                }
            } else {
                b0 = x51.b0(eVar);
            }
            hc6Var.run();
            return;
        } catch (Exception e) {
            mk4.g(e, true);
            return;
        }
        ayb.v(null, 2131747778, b0, null);
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk7.f():void");
    }

    private final void g() {
        ((View) this.d).removeOnAttachStateChangeListener((x28) this.e);
        ((e38) this.c).n((w28) this.f, this.b);
    }

    private final void h() {
        hda hdaVar = (hda) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == hdaVar.I) {
            hdaVar.d = arrayList;
            hdaVar.e = arrayList2;
            hdaVar.L = arrayList3;
            hdaVar.f.f(arrayList, null);
            hdaVar.H = false;
            hdaVar.f();
            hdaVar.F();
        }
    }

    private final void i() {
        boolean[] zArr = (boolean[]) this.d;
        qhe qheVar = (qhe) this.e;
        bvc bvcVar = (bvc) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                qheVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = mfe.h(i).f();
        if (f != null) {
            f.emoji_status = bvcVar.emoji_status;
            e38.f(i).k(e38.v5, f);
            kq7.w1(i).E5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            qheVar.a(null);
        }
    }

    private final void j() {
        int i;
        TL_account.inputSimStatus inputsimstatus;
        String str;
        String str2;
        c4b c4bVar = (c4b) this.c;
        int i2 = this.b;
        o oVar = (o) this.f;
        String r = kl4.r((String) this.d, "|", (String) this.e);
        if (!r.equals(c4bVar.X)) {
            c4bVar.X = r;
            Context context = a.b;
            String a = c4bVar.a();
            if (i2 > 0) {
                i = i2;
            } else {
                i = c4bVar.d;
            }
            g4b d = h4b.d(i, context, a);
            TL_account.inputSimInfo inputsiminfo = null;
            if (!d.b && (inputsimstatus = d.a) != null) {
                if (c4bVar.a) {
                    str2 = "recovery";
                } else {
                    str2 = "bind";
                }
                inputsimstatus.trigger = str2;
                inputsimstatus.seq = c4bVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
            } else {
                inputsimstatus = null;
            }
            c4bVar.Z = inputsimstatus;
            je8 e = f4b.e(a.b);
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
            c4bVar.Y = inputsiminfo;
        }
        an.h3(new kta(oVar, c4bVar.Y, c4bVar.Z, (byte) 7));
    }

    private final void k() {
        int i;
        int i2;
        p6b p6bVar = (p6b) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        vh7 vh7Var = (vh7) this.e;
        wf2 wf2Var = (wf2) this.f;
        int[] iArr = p6bVar.e;
        RLottieNative[] rLottieNativeArr = p6bVar.h1;
        if (p6bVar.Y0) {
            an.h3(new n6b(p6bVar, (byte) 2));
            return;
        }
        boolean z = false;
        int i3 = 0;
        while (true) {
            int length = rLottieNativeArr.length;
            i = this.b;
            if (i3 >= length) {
                break;
            }
            if (rLottieNativeArr[i3] == null) {
                if (i3 == 0) {
                    i2 = 1;
                } else if (i3 == 1) {
                    i2 = 8;
                } else if (i3 == 2) {
                    i2 = 14;
                } else if (i3 == 3) {
                    i2 = 20;
                } else {
                    i2 = 2;
                }
                if (i2 < tL_messages_stickerSet.documents.size()) {
                    TLRPC.Document document = tL_messages_stickerSet.documents.get(i2);
                    hk4.I(mfe.w0);
                    String z2 = an.z2(hk4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        an.h3(new o6b(document, i, vh7Var, wf2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i3] = RLottieNative.b(z2, iArr, null, null);
                        p6bVar.i1[i3] = iArr[0];
                    }
                }
            }
            i3++;
        }
        if (z) {
            an.h3(new n6b(p6bVar, (byte) 3));
        } else {
            an.h3(new p89(p6bVar, i, wf2Var, (byte) 16));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tk7.run():void");
    }

    public tk7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public tk7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public tk7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public tk7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
