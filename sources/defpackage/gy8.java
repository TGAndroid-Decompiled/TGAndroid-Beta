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
public final class gy8 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public gy8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        Object[] objArr;
        String str;
        x8a x8aVar;
        boolean[] zArr;
        rjd rjdVar;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        cdb j;
        rjd rjdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        q0b q0bVar = null;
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
                xf2Var.Y0 = new cz8(profileActivity, chat, xf2Var);
                profileActivity.presentFragment(xf2Var);
                return;
            case 2:
                d69 d69Var = (d69) this.b;
                s64 s64Var = (s64) this.c;
                if (d69Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, d69Var.getValue());
                    lj6 lj6Var = (lj6) s64Var.b;
                    TLRPC.User user = (TLRPC.User) s64Var.c;
                    if (lj6Var.getLocationController().h(lj6Var.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lj6Var.getParentActivity());
                        alertDialog$Builder.a.S = fi6.M0(2131745087, null);
                        alertDialog$Builder.a.U = fi6.M0(2131745088, null);
                        alertDialog$Builder.j(fi6.M0(2131745089, null), new wf(lj6Var, user, max, (byte) 8));
                        alertDialog$Builder.g(fi6.M0(2131752564, null), null);
                        lj6Var.showDialog(alertDialog$Builder.a);
                        objArr = null;
                    } else {
                        lj6Var.O.M = true;
                        lj6Var.c.setImageResource(2131232221);
                        lj6Var.s0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        lj6Var.getLocationController().o(max, lj6Var.m0, true);
                        objArr = 1;
                    }
                    if (objArr != null) {
                        d69Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                q69 q69Var = (q69) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = q69Var.a[0].getText().toString();
                String obj2 = q69Var.a[3].getText().toString();
                String obj3 = q69Var.a[2].getText().toString();
                String obj4 = q69Var.a[1].getText().toString();
                String obj5 = q69Var.a[4].getText().toString();
                try {
                    if (q69Var.w == 3) {
                        ad6 a = l69.a();
                        a.o(q69Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        q69Var.c0(context, a.c().e());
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
                    if (q69Var.w == 2) {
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
                        q69Var.c0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                l79 l79Var = (l79) this.b;
                Context context2 = (Context) this.c;
                Uri C0 = bm.C0(l79Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        bm.X(context2).startActivityForResult(Intent.createChooser(intent, l79Var.k0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, fi6.M0(2131745092, null));
                createChooser.setFlags(268435456);
                ((Context) this.c).startActivity(createChooser);
                return;
            case 6:
                he9 he9Var = (he9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = he9Var.O1;
                if (!arrayList.isEmpty()) {
                    b75 b75Var = he9Var.R1;
                    if (!b75Var.R) {
                        b75Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList.get(i2);
                            i2++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(ri3.n(tL_myBoost.peer)));
                        }
                        xo0.a(chat2.id, arrayList2, new tv0(he9Var, chat2, arrayList2, hashSet, (byte) 18), new lc7(he9Var, (byte) 27));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                dm9 dm9Var = (dm9) this.b;
                cm9 cm9Var = (cm9) this.c;
                q06 I = q06.I(dm9Var.c, dm9Var.H0, dm9Var.R1);
                I.b(2131231898, fi6.M0(2131745778, null), new yl9(cm9Var, (byte) 3), false);
                I.b(2131231896, fi6.M0(2131745782, null), new yl9(cm9Var, (byte) 4), false);
                I.b(2131231897, fi6.M0(2131745780, null), new yl9(cm9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, bm.M(-8.0f));
                I.c0();
                return;
            case 8:
                ((pp9) this.b).l0((Context) this.c, view);
                return;
            case 9:
                x8a x8aVar2 = (x8a) this.b;
                Context context3 = (Context) this.c;
                if (x8aVar2.x == null) {
                    boolean[] zArr2 = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    u0a u0aVar = new u0a(x8aVar2, zArr2, (byte) 3);
                    Pattern pattern = dk.a;
                    if (context3 == null) {
                        x8aVar = x8aVar2;
                        zArr = zArr2;
                    } else {
                        int v0 = vxb.v0(null, vxb.d5, false);
                        int v02 = vxb.v0(null, vxb.b5, false);
                        vxb.v0(null, vxb.sj, false);
                        vxb.v0(null, vxb.wj, false);
                        vxb.v0(null, vxb.y8, false);
                        vxb.v0(null, vxb.A8, false);
                        vxb.v0(null, vxb.c6, false);
                        int v03 = vxb.v0(null, vxb.Bi, false);
                        int v04 = vxb.v0(null, vxb.xi, false);
                        int v05 = vxb.v0(null, vxb.zi, false);
                        rjd rjdVar3 = new rjd(context3, (rxb) null);
                        ((vy0) rjdVar3.a).u0 = false;
                        ly7 ly7Var = new ly7(context3, null);
                        ly7Var.setTextColor(v0);
                        ly7Var.setTextOffset(bm.M(10.0f));
                        ly7Var.setItemCount(5);
                        ly7 ly7Var2 = new ly7(context3, null);
                        ly7Var2.setItemCount(5);
                        ly7Var2.setTextColor(v0);
                        ly7Var2.setTextOffset(-bm.M(10.0f));
                        ly7 ly7Var3 = new ly7(context3, null);
                        ly7Var3.setItemCount(5);
                        ly7Var3.setTextColor(v0);
                        ly7Var3.setTextOffset(-bm.M(34.0f));
                        ui uiVar = new ui(context3, ly7Var, ly7Var2, ly7Var3, (byte) 4);
                        uiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        uiVar.addView(frameLayout, x2f.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(fi6.M0(2131745160, null));
                        textView.setTextColor(v0);
                        zu2.r(textView, 1, 20.0f);
                        frameLayout.addView(textView, x2f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        uiVar.addView(linearLayout, x2f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context3, (byte) 4);
                        linearLayout.addView(ly7Var, x2f.l(0.5f, 0, 270));
                        ly7Var.setMinValue(0);
                        ly7Var.setMaxValue(365);
                        ly7Var.setWrapSelectorWheel(false);
                        ly7Var.setFormatter(new vg((byte) 4));
                        cf cfVar = new cf(ly7Var, ly7Var2, ly7Var3, (byte) 2);
                        ly7Var.setOnValueChangedListener(cfVar);
                        ly7Var2.setMinValue(0);
                        ly7Var2.setMaxValue(23);
                        linearLayout.addView(ly7Var2, x2f.l(0.2f, 0, 270));
                        ly7Var2.setFormatter(new vg((byte) 5));
                        ly7Var2.setOnValueChangedListener(cfVar);
                        ly7Var3.setMinValue(0);
                        ly7Var3.setMaxValue(59);
                        ly7Var3.setValue(0);
                        ly7Var3.setFormatter(new vg((byte) 6));
                        linearLayout.addView(ly7Var3, x2f.l(0.3f, 0, 270));
                        ly7Var3.setOnValueChangedListener(cfVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            rjdVar = rjdVar3;
                            long j4 = currentTimeMillis * 1000;
                            x8aVar = x8aVar2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            zArr = zArr2;
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                ly7Var3.setValue(calendar.get(12));
                                ly7Var2.setValue(calendar.get(11));
                                ly7Var.setValue(timeInMillis);
                            }
                        } else {
                            x8aVar = x8aVar2;
                            zArr = zArr2;
                            rjdVar = rjdVar3;
                        }
                        dk.g(null, null, 0L, 0L, 0, ly7Var, ly7Var2, ly7Var3);
                        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(bm.o());
                        int M = bm.M(8.0f);
                        acVar.setBackgroundDrawable(vxb.g0(M, M, M, M, v04, v05, v05));
                        acVar.setText(fi6.M0(2131745162, null));
                        uiVar.addView(acVar, x2f.t(-1, 48, 83, 16, 15, 16, 16));
                        rjd rjdVar4 = rjdVar;
                        rjdVar2 = rjdVar4;
                        acVar.setOnClickListener(new rg(ly7Var, ly7Var2, ly7Var3, calendar, u0aVar, rjdVar4, (byte) 1));
                        vy0 vy0Var = (vy0) rjdVar2.a;
                        vy0Var.N = uiVar;
                        vy0Var.show();
                        vy0Var.o0(v02);
                        vy0Var.H(v02);
                    }
                    bg bgVar = new bg(x8aVar, zArr, (byte) 14);
                    vy0 vy0Var2 = (vy0) rjdVar2.a;
                    vy0Var2.G0 = bgVar;
                    vy0Var2.show();
                    x8aVar.x = vy0Var2;
                    x8aVar.a(false);
                    return;
                }
                return;
            case 10:
                cba cbaVar = (cba) this.b;
                u71 u71Var = (u71) this.c;
                HashSet hashSet2 = cbaVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = cbaVar.P1.l;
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
                    cbaVar.dismiss();
                    return;
                }
                return;
            case 11:
                r6b r6bVar = ((bba) this.b).c.P1;
                r6bVar.e = !r6bVar.e;
                ((aba) this.c).run();
                r6bVar.k(true);
                return;
            case 12:
                fba fbaVar = (fba) this.b;
                nt7 nt7Var = (nt7) this.c;
                if (fbaVar.Q1.g() != 0) {
                    nt7Var.a(new ArrayList(fbaVar.R1.values()));
                    fbaVar.dismiss();
                    return;
                }
                return;
            case 13:
                cda cdaVar = (cda) this.b;
                qo9 qo9Var = (qo9) this.c;
                o61 o61Var = cdaVar.l1;
                if (o61Var.e0 && !o61Var.R) {
                    bm.w1(cdaVar.i1);
                    o61Var.setLoading(true);
                    qo9Var.a(cdaVar.u1);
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
                aka akaVar = sessionsActivity.a;
                if (akaVar != null) {
                    akaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new eh2((byte) 0));
                return;
            case 15:
                yua yuaVar = (yua) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        yuaVar.W(s7Var.getFilter());
                        return;
                    }
                }
                return;
            case 16:
                iya iyaVar = (iya) this.b;
                hya hyaVar = (hya) this.c;
                String str2 = hyaVar.a;
                if (!hyaVar.b0) {
                    if (!hyaVar.d0) {
                        if (hyaVar.c0) {
                            DictationAsr.S(str2);
                            if (DictationAsr.A()) {
                                DictationAsr.o0(str2);
                            } else {
                                DictationAsr.q0(str2, true);
                            }
                        } else {
                            DictationAsr.u(hyaVar.h, str2);
                        }
                    }
                } else if (DictationAsr.A()) {
                    DictationAsr.o0(str2);
                } else {
                    DictationAsr.q0(str2, !DictationAsr.E(str2));
                }
                hyaVar.e();
                iyaVar.j0();
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(g9b.L0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 18:
                u0b u0bVar = (u0b) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                o0b o0bVar = u0bVar.f2;
                int i5 = u0bVar.q2;
                if (i5 == 2) {
                    o0bVar.setPreviewingAttributes(arrayList5);
                    u0bVar.W0(1);
                    return;
                } else if (i5 == 1) {
                    q0b q0bVar2 = new q0b(o0bVar.getUpgradeBackdropAttribute(), o0bVar.getUpgradePatternAttribute(), o0bVar.getUpgradeImageViewAttribute());
                    u0bVar.k2 = q0bVar2;
                    o0bVar.setPreviewAttributes(q0bVar2);
                    u0bVar.W0(2);
                    return;
                } else {
                    return;
                }
            case 19:
                q0b q0bVar3 = (q0b) this.c;
                u0b u0bVar2 = ((p0b) this.b).Q;
                int i6 = u0bVar2.q2;
                o0b o0bVar2 = u0bVar2.f2;
                if (i6 == 1) {
                    u0bVar2.k2 = new q0b(o0bVar2.getUpgradeBackdropAttribute(), o0bVar2.getUpgradePatternAttribute(), o0bVar2.getUpgradeImageViewAttribute());
                    u0bVar2.W0(2);
                }
                int i7 = u0bVar2.a2.s;
                q0b q0bVar4 = u0bVar2.k2;
                if (q0bVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = q0bVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = q0bVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = q0bVar4.b;
                    if (i7 == 1) {
                        q0bVar = new q0b(q0bVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        q0bVar = new q0b(stargiftattributebackdrop, q0bVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        q0bVar = new q0b(stargiftattributebackdrop, stargiftattributepattern, q0bVar3.c);
                    }
                }
                u0bVar2.k2 = q0bVar;
                o0bVar2.setPreviewAttributes(q0bVar);
                u0bVar2.Y0();
                return;
            case 20:
                ((p4b) this.b).q2((CharSequence) this.c);
                return;
            case 21:
                p4b p4bVar = (p4b) this.b;
                boolean z2 = !p4bVar.v3;
                p4bVar.v3 = z2;
                ((dj2) this.c).c(z2, true);
                return;
            case 22:
                v11.w(((p4b) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                return;
            case 23:
                v11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                return;
            case 24:
                pbb pbbVar = ((uab) this.b).e0;
                pbbVar.getOrCreateStoryViewer().G(pbbVar.getParentActivity(), ((mbb) this.c).b(), pbbVar.D0, ggb.a(pbbVar.T));
                return;
            case 25:
                yab yabVar = (yab) this.b;
                cb6 cb6Var = (cb6) this.c;
                int i8 = yabVar.c;
                zab zabVar = yabVar.d;
                no4 no4Var = yabVar.a;
                if (no4Var.c) {
                    ArrayList arrayList6 = zabVar.n;
                    xg0 xg0Var = zabVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            if (i9 == i8 || !((yab) arrayList6.get(i9)).a.c || !((yab) arrayList6.get(i9)).a.b) {
                                i9++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    zabVar.f();
                    if (z) {
                        bm.C3(no4Var);
                        return;
                    }
                    no4Var.setChecked(!no4Var.b);
                    cb6Var.n = no4Var.b;
                    zabVar.b.z();
                    if (zabVar.r.c > 0 && i8 < xg0Var.d.size()) {
                        ((cb6) xg0Var.d.get(i8)).n = no4Var.b;
                        xg0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                fdb fdbVar = (fdb) this.b;
                u62 u62Var = (u62) this.c;
                cdb[] cdbVarArr = fdbVar.I;
                if (cdbVarArr != null && cdbVarArr.length != 0 && fdbVar.J != null && (j = fdbVar.j(fdbVar.o0, fdbVar.p0)) != null) {
                    u62Var.a(j);
                    return;
                }
                return;
            case 27:
                iz2.e().l(((ieb) this.b).r.c2);
                iz2.e().n((rcb) this.c);
                return;
            case 28:
                lib libVar = (lib) this.b;
                efb efbVar = (efb) this.c;
                xw3 xw3Var = libVar.P1;
                try {
                    charSequence = ((ClipboardManager) libVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(libVar.getContext());
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                if (charSequence != null) {
                    xw3Var.d.setText(charSequence.toString());
                    ww3 ww3Var = xw3Var.d;
                    ww3Var.setSelection(0, ww3Var.getText().length());
                }
                efbVar.run();
                return;
            default:
                nlb nlbVar = (nlb) this.b;
                new xib((Activity) this.c, nlbVar.c, true, nlbVar.y0, new xjb(nlbVar, (byte) 21), nlbVar.a).show();
                return;
        }
    }
}
