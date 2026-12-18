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
public final class g59 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public g59(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        Object[] objArr;
        String str;
        xga xgaVar;
        boolean[] zArr;
        sud sudVar;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        alb j;
        sud sudVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        p8b p8bVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.v7;
                w41.e();
                l21.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.v7;
                long j2 = profileActivity.h1;
                long j3 = profileActivity.H1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.K2;
                if (channelParticipant != null) {
                    tL_chatBannedRights = channelParticipant.banned_rights;
                } else {
                    tL_chatBannedRights = null;
                }
                ah2 ah2Var = new ah2(j2, j3, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
                ah2Var.b1 = new c69(profileActivity, chat, ah2Var);
                profileActivity.presentFragment(ah2Var);
                return;
            case 2:
                bd9 bd9Var = (bd9) this.b;
                p34 p34Var = (p34) this.c;
                if (bd9Var.N.getTag() == null) {
                    int max = (int) Math.max(1.0f, bd9Var.getValue());
                    vo6 vo6Var = (vo6) p34Var.b;
                    TLRPC.User user = (TLRPC.User) p34Var.c;
                    if (vo6Var.getLocationController().h(vo6Var.p0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(vo6Var.getParentActivity());
                        alertDialog$Builder.a.V = on6.M0(2131745051, null);
                        alertDialog$Builder.a.X = on6.M0(2131745052, null);
                        alertDialog$Builder.j(on6.M0(2131745053, null), new xf(vo6Var, user, max, (byte) 8));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                        vo6Var.showDialog(alertDialog$Builder.a);
                        objArr = null;
                    } else {
                        vo6Var.R.P = true;
                        vo6Var.c.setImageResource(2131232225);
                        vo6Var.y0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        vo6Var.getLocationController().o(max, vo6Var.p0, true);
                        objArr = 1;
                    }
                    if (objArr != null) {
                        bd9Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                od9 od9Var = (od9) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = od9Var.a[0].getText().toString();
                String obj2 = od9Var.a[3].getText().toString();
                String obj3 = od9Var.a[2].getText().toString();
                String obj4 = od9Var.a[1].getText().toString();
                String obj5 = od9Var.a[4].getText().toString();
                try {
                    if (od9Var.w == 3) {
                        ji6 a = jd9.a();
                        a.o(od9Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        od9Var.i0(context, a.c().e());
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
                    if (od9Var.w == 2) {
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
                        od9Var.i0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                ke9 ke9Var = (ke9) this.b;
                Context context2 = (Context) this.c;
                Uri C0 = cm.C0(ke9Var.k1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        cm.X(context2).startActivityForResult(Intent.createChooser(intent, ke9Var.n0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, on6.M0(2131745056, null));
                createChooser.setFlags(268435456);
                ((Context) this.c).startActivity(createChooser);
                return;
            case 6:
                il9 il9Var = (il9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = il9Var.R1;
                if (!arrayList.isEmpty()) {
                    ub5 ub5Var = il9Var.U1;
                    if (!ub5Var.U) {
                        ub5Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList.get(i2);
                            i2++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(gl3.n(tL_myBoost.peer)));
                        }
                        np0.a(chat2.id, arrayList2, new hw0(il9Var, chat2, arrayList2, hashSet, (byte) 18), new hi7(il9Var, (byte) 27));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                ht9 ht9Var = (ht9) this.b;
                gt9 gt9Var = (gt9) this.c;
                y56 I = y56.I(ht9Var.c, ht9Var.K0, ht9Var.U1);
                I.b(2131231902, on6.M0(2131745742, null), new ct9(gt9Var, (byte) 3), false);
                I.b(2131231900, on6.M0(2131745746, null), new ct9(gt9Var, (byte) 4), false);
                I.b(2131231901, on6.M0(2131745744, null), new ct9(gt9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, cm.M(-8.0f));
                I.c0();
                return;
            case 8:
                ((tw9) this.b).r0((Context) this.c, view);
                return;
            case 9:
                xga xgaVar2 = (xga) this.b;
                Context context3 = (Context) this.c;
                if (xgaVar2.x == null) {
                    boolean[] zArr2 = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    g8a g8aVar = new g8a(xgaVar2, zArr2, (byte) 4);
                    Pattern pattern = ek.a;
                    if (context3 == null) {
                        xgaVar = xgaVar2;
                        zArr = zArr2;
                    } else {
                        int v0 = j6c.v0(null, j6c.d5, false);
                        int v02 = j6c.v0(null, j6c.b5, false);
                        j6c.v0(null, j6c.sj, false);
                        j6c.v0(null, j6c.wj, false);
                        j6c.v0(null, j6c.y8, false);
                        j6c.v0(null, j6c.A8, false);
                        j6c.v0(null, j6c.c6, false);
                        int v03 = j6c.v0(null, j6c.Bi, false);
                        int v04 = j6c.v0(null, j6c.xi, false);
                        int v05 = j6c.v0(null, j6c.zi, false);
                        sud sudVar3 = new sud(context3, (f6c) null);
                        ((jz0) sudVar3.b).x0 = false;
                        s48 s48Var = new s48(context3, null);
                        s48Var.setTextColor(v0);
                        s48Var.setTextOffset(cm.M(10.0f));
                        s48Var.setItemCount(5);
                        s48 s48Var2 = new s48(context3, null);
                        s48Var2.setItemCount(5);
                        s48Var2.setTextColor(v0);
                        s48Var2.setTextOffset(-cm.M(10.0f));
                        s48 s48Var3 = new s48(context3, null);
                        s48Var3.setItemCount(5);
                        s48Var3.setTextColor(v0);
                        s48Var3.setTextOffset(-cm.M(34.0f));
                        vi viVar = new vi(context3, s48Var, s48Var2, s48Var3, (byte) 4);
                        viVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        viVar.addView(frameLayout, zdf.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(on6.M0(2131745124, null));
                        textView.setTextColor(v0);
                        xv2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, zdf.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        viVar.addView(linearLayout, zdf.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context3, (byte) 4);
                        linearLayout.addView(s48Var, zdf.l(0.5f, 0, 270));
                        s48Var.setMinValue(0);
                        s48Var.setMaxValue(365);
                        s48Var.setWrapSelectorWheel(false);
                        s48Var.setFormatter(new wg((byte) 5));
                        df dfVar = new df(s48Var, s48Var2, s48Var3, (byte) 2);
                        s48Var.setOnValueChangedListener(dfVar);
                        s48Var2.setMinValue(0);
                        s48Var2.setMaxValue(23);
                        linearLayout.addView(s48Var2, zdf.l(0.2f, 0, 270));
                        s48Var2.setFormatter(new wg((byte) 6));
                        s48Var2.setOnValueChangedListener(dfVar);
                        s48Var3.setMinValue(0);
                        s48Var3.setMaxValue(59);
                        s48Var3.setValue(0);
                        s48Var3.setFormatter(new wg((byte) 7));
                        linearLayout.addView(s48Var3, zdf.l(0.3f, 0, 270));
                        s48Var3.setOnValueChangedListener(dfVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            sudVar = sudVar3;
                            long j4 = currentTimeMillis * 1000;
                            xgaVar = xgaVar2;
                            zArr = zArr2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                s48Var3.setValue(calendar.get(12));
                                s48Var2.setValue(calendar.get(11));
                                s48Var.setValue(timeInMillis);
                            }
                        } else {
                            xgaVar = xgaVar2;
                            zArr = zArr2;
                            sudVar = sudVar3;
                        }
                        ek.g(null, null, 0L, 0L, 0, s48Var, s48Var2, s48Var3);
                        acVar.setPadding(cm.M(34.0f), 0, cm.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(cm.o());
                        int M = cm.M(8.0f);
                        acVar.setBackgroundDrawable(j6c.g0(M, M, M, M, v04, v05, v05));
                        acVar.setText(on6.M0(2131745126, null));
                        viVar.addView(acVar, zdf.t(-1, 48, 83, 16, 15, 16, 16));
                        sud sudVar4 = sudVar;
                        sudVar2 = sudVar4;
                        acVar.setOnClickListener(new sg(s48Var, s48Var2, s48Var3, calendar, g8aVar, sudVar4, (byte) 1));
                        jz0 jz0Var = (jz0) sudVar2.b;
                        jz0Var.Q = viVar;
                        jz0Var.show();
                        jz0Var.n0(v02);
                        jz0Var.E(v02);
                    }
                    cg cgVar = new cg(xgaVar, zArr, (byte) 14);
                    jz0 jz0Var2 = (jz0) sudVar2.b;
                    jz0Var2.J0 = cgVar;
                    jz0Var2.show();
                    xgaVar.x = jz0Var2;
                    xgaVar.a(false);
                    return;
                }
                return;
            case 10:
                bja bjaVar = (bja) this.b;
                l81 l81Var = (l81) this.c;
                HashSet hashSet2 = bjaVar.T1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = bjaVar.S1.l;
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
                    l81Var.a(arrayList3);
                    bjaVar.dismiss();
                    return;
                }
                return;
            case 11:
                reb rebVar = ((aja) this.b).c.S1;
                rebVar.e = !rebVar.e;
                ((zia) this.c).run();
                rebVar.k(true);
                return;
            case 12:
                eja ejaVar = (eja) this.b;
                tz7 tz7Var = (tz7) this.c;
                if (ejaVar.T1.g() != 0) {
                    tz7Var.a(new ArrayList(ejaVar.U1.values()));
                    ejaVar.dismiss();
                    return;
                }
                return;
            case 13:
                dla dlaVar = (dla) this.b;
                tv9 tv9Var = (tv9) this.c;
                f71 f71Var = dlaVar.o1;
                if (f71Var.h0 && !f71Var.U) {
                    cm.w1(dlaVar.l1);
                    f71Var.setLoading(true);
                    tv9Var.a(dlaVar.x1);
                    return;
                }
                return;
            case 14:
                SessionsActivity sessionsActivity = (SessionsActivity) this.b;
                sessionsActivity.getClass();
                ((AlertDialog$Builder) this.c).a.M0.run();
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
                csa csaVar = sessionsActivity.a;
                if (csaVar != null) {
                    csaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new hi2((byte) 0));
                return;
            case 15:
                z2b z2bVar = (z2b) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        z2bVar.V(s7Var.getFilter());
                        return;
                    }
                }
                return;
            case 16:
                k6b k6bVar = (k6b) this.b;
                j6b j6bVar = (j6b) this.c;
                String str2 = j6bVar.a;
                if (!j6bVar.p0) {
                    if (!j6bVar.r0) {
                        if (j6bVar.q0) {
                            DictationAsr.V(str2);
                            if (DictationAsr.C()) {
                                DictationAsr.r0(str2);
                            } else {
                                DictationAsr.t0(str2, true);
                            }
                        } else {
                            DictationAsr.v(j6bVar.L, str2);
                        }
                    }
                } else if (DictationAsr.C()) {
                    DictationAsr.r0(str2);
                } else {
                    DictationAsr.t0(str2, !DictationAsr.G(str2));
                }
                j6bVar.f();
                k6bVar.q0();
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(fhb.S0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 18:
                t8b t8bVar = (t8b) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                n8b n8bVar = t8bVar.i2;
                int i5 = t8bVar.t2;
                if (i5 == 2) {
                    n8bVar.setPreviewingAttributes(arrayList5);
                    t8bVar.W0(1);
                    return;
                } else if (i5 == 1) {
                    p8b p8bVar2 = new p8b(n8bVar.getUpgradeBackdropAttribute(), n8bVar.getUpgradePatternAttribute(), n8bVar.getUpgradeImageViewAttribute());
                    t8bVar.n2 = p8bVar2;
                    n8bVar.setPreviewAttributes(p8bVar2);
                    t8bVar.W0(2);
                    return;
                } else {
                    return;
                }
            case 19:
                p8b p8bVar3 = (p8b) this.c;
                t8b t8bVar2 = ((o8b) this.b).T;
                int i6 = t8bVar2.t2;
                n8b n8bVar2 = t8bVar2.i2;
                if (i6 == 1) {
                    t8bVar2.n2 = new p8b(n8bVar2.getUpgradeBackdropAttribute(), n8bVar2.getUpgradePatternAttribute(), n8bVar2.getUpgradeImageViewAttribute());
                    t8bVar2.W0(2);
                }
                int i7 = t8bVar2.d2.s;
                p8b p8bVar4 = t8bVar2.n2;
                if (p8bVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = p8bVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = p8bVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = p8bVar4.b;
                    if (i7 == 1) {
                        p8bVar = new p8b(p8bVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        p8bVar = new p8b(stargiftattributebackdrop, p8bVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        p8bVar = new p8b(stargiftattributebackdrop, stargiftattributepattern, p8bVar3.c);
                    }
                }
                t8bVar2.n2 = p8bVar;
                n8bVar2.setPreviewAttributes(p8bVar);
                t8bVar2.Y0();
                return;
            case 20:
                ((pcb) this.b).r2((CharSequence) this.c);
                return;
            case 21:
                pcb pcbVar = (pcb) this.b;
                boolean z2 = !pcbVar.z3;
                pcbVar.z3 = z2;
                ((gk2) this.c).c(z2, true);
                return;
            case 22:
                l21.w(((pcb) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                return;
            case 23:
                l21.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                return;
            case 24:
                njb njbVar = ((tib) this.b).h0;
                njbVar.getOrCreateStoryViewer().G(njbVar.getParentActivity(), ((ljb) this.c).b(), njbVar.G0, dob.a(njbVar.W));
                return;
            case 25:
                xib xibVar = (xib) this.b;
                lg6 lg6Var = (lg6) this.c;
                int i8 = xibVar.c;
                yib yibVar = xibVar.d;
                is4 is4Var = xibVar.a;
                if (is4Var.c) {
                    ArrayList arrayList6 = yibVar.n;
                    ih0 ih0Var = yibVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            if (i9 == i8 || !((xib) arrayList6.get(i9)).a.c || !((xib) arrayList6.get(i9)).a.b) {
                                i9++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    yibVar.f();
                    if (z) {
                        cm.C3(is4Var);
                        return;
                    }
                    is4Var.setChecked(!is4Var.b);
                    lg6Var.n = is4Var.b;
                    yibVar.b.z();
                    if (yibVar.r.c > 0 && i8 < ih0Var.d.size()) {
                        ((lg6) ih0Var.d.get(i8)).n = is4Var.b;
                        ih0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                dlb dlbVar = (dlb) this.b;
                w72 w72Var = (w72) this.c;
                alb[] albVarArr = dlbVar.L;
                if (albVarArr != null && albVarArr.length != 0 && dlbVar.M != null && (j = dlbVar.j(dlbVar.r0, dlbVar.s0)) != null) {
                    w72Var.a(j);
                    return;
                }
                return;
            case 27:
                n03.e().l(((hmb) this.b).r.f2);
                n03.e().n((pkb) this.c);
                return;
            case 28:
                oqb oqbVar = (oqb) this.b;
                hob hobVar = (hob) this.c;
                nz3 nz3Var = oqbVar.S1;
                try {
                    charSequence = ((ClipboardManager) oqbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(oqbVar.getContext());
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
                if (charSequence != null) {
                    nz3Var.d.setText(charSequence.toString());
                    mz3 mz3Var = nz3Var.d;
                    mz3Var.setSelection(0, mz3Var.getText().length());
                }
                hobVar.run();
                return;
            default:
                qtb qtbVar = (qtb) this.b;
                new arb((Activity) this.c, qtbVar.c, true, qtbVar.B0, new asb(qtbVar, (byte) 21), qtbVar.a).show();
                return;
        }
    }
}
