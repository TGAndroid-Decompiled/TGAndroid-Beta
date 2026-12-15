package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
public final class ny8 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ny8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        Object[] objArr;
        String str;
        d9a d9aVar;
        boolean[] zArr;
        ekd ekdVar;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        idb j;
        ekd ekdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        w0b w0bVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.s7;
                e41.e();
                v11.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.s7;
                long j2 = profileActivity.e1;
                long j3 = profileActivity.E1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.H2;
                if (channelParticipant != null) {
                    tL_chatBannedRights = channelParticipant.banned_rights;
                } else {
                    tL_chatBannedRights = null;
                }
                xf2 xf2Var = new xf2(j2, j3, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
                xf2Var.Y0 = new jz8(profileActivity, chat, xf2Var);
                profileActivity.presentFragment(xf2Var);
                return;
            case 2:
                j69 j69Var = (j69) this.b;
                v64 v64Var = (v64) this.c;
                if (j69Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, j69Var.getValue());
                    qj6 qj6Var = (qj6) v64Var.b;
                    TLRPC.User user = (TLRPC.User) v64Var.c;
                    if (qj6Var.getLocationController().h(qj6Var.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(qj6Var.getParentActivity());
                        alertDialog$Builder.a.S = ki6.M0(2131745087, null);
                        alertDialog$Builder.a.U = ki6.M0(2131745088, null);
                        alertDialog$Builder.j(ki6.M0(2131745089, null), new wf(qj6Var, user, max, (byte) 8));
                        alertDialog$Builder.g(ki6.M0(2131752564, null), null);
                        qj6Var.showDialog(alertDialog$Builder.a);
                        objArr = null;
                    } else {
                        qj6Var.O.M = true;
                        qj6Var.c.setImageResource(2131232221);
                        qj6Var.s0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        qj6Var.getLocationController().o(max, qj6Var.m0, true);
                        objArr = 1;
                    }
                    if (objArr != null) {
                        j69Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                w69 w69Var = (w69) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = w69Var.a[0].getText().toString();
                String obj2 = w69Var.a[3].getText().toString();
                String obj3 = w69Var.a[2].getText().toString();
                String obj4 = w69Var.a[1].getText().toString();
                String obj5 = w69Var.a[4].getText().toString();
                try {
                    if (w69Var.w == 3) {
                        fd6 a = r69.a();
                        a.o(w69Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        w69Var.c0(context, a.c().e());
                        return;
                    }
                    if (!TextUtils.isEmpty(obj)) {
                        sb.append("server=");
                        sb.append(URLEncoder.encode(obj, "UTF-8"));
                    }
                    if (!TextUtils.isEmpty(obj4)) {
                        if (sb.length() != 0) {
                            sb.append("&");
                        }
                        sb.append("port=");
                        sb.append(URLEncoder.encode(obj4, "UTF-8"));
                    }
                    if (w69Var.w == 2) {
                        str = "https://t.me/proxy?";
                        if (sb.length() != 0) {
                            sb.append("&");
                        }
                        sb.append("secret=");
                        sb.append(URLEncoder.encode(obj5, "UTF-8"));
                    } else {
                        str = "https://t.me/socks?";
                        if (!TextUtils.isEmpty(obj3)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("user=");
                            sb.append(URLEncoder.encode(obj3, "UTF-8"));
                        }
                        if (!TextUtils.isEmpty(obj2)) {
                            if (sb.length() != 0) {
                                sb.append("&");
                            }
                            sb.append("pass=");
                            sb.append(URLEncoder.encode(obj2, "UTF-8"));
                        }
                    }
                    if (sb.length() != 0) {
                        w69Var.c0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                r79 r79Var = (r79) this.b;
                Context context2 = (Context) this.c;
                Uri C0 = bm.C0(r79Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        bm.X(context2).startActivityForResult(Intent.createChooser(intent, r79Var.k0.getText()), 500);
                        return;
                    } catch (ActivityNotFoundException e) {
                        e.printStackTrace();
                        return;
                    }
                }
                return;
            case 5:
                Intent intent2 = new Intent("android.intent.action.SEND");
                intent2.setType("text/plain");
                intent2.putExtra("android.intent.extra.TEXT", (String) this.b);
                Intent createChooser = Intent.createChooser(intent2, ki6.M0(2131745092, null));
                createChooser.setFlags(268435456);
                ((Context) this.c).startActivity(createChooser);
                return;
            case 6:
                ne9 ne9Var = (ne9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = ne9Var.O1;
                if (!arrayList.isEmpty()) {
                    g75 g75Var = ne9Var.R1;
                    if (!g75Var.R) {
                        g75Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList.get(i2);
                            i2++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(si3.n(tL_myBoost.peer)));
                        }
                        xo0.a(chat2.id, arrayList2, new tv0(ne9Var, chat2, arrayList2, hashSet, (byte) 18), new ob7(ne9Var, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                jm9 jm9Var = (jm9) this.b;
                im9 im9Var = (im9) this.c;
                v06 I = v06.I(jm9Var.c, jm9Var.H0, jm9Var.R1);
                I.b(2131231898, ki6.M0(2131745778, null), new em9(im9Var, (byte) 3), false);
                I.b(2131231896, ki6.M0(2131745782, null), new em9(im9Var, (byte) 4), false);
                I.b(2131231897, ki6.M0(2131745780, null), new em9(im9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, bm.M(-8.0f));
                I.c0();
                return;
            case 8:
                ((wp9) this.b).l0((Context) this.c, view);
                return;
            case 9:
                d9a d9aVar2 = (d9a) this.b;
                Context context3 = (Context) this.c;
                if (d9aVar2.x == null) {
                    boolean[] zArr2 = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    a1a a1aVar = new a1a(d9aVar2, zArr2, (byte) 3);
                    Pattern pattern = dk.a;
                    if (context3 == null) {
                        d9aVar = d9aVar2;
                        zArr = zArr2;
                    } else {
                        int v0 = gyb.v0(null, gyb.d5, false);
                        int v02 = gyb.v0(null, gyb.b5, false);
                        gyb.v0(null, gyb.sj, false);
                        gyb.v0(null, gyb.wj, false);
                        gyb.v0(null, gyb.y8, false);
                        gyb.v0(null, gyb.A8, false);
                        gyb.v0(null, gyb.c6, false);
                        int v03 = gyb.v0(null, gyb.Bi, false);
                        int v04 = gyb.v0(null, gyb.xi, false);
                        int v05 = gyb.v0(null, gyb.zi, false);
                        ekd ekdVar3 = new ekd(context3, (cyb) null);
                        ((vy0) ekdVar3.a).u0 = false;
                        ry7 ry7Var = new ry7(context3, null);
                        ry7Var.setTextColor(v0);
                        ry7Var.setTextOffset(bm.M(10.0f));
                        ry7Var.setItemCount(5);
                        ry7 ry7Var2 = new ry7(context3, null);
                        ry7Var2.setItemCount(5);
                        ry7Var2.setTextColor(v0);
                        ry7Var2.setTextOffset(-bm.M(10.0f));
                        ry7 ry7Var3 = new ry7(context3, null);
                        ry7Var3.setItemCount(5);
                        ry7Var3.setTextColor(v0);
                        ry7Var3.setTextOffset(-bm.M(34.0f));
                        ui uiVar = new ui(context3, ry7Var, ry7Var2, ry7Var3, (byte) 4);
                        uiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        uiVar.addView(frameLayout, l3f.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(ki6.M0(2131745160, null));
                        textView.setTextColor(v0);
                        zu2.r(textView, 1, 20.0f);
                        frameLayout.addView(textView, l3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        uiVar.addView(linearLayout, l3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context3, (byte) 4);
                        linearLayout.addView(ry7Var, l3f.l(0.5f, 0, 270));
                        ry7Var.setMinValue(0);
                        ry7Var.setMaxValue(365);
                        ry7Var.setWrapSelectorWheel(false);
                        ry7Var.setFormatter(new vg((byte) 4));
                        cf cfVar = new cf(ry7Var, ry7Var2, ry7Var3, (byte) 2);
                        ry7Var.setOnValueChangedListener(cfVar);
                        ry7Var2.setMinValue(0);
                        ry7Var2.setMaxValue(23);
                        linearLayout.addView(ry7Var2, l3f.l(0.2f, 0, 270));
                        ry7Var2.setFormatter(new vg((byte) 5));
                        ry7Var2.setOnValueChangedListener(cfVar);
                        ry7Var3.setMinValue(0);
                        ry7Var3.setMaxValue(59);
                        ry7Var3.setValue(0);
                        ry7Var3.setFormatter(new vg((byte) 6));
                        linearLayout.addView(ry7Var3, l3f.l(0.3f, 0, 270));
                        ry7Var3.setOnValueChangedListener(cfVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            ekdVar = ekdVar3;
                            long j4 = currentTimeMillis * 1000;
                            d9aVar = d9aVar2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            zArr = zArr2;
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                ry7Var3.setValue(calendar.get(12));
                                ry7Var2.setValue(calendar.get(11));
                                ry7Var.setValue(timeInMillis);
                            }
                        } else {
                            d9aVar = d9aVar2;
                            zArr = zArr2;
                            ekdVar = ekdVar3;
                        }
                        dk.g(null, null, 0L, 0L, 0, ry7Var, ry7Var2, ry7Var3);
                        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(bm.o());
                        int M = bm.M(8.0f);
                        acVar.setBackgroundDrawable(gyb.g0(M, M, M, M, v04, v05, v05));
                        acVar.setText(ki6.M0(2131745162, null));
                        uiVar.addView(acVar, l3f.t(-1, 48, 83, 16, 15, 16, 16));
                        ekd ekdVar4 = ekdVar;
                        ekdVar2 = ekdVar4;
                        acVar.setOnClickListener(new rg(ry7Var, ry7Var2, ry7Var3, calendar, a1aVar, ekdVar4, (byte) 1));
                        vy0 vy0Var = (vy0) ekdVar2.a;
                        vy0Var.N = uiVar;
                        vy0Var.show();
                        vy0Var.o0(v02);
                        vy0Var.H(v02);
                    }
                    bg bgVar = new bg(d9aVar, zArr, (byte) 14);
                    vy0 vy0Var2 = (vy0) ekdVar2.a;
                    vy0Var2.G0 = bgVar;
                    vy0Var2.show();
                    d9aVar.x = vy0Var2;
                    d9aVar.a(false);
                    return;
                }
                return;
            case 10:
                iba ibaVar = (iba) this.b;
                u71 u71Var = (u71) this.c;
                HashSet hashSet2 = ibaVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = ibaVar.P1.l;
                        int size2 = arrayList4.size();
                        int i3 = 0;
                        while (true) {
                            if (i3 < size2) {
                                Object obj7 = arrayList4.get(i3);
                                i3++;
                                savedStarGift = (TL_stars.SavedStarGift) obj7;
                                int i4 = savedStarGift.msg_id;
                                if (i4 != 0) {
                                    if (i4 == longValue) {
                                    }
                                }
                                if (savedStarGift.saved_id == longValue) {
                                }
                            } else {
                                savedStarGift = null;
                            }
                        }
                        if (savedStarGift != null) {
                            arrayList3.add(savedStarGift);
                        }
                    }
                    u71Var.a(arrayList3);
                    ibaVar.dismiss();
                    return;
                }
                return;
            case 11:
                x6b x6bVar = ((hba) this.b).c.P1;
                x6bVar.e = !x6bVar.e;
                ((gba) this.c).run();
                x6bVar.k(true);
                return;
            case 12:
                lba lbaVar = (lba) this.b;
                tt7 tt7Var = (tt7) this.c;
                if (lbaVar.Q1.g() != 0) {
                    tt7Var.a(new ArrayList(lbaVar.R1.values()));
                    lbaVar.dismiss();
                    return;
                }
                return;
            case 13:
                ida idaVar = (ida) this.b;
                wo9 wo9Var = (wo9) this.c;
                o61 o61Var = idaVar.l1;
                if (o61Var.e0 && !o61Var.R) {
                    bm.w1(idaVar.i1);
                    o61Var.setLoading(true);
                    wo9Var.a(idaVar.u1);
                    return;
                }
                return;
            case 14:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.J0.run();
                Integer num = (Integer) view.getTag();
                if (num.intValue() == 0) {
                    i = 7;
                } else if (num.intValue() == 1) {
                    i = 90;
                } else if (num.intValue() == 2) {
                    i = 183;
                } else if (num.intValue() == 3) {
                    i = 365;
                } else {
                    i = 0;
                }
                TL_account.setAuthorizationTTL setauthorizationttl = new TL_account.setAuthorizationTTL();
                setauthorizationttl.authorization_ttl_days = i;
                sessionsActivity.s = i;
                gka gkaVar = sessionsActivity.a;
                if (gkaVar != null) {
                    gkaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new eh2((byte) 0));
                return;
            case 15:
                eva evaVar = (eva) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        evaVar.W(s7Var.getFilter());
                        return;
                    }
                }
                return;
            case 16:
                oya oyaVar = (oya) this.b;
                nya nyaVar = (nya) this.c;
                String str2 = nyaVar.a;
                if (!nyaVar.m0) {
                    if (!nyaVar.o0) {
                        if (nyaVar.n0) {
                            DictationAsr.V(str2);
                            if (DictationAsr.C()) {
                                DictationAsr.r0(str2);
                            } else {
                                DictationAsr.t0(str2, true);
                            }
                        } else {
                            DictationAsr.v(nyaVar.I, str2);
                        }
                    }
                } else if (DictationAsr.C()) {
                    DictationAsr.r0(str2);
                } else {
                    DictationAsr.t0(str2, !DictationAsr.G(str2));
                }
                nyaVar.f();
                oyaVar.k0();
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(m9b.L0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 18:
                a1b a1bVar = (a1b) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                u0b u0bVar = a1bVar.f2;
                int i5 = a1bVar.q2;
                if (i5 == 2) {
                    u0bVar.setPreviewingAttributes(arrayList5);
                    a1bVar.W0(1);
                    return;
                } else if (i5 == 1) {
                    w0b w0bVar2 = new w0b(u0bVar.getUpgradeBackdropAttribute(), u0bVar.getUpgradePatternAttribute(), u0bVar.getUpgradeImageViewAttribute());
                    a1bVar.k2 = w0bVar2;
                    u0bVar.setPreviewAttributes(w0bVar2);
                    a1bVar.W0(2);
                    return;
                } else {
                    return;
                }
            case 19:
                w0b w0bVar3 = (w0b) this.c;
                a1b a1bVar2 = ((v0b) this.b).Q;
                int i6 = a1bVar2.q2;
                u0b u0bVar2 = a1bVar2.f2;
                if (i6 == 1) {
                    a1bVar2.k2 = new w0b(u0bVar2.getUpgradeBackdropAttribute(), u0bVar2.getUpgradePatternAttribute(), u0bVar2.getUpgradeImageViewAttribute());
                    a1bVar2.W0(2);
                }
                int i7 = a1bVar2.a2.s;
                w0b w0bVar4 = a1bVar2.k2;
                if (w0bVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = w0bVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = w0bVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = w0bVar4.b;
                    if (i7 == 1) {
                        w0bVar = new w0b(w0bVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        w0bVar = new w0b(stargiftattributebackdrop, w0bVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        w0bVar = new w0b(stargiftattributebackdrop, stargiftattributepattern, w0bVar3.c);
                    }
                }
                a1bVar2.k2 = w0bVar;
                u0bVar2.setPreviewAttributes(w0bVar);
                a1bVar2.Y0();
                return;
            case 20:
                ((v4b) this.b).q2((CharSequence) this.c);
                return;
            case 21:
                v4b v4bVar = (v4b) this.b;
                boolean z2 = !v4bVar.v3;
                v4bVar.v3 = z2;
                ((dj2) this.c).c(z2, true);
                return;
            case 22:
                v11.w(((v4b) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                return;
            case 23:
                v11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                return;
            case 24:
                vbb vbbVar = ((abb) this.b).e0;
                vbbVar.getOrCreateStoryViewer().G(vbbVar.getParentActivity(), ((sbb) this.c).b(), vbbVar.D0, mgb.a(vbbVar.T));
                return;
            case 25:
                ebb ebbVar = (ebb) this.b;
                hb6 hb6Var = (hb6) this.c;
                int i8 = ebbVar.c;
                fbb fbbVar = ebbVar.d;
                qo4 qo4Var = ebbVar.a;
                if (qo4Var.c) {
                    ArrayList arrayList6 = fbbVar.n;
                    xg0 xg0Var = fbbVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            if (i9 == i8 || !((ebb) arrayList6.get(i9)).a.c || !((ebb) arrayList6.get(i9)).a.b) {
                                i9++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    fbbVar.f();
                    if (z) {
                        bm.C3(qo4Var);
                        return;
                    }
                    qo4Var.setChecked(!qo4Var.b);
                    hb6Var.n = qo4Var.b;
                    fbbVar.b.z();
                    if (fbbVar.r.c > 0 && i8 < xg0Var.d.size()) {
                        ((hb6) xg0Var.d.get(i8)).n = qo4Var.b;
                        xg0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                ldb ldbVar = (ldb) this.b;
                u62 u62Var = (u62) this.c;
                idb[] idbVarArr = ldbVar.I;
                if (idbVarArr != null && idbVarArr.length != 0 && ldbVar.J != null && (j = ldbVar.j(ldbVar.o0, ldbVar.p0)) != null) {
                    u62Var.a(j);
                    return;
                }
                return;
            case 27:
                iz2.e().l(((oeb) this.b).r.c2);
                iz2.e().n((xcb) this.c);
                return;
            case 28:
                xib xibVar = (xib) this.b;
                veb vebVar = (veb) this.c;
                ax3 ax3Var = xibVar.P1;
                try {
                    charSequence = ((ClipboardManager) xibVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(xibVar.getContext());
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
                if (charSequence != null) {
                    ax3Var.d.setText(charSequence.toString());
                    zw3 zw3Var = ax3Var.d;
                    zw3Var.setSelection(0, zw3Var.getText().length());
                }
                vebVar.run();
                return;
            default:
                zlb zlbVar = (zlb) this.b;
                new jjb((Activity) this.c, zlbVar.c, true, zlbVar.y0, new jkb(zlbVar, (byte) 21), zlbVar.a).show();
                return;
        }
    }
}
