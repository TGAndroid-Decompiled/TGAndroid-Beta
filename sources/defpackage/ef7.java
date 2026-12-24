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
public final class ef7 implements Runnable {
    public final byte a;
    public final int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ef7(int i, Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    private final void a() {
        long n;
        ud6 ud6Var;
        k0c k0cVar;
        int i;
        float f;
        String str;
        int i2;
        int i3;
        cv4 cv4Var = (cv4) this.c;
        gv4 gv4Var = (gv4) this.d;
        TextView textView = gv4Var.n;
        ud6 ud6Var2 = (ud6) this.e;
        k0c k0cVar2 = (k0c) this.f;
        TL_fragment.TL_collectibleInfo tL_collectibleInfo = cv4Var.h1;
        TLRPC.Peer peer = tL_collectibleInfo.assigned_to;
        if (peer == null) {
            n = 0;
        } else {
            n = qi3.n(peer);
        }
        hu huVar = new hu(cv4Var, n, (byte) 16);
        if (gv4Var.w == n) {
            ud6Var = ud6Var2;
            k0cVar = k0cVar2;
        } else {
            gv4Var.w = n;
            boolean isLaidOut = gv4Var.isLaidOut();
            int i4 = ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
            View view = gv4Var.s;
            gv4Var.s = null;
            gv4Var.r = null;
            if (view != null) {
                if (isLaidOut) {
                    view.setClickable(false);
                    ud6Var = ud6Var2;
                    k0cVar = k0cVar2;
                    view.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(320L).setInterpolator(a73.h).withEndAction(new pi4(gv4Var, view, (byte) 12)).start();
                } else {
                    ud6Var = ud6Var2;
                    k0cVar = k0cVar2;
                    gv4Var.removeView(view);
                }
            } else {
                ud6Var = ud6Var2;
                k0cVar = k0cVar2;
            }
            if (n != 0) {
                TLObject d2 = pk7.u1(this.b).d2(n);
                if (d2 instanceof TLRPC.User) {
                    str = moc.k((TLRPC.User) d2, true);
                } else if (d2 instanceof TLRPC.Chat) {
                    str = ((TLRPC.Chat) d2).title;
                } else {
                    str = "";
                }
                int M = bm.M(16.0f);
                int M2 = bm.M(2.0f);
                int i5 = M + (M2 << 1);
                i = 2;
                f = 1.0f;
                LinearLayout linearLayout = new LinearLayout(gv4Var.getContext());
                linearLayout.setOrientation(0);
                linearLayout.setGravity(16);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gv4Var.r = gradientDrawable;
                gradientDrawable.setCornerRadius(i5 / 2.0f);
                GradientDrawable gradientDrawable2 = gv4Var.r;
                int[] iArr = gv4Var.M;
                String str2 = str;
                gradientDrawable2.setColor(fp2.f(0.25f, iArr[1], iArr[2]));
                linearLayout.setBackground(gv4Var.r);
                linearLayout.setOnClickListener(new th3(huVar, (byte) 22));
                mf0 mf0Var = new mf0(gv4Var.getContext());
                mf0Var.setRoundRadius(M / 2);
                ad0 ad0Var = new ad0((k0c) null);
                ad0Var.k(d2);
                mf0Var.g(d2, ad0Var);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(M, M);
                layoutParams.gravity = 16;
                layoutParams.leftMargin = M2;
                linearLayout.addView(mf0Var, layoutParams);
                TextView textView2 = new TextView(gv4Var.getContext());
                textView2.setTextColor(-1);
                textView2.setTextSize(1, 11.0f);
                textView2.setSingleLine();
                textView2.setEllipsize(TextUtils.TruncateAt.END);
                textView2.setText(sy3.m(bm.W2(wi6.a0(null, null, 2131750460, str2)), textView2.getPaint().getFontMetricsInt(), false, null, 0));
                textView2.setTranslationY(-bm.M(1.0f));
                linearLayout.addView(textView2, n6f.s(-2, -2, 16, 5.67f, 0.0f, 8.0f, 0.0f));
                FrameLayout.LayoutParams d = n6f.d(-2, -2.0f, 49, 32.0f, 137.3f, 32.0f, 0.0f);
                d.height = i5;
                gv4Var.addView(linearLayout, d);
                gv4Var.s = linearLayout;
            } else {
                i = 2;
                f = 1.0f;
            }
            gv4Var.b();
            gv4Var.requestLayout();
            if (isLaidOut) {
                LinearLayout linearLayout2 = gv4Var.s;
                if (linearLayout2 != null) {
                    linearLayout2.setAlpha(0.0f);
                    gv4Var.s.setScaleX(0.8f);
                    gv4Var.s.setScaleY(0.8f);
                    float f2 = f;
                    gv4Var.s.animate().alpha(f2).scaleX(f2).scaleY(f2).setDuration(320L).setInterpolator(a73.h).start();
                }
                float f3 = (gv4Var.y + i4) - ((FrameLayout.LayoutParams) textView.getLayoutParams()).topMargin;
                ValueAnimator valueAnimator = gv4Var.E;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                if (f3 != 0.0f) {
                    gv4Var.y = f3;
                    gv4Var.h.setTranslationY(gv4Var.x + f3);
                    textView.setTranslationY(f3);
                    gv4Var.invalidate();
                    float[] fArr = new float[i];
                    fArr[0] = f3;
                    fArr[1] = 0.0f;
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(fArr);
                    gv4Var.E = ofFloat;
                    ofFloat.addUpdateListener(new dv4(gv4Var, (byte) 1));
                    gv4Var.E.setDuration(320L);
                    gv4Var.E.setInterpolator(a73.h);
                    gv4Var.E.start();
                }
            }
        }
        if (tL_collectibleInfo.is_assigned_to_my_wallet) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        ud6 ud6Var3 = ud6Var;
        ud6Var3.setVisibility(i2);
        if (tL_collectibleInfo.assigned_to == null) {
            i3 = 2131750443;
        } else {
            i3 = 2131750466;
        }
        ud6Var3.setText(bm.H2(bm.R2(wi6.M0(i3, null), -1, 0, new mn4(cv4Var, (byte) 9), k0cVar), true));
    }

    private final void b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.b():void");
    }

