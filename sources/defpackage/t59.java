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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_account_setAuthorizationTTL;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
public final class t59 implements View.OnClickListener {
    public final byte a;
    public final Object b;
    public final Object c;

    public t59(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void onClick(View view) {
        TLRPC.TL_chatBannedRights tL_chatBannedRights;
        Object[] objArr;
        String str;
        mha mhaVar;
        boolean[] zArr;
        wvd wvdVar;
        TL_stars.SavedStarGift savedStarGift;
        int i;
        zlb j;
        wvd wvdVar2 = null;
        CharSequence charSequence = null;
        r12 = null;
        m9b m9bVar = null;
        boolean z = false;
        switch (this.a) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                u51.e();
                k31.u(((ProfileActivity) this.b).getParentActivity(), ((TL_fragment.TL_collectibleInfo) this.c).url);
                return;
            case 1:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF2 = ProfileActivity.o7;
                long j2 = profileActivity.h1;
                long j3 = profileActivity.H1;
                TLRPC.TL_chatBannedRights tL_chatBannedRights2 = chat.default_banned_rights;
                TLRPC.ChannelParticipant channelParticipant = profileActivity.K2;
                if (channelParticipant != null) {
                    tL_chatBannedRights = channelParticipant.banned_rights;
                } else {
                    tL_chatBannedRights = null;
                }
                bi2 bi2Var = new bi2(j2, j3, null, tL_chatBannedRights2, tL_chatBannedRights, "", 1, true, false, null);
                bi2Var.b1 = new q69(profileActivity, chat, bi2Var);
                profileActivity.presentFragment(bi2Var);
                return;
            case 2:
                ud9 ud9Var = (ud9) this.b;
                v44 v44Var = (v44) this.c;
                if (ud9Var.N.getTag() == null) {
                    int max = (int) Math.max(1.0f, ud9Var.getValue());
                    bq6 bq6Var = (bq6) v44Var.b;
                    TLRPC.User user = (TLRPC.User) v44Var.c;
                    if (bq6Var.getLocationController().h(bq6Var.p0) == null) {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(bq6Var.getParentActivity());
                        alertDialog$Builder.a.V = uo6.M0(2131745009, null);
                        alertDialog$Builder.a.X = uo6.M0(2131745010, null);
                        alertDialog$Builder.j(uo6.M0(2131745011, null), new xg(bq6Var, user, max, (byte) 8));
                        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
                        bq6Var.showDialog(alertDialog$Builder.a);
                        objArr = null;
                    } else {
                        bq6Var.R.P = true;
                        bq6Var.c.setImageResource(2131232226);
                        bq6Var.z0().k(0L, 24, Integer.valueOf(max), user, null, null);
                        bq6Var.getLocationController().o(max, bq6Var.p0, true);
                        objArr = 1;
                    }
                    if (objArr != null) {
                        ud9Var.a();
                        return;
                    }
                    return;
                }
                return;
            case 3:
                he9 he9Var = (he9) this.b;
                Context context = (Context) this.c;
                StringBuilder sb = new StringBuilder();
                String obj = he9Var.a[0].getText().toString();
                String obj2 = he9Var.a[3].getText().toString();
                String obj3 = he9Var.a[2].getText().toString();
                String obj4 = he9Var.a[1].getText().toString();
                String obj5 = he9Var.a[4].getText().toString();
                try {
                    if (he9Var.w == 3) {
                        qj6 a = ce9.a();
                        a.o(he9Var.w);
                        if (obj == null) {
                            obj = "";
                        }
                        a.c = obj;
                        if (obj5 == null) {
                            obj5 = "";
                        }
                        a.f = obj5;
                        he9Var.i0(context, a.c().e());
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
                    if (he9Var.w == 2) {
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
                        he9Var.i0(context, str.concat(sb.toString()));
                        return;
                    }
                    return;
                } catch (Exception unused) {
                    return;
                }
            case 4:
                df9 df9Var = (df9) this.b;
                Context context2 = (Context) this.c;
                Uri D0 = cn.D0(df9Var.k1, "qr_tmp.png", Bitmap.CompressFormat.PNG);
                if (D0 != null) {
                    Intent intent = new Intent("android.intent.action.SEND");
                    intent.setType("image/*");
                    intent.putExtra("android.intent.extra.STREAM", D0);
                    try {
                        cn.X(context2).startActivityForResult(Intent.createChooser(intent, df9Var.n0.getText()), 500);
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
                Intent createChooser = Intent.createChooser(intent2, uo6.M0(2131745014, null));
                createChooser.setFlags(268435456);
                ((Context) this.c).startActivity(createChooser);
                return;
            case 6:
                cm9 cm9Var = (cm9) this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                ArrayList arrayList = cm9Var.R1;
                if (!arrayList.isEmpty()) {
                    ad5 ad5Var = cm9Var.U1;
                    if (!ad5Var.U) {
                        ad5Var.setLoading(true);
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj6 = arrayList.get(i2);
                            i2++;
                            TL_stories.TL_myBoost tL_myBoost = (TL_stories.TL_myBoost) obj6;
                            arrayList2.add(Integer.valueOf(tL_myBoost.slot));
                            hashSet.add(Long.valueOf(im3.n(tL_myBoost.peer)));
                        }
                        mq0.a(chat2.id, arrayList2, new fx0(cm9Var, chat2, arrayList2, hashSet, (byte) 18), new bi7(cm9Var, (byte) 28));
                        return;
                    }
                    return;
                }
                return;
            case 7:
                yt9 yt9Var = (yt9) this.b;
                xt9 xt9Var = (xt9) this.c;
                d76 I = d76.I(yt9Var.c, yt9Var.K0, yt9Var.U1);
                I.b(2131231903, uo6.M0(2131745700, null), new st9(xt9Var, (byte) 3), false);
                I.b(2131231901, uo6.M0(2131745704, null), new st9(xt9Var, (byte) 4), false);
                I.b(2131231902, uo6.M0(2131745702, null), new st9(xt9Var, (byte) 5), false);
                I.t = false;
                I.q0 = true;
                I.d0(0.0f, cn.M(-8.0f));
                I.c0();
                return;
            case 8:
                ((kx9) this.b).r0((Context) this.c, view);
                return;
            case 9:
                mha mhaVar2 = (mha) this.b;
                Context context3 = (Context) this.c;
                if (mhaVar2.x == null) {
                    boolean[] zArr2 = new boolean[1];
                    long currentTimeMillis = System.currentTimeMillis() / 1000;
                    l8a l8aVar = new l8a(mhaVar2, zArr2, (byte) 5);
                    Pattern pattern = el.a;
                    if (context3 == null) {
                        mhaVar = mhaVar2;
                        zArr = zArr2;
                    } else {
                        int v0 = d7c.v0(null, d7c.d5, false);
                        int v02 = d7c.v0(null, d7c.b5, false);
                        d7c.v0(null, d7c.sj, false);
                        d7c.v0(null, d7c.wj, false);
                        d7c.v0(null, d7c.y8, false);
                        d7c.v0(null, d7c.A8, false);
                        d7c.v0(null, d7c.c6, false);
                        int v03 = d7c.v0(null, d7c.Bi, false);
                        int v04 = d7c.v0(null, d7c.xi, false);
                        int v05 = d7c.v0(null, d7c.zi, false);
                        wvd wvdVar3 = new wvd(context3, (z6c) null);
                        ((h01) wvdVar3.b).x0 = false;
                        t58 t58Var = new t58(context3, null);
                        t58Var.setTextColor(v0);
                        t58Var.setTextOffset(cn.M(10.0f));
                        t58Var.setItemCount(5);
                        t58 t58Var2 = new t58(context3, null);
                        t58Var2.setItemCount(5);
                        t58Var2.setTextColor(v0);
                        t58Var2.setTextOffset(-cn.M(10.0f));
                        t58 t58Var3 = new t58(context3, null);
                        t58Var3.setItemCount(5);
                        t58Var3.setTextColor(v0);
                        t58Var3.setTextOffset(-cn.M(34.0f));
                        vj vjVar = new vj(context3, t58Var, t58Var2, t58Var3, (byte) 4);
                        vjVar.setOrientation(1);
                        FrameLayout frameLayout = new FrameLayout(context3);
                        vjVar.addView(frameLayout, eff.t(-1, -2, 51, 22, 0, 0, 4));
                        TextView textView = new TextView(context3);
                        textView.setText(uo6.M0(2131745082, null));
                        textView.setTextColor(v0);
                        yw2.t(textView, 1, 20.0f);
                        frameLayout.addView(textView, eff.d(-2, -2.0f, 51, 0.0f, 12.0f, 0.0f, 0.0f));
                        textView.setOnTouchListener(new s8((byte) 7));
                        LinearLayout linearLayout = new LinearLayout(context3);
                        linearLayout.setOrientation(0);
                        linearLayout.setWeightSum(1.0f);
                        vjVar.addView(linearLayout, eff.q(-1, -2, 1.0f, 0, 0, 12, 0, 12));
                        Calendar calendar = Calendar.getInstance();
                        ac acVar = new ac(context3, (byte) 4);
                        linearLayout.addView(t58Var, eff.l(0.5f, 0, 270));
                        t58Var.setMinValue(0);
                        t58Var.setMaxValue(365);
                        t58Var.setWrapSelectorWheel(false);
                        t58Var.setFormatter(new wh((byte) 5));
                        eg egVar = new eg(t58Var, t58Var2, t58Var3, (byte) 2);
                        t58Var.setOnValueChangedListener(egVar);
                        t58Var2.setMinValue(0);
                        t58Var2.setMaxValue(23);
                        linearLayout.addView(t58Var2, eff.l(0.2f, 0, 270));
                        t58Var2.setFormatter(new wh((byte) 6));
                        t58Var2.setOnValueChangedListener(egVar);
                        t58Var3.setMinValue(0);
                        t58Var3.setMaxValue(59);
                        t58Var3.setValue(0);
                        t58Var3.setFormatter(new wh((byte) 7));
                        linearLayout.addView(t58Var3, eff.l(0.3f, 0, 270));
                        t58Var3.setOnValueChangedListener(egVar);
                        if (currentTimeMillis > 0 && currentTimeMillis != 2147483646) {
                            wvdVar = wvdVar3;
                            long j4 = currentTimeMillis * 1000;
                            mhaVar = mhaVar2;
                            zArr = zArr2;
                            calendar.setTimeInMillis(System.currentTimeMillis());
                            calendar.set(12, 0);
                            calendar.set(13, 0);
                            calendar.set(14, 0);
                            calendar.set(11, 0);
                            int timeInMillis = (int) ((j4 - calendar.getTimeInMillis()) / 86400000);
                            calendar.setTimeInMillis(j4);
                            if (timeInMillis >= 0) {
                                t58Var3.setValue(calendar.get(12));
                                t58Var2.setValue(calendar.get(11));
                                t58Var.setValue(timeInMillis);
                            }
                        } else {
                            mhaVar = mhaVar2;
                            zArr = zArr2;
                            wvdVar = wvdVar3;
                        }
                        el.g(null, null, 0L, 0L, 0, t58Var, t58Var2, t58Var3);
                        acVar.setPadding(cn.M(34.0f), 0, cn.M(34.0f), 0);
                        acVar.setGravity(17);
                        acVar.setTextColor(v03);
                        acVar.setTextSize(1, 14.0f);
                        acVar.setTypeface(cn.o());
                        int M = cn.M(8.0f);
                        acVar.setBackgroundDrawable(d7c.h0(M, M, M, M, v04, v05, v05));
                        acVar.setText(uo6.M0(2131745084, null));
                        vjVar.addView(acVar, eff.t(-1, 48, 83, 16, 15, 16, 16));
                        wvd wvdVar4 = wvdVar;
                        wvdVar2 = wvdVar4;
                        acVar.setOnClickListener(new sh(t58Var, t58Var2, t58Var3, calendar, l8aVar, wvdVar4, (byte) 1));
                        h01 h01Var = (h01) wvdVar2.b;
                        h01Var.Q = vjVar;
                        h01Var.show();
                        h01Var.o0(v02);
                        h01Var.F(v02);
                    }
                    ch chVar = new ch(mhaVar, zArr, (byte) 14);
                    h01 h01Var2 = (h01) wvdVar2.b;
                    h01Var2.J0 = chVar;
                    h01Var2.show();
                    mhaVar.x = h01Var2;
                    mhaVar.a(false);
                    return;
                }
                return;
            case 10:
                sja sjaVar = (sja) this.b;
                j91 j91Var = (j91) this.c;
                HashSet hashSet2 = sjaVar.T1;
                if (!hashSet2.isEmpty()) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it = hashSet2.iterator();
                    while (it.hasNext()) {
                        long longValue = ((Long) it.next()).longValue();
                        ArrayList arrayList4 = sjaVar.S1.l;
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
                    j91Var.a(arrayList3);
                    sjaVar.dismiss();
                    return;
                }
                return;
            case 11:
                qfb qfbVar = ((rja) this.b).c.S1;
                qfbVar.e = !qfbVar.e;
                ((qja) this.c).run();
                qfbVar.k(true);
                return;
            case 12:
                vja vjaVar = (vja) this.b;
                s08 s08Var = (s08) this.c;
                if (vjaVar.T1.g() != 0) {
                    s08Var.a(new ArrayList(vjaVar.U1.values()));
                    vjaVar.dismiss();
                    return;
                }
                return;
            case 13:
                ula ulaVar = (ula) this.b;
                ut9 ut9Var = (ut9) this.c;
                d81 d81Var = ulaVar.o1;
                if (d81Var.h0 && !d81Var.U) {
                    cn.x1(ulaVar.l1);
                    d81Var.setLoading(true);
                    ut9Var.a(ulaVar.x1);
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
                TLMethod_account_setAuthorizationTTL tLMethod_account_setAuthorizationTTL = new TLMethod_account_setAuthorizationTTL();
                tLMethod_account_setAuthorizationTTL.authorization_ttl_days = i;
                sessionsActivity.s = i;
                tsa tsaVar = sessionsActivity.a;
                if (tsaVar != null) {
                    tsaVar.f();
                }
                sessionsActivity.getConnectionsManager().sendRequest(tLMethod_account_setAuthorizationTTL, new jj2((byte) 0));
                return;
            case 15:
                v3b v3bVar = (v3b) this.b;
                s7 s7Var = (s7) this.c;
                if (s7Var.getFilter().h) {
                    if (!s7Var.a.f) {
                        s7Var.setSelectedForDelete(true);
                        return;
                    } else {
                        v3bVar.X(s7Var.getFilter());
                        return;
                    }
                }
                return;
            case 16:
                h7b h7bVar = (h7b) this.b;
                g7b g7bVar = (g7b) this.c;
                String str2 = g7bVar.a;
                if (!g7bVar.p0) {
                    if (!g7bVar.r0) {
                        if (g7bVar.q0) {
                            DictationAsr.f0(str2);
                            if (DictationAsr.M()) {
                                DictationAsr.C0(str2);
                            } else {
                                DictationAsr.E0(str2, true);
                            }
                        } else {
                            DictationAsr.E(g7bVar.L, str2);
                        }
                    }
                } else if (DictationAsr.M()) {
                    DictationAsr.C0(str2);
                } else {
                    DictationAsr.E0(str2, !DictationAsr.Q(str2));
                }
                g7bVar.f();
                h7bVar.q0();
                return;
            case 17:
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.b;
                editTextBoldCursor.setText(eib.S0(((Long) this.c).longValue()));
                editTextBoldCursor.setSelection(editTextBoldCursor.getText().length());
                return;
            case 18:
                q9b q9bVar = (q9b) this.b;
                ArrayList<TL_stars.StarGiftAttribute> arrayList5 = (ArrayList) this.c;
                k9b k9bVar = q9bVar.i2;
                int i5 = q9bVar.t2;
                if (i5 == 2) {
                    k9bVar.setPreviewingAttributes(arrayList5);
                    q9bVar.X0(1);
                    return;
                } else if (i5 == 1) {
                    m9b m9bVar2 = new m9b(k9bVar.getUpgradeBackdropAttribute(), k9bVar.getUpgradePatternAttribute(), k9bVar.getUpgradeImageViewAttribute());
                    q9bVar.n2 = m9bVar2;
                    k9bVar.setPreviewAttributes(m9bVar2);
                    q9bVar.X0(2);
                    return;
                } else {
                    return;
                }
            case 19:
                m9b m9bVar3 = (m9b) this.c;
                q9b q9bVar2 = ((l9b) this.b).T;
                int i6 = q9bVar2.t2;
                k9b k9bVar2 = q9bVar2.i2;
                if (i6 == 1) {
                    q9bVar2.n2 = new m9b(k9bVar2.getUpgradeBackdropAttribute(), k9bVar2.getUpgradePatternAttribute(), k9bVar2.getUpgradeImageViewAttribute());
                    q9bVar2.X0(2);
                }
                int i7 = q9bVar2.d2.s;
                m9b m9bVar4 = q9bVar2.n2;
                if (m9bVar4 != null) {
                    TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = m9bVar4.a;
                    TL_stars.starGiftAttributeModel stargiftattributemodel = m9bVar4.c;
                    TL_stars.starGiftAttributePattern stargiftattributepattern = m9bVar4.b;
                    if (i7 == 1) {
                        m9bVar = new m9b(m9bVar3.a, stargiftattributepattern, stargiftattributemodel);
                    } else if (i7 == 2) {
                        m9bVar = new m9b(stargiftattributebackdrop, m9bVar3.b, stargiftattributemodel);
                    } else if (i7 == 0) {
                        m9bVar = new m9b(stargiftattributebackdrop, stargiftattributepattern, m9bVar3.c);
                    }
                }
                q9bVar2.n2 = m9bVar;
                k9bVar2.setPreviewAttributes(m9bVar);
                q9bVar2.Z0();
                return;
            case 20:
                ((ndb) this.b).v2((CharSequence) this.c);
                return;
            case 21:
                ndb ndbVar = (ndb) this.b;
                boolean z2 = !ndbVar.B3;
                ndbVar.B3 = z2;
                ((hl2) this.c).c(z2, true);
                return;
            case 22:
                k31.w(((ndb) this.b).getContext(), ((TL_stars.UniqueStarGiftValueInfo) this.c).fragment_listed_url, false);
                return;
            case 23:
                k31.u((Context) this.b, ((TL_stars.StarsTransaction) this.c).transaction_url);
                return;
            case 24:
                mkb mkbVar = ((sjb) this.b).h0;
                mkbVar.getOrCreateStoryViewer().G(mkbVar.getParentActivity(), ((kkb) this.c).b(), mkbVar.G0, cpb.a(mkbVar.W));
                return;
            case 25:
                wjb wjbVar = (wjb) this.b;
                sh6 sh6Var = (sh6) this.c;
                int i8 = wjbVar.c;
                xjb xjbVar = wjbVar.d;
                mt4 mt4Var = wjbVar.a;
                if (mt4Var.c) {
                    ArrayList arrayList6 = xjbVar.n;
                    ji0 ji0Var = xjbVar.c;
                    int size3 = arrayList6.size();
                    int i9 = 0;
                    while (true) {
                        if (i9 < size3) {
                            if (i9 == i8 || !((wjb) arrayList6.get(i9)).a.c || !((wjb) arrayList6.get(i9)).a.b) {
                                i9++;
                            }
                        } else {
                            z = true;
                        }
                    }
                    xjbVar.f();
                    if (z) {
                        cn.D3(mt4Var);
                        return;
                    }
                    mt4Var.setChecked(!mt4Var.b);
                    sh6Var.n = mt4Var.b;
                    xjbVar.b.z();
                    if (xjbVar.r.c > 0 && i8 < ji0Var.d.size()) {
                        ((sh6) ji0Var.d.get(i8)).n = mt4Var.b;
                        ji0Var.z();
                        return;
                    }
                    return;
                }
                return;
            case 26:
                cmb cmbVar = (cmb) this.b;
                r82 r82Var = (r82) this.c;
                zlb[] zlbVarArr = cmbVar.L;
                if (zlbVarArr != null && zlbVarArr.length != 0 && cmbVar.M != null && (j = cmbVar.j(cmbVar.r0, cmbVar.s0)) != null) {
                    r82Var.a(j);
                    return;
                }
                return;
            case 27:
                n13.e().l(((fnb) this.b).r.f2);
                n13.e().n((nlb) this.c);
                return;
            case 28:
                srb srbVar = (srb) this.b;
                epb epbVar = (epb) this.c;
                t04 t04Var = srbVar.S1;
                try {
                    charSequence = ((ClipboardManager) srbVar.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(srbVar.getContext());
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
                if (charSequence != null) {
                    t04Var.d.setText(charSequence.toString());
                    s04 s04Var = t04Var.d;
                    s04Var.setSelection(0, s04Var.getText().length());
                }
                epbVar.run();
                return;
            default:
                uub uubVar = (uub) this.b;
                new esb((Activity) this.c, uubVar.c, true, uubVar.B0, new ftb(uubVar, (byte) 21), uubVar.a).show();
                return;
        }
    }
}
