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
public final class ly8 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public ly8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        Object[] objArr;
        String str;
        b9a b9aVar;
        boolean[] zArr;
        ckd ckdVar;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        gdb j;
        ckd ckdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        u0b u0bVar = null;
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
                xf2Var.Y0 = new hz8(profileActivity, chat, xf2Var);
                profileActivity.presentFragment(xf2Var);
                return;
            case 2:
                h69 h69Var = (h69) this.b;
                v64 v64Var = (v64) this.c;
                if (h69Var.K.getTag() == null) {
                    int max = (int) Math.max(1.0f, h69Var.getValue());
                    oj6 oj6Var = (oj6) v64Var.b;
                    TLRPC.User user = (TLRPC.User) v64Var.c;
                    if (oj6Var.getLocationController().h(oj6Var.m0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(oj6Var.getParentActivity());
                        alertDialog$Builder.a.S = ii6.M0(2131745087, null);
                        alertDialog$Builder.a.U = ii6.M0(2131745088, null);
                        alertDialog$Builder.j(ii6.M0(2131745089, null), new wf(oj6Var, user, max, (byte) 8));
                        alertDialog$Builder.g(ii6.M0(2131752564, null), null);
                        oj6Var.showDialog(alertDialog$Builder.a);
                        objArr = null;
                    } else {
                        oj6Var.O.M = true;
                        oj6Var.c.setImageResource(2131232221);
                        oj6Var.s0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        oj6Var.getLocationController().o(max, oj6Var.m0, true);
                        objArr = 1;
                    }
                    if (objArr != null) {
                        h69Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                u69 u69Var = (u69) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = u69Var.a[0].getText().toString();
                String obj2 = u69Var.a[3].getText().toString();
                String obj3 = u69Var.a[2].getText().toString();
                String obj4 = u69Var.a[1].getText().toString();
                String obj5 = u69Var.a[4].getText().toString();
                try {
                    if (u69Var.w == 3) {
                        dd6 a = p69.a();
                        a.o(u69Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        u69Var.c0(context, a.c().e());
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
                    if (u69Var.w == 2) {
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
                        u69Var.c0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                p79 p79Var = (p79) this.b;
                Context context2 = (Context) this.c;
                Uri C0 = bm.C0(p79Var.h1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (C0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", C0);
                    try {
                        bm.X(context2).startActivityForResult(Intent.createChooser(intent, p79Var.k0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, ii6.M0(2131745092, null));
                createChooser.setFlags(268435456);
                ((Context) this.c).startActivity(createChooser);
                return;
            case 6:
                le9 le9Var = (le9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = le9Var.O1;
                if (!arrayList.isEmpty()) {
                    e75 e75Var = le9Var.R1;
                    if (!e75Var.R) {
                        e75Var.setLoading(true);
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
                        xo0.a(chat2.id, arrayList2, new tv0(le9Var, chat2, arrayList2, hashSet, (byte) 18), new mb7(le9Var, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                hm9 hm9Var = (hm9) this.b;
                gm9 gm9Var = (gm9) this.c;
                t06 I = t06.I(hm9Var.c, hm9Var.H0, hm9Var.R1);
                I.b(2131231898, ii6.M0(2131745778, null), new cm9(gm9Var, (byte) 3), false);
                I.b(2131231896, ii6.M0(2131745782, null), new cm9(gm9Var, (byte) 4), false);
                I.b(2131231897, ii6.M0(2131745780, null), new cm9(gm9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, bm.M(-8.0f));
                I.c0();
                return;
            case 8:
                ((up9) this.b).l0((Context) this.c, view);
                return;
            case 9:
                b9a b9aVar2 = (b9a) this.b;
                Context context3 = (Context) this.c;
                if (b9aVar2.x == null) {
                    boolean[] zArr2 = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    y0a y0aVar = new y0a(b9aVar2, zArr2, (byte) 3);
                    Pattern pattern = dk.a;
                    if (context3 == null) {
                        b9aVar = b9aVar2;
                        zArr = zArr2;
                    } else {
                        int v0 = eyb.v0(null, eyb.d5, false);
                        int v02 = eyb.v0(null, eyb.b5, false);
                        eyb.v0(null, eyb.sj, false);
                        eyb.v0(null, eyb.wj, false);
                        eyb.v0(null, eyb.y8, false);
                        eyb.v0(null, eyb.A8, false);
                        eyb.v0(null, eyb.c6, false);
                        int v03 = eyb.v0(null, eyb.Bi, false);
                        int v04 = eyb.v0(null, eyb.xi, false);
                        int v05 = eyb.v0(null, eyb.zi, false);
                        ckd ckdVar3 = new ckd(context3, (ayb) null);
                        ((vy0) ckdVar3.a).u0 = false;
                        py7 py7Var = new py7(context3, null);
                        py7Var.setTextColor(v0);
                        py7Var.setTextOffset(bm.M(10.0f));
                        py7Var.setItemCount(5);
                        py7 py7Var2 = new py7(context3, null);
                        py7Var2.setItemCount(5);
                        py7Var2.setTextColor(v0);
                        py7Var2.setTextOffset(-bm.M(10.0f));
                        py7 py7Var3 = new py7(context3, null);
                        py7Var3.setItemCount(5);
                        py7Var3.setTextColor(v0);
                        py7Var3.setTextOffset(-bm.M(34.0f));
                        ui uiVar = new ui(context3, py7Var, py7Var2, py7Var3, (byte) 4);
                        uiVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        uiVar.addView(frameLayout, j3f.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(ii6.M0(2131745160, null));
                        textView.setTextColor(v0);
                        zu2.r(textView, 1, 20.0f);
                        frameLayout.addView(textView, j3f.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        uiVar.addView(linearLayout, j3f.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context3, (byte) 4);
                        linearLayout.addView(py7Var, j3f.l(0.5f, 0, 270));
                        py7Var.setMinValue(0);
                        py7Var.setMaxValue(365);
                        py7Var.setWrapSelectorWheel(false);
                        py7Var.setFormatter(new vg((byte) 4));
                        cf cfVar = new cf(py7Var, py7Var2, py7Var3, (byte) 2);
                        py7Var.setOnValueChangedListener(cfVar);
                        py7Var2.setMinValue(0);
                        py7Var2.setMaxValue(23);
                        linearLayout.addView(py7Var2, j3f.l(0.2f, 0, 270));
                        py7Var2.setFormatter(new vg((byte) 5));
                        py7Var2.setOnValueChangedListener(cfVar);
                        py7Var3.setMinValue(0);
                        py7Var3.setMaxValue(59);
                        py7Var3.setValue(0);
                        py7Var3.setFormatter(new vg((byte) 6));
                        linearLayout.addView(py7Var3, j3f.l(0.3f, 0, 270));
                        py7Var3.setOnValueChangedListener(cfVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            ckdVar = ckdVar3;
                            long j4 = currentTimeMillis * 1000;
                            b9aVar = b9aVar2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            zArr = zArr2;
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                py7Var3.setValue(calendar.get(12));
                                py7Var2.setValue(calendar.get(11));
                                py7Var.setValue(timeInMillis);
                            }
                        } else {
                            b9aVar = b9aVar2;
                            zArr = zArr2;
                            ckdVar = ckdVar3;
                        }
                        dk.g(null, null, 0L, 0L, 0, py7Var, py7Var2, py7Var3);
                        acVar.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(bm.o());
                        int M = bm.M(8.0f);
                        acVar.setBackgroundDrawable(eyb.g0(M, M, M, M, v04, v05, v05));
                        acVar.setText(ii6.M0(2131745162, null));
                        uiVar.addView(acVar, j3f.t(-1, 48, 83, 16, 15, 16, 16));
                        ckd ckdVar4 = ckdVar;
                        ckdVar2 = ckdVar4;
                        acVar.setOnClickListener(new rg(py7Var, py7Var2, py7Var3, calendar, y0aVar, ckdVar4, (byte) 1));
                        vy0 vy0Var = (vy0) ckdVar2.a;
                        vy0Var.N = uiVar;
                        vy0Var.show();
                        vy0Var.o0(v02);
                        vy0Var.H(v02);
                    }
                    bg bgVar = new bg(b9aVar, zArr, (byte) 14);
                    vy0 vy0Var2 = (vy0) ckdVar2.a;
                    vy0Var2.G0 = bgVar;
                    vy0Var2.show();
                    b9aVar.x = vy0Var2;
                    b9aVar.a(false);
                    return;
                }
                return;
            case 10:
                gba gbaVar = (gba) this.b;
                u71 u71Var = (u71) this.c;
                HashSet hashSet2 = gbaVar.Q1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = gbaVar.P1.l;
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
                    gbaVar.dismiss();
                    return;
                }
                return;
            case 11:
                v6b v6bVar = ((fba) this.b).c.P1;
                v6bVar.e = !v6bVar.e;
                ((eba) this.c).run();
                v6bVar.k(true);
                return;
            case 12:
                jba jbaVar = (jba) this.b;
                rt7 rt7Var = (rt7) this.c;
                if (jbaVar.Q1.g() != 0) {
                    rt7Var.a(new ArrayList(jbaVar.R1.values()));
                    jbaVar.dismiss();
                    return;
                }
                return;
            case 13:
                gda gdaVar = (gda) this.b;
                uo9 uo9Var = (uo9) this.c;
                o61 o61Var = gdaVar.l1;
                if (o61Var.e0 && !o61Var.R) {
                    bm.w1(gdaVar.i1);
                    o61Var.setLoading(true);
                    uo9Var.a(gdaVar.u1);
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
                eka ekaVar = sessionsActivity.a;
                if (ekaVar != null) {
                    ekaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(setauthorizationttl, new eh2((byte) 0));
                return;
            case 15:
                cva cvaVar = (cva) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        cvaVar.W(s7Var.getFilter());
                        return;
                    }
                }
                return;
            case 16:
                mya myaVar = (mya) this.b;
                lya lyaVar = (lya) this.c;
                String str2 = lyaVar.a;
                if (!lyaVar.m0) {
                    if (!lyaVar.o0) {
                        if (lyaVar.n0) {
                            DictationAsr.V(str2);
                            if (DictationAsr.C()) {
                                DictationAsr.r0(str2);
                            } else {
                                DictationAsr.t0(str2, true);
                            }
                        } else {
                            DictationAsr.v(lyaVar.I, str2);
                        }
                    }
                } else if (DictationAsr.C()) {
                    DictationAsr.r0(str2);
                } else {
                    DictationAsr.t0(str2, !DictationAsr.G(str2));
                }
                lyaVar.f();
                myaVar.k0();
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(k9b.L0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 18:
                y0b y0bVar = (y0b) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                s0b s0bVar = y0bVar.f2;
                int i5 = y0bVar.q2;
                if (i5 == 2) {
                    s0bVar.setPreviewingAttributes(arrayList5);
                    y0bVar.W0(1);
                    return;
                } else if (i5 == 1) {
                    u0b u0bVar2 = new u0b(s0bVar.getUpgradeBackdropAttribute(), s0bVar.getUpgradePatternAttribute(), s0bVar.getUpgradeImageViewAttribute());
                    y0bVar.k2 = u0bVar2;
                    s0bVar.setPreviewAttributes(u0bVar2);
                    y0bVar.W0(2);
                    return;
                } else {
                    return;
                }
            case 19:
                u0b u0bVar3 = (u0b) this.c;
                y0b y0bVar2 = ((t0b) this.b).Q;
                int i6 = y0bVar2.q2;
                s0b s0bVar2 = y0bVar2.f2;
                if (i6 == 1) {
                    y0bVar2.k2 = new u0b(s0bVar2.getUpgradeBackdropAttribute(), s0bVar2.getUpgradePatternAttribute(), s0bVar2.getUpgradeImageViewAttribute());
                    y0bVar2.W0(2);
                }
                int i7 = y0bVar2.a2.s;
                u0b u0bVar4 = y0bVar2.k2;
                if (u0bVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = u0bVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = u0bVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = u0bVar4.b;
                    if (i7 == 1) {
                        u0bVar = new u0b(u0bVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        u0bVar = new u0b(stargiftattributebackdrop, u0bVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        u0bVar = new u0b(stargiftattributebackdrop, stargiftattributepattern, u0bVar3.c);
                    }
                }
                y0bVar2.k2 = u0bVar;
                s0bVar2.setPreviewAttributes(u0bVar);
                y0bVar2.Y0();
                return;
            case 20:
                ((t4b) this.b).q2((CharSequence) this.c);
                return;
            case 21:
                t4b t4bVar = (t4b) this.b;
                boolean z2 = !t4bVar.v3;
                t4bVar.v3 = z2;
                ((dj2) this.c).c(z2, true);
                return;
            case 22:
                v11.w(((t4b) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                return;
            case 23:
                v11.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                return;
            case 24:
                tbb tbbVar = ((yab) this.b).e0;
                tbbVar.getOrCreateStoryViewer().G(tbbVar.getParentActivity(), ((qbb) this.c).b(), tbbVar.D0, kgb.a(tbbVar.T));
                return;
            case 25:
                cbb cbbVar = (cbb) this.b;
                fb6 fb6Var = (fb6) this.c;
                int i8 = cbbVar.c;
                dbb dbbVar = cbbVar.d;
                qo4 qo4Var = cbbVar.a;
                if (qo4Var.c) {
                    ArrayList arrayList6 = dbbVar.n;
                    xg0 xg0Var = dbbVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            if (i9 == i8 || !((cbb) arrayList6.get(i9)).a.c || !((cbb) arrayList6.get(i9)).a.b) {
                                i9++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    dbbVar.f();
                    if (z) {
                        bm.C3(qo4Var);
                        return;
                    }
                    qo4Var.setChecked(!qo4Var.b);
                    fb6Var.n = qo4Var.b;
                    dbbVar.b.z();
                    if (dbbVar.r.c > 0 && i8 < xg0Var.d.size()) {
                        ((fb6) xg0Var.d.get(i8)).n = qo4Var.b;
                        xg0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                jdb jdbVar = (jdb) this.b;
                u62 u62Var = (u62) this.c;
                gdb[] gdbVarArr = jdbVar.I;
                if (gdbVarArr != null && gdbVarArr.length != 0 && jdbVar.J != null && (j = jdbVar.j(jdbVar.o0, jdbVar.p0)) != null) {
                    u62Var.a(j);
                    return;
                }
                return;
            case 27:
                iz2.e().l(((meb) this.b).r.c2);
                iz2.e().n((vcb) this.c);
                return;
            case 28:
                vib vibVar = (vib) this.b;
                teb tebVar = (teb) this.c;
                ax3 ax3Var = vibVar.P1;
                try {
                    charSequence = ((ClipboardManager) vibVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(vibVar.getContext());
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
                if (charSequence != null) {
                    ax3Var.d.setText(charSequence.toString());
                    zw3 zw3Var = ax3Var.d;
                    zw3Var.setSelection(0, zw3Var.getText().length());
                }
                tebVar.run();
                return;
            default:
                xlb xlbVar = (xlb) this.b;
                new hjb((Activity) this.c, xlbVar.c, true, xlbVar.y0, new hkb(xlbVar, (byte) 21), xlbVar.a).show();
                return;
        }
    }
}