    private final void c() {
        j41 b0;
        ArrayList<TLRPC.User> arrayList;
        ArrayList<TLRPC.Chat> arrayList2;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        n86 n86Var = (n86) this.f;
        String str2 = LaunchActivity.G1;
        e eVar = (e) o40.h(1, ((LaunchActivity) this.c).e0);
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
                pk7.u1(i).f4(arrayList2, false);
                pk7.u1(i).m4(arrayList, false);
                if (z && ((TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite).peers.isEmpty()) {
                    b0 = j41.b0(eVar);
                } else {
                    ?? sz0Var = new sz0(eVar, false);
                    sz0Var.P1 = -1;
                    sz0Var.T1 = "";
                    sz0Var.U1 = new ArrayList();
                    sz0Var.W1 = "";
                    sz0Var.Y1 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    sz0Var.Z1 = arrayList3;
                    sz0Var.q2 = -1;
                    sz0Var.t2 = -5;
                    sz0Var.O1 = str;
                    sz0Var.Q1 = chatlist_chatlistinvite;
                    arrayList3.clear();
                    if (z) {
                        TL_chatlists.TL_chatlists_chatlistInvite tL_chatlists_chatlistInvite2 = (TL_chatlists.TL_chatlists_chatlistInvite) chatlist_chatlistinvite;
                        TLRPC.TL_textWithEntities tL_textWithEntities = tL_chatlists_chatlistInvite2.title;
                        sz0Var.T1 = tL_textWithEntities.text;
                        sz0Var.U1 = tL_textWithEntities.entities;
                        sz0Var.V1 = tL_chatlists_chatlistInvite2.title_noanimate;
                        sz0Var.X1 = tL_chatlists_chatlistInvite2.peers;
                    } else if (chatlist_chatlistinvite instanceof TL_chatlists.TL_chatlists_chatlistInviteAlready) {
                        TL_chatlists.TL_chatlists_chatlistInviteAlready tL_chatlists_chatlistInviteAlready2 = (TL_chatlists.TL_chatlists_chatlistInviteAlready) chatlist_chatlistinvite;
                        sz0Var.X1 = tL_chatlists_chatlistInviteAlready2.missing_peers;
                        sz0Var.a2 = tL_chatlists_chatlistInviteAlready2.already_peers;
                        sz0Var.P1 = tL_chatlists_chatlistInviteAlready2.filter_id;
                        ArrayList arrayList4 = eVar.getMessagesController().I0;
                        if (arrayList4 != null) {
                            while (true) {
                                if (i2 >= arrayList4.size()) {
                                    break;
                                }
                                vj7 vj7Var = (vj7) arrayList4.get(i2);
                                if (vj7Var.a == sz0Var.P1) {
                                    sz0Var.T1 = vj7Var.b;
                                    sz0Var.U1 = vj7Var.c;
                                    sz0Var.V1 = vj7Var.n;
                                    break;
                                }
                                i2++;
                            }
                        }
                    }
                    sz0Var.W0();
                    eVar.showDialog(sz0Var);
                    n86Var.run();
                    return;
                }
            } else {
                b0 = j41.b0(eVar);
            }
            n86Var.run();
            return;
        } catch (Exception e) {
            zf4.g(e, true);
            return;
        }
        m0c.x(null, 2131747806, b0, null);
    }

    private final void d() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        n86 n86Var = (n86) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLRPC.Updates updates = (TLRPC.Updates) this.f;
        String str = LaunchActivity.G1;
        ArrayList arrayList = launchActivity.e0;
        if (!launchActivity.isFinishing()) {
            try {
                n86Var.run();
            } catch (Exception e) {
                zf4.g(e, true);
            }
            if (tL_error == null) {
                if (launchActivity.p0 != null && updates != null && !updates.chats.isEmpty()) {
                    TLRPC.Chat chat = updates.chats.get(0);
                    chat.left = false;
                    chat.kicked = false;
                    int i = this.b;
                    pk7.u1(i).m4(updates.users, false);
                    pk7.u1(i).f4(updates.chats, false);
                    Bundle bundle = new Bundle();
                    bundle.putLong("chat_id", chat.id);
                    if (arrayList.isEmpty() || pk7.u1(i).C(bundle, (e) o40.h(1, arrayList), null, null)) {
                        zv1 zv1Var = new zv1(bundle);
                        xw7.f(i).k(xw7.s, new Object[0]);
                        ((ActionBarLayout) launchActivity.O()).T(zv1Var, false, true);
                        return;
                    }
                    return;
                }
                return;
            }
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
            String M0 = wi6.M0(2131689472, null);
            de deVar = alertDialog$Builder.a;
            deVar.S = M0;
            if (tL_error.text.startsWith("FLOOD_WAIT")) {
                deVar.U = wi6.M0(2131750638, null);
            } else if (tL_error.text.equals("USERS_TOO_MUCH")) {
                deVar.U = wi6.M0(2131748748, null);
            } else {
                deVar.U = wi6.M0(2131748747, null);
            }
            alertDialog$Builder.j(wi6.M0(2131747424, null), null);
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
        de deVar = (de) this.f;
        String str = LaunchActivity.G1;
        if (!launchActivity.isFinishing()) {
            if (tLObject != null && launchActivity.p0 != null) {
                TLRPC.TL_messages_historyImportParsed tL_messages_historyImportParsed = (TLRPC.TL_messages_historyImportParsed) tLObject;
                Bundle j = xu2.j("onlySelect", true);
                j.putString("importTitle", tL_messages_historyImportParsed.title);
                j.putBoolean("allowSwitchAccount", true);
                if (tL_messages_historyImportParsed.pm) {
                    j.putInt("dialogsType", 12);
                } else if (tL_messages_historyImportParsed.group) {
                    j.putInt("dialogsType", 11);
                } else {
                    String uri2 = uri.toString();
                    Iterator it = pk7.u1(i).n4.U3.f.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            if (uri2.contains((String) it.next())) {
                                j.putInt("dialogsType", 12);
                                z = true;
                                break;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    }
                    if (!z) {
                        Iterator it2 = pk7.u1(i).n4.T3.f.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            } else if (uri2.contains((String) it2.next())) {
                                j.putInt("dialogsType", 11);
                                z = true;
                                break;
                            }
                        }
                        if (!z) {
                            j.putInt("dialogsType", 13);
                        }
                    }
                }
                if (SecretMediaViewer.e() && SecretMediaViewer.d().s) {
                    SecretMediaViewer.d().c(false, false);
                } else if (PhotoViewer.D0() && PhotoViewer.s0().W0()) {
                    PhotoViewer.s0().C(false, true);
                } else if (o.F() && o.u().W) {
                    o.u().l(false, true);
                }
                xnb.w();
                jg5 jg5Var = jg5.o5;
                if (jg5Var != null) {
                    jg5Var.dismiss();
                }
                y1a y1aVar = y1a.Q0;
                if (y1aVar != null) {
                    y1aVar.dismiss();
                }
                if (bm.S1()) {
                    launchActivity.p0.V(true, true);
                    launchActivity.r0.V(true, true);
                }
                om3 om3Var = new om3(j);
                om3Var.E2 = launchActivity;
                if (!bm.S1() ? !(launchActivity.p0.getFragmentStack().size() <= 1 || !(launchActivity.p0.getFragmentStack().get(launchActivity.p0.getFragmentStack().size() - 1) instanceof qq6)) : !(launchActivity.q0.getFragmentStack().isEmpty() || !(launchActivity.q0.getFragmentStack().get(launchActivity.q0.getFragmentStack().size() - 1) instanceof qq6))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ((ActionBarLayout) launchActivity.O()).T(om3Var, z2, false);
            } else {
                ArrayList arrayList = launchActivity.X;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    launchActivity.X = arrayList;
                }
                arrayList.add(0, launchActivity.Y);
                launchActivity.Y = null;
                launchActivity.k0(true);
            }
            try {
                deVar.dismiss();
            } catch (Exception e) {
                zf4.g(e, true);
            }
        }
    }

    private final void f() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.f():void");
    }

    private final void g() {
        ((View) this.d).removeOnAttachStateChangeListener((qw7) this.e);
        ((xw7) this.c).n((pw7) this.f, this.b);
    }

    private final void h() {
        f6a f6aVar = (f6a) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        if (this.b == f6aVar.F) {
            f6aVar.d = arrayList;
            f6aVar.e = arrayList2;
            f6aVar.I = arrayList3;
            f6aVar.f.f(arrayList, null);
            f6aVar.E = false;
            f6aVar.f();
            f6aVar.F();
        }
    }

    private final void i() {
        boolean[] zArr = (boolean[]) this.d;
        cqc cqcVar = (cqc) this.e;
        TLMethod_account_updateEmojiStatus tLMethod_account_updateEmojiStatus = (TLMethod_account_updateEmojiStatus) this.f;
        if (!(((TLObject) this.c) instanceof TLRPC.TL_boolTrue)) {
            if (!zArr[0]) {
                zArr[0] = true;
                cqcVar.a("SERVER_ERROR");
                return;
            }
            return;
        }
        int i = this.b;
        TLRPC.User f = znc.h(i).f();
        if (f != null) {
            f.emoji_status = tLMethod_account_updateEmojiStatus.emoji_status;
            xw7.f(i).k(xw7.u5, f);
            pk7.u1(i).A5(f.id, f.emoji_status);
        }
        if (!zArr[0]) {
            zArr[0] = true;
            cqcVar.a(null);
        }
    }

    private final void j() {
        int i;
        TL_account.inputSimStatus inputsimstatus;
        String str;
        String str2;
        swa swaVar = (swa) this.c;
        int i2 = this.b;
        p pVar = (p) this.f;
        String p = ho4.p((String) this.d, "|", (String) this.e);
        if (!p.equals(swaVar.U)) {
            swaVar.U = p;
            Context context = a.b;
            String a = swaVar.a();
            if (i2 > 0) {
                i = i2;
            } else {
                i = swaVar.d;
            }
            wwa d = xwa.d(i, context, a);
            TL_account.inputSimInfo inputsiminfo = null;
            if (!d.b && (inputsimstatus = d.a) != null) {
                if (swaVar.a) {
                    str2 = "recovery";
                } else {
                    str2 = "bind";
                }
                inputsimstatus.trigger = str2;
                inputsimstatus.seq = swaVar.w();
                inputsimstatus.check_date = (int) (System.currentTimeMillis() / 1000);
                inputsimstatus.fresh = true;
            } else {
                inputsimstatus = null;
            }
            swaVar.W = inputsimstatus;
            c88 e = vwa.e(a.b);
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
            swaVar.V = inputsiminfo;
        }
        bm.g3(new dra(pVar, swaVar.V, swaVar.W, (byte) 5));
    }

    private final void k() {
        int i;
        cza czaVar = (cza) this.c;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
        fc7 fc7Var = (fc7) this.e;
        yd2 yd2Var = (yd2) this.f;
        int[] iArr = czaVar.e;
        RLottieNative[] rLottieNativeArr = czaVar.e1;
        if (czaVar.V0) {
            bm.g3(new aza(czaVar, (byte) 2));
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
                    uf4.I(znc.t0);
                    String z2 = bm.z2(uf4.M(document, null, true, true), 0);
                    if (TextUtils.isEmpty(z2)) {
                        bm.g3(new bza(document, i, fc7Var, yd2Var, tL_messages_stickerSet, (byte) 1));
                        z = true;
                    } else {
                        rLottieNativeArr[i2] = RLottieNative.b(z2, iArr, null, null);
                        czaVar.f1[i2] = iArr[0];
                    }
                }
            }
            i2++;
        }
        if (z) {
            bm.g3(new aza(czaVar, (byte) 3));
        } else {
            bm.g3(new b29(czaVar, i, yd2Var, (byte) 14));
        }
    }

    @Override
    public final void run() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef7.run():void");
    }

    public ef7(Object obj, int i, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public ef7(Object obj, Object obj2, int i, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
        this.f = obj4;
    }

    public ef7(Object obj, Object obj2, Object obj3, int i, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
        this.f = obj4;
    }

    public ef7(Object obj, Object obj2, Object obj3, Object obj4, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = i;
    }
}
